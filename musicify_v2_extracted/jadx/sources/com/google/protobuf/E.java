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
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {
    private static final /* synthetic */ E[] $VALUES;
    public static final E BOOL;
    public static final E BOOL_LIST;
    public static final E BOOL_LIST_PACKED;
    public static final E BYTES;
    public static final E BYTES_LIST;
    public static final E DOUBLE;
    public static final E DOUBLE_LIST;
    public static final E DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final E ENUM;
    public static final E ENUM_LIST;
    public static final E ENUM_LIST_PACKED;
    public static final E FIXED32;
    public static final E FIXED32_LIST;
    public static final E FIXED32_LIST_PACKED;
    public static final E FIXED64;
    public static final E FIXED64_LIST;
    public static final E FIXED64_LIST_PACKED;
    public static final E FLOAT;
    public static final E FLOAT_LIST;
    public static final E FLOAT_LIST_PACKED;
    public static final E GROUP;
    public static final E GROUP_LIST;
    public static final E INT32;
    public static final E INT32_LIST;
    public static final E INT32_LIST_PACKED;
    public static final E INT64;
    public static final E INT64_LIST;
    public static final E INT64_LIST_PACKED;
    public static final E MAP;
    public static final E MESSAGE;
    public static final E MESSAGE_LIST;
    public static final E SFIXED32;
    public static final E SFIXED32_LIST;
    public static final E SFIXED32_LIST_PACKED;
    public static final E SFIXED64;
    public static final E SFIXED64_LIST;
    public static final E SFIXED64_LIST_PACKED;
    public static final E SINT32;
    public static final E SINT32_LIST;
    public static final E SINT32_LIST_PACKED;
    public static final E SINT64;
    public static final E SINT64_LIST;
    public static final E SINT64_LIST_PACKED;
    public static final E STRING;
    public static final E STRING_LIST;
    public static final E UINT32;
    public static final E UINT32_LIST;
    public static final E UINT32_LIST_PACKED;
    public static final E UINT64;
    public static final E UINT64_LIST;
    public static final E UINT64_LIST_PACKED;
    private static final E[] VALUES;
    private final b collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f55646id;
    private final M javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f55648b;

        static {
            int[] iArr = new int[M.values().length];
            f55648b = iArr;
            try {
                iArr[M.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55648b[M.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55648b[M.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f55647a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55647a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55647a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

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

        public final boolean a() {
            return this.isList;
        }
    }

    static {
        b bVar = b.SCALAR;
        M m10 = M.DOUBLE;
        E e10 = new E("DOUBLE", 0, 0, bVar, m10);
        DOUBLE = e10;
        M m11 = M.FLOAT;
        E e11 = new E("FLOAT", 1, 1, bVar, m11);
        FLOAT = e11;
        M m12 = M.LONG;
        E e12 = new E("INT64", 2, 2, bVar, m12);
        INT64 = e12;
        E e13 = new E("UINT64", 3, 3, bVar, m12);
        UINT64 = e13;
        M m13 = M.INT;
        E e14 = new E("INT32", 4, 4, bVar, m13);
        INT32 = e14;
        E e15 = new E("FIXED64", 5, 5, bVar, m12);
        FIXED64 = e15;
        E e16 = new E("FIXED32", 6, 6, bVar, m13);
        FIXED32 = e16;
        M m14 = M.BOOLEAN;
        E e17 = new E("BOOL", 7, 7, bVar, m14);
        BOOL = e17;
        M m15 = M.STRING;
        E e18 = new E("STRING", 8, 8, bVar, m15);
        STRING = e18;
        M m16 = M.MESSAGE;
        E e19 = new E("MESSAGE", 9, 9, bVar, m16);
        MESSAGE = e19;
        M m17 = M.BYTE_STRING;
        E e20 = new E("BYTES", 10, 10, bVar, m17);
        BYTES = e20;
        E e21 = new E("UINT32", 11, 11, bVar, m13);
        UINT32 = e21;
        M m18 = M.ENUM;
        E e22 = new E("ENUM", 12, 12, bVar, m18);
        ENUM = e22;
        E e23 = new E("SFIXED32", 13, 13, bVar, m13);
        SFIXED32 = e23;
        E e24 = new E("SFIXED64", 14, 14, bVar, m12);
        SFIXED64 = e24;
        E e25 = new E("SINT32", 15, 15, bVar, m13);
        SINT32 = e25;
        E e26 = new E("SINT64", 16, 16, bVar, m12);
        SINT64 = e26;
        E e27 = new E("GROUP", 17, 17, bVar, m16);
        GROUP = e27;
        b bVar2 = b.VECTOR;
        E e28 = new E("DOUBLE_LIST", 18, 18, bVar2, m10);
        DOUBLE_LIST = e28;
        E e29 = new E("FLOAT_LIST", 19, 19, bVar2, m11);
        FLOAT_LIST = e29;
        E e30 = new E("INT64_LIST", 20, 20, bVar2, m12);
        INT64_LIST = e30;
        E e31 = new E("UINT64_LIST", 21, 21, bVar2, m12);
        UINT64_LIST = e31;
        E e32 = new E("INT32_LIST", 22, 22, bVar2, m13);
        INT32_LIST = e32;
        E e33 = new E("FIXED64_LIST", 23, 23, bVar2, m12);
        FIXED64_LIST = e33;
        E e34 = new E("FIXED32_LIST", 24, 24, bVar2, m13);
        FIXED32_LIST = e34;
        E e35 = new E("BOOL_LIST", 25, 25, bVar2, m14);
        BOOL_LIST = e35;
        E e36 = new E("STRING_LIST", 26, 26, bVar2, m15);
        STRING_LIST = e36;
        E e37 = new E("MESSAGE_LIST", 27, 27, bVar2, m16);
        MESSAGE_LIST = e37;
        E e38 = new E("BYTES_LIST", 28, 28, bVar2, m17);
        BYTES_LIST = e38;
        E e39 = new E("UINT32_LIST", 29, 29, bVar2, m13);
        UINT32_LIST = e39;
        E e40 = new E("ENUM_LIST", 30, 30, bVar2, m18);
        ENUM_LIST = e40;
        E e41 = new E("SFIXED32_LIST", 31, 31, bVar2, m13);
        SFIXED32_LIST = e41;
        E e42 = new E("SFIXED64_LIST", 32, 32, bVar2, m12);
        SFIXED64_LIST = e42;
        E e43 = new E("SINT32_LIST", 33, 33, bVar2, m13);
        SINT32_LIST = e43;
        E e44 = new E("SINT64_LIST", 34, 34, bVar2, m12);
        SINT64_LIST = e44;
        b bVar3 = b.PACKED_VECTOR;
        E e45 = new E("DOUBLE_LIST_PACKED", 35, 35, bVar3, m10);
        DOUBLE_LIST_PACKED = e45;
        E e46 = new E("FLOAT_LIST_PACKED", 36, 36, bVar3, m11);
        FLOAT_LIST_PACKED = e46;
        E e47 = new E("INT64_LIST_PACKED", 37, 37, bVar3, m12);
        INT64_LIST_PACKED = e47;
        E e48 = new E("UINT64_LIST_PACKED", 38, 38, bVar3, m12);
        UINT64_LIST_PACKED = e48;
        E e49 = new E("INT32_LIST_PACKED", 39, 39, bVar3, m13);
        INT32_LIST_PACKED = e49;
        E e50 = new E("FIXED64_LIST_PACKED", 40, 40, bVar3, m12);
        FIXED64_LIST_PACKED = e50;
        E e51 = new E("FIXED32_LIST_PACKED", 41, 41, bVar3, m13);
        FIXED32_LIST_PACKED = e51;
        E e52 = new E("BOOL_LIST_PACKED", 42, 42, bVar3, m14);
        BOOL_LIST_PACKED = e52;
        E e53 = new E("UINT32_LIST_PACKED", 43, 43, bVar3, m13);
        UINT32_LIST_PACKED = e53;
        E e54 = new E("ENUM_LIST_PACKED", 44, 44, bVar3, m18);
        ENUM_LIST_PACKED = e54;
        E e55 = new E("SFIXED32_LIST_PACKED", 45, 45, bVar3, m13);
        SFIXED32_LIST_PACKED = e55;
        E e56 = new E("SFIXED64_LIST_PACKED", 46, 46, bVar3, m12);
        SFIXED64_LIST_PACKED = e56;
        E e57 = new E("SINT32_LIST_PACKED", 47, 47, bVar3, m13);
        SINT32_LIST_PACKED = e57;
        E e58 = new E("SINT64_LIST_PACKED", 48, 48, bVar3, m12);
        SINT64_LIST_PACKED = e58;
        E e59 = new E("GROUP_LIST", 49, 49, bVar2, m16);
        GROUP_LIST = e59;
        E e60 = new E("MAP", 50, 50, b.MAP, M.VOID);
        MAP = e60;
        $VALUES = new E[]{e10, e11, e12, e13, e14, e15, e16, e17, e18, e19, e20, e21, e22, e23, e24, e25, e26, e27, e28, e29, e30, e31, e32, e33, e34, e35, e36, e37, e38, e39, e40, e41, e42, e43, e44, e45, e46, e47, e48, e49, e50, e51, e52, e53, e54, e55, e56, e57, e58, e59, e60};
        EMPTY_TYPES = new Type[0];
        E[] eArrValues = values();
        VALUES = new E[eArrValues.length];
        for (E e61 : eArrValues) {
            VALUES[e61.f55646id] = e61;
        }
    }

    public E(String str, int i10, int i11, b bVar, M m10) {
        int i12;
        super(str, i10);
        this.f55646id = i11;
        this.collection = bVar;
        this.javaType = m10;
        int i13 = a.f55647a[bVar.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = m10.a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (bVar != b.SCALAR || (i12 = a.f55648b[m10.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) $VALUES.clone();
    }

    public final M a() {
        return this.javaType;
    }

    public final int e() {
        return this.f55646id;
    }

    public final boolean g() {
        return this.collection.a();
    }

    public final boolean n() {
        return this.collection == b.MAP;
    }

    public final boolean o() {
        return this.collection == b.SCALAR;
    }
}
