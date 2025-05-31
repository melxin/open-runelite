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
package net.melxin.asm.transformer.unused;

import lombok.extern.slf4j.Slf4j;
import net.melxin.asm.api.wrappers.WrappedClassNode;
import net.melxin.asm.api.wrappers.WrappedInsnList;
import net.melxin.asm.api.wrappers.WrappedMethodNode;
import net.melxin.asm.transformer.JarEntryGroup;
import net.melxin.asm.transformer.JarEntryTransformer;

@Slf4j
public class ExampleWrappedTransformer implements JarEntryTransformer
{
	@Override
	public void transform(JarEntryGroup jarEntryGroup)
	{
		int transformedCount = 0;

		for (WrappedClassNode classNode : jarEntryGroup.getWrappedClassNodes())
		{
			if (!classNode.getName().equalsIgnoreCase("Client"))
			{
				continue;
			}

			for (WrappedMethodNode method : classNode.getMethods())
			{
				if (!method.getName().equals("init"))
				{
					continue;
				}
				WrappedInsnList instructions = method.instructionList();
				if (instructions == null)
				{
					continue;
				}

				instructions.atBeginning()
					.ldc("Example begin")
					.pop();

				transformedCount++;
			}
		}
		log.info("transformed {} methods", transformedCount);
	}
}