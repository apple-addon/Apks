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
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10962b2;
import com.apple.android.music.collection.mediaapi.fragment.C10966c2;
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
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p149Gj.C1732w;
import p324P9.C4597i;
import p388Sa.C5779P;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/commerce/fragments/OffersFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OffersFragment extends AbstractC11394p {

    /* JADX INFO: renamed from: e */
    public ArrayList f41281e;

    /* JADX INFO: renamed from: g */
    public EpoxyRecyclerView f41283g;

    /* JADX INFO: renamed from: h */
    public CustomTextButton f41284h;

    /* JADX INFO: renamed from: j */
    public Loader f41285j;

    /* JADX INFO: renamed from: k */
    public CustomTextView f41286k;

    /* JADX INFO: renamed from: l */
    public final C9163d0 f41287l;

    /* JADX INFO: renamed from: x */
    public final C9163d0 f41288x;

    /* JADX INFO: renamed from: y */
    public boolean f41289y;

    /* JADX INFO: renamed from: c */
    public final String f41279c = "context";

    /* JADX INFO: renamed from: d */
    public final String f41280d = "upgrade";

    /* JADX INFO: renamed from: f */
    public final String f41282f = OffersFragment.class.getName();

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.OffersFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11333a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11333a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return OffersFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.OffersFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11334b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11334b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return OffersFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.OffersFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11335c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11335c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = OffersFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.OffersFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11336d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11336d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return OffersFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.OffersFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11337e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11337e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return OffersFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.OffersFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11338f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11338f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = OffersFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public OffersFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.f41287l = C9009a0.m12306a(this, c19966h.mo26494b(GoogleBillingViewModel.class), new C11333a(), new C11334b(), new C11335c());
        this.f41288x = C9009a0.m12306a(this, c19966h.mo26494b(ActivityViewModel.class), new C11336d(), new C11337e(), new C11338f());
    }

    /* JADX INFO: renamed from: o1 */
    public static FuseSkuDetails m15690o1(String str, List list) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FuseSkuDetails fuseSkuDetails = (FuseSkuDetails) it.next();
            if (C1732w.m2980y(fuseSkuDetails.getSku(), str, false)) {
                return fuseSkuDetails;
            }
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: f1 */
    public final Intent mo15683f1() {
        return m15691n1().getResultIntent(m15691n1().getSelectedOffer());
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: getLoader, reason: from getter */
    public final Loader getF41285j() {
        return this.f41285j;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        ArrayList arrayList = this.f41281e;
        if (arrayList != null) {
            map.put("offers", arrayList);
        }
        return map;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "Subscribe";
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: h1 */
    public final boolean mo15684h1(C4597i event) {
        C19981l.m26525g(event, "event");
        m15691n1().getPurchaseSuccessful();
        return (event.f15547b || m15691n1().getPurchaseSuccessful()) ? false : true;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return this.f41281e != null;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: k1 */
    public final void mo15685k1() {
        m15691n1().getOffersToDisplay();
    }

    /* JADX INFO: renamed from: n1 */
    public final GoogleBillingViewModel m15691n1() {
        return (GoogleBillingViewModel) this.f41287l.getValue();
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        OffersEpoxyController offersEpoxyController = new OffersEpoxyController(m15691n1());
        EpoxyRecyclerView epoxyRecyclerView = this.f41283g;
        if (epoxyRecyclerView != null) {
            epoxyRecyclerView.setAdapter(offersEpoxyController.getAdapter());
        }
        m15691n1().getSkuDetailsLiveData().observe(getViewLifecycleOwner(), new OffersFragment$sam$androidx_lifecycle_Observer$0(new C5779P(this, 3, offersEpoxyController)));
        boolean zIsServiceStarted = m15691n1().isServiceStarted();
        toString();
        showLoader(true, false);
        if (zIsServiceStarted) {
            m15691n1().getOffersToDisplay();
        }
        m15691n1().getIsReadyLiveData().observe(getViewLifecycleOwner(), new C11395q(this, 0));
        m15691n1().getPageAction().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.commerce.fragments.r
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                Pair pair = (Pair) obj;
                OffersFragment offersFragment = this.f41460a;
                String str = offersFragment.f41282f;
                Objects.toString(pair);
                offersFragment.mo15694g1(((Number) pair.getFirst()).intValue(), (Bundle) pair.getSecond());
            }
        });
        m15691n1().getUserSelectedOfferLiveData().observe(getViewLifecycleOwner(), new C10962b2(this, 1));
        m15691n1().getPurchaseResultLiveData().observe(getViewLifecycleOwner(), new C10966c2(this, 1));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        ComponentCallbacksC9028o targetFragment = getTargetFragment();
        ActivityC9033t activity = getActivity();
        getTargetRequestCode();
        toString();
        Objects.toString(targetFragment);
        Objects.toString(activity);
        super.onActivityResult(i10, i11, intent);
        if (i10 == 37) {
            if (i11 == -1) {
                mo15685k1();
            } else {
                showLoader(false, false);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewInflate = inflater.inflate(R.layout.offers_list, viewGroup, false);
        this.f41283g = (EpoxyRecyclerView) viewInflate.findViewById(R.id.recycler_view);
        this.f41284h = (CustomTextButton) viewInflate.findViewById(R.id.offer_btn);
        this.f41286k = (CustomTextView) viewInflate.findViewById(R.id.footnote);
        this.f41285j = (Loader) viewInflate.findViewById(R.id.activity_loader);
        if (getResources().getBoolean(R.bool.is_tablet)) {
            viewInflate.setBackground(requireContext().getDrawable(R.drawable.rounded_background_system_dialog));
        }
        return viewInflate;
    }

    /* JADX INFO: renamed from: p1 */
    public final void m15692p1(FuseSkuDetailsResponse fuseSkuDetailsResponse) {
        FuseSkuDetails selectedOffer = m15691n1().getSelectedOffer();
        FuseSkuDetails selectedOffer2 = m15691n1().getSelectedOffer();
        if (selectedOffer2 != null) {
            selectedOffer2.getSku();
        }
        Objects.toString(m15691n1().getSkuDetailsLiveData().getValue());
        FuseSkuDetailsResponse value = m15691n1().getSkuDetailsLiveData().getValue();
        if (value != null) {
            value.getIsVerifiedStudent();
        }
        if (selectedOffer != null) {
            FuseSkuDetailsResponse value2 = m15691n1().getSkuDetailsLiveData().getValue();
            boolean isVerifiedStudent = value2 != null ? value2.getIsVerifiedStudent() : false;
            boolean zIsStudent = selectedOffer.isStudent();
            C9163d0 c9163d0 = this.f41288x;
            if (zIsStudent && !isVerifiedStudent) {
                ((ActivityViewModel) c9163d0.getValue()).notifyEvent(15, new CommerceUIPageEventPayload("student", null, null));
                return;
            }
            if (!C0001b.m7g()) {
                StoreListener.m19379c(new StoreListener.C15523c(null));
                m15691n1().setContinuePurchaseAfterAuth(true);
                return;
            }
            if (selectedOffer.isStudent() && !isVerifiedStudent) {
                ((ActivityViewModel) c9163d0.getValue()).notifyEvent(15, new CommerceUIPageEventPayload("student", null, null));
                return;
            }
            if (!AbstractC11394p.m15729i1(fuseSkuDetailsResponse, selectedOffer)) {
                ActivityC9033t activityC9033tRequireActivity = requireActivity();
                C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                m15732m1(activityC9033tRequireActivity);
                m15691n1().setContinuePurchaseAfterAuth(false);
                return;
            }
            GoogleBillingViewModel googleBillingViewModelM15691n1 = m15691n1();
            ActivityC9033t activityC9033tRequireActivity2 = requireActivity();
            C19981l.m26524f(activityC9033tRequireActivity2, "requireActivity(...)");
            googleBillingViewModelM15691n1.launchBillingFlow(activityC9033tRequireActivity2, selectedOffer, getArguments());
            HashMap map = new HashMap();
            String buyParams = selectedOffer.getBuyParams();
            if (buyParams == null) {
                buyParams = "";
            }
            map.put("buyParams", buyParams);
            EnumC13331b.m16921t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.BUY, selectedOffer.getId(), null, null, map);
        }
    }

    /* JADX INFO: renamed from: q1 */
    public final void m15693q1(FuseSkuDetails fuseSkuDetails) {
        FuseSkuDetailsResponse value = m15691n1().getSkuDetailsLiveData().getValue();
        int i10 = 0;
        boolean isVerifiedStudent = value != null ? value.getIsVerifiedStudent() : false;
        boolean z10 = fuseSkuDetails.getOfferType() == OfferType.FREE_TRIAL;
        CustomTextView customTextView = this.f41286k;
        if (customTextView != null) {
            customTextView.setOnClickListener(null);
        }
        if (fuseSkuDetails.isStudent()) {
            if (!isVerifiedStudent) {
                CustomTextButton customTextButton = this.f41284h;
                if (customTextButton != null) {
                    customTextButton.setText(R.string.student_verification_button);
                }
                m15731l1(this.f41286k, getResources().getString(R.string.footnote_univerified_student_offer));
                return;
            }
            if (z10) {
                CustomTextButton customTextButton2 = this.f41284h;
                if (customTextButton2 != null) {
                    customTextButton2.setText(R.string.upsell_button_freetrial);
                }
            } else {
                CustomTextButton customTextButton3 = this.f41284h;
                if (customTextButton3 != null) {
                    customTextButton3.setText(R.string.upsell_button_no_freetrial);
                }
            }
            CustomTextView customTextView2 = this.f41286k;
            if (customTextView2 != null) {
                customTextView2.setText(getString(R.string.footnote_individual_offer));
                return;
            }
            return;
        }
        if (!fuseSkuDetails.isFamily()) {
            if (z10) {
                CustomTextButton customTextButton4 = this.f41284h;
                if (customTextButton4 != null) {
                    customTextButton4.setText(R.string.upsell_button_freetrial);
                }
            } else {
                CustomTextButton customTextButton5 = this.f41284h;
                if (customTextButton5 != null) {
                    customTextButton5.setText(R.string.upsell_button_no_freetrial);
                }
            }
            CustomTextView customTextView3 = this.f41286k;
            if (customTextView3 != null) {
                customTextView3.setText(getString(R.string.footnote_individual_offer));
                return;
            }
            return;
        }
        if (z10) {
            CustomTextButton customTextButton6 = this.f41284h;
            if (customTextButton6 != null) {
                customTextButton6.setText(R.string.upsell_button_freetrial);
            }
        } else {
            CustomTextButton customTextButton7 = this.f41284h;
            if (customTextButton7 != null) {
                customTextButton7.setText(R.string.upsell_button_no_freetrial);
            }
        }
        String string = getResources().getString(R.string.footnote_family_offer);
        C19981l.m26524f(string, "getString(...)");
        String strM2970B = C1732w.m2970B(string, "FA233B", "0088FF");
        C15564i c15564i = C15564i.f52666a;
        Spanned spannedFromHtml = Html.fromHtml(strM2970B, 0);
        C19981l.m26523e(spannedFromHtml, "null cannot be cast to non-null type android.text.Spannable");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((Spannable) spannedFromHtml);
        CustomTextView customTextView4 = this.f41286k;
        if (customTextView4 != null) {
            customTextView4.setText(spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) getString(R.string.footnote_individual_offer)));
        }
        CustomTextView customTextView5 = this.f41286k;
        if (customTextView5 != null) {
            customTextView5.setOnClickListener(new ViewOnClickListenerC11398t(this, i10));
        }
    }
}
