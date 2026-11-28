package p311p0;

import p311p0.AbstractC5628k;

/* JADX INFO: renamed from: p0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5628k<T extends p311p0.AbstractC5628k<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7015c f67627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f67628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p507z1.Q f67629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E1.B f67630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p311p0.z0 f67631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f67632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p507z1.C7015c f67633g;

    public AbstractC5628k(p507z1.C7015c r1, long r2, p507z1.Q r4, E1.B r5, p311p0.z0 r6) {
            r0 = this;
            r0.<init>()
            r0.f67627a = r1
            r0.f67628b = r2
            r0.f67629c = r4
            r0.f67630d = r5
            r0.f67631e = r6
            r0.f67632f = r2
            r0.f67633g = r1
            return
    }

    public final java.lang.Integer a() {
            r3 = this;
            z1.Q r0 = r3.f67629c
            if (r0 == 0) goto L24
            long r1 = r3.f67632f
            int r1 = p507z1.W.f(r1)
            E1.B r3 = r3.f67630d
            int r1 = r3.b(r1)
            z1.s r0 = r0.f86314b
            int r1 = r0.d(r1)
            r2 = 1
            int r0 = r0.c(r1, r2)
            int r3 = r3.a(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L24:
            r3 = 0
            return r3
    }

    public final java.lang.Integer b() {
            r3 = this;
            z1.Q r0 = r3.f67629c
            if (r0 == 0) goto L23
            long r1 = r3.f67632f
            int r1 = p507z1.W.g(r1)
            E1.B r3 = r3.f67630d
            int r1 = r3.b(r1)
            z1.s r2 = r0.f86314b
            int r1 = r2.d(r1)
            int r0 = r0.h(r1)
            int r3 = r3.a(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L23:
            r3 = 0
            return r3
    }

    public final java.lang.Integer c() {
            r6 = this;
            z1.Q r0 = r6.f67629c
            if (r0 == 0) goto L44
            int r1 = r6.p()
        L8:
            z1.c r2 = r6.f67627a
            java.lang.String r3 = r2.f86347b
            int r3 = r3.length()
            if (r1 < r3) goto L19
            java.lang.String r6 = r2.f86347b
            int r6 = r6.length()
            goto L3f
        L19:
            z1.c r2 = r6.f67633g
            java.lang.String r2 = r2.f86347b
            int r2 = r2.length()
            int r2 = r2 + (-1)
            if (r1 <= r2) goto L26
            goto L27
        L26:
            r2 = r1
        L27:
            long r2 = r0.k(r2)
            int r4 = p507z1.W.f86328c
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            if (r2 > r1) goto L39
            int r1 = r1 + 1
            goto L8
        L39:
            E1.B r6 = r6.f67630d
            int r6 = r6.a(r2)
        L3f:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            return r6
        L44:
            r6 = 0
            return r6
    }

    public final java.lang.Integer d() {
            r5 = this;
            z1.Q r0 = r5.f67629c
            if (r0 == 0) goto L34
            int r1 = r5.p()
        L8:
            if (r1 > 0) goto Lc
            r5 = 0
            goto L2f
        Lc:
            z1.c r2 = r5.f67633g
            java.lang.String r2 = r2.f86347b
            int r2 = r2.length()
            int r2 = r2 + (-1)
            if (r1 <= r2) goto L19
            goto L1a
        L19:
            r2 = r1
        L1a:
            long r2 = r0.k(r2)
            int r4 = p507z1.W.f86328c
            r4 = 32
            long r2 = r2 >> r4
            int r2 = (int) r2
            if (r2 < r1) goto L29
            int r1 = r1 + (-1)
            goto L8
        L29:
            E1.B r5 = r5.f67630d
            int r5 = r5.a(r2)
        L2f:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            return r5
        L34:
            r5 = 0
            return r5
    }

    public final boolean e() {
            r1 = this;
            z1.Q r0 = r1.f67629c
            if (r0 == 0) goto Ld
            int r1 = r1.p()
            K1.g r1 = r0.i(r1)
            goto Le
        Ld:
            r1 = 0
        Le:
            K1.g r0 = K1.g.Rtl
            if (r1 == r0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public final int f(p507z1.Q r7, int r8) {
            r6 = this;
            int r0 = r6.p()
            p0.z0 r1 = r6.f67631e
            java.lang.Float r2 = r1.f67745a
            if (r2 != 0) goto L16
            U0.d r2 = r7.c(r0)
            float r2 = r2.f21745a
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r1.f67745a = r2
        L16:
            z1.s r2 = r7.f86314b
            int r0 = r2.d(r0)
            int r0 = r0 + r8
            if (r0 >= 0) goto L21
            r6 = 0
            return r6
        L21:
            z1.s r8 = r7.f86314b
            int r2 = r8.f86402f
            if (r0 < r2) goto L30
            z1.c r6 = r6.f67633g
            java.lang.String r6 = r6.f86347b
            int r6 = r6.length()
            return r6
        L30:
            float r2 = r8.b(r0)
            r3 = 1
            float r4 = (float) r3
            float r2 = r2 - r4
            java.lang.Float r1 = r1.f67745a
            kotlin.jvm.internal.l.d(r1)
            float r4 = r1.floatValue()
            boolean r5 = r6.e()
            if (r5 == 0) goto L4e
            float r5 = r7.g(r0)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 >= 0) goto L5c
        L4e:
            boolean r5 = r6.e()
            if (r5 != 0) goto L61
            float r7 = r7.f(r0)
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 > 0) goto L61
        L5c:
            int r6 = r8.c(r0, r3)
            return r6
        L61:
            float r7 = r1.floatValue()
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r0 = (long) r7
            int r7 = java.lang.Float.floatToRawIntBits(r2)
            long r2 = (long) r7
            r7 = 32
            long r0 = r0 << r7
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            int r7 = r8.g(r0)
            E1.B r6 = r6.f67630d
            int r6 = r6.a(r7)
            return r6
    }

    public final void g() {
            r5 = this;
            z1.c r0 = r5.f67633g
            p0.z0 r1 = r5.f67631e
            r2 = 0
            r1.f67745a = r2
            java.lang.String r3 = r0.f86347b
            int r3 = r3.length()
            if (r3 <= 0) goto L3a
            boolean r3 = r5.e()
            if (r3 == 0) goto L19
            r5.i()
            return
        L19:
            r1.f67745a = r2
            java.lang.String r1 = r0.f86347b
            int r1 = r1.length()
            if (r1 <= 0) goto L3a
            java.lang.String r0 = r0.f86347b
            long r1 = r5.f67632f
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            int r0 = Fi.i.g(r1, r0)
            r1 = -1
            if (r0 == r1) goto L3a
            r5.o(r0, r0)
        L3a:
            return
    }

    public final void h() {
            r4 = this;
            r0 = 0
            p0.z0 r1 = r4.f67631e
            r1.f67745a = r0
            z1.c r0 = r4.f67633g
            java.lang.String r1 = r0.f86347b
            int r1 = r1.length()
            if (r1 <= 0) goto L32
            long r1 = r4.f67632f
            int r1 = p507z1.W.f(r1)
            java.lang.String r0 = r0.f86347b
            int r1 = p287ni.a.d(r1, r0)
            long r2 = r4.f67632f
            int r2 = p507z1.W.f(r2)
            if (r1 != r2) goto L2f
            int r2 = r0.length()
            if (r1 == r2) goto L2f
            int r1 = r1 + 1
            int r1 = p287ni.a.d(r1, r0)
        L2f:
            r4.o(r1, r1)
        L32:
            return
    }

    public final void i() {
            r5 = this;
            r0 = 0
            p0.z0 r1 = r5.f67631e
            r1.f67745a = r0
            z1.c r0 = r5.f67633g
            java.lang.String r1 = r0.f86347b
            int r1 = r1.length()
            if (r1 <= 0) goto L26
            long r1 = r5.f67632f
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            java.lang.String r0 = r0.f86347b
            int r0 = Fi.i.h(r1, r0)
            r1 = -1
            if (r0 == r1) goto L26
            r5.o(r0, r0)
        L26:
            return
    }

    public final void j() {
            r4 = this;
            r0 = 0
            p0.z0 r1 = r4.f67631e
            r1.f67745a = r0
            z1.c r0 = r4.f67633g
            java.lang.String r1 = r0.f86347b
            int r1 = r1.length()
            if (r1 <= 0) goto L2e
            long r1 = r4.f67632f
            int r1 = p507z1.W.g(r1)
            java.lang.String r0 = r0.f86347b
            int r1 = p287ni.a.e(r1, r0)
            long r2 = r4.f67632f
            int r2 = p507z1.W.g(r2)
            if (r1 != r2) goto L2b
            if (r1 == 0) goto L2b
            int r1 = r1 + (-1)
            int r1 = p287ni.a.e(r1, r0)
        L2b:
            r4.o(r1, r1)
        L2e:
            return
    }

    public final void k() {
            r5 = this;
            z1.c r0 = r5.f67633g
            p0.z0 r1 = r5.f67631e
            r2 = 0
            r1.f67745a = r2
            java.lang.String r3 = r0.f86347b
            int r3 = r3.length()
            if (r3 <= 0) goto L3a
            boolean r3 = r5.e()
            if (r3 == 0) goto L37
            r1.f67745a = r2
            java.lang.String r1 = r0.f86347b
            int r1 = r1.length()
            if (r1 <= 0) goto L3a
            java.lang.String r0 = r0.f86347b
            long r1 = r5.f67632f
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            int r0 = Fi.i.g(r1, r0)
            r1 = -1
            if (r0 == r1) goto L3a
            r5.o(r0, r0)
            return
        L37:
            r5.i()
        L3a:
            return
    }

    public final void l() {
            r2 = this;
            r0 = 0
            p0.z0 r1 = r2.f67631e
            r1.f67745a = r0
            z1.c r0 = r2.f67633g
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            if (r0 <= 0) goto L1c
            java.lang.Integer r0 = r2.a()
            if (r0 == 0) goto L1c
            int r0 = r0.intValue()
            r2.o(r0, r0)
        L1c:
            return
    }

    public final void m() {
            r2 = this;
            r0 = 0
            p0.z0 r1 = r2.f67631e
            r1.f67745a = r0
            z1.c r0 = r2.f67633g
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            if (r0 <= 0) goto L1c
            java.lang.Integer r0 = r2.b()
            if (r0 == 0) goto L1c
            int r0 = r0.intValue()
            r2.o(r0, r0)
        L1c:
            return
    }

    public final void n() {
            r5 = this;
            z1.c r0 = r5.f67633g
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            if (r0 <= 0) goto L22
            int r0 = p507z1.W.f86328c
            r0 = 32
            long r1 = r5.f67628b
            long r0 = r1 >> r0
            int r0 = (int) r0
            long r1 = r5.f67632f
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            long r0 = Nj.C1727u0.d(r0, r1)
            r5.f67632f = r0
        L22:
            return
    }

    public final void o(int r1, int r2) {
            r0 = this;
            long r1 = Nj.C1727u0.d(r1, r2)
            r0.f67632f = r1
            return
    }

    public final int p() {
            r4 = this;
            long r0 = r4.f67632f
            int r2 = p507z1.W.f86328c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            E1.B r4 = r4.f67630d
            int r4 = r4.b(r0)
            return r4
    }
}
