package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0097@¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0097@¢\u0006\u0004\b\u001a\u0010\u0011J\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00160\u0013H\u0097@¢\u0006\u0004\b\u001b\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "LZj/a;", "mutex", "Lai/z;", "Lcom/apple/mediaservices/amskit/accounts/DSID;", "accountDSID", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "storage", "<init>", "(LZj/a;JLcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;Lkotlin/jvm/internal/g;)V", "Lcom/apple/mediaservices/amskit/accounts/Cookie;", "", "makeKey", "(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Ljava/lang/String;", "", "removeExpiredCookies", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "httpCookie", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "addCookie", "(Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "cookies", "addCookies", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "getCookies", "LZj/a;", "J", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class BasicAccountProviderCookieProvider implements com.apple.mediaservices.amskit.accounts.ICookieProvider {
    private final long accountDSID;
    private final Zj.a mutex;
    private final com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage storage;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookie$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", f = "BasicAccountProvider.kt", l = {430, 337, 338}, m = "addCookie")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.addCookie(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", f = "BasicAccountProvider.kt", l = {430, 346, 349}, m = "addCookies")
    public static final class C42181 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider this$0;

        public C42181(com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42181> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.addCookies(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$clear$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", f = "BasicAccountProvider.kt", l = {430, 356}, m = "clear")
    public static final class C42191 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider this$0;

        public C42191(com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42191> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r2 = r1.this$0
                java.lang.Object r1 = r2.clear(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$getCookies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", f = "BasicAccountProvider.kt", l = {430, 363, 364}, m = "getCookies")
    public static final class C42201 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider this$0;

        public C42201(com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42201> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r2 = r1.this$0
                java.lang.Object r1 = r2.getCookies(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$removeExpiredCookies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", f = "BasicAccountProvider.kt", l = {370, 373}, m = "removeExpiredCookies")
    public static final class C42211 extends p150gi.c {
        long J$0;
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider this$0;

        public C42211(com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42211> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r2 = r1.this$0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.access$removeExpiredCookies(r2, r1)
                return r1
        }
    }

    private BasicAccountProviderCookieProvider(Zj.a r2, long r3, com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r5) {
            r1 = this;
            java.lang.String r0 = "mutex"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "storage"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.mutex = r2
            r1.accountDSID = r3
            r1.storage = r5
            return
    }

    public /* synthetic */ BasicAccountProviderCookieProvider(Zj.a r1, long r2, com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r0.<init>(r1, r2, r4)
            return
    }

    public static final /* synthetic */ java.lang.Object access$removeExpiredCookies(com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.removeExpiredCookies(r1)
            return r0
    }

    private final java.lang.String makeKey(com.apple.mediaservices.amskit.accounts.Cookie r3) {
            r2 = this;
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r0 = r3.getDomain()
            r2.append(r0)
            r0 = 124(0x7c, float:1.74E-43)
            r2.append(r0)
            java.lang.String r1 = r3.getName()
            r2.append(r1)
            r2.append(r0)
            java.lang.String r3 = r3.getPath()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            return r2
    }

    private final java.lang.Object removeExpiredCookies(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r9 = this;
            boolean r0 = r10 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42211
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$removeExpiredCookies$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42211) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$removeExpiredCookies$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$removeExpiredCookies$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            long r4 = r0.J$0
            java.lang.Object r2 = r0.L$0
            java.util.Iterator r2 = (java.util.Iterator) r2
            p020ai.r.b(r10)
            goto L6e
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            long r4 = r0.J$0
            p020ai.r.b(r10)
            goto L68
        L3e:
            p020ai.r.b(r10)
            int r10 = Hj.a.f6551d
            java.util.Date r10 = new java.util.Date
            r10.<init>()
            long r5 = r10.getTime()
            Hj.c r10 = Hj.c.MILLISECONDS
            long r5 = Gj.C1149a.v(r5, r10)
            Hj.c r10 = Hj.c.SECONDS
            long r5 = Hj.a.t(r5, r10)
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r10 = r9.storage
            long r7 = r9.accountDSID
            r0.J$0 = r5
            r0.label = r4
            java.lang.Object r10 = r10.mo200getCookieForAccount4PLdz1A(r7, r0)
            if (r10 != r1) goto L67
            goto L9c
        L67:
            r4 = r5
        L68:
            java.util.List r10 = (java.util.List) r10
            java.util.Iterator r2 = r10.iterator()
        L6e:
            boolean r10 = r2.hasNext()
            if (r10 == 0) goto L9d
            java.lang.Object r10 = r2.next()
            com.apple.mediaservices.amskit.accounts.Cookie r10 = (com.apple.mediaservices.amskit.accounts.Cookie) r10
            java.lang.Long r6 = r10.getExpirationTimePoint()
            if (r6 == 0) goto L6e
            long r6 = r6.longValue()
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 > 0) goto L6e
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r6 = r9.storage
            long r7 = r9.accountDSID
            java.lang.String r10 = r9.makeKey(r10)
            r0.L$0 = r2
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r10 = r6.mo202removeCookieForAccountE0BElUM(r7, r10, r0)
            if (r10 != r1) goto L6e
        L9c:
            return r1
        L9d:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public java.lang.Object addCookie(com.apple.mediaservices.amskit.accounts.Cookie r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r12
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookie$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookie$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookie$1
            r0.<init>(r10, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r7 = 3
            r2 = 2
            r3 = 1
            r8 = 0
            if (r1 == 0) goto L58
            if (r1 == r3) goto L4b
            if (r1 == r2) goto L40
            if (r1 != r7) goto L38
            java.lang.Object r10 = r6.L$0
            Zj.a r10 = (Zj.a) r10
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L34
            goto L8e
        L34:
            r0 = move-exception
            r11 = r0
            goto L9d
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L40:
            java.lang.Object r11 = r6.L$0
            Zj.a r11 = (Zj.a) r11
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L48
            goto L82
        L48:
            r0 = move-exception
            r10 = r0
            goto L9a
        L4b:
            java.lang.Object r11 = r6.L$1
            Zj.a r11 = (Zj.a) r11
            java.lang.Object r1 = r6.L$0
            com.apple.mediaservices.amskit.accounts.Cookie r1 = (com.apple.mediaservices.amskit.accounts.Cookie) r1
            p020ai.r.b(r12)
            r5 = r1
            goto L6c
        L58:
            p020ai.r.b(r12)
            Zj.a r12 = r10.mutex
            r6.L$0 = r11
            r6.L$1 = r12
            r6.label = r3
            java.lang.Object r1 = r12.a(r6)
            if (r1 != r0) goto L6a
            goto L8c
        L6a:
            r5 = r11
            r11 = r12
        L6c:
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r1 = r10.storage     // Catch: java.lang.Throwable -> L48
            r12 = r2
            long r2 = r10.accountDSID     // Catch: java.lang.Throwable -> L48
            java.lang.String r4 = r10.makeKey(r5)     // Catch: java.lang.Throwable -> L48
            r6.L$0 = r11     // Catch: java.lang.Throwable -> L48
            r6.L$1 = r8     // Catch: java.lang.Throwable -> L48
            r6.label = r12     // Catch: java.lang.Throwable -> L48
            java.lang.Object r12 = r1.mo199addCookieForAccountv3sQxsQ(r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L48
            if (r12 != r0) goto L82
            goto L8c
        L82:
            r6.L$0 = r11     // Catch: java.lang.Throwable -> L48
            r6.label = r7     // Catch: java.lang.Throwable -> L48
            java.lang.Object r10 = r10.removeExpiredCookies(r6)     // Catch: java.lang.Throwable -> L48
            if (r10 != r0) goto L8d
        L8c:
            return r0
        L8d:
            r10 = r11
        L8e:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r11 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L34
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L34
            com.apple.mediaservices.amskit.bindings.Expected r11 = r11.success(r12)     // Catch: java.lang.Throwable -> L34
            r10.b(r8)
            return r11
        L9a:
            r9 = r11
            r11 = r10
            r10 = r9
        L9d:
            r10.b(r8)
            throw r11
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public java.lang.Object addCookies(java.util.List<com.apple.mediaservices.amskit.accounts.Cookie> r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42181
            if (r0 == 0) goto L14
            r0 = r12
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookies$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42181) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookies$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookies$1
            r0.<init>(r10, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r7 = 3
            r8 = 2
            r2 = 1
            r9 = 0
            if (r1 == 0) goto L60
            if (r1 == r2) goto L52
            if (r1 == r8) goto L41
            if (r1 != r7) goto L39
            java.lang.Object r10 = r6.L$0
            Zj.a r10 = (Zj.a) r10
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L35
            goto Laa
        L35:
            r0 = move-exception
            r11 = r0
            goto Lb6
        L39:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L41:
            java.lang.Object r11 = r6.L$1
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r1 = r6.L$0
            Zj.a r1 = (Zj.a) r1
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L4e
            r12 = r1
            goto L76
        L4e:
            r0 = move-exception
            r10 = r0
            goto Lb8
        L52:
            java.lang.Object r11 = r6.L$1
            Zj.a r11 = (Zj.a) r11
            java.lang.Object r1 = r6.L$0
            java.util.List r1 = (java.util.List) r1
            p020ai.r.b(r12)
            r12 = r11
            r11 = r1
            goto L72
        L60:
            p020ai.r.b(r12)
            Zj.a r12 = r10.mutex
            r6.L$0 = r11
            r6.L$1 = r12
            r6.label = r2
            java.lang.Object r1 = r12.a(r6)
            if (r1 != r0) goto L72
            goto La8
        L72:
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> Lbb
        L76:
            boolean r1 = r11.hasNext()     // Catch: java.lang.Throwable -> L98
            if (r1 == 0) goto L9c
            java.lang.Object r1 = r11.next()     // Catch: java.lang.Throwable -> L98
            r5 = r1
            com.apple.mediaservices.amskit.accounts.Cookie r5 = (com.apple.mediaservices.amskit.accounts.Cookie) r5     // Catch: java.lang.Throwable -> L98
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r1 = r10.storage     // Catch: java.lang.Throwable -> L98
            long r2 = r10.accountDSID     // Catch: java.lang.Throwable -> L98
            java.lang.String r4 = r10.makeKey(r5)     // Catch: java.lang.Throwable -> L98
            r6.L$0 = r12     // Catch: java.lang.Throwable -> L98
            r6.L$1 = r11     // Catch: java.lang.Throwable -> L98
            r6.label = r8     // Catch: java.lang.Throwable -> L98
            java.lang.Object r1 = r1.mo199addCookieForAccountv3sQxsQ(r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L98
            if (r1 != r0) goto L76
            goto La8
        L98:
            r0 = move-exception
            r10 = r0
            r1 = r12
            goto Lb8
        L9c:
            r6.L$0 = r12     // Catch: java.lang.Throwable -> L98
            r6.L$1 = r9     // Catch: java.lang.Throwable -> L98
            r6.label = r7     // Catch: java.lang.Throwable -> L98
            java.lang.Object r10 = r10.removeExpiredCookies(r6)     // Catch: java.lang.Throwable -> L98
            if (r10 != r0) goto La9
        La8:
            return r0
        La9:
            r10 = r12
        Laa:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r11 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L35
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L35
            com.apple.mediaservices.amskit.bindings.Expected r11 = r11.success(r12)     // Catch: java.lang.Throwable -> L35
            r10.b(r9)
            return r11
        Lb6:
            r12 = r10
            goto Lbd
        Lb8:
            r11 = r10
            r12 = r1
            goto Lbd
        Lbb:
            r0 = move-exception
            r11 = r0
        Lbd:
            r12.b(r9)
            throw r11
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public java.lang.Object clear(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r10) {
            r9 = this;
            boolean r0 = r10 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42191
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$clear$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42191) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$clear$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$clear$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L42
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r9 = r0.L$0
            Zj.a r9 = (Zj.a) r9
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L2f
            goto L62
        L2f:
            r10 = move-exception
            goto L6e
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            java.lang.Object r2 = r0.L$0
            Zj.a r2 = (Zj.a) r2
            p020ai.r.b(r10)
            r10 = r2
            goto L52
        L42:
            p020ai.r.b(r10)
            Zj.a r10 = r9.mutex
            r0.L$0 = r10
            r0.label = r4
            java.lang.Object r2 = r10.a(r0)
            if (r2 != r1) goto L52
            goto L60
        L52:
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r2 = r9.storage     // Catch: java.lang.Throwable -> L72
            long r6 = r9.accountDSID     // Catch: java.lang.Throwable -> L72
            r0.L$0 = r10     // Catch: java.lang.Throwable -> L72
            r0.label = r3     // Catch: java.lang.Throwable -> L72
            java.lang.Object r9 = r2.mo201removeAllCookieForAccount4PLdz1A(r6, r0)     // Catch: java.lang.Throwable -> L72
            if (r9 != r1) goto L61
        L60:
            return r1
        L61:
            r9 = r10
        L62:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L2f
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2f
            com.apple.mediaservices.amskit.bindings.Expected r10 = r10.success(r0)     // Catch: java.lang.Throwable -> L2f
            r9.b(r5)
            return r10
        L6e:
            r8 = r10
            r10 = r9
            r9 = r8
            goto L73
        L72:
            r9 = move-exception
        L73:
            r10.b(r5)
            throw r9
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public java.lang.Object getCookies(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.util.List<com.apple.mediaservices.amskit.accounts.Cookie>>> r10) {
            r9 = this;
            boolean r0 = r10 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42201
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$getCookies$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42201) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$getCookies$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$getCookies$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L52
            if (r2 == r5) goto L4a
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r9 = r0.L$1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r9
            java.lang.Object r0 = r0.L$0
            Zj.a r0 = (Zj.a) r0
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L36
            goto L85
        L36:
            r9 = move-exception
            goto L8e
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            java.lang.Object r2 = r0.L$0
            Zj.a r2 = (Zj.a) r2
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L48
            goto L6e
        L48:
            r9 = move-exception
            goto L8d
        L4a:
            java.lang.Object r2 = r0.L$0
            Zj.a r2 = (Zj.a) r2
            p020ai.r.b(r10)
            goto L63
        L52:
            p020ai.r.b(r10)
            Zj.a r10 = r9.mutex
            r0.L$0 = r10
            r0.label = r5
            java.lang.Object r2 = r10.a(r0)
            if (r2 != r1) goto L62
            goto L80
        L62:
            r2 = r10
        L63:
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L48
            r0.label = r4     // Catch: java.lang.Throwable -> L48
            java.lang.Object r10 = r9.removeExpiredCookies(r0)     // Catch: java.lang.Throwable -> L48
            if (r10 != r1) goto L6e
            goto L80
        L6e:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L48
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r4 = r9.storage     // Catch: java.lang.Throwable -> L48
            long r7 = r9.accountDSID     // Catch: java.lang.Throwable -> L48
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L48
            r0.L$1 = r10     // Catch: java.lang.Throwable -> L48
            r0.label = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r9 = r4.mo200getCookieForAccount4PLdz1A(r7, r0)     // Catch: java.lang.Throwable -> L48
            if (r9 != r1) goto L81
        L80:
            return r1
        L81:
            r0 = r10
            r10 = r9
            r9 = r0
            r0 = r2
        L85:
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.success(r10)     // Catch: java.lang.Throwable -> L36
            r0.b(r6)
            return r9
        L8d:
            r0 = r2
        L8e:
            r0.b(r6)
            throw r9
    }
}
