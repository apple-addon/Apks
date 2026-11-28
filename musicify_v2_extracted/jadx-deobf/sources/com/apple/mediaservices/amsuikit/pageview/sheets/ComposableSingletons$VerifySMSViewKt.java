package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import p151H0.C1852h;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p920w0.C24147m5;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$VerifySMSViewKt {
    public static final ComposableSingletons$VerifySMSViewKt INSTANCE = new ComposableSingletons$VerifySMSViewKt();

    /* JADX INFO: renamed from: lambda$-1644746419, reason: not valid java name */
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> f89565lambda$1644746419 = new C1852h(-1644746419, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$-1644746419$1
        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            } else {
                C23995S5.m30325b(C4303q.m6520s(interfaceC25604n, C15686R.string.verify_sms_code_input_placeholder), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n, 6).getBody(), interfaceC25604n, 0, 0, 131070);
            }
        }
    }, false);

    /* JADX INFO: renamed from: lambda$-64363630, reason: not valid java name */
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> f89566lambda$64363630 = new C1852h(-64363630, ComposableSingletons$VerifySMSViewKt$lambda$64363630$1.INSTANCE, false);

    /* JADX INFO: renamed from: lambda$-1265837683, reason: not valid java name */
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> f89564lambda$1265837683 = new C1852h(-1265837683, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$-1265837683$1
        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            } else {
                C24147m5.m30401a(C3300f.m5179f(InterfaceC4280i.a.f14547a, AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(interfaceC25604n, 6).getDialogShape()), null, 0L, 0L, 0.0f, 0.0f, null, ComposableSingletons$VerifySMSViewKt.INSTANCE.m32686getLambda$64363630$AMSUIKit_release(), interfaceC25604n, 12582912, 126);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-1265837683$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> m32684getLambda$1265837683$AMSUIKit_release() {
        return f89564lambda$1265837683;
    }

    /* JADX INFO: renamed from: getLambda$-1644746419$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> m32685getLambda$1644746419$AMSUIKit_release() {
        return f89565lambda$1644746419;
    }

    /* JADX INFO: renamed from: getLambda$-64363630$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> m32686getLambda$64363630$AMSUIKit_release() {
        return f89566lambda$64363630;
    }
}
