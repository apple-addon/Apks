package com.apple.android.music.commerce.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010\u0017J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b)\u0010!J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,J#\u00100\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00180-H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020.0-H\u0016¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020%H\u0016¢\u0006\u0004\b3\u0010'J\u0019\u00104\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b4\u0010\u0014J\u0019\u00106\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b8\u0010!J\u000f\u00109\u001a\u00020\u000eH\u0016¢\u0006\u0004\b9\u0010\u0010J\u0017\u0010;\u001a\u00020%2\u0006\u0010:\u001a\u00020\u000bH\u0002¢\u0006\u0004\b;\u0010<J\u001b\u0010>\u001a\u0004\u0018\u00010\u00152\b\u0010=\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020\u00152\b\u0010@\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bA\u0010?J-\u0010C\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n\u0018\u00010\u00182\b\u0010B\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020%2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\u0011H\u0002¢\u0006\u0004\bJ\u0010\u0014R\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010TR(\u0010V\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00180\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020.0-8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u00101R\u001a\u0010[\u001a\u00020\u00118\u0006X\u0086D¢\u0006\f\n\u0004\b[\u0010R\u001a\u0004\b\\\u0010!R\u0018\u0010:\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010]R\u0018\u00108\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010RR\u0016\u0010^\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010TR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010W¨\u0006`"}, d2 = {"Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;", "Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/utils/K0;", "getPartnerBuyParamsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "subscriptionsList", "()Ljava/util/List;", "", "loadSubscriptionData", "()V", "", "subscriptionId", "loadSubscriptionDetails", "(Ljava/lang/String;)V", "LK7/a;", "getCurrentSubscriptionUIDetails", "()LK7/a;", "Lkotlin/Pair;", "getOffersUIDetails", "()Lkotlin/Pair;", "Landroid/app/Activity;", "activity", "offerId", "onOfferClicked", "(Landroid/app/Activity;Ljava/lang/String;)V", "getStudentOfferId", "()Ljava/lang/String;", "onCancelSubClicked", "(Landroid/app/Activity;)V", "getCancelSubUIDetails", "", "isCancellationButtonVisible", "()Z", "showRenewalOptions", "getChosenOfferId", "Landroid/content/Intent;", "getPageResultIntent", "()Landroid/content/Intent;", "Landroidx/lifecycle/MutableLiveData;", "", "Landroid/os/Bundle;", "getPageAction", "()Landroidx/lifecycle/MutableLiveData;", "getFusePurchaseResultLiveData", "swapOutViewModel", "purchaseSubscription", "bundle", "parseArguments", "(Landroid/os/Bundle;)V", "showDetailsForSubscription", "clearDetailsFragmentParams", "currentlySelectedSubscription", "isExpiredOrCancelledSubscription", "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Z", "activeMusicSubscription", "displayMainSubscriptionDetails", "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)LK7/a;", "musicSubscription", "displayCancellationButtonDetails", "subscriptionToShowRenewOptionsFor", "displaySubscriptionRenewalOptions", "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Lkotlin/Pair;", "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;", "option", "isYearlySub", "(Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;)Z", "chosenOfferId", "updateSubscription", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;", "subscriptionDetailResponse", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;", "subscriptionResponse", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;", "TAG", "Ljava/lang/String;", "isSubscriptionCancelled", "Z", "isSubscriptionChanged", "subscriptionPageAction", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "purchaseResultLiveData", "Landroidx/lifecycle/MutableLiveData;", "getPurchaseResultLiveData", "SUBSCRIPTIONTYPE_MUSIC", "getSUBSCRIPTIONTYPE_MUSIC", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "viewmodelUpdateNeeded", "partnerBuyParamsLiveData", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Subscriptions3ViewModel extends com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM {
    public static final int $stable = 8;
    private final java.lang.String SUBSCRIPTIONTYPE_MUSIC;
    private final java.lang.String TAG;
    private com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail currentlySelectedSubscription;
    private boolean isSubscriptionCancelled;
    private boolean isSubscriptionChanged;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.K0> partnerBuyParamsLiveData;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> purchaseResultLiveData;
    private java.lang.String showDetailsForSubscription;
    private com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse subscriptionDetailResponse;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> subscriptionPageAction;
    private com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse subscriptionResponse;
    private boolean viewmodelUpdateNeeded;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$displayCancellationButtonDetails$1", f = "Subscriptions3ViewModel.kt", l = {288}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.subscription.Subscriptions3ViewModel f40307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.String> f40308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ K7.a f40309d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail f40310e;

        public a(com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r1, kotlin.jvm.internal.F<java.lang.String> r2, K7.a r3, com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r4, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.a> r5) {
                r0 = this;
                r0.f40307b = r1
                r0.f40308c = r2
                r0.f40309d = r3
                r0.f40310e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$a r0 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$a
                K7.a r3 = r6.f40309d
                com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r4 = r6.f40310e
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r1 = r6.f40307b
                kotlin.jvm.internal.F<java.lang.String> r2 = r6.f40308c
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
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$a r0 = (com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f40306a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L38
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.utils.I0 r5 = com.apple.android.music.utils.I0.f51136a
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r1 = r4.f40307b
                android.app.Application r1 = r1.getApplication()
                android.content.Context r1 = r1.getApplicationContext()
                java.lang.String r3 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r1, r3)
                kotlin.jvm.internal.F<java.lang.String> r1 = r4.f40308c
                T r1 = r1.f62969a
                java.lang.String r1 = (java.lang.String) r1
                r4.f40306a = r2
                java.lang.Object r5 = r5.h(r1, r4)
                if (r5 != r0) goto L38
                return r0
            L38:
                java.lang.String r5 = (java.lang.String) r5
                K7.a r0 = r4.f40309d
                if (r5 == 0) goto L41
                r0.f10696b = r5
                goto L49
            L41:
                com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r4 = r4.f40310e
                java.lang.String r4 = com.apple.android.music.utils.O0.c(r4)
                r0.f10696b = r4
            L49:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$loadSubscriptionData$1", f = "Subscriptions3ViewModel.kt", l = {73}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.subscription.Subscriptions3ViewModel f40312b;

        public b(com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.b> r2) {
                r0 = this;
                r0.f40312b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$b r1 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$b
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r0 = r0.f40312b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$b r0 = (com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f40311a
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r2 = r4.f40312b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L7a
                goto L2a
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                D1.v.e()     // Catch: java.lang.Exception -> L7a
                java.lang.String r5 = r2.getSUBSCRIPTIONTYPE_MUSIC()     // Catch: java.lang.Exception -> L7a
                r4.f40311a = r3     // Catch: java.lang.Exception -> L7a
                java.lang.Object r5 = Nb.j.a(r5, r4)     // Catch: java.lang.Exception -> L7a
                if (r5 != r0) goto L2a
                return r0
            L2a:
                com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse r5 = (com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse) r5     // Catch: java.lang.Exception -> L7a
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$setSubscriptionResponse$p(r2, r5)     // Catch: java.lang.Exception -> L7a
                java.util.List r4 = r5.getActive()     // Catch: java.lang.Exception -> L7a
                java.lang.Object r4 = p042bi.v.B0(r4)     // Catch: java.lang.Exception -> L7a
                com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r4 = (com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail) r4     // Catch: java.lang.Exception -> L7a
                if (r4 == 0) goto L40
                java.lang.String r4 = r4.getSubscriptionId()     // Catch: java.lang.Exception -> L7a
                goto L41
            L40:
                r4 = 0
            L41:
                if (r4 == 0) goto L4a
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$setShowDetailsForSubscription$p(r2, r4)     // Catch: java.lang.Exception -> L7a
                r2.loadSubscriptionDetails(r4)     // Catch: java.lang.Exception -> L7a
                goto L5d
            L4a:
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$getTAG$p(r2)     // Catch: java.lang.Exception -> L7a
                java.util.List r4 = r5.getActive()     // Catch: java.lang.Exception -> L7a
                r4.size()     // Catch: java.lang.Exception -> L7a
                com.apple.android.music.viewmodel.SingleLiveEventObservable r4 = r2.getSubscriptionsLiveData()     // Catch: java.lang.Exception -> L7a
                java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L7a
                r4.postValue(r0)     // Catch: java.lang.Exception -> L7a
            L5d:
                java.util.List r4 = r5.getActive()     // Catch: java.lang.Exception -> L7a
                java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: java.lang.Exception -> L7a
                java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> L7a
            L67:
                boolean r5 = r4.hasNext()     // Catch: java.lang.Exception -> L7a
                if (r5 == 0) goto L86
                java.lang.Object r5 = r4.next()     // Catch: java.lang.Exception -> L7a
                com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r5 = (com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail) r5     // Catch: java.lang.Exception -> L7a
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$getTAG$p(r2)     // Catch: java.lang.Exception -> L7a
                r5.getSubscriptionId()     // Catch: java.lang.Exception -> L7a
                goto L67
            L7a:
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$getTAG$p(r2)
                com.apple.android.music.viewmodel.SingleLiveEventObservable r4 = r2.getSubscriptionsLiveData()
                java.lang.Boolean r5 = java.lang.Boolean.FALSE
                r4.postValue(r5)
            L86:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$loadSubscriptionDetails$1", f = "Subscriptions3ViewModel.kt", l = {96}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f40314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.subscription.Subscriptions3ViewModel f40315c;

        public c(java.lang.String r1, com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.c> r3) {
                r0 = this;
                r0.f40314b = r1
                r0.f40315c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$c r2 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$c
                java.lang.String r0 = r1.f40314b
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r1 = r1.f40315c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$c r0 = (com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f40313a
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r2 = r4.f40315c
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L3e
                goto L28
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                D1.v.e()     // Catch: java.lang.Exception -> L3e
                java.lang.String r5 = r4.f40314b     // Catch: java.lang.Exception -> L3e
                r4.f40313a = r3     // Catch: java.lang.Exception -> L3e
                java.lang.Object r5 = Nb.f.a(r5, r4)     // Catch: java.lang.Exception -> L3e
                if (r5 != r0) goto L28
                return r0
            L28:
                com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse r5 = (com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse) r5     // Catch: java.lang.Exception -> L3e
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$setSubscriptionDetailResponse$p(r2, r5)     // Catch: java.lang.Exception -> L3e
                com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r4 = r5.getSubscription()     // Catch: java.lang.Exception -> L3e
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$setCurrentlySelectedSubscription$p(r2, r4)     // Catch: java.lang.Exception -> L3e
                com.apple.android.music.viewmodel.SingleLiveEventObservable r4 = r2.getSubscriptionDetailLiveData()     // Catch: java.lang.Exception -> L3e
                java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L3e
                r4.postValue(r5)     // Catch: java.lang.Exception -> L3e
                goto L4a
            L3e:
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$getTAG$p(r2)
                com.apple.android.music.viewmodel.SingleLiveEventObservable r4 = r2.getSubscriptionDetailLiveData()
                java.lang.Boolean r5 = java.lang.Boolean.FALSE
                r4.postValue(r5)
            L4a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$onCancelSubClicked$1$1", f = "Subscriptions3ViewModel.kt", l = {132}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f40317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.subscription.Subscriptions3ViewModel f40318c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$onCancelSubClicked$1$1$1$1", f = "Subscriptions3ViewModel.kt", l = {136}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f40319a;

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d$a r0 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d$a
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d$a r0 = (com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.d.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f40319a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L27
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    Qb.a r4 = Qb.a.f15781a
                    r3.f40319a = r2
                    r4.getClass()
                    r1 = 2
                    java.lang.Object r3 = Qb.a.d(r4, r2, r3, r1)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public d(java.lang.String r1, com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.d> r3) {
                r0 = this;
                r0.f40317b = r1
                r0.f40318c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d r2 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d
                java.lang.String r0 = r1.f40317b
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r1 = r1.f40318c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d r0 = (com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f40316a
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L16
                if (r1 != r3) goto Le
                p020ai.r.b(r6)
                goto L32
            Le:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L16:
                p020ai.r.b(r6)
                Qb.a r6 = Qb.a.f15781a
                r5.f40316a = r3
                r6.getClass()
                Xj.c r6 = Nj.Y.f13596a
                Xj.b r6 = Xj.b.f26480b
                Qb.b r1 = new Qb.b
                java.lang.String r4 = r5.f40317b
                r1.<init>(r4, r2)
                java.lang.Object r6 = Nj.C1699g.f(r6, r1, r5)
                if (r6 != r0) goto L32
                return r0
            L32:
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r5 = r5.f40318c
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$setSubscriptionCancelled$p(r5, r3)
                u3.a r6 = androidx.lifecycle.c0.a(r5)
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d$a r0 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d$a
                r1 = 2
                r0.<init>(r1, r2)
                r1 = 3
                Nj.C1699g.c(r6, r2, r2, r0, r1)
                r5.loadSubscriptionData()
                androidx.lifecycle.MutableLiveData r5 = r5.getPurchaseResultLiveData()
                java.lang.Integer r6 = new java.lang.Integer
                r0 = 114(0x72, float:1.6E-43)
                r6.<init>(r0)
                r5.postValue(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$purchaseSubscription$2$1", f = "Subscriptions3ViewModel.kt", l = {388, 393}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f40321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.subscription.Subscriptions3ViewModel f40322c;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f40323a = null;

            static {
                    Qb.g[] r0 = Qb.g.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Qb.g r1 = Qb.g.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Qb.g r1 = Qb.g.FAILED     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Qb.g r1 = Qb.g.CANCELLED     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.e.a.f40323a = r0
                    return
            }
        }

        public e(java.lang.String r1, com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.e> r3) {
                r0 = this;
                r0.f40321b = r1
                r0.f40322c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$e r2 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$e
                java.lang.String r0 = r1.f40321b
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r1 = r1.f40322c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$e r0 = (com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f40320a
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r2 = r7.f40322c
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1c
                if (r1 != r4) goto L14
                p020ai.r.b(r8)
                goto L8d
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1c:
                p020ai.r.b(r8)
                goto L33
            L20:
                p020ai.r.b(r8)
                Qb.a r8 = Qb.a.f15781a
                r7.f40320a = r3
                java.lang.String r1 = r7.f40321b
                r8.getClass()
                java.lang.Object r8 = Qb.a.l(r1, r7)
                if (r8 != r0) goto L33
                goto L8c
            L33:
                Qb.g r8 = (Qb.g) r8
                int[] r1 = com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.e.a.f40323a
                int r8 = r8.ordinal()
                r8 = r1[r8]
                if (r8 == r3) goto L6e
                if (r8 == r4) goto L5c
                r7 = 3
                if (r8 != r7) goto L56
                androidx.lifecycle.MutableLiveData r7 = r2.getPurchaseResultLiveData()
                java.lang.Integer r8 = new java.lang.Integer
                r0 = 111(0x6f, float:1.56E-43)
                r8.<init>(r0)
                r7.postValue(r8)
                r2.setPurchaseSubscriptionInProgress(r5)
                goto L95
            L56:
                ai.n r7 = new ai.n
                r7.<init>()
                throw r7
            L5c:
                androidx.lifecycle.MutableLiveData r7 = r2.getPurchaseResultLiveData()
                java.lang.Integer r8 = new java.lang.Integer
                r0 = 112(0x70, float:1.57E-43)
                r8.<init>(r0)
                r7.postValue(r8)
                r2.setPurchaseSubscriptionInProgress(r5)
                goto L95
            L6e:
                androidx.lifecycle.MutableLiveData r8 = r2.getPurchaseResultLiveData()
                java.lang.Integer r1 = new java.lang.Integer
                r6 = 110(0x6e, float:1.54E-43)
                r1.<init>(r6)
                r8.postValue(r1)
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$setSubscriptionChanged$p(r2, r3)
                Qb.a r8 = Qb.a.f15781a
                r7.f40320a = r4
                r8.getClass()
                java.lang.Object r8 = Qb.a.d(r8, r3, r7, r4)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r8 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r8
                r2.setPurchaseSubscriptionInProgress(r5)
                r2.loadSubscriptionData()
            L95:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public Subscriptions3ViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "app"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.lang.String r2 = "Subscriptions3ViewModel"
            r1.TAG = r2
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r2.<init>()
            r1.subscriptionPageAction = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.purchaseResultLiveData = r2
            java.lang.String r2 = "Music"
            r1.SUBSCRIPTIONTYPE_MUSIC = r2
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r2.<init>()
            r1.partnerBuyParamsLiveData = r2
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ void access$setCurrentlySelectedSubscription$p(com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r0, com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r1) {
            r0.currentlySelectedSubscription = r1
            return
    }

    public static final /* synthetic */ void access$setShowDetailsForSubscription$p(com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r0, java.lang.String r1) {
            r0.showDetailsForSubscription = r1
            return
    }

    public static final /* synthetic */ void access$setSubscriptionCancelled$p(com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r0, boolean r1) {
            r0.isSubscriptionCancelled = r1
            return
    }

    public static final /* synthetic */ void access$setSubscriptionChanged$p(com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r0, boolean r1) {
            r0.isSubscriptionChanged = r1
            return
    }

    public static final /* synthetic */ void access$setSubscriptionDetailResponse$p(com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r0, com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse r1) {
            r0.subscriptionDetailResponse = r1
            return
    }

    public static final /* synthetic */ void access$setSubscriptionResponse$p(com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r0, com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse r1) {
            r0.subscriptionResponse = r1
            return
    }

    private final K7.a displayCancellationButtonDetails(com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r9) {
            r8 = this;
            K7.a r3 = new K7.a
            r3.<init>()
            if (r9 == 0) goto Ldd
            boolean r0 = r8.isExpiredOrCancelledSubscription(r9)
            if (r0 != 0) goto Ldd
            boolean r0 = r9.isAutoRenewEnabled()
            if (r0 != 0) goto L1b
            boolean r0 = r9.isInFreeTrialPeriod()
            if (r0 != 0) goto L1b
            goto Ldd
        L1b:
            com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo r0 = r9.getChannelInfo()
            r6 = 0
            if (r0 == 0) goto L29
            boolean r1 = r0.isChannelFundedSubscription()
            if (r1 == 0) goto L29
            goto L2a
        L29:
            r0 = r6
        L2a:
            if (r0 == 0) goto L70
            r0.getPartnerSpecificLink()
            java.lang.String r8 = r0.getPartnerSpecificLink()
            if (r8 == 0) goto L58
            int r8 = r8.length()
            if (r8 != 0) goto L3c
            goto L58
        L3c:
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.a.c()
            java.lang.String r9 = r0.getProviderName()
            java.lang.String r0 = r0.getPartnerSpecificLink()
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r0}
            r0 = 2132017917(0x7f1402fd, float:1.9674126E38)
            java.lang.String r8 = r8.getString(r0, r9)
            r3.f10696b = r8
            return r3
        L58:
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.a.c()
            java.lang.String r9 = r0.getProviderName()
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r0 = 2132017916(0x7f1402fc, float:1.9674124E38)
            java.lang.String r8 = r8.getString(r0, r9)
            r3.f10696b = r8
            return r3
        L70:
            boolean r0 = r9.isServiceTypeMusic()
            if (r0 == 0) goto Ldd
            r9.isInFreeTrialPeriod()
            r9.isEligibleForTrialCancellation()
            boolean r0 = r9.isInFreeTrialPeriod()
            if (r0 != 0) goto L8c
            boolean r0 = r9.isEligibleForTrialCancellation()
            if (r0 == 0) goto L89
            goto L8c
        L89:
            java.lang.String r0 = "Finance.Subscriptions.CancelSubscription"
            goto L8e
        L8c:
            java.lang.String r0 = "Finance.Subscriptions.CancelFreeTrial"
        L8e:
            com.apple.android.music.utils.I0 r1 = com.apple.android.music.utils.I0.f51136a
            r1.getClass()
            com.apple.android.music.utils.StoreLoc r1 = com.apple.android.music.utils.I0.e()
            if (r1 == 0) goto L9e
            java.lang.String r0 = r1.getValueByKey(r0)
            goto L9f
        L9e:
            r0 = r6
        L9f:
            r3.f10695a = r0
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            boolean r0 = r9.isInFreeTrialPeriod()
            if (r0 == 0) goto Lb7
            boolean r0 = r9.isEligibleForTrialCancellation()
            if (r0 == 0) goto Lb7
            java.lang.String r0 = "Finance.Subscriptions.HardCancelSubscriptionDetail"
            r2.f62969a = r0
            goto Lbf
        Lb7:
            boolean r0 = r8.isSubscriptionCancelled
            if (r0 == 0) goto Lbf
            java.lang.String r0 = "Finance.Subscriptions.States.HardCancels.Now"
            r2.f62969a = r0
        Lbf:
            T r0 = r2.f62969a
            if (r0 == 0) goto Ld4
            u3.a r7 = androidx.lifecycle.c0.a(r8)
            com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$a r0 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$a
            r5 = 0
            r1 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = 3
            Nj.C1699g.c(r7, r6, r6, r0, r8)
            return r3
        Ld4:
            r4 = r9
            java.lang.String r8 = com.apple.android.music.utils.O0.c(r4)
            if (r8 == 0) goto Ldd
            r3.f10696b = r8
        Ldd:
            return r3
    }

    private final K7.a displayMainSubscriptionDetails(com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r12) {
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L20f
            android.app.Application r1 = r11.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            K7.a r2 = new K7.a
            r2.<init>()
            com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo r3 = r12.getChannelInfo()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L24
            com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo r3 = r12.getChannelInfo()
            boolean r3 = r3.isChannelFundedSubscription()
            if (r3 != r4) goto L24
            r3 = r4
            goto L25
        L24:
            r3 = r5
        L25:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r6 = r12.getLatestPlan()
            java.lang.String r7 = ")"
            java.lang.String r8 = " ("
            java.lang.String r9 = ""
            if (r6 != 0) goto L34
            r3 = r0
            goto Lbe
        L34:
            boolean r6 = r12.isServiceTypeBundle()
            if (r6 == 0) goto L52
            r3 = 2132017634(0x7f1401e2, float:1.9673552E38)
            java.lang.String r3 = r1.getString(r3)
            com.apple.android.music.storeapi.model.responses.subscription.Plan r6 = r12.getLatestPlan()
            java.lang.String r6 = r6.getDisplayName()
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r3 = java.lang.String.format(r3, r6)
            goto Lbe
        L52:
            boolean r6 = r12.getShowFamilyName()
            if (r6 == 0) goto L7c
            java.lang.String r6 = r12.getFamilyName()
            if (r6 == 0) goto L7c
            java.lang.String r6 = r12.getFamilyName()
            java.lang.String r10 = r12.getPublicationName()
            boolean r6 = r6.equals(r10)
            if (r6 != 0) goto L7c
            java.lang.String r6 = r12.getFamilyName()
            com.apple.android.music.storeapi.model.responses.subscription.Plan r10 = r12.getLatestPlan()
            java.lang.String r10 = r10.getDisplayName()
            boolean r6 = r6.equals(r10)
        L7c:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r6 = r12.getLatestPlan()
            java.lang.String r6 = r6.getPeriod()
            java.lang.String r6 = com.apple.android.music.utils.I0.c(r6, r4)
            if (r6 == 0) goto L8f
            java.lang.String r6 = F9.j.c(r8, r6, r7)
            goto L90
        L8f:
            r6 = r9
        L90:
            if (r3 == 0) goto La7
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r9)
            com.apple.android.music.storeapi.model.responses.subscription.Plan r6 = r12.getLatestPlan()
            java.lang.String r6 = r6.getDisplayName()
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            goto Lbe
        La7:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r9)
            com.apple.android.music.storeapi.model.responses.subscription.Plan r10 = r12.getLatestPlan()
            java.lang.String r10 = r10.getDisplayName()
            r3.append(r10)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
        Lbe:
            r2.f10696b = r3
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r3 = r11.currentlySelectedSubscription
            if (r3 == 0) goto Lc9
            boolean r3 = r3.isServiceTypeBundle()
            goto Lca
        Lc9:
            r3 = r5
        Lca:
            if (r3 == 0) goto L10a
            boolean r6 = r12.isInFreeTrialPeriod()
            if (r6 == 0) goto L10a
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r11 = r11.currentlySelectedSubscription
            kotlin.jvm.internal.l.d(r11)
            long r3 = r11.getExpirationTimestamp()
            r5 = 86400000(0x5265c00, double:4.2687272E-316)
            long r3 = r3 + r5
            r11 = 2
            java.text.DateFormat r11 = java.text.DateFormat.getDateInstance(r11)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r11 = r11.format(r3)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            r3 = 2132017673(0x7f140209, float:1.9673631E38)
            java.lang.String r11 = r1.getString(r3, r11)
            r2.f10699e = r11
            java.lang.String r11 = r12.getExpirationDateValue()
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            r3 = 2132017633(0x7f1401e1, float:1.967355E38)
            java.lang.String r11 = r1.getString(r3, r11)
            goto L1eb
        L10a:
            if (r3 == 0) goto L1a5
            com.apple.android.music.storeapi.model.responses.subscription.Plan r11 = r12.getLatestPlan()
            if (r11 == 0) goto L117
            java.lang.String r11 = r11.getPeriod()
            goto L118
        L117:
            r11 = r0
        L118:
            java.lang.String r11 = com.apple.android.music.utils.I0.c(r11, r5)
            if (r11 != 0) goto L11f
            goto L123
        L11f:
            java.lang.String r9 = F9.j.c(r8, r11, r7)
        L123:
            java.lang.Object[] r11 = new java.lang.Object[]{r9}
            r3 = 2132017674(0x7f14020a, float:1.9673633E38)
            java.lang.String r11 = r1.getString(r3, r11)
            r2.f10698d = r11
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            java.lang.String r3 = r12.getExpirationDate()
            java.lang.String r6 = "date"
            if (r3 == 0) goto L145
            java.lang.String r3 = r12.getExpirationDate()
            r11.put(r6, r3)
            goto L156
        L145:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r3 = r12.getLatestPlan()
            if (r3 == 0) goto L156
            com.apple.android.music.storeapi.model.responses.subscription.Plan r3 = r12.getLatestPlan()
            java.lang.String r3 = r3.getExpirationDateFormattedInShortMonthDayYear()
            r11.put(r6, r3)
        L156:
            boolean r3 = r12.isInFreeTrialPeriod()
            if (r3 != 0) goto L17b
            com.apple.android.music.storeapi.model.responses.subscription.Plan r3 = r12.getLatestPlan()
            if (r3 == 0) goto L17b
            com.apple.android.music.storeapi.model.responses.subscription.Plan r3 = r12.getNextPlan()
            if (r3 == 0) goto L17b
            com.apple.android.music.storeapi.model.responses.subscription.Plan r3 = r12.getNextPlan()
            java.lang.String r3 = r3.getSalableAdamId()
            com.apple.android.music.storeapi.model.responses.subscription.Plan r6 = r12.getLatestPlan()
            java.lang.String r6 = r6.getSalableAdamId()
            if (r3 == r6) goto L17b
            goto L17c
        L17b:
            r4 = r5
        L17c:
            boolean r3 = r12.isAutoRenewEnabled()
            if (r3 == 0) goto L18f
            boolean r3 = r12.isInFreeTrialPeriod()
            if (r3 == 0) goto L18f
            java.lang.String r3 = "Finance.Subscriptions.RenewDate"
            java.lang.String r11 = com.apple.android.music.utils.I0.f(r3, r11)
            goto L1eb
        L18f:
            boolean r3 = r12.isAutoRenewEnabled()
            if (r3 == 0) goto L19e
            if (r4 != 0) goto L19e
            java.lang.String r3 = "Finance.Subscriptions.NextBillingDate"
            java.lang.String r11 = com.apple.android.music.utils.I0.f(r3, r11)
            goto L1eb
        L19e:
            java.lang.String r3 = "Finance.Subscriptions.ExpiresDate"
            java.lang.String r11 = com.apple.android.music.utils.I0.f(r3, r11)
            goto L1eb
        L1a5:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r11 = r12.getLatestPlan()
            if (r11 == 0) goto L1b0
            java.lang.String r3 = r11.getExpirationDateFormattedInShortMonthDayYear()
            goto L1b1
        L1b0:
            r3 = r0
        L1b1:
            if (r11 == 0) goto L1ea
            if (r3 != 0) goto L1b6
            goto L1ea
        L1b6:
            java.lang.String r11 = r11.getSalableAdamId()
            com.apple.android.music.storeapi.model.responses.subscription.Plan r4 = r12.getNextPlan()
            if (r4 == 0) goto L1c5
            java.lang.String r4 = r4.getSalableAdamId()
            goto L1c6
        L1c5:
            r4 = r0
        L1c6:
            boolean r11 = kotlin.jvm.internal.l.c(r11, r4)
            if (r11 == 0) goto L1de
            boolean r11 = r12.isAutoRenewEnabled()
            if (r11 == 0) goto L1de
            r11 = 2132019958(0x7f140af6, float:1.9678266E38)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r11 = r1.getString(r11, r3)
            goto L1eb
        L1de:
            r11 = 2132019957(0x7f140af5, float:1.9678264E38)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r11 = r1.getString(r11, r3)
            goto L1eb
        L1ea:
            r11 = r0
        L1eb:
            com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo r12 = r12.getChannelInfo()
            if (r12 == 0) goto L1f8
            boolean r3 = r12.isChannelFundedSubscription()
            if (r3 == 0) goto L1f8
            r0 = r12
        L1f8:
            if (r0 == 0) goto L20c
            java.lang.String r11 = r0.getProviderName()
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            r12 = 2132017915(0x7f1402fb, float:1.9674122E38)
            java.lang.String r11 = r1.getString(r12, r11)
            r2.f10700f = r11
            return r2
        L20c:
            r2.f10697c = r11
            return r2
        L20f:
            return r0
    }

    private final kotlin.Pair<K7.a, java.util.List<K7.a>> displaySubscriptionRenewalOptions(com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r15) {
            r14 = this;
            r0 = 0
            if (r15 == 0) goto L1e9
            java.util.List r1 = r15.getRenewalOptions()
            if (r1 == 0) goto L1e9
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            if (r1 != r2) goto L1e9
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            lb.b r3 = D1.v.e()
            java.lang.String r3 = r3.k()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r4 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY
            java.lang.String r4 = r4.getStoreFrontId()
            r5 = 0
            boolean r4 = Gj.w.E(r3, r4, r5)
            if (r4 != 0) goto L48
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r4 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_SOUTHAFRICA
            java.lang.String r4 = r4.getStoreFrontId()
            boolean r4 = Gj.w.E(r3, r4, r5)
            if (r4 != 0) goto L48
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r4 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_ISRAEL
            java.lang.String r4 = r4.getStoreFrontId()
            boolean r3 = Gj.w.E(r3, r4, r5)
            if (r3 == 0) goto L46
            goto L48
        L46:
            r3 = r5
            goto L49
        L48:
            r3 = r2
        L49:
            android.app.Application r4 = r14.getApplication()
            android.content.Context r4 = r4.getApplicationContext()
            K7.a r6 = new K7.a
            r6.<init>()
            if (r3 != r2) goto L5c
            r3 = 2132017496(0x7f140158, float:1.9673272E38)
            goto L5f
        L5c:
            r3 = 2132017495(0x7f140157, float:1.967327E38)
        L5f:
            java.lang.String r3 = r4.getString(r3)
            java.lang.String r7 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r7)
            r6.f10695a = r3
            r6.toString()
            java.util.List r3 = r15.getRenewalOptions()
            if (r3 == 0) goto L1e3
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L79:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L1e3
            java.lang.Object r7 = r3.next()
            com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions r7 = (com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions) r7
            java.util.Objects.toString(r7)
            K7.a r8 = new K7.a
            r8.<init>()
            java.lang.String r9 = r7.getAdamIdValue()
            r8.f10702h = r9
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.lang.String r10 = r7.getPrice()
            java.lang.String r11 = "price"
            r9.put(r11, r10)
            java.lang.String r10 = r7.getPeriod()
            java.lang.String r10 = com.apple.android.music.utils.I0.c(r10, r2)
            java.lang.String r11 = "period"
            r9.put(r11, r10)
            java.lang.String r10 = "trialPrice"
            java.lang.String r11 = r7.getTrialPrice()
            r9.put(r10, r11)
            java.lang.String r10 = r7.getPeriod()
            java.lang.String r10 = com.apple.android.music.utils.I0.c(r10, r2)
            java.lang.String r11 = "trialPeriod"
            r9.put(r11, r10)
            java.lang.String r10 = r7.getTrialPeriod()
            if (r10 == 0) goto L10c
            boolean r10 = r7.isFreeTrial()
            if (r10 == 0) goto Ld3
            java.lang.String r10 = "Finance.Subscriptions.RenewalOption.period.FreeTrialOffer"
            goto L107
        Ld3:
            java.lang.String r10 = r7.getTrialOfferPeriod()
            if (r10 == 0) goto Lfc
            java.lang.String r10 = r7.getTrialOfferPeriod()
            java.lang.String r11 = r7.getTrialPeriod()
            if (r10 == r11) goto Lfc
            boolean r10 = r7.isDiscounted()
            if (r10 == 0) goto Lec
            java.lang.String r10 = "Finance.Subscriptions.RenewalOption.period.PeriodicallyPaidDiscountedOffer"
            goto Lee
        Lec:
            java.lang.String r10 = "Finance.Subscriptions.RenewalOption.period.PeriodicallyPaidTrialOffer"
        Lee:
            java.lang.String r11 = r7.getPeriod()
            java.lang.String r11 = com.apple.android.music.utils.I0.c(r11, r2)
            java.lang.String r12 = "trialPaymentPeriod"
            r9.put(r12, r11)
            goto L107
        Lfc:
            boolean r10 = r7.isDiscounted()
            if (r10 == 0) goto L105
            java.lang.String r10 = "Finance.Subscriptions.RenewalOption.period.DiscountedOffer"
            goto L107
        L105:
            java.lang.String r10 = "Finance.Subscriptions.RenewalOption.period.PaidTrialOffer"
        L107:
            java.lang.String r9 = com.apple.android.music.utils.I0.f(r10, r9)
            goto L114
        L10c:
            java.lang.String r9 = r7.getPeriod()
            java.lang.String r9 = com.apple.android.music.utils.I0.c(r9, r2)
        L114:
            boolean r10 = r15.isServiceTypeAppleCare()
            java.lang.String r11 = ""
            if (r10 == 0) goto L11d
            goto L13c
        L11d:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r12 = r7.getDisplayName()
            r10.append(r12)
            if (r9 != 0) goto L12d
            r9 = r11
            goto L135
        L12d:
            java.lang.String r12 = " ("
            java.lang.String r13 = ")"
            java.lang.String r9 = F9.j.c(r12, r9, r13)
        L135:
            r10.append(r9)
            java.lang.String r9 = r10.toString()
        L13c:
            r8.f10695a = r9
            boolean r9 = r15.isAutoRenewEnabled()
            if (r9 == 0) goto L1ce
            boolean r9 = r15.isServiceTypeBundle()
            if (r9 == 0) goto L154
            r9 = 2132017675(0x7f14020b, float:1.9673635E38)
            java.lang.String r9 = r4.getString(r9)
            r8.f10696b = r9
            goto L1b0
        L154:
            boolean r9 = r7.isSalableSelected()
            if (r9 == 0) goto L1ad
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.lang.String r10 = r15.getExpirationDateValue()
            java.lang.String r11 = "date"
            r9.put(r11, r10)
            com.apple.android.music.storeapi.model.responses.subscription.Plan r10 = r15.getLatestPlan()
            if (r10 == 0) goto L1a6
            com.apple.android.music.storeapi.model.responses.subscription.Plan r10 = r15.getNextPlan()
            if (r10 != 0) goto L175
            goto L1a6
        L175:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r10 = r15.getNextPlan()
            java.lang.String r10 = r10.getSalableAdamId()
            java.lang.String r11 = r7.getAdamIdValue()
            boolean r10 = r10.equalsIgnoreCase(r11)
            com.apple.android.music.storeapi.model.responses.subscription.Plan r11 = r15.getNextPlan()
            java.lang.String r11 = r11.getSalableAdamId()
            com.apple.android.music.storeapi.model.responses.subscription.Plan r12 = r15.getLatestPlan()
            java.lang.String r12 = r12.getSalableAdamId()
            boolean r11 = r11.equalsIgnoreCase(r12)
            if (r10 == 0) goto L1a6
            if (r11 != 0) goto L1a6
            boolean r10 = r15.isInFreeTrialPeriod()
            if (r10 == 0) goto L1a6
            java.lang.String r10 = "Finance.Subscriptions.Begins"
            goto L1a8
        L1a6:
            java.lang.String r10 = "Finance.Subscriptions.RenewDate"
        L1a8:
            java.lang.String r9 = com.apple.android.music.utils.I0.f(r10, r9)
            goto L1ae
        L1ad:
            r9 = r0
        L1ae:
            r8.f10696b = r9
        L1b0:
            boolean r9 = r7.isStudent()
            if (r9 == 0) goto L1bf
            r9 = 2132017507(0x7f140163, float:1.9673294E38)
            java.lang.String r9 = r4.getString(r9)
            r8.f10696b = r9
        L1bf:
            java.lang.String r9 = r7.getPrice()
            r8.f10699e = r9
            boolean r9 = r7.isSalableSelected()
            if (r9 == 0) goto L1d8
            r8.f10701g = r2
            goto L1d8
        L1ce:
            java.lang.String r9 = r7.getPrice()
            r8.f10699e = r9
            r8.f10696b = r11
            r8.f10701g = r5
        L1d8:
            boolean r7 = r14.isYearlySub(r7)
            if (r7 != 0) goto L79
            r1.add(r8)
            goto L79
        L1e3:
            kotlin.Pair r14 = new kotlin.Pair
            r14.<init>(r6, r1)
            return r14
        L1e9:
            return r0
    }

    private final boolean isExpiredOrCancelledSubscription(com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r5) {
            r4 = this;
            com.apple.android.music.storeapi.model.responses.subscription.Plan r4 = r5.getLatestPlan()
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L10
            boolean r4 = r4.getInGracePeriod()
            if (r4 != r1) goto L10
            r4 = r1
            goto L11
        L10:
            r4 = r0
        L11:
            java.lang.String r2 = r5.getStatus()
            com.apple.android.music.utils.O0$b r3 = com.apple.android.music.utils.O0.b.EXPIRED
            java.lang.String r3 = r3.a()
            boolean r2 = Gj.w.y(r2, r3, r1)
            if (r2 == 0) goto L24
            if (r4 == 0) goto L24
            return r1
        L24:
            java.lang.String r4 = r5.getStatus()
            com.apple.android.music.utils.O0$b r2 = com.apple.android.music.utils.O0.b.CANCELLED
            java.lang.String r2 = r2.a()
            boolean r4 = Gj.w.y(r4, r2, r1)
            if (r4 == 0) goto L3b
            boolean r4 = r5.isInFreeTrialPeriod()
            if (r4 != 0) goto L3b
            return r1
        L3b:
            return r0
    }

    private final boolean isYearlySub(com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions r3) {
            r2 = this;
            java.lang.String r2 = r3.getPeriod()
            com.apple.android.music.utils.O0$a r2 = com.apple.android.music.utils.O0.b(r2)
            r3.getPeriod()
            long r2 = r2.f51157a
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto L15
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    private final void updateSubscription(java.lang.String r7) {
            r6 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r6.currentlySelectedSubscription
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getRenewalOptions()
            if (r0 == 0) goto L2b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            r3 = r2
        L13:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L2c
            java.lang.Object r4 = r0.next()
            com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions r4 = (com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions) r4
            java.lang.String r5 = r4.getAdamIdValue()
            boolean r5 = Gj.w.y(r5, r7, r1)
            if (r5 == 0) goto L13
            r3 = r4
            goto L13
        L2b:
            r3 = r2
        L2c:
            if (r3 == 0) goto L9f
            r3.toString()
            boolean r7 = r3.isSalableSelected()
            if (r7 == 0) goto L47
            boolean r7 = r3.isSalableSelected()
            if (r7 == 0) goto L9f
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r7 = r6.currentlySelectedSubscription
            if (r7 == 0) goto L9f
            boolean r7 = r7.isAutoRenewEnabled()
            if (r7 != 0) goto L9f
        L47:
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse r7 = r6.subscriptionResponse
            if (r7 == 0) goto L50
            com.apple.android.music.storeapi.model.responses.subscription.UserInfo r7 = r7.getUserInfo()
            goto L51
        L50:
            r7 = r2
        L51:
            if (r7 == 0) goto L66
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse r7 = r6.subscriptionResponse
            if (r7 == 0) goto L5c
            com.apple.android.music.storeapi.model.responses.subscription.UserInfo r7 = r7.getUserInfo()
            goto L5d
        L5c:
            r7 = r2
        L5d:
            kotlin.jvm.internal.l.d(r7)
            boolean r7 = r7.isValidStudent()
            if (r7 != 0) goto L79
        L66:
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse r7 = r6.subscriptionResponse
            if (r7 == 0) goto L6f
            com.apple.android.music.storeapi.model.responses.subscription.UserInfo r7 = r7.getUserInfo()
            goto L70
        L6f:
            r7 = r2
        L70:
            kotlin.jvm.internal.l.d(r7)
            boolean r7 = r7.isStudent()
            if (r7 == 0) goto L7a
        L79:
            r1 = 1
        L7a:
            boolean r7 = r3.getIsStudent()
            if (r7 == 0) goto L98
            if (r1 != 0) goto L98
            android.net.Uri r7 = r6.getStudentVerificationTokens()
            if (r7 != 0) goto L98
            com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> r6 = r6.subscriptionPageAction
            kotlin.Pair r7 = new kotlin.Pair
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.<init>(r0, r2)
            r6.postValue(r7)
            return
        L98:
            java.lang.String r7 = r3.getAdamIdValue()
            r6.purchaseSubscription(r7)
        L9f:
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void clearDetailsFragmentParams() {
            r1 = this;
            r0 = 0
            r1.showDetailsForSubscription = r0
            r1.currentlySelectedSubscription = r0
            r1.subscriptionDetailResponse = r0
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public K7.a getCancelSubUIDetails() {
            r1 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r1.currentlySelectedSubscription
            K7.a r1 = r1.displayCancellationButtonDetails(r0)
            return r1
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public java.lang.String getChosenOfferId() {
            r2 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r2 = r2.currentlySelectedSubscription
            if (r2 == 0) goto L27
            java.util.List r2 = r2.getRenewalOptions()
            if (r2 == 0) goto L27
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r2.next()
            com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions r0 = (com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions) r0
            boolean r1 = r0.isSalableSelected()
            if (r1 == 0) goto L10
            java.lang.String r2 = r0.getAdamIdValue()
            return r2
        L27:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public K7.a getCurrentSubscriptionUIDetails() {
            r1 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r1.currentlySelectedSubscription
            K7.a r1 = r1.displayMainSubscriptionDetails(r0)
            return r1
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getFusePurchaseResultLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.purchaseResultLiveData
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public kotlin.Pair<K7.a, java.util.List<K7.a>> getOffersUIDetails() {
            r1 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r1.currentlySelectedSubscription
            kotlin.Pair r1 = r1.displaySubscriptionRenewalOptions(r0)
            return r1
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM, com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, android.os.Bundle>> getPageAction() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> r0 = r0.subscriptionPageAction
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public android.content.Intent getPageResultIntent() {
            r1 = this;
            boolean r0 = r1.isSubscriptionChanged
            if (r0 != 0) goto Lb
            boolean r1 = r1.isSubscriptionCancelled
            if (r1 == 0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            return r1
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.K0> getPartnerBuyParamsLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.K0> r0 = r0.partnerBuyParamsLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getPurchaseResultLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.purchaseResultLiveData
            return r0
    }

    public final java.lang.String getSUBSCRIPTIONTYPE_MUSIC() {
            r0 = this;
            java.lang.String r0 = r0.SUBSCRIPTIONTYPE_MUSIC
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public java.lang.String getStudentOfferId() {
            r2 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r2 = r2.currentlySelectedSubscription
            if (r2 == 0) goto L27
            java.util.List r2 = r2.getRenewalOptions()
            if (r2 == 0) goto L27
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r2.next()
            com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions r0 = (com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions) r0
            boolean r1 = r0.isStudent()
            if (r1 == 0) goto L10
            java.lang.String r2 = r0.getAdamIdValue()
            return r2
        L27:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean isCancellationButtonVisible() {
            r2 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r2.currentlySelectedSubscription
            if (r0 == 0) goto L1e
            boolean r1 = r0.isServiceTypeMusic()
            if (r1 == 0) goto L1c
            boolean r2 = r2.isExpiredOrCancelledSubscription(r0)
            if (r2 != 0) goto L1c
            boolean r2 = r0.isAutoRenewEnabled()
            if (r2 != 0) goto L1e
            boolean r2 = r0.isInFreeTrialPeriod()
            if (r2 != 0) goto L1e
        L1c:
            r2 = 0
            return r2
        L1e:
            r2 = 1
            return r2
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void loadSubscriptionData() {
            r3 = this;
            r0 = 0
            r3.viewmodelUpdateNeeded = r0
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$b r1 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$b
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void loadSubscriptionDetails(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "subscriptionId"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$c r1 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$c
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onCancelSubClicked(android.app.Activity r4) {
            r3 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r4 = r3.currentlySelectedSubscription
            if (r4 == 0) goto L1d
            java.lang.String r4 = r4.getSubscriptionId()
            if (r4 == 0) goto L1d
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d r1 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L1d:
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onOfferClicked(android.app.Activity r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "offerId"
            kotlin.jvm.internal.l.g(r3, r2)
            r1.updateSubscription(r3)
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void parseArguments(android.os.Bundle r3) {
            r2 = this;
            if (r3 == 0) goto L10
            java.lang.String r0 = "show_subscription_detail"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L10
            java.lang.String r3 = r3.getString(r0)
            r2.showDetailsForSubscription = r3
        L10:
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void purchaseSubscription(java.lang.String r7) {
            r6 = this;
            android.app.Application r0 = r6.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            kotlin.jvm.internal.l.d(r0)
            com.apple.android.music.utils.C4153i.v(r0)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<java.lang.Integer, android.os.Bundle>> r1 = r6.subscriptionPageAction
            kotlin.Pair r2 = new kotlin.Pair
            r3 = 103(0x67, float:1.44E-43)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 0
            r2.<init>(r3, r4)
            r1.postValue(r2)
            boolean r0 = com.apple.android.music.utils.C4153i.v(r0)
            if (r0 == 0) goto L3d
            java.lang.String r0 = "adamId_to_buy"
            java.util.HashMap r7 = J3.B.b(r0, r7)
            r0 = 1
            r6.viewmodelUpdateNeeded = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.K0> r6 = r6.partnerBuyParamsLiveData
            com.apple.android.music.utils.K0 r0 = new com.apple.android.music.utils.K0
            java.lang.String r1 = "goslo"
            r0.<init>(r1)
            r0.f51144d = r7
            r6.postValue(r0)
            return
        L3d:
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r6.currentlySelectedSubscription
            if (r0 == 0) goto L67
            java.util.List r0 = r0.getRenewalOptions()
            if (r0 == 0) goto L67
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            r1 = r4
        L4e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L68
            java.lang.Object r2 = r0.next()
            com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions r2 = (com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions) r2
            java.lang.String r3 = r2.getAdamIdValue()
            r5 = 0
            boolean r3 = Gj.w.y(r3, r7, r5)
            if (r3 == 0) goto L4e
            r1 = r2
            goto L4e
        L67:
            r1 = r4
        L68:
            if (r1 == 0) goto L6f
            java.lang.String r7 = r1.getBuyParams()
            goto L70
        L6f:
            r7 = r4
        L70:
            if (r7 != 0) goto L7d
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r7 = r6.purchaseResultLiveData
            r0 = 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.postValue(r0)
        L7d:
            if (r1 == 0) goto L92
            java.lang.String r7 = r1.getBuyParams()
            if (r7 == 0) goto L92
            u3.a r0 = androidx.lifecycle.c0.a(r6)
            com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$e r1 = new com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$e
            r1.<init>(r7, r6, r4)
            r6 = 3
            Nj.C1699g.c(r0, r4, r4, r1, r6)
        L92:
            return
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public java.lang.String showDetailsForSubscription() {
            r0 = this;
            java.lang.String r0 = r0.showDetailsForSubscription
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean showRenewalOptions() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> subscriptionsList() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse r0 = r0.subscriptionResponse
            if (r0 == 0) goto L9
            java.util.List r0 = r0.getActive()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean swapOutViewModel() {
            r0 = this;
            boolean r0 = r0.viewmodelUpdateNeeded
            return r0
    }
}
