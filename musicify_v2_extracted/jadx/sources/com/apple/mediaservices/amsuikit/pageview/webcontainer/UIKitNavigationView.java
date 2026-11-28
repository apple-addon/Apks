package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import K.p1;
import S.C2062f1;
import com.apple.android.music.collection.mediaapi.fragment.V0;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.webcontainers.INavigationBar;
import com.apple.mediaservices.amskit.webcontainers.INavigationView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.ViewAnimation;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import com.apple.mediaservices.amsuikit.utils.StringUtilsKt;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p506z0.A0;
import p506z0.C6994q;
import p506z0.C7012z0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001,B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010$\u001a\u0004\b&\u0010'R\u0013\u0010+\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "Render", "(Lz0/n;I)V", "", "depth", "", "buildTreeString", "(I)Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "nextView", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "animation", "swapTo", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V", "LFj/i;", "children", "()LFj/i;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "navigationBar", "setNavigationBar", "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;)V", "LK/p1;", "scrollState", "LK/p1;", "getScrollState", "()LK/p1;", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;", "currentPage", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "getNavigationBar$AMSUIKit_release", "()Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "getWebview", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "webview", "ViewState", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitNavigationView extends UIKitView implements INavigationView {
    public static final int $stable = 8;
    private final InterfaceC7000t0<ViewState> currentPage;
    private final InterfaceC7000t0<UIKitNavigationBar> navigationBar;
    private final p1 scrollState;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$Render$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AnimationSpec invoke$lambda$2$lambda$1$lambda$0(ViewState initialState, ViewState targetState) {
            kotlin.jvm.internal.l.g(initialState, "initialState");
            kotlin.jvm.internal.l.g(targetState, "targetState");
            return targetState.getAnimationSpec();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(InterfaceC6996r0 interfaceC6996r0, int i10) {
            interfaceC6996r0.f(i10);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            InterfaceC6988n interfaceC6988n2;
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            ViewState viewState = (ViewState) UIKitNavigationView.this.currentPage.getValue();
            interfaceC6988n.P(-996720085);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (viewState == null) {
                interfaceC6988n2 = interfaceC6988n;
            } else {
                O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
                interfaceC6988n.P(1849434622);
                Object objA = interfaceC6988n.A();
                if (objA == c0912a) {
                    objA = new E();
                    interfaceC6988n.t(objA);
                }
                interfaceC6988n.J();
                interfaceC6988n2 = interfaceC6988n;
                AnimatedPageContentKt.AnimatedPageContent(viewState, iVarD, (p308oi.p) objA, null, ComposableSingletons$UIKitNavigationViewKt.INSTANCE.getLambda$61065285$AMSUIKit_release(), interfaceC6988n2, 25008, 8);
                Unit unit = Unit.f62964a;
            }
            Object objC = A.b.c(interfaceC6988n2, 1849434622);
            if (objC == c0912a) {
                objC = new A0(Integer.MIN_VALUE);
                interfaceC6988n2.t(objC);
            }
            final InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objC;
            interfaceC6988n2.J();
            UIKitNavigationBar value = UIKitNavigationView.this.getNavigationBar$AMSUIKit_release().getValue();
            interfaceC6988n2.P(-996706079);
            if (value != null) {
                UIKitWebView webview = UIKitNavigationView.this.getWebview();
                InterfaceC6995q0 scrollYPx = webview != null ? webview.getScrollYPx() : null;
                interfaceC6988n2.P(-996705420);
                if (scrollYPx == null) {
                    interfaceC6988n2.P(1849434622);
                    Object objA2 = interfaceC6988n2.A();
                    if (objA2 == c0912a) {
                        objA2 = new C7012z0(0.0f);
                        interfaceC6988n2.t(objA2);
                    }
                    scrollYPx = (InterfaceC6995q0) objA2;
                    interfaceC6988n2.J();
                }
                Object objC2 = A.b.c(interfaceC6988n2, 5004770);
                if (objC2 == c0912a) {
                    objC2 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.F
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            return UIKitNavigationView.AnonymousClass2.invoke$lambda$6$lambda$5(interfaceC6996r0, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC6988n2.t(objC2);
                }
                interfaceC6988n2.J();
                value.Render(scrollYPx, (p308oi.l) objC2, interfaceC6988n2, 48);
                Unit unit2 = Unit.f62964a;
            }
            interfaceC6988n2.J();
            UIKitWebView webview2 = UIKitNavigationView.this.getWebview();
            Integer numValueOf = Integer.valueOf(interfaceC6996r0.p());
            interfaceC6988n2.P(-1633490746);
            boolean zC = interfaceC6988n2.C(UIKitNavigationView.this);
            UIKitNavigationView uIKitNavigationView = UIKitNavigationView.this;
            Object objA3 = interfaceC6988n2.A();
            if (zC || objA3 == c0912a) {
                objA3 = new UIKitNavigationView$Render$2$4$1(interfaceC6996r0, uIKitNavigationView, null);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            p506z0.V.f(webview2, numValueOf, (p308oi.p) objA3, interfaceC6988n2);
            UIKitNavigationView.this.RenderSubViews(interfaceC6988n2, 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;", "", "view", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "animationSpec", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;)V", "getView", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "getAnimationSpec", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ViewState {
        private final AnimationSpec animationSpec;
        private final UIKitView view;

        public ViewState(UIKitView view, AnimationSpec animationSpec) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(animationSpec, "animationSpec");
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
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(animationSpec, "animationSpec");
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
            return kotlin.jvm.internal.l.c(this.view, viewState.view) && kotlin.jvm.internal.l.c(this.animationSpec, viewState.animationSpec);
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
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1", f = "UIKitNavigationView.kt", l = {BR.elapsedTimeFormatted, 124, 125}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.h implements p308oi.p<Fj.k<? super UIKitView>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = UIKitNavigationView.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // p308oi.p
        public final Object invoke(Fj.k<? super UIKitView> kVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006a A[PHI: r1
          0x006a: PHI (r1v4 Fj.k) = (r1v3 Fj.k), (r1v3 Fj.k), (r1v8 Fj.k) binds: [B:18:0x005d, B:20:0x0067, B:10:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:25:0x0083  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
        
            if (r5 == r0) goto L27;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2c
                if (r1 == r4) goto L24
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                p020ai.r.b(r6)
                goto L88
            L14:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1c:
                java.lang.Object r1 = r5.L$0
                Fj.k r1 = (Fj.k) r1
                p020ai.r.b(r6)
                goto L6a
            L24:
                java.lang.Object r1 = r5.L$0
                Fj.k r1 = (Fj.k) r1
                p020ai.r.b(r6)
                goto L51
            L2c:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                Fj.k r1 = (Fj.k) r1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.this
                z0.t0 r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.access$getCurrentPage$p(r6)
                java.lang.Object r6 = r6.getValue()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r6 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState) r6
                if (r6 == 0) goto L51
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r6 = r6.getView()
                r5.L$0 = r1
                r5.label = r4
                fi.a r6 = r1.a(r6, r5)
                if (r6 != r0) goto L51
                goto L87
            L51:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.this
                z0.t0 r6 = r6.getNavigationBar$AMSUIKit_release()
                java.lang.Object r6 = r6.getValue()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r6 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar) r6
                if (r6 == 0) goto L6a
                r5.L$0 = r1
                r5.label = r3
                fi.a r6 = r1.a(r6, r5)
                if (r6 != r0) goto L6a
                goto L87
            L6a:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.this
                Fj.i r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.access$children$s320483687(r6)
                r3 = 0
                r5.L$0 = r3
                r5.label = r2
                r1.getClass()
                java.util.Iterator r6 = r6.iterator()
                java.lang.Object r5 = r1.b(r6, r5)
                if (r5 != r0) goto L83
                goto L85
            L83:
                kotlin.Unit r5 = kotlin.Unit.f62964a
            L85:
                if (r5 != r0) goto L88
            L87:
                return r0
            L88:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UIKitNavigationView() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$1$lambda$0(p308oi.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$2(UIKitNavigationView uIKitNavigationView, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        uIKitNavigationView.Render(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        UIKitView uIKitView;
        InterfaceC7000t0<p308oi.a<Unit>> backAction;
        C6994q c6994qI = interfaceC6988n.i(-2074177649);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            uIKitView = this;
        } else {
            UIKitNavigationBar value = this.navigationBar.getValue();
            p308oi.a<Unit> value2 = (value == null || (backAction = value.getBackAction()) == null) ? null : backAction.getValue();
            boolean z10 = value2 != null;
            c6994qI.P(5004770);
            boolean zO = c6994qI.O(value2);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new F7.m(value2, 10);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p110f.d.a(z10, (p308oi.a) objA, c6994qI, 0, 0);
            uIKitView = this;
            uIKitView.RenderFrame(null, H0.i.c(-1395449030, true, new AnonymousClass2(), c6994qI), c6994qI, ((i11 << 6) & 896) | 48, 1);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new V0(i10, 2, uIKitView);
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
    public Fj.i<UIKitView> children() {
        return new Fj.l(new AnonymousClass1(null));
    }

    public final InterfaceC7000t0<UIKitNavigationBar> getNavigationBar$AMSUIKit_release() {
        return this.navigationBar;
    }

    public final p1 getScrollState() {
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
        InterfaceC7000t0<UIKitView> parent$AMSUIKit_release;
        InterfaceC7000t0<UIKitView> parent$AMSUIKit_release2;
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
        InterfaceC7000t0<UIKitView> parent$AMSUIKit_release;
        kotlin.jvm.internal.l.g(nextView, "nextView");
        kotlin.jvm.internal.l.g(animation, "animation");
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
                throw new p020ai.n();
            }
            animationSpec = AnimationSpec.Back.INSTANCE;
        }
        this.currentPage.setValue(new ViewState(uIKitView, animationSpec));
    }

    public /* synthetic */ UIKitNavigationView(IViewEvents iViewEvents, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? IViewEvents.INSTANCE : iViewEvents);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitNavigationView(IViewEvents events) {
        super(null, null, events, 3, null);
        kotlin.jvm.internal.l.g(events, "events");
        this.scrollState = new p1(0);
        this.currentPage = C4.f.h(null);
        this.navigationBar = C4.f.h(null);
    }
}
