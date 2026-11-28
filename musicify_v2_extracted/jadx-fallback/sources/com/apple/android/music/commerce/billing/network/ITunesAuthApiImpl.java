package com.apple.android.music.commerce.billing.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00016B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010!\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u0010.\u001a\n -*\u0004\u0018\u00010,0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;", "Lcom/apple/android/music/commerce/billing/network/ITunesAuthApi;", "LG7/b$a;", "Landroid/content/Context;", "context", "LB9/a;", "tokenProvider", "<init>", "(Landroid/content/Context;LB9/a;)V", "", "getDSID", "()J", "", "getUserAgent", "()Ljava/lang/String;", "", "getCommonHeaders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clientId", "scope", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "getBabyToken", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "httpStatusCode", "", "shouldRetryApiCall", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Ljava/lang/Class;", "cls", "LJ7/a;", "exception", "responseFromException", "(Ljava/lang/Class;LJ7/a;)Ljava/lang/Object;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "LB9/a;", "userAgent", "Ljava/lang/String;", "LG7/b;", "api", "LG7/b;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "executorService", "Ljava/util/concurrent/ExecutorService;", "Lw9/b;", "cookieJar", "Lw9/b;", "Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;", "iTunesAuthApi", "Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ITunesAuthApiImpl implements com.apple.android.music.commerce.billing.network.ITunesAuthApi, G7.b.a {
    public static final int $stable = 0;
    public static final com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.Companion Companion = null;
    private static final int NUMBER_OF_THREADS = 2;
    private static final java.lang.String TAG = "ITunesAuthApi";
    private G7.b api;
    private final android.content.Context context;
    private final p455w9.C6592b cookieJar;
    private final java.util.concurrent.ExecutorService executorService;
    private final com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl iTunesAuthApi;
    private final B9.a tokenProvider;
    private java.lang.String userAgent;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$Companion;", "", "<init>", "()V", "TAG", "", "NUMBER_OF_THREADS", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl", f = "ITunesAuthApiImpl.kt", l = {154, 162, 170, 178}, m = "getBabyToken")
    public static final class AnonymousClass1 extends p150gi.c {
        int I$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl this$0;

        public AnonymousClass1(com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.AnonymousClass1> r2) {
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
                com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getBabyToken(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2", f = "ITunesAuthApiImpl.kt", l = {59, 59}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse>, java.lang.Object> {
        final /* synthetic */ java.lang.String $clientId;
        final /* synthetic */ java.lang.String $scope;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl this$0;

        public AnonymousClass2(com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.AnonymousClass2> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$clientId = r2
                r0.$scope = r3
                r1 = 1
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
                r3 = this;
                com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2 r0 = new com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2
                com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r1 = r3.this$0
                java.lang.String r2 = r3.$clientId
                java.lang.String r3 = r3.$scope
                r0.<init>(r1, r2, r3, r4)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2 r0 = (com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                return r7
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                java.lang.Object r1 = r6.L$0
                com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl r1 = (com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl) r1
                p020ai.r.b(r7)
                goto L36
            L20:
                p020ai.r.b(r7)
                com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r7 = r6.this$0
                com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl r1 = com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.access$getITunesAuthApi$p(r7)
                com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r7 = r6.this$0
                r6.L$0 = r1
                r6.label = r3
                java.lang.Object r7 = com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.access$getCommonHeaders(r7, r6)
                if (r7 != r0) goto L36
                goto L4d
            L36:
                java.util.Map r7 = (java.util.Map) r7
                java.lang.String r3 = r6.$clientId
                kotlin.jvm.internal.l.d(r3)
                java.lang.String r4 = r6.$scope
                kotlin.jvm.internal.l.d(r4)
                r5 = 0
                r6.L$0 = r5
                r6.label = r2
                java.lang.Object r6 = r1.getBabyToken(r7, r3, r4, r6)
                if (r6 != r0) goto L4e
            L4d:
                return r0
            L4e:
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getCommonHeaders$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl", f = "ITunesAuthApiImpl.kt", l = {142}, m = "getCommonHeaders")
    public static final class C33511 extends p150gi.c {
        long J$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl this$0;

        public C33511(com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.C33511> r2) {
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
                com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r2 = r1.this$0
                java.lang.Object r1 = com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.access$getCommonHeaders(r2, r1)
                return r1
        }
    }

    static {
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$Companion r0 = new com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.Companion = r0
            r0 = 8
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.$stable = r0
            return
    }

    public ITunesAuthApiImpl(android.content.Context r7, B9.a r8) {
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "tokenProvider"
            kotlin.jvm.internal.l.g(r8, r0)
            r6.<init>()
            r6.context = r7
            r6.tokenProvider = r8
            G7.b r7 = new G7.b
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
            r7.<init>(r8, r6)
            r6.api = r7
            r7 = 2
            java.util.concurrent.ExecutorService r7 = java.util.concurrent.Executors.newFixedThreadPool(r7)
            r6.executorService = r7
            w9.b r3 = new w9.b
            r3.<init>()
            r6.cookieJar = r3
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl r7 = new com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl
            y9.k r0 = new y9.k
            r2 = 0
            r4 = 0
            r1 = 0
            r5 = 247(0xf7, float:3.46E-43)
            r0.<init>(r1, r2, r3, r4, r5)
            r7.<init>(r0)
            r6.iTunesAuthApi = r7
            return
    }

    public static final /* synthetic */ java.lang.Object access$getCommonHeaders(com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.getCommonHeaders(r1)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl access$getITunesAuthApi$p(com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r0) {
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl r0 = r0.iTunesAuthApi
            return r0
    }

    private final java.lang.Object getCommonHeaders(kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String>> r10) {
            r9 = this;
            boolean r0 = r10 instanceof com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.C33511
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getCommonHeaders$1 r0 = (com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.C33511) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getCommonHeaders$1 r0 = new com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getCommonHeaders$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r9 = r0.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r9 = r0.L$0
            java.util.HashMap r9 = (java.util.HashMap) r9
            p020ai.r.b(r10)
            goto L78
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            p020ai.r.b(r10)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            long r4 = r9.getDSID()
            java.lang.String r2 = "X-Dsid"
            java.lang.String r6 = java.lang.String.valueOf(r4)
            r10.put(r2, r6)
            java.lang.String r2 = r9.getUserAgent()
            if (r2 == 0) goto L57
            java.lang.String r6 = "User-Agent"
            r10.put(r6, r2)
        L57:
            lb.b r6 = D1.v.e()     // Catch: java.lang.Exception -> L64
            java.lang.String r6 = r6.k()     // Catch: java.lang.Exception -> L64
            java.lang.String r7 = "X-Apple-Store-Front"
            r10.put(r7, r6)     // Catch: java.lang.Exception -> L64
        L64:
            B9.a r9 = r9.tokenProvider
            r0.L$0 = r10
            r0.L$1 = r2
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r9 = r9.b(r0)
            if (r9 != r1) goto L75
            return r1
        L75:
            r8 = r10
            r10 = r9
            r9 = r8
        L78:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Bearer "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            java.lang.String r0 = "Authorization"
            r9.put(r0, r10)
            java.util.Objects.toString(r9)
            return r9
    }

    private final long getDSID() {
            r2 = this;
            long r0 = J3.F.b()
            return r0
    }

    private final java.lang.String getUserAgent() {
            r1 = this;
            java.lang.String r0 = r1.userAgent
            if (r0 != 0) goto Ld
            Oc.c.h()
            java.lang.String r0 = p243lb.a.j()
            r1.userAgent = r0
        Ld:
            java.lang.String r1 = r1.userAgent
            return r1
    }

    @Override // com.apple.android.music.commerce.billing.network.ITunesAuthApi
    public java.lang.Object getBabyToken(java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r15) {
            r12 = this;
            boolean r0 = r15 instanceof com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r15
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$1 r0 = (com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$1 r0 = new com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$1
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 0
            r8 = 1
            if (r2 == 0) goto Laf
            if (r2 == r8) goto L7b
            if (r2 == r5) goto L64
            if (r2 == r4) goto L4d
            if (r2 != r3) goto L45
            java.lang.Object r12 = r0.L$4
            J7.a r12 = (J7.a) r12
            java.lang.Object r13 = r0.L$3
            java.lang.Object r14 = r0.L$2
            com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory r14 = (com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory) r14
            java.lang.Object r2 = r0.L$1
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r9 = r0.L$0
            G7.b r9 = (G7.b) r9
            p020ai.r.b(r15)
            goto L115
        L45:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L4d:
            java.lang.Object r12 = r0.L$4
            J7.d r12 = (J7.d) r12
            java.lang.Object r13 = r0.L$3
            java.lang.Object r14 = r0.L$2
            com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory r14 = (com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory) r14
            java.lang.Object r2 = r0.L$1
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r9 = r0.L$0
            G7.b r9 = (G7.b) r9
            p020ai.r.b(r15)
            goto L14a
        L64:
            java.lang.Object r12 = r0.L$4
            Ak.n r12 = (Ak.n) r12
            java.lang.Object r13 = r0.L$3
            java.lang.Object r14 = r0.L$2
            com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory r14 = (com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory) r14
            java.lang.Object r2 = r0.L$1
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r9 = r0.L$0
            G7.b r9 = (G7.b) r9
            p020ai.r.b(r15)
            goto L17b
        L7b:
            int r12 = r0.I$0
            java.lang.Object r13 = r0.L$3
            java.lang.Object r14 = r0.L$2
            com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory r14 = (com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory) r14
            java.lang.Object r2 = r0.L$1
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r9 = r0.L$0
            G7.b r9 = (G7.b) r9
            p020ai.r.b(r15)     // Catch: java.lang.Exception -> L8f java.net.ConnectException -> L92 android.accounts.NetworkErrorException -> L95 J7.a -> L98 J7.d -> L9f Ak.n -> La7
            goto Ldc
        L8f:
            r12 = move-exception
            goto Ldf
        L92:
            r12 = move-exception
            goto Le6
        L95:
            r12 = move-exception
            goto Led
        L98:
            r15 = move-exception
            r11 = r13
            r13 = r12
            r12 = r15
            r15 = r14
            r14 = r11
            goto Lf4
        L9f:
            r15 = move-exception
            r11 = r13
            r13 = r12
            r12 = r15
            r15 = r14
            r14 = r11
            goto L12a
        La7:
            r15 = move-exception
            r11 = r13
            r13 = r12
            r12 = r15
            r15 = r14
            r14 = r11
            goto L15c
        Laf:
            p020ai.r.b(r15)
            lb.b r15 = D1.v.e()
            r15.k()
            G7.b r15 = r12.api
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2 r2 = new com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2
            r2.<init>(r12, r13, r14, r6)
            com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory r12 = com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory.INSTANCE
            r14 = r12
            r9 = r15
            r13 = r6
            r12 = r7
        Lc6:
            r0.L$0 = r9     // Catch: java.lang.Exception -> L8f java.net.ConnectException -> L92 android.accounts.NetworkErrorException -> L95 J7.a -> L98 J7.d -> L9f Ak.n -> La7
            r0.L$1 = r2     // Catch: java.lang.Exception -> L8f java.net.ConnectException -> L92 android.accounts.NetworkErrorException -> L95 J7.a -> L98 J7.d -> L9f Ak.n -> La7
            r0.L$2 = r14     // Catch: java.lang.Exception -> L8f java.net.ConnectException -> L92 android.accounts.NetworkErrorException -> L95 J7.a -> L98 J7.d -> L9f Ak.n -> La7
            r0.L$3 = r13     // Catch: java.lang.Exception -> L8f java.net.ConnectException -> L92 android.accounts.NetworkErrorException -> L95 J7.a -> L98 J7.d -> L9f Ak.n -> La7
            r0.L$4 = r6     // Catch: java.lang.Exception -> L8f java.net.ConnectException -> L92 android.accounts.NetworkErrorException -> L95 J7.a -> L98 J7.d -> L9f Ak.n -> La7
            r0.I$0 = r12     // Catch: java.lang.Exception -> L8f java.net.ConnectException -> L92 android.accounts.NetworkErrorException -> L95 J7.a -> L98 J7.d -> L9f Ak.n -> La7
            r0.label = r8     // Catch: java.lang.Exception -> L8f java.net.ConnectException -> L92 android.accounts.NetworkErrorException -> L95 J7.a -> L98 J7.d -> L9f Ak.n -> La7
            java.lang.Object r15 = r2.invoke(r0)     // Catch: java.lang.Exception -> L8f java.net.ConnectException -> L92 android.accounts.NetworkErrorException -> L95 J7.a -> L98 J7.d -> L9f Ak.n -> La7
            if (r15 != r1) goto Ldc
            goto L176
        Ldc:
            r13 = r15
            goto L184
        Ldf:
            java.lang.String r14 = r9.f5076b
            r12.getMessage()
            goto L18e
        Le6:
            java.lang.String r14 = r9.f5076b
            r12.getMessage()
            goto L18e
        Led:
            java.lang.String r14 = r9.f5076b
            r12.getMessage()
            goto L18e
        Lf4:
            java.lang.String r10 = r9.f5076b
            r12.getMessage()
            if (r13 != 0) goto L120
            r0.L$0 = r9
            r0.L$1 = r2
            r0.L$2 = r15
            r0.L$3 = r14
            r0.L$4 = r12
            r0.label = r3
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r13 = r9.f5075a
            java.lang.Object r13 = r13.shouldRetryApiCall(r7, r0)
            if (r13 != r1) goto L111
            goto L176
        L111:
            r11 = r15
            r15 = r13
            r13 = r14
            r14 = r11
        L115:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L120
        L11d:
            r12 = r8
            goto L184
        L120:
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r13 = r9.f5075a
            java.lang.Class<com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r14 = com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.class
            java.lang.Object r13 = r13.responseFromException(r14, r12)
            goto L18e
        L12a:
            java.lang.String r10 = r9.f5076b
            r12.getMessage()
            if (r13 != 0) goto L154
            r0.L$0 = r9
            r0.L$1 = r2
            r0.L$2 = r15
            r0.L$3 = r14
            r0.L$4 = r12
            r0.label = r4
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r13 = r9.f5075a
            java.lang.Object r13 = r13.shouldRetryApiCall(r7, r0)
            if (r13 != r1) goto L146
            goto L176
        L146:
            r11 = r15
            r15 = r13
            r13 = r14
            r14 = r11
        L14a:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L153
            goto L11d
        L153:
            r15 = r14
        L154:
            r12.getClass()
            com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse r13 = r15.createBabyTokenApiResponse(r7)
            goto L18e
        L15c:
            java.lang.String r10 = r9.f5076b
            if (r13 != 0) goto L188
            r0.L$0 = r9
            r0.L$1 = r2
            r0.L$2 = r15
            r0.L$3 = r14
            r0.L$4 = r12
            r0.label = r5
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r13 = r9.f5075a
            int r10 = r12.f668a
            java.lang.Object r13 = r13.shouldRetryApiCall(r10, r0)
            if (r13 != r1) goto L177
        L176:
            return r1
        L177:
            r11 = r15
            r15 = r13
            r13 = r14
            r14 = r11
        L17b:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L187
            goto L11d
        L184:
            if (r13 == 0) goto Lc6
            goto L18e
        L187:
            r15 = r14
        L188:
            int r12 = r12.f668a
            com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse r13 = r15.createBabyTokenApiResponse(r12)
        L18e:
            return r13
    }

    public final android.content.Context getContext() {
            r0 = this;
            android.content.Context r0 = r0.context
            return r0
    }

    @Override // G7.b.a
    public <T> T responseFromException(java.lang.Class<T> r7, J7.a r8) {
            r6 = this;
            java.lang.String r6 = "cls"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "exception"
            kotlin.jvm.internal.l.g(r8, r6)
            r8.getMessage()
            java.lang.String r6 = r8.getMessage()
            r8 = 0
            if (r6 != 0) goto L15
            goto L81
        L15:
            gk.r r0 = p474x9.C6790d1.a.f83405a
            java.lang.Class<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1 = com.apple.android.music.mediaapi.repository.MediaApiResponse.class
            boolean r1 = r7.equals(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.responseFromException>"
            if (r1 == 0) goto L2b
            com.apple.android.music.mediaapi.repository.MediaApiResponse$Companion r7 = com.apple.android.music.mediaapi.repository.MediaApiResponse.Companion
            bk.c r7 = r7.serializer()
            kotlin.jvm.internal.l.e(r7, r2)
            goto L4e
        L2b:
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r1 = com.apple.android.music.mediaapi.models.MediaEntity.class
            boolean r1 = r7.equals(r1)
            if (r1 == 0) goto L3d
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r7 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r7 = r7.serializer()
            kotlin.jvm.internal.l.e(r7, r2)
            goto L4e
        L3d:
            java.lang.Class<com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r1 = com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.class
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L81
            com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse$Companion r7 = com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.Companion
            bk.c r7 = r7.serializer()
            kotlin.jvm.internal.l.e(r7, r2)
        L4e:
            gk.l r1 = r0.e(r6)     // Catch: java.lang.Exception -> L7c
            boolean r2 = r1 instanceof gk.y     // Catch: java.lang.Exception -> L7c
            if (r2 == 0) goto L76
            gk.y r2 = new gk.y     // Catch: java.lang.Exception -> L7c
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> L7c
            java.lang.String r3 = "responseCode"
            r4 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> L7c
            gk.B r4 = gk.m.b(r4)     // Catch: java.lang.Exception -> L7c
            kotlin.Pair r5 = new kotlin.Pair     // Catch: java.lang.Exception -> L7c
            r5.<init>(r3, r4)     // Catch: java.lang.Exception -> L7c
            java.util.Map r1 = p042bi.H.w(r1, r5)     // Catch: java.lang.Exception -> L7c
            r2.<init>(r1)     // Catch: java.lang.Exception -> L7c
            java.lang.Object r6 = r0.a(r7, r2)     // Catch: java.lang.Exception -> L7c
            goto L7a
        L76:
            java.lang.Object r6 = r0.b(r7, r6)     // Catch: java.lang.Exception -> L7c
        L7a:
            r8 = r6
            goto L81
        L7c:
            java.lang.Object r6 = r0.b(r7, r6)     // Catch: java.lang.Exception -> L81
            goto L7a
        L81:
            return r8
    }

    @Override // G7.b.a
    public java.lang.Object shouldRetryApiCall(int r2, kotlin.coroutines.Continuation<? super java.lang.Boolean> r3) {
            r1 = this;
            r1 = 401(0x191, float:5.62E-43)
            r3 = 1
            if (r2 == r1) goto Lf
            r1 = 403(0x193, float:5.65E-43)
            r0 = 0
            if (r2 == r1) goto Le
            r1 = 503(0x1f7, float:7.05E-43)
            if (r2 == r1) goto Lf
        Le:
            r3 = r0
        Lf:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            return r1
    }
}
