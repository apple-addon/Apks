package com.apple.android.music.commerce.billing.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001gB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u0004J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J\u0017\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J5\u00108\u001a\u0002072\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020/2\b\u00105\u001a\u0004\u0018\u00010(2\n\b\u0002\u00106\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b8\u00109J\u001a\u0010;\u001a\u0004\u0018\u00010(2\u0006\u0010:\u001a\u00020(H\u0082@¢\u0006\u0004\b;\u0010<J\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>2\u0006\u0010=\u001a\u00020(H\u0082@¢\u0006\u0004\b@\u0010<J\u000f\u0010A\u001a\u00020\u0005H\u0002¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bB\u0010\u0004J#\u0010D\u001a\u00020\u00052\b\u0010C\u001a\u0004\u0018\u00010(2\b\u0010\u0012\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\bF\u0010GJ\u0018\u0010J\u001a\u00020\u00052\u0006\u0010I\u001a\u00020HH\u0082@¢\u0006\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR&\u0010P\u001a\u0012\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R+\u0010^\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020/\u0012\u0006\u0012\u0004\u0018\u00010\u00190O0]8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020\f0]8\u0006¢\u0006\f\n\u0004\bb\u0010_\u001a\u0004\bb\u0010aR\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020/0]8\u0006¢\u0006\f\n\u0004\bc\u0010_\u001a\u0004\bd\u0010aR\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020/0]8\u0006¢\u0006\f\n\u0004\be\u0010_\u001a\u0004\bf\u0010a¨\u0006h"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "Ls6/d;", "Ls6/n;", "<init>", "()V", "", "startConnection", "onBillingServiceDisconnected", "Lcom/android/billingclient/api/d;", "billingResult", "onBillingSetupFinished", "(Lcom/android/billingclient/api/d;)V", "", "isServiceStarted", "()Z", "Landroid/app/Activity;", "activity", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "newSku", "LNj/G;", "viewModelScope", "launchBillingFlow", "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;LNj/G;)V", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "eligibilityResponse", "Landroid/os/Bundle;", "getErrorAsBundle", "(Lcom/apple/android/music/commerce/model/CommerceBaseResponse;)Landroid/os/Bundle;", "", "Ls6/k;", "purchases", "onPurchasesUpdated", "(Lcom/android/billingclient/api/d;Ljava/util/List;)V", "endConnection", "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "getRepository", "()Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "getCommerceApi", "()Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "", "skuId", "Landroid/content/Intent;", "getPlayStoreDeeplinkIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "initBillingService", "retryConnection", "", "code", "isServiceRecoverable", "(I)Z", "fuseSkuDetails", "prorationMode", "currentPurchaseToken", "externalOfferId", "Lcom/android/billingclient/api/c;", "getBillingParams", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;ILjava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/c;", "currentSkuId", "getCurrentPurchaseToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sku", "", "Lcom/apple/android/music/commerce/model/AMPurchase;", "getPurchasesForSku", "printPurchases", "processPurchaseHistory", "currentSku", "processDowngrade", "(Ljava/lang/String;Ljava/lang/String;)V", "processPurchases", "(Ljava/util/List;)V", "", "delay", "checkSubscription", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;", "billingclient", "Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;", "Lkotlin/Pair;", "downgradeDetailsOldVsNew", "Lkotlin/Pair;", "commerceApi", "Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "TAG", "Ljava/lang/String;", "Lcom/android/billingclient/api/a;", "googleBillingClient", "Lcom/android/billingclient/api/a;", "repository", "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "launchScope", "LNj/G;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "pageAction", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getPageAction", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "isReadyLiveData", "purchaseResultLiveData", "getPurchaseResultLiveData", "priceChangeResultLiveData", "getPriceChangeResultLiveData", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleBillingUIInterface implements p377s6.InterfaceC6260d, p377s6.InterfaceC6270n {
    public static final int $stable = 0;
    private static final int BILLING_SERVICE_RESTART_ATTEMPTS_MAX_NUMBER = 2;
    public static final com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.Companion Companion = null;
    private static int billingServiceRestartAttempts;
    private static volatile com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface sInstance;
    private final java.lang.String TAG;
    private com.apple.android.music.commerce.billing.repository.GoogleBillingClient billingclient;
    private com.apple.android.music.commerce.billing.network.CommerceApi commerceApi;
    private kotlin.Pair<java.lang.String, java.lang.String> downgradeDetailsOldVsNew;
    private com.android.billingclient.api.a googleBillingClient;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> isReadyLiveData;
    private Nj.G launchScope;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> pageAction;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> priceChangeResultLiveData;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> purchaseResultLiveData;
    private com.apple.android.music.commerce.billing.repository.BillingDataRepository repository;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;", "", "<init>", "()V", "sInstance", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "getInstance", "BILLING_SERVICE_RESTART_ATTEMPTS_MAX_NUMBER", "", "billingServiceRestartAttempts", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface getInstance() {
                r2 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getSInstance$cp()
                if (r0 != 0) goto L1d
                monitor-enter(r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getSInstance$cp()     // Catch: java.lang.Throwable -> L17
                if (r0 != 0) goto L19
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface     // Catch: java.lang.Throwable -> L17
                r1 = 0
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L17
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$setSInstance$cp(r0)     // Catch: java.lang.Throwable -> L17
                goto L19
            L17:
                r0 = move-exception
                goto L1b
            L19:
                monitor-exit(r2)
                return r0
            L1b:
                monitor-exit(r2)
                throw r0
            L1d:
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$checkSubscription$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface", f = "GoogleBillingUIInterface.kt", l = {472, 473}, m = "checkSubscription")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface this$0;

        public AnonymousClass1(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.AnonymousClass1> r2) {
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
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r3 = r2.this$0
                r0 = 0
                java.lang.Object r2 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$checkSubscription(r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getCurrentPurchaseToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface", f = "GoogleBillingUIInterface.kt", l = {288}, m = "getCurrentPurchaseToken")
    public static final class C33541 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface this$0;

        public C33541(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33541> r2) {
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
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getCurrentPurchaseToken(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getPurchasesForSku$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface", f = "GoogleBillingUIInterface.kt", l = {301}, m = "getPurchasesForSku")
    public static final class C33551 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface this$0;

        public C33551(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33551> r2) {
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
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getPurchasesForSku(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1", f = "GoogleBillingUIInterface.kt", l = {174, 181, 187}, m = "invokeSuspend")
    public static final class C33561 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.apple.android.music.commerce.model.FuseSkuDetails $newSku;
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface this$0;

        public C33561(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, com.apple.android.music.commerce.model.FuseSkuDetails r2, android.app.Activity r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33561> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$newSku = r2
                r0.$activity = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1 r3 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r2.this$0
                com.apple.android.music.commerce.model.FuseSkuDetails r1 = r2.$newSku
                android.app.Activity r2 = r2.$activity
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33561) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
                r20 = this;
                r7 = r20
                fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r7.label
                r11 = 0
                r12 = 0
                java.lang.String r1 = "commerceApi"
                r2 = 3
                r3 = 2
                r4 = 1
                if (r0 == 0) goto L43
                if (r0 == r4) goto L3d
                if (r0 == r3) goto L2d
                if (r0 != r2) goto L25
                java.lang.Object r0 = r7.L$1
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r1 = r7.L$0
                java.lang.String r1 = (java.lang.String) r1
                p020ai.r.b(r21)
                r3 = r0
                r0 = r21
                goto L112
            L25:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2d:
                java.lang.Object r0 = r7.L$1
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r3 = r7.L$0
                com.apple.android.music.commerce.model.CommerceOffersResponse r3 = (com.apple.android.music.commerce.model.CommerceOffersResponse) r3
                p020ai.r.b(r21)
                r4 = r3
                r3 = r21
                goto Lc2
            L3d:
                p020ai.r.b(r21)
                r0 = r21
                goto L6d
            L43:
                p020ai.r.b(r21)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r7.this$0
                com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getPageAction()
                kotlin.Pair r5 = new kotlin.Pair
                java.lang.Integer r6 = new java.lang.Integer
                r8 = 103(0x67, float:1.44E-43)
                r6.<init>(r8)
                r5.<init>(r6, r12)
                r0.postValue(r5)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r7.this$0
                com.apple.android.music.commerce.billing.network.CommerceApi r0 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getCommerceApi$p(r0)
                if (r0 == 0) goto L287
                r7.label = r4
                java.lang.Object r0 = r0.getOffers(r7)
                if (r0 != r10) goto L6d
                goto L110
            L6d:
                com.apple.android.music.commerce.model.CommerceOffersResponse r0 = (com.apple.android.music.commerce.model.CommerceOffersResponse) r0
                if (r0 == 0) goto L237
                J7.c[] r4 = r0.getErrors()
                if (r4 != 0) goto L237
                java.lang.String r4 = r0.getError()
                if (r4 != 0) goto L237
                com.apple.android.music.commerce.model.UserInfo r4 = r0.getUserInfo()
                if (r4 == 0) goto L8e
                com.apple.android.music.commerce.model.PartnerSubscriptionInfo r4 = r4.getPartnerSubscriptionInfo()
                if (r4 == 0) goto L8e
                java.lang.String r4 = r4.getCurrentSkuId()
                goto L8f
            L8e:
                r4 = r12
            L8f:
                com.apple.android.music.commerce.model.FuseSkuDetails r5 = r7.$newSku
                int r5 = r5.getProrationMode()
                if (r5 <= 0) goto Le1
                if (r4 == 0) goto Le1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r5 = r7.this$0
                com.apple.android.music.commerce.model.UserInfo r6 = r0.getUserInfo()
                if (r6 == 0) goto Lac
                com.apple.android.music.commerce.model.PartnerSubscriptionInfo r6 = r6.getPartnerSubscriptionInfo()
                if (r6 == 0) goto Lac
                java.lang.String r6 = r6.getCurrentSkuId()
                goto Lad
            Lac:
                r6 = r12
            Lad:
                kotlin.jvm.internal.l.d(r6)
                r7.L$0 = r0
                r7.L$1 = r4
                r7.label = r3
                java.lang.Object r3 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getCurrentPurchaseToken(r5, r6, r7)
                if (r3 != r10) goto Lbd
                goto L110
            Lbd:
                r19 = r4
                r4 = r0
                r0 = r19
            Lc2:
                java.lang.String r3 = (java.lang.String) r3
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r5 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r5)
                if (r4 == 0) goto Lda
                com.apple.android.music.commerce.model.UserInfo r4 = r4.getUserInfo()
                if (r4 == 0) goto Lda
                com.apple.android.music.commerce.model.PartnerSubscriptionInfo r4 = r4.getPartnerSubscriptionInfo()
                if (r4 == 0) goto Lda
                r4.getCurrentSkuId()
            Lda:
                com.apple.android.music.commerce.model.FuseSkuDetails r4 = r7.$newSku
                r4.getExternalOfferId()
                r13 = r0
                goto Le3
            Le1:
                r13 = r4
                r3 = r12
            Le3:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r7.this$0
                com.apple.android.music.commerce.billing.network.CommerceApi r0 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getCommerceApi$p(r0)
                if (r0 == 0) goto L233
                com.apple.android.music.commerce.model.FuseSkuDetails r1 = r7.$newSku
                java.lang.String r1 = r1.getSku()
                com.apple.android.music.commerce.model.FuseSkuDetails r4 = r7.$newSku
                int r4 = r4.getProrationMode()
                com.apple.android.music.commerce.model.FuseSkuDetails r5 = r7.$newSku
                java.lang.String r5 = r5.getExternalOfferId()
                r7.L$0 = r13
                r7.L$1 = r3
                r7.label = r2
                r8 = 48
                r9 = 0
                r2 = r4
                r4 = r5
                r5 = 0
                r6 = 0
                java.lang.Object r0 = com.apple.android.music.commerce.billing.network.CommerceApi.DefaultImpls.verifyEligibility$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto L111
            L110:
                return r10
            L111:
                r1 = r13
            L112:
                com.apple.android.music.commerce.model.CommerceBaseResponse r0 = (com.apple.android.music.commerce.model.CommerceBaseResponse) r0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r2 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r2)
                java.util.Objects.toString(r0)
                if (r0 == 0) goto L1b7
                J7.c[] r2 = r0.getErrors()
                if (r2 != 0) goto L1b7
                java.lang.String r2 = r0.getError()
                if (r2 != 0) goto L1b7
                com.apple.android.music.commerce.model.FuseSkuDetails r0 = r7.$newSku
                int r0 = r0.getProrationMode()
                r2 = 6
                if (r0 != r2) goto L14f
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r0)
                com.apple.android.music.commerce.model.FuseSkuDetails r0 = r7.$newSku
                r0.getSku()
                if (r1 == 0) goto L14f
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r7.this$0
                kotlin.Pair r2 = new kotlin.Pair
                com.apple.android.music.commerce.model.FuseSkuDetails r4 = r7.$newSku
                java.lang.String r4 = r4.getSku()
                r2.<init>(r1, r4)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$setDowngradeDetailsOldVsNew$p(r0, r2)
            L14f:
                com.apple.android.music.commerce.model.FuseSkuDetails r0 = r7.$newSku
                int r0 = r0.getProrationMode()
                if (r0 <= 0) goto L188
                if (r3 != 0) goto L188
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r0)
                com.apple.android.music.commerce.model.FuseSkuDetails r0 = r7.$newSku
                r0.getProrationMode()
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r7.this$0
                java.lang.String r3 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r0)
                com.apple.android.music.commerce.model.FuseSkuDetails r0 = r7.$newSku
                int r0 = r0.getProrationMode()
                java.lang.String r1 = "launchBillingFlow: unable to get currentPurchaseToken for prorationMode: "
                java.lang.String r2 = ". Dropping purchase"
                java.lang.String r4 = J3.C1358q.d(r0, r1, r2)
                W6.a r1 = R6.b.f16945b
                if (r1 != 0) goto L17c
                goto L183
            L17c:
                r6 = 0
                r2 = 5
                r5 = 0
                int r11 = r1.a(r2, r3, r4, r5, r6)
            L183:
                Nj.K.c(r11)
                goto L284
            L188:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r7.this$0
                com.apple.android.music.commerce.model.FuseSkuDetails r1 = r7.$newSku
                int r2 = r1.getProrationMode()
                com.apple.android.music.commerce.model.FuseSkuDetails r4 = r7.$newSku
                java.lang.String r4 = r4.getExternalOfferId()
                com.android.billingclient.api.c r0 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getBillingParams(r0, r1, r2, r3, r4)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r1)
                java.util.Objects.toString(r0)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r7.this$0
                com.android.billingclient.api.a r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getGoogleBillingClient$p(r1)
                if (r1 == 0) goto L1b1
                android.app.Activity r2 = r7.$activity
                r1.c(r2, r0)
                goto L284
            L1b1:
                java.lang.String r0 = "googleBillingClient"
                kotlin.jvm.internal.l.m(r0)
                throw r12
            L1b7:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r7.this$0
                android.os.Bundle r1 = r1.getErrorAsBundle(r0)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r2 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r2)
                java.util.Objects.toString(r1)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r2 = r7.this$0
                java.lang.String r15 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r2)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "launchBillingFlow:eligibilityResponse error. posting dialog with error "
                r2.<init>(r3)
                r2.append(r1)
                java.lang.String r16 = r2.toString()
                W6.a r13 = R6.b.f16945b
                if (r13 != 0) goto L1de
                goto L1e6
            L1de:
                r18 = 0
                r14 = 5
                r17 = 0
                r13.a(r14, r15, r16, r17, r18)
            L1e6:
                r2 = 105(0x69, float:1.47E-43)
                if (r1 == 0) goto L1fe
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r7.this$0
                com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getPageAction()
                kotlin.Pair r3 = new kotlin.Pair
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r2)
                r3.<init>(r4, r1)
                r0.postValue(r3)
                goto L230
            L1fe:
                if (r0 == 0) goto L204
                J7.c[] r12 = r0.getErrors()
            L204:
                if (r12 == 0) goto L230
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
                r3 = 2132018363(0x7f1404bb, float:1.967503E38)
                java.lang.String r1 = r1.getString(r3)
                java.lang.String r3 = "dialog_message"
                r0.putString(r3, r1)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r7.this$0
                com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = r1.getPageAction()
                kotlin.Pair r3 = new kotlin.Pair
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r2)
                r3.<init>(r4, r0)
                r1.postValue(r3)
            L230:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                goto L284
            L233:
                kotlin.jvm.internal.l.m(r1)
                throw r12
            L237:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r1)
                if (r0 == 0) goto L241
                r0.getErrors()
            L241:
                if (r0 == 0) goto L246
                r0.getError()
            L246:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r7.this$0
                java.lang.String r4 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r1)
                if (r0 == 0) goto L253
                J7.c[] r1 = r0.getErrors()
                goto L254
            L253:
                r1 = r12
            L254:
                if (r0 == 0) goto L25a
                java.lang.String r12 = r0.getError()
            L25a:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "launchBillingFlow: commerceResp null or error "
                r0.<init>(r2)
                r0.append(r1)
                java.lang.String r1 = "/"
                r0.append(r1)
                r0.append(r12)
                java.lang.String r1 = ".. Dropping purchase"
                r0.append(r1)
                java.lang.String r5 = r0.toString()
                W6.a r2 = R6.b.f16945b
                if (r2 != 0) goto L27a
                goto L281
            L27a:
                r7 = 0
                r3 = 5
                r6 = 0
                int r11 = r2.a(r3, r4, r5, r6, r7)
            L281:
                Nj.K.c(r11)
            L284:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L287:
                kotlin.jvm.internal.l.m(r1)
                throw r12
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1", f = "GoogleBillingUIInterface.kt", l = {403}, m = "invokeSuspend")
    public static final class C33571 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface this$0;

        public C33571(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33571> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1 r1 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33571) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2b
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r5 = r4.this$0
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r5 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getRepository$p(r5)
                r1 = 0
                if (r5 == 0) goto L53
                r4.label = r2
                r3 = 0
                java.lang.Object r5 = com.apple.android.music.commerce.billing.repository.BillingDataRepository.queryPurchases$default(r5, r3, r4, r2, r1)
                if (r5 != r0) goto L2b
                return r0
            L2b:
                com.apple.android.music.commerce.model.AMPurchase$PurchaseResult r5 = (com.apple.android.music.commerce.model.AMPurchase.PurchaseResult) r5
                if (r5 == 0) goto L50
                java.util.List r5 = r5.getPurchaseList()
                if (r5 == 0) goto L50
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r4 = r4.this$0
                java.util.Iterator r5 = r5.iterator()
            L3d:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L50
                java.lang.Object r0 = r5.next()
                com.apple.android.music.commerce.model.AMPurchase r0 = (com.apple.android.music.commerce.model.AMPurchase) r0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r4)
                r0.getOriginalJson()
                goto L3d
            L50:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L53:
                java.lang.String r4 = "repository"
                kotlin.jvm.internal.l.m(r4)
                throw r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1", f = "GoogleBillingUIInterface.kt", l = {431}, m = "invokeSuspend")
    public static final class C33581 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $currentSku;
        final /* synthetic */ java.lang.String $newSku;
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface this$0;

        public C33581(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33581> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$currentSku = r2
                r0.$newSku = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1 r3 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r2.this$0
                java.lang.String r1 = r2.$currentSku
                java.lang.String r2 = r2.$newSku
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33581) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L16
                if (r1 != r3) goto Le
                p020ai.r.b(r6)
                goto L2e
            Le:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L16:
                p020ai.r.b(r6)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r6 = r5.this$0
                com.apple.android.music.commerce.billing.network.CommerceApi r6 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getCommerceApi$p(r6)
                if (r6 == 0) goto L45
                java.lang.String r1 = r5.$currentSku
                java.lang.String r4 = r5.$newSku
                r5.label = r3
                java.lang.Object r6 = r6.changeSku(r1, r4, r5)
                if (r6 != r0) goto L2e
                return r0
            L2e:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r5 = r5.this$0
                com.apple.android.music.viewmodel.SingleLiveEventObservable r5 = r5.getPageAction()
                kotlin.Pair r6 = new kotlin.Pair
                java.lang.Integer r0 = new java.lang.Integer
                r1 = 2
                r0.<init>(r1)
                r6.<init>(r0, r2)
                r5.postValue(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L45:
                java.lang.String r5 = "commerceApi"
                kotlin.jvm.internal.l.m(r5)
                throw r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1", f = "GoogleBillingUIInterface.kt", l = {417}, m = "invokeSuspend")
    public static final class C33591 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface this$0;

        public C33591(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33591> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1 r1 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33591) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r4 = r3.this$0
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r4 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getRepository$p(r4)
                if (r4 == 0) goto L51
                r3.label = r2
                java.lang.Object r4 = r4.queryPurchases(r2, r3)
                if (r4 != r0) goto L29
                return r0
            L29:
                com.apple.android.music.commerce.model.AMPurchase$PurchaseResult r4 = (com.apple.android.music.commerce.model.AMPurchase.PurchaseResult) r4
                if (r4 == 0) goto L4e
                java.util.List r4 = r4.getPurchaseHistoryRecordList()
                if (r4 == 0) goto L4e
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r3 = r3.this$0
                java.util.Iterator r4 = r4.iterator()
            L3b:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L4e
                java.lang.Object r0 = r4.next()
                s6.l r0 = (p377s6.C6268l) r0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r3)
                r0.getClass()
                goto L3b
            L4e:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L51:
                java.lang.String r3 = "repository"
                kotlin.jvm.internal.l.m(r3)
                r3 = 0
                throw r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1", f = "GoogleBillingUIInterface.kt", l = {443, 463}, m = "invokeSuspend")
    public static final class C33601 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.util.List<p377s6.C6267k> $purchases;
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface this$0;

        public C33601(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, java.util.List<p377s6.C6267k> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33601> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$purchases = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1 r2 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r1.this$0
                java.util.List<s6.k> r1 = r1.$purchases
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33601) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r11)
                goto Ld5
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                p020ai.r.b(r11)
                goto L43
            L1e:
                p020ai.r.b(r11)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r11 = r10.this$0
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r11 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getRepository$p(r11)
                if (r11 == 0) goto Ld8
                com.apple.android.music.commerce.model.mappers.DataListMapper r1 = new com.apple.android.music.commerce.model.mappers.DataListMapper
                com.apple.android.music.commerce.model.mappers.GooglePurchaseMapper r5 = new com.apple.android.music.commerce.model.mappers.GooglePurchaseMapper
                r5.<init>()
                r1.<init>(r5)
                java.util.List<s6.k> r5 = r10.$purchases
                java.util.List r1 = r1.map(r5)
                r10.label = r3
                java.lang.Object r11 = r11.updatePurchaseToken(r1, r10)
                if (r11 != r0) goto L43
                goto Lc1
            L43:
                java.util.List r11 = (java.util.List) r11
                kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
                r1.<init>()
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r5 = r10.this$0
                java.util.Iterator r11 = r11.iterator()
            L52:
                boolean r6 = r11.hasNext()
                if (r6 == 0) goto Lac
                java.lang.Object r6 = r11.next()
                com.apple.android.music.commerce.model.UpdateTokenResponse r6 = (com.apple.android.music.commerce.model.UpdateTokenResponse) r6
                if (r6 == 0) goto L65
                java.lang.String r7 = r6.getError()
                goto L66
            L65:
                r7 = r4
            L66:
                if (r7 != 0) goto L78
                if (r6 == 0) goto L6f
                J7.c[] r7 = r6.getErrors()
                goto L70
            L6f:
                r7 = r4
            L70:
                if (r7 == 0) goto L75
                int r7 = r7.length
                if (r7 != 0) goto L78
            L75:
                r1.f62965a = r3
                goto L52
            L78:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r5)
                if (r6 == 0) goto L80
                r6.getError()
            L80:
                if (r6 == 0) goto L85
                r6.getErrors()
            L85:
                if (r6 == 0) goto L8a
                r6.getResponseCode()
            L8a:
                if (r6 == 0) goto L91
                java.lang.Integer r7 = r6.getResponseCode()
                goto L92
            L91:
                r7 = r4
            L92:
                if (r7 == 0) goto L52
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent r7 = new com.apple.android.music.figarometrics.events.BuyConfirmedEvent
                com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r8 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE
                java.lang.Integer r6 = r6.getResponseCode()
                java.lang.String r9 = "null cannot be cast to non-null type kotlin.Int"
                kotlin.jvm.internal.l.e(r6, r9)
                int r6 = r6.intValue()
                r7.<init>(r8, r6)
                com.apple.android.music.metrics.b.s(r7)
                goto L52
            Lac:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r11 = r10.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$getTAG$p(r11)
                boolean r11 = r1.f62965a
                if (r11 == 0) goto Lc2
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r11 = r10.this$0
                r10.label = r2
                r1 = 20000(0x4e20, double:9.8813E-320)
                java.lang.Object r10 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.access$checkSubscription(r11, r1, r10)
                if (r10 != r0) goto Ld5
            Lc1:
                return r0
            Lc2:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r10 = r10.this$0
                com.apple.android.music.viewmodel.SingleLiveEventObservable r10 = r10.getPageAction()
                kotlin.Pair r11 = new kotlin.Pair
                java.lang.Integer r0 = new java.lang.Integer
                r0.<init>(r3)
                r11.<init>(r0, r4)
                r10.postValue(r11)
            Ld5:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            Ld8:
                java.lang.String r10 = "repository"
                kotlin.jvm.internal.l.m(r10)
                throw r4
        }
    }

    static {
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$Companion r0 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.Companion = r0
            r0 = 8
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.$stable = r0
            return
    }

    private GoogleBillingUIInterface() {
            r1 = this;
            r1.<init>()
            java.lang.Class<com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface> r0 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.class
            java.lang.String r0 = r0.getName()
            r1.TAG = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            r1.pageAction = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            r1.isReadyLiveData = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            r1.purchaseResultLiveData = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            r1.priceChangeResultLiveData = r0
            r1.initBillingService()
            return
    }

    public /* synthetic */ GoogleBillingUIInterface(kotlin.jvm.internal.C5263g r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.Object access$checkSubscription(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0, long r1, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.checkSubscription(r1, r3)
            return r0
    }

    public static final /* synthetic */ com.android.billingclient.api.c access$getBillingParams(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0, com.apple.android.music.commerce.model.FuseSkuDetails r1, int r2, java.lang.String r3, java.lang.String r4) {
            com.android.billingclient.api.c r0 = r0.getBillingParams(r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.commerce.billing.network.CommerceApi access$getCommerceApi$p(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0) {
            com.apple.android.music.commerce.billing.network.CommerceApi r0 = r0.commerceApi
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getCurrentPurchaseToken(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0, java.lang.String r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.getCurrentPurchaseToken(r1, r2)
            return r0
    }

    public static final /* synthetic */ com.android.billingclient.api.a access$getGoogleBillingClient$p(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0) {
            com.android.billingclient.api.a r0 = r0.googleBillingClient
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getPurchasesForSku(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0, java.lang.String r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.getPurchasesForSku(r1, r2)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.commerce.billing.repository.BillingDataRepository access$getRepository$p(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0) {
            com.apple.android.music.commerce.billing.repository.BillingDataRepository r0 = r0.repository
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface access$getSInstance$cp() {
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.sInstance
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ void access$setDowngradeDetailsOldVsNew$p(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0, kotlin.Pair r1) {
            r0.downgradeDetailsOldVsNew = r1
            return
    }

    public static final /* synthetic */ void access$setSInstance$cp(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0) {
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.sInstance = r0
            return
    }

    private final java.lang.Object checkSubscription(long r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$checkSubscription$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$checkSubscription$1 r0 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$checkSubscription$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L36
            if (r1 == r2) goto L32
            if (r1 != r3) goto L2a
            p020ai.r.b(r4)
            goto L50
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            p020ai.r.b(r4)
            goto L42
        L36:
            p020ai.r.b(r4)
            r0.label = r2
            java.lang.Object r4 = Nj.S.b(r5, r0)
            if (r4 != r7) goto L42
            goto L4f
        L42:
            Qb.a r4 = Qb.a.f15781a
            r0.label = r3
            r4.getClass()
            java.lang.Object r4 = Qb.a.d(r4, r2, r0, r3)
            if (r4 != r7) goto L50
        L4f:
            return r7
        L50:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    private final com.android.billingclient.api.c getBillingParams(com.apple.android.music.commerce.model.FuseSkuDetails r9, int r10, java.lang.String r11, java.lang.String r12) {
            r8 = this;
            com.android.billingclient.api.c$a r0 = new com.android.billingclient.api.c$a
            r0.<init>()
            com.android.billingclient.api.c$c$a r1 = new com.android.billingclient.api.c$c$a
            r1.<init>()
            r2 = 0
            r1.f37671c = r2
            r3 = 1
            r1.f37670b = r3
            r0.f37662b = r1
            com.apple.android.music.commerce.billing.repository.GoogleBillingClient r1 = r8.billingclient
            if (r1 == 0) goto L114
            boolean r1 = r1.isProductTypeFeatureSupported()
            if (r1 != r3) goto L114
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Objects.toString(r9)
            boolean r4 = r9 instanceof com.apple.android.music.commerce.model.GoogleProductDetails
            r5 = 0
            if (r4 == 0) goto L2c
            com.apple.android.music.commerce.model.GoogleProductDetails r9 = (com.apple.android.music.commerce.model.GoogleProductDetails) r9
            goto L2d
        L2c:
            r9 = r5
        L2d:
            if (r9 == 0) goto L99
            com.android.billingclient.api.e$d r4 = r9.offerToPresentToUser(r12)
            if (r4 == 0) goto L38
            java.lang.String r4 = r4.f37705c
            goto L39
        L38:
            r4 = r5
        L39:
            if (r4 == 0) goto L8f
            com.android.billingclient.api.c$b$a r4 = new com.android.billingclient.api.c$b$a
            r4.<init>()
            com.android.billingclient.api.e r6 = r9.getProductDetails()
            r4.f37665a = r6
            com.android.billingclient.api.e$a r7 = r6.a()
            if (r7 == 0) goto L5d
            com.android.billingclient.api.e$a r7 = r6.a()
            r7.getClass()
            com.android.billingclient.api.e$a r6 = r6.a()
            java.lang.String r6 = r6.f37692d
            if (r6 == 0) goto L5d
            r4.f37666b = r6
        L5d:
            com.android.billingclient.api.e$d r6 = r9.offerToPresentToUser(r12)
            if (r6 == 0) goto L66
            java.lang.String r6 = r6.f37705c
            goto L67
        L66:
            r6 = r5
        L67:
            kotlin.jvm.internal.l.d(r6)
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L87
            r4.f37666b = r6
            com.android.billingclient.api.e r6 = r4.f37665a
            if (r6 == 0) goto L7f
            com.android.billingclient.api.c$b r6 = new com.android.billingclient.api.c$b
            r6.<init>(r4)
            r1.add(r6)
            goto L96
        L7f:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "ProductDetails is required for constructing ProductDetailsParams."
            r8.<init>(r9)
            throw r8
        L87:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "offerToken can not be empty"
            r8.<init>(r9)
            throw r8
        L8f:
            com.android.billingclient.api.e$d r4 = r9.offerToPresentToUser(r12)
            java.util.Objects.toString(r4)
        L96:
            r9.toString()
        L99:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>(r1)
            r0.f37661a = r9
            java.lang.String r9 = r8.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "getBillingParams: using prorationmode = "
            r1.<init>(r4)
            r1.append(r10)
            java.lang.String r4 = ", currentPurchaseToken "
            r1.append(r4)
            r1.append(r11)
            java.lang.String r4 = ", , devChosenOffer: "
            r1.append(r4)
            r1.append(r12)
            java.lang.String r12 = r1.toString()
            R6.b.f(r9, r12, r2)
            if (r10 <= 0) goto L10d
            if (r11 == 0) goto Lc8
            goto Lc9
        Lc8:
            r11 = r5
        Lc9:
            boolean r8 = android.text.TextUtils.isEmpty(r11)
            if (r8 == 0) goto Ld5
            boolean r8 = android.text.TextUtils.isEmpty(r5)
            if (r8 != 0) goto Ld6
        Ld5:
            r2 = r3
        Ld6:
            boolean r8 = android.text.TextUtils.isEmpty(r5)
            if (r2 == 0) goto Le7
            if (r8 == 0) goto Ldf
            goto Le7
        Ldf:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Please provide Old SKU purchase information(token/id) or original external transaction id, not both."
            r8.<init>(r9)
            throw r8
        Le7:
            if (r2 != 0) goto Lf4
            if (r8 != 0) goto Lec
            goto Lf4
        Lec:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Old SKU purchase information(token/id) or original external transaction id must be provided."
            r8.<init>(r9)
            throw r8
        Lf4:
            com.android.billingclient.api.c$c r8 = new com.android.billingclient.api.c$c
            r8.<init>()
            r8.f37667a = r11
            r8.f37668b = r10
            com.android.billingclient.api.c$c$a r9 = new com.android.billingclient.api.c$c$a
            r9.<init>()
            java.lang.String r10 = r8.f37667a
            r9.f37669a = r10
            int r8 = r8.f37668b
            r9.f37671c = r8
            r0.f37662b = r9
            goto L114
        L10d:
            java.lang.String r8 = r8.TAG
            java.lang.String r9 = "getBillingParams: 0 proration mode. not setting prorationmode/oldSku.. act as fresh purchase"
            R6.b.f(r8, r9, r2)
        L114:
            com.android.billingclient.api.c r8 = r0.a()
            return r8
    }

    public static /* synthetic */ com.android.billingclient.api.c getBillingParams$default(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0, com.apple.android.music.commerce.model.FuseSkuDetails r1, int r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.Object r6) {
            r5 = r5 & 8
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            com.android.billingclient.api.c r0 = r0.getBillingParams(r1, r2, r3, r4)
            return r0
    }

    private final java.lang.Object getCurrentPurchaseToken(java.lang.String r7, kotlin.coroutines.Continuation<? super java.lang.String> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33541
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getCurrentPurchaseToken$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33541) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getCurrentPurchaseToken$1 r0 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getCurrentPurchaseToken$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r6 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface) r6
            p020ai.r.b(r8)
            goto L48
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            p020ai.r.b(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r8 = r6.getPurchasesForSku(r7, r0)
            if (r8 != r1) goto L48
            return r1
        L48:
            java.util.List r8 = (java.util.List) r8
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L84
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L56
            goto L84
        L56:
            java.lang.String r0 = r6.TAG
            r0 = 0
            java.lang.Object r1 = r8.get(r0)
            com.apple.android.music.commerce.model.AMPurchase r1 = (com.apple.android.music.commerce.model.AMPurchase) r1
            r1.getPurchaseToken()
            java.lang.String r6 = r6.TAG
            java.lang.Object r1 = r8.get(r0)
            com.apple.android.music.commerce.model.AMPurchase r1 = (com.apple.android.music.commerce.model.AMPurchase) r1
            java.lang.String r1 = r1.getPurchaseToken()
            java.lang.String r2 = "getCurrentPurchaseToken: for skuId "
            java.lang.String r3 = " returning "
            java.lang.String r7 = J4.C1480w1.d(r2, r7, r3, r1)
            R6.b.f(r6, r7, r0)
            java.lang.Object r6 = r8.get(r0)
            com.apple.android.music.commerce.model.AMPurchase r6 = (com.apple.android.music.commerce.model.AMPurchase) r6
            java.lang.String r6 = r6.getPurchaseToken()
            return r6
        L84:
            java.lang.String r2 = r6.TAG
            java.lang.String r6 = "getCurrentPurchaseToken:for skuID "
            java.lang.String r8 = ": currentlyHeldSubscriptions is null or empty.. nothing to return "
            java.lang.String r3 = F9.j.c(r6, r7, r8)
            W6.a r0 = R6.b.f16945b
            if (r0 != 0) goto L93
            goto L99
        L93:
            r5 = 0
            r1 = 5
            r4 = 0
            r0.a(r1, r2, r3, r4, r5)
        L99:
            r6 = 0
            return r6
    }

    public static final com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface getInstance() {
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$Companion r0 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.Companion
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.getInstance()
            return r0
    }

    private final java.lang.Object getPurchasesForSku(java.lang.String r11, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.commerce.model.AMPurchase>> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33551
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getPurchasesForSku$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33551) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getPurchasesForSku$1 r0 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getPurchasesForSku$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 != r5) goto L32
            java.lang.Object r10 = r0.L$1
            r11 = r10
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r10 = r0.L$0
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r10 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface) r10
            p020ai.r.b(r12)
            goto L4e
        L32:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3a:
            p020ai.r.b(r12)
            com.apple.android.music.commerce.billing.repository.BillingDataRepository r12 = r10.repository
            if (r12 == 0) goto L13c
            r0.L$0 = r10
            r0.L$1 = r11
            r0.label = r5
            java.lang.Object r12 = com.apple.android.music.commerce.billing.repository.BillingDataRepository.queryPurchases$default(r12, r4, r0, r5, r3)
            if (r12 != r1) goto L4e
            return r1
        L4e:
            com.apple.android.music.commerce.model.AMPurchase$PurchaseResult r12 = (com.apple.android.music.commerce.model.AMPurchase.PurchaseResult) r12
            if (r12 == 0) goto L57
            com.apple.android.music.commerce.model.AMBillingResult r0 = r12.getBillingResult()
            goto L58
        L57:
            r0 = r3
        L58:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r0 == 0) goto L119
            java.lang.Integer r2 = r0.getResponseCode()
            if (r2 != 0) goto L67
            goto L119
        L67:
            int r2 = r2.intValue()
            if (r2 != 0) goto L119
            java.lang.String r0 = r10.TAG
            java.util.List r0 = r12.getPurchaseList()
            if (r0 == 0) goto L7e
            int r0 = r0.size()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r0)
        L7e:
            java.util.List r12 = r12.getPurchaseList()
            if (r12 == 0) goto L136
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L8a:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L136
            java.lang.Object r0 = r12.next()
            com.apple.android.music.commerce.model.AMPurchase r0 = (com.apple.android.music.commerce.model.AMPurchase) r0
            java.util.List r2 = r0.getSkuList()
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto La2
            boolean r2 = r2.isEmpty()
        La2:
            java.util.List r2 = r0.getSkuList()
            if (r2 == 0) goto Lb1
            int r2 = r2.size()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r2)
        Lb1:
            java.lang.String r2 = r10.TAG
            java.util.List r6 = r0.getSkuList()
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto Lc4
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto Lc2
            goto Lc4
        Lc2:
            r6 = r4
            goto Lc5
        Lc4:
            r6 = r5
        Lc5:
            java.util.List r7 = r0.getSkuList()
            if (r7 == 0) goto Ld5
            int r7 = r7.size()
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r7)
            goto Ld6
        Ld5:
            r8 = r3
        Ld6:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "getPurchasesForSku: foreach "
            r7.<init>(r9)
            r7.append(r0)
            java.lang.String r9 = " isnullorempty? "
            r7.append(r9)
            r7.append(r6)
            java.lang.String r6 = " size = "
            r7.append(r6)
            r7.append(r8)
            java.lang.String r6 = r7.toString()
            R6.b.f(r2, r6, r4)
            java.util.List r2 = r0.getSkuList()
            if (r2 == 0) goto L8a
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L103:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L8a
            java.lang.Object r6 = r2.next()
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = kotlin.jvm.internal.l.c(r6, r11)
            if (r6 == 0) goto L103
            r1.add(r0)
            goto L103
        L119:
            java.lang.String r11 = r10.TAG
            if (r0 == 0) goto L121
            java.lang.String r3 = r0.getDebugMessage()
        L121:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "getPurchasesForSku: Problem getting purchases: "
            r12.<init>(r0)
            r12.append(r3)
            java.lang.String r12 = r12.toString()
            int r11 = android.util.Log.e(r11, r12)
            Nj.K.c(r11)
        L136:
            java.lang.String r10 = r10.TAG
            r1.toString()
            return r1
        L13c:
            java.lang.String r10 = "repository"
            kotlin.jvm.internal.l.m(r10)
            throw r3
    }

    private final void initBillingService() {
            r4 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            com.android.billingclient.api.a$a r1 = new com.android.billingclient.api.a$a
            r1.<init>(r0)
            Bh.b r0 = new Bh.b
            r2 = 11
            r0.<init>(r2)
            r1.f37622a = r0
            r1.f37624c = r4
            com.android.billingclient.api.b r0 = r1.a()
            r4.googleBillingClient = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r1 = com.apple.android.music.utils.C4153i.v(r1)
            J7.b.f9237c = r1
            java.lang.Class<J7.b> r1 = J7.b.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            monitor-enter(r1)
            J7.b r2 = J7.b.f9238d     // Catch: java.lang.Throwable -> L3f
            if (r2 != 0) goto L41
            J7.b r2 = new J7.b     // Catch: java.lang.Throwable -> L3f
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L3f
            J7.b.f9238d = r2     // Catch: java.lang.Throwable -> L3f
            goto L41
        L3f:
            r4 = move-exception
            goto L77
        L41:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r1)
            J7.b r0 = J7.b.f9238d
            r1 = 0
            if (r0 == 0) goto L71
            r4.commerceApi = r0
            com.apple.android.music.commerce.billing.repository.GoogleBillingClient r0 = new com.apple.android.music.commerce.billing.repository.GoogleBillingClient
            com.android.billingclient.api.a r2 = r4.googleBillingClient
            if (r2 == 0) goto L6b
            r0.<init>(r2)
            r4.billingclient = r0
            com.apple.android.music.commerce.billing.repository.BillingDataRepository r2 = new com.apple.android.music.commerce.billing.repository.BillingDataRepository
            com.apple.android.music.commerce.billing.network.CommerceApi r3 = r4.commerceApi
            if (r3 == 0) goto L65
            r2.<init>(r0, r3)
            r4.repository = r2
            r4.startConnection()
            return
        L65:
            java.lang.String r4 = "commerceApi"
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L6b:
            java.lang.String r4 = "googleBillingClient"
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L71:
            java.lang.String r4 = "INSTANCE"
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L77:
            monitor-exit(r1)
            throw r4
    }

    private final boolean isServiceRecoverable(int r1) {
            r0 = this;
            r0 = -1
            if (r1 == r0) goto Lc
            r0 = 6
            if (r1 == r0) goto Lc
            r0 = 12
            if (r1 == r0) goto Lc
            r0 = 0
            return r0
        Lc:
            r0 = 1
            return r0
    }

    private final void printPurchases() {
            r3 = this;
            Nj.G r0 = r3.launchScope
            if (r0 == 0) goto Lb
            boolean r0 = Nj.H.g(r0)
            if (r0 != 0) goto Lb
            goto L19
        Lb:
            Nj.G r0 = r3.launchScope
            if (r0 == 0) goto L19
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1 r1 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L19:
            return
    }

    private final void processDowngrade(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            Nj.G r0 = r3.launchScope
            if (r0 == 0) goto Lb
            boolean r0 = Nj.H.g(r0)
            if (r0 != 0) goto Lb
            goto L19
        Lb:
            Nj.G r0 = r3.launchScope
            if (r0 == 0) goto L19
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1 r1 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L19:
            return
    }

    private final void processPurchaseHistory() {
            r3 = this;
            Nj.G r0 = r3.launchScope
            if (r0 == 0) goto Lb
            boolean r0 = Nj.H.g(r0)
            if (r0 != 0) goto Lb
            goto L19
        Lb:
            Nj.G r0 = r3.launchScope
            if (r0 == 0) goto L19
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1 r1 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L19:
            return
    }

    private final void processPurchases(java.util.List<p377s6.C6267k> r4) {
            r3 = this;
            r4.size()
            Nj.G r0 = r3.launchScope
            if (r0 == 0) goto Le
            boolean r0 = Nj.H.g(r0)
            if (r0 != 0) goto Le
            return
        Le:
            Nj.k0 r0 = Nj.C1708k0.f13636a
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1 r1 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final void retryConnection() {
            r2 = this;
            int r0 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.billingServiceRestartAttempts
            r1 = 2
            if (r0 < r1) goto L13
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = r2.isReadyLiveData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.postValue(r1)
            r2.endConnection()
            r2 = 0
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.sInstance = r2
            return
        L13:
            int r0 = r0 + 1
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.billingServiceRestartAttempts = r0
            r2.startConnection()
            return
    }

    public final void endConnection() {
            r0 = this;
            com.android.billingclient.api.a r0 = r0.googleBillingClient
            if (r0 == 0) goto L8
            r0.b()
            return
        L8:
            java.lang.String r0 = "googleBillingClient"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final com.apple.android.music.commerce.billing.network.CommerceApi getCommerceApi() {
            r0 = this;
            com.apple.android.music.commerce.billing.network.CommerceApi r0 = r0.commerceApi
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "commerceApi"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final android.os.Bundle getErrorAsBundle(com.apple.android.music.commerce.model.CommerceBaseResponse r2) {
            r1 = this;
            r1 = 0
            if (r2 == 0) goto L8
            java.lang.String r0 = r2.getUserPresentableError()
            goto L9
        L8:
            r0 = r1
        L9:
            if (r0 == 0) goto L19
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r0 = "dialog_message"
            java.lang.String r2 = r2.getUserPresentableError()
            r1.putString(r0, r2)
        L19:
            return r1
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> getPageAction() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> r0 = r0.pageAction
            return r0
    }

    public final android.content.Intent getPlayStoreDeeplinkIntent(java.lang.String r3) {
            r2 = this;
            java.lang.String r2 = "skuId"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r2 = r2.getPackageName()
            java.lang.String r0 = "getPackageName(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "https://play.google.com/store/account/subscriptions?package="
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = "&sku="
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            android.net.Uri r2 = android.net.Uri.parse(r2)
            java.lang.String r3 = "parse(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r2.toString()
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r3.<init>(r0, r2)
            return r3
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> getPriceChangeResultLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> r0 = r0.priceChangeResultLiveData
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> getPurchaseResultLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> r0 = r0.purchaseResultLiveData
            return r0
    }

    public final com.apple.android.music.commerce.billing.repository.BillingDataRepository getRepository() {
            r0 = this;
            com.apple.android.music.commerce.billing.repository.BillingDataRepository r0 = r0.repository
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "repository"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> isReadyLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = r0.isReadyLiveData
            return r0
    }

    public final boolean isServiceStarted() {
            r0 = this;
            com.android.billingclient.api.a r0 = r0.googleBillingClient
            if (r0 == 0) goto Lb
            com.android.billingclient.api.b r0 = (com.android.billingclient.api.b) r0
            boolean r0 = r0.J()
            return r0
        Lb:
            java.lang.String r0 = "googleBillingClient"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final void launchBillingFlow(android.app.Activity r4, com.apple.android.music.commerce.model.FuseSkuDetails r5, Nj.G r6) {
            r3 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "newSku"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "viewModelScope"
            kotlin.jvm.internal.l.g(r6, r0)
            r5.getSku()
            r5.getProrationMode()
            boolean r0 = Nj.H.g(r6)
            if (r0 != 0) goto L1c
            return
        L1c:
            r3.launchScope = r6
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1 r1 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1
            r2 = 0
            r1.<init>(r3, r5, r4, r2)
            r3 = 2
            Nj.C1699g.c(r6, r0, r2, r1, r3)
            return
    }

    @Override // p377s6.InterfaceC6260d
    public void onBillingServiceDisconnected() {
            r0 = this;
            r0.retryConnection()
            return
    }

    @Override // p377s6.InterfaceC6260d
    public void onBillingSetupFinished(com.android.billingclient.api.d r5) {
            r4 = this;
            java.lang.String r0 = "billingResult"
            kotlin.jvm.internal.l.g(r5, r0)
            com.android.billingclient.api.a r0 = r4.googleBillingClient
            r1 = 0
            java.lang.String r2 = "googleBillingClient"
            if (r0 == 0) goto L62
            r3 = r0
            com.android.billingclient.api.b r3 = (com.android.billingclient.api.b) r3
            r3.J()
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r3 = r4.isReadyLiveData
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r3)
            com.apple.android.music.commerce.billing.repository.GoogleBillingClient r0 = r4.billingclient
            if (r0 == 0) goto L21
            r0.isProductTypeFeatureSupported()
        L21:
            int r5 = r5.f37672a
            if (r5 != 0) goto L3d
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r5 = r4.isReadyLiveData
            com.android.billingclient.api.a r4 = r4.googleBillingClient
            if (r4 == 0) goto L39
            com.android.billingclient.api.b r4 = (com.android.billingclient.api.b) r4
            boolean r4 = r4.J()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r5.postValue(r4)
            return
        L39:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L3d:
            boolean r5 = r4.isServiceRecoverable(r5)
            if (r5 == 0) goto L47
            r4.retryConnection()
            return
        L47:
            r4.endConnection()
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r5 = r4.isReadyLiveData
            com.android.billingclient.api.a r4 = r4.googleBillingClient
            if (r4 == 0) goto L5e
            com.android.billingclient.api.b r4 = (com.android.billingclient.api.b) r4
            boolean r4 = r4.J()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r5.postValue(r4)
            return
        L5e:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L62:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // p377s6.InterfaceC6270n
    public void onPurchasesUpdated(com.android.billingclient.api.d r4, java.util.List<p377s6.C6267k> r5) {
            r3 = this;
            java.lang.String r0 = "billingResult"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            int r0 = r4.f37672a
            java.lang.String r1 = r4.f37674c
            java.lang.String r2 = "getDebugMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> r1 = r3.purchaseResultLiveData
            int r4 = r4.f37672a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.postValue(r4)
            r4 = -2
            r1 = 104(0x68, float:1.46E-43)
            r2 = 0
            if (r0 == r4) goto Le5
            r4 = 5
            if (r0 == r4) goto Le5
            r4 = 7
            if (r0 == r4) goto Ld0
            if (r0 == 0) goto L55
            r4 = 1
            if (r0 == r4) goto L40
            com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> r3 = r3.pageAction
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r4.<init>(r5, r2)
            r3.postValue(r4)
            return
        L40:
            r3.printPurchases()
            r3.processPurchaseHistory()
            com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> r3 = r3.pageAction
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r4.<init>(r5, r2)
            r3.postValue(r4)
            return
        L55:
            java.util.Objects.toString(r5)
            if (r5 != 0) goto L63
            kotlin.Pair<java.lang.String, java.lang.String> r4 = r3.downgradeDetailsOldVsNew
            java.util.Objects.toString(r4)
            r3.processPurchaseHistory()
            goto Lbe
        L63:
            r4 = 0
            java.lang.Object r0 = p042bi.v.e0(r4, r5)
            s6.k r0 = (p377s6.C6267k) r0
            if (r0 == 0) goto L77
            java.util.ArrayList r0 = r0.b()
            java.lang.Object r4 = p042bi.v.e0(r4, r0)
            java.lang.String r4 = (java.lang.String) r4
            goto L78
        L77:
            r4 = r2
        L78:
            kotlin.Pair<java.lang.String, java.lang.String> r0 = r3.downgradeDetailsOldVsNew
            if (r0 == 0) goto L83
            java.lang.Object r0 = r0.getFirst()
            java.lang.String r0 = (java.lang.String) r0
            goto L84
        L83:
            r0 = r2
        L84:
            boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
            kotlin.Pair<java.lang.String, java.lang.String> r0 = r3.downgradeDetailsOldVsNew
            java.util.Objects.toString(r0)
            if (r4 == 0) goto Lbb
            kotlin.Pair<java.lang.String, java.lang.String> r4 = r3.downgradeDetailsOldVsNew
            if (r4 == 0) goto L9a
            java.lang.Object r4 = r4.getFirst()
            java.lang.String r4 = (java.lang.String) r4
            goto L9b
        L9a:
            r4 = r2
        L9b:
            kotlin.Pair<java.lang.String, java.lang.String> r5 = r3.downgradeDetailsOldVsNew
            if (r5 == 0) goto La6
            java.lang.Object r5 = r5.getSecond()
            java.lang.String r5 = (java.lang.String) r5
            goto La7
        La6:
            r5 = r2
        La7:
            r3.processDowngrade(r4, r5)
            r3.downgradeDetailsOldVsNew = r2
            com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> r4 = r3.pageAction
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r5.<init>(r0, r2)
            r4.postValue(r5)
            goto Lbe
        Lbb:
            r3.processPurchases(r5)
        Lbe:
            ja.a1 r4 = p202ja.a1.f60659a
            r4.getClass()
            ja.E0 r4 = p202ja.a1.j()
            O2.e$a<java.lang.String> r5 = p202ja.a1.f60670m
            r4.h(r5, r2)
            r3.printPurchases()
            return
        Ld0:
            r3.printPurchases()
            r3.processPurchaseHistory()
            com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> r3 = r3.pageAction
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r4.<init>(r5, r2)
            r3.postValue(r4)
            return
        Le5:
            r3.printPurchases()
            r3.processPurchaseHistory()
            com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> r3 = r3.pageAction
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r4.<init>(r5, r2)
            r3.postValue(r4)
            return
    }

    public final void startConnection() {
            r4 = this;
            com.android.billingclient.api.a r0 = r4.googleBillingClient
            r1 = 0
            java.lang.String r2 = "googleBillingClient"
            if (r0 == 0) goto L33
            r3 = r0
            com.android.billingclient.api.b r3 = (com.android.billingclient.api.b) r3
            r3.J()
            java.util.Objects.toString(r0)
            com.android.billingclient.api.a r0 = r4.googleBillingClient
            if (r0 == 0) goto L2f
            com.android.billingclient.api.b r0 = (com.android.billingclient.api.b) r0
            boolean r0 = r0.J()
            if (r0 != 0) goto L2e
            boolean r0 = r4.isServiceStarted()
            if (r0 != 0) goto L2e
            com.android.billingclient.api.a r0 = r4.googleBillingClient
            if (r0 == 0) goto L2a
            r0.f(r4)
            return
        L2a:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L2e:
            return
        L2f:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L33:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }
}
