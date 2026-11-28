package com.google.protobuf;

import java.io.Serializable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M {
    private static final /* synthetic */ M[] $VALUES;
    public static final M BOOLEAN;
    public static final M BYTE_STRING;
    public static final M DOUBLE;
    public static final M ENUM;
    public static final M FLOAT;
    public static final M INT;
    public static final M LONG;
    public static final M MESSAGE;
    public static final M STRING;
    public static final M VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        M m10 = new M("VOID", 0, Void.class, Void.class, null);
        VOID = m10;
        Class cls = Integer.TYPE;
        M m11 = new M("INT", 1, cls, Integer.class, 0);
        INT = m11;
        M m12 = new M("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = m12;
        M m13 = new M("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = m13;
        M m14 = new M("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = m14;
        M m15 = new M("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = m15;
        M m16 = new M("STRING", 6, String.class, String.class, "");
        STRING = m16;
        M m17 = new M("BYTE_STRING", 7, AbstractC4890h.class, AbstractC4890h.class, AbstractC4890h.f55854b);
        BYTE_STRING = m17;
        M m18 = new M("ENUM", 8, cls, Integer.class, null);
        ENUM = m18;
        M m19 = new M("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = m19;
        $VALUES = new M[]{m10, m11, m12, m13, m14, m15, m16, m17, m18, m19};
    }

    public M(String str, int i10, Class cls, Class cls2, Serializable serializable) {
        super(str, i10);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static M valueOf(String str) {
        return (M) Enum.valueOf(M.class, str);
    }

    public static M[] values() {
        return (M[]) $VALUES.clone();
    }

    public final Class<?> a() {
        return this.boxedType;
    }
}
