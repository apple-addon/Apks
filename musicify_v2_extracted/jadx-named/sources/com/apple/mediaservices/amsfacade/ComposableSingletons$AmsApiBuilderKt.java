package com.apple.mediaservices.amsfacade;

import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p151H0.C1852h;
import p151H0.C1853i;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$AmsApiBuilderKt {
    public static final ComposableSingletons$AmsApiBuilderKt INSTANCE = new ComposableSingletons$AmsApiBuilderKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>, InterfaceC25604n, Integer, Unit> f89544lambda1 = new C1852h(1434462842, new InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsfacade.ComposableSingletons$AmsApiBuilderKt$lambda-1$1
        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke((InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>) interfaceC21237p, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> content, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(content, "content");
            if ((i10 & 6) == 0) {
                i10 |= interfaceC25604n.mo31797C(content) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            } else {
                AMSUIKitThemeKt.AMSUIKitTheme(false, C0236h.m492m(interfaceC25604n), null, null, null, null, null, C1853i.m3073c(1277607230, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsfacade.ComposableSingletons$AmsApiBuilderKt$lambda-1$1.1
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i11) {
                        if ((i11 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                        } else {
                            content.invoke(interfaceC25604n2, 0);
                        }
                    }
                }, interfaceC25604n), interfaceC25604n, 12582912, 125);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_fuseRelease, reason: not valid java name */
    public final InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>, InterfaceC25604n, Integer, Unit> m32502getLambda1$app_fuseRelease() {
        return f89544lambda1;
    }
}
