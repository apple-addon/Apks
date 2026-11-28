package com.apple.mediaservices.amsuikit.ui.components;

import S.InterfaceC2050b1;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$AppleDialogKt {
    public static final ComposableSingletons$AppleDialogKt INSTANCE = new ComposableSingletons$AppleDialogKt();

    /* JADX INFO: renamed from: lambda$-238106383, reason: not valid java name */
    private static p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> f36lambda$238106383 = new H0.h(-238106383, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt$lambda$-238106383$1
        @Override // p308oi.q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC2050b1, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC2050b1 TextButton, InterfaceC6988n interfaceC6988n, int i10) {
            kotlin.jvm.internal.l.g(TextButton, "$this$TextButton");
            if ((i10 & 17) == 16 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            String strS = O1.q.s(interfaceC6988n, R.string.dialog_ok);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            S5.b(strS, null, aMSUIKitTheme.getColorScheme(interfaceC6988n, 6).m458getTintColor0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n, 6).getSubheadEmph(), interfaceC6988n, 0, 0, 131066);
        }
    }, false);
    private static p308oi.p<InterfaceC6988n, Integer, Unit> lambda$1871836810 = new H0.h(1871836810, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt$lambda$1871836810$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            }
        }
    }, false);
    private static p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> lambda$99587204 = new H0.h(99587204, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AppleDialogKt$lambda$99587204$1
        @Override // p308oi.q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC2050b1, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC2050b1 Button, InterfaceC6988n interfaceC6988n, int i10) {
            kotlin.jvm.internal.l.g(Button, "$this$Button");
            if ((i10 & 17) == 16 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            } else {
                S5.b("show again", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 6, 0, 262142);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-238106383$AMSUIKit_release, reason: not valid java name */
    public final p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> m420getLambda$238106383$AMSUIKit_release() {
        return f36lambda$238106383;
    }

    public final p308oi.p<InterfaceC6988n, Integer, Unit> getLambda$1871836810$AMSUIKit_release() {
        return lambda$1871836810;
    }

    public final p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> getLambda$99587204$AMSUIKit_release() {
        return lambda$99587204;
    }
}
