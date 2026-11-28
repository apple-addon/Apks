package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.library3.librarypin.C13016n;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amskit.webcontainers.IButton;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p368Rb.C5063i;
import p803oi.InterfaceC21222a;
import p984z0.C25512C0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR+\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0019\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010 \u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010#\u001a\u00020!2\u0006\u0010\f\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R?\u0010.\u001a\f\u0012\u0004\u0012\u00020\u00050'j\u0002`(2\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u00050'j\u0002`(8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u000b\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitControl;", "Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "<init>", "()V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "", "_title", "Lz0/t0;", "<set-?>", "title$delegate", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "buttonStyle$delegate", "getButtonStyle", "()Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "setButtonStyle", "(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;)V", "buttonStyle", "", "enabled$delegate", "getEnabled", "()Z", "setEnabled", "(Z)V", "enabled", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading$delegate", "isLoading", "()Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "setLoading", "(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;)V", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "onClick$delegate", "getOnClick", "()Loi/a;", "setOnClick", "(Loi/a;)V", "onClick", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitButton extends UIKitControl implements IButton {
    public static final int $stable = 8;
    private InterfaceC25623t0<String> _title;

    /* JADX INFO: renamed from: buttonStyle$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 buttonStyle;

    /* JADX INFO: renamed from: enabled$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 enabled;

    /* JADX INFO: renamed from: isLoading$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 isLoading;

    /* JADX INFO: renamed from: onClick$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 onClick;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 title;

    public UIKitButton() {
        C25512C0 c25512c0M1093h = C0558f.m1093h("");
        this._title = c25512c0M1093h;
        this.title = c25512c0M1093h;
        this.buttonStyle = C0558f.m1093h(ButtonStyle.BezeledFilled.INSTANCE);
        this.enabled = C0558f.m1093h(Boolean.TRUE);
        this.isLoading = C0558f.m1093h(ButtonLoadingState.NotLoading);
        this.onClick = C0558f.m1093h(new C5063i(8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$1(UIKitButton uIKitButton, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitButton.Render(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        UIKitButton uIKitButton;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(294725917);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            uIKitButton = this;
        } else {
            uIKitButton = this;
            UIKitButtonKt.UIKitButtonControl(uIKitButton, null, null, getEnabled(), getButtonStyle(), isLoading(), getOnClick(), c25613qMo31819i, i11 & 14, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C13016n(i10, 1, uIKitButton);
        }
    }

    public final ButtonStyle getButtonStyle() {
        return (ButtonStyle) this.buttonStyle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getEnabled() {
        return ((Boolean) this.enabled.getValue()).booleanValue();
    }

    public final InterfaceC21222a<Unit> getOnClick() {
        return (InterfaceC21222a) this.onClick.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.mediaservices.amskit.webcontainers.IButton
    public String getTitle() {
        return (String) this.title.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ButtonLoadingState isLoading() {
        return (ButtonLoadingState) this.isLoading.getValue();
    }

    public final void setButtonStyle(ButtonStyle buttonStyle) {
        C19981l.m26525g(buttonStyle, "<set-?>");
        this.buttonStyle.setValue(buttonStyle);
    }

    public final void setEnabled(boolean z10) {
        this.enabled.setValue(Boolean.valueOf(z10));
    }

    public final void setLoading(ButtonLoadingState buttonLoadingState) {
        C19981l.m26525g(buttonLoadingState, "<set-?>");
        this.isLoading.setValue(buttonLoadingState);
    }

    public final void setOnClick(InterfaceC21222a<Unit> interfaceC21222a) {
        C19981l.m26525g(interfaceC21222a, "<set-?>");
        this.onClick.setValue(interfaceC21222a);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IButton
    public void setTitle(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.title.setValue(str);
    }
}
