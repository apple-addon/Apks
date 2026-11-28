package p626ej;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: ej.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class EnumC18336x {
    private static final /* synthetic */ EnumC18336x[] $VALUES;
    public static final EnumC18336x BOOL;
    public static final EnumC18336x BYTES;
    public static final EnumC18336x DOUBLE;
    public static final EnumC18336x ENUM;
    public static final EnumC18336x FIXED32;
    public static final EnumC18336x FIXED64;
    public static final EnumC18336x FLOAT;
    public static final EnumC18336x GROUP;
    public static final EnumC18336x INT32;
    public static final EnumC18336x INT64;
    public static final EnumC18336x MESSAGE;
    public static final EnumC18336x SFIXED32;
    public static final EnumC18336x SFIXED64;
    public static final EnumC18336x SINT32;
    public static final EnumC18336x SINT64;
    public static final EnumC18336x STRING;
    public static final EnumC18336x UINT32;
    public static final EnumC18336x UINT64;
    private final EnumC18337y javaType;
    private final int wireType;

    /* JADX INFO: renamed from: ej.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static enum a extends EnumC18336x {
    }

    /* JADX INFO: renamed from: ej.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static enum b extends EnumC18336x {
        @Override // p626ej.EnumC18336x
        /* JADX INFO: renamed from: g */
        public final boolean mo24449g() {
            return false;
        }
    }

    /* JADX INFO: renamed from: ej.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static enum c extends EnumC18336x {
        @Override // p626ej.EnumC18336x
        /* JADX INFO: renamed from: g */
        public final boolean mo24449g() {
            return false;
        }
    }

    /* JADX INFO: renamed from: ej.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public static enum d extends EnumC18336x {
        @Override // p626ej.EnumC18336x
        /* JADX INFO: renamed from: g */
        public final boolean mo24449g() {
            return false;
        }
    }

    static {
        EnumC18336x enumC18336x = new EnumC18336x("DOUBLE", 0, EnumC18337y.DOUBLE, 1);
        DOUBLE = enumC18336x;
        EnumC18336x enumC18336x2 = new EnumC18336x("FLOAT", 1, EnumC18337y.FLOAT, 5);
        FLOAT = enumC18336x2;
        EnumC18337y enumC18337y = EnumC18337y.LONG;
        EnumC18336x enumC18336x3 = new EnumC18336x("INT64", 2, enumC18337y, 0);
        INT64 = enumC18336x3;
        EnumC18336x enumC18336x4 = new EnumC18336x("UINT64", 3, enumC18337y, 0);
        UINT64 = enumC18336x4;
        EnumC18337y enumC18337y2 = EnumC18337y.INT;
        EnumC18336x enumC18336x5 = new EnumC18336x("INT32", 4, enumC18337y2, 0);
        INT32 = enumC18336x5;
        EnumC18336x enumC18336x6 = new EnumC18336x("FIXED64", 5, enumC18337y, 1);
        FIXED64 = enumC18336x6;
        EnumC18336x enumC18336x7 = new EnumC18336x("FIXED32", 6, enumC18337y2, 5);
        FIXED32 = enumC18336x7;
        EnumC18336x enumC18336x8 = new EnumC18336x("BOOL", 7, EnumC18337y.BOOLEAN, 0);
        BOOL = enumC18336x8;
        a aVar = new a("STRING", 8, EnumC18337y.STRING, 2);
        STRING = aVar;
        EnumC18337y enumC18337y3 = EnumC18337y.MESSAGE;
        b bVar = new b("GROUP", 9, enumC18337y3, 3);
        GROUP = bVar;
        c cVar = new c("MESSAGE", 10, enumC18337y3, 2);
        MESSAGE = cVar;
        d dVar = new d("BYTES", 11, EnumC18337y.BYTE_STRING, 2);
        BYTES = dVar;
        EnumC18336x enumC18336x9 = new EnumC18336x("UINT32", 12, enumC18337y2, 0);
        UINT32 = enumC18336x9;
        EnumC18336x enumC18336x10 = new EnumC18336x("ENUM", 13, EnumC18337y.ENUM, 0);
        ENUM = enumC18336x10;
        EnumC18336x enumC18336x11 = new EnumC18336x("SFIXED32", 14, enumC18337y2, 5);
        SFIXED32 = enumC18336x11;
        EnumC18336x enumC18336x12 = new EnumC18336x("SFIXED64", 15, enumC18337y, 1);
        SFIXED64 = enumC18336x12;
        EnumC18336x enumC18336x13 = new EnumC18336x("SINT32", 16, enumC18337y2, 0);
        SINT32 = enumC18336x13;
        EnumC18336x enumC18336x14 = new EnumC18336x("SINT64", 17, enumC18337y, 0);
        SINT64 = enumC18336x14;
        $VALUES = new EnumC18336x[]{enumC18336x, enumC18336x2, enumC18336x3, enumC18336x4, enumC18336x5, enumC18336x6, enumC18336x7, enumC18336x8, aVar, bVar, cVar, dVar, enumC18336x9, enumC18336x10, enumC18336x11, enumC18336x12, enumC18336x13, enumC18336x14};
    }

    public EnumC18336x(String str, int i10, EnumC18337y enumC18337y, int i11) {
        super(str, i10);
        this.javaType = enumC18337y;
        this.wireType = i11;
    }

    public static EnumC18336x valueOf(String str) {
        return (EnumC18336x) Enum.valueOf(EnumC18336x.class, str);
    }

    public static EnumC18336x[] values() {
        return (EnumC18336x[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC18337y m24447a() {
        return this.javaType;
    }

    /* JADX INFO: renamed from: e */
    public final int m24448e() {
        return this.wireType;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo24449g() {
        return !(this instanceof a);
    }
}
