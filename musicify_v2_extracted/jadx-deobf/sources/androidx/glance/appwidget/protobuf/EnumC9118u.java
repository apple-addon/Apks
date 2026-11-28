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
/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9118u {
    private static final /* synthetic */ EnumC9118u[] $VALUES;
    public static final EnumC9118u BOOL;
    public static final EnumC9118u BOOL_LIST;
    public static final EnumC9118u BOOL_LIST_PACKED;
    public static final EnumC9118u BYTES;
    public static final EnumC9118u BYTES_LIST;
    public static final EnumC9118u DOUBLE;
    public static final EnumC9118u DOUBLE_LIST;
    public static final EnumC9118u DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC9118u ENUM;
    public static final EnumC9118u ENUM_LIST;
    public static final EnumC9118u ENUM_LIST_PACKED;
    public static final EnumC9118u FIXED32;
    public static final EnumC9118u FIXED32_LIST;
    public static final EnumC9118u FIXED32_LIST_PACKED;
    public static final EnumC9118u FIXED64;
    public static final EnumC9118u FIXED64_LIST;
    public static final EnumC9118u FIXED64_LIST_PACKED;
    public static final EnumC9118u FLOAT;
    public static final EnumC9118u FLOAT_LIST;
    public static final EnumC9118u FLOAT_LIST_PACKED;
    public static final EnumC9118u GROUP;
    public static final EnumC9118u GROUP_LIST;
    public static final EnumC9118u INT32;
    public static final EnumC9118u INT32_LIST;
    public static final EnumC9118u INT32_LIST_PACKED;
    public static final EnumC9118u INT64;
    public static final EnumC9118u INT64_LIST;
    public static final EnumC9118u INT64_LIST_PACKED;
    public static final EnumC9118u MAP;
    public static final EnumC9118u MESSAGE;
    public static final EnumC9118u MESSAGE_LIST;
    public static final EnumC9118u SFIXED32;
    public static final EnumC9118u SFIXED32_LIST;
    public static final EnumC9118u SFIXED32_LIST_PACKED;
    public static final EnumC9118u SFIXED64;
    public static final EnumC9118u SFIXED64_LIST;
    public static final EnumC9118u SFIXED64_LIST_PACKED;
    public static final EnumC9118u SINT32;
    public static final EnumC9118u SINT32_LIST;
    public static final EnumC9118u SINT32_LIST_PACKED;
    public static final EnumC9118u SINT64;
    public static final EnumC9118u SINT64_LIST;
    public static final EnumC9118u SINT64_LIST_PACKED;
    public static final EnumC9118u STRING;
    public static final EnumC9118u STRING_LIST;
    public static final EnumC9118u UINT32;
    public static final EnumC9118u UINT32_LIST;
    public static final EnumC9118u UINT32_LIST_PACKED;
    public static final EnumC9118u UINT64;
    public static final EnumC9118u UINT64_LIST;
    public static final EnumC9118u UINT64_LIST_PACKED;
    private static final EnumC9118u[] VALUES;
    private final b collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id */
    private final int f31843id;
    private final EnumC9054B javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31844a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f31845b;

        static {
            int[] iArr = new int[EnumC9054B.values().length];
            f31845b = iArr;
            try {
                iArr[EnumC9054B.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31845b[EnumC9054B.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31845b[EnumC9054B.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f31844a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31844a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31844a[b.SCALAR.ordinal()] = 3;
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
        EnumC9054B enumC9054B = EnumC9054B.DOUBLE;
        EnumC9118u enumC9118u = new EnumC9118u("DOUBLE", 0, 0, bVar, enumC9054B);
        DOUBLE = enumC9118u;
        EnumC9054B enumC9054B2 = EnumC9054B.FLOAT;
        EnumC9118u enumC9118u2 = new EnumC9118u("FLOAT", 1, 1, bVar, enumC9054B2);
        FLOAT = enumC9118u2;
        EnumC9054B enumC9054B3 = EnumC9054B.LONG;
        EnumC9118u enumC9118u3 = new EnumC9118u("INT64", 2, 2, bVar, enumC9054B3);
        INT64 = enumC9118u3;
        EnumC9118u enumC9118u4 = new EnumC9118u("UINT64", 3, 3, bVar, enumC9054B3);
        UINT64 = enumC9118u4;
        EnumC9054B enumC9054B4 = EnumC9054B.INT;
        EnumC9118u enumC9118u5 = new EnumC9118u("INT32", 4, 4, bVar, enumC9054B4);
        INT32 = enumC9118u5;
        EnumC9118u enumC9118u6 = new EnumC9118u("FIXED64", 5, 5, bVar, enumC9054B3);
        FIXED64 = enumC9118u6;
        EnumC9118u enumC9118u7 = new EnumC9118u("FIXED32", 6, 6, bVar, enumC9054B4);
        FIXED32 = enumC9118u7;
        EnumC9054B enumC9054B5 = EnumC9054B.BOOLEAN;
        EnumC9118u enumC9118u8 = new EnumC9118u("BOOL", 7, 7, bVar, enumC9054B5);
        BOOL = enumC9118u8;
        EnumC9054B enumC9054B6 = EnumC9054B.STRING;
        EnumC9118u enumC9118u9 = new EnumC9118u("STRING", 8, 8, bVar, enumC9054B6);
        STRING = enumC9118u9;
        EnumC9054B enumC9054B7 = EnumC9054B.MESSAGE;
        EnumC9118u enumC9118u10 = new EnumC9118u("MESSAGE", 9, 9, bVar, enumC9054B7);
        MESSAGE = enumC9118u10;
        EnumC9054B enumC9054B8 = EnumC9054B.BYTE_STRING;
        EnumC9118u enumC9118u11 = new EnumC9118u("BYTES", 10, 10, bVar, enumC9054B8);
        BYTES = enumC9118u11;
        EnumC9118u enumC9118u12 = new EnumC9118u("UINT32", 11, 11, bVar, enumC9054B4);
        UINT32 = enumC9118u12;
        EnumC9054B enumC9054B9 = EnumC9054B.ENUM;
        EnumC9118u enumC9118u13 = new EnumC9118u("ENUM", 12, 12, bVar, enumC9054B9);
        ENUM = enumC9118u13;
        EnumC9118u enumC9118u14 = new EnumC9118u("SFIXED32", 13, 13, bVar, enumC9054B4);
        SFIXED32 = enumC9118u14;
        EnumC9118u enumC9118u15 = new EnumC9118u("SFIXED64", 14, 14, bVar, enumC9054B3);
        SFIXED64 = enumC9118u15;
        EnumC9118u enumC9118u16 = new EnumC9118u("SINT32", 15, 15, bVar, enumC9054B4);
        SINT32 = enumC9118u16;
        EnumC9118u enumC9118u17 = new EnumC9118u("SINT64", 16, 16, bVar, enumC9054B3);
        SINT64 = enumC9118u17;
        EnumC9118u enumC9118u18 = new EnumC9118u("GROUP", 17, 17, bVar, enumC9054B7);
        GROUP = enumC9118u18;
        b bVar2 = b.VECTOR;
        EnumC9118u enumC9118u19 = new EnumC9118u("DOUBLE_LIST", 18, 18, bVar2, enumC9054B);
        DOUBLE_LIST = enumC9118u19;
        EnumC9118u enumC9118u20 = new EnumC9118u("FLOAT_LIST", 19, 19, bVar2, enumC9054B2);
        FLOAT_LIST = enumC9118u20;
        EnumC9118u enumC9118u21 = new EnumC9118u("INT64_LIST", 20, 20, bVar2, enumC9054B3);
        INT64_LIST = enumC9118u21;
        EnumC9118u enumC9118u22 = new EnumC9118u("UINT64_LIST", 21, 21, bVar2, enumC9054B3);
        UINT64_LIST = enumC9118u22;
        EnumC9118u enumC9118u23 = new EnumC9118u("INT32_LIST", 22, 22, bVar2, enumC9054B4);
        INT32_LIST = enumC9118u23;
        EnumC9118u enumC9118u24 = new EnumC9118u("FIXED64_LIST", 23, 23, bVar2, enumC9054B3);
        FIXED64_LIST = enumC9118u24;
        EnumC9118u enumC9118u25 = new EnumC9118u("FIXED32_LIST", 24, 24, bVar2, enumC9054B4);
        FIXED32_LIST = enumC9118u25;
        EnumC9118u enumC9118u26 = new EnumC9118u("BOOL_LIST", 25, 25, bVar2, enumC9054B5);
        BOOL_LIST = enumC9118u26;
        EnumC9118u enumC9118u27 = new EnumC9118u("STRING_LIST", 26, 26, bVar2, enumC9054B6);
        STRING_LIST = enumC9118u27;
        EnumC9118u enumC9118u28 = new EnumC9118u("MESSAGE_LIST", 27, 27, bVar2, enumC9054B7);
        MESSAGE_LIST = enumC9118u28;
        EnumC9118u enumC9118u29 = new EnumC9118u("BYTES_LIST", 28, 28, bVar2, enumC9054B8);
        BYTES_LIST = enumC9118u29;
        EnumC9118u enumC9118u30 = new EnumC9118u("UINT32_LIST", 29, 29, bVar2, enumC9054B4);
        UINT32_LIST = enumC9118u30;
        EnumC9118u enumC9118u31 = new EnumC9118u("ENUM_LIST", 30, 30, bVar2, enumC9054B9);
        ENUM_LIST = enumC9118u31;
        EnumC9118u enumC9118u32 = new EnumC9118u("SFIXED32_LIST", 31, 31, bVar2, enumC9054B4);
        SFIXED32_LIST = enumC9118u32;
        EnumC9118u enumC9118u33 = new EnumC9118u("SFIXED64_LIST", 32, 32, bVar2, enumC9054B3);
        SFIXED64_LIST = enumC9118u33;
        EnumC9118u enumC9118u34 = new EnumC9118u("SINT32_LIST", 33, 33, bVar2, enumC9054B4);
        SINT32_LIST = enumC9118u34;
        EnumC9118u enumC9118u35 = new EnumC9118u("SINT64_LIST", 34, 34, bVar2, enumC9054B3);
        SINT64_LIST = enumC9118u35;
        b bVar3 = b.PACKED_VECTOR;
        EnumC9118u enumC9118u36 = new EnumC9118u("DOUBLE_LIST_PACKED", 35, 35, bVar3, enumC9054B);
        DOUBLE_LIST_PACKED = enumC9118u36;
        EnumC9118u enumC9118u37 = new EnumC9118u("FLOAT_LIST_PACKED", 36, 36, bVar3, enumC9054B2);
        FLOAT_LIST_PACKED = enumC9118u37;
        EnumC9118u enumC9118u38 = new EnumC9118u("INT64_LIST_PACKED", 37, 37, bVar3, enumC9054B3);
        INT64_LIST_PACKED = enumC9118u38;
        EnumC9118u enumC9118u39 = new EnumC9118u("UINT64_LIST_PACKED", 38, 38, bVar3, enumC9054B3);
        UINT64_LIST_PACKED = enumC9118u39;
        EnumC9118u enumC9118u40 = new EnumC9118u("INT32_LIST_PACKED", 39, 39, bVar3, enumC9054B4);
        INT32_LIST_PACKED = enumC9118u40;
        EnumC9118u enumC9118u41 = new EnumC9118u("FIXED64_LIST_PACKED", 40, 40, bVar3, enumC9054B3);
        FIXED64_LIST_PACKED = enumC9118u41;
        EnumC9118u enumC9118u42 = new EnumC9118u("FIXED32_LIST_PACKED", 41, 41, bVar3, enumC9054B4);
        FIXED32_LIST_PACKED = enumC9118u42;
        EnumC9118u enumC9118u43 = new EnumC9118u("BOOL_LIST_PACKED", 42, 42, bVar3, enumC9054B5);
        BOOL_LIST_PACKED = enumC9118u43;
        EnumC9118u enumC9118u44 = new EnumC9118u("UINT32_LIST_PACKED", 43, 43, bVar3, enumC9054B4);
        UINT32_LIST_PACKED = enumC9118u44;
        EnumC9118u enumC9118u45 = new EnumC9118u("ENUM_LIST_PACKED", 44, 44, bVar3, enumC9054B9);
        ENUM_LIST_PACKED = enumC9118u45;
        EnumC9118u enumC9118u46 = new EnumC9118u("SFIXED32_LIST_PACKED", 45, 45, bVar3, enumC9054B4);
        SFIXED32_LIST_PACKED = enumC9118u46;
        EnumC9118u enumC9118u47 = new EnumC9118u("SFIXED64_LIST_PACKED", 46, 46, bVar3, enumC9054B3);
        SFIXED64_LIST_PACKED = enumC9118u47;
        EnumC9118u enumC9118u48 = new EnumC9118u("SINT32_LIST_PACKED", 47, 47, bVar3, enumC9054B4);
        SINT32_LIST_PACKED = enumC9118u48;
        EnumC9118u enumC9118u49 = new EnumC9118u("SINT64_LIST_PACKED", 48, 48, bVar3, enumC9054B3);
        SINT64_LIST_PACKED = enumC9118u49;
        EnumC9118u enumC9118u50 = new EnumC9118u("GROUP_LIST", 49, 49, bVar2, enumC9054B7);
        GROUP_LIST = enumC9118u50;
        EnumC9118u enumC9118u51 = new EnumC9118u("MAP", 50, 50, b.MAP, EnumC9054B.VOID);
        MAP = enumC9118u51;
        $VALUES = new EnumC9118u[]{enumC9118u, enumC9118u2, enumC9118u3, enumC9118u4, enumC9118u5, enumC9118u6, enumC9118u7, enumC9118u8, enumC9118u9, enumC9118u10, enumC9118u11, enumC9118u12, enumC9118u13, enumC9118u14, enumC9118u15, enumC9118u16, enumC9118u17, enumC9118u18, enumC9118u19, enumC9118u20, enumC9118u21, enumC9118u22, enumC9118u23, enumC9118u24, enumC9118u25, enumC9118u26, enumC9118u27, enumC9118u28, enumC9118u29, enumC9118u30, enumC9118u31, enumC9118u32, enumC9118u33, enumC9118u34, enumC9118u35, enumC9118u36, enumC9118u37, enumC9118u38, enumC9118u39, enumC9118u40, enumC9118u41, enumC9118u42, enumC9118u43, enumC9118u44, enumC9118u45, enumC9118u46, enumC9118u47, enumC9118u48, enumC9118u49, enumC9118u50, enumC9118u51};
        EMPTY_TYPES = new Type[0];
        EnumC9118u[] enumC9118uArrValues = values();
        VALUES = new EnumC9118u[enumC9118uArrValues.length];
        for (EnumC9118u enumC9118u52 : enumC9118uArrValues) {
            VALUES[enumC9118u52.f31843id] = enumC9118u52;
        }
    }

    public EnumC9118u(String str, int i10, int i11, b bVar, EnumC9054B enumC9054B) {
        int i12;
        super(str, i10);
        this.f31843id = i11;
        this.collection = bVar;
        this.javaType = enumC9054B;
        int i13 = a.f31844a[bVar.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = enumC9054B.m12382a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (bVar != b.SCALAR || (i12 = a.f31845b[enumC9054B.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static EnumC9118u valueOf(String str) {
        return (EnumC9118u) Enum.valueOf(EnumC9118u.class, str);
    }

    public static EnumC9118u[] values() {
        return (EnumC9118u[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m12745a() {
        return this.f31843id;
    }
}
