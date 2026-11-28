package com.apple.android.music.commerce.fragments;

import Nj.C1699g;
import S.M0;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.OfferType;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.StoreListener;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;", "Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleWelcomeUpsellFragment extends WelcomeUpsellFragment {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public CustomTextButton f40072Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public CustomTextView f40073T;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final String f40071M = GoogleWelcomeUpsellFragment.class.getName();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final d0 f40074U = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(GoogleBillingViewModel.class), new a(), new b(), new c());

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return GoogleWelcomeUpsellFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return GoogleWelcomeUpsellFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = GoogleWelcomeUpsellFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final Intent f1() {
        Bundle extras;
        Intent resultIntent = q1().getResultIntent(n1().getSkuDetailToBuy());
        if (kotlin.jvm.internal.l.c(n1().getPageType(), "sdk_upsell")) {
            if (resultIntent == null) {
                resultIntent = new Intent();
                extras = new Bundle();
            } else {
                extras = resultIntent.getExtras();
            }
            if (extras != null) {
                extras.putSerializable("intent_key_bundle_extra", n1().getParams());
                resultIntent.putExtras(extras);
            }
        }
        return resultIntent;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final boolean h1(P9.i event) {
        kotlin.jvm.internal.l.g(event, "event");
        return (event.f15357b || q1().getPurchaseSuccessful()) ? false : true;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void k1() {
        n1().getPageType();
        Qb.a.f15781a.getClass();
        Qb.a.h();
        if ((kotlin.jvm.internal.l.c(n1().getPageType(), "studentsubscriptionoffers") && Qb.a.h()) || kotlin.jvm.internal.l.c(n1().getPageType(), "studentreverification")) {
            AbstractC3382p.d1(this, 3);
        } else {
            q1().getOffersToDisplay();
        }
    }

    @Override // com.apple.android.music.commerce.fragments.WelcomeUpsellFragment
    public final void o1() {
        int i10 = 0;
        if (kotlin.jvm.internal.l.c(n1().getPageType(), J0.f51139a)) {
            p413u3.a aVarA = androidx.lifecycle.c0.a(n1());
            Xj.c cVar = Nj.Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b, null, new C3376j(this, null), 2);
            return;
        }
        showLoader(true, true);
        CustomTextButton customTextButton = this.f40072Q;
        if (customTextButton != null) {
            customTextButton.setEnabled(false);
        }
        boolean zIsServiceStarted = q1().isServiceStarted();
        toString();
        if (zIsServiceStarted) {
            r1();
            CustomTextButton customTextButton2 = this.f40072Q;
            if (customTextButton2 != null) {
                customTextButton2.setEnabled(true);
            }
        }
        q1().getIsReadyLiveData().observe(getViewLifecycleOwner(), new C3370d(this, i10));
    }

    @Override // com.apple.android.music.commerce.fragments.WelcomeUpsellFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        this.f40072Q = (CustomTextButton) viewOnCreateView.findViewById(R.id.offer_btn);
        this.f40073T = (CustomTextView) viewOnCreateView.findViewById(R.id.secondary_btn);
        return viewOnCreateView;
    }

    public final GoogleBillingViewModel q1() {
        return (GoogleBillingViewModel) this.f40074U.getValue();
    }

    public final void r1() {
        q1().getSkuDetailsLiveData().observe(getViewLifecycleOwner(), new GoogleWelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0(new M0(this, 6)));
        q1().getOffersToDisplay();
        q1().getPageAction().observe(getViewLifecycleOwner(), new C3371e(this, 0));
        q1().getPurchaseResultLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.commerce.fragments.f
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = this.f40241a;
                String str = googleWelcomeUpsellFragment.f40071M;
                if (num != null && num.intValue() == 0) {
                    googleWelcomeUpsellFragment.q1().setPurchaseSuccessful(true);
                }
            }
        });
    }

    public final void s1(FuseSkuDetailsResponse fuseSkuDetailsResponse) {
        String buyParams;
        showLoader(true, false);
        if (kotlin.jvm.internal.l.c(n1().getPageType(), "student")) {
            String studentVerificationUrl = n1().getStudentVerificationUrl();
            if (studentVerificationUrl != null) {
                Uri uriBuild = Uri.parse(studentVerificationUrl).buildUpon().appendQueryParameter("urlset", "studentsubscriptionoffers").build();
                kotlin.jvm.internal.l.f(uriBuild, "build(...)");
                Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
                uriBuild.toString();
                com.apple.android.music.metrics.b.t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "VerifyEligibility", null, null, null);
                startActivity(intent);
                AbstractC3382p.d1(this, 3);
                return;
            }
            return;
        }
        if (!A.b.g()) {
            StoreListener.c(new StoreListener.c(null));
            q1().setContinuePurchaseAfterAuth(true);
            com.apple.android.music.metrics.b.t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.BUY, "TryItFree", null, null, null);
            return;
        }
        Objects.toString(n1().getSkuDetailToBuy());
        if (kotlin.jvm.internal.l.c(n1().getPageType(), "studentreverification") && !n1().getNoLongerStudentFlow()) {
            C1699g.c(E.a.g(this), null, null, new C3377k(this, null), 3);
            com.apple.android.music.metrics.b.t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "VerifyEligibility", null, null, null);
            return;
        }
        if (n1().getSkuDetailToBuy() != null) {
            if (AbstractC3382p.i1(fuseSkuDetailsResponse, n1().getSkuDetailToBuy())) {
                GoogleBillingViewModel googleBillingViewModelQ1 = q1();
                ActivityC2871t activityC2871tRequireActivity = requireActivity();
                kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                FuseSkuDetails skuDetailToBuy = n1().getSkuDetailToBuy();
                kotlin.jvm.internal.l.d(skuDetailToBuy);
                googleBillingViewModelQ1.launchBillingFlow(activityC2871tRequireActivity, skuDetailToBuy, getArguments());
            } else {
                ActivityC2871t activityC2871tRequireActivity2 = requireActivity();
                kotlin.jvm.internal.l.f(activityC2871tRequireActivity2, "requireActivity(...)");
                m1(activityC2871tRequireActivity2);
                q1().setContinuePurchaseAfterAuth(false);
            }
            HashMap map = new HashMap();
            FuseSkuDetails skuDetailToBuy2 = n1().getSkuDetailToBuy();
            if (skuDetailToBuy2 == null || (buyParams = skuDetailToBuy2.getBuyParams()) == null) {
                buyParams = "";
            }
            map.put("buyParams", buyParams);
            FuseSkuDetails skuDetailToBuy3 = n1().getSkuDetailToBuy();
            com.apple.android.music.metrics.b.t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.BUY, (skuDetailToBuy3 != null ? skuDetailToBuy3.getOfferType() : null) == OfferType.FREE_TRIAL ? "TryItFree" : "SubscribeNow", null, null, map);
        }
    }
}
