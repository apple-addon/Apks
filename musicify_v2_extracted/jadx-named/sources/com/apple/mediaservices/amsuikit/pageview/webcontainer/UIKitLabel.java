package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amskit.webcontainers.ILabel;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p151H0.C1853i;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR+\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t8V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012*\u0004\b\u0013\u0010\u0014R+\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f8V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019*\u0004\b\u001a\u0010\u0014¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitControl;", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "<init>", "()V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "", "_text", "Lz0/t0;", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "_textAlignment", "<set-?>", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getText$delegate", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;)Ljava/lang/Object;", MimeTypes.BASE_TYPE_TEXT, "getTextAlignment", "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "setTextAlignment", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)V", "getTextAlignment$delegate", "textAlignment", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitLabel extends UIKitControl implements ILabel {
    public static final int $stable = 8;
    private final InterfaceC25623t0<String> _text = C0558f.m1093h("");
    private final InterfaceC25623t0<ILabel.TextAlignment> _textAlignment = C0558f.m1093h(ILabel.TextAlignment.Natural);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$0(UIKitLabel uIKitLabel, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitLabel.Render(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final UIKitLabel uIKitLabel;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1353822081);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            uIKitLabel = this;
        } else {
            uIKitLabel = this;
            uIKitLabel.RenderFrame(null, C1853i.m3073c(67766506, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel.Render.1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i12) {
                    if ((i12 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        UIKitLabelKt.m32716UIKitLabelControlNvy7gAk(UIKitLabel.this, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 262142);
                        UIKitLabel.this.RenderSubViews(interfaceC25604n2, 0);
                    }
                }
            }, c25613qMo31819i), c25613qMo31819i, ((i11 << 6) & 896) | 48, 1);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.u
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitLabel.Render$lambda$0(this.f53626a, i10, (InterfaceC25604n) obj, iIntValue);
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
        C19981l.m26525g(str, "<set-?>");
        this._text.setValue(str);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ILabel
    public void setTextAlignment(ILabel.TextAlignment textAlignment) {
        C19981l.m26525g(textAlignment, "<set-?>");
        this._textAlignment.setValue(textAlignment);
    }
}
