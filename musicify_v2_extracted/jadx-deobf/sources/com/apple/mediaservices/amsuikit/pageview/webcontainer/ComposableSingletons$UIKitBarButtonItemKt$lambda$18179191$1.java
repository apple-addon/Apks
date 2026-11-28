package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amskit.webcontainers.WebButtonModel;
import com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables;
import kotlin.Metadata;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$UIKitBarButtonItemKt$lambda$18179191$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    public static final ComposableSingletons$UIKitBarButtonItemKt$lambda$18179191$1 INSTANCE = new ComposableSingletons$UIKitBarButtonItemKt$lambda$18179191$1();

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
        WebButtonModel.Style style = WebButtonModel.Style.Default;
        BarImage.SFDrawable sFDrawable = new BarImage.SFDrawable(SFSymbolDrawables.INSTANCE.getXmark());
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C16178e();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        UIKitBarButtonItemKt.BarButtonItemContent(sFDrawable, "Close", false, true, style, "Close", (InterfaceC21222a) objMo31795A, interfaceC25604n, 1797552);
    }
}
