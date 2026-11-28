package p402T4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: T4.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6324i0 {
    private static final /* synthetic */ EnumC6324i0[] $VALUES;
    public static final EnumC6324i0 LAUNCH_INITIAL_REFRESH;
    public static final EnumC6324i0 SKIP_INITIAL_REFRESH;

    static {
        EnumC6324i0 enumC6324i0 = new EnumC6324i0("LAUNCH_INITIAL_REFRESH", 0);
        LAUNCH_INITIAL_REFRESH = enumC6324i0;
        EnumC6324i0 enumC6324i1 = new EnumC6324i0("SKIP_INITIAL_REFRESH", 1);
        SKIP_INITIAL_REFRESH = enumC6324i1;
        $VALUES = new EnumC6324i0[]{enumC6324i0, enumC6324i1};
    }

    public EnumC6324i0() {
        throw null;
    }

    public static EnumC6324i0 valueOf(String str) {
        return (EnumC6324i0) Enum.valueOf(EnumC6324i0.class, str);
    }

    public static EnumC6324i0[] values() {
        return (EnumC6324i0[]) $VALUES.clone();
    }
}
