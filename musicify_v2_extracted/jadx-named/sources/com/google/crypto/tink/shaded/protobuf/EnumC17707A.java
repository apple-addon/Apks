package com.google.crypto.tink.shaded.protobuf;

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
/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC17707A {
    private static final /* synthetic */ EnumC17707A[] $VALUES;
    public static final EnumC17707A BOOLEAN;
    public static final EnumC17707A BYTE_STRING;
    public static final EnumC17707A DOUBLE;
    public static final EnumC17707A ENUM;
    public static final EnumC17707A FLOAT;
    public static final EnumC17707A INT;
    public static final EnumC17707A LONG;
    public static final EnumC17707A MESSAGE;
    public static final EnumC17707A STRING;
    public static final EnumC17707A VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        EnumC17707A enumC17707A = new EnumC17707A("VOID", 0, Void.class, Void.class, null);
        VOID = enumC17707A;
        Class cls = Integer.TYPE;
        EnumC17707A enumC17707A2 = new EnumC17707A("INT", 1, cls, Integer.class, 0);
        INT = enumC17707A2;
        EnumC17707A enumC17707A3 = new EnumC17707A("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = enumC17707A3;
        EnumC17707A enumC17707A4 = new EnumC17707A("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = enumC17707A4;
        EnumC17707A enumC17707A5 = new EnumC17707A("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = enumC17707A5;
        EnumC17707A enumC17707A6 = new EnumC17707A("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = enumC17707A6;
        EnumC17707A enumC17707A7 = new EnumC17707A("STRING", 6, String.class, String.class, "");
        STRING = enumC17707A7;
        EnumC17707A enumC17707A8 = new EnumC17707A("BYTE_STRING", 7, AbstractC17746h.class, AbstractC17746h.class, AbstractC17746h.f56916b);
        BYTE_STRING = enumC17707A8;
        EnumC17707A enumC17707A9 = new EnumC17707A("ENUM", 8, cls, Integer.class, null);
        ENUM = enumC17707A9;
        EnumC17707A enumC17707A10 = new EnumC17707A("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = enumC17707A10;
        $VALUES = new EnumC17707A[]{enumC17707A, enumC17707A2, enumC17707A3, enumC17707A4, enumC17707A5, enumC17707A6, enumC17707A7, enumC17707A8, enumC17707A9, enumC17707A10};
    }

    public EnumC17707A(String str, int i10, Class cls, Class cls2, Serializable serializable) {
        super(str, i10);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static EnumC17707A valueOf(String str) {
        return (EnumC17707A) Enum.valueOf(EnumC17707A.class, str);
    }

    public static EnumC17707A[] values() {
        return (EnumC17707A[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class<?> m22598a() {
        return this.boxedType;
    }
}
