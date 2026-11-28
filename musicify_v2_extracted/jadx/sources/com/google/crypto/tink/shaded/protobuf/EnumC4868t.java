package com.google.crypto.tink.shaded.protobuf;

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
/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4868t {
    private static final /* synthetic */ EnumC4868t[] $VALUES;
    public static final EnumC4868t BOOL;
    public static final EnumC4868t BOOL_LIST;
    public static final EnumC4868t BOOL_LIST_PACKED;
    public static final EnumC4868t BYTES;
    public static final EnumC4868t BYTES_LIST;
    public static final EnumC4868t DOUBLE;
    public static final EnumC4868t DOUBLE_LIST;
    public static final EnumC4868t DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC4868t ENUM;
    public static final EnumC4868t ENUM_LIST;
    public static final EnumC4868t ENUM_LIST_PACKED;
    public static final EnumC4868t FIXED32;
    public static final EnumC4868t FIXED32_LIST;
    public static final EnumC4868t FIXED32_LIST_PACKED;
    public static final EnumC4868t FIXED64;
    public static final EnumC4868t FIXED64_LIST;
    public static final EnumC4868t FIXED64_LIST_PACKED;
    public static final EnumC4868t FLOAT;
    public static final EnumC4868t FLOAT_LIST;
    public static final EnumC4868t FLOAT_LIST_PACKED;
    public static final EnumC4868t GROUP;
    public static final EnumC4868t GROUP_LIST;
    public static final EnumC4868t INT32;
    public static final EnumC4868t INT32_LIST;
    public static final EnumC4868t INT32_LIST_PACKED;
    public static final EnumC4868t INT64;
    public static final EnumC4868t INT64_LIST;
    public static final EnumC4868t INT64_LIST_PACKED;
    public static final EnumC4868t MAP;
    public static final EnumC4868t MESSAGE;
    public static final EnumC4868t MESSAGE_LIST;
    public static final EnumC4868t SFIXED32;
    public static final EnumC4868t SFIXED32_LIST;
    public static final EnumC4868t SFIXED32_LIST_PACKED;
    public static final EnumC4868t SFIXED64;
    public static final EnumC4868t SFIXED64_LIST;
    public static final EnumC4868t SFIXED64_LIST_PACKED;
    public static final EnumC4868t SINT32;
    public static final EnumC4868t SINT32_LIST;
    public static final EnumC4868t SINT32_LIST_PACKED;
    public static final EnumC4868t SINT64;
    public static final EnumC4868t SINT64_LIST;
    public static final EnumC4868t SINT64_LIST_PACKED;
    public static final EnumC4868t STRING;
    public static final EnumC4868t STRING_LIST;
    public static final EnumC4868t UINT32;
    public static final EnumC4868t UINT32_LIST;
    public static final EnumC4868t UINT32_LIST_PACKED;
    public static final EnumC4868t UINT64;
    public static final EnumC4868t UINT64_LIST;
    public static final EnumC4868t UINT64_LIST_PACKED;
    private static final EnumC4868t[] VALUES;
    private final b collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f55527id;
    private final A javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f55529b;

        static {
            int[] iArr = new int[A.values().length];
            f55529b = iArr;
            try {
                iArr[A.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55529b[A.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55529b[A.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f55528a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55528a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55528a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t$b */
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
        EnumC4868t enumC4868t = new EnumC4868t("DOUBLE", 0, 0, bVar, a10);
        DOUBLE = enumC4868t;
        A a11 = A.FLOAT;
        EnumC4868t enumC4868t2 = new EnumC4868t("FLOAT", 1, 1, bVar, a11);
        FLOAT = enumC4868t2;
        A a12 = A.LONG;
        EnumC4868t enumC4868t3 = new EnumC4868t("INT64", 2, 2, bVar, a12);
        INT64 = enumC4868t3;
        EnumC4868t enumC4868t4 = new EnumC4868t("UINT64", 3, 3, bVar, a12);
        UINT64 = enumC4868t4;
        A a13 = A.INT;
        EnumC4868t enumC4868t5 = new EnumC4868t("INT32", 4, 4, bVar, a13);
        INT32 = enumC4868t5;
        EnumC4868t enumC4868t6 = new EnumC4868t("FIXED64", 5, 5, bVar, a12);
        FIXED64 = enumC4868t6;
        EnumC4868t enumC4868t7 = new EnumC4868t("FIXED32", 6, 6, bVar, a13);
        FIXED32 = enumC4868t7;
        A a14 = A.BOOLEAN;
        EnumC4868t enumC4868t8 = new EnumC4868t("BOOL", 7, 7, bVar, a14);
        BOOL = enumC4868t8;
        A a15 = A.STRING;
        EnumC4868t enumC4868t9 = new EnumC4868t("STRING", 8, 8, bVar, a15);
        STRING = enumC4868t9;
        A a16 = A.MESSAGE;
        EnumC4868t enumC4868t10 = new EnumC4868t("MESSAGE", 9, 9, bVar, a16);
        MESSAGE = enumC4868t10;
        A a17 = A.BYTE_STRING;
        EnumC4868t enumC4868t11 = new EnumC4868t("BYTES", 10, 10, bVar, a17);
        BYTES = enumC4868t11;
        EnumC4868t enumC4868t12 = new EnumC4868t("UINT32", 11, 11, bVar, a13);
        UINT32 = enumC4868t12;
        A a18 = A.ENUM;
        EnumC4868t enumC4868t13 = new EnumC4868t("ENUM", 12, 12, bVar, a18);
        ENUM = enumC4868t13;
        EnumC4868t enumC4868t14 = new EnumC4868t("SFIXED32", 13, 13, bVar, a13);
        SFIXED32 = enumC4868t14;
        EnumC4868t enumC4868t15 = new EnumC4868t("SFIXED64", 14, 14, bVar, a12);
        SFIXED64 = enumC4868t15;
        EnumC4868t enumC4868t16 = new EnumC4868t("SINT32", 15, 15, bVar, a13);
        SINT32 = enumC4868t16;
        EnumC4868t enumC4868t17 = new EnumC4868t("SINT64", 16, 16, bVar, a12);
        SINT64 = enumC4868t17;
        EnumC4868t enumC4868t18 = new EnumC4868t("GROUP", 17, 17, bVar, a16);
        GROUP = enumC4868t18;
        b bVar2 = b.VECTOR;
        EnumC4868t enumC4868t19 = new EnumC4868t("DOUBLE_LIST", 18, 18, bVar2, a10);
        DOUBLE_LIST = enumC4868t19;
        EnumC4868t enumC4868t20 = new EnumC4868t("FLOAT_LIST", 19, 19, bVar2, a11);
        FLOAT_LIST = enumC4868t20;
        EnumC4868t enumC4868t21 = new EnumC4868t("INT64_LIST", 20, 20, bVar2, a12);
        INT64_LIST = enumC4868t21;
        EnumC4868t enumC4868t22 = new EnumC4868t("UINT64_LIST", 21, 21, bVar2, a12);
        UINT64_LIST = enumC4868t22;
        EnumC4868t enumC4868t23 = new EnumC4868t("INT32_LIST", 22, 22, bVar2, a13);
        INT32_LIST = enumC4868t23;
        EnumC4868t enumC4868t24 = new EnumC4868t("FIXED64_LIST", 23, 23, bVar2, a12);
        FIXED64_LIST = enumC4868t24;
        EnumC4868t enumC4868t25 = new EnumC4868t("FIXED32_LIST", 24, 24, bVar2, a13);
        FIXED32_LIST = enumC4868t25;
        EnumC4868t enumC4868t26 = new EnumC4868t("BOOL_LIST", 25, 25, bVar2, a14);
        BOOL_LIST = enumC4868t26;
        EnumC4868t enumC4868t27 = new EnumC4868t("STRING_LIST", 26, 26, bVar2, a15);
        STRING_LIST = enumC4868t27;
        EnumC4868t enumC4868t28 = new EnumC4868t("MESSAGE_LIST", 27, 27, bVar2, a16);
        MESSAGE_LIST = enumC4868t28;
        EnumC4868t enumC4868t29 = new EnumC4868t("BYTES_LIST", 28, 28, bVar2, a17);
        BYTES_LIST = enumC4868t29;
        EnumC4868t enumC4868t30 = new EnumC4868t("UINT32_LIST", 29, 29, bVar2, a13);
        UINT32_LIST = enumC4868t30;
        EnumC4868t enumC4868t31 = new EnumC4868t("ENUM_LIST", 30, 30, bVar2, a18);
        ENUM_LIST = enumC4868t31;
        EnumC4868t enumC4868t32 = new EnumC4868t("SFIXED32_LIST", 31, 31, bVar2, a13);
        SFIXED32_LIST = enumC4868t32;
        EnumC4868t enumC4868t33 = new EnumC4868t("SFIXED64_LIST", 32, 32, bVar2, a12);
        SFIXED64_LIST = enumC4868t33;
        EnumC4868t enumC4868t34 = new EnumC4868t("SINT32_LIST", 33, 33, bVar2, a13);
        SINT32_LIST = enumC4868t34;
        EnumC4868t enumC4868t35 = new EnumC4868t("SINT64_LIST", 34, 34, bVar2, a12);
        SINT64_LIST = enumC4868t35;
        b bVar3 = b.PACKED_VECTOR;
        EnumC4868t enumC4868t36 = new EnumC4868t("DOUBLE_LIST_PACKED", 35, 35, bVar3, a10);
        DOUBLE_LIST_PACKED = enumC4868t36;
        EnumC4868t enumC4868t37 = new EnumC4868t("FLOAT_LIST_PACKED", 36, 36, bVar3, a11);
        FLOAT_LIST_PACKED = enumC4868t37;
        EnumC4868t enumC4868t38 = new EnumC4868t("INT64_LIST_PACKED", 37, 37, bVar3, a12);
        INT64_LIST_PACKED = enumC4868t38;
        EnumC4868t enumC4868t39 = new EnumC4868t("UINT64_LIST_PACKED", 38, 38, bVar3, a12);
        UINT64_LIST_PACKED = enumC4868t39;
        EnumC4868t enumC4868t40 = new EnumC4868t("INT32_LIST_PACKED", 39, 39, bVar3, a13);
        INT32_LIST_PACKED = enumC4868t40;
        EnumC4868t enumC4868t41 = new EnumC4868t("FIXED64_LIST_PACKED", 40, 40, bVar3, a12);
        FIXED64_LIST_PACKED = enumC4868t41;
        EnumC4868t enumC4868t42 = new EnumC4868t("FIXED32_LIST_PACKED", 41, 41, bVar3, a13);
        FIXED32_LIST_PACKED = enumC4868t42;
        EnumC4868t enumC4868t43 = new EnumC4868t("BOOL_LIST_PACKED", 42, 42, bVar3, a14);
        BOOL_LIST_PACKED = enumC4868t43;
        EnumC4868t enumC4868t44 = new EnumC4868t("UINT32_LIST_PACKED", 43, 43, bVar3, a13);
        UINT32_LIST_PACKED = enumC4868t44;
        EnumC4868t enumC4868t45 = new EnumC4868t("ENUM_LIST_PACKED", 44, 44, bVar3, a18);
        ENUM_LIST_PACKED = enumC4868t45;
        EnumC4868t enumC4868t46 = new EnumC4868t("SFIXED32_LIST_PACKED", 45, 45, bVar3, a13);
        SFIXED32_LIST_PACKED = enumC4868t46;
        EnumC4868t enumC4868t47 = new EnumC4868t("SFIXED64_LIST_PACKED", 46, 46, bVar3, a12);
        SFIXED64_LIST_PACKED = enumC4868t47;
        EnumC4868t enumC4868t48 = new EnumC4868t("SINT32_LIST_PACKED", 47, 47, bVar3, a13);
        SINT32_LIST_PACKED = enumC4868t48;
        EnumC4868t enumC4868t49 = new EnumC4868t("SINT64_LIST_PACKED", 48, 48, bVar3, a12);
        SINT64_LIST_PACKED = enumC4868t49;
        EnumC4868t enumC4868t50 = new EnumC4868t("GROUP_LIST", 49, 49, bVar2, a16);
        GROUP_LIST = enumC4868t50;
        EnumC4868t enumC4868t51 = new EnumC4868t("MAP", 50, 50, b.MAP, A.VOID);
        MAP = enumC4868t51;
        $VALUES = new EnumC4868t[]{enumC4868t, enumC4868t2, enumC4868t3, enumC4868t4, enumC4868t5, enumC4868t6, enumC4868t7, enumC4868t8, enumC4868t9, enumC4868t10, enumC4868t11, enumC4868t12, enumC4868t13, enumC4868t14, enumC4868t15, enumC4868t16, enumC4868t17, enumC4868t18, enumC4868t19, enumC4868t20, enumC4868t21, enumC4868t22, enumC4868t23, enumC4868t24, enumC4868t25, enumC4868t26, enumC4868t27, enumC4868t28, enumC4868t29, enumC4868t30, enumC4868t31, enumC4868t32, enumC4868t33, enumC4868t34, enumC4868t35, enumC4868t36, enumC4868t37, enumC4868t38, enumC4868t39, enumC4868t40, enumC4868t41, enumC4868t42, enumC4868t43, enumC4868t44, enumC4868t45, enumC4868t46, enumC4868t47, enumC4868t48, enumC4868t49, enumC4868t50, enumC4868t51};
        EMPTY_TYPES = new Type[0];
        EnumC4868t[] enumC4868tArrValues = values();
        VALUES = new EnumC4868t[enumC4868tArrValues.length];
        for (EnumC4868t enumC4868t52 : enumC4868tArrValues) {
            VALUES[enumC4868t52.f55527id] = enumC4868t52;
        }
    }

    public EnumC4868t(String str, int i10, int i11, b bVar, A a10) {
        int i12;
        super(str, i10);
        this.f55527id = i11;
        this.collection = bVar;
        this.javaType = a10;
        int i13 = a.f55528a[bVar.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = a10.a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (bVar != b.SCALAR || (i12 = a.f55529b[a10.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static EnumC4868t valueOf(String str) {
        return (EnumC4868t) Enum.valueOf(EnumC4868t.class, str);
    }

    public static EnumC4868t[] values() {
        return (EnumC4868t[]) $VALUES.clone();
    }

    public final int a() {
        return this.f55527id;
    }
}
