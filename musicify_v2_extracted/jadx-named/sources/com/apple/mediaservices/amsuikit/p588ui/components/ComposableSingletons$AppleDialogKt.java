package com.apple.mediaservices.amsuikit.p588ui.components;

import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p295O1.C4303q;
import p377S.InterfaceC5577b1;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$AppleDialogKt {
    public static final ComposableSingletons$AppleDialogKt INSTANCE = new ComposableSingletons$AppleDialogKt();

    /* JADX INFO: renamed from: lambda$-238106383, reason: not valid java name */
    private static InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> f89575lambda$238106383 = new C1852h(-238106383, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt$lambda$-238106383$1
        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC5577b1, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC5577b1 TextButton, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(TextButton, "$this$TextButton");
            if ((i10 & 17) == 16 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            String strM6520s = C4303q.m6520s(interfaceC25604n, C15686R.string.dialog_ok);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            C23995S5.m30325b(strM6520s, null, aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32763getTintColor0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n, 6).getSubheadEmph(), interfaceC25604n, 0, 0, 131066);
        }
    }, false);
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> lambda$1871836810 = new C1852h(1871836810, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt$lambda$1871836810$1
        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            }
        }
    }, false);
    private static InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> lambda$99587204 = new C1852h(99587204, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt$lambda$99587204$1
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
                C23995S5.m30325b("show again", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-238106383$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> m32725getLambda$238106383$AMSUIKit_release() {
        return f89575lambda$238106383;
    }

    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> getLambda$1871836810$AMSUIKit_release() {
        return lambda$1871836810;
    }

    public final InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> getLambda$99587204$AMSUIKit_release() {
        return lambda$99587204;
    }
}
