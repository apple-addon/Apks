package Kc;

/* JADX INFO: renamed from: Kc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1627a implements java.util.concurrent.ThreadFactory {

    /* JADX INFO: renamed from: Kc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC0094a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Runnable f10759a;

        public RunnableC0094a(java.lang.Runnable r1) {
                r0 = this;
                r0.<init>()
                r0.f10759a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                r0 = 10
                android.os.Process.setThreadPriority(r0)
                java.lang.Runnable r1 = r1.f10759a
                r1.run()
                return
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r2) {
            r1 = this;
            java.lang.Thread r1 = new java.lang.Thread
            Kc.a$a r0 = new Kc.a$a
            r0.<init>(r2)
            java.lang.String r2 = "glide-active-resources"
            r1.<init>(r0, r2)
            return r1
    }
}
