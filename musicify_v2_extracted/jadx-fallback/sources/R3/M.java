package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends p509z3.M {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final java.lang.Object f16643s = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f16645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f16646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f16647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f16648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f16649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f16650k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f16651m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f16652n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Bd.c f16653o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p509z3.C7059w f16654p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p509z3.C7059w.f f16655q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Uf.E<p509z3.C7051n> f16656r;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            R3.M.f16643s = r0
            z3.w$c$a r0 = new z3.w$c$a
            r0.<init>()
            z3.w$e$a r1 = new z3.w$e$a
            r1.<init>()
            java.util.List r7 = java.util.Collections.EMPTY_LIST
            Uf.l0 r9 = Uf.l0.f22820e
            z3.w$f$a r12 = new z3.w$f$a
            r12.<init>()
            z3.w$h r2 = p509z3.C7059w.h.f87090d
            android.net.Uri r3 = android.net.Uri.EMPTY
            android.net.Uri r2 = r1.f87052b
            if (r2 == 0) goto L29
            java.util.UUID r2 = r1.f87051a
            if (r2 == 0) goto L27
            goto L29
        L27:
            r2 = 0
            goto L2a
        L29:
            r2 = 1
        L2a:
            F3.m.y(r2)
            if (r3 == 0) goto L49
            z3.w$g r2 = new z3.w$g
            java.util.UUID r4 = r1.f87051a
            if (r4 == 0) goto L3c
            z3.w$e r4 = new z3.w$e
            r4.<init>(r1)
        L3a:
            r5 = r4
            goto L3e
        L3c:
            r4 = 0
            goto L3a
        L3e:
            r8 = 0
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = 0
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
        L49:
            z3.w r1 = new z3.w
            z3.w$d r1 = new z3.w$d
            r1.<init>(r0)
            z3.w$f r0 = new z3.w$f
            r0.<init>(r12)
            z3.y r0 = p509z3.y.f87122L
            return
    }

    public M(long r1, long r3, long r5, long r7, long r9, long r11, boolean r13, boolean r14, boolean r15, Bd.c r16, p509z3.C7059w r17, p509z3.C7059w.f r18, Uf.E r19) {
            r0 = this;
            r0.<init>()
            r0.f16644e = r1
            r0.f16645f = r3
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f16646g = r1
            r0.f16647h = r5
            r0.f16648i = r7
            r0.f16649j = r9
            r0.f16650k = r11
            r0.l = r13
            r0.f16651m = r14
            r0.f16652n = r15
            r1 = r16
            r0.f16653o = r1
            r17.getClass()
            r1 = r17
            r0.f16654p = r1
            r1 = r18
            r0.f16655q = r1
            r1 = r19
            r0.f16656r = r1
            return
    }

    public M(long r21, boolean r23, boolean r24, p509z3.C7059w r25) {
            r20 = this;
            r0 = r25
            if (r24 == 0) goto L9
            z3.w$f r1 = r0.f86991c
        L6:
            r18 = r1
            goto Lb
        L9:
            r1 = 0
            goto L6
        Lb:
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r19 = Uf.l0.f22820e
            r9 = 0
            r11 = 0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
            r15 = 0
            r16 = 0
            r7 = r21
            r5 = r21
            r13 = r23
            r17 = r0
            r0 = r20
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r14, r15, r16, r17, r18, r19)
            return
    }

    @Override // p509z3.M
    public final int b(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = R3.M.f16643s
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La
            r0 = 0
            return r0
        La:
            r0 = -1
            return r0
    }

    @Override // p509z3.M
    public final z3.M.b f(int r11, z3.M.b r12, boolean r13) {
            r10 = this;
            r0 = 1
            F3.m.s(r11, r0)
            if (r13 == 0) goto La
            java.lang.Object r11 = R3.M.f16643s
        L8:
            r2 = r11
            goto Lc
        La:
            r11 = 0
            goto L8
        Lc:
            long r0 = r10.f16649j
            long r6 = -r0
            r12.getClass()
            z3.a r8 = p509z3.C7038a.f86695f
            r9 = 0
            r1 = 0
            r3 = 0
            long r4 = r10.f16647h
            r0 = r12
            r0.i(r1, r2, r3, r4, r6, r8, r9)
            return r0
    }

    @Override // p509z3.M
    public final int h() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p509z3.M
    public final java.lang.Object l(int r1) {
            r0 = this;
            r0 = 1
            F3.m.s(r1, r0)
            java.lang.Object r0 = R3.M.f16643s
            return r0
    }

    @Override // p509z3.M
    public final z3.M.d m(int r26, z3.M.d r27, long r28) {
            r25 = this;
            r0 = r25
            r1 = 1
            r2 = r26
            F3.m.s(r2, r1)
            long r1 = r0.f16650k
            boolean r14 = r0.f16651m
            if (r14 == 0) goto L2d
            boolean r3 = r0.f16652n
            if (r3 != 0) goto L2d
            r3 = 0
            int r3 = (r28 > r3 ? 1 : (r28 == r3 ? 0 : -1))
            if (r3 == 0) goto L2d
            long r3 = r0.f16648i
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L26
        L23:
            r16 = r5
            goto L2f
        L26:
            long r1 = r1 + r28
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2d
            goto L23
        L2d:
            r16 = r1
        L2f:
            java.lang.Object r4 = z3.M.d.f86524r
            r20 = 0
            r21 = 0
            z3.w r5 = r0.f16654p
            Bd.c r6 = r0.f16653o
            long r7 = r0.f16644e
            long r9 = r0.f16645f
            long r11 = r0.f16646g
            boolean r13 = r0.l
            z3.w$f r15 = r0.f16655q
            long r1 = r0.f16648i
            r18 = r1
            long r1 = r0.f16649j
            Uf.E<z3.n> r0 = r0.f16656r
            r3 = r27
            r24 = r0
            r22 = r1
            r3.c(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22, r24)
            return r27
    }

    @Override // p509z3.M
    public final int o() {
            r0 = this;
            r0 = 1
            return r0
    }
}
