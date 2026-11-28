package p154h1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends O0.i.c implements p291o1.L0, p154h1.a {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p154h1.a f59020L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p154h1.b f59021M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p154h1.g f59022Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final java.lang.String f59023T;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", l = {113, 118}, m = "onPostFling-RZ2iAVY", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f59024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f59025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f59026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p154h1.g f59027d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f59028e;

        public a(p154h1.g r1, p150gi.c r2) {
                r0 = this;
                r0.f59027d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.f59026c = r7
                int r7 = r6.f59028e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.f59028e = r7
                r1 = 0
                r3 = 0
                h1.g r0 = r6.f59027d
                r5 = r6
                java.lang.Object r6 = r0.z(r1, r3, r5)
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", l = {106, 107}, m = "onPreFling-QWom1Mo", v = 1)
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f59029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f59030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p154h1.g f59031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f59032d;

        public b(p154h1.g r1, p150gi.c r2) {
                r0 = this;
                r0.f59031c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f59030b = r3
                int r3 = r2.f59032d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f59032d = r3
                h1.g r3 = r2.f59031c
                r0 = 0
                java.lang.Object r2 = r3.F1(r0, r2)
                return r2
        }
    }

    public g(p154h1.a r1, p154h1.b r2) {
            r0 = this;
            r0.<init>()
            r0.f59020L = r1
            if (r2 != 0) goto Lc
            h1.b r2 = new h1.b
            r2.<init>()
        Lc:
            r0.f59021M = r2
            java.lang.String r1 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode"
            r0.f59023T = r1
            return
    }

    @Override // p154h1.a
    public final java.lang.Object F1(long r17, kotlin.coroutines.Continuation<? super O1.s> r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r19
            boolean r4 = r3 instanceof h1.g.b
            if (r4 == 0) goto L19
            r4 = r3
            h1.g$b r4 = (h1.g.b) r4
            int r5 = r4.f59032d
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L19
            int r5 = r5 - r6
            r4.f59032d = r5
            goto L20
        L19:
            h1.g$b r4 = new h1.g$b
            gi.c r3 = (p150gi.c) r3
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f59030b
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f59032d
            r7 = 1
            r8 = 2
            if (r6 == 0) goto L44
            if (r6 == r7) goto L3d
            if (r6 != r8) goto L35
            long r0 = r4.f59029a
            p020ai.r.b(r3)
            goto L111
        L35:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3d:
            long r1 = r4.f59029a
            p020ai.r.b(r3)
            goto Lf8
        L44:
            p020ai.r.b(r3)
            boolean r3 = r0.f14366H
            if (r3 == 0) goto Lea
            if (r3 == 0) goto Lea
            O0.i$c r3 = r0.f14367a
            boolean r3 = r3.f14366H
            if (r3 != 0) goto L58
            java.lang.String r3 = "visitAncestors called on an unattached node"
            p234l1.a.b(r3)
        L58:
            O0.i$c r3 = r0.f14367a
            O0.i$c r3 = r3.f14371e
            o1.E r9 = p291o1.C5571k.g(r0)
        L60:
            if (r9 == 0) goto Le6
            o1.b0 r10 = r9.f66494i0
            O0.i$c r10 = r10.f66680f
            int r10 = r10.f14370d
            r11 = 262144(0x40000, float:3.67342E-40)
            r10 = r10 & r11
            if (r10 == 0) goto Ld5
        L6d:
            if (r3 == 0) goto Ld5
            int r10 = r3.f14369c
            r10 = r10 & r11
            if (r10 == 0) goto Ld2
            r10 = r3
            r12 = 0
        L76:
            if (r10 == 0) goto Ld2
            boolean r13 = r10 instanceof p291o1.L0
            if (r13 == 0) goto L96
            o1.L0 r10 = (p291o1.L0) r10
            java.lang.Object r13 = r0.x()
            java.lang.Object r14 = r10.x()
            boolean r13 = kotlin.jvm.internal.l.c(r13, r14)
            if (r13 == 0) goto Lcd
            java.lang.Class r13 = r10.getClass()
            java.lang.Class<h1.g> r14 = p154h1.g.class
            if (r14 != r13) goto Lcd
            r6 = r10
            goto Le7
        L96:
            int r13 = r10.f14369c
            r13 = r13 & r11
            if (r13 == 0) goto Lcd
            boolean r13 = r10 instanceof p291o1.AbstractC5575m
            if (r13 == 0) goto Lcd
            r13 = r10
            o1.m r13 = (p291o1.AbstractC5575m) r13
            O0.i$c r13 = r13.f66782M
            r14 = 0
            r15 = r14
        La6:
            if (r13 == 0) goto Lca
            int r6 = r13.f14369c
            r6 = r6 & r11
            if (r6 == 0) goto Lc7
            int r15 = r15 + 1
            if (r15 != r7) goto Lb3
            r10 = r13
            goto Lc7
        Lb3:
            if (r12 != 0) goto Lbe
            B0.c r12 = new B0.c
            r6 = 16
            O0.i$c[] r6 = new O0.i.c[r6]
            r12.<init>(r14, r6)
        Lbe:
            if (r10 == 0) goto Lc4
            r12.e(r10)
            r10 = 0
        Lc4:
            r12.e(r13)
        Lc7:
            O0.i$c r13 = r13.f14372f
            goto La6
        Lca:
            if (r15 != r7) goto Lcd
            goto L76
        Lcd:
            O0.i$c r10 = p291o1.C5571k.b(r12)
            goto L76
        Ld2:
            O0.i$c r3 = r3.f14371e
            goto L6d
        Ld5:
            o1.E r9 = r9.H()
            if (r9 == 0) goto Le3
            o1.b0 r3 = r9.f66494i0
            if (r3 == 0) goto Le3
            o1.I0 r3 = r3.f66679e
            goto L60
        Le3:
            r3 = 0
            goto L60
        Le6:
            r6 = 0
        Le7:
            h1.g r6 = (p154h1.g) r6
            goto Leb
        Lea:
            r6 = 0
        Leb:
            if (r6 == 0) goto Lfd
            r4.f59029a = r1
            r4.f59032d = r7
            java.lang.Object r3 = r6.F1(r1, r4)
            if (r3 != r5) goto Lf8
            goto L10f
        Lf8:
            O1.s r3 = (O1.s) r3
            long r6 = r3.f14413a
            goto Lff
        Lfd:
            r6 = 0
        Lff:
            h1.a r0 = r0.f59020L
            long r1 = O1.s.d(r1, r6)
            r4.f59029a = r6
            r4.f59032d = r8
            java.lang.Object r3 = r0.F1(r1, r4)
            if (r3 != r5) goto L110
        L10f:
            return r5
        L110:
            r0 = r6
        L111:
            O1.s r3 = (O1.s) r3
            long r2 = r3.f14413a
            long r0 = O1.s.e(r0, r2)
            O1.s r2 = new O1.s
            r2.<init>(r0)
            return r2
    }

    @Override // p154h1.a
    public final long V(int r12, long r13) {
            r11 = this;
            boolean r0 = r11.f14366H
            r1 = 0
            if (r0 == 0) goto La3
            if (r0 == 0) goto La3
            O0.i$c r0 = r11.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L12
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        L12:
            O0.i$c r0 = r11.f14367a
            O0.i$c r0 = r0.f14371e
            o1.E r2 = p291o1.C5571k.g(r11)
        L1a:
            if (r2 == 0) goto La1
            o1.b0 r3 = r2.f66494i0
            O0.i$c r3 = r3.f66680f
            int r3 = r3.f14370d
            r4 = 262144(0x40000, float:3.67342E-40)
            r3 = r3 & r4
            if (r3 == 0) goto L90
        L27:
            if (r0 == 0) goto L90
            int r3 = r0.f14369c
            r3 = r3 & r4
            if (r3 == 0) goto L8d
            r3 = r0
            r5 = r1
        L30:
            if (r3 == 0) goto L8d
            boolean r6 = r3 instanceof p291o1.L0
            if (r6 == 0) goto L50
            o1.L0 r3 = (p291o1.L0) r3
            java.lang.Object r6 = r11.x()
            java.lang.Object r7 = r3.x()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto L88
            java.lang.Class r6 = r3.getClass()
            java.lang.Class<h1.g> r7 = p154h1.g.class
            if (r7 != r6) goto L88
            r1 = r3
            goto La1
        L50:
            int r6 = r3.f14369c
            r6 = r6 & r4
            if (r6 == 0) goto L88
            boolean r6 = r3 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L88
            r6 = r3
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = 0
            r8 = r7
        L60:
            r9 = 1
            if (r6 == 0) goto L85
            int r10 = r6.f14369c
            r10 = r10 & r4
            if (r10 == 0) goto L82
            int r8 = r8 + 1
            if (r8 != r9) goto L6e
            r3 = r6
            goto L82
        L6e:
            if (r5 != 0) goto L79
            B0.c r5 = new B0.c
            r9 = 16
            O0.i$c[] r9 = new O0.i.c[r9]
            r5.<init>(r7, r9)
        L79:
            if (r3 == 0) goto L7f
            r5.e(r3)
            r3 = r1
        L7f:
            r5.e(r6)
        L82:
            O0.i$c r6 = r6.f14372f
            goto L60
        L85:
            if (r8 != r9) goto L88
            goto L30
        L88:
            O0.i$c r3 = p291o1.C5571k.b(r5)
            goto L30
        L8d:
            O0.i$c r0 = r0.f14371e
            goto L27
        L90:
            o1.E r2 = r2.H()
            if (r2 == 0) goto L9e
            o1.b0 r0 = r2.f66494i0
            if (r0 == 0) goto L9e
            o1.I0 r0 = r0.f66679e
            goto L1a
        L9e:
            r0 = r1
            goto L1a
        La1:
            h1.g r1 = (p154h1.g) r1
        La3:
            if (r1 == 0) goto Laa
            long r0 = r1.V(r12, r13)
            goto Lac
        Laa:
            r0 = 0
        Lac:
            h1.a r11 = r11.f59020L
            long r13 = U0.c.e(r13, r0)
            long r11 = r11.V(r12, r13)
            long r11 = U0.c.f(r0, r11)
            return r11
    }

    @Override // O0.i.c
    public final void j2() {
            r3 = this;
            h1.b r0 = r3.f59021M
            r0.f59007a = r3
            r1 = 0
            r0.f59008b = r1
            r3.f59022Q = r1
            R1.r r1 = new R1.r
            r2 = 1
            r1.<init>(r3, r2)
            r0.f59009c = r1
            h1.b r0 = r3.f59021M
            Nj.G r3 = r3.f2()
            r0.f59010d = r3
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r2 = this;
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            h1.h r1 = new h1.h
            r1.<init>(r0)
            R6.b.j(r2, r1)
            T r0 = r0.f62969a
            o1.L0 r0 = (p291o1.L0) r0
            h1.g r0 = (p154h1.g) r0
            r2.f59022Q = r0
            h1.b r1 = r2.f59021M
            r1.f59008b = r0
            h1.g r0 = r1.f59007a
            if (r0 != r2) goto L20
            r2 = 0
            r1.f59007a = r2
        L20:
            return
    }

    public final Nj.G r2() {
            r11 = this;
            boolean r0 = r11.f14366H
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La2
            O0.i$c r0 = r11.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L11
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        L11:
            O0.i$c r0 = r11.f14367a
            O0.i$c r0 = r0.f14371e
            o1.E r3 = p291o1.C5571k.g(r11)
        L19:
            if (r3 == 0) goto L9e
            o1.b0 r4 = r3.f66494i0
            O0.i$c r4 = r4.f66680f
            int r4 = r4.f14370d
            r5 = 262144(0x40000, float:3.67342E-40)
            r4 = r4 & r5
            if (r4 == 0) goto L8d
        L26:
            if (r0 == 0) goto L8d
            int r4 = r0.f14369c
            r4 = r4 & r5
            if (r4 == 0) goto L8a
            r4 = r0
            r6 = r1
        L2f:
            if (r4 == 0) goto L8a
            boolean r7 = r4 instanceof p291o1.L0
            if (r7 == 0) goto L4e
            o1.L0 r4 = (p291o1.L0) r4
            java.lang.Object r7 = r11.x()
            java.lang.Object r8 = r4.x()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L85
            java.lang.Class r7 = r4.getClass()
            java.lang.Class<h1.g> r8 = p154h1.g.class
            if (r8 != r7) goto L85
            goto L9f
        L4e:
            int r7 = r4.f14369c
            r7 = r7 & r5
            if (r7 == 0) goto L85
            boolean r7 = r4 instanceof p291o1.AbstractC5575m
            if (r7 == 0) goto L85
            r7 = r4
            o1.m r7 = (p291o1.AbstractC5575m) r7
            O0.i$c r7 = r7.f66782M
            r8 = 0
            r9 = r8
        L5e:
            if (r7 == 0) goto L82
            int r10 = r7.f14369c
            r10 = r10 & r5
            if (r10 == 0) goto L7f
            int r9 = r9 + 1
            if (r9 != r2) goto L6b
            r4 = r7
            goto L7f
        L6b:
            if (r6 != 0) goto L76
            B0.c r6 = new B0.c
            r10 = 16
            O0.i$c[] r10 = new O0.i.c[r10]
            r6.<init>(r8, r10)
        L76:
            if (r4 == 0) goto L7c
            r6.e(r4)
            r4 = r1
        L7c:
            r6.e(r7)
        L7f:
            O0.i$c r7 = r7.f14372f
            goto L5e
        L82:
            if (r9 != r2) goto L85
            goto L2f
        L85:
            O0.i$c r4 = p291o1.C5571k.b(r6)
            goto L2f
        L8a:
            O0.i$c r0 = r0.f14371e
            goto L26
        L8d:
            o1.E r3 = r3.H()
            if (r3 == 0) goto L9b
            o1.b0 r0 = r3.f66494i0
            if (r0 == 0) goto L9b
            o1.I0 r0 = r0.f66679e
            goto L19
        L9b:
            r0 = r1
            goto L19
        L9e:
            r4 = r1
        L9f:
            h1.g r4 = (p154h1.g) r4
            goto La3
        La2:
            r4 = r1
        La3:
            if (r4 == 0) goto La9
            Nj.G r1 = r4.r2()
        La9:
            if (r1 == 0) goto Lb2
            boolean r0 = Nj.H.g(r1)
            if (r0 != r2) goto Lb2
            return r1
        Lb2:
            h1.b r11 = r11.f59021M
            Nj.G r11 = r11.f59010d
            if (r11 == 0) goto Lb9
            return r11
        Lb9:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."
            r11.<init>(r0)
            throw r11
    }

    @Override // p154h1.a
    public final long w0(int r14, long r15, long r17) {
            r13 = this;
            h1.a r0 = r13.f59020L
            r1 = r14
            r2 = r15
            r4 = r17
            long r6 = r0.w0(r1, r2, r4)
            boolean r0 = r13.f14366H
            r1 = 0
            if (r0 == 0) goto Lad
            if (r0 == 0) goto Lad
            O0.i$c r0 = r13.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L1c
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        L1c:
            O0.i$c r0 = r13.f14367a
            O0.i$c r0 = r0.f14371e
            o1.E r2 = p291o1.C5571k.g(r13)
        L24:
            if (r2 == 0) goto Lab
            o1.b0 r3 = r2.f66494i0
            O0.i$c r3 = r3.f66680f
            int r3 = r3.f14370d
            r4 = 262144(0x40000, float:3.67342E-40)
            r3 = r3 & r4
            if (r3 == 0) goto L9a
        L31:
            if (r0 == 0) goto L9a
            int r3 = r0.f14369c
            r3 = r3 & r4
            if (r3 == 0) goto L97
            r3 = r0
            r5 = r1
        L3a:
            if (r3 == 0) goto L97
            boolean r8 = r3 instanceof p291o1.L0
            if (r8 == 0) goto L5a
            o1.L0 r3 = (p291o1.L0) r3
            java.lang.Object r8 = r13.x()
            java.lang.Object r9 = r3.x()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L92
            java.lang.Class r8 = r3.getClass()
            java.lang.Class<h1.g> r9 = p154h1.g.class
            if (r9 != r8) goto L92
            r1 = r3
            goto Lab
        L5a:
            int r8 = r3.f14369c
            r8 = r8 & r4
            if (r8 == 0) goto L92
            boolean r8 = r3 instanceof p291o1.AbstractC5575m
            if (r8 == 0) goto L92
            r8 = r3
            o1.m r8 = (p291o1.AbstractC5575m) r8
            O0.i$c r8 = r8.f66782M
            r9 = 0
            r10 = r9
        L6a:
            r11 = 1
            if (r8 == 0) goto L8f
            int r12 = r8.f14369c
            r12 = r12 & r4
            if (r12 == 0) goto L8c
            int r10 = r10 + 1
            if (r10 != r11) goto L78
            r3 = r8
            goto L8c
        L78:
            if (r5 != 0) goto L83
            B0.c r5 = new B0.c
            r11 = 16
            O0.i$c[] r11 = new O0.i.c[r11]
            r5.<init>(r9, r11)
        L83:
            if (r3 == 0) goto L89
            r5.e(r3)
            r3 = r1
        L89:
            r5.e(r8)
        L8c:
            O0.i$c r8 = r8.f14372f
            goto L6a
        L8f:
            if (r10 != r11) goto L92
            goto L3a
        L92:
            O0.i$c r3 = p291o1.C5571k.b(r5)
            goto L3a
        L97:
            O0.i$c r0 = r0.f14371e
            goto L31
        L9a:
            o1.E r2 = r2.H()
            if (r2 == 0) goto La8
            o1.b0 r0 = r2.f66494i0
            if (r0 == 0) goto La8
            o1.I0 r0 = r0.f66679e
            goto L24
        La8:
            r0 = r1
            goto L24
        Lab:
            h1.g r1 = (p154h1.g) r1
        Lad:
            r0 = r1
            if (r0 == 0) goto Lc1
            r2 = r15
            long r2 = U0.c.f(r2, r6)
            r4 = r17
            long r4 = U0.c.e(r4, r6)
            r1 = r14
            long r13 = r0.w0(r1, r2, r4)
            goto Lc3
        Lc1:
            r13 = 0
        Lc3:
            long r13 = U0.c.f(r6, r13)
            return r13
    }

    @Override // p291o1.L0
    public final java.lang.Object x() {
            r0 = this;
            java.lang.String r0 = r0.f59023T
            return r0
    }

    @Override // p154h1.a
    public final java.lang.Object z(long r18, long r20, kotlin.coroutines.Continuation<? super O1.s> r22) {
            r17 = this;
            r0 = r17
            r1 = r22
            boolean r2 = r1 instanceof h1.g.a
            if (r2 == 0) goto L18
            r2 = r1
            h1.g$a r2 = (h1.g.a) r2
            int r3 = r2.f59028e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f59028e = r3
        L16:
            r8 = r2
            goto L20
        L18:
            h1.g$a r2 = new h1.g$a
            gi.c r1 = (p150gi.c) r1
            r2.<init>(r0, r1)
            goto L16
        L20:
            java.lang.Object r1 = r8.f59026c
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r8.f59028e
            r9 = 1
            r10 = 2
            if (r3 == 0) goto L45
            if (r3 == r9) goto L3d
            if (r3 != r10) goto L35
            long r2 = r8.f59024a
            p020ai.r.b(r1)
            goto L161
        L35:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3d:
            long r3 = r8.f59025b
            long r5 = r8.f59024a
            p020ai.r.b(r1)
            goto L60
        L45:
            p020ai.r.b(r1)
            h1.a r3 = r0.f59020L
            r4 = r18
            r8.f59024a = r4
            r6 = r20
            r8.f59025b = r6
            r8.f59028e = r9
            java.lang.Object r1 = r3.z(r4, r6, r8)
            if (r1 != r2) goto L5c
            goto L15f
        L5c:
            r5 = r18
            r3 = r20
        L60:
            O1.s r1 = (O1.s) r1
            long r11 = r1.f14413a
            boolean r1 = r0.f14366H
            if (r1 == 0) goto L140
            if (r1 == 0) goto L13e
            if (r1 == 0) goto L13e
            O0.i$c r1 = r0.f14367a
            boolean r1 = r1.f14366H
            if (r1 != 0) goto L77
            java.lang.String r1 = "visitAncestors called on an unattached node"
            p234l1.a.b(r1)
        L77:
            O0.i$c r1 = r0.f14367a
            O0.i$c r1 = r1.f14371e
            o1.E r13 = p291o1.C5571k.g(r0)
        L7f:
            if (r13 == 0) goto L13a
            o1.b0 r14 = r13.f66494i0
            O0.i$c r14 = r14.f66680f
            int r14 = r14.f14370d
            r15 = 262144(0x40000, float:3.67342E-40)
            r14 = r14 & r15
            if (r14 == 0) goto L125
        L8c:
            if (r1 == 0) goto L125
            int r14 = r1.f14369c
            r14 = r14 & r15
            if (r14 == 0) goto L116
            r14 = r1
            r16 = 0
        L96:
            if (r14 == 0) goto L116
            boolean r7 = r14 instanceof p291o1.L0
            if (r7 == 0) goto Lbd
            o1.L0 r14 = (p291o1.L0) r14
            java.lang.Object r7 = r0.x()
            r19 = r15
            java.lang.Object r15 = r14.x()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r15)
            if (r7 == 0) goto Lb9
            java.lang.Class r7 = r14.getClass()
            java.lang.Class<h1.g> r15 = p154h1.g.class
            if (r15 != r7) goto Lb9
            r7 = r14
            goto L13b
        Lb9:
            r7 = r9
            r21 = r13
            goto L111
        Lbd:
            r19 = r15
            int r7 = r14.f14369c
            r7 = r7 & r19
            if (r7 == 0) goto Lb9
            boolean r7 = r14 instanceof p291o1.AbstractC5575m
            if (r7 == 0) goto Lb9
            r7 = r14
            o1.m r7 = (p291o1.AbstractC5575m) r7
            O0.i$c r7 = r7.f66782M
            r10 = 0
        Lcf:
            if (r7 == 0) goto L105
            int r15 = r7.f14369c
            r15 = r15 & r19
            if (r15 == 0) goto Ldc
            int r10 = r10 + 1
            if (r10 != r9) goto Le0
            r14 = r7
        Ldc:
            r21 = r13
            r13 = 0
            goto Lff
        Le0:
            if (r16 != 0) goto Lef
            B0.c r15 = new B0.c
            r9 = 16
            O0.i$c[] r9 = new O0.i.c[r9]
            r21 = r13
            r13 = 0
            r15.<init>(r13, r9)
            goto Lf4
        Lef:
            r21 = r13
            r13 = 0
            r15 = r16
        Lf4:
            if (r14 == 0) goto Lfa
            r15.e(r14)
            r14 = 0
        Lfa:
            r15.e(r7)
            r16 = r15
        Lff:
            O0.i$c r7 = r7.f14372f
            r13 = r21
            r9 = 1
            goto Lcf
        L105:
            r7 = r9
            r21 = r13
            if (r10 != r7) goto L111
        L10a:
            r15 = r19
            r13 = r21
            r9 = r7
            r10 = 2
            goto L96
        L111:
            O0.i$c r14 = p291o1.C5571k.b(r16)
            goto L10a
        L116:
            r7 = r9
            r21 = r13
            r19 = r15
            O0.i$c r1 = r1.f14371e
            r15 = r19
            r13 = r21
            r9 = r7
            r10 = 2
            goto L8c
        L125:
            r7 = r9
            r21 = r13
            o1.E r13 = r21.H()
            if (r13 == 0) goto L135
            o1.b0 r1 = r13.f66494i0
            if (r1 == 0) goto L135
            o1.I0 r1 = r1.f66679e
            goto L136
        L135:
            r1 = 0
        L136:
            r9 = r7
            r10 = 2
            goto L7f
        L13a:
            r7 = 0
        L13b:
            h1.g r7 = (p154h1.g) r7
            goto L142
        L13e:
            r7 = 0
            goto L142
        L140:
            h1.g r7 = r0.f59022Q
        L142:
            if (r7 == 0) goto L167
            long r0 = O1.s.e(r5, r11)
            long r3 = O1.s.d(r3, r11)
            r8.f59024a = r11
            r5 = 2
            r8.f59028e = r5
            r18 = r0
            r20 = r3
            r17 = r7
            r22 = r8
            java.lang.Object r1 = r17.z(r18, r20, r22)
            if (r1 != r2) goto L160
        L15f:
            return r2
        L160:
            r2 = r11
        L161:
            O1.s r1 = (O1.s) r1
            long r0 = r1.f14413a
            r11 = r2
            goto L169
        L167:
            r0 = 0
        L169:
            long r0 = O1.s.e(r11, r0)
            O1.s r2 = new O1.s
            r2.<init>(r0)
            return r2
    }
}
