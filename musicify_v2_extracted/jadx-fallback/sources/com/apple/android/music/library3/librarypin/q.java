package com.apple.android.music.library3.librarypin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class q implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44726a;

    public /* synthetic */ q(int r1) {
            r0 = this;
            r0.f44726a = r1
            r0.<init>()
            return
    }

    public static final int b(long r4) {
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r0 = java.lang.Math.abs(r0)
            r1 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r4 = java.lang.Math.abs(r4)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 < 0) goto L2c
            r4 = r0 | 2
            return r4
        L2c:
            return r0
    }

    public static final long c(long r10, int[] r12, int r13, int r14) {
            r0 = 0
            r1 = r12[r0]
            int r1 = java.lang.Math.abs(r1)
            r2 = 32
            r3 = 0
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L10
            r1 = r3
            goto L1a
        L10:
            long r5 = r10 >> r2
            int r1 = (int) r5
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r13 = (float) r13
            float r13 = r13 * r4
            float r1 = r1 - r13
        L1a:
            r13 = 1
            r5 = r12[r13]
            int r5 = java.lang.Math.abs(r5)
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r5 != 0) goto L2a
            r5 = r3
            goto L34
        L2a:
            long r8 = r10 & r6
            int r5 = (int) r8
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r14 = (float) r14
            float r14 = r14 * r4
            float r5 = r5 - r14
        L34:
            long r8 = r10 >> r2
            int r14 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r14)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 < 0) goto L4e
            r0 = r12[r0]
            float r0 = (float) r0
            float r0 = r0 * r4
            float r0 = r0 + r1
            float r14 = java.lang.Float.intBitsToFloat(r14)
            int r1 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r1 <= 0) goto L5c
        L4c:
            r0 = r14
            goto L5c
        L4e:
            r0 = r12[r0]
            float r0 = (float) r0
            float r0 = r0 * r4
            float r0 = r0 + r1
            float r14 = java.lang.Float.intBitsToFloat(r14)
            int r1 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r1 >= 0) goto L5c
            goto L4c
        L5c:
            long r10 = r10 & r6
            int r10 = (int) r10
            float r11 = java.lang.Float.intBitsToFloat(r10)
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 < 0) goto L75
            r11 = r12[r13]
            float r11 = (float) r11
            float r11 = r11 * r4
            float r11 = r11 + r5
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r12 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r12 <= 0) goto L83
        L73:
            r11 = r10
            goto L83
        L75:
            r11 = r12[r13]
            float r11 = (float) r11
            float r11 = r11 * r4
            float r11 = r11 + r5
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r12 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r12 >= 0) goto L83
            goto L73
        L83:
            int r10 = java.lang.Float.floatToRawIntBits(r0)
            long r12 = (long) r10
            int r10 = java.lang.Float.floatToRawIntBits(r11)
            long r10 = (long) r10
            long r12 = r12 << r2
            long r10 = r10 & r6
            long r10 = r10 | r12
            return r10
    }

    public static long d(java.util.concurrent.atomic.AtomicLong r5, long r6) {
        L0:
            long r0 = r5.get()
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Le
            return r2
        Le:
            long r2 = e(r0, r6)
            boolean r2 = r5.compareAndSet(r0, r2)
            if (r2 == 0) goto L0
            return r0
    }

    public static long e(long r0, long r2) {
            long r0 = r0 + r2
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto Lc
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        Lc:
            return r0
    }

    public static final int f(int r2, int r3, int r4, boolean r5) {
            r0 = 0
            if (r3 < r4) goto L8
            if (r5 == 0) goto L6
            return r0
        L6:
            int r4 = r4 - r3
            return r4
        L8:
            if (r5 != 0) goto Ld
            if (r3 > r2) goto L16
            goto L11
        Ld:
            int r1 = r4 - r3
            if (r1 <= r2) goto L16
        L11:
            if (r5 == 0) goto L14
            goto L21
        L14:
            int r2 = r2 - r3
            return r2
        L16:
            if (r5 == 0) goto L1b
            if (r3 > r2) goto L24
            goto L1f
        L1b:
            int r1 = r4 - r3
            if (r1 <= r2) goto L24
        L1f:
            if (r5 != 0) goto L22
        L21:
            return r2
        L22:
            int r2 = r2 - r3
            return r2
        L24:
            if (r5 != 0) goto L27
            return r0
        L27:
            int r4 = r4 - r3
            return r4
    }

    public static void g(int r2, java.lang.Object[] r3) {
            r0 = 0
        L1:
            if (r0 >= r2) goto L18
            r1 = r3[r0]
            if (r1 == 0) goto La
            int r0 = r0 + 1
            goto L1
        La:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            r3 = 20
            java.lang.String r1 = "at index "
            java.lang.String r3 = J3.C1358q.b(r3, r0, r1)
            r2.<init>(r3)
            throw r2
        L18:
            return
    }

    public static final int h(float r0) {
            int r0 = p347qi.a.b(r0)
            int r0 = r0 * (-1)
            return r0
    }

    public static final O4.C1812w i(android.app.Activity r3) {
            r0 = 2
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r3, r1)
            O4.Q r1 = O4.Q.f14693a
            r1 = 2131363878(0x7f0a0826, float:1.8347577E38)
            android.view.View r1 = r3.requireViewById(r1)
            java.lang.String r2 = "requireViewById(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            O4.Q r2 = O4.Q.f14693a
            r2.getClass()
            E1.K r2 = new E1.K
            r2.<init>(r0)
            Fj.i r1 = Fj.p.x(r2, r1)
            I.d1 r2 = new I.d1
            r2.<init>(r0)
            Fj.e r0 = Fj.t.I(r1, r2)
            java.lang.Object r0 = Fj.t.E(r0)
            O4.w r0 = (O4.C1812w) r0
            if (r0 == 0) goto L34
            return r0
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Activity "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " does not have a NavController set on 2131363878"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static byte[] j(java.lang.String r4) {
            java.lang.String r0 = Fi.i.l(r4)
            java.lang.String r1 = "0x"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L11
            r0 = 2
            java.lang.String r4 = r4.substring(r0)
        L11:
            java.math.BigInteger r0 = new java.math.BigInteger
            r1 = 16
            r0.<init>(r4, r1)
            byte[] r4 = r0.toByteArray()
            byte[] r0 = new byte[r1]
            int r2 = r4.length
            if (r2 <= r1) goto L24
            int r2 = r4.length
            int r2 = r2 - r1
            goto L25
        L24:
            r2 = 0
        L25:
            int r3 = r4.length
            int r1 = r1 - r3
            int r1 = r1 + r2
            int r3 = r4.length
            int r3 = r3 - r2
            java.lang.System.arraycopy(r4, r2, r0, r1, r3)
            return r0
    }

    public static final java.lang.Object k(p252m1.InterfaceC5472u r2) {
            java.lang.Object r2 = r2.d()
            boolean r0 = r2 instanceof p252m1.F
            r1 = 0
            if (r0 == 0) goto Lc
            m1.F r2 = (p252m1.F) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L14
            java.lang.Object r2 = r2.Y0()
            return r2
        L14:
            return r1
    }

    public static Fj.j l(p308oi.p r1) {
            Fj.j r0 = new Fj.j
            r0.<init>()
            kotlin.coroutines.Continuation r1 = com.apple.android.music.library3.W.b(r0, r0, r1)
            r0.f4494d = r1
            return r0
    }

    public static void m(java.util.concurrent.atomic.AtomicLong r8, long r9) {
        L0:
            long r0 = r8.get()
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Le
            goto L2b
        Le:
            long r2 = r0 - r9
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L25
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "More produced than requested: "
            java.lang.String r2 = C3.J.b(r2, r7)
            r6.<init>(r2)
            Vh.a.a(r6)
            r2 = r4
        L25:
            boolean r0 = r8.compareAndSet(r0, r2)
            if (r0 == 0) goto L0
        L2b:
            return
    }

    public static final p312p1.M0 n(p506z0.InterfaceC6988n r4) {
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r0 = r4.y(r0)
            android.view.View r0 = (android.view.View) r0
            z0.E1 r1 = p312p1.C5675o0.f67976s
            java.lang.Object r1 = r4.y(r1)
            p1.p1 r1 = (p312p1.p1) r1
            boolean r2 = r4.O(r0)
            boolean r3 = r4.O(r1)
            r2 = r2 | r3
            java.lang.Object r3 = r4.A()
            if (r2 != 0) goto L23
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto L2e
        L23:
            p1.M0 r3 = new p1.M0
            r1.c()
            r3.<init>(r0)
            r4.t(r3)
        L2e:
            p1.M0 r3 = (p312p1.M0) r3
            return r3
    }

    public static final int o(int r1, int r2) {
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r0) goto L6
            return r1
        L6:
            int r1 = r1 - r2
            if (r1 >= 0) goto La
            r1 = 0
        La:
            return r1
    }

    public static final android.graphics.Rect p(O1.k r4) {
            android.graphics.Rect r0 = new android.graphics.Rect
            int r1 = r4.f14402a
            int r2 = r4.f14403b
            int r3 = r4.f14404c
            int r4 = r4.f14405d
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final android.graphics.RectF q(U0.d r4) {
            android.graphics.RectF r0 = new android.graphics.RectF
            float r1 = r4.f21745a
            float r2 = r4.f21746b
            float r3 = r4.f21747c
            float r4 = r4.f21748d
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final U0.d r(android.graphics.Rect r4) {
            U0.d r0 = new U0.d
            int r1 = r4.left
            float r1 = (float) r1
            int r2 = r4.top
            float r2 = (float) r2
            int r3 = r4.right
            float r3 = (float) r3
            int r4 = r4.bottom
            float r4 = (float) r4
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final U0.d s(android.graphics.RectF r4) {
            U0.d r0 = new U0.d
            float r1 = r4.left
            float r2 = r4.top
            float r3 = r4.right
            float r4 = r4.bottom
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            int r0 = r0.f44726a
            switch(r0) {
                case 5: goto L12;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r0 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.L4 r0 = (com.google.android.gms.internal.measurement.L4) r0
            java.lang.String r0 = r0.w()
            return r0
        L12:
            com.google.android.gms.internal.measurement.O4 r0 = com.google.android.gms.internal.measurement.O4.f53576b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.R4 r0 = (com.google.android.gms.internal.measurement.R4) r0
            boolean r0 = r0.c()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
