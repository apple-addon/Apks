package p183Ic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ic.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2357b {
    private static final /* synthetic */ EnumC2357b[] $VALUES;
    public static final EnumC2357b DEFAULT;
    public static final EnumC2357b PREFER_ARGB_8888;
    public static final EnumC2357b PREFER_RGB_565;

    static {
        EnumC2357b enumC2357b = new EnumC2357b("PREFER_ARGB_8888", 0);
        PREFER_ARGB_8888 = enumC2357b;
        EnumC2357b enumC2357b2 = new EnumC2357b("PREFER_RGB_565", 1);
        PREFER_RGB_565 = enumC2357b2;
        $VALUES = new EnumC2357b[]{enumC2357b, enumC2357b2};
        DEFAULT = enumC2357b;
    }

    public EnumC2357b() {
        throw null;
    }

    public static EnumC2357b valueOf(String str) {
        return (EnumC2357b) Enum.valueOf(EnumC2357b.class, str);
    }

    public static EnumC2357b[] values() {
        return (EnumC2357b[]) $VALUES.clone();
    }
}
