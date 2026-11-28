package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0097@¢\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0097@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0097@¢\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\u0007H\u0097@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "httpCookieProvider", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;)V", "addCookie", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "httpCookie", "Lcom/apple/mediaservices/amskit/accounts/Cookie;", "(Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCookies", "cookies", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCookies", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CookieProvider implements com.apple.mediaservices.amskit.accounts.ICookieProvider {
    private final com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl httpCookieProvider;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.CookieProvider$getCookies$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.CookieProvider", f = "CookieProvider.kt", l = {33}, m = "getCookies")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.CookieProvider this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.accounts.CookieProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.CookieProvider.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.bindings.accounts.CookieProvider r2 = r1.this$0
                java.lang.Object r1 = r2.getCookies(r1)
                return r1
        }
    }

    public CookieProvider(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r2) {
            r1 = this;
            java.lang.String r0 = "httpCookieProvider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.httpCookieProvider = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.Cookie a(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r0) {
            com.apple.mediaservices.amskit.accounts.Cookie r0 = getCookies$lambda$2$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ java.util.List b(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r0) {
            java.util.List r0 = getCookies$lambda$2(r0)
            return r0
    }

    private static final java.util.List getCookies$lambda$2(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r2) {
            Fj.i r2 = r2.asSequence()
            S.Z r0 = new S.Z
            r1 = 4
            r0.<init>(r1)
            Fj.x r2 = Fj.t.H(r2, r0)
            java.util.List r2 = Fj.t.M(r2)
            return r2
    }

    private static final com.apple.mediaservices.amskit.accounts.Cookie getCookies$lambda$2$lambda$1(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.accounts.Cookie r1 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImplKt.toJavaCookie(r1)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public java.lang.Object addCookie(com.apple.mediaservices.amskit.accounts.Cookie r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r0 = r1.httpCookieProvider
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r2 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImplKt.toHTTPCookieImpl(r2)
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.addCookie(r2)
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r1 = r1.httpCookieProvider
            java.lang.Object r1 = r2.await(r1, r3)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public java.lang.Object addCookies(java.util.List<com.apple.mediaservices.amskit.accounts.Cookie> r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r5) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r0 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector
            r0.<init>()
            int r1 = r4.size()
            long r1 = (long) r1
            r0.reserve(r1)
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r4.next()
            com.apple.mediaservices.amskit.accounts.Cookie r1 = (com.apple.mediaservices.amskit.accounts.Cookie) r1
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r1 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImplKt.toHTTPCookieImpl(r1)
            r0.emplaceBack(r1)
            goto L11
        L25:
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r4 = r3.httpCookieProvider
            com.apple.mediaservices.amskit.bindings.UnitTask r4 = r4.addCookies(r0)
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r3 = r3.httpCookieProvider
            java.lang.Object r3 = r4.await(r3, r5)
            return r3
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public java.lang.Object clear(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r0 = r1.httpCookieProvider
            com.apple.mediaservices.amskit.bindings.UnitTask r0 = r0.clear()
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r1 = r1.httpCookieProvider
            java.lang.Object r1 = r0.await(r1, r2)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public java.lang.Object getCookies(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.util.List<com.apple.mediaservices.amskit.accounts.Cookie>>> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.accounts.CookieProvider.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.mediaservices.amskit.bindings.accounts.CookieProvider$getCookies$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.CookieProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.bindings.accounts.CookieProvider$getCookies$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.CookieProvider$getCookies$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L43
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r5 = r4.httpCookieProvider
            com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask r5 = r5.getCookies()
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r4 = r4.httpCookieProvider
            r0.label = r3
            java.lang.Object r5 = r5.await(r4, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
            I.H0 r4 = new I.H0
            r0 = 5
            r4.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r5, r4)
            return r4
    }
}
