package com.apple.android.music.commerce.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.b2;
import com.apple.android.music.collection.mediaapi.fragment.c2;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.OfferType;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/OffersFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffersFragment extends AbstractC3382p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f40101e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EpoxyRecyclerView f40103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CustomTextButton f40104h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Loader f40105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CustomTextView f40106k;
    public final d0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d0 f40107x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f40108y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40099c = "context";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f40100d = "upgrade";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f40102f = OffersFragment.class.getName();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return OffersFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return OffersFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = OffersFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return OffersFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return OffersFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = OffersFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public OffersFragment() {
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.l = androidx.fragment.app.a0.a(this, h3.b(GoogleBillingViewModel.class), new a(), new b(), new c());
        this.f40107x = androidx.fragment.app.a0.a(this, h3.b(ActivityViewModel.class), new d(), new e(), new f());
    }

    public static FuseSkuDetails o1(String str, List list) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FuseSkuDetails fuseSkuDetails = (FuseSkuDetails) it.next();
            if (Gj.w.y(fuseSkuDetails.getSku(), str, false)) {
                return fuseSkuDetails;
            }
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final Intent f1() {
        return n1().getResultIntent(n1().getSelectedOffer());
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    /* JADX INFO: renamed from: getLoader, reason: from getter */
    public final Loader getF40105j() {
        return this.f40105j;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        ArrayList arrayList = this.f40101e;
        if (arrayList != null) {
            map.put("offers", arrayList);
        }
        return map;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, N8.q
    public final String getMetricPageId() {
        return "Subscribe";
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final boolean h1(P9.i event) {
        kotlin.jvm.internal.l.g(event, "event");
        n1().getPurchaseSuccessful();
        return (event.f15357b || n1().getPurchaseSuccessful()) ? false : true;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return this.f40101e != null;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void k1() {
        n1().getOffersToDisplay();
    }

    public final GoogleBillingViewModel n1() {
        return (GoogleBillingViewModel) this.l.getValue();
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        OffersEpoxyController offersEpoxyController = new OffersEpoxyController(n1());
        EpoxyRecyclerView epoxyRecyclerView = this.f40103g;
        if (epoxyRecyclerView != null) {
            epoxyRecyclerView.setAdapter(offersEpoxyController.getAdapter());
        }
        n1().getSkuDetailsLiveData().observe(getViewLifecycleOwner(), new OffersFragment$sam$androidx_lifecycle_Observer$0(new Sa.P(this, 3, offersEpoxyController)));
        boolean zIsServiceStarted = n1().isServiceStarted();
        toString();
        showLoader(true, false);
        if (zIsServiceStarted) {
            n1().getOffersToDisplay();
        }
        n1().getIsReadyLiveData().observe(getViewLifecycleOwner(), new C3383q(this, 0));
        n1().getPageAction().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.commerce.fragments.r
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                Pair pair = (Pair) obj;
                OffersFragment offersFragment = this.f40277a;
                String str = offersFragment.f40102f;
                Objects.toString(pair);
                offersFragment.g1(((Number) pair.getFirst()).intValue(), (Bundle) pair.getSecond());
            }
        });
        n1().getUserSelectedOfferLiveData().observe(getViewLifecycleOwner(), new b2(this, 1));
        n1().getPurchaseResultLiveData().observe(getViewLifecycleOwner(), new c2(this, 1));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        ComponentCallbacksC2867o targetFragment = getTargetFragment();
        ActivityC2871t activity = getActivity();
        getTargetRequestCode();
        toString();
        Objects.toString(targetFragment);
        Objects.toString(activity);
        super.onActivityResult(i10, i11, intent);
        if (i10 == 37) {
            if (i11 == -1) {
                k1();
            } else {
                showLoader(false, false);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewInflate = inflater.inflate(R.layout.offers_list, viewGroup, false);
        this.f40103g = (EpoxyRecyclerView) viewInflate.findViewById(R.id.recycler_view);
        this.f40104h = (CustomTextButton) viewInflate.findViewById(R.id.offer_btn);
        this.f40106k = (CustomTextView) viewInflate.findViewById(R.id.footnote);
        this.f40105j = (Loader) viewInflate.findViewById(R.id.activity_loader);
        if (getResources().getBoolean(R.bool.is_tablet)) {
            viewInflate.setBackground(requireContext().getDrawable(R.drawable.rounded_background_system_dialog));
        }
        return viewInflate;
    }

    public final void p1(FuseSkuDetailsResponse fuseSkuDetailsResponse) {
        FuseSkuDetails selectedOffer = n1().getSelectedOffer();
        FuseSkuDetails selectedOffer2 = n1().getSelectedOffer();
        if (selectedOffer2 != null) {
            selectedOffer2.getSku();
        }
        Objects.toString(n1().getSkuDetailsLiveData().getValue());
        FuseSkuDetailsResponse value = n1().getSkuDetailsLiveData().getValue();
        if (value != null) {
            value.getIsVerifiedStudent();
        }
        if (selectedOffer != null) {
            FuseSkuDetailsResponse value2 = n1().getSkuDetailsLiveData().getValue();
            boolean isVerifiedStudent = value2 != null ? value2.getIsVerifiedStudent() : false;
            boolean zIsStudent = selectedOffer.isStudent();
            d0 d0Var = this.f40107x;
            if (zIsStudent && !isVerifiedStudent) {
                ((ActivityViewModel) d0Var.getValue()).notifyEvent(15, new CommerceUIPageEventPayload("student", null, null));
                return;
            }
            if (!A.b.g()) {
                StoreListener.c(new StoreListener.c(null));
                n1().setContinuePurchaseAfterAuth(true);
                return;
            }
            if (selectedOffer.isStudent() && !isVerifiedStudent) {
                ((ActivityViewModel) d0Var.getValue()).notifyEvent(15, new CommerceUIPageEventPayload("student", null, null));
                return;
            }
            if (!AbstractC3382p.i1(fuseSkuDetailsResponse, selectedOffer)) {
                ActivityC2871t activityC2871tRequireActivity = requireActivity();
                kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                m1(activityC2871tRequireActivity);
                n1().setContinuePurchaseAfterAuth(false);
                return;
            }
            GoogleBillingViewModel googleBillingViewModelN1 = n1();
            ActivityC2871t activityC2871tRequireActivity2 = requireActivity();
            kotlin.jvm.internal.l.f(activityC2871tRequireActivity2, "requireActivity(...)");
            googleBillingViewModelN1.launchBillingFlow(activityC2871tRequireActivity2, selectedOffer, getArguments());
            HashMap map = new HashMap();
            String buyParams = selectedOffer.getBuyParams();
            if (buyParams == null) {
                buyParams = "";
            }
            map.put("buyParams", buyParams);
            com.apple.android.music.metrics.b.t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.BUY, selectedOffer.getId(), null, null, map);
        }
    }

    public final void q1(FuseSkuDetails fuseSkuDetails) {
        FuseSkuDetailsResponse value = n1().getSkuDetailsLiveData().getValue();
        int i10 = 0;
        boolean isVerifiedStudent = value != null ? value.getIsVerifiedStudent() : false;
        boolean z10 = fuseSkuDetails.getOfferType() == OfferType.FREE_TRIAL;
        CustomTextView customTextView = this.f40106k;
        if (customTextView != null) {
            customTextView.setOnClickListener(null);
        }
        if (fuseSkuDetails.isStudent()) {
            if (!isVerifiedStudent) {
                CustomTextButton customTextButton = this.f40104h;
                if (customTextButton != null) {
                    customTextButton.setText(R.string.student_verification_button);
                }
                l1(this.f40106k, getResources().getString(R.string.footnote_univerified_student_offer));
                return;
            }
            if (z10) {
                CustomTextButton customTextButton2 = this.f40104h;
                if (customTextButton2 != null) {
                    customTextButton2.setText(R.string.upsell_button_freetrial);
                }
            } else {
                CustomTextButton customTextButton3 = this.f40104h;
                if (customTextButton3 != null) {
                    customTextButton3.setText(R.string.upsell_button_no_freetrial);
                }
            }
            CustomTextView customTextView2 = this.f40106k;
            if (customTextView2 != null) {
                customTextView2.setText(getString(R.string.footnote_individual_offer));
                return;
            }
            return;
        }
        if (!fuseSkuDetails.isFamily()) {
            if (z10) {
                CustomTextButton customTextButton4 = this.f40104h;
                if (customTextButton4 != null) {
                    customTextButton4.setText(R.string.upsell_button_freetrial);
                }
            } else {
                CustomTextButton customTextButton5 = this.f40104h;
                if (customTextButton5 != null) {
                    customTextButton5.setText(R.string.upsell_button_no_freetrial);
                }
            }
            CustomTextView customTextView3 = this.f40106k;
            if (customTextView3 != null) {
                customTextView3.setText(getString(R.string.footnote_individual_offer));
                return;
            }
            return;
        }
        if (z10) {
            CustomTextButton customTextButton6 = this.f40104h;
            if (customTextButton6 != null) {
                customTextButton6.setText(R.string.upsell_button_freetrial);
            }
        } else {
            CustomTextButton customTextButton7 = this.f40104h;
            if (customTextButton7 != null) {
                customTextButton7.setText(R.string.upsell_button_no_freetrial);
            }
        }
        String string = getResources().getString(R.string.footnote_family_offer);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String strB = Gj.w.B(string, "FA233B", "0088FF");
        C4153i c4153i = C4153i.f51285a;
        Spanned spannedFromHtml = Html.fromHtml(strB, 0);
        kotlin.jvm.internal.l.e(spannedFromHtml, "null cannot be cast to non-null type android.text.Spannable");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((Spannable) spannedFromHtml);
        CustomTextView customTextView4 = this.f40106k;
        if (customTextView4 != null) {
            customTextView4.setText(spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) getString(R.string.footnote_individual_offer)));
        }
        CustomTextView customTextView5 = this.f40106k;
        if (customTextView5 != null) {
            customTextView5.setOnClickListener(new ViewOnClickListenerC3385t(this, i10));
        }
    }
}
