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
/* JADX INFO: renamed from: com.google.protobuf.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC17953M {
    private static final /* synthetic */ EnumC17953M[] $VALUES;
    public static final EnumC17953M BOOLEAN;
    public static final EnumC17953M BYTE_STRING;
    public static final EnumC17953M DOUBLE;
    public static final EnumC17953M ENUM;
    public static final EnumC17953M FLOAT;
    public static final EnumC17953M INT;
    public static final EnumC17953M LONG;
    public static final EnumC17953M MESSAGE;
    public static final EnumC17953M STRING;
    public static final EnumC17953M VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        EnumC17953M enumC17953M = new EnumC17953M("VOID", 0, Void.class, Void.class, null);
        VOID = enumC17953M;
        Class cls = Integer.TYPE;
        EnumC17953M enumC17953M2 = new EnumC17953M("INT", 1, cls, Integer.class, 0);
        INT = enumC17953M2;
        EnumC17953M enumC17953M3 = new EnumC17953M("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = enumC17953M3;
        EnumC17953M enumC17953M4 = new EnumC17953M("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = enumC17953M4;
        EnumC17953M enumC17953M5 = new EnumC17953M("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = enumC17953M5;
        EnumC17953M enumC17953M6 = new EnumC17953M("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = enumC17953M6;
        EnumC17953M enumC17953M7 = new EnumC17953M("STRING", 6, String.class, String.class, "");
        STRING = enumC17953M7;
        EnumC17953M enumC17953M8 = new EnumC17953M("BYTE_STRING", 7, AbstractC17989h.class, AbstractC17989h.class, AbstractC17989h.f57332b);
        BYTE_STRING = enumC17953M8;
        EnumC17953M enumC17953M9 = new EnumC17953M("ENUM", 8, cls, Integer.class, null);
        ENUM = enumC17953M9;
        EnumC17953M enumC17953M10 = new EnumC17953M("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = enumC17953M10;
        $VALUES = new EnumC17953M[]{enumC17953M, enumC17953M2, enumC17953M3, enumC17953M4, enumC17953M5, enumC17953M6, enumC17953M7, enumC17953M8, enumC17953M9, enumC17953M10};
    }

    public EnumC17953M(String str, int i10, Class cls, Class cls2, Serializable serializable) {
        super(str, i10);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static EnumC17953M valueOf(String str) {
        return (EnumC17953M) Enum.valueOf(EnumC17953M.class, str);
    }

    public static EnumC17953M[] values() {
        return (EnumC17953M[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class<?> m23311a() {
        return this.boxedType;
    }
}
