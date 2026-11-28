package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8891A {
    private static final /* synthetic */ EnumC8891A[] $VALUES;
    public static final EnumC8891A BOOLEAN;
    public static final EnumC8891A BYTE_STRING;
    public static final EnumC8891A DOUBLE;
    public static final EnumC8891A ENUM;
    public static final EnumC8891A FLOAT;
    public static final EnumC8891A INT;
    public static final EnumC8891A LONG;
    public static final EnumC8891A MESSAGE;
    public static final EnumC8891A STRING;
    public static final EnumC8891A VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        EnumC8891A enumC8891A = new EnumC8891A("VOID", 0, Void.class, Void.class, null);
        VOID = enumC8891A;
        Class cls = Integer.TYPE;
        EnumC8891A enumC8891A2 = new EnumC8891A("INT", 1, cls, Integer.class, 0);
        INT = enumC8891A2;
        EnumC8891A enumC8891A3 = new EnumC8891A("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = enumC8891A3;
        EnumC8891A enumC8891A4 = new EnumC8891A("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = enumC8891A4;
        EnumC8891A enumC8891A5 = new EnumC8891A("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = enumC8891A5;
        EnumC8891A enumC8891A6 = new EnumC8891A("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = enumC8891A6;
        EnumC8891A enumC8891A7 = new EnumC8891A("STRING", 6, String.class, String.class, "");
        STRING = enumC8891A7;
        EnumC8891A enumC8891A8 = new EnumC8891A("BYTE_STRING", 7, AbstractC8930h.class, AbstractC8930h.class, AbstractC8930h.f31122b);
        BYTE_STRING = enumC8891A8;
        EnumC8891A enumC8891A9 = new EnumC8891A("ENUM", 8, cls, Integer.class, null);
        ENUM = enumC8891A9;
        EnumC8891A enumC8891A10 = new EnumC8891A("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = enumC8891A10;
        $VALUES = new EnumC8891A[]{enumC8891A, enumC8891A2, enumC8891A3, enumC8891A4, enumC8891A5, enumC8891A6, enumC8891A7, enumC8891A8, enumC8891A9, enumC8891A10};
    }

    public EnumC8891A(String str, int i10, Class cls, Class cls2, Serializable serializable) {
        super(str, i10);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static EnumC8891A valueOf(String str) {
        return (EnumC8891A) Enum.valueOf(EnumC8891A.class, str);
    }

    public static EnumC8891A[] values() {
        return (EnumC8891A[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class<?> m11721a() {
        return this.boxedType;
    }
}
