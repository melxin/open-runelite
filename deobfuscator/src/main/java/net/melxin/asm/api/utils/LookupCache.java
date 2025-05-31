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

import lombok.Getter;
import net.melxin.asm.transformer.JarEntryGroup;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

public final class LookupCache
{
	// name, class node
	@Getter
	private final Map<String, ClassNode> classNodes = new HashMap<>();

	// key, field node
	@Getter
	private final Map<MemberKey, FieldNode> fields = new HashMap<>();

	// key, method node
	@Getter
	private final Map<MemberKey, MethodNode> methods = new HashMap<>();

	public LookupCache(JarEntryGroup jarEntryGroup)
	{
		for (ClassNode classNode : jarEntryGroup.getClassNodes())
		{
			classNodes.put(classNode.name, classNode);
			for (FieldNode field : classNode.fields)
			{
				fields.put(new MemberKey(classNode.name, field.name, field.desc), field);
			}

			for (MethodNode method : classNode.methods)
			{
				methods.put(new MemberKey(classNode.name, method.name, method.desc), method);
			}
		}
	}

	@Nullable
	public ClassNode findClass(String name)
	{
		Objects.requireNonNull(name, "name");
		return classNodes.get(name);
	}

	@Nullable
	public FieldNode findField(String owner, String name, String desc)
	{
		Objects.requireNonNull(owner, "owner");
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(desc, "desc");
		return fields.get(new MemberKey(owner, name, desc));
	}

	@Nullable
	public MethodNode findMethod(String owner, String name, String desc)
	{
		Objects.requireNonNull(owner, "owner");
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(desc, "desc");
		return methods.get(new MemberKey(owner, name, desc));
	}
}