package p455w9;

/* JADX INFO: renamed from: w9.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6592b implements jk.m {

    /* JADX INFO: renamed from: w9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiCookieJar$loadForRequest$1", f = "MediaApiCookieJar.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ jk.u f81252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p455w9.C6592b f81253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.util.List<jk.l>> f81254c;

        public a(jk.u r1, p455w9.C6592b r2, kotlin.jvm.internal.F<java.util.List<jk.l>> r3, kotlin.coroutines.Continuation<? super p455w9.C6592b.a> r4) {
                r0 = this;
                r0.f81252a = r1
                r0.f81253b = r2
                r0.f81254c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                w9.b$a r3 = new w9.b$a
                w9.b r0 = r2.f81253b
                kotlin.jvm.internal.F<java.util.List<jk.l>> r1 = r2.f81254c
                jk.u r2 = r2.f81252a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w9.b$a r0 = (p455w9.C6592b.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r10)
                lb.b r10 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r10 = r10.a()
                long r2 = r10.dsid()
                lb.b r10 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r10.e()
                jk.u r10 = r9.f81252a
                r10.getClass()
                java.net.URL r1 = new java.net.URL     // Catch: java.net.MalformedURLException -> Lf0
                java.lang.String r4 = r10.f61460i     // Catch: java.net.MalformedURLException -> Lf0
                r1.<init>(r4)     // Catch: java.net.MalformedURLException -> Lf0
                java.lang.String r1 = r1.toString()
                java.lang.String r4 = "toString(...)"
                kotlin.jvm.internal.l.f(r1, r4)
                r6 = 0
                r4 = 0
                r5 = 4
                java.lang.String r0 = com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface.DefaultImpls.getCookieForHttpHeader$default(r0, r1, r2, r4, r5, r6)
                w9.b r1 = r9.f81253b
                r1.getClass()
                r0.getClass()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                int r2 = r0.length()
                r3 = 0
            L47:
                if (r3 >= r2) goto Le9
                r4 = r3
            L4a:
                if (r4 >= r2) goto L58
                char r5 = r0.charAt(r4)
                r6 = 59
                if (r5 != r6) goto L55
                goto L59
            L55:
                int r4 = r4 + 1
                goto L4a
            L58:
                r4 = r2
            L59:
                r5 = r3
            L5a:
                if (r5 >= r4) goto L68
                char r6 = r0.charAt(r5)
                r7 = 61
                if (r6 != r7) goto L65
                goto L69
            L65:
                int r5 = r5 + 1
                goto L5a
            L68:
                r5 = r4
            L69:
                if (r4 == r5) goto Le9
                java.lang.String r3 = p455w9.C6592b.d(r3, r5, r0)
                int r6 = r3.length()
                r7 = 0
                if (r6 != 0) goto L77
                goto Lc4
            L77:
                int r6 = p455w9.C6592b.a(r3)
                r8 = -1
                if (r6 == r8) goto L7f
                goto Lc4
            L7f:
                int r5 = r5 + 1
                java.lang.String r5 = p455w9.C6592b.d(r5, r4, r0)
                int r6 = p455w9.C6592b.a(r5)
                if (r6 == r8) goto L8c
                goto Lc4
            L8c:
                jk.l$a r6 = new jk.l$a
                r6.<init>()
                java.lang.String r7 = "domain"
                java.lang.String r8 = r10.f61455d
                kotlin.jvm.internal.l.g(r8, r7)
                java.lang.String r7 = Bh.b.k(r8)
                if (r7 == 0) goto Ldd
                r6.f61427d = r7
                java.lang.CharSequence r7 = Gj.A.k0(r3)
                java.lang.String r7 = r7.toString()
                boolean r7 = kotlin.jvm.internal.l.c(r7, r3)
                if (r7 == 0) goto Ld5
                r6.f61424a = r3
                java.lang.CharSequence r3 = Gj.A.k0(r5)
                java.lang.String r3 = r3.toString()
                boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
                if (r3 == 0) goto Lcd
                r6.f61425b = r5
                jk.l r7 = r6.a()
            Lc4:
                if (r7 == 0) goto Lc9
                r1.add(r7)
            Lc9:
                int r3 = r4 + 1
                goto L47
            Lcd:
                java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                java.lang.String r10 = "value is not trimmed"
                r9.<init>(r10)
                throw r9
            Ld5:
                java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                java.lang.String r10 = "name is not trimmed"
                r9.<init>(r10)
                throw r9
            Ldd:
                java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                java.lang.String r10 = "unexpected domain: "
                java.lang.String r10 = r10.concat(r8)
                r9.<init>(r10)
                throw r9
            Le9:
                kotlin.jvm.internal.F<java.util.List<jk.l>> r9 = r9.f81254c
                r9.f62969a = r1
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            Lf0:
                r0 = move-exception
                r9 = r0
                java.lang.RuntimeException r10 = new java.lang.RuntimeException
                r10.<init>(r9)
                throw r10
        }
    }

    /* JADX INFO: renamed from: w9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiCookieJar$saveFromResponse$1", f = "MediaApiCookieJar.kt", l = {}, m = "invokeSuspend")
    public static final class C0867b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List<jk.l> f81255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p455w9.C6592b f81256b;

        public C0867b(java.util.List<jk.l> r1, p455w9.C6592b r2, kotlin.coroutines.Continuation<? super p455w9.C6592b.C0867b> r3) {
                r0 = this;
                r0.f81255a = r1
                r0.f81256b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                w9.b$b r2 = new w9.b$b
                java.util.List<jk.l> r0 = r1.f81255a
                w9.b r1 = r1.f81256b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w9.b$b r0 = (p455w9.C6592b.C0867b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r8)
                kotlin.jvm.internal.E r8 = new kotlin.jvm.internal.E
                r8.<init>()
                long r0 = J3.F.b()
                r8.f62968a = r0
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                java.util.List<jk.l> r1 = r7.f81255a
                w9.b r7 = r7.f81256b
                if (r0 != 0) goto L51
                r0 = r1
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.Iterator r0 = r0.iterator()
            L21:
                boolean r4 = r0.hasNext()
                if (r4 == 0) goto L39
                java.lang.Object r4 = r0.next()
                r5 = r4
                jk.l r5 = (jk.l) r5
                java.lang.String r5 = r5.f61415a
                java.lang.String r6 = "X-Dsid"
                boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
                if (r5 == 0) goto L21
                goto L3a
            L39:
                r4 = 0
            L3a:
                jk.l r4 = (jk.l) r4
                if (r4 == 0) goto L46
                java.lang.String r0 = r4.f61416b
                if (r0 == 0) goto L46
                long r2 = java.lang.Long.parseLong(r0)
            L46:
                r7.getClass()
                long r4 = r8.f62968a
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 == 0) goto L51
                r8.f62968a = r2
            L51:
                lb.b r0 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r0.e()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Iterator r1 = r1.iterator()
            L5f:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L7b
                java.lang.Object r2 = r1.next()
                jk.l r2 = (jk.l) r2
                r7.getClass()
                r2.hashCode()
                java.lang.String r2 = r2.toString()
                long r3 = r8.f62968a
                r0.setCookieFromHeaderValue(r2, r3)
                goto L5f
            L7b:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public static int a(java.lang.String r4) {
            int r0 = r4.length()
            r1 = 0
        L5:
            if (r1 >= r0) goto L20
            char r2 = r4.charAt(r1)
            r3 = 31
            int r3 = kotlin.jvm.internal.l.h(r2, r3)
            if (r3 <= 0) goto L1f
            r3 = 127(0x7f, float:1.78E-43)
            int r2 = kotlin.jvm.internal.l.h(r2, r3)
            if (r2 < 0) goto L1c
            goto L1f
        L1c:
            int r1 = r1 + 1
            goto L5
        L1f:
            return r1
        L20:
            r4 = -1
            return r4
    }

    public static java.lang.String d(int r2, int r3, java.lang.String r4) {
        L0:
            r0 = 32
            if (r2 >= r3) goto L11
            char r1 = r4.charAt(r2)
            int r1 = kotlin.jvm.internal.l.h(r1, r0)
            if (r1 > 0) goto L11
            int r2 = r2 + 1
            goto L0
        L11:
            if (r2 >= r3) goto L22
            int r1 = r3 + (-1)
            char r1 = r4.charAt(r1)
            int r1 = kotlin.jvm.internal.l.h(r1, r0)
            if (r1 > 0) goto L22
            int r3 = r3 + (-1)
            goto L11
        L22:
            java.lang.String r2 = r4.substring(r2, r3)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    @Override // jk.m
    public final java.util.List<jk.l> b(jk.u r4) {
            r3 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r4, r0)
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            bi.x r1 = p042bi.x.f36258a
            r0.f62969a = r1
            w9.b$a r1 = new w9.b$a
            r2 = 0
            r1.<init>(r4, r3, r0, r2)
            Nj.C1699g.e(r1)
            T r3 = r0.f62969a
            java.util.List r3 = (java.util.List) r3
            r3.size()
            T r3 = r0.f62969a
            java.util.List r3 = (java.util.List) r3
            return r3
    }

    @Override // jk.m
    public final void c(jk.u r2, java.util.List<jk.l> r3) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            r3.size()
            w9.b$b r2 = new w9.b$b
            r0 = 0
            r2.<init>(r3, r1, r0)
            Nj.C1699g.e(r2)
            return
    }
}
