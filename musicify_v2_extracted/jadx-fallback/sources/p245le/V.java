package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends p245le.T {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p245le.J f64376c;

    public V(p245le.J r2, Ve.l r3) {
            r1 = this;
            r0 = 3
            r1.<init>(r0, r3)
            r1.f64376c = r2
            return
    }

    @Override // p245le.Y
    public final /* bridge */ /* synthetic */ void c(p245le.r r1, boolean r2) {
            r0 = this;
            return
    }

    @Override // p245le.H
    public final p206je.C5157d[] f(p245le.C5419y r1) {
            r0 = this;
            le.J r0 = r0.f64376c
            le.K r0 = r0.f64359a
            je.d[] r0 = r0.f64434b
            return r0
    }

    @Override // p245le.H
    public final boolean g(p245le.C5419y r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p245le.T
    public final void h(p245le.C5419y r5) throws android.os.RemoteException {
            r4 = this;
            le.J r0 = r4.f64376c
            le.K r1 = r0.f64359a
            ke.a$f r2 = r5.f64460g
            Ve.l r4 = r4.f64374b
            le.m$a r3 = r1.f64361d
            le.n r3 = r3.f64438a
            r3.accept(r2, r4)
            le.h r4 = r1.f64433a
            le.h$a r4 = r4.f64425c
            if (r4 == 0) goto L1a
            java.util.HashMap r5 = r5.f64464k
            r5.put(r4, r0)
        L1a:
            return
    }
}
