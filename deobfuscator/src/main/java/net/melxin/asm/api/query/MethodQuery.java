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
package net.melxin.asm.api.query;

import net.melxin.asm.api.commons.Predicates;
import net.melxin.asm.api.query.abstraction.AbstractQuery;
import net.melxin.asm.transformer.JarEntryGroup;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class MethodQuery extends AbstractQuery<MethodNode, MethodQuery>
{
	private final JarEntryGroup jarEntryGroup;

	public MethodQuery(JarEntryGroup jarEntryGroup)
	{
		this.jarEntryGroup = jarEntryGroup;
	}

	@Override
	protected List<MethodNode> all(Predicate<? super MethodNode> filter)
	{
		return jarEntryGroup.getAllMethods()
			.stream()
			.filter(filter)
			.collect(Collectors.toList());
	}

	// Name matching

	public MethodQuery nameEquals(String name)
	{
		return and(Predicates.methodNameEquals(name));
	}

	public MethodQuery nameEquals(String... names)
	{
		return and(Predicates.methodNameEquals(names));
	}

	public MethodQuery nameEquals(Collection<String> names)
	{
		return and(Predicates.methodNameEquals(names));
	}

	public MethodQuery nameEqualsIgnoreCase(String name)
	{
		return and(Predicates.methodNameEqualsIgnoreCase(name));
	}

	public MethodQuery nameEqualsIgnoreCase(String... names)
	{
		return and(Predicates.methodNameEqualsIgnoreCase(names));
	}

	public MethodQuery nameEqualsIgnoreCase(Collection<String> names)
	{
		return and(Predicates.methodNameEqualsIgnoreCase(names));
	}

	public MethodQuery nameContains(String text)
	{
		return and(Predicates.methodNameContains(text));
	}

	public MethodQuery nameContains(String... texts)
	{
		return and(Predicates.methodNameContains(texts));
	}

	public MethodQuery nameContains(Collection<String> texts)
	{
		return and(Predicates.methodNameContains(texts));
	}

	public MethodQuery nameStartsWith(String prefix)
	{
		return and(Predicates.methodNameStartsWith(prefix));
	}

	public MethodQuery nameStartsWith(String prefix, boolean caseSensitive)
	{
		return and(Predicates.methodNameStartsWith(prefix, caseSensitive));
	}

	public MethodQuery nameStartsWith(String... prefixes)
	{
		return and(Predicates.methodNameStartsWith(prefixes));
	}

	public MethodQuery nameStartsWith(String[] prefixes, boolean caseSensitive)
	{
		return and(Predicates.methodNameStartsWith(prefixes, caseSensitive));
	}

	public MethodQuery nameStartsWith(Collection<String> prefixes)
	{
		return and(Predicates.methodNameStartsWith(prefixes));
	}

	public MethodQuery nameStartsWith(Collection<String> prefixes, boolean caseSensitive)
	{
		return and(Predicates.methodNameStartsWith(prefixes, caseSensitive));
	}

	public MethodQuery nameEndsWith(String suffix)
	{
		return and(Predicates.methodNameEndsWith(suffix));
	}

	public MethodQuery nameEndsWith(String suffix, boolean caseSensitive)
	{
		return and(Predicates.methodNameEndsWith(suffix, caseSensitive));
	}

	public MethodQuery nameEndsWith(String... suffixes)
	{
		return and(Predicates.methodNameEndsWith(suffixes));
	}

	public MethodQuery nameEndsWith(String[] suffixes, boolean caseSensitive)
	{
		return and(Predicates.methodNameEndsWith(suffixes, caseSensitive));
	}

	public MethodQuery nameEndsWith(Collection<String> suffixes)
	{
		return and(Predicates.methodNameEndsWith(suffixes));
	}

	public MethodQuery nameEndsWith(Collection<String> suffixes, boolean caseSensitive)
	{
		return and(Predicates.methodNameEndsWith(suffixes, caseSensitive));
	}

	// Descriptor matching

	public MethodQuery descEquals(String descriptor)
	{
		return and(Predicates.methodDescEquals(descriptor));
	}

	public MethodQuery descEquals(String... descriptors)
	{
		return and(Predicates.methodDescEquals(descriptors));
	}

	public MethodQuery descEquals(Collection<String> descriptors)
	{
		return and(Predicates.methodDescEquals(descriptors));
	}

	public MethodQuery descContains(String text)
	{
		return and(Predicates.methodDescContains(text));
	}

	public MethodQuery descContains(String... texts)
	{
		return and(Predicates.methodDescContains(texts));
	}

	public MethodQuery descContains(Collection<String> texts)
	{
		return and(Predicates.methodDescContains(texts));
	}

	public MethodQuery descStartsWith(String prefix)
	{
		return and(Predicates.methodDescStartsWith(prefix));
	}

	public MethodQuery descStartsWith(String prefix, boolean caseSensitive)
	{
		return and(Predicates.methodDescStartsWith(prefix, caseSensitive));
	}

	public MethodQuery descStartsWith(String... prefixes)
	{
		return and(Predicates.methodDescStartsWith(prefixes));
	}

	public MethodQuery descStartsWith(String[] prefixes, boolean caseSensitive)
	{
		return and(Predicates.methodDescStartsWith(prefixes, caseSensitive));
	}

	public MethodQuery descStartsWith(Collection<String> prefixes)
	{
		return and(Predicates.methodDescStartsWith(prefixes));
	}

	public MethodQuery descStartsWith(Collection<String> prefixes, boolean caseSensitive)
	{
		return and(Predicates.methodDescStartsWith(prefixes, caseSensitive));
	}

	public MethodQuery descEndsWith(String suffix)
	{
		return and(Predicates.methodDescEndsWith(suffix));
	}

	public MethodQuery descEndsWith(String suffix, boolean caseSensitive)
	{
		return and(Predicates.methodDescEndsWith(suffix, caseSensitive));
	}

	public MethodQuery descEndsWith(String... suffixes)
	{
		return and(Predicates.methodDescEndsWith(suffixes));
	}

	public MethodQuery descEndsWith(String[] suffixes, boolean caseSensitive)
	{
		return and(Predicates.methodDescEndsWith(suffixes, caseSensitive));
	}

	public MethodQuery descEndsWith(Collection<String> suffixes)
	{
		return and(Predicates.methodDescEndsWith(suffixes));
	}

	public MethodQuery descEndsWith(Collection<String> suffixes, boolean caseSensitive)
	{
		return and(Predicates.methodDescEndsWith(suffixes, caseSensitive));
	}

	// Return and parameter types

	public MethodQuery returnTypeEquals(String descriptor)
	{
		return and(Predicates.returnTypeEquals(descriptor));
	}

	public MethodQuery returnTypeEquals(Type type)
	{
		return and(Predicates.returnTypeEquals(type));
	}

	public MethodQuery parameterCountEquals(int count)
	{
		return and(Predicates.parameterCountEquals(count));
	}

	public MethodQuery parameterCountAtLeast(int count)
	{
		return and(Predicates.parameterCountAtLeast(count));
	}

	public MethodQuery parameterTypeEquals(int index, String descriptor)
	{
		return and(Predicates.parameterTypeEquals(index, descriptor));
	}

	public MethodQuery parameterTypeEquals(int index, Type type)
	{
		return and(Predicates.parameterTypeEquals(index, type));
	}

	// Access flags

	public MethodQuery hasAccess(int accessFlags)
	{
		return and(Predicates.methodHasAccess(accessFlags));
	}

	public MethodQuery hasAnyAccess(int accessFlags)
	{
		return and(Predicates.methodHasAnyAccess(accessFlags));
	}

	public MethodQuery isPublic()
	{
		return and(Predicates.methodIsPublic());
	}

	public MethodQuery isPrivate()
	{
		return and(Predicates.methodIsPrivate());
	}

	public MethodQuery isProtected()
	{
		return and(Predicates.methodIsProtected());
	}

	public MethodQuery isStatic()
	{
		return and(Predicates.methodIsStatic());
	}

	public MethodQuery isFinal()
	{
		return and(Predicates.methodIsFinal());
	}

	public MethodQuery isAbstract()
	{
		return and(Predicates.methodIsAbstract());
	}

	public MethodQuery isNative()
	{
		return and(Predicates.methodIsNative());
	}

	public MethodQuery isSynchronized()
	{
		return and(Predicates.methodIsSynchronized());
	}

	public MethodQuery isBridge()
	{
		return and(Predicates.methodIsBridge());
	}

	public MethodQuery isSynthetic()
	{
		return and(Predicates.methodIsSynthetic());
	}

	public MethodQuery isConstructor()
	{
		return and(Predicates.isConstructor());
	}

	public MethodQuery isClassInitializer()
	{
		return and(Predicates.isClassInitializer());
	}

	// Instructions

	public MethodQuery minimalInstructionSize(int size)
	{
		return and(method -> method != null && method.instructions != null && method.instructions.size() >= size);
	}

	public MethodQuery instructionSize(int size)
	{
		return and(method -> method != null && method.instructions != null && method.instructions.size() == size);
	}

	public MethodQuery containsInstruction(int opcode)
	{
		return and(method ->
		{
			if (method == null || method.instructions == null)
			{
				return false;
			}

			for (AbstractInsnNode instruction : method.instructions)
			{
				if (instruction != null && instruction.getOpcode() == opcode)
				{
					return true;
				}
			}
			return false;
		});
	}

	public MethodQuery containsInstructions(int... opcodes)
	{
		if (opcodes == null || opcodes.length == 0)
		{
			return and(method -> false);
		}

		int[] pattern = opcodes.clone();

		// Build KMP failure table: longest proper prefix that is also a suffix.
		int[] failure = new int[pattern.length];
		for (int i = 1, prefix = 0; i < pattern.length; i++)
		{
			while (prefix > 0 && pattern[i] != pattern[prefix])
			{
				prefix = failure[prefix - 1];
			}

			if (pattern[i] == pattern[prefix])
			{
				prefix++;
			}

			failure[i] = prefix;
		}

		return and(method ->
		{
			if (method == null || method.instructions == null)
			{
				return false;
			}

			int matched = 0;

			for (AbstractInsnNode instruction : method.instructions)
			{
				int opcode = instruction.getOpcode();

				// Ignore labels, line numbers, and frames.
				if (opcode < 0)
				{
					continue;
				}

				while (matched > 0 && opcode != pattern[matched])
				{
					matched = failure[matched - 1];
				}

				if (opcode == pattern[matched] && ++matched == pattern.length)
				{
					return true;
				}
			}

			return false;
		});
	}

	public MethodQuery containsAnyInstruction(int... opcodes)
	{
		if (opcodes == null || opcodes.length == 0)
		{
			return and(method -> false);
		}

		return and(method ->
		{
			if (method == null || method.instructions == null)
			{
				return false;
			}

			for (AbstractInsnNode instruction : method.instructions)
			{
				int instructionOpcode = instruction.getOpcode();

				for (int opcode : opcodes)
				{
					if (instructionOpcode == opcode)
					{
						return true;
					}
				}
			}

			return false;
		});
	}
}