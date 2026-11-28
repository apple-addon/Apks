package com.google.protobuf;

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
/* JADX INFO: renamed from: com.google.protobuf.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC17937E {
    private static final /* synthetic */ EnumC17937E[] $VALUES;
    public static final EnumC17937E BOOL;
    public static final EnumC17937E BOOL_LIST;
    public static final EnumC17937E BOOL_LIST_PACKED;
    public static final EnumC17937E BYTES;
    public static final EnumC17937E BYTES_LIST;
    public static final EnumC17937E DOUBLE;
    public static final EnumC17937E DOUBLE_LIST;
    public static final EnumC17937E DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC17937E ENUM;
    public static final EnumC17937E ENUM_LIST;
    public static final EnumC17937E ENUM_LIST_PACKED;
    public static final EnumC17937E FIXED32;
    public static final EnumC17937E FIXED32_LIST;
    public static final EnumC17937E FIXED32_LIST_PACKED;
    public static final EnumC17937E FIXED64;
    public static final EnumC17937E FIXED64_LIST;
    public static final EnumC17937E FIXED64_LIST_PACKED;
    public static final EnumC17937E FLOAT;
    public static final EnumC17937E FLOAT_LIST;
    public static final EnumC17937E FLOAT_LIST_PACKED;
    public static final EnumC17937E GROUP;
    public static final EnumC17937E GROUP_LIST;
    public static final EnumC17937E INT32;
    public static final EnumC17937E INT32_LIST;
    public static final EnumC17937E INT32_LIST_PACKED;
    public static final EnumC17937E INT64;
    public static final EnumC17937E INT64_LIST;
    public static final EnumC17937E INT64_LIST_PACKED;
    public static final EnumC17937E MAP;
    public static final EnumC17937E MESSAGE;
    public static final EnumC17937E MESSAGE_LIST;
    public static final EnumC17937E SFIXED32;
    public static final EnumC17937E SFIXED32_LIST;
    public static final EnumC17937E SFIXED32_LIST_PACKED;
    public static final EnumC17937E SFIXED64;
    public static final EnumC17937E SFIXED64_LIST;
    public static final EnumC17937E SFIXED64_LIST_PACKED;
    public static final EnumC17937E SINT32;
    public static final EnumC17937E SINT32_LIST;
    public static final EnumC17937E SINT32_LIST_PACKED;
    public static final EnumC17937E SINT64;
    public static final EnumC17937E SINT64_LIST;
    public static final EnumC17937E SINT64_LIST_PACKED;
    public static final EnumC17937E STRING;
    public static final EnumC17937E STRING_LIST;
    public static final EnumC17937E UINT32;
    public static final EnumC17937E UINT32_LIST;
    public static final EnumC17937E UINT32_LIST_PACKED;
    public static final EnumC17937E UINT64;
    public static final EnumC17937E UINT64_LIST;
    public static final EnumC17937E UINT64_LIST_PACKED;
    private static final EnumC17937E[] VALUES;
    private final b collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id */
    private final int f57123id;
    private final EnumC17953M javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: renamed from: com.google.protobuf.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57124a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f57125b;

        static {
            int[] iArr = new int[EnumC17953M.values().length];
            f57125b = iArr;
            try {
                iArr[EnumC17953M.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57125b[EnumC17953M.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57125b[EnumC17953M.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f57124a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57124a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57124a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.E$b */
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

        /* JADX INFO: renamed from: a */
        public final boolean m23206a() {
            return this.isList;
        }
    }

    static {
        b bVar = b.SCALAR;
        EnumC17953M enumC17953M = EnumC17953M.DOUBLE;
        EnumC17937E enumC17937E = new EnumC17937E("DOUBLE", 0, 0, bVar, enumC17953M);
        DOUBLE = enumC17937E;
        EnumC17953M enumC17953M2 = EnumC17953M.FLOAT;
        EnumC17937E enumC17937E2 = new EnumC17937E("FLOAT", 1, 1, bVar, enumC17953M2);
        FLOAT = enumC17937E2;
        EnumC17953M enumC17953M3 = EnumC17953M.LONG;
        EnumC17937E enumC17937E3 = new EnumC17937E("INT64", 2, 2, bVar, enumC17953M3);
        INT64 = enumC17937E3;
        EnumC17937E enumC17937E4 = new EnumC17937E("UINT64", 3, 3, bVar, enumC17953M3);
        UINT64 = enumC17937E4;
        EnumC17953M enumC17953M4 = EnumC17953M.INT;
        EnumC17937E enumC17937E5 = new EnumC17937E("INT32", 4, 4, bVar, enumC17953M4);
        INT32 = enumC17937E5;
        EnumC17937E enumC17937E6 = new EnumC17937E("FIXED64", 5, 5, bVar, enumC17953M3);
        FIXED64 = enumC17937E6;
        EnumC17937E enumC17937E7 = new EnumC17937E("FIXED32", 6, 6, bVar, enumC17953M4);
        FIXED32 = enumC17937E7;
        EnumC17953M enumC17953M5 = EnumC17953M.BOOLEAN;
        EnumC17937E enumC17937E8 = new EnumC17937E("BOOL", 7, 7, bVar, enumC17953M5);
        BOOL = enumC17937E8;
        EnumC17953M enumC17953M6 = EnumC17953M.STRING;
        EnumC17937E enumC17937E9 = new EnumC17937E("STRING", 8, 8, bVar, enumC17953M6);
        STRING = enumC17937E9;
        EnumC17953M enumC17953M7 = EnumC17953M.MESSAGE;
        EnumC17937E enumC17937E10 = new EnumC17937E("MESSAGE", 9, 9, bVar, enumC17953M7);
        MESSAGE = enumC17937E10;
        EnumC17953M enumC17953M8 = EnumC17953M.BYTE_STRING;
        EnumC17937E enumC17937E11 = new EnumC17937E("BYTES", 10, 10, bVar, enumC17953M8);
        BYTES = enumC17937E11;
        EnumC17937E enumC17937E12 = new EnumC17937E("UINT32", 11, 11, bVar, enumC17953M4);
        UINT32 = enumC17937E12;
        EnumC17953M enumC17953M9 = EnumC17953M.ENUM;
        EnumC17937E enumC17937E13 = new EnumC17937E("ENUM", 12, 12, bVar, enumC17953M9);
        ENUM = enumC17937E13;
        EnumC17937E enumC17937E14 = new EnumC17937E("SFIXED32", 13, 13, bVar, enumC17953M4);
        SFIXED32 = enumC17937E14;
        EnumC17937E enumC17937E15 = new EnumC17937E("SFIXED64", 14, 14, bVar, enumC17953M3);
        SFIXED64 = enumC17937E15;
        EnumC17937E enumC17937E16 = new EnumC17937E("SINT32", 15, 15, bVar, enumC17953M4);
        SINT32 = enumC17937E16;
        EnumC17937E enumC17937E17 = new EnumC17937E("SINT64", 16, 16, bVar, enumC17953M3);
        SINT64 = enumC17937E17;
        EnumC17937E enumC17937E18 = new EnumC17937E("GROUP", 17, 17, bVar, enumC17953M7);
        GROUP = enumC17937E18;
        b bVar2 = b.VECTOR;
        EnumC17937E enumC17937E19 = new EnumC17937E("DOUBLE_LIST", 18, 18, bVar2, enumC17953M);
        DOUBLE_LIST = enumC17937E19;
        EnumC17937E enumC17937E20 = new EnumC17937E("FLOAT_LIST", 19, 19, bVar2, enumC17953M2);
        FLOAT_LIST = enumC17937E20;
        EnumC17937E enumC17937E21 = new EnumC17937E("INT64_LIST", 20, 20, bVar2, enumC17953M3);
        INT64_LIST = enumC17937E21;
        EnumC17937E enumC17937E22 = new EnumC17937E("UINT64_LIST", 21, 21, bVar2, enumC17953M3);
        UINT64_LIST = enumC17937E22;
        EnumC17937E enumC17937E23 = new EnumC17937E("INT32_LIST", 22, 22, bVar2, enumC17953M4);
        INT32_LIST = enumC17937E23;
        EnumC17937E enumC17937E24 = new EnumC17937E("FIXED64_LIST", 23, 23, bVar2, enumC17953M3);
        FIXED64_LIST = enumC17937E24;
        EnumC17937E enumC17937E25 = new EnumC17937E("FIXED32_LIST", 24, 24, bVar2, enumC17953M4);
        FIXED32_LIST = enumC17937E25;
        EnumC17937E enumC17937E26 = new EnumC17937E("BOOL_LIST", 25, 25, bVar2, enumC17953M5);
        BOOL_LIST = enumC17937E26;
        EnumC17937E enumC17937E27 = new EnumC17937E("STRING_LIST", 26, 26, bVar2, enumC17953M6);
        STRING_LIST = enumC17937E27;
        EnumC17937E enumC17937E28 = new EnumC17937E("MESSAGE_LIST", 27, 27, bVar2, enumC17953M7);
        MESSAGE_LIST = enumC17937E28;
        EnumC17937E enumC17937E29 = new EnumC17937E("BYTES_LIST", 28, 28, bVar2, enumC17953M8);
        BYTES_LIST = enumC17937E29;
        EnumC17937E enumC17937E30 = new EnumC17937E("UINT32_LIST", 29, 29, bVar2, enumC17953M4);
        UINT32_LIST = enumC17937E30;
        EnumC17937E enumC17937E31 = new EnumC17937E("ENUM_LIST", 30, 30, bVar2, enumC17953M9);
        ENUM_LIST = enumC17937E31;
        EnumC17937E enumC17937E32 = new EnumC17937E("SFIXED32_LIST", 31, 31, bVar2, enumC17953M4);
        SFIXED32_LIST = enumC17937E32;
        EnumC17937E enumC17937E33 = new EnumC17937E("SFIXED64_LIST", 32, 32, bVar2, enumC17953M3);
        SFIXED64_LIST = enumC17937E33;
        EnumC17937E enumC17937E34 = new EnumC17937E("SINT32_LIST", 33, 33, bVar2, enumC17953M4);
        SINT32_LIST = enumC17937E34;
        EnumC17937E enumC17937E35 = new EnumC17937E("SINT64_LIST", 34, 34, bVar2, enumC17953M3);
        SINT64_LIST = enumC17937E35;
        b bVar3 = b.PACKED_VECTOR;
        EnumC17937E enumC17937E36 = new EnumC17937E("DOUBLE_LIST_PACKED", 35, 35, bVar3, enumC17953M);
        DOUBLE_LIST_PACKED = enumC17937E36;
        EnumC17937E enumC17937E37 = new EnumC17937E("FLOAT_LIST_PACKED", 36, 36, bVar3, enumC17953M2);
        FLOAT_LIST_PACKED = enumC17937E37;
        EnumC17937E enumC17937E38 = new EnumC17937E("INT64_LIST_PACKED", 37, 37, bVar3, enumC17953M3);
        INT64_LIST_PACKED = enumC17937E38;
        EnumC17937E enumC17937E39 = new EnumC17937E("UINT64_LIST_PACKED", 38, 38, bVar3, enumC17953M3);
        UINT64_LIST_PACKED = enumC17937E39;
        EnumC17937E enumC17937E40 = new EnumC17937E("INT32_LIST_PACKED", 39, 39, bVar3, enumC17953M4);
        INT32_LIST_PACKED = enumC17937E40;
        EnumC17937E enumC17937E41 = new EnumC17937E("FIXED64_LIST_PACKED", 40, 40, bVar3, enumC17953M3);
        FIXED64_LIST_PACKED = enumC17937E41;
        EnumC17937E enumC17937E42 = new EnumC17937E("FIXED32_LIST_PACKED", 41, 41, bVar3, enumC17953M4);
        FIXED32_LIST_PACKED = enumC17937E42;
        EnumC17937E enumC17937E43 = new EnumC17937E("BOOL_LIST_PACKED", 42, 42, bVar3, enumC17953M5);
        BOOL_LIST_PACKED = enumC17937E43;
        EnumC17937E enumC17937E44 = new EnumC17937E("UINT32_LIST_PACKED", 43, 43, bVar3, enumC17953M4);
        UINT32_LIST_PACKED = enumC17937E44;
        EnumC17937E enumC17937E45 = new EnumC17937E("ENUM_LIST_PACKED", 44, 44, bVar3, enumC17953M9);
        ENUM_LIST_PACKED = enumC17937E45;
        EnumC17937E enumC17937E46 = new EnumC17937E("SFIXED32_LIST_PACKED", 45, 45, bVar3, enumC17953M4);
        SFIXED32_LIST_PACKED = enumC17937E46;
        EnumC17937E enumC17937E47 = new EnumC17937E("SFIXED64_LIST_PACKED", 46, 46, bVar3, enumC17953M3);
        SFIXED64_LIST_PACKED = enumC17937E47;
        EnumC17937E enumC17937E48 = new EnumC17937E("SINT32_LIST_PACKED", 47, 47, bVar3, enumC17953M4);
        SINT32_LIST_PACKED = enumC17937E48;
        EnumC17937E enumC17937E49 = new EnumC17937E("SINT64_LIST_PACKED", 48, 48, bVar3, enumC17953M3);
        SINT64_LIST_PACKED = enumC17937E49;
        EnumC17937E enumC17937E50 = new EnumC17937E("GROUP_LIST", 49, 49, bVar2, enumC17953M7);
        GROUP_LIST = enumC17937E50;
        EnumC17937E enumC17937E51 = new EnumC17937E("MAP", 50, 50, b.MAP, EnumC17953M.VOID);
        MAP = enumC17937E51;
        $VALUES = new EnumC17937E[]{enumC17937E, enumC17937E2, enumC17937E3, enumC17937E4, enumC17937E5, enumC17937E6, enumC17937E7, enumC17937E8, enumC17937E9, enumC17937E10, enumC17937E11, enumC17937E12, enumC17937E13, enumC17937E14, enumC17937E15, enumC17937E16, enumC17937E17, enumC17937E18, enumC17937E19, enumC17937E20, enumC17937E21, enumC17937E22, enumC17937E23, enumC17937E24, enumC17937E25, enumC17937E26, enumC17937E27, enumC17937E28, enumC17937E29, enumC17937E30, enumC17937E31, enumC17937E32, enumC17937E33, enumC17937E34, enumC17937E35, enumC17937E36, enumC17937E37, enumC17937E38, enumC17937E39, enumC17937E40, enumC17937E41, enumC17937E42, enumC17937E43, enumC17937E44, enumC17937E45, enumC17937E46, enumC17937E47, enumC17937E48, enumC17937E49, enumC17937E50, enumC17937E51};
        EMPTY_TYPES = new Type[0];
        EnumC17937E[] enumC17937EArrValues = values();
        VALUES = new EnumC17937E[enumC17937EArrValues.length];
        for (EnumC17937E enumC17937E52 : enumC17937EArrValues) {
            VALUES[enumC17937E52.f57123id] = enumC17937E52;
        }
    }

    public EnumC17937E(String str, int i10, int i11, b bVar, EnumC17953M enumC17953M) {
        int i12;
        super(str, i10);
        this.f57123id = i11;
        this.collection = bVar;
        this.javaType = enumC17953M;
        int i13 = a.f57124a[bVar.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = enumC17953M.m23311a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (bVar != b.SCALAR || (i12 = a.f57125b[enumC17953M.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static EnumC17937E valueOf(String str) {
        return (EnumC17937E) Enum.valueOf(EnumC17937E.class, str);
    }

    public static EnumC17937E[] values() {
        return (EnumC17937E[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC17953M m23201a() {
        return this.javaType;
    }

    /* JADX INFO: renamed from: e */
    public final int m23202e() {
        return this.f57123id;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m23203g() {
        return this.collection.m23206a();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m23204n() {
        return this.collection == b.MAP;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m23205o() {
        return this.collection == b.SCALAR;
    }
}
