package com.apple.mediaservices.amsuikit.p588ui.components;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$LargeButtonKt$lambda$2028162889$1 implements InterfaceC21238q<ButtonStyle, InterfaceC25604n, Integer, Unit> {
    public static final ComposableSingletons$LargeButtonKt$lambda$2028162889$1 INSTANCE = new ComposableSingletons$LargeButtonKt$lambda$2028162889$1();

    @Override // p803oi.InterfaceC21238q
    public /* bridge */ /* synthetic */ Unit invoke(ButtonStyle buttonStyle, InterfaceC25604n interfaceC25604n, Integer num) {
        invoke(buttonStyle, interfaceC25604n, num.intValue());
        return Unit.f64582a;
    }

    public final void invoke(ButtonStyle style, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(style, "style");
        if ((i10 & 6) == 0) {
            i10 |= (i10 & 8) == 0 ? interfaceC25604n.mo31809O(style) : interfaceC25604n.mo31797C(style) ? 4 : 2;
        }
        if ((i10 & 19) == 18 && interfaceC25604n.mo31820j()) {
            interfaceC25604n.mo31803I();
            return;
        }
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C16255t();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        LargeButtonKt.LargeButton("Headline", null, null, false, style, null, (InterfaceC21222a) objMo31795A, interfaceC25604n, ((i10 << 12) & 57344) | 1572870, 46);
    }
}
