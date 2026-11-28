package com.apple.android.music.commerce.fragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.OfferType;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.StoreListener;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p087E.C0911a;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p324P9.C4597i;
import p347Qb.C4777a;
import p377S.C5546M0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;", "Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GoogleWelcomeUpsellFragment extends WelcomeUpsellFragment {

    /* JADX INFO: renamed from: Q */
    public CustomTextButton f41252Q;

    /* JADX INFO: renamed from: T */
    public CustomTextView f41253T;

    /* JADX INFO: renamed from: M */
    public final String f41251M = GoogleWelcomeUpsellFragment.class.getName();

    /* JADX INFO: renamed from: U */
    public final C9163d0 f41254U = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(GoogleBillingViewModel.class), new C11322a(), new C11323b(), new C11324c());

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11322a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11322a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return GoogleWelcomeUpsellFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11323b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11323b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return GoogleWelcomeUpsellFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11324c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11324c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = GoogleWelcomeUpsellFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: f1 */
    public final Intent mo15683f1() {
        Bundle extras;
        Intent resultIntent = m15687q1().getResultIntent(m15721n1().getSkuDetailToBuy());
        if (C19981l.m26521c(m15721n1().getPageType(), "sdk_upsell")) {
            if (resultIntent == null) {
                resultIntent = new Intent();
                extras = new Bundle();
            } else {
                extras = resultIntent.getExtras();
            }
            if (extras != null) {
                extras.putSerializable("intent_key_bundle_extra", m15721n1().getParams());
                resultIntent.putExtras(extras);
            }
        }
        return resultIntent;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: h1 */
    public final boolean mo15684h1(C4597i event) {
        C19981l.m26525g(event, "event");
        return (event.f15547b || m15687q1().getPurchaseSuccessful()) ? false : true;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: k1 */
    public final void mo15685k1() {
        m15721n1().getPageType();
        C4777a.f15977a.getClass();
        C4777a.m7054h();
        if ((C19981l.m26521c(m15721n1().getPageType(), "studentsubscriptionoffers") && C4777a.m7054h()) || C19981l.m26521c(m15721n1().getPageType(), "studentreverification")) {
            AbstractC11394p.m15728d1(this, 3);
        } else {
            m15687q1().getOffersToDisplay();
        }
    }

    @Override // com.apple.android.music.commerce.fragments.WelcomeUpsellFragment
    /* JADX INFO: renamed from: o1 */
    public final void mo15686o1() {
        int i10 = 0;
        if (C19981l.m26521c(m15721n1().getPageType(), C15502J0.f52519a)) {
            C23408a c23408aM12808a = C9161c0.m12808a(m15721n1());
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11388j(this, null), 2);
            return;
        }
        showLoader(true, true);
        CustomTextButton customTextButton = this.f41252Q;
        if (customTextButton != null) {
            customTextButton.setEnabled(false);
        }
        boolean zIsServiceStarted = m15687q1().isServiceStarted();
        toString();
        if (zIsServiceStarted) {
            m15688r1();
            CustomTextButton customTextButton2 = this.f41252Q;
            if (customTextButton2 != null) {
                customTextButton2.setEnabled(true);
            }
        }
        m15687q1().getIsReadyLiveData().observe(getViewLifecycleOwner(), new C11382d(this, i10));
    }

    @Override // com.apple.android.music.commerce.fragments.WelcomeUpsellFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        this.f41252Q = (CustomTextButton) viewOnCreateView.findViewById(R.id.offer_btn);
        this.f41253T = (CustomTextView) viewOnCreateView.findViewById(R.id.secondary_btn);
        return viewOnCreateView;
    }

    /* JADX INFO: renamed from: q1 */
    public final GoogleBillingViewModel m15687q1() {
        return (GoogleBillingViewModel) this.f41254U.getValue();
    }

    /* JADX INFO: renamed from: r1 */
    public final void m15688r1() {
        m15687q1().getSkuDetailsLiveData().observe(getViewLifecycleOwner(), new GoogleWelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0(new C5546M0(this, 6)));
        m15687q1().getOffersToDisplay();
        m15687q1().getPageAction().observe(getViewLifecycleOwner(), new C11383e(this, 0));
        m15687q1().getPurchaseResultLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.commerce.fragments.f
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = this.f41424a;
                String str = googleWelcomeUpsellFragment.f41251M;
                if (num != null && num.intValue() == 0) {
                    googleWelcomeUpsellFragment.m15687q1().setPurchaseSuccessful(true);
                }
            }
        });
    }

    /* JADX INFO: renamed from: s1 */
    public final void m15689s1(FuseSkuDetailsResponse fuseSkuDetailsResponse) {
        String buyParams;
        showLoader(true, false);
        if (C19981l.m26521c(m15721n1().getPageType(), "student")) {
            String studentVerificationUrl = m15721n1().getStudentVerificationUrl();
            if (studentVerificationUrl != null) {
                Uri uriBuild = Uri.parse(studentVerificationUrl).buildUpon().appendQueryParameter("urlset", "studentsubscriptionoffers").build();
                C19981l.m26524f(uriBuild, "build(...)");
                Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
                uriBuild.toString();
                EnumC13331b.m16921t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "VerifyEligibility", null, null, null);
                startActivity(intent);
                AbstractC11394p.m15728d1(this, 3);
                return;
            }
            return;
        }
        if (!C0001b.m7g()) {
            StoreListener.m19379c(new StoreListener.C15523c(null));
            m15687q1().setContinuePurchaseAfterAuth(true);
            EnumC13331b.m16921t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.BUY, "TryItFree", null, null, null);
            return;
        }
        Objects.toString(m15721n1().getSkuDetailToBuy());
        if (C19981l.m26521c(m15721n1().getPageType(), "studentreverification") && !m15721n1().getNoLongerStudentFlow()) {
            C4101g.m6221c(C0911a.m1575g(this), null, null, new C11389k(this, null), 3);
            EnumC13331b.m16921t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "VerifyEligibility", null, null, null);
            return;
        }
        if (m15721n1().getSkuDetailToBuy() != null) {
            if (AbstractC11394p.m15729i1(fuseSkuDetailsResponse, m15721n1().getSkuDetailToBuy())) {
                GoogleBillingViewModel googleBillingViewModelM15687q1 = m15687q1();
                ActivityC9033t activityC9033tRequireActivity = requireActivity();
                C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                FuseSkuDetails skuDetailToBuy = m15721n1().getSkuDetailToBuy();
                C19981l.m26522d(skuDetailToBuy);
                googleBillingViewModelM15687q1.launchBillingFlow(activityC9033tRequireActivity, skuDetailToBuy, getArguments());
            } else {
                ActivityC9033t activityC9033tRequireActivity2 = requireActivity();
                C19981l.m26524f(activityC9033tRequireActivity2, "requireActivity(...)");
                m15732m1(activityC9033tRequireActivity2);
                m15687q1().setContinuePurchaseAfterAuth(false);
            }
            HashMap map = new HashMap();
            FuseSkuDetails skuDetailToBuy2 = m15721n1().getSkuDetailToBuy();
            if (skuDetailToBuy2 == null || (buyParams = skuDetailToBuy2.getBuyParams()) == null) {
                buyParams = "";
            }
            map.put("buyParams", buyParams);
            FuseSkuDetails skuDetailToBuy3 = m15721n1().getSkuDetailToBuy();
            EnumC13331b.m16921t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.BUY, (skuDetailToBuy3 != null ? skuDetailToBuy3.getOfferType() : null) == OfferType.FREE_TRIAL ? "TryItFree" : "SubscribeNow", null, null, map);
        }
    }
}
