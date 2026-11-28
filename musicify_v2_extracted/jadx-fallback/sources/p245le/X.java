package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X extends p245le.T {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p245le.C5403h.a f64380c;

    public X(p245le.C5403h.a r2, Ve.l r3) {
            r1 = this;
            r0 = 4
            r1.<init>(r0, r3)
            r1.f64380c = r2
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
            java.util.HashMap r1 = r1.f64464k
            le.h$a r0 = r0.f64380c
            java.lang.Object r0 = r1.get(r0)
            le.J r0 = (p245le.J) r0
            if (r0 != 0) goto Le
            r0 = 0
            return r0
        Le:
            le.K r0 = r0.f64359a
            je.d[] r0 = r0.f64434b
            return r0
    }

    @Override // p245le.H
    public final boolean g(p245le.C5419y r1) {
            r0 = this;
            java.util.HashMap r1 = r1.f64464k
            le.h$a r0 = r0.f64380c
            java.lang.Object r0 = r1.get(r0)
            le.J r0 = (p245le.J) r0
            if (r0 == 0) goto Le
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    @Override // p245le.T
    public final void h(p245le.C5419y r3) throws android.os.RemoteException {
            r2 = this;
            java.util.HashMap r0 = r3.f64464k
            le.h$a r1 = r2.f64380c
            java.lang.Object r0 = r0.remove(r1)
            le.J r0 = (p245le.J) r0
            Ve.l r2 = r2.f64374b
            if (r0 == 0) goto L23
            le.L r1 = r0.f64360b
            le.m$a r1 = r1.f64362b
            le.n r1 = r1.f64439b
            ke.a$f r3 = r3.f64460g
            r1.accept(r3, r2)
            le.K r2 = r0.f64359a
            le.h r2 = r2.f64433a
            r3 = 0
            r2.f64424b = r3
            r2.f64425c = r3
            return
        L23:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.d(r3)
            return
    }
}
