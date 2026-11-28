package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001OB!\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ^\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\f0\u001bH\u0083@¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020%0\u001e2\u0006\u0010$\u001a\u00020\u0015H\u0087@¢\u0006\u0004\b&\u0010'Jb\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0087@¢\u0006\u0004\b-\u0010.J`\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u0006\u0010*\u001a\u0002002\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0081@¢\u0006\u0004\b1\u00102J\u001c\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000204030\u001eH\u0087@¢\u0006\u0004\b5\u0010\u000eJ4\u00109\u001a\b\u0012\u0004\u0012\u0002080\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\f0\u001bH\u0087@¢\u0006\u0004\b9\u0010:J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\u0006\u0010/\u001a\u000204H\u0087@¢\u0006\u0004\b;\u0010<J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\u0006\u0010>\u001a\u00020=H\u0087@¢\u0006\u0004\b?\u0010'J\u0010\u0010A\u001a\u00020@H\u0086@¢\u0006\u0004\bA\u0010\u000eJ0\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010)H\u0087@¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010ER\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010FR.\u0010J\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020I\u0012\f\u0012\n\u0012\u0004\u0012\u000204\u0018\u0001030H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Landroid/content/Context;", "appContext", "Lcom/android/billingclient/api/a$a;", "billingClientBuilder", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;Lcom/android/billingclient/api/a$a;)V", "(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;)V", "", "requireBillingIsConnected", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/app/Activity;", "activity", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "externalStoreSKU", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "externalOfferTag", "", "prorationMode", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "configureHandler", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "runPurchase-nV0Vn4s", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILoi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runPurchase", "close", "()V", "sku", "Lcom/android/billingclient/api/e;", "getProductDetails-7I980sI", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductDetails", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "handler", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "authContext", "purchase-DFOHRDs", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purchase", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "purchase-DFOHRDs$AMSKit_fullRelease", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Ls6/k;", "queryPurchases", "Ls6/g$a;", "builder", "Ls6/i;", "showInAppMessages", "(Landroid/app/Activity;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acknowledgePendingPurchases", "(Ls6/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;", "purchaseToken", "acknowledgePendingPurchases-V6noIYI", "Ls6/e;", "getUserConfig", "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$RecoverPurchaseTokenResult;", "recoverPurchaseTokenAndAcknowledgePurchase", "(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Landroid/content/Context;", "LPj/h;", "Lkotlin/Pair;", "Lcom/android/billingclient/api/d;", "purchaseResults", "LPj/h;", "Lcom/android/billingclient/api/a;", "billingClient", "Lcom/android/billingclient/api/a;", "RecoverPurchaseTokenResult", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GooglePurchaseTask implements java.lang.AutoCloseable {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final android.content.Context appContext;
    private final com.android.billingclient.api.a billingClient;
    private final Pj.h<kotlin.Pair<com.android.billingclient.api.d, java.util.List<p377s6.C6267k>>> purchaseResults;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$RecoverPurchaseTokenResult;", "", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "didUpdateToken", "", "<init>", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Z)V", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getDidUpdateToken", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RecoverPurchaseTokenResult {
        private final com.apple.mediaservices.amskit.accounts.MediaAccount account;
        private final boolean didUpdateToken;

        public RecoverPurchaseTokenResult(com.apple.mediaservices.amskit.accounts.MediaAccount r2, boolean r3) {
                r1 = this;
                java.lang.String r0 = "account"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.account = r2
                r1.didUpdateToken = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.RecoverPurchaseTokenResult copy$default(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.RecoverPurchaseTokenResult r0, com.apple.mediaservices.amskit.accounts.MediaAccount r1, boolean r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                com.apple.mediaservices.amskit.accounts.MediaAccount r1 = r0.account
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                boolean r2 = r0.didUpdateToken
            Lc:
                com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$RecoverPurchaseTokenResult r0 = r0.copy(r1, r2)
                return r0
        }

        public final com.apple.mediaservices.amskit.accounts.MediaAccount component1() {
                r0 = this;
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.account
                return r0
        }

        public final boolean component2() {
                r0 = this;
                boolean r0 = r0.didUpdateToken
                return r0
        }

        public final com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.RecoverPurchaseTokenResult copy(com.apple.mediaservices.amskit.accounts.MediaAccount r1, boolean r2) {
                r0 = this;
                java.lang.String r0 = "account"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$RecoverPurchaseTokenResult r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$RecoverPurchaseTokenResult
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.RecoverPurchaseTokenResult
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$RecoverPurchaseTokenResult r5 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.RecoverPurchaseTokenResult) r5
                com.apple.mediaservices.amskit.accounts.MediaAccount r1 = r4.account
                com.apple.mediaservices.amskit.accounts.MediaAccount r3 = r5.account
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                boolean r4 = r4.didUpdateToken
                boolean r5 = r5.didUpdateToken
                if (r4 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
                r0 = this;
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.account
                return r0
        }

        public final boolean getDidUpdateToken() {
                r0 = this;
                boolean r0 = r0.didUpdateToken
                return r0
        }

        public int hashCode() {
                r1 = this;
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r1.account
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                boolean r1 = r1.didUpdateToken
                int r1 = java.lang.Boolean.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RecoverPurchaseTokenResult(account="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.accounts.MediaAccount r1 = r2.account
                r0.append(r1)
                java.lang.String r1 = ", didUpdateToken="
                r0.append(r1)
                boolean r2 = r2.didUpdateToken
                r1 = 41
                java.lang.String r2 = I8.a.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$acknowledgePendingPurchases$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {409, 584}, m = "acknowledgePendingPurchases-V6noIYI")
    public static final class AnonymousClass2 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask this$0;

        public AnonymousClass2(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.AnonymousClass2> r2) {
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
                com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.m316acknowledgePendingPurchasesV6noIYI(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$queryPurchases$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {353, 584}, m = "queryPurchases")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r2 = r1.this$0
                java.lang.Object r1 = r2.queryPurchases(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {447, 448, 461, 469, 493}, m = "recoverPurchaseTokenAndAcknowledgePurchase")
    public static final class C42501 extends p150gi.c {
        int I$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        java.lang.Object L$7;
        java.lang.Object L$8;
        java.lang.Object L$9;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask this$0;

        public C42501(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.C42501> r2) {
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
                com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.recoverPurchaseTokenAndAcknowledgePurchase(r0, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$requireBillingIsConnected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {582}, m = "requireBillingIsConnected")
    public static final class C42511 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask this$0;

        public C42511(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.C42511> r2) {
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
                com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r2 = r1.this$0
                java.lang.Object r1 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.access$requireBillingIsConnected(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {383, 387}, m = "showInAppMessages")
    public static final class C42521 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask this$0;

        public C42521(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.C42521> r2) {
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
                com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.showInAppMessages(r0, r0, r1)
                return r1
        }
    }

    public GooglePurchaseTask(com.apple.mediaservices.amskit.AMSKit r2, android.content.Context r3) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.l.g(r3, r0)
            com.android.billingclient.api.a$a r0 = new com.android.billingclient.api.a$a
            r0.<init>(r3)
            r1.<init>(r2, r3, r0)
            return
    }

    public GooglePurchaseTask(com.apple.mediaservices.amskit.AMSKit r2, android.content.Context r3, com.android.billingclient.api.a.C0456a r4) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "billingClientBuilder"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.amsKit = r2
            r1.appContext = r3
            r2 = -1
            r3 = 0
            r0 = 6
            Pj.c r2 = Pj.k.a(r2, r0, r3)
            r1.purchaseResults = r2
            J4.P0 r2 = new J4.P0
            r3 = 4
            r2.<init>(r1, r3)
            r4.f37624c = r2
            Bh.b r2 = new Bh.b
            r3 = 11
            r2.<init>(r3)
            r4.f37622a = r2
            com.android.billingclient.api.b r2 = r4.a()
            r1.billingClient = r2
            return
    }

    public static /* synthetic */ kotlin.Unit a(p377s6.C6263g.a r0) {
            kotlin.Unit r0 = showInAppMessages$lambda$17(r0)
            return r0
    }

    public static final /* synthetic */ com.android.billingclient.api.a access$getBillingClient$p(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0) {
            com.android.billingclient.api.a r0 = r0.billingClient
            return r0
    }

    public static final /* synthetic */ Pj.h access$getPurchaseResults$p(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0) {
            Pj.h<kotlin.Pair<com.android.billingclient.api.d, java.util.List<s6.k>>> r0 = r0.purchaseResults
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$requireBillingIsConnected(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.requireBillingIsConnected(r1)
            return r0
    }

    /* JADX INFO: renamed from: access$runPurchase-nV0Vn4s, reason: not valid java name */
    public static final /* synthetic */ java.lang.Object m312access$runPurchasenV0Vn4s(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0, android.app.Activity r1, com.apple.mediaservices.amskit.bag.Bag r2, com.apple.mediaservices.amskit.accounts.MediaAccount r3, java.lang.String r4, java.lang.String r5, int r6, p308oi.l r7, kotlin.coroutines.Continuation r8) {
            java.lang.Object r0 = r0.m315runPurchasenV0Vn4s(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.mediaservices.amskit.network.FinanceRequestHandler r0, com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, com.apple.mediaservices.amskit.authentication.AuthContext r2, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder r3) {
            kotlin.Unit r0 = purchase_DFOHRDs$lambda$9(r0, r1, r2, r3)
            return r0
    }

    private static final void billingClient$lambda$0(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, com.android.billingclient.api.d r2, java.util.List r3) {
            java.lang.String r0 = "billingResult"
            kotlin.jvm.internal.l.g(r2, r0)
            Pj.h<kotlin.Pair<com.android.billingclient.api.d, java.util.List<s6.k>>> r1 = r1.purchaseResults
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r2, r3)
            r1.e(r0)
            return
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amskit.network.FinanceRequestHandler r0, com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder r2) {
            kotlin.Unit r0 = recoverPurchaseTokenAndAcknowledgePurchase$lambda$30$lambda$26(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit h(com.apple.mediaservices.amskit.authentication.AuthContext r0, com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r1, com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r2, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder r3) {
            kotlin.Unit r0 = purchase_DFOHRDs$lambda$11(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void i(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0, com.android.billingclient.api.d r1, java.util.List r2) {
            billingClient$lambda$0(r0, r1, r2)
            return
    }

    /* JADX INFO: renamed from: purchase-DFOHRDs$AMSKit_fullRelease$default, reason: not valid java name */
    public static /* synthetic */ java.lang.Object m313purchaseDFOHRDs$AMSKit_fullRelease$default(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r12, android.app.Activity r13, com.apple.mediaservices.amskit.bag.Bag r14, com.apple.mediaservices.amskit.accounts.MediaAccount r15, java.lang.String r16, java.lang.String r17, int r18, com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r19, com.apple.mediaservices.amskit.authentication.AuthContext r20, kotlin.coroutines.Continuation r21, int r22, java.lang.Object r23) {
            r0 = r22
            r1 = r0 & 32
            if (r1 == 0) goto L9
            r1 = 0
            r8 = r1
            goto Lb
        L9:
            r8 = r18
        Lb:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1e
            r0 = 0
            r10 = r0
        L11:
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r9 = r19
            r11 = r21
            goto L21
        L1e:
            r10 = r20
            goto L11
        L21:
            java.lang.Object r12 = r2.m319purchaseDFOHRDs$AMSKit_fullRelease(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    /* JADX INFO: renamed from: purchase-DFOHRDs$default, reason: not valid java name */
    public static /* synthetic */ java.lang.Object m314purchaseDFOHRDs$default(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r12, android.app.Activity r13, com.apple.mediaservices.amskit.bag.Bag r14, com.apple.mediaservices.amskit.accounts.MediaAccount r15, java.lang.String r16, java.lang.String r17, int r18, com.apple.mediaservices.amskit.network.FinanceRequestHandler r19, com.apple.mediaservices.amskit.authentication.AuthContext r20, kotlin.coroutines.Continuation r21, int r22, java.lang.Object r23) {
            r0 = r22
            r1 = r0 & 32
            if (r1 == 0) goto L9
            r1 = 0
            r8 = r1
            goto Lb
        L9:
            r8 = r18
        Lb:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L24
            com.apple.mediaservices.amskit.authentication.AuthContext$Companion r0 = com.apple.mediaservices.amskit.authentication.AuthContext.Companion
            r1 = 0
            com.apple.mediaservices.amskit.authentication.AuthContext r0 = r0.purchaseOrFreeTrial(r1)
            r10 = r0
        L17:
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r9 = r19
            r11 = r21
            goto L27
        L24:
            r10 = r20
            goto L17
        L27:
            java.lang.Object r12 = r2.m318purchaseDFOHRDs(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    private static final kotlin.Unit purchase_DFOHRDs$lambda$11(com.apple.mediaservices.amskit.authentication.AuthContext r1, com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r2, com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r3, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder r4) {
            java.lang.String r0 = "$this$runPurchase"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r1 != 0) goto Lb
            r4.withHandler$AMSKit_fullRelease(r2)
            goto L24
        Lb:
            com.apple.mediaservices.amskit.AMSKit r3 = r3.amsKit
            com.apple.mediaservices.amskit.bindings.Session r3 = r3.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.AuthContext r1 = r1.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.wrapFinanceRequestHandlerWithDefaultAuthContext(r3, r2, r1)
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L27
            r4.withHandler$AMSKit_fullRelease(r1)     // Catch: java.lang.Throwable -> L27
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L27
            r1.close()
        L24:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L27:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L29
        L29:
            r3 = move-exception
            N5.b0.b(r1, r2)
            throw r3
    }

    private static final kotlin.Unit purchase_DFOHRDs$lambda$9(com.apple.mediaservices.amskit.network.FinanceRequestHandler r2, com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r3, com.apple.mediaservices.amskit.authentication.AuthContext r4, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder r5) {
            java.lang.String r0 = "$this$runPurchase"
            kotlin.jvm.internal.l.g(r5, r0)
            if (r2 != 0) goto La
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        La:
            com.apple.mediaservices.amskit.AMSKit r0 = r3.amsKit
            Nj.G r1 = r5.getHandlerCoroutineScope$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r2 = com.apple.mediaservices.amskit.network.IHandlerAdaptorKt.wrap(r2, r0, r1)
            if (r4 != 0) goto L1c
            r5.withHandler$AMSKit_fullRelease(r2)     // Catch: java.lang.Throwable -> L1a
            goto L35
        L1a:
            r3 = move-exception
            goto L43
        L1c:
            com.apple.mediaservices.amskit.AMSKit r3 = r3.amsKit     // Catch: java.lang.Throwable -> L1a
            com.apple.mediaservices.amskit.bindings.Session r3 = r3.getSessionOrThrow()     // Catch: java.lang.Throwable -> L1a
            com.apple.mediaservices.amskit.bindings.AuthContext r4 = r4.getInternal$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L1a
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.wrapFinanceRequestHandlerWithDefaultAuthContext(r3, r2, r4)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L3c
            r5.withHandler$AMSKit_fullRelease(r3)     // Catch: java.lang.Throwable -> L3c
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3c
            r3.close()     // Catch: java.lang.Throwable -> L1a
        L35:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a
            r4 = 0
            N5.b0.b(r2, r4)
            return r3
        L3c:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L3e
        L3e:
            r5 = move-exception
            N5.b0.b(r3, r4)     // Catch: java.lang.Throwable -> L1a
            throw r5     // Catch: java.lang.Throwable -> L1a
        L43:
            throw r3     // Catch: java.lang.Throwable -> L44
        L44:
            r4 = move-exception
            N5.b0.b(r2, r3)
            throw r4
    }

    private static final kotlin.Unit recoverPurchaseTokenAndAcknowledgePurchase$lambda$30$lambda$26(com.apple.mediaservices.amskit.network.FinanceRequestHandler r1, com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r2, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder r3) {
            java.lang.String r0 = "$this$perform"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r1 == 0) goto Lc
            com.apple.mediaservices.amskit.AMSKit r2 = r2.amsKit
            r3.withHandler(r2, r1)
        Lc:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private final java.lang.Object requireBillingIsConnected(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.C42511
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$requireBillingIsConnected$1 r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.C42511) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$requireBillingIsConnected$1 r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$requireBillingIsConnected$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r7)
            goto L60
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            p020ai.r.b(r7)
            com.android.billingclient.api.a r7 = r6.billingClient
            com.android.billingclient.api.b r7 = (com.android.billingclient.api.b) r7
            boolean r7 = r7.J()
            if (r7 == 0) goto L3f
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L3f:
            r0.label = r3
            Nj.l r7 = new Nj.l
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)
            r7.<init>(r3, r0)
            r7.s()
            com.android.billingclient.api.a r6 = access$getBillingClient$p(r6)
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$requireBillingIsConnected$responseCode$1$1 r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$requireBillingIsConnected$responseCode$1$1
            r0.<init>(r7)
            r6.f(r0)
            java.lang.Object r7 = r7.r()
            if (r7 != r1) goto L60
            return r1
        L60:
            java.lang.Number r7 = (java.lang.Number) r7
            int r6 = r7.intValue()
            if (r6 != 0) goto L6b
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L6b:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Failed to connect to billing service, status = "
            r7.<init>(r0)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r1 = r6.toString()
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
    }

    /* JADX INFO: renamed from: runPurchase-nV0Vn4s, reason: not valid java name */
    private final java.lang.Object m315runPurchasenV0Vn4s(android.app.Activity r21, com.apple.mediaservices.amskit.bag.Bag r22, com.apple.mediaservices.amskit.accounts.MediaAccount r23, java.lang.String r24, java.lang.String r25, int r26, p308oi.l<? super com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder, kotlin.Unit> r27, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r28) {
            r20 = this;
            r0 = r20
            r1 = r28
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$1
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$1 r2 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$1 r2 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$1
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.result
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.label
            switch(r4) {
                case 0: goto L16f;
                case 1: goto L13a;
                case 2: goto L103;
                case 3: goto Lcd;
                case 4: goto L91;
                case 5: goto L60;
                case 6: goto L44;
                case 7: goto L2d;
                default: goto L25;
            }
        L25:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2d:
            java.lang.Object r0 = r2.L$2
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r0
            java.lang.Object r3 = r2.L$1
            com.apple.mediaservices.amskit.bindings.Expected r3 = (com.apple.mediaservices.amskit.bindings.Expected) r3
            java.lang.Object r2 = r2.L$0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r2
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            goto L350
        L3e:
            r0 = move-exception
            goto L3a2
        L41:
            r0 = move-exception
            goto L3a4
        L44:
            java.lang.Object r4 = r2.L$3
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r4
            java.lang.Object r6 = r2.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r2.L$1
            com.apple.mediaservices.amskit.accounts.MediaAccount r7 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r7
            java.lang.Object r8 = r2.L$0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r8
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            r19 = r1
            r1 = r0
            r0 = r4
            r4 = r2
            r2 = r19
            goto L324
        L60:
            java.lang.Object r4 = r2.L$7
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r4
            java.lang.Object r6 = r2.L$6
            com.apple.mediaservices.amskit.accounts.MediaAccount r6 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r6
            java.lang.Object r7 = r2.L$5
            com.android.billingclient.api.e$b r7 = (com.android.billingclient.api.e.b) r7
            java.lang.Object r8 = r2.L$4
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r2.L$3
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r9
            java.lang.Object r10 = r2.L$2
            oi.l r10 = (p308oi.l) r10
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r2.L$0
            com.apple.mediaservices.amskit.bag.Bag r12 = (com.apple.mediaservices.amskit.bag.Bag) r12
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r5 = r1
            r1 = r0
            r0 = r6
            r6 = r4
            r4 = r2
            r2 = r9
            goto L2c7
        L8b:
            r0 = move-exception
            goto L3a6
        L8e:
            r0 = move-exception
            goto L3cf
        L91:
            java.lang.Object r4 = r2.L$9
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r4
            java.lang.Object r6 = r2.L$8
            com.android.billingclient.api.e$b r6 = (com.android.billingclient.api.e.b) r6
            java.lang.Object r7 = r2.L$7
            com.android.billingclient.api.e$d r7 = (com.android.billingclient.api.e.d) r7
            java.lang.Object r8 = r2.L$6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r2.L$5
            com.android.billingclient.api.e r9 = (com.android.billingclient.api.e) r9
            java.lang.Object r10 = r2.L$4
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r10
            java.lang.Object r11 = r2.L$3
            oi.l r11 = (p308oi.l) r11
            java.lang.Object r12 = r2.L$2
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r2.L$1
            com.apple.mediaservices.amskit.bag.Bag r13 = (com.apple.mediaservices.amskit.bag.Bag) r13
            java.lang.Object r14 = r2.L$0
            android.app.Activity r14 = (android.app.Activity) r14
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> Lc5 com.apple.mediaservices.amskit.AMSException -> Lc9
            r15 = r6
            r6 = r4
            r4 = r2
            r2 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            goto L282
        Lc5:
            r0 = move-exception
            r9 = r10
            goto L3a6
        Lc9:
            r0 = move-exception
            r9 = r10
            goto L3cf
        Lcd:
            int r4 = r2.I$0
            java.lang.Object r6 = r2.L$8
            com.apple.mediaservices.amskit.bindings.Expected$Companion r6 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r6
            java.lang.Object r7 = r2.L$7
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r2.L$6
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r8
            java.lang.Object r9 = r2.L$5
            oi.l r9 = (p308oi.l) r9
            java.lang.Object r10 = r2.L$4
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r2.L$3
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r2.L$2
            com.apple.mediaservices.amskit.accounts.MediaAccount r12 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r12
            java.lang.Object r13 = r2.L$1
            com.apple.mediaservices.amskit.bag.Bag r13 = (com.apple.mediaservices.amskit.bag.Bag) r13
            java.lang.Object r14 = r2.L$0
            android.app.Activity r14 = (android.app.Activity) r14
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            r19 = r8
            r8 = r7
            r7 = r19
            goto L1fd
        Lfd:
            r9 = r8
            goto L3a6
        L100:
            r9 = r8
            goto L3cf
        L103:
            int r4 = r2.I$0
            java.lang.Object r6 = r2.L$7
            com.apple.mediaservices.amskit.bindings.Expected$Companion r6 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r6
            java.lang.Object r7 = r2.L$6
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r7
            java.lang.Object r8 = r2.L$5
            oi.l r8 = (p308oi.l) r8
            java.lang.Object r9 = r2.L$4
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r2.L$3
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r2.L$2
            com.apple.mediaservices.amskit.accounts.MediaAccount r11 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r11
            java.lang.Object r12 = r2.L$1
            com.apple.mediaservices.amskit.bag.Bag r12 = (com.apple.mediaservices.amskit.bag.Bag) r12
            java.lang.Object r13 = r2.L$0
            android.app.Activity r13 = (android.app.Activity) r13
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L132 com.apple.mediaservices.amskit.AMSException -> L136
            r19 = r9
            r9 = r8
            r8 = r12
            r12 = r11
            r11 = r10
            r10 = r19
            goto L1ca
        L132:
            r0 = move-exception
            r9 = r7
            goto L3a6
        L136:
            r0 = move-exception
            r9 = r7
            goto L3cf
        L13a:
            int r4 = r2.I$0
            java.lang.Object r6 = r2.L$7
            com.apple.mediaservices.amskit.bindings.Expected$Companion r6 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r6
            java.lang.Object r7 = r2.L$6
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r7
            java.lang.Object r8 = r2.L$5
            oi.l r8 = (p308oi.l) r8
            java.lang.Object r9 = r2.L$4
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r2.L$3
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r2.L$2
            com.apple.mediaservices.amskit.accounts.MediaAccount r11 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r11
            java.lang.Object r12 = r2.L$1
            com.apple.mediaservices.amskit.bag.Bag r12 = (com.apple.mediaservices.amskit.bag.Bag) r12
            java.lang.Object r13 = r2.L$0
            android.app.Activity r13 = (android.app.Activity) r13
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r19 = r9
            r9 = r7
            r7 = r10
            r10 = r8
            r8 = r19
            goto L1a4
        L167:
            r0 = move-exception
            r2 = r7
            goto L3a2
        L16b:
            r0 = move-exception
            r2 = r7
            goto L3a4
        L16f:
            p020ai.r.b(r1)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            r1 = r21
            r2.L$0 = r1     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r4 = r22
            r2.L$1 = r4     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r6 = r23
            r2.L$2 = r6     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r7 = r24
            r2.L$3 = r7     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r8 = r25
            r2.L$4 = r8     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r10 = r27
            r2.L$5 = r10     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r2.L$6 = r9     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r2.L$7 = r9     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r11 = r26
            r2.I$0 = r11     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r12 = 1
            r2.label = r12     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            java.lang.Object r12 = r0.requireBillingIsConnected(r2)     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            if (r12 != r3) goto L19f
            goto L34d
        L19f:
            r13 = r1
            r12 = r4
            r4 = r11
            r11 = r6
            r6 = r9
        L1a4:
            r2.L$0 = r13     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r2.L$1 = r12     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r2.L$2 = r11     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r2.L$3 = r7     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r2.L$4 = r8     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r2.L$5 = r10     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r2.L$6 = r9     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r2.L$7 = r6     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r2.I$0 = r4     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            r1 = 2
            r2.label = r1     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            java.lang.Object r1 = r0.getUserConfig(r2)     // Catch: java.lang.Throwable -> L8b com.apple.mediaservices.amskit.AMSException -> L8e
            if (r1 != r3) goto L1c1
            goto L34d
        L1c1:
            r19 = r11
            r11 = r7
            r7 = r9
            r9 = r10
            r10 = r8
            r8 = r12
            r12 = r19
        L1ca:
            s6.e r1 = (p377s6.C6261e) r1     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            java.lang.String r1 = r1.f75284a     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            java.lang.String r14 = "getCountryCode(...)"
            kotlin.jvm.internal.l.f(r1, r14)     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            java.lang.String r1 = com.apple.mediaservices.amskit.purchase.google.Marketplace.m322constructorimpl(r1)     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$0 = r13     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$1 = r8     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$2 = r12     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$3 = r11     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$4 = r10     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$5 = r9     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$6 = r7     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$7 = r1     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$8 = r6     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.I$0 = r4     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r14 = 3
            r2.label = r14     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            java.lang.Object r14 = r0.m317getProductDetails7I980sI(r11, r2)     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            if (r14 != r3) goto L1f6
            goto L34d
        L1f6:
            r19 = r8
            r8 = r1
            r1 = r14
            r14 = r13
            r13 = r19
        L1fd:
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            java.lang.Object r1 = r1.getOrThrow()     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            com.android.billingclient.api.e r1 = (com.android.billingclient.api.e) r1     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            com.apple.mediaservices.amskit.bindings.Expected r15 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTaskKt.m320getOfferByTagRCouACE(r1, r10)     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            java.lang.Object r15 = r15.getOrThrow()     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            kotlin.Pair r15 = (kotlin.Pair) r15     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            java.lang.Object r16 = r15.component1()     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r5 = r16
            com.android.billingclient.api.e$d r5 = (com.android.billingclient.api.e.d) r5     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            java.lang.Object r15 = r15.component2()     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            com.android.billingclient.api.e$b r15 = (com.android.billingclient.api.e.b) r15     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask r16 = com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.INSTANCE     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r23 = r4
            com.apple.mediaservices.amskit.AMSKit r4 = r0.amsKit     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r28 = r4
            android.content.Context r4 = r0.appContext     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$Options r17 = new com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$Options     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            java.lang.String r0 = r15.f37696a     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r18 = r4
            java.lang.String r4 = "getFormattedPrice(...)"
            kotlin.jvm.internal.l.f(r0, r4)     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r4 = 0
            r25 = r0
            r27 = r4
            r26 = r8
            r24 = r10
            r22 = r11
            r21 = r17
            r21.<init>(r22, r23, r24, r25, r26, r27)     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r4 = r21
            r0 = r26
            r2.L$0 = r14     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$1 = r13     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$2 = r11     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$3 = r9     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$4 = r7     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$5 = r1     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$6 = r0     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$7 = r5     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$8 = r15     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r2.L$9 = r6     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r8 = 4
            r2.label = r8     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r22 = r28
            r28 = r2
            r26 = r4
            r27 = r9
            r24 = r12
            r23 = r13
            r21 = r16
            r25 = r18
            java.lang.Object r2 = r21.perform(r22, r23, r24, r25, r26, r27, r28)     // Catch: java.lang.Throwable -> L167 com.apple.mediaservices.amskit.AMSException -> L16b
            r8 = r23
            r9 = r27
            r4 = r28
            if (r2 != r3) goto L27b
            goto L34d
        L27b:
            r12 = r8
            r10 = r9
            r8 = r0
            r9 = r1
            r1 = r2
            r2 = r7
            r7 = r5
        L282:
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            java.lang.Object r0 = r1.getOrThrow()     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Result r0 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result) r0     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.getAccount()     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            if (r0 == 0) goto L388
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1 r1 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r5 = 0
            r24 = r20
            r21 = r1
            r26 = r5
            r23 = r7
            r22 = r9
            r25 = r14
            r21.<init>(r22, r23, r24, r25, r26)     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r5 = r21
            r1 = r24
            r4.L$0 = r12     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$1 = r11     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$2 = r10     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$3 = r2     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$4 = r8     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$5 = r15     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$6 = r0     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$7 = r6     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r7 = 0
            r4.L$8 = r7     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$9 = r7     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r7 = 5
            r4.label = r7     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            java.lang.Object r5 = Nj.H.e(r5, r4)     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            if (r5 != r3) goto L2c6
            goto L34d
        L2c6:
            r7 = r15
        L2c7:
            com.apple.mediaservices.amskit.purchase.google.PurchaseToken r5 = (com.apple.mediaservices.amskit.purchase.google.PurchaseToken) r5     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            java.lang.String r5 = r5.m341unboximpl()     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            com.apple.mediaservices.amskit.purchase.google.PurchaseToken.m340toStringimpl(r5)     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask r9 = com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.INSTANCE     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            android.content.Context r13 = r1.appContext     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            com.apple.mediaservices.amskit.AMSKit r14 = r1.amsKit     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$Options r15 = new com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$Options     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r23 = r5
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r5 = new com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r7 = 0
            r24 = r5
            r26 = r7
            r25 = r8
            r22 = r11
            r21 = r15
            r21.<init>(r22, r23, r24, r25, r26)     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r7 = r21
            r5 = r23
            r4.L$0 = r2     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$1 = r0     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$2 = r5     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$3 = r6     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r8 = 0
            r4.L$4 = r8     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$5 = r8     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$6 = r8     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r4.L$7 = r8     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r8 = 6
            r4.label = r8     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r25 = r0
            r28 = r4
            r26 = r7
            r21 = r9
            r27 = r10
            r24 = r12
            r22 = r13
            r23 = r14
            java.lang.Object r0 = r21.perform(r22, r23, r24, r25, r26, r27, r28)     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r7 = r25
            r4 = r28
            if (r0 != r3) goto L320
            goto L34d
        L320:
            r8 = r2
            r2 = r0
            r0 = r6
            r6 = r5
        L324:
            com.apple.mediaservices.amskit.bindings.Expected r2 = (com.apple.mediaservices.amskit.bindings.Expected) r2     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            boolean r5 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            if (r5 == 0) goto L337
            com.apple.mediaservices.amskit.bindings.Expected$Failure r2 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r2     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            r2.getException()     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            r2 = r8
            goto L361
        L331:
            r0 = move-exception
            goto Lfd
        L334:
            r0 = move-exception
            goto L100
        L337:
            boolean r5 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            if (r5 == 0) goto L382
            r4.L$0 = r8     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            r4.L$1 = r2     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            r4.L$2 = r0     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            r7 = 0
            r4.L$3 = r7     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            r5 = 7
            r4.label = r5     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            java.lang.Object r1 = r1.m316acknowledgePendingPurchasesV6noIYI(r6, r4)     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            if (r1 != r3) goto L34e
        L34d:
            return r3
        L34e:
            r3 = r2
            r2 = r8
        L350:
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r1.getOrThrow()     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            com.apple.mediaservices.amskit.bindings.Expected$Success r3 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r3     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            java.lang.Object r1 = r3.getValue()     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Result r1 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result) r1     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            com.apple.mediaservices.amskit.accounts.MediaAccount r7 = r1.getAccount()     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
        L361:
            if (r7 == 0) goto L368
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r7)     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            return r0
        L368:
            java.lang.String r0 = "UpdateTokenTask result missing account"
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r1 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r21 = r0
            r20 = r1
            r22 = r3
            r23 = r4
            r24 = r5
            r25 = r6
            r20.<init>(r21, r22, r23, r24, r25)     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r0 = r20
            throw r0     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
        L382:
            ai.n r0 = new ai.n     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            r0.<init>()     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
            throw r0     // Catch: java.lang.Throwable -> L331 com.apple.mediaservices.amskit.AMSException -> L334
        L388:
            java.lang.String r0 = "VerifyEligibilityTask result missing account"
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r1 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r21 = r0
            r20 = r1
            r22 = r3
            r23 = r4
            r24 = r5
            r25 = r6
            r20.<init>(r21, r22, r23, r24, r25)     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
            r0 = r20
            throw r0     // Catch: java.lang.Throwable -> L3e com.apple.mediaservices.amskit.AMSException -> L41
        L3a2:
            r9 = r2
            goto L3a6
        L3a4:
            r9 = r2
            goto L3cf
        L3a6:
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r2 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r4 = 40
            r5 = 0
            java.lang.String r6 = "unknown jni error"
            r7 = 0
            r8 = 0
            r25 = r0
            r20 = r1
            r21 = r2
            r22 = r3
            r27 = r4
            r28 = r5
            r23 = r6
            r24 = r7
            r26 = r8
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28)
            r0 = r20
            com.apple.mediaservices.amskit.bindings.Expected r0 = r9.failure(r0)
            goto L3d3
        L3cf:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r9.failure(r0)
        L3d3:
            return r0
    }

    public static /* synthetic */ java.lang.Object showInAppMessages$default(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0, android.app.Activity r1, p308oi.l r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto La
            O4.a r2 = new O4.a
            r4 = 5
            r2.<init>(r4)
        La:
            java.lang.Object r0 = r0.showInAppMessages(r1, r2, r3)
            return r0
    }

    private static final kotlin.Unit showInAppMessages$lambda$17(p377s6.C6263g.a r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.HashSet r1 = r1.f75286a
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.add(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public final java.lang.Object acknowledgePendingPurchases(p377s6.C6267k r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r1 = this;
            java.lang.String r2 = r2.a()
            java.lang.String r0 = "getPurchaseToken(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r2 = com.apple.mediaservices.amskit.purchase.google.PurchaseToken.m336constructorimpl(r2)
            java.lang.Object r1 = r1.m316acknowledgePendingPurchasesV6noIYI(r2, r3)
            return r1
    }

    /* JADX INFO: renamed from: acknowledgePendingPurchases-V6noIYI, reason: not valid java name */
    public final java.lang.Object m316acknowledgePendingPurchasesV6noIYI(java.lang.String r13, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r14) {
            r12 = this;
            boolean r0 = r14 instanceof com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r14
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$acknowledgePendingPurchases$2 r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$acknowledgePendingPurchases$2 r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$acknowledgePendingPurchases$2
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5b
            if (r2 == r4) goto L4b
            if (r2 != r3) goto L43
            java.lang.Object r12 = r0.L$3
            com.apple.mediaservices.amskit.bindings.Expected$Companion r12 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r12
            java.lang.Object r13 = r0.L$2
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$acknowledgePendingPurchases$2 r13 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.AnonymousClass2) r13
            java.lang.Object r13 = r0.L$1
            s6.b r13 = (p377s6.C6258b) r13
            java.lang.Object r13 = r0.L$0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r13 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r13
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> L3f
            goto La5
        L3b:
            r0 = move-exception
            r12 = r0
            goto Lb8
        L3f:
            r0 = move-exception
            r12 = r0
            goto Lbb
        L43:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L4b:
            java.lang.Object r13 = r0.L$2
            com.apple.mediaservices.amskit.bindings.Expected$Companion r13 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r13
            java.lang.Object r2 = r0.L$1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r2
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            goto L71
        L5b:
            p020ai.r.b(r14)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            r0.L$0 = r13     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r0.L$1 = r2     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r0.L$2 = r2     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r0.label = r4     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            java.lang.Object r14 = r12.requireBillingIsConnected(r0)     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            if (r14 != r1) goto L6f
            goto La2
        L6f:
            r5 = r13
            r13 = r2
        L71:
            if (r5 == 0) goto Lc0
            s6.b r14 = new s6.b     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r14.<init>()     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r14.f75283a = r5     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r0.L$0 = r2     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r0.L$1 = r14     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r0.L$2 = r0     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r0.L$3 = r13     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r0.label = r3     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            Nj.l r3 = new Nj.l     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r3.<init>(r4, r0)     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r3.s()     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            com.android.billingclient.api.a r12 = access$getBillingClient$p(r12)     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$acknowledgePendingPurchases$3$billingResult$1$1 r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$acknowledgePendingPurchases$3$billingResult$1$1     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r0.<init>(r3)     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            r12.a(r14, r0)     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            java.lang.Object r14 = r3.r()     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            if (r14 != r1) goto La3
        La2:
            return r1
        La3:
            r12 = r13
            r13 = r2
        La5:
            java.lang.String r0 = "suspendCancellableCoroutine(...)"
            kotlin.jvm.internal.l.f(r14, r0)     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> L3f
            com.android.billingclient.api.d r14 = (com.android.billingclient.api.d) r14     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> L3f
            java.lang.String r0 = "acknowledgePurchase"
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTaskKt.access$requireSuccessfulBillingResult(r14, r0)     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> L3f
            kotlin.Unit r14 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> L3f
            com.apple.mediaservices.amskit.bindings.Expected r12 = r12.success(r14)     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> L3f
            return r12
        Lb8:
            r8 = r12
            r2 = r13
            goto Lcc
        Lbb:
            r2 = r13
            goto Le1
        Lbd:
            r0 = move-exception
            r12 = r0
            goto Lcb
        Lc0:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            java.lang.String r13 = "Purchase token must be set"
            r12.<init>(r13)     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
            throw r12     // Catch: java.lang.Throwable -> Lbd com.apple.mediaservices.amskit.AMSException -> Lc8
        Lc8:
            r0 = move-exception
            r12 = r0
            goto Le1
        Lcb:
            r8 = r12
        Lcc:
            com.apple.mediaservices.amskit.AMSException r3 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r4 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r5 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r7 = 0
            r9 = 0
            java.lang.String r6 = "unknown jni error"
            r10 = 40
            r11 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            com.apple.mediaservices.amskit.bindings.Expected r12 = r2.failure(r3)
            goto Le5
        Le1:
            com.apple.mediaservices.amskit.bindings.Expected r12 = r2.failure(r12)
        Le5:
            return r12
    }

    @Override // java.lang.AutoCloseable
    public void close() {
            r1 = this;
            com.android.billingclient.api.a r0 = r1.billingClient
            r0.b()
            Pj.h<kotlin.Pair<com.android.billingclient.api.d, java.util.List<s6.k>>> r1 = r1.purchaseResults
            r0 = 0
            r1.H(r0)
            return
    }

    /* JADX INFO: renamed from: getProductDetails-7I980sI, reason: not valid java name */
    public final java.lang.Object m317getProductDetails7I980sI(java.lang.String r13, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.android.billingclient.api.e>> r14) {
            r12 = this;
            boolean r0 = r14 instanceof com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getProductDetails$1
            if (r0 == 0) goto L13
            r0 = r14
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getProductDetails$1 r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getProductDetails$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getProductDetails$1 r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getProductDetails$1
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5f
            if (r2 == r4) goto L47
            if (r2 != r3) goto L3f
            java.lang.Object r12 = r0.L$3
            com.apple.mediaservices.amskit.bindings.Expected$Companion r12 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r12
            java.lang.Object r13 = r0.L$2
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getProductDetails$1 r13 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getProductDetails$1) r13
            java.lang.Object r13 = r0.L$1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r13 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r13
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            goto Lc0
        L3b:
            r0 = move-exception
            r12 = r0
            goto Lf5
        L3f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L47:
            java.lang.Object r13 = r0.L$2
            com.apple.mediaservices.amskit.bindings.Expected$Companion r13 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r13
            java.lang.Object r2 = r0.L$1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r2
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            goto L75
        L57:
            r0 = move-exception
            r12 = r0
            goto Lf7
        L5b:
            r0 = move-exception
            r12 = r0
            goto L10e
        L5f:
            p020ai.r.b(r14)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            r0.L$0 = r13     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r0.L$2 = r2     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r0.label = r4     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            java.lang.Object r14 = r12.requireBillingIsConnected(r0)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            if (r14 != r1) goto L73
            goto Lbc
        L73:
            r5 = r13
            r13 = r2
        L75:
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r0.L$2 = r0     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r0.L$3 = r13     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r0.label = r3     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            Nj.l r14 = new Nj.l     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r14.<init>(r4, r0)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r14.s()     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            com.android.billingclient.api.f$a r0 = new com.android.billingclient.api.f$a     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r0.<init>()     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            com.android.billingclient.api.f$b$a r3 = new com.android.billingclient.api.f$b$a     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r3.<init>()     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r3.f37712a = r5     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            java.lang.String r4 = "subs"
            r3.f37713b = r4     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            com.android.billingclient.api.f$b r3 = r3.a()     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            java.util.List r3 = Bd.c.l(r3)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r0.b(r3)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            com.android.billingclient.api.f r0 = r0.a()     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            com.android.billingclient.api.a r12 = access$getBillingClient$p(r12)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getProductDetails$2$productDetailsList$1$1 r3 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getProductDetails$2$productDetailsList$1$1     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r3.<init>(r14)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            r12.d(r0, r3)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            java.lang.Object r14 = r14.r()     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5b
            if (r14 != r1) goto Lbd
        Lbc:
            return r1
        Lbd:
            r12 = r13
            r13 = r2
            r0 = r5
        Lc0:
            java.util.List r14 = (java.util.List) r14     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            java.util.Iterator r14 = r14.iterator()     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
        Lc6:
            boolean r1 = r14.hasNext()     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            if (r1 == 0) goto Ldf
            java.lang.Object r1 = r14.next()     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            r2 = r1
            com.android.billingclient.api.e r2 = (com.android.billingclient.api.e) r2     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            java.lang.String r2 = r2.f37680c     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            if (r2 == 0) goto Lc6
            goto Le0
        Ldc:
            r0 = move-exception
            r12 = r0
            goto L10f
        Ldf:
            r1 = 0
        Le0:
            com.android.billingclient.api.e r1 = (com.android.billingclient.api.e) r1     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            if (r1 == 0) goto Le9
            com.apple.mediaservices.amskit.bindings.Expected r12 = r12.success(r1)     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            return r12
        Le9:
            java.lang.String r1 = "productDetailsList was null or empty"
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
            throw r0     // Catch: java.lang.Throwable -> L3b com.apple.mediaservices.amskit.AMSException -> Ldc
        Lf5:
            r8 = r12
            goto Lf9
        Lf7:
            r13 = r2
            goto Lf5
        Lf9:
            com.apple.mediaservices.amskit.AMSException r3 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r4 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r5 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r7 = 0
            r9 = 0
            java.lang.String r6 = "unknown jni error"
            r10 = 40
            r11 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            com.apple.mediaservices.amskit.bindings.Expected r12 = r13.failure(r3)
            goto L113
        L10e:
            r13 = r2
        L10f:
            com.apple.mediaservices.amskit.bindings.Expected r12 = r13.failure(r12)
        L113:
            return r12
    }

    public final java.lang.Object getUserConfig(kotlin.coroutines.Continuation<? super p377s6.C6261e> r8) {
            r7 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r8 = com.apple.android.music.library3.W.c(r8)
            r1 = 1
            r0.<init>(r1, r8)
            r0.s()
            com.android.billingclient.api.a r7 = access$getBillingClient$p(r7)
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getUserConfig$2$1 r8 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getUserConfig$2$1
            r8.<init>(r0)
            com.android.billingclient.api.b r7 = (com.android.billingclient.api.b) r7
            r7.getClass()
            s6.u r1 = new s6.u
            r1.<init>(r7, r8)
            Re.o3 r4 = new Re.o3
            r4.<init>(r7, r8)
            android.os.Handler r5 = r7.i()
            java.util.concurrent.ExecutorService r6 = r7.g()
            r2 = 30000(0x7530, double:1.4822E-319)
            java.util.concurrent.Future r1 = com.android.billingclient.api.b.h(r1, r2, r4, r5, r6)
            if (r1 != 0) goto L44
            com.android.billingclient.api.d r1 = r7.l()
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzy
            r3 = 13
            r7.u(r3, r1, r2)
            r7 = 0
            r8.onBillingConfigResponse(r1, r7)
        L44:
            java.lang.Object r7 = r0.r()
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            return r7
    }

    /* JADX INFO: renamed from: purchase-DFOHRDs, reason: not valid java name */
    public final java.lang.Object m318purchaseDFOHRDs(android.app.Activity r3, com.apple.mediaservices.amskit.bag.Bag r4, com.apple.mediaservices.amskit.accounts.MediaAccount r5, java.lang.String r6, java.lang.String r7, int r8, com.apple.mediaservices.amskit.network.FinanceRequestHandler r9, com.apple.mediaservices.amskit.authentication.AuthContext r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r11) {
            r2 = this;
            r0 = r9
            com.apple.mediaservices.amskit.purchase.google.a r9 = new com.apple.mediaservices.amskit.purchase.google.a
            r1 = 0
            r9.<init>(r0, r2, r10, r1)
            r10 = r11
            java.lang.Object r2 = r2.m315runPurchasenV0Vn4s(r3, r4, r5, r6, r7, r8, r9, r10)
            return r2
    }

    /* JADX INFO: renamed from: purchase-DFOHRDs$AMSKit_fullRelease, reason: not valid java name */
    public final java.lang.Object m319purchaseDFOHRDs$AMSKit_fullRelease(android.app.Activity r2, com.apple.mediaservices.amskit.bag.Bag r3, com.apple.mediaservices.amskit.accounts.MediaAccount r4, java.lang.String r5, java.lang.String r6, int r7, com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r8, com.apple.mediaservices.amskit.authentication.AuthContext r9, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r10) {
            r1 = this;
            r0 = r8
            com.apple.mediaservices.amskit.purchase.google.b r8 = new com.apple.mediaservices.amskit.purchase.google.b
            r8.<init>(r9, r0, r1)
            r9 = r10
            java.lang.Object r1 = r1.m315runPurchasenV0Vn4s(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
    }

    public final java.lang.Object queryPurchases(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.util.List<p377s6.C6267k>>> r10) {
            r9 = this;
            boolean r0 = r10 instanceof com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$queryPurchases$1 r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$queryPurchases$1 r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$queryPurchases$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5f
            if (r2 == r4) goto L4c
            if (r2 != r3) goto L44
            java.lang.Object r9 = r0.L$3
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r9
            java.lang.Object r1 = r0.L$2
            s6.p r1 = (p377s6.C6272p) r1
            java.lang.Object r1 = r0.L$1
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$queryPurchases$1 r1 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.AnonymousClass1) r1
            java.lang.Object r0 = r0.L$0
            r1 = r0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r1
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L3c com.apple.mediaservices.amskit.AMSException -> L40
            goto Lad
        L3c:
            r0 = move-exception
            r9 = r0
            goto Lb4
        L40:
            r0 = move-exception
            r9 = r0
            goto Lb7
        L44:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L4c:
            java.lang.Object r2 = r0.L$1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r2
            java.lang.Object r5 = r0.L$0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r5
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r10 = r2
            goto L72
        L59:
            r0 = move-exception
            r9 = r0
            goto Lb9
        L5c:
            r0 = move-exception
            r9 = r0
            goto Lbc
        L5f:
            p020ai.r.b(r10)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            r0.L$0 = r10     // Catch: java.lang.Throwable -> Lbe com.apple.mediaservices.amskit.AMSException -> Lc1
            r0.L$1 = r10     // Catch: java.lang.Throwable -> Lbe com.apple.mediaservices.amskit.AMSException -> Lc1
            r0.label = r4     // Catch: java.lang.Throwable -> Lbe com.apple.mediaservices.amskit.AMSException -> Lc1
            java.lang.Object r2 = r9.requireBillingIsConnected(r0)     // Catch: java.lang.Throwable -> Lbe com.apple.mediaservices.amskit.AMSException -> Lc1
            if (r2 != r1) goto L71
            goto La8
        L71:
            r5 = r10
        L72:
            s6.p$a r2 = new s6.p$a     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r2.<init>()     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            java.lang.String r6 = "subs"
            r2.f75292a = r6     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            s6.p r6 = new s6.p     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.L$1 = r0     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.L$3 = r10     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.label = r3     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            Nj.l r2 = new Nj.l     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r2.s()     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            com.android.billingclient.api.a r9 = access$getBillingClient$p(r9)     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$queryPurchases$2$1$1 r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$queryPurchases$2$1$1     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            r9.e(r6, r0)     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            java.lang.Object r9 = r2.r()     // Catch: java.lang.Throwable -> L59 com.apple.mediaservices.amskit.AMSException -> L5c
            if (r9 != r1) goto La9
        La8:
            return r1
        La9:
            r1 = r10
            r10 = r9
            r9 = r1
            r1 = r5
        Lad:
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Throwable -> L3c com.apple.mediaservices.amskit.AMSException -> L40
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.success(r10)     // Catch: java.lang.Throwable -> L3c com.apple.mediaservices.amskit.AMSException -> L40
            return r9
        Lb4:
            r5 = r9
            r10 = r1
            goto Lc4
        Lb7:
            r10 = r1
            goto Ld9
        Lb9:
            r10 = r5
        Lba:
            r5 = r9
            goto Lc4
        Lbc:
            r10 = r5
            goto Ld9
        Lbe:
            r0 = move-exception
            r9 = r0
            goto Lba
        Lc1:
            r0 = move-exception
            r9 = r0
            goto Ld9
        Lc4:
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r4 = 0
            r6 = 0
            java.lang.String r3 = "unknown jni error"
            r7 = 40
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r10.failure(r0)
            goto Ldd
        Ld9:
            com.apple.mediaservices.amskit.bindings.Expected r9 = r10.failure(r9)
        Ldd:
            return r9
    }

    public final java.lang.Object recoverPurchaseTokenAndAcknowledgePurchase(com.apple.mediaservices.amskit.bag.Bag r28, com.apple.mediaservices.amskit.accounts.MediaAccount r29, com.apple.mediaservices.amskit.network.FinanceRequestHandler r30, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.RecoverPurchaseTokenResult>> r31) {
            r27 = this;
            r1 = r27
            r0 = r31
            boolean r2 = r0 instanceof com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.C42501
            if (r2 == 0) goto L17
            r2 = r0
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1 r2 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.C42501) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1 r2 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.result
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 1
            java.lang.String r6 = "GooglePurchaseTask"
            r8 = 5
            r9 = 4
            r10 = 3
            r11 = 2
            if (r4 == 0) goto L142
            if (r4 == r5) goto L121
            if (r4 == r11) goto L102
            if (r4 == r10) goto Lb1
            if (r4 == r9) goto L77
            if (r4 != r8) goto L6f
            int r4 = r2.I$0
            java.lang.Object r11 = r2.L$8
            com.apple.mediaservices.amskit.bindings.Expected$Companion r11 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r11
            java.lang.Object r13 = r2.L$7
            s6.k r13 = (p377s6.C6267k) r13
            java.lang.Object r14 = r2.L$6
            java.util.Iterator r14 = (java.util.Iterator) r14
            java.lang.Object r15 = r2.L$5
            java.util.List r15 = (java.util.List) r15
            java.lang.Object r7 = r2.L$4
            kotlin.jvm.internal.F r7 = (kotlin.jvm.internal.F) r7
            java.lang.Object r8 = r2.L$3
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r2.L$2
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r9
            java.lang.Object r12 = r2.L$1
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r12 = (com.apple.mediaservices.amskit.network.FinanceRequestHandler) r12
            java.lang.Object r10 = r2.L$0
            com.apple.mediaservices.amskit.bag.Bag r10 = (com.apple.mediaservices.amskit.bag.Bag) r10
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r5 = r11
            r11 = r7
            r7 = r5
            r5 = r12
            r12 = r8
            r8 = r10
            r10 = r15
            r15 = r5
            r5 = 0
            goto L340
        L69:
            r0 = move-exception
            goto L3c3
        L6c:
            r0 = move-exception
            goto L449
        L6f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L77:
            int r4 = r2.I$0
            java.lang.Object r7 = r2.L$8
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r7
            java.lang.Object r8 = r2.L$7
            s6.k r8 = (p377s6.C6267k) r8
            java.lang.Object r9 = r2.L$6
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r10 = r2.L$5
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r2.L$4
            kotlin.jvm.internal.F r11 = (kotlin.jvm.internal.F) r11
            java.lang.Object r12 = r2.L$3
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r2.L$2
            com.apple.mediaservices.amskit.bindings.Expected$Companion r13 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r13
            java.lang.Object r14 = r2.L$1
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r14 = (com.apple.mediaservices.amskit.network.FinanceRequestHandler) r14
            java.lang.Object r15 = r2.L$0
            com.apple.mediaservices.amskit.bag.Bag r15 = (com.apple.mediaservices.amskit.bag.Bag) r15
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> La6 com.apple.mediaservices.amskit.AMSException -> Laa
            r22 = r14
            r14 = r2
            r2 = 4
            goto L2e6
        La6:
            r0 = move-exception
            r9 = r13
            goto L3c3
        Laa:
            r0 = move-exception
            r1 = r2
        Lac:
            r2 = 0
            r17 = 4
            goto L3dd
        Lb1:
            int r4 = r2.I$0
            java.lang.Object r7 = r2.L$9
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r7
            java.lang.Object r8 = r2.L$8
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r2.L$7
            s6.k r9 = (p377s6.C6267k) r9
            java.lang.Object r10 = r2.L$6
            java.util.Iterator r10 = (java.util.Iterator) r10
            java.lang.Object r11 = r2.L$5
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r12 = r2.L$4
            kotlin.jvm.internal.F r12 = (kotlin.jvm.internal.F) r12
            java.lang.Object r13 = r2.L$3
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r2.L$2
            com.apple.mediaservices.amskit.bindings.Expected$Companion r14 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r14
            java.lang.Object r15 = r2.L$1
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r15 = (com.apple.mediaservices.amskit.network.FinanceRequestHandler) r15
            java.lang.Object r5 = r2.L$0
            com.apple.mediaservices.amskit.bag.Bag r5 = (com.apple.mediaservices.amskit.bag.Bag) r5
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> Lf0 com.apple.mediaservices.amskit.AMSException -> Lf3
            r20 = r14
            r14 = r2
            r2 = r7
            r7 = r11
            r11 = r15
            r15 = r10
            r10 = r5
            r5 = r9
            r9 = r20
            r20 = r8
            r8 = r12
            r23 = r13
            goto L254
        Lf0:
            r0 = move-exception
            goto L3c2
        Lf3:
            r0 = move-exception
            r8 = r5
            r5 = r14
            r22 = r15
            r17 = 4
            r14 = r2
            r15 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            r2 = 0
            goto L3e5
        L102:
            java.lang.Object r4 = r2.L$5
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r4
            java.lang.Object r5 = r2.L$4
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r7 = r2.L$3
            r9 = r7
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r9
            java.lang.Object r7 = r2.L$2
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r7 = (com.apple.mediaservices.amskit.network.FinanceRequestHandler) r7
            java.lang.Object r8 = r2.L$1
            com.apple.mediaservices.amskit.accounts.MediaAccount r8 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r8
            java.lang.Object r10 = r2.L$0
            com.apple.mediaservices.amskit.bag.Bag r10 = (com.apple.mediaservices.amskit.bag.Bag) r10
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r15 = 1
            goto L1bc
        L121:
            java.lang.Object r4 = r2.L$4
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r4
            java.lang.Object r5 = r2.L$3
            r9 = r5
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r9
            java.lang.Object r5 = r2.L$2
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r5 = (com.apple.mediaservices.amskit.network.FinanceRequestHandler) r5
            java.lang.Object r7 = r2.L$1
            com.apple.mediaservices.amskit.accounts.MediaAccount r7 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r7
            java.lang.Object r8 = r2.L$0
            com.apple.mediaservices.amskit.bag.Bag r8 = (com.apple.mediaservices.amskit.bag.Bag) r8
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r26 = r7
            r7 = r0
            r0 = r8
            r8 = r9
            r9 = r4
            r4 = r26
            goto L163
        L142:
            p020ai.r.b(r0)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            r0 = r28
            r2.L$0 = r0     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r4 = r29
            r2.L$1 = r4     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r5 = r30
            r2.L$2 = r5     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r2.L$3 = r9     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r2.L$4 = r9     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r7 = 1
            r2.label = r7     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            java.lang.Object r7 = r1.queryPurchases(r2)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            if (r7 != r3) goto L162
            goto L32d
        L162:
            r8 = r9
        L163:
            com.apple.mediaservices.amskit.bindings.Expected r7 = (com.apple.mediaservices.amskit.bindings.Expected) r7     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            java.lang.Object r7 = r7.getOrThrow()     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            r10.<init>()     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
        L174:
            boolean r12 = r7.hasNext()     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            if (r12 == 0) goto L198
            java.lang.Object r12 = r7.next()     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            r13 = r12
            s6.k r13 = (p377s6.C6267k) r13     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            org.json.JSONObject r13 = r13.f75289c     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            java.lang.String r14 = "acknowledged"
            r15 = 1
            boolean r13 = r13.optBoolean(r14, r15)     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            if (r13 != 0) goto L174
            r10.add(r12)     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            goto L174
        L190:
            r0 = move-exception
            r9 = r8
            goto L3c3
        L194:
            r0 = move-exception
            r9 = r8
            goto L449
        L198:
            r15 = 1
            r2.L$0 = r0     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            r2.L$1 = r4     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            r2.L$2 = r5     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            r2.L$3 = r8     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            r2.L$4 = r10     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            r2.L$5 = r9     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            r2.label = r11     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            java.lang.Object r7 = r1.getUserConfig(r2)     // Catch: java.lang.Throwable -> L190 com.apple.mediaservices.amskit.AMSException -> L194
            if (r7 != r3) goto L1af
            goto L32d
        L1af:
            r26 = r10
            r10 = r0
            r0 = r7
            r7 = r5
            r5 = r26
            r26 = r8
            r8 = r4
            r4 = r9
            r9 = r26
        L1bc:
            s6.e r0 = (p377s6.C6261e) r0     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            java.lang.String r0 = r0.f75284a     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            java.lang.String r11 = "getCountryCode(...)"
            kotlin.jvm.internal.l.f(r0, r11)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            java.lang.String r0 = com.apple.mediaservices.amskit.purchase.google.Marketplace.m322constructorimpl(r0)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            kotlin.jvm.internal.F r11 = new kotlin.jvm.internal.F     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r11.<init>()     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r11.f62969a = r8     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r8.<init>()     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r12 = r9
            r9 = r5
            r5 = r12
            r12 = r10
            r10 = r8
            r8 = r12
            r12 = r0
            r14 = r7
            r7 = r4
            r4 = 0
        L1e3:
            boolean r0 = r9.hasNext()     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            if (r0 == 0) goto L3f2
            java.lang.Object r0 = r9.next()     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            r13 = r0
            s6.k r13 = (p377s6.C6267k) r13     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            java.util.ArrayList r0 = r13.b()     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            java.lang.Object r0 = p042bi.v.d0(r0)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            if (r0 == 0) goto L209
            java.lang.String r0 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m343constructorimpl(r0)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            goto L20a
        L201:
            r0 = move-exception
            r9 = r5
            goto L3c3
        L205:
            r0 = move-exception
            r9 = r5
            goto L449
        L209:
            r0 = 0
        L20a:
            if (r0 != 0) goto L222
            java.lang.String r0 = "Found purchase with empty product list"
            int r0 = android.util.Log.e(r6, r0)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            Nj.K.c(r0)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            r0 = r11
            r11 = r7
            r7 = r0
            r0 = r9
            r15 = r10
            r9 = r5
            r10 = r8
            r8 = r12
            r12 = r14
            r14 = r2
            r2 = 4
            goto L30d
        L222:
            r2.L$0 = r8     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r2.L$1 = r14     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r2.L$2 = r5     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r2.L$3 = r12     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r2.L$4 = r11     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r2.L$5 = r10     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r2.L$6 = r9     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r2.L$7 = r13     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r2.L$8 = r0     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r2.L$9 = r7     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r2.I$0 = r4     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            r15 = 3
            r2.label = r15     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            java.lang.Object r15 = r1.m317getProductDetails7I980sI(r0, r2)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L3d5
            if (r15 != r3) goto L243
            goto L32d
        L243:
            r20 = r14
            r14 = r2
            r2 = r7
            r7 = r10
            r10 = r8
            r8 = r11
            r11 = r20
            r20 = r0
            r23 = r12
            r0 = r15
            r15 = r9
            r9 = r5
            r5 = r13
        L254:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            com.android.billingclient.api.e r0 = (com.android.billingclient.api.e) r0     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            r12 = 0
            com.apple.mediaservices.amskit.bindings.Expected r0 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTaskKt.m320getOfferByTagRCouACE(r0, r12)     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3b5
            java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            java.lang.Object r0 = r0.component2()     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            com.android.billingclient.api.e$b r0 = (com.android.billingclient.api.e.b) r0     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask r12 = com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.INSTANCE     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            android.content.Context r13 = r1.appContext     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            r28 = r12
            com.apple.mediaservices.amskit.AMSKit r12 = r1.amsKit     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            r29 = r12
            T r12 = r8.f62969a     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            com.apple.mediaservices.amskit.accounts.MediaAccount r12 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r12     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$Options r19 = new com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$Options     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            r30 = r12
            java.lang.String r12 = r5.a()     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            r25 = r13
            java.lang.String r13 = "getPurchaseToken(...)"
            kotlin.jvm.internal.l.f(r12, r13)     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            java.lang.String r21 = com.apple.mediaservices.amskit.purchase.google.PurchaseToken.m336constructorimpl(r12)     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r12 = new com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            r24 = 0
            r22 = r12
            r19.<init>(r20, r21, r22, r23, r24)     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a9
            r12 = r23
            com.apple.mediaservices.amskit.purchase.google.c r13 = new com.apple.mediaservices.amskit.purchase.google.c     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r13.<init>(r11, r1)     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r14.L$0 = r10     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r14.L$1 = r11     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r14.L$2 = r9     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r14.L$3 = r12     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r14.L$4 = r8     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r14.L$5 = r7     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r14.L$6 = r15     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r14.L$7 = r5     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r14.L$8 = r2     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L3a5
            r20 = r2
            r2 = 0
            r14.L$9 = r2     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L399
            r14.I$0 = r4     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L38d
            r2 = 4
            r14.label = r2     // Catch: java.lang.Throwable -> L389 com.apple.mediaservices.amskit.AMSException -> L38d
            r17 = r7
            r21 = r9
            r22 = r11
            r23 = r12
            r12 = r19
            r7 = r28
            r9 = r29
            r11 = r30
            r19 = r8
            r8 = r25
            java.lang.Object r0 = r7.perform(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L382 com.apple.mediaservices.amskit.AMSException -> L386
            if (r0 != r3) goto L2d9
            goto L32d
        L2d9:
            r8 = r5
            r9 = r15
            r11 = r19
            r7 = r20
            r13 = r21
            r12 = r23
            r15 = r10
            r10 = r17
        L2e6:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0     // Catch: java.lang.Throwable -> La6 com.apple.mediaservices.amskit.AMSException -> L37c
            java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> La6 com.apple.mediaservices.amskit.AMSException -> L37c
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Result r0 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result) r0     // Catch: java.lang.Throwable -> La6 com.apple.mediaservices.amskit.AMSException -> L37c
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.getAccount()     // Catch: java.lang.Throwable -> La6 com.apple.mediaservices.amskit.AMSException -> L37c
            if (r0 == 0) goto L300
            r11.f62969a = r0     // Catch: java.lang.Throwable -> La6 com.apple.mediaservices.amskit.AMSException -> L2f7
            goto L300
        L2f7:
            r0 = move-exception
            r17 = r2
            r1 = r14
            r14 = r22
            r2 = 0
            goto L3dd
        L300:
            r0 = r11
            r11 = r7
            r7 = r0
            r0 = r15
            r15 = r10
            r10 = r0
            r0 = r9
            r9 = r13
            r4 = 1
            r13 = r8
            r8 = r12
            r12 = r22
        L30d:
            r14.L$0 = r10     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r14.L$1 = r12     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r14.L$2 = r9     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r14.L$3 = r8     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r14.L$4 = r7     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r14.L$5 = r15     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r14.L$6 = r0     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r14.L$7 = r13     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r14.L$8 = r11     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r5 = 0
            r14.L$9 = r5     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r14.I$0 = r4     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r2 = 5
            r14.label = r2     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            java.lang.Object r2 = r1.acknowledgePendingPurchases(r13, r14)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            if (r2 != r3) goto L32e
        L32d:
            return r3
        L32e:
            r26 = r14
            r14 = r0
            r0 = r2
            r2 = r26
            r26 = r11
            r11 = r7
            r7 = r26
            r26 = r12
            r12 = r8
            r8 = r10
            r10 = r15
            r15 = r26
        L340:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            boolean r5 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            if (r5 == 0) goto L34c
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r0.getValue()     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            goto L36e
        L34c:
            boolean r5 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            if (r5 == 0) goto L376
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            com.apple.mediaservices.amskit.AMSException r0 = r0.getException()     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r5.<init>()     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            java.lang.String r1 = "acknowledgePendingPurchases failed "
            r5.append(r1)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r5.append(r13)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            int r0 = android.util.Log.e(r6, r1, r0)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            Nj.K.c(r0)     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
        L36e:
            r1 = r27
            r5 = r9
            r9 = r14
            r14 = r15
        L373:
            r15 = 1
            goto L1e3
        L376:
            ai.n r0 = new ai.n     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            r0.<init>()     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
            throw r0     // Catch: java.lang.Throwable -> L69 com.apple.mediaservices.amskit.AMSException -> L6c
        L37c:
            r0 = move-exception
            r1 = r14
            r14 = r22
            goto Lac
        L382:
            r0 = move-exception
        L383:
            r14 = r21
            goto L3c2
        L386:
            r0 = move-exception
        L387:
            r2 = 0
            goto L3c6
        L389:
            r0 = move-exception
            r21 = r9
            goto L383
        L38d:
            r0 = move-exception
        L38e:
            r17 = r7
            r19 = r8
            r21 = r9
            r22 = r11
            r23 = r12
            goto L387
        L399:
            r0 = move-exception
            r17 = r7
            r19 = r8
            r21 = r9
            r22 = r11
            r23 = r12
            goto L3c6
        L3a5:
            r0 = move-exception
            r20 = r2
            goto L38e
        L3a9:
            r0 = move-exception
            r20 = r2
            r17 = r7
            r19 = r8
            r21 = r9
            r22 = r11
            goto L387
        L3b5:
            r0 = move-exception
            r20 = r2
            r17 = r7
            r19 = r8
            r21 = r9
            r22 = r11
            r2 = r12
            goto L3c6
        L3c2:
            r9 = r14
        L3c3:
            r15 = r0
            goto L432
        L3c6:
            r9 = r5
            r8 = r10
            r10 = r17
            r11 = r19
            r7 = r20
            r5 = r21
            r12 = r23
            r17 = 4
            goto L3e5
        L3d5:
            r0 = move-exception
            r1 = r2
            r2 = 0
            r17 = 4
            r15 = r8
            r8 = r13
            r13 = r5
        L3dd:
            r5 = r9
            r9 = r8
            r8 = r15
            r15 = r5
            r5 = r13
            r22 = r14
            r14 = r1
        L3e5:
            java.util.Objects.toString(r9)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            r10.add(r0)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            r1 = r27
            r2 = r14
            r9 = r15
            r14 = r22
            goto L373
        L3f2:
            boolean r0 = r10.isEmpty()     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            if (r0 != 0) goto L41f
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r12 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            java.lang.String r13 = "recover purchase token failed"
            java.lang.Object r0 = p042bi.v.b0(r10)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            r15 = r0
            java.lang.Throwable r15 = (java.lang.Throwable) r15     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            r17 = 0
            r14 = 0
            r16 = 2
            r12.<init>(r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            int r0 = r10.size()     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            r1 = 1
        L410:
            if (r1 >= r0) goto L41e
            java.lang.Object r2 = r10.get(r1)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            java.lang.Throwable r2 = (java.lang.Throwable) r2     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            L0.a.g(r12, r2)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            int r1 = r1 + 1
            goto L410
        L41e:
            throw r12     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
        L41f:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$RecoverPurchaseTokenResult r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$RecoverPurchaseTokenResult     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            T r1 = r11.f62969a     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            com.apple.mediaservices.amskit.accounts.MediaAccount r1 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r1     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            if (r4 == 0) goto L429
            r2 = 1
            goto L42a
        L429:
            r2 = 0
        L42a:
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            com.apple.mediaservices.amskit.bindings.Expected r0 = r7.success(r0)     // Catch: java.lang.Throwable -> L201 com.apple.mediaservices.amskit.AMSException -> L205
            goto L44d
        L432:
            com.apple.mediaservices.amskit.AMSException r10 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r11 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r12 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r14 = 0
            r16 = 0
            java.lang.String r13 = "unknown jni error"
            r17 = 40
            r18 = 0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r9.failure(r10)
            goto L44d
        L449:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r9.failure(r0)
        L44d:
            return r0
    }

    public final java.lang.Object showInAppMessages(android.app.Activity r10, p308oi.l<? super p377s6.C6263g.a, kotlin.Unit> r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<p377s6.C6265i>> r12) {
            r9 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.C42521
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$1 r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.C42521) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$1 r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$1
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L60
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r9 = r0.L$1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r9
            java.lang.Object r10 = r0.L$0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r10
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L33 com.apple.mediaservices.amskit.AMSException -> L37
            goto La6
        L33:
            r0 = move-exception
            r9 = r0
            goto Lad
        L37:
            r0 = move-exception
            r9 = r0
            goto Lb0
        L3b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L43:
            java.lang.Object r10 = r0.L$3
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r10
            java.lang.Object r11 = r0.L$2
            com.apple.mediaservices.amskit.bindings.Expected$Companion r11 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r11
            java.lang.Object r2 = r0.L$1
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r4 = r0.L$0
            android.app.Activity r4 = (android.app.Activity) r4
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            goto L7a
        L57:
            r0 = move-exception
            r9 = r0
        L59:
            r5 = r9
            goto Lba
        L5c:
            r0 = move-exception
            r9 = r0
            goto Lcf
        L60:
            p020ai.r.b(r12)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r12 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            r0.L$0 = r10     // Catch: java.lang.Throwable -> Lb2 com.apple.mediaservices.amskit.AMSException -> Lb6
            r0.L$1 = r11     // Catch: java.lang.Throwable -> Lb2 com.apple.mediaservices.amskit.AMSException -> Lb6
            r0.L$2 = r12     // Catch: java.lang.Throwable -> Lb2 com.apple.mediaservices.amskit.AMSException -> Lb6
            r0.L$3 = r12     // Catch: java.lang.Throwable -> Lb2 com.apple.mediaservices.amskit.AMSException -> Lb6
            r0.label = r4     // Catch: java.lang.Throwable -> Lb2 com.apple.mediaservices.amskit.AMSException -> Lb6
            java.lang.Object r2 = r9.requireBillingIsConnected(r0)     // Catch: java.lang.Throwable -> Lb2 com.apple.mediaservices.amskit.AMSException -> Lb6
            if (r2 != r1) goto L76
            goto La3
        L76:
            r4 = r10
            r2 = r11
            r10 = r12
            r11 = r10
        L7a:
            s6.g$a r12 = new s6.g$a     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            r12.<init>()     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            r2.invoke(r12)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            s6.g r2 = new s6.g     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            java.util.HashSet r12 = r12.f75286a     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            r2.<init>(r12)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            Xj.c r12 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            Oj.e r12 = Uj.q.f22955a     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1 r5 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            r6 = 0
            r5.<init>(r9, r4, r2, r6)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.L$0 = r11     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.L$1 = r10     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.L$3 = r6     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            r0.label = r3     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            java.lang.Object r12 = Nj.C1699g.f(r12, r5, r0)     // Catch: java.lang.Throwable -> L57 com.apple.mediaservices.amskit.AMSException -> L5c
            if (r12 != r1) goto La4
        La3:
            return r1
        La4:
            r9 = r10
            r10 = r11
        La6:
            s6.i r12 = (p377s6.C6265i) r12     // Catch: java.lang.Throwable -> L33 com.apple.mediaservices.amskit.AMSException -> L37
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.success(r12)     // Catch: java.lang.Throwable -> L33 com.apple.mediaservices.amskit.AMSException -> L37
            return r9
        Lad:
            r5 = r9
            r11 = r10
            goto Lba
        Lb0:
            r11 = r10
            goto Lcf
        Lb2:
            r0 = move-exception
            r9 = r0
            r11 = r12
            goto L59
        Lb6:
            r0 = move-exception
            r9 = r0
            r11 = r12
            goto Lcf
        Lba:
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r4 = 0
            r6 = 0
            java.lang.String r3 = "unknown jni error"
            r7 = 40
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r11.failure(r0)
            goto Ld3
        Lcf:
            com.apple.mediaservices.amskit.bindings.Expected r9 = r11.failure(r9)
        Ld3:
            return r9
    }
}
