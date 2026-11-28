package com.apple.mediaservices.amsuikit.p588ui.components;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p377S.InterfaceC5577b1;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$AutoSizeTextKt {
    public static final ComposableSingletons$AutoSizeTextKt INSTANCE = new ComposableSingletons$AutoSizeTextKt();

    /* JADX INFO: renamed from: lambda$-1499632618, reason: not valid java name */
    private static InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> f89576lambda$1499632618 = new C1852h(-1499632618, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt$lambda$-1499632618$1
        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC5577b1, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC5577b1 Button, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(Button, "$this$Button");
            if ((i10 & 17) == 16 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            } else {
                C23995S5.m30325b("Increase", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
            }
        }
    }, false);

    /* JADX INFO: renamed from: lambda$-641038721, reason: not valid java name */
    private static InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> f89577lambda$641038721 = new C1852h(-641038721, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt$lambda$-641038721$1
        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC5577b1, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC5577b1 Button, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(Button, "$this$Button");
            if ((i10 & 17) == 16 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            } else {
                C23995S5.m30325b("Decrease", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
            }
        }
    }, false);

    /* JADX INFO: renamed from: lambda$-983237316, reason: not valid java name */
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> f89578lambda$983237316 = new C1852h(-983237316, ComposableSingletons$AutoSizeTextKt$lambda$983237316$1.INSTANCE, false);

    /* JADX INFO: renamed from: getLambda$-1499632618$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> m32726getLambda$1499632618$AMSUIKit_release() {
        return f89576lambda$1499632618;
    }

    /* JADX INFO: renamed from: getLambda$-641038721$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> m32727getLambda$641038721$AMSUIKit_release() {
        return f89577lambda$641038721;
    }

    /* JADX INFO: renamed from: getLambda$-983237316$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> m32728getLambda$983237316$AMSUIKit_release() {
        return f89578lambda$983237316;
    }
}
