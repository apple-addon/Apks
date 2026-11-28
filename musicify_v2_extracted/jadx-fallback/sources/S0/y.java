package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y extends O0.i.c implements p291o1.r, p291o1.InterfaceC5572k0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public V0.f0 f18963L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p004a1.j f18964M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p004a1.d f18965Q;

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L25
            boolean r2 = r5 instanceof S0.y
            if (r2 != 0) goto Lc
            goto L25
        Lc:
            V0.f0 r2 = r4.f18963L
            S0.y r5 = (S0.y) r5
            V0.f0 r3 = r5.f18963L
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L19
            return r1
        L19:
            a1.j r4 = r4.f18964M
            a1.j r5 = r5.f18964M
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L24
            return r1
        L24:
            return r0
        L25:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            V0.f0 r0 = r1.f18963L
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            a1.j r1 = r1.f18964M
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // p291o1.r
    public final void i(p291o1.H r8) {
            r7 = this;
            a1.d r0 = r7.f18965Q
            if (r0 != 0) goto L1a
            o1.q0 r0 = p291o1.C5571k.h(r7)
            V0.I r0 = r0.getGraphicsContext()
            a1.k r0 = r0.b()
            V0.f0 r1 = r7.f18963L
            a1.j r2 = r7.f18964M
            a1.d r0 = r0.c(r1, r2)
            r7.f18965Q = r0
        L1a:
            r1 = r0
            X0.a r7 = r8.f66522a
            long r3 = r7.c()
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            r2 = r8
            r1.g(r2, r3, r5, r6)
            r2.Z1()
            return
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
            r1 = this;
            r0 = 0
            r1.f18965Q = r0
            p291o1.C5583s.a(r1)
            return
    }
}
