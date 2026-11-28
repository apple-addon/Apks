package p624eh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: eh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18305b {
    private static final /* synthetic */ EnumC18305b[] $VALUES;
    public static final EnumC18305b AZTEC_LAYERS;
    public static final EnumC18305b CHARACTER_SET;
    public static final EnumC18305b CODE128_COMPACT;
    public static final EnumC18305b DATA_MATRIX_COMPACT;
    public static final EnumC18305b DATA_MATRIX_SHAPE;
    public static final EnumC18305b ERROR_CORRECTION;
    public static final EnumC18305b FORCE_C40;
    public static final EnumC18305b FORCE_CODE_SET;
    public static final EnumC18305b GS1_FORMAT;
    public static final EnumC18305b MARGIN;

    @Deprecated
    public static final EnumC18305b MAX_SIZE;

    @Deprecated
    public static final EnumC18305b MIN_SIZE;
    public static final EnumC18305b PDF417_AUTO_ECI;
    public static final EnumC18305b PDF417_COMPACT;
    public static final EnumC18305b PDF417_COMPACTION;
    public static final EnumC18305b PDF417_DIMENSIONS;
    public static final EnumC18305b QR_COMPACT;
    public static final EnumC18305b QR_MASK_PATTERN;
    public static final EnumC18305b QR_VERSION;

    static {
        EnumC18305b enumC18305b = new EnumC18305b("ERROR_CORRECTION", 0);
        ERROR_CORRECTION = enumC18305b;
        EnumC18305b enumC18305b2 = new EnumC18305b("CHARACTER_SET", 1);
        CHARACTER_SET = enumC18305b2;
        EnumC18305b enumC18305b3 = new EnumC18305b("DATA_MATRIX_SHAPE", 2);
        DATA_MATRIX_SHAPE = enumC18305b3;
        EnumC18305b enumC18305b4 = new EnumC18305b("DATA_MATRIX_COMPACT", 3);
        DATA_MATRIX_COMPACT = enumC18305b4;
        EnumC18305b enumC18305b5 = new EnumC18305b("MIN_SIZE", 4);
        MIN_SIZE = enumC18305b5;
        EnumC18305b enumC18305b6 = new EnumC18305b("MAX_SIZE", 5);
        MAX_SIZE = enumC18305b6;
        EnumC18305b enumC18305b7 = new EnumC18305b("MARGIN", 6);
        MARGIN = enumC18305b7;
        EnumC18305b enumC18305b8 = new EnumC18305b("PDF417_COMPACT", 7);
        PDF417_COMPACT = enumC18305b8;
        EnumC18305b enumC18305b9 = new EnumC18305b("PDF417_COMPACTION", 8);
        PDF417_COMPACTION = enumC18305b9;
        EnumC18305b enumC18305b10 = new EnumC18305b("PDF417_DIMENSIONS", 9);
        PDF417_DIMENSIONS = enumC18305b10;
        EnumC18305b enumC18305b11 = new EnumC18305b("PDF417_AUTO_ECI", 10);
        PDF417_AUTO_ECI = enumC18305b11;
        EnumC18305b enumC18305b12 = new EnumC18305b("AZTEC_LAYERS", 11);
        AZTEC_LAYERS = enumC18305b12;
        EnumC18305b enumC18305b13 = new EnumC18305b("QR_VERSION", 12);
        QR_VERSION = enumC18305b13;
        EnumC18305b enumC18305b14 = new EnumC18305b("QR_MASK_PATTERN", 13);
        QR_MASK_PATTERN = enumC18305b14;
        EnumC18305b enumC18305b15 = new EnumC18305b("QR_COMPACT", 14);
        QR_COMPACT = enumC18305b15;
        EnumC18305b enumC18305b16 = new EnumC18305b("GS1_FORMAT", 15);
        GS1_FORMAT = enumC18305b16;
        EnumC18305b enumC18305b17 = new EnumC18305b("FORCE_CODE_SET", 16);
        FORCE_CODE_SET = enumC18305b17;
        EnumC18305b enumC18305b18 = new EnumC18305b("FORCE_C40", 17);
        FORCE_C40 = enumC18305b18;
        EnumC18305b enumC18305b19 = new EnumC18305b("CODE128_COMPACT", 18);
        CODE128_COMPACT = enumC18305b19;
        $VALUES = new EnumC18305b[]{enumC18305b, enumC18305b2, enumC18305b3, enumC18305b4, enumC18305b5, enumC18305b6, enumC18305b7, enumC18305b8, enumC18305b9, enumC18305b10, enumC18305b11, enumC18305b12, enumC18305b13, enumC18305b14, enumC18305b15, enumC18305b16, enumC18305b17, enumC18305b18, enumC18305b19};
    }

    public EnumC18305b() {
        throw null;
    }

    public static EnumC18305b valueOf(String str) {
        return (EnumC18305b) Enum.valueOf(EnumC18305b.class, str);
    }

    public static EnumC18305b[] values() {
        return (EnumC18305b[]) $VALUES.clone();
    }
}
