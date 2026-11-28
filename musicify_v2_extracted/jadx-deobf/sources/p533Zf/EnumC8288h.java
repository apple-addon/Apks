package p533Zf;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Zf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC8288h implements Executor {
    private static final /* synthetic */ EnumC8288h[] $VALUES;
    public static final EnumC8288h INSTANCE;

    static {
        EnumC8288h enumC8288h = new EnumC8288h("INSTANCE", 0);
        INSTANCE = enumC8288h;
        $VALUES = new EnumC8288h[]{enumC8288h};
    }

    public EnumC8288h() {
        throw null;
    }

    public static EnumC8288h valueOf(String str) {
        return (EnumC8288h) Enum.valueOf(EnumC8288h.class, str);
    }

    public static EnumC8288h[] values() {
        return (EnumC8288h[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
