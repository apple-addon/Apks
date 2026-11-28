package com.apple.android.music.commerce.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\tJ\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010\u0013J\u000f\u0010!\u001a\u00020\u0011H\u0016¢\u0006\u0004\b!\u0010\u0013J\u0019\u0010\"\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b$\u0010\u001cJ\u0017\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0011H\u0016¢\u0006\u0004\b0\u0010\u0013J\u0017\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010,H\u0016¢\u0006\u0004\b2\u0010/J\u0017\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,H\u0016¢\u0006\u0004\b4\u0010/J#\u00106\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u0001050\r0,H\u0016¢\u0006\u0004\b6\u0010/J\u0015\u00108\u001a\b\u0012\u0004\u0012\u0002070,H\u0016¢\u0006\u0004\b8\u0010/J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\u00110,H\u0016¢\u0006\u0004\b9\u0010/J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020-0,H\u0016¢\u0006\u0004\b:\u0010/J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020-0,H\u0016¢\u0006\u0004\b;\u0010/J)\u0010?\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010=\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u000203H\u0002¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u000203H\u0002¢\u0006\u0004\bJ\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010S\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010U\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u0002010%8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b2\u0010(R\u001f\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010/R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u0002070,8\u0006¢\u0006\f\n\u0004\b^\u0010\\\u001a\u0004\b_\u0010/¨\u0006`"}, d2 = {"Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;", "Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;", "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "loadSubscriptionData", "()V", "LK7/a;", "getCurrentSubscriptionUIDetails", "()LK7/a;", "Lkotlin/Pair;", "", "getOffersUIDetails", "()Lkotlin/Pair;", "", "isReady", "()Z", "restartService", "Landroid/app/Activity;", "activity", "", "offerId", "onOfferClicked", "(Landroid/app/Activity;Ljava/lang/String;)V", "getStudentOfferId", "()Ljava/lang/String;", "onCancelSubClicked", "(Landroid/app/Activity;)V", "getCancelSubUIDetails", "isCancellationButtonVisible", "showRenewalOptions", "purchaseSubscription", "(Ljava/lang/String;)V", "getChosenOfferId", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/utils/K0;", "getPartnerBuyParamsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Landroid/content/Intent;", "getPageResultIntent", "()Landroid/content/Intent;", "Landroidx/lifecycle/MutableLiveData;", "", "getFusePurchaseResultLiveData", "()Landroidx/lifecycle/MutableLiveData;", "swapOutViewModel", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "getOffersLiveData", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "getDefaultOfferLiveData", "Landroid/os/Bundle;", "getPageAction", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getSkuDetailsLiveData", "getIsReadyLiveData", "getPurchaseResultLiveData", "getPCResultLiveData", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "newSku", "params", "launchBillingFlow", "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V", "launchPCFlow", "(Landroid/os/Bundle;)V", "", "dateUTC", "formattedDate", "(J)Ljava/lang/String;", "offer", "getTitleFromGoogleSku", "(Lcom/apple/android/music/commerce/model/CommerceOffer;)Ljava/lang/String;", "getPriceFromGoogleSku", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "unidaysResponse", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "googleBilling", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "TAG", "Ljava/lang/String;", "commerceResponse", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "fuseSkuDetails", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "isSubscriptionChanged", "Z", "offersLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "defaultOffersLiveData", "Landroidx/lifecycle/MutableLiveData;", "getDefaultOffersLiveData", "googleSkuDetailsLiveData", "getGoogleSkuDetailsLiveData", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommerceSubscriptionsViewModel extends com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM implements com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private com.apple.android.music.commerce.model.CommerceOffersResponse commerceResponse;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.CommerceOffer> defaultOffersLiveData;
    private com.apple.android.music.commerce.model.FuseSkuDetailsResponse fuseSkuDetails;
    private com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface googleBilling;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> googleSkuDetailsLiveData;
    private boolean isSubscriptionChanged;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.commerce.model.CommerceOffersResponse> offersLiveData;
    private com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse unidaysResponse;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40292a = null;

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
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.a.f40292a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$launchBillingFlow$1", f = "CommerceSubscriptionsViewModel.kt", l = {354}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel f40293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f40294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel f40295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.os.Bundle f40296d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ android.app.Activity f40297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.model.FuseSkuDetails f40298f;

        public b(com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r1, android.os.Bundle r2, android.app.Activity r3, com.apple.android.music.commerce.model.FuseSkuDetails r4, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.b> r5) {
                r0 = this;
                r0.f40295c = r1
                r0.f40296d = r2
                r0.f40297e = r3
                r0.f40298f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$b r0 = new com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$b
                android.app.Activity r3 = r6.f40297e
                com.apple.android.music.commerce.model.FuseSkuDetails r4 = r6.f40298f
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r1 = r6.f40295c
                android.os.Bundle r2 = r6.f40296d
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$b r0 = (com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f40294b
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r2 = r6.f40295c
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r0 = r6.f40293a
                p020ai.r.b(r7)
                goto L48
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                p020ai.r.b(r7)
                java.util.HashMap r7 = new java.util.HashMap
                r7.<init>()
                java.lang.String r1 = "x-android-apple-music-source"
                java.lang.String r4 = "GooglePlay"
                r7.put(r1, r4)
                r1 = 0
                android.os.Bundle r4 = r6.f40296d
                if (r4 == 0) goto L34
                java.lang.String r5 = "intent_key_bundle_extra"
                java.io.Serializable r4 = r4.getSerializable(r5)
                goto L35
            L34:
                r4 = r1
            L35:
                boolean r5 = r4 instanceof java.util.HashMap
                if (r5 == 0) goto L3c
                r1 = r4
                java.util.HashMap r1 = (java.util.HashMap) r1
            L3c:
                r6.f40293a = r2
                r6.f40294b = r3
                java.lang.Object r7 = r2.updateUnidaysStatus(r7, r1, r6)
                if (r7 != r0) goto L47
                return r0
            L47:
                r0 = r2
            L48:
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r7 = (com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse) r7
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$setUnidaysResponse$p(r0, r7)
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getTAG$p(r2)
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r7 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getUnidaysResponse$p(r2)
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r0 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getUnidaysResponse$p(r2)
                if (r0 == 0) goto L63
                int r0 = r0.getStatus()
                java.lang.Integer r1 = new java.lang.Integer
                r1.<init>(r0)
            L63:
                java.util.Objects.toString(r7)
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r7 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getUnidaysResponse$p(r2)
                if (r7 == 0) goto L81
                int r7 = r7.getStatus()
                if (r7 != 0) goto L81
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r7 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getGoogleBilling$p(r2)
                u3.a r0 = androidx.lifecycle.c0.a(r2)
                android.app.Activity r1 = r6.f40297e
                com.apple.android.music.commerce.model.FuseSkuDetails r6 = r6.f40298f
                r7.launchBillingFlow(r1, r6, r0)
            L81:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$loadSubscriptionData$1", f = "CommerceSubscriptionsViewModel.kt", l = {51, 52}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel f40299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f40300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel f40301c;

        public c(com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.c> r2) {
                r0 = this;
                r0.f40301c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$c r1 = new com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$c
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r0 = r0.f40301c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$c r0 = (com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f40300b
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r2 = r5.f40301c
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L22
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r5 = r5.f40299a
                p020ai.r.b(r6)     // Catch: java.io.IOException -> L6f
                goto L56
            L14:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1c:
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r1 = r5.f40299a
                p020ai.r.b(r6)     // Catch: java.io.IOException -> L6f
                goto L39
            L22:
                p020ai.r.b(r6)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r6 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getGoogleBilling$p(r2)     // Catch: java.io.IOException -> L6f
                com.apple.android.music.commerce.billing.network.CommerceApi r6 = r6.getCommerceApi()     // Catch: java.io.IOException -> L6f
                r5.f40299a = r2     // Catch: java.io.IOException -> L6f
                r5.f40300b = r4     // Catch: java.io.IOException -> L6f
                java.lang.Object r6 = r6.getOffers(r5)     // Catch: java.io.IOException -> L6f
                if (r6 != r0) goto L38
                goto L54
            L38:
                r1 = r2
            L39:
                com.apple.android.music.commerce.model.CommerceOffersResponse r6 = (com.apple.android.music.commerce.model.CommerceOffersResponse) r6     // Catch: java.io.IOException -> L6f
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$setCommerceResponse$p(r1, r6)     // Catch: java.io.IOException -> L6f
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r6 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getGoogleBilling$p(r2)     // Catch: java.io.IOException -> L6f
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r6 = r6.getRepository()     // Catch: java.io.IOException -> L6f
                com.apple.android.music.commerce.model.CommerceOffersResponse r1 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getCommerceResponse$p(r2)     // Catch: java.io.IOException -> L6f
                r5.f40299a = r2     // Catch: java.io.IOException -> L6f
                r5.f40300b = r3     // Catch: java.io.IOException -> L6f
                java.lang.Object r6 = r6.querySkuDetails(r1, r5)     // Catch: java.io.IOException -> L6f
                if (r6 != r0) goto L55
            L54:
                return r0
            L55:
                r5 = r2
            L56:
                com.apple.android.music.commerce.model.FuseSkuDetailsResponse r6 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r6     // Catch: java.io.IOException -> L6f
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$setFuseSkuDetails$p(r5, r6)     // Catch: java.io.IOException -> L6f
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getTAG$p(r2)     // Catch: java.io.IOException -> L6f
                com.apple.android.music.commerce.model.CommerceOffersResponse r5 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getCommerceResponse$p(r2)     // Catch: java.io.IOException -> L6f
                java.util.Objects.toString(r5)     // Catch: java.io.IOException -> L6f
                com.apple.android.music.viewmodel.SingleLiveEventObservable r5 = r2.getSubscriptionsLiveData()     // Catch: java.io.IOException -> L6f
                java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: java.io.IOException -> L6f
                r5.postValue(r6)     // Catch: java.io.IOException -> L6f
                goto L7b
            L6f:
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getTAG$p(r2)
                com.apple.android.music.viewmodel.SingleLiveEventObservable r5 = r2.getSubscriptionsLiveData()
                java.lang.Boolean r6 = java.lang.Boolean.FALSE
                r5.postValue(r6)
            L7b:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$onOfferClicked$2", f = "CommerceSubscriptionsViewModel.kt", l = {215}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel f40303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.commerce.model.CommerceOffer> f40304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.app.Activity f40305d;

        public d(com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r1, kotlin.jvm.internal.F<com.apple.android.music.commerce.model.CommerceOffer> r2, android.app.Activity r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.d> r4) {
                r0 = this;
                r0.f40303b = r1
                r0.f40304c = r2
                r0.f40305d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$d r3 = new com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$d
                kotlin.jvm.internal.F<com.apple.android.music.commerce.model.CommerceOffer> r0 = r2.f40304c
                android.app.Activity r1 = r2.f40305d
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r2 = r2.f40303b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$d r0 = (com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f40302a
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r2 = r4.f40303b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L34
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r5 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getGoogleBilling$p(r2)
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r5 = r5.getRepository()
                kotlin.jvm.internal.F<com.apple.android.music.commerce.model.CommerceOffer> r1 = r4.f40304c
                T r1 = r1.f62969a
                kotlin.jvm.internal.l.d(r1)
                com.apple.android.music.commerce.model.CommerceOffer r1 = (com.apple.android.music.commerce.model.CommerceOffer) r1
                r4.f40302a = r3
                java.lang.Object r5 = r5.querySkuDetailsForOffer(r1, r4)
                if (r5 != r0) goto L34
                return r0
            L34:
                com.apple.android.music.commerce.model.FuseSkuDetailsResponse r5 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r5
                java.util.List r5 = r5.getSkuList()
                if (r5 == 0) goto L44
                r0 = 0
                java.lang.Object r5 = p042bi.v.e0(r0, r5)
                com.apple.android.music.commerce.model.FuseSkuDetails r5 = (com.apple.android.music.commerce.model.FuseSkuDetails) r5
                goto L45
            L44:
                r5 = 0
            L45:
                com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getTAG$p(r2)
                if (r5 == 0) goto L4d
                r5.getSku()
            L4d:
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.getName()
                if (r5 == 0) goto L63
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.access$getGoogleBilling$p(r2)
                u3.a r1 = androidx.lifecycle.c0.a(r2)
                android.app.Activity r4 = r4.f40305d
                r0.launchBillingFlow(r4, r5, r1)
            L63:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public CommerceSubscriptionsViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$Companion r2 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.Companion
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r2 = r2.getInstance()
            r1.googleBilling = r2
            java.lang.Class<com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel> r2 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.class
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
            return
    }

    public static final /* synthetic */ com.apple.android.music.commerce.model.CommerceOffersResponse access$getCommerceResponse$p(com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r0) {
            com.apple.android.music.commerce.model.CommerceOffersResponse r0 = r0.commerceResponse
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface access$getGoogleBilling$p(com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r0) {
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse access$getUnidaysResponse$p(com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r0) {
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r0 = r0.unidaysResponse
            return r0
    }

    public static final /* synthetic */ void access$setCommerceResponse$p(com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r0, com.apple.android.music.commerce.model.CommerceOffersResponse r1) {
            r0.commerceResponse = r1
            return
    }

    public static final /* synthetic */ void access$setFuseSkuDetails$p(com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r0, com.apple.android.music.commerce.model.FuseSkuDetailsResponse r1) {
            r0.fuseSkuDetails = r1
            return
    }

    public static final /* synthetic */ void access$setUnidaysResponse$p(com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel r0, com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r1) {
            r0.unidaysResponse = r1
            return
    }

    private final java.lang.String getPriceFromGoogleSku(com.apple.android.music.commerce.model.CommerceOffer r5) {
            r4 = this;
            java.lang.String r0 = r5.getSkuId()
            if (r0 == 0) goto L36
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r4 = r4.fuseSkuDetails
            if (r4 == 0) goto L36
            java.util.List r4 = r4.getSkuList()
            if (r4 == 0) goto L36
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r4.next()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = (com.apple.android.music.commerce.model.FuseSkuDetails) r0
            java.lang.String r1 = r5.getSkuId()
            java.lang.String r2 = r0.getSku()
            r3 = 0
            boolean r1 = Gj.w.y(r1, r2, r3)
            if (r1 == 0) goto L16
            java.lang.String r4 = r0.getOriginalPrice()
            return r4
        L36:
            java.lang.String r4 = r5.getPriceForDisplay()
            return r4
    }

    private final java.lang.String getTitleFromGoogleSku(com.apple.android.music.commerce.model.CommerceOffer r5) {
            r4 = this;
            java.lang.String r0 = r5.getSkuId()
            if (r0 == 0) goto L36
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r4 = r4.fuseSkuDetails
            if (r4 == 0) goto L36
            java.util.List r4 = r4.getSkuList()
            if (r4 == 0) goto L36
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r4.next()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = (com.apple.android.music.commerce.model.FuseSkuDetails) r0
            java.lang.String r1 = r5.getSkuId()
            java.lang.String r2 = r0.getSku()
            r3 = 0
            boolean r1 = Gj.w.y(r1, r2, r3)
            if (r1 == 0) goto L16
            java.lang.String r4 = r0.getTitle()
            return r4
        L36:
            java.lang.String r4 = r5.getTitle()
            return r4
    }

    public final java.lang.String formattedDate(long r3) {
            r2 = this;
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = "MMMM dd yyyy"
            r2.<init>(r1, r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r2 = r2.format(r3)
            java.lang.String r3 = "format(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public K7.a getCancelSubUIDetails() {
            r3 = this;
            K7.a r0 = new K7.a
            r0.<init>()
            com.apple.android.music.commerce.model.CommerceOffersResponse r1 = r3.commerceResponse
            if (r1 == 0) goto L38
            com.apple.android.music.commerce.model.UserInfo r1 = r1.getUserInfo()
            if (r1 == 0) goto L38
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r1 = r1.getPartnerSubscriptionInfo()
            if (r1 == 0) goto L38
            boolean r2 = r1.isActive()
            if (r2 == 0) goto L21
            boolean r2 = r1.isAutoRenewing()
            if (r2 != 0) goto L27
        L21:
            boolean r1 = r1.isOnFreeTrial()
            if (r1 == 0) goto L38
        L27:
            android.app.Application r3 = r3.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            r1 = 2132017493(0x7f140155, float:1.9673266E38)
            java.lang.String r3 = r3.getString(r1)
            r0.f10695a = r3
        L38:
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public java.lang.String getChosenOfferId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public K7.a getCurrentSubscriptionUIDetails() {
            r8 = this;
            K7.a r0 = new K7.a
            r0.<init>()
            com.apple.android.music.commerce.model.CommerceOffersResponse r1 = r8.commerceResponse
            if (r1 == 0) goto Lad
            com.apple.android.music.commerce.model.UserInfo r1 = r1.getUserInfo()
            if (r1 == 0) goto Lad
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r1 = r1.getPartnerSubscriptionInfo()
            if (r1 == 0) goto Lad
            com.apple.android.music.commerce.model.CommerceOffersResponse r2 = r8.commerceResponse
            r3 = 0
            if (r2 == 0) goto L2b
            com.apple.android.music.commerce.model.UserInfo r2 = r2.getUserInfo()
            if (r2 == 0) goto L2b
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r2 = r2.getPartnerSubscriptionInfo()
            if (r2 == 0) goto L2b
            java.lang.String r2 = r2.getCurrentSkuId()
            goto L2c
        L2b:
            r2 = r3
        L2c:
            com.apple.android.music.commerce.model.CommerceOffersResponse r4 = r8.commerceResponse
            if (r4 == 0) goto L40
            com.apple.android.music.commerce.model.UserInfo r4 = r4.getUserInfo()
            if (r4 == 0) goto L40
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r4 = r4.getPartnerSubscriptionInfo()
            if (r4 == 0) goto L40
            java.lang.String r3 = r4.getRenewingSkuId()
        L40:
            com.apple.android.music.commerce.model.CommerceOffersResponse r4 = r8.commerceResponse
            if (r4 == 0) goto Lad
            java.util.List r4 = r4.getOffers()
            if (r4 == 0) goto Lad
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L50:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lad
            java.lang.Object r5 = r4.next()
            com.apple.android.music.commerce.model.CommerceOffer r5 = (com.apple.android.music.commerce.model.CommerceOffer) r5
            java.lang.String r6 = r5.getSkuId()
            r7 = 0
            boolean r6 = Gj.w.y(r6, r2, r7)
            if (r6 == 0) goto L50
            java.lang.String r5 = r8.getTitleFromGoogleSku(r5)
            r0.f10696b = r5
            android.app.Application r5 = r8.getApplication()
            android.content.Context r5 = r5.getApplicationContext()
            boolean r6 = r1.isAutoRenewing()
            if (r6 == 0) goto L97
            boolean r6 = kotlin.jvm.internal.l.c(r2, r3)
            if (r6 == 0) goto L97
            long r6 = r1.getExpireDateMillis()
            java.lang.String r6 = r8.formattedDate(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r7 = 2132019958(0x7f140af6, float:1.9678266E38)
            java.lang.String r5 = r5.getString(r7, r6)
            r0.f10697c = r5
            goto L50
        L97:
            long r6 = r1.getExpireDateMillis()
            java.lang.String r6 = r8.formattedDate(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r7 = 2132019957(0x7f140af5, float:1.9678264E38)
            java.lang.String r5 = r5.getString(r7, r6)
            r0.f10697c = r5
            goto L50
        Lad:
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

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getFusePurchaseResultLiveData() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getPurchaseResultLiveData()
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> getGoogleSkuDetailsLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r0 = r0.googleSkuDetailsLiveData
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public /* bridge */ /* synthetic */ androidx.lifecycle.H getIsReadyLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getIsReadyLiveData()
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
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

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public kotlin.Pair<K7.a, java.util.List<K7.a>> getOffersUIDetails() {
            r16 = this;
            r0 = r16
            K7.a r1 = new K7.a
            r1.<init>()
            lb.b r2 = D1.v.e()
            java.lang.String r2 = r2.k()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r3 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY
            java.lang.String r3 = r3.getStoreFrontId()
            r4 = 0
            boolean r3 = Gj.w.E(r2, r3, r4)
            r5 = 1
            if (r3 != 0) goto L38
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r3 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_SOUTHAFRICA
            java.lang.String r3 = r3.getStoreFrontId()
            boolean r3 = Gj.w.E(r2, r3, r4)
            if (r3 != 0) goto L38
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r3 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_ISRAEL
            java.lang.String r3 = r3.getStoreFrontId()
            boolean r2 = Gj.w.E(r2, r3, r4)
            if (r2 == 0) goto L36
            goto L38
        L36:
            r2 = r4
            goto L39
        L38:
            r2 = r5
        L39:
            android.app.Application r3 = r0.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            if (r2 != r5) goto L47
            r2 = 2132017496(0x7f140158, float:1.9673272E38)
            goto L4a
        L47:
            r2 = 2132017495(0x7f140157, float:1.967327E38)
        L4a:
            java.lang.String r2 = r3.getString(r2)
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r6)
            r1.f10695a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.apple.android.music.commerce.model.CommerceOffersResponse r6 = r0.commerceResponse
            if (r6 == 0) goto L19f
            com.apple.android.music.commerce.model.UserInfo r6 = r6.getUserInfo()
            if (r6 == 0) goto L19f
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r6 = r6.getPartnerSubscriptionInfo()
            if (r6 == 0) goto L19f
            com.apple.android.music.commerce.model.CommerceOffersResponse r7 = r0.commerceResponse
            if (r7 == 0) goto L19f
            com.apple.android.music.commerce.model.UserInfo r7 = r7.getUserInfo()
            r8 = 0
            if (r7 == 0) goto L80
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r7 = r7.getPartnerSubscriptionInfo()
            if (r7 == 0) goto L80
            java.lang.String r7 = r7.getCurrentSkuId()
            goto L81
        L80:
            r7 = r8
        L81:
            com.apple.android.music.commerce.model.CommerceOffersResponse r9 = r0.commerceResponse
            if (r9 == 0) goto L96
            com.apple.android.music.commerce.model.UserInfo r9 = r9.getUserInfo()
            if (r9 == 0) goto L96
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r9 = r9.getPartnerSubscriptionInfo()
            if (r9 == 0) goto L96
            java.lang.String r9 = r9.getRenewingSkuId()
            goto L97
        L96:
            r9 = r8
        L97:
            com.apple.android.music.commerce.model.CommerceOffersResponse r10 = r0.commerceResponse
            if (r10 == 0) goto L19f
            java.util.List r10 = r10.getOffers()
            if (r10 == 0) goto L19f
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        La7:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L19f
            java.lang.Object r11 = r10.next()
            com.apple.android.music.commerce.model.CommerceOffer r11 = (com.apple.android.music.commerce.model.CommerceOffer) r11
            K7.a r12 = new K7.a
            r12.<init>()
            java.lang.String r13 = r11.getSkuId()
            r12.f10702h = r13
            java.lang.String r13 = r0.getTitleFromGoogleSku(r11)
            r12.f10695a = r13
            r12.f10701g = r4
            java.lang.String r13 = r11.getSkuId()
            boolean r14 = kotlin.jvm.internal.l.c(r13, r7)
            r15 = 2132019958(0x7f140af6, float:1.9678266E38)
            if (r14 == 0) goto L135
            r12.f10701g = r5
            com.apple.android.music.commerce.model.CommerceOffersResponse r13 = r0.commerceResponse
            if (r13 == 0) goto Lea
            com.apple.android.music.commerce.model.UserInfo r13 = r13.getUserInfo()
            if (r13 == 0) goto Lea
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r13 = r13.getPartnerSubscriptionInfo()
            if (r13 == 0) goto Lea
            boolean r13 = r13.isAutoRenewing()
            goto Leb
        Lea:
            r13 = r4
        Leb:
            r14 = 2132019957(0x7f140af5, float:1.9678264E38)
            if (r13 == 0) goto L122
            java.lang.String r13 = r11.getSkuId()
            boolean r13 = Gj.w.y(r13, r9, r4)
            if (r13 == 0) goto L10e
            long r13 = r6.getExpireDateMillis()
            java.lang.String r13 = r0.formattedDate(r13)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r13 = r3.getString(r15, r13)
            r12.f10696b = r13
            goto L192
        L10e:
            long r4 = r6.getExpireDateMillis()
            java.lang.String r4 = r0.formattedDate(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r4 = r3.getString(r14, r4)
            r12.f10696b = r4
            goto L192
        L122:
            long r4 = r6.getExpireDateMillis()
            java.lang.String r4 = r0.formattedDate(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r4 = r3.getString(r14, r4)
            r12.f10696b = r4
            goto L192
        L135:
            boolean r4 = kotlin.jvm.internal.l.c(r13, r9)
            if (r4 == 0) goto L179
            com.apple.android.music.commerce.model.CommerceOffersResponse r4 = r0.commerceResponse
            if (r4 == 0) goto L14a
            com.apple.android.music.commerce.model.UserInfo r4 = r4.getUserInfo()
            if (r4 == 0) goto L14a
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r4 = r4.getPartnerSubscriptionInfo()
            goto L14b
        L14a:
            r4 = r8
        L14b:
            if (r4 == 0) goto L192
            com.apple.android.music.commerce.model.CommerceOffersResponse r4 = r0.commerceResponse
            if (r4 == 0) goto L15c
            com.apple.android.music.commerce.model.UserInfo r4 = r4.getUserInfo()
            if (r4 == 0) goto L15c
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r4 = r4.getPartnerSubscriptionInfo()
            goto L15d
        L15c:
            r4 = r8
        L15d:
            kotlin.jvm.internal.l.d(r4)
            boolean r4 = r4.isAutoRenewing()
            if (r4 == 0) goto L192
            long r4 = r6.getExpireDateMillis()
            java.lang.String r4 = r0.formattedDate(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r4 = r3.getString(r15, r4)
            r12.f10696b = r4
            goto L192
        L179:
            boolean r4 = r11.isStudent()
            if (r4 == 0) goto L18e
            r4 = 2132017507(0x7f140163, float:1.9673294E38)
            java.lang.String r4 = r3.getString(r4)
            r12.f10696b = r4
            r4 = 2131099777(0x7f060081, float:1.7811917E38)
            r12.f10703i = r4
            goto L192
        L18e:
            java.lang.String r4 = ""
            r12.f10696b = r4
        L192:
            java.lang.String r4 = r0.getPriceFromGoogleSku(r11)
            r12.f10699e = r4
            r2.add(r12)
            r4 = 0
            r5 = 1
            goto La7
        L19f:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r1, r2)
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getPCResultLiveData() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getPurchaseResultLiveData()
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM, com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, android.os.Bundle>> getPageAction() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getPageAction()
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public android.content.Intent getPageResultIntent() {
            r1 = this;
            boolean r1 = r1.isSubscriptionChanged
            if (r1 == 0) goto L12
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.putExtras(r0)
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.K0> getPartnerBuyParamsLiveData() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getPurchaseResultLiveData() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getPurchaseResultLiveData()
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> getSkuDetailsLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r0 = r0.googleSkuDetailsLiveData
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public java.lang.String getStudentOfferId() {
            r2 = this;
            com.apple.android.music.commerce.model.CommerceOffersResponse r2 = r2.commerceResponse
            if (r2 == 0) goto L29
            if (r2 == 0) goto L29
            java.util.List r2 = r2.getOffers()
            if (r2 == 0) goto L29
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r2.next()
            com.apple.android.music.commerce.model.CommerceOffer r0 = (com.apple.android.music.commerce.model.CommerceOffer) r0
            boolean r1 = r0.isStudent()
            if (r1 == 0) goto L12
            java.lang.String r2 = r0.getSkuId()
            return r2
        L29:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean isCancellationButtonVisible() {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffersResponse r0 = r0.commerceResponse
            if (r0 == 0) goto L15
            com.apple.android.music.commerce.model.UserInfo r0 = r0.getUserInfo()
            if (r0 == 0) goto L15
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r0 = r0.getPartnerSubscriptionInfo()
            if (r0 == 0) goto L15
            java.lang.String r0 = r0.getCurrentSkuId()
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 == 0) goto L1a
            r0 = 1
            return r0
        L1a:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean isReady() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r0.googleBilling
            boolean r0 = r0.isServiceStarted()
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public void launchBillingFlow(android.app.Activity r9, com.apple.android.music.commerce.model.FuseSkuDetails r10, android.os.Bundle r11) {
            r8 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "newSku"
            kotlin.jvm.internal.l.g(r10, r0)
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r0 = r8.unidaysResponse
            if (r0 == 0) goto L11
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_VERIFIED
            goto L30
        L11:
            boolean r0 = r10.isStudent()
            if (r0 == 0) goto L2c
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r0 = r8.googleSkuDetailsLiveData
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
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = r8.getStudentVerificationStatus(r10, r11)
        L30:
            java.util.Objects.toString(r0)
            int[] r1 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.a.f40292a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L61
            r1 = 2
            if (r0 == r1) goto L61
            r1 = 3
            if (r0 == r1) goto L4e
            r8 = 4
            if (r0 != r8) goto L48
            return
        L48:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L4e:
            u3.a r0 = androidx.lifecycle.c0.a(r8)
            com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$b r2 = new com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$b
            r7 = 0
            r3 = r8
            r5 = r9
            r6 = r10
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 0
            Nj.C1699g.c(r0, r8, r8, r2, r1)
            return
        L61:
            r3 = r8
            r5 = r9
            r6 = r10
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r8 = r3.googleBilling
            u3.a r9 = androidx.lifecycle.c0.a(r3)
            r8.launchBillingFlow(r5, r6, r9)
            return
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public void launchPCFlow(android.os.Bundle r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void loadSubscriptionData() {
            r4 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r4.googleBilling
            boolean r0 = r0.isServiceStarted()
            if (r0 == 0) goto L1a
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$c r2 = new com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$c
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
        L1a:
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onCancelSubClicked(android.app.Activity r2) {
            r1 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1
            r1.isSubscriptionChanged = r0
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r1.googleBilling
            com.apple.android.music.commerce.model.CommerceOffersResponse r1 = r1.commerceResponse
            if (r1 == 0) goto L1f
            com.apple.android.music.commerce.model.UserInfo r1 = r1.getUserInfo()
            if (r1 == 0) goto L1f
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r1 = r1.getPartnerSubscriptionInfo()
            if (r1 == 0) goto L1f
            java.lang.String r1 = r1.getCurrentSkuId()
            goto L20
        L1f:
            r1 = 0
        L20:
            kotlin.jvm.internal.l.d(r1)
            android.content.Intent r1 = r0.getPlayStoreDeeplinkIntent(r1)
            r2.startActivity(r1)
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onOfferClicked(android.app.Activity r7, java.lang.String r8) {
            r6 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "offerId"
            kotlin.jvm.internal.l.g(r8, r0)
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            com.apple.android.music.commerce.model.CommerceOffersResponse r1 = r6.commerceResponse
            r2 = 0
            if (r1 == 0) goto L25
            com.apple.android.music.commerce.model.UserInfo r1 = r1.getUserInfo()
            if (r1 == 0) goto L25
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r1 = r1.getPartnerSubscriptionInfo()
            if (r1 == 0) goto L25
            java.lang.String r1 = r1.getCurrentSkuId()
            goto L26
        L25:
            r1 = r2
        L26:
            boolean r1 = r8.equals(r1)
            r3 = 0
            if (r1 == 0) goto L47
            com.apple.android.music.commerce.model.CommerceOffersResponse r1 = r6.commerceResponse
            if (r1 == 0) goto L42
            com.apple.android.music.commerce.model.UserInfo r1 = r1.getUserInfo()
            if (r1 == 0) goto L42
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r1 = r1.getPartnerSubscriptionInfo()
            if (r1 == 0) goto L42
            boolean r1 = r1.isAutoRenewing()
            goto L43
        L42:
            r1 = r3
        L43:
            if (r1 == 0) goto L47
            goto Lcb
        L47:
            com.apple.android.music.commerce.model.CommerceOffersResponse r1 = r6.commerceResponse
            if (r1 == 0) goto L70
            java.util.List r1 = r1.getOffers()
            if (r1 == 0) goto L70
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L57:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L70
            java.lang.Object r4 = r1.next()
            com.apple.android.music.commerce.model.CommerceOffer r4 = (com.apple.android.music.commerce.model.CommerceOffer) r4
            java.lang.String r5 = r4.getSkuId()
            boolean r5 = Gj.w.y(r5, r8, r3)
            if (r5 == 0) goto L57
            r0.f62969a = r4
            goto L57
        L70:
            T r8 = r0.f62969a
            if (r8 == 0) goto Lcb
            com.apple.android.music.commerce.model.CommerceOffersResponse r8 = r6.commerceResponse
            if (r8 == 0) goto L82
            com.apple.android.music.commerce.model.UserInfo r8 = r8.getUserInfo()
            if (r8 == 0) goto L82
            boolean r3 = r8.isStudent()
        L82:
            T r8 = r0.f62969a
            kotlin.jvm.internal.l.d(r8)
            com.apple.android.music.commerce.model.CommerceOffer r8 = (com.apple.android.music.commerce.model.CommerceOffer) r8
            boolean r8 = r8.isStudent()
            r1 = 3
            if (r8 == 0) goto Lab
            if (r3 != 0) goto Lab
            android.net.Uri r8 = r6.getStudentVerificationTokens()
            if (r8 != 0) goto Lab
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r6 = r6.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r6 = r6.getPageAction()
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            r7.<init>(r8, r2)
            r6.postValue(r7)
            return
        Lab:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r8 = r6.googleBilling
            com.apple.android.music.viewmodel.SingleLiveEventObservable r8 = r8.getPageAction()
            kotlin.Pair r3 = new kotlin.Pair
            r4 = 103(0x67, float:1.44E-43)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.<init>(r4, r2)
            r8.postValue(r3)
            u3.a r8 = androidx.lifecycle.c0.a(r6)
            com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$d r3 = new com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$d
            r3.<init>(r6, r0, r7, r2)
            Nj.C1699g.c(r8, r2, r2, r3, r1)
        Lcb:
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void purchaseSubscription(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void restartService() {
            r1 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r0 = r1.googleBilling
            boolean r0 = r0.isServiceStarted()
            if (r0 != 0) goto Ld
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r1 = r1.googleBilling
            r1.startConnection()
        Ld:
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean showRenewalOptions() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean swapOutViewModel() {
            r0 = this;
            r0 = 0
            return r0
    }
}
