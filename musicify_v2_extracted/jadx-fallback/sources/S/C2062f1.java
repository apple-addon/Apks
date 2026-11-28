package S;

/* JADX INFO: renamed from: S.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2062f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S.I f18757a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final S.I f18758b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final S.I f18759c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final S.G1 f18760d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final S.G1 f18761e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final S.G1 f18762f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final S.G1 f18763g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final S.G1 f18764h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final S.G1 f18765i = null;

    static {
            S.I r0 = new S.I
            S.G r1 = S.G.Horizontal
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1, r2)
            S.C2062f1.f18757a = r0
            S.I r0 = new S.I
            S.G r3 = S.G.Vertical
            r0.<init>(r3, r2)
            S.C2062f1.f18758b = r0
            S.I r0 = new S.I
            S.G r4 = S.G.Both
            r0.<init>(r4, r2)
            S.C2062f1.f18759c = r0
            O0.e$a r0 = O0.c.a.f14351n
            S.G1 r2 = new S.G1
            Ba.b0 r5 = new Ba.b0
            r5.<init>(r0)
            r6 = 0
            r2.<init>(r1, r6, r5, r0)
            S.C2062f1.f18760d = r2
            O0.e$a r0 = O0.c.a.f14350m
            S.G1 r2 = new S.G1
            Ba.b0 r5 = new Ba.b0
            r5.<init>(r0)
            r2.<init>(r1, r6, r5, r0)
            S.C2062f1.f18761e = r2
            O0.e$b r0 = O0.c.a.f14349k
            S.G1 r1 = new S.G1
            S.E1 r2 = new S.E1
            r5 = 0
            r2.<init>(r0, r5)
            r1.<init>(r3, r6, r2, r0)
            S.C2062f1.f18762f = r1
            O0.e$b r0 = O0.c.a.f14348j
            S.G1 r1 = new S.G1
            S.E1 r2 = new S.E1
            r5 = 0
            r2.<init>(r0, r5)
            r1.<init>(r3, r6, r2, r0)
            S.C2062f1.f18763g = r1
            O0.e r0 = O0.c.a.f14343e
            S.G1 r1 = new S.G1
            S.F1 r2 = new S.F1
            r2.<init>(r0)
            r1.<init>(r4, r6, r2, r0)
            S.C2062f1.f18764h = r1
            O0.e r0 = O0.c.a.f14339a
            S.G1 r1 = new S.G1
            S.F1 r2 = new S.F1
            r2.<init>(r0)
            r1.<init>(r4, r6, r2, r0)
            S.C2062f1.f18765i = r1
            return
    }

    public static final O0.i a(O0.i r1, float r2, float r3) {
            S.n1 r0 = new S.n1
            r0.<init>(r2, r3)
            O0.i r1 = r1.d1(r0)
            return r1
    }

    public static /* synthetic */ O0.i b(O0.i r2, float r3, float r4, int r5) {
            r0 = r5 & 1
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto L7
            r3 = r1
        L7:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            r4 = r1
        Lc:
            O0.i r2 = a(r2, r3, r4)
            return r2
    }

    public static final O0.i c(O0.i r2, float r3) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L9
            S.I r3 = S.C2062f1.f18758b
            goto L11
        L9:
            S.I r0 = new S.I
            S.G r1 = S.G.Vertical
            r0.<init>(r1, r3)
            r3 = r0
        L11:
            O0.i r2 = r2.d1(r3)
            return r2
    }

    public static final O0.i d(O0.i r2, float r3) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L9
            S.I r3 = S.C2062f1.f18759c
            goto L11
        L9:
            S.I r0 = new S.I
            S.G r1 = S.G.Both
            r0.<init>(r1, r3)
            r3 = r0
        L11:
            O0.i r2 = r2.d1(r3)
            return r2
    }

    public static final O0.i e(O0.i r2, float r3) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L9
            S.I r3 = S.C2062f1.f18757a
            goto L11
        L9:
            S.I r0 = new S.I
            S.G r1 = S.G.Horizontal
            r0.<init>(r1, r3)
            r3 = r0
        L11:
            O0.i r2 = r2.d1(r3)
            return r2
    }

    public static final O0.i f(O0.i r8, float r9) {
            S.e1 r0 = new S.e1
            p1.G0$a r6 = p312p1.G0.f67799a
            r3 = 0
            r5 = 1
            r1 = 0
            r7 = 5
            r4 = r9
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            O0.i r8 = r8.d1(r0)
            return r8
    }

    public static final O0.i g(O0.i r8, float r9, float r10) {
            S.e1 r0 = new S.e1
            p1.G0$a r6 = p312p1.G0.f67799a
            r3 = 0
            r5 = 1
            r1 = 0
            r7 = 5
            r2 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            O0.i r8 = r8.d1(r0)
            return r8
    }

    public static /* synthetic */ O0.i h(O0.i r2, float r3, float r4, int r5) {
            r0 = r5 & 1
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto L7
            r3 = r1
        L7:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            r4 = r1
        Lc:
            O0.i r2 = g(r2, r3, r4)
            return r2
    }

    public static final O0.i i(O0.i r8, float r9) {
            S.e1 r0 = new S.e1
            p1.G0$a r6 = p312p1.G0.f67799a
            r3 = 0
            r5 = 0
            r1 = 0
            r7 = 5
            r4 = r9
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            O0.i r8 = r8.d1(r0)
            return r8
    }

    public static O0.i j() {
            float r2 = p221k8.C5246z1.f62581e
            S.e1 r0 = new S.e1
            p1.G0$a r6 = p312p1.G0.f67799a
            r1 = 0
            r7 = 5
            r3 = 0
            r4 = 2143289344(0x7fc00000, float:NaN)
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static final O0.i k(O0.i r7, float r8) {
            p1.G0$a r6 = p312p1.G0.f67799a
            S.e1 r0 = new S.e1
            r5 = 0
            r2 = r8
            r3 = r8
            r4 = r8
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            O0.i r7 = r7.d1(r0)
            return r7
    }

    public static final O0.i l(O0.i r7, float r8, float r9) {
            p1.G0$a r6 = p312p1.G0.f67799a
            S.e1 r0 = new S.e1
            r5 = 0
            r3 = r8
            r4 = r9
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            O0.i r7 = r7.d1(r0)
            return r7
    }

    public static O0.i m(O0.i r9, float r10, float r11, float r12, float r13, int r14) {
            r0 = r14 & 2
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto L8
            r4 = r1
            goto L9
        L8:
            r4 = r11
        L9:
            r11 = r14 & 4
            if (r11 == 0) goto Lf
            r5 = r1
            goto L10
        Lf:
            r5 = r12
        L10:
            r11 = r14 & 8
            if (r11 == 0) goto L16
            r6 = r1
            goto L17
        L16:
            r6 = r13
        L17:
            S.e1 r2 = new S.e1
            p1.G0$a r8 = p312p1.G0.f67799a
            r7 = 0
            r3 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            O0.i r9 = r9.d1(r2)
            return r9
    }

    public static final O0.i n(O0.i r7, float r8) {
            p1.G0$a r6 = p312p1.G0.f67799a
            S.e1 r0 = new S.e1
            r5 = 1
            r2 = r8
            r3 = r8
            r4 = r8
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            O0.i r7 = r7.d1(r0)
            return r7
    }

    public static final O0.i o(long r1, O0.i r3) {
            float r0 = O1.h.c(r1)
            float r1 = O1.h.b(r1)
            O0.i r1 = p(r3, r0, r1)
            return r1
    }

    public static final O0.i p(O0.i r7, float r8, float r9) {
            p1.G0$a r6 = p312p1.G0.f67799a
            S.e1 r0 = new S.e1
            r5 = 1
            r3 = r8
            r4 = r9
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            O0.i r7 = r7.d1(r0)
            return r7
    }

    public static final O0.i q(O0.i r7, float r8, float r9, float r10, float r11) {
            S.e1 r0 = new S.e1
            p1.G0$a r6 = p312p1.G0.f67799a
            r5 = 1
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            O0.i r7 = r7.d1(r0)
            return r7
    }

    public static /* synthetic */ O0.i r(O0.i r2, float r3, float r4, float r5, int r6) {
            r0 = r6 & 2
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto L7
            r4 = r1
        L7:
            r6 = r6 & 4
            if (r6 == 0) goto Lc
            r5 = r1
        Lc:
            O0.i r2 = q(r2, r3, r4, r5, r1)
            return r2
    }

    public static final O0.i s(O0.i r8, float r9) {
            S.e1 r0 = new S.e1
            p1.G0$a r6 = p312p1.G0.f67799a
            r4 = 0
            r5 = 1
            r2 = 0
            r7 = 10
            r3 = r9
            r1 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            O0.i r8 = r8.d1(r0)
            return r8
    }

    public static O0.i t(O0.i r10, float r11, float r12, int r13) {
            r0 = r13 & 1
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto L8
            r3 = r1
            goto L9
        L8:
            r3 = r11
        L9:
            r11 = r13 & 2
            if (r11 == 0) goto Lf
            r5 = r1
            goto L10
        Lf:
            r5 = r12
        L10:
            S.e1 r2 = new S.e1
            p1.G0$a r8 = p312p1.G0.f67799a
            r4 = 0
            r9 = 10
            r6 = 0
            r7 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            O0.i r10 = r10.d1(r2)
            return r10
    }

    public static final O0.i u(O0.i r4, O0.c.InterfaceC0144c r5, boolean r6) {
            O0.e$b r0 = O0.c.a.f14349k
            boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
            if (r0 == 0) goto Ld
            if (r6 != 0) goto Ld
            S.G1 r5 = S.C2062f1.f18762f
            goto L28
        Ld:
            O0.e$b r0 = O0.c.a.f14348j
            boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
            if (r0 == 0) goto L1a
            if (r6 != 0) goto L1a
            S.G1 r5 = S.C2062f1.f18763g
            goto L28
        L1a:
            S.G1 r0 = new S.G1
            S.G r1 = S.G.Vertical
            S.E1 r2 = new S.E1
            r3 = 0
            r2.<init>(r5, r3)
            r0.<init>(r1, r6, r2, r5)
            r5 = r0
        L28:
            O0.i r4 = r4.d1(r5)
            return r4
    }

    public static /* synthetic */ O0.i v(O0.i r0, O0.e.b r1, int r2) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            O0.e$b r1 = O0.c.a.f14349k
        L6:
            r2 = 0
            O0.i r0 = u(r0, r1, r2)
            return r0
    }

    public static O0.i w(O0.i r3, O0.e r4, int r5) {
            r0 = r5 & 1
            O0.e r1 = O0.c.a.f14343e
            if (r0 == 0) goto L7
            r4 = r1
        L7:
            r5 = r5 & 2
            if (r5 == 0) goto Ld
            r5 = 0
            goto Le
        Ld:
            r5 = 1
        Le:
            boolean r0 = r4.equals(r1)
            if (r0 == 0) goto L19
            if (r5 != 0) goto L19
            S.G1 r4 = S.C2062f1.f18764h
            goto L33
        L19:
            O0.e r0 = O0.c.a.f14339a
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L26
            if (r5 != 0) goto L26
            S.G1 r4 = S.C2062f1.f18765i
            goto L33
        L26:
            S.G1 r0 = new S.G1
            S.G r1 = S.G.Both
            S.F1 r2 = new S.F1
            r2.<init>(r4)
            r0.<init>(r1, r5, r2, r4)
            r4 = r0
        L33:
            O0.i r3 = r3.d1(r4)
            return r3
    }

    public static O0.i x(O0.i r4, int r5) {
            O0.e$a r5 = O0.c.a.f14351n
            boolean r0 = r5.equals(r5)
            if (r0 == 0) goto Lb
            S.G1 r5 = S.C2062f1.f18760d
            goto L24
        Lb:
            O0.e$a r0 = O0.c.a.f14350m
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            S.G1 r5 = S.C2062f1.f18761e
            goto L24
        L16:
            S.G1 r0 = new S.G1
            S.G r1 = S.G.Horizontal
            Ba.b0 r2 = new Ba.b0
            r2.<init>(r5)
            r3 = 0
            r0.<init>(r1, r3, r2, r5)
            r5 = r0
        L24:
            O0.i r4 = r4.d1(r5)
            return r4
    }
}
