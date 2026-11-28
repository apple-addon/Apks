package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends kotlin.jvm.internal.n implements p308oi.l<p506z0.S, p506z0.Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f67797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p312p1.H f67798b;

    public G(android.content.Context r1, p312p1.H r2) {
            r0 = this;
            r0.f67797a = r1
            r0.f67798b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final p506z0.Q invoke(p506z0.S r2) {
            r1 = this;
            z0.S r2 = (p506z0.S) r2
            android.content.Context r2 = r1.f67797a
            android.content.Context r0 = r2.getApplicationContext()
            p1.H r1 = r1.f67798b
            r0.registerComponentCallbacks(r1)
            p1.F r0 = new p1.F
            r0.<init>(r2, r1)
            return r0
    }
}
