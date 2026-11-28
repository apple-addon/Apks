package p233l0;

/* JADX INFO: renamed from: l0.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5312w0 extends O0.i.c implements p312p1.Q0, p291o1.InterfaceC5565h, p291o1.InterfaceC5584t {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p233l0.A0 f63385L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p024b0.U0 f63386M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p311p0.p0 f63387Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p506z0.C0 f63388T;

    public C5312w0(p233l0.A0 r1, p024b0.U0 r2, p311p0.p0 r3) {
            r0 = this;
            r0.<init>()
            r0.f63385L = r1
            r0.f63386M = r2
            r0.f63387Q = r3
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.f63388T = r1
            return
    }

    @Override // O0.i.c
    public final void j2() {
            r2 = this;
            l0.A0 r0 = r2.f63385L
            l0.w0 r1 = r0.f62992a
            if (r1 != 0) goto L7
            goto Lc
        L7:
            java.lang.String r1 = "Expected textInputModifierNode to be null"
            R.d.c(r1)
        Lc:
            r0.f62992a = r2
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r1 = this;
            l0.A0 r0 = r1.f63385L
            r0.j(r1)
            return
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(p291o1.AbstractC5558d0 r1) {
            r0 = this;
            z0.C0 r0 = r0.f63388T
            r0.setValue(r1)
            return
    }

    public final p312p1.InterfaceC5645a1 r2() {
            r1 = this;
            z0.E1 r0 = p312p1.C5675o0.f67973p
            java.lang.Object r1 = p291o1.C5567i.a(r1, r0)
            p1.a1 r1 = (p312p1.InterfaceC5645a1) r1
            return r1
    }
}
