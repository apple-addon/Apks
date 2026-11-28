package S;

/* JADX INFO: renamed from: S.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2077l0 extends S.AbstractC2067h0 implements p291o1.B {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public S.t1 f18803Q;

    public C2077l0(S.t1 r1) {
            r0 = this;
            r0.<init>()
            r0.f18803Q = r1
            return
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r7, p252m1.Z r8, long r9) {
            r6 = this;
            S.t1 r0 = r6.f18778M
            O1.n r1 = r7.getLayoutDirection()
            int r0 = r0.c(r7, r1)
            S.t1 r1 = r6.f18777L
            O1.n r2 = r7.getLayoutDirection()
            int r1 = r1.c(r7, r2)
            int r0 = r0 - r1
            S.t1 r1 = r6.f18778M
            int r1 = r1.d(r7)
            S.t1 r2 = r6.f18777L
            int r2 = r2.d(r7)
            int r1 = r1 - r2
            S.t1 r2 = r6.f18778M
            O1.n r3 = r7.getLayoutDirection()
            int r2 = r2.b(r7, r3)
            S.t1 r3 = r6.f18777L
            O1.n r4 = r7.getLayoutDirection()
            int r3 = r3.b(r7, r4)
            int r2 = r2 - r3
            S.t1 r3 = r6.f18778M
            int r3 = r3.a(r7)
            S.t1 r6 = r6.f18777L
            int r6 = r6.a(r7)
            int r3 = r3 - r6
            int r2 = r2 + r0
            int r3 = r3 + r1
            int r6 = -r2
            int r4 = -r3
            long r4 = O1.b.i(r6, r4, r9)
            m1.y0 r6 = r8.z(r4)
            int r8 = r6.f65019a
            int r8 = r8 + r2
            int r8 = O1.b.g(r8, r9)
            int r2 = r6.f65020b
            int r2 = r2 + r3
            int r9 = O1.b.f(r2, r9)
            S.k0 r10 = new S.k0
            r10.<init>(r0, r1, r6)
            bi.y r6 = p042bi.y.f36259a
            m1.b0 r6 = r7.G0(r8, r9, r6, r10)
            return r6
    }

    @Override // S.AbstractC2067h0
    public final S.t1 r2(S.t1 r2) {
            r1 = this;
            S.t1 r1 = r1.f18803Q
            S.k1 r0 = new S.k1
            r0.<init>(r2, r1)
            return r0
    }

    @Override // S.AbstractC2067h0
    public final void s2() {
            r0 = this;
            super.s2()
            o1.E r0 = p291o1.C5571k.g(r0)
            r0.P()
            return
    }
}
