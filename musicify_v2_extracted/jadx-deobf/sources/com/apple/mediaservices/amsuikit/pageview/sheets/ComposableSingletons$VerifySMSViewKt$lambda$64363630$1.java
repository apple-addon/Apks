package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$VerifySMSViewKt$lambda$64363630$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    public static final ComposableSingletons$VerifySMSViewKt$lambda$64363630$1 INSTANCE = new ComposableSingletons$VerifySMSViewKt$lambda$64363630$1();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(String it) {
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
        PageViewContents.DisplayPage.VerifySMS verifySMS = new PageViewContents.DisplayPage.VerifySMS("867-5309", "", "", "", "");
        verifySMS.getError().setValue(new ChannelLinkError(ChannelLinkError.ErrorCode.VerificationFailed, "TMobile", null, null, 12, null));
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = new C16079d();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
        Object objM3c = C0001b.m3c(interfaceC25604n, 1849434622);
        if (objM3c == c26305a) {
            objM3c = new C16080e();
            interfaceC25604n.mo31830t(objM3c);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objM3c;
        Object objM3c2 = C0001b.m3c(interfaceC25604n, 1849434622);
        if (objM3c2 == c26305a) {
            objM3c2 = new C16081f();
            interfaceC25604n.mo31830t(objM3c2);
        }
        interfaceC25604n.mo31804J();
        VerifySMSViewKt.VerifyView(verifySMS, false, false, (InterfaceC21233l<? super String, Unit>) interfaceC21233l, (InterfaceC21222a<Unit>) interfaceC21222a, (InterfaceC21222a<Unit>) objM3c2, interfaceC25604n, 224688);
    }
}
