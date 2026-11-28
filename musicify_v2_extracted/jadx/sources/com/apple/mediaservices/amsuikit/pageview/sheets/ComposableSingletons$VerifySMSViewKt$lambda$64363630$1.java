package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$VerifySMSViewKt$lambda$64363630$1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
    public static final ComposableSingletons$VerifySMSViewKt$lambda$64363630$1 INSTANCE = new ComposableSingletons$VerifySMSViewKt$lambda$64363630$1();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(String it) {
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
        PageViewContents.DisplayPage.VerifySMS verifySMS = new PageViewContents.DisplayPage.VerifySMS("867-5309", "", "", "", "");
        verifySMS.getError().setValue(new ChannelLinkError(ChannelLinkError.ErrorCode.VerificationFailed, "TMobile", null, null, 12, null));
        interfaceC6988n.P(1849434622);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = new C4284d();
            interfaceC6988n.t(objA);
        }
        p308oi.l lVar = (p308oi.l) objA;
        Object objC = A.b.c(interfaceC6988n, 1849434622);
        if (objC == c0912a) {
            objC = new C4285e();
            interfaceC6988n.t(objC);
        }
        p308oi.a aVar = (p308oi.a) objC;
        Object objC2 = A.b.c(interfaceC6988n, 1849434622);
        if (objC2 == c0912a) {
            objC2 = new C4286f();
            interfaceC6988n.t(objC2);
        }
        interfaceC6988n.J();
        VerifySMSViewKt.VerifyView(verifySMS, false, false, (p308oi.l<? super String, Unit>) lVar, (p308oi.a<Unit>) aVar, (p308oi.a<Unit>) objC2, interfaceC6988n, 224688);
    }
}
