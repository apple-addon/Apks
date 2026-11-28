package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X2 extends Re.Z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f17674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17675g;

    public X2(Re.K2 r1, java.util.concurrent.atomic.AtomicReference r2) {
            r0 = this;
            r0.f17674f = r2
            r0.f17675g = r1
            java.lang.String r1 = "com.google.android.gms.measurement.internal.IUploadBatchesCallback"
            r0.<init>(r1)
            return
    }

    @Override // Re.InterfaceC1887a0
    public final void r1(Re.W3 r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r4.f17674f
            monitor-enter(r0)
            Re.K2 r1 = r4.f17675g     // Catch: java.lang.Throwable -> L26
            Re.m0 r1 = r1.j()     // Catch: java.lang.Throwable -> L26
            Re.o0 r1 = r1.f17987H     // Catch: java.lang.Throwable -> L26
            java.lang.String r2 = "[sgtm] Got upload batches from service. count"
            java.util.List<Re.R3> r3 = r5.f17669a     // Catch: java.lang.Throwable -> L26
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L26
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L26
            r1.a(r3, r2)     // Catch: java.lang.Throwable -> L26
            java.util.concurrent.atomic.AtomicReference r1 = r4.f17674f     // Catch: java.lang.Throwable -> L26
            r1.set(r5)     // Catch: java.lang.Throwable -> L26
            java.util.concurrent.atomic.AtomicReference r4 = r4.f17674f     // Catch: java.lang.Throwable -> L26
            r4.notifyAll()     // Catch: java.lang.Throwable -> L26
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            return
        L26:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            throw r4
    }
}
