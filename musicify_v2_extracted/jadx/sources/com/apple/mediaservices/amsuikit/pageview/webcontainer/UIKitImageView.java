package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import K.A0;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.webcontainers.ViewRect;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5453k;
import p312p1.C5651c1;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "LV0/O;", "bitmap", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "<init>", "(LV0/O;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;)V", "", "Render", "(Lz0/n;I)V", "LV0/O;", "getBitmap", "()LV0/O;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitImageView extends UIKitView {
    public static final int $stable = 8;
    private final V0.O bitmap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitImageView(V0.O o10, UIKitColor backgroundColor, ViewRect frame) {
        super(backgroundColor, frame, null, 4, null);
        kotlin.jvm.internal.l.g(backgroundColor, "backgroundColor");
        kotlin.jvm.internal.l.g(frame, "frame");
        this.bitmap = o10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$0(UIKitImageView uIKitImageView, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        uIKitImageView.Render(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final UIKitImageView uIKitImageView;
        C6994q c6994qI = interfaceC6988n.i(-731993217);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            uIKitImageView = this;
        } else {
            uIKitImageView = this;
            uIKitImageView.RenderFrame(null, H0.i.c(1719453930, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView.Render.1
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i12) {
                    InterfaceC6988n interfaceC6988n3;
                    if ((i12 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    interfaceC6988n2.P(-1167181493);
                    if (UIKitImageView.this.getBitmap() != null) {
                        interfaceC6988n3 = interfaceC6988n2;
                        A0.c(UIKitImageView.this.getBitmap(), "WebView snapshot", C5651c1.a(O0.i.a.f14365a, "SnapShot"), InterfaceC5453k.a.f64984f, interfaceC6988n3, 25008, BR.isInitialized);
                    } else {
                        interfaceC6988n3 = interfaceC6988n2;
                    }
                    interfaceC6988n3.J();
                    UIKitImageView.this.RenderSubViews(interfaceC6988n3, 0);
                }
            }, c6994qI), c6994qI, ((i11 << 6) & 896) | 48, 1);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.t
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitImageView.Render$lambda$0(this.f52211a, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    public final V0.O getBitmap() {
        return this.bitmap;
    }
}
