package p052c6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements p052c6.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final jk.C5165d f36578f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final jk.C5165d f36579g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f36580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.k f36581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f36582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f36583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36584e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c6.h.a<android.net.Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p020ai.t f36585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p020ai.t f36586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f36587c;

        public a(p020ai.t r1, p020ai.t r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f36585a = r1
                r0.f36586b = r2
                r0.f36587c = r3
                return
        }

        @Override // c6.h.a
        public final p052c6.h a(java.lang.Object r7, p178i6.k r8) {
                r6 = this;
                android.net.Uri r7 = (android.net.Uri) r7
                java.lang.String r0 = r7.getScheme()
                java.lang.String r1 = "http"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L1d
                java.lang.String r0 = r7.getScheme()
                java.lang.String r1 = "https"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L1b
                goto L1d
            L1b:
                r6 = 0
                return r6
            L1d:
                c6.j r0 = new c6.j
                java.lang.String r1 = r7.toString()
                ai.t r3 = r6.f36585a
                ai.t r4 = r6.f36586b
                boolean r5 = r6.f36587c
                r2 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "coil.fetch.HttpUriFetcher", f = "HttpUriFetcher.kt", l = {77, 106}, m = "fetch")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p052c6.j f36588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a6.a.b f36589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Object f36590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f36591d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p052c6.j f36592e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36593f;

        public b(p052c6.j r1, p150gi.c r2) {
                r0 = this;
                r0.f36592e = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f36591d = r2
                int r2 = r1.f36593f
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f36593f = r2
                c6.j r2 = r1.f36592e
                java.lang.Object r1 = r2.a(r1)
                return r1
        }
    }

    static {
            jk.d$a r0 = new jk.d$a
            r0.<init>()
            r1 = 1
            r0.f61373a = r1
            r0.f61374b = r1
            jk.d r0 = r0.a()
            p052c6.j.f36578f = r0
            jk.d$a r0 = new jk.d$a
            r0.<init>()
            r0.f61373a = r1
            r0.f61376d = r1
            jk.d r0 = r0.a()
            p052c6.j.f36579g = r0
            return
    }

    public j(java.lang.String r1, p178i6.k r2, p020ai.t r3, p020ai.t r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f36580a = r1
            r0.f36581b = r2
            r0.f36582c = r3
            r0.f36583d = r4
            r0.f36584e = r5
            return
    }

    public static java.lang.String d(java.lang.String r3, jk.w r4) {
            r0 = 0
            if (r4 == 0) goto L6
            java.lang.String r4 = r4.f61472a
            goto L7
        L6:
            r4 = r0
        L7:
            if (r4 == 0) goto L12
            r1 = 0
            java.lang.String r2 = "text/plain"
            boolean r1 = Gj.w.E(r4, r2, r1)
            if (r1 == 0) goto L1d
        L12:
            android.webkit.MimeTypeMap r1 = android.webkit.MimeTypeMap.getSingleton()
            java.lang.String r3 = p276n6.g.b(r1, r3)
            if (r3 == 0) goto L1d
            return r3
        L1d:
            if (r4 == 0) goto L26
            r3 = 59
            java.lang.String r3 = Gj.A.h0(r4, r3)
            return r3
        L26:
            return r0
    }

    @Override // p052c6.h
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super p052c6.g> r14) {
            r13 = this;
            boolean r0 = r14 instanceof c6.j.b
            if (r0 == 0) goto L13
            r0 = r14
            c6.j$b r0 = (c6.j.b) r0
            int r1 = r0.f36593f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36593f = r1
            goto L1a
        L13:
            c6.j$b r0 = new c6.j$b
            gi.c r14 = (p150gi.c) r14
            r0.<init>(r13, r14)
        L1a:
            java.lang.Object r14 = r0.f36591d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f36593f
            java.lang.String r3 = "response body == null"
            r4 = 0
            r5 = 0
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L59
            if (r2 == r8) goto L45
            if (r2 != r7) goto L3d
            java.lang.Object r13 = r0.f36590c
            jk.D r13 = (jk.D) r13
            a6.a$b r1 = r0.f36589b
            c6.j r0 = r0.f36588a
            p020ai.r.b(r14)     // Catch: java.lang.Exception -> L3a
            goto L1a5
        L3a:
            r14 = move-exception
            goto L1ea
        L3d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L45:
            java.lang.Object r13 = r0.f36590c
            h6.d r13 = (p158h6.d) r13
            a6.a$b r2 = r0.f36589b
            c6.j r8 = r0.f36588a
            p020ai.r.b(r14)     // Catch: java.lang.Exception -> L56
            r12 = r14
            r14 = r13
            r13 = r8
            r8 = r12
            goto L11f
        L56:
            r13 = move-exception
            goto L1f7
        L59:
            p020ai.r.b(r14)
            i6.k r14 = r13.f36581b
            i6.b r2 = r14.f59648n
            boolean r2 = r2.a()
            java.lang.String r9 = r13.f36580a
            if (r2 == 0) goto L7d
            ai.t r2 = r13.f36583d
            java.lang.Object r2 = r2.getValue()
            a6.a r2 = (p008a6.a) r2
            if (r2 == 0) goto L7d
            java.lang.String r14 = r14.f59644i
            if (r14 != 0) goto L77
            r14 = r9
        L77:
            a6.f$b r14 = r2.b(r14)
            r2 = r14
            goto L7e
        L7d:
            r2 = r4
        L7e:
            if (r2 == 0) goto Lfd
            wk.l r14 = r13.c()     // Catch: java.lang.Exception -> L56
            wk.z r10 = r2.getMetadata()     // Catch: java.lang.Exception -> L56
            wk.k r14 = r14.e(r10)     // Catch: java.lang.Exception -> L56
            java.lang.Long r14 = r14.f82429d     // Catch: java.lang.Exception -> L56
            if (r14 != 0) goto L91
            goto La9
        L91:
            long r10 = r14.longValue()     // Catch: java.lang.Exception -> L56
            int r14 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r14 != 0) goto La9
            c6.m r14 = new c6.m     // Catch: java.lang.Exception -> L56
            Z5.o r13 = r13.g(r2)     // Catch: java.lang.Exception -> L56
            java.lang.String r0 = d(r9, r4)     // Catch: java.lang.Exception -> L56
            Z5.f r1 = Z5.f.DISK     // Catch: java.lang.Exception -> L56
            r14.<init>(r13, r0, r1)     // Catch: java.lang.Exception -> L56
            return r14
        La9:
            boolean r14 = r13.f36584e     // Catch: java.lang.Exception -> L56
            if (r14 == 0) goto Lde
            h6.d$b r14 = new h6.d$b     // Catch: java.lang.Exception -> L56
            jk.A r10 = r13.e()     // Catch: java.lang.Exception -> L56
            h6.c r11 = r13.f(r2)     // Catch: java.lang.Exception -> L56
            r14.<init>(r10, r11)     // Catch: java.lang.Exception -> L56
            h6.d r14 = r14.a()     // Catch: java.lang.Exception -> L56
            jk.A r10 = r14.f59065a     // Catch: java.lang.Exception -> L56
            if (r10 != 0) goto L10a
            h6.c r10 = r14.f59066b
            if (r10 == 0) goto L10a
            c6.m r14 = new c6.m     // Catch: java.lang.Exception -> L56
            Z5.o r13 = r13.g(r2)     // Catch: java.lang.Exception -> L56
            java.lang.Object r0 = r10.f59060b     // Catch: java.lang.Exception -> L56
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L56
            jk.w r0 = (jk.w) r0     // Catch: java.lang.Exception -> L56
            java.lang.String r0 = d(r9, r0)     // Catch: java.lang.Exception -> L56
            Z5.f r1 = Z5.f.DISK     // Catch: java.lang.Exception -> L56
            r14.<init>(r13, r0, r1)     // Catch: java.lang.Exception -> L56
            return r14
        Lde:
            c6.m r14 = new c6.m     // Catch: java.lang.Exception -> L56
            Z5.o r0 = r13.g(r2)     // Catch: java.lang.Exception -> L56
            h6.c r13 = r13.f(r2)     // Catch: java.lang.Exception -> L56
            if (r13 == 0) goto Lf3
            java.lang.Object r13 = r13.f59060b     // Catch: java.lang.Exception -> L56
            java.lang.Object r13 = r13.getValue()     // Catch: java.lang.Exception -> L56
            r4 = r13
            jk.w r4 = (jk.w) r4     // Catch: java.lang.Exception -> L56
        Lf3:
            java.lang.String r13 = d(r9, r4)     // Catch: java.lang.Exception -> L56
            Z5.f r1 = Z5.f.DISK     // Catch: java.lang.Exception -> L56
            r14.<init>(r0, r13, r1)     // Catch: java.lang.Exception -> L56
            return r14
        Lfd:
            h6.d$b r14 = new h6.d$b     // Catch: java.lang.Exception -> L56
            jk.A r9 = r13.e()     // Catch: java.lang.Exception -> L56
            r14.<init>(r9, r4)     // Catch: java.lang.Exception -> L56
            h6.d r14 = r14.a()     // Catch: java.lang.Exception -> L56
        L10a:
            jk.A r9 = r14.f59065a     // Catch: java.lang.Exception -> L56
            kotlin.jvm.internal.l.d(r9)     // Catch: java.lang.Exception -> L56
            r0.f36588a = r13     // Catch: java.lang.Exception -> L56
            r0.f36589b = r2     // Catch: java.lang.Exception -> L56
            r0.f36590c = r14     // Catch: java.lang.Exception -> L56
            r0.f36593f = r8     // Catch: java.lang.Exception -> L56
            java.lang.Object r8 = r13.b(r9, r0)     // Catch: java.lang.Exception -> L56
            if (r8 != r1) goto L11f
            goto L1a0
        L11f:
            jk.D r8 = (jk.D) r8     // Catch: java.lang.Exception -> L56
            android.graphics.Bitmap$Config[] r9 = p276n6.g.f65741a     // Catch: java.lang.Exception -> L56
            jk.F r9 = r8.f61299g     // Catch: java.lang.Exception -> L56
            if (r9 == 0) goto L1f1
            jk.A r10 = r14.f59065a     // Catch: java.lang.Exception -> L1e6
            h6.c r14 = r14.f59066b     // Catch: java.lang.Exception -> L1e6
            a6.a$b r14 = r13.h(r2, r10, r8, r14)     // Catch: java.lang.Exception -> L1e6
            java.lang.String r2 = r13.f36580a
            if (r14 == 0) goto L15a
            c6.m r0 = new c6.m     // Catch: java.lang.Exception -> L158
            Z5.o r1 = r13.g(r14)     // Catch: java.lang.Exception -> L158
            h6.c r13 = r13.f(r14)     // Catch: java.lang.Exception -> L158
            if (r13 == 0) goto L14e
            java.lang.Object r13 = r13.f59060b     // Catch: java.lang.Exception -> L158
            java.lang.Object r13 = r13.getValue()     // Catch: java.lang.Exception -> L158
            r4 = r13
            jk.w r4 = (jk.w) r4     // Catch: java.lang.Exception -> L158
            goto L14e
        L149:
            r1 = r14
            r14 = r13
        L14b:
            r13 = r8
            goto L1ea
        L14e:
            java.lang.String r13 = d(r2, r4)     // Catch: java.lang.Exception -> L158
            Z5.f r2 = Z5.f.NETWORK     // Catch: java.lang.Exception -> L158
            r0.<init>(r1, r13, r2)     // Catch: java.lang.Exception -> L158
            return r0
        L158:
            r13 = move-exception
            goto L149
        L15a:
            long r10 = r9.b()     // Catch: java.lang.Exception -> L158
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 <= 0) goto L18b
            c6.m r0 = new c6.m     // Catch: java.lang.Exception -> L158
            wk.h r1 = r9.h()     // Catch: java.lang.Exception -> L158
            i6.k r13 = r13.f36581b     // Catch: java.lang.Exception -> L158
            android.content.Context r13 = r13.f59636a     // Catch: java.lang.Exception -> L158
            Z5.t r3 = new Z5.t     // Catch: java.lang.Exception -> L158
            Z5.q r5 = new Z5.q     // Catch: java.lang.Exception -> L158
            r5.<init>(r13)     // Catch: java.lang.Exception -> L158
            r3.<init>(r1, r5, r4)     // Catch: java.lang.Exception -> L158
            jk.w r13 = r9.c()     // Catch: java.lang.Exception -> L158
            java.lang.String r13 = d(r2, r13)     // Catch: java.lang.Exception -> L158
            jk.D r1 = r8.f61300h     // Catch: java.lang.Exception -> L158
            if (r1 == 0) goto L185
            Z5.f r1 = Z5.f.NETWORK     // Catch: java.lang.Exception -> L158
            goto L187
        L185:
            Z5.f r1 = Z5.f.DISK     // Catch: java.lang.Exception -> L158
        L187:
            r0.<init>(r3, r13, r1)     // Catch: java.lang.Exception -> L158
            return r0
        L18b:
            p276n6.g.a(r8)     // Catch: java.lang.Exception -> L158
            jk.A r2 = r13.e()     // Catch: java.lang.Exception -> L158
            r0.f36588a = r13     // Catch: java.lang.Exception -> L158
            r0.f36589b = r14     // Catch: java.lang.Exception -> L158
            r0.f36590c = r8     // Catch: java.lang.Exception -> L158
            r0.f36593f = r7     // Catch: java.lang.Exception -> L158
            java.lang.Object r0 = r13.b(r2, r0)     // Catch: java.lang.Exception -> L158
            if (r0 != r1) goto L1a1
        L1a0:
            return r1
        L1a1:
            r1 = r14
            r14 = r0
            r0 = r13
            r13 = r8
        L1a5:
            jk.D r14 = (jk.D) r14     // Catch: java.lang.Exception -> L3a
            android.graphics.Bitmap$Config[] r13 = p276n6.g.f65741a     // Catch: java.lang.Exception -> L1db
            jk.F r13 = r14.f61299g     // Catch: java.lang.Exception -> L1db
            if (r13 == 0) goto L1e0
            c6.m r2 = new c6.m     // Catch: java.lang.Exception -> L1db
            r0.getClass()     // Catch: java.lang.Exception -> L1db
            wk.h r3 = r13.h()     // Catch: java.lang.Exception -> L1db
            i6.k r5 = r0.f36581b     // Catch: java.lang.Exception -> L1db
            android.content.Context r5 = r5.f59636a     // Catch: java.lang.Exception -> L1db
            Z5.t r6 = new Z5.t     // Catch: java.lang.Exception -> L1db
            Z5.q r7 = new Z5.q     // Catch: java.lang.Exception -> L1db
            r7.<init>(r5)     // Catch: java.lang.Exception -> L1db
            r6.<init>(r3, r7, r4)     // Catch: java.lang.Exception -> L1db
            java.lang.String r0 = r0.f36580a     // Catch: java.lang.Exception -> L1db
            jk.w r13 = r13.c()     // Catch: java.lang.Exception -> L1db
            java.lang.String r13 = d(r0, r13)     // Catch: java.lang.Exception -> L1db
            jk.D r0 = r14.f61300h     // Catch: java.lang.Exception -> L1db
            if (r0 == 0) goto L1d5
            Z5.f r0 = Z5.f.NETWORK     // Catch: java.lang.Exception -> L1db
            goto L1d7
        L1d5:
            Z5.f r0 = Z5.f.DISK     // Catch: java.lang.Exception -> L1db
        L1d7:
            r2.<init>(r6, r13, r0)     // Catch: java.lang.Exception -> L1db
            return r2
        L1db:
            r13 = move-exception
            r12 = r14
            r14 = r13
            r13 = r12
            goto L1ea
        L1e0:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L1db
            r13.<init>(r3)     // Catch: java.lang.Exception -> L1db
            throw r13     // Catch: java.lang.Exception -> L1db
        L1e6:
            r14 = move-exception
            r1 = r2
            goto L14b
        L1ea:
            p276n6.g.a(r13)     // Catch: java.lang.Exception -> L1ee
            throw r14     // Catch: java.lang.Exception -> L1ee
        L1ee:
            r13 = move-exception
            r2 = r1
            goto L1f7
        L1f1:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L56
            r13.<init>(r3)     // Catch: java.lang.Exception -> L56
            throw r13     // Catch: java.lang.Exception -> L56
        L1f7:
            if (r2 == 0) goto L1fc
            p276n6.g.a(r2)
        L1fc:
            throw r13
    }

    public final java.lang.Object b(jk.A r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p052c6.k
            if (r0 == 0) goto L13
            r0 = r6
            c6.k r0 = (p052c6.k) r0
            int r1 = r0.f36596c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36596c = r1
            goto L18
        L13:
            c6.k r0 = new c6.k
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f36594a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f36596c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L8d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            android.graphics.Bitmap$Config[] r6 = p276n6.g.f65741a
            android.os.Looper r6 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r2)
            ai.t r2 = r4.f36582c
            if (r6 == 0) goto L63
            i6.k r4 = r4.f36581b
            i6.b r4 = r4.f59649o
            boolean r4 = r4.a()
            if (r4 != 0) goto L5d
            java.lang.Object r4 = r2.getValue()
            jk.e$a r4 = (jk.InterfaceC5166e.a) r4
            nk.e r4 = r4.a(r5)
            jk.D r4 = r4.d()
            goto L90
        L5d:
            android.os.NetworkOnMainThreadException r4 = new android.os.NetworkOnMainThreadException
            r4.<init>()
            throw r4
        L63:
            java.lang.Object r4 = r2.getValue()
            jk.e$a r4 = (jk.InterfaceC5166e.a) r4
            nk.e r4 = r4.a(r5)
            r0.f36596c = r3
            Nj.l r5 = new Nj.l
            kotlin.coroutines.Continuation r6 = com.apple.android.music.library3.W.c(r0)
            r5.<init>(r3, r6)
            r5.s()
            n6.h r6 = new n6.h
            r6.<init>(r4, r5)
            r4.z0(r6)
            r5.u(r6)
            java.lang.Object r6 = r5.r()
            if (r6 != r1) goto L8d
            return r1
        L8d:
            r4 = r6
            jk.D r4 = (jk.D) r4
        L90:
            boolean r5 = r4.c()
            if (r5 != 0) goto Lba
            r5 = 304(0x130, float:4.26E-43)
            int r6 = r4.f61296d
            if (r6 == r5) goto Lba
            jk.F r5 = r4.f61299g
            if (r5 == 0) goto La3
            p276n6.g.a(r5)
        La3:
            h6.e r5 = new h6.e
            java.lang.String r0 = "HTTP "
            java.lang.String r1 = ": "
            java.lang.StringBuilder r6 = J3.C1334e.c(r6, r0, r1)
            java.lang.String r4 = r4.f61295c
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            throw r5
        Lba:
            return r4
    }

    public final wk.l c() {
            r0 = this;
            ai.t r0 = r0.f36583d
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.l.d(r0)
            a6.a r0 = (p008a6.a) r0
            wk.l r0 = r0.c()
            return r0
    }

    public final jk.A e() {
            r5 = this;
            jk.A$a r0 = new jk.A$a
            r0.<init>()
            java.lang.String r1 = r5.f36580a
            r0.h(r1)
            i6.k r5 = r5.f36581b
            jk.t r1 = r5.f59645j
            r0.e(r1)
            i6.p r1 = r5.f59646k
            java.util.Map<java.lang.Class<?>, java.lang.Object> r1 = r1.f59665a
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L1d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r4 = "null cannot be cast to non-null type java.lang.Class<kotlin.Any>"
            kotlin.jvm.internal.l.e(r3, r4)
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.Object r2 = r2.getValue()
            r0.g(r3, r2)
            goto L1d
        L3c:
            i6.b r1 = r5.f59648n
            boolean r2 = r1.a()
            i6.b r5 = r5.f59649o
            boolean r5 = r5.a()
            if (r5 != 0) goto L52
            if (r2 == 0) goto L52
            jk.d r5 = jk.C5165d.f61360o
            r0.c(r5)
            goto L71
        L52:
            if (r5 == 0) goto L68
            if (r2 != 0) goto L68
            boolean r5 = r1.e()
            if (r5 == 0) goto L62
            jk.d r5 = jk.C5165d.f61359n
            r0.c(r5)
            goto L71
        L62:
            jk.d r5 = p052c6.j.f36578f
            r0.c(r5)
            goto L71
        L68:
            if (r5 != 0) goto L71
            if (r2 != 0) goto L71
            jk.d r5 = p052c6.j.f36579g
            r0.c(r5)
        L71:
            jk.A r5 = r0.b()
            return r5
    }

    public final p158h6.c f(a6.a.b r2) {
            r1 = this;
            r0 = 0
            wk.l r1 = r1.c()     // Catch: java.io.IOException -> L2f
            wk.z r2 = r2.getMetadata()     // Catch: java.io.IOException -> L2f
            wk.I r1 = r1.i(r2)     // Catch: java.io.IOException -> L2f
            wk.C r1 = wk.v.b(r1)     // Catch: java.io.IOException -> L2f
            h6.c r2 = new h6.c     // Catch: java.lang.Throwable -> L1d
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L1d
            r1.close()     // Catch: java.lang.Throwable -> L1b
            r1 = r0
            goto L28
        L1b:
            r1 = move-exception
            goto L28
        L1d:
            r2 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L22
            goto L26
        L22:
            r1 = move-exception
            L0.a.g(r2, r1)     // Catch: java.io.IOException -> L2f
        L26:
            r1 = r2
            r2 = r0
        L28:
            if (r1 != 0) goto L2e
            kotlin.jvm.internal.l.d(r2)     // Catch: java.io.IOException -> L2f
            return r2
        L2e:
            throw r1     // Catch: java.io.IOException -> L2f
        L2f:
            return r0
    }

    public final Z5.o g(a6.a.b r4) {
            r3 = this;
            wk.z r0 = r4.getData()
            wk.l r1 = r3.c()
            i6.k r2 = r3.f36581b
            java.lang.String r2 = r2.f59644i
            if (r2 != 0) goto L10
            java.lang.String r2 = r3.f36580a
        L10:
            Z5.o r3 = new Z5.o
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    public final a6.a.b h(a6.a.b r6, jk.A r7, jk.D r8, p158h6.c r9) {
            r5 = this;
            i6.k r0 = r5.f36581b
            i6.b r1 = r0.f59648n
            boolean r1 = r1.e()
            r2 = 0
            if (r1 == 0) goto L126
            boolean r1 = r5.f36584e
            jk.t r3 = r8.f61298f
            if (r1 == 0) goto L2f
            jk.d r7 = r7.a()
            boolean r7 = r7.f61362b
            if (r7 != 0) goto L126
            jk.d r7 = r8.a()
            boolean r7 = r7.f61362b
            if (r7 != 0) goto L126
            java.lang.String r7 = "Vary"
            java.lang.String r7 = r3.d(r7)
            java.lang.String r1 = "*"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r1)
            if (r7 != 0) goto L126
        L2f:
            if (r6 == 0) goto L36
            a6.f$a r6 = r6.r0()
            goto L4c
        L36:
            ai.t r6 = r5.f36583d
            java.lang.Object r6 = r6.getValue()
            a6.a r6 = (p008a6.a) r6
            if (r6 == 0) goto L4b
            java.lang.String r7 = r0.f59644i
            if (r7 != 0) goto L46
            java.lang.String r7 = r5.f36580a
        L46:
            a6.f$a r6 = r6.a(r7)
            goto L4c
        L4b:
            r6 = r2
        L4c:
            if (r6 != 0) goto L50
            goto L12b
        L50:
            int r7 = r8.f61296d     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            r0 = 304(0x130, float:4.26E-43)
            if (r7 != r0) goto La3
            if (r9 == 0) goto La3
            jk.D$a r7 = r8.h()     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            jk.t r9 = r9.f59064f     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            jk.t r9 = h6.d.a.a(r9, r3)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            r7.c(r9)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            jk.D r7 = r7.a()     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            wk.l r5 = r5.c()     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            wk.z r9 = r6.b()     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            wk.G r5 = r5.h(r9)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            wk.B r5 = wk.v.a(r5)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            h6.c r9 = new h6.c     // Catch: java.lang.Throwable -> L89
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L89
            r9.a(r5)     // Catch: java.lang.Throwable -> L89
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L89
            r5.close()     // Catch: java.lang.Throwable -> L87
            goto L95
        L87:
            r2 = move-exception
            goto L95
        L89:
            r7 = move-exception
            r5.close()     // Catch: java.lang.Throwable -> L8e
            goto L92
        L8e:
            r5 = move-exception
            L0.a.g(r7, r5)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
        L92:
            r4 = r2
            r2 = r7
            r7 = r4
        L95:
            if (r2 != 0) goto La2
            kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            goto L10f
        L9c:
            r5 = move-exception
            goto L122
        L9f:
            r5 = move-exception
            goto L119
        La2:
            throw r2     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
        La3:
            wk.l r7 = r5.c()     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            wk.z r9 = r6.b()     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            wk.G r7 = r7.h(r9)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            wk.B r7 = wk.v.a(r7)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            h6.c r9 = new h6.c     // Catch: java.lang.Throwable -> Lc4
            r9.<init>(r8)     // Catch: java.lang.Throwable -> Lc4
            r9.a(r7)     // Catch: java.lang.Throwable -> Lc4
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc4
            r7.close()     // Catch: java.lang.Throwable -> Lc2
            r7 = r2
            goto Lcf
        Lc2:
            r7 = move-exception
            goto Lcf
        Lc4:
            r9 = move-exception
            r7.close()     // Catch: java.lang.Throwable -> Lc9
            goto Lcd
        Lc9:
            r7 = move-exception
            L0.a.g(r9, r7)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
        Lcd:
            r7 = r9
            r9 = r2
        Lcf:
            if (r7 != 0) goto L118
            kotlin.jvm.internal.l.d(r9)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            wk.l r5 = r5.c()     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            a6.b$a r7 = r6.f28820a     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            r9 = 1
            wk.z r7 = r7.b(r9)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            wk.G r5 = r5.h(r7)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            wk.B r5 = wk.v.a(r5)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            jk.F r7 = r8.f61299g     // Catch: java.lang.Throwable -> Lfe
            kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Throwable -> Lfe
            wk.h r7 = r7.h()     // Catch: java.lang.Throwable -> Lfe
            long r0 = r7.T(r5)     // Catch: java.lang.Throwable -> Lfe
            java.lang.Long r7 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Lfe
            r5.close()     // Catch: java.lang.Throwable -> Lfc
            goto L10a
        Lfc:
            r2 = move-exception
            goto L10a
        Lfe:
            r7 = move-exception
            r5.close()     // Catch: java.lang.Throwable -> L103
            goto L107
        L103:
            r5 = move-exception
            L0.a.g(r7, r5)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
        L107:
            r4 = r2
            r2 = r7
            r7 = r4
        L10a:
            if (r2 != 0) goto L117
            kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
        L10f:
            a6.f$b r5 = r6.a()     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
            p276n6.g.a(r8)
            return r5
        L117:
            throw r2     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
        L118:
            throw r7     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9f
        L119:
            android.graphics.Bitmap$Config[] r7 = p276n6.g.f65741a     // Catch: java.lang.Throwable -> L9c
            a6.b$a r6 = r6.f28820a     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L121
            r7 = 0
            r6.a(r7)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L121
        L121:
            throw r5     // Catch: java.lang.Throwable -> L9c
        L122:
            p276n6.g.a(r8)
            throw r5
        L126:
            if (r6 == 0) goto L12b
            p276n6.g.a(r6)
        L12b:
            return r2
    }
}
