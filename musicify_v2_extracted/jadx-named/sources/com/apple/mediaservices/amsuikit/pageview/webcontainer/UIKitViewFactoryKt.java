package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amskit.bag.BagStub;
import com.apple.mediaservices.amskit.webcontainers.INavigationView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.pageview.controls.C16021k;
import com.google.android.exoplayer2.C16311C;
import java.lang.ref.WeakReference;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p151H0.C1853i;
import p170I.C2044B0;
import p170I.C2096b0;
import p195J3.C2448C;
import p212K.C3058w;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p355Qj.C4903z0;
import p377S.C5589f1;
import p377S.C5605l;
import p438V0.C6981a0;
import p438V0.C7017y;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23941L;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25579e1;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;", "pageInfo", "Ljava/util/Stack;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "viewStack", "makeTestNavView", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "ViewNavigationPreview", "(Lz0/n;I)V", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitViewFactoryKt {
    private static final String TAG = "UIKitViewFactory";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C161451 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ InterfaceC25623t0<Boolean> $animated;
        final /* synthetic */ UIKitView $rootView;
        final /* synthetic */ InterfaceC4052G $scope;
        final /* synthetic */ UIKitViewFactory $viewFactory;

        public C161451(UIKitViewFactory uIKitViewFactory, UIKitView uIKitView, InterfaceC4052G interfaceC4052G, InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.$viewFactory = uIKitViewFactory;
            this.$rootView = uIKitView;
            this.$scope = interfaceC4052G;
            this.$animated = interfaceC25623t0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(UIKitViewFactory uIKitViewFactory, UIKitView uIKitView, InterfaceC25623t0 interfaceC25623t0, InterfaceC4052G interfaceC4052G) {
            INavigationView iNavigationViewMakeNavigationView = uIKitViewFactory.makeNavigationView(IViewEvents.INSTANCE);
            PageInfo pageInfo = new PageInfo(0, 0, iNavigationViewMakeNavigationView, uIKitViewFactory, uIKitView, interfaceC25623t0);
            Stack stack = new Stack();
            UIKitView uIKitViewMakeTestNavView = UIKitViewFactoryKt.makeTestNavView(pageInfo, stack);
            stack.push(uIKitViewMakeTestNavView);
            C4101g.m6221c(interfaceC4052G, null, null, new UIKitViewFactoryKt$ViewNavigationPreview$1$1$1$1$navView$1$1(iNavigationViewMakeNavigationView, uIKitViewMakeTestNavView, pageInfo, null), 3);
            uIKitView.present(iNavigationViewMakeNavigationView, true);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f), C7017y.f23609f, C6981a0.f23513a);
            final UIKitViewFactory uIKitViewFactory = this.$viewFactory;
            final UIKitView uIKitView = this.$rootView;
            final InterfaceC4052G interfaceC4052G = this.$scope;
            final InterfaceC25623t0<Boolean> interfaceC25623t0 = this.$animated;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, interfaceC25604n);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n.mo31801G();
            if (interfaceC25604n.mo31817g()) {
                interfaceC25604n.mo31802H(aVar);
            } else {
                interfaceC25604n.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
            C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
            interfaceC25604n.mo31810P(-1224400529);
            boolean zMo31797C = interfaceC25604n.mo31797C(uIKitViewFactory) | interfaceC25604n.mo31797C(uIKitView) | interfaceC25604n.mo31797C(interfaceC4052G);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.T
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return UIKitViewFactoryKt.C161451.invoke$lambda$3$lambda$2$lambda$1(uIKitViewFactory, uIKitView, interfaceC25623t0, interfaceC4052G);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C23941L.m30292a((InterfaceC21222a) objMo31795A, null, false, null, null, null, null, null, null, ComposableSingletons$UIKitViewFactoryKt.INSTANCE.getLambda$1108897357$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
            UIKitView.PresentedView value = uIKitView.getPresentedView$AMSUIKit_release().getValue();
            C2096b0<Boolean> state = value != null ? value.getState() : null;
            interfaceC25604n.mo31810P(-1958481786);
            if (state != null) {
                ModalDialogForBottomSheetKt.ModalDialogForBottomSheet(state, C1853i.m3073c(1210982318, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1$1$2
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i11) {
                        if ((i11 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                        } else {
                            uIKitView.Render(interfaceC25604n2, 0);
                        }
                    }
                }, interfaceC25604n), interfaceC25604n, 48);
            }
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31831u();
        }
    }

    private static final void ViewNavigationPreview(InterfaceC25604n interfaceC25604n, int i10) {
        int i11 = 1;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(602288583);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1093h(Boolean.TRUE);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
            Object objM3855d = C2448C.m3855d(1849434622, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new UIKitViewFactory(context, interfaceC4052G, C4903z0.m7132a(null), C4903z0.m7132a(new WeakReference(context)), new BagStub());
                c25613qMo31819i.mo31830t(objM3855d);
            }
            UIKitViewFactory uIKitViewFactory = (UIKitViewFactory) objM3855d;
            Object objM3855d2 = C2448C.m3855d(1849434622, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                IView iViewMakeView = uIKitViewFactory.makeView(IViewEvents.INSTANCE);
                C19981l.m26523e(iViewMakeView, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView");
                objM3855d2 = (UIKitView) iViewMakeView;
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            c25613qMo31819i.m31917Y(false);
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, C1853i.m3073c(1408215683, true, new C161451(uIKitViewFactory, (UIKitView) objM3855d2, interfaceC4052G, interfaceC25623t0), c25613qMo31819i), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16021k(i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewNavigationPreview$lambda$3(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        ViewNavigationPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UIKitView makeTestNavView(final PageInfo pageInfo, final Stack<UIKitView> stack) {
        return new UIKitView() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt.makeTestNavView.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, 7, null);
            }

            @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
            public void Render(InterfaceC25604n interfaceC25604n, int i10) {
                interfaceC25604n.mo31810P(1787038931);
                Object objMo31795A = interfaceC25604n.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    C25549S c25549s = C25555V.f87862a;
                    C25579e1 c25579e1 = new C25579e1(interfaceC25604n.mo31826p());
                    interfaceC25604n.mo31830t(c25579e1);
                    objMo31795A = c25579e1;
                }
                RenderFrame(null, C1853i.m3073c(1655395720, true, new UIKitViewFactoryKt$makeTestNavView$1$Render$1(this, pageInfo, stack, (InterfaceC4052G) objMo31795A), interfaceC25604n), interfaceC25604n, ((i10 << 6) & 896) | 48, 1);
                interfaceC25604n.mo31804J();
            }
        };
    }
}
