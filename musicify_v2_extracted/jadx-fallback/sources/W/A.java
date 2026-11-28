package W;

import W.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A<T extends W.Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.K<java.lang.Object, W.A<T>.c> f24343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public W.N f24344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.L<java.lang.Object> f24346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f24347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f24348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f24349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayList f24350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.ArrayList f24351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public W.A.b f24352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final O0.i f24353k;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LW/A$a;", "Lo1/Y;", "LW/A$b;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends p291o1.Y<W.A.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final W.A<?> f24354a;

        public a(W.A<?> r1) {
                r0 = this;
                r0.<init>()
                r0.f24354a = r1
                return
        }

        @Override // p291o1.Y
        public final O0.i.c a() {
                r1 = this;
                W.A$b r0 = new W.A$b
                r0.<init>()
                W.A<?> r1 = r1.f24354a
                r0.f24355L = r1
                return r0
        }

        @Override // p291o1.Y
        public final void c(O0.i.c r3) {
                r2 = this;
                W.A$b r3 = (W.A.b) r3
                W.A<?> r0 = r3.f24355L
                W.A<?> r2 = r2.f24354a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                if (r0 != 0) goto L21
                O0.i$c r0 = r3.f14367a
                boolean r0 = r0.f14366H
                if (r0 == 0) goto L21
                W.A<?> r0 = r3.f24355L
                r0.e()
                r1 = 0
                r0.f24344b = r1
                r1 = -1
                r0.f24345c = r1
                r2.f24352j = r3
                r3.f24355L = r2
            L21:
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof W.A.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                W.A$a r4 = (W.A.a) r4
                W.A<?> r3 = r3.f24354a
                W.A<?> r4 = r4.f24354a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                W.A<?> r0 = r0.f24354a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DisplayingDisappearingItemsElement(animator="
                r0.<init>(r1)
                W.A<?> r2 = r2.f24354a
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends O0.i.c implements p291o1.r {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public W.A<?> f24355L;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof W.A.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                W.A$b r4 = (W.A.b) r4
                W.A<?> r3 = r3.f24355L
                W.A<?> r4 = r4.f24355L
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                W.A<?> r0 = r0.f24355L
                int r0 = r0.hashCode()
                return r0
        }

        @Override // p291o1.r
        public final void i(p291o1.H r14) {
                r13 = this;
                W.A<?> r13 = r13.f24355L
                java.util.ArrayList r13 = r13.f24351i
                int r0 = r13.size()
                r1 = 0
            L9:
                if (r1 >= r0) goto L54
                java.lang.Object r2 = r13.get(r1)
                W.s r2 = (W.C2659s) r2
                Y0.e r3 = r2.f24592n
                if (r3 != 0) goto L16
                goto L46
            L16:
                long r4 = r2.f24591m
                r2 = 32
                long r6 = r4 >> r2
                int r6 = (int) r6
                float r6 = (float) r6
                r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r4 = r4 & r7
                int r4 = (int) r4
                float r4 = (float) r4
                long r9 = r3.f26560t
                long r11 = r9 >> r2
                int r2 = (int) r11
                float r2 = (float) r2
                float r6 = r6 - r2
                long r7 = r7 & r9
                int r2 = (int) r7
                float r2 = (float) r2
                float r4 = r4 - r2
                X0.a r2 = r14.f66522a
                X0.a$b r5 = r2.f25367b
                X0.b r5 = r5.f25374a
                r5.a(r6, r4)
                Y0.g.a(r14, r3)     // Catch: java.lang.Throwable -> L49
                X0.a$b r2 = r2.f25367b
                X0.b r2 = r2.f25374a
                float r3 = -r6
                float r4 = -r4
                r2.a(r3, r4)
            L46:
                int r1 = r1 + 1
                goto L9
            L49:
                r13 = move-exception
                X0.a$b r14 = r2.f25367b
                X0.b r14 = r14.f25374a
                float r0 = -r6
                float r1 = -r4
                r14.a(r0, r1)
                throw r13
            L54:
                r14.Z1()
                return
        }

        @Override // O0.i.c
        public final void j2() {
                r1 = this;
                W.A<?> r0 = r1.f24355L
                r0.f24352j = r1
                return
        }

        @Override // O0.i.c
        public final void k2() {
                r1 = this;
                W.A<?> r1 = r1.f24355L
                r1.e()
                r0 = 0
                r1.f24344b = r0
                r0 = -1
                r1.f24345c = r0
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DisplayingDisappearingItemsNode(animator="
                r0.<init>(r1)
                W.A<?> r2 = r2.f24355L
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public W.C2659s[] f24356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public O1.a f24357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f24359d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f24360e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f24361f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f24362g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ W.A<T> f24363h;

        public c(W.A r1) {
                r0 = this;
                r0.<init>()
                r0.f24363h = r1
                W.s[] r1 = W.E.f24397a
                r0.f24356a = r1
                r1 = 1
                r0.f24360e = r1
                return
        }

        public static void b(W.A.c r8, W.Y r9, Nj.G r10, V0.I r11, int r12, int r13) {
                W.A<T extends W.Y> r0 = r8.f24363h
                r0.getClass()
                r0 = 0
                long r0 = r9.m(r0)
                boolean r2 = r9.g()
                if (r2 != 0) goto L1f
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r2
            L16:
                int r0 = (int) r0
                r1 = r8
                r2 = r9
                r3 = r10
                r4 = r11
                r5 = r12
                r6 = r13
                r7 = r0
                goto L23
            L1f:
                r2 = 32
                long r0 = r0 >> r2
                goto L16
            L23:
                r1.a(r2, r3, r4, r5, r6, r7)
                return
        }

        public final void a(T r7, Nj.G r8, V0.I r9, int r10, int r11, int r12) {
                r6 = this;
                W.s[] r0 = r6.f24356a
                int r1 = r0.length
                r2 = 0
                r3 = r2
            L5:
                if (r3 >= r1) goto L14
                r4 = r0[r3]
                if (r4 == 0) goto L11
                boolean r4 = r4.f24586g
                r5 = 1
                if (r4 != r5) goto L11
                goto L18
            L11:
                int r3 = r3 + 1
                goto L5
            L14:
                r6.f24361f = r10
                r6.f24362g = r11
            L18:
                int r10 = r7.b()
                W.s[] r11 = r6.f24356a
                int r11 = r11.length
            L1f:
                if (r10 >= r11) goto L2d
                W.s[] r0 = r6.f24356a
                r0 = r0[r10]
                if (r0 == 0) goto L2a
                r0.c()
            L2a:
                int r10 = r10 + 1
                goto L1f
            L2d:
                W.s[] r10 = r6.f24356a
                int r10 = r10.length
                int r11 = r7.b()
                if (r10 == r11) goto L49
                W.s[] r10 = r6.f24356a
                int r11 = r7.b()
                java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r11)
                java.lang.String r11 = "copyOf(...)"
                kotlin.jvm.internal.l.f(r10, r11)
                W.s[] r10 = (W.C2659s[]) r10
                r6.f24356a = r10
            L49:
                long r10 = r7.c()
                O1.a r0 = new O1.a
                r0.<init>(r10)
                r6.f24357b = r0
                r6.f24358c = r12
                int r10 = r7.n()
                r6.f24359d = r10
                int r10 = r7.e()
                r6.f24360e = r10
                int r10 = r7.b()
            L66:
                if (r2 >= r10) goto Lab
                java.lang.Object r11 = r7.k(r2)
                boolean r12 = r11 instanceof W.C2647j
                r0 = 0
                if (r12 == 0) goto L74
                W.j r11 = (W.C2647j) r11
                goto L75
            L74:
                r11 = r0
            L75:
                if (r11 != 0) goto L85
                W.s[] r11 = r6.f24356a
                r11 = r11[r2]
                if (r11 == 0) goto L80
                r11.c()
            L80:
                W.s[] r11 = r6.f24356a
                r11[r2] = r0
                goto La8
            L85:
                W.s[] r12 = r6.f24356a
                r12 = r12[r2]
                if (r12 != 0) goto L9c
                W.s r12 = new W.s
                N5.P r0 = new N5.P
                W.A<T extends W.Y> r1 = r6.f24363h
                r3 = 1
                r0.<init>(r1, r3)
                r12.<init>(r8, r9, r0)
                W.s[] r0 = r6.f24356a
                r0[r2] = r12
            L9c:
                I.l0 r0 = r11.f24517L
                r12.f24583d = r0
                I.l0 r0 = r11.f24518M
                r12.f24584e = r0
                I.l0 r11 = r11.f24519Q
                r12.f24585f = r11
            La8:
                int r2 = r2 + 1
                goto L66
            Lab:
                return
        }
    }

    public A() {
            r1 = this;
            r1.<init>()
            F.K r0 = F.W.b()
            r1.f24343a = r0
            F.L r0 = F.Y.a()
            r1.f24346d = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f24347e = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f24348f = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f24349g = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f24350h = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f24351i = r0
            W.A$a r0 = new W.A$a
            r0.<init>(r1)
            r1.f24353k = r0
            return
    }

    public static void c(W.Y r10, int r11, W.A.c r12) {
            r0 = 0
            long r1 = r10.m(r0)
            boolean r3 = r10.g()
            if (r3 == 0) goto L11
            r3 = 1
            long r3 = O1.j.a(r0, r11, r1, r3)
            goto L16
        L11:
            r3 = 2
            long r3 = O1.j.a(r11, r0, r1, r3)
        L16:
            W.s[] r11 = r12.f24356a
            int r12 = r11.length
            r5 = r0
        L1a:
            if (r0 >= r12) goto L34
            r6 = r11[r0]
            int r7 = r5 + 1
            if (r6 == 0) goto L30
            long r8 = r10.m(r5)
            long r8 = O1.j.c(r8, r1)
            long r8 = O1.j.d(r3, r8)
            r6.l = r8
        L30:
            int r0 = r0 + 1
            r5 = r7
            goto L1a
        L34:
            return
    }

    public static int h(int[] r5, W.Y r6) {
            int r0 = r6.n()
            int r1 = r6.e()
            int r1 = r1 + r0
            r2 = 0
        La:
            if (r0 >= r1) goto L1c
            r3 = r5[r0]
            int r4 = r6.j()
            int r4 = r4 + r3
            r5[r0] = r4
            int r2 = java.lang.Math.max(r2, r4)
            int r0 = r0 + 1
            goto La
        L1c:
            return r2
    }

    public final W.C2659s a(int r1, java.lang.Object r2) {
            r0 = this;
            F.K<java.lang.Object, W.A<T>$c> r0 = r0.f24343a
            java.lang.Object r0 = r0.d(r2)
            W.A$c r0 = (W.A.c) r0
            if (r0 == 0) goto L11
            W.s[] r0 = r0.f24356a
            if (r0 == 0) goto L11
            r0 = r0[r1]
            return r0
        L11:
            r0 = 0
            return r0
    }

    public final long b() {
            r12 = this;
            java.util.ArrayList r12 = r12.f24351i
            int r0 = r12.size()
            r1 = 0
            r3 = 0
        L9:
            if (r3 >= r0) goto L43
            java.lang.Object r4 = r12.get(r3)
            W.s r4 = (W.C2659s) r4
            Y0.e r5 = r4.f24592n
            if (r5 == 0) goto L40
            r6 = 32
            long r7 = r1 >> r6
            int r7 = (int) r7
            long r8 = r4.l
            long r8 = r8 >> r6
            int r8 = (int) r8
            long r9 = r5.f26561u
            long r9 = r9 >> r6
            int r9 = (int) r9
            int r8 = r8 + r9
            int r7 = java.lang.Math.max(r7, r8)
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r8
            int r1 = (int) r1
            long r10 = r4.l
            long r10 = r10 & r8
            int r2 = (int) r10
            long r4 = r5.f26561u
            long r4 = r4 & r8
            int r4 = (int) r4
            int r2 = r2 + r4
            int r1 = java.lang.Math.max(r1, r2)
            long r4 = (long) r7
            long r4 = r4 << r6
            long r1 = (long) r1
            long r1 = r1 & r8
            long r1 = r1 | r4
        L40:
            int r3 = r3 + 1
            goto L9
        L43:
            return r1
    }

    public final void d(int r47, int r48, int r49, java.util.ArrayList r50, W.N r51, I.Q0 r52, boolean r53, boolean r54, int r55, boolean r56, int r57, int r58, Nj.G r59, V0.I r60) {
            r46 = this;
            r0 = r46
            r1 = r47
            r4 = r50
            r5 = r51
            W.N r9 = r0.f24344b
            r0.f24344b = r5
            int r10 = r4.size()
            r12 = 0
        L11:
            F.K<java.lang.Object, W.A<T>$c> r13 = r0.f24343a
            if (r12 >= r10) goto L40
            java.lang.Object r15 = r4.get(r12)
            W.Y r15 = (W.Y) r15
            r16 = 3
            int r7 = r15.b()
            r14 = 0
            r17 = 0
        L24:
            if (r14 >= r7) goto L3b
            r18 = 1
            java.lang.Object r8 = r15.k(r14)
            boolean r11 = r8 instanceof W.C2647j
            if (r11 == 0) goto L33
            W.j r8 = (W.C2647j) r8
            goto L35
        L33:
            r8 = r17
        L35:
            if (r8 == 0) goto L38
            goto L50
        L38:
            int r14 = r14 + 1
            goto L24
        L3b:
            r18 = 1
            int r12 = r12 + 1
            goto L11
        L40:
            r16 = 3
            r17 = 0
            r18 = 1
            boolean r7 = r13.e()
            if (r7 == 0) goto L50
            r0.e()
            return
        L50:
            int r7 = r0.f24345c
            java.lang.Object r8 = p042bi.v.d0(r4)
            W.Y r8 = (W.Y) r8
            if (r8 == 0) goto L5f
            int r8 = r8.getIndex()
            goto L60
        L5f:
            r8 = 0
        L60:
            r0.f24345c = r8
            r8 = 32
            if (r53 == 0) goto L73
            r12 = 0
            long r14 = (long) r12
            long r14 = r14 << r8
            r19 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = (long) r1
            long r10 = r10 & r19
            long r10 = r10 | r14
            goto L7f
        L73:
            r12 = 0
            r19 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = (long) r1
            long r10 = r10 << r8
            long r14 = (long) r12
            long r14 = r14 & r19
            long r10 = r10 | r14
        L7f:
            if (r54 != 0) goto L86
            if (r56 != 0) goto L84
            goto L86
        L84:
            r12 = 0
            goto L88
        L86:
            r12 = r18
        L88:
            java.lang.Object[] r1 = r13.f3548b
            long[] r14 = r13.f3547a
            int r15 = r14.length
            int r15 = r15 + (-2)
            r21 = 128(0x80, double:6.3E-322)
            r23 = 255(0xff, double:1.26E-321)
            r25 = 7
            r26 = r8
            F.L<java.lang.Object> r8 = r0.f24346d
            r27 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r47 = r1
            if (r15 < 0) goto Ldf
            r1 = 0
        La3:
            r53 = 8
            r2 = r14[r1]
            long r5 = ~r2
            long r5 = r5 << r25
            long r5 = r5 & r2
            long r5 = r5 & r27
            int r5 = (r5 > r27 ? 1 : (r5 == r27 ? 0 : -1))
            if (r5 == 0) goto Ld8
            int r5 = r1 - r15
            int r5 = ~r5
            int r5 = r5 >>> 31
            int r5 = 8 - r5
            r6 = 0
        Lb9:
            if (r6 >= r5) goto Ld4
            long r29 = r2 & r23
            int r29 = (r29 > r21 ? 1 : (r29 == r21 ? 0 : -1))
            if (r29 >= 0) goto Lcd
            int r29 = r1 << 3
            int r29 = r29 + r6
            r30 = r2
            r2 = r47[r29]
            r8.d(r2)
            goto Lcf
        Lcd:
            r30 = r2
        Lcf:
            long r2 = r30 >> r53
            int r6 = r6 + 1
            goto Lb9
        Ld4:
            r2 = r53
            if (r5 != r2) goto Ldf
        Ld8:
            if (r1 == r15) goto Ldf
            int r1 = r1 + 1
            r5 = r51
            goto La3
        Ldf:
            int r1 = r4.size()
            r2 = 0
        Le4:
            java.util.ArrayList r3 = r0.f24351i
            java.util.ArrayList r5 = r0.f24348f
            java.util.ArrayList r6 = r0.f24347e
            if (r2 >= r1) goto L23b
            java.lang.Object r15 = r4.get(r2)
            W.Y r15 = (W.Y) r15
            java.lang.Object r14 = r15.getKey()
            r8.l(r14)
            int r14 = r15.b()
            r56 = r1
            r1 = 0
        L100:
            if (r1 >= r14) goto L222
            r35 = r2
            java.lang.Object r2 = r15.k(r1)
            r29 = r1
            boolean r1 = r2 instanceof W.C2647j
            if (r1 == 0) goto L112
            r1 = r2
            W.j r1 = (W.C2647j) r1
            goto L114
        L112:
            r1 = r17
        L114:
            if (r1 == 0) goto L218
            java.lang.Object r1 = r15.getKey()
            java.lang.Object r1 = r13.d(r1)
            r29 = r1
            W.A$c r29 = (W.A.c) r29
            if (r9 == 0) goto L12e
            java.lang.Object r1 = r15.getKey()
            int r1 = r9.b(r1)
        L12c:
            r2 = -1
            goto L130
        L12e:
            r1 = -1
            goto L12c
        L130:
            if (r1 != r2) goto L137
            if (r9 == 0) goto L137
            r2 = r18
            goto L138
        L137:
            r2 = 0
        L138:
            if (r29 != 0) goto L199
            W.A$c r3 = new W.A$c
            r3.<init>(r0)
            r33 = r57
            r34 = r58
            r31 = r59
            r32 = r60
            r29 = r3
            r30 = r15
            W.A.c.b(r29, r30, r31, r32, r33, r34)
            java.lang.Object r14 = r15.getKey()
            r13.m(r14, r3)
            int r14 = r15.getIndex()
            if (r14 == r1) goto L16d
            r14 = -1
            if (r1 == r14) goto L16d
            if (r1 >= r7) goto L164
            r6.add(r15)
            goto L167
        L164:
            r5.add(r15)
        L167:
            r31 = r7
            r32 = r8
            goto L231
        L16d:
            r1 = 0
            long r5 = r15.m(r1)
            boolean r1 = r15.g()
            if (r1 == 0) goto L17c
            long r5 = r5 & r19
        L17a:
            int r1 = (int) r5
            goto L17f
        L17c:
            long r5 = r5 >> r26
            goto L17a
        L17f:
            c(r15, r1, r3)
            if (r2 == 0) goto L196
            W.s[] r1 = r3.f24356a
            int r2 = r1.length
            r3 = 0
        L188:
            if (r3 >= r2) goto L196
            r5 = r1[r3]
            if (r5 == 0) goto L193
            r5.a()
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L193:
            int r3 = r3 + 1
            goto L188
        L196:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L167
        L199:
            if (r12 == 0) goto L211
            r33 = r57
            r34 = r58
            r31 = r59
            r32 = r60
            r30 = r15
            W.A.c.b(r29, r30, r31, r32, r33, r34)
            r1 = r29
            W.s[] r5 = r1.f24356a
            int r6 = r5.length
            r14 = 0
        L1ae:
            if (r14 >= r6) goto L1e2
            r47 = r2
            r2 = r5[r14]
            r29 = r5
            r30 = r6
            if (r2 == 0) goto L1d1
            long r5 = r2.l
            r31 = r7
            r32 = r8
            long r7 = W.C2659s.f24578s
            boolean r5 = O1.j.b(r5, r7)
            if (r5 != 0) goto L1d5
            long r5 = r2.l
            long r5 = O1.j.d(r5, r10)
            r2.l = r5
            goto L1d5
        L1d1:
            r31 = r7
            r32 = r8
        L1d5:
            int r14 = r14 + 1
            r2 = r47
            r5 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            goto L1ae
        L1e2:
            r47 = r2
            r31 = r7
            r32 = r8
            if (r47 == 0) goto L20c
            W.s[] r1 = r1.f24356a
            int r2 = r1.length
            r5 = 0
        L1ee:
            if (r5 >= r2) goto L20c
            r6 = r1[r5]
            if (r6 == 0) goto L209
            boolean r7 = r6.b()
            if (r7 == 0) goto L206
            r3.remove(r6)
            W.A$b r7 = r0.f24352j
            if (r7 == 0) goto L206
            p291o1.C5583s.a(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
        L206:
            r6.a()
        L209:
            int r5 = r5 + 1
            goto L1ee
        L20c:
            r1 = 0
            r0.g(r15, r1)
            goto L215
        L211:
            r31 = r7
            r32 = r8
        L215:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L231
        L218:
            r31 = r7
            r32 = r8
            int r1 = r29 + 1
            r2 = r35
            goto L100
        L222:
            r35 = r2
            r31 = r7
            r32 = r8
            java.lang.Object r1 = r15.getKey()
            r0.f(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L231:
            int r2 = r35 + 1
            r1 = r56
            r7 = r31
            r8 = r32
            goto Le4
        L23b:
            r1 = r55
            r32 = r8
            int[] r2 = new int[r1]
            if (r12 == 0) goto L2d6
            if (r9 == 0) goto L2d6
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L28b
            int r7 = r6.size()
            r8 = r18
            if (r7 <= r8) goto L25b
            W.C r7 = new W.C
            r7.<init>(r9)
            p042bi.s.P(r6, r7)
        L25b:
            int r7 = r6.size()
            r8 = 0
        L260:
            if (r8 >= r7) goto L285
            java.lang.Object r10 = r6.get(r8)
            W.Y r10 = (W.Y) r10
            int r11 = h(r2, r10)
            int r11 = r57 - r11
            java.lang.Object r14 = r10.getKey()
            java.lang.Object r14 = r13.d(r14)
            kotlin.jvm.internal.l.d(r14)
            W.A$c r14 = (W.A.c) r14
            c(r10, r11, r14)
            r11 = 0
            r0.g(r10, r11)
            r10 = 1
            int r8 = r8 + r10
            goto L260
        L285:
            r10 = 1
            r11 = 0
            p242la.C5335f0.w(r11, r2)
            goto L28d
        L28b:
            r10 = r18
        L28d:
            boolean r7 = r5.isEmpty()
            if (r7 != 0) goto L2d6
            int r7 = r5.size()
            if (r7 <= r10) goto L2a1
            W.B r7 = new W.B
            r7.<init>(r9)
            p042bi.s.P(r5, r7)
        L2a1:
            int r7 = r5.size()
            r8 = 0
        L2a6:
            if (r8 >= r7) goto L2d2
            java.lang.Object r10 = r5.get(r8)
            W.Y r10 = (W.Y) r10
            int r11 = h(r2, r10)
            int r11 = r11 + r58
            int r14 = r10.j()
            int r11 = r11 - r14
            java.lang.Object r14 = r10.getKey()
            java.lang.Object r14 = r13.d(r14)
            kotlin.jvm.internal.l.d(r14)
            W.A$c r14 = (W.A.c) r14
            c(r10, r11, r14)
            r11 = 0
            r0.g(r10, r11)
            r18 = 1
            int r8 = r8 + 1
            goto L2a6
        L2d2:
            r11 = 0
            p242la.C5335f0.w(r11, r2)
        L2d6:
            r7 = r32
            java.lang.Object[] r8 = r7.f3555b
            long[] r10 = r7.f3554a
            int r11 = r10.length
            int r11 = r11 + (-2)
            java.util.ArrayList r14 = r0.f24350h
            java.util.ArrayList r15 = r0.f24349g
            if (r11 < 0) goto L4fa
            r29 = r5
            r30 = r6
            r32 = r7
            r5 = 0
        L2ec:
            r6 = r10[r5]
            r56 = r5
            long r4 = ~r6
            long r4 = r4 << r25
            long r4 = r4 & r6
            long r4 = r4 & r27
            int r4 = (r4 > r27 ? 1 : (r4 == r27 ? 0 : -1))
            if (r4 == 0) goto L4d8
            int r5 = r56 - r11
            int r4 = ~r5
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r5 = 0
        L304:
            if (r5 >= r4) goto L4c2
            long r33 = r6 & r23
            int r31 = (r33 > r21 ? 1 : (r33 == r21 ? 0 : -1))
            if (r31 >= 0) goto L49a
            int r31 = r56 << 3
            int r31 = r31 + r5
            r33 = r5
            r5 = r8[r31]
            java.lang.Object r31 = r13.d(r5)
            r34 = r6
            r6 = r31
            W.A$c r6 = (W.A.c) r6
            if (r6 != 0) goto L32e
            r7 = r51
            r45 = r2
            r31 = r8
            r43 = r10
            r16 = r11
            r44 = r12
            goto L497
        L32e:
            r7 = r51
            r31 = r8
            int r8 = r7.b(r5)
            r43 = r10
            int r10 = r6.f24360e
            int r10 = java.lang.Math.min(r1, r10)
            r6.f24360e = r10
            int r10 = r1 - r10
            int r1 = r6.f24359d
            int r1 = java.lang.Math.min(r10, r1)
            r6.f24359d = r1
            r1 = -1
            if (r8 != r1) goto L420
            W.s[] r8 = r6.f24356a
            int r10 = r8.length
            r1 = 0
            r36 = 0
            r37 = 0
        L355:
            if (r1 >= r10) goto L40f
            r38 = r1
            r1 = r8[r38]
            r18 = 1
            int r39 = r37 + 1
            if (r1 == 0) goto L3f4
            boolean r40 = r1.b()
            if (r40 == 0) goto L377
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r45 = r2
            r40 = r8
            r41 = r10
            r44 = r12
            r10 = r16
            r36 = 1
            goto L3f1
        L377:
            r40 = r8
            z0.C0 r8 = r1.f24590k
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L39d
            r1.c()
            W.s[] r8 = r6.f24356a
            r8[r37] = r17
            r3.remove(r1)
            W.A$b r1 = r0.f24352j
            if (r1 == 0) goto L39a
            p291o1.C5583s.a(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L39a:
            r45 = r2
            goto L3f8
        L39d:
            Y0.e r8 = r1.f24592n
            if (r8 == 0) goto L3c7
            r41 = r10
            I.l0 r10 = r1.f24585f
            boolean r42 = r1.b()
            if (r42 != 0) goto L3ad
            if (r10 != 0) goto L3b0
        L3ad:
            r45 = r2
            goto L3cb
        L3b0:
            r44 = r12
            r12 = 1
            r1.e(r12)
            W.v r12 = new W.v
            r45 = r2
            r2 = r17
            r12.<init>(r1, r10, r8, r2)
            Nj.G r8 = r1.f24580a
            r10 = r16
            Nj.C1699g.c(r8, r2, r2, r12, r10)
            goto L3cf
        L3c7:
            r45 = r2
            r41 = r10
        L3cb:
            r44 = r12
            r10 = r16
        L3cf:
            boolean r2 = r1.b()
            if (r2 == 0) goto L3e6
            r3.add(r1)
            W.A$b r1 = r0.f24352j
            if (r1 == 0) goto L3e1
            p291o1.C5583s.a(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L3e1:
            r17 = 0
            r36 = 1
            goto L3ef
        L3e6:
            r1.c()
            W.s[] r1 = r6.f24356a
            r17 = 0
            r1[r37] = r17
        L3ef:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L3f1:
            r18 = 1
            goto L3ff
        L3f4:
            r45 = r2
            r40 = r8
        L3f8:
            r41 = r10
            r44 = r12
            r10 = r16
            goto L3f1
        L3ff:
            int r1 = r38 + 1
            r16 = r10
            r37 = r39
            r8 = r40
            r10 = r41
            r12 = r44
            r2 = r45
            goto L355
        L40f:
            r45 = r2
            r44 = r12
            r10 = r16
            if (r36 != 0) goto L41a
            r0.f(r5)
        L41a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r16 = r11
            goto L497
        L420:
            r45 = r2
            r44 = r12
            r10 = r16
            O1.a r1 = r6.f24357b
            kotlin.jvm.internal.l.d(r1)
            int r2 = r6.f24359d
            int r12 = r6.f24360e
            r16 = r11
            long r10 = r1.f14391a
            r36 = r52
            r38 = r2
            r37 = r8
            r39 = r10
            r41 = r12
            W.Y r1 = r36.s(r37, r38, r39, r41)
            r2 = r37
            r1.l()
            W.s[] r8 = r6.f24356a
            int r10 = r8.length
            r11 = 0
        L44a:
            if (r11 >= r10) goto L469
            r12 = r8[r11]
            if (r12 == 0) goto L462
            z0.C0 r12 = r12.f24587h
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            r37 = r1
            r1 = 1
            if (r12 != r1) goto L465
            goto L479
        L462:
            r37 = r1
            r1 = 1
        L465:
            int r11 = r11 + r1
            r1 = r37
            goto L44a
        L469:
            r37 = r1
            if (r9 == 0) goto L479
            int r1 = r9.b(r5)
            if (r2 != r1) goto L479
            r0.f(r5)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L497
        L479:
            int r1 = r6.f24358c
            r40 = r57
            r41 = r58
            r38 = r59
            r39 = r60
            r42 = r1
            r36 = r6
            r36.a(r37, r38, r39, r40, r41, r42)
            r1 = r37
            int r5 = r0.f24345c
            if (r2 >= r5) goto L494
            r15.add(r1)
            goto L497
        L494:
            r14.add(r1)
        L497:
            r2 = 8
            goto L4ab
        L49a:
            r45 = r2
            r33 = r5
            r34 = r6
            r31 = r8
            r43 = r10
            r16 = r11
            r44 = r12
            r7 = r51
            goto L497
        L4ab:
            long r5 = r34 >> r2
            r1 = 1
            int r8 = r33 + 1
            r1 = r55
            r6 = r5
            r5 = r8
            r11 = r16
            r8 = r31
            r10 = r43
            r12 = r44
            r2 = r45
            r16 = 3
            goto L304
        L4c2:
            r7 = r51
            r45 = r2
            r31 = r8
            r43 = r10
            r16 = r11
            r44 = r12
            r1 = 1
            r2 = 8
            if (r4 != r2) goto L507
            r11 = r16
        L4d5:
            r4 = r56
            goto L4e6
        L4d8:
            r7 = r51
            r45 = r2
            r31 = r8
            r43 = r10
            r44 = r12
            r1 = 1
            r2 = 8
            goto L4d5
        L4e6:
            if (r4 == r11) goto L507
            int r5 = r4 + 1
            r4 = r50
            r1 = r55
            r8 = r31
            r10 = r43
            r12 = r44
            r2 = r45
            r16 = 3
            goto L2ec
        L4fa:
            r45 = r2
            r29 = r5
            r30 = r6
            r32 = r7
            r44 = r12
            r1 = 1
            r7 = r51
        L507:
            boolean r2 = r15.isEmpty()
            if (r2 != 0) goto L577
            int r2 = r15.size()
            if (r2 <= r1) goto L51b
            W.D r1 = new W.D
            r1.<init>(r7)
            p042bi.s.P(r15, r1)
        L51b:
            int r1 = r15.size()
            r2 = 0
        L520:
            if (r2 >= r1) goto L56b
            java.lang.Object r3 = r15.get(r2)
            W.Y r3 = (W.Y) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Object r4 = r13.d(r4)
            kotlin.jvm.internal.l.d(r4)
            W.A$c r4 = (W.A.c) r4
            r5 = r45
            int r6 = h(r5, r3)
            if (r54 == 0) goto L555
            java.lang.Object r8 = p042bi.v.b0(r50)
            W.Y r8 = (W.Y) r8
            r11 = 0
            long r9 = r8.m(r11)
            boolean r8 = r8.g()
            if (r8 == 0) goto L552
            long r8 = r9 & r19
        L550:
            int r8 = (int) r8
            goto L557
        L552:
            long r8 = r9 >> r26
            goto L550
        L555:
            int r8 = r4.f24361f
        L557:
            int r8 = r8 - r6
            int r4 = r4.f24358c
            r6 = r48
            r9 = r49
            r3.i(r8, r4, r6, r9)
            r8 = 1
            if (r44 == 0) goto L567
            r0.g(r3, r8)
        L567:
            int r2 = r2 + r8
            r45 = r5
            goto L520
        L56b:
            r6 = r48
            r9 = r49
            r5 = r45
            r8 = 1
            r11 = 0
            p242la.C5335f0.w(r11, r5)
            goto L57e
        L577:
            r6 = r48
            r9 = r49
            r8 = r1
            r5 = r45
        L57e:
            boolean r1 = r14.isEmpty()
            if (r1 != 0) goto L5c5
            int r1 = r14.size()
            if (r1 <= r8) goto L592
            B0.a r1 = new B0.a
            r1.<init>(r7, r8)
            p042bi.s.P(r14, r1)
        L592:
            int r1 = r14.size()
            r12 = 0
        L597:
            if (r12 >= r1) goto L5c5
            java.lang.Object r2 = r14.get(r12)
            W.Y r2 = (W.Y) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r3 = r13.d(r3)
            kotlin.jvm.internal.l.d(r3)
            W.A$c r3 = (W.A.c) r3
            int r4 = h(r5, r2)
            int r7 = r3.f24362g
            int r8 = r2.j()
            int r7 = r7 - r8
            int r7 = r7 + r4
            int r3 = r3.f24358c
            r2.i(r7, r3, r6, r9)
            r8 = 1
            if (r44 == 0) goto L5c3
            r0.g(r2, r8)
        L5c3:
            int r12 = r12 + r8
            goto L597
        L5c5:
            java.util.Collections.reverse(r15)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r4 = r50
            r11 = 0
            r4.addAll(r11, r15)
            r4.addAll(r14)
            r30.clear()
            r29.clear()
            r15.clear()
            r14.clear()
            r32.e()
            return
    }

    public final void e() {
            r14 = this;
            F.K<java.lang.Object, W.A<T>$c> r14 = r14.f24343a
            boolean r0 = r14.f()
            if (r0 == 0) goto L5d
            java.lang.Object[] r0 = r14.f3549c
            long[] r1 = r14.f3547a
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L5a
            r3 = 0
            r4 = r3
        L13:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L55
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2d:
            if (r9 >= r7) goto L53
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4f
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            W.A$c r10 = (W.A.c) r10
            W.s[] r10 = r10.f24356a
            int r11 = r10.length
            r12 = r3
        L43:
            if (r12 >= r11) goto L4f
            r13 = r10[r12]
            if (r13 == 0) goto L4c
            r13.c()
        L4c:
            int r12 = r12 + 1
            goto L43
        L4f:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2d
        L53:
            if (r7 != r8) goto L5a
        L55:
            if (r4 == r2) goto L5a
            int r4 = r4 + 1
            goto L13
        L5a:
            r14.g()
        L5d:
            return
    }

    public final void f(java.lang.Object r3) {
            r2 = this;
            F.K<java.lang.Object, W.A<T>$c> r2 = r2.f24343a
            java.lang.Object r2 = r2.k(r3)
            W.A$c r2 = (W.A.c) r2
            if (r2 == 0) goto L1c
            W.s[] r2 = r2.f24356a
            if (r2 == 0) goto L1c
            int r3 = r2.length
            r0 = 0
        L10:
            if (r0 >= r3) goto L1c
            r1 = r2[r0]
            if (r1 == 0) goto L19
            r1.c()
        L19:
            int r0 = r0 + 1
            goto L10
        L1c:
            return
    }

    public final void g(T r13, boolean r14) {
            r12 = this;
            java.lang.Object r0 = r13.getKey()
            F.K<java.lang.Object, W.A<T>$c> r12 = r12.f24343a
            java.lang.Object r12 = r12.d(r0)
            kotlin.jvm.internal.l.d(r12)
            W.A$c r12 = (W.A.c) r12
            W.s[] r12 = r12.f24356a
            int r0 = r12.length
            r1 = 0
            r2 = r1
        L14:
            if (r1 >= r0) goto L63
            r4 = r12[r1]
            int r9 = r2 + 1
            if (r4 == 0) goto L5f
            long r10 = r13.m(r2)
            long r2 = r4.l
            long r5 = W.C2659s.f24578s
            boolean r5 = O1.j.b(r2, r5)
            if (r5 != 0) goto L5d
            boolean r5 = O1.j.b(r2, r10)
            if (r5 != 0) goto L5d
            long r2 = O1.j.c(r10, r2)
            I.l0 r5 = r4.f24584e
            if (r5 != 0) goto L39
            goto L5d
        L39:
            z0.C0 r6 = r4.f24595q
            java.lang.Object r6 = r6.getValue()
            O1.j r6 = (O1.j) r6
            long r6 = r6.f14400a
            long r6 = O1.j.c(r6, r2)
            r4.g(r6)
            r2 = 1
            r4.f(r2)
            r4.f24586g = r14
            W.x r3 = new W.x
            r8 = 0
            r3.<init>(r4, r5, r6, r8)
            Nj.G r2 = r4.f24580a
            r5 = 3
            r6 = 0
            Nj.C1699g.c(r2, r6, r6, r3, r5)
        L5d:
            r4.l = r10
        L5f:
            int r1 = r1 + 1
            r2 = r9
            goto L14
        L63:
            return
    }
}
