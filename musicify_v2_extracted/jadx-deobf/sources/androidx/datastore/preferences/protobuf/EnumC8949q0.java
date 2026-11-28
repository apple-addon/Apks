package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class EnumC8949q0 {
    private static final /* synthetic */ EnumC8949q0[] $VALUES;
    public static final EnumC8949q0 BOOL;
    public static final EnumC8949q0 BYTES;
    public static final EnumC8949q0 DOUBLE;
    public static final EnumC8949q0 ENUM;
    public static final EnumC8949q0 FIXED32;
    public static final EnumC8949q0 FIXED64;
    public static final EnumC8949q0 FLOAT;
    public static final EnumC8949q0 GROUP;
    public static final EnumC8949q0 INT32;
    public static final EnumC8949q0 INT64;
    public static final EnumC8949q0 MESSAGE;
    public static final EnumC8949q0 SFIXED32;
    public static final EnumC8949q0 SFIXED64;
    public static final EnumC8949q0 SINT32;
    public static final EnumC8949q0 SINT64;
    public static final EnumC8949q0 STRING;
    public static final EnumC8949q0 UINT32;
    public static final EnumC8949q0 UINT64;
    private final EnumC8951r0 javaType;
    private final int wireType;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final enum a extends EnumC8949q0 {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q0$b */
    /* JADX INFO: compiled from: MusicApp */
    public final enum b extends EnumC8949q0 {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q0$c */
    /* JADX INFO: compiled from: MusicApp */
    public final enum c extends EnumC8949q0 {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q0$d */
    /* JADX INFO: compiled from: MusicApp */
    public final enum d extends EnumC8949q0 {
    }

    static {
        EnumC8949q0 enumC8949q0 = new EnumC8949q0("DOUBLE", 0, EnumC8951r0.DOUBLE, 1);
        DOUBLE = enumC8949q0;
        EnumC8949q0 enumC8949q1 = new EnumC8949q0("FLOAT", 1, EnumC8951r0.FLOAT, 5);
        FLOAT = enumC8949q1;
        EnumC8951r0 enumC8951r0 = EnumC8951r0.LONG;
        EnumC8949q0 enumC8949q2 = new EnumC8949q0("INT64", 2, enumC8951r0, 0);
        INT64 = enumC8949q2;
        EnumC8949q0 enumC8949q3 = new EnumC8949q0("UINT64", 3, enumC8951r0, 0);
        UINT64 = enumC8949q3;
        EnumC8951r0 enumC8951r1 = EnumC8951r0.INT;
        EnumC8949q0 enumC8949q4 = new EnumC8949q0("INT32", 4, enumC8951r1, 0);
        INT32 = enumC8949q4;
        EnumC8949q0 enumC8949q5 = new EnumC8949q0("FIXED64", 5, enumC8951r0, 1);
        FIXED64 = enumC8949q5;
        EnumC8949q0 enumC8949q6 = new EnumC8949q0("FIXED32", 6, enumC8951r1, 5);
        FIXED32 = enumC8949q6;
        EnumC8949q0 enumC8949q7 = new EnumC8949q0("BOOL", 7, EnumC8951r0.BOOLEAN, 0);
        BOOL = enumC8949q7;
        a aVar = new a("STRING", 8, EnumC8951r0.STRING, 2);
        STRING = aVar;
        EnumC8951r0 enumC8951r2 = EnumC8951r0.MESSAGE;
        b bVar = new b("GROUP", 9, enumC8951r2, 3);
        GROUP = bVar;
        c cVar = new c("MESSAGE", 10, enumC8951r2, 2);
        MESSAGE = cVar;
        d dVar = new d("BYTES", 11, EnumC8951r0.BYTE_STRING, 2);
        BYTES = dVar;
        EnumC8949q0 enumC8949q8 = new EnumC8949q0("UINT32", 12, enumC8951r1, 0);
        UINT32 = enumC8949q8;
        EnumC8949q0 enumC8949q9 = new EnumC8949q0("ENUM", 13, EnumC8951r0.ENUM, 0);
        ENUM = enumC8949q9;
        EnumC8949q0 enumC8949q10 = new EnumC8949q0("SFIXED32", 14, enumC8951r1, 5);
        SFIXED32 = enumC8949q10;
        EnumC8949q0 enumC8949q11 = new EnumC8949q0("SFIXED64", 15, enumC8951r0, 1);
        SFIXED64 = enumC8949q11;
        EnumC8949q0 enumC8949q12 = new EnumC8949q0("SINT32", 16, enumC8951r1, 0);
        SINT32 = enumC8949q12;
        EnumC8949q0 enumC8949q13 = new EnumC8949q0("SINT64", 17, enumC8951r0, 0);
        SINT64 = enumC8949q13;
        $VALUES = new EnumC8949q0[]{enumC8949q0, enumC8949q1, enumC8949q2, enumC8949q3, enumC8949q4, enumC8949q5, enumC8949q6, enumC8949q7, aVar, bVar, cVar, dVar, enumC8949q8, enumC8949q9, enumC8949q10, enumC8949q11, enumC8949q12, enumC8949q13};
    }

    public EnumC8949q0(String str, int i10, EnumC8951r0 enumC8951r0, int i11) {
        super(str, i10);
        this.javaType = enumC8951r0;
        this.wireType = i11;
    }

    public static EnumC8949q0 valueOf(String str) {
        return (EnumC8949q0) Enum.valueOf(EnumC8949q0.class, str);
    }

    public static EnumC8949q0[] values() {
        return (EnumC8949q0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC8951r0 m12052a() {
        return this.javaType;
    }

    /* JADX INFO: renamed from: e */
    public final int m12053e() {
        return this.wireType;
    }
}
