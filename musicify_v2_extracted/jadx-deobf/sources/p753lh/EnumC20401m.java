package p753lh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lh.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC20401m {
    private static final /* synthetic */ EnumC20401m[] $VALUES;
    public static final EnumC20401m Async;
    public static final EnumC20401m BackgroundThread;
    public static final EnumC20401m MainThread;
    public static final EnumC20401m PostThread;

    static {
        EnumC20401m enumC20401m = new EnumC20401m("PostThread", 0);
        PostThread = enumC20401m;
        EnumC20401m enumC20401m2 = new EnumC20401m("MainThread", 1);
        MainThread = enumC20401m2;
        EnumC20401m enumC20401m3 = new EnumC20401m("BackgroundThread", 2);
        BackgroundThread = enumC20401m3;
        EnumC20401m enumC20401m4 = new EnumC20401m("Async", 3);
        Async = enumC20401m4;
        $VALUES = new EnumC20401m[]{enumC20401m, enumC20401m2, enumC20401m3, enumC20401m4};
    }

    public EnumC20401m() {
        throw null;
    }

    public static EnumC20401m valueOf(String str) {
        return (EnumC20401m) Enum.valueOf(EnumC20401m.class, str);
    }

    public static EnumC20401m[] values() {
        return (EnumC20401m[]) $VALUES.clone();
    }
}
