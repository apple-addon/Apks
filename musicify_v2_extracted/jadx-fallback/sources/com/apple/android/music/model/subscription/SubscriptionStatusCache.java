package com.apple.android.music.model.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;", "", "<init>", "()V", "Llb/b;", "storeApi", "Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;", "source", "", "forceServerRefresh", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getSubscriptionStatusInternal", "(Llb/b;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchFromServer", "(Llb/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "resetCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSubscriptionStatus", "(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "", "DEFAULT_REFRESH_INTERVAL", "I", "cachedStatus", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "", "lastCheckTimeSeconds", "J", "LZj/a;", "mutex", "LZj/a;", "getBAG_REFRESH_INTERVAL", "()I", "BAG_REFRESH_INTERVAL", "SubscriptionStatusSource", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubscriptionStatusCache {
    public static final int $stable = 0;
    private static final int DEFAULT_REFRESH_INTERVAL = 86400;
    public static final com.apple.android.music.model.subscription.SubscriptionStatusCache INSTANCE = null;
    private static final java.lang.String TAG = "SubscriptionStatusCache";
    private static com.apple.android.music.storeapi.model.responses.SubscriptionStatus cachedStatus;
    private static long lastCheckTimeSeconds;
    private static final Zj.a mutex = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;", "", "<init>", "(Ljava/lang/String;I)V", "SUBSCRIPTION_STATUS_FROM_CACHE", "SUBSCRIPTION_STATUS_FROM_SERVER", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum SubscriptionStatusSource extends java.lang.Enum<com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource[] $VALUES = null;
        public static final com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource SUBSCRIPTION_STATUS_FROM_CACHE = null;
        public static final com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource SUBSCRIPTION_STATUS_FROM_SERVER = null;

        private static final /* synthetic */ com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource[] $values() {
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r0 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r1 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_SERVER
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource[] r0 = new com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r0 = new com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource
                java.lang.String r1 = "SUBSCRIPTION_STATUS_FROM_CACHE"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE = r0
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r0 = new com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource
                java.lang.String r1 = "SUBSCRIPTION_STATUS_FROM_SERVER"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_SERVER = r0
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource[] r0 = $values()
                com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.$ENTRIES = r0
                return
        }

        private SubscriptionStatusSource(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource> getEntries() {
                hi.a r0 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.$ENTRIES
                return r0
        }

        public static com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource> r0 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r1 = (com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource) r1
                return r1
        }

        public static com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource[] values() {
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource[] r0 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource[] r0 = (com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource[] r0 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r1 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r1 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_SERVER     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.model.subscription.SubscriptionStatusCache.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.model.subscription.SubscriptionStatusCache$fetchFromServer$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.model.subscription.SubscriptionStatusCache", f = "SubscriptionStatusCache.kt", l = {122, 124}, m = "fetchFromServer")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.model.subscription.SubscriptionStatusCache this$0;

        public AnonymousClass1(com.apple.android.music.model.subscription.SubscriptionStatusCache r1, kotlin.coroutines.Continuation<? super com.apple.android.music.model.subscription.SubscriptionStatusCache.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.result = r3
                int r3 = r2.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.label = r3
                com.apple.android.music.model.subscription.SubscriptionStatusCache r3 = r2.this$0
                r0 = 0
                r1 = 0
                java.lang.Object r2 = com.apple.android.music.model.subscription.SubscriptionStatusCache.access$fetchFromServer(r3, r0, r1, r2)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.model.subscription.SubscriptionStatusCache$getSubscriptionStatusInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.model.subscription.SubscriptionStatusCache", f = "SubscriptionStatusCache.kt", l = {171, 69, 88, 101}, m = "getSubscriptionStatusInternal")
    public static final class C38281 extends p150gi.c {
        long J$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.model.subscription.SubscriptionStatusCache this$0;

        public C38281(com.apple.android.music.model.subscription.SubscriptionStatusCache r1, kotlin.coroutines.Continuation<? super com.apple.android.music.model.subscription.SubscriptionStatusCache.C38281> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.result = r3
                int r3 = r2.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.label = r3
                com.apple.android.music.model.subscription.SubscriptionStatusCache r3 = r2.this$0
                r0 = 0
                r1 = 0
                java.lang.Object r2 = com.apple.android.music.model.subscription.SubscriptionStatusCache.access$getSubscriptionStatusInternal(r3, r0, r0, r1, r2)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.model.subscription.SubscriptionStatusCache$resetCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.model.subscription.SubscriptionStatusCache", f = "SubscriptionStatusCache.kt", l = {171}, m = "resetCache")
    public static final class C38291 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.model.subscription.SubscriptionStatusCache this$0;

        public C38291(com.apple.android.music.model.subscription.SubscriptionStatusCache r1, kotlin.coroutines.Continuation<? super com.apple.android.music.model.subscription.SubscriptionStatusCache.C38291> r2) {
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
                com.apple.android.music.model.subscription.SubscriptionStatusCache r2 = r1.this$0
                java.lang.Object r1 = r2.resetCache(r1)
                return r1
        }
    }

    static {
            com.apple.android.music.model.subscription.SubscriptionStatusCache r0 = new com.apple.android.music.model.subscription.SubscriptionStatusCache
            r0.<init>()
            com.apple.android.music.model.subscription.SubscriptionStatusCache.INSTANCE = r0
            Zj.c r0 = Zj.d.a()
            com.apple.android.music.model.subscription.SubscriptionStatusCache.mutex = r0
            r0 = 8
            com.apple.android.music.model.subscription.SubscriptionStatusCache.$stable = r0
            return
    }

    private SubscriptionStatusCache() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.Object access$fetchFromServer(com.apple.android.music.model.subscription.SubscriptionStatusCache r0, p243lb.b r1, boolean r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.fetchFromServer(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getSubscriptionStatusInternal(com.apple.android.music.model.subscription.SubscriptionStatusCache r0, p243lb.b r1, com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource r2, boolean r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = r0.getSubscriptionStatusInternal(r1, r2, r3, r4)
            return r0
    }

    private final java.lang.Object fetchFromServer(p243lb.b r5, boolean r6, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.SubscriptionStatus> r7) {
            r4 = this;
            boolean r5 = r7 instanceof com.apple.android.music.model.subscription.SubscriptionStatusCache.AnonymousClass1
            if (r5 == 0) goto L13
            r5 = r7
            com.apple.android.music.model.subscription.SubscriptionStatusCache$fetchFromServer$1 r5 = (com.apple.android.music.model.subscription.SubscriptionStatusCache.AnonymousClass1) r5
            int r0 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r5.label = r0
            goto L18
        L13:
            com.apple.android.music.model.subscription.SubscriptionStatusCache$fetchFromServer$1 r5 = new com.apple.android.music.model.subscription.SubscriptionStatusCache$fetchFromServer$1
            r5.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r5.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r5.label
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L39
            if (r0 == r3) goto L35
            if (r0 != r1) goto L2d
            p020ai.r.b(r4)     // Catch: java.lang.Exception -> L2b
            goto L5d
        L2b:
            r4 = move-exception
            goto L60
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r4)     // Catch: java.lang.Exception -> L2b
            goto L4c
        L39:
            p020ai.r.b(r4)
            if (r6 == 0) goto L4f
            r5.label = r3     // Catch: java.lang.Exception -> L2b
            zb.n r4 = new zb.n     // Catch: java.lang.Exception -> L2b
            r4.<init>(r3, r2)     // Catch: java.lang.Exception -> L2b
            java.lang.Object r4 = Pb.e.b(r4, r5)     // Catch: java.lang.Exception -> L2b
            if (r4 != r7) goto L4c
            goto L5c
        L4c:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r4 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r4     // Catch: java.lang.Exception -> L2b
            return r4
        L4f:
            r5.label = r1     // Catch: java.lang.Exception -> L2b
            zb.m r4 = new zb.m     // Catch: java.lang.Exception -> L2b
            r4.<init>(r3, r2)     // Catch: java.lang.Exception -> L2b
            java.lang.Object r4 = Pb.e.b(r4, r5)     // Catch: java.lang.Exception -> L2b
            if (r4 != r7) goto L5d
        L5c:
            return r7
        L5d:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r4 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r4     // Catch: java.lang.Exception -> L2b
            return r4
        L60:
            r4.getMessage()
            return r2
    }

    private final int getBAG_REFRESH_INTERVAL() {
            r0 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto Lb
            int r0 = r0.getSubscriptionStatusRefreshIntervalInSeconds()
            return r0
        Lb:
            r0 = 86400(0x15180, float:1.21072E-40)
            return r0
    }

    public static /* synthetic */ java.lang.Object getSubscriptionStatus$default(com.apple.android.music.model.subscription.SubscriptionStatusCache r0, com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource r1, boolean r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r1 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r2 = 0
        Lb:
            java.lang.Object r0 = r0.getSubscriptionStatus(r1, r2, r3)
            return r0
    }

    private final java.lang.Object getSubscriptionStatusInternal(p243lb.b r12, com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource r13, boolean r14, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.SubscriptionStatus> r15) {
            r11 = this;
            boolean r0 = r15 instanceof com.apple.android.music.model.subscription.SubscriptionStatusCache.C38281
            if (r0 == 0) goto L13
            r0 = r15
            com.apple.android.music.model.subscription.SubscriptionStatusCache$getSubscriptionStatusInternal$1 r0 = (com.apple.android.music.model.subscription.SubscriptionStatusCache.C38281) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.model.subscription.SubscriptionStatusCache$getSubscriptionStatusInternal$1 r0 = new com.apple.android.music.model.subscription.SubscriptionStatusCache$getSubscriptionStatusInternal$1
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r11 = r0.result
            fi.a r15 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L6c
            if (r1 == r5) goto L58
            if (r1 == r4) goto L4e
            if (r1 == r3) goto L43
            if (r1 != r2) goto L3b
            long r12 = r0.J$0
            java.lang.Object r14 = r0.L$0
            Zj.a r14 = (Zj.a) r14
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L38
            goto Lde
        L38:
            r11 = move-exception
            goto L12b
        L3b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L43:
            long r12 = r0.J$0
            java.lang.Object r14 = r0.L$0
            Zj.a r14 = (Zj.a) r14
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L38
            goto L116
        L4e:
            long r12 = r0.J$0
            java.lang.Object r14 = r0.L$0
            Zj.a r14 = (Zj.a) r14
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L38
            goto La9
        L58:
            boolean r14 = r0.Z$0
            java.lang.Object r12 = r0.L$2
            Zj.a r12 = (Zj.a) r12
            java.lang.Object r13 = r0.L$1
            com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r13 = (com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource) r13
            java.lang.Object r1 = r0.L$0
            lb.b r1 = (p243lb.b) r1
            p020ai.r.b(r11)
            r11 = r12
            r12 = r1
            goto L83
        L6c:
            p020ai.r.b(r11)
            Zj.a r11 = com.apple.android.music.model.subscription.SubscriptionStatusCache.mutex
            r0.L$0 = r12
            r0.L$1 = r13
            r0.L$2 = r11
            r0.Z$0 = r14
            r0.label = r5
            java.lang.Object r1 = r11.a(r0)
            if (r1 != r15) goto L83
            goto L112
        L83:
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb7
            r1 = 1000(0x3e8, float:1.401E-42)
            long r9 = (long) r1     // Catch: java.lang.Throwable -> Lb7
            long r7 = r7 / r9
            java.util.Objects.toString(r13)     // Catch: java.lang.Throwable -> Lb7
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r1 = com.apple.android.music.model.subscription.SubscriptionStatusCache.cachedStatus     // Catch: java.lang.Throwable -> Lb7
            if (r1 != 0) goto Lbc
            com.apple.android.music.model.subscription.SubscriptionStatusCache r13 = com.apple.android.music.model.subscription.SubscriptionStatusCache.INSTANCE     // Catch: java.lang.Throwable -> Lb7
            r0.L$0 = r11     // Catch: java.lang.Throwable -> Lb7
            r0.L$1 = r6     // Catch: java.lang.Throwable -> Lb7
            r0.L$2 = r6     // Catch: java.lang.Throwable -> Lb7
            r0.J$0 = r7     // Catch: java.lang.Throwable -> Lb7
            r0.label = r4     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r12 = r13.fetchFromServer(r12, r14, r0)     // Catch: java.lang.Throwable -> Lb7
            if (r12 != r15) goto La6
            goto L112
        La6:
            r14 = r11
            r11 = r12
            r12 = r7
        La9:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r11 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r11     // Catch: java.lang.Throwable -> L38
            if (r11 == 0) goto Lb2
            com.apple.android.music.model.subscription.SubscriptionStatusCache.cachedStatus = r11     // Catch: java.lang.Throwable -> L38
            com.apple.android.music.model.subscription.SubscriptionStatusCache.lastCheckTimeSeconds = r12     // Catch: java.lang.Throwable -> L38
            goto Lb3
        Lb2:
            r11 = r6
        Lb3:
            r14.b(r6)
            return r11
        Lb7:
            r12 = move-exception
            r14 = r11
            r11 = r12
            goto L12b
        Lbc:
            int[] r1 = com.apple.android.music.model.subscription.SubscriptionStatusCache.WhenMappings.$EnumSwitchMapping$0     // Catch: java.lang.Throwable -> Lb7
            int r13 = r13.ordinal()     // Catch: java.lang.Throwable -> Lb7
            r13 = r1[r13]     // Catch: java.lang.Throwable -> Lb7
            if (r13 == r5) goto Lf3
            if (r13 != r4) goto Led
            com.apple.android.music.model.subscription.SubscriptionStatusCache r13 = com.apple.android.music.model.subscription.SubscriptionStatusCache.INSTANCE     // Catch: java.lang.Throwable -> Lb7
            r0.L$0 = r11     // Catch: java.lang.Throwable -> Lb7
            r0.L$1 = r6     // Catch: java.lang.Throwable -> Lb7
            r0.L$2 = r6     // Catch: java.lang.Throwable -> Lb7
            r0.J$0 = r7     // Catch: java.lang.Throwable -> Lb7
            r0.label = r2     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r12 = r13.fetchFromServer(r12, r14, r0)     // Catch: java.lang.Throwable -> Lb7
            if (r12 != r15) goto Ldb
            goto L112
        Ldb:
            r14 = r11
            r11 = r12
            r12 = r7
        Lde:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r11 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r11     // Catch: java.lang.Throwable -> L38
            if (r11 == 0) goto Le7
            com.apple.android.music.model.subscription.SubscriptionStatusCache.cachedStatus = r11     // Catch: java.lang.Throwable -> L38
            com.apple.android.music.model.subscription.SubscriptionStatusCache.lastCheckTimeSeconds = r12     // Catch: java.lang.Throwable -> L38
            goto Le9
        Le7:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r11 = com.apple.android.music.model.subscription.SubscriptionStatusCache.cachedStatus     // Catch: java.lang.Throwable -> L38
        Le9:
            r14.b(r6)
            return r11
        Led:
            ai.n r12 = new ai.n     // Catch: java.lang.Throwable -> Lb7
            r12.<init>()     // Catch: java.lang.Throwable -> Lb7
            throw r12     // Catch: java.lang.Throwable -> Lb7
        Lf3:
            long r1 = com.apple.android.music.model.subscription.SubscriptionStatusCache.lastCheckTimeSeconds     // Catch: java.lang.Throwable -> Lb7
            long r1 = r7 - r1
            com.apple.android.music.model.subscription.SubscriptionStatusCache r13 = com.apple.android.music.model.subscription.SubscriptionStatusCache.INSTANCE     // Catch: java.lang.Throwable -> Lb7
            int r4 = r13.getBAG_REFRESH_INTERVAL()     // Catch: java.lang.Throwable -> Lb7
            long r4 = (long) r4     // Catch: java.lang.Throwable -> Lb7
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 < 0) goto L125
            r0.L$0 = r11     // Catch: java.lang.Throwable -> Lb7
            r0.L$1 = r6     // Catch: java.lang.Throwable -> Lb7
            r0.L$2 = r6     // Catch: java.lang.Throwable -> Lb7
            r0.J$0 = r7     // Catch: java.lang.Throwable -> Lb7
            r0.label = r3     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r12 = r13.fetchFromServer(r12, r14, r0)     // Catch: java.lang.Throwable -> Lb7
            if (r12 != r15) goto L113
        L112:
            return r15
        L113:
            r14 = r11
            r11 = r12
            r12 = r7
        L116:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r11 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r11     // Catch: java.lang.Throwable -> L38
            if (r11 == 0) goto L11f
            com.apple.android.music.model.subscription.SubscriptionStatusCache.cachedStatus = r11     // Catch: java.lang.Throwable -> L38
            com.apple.android.music.model.subscription.SubscriptionStatusCache.lastCheckTimeSeconds = r12     // Catch: java.lang.Throwable -> L38
            goto L121
        L11f:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r11 = com.apple.android.music.model.subscription.SubscriptionStatusCache.cachedStatus     // Catch: java.lang.Throwable -> L38
        L121:
            r14.b(r6)
            return r11
        L125:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r12 = com.apple.android.music.model.subscription.SubscriptionStatusCache.cachedStatus     // Catch: java.lang.Throwable -> Lb7
            r11.b(r6)
            return r12
        L12b:
            r14.b(r6)
            throw r11
    }

    public static /* synthetic */ java.lang.Object getSubscriptionStatusInternal$default(com.apple.android.music.model.subscription.SubscriptionStatusCache r0, p243lb.b r1, com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource r2, boolean r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L6
            com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r2 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r3 = 0
        Lb:
            java.lang.Object r0 = r0.getSubscriptionStatusInternal(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.Object getSubscriptionStatus(com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource r2, boolean r3, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.SubscriptionStatus> r4) {
            r1 = this;
            lb.b r0 = D1.v.e()
            java.lang.Object r1 = r1.getSubscriptionStatusInternal(r0, r2, r3, r4)
            return r1
    }

    public final java.lang.Object resetCache(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.model.subscription.SubscriptionStatusCache.C38291
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.model.subscription.SubscriptionStatusCache$resetCache$1 r0 = (com.apple.android.music.model.subscription.SubscriptionStatusCache.C38291) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.model.subscription.SubscriptionStatusCache$resetCache$1 r0 = new com.apple.android.music.model.subscription.SubscriptionStatusCache$resetCache$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            java.lang.Object r5 = r0.L$0
            Zj.a r5 = (Zj.a) r5
            p020ai.r.b(r4)
            goto L44
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r4)
            Zj.a r4 = com.apple.android.music.model.subscription.SubscriptionStatusCache.mutex
            r0.L$0 = r4
            r0.label = r2
            java.lang.Object r0 = r4.a(r0)
            if (r0 != r5) goto L43
            return r5
        L43:
            r5 = r4
        L44:
            r4 = 0
            com.apple.android.music.model.subscription.SubscriptionStatusCache.cachedStatus = r4     // Catch: java.lang.Throwable -> L51
            r0 = 0
            com.apple.android.music.model.subscription.SubscriptionStatusCache.lastCheckTimeSeconds = r0     // Catch: java.lang.Throwable -> L51
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L51
            r5.b(r4)
            return r0
        L51:
            r0 = move-exception
            r5.b(r4)
            throw r0
    }
}
