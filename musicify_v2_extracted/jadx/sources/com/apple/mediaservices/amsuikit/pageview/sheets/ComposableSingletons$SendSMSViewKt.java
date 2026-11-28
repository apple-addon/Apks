package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import p446w0.C6455m5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SendSMSViewKt {
    public static final ComposableSingletons$SendSMSViewKt INSTANCE = new ComposableSingletons$SendSMSViewKt();
    private static p308oi.p<InterfaceC6988n, Integer, Unit> lambda$695201655 = new H0.h(695201655, ComposableSingletons$SendSMSViewKt$lambda$695201655$1.INSTANCE, false);

    /* JADX INFO: renamed from: lambda$-506272398, reason: not valid java name */
    private static p308oi.p<InterfaceC6988n, Integer, Unit> f24lambda$506272398 = new H0.h(-506272398, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$SendSMSViewKt$lambda$-506272398$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            } else {
                C6455m5.a(Kf.f.f(O0.i.a.f14365a, AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(interfaceC6988n, 6).getDialogShape()), null, 0L, 0L, 0.0f, 0.0f, null, ComposableSingletons$SendSMSViewKt.INSTANCE.getLambda$695201655$AMSUIKit_release(), interfaceC6988n, 12582912, 126);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-506272398$AMSUIKit_release, reason: not valid java name */
    public final p308oi.p<InterfaceC6988n, Integer, Unit> m378getLambda$506272398$AMSUIKit_release() {
        return f24lambda$506272398;
    }

    public final p308oi.p<InterfaceC6988n, Integer, Unit> getLambda$695201655$AMSUIKit_release() {
        return lambda$695201655;
    }
}
