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
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2846t {
    private static final /* synthetic */ EnumC2846t[] $VALUES;
    public static final EnumC2846t BOOL;
    public static final EnumC2846t BOOL_LIST;
    public static final EnumC2846t BOOL_LIST_PACKED;
    public static final EnumC2846t BYTES;
    public static final EnumC2846t BYTES_LIST;
    public static final EnumC2846t DOUBLE;
    public static final EnumC2846t DOUBLE_LIST;
    public static final EnumC2846t DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC2846t ENUM;
    public static final EnumC2846t ENUM_LIST;
    public static final EnumC2846t ENUM_LIST_PACKED;
    public static final EnumC2846t FIXED32;
    public static final EnumC2846t FIXED32_LIST;
    public static final EnumC2846t FIXED32_LIST_PACKED;
    public static final EnumC2846t FIXED64;
    public static final EnumC2846t FIXED64_LIST;
    public static final EnumC2846t FIXED64_LIST_PACKED;
    public static final EnumC2846t FLOAT;
    public static final EnumC2846t FLOAT_LIST;
    public static final EnumC2846t FLOAT_LIST_PACKED;
    public static final EnumC2846t GROUP;
    public static final EnumC2846t GROUP_LIST;
    public static final EnumC2846t INT32;
    public static final EnumC2846t INT32_LIST;
    public static final EnumC2846t INT32_LIST_PACKED;
    public static final EnumC2846t INT64;
    public static final EnumC2846t INT64_LIST;
    public static final EnumC2846t INT64_LIST_PACKED;
    public static final EnumC2846t MAP;
    public static final EnumC2846t MESSAGE;
    public static final EnumC2846t MESSAGE_LIST;
    public static final EnumC2846t SFIXED32;
    public static final EnumC2846t SFIXED32_LIST;
    public static final EnumC2846t SFIXED32_LIST_PACKED;
    public static final EnumC2846t SFIXED64;
    public static final EnumC2846t SFIXED64_LIST;
    public static final EnumC2846t SFIXED64_LIST_PACKED;
    public static final EnumC2846t SINT32;
    public static final EnumC2846t SINT32_LIST;
    public static final EnumC2846t SINT32_LIST_PACKED;
    public static final EnumC2846t SINT64;
    public static final EnumC2846t SINT64_LIST;
    public static final EnumC2846t SINT64_LIST_PACKED;
    public static final EnumC2846t STRING;
    public static final EnumC2846t STRING_LIST;
    public static final EnumC2846t UINT32;
    public static final EnumC2846t UINT32_LIST;
    public static final EnumC2846t UINT32_LIST_PACKED;
    public static final EnumC2846t UINT64;
    public static final EnumC2846t UINT64_LIST;
    public static final EnumC2846t UINT64_LIST_PACKED;
    private static final EnumC2846t[] VALUES;
    private final b collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f30758id;
    private final A javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f30760b;

        static {
            int[] iArr = new int[A.values().length];
            f30760b = iArr;
            try {
                iArr[A.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30760b[A.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30760b[A.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f30759a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30759a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30759a[b.SCALAR.ordinal()] = 3;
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
        A a10 = A.DOUBLE;
        EnumC2846t enumC2846t = new EnumC2846t("DOUBLE", 0, 0, bVar, a10);
        DOUBLE = enumC2846t;
        A a11 = A.FLOAT;
        EnumC2846t enumC2846t2 = new EnumC2846t("FLOAT", 1, 1, bVar, a11);
        FLOAT = enumC2846t2;
        A a12 = A.LONG;
        EnumC2846t enumC2846t3 = new EnumC2846t("INT64", 2, 2, bVar, a12);
        INT64 = enumC2846t3;
        EnumC2846t enumC2846t4 = new EnumC2846t("UINT64", 3, 3, bVar, a12);
        UINT64 = enumC2846t4;
        A a13 = A.INT;
        EnumC2846t enumC2846t5 = new EnumC2846t("INT32", 4, 4, bVar, a13);
        INT32 = enumC2846t5;
        EnumC2846t enumC2846t6 = new EnumC2846t("FIXED64", 5, 5, bVar, a12);
        FIXED64 = enumC2846t6;
        EnumC2846t enumC2846t7 = new EnumC2846t("FIXED32", 6, 6, bVar, a13);
        FIXED32 = enumC2846t7;
        A a14 = A.BOOLEAN;
        EnumC2846t enumC2846t8 = new EnumC2846t("BOOL", 7, 7, bVar, a14);
        BOOL = enumC2846t8;
        A a15 = A.STRING;
        EnumC2846t enumC2846t9 = new EnumC2846t("STRING", 8, 8, bVar, a15);
        STRING = enumC2846t9;
        A a16 = A.MESSAGE;
        EnumC2846t enumC2846t10 = new EnumC2846t("MESSAGE", 9, 9, bVar, a16);
        MESSAGE = enumC2846t10;
        A a17 = A.BYTE_STRING;
        EnumC2846t enumC2846t11 = new EnumC2846t("BYTES", 10, 10, bVar, a17);
        BYTES = enumC2846t11;
        EnumC2846t enumC2846t12 = new EnumC2846t("UINT32", 11, 11, bVar, a13);
        UINT32 = enumC2846t12;
        A a18 = A.ENUM;
        EnumC2846t enumC2846t13 = new EnumC2846t("ENUM", 12, 12, bVar, a18);
        ENUM = enumC2846t13;
        EnumC2846t enumC2846t14 = new EnumC2846t("SFIXED32", 13, 13, bVar, a13);
        SFIXED32 = enumC2846t14;
        EnumC2846t enumC2846t15 = new EnumC2846t("SFIXED64", 14, 14, bVar, a12);
        SFIXED64 = enumC2846t15;
        EnumC2846t enumC2846t16 = new EnumC2846t("SINT32", 15, 15, bVar, a13);
        SINT32 = enumC2846t16;
        EnumC2846t enumC2846t17 = new EnumC2846t("SINT64", 16, 16, bVar, a12);
        SINT64 = enumC2846t17;
        EnumC2846t enumC2846t18 = new EnumC2846t("GROUP", 17, 17, bVar, a16);
        GROUP = enumC2846t18;
        b bVar2 = b.VECTOR;
        EnumC2846t enumC2846t19 = new EnumC2846t("DOUBLE_LIST", 18, 18, bVar2, a10);
        DOUBLE_LIST = enumC2846t19;
        EnumC2846t enumC2846t20 = new EnumC2846t("FLOAT_LIST", 19, 19, bVar2, a11);
        FLOAT_LIST = enumC2846t20;
        EnumC2846t enumC2846t21 = new EnumC2846t("INT64_LIST", 20, 20, bVar2, a12);
        INT64_LIST = enumC2846t21;
        EnumC2846t enumC2846t22 = new EnumC2846t("UINT64_LIST", 21, 21, bVar2, a12);
        UINT64_LIST = enumC2846t22;
        EnumC2846t enumC2846t23 = new EnumC2846t("INT32_LIST", 22, 22, bVar2, a13);
        INT32_LIST = enumC2846t23;
        EnumC2846t enumC2846t24 = new EnumC2846t("FIXED64_LIST", 23, 23, bVar2, a12);
        FIXED64_LIST = enumC2846t24;
        EnumC2846t enumC2846t25 = new EnumC2846t("FIXED32_LIST", 24, 24, bVar2, a13);
        FIXED32_LIST = enumC2846t25;
        EnumC2846t enumC2846t26 = new EnumC2846t("BOOL_LIST", 25, 25, bVar2, a14);
        BOOL_LIST = enumC2846t26;
        EnumC2846t enumC2846t27 = new EnumC2846t("STRING_LIST", 26, 26, bVar2, a15);
        STRING_LIST = enumC2846t27;
        EnumC2846t enumC2846t28 = new EnumC2846t("MESSAGE_LIST", 27, 27, bVar2, a16);
        MESSAGE_LIST = enumC2846t28;
        EnumC2846t enumC2846t29 = new EnumC2846t("BYTES_LIST", 28, 28, bVar2, a17);
        BYTES_LIST = enumC2846t29;
        EnumC2846t enumC2846t30 = new EnumC2846t("UINT32_LIST", 29, 29, bVar2, a13);
        UINT32_LIST = enumC2846t30;
        EnumC2846t enumC2846t31 = new EnumC2846t("ENUM_LIST", 30, 30, bVar2, a18);
        ENUM_LIST = enumC2846t31;
        EnumC2846t enumC2846t32 = new EnumC2846t("SFIXED32_LIST", 31, 31, bVar2, a13);
        SFIXED32_LIST = enumC2846t32;
        EnumC2846t enumC2846t33 = new EnumC2846t("SFIXED64_LIST", 32, 32, bVar2, a12);
        SFIXED64_LIST = enumC2846t33;
        EnumC2846t enumC2846t34 = new EnumC2846t("SINT32_LIST", 33, 33, bVar2, a13);
        SINT32_LIST = enumC2846t34;
        EnumC2846t enumC2846t35 = new EnumC2846t("SINT64_LIST", 34, 34, bVar2, a12);
        SINT64_LIST = enumC2846t35;
        b bVar3 = b.PACKED_VECTOR;
        EnumC2846t enumC2846t36 = new EnumC2846t("DOUBLE_LIST_PACKED", 35, 35, bVar3, a10);
        DOUBLE_LIST_PACKED = enumC2846t36;
        EnumC2846t enumC2846t37 = new EnumC2846t("FLOAT_LIST_PACKED", 36, 36, bVar3, a11);
        FLOAT_LIST_PACKED = enumC2846t37;
        EnumC2846t enumC2846t38 = new EnumC2846t("INT64_LIST_PACKED", 37, 37, bVar3, a12);
        INT64_LIST_PACKED = enumC2846t38;
        EnumC2846t enumC2846t39 = new EnumC2846t("UINT64_LIST_PACKED", 38, 38, bVar3, a12);
        UINT64_LIST_PACKED = enumC2846t39;
        EnumC2846t enumC2846t40 = new EnumC2846t("INT32_LIST_PACKED", 39, 39, bVar3, a13);
        INT32_LIST_PACKED = enumC2846t40;
        EnumC2846t enumC2846t41 = new EnumC2846t("FIXED64_LIST_PACKED", 40, 40, bVar3, a12);
        FIXED64_LIST_PACKED = enumC2846t41;
        EnumC2846t enumC2846t42 = new EnumC2846t("FIXED32_LIST_PACKED", 41, 41, bVar3, a13);
        FIXED32_LIST_PACKED = enumC2846t42;
        EnumC2846t enumC2846t43 = new EnumC2846t("BOOL_LIST_PACKED", 42, 42, bVar3, a14);
        BOOL_LIST_PACKED = enumC2846t43;
        EnumC2846t enumC2846t44 = new EnumC2846t("UINT32_LIST_PACKED", 43, 43, bVar3, a13);
        UINT32_LIST_PACKED = enumC2846t44;
        EnumC2846t enumC2846t45 = new EnumC2846t("ENUM_LIST_PACKED", 44, 44, bVar3, a18);
        ENUM_LIST_PACKED = enumC2846t45;
        EnumC2846t enumC2846t46 = new EnumC2846t("SFIXED32_LIST_PACKED", 45, 45, bVar3, a13);
        SFIXED32_LIST_PACKED = enumC2846t46;
        EnumC2846t enumC2846t47 = new EnumC2846t("SFIXED64_LIST_PACKED", 46, 46, bVar3, a12);
        SFIXED64_LIST_PACKED = enumC2846t47;
        EnumC2846t enumC2846t48 = new EnumC2846t("SINT32_LIST_PACKED", 47, 47, bVar3, a13);
        SINT32_LIST_PACKED = enumC2846t48;
        EnumC2846t enumC2846t49 = new EnumC2846t("SINT64_LIST_PACKED", 48, 48, bVar3, a12);
        SINT64_LIST_PACKED = enumC2846t49;
        EnumC2846t enumC2846t50 = new EnumC2846t("GROUP_LIST", 49, 49, bVar2, a16);
        GROUP_LIST = enumC2846t50;
        EnumC2846t enumC2846t51 = new EnumC2846t("MAP", 50, 50, b.MAP, A.VOID);
        MAP = enumC2846t51;
        $VALUES = new EnumC2846t[]{enumC2846t, enumC2846t2, enumC2846t3, enumC2846t4, enumC2846t5, enumC2846t6, enumC2846t7, enumC2846t8, enumC2846t9, enumC2846t10, enumC2846t11, enumC2846t12, enumC2846t13, enumC2846t14, enumC2846t15, enumC2846t16, enumC2846t17, enumC2846t18, enumC2846t19, enumC2846t20, enumC2846t21, enumC2846t22, enumC2846t23, enumC2846t24, enumC2846t25, enumC2846t26, enumC2846t27, enumC2846t28, enumC2846t29, enumC2846t30, enumC2846t31, enumC2846t32, enumC2846t33, enumC2846t34, enumC2846t35, enumC2846t36, enumC2846t37, enumC2846t38, enumC2846t39, enumC2846t40, enumC2846t41, enumC2846t42, enumC2846t43, enumC2846t44, enumC2846t45, enumC2846t46, enumC2846t47, enumC2846t48, enumC2846t49, enumC2846t50, enumC2846t51};
        EMPTY_TYPES = new Type[0];
        EnumC2846t[] enumC2846tArrValues = values();
        VALUES = new EnumC2846t[enumC2846tArrValues.length];
        for (EnumC2846t enumC2846t52 : enumC2846tArrValues) {
            VALUES[enumC2846t52.f30758id] = enumC2846t52;
        }
    }

    public EnumC2846t(String str, int i10, int i11, b bVar, A a10) {
        int i12;
        super(str, i10);
        this.f30758id = i11;
        this.collection = bVar;
        this.javaType = a10;
        int i13 = a.f30759a[bVar.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = a10.a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (bVar != b.SCALAR || (i12 = a.f30760b[a10.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static EnumC2846t valueOf(String str) {
        return (EnumC2846t) Enum.valueOf(EnumC2846t.class, str);
    }

    public static EnumC2846t[] values() {
        return (EnumC2846t[]) $VALUES.clone();
    }

    public final int a() {
        return this.f30758id;
    }
}
