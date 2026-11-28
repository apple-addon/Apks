package p164hd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {
    private static final /* synthetic */ J[] $VALUES;
    public static final J DEFAULT;
    public static final J FALSE;
    public static final J TRUE;

    static {
        J j10 = new J("TRUE", 0);
        TRUE = j10;
        J j11 = new J("FALSE", 1);
        FALSE = j11;
        J j12 = new J("DEFAULT", 2);
        DEFAULT = j12;
        $VALUES = new J[]{j10, j11, j12};
    }

    public J() {
        throw null;
    }

    public static J valueOf(String str) {
        return (J) Enum.valueOf(J.class, str);
    }

    public static J[] values() {
        return (J[]) $VALUES.clone();
    }
}
