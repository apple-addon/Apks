package com.apple.mediaservices.amsfacade;

import H0.h;
import H0.i;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$AmsApiBuilderKt {
    public static final ComposableSingletons$AmsApiBuilderKt INSTANCE = new ComposableSingletons$AmsApiBuilderKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static q<p<? super InterfaceC6988n, ? super Integer, Unit>, InterfaceC6988n, Integer, Unit> f5lambda1 = new h(1434462842, new q<p<? super InterfaceC6988n, ? super Integer, ? extends Unit>, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsfacade.ComposableSingletons$AmsApiBuilderKt$lambda-1$1
        @Override // p308oi.q
        public /* bridge */ /* synthetic */ Unit invoke(p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke((p<? super InterfaceC6988n, ? super Integer, Unit>) pVar, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(final p<? super InterfaceC6988n, ? super Integer, Unit> content, InterfaceC6988n interfaceC6988n, int i10) {
            l.g(content, "content");
            if ((i10 & 6) == 0) {
                i10 |= interfaceC6988n.C(content) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            } else {
                AMSUIKitThemeKt.AMSUIKitTheme(false, B3.h.m(interfaceC6988n), null, null, null, null, null, i.c(1277607230, true, new p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsfacade.ComposableSingletons$AmsApiBuilderKt$lambda-1$1.1
                    @Override // p308oi.p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC6988n interfaceC6988n2, int i11) {
                        if ((i11 & 3) == 2 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                        } else {
                            content.invoke(interfaceC6988n2, 0);
                        }
                    }
                }, interfaceC6988n), interfaceC6988n, 12582912, 125);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_fuseRelease, reason: not valid java name */
    public final q<p<? super InterfaceC6988n, ? super Integer, Unit>, InterfaceC6988n, Integer, Unit> m197getLambda1$app_fuseRelease() {
        return f5lambda1;
    }
}
