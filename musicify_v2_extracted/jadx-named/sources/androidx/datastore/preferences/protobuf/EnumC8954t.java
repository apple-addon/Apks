package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8954t {
    private static final /* synthetic */ EnumC8954t[] $VALUES;
    public static final EnumC8954t BOOL;
    public static final EnumC8954t BOOL_LIST;
    public static final EnumC8954t BOOL_LIST_PACKED;
    public static final EnumC8954t BYTES;
    public static final EnumC8954t BYTES_LIST;
    public static final EnumC8954t DOUBLE;
    public static final EnumC8954t DOUBLE_LIST;
    public static final EnumC8954t DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC8954t ENUM;
    public static final EnumC8954t ENUM_LIST;
    public static final EnumC8954t ENUM_LIST_PACKED;
    public static final EnumC8954t FIXED32;
    public static final EnumC8954t FIXED32_LIST;
    public static final EnumC8954t FIXED32_LIST_PACKED;
    public static final EnumC8954t FIXED64;
    public static final EnumC8954t FIXED64_LIST;
    public static final EnumC8954t FIXED64_LIST_PACKED;
    public static final EnumC8954t FLOAT;
    public static final EnumC8954t FLOAT_LIST;
    public static final EnumC8954t FLOAT_LIST_PACKED;
    public static final EnumC8954t GROUP;
    public static final EnumC8954t GROUP_LIST;
    public static final EnumC8954t INT32;
    public static final EnumC8954t INT32_LIST;
    public static final EnumC8954t INT32_LIST_PACKED;
    public static final EnumC8954t INT64;
    public static final EnumC8954t INT64_LIST;
    public static final EnumC8954t INT64_LIST_PACKED;
    public static final EnumC8954t MAP;
    public static final EnumC8954t MESSAGE;
    public static final EnumC8954t MESSAGE_LIST;
    public static final EnumC8954t SFIXED32;
    public static final EnumC8954t SFIXED32_LIST;
    public static final EnumC8954t SFIXED32_LIST_PACKED;
    public static final EnumC8954t SFIXED64;
    public static final EnumC8954t SFIXED64_LIST;
    public static final EnumC8954t SFIXED64_LIST_PACKED;
    public static final EnumC8954t SINT32;
    public static final EnumC8954t SINT32_LIST;
    public static final EnumC8954t SINT32_LIST_PACKED;
    public static final EnumC8954t SINT64;
    public static final EnumC8954t SINT64_LIST;
    public static final EnumC8954t SINT64_LIST_PACKED;
    public static final EnumC8954t STRING;
    public static final EnumC8954t STRING_LIST;
    public static final EnumC8954t UINT32;
    public static final EnumC8954t UINT32_LIST;
    public static final EnumC8954t UINT32_LIST_PACKED;
    public static final EnumC8954t UINT64;
    public static final EnumC8954t UINT64_LIST;
    public static final EnumC8954t UINT64_LIST_PACKED;
    private static final EnumC8954t[] VALUES;
    private final b collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id */
    private final int f31214id;
    private final EnumC8891A javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31215a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f31216b;

        static {
            int[] iArr = new int[EnumC8891A.values().length];
            f31216b = iArr;
            try {
                iArr[EnumC8891A.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31216b[EnumC8891A.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31216b[EnumC8891A.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f31215a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31215a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31215a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean isList;

        b(boolean z10) {
            this.isList = z10;
        }
    }

    static {
        b bVar = b.SCALAR;
        EnumC8891A enumC8891A = EnumC8891A.DOUBLE;
        EnumC8954t enumC8954t = new EnumC8954t("DOUBLE", 0, 0, bVar, enumC8891A);
        DOUBLE = enumC8954t;
        EnumC8891A enumC8891A2 = EnumC8891A.FLOAT;
        EnumC8954t enumC8954t2 = new EnumC8954t("FLOAT", 1, 1, bVar, enumC8891A2);
        FLOAT = enumC8954t2;
        EnumC8891A enumC8891A3 = EnumC8891A.LONG;
        EnumC8954t enumC8954t3 = new EnumC8954t("INT64", 2, 2, bVar, enumC8891A3);
        INT64 = enumC8954t3;
        EnumC8954t enumC8954t4 = new EnumC8954t("UINT64", 3, 3, bVar, enumC8891A3);
        UINT64 = enumC8954t4;
        EnumC8891A enumC8891A4 = EnumC8891A.INT;
        EnumC8954t enumC8954t5 = new EnumC8954t("INT32", 4, 4, bVar, enumC8891A4);
        INT32 = enumC8954t5;
        EnumC8954t enumC8954t6 = new EnumC8954t("FIXED64", 5, 5, bVar, enumC8891A3);
        FIXED64 = enumC8954t6;
        EnumC8954t enumC8954t7 = new EnumC8954t("FIXED32", 6, 6, bVar, enumC8891A4);
        FIXED32 = enumC8954t7;
        EnumC8891A enumC8891A5 = EnumC8891A.BOOLEAN;
        EnumC8954t enumC8954t8 = new EnumC8954t("BOOL", 7, 7, bVar, enumC8891A5);
        BOOL = enumC8954t8;
        EnumC8891A enumC8891A6 = EnumC8891A.STRING;
        EnumC8954t enumC8954t9 = new EnumC8954t("STRING", 8, 8, bVar, enumC8891A6);
        STRING = enumC8954t9;
        EnumC8891A enumC8891A7 = EnumC8891A.MESSAGE;
        EnumC8954t enumC8954t10 = new EnumC8954t("MESSAGE", 9, 9, bVar, enumC8891A7);
        MESSAGE = enumC8954t10;
        EnumC8891A enumC8891A8 = EnumC8891A.BYTE_STRING;
        EnumC8954t enumC8954t11 = new EnumC8954t("BYTES", 10, 10, bVar, enumC8891A8);
        BYTES = enumC8954t11;
        EnumC8954t enumC8954t12 = new EnumC8954t("UINT32", 11, 11, bVar, enumC8891A4);
        UINT32 = enumC8954t12;
        EnumC8891A enumC8891A9 = EnumC8891A.ENUM;
        EnumC8954t enumC8954t13 = new EnumC8954t("ENUM", 12, 12, bVar, enumC8891A9);
        ENUM = enumC8954t13;
        EnumC8954t enumC8954t14 = new EnumC8954t("SFIXED32", 13, 13, bVar, enumC8891A4);
        SFIXED32 = enumC8954t14;
        EnumC8954t enumC8954t15 = new EnumC8954t("SFIXED64", 14, 14, bVar, enumC8891A3);
        SFIXED64 = enumC8954t15;
        EnumC8954t enumC8954t16 = new EnumC8954t("SINT32", 15, 15, bVar, enumC8891A4);
        SINT32 = enumC8954t16;
        EnumC8954t enumC8954t17 = new EnumC8954t("SINT64", 16, 16, bVar, enumC8891A3);
        SINT64 = enumC8954t17;
        EnumC8954t enumC8954t18 = new EnumC8954t("GROUP", 17, 17, bVar, enumC8891A7);
        GROUP = enumC8954t18;
        b bVar2 = b.VECTOR;
        EnumC8954t enumC8954t19 = new EnumC8954t("DOUBLE_LIST", 18, 18, bVar2, enumC8891A);
        DOUBLE_LIST = enumC8954t19;
        EnumC8954t enumC8954t20 = new EnumC8954t("FLOAT_LIST", 19, 19, bVar2, enumC8891A2);
        FLOAT_LIST = enumC8954t20;
        EnumC8954t enumC8954t21 = new EnumC8954t("INT64_LIST", 20, 20, bVar2, enumC8891A3);
        INT64_LIST = enumC8954t21;
        EnumC8954t enumC8954t22 = new EnumC8954t("UINT64_LIST", 21, 21, bVar2, enumC8891A3);
        UINT64_LIST = enumC8954t22;
        EnumC8954t enumC8954t23 = new EnumC8954t("INT32_LIST", 22, 22, bVar2, enumC8891A4);
        INT32_LIST = enumC8954t23;
        EnumC8954t enumC8954t24 = new EnumC8954t("FIXED64_LIST", 23, 23, bVar2, enumC8891A3);
        FIXED64_LIST = enumC8954t24;
        EnumC8954t enumC8954t25 = new EnumC8954t("FIXED32_LIST", 24, 24, bVar2, enumC8891A4);
        FIXED32_LIST = enumC8954t25;
        EnumC8954t enumC8954t26 = new EnumC8954t("BOOL_LIST", 25, 25, bVar2, enumC8891A5);
        BOOL_LIST = enumC8954t26;
        EnumC8954t enumC8954t27 = new EnumC8954t("STRING_LIST", 26, 26, bVar2, enumC8891A6);
        STRING_LIST = enumC8954t27;
        EnumC8954t enumC8954t28 = new EnumC8954t("MESSAGE_LIST", 27, 27, bVar2, enumC8891A7);
        MESSAGE_LIST = enumC8954t28;
        EnumC8954t enumC8954t29 = new EnumC8954t("BYTES_LIST", 28, 28, bVar2, enumC8891A8);
        BYTES_LIST = enumC8954t29;
        EnumC8954t enumC8954t30 = new EnumC8954t("UINT32_LIST", 29, 29, bVar2, enumC8891A4);
        UINT32_LIST = enumC8954t30;
        EnumC8954t enumC8954t31 = new EnumC8954t("ENUM_LIST", 30, 30, bVar2, enumC8891A9);
        ENUM_LIST = enumC8954t31;
        EnumC8954t enumC8954t32 = new EnumC8954t("SFIXED32_LIST", 31, 31, bVar2, enumC8891A4);
        SFIXED32_LIST = enumC8954t32;
        EnumC8954t enumC8954t33 = new EnumC8954t("SFIXED64_LIST", 32, 32, bVar2, enumC8891A3);
        SFIXED64_LIST = enumC8954t33;
        EnumC8954t enumC8954t34 = new EnumC8954t("SINT32_LIST", 33, 33, bVar2, enumC8891A4);
        SINT32_LIST = enumC8954t34;
        EnumC8954t enumC8954t35 = new EnumC8954t("SINT64_LIST", 34, 34, bVar2, enumC8891A3);
        SINT64_LIST = enumC8954t35;
        b bVar3 = b.PACKED_VECTOR;
        EnumC8954t enumC8954t36 = new EnumC8954t("DOUBLE_LIST_PACKED", 35, 35, bVar3, enumC8891A);
        DOUBLE_LIST_PACKED = enumC8954t36;
        EnumC8954t enumC8954t37 = new EnumC8954t("FLOAT_LIST_PACKED", 36, 36, bVar3, enumC8891A2);
        FLOAT_LIST_PACKED = enumC8954t37;
        EnumC8954t enumC8954t38 = new EnumC8954t("INT64_LIST_PACKED", 37, 37, bVar3, enumC8891A3);
        INT64_LIST_PACKED = enumC8954t38;
        EnumC8954t enumC8954t39 = new EnumC8954t("UINT64_LIST_PACKED", 38, 38, bVar3, enumC8891A3);
        UINT64_LIST_PACKED = enumC8954t39;
        EnumC8954t enumC8954t40 = new EnumC8954t("INT32_LIST_PACKED", 39, 39, bVar3, enumC8891A4);
        INT32_LIST_PACKED = enumC8954t40;
        EnumC8954t enumC8954t41 = new EnumC8954t("FIXED64_LIST_PACKED", 40, 40, bVar3, enumC8891A3);
        FIXED64_LIST_PACKED = enumC8954t41;
        EnumC8954t enumC8954t42 = new EnumC8954t("FIXED32_LIST_PACKED", 41, 41, bVar3, enumC8891A4);
        FIXED32_LIST_PACKED = enumC8954t42;
        EnumC8954t enumC8954t43 = new EnumC8954t("BOOL_LIST_PACKED", 42, 42, bVar3, enumC8891A5);
        BOOL_LIST_PACKED = enumC8954t43;
        EnumC8954t enumC8954t44 = new EnumC8954t("UINT32_LIST_PACKED", 43, 43, bVar3, enumC8891A4);
        UINT32_LIST_PACKED = enumC8954t44;
        EnumC8954t enumC8954t45 = new EnumC8954t("ENUM_LIST_PACKED", 44, 44, bVar3, enumC8891A9);
        ENUM_LIST_PACKED = enumC8954t45;
        EnumC8954t enumC8954t46 = new EnumC8954t("SFIXED32_LIST_PACKED", 45, 45, bVar3, enumC8891A4);
        SFIXED32_LIST_PACKED = enumC8954t46;
        EnumC8954t enumC8954t47 = new EnumC8954t("SFIXED64_LIST_PACKED", 46, 46, bVar3, enumC8891A3);
        SFIXED64_LIST_PACKED = enumC8954t47;
        EnumC8954t enumC8954t48 = new EnumC8954t("SINT32_LIST_PACKED", 47, 47, bVar3, enumC8891A4);
        SINT32_LIST_PACKED = enumC8954t48;
        EnumC8954t enumC8954t49 = new EnumC8954t("SINT64_LIST_PACKED", 48, 48, bVar3, enumC8891A3);
        SINT64_LIST_PACKED = enumC8954t49;
        EnumC8954t enumC8954t50 = new EnumC8954t("GROUP_LIST", 49, 49, bVar2, enumC8891A7);
        GROUP_LIST = enumC8954t50;
        EnumC8954t enumC8954t51 = new EnumC8954t("MAP", 50, 50, b.MAP, EnumC8891A.VOID);
        MAP = enumC8954t51;
        $VALUES = new EnumC8954t[]{enumC8954t, enumC8954t2, enumC8954t3, enumC8954t4, enumC8954t5, enumC8954t6, enumC8954t7, enumC8954t8, enumC8954t9, enumC8954t10, enumC8954t11, enumC8954t12, enumC8954t13, enumC8954t14, enumC8954t15, enumC8954t16, enumC8954t17, enumC8954t18, enumC8954t19, enumC8954t20, enumC8954t21, enumC8954t22, enumC8954t23, enumC8954t24, enumC8954t25, enumC8954t26, enumC8954t27, enumC8954t28, enumC8954t29, enumC8954t30, enumC8954t31, enumC8954t32, enumC8954t33, enumC8954t34, enumC8954t35, enumC8954t36, enumC8954t37, enumC8954t38, enumC8954t39, enumC8954t40, enumC8954t41, enumC8954t42, enumC8954t43, enumC8954t44, enumC8954t45, enumC8954t46, enumC8954t47, enumC8954t48, enumC8954t49, enumC8954t50, enumC8954t51};
        EMPTY_TYPES = new Type[0];
        EnumC8954t[] enumC8954tArrValues = values();
        VALUES = new EnumC8954t[enumC8954tArrValues.length];
        for (EnumC8954t enumC8954t52 : enumC8954tArrValues) {
            VALUES[enumC8954t52.f31214id] = enumC8954t52;
        }
    }

    public EnumC8954t(String str, int i10, int i11, b bVar, EnumC8891A enumC8891A) {
        int i12;
        super(str, i10);
        this.f31214id = i11;
        this.collection = bVar;
        this.javaType = enumC8891A;
        int i13 = a.f31215a[bVar.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = enumC8891A.m11721a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (bVar != b.SCALAR || (i12 = a.f31216b[enumC8891A.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static EnumC8954t valueOf(String str) {
        return (EnumC8954t) Enum.valueOf(EnumC8954t.class, str);
    }

    public static EnumC8954t[] values() {
        return (EnumC8954t[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m12066a() {
        return this.f31214id;
    }
}
