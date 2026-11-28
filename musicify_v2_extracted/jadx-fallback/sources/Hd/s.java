package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f6290a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Runnable f6291a;

        public a(java.lang.Runnable r1) {
                r0 = this;
                r0.<init>()
                r0.f6291a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                java.lang.Runnable r1 = r1.f6291a     // Catch: java.lang.Exception -> L6
                r1.run()     // Catch: java.lang.Exception -> L6
                return
            L6:
                java.lang.String r1 = "TRuntime."
                java.lang.String r0 = "Executor"
                java.lang.String r1 = r1.concat(r0)
                r0 = 6
                android.util.Log.isLoggable(r1, r0)
                return
        }
    }

    public s(java.util.concurrent.ExecutorService r1) {
            r0 = this;
            r0.<init>()
            r0.f6290a = r1
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r2) {
            r1 = this;
            Hd.s$a r0 = new Hd.s$a
            r0.<init>(r2)
            java.util.concurrent.ExecutorService r1 = r1.f6290a
            r1.execute(r0)
            return
    }
}
