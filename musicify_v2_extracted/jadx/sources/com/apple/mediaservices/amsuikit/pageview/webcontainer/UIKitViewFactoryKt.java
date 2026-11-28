package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import I.B0;
import I.C1230b0;
import K.C1565w;
import Nj.C1699g;
import Qj.z0;
import S.C2062f1;
import S.C2076l;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.mediaservices.amskit.bag.BagStub;
import com.apple.mediaservices.amskit.webcontainers.INavigationView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import java.lang.ref.WeakReference;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6967e1;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;", "pageInfo", "Ljava/util/Stack;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "viewStack", "makeTestNavView", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "ViewNavigationPreview", "(Lz0/n;I)V", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitViewFactoryKt {
    private static final String TAG = "UIKitViewFactory";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ InterfaceC7000t0<Boolean> $animated;
        final /* synthetic */ UIKitView $rootView;
        final /* synthetic */ Nj.G $scope;
        final /* synthetic */ UIKitViewFactory $viewFactory;

        public AnonymousClass1(UIKitViewFactory uIKitViewFactory, UIKitView uIKitView, Nj.G g10, InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.$viewFactory = uIKitViewFactory;
            this.$rootView = uIKitView;
            this.$scope = g10;
            this.$animated = interfaceC7000t0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(UIKitViewFactory uIKitViewFactory, UIKitView uIKitView, InterfaceC7000t0 interfaceC7000t0, Nj.G g10) {
            INavigationView iNavigationViewMakeNavigationView = uIKitViewFactory.makeNavigationView(IViewEvents.INSTANCE);
            PageInfo pageInfo = new PageInfo(0, 0, iNavigationViewMakeNavigationView, uIKitViewFactory, uIKitView, interfaceC7000t0);
            Stack stack = new Stack();
            UIKitView uIKitViewMakeTestNavView = UIKitViewFactoryKt.makeTestNavView(pageInfo, stack);
            stack.push(uIKitViewMakeTestNavView);
            C1699g.c(g10, null, null, new UIKitViewFactoryKt$ViewNavigationPreview$1$1$1$1$navView$1$1(iNavigationViewMakeNavigationView, uIKitViewMakeTestNavView, pageInfo, null), 3);
            uIKitView.present(iNavigationViewMakeNavigationView, true);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            O0.i iVarB = C1565w.b(C2062f1.d(O0.i.a.f14365a, 1.0f), C2558y.f23308f, V0.a0.f23213a);
            final UIKitViewFactory uIKitViewFactory = this.$viewFactory;
            final UIKitView uIKitView = this.$rootView;
            final Nj.G g10 = this.$scope;
            final InterfaceC7000t0<Boolean> interfaceC7000t0 = this.$animated;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(iVarB, interfaceC6988n);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                interfaceC6988n.H(aVar);
            } else {
                interfaceC6988n.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
            H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
            interfaceC6988n.P(-1224400529);
            boolean zC = interfaceC6988n.C(uIKitViewFactory) | interfaceC6988n.C(uIKitView) | interfaceC6988n.C(g10);
            Object objA = interfaceC6988n.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.T
                    @Override // p308oi.a
                    public final Object invoke() {
                        return UIKitViewFactoryKt.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(uIKitViewFactory, uIKitView, interfaceC7000t0, g10);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            p446w0.L.a((p308oi.a) objA, null, false, null, null, null, null, null, null, ComposableSingletons$UIKitViewFactoryKt.INSTANCE.getLambda$1108897357$AMSUIKit_release(), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
            UIKitView.PresentedView value = uIKitView.getPresentedView$AMSUIKit_release().getValue();
            C1230b0<Boolean> state = value != null ? value.getState() : null;
            interfaceC6988n.P(-1958481786);
            if (state != null) {
                ModalDialogForBottomSheetKt.ModalDialogForBottomSheet(state, H0.i.c(1210982318, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1$1$2
                    @Override // p308oi.p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC6988n interfaceC6988n2, int i11) {
                        if ((i11 & 3) == 2 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                        } else {
                            uIKitView.Render(interfaceC6988n2, 0);
                        }
                    }
                }, interfaceC6988n), interfaceC6988n, 48);
            }
            interfaceC6988n.J();
            interfaceC6988n.u();
        }
    }

    private static final void ViewNavigationPreview(InterfaceC6988n interfaceC6988n, int i10) {
        int i11 = 1;
        C6994q c6994qI = interfaceC6988n.i(602288583);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                p506z0.S s10 = p506z0.V.f85954a;
                objA = B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G g10 = (Nj.G) objA;
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            c6994qI.P(1849434622);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C4.f.h(Boolean.TRUE);
                c6994qI.t(objA2);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
            Object objD = J3.C.d(1849434622, c6994qI, false);
            if (objD == c0912a) {
                objD = new UIKitViewFactory(context, g10, z0.a(null), z0.a(new WeakReference(context)), new BagStub());
                c6994qI.t(objD);
            }
            UIKitViewFactory uIKitViewFactory = (UIKitViewFactory) objD;
            Object objD2 = J3.C.d(1849434622, c6994qI, false);
            if (objD2 == c0912a) {
                IView iViewMakeView = uIKitViewFactory.makeView(IViewEvents.INSTANCE);
                kotlin.jvm.internal.l.e(iViewMakeView, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView");
                objD2 = (UIKitView) iViewMakeView;
                c6994qI.t(objD2);
            }
            c6994qI.Y(false);
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, H0.i.c(1408215683, true, new AnonymousClass1(uIKitViewFactory, (UIKitView) objD2, g10, interfaceC7000t0), c6994qI), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.mediaservices.amsuikit.pageview.controls.k(i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewNavigationPreview$lambda$3(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        ViewNavigationPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UIKitView makeTestNavView(final PageInfo pageInfo, final Stack<UIKitView> stack) {
        return new UIKitView() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt.makeTestNavView.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, 7, null);
            }

            @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
            public void Render(InterfaceC6988n interfaceC6988n, int i10) {
                interfaceC6988n.P(1787038931);
                Object objA = interfaceC6988n.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    p506z0.S s10 = p506z0.V.f85954a;
                    C6967e1 c6967e1 = new C6967e1(interfaceC6988n.p());
                    interfaceC6988n.t(c6967e1);
                    objA = c6967e1;
                }
                RenderFrame(null, H0.i.c(1655395720, true, new UIKitViewFactoryKt$makeTestNavView$1$Render$1(this, pageInfo, stack, (Nj.G) objA), interfaceC6988n), interfaceC6988n, ((i10 << 6) & 896) | 48, 1);
                interfaceC6988n.J();
            }
        };
    }
}
