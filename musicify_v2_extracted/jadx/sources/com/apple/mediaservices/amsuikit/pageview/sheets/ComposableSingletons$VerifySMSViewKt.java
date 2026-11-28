package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import p446w0.C6455m5;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$VerifySMSViewKt {
    public static final ComposableSingletons$VerifySMSViewKt INSTANCE = new ComposableSingletons$VerifySMSViewKt();

    /* JADX INFO: renamed from: lambda$-1644746419, reason: not valid java name */
    private static p308oi.p<InterfaceC6988n, Integer, Unit> f26lambda$1644746419 = new H0.h(-1644746419, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$-1644746419$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            } else {
                S5.b(O1.q.s(interfaceC6988n, R.string.verify_sms_code_input_placeholder), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n, 6).getBody(), interfaceC6988n, 0, 0, 131070);
            }
        }
    }, false);

    /* JADX INFO: renamed from: lambda$-64363630, reason: not valid java name */
    private static p308oi.p<InterfaceC6988n, Integer, Unit> f27lambda$64363630 = new H0.h(-64363630, ComposableSingletons$VerifySMSViewKt$lambda$64363630$1.INSTANCE, false);

    /* JADX INFO: renamed from: lambda$-1265837683, reason: not valid java name */
    private static p308oi.p<InterfaceC6988n, Integer, Unit> f25lambda$1265837683 = new H0.h(-1265837683, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$-1265837683$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            } else {
                C6455m5.a(Kf.f.f(O0.i.a.f14365a, AMSUIKitTheme.INSTANCE.getModalBottomSheetTheme(interfaceC6988n, 6).getDialogShape()), null, 0L, 0L, 0.0f, 0.0f, null, ComposableSingletons$VerifySMSViewKt.INSTANCE.m381getLambda$64363630$AMSUIKit_release(), interfaceC6988n, 12582912, 126);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-1265837683$AMSUIKit_release, reason: not valid java name */
    public final p308oi.p<InterfaceC6988n, Integer, Unit> m379getLambda$1265837683$AMSUIKit_release() {
        return f25lambda$1265837683;
    }

    /* JADX INFO: renamed from: getLambda$-1644746419$AMSUIKit_release, reason: not valid java name */
    public final p308oi.p<InterfaceC6988n, Integer, Unit> m380getLambda$1644746419$AMSUIKit_release() {
        return f26lambda$1644746419;
    }

    /* JADX INFO: renamed from: getLambda$-64363630$AMSUIKit_release, reason: not valid java name */
    public final p308oi.p<InterfaceC6988n, Integer, Unit> m381getLambda$64363630$AMSUIKit_release() {
        return f27lambda$64363630;
    }
}
