/*
 * Copyright (c) 2025, Melxin <https://github.com/melxin>
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package net.melxin.asm.api;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import net.melxin.asm.api.utils.FrameBuilder;
import net.melxin.asm.api.utils.LookupCache;
import net.melxin.asm.api.utils.MemberKey;
import net.melxin.asm.mapper.Remapper;
import net.melxin.asm.transformer.JarEntryGroup;
import net.melxin.asm.transformer.NonLoadingClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.analysis.Analyzer;
import org.objectweb.asm.tree.analysis.AnalyzerException;
import org.objectweb.asm.tree.analysis.BasicInterpreter;
import org.objectweb.asm.tree.analysis.BasicValue;
import org.objectweb.asm.tree.analysis.BasicVerifier;
import org.objectweb.asm.tree.analysis.Frame;
import org.objectweb.asm.tree.analysis.Interpreter;
import org.objectweb.asm.tree.analysis.SimpleVerifier;
import org.objectweb.asm.tree.analysis.SourceInterpreter;
import org.objectweb.asm.tree.analysis.SourceValue;
import org.objectweb.asm.tree.analysis.Value;
import org.objectweb.asm.util.CheckClassAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class Static
{
	@Getter
	@Setter
	private static JarEntryGroup jarEntryGroup;

	public static LookupCache lookupCache()
	{
		return new LookupCache(jarEntryGroup);
	}

	public static LookupCache lookupCache(JarEntryGroup jarEntryGroup)
	{
		return new LookupCache(Objects.requireNonNull(jarEntryGroup));
	}

	@Getter
	private static final Remapper globalRemapper = new Remapper();

	public static void applyMappings()
	{
		applyMappings(jarEntryGroup);
	}

	public static void applyMappings(JarEntryGroup jarEntryGroup)
	{
		applyMappings(Objects.requireNonNull(jarEntryGroup, "jarEntryGroup").getClassNodes());
	}

	public static void applyMappings(Collection<ClassNode> classNodes)
	{
		Objects.requireNonNull(classNodes, "classNodes");

		if (globalRemapper.getClassMappings().isEmpty()
			&& globalRemapper.getFieldMappings().isEmpty()
			&& globalRemapper.getMethodMappings().isEmpty())
		{
			return;
		}

		final List<ClassNode> remappedClassNodes = new ArrayList<>(classNodes.size());
		for (ClassNode classNode : classNodes)
		{
			ClassNode remappedClassNode = new ClassNode(Opcodes.ASM9);
			classNode.accept(new ClassRemapper(remappedClassNode, globalRemapper.remapper));
			remappedClassNodes.add(remappedClassNode);
		}
		classNodes.clear();
		classNodes.addAll(remappedClassNodes);
	}

	public static FrameBuilder getFrameBuilder(String owner, MethodNode method)
	{
		return new FrameBuilder(owner, method);
	}

	public static Optional<Frame<BasicValue>[]> getBasicFrames(String owner, MethodNode method)
	{
		return getFrames(owner, method, new BasicInterpreter());
	}

	public static Optional<Frame<SourceValue>[]> getSourceFrames(String owner, MethodNode method)
	{
		return getFrames(owner, method, new SourceInterpreter());
	}

	public static Optional<Frame<BasicValue>[]> getBasicVerifierFrames(String owner, MethodNode method)
	{
		return getFrames(owner, method, new BasicVerifier());
	}

	public static Optional<Frame<BasicValue>[]> getSimpleVerifierFrames(String owner, MethodNode method, String superName, List<String> interfaceNames, boolean isInterface)
	{
		final Type currentClass = Type.getObjectType(Objects.requireNonNull(owner, "owner"));
		final Type currentSuperClass = superName == null ? null : Type.getObjectType(superName);
		final List<Type> interfaces = interfaceNames == null ? List.of() : interfaceNames.stream().map(Type::getObjectType).collect(Collectors.toList());
		final SimpleVerifier simpleVerifier = new SimpleVerifier(currentClass, currentSuperClass, interfaces, isInterface);
		return getFrames(owner, method, simpleVerifier);
	}

	public static <V extends Value> Optional<Frame<V>[]> getFrames(String owner, MethodNode method, Interpreter<V> interpreter)
	{
		Objects.requireNonNull(owner, "owner");
		Objects.requireNonNull(method, "method");
		Objects.requireNonNull(interpreter, "interpreter");

		try
		{
			return Optional.of(new Analyzer<>(interpreter).analyze(owner, method));
		}
		catch (AnalyzerException e)
		{
			log.error("Failed to analyze: {}.{} {}", owner, method.name, method.desc, e);
			return Optional.empty();
		}
	}

	public static boolean isMethodValid(String owner, MethodNode method)
	{
		final Analyzer<BasicValue> analyzer = new Analyzer<>(new BasicVerifier());
		try
		{
			analyzer.analyze(owner, method);
			return true;
		}
		catch (AnalyzerException e)
		{
			return false;
		}
	}

	/**
	 * Validate data flow
	 *
	 * @param classNode the class file
	 */
	public static boolean validateDataFlow(ClassNode classNode)
	{
		return validateDataFlow(classNode, false);
	}

	/**
	 * Validate data flow
	 *
	 * @param classNode the class file
	 * @param printSuccess whether to print if successfully
	 */
	public static boolean validateDataFlow(ClassNode classNode, boolean printSuccess)
	{
		Objects.requireNonNull(classNode, "Class node");

		try
		{
			classNode.accept(new CheckClassAdapter(new NonLoadingClassWriter(0), true));
			if (printSuccess)
			{
				log.info("Class: {} passed validation", classNode.name);
			}
			return true;
		}
		catch (Exception ex)
		{
			log.warn("Class: {} failed validation", classNode.name, ex);
			return false;
		}
	}

	/**
	 *  Create a member key
	 *
	 *  this is used to create a unique key for a field or method
	 *
	 * @param owner the class owner
	 * @param name the field or method name
	 * @param desc the field or method descriptor
	 * @return unique member key
	 */
	public static MemberKey memberKey(String owner, String name, String desc)
	{
		return new MemberKey(owner, name, desc);
	}
}