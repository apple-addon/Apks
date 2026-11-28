package p402T4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: T4.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6356y0 {
    private static final /* synthetic */ EnumC6356y0[] $VALUES;
    public static final EnumC6356y0 FULLY_COMPLETE;
    public static final EnumC6356y0 SOURCE_COMPLETE;

    static {
        EnumC6356y0 enumC6356y0 = new EnumC6356y0("FULLY_COMPLETE", 0);
        FULLY_COMPLETE = enumC6356y0;
        EnumC6356y0 enumC6356y1 = new EnumC6356y0("SOURCE_COMPLETE", 1);
        SOURCE_COMPLETE = enumC6356y1;
        $VALUES = new EnumC6356y0[]{enumC6356y0, enumC6356y1};
    }

    public EnumC6356y0() {
        throw null;
    }

    public static EnumC6356y0 valueOf(String str) {
        return (EnumC6356y0) Enum.valueOf(EnumC6356y0.class, str);
    }

    public static EnumC6356y0[] values() {
        return (EnumC6356y0[]) $VALUES.clone();
    }
}
