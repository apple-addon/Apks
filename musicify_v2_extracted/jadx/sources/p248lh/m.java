package p248lh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {
    private static final /* synthetic */ m[] $VALUES;
    public static final m Async;
    public static final m BackgroundThread;
    public static final m MainThread;
    public static final m PostThread;

    static {
        m mVar = new m("PostThread", 0);
        PostThread = mVar;
        m mVar2 = new m("MainThread", 1);
        MainThread = mVar2;
        m mVar3 = new m("BackgroundThread", 2);
        BackgroundThread = mVar3;
        m mVar4 = new m("Async", 3);
        Async = mVar4;
        $VALUES = new m[]{mVar, mVar2, mVar3, mVar4};
    }

    public m() {
        throw null;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }
}
