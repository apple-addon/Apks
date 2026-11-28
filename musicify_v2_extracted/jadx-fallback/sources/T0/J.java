package T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends O0.i.c implements p291o1.InterfaceC5565h, p291o1.A, T0.I, p291o1.InterfaceC5572k0, p271n1.f {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f20685L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p308oi.p<T0.G, T0.G, kotlin.Unit> f20686M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f20687Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f20688T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f20689U;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LT0/J$a;", "Lo1/Y;", "LT0/J;", "<init>", "()V", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends p291o1.Y<T0.J> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final T0.J.a f20690a = null;

        static {
                T0.J$a r0 = new T0.J$a
                r0.<init>()
                T0.J.a.f20690a = r0
                return
        }

        private a() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // p291o1.Y
        public final O0.i.c a() {
                r3 = this;
                T0.J r3 = new T0.J
                r0 = 0
                r1 = 15
                r2 = 0
                r3.<init>(r0, r2, r1)
                return r3
        }

        @Override // p291o1.Y
        public final /* bridge */ /* synthetic */ void c(O0.i.c r1) {
                r0 = this;
                T0.J r1 = (T0.J) r1
                return
        }

        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r1 != r0) goto L4
                r0 = 1
                return r0
            L4:
                r0 = 0
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 1739042953(0x67a7b089, float:1.5837834E24)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20691a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f20692b = null;

        static {
                T0.c[] r0 = T0.EnumC2335c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                T0.c r2 = T0.EnumC2335c.None     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                T0.c r3 = T0.EnumC2335c.Redirected     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                T0.c r4 = T0.EnumC2335c.Cancelled     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                T0.c r5 = T0.EnumC2335c.RedirectCancelled     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                T0.J.b.f20691a = r0
                T0.H[] r0 = T0.H.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T0.H r5 = T0.H.Active     // Catch: java.lang.NoSuchFieldError -> L3c
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                r0[r5] = r1     // Catch: java.lang.NoSuchFieldError -> L3c
            L3c:
                T0.H r1 = T0.H.Captured     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                T0.H r1 = T0.H.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L4c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4c
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L4c
            L4c:
                T0.H r1 = T0.H.Inactive     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                T0.J.b.f20692b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<T0.v> f20693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T0.J f20694b;

        public c(kotlin.jvm.internal.F<T0.v> r1, T0.J r2) {
                r0 = this;
                r0.f20693a = r1
                r0.f20694b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                T0.J r0 = r1.f20694b
                T0.y r0 = r0.t2()
                kotlin.jvm.internal.F<T0.v> r1 = r1.f20693a
                r1.f62969a = r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<T0.J, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f20695a;

        public d(int r1) {
                r0 = this;
                r0.f20695a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(T0.J r1) {
                r0 = this;
                T0.J r1 = (T0.J) r1
                int r0 = r0.f20695a
                boolean r0 = r1.r2(r0)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    public J() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public J(int r3, p308oi.p r4, int r5) {
            r2 = this;
            r0 = r5 & 1
            r1 = 1
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r5 & 2
            if (r0 == 0) goto Lb
            r1 = 0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = 0
        L10:
            r2.<init>()
            r2.f20685L = r1
            r2.f20686M = r4
            r2.f20689U = r3
            return
    }

    @Override // T0.I
    public final /* bridge */ /* synthetic */ T0.G H() {
            r0 = this;
            T0.H r0 = r0.w2()
            return r0
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p291o1.A
    public final void j(p252m1.A r1) {
            r0 = this;
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r4 = this;
            T0.H r0 = r4.w2()
            int[] r1 = T0.J.b.f20692b
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L38
            r2 = 2
            if (r0 == r2) goto L38
            r2 = 3
            if (r0 == r2) goto L1f
            r4 = 4
            if (r0 != r4) goto L19
            goto L37
        L19:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L1f:
            o1.q0 r0 = p291o1.C5571k.h(r4)
            T0.r r0 = r0.getFocusOwner()
            T0.J r4 = T0.L.a(r4)
            if (r4 == 0) goto L37
            boolean r4 = r4.f20685L
            if (r4 != r1) goto L37
            r0.n()
            r0.i()
        L37:
            return
        L38:
            o1.q0 r0 = p291o1.C5571k.h(r4)
            T0.r r0 = r0.getFocusOwner()
            r2 = 0
            r3 = 8
            r0.r(r3, r1, r2)
            boolean r4 = r4.f20685L
            if (r4 == 0) goto L4d
            r0.n()
        L4d:
            r0.i()
            return
    }

    @Override // O0.i.c
    public final void l2() {
            r2 = this;
            T0.H r0 = r2.w2()
            boolean r0 = r0.a()
            if (r0 == 0) goto L18
            o1.q0 r2 = p291o1.C5571k.h(r2)
            T0.r r2 = r2.getFocusOwner()
            r0 = 8
            r1 = 1
            r2.r(r0, r1, r1)
        L18:
            return
    }

    public final boolean r2(int r2) {
            r1 = this;
            T0.c r2 = T0.K.d(r1, r2)
            int[] r0 = T0.J.b.f20691a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L22
            r1 = 2
            if (r2 == r1) goto L21
            r1 = 3
            if (r2 == r1) goto L1f
            r1 = 4
            if (r2 != r1) goto L19
            goto L1f
        L19:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L1f:
            r1 = 0
            return r1
        L21:
            return r0
        L22:
            boolean r1 = T0.K.e(r1)
            return r1
    }

    public final void s2(T0.H r12, T0.H r13) {
            r11 = this;
            o1.q0 r0 = p291o1.C5571k.h(r11)
            T0.r r0 = r0.getFocusOwner()
            T0.J r1 = r0.f()
            boolean r2 = kotlin.jvm.internal.l.c(r12, r13)
            if (r2 != 0) goto L19
            oi.p<T0.G, T0.G, kotlin.Unit> r2 = r11.f20686M
            if (r2 == 0) goto L19
            r2.invoke(r12, r13)
        L19:
            O0.i$c r12 = r11.f14367a
            boolean r2 = r12.f14366H
            if (r2 != 0) goto L24
            java.lang.String r2 = "visitAncestors called on an unattached node"
            p234l1.a.b(r2)
        L24:
            O0.i$c r2 = r11.f14367a
            o1.E r11 = p291o1.C5571k.g(r11)
        L2a:
            if (r11 == 0) goto Lb3
            o1.b0 r3 = r11.f66494i0
            O0.i$c r3 = r3.f66680f
            int r3 = r3.f14370d
            r3 = r3 & 5120(0x1400, float:7.175E-42)
            r4 = 0
            if (r3 == 0) goto La2
        L37:
            if (r2 == 0) goto La2
            int r3 = r2.f14369c
            r5 = r3 & 5120(0x1400, float:7.175E-42)
            if (r5 == 0) goto L9f
            if (r2 == r12) goto L47
            r5 = r3 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L47
            goto Lb3
        L47:
            r3 = r3 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto L9f
            r3 = r2
            r5 = r4
        L4d:
            if (r3 == 0) goto L9f
            boolean r6 = r3 instanceof T0.InterfaceC2342j
            if (r6 == 0) goto L60
            T0.j r3 = (T0.InterfaceC2342j) r3
            T0.J r6 = r0.f()
            if (r1 == r6) goto L5c
            goto L9a
        L5c:
            r3.d(r13)
            goto L9a
        L60:
            int r6 = r3.f14369c
            r6 = r6 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L9a
            boolean r6 = r3 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L9a
            r6 = r3
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = 0
            r8 = r7
        L71:
            r9 = 1
            if (r6 == 0) goto L97
            int r10 = r6.f14369c
            r10 = r10 & 4096(0x1000, float:5.74E-42)
            if (r10 == 0) goto L94
            int r8 = r8 + 1
            if (r8 != r9) goto L80
            r3 = r6
            goto L94
        L80:
            if (r5 != 0) goto L8b
            B0.c r5 = new B0.c
            r9 = 16
            O0.i$c[] r9 = new O0.i.c[r9]
            r5.<init>(r7, r9)
        L8b:
            if (r3 == 0) goto L91
            r5.e(r3)
            r3 = r4
        L91:
            r5.e(r6)
        L94:
            O0.i$c r6 = r6.f14372f
            goto L71
        L97:
            if (r8 != r9) goto L9a
            goto L4d
        L9a:
            O0.i$c r3 = p291o1.C5571k.b(r5)
            goto L4d
        L9f:
            O0.i$c r2 = r2.f14371e
            goto L37
        La2:
            o1.E r11 = r11.H()
            if (r11 == 0) goto Lb0
            o1.b0 r2 = r11.f66494i0
            if (r2 == 0) goto Lb0
            o1.I0 r2 = r2.f66679e
            goto L2a
        Lb0:
            r2 = r4
            goto L2a
        Lb3:
            return
    }

    public final T0.y t2() {
            r11 = this;
            T0.y r0 = new T0.y
            r0.<init>()
            r1 = 1
            r0.f20746a = r1
            T0.A r2 = T0.A.f20678b
            r0.f20747b = r2
            r0.f20748c = r2
            r0.f20749d = r2
            r0.f20750e = r2
            r0.f20751f = r2
            r0.f20752g = r2
            r0.f20753h = r2
            r0.f20754i = r2
            T0.w r2 = T0.w.f20744a
            r0.f20755j = r2
            T0.x r2 = T0.x.f20745a
            r0.f20756k = r2
            U0.d r2 = T0.v.a.f20743a
            r0.l = r2
            int r2 = r11.f20689U
            r3 = 0
            if (r2 != r1) goto L2d
            r2 = r1
            goto L46
        L2d:
            if (r2 != 0) goto L42
            z0.E1 r2 = p312p1.C5675o0.f67970m
            java.lang.Object r2 = p291o1.C5567i.a(r11, r2)
            e1.b r2 = (p091e1.b) r2
            int r2 = r2.a()
            if (r2 != r1) goto L3f
            r2 = r1
            goto L40
        L3f:
            r2 = r3
        L40:
            r2 = r2 ^ r1
            goto L46
        L42:
            r4 = 2
            if (r2 != r4) goto Ld8
            r2 = r3
        L46:
            r0.f20746a = r2
            O0.i$c r2 = r11.f14367a
            boolean r4 = r2.f14366H
            if (r4 != 0) goto L53
            java.lang.String r4 = "visitAncestors called on an unattached node"
            p234l1.a.b(r4)
        L53:
            O0.i$c r4 = r11.f14367a
            o1.E r11 = p291o1.C5571k.g(r11)
        L59:
            if (r11 == 0) goto Ld7
            o1.b0 r5 = r11.f66494i0
            O0.i$c r5 = r5.f66680f
            int r5 = r5.f14370d
            r5 = r5 & 3072(0xc00, float:4.305E-42)
            r6 = 0
            if (r5 == 0) goto Lc8
        L66:
            if (r4 == 0) goto Lc8
            int r5 = r4.f14369c
            r7 = r5 & 3072(0xc00, float:4.305E-42)
            if (r7 == 0) goto Lc5
            if (r4 == r2) goto L76
            r7 = r5 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L76
            goto Ld7
        L76:
            r5 = r5 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto Lc5
            r5 = r4
            r7 = r6
        L7c:
            if (r5 == 0) goto Lc5
            boolean r8 = r5 instanceof T0.z
            if (r8 == 0) goto L88
            T0.z r5 = (T0.z) r5
            r5.x1(r0)
            goto Lc0
        L88:
            int r8 = r5.f14369c
            r8 = r8 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto Lc0
            boolean r8 = r5 instanceof p291o1.AbstractC5575m
            if (r8 == 0) goto Lc0
            r8 = r5
            o1.m r8 = (p291o1.AbstractC5575m) r8
            O0.i$c r8 = r8.f66782M
            r9 = r3
        L98:
            if (r8 == 0) goto Lbd
            int r10 = r8.f14369c
            r10 = r10 & 2048(0x800, float:2.87E-42)
            if (r10 == 0) goto Lba
            int r9 = r9 + 1
            if (r9 != r1) goto La6
            r5 = r8
            goto Lba
        La6:
            if (r7 != 0) goto Lb1
            B0.c r7 = new B0.c
            r10 = 16
            O0.i$c[] r10 = new O0.i.c[r10]
            r7.<init>(r3, r10)
        Lb1:
            if (r5 == 0) goto Lb7
            r7.e(r5)
            r5 = r6
        Lb7:
            r7.e(r8)
        Lba:
            O0.i$c r8 = r8.f14372f
            goto L98
        Lbd:
            if (r9 != r1) goto Lc0
            goto L7c
        Lc0:
            O0.i$c r5 = p291o1.C5571k.b(r7)
            goto L7c
        Lc5:
            O0.i$c r4 = r4.f14371e
            goto L66
        Lc8:
            o1.E r11 = r11.H()
            if (r11 == 0) goto Ld5
            o1.b0 r4 = r11.f66494i0
            if (r4 == 0) goto Ld5
            o1.I0 r4 = r4.f66679e
            goto L59
        Ld5:
            r4 = r6
            goto L59
        Ld7:
            return r0
        Ld8:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unknown Focusability"
            r11.<init>(r0)
            throw r11
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
            r0 = this;
            r0.x2()
            return
    }

    public final U0.d u2(p252m1.A r5) {
            r4 = this;
            T0.y r0 = r4.t2()
            U0.d r0 = r0.l
            U0.d r1 = T0.v.a.f20743a
            r2 = 0
            if (r0 == r1) goto L1c
            if (r5 != 0) goto Lf
            return r0
        Lf:
            o1.d0 r4 = p291o1.C5571k.f(r4)
            long r4 = r5.H(r4, r2)
            U0.d r4 = r0.k(r4)
            return r4
        L1c:
            if (r5 == 0) goto L28
            o1.d0 r4 = p291o1.C5571k.f(r4)
            r0 = 0
            U0.d r4 = r5.N(r4, r0)
            return r4
        L28:
            o1.d0 r4 = p291o1.C5571k.f(r4)
            long r4 = r4.f65021c
            long r4 = O1.m.c(r4)
            U0.d r4 = L0.a.e(r2, r4)
            return r4
    }

    @Override // T0.I
    public final boolean v(int r2) {
            r1 = this;
            java.lang.String r0 = "FocusTransactions:requestFocus"
            android.os.Trace.beginSection(r0)
            T0.y r0 = r1.t2()     // Catch: java.lang.Throwable -> L1f
            boolean r0 = r0.f20746a     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L12
            boolean r1 = r1.r2(r2)     // Catch: java.lang.Throwable -> L1f
            goto L1b
        L12:
            T0.J$d r0 = new T0.J$d     // Catch: java.lang.Throwable -> L1f
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L1f
            boolean r1 = T0.Q.e(r1, r2, r0)     // Catch: java.lang.Throwable -> L1f
        L1b:
            android.os.Trace.endSection()
            return r1
        L1f:
            r1 = move-exception
            android.os.Trace.endSection()
            throw r1
    }

    public final p252m1.InterfaceC5445g v2() {
            r6 = this;
            O0.i$c r0 = r6.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Lb
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        Lb:
            O0.i$c r0 = r6.f14367a
            O0.i$c r0 = r0.f14371e
            o1.E r6 = p291o1.C5571k.g(r6)
        L13:
            r1 = 0
            if (r6 == 0) goto L9f
            o1.b0 r2 = r6.f66494i0
            O0.i$c r2 = r2.f66680f
            int r2 = r2.f14370d
            r3 = 8388640(0x800020, float:1.1754988E-38)
            r2 = r2 & r3
            if (r2 == 0) goto L8e
        L22:
            if (r0 == 0) goto L8e
            int r2 = r0.f14369c
            r4 = r2 & r3
            if (r4 == 0) goto L8b
            r4 = 8388608(0x800000, float:1.1754944E-38)
            r4 = r4 & r2
            if (r4 == 0) goto L51
            boolean r6 = r0 instanceof p252m1.InterfaceC5449i
            if (r6 == 0) goto L34
            goto L48
        L34:
            boolean r6 = r0 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L47
            o1.m r0 = (p291o1.AbstractC5575m) r0
            O0.i$c r6 = r0.f66782M
            r0 = r1
        L3d:
            if (r6 == 0) goto L48
            boolean r2 = r6 instanceof p252m1.InterfaceC5449i
            if (r2 == 0) goto L44
            r0 = r6
        L44:
            O0.i$c r6 = r6.f14372f
            goto L3d
        L47:
            r0 = r1
        L48:
            m1.i r0 = (p252m1.InterfaceC5449i) r0
            if (r0 == 0) goto L9f
            W.o r6 = r0.I1()
            return r6
        L51:
            r2 = r2 & 32
            if (r2 == 0) goto L8b
            boolean r2 = r0 instanceof p271n1.f
            if (r2 == 0) goto L5b
            r4 = r0
            goto L70
        L5b:
            boolean r2 = r0 instanceof p291o1.AbstractC5575m
            if (r2 == 0) goto L6f
            r2 = r0
            o1.m r2 = (p291o1.AbstractC5575m) r2
            O0.i$c r2 = r2.f66782M
            r4 = r1
        L65:
            if (r2 == 0) goto L70
            boolean r5 = r2 instanceof p271n1.f
            if (r5 == 0) goto L6c
            r4 = r2
        L6c:
            O0.i$c r2 = r2.f14372f
            goto L65
        L6f:
            r4 = r1
        L70:
            n1.f r4 = (p271n1.f) r4
            if (r4 == 0) goto L8b
            de.f r2 = r4.e0()
            n1.h<m1.g> r5 = p252m1.C5447h.f64974a
            boolean r2 = r2.H0(r5)
            if (r2 == 0) goto L8b
            de.f r6 = r4.e0()
            java.lang.Object r6 = r6.O0(r5)
            m1.g r6 = (p252m1.InterfaceC5445g) r6
            return r6
        L8b:
            O0.i$c r0 = r0.f14371e
            goto L22
        L8e:
            o1.E r6 = r6.H()
            if (r6 == 0) goto L9c
            o1.b0 r0 = r6.f66494i0
            if (r0 == 0) goto L9c
            o1.I0 r0 = r0.f66679e
            goto L13
        L9c:
            r0 = r1
            goto L13
        L9f:
            return r1
    }

    public final T0.H w2() {
            r10 = this;
            boolean r0 = r10.f14366H
            if (r0 != 0) goto L7
            T0.H r10 = T0.H.Inactive
            return r10
        L7:
            o1.q0 r0 = p291o1.C5571k.h(r10)
            T0.r r0 = r0.getFocusOwner()
            T0.J r1 = r0.f()
            if (r1 != 0) goto L18
            T0.H r10 = T0.H.Inactive
            return r10
        L18:
            if (r10 != r1) goto L26
            boolean r10 = r0.k()
            if (r10 == 0) goto L23
            T0.H r10 = T0.H.Captured
            return r10
        L23:
            T0.H r10 = T0.H.Active
            return r10
        L26:
            boolean r0 = r1.f14366H
            if (r0 == 0) goto Lb2
            O0.i$c r0 = r1.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L35
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        L35:
            O0.i$c r0 = r1.f14367a
            O0.i$c r0 = r0.f14371e
            o1.E r1 = p291o1.C5571k.g(r1)
        L3d:
            if (r1 == 0) goto Lb2
            o1.b0 r2 = r1.f66494i0
            O0.i$c r2 = r2.f66680f
            int r2 = r2.f14370d
            r2 = r2 & 1024(0x400, float:1.435E-42)
            r3 = 0
            if (r2 == 0) goto La3
        L4a:
            if (r0 == 0) goto La3
            int r2 = r0.f14369c
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto La0
            r2 = r0
            r4 = r3
        L54:
            if (r2 == 0) goto La0
            boolean r5 = r2 instanceof T0.J
            if (r5 == 0) goto L61
            T0.J r2 = (T0.J) r2
            if (r10 != r2) goto L9b
            T0.H r10 = T0.H.ActiveParent
            return r10
        L61:
            int r5 = r2.f14369c
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L9b
            boolean r5 = r2 instanceof p291o1.AbstractC5575m
            if (r5 == 0) goto L9b
            r5 = r2
            o1.m r5 = (p291o1.AbstractC5575m) r5
            O0.i$c r5 = r5.f66782M
            r6 = 0
            r7 = r6
        L72:
            r8 = 1
            if (r5 == 0) goto L98
            int r9 = r5.f14369c
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L95
            int r7 = r7 + 1
            if (r7 != r8) goto L81
            r2 = r5
            goto L95
        L81:
            if (r4 != 0) goto L8c
            B0.c r4 = new B0.c
            r8 = 16
            O0.i$c[] r8 = new O0.i.c[r8]
            r4.<init>(r6, r8)
        L8c:
            if (r2 == 0) goto L92
            r4.e(r2)
            r2 = r3
        L92:
            r4.e(r5)
        L95:
            O0.i$c r5 = r5.f14372f
            goto L72
        L98:
            if (r7 != r8) goto L9b
            goto L54
        L9b:
            O0.i$c r2 = p291o1.C5571k.b(r4)
            goto L54
        La0:
            O0.i$c r0 = r0.f14371e
            goto L4a
        La3:
            o1.E r1 = r1.H()
            if (r1 == 0) goto Lb0
            o1.b0 r0 = r1.f66494i0
            if (r0 == 0) goto Lb0
            o1.I0 r0 = r0.f66679e
            goto L3d
        Lb0:
            r0 = r3
            goto L3d
        Lb2:
            T0.H r10 = T0.H.Inactive
            return r10
    }

    public final void x2() {
            r3 = this;
            T0.H r0 = r3.w2()
            int[] r1 = T0.J.b.f20692b
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L1f
            r2 = 2
            if (r0 == r2) goto L1f
            r3 = 3
            if (r0 == r3) goto L43
            r3 = 4
            if (r0 != r3) goto L19
            goto L43
        L19:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L1f:
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            T0.J$c r2 = new T0.J$c
            r2.<init>(r0, r3)
            p291o1.C5574l0.a(r3, r2)
            T r0 = r0.f62969a
            if (r0 == 0) goto L44
            T0.v r0 = (T0.v) r0
            boolean r0 = r0.d()
            if (r0 != 0) goto L43
            o1.q0 r3 = p291o1.C5571k.h(r3)
            T0.r r3 = r3.getFocusOwner()
            r3.x(r1)
        L43:
            return
        L44:
            java.lang.String r3 = "focusProperties"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
    }
}
