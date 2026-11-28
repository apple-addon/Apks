package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.webcontainers.ViewRect;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p212K.C2942A0;
import p294O0.InterfaceC4280i;
import p438V0.InterfaceC6969O;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21237p;
import p808p1.C21436c1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "LV0/O;", "bitmap", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "<init>", "(LV0/O;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;)V", "", "Render", "(Lz0/n;I)V", "LV0/O;", "getBitmap", "()LV0/O;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitImageView extends UIKitView {
    public static final int $stable = 8;
    private final InterfaceC6969O bitmap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitImageView(InterfaceC6969O interfaceC6969O, UIKitColor backgroundColor, ViewRect frame) {
        super(backgroundColor, frame, null, 4, null);
        C19981l.m26525g(backgroundColor, "backgroundColor");
        C19981l.m26525g(frame, "frame");
        this.bitmap = interfaceC6969O;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$0(UIKitImageView uIKitImageView, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitImageView.Render(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final UIKitImageView uIKitImageView;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-731993217);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            uIKitImageView = this;
        } else {
            uIKitImageView = this;
            uIKitImageView.RenderFrame(null, C1853i.m3073c(1719453930, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView.Render.1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i12) {
                    InterfaceC25604n interfaceC25604n3;
                    if ((i12 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    interfaceC25604n2.mo31810P(-1167181493);
                    if (UIKitImageView.this.getBitmap() != null) {
                        interfaceC25604n3 = interfaceC25604n2;
                        C2942A0.m4781c(UIKitImageView.this.getBitmap(), "WebView snapshot", C21436c1.m28181a(InterfaceC4280i.a.f14547a, "SnapShot"), InterfaceC20527k.a.f66635f, interfaceC25604n3, 25008, C13449BR.isInitialized);
                    } else {
                        interfaceC25604n3 = interfaceC25604n2;
                    }
                    interfaceC25604n3.mo31804J();
                    UIKitImageView.this.RenderSubViews(interfaceC25604n3, 0);
                }
            }, c25613qMo31819i), c25613qMo31819i, ((i11 << 6) & 896) | 48, 1);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.t
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitImageView.Render$lambda$0(this.f53624a, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    public final InterfaceC6969O getBitmap() {
        return this.bitmap;
    }
}
