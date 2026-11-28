package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SendSMSViewKt$lambda$695201655$1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
    public static final ComposableSingletons$SendSMSViewKt$lambda$695201655$1 INSTANCE = new ComposableSingletons$SendSMSViewKt$lambda$695201655$1();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(String it) {
        kotlin.jvm.internal.l.g(it, "it");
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
        ChannelLinkError channelLinkError = new ChannelLinkError(ChannelLinkError.ErrorCode.WrongOtp, null, null, null, 14, null);
        interfaceC6988n.P(1849434622);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = new C4282b();
            interfaceC6988n.t(objA);
        }
        p308oi.a aVar = (p308oi.a) objA;
        Object objC = A.b.c(interfaceC6988n, 1849434622);
        if (objC == c0912a) {
            objC = new C4283c();
            interfaceC6988n.t(objC);
        }
        interfaceC6988n.J();
        SendSMSViewKt.SendSMSView("TMobile", channelLinkError, false, (p308oi.a<Unit>) aVar, (p308oi.l<? super String, Unit>) objC, interfaceC6988n, 28038);
    }
}
