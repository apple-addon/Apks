package p835qg;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qg.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC22827p implements Executor {
    private static final /* synthetic */ EnumC22827p[] $VALUES;

    @SuppressLint({"ThreadPoolCreation"})
    private static final Handler HANDLER;
    public static final EnumC22827p INSTANCE;

    static {
        EnumC22827p enumC22827p = new EnumC22827p("INSTANCE", 0);
        INSTANCE = enumC22827p;
        $VALUES = new EnumC22827p[]{enumC22827p};
        HANDLER = new Handler(Looper.getMainLooper());
    }

    public EnumC22827p() {
        throw null;
    }

    public static EnumC22827p valueOf(String str) {
        return (EnumC22827p) Enum.valueOf(EnumC22827p.class, str);
    }

    public static EnumC22827p[] values() {
        return (EnumC22827p[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        HANDLER.post(runnable);
    }
}
