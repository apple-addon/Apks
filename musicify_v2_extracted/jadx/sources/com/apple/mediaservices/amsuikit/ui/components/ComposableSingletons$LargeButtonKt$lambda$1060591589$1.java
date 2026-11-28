package com.apple.mediaservices.amsuikit.ui.components;

import kotlin.Metadata;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$LargeButtonKt$lambda$1060591589$1 implements p308oi.q<ButtonStyle, InterfaceC6988n, Integer, Unit> {
    public static final ComposableSingletons$LargeButtonKt$lambda$1060591589$1 INSTANCE = new ComposableSingletons$LargeButtonKt$lambda$1060591589$1();

    @Override // p308oi.q
    public /* bridge */ /* synthetic */ Unit invoke(ButtonStyle buttonStyle, InterfaceC6988n interfaceC6988n, Integer num) {
        invoke(buttonStyle, interfaceC6988n, num.intValue());
        return Unit.f62964a;
    }

    public final void invoke(ButtonStyle style, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(style, "style");
        if ((i10 & 6) == 0) {
            i10 |= (i10 & 8) == 0 ? interfaceC6988n.O(style) : interfaceC6988n.C(style) ? 4 : 2;
        }
        if ((i10 & 19) == 18 && interfaceC6988n.j()) {
            interfaceC6988n.I();
            return;
        }
        interfaceC6988n.P(1849434622);
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = new s();
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        LargeButtonKt.LargeButton("Headline", null, null, false, style, null, (p308oi.a) objA, interfaceC6988n, ((i10 << 12) & 57344) | 1575942, 38);
    }
}
