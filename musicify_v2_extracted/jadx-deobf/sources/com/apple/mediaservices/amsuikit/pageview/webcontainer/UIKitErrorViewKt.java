package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amskit.bag.BagStub;
import com.apple.mediaservices.amskit.webcontainers.IErrorView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.ViewRect;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p170I.C2044B0;
import p279N5.C3863S;
import p292Nj.InterfaceC4052G;
import p355Qj.C4903z0;
import p803oi.InterfaceC21237p;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m26487d2 = {"", "UIKitErrorViewPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitErrorViewKt {
    private static final void UIKitErrorViewPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-24663795);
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
            Object obj = objMo31795A2;
            if (objMo31795A2 == c26305a) {
                IErrorView iErrorViewMakeErrorView = new UIKitViewFactory(context, interfaceC4052G, C4903z0.m7132a(null), C4903z0.m7132a(new WeakReference(context)), new BagStub()).makeErrorView(IViewEvents.INSTANCE, ViewRect.INSTANCE.empty(), "title");
                iErrorViewMakeErrorView.setMessage("message");
                iErrorViewMakeErrorView.setButtonTitle("Retry");
                iErrorViewMakeErrorView.setButtonAction(new C3863S(iErrorViewMakeErrorView, 10));
                c25613qMo31819i.mo31830t(iErrorViewMakeErrorView);
                obj = iErrorViewMakeErrorView;
            }
            final IErrorView iErrorView = (IErrorView) obj;
            c25613qMo31819i.m31917Y(false);
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, C1853i.m3073c(516956361, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorViewKt.UIKitErrorViewPreview.1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i11) {
                    if ((i11 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    IView iView = iErrorView;
                    C19981l.m26523e(iView, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView");
                    ((UIKitView) iView).Render(interfaceC25604n2, 0);
                }
            }, c25613qMo31819i), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.s
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    int iIntValue = ((Integer) obj3).intValue();
                    return UIKitErrorViewKt.UIKitErrorViewPreview$lambda$3(i10, (InterfaceC25604n) obj2, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UIKitErrorViewPreview$lambda$2$lambda$1$lambda$0(IErrorView iErrorView) {
        iErrorView.setMessage(iErrorView.getMessage() + " - button pressed");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UIKitErrorViewPreview$lambda$3(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        UIKitErrorViewPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }
}
