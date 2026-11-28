package com.apple.android.music.commerce.billing.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\nJ#\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r0\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J)\u0010(\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0016¢\u0006\u0004\b*\u0010\u0018J\r\u0010+\u001a\u00020\u0016¢\u0006\u0004\b+\u0010\u0018J\u0015\u0010-\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u001f¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0016¢\u0006\u0004\b/\u0010\u0018J\r\u00100\u001a\u00020\u0016¢\u0006\u0004\b0\u0010\u0018J\u0015\u00102\u001a\u00020\u00162\u0006\u00101\u001a\u00020&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0016H\u0014¢\u0006\u0004\b4\u0010\u0018J\u0019\u00106\u001a\u0004\u0018\u00010!2\b\u00105\u001a\u0004\u0018\u00010&¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\u00162\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\u00162\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0018\u0010@\u001a\u00020\u00162\u0006\u0010=\u001a\u00020<H\u0082@¢\u0006\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010G\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u00103R\"\u0010L\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010C\u001a\u0004\bM\u0010\u001b\"\u0004\bN\u0010OR\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010PR\u0014\u0010Q\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\b0S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\b\t\u0010VR\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00078\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010\nR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00110\u00078\u0006¢\u0006\f\n\u0004\bZ\u0010X\u001a\u0004\b[\u0010\nR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020&0\u00078\u0006¢\u0006\f\n\u0004\b\\\u0010X\u001a\u0004\b]\u0010\nR\"\u0010^\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010C\u001a\u0004\b_\u0010\u001b\"\u0004\b`\u0010O¨\u0006a"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "getOffersLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "getDefaultOfferLiveData", "Lkotlin/Pair;", "", "Landroid/os/Bundle;", "getPageAction", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getSkuDetailsLiveData", "", "getIsReadyLiveData", "getPurchaseResultLiveData", "", "restartService", "()V", "getPCResultLiveData", "isServiceStarted", "()Z", "params", "launchPCFlow", "(Landroid/os/Bundle;)V", "", "sku", "Landroid/content/Intent;", "getPlayStoreIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "Landroid/app/Activity;", "activity", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "newSku", "launchBillingFlow", "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V", "getCommerceOffers", "getOffersToDisplay", "skuId", "getOffersToDetailsWithSkuId", "(Ljava/lang/String;)V", "refreshOffers", "closePage", "offer", "updateUserSelectedOffer", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V", "onCleared", "purchasedSku", "getResultIntent", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Landroid/content/Intent;", "Landroidx/lifecycle/C;", "lifecycleOwner", "checkForPendingPanamaTasks", "(Landroidx/lifecycle/C;)V", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "googleBilling", "doPanamaHouseKeeping", "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V", "ackPendingPurchasesIfAny", "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFreshBuy", "Z", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "unidaysResponse", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "selectedOffer", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "getSelectedOffer", "()Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "setSelectedOffer", "purchaseSuccessful", "getPurchaseSuccessful", "setPurchaseSuccessful", "(Z)V", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "TAG", "Ljava/lang/String;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "offersLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "defaultOffersLiveData", "Landroidx/lifecycle/MutableLiveData;", "getDefaultOffersLiveData", "googleSkuDetailsLiveData", "getGoogleSkuDetailsLiveData", "userSelectedOfferLiveData", "getUserSelectedOfferLiveData", "continuePurchaseAfterAuth", "getContinuePurchaseAfterAuth", "setContinuePurchaseAfterAuth", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleBillingViewModel extends androidx.lifecycle.AndroidViewModel implements com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private boolean continuePurchaseAfterAuth;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.CommerceOffer> defaultOffersLiveData;
    private com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface googleBilling;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> googleSkuDetailsLiveData;
    private boolean isFreshBuy;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.commerce.model.CommerceOffersResponse> offersLiveData;
    private boolean purchaseSuccessful;
    private com.apple.android.music.commerce.model.FuseSkuDetails selectedOffer;
    private com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse unidaysResponse;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetails> userSelectedOfferLiveData;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus[] r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r1 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_PRE_VERIFIED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r1 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.NON_STUDENT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r1 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_VERIFIED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r1 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_NEEDS_VERIFICATION     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel", f = "GoogleBillingViewModel.kt", l = {347}, m = "ackPendingPurchasesIfAny")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel this$0;

        public AnonymousClass1(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.AnonymousClass1> r2) {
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
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$ackPendingPurchasesIfAny(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2", f = "GoogleBillingViewModel.kt", l = {346}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface $googleBilling;
        final /* synthetic */ kotlin.jvm.internal.B $purchasesAcked;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel this$0;

        public AnonymousClass2(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1, kotlin.jvm.internal.B r2, com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.AnonymousClass2> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$purchasesAcked = r2
                r0.$googleBilling = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2 r3 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r2.this$0
                kotlin.jvm.internal.B r1 = r2.$purchasesAcked
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r2 = r2.$googleBilling
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.AnonymousClass2) r0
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
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r4 = r4.L$0
                kotlin.jvm.internal.B r4 = (kotlin.jvm.internal.B) r4
                p020ai.r.b(r5)
                goto L37
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r5 = r4.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r5)
                kotlin.jvm.internal.B r5 = r4.$purchasesAcked
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r4.$googleBilling
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r1 = r1.getRepository()
                r4.L$0 = r5
                r4.label = r2
                java.lang.Object r4 = r1.ackPurchases(r4)
                if (r4 != r0) goto L34
                return r0
            L34:
                r3 = r5
                r5 = r4
                r4 = r3
            L37:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                r4.f62965a = r5
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1", f = "GoogleBillingViewModel.kt", l = {307, 315, 326, 333}, m = "invokeSuspend")
    public static final class C33611 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface $googleBilling;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel this$0;

        public C33611(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1, com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33611> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$googleBilling = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1 r2 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r1.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r1.$googleBilling
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33611) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 0
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L34
                if (r1 == r6) goto L30
                if (r1 == r5) goto L28
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                p020ai.r.b(r8)
                goto Lf6
            L18:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L20:
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> L25
                goto Le7
            L25:
                r8 = move-exception
                goto Ld8
            L28:
                java.lang.Object r1 = r7.L$0
                java.lang.String r1 = (java.lang.String) r1
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> L25
                goto L7a
            L30:
                p020ai.r.b(r8)     // Catch: java.io.IOException -> L5b
                goto L57
            L34:
                p020ai.r.b(r8)
                Qb.a r8 = Qb.a.f15781a
                r8.getClass()
                boolean r8 = Qb.a.h()
                if (r8 == 0) goto Le7
                ja.a1 r8 = p202ja.a1.f60659a     // Catch: java.io.IOException -> L5b
                r7.label = r6     // Catch: java.io.IOException -> L5b
                r8.getClass()     // Catch: java.io.IOException -> L5b
                ja.E0 r8 = p202ja.a1.j()     // Catch: java.io.IOException -> L5b
                O2.e$a<java.lang.String> r1 = p202ja.a1.f60670m     // Catch: java.io.IOException -> L5b
                java.lang.Object r8 = r8.f(r1, r7)     // Catch: java.io.IOException -> L5b
                if (r8 != r0) goto L57
                goto Lf5
            L57:
                java.lang.String r8 = (java.lang.String) r8     // Catch: java.io.IOException -> L5b
                r1 = r8
                goto L61
            L5b:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r8 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r8)
                r1 = r2
            L61:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r8 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r8)
                if (r1 == 0) goto Le7
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r8 = r7.$googleBilling     // Catch: java.lang.Exception -> L25
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r8 = r8.getRepository()     // Catch: java.lang.Exception -> L25
                r7.L$0 = r1     // Catch: java.lang.Exception -> L25
                r7.label = r5     // Catch: java.lang.Exception -> L25
                java.lang.Object r8 = r8.querySkuDetails(r7)     // Catch: java.lang.Exception -> L25
                if (r8 != r0) goto L7a
                goto Lf5
            L7a:
                com.apple.android.music.commerce.model.FuseSkuDetailsResponse r8 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r8     // Catch: java.lang.Exception -> L25
                if (r8 == 0) goto L83
                java.lang.String r8 = r8.getCurrentSkuId()     // Catch: java.lang.Exception -> L25
                goto L84
            L83:
                r8 = r2
            L84:
                com.apple.android.music.pushnotifications.PendingDialog r1 = com.apple.android.music.utils.B0.h(r1)     // Catch: java.lang.Exception -> L25
                if (r1 == 0) goto L8f
                com.apple.android.music.model.notifications.Payload r1 = r1.getPayload()     // Catch: java.lang.Exception -> L25
                goto L90
            L8f:
                r1 = r2
            L90:
                boolean r5 = r1 instanceof com.apple.android.music.model.notifications.PUPayload     // Catch: java.lang.Exception -> L25
                if (r5 == 0) goto L97
                com.apple.android.music.model.notifications.PUPayload r1 = (com.apple.android.music.model.notifications.PUPayload) r1     // Catch: java.lang.Exception -> L25
                goto L98
            L97:
                r1 = r2
            L98:
                if (r1 == 0) goto L9f
                java.lang.String r1 = r1.getPriceChangeSkuId()     // Catch: java.lang.Exception -> L25
                goto La0
            L9f:
                r1 = r2
            La0:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r5 = r7.this$0     // Catch: java.lang.Exception -> L25
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r5)     // Catch: java.lang.Exception -> L25
                if (r1 == 0) goto Lb6
                boolean r8 = r1.equals(r8)     // Catch: java.lang.Exception -> L25
                if (r8 != r6) goto Lb6
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r8 = r7.this$0     // Catch: java.lang.Exception -> L25
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r8)     // Catch: java.lang.Exception -> L25
                com.apple.android.music.pushnotifications.PushNotificationsHandler.showPendingPriceChangeDialog()     // Catch: java.lang.Exception -> L25
                goto Le7
            Lb6:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r8 = r7.this$0     // Catch: java.lang.Exception -> L25
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r8)     // Catch: java.lang.Exception -> L25
                ja.a1 r8 = p202ja.a1.f60659a     // Catch: java.lang.Exception -> L25
                r7.L$0 = r2     // Catch: java.lang.Exception -> L25
                r7.label = r4     // Catch: java.lang.Exception -> L25
                r8.getClass()     // Catch: java.lang.Exception -> L25
                ja.E0 r8 = p202ja.a1.j()     // Catch: java.lang.Exception -> L25
                O2.e$a<java.lang.String> r1 = p202ja.a1.f60670m     // Catch: java.lang.Exception -> L25
                java.lang.Object r8 = r8.g(r1, r2, r7)     // Catch: java.lang.Exception -> L25
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED     // Catch: java.lang.Exception -> L25
                if (r8 != r1) goto Ld3
                goto Ld5
            Ld3:
                kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L25
            Ld5:
                if (r8 != r0) goto Le7
                goto Lf5
            Ld8:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r7.this$0
                java.lang.String r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r1)
                java.lang.String r4 = "doPanamaHouseKeeping: exception trying to calculate sku for priceChange: "
                int r8 = android.util.Log.e(r1, r4, r8)
                Nj.K.c(r8)
            Le7:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r8 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r7.$googleBilling
                r7.L$0 = r2
                r7.label = r3
                java.lang.Object r7 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$ackPendingPurchasesIfAny(r8, r1, r7)
                if (r7 != r0) goto Lf6
            Lf5:
                return r0
            Lf6:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1", f = "GoogleBillingViewModel.kt", l = {199}, m = "invokeSuspend")
    public static final class C33621 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel this$0;

        public C33621(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33621> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1 r0 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33621) r0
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
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r0 = r3.L$0
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r4)     // Catch: java.io.IOException -> L4e
                goto L37
            L11:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L19:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.L$0
                Nj.G r4 = (Nj.G) r4
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r3.this$0     // Catch: java.io.IOException -> L4e
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getGoogleBilling$p(r1)     // Catch: java.io.IOException -> L4e
                com.apple.android.music.commerce.billing.network.CommerceApi r1 = r1.getCommerceApi()     // Catch: java.io.IOException -> L4e
                r3.L$0 = r4     // Catch: java.io.IOException -> L4e
                r3.label = r2     // Catch: java.io.IOException -> L4e
                java.lang.Object r1 = r1.getOffers(r3)     // Catch: java.io.IOException -> L4e
                if (r1 != r0) goto L35
                return r0
            L35:
                r0 = r4
                r4 = r1
            L37:
                com.apple.android.music.commerce.model.CommerceOffersResponse r4 = (com.apple.android.music.commerce.model.CommerceOffersResponse) r4     // Catch: java.io.IOException -> L4e
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r3.this$0     // Catch: java.io.IOException -> L4e
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r1)     // Catch: java.io.IOException -> L4e
                java.util.Objects.toString(r0)     // Catch: java.io.IOException -> L4e
                java.util.Objects.toString(r4)     // Catch: java.io.IOException -> L4e
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r3.this$0     // Catch: java.io.IOException -> L4e
                androidx.lifecycle.MutableLiveData r0 = r0.getOffersLiveData()     // Catch: java.io.IOException -> L4e
                r0.postValue(r4)     // Catch: java.io.IOException -> L4e
                goto L5d
            L4e:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r4)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r3 = r3.this$0
                androidx.lifecycle.MutableLiveData r3 = r3.getOffersLiveData()
                r4 = 0
                r3.postValue(r4)
            L5d:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1", f = "GoogleBillingViewModel.kt", l = {229}, m = "invokeSuspend")
    public static final class C33631 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $skuId;
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel this$0;

        public C33631(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33631> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$skuId = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1 r2 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r1.this$0
                java.lang.String r1 = r1.$skuId
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33631) r0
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
                p020ai.r.b(r4)     // Catch: java.io.IOException -> L43
                goto L2d
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.this$0     // Catch: java.io.IOException -> L43
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r4 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getGoogleBilling$p(r4)     // Catch: java.io.IOException -> L43
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r4 = r4.getRepository()     // Catch: java.io.IOException -> L43
                java.lang.String r1 = r3.$skuId     // Catch: java.io.IOException -> L43
                r3.label = r2     // Catch: java.io.IOException -> L43
                java.lang.Object r4 = r4.querySkuDetails(r1, r3)     // Catch: java.io.IOException -> L43
                if (r4 != r0) goto L2d
                return r0
            L2d:
                com.apple.android.music.commerce.model.FuseSkuDetailsResponse r4 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r4     // Catch: java.io.IOException -> L43
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r3.this$0     // Catch: java.io.IOException -> L43
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r0)     // Catch: java.io.IOException -> L43
                java.util.Objects.toString(r4)     // Catch: java.io.IOException -> L43
                if (r4 == 0) goto L56
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r3.this$0     // Catch: java.io.IOException -> L43
                androidx.lifecycle.MutableLiveData r0 = r0.getGoogleSkuDetailsLiveData()     // Catch: java.io.IOException -> L43
                r0.postValue(r4)     // Catch: java.io.IOException -> L43
                goto L56
            L43:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r4)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r3 = r3.this$0
                androidx.lifecycle.MutableLiveData r3 = r3.getGoogleSkuDetailsLiveData()
                com.apple.android.music.commerce.model.FuseSkuDetailsResponse r4 = new com.apple.android.music.commerce.model.FuseSkuDetailsResponse
                r4.<init>()
                r3.postValue(r4)
            L56:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1", f = "GoogleBillingViewModel.kt", l = {213}, m = "invokeSuspend")
    public static final class C33641 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel this$0;

        public C33641(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33641> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1 r1 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33641) r0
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
                p020ai.r.b(r4)     // Catch: java.io.IOException -> L41
                goto L2b
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.this$0     // Catch: java.io.IOException -> L41
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r4 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getGoogleBilling$p(r4)     // Catch: java.io.IOException -> L41
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r4 = r4.getRepository()     // Catch: java.io.IOException -> L41
                r3.label = r2     // Catch: java.io.IOException -> L41
                java.lang.Object r4 = r4.querySkuDetails(r3)     // Catch: java.io.IOException -> L41
                if (r4 != r0) goto L2b
                return r0
            L2b:
                com.apple.android.music.commerce.model.FuseSkuDetailsResponse r4 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r4     // Catch: java.io.IOException -> L41
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r3.this$0     // Catch: java.io.IOException -> L41
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r0)     // Catch: java.io.IOException -> L41
                java.util.Objects.toString(r4)     // Catch: java.io.IOException -> L41
                if (r4 == 0) goto L54
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r3.this$0     // Catch: java.io.IOException -> L41
                androidx.lifecycle.MutableLiveData r0 = r0.getGoogleSkuDetailsLiveData()     // Catch: java.io.IOException -> L41
                r0.postValue(r4)     // Catch: java.io.IOException -> L41
                goto L54
            L41:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r4)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r3 = r3.this$0
                androidx.lifecycle.MutableLiveData r3 = r3.getGoogleSkuDetailsLiveData()
                com.apple.android.music.commerce.model.FuseSkuDetailsResponse r4 = new com.apple.android.music.commerce.model.FuseSkuDetailsResponse
                r4.<init>()
                r3.postValue(r4)
            L54:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1", f = "GoogleBillingViewModel.kt", l = {172, 175}, m = "invokeSuspend")
    public static final class C33651 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.apple.android.music.commerce.model.FuseSkuDetails $newSku;
        final /* synthetic */ android.os.Bundle $params;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel this$0;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1", f = "GoogleBillingViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class C04821 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ android.app.Activity $activity;
            final /* synthetic */ com.apple.android.music.commerce.model.FuseSkuDetails $newSku;
            int label;
            final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel this$0;

            public C04821(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1, android.app.Activity r2, com.apple.android.music.commerce.model.FuseSkuDetails r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33651.C04821> r4) {
                    r0 = this;
                    r0.this$0 = r1
                    r0.$activity = r2
                    r0.$newSku = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1 r3 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1
                    com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r2.this$0
                    android.app.Activity r1 = r2.$activity
                    com.apple.android.music.commerce.model.FuseSkuDetails r2 = r2.$newSku
                    r3.<init>(r0, r1, r2, r4)
                    return r3
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33651.C04821) r0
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
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                    r2 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r0 = r2.label
                    if (r0 != 0) goto L3b
                    p020ai.r.b(r3)
                    com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r3 = r2.this$0
                    com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r3)
                    java.lang.Thread r3 = java.lang.Thread.currentThread()
                    r3.getName()
                    com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r3 = r2.this$0
                    Qb.a r0 = Qb.a.f15781a
                    r0.getClass()
                    boolean r0 = Qb.a.h()
                    r0 = r0 ^ 1
                    com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$setFreshBuy$p(r3, r0)
                    com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r3 = r2.this$0
                    com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r3 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getGoogleBilling$p(r3)
                    android.app.Activity r0 = r2.$activity
                    com.apple.android.music.commerce.model.FuseSkuDetails r1 = r2.$newSku
                    com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r2 = r2.this$0
                    u3.a r2 = androidx.lifecycle.c0.a(r2)
                    r3.launchBillingFlow(r0, r1, r2)
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
                L3b:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                    r2.<init>(r3)
                    throw r2
            }
        }

        public C33651(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1, android.os.Bundle r2, android.app.Activity r3, com.apple.android.music.commerce.model.FuseSkuDetails r4, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33651> r5) {
                r0 = this;
                r0.this$0 = r1
                r0.$params = r2
                r0.$activity = r3
                r0.$newSku = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1 r0 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r6.this$0
                android.os.Bundle r2 = r6.$params
                android.app.Activity r3 = r6.$activity
                com.apple.android.music.commerce.model.FuseSkuDetails r4 = r6.$newSku
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33651) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r8)
                goto Ld8
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                java.lang.Object r1 = r7.L$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel) r1
                p020ai.r.b(r8)
                goto L60
            L22:
                p020ai.r.b(r8)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r8 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r8)
                android.os.Bundle r8 = r7.$params
                if (r8 == 0) goto L35
                java.lang.String r1 = "pageParams"
                java.io.Serializable r8 = r8.getSerializable(r1)
                goto L36
            L35:
                r8 = r4
            L36:
                boolean r1 = r8 instanceof java.util.HashMap
                if (r1 == 0) goto L3d
                java.util.HashMap r8 = (java.util.HashMap) r8
                goto L3e
            L3d:
                r8 = r4
            L3e:
                if (r8 == 0) goto L4a
                java.lang.String r1 = "type"
                java.lang.String r5 = "0"
                java.lang.Object r1 = r8.put(r1, r5)
                java.lang.String r1 = (java.lang.String) r1
            L4a:
                java.lang.String r1 = "x-android-apple-music-source"
                java.lang.String r5 = "GooglePlay"
                java.util.HashMap r1 = J3.B.b(r1, r5)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r5 = r7.this$0
                r7.L$0 = r5
                r7.label = r3
                java.lang.Object r8 = r5.updateUnidaysStatus(r1, r8, r7)
                if (r8 != r0) goto L5f
                goto Lab
            L5f:
                r1 = r5
            L60:
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r8 = (com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse) r8
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$setUnidaysResponse$p(r1, r8)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r8 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r8)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r8 = r7.this$0
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r8 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getUnidaysResponse$p(r8)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r7.this$0
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getUnidaysResponse$p(r1)
                if (r1 == 0) goto L81
                int r1 = r1.getStatus()
                java.lang.Integer r3 = new java.lang.Integer
                r3.<init>(r1)
            L81:
                java.util.Objects.toString(r8)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r8 = r7.this$0
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r8 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getUnidaysResponse$p(r8)
                if (r8 == 0) goto Lac
                int r8 = r8.getStatus()
                if (r8 != 0) goto Lac
                Xj.c r8 = Nj.Y.f13596a
                Oj.e r8 = Uj.q.f22955a
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1 r1 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r3 = r7.this$0
                android.app.Activity r5 = r7.$activity
                com.apple.android.music.commerce.model.FuseSkuDetails r6 = r7.$newSku
                r1.<init>(r3, r5, r6, r4)
                r7.L$0 = r4
                r7.label = r2
                java.lang.Object r7 = Nj.C1699g.f(r8, r1, r7)
                if (r7 != r0) goto Ld8
            Lab:
                return r0
            Lac:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r8 = r7.this$0
                androidx.lifecycle.MutableLiveData r8 = r8.getPageAction()
                kotlin.Pair r0 = new kotlin.Pair
                java.lang.Integer r1 = new java.lang.Integer
                r2 = 105(0x69, float:1.47E-43)
                r1.<init>(r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r2 = r7.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r2 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getGoogleBilling$p(r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r7 = r7.this$0
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r7 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getUnidaysResponse$p(r7)
                android.os.Bundle r7 = r2.getErrorAsBundle(r7)
                if (r7 != 0) goto Ld2
                android.os.Bundle r7 = new android.os.Bundle
                r7.<init>()
            Ld2:
                r0.<init>(r1, r7)
                r8.postValue(r0)
            Ld8:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1", f = "GoogleBillingViewModel.kt", l = {108, 124}, m = "invokeSuspend")
    public static final class C33661 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ android.os.Bundle $params;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel this$0;

        public C33661(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1, android.os.Bundle r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33661> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$params = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1 r2 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r1.this$0
                android.os.Bundle r1 = r1.$params
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33661) r0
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
                r2 = 0
                r3 = 5
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L23
                if (r1 == r5) goto L1f
                if (r1 != r4) goto L17
                java.lang.Object r0 = r10.L$0
                com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r0
                p020ai.r.b(r11)     // Catch: java.io.IOException -> L13f
                goto Lf7
            L17:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1f:
                p020ai.r.b(r11)     // Catch: java.io.IOException -> L13f
                goto L3a
            L23:
                p020ai.r.b(r11)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r11 = r10.this$0     // Catch: java.io.IOException -> L13f
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r11 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getGoogleBilling$p(r11)     // Catch: java.io.IOException -> L13f
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r11 = r11.getRepository()     // Catch: java.io.IOException -> L13f
                r10.label = r5     // Catch: java.io.IOException -> L13f
                java.lang.Object r11 = r11.querySkuDetails(r10)     // Catch: java.io.IOException -> L13f
                if (r11 != r0) goto L3a
                goto Lf5
            L3a:
                com.apple.android.music.commerce.model.FuseSkuDetailsResponse r11 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r11     // Catch: java.io.IOException -> L13f
                kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F     // Catch: java.io.IOException -> L13f
                r1.<init>()     // Catch: java.io.IOException -> L13f
                if (r11 == 0) goto L6c
                java.util.List r6 = r11.getSkuList()     // Catch: java.io.IOException -> L13f
                if (r6 == 0) goto L6c
                java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.io.IOException -> L13f
                java.util.Iterator r6 = r6.iterator()     // Catch: java.io.IOException -> L13f
            L4f:
                boolean r7 = r6.hasNext()     // Catch: java.io.IOException -> L13f
                if (r7 == 0) goto L6c
                java.lang.Object r7 = r6.next()     // Catch: java.io.IOException -> L13f
                com.apple.android.music.commerce.model.FuseSkuDetails r7 = (com.apple.android.music.commerce.model.FuseSkuDetails) r7     // Catch: java.io.IOException -> L13f
                java.lang.String r8 = r11.getCurrentSkuId()     // Catch: java.io.IOException -> L13f
                java.lang.String r9 = r7.getSku()     // Catch: java.io.IOException -> L13f
                boolean r8 = kotlin.jvm.internal.l.c(r8, r9)     // Catch: java.io.IOException -> L13f
                if (r8 == 0) goto L4f
                r1.f62969a = r7     // Catch: java.io.IOException -> L13f
                goto L4f
            L6c:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r6 = r10.this$0     // Catch: java.io.IOException -> L13f
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r6)     // Catch: java.io.IOException -> L13f
                T r6 = r1.f62969a     // Catch: java.io.IOException -> L13f
                com.apple.android.music.commerce.model.FuseSkuDetails r6 = (com.apple.android.music.commerce.model.FuseSkuDetails) r6     // Catch: java.io.IOException -> L13f
                if (r6 == 0) goto L7a
                r6.getSku()     // Catch: java.io.IOException -> L13f
            L7a:
                android.os.Bundle r6 = r10.$params     // Catch: java.io.IOException -> L13f
                java.lang.String r7 = "sku_id"
                if (r6 == 0) goto L83
                r6.getString(r7)     // Catch: java.io.IOException -> L13f
            L83:
                T r6 = r1.f62969a     // Catch: java.io.IOException -> L13f
                if (r6 == 0) goto Ld9
                com.apple.android.music.commerce.model.FuseSkuDetails r6 = (com.apple.android.music.commerce.model.FuseSkuDetails) r6     // Catch: java.io.IOException -> L13f
                java.lang.String r6 = r6.getSku()     // Catch: java.io.IOException -> L13f
                if (r6 == 0) goto Ld9
                android.os.Bundle r8 = r10.$params     // Catch: java.io.IOException -> L13f
                if (r8 == 0) goto L98
                java.lang.String r7 = r8.getString(r7)     // Catch: java.io.IOException -> L13f
                goto L99
            L98:
                r7 = r2
            L99:
                boolean r6 = r6.equals(r7)     // Catch: java.io.IOException -> L13f
                if (r6 != r5) goto Ld9
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r11 = r10.this$0     // Catch: java.io.IOException -> L13f
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r11)     // Catch: java.io.IOException -> L13f
                T r11 = r1.f62969a     // Catch: java.io.IOException -> L13f
                com.apple.android.music.commerce.model.FuseSkuDetails r11 = (com.apple.android.music.commerce.model.FuseSkuDetails) r11     // Catch: java.io.IOException -> L13f
                if (r11 == 0) goto Lad
                r11.getSku()     // Catch: java.io.IOException -> L13f
            Lad:
                android.os.Bundle r11 = new android.os.Bundle     // Catch: java.io.IOException -> L13f
                r11.<init>()     // Catch: java.io.IOException -> L13f
                java.lang.String r0 = "price_change_sku"
                T r1 = r1.f62969a     // Catch: java.io.IOException -> L13f
                kotlin.jvm.internal.l.d(r1)     // Catch: java.io.IOException -> L13f
                com.apple.android.music.commerce.model.FuseSkuDetails r1 = (com.apple.android.music.commerce.model.FuseSkuDetails) r1     // Catch: java.io.IOException -> L13f
                java.lang.String r1 = r1.getSku()     // Catch: java.io.IOException -> L13f
                r11.putString(r0, r1)     // Catch: java.io.IOException -> L13f
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r10.this$0     // Catch: java.io.IOException -> L13f
                androidx.lifecycle.MutableLiveData r0 = r0.getPageAction()     // Catch: java.io.IOException -> L13f
                kotlin.Pair r1 = new kotlin.Pair     // Catch: java.io.IOException -> L13f
                java.lang.Integer r2 = new java.lang.Integer     // Catch: java.io.IOException -> L13f
                r4 = 105(0x69, float:1.47E-43)
                r2.<init>(r4)     // Catch: java.io.IOException -> L13f
                r1.<init>(r2, r11)     // Catch: java.io.IOException -> L13f
                r0.postValue(r1)     // Catch: java.io.IOException -> L13f
                goto L152
            Ld9:
                ja.a1 r1 = p202ja.a1.f60659a     // Catch: java.io.IOException -> L13f
                r10.L$0 = r11     // Catch: java.io.IOException -> L13f
                r10.label = r4     // Catch: java.io.IOException -> L13f
                r1.getClass()     // Catch: java.io.IOException -> L13f
                ja.E0 r1 = p202ja.a1.j()     // Catch: java.io.IOException -> L13f
                O2.e$a<java.lang.String> r4 = p202ja.a1.f60670m     // Catch: java.io.IOException -> L13f
                java.lang.Object r1 = r1.g(r4, r2, r10)     // Catch: java.io.IOException -> L13f
                fi.a r4 = p129fi.a.COROUTINE_SUSPENDED     // Catch: java.io.IOException -> L13f
                if (r1 != r4) goto Lf1
                goto Lf3
            Lf1:
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.io.IOException -> L13f
            Lf3:
                if (r1 != r0) goto Lf6
            Lf5:
                return r0
            Lf6:
                r0 = r11
            Lf7:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r11 = r10.this$0     // Catch: java.io.IOException -> L13f
                androidx.lifecycle.MutableLiveData r11 = r11.getPCResultLiveData()     // Catch: java.io.IOException -> L13f
                java.lang.Integer r1 = new java.lang.Integer     // Catch: java.io.IOException -> L13f
                r1.<init>(r3)     // Catch: java.io.IOException -> L13f
                r11.postValue(r1)     // Catch: java.io.IOException -> L13f
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r11 = r10.this$0     // Catch: java.io.IOException -> L13f
                java.lang.String r11 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r11)     // Catch: java.io.IOException -> L13f
                if (r0 == 0) goto L112
                java.util.List r1 = r0.getSkuList()     // Catch: java.io.IOException -> L13f
                goto L113
            L112:
                r1 = r2
            L113:
                if (r0 == 0) goto L119
                java.lang.String r2 = r0.getCurrentSkuId()     // Catch: java.io.IOException -> L13f
            L119:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L13f
                r0.<init>()     // Catch: java.io.IOException -> L13f
                java.lang.String r4 = "launchPriceChangeFlow: error! null currentSku "
                r0.append(r4)     // Catch: java.io.IOException -> L13f
                r0.append(r1)     // Catch: java.io.IOException -> L13f
                java.lang.String r1 = ": "
                r0.append(r1)     // Catch: java.io.IOException -> L13f
                r0.append(r2)     // Catch: java.io.IOException -> L13f
                java.lang.String r1 = ". Posting DEVELOPER_ERROR"
                r0.append(r1)     // Catch: java.io.IOException -> L13f
                java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L13f
                int r11 = android.util.Log.e(r11, r0)     // Catch: java.io.IOException -> L13f
                Nj.K.c(r11)     // Catch: java.io.IOException -> L13f
                goto L152
            L13f:
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r11 = r10.this$0
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.access$getTAG$p(r11)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r10 = r10.this$0
                androidx.lifecycle.MutableLiveData r10 = r10.getPCResultLiveData()
                java.lang.Integer r11 = new java.lang.Integer
                r11.<init>(r3)
                r10.postValue(r11)
            L152:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    public GoogleBillingViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$Companion r2 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.Companion
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r2 = r2.getInstance()
            r1.googleBilling = r2
            java.lang.Class<com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel> r2 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.class
            java.lang.String r2 = r2.getName()
            r1.TAG = r2
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r2.<init>()
            r1.offersLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.defaultOffersLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.googleSkuDetailsLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.userSelectedOfferLiveData = r2
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0, com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, java.lang.Boolean r2) {
            checkForPendingPanamaTasks$lambda$0(r0, r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.Object access$ackPendingPurchasesIfAny(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0, com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.ackPendingPurchasesIfAny(r1, r2)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface access$getGoogleBilling$p(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0) {
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse access$getUnidaysResponse$p(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0) {
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r0 = r0.unidaysResponse
            return r0
    }

    public static final /* synthetic */ void access$setFreshBuy$p(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0, boolean r1) {
            r0.isFreshBuy = r1
            return
    }

    public static final /* synthetic */ void access$setUnidaysResponse$p(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0, com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r1) {
            r0.unidaysResponse = r1
            return
    }

    private final java.lang.Object ackPendingPurchasesIfAny(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$1 r0 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.internal.B r6 = (kotlin.jvm.internal.B) r6
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r7 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel) r7
            p020ai.r.b(r8)
            r8 = r6
            r6 = r7
            goto L71
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            p020ai.r.b(r8)
            kotlin.jvm.internal.B r8 = new kotlin.jvm.internal.B
            r8.<init>()
            boolean r2 = A.b.g()
            if (r2 != 0) goto L4b
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L4b:
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.getName()
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Uj.d r2 = Nj.H.a(r2)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2 r5 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2
            r5.<init>(r6, r8, r7, r3)
            r7 = 3
            Nj.J0 r7 = Nj.C1699g.c(r2, r3, r3, r5, r7)
            r0.L$0 = r6
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r7 = r7.L(r0)
            if (r7 != r1) goto L71
            return r1
        L71:
            java.lang.String r6 = r6.TAG
            boolean r6 = r8.f62965a
            if (r6 == 0) goto L81
            P9.a r6 = new P9.a
            com.apple.android.music.viewmodel.e r7 = com.apple.android.music.viewmodel.e.COMMERCE_ACTION_ENDED
            r6.<init>(r7, r3)
            P9.f.a(r6)
        L81:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final void checkForPendingPanamaTasks$lambda$0(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0, com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1, java.lang.Boolean r2) {
            java.lang.String r2 = r0.TAG
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.getName()
            r0.doPanamaHouseKeeping(r1)
            return
    }

    private final void doPanamaHouseKeeping(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r5) {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1 r2 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void checkForPendingPanamaTasks(androidx.lifecycle.C r4) {
            r3 = this;
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$Companion r0 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.Companion
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.getInstance()
            r0.isServiceStarted()
            r4.toString()
            boolean r1 = r0.isServiceStarted()
            if (r1 == 0) goto L1b
            r3.doPanamaHouseKeeping(r0)
            return
        L1b:
            com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = r0.isReadyLiveData()
            com.apple.android.music.commerce.billing.viewmodel.a r2 = new com.apple.android.music.commerce.billing.viewmodel.a
            r2.<init>(r3, r0)
            r1.observe(r4, r2)
            return
    }

    public final void closePage() {
            r3 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r3 = r3.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = r3.getPageAction()
            kotlin.Pair r0 = new kotlin.Pair
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 0
            r0.<init>(r1, r2)
            r3.postValue(r0)
            return
    }

    public final void getCommerceOffers() {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1 r2 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final boolean getContinuePurchaseAfterAuth() {
            r0 = this;
            boolean r0 = r0.continuePurchaseAfterAuth
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.CommerceOffer> getDefaultOfferLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.CommerceOffer> r0 = r0.defaultOffersLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.CommerceOffer> getDefaultOffersLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.CommerceOffer> r0 = r0.defaultOffersLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> getGoogleSkuDetailsLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r0 = r0.googleSkuDetailsLiveData
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getIsReadyLiveData() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.isReadyLiveData()
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.CommerceOffersResponse> getOffersLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.commerce.model.CommerceOffersResponse> r0 = r0.offersLiveData
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.commerce.model.CommerceOffersResponse> getOffersLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.commerce.model.CommerceOffersResponse> r0 = r0.offersLiveData
            return r0
    }

    public final void getOffersToDetailsWithSkuId(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "skuId"
            kotlin.jvm.internal.l.g(r5, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1 r2 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void getOffersToDisplay() {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1 r2 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getPCResultLiveData() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getPriceChangeResultLiveData()
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, android.os.Bundle>> getPageAction() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getPageAction()
            return r0
    }

    public final android.content.Intent getPlayStoreIntent(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "sku"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r1.googleBilling
            android.content.Intent r1 = r1.getPlayStoreDeeplinkIntent(r2)
            return r1
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getPurchaseResultLiveData() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getPurchaseResultLiveData()
            return r0
    }

    public final boolean getPurchaseSuccessful() {
            r0 = this;
            boolean r0 = r0.purchaseSuccessful
            return r0
    }

    public final android.content.Intent getResultIntent(com.apple.android.music.commerce.model.FuseSkuDetails r4) {
            r3 = this;
            if (r4 == 0) goto L5
            r4.getSku()
        L5:
            if (r4 == 0) goto La
            r4.isFamily()
        La:
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            Qb.a.h()
            boolean r0 = r3.purchaseSuccessful
            if (r0 == 0) goto L3e
            if (r4 == 0) goto L3e
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L3e
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            boolean r1 = r3.isFreshBuy
            r2 = 1
            if (r1 != 0) goto L2d
            java.lang.String r1 = "intent_key_is_sub_update"
            r0.putExtra(r1, r2)
        L2d:
            boolean r4 = r4.isFamily()
            if (r4 == 0) goto L38
            java.lang.String r4 = "key_needs_family_setup"
            r0.putExtra(r4, r2)
        L38:
            r4 = 0
            r3.purchaseSuccessful = r4
            r3.isFreshBuy = r4
            return r0
        L3e:
            r3 = 0
            return r3
    }

    public final com.apple.android.music.commerce.model.FuseSkuDetails getSelectedOffer() {
            r0 = this;
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.selectedOffer
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> getSkuDetailsLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r0 = r0.googleSkuDetailsLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetails> getUserSelectedOfferLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetails> r0 = r0.userSelectedOfferLiveData
            return r0
    }

    public final boolean isServiceStarted() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            boolean r0 = r0.isServiceStarted()
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public void launchBillingFlow(android.app.Activity r10, com.apple.android.music.commerce.model.FuseSkuDetails r11, android.os.Bundle r12) {
            r9 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "newSku"
            kotlin.jvm.internal.l.g(r11, r0)
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r0 = r9.unidaysResponse
            if (r0 == 0) goto L11
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_VERIFIED
            goto L30
        L11:
            boolean r0 = r11.isStudent()
            if (r0 == 0) goto L2c
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r0 = r9.googleSkuDetailsLiveData
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r0
            if (r0 == 0) goto L26
            boolean r0 = r0.isVerifiedStudent()
            goto L27
        L26:
            r0 = 0
        L27:
            if (r0 == 0) goto L2c
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_PRE_VERIFIED
            goto L30
        L2c:
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = r9.getStudentVerificationStatus(r11, r12)
        L30:
            java.util.Objects.toString(r0)
            int[] r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L65
            r2 = 2
            if (r0 == r2) goto L65
            r1 = 3
            if (r0 == r1) goto L4e
            r9 = 4
            if (r0 != r9) goto L48
            return
        L48:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L4e:
            u3.a r0 = androidx.lifecycle.c0.a(r9)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1 r3 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1
            r8 = 0
            r4 = r9
            r6 = r10
            r7 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = 0
            Nj.C1699g.c(r0, r1, r9, r3, r2)
            return
        L65:
            r4 = r9
            r6 = r10
            r7 = r11
            Qb.a r9 = Qb.a.f15781a
            r9.getClass()
            boolean r9 = Qb.a.h()
            r9 = r9 ^ r1
            r4.isFreshBuy = r9
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r9 = r4.googleBilling
            u3.a r10 = androidx.lifecycle.c0.a(r4)
            r9.launchBillingFlow(r6, r7, r10)
            return
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public void launchPCFlow(android.os.Bundle r5) {
            r4 = this;
            r4.isServiceStarted()
            boolean r0 = r4.isServiceStarted()
            if (r0 == 0) goto L1b
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1 r2 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
        L1b:
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r0 = this;
            super.onCleared()
            return
    }

    public final void refreshOffers() {
            r0 = this;
            r0.getCommerceOffers()
            return
    }

    public final void restartService() {
            r1 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r1.googleBilling
            boolean r0 = r0.isServiceStarted()
            if (r0 != 0) goto Ld
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r1.googleBilling
            r1.startConnection()
        Ld:
            return
    }

    public final void setContinuePurchaseAfterAuth(boolean r1) {
            r0 = this;
            r0.continuePurchaseAfterAuth = r1
            return
    }

    public final void setPurchaseSuccessful(boolean r1) {
            r0 = this;
            r0.purchaseSuccessful = r1
            return
    }

    public final void setSelectedOffer(com.apple.android.music.commerce.model.FuseSkuDetails r1) {
            r0 = this;
            r0.selectedOffer = r1
            return
    }

    public final void updateUserSelectedOffer(com.apple.android.music.commerce.model.FuseSkuDetails r2) {
            r1 = this;
            java.lang.String r0 = "offer"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.selectedOffer = r2
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetails> r1 = r1.userSelectedOfferLiveData
            r1.postValue(r2)
            return
    }
}
