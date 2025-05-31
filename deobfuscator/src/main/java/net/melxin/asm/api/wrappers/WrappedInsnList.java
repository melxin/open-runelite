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
import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

import java.util.Objects;

/**
 * A live mutator for an ASM InsnList.
 *
 * <p>ASM nodes and lists are moved, not copied, when inserted. Pass detached
 * nodes to single-node insertion methods. Bulk list insertion transfers the
 * nodes out of the source list. This class is not thread-safe.</p>
 */
@RequiredArgsConstructor
@Getter
public final class WrappedInsnList
{
	@NonNull
	private final InsnList instructions;

	private enum InsertionPoint
	{
		BEGINNING,
		END,
		BEFORE,
		AFTER
	}

	/**
	 * Returns the underlying live InsnList.
	 */
	public InsnList getInsnList()
	{
		return instructions;
	}

	public InsertionBuilder atBeginning()
	{
		return new InsertionBuilder(InsertionPoint.BEGINNING, null);
	}

	public InsertionBuilder atEnd()
	{
		return new InsertionBuilder(InsertionPoint.END, null);
	}

	public InsertionBuilder before(AbstractInsnNode location)
	{
		return new InsertionBuilder(InsertionPoint.BEFORE, requireLocation(location));
	}

	public InsertionBuilder after(AbstractInsnNode location)
	{
		return new InsertionBuilder(InsertionPoint.AFTER, requireLocation(location));
	}

	/**
	 * Appends one instruction.
	 */
	public WrappedInsnList add(AbstractInsnNode instruction)
	{
		instructions.add(requireInstruction(instruction));
		return this;
	}

	/**
	 * Appends all nodes from {@code list}; ASM empties {@code list}.
	 * Self-insertion is rejected.
	 */
	public WrappedInsnList add(InsnList list)
	{
		instructions.add(requireOtherList(list));
		return this;
	}

	/**
	 * Inserts one instruction at the beginning.
	 */
	public WrappedInsnList insert(AbstractInsnNode instruction)
	{
		instructions.insert(requireInstruction(instruction));
		return this;
	}

	/**
	 * Inserts all nodes from {@code list} at the beginning; ASM empties
	 * {@code list}. Self-insertion is rejected.
	 */
	public WrappedInsnList insert(InsnList list)
	{
		instructions.insert(requireOtherList(list));
		return this;
	}

	/**
	 * Inserts one instruction immediately after {@code location}.
	 */
	public WrappedInsnList insertAfter(AbstractInsnNode location, AbstractInsnNode instruction)
	{
		instructions.insert(requireLocation(location), requireInstruction(instruction));
		return this;
	}

	/**
	 * Inserts all nodes from {@code list} immediately after {@code location}.
	 */
	public WrappedInsnList insertAfter(AbstractInsnNode location, InsnList list)
	{
		instructions.insert(requireLocation(location), requireOtherList(list));
		return this;
	}

	/**
	 * Inserts one instruction immediately before {@code location}.
	 */
	public WrappedInsnList insertBefore(AbstractInsnNode location, AbstractInsnNode instruction)
	{
		instructions.insertBefore(requireLocation(location), requireInstruction(instruction));
		return this;
	}

	/**
	 * Inserts all nodes from {@code list} immediately before {@code location}.
	 */
	public WrappedInsnList insertBefore(AbstractInsnNode location, InsnList list)
	{
		instructions.insertBefore(requireLocation(location), requireOtherList(list));
		return this;
	}

	/**
	 * Replaces {@code oldInstruction} with {@code newInstruction}.
	 */
	public WrappedInsnList set(AbstractInsnNode oldInstruction, AbstractInsnNode newInstruction)
	{
		instructions.set(requireLocation(oldInstruction), requireInstruction(newInstruction));
		return this;
	}

	/**
	 * Removes an instruction from this list.
	 */
	public WrappedInsnList remove(AbstractInsnNode instruction)
	{
		instructions.remove(requireLocation(instruction));
		return this;
	}

	/**
	 * Removes all instructions from this list.
	 */
	public WrappedInsnList clear()
	{
		instructions.clear();
		return this;
	}

	private static AbstractInsnNode requireInstruction(AbstractInsnNode instruction)
	{
		return Objects.requireNonNull(instruction, "instruction");
	}

	private static AbstractInsnNode requireLocation(AbstractInsnNode location)
	{
		return Objects.requireNonNull(location, "location");
	}

	private InsnList requireOtherList(InsnList list)
	{
		Objects.requireNonNull(list, "list");

		if (list == instructions)
		{
			throw new IllegalArgumentException("Cannot insert an InsnList into itself");
		}

		return list;
	}

	private static int requireLocalIndex(int index)
	{
		if (index < 0 || index > 65535)
		{
			throw new IllegalArgumentException("Local variable index out of range: " + index);
		}

		return index;
	}

	private static int requireIincIncrement(int increment)
	{
		if (increment < Short.MIN_VALUE || increment > Short.MAX_VALUE)
		{
			throw new IllegalArgumentException("IINC increment out of range: " + increment);
		}

		return increment;
	}

	private static String requireText(String value, String name)
	{
		Objects.requireNonNull(value, name);

		if (value.isBlank())
		{
			throw new IllegalArgumentException(name + " must not be blank");
		}

		return value;
	}

	private static LabelNode requireLabel(LabelNode label, String name)
	{
		return Objects.requireNonNull(label, name);
	}

	private static Type requireFieldType(Type type)
	{
		Objects.requireNonNull(type, "type");

		if (type.getSort() == Type.METHOD || type.getSort() == Type.VOID)
		{
			throw new IllegalArgumentException("Not a field type: " + type);
		}

		return type;
	}

	private static Type requireMethodType(Type type)
	{
		Objects.requireNonNull(type, "methodType");

		if (type.getSort() != Type.METHOD)
		{
			throw new IllegalArgumentException("Not a method type: " + type);
		}

		return type;
	}

	private static void requireOpcode(int opcode, int... allowedOpcodes)
	{
		for (int allowedOpcode : allowedOpcodes)
		{
			if (opcode == allowedOpcode)
			{
				return;
			}
		}

		throw new IllegalArgumentException("Unsupported opcode: " + opcode);
	}

	private static void requireNewArrayType(int operand)
	{
		if (operand < Opcodes.T_BOOLEAN || operand > Opcodes.T_LONG)
		{
			throw new IllegalArgumentException("Invalid NEWARRAY operand: " + operand);
		}
	}

	private static void requireTableSwitch(int min, int max, LabelNode defaultLabel, LabelNode[] labels)
	{
		Objects.requireNonNull(defaultLabel, "defaultLabel");
		Objects.requireNonNull(labels, "labels");

		long expectedLabels = (long) max - min + 1L;

		if (expectedLabels < 0L || expectedLabels != labels.length)
		{
			throw new IllegalArgumentException("tableswitch labels must match the range min..max");
		}

		for (LabelNode label : labels)
		{
			Objects.requireNonNull(label, "labels contains null");
		}
	}

	private static void requireLookupSwitch(LabelNode defaultLabel, int[] keys, LabelNode[] labels)
	{
		Objects.requireNonNull(defaultLabel, "defaultLabel");
		Objects.requireNonNull(keys, "keys");
		Objects.requireNonNull(labels, "labels");

		if (keys.length != labels.length)
		{
			throw new IllegalArgumentException("keys and labels must have equal lengths");
		}

		for (int i = 0; i < keys.length; i++)
		{
			Objects.requireNonNull(labels[i], "labels contains null");

			if (i > 0 && keys[i] <= keys[i - 1])
			{
				throw new IllegalArgumentException("lookupswitch keys must be strictly increasing");
			}
		}
	}

	/**
	 * Fluent instruction emitter. Repeated emissions preserve call order for
	 * every insertion point.
	 *
	 * <p>The anchor is captured when {@link #before(AbstractInsnNode)} or
	 * {@link #after(AbstractInsnNode)} creates the builder. Do not remove or
	 * otherwise move that anchor while using the builder.</p>
	 */
	public final class InsertionBuilder
	{
		private final InsertionPoint point;
		private final AbstractInsnNode anchor;
		private AbstractInsnNode lastEmitted;

		private InsertionBuilder(InsertionPoint point, AbstractInsnNode anchor)
		{
			this.point = Objects.requireNonNull(point, "point");
			this.anchor = anchor;
		}

		private InsertionBuilder emit(AbstractInsnNode instruction)
		{
			AbstractInsnNode checkedInstruction = requireInstruction(instruction);

			switch (point)
			{
				case BEGINNING:
					if (lastEmitted == null)
					{
						instructions.insert(checkedInstruction);
					}
					else
					{
						instructions.insert(lastEmitted, checkedInstruction);
					}
					break;

				case END:
					instructions.add(checkedInstruction);
					break;

				case BEFORE:
					if (lastEmitted == null)
					{
						instructions.insertBefore(anchor, checkedInstruction);
					}
					else
					{
						instructions.insert(lastEmitted, checkedInstruction);
					}
					break;

				case AFTER:
					if (lastEmitted == null)
					{
						instructions.insert(anchor, checkedInstruction);
					}
					else
					{
						instructions.insert(lastEmitted, checkedInstruction);
					}
					break;

				default:
					throw new AssertionError("Unknown insertion point: " + point);
			}

			lastEmitted = checkedInstruction;
			return this;
		}

		public InsertionBuilder nop()
		{
			return simple(Opcodes.NOP);
		}

		public InsertionBuilder aconstNull()
		{
			return simple(Opcodes.ACONST_NULL);
		}

		public InsertionBuilder iconst(int value)
		{
			if (value >= -1 && value <= 5)
			{
				return simple(value == -1 ? Opcodes.ICONST_M1 : Opcodes.ICONST_0 + value);
			}

			if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE)
			{
				return intInstruction(Opcodes.BIPUSH, value);
			}

			if (value >= Short.MIN_VALUE && value <= Short.MAX_VALUE)
			{
				return intInstruction(Opcodes.SIPUSH, value);
			}

			return ldc(value);
		}

		public InsertionBuilder lconst(long value)
		{
			if (value == 0L || value == 1L)
			{
				return simple(value == 0L ? Opcodes.LCONST_0 : Opcodes.LCONST_1);
			}

			return ldc(value);
		}

		public InsertionBuilder fconst(float value)
		{
			if (Float.compare(value, 0.0f) == 0)
			{
				return simple(Opcodes.FCONST_0);
			}

			if (Float.compare(value, 1.0f) == 0)
			{
				return simple(Opcodes.FCONST_1);
			}

			if (Float.compare(value, 2.0f) == 0)
			{
				return simple(Opcodes.FCONST_2);
			}

			return ldc(value);
		}

		public InsertionBuilder dconst(double value)
		{
			if (Double.compare(value, 0.0d) == 0)
			{
				return simple(Opcodes.DCONST_0);
			}

			if (Double.compare(value, 1.0d) == 0)
			{
				return simple(Opcodes.DCONST_1);
			}

			return ldc(value);
		}

		public InsertionBuilder ldc(Object value)
		{
			return emit(new LdcInsnNode(Objects.requireNonNull(value, "value")));
		}

		public InsertionBuilder pushInt(int value)
		{
			return iconst(value);
		}

		public InsertionBuilder pushString(String value)
		{
			return ldc(Objects.requireNonNull(value, "value"));
		}

		public InsertionBuilder loadThis()
		{
			return aload(0);
		}

		public InsertionBuilder iload(int index)
		{
			return varInstruction(Opcodes.ILOAD, index);
		}

		public InsertionBuilder lload(int index)
		{
			return varInstruction(Opcodes.LLOAD, index);
		}

		public InsertionBuilder fload(int index)
		{
			return varInstruction(Opcodes.FLOAD, index);
		}

		public InsertionBuilder dload(int index)
		{
			return varInstruction(Opcodes.DLOAD, index);
		}

		public InsertionBuilder aload(int index)
		{
			return varInstruction(Opcodes.ALOAD, index);
		}

		public InsertionBuilder load(Type type, int index)
		{
			Objects.requireNonNull(type, "type");
			requireLocalIndex(index);

			switch (type.getSort())
			{
				case Type.BOOLEAN:
				case Type.BYTE:
				case Type.CHAR:
				case Type.SHORT:
				case Type.INT:
					return iload(index);

				case Type.LONG:
					return lload(index);

				case Type.FLOAT:
					return fload(index);

				case Type.DOUBLE:
					return dload(index);

				case Type.ARRAY:
				case Type.OBJECT:
					return aload(index);

				default:
					throw new IllegalArgumentException("Cannot load a local of type " + type);
			}
		}

		public InsertionBuilder istore(int index)
		{
			return varInstruction(Opcodes.ISTORE, index);
		}

		public InsertionBuilder lstore(int index)
		{
			return varInstruction(Opcodes.LSTORE, index);
		}

		public InsertionBuilder fstore(int index)
		{
			return varInstruction(Opcodes.FSTORE, index);
		}

		public InsertionBuilder dstore(int index)
		{
			return varInstruction(Opcodes.DSTORE, index);
		}

		public InsertionBuilder astore(int index)
		{
			return varInstruction(Opcodes.ASTORE, index);
		}

		public InsertionBuilder store(Type type, int index)
		{
			Objects.requireNonNull(type, "type");
			requireLocalIndex(index);

			switch (type.getSort())
			{
				case Type.BOOLEAN:
				case Type.BYTE:
				case Type.CHAR:
				case Type.SHORT:
				case Type.INT:
					return istore(index);

				case Type.LONG:
					return lstore(index);

				case Type.FLOAT:
					return fstore(index);

				case Type.DOUBLE:
					return dstore(index);

				case Type.ARRAY:
				case Type.OBJECT:
					return astore(index);

				default:
					throw new IllegalArgumentException("Cannot store a local of type " + type);
			}
		}

		public InsertionBuilder iinc(int index, int increment)
		{
			return emit(new IincInsnNode(requireLocalIndex(index), requireIincIncrement(increment)));
		}

		public InsertionBuilder pop()
		{
			return simple(Opcodes.POP);
		}

		public InsertionBuilder pop2()
		{
			return simple(Opcodes.POP2);
		}

		public InsertionBuilder dup()
		{
			return simple(Opcodes.DUP);
		}

		public InsertionBuilder dupX1()
		{
			return simple(Opcodes.DUP_X1);
		}

		public InsertionBuilder dupX2()
		{
			return simple(Opcodes.DUP_X2);
		}

		public InsertionBuilder dup2()
		{
			return simple(Opcodes.DUP2);
		}

		public InsertionBuilder dup2X1()
		{
			return simple(Opcodes.DUP2_X1);
		}

		public InsertionBuilder dup2X2()
		{
			return simple(Opcodes.DUP2_X2);
		}

		public InsertionBuilder swap()
		{
			return simple(Opcodes.SWAP);
		}

		public InsertionBuilder iaload()
		{
			return simple(Opcodes.IALOAD);
		}

		public InsertionBuilder laload()
		{
			return simple(Opcodes.LALOAD);
		}

		public InsertionBuilder faload()
		{
			return simple(Opcodes.FALOAD);
		}

		public InsertionBuilder daload()
		{
			return simple(Opcodes.DALOAD);
		}

		public InsertionBuilder aaload()
		{
			return simple(Opcodes.AALOAD);
		}

		public InsertionBuilder baload()
		{
			return simple(Opcodes.BALOAD);
		}

		public InsertionBuilder caload()
		{
			return simple(Opcodes.CALOAD);
		}

		public InsertionBuilder saload()
		{
			return simple(Opcodes.SALOAD);
		}

		public InsertionBuilder iastore()
		{
			return simple(Opcodes.IASTORE);
		}

		public InsertionBuilder lastore()
		{
			return simple(Opcodes.LASTORE);
		}

		public InsertionBuilder fastore()
		{
			return simple(Opcodes.FASTORE);
		}

		public InsertionBuilder dastore()
		{
			return simple(Opcodes.DASTORE);
		}

		public InsertionBuilder aastore()
		{
			return simple(Opcodes.AASTORE);
		}

		public InsertionBuilder bastore()
		{
			return simple(Opcodes.BASTORE);
		}

		public InsertionBuilder castore()
		{
			return simple(Opcodes.CASTORE);
		}

		public InsertionBuilder sastore()
		{
			return simple(Opcodes.SASTORE);
		}

		public InsertionBuilder iadd()
		{
			return simple(Opcodes.IADD);
		}

		public InsertionBuilder ladd()
		{
			return simple(Opcodes.LADD);
		}

		public InsertionBuilder fadd()
		{
			return simple(Opcodes.FADD);
		}

		public InsertionBuilder dadd()
		{
			return simple(Opcodes.DADD);
		}

		public InsertionBuilder isub()
		{
			return simple(Opcodes.ISUB);
		}

		public InsertionBuilder lsub()
		{
			return simple(Opcodes.LSUB);
		}

		public InsertionBuilder fsub()
		{
			return simple(Opcodes.FSUB);
		}

		public InsertionBuilder dsub()
		{
			return simple(Opcodes.DSUB);
		}

		public InsertionBuilder imul()
		{
			return simple(Opcodes.IMUL);
		}

		public InsertionBuilder lmul()
		{
			return simple(Opcodes.LMUL);
		}

		public InsertionBuilder fmul()
		{
			return simple(Opcodes.FMUL);
		}

		public InsertionBuilder dmul()
		{
			return simple(Opcodes.DMUL);
		}

		public InsertionBuilder idiv()
		{
			return simple(Opcodes.IDIV);
		}

		public InsertionBuilder ldiv()
		{
			return simple(Opcodes.LDIV);
		}

		public InsertionBuilder fdiv()
		{
			return simple(Opcodes.FDIV);
		}

		public InsertionBuilder ddiv()
		{
			return simple(Opcodes.DDIV);
		}

		public InsertionBuilder irem()
		{
			return simple(Opcodes.IREM);
		}

		public InsertionBuilder lrem()
		{
			return simple(Opcodes.LREM);
		}

		public InsertionBuilder frem()
		{
			return simple(Opcodes.FREM);
		}

		public InsertionBuilder drem()
		{
			return simple(Opcodes.DREM);
		}

		public InsertionBuilder ineg()
		{
			return simple(Opcodes.INEG);
		}

		public InsertionBuilder lneg()
		{
			return simple(Opcodes.LNEG);
		}

		public InsertionBuilder fneg()
		{
			return simple(Opcodes.FNEG);
		}

		public InsertionBuilder dneg()
		{
			return simple(Opcodes.DNEG);
		}

		public InsertionBuilder ishl()
		{
			return simple(Opcodes.ISHL);
		}

		public InsertionBuilder lshl()
		{
			return simple(Opcodes.LSHL);
		}

		public InsertionBuilder ishr()
		{
			return simple(Opcodes.ISHR);
		}

		public InsertionBuilder lshr()
		{
			return simple(Opcodes.LSHR);
		}

		public InsertionBuilder iushr()
		{
			return simple(Opcodes.IUSHR);
		}

		public InsertionBuilder lushr()
		{
			return simple(Opcodes.LUSHR);
		}

		public InsertionBuilder iand()
		{
			return simple(Opcodes.IAND);
		}

		public InsertionBuilder land()
		{
			return simple(Opcodes.LAND);
		}

		public InsertionBuilder ior()
		{
			return simple(Opcodes.IOR);
		}

		public InsertionBuilder lor()
		{
			return simple(Opcodes.LOR);
		}

		public InsertionBuilder ixor()
		{
			return simple(Opcodes.IXOR);
		}

		public InsertionBuilder lxor()
		{
			return simple(Opcodes.LXOR);
		}

		public InsertionBuilder i2l()
		{
			return simple(Opcodes.I2L);
		}

		public InsertionBuilder i2f()
		{
			return simple(Opcodes.I2F);
		}

		public InsertionBuilder i2d()
		{
			return simple(Opcodes.I2D);
		}

		public InsertionBuilder l2i()
		{
			return simple(Opcodes.L2I);
		}

		public InsertionBuilder l2f()
		{
			return simple(Opcodes.L2F);
		}

		public InsertionBuilder l2d()
		{
			return simple(Opcodes.L2D);
		}

		public InsertionBuilder f2i()
		{
			return simple(Opcodes.F2I);
		}

		public InsertionBuilder f2l()
		{
			return simple(Opcodes.F2L);
		}

		public InsertionBuilder f2d()
		{
			return simple(Opcodes.F2D);
		}

		public InsertionBuilder d2i()
		{
			return simple(Opcodes.D2I);
		}

		public InsertionBuilder d2l()
		{
			return simple(Opcodes.D2L);
		}

		public InsertionBuilder d2f()
		{
			return simple(Opcodes.D2F);
		}

		public InsertionBuilder i2b()
		{
			return simple(Opcodes.I2B);
		}

		public InsertionBuilder i2c()
		{
			return simple(Opcodes.I2C);
		}

		public InsertionBuilder i2s()
		{
			return simple(Opcodes.I2S);
		}

		public InsertionBuilder lcmp()
		{
			return simple(Opcodes.LCMP);
		}

		public InsertionBuilder fcmpl()
		{
			return simple(Opcodes.FCMPL);
		}

		public InsertionBuilder fcmpg()
		{
			return simple(Opcodes.FCMPG);
		}

		public InsertionBuilder dcmpl()
		{
			return simple(Opcodes.DCMPL);
		}

		public InsertionBuilder dcmpg()
		{
			return simple(Opcodes.DCMPG);
		}

		public InsertionBuilder ifeq(LabelNode label)
		{
			return jump(Opcodes.IFEQ, label);
		}

		public InsertionBuilder ifne(LabelNode label)
		{
			return jump(Opcodes.IFNE, label);
		}

		public InsertionBuilder iflt(LabelNode label)
		{
			return jump(Opcodes.IFLT, label);
		}

		public InsertionBuilder ifge(LabelNode label)
		{
			return jump(Opcodes.IFGE, label);
		}

		public InsertionBuilder ifgt(LabelNode label)
		{
			return jump(Opcodes.IFGT, label);
		}

		public InsertionBuilder ifle(LabelNode label)
		{
			return jump(Opcodes.IFLE, label);
		}

		public InsertionBuilder ifIcmpEq(LabelNode label)
		{
			return jump(Opcodes.IF_ICMPEQ, label);
		}

		public InsertionBuilder ifIcmpNe(LabelNode label)
		{
			return jump(Opcodes.IF_ICMPNE, label);
		}

		public InsertionBuilder ifIcmpLt(LabelNode label)
		{
			return jump(Opcodes.IF_ICMPLT, label);
		}

		public InsertionBuilder ifIcmpGe(LabelNode label)
		{
			return jump(Opcodes.IF_ICMPGE, label);
		}

		public InsertionBuilder ifIcmpGt(LabelNode label)
		{
			return jump(Opcodes.IF_ICMPGT, label);
		}

		public InsertionBuilder ifIcmpLe(LabelNode label)
		{
			return jump(Opcodes.IF_ICMPLE, label);
		}

		public InsertionBuilder ifAcmpEq(LabelNode label)
		{
			return jump(Opcodes.IF_ACMPEQ, label);
		}

		public InsertionBuilder ifAcmpNe(LabelNode label)
		{
			return jump(Opcodes.IF_ACMPNE, label);
		}

		public InsertionBuilder ifNull(LabelNode label)
		{
			return jump(Opcodes.IFNULL, label);
		}

		public InsertionBuilder ifNonNull(LabelNode label)
		{
			return jump(Opcodes.IFNONNULL, label);
		}

		public InsertionBuilder goTo(LabelNode label)
		{
			return jump(Opcodes.GOTO, label);
		}

		public InsertionBuilder tableSwitch(int min, int max, LabelNode defaultLabel, LabelNode... labels)
		{
			requireTableSwitch(min, max, defaultLabel, labels);
			return emit(new TableSwitchInsnNode(min, max, defaultLabel, labels));
		}

		public InsertionBuilder lookupSwitch(LabelNode defaultLabel, int[] keys, LabelNode[] labels)
		{
			requireLookupSwitch(defaultLabel, keys, labels);
			return emit(new LookupSwitchInsnNode(defaultLabel, keys, labels));
		}

		public InsertionBuilder returnVoid()
		{
			return simple(Opcodes.RETURN);
		}

		public InsertionBuilder ireturn()
		{
			return simple(Opcodes.IRETURN);
		}

		public InsertionBuilder lreturn()
		{
			return simple(Opcodes.LRETURN);
		}

		public InsertionBuilder freturn()
		{
			return simple(Opcodes.FRETURN);
		}

		public InsertionBuilder dreturn()
		{
			return simple(Opcodes.DRETURN);
		}

		public InsertionBuilder areturn()
		{
			return simple(Opcodes.ARETURN);
		}

		public InsertionBuilder athrow()
		{
			return simple(Opcodes.ATHROW);
		}

		public InsertionBuilder getStatic(String owner, String name, String descriptor)
		{
			return fieldInstruction(Opcodes.GETSTATIC, owner, name, descriptor);
		}

		public InsertionBuilder getStatic(String owner, String name, Type type)
		{
			return getStatic(owner, name, requireFieldType(type).getDescriptor());
		}

		public InsertionBuilder putStatic(String owner, String name, String descriptor)
		{
			return fieldInstruction(Opcodes.PUTSTATIC, owner, name, descriptor);
		}

		public InsertionBuilder putStatic(String owner, String name, Type type)
		{
			return putStatic(owner, name, requireFieldType(type).getDescriptor());
		}

		public InsertionBuilder getField(String owner, String name, String descriptor)
		{
			return fieldInstruction(Opcodes.GETFIELD, owner, name, descriptor);
		}

		public InsertionBuilder getField(String owner, String name, Type type)
		{
			return getField(owner, name, requireFieldType(type).getDescriptor());
		}

		public InsertionBuilder putField(String owner, String name, String descriptor)
		{
			return fieldInstruction(Opcodes.PUTFIELD, owner, name, descriptor);
		}

		public InsertionBuilder putField(String owner, String name, Type type)
		{
			return putField(owner, name, requireFieldType(type).getDescriptor());
		}

		public InsertionBuilder invokeVirtual(String owner, String name, String descriptor)
		{
			return methodInstruction(Opcodes.INVOKEVIRTUAL, owner, name, descriptor, false);
		}

		public InsertionBuilder invokeVirtual(String owner, String name, Type methodType)
		{
			return invokeVirtual(owner, name, requireMethodType(methodType).getDescriptor());
		}

		public InsertionBuilder invokeStatic(String owner, String name, String descriptor)
		{
			return methodInstruction(Opcodes.INVOKESTATIC, owner, name, descriptor, false);
		}

		public InsertionBuilder invokeStatic(String owner, String name, Type methodType)
		{
			return invokeStatic(owner, name, requireMethodType(methodType).getDescriptor());
		}

		public InsertionBuilder invokeInterface(String owner, String name, String descriptor)
		{
			return methodInstruction(Opcodes.INVOKEINTERFACE, owner, name, descriptor, true);
		}

		public InsertionBuilder invokeInterface(String owner, String name, Type methodType)
		{
			return invokeInterface(owner, name, requireMethodType(methodType).getDescriptor());
		}

		public InsertionBuilder invokeSpecial(String owner, String name, String descriptor)
		{
			return methodInstruction(Opcodes.INVOKESPECIAL, owner, name, descriptor, false);
		}

		public InsertionBuilder invokeSpecial(String owner, String name, Type methodType)
		{
			return invokeSpecial(owner, name, requireMethodType(methodType).getDescriptor());
		}

		public InsertionBuilder invokeDynamic(String name, String descriptor, Handle bootstrapMethod, Object... bootstrapArguments)
		{
			Objects.requireNonNull(bootstrapArguments, "bootstrapArguments");

			return emit(new InvokeDynamicInsnNode(
				requireText(name, "name"),
				requireText(descriptor, "descriptor"),
				Objects.requireNonNull(bootstrapMethod, "bootstrapMethod"),
				bootstrapArguments));
		}

		public InsertionBuilder invokeDynamic(String name, Type methodType, Handle bootstrapMethod, Object... bootstrapArguments)
		{
			return invokeDynamic(name, requireMethodType(methodType).getDescriptor(), bootstrapMethod, bootstrapArguments);
		}

		public InsertionBuilder newObject(String internalName)
		{
			return typeInstruction(Opcodes.NEW, internalName);
		}

		public InsertionBuilder checkCast(String internalName)
		{
			return typeInstruction(Opcodes.CHECKCAST, internalName);
		}

		public InsertionBuilder checkCast(Type type)
		{
			Objects.requireNonNull(type, "type");

			if (type.getSort() != Type.OBJECT && type.getSort() != Type.ARRAY)
			{
				throw new IllegalArgumentException("CHECKCAST requires an object or array type: " + type);
			}

			return checkCast(type.getInternalName());
		}

		public InsertionBuilder instanceOf(String internalName)
		{
			return typeInstruction(Opcodes.INSTANCEOF, internalName);
		}

		public InsertionBuilder instanceOf(Type type)
		{
			Objects.requireNonNull(type, "type");

			if (type.getSort() != Type.OBJECT && type.getSort() != Type.ARRAY)
			{
				throw new IllegalArgumentException("INSTANCEOF requires an object or array type: " + type);
			}

			return instanceOf(type.getInternalName());
		}

		public InsertionBuilder newPrimitiveArray(int operand)
		{
			requireNewArrayType(operand);
			return intInstruction(Opcodes.NEWARRAY, operand);
		}

		public InsertionBuilder newReferenceArray(String componentInternalName)
		{
			return typeInstruction(Opcodes.ANEWARRAY, componentInternalName);
		}

		public InsertionBuilder newReferenceArray(Type componentType)
		{
			Objects.requireNonNull(componentType, "componentType");

			if (componentType.getSort() != Type.OBJECT && componentType.getSort() != Type.ARRAY)
			{
				throw new IllegalArgumentException("ANEWARRAY requires an object or array component type: " + componentType);
			}

			return newReferenceArray(componentType.getInternalName());
		}

		public InsertionBuilder arrayLoad(Type elementType)
		{
			Objects.requireNonNull(elementType, "elementType");

			switch (elementType.getSort())
			{
				case Type.BOOLEAN:
				case Type.BYTE:
					return baload();

				case Type.CHAR:
					return caload();

				case Type.SHORT:
					return saload();

				case Type.INT:
					return iaload();

				case Type.LONG:
					return laload();

				case Type.FLOAT:
					return faload();

				case Type.DOUBLE:
					return daload();

				case Type.ARRAY:
				case Type.OBJECT:
					return aaload();

				default:
					throw new IllegalArgumentException("Cannot load an array element of type " + elementType);
			}
		}

		public InsertionBuilder arrayStore(Type elementType)
		{
			Objects.requireNonNull(elementType, "elementType");

			switch (elementType.getSort())
			{
				case Type.BOOLEAN:
				case Type.BYTE:
					return bastore();

				case Type.CHAR:
					return castore();

				case Type.SHORT:
					return sastore();

				case Type.INT:
					return iastore();

				case Type.LONG:
					return lastore();

				case Type.FLOAT:
					return fastore();

				case Type.DOUBLE:
					return dastore();

				case Type.ARRAY:
				case Type.OBJECT:
					return aastore();

				default:
					throw new IllegalArgumentException("Cannot store an array element of type " + elementType);
			}
		}

		public InsertionBuilder arrayLength()
		{
			return simple(Opcodes.ARRAYLENGTH);
		}

		public InsertionBuilder monitorEnter()
		{
			return simple(Opcodes.MONITORENTER);
		}

		public InsertionBuilder monitorExit()
		{
			return simple(Opcodes.MONITOREXIT);
		}

		public InsertionBuilder mark(LabelNode label)
		{
			return emit(requireLabel(label, "label"));
		}

		public InsertionBuilder lineNumber(int line, LabelNode start)
		{
			if (line < 0)
			{
				throw new IllegalArgumentException("line must not be negative");
			}

			return emit(new LineNumberNode(line, requireLabel(start, "start")));
		}

		public InsertionBuilder simple(int opcode)
		{
			return emit(new InsnNode(opcode));
		}

		public InsertionBuilder intInstruction(int opcode, int operand)
		{
			requireOpcode(opcode, Opcodes.BIPUSH, Opcodes.SIPUSH, Opcodes.NEWARRAY);

			if (opcode == Opcodes.BIPUSH && (operand < Byte.MIN_VALUE || operand > Byte.MAX_VALUE))
			{
				throw new IllegalArgumentException("BIPUSH operand out of range: " + operand);
			}

			if (opcode == Opcodes.SIPUSH && (operand < Short.MIN_VALUE || operand > Short.MAX_VALUE))
			{
				throw new IllegalArgumentException("SIPUSH operand out of range: " + operand);
			}

			if (opcode == Opcodes.NEWARRAY)
			{
				requireNewArrayType(operand);
			}

			return emit(new IntInsnNode(opcode, operand));
		}

		public InsertionBuilder varInstruction(int opcode, int index)
		{
			requireOpcode(
				opcode,
				Opcodes.ILOAD,
				Opcodes.LLOAD,
				Opcodes.FLOAD,
				Opcodes.DLOAD,
				Opcodes.ALOAD,
				Opcodes.ISTORE,
				Opcodes.LSTORE,
				Opcodes.FSTORE,
				Opcodes.DSTORE,
				Opcodes.ASTORE,
				Opcodes.RET);

			return emit(new VarInsnNode(opcode, requireLocalIndex(index)));
		}

		public InsertionBuilder typeInstruction(int opcode, String type)
		{
			requireOpcode(opcode, Opcodes.NEW, Opcodes.ANEWARRAY, Opcodes.CHECKCAST, Opcodes.INSTANCEOF);
			return emit(new TypeInsnNode(opcode, requireText(type, "type")));
		}

		public InsertionBuilder fieldInstruction(int opcode, String owner, String name, String descriptor)
		{
			requireOpcode(opcode, Opcodes.GETSTATIC, Opcodes.PUTSTATIC, Opcodes.GETFIELD, Opcodes.PUTFIELD);

			return emit(new FieldInsnNode(
				opcode,
				requireText(owner, "owner"),
				requireText(name, "name"),
				requireText(descriptor, "descriptor")));
		}

		public InsertionBuilder fieldInstruction(int opcode, String owner, String name, Type type)
		{
			return fieldInstruction(opcode, owner, name, requireFieldType(type).getDescriptor());
		}

		public InsertionBuilder methodInstruction(int opcode, String owner, String name, String descriptor, boolean isInterface)
		{
			requireOpcode(opcode, Opcodes.INVOKEVIRTUAL, Opcodes.INVOKESPECIAL, Opcodes.INVOKESTATIC, Opcodes.INVOKEINTERFACE);

			if (opcode == Opcodes.INVOKEINTERFACE && !isInterface)
			{
				throw new IllegalArgumentException("INVOKEINTERFACE requires isInterface=true");
			}

			return emit(new MethodInsnNode(
				opcode,
				requireText(owner, "owner"),
				requireText(name, "name"),
				requireText(descriptor, "descriptor"),
				isInterface));
		}

		public InsertionBuilder methodInstruction(int opcode, String owner, String name, Type methodType, boolean isInterface)
		{
			return methodInstruction(opcode, owner, name, requireMethodType(methodType).getDescriptor(), isInterface);
		}

		private InsertionBuilder jump(int opcode, LabelNode label)
		{
			requireOpcode(
				opcode,
				Opcodes.IFEQ,
				Opcodes.IFNE,
				Opcodes.IFLT,
				Opcodes.IFGE,
				Opcodes.IFGT,
				Opcodes.IFLE,
				Opcodes.IF_ICMPEQ,
				Opcodes.IF_ICMPNE,
				Opcodes.IF_ICMPLT,
				Opcodes.IF_ICMPGE,
				Opcodes.IF_ICMPGT,
				Opcodes.IF_ICMPLE,
				Opcodes.IF_ACMPEQ,
				Opcodes.IF_ACMPNE,
				Opcodes.GOTO,
				Opcodes.JSR,
				Opcodes.IFNULL,
				Opcodes.IFNONNULL);

			return emit(new JumpInsnNode(opcode, requireLabel(label, "label")));
		}
	}

	// Append-oriented instruction helpers

	public WrappedInsnList nop()
	{
		return simple(Opcodes.NOP);
	}

	public WrappedInsnList aconstNull()
	{
		return simple(Opcodes.ACONST_NULL);
	}

	public WrappedInsnList iconst(int value)
	{
		if (value >= -1 && value <= 5)
		{
			return simple(value == -1 ? Opcodes.ICONST_M1 : Opcodes.ICONST_0 + value);
		}

		if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE)
		{
			return intInstruction(Opcodes.BIPUSH, value);
		}

		if (value >= Short.MIN_VALUE && value <= Short.MAX_VALUE)
		{
			return intInstruction(Opcodes.SIPUSH, value);
		}

		return ldc(value);
	}

	public WrappedInsnList lconst(long value)
	{
		if (value == 0L || value == 1L)
		{
			return simple(value == 0L ? Opcodes.LCONST_0 : Opcodes.LCONST_1);
		}

		return ldc(value);
	}

	public WrappedInsnList fconst(float value)
	{
		if (Float.compare(value, 0.0f) == 0)
		{
			return simple(Opcodes.FCONST_0);
		}

		if (Float.compare(value, 1.0f) == 0)
		{
			return simple(Opcodes.FCONST_1);
		}

		if (Float.compare(value, 2.0f) == 0)
		{
			return simple(Opcodes.FCONST_2);
		}

		return ldc(value);
	}

	public WrappedInsnList dconst(double value)
	{
		if (Double.compare(value, 0.0d) == 0)
		{
			return simple(Opcodes.DCONST_0);
		}

		if (Double.compare(value, 1.0d) == 0)
		{
			return simple(Opcodes.DCONST_1);
		}

		return ldc(value);
	}

	public WrappedInsnList ldc(Object value)
	{
		return add(new LdcInsnNode(Objects.requireNonNull(value, "value")));
	}

	public WrappedInsnList pushInt(int value)
	{
		return iconst(value);
	}

	public WrappedInsnList pushString(String value)
	{
		return ldc(Objects.requireNonNull(value, "value"));
	}

	public WrappedInsnList loadThis()
	{
		return aload(0);
	}

	public WrappedInsnList iload(int index)
	{
		return varInstruction(Opcodes.ILOAD, index);
	}

	public WrappedInsnList lload(int index)
	{
		return varInstruction(Opcodes.LLOAD, index);
	}

	public WrappedInsnList fload(int index)
	{
		return varInstruction(Opcodes.FLOAD, index);
	}

	public WrappedInsnList dload(int index)
	{
		return varInstruction(Opcodes.DLOAD, index);
	}

	public WrappedInsnList aload(int index)
	{
		return varInstruction(Opcodes.ALOAD, index);
	}

	public WrappedInsnList load(Type type, int index)
	{
		Objects.requireNonNull(type, "type");
		requireLocalIndex(index);

		switch (type.getSort())
		{
			case Type.BOOLEAN:
			case Type.BYTE:
			case Type.CHAR:
			case Type.SHORT:
			case Type.INT:
				return iload(index);

			case Type.LONG:
				return lload(index);

			case Type.FLOAT:
				return fload(index);

			case Type.DOUBLE:
				return dload(index);

			case Type.ARRAY:
			case Type.OBJECT:
				return aload(index);

			default:
				throw new IllegalArgumentException("Cannot load a local of type " + type);
		}
	}

	public WrappedInsnList istore(int index)
	{
		return varInstruction(Opcodes.ISTORE, index);
	}

	public WrappedInsnList lstore(int index)
	{
		return varInstruction(Opcodes.LSTORE, index);
	}

	public WrappedInsnList fstore(int index)
	{
		return varInstruction(Opcodes.FSTORE, index);
	}

	public WrappedInsnList dstore(int index)
	{
		return varInstruction(Opcodes.DSTORE, index);
	}

	public WrappedInsnList astore(int index)
	{
		return varInstruction(Opcodes.ASTORE, index);
	}

	public WrappedInsnList store(Type type, int index)
	{
		Objects.requireNonNull(type, "type");
		requireLocalIndex(index);

		switch (type.getSort())
		{
			case Type.BOOLEAN:
			case Type.BYTE:
			case Type.CHAR:
			case Type.SHORT:
			case Type.INT:
				return istore(index);

			case Type.LONG:
				return lstore(index);

			case Type.FLOAT:
				return fstore(index);

			case Type.DOUBLE:
				return dstore(index);

			case Type.ARRAY:
			case Type.OBJECT:
				return astore(index);

			default:
				throw new IllegalArgumentException("Cannot store a local of type " + type);
		}
	}

	public WrappedInsnList iinc(int index, int increment)
	{
		return add(new IincInsnNode(requireLocalIndex(index), requireIincIncrement(increment)));
	}

	public WrappedInsnList pop()
	{
		return simple(Opcodes.POP);
	}

	public WrappedInsnList pop2()
	{
		return simple(Opcodes.POP2);
	}

	public WrappedInsnList dup()
	{
		return simple(Opcodes.DUP);
	}

	public WrappedInsnList dupX1()
	{
		return simple(Opcodes.DUP_X1);
	}

	public WrappedInsnList dupX2()
	{
		return simple(Opcodes.DUP_X2);
	}

	public WrappedInsnList dup2()
	{
		return simple(Opcodes.DUP2);
	}

	public WrappedInsnList dup2X1()
	{
		return simple(Opcodes.DUP2_X1);
	}

	public WrappedInsnList dup2X2()
	{
		return simple(Opcodes.DUP2_X2);
	}

	public WrappedInsnList swap()
	{
		return simple(Opcodes.SWAP);
	}

	public WrappedInsnList iaload()
	{
		return simple(Opcodes.IALOAD);
	}

	public WrappedInsnList laload()
	{
		return simple(Opcodes.LALOAD);
	}

	public WrappedInsnList faload()
	{
		return simple(Opcodes.FALOAD);
	}

	public WrappedInsnList daload()
	{
		return simple(Opcodes.DALOAD);
	}

	public WrappedInsnList aaload()
	{
		return simple(Opcodes.AALOAD);
	}

	public WrappedInsnList baload()
	{
		return simple(Opcodes.BALOAD);
	}

	public WrappedInsnList caload()
	{
		return simple(Opcodes.CALOAD);
	}

	public WrappedInsnList saload()
	{
		return simple(Opcodes.SALOAD);
	}

	public WrappedInsnList iastore()
	{
		return simple(Opcodes.IASTORE);
	}

	public WrappedInsnList lastore()
	{
		return simple(Opcodes.LASTORE);
	}

	public WrappedInsnList fastore()
	{
		return simple(Opcodes.FASTORE);
	}

	public WrappedInsnList dastore()
	{
		return simple(Opcodes.DASTORE);
	}

	public WrappedInsnList aastore()
	{
		return simple(Opcodes.AASTORE);
	}

	public WrappedInsnList bastore()
	{
		return simple(Opcodes.BASTORE);
	}

	public WrappedInsnList castore()
	{
		return simple(Opcodes.CASTORE);
	}

	public WrappedInsnList sastore()
	{
		return simple(Opcodes.SASTORE);
	}

	public WrappedInsnList arrayLoad(Type elementType)
	{
		Objects.requireNonNull(elementType, "elementType");

		switch (elementType.getSort())
		{
			case Type.BOOLEAN:
			case Type.BYTE:
				return baload();

			case Type.CHAR:
				return caload();

			case Type.SHORT:
				return saload();

			case Type.INT:
				return iaload();

			case Type.LONG:
				return laload();

			case Type.FLOAT:
				return faload();

			case Type.DOUBLE:
				return daload();

			case Type.ARRAY:
			case Type.OBJECT:
				return aaload();

			default:
				throw new IllegalArgumentException("Cannot load an array element of type " + elementType);
		}
	}

	public WrappedInsnList arrayStore(Type elementType)
	{
		Objects.requireNonNull(elementType, "elementType");

		switch (elementType.getSort())
		{
			case Type.BOOLEAN:
			case Type.BYTE:
				return bastore();

			case Type.CHAR:
				return castore();

			case Type.SHORT:
				return sastore();

			case Type.INT:
				return iastore();

			case Type.LONG:
				return lastore();

			case Type.FLOAT:
				return fastore();

			case Type.DOUBLE:
				return dastore();

			case Type.ARRAY:
			case Type.OBJECT:
				return aastore();

			default:
				throw new IllegalArgumentException("Cannot store an array element of type " + elementType);
		}
	}

	public WrappedInsnList iadd()
	{
		return simple(Opcodes.IADD);
	}

	public WrappedInsnList ladd()
	{
		return simple(Opcodes.LADD);
	}

	public WrappedInsnList fadd()
	{
		return simple(Opcodes.FADD);
	}

	public WrappedInsnList dadd()
	{
		return simple(Opcodes.DADD);
	}

	public WrappedInsnList isub()
	{
		return simple(Opcodes.ISUB);
	}

	public WrappedInsnList lsub()
	{
		return simple(Opcodes.LSUB);
	}

	public WrappedInsnList fsub()
	{
		return simple(Opcodes.FSUB);
	}

	public WrappedInsnList dsub()
	{
		return simple(Opcodes.DSUB);
	}

	public WrappedInsnList imul()
	{
		return simple(Opcodes.IMUL);
	}

	public WrappedInsnList lmul()
	{
		return simple(Opcodes.LMUL);
	}

	public WrappedInsnList fmul()
	{
		return simple(Opcodes.FMUL);
	}

	public WrappedInsnList dmul()
	{
		return simple(Opcodes.DMUL);
	}

	public WrappedInsnList idiv()
	{
		return simple(Opcodes.IDIV);
	}

	public WrappedInsnList ldiv()
	{
		return simple(Opcodes.LDIV);
	}

	public WrappedInsnList fdiv()
	{
		return simple(Opcodes.FDIV);
	}

	public WrappedInsnList ddiv()
	{
		return simple(Opcodes.DDIV);
	}

	public WrappedInsnList irem()
	{
		return simple(Opcodes.IREM);
	}

	public WrappedInsnList lrem()
	{
		return simple(Opcodes.LREM);
	}

	public WrappedInsnList frem()
	{
		return simple(Opcodes.FREM);
	}

	public WrappedInsnList drem()
	{
		return simple(Opcodes.DREM);
	}

	public WrappedInsnList ineg()
	{
		return simple(Opcodes.INEG);
	}

	public WrappedInsnList lneg()
	{
		return simple(Opcodes.LNEG);
	}

	public WrappedInsnList fneg()
	{
		return simple(Opcodes.FNEG);
	}

	public WrappedInsnList dneg()
	{
		return simple(Opcodes.DNEG);
	}

	public WrappedInsnList ishl()
	{
		return simple(Opcodes.ISHL);
	}

	public WrappedInsnList lshl()
	{
		return simple(Opcodes.LSHL);
	}

	public WrappedInsnList ishr()
	{
		return simple(Opcodes.ISHR);
	}

	public WrappedInsnList lshr()
	{
		return simple(Opcodes.LSHR);
	}

	public WrappedInsnList iushr()
	{
		return simple(Opcodes.IUSHR);
	}

	public WrappedInsnList lushr()
	{
		return simple(Opcodes.LUSHR);
	}

	public WrappedInsnList iand()
	{
		return simple(Opcodes.IAND);
	}

	public WrappedInsnList land()
	{
		return simple(Opcodes.LAND);
	}

	public WrappedInsnList ior()
	{
		return simple(Opcodes.IOR);
	}

	public WrappedInsnList lor()
	{
		return simple(Opcodes.LOR);
	}

	public WrappedInsnList ixor()
	{
		return simple(Opcodes.IXOR);
	}

	public WrappedInsnList lxor()
	{
		return simple(Opcodes.LXOR);
	}

	public WrappedInsnList i2l()
	{
		return simple(Opcodes.I2L);
	}

	public WrappedInsnList i2f()
	{
		return simple(Opcodes.I2F);
	}

	public WrappedInsnList i2d()
	{
		return simple(Opcodes.I2D);
	}

	public WrappedInsnList l2i()
	{
		return simple(Opcodes.L2I);
	}

	public WrappedInsnList l2f()
	{
		return simple(Opcodes.L2F);
	}

	public WrappedInsnList l2d()
	{
		return simple(Opcodes.L2D);
	}

	public WrappedInsnList f2i()
	{
		return simple(Opcodes.F2I);
	}

	public WrappedInsnList f2l()
	{
		return simple(Opcodes.F2L);
	}

	public WrappedInsnList f2d()
	{
		return simple(Opcodes.F2D);
	}

	public WrappedInsnList d2i()
	{
		return simple(Opcodes.D2I);
	}

	public WrappedInsnList d2l()
	{
		return simple(Opcodes.D2L);
	}

	public WrappedInsnList d2f()
	{
		return simple(Opcodes.D2F);
	}

	public WrappedInsnList i2b()
	{
		return simple(Opcodes.I2B);
	}

	public WrappedInsnList i2c()
	{
		return simple(Opcodes.I2C);
	}

	public WrappedInsnList i2s()
	{
		return simple(Opcodes.I2S);
	}

	public WrappedInsnList lcmp()
	{
		return simple(Opcodes.LCMP);
	}

	public WrappedInsnList fcmpl()
	{
		return simple(Opcodes.FCMPL);
	}

	public WrappedInsnList fcmpg()
	{
		return simple(Opcodes.FCMPG);
	}

	public WrappedInsnList dcmpl()
	{
		return simple(Opcodes.DCMPL);
	}

	public WrappedInsnList dcmpg()
	{
		return simple(Opcodes.DCMPG);
	}

	public WrappedInsnList ifeq(LabelNode label)
	{
		return jump(Opcodes.IFEQ, label);
	}

	public WrappedInsnList ifne(LabelNode label)
	{
		return jump(Opcodes.IFNE, label);
	}

	public WrappedInsnList iflt(LabelNode label)
	{
		return jump(Opcodes.IFLT, label);
	}

	public WrappedInsnList ifge(LabelNode label)
	{
		return jump(Opcodes.IFGE, label);
	}

	public WrappedInsnList ifgt(LabelNode label)
	{
		return jump(Opcodes.IFGT, label);
	}

	public WrappedInsnList ifle(LabelNode label)
	{
		return jump(Opcodes.IFLE, label);
	}

	public WrappedInsnList ifIcmpEq(LabelNode label)
	{
		return jump(Opcodes.IF_ICMPEQ, label);
	}

	public WrappedInsnList ifIcmpNe(LabelNode label)
	{
		return jump(Opcodes.IF_ICMPNE, label);
	}

	public WrappedInsnList ifIcmpLt(LabelNode label)
	{
		return jump(Opcodes.IF_ICMPLT, label);
	}

	public WrappedInsnList ifIcmpGe(LabelNode label)
	{
		return jump(Opcodes.IF_ICMPGE, label);
	}

	public WrappedInsnList ifIcmpGt(LabelNode label)
	{
		return jump(Opcodes.IF_ICMPGT, label);
	}

	public WrappedInsnList ifIcmpLe(LabelNode label)
	{
		return jump(Opcodes.IF_ICMPLE, label);
	}

	public WrappedInsnList ifAcmpEq(LabelNode label)
	{
		return jump(Opcodes.IF_ACMPEQ, label);
	}

	public WrappedInsnList ifAcmpNe(LabelNode label)
	{
		return jump(Opcodes.IF_ACMPNE, label);
	}

	public WrappedInsnList ifNull(LabelNode label)
	{
		return jump(Opcodes.IFNULL, label);
	}

	public WrappedInsnList ifNonNull(LabelNode label)
	{
		return jump(Opcodes.IFNONNULL, label);
	}

	public WrappedInsnList goTo(LabelNode label)
	{
		return jump(Opcodes.GOTO, label);
	}

	public WrappedInsnList tableSwitch(int min, int max, LabelNode defaultLabel, LabelNode... labels)
	{
		requireTableSwitch(min, max, defaultLabel, labels);
		return add(new TableSwitchInsnNode(min, max, defaultLabel, labels));
	}

	public WrappedInsnList lookupSwitch(LabelNode defaultLabel, int[] keys, LabelNode[] labels)
	{
		requireLookupSwitch(defaultLabel, keys, labels);
		return add(new LookupSwitchInsnNode(defaultLabel, keys, labels));
	}

	public WrappedInsnList returnVoid()
	{
		return simple(Opcodes.RETURN);
	}

	public WrappedInsnList ireturn()
	{
		return simple(Opcodes.IRETURN);
	}

	public WrappedInsnList lreturn()
	{
		return simple(Opcodes.LRETURN);
	}

	public WrappedInsnList freturn()
	{
		return simple(Opcodes.FRETURN);
	}

	public WrappedInsnList dreturn()
	{
		return simple(Opcodes.DRETURN);
	}

	public WrappedInsnList areturn()
	{
		return simple(Opcodes.ARETURN);
	}

	public WrappedInsnList athrow()
	{
		return simple(Opcodes.ATHROW);
	}

	public WrappedInsnList getStatic(String owner, String name, String descriptor)
	{
		return fieldInstruction(Opcodes.GETSTATIC, owner, name, descriptor);
	}

	public WrappedInsnList getStatic(String owner, String name, Type type)
	{
		return getStatic(owner, name, requireFieldType(type).getDescriptor());
	}

	public WrappedInsnList putStatic(String owner, String name, String descriptor)
	{
		return fieldInstruction(Opcodes.PUTSTATIC, owner, name, descriptor);
	}

	public WrappedInsnList putStatic(String owner, String name, Type type)
	{
		return putStatic(owner, name, requireFieldType(type).getDescriptor());
	}

	public WrappedInsnList getField(String owner, String name, String descriptor)
	{
		return fieldInstruction(Opcodes.GETFIELD, owner, name, descriptor);
	}

	public WrappedInsnList getField(String owner, String name, Type type)
	{
		return getField(owner, name, requireFieldType(type).getDescriptor());
	}

	public WrappedInsnList putField(String owner, String name, String descriptor)
	{
		return fieldInstruction(Opcodes.PUTFIELD, owner, name, descriptor);
	}

	public WrappedInsnList putField(String owner, String name, Type type)
	{
		return putField(owner, name, requireFieldType(type).getDescriptor());
	}

	public WrappedInsnList invokeVirtual(String owner, String name, String descriptor)
	{
		return methodInstruction(Opcodes.INVOKEVIRTUAL, owner, name, descriptor, false);
	}

	public WrappedInsnList invokeVirtual(String owner, String name, Type methodType)
	{
		return invokeVirtual(owner, name, requireMethodType(methodType).getDescriptor());
	}

	public WrappedInsnList invokeStatic(String owner, String name, String descriptor)
	{
		return methodInstruction(Opcodes.INVOKESTATIC, owner, name, descriptor, false);
	}

	public WrappedInsnList invokeStatic(String owner, String name, Type methodType)
	{
		return invokeStatic(owner, name, requireMethodType(methodType).getDescriptor());
	}

	public WrappedInsnList invokeInterface(String owner, String name, String descriptor)
	{
		return methodInstruction(Opcodes.INVOKEINTERFACE, owner, name, descriptor, true);
	}

	public WrappedInsnList invokeInterface(String owner, String name, Type methodType)
	{
		return invokeInterface(owner, name, requireMethodType(methodType).getDescriptor());
	}

	public WrappedInsnList invokeSpecial(String owner, String name, String descriptor)
	{
		return methodInstruction(Opcodes.INVOKESPECIAL, owner, name, descriptor, false);
	}

	public WrappedInsnList invokeSpecial(String owner, String name, Type methodType)
	{
		return invokeSpecial(owner, name, requireMethodType(methodType).getDescriptor());
	}

	public WrappedInsnList invokeDynamic(String name, String descriptor, Handle bootstrapMethod, Object... bootstrapArguments)
	{
		Objects.requireNonNull(bootstrapArguments, "bootstrapArguments");

		return add(new InvokeDynamicInsnNode(
			requireText(name, "name"),
			requireText(descriptor, "descriptor"),
			Objects.requireNonNull(bootstrapMethod, "bootstrapMethod"),
			bootstrapArguments));
	}

	public WrappedInsnList invokeDynamic(String name, Type methodType, Handle bootstrapMethod, Object... bootstrapArguments)
	{
		return invokeDynamic(name, requireMethodType(methodType).getDescriptor(), bootstrapMethod, bootstrapArguments);
	}

	public WrappedInsnList newObject(String internalName)
	{
		return typeInstruction(Opcodes.NEW, internalName);
	}

	public WrappedInsnList checkCast(String internalName)
	{
		return typeInstruction(Opcodes.CHECKCAST, internalName);
	}

	public WrappedInsnList checkCast(Type type)
	{
		Objects.requireNonNull(type, "type");

		if (type.getSort() != Type.OBJECT && type.getSort() != Type.ARRAY)
		{
			throw new IllegalArgumentException("CHECKCAST requires an object or array type: " + type);
		}

		return checkCast(type.getInternalName());
	}

	public WrappedInsnList instanceOf(String internalName)
	{
		return typeInstruction(Opcodes.INSTANCEOF, internalName);
	}

	public WrappedInsnList instanceOf(Type type)
	{
		Objects.requireNonNull(type, "type");

		if (type.getSort() != Type.OBJECT && type.getSort() != Type.ARRAY)
		{
			throw new IllegalArgumentException("INSTANCEOF requires an object or array type: " + type);
		}

		return instanceOf(type.getInternalName());
	}

	public WrappedInsnList newPrimitiveArray(int operand)
	{
		requireNewArrayType(operand);
		return intInstruction(Opcodes.NEWARRAY, operand);
	}

	public WrappedInsnList newReferenceArray(String componentInternalName)
	{
		return typeInstruction(Opcodes.ANEWARRAY, componentInternalName);
	}

	public WrappedInsnList newReferenceArray(Type componentType)
	{
		Objects.requireNonNull(componentType, "componentType");

		if (componentType.getSort() != Type.OBJECT && componentType.getSort() != Type.ARRAY)
		{
			throw new IllegalArgumentException("ANEWARRAY requires an object or array component type: " + componentType);
		}

		return newReferenceArray(componentType.getInternalName());
	}

	public WrappedInsnList arrayLength()
	{
		return simple(Opcodes.ARRAYLENGTH);
	}

	public WrappedInsnList monitorEnter()
	{
		return simple(Opcodes.MONITORENTER);
	}

	public WrappedInsnList monitorExit()
	{
		return simple(Opcodes.MONITOREXIT);
	}

	public WrappedInsnList mark(LabelNode label)
	{
		return add(requireLabel(label, "label"));
	}

	public WrappedInsnList lineNumber(int line, LabelNode start)
	{
		if (line < 0)
		{
			throw new IllegalArgumentException("line must not be negative");
		}

		return add(new LineNumberNode(line, requireLabel(start, "start")));
	}

	public WrappedInsnList simple(int opcode)
	{
		return add(new InsnNode(opcode));
	}

	public WrappedInsnList intInstruction(int opcode, int operand)
	{
		requireOpcode(opcode, Opcodes.BIPUSH, Opcodes.SIPUSH, Opcodes.NEWARRAY);

		if (opcode == Opcodes.BIPUSH && (operand < Byte.MIN_VALUE || operand > Byte.MAX_VALUE))
		{
			throw new IllegalArgumentException("BIPUSH operand out of range: " + operand);
		}

		if (opcode == Opcodes.SIPUSH && (operand < Short.MIN_VALUE || operand > Short.MAX_VALUE))
		{
			throw new IllegalArgumentException("SIPUSH operand out of range: " + operand);
		}

		if (opcode == Opcodes.NEWARRAY)
		{
			requireNewArrayType(operand);
		}

		return add(new IntInsnNode(opcode, operand));
	}

	public WrappedInsnList varInstruction(int opcode, int index)
	{
		requireOpcode(
			opcode,
			Opcodes.ILOAD,
			Opcodes.LLOAD,
			Opcodes.FLOAD,
			Opcodes.DLOAD,
			Opcodes.ALOAD,
			Opcodes.ISTORE,
			Opcodes.LSTORE,
			Opcodes.FSTORE,
			Opcodes.DSTORE,
			Opcodes.ASTORE,
			Opcodes.RET);

		return add(new VarInsnNode(opcode, requireLocalIndex(index)));
	}

	public WrappedInsnList typeInstruction(int opcode, String type)
	{
		requireOpcode(opcode, Opcodes.NEW, Opcodes.ANEWARRAY, Opcodes.CHECKCAST, Opcodes.INSTANCEOF);
		return add(new TypeInsnNode(opcode, requireText(type, "type")));
	}

	public WrappedInsnList fieldInstruction(int opcode, String owner, String name, String descriptor)
	{
		requireOpcode(opcode, Opcodes.GETSTATIC, Opcodes.PUTSTATIC, Opcodes.GETFIELD, Opcodes.PUTFIELD);

		return add(new FieldInsnNode(
			opcode,
			requireText(owner, "owner"),
			requireText(name, "name"),
			requireText(descriptor, "descriptor")));
	}

	public WrappedInsnList fieldInstruction(int opcode, String owner, String name, Type type)
	{
		return fieldInstruction(opcode, owner, name, requireFieldType(type).getDescriptor());
	}

	public WrappedInsnList methodInstruction(int opcode, String owner, String name, String descriptor, boolean isInterface)
	{
		requireOpcode(opcode, Opcodes.INVOKEVIRTUAL, Opcodes.INVOKESPECIAL, Opcodes.INVOKESTATIC, Opcodes.INVOKEINTERFACE);

		if (opcode == Opcodes.INVOKEINTERFACE && !isInterface)
		{
			throw new IllegalArgumentException("INVOKEINTERFACE requires isInterface=true");
		}

		return add(new MethodInsnNode(
			opcode,
			requireText(owner, "owner"),
			requireText(name, "name"),
			requireText(descriptor, "descriptor"),
			isInterface));
	}

	public WrappedInsnList methodInstruction(int opcode, String owner, String name, Type methodType, boolean isInterface)
	{
		return methodInstruction(opcode, owner, name, requireMethodType(methodType).getDescriptor(), isInterface);
	}

	private WrappedInsnList jump(int opcode, LabelNode label)
	{
		requireOpcode(
			opcode,
			Opcodes.IFEQ,
			Opcodes.IFNE,
			Opcodes.IFLT,
			Opcodes.IFGE,
			Opcodes.IFGT,
			Opcodes.IFLE,
			Opcodes.IF_ICMPEQ,
			Opcodes.IF_ICMPNE,
			Opcodes.IF_ICMPLT,
			Opcodes.IF_ICMPGE,
			Opcodes.IF_ICMPGT,
			Opcodes.IF_ICMPLE,
			Opcodes.IF_ACMPEQ,
			Opcodes.IF_ACMPNE,
			Opcodes.GOTO,
			Opcodes.JSR,
			Opcodes.IFNULL,
			Opcodes.IFNONNULL);

		return add(new JumpInsnNode(opcode, requireLabel(label, "label")));
	}
}