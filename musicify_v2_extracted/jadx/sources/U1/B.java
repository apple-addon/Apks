package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {
    private static final /* synthetic */ B[] $VALUES;
    public static final B BOUNDS;
    public static final B NONE;

    static {
        B b10 = new B("NONE", 0);
        NONE = b10;
        B b11 = new B("BOUNDS", 1);
        BOUNDS = b11;
        $VALUES = new B[]{b10, b11};
    }

    public B() {
        throw null;
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) $VALUES.clone();
    }
}
