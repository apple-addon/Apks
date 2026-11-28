package Kc;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: Kc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1627a implements ThreadFactory {

    /* JADX INFO: renamed from: Kc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC0094a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f10759a;

        public RunnableC0094a(Runnable runnable) {
            this.f10759a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(10);
            this.f10759a.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(new RunnableC0094a(runnable), "glide-active-resources");
    }
}
