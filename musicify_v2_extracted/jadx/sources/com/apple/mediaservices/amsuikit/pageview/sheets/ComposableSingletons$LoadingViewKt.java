package com.apple.mediaservices.amsuikit.pageview.sheets;

import kotlin.Metadata;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$LoadingViewKt {
    public static final ComposableSingletons$LoadingViewKt INSTANCE = new ComposableSingletons$LoadingViewKt();

    /* JADX INFO: renamed from: lambda$-448083407, reason: not valid java name */
    private static p308oi.p<InterfaceC6988n, Integer, Unit> f23lambda$448083407 = new H0.h(-448083407, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$LoadingViewKt$lambda$-448083407$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            } else {
                LoadingViewKt.LoadingView(null, interfaceC6988n, 0, 1);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-448083407$AMSUIKit_release, reason: not valid java name */
    public final p308oi.p<InterfaceC6988n, Integer, Unit> m377getLambda$448083407$AMSUIKit_release() {
        return f23lambda$448083407;
    }
}
