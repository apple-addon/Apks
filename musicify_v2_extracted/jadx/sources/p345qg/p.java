package p345qg;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements Executor {
    private static final /* synthetic */ p[] $VALUES;

    @SuppressLint({"ThreadPoolCreation"})
    private static final Handler HANDLER;
    public static final p INSTANCE;

    static {
        p pVar = new p("INSTANCE", 0);
        INSTANCE = pVar;
        $VALUES = new p[]{pVar};
        HANDLER = new Handler(Looper.getMainLooper());
    }

    public p() {
        throw null;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        HANDLER.post(runnable);
    }
}
