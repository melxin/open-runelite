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
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ClassQuery extends AbstractQuery<ClassNode, ClassQuery>
{
	private final JarEntryGroup jarEntryGroup;

	public ClassQuery(JarEntryGroup jarEntryGroup)
	{
		this.jarEntryGroup = jarEntryGroup;
	}

	@Override
	protected List<ClassNode> all(Predicate<? super ClassNode> filter)
	{
		return jarEntryGroup.getClassNodes()
			.stream()
			.filter(filter)
			.collect(Collectors.toList());
	}

	// Names and packages

	public ClassQuery nameEquals(String name)
	{
		return and(Predicates.classNameEquals(name));
	}

	public ClassQuery nameEquals(String... names)
	{
		return and(Predicates.classNameEquals(names));
	}

	public ClassQuery nameEquals(Collection<String> names)
	{
		return and(Predicates.classNameEquals(names));
	}

	public ClassQuery nameEqualsIgnoreCase(String name)
	{
		return and(Predicates.classNameEqualsIgnoreCase(name));
	}

	public ClassQuery nameEqualsIgnoreCase(String... names)
	{
		return and(Predicates.classNameEqualsIgnoreCase(names));
	}

	public ClassQuery nameEqualsIgnoreCase(Collection<String> names)
	{
		return and(Predicates.classNameEqualsIgnoreCase(names));
	}

	public ClassQuery nameContains(String text)
	{
		return and(Predicates.classNameContains(text));
	}

	public ClassQuery nameContains(String... texts)
	{
		return and(Predicates.classNameContains(texts));
	}

	public ClassQuery nameContains(Collection<String> texts)
	{
		return and(Predicates.classNameContains(texts));
	}

	public ClassQuery nameStartsWith(String prefix)
	{
		return and(Predicates.classNameStartsWith(prefix));
	}

	public ClassQuery nameStartsWith(String prefix, boolean caseSensitive)
	{
		return and(Predicates.classNameStartsWith(prefix, caseSensitive));
	}

	public ClassQuery nameStartsWith(String... prefixes)
	{
		return and(Predicates.classNameStartsWith(prefixes));
	}

	public ClassQuery nameStartsWith(String[] prefixes, boolean caseSensitive)
	{
		return and(Predicates.classNameStartsWith(prefixes, caseSensitive));
	}

	public ClassQuery nameStartsWith(Collection<String> prefixes)
	{
		return and(Predicates.classNameStartsWith(prefixes));
	}

	public ClassQuery nameStartsWith(Collection<String> prefixes, boolean caseSensitive)
	{
		return and(Predicates.classNameStartsWith(prefixes, caseSensitive));
	}

	public ClassQuery nameEndsWith(String suffix)
	{
		return and(Predicates.classNameEndsWith(suffix));
	}

	public ClassQuery nameEndsWith(String suffix, boolean caseSensitive)
	{
		return and(Predicates.classNameEndsWith(suffix, caseSensitive));
	}

	public ClassQuery nameEndsWith(String... suffixes)
	{
		return and(Predicates.classNameEndsWith(suffixes));
	}

	public ClassQuery nameEndsWith(String[] suffixes, boolean caseSensitive)
	{
		return and(Predicates.classNameEndsWith(suffixes, caseSensitive));
	}

	public ClassQuery nameEndsWith(Collection<String> suffixes)
	{
		return and(Predicates.classNameEndsWith(suffixes));
	}

	public ClassQuery nameEndsWith(Collection<String> suffixes, boolean caseSensitive)
	{
		return and(Predicates.classNameEndsWith(suffixes, caseSensitive));
	}

	/**
	 * Uses JVM internal package notation, e.g. "java/util".
	 */
	public ClassQuery packageEquals(String internalPackageName)
	{
		return and(Predicates.packageEquals(internalPackageName));
	}

	public ClassQuery packageContains(String text)
	{
		return and(Predicates.packageContains(text));
	}

	// Hierarchy

	/**
	 * Uses a JVM internal class name, e.g. "java/lang/Object".
	 */
	public ClassQuery superNameEquals(String internalName)
	{
		return and(Predicates.superNameEquals(internalName));
	}

	/**
	 * Uses a JVM internal interface name, e.g. "java/io/Serializable".
	 */
	public ClassQuery implementsInterface(String internalName)
	{
		return and(Predicates.implementsInterface(internalName));
	}

	public ClassQuery implementsAnyInterface(String... internalNames)
	{
		return and(Predicates.implementsAnyInterface(internalNames));
	}

	public ClassQuery hasInterfaces()
	{
		return and(Predicates.hasInterfaces());
	}

	public ClassQuery hasNoInterfaces()
	{
		return and(Predicates.hasNoInterfaces());
	}

	// Access flags

	public ClassQuery hasAccess(int accessFlags)
	{
		return and(Predicates.classHasAccess(accessFlags));
	}

	public ClassQuery hasAnyAccess(int accessFlags)
	{
		return and(Predicates.classHasAnyAccess(accessFlags));
	}

	public ClassQuery isPublic()
	{
		return and(Predicates.classIsPublic());
	}

	public ClassQuery isFinal()
	{
		return and(Predicates.classIsFinal());
	}

	public ClassQuery isAbstract()
	{
		return and(Predicates.classIsAbstract());
	}

	public ClassQuery isInterface()
	{
		return and(Predicates.classIsInterface());
	}

	public ClassQuery isAnnotation()
	{
		return and(Predicates.classIsAnnotation());
	}

	public ClassQuery isEnum()
	{
		return and(Predicates.classIsEnum());
	}

	public ClassQuery isSynthetic()
	{
		return and(Predicates.classIsSynthetic());
	}

	public ClassQuery isDeprecated()
	{
		return and(Predicates.classIsDeprecated());
	}

	// Class-file version

	public ClassQuery versionEquals(int version)
	{
		return and(Predicates.classVersionEquals(version));
	}

	public ClassQuery versionAtLeast(int version)
	{
		return and(Predicates.classVersionAtLeast(version));
	}

	public ClassQuery versionAtMost(int version)
	{
		return and(Predicates.classVersionAtMost(version));
	}

	// Members

	public ClassQuery hasFields()
	{
		return and(Predicates.hasFields());
	}

	public ClassQuery hasNoFields()
	{
		return and(Predicates.hasNoFields());
	}

	public ClassQuery fieldCountEquals(int count)
	{
		return and(Predicates.fieldCountEquals(count));
	}

	public ClassQuery hasMethods()
	{
		return and(Predicates.hasMethods());
	}

	public ClassQuery hasNoMethods()
	{
		return and(Predicates.hasNoMethods());
	}

	public ClassQuery methodCountEquals(int count)
	{
		return and(Predicates.methodCountEquals(count));
	}

	public ClassQuery hasField(Predicate<? super FieldNode> predicate)
	{
		return and(Predicates.hasField(predicate));
	}

	public ClassQuery hasMethod(Predicate<? super MethodNode> predicate)
	{
		return and(Predicates.hasMethod(predicate));
	}

	// Annotations

	/**
	 * The descriptor should be in JVM format, e.g. "Ljava/lang/Deprecated;".
	 */
	public ClassQuery hasAnnotation(String descriptor)
	{
		return and(Predicates.hasAnnotation(descriptor));
	}

	public ClassQuery hasVisibleAnnotation(String descriptor)
	{
		return and(Predicates.hasVisibleAnnotation(descriptor));
	}

	public ClassQuery hasInvisibleAnnotation(String descriptor)
	{
		return and(Predicates.hasInvisibleAnnotation(descriptor));
	}
}