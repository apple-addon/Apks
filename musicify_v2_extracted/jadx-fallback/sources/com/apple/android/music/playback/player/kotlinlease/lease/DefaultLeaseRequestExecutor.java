package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0002\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "<init>", "()V", "execute", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "itemId", "", "action", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;", "playbackQueryParams", "", "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopSubscriptionLease", "", "getSubscriptionStatus", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultLeaseRequestExecutor implements com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor {
    public static final com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.Companion Companion = null;
    private static final long SUBSCRIPTION_STATUS_TIMEOUT = 0;
    private static final java.lang.String TAG = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$Companion;", "", "<init>", "()V", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "LHj/a;", "SUBSCRIPTION_STATUS_TIMEOUT", "J", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor", f = "DefaultLeaseRequestExecutor.kt", l = {44}, m = "execute")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor this$0;

        public AnonymousClass1(com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.AnonymousClass1> r2) {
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
                com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.execute(r0, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor", f = "DefaultLeaseRequestExecutor.kt", l = {103}, m = "getSubscriptionStatus")
    public static final class C38561 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor this$0;

        public C38561(com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.C38561> r2) {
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
                com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor r2 = r1.this$0
                java.lang.Object r1 = r2.getSubscriptionStatus(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2", f = "DefaultLeaseRequestExecutor.kt", l = {104}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {
        int label;

        public AnonymousClass2(kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.AnonymousClass2> r2) {
                r1 = this;
                r0 = 2
                r1.<init>(r0, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2
                r0.<init>(r2)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r15)
                goto L24
            Ld:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L15:
                p020ai.r.b(r15)
                D1.v.e()
                r14.label = r2
                java.lang.Object r15 = Nb.d.a(r14)
                if (r15 != r0) goto L24
                return r0
            L24:
                com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus r15 = (com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus) r15
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils r14 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils.INSTANCE
                com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse
                java.lang.String r1 = r15.getSubKeyBag()
                r10 = 0
                r11 = 0
                r2 = 0
                r3 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r12 = 1022(0x3fe, float:1.432E-42)
                r13 = 0
                r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                r14.importKeyBagIfPresent(r0)
                java.lang.Integer r14 = r15.getStatusCode()
                return r14
        }
    }

    static {
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$Companion r0 = new com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.Companion = r0
            java.lang.String r0 = "DefaultLeaseRequestExecutor"
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.TAG = r0
            int r0 = Hj.a.f6551d
            r0 = 10000(0x2710, float:1.4013E-41)
            Hj.c r1 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.u(r0, r1)
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.SUBSCRIPTION_STATUS_TIMEOUT = r0
            return
    }

    public DefaultLeaseRequestExecutor() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor
    public java.lang.Object execute(java.lang.Long r25, com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r26, java.lang.String r27, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse> r28) {
            r24 = this;
            r0 = r26
            r1 = r28
            boolean r2 = r1 instanceof com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.AnonymousClass1
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$execute$1 r2 = (com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1e
        L17:
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$execute$1 r2 = new com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$execute$1
            r3 = r24
            r2.<init>(r3, r1)
        L1e:
            java.lang.Object r1 = r2.result
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.label
            java.lang.String r5 = ", message: "
            java.lang.String r6 = "statusCode: "
            r7 = -2
            r8 = 1
            if (r4 == 0) goto L44
            if (r4 != r8) goto L3c
            java.lang.Object r0 = r2.L$0
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r0 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction) r0
            p020ai.r.b(r1)     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            goto L60
        L36:
            r0 = move-exception
            goto Lf3
        L39:
            r0 = move-exception
            goto L134
        L3c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L44:
            p020ai.r.b(r1)
            java.util.Objects.toString(r0)
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils r1 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils.INSTANCE     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            r4 = r25
            tb.c r1 = r1.createRequestOperation(r4, r0)     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            r2.L$0 = r0     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            r2.label = r8     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            r1.getClass()     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            java.lang.Object r1 = p400tb.c.a(r1, r2)     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            if (r1 != r3) goto L60
            return r3
        L60:
            tb.f r1 = (p400tb.f) r1     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            H1.n.i(r1)     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r9 = com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponseExtensionKt.toLeasePlaybackResponse(r1)     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            if (r9 != 0) goto L8f
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r10 = new com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r0 = com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory.STATUS     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r1 = new com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            java.lang.String r2 = "Failed to parse lease response"
            r1.<init>(r7, r0, r2)     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            r19 = 0
            r21 = 0
            r22 = 767(0x2ff, float:1.075E-42)
            r23 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = r1
            r10.<init>(r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23)     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            return r10
        L8f:
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r1 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.Renew     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            if (r0 != r1) goto L94
            goto L95
        L94:
            r8 = 0
        L95:
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils.importSubKeyBagIfPresent(r9, r8)     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            java.lang.Integer r0 = r9.getFailureType()     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            if (r0 == 0) goto Lae
            int r0 = r0.intValue()     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r1 = new com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r2 = com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory.STATUS     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            java.lang.String r3 = ""
            r1.<init>(r0, r2, r3)     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
        Lab:
            r19 = r1
            goto Lb0
        Lae:
            r1 = 0
            goto Lab
        Lb0:
            if (r19 != 0) goto Lb3
            return r9
        Lb3:
            r18 = 0
            r20 = 0
            r21 = 767(0x2ff, float:1.075E-42)
            r22 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r0 = com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse.copy$default(r9, r10, r11, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22)     // Catch: R8.b -> L36 p400tb.g -> L39 java.lang.Exception -> Lca
            return r0
        Lca:
            r0 = move-exception
            r0.getMessage()
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r11 = new com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition
            java.lang.String r0 = r0.getMessage()
            if (r0 != 0) goto Ld8
            java.lang.String r0 = "Unknown error"
        Ld8:
            r4 = r0
            r2 = 0
            r3 = 0
            r5 = 2
            r6 = 0
            r1 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r1 = new com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse
            r10 = 0
            r12 = 0
            r2 = 0
            r4 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r13 = 767(0x2ff, float:1.075E-42)
            r14 = 0
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            goto L17c
        Lf3:
            r0.getMessage()
            java.lang.String r1 = r0.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            java.lang.Integer r3 = r0.f16959b
            r2.append(r3)
            java.lang.String r3 = ", footHillError: "
            r2.append(r3)
            R8.a r0 = r0.f16958a
            r2.append(r0)
            r2.append(r5)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r1 = com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory.FAIRPLAY
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r12 = new com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition
            r2 = -3
            r12.<init>(r2, r1, r0)
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r2 = new com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse
            r11 = 0
            r13 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r14 = 767(0x2ff, float:1.075E-42)
            r15 = 0
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r2
            goto L17c
        L134:
            r0.getMessage()
            int r1 = r0.f76212a
            if (r1 != 0) goto L13c
            r7 = -1
        L13c:
            java.lang.String r2 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r6)
            r3.append(r1)
            r3.append(r5)
            r3.append(r2)
            java.lang.String r1 = ", body: "
            r3.append(r1)
            java.lang.String r0 = r0.f76214c
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r1 = com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory.STATUS
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r2 = new com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition
            r2.<init>(r7, r1, r0)
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r8 = new com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse
            r17 = 0
            r19 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r20 = 767(0x2ff, float:1.075E-42)
            r21 = 0
            r18 = r2
            r8.<init>(r9, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r1 = r8
        L17c:
            return r1
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor
    public java.lang.Object getSubscriptionStatus(kotlin.coroutines.Continuation<? super java.lang.Integer> r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.C38561
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.C38561) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$1 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L28 Nj.Q0 -> L4b
            goto L45
        L28:
            r6 = move-exception
            goto L48
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            p020ai.r.b(r6)
            long r4 = com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor.SUBSCRIPTION_STATUS_TIMEOUT     // Catch: java.lang.Exception -> L28 Nj.Q0 -> L4b
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2 r6 = new com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2     // Catch: java.lang.Exception -> L28 Nj.Q0 -> L4b
            r6.<init>(r3)     // Catch: java.lang.Exception -> L28 Nj.Q0 -> L4b
            r0.label = r2     // Catch: java.lang.Exception -> L28 Nj.Q0 -> L4b
            java.lang.Object r6 = Nj.S0.c(r4, r6, r0)     // Catch: java.lang.Exception -> L28 Nj.Q0 -> L4b
            if (r6 != r7) goto L45
            return r7
        L45:
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch: java.lang.Exception -> L28 Nj.Q0 -> L4b
            return r6
        L48:
            r6.getMessage()
        L4b:
            return r3
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor
    public void stopSubscriptionLease() {
            r1 = this;
            lb.b r1 = D1.v.e()
            lb.b$b r1 = r1.h()
            com.apple.android.music.foothill.impl.e r1 = r1.f64311b
            int r1 = r1.h()
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r0 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r1 = r0.FairPlayStopSubscriptionLease(r1)
            H1.a.n(r1)
            return
    }
}
