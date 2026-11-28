package com.apple.android.music.settings.fragment;

import O.g1;
import Sa.J;
import Sa.L;
import X8.X;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.H;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.F;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.common.views.NonScrollableListView;
import com.apple.android.music.storeapi.model.responses.subscription.Plan;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;", "Lcom/apple/android/music/commerce/fragments/F;", "LM9/m;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionFragment extends F implements M9.m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f49125j = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49126b = AccountSettingsSubscriptionFragment.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CustomTextView f49127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CustomTextView f49128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public NonScrollableListView f49129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f49130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ManageSubscriptionsBaseVM f49131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RecyclerView f49132h;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final CustomTextView f49133u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final CustomTextView f49134v;

        public a(View view) {
            super(view);
            View viewFindViewById = view.findViewById(R.id.title);
            kotlin.jvm.internal.l.e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
            this.f49133u = (CustomTextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.subtitle);
            kotlin.jvm.internal.l.e(viewFindViewById2, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
            this.f49134v = (CustomTextView) viewFindViewById2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends RecyclerView.f<a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<SubscriptionDetail> f49135d;

        public b(List<SubscriptionDetail> list) {
            this.f49135d = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int d() {
            return this.f49135d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void l(RecyclerView.D d10, int i10) {
            a aVar = (a) d10;
            List<SubscriptionDetail> list = this.f49135d;
            Plan latestPlan = list.get(i10).getLatestPlan();
            aVar.f49133u.setText(latestPlan != null ? latestPlan.getDisplayName() : null);
            aVar.f49134v.setText(list.get(i10).getServiceType());
            aVar.f33215a.setOnClickListener(new X(i10, 1, AccountSettingsSubscriptionFragment.this, this));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.listitem_manage_sub, viewGroup, false);
            kotlin.jvm.internal.l.d(viewInflate);
            return new a(viewInflate);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public final Loader getLoader() {
        View view = getView();
        if (view != null) {
            return (Loader) view.findViewById(R.id.activity_loader);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x007c  */
    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM3;
        H<Boolean> isReadyLiveData;
        SingleLiveEventObservable<Pair<Intent, Integer>> startIntentLiveData;
        SingleLiveEventObservable<Boolean> subscriptionDetailLiveData;
        SingleLiveEventObservable<Boolean> subscriptionsLiveData;
        String strShowDetailsForSubscription;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Unit unit = null;
        View viewInflate = inflater.inflate(R.layout.activity_account_settings_subscription, (ViewGroup) null, false);
        this.f49132h = (RecyclerView) viewInflate.findViewById(R.id.subscriptions_listview);
        this.f49127c = (CustomTextView) viewInflate.findViewById(R.id.subscription_title);
        this.f49128d = (CustomTextView) viewInflate.findViewById(R.id.renewal_title);
        this.f49130f = viewInflate.findViewById(R.id.subscription_ends);
        this.f49129e = (NonScrollableListView) viewInflate.findViewById(R.id.list);
        ActivityC2871t activity = getActivity();
        kotlin.jvm.internal.l.e(activity, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVMA = Ma.a.C0116a.a(activity);
        this.f49131g = manageSubscriptionsBaseVMA;
        if (manageSubscriptionsBaseVMA != null) {
            manageSubscriptionsBaseVMA.parseArguments(getArguments());
        }
        showLoader(true);
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM4 = this.f49131g;
        System.identityHashCode(manageSubscriptionsBaseVM4);
        Objects.toString(manageSubscriptionsBaseVM4);
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM5 = this.f49131g;
        if (manageSubscriptionsBaseVM5 == null || (strShowDetailsForSubscription = manageSubscriptionsBaseVM5.showDetailsForSubscription()) == null) {
            manageSubscriptionsBaseVM = this.f49131g;
            if (manageSubscriptionsBaseVM == null && manageSubscriptionsBaseVM.isReady()) {
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM6 = this.f49131g;
                if (manageSubscriptionsBaseVM6 != null) {
                    manageSubscriptionsBaseVM6.loadSubscriptionData();
                }
            } else {
                manageSubscriptionsBaseVM2 = this.f49131g;
                if (manageSubscriptionsBaseVM2 != null) {
                    manageSubscriptionsBaseVM2.restartService();
                }
                manageSubscriptionsBaseVM3 = this.f49131g;
                if (manageSubscriptionsBaseVM3 != null && (isReadyLiveData = manageSubscriptionsBaseVM3.getIsReadyLiveData()) != null) {
                    isReadyLiveData.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0(new L(this, 6)));
                }
            }
        } else {
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM7 = this.f49131g;
            if (manageSubscriptionsBaseVM7 != null) {
                manageSubscriptionsBaseVM7.loadSubscriptionDetails(strShowDetailsForSubscription);
                unit = Unit.f62964a;
            }
            if (unit == null) {
                manageSubscriptionsBaseVM = this.f49131g;
                if (manageSubscriptionsBaseVM == null) {
                    manageSubscriptionsBaseVM2 = this.f49131g;
                    if (manageSubscriptionsBaseVM2 != null) {
                        manageSubscriptionsBaseVM2.restartService();
                    }
                    manageSubscriptionsBaseVM3 = this.f49131g;
                    if (manageSubscriptionsBaseVM3 != null) {
                        isReadyLiveData.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0(new L(this, 6)));
                    }
                } else {
                    manageSubscriptionsBaseVM2 = this.f49131g;
                    if (manageSubscriptionsBaseVM2 != null) {
                        manageSubscriptionsBaseVM2.restartService();
                    }
                    manageSubscriptionsBaseVM3 = this.f49131g;
                    if (manageSubscriptionsBaseVM3 != null) {
                        isReadyLiveData.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0(new L(this, 6)));
                    }
                }
            }
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM8 = this.f49131g;
        if (manageSubscriptionsBaseVM8 != null && (subscriptionsLiveData = manageSubscriptionsBaseVM8.getSubscriptionsLiveData()) != null) {
            subscriptionsLiveData.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0(new J(this, 2)));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM9 = this.f49131g;
        if (manageSubscriptionsBaseVM9 != null && (subscriptionDetailLiveData = manageSubscriptionsBaseVM9.getSubscriptionDetailLiveData()) != null) {
            subscriptionDetailLiveData.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0(new F7.r(this, 10)));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM10 = this.f49131g;
        if (manageSubscriptionsBaseVM10 != null && (startIntentLiveData = manageSubscriptionsBaseVM10.getStartIntentLiveData()) != null) {
            startIntentLiveData.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0(new g1(this, 7)));
        }
        return viewInflate;
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public final void j1() {
    }
}
