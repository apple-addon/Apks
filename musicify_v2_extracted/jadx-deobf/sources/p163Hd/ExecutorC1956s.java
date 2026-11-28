package p163Hd;

import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: Hd.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ExecutorC1956s implements Executor {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f6344a;

    /* JADX INFO: renamed from: Hd.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Runnable f6345a;

        public a(Runnable runnable) {
            this.f6345a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f6345a.run();
            } catch (Exception unused) {
                Log.isLoggable("TRuntime.".concat("Executor"), 6);
            }
        }
    }

    public ExecutorC1956s(ExecutorService executorService) {
        this.f6344a = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f6344a.execute(new a(runnable));
    }
}
