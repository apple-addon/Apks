package com.apple.android.music.commerce.subscription;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p220K7.C3242a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u0000 T2\u00020\u0001:\u0001UB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0013\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH&¢\u0006\u0004\b \u0010\u0011J\u000f\u0010!\u001a\u00020\u0007H&¢\u0006\u0004\b!\u0010\u000bJ\u000f\u0010\"\u001a\u00020\u0007H&¢\u0006\u0004\b\"\u0010\u000bJ\u0019\u0010#\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b%\u0010\u001dJ\u0011\u0010'\u001a\u0004\u0018\u00010&H&¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)H&¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H&¢\u0006\u0004\b-\u0010\u000bJ\u0017\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H&¢\u0006\u0004\b0\u00101J%\u00103\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020*\u0012\u0006\u0012\u0004\u0018\u0001020\u0012\u0018\u00010)H\u0016¢\u0006\u0004\b3\u0010,J\u0017\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u0013H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0018H\u0016¢\u0006\u0004\b8\u0010$J\u0019\u0010:\u001a\u00020\f2\b\u00109\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b:\u0010;J\u0011\u0010<\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b<\u0010\u001dJ\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u000eJ\u000f\u0010>\u001a\u00020\fH\u0016¢\u0006\u0004\b>\u0010\u000eR\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010A\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\u000b\"\u0004\bD\u0010ER$\u0010G\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00070.8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u00101R\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00070.8\u0006¢\u0006\f\n\u0004\bP\u0010N\u001a\u0004\bQ\u00101R)\u0010R\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020*0\u00120.8\u0006¢\u0006\f\n\u0004\bR\u0010N\u001a\u0004\bS\u00101¨\u0006V"}, m26487d2 = {"Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "", "getIsReadyLiveData", "()Landroidx/lifecycle/H;", "isReady", "()Z", "", "loadSubscriptionData", "()V", "LK7/a;", "getCurrentSubscriptionUIDetails", "()LK7/a;", "Lkotlin/Pair;", "", "getOffersUIDetails", "()Lkotlin/Pair;", "Landroid/app/Activity;", "activity", "", "offerId", "onOfferClicked", "(Landroid/app/Activity;Ljava/lang/String;)V", "getStudentOfferId", "()Ljava/lang/String;", "onCancelSubClicked", "(Landroid/app/Activity;)V", "getCancelSubUIDetails", "isCancellationButtonVisible", "showRenewalOptions", "purchaseSubscription", "(Ljava/lang/String;)V", "getChosenOfferId", "Landroid/content/Intent;", "getPageResultIntent", "()Landroid/content/Intent;", "Landroidx/lifecycle/MutableLiveData;", "", "getFusePurchaseResultLiveData", "()Landroidx/lifecycle/MutableLiveData;", "swapOutViewModel", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/utils/K0;", "getPartnerBuyParamsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Landroid/os/Bundle;", "getPageAction", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "subscriptionsList", "()Ljava/util/List;", "subscriptionId", "loadSubscriptionDetails", "bundle", "parseArguments", "(Landroid/os/Bundle;)V", "showDetailsForSubscription", "clearDetailsFragmentParams", "restartService", "isServiceReadyLiveData", "Landroidx/lifecycle/H;", "purchaseSubscriptionInProgress", "Z", "getPurchaseSubscriptionInProgress", "setPurchaseSubscriptionInProgress", "(Z)V", "Landroid/net/Uri;", "studentVerificationTokens", "Landroid/net/Uri;", "getStudentVerificationTokens", "()Landroid/net/Uri;", "setStudentVerificationTokens", "(Landroid/net/Uri;)V", "subscriptionsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getSubscriptionsLiveData", "subscriptionDetailLiveData", "getSubscriptionDetailLiveData", "startIntentLiveData", "getStartIntentLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class ManageSubscriptionsBaseVM extends AndroidViewModel {
    public static final int $stable = 8;
    public static final int PURCHASE_CANCELLED = 111;
    public static final int PURCHASE_ERROR = 112;
    public static final int PURCHASE_REINITIATED = 113;
    public static final int PURCHASE_SUCCESS = 110;
    public static final int SUBSCRIPTION_CANCELLED = 114;
    public static final int SUBSCRIPTION_CANCEL_ERROR = 115;
    private static final String TAG = "ManageSubscriptionsBaseVM";
    private final AbstractC9138H<Boolean> isServiceReadyLiveData;
    private boolean purchaseSubscriptionInProgress;
    private final SingleLiveEventObservable<Pair<Intent, Integer>> startIntentLiveData;
    private Uri studentVerificationTokens;
    private final SingleLiveEventObservable<Boolean> subscriptionDetailLiveData;
    private final SingleLiveEventObservable<Boolean> subscriptionsLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManageSubscriptionsBaseVM(Application app) {
        super(app);
        C19981l.m26525g(app, "app");
        this.isServiceReadyLiveData = new MutableLiveData();
        this.subscriptionsLiveData = new SingleLiveEventObservable<>();
        this.subscriptionDetailLiveData = new SingleLiveEventObservable<>();
        this.startIntentLiveData = new SingleLiveEventObservable<>();
    }

    public abstract C3242a getCancelSubUIDetails();

    public abstract String getChosenOfferId();

    public abstract C3242a getCurrentSubscriptionUIDetails();

    public abstract MutableLiveData<Integer> getFusePurchaseResultLiveData();

    public AbstractC9138H<Boolean> getIsReadyLiveData() {
        C15564i c15564i = C15564i.f52666a;
        AbstractC9138H<Boolean> abstractC9138H = this.isServiceReadyLiveData;
        Boolean bool = Boolean.TRUE;
        c15564i.getClass();
        C15564i.m19413B(abstractC9138H, bool);
        return this.isServiceReadyLiveData;
    }

    public abstract Pair<C3242a, List<C3242a>> getOffersUIDetails();

    public MutableLiveData<Pair<Integer, Bundle>> getPageAction() {
        return null;
    }

    public abstract Intent getPageResultIntent();

    public abstract SingleLiveEventObservable<C15504K0> getPartnerBuyParamsLiveData();

    public final boolean getPurchaseSubscriptionInProgress() {
        return this.purchaseSubscriptionInProgress;
    }

    public final SingleLiveEventObservable<Pair<Intent, Integer>> getStartIntentLiveData() {
        return this.startIntentLiveData;
    }

    public abstract String getStudentOfferId();

    public final Uri getStudentVerificationTokens() {
        return this.studentVerificationTokens;
    }

    public final SingleLiveEventObservable<Boolean> getSubscriptionDetailLiveData() {
        return this.subscriptionDetailLiveData;
    }

    public final SingleLiveEventObservable<Boolean> getSubscriptionsLiveData() {
        return this.subscriptionsLiveData;
    }

    public abstract boolean isCancellationButtonVisible();

    public boolean isReady() {
        return true;
    }

    public abstract void loadSubscriptionData();

    public void loadSubscriptionDetails(String subscriptionId) {
        C19981l.m26525g(subscriptionId, "subscriptionId");
    }

    public abstract void onCancelSubClicked(Activity activity);

    public abstract void onOfferClicked(Activity activity, String offerId);

    public abstract void purchaseSubscription(String offerId);

    public final void setPurchaseSubscriptionInProgress(boolean z10) {
        this.purchaseSubscriptionInProgress = z10;
    }

    public final void setStudentVerificationTokens(Uri uri) {
        this.studentVerificationTokens = uri;
    }

    public String showDetailsForSubscription() {
        return null;
    }

    public abstract boolean showRenewalOptions();

    public List<SubscriptionDetail> subscriptionsList() {
        return null;
    }

    public abstract boolean swapOutViewModel();

    public void clearDetailsFragmentParams() {
    }

    public void restartService() {
    }

    public void parseArguments(Bundle bundle) {
    }
}
