package R3;

import C3.d0;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class V extends AbstractC1857g<Void> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC1871v f16700k;

    public V(InterfaceC1871v interfaceC1871v) {
        this.f16700k = interfaceC1871v;
    }

    public abstract void A(p509z3.M m10);

    public final void B() {
        y(null, this.f16700k);
    }

    public void C() {
        B();
    }

    @Override // R3.InterfaceC1871v
    public final C7059w b() {
        return this.f16700k.b();
    }

    @Override // R3.InterfaceC1871v
    public void i(C7059w c7059w) {
        this.f16700k.i(c7059w);
    }

    @Override // R3.InterfaceC1871v
    public final boolean k() {
        return this.f16700k.k();
    }

    @Override // R3.InterfaceC1871v
    public final p509z3.M l() {
        return this.f16700k.l();
    }

    @Override // R3.AbstractC1851a
    public final void r(F3.C c10) {
        this.f16748j = c10;
        this.f16747i = d0.p(null);
        C();
    }

    @Override // R3.AbstractC1857g
    public final InterfaceC1871v.b u(Void r10, InterfaceC1871v.b bVar) {
        return z(bVar);
    }

    @Override // R3.AbstractC1857g
    public final long v(Object obj, long j10) {
        return j10;
    }

    @Override // R3.AbstractC1857g
    public final int w(Void r10, int i10) {
        return i10;
    }

    @Override // R3.AbstractC1857g
    public final void x(Object obj, AbstractC1851a abstractC1851a, p509z3.M m10) {
        A(m10);
    }

    public InterfaceC1871v.b z(InterfaceC1871v.b bVar) {
        return bVar;
    }
}
