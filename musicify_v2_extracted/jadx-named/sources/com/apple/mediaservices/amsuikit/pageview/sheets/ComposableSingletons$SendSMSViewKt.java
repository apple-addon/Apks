package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import p151H0.C1852h;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p920w0.C24147m5;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$SendSMSViewKt {
    public static final ComposableSingletons$SendSMSViewKt INSTANCE = new ComposableSingletons$SendSMSViewKt();
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> lambda$695201655 = new C1852h(695201655, ComposableSingletons$SendSMSViewKt$lambda$695201655$1.INSTANCE, false);

    /* JADX INFO: renamed from: lambda$-506272398, reason: not valid java name */
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> f89563lambda$506272398 = new C1852h(-506272398, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$SendSMSViewKt$lambda$-506272398$1
        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            } else {
                C24147m5.m30401a(C3300f.m5179f(InterfaceC4280i.a.f14547a, AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(interfaceC25604n, 6).getDialogShape()), null, 0L, 0L, 0.0f, 0.0f, null, ComposableSingletons$SendSMSViewKt.INSTANCE.getLambda$695201655$AMSUIKit_release(), interfaceC25604n, 12582912, 126);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-506272398$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> m32683getLambda$506272398$AMSUIKit_release() {
        return f89563lambda$506272398;
    }

    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> getLambda$695201655$AMSUIKit_release() {
        return lambda$695201655;
    }
}
