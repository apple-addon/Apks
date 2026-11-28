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
/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC17770t {
    private static final /* synthetic */ EnumC17770t[] $VALUES;
    public static final EnumC17770t BOOL;
    public static final EnumC17770t BOOL_LIST;
    public static final EnumC17770t BOOL_LIST_PACKED;
    public static final EnumC17770t BYTES;
    public static final EnumC17770t BYTES_LIST;
    public static final EnumC17770t DOUBLE;
    public static final EnumC17770t DOUBLE_LIST;
    public static final EnumC17770t DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC17770t ENUM;
    public static final EnumC17770t ENUM_LIST;
    public static final EnumC17770t ENUM_LIST_PACKED;
    public static final EnumC17770t FIXED32;
    public static final EnumC17770t FIXED32_LIST;
    public static final EnumC17770t FIXED32_LIST_PACKED;
    public static final EnumC17770t FIXED64;
    public static final EnumC17770t FIXED64_LIST;
    public static final EnumC17770t FIXED64_LIST_PACKED;
    public static final EnumC17770t FLOAT;
    public static final EnumC17770t FLOAT_LIST;
    public static final EnumC17770t FLOAT_LIST_PACKED;
    public static final EnumC17770t GROUP;
    public static final EnumC17770t GROUP_LIST;
    public static final EnumC17770t INT32;
    public static final EnumC17770t INT32_LIST;
    public static final EnumC17770t INT32_LIST_PACKED;
    public static final EnumC17770t INT64;
    public static final EnumC17770t INT64_LIST;
    public static final EnumC17770t INT64_LIST_PACKED;
    public static final EnumC17770t MAP;
    public static final EnumC17770t MESSAGE;
    public static final EnumC17770t MESSAGE_LIST;
    public static final EnumC17770t SFIXED32;
    public static final EnumC17770t SFIXED32_LIST;
    public static final EnumC17770t SFIXED32_LIST_PACKED;
    public static final EnumC17770t SFIXED64;
    public static final EnumC17770t SFIXED64_LIST;
    public static final EnumC17770t SFIXED64_LIST_PACKED;
    public static final EnumC17770t SINT32;
    public static final EnumC17770t SINT32_LIST;
    public static final EnumC17770t SINT32_LIST_PACKED;
    public static final EnumC17770t SINT64;
    public static final EnumC17770t SINT64_LIST;
    public static final EnumC17770t SINT64_LIST_PACKED;
    public static final EnumC17770t STRING;
    public static final EnumC17770t STRING_LIST;
    public static final EnumC17770t UINT32;
    public static final EnumC17770t UINT32_LIST;
    public static final EnumC17770t UINT32_LIST_PACKED;
    public static final EnumC17770t UINT64;
    public static final EnumC17770t UINT64_LIST;
    public static final EnumC17770t UINT64_LIST_PACKED;
    private static final EnumC17770t[] VALUES;
    private final b collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id */
    private final int f57001id;
    private final EnumC17707A javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57002a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f57003b;

        static {
            int[] iArr = new int[EnumC17707A.values().length];
            f57003b = iArr;
            try {
                iArr[EnumC17707A.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57003b[EnumC17707A.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57003b[EnumC17707A.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f57002a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57002a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57002a[b.SCALAR.ordinal()] = 3;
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
        EnumC17707A enumC17707A = EnumC17707A.DOUBLE;
        EnumC17770t enumC17770t = new EnumC17770t("DOUBLE", 0, 0, bVar, enumC17707A);
        DOUBLE = enumC17770t;
        EnumC17707A enumC17707A2 = EnumC17707A.FLOAT;
        EnumC17770t enumC17770t2 = new EnumC17770t("FLOAT", 1, 1, bVar, enumC17707A2);
        FLOAT = enumC17770t2;
        EnumC17707A enumC17707A3 = EnumC17707A.LONG;
        EnumC17770t enumC17770t3 = new EnumC17770t("INT64", 2, 2, bVar, enumC17707A3);
        INT64 = enumC17770t3;
        EnumC17770t enumC17770t4 = new EnumC17770t("UINT64", 3, 3, bVar, enumC17707A3);
        UINT64 = enumC17770t4;
        EnumC17707A enumC17707A4 = EnumC17707A.INT;
        EnumC17770t enumC17770t5 = new EnumC17770t("INT32", 4, 4, bVar, enumC17707A4);
        INT32 = enumC17770t5;
        EnumC17770t enumC17770t6 = new EnumC17770t("FIXED64", 5, 5, bVar, enumC17707A3);
        FIXED64 = enumC17770t6;
        EnumC17770t enumC17770t7 = new EnumC17770t("FIXED32", 6, 6, bVar, enumC17707A4);
        FIXED32 = enumC17770t7;
        EnumC17707A enumC17707A5 = EnumC17707A.BOOLEAN;
        EnumC17770t enumC17770t8 = new EnumC17770t("BOOL", 7, 7, bVar, enumC17707A5);
        BOOL = enumC17770t8;
        EnumC17707A enumC17707A6 = EnumC17707A.STRING;
        EnumC17770t enumC17770t9 = new EnumC17770t("STRING", 8, 8, bVar, enumC17707A6);
        STRING = enumC17770t9;
        EnumC17707A enumC17707A7 = EnumC17707A.MESSAGE;
        EnumC17770t enumC17770t10 = new EnumC17770t("MESSAGE", 9, 9, bVar, enumC17707A7);
        MESSAGE = enumC17770t10;
        EnumC17707A enumC17707A8 = EnumC17707A.BYTE_STRING;
        EnumC17770t enumC17770t11 = new EnumC17770t("BYTES", 10, 10, bVar, enumC17707A8);
        BYTES = enumC17770t11;
        EnumC17770t enumC17770t12 = new EnumC17770t("UINT32", 11, 11, bVar, enumC17707A4);
        UINT32 = enumC17770t12;
        EnumC17707A enumC17707A9 = EnumC17707A.ENUM;
        EnumC17770t enumC17770t13 = new EnumC17770t("ENUM", 12, 12, bVar, enumC17707A9);
        ENUM = enumC17770t13;
        EnumC17770t enumC17770t14 = new EnumC17770t("SFIXED32", 13, 13, bVar, enumC17707A4);
        SFIXED32 = enumC17770t14;
        EnumC17770t enumC17770t15 = new EnumC17770t("SFIXED64", 14, 14, bVar, enumC17707A3);
        SFIXED64 = enumC17770t15;
        EnumC17770t enumC17770t16 = new EnumC17770t("SINT32", 15, 15, bVar, enumC17707A4);
        SINT32 = enumC17770t16;
        EnumC17770t enumC17770t17 = new EnumC17770t("SINT64", 16, 16, bVar, enumC17707A3);
        SINT64 = enumC17770t17;
        EnumC17770t enumC17770t18 = new EnumC17770t("GROUP", 17, 17, bVar, enumC17707A7);
        GROUP = enumC17770t18;
        b bVar2 = b.VECTOR;
        EnumC17770t enumC17770t19 = new EnumC17770t("DOUBLE_LIST", 18, 18, bVar2, enumC17707A);
        DOUBLE_LIST = enumC17770t19;
        EnumC17770t enumC17770t20 = new EnumC17770t("FLOAT_LIST", 19, 19, bVar2, enumC17707A2);
        FLOAT_LIST = enumC17770t20;
        EnumC17770t enumC17770t21 = new EnumC17770t("INT64_LIST", 20, 20, bVar2, enumC17707A3);
        INT64_LIST = enumC17770t21;
        EnumC17770t enumC17770t22 = new EnumC17770t("UINT64_LIST", 21, 21, bVar2, enumC17707A3);
        UINT64_LIST = enumC17770t22;
        EnumC17770t enumC17770t23 = new EnumC17770t("INT32_LIST", 22, 22, bVar2, enumC17707A4);
        INT32_LIST = enumC17770t23;
        EnumC17770t enumC17770t24 = new EnumC17770t("FIXED64_LIST", 23, 23, bVar2, enumC17707A3);
        FIXED64_LIST = enumC17770t24;
        EnumC17770t enumC17770t25 = new EnumC17770t("FIXED32_LIST", 24, 24, bVar2, enumC17707A4);
        FIXED32_LIST = enumC17770t25;
        EnumC17770t enumC17770t26 = new EnumC17770t("BOOL_LIST", 25, 25, bVar2, enumC17707A5);
        BOOL_LIST = enumC17770t26;
        EnumC17770t enumC17770t27 = new EnumC17770t("STRING_LIST", 26, 26, bVar2, enumC17707A6);
        STRING_LIST = enumC17770t27;
        EnumC17770t enumC17770t28 = new EnumC17770t("MESSAGE_LIST", 27, 27, bVar2, enumC17707A7);
        MESSAGE_LIST = enumC17770t28;
        EnumC17770t enumC17770t29 = new EnumC17770t("BYTES_LIST", 28, 28, bVar2, enumC17707A8);
        BYTES_LIST = enumC17770t29;
        EnumC17770t enumC17770t30 = new EnumC17770t("UINT32_LIST", 29, 29, bVar2, enumC17707A4);
        UINT32_LIST = enumC17770t30;
        EnumC17770t enumC17770t31 = new EnumC17770t("ENUM_LIST", 30, 30, bVar2, enumC17707A9);
        ENUM_LIST = enumC17770t31;
        EnumC17770t enumC17770t32 = new EnumC17770t("SFIXED32_LIST", 31, 31, bVar2, enumC17707A4);
        SFIXED32_LIST = enumC17770t32;
        EnumC17770t enumC17770t33 = new EnumC17770t("SFIXED64_LIST", 32, 32, bVar2, enumC17707A3);
        SFIXED64_LIST = enumC17770t33;
        EnumC17770t enumC17770t34 = new EnumC17770t("SINT32_LIST", 33, 33, bVar2, enumC17707A4);
        SINT32_LIST = enumC17770t34;
        EnumC17770t enumC17770t35 = new EnumC17770t("SINT64_LIST", 34, 34, bVar2, enumC17707A3);
        SINT64_LIST = enumC17770t35;
        b bVar3 = b.PACKED_VECTOR;
        EnumC17770t enumC17770t36 = new EnumC17770t("DOUBLE_LIST_PACKED", 35, 35, bVar3, enumC17707A);
        DOUBLE_LIST_PACKED = enumC17770t36;
        EnumC17770t enumC17770t37 = new EnumC17770t("FLOAT_LIST_PACKED", 36, 36, bVar3, enumC17707A2);
        FLOAT_LIST_PACKED = enumC17770t37;
        EnumC17770t enumC17770t38 = new EnumC17770t("INT64_LIST_PACKED", 37, 37, bVar3, enumC17707A3);
        INT64_LIST_PACKED = enumC17770t38;
        EnumC17770t enumC17770t39 = new EnumC17770t("UINT64_LIST_PACKED", 38, 38, bVar3, enumC17707A3);
        UINT64_LIST_PACKED = enumC17770t39;
        EnumC17770t enumC17770t40 = new EnumC17770t("INT32_LIST_PACKED", 39, 39, bVar3, enumC17707A4);
        INT32_LIST_PACKED = enumC17770t40;
        EnumC17770t enumC17770t41 = new EnumC17770t("FIXED64_LIST_PACKED", 40, 40, bVar3, enumC17707A3);
        FIXED64_LIST_PACKED = enumC17770t41;
        EnumC17770t enumC17770t42 = new EnumC17770t("FIXED32_LIST_PACKED", 41, 41, bVar3, enumC17707A4);
        FIXED32_LIST_PACKED = enumC17770t42;
        EnumC17770t enumC17770t43 = new EnumC17770t("BOOL_LIST_PACKED", 42, 42, bVar3, enumC17707A5);
        BOOL_LIST_PACKED = enumC17770t43;
        EnumC17770t enumC17770t44 = new EnumC17770t("UINT32_LIST_PACKED", 43, 43, bVar3, enumC17707A4);
        UINT32_LIST_PACKED = enumC17770t44;
        EnumC17770t enumC17770t45 = new EnumC17770t("ENUM_LIST_PACKED", 44, 44, bVar3, enumC17707A9);
        ENUM_LIST_PACKED = enumC17770t45;
        EnumC17770t enumC17770t46 = new EnumC17770t("SFIXED32_LIST_PACKED", 45, 45, bVar3, enumC17707A4);
        SFIXED32_LIST_PACKED = enumC17770t46;
        EnumC17770t enumC17770t47 = new EnumC17770t("SFIXED64_LIST_PACKED", 46, 46, bVar3, enumC17707A3);
        SFIXED64_LIST_PACKED = enumC17770t47;
        EnumC17770t enumC17770t48 = new EnumC17770t("SINT32_LIST_PACKED", 47, 47, bVar3, enumC17707A4);
        SINT32_LIST_PACKED = enumC17770t48;
        EnumC17770t enumC17770t49 = new EnumC17770t("SINT64_LIST_PACKED", 48, 48, bVar3, enumC17707A3);
        SINT64_LIST_PACKED = enumC17770t49;
        EnumC17770t enumC17770t50 = new EnumC17770t("GROUP_LIST", 49, 49, bVar2, enumC17707A7);
        GROUP_LIST = enumC17770t50;
        EnumC17770t enumC17770t51 = new EnumC17770t("MAP", 50, 50, b.MAP, EnumC17707A.VOID);
        MAP = enumC17770t51;
        $VALUES = new EnumC17770t[]{enumC17770t, enumC17770t2, enumC17770t3, enumC17770t4, enumC17770t5, enumC17770t6, enumC17770t7, enumC17770t8, enumC17770t9, enumC17770t10, enumC17770t11, enumC17770t12, enumC17770t13, enumC17770t14, enumC17770t15, enumC17770t16, enumC17770t17, enumC17770t18, enumC17770t19, enumC17770t20, enumC17770t21, enumC17770t22, enumC17770t23, enumC17770t24, enumC17770t25, enumC17770t26, enumC17770t27, enumC17770t28, enumC17770t29, enumC17770t30, enumC17770t31, enumC17770t32, enumC17770t33, enumC17770t34, enumC17770t35, enumC17770t36, enumC17770t37, enumC17770t38, enumC17770t39, enumC17770t40, enumC17770t41, enumC17770t42, enumC17770t43, enumC17770t44, enumC17770t45, enumC17770t46, enumC17770t47, enumC17770t48, enumC17770t49, enumC17770t50, enumC17770t51};
        EMPTY_TYPES = new Type[0];
        EnumC17770t[] enumC17770tArrValues = values();
        VALUES = new EnumC17770t[enumC17770tArrValues.length];
        for (EnumC17770t enumC17770t52 : enumC17770tArrValues) {
            VALUES[enumC17770t52.f57001id] = enumC17770t52;
        }
    }

    public EnumC17770t(String str, int i10, int i11, b bVar, EnumC17707A enumC17707A) {
        int i12;
        super(str, i10);
        this.f57001id = i11;
        this.collection = bVar;
        this.javaType = enumC17707A;
        int i13 = a.f57002a[bVar.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = enumC17707A.m22598a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (bVar != b.SCALAR || (i12 = a.f57003b[enumC17707A.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static EnumC17770t valueOf(String str) {
        return (EnumC17770t) Enum.valueOf(EnumC17770t.class, str);
    }

    public static EnumC17770t[] values() {
        return (EnumC17770t[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m22994a() {
        return this.f57001id;
    }
}
