package p345qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Pg.b {
    @Override // Pg.b
    public final java.lang.Object get() {
            r3 = this;
            pg.p<java.util.concurrent.ScheduledExecutorService> r3 = com.google.firebase.concurrent.ExecutorsRegistrar.f55546a
            android.os.StrictMode$ThreadPolicy$Builder r3 = new android.os.StrictMode$ThreadPolicy$Builder
            r3.<init>()
            android.os.StrictMode$ThreadPolicy$Builder r3 = r3.detectNetwork()
            r3.detectResourceMismatches()
            r3.detectUnbufferedIo()
            android.os.StrictMode$ThreadPolicy$Builder r3 = r3.penaltyLog()
            android.os.StrictMode$ThreadPolicy r3 = r3.build()
            qg.a r0 = new qg.a
            java.lang.String r1 = "Firebase Background"
            r2 = 10
            r0.<init>(r1, r2, r3)
            r3 = 4
            java.util.concurrent.ExecutorService r3 = java.util.concurrent.Executors.newFixedThreadPool(r3, r0)
            qg.i r0 = new qg.i
            pg.p<java.util.concurrent.ScheduledExecutorService> r1 = com.google.firebase.concurrent.ExecutorsRegistrar.f55549d
            java.lang.Object r1 = r1.get()
            java.util.concurrent.ScheduledExecutorService r1 = (java.util.concurrent.ScheduledExecutorService) r1
            r0.<init>(r3, r1)
            return r0
    }
}
