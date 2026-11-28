package T4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {
    private static final /* synthetic */ y0[] $VALUES;
    public static final y0 FULLY_COMPLETE;
    public static final y0 SOURCE_COMPLETE;

    static {
        y0 y0Var = new y0("FULLY_COMPLETE", 0);
        FULLY_COMPLETE = y0Var;
        y0 y0Var2 = new y0("SOURCE_COMPLETE", 1);
        SOURCE_COMPLETE = y0Var2;
        $VALUES = new y0[]{y0Var, y0Var2};
    }

    public y0() {
        throw null;
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) $VALUES.clone();
    }
}
