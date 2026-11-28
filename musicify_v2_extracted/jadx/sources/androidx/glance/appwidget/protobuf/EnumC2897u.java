package androidx.glance.appwidget.protobuf;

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
/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2897u {
    private static final /* synthetic */ EnumC2897u[] $VALUES;
    public static final EnumC2897u BOOL;
    public static final EnumC2897u BOOL_LIST;
    public static final EnumC2897u BOOL_LIST_PACKED;
    public static final EnumC2897u BYTES;
    public static final EnumC2897u BYTES_LIST;
    public static final EnumC2897u DOUBLE;
    public static final EnumC2897u DOUBLE_LIST;
    public static final EnumC2897u DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC2897u ENUM;
    public static final EnumC2897u ENUM_LIST;
    public static final EnumC2897u ENUM_LIST_PACKED;
    public static final EnumC2897u FIXED32;
    public static final EnumC2897u FIXED32_LIST;
    public static final EnumC2897u FIXED32_LIST_PACKED;
    public static final EnumC2897u FIXED64;
    public static final EnumC2897u FIXED64_LIST;
    public static final EnumC2897u FIXED64_LIST_PACKED;
    public static final EnumC2897u FLOAT;
    public static final EnumC2897u FLOAT_LIST;
    public static final EnumC2897u FLOAT_LIST_PACKED;
    public static final EnumC2897u GROUP;
    public static final EnumC2897u GROUP_LIST;
    public static final EnumC2897u INT32;
    public static final EnumC2897u INT32_LIST;
    public static final EnumC2897u INT32_LIST_PACKED;
    public static final EnumC2897u INT64;
    public static final EnumC2897u INT64_LIST;
    public static final EnumC2897u INT64_LIST_PACKED;
    public static final EnumC2897u MAP;
    public static final EnumC2897u MESSAGE;
    public static final EnumC2897u MESSAGE_LIST;
    public static final EnumC2897u SFIXED32;
    public static final EnumC2897u SFIXED32_LIST;
    public static final EnumC2897u SFIXED32_LIST_PACKED;
    public static final EnumC2897u SFIXED64;
    public static final EnumC2897u SFIXED64_LIST;
    public static final EnumC2897u SFIXED64_LIST_PACKED;
    public static final EnumC2897u SINT32;
    public static final EnumC2897u SINT32_LIST;
    public static final EnumC2897u SINT32_LIST_PACKED;
    public static final EnumC2897u SINT64;
    public static final EnumC2897u SINT64_LIST;
    public static final EnumC2897u SINT64_LIST_PACKED;
    public static final EnumC2897u STRING;
    public static final EnumC2897u STRING_LIST;
    public static final EnumC2897u UINT32;
    public static final EnumC2897u UINT32_LIST;
    public static final EnumC2897u UINT32_LIST_PACKED;
    public static final EnumC2897u UINT64;
    public static final EnumC2897u UINT64_LIST;
    public static final EnumC2897u UINT64_LIST_PACKED;
    private static final EnumC2897u[] VALUES;
    private final b collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f31378id;
    private final B javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f31380b;

        static {
            int[] iArr = new int[B.values().length];
            f31380b = iArr;
            try {
                iArr[B.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31380b[B.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31380b[B.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f31379a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31379a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31379a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.u$b */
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
        B b10 = B.DOUBLE;
        EnumC2897u enumC2897u = new EnumC2897u("DOUBLE", 0, 0, bVar, b10);
        DOUBLE = enumC2897u;
        B b11 = B.FLOAT;
        EnumC2897u enumC2897u2 = new EnumC2897u("FLOAT", 1, 1, bVar, b11);
        FLOAT = enumC2897u2;
        B b12 = B.LONG;
        EnumC2897u enumC2897u3 = new EnumC2897u("INT64", 2, 2, bVar, b12);
        INT64 = enumC2897u3;
        EnumC2897u enumC2897u4 = new EnumC2897u("UINT64", 3, 3, bVar, b12);
        UINT64 = enumC2897u4;
        B b13 = B.INT;
        EnumC2897u enumC2897u5 = new EnumC2897u("INT32", 4, 4, bVar, b13);
        INT32 = enumC2897u5;
        EnumC2897u enumC2897u6 = new EnumC2897u("FIXED64", 5, 5, bVar, b12);
        FIXED64 = enumC2897u6;
        EnumC2897u enumC2897u7 = new EnumC2897u("FIXED32", 6, 6, bVar, b13);
        FIXED32 = enumC2897u7;
        B b14 = B.BOOLEAN;
        EnumC2897u enumC2897u8 = new EnumC2897u("BOOL", 7, 7, bVar, b14);
        BOOL = enumC2897u8;
        B b15 = B.STRING;
        EnumC2897u enumC2897u9 = new EnumC2897u("STRING", 8, 8, bVar, b15);
        STRING = enumC2897u9;
        B b16 = B.MESSAGE;
        EnumC2897u enumC2897u10 = new EnumC2897u("MESSAGE", 9, 9, bVar, b16);
        MESSAGE = enumC2897u10;
        B b17 = B.BYTE_STRING;
        EnumC2897u enumC2897u11 = new EnumC2897u("BYTES", 10, 10, bVar, b17);
        BYTES = enumC2897u11;
        EnumC2897u enumC2897u12 = new EnumC2897u("UINT32", 11, 11, bVar, b13);
        UINT32 = enumC2897u12;
        B b18 = B.ENUM;
        EnumC2897u enumC2897u13 = new EnumC2897u("ENUM", 12, 12, bVar, b18);
        ENUM = enumC2897u13;
        EnumC2897u enumC2897u14 = new EnumC2897u("SFIXED32", 13, 13, bVar, b13);
        SFIXED32 = enumC2897u14;
        EnumC2897u enumC2897u15 = new EnumC2897u("SFIXED64", 14, 14, bVar, b12);
        SFIXED64 = enumC2897u15;
        EnumC2897u enumC2897u16 = new EnumC2897u("SINT32", 15, 15, bVar, b13);
        SINT32 = enumC2897u16;
        EnumC2897u enumC2897u17 = new EnumC2897u("SINT64", 16, 16, bVar, b12);
        SINT64 = enumC2897u17;
        EnumC2897u enumC2897u18 = new EnumC2897u("GROUP", 17, 17, bVar, b16);
        GROUP = enumC2897u18;
        b bVar2 = b.VECTOR;
        EnumC2897u enumC2897u19 = new EnumC2897u("DOUBLE_LIST", 18, 18, bVar2, b10);
        DOUBLE_LIST = enumC2897u19;
        EnumC2897u enumC2897u20 = new EnumC2897u("FLOAT_LIST", 19, 19, bVar2, b11);
        FLOAT_LIST = enumC2897u20;
        EnumC2897u enumC2897u21 = new EnumC2897u("INT64_LIST", 20, 20, bVar2, b12);
        INT64_LIST = enumC2897u21;
        EnumC2897u enumC2897u22 = new EnumC2897u("UINT64_LIST", 21, 21, bVar2, b12);
        UINT64_LIST = enumC2897u22;
        EnumC2897u enumC2897u23 = new EnumC2897u("INT32_LIST", 22, 22, bVar2, b13);
        INT32_LIST = enumC2897u23;
        EnumC2897u enumC2897u24 = new EnumC2897u("FIXED64_LIST", 23, 23, bVar2, b12);
        FIXED64_LIST = enumC2897u24;
        EnumC2897u enumC2897u25 = new EnumC2897u("FIXED32_LIST", 24, 24, bVar2, b13);
        FIXED32_LIST = enumC2897u25;
        EnumC2897u enumC2897u26 = new EnumC2897u("BOOL_LIST", 25, 25, bVar2, b14);
        BOOL_LIST = enumC2897u26;
        EnumC2897u enumC2897u27 = new EnumC2897u("STRING_LIST", 26, 26, bVar2, b15);
        STRING_LIST = enumC2897u27;
        EnumC2897u enumC2897u28 = new EnumC2897u("MESSAGE_LIST", 27, 27, bVar2, b16);
        MESSAGE_LIST = enumC2897u28;
        EnumC2897u enumC2897u29 = new EnumC2897u("BYTES_LIST", 28, 28, bVar2, b17);
        BYTES_LIST = enumC2897u29;
        EnumC2897u enumC2897u30 = new EnumC2897u("UINT32_LIST", 29, 29, bVar2, b13);
        UINT32_LIST = enumC2897u30;
        EnumC2897u enumC2897u31 = new EnumC2897u("ENUM_LIST", 30, 30, bVar2, b18);
        ENUM_LIST = enumC2897u31;
        EnumC2897u enumC2897u32 = new EnumC2897u("SFIXED32_LIST", 31, 31, bVar2, b13);
        SFIXED32_LIST = enumC2897u32;
        EnumC2897u enumC2897u33 = new EnumC2897u("SFIXED64_LIST", 32, 32, bVar2, b12);
        SFIXED64_LIST = enumC2897u33;
        EnumC2897u enumC2897u34 = new EnumC2897u("SINT32_LIST", 33, 33, bVar2, b13);
        SINT32_LIST = enumC2897u34;
        EnumC2897u enumC2897u35 = new EnumC2897u("SINT64_LIST", 34, 34, bVar2, b12);
        SINT64_LIST = enumC2897u35;
        b bVar3 = b.PACKED_VECTOR;
        EnumC2897u enumC2897u36 = new EnumC2897u("DOUBLE_LIST_PACKED", 35, 35, bVar3, b10);
        DOUBLE_LIST_PACKED = enumC2897u36;
        EnumC2897u enumC2897u37 = new EnumC2897u("FLOAT_LIST_PACKED", 36, 36, bVar3, b11);
        FLOAT_LIST_PACKED = enumC2897u37;
        EnumC2897u enumC2897u38 = new EnumC2897u("INT64_LIST_PACKED", 37, 37, bVar3, b12);
        INT64_LIST_PACKED = enumC2897u38;
        EnumC2897u enumC2897u39 = new EnumC2897u("UINT64_LIST_PACKED", 38, 38, bVar3, b12);
        UINT64_LIST_PACKED = enumC2897u39;
        EnumC2897u enumC2897u40 = new EnumC2897u("INT32_LIST_PACKED", 39, 39, bVar3, b13);
        INT32_LIST_PACKED = enumC2897u40;
        EnumC2897u enumC2897u41 = new EnumC2897u("FIXED64_LIST_PACKED", 40, 40, bVar3, b12);
        FIXED64_LIST_PACKED = enumC2897u41;
        EnumC2897u enumC2897u42 = new EnumC2897u("FIXED32_LIST_PACKED", 41, 41, bVar3, b13);
        FIXED32_LIST_PACKED = enumC2897u42;
        EnumC2897u enumC2897u43 = new EnumC2897u("BOOL_LIST_PACKED", 42, 42, bVar3, b14);
        BOOL_LIST_PACKED = enumC2897u43;
        EnumC2897u enumC2897u44 = new EnumC2897u("UINT32_LIST_PACKED", 43, 43, bVar3, b13);
        UINT32_LIST_PACKED = enumC2897u44;
        EnumC2897u enumC2897u45 = new EnumC2897u("ENUM_LIST_PACKED", 44, 44, bVar3, b18);
        ENUM_LIST_PACKED = enumC2897u45;
        EnumC2897u enumC2897u46 = new EnumC2897u("SFIXED32_LIST_PACKED", 45, 45, bVar3, b13);
        SFIXED32_LIST_PACKED = enumC2897u46;
        EnumC2897u enumC2897u47 = new EnumC2897u("SFIXED64_LIST_PACKED", 46, 46, bVar3, b12);
        SFIXED64_LIST_PACKED = enumC2897u47;
        EnumC2897u enumC2897u48 = new EnumC2897u("SINT32_LIST_PACKED", 47, 47, bVar3, b13);
        SINT32_LIST_PACKED = enumC2897u48;
        EnumC2897u enumC2897u49 = new EnumC2897u("SINT64_LIST_PACKED", 48, 48, bVar3, b12);
        SINT64_LIST_PACKED = enumC2897u49;
        EnumC2897u enumC2897u50 = new EnumC2897u("GROUP_LIST", 49, 49, bVar2, b16);
        GROUP_LIST = enumC2897u50;
        EnumC2897u enumC2897u51 = new EnumC2897u("MAP", 50, 50, b.MAP, B.VOID);
        MAP = enumC2897u51;
        $VALUES = new EnumC2897u[]{enumC2897u, enumC2897u2, enumC2897u3, enumC2897u4, enumC2897u5, enumC2897u6, enumC2897u7, enumC2897u8, enumC2897u9, enumC2897u10, enumC2897u11, enumC2897u12, enumC2897u13, enumC2897u14, enumC2897u15, enumC2897u16, enumC2897u17, enumC2897u18, enumC2897u19, enumC2897u20, enumC2897u21, enumC2897u22, enumC2897u23, enumC2897u24, enumC2897u25, enumC2897u26, enumC2897u27, enumC2897u28, enumC2897u29, enumC2897u30, enumC2897u31, enumC2897u32, enumC2897u33, enumC2897u34, enumC2897u35, enumC2897u36, enumC2897u37, enumC2897u38, enumC2897u39, enumC2897u40, enumC2897u41, enumC2897u42, enumC2897u43, enumC2897u44, enumC2897u45, enumC2897u46, enumC2897u47, enumC2897u48, enumC2897u49, enumC2897u50, enumC2897u51};
        EMPTY_TYPES = new Type[0];
        EnumC2897u[] enumC2897uArrValues = values();
        VALUES = new EnumC2897u[enumC2897uArrValues.length];
        for (EnumC2897u enumC2897u52 : enumC2897uArrValues) {
            VALUES[enumC2897u52.f31378id] = enumC2897u52;
        }
    }

    public EnumC2897u(String str, int i10, int i11, b bVar, B b10) {
        int i12;
        super(str, i10);
        this.f31378id = i11;
        this.collection = bVar;
        this.javaType = b10;
        int i13 = a.f31379a[bVar.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = b10.a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (bVar != b.SCALAR || (i12 = a.f31380b[b10.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static EnumC2897u valueOf(String str) {
        return (EnumC2897u) Enum.valueOf(EnumC2897u.class, str);
    }

    public static EnumC2897u[] values() {
        return (EnumC2897u[]) $VALUES.clone();
    }

    public final int a() {
        return this.f31378id;
    }
}
