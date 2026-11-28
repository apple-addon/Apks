package com.apple.mediaservices.amskit.purchase;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000bJ.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0002\u0010\u000fJ.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0002\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applePurchase", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playStorePurchase", "Options", "Result", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidPurchaseTask {
    public static final com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;", "", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "handler", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "buyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "externalStoreDetail", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "activity", "Landroid/app/Activity;", "<init>", "(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Landroid/app/Activity;)V", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getHandler", "()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "getBuyParams", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getExternalStoreDetail", "()Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "getActivity", "()Landroid/app/Activity;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        private final com.apple.mediaservices.amskit.accounts.MediaAccount account;
        private final android.app.Activity activity;
        private final com.apple.mediaservices.amskit.bag.BagService bagService;
        private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap buyParams;
        private final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail externalStoreDetail;
        private final com.apple.mediaservices.amskit.network.FinanceRequestHandler handler;

        public Options(com.apple.mediaservices.amskit.bag.BagService r2, com.apple.mediaservices.amskit.accounts.MediaAccount r3, com.apple.mediaservices.amskit.network.FinanceRequestHandler r4, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r6, android.app.Activity r7) {
                r1 = this;
                java.lang.String r0 = "bagService"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "handler"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.bagService = r2
                r1.account = r3
                r1.handler = r4
                r1.buyParams = r5
                r1.externalStoreDetail = r6
                r1.activity = r7
                return
        }

        public /* synthetic */ Options(com.apple.mediaservices.amskit.bag.BagService r2, com.apple.mediaservices.amskit.accounts.MediaAccount r3, com.apple.mediaservices.amskit.network.FinanceRequestHandler r4, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r6, android.app.Activity r7, int r8, kotlin.jvm.internal.C5263g r9) {
                r1 = this;
                r9 = r8 & 8
                r0 = 0
                if (r9 == 0) goto L6
                r5 = r0
            L6:
                r9 = r8 & 16
                if (r9 == 0) goto Lb
                r6 = r0
            Lb:
                r8 = r8 & 32
                if (r8 == 0) goto L10
                r7 = r0
            L10:
                r1.<init>(r2, r3, r4, r5, r6, r7)
                return
        }

        public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
                r0 = this;
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.account
                return r0
        }

        public final android.app.Activity getActivity() {
                r0 = this;
                android.app.Activity r0 = r0.activity
                return r0
        }

        public final com.apple.mediaservices.amskit.bag.BagService getBagService() {
                r0 = this;
                com.apple.mediaservices.amskit.bag.BagService r0 = r0.bagService
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getBuyParams() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.buyParams
                return r0
        }

        public final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail getExternalStoreDetail() {
                r0 = this;
                com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r0 = r0.externalStoreDetail
                return r0
        }

        public final com.apple.mediaservices.amskit.network.FinanceRequestHandler getHandler() {
                r0 = this;
                com.apple.mediaservices.amskit.network.FinanceRequestHandler r0 = r0.handler
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;", "", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "<init>", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        private final com.apple.mediaservices.amskit.accounts.MediaAccount account;

        public Result(com.apple.mediaservices.amskit.accounts.MediaAccount r1) {
                r0 = this;
                r0.<init>()
                r0.account = r1
                return
        }

        public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
                r0 = this;
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.account
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.BillingMode[] r0 = com.apple.mediaservices.amskit.BillingMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.BillingMode r1 = com.apple.mediaservices.amskit.BillingMode.Apple     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.BillingMode r1 = com.apple.mediaservices.amskit.BillingMode.PlayStore     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.BillingMode r1 = com.apple.mediaservices.amskit.BillingMode.None     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$applePurchase$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask", f = "AndroidPurchaseTask.kt", l = {114}, m = "applePurchase")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.access$applePurchase(r2, r0, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$playStorePurchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask", f = "AndroidPurchaseTask.kt", l = {154, 160}, m = "playStorePurchase")
    public static final class C42471 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask this$0;

        public C42471(com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.C42471> r2) {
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
                com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.access$playStorePurchase(r2, r0, r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask r0 = new com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask
            r0.<init>()
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.INSTANCE = r0
            return
    }

    private AndroidPurchaseTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Result a(com.apple.mediaservices.amskit.accounts.MediaAccount r0) {
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Result r0 = playStorePurchase$lambda$5$lambda$4(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$applePurchase(com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask r0, com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Options r2, com.apple.mediaservices.amskit.accounts.MediaAccount r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = r0.applePurchase(r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$playStorePurchase(com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask r0, com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Options r2, com.apple.mediaservices.amskit.accounts.MediaAccount r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = r0.playStorePurchase(r1, r2, r3, r4)
            return r0
    }

    private final java.lang.Object applePurchase(com.apple.mediaservices.amskit.AMSKit r9, com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Options r10, com.apple.mediaservices.amskit.accounts.MediaAccount r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Result>> r12) {
            r8 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$applePurchase$1 r0 = (com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$applePurchase$1 r0 = new com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$applePurchase$1
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r12 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r8)     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            goto L75
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L2f:
            p020ai.r.b(r8)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8 = r10.getBuyParams()
            if (r8 != 0) goto L4e
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r1 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.ValueMissing
            r6 = 28
            r7 = 0
            java.lang.String r2 = "An Apple purchase requires buyParams, but none were provided"
            r3 = 0
            r4 = 0
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.failure(r0)
            return r8
        L4e:
            com.apple.mediaservices.amskit.purchase.PurchaseTask$Options$Companion r1 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Options.Companion     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.bag.BagService r1 = r10.getBagService()     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.purchase.FinancePurchaseHandler r3 = new com.apple.mediaservices.amskit.purchase.FinancePurchaseHandler     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r10 = r10.getHandler()     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            r3.<init>(r10)     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder$Companion r10 = com.apple.mediaservices.amskit.purchase.PurchaseTask.OptionsBuilder.Companion     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder r8 = r10.invoke(r9, r8, r1, r3)     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            r8.setAccount(r11)     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.purchase.PurchaseTask$Options r8 = r8.build()     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.purchase.PurchaseTask r10 = com.apple.mediaservices.amskit.purchase.PurchaseTask.INSTANCE     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            r0.label = r2     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            java.lang.Object r8 = r10.perform(r9, r8, r0)     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            if (r8 != r12) goto L75
            return r12
        L75:
            com.apple.mediaservices.amskit.bindings.Expected r8 = (com.apple.mediaservices.amskit.bindings.Expected) r8     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            Bc.a r9 = new Bc.a     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            r10 = 6
            r9.<init>(r10)     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.bindings.Expected r8 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r8, r9)     // Catch: com.apple.mediaservices.amskit.AMSException -> L82
            return r8
        L82:
            r0 = move-exception
            r8 = r0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r8 = r9.failure(r8)
            return r8
    }

    private static final com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Result applePurchase$lambda$2(com.apple.mediaservices.amskit.purchase.PurchaseTaskResult r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Result r1 = new com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Result
            r0 = 0
            r1.<init>(r0)
            return r1
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Result b(com.apple.mediaservices.amskit.purchase.PurchaseTaskResult r0) {
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Result r0 = applePurchase$lambda$2(r0)
            return r0
    }

    private final java.lang.Object playStorePurchase(com.apple.mediaservices.amskit.AMSKit r17, com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Options r18, com.apple.mediaservices.amskit.accounts.MediaAccount r19, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Result>> r20) {
            r16 = this;
            r0 = r20
            boolean r1 = r0 instanceof com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.C42471
            if (r1 == 0) goto L16
            r1 = r0
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$playStorePurchase$1 r1 = (com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.C42471) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r11 = r1
            goto L1e
        L16:
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$playStorePurchase$1 r1 = new com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$playStorePurchase$1
            r2 = r16
            r1.<init>(r2, r0)
            goto L14
        L1e:
            java.lang.Object r0 = r11.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r11.label
            r9 = 2
            r3 = 1
            r14 = 0
            if (r2 == 0) goto L60
            if (r2 == r3) goto L41
            if (r2 != r9) goto L39
            java.lang.Object r1 = r11.L$0
            java.lang.AutoCloseable r1 = (java.lang.AutoCloseable) r1
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> L36
            goto L139
        L36:
            r0 = move-exception
            goto L149
        L39:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r2 = r11.L$4
            android.app.Activity r2 = (android.app.Activity) r2
            java.lang.Object r3 = r11.L$3
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r3 = (com.apple.mediaservices.amskit.purchase.ExternalStoreDetail) r3
            java.lang.Object r4 = r11.L$2
            com.apple.mediaservices.amskit.accounts.MediaAccount r4 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r4
            java.lang.Object r5 = r11.L$1
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Options r5 = (com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Options) r5
            java.lang.Object r6 = r11.L$0
            com.apple.mediaservices.amskit.AMSKit r6 = (com.apple.mediaservices.amskit.AMSKit) r6
            p020ai.r.b(r0)
            r12 = r3
            r3 = r2
            r2 = r12
            r13 = r5
            r12 = r6
            r5 = r4
            goto Lf5
        L60:
            p020ai.r.b(r0)
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r0 = r18.getExternalStoreDetail()
            if (r0 != 0) goto L7f
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r2 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.ValueMissing
            r7 = 28
            r8 = 0
            java.lang.String r3 = "A Play Store purchase requires an externalStoreDetail, but none was provided"
            r4 = 0
            r5 = 0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r1)
            return r0
        L7f:
            java.lang.String r2 = r0.getPartner()
            java.lang.String r4 = "EXTERNAL_STORE_PARTNER_GOOGLE_PLAY"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 != 0) goto Lb1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r3 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.NotSupported
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Play Store billing can't buy an offer sold by partner "
            r4.<init>(r5)
            java.lang.String r0 = r0.getPartner()
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r8 = 28
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r2)
            return r0
        Lb1:
            android.app.Activity r10 = r18.getActivity()
            if (r10 != 0) goto Lcd
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r2 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.InvalidArgument
            r7 = 28
            r8 = 0
            java.lang.String r3 = "A Play Store purchase requires an Activity, but none was provided"
            r4 = 0
            r5 = 0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r1)
            return r0
        Lcd:
            com.apple.mediaservices.amskit.bag.BagService r2 = r18.getBagService()
            r12 = r17
            r11.L$0 = r12
            r13 = r18
            r11.L$1 = r13
            r15 = r19
            r11.L$2 = r15
            r11.L$3 = r0
            r11.L$4 = r10
            r11.label = r3
            r7 = 7
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = r11
            java.lang.Object r2 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r2, r3, r4, r5, r6, r7, r8)
            if (r2 != r1) goto Lf0
            goto L137
        Lf0:
            r3 = r2
            r2 = r0
            r0 = r3
            r3 = r10
            r5 = r15
        Lf5:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
            boolean r4 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r4 == 0) goto L154
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
            java.lang.Object r0 = r0.getValue()
            r4 = r0
            com.apple.mediaservices.amskit.bag.Bag r4 = (com.apple.mediaservices.amskit.bag.Bag) r4
            r0 = r2
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r2 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask
            android.content.Context r6 = r3.getApplicationContext()
            java.lang.String r7 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            r2.<init>(r12, r6)
            java.lang.String r6 = r0.m311getSkuIdXDnIXWU()     // Catch: java.lang.Throwable -> L14c
            java.lang.String r7 = r0.m310getOfferIdT_o1NVU()     // Catch: java.lang.Throwable -> L14c
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r0 = r13.getHandler()     // Catch: java.lang.Throwable -> L14c
            r11.L$0 = r2     // Catch: java.lang.Throwable -> L14c
            r11.L$1 = r14     // Catch: java.lang.Throwable -> L14c
            r11.L$2 = r14     // Catch: java.lang.Throwable -> L14c
            r11.L$3 = r14     // Catch: java.lang.Throwable -> L14c
            r11.L$4 = r14     // Catch: java.lang.Throwable -> L14c
            r11.label = r9     // Catch: java.lang.Throwable -> L14c
            r8 = 0
            r10 = 0
            r12 = 160(0xa0, float:2.24E-43)
            r13 = 0
            r9 = r0
            java.lang.Object r0 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.m314purchaseDFOHRDs$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L14c
            if (r0 != r1) goto L138
        L137:
            return r1
        L138:
            r1 = r2
        L139:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0     // Catch: java.lang.Throwable -> L36
            Sb.O4 r2 = new Sb.O4     // Catch: java.lang.Throwable -> L36
            r3 = 4
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L36
            com.apple.mediaservices.amskit.bindings.Expected r0 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r0, r2)     // Catch: java.lang.Throwable -> L36
            N5.b0.b(r1, r14)
            return r0
        L149:
            r2 = r1
        L14a:
            r1 = r0
            goto L14e
        L14c:
            r0 = move-exception
            goto L14a
        L14e:
            throw r1     // Catch: java.lang.Throwable -> L14f
        L14f:
            r0 = move-exception
            N5.b0.b(r2, r1)
            throw r0
        L154:
            boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L165
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
            com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r0)
            return r0
        L165:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    private static final com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Result playStorePurchase$lambda$5$lambda$4(com.apple.mediaservices.amskit.accounts.MediaAccount r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Result r0 = new com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Result
            r0.<init>(r1)
            return r0
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r11, com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Options r12, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Result>> r13) {
            r10 = this;
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r12.getAccount()
            if (r0 == 0) goto Ld
            boolean r1 = r0.getIsLocal()
            if (r1 != 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            com.apple.mediaservices.amskit.AndroidOptions r1 = r11.getAndroidOptions$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.BillingMode r1 = r1.getBillingMode()
            int[] r2 = com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.WhenMappings.$EnumSwitchMapping$0
            int r3 = r1.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto L59
            r3 = 2
            if (r2 == r3) goto L54
            r10 = 3
            if (r2 != r10) goto L4e
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSErrorCode$Purchase r3 = com.apple.mediaservices.amskit.AMSErrorCode.Purchase.PurchaseFailed
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Purchases are unavailable because AMSKit was created with "
            r11.<init>(r12)
            r11.append(r1)
            java.lang.String r12 = " billing mode"
            r11.append(r12)
            java.lang.String r4 = r11.toString()
            r8 = 28
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            com.apple.mediaservices.amskit.bindings.Expected r10 = r10.failure(r2)
            return r10
        L4e:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
        L54:
            java.lang.Object r10 = r10.playStorePurchase(r11, r12, r0, r13)
            return r10
        L59:
            java.lang.Object r10 = r10.applePurchase(r11, r12, r0, r13)
            return r10
    }
}
