package T0;

/* JADX INFO: renamed from: T0.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2350s implements T0.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f20726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f20727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T0.J f20728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T0.C2345m f20729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T0.t f20730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F.F f20731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F.H<T0.InterfaceC2346n> f20732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T0.J f20733h;

    /* JADX INFO: renamed from: T0.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20734a = null;

        static {
                T0.c[] r0 = T0.EnumC2335c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T0.c r1 = T0.EnumC2335c.Redirected     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T0.c r1 = T0.EnumC2335c.Cancelled     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T0.c r1 = T0.EnumC2335c.RedirectCancelled     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                T0.c r1 = T0.EnumC2335c.None     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                T0.C2350s.a.f20734a = r0
                return
        }
    }

    /* JADX INFO: renamed from: T0.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<T0.J, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ T0.J f20735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T0.C2350s f20736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.n f20737c;

        public b(T0.J r1, T0.C2350s r2, p308oi.l<? super T0.J, java.lang.Boolean> r3) {
                r0 = this;
                r0.f20735a = r1
                r0.f20736b = r2
                kotlin.jvm.internal.n r3 = (kotlin.jvm.internal.n) r3
                r0.f20737c = r3
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(T0.J r2) {
                r1 = this;
                T0.J r2 = (T0.J) r2
                T0.J r0 = r1.f20735a
                boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
                if (r0 == 0) goto Lc
                r1 = 0
                goto L22
            Lc:
                T0.s r0 = r1.f20736b
                T0.J r0 = r0.f20728c
                boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
                if (r0 != 0) goto L27
                kotlin.jvm.internal.n r1 = r1.f20737c
                java.lang.Object r1 = r1.invoke(r2)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
            L22:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
            L27:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "Focus search landed at the root."
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: renamed from: T0.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<T0.J, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Boolean> f20738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f20739b;

        public c(kotlin.jvm.internal.F<java.lang.Boolean> r1, int r2) {
                r0 = this;
                r0.f20738a = r1
                r0.f20739b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(T0.J r2) {
                r1 = this;
                T0.J r2 = (T0.J) r2
                int r0 = r1.f20739b
                boolean r2 = r2.v(r0)
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                kotlin.jvm.internal.F<java.lang.Boolean> r1 = r1.f20738a
                r1.f62969a = r2
                return r2
        }
    }

    /* JADX INFO: renamed from: T0.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<T0.J, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f20740a;

        public d(int r1) {
                r0 = this;
                r0.f20740a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(T0.J r1) {
                r0 = this;
                T0.J r1 = (T0.J) r1
                int r0 = r0.f20740a
                boolean r0 = r1.v(r0)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    public C2350s(androidx.compose.ui.platform.a r4, androidx.compose.ui.platform.a r5) {
            r3 = this;
            r3.<init>()
            r3.f20726a = r4
            r3.f20727b = r5
            T0.J r4 = new T0.J
            r0 = 2
            r1 = 0
            r2 = 14
            r4.<init>(r0, r1, r2)
            r3.f20728c = r4
            T0.m r4 = new T0.m
            r4.<init>(r3, r5)
            r3.f20729d = r4
            T0.t r4 = new T0.t
            r4.<init>(r3)
            r3.f20730e = r4
            F.H r4 = new F.H
            r5 = 1
            r4.<init>(r5)
            r3.f20732g = r4
            return
    }

    @Override // T0.r
    public final T0.t a() {
            r0 = this;
            T0.t r0 = r0.f20730e
            return r0
    }

    @Override // T0.r
    public final java.lang.Boolean b(int r20, U0.d r21, p308oi.l<? super T0.J, java.lang.Boolean> r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            T0.J r4 = r0.f20728c
            T0.J r5 = T0.L.a(r4)
            androidx.compose.ui.platform.a r6 = r0.f20727b
            r7 = 1
            r8 = 8
            r9 = 7
            r10 = 4
            r11 = 3
            r12 = 6
            r13 = 5
            r14 = 2
            r16 = 0
            if (r5 == 0) goto L1c7
            O1.n r17 = r6.getLayoutDirection()
            T0.y r15 = r5.t2()
            if (r1 != r7) goto L2b
            T0.A r15 = r15.f20747b
            goto Lbc
        L2b:
            if (r1 != r14) goto L31
            T0.A r15 = r15.f20748c
            goto Lbc
        L31:
            if (r1 != r13) goto L37
            T0.A r15 = r15.f20749d
            goto Lbc
        L37:
            if (r1 != r12) goto L3d
            T0.A r15 = r15.f20750e
            goto Lbc
        L3d:
            if (r1 != r11) goto L63
            int[] r18 = T0.L.a.f20697a
            int r17 = r17.ordinal()
            r12 = r18[r17]
            if (r12 == r7) goto L54
            if (r12 != r14) goto L4e
            T0.A r12 = r15.f20754i
            goto L56
        L4e:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L54:
            T0.A r12 = r15.f20753h
        L56:
            T0.A r13 = T0.A.f20678b
            if (r12 != r13) goto L5c
            r12 = r16
        L5c:
            if (r12 != 0) goto L61
            T0.A r15 = r15.f20751f
            goto Lbc
        L61:
            r15 = r12
            goto Lbc
        L63:
            if (r1 != r10) goto L87
            int[] r12 = T0.L.a.f20697a
            int r13 = r17.ordinal()
            r12 = r12[r13]
            if (r12 == r7) goto L7a
            if (r12 != r14) goto L74
            T0.A r12 = r15.f20753h
            goto L7c
        L74:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L7a:
            T0.A r12 = r15.f20754i
        L7c:
            T0.A r13 = T0.A.f20678b
            if (r12 != r13) goto L82
            r12 = r16
        L82:
            if (r12 != 0) goto L61
            T0.A r15 = r15.f20752g
            goto Lbc
        L87:
            if (r1 != r9) goto L8a
            goto L8c
        L8a:
            if (r1 != r8) goto L1bf
        L8c:
            T0.b r12 = new T0.b
            r12.<init>(r1)
            o1.q0 r13 = p291o1.C5571k.h(r5)
            T0.r r13 = r13.getFocusOwner()
            T0.J r8 = r13.f()
            if (r1 != r9) goto La5
            kotlin.jvm.internal.n r15 = r15.f20755j
            r15.invoke(r12)
            goto Laa
        La5:
            kotlin.jvm.internal.n r15 = r15.f20756k
            r15.invoke(r12)
        Laa:
            boolean r12 = r12.f20713b
            if (r12 == 0) goto Lb1
            T0.A r15 = T0.A.f20679c
            goto Lbc
        Lb1:
            T0.J r12 = r13.f()
            if (r8 == r12) goto Lba
            T0.A r15 = T0.A.f20680d
            goto Lbc
        Lba:
            T0.A r15 = T0.A.f20678b
        Lbc:
            T0.A r8 = T0.A.f20679c
            boolean r12 = kotlin.jvm.internal.l.c(r15, r8)
            if (r12 == 0) goto Lc6
            goto L224
        Lc6:
            T0.A r12 = T0.A.f20680d
            boolean r12 = kotlin.jvm.internal.l.c(r15, r12)
            if (r12 == 0) goto Ldb
            T0.J r0 = T0.L.a(r4)
            if (r0 == 0) goto L224
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            return r0
        Ldb:
            T0.A r12 = T0.A.f20678b
            boolean r13 = kotlin.jvm.internal.l.c(r15, r12)
            if (r13 != 0) goto L1c9
            java.lang.String r0 = "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"
            if (r15 == r12) goto L1b9
            if (r15 == r8) goto L1b3
            B0.c<T0.E> r0 = r15.f20681a
            int r1 = r0.f757c
            if (r1 != 0) goto Lf9
            java.lang.String r0 = "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.io.PrintStream r1 = java.lang.System.out
            r1.println(r0)
            r15 = 0
            goto L1ae
        Lf9:
            T[] r0 = r0.f755a
            r2 = 0
            r4 = 0
        Lfd:
            if (r2 >= r1) goto L1ad
            r5 = r0[r2]
            T0.E r5 = (T0.E) r5
            O0.i$c r6 = r5.g()
            boolean r6 = r6.f14366H
            if (r6 != 0) goto L110
            java.lang.String r6 = "visitChildren called on an unattached node"
            p234l1.a.b(r6)
        L110:
            B0.c r6 = new B0.c
            r8 = 16
            O0.i$c[] r9 = new O0.i.c[r8]
            r8 = 0
            r6.<init>(r8, r9)
            O0.i$c r8 = r5.g()
            O0.i$c r8 = r8.f14372f
            if (r8 != 0) goto L12a
            O0.i$c r5 = r5.g()
            p291o1.C5571k.a(r6, r5)
            goto L12d
        L12a:
            r6.e(r8)
        L12d:
            int r5 = r6.f757c
            if (r5 == 0) goto L1a9
            int r5 = r5 + (-1)
            java.lang.Object r5 = r6.t(r5)
            O0.i$c r5 = (O0.i.c) r5
            int r8 = r5.f14370d
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 != 0) goto L143
            p291o1.C5571k.a(r6, r5)
            goto L12d
        L143:
            if (r5 == 0) goto L12d
            int r8 = r5.f14369c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L1a6
            r8 = r16
        L14d:
            if (r5 == 0) goto L12d
            boolean r9 = r5 instanceof T0.J
            if (r9 == 0) goto L163
            T0.J r5 = (T0.J) r5
            java.lang.Object r5 = r3.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L1a1
            r4 = r7
            goto L1a9
        L163:
            int r9 = r5.f14369c
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L1a1
            boolean r9 = r5 instanceof p291o1.AbstractC5575m
            if (r9 == 0) goto L1a1
            r9 = r5
            o1.m r9 = (p291o1.AbstractC5575m) r9
            O0.i$c r9 = r9.f66782M
            r10 = r9
            r9 = r8
            r8 = 0
        L175:
            if (r10 == 0) goto L19c
            int r11 = r10.f14369c
            r11 = r11 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L199
            int r8 = r8 + 1
            if (r8 != r7) goto L183
            r5 = r10
            goto L199
        L183:
            if (r9 != 0) goto L18f
            B0.c r9 = new B0.c
            r11 = 16
            O0.i$c[] r12 = new O0.i.c[r11]
            r11 = 0
            r9.<init>(r11, r12)
        L18f:
            if (r5 == 0) goto L196
            r9.e(r5)
            r5 = r16
        L196:
            r9.e(r10)
        L199:
            O0.i$c r10 = r10.f14372f
            goto L175
        L19c:
            if (r8 != r7) goto L1a0
            r8 = r9
            goto L14d
        L1a0:
            r8 = r9
        L1a1:
            O0.i$c r5 = p291o1.C5571k.b(r8)
            goto L14d
        L1a6:
            O0.i$c r5 = r5.f14372f
            goto L143
        L1a9:
            int r2 = r2 + 1
            goto Lfd
        L1ad:
            r15 = r4
        L1ae:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r15)
            return r0
        L1b3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L1b9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L1bf:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "invalid FocusDirection"
            r0.<init>(r1)
            throw r0
        L1c7:
            r5 = r16
        L1c9:
            O1.n r6 = r6.getLayoutDirection()
            T0.s$b r8 = new T0.s$b
            r8.<init>(r5, r0, r3)
            if (r1 != r7) goto L1d5
            goto L1d7
        L1d5:
            if (r1 != r14) goto L1f1
        L1d7:
            if (r1 != r7) goto L1de
            boolean r0 = T0.N.b(r4, r8)
            goto L1e4
        L1de:
            if (r1 != r14) goto L1e9
            boolean r0 = T0.N.a(r4, r8)
        L1e4:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1e9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This function should only be used for 1-D focus search"
            r0.<init>(r1)
            throw r0
        L1f1:
            if (r1 != r11) goto L1f4
            goto L1fe
        L1f4:
            if (r1 != r10) goto L1f7
            goto L1fe
        L1f7:
            r0 = 5
            if (r1 != r0) goto L1fb
            goto L1fe
        L1fb:
            r0 = 6
            if (r1 != r0) goto L203
        L1fe:
            java.lang.Boolean r0 = T0.Q.k(r1, r8, r4, r2)
            return r0
        L203:
            if (r1 != r9) goto L225
            int[] r0 = T0.L.a.f20697a
            int r1 = r6.ordinal()
            r0 = r0[r1]
            if (r0 == r7) goto L219
            if (r0 != r14) goto L213
            r10 = r11
            goto L219
        L213:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L219:
            T0.J r0 = T0.L.a(r4)
            if (r0 == 0) goto L224
            java.lang.Boolean r0 = T0.Q.k(r10, r8, r0, r2)
            return r0
        L224:
            return r16
        L225:
            r0 = 8
            if (r1 != r0) goto L2f4
            T0.J r0 = T0.L.a(r4)
            if (r0 == 0) goto L2d8
            O0.i$c r1 = r0.f14367a
            boolean r1 = r1.f14366H
            if (r1 != 0) goto L23a
            java.lang.String r1 = "visitAncestors called on an unattached node"
            p234l1.a.b(r1)
        L23a:
            O0.i$c r1 = r0.f14367a
            O0.i$c r1 = r1.f14371e
            o1.E r0 = p291o1.C5571k.g(r0)
        L242:
            if (r0 == 0) goto L2d8
            o1.b0 r2 = r0.f66494i0
            O0.i$c r2 = r2.f66680f
            int r2 = r2.f14370d
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L2c0
        L24e:
            if (r1 == 0) goto L2c0
            int r2 = r1.f14369c
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L2ba
            r2 = r1
            r3 = r16
        L259:
            if (r2 == 0) goto L2ba
            boolean r5 = r2 instanceof T0.J
            if (r5 == 0) goto L271
            T0.J r2 = (T0.J) r2
            T0.y r5 = r2.t2()
            boolean r5 = r5.f20746a
            if (r5 == 0) goto L26d
            r16 = r2
            goto L2d8
        L26d:
            r10 = 0
            r11 = 16
            goto L2b5
        L271:
            int r5 = r2.f14369c
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L26d
            boolean r5 = r2 instanceof p291o1.AbstractC5575m
            if (r5 == 0) goto L26d
            r5 = r2
            o1.m r5 = (p291o1.AbstractC5575m) r5
            O0.i$c r5 = r5.f66782M
            r6 = 0
        L281:
            if (r5 == 0) goto L2af
            int r9 = r5.f14369c
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L28e
            int r6 = r6 + 1
            if (r6 != r7) goto L292
            r2 = r5
        L28e:
            r10 = 0
            r11 = 16
            goto L2ac
        L292:
            if (r3 != 0) goto L29f
            B0.c r3 = new B0.c
            r11 = 16
            O0.i$c[] r9 = new O0.i.c[r11]
            r10 = 0
            r3.<init>(r10, r9)
            goto L2a2
        L29f:
            r10 = 0
            r11 = 16
        L2a2:
            if (r2 == 0) goto L2a9
            r3.e(r2)
            r2 = r16
        L2a9:
            r3.e(r5)
        L2ac:
            O0.i$c r5 = r5.f14372f
            goto L281
        L2af:
            r10 = 0
            r11 = 16
            if (r6 != r7) goto L2b5
            goto L259
        L2b5:
            O0.i$c r2 = p291o1.C5571k.b(r3)
            goto L259
        L2ba:
            r10 = 0
            r11 = 16
            O0.i$c r1 = r1.f14371e
            goto L24e
        L2c0:
            r10 = 0
            r11 = 16
            o1.E r0 = r0.H()
            if (r0 == 0) goto L2d1
            o1.b0 r1 = r0.f66494i0
            if (r1 == 0) goto L2d1
            o1.I0 r1 = r1.f66679e
            goto L242
        L2d1:
            r1 = r16
            goto L242
        L2d5:
            r0 = r16
            goto L2da
        L2d8:
            r10 = 0
            goto L2d5
        L2da:
            if (r0 == 0) goto L2ee
            boolean r1 = r0.equals(r4)
            if (r1 == 0) goto L2e3
            goto L2ee
        L2e3:
            java.lang.Object r0 = r8.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r15 = r0.booleanValue()
            goto L2ef
        L2ee:
            r15 = r10
        L2ef:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r15)
            return r0
        L2f4:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Focus search invoked with invalid FocusDirection "
            r2.<init>(r3)
            java.lang.String r1 = T0.C2339g.a(r1)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // T0.r
    public final boolean c(int r6, boolean r7) {
            r5 = this;
            T0.J r0 = r5.f()
            androidx.compose.ui.platform.a r1 = r5.f20726a
            r2 = 1
            if (r0 == 0) goto L14
            boolean r0 = r0.f20685L
            if (r0 != r2) goto L14
            boolean r0 = r1.z(r6)
            if (r0 == 0) goto L14
            goto L78
        L14:
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r0.f62969a = r3
            T0.J r3 = r5.f()
            U0.d r1 = r1.getEmbeddedViewFocusRect()
            T0.s$c r4 = new T0.s$c
            r4.<init>(r0, r6)
            java.lang.Boolean r1 = r5.b(r6, r1, r4)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.l.c(r1, r4)
            if (r4 == 0) goto L3d
            T0.J r4 = r5.f()
            if (r3 == r4) goto L3d
            goto L78
        L3d:
            r3 = 0
            if (r1 == 0) goto L79
            T r4 = r0.f62969a
            if (r4 != 0) goto L45
            goto L79
        L45:
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L56
            T r0 = r0.f62969a
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L56
            goto L78
        L56:
            if (r6 != r2) goto L59
            goto L5c
        L59:
            r0 = 2
            if (r6 != r0) goto L79
        L5c:
            if (r7 == 0) goto L79
            boolean r7 = r5.r(r6, r3, r3)
            if (r7 == 0) goto L79
            T0.u r7 = new T0.u
            r7.<init>(r6)
            r0 = 0
            java.lang.Boolean r5 = r5.b(r6, r0, r7)
            if (r5 == 0) goto L75
            boolean r5 = r5.booleanValue()
            goto L76
        L75:
            r5 = r3
        L76:
            if (r5 == 0) goto L79
        L78:
            return r2
        L79:
            return r3
    }

    @Override // T0.InterfaceC2347o
    public final boolean d(int r2) {
            r1 = this;
            r0 = 1
            boolean r1 = r1.c(r2, r0)
            return r1
    }

    @Override // T0.r
    public final boolean e(android.view.KeyEvent r13) {
            r12 = this;
            T0.m r13 = r12.f20729d
            boolean r13 = r13.f20724e
            r0 = 0
            if (r13 == 0) goto Lf
            java.lang.String r12 = "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated."
            java.io.PrintStream r13 = java.lang.System.out
            r13.println(r12)
            return r0
        Lf:
            T0.J r12 = r12.f20728c
            T0.J r12 = T0.L.a(r12)
            r13 = 1
            java.lang.String r1 = "visitAncestors called on an unattached node"
            r2 = 131072(0x20000, float:1.83671E-40)
            r3 = 16
            r4 = 0
            if (r12 == 0) goto L98
            O0.i$c r5 = r12.f14367a
            boolean r5 = r5.f14366H
            if (r5 != 0) goto L28
            p234l1.a.b(r1)
        L28:
            O0.i$c r5 = r12.f14367a
            o1.E r12 = p291o1.C5571k.g(r12)
        L2e:
            if (r12 == 0) goto L94
            o1.b0 r6 = r12.f66494i0
            O0.i$c r6 = r6.f66680f
            int r6 = r6.f14370d
            r6 = r6 & r2
            if (r6 == 0) goto L85
        L39:
            if (r5 == 0) goto L85
            int r6 = r5.f14369c
            r6 = r6 & r2
            if (r6 == 0) goto L82
            r7 = r4
            r6 = r5
        L42:
            if (r6 == 0) goto L82
            boolean r8 = r6 instanceof p133g1.h
            if (r8 == 0) goto L49
            goto L95
        L49:
            int r8 = r6.f14369c
            r8 = r8 & r2
            if (r8 == 0) goto L7d
            boolean r8 = r6 instanceof p291o1.AbstractC5575m
            if (r8 == 0) goto L7d
            r8 = r6
            o1.m r8 = (p291o1.AbstractC5575m) r8
            O0.i$c r8 = r8.f66782M
            r9 = r0
        L58:
            if (r8 == 0) goto L7a
            int r10 = r8.f14369c
            r10 = r10 & r2
            if (r10 == 0) goto L77
            int r9 = r9 + 1
            if (r9 != r13) goto L65
            r6 = r8
            goto L77
        L65:
            if (r7 != 0) goto L6e
            B0.c r7 = new B0.c
            O0.i$c[] r10 = new O0.i.c[r3]
            r7.<init>(r0, r10)
        L6e:
            if (r6 == 0) goto L74
            r7.e(r6)
            r6 = r4
        L74:
            r7.e(r8)
        L77:
            O0.i$c r8 = r8.f14372f
            goto L58
        L7a:
            if (r9 != r13) goto L7d
            goto L42
        L7d:
            O0.i$c r6 = p291o1.C5571k.b(r7)
            goto L42
        L82:
            O0.i$c r5 = r5.f14371e
            goto L39
        L85:
            o1.E r12 = r12.H()
            if (r12 == 0) goto L92
            o1.b0 r5 = r12.f66494i0
            if (r5 == 0) goto L92
            o1.I0 r5 = r5.f66679e
            goto L2e
        L92:
            r5 = r4
            goto L2e
        L94:
            r6 = r4
        L95:
            g1.h r6 = (p133g1.h) r6
            goto L99
        L98:
            r6 = r4
        L99:
            if (r6 == 0) goto L1f4
            O0.i$c r12 = r6.g()
            boolean r12 = r12.f14366H
            if (r12 != 0) goto La6
            p234l1.a.b(r1)
        La6:
            O0.i$c r12 = r6.g()
            O0.i$c r12 = r12.f14371e
            o1.E r1 = p291o1.C5571k.g(r6)
            r5 = r4
        Lb1:
            if (r1 == 0) goto L121
            o1.b0 r7 = r1.f66494i0
            O0.i$c r7 = r7.f66680f
            int r7 = r7.f14370d
            r7 = r7 & r2
            if (r7 == 0) goto L112
        Lbc:
            if (r12 == 0) goto L112
            int r7 = r12.f14369c
            r7 = r7 & r2
            if (r7 == 0) goto L10f
            r7 = r12
            r8 = r4
        Lc5:
            if (r7 == 0) goto L10f
            boolean r9 = r7 instanceof p133g1.h
            if (r9 == 0) goto Ld6
            if (r5 != 0) goto Ld2
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        Ld2:
            r5.add(r7)
            goto L10a
        Ld6:
            int r9 = r7.f14369c
            r9 = r9 & r2
            if (r9 == 0) goto L10a
            boolean r9 = r7 instanceof p291o1.AbstractC5575m
            if (r9 == 0) goto L10a
            r9 = r7
            o1.m r9 = (p291o1.AbstractC5575m) r9
            O0.i$c r9 = r9.f66782M
            r10 = r0
        Le5:
            if (r9 == 0) goto L107
            int r11 = r9.f14369c
            r11 = r11 & r2
            if (r11 == 0) goto L104
            int r10 = r10 + 1
            if (r10 != r13) goto Lf2
            r7 = r9
            goto L104
        Lf2:
            if (r8 != 0) goto Lfb
            B0.c r8 = new B0.c
            O0.i$c[] r11 = new O0.i.c[r3]
            r8.<init>(r0, r11)
        Lfb:
            if (r7 == 0) goto L101
            r8.e(r7)
            r7 = r4
        L101:
            r8.e(r9)
        L104:
            O0.i$c r9 = r9.f14372f
            goto Le5
        L107:
            if (r10 != r13) goto L10a
            goto Lc5
        L10a:
            O0.i$c r7 = p291o1.C5571k.b(r8)
            goto Lc5
        L10f:
            O0.i$c r12 = r12.f14371e
            goto Lbc
        L112:
            o1.E r1 = r1.H()
            if (r1 == 0) goto L11f
            o1.b0 r12 = r1.f66494i0
            if (r12 == 0) goto L11f
            o1.I0 r12 = r12.f66679e
            goto Lb1
        L11f:
            r12 = r4
            goto Lb1
        L121:
            if (r5 == 0) goto L140
            int r12 = r5.size()
            int r12 = r12 + (-1)
            if (r12 < 0) goto L140
        L12b:
            int r1 = r12 + (-1)
            java.lang.Object r12 = r5.get(r12)
            g1.h r12 = (p133g1.h) r12
            boolean r12 = r12.E()
            if (r12 == 0) goto L13b
            goto L1f0
        L13b:
            if (r1 >= 0) goto L13e
            goto L140
        L13e:
            r12 = r1
            goto L12b
        L140:
            O0.i$c r12 = r6.g()
            r1 = r4
        L145:
            if (r12 == 0) goto L18e
            boolean r7 = r12 instanceof p133g1.h
            if (r7 == 0) goto L155
            g1.h r12 = (p133g1.h) r12
            boolean r12 = r12.E()
            if (r12 == 0) goto L189
            goto L1f0
        L155:
            int r7 = r12.f14369c
            r7 = r7 & r2
            if (r7 == 0) goto L189
            boolean r7 = r12 instanceof p291o1.AbstractC5575m
            if (r7 == 0) goto L189
            r7 = r12
            o1.m r7 = (p291o1.AbstractC5575m) r7
            O0.i$c r7 = r7.f66782M
            r8 = r0
        L164:
            if (r7 == 0) goto L186
            int r9 = r7.f14369c
            r9 = r9 & r2
            if (r9 == 0) goto L183
            int r8 = r8 + 1
            if (r8 != r13) goto L171
            r12 = r7
            goto L183
        L171:
            if (r1 != 0) goto L17a
            B0.c r1 = new B0.c
            O0.i$c[] r9 = new O0.i.c[r3]
            r1.<init>(r0, r9)
        L17a:
            if (r12 == 0) goto L180
            r1.e(r12)
            r12 = r4
        L180:
            r1.e(r7)
        L183:
            O0.i$c r7 = r7.f14372f
            goto L164
        L186:
            if (r8 != r13) goto L189
            goto L145
        L189:
            O0.i$c r12 = p291o1.C5571k.b(r1)
            goto L145
        L18e:
            O0.i$c r12 = r6.g()
            r1 = r4
        L193:
            if (r12 == 0) goto L1db
            boolean r6 = r12 instanceof p133g1.h
            if (r6 == 0) goto L1a2
            g1.h r12 = (p133g1.h) r12
            boolean r12 = r12.Q1()
            if (r12 == 0) goto L1d6
            goto L1f0
        L1a2:
            int r6 = r12.f14369c
            r6 = r6 & r2
            if (r6 == 0) goto L1d6
            boolean r6 = r12 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L1d6
            r6 = r12
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = r0
        L1b1:
            if (r6 == 0) goto L1d3
            int r8 = r6.f14369c
            r8 = r8 & r2
            if (r8 == 0) goto L1d0
            int r7 = r7 + 1
            if (r7 != r13) goto L1be
            r12 = r6
            goto L1d0
        L1be:
            if (r1 != 0) goto L1c7
            B0.c r1 = new B0.c
            O0.i$c[] r8 = new O0.i.c[r3]
            r1.<init>(r0, r8)
        L1c7:
            if (r12 == 0) goto L1cd
            r1.e(r12)
            r12 = r4
        L1cd:
            r1.e(r6)
        L1d0:
            O0.i$c r6 = r6.f14372f
            goto L1b1
        L1d3:
            if (r7 != r13) goto L1d6
            goto L193
        L1d6:
            O0.i$c r12 = p291o1.C5571k.b(r1)
            goto L193
        L1db:
            if (r5 == 0) goto L1f4
            int r12 = r5.size()
            r1 = r0
        L1e2:
            if (r1 >= r12) goto L1f4
            java.lang.Object r2 = r5.get(r1)
            g1.h r2 = (p133g1.h) r2
            boolean r2 = r2.Q1()
            if (r2 == 0) goto L1f1
        L1f0:
            return r13
        L1f1:
            int r1 = r1 + 1
            goto L1e2
        L1f4:
            return r0
    }

    @Override // T0.r
    public final T0.J f() {
            r2 = this;
            T0.J r2 = r2.f20733h
            if (r2 == 0) goto La
            boolean r0 = r2.f14366H
            r1 = 1
            if (r0 != r1) goto La
            return r2
        La:
            r2 = 0
            return r2
    }

    @Override // T0.r
    public final void g(T0.J r2) {
            r1 = this;
            T0.m r1 = r1.f20729d
            F.L<T0.J> r0 = r1.f20722c
            boolean r2 = r0.d(r2)
            if (r2 == 0) goto Ld
            r1.a()
        Ld:
            return
    }

    @Override // T0.r
    public final boolean h(p214k1.b r12, p312p1.C5672n r13) {
            r11 = this;
            T0.m r12 = r11.f20729d
            boolean r12 = r12.f20724e
            r0 = 0
            if (r12 == 0) goto Lf
            java.lang.String r11 = "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated."
            java.io.PrintStream r12 = java.lang.System.out
            r12.println(r11)
            return r0
        Lf:
            T0.J r11 = r11.f20728c
            T0.J r11 = T0.L.a(r11)
            r12 = 1
            java.lang.String r1 = "visitAncestors called on an unattached node"
            r2 = 16
            r3 = 0
            if (r11 == 0) goto L9a
            O0.i$c r4 = r11.f14367a
            boolean r4 = r4.f14366H
            if (r4 != 0) goto L26
            p234l1.a.b(r1)
        L26:
            O0.i$c r4 = r11.f14367a
            o1.E r11 = p291o1.C5571k.g(r11)
        L2c:
            if (r11 == 0) goto L96
            o1.b0 r5 = r11.f66494i0
            O0.i$c r5 = r5.f66680f
            int r5 = r5.f14370d
            r5 = r5 & 16384(0x4000, float:2.2959E-41)
            if (r5 == 0) goto L87
        L38:
            if (r4 == 0) goto L87
            int r5 = r4.f14369c
            r5 = r5 & 16384(0x4000, float:2.2959E-41)
            if (r5 == 0) goto L84
            r6 = r3
            r5 = r4
        L42:
            if (r5 == 0) goto L84
            boolean r7 = r5 instanceof p214k1.a
            if (r7 == 0) goto L49
            goto L97
        L49:
            int r7 = r5.f14369c
            r7 = r7 & 16384(0x4000, float:2.2959E-41)
            if (r7 == 0) goto L7f
            boolean r7 = r5 instanceof p291o1.AbstractC5575m
            if (r7 == 0) goto L7f
            r7 = r5
            o1.m r7 = (p291o1.AbstractC5575m) r7
            O0.i$c r7 = r7.f66782M
            r8 = r0
        L59:
            if (r7 == 0) goto L7c
            int r9 = r7.f14369c
            r9 = r9 & 16384(0x4000, float:2.2959E-41)
            if (r9 == 0) goto L79
            int r8 = r8 + 1
            if (r8 != r12) goto L67
            r5 = r7
            goto L79
        L67:
            if (r6 != 0) goto L70
            B0.c r6 = new B0.c
            O0.i$c[] r9 = new O0.i.c[r2]
            r6.<init>(r0, r9)
        L70:
            if (r5 == 0) goto L76
            r6.e(r5)
            r5 = r3
        L76:
            r6.e(r7)
        L79:
            O0.i$c r7 = r7.f14372f
            goto L59
        L7c:
            if (r8 != r12) goto L7f
            goto L42
        L7f:
            O0.i$c r5 = p291o1.C5571k.b(r6)
            goto L42
        L84:
            O0.i$c r4 = r4.f14371e
            goto L38
        L87:
            o1.E r11 = r11.H()
            if (r11 == 0) goto L94
            o1.b0 r4 = r11.f66494i0
            if (r4 == 0) goto L94
            o1.I0 r4 = r4.f66679e
            goto L2c
        L94:
            r4 = r3
            goto L2c
        L96:
            r5 = r3
        L97:
            k1.a r5 = (p214k1.a) r5
            goto L9b
        L9a:
            r5 = r3
        L9b:
            if (r5 == 0) goto L1f5
            O0.i$c r11 = r5.g()
            boolean r11 = r11.f14366H
            if (r11 != 0) goto La8
            p234l1.a.b(r1)
        La8:
            O0.i$c r11 = r5.g()
            O0.i$c r11 = r11.f14371e
            o1.E r1 = p291o1.C5571k.g(r5)
            r4 = r3
        Lb3:
            if (r1 == 0) goto L127
            o1.b0 r6 = r1.f66494i0
            O0.i$c r6 = r6.f66680f
            int r6 = r6.f14370d
            r6 = r6 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L118
        Lbf:
            if (r11 == 0) goto L118
            int r6 = r11.f14369c
            r6 = r6 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L115
            r6 = r11
            r7 = r3
        Lc9:
            if (r6 == 0) goto L115
            boolean r8 = r6 instanceof p214k1.a
            if (r8 == 0) goto Lda
            if (r4 != 0) goto Ld6
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        Ld6:
            r4.add(r6)
            goto L110
        Lda:
            int r8 = r6.f14369c
            r8 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r8 == 0) goto L110
            boolean r8 = r6 instanceof p291o1.AbstractC5575m
            if (r8 == 0) goto L110
            r8 = r6
            o1.m r8 = (p291o1.AbstractC5575m) r8
            O0.i$c r8 = r8.f66782M
            r9 = r0
        Lea:
            if (r8 == 0) goto L10d
            int r10 = r8.f14369c
            r10 = r10 & 16384(0x4000, float:2.2959E-41)
            if (r10 == 0) goto L10a
            int r9 = r9 + 1
            if (r9 != r12) goto Lf8
            r6 = r8
            goto L10a
        Lf8:
            if (r7 != 0) goto L101
            B0.c r7 = new B0.c
            O0.i$c[] r10 = new O0.i.c[r2]
            r7.<init>(r0, r10)
        L101:
            if (r6 == 0) goto L107
            r7.e(r6)
            r6 = r3
        L107:
            r7.e(r8)
        L10a:
            O0.i$c r8 = r8.f14372f
            goto Lea
        L10d:
            if (r9 != r12) goto L110
            goto Lc9
        L110:
            O0.i$c r6 = p291o1.C5571k.b(r7)
            goto Lc9
        L115:
            O0.i$c r11 = r11.f14371e
            goto Lbf
        L118:
            o1.E r1 = r1.H()
            if (r1 == 0) goto L125
            o1.b0 r11 = r1.f66494i0
            if (r11 == 0) goto L125
            o1.I0 r11 = r11.f66679e
            goto Lb3
        L125:
            r11 = r3
            goto Lb3
        L127:
            if (r4 == 0) goto L141
            int r11 = r4.size()
            int r11 = r11 + (-1)
            if (r11 < 0) goto L141
        L131:
            int r1 = r11 + (-1)
            java.lang.Object r11 = r4.get(r11)
            k1.a r11 = (p214k1.a) r11
            r11.getClass()
            if (r1 >= 0) goto L13f
            goto L141
        L13f:
            r11 = r1
            goto L131
        L141:
            O0.i$c r11 = r5.g()
            r1 = r3
        L146:
            if (r11 == 0) goto L18a
            boolean r6 = r11 instanceof p214k1.a
            if (r6 == 0) goto L14f
            k1.a r11 = (p214k1.a) r11
            goto L185
        L14f:
            int r6 = r11.f14369c
            r6 = r6 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L185
            boolean r6 = r11 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L185
            r6 = r11
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = r0
        L15f:
            if (r6 == 0) goto L182
            int r8 = r6.f14369c
            r8 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r8 == 0) goto L17f
            int r7 = r7 + 1
            if (r7 != r12) goto L16d
            r11 = r6
            goto L17f
        L16d:
            if (r1 != 0) goto L176
            B0.c r1 = new B0.c
            O0.i$c[] r8 = new O0.i.c[r2]
            r1.<init>(r0, r8)
        L176:
            if (r11 == 0) goto L17c
            r1.e(r11)
            r11 = r3
        L17c:
            r1.e(r6)
        L17f:
            O0.i$c r6 = r6.f14372f
            goto L15f
        L182:
            if (r7 != r12) goto L185
            goto L146
        L185:
            O0.i$c r11 = p291o1.C5571k.b(r1)
            goto L146
        L18a:
            java.lang.Object r11 = r13.invoke()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L197
            return r12
        L197:
            O0.i$c r11 = r5.g()
            r13 = r3
        L19c:
            if (r11 == 0) goto L1e0
            boolean r1 = r11 instanceof p214k1.a
            if (r1 == 0) goto L1a5
            k1.a r11 = (p214k1.a) r11
            goto L1db
        L1a5:
            int r1 = r11.f14369c
            r1 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L1db
            boolean r1 = r11 instanceof p291o1.AbstractC5575m
            if (r1 == 0) goto L1db
            r1 = r11
            o1.m r1 = (p291o1.AbstractC5575m) r1
            O0.i$c r1 = r1.f66782M
            r5 = r0
        L1b5:
            if (r1 == 0) goto L1d8
            int r6 = r1.f14369c
            r6 = r6 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L1d5
            int r5 = r5 + 1
            if (r5 != r12) goto L1c3
            r11 = r1
            goto L1d5
        L1c3:
            if (r13 != 0) goto L1cc
            B0.c r13 = new B0.c
            O0.i$c[] r6 = new O0.i.c[r2]
            r13.<init>(r0, r6)
        L1cc:
            if (r11 == 0) goto L1d2
            r13.e(r11)
            r11 = r3
        L1d2:
            r13.e(r1)
        L1d5:
            O0.i$c r1 = r1.f14372f
            goto L1b5
        L1d8:
            if (r5 != r12) goto L1db
            goto L19c
        L1db:
            O0.i$c r11 = p291o1.C5571k.b(r13)
            goto L19c
        L1e0:
            if (r4 == 0) goto L1f5
            int r11 = r4.size()
            r12 = r0
        L1e7:
            if (r12 >= r11) goto L1f5
            java.lang.Object r13 = r4.get(r12)
            k1.a r13 = (p214k1.a) r13
            r13.getClass()
            int r12 = r12 + 1
            goto L1e7
        L1f5:
            return r0
    }

    @Override // T0.r
    public final void i() {
            r0 = this;
            T0.m r0 = r0.f20729d
            r0.a()
            return
    }

    @Override // T0.r
    public final void j() {
            r13 = this;
            T0.J r13 = r13.f()
            r0 = 16
            java.lang.String r1 = "visitAncestors called on an unattached node"
            r2 = 2097152(0x200000, float:2.938736E-39)
            r3 = 0
            r4 = 1
            r5 = 0
            if (r13 == 0) goto L88
            O0.i$c r6 = r13.f14367a
            boolean r6 = r6.f14366H
            if (r6 != 0) goto L18
            p234l1.a.b(r1)
        L18:
            O0.i$c r6 = r13.f14367a
            o1.E r13 = p291o1.C5571k.g(r13)
        L1e:
            if (r13 == 0) goto L84
            o1.b0 r7 = r13.f66494i0
            O0.i$c r7 = r7.f66680f
            int r7 = r7.f14370d
            r7 = r7 & r2
            if (r7 == 0) goto L75
        L29:
            if (r6 == 0) goto L75
            int r7 = r6.f14369c
            r7 = r7 & r2
            if (r7 == 0) goto L72
            r8 = r5
            r7 = r6
        L32:
            if (r7 == 0) goto L72
            boolean r9 = r7 instanceof p112f1.d
            if (r9 == 0) goto L39
            goto L85
        L39:
            int r9 = r7.f14369c
            r9 = r9 & r2
            if (r9 == 0) goto L6d
            boolean r9 = r7 instanceof p291o1.AbstractC5575m
            if (r9 == 0) goto L6d
            r9 = r7
            o1.m r9 = (p291o1.AbstractC5575m) r9
            O0.i$c r9 = r9.f66782M
            r10 = r3
        L48:
            if (r9 == 0) goto L6a
            int r11 = r9.f14369c
            r11 = r11 & r2
            if (r11 == 0) goto L67
            int r10 = r10 + 1
            if (r10 != r4) goto L55
            r7 = r9
            goto L67
        L55:
            if (r8 != 0) goto L5e
            B0.c r8 = new B0.c
            O0.i$c[] r11 = new O0.i.c[r0]
            r8.<init>(r3, r11)
        L5e:
            if (r7 == 0) goto L64
            r8.e(r7)
            r7 = r5
        L64:
            r8.e(r9)
        L67:
            O0.i$c r9 = r9.f14372f
            goto L48
        L6a:
            if (r10 != r4) goto L6d
            goto L32
        L6d:
            O0.i$c r7 = p291o1.C5571k.b(r8)
            goto L32
        L72:
            O0.i$c r6 = r6.f14371e
            goto L29
        L75:
            o1.E r13 = r13.H()
            if (r13 == 0) goto L82
            o1.b0 r6 = r13.f66494i0
            if (r6 == 0) goto L82
            o1.I0 r6 = r6.f66679e
            goto L1e
        L82:
            r6 = r5
            goto L1e
        L84:
            r7 = r5
        L85:
            f1.d r7 = (p112f1.d) r7
            goto L89
        L88:
            r7 = r5
        L89:
            if (r7 == 0) goto L128
            O0.i$c r13 = r7.g()
            boolean r13 = r13.f14366H
            if (r13 != 0) goto L96
            p234l1.a.b(r1)
        L96:
            O0.i$c r13 = r7.g()
            O0.i$c r13 = r13.f14371e
            o1.E r1 = p291o1.C5571k.g(r7)
            r6 = r5
        La1:
            if (r1 == 0) goto L111
            o1.b0 r8 = r1.f66494i0
            O0.i$c r8 = r8.f66680f
            int r8 = r8.f14370d
            r8 = r8 & r2
            if (r8 == 0) goto L102
        Lac:
            if (r13 == 0) goto L102
            int r8 = r13.f14369c
            r8 = r8 & r2
            if (r8 == 0) goto Lff
            r8 = r13
            r9 = r5
        Lb5:
            if (r8 == 0) goto Lff
            boolean r10 = r8 instanceof p112f1.d
            if (r10 == 0) goto Lc6
            if (r6 != 0) goto Lc2
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        Lc2:
            r6.add(r8)
            goto Lfa
        Lc6:
            int r10 = r8.f14369c
            r10 = r10 & r2
            if (r10 == 0) goto Lfa
            boolean r10 = r8 instanceof p291o1.AbstractC5575m
            if (r10 == 0) goto Lfa
            r10 = r8
            o1.m r10 = (p291o1.AbstractC5575m) r10
            O0.i$c r10 = r10.f66782M
            r11 = r3
        Ld5:
            if (r10 == 0) goto Lf7
            int r12 = r10.f14369c
            r12 = r12 & r2
            if (r12 == 0) goto Lf4
            int r11 = r11 + 1
            if (r11 != r4) goto Le2
            r8 = r10
            goto Lf4
        Le2:
            if (r9 != 0) goto Leb
            B0.c r9 = new B0.c
            O0.i$c[] r12 = new O0.i.c[r0]
            r9.<init>(r3, r12)
        Leb:
            if (r8 == 0) goto Lf1
            r9.e(r8)
            r8 = r5
        Lf1:
            r9.e(r10)
        Lf4:
            O0.i$c r10 = r10.f14372f
            goto Ld5
        Lf7:
            if (r11 != r4) goto Lfa
            goto Lb5
        Lfa:
            O0.i$c r8 = p291o1.C5571k.b(r9)
            goto Lb5
        Lff:
            O0.i$c r13 = r13.f14371e
            goto Lac
        L102:
            o1.E r1 = r1.H()
            if (r1 == 0) goto L10f
            o1.b0 r13 = r1.f66494i0
            if (r13 == 0) goto L10f
            o1.I0 r13 = r13.f66679e
            goto La1
        L10f:
            r13 = r5
            goto La1
        L111:
            r7.C1()
            if (r6 == 0) goto L128
            int r13 = r6.size()
        L11a:
            if (r3 >= r13) goto L128
            java.lang.Object r0 = r6.get(r3)
            f1.d r0 = (p112f1.d) r0
            r0.C1()
            int r3 = r3 + 1
            goto L11a
        L128:
            return
    }

    @Override // T0.r
    public final boolean k() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // T0.r
    public final boolean l() {
            r11 = this;
            T0.J r11 = r11.f20728c
            boolean r0 = r11.f14366H
            r1 = 0
            if (r0 != 0) goto L9
            goto Lae
        L9:
            O0.i$c r0 = r11.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L14
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            p234l1.a.b(r0)
        L14:
            B0.c r0 = new B0.c
            r2 = 16
            O0.i$c[] r3 = new O0.i.c[r2]
            r0.<init>(r1, r3)
            O0.i$c r11 = r11.f14367a
            O0.i$c r3 = r11.f14372f
            if (r3 != 0) goto L27
            p291o1.C5571k.a(r0, r11)
            goto L2a
        L27:
            r0.e(r3)
        L2a:
            int r11 = r0.f757c
            if (r11 == 0) goto Lae
            int r11 = r11 + (-1)
            java.lang.Object r11 = r0.t(r11)
            O0.i$c r11 = (O0.i.c) r11
            int r3 = r11.f14370d
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto La9
            r3 = r11
        L3d:
            if (r3 == 0) goto La9
            boolean r4 = r3.f14366H
            if (r4 == 0) goto La9
            int r4 = r3.f14369c
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto La6
            r4 = 0
            r5 = r3
            r6 = r4
        L4c:
            if (r5 == 0) goto La6
            boolean r7 = r5 instanceof T0.J
            r8 = 1
            if (r7 == 0) goto L6b
            T0.J r5 = (T0.J) r5
            boolean r7 = r5.f14366H
            if (r7 != 0) goto L5a
            goto La1
        L5a:
            T0.y r7 = r5.t2()
            boolean r9 = r5.f14366H
            if (r9 == 0) goto La1
            boolean r5 = r5.f20685L
            if (r5 != 0) goto La1
            boolean r5 = r7.f20746a
            if (r5 == 0) goto La1
            return r8
        L6b:
            int r7 = r5.f14369c
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto La1
            boolean r7 = r5 instanceof p291o1.AbstractC5575m
            if (r7 == 0) goto La1
            r7 = r5
            o1.m r7 = (p291o1.AbstractC5575m) r7
            O0.i$c r7 = r7.f66782M
            r9 = r1
        L7b:
            if (r7 == 0) goto L9e
            int r10 = r7.f14369c
            r10 = r10 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L9b
            int r9 = r9 + 1
            if (r9 != r8) goto L89
            r5 = r7
            goto L9b
        L89:
            if (r6 != 0) goto L92
            B0.c r6 = new B0.c
            O0.i$c[] r10 = new O0.i.c[r2]
            r6.<init>(r1, r10)
        L92:
            if (r5 == 0) goto L98
            r6.e(r5)
            r5 = r4
        L98:
            r6.e(r7)
        L9b:
            O0.i$c r7 = r7.f14372f
            goto L7b
        L9e:
            if (r9 != r8) goto La1
            goto L4c
        La1:
            O0.i$c r5 = p291o1.C5571k.b(r6)
            goto L4c
        La6:
            O0.i$c r3 = r3.f14372f
            goto L3d
        La9:
            p291o1.C5571k.a(r0, r11)
            goto L2a
        Lae:
            return r1
    }

    @Override // T0.r
    public final boolean m(android.view.KeyEvent r13, p308oi.a<java.lang.Boolean> r14) {
            r12 = this;
            r0 = 1
            T0.J r1 = r12.f20728c
            java.lang.String r2 = "FocusOwnerImpl:dispatchKeyEvent"
            android.os.Trace.beginSection(r2)
            T0.m r2 = r12.f20729d     // Catch: java.lang.Throwable -> L311
            boolean r2 = r2.f20724e     // Catch: java.lang.Throwable -> L311
            r3 = 0
            if (r2 == 0) goto L1a
            java.lang.String r12 = "FocusRelatedWarning: Dispatching key event while focus system is invalidated."
            java.io.PrintStream r13 = java.lang.System.out     // Catch: java.lang.Throwable -> L311
            r13.println(r12)     // Catch: java.lang.Throwable -> L311
            android.os.Trace.endSection()
            return r3
        L1a:
            long r4 = p133g1.c.i(r13)     // Catch: java.lang.Throwable -> L311
            int r2 = p133g1.c.j(r13)     // Catch: java.lang.Throwable -> L311
            r6 = 2
            if (r2 != r6) goto L35
            F.F r2 = r12.f20731f     // Catch: java.lang.Throwable -> L311
            if (r2 != 0) goto L31
            F.F r2 = new F.F     // Catch: java.lang.Throwable -> L311
            r6 = 3
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L311
            r12.f20731f = r2     // Catch: java.lang.Throwable -> L311
        L31:
            r2.d(r4)     // Catch: java.lang.Throwable -> L311
            goto L4d
        L35:
            if (r2 != r0) goto L4d
            F.F r2 = r12.f20731f     // Catch: java.lang.Throwable -> L311
            if (r2 == 0) goto L49
            boolean r2 = r2.a(r4)     // Catch: java.lang.Throwable -> L311
            if (r2 != r0) goto L49
            F.F r12 = r12.f20731f     // Catch: java.lang.Throwable -> L311
            if (r12 == 0) goto L4d
            r12.e(r4)     // Catch: java.lang.Throwable -> L311
            goto L4d
        L49:
            android.os.Trace.endSection()
            return r3
        L4d:
            T0.J r12 = T0.L.a(r1)     // Catch: java.lang.Throwable -> L311
            java.lang.String r2 = "visitAncestors called on an unattached node"
            r4 = 16
            r5 = 0
            if (r12 == 0) goto L82
            O0.i$c r6 = r12.f14367a     // Catch: java.lang.Throwable -> L311
            boolean r6 = r6.f14366H     // Catch: java.lang.Throwable -> L311
            if (r6 != 0) goto L63
            java.lang.String r6 = "visitLocalDescendants called on an unattached node"
            p234l1.a.b(r6)     // Catch: java.lang.Throwable -> L311
        L63:
            O0.i$c r6 = r12.f14367a     // Catch: java.lang.Throwable -> L311
            int r7 = r6.f14370d     // Catch: java.lang.Throwable -> L311
            r7 = r7 & 9216(0x2400, float:1.2914E-41)
            if (r7 == 0) goto L7f
            O0.i$c r6 = r6.f14372f     // Catch: java.lang.Throwable -> L311
            r7 = r5
        L6e:
            if (r6 == 0) goto L80
            int r8 = r6.f14369c     // Catch: java.lang.Throwable -> L311
            r9 = r8 & 9216(0x2400, float:1.2914E-41)
            if (r9 == 0) goto L7c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L7b
            goto L80
        L7b:
            r7 = r6
        L7c:
            O0.i$c r6 = r6.f14372f     // Catch: java.lang.Throwable -> L311
            goto L6e
        L7f:
            r7 = r5
        L80:
            if (r7 != 0) goto L190
        L82:
            if (r12 == 0) goto L109
            O0.i$c r6 = r12.f14367a     // Catch: java.lang.Throwable -> L311
            boolean r6 = r6.f14366H     // Catch: java.lang.Throwable -> L311
            if (r6 != 0) goto L8d
            p234l1.a.b(r2)     // Catch: java.lang.Throwable -> L311
        L8d:
            O0.i$c r6 = r12.f14367a     // Catch: java.lang.Throwable -> L311
            o1.E r12 = p291o1.C5571k.g(r12)     // Catch: java.lang.Throwable -> L311
        L93:
            if (r12 == 0) goto Lfe
            o1.b0 r7 = r12.f66494i0     // Catch: java.lang.Throwable -> L311
            O0.i$c r7 = r7.f66680f     // Catch: java.lang.Throwable -> L311
            int r7 = r7.f14370d     // Catch: java.lang.Throwable -> L311
            r7 = r7 & 8192(0x2000, float:1.148E-41)
            if (r7 == 0) goto Lef
        L9f:
            if (r6 == 0) goto Lef
            int r7 = r6.f14369c     // Catch: java.lang.Throwable -> L311
            r7 = r7 & 8192(0x2000, float:1.148E-41)
            if (r7 == 0) goto Lec
            r8 = r5
            r7 = r6
        La9:
            if (r7 == 0) goto Lec
            boolean r9 = r7 instanceof p133g1.f     // Catch: java.lang.Throwable -> L311
            if (r9 == 0) goto Lb0
            goto Lff
        Lb0:
            int r9 = r7.f14369c     // Catch: java.lang.Throwable -> L311
            r9 = r9 & 8192(0x2000, float:1.148E-41)
            if (r9 == 0) goto Le7
            boolean r9 = r7 instanceof p291o1.AbstractC5575m     // Catch: java.lang.Throwable -> L311
            if (r9 == 0) goto Le7
            r9 = r7
            o1.m r9 = (p291o1.AbstractC5575m) r9     // Catch: java.lang.Throwable -> L311
            O0.i$c r9 = r9.f66782M     // Catch: java.lang.Throwable -> L311
            r10 = r3
        Lc0:
            if (r9 == 0) goto Le4
            int r11 = r9.f14369c     // Catch: java.lang.Throwable -> L311
            r11 = r11 & 8192(0x2000, float:1.148E-41)
            if (r11 == 0) goto Le1
            int r10 = r10 + r0
            if (r10 != r0) goto Lcf
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L311
            r7 = r9
            goto Le1
        Lcf:
            if (r8 != 0) goto Ld8
            B0.c r8 = new B0.c     // Catch: java.lang.Throwable -> L311
            O0.i$c[] r11 = new O0.i.c[r4]     // Catch: java.lang.Throwable -> L311
            r8.<init>(r3, r11)     // Catch: java.lang.Throwable -> L311
        Ld8:
            if (r7 == 0) goto Lde
            r8.e(r7)     // Catch: java.lang.Throwable -> L311
            r7 = r5
        Lde:
            r8.e(r9)     // Catch: java.lang.Throwable -> L311
        Le1:
            O0.i$c r9 = r9.f14372f     // Catch: java.lang.Throwable -> L311
            goto Lc0
        Le4:
            if (r10 != r0) goto Le7
            goto La9
        Le7:
            O0.i$c r7 = p291o1.C5571k.b(r8)     // Catch: java.lang.Throwable -> L311
            goto La9
        Lec:
            O0.i$c r6 = r6.f14371e     // Catch: java.lang.Throwable -> L311
            goto L9f
        Lef:
            o1.E r12 = r12.H()     // Catch: java.lang.Throwable -> L311
            if (r12 == 0) goto Lfc
            o1.b0 r6 = r12.f66494i0     // Catch: java.lang.Throwable -> L311
            if (r6 == 0) goto Lfc
            o1.I0 r6 = r6.f66679e     // Catch: java.lang.Throwable -> L311
            goto L93
        Lfc:
            r6 = r5
            goto L93
        Lfe:
            r7 = r5
        Lff:
            g1.f r7 = (p133g1.f) r7     // Catch: java.lang.Throwable -> L311
            if (r7 == 0) goto L109
            O0.i$c r7 = r7.g()     // Catch: java.lang.Throwable -> L311
            goto L190
        L109:
            O0.i$c r12 = r1.f14367a     // Catch: java.lang.Throwable -> L311
            boolean r12 = r12.f14366H     // Catch: java.lang.Throwable -> L311
            if (r12 != 0) goto L112
            p234l1.a.b(r2)     // Catch: java.lang.Throwable -> L311
        L112:
            O0.i$c r12 = r1.f14367a     // Catch: java.lang.Throwable -> L311
            O0.i$c r12 = r12.f14371e     // Catch: java.lang.Throwable -> L311
            o1.E r1 = p291o1.C5571k.g(r1)     // Catch: java.lang.Throwable -> L311
        L11a:
            if (r1 == 0) goto L185
            o1.b0 r6 = r1.f66494i0     // Catch: java.lang.Throwable -> L311
            O0.i$c r6 = r6.f66680f     // Catch: java.lang.Throwable -> L311
            int r6 = r6.f14370d     // Catch: java.lang.Throwable -> L311
            r6 = r6 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L176
        L126:
            if (r12 == 0) goto L176
            int r6 = r12.f14369c     // Catch: java.lang.Throwable -> L311
            r6 = r6 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L173
            r6 = r12
            r7 = r5
        L130:
            if (r6 == 0) goto L173
            boolean r8 = r6 instanceof p133g1.f     // Catch: java.lang.Throwable -> L311
            if (r8 == 0) goto L137
            goto L186
        L137:
            int r8 = r6.f14369c     // Catch: java.lang.Throwable -> L311
            r8 = r8 & 8192(0x2000, float:1.148E-41)
            if (r8 == 0) goto L16e
            boolean r8 = r6 instanceof p291o1.AbstractC5575m     // Catch: java.lang.Throwable -> L311
            if (r8 == 0) goto L16e
            r8 = r6
            o1.m r8 = (p291o1.AbstractC5575m) r8     // Catch: java.lang.Throwable -> L311
            O0.i$c r8 = r8.f66782M     // Catch: java.lang.Throwable -> L311
            r9 = r3
        L147:
            if (r8 == 0) goto L16b
            int r10 = r8.f14369c     // Catch: java.lang.Throwable -> L311
            r10 = r10 & 8192(0x2000, float:1.148E-41)
            if (r10 == 0) goto L168
            int r9 = r9 + r0
            if (r9 != r0) goto L156
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L311
            r6 = r8
            goto L168
        L156:
            if (r7 != 0) goto L15f
            B0.c r7 = new B0.c     // Catch: java.lang.Throwable -> L311
            O0.i$c[] r10 = new O0.i.c[r4]     // Catch: java.lang.Throwable -> L311
            r7.<init>(r3, r10)     // Catch: java.lang.Throwable -> L311
        L15f:
            if (r6 == 0) goto L165
            r7.e(r6)     // Catch: java.lang.Throwable -> L311
            r6 = r5
        L165:
            r7.e(r8)     // Catch: java.lang.Throwable -> L311
        L168:
            O0.i$c r8 = r8.f14372f     // Catch: java.lang.Throwable -> L311
            goto L147
        L16b:
            if (r9 != r0) goto L16e
            goto L130
        L16e:
            O0.i$c r6 = p291o1.C5571k.b(r7)     // Catch: java.lang.Throwable -> L311
            goto L130
        L173:
            O0.i$c r12 = r12.f14371e     // Catch: java.lang.Throwable -> L311
            goto L126
        L176:
            o1.E r1 = r1.H()     // Catch: java.lang.Throwable -> L311
            if (r1 == 0) goto L183
            o1.b0 r12 = r1.f66494i0     // Catch: java.lang.Throwable -> L311
            if (r12 == 0) goto L183
            o1.I0 r12 = r12.f66679e     // Catch: java.lang.Throwable -> L311
            goto L11a
        L183:
            r12 = r5
            goto L11a
        L185:
            r6 = r5
        L186:
            g1.f r6 = (p133g1.f) r6     // Catch: java.lang.Throwable -> L311
            if (r6 == 0) goto L18f
            O0.i$c r7 = r6.g()     // Catch: java.lang.Throwable -> L311
            goto L190
        L18f:
            r7 = r5
        L190:
            if (r7 == 0) goto L30d
            O0.i$c r12 = r7.f14367a     // Catch: java.lang.Throwable -> L311
            boolean r12 = r12.f14366H     // Catch: java.lang.Throwable -> L311
            if (r12 != 0) goto L19b
            p234l1.a.b(r2)     // Catch: java.lang.Throwable -> L311
        L19b:
            O0.i$c r12 = r7.f14367a     // Catch: java.lang.Throwable -> L311
            O0.i$c r12 = r12.f14371e     // Catch: java.lang.Throwable -> L311
            o1.E r1 = p291o1.C5571k.g(r7)     // Catch: java.lang.Throwable -> L311
            r2 = r5
        L1a4:
            if (r1 == 0) goto L219
            o1.b0 r6 = r1.f66494i0     // Catch: java.lang.Throwable -> L311
            O0.i$c r6 = r6.f66680f     // Catch: java.lang.Throwable -> L311
            int r6 = r6.f14370d     // Catch: java.lang.Throwable -> L311
            r6 = r6 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L20a
        L1b0:
            if (r12 == 0) goto L20a
            int r6 = r12.f14369c     // Catch: java.lang.Throwable -> L311
            r6 = r6 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L207
            r6 = r12
            r8 = r5
        L1ba:
            if (r6 == 0) goto L207
            boolean r9 = r6 instanceof p133g1.f     // Catch: java.lang.Throwable -> L311
            if (r9 == 0) goto L1cb
            if (r2 != 0) goto L1c7
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L311
            r2.<init>()     // Catch: java.lang.Throwable -> L311
        L1c7:
            r2.add(r6)     // Catch: java.lang.Throwable -> L311
            goto L202
        L1cb:
            int r9 = r6.f14369c     // Catch: java.lang.Throwable -> L311
            r9 = r9 & 8192(0x2000, float:1.148E-41)
            if (r9 == 0) goto L202
            boolean r9 = r6 instanceof p291o1.AbstractC5575m     // Catch: java.lang.Throwable -> L311
            if (r9 == 0) goto L202
            r9 = r6
            o1.m r9 = (p291o1.AbstractC5575m) r9     // Catch: java.lang.Throwable -> L311
            O0.i$c r9 = r9.f66782M     // Catch: java.lang.Throwable -> L311
            r10 = r3
        L1db:
            if (r9 == 0) goto L1ff
            int r11 = r9.f14369c     // Catch: java.lang.Throwable -> L311
            r11 = r11 & 8192(0x2000, float:1.148E-41)
            if (r11 == 0) goto L1fc
            int r10 = r10 + r0
            if (r10 != r0) goto L1ea
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L311
            r6 = r9
            goto L1fc
        L1ea:
            if (r8 != 0) goto L1f3
            B0.c r8 = new B0.c     // Catch: java.lang.Throwable -> L311
            O0.i$c[] r11 = new O0.i.c[r4]     // Catch: java.lang.Throwable -> L311
            r8.<init>(r3, r11)     // Catch: java.lang.Throwable -> L311
        L1f3:
            if (r6 == 0) goto L1f9
            r8.e(r6)     // Catch: java.lang.Throwable -> L311
            r6 = r5
        L1f9:
            r8.e(r9)     // Catch: java.lang.Throwable -> L311
        L1fc:
            O0.i$c r9 = r9.f14372f     // Catch: java.lang.Throwable -> L311
            goto L1db
        L1ff:
            if (r10 != r0) goto L202
            goto L1ba
        L202:
            O0.i$c r6 = p291o1.C5571k.b(r8)     // Catch: java.lang.Throwable -> L311
            goto L1ba
        L207:
            O0.i$c r12 = r12.f14371e     // Catch: java.lang.Throwable -> L311
            goto L1b0
        L20a:
            o1.E r1 = r1.H()     // Catch: java.lang.Throwable -> L311
            if (r1 == 0) goto L217
            o1.b0 r12 = r1.f66494i0     // Catch: java.lang.Throwable -> L311
            if (r12 == 0) goto L217
            o1.I0 r12 = r12.f66679e     // Catch: java.lang.Throwable -> L311
            goto L1a4
        L217:
            r12 = r5
            goto L1a4
        L219:
            if (r2 == 0) goto L23c
            int r12 = r2.size()     // Catch: java.lang.Throwable -> L311
            int r12 = r12 + (-1)
            if (r12 < 0) goto L23a
        L223:
            int r1 = r12 + (-1)
            java.lang.Object r12 = r2.get(r12)     // Catch: java.lang.Throwable -> L311
            g1.f r12 = (p133g1.f) r12     // Catch: java.lang.Throwable -> L311
            boolean r12 = r12.O0(r13)     // Catch: java.lang.Throwable -> L311
            if (r12 == 0) goto L235
            android.os.Trace.endSection()
            return r0
        L235:
            if (r1 >= 0) goto L238
            goto L23a
        L238:
            r12 = r1
            goto L223
        L23a:
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L311
        L23c:
            O0.i$c r12 = r7.f14367a     // Catch: java.lang.Throwable -> L311
            r1 = r5
        L23f:
            if (r12 == 0) goto L28d
            boolean r6 = r12 instanceof p133g1.f     // Catch: java.lang.Throwable -> L311
            if (r6 == 0) goto L251
            g1.f r12 = (p133g1.f) r12     // Catch: java.lang.Throwable -> L311
            boolean r12 = r12.O0(r13)     // Catch: java.lang.Throwable -> L311
            if (r12 == 0) goto L288
            android.os.Trace.endSection()
            return r0
        L251:
            int r6 = r12.f14369c     // Catch: java.lang.Throwable -> L311
            r6 = r6 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L288
            boolean r6 = r12 instanceof p291o1.AbstractC5575m     // Catch: java.lang.Throwable -> L311
            if (r6 == 0) goto L288
            r6 = r12
            o1.m r6 = (p291o1.AbstractC5575m) r6     // Catch: java.lang.Throwable -> L311
            O0.i$c r6 = r6.f66782M     // Catch: java.lang.Throwable -> L311
            r8 = r3
        L261:
            if (r6 == 0) goto L285
            int r9 = r6.f14369c     // Catch: java.lang.Throwable -> L311
            r9 = r9 & 8192(0x2000, float:1.148E-41)
            if (r9 == 0) goto L282
            int r8 = r8 + r0
            if (r8 != r0) goto L270
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L311
            r12 = r6
            goto L282
        L270:
            if (r1 != 0) goto L279
            B0.c r1 = new B0.c     // Catch: java.lang.Throwable -> L311
            O0.i$c[] r9 = new O0.i.c[r4]     // Catch: java.lang.Throwable -> L311
            r1.<init>(r3, r9)     // Catch: java.lang.Throwable -> L311
        L279:
            if (r12 == 0) goto L27f
            r1.e(r12)     // Catch: java.lang.Throwable -> L311
            r12 = r5
        L27f:
            r1.e(r6)     // Catch: java.lang.Throwable -> L311
        L282:
            O0.i$c r6 = r6.f14372f     // Catch: java.lang.Throwable -> L311
            goto L261
        L285:
            if (r8 != r0) goto L288
            goto L23f
        L288:
            O0.i$c r12 = p291o1.C5571k.b(r1)     // Catch: java.lang.Throwable -> L311
            goto L23f
        L28d:
            java.lang.Object r12 = r14.invoke()     // Catch: java.lang.Throwable -> L311
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L311
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L311
            if (r12 == 0) goto L29d
            android.os.Trace.endSection()
            return r0
        L29d:
            O0.i$c r12 = r7.f14367a     // Catch: java.lang.Throwable -> L311
            r14 = r5
        L2a0:
            if (r12 == 0) goto L2ee
            boolean r1 = r12 instanceof p133g1.f     // Catch: java.lang.Throwable -> L311
            if (r1 == 0) goto L2b2
            g1.f r12 = (p133g1.f) r12     // Catch: java.lang.Throwable -> L311
            boolean r12 = r12.g1(r13)     // Catch: java.lang.Throwable -> L311
            if (r12 == 0) goto L2e9
            android.os.Trace.endSection()
            return r0
        L2b2:
            int r1 = r12.f14369c     // Catch: java.lang.Throwable -> L311
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L2e9
            boolean r1 = r12 instanceof p291o1.AbstractC5575m     // Catch: java.lang.Throwable -> L311
            if (r1 == 0) goto L2e9
            r1 = r12
            o1.m r1 = (p291o1.AbstractC5575m) r1     // Catch: java.lang.Throwable -> L311
            O0.i$c r1 = r1.f66782M     // Catch: java.lang.Throwable -> L311
            r6 = r3
        L2c2:
            if (r1 == 0) goto L2e6
            int r7 = r1.f14369c     // Catch: java.lang.Throwable -> L311
            r7 = r7 & 8192(0x2000, float:1.148E-41)
            if (r7 == 0) goto L2e3
            int r6 = r6 + r0
            if (r6 != r0) goto L2d1
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L311
            r12 = r1
            goto L2e3
        L2d1:
            if (r14 != 0) goto L2da
            B0.c r14 = new B0.c     // Catch: java.lang.Throwable -> L311
            O0.i$c[] r7 = new O0.i.c[r4]     // Catch: java.lang.Throwable -> L311
            r14.<init>(r3, r7)     // Catch: java.lang.Throwable -> L311
        L2da:
            if (r12 == 0) goto L2e0
            r14.e(r12)     // Catch: java.lang.Throwable -> L311
            r12 = r5
        L2e0:
            r14.e(r1)     // Catch: java.lang.Throwable -> L311
        L2e3:
            O0.i$c r1 = r1.f14372f     // Catch: java.lang.Throwable -> L311
            goto L2c2
        L2e6:
            if (r6 != r0) goto L2e9
            goto L2a0
        L2e9:
            O0.i$c r12 = p291o1.C5571k.b(r14)     // Catch: java.lang.Throwable -> L311
            goto L2a0
        L2ee:
            if (r2 == 0) goto L30b
            int r12 = r2.size()     // Catch: java.lang.Throwable -> L311
            r14 = r3
        L2f5:
            if (r14 >= r12) goto L309
            java.lang.Object r1 = r2.get(r14)     // Catch: java.lang.Throwable -> L311
            g1.f r1 = (p133g1.f) r1     // Catch: java.lang.Throwable -> L311
            boolean r1 = r1.g1(r13)     // Catch: java.lang.Throwable -> L311
            if (r1 == 0) goto L307
            android.os.Trace.endSection()
            return r0
        L307:
            int r14 = r14 + r0
            goto L2f5
        L309:
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L311
        L30b:
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L311
        L30d:
            android.os.Trace.endSection()
            return r3
        L311:
            r12 = move-exception
            android.os.Trace.endSection()
            throw r12
    }

    @Override // T0.r
    public final boolean n() {
            r0 = this;
            androidx.compose.ui.platform.a r0 = r0.f20726a
            boolean r0 = r0.K()
            return r0
    }

    @Override // T0.r
    public final boolean o() {
            r11 = this;
            T0.J r11 = r11.f20728c
            boolean r0 = r11.f14366H
            r1 = 0
            if (r0 != 0) goto L9
            goto La4
        L9:
            O0.i$c r0 = r11.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L14
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            p234l1.a.b(r0)
        L14:
            B0.c r0 = new B0.c
            r2 = 16
            O0.i$c[] r3 = new O0.i.c[r2]
            r0.<init>(r1, r3)
            O0.i$c r11 = r11.f14367a
            O0.i$c r3 = r11.f14372f
            if (r3 != 0) goto L27
            p291o1.C5571k.a(r0, r11)
            goto L2a
        L27:
            r0.e(r3)
        L2a:
            int r11 = r0.f757c
            if (r11 == 0) goto La4
            int r11 = r11 + (-1)
            java.lang.Object r11 = r0.t(r11)
            O0.i$c r11 = (O0.i.c) r11
            int r3 = r11.f14370d
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto La0
            r3 = r11
        L3d:
            if (r3 == 0) goto La0
            boolean r4 = r3.f14366H
            if (r4 == 0) goto La0
            int r4 = r3.f14369c
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L9d
            r4 = 0
            r5 = r3
            r6 = r4
        L4c:
            if (r5 == 0) goto L9d
            boolean r7 = r5 instanceof T0.J
            r8 = 1
            if (r7 == 0) goto L62
            T0.J r5 = (T0.J) r5
            boolean r7 = r5.f14366H
            if (r7 == 0) goto L98
            T0.y r5 = r5.t2()
            boolean r5 = r5.f20746a
            if (r5 == 0) goto L98
            return r8
        L62:
            int r7 = r5.f14369c
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L98
            boolean r7 = r5 instanceof p291o1.AbstractC5575m
            if (r7 == 0) goto L98
            r7 = r5
            o1.m r7 = (p291o1.AbstractC5575m) r7
            O0.i$c r7 = r7.f66782M
            r9 = r1
        L72:
            if (r7 == 0) goto L95
            int r10 = r7.f14369c
            r10 = r10 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L92
            int r9 = r9 + 1
            if (r9 != r8) goto L80
            r5 = r7
            goto L92
        L80:
            if (r6 != 0) goto L89
            B0.c r6 = new B0.c
            O0.i$c[] r10 = new O0.i.c[r2]
            r6.<init>(r1, r10)
        L89:
            if (r5 == 0) goto L8f
            r6.e(r5)
            r5 = r4
        L8f:
            r6.e(r7)
        L92:
            O0.i$c r7 = r7.f14372f
            goto L72
        L95:
            if (r9 != r8) goto L98
            goto L4c
        L98:
            O0.i$c r5 = p291o1.C5571k.b(r6)
            goto L4c
        L9d:
            O0.i$c r3 = r3.f14372f
            goto L3d
        La0:
            p291o1.C5571k.a(r0, r11)
            goto L2a
        La4:
            return r1
    }

    @Override // T0.r
    public final boolean p(int r4) {
            r3 = this;
            r0 = 0
            boolean r1 = r3.r(r4, r0, r0)
            if (r1 != 0) goto L8
            return r0
        L8:
            T0.s$d r1 = new T0.s$d
            r1.<init>(r4)
            r2 = 0
            java.lang.Boolean r4 = r3.b(r4, r2, r1)
            if (r4 == 0) goto L18
            boolean r0 = r4.booleanValue()
        L18:
            if (r0 != 0) goto L1d
            r3.z()
        L1d:
            return r0
    }

    @Override // T0.r
    public final U0.d q() {
            r0 = this;
            T0.J r0 = r0.f20728c
            T0.J r0 = T0.L.a(r0)
            if (r0 == 0) goto Ld
            U0.d r0 = T0.L.b(r0)
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // T0.r
    public final boolean r(int r3, boolean r4, boolean r5) {
            r2 = this;
            r0 = 1
            if (r4 != 0) goto L28
            T0.J r1 = r2.f20728c
            T0.c r3 = T0.K.b(r1, r3)
            int[] r1 = T0.C2350s.a.f20734a
            int r3 = r3.ordinal()
            r3 = r1[r3]
            if (r3 == r0) goto L26
            r1 = 2
            if (r3 == r1) goto L26
            r1 = 3
            if (r3 == r1) goto L26
            r1 = 4
            if (r3 != r1) goto L20
            r2.y(r4)
            goto L2b
        L20:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L26:
            r0 = 0
            goto L2b
        L28:
            r2.y(r4)
        L2b:
            if (r0 == 0) goto L32
            if (r5 == 0) goto L32
            r2.z()
        L32:
            return r0
    }

    @Override // T0.r
    public final void s(T0.J r5) {
            r4 = this;
            T0.J r0 = r4.f20733h
            r4.f20733h = r5
            F.H<T0.n> r4 = r4.f20732g
            java.lang.Object[] r1 = r4.f3526a
            int r4 = r4.f3527b
            r2 = 0
        Lb:
            if (r2 >= r4) goto L17
            r3 = r1[r2]
            T0.n r3 = (T0.InterfaceC2346n) r3
            r3.a(r0, r5)
            int r2 = r2 + 1
            goto Lb
        L17:
            return
    }

    @Override // T0.r
    public final void t() {
            r2 = this;
            T0.J r0 = r2.f20728c
            r1 = 1
            T0.K.a(r0, r1)
            T0.J r0 = r2.f()
            if (r0 == 0) goto L1d
            T0.J r0 = r2.f()
            r1 = 0
            r2.s(r1)
            if (r0 == 0) goto L1d
            T0.H r2 = T0.H.Active
            T0.H r1 = T0.H.Inactive
            r0.s2(r2, r1)
        L1d:
            return
    }

    @Override // T0.r
    public final F.H<T0.InterfaceC2346n> u() {
            r0 = this;
            F.H<T0.n> r0 = r0.f20732g
            return r0
    }

    @Override // T0.r
    public final void v(T0.InterfaceC2342j r2) {
            r1 = this;
            T0.m r1 = r1.f20729d
            F.L<T0.j> r0 = r1.f20723d
            boolean r2 = r0.d(r2)
            if (r2 == 0) goto Ld
            r1.a()
        Ld:
            return
    }

    @Override // T0.r
    public final boolean w(p112f1.a r14) {
            r13 = this;
            T0.m r0 = r13.f20729d
            boolean r0 = r0.f20724e
            r1 = 0
            if (r0 == 0) goto Lf
            java.lang.String r13 = "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated."
            java.io.PrintStream r14 = java.lang.System.out
            r14.println(r13)
            return r1
        Lf:
            T0.J r13 = r13.f()
            r0 = 1
            r2 = 16
            java.lang.String r3 = "visitAncestors called on an unattached node"
            r4 = 2097152(0x200000, float:2.938736E-39)
            r5 = 0
            if (r13 == 0) goto L96
            O0.i$c r6 = r13.f14367a
            boolean r6 = r6.f14366H
            if (r6 != 0) goto L26
            p234l1.a.b(r3)
        L26:
            O0.i$c r6 = r13.f14367a
            o1.E r13 = p291o1.C5571k.g(r13)
        L2c:
            if (r13 == 0) goto L92
            o1.b0 r7 = r13.f66494i0
            O0.i$c r7 = r7.f66680f
            int r7 = r7.f14370d
            r7 = r7 & r4
            if (r7 == 0) goto L83
        L37:
            if (r6 == 0) goto L83
            int r7 = r6.f14369c
            r7 = r7 & r4
            if (r7 == 0) goto L80
            r8 = r5
            r7 = r6
        L40:
            if (r7 == 0) goto L80
            boolean r9 = r7 instanceof p112f1.d
            if (r9 == 0) goto L47
            goto L93
        L47:
            int r9 = r7.f14369c
            r9 = r9 & r4
            if (r9 == 0) goto L7b
            boolean r9 = r7 instanceof p291o1.AbstractC5575m
            if (r9 == 0) goto L7b
            r9 = r7
            o1.m r9 = (p291o1.AbstractC5575m) r9
            O0.i$c r9 = r9.f66782M
            r10 = r1
        L56:
            if (r9 == 0) goto L78
            int r11 = r9.f14369c
            r11 = r11 & r4
            if (r11 == 0) goto L75
            int r10 = r10 + 1
            if (r10 != r0) goto L63
            r7 = r9
            goto L75
        L63:
            if (r8 != 0) goto L6c
            B0.c r8 = new B0.c
            O0.i$c[] r11 = new O0.i.c[r2]
            r8.<init>(r1, r11)
        L6c:
            if (r7 == 0) goto L72
            r8.e(r7)
            r7 = r5
        L72:
            r8.e(r9)
        L75:
            O0.i$c r9 = r9.f14372f
            goto L56
        L78:
            if (r10 != r0) goto L7b
            goto L40
        L7b:
            O0.i$c r7 = p291o1.C5571k.b(r8)
            goto L40
        L80:
            O0.i$c r6 = r6.f14371e
            goto L37
        L83:
            o1.E r13 = r13.H()
            if (r13 == 0) goto L90
            o1.b0 r6 = r13.f66494i0
            if (r6 == 0) goto L90
            o1.I0 r6 = r6.f66679e
            goto L2c
        L90:
            r6 = r5
            goto L2c
        L92:
            r7 = r5
        L93:
            f1.d r7 = (p112f1.d) r7
            goto L97
        L96:
            r7 = r5
        L97:
            if (r7 == 0) goto L17d
            O0.i$c r13 = r7.g()
            boolean r13 = r13.f14366H
            if (r13 != 0) goto La4
            p234l1.a.b(r3)
        La4:
            O0.i$c r13 = r7.g()
            O0.i$c r13 = r13.f14371e
            o1.E r3 = p291o1.C5571k.g(r7)
            r6 = r5
        Laf:
            if (r3 == 0) goto L11f
            o1.b0 r8 = r3.f66494i0
            O0.i$c r8 = r8.f66680f
            int r8 = r8.f14370d
            r8 = r8 & r4
            if (r8 == 0) goto L110
        Lba:
            if (r13 == 0) goto L110
            int r8 = r13.f14369c
            r8 = r8 & r4
            if (r8 == 0) goto L10d
            r8 = r13
            r9 = r5
        Lc3:
            if (r8 == 0) goto L10d
            boolean r10 = r8 instanceof p112f1.d
            if (r10 == 0) goto Ld4
            if (r6 != 0) goto Ld0
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        Ld0:
            r6.add(r8)
            goto L108
        Ld4:
            int r10 = r8.f14369c
            r10 = r10 & r4
            if (r10 == 0) goto L108
            boolean r10 = r8 instanceof p291o1.AbstractC5575m
            if (r10 == 0) goto L108
            r10 = r8
            o1.m r10 = (p291o1.AbstractC5575m) r10
            O0.i$c r10 = r10.f66782M
            r11 = r1
        Le3:
            if (r10 == 0) goto L105
            int r12 = r10.f14369c
            r12 = r12 & r4
            if (r12 == 0) goto L102
            int r11 = r11 + 1
            if (r11 != r0) goto Lf0
            r8 = r10
            goto L102
        Lf0:
            if (r9 != 0) goto Lf9
            B0.c r9 = new B0.c
            O0.i$c[] r12 = new O0.i.c[r2]
            r9.<init>(r1, r12)
        Lf9:
            if (r8 == 0) goto Lff
            r9.e(r8)
            r8 = r5
        Lff:
            r9.e(r10)
        L102:
            O0.i$c r10 = r10.f14372f
            goto Le3
        L105:
            if (r11 != r0) goto L108
            goto Lc3
        L108:
            O0.i$c r8 = p291o1.C5571k.b(r9)
            goto Lc3
        L10d:
            O0.i$c r13 = r13.f14371e
            goto Lba
        L110:
            o1.E r3 = r3.H()
            if (r3 == 0) goto L11d
            o1.b0 r13 = r3.f66494i0
            if (r13 == 0) goto L11d
            o1.I0 r13 = r13.f66679e
            goto Laf
        L11d:
            r13 = r5
            goto Laf
        L11f:
            if (r6 == 0) goto L13b
            int r13 = r6.size()
            int r13 = r13 + (-1)
            if (r13 < 0) goto L13b
        L129:
            int r2 = r13 + (-1)
            java.lang.Object r13 = r6.get(r13)
            f1.d r13 = (p112f1.d) r13
            i1.p r3 = p173i1.EnumC5059p.Initial
            r13.V0(r14, r3)
            if (r2 >= 0) goto L139
            goto L13b
        L139:
            r13 = r2
            goto L129
        L13b:
            i1.p r13 = p173i1.EnumC5059p.Initial
            r7.V0(r14, r13)
            i1.p r13 = p173i1.EnumC5059p.Main
            r7.V0(r14, r13)
            if (r6 == 0) goto L15c
            int r13 = r6.size()
            r2 = r1
        L14c:
            if (r2 >= r13) goto L15c
            java.lang.Object r3 = r6.get(r2)
            f1.d r3 = (p112f1.d) r3
            i1.p r4 = p173i1.EnumC5059p.Main
            r3.V0(r14, r4)
            int r2 = r2 + 1
            goto L14c
        L15c:
            if (r6 == 0) goto L178
            int r13 = r6.size()
            int r13 = r13 + (-1)
            if (r13 < 0) goto L178
        L166:
            int r2 = r13 + (-1)
            java.lang.Object r13 = r6.get(r13)
            f1.d r13 = (p112f1.d) r13
            i1.p r3 = p173i1.EnumC5059p.Final
            r13.V0(r14, r3)
            if (r2 >= 0) goto L176
            goto L178
        L176:
            r13 = r2
            goto L166
        L178:
            i1.p r13 = p173i1.EnumC5059p.Final
            r7.V0(r14, r13)
        L17d:
            java.util.ArrayList r13 = r14.f57472a
            int r14 = r13.size()
            r2 = r1
        L184:
            if (r2 >= r14) goto L194
            java.lang.Object r3 = r13.get(r2)
            f1.c r3 = (p112f1.c) r3
            boolean r3 = r3.f57484i
            if (r3 == 0) goto L191
            return r0
        L191:
            int r2 = r2 + 1
            goto L184
        L194:
            return r1
    }

    @Override // T0.InterfaceC2347o
    public final void x(boolean r3) {
            r2 = this;
            r0 = 1
            r1 = 8
            r2.r(r1, r3, r0)
            return
    }

    public final boolean y(boolean r9) {
            r8 = this;
            T0.J r9 = r8.f()
            r0 = 1
            if (r9 != 0) goto L9
            goto La3
        L9:
            T0.J r9 = r8.f()
            r1 = 0
            r8.s(r1)
            if (r9 == 0) goto La3
            T0.H r8 = T0.H.Active
            T0.H r2 = T0.H.Inactive
            r9.s2(r8, r2)
            O0.i$c r8 = r9.f14367a
            boolean r8 = r8.f14366H
            if (r8 != 0) goto L25
            java.lang.String r8 = "visitAncestors called on an unattached node"
            p234l1.a.b(r8)
        L25:
            O0.i$c r8 = r9.f14367a
            O0.i$c r8 = r8.f14371e
            o1.E r9 = p291o1.C5571k.g(r9)
        L2d:
            if (r9 == 0) goto La3
            o1.b0 r2 = r9.f66494i0
            O0.i$c r2 = r2.f66680f
            int r2 = r2.f14370d
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L94
        L39:
            if (r8 == 0) goto L94
            int r2 = r8.f14369c
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L91
            r2 = r8
            r3 = r1
        L43:
            if (r2 == 0) goto L91
            boolean r4 = r2 instanceof T0.J
            if (r4 == 0) goto L53
            T0.J r2 = (T0.J) r2
            T0.H r4 = T0.H.ActiveParent
            T0.H r5 = T0.H.Inactive
            r2.s2(r4, r5)
            goto L8c
        L53:
            int r4 = r2.f14369c
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L8c
            boolean r4 = r2 instanceof p291o1.AbstractC5575m
            if (r4 == 0) goto L8c
            r4 = r2
            o1.m r4 = (p291o1.AbstractC5575m) r4
            O0.i$c r4 = r4.f66782M
            r5 = 0
            r6 = r5
        L64:
            if (r4 == 0) goto L89
            int r7 = r4.f14369c
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L86
            int r6 = r6 + 1
            if (r6 != r0) goto L72
            r2 = r4
            goto L86
        L72:
            if (r3 != 0) goto L7d
            B0.c r3 = new B0.c
            r7 = 16
            O0.i$c[] r7 = new O0.i.c[r7]
            r3.<init>(r5, r7)
        L7d:
            if (r2 == 0) goto L83
            r3.e(r2)
            r2 = r1
        L83:
            r3.e(r4)
        L86:
            O0.i$c r4 = r4.f14372f
            goto L64
        L89:
            if (r6 != r0) goto L8c
            goto L43
        L8c:
            O0.i$c r2 = p291o1.C5571k.b(r3)
            goto L43
        L91:
            O0.i$c r8 = r8.f14371e
            goto L39
        L94:
            o1.E r9 = r9.H()
            if (r9 == 0) goto La1
            o1.b0 r8 = r9.f66494i0
            if (r8 == 0) goto La1
            o1.I0 r8 = r8.f66679e
            goto L2d
        La1:
            r8 = r1
            goto L2d
        La3:
            return r0
    }

    public final void z() {
            r1 = this;
            androidx.compose.ui.platform.a r1 = r1.f20726a
            boolean r0 = r1.isFocused()
            if (r0 != 0) goto L22
            boolean r0 = r1.hasFocus()
            if (r0 == 0) goto Lf
            goto L22
        Lf:
            boolean r0 = r1.hasFocus()
            if (r0 == 0) goto L21
            android.view.View r0 = r1.findFocus()
            if (r0 == 0) goto L1e
            r0.clearFocus()
        L1e:
            r1.clearFocus()
        L21:
            return
        L22:
            r1.clearFocus()
            return
    }
}
