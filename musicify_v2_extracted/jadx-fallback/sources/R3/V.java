package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class V extends R3.AbstractC1857g<java.lang.Void> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final R3.InterfaceC1871v f16700k;

    public V(R3.InterfaceC1871v r1) {
            r0 = this;
            r0.<init>()
            r0.f16700k = r1
            return
    }

    public abstract void A(p509z3.M r1);

    public final void B() {
            r2 = this;
            r0 = 0
            R3.v r1 = r2.f16700k
            r2.y(r0, r1)
            return
    }

    public void C() {
            r0 = this;
            r0.B()
            return
    }

    @Override // R3.InterfaceC1871v
    public final p509z3.C7059w b() {
            r0 = this;
            R3.v r0 = r0.f16700k
            z3.w r0 = r0.b()
            return r0
    }

    @Override // R3.InterfaceC1871v
    public void i(p509z3.C7059w r1) {
            r0 = this;
            R3.v r0 = r0.f16700k
            r0.i(r1)
            return
    }

    @Override // R3.InterfaceC1871v
    public final boolean k() {
            r0 = this;
            R3.v r0 = r0.f16700k
            boolean r0 = r0.k()
            return r0
    }

    @Override // R3.InterfaceC1871v
    public final p509z3.M l() {
            r0 = this;
            R3.v r0 = r0.f16700k
            z3.M r0 = r0.l()
            return r0
    }

    @Override // R3.AbstractC1851a
    public final void r(F3.C r1) {
            r0 = this;
            r0.f16748j = r1
            r1 = 0
            android.os.Handler r1 = C3.d0.p(r1)
            r0.f16747i = r1
            r0.C()
            return
    }

    @Override // R3.AbstractC1857g
    public final R3.InterfaceC1871v.b u(java.lang.Void r1, R3.InterfaceC1871v.b r2) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            R3.v$b r0 = r0.z(r2)
            return r0
    }

    @Override // R3.AbstractC1857g
    public final long v(java.lang.Object r1, long r2) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            return r2
    }

    @Override // R3.AbstractC1857g
    public final int w(java.lang.Void r1, int r2) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            return r2
    }

    @Override // R3.AbstractC1857g
    public final void x(java.lang.Object r1, R3.AbstractC1851a r2, p509z3.M r3) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            r0.A(r3)
            return
    }

    public R3.InterfaceC1871v.b z(R3.InterfaceC1871v.b r1) {
            r0 = this;
            return r1
    }
}
