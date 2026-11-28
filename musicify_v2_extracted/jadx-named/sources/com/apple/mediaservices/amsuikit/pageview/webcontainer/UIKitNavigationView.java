package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.collection.mediaapi.fragment.C10941V0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.webcontainers.INavigationBar;
import com.apple.mediaservices.amskit.webcontainers.INavigationView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.ViewAnimation;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import com.apple.mediaservices.amsuikit.utils.StringUtilsKt;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p048C4.C0558f;
import p116F7.C1330m;
import p128Fj.AbstractC1462k;
import p128Fj.C1463l;
import p128Fj.InterfaceC1460i;
import p151H0.C1853i;
import p212K.C3039p1;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p628f.C18345d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25506A0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.C25641z0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001,B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010$\u001a\u0004\b&\u0010'R\u0013\u0010+\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "Render", "(Lz0/n;I)V", "", "depth", "", "buildTreeString", "(I)Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "nextView", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "animation", "swapTo", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V", "LFj/i;", "children", "()LFj/i;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "navigationBar", "setNavigationBar", "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;)V", "LK/p1;", "scrollState", "LK/p1;", "getScrollState", "()LK/p1;", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;", "currentPage", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "getNavigationBar$AMSUIKit_release", "()Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "getWebview", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "webview", "ViewState", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitNavigationView extends UIKitView implements INavigationView {
    public static final int $stable = 8;
    private final InterfaceC25623t0<ViewState> currentPage;
    private final InterfaceC25623t0<UIKitNavigationBar> navigationBar;
    private final C3039p1 scrollState;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$Render$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C161372 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C161372() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AnimationSpec invoke$lambda$2$lambda$1$lambda$0(ViewState initialState, ViewState targetState) {
            C19981l.m26525g(initialState, "initialState");
            C19981l.m26525g(targetState, "targetState");
            return targetState.getAnimationSpec();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(InterfaceC25617r0 interfaceC25617r0, int i10) {
            interfaceC25617r0.mo31949f(i10);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            InterfaceC25604n interfaceC25604n2;
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            ViewState viewState = (ViewState) UIKitNavigationView.this.currentPage.getValue();
            interfaceC25604n.mo31810P(-996720085);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (viewState == null) {
                interfaceC25604n2 = interfaceC25604n;
            } else {
                InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
                interfaceC25604n.mo31810P(1849434622);
                Object objMo31795A = interfaceC25604n.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = new C16108E();
                    interfaceC25604n.mo31830t(objMo31795A);
                }
                interfaceC25604n.mo31804J();
                interfaceC25604n2 = interfaceC25604n;
                AnimatedPageContentKt.AnimatedPageContent(viewState, interfaceC4280iM8193d, (InterfaceC21237p) objMo31795A, null, ComposableSingletons$UIKitNavigationViewKt.INSTANCE.getLambda$61065285$AMSUIKit_release(), interfaceC25604n2, 25008, 8);
                Unit unit = Unit.f64582a;
            }
            Object objM3c = C0001b.m3c(interfaceC25604n2, 1849434622);
            if (objM3c == c26305a) {
                objM3c = new C25506A0(Integer.MIN_VALUE);
                interfaceC25604n2.mo31830t(objM3c);
            }
            final InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objM3c;
            interfaceC25604n2.mo31804J();
            UIKitNavigationBar value = UIKitNavigationView.this.getNavigationBar$AMSUIKit_release().getValue();
            interfaceC25604n2.mo31810P(-996706079);
            if (value != null) {
                UIKitWebView webview = UIKitNavigationView.this.getWebview();
                InterfaceC25614q0 scrollYPx = webview != null ? webview.getScrollYPx() : null;
                interfaceC25604n2.mo31810P(-996705420);
                if (scrollYPx == null) {
                    interfaceC25604n2.mo31810P(1849434622);
                    Object objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (objMo31795A2 == c26305a) {
                        objMo31795A2 = new C25641z0(0.0f);
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    scrollYPx = (InterfaceC25614q0) objMo31795A2;
                    interfaceC25604n2.mo31804J();
                }
                Object objM3c2 = C0001b.m3c(interfaceC25604n2, 5004770);
                if (objM3c2 == c26305a) {
                    objM3c2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.F
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            return UIKitNavigationView.C161372.invoke$lambda$6$lambda$5(interfaceC25617r0, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC25604n2.mo31830t(objM3c2);
                }
                interfaceC25604n2.mo31804J();
                value.Render(scrollYPx, (InterfaceC21233l) objM3c2, interfaceC25604n2, 48);
                Unit unit2 = Unit.f64582a;
            }
            interfaceC25604n2.mo31804J();
            UIKitWebView webview2 = UIKitNavigationView.this.getWebview();
            Integer numValueOf = Integer.valueOf(interfaceC25617r0.mo31950p());
            interfaceC25604n2.mo31810P(-1633490746);
            boolean zMo31797C = interfaceC25604n2.mo31797C(UIKitNavigationView.this);
            UIKitNavigationView uIKitNavigationView = UIKitNavigationView.this;
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new UIKitNavigationView$Render$2$4$1(interfaceC25617r0, uIKitNavigationView, null);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31753f(webview2, numValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
            UIKitNavigationView.this.RenderSubViews(interfaceC25604n2, 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;", "", "view", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "animationSpec", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;)V", "getView", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "getAnimationSpec", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class ViewState {
        private final AnimationSpec animationSpec;
        private final UIKitView view;

        public ViewState(UIKitView view, AnimationSpec animationSpec) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(animationSpec, "animationSpec");
            this.view = view;
            this.animationSpec = animationSpec;
        }

        public static /* synthetic */ ViewState copy$default(ViewState viewState, UIKitView uIKitView, AnimationSpec animationSpec, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                uIKitView = viewState.view;
            }
            if ((i10 & 2) != 0) {
                animationSpec = viewState.animationSpec;
            }
            return viewState.copy(uIKitView, animationSpec);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UIKitView getView() {
            return this.view;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AnimationSpec getAnimationSpec() {
            return this.animationSpec;
        }

        public final ViewState copy(UIKitView view, AnimationSpec animationSpec) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(animationSpec, "animationSpec");
            return new ViewState(view, animationSpec);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewState)) {
                return false;
            }
            ViewState viewState = (ViewState) other;
            return C19981l.m26521c(this.view, viewState.view) && C19981l.m26521c(this.animationSpec, viewState.animationSpec);
        }

        public final AnimationSpec getAnimationSpec() {
            return this.animationSpec;
        }

        public final UIKitView getView() {
            return this.view;
        }

        public int hashCode() {
            return this.animationSpec.hashCode() + (this.view.hashCode() * 31);
        }

        public String toString() {
            return "ViewState(view=" + this.view + ", animationSpec=" + this.animationSpec + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewAnimation.values().length];
            try {
                iArr[ViewAnimation.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewAnimation.Push.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewAnimation.Pop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1", m24904f = "UIKitNavigationView.kt", m24905l = {C13449BR.elapsedTimeFormatted, 124, 125}, m24906m = "invokeSuspend")
    public static final class C161381 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super UIKitView>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C161381(Continuation<? super C161381> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C161381 c161381 = UIKitNavigationView.this.new C161381(continuation);
            c161381.L$0 = obj;
            return c161381;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC1462k<? super UIKitView> abstractC1462k, Continuation<? super Unit> continuation) {
            return ((C161381) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006a A[PHI: r1
          0x006a: PHI (r1v4 Fj.k) = (r1v3 Fj.k), (r1v3 Fj.k), (r1v8 Fj.k) binds: [B:18:0x005d, B:20:0x0067, B:10:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:25:0x0083  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
        
            if (r5 == r0) goto L27;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AbstractC1462k abstractC1462k;
            Object objMo2502b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                abstractC1462k = (AbstractC1462k) this.L$0;
                ViewState viewState = (ViewState) UIKitNavigationView.this.currentPage.getValue();
                if (viewState != null) {
                    UIKitView view = viewState.getView();
                    this.L$0 = abstractC1462k;
                    this.label = 1;
                    if (abstractC1462k.mo2501a(view, this) != enumC18475a) {
                    }
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                abstractC1462k = (AbstractC1462k) this.L$0;
                C8541r.m11034b(obj);
            } else if (i10 == 2) {
                abstractC1462k = (AbstractC1462k) this.L$0;
                C8541r.m11034b(obj);
                InterfaceC1460i interfaceC1460iChildren = UIKitNavigationView.super.children();
                this.L$0 = null;
                this.label = 3;
                abstractC1462k.getClass();
                objMo2502b = abstractC1462k.mo2502b(interfaceC1460iChildren.iterator(), this);
                if (objMo2502b != enumC18475a) {
                    objMo2502b = Unit.f64582a;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            UIKitNavigationBar value = UIKitNavigationView.this.getNavigationBar$AMSUIKit_release().getValue();
            if (value != null) {
                this.L$0 = abstractC1462k;
                this.label = 2;
                if (abstractC1462k.mo2501a(value, this) != enumC18475a) {
                    InterfaceC1460i interfaceC1460iChildren2 = UIKitNavigationView.super.children();
                    this.L$0 = null;
                    this.label = 3;
                    abstractC1462k.getClass();
                    objMo2502b = abstractC1462k.mo2502b(interfaceC1460iChildren2.iterator(), this);
                    if (objMo2502b != enumC18475a) {
                        objMo2502b = Unit.f64582a;
                    }
                }
            } else {
                InterfaceC1460i interfaceC1460iChildren3 = UIKitNavigationView.super.children();
                this.L$0 = null;
                this.label = 3;
                abstractC1462k.getClass();
                objMo2502b = abstractC1462k.mo2502b(interfaceC1460iChildren3.iterator(), this);
                if (objMo2502b != enumC18475a) {
                    objMo2502b = Unit.f64582a;
                }
            }
            return enumC18475a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UIKitNavigationView() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$1$lambda$0(InterfaceC21222a interfaceC21222a) {
        if (interfaceC21222a != null) {
            interfaceC21222a.invoke();
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$2(UIKitNavigationView uIKitNavigationView, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitNavigationView.Render(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        UIKitView uIKitView;
        InterfaceC25623t0<InterfaceC21222a<Unit>> backAction;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2074177649);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            uIKitView = this;
        } else {
            UIKitNavigationBar value = this.navigationBar.getValue();
            InterfaceC21222a<Unit> value2 = (value == null || (backAction = value.getBackAction()) == null) ? null : backAction.getValue();
            boolean z10 = value2 != null;
            c25613qMo31819i.mo31810P(5004770);
            boolean zMo31809O = c25613qMo31819i.mo31809O(value2);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1330m(value2, 10);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C18345d.m24458a(z10, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 0);
            uIKitView = this;
            uIKitView.RenderFrame(null, C1853i.m3073c(-1395449030, true, new C161372(), c25613qMo31819i), c25613qMo31819i, ((i11 << 6) & 896) | 48, 1);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10941V0(i10, 2, uIKitView);
        }
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public String buildTreeString(int depth) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.buildTreeString(depth));
        ViewState value = this.currentPage.getValue();
        if (value != null) {
            StringBuilder sb3 = new StringBuilder("\n");
            int i10 = depth + 1;
            sb3.append(StringUtilsKt.indent(i10));
            sb3.append("[navigation]\n");
            sb2.append(sb3.toString());
            sb2.append(value.getView().buildTreeString(i10));
        }
        return sb2.toString();
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public InterfaceC1460i<UIKitView> children() {
        return new C1463l(new C161381(null));
    }

    public final InterfaceC25623t0<UIKitNavigationBar> getNavigationBar$AMSUIKit_release() {
        return this.navigationBar;
    }

    public final C3039p1 getScrollState() {
        return this.scrollState;
    }

    public final UIKitWebView getWebview() {
        ViewState value = this.currentPage.getValue();
        UIKitView view = value != null ? value.getView() : null;
        UIKitWebContainerView uIKitWebContainerView = view instanceof UIKitWebContainerView ? (UIKitWebContainerView) view : null;
        if (uIKitWebContainerView != null) {
            UIKitView value2 = uIKitWebContainerView.getContainedView().getValue();
            if (value2 instanceof UIKitWebView) {
                return (UIKitWebView) value2;
            }
        }
        return null;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationView
    public void setNavigationBar(INavigationBar navigationBar) {
        InterfaceC25623t0<UIKitView> parent$AMSUIKit_release;
        InterfaceC25623t0<UIKitView> parent$AMSUIKit_release2;
        if (!(navigationBar == null ? true : navigationBar instanceof UIKitNavigationBar)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        UIKitNavigationBar value = this.navigationBar.getValue();
        if (value != null && (parent$AMSUIKit_release2 = value.getParent$AMSUIKit_release()) != null) {
            parent$AMSUIKit_release2.setValue(null);
        }
        UIKitNavigationBar uIKitNavigationBar = (UIKitNavigationBar) navigationBar;
        if (uIKitNavigationBar != null && (parent$AMSUIKit_release = uIKitNavigationBar.getParent$AMSUIKit_release()) != null) {
            parent$AMSUIKit_release.setValue(this);
        }
        this.navigationBar.setValue(navigationBar);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationView
    public void swapTo(IView nextView, ViewAnimation animation) {
        AnimationSpec animationSpec;
        UIKitView view;
        InterfaceC25623t0<UIKitView> parent$AMSUIKit_release;
        C19981l.m26525g(nextView, "nextView");
        C19981l.m26525g(animation, "animation");
        if (!(nextView instanceof UIKitView)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ViewState value = this.currentPage.getValue();
        Objects.toString(value != null ? value.getView() : null);
        nextView.toString();
        ViewState value2 = this.currentPage.getValue();
        if (value2 != null && (view = value2.getView()) != null && (parent$AMSUIKit_release = view.getParent$AMSUIKit_release()) != null) {
            parent$AMSUIKit_release.setValue(null);
        }
        UIKitView uIKitView = (UIKitView) nextView;
        uIKitView.getParent$AMSUIKit_release().setValue(this);
        int i10 = WhenMappings.$EnumSwitchMapping$0[animation.ordinal()];
        if (i10 == 1) {
            animationSpec = AnimationSpec.NoAnimation.INSTANCE;
        } else if (i10 == 2) {
            animationSpec = AnimationSpec.Forward.INSTANCE;
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            animationSpec = AnimationSpec.Back.INSTANCE;
        }
        this.currentPage.setValue(new ViewState(uIKitView, animationSpec));
    }

    public /* synthetic */ UIKitNavigationView(IViewEvents iViewEvents, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? IViewEvents.INSTANCE : iViewEvents);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitNavigationView(IViewEvents events) {
        super(null, null, events, 3, null);
        C19981l.m26525g(events, "events");
        this.scrollState = new C3039p1(0);
        this.currentPage = C0558f.m1093h(null);
        this.navigationBar = C0558f.m1093h(null);
    }
}
