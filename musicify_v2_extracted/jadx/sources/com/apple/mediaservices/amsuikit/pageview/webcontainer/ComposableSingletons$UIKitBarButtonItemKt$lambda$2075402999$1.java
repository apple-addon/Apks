package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amskit.webcontainers.WebButtonModel;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitBarButtonItemKt$lambda$-2075402999$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$UIKitBarButtonItemKt$lambda$2075402999$1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
    public static final ComposableSingletons$UIKitBarButtonItemKt$lambda$2075402999$1 INSTANCE = new ComposableSingletons$UIKitBarButtonItemKt$lambda$2075402999$1();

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
        WebButtonModel.Style style = WebButtonModel.Style.Default;
        interfaceC6988n.P(1849434622);
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = new C4312c();
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        UIKitBarButtonItemKt.BarButtonItemContent(null, "", false, true, style, "Done", (p308oi.a) objA, interfaceC6988n, 1797558);
    }
}
