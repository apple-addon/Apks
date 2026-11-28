package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amskit.webcontainers.WebButtonModel;
import kotlin.Metadata;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitBarButtonItemKt$lambda$-2075402999$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$UIKitBarButtonItemKt$lambda$2075402999$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    public static final ComposableSingletons$UIKitBarButtonItemKt$lambda$2075402999$1 INSTANCE = new ComposableSingletons$UIKitBarButtonItemKt$lambda$2075402999$1();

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
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C16174c();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        UIKitBarButtonItemKt.BarButtonItemContent(null, "", false, true, style, "Done", (InterfaceC21222a) objMo31795A, interfaceC25604n, 1797558);
    }
}
