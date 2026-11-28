package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements V0.M {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f23219H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public V0.f0 f23220L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f23221M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f23222Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f23223T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public O1.c f23224U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public O1.n f23225V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public V0.b0 f23226W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f23227X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public V0.U f23228Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f23231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f23232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f23233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f23236h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f23237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f23238k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f23239x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f23240y;

    public c0() {
            r2 = this;
            r2.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.f23230b = r0
            r2.f23231c = r0
            r2.f23232d = r0
            long r0 = V0.N.f23197a
            r2.f23236h = r0
            r2.f23237j = r0
            r0 = 1090519040(0x41000000, float:8.0)
            r2.f23240y = r0
            long r0 = V0.l0.f23288b
            r2.f23219H = r0
            V0.a0$a r0 = V0.a0.f23213a
            r2.f23220L = r0
            r0 = 0
            r2.f23222Q = r0
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f23223T = r0
            O1.d r0 = p133g1.c.b()
            r2.f23224U = r0
            O1.n r0 = O1.n.Ltr
            r2.f23225V = r0
            r0 = 3
            r2.f23227X = r0
            return
    }

    @Override // V0.M
    public final void B1(V0.f0 r2) {
            r1 = this;
            V0.f0 r0 = r1.f23220L
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L10
            int r0 = r1.f23229a
            r0 = r0 | 8192(0x2000, float:1.148E-41)
            r1.f23229a = r0
            r1.f23220L = r2
        L10:
            return
    }

    @Override // V0.M
    public final void F(float r2) {
            r1 = this;
            float r0 = r1.f23234f
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r1.f23229a
            r0 = r0 | 16
            r1.f23229a = r0
            r1.f23234f = r2
            return
    }

    @Override // V0.M
    public final void K0(float r2) {
            r1 = this;
            float r0 = r1.f23240y
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r1.f23229a
            r0 = r0 | 2048(0x800, float:2.87E-42)
            r1.f23229a = r0
            r1.f23240y = r2
            return
    }

    @Override // V0.M
    public final void L(V0.b0 r3) {
            r2 = this;
            V0.b0 r0 = r2.f23226W
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 != 0) goto L11
            int r0 = r2.f23229a
            r1 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 | r1
            r2.f23229a = r0
            r2.f23226W = r3
        L11:
            return
    }

    @Override // V0.M
    public final void L0(float r2) {
            r1 = this;
            float r0 = r1.f23238k
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r1.f23229a
            r0 = r0 | 256(0x100, float:3.59E-43)
            r1.f23229a = r0
            r1.f23238k = r2
            return
    }

    @Override // V0.M
    public final void L1(float r2) {
            r1 = this;
            float r0 = r1.f23233e
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r1.f23229a
            r0 = r0 | 8
            r1.f23229a = r0
            r1.f23233e = r2
            return
    }

    @Override // V0.M
    public final void N0(float r2) {
            r1 = this;
            float r0 = r1.l
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r1.f23229a
            r0 = r0 | 512(0x200, float:7.17E-43)
            r1.f23229a = r0
            r1.l = r2
            return
    }

    @Override // V0.M
    public final void P(int r3) {
            r2 = this;
            int r0 = r2.f23222Q
            if (r0 != r3) goto L5
            return
        L5:
            int r0 = r2.f23229a
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 | r1
            r2.f23229a = r0
            r2.f23222Q = r3
            return
    }

    @Override // V0.M
    public final void Q0(float r2) {
            r1 = this;
            float r0 = r1.f23235g
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r1.f23229a
            r0 = r0 | 32
            r1.f23229a = r0
            r1.f23235g = r2
            return
    }

    @Override // V0.M
    public final void a1(float r2) {
            r1 = this;
            float r0 = r1.f23239x
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r1.f23229a
            r0 = r0 | 1024(0x400, float:1.435E-42)
            r1.f23229a = r0
            r1.f23239x = r2
            return
    }

    public final void b() {
            r4 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.r0(r0)
            r4.f1(r0)
            r4.r(r0)
            r0 = 0
            r4.L1(r0)
            r4.F(r0)
            r4.Q0(r0)
            long r1 = V0.N.f23197a
            r4.o0(r1)
            r4.z0(r1)
            r4.L0(r0)
            r4.N0(r0)
            r4.a1(r0)
            r0 = 1090519040(0x41000000, float:8.0)
            r4.K0(r0)
            long r0 = V0.l0.f23288b
            r4.y0(r0)
            V0.a0$a r0 = V0.a0.f23213a
            r4.B1(r0)
            r0 = 0
            r4.v0(r0)
            r1 = 0
            r4.L(r1)
            r2 = 3
            r4.e(r2)
            r4.P(r0)
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r4.f23223T = r2
            r4.f23228Y = r1
            r4.f23229a = r0
            return
    }

    @Override // V0.M
    public final long c() {
            r2 = this;
            long r0 = r2.f23223T
            return r0
    }

    @Override // V0.M
    public final void e(int r3) {
            r2 = this;
            int r0 = r2.f23227X
            if (r0 != r3) goto L5
            return
        L5:
            int r0 = r2.f23229a
            r1 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 | r1
            r2.f23229a = r0
            r2.f23227X = r3
            return
    }

    @Override // V0.M
    public final void f1(float r2) {
            r1 = this;
            float r0 = r1.f23231c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r1.f23229a
            r0 = r0 | 2
            r1.f23229a = r0
            r1.f23231c = r2
            return
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            O1.c r0 = r0.f23224U
            float r0 = r0.getDensity()
            return r0
    }

    @Override // V0.M
    public final void o0(long r3) {
            r2 = this;
            long r0 = r2.f23236h
            boolean r0 = V0.C2558y.c(r0, r3)
            if (r0 != 0) goto L10
            int r0 = r2.f23229a
            r0 = r0 | 64
            r2.f23229a = r0
            r2.f23236h = r3
        L10:
            return
    }

    @Override // V0.M
    public final void q0() {
            r0 = this;
            return
    }

    @Override // V0.M
    public final void r(float r2) {
            r1 = this;
            float r0 = r1.f23232d
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r1.f23229a
            r0 = r0 | 4
            r1.f23229a = r0
            r1.f23232d = r2
            return
    }

    @Override // V0.M
    public final void r0(float r2) {
            r1 = this;
            float r0 = r1.f23230b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r1.f23229a
            r0 = r0 | 1
            r1.f23229a = r0
            r1.f23230b = r2
            return
    }

    @Override // V0.M
    public final void v0(boolean r2) {
            r1 = this;
            boolean r0 = r1.f23221M
            if (r0 == r2) goto Lc
            int r0 = r1.f23229a
            r0 = r0 | 16384(0x4000, float:2.2959E-41)
            r1.f23229a = r0
            r1.f23221M = r2
        Lc:
            return
    }

    @Override // V0.M
    public final void y0(long r3) {
            r2 = this;
            long r0 = r2.f23219H
            boolean r0 = V0.l0.a(r0, r3)
            if (r0 != 0) goto L10
            int r0 = r2.f23229a
            r0 = r0 | 4096(0x1000, float:5.74E-42)
            r2.f23229a = r0
            r2.f23219H = r3
        L10:
            return
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            O1.c r0 = r0.f23224U
            float r0 = r0.y1()
            return r0
    }

    @Override // V0.M
    public final void z0(long r3) {
            r2 = this;
            long r0 = r2.f23237j
            boolean r0 = V0.C2558y.c(r0, r3)
            if (r0 != 0) goto L10
            int r0 = r2.f23229a
            r0 = r0 | 128(0x80, float:1.8E-43)
            r2.f23229a = r0
            r2.f23237j = r3
        L10:
            return
    }
}
