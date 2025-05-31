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
import org.objectweb.asm.tree.FieldNode;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class FieldQuery extends AbstractQuery<FieldNode, FieldQuery>
{
	private final JarEntryGroup jarEntryGroup;

	public FieldQuery(JarEntryGroup jarEntryGroup)
	{
		this.jarEntryGroup = jarEntryGroup;
	}

	@Override
	protected List<FieldNode> all(Predicate<? super FieldNode> filter)
	{
		return jarEntryGroup.getAllFields()
			.stream()
			.filter(filter)
			.collect(Collectors.toList());
	}

	// Name matching

	public FieldQuery nameEquals(String name)
	{
		return and(Predicates.fieldNameEquals(name));
	}

	public FieldQuery nameEquals(String... names)
	{
		return and(Predicates.fieldNameEquals(names));
	}

	public FieldQuery nameEquals(Collection<String> names)
	{
		return and(Predicates.fieldNameEquals(names));
	}

	public FieldQuery nameEqualsIgnoreCase(String name)
	{
		return and(Predicates.fieldNameEqualsIgnoreCase(name));
	}

	public FieldQuery nameEqualsIgnoreCase(String... names)
	{
		return and(Predicates.fieldNameEqualsIgnoreCase(names));
	}

	public FieldQuery nameEqualsIgnoreCase(Collection<String> names)
	{
		return and(Predicates.fieldNameEqualsIgnoreCase(names));
	}

	public FieldQuery nameContains(String text)
	{
		return and(Predicates.fieldNameContains(text));
	}

	public FieldQuery nameContains(String... texts)
	{
		return and(Predicates.fieldNameContains(texts));
	}

	public FieldQuery nameContains(Collection<String> texts)
	{
		return and(Predicates.fieldNameContains(texts));
	}

	public FieldQuery nameStartsWith(String prefix)
	{
		return and(Predicates.fieldNameStartsWith(prefix));
	}

	public FieldQuery nameStartsWith(String prefix, boolean caseSensitive)
	{
		return and(Predicates.fieldNameStartsWith(prefix, caseSensitive));
	}

	public FieldQuery nameStartsWith(String... prefixes)
	{
		return and(Predicates.fieldNameStartsWith(prefixes));
	}

	public FieldQuery nameStartsWith(String[] prefixes, boolean caseSensitive)
	{
		return and(Predicates.fieldNameStartsWith(prefixes, caseSensitive));
	}

	public FieldQuery nameStartsWith(Collection<String> prefixes)
	{
		return and(Predicates.fieldNameStartsWith(prefixes));
	}

	public FieldQuery nameStartsWith(Collection<String> prefixes, boolean caseSensitive)
	{
		return and(Predicates.fieldNameStartsWith(prefixes, caseSensitive));
	}

	public FieldQuery nameEndsWith(String suffix)
	{
		return and(Predicates.fieldNameEndsWith(suffix));
	}

	public FieldQuery nameEndsWith(String suffix, boolean caseSensitive)
	{
		return and(Predicates.fieldNameEndsWith(suffix, caseSensitive));
	}

	public FieldQuery nameEndsWith(String... suffixes)
	{
		return and(Predicates.fieldNameEndsWith(suffixes));
	}

	public FieldQuery nameEndsWith(String[] suffixes, boolean caseSensitive)
	{
		return and(Predicates.fieldNameEndsWith(suffixes, caseSensitive));
	}

	public FieldQuery nameEndsWith(Collection<String> suffixes)
	{
		return and(Predicates.fieldNameEndsWith(suffixes));
	}

	public FieldQuery nameEndsWith(Collection<String> suffixes, boolean caseSensitive)
	{
		return and(Predicates.fieldNameEndsWith(suffixes, caseSensitive));
	}

	// Descriptor matching

	public FieldQuery descEquals(String descriptor)
	{
		return and(Predicates.fieldDescEquals(descriptor));
	}

	public FieldQuery descEquals(String... descriptors)
	{
		return and(Predicates.fieldDescEquals(descriptors));
	}

	public FieldQuery descEquals(Collection<String> descriptors)
	{
		return and(Predicates.fieldDescEquals(descriptors));
	}

	public FieldQuery descContains(String text)
	{
		return and(Predicates.fieldDescContains(text));
	}

	public FieldQuery descContains(String... texts)
	{
		return and(Predicates.fieldDescContains(texts));
	}

	public FieldQuery descContains(Collection<String> texts)
	{
		return and(Predicates.fieldDescContains(texts));
	}

	public FieldQuery descStartsWith(String prefix)
	{
		return and(Predicates.fieldDescStartsWith(prefix));
	}

	public FieldQuery descStartsWith(String prefix, boolean caseSensitive)
	{
		return and(Predicates.fieldDescStartsWith(prefix, caseSensitive));
	}

	public FieldQuery descStartsWith(String... prefixes)
	{
		return and(Predicates.fieldDescStartsWith(prefixes));
	}

	public FieldQuery descStartsWith(String[] prefixes, boolean caseSensitive)
	{
		return and(Predicates.fieldDescStartsWith(prefixes, caseSensitive));
	}

	public FieldQuery descStartsWith(Collection<String> prefixes)
	{
		return and(Predicates.fieldDescStartsWith(prefixes));
	}

	public FieldQuery descStartsWith(Collection<String> prefixes, boolean caseSensitive)
	{
		return and(Predicates.fieldDescStartsWith(prefixes, caseSensitive));
	}

	public FieldQuery descEndsWith(String suffix)
	{
		return and(Predicates.fieldDescEndsWith(suffix));
	}

	public FieldQuery descEndsWith(String suffix, boolean caseSensitive)
	{
		return and(Predicates.fieldDescEndsWith(suffix, caseSensitive));
	}

	public FieldQuery descEndsWith(String... suffixes)
	{
		return and(Predicates.fieldDescEndsWith(suffixes));
	}

	public FieldQuery descEndsWith(String[] suffixes, boolean caseSensitive)
	{
		return and(Predicates.fieldDescEndsWith(suffixes, caseSensitive));
	}

	public FieldQuery descEndsWith(Collection<String> suffixes)
	{
		return and(Predicates.fieldDescEndsWith(suffixes));
	}

	public FieldQuery descEndsWith(Collection<String> suffixes, boolean caseSensitive)
	{
		return and(Predicates.fieldDescEndsWith(suffixes, caseSensitive));
	}

	// Type matching

	public FieldQuery typeEquals(String descriptor)
	{
		return and(Predicates.fieldTypeEquals(descriptor));
	}

	public FieldQuery typeEquals(Type type)
	{
		return and(Predicates.fieldTypeEquals(type));
	}

	// Access flags

	public FieldQuery hasAccess(int accessFlags)
	{
		return and(Predicates.fieldHasAccess(accessFlags));
	}

	public FieldQuery hasAnyAccess(int accessFlags)
	{
		return and(Predicates.fieldHasAnyAccess(accessFlags));
	}

	public FieldQuery isPublic()
	{
		return and(Predicates.fieldIsPublic());
	}

	public FieldQuery isPrivate()
	{
		return and(Predicates.fieldIsPrivate());
	}

	public FieldQuery isProtected()
	{
		return and(Predicates.fieldIsProtected());
	}

	public FieldQuery isStatic()
	{
		return and(Predicates.fieldIsStatic());
	}

	public FieldQuery isFinal()
	{
		return and(Predicates.fieldIsFinal());
	}

	public FieldQuery isSynthetic()
	{
		return and(Predicates.fieldIsSynthetic());
	}

	public FieldQuery isEnum()
	{
		return and(Predicates.fieldIsEnum());
	}

	// Constant values

	public FieldQuery hasConstantValue()
	{
		return and(Predicates.fieldHasConstantValue());
	}

	public FieldQuery fieldConstantEquals(Object expected)
	{
		return and(Predicates.fieldConstantEquals(expected));
	}
}