package p345qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Pg.b {
    @Override // Pg.b
    public final java.lang.Object get() {
            r4 = this;
            pg.p<java.util.concurrent.ScheduledExecutorService> r4 = com.google.firebase.concurrent.ExecutorsRegistrar.f55546a
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
            int r4 = r4.availableProcessors()
            r0 = 2
            int r4 = java.lang.Math.max(r0, r4)
            android.os.StrictMode$ThreadPolicy$Builder r0 = new android.os.StrictMode$ThreadPolicy$Builder
            r0.<init>()
            android.os.StrictMode$ThreadPolicy$Builder r0 = r0.detectAll()
            android.os.StrictMode$ThreadPolicy$Builder r0 = r0.penaltyLog()
            android.os.StrictMode$ThreadPolicy r0 = r0.build()
            qg.a r1 = new qg.a
            java.lang.String r2 = "Firebase Lite"
            r3 = 0
            r1.<init>(r2, r3, r0)
            java.util.concurrent.ExecutorService r4 = java.util.concurrent.Executors.newFixedThreadPool(r4, r1)
            qg.i r0 = new qg.i
            pg.p<java.util.concurrent.ScheduledExecutorService> r1 = com.google.firebase.concurrent.ExecutorsRegistrar.f55549d
            java.lang.Object r1 = r1.get()
            java.util.concurrent.ScheduledExecutorService r1 = (java.util.concurrent.ScheduledExecutorService) r1
            r0.<init>(r4, r1)
            return r0
    }
}
