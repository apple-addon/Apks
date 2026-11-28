package androidx.glance.appwidget.protobuf;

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
/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class EnumC9113r0 {
    private static final /* synthetic */ EnumC9113r0[] $VALUES;
    public static final EnumC9113r0 BOOL;
    public static final EnumC9113r0 BYTES;
    public static final EnumC9113r0 DOUBLE;
    public static final EnumC9113r0 ENUM;
    public static final EnumC9113r0 FIXED32;
    public static final EnumC9113r0 FIXED64;
    public static final EnumC9113r0 FLOAT;
    public static final EnumC9113r0 GROUP;
    public static final EnumC9113r0 INT32;
    public static final EnumC9113r0 INT64;
    public static final EnumC9113r0 MESSAGE;
    public static final EnumC9113r0 SFIXED32;
    public static final EnumC9113r0 SFIXED64;
    public static final EnumC9113r0 SINT32;
    public static final EnumC9113r0 SINT64;
    public static final EnumC9113r0 STRING;
    public static final EnumC9113r0 UINT32;
    public static final EnumC9113r0 UINT64;
    private final EnumC9115s0 javaType;
    private final int wireType;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final enum a extends EnumC9113r0 {
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.r0$b */
    /* JADX INFO: compiled from: MusicApp */
    public final enum b extends EnumC9113r0 {
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.r0$c */
    /* JADX INFO: compiled from: MusicApp */
    public final enum c extends EnumC9113r0 {
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.r0$d */
    /* JADX INFO: compiled from: MusicApp */
    public final enum d extends EnumC9113r0 {
    }

    static {
        EnumC9113r0 enumC9113r0 = new EnumC9113r0("DOUBLE", 0, EnumC9115s0.DOUBLE, 1);
        DOUBLE = enumC9113r0;
        EnumC9113r0 enumC9113r1 = new EnumC9113r0("FLOAT", 1, EnumC9115s0.FLOAT, 5);
        FLOAT = enumC9113r1;
        EnumC9115s0 enumC9115s0 = EnumC9115s0.LONG;
        EnumC9113r0 enumC9113r2 = new EnumC9113r0("INT64", 2, enumC9115s0, 0);
        INT64 = enumC9113r2;
        EnumC9113r0 enumC9113r3 = new EnumC9113r0("UINT64", 3, enumC9115s0, 0);
        UINT64 = enumC9113r3;
        EnumC9115s0 enumC9115s1 = EnumC9115s0.INT;
        EnumC9113r0 enumC9113r4 = new EnumC9113r0("INT32", 4, enumC9115s1, 0);
        INT32 = enumC9113r4;
        EnumC9113r0 enumC9113r5 = new EnumC9113r0("FIXED64", 5, enumC9115s0, 1);
        FIXED64 = enumC9113r5;
        EnumC9113r0 enumC9113r6 = new EnumC9113r0("FIXED32", 6, enumC9115s1, 5);
        FIXED32 = enumC9113r6;
        EnumC9113r0 enumC9113r7 = new EnumC9113r0("BOOL", 7, EnumC9115s0.BOOLEAN, 0);
        BOOL = enumC9113r7;
        a aVar = new a("STRING", 8, EnumC9115s0.STRING, 2);
        STRING = aVar;
        EnumC9115s0 enumC9115s2 = EnumC9115s0.MESSAGE;
        b bVar = new b("GROUP", 9, enumC9115s2, 3);
        GROUP = bVar;
        c cVar = new c("MESSAGE", 10, enumC9115s2, 2);
        MESSAGE = cVar;
        d dVar = new d("BYTES", 11, EnumC9115s0.BYTE_STRING, 2);
        BYTES = dVar;
        EnumC9113r0 enumC9113r8 = new EnumC9113r0("UINT32", 12, enumC9115s1, 0);
        UINT32 = enumC9113r8;
        EnumC9113r0 enumC9113r9 = new EnumC9113r0("ENUM", 13, EnumC9115s0.ENUM, 0);
        ENUM = enumC9113r9;
        EnumC9113r0 enumC9113r10 = new EnumC9113r0("SFIXED32", 14, enumC9115s1, 5);
        SFIXED32 = enumC9113r10;
        EnumC9113r0 enumC9113r11 = new EnumC9113r0("SFIXED64", 15, enumC9115s0, 1);
        SFIXED64 = enumC9113r11;
        EnumC9113r0 enumC9113r12 = new EnumC9113r0("SINT32", 16, enumC9115s1, 0);
        SINT32 = enumC9113r12;
        EnumC9113r0 enumC9113r13 = new EnumC9113r0("SINT64", 17, enumC9115s0, 0);
        SINT64 = enumC9113r13;
        $VALUES = new EnumC9113r0[]{enumC9113r0, enumC9113r1, enumC9113r2, enumC9113r3, enumC9113r4, enumC9113r5, enumC9113r6, enumC9113r7, aVar, bVar, cVar, dVar, enumC9113r8, enumC9113r9, enumC9113r10, enumC9113r11, enumC9113r12, enumC9113r13};
    }

    public EnumC9113r0(String str, int i10, EnumC9115s0 enumC9115s0, int i11) {
        super(str, i10);
        this.javaType = enumC9115s0;
        this.wireType = i11;
    }

    public static EnumC9113r0 valueOf(String str) {
        return (EnumC9113r0) Enum.valueOf(EnumC9113r0.class, str);
    }

    public static EnumC9113r0[] values() {
        return (EnumC9113r0[]) $VALUES.clone();
    }
}
