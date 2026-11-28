package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import I.B0;
import Qj.z0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.mediaservices.amskit.bag.BagStub;
import com.apple.mediaservices.amskit.webcontainers.IErrorView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.ViewRect;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "UIKitErrorViewPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitErrorViewKt {
    private static final void UIKitErrorViewPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-24663795);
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
            Object obj = objA2;
            if (objA2 == c0912a) {
                IErrorView iErrorViewMakeErrorView = new UIKitViewFactory(context, g10, z0.a(null), z0.a(new WeakReference(context)), new BagStub()).makeErrorView(IViewEvents.INSTANCE, ViewRect.INSTANCE.empty(), "title");
                iErrorViewMakeErrorView.setMessage("message");
                iErrorViewMakeErrorView.setButtonTitle("Retry");
                iErrorViewMakeErrorView.setButtonAction(new N5.S(iErrorViewMakeErrorView, 10));
                c6994qI.t(iErrorViewMakeErrorView);
                obj = iErrorViewMakeErrorView;
            }
            final IErrorView iErrorView = (IErrorView) obj;
            c6994qI.Y(false);
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, H0.i.c(516956361, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorViewKt.UIKitErrorViewPreview.1
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i11) {
                    if ((i11 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    IView iView = iErrorView;
                    kotlin.jvm.internal.l.e(iView, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView");
                    ((UIKitView) iView).Render(interfaceC6988n2, 0);
                }
            }, c6994qI), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.s
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    int iIntValue = ((Integer) obj3).intValue();
                    return UIKitErrorViewKt.UIKitErrorViewPreview$lambda$3(i10, (InterfaceC6988n) obj2, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UIKitErrorViewPreview$lambda$2$lambda$1$lambda$0(IErrorView iErrorView) {
        iErrorView.setMessage(iErrorView.getMessage() + " - button pressed");
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UIKitErrorViewPreview$lambda$3(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        UIKitErrorViewPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }
}
