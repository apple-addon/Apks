package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X implements W.W, p252m1.InterfaceC5440d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.H f24444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p252m1.N0 f24445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W.L f24446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.B<java.util.List<p252m1.Z>> f24447d;

    public X(W.H r1, p252m1.N0 r2) {
            r0 = this;
            r0.<init>()
            r0.f24444a = r1
            r0.f24445b = r2
            F7.f r1 = r1.f24403b
            java.lang.Object r1 = r1.invoke()
            W.L r1 = (W.L) r1
            r0.f24446c = r1
            F.C1104l.a()
            F.B r1 = new F.B
            r1.<init>()
            r0.f24447d = r1
            return
    }

    @Override // O1.c
    public final float A1(float r1) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            float r0 = r0.A1(r1)
            return r0
    }

    @Override // O1.c
    public final long B(float r1) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            long r0 = r0.B(r1)
            return r0
    }

    @Override // O1.c
    public final long C(long r1) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            long r0 = r0.C(r1)
            return r0
    }

    @Override // p252m1.InterfaceC5440d0
    public final p252m1.InterfaceC5436b0 G0(int r1, int r2, java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> r3, p308oi.l<? super m1.y0.a, kotlin.Unit> r4) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            m1.b0 r0 = r0.G0(r1, r2, r3, r4)
            return r0
    }

    @Override // O1.c
    public final float H0(long r1) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            float r0 = r0.H0(r1)
            return r0
    }

    @Override // O1.c
    public final float K(long r1) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            float r0 = r0.K(r1)
            return r0
    }

    @Override // O1.c
    public final long U(float r1) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            long r0 = r0.U(r1)
            return r0
    }

    @Override // O1.c
    public final long U1(long r1) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            long r0 = r0.U1(r1)
            return r0
    }

    public final java.util.List<p252m1.Z> b(int r5) {
            r4 = this;
            F.B<java.util.List<m1.Z>> r0 = r4.f24447d
            java.lang.Object r1 = r0.b(r5)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto Lb
            return r1
        Lb:
            W.L r1 = r4.f24446c
            java.lang.Object r2 = r1.f(r5)
            java.lang.Object r1 = r1.d(r5)
            W.H r3 = r4.f24444a
            oi.p r1 = r3.a(r2, r5, r1)
            m1.N0 r4 = r4.f24445b
            java.util.List r4 = r4.S(r2, r1)
            r0.i(r5, r4)
            return r4
    }

    @Override // p252m1.InterfaceC5440d0
    public final p252m1.InterfaceC5436b0 e2(int r1, int r2, java.util.Map r3, androidx.compose.ui.platform.a.C0347a.c r4, p308oi.l r5) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            m1.b0 r0 = r0.e2(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            float r0 = r0.getDensity()
            return r0
    }

    @Override // p252m1.InterfaceC5474v
    public final O1.n getLayoutDirection() {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            O1.n r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // p252m1.InterfaceC5474v
    public final boolean k0() {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            boolean r0 = r0.k0()
            return r0
    }

    @Override // O1.c
    public final float q1(int r1) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            float r0 = r0.q1(r1)
            return r0
    }

    @Override // O1.c
    public final float r1(float r1) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            float r0 = r0.r1(r1)
            return r0
    }

    @Override // O1.c
    public final int x0(float r1) {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            int r0 = r0.x0(r1)
            return r0
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            m1.N0 r0 = r0.f24445b
            float r0 = r0.y1()
            return r0
    }
}
