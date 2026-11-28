package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$SendSMSViewKt$lambda$695201655$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    public static final ComposableSingletons$SendSMSViewKt$lambda$695201655$1 INSTANCE = new ComposableSingletons$SendSMSViewKt$lambda$695201655$1();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(String it) {
        C19981l.m26525g(it, "it");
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
        ChannelLinkError channelLinkError = new ChannelLinkError(ChannelLinkError.ErrorCode.WrongOtp, null, null, null, 14, null);
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = new C16077b();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
        Object objM3c = C0001b.m3c(interfaceC25604n, 1849434622);
        if (objM3c == c26305a) {
            objM3c = new C16078c();
            interfaceC25604n.mo31830t(objM3c);
        }
        interfaceC25604n.mo31804J();
        SendSMSViewKt.SendSMSView("TMobile", channelLinkError, false, (InterfaceC21222a<Unit>) interfaceC21222a, (InterfaceC21233l<? super String, Unit>) objM3c, interfaceC25604n, 28038);
    }
}
