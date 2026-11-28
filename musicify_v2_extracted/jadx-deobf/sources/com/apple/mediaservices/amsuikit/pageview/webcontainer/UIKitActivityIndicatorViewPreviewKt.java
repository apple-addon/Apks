package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.player2.C13993u;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import p112F3.C1255m;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m26487d2 = {"", "ActivityIndicatorStatesPreview", "(Lz0/n;I)V", "ActivityIndicatorInBarButtonItemPreview", "LV0/y;", "PreviewBackgroundLight", "J", "PreviewBackgroundMuted", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitActivityIndicatorViewPreviewKt {
    private static final long PreviewBackgroundLight = C1255m.m2191e(4293980400L);
    private static final long PreviewBackgroundMuted = C1255m.m2191e(4294309365L);

    private static final void ActivityIndicatorInBarButtonItemPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(118016537);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitActivityIndicatorViewPreviewKt.INSTANCE.m32692getLambda$751192099$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.i
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitActivityIndicatorViewPreviewKt.ActivityIndicatorInBarButtonItemPreview$lambda$1(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityIndicatorInBarButtonItemPreview$lambda$1(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        ActivityIndicatorInBarButtonItemPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void ActivityIndicatorStatesPreview(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(120145740);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UIKitActivityIndicatorViewPreviewKt.INSTANCE.m32691getLambda$447410936$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C13993u(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityIndicatorStatesPreview$lambda$0(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        ActivityIndicatorStatesPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }
}
