package p183Ic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ic.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2365j {
    private static final /* synthetic */ EnumC2365j[] $VALUES;
    public static final EnumC2365j DISPLAY_P3;
    public static final EnumC2365j SRGB;

    static {
        EnumC2365j enumC2365j = new EnumC2365j("SRGB", 0);
        SRGB = enumC2365j;
        EnumC2365j enumC2365j2 = new EnumC2365j("DISPLAY_P3", 1);
        DISPLAY_P3 = enumC2365j2;
        $VALUES = new EnumC2365j[]{enumC2365j, enumC2365j2};
    }

    public EnumC2365j() {
        throw null;
    }

    public static EnumC2365j valueOf(String str) {
        return (EnumC2365j) Enum.valueOf(EnumC2365j.class, str);
    }

    public static EnumC2365j[] values() {
        return (EnumC2365j[]) $VALUES.clone();
    }
}
