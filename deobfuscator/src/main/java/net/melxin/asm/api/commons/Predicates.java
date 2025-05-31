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
package net.melxin.asm.api.commons;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;

public final class Predicates
{
	private Predicates()
	{
	}

	// Class names

	public static Predicate<ClassNode> classNameEquals(String name)
	{
		return equals(clazz -> clazz.name, name);
	}

	public static Predicate<ClassNode> classNameEquals(String... names)
	{
		return equalsAny(clazz -> clazz.name, names);
	}

	public static Predicate<ClassNode> classNameEquals(Collection<String> names)
	{
		return equalsAny(clazz -> clazz.name, names);
	}

	public static Predicate<ClassNode> classNameEqualsIgnoreCase(String name)
	{
		return equalsIgnoreCase(clazz -> clazz.name, name);
	}

	public static Predicate<ClassNode> classNameEqualsIgnoreCase(String... names)
	{
		return equalsAnyIgnoreCase(clazz -> clazz.name, names);
	}

	public static Predicate<ClassNode> classNameEqualsIgnoreCase(Collection<String> names)
	{
		return equalsAnyIgnoreCase(clazz -> clazz.name, names);
	}

	public static Predicate<ClassNode> classNameContains(String text)
	{
		return containsIgnoreCase(clazz -> clazz.name, text);
	}

	public static Predicate<ClassNode> classNameContains(String... texts)
	{
		return containsAnyIgnoreCase(clazz -> clazz.name, texts);
	}

	public static Predicate<ClassNode> classNameContains(Collection<String> texts)
	{
		return containsAnyIgnoreCase(clazz -> clazz.name, texts);
	}

	public static Predicate<ClassNode> classNameContainsIgnoreCase(String text)
	{
		return containsIgnoreCase(clazz -> clazz.name, text);
	}

	public static Predicate<ClassNode> classNameContainsIgnoreCase(String... texts)
	{
		return containsAnyIgnoreCase(clazz -> clazz.name, texts);
	}

	public static Predicate<ClassNode> classNameContainsIgnoreCase(Collection<String> texts)
	{
		return containsAnyIgnoreCase(clazz -> clazz.name, texts);
	}

	public static Predicate<ClassNode> classNameStartsWith(String prefix)
	{
		return startsWith(clazz -> clazz.name, prefix, true);
	}

	public static Predicate<ClassNode> classNameStartsWith(String prefix, boolean caseSensitive)
	{
		return startsWith(clazz -> clazz.name, prefix, caseSensitive);
	}

	public static Predicate<ClassNode> classNameStartsWith(String... prefixes)
	{
		return startsWithAny(clazz -> clazz.name, prefixes, true);
	}

	public static Predicate<ClassNode> classNameStartsWith(String[] prefixes, boolean caseSensitive)
	{
		return startsWithAny(clazz -> clazz.name, prefixes, caseSensitive);
	}

	public static Predicate<ClassNode> classNameStartsWith(Collection<String> prefixes)
	{
		return startsWithAny(clazz -> clazz.name, prefixes, true);
	}

	public static Predicate<ClassNode> classNameStartsWith(Collection<String> prefixes, boolean caseSensitive)
	{
		return startsWithAny(clazz -> clazz.name, prefixes, caseSensitive);
	}

	public static Predicate<ClassNode> classNameEndsWith(String suffix)
	{
		return endsWith(clazz -> clazz.name, suffix, true);
	}

	public static Predicate<ClassNode> classNameEndsWith(String suffix, boolean caseSensitive)
	{
		return endsWith(clazz -> clazz.name, suffix, caseSensitive);
	}

	public static Predicate<ClassNode> classNameEndsWith(String... suffixes)
	{
		return endsWithAny(clazz -> clazz.name, suffixes, true);
	}

	public static Predicate<ClassNode> classNameEndsWith(String[] suffixes, boolean caseSensitive)
	{
		return endsWithAny(clazz -> clazz.name, suffixes, caseSensitive);
	}

	public static Predicate<ClassNode> classNameEndsWith(Collection<String> suffixes)
	{
		return endsWithAny(clazz -> clazz.name, suffixes, true);
	}

	public static Predicate<ClassNode> classNameEndsWith(Collection<String> suffixes, boolean caseSensitive)
	{
		return endsWithAny(clazz -> clazz.name, suffixes, caseSensitive);
	}

	public static Predicate<ClassNode> packageEquals(String internalPackageName)
	{
		return clazz -> clazz != null
			&& clazz.name != null
			&& internalPackageName != null
			&& packageName(clazz.name).equals(internalPackageName);
	}

	public static Predicate<ClassNode> packageContains(String text)
	{
		return clazz -> clazz != null
			&& clazz.name != null
			&& text != null
			&& packageName(clazz.name).contains(text);
	}

	// Class hierarchy

	public static Predicate<ClassNode> superNameEquals(String internalName)
	{
		return clazz -> clazz != null
			&& clazz.superName != null
			&& internalName != null
			&& clazz.superName.equals(internalName);
	}

	public static Predicate<ClassNode> implementsInterface(String internalName)
	{
		return clazz -> clazz != null
			&& clazz.interfaces != null
			&& internalName != null
			&& clazz.interfaces.contains(internalName);
	}

	public static Predicate<ClassNode> implementsAnyInterface(String... internalNames)
	{
		return clazz -> clazz != null
			&& clazz.interfaces != null
			&& containsAnyValue(clazz.interfaces, internalNames);
	}

	public static Predicate<ClassNode> hasInterfaces()
	{
		return clazz -> clazz != null
			&& clazz.interfaces != null
			&& !clazz.interfaces.isEmpty();
	}

	public static Predicate<ClassNode> hasNoInterfaces()
	{
		return clazz -> clazz != null && (clazz.interfaces == null || clazz.interfaces.isEmpty());
	}

	// Class access flags

	public static Predicate<ClassNode> classHasAccess(int accessFlags)
	{
		return clazz -> clazz != null && (clazz.access & accessFlags) == accessFlags;
	}

	public static Predicate<ClassNode> classHasAnyAccess(int accessFlags)
	{
		return clazz -> clazz != null && (clazz.access & accessFlags) != 0;
	}

	public static Predicate<ClassNode> classIsPublic()
	{
		return classHasAccess(Opcodes.ACC_PUBLIC);
	}

	public static Predicate<ClassNode> classIsFinal()
	{
		return classHasAccess(Opcodes.ACC_FINAL);
	}

	public static Predicate<ClassNode> classIsAbstract()
	{
		return classHasAccess(Opcodes.ACC_ABSTRACT);
	}

	public static Predicate<ClassNode> classIsInterface()
	{
		return classHasAccess(Opcodes.ACC_INTERFACE);
	}

	public static Predicate<ClassNode> classIsAnnotation()
	{
		return classHasAccess(Opcodes.ACC_ANNOTATION);
	}

	public static Predicate<ClassNode> classIsEnum()
	{
		return classHasAccess(Opcodes.ACC_ENUM);
	}

	public static Predicate<ClassNode> classIsSynthetic()
	{
		return classHasAccess(Opcodes.ACC_SYNTHETIC);
	}

	public static Predicate<ClassNode> classIsDeprecated()
	{
		return clazz -> clazz != null && (clazz.access & Opcodes.ACC_DEPRECATED) != 0;
	}

	// Class version

	public static Predicate<ClassNode> classVersionEquals(int version)
	{
		return clazz -> clazz != null && clazz.version == version;
	}

	public static Predicate<ClassNode> classVersionAtLeast(int version)
	{
		return clazz -> clazz != null && clazz.version >= version;
	}

	public static Predicate<ClassNode> classVersionAtMost(int version)
	{
		return clazz -> clazz != null && clazz.version <= version;
	}

	// Fields and methods

	public static Predicate<ClassNode> hasFields()
	{
		return clazz -> clazz != null && clazz.fields != null && !clazz.fields.isEmpty();
	}

	public static Predicate<ClassNode> hasNoFields()
	{
		return clazz -> clazz != null && (clazz.fields == null || clazz.fields.isEmpty());
	}

	public static Predicate<ClassNode> fieldCountEquals(int count)
	{
		requireNonNegative(count, "count");
		return clazz -> clazz != null && clazz.fields != null
			&& clazz.fields.size() == count;
	}

	public static Predicate<ClassNode> hasMethods()
	{
		return clazz -> clazz != null && clazz.methods != null && !clazz.methods.isEmpty();
	}

	public static Predicate<ClassNode> hasNoMethods()
	{
		return clazz -> clazz != null
			&& (clazz.methods == null || clazz.methods.isEmpty());
	}

	public static Predicate<ClassNode> methodCountEquals(int count)
	{
		requireNonNegative(count, "count");
		return clazz -> clazz != null
			&& clazz.methods != null
			&& clazz.methods.size() == count;
	}

	public static Predicate<ClassNode> hasField(Predicate<? super FieldNode> predicate)
	{
		Objects.requireNonNull(predicate, "predicate");
		return clazz -> clazz != null
			&& clazz.fields != null
			&& clazz.fields.stream().anyMatch(predicate);
	}

	public static Predicate<ClassNode> hasMethod(Predicate<? super MethodNode> predicate)
	{
		Objects.requireNonNull(predicate, "predicate");
		return clazz -> clazz != null
			&& clazz.methods != null
			&& clazz.methods.stream().anyMatch(predicate);
	}

	// Class annotations

	public static Predicate<ClassNode> hasAnnotation(String descriptor)
	{
		Objects.requireNonNull(descriptor, "descriptor");
		return clazz -> hasAnnotationIn(clazz, descriptor);
	}

	public static Predicate<ClassNode> hasVisibleAnnotation(String descriptor)
	{
		Objects.requireNonNull(descriptor, "descriptor");
		return clazz -> clazz != null
			&& containsAnnotation(clazz.visibleAnnotations, descriptor);
	}

	public static Predicate<ClassNode> hasInvisibleAnnotation(String descriptor)
	{
		Objects.requireNonNull(descriptor, "descriptor");
		return clazz -> clazz != null
			&& containsAnnotation(clazz.invisibleAnnotations, descriptor);
	}

	private static boolean hasAnnotationIn(ClassNode clazz, String descriptor)
	{
		return clazz != null
			&& (containsAnnotation(clazz.visibleAnnotations, descriptor)
			|| containsAnnotation(clazz.invisibleAnnotations, descriptor));
	}

	private static boolean containsAnnotation(Collection<AnnotationNode> annotations, String descriptor)
	{
		if (annotations == null || descriptor == null)
		{
			return false;
		}

		for (AnnotationNode annotation : annotations)
		{
			if (annotation != null && descriptor.equals(annotation.desc))
			{
				return true;
			}
		}
		return false;
	}

	private static String packageName(String internalClassName)
	{
		int lastSlash = internalClassName.lastIndexOf('/');
		return lastSlash < 0 ? "" : internalClassName.substring(0, lastSlash);
	}

	// Field names

	public static Predicate<FieldNode> fieldNameEquals(String name)
	{
		return equals(field -> field.name, name);
	}

	public static Predicate<FieldNode> fieldNameEquals(String... names)
	{
		return equalsAny(field -> field.name, names);
	}

	public static Predicate<FieldNode> fieldNameEquals(Collection<String> names)
	{
		return equalsAny(field -> field.name, names);
	}

	public static Predicate<FieldNode> fieldNameEqualsIgnoreCase(String name)
	{
		return equalsIgnoreCase(field -> field.name, name);
	}

	public static Predicate<FieldNode> fieldNameEqualsIgnoreCase(String... names)
	{
		return equalsAnyIgnoreCase(field -> field.name, names);
	}

	public static Predicate<FieldNode> fieldNameEqualsIgnoreCase(Collection<String> names)
	{
		return equalsAnyIgnoreCase(field -> field.name, names);
	}

	public static Predicate<FieldNode> fieldNameContains(String text)
	{
		return containsIgnoreCase(field -> field.name, text);
	}

	public static Predicate<FieldNode> fieldNameContains(String... texts)
	{
		return containsAnyIgnoreCase(field -> field.name, texts);
	}

	public static Predicate<FieldNode> fieldNameContains(Collection<String> texts)
	{
		return containsAnyIgnoreCase(field -> field.name, texts);
	}

	public static Predicate<FieldNode> fieldNameStartsWith(String prefix)
	{
		return startsWith(field -> field.name, prefix, true);
	}

	public static Predicate<FieldNode> fieldNameStartsWith(String prefix, boolean caseSensitive)
	{
		return startsWith(field -> field.name, prefix, caseSensitive);
	}

	public static Predicate<FieldNode> fieldNameStartsWith(String... prefixes)
	{
		return startsWithAny(field -> field.name, prefixes, true);
	}

	public static Predicate<FieldNode> fieldNameStartsWith(String[] prefixes, boolean caseSensitive)
	{
		return startsWithAny(field -> field.name, prefixes, caseSensitive);
	}

	public static Predicate<FieldNode> fieldNameStartsWith(Collection<String> prefixes)
	{
		return startsWithAny(field -> field.name, prefixes, true);
	}

	public static Predicate<FieldNode> fieldNameStartsWith(Collection<String> prefixes, boolean caseSensitive)
	{
		return startsWithAny(field -> field.name, prefixes, caseSensitive);
	}

	public static Predicate<FieldNode> fieldNameEndsWith(String suffix)
	{
		return endsWith(field -> field.name, suffix, true);
	}

	public static Predicate<FieldNode> fieldNameEndsWith(String suffix, boolean caseSensitive)
	{
		return endsWith(field -> field.name, suffix, caseSensitive);
	}

	public static Predicate<FieldNode> fieldNameEndsWith(String... suffixes)
	{
		return endsWithAny(field -> field.name, suffixes, true);
	}

	public static Predicate<FieldNode> fieldNameEndsWith(String[] suffixes, boolean caseSensitive)
	{
		return endsWithAny(field -> field.name, suffixes, caseSensitive);
	}

	public static Predicate<FieldNode> fieldNameEndsWith(Collection<String> suffixes)
	{
		return endsWithAny(field -> field.name, suffixes, true);
	}

	public static Predicate<FieldNode> fieldNameEndsWith(Collection<String> suffixes, boolean caseSensitive)
	{
		return endsWithAny(field -> field.name, suffixes, caseSensitive);
	}

	// Field descriptors and types

	public static Predicate<FieldNode> fieldDescEquals(String descriptor)
	{
		return equals(field -> field.desc, descriptor);
	}

	public static Predicate<FieldNode> fieldDescEquals(String... descriptors)
	{
		return equalsAny(field -> field.desc, descriptors);
	}

	public static Predicate<FieldNode> fieldDescEquals(Collection<String> descriptors)
	{
		return equalsAny(field -> field.desc, descriptors);
	}

	public static Predicate<FieldNode> fieldDescContains(String text)
	{
		return contains(field -> field.desc, text);
	}

	public static Predicate<FieldNode> fieldDescContains(String... texts)
	{
		return containsAny(field -> field.desc, texts);
	}

	public static Predicate<FieldNode> fieldDescContains(Collection<String> texts)
	{
		return containsAny(field -> field.desc, texts);
	}

	public static Predicate<FieldNode> fieldDescStartsWith(String prefix)
	{
		return startsWith(field -> field.desc, prefix, true);
	}

	public static Predicate<FieldNode> fieldDescStartsWith(String prefix, boolean caseSensitive)
	{
		return startsWith(field -> field.desc, prefix, caseSensitive);
	}

	public static Predicate<FieldNode> fieldDescStartsWith(String... prefixes)
	{
		return startsWithAny(field -> field.desc, prefixes, true);
	}

	public static Predicate<FieldNode> fieldDescStartsWith(String[] prefixes, boolean caseSensitive)
	{
		return startsWithAny(field -> field.desc, prefixes, caseSensitive);
	}

	public static Predicate<FieldNode> fieldDescStartsWith(Collection<String> prefixes)
	{
		return startsWithAny(field -> field.desc, prefixes, true);
	}

	public static Predicate<FieldNode> fieldDescStartsWith(Collection<String> prefixes, boolean caseSensitive)
	{
		return startsWithAny(field -> field.desc, prefixes, caseSensitive);
	}

	public static Predicate<FieldNode> fieldDescEndsWith(String suffix)
	{
		return endsWith(field -> field.desc, suffix, true);
	}

	public static Predicate<FieldNode> fieldDescEndsWith(String suffix, boolean caseSensitive)
	{
		return endsWith(field -> field.desc, suffix, caseSensitive);
	}

	public static Predicate<FieldNode> fieldDescEndsWith(String... suffixes)
	{
		return endsWithAny(field -> field.desc, suffixes, true);
	}

	public static Predicate<FieldNode> fieldDescEndsWith(String[] suffixes, boolean caseSensitive)
	{
		return endsWithAny(field -> field.desc, suffixes, caseSensitive);
	}

	public static Predicate<FieldNode> fieldDescEndsWith(Collection<String> suffixes)
	{
		return endsWithAny(field -> field.desc, suffixes, true);
	}

	public static Predicate<FieldNode> fieldDescEndsWith(Collection<String> suffixes, boolean caseSensitive)
	{
		return endsWithAny(field -> field.desc, suffixes, caseSensitive);
	}

	public static Predicate<FieldNode> fieldTypeEquals(String descriptor)
	{
		return fieldDescEquals(descriptor);
	}

	public static Predicate<FieldNode> fieldTypeEquals(Type type)
	{
		return type == null ? field -> false : fieldTypeEquals(type.getDescriptor());
	}

	// Field access flags

	/**
	 * Matches when all supplied access flags are present.
	 */
	public static Predicate<FieldNode> fieldHasAccess(int accessFlags)
	{
		return field -> field != null && (field.access & accessFlags) == accessFlags;
	}

	/**
	 * Matches when at least one supplied access flag is present.
	 */
	public static Predicate<FieldNode> fieldHasAnyAccess(int accessFlags)
	{
		return field -> field != null && (field.access & accessFlags) != 0;
	}

	public static Predicate<FieldNode> fieldIsPublic()
	{
		return fieldHasAccess(Opcodes.ACC_PUBLIC);
	}

	public static Predicate<FieldNode> fieldIsPrivate()
	{
		return fieldHasAccess(Opcodes.ACC_PRIVATE);
	}

	public static Predicate<FieldNode> fieldIsProtected()
	{
		return fieldHasAccess(Opcodes.ACC_PROTECTED);
	}

	public static Predicate<FieldNode> fieldIsStatic()
	{
		return fieldHasAccess(Opcodes.ACC_STATIC);
	}

	public static Predicate<FieldNode> fieldIsFinal()
	{
		return fieldHasAccess(Opcodes.ACC_FINAL);
	}

	public static Predicate<FieldNode> fieldIsSynthetic()
	{
		return fieldHasAccess(Opcodes.ACC_SYNTHETIC);
	}

	public static Predicate<FieldNode> fieldIsEnum()
	{
		return fieldHasAccess(Opcodes.ACC_ENUM);
	}

	// Field values

	public static Predicate<FieldNode> fieldHasConstantValue()
	{
		return field -> field != null && field.value != null;
	}

	public static Predicate<FieldNode> fieldConstantEquals(Object expected)
	{
		return field -> field != null
			&& field.value != null
			&& Objects.equals(field.value, expected);
	}

	// Method names

	public static Predicate<MethodNode> methodNameEquals(String name)
	{
		return equals(method -> method.name, name);
	}

	public static Predicate<MethodNode> methodNameEquals(String... names)
	{
		return equalsAny(method -> method.name, names);
	}

	public static Predicate<MethodNode> methodNameEquals(Collection<String> names)
	{
		return equalsAny(method -> method.name, names);
	}

	public static Predicate<MethodNode> methodNameEqualsIgnoreCase(String name)
	{
		return equalsIgnoreCase(method -> method.name, name);
	}

	public static Predicate<MethodNode> methodNameEqualsIgnoreCase(String... names)
	{
		return equalsAnyIgnoreCase(method -> method.name, names);
	}

	public static Predicate<MethodNode> methodNameEqualsIgnoreCase(Collection<String> names)
	{
		return equalsAnyIgnoreCase(method -> method.name, names);
	}

	public static Predicate<MethodNode> methodNameContains(String text)
	{
		return containsIgnoreCase(method -> method.name, text);
	}

	public static Predicate<MethodNode> methodNameContains(String... texts)
	{
		return containsAnyIgnoreCase(method -> method.name, texts);
	}

	public static Predicate<MethodNode> methodNameContains(Collection<String> texts)
	{
		return containsAnyIgnoreCase(method -> method.name, texts);
	}

	public static Predicate<MethodNode> methodNameStartsWith(String prefix)
	{
		return startsWith(method -> method.name, prefix, true);
	}

	public static Predicate<MethodNode> methodNameStartsWith(String prefix, boolean caseSensitive)
	{
		return startsWith(method -> method.name, prefix, caseSensitive);
	}

	public static Predicate<MethodNode> methodNameStartsWith(String... prefixes)
	{
		return startsWithAny(method -> method.name, prefixes, true);
	}

	public static Predicate<MethodNode> methodNameStartsWith(String[] prefixes, boolean caseSensitive)
	{
		return startsWithAny(method -> method.name, prefixes, caseSensitive);
	}

	public static Predicate<MethodNode> methodNameStartsWith(Collection<String> prefixes)
	{
		return startsWithAny(method -> method.name, prefixes, true);
	}

	public static Predicate<MethodNode> methodNameStartsWith(Collection<String> prefixes, boolean caseSensitive)
	{
		return startsWithAny(method -> method.name, prefixes, caseSensitive);
	}

	public static Predicate<MethodNode> methodNameEndsWith(String suffix)
	{
		return endsWith(method -> method.name, suffix, true);
	}

	public static Predicate<MethodNode> methodNameEndsWith(String suffix, boolean caseSensitive)
	{
		return endsWith(method -> method.name, suffix, caseSensitive);
	}

	public static Predicate<MethodNode> methodNameEndsWith(String... suffixes)
	{
		return endsWithAny(method -> method.name, suffixes, true);
	}

	public static Predicate<MethodNode> methodNameEndsWith(String[] suffixes, boolean caseSensitive)
	{
		return endsWithAny(method -> method.name, suffixes, caseSensitive);
	}

	public static Predicate<MethodNode> methodNameEndsWith(Collection<String> suffixes)
	{
		return endsWithAny(method -> method.name, suffixes, true);
	}

	public static Predicate<MethodNode> methodNameEndsWith(Collection<String> suffixes, boolean caseSensitive)
	{
		return endsWithAny(method -> method.name, suffixes, caseSensitive);
	}

	// Method descriptors

	public static Predicate<MethodNode> methodDescEquals(String descriptor)
	{
		return equals(method -> method.desc, descriptor);
	}

	public static Predicate<MethodNode> methodDescEquals(String... descriptors)
	{
		return equalsAny(method -> method.desc, descriptors);
	}

	public static Predicate<MethodNode> methodDescEquals(Collection<String> descriptors)
	{
		return equalsAny(method -> method.desc, descriptors);
	}

	public static Predicate<MethodNode> methodDescContains(String text)
	{
		return contains(method -> method.desc, text);
	}

	public static Predicate<MethodNode> methodDescContains(String... texts)
	{
		return containsAny(method -> method.desc, texts);
	}

	public static Predicate<MethodNode> methodDescContains(Collection<String> texts)
	{
		return containsAny(method -> method.desc, texts);
	}

	public static Predicate<MethodNode> methodDescStartsWith(String prefix)
	{
		return startsWith(method -> method.desc, prefix, true);
	}

	public static Predicate<MethodNode> methodDescStartsWith(String prefix, boolean caseSensitive)
	{
		return startsWith(method -> method.desc, prefix, caseSensitive);
	}

	public static Predicate<MethodNode> methodDescStartsWith(String... prefixes)
	{
		return startsWithAny(method -> method.desc, prefixes, true);
	}

	public static Predicate<MethodNode> methodDescStartsWith(String[] prefixes, boolean caseSensitive)
	{
		return startsWithAny(method -> method.desc, prefixes, caseSensitive);
	}

	public static Predicate<MethodNode> methodDescStartsWith(Collection<String> prefixes)
	{
		return startsWithAny(method -> method.desc, prefixes, true);
	}

	public static Predicate<MethodNode> methodDescStartsWith(Collection<String> prefixes, boolean caseSensitive)
	{
		return startsWithAny(method -> method.desc, prefixes, caseSensitive);
	}

	public static Predicate<MethodNode> methodDescEndsWith(String suffix)
	{
		return endsWith(method -> method.desc, suffix, true);
	}

	public static Predicate<MethodNode> methodDescEndsWith(String suffix, boolean caseSensitive)
	{
		return endsWith(method -> method.desc, suffix, caseSensitive);
	}

	public static Predicate<MethodNode> methodDescEndsWith(String... suffixes)
	{
		return endsWithAny(method -> method.desc, suffixes, true);
	}

	public static Predicate<MethodNode> methodDescEndsWith(String[] suffixes, boolean caseSensitive)
	{
		return endsWithAny(method -> method.desc, suffixes, caseSensitive);
	}

	public static Predicate<MethodNode> methodDescEndsWith(Collection<String> suffixes)
	{
		return endsWithAny(method -> method.desc, suffixes, true);
	}

	public static Predicate<MethodNode> methodDescEndsWith(Collection<String> suffixes, boolean caseSensitive)
	{
		return endsWithAny(method -> method.desc, suffixes, caseSensitive);
	}

	// Method return and parameter types

	public static Predicate<MethodNode> returnTypeEquals(String descriptor)
	{
		Objects.requireNonNull(descriptor, "descriptor");

		return method ->
		{
			if (method == null || method.desc == null)
			{
				return false;
			}

			try
			{
				return Type.getReturnType(method.desc).getDescriptor().equals(descriptor);
			}
			catch (IllegalArgumentException ignored)
			{
				return false;
			}
		};
	}

	public static Predicate<MethodNode> returnTypeEquals(Type type)
	{
		return type == null
			? method -> false
			: returnTypeEquals(type.getDescriptor());
	}

	public static Predicate<MethodNode> parameterCountEquals(int count)
	{
		requireNonNegative(count, "count");

		return method ->
		{
			Type[] arguments = argumentTypes(method);
			return arguments != null && arguments.length == count;
		};
	}

	public static Predicate<MethodNode> parameterCountAtLeast(int count)
	{
		requireNonNegative(count, "count");

		return method ->
		{
			Type[] arguments = argumentTypes(method);
			return arguments != null && arguments.length >= count;
		};
	}

	public static Predicate<MethodNode> parameterTypeEquals(int index, String descriptor)
	{
		requireNonNegative(index, "index");
		Objects.requireNonNull(descriptor, "descriptor");

		return method ->
		{
			Type[] arguments = argumentTypes(method);
			return arguments != null
				&& index < arguments.length
				&& arguments[index].getDescriptor().equals(descriptor);
		};
	}

	public static Predicate<MethodNode> parameterTypeEquals(int index, Type type)
	{
		return type == null
			? method -> false
			: parameterTypeEquals(index, type.getDescriptor());
	}

	private static Type[] argumentTypes(MethodNode method)
	{
		if (method == null || method.desc == null)
		{
			return null;
		}

		try
		{
			return Type.getArgumentTypes(method.desc);
		}
		catch (IllegalArgumentException ignored)
		{
			return null;
		}
	}

	// Method access flags

	/**
	 * Matches when all supplied access flags are present.
	 */
	public static Predicate<MethodNode> methodHasAccess(int accessFlags)
	{
		return method -> method != null
			&& (method.access & accessFlags) == accessFlags;
	}

	/**
	 * Matches when at least one supplied access flag is present.
	 */
	public static Predicate<MethodNode> methodHasAnyAccess(int accessFlags)
	{
		return method -> method != null && (method.access & accessFlags) != 0;
	}

	public static Predicate<MethodNode> methodIsPublic()
	{
		return methodHasAccess(Opcodes.ACC_PUBLIC);
	}

	public static Predicate<MethodNode> methodIsPrivate()
	{
		return methodHasAccess(Opcodes.ACC_PRIVATE);
	}

	public static Predicate<MethodNode> methodIsProtected()
	{
		return methodHasAccess(Opcodes.ACC_PROTECTED);
	}

	public static Predicate<MethodNode> methodIsStatic()
	{
		return methodHasAccess(Opcodes.ACC_STATIC);
	}

	public static Predicate<MethodNode> methodIsFinal()
	{
		return methodHasAccess(Opcodes.ACC_FINAL);
	}

	public static Predicate<MethodNode> methodIsAbstract()
	{
		return methodHasAccess(Opcodes.ACC_ABSTRACT);
	}

	public static Predicate<MethodNode> methodIsNative()
	{
		return methodHasAccess(Opcodes.ACC_NATIVE);
	}

	public static Predicate<MethodNode> methodIsSynchronized()
	{
		return methodHasAccess(Opcodes.ACC_SYNCHRONIZED);
	}

	public static Predicate<MethodNode> methodIsBridge()
	{
		return methodHasAccess(Opcodes.ACC_BRIDGE);
	}

	public static Predicate<MethodNode> methodIsSynthetic()
	{
		return methodHasAccess(Opcodes.ACC_SYNTHETIC);
	}

	public static Predicate<MethodNode> isConstructor()
	{
		return method -> method != null && "<init>".equals(method.name);
	}

	public static Predicate<MethodNode> isClassInitializer()
	{
		return method -> method != null && "<clinit>".equals(method.name);
	}

	// Shared string helpers

	private static <T> Predicate<T> equals(Function<? super T, String> getter, String expected)
	{
		Objects.requireNonNull(getter, "getter");

		return value ->
		{
			String actual = value == null ? null : getter.apply(value);
			return actual != null && expected != null && actual.equals(expected);
		};
	}

	private static <T> Predicate<T> equalsAny(Function<? super T, String> getter, String... expectedValues)
	{
		return equalsAny(getter, expectedValues == null ? null : Arrays.asList(expectedValues));
	}

	private static <T> Predicate<T> equalsAny(Function<? super T, String> getter, Collection<String> expectedValues)
	{
		Objects.requireNonNull(getter, "getter");

		return value ->
		{
			if (value == null || expectedValues == null)
			{
				return false;
			}

			String actual = getter.apply(value);
			if (actual == null)
			{
				return false;
			}

			for (String expected : expectedValues)
			{
				if (expected != null && actual.equals(expected))
				{
					return true;
				}
			}
			return false;
		};
	}

	private static <T> Predicate<T> equalsIgnoreCase(Function<? super T, String> getter, String expected)
	{
		Objects.requireNonNull(getter, "getter");

		return value ->
		{
			String actual = value == null ? null : getter.apply(value);
			return actual != null && expected != null && actual.equalsIgnoreCase(expected);
		};
	}

	private static <T> Predicate<T> equalsAnyIgnoreCase(Function<? super T, String> getter, String... expectedValues)
	{
		return equalsAnyIgnoreCase(getter, expectedValues == null ? null : Arrays.asList(expectedValues));
	}

	private static <T> Predicate<T> equalsAnyIgnoreCase(Function<? super T, String> getter, Collection<String> expectedValues)
	{
		Objects.requireNonNull(getter, "getter");

		return value ->
		{
			if (value == null || expectedValues == null)
			{
				return false;
			}

			String actual = getter.apply(value);
			if (actual == null)
			{
				return false;
			}

			for (String expected : expectedValues)
			{
				if (expected != null && actual.equalsIgnoreCase(expected))
				{
					return true;
				}
			}
			return false;
		};
	}

	private static <T> Predicate<T> containsIgnoreCase(Function<? super T, String> getter, String text)
	{
		return contains(getter, text, false);
	}

	private static <T> Predicate<T> containsAnyIgnoreCase(Function<? super T, String> getter, String... texts)
	{
		return containsAny(getter, texts == null ? null : Arrays.asList(texts), false);
	}

	private static <T> Predicate<T> containsAnyIgnoreCase(Function<? super T, String> getter, Collection<String> texts)
	{
		return containsAny(getter, texts, false);
	}

	private static <T> Predicate<T> contains(Function<? super T, String> getter, String text)
	{
		return contains(getter, text, true);
	}

	private static <T> Predicate<T> containsAny(Function<? super T, String> getter, String... texts)
	{
		return containsAny(getter, texts == null ? null : Arrays.asList(texts), true);
	}

	private static <T> Predicate<T> containsAny(Function<? super T, String> getter, Collection<String> texts)
	{
		return containsAny(getter, texts, true);
	}

	private static <T> Predicate<T> contains(Function<? super T, String> getter, String text, boolean caseSensitive)
	{
		Objects.requireNonNull(getter, "getter");

		return value ->
		{
			String actual = value == null ? null : getter.apply(value);
			return containsText(actual, text, caseSensitive);
		};
	}

	private static <T> Predicate<T> containsAny(Function<? super T, String> getter, Collection<String> texts, boolean caseSensitive)
	{
		Objects.requireNonNull(getter, "getter");

		return value ->
		{
			if (value == null || texts == null)
			{
				return false;
			}

			String actual = getter.apply(value);
			if (actual == null)
			{
				return false;
			}

			for (String text : texts)
			{
				if (containsText(actual, text, caseSensitive))
				{
					return true;
				}
			}
			return false;
		};
	}

	private static boolean containsText(String actual, String text, boolean caseSensitive)
	{
		if (actual == null || text == null)
		{
			return false;
		}

		return caseSensitive
			? actual.contains(text)
			: actual.toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT));
	}

	private static <T> Predicate<T> startsWith(Function<? super T, String> getter, String prefix, boolean caseSensitive)
	{
		Objects.requireNonNull(getter, "getter");

		return value ->
		{
			String actual = value == null ? null : getter.apply(value);
			return startsWithText(actual, prefix, caseSensitive);
		};
	}

	private static <T> Predicate<T> startsWithAny(Function<? super T, String> getter, String[] prefixes, boolean caseSensitive)
	{
		return startsWithAny(getter, prefixes == null ? null : Arrays.asList(prefixes), caseSensitive);
	}

	private static <T> Predicate<T> startsWithAny(Function<? super T, String> getter, Collection<String> prefixes, boolean caseSensitive)
	{
		Objects.requireNonNull(getter, "getter");

		return value ->
		{
			if (value == null || prefixes == null)
			{
				return false;
			}

			String actual = getter.apply(value);
			if (actual == null)
			{
				return false;
			}

			for (String prefix : prefixes)
			{
				if (startsWithText(actual, prefix, caseSensitive))
				{
					return true;
				}
			}
			return false;
		};
	}

	private static boolean startsWithText(String actual, String prefix, boolean caseSensitive)
	{
		if (actual == null || prefix == null)
		{
			return false;
		}

		return caseSensitive
			? actual.startsWith(prefix)
			: actual.toLowerCase(Locale.ROOT).startsWith(prefix.toLowerCase(Locale.ROOT));
	}

	private static <T> Predicate<T> endsWith(Function<? super T, String> getter, String suffix, boolean caseSensitive)
	{
		Objects.requireNonNull(getter, "getter");

		return value ->
		{
			String actual = value == null ? null : getter.apply(value);
			return endsWithText(actual, suffix, caseSensitive);
		};
	}

	private static <T> Predicate<T> endsWithAny(Function<? super T, String> getter, String[] suffixes, boolean caseSensitive)
	{
		return endsWithAny(getter, suffixes == null ? null : Arrays.asList(suffixes), caseSensitive);
	}

	private static <T> Predicate<T> endsWithAny(Function<? super T, String> getter, Collection<String> suffixes, boolean caseSensitive)
	{
		Objects.requireNonNull(getter, "getter");

		return value ->
		{
			if (value == null || suffixes == null)
			{
				return false;
			}

			String actual = getter.apply(value);
			if (actual == null)
			{
				return false;
			}

			for (String suffix : suffixes)
			{
				if (endsWithText(actual, suffix, caseSensitive))
				{
					return true;
				}
			}
			return false;
		};
	}

	private static boolean endsWithText(String actual, String suffix, boolean caseSensitive)
	{
		if (actual == null || suffix == null)
		{
			return false;
		}

		return caseSensitive
			? actual.endsWith(suffix)
			: actual.toLowerCase(Locale.ROOT).endsWith(suffix.toLowerCase(Locale.ROOT));
	}

	private static boolean containsAnyValue(Collection<String> values, String[] candidates)
	{
		if (values == null || candidates == null)
		{
			return false;
		}

		for (String candidate : candidates)
		{
			if (candidate != null && values.contains(candidate))
			{
				return true;
			}
		}
		return false;
	}

	private static void requireNonNegative(int value, String name)
	{
		if (value < 0)
		{
			throw new IllegalArgumentException(name + " must not be negative");
		}
	}

	// Other

	public static <T> Predicate<T> equalsTo(T expected)
	{
		return value -> Objects.equals(value, expected);
	}

	public static <T> Predicate<T> in(Collection<? extends T> values)
	{
		return values == null ? value -> false : values::contains;
	}

	@SafeVarargs
	public static <T> Predicate<T> in(T... values)
	{
		return values == null ? value -> false : in(Arrays.asList(values));
	}

	/**
	 * Predicate that tests if an object is null.
	 *
	 * @param <T> Type of object.
	 * @return Predicate that returns true if the object is null.
	 */
	public static <T> Predicate<T> isNull()
	{
		return Objects::isNull;
	}

	/**
	 * Predicate that tests if an object is not null.
	 *
	 * @param <T> Type of object.
	 * @return Predicate that returns true if the object is not null.
	 */
	public static <T> Predicate<T> nonNull()
	{
		return Objects::nonNull;
	}

	/**
	 * Predicate that matches the entire string against a regular expression.
	 *
	 * @param regex Pattern to match.
	 * @return Predicate that returns true if the string matches the pattern.
	 * @throws java.util.regex.PatternSyntaxException if the regex is invalid.
	 */
	public static Predicate<String> matches(String regex)
	{
		if (regex == null)
		{
			return value -> false;
		}

		Pattern pattern = Pattern.compile(regex);
		return value -> value != null && pattern.matcher(value).matches();
	}

	/**
	 * Predicate that tests if the input matches any supplied predicate.
	 * An empty array returns false.
	 *
	 * @param predicates Array of predicates.
	 * @param <T> Type of input.
	 * @return Predicate that returns true if any predicate matches.
	 * @throws NullPointerException if the array or any predicate is null.
	 */
	@SafeVarargs
	public static <T> Predicate<T> anyMatch(Predicate<? super T>... predicates)
	{
		Predicate<? super T>[] checked = checkedPredicates(predicates);

		return value ->
		{
			for (Predicate<? super T> predicate : checked)
			{
				if (predicate.test(value))
				{
					return true;
				}
			}
			return false;
		};
	}

	/**
	 * Predicate that tests if the input matches all supplied predicates.
	 * An empty array returns true.
	 *
	 * @param predicates Array of predicates.
	 * @param <T> Type of input.
	 * @return Predicate that returns true if all predicates match.
	 * @throws NullPointerException if the array or any predicate is null.
	 */
	@SafeVarargs
	public static <T> Predicate<T> allMatch(Predicate<? super T>... predicates)
	{
		Predicate<? super T>[] checked = checkedPredicates(predicates);

		return value ->
		{
			for (Predicate<? super T> predicate : checked)
			{
				if (!predicate.test(value))
				{
					return false;
				}
			}
			return true;
		};
	}

	@SafeVarargs
	private static <T> Predicate<? super T>[] checkedPredicates(Predicate<? super T>... predicates)
	{
		Objects.requireNonNull(predicates, "predicates");

		Predicate<? super T>[] copy = predicates.clone();
		for (Predicate<? super T> predicate : copy)
		{
			Objects.requireNonNull(predicate, "predicate");
		}
		return copy;
	}
}