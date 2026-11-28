package com.apple.android.music.commerce.fragments;

import Nj.C1699g;
import Nj.C1709l;
import Sb.C2263p5;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.utils.f1;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p338q8.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class WelcomeUpsellFragment extends AbstractC3382p {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final String f40184H = WelcomeUpsellFragment.class.getName();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final d0 f40185L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CustomTextView f40186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CustomTextView f40187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CustomTextView f40188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CustomTextView f40189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CustomTextButton f40190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CustomTextView f40191h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CustomTextView f40192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Loader f40193k;
    public ShapeableImageView l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CustomImageView f40194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ImageView f40195y;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$onCreateView$5", f = "WelcomeUpsellFragment.kt", l = {BR.highlightScale}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40196a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WelcomeUpsellFragment.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40196a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                WelcomeUpsellFragment welcomeUpsellFragment = WelcomeUpsellFragment.this;
                ShapeableImageView shapeableImageView = welcomeUpsellFragment.l;
                if (shapeableImageView != null) {
                    this.f40196a = 1;
                    C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(this));
                    c1709l.s();
                    c0 c0Var = new c0(shapeableImageView, welcomeUpsellFragment);
                    c1709l.u(new b0(shapeableImageView, c0Var));
                    shapeableImageView.addOnLayoutChangeListener(c0Var);
                    Object objR = c1709l.r();
                    if (objR != aVar) {
                        objR = Unit.f62964a;
                    }
                    if (objR == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return WelcomeUpsellFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f40199a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f40199a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f40199a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40200a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f40200a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f40200a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40201a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f40201a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f40201a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40203b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f40203b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f40203b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = WelcomeUpsellFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public WelcomeUpsellFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f40185L = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(WelcomeUpsellViewModel.class), new d(kVarA), new e(kVarA), new f(kVarA));
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final int e1() {
        return kotlin.jvm.internal.l.c(n1().getPageType(), "sdk_upsell") ? 1008 : 1007;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    /* JADX INFO: renamed from: getLoader, reason: from getter */
    public final Loader getF40105j() {
        return this.f40193k;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, N8.q
    public final String getMetricPageId() {
        String id2;
        n1().getPageType();
        FuseSkuDetails skuDetailToBuy = n1().getSkuDetailToBuy();
        if (skuDetailToBuy != null) {
            skuDetailToBuy.getId();
        }
        String pageType = n1().getPageType();
        if (kotlin.jvm.internal.l.c(pageType, "contextualUpsell")) {
            String itemId = n1().getItemId();
            return itemId == null ? "" : itemId;
        }
        if (kotlin.jvm.internal.l.c(pageType, "student")) {
            return "Student";
        }
        if (kotlin.jvm.internal.l.c(pageType, "studentsubscriptionoffers")) {
            return "StudentAlmostThere";
        }
        if (kotlin.jvm.internal.l.c(pageType, "subscribe")) {
            return "InitialWelcome";
        }
        if (kotlin.jvm.internal.l.c(pageType, "sdk_upsell")) {
            FuseSkuDetails skuDetailToBuy2 = n1().getSkuDetailToBuy();
            return (skuDetailToBuy2 == null || (id2 = skuDetailToBuy2.getId()) == null) ? "SDKWelcome" : id2;
        }
        if (kotlin.jvm.internal.l.c(pageType, "sonosauth")) {
            return "Sonos";
        }
        if (kotlin.jvm.internal.l.c(pageType, "studentreverification")) {
            return "StudentVerification";
        }
        if (kotlin.jvm.internal.l.c(pageType, J0.f51139a)) {
            return "StudentVerified";
        }
        n1().getPageType();
        return "";
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, N8.q
    public final String getMetricPageType() {
        String pageType = n1().getPageType();
        return (kotlin.jvm.internal.l.c(pageType, J0.f51139a) || kotlin.jvm.internal.l.c(pageType, "studentsubscriptionoffers") || kotlin.jvm.internal.l.c(pageType, "studentreverification")) ? "Prompt" : "Upsell";
    }

    public final WelcomeUpsellViewModel n1() {
        return (WelcomeUpsellViewModel) this.f40185L.getValue();
    }

    public abstract void o1();

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        n1().getUIActionLiveData().observe(getViewLifecycleOwner(), new Y(this, 0));
        showLoader(true, false);
        if (D1.v.e().d().lastBagConfig() != null) {
            o1();
        } else {
            ConfigurationStore configurationStoreD = D1.v.e().d();
            androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            ConfigurationStore.awaitBagConfigWithTimeout$default(configurationStoreD, E.a.g(viewLifecycleOwner), new S.Q(this, 1), new Z(this, 0), 0L, 8, null);
        }
        if (kotlin.jvm.internal.l.c(n1().getPageType(), "sdk_upsell")) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                StoreListener.c(new StoreListener.c(null));
            }
        }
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
            if (i11 != -1) {
                showLoader(false, false);
                return;
            }
            CustomTextView customTextView = this.f40192j;
            if (customTextView != null) {
                customTextView.setVisibility(8);
            }
            k1();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        n1().parseArguments(getArguments());
        if (kotlin.jvm.internal.l.c(n1().getPageType(), "contextualUpsell")) {
            View viewInflate = inflater.inflate(R.layout.welcome_contextual_offer, viewGroup, false);
            kotlin.jvm.internal.l.e(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintLayout = (ConstraintLayout) viewInflate;
        } else {
            View viewInflate2 = inflater.inflate(R.layout.welcome_offer, viewGroup, false);
            kotlin.jvm.internal.l.e(viewInflate2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintLayout = (ConstraintLayout) viewInflate2;
        }
        this.f40188e = (CustomTextView) constraintLayout.findViewById(R.id.title);
        this.f40186c = (CustomTextView) constraintLayout.findViewById(R.id.message);
        this.f40189f = (CustomTextView) constraintLayout.findViewById(R.id.caption);
        this.f40190g = (CustomTextButton) constraintLayout.findViewById(R.id.offer_btn);
        this.f40191h = (CustomTextView) constraintLayout.findViewById(R.id.secondary_btn);
        this.f40193k = (Loader) constraintLayout.findViewById(R.id.activity_loader);
        this.f40187d = (CustomTextView) constraintLayout.findViewById(R.id.footnote);
        this.f40195y = (ImageView) constraintLayout.findViewById(R.id.close_button);
        this.l = (ShapeableImageView) constraintLayout.findViewById(R.id.artwork);
        this.f40194x = (CustomImageView) constraintLayout.findViewById(R.id.contextual_artwork);
        if (kotlin.jvm.internal.l.c(n1().getPageType(), "contextualUpsell")) {
            G0.m(new p099e9.a(), this.f40194x, n1().getArtworkUrl(), null, null, null, null, 0, null, 8.0f, null);
        }
        ImageView imageView = this.f40195y;
        if (imageView != null) {
            imageView.setOnClickListener(new W(this, 0));
        }
        this.f40192j = (CustomTextView) constraintLayout.findViewById(R.id.signin);
        if (A.b.g() || kotlin.jvm.internal.l.c(n1().getPageType(), "student") || kotlin.jvm.internal.l.c(n1().getPageType(), "studentsubscriptionoffers")) {
            CustomTextView customTextView = this.f40192j;
            if (customTextView != null) {
                customTextView.setVisibility(8);
            }
        } else {
            CustomTextView customTextView2 = this.f40192j;
            if (customTextView2 != null) {
                customTextView2.setOnClickListener(new X(0));
            }
        }
        if (getResources().getBoolean(R.bool.is_tablet)) {
            constraintLayout.setBackground(requireContext().getDrawable(R.drawable.rounded_background_system_dialog));
            int iB = (int) f1.b(16.0f, getContext());
            if (kotlin.jvm.internal.l.c(n1().getPageType(), "contextualUpsell")) {
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    ViewGroup.LayoutParams layoutParams3 = constraintLayout.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                    int i10 = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
                    ViewGroup.LayoutParams layoutParams4 = constraintLayout.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                    int i11 = marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0;
                    ViewGroup.LayoutParams layoutParams5 = constraintLayout.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                    layoutParams2.setMargins(i10, iB, i11, marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
                }
            } else {
                Guideline guideline = (Guideline) constraintLayout.findViewById(R.id.guideline);
                if (guideline != null) {
                    ViewGroup.LayoutParams layoutParams6 = guideline.getLayoutParams();
                    ConstraintLayout.b bVar = layoutParams6 instanceof ConstraintLayout.b ? (ConstraintLayout.b) layoutParams6 : null;
                    if (bVar != null) {
                        bVar.f30226c = 0.7f;
                    }
                    guideline.setLayoutParams(bVar);
                    float dimension = getResources().getDimension(R.dimen.system_dialog_corner_radius);
                    ShapeableImageView shapeableImageView = this.l;
                    if (shapeableImageView != null) {
                        Bf.j.a aVarG = shapeableImageView.getShapeAppearanceModel().g();
                        Bf.d dVarC = N5.b0.c(0);
                        aVarG.f1360b = dVarC;
                        Bf.j.a.b(dVarC);
                        aVarG.g(dimension);
                        Bf.d dVarC2 = N5.b0.c(0);
                        aVarG.f1359a = dVarC2;
                        Bf.j.a.b(dVarC2);
                        aVarG.f(dimension);
                        shapeableImageView.setShapeAppearanceModel(aVarG.a());
                    }
                }
            }
        }
        n1().getCipEligibleLiveResult().observe(getViewLifecycleOwner(), new WelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0(new C2263p5(this, 2)));
        C1699g.c(androidx.lifecycle.c0.a(n1()), null, null, new a(null), 3);
        return constraintLayout;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void onSignInSuccessful() {
        CustomTextView customTextView = this.f40192j;
        if (customTextView != null) {
            customTextView.setVisibility(8);
        }
    }

    public final void p1(FuseSkuDetailsResponse skuDetailsReponse) {
        kotlin.jvm.internal.l.g(skuDetailsReponse, "skuDetailsReponse");
        n1().setData(skuDetailsReponse);
        CustomTextView customTextView = this.f40188e;
        if (customTextView != null) {
            customTextView.setText(n1().getMainTitle());
        }
        CustomTextView customTextView2 = this.f40186c;
        if (customTextView2 != null) {
            customTextView2.setText(n1().getMainDescription());
        }
        if (n1().getCaption() != null) {
            CustomTextView customTextView3 = this.f40189f;
            if (customTextView3 != null) {
                customTextView3.setText(n1().getCaption());
            }
            CustomTextView customTextView4 = this.f40189f;
            if (customTextView4 != null) {
                final GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = (GoogleWelcomeUpsellFragment) this;
                customTextView4.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.a0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        M9.p.p(E1.M.g(googleWelcomeUpsellFragment), R.id.offers_dialog_fragment, null, null, null, 14);
                        com.apple.android.music.metrics.b.t(view.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "SeeMorePlans", null, null, J3.B.b("copy", "SeeAllPlans"));
                    }
                });
            }
        } else {
            CustomTextView customTextView5 = this.f40189f;
            if (customTextView5 != null) {
                customTextView5.setVisibility(8);
            }
        }
        if (n1().getSecondaryButtonText() != null) {
            CustomTextView customTextView6 = this.f40191h;
            if (customTextView6 != null) {
                customTextView6.setVisibility(0);
            }
            CustomTextView customTextView7 = this.f40191h;
            if (customTextView7 != null) {
                customTextView7.setText(n1().getSecondaryButtonText());
            }
        }
        CustomTextButton customTextButton = this.f40190g;
        if (customTextButton != null) {
            customTextButton.setText(n1().getButtonText());
        }
        l1(this.f40187d, n1().getFootNotes());
    }
}
