package com.apple.android.music.commerce.fragments;

import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.StoreListener;
import com.google.android.material.imageview.ShapeableImageView;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p037Bf.C0382d;
import p037Bf.C0388j;
import p067D1.C0767v;
import p087E.C0911a;
import p089E1.C0953M;
import p195J3.C2446B;
import p262M9.C3671p;
import p279N5.C3874b0;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p377S.C5553Q;
import p389Sb.C6121p5;
import p619e9.C18259a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p829q8.C21972G0;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class WelcomeUpsellFragment extends AbstractC11394p {

    /* JADX INFO: renamed from: H */
    public final String f41366H = WelcomeUpsellFragment.class.getName();

    /* JADX INFO: renamed from: L */
    public final C9163d0 f41367L;

    /* JADX INFO: renamed from: c */
    public CustomTextView f41368c;

    /* JADX INFO: renamed from: d */
    public CustomTextView f41369d;

    /* JADX INFO: renamed from: e */
    public CustomTextView f41370e;

    /* JADX INFO: renamed from: f */
    public CustomTextView f41371f;

    /* JADX INFO: renamed from: g */
    public CustomTextButton f41372g;

    /* JADX INFO: renamed from: h */
    public CustomTextView f41373h;

    /* JADX INFO: renamed from: j */
    public CustomTextView f41374j;

    /* JADX INFO: renamed from: k */
    public Loader f41375k;

    /* JADX INFO: renamed from: l */
    public ShapeableImageView f41376l;

    /* JADX INFO: renamed from: x */
    public CustomImageView f41377x;

    /* JADX INFO: renamed from: y */
    public ImageView f41378y;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$onCreateView$5", m24904f = "WelcomeUpsellFragment.kt", m24905l = {C13449BR.highlightScale}, m24906m = "invokeSuspend")
    public static final class C11367a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41379a;

        public C11367a(Continuation<? super C11367a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WelcomeUpsellFragment.this.new C11367a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11367a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41379a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                WelcomeUpsellFragment welcomeUpsellFragment = WelcomeUpsellFragment.this;
                ShapeableImageView shapeableImageView = welcomeUpsellFragment.f41376l;
                if (shapeableImageView != null) {
                    this.f41379a = 1;
                    C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
                    c4111l.m6245s();
                    ViewOnLayoutChangeListenerC11381c0 viewOnLayoutChangeListenerC11381c0 = new ViewOnLayoutChangeListenerC11381c0(shapeableImageView, welcomeUpsellFragment);
                    c4111l.m6247u(new C11379b0(shapeableImageView, viewOnLayoutChangeListenerC11381c0));
                    shapeableImageView.addOnLayoutChangeListener(viewOnLayoutChangeListenerC11381c0);
                    Object objM6244r = c4111l.m6244r();
                    if (objM6244r != enumC18475a) {
                        objM6244r = Unit.f64582a;
                    }
                    if (objM6244r == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11368b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11368b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return WelcomeUpsellFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11369c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11368b f41382a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11369c(C11368b c11368b) {
            super(0);
            this.f41382a = c11368b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f41382a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11370d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41383a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11370d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41383a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f41383a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11371e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41384a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11371e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41384a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41384a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11372f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f41386b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11372f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41386b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41386b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = WelcomeUpsellFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public WelcomeUpsellFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11369c(new C11368b()));
        this.f41367L = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(WelcomeUpsellViewModel.class), new C11370d(interfaceC8534kM11030a), new C11371e(interfaceC8534kM11030a), new C11372f(interfaceC8534kM11030a));
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: e1 */
    public final int mo15720e1() {
        return C19981l.m26521c(m15721n1().getPageType(), "sdk_upsell") ? 1008 : 1007;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: getLoader, reason: from getter */
    public final Loader getF41285j() {
        return this.f41375k;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        String id2;
        m15721n1().getPageType();
        FuseSkuDetails skuDetailToBuy = m15721n1().getSkuDetailToBuy();
        if (skuDetailToBuy != null) {
            skuDetailToBuy.getId();
        }
        String pageType = m15721n1().getPageType();
        if (C19981l.m26521c(pageType, "contextualUpsell")) {
            String itemId = m15721n1().getItemId();
            return itemId == null ? "" : itemId;
        }
        if (C19981l.m26521c(pageType, "student")) {
            return "Student";
        }
        if (C19981l.m26521c(pageType, "studentsubscriptionoffers")) {
            return "StudentAlmostThere";
        }
        if (C19981l.m26521c(pageType, "subscribe")) {
            return "InitialWelcome";
        }
        if (C19981l.m26521c(pageType, "sdk_upsell")) {
            FuseSkuDetails skuDetailToBuy2 = m15721n1().getSkuDetailToBuy();
            return (skuDetailToBuy2 == null || (id2 = skuDetailToBuy2.getId()) == null) ? "SDKWelcome" : id2;
        }
        if (C19981l.m26521c(pageType, "sonosauth")) {
            return "Sonos";
        }
        if (C19981l.m26521c(pageType, "studentreverification")) {
            return "StudentVerification";
        }
        if (C19981l.m26521c(pageType, C15502J0.f52519a)) {
            return "StudentVerified";
        }
        m15721n1().getPageType();
        return "";
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        String pageType = m15721n1().getPageType();
        return (C19981l.m26521c(pageType, C15502J0.f52519a) || C19981l.m26521c(pageType, "studentsubscriptionoffers") || C19981l.m26521c(pageType, "studentreverification")) ? "Prompt" : "Upsell";
    }

    /* JADX INFO: renamed from: n1 */
    public final WelcomeUpsellViewModel m15721n1() {
        return (WelcomeUpsellViewModel) this.f41367L.getValue();
    }

    /* JADX INFO: renamed from: o1 */
    public abstract void mo15686o1();

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m15721n1().getUIActionLiveData().observe(getViewLifecycleOwner(), new C11374Y(this, 0));
        showLoader(true, false);
        if (C0767v.m1394e().m26792d().lastBagConfig() != null) {
            mo15686o1();
        } else {
            ConfigurationStore configurationStoreM26792d = C0767v.m1394e().m26792d();
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            ConfigurationStore.awaitBagConfigWithTimeout$default(configurationStoreM26792d, C0911a.m1575g(viewLifecycleOwner), new C5553Q(this, 1), new C11375Z(this, 0), 0L, 8, null);
        }
        if (C19981l.m26521c(m15721n1().getPageType(), "sdk_upsell")) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                StoreListener.m19379c(new StoreListener.C15523c(null));
            }
        }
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
            if (i11 != -1) {
                showLoader(false, false);
                return;
            }
            CustomTextView customTextView = this.f41374j;
            if (customTextView != null) {
                customTextView.setVisibility(8);
            }
            mo15685k1();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout;
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        m15721n1().parseArguments(getArguments());
        if (C19981l.m26521c(m15721n1().getPageType(), "contextualUpsell")) {
            View viewInflate = inflater.inflate(R.layout.welcome_contextual_offer, viewGroup, false);
            C19981l.m26523e(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintLayout = (ConstraintLayout) viewInflate;
        } else {
            View viewInflate2 = inflater.inflate(R.layout.welcome_offer, viewGroup, false);
            C19981l.m26523e(viewInflate2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintLayout = (ConstraintLayout) viewInflate2;
        }
        this.f41370e = (CustomTextView) constraintLayout.findViewById(R.id.title);
        this.f41368c = (CustomTextView) constraintLayout.findViewById(R.id.message);
        this.f41371f = (CustomTextView) constraintLayout.findViewById(R.id.caption);
        this.f41372g = (CustomTextButton) constraintLayout.findViewById(R.id.offer_btn);
        this.f41373h = (CustomTextView) constraintLayout.findViewById(R.id.secondary_btn);
        this.f41375k = (Loader) constraintLayout.findViewById(R.id.activity_loader);
        this.f41369d = (CustomTextView) constraintLayout.findViewById(R.id.footnote);
        this.f41378y = (ImageView) constraintLayout.findViewById(R.id.close_button);
        this.f41376l = (ShapeableImageView) constraintLayout.findViewById(R.id.artwork);
        this.f41377x = (CustomImageView) constraintLayout.findViewById(R.id.contextual_artwork);
        if (C19981l.m26521c(m15721n1().getPageType(), "contextualUpsell")) {
            C21972G0.m28622m(new C18259a(), this.f41377x, m15721n1().getArtworkUrl(), null, null, null, null, 0, null, 8.0f, null);
        }
        ImageView imageView = this.f41378y;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC11366W(this, 0));
        }
        this.f41374j = (CustomTextView) constraintLayout.findViewById(R.id.signin);
        if (C0001b.m7g() || C19981l.m26521c(m15721n1().getPageType(), "student") || C19981l.m26521c(m15721n1().getPageType(), "studentsubscriptionoffers")) {
            CustomTextView customTextView = this.f41374j;
            if (customTextView != null) {
                customTextView.setVisibility(8);
            }
        } else {
            CustomTextView customTextView2 = this.f41374j;
            if (customTextView2 != null) {
                customTextView2.setOnClickListener(new ViewOnClickListenerC11373X(0));
            }
        }
        if (getResources().getBoolean(R.bool.is_tablet)) {
            constraintLayout.setBackground(requireContext().getDrawable(R.drawable.rounded_background_system_dialog));
            int iM19398b = (int) C15557f1.m19398b(16.0f, getContext());
            if (C19981l.m26521c(m15721n1().getPageType(), "contextualUpsell")) {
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
                    layoutParams2.setMargins(i10, iM19398b, i11, marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
                }
            } else {
                Guideline guideline = (Guideline) constraintLayout.findViewById(R.id.guideline);
                if (guideline != null) {
                    ViewGroup.LayoutParams layoutParams6 = guideline.getLayoutParams();
                    ConstraintLayout.C8835b c8835b = layoutParams6 instanceof ConstraintLayout.C8835b ? (ConstraintLayout.C8835b) layoutParams6 : null;
                    if (c8835b != null) {
                        c8835b.f30669c = 0.7f;
                    }
                    guideline.setLayoutParams(c8835b);
                    float dimension = getResources().getDimension(R.dimen.system_dialog_corner_radius);
                    ShapeableImageView shapeableImageView = this.f41376l;
                    if (shapeableImageView != null) {
                        C0388j.a aVarM682g = shapeableImageView.getShapeAppearanceModel().m682g();
                        C0382d c0382dM5958c = C3874b0.m5958c(0);
                        aVarM682g.f1346b = c0382dM5958c;
                        C0388j.a.m683b(c0382dM5958c);
                        aVarM682g.m689g(dimension);
                        C0382d c0382dM5958c2 = C3874b0.m5958c(0);
                        aVarM682g.f1345a = c0382dM5958c2;
                        C0388j.a.m683b(c0382dM5958c2);
                        aVarM682g.m688f(dimension);
                        shapeableImageView.setShapeAppearanceModel(aVarM682g.m684a());
                    }
                }
            }
        }
        m15721n1().getCipEligibleLiveResult().observe(getViewLifecycleOwner(), new WelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0(new C6121p5(this, 2)));
        C4101g.m6221c(C9161c0.m12808a(m15721n1()), null, null, new C11367a(null), 3);
        return constraintLayout;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    public final void onSignInSuccessful() {
        CustomTextView customTextView = this.f41374j;
        if (customTextView != null) {
            customTextView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final void m15722p1(FuseSkuDetailsResponse skuDetailsReponse) {
        C19981l.m26525g(skuDetailsReponse, "skuDetailsReponse");
        m15721n1().setData(skuDetailsReponse);
        CustomTextView customTextView = this.f41370e;
        if (customTextView != null) {
            customTextView.setText(m15721n1().getMainTitle());
        }
        CustomTextView customTextView2 = this.f41368c;
        if (customTextView2 != null) {
            customTextView2.setText(m15721n1().getMainDescription());
        }
        if (m15721n1().getCaption() != null) {
            CustomTextView customTextView3 = this.f41371f;
            if (customTextView3 != null) {
                customTextView3.setText(m15721n1().getCaption());
            }
            CustomTextView customTextView4 = this.f41371f;
            if (customTextView4 != null) {
                final GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = (GoogleWelcomeUpsellFragment) this;
                customTextView4.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.a0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C3671p.m5699p(C0953M.m1666g(googleWelcomeUpsellFragment), R.id.offers_dialog_fragment, null, null, null, 14);
                        EnumC13331b.m16921t(view.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "SeeMorePlans", null, null, C2446B.m3848b("copy", "SeeAllPlans"));
                    }
                });
            }
        } else {
            CustomTextView customTextView5 = this.f41371f;
            if (customTextView5 != null) {
                customTextView5.setVisibility(8);
            }
        }
        if (m15721n1().getSecondaryButtonText() != null) {
            CustomTextView customTextView6 = this.f41373h;
            if (customTextView6 != null) {
                customTextView6.setVisibility(0);
            }
            CustomTextView customTextView7 = this.f41373h;
            if (customTextView7 != null) {
                customTextView7.setText(m15721n1().getSecondaryButtonText());
            }
        }
        CustomTextButton customTextButton = this.f41372g;
        if (customTextButton != null) {
            customTextButton.setText(m15721n1().getButtonText());
        }
        m15731l1(this.f41369d, m15721n1().getFootNotes());
    }
}
