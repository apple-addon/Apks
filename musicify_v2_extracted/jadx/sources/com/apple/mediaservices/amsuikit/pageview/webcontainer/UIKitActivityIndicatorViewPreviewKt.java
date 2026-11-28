package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.player2.C4003u;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"", "ActivityIndicatorStatesPreview", "(Lz0/n;I)V", "ActivityIndicatorInBarButtonItemPreview", "LV0/y;", "PreviewBackgroundLight", "J", "PreviewBackgroundMuted", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitActivityIndicatorViewPreviewKt {
    private static final long PreviewBackgroundLight = F3.m.e(4293980400L);
    private static final long PreviewBackgroundMuted = F3.m.e(4294309365L);

    private static final void ActivityIndicatorInBarButtonItemPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(118016537);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitActivityIndicatorViewPreviewKt.INSTANCE.m387getLambda$751192099$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.i
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitActivityIndicatorViewPreviewKt.ActivityIndicatorInBarButtonItemPreview$lambda$1(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityIndicatorInBarButtonItemPreview$lambda$1(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        ActivityIndicatorInBarButtonItemPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void ActivityIndicatorStatesPreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(120145740);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitActivityIndicatorViewPreviewKt.INSTANCE.m386getLambda$447410936$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4003u(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityIndicatorStatesPreview$lambda$0(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        ActivityIndicatorStatesPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }
}
