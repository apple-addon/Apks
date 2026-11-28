package T4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    private static final /* synthetic */ i0[] $VALUES;
    public static final i0 LAUNCH_INITIAL_REFRESH;
    public static final i0 SKIP_INITIAL_REFRESH;

    static {
        i0 i0Var = new i0("LAUNCH_INITIAL_REFRESH", 0);
        LAUNCH_INITIAL_REFRESH = i0Var;
        i0 i0Var2 = new i0("SKIP_INITIAL_REFRESH", 1);
        SKIP_INITIAL_REFRESH = i0Var2;
        $VALUES = new i0[]{i0Var, i0Var2};
    }

    public i0() {
        throw null;
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) $VALUES.clone();
    }
}
