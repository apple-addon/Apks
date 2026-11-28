package p024b0;

/* JADX INFO: renamed from: b0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3004g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f34508a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f34509b = 0.0f;

    static {
            r0 = 25
            float r0 = (float) r0
            p024b0.C3004g.f34508a = r0
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 * r1
            r1 = 1075479162(0x401a827a, float:2.4142137)
            float r0 = r0 / r1
            p024b0.C3004g.f34509b = r0
            return
    }

    public static final void a(p311p0.r r8, O0.i r9, long r10, p506z0.InterfaceC6988n r12, int r13, int r14) {
            r0 = 1776202187(0x69deb1cb, float:3.3652642E25)
            z0.q r0 = r12.i(r0)
            boolean r1 = r0.O(r8)
            r2 = 4
            if (r1 == 0) goto L10
            r1 = r2
            goto L11
        L10:
            r1 = 2
        L11:
            r1 = r1 | r13
            boolean r3 = r0.O(r9)
            if (r3 == 0) goto L1b
            r3 = 32
            goto L1d
        L1b:
            r3 = 16
        L1d:
            r1 = r1 | r3
            r3 = r13 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L32
            r3 = r14 & 4
            if (r3 != 0) goto L2f
            boolean r3 = r0.f(r10)
            if (r3 == 0) goto L2f
            r3 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r3 = 128(0x80, float:1.8E-43)
        L31:
            r1 = r1 | r3
        L32:
            r3 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            r6 = 0
            r7 = 1
            if (r3 == r4) goto L3c
            r3 = r7
            goto L3d
        L3c:
            r3 = r6
        L3d:
            r4 = r1 & 1
            boolean r3 = r0.s(r4, r3)
            if (r3 == 0) goto La0
            r0.z0()
            r3 = r13 & 1
            if (r3 == 0) goto L5d
            boolean r3 = r0.g0()
            if (r3 == 0) goto L53
            goto L5d
        L53:
            r0.I()
            r3 = r14 & 4
            if (r3 == 0) goto L68
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L68
        L5d:
            r3 = r14 & 4
            if (r3 == 0) goto L68
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            r10 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
        L68:
            r0.Z()
            r1 = r1 & 14
            if (r1 == r2) goto L71
            r2 = r6
            goto L72
        L71:
            r2 = r7
        L72:
            java.lang.Object r3 = r0.A()
            if (r2 != 0) goto L7c
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto L85
        L7c:
            Sb.F5 r3 = new Sb.F5
            r2 = 2
            r3.<init>(r8, r2)
            r0.t(r3)
        L85:
            oi.l r3 = (p308oi.l) r3
            O0.i r2 = p447w1.v.b(r9, r6, r3)
            O0.e r3 = O0.c.a.f14340b
            b0.b r4 = new b0.b
            r4.<init>(r10, r2)
            r2 = -1653527038(0xffffffff9d712e02, float:-3.191987E-21)
            H0.h r2 = H0.i.c(r2, r7, r4, r0)
            r1 = r1 | 432(0x1b0, float:6.05E-43)
            p311p0.C5627j.a(r8, r3, r2, r0, r1)
        L9e:
            r3 = r10
            goto La4
        La0:
            r0.I()
            goto L9e
        La4:
            z0.S0 r10 = r0.a0()
            if (r10 == 0) goto Lb5
            b0.c r0 = new b0.c
            r1 = r8
            r2 = r9
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r5, r6)
            r10.f85921d = r0
        Lb5:
            return
    }

    public static final void b(O0.i r5, p506z0.InterfaceC6988n r6, int r7, int r8) {
            r0 = 694251107(0x29616e63, float:5.005578E-14)
            z0.q r6 = r6.i(r0)
            r0 = r8 & 1
            r1 = 2
            if (r0 == 0) goto Lf
            r2 = r7 | 6
            goto L19
        Lf:
            boolean r2 = r6.O(r5)
            if (r2 == 0) goto L17
            r2 = 4
            goto L18
        L17:
            r2 = r1
        L18:
            r2 = r2 | r7
        L19:
            r3 = r2 & 3
            r4 = 1
            if (r3 == r1) goto L20
            r1 = r4
            goto L21
        L20:
            r1 = 0
        L21:
            r2 = r2 & r4
            boolean r1 = r6.s(r2, r1)
            if (r1 == 0) goto L43
            if (r0 == 0) goto L2c
            O0.i$a r5 = O0.i.a.f14365a
        L2c:
            float r0 = p024b0.C3004g.f34509b
            float r1 = p024b0.C3004g.f34508a
            O0.i r0 = S.C2062f1.p(r5, r0, r1)
            b0.e r1 = new b0.e
            r1.<init>()
            p1.G0$a r2 = p312p1.G0.f67799a
            O0.i r0 = O0.h.a(r0, r2, r1)
            E1.M.c(r0, r6)
            goto L46
        L43:
            r6.I()
        L46:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L53
            b0.d r0 = new b0.d
            r0.<init>(r7, r8, r5)
            r6.f85921d = r0
        L53:
            return
    }
}
