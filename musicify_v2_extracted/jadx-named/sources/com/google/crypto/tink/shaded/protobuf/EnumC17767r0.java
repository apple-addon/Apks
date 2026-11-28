package com.google.crypto.tink.shaded.protobuf;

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
/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class EnumC17767r0 {
    private static final /* synthetic */ EnumC17767r0[] $VALUES;
    public static final EnumC17767r0 BOOL;
    public static final EnumC17767r0 BYTES;
    public static final EnumC17767r0 DOUBLE;
    public static final EnumC17767r0 ENUM;
    public static final EnumC17767r0 FIXED32;
    public static final EnumC17767r0 FIXED64;
    public static final EnumC17767r0 FLOAT;
    public static final EnumC17767r0 GROUP;
    public static final EnumC17767r0 INT32;
    public static final EnumC17767r0 INT64;
    public static final EnumC17767r0 MESSAGE;
    public static final EnumC17767r0 SFIXED32;
    public static final EnumC17767r0 SFIXED64;
    public static final EnumC17767r0 SINT32;
    public static final EnumC17767r0 SINT64;
    public static final EnumC17767r0 STRING;
    public static final EnumC17767r0 UINT32;
    public static final EnumC17767r0 UINT64;
    private final EnumC17769s0 javaType;
    private final int wireType;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final enum a extends EnumC17767r0 {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r0$b */
    /* JADX INFO: compiled from: MusicApp */
    public final enum b extends EnumC17767r0 {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r0$c */
    /* JADX INFO: compiled from: MusicApp */
    public final enum c extends EnumC17767r0 {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r0$d */
    /* JADX INFO: compiled from: MusicApp */
    public final enum d extends EnumC17767r0 {
    }

    static {
        EnumC17767r0 enumC17767r0 = new EnumC17767r0("DOUBLE", 0, EnumC17769s0.DOUBLE, 1);
        DOUBLE = enumC17767r0;
        EnumC17767r0 enumC17767r1 = new EnumC17767r0("FLOAT", 1, EnumC17769s0.FLOAT, 5);
        FLOAT = enumC17767r1;
        EnumC17769s0 enumC17769s0 = EnumC17769s0.LONG;
        EnumC17767r0 enumC17767r2 = new EnumC17767r0("INT64", 2, enumC17769s0, 0);
        INT64 = enumC17767r2;
        EnumC17767r0 enumC17767r3 = new EnumC17767r0("UINT64", 3, enumC17769s0, 0);
        UINT64 = enumC17767r3;
        EnumC17769s0 enumC17769s1 = EnumC17769s0.INT;
        EnumC17767r0 enumC17767r4 = new EnumC17767r0("INT32", 4, enumC17769s1, 0);
        INT32 = enumC17767r4;
        EnumC17767r0 enumC17767r5 = new EnumC17767r0("FIXED64", 5, enumC17769s0, 1);
        FIXED64 = enumC17767r5;
        EnumC17767r0 enumC17767r6 = new EnumC17767r0("FIXED32", 6, enumC17769s1, 5);
        FIXED32 = enumC17767r6;
        EnumC17767r0 enumC17767r7 = new EnumC17767r0("BOOL", 7, EnumC17769s0.BOOLEAN, 0);
        BOOL = enumC17767r7;
        a aVar = new a("STRING", 8, EnumC17769s0.STRING, 2);
        STRING = aVar;
        EnumC17769s0 enumC17769s2 = EnumC17769s0.MESSAGE;
        b bVar = new b("GROUP", 9, enumC17769s2, 3);
        GROUP = bVar;
        c cVar = new c("MESSAGE", 10, enumC17769s2, 2);
        MESSAGE = cVar;
        d dVar = new d("BYTES", 11, EnumC17769s0.BYTE_STRING, 2);
        BYTES = dVar;
        EnumC17767r0 enumC17767r8 = new EnumC17767r0("UINT32", 12, enumC17769s1, 0);
        UINT32 = enumC17767r8;
        EnumC17767r0 enumC17767r9 = new EnumC17767r0("ENUM", 13, EnumC17769s0.ENUM, 0);
        ENUM = enumC17767r9;
        EnumC17767r0 enumC17767r10 = new EnumC17767r0("SFIXED32", 14, enumC17769s1, 5);
        SFIXED32 = enumC17767r10;
        EnumC17767r0 enumC17767r11 = new EnumC17767r0("SFIXED64", 15, enumC17769s0, 1);
        SFIXED64 = enumC17767r11;
        EnumC17767r0 enumC17767r12 = new EnumC17767r0("SINT32", 16, enumC17769s1, 0);
        SINT32 = enumC17767r12;
        EnumC17767r0 enumC17767r13 = new EnumC17767r0("SINT64", 17, enumC17769s0, 0);
        SINT64 = enumC17767r13;
        $VALUES = new EnumC17767r0[]{enumC17767r0, enumC17767r1, enumC17767r2, enumC17767r3, enumC17767r4, enumC17767r5, enumC17767r6, enumC17767r7, aVar, bVar, cVar, dVar, enumC17767r8, enumC17767r9, enumC17767r10, enumC17767r11, enumC17767r12, enumC17767r13};
    }

    public EnumC17767r0(String str, int i10, EnumC17769s0 enumC17769s0, int i11) {
        super(str, i10);
        this.javaType = enumC17769s0;
        this.wireType = i11;
    }

    public static EnumC17767r0 valueOf(String str) {
        return (EnumC17767r0) Enum.valueOf(EnumC17767r0.class, str);
    }

    public static EnumC17767r0[] values() {
        return (EnumC17767r0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC17769s0 m22984a() {
        return this.javaType;
    }
}
