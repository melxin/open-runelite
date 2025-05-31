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
import java.util.Objects;

@Getter
public final class MemberKey
{
	private final String owner;
	private final String name;
	private final String descriptor;

	/**
	 * Create a member key
	 *
	 * this is used to create a unique key for a field or method
	 *
	 * @param owner the class owner
	 * @param name the field or method name
	 * @param descriptor the field or method descriptor
	 */
	public MemberKey(String owner, String name, String descriptor)
	{
		this.owner = Objects.requireNonNull(owner, "owner");
		this.name = Objects.requireNonNull(name, "name");
		this.descriptor = Objects.requireNonNull(descriptor, "descriptor");
	}

	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
		{
			return true;
		}

		if (!(obj instanceof MemberKey))
		{
			return false;
		}

		final MemberKey other = (MemberKey) obj;
		return owner.equals(other.owner)
			&& name.equals(other.name)
			&& descriptor.equals(other.descriptor);
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(owner, name, descriptor);
	}
}