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
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

@RequiredArgsConstructor
@Getter
public class WrappedMethodNode
{
	@NonNull
	private final ClassNode owner;
	@NonNull
	private final MethodNode methodNode;

	public String getName()
	{
		return methodNode.name;
	}

	public String getDesc()
	{
		return methodNode.desc;
	}

	public int getAccess()
	{
		return methodNode.access;
	}

	/**
	 * Returns a live view over this method's instruction list.
	 * Operations on the returned object mutate this method immediately.
	 */
	public WrappedInsnList instructionList()
	{
		return new WrappedInsnList(methodNode.instructions);
	}

	public Stream<WrappedInstruction> instructions()
	{
		return StreamSupport.stream(Spliterators.spliteratorUnknownSize(instructionIterator(), Spliterator.ORDERED), false);
	}

	public Iterator<WrappedInstruction> instructionIterator()
	{
		final Iterator<AbstractInsnNode> iterator = methodNode.instructions.iterator();
		return new Iterator<>()
		{
			@Override
			public boolean hasNext()
			{
				return iterator.hasNext();
			}

			@Override
			public WrappedInstruction next()
			{
				return new WrappedInstruction(WrappedMethodNode.this, iterator.next());
			}
		};
	}
}