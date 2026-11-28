package p875t2;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: t2.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC23261n implements ThreadFactory {

    /* JADX INFO: renamed from: t2.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Thread {

        /* JADX INFO: renamed from: a */
        public final int f77600a;

        public a(Runnable runnable) {
            super(runnable, "fonts-androidx");
            this.f77600a = 10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(this.f77600a);
            super.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new a(runnable);
    }
}
