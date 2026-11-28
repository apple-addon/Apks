package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import Rb.C1880i;
import com.apple.mediaservices.amskit.webcontainers.IButton;
import com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.ui.components.ButtonStyle;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR+\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0019\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010 \u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010#\u001a\u00020!2\u0006\u0010\f\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R?\u0010.\u001a\f\u0012\u0004\u0012\u00020\u00050'j\u0002`(2\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u00050'j\u0002`(8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u000b\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitControl;", "Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "<init>", "()V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "", "_title", "Lz0/t0;", "<set-?>", "title$delegate", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "buttonStyle$delegate", "getButtonStyle", "()Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "setButtonStyle", "(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;)V", "buttonStyle", "", "enabled$delegate", "getEnabled", "()Z", "setEnabled", "(Z)V", "enabled", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading$delegate", "isLoading", "()Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "setLoading", "(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;)V", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "onClick$delegate", "getOnClick", "()Loi/a;", "setOnClick", "(Loi/a;)V", "onClick", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitButton extends UIKitControl implements IButton {
    public static final int $stable = 8;
    private InterfaceC7000t0<String> _title;

    /* JADX INFO: renamed from: buttonStyle$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 buttonStyle;

    /* JADX INFO: renamed from: enabled$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 enabled;

    /* JADX INFO: renamed from: isLoading$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 isLoading;

    /* JADX INFO: renamed from: onClick$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 onClick;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 title;

    public UIKitButton() {
        C0 c0H = C4.f.h("");
        this._title = c0H;
        this.title = c0H;
        this.buttonStyle = C4.f.h(ButtonStyle.BezeledFilled.INSTANCE);
        this.enabled = C4.f.h(Boolean.TRUE);
        this.isLoading = C4.f.h(ButtonLoadingState.NotLoading);
        this.onClick = C4.f.h(new C1880i(8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$1(UIKitButton uIKitButton, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        uIKitButton.Render(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        UIKitButton uIKitButton;
        C6994q c6994qI = interfaceC6988n.i(294725917);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            uIKitButton = this;
        } else {
            uIKitButton = this;
            UIKitButtonKt.UIKitButtonControl(uIKitButton, null, null, getEnabled(), getButtonStyle(), isLoading(), getOnClick(), c6994qI, i11 & 14, 6);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.library3.librarypin.n(i10, 1, uIKitButton);
        }
    }

    public final ButtonStyle getButtonStyle() {
        return (ButtonStyle) this.buttonStyle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getEnabled() {
        return ((Boolean) this.enabled.getValue()).booleanValue();
    }

    public final p308oi.a<Unit> getOnClick() {
        return (p308oi.a) this.onClick.getValue();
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
        kotlin.jvm.internal.l.g(buttonStyle, "<set-?>");
        this.buttonStyle.setValue(buttonStyle);
    }

    public final void setEnabled(boolean z10) {
        this.enabled.setValue(Boolean.valueOf(z10));
    }

    public final void setLoading(ButtonLoadingState buttonLoadingState) {
        kotlin.jvm.internal.l.g(buttonLoadingState, "<set-?>");
        this.isLoading.setValue(buttonLoadingState);
    }

    public final void setOnClick(p308oi.a<Unit> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.onClick.setValue(aVar);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IButton
    public void setTitle(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this.title.setValue(str);
    }
}
