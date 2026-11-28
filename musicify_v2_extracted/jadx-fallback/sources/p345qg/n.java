package p345qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Pg.b {
    @Override // Pg.b
    public final java.lang.Object get() {
            r3 = this;
            pg.p<java.util.concurrent.ScheduledExecutorService> r3 = com.google.firebase.concurrent.ExecutorsRegistrar.f55546a
            qg.a r3 = new qg.a
            r0 = 0
            java.lang.String r1 = "Firebase Scheduler"
            r2 = 0
            r3.<init>(r1, r2, r0)
            java.util.concurrent.ScheduledExecutorService r3 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(r3)
            return r3
    }
}
