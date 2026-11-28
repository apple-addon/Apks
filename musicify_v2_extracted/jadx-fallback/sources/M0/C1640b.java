package M0;

/* JADX INFO: renamed from: M0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1640b extends M0.g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f11865n = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.l<java.lang.Object, kotlin.Unit> f11866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.l<java.lang.Object, kotlin.Unit> f11867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F.L<M0.w> f11869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.util.ArrayList f11870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public M0.l f11871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f11872k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11873m;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            M0.C1640b.f11865n = r0
            return
    }

    public C1640b(long r1, M0.l r3, p308oi.l<java.lang.Object, kotlin.Unit> r4, p308oi.l<java.lang.Object, kotlin.Unit> r5) {
            r0 = this;
            r0.<init>(r1, r3)
            r0.f11866e = r4
            r0.f11867f = r5
            M0.l r1 = M0.l.f11892e
            r0.f11871j = r1
            int[] r1 = M0.C1640b.f11865n
            r0.f11872k = r1
            r1 = 1
            r0.l = r1
            return
    }

    public final void A(long r3) {
            r2 = this;
            java.lang.Object r0 = M0.n.f11908c
            monitor-enter(r0)
            M0.l r1 = r2.f11871j     // Catch: java.lang.Throwable -> Lf
            M0.l r3 = r1.q(r3)     // Catch: java.lang.Throwable -> Lf
            r2.f11871j = r3     // Catch: java.lang.Throwable -> Lf
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return
        Lf:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public void B(F.L<M0.w> r1) {
            r0 = this;
            r0.f11869h = r1
            return
    }

    public M0.C1640b C(p308oi.l<java.lang.Object, kotlin.Unit> r12, p308oi.l<java.lang.Object, kotlin.Unit> r13) {
            r11 = this;
            boolean r0 = r11.f11882c
            if (r0 == 0) goto L9
            java.lang.String r0 = "Cannot use a disposed snapshot"
            p506z0.K0.a(r0)
        L9:
            boolean r0 = r11.f11873m
            if (r0 == 0) goto L17
            int r0 = r11.f11883d
            if (r0 < 0) goto L12
            goto L17
        L12:
            java.lang.String r0 = "Unsupported operation on a disposed or applied snapshot"
            p506z0.K0.b(r0)
        L17:
            long r0 = r11.g()
            r11.A(r0)
            java.lang.Object r1 = M0.n.f11908c
            monitor-enter(r1)
            long r3 = M0.n.f11910e     // Catch: java.lang.Throwable -> L98
            r0 = 1
            long r9 = (long) r0     // Catch: java.lang.Throwable -> L98
            long r5 = r3 + r9
            M0.n.f11910e = r5     // Catch: java.lang.Throwable -> L98
            M0.l r2 = M0.n.f11909d     // Catch: java.lang.Throwable -> L98
            M0.l r2 = r2.q(r3)     // Catch: java.lang.Throwable -> L98
            M0.n.f11909d = r2     // Catch: java.lang.Throwable -> L98
            M0.l r2 = r11.d()     // Catch: java.lang.Throwable -> L98
            M0.l r5 = r2.q(r3)     // Catch: java.lang.Throwable -> L98
            r11.r(r5)     // Catch: java.lang.Throwable -> L98
            r5 = r2
            M0.c r2 = new M0.c     // Catch: java.lang.Throwable -> L98
            long r6 = r11.g()     // Catch: java.lang.Throwable -> L98
            long r6 = r6 + r9
            M0.l r5 = M0.n.d(r5, r6, r3)     // Catch: java.lang.Throwable -> L98
            oi.l r6 = r11.y()     // Catch: java.lang.Throwable -> L98
            oi.l r6 = M0.n.k(r12, r6, r0)     // Catch: java.lang.Throwable -> L98
            oi.l r12 = r11.i()     // Catch: java.lang.Throwable -> L98
            oi.l r7 = M0.n.l(r13, r12)     // Catch: java.lang.Throwable -> L98
            r8 = r11
            r2.<init>(r3, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L98
            monitor-exit(r1)
            boolean r11 = r8.f11873m
            if (r11 != 0) goto L97
            boolean r11 = r8.f11882c
            if (r11 != 0) goto L97
            long r11 = r8.g()
            monitor-enter(r1)
            long r3 = M0.n.f11910e     // Catch: java.lang.Throwable -> L93
            long r5 = r3 + r9
            M0.n.f11910e = r5     // Catch: java.lang.Throwable -> L93
            r8.s(r3)     // Catch: java.lang.Throwable -> L93
            M0.l r13 = M0.n.f11909d     // Catch: java.lang.Throwable -> L93
            long r3 = r8.g()     // Catch: java.lang.Throwable -> L93
            M0.l r13 = r13.q(r3)     // Catch: java.lang.Throwable -> L93
            M0.n.f11909d = r13     // Catch: java.lang.Throwable -> L93
            kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L93
            monitor-exit(r1)
            M0.l r13 = r8.d()
            long r11 = r11 + r9
            long r0 = r8.g()
            M0.l r11 = M0.n.d(r13, r11, r0)
            r8.r(r11)
            return r2
        L93:
            r0 = move-exception
            r11 = r0
            monitor-exit(r1)
            throw r11
        L97:
            return r2
        L98:
            r0 = move-exception
            r11 = r0
            monitor-exit(r1)
            throw r11
    }

    @Override // M0.g
    public final void b() {
            r3 = this;
            M0.l r0 = M0.n.f11909d
            long r1 = r3.g()
            M0.l r0 = r0.e(r1)
            M0.l r3 = r3.f11871j
            M0.l r3 = r0.d(r3)
            M0.n.f11909d = r3
            return
    }

    @Override // M0.g
    public void c() {
            r1 = this;
            boolean r0 = r1.f11882c
            if (r0 != 0) goto La
            super.c()
            r1.l()
        La:
            return
    }

    @Override // M0.g
    public /* bridge */ /* synthetic */ p308oi.l e() {
            r0 = this;
            oi.l r0 = r0.y()
            return r0
    }

    @Override // M0.g
    public boolean f() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // M0.g
    public int h() {
            r0 = this;
            int r0 = r0.f11868g
            return r0
    }

    @Override // M0.g
    public p308oi.l<java.lang.Object, kotlin.Unit> i() {
            r0 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r0.f11867f
            return r0
    }

    @Override // M0.g
    public void k() {
            r1 = this;
            int r0 = r1.l
            int r0 = r0 + 1
            r1.l = r0
            return
    }

    @Override // M0.g
    public void l() {
            r17 = this;
            r0 = r17
            int r1 = r0.l
            if (r1 <= 0) goto L7
            goto Lc
        L7:
            java.lang.String r1 = "no pending nested snapshots"
            p506z0.K0.a(r1)
        Lc:
            int r1 = r0.l
            int r1 = r1 + (-1)
            r0.l = r1
            if (r1 != 0) goto L94
            boolean r1 = r0.f11873m
            if (r1 != 0) goto L94
            F.L r1 = r0.x()
            if (r1 == 0) goto L91
            boolean r2 = r0.f11873m
            if (r2 == 0) goto L27
            java.lang.String r2 = "Unsupported operation on a snapshot that has been applied"
            p506z0.K0.b(r2)
        L27:
            r2 = 0
            r0.B(r2)
            long r2 = r0.g()
            java.lang.Object[] r4 = r1.f3555b
            long[] r1 = r1.f3554a
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L91
            r7 = 0
        L39:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L8c
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L53:
            if (r12 >= r10) goto L8a
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L86
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            M0.w r13 = (M0.w) r13
            M0.y r13 = r13.L()
        L69:
            if (r13 == 0) goto L86
            long r14 = r13.f11955a
            int r16 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r16 == 0) goto L7d
            M0.l r6 = r0.f11871j
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            boolean r6 = p042bi.v.T(r6, r14)
            if (r6 == 0) goto L83
        L7d:
            Ck.J r6 = M0.n.f11906a
            r14 = 0
            r13.f11955a = r14
        L83:
            M0.y r13 = r13.f11956b
            goto L69
        L86:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L53
        L8a:
            if (r10 != r11) goto L91
        L8c:
            if (r7 == r5) goto L91
            int r7 = r7 + 1
            goto L39
        L91:
            r0.a()
        L94:
            return
    }

    @Override // M0.g
    public void m() {
            r1 = this;
            boolean r0 = r1.f11873m
            if (r0 != 0) goto Lc
            boolean r0 = r1.f11882c
            if (r0 == 0) goto L9
            goto Lc
        L9:
            r1.v()
        Lc:
            return
    }

    @Override // M0.g
    public void n(M0.w r2) {
            r1 = this;
            F.L r0 = r1.x()
            if (r0 != 0) goto Ld
            F.L r0 = F.Y.a()
            r1.B(r0)
        Ld:
            r0.d(r2)
            return
    }

    @Override // M0.g
    public final void p() {
            r3 = this;
            int[] r0 = r3.f11872k
            int r0 = r0.length
            r1 = 0
        L4:
            if (r1 >= r0) goto L10
            int[] r2 = r3.f11872k
            r2 = r2[r1]
            M0.n.u(r2)
            int r1 = r1 + 1
            goto L4
        L10:
            r3.o()
            return
    }

    @Override // M0.g
    public void t(int r1) {
            r0 = this;
            r0.f11868g = r1
            return
    }

    @Override // M0.g
    public M0.g u(p308oi.l<java.lang.Object, kotlin.Unit> r12) {
            r11 = this;
            boolean r0 = r11.f11882c
            if (r0 == 0) goto L9
            java.lang.String r0 = "Cannot use a disposed snapshot"
            p506z0.K0.a(r0)
        L9:
            boolean r0 = r11.f11873m
            if (r0 == 0) goto L17
            int r0 = r11.f11883d
            if (r0 < 0) goto L12
            goto L17
        L12:
            java.lang.String r0 = "Unsupported operation on a disposed or applied snapshot"
            p506z0.K0.b(r0)
        L17:
            long r0 = r11.g()
            boolean r2 = r11 instanceof M0.C1639a
            long r2 = r11.g()
            r11.A(r2)
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            long r4 = M0.n.f11910e     // Catch: java.lang.Throwable -> L8c
            r3 = 1
            long r9 = (long) r3     // Catch: java.lang.Throwable -> L8c
            long r6 = r4 + r9
            M0.n.f11910e = r6     // Catch: java.lang.Throwable -> L8c
            M0.l r6 = M0.n.f11909d     // Catch: java.lang.Throwable -> L8c
            M0.l r6 = r6.q(r4)     // Catch: java.lang.Throwable -> L8c
            M0.n.f11909d = r6     // Catch: java.lang.Throwable -> L8c
            r6 = r3
            M0.d r3 = new M0.d     // Catch: java.lang.Throwable -> L8c
            M0.l r7 = r11.d()     // Catch: java.lang.Throwable -> L8c
            long r0 = r0 + r9
            M0.l r0 = M0.n.d(r7, r0, r4)     // Catch: java.lang.Throwable -> L8c
            oi.l r1 = r11.y()     // Catch: java.lang.Throwable -> L8c
            oi.l r7 = M0.n.k(r12, r1, r6)     // Catch: java.lang.Throwable -> L8c
            r8 = r11
            r6 = r0
            r3.<init>(r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r2)
            boolean r11 = r8.f11873m
            if (r11 != 0) goto L8b
            boolean r11 = r8.f11882c
            if (r11 != 0) goto L8b
            long r11 = r8.g()
            monitor-enter(r2)
            long r0 = M0.n.f11910e     // Catch: java.lang.Throwable -> L87
            long r4 = r0 + r9
            M0.n.f11910e = r4     // Catch: java.lang.Throwable -> L87
            r8.s(r0)     // Catch: java.lang.Throwable -> L87
            M0.l r0 = M0.n.f11909d     // Catch: java.lang.Throwable -> L87
            long r4 = r8.g()     // Catch: java.lang.Throwable -> L87
            M0.l r0 = r0.q(r4)     // Catch: java.lang.Throwable -> L87
            M0.n.f11909d = r0     // Catch: java.lang.Throwable -> L87
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L87
            monitor-exit(r2)
            M0.l r0 = r8.d()
            long r11 = r11 + r9
            long r1 = r8.g()
            M0.l r11 = M0.n.d(r0, r11, r1)
            r8.r(r11)
            return r3
        L87:
            r0 = move-exception
            r11 = r0
            monitor-exit(r2)
            throw r11
        L8b:
            return r3
        L8c:
            r0 = move-exception
            r11 = r0
            monitor-exit(r2)
            throw r11
    }

    public final void v() {
            r9 = this;
            long r0 = r9.g()
            r9.A(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            boolean r0 = r9.f11873m
            if (r0 != 0) goto L44
            boolean r0 = r9.f11882c
            if (r0 != 0) goto L44
            long r0 = r9.g()
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            long r3 = M0.n.f11910e     // Catch: java.lang.Throwable -> L41
            r5 = 1
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L41
            long r7 = r3 + r5
            M0.n.f11910e = r7     // Catch: java.lang.Throwable -> L41
            r9.s(r3)     // Catch: java.lang.Throwable -> L41
            M0.l r3 = M0.n.f11909d     // Catch: java.lang.Throwable -> L41
            long r7 = r9.g()     // Catch: java.lang.Throwable -> L41
            M0.l r3 = r3.q(r7)     // Catch: java.lang.Throwable -> L41
            M0.n.f11909d = r3     // Catch: java.lang.Throwable -> L41
            monitor-exit(r2)
            M0.l r2 = r9.d()
            long r0 = r0 + r5
            long r3 = r9.g()
            M0.l r0 = M0.n.d(r2, r0, r3)
            r9.r(r0)
            return
        L41:
            r9 = move-exception
            monitor-exit(r2)
            throw r9
        L44:
            return
    }

    public M0.i w() {
            r23 = this;
            r0 = r23
            r6 = 1
            F.L r3 = r0.x()
            r7 = 0
            if (r3 == 0) goto L1a
            M0.a r1 = M0.n.f11915j
            long r1 = r1.f11881b
            M0.l r4 = M0.n.f11909d
            M0.l r4 = r4.e(r1)
            java.util.HashMap r1 = M0.n.b(r1, r0, r4)
            r4 = r1
            goto L1b
        L1a:
            r4 = r7
        L1b:
            bi.x r1 = p042bi.x.f36258a
            java.lang.Object r8 = M0.n.f11908c
            monitor-enter(r8)
            M0.n.c(r0)     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L59
            int r2 = r3.f3557d     // Catch: java.lang.Throwable -> L56
            if (r2 != 0) goto L2a
            goto L59
        L2a:
            M0.a r9 = M0.n.f11915j     // Catch: java.lang.Throwable -> L56
            long r1 = M0.n.f11910e     // Catch: java.lang.Throwable -> L56
            M0.l r5 = M0.n.f11909d     // Catch: java.lang.Throwable -> L56
            long r10 = r9.f11881b     // Catch: java.lang.Throwable -> L56
            M0.l r5 = r5.e(r10)     // Catch: java.lang.Throwable -> L56
            M0.i r1 = r0.z(r1, r3, r4, r5)     // Catch: java.lang.Throwable -> L56
            M0.i$b r2 = M0.i.b.f11885a     // Catch: java.lang.Throwable -> L56
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Throwable -> L56
            if (r2 != 0) goto L44
            monitor-exit(r8)
            return r1
        L44:
            r0.b()     // Catch: java.lang.Throwable -> L56
            F.L<M0.w> r1 = r9.f11869h     // Catch: java.lang.Throwable -> L56
            Ck.J r2 = M0.n.f11906a     // Catch: java.lang.Throwable -> L56
            M0.n.v(r9, r2)     // Catch: java.lang.Throwable -> L56
            r0.B(r7)     // Catch: java.lang.Throwable -> L56
            r9.f11869h = r7     // Catch: java.lang.Throwable -> L56
            java.lang.Object r2 = M0.n.f11913h     // Catch: java.lang.Throwable -> L56
            goto L74
        L56:
            r0 = move-exception
            goto L171
        L59:
            r0.b()     // Catch: java.lang.Throwable -> L56
            M0.a r2 = M0.n.f11915j     // Catch: java.lang.Throwable -> L56
            F.L<M0.w> r4 = r2.f11869h     // Catch: java.lang.Throwable -> L56
            Ck.J r5 = M0.n.f11906a     // Catch: java.lang.Throwable -> L56
            M0.n.v(r2, r5)     // Catch: java.lang.Throwable -> L56
            if (r4 == 0) goto L72
            boolean r2 = r4.c()     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L72
            java.lang.Object r1 = M0.n.f11913h     // Catch: java.lang.Throwable -> L56
            r2 = r1
            r1 = r4
            goto L74
        L72:
            r2 = r1
            r1 = r7
        L74:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L56
            monitor-exit(r8)
            r0.f11873m = r6
            if (r1 == 0) goto L9b
            B0.e r5 = new B0.e
            r5.<init>(r1)
            boolean r8 = r1.b()
            if (r8 != 0) goto L9b
            r8 = r2
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            r9 = 0
        L8e:
            if (r9 >= r8) goto L9b
            java.lang.Object r10 = r2.get(r9)
            oi.p r10 = (p308oi.p) r10
            r10.invoke(r5, r0)
            int r9 = r9 + r6
            goto L8e
        L9b:
            if (r3 == 0) goto Lbd
            boolean r5 = r3.c()
            if (r5 == 0) goto Lbd
            B0.e r5 = new B0.e
            r5.<init>(r3)
            r8 = r2
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            r9 = 0
        Lb0:
            if (r9 >= r8) goto Lbd
            java.lang.Object r10 = r2.get(r9)
            oi.p r10 = (p308oi.p) r10
            r10.invoke(r5, r0)
            int r9 = r9 + r6
            goto Lb0
        Lbd:
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            r0.p()     // Catch: java.lang.Throwable -> L106
            M0.n.f()     // Catch: java.lang.Throwable -> L106
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r14 = 8
            if (r1 == 0) goto L111
            java.lang.Object[] r15 = r1.f3555b     // Catch: java.lang.Throwable -> L106
            long[] r1 = r1.f3554a     // Catch: java.lang.Throwable -> L106
            int r4 = r1.length     // Catch: java.lang.Throwable -> L106
            int r4 = r4 + (-2)
            if (r4 < 0) goto L111
            r5 = 0
            r16 = 7
            r17 = 128(0x80, double:6.3E-322)
        Ldd:
            r8 = r1[r5]     // Catch: java.lang.Throwable -> L106
            r19 = 255(0xff, double:1.26E-321)
            long r10 = ~r8     // Catch: java.lang.Throwable -> L106
            long r10 = r10 << r16
            long r10 = r10 & r8
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L10d
            int r10 = r5 - r4
            int r10 = ~r10     // Catch: java.lang.Throwable -> L106
            int r10 = r10 >>> 31
            int r10 = 8 - r10
            r11 = 0
        Lf2:
            if (r11 >= r10) goto L10b
            long r21 = r8 & r19
            int r21 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r21 >= 0) goto L108
            int r21 = r5 << 3
            int r21 = r21 + r11
            r21 = r15[r21]     // Catch: java.lang.Throwable -> L106
            M0.w r21 = (M0.w) r21     // Catch: java.lang.Throwable -> L106
            M0.n.q(r21)     // Catch: java.lang.Throwable -> L106
            goto L108
        L106:
            r0 = move-exception
            goto L16f
        L108:
            long r8 = r8 >> r14
            int r11 = r11 + r6
            goto Lf2
        L10b:
            if (r10 != r14) goto L117
        L10d:
            if (r5 == r4) goto L117
            int r5 = r5 + r6
            goto Ldd
        L111:
            r16 = 7
            r17 = 128(0x80, double:6.3E-322)
            r19 = 255(0xff, double:1.26E-321)
        L117:
            if (r3 == 0) goto L151
            java.lang.Object[] r1 = r3.f3555b     // Catch: java.lang.Throwable -> L106
            long[] r3 = r3.f3554a     // Catch: java.lang.Throwable -> L106
            int r4 = r3.length     // Catch: java.lang.Throwable -> L106
            int r4 = r4 + (-2)
            if (r4 < 0) goto L151
            r5 = 0
        L123:
            r8 = r3[r5]     // Catch: java.lang.Throwable -> L106
            long r10 = ~r8     // Catch: java.lang.Throwable -> L106
            long r10 = r10 << r16
            long r10 = r10 & r8
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L14d
            int r10 = r5 - r4
            int r10 = ~r10     // Catch: java.lang.Throwable -> L106
            int r10 = r10 >>> 31
            int r10 = 8 - r10
            r11 = 0
        L136:
            if (r11 >= r10) goto L14b
            long r21 = r8 & r19
            int r15 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r15 >= 0) goto L148
            int r15 = r5 << 3
            int r15 = r15 + r11
            r15 = r1[r15]     // Catch: java.lang.Throwable -> L106
            M0.w r15 = (M0.w) r15     // Catch: java.lang.Throwable -> L106
            M0.n.q(r15)     // Catch: java.lang.Throwable -> L106
        L148:
            long r8 = r8 >> r14
            int r11 = r11 + r6
            goto L136
        L14b:
            if (r10 != r14) goto L151
        L14d:
            if (r5 == r4) goto L151
            int r5 = r5 + r6
            goto L123
        L151:
            java.util.ArrayList r1 = r0.f11870i     // Catch: java.lang.Throwable -> L106
            if (r1 == 0) goto L167
            int r3 = r1.size()     // Catch: java.lang.Throwable -> L106
            r4 = 0
        L15a:
            if (r4 >= r3) goto L167
            java.lang.Object r5 = r1.get(r4)     // Catch: java.lang.Throwable -> L106
            M0.w r5 = (M0.w) r5     // Catch: java.lang.Throwable -> L106
            M0.n.q(r5)     // Catch: java.lang.Throwable -> L106
            int r4 = r4 + r6
            goto L15a
        L167:
            r0.f11870i = r7     // Catch: java.lang.Throwable -> L106
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L106
            monitor-exit(r2)
            M0.i$b r0 = M0.i.b.f11885a
            return r0
        L16f:
            monitor-exit(r2)
            throw r0
        L171:
            monitor-exit(r8)
            throw r0
    }

    public F.L<M0.w> x() {
            r0 = this;
            F.L<M0.w> r0 = r0.f11869h
            return r0
    }

    public p308oi.l<java.lang.Object, kotlin.Unit> y() {
            r0 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r0.f11866e
            return r0
    }

    public final M0.i z(long r29, F.L r31, java.util.HashMap r32, M0.l r33) {
            r28 = this;
            r0 = r28
            r1 = r29
            r3 = r31
            r4 = r32
            M0.l r6 = r0.d()
            long r7 = r0.g()
            M0.l r6 = r6.q(r7)
            M0.l r7 = r0.f11871j
            M0.l r6 = r6.g(r7)
            java.lang.Object[] r7 = r3.f3555b
            long[] r8 = r3.f3554a
            int r9 = r8.length
            int r9 = r9 + (-2)
            if (r9 < 0) goto L16d
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
        L27:
            r10 = r8[r12]
            r17 = r6
            long r5 = ~r10
            r18 = 7
            long r5 = r5 << r18
            long r5 = r5 & r10
            r18 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r18
            int r5 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r5 == 0) goto L153
            int r5 = r12 - r9
            int r5 = ~r5
            int r5 = r5 >>> 31
            r6 = 8
            int r5 = 8 - r5
            r18 = r15
            r15 = 0
        L48:
            if (r15 >= r5) goto L145
            r19 = 255(0xff, double:1.26E-321)
            long r19 = r10 & r19
            r21 = 128(0x80, double:6.3E-322)
            int r19 = (r19 > r21 ? 1 : (r19 == r21 ? 0 : -1))
            if (r19 >= 0) goto L126
            int r19 = r12 << 3
            int r19 = r19 + r15
            r19 = r7[r19]
            r20 = r6
            r6 = r19
            M0.w r6 = (M0.w) r6
            r19 = r7
            M0.y r7 = r6.L()
            r21 = r8
            r22 = r10
            r8 = r33
            M0.y r10 = M0.n.s(r7, r1, r8)
            if (r10 != 0) goto L7a
            r11 = r13
            r24 = r14
            r25 = r17
        L77:
            r17 = r15
            goto L9a
        L7a:
            r11 = r13
            r24 = r14
            long r13 = r0.g()
            r8 = r17
            M0.y r13 = M0.n.s(r7, r13, r8)
            if (r13 != 0) goto L8c
            r25 = r8
            goto L77
        L8c:
            r17 = r15
            long r14 = r13.f11955a
            r25 = r8
            r26 = r14
            r8 = 1
            long r14 = (long) r8
            int r8 = (r26 > r14 ? 1 : (r26 == r14 ? 0 : -1))
            if (r8 != 0) goto L9c
        L9a:
            goto L11e
        L9c:
            boolean r8 = r10.equals(r13)
            if (r8 != 0) goto L11e
            long r14 = r0.g()
            M0.l r8 = r0.d()
            M0.y r7 = M0.n.s(r7, r14, r8)
            if (r7 == 0) goto L122
            if (r4 == 0) goto Lba
            java.lang.Object r8 = r4.get(r10)
            M0.y r8 = (M0.y) r8
            if (r8 != 0) goto Lbe
        Lba:
            M0.y r8 = r6.u(r13, r10, r7)
        Lbe:
            if (r8 != 0) goto Lc6
            M0.i$a r1 = new M0.i$a
            r1.<init>(r0)
            return r1
        Lc6:
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L11e
            boolean r7 = r8.equals(r10)
            if (r7 == 0) goto Lf9
            if (r11 != 0) goto Lda
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            goto Ldb
        Lda:
            r13 = r11
        Ldb:
            long r7 = r0.g()
            M0.y r7 = r10.c(r7)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r6, r7)
            r13.add(r8)
            if (r24 != 0) goto Lf3
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            goto Lf5
        Lf3:
            r14 = r24
        Lf5:
            r14.add(r6)
            goto L135
        Lf9:
            if (r11 != 0) goto L101
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r11 = r7
        L101:
            boolean r7 = r8.equals(r13)
            if (r7 != 0) goto L10d
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r6, r8)
            goto L11b
        L10d:
            long r7 = r0.g()
            M0.y r7 = r13.c(r7)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r6, r7)
            r7 = r8
        L11b:
            r11.add(r7)
        L11e:
            r13 = r11
            r14 = r24
            goto L135
        L122:
            M0.n.r()
            throw r18
        L126:
            r20 = r6
            r19 = r7
            r21 = r8
            r22 = r10
            r11 = r13
            r24 = r14
            r25 = r17
            r17 = r15
        L135:
            long r10 = r22 >> r20
            r16 = 1
            int r15 = r17 + 1
            r7 = r19
            r6 = r20
            r8 = r21
            r17 = r25
            goto L48
        L145:
            r19 = r7
            r21 = r8
            r11 = r13
            r24 = r14
            r25 = r17
            r16 = 1
            if (r5 != r6) goto L173
            goto L15d
        L153:
            r19 = r7
            r21 = r8
            r18 = r15
            r25 = r17
            r16 = 1
        L15d:
            if (r12 == r9) goto L16b
            int r12 = r12 + 1
            r15 = r18
            r7 = r19
            r8 = r21
            r6 = r25
            goto L27
        L16b:
            r10 = r13
            goto L172
        L16d:
            r18 = 0
            r10 = r18
            r14 = r10
        L172:
            r13 = r10
        L173:
            if (r13 == 0) goto L1aa
            r0.v()
            int r4 = r13.size()
            r5 = 0
        L17d:
            if (r5 >= r4) goto L1aa
            java.lang.Object r6 = r13.get(r5)
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r7 = r6.component1()
            M0.w r7 = (M0.w) r7
            java.lang.Object r6 = r6.component2()
            M0.y r6 = (M0.y) r6
            r6.f11955a = r1
            java.lang.Object r8 = M0.n.f11908c
            monitor-enter(r8)
            M0.y r9 = r7.L()     // Catch: java.lang.Throwable -> L1a7
            r6.f11956b = r9     // Catch: java.lang.Throwable -> L1a7
            r7.d(r6)     // Catch: java.lang.Throwable -> L1a7
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a7
            monitor-exit(r8)
            r16 = 1
            int r5 = r5 + 1
            goto L17d
        L1a7:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        L1aa:
            if (r14 == 0) goto L1cc
            int r1 = r14.size()
            r11 = 0
        L1b1:
            if (r11 >= r1) goto L1c1
            java.lang.Object r2 = r14.get(r11)
            M0.w r2 = (M0.w) r2
            r3.l(r2)
            r16 = 1
            int r11 = r11 + 1
            goto L1b1
        L1c1:
            java.util.ArrayList r1 = r0.f11870i
            if (r1 != 0) goto L1c6
            goto L1ca
        L1c6:
            java.util.ArrayList r14 = p042bi.v.u0(r14, r1)
        L1ca:
            r0.f11870i = r14
        L1cc:
            M0.i$b r0 = M0.i.b.f11885a
            return r0
    }
}
