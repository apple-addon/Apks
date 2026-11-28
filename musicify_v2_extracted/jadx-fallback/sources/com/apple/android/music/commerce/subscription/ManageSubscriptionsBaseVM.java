package com.apple.android.music.commerce.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u0000 T2\u00020\u0001:\u0001UB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0013\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH&¢\u0006\u0004\b \u0010\u0011J\u000f\u0010!\u001a\u00020\u0007H&¢\u0006\u0004\b!\u0010\u000bJ\u000f\u0010\"\u001a\u00020\u0007H&¢\u0006\u0004\b\"\u0010\u000bJ\u0019\u0010#\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b%\u0010\u001dJ\u0011\u0010'\u001a\u0004\u0018\u00010&H&¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)H&¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H&¢\u0006\u0004\b-\u0010\u000bJ\u0017\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H&¢\u0006\u0004\b0\u00101J%\u00103\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020*\u0012\u0006\u0012\u0004\u0018\u0001020\u0012\u0018\u00010)H\u0016¢\u0006\u0004\b3\u0010,J\u0017\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u0013H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0018H\u0016¢\u0006\u0004\b8\u0010$J\u0019\u0010:\u001a\u00020\f2\b\u00109\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b:\u0010;J\u0011\u0010<\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b<\u0010\u001dJ\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u000eJ\u000f\u0010>\u001a\u00020\fH\u0016¢\u0006\u0004\b>\u0010\u000eR\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010A\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\u000b\"\u0004\bD\u0010ER$\u0010G\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00070.8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u00101R\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00070.8\u0006¢\u0006\f\n\u0004\bP\u0010N\u001a\u0004\bQ\u00101R)\u0010R\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020*0\u00120.8\u0006¢\u0006\f\n\u0004\bR\u0010N\u001a\u0004\bS\u00101¨\u0006V"}, d2 = {"Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "", "getIsReadyLiveData", "()Landroidx/lifecycle/H;", "isReady", "()Z", "", "loadSubscriptionData", "()V", "LK7/a;", "getCurrentSubscriptionUIDetails", "()LK7/a;", "Lkotlin/Pair;", "", "getOffersUIDetails", "()Lkotlin/Pair;", "Landroid/app/Activity;", "activity", "", "offerId", "onOfferClicked", "(Landroid/app/Activity;Ljava/lang/String;)V", "getStudentOfferId", "()Ljava/lang/String;", "onCancelSubClicked", "(Landroid/app/Activity;)V", "getCancelSubUIDetails", "isCancellationButtonVisible", "showRenewalOptions", "purchaseSubscription", "(Ljava/lang/String;)V", "getChosenOfferId", "Landroid/content/Intent;", "getPageResultIntent", "()Landroid/content/Intent;", "Landroidx/lifecycle/MutableLiveData;", "", "getFusePurchaseResultLiveData", "()Landroidx/lifecycle/MutableLiveData;", "swapOutViewModel", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/utils/K0;", "getPartnerBuyParamsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Landroid/os/Bundle;", "getPageAction", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "subscriptionsList", "()Ljava/util/List;", "subscriptionId", "loadSubscriptionDetails", "bundle", "parseArguments", "(Landroid/os/Bundle;)V", "showDetailsForSubscription", "clearDetailsFragmentParams", "restartService", "isServiceReadyLiveData", "Landroidx/lifecycle/H;", "purchaseSubscriptionInProgress", "Z", "getPurchaseSubscriptionInProgress", "setPurchaseSubscriptionInProgress", "(Z)V", "Landroid/net/Uri;", "studentVerificationTokens", "Landroid/net/Uri;", "getStudentVerificationTokens", "()Landroid/net/Uri;", "setStudentVerificationTokens", "(Landroid/net/Uri;)V", "subscriptionsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getSubscriptionsLiveData", "subscriptionDetailLiveData", "getSubscriptionDetailLiveData", "startIntentLiveData", "getStartIntentLiveData", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ManageSubscriptionsBaseVM extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM.a Companion = null;
    public static final int PURCHASE_CANCELLED = 111;
    public static final int PURCHASE_ERROR = 112;
    public static final int PURCHASE_REINITIATED = 113;
    public static final int PURCHASE_SUCCESS = 110;
    public static final int SUBSCRIPTION_CANCELLED = 114;
    public static final int SUBSCRIPTION_CANCEL_ERROR = 115;
    private static final java.lang.String TAG = "ManageSubscriptionsBaseVM";
    private final androidx.lifecycle.H<java.lang.Boolean> isServiceReadyLiveData;
    private boolean purchaseSubscriptionInProgress;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<android.content.Intent, java.lang.Integer>> startIntentLiveData;
    private android.net.Uri studentVerificationTokens;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> subscriptionDetailLiveData;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> subscriptionsLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM$a r0 = new com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM$a
            r0.<init>()
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM.Companion = r0
            return
    }

    public ManageSubscriptionsBaseVM(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "app"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.isServiceReadyLiveData = r2
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r2.<init>()
            r1.subscriptionsLiveData = r2
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r2.<init>()
            r1.subscriptionDetailLiveData = r2
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r2.<init>()
            r1.startIntentLiveData = r2
            return
    }

    public void clearDetailsFragmentParams() {
            r0 = this;
            return
    }

    public abstract K7.a getCancelSubUIDetails();

    public abstract java.lang.String getChosenOfferId();

    public abstract K7.a getCurrentSubscriptionUIDetails();

    public abstract androidx.lifecycle.MutableLiveData<java.lang.Integer> getFusePurchaseResultLiveData();

    public androidx.lifecycle.H<java.lang.Boolean> getIsReadyLiveData() {
            r3 = this;
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            androidx.lifecycle.H<java.lang.Boolean> r1 = r3.isServiceReadyLiveData
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.getClass()
            com.apple.android.music.utils.C4153i.B(r1, r2)
            androidx.lifecycle.H<java.lang.Boolean> r3 = r3.isServiceReadyLiveData
            return r3
    }

    public abstract kotlin.Pair<K7.a, java.util.List<K7.a>> getOffersUIDetails();

    public androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, android.os.Bundle>> getPageAction() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract android.content.Intent getPageResultIntent();

    public abstract com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.K0> getPartnerBuyParamsLiveData();

    public final boolean getPurchaseSubscriptionInProgress() {
            r0 = this;
            boolean r0 = r0.purchaseSubscriptionInProgress
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<android.content.Intent, java.lang.Integer>> getStartIntentLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<kotlin.Pair<android.content.Intent, java.lang.Integer>> r0 = r0.startIntentLiveData
            return r0
    }

    public abstract java.lang.String getStudentOfferId();

    public final android.net.Uri getStudentVerificationTokens() {
            r0 = this;
            android.net.Uri r0 = r0.studentVerificationTokens
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> getSubscriptionDetailLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = r0.subscriptionDetailLiveData
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> getSubscriptionsLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = r0.subscriptionsLiveData
            return r0
    }

    public abstract boolean isCancellationButtonVisible();

    public boolean isReady() {
            r0 = this;
            r0 = 1
            return r0
    }

    public abstract void loadSubscriptionData();

    public void loadSubscriptionDetails(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "subscriptionId"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public abstract void onCancelSubClicked(android.app.Activity r1);

    public abstract void onOfferClicked(android.app.Activity r1, java.lang.String r2);

    public void parseArguments(android.os.Bundle r1) {
            r0 = this;
            return
    }

    public abstract void purchaseSubscription(java.lang.String r1);

    public void restartService() {
            r0 = this;
            return
    }

    public final void setPurchaseSubscriptionInProgress(boolean r1) {
            r0 = this;
            r0.purchaseSubscriptionInProgress = r1
            return
    }

    public final void setStudentVerificationTokens(android.net.Uri r1) {
            r0 = this;
            r0.studentVerificationTokens = r1
            return
    }

    public java.lang.String showDetailsForSubscription() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract boolean showRenewalOptions();

    public java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> subscriptionsList() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract boolean swapOutViewModel();
}
