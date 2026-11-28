package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p283ne.AbstractC5527b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ke.a.f f64337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p245le.C5396a f64338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p283ne.InterfaceC5534i f64339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.Set f64340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f64341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p245le.C5400e f64342f;

    public B(p245le.C5400e r1, ke.a.f r2, p245le.C5396a r3) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f64342f = r1
            r1 = 0
            r0.f64339c = r1
            r0.f64340d = r1
            r1 = 0
            r0.f64341e = r1
            r0.f64337a = r2
            r0.f64338b = r3
            return
    }

    @Override // p283ne.AbstractC5527b.c
    public final void a(p206je.C5155b r2) {
            r1 = this;
            le.A r0 = new le.A
            r0.<init>(r1, r2)
            le.e r1 = r1.f64342f
            Ge.f r1 = r1.f64403H
            r1.post(r0)
            return
    }

    public final void b(p206je.C5155b r2) {
            r1 = this;
            le.e r0 = r1.f64342f
            java.util.concurrent.ConcurrentHashMap r0 = r0.f64414k
            le.a r1 = r1.f64338b
            java.lang.Object r1 = r0.get(r1)
            le.y r1 = (p245le.C5419y) r1
            if (r1 == 0) goto L11
            r1.l(r2)
        L11:
            return
    }
}
