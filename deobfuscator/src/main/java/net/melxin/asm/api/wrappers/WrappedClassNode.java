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
package net.melxin.asm.api.wrappers;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

@RequiredArgsConstructor
@Getter
public class WrappedClassNode
{
	@NonNull
	private final ClassNode classNode;

	public String getName()
	{
		return classNode.name;
	}

	/**
	 * TODO: fix this across the whole group
	 *
	 * @param newName
	 */
	public void rename(String newName)
	{

		final String oldName = classNode.name;
		if (oldName.equals(newName))
		{
			return;
		}

		org.objectweb.asm.commons.Remapper remapper = new org.objectweb.asm.commons.Remapper()
		{
			@Override
			public String map(String internalName)
			{

				return oldName.equals(internalName) ? newName : internalName;
			}
		};

		final ClassNode remappedClassNode = new ClassNode(Opcodes.ASM9);
		classNode.accept(new ClassRemapper(remappedClassNode, remapper));

		classNode.version = remappedClassNode.version;
		classNode.access = remappedClassNode.access;
		classNode.name = remappedClassNode.name;
		classNode.signature = remappedClassNode.signature;
		classNode.superName = remappedClassNode.superName;

		classNode.interfaces = remappedClassNode.interfaces;
		classNode.sourceFile = remappedClassNode.sourceFile;
		classNode.sourceDebug = remappedClassNode.sourceDebug;
		classNode.module = remappedClassNode.module;
		classNode.outerClass = remappedClassNode.outerClass;
		classNode.outerMethod = remappedClassNode.outerMethod;
		classNode.outerMethodDesc = remappedClassNode.outerMethodDesc;

		classNode.visibleAnnotations = remappedClassNode.visibleAnnotations;
		classNode.invisibleAnnotations = remappedClassNode.invisibleAnnotations;
		classNode.visibleTypeAnnotations = remappedClassNode.visibleTypeAnnotations;
		classNode.invisibleTypeAnnotations = remappedClassNode.invisibleTypeAnnotations;
		classNode.attrs = remappedClassNode.attrs;

		classNode.innerClasses = remappedClassNode.innerClasses;
		classNode.nestHostClass = remappedClassNode.nestHostClass;
		classNode.nestMembers = remappedClassNode.nestMembers;
		classNode.permittedSubclasses = remappedClassNode.permittedSubclasses;
		classNode.recordComponents = remappedClassNode.recordComponents;

		classNode.fields = remappedClassNode.fields;
		classNode.methods = remappedClassNode.methods;
	}

	public List<WrappedFieldNode> getFields()
	{
		return getFields(x -> true);
	}

	public List<WrappedFieldNode> getFields(Predicate<? super FieldNode> filter)
	{
		return classNode.fields.stream()
			.filter(filter)
			.map(field -> new WrappedFieldNode(classNode, field))
			.collect(Collectors.toList());
	}

	public List<WrappedMethodNode> getMethods()
	{
		return getMethods(x -> true);
	}

	public List<WrappedMethodNode> getMethods(Predicate<? super MethodNode> filter)
	{
		return classNode.methods.stream()
			.filter(filter)
			.map(method -> new WrappedMethodNode(classNode, method))
			.collect(Collectors.toList());
	}

	// Other

	@Nullable
	public WrappedFieldNode getField(String name)
	{
		return getField(x -> x.name.equals(name));
	}

	@Nullable
	public WrappedFieldNode getField(Predicate<? super FieldNode> filter)
	{
		return classNode.fields.stream()
			.filter(filter)
			.map(field -> new WrappedFieldNode(classNode, field))
			.findAny()
			.orElse(null);
	}

	@Nullable
	public WrappedMethodNode getMethod(String name)
	{
		return getMethod(x -> x.name.equals(name));
	}

	@Nullable
	public WrappedMethodNode getMethod(Predicate<? super MethodNode> filter)
	{
		return classNode.methods.stream()
			.filter(filter)
			.map(method -> new WrappedMethodNode(classNode, method))
			.findAny()
			.orElse(null);
	}
}