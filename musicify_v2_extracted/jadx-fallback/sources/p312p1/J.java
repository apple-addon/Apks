package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends kotlin.jvm.internal.n implements p308oi.l<p506z0.S, p506z0.Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f67808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p312p1.K f67809b;

    public J(android.content.Context r1, p312p1.K r2) {
            r0 = this;
            r0.f67808a = r1
            r0.f67809b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final p506z0.Q invoke(p506z0.S r2) {
            r1 = this;
            z0.S r2 = (p506z0.S) r2
            android.content.Context r2 = r1.f67808a
            android.content.Context r0 = r2.getApplicationContext()
            p1.K r1 = r1.f67809b
            r0.registerComponentCallbacks(r1)
            p1.I r0 = new p1.I
            r0.<init>(r2, r1)
            return r0
    }
}
