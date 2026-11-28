package p345qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements Pg.b {
    @Override // Pg.b
    public final java.lang.Object get() {
            r3 = this;
            pg.p<java.util.concurrent.ScheduledExecutorService> r3 = com.google.firebase.concurrent.ExecutorsRegistrar.f55546a
            qg.a r3 = new qg.a
            r0 = 0
            java.lang.String r1 = "Firebase Blocking"
            r2 = 11
            r3.<init>(r1, r2, r0)
            java.util.concurrent.ExecutorService r3 = java.util.concurrent.Executors.newCachedThreadPool(r3)
            qg.i r0 = new qg.i
            pg.p<java.util.concurrent.ScheduledExecutorService> r1 = com.google.firebase.concurrent.ExecutorsRegistrar.f55549d
            java.lang.Object r1 = r1.get()
            java.util.concurrent.ScheduledExecutorService r1 = (java.util.concurrent.ScheduledExecutorService) r1
            r0.<init>(r3, r1)
            return r0
    }
}
