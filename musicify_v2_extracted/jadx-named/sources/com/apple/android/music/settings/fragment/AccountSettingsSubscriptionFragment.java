package com.apple.android.music.settings.fragment;

import ai.InterfaceC8527d;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9138H;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11320F;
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
import kotlin.jvm.internal.C19981l;
import p116F7.C1335r;
import p262M9.InterfaceC3668m;
import p263Ma.C3676a;
import p293O.C4214g1;
import p388Sa.C5773J;
import p388Sa.C5775L;
import p485X8.ViewOnClickListenerC7707X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;", "Lcom/apple/android/music/commerce/fragments/F;", "LM9/m;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountSettingsSubscriptionFragment extends C11320F implements InterfaceC3668m {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f50492j = 0;

    /* JADX INFO: renamed from: b */
    public final String f50493b = AccountSettingsSubscriptionFragment.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public CustomTextView f50494c;

    /* JADX INFO: renamed from: d */
    public CustomTextView f50495d;

    /* JADX INFO: renamed from: e */
    public NonScrollableListView f50496e;

    /* JADX INFO: renamed from: f */
    public View f50497f;

    /* JADX INFO: renamed from: g */
    public ManageSubscriptionsBaseVM f50498g;

    /* JADX INFO: renamed from: h */
    public RecyclerView f50499h;

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class C14774a extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public final CustomTextView f50500u;

        /* JADX INFO: renamed from: v */
        public final CustomTextView f50501v;

        public C14774a(View view) {
            super(view);
            View viewFindViewById = view.findViewById(R.id.title);
            C19981l.m26523e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
            this.f50500u = (CustomTextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.subtitle);
            C19981l.m26523e(viewFindViewById2, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
            this.f50501v = (CustomTextView) viewFindViewById2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class C14775b extends RecyclerView.AbstractC9405f<C14774a> {

        /* JADX INFO: renamed from: d */
        public final List<SubscriptionDetail> f50502d;

        public C14775b(List<SubscriptionDetail> list) {
            this.f50502d = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: d */
        public final int mo8627d() {
            return this.f50502d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: l */
        public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
            C14774a c14774a = (C14774a) abstractC9399D;
            List<SubscriptionDetail> list = this.f50502d;
            Plan latestPlan = list.get(i10).getLatestPlan();
            c14774a.f50500u.setText(latestPlan != null ? latestPlan.getDisplayName() : null);
            c14774a.f50501v.setText(list.get(i10).getServiceType());
            c14774a.f33718a.setOnClickListener(new ViewOnClickListenerC7707X(i10, 1, AccountSettingsSubscriptionFragment.this, this));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: n */
        public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.listitem_manage_sub, viewGroup, false);
            C19981l.m26522d(viewInflate);
            return new C14774a(viewInflate);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F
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
    @Override // com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM3;
        AbstractC9138H<Boolean> isReadyLiveData;
        SingleLiveEventObservable<Pair<Intent, Integer>> startIntentLiveData;
        SingleLiveEventObservable<Boolean> subscriptionDetailLiveData;
        SingleLiveEventObservable<Boolean> subscriptionsLiveData;
        String strShowDetailsForSubscription;
        C19981l.m26525g(inflater, "inflater");
        Unit unit = null;
        View viewInflate = inflater.inflate(R.layout.activity_account_settings_subscription, (ViewGroup) null, false);
        this.f50499h = (RecyclerView) viewInflate.findViewById(R.id.subscriptions_listview);
        this.f50494c = (CustomTextView) viewInflate.findViewById(R.id.subscription_title);
        this.f50495d = (CustomTextView) viewInflate.findViewById(R.id.renewal_title);
        this.f50497f = viewInflate.findViewById(R.id.subscription_ends);
        this.f50496e = (NonScrollableListView) viewInflate.findViewById(R.id.list);
        ActivityC9033t activity = getActivity();
        C19981l.m26523e(activity, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVMM5702a = C3676a.a.m5702a(activity);
        this.f50498g = manageSubscriptionsBaseVMM5702a;
        if (manageSubscriptionsBaseVMM5702a != null) {
            manageSubscriptionsBaseVMM5702a.parseArguments(getArguments());
        }
        showLoader(true);
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM4 = this.f50498g;
        System.identityHashCode(manageSubscriptionsBaseVM4);
        Objects.toString(manageSubscriptionsBaseVM4);
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM5 = this.f50498g;
        if (manageSubscriptionsBaseVM5 == null || (strShowDetailsForSubscription = manageSubscriptionsBaseVM5.showDetailsForSubscription()) == null) {
            manageSubscriptionsBaseVM = this.f50498g;
            if (manageSubscriptionsBaseVM == null && manageSubscriptionsBaseVM.isReady()) {
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM6 = this.f50498g;
                if (manageSubscriptionsBaseVM6 != null) {
                    manageSubscriptionsBaseVM6.loadSubscriptionData();
                }
            } else {
                manageSubscriptionsBaseVM2 = this.f50498g;
                if (manageSubscriptionsBaseVM2 != null) {
                    manageSubscriptionsBaseVM2.restartService();
                }
                manageSubscriptionsBaseVM3 = this.f50498g;
                if (manageSubscriptionsBaseVM3 != null && (isReadyLiveData = manageSubscriptionsBaseVM3.getIsReadyLiveData()) != null) {
                    isReadyLiveData.observe(getViewLifecycleOwner(), new C14776x98803a1(new C5775L(this, 6)));
                }
            }
        } else {
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM7 = this.f50498g;
            if (manageSubscriptionsBaseVM7 != null) {
                manageSubscriptionsBaseVM7.loadSubscriptionDetails(strShowDetailsForSubscription);
                unit = Unit.f64582a;
            }
            if (unit == null) {
                manageSubscriptionsBaseVM = this.f50498g;
                if (manageSubscriptionsBaseVM == null) {
                    manageSubscriptionsBaseVM2 = this.f50498g;
                    if (manageSubscriptionsBaseVM2 != null) {
                        manageSubscriptionsBaseVM2.restartService();
                    }
                    manageSubscriptionsBaseVM3 = this.f50498g;
                    if (manageSubscriptionsBaseVM3 != null) {
                        isReadyLiveData.observe(getViewLifecycleOwner(), new C14776x98803a1(new C5775L(this, 6)));
                    }
                } else {
                    manageSubscriptionsBaseVM2 = this.f50498g;
                    if (manageSubscriptionsBaseVM2 != null) {
                        manageSubscriptionsBaseVM2.restartService();
                    }
                    manageSubscriptionsBaseVM3 = this.f50498g;
                    if (manageSubscriptionsBaseVM3 != null) {
                        isReadyLiveData.observe(getViewLifecycleOwner(), new C14776x98803a1(new C5775L(this, 6)));
                    }
                }
            }
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM8 = this.f50498g;
        if (manageSubscriptionsBaseVM8 != null && (subscriptionsLiveData = manageSubscriptionsBaseVM8.getSubscriptionsLiveData()) != null) {
            subscriptionsLiveData.observe(getViewLifecycleOwner(), new C14776x98803a1(new C5773J(this, 2)));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM9 = this.f50498g;
        if (manageSubscriptionsBaseVM9 != null && (subscriptionDetailLiveData = manageSubscriptionsBaseVM9.getSubscriptionDetailLiveData()) != null) {
            subscriptionDetailLiveData.observe(getViewLifecycleOwner(), new C14776x98803a1(new C1335r(this, 10)));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM10 = this.f50498g;
        if (manageSubscriptionsBaseVM10 != null && (startIntentLiveData = manageSubscriptionsBaseVM10.getStartIntentLiveData()) != null) {
            startIntentLiveData.observe(getViewLifecycleOwner(), new C14776x98803a1(new C4214g1(this, 7)));
        }
        return viewInflate;
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F
    /* JADX INFO: renamed from: j1 */
    public final void mo15681j1() {
    }
}
