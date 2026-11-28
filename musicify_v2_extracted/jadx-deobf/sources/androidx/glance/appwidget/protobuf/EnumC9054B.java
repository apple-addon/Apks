package androidx.glance.appwidget.protobuf;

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
/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9054B {
    private static final /* synthetic */ EnumC9054B[] $VALUES;
    public static final EnumC9054B BOOLEAN;
    public static final EnumC9054B BYTE_STRING;
    public static final EnumC9054B DOUBLE;
    public static final EnumC9054B ENUM;
    public static final EnumC9054B FLOAT;
    public static final EnumC9054B INT;
    public static final EnumC9054B LONG;
    public static final EnumC9054B MESSAGE;
    public static final EnumC9054B STRING;
    public static final EnumC9054B VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        EnumC9054B enumC9054B = new EnumC9054B("VOID", 0, Void.class, Void.class, null);
        VOID = enumC9054B;
        Class cls = Integer.TYPE;
        EnumC9054B enumC9054B2 = new EnumC9054B("INT", 1, cls, Integer.class, 0);
        INT = enumC9054B2;
        EnumC9054B enumC9054B3 = new EnumC9054B("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = enumC9054B3;
        EnumC9054B enumC9054B4 = new EnumC9054B("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = enumC9054B4;
        EnumC9054B enumC9054B5 = new EnumC9054B("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = enumC9054B5;
        EnumC9054B enumC9054B6 = new EnumC9054B("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = enumC9054B6;
        EnumC9054B enumC9054B7 = new EnumC9054B("STRING", 6, String.class, String.class, "");
        STRING = enumC9054B7;
        EnumC9054B enumC9054B8 = new EnumC9054B("BYTE_STRING", 7, AbstractC9094i.class, AbstractC9094i.class, AbstractC9094i.f31752b);
        BYTE_STRING = enumC9054B8;
        EnumC9054B enumC9054B9 = new EnumC9054B("ENUM", 8, cls, Integer.class, null);
        ENUM = enumC9054B9;
        EnumC9054B enumC9054B10 = new EnumC9054B("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = enumC9054B10;
        $VALUES = new EnumC9054B[]{enumC9054B, enumC9054B2, enumC9054B3, enumC9054B4, enumC9054B5, enumC9054B6, enumC9054B7, enumC9054B8, enumC9054B9, enumC9054B10};
    }

    public EnumC9054B(String str, int i10, Class cls, Class cls2, Serializable serializable) {
        super(str, i10);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static EnumC9054B valueOf(String str) {
        return (EnumC9054B) Enum.valueOf(EnumC9054B.class, str);
    }

    public static EnumC9054B[] values() {
        return (EnumC9054B[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class<?> m12382a() {
        return this.boxedType;
    }
}
