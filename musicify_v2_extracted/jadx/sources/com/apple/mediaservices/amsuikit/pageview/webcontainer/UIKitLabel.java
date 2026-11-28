package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amskit.webcontainers.ILabel;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR+\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t8V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012*\u0004\b\u0013\u0010\u0014R+\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f8V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019*\u0004\b\u001a\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitControl;", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "<init>", "()V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "", "_text", "Lz0/t0;", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "_textAlignment", "<set-?>", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getText$delegate", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;)Ljava/lang/Object;", MimeTypes.BASE_TYPE_TEXT, "getTextAlignment", "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "setTextAlignment", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)V", "getTextAlignment$delegate", "textAlignment", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitLabel extends UIKitControl implements ILabel {
    public static final int $stable = 8;
    private final InterfaceC7000t0<String> _text = C4.f.h("");
    private final InterfaceC7000t0<ILabel.TextAlignment> _textAlignment = C4.f.h(ILabel.TextAlignment.Natural);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$0(UIKitLabel uIKitLabel, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        uIKitLabel.Render(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final UIKitLabel uIKitLabel;
        C6994q c6994qI = interfaceC6988n.i(-1353822081);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            uIKitLabel = this;
        } else {
            uIKitLabel = this;
            uIKitLabel.RenderFrame(null, H0.i.c(67766506, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel.Render.1
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i12) {
                    if ((i12 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                    } else {
                        UIKitLabelKt.m411UIKitLabelControlNvy7gAk(UIKitLabel.this, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 262142);
                        UIKitLabel.this.RenderSubViews(interfaceC6988n2, 0);
                    }
                }
            }, c6994qI), c6994qI, ((i11 << 6) & 896) | 48, 1);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.u
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitLabel.Render$lambda$0(this.f52213a, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ILabel
    public String getText() {
        return this._text.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ILabel
    public ILabel.TextAlignment getTextAlignment() {
        return this._textAlignment.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ILabel
    public void setText(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this._text.setValue(str);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ILabel
    public void setTextAlignment(ILabel.TextAlignment textAlignment) {
        kotlin.jvm.internal.l.g(textAlignment, "<set-?>");
        this._textAlignment.setValue(textAlignment);
    }
}
