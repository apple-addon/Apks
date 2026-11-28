package Hd;

import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f6290a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f6291a;

        public a(Runnable runnable) {
            this.f6291a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f6291a.run();
            } catch (Exception unused) {
                Log.isLoggable("TRuntime.".concat("Executor"), 6);
            }
        }
    }

    public s(ExecutorService executorService) {
        this.f6290a = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f6290a.execute(new a(runnable));
    }
}
