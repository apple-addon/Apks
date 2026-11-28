package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ck.J f11906a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.p<M0.g> f11907b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f11908c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static M0.l f11909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f11910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M0.j f11911f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bd.b f11912g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static java.lang.Object f11913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static java.lang.Object f11914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final M0.C1639a f11915j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final H0.a f11916k = null;

    static {
            Ck.J r0 = new Ck.J
            r1 = 1
            r0.<init>(r1)
            M0.n.f11906a = r0
            H0.p r0 = new H0.p
            r0.<init>()
            M0.n.f11907b = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            M0.n.f11908c = r0
            M0.l r4 = M0.l.f11892e
            M0.n.f11909d = r4
            r0 = 1
            long r0 = (long) r0
            long r2 = r0 + r0
            M0.n.f11910e = r2
            M0.j r2 = new M0.j
            r2.<init>()
            r3 = 16
            long[] r5 = new long[r3]
            r2.f11887b = r5
            int[] r5 = new int[r3]
            r2.f11888c = r5
            int[] r5 = new int[r3]
            r7 = 0
            r6 = r7
        L33:
            if (r6 >= r3) goto L3b
            int r8 = r6 + 1
            r5[r6] = r8
            r6 = r8
            goto L33
        L3b:
            r2.f11889d = r5
            M0.n.f11911f = r2
            Bd.b r2 = new Bd.b
            r2.<init>()
            int[] r5 = new int[r3]
            r2.f1239c = r5
            H0.t[] r3 = new H0.t[r3]
            r2.f1240d = r3
            M0.n.f11912g = r2
            bi.x r2 = p042bi.x.f36258a
            M0.n.f11913h = r2
            M0.n.f11914i = r2
            long r2 = M0.n.f11910e
            long r0 = r0 + r2
            M0.n.f11910e = r0
            M0.a r1 = new M0.a
            I.g1 r6 = new I.g1
            r0 = 1
            r6.<init>(r0)
            r5 = 0
            r1.<init>(r2, r4, r5, r6)
            M0.l r0 = M0.n.f11909d
            long r2 = r1.f11881b
            M0.l r0 = r0.q(r2)
            M0.n.f11909d = r0
            M0.n.f11915j = r1
            H0.a r0 = new H0.a
            r0.<init>(r7)
            M0.n.f11916k = r0
            return
    }

    public static final void a() {
            Ck.J r0 = M0.n.f11906a
            e(r0)
            return
    }

    public static final java.util.HashMap b(long r22, M0.C1640b r24, M0.l r25) {
            F.L r0 = r24.x()
            if (r0 != 0) goto La
        L6:
            r17 = 0
            goto Ldf
        La:
            long r2 = r24.g()
            M0.l r4 = r24.d()
            M0.l r4 = r4.q(r2)
            r5 = r24
            M0.l r6 = r5.f11871j
            M0.l r4 = r4.g(r6)
            java.lang.Object[] r6 = r0.f3555b
            long[] r0 = r0.f3554a
            int r7 = r0.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L6
            r9 = 0
            r10 = 0
        L29:
            r11 = r0[r9]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto Lca
            int r13 = r9 - r7
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L43:
            if (r15 >= r13) goto Lbd
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto La3
            int r16 = r9 << 3
            int r16 = r16 + r15
            r16 = r6[r16]
            r17 = 0
            r1 = r16
            M0.w r1 = (M0.w) r1
            M0.y r8 = r1.L()
            r20 = r0
            r18 = r14
            r19 = r15
            r14 = r22
            r0 = r25
            M0.y r5 = s(r8, r14, r0)
            if (r5 != 0) goto L70
            goto L76
        L70:
            M0.y r0 = s(r8, r2, r4)
            if (r0 != 0) goto L77
        L76:
            goto La0
        L77:
            boolean r21 = r5.equals(r0)
            if (r21 != 0) goto La0
            r21 = r4
            M0.l r4 = r24.d()
            M0.y r4 = s(r8, r2, r4)
            if (r4 == 0) goto L9c
            M0.y r0 = r1.u(r0, r5, r4)
            if (r0 == 0) goto Ldf
            if (r10 != 0) goto L96
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
        L96:
            r1 = r10
            r10.put(r5, r0)
            r10 = r1
            goto Laf
        L9c:
            r()
            throw r17
        La0:
            r21 = r4
            goto Laf
        La3:
            r20 = r0
            r21 = r4
            r18 = r14
            r19 = r15
            r17 = 0
            r14 = r22
        Laf:
            long r11 = r11 >> r18
            int r0 = r19 + 1
            r5 = r24
            r15 = r0
            r14 = r18
            r0 = r20
            r4 = r21
            goto L43
        Lbd:
            r20 = r0
            r21 = r4
            r0 = r14
            r17 = 0
            r14 = r22
            if (r13 != r0) goto Lc9
            goto Ld2
        Lc9:
            return r10
        Lca:
            r14 = r22
            r20 = r0
            r21 = r4
            r17 = 0
        Ld2:
            if (r9 == r7) goto Lde
            int r9 = r9 + 1
            r5 = r24
            r0 = r20
            r4 = r21
            goto L29
        Lde:
            return r10
        Ldf:
            return r17
    }

    public static final void c(M0.g r3) {
            M0.l r0 = M0.n.f11909d
            long r1 = r3.g()
            boolean r0 = r0.f(r1)
            if (r0 != 0) goto L6a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Snapshot is not open: snapshotId="
            r0.<init>(r1)
            long r1 = r3.g()
            r0.append(r1)
            java.lang.String r1 = ", disposed="
            r0.append(r1)
            boolean r1 = r3.f11882c
            r0.append(r1)
            java.lang.String r1 = ", applied="
            r0.append(r1)
            boolean r1 = r3 instanceof M0.C1640b
            if (r1 == 0) goto L30
            M0.b r3 = (M0.C1640b) r3
            goto L31
        L30:
            r3 = 0
        L31:
            if (r3 == 0) goto L3a
            boolean r3 = r3.f11873m
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L3c
        L3a:
            java.lang.String r3 = "read-only"
        L3c:
            r0.append(r3)
            java.lang.String r3 = ", lowestPin="
            r0.append(r3)
            java.lang.Object r3 = M0.n.f11908c
            monitor-enter(r3)
            M0.j r1 = M0.n.f11911f     // Catch: java.lang.Throwable -> L67
            int r2 = r1.f11886a     // Catch: java.lang.Throwable -> L67
            if (r2 <= 0) goto L53
            long[] r1 = r1.f11887b     // Catch: java.lang.Throwable -> L67
            r2 = 0
            r1 = r1[r2]     // Catch: java.lang.Throwable -> L67
            goto L55
        L53:
            r1 = -1
        L55:
            monitor-exit(r3)
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L67:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L6a:
            return
    }

    public static final M0.l d(M0.l r2, long r3, long r5) {
        L0:
            int r0 = kotlin.jvm.internal.l.i(r3, r5)
            if (r0 >= 0) goto Le
            M0.l r2 = r2.q(r3)
            r0 = 1
            long r0 = (long) r0
            long r3 = r3 + r0
            goto L0
        Le:
            return r2
    }

    public static final <T> T e(p308oi.l<? super M0.l, ? extends T> r17) {
            r0 = 1
            M0.a r1 = M0.n.f11915j
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            F.L<M0.w> r3 = r1.f11869h     // Catch: java.lang.Throwable -> L12
            if (r3 == 0) goto Lf
            H0.a r4 = M0.n.f11916k     // Catch: java.lang.Throwable -> L12
            r4.addAndGet(r0)     // Catch: java.lang.Throwable -> L12
        Lf:
            r4 = r17
            goto L15
        L12:
            r0 = move-exception
            goto L9b
        L15:
            java.lang.Object r4 = v(r1, r4)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)
            r2 = 0
            if (r3 == 0) goto L48
            r5 = -1
            java.lang.Object r6 = M0.n.f11913h     // Catch: java.lang.Throwable -> L3a
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7     // Catch: java.lang.Throwable -> L3a
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L3a
            r8 = r2
        L28:
            if (r8 >= r7) goto L3c
            java.lang.Object r9 = r6.get(r8)     // Catch: java.lang.Throwable -> L3a
            oi.p r9 = (p308oi.p) r9     // Catch: java.lang.Throwable -> L3a
            B0.e r10 = new B0.e     // Catch: java.lang.Throwable -> L3a
            r10.<init>(r3)     // Catch: java.lang.Throwable -> L3a
            r9.invoke(r10, r1)     // Catch: java.lang.Throwable -> L3a
            int r8 = r8 + r0
            goto L28
        L3a:
            r0 = move-exception
            goto L42
        L3c:
            H0.a r1 = M0.n.f11916k
            r1.addAndGet(r5)
            goto L48
        L42:
            H0.a r1 = M0.n.f11916k
            r1.addAndGet(r5)
            throw r0
        L48:
            java.lang.Object r1 = M0.n.f11908c
            monitor-enter(r1)
            f()     // Catch: java.lang.Throwable -> L8a
            if (r3 == 0) goto L97
            java.lang.Object[] r5 = r3.f3555b     // Catch: java.lang.Throwable -> L8a
            long[] r3 = r3.f3554a     // Catch: java.lang.Throwable -> L8a
            int r6 = r3.length     // Catch: java.lang.Throwable -> L8a
            int r6 = r6 + (-2)
            if (r6 < 0) goto L95
            r7 = r2
        L5a:
            r8 = r3[r7]     // Catch: java.lang.Throwable -> L8a
            long r10 = ~r8     // Catch: java.lang.Throwable -> L8a
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L91
            int r10 = r7 - r6
            int r10 = ~r10     // Catch: java.lang.Throwable -> L8a
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r2
        L74:
            if (r12 >= r10) goto L8f
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L8c
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r5[r13]     // Catch: java.lang.Throwable -> L8a
            M0.w r13 = (M0.w) r13     // Catch: java.lang.Throwable -> L8a
            q(r13)     // Catch: java.lang.Throwable -> L8a
            goto L8c
        L8a:
            r0 = move-exception
            goto L99
        L8c:
            long r8 = r8 >> r11
            int r12 = r12 + r0
            goto L74
        L8f:
            if (r10 != r11) goto L95
        L91:
            if (r7 == r6) goto L95
            int r7 = r7 + r0
            goto L5a
        L95:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L8a
        L97:
            monitor-exit(r1)
            return r4
        L99:
            monitor-exit(r1)
            throw r0
        L9b:
            monitor-exit(r2)
            throw r0
    }

    public static final void f() {
            Bd.b r0 = M0.n.f11912g
            int r1 = r0.f1238b
            r2 = 0
            r3 = r2
            r4 = r3
        L7:
            r5 = 0
            if (r3 >= r1) goto L35
            java.lang.Object r6 = r0.f1240d
            H0.t[] r6 = (H0.t[]) r6
            r6 = r6[r3]
            if (r6 == 0) goto L16
            java.lang.Object r5 = r6.get()
        L16:
            if (r5 == 0) goto L32
            M0.w r5 = (M0.w) r5
            boolean r5 = p(r5)
            if (r5 == 0) goto L32
            if (r4 == r3) goto L30
            java.lang.Object r5 = r0.f1240d
            H0.t[] r5 = (H0.t[]) r5
            r5[r4] = r6
            java.io.Serializable r5 = r0.f1239c
            int[] r5 = (int[]) r5
            r6 = r5[r3]
            r5[r4] = r6
        L30:
            int r4 = r4 + 1
        L32:
            int r3 = r3 + 1
            goto L7
        L35:
            r3 = r4
        L36:
            if (r3 >= r1) goto L47
            java.lang.Object r6 = r0.f1240d
            H0.t[] r6 = (H0.t[]) r6
            r6[r3] = r5
            java.io.Serializable r6 = r0.f1239c
            int[] r6 = (int[]) r6
            r6[r3] = r2
            int r3 = r3 + 1
            goto L36
        L47:
            if (r4 == r1) goto L4b
            r0.f1238b = r4
        L4b:
            return
    }

    public static final M0.g g(M0.g r8, p308oi.l<java.lang.Object, kotlin.Unit> r9, boolean r10) {
            boolean r0 = r8 instanceof M0.C1640b
            if (r0 != 0) goto Le
            if (r8 != 0) goto L7
            goto Le
        L7:
            M0.B r0 = new M0.B
            r1 = 0
            r0.<init>(r8, r9, r1, r10)
            return r0
        Le:
            M0.A r2 = new M0.A
            if (r0 == 0) goto L16
            M0.b r8 = (M0.C1640b) r8
        L14:
            r3 = r8
            goto L18
        L16:
            r8 = 0
            goto L14
        L18:
            r5 = 0
            r6 = 0
            r4 = r9
            r7 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
    }

    public static final <T extends M0.y> T h(T r4) {
            M0.g r0 = j()
            long r1 = r0.g()
            M0.l r0 = r0.d()
            M0.y r0 = s(r4, r1, r0)
            if (r0 != 0) goto L31
            java.lang.Object r0 = M0.n.f11908c
            monitor-enter(r0)
            M0.g r1 = j()     // Catch: java.lang.Throwable -> L2e
            long r2 = r1.g()     // Catch: java.lang.Throwable -> L2e
            M0.l r1 = r1.d()     // Catch: java.lang.Throwable -> L2e
            M0.y r4 = s(r4, r2, r1)     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r0)
            if (r4 == 0) goto L29
            return r4
        L29:
            r()
            r4 = 0
            throw r4
        L2e:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        L31:
            return r0
    }

    public static final <T extends M0.y> T i(T r3, M0.g r4) {
            long r0 = r4.g()
            M0.l r2 = r4.d()
            M0.y r0 = s(r3, r0, r2)
            if (r0 != 0) goto L29
            java.lang.Object r0 = M0.n.f11908c
            monitor-enter(r0)
            long r1 = r4.g()     // Catch: java.lang.Throwable -> L26
            M0.l r4 = r4.d()     // Catch: java.lang.Throwable -> L26
            M0.y r3 = s(r3, r1, r4)     // Catch: java.lang.Throwable -> L26
            monitor-exit(r0)
            if (r3 == 0) goto L21
            return r3
        L21:
            r()
            r3 = 0
            throw r3
        L26:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        L29:
            return r0
    }

    public static final M0.g j() {
            H0.p<M0.g> r0 = M0.n.f11907b
            java.lang.Object r0 = r0.a()
            M0.g r0 = (M0.g) r0
            if (r0 != 0) goto Lc
            M0.a r0 = M0.n.f11915j
        Lc:
            return r0
    }

    public static final p308oi.l<java.lang.Object, kotlin.Unit> k(p308oi.l<java.lang.Object, kotlin.Unit> r1, p308oi.l<java.lang.Object, kotlin.Unit> r2, boolean r3) {
            if (r3 == 0) goto L3
            goto L4
        L3:
            r2 = 0
        L4:
            if (r1 == 0) goto L11
            if (r2 == 0) goto L11
            if (r1 == r2) goto L11
            Ck.I r3 = new Ck.I
            r0 = 1
            r3.<init>(r1, r0, r2)
            return r3
        L11:
            if (r1 != 0) goto L14
            return r2
        L14:
            return r1
    }

    public static final p308oi.l<java.lang.Object, kotlin.Unit> l(p308oi.l<java.lang.Object, kotlin.Unit> r2, p308oi.l<java.lang.Object, kotlin.Unit> r3) {
            if (r2 == 0) goto Ld
            if (r3 == 0) goto Ld
            if (r2 == r3) goto Ld
            M0.m r0 = new M0.m
            r1 = 0
            r0.<init>(r2, r1, r3)
            return r0
        Ld:
            if (r2 != 0) goto L10
            return r3
        L10:
            return r2
    }

    public static final <T extends M0.y> T m(T r11, M0.w r12) {
            M0.y r0 = r12.L()
            long r1 = M0.n.f11910e
            M0.j r3 = M0.n.f11911f
            int r4 = r3.f11886a
            if (r4 <= 0) goto L11
            long[] r1 = r3.f11887b
            r2 = 0
            r1 = r1[r2]
        L11:
            r3 = 1
            long r3 = (long) r3
            long r1 = r1 - r3
            M0.l r3 = M0.l.f11892e
            r4 = 0
            r5 = r4
        L18:
            if (r0 == 0) goto L48
            long r6 = r0.f11955a
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 != 0) goto L23
            goto L41
        L23:
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 == 0) goto L45
            int r8 = kotlin.jvm.internal.l.i(r6, r1)
            if (r8 > 0) goto L45
            boolean r6 = r3.f(r6)
            if (r6 != 0) goto L45
            if (r5 != 0) goto L37
            r5 = r0
            goto L45
        L37:
            long r1 = r0.f11955a
            long r3 = r5.f11955a
            int r1 = kotlin.jvm.internal.l.i(r1, r3)
            if (r1 >= 0) goto L43
        L41:
            r4 = r0
            goto L48
        L43:
            r4 = r5
            goto L48
        L45:
            M0.y r0 = r0.f11956b
            goto L18
        L48:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r4 == 0) goto L52
            r4.f11955a = r0
            return r4
        L52:
            M0.y r11 = r11.c(r0)
            M0.y r0 = r12.L()
            r11.f11956b = r0
            r12.d(r11)
            return r11
    }

    public static final void n(M0.g r1, M0.w r2) {
            int r0 = r1.h()
            int r0 = r0 + 1
            r1.t(r0)
            oi.l r1 = r1.i()
            if (r1 == 0) goto L12
            r1.invoke(r2)
        L12:
            return
    }

    public static final M0.y o(M0.y r4, M0.x r5, M0.g r6, M0.y r7) {
            boolean r0 = r6.f()
            if (r0 == 0) goto L9
            r6.n(r5)
        L9:
            long r0 = r6.g()
            long r2 = r7.f11955a
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L14
            return r7
        L14:
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            M0.y r4 = m(r4, r5)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r2)
            r4.f11955a = r0
            long r0 = r7.f11955a
            r7 = 1
            long r2 = (long) r7
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 == 0) goto L29
            r6.n(r5)
        L29:
            return r4
        L2a:
            r4 = move-exception
            monitor-exit(r2)
            throw r4
    }

    public static final boolean p(M0.w r15) {
            M0.y r0 = r15.L()
            long r1 = M0.n.f11910e
            M0.j r3 = M0.n.f11911f
            int r4 = r3.f11886a
            r5 = 0
            if (r4 <= 0) goto L11
            long[] r1 = r3.f11887b
            r1 = r1[r5]
        L11:
            r3 = 0
            r4 = r3
            r6 = r5
        L14:
            if (r0 == 0) goto L65
            long r7 = r0.f11955a
            r9 = 0
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 == 0) goto L62
            int r7 = kotlin.jvm.internal.l.i(r7, r1)
            if (r7 >= 0) goto L60
            if (r3 != 0) goto L2a
            int r6 = r6 + 1
            r3 = r0
            goto L62
        L2a:
            long r7 = r0.f11955a
            long r11 = r3.f11955a
            int r7 = kotlin.jvm.internal.l.i(r7, r11)
            if (r7 >= 0) goto L37
            r7 = r3
            r3 = r0
            goto L38
        L37:
            r7 = r0
        L38:
            if (r4 != 0) goto L59
            M0.y r4 = r15.L()
            r8 = r4
        L3f:
            if (r4 == 0) goto L58
            long r11 = r4.f11955a
            int r11 = kotlin.jvm.internal.l.i(r11, r1)
            if (r11 < 0) goto L4a
            goto L59
        L4a:
            long r11 = r8.f11955a
            long r13 = r4.f11955a
            int r11 = kotlin.jvm.internal.l.i(r11, r13)
            if (r11 >= 0) goto L55
            r8 = r4
        L55:
            M0.y r4 = r4.f11956b
            goto L3f
        L58:
            r4 = r8
        L59:
            r3.f11955a = r9
            r3.a(r4)
            r3 = r7
            goto L62
        L60:
            int r6 = r6 + 1
        L62:
            M0.y r0 = r0.f11956b
            goto L14
        L65:
            r15 = 1
            if (r6 <= r15) goto L69
            return r15
        L69:
            return r5
    }

    public static final void q(M0.w r10) {
            boolean r0 = p(r10)
            if (r0 == 0) goto Leb
            Bd.b r0 = M0.n.f11912g
            int r1 = r0.f1238b
            int r2 = java.lang.System.identityHashCode(r10)
            r3 = 0
            r4 = -1
            if (r1 <= 0) goto L94
            int r5 = r0.f1238b
            int r5 = r5 + (-1)
            r6 = r3
        L17:
            if (r6 > r5) goto L8e
            int r7 = r6 + r5
            int r7 = r7 >>> 1
            java.io.Serializable r8 = r0.f1239c
            int[] r8 = (int[]) r8
            r8 = r8[r7]
            if (r8 >= r2) goto L28
            int r6 = r7 + 1
            goto L17
        L28:
            if (r8 <= r2) goto L2d
            int r5 = r7 + (-1)
            goto L17
        L2d:
            java.lang.Object r5 = r0.f1240d
            H0.t[] r5 = (H0.t[]) r5
            r5 = r5[r7]
            r6 = 0
            if (r5 == 0) goto L3b
            java.lang.Object r5 = r5.get()
            goto L3c
        L3b:
            r5 = r6
        L3c:
            if (r10 != r5) goto L40
        L3e:
            r4 = r7
            goto L91
        L40:
            int r5 = r7 + (-1)
        L42:
            if (r4 >= r5) goto L62
            java.io.Serializable r8 = r0.f1239c
            int[] r8 = (int[]) r8
            r8 = r8[r5]
            if (r8 == r2) goto L4d
            goto L62
        L4d:
            java.lang.Object r8 = r0.f1240d
            H0.t[] r8 = (H0.t[]) r8
            r8 = r8[r5]
            if (r8 == 0) goto L5a
            java.lang.Object r8 = r8.get()
            goto L5b
        L5a:
            r8 = r6
        L5b:
            if (r8 != r10) goto L5f
            r4 = r5
            goto L91
        L5f:
            int r5 = r5 + (-1)
            goto L42
        L62:
            int r7 = r7 + 1
            int r4 = r0.f1238b
        L66:
            if (r7 >= r4) goto L88
            java.io.Serializable r5 = r0.f1239c
            int[] r5 = (int[]) r5
            r5 = r5[r7]
            if (r5 == r2) goto L74
            int r7 = r7 + 1
            int r4 = -r7
            goto L91
        L74:
            java.lang.Object r5 = r0.f1240d
            H0.t[] r5 = (H0.t[]) r5
            r5 = r5[r7]
            if (r5 == 0) goto L81
            java.lang.Object r5 = r5.get()
            goto L82
        L81:
            r5 = r6
        L82:
            if (r5 != r10) goto L85
            goto L3e
        L85:
            int r7 = r7 + 1
            goto L66
        L88:
            int r4 = r0.f1238b
            int r4 = r4 + 1
            int r4 = -r4
            goto L91
        L8e:
            int r6 = r6 + 1
            int r4 = -r6
        L91:
            if (r4 < 0) goto L94
            goto Leb
        L94:
            int r4 = r4 + 1
            int r4 = -r4
            java.lang.Object r5 = r0.f1240d
            H0.t[] r5 = (H0.t[]) r5
            int r6 = r5.length
            if (r1 != r6) goto Lc6
            int r6 = r6 * 2
            H0.t[] r7 = new H0.t[r6]
            int[] r6 = new int[r6]
            int r8 = r4 + 1
            int r9 = r1 - r4
            java.lang.System.arraycopy(r5, r4, r7, r8, r9)
            java.lang.Object r5 = r0.f1240d
            H0.t[] r5 = (H0.t[]) r5
            java.lang.System.arraycopy(r5, r3, r7, r3, r4)
            java.io.Serializable r5 = r0.f1239c
            int[] r5 = (int[]) r5
            p242la.C5335f0.f(r8, r4, r1, r5, r6)
            java.io.Serializable r1 = r0.f1239c
            int[] r1 = (int[]) r1
            r5 = 6
            p242la.C5335f0.k(r3, r4, r5, r1, r6)
            r0.f1240d = r7
            r0.f1239c = r6
            goto Ld4
        Lc6:
            int r3 = r4 + 1
            int r6 = r1 - r4
            java.lang.System.arraycopy(r5, r4, r5, r3, r6)
            java.io.Serializable r5 = r0.f1239c
            int[] r5 = (int[]) r5
            p242la.C5335f0.f(r3, r4, r1, r5, r5)
        Ld4:
            java.lang.Object r1 = r0.f1240d
            H0.t[] r1 = (H0.t[]) r1
            H0.t r3 = new H0.t
            r3.<init>(r10)
            r1[r4] = r3
            java.io.Serializable r10 = r0.f1239c
            int[] r10 = (int[]) r10
            r10[r4] = r2
            int r10 = r0.f1238b
            int r10 = r10 + 1
            r0.f1238b = r10
        Leb:
            return
    }

    public static final void r() {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied"
            r0.<init>(r1)
            throw r0
    }

    public static final <T extends M0.y> T s(T r6, long r7, M0.l r9) {
            r0 = 0
            r1 = r0
        L2:
            if (r6 == 0) goto L29
            long r2 = r6.f11955a
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L26
            int r4 = kotlin.jvm.internal.l.i(r2, r7)
            if (r4 > 0) goto L26
            boolean r2 = r9.f(r2)
            if (r2 != 0) goto L26
            if (r1 != 0) goto L1b
            goto L25
        L1b:
            long r2 = r1.f11955a
            long r4 = r6.f11955a
            int r2 = kotlin.jvm.internal.l.i(r2, r4)
            if (r2 >= 0) goto L26
        L25:
            r1 = r6
        L26:
            M0.y r6 = r6.f11956b
            goto L2
        L29:
            if (r1 == 0) goto L2c
            return r1
        L2c:
            return r0
    }

    public static final <T extends M0.y> T t(T r3, M0.w r4) {
            M0.g r0 = j()
            oi.l r1 = r0.e()
            if (r1 == 0) goto Ld
            r1.invoke(r4)
        Ld:
            long r1 = r0.g()
            M0.l r0 = r0.d()
            M0.y r3 = s(r3, r1, r0)
            if (r3 != 0) goto L43
            java.lang.Object r3 = M0.n.f11908c
            monitor-enter(r3)
            M0.g r0 = j()     // Catch: java.lang.Throwable -> L40
            M0.y r4 = r4.L()     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable"
            kotlin.jvm.internal.l.e(r4, r1)     // Catch: java.lang.Throwable -> L40
            long r1 = r0.g()     // Catch: java.lang.Throwable -> L40
            M0.l r0 = r0.d()     // Catch: java.lang.Throwable -> L40
            M0.y r4 = s(r4, r1, r0)     // Catch: java.lang.Throwable -> L40
            if (r4 == 0) goto L3b
            monitor-exit(r3)
            return r4
        L3b:
            r()     // Catch: java.lang.Throwable -> L40
            r4 = 0
            throw r4     // Catch: java.lang.Throwable -> L40
        L40:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        L43:
            return r3
    }

    public static final void u(int r10) {
            M0.j r0 = M0.n.f11911f
            int[] r1 = r0.f11889d
            r1 = r1[r10]
            int r2 = r0.f11886a
            int r2 = r2 + (-1)
            r0.b(r1, r2)
            int r2 = r0.f11886a
            int r2 = r2 + (-1)
            r0.f11886a = r2
            long[] r2 = r0.f11887b
            r3 = r2[r1]
            r5 = r1
        L18:
            if (r5 <= 0) goto L2d
            int r6 = r5 + 1
            int r6 = r6 >> 1
            int r6 = r6 + (-1)
            r7 = r2[r6]
            int r7 = kotlin.jvm.internal.l.i(r7, r3)
            if (r7 <= 0) goto L2d
            r0.b(r6, r5)
            r5 = r6
            goto L18
        L2d:
            long[] r2 = r0.f11887b
            int r3 = r0.f11886a
            int r3 = r3 >> 1
        L33:
            if (r1 >= r3) goto L67
            int r4 = r1 + 1
            int r4 = r4 << 1
            int r5 = r4 + (-1)
            int r6 = r0.f11886a
            if (r4 >= r6) goto L58
            r6 = r2[r4]
            r8 = r2[r5]
            int r6 = kotlin.jvm.internal.l.i(r6, r8)
            if (r6 >= 0) goto L58
            r5 = r2[r4]
            r7 = r2[r1]
            int r5 = kotlin.jvm.internal.l.i(r5, r7)
            if (r5 >= 0) goto L67
            r0.b(r4, r1)
            r1 = r4
            goto L33
        L58:
            r6 = r2[r5]
            r8 = r2[r1]
            int r4 = kotlin.jvm.internal.l.i(r6, r8)
            if (r4 >= 0) goto L67
            r0.b(r5, r1)
            r1 = r5
            goto L33
        L67:
            int[] r1 = r0.f11889d
            int r2 = r0.f11890e
            r1[r10] = r2
            r0.f11890e = r10
            return
    }

    public static final <T> T v(M0.C1639a r6, p308oi.l<? super M0.l, ? extends T> r7) {
            long r0 = r6.f11881b
            M0.l r2 = M0.n.f11909d
            M0.l r2 = r2.e(r0)
            java.lang.Object r7 = r7.invoke(r2)
            long r2 = M0.n.f11910e
            r4 = 1
            long r4 = (long) r4
            long r4 = r4 + r2
            M0.n.f11910e = r4
            M0.l r4 = M0.n.f11909d
            M0.l r0 = r4.e(r0)
            M0.n.f11909d = r0
            r6.f11881b = r2
            r6.f11880a = r0
            r0 = 0
            r6.f11868g = r0
            r0 = 0
            r6.f11869h = r0
            r6.o()
            M0.l r6 = M0.n.f11909d
            M0.l r6 = r6.q(r2)
            M0.n.f11909d = r6
            return r7
    }

    public static final <T extends M0.y> T w(T r7, M0.w r8, M0.g r9) {
            boolean r0 = r9.f()
            if (r0 == 0) goto L9
            r9.n(r8)
        L9:
            long r0 = r9.g()
            M0.l r2 = r9.d()
            M0.y r7 = s(r7, r0, r2)
            r2 = 0
            if (r7 == 0) goto L5d
            long r3 = r7.f11955a
            long r5 = r9.g()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L23
            return r7
        L23:
            java.lang.Object r3 = M0.n.f11908c
            monitor-enter(r3)
            M0.y r4 = r8.L()     // Catch: java.lang.Throwable -> L5a
            M0.l r5 = r9.d()     // Catch: java.lang.Throwable -> L5a
            M0.y r4 = s(r4, r0, r5)     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L56
            long r5 = r4.f11955a     // Catch: java.lang.Throwable -> L5a
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L3b
            goto L49
        L3b:
            M0.y r0 = m(r4, r8)     // Catch: java.lang.Throwable -> L5a
            r0.a(r4)     // Catch: java.lang.Throwable -> L5a
            long r1 = r9.g()     // Catch: java.lang.Throwable -> L5a
            r0.f11955a = r1     // Catch: java.lang.Throwable -> L5a
            r4 = r0
        L49:
            monitor-exit(r3)
            long r0 = r7.f11955a
            r7 = 1
            long r2 = (long) r7
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 == 0) goto L55
            r9.n(r8)
        L55:
            return r4
        L56:
            r()     // Catch: java.lang.Throwable -> L5a
            throw r2     // Catch: java.lang.Throwable -> L5a
        L5a:
            r7 = move-exception
            monitor-exit(r3)
            throw r7
        L5d:
            r()
            throw r2
    }
}
