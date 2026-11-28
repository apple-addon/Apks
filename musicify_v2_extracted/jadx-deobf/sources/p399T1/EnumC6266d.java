package p399T1;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: T1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6266d implements Executor {
    private static final /* synthetic */ EnumC6266d[] $VALUES;
    public static final EnumC6266d INSTANCE;

    static {
        EnumC6266d enumC6266d = new EnumC6266d("INSTANCE", 0);
        INSTANCE = enumC6266d;
        $VALUES = new EnumC6266d[]{enumC6266d};
    }

    public EnumC6266d() {
        throw null;
    }

    public static EnumC6266d valueOf(String str) {
        return (EnumC6266d) Enum.valueOf(EnumC6266d.class, str);
    }

    public static EnumC6266d[] values() {
        return (EnumC6266d[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
