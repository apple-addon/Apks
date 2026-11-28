package T4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {
    private static final /* synthetic */ D[] $VALUES;
    public static final D APPEND;
    public static final D PREPEND;
    public static final D REFRESH;

    static {
        D d10 = new D("REFRESH", 0);
        REFRESH = d10;
        D d11 = new D("PREPEND", 1);
        PREPEND = d11;
        D d12 = new D("APPEND", 2);
        APPEND = d12;
        $VALUES = new D[]{d10, d11, d12};
    }

    public D() {
        throw null;
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) $VALUES.clone();
    }
}
