package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V2 extends Re.Y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f17658f;

    public V2(java.util.concurrent.atomic.AtomicReference r1) {
            r0 = this;
            r0.f17658f = r1
            java.lang.String r1 = "com.google.android.gms.measurement.internal.ITriggerUrisCallback"
            r0.<init>(r1)
            return
    }

    @Override // Re.V
    public final void H2(java.util.List<Re.O3> r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r2.f17658f
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference r1 = r2.f17658f     // Catch: java.lang.Throwable -> Lf
            r1.set(r3)     // Catch: java.lang.Throwable -> Lf
            java.util.concurrent.atomic.AtomicReference r2 = r2.f17658f     // Catch: java.lang.Throwable -> Lf
            r2.notifyAll()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }
}
