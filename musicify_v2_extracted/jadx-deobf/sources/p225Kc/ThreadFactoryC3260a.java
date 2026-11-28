package p225Kc;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: Kc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC3260a implements ThreadFactory {

    /* JADX INFO: renamed from: Kc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f10881a;

        public a(Runnable runnable) {
            this.f10881a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(10);
            this.f10881a.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(new a(runnable), "glide-active-resources");
    }
}
