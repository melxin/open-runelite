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
package net.melxin.asm.api.utils;

import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import java.util.Objects;
import java.util.function.Predicate;


public final class InsnListBuilder
{
	private final InsnList instructions = new InsnList();

	public InsnListBuilder add(AbstractInsnNode instruction)
	{
		instructions.add(Objects.requireNonNull(instruction, "instruction"));
		return this;
	}

	public InsnListBuilder addAll(Iterable<? extends AbstractInsnNode> nodes)
	{
		Objects.requireNonNull(nodes, "nodes").forEach(this::add);
		return this;
	}

	public InsnListBuilder addIf(AbstractInsnNode instruction, Predicate<? super AbstractInsnNode> filter)
	{
		Objects.requireNonNull(instruction, "instruction");

		if (Objects.requireNonNull(filter, "filter").test(instruction))
		{
			add(instruction);
		}
		return this;
	}

	public InsnListBuilder filter(Iterable<? extends AbstractInsnNode> nodes, Predicate<? super AbstractInsnNode> filter)
	{
		Objects.requireNonNull(filter, "filter");

		for (AbstractInsnNode node : Objects.requireNonNull(nodes, "nodes"))
		{
			addIf(node, filter);
		}
		return this;
	}

	/**
	 * Combines two filters using logical OR.
	 */
	public static Predicate<AbstractInsnNode> or(Predicate<? super AbstractInsnNode> first, Predicate<? super AbstractInsnNode> second)
	{
		Objects.requireNonNull(first, "first");
		Objects.requireNonNull(second, "second");
		return instruction -> first.test(instruction) || second.test(instruction);
	}

	/**
	 * Removes instructions matching the filter from this builder.
	 */
	public InsnListBuilder removeIf(Predicate<? super AbstractInsnNode> filter)
	{
		Objects.requireNonNull(filter, "filter");

		for (AbstractInsnNode instruction = instructions.getFirst();
			instruction != null; )
		{
			AbstractInsnNode next = instruction.getNext();

			if (filter.test(instruction))
			{
				instructions.remove(instruction);
			}

			instruction = next;
		}
		return this;
	}

	public InsnList build()
	{
		return instructions;
	}
}