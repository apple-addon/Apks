package p109ej;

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
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class x {
    private static final /* synthetic */ x[] $VALUES;
    public static final x BOOL;
    public static final x BYTES;
    public static final x DOUBLE;
    public static final x ENUM;
    public static final x FIXED32;
    public static final x FIXED64;
    public static final x FLOAT;
    public static final x GROUP;
    public static final x INT32;
    public static final x INT64;
    public static final x MESSAGE;
    public static final x SFIXED32;
    public static final x SFIXED64;
    public static final x SINT32;
    public static final x SINT64;
    public static final x STRING;
    public static final x UINT32;
    public static final x UINT64;
    private final y javaType;
    private final int wireType;

    /* JADX INFO: compiled from: MusicApp */
    public static enum a extends x {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static enum b extends x {
        @Override // p109ej.x
        public final boolean g() {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static enum c extends x {
        @Override // p109ej.x
        public final boolean g() {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static enum d extends x {
        @Override // p109ej.x
        public final boolean g() {
            return false;
        }
    }

    static {
        x xVar = new x("DOUBLE", 0, y.DOUBLE, 1);
        DOUBLE = xVar;
        x xVar2 = new x("FLOAT", 1, y.FLOAT, 5);
        FLOAT = xVar2;
        y yVar = y.LONG;
        x xVar3 = new x("INT64", 2, yVar, 0);
        INT64 = xVar3;
        x xVar4 = new x("UINT64", 3, yVar, 0);
        UINT64 = xVar4;
        y yVar2 = y.INT;
        x xVar5 = new x("INT32", 4, yVar2, 0);
        INT32 = xVar5;
        x xVar6 = new x("FIXED64", 5, yVar, 1);
        FIXED64 = xVar6;
        x xVar7 = new x("FIXED32", 6, yVar2, 5);
        FIXED32 = xVar7;
        x xVar8 = new x("BOOL", 7, y.BOOLEAN, 0);
        BOOL = xVar8;
        a aVar = new a("STRING", 8, y.STRING, 2);
        STRING = aVar;
        y yVar3 = y.MESSAGE;
        b bVar = new b("GROUP", 9, yVar3, 3);
        GROUP = bVar;
        c cVar = new c("MESSAGE", 10, yVar3, 2);
        MESSAGE = cVar;
        d dVar = new d("BYTES", 11, y.BYTE_STRING, 2);
        BYTES = dVar;
        x xVar9 = new x("UINT32", 12, yVar2, 0);
        UINT32 = xVar9;
        x xVar10 = new x("ENUM", 13, y.ENUM, 0);
        ENUM = xVar10;
        x xVar11 = new x("SFIXED32", 14, yVar2, 5);
        SFIXED32 = xVar11;
        x xVar12 = new x("SFIXED64", 15, yVar, 1);
        SFIXED64 = xVar12;
        x xVar13 = new x("SINT32", 16, yVar2, 0);
        SINT32 = xVar13;
        x xVar14 = new x("SINT64", 17, yVar, 0);
        SINT64 = xVar14;
        $VALUES = new x[]{xVar, xVar2, xVar3, xVar4, xVar5, xVar6, xVar7, xVar8, aVar, bVar, cVar, dVar, xVar9, xVar10, xVar11, xVar12, xVar13, xVar14};
    }

    public x(String str, int i10, y yVar, int i11) {
        super(str, i10);
        this.javaType = yVar;
        this.wireType = i11;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }

    public final y a() {
        return this.javaType;
    }

    public final int e() {
        return this.wireType;
    }

    public boolean g() {
        return !(this instanceof a);
    }
}
