package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class N extends p291o1.L implements p252m1.Z {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p291o1.AbstractC5558d0 f66571M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f66572Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.util.LinkedHashMap f66573T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p252m1.Y f66574U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p252m1.InterfaceC5436b0 f66575V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final F.G<p252m1.AbstractC5433a> f66576W;

    public N(p291o1.AbstractC5558d0 r3) {
            r2 = this;
            r2.<init>()
            r2.f66571M = r3
            r0 = 0
            r2.f66572Q = r0
            m1.Y r3 = new m1.Y
            r3.<init>(r2)
            r2.f66574U = r3
            F.G r3 = F.O.a()
            r2.f66576W = r3
            return
    }

    public static final void S0(p291o1.N r6, p252m1.InterfaceC5436b0 r7) {
            if (r7 == 0) goto L1a
            int r0 = r7.g()
            int r1 = r7.e()
            long r2 = (long) r0
            r0 = 32
            long r2 = r2 << r0
            long r0 = (long) r1
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            r6.Y(r0)
            goto L1f
        L1a:
            r0 = 0
            r6.Y(r0)
        L1f:
            m1.b0 r0 = r6.f66575V
            boolean r0 = kotlin.jvm.internal.l.c(r0, r7)
            if (r0 != 0) goto L6e
            if (r7 == 0) goto L6e
            java.util.LinkedHashMap r0 = r6.f66573T
            if (r0 == 0) goto L33
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3d
        L33:
            java.util.Map r0 = r7.j()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6e
        L3d:
            java.util.Map r0 = r7.j()
            java.util.LinkedHashMap r1 = r6.f66573T
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L6e
            o1.d0 r0 = r6.f66571M
            o1.E r0 = r0.f66708M
            o1.J r0 = r0.f66496j0
            o1.O r0 = r0.f66544q
            kotlin.jvm.internal.l.d(r0)
            o1.K r0 = r0.f66582U
            r0.g()
            java.util.LinkedHashMap r0 = r6.f66573T
            if (r0 != 0) goto L64
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r6.f66573T = r0
        L64:
            r0.clear()
            java.util.Map r1 = r7.j()
            r0.putAll(r1)
        L6e:
            r6.f66575V = r7
            return
    }

    @Override // p291o1.L
    public final p291o1.L A0() {
            r0 = this;
            o1.d0 r0 = r0.f66571M
            o1.d0 r0 = r0.f66712V
            if (r0 == 0) goto Lb
            o1.N r0 = r0.l1()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // p291o1.L
    public final long B0() {
            r2 = this;
            long r0 = r2.f66572Q
            return r0
    }

    @Override // p291o1.L
    public final void O0() {
            r4 = this;
            long r0 = r4.f66572Q
            r2 = 0
            r3 = 0
            r4.X(r0, r2, r3)
            return
    }

    @Override // p291o1.L, p291o1.W
    public final p291o1.E T1() {
            r0 = this;
            o1.d0 r0 = r0.f66571M
            o1.E r0 = r0.f66708M
            return r0
    }

    public final long V0() {
            r6 = this;
            int r0 = r6.f65019a
            int r6 = r6.f65020b
            long r0 = (long) r0
            r2 = 32
            long r0 = r0 << r2
            long r2 = (long) r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            return r0
    }

    public void W0() {
            r0 = this;
            m1.b0 r0 = r0.w0()
            r0.n()
            return
    }

    @Override // p252m1.y0
    public final void X(long r1, float r3, p308oi.l<? super V0.M, kotlin.Unit> r4) {
            r0 = this;
            r0.X0(r1)
            boolean r1 = r0.f66553k
            if (r1 == 0) goto L8
            return
        L8:
            r0.W0()
            return
    }

    public final void X0(long r3) {
            r2 = this;
            long r0 = r2.f66572Q
            boolean r0 = O1.j.b(r0, r3)
            if (r0 != 0) goto L1a
            r2.f66572Q = r3
            o1.d0 r3 = r2.f66571M
            o1.E r4 = r3.f66708M
            o1.J r4 = r4.f66496j0
            o1.O r4 = r4.f66544q
            if (r4 == 0) goto L17
            r4.n0()
        L17:
            p291o1.L.J0(r3)
        L1a:
            boolean r3 = r2.l
            if (r3 != 0) goto L25
            m1.b0 r3 = r2.w0()
            r2.n0(r3)
        L25:
            return
    }

    public final long Y0(p291o1.N r5, boolean r6) {
            r4 = this;
            r0 = 0
        L2:
            boolean r2 = r4.equals(r5)
            if (r2 != 0) goto L23
            boolean r2 = r4.f66552j
            if (r2 == 0) goto Le
            if (r6 != 0) goto L14
        Le:
            long r2 = r4.f66572Q
            long r0 = O1.j.d(r0, r2)
        L14:
            o1.d0 r4 = r4.f66571M
            o1.d0 r4 = r4.f66712V
            kotlin.jvm.internal.l.d(r4)
            o1.N r4 = r4.l1()
            kotlin.jvm.internal.l.d(r4)
            goto L2
        L23:
            return r0
    }

    @Override // p252m1.InterfaceC5442e0, p252m1.InterfaceC5472u
    public final java.lang.Object d() {
            r0 = this;
            o1.d0 r0 = r0.f66571M
            java.lang.Object r0 = r0.d()
            return r0
    }

    @Override // p291o1.L
    public final p252m1.A e1() {
            r0 = this;
            m1.Y r0 = r0.f66574U
            return r0
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            o1.d0 r0 = r0.f66571M
            float r0 = r0.getDensity()
            return r0
    }

    @Override // p252m1.InterfaceC5474v
    public final O1.n getLayoutDirection() {
            r0 = this;
            o1.d0 r0 = r0.f66571M
            o1.E r0 = r0.f66708M
            O1.n r0 = r0.f66483c0
            return r0
    }

    @Override // p291o1.L, p252m1.InterfaceC5474v
    public final boolean k0() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p291o1.L
    public final p291o1.L p0() {
            r0 = this;
            o1.d0 r0 = r0.f66571M
            o1.d0 r0 = r0.f66711U
            if (r0 == 0) goto Lb
            o1.N r0 = r0.l1()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // p291o1.L
    public final boolean u0() {
            r0 = this;
            m1.b0 r0 = r0.f66575V
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // p291o1.L
    public final p252m1.InterfaceC5436b0 w0() {
            r0 = this;
            m1.b0 r0 = r0.f66575V
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "LookaheadDelegate has not been measured yet when measureResult is requested."
            ai.h r0 = J3.C1336f.a(r0)
            throw r0
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            o1.d0 r0 = r0.f66571M
            float r0 = r0.y1()
            return r0
    }
}
