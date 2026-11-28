package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "LabelTextAlignmentsPreview", "(Lz0/n;I)V", "LV0/y;", "PreviewBackgroundLight", "J", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitLabelPreviewKt {
    private static final long PreviewBackgroundLight = F3.m.e(4293980400L);

    private static final void LabelTextAlignmentsPreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-566102934);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitLabelPreviewKt.INSTANCE.m390getLambda$396038106$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4331w(i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LabelTextAlignmentsPreview$lambda$0(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        LabelTextAlignmentsPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }
}
