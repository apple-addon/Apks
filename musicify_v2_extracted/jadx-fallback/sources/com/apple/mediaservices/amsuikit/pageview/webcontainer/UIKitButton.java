package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR+\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0019\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010 \u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010#\u001a\u00020!2\u0006\u0010\f\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R?\u0010.\u001a\f\u0012\u0004\u0012\u00020\u00050'j\u0002`(2\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u00050'j\u0002`(8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u000b\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitControl;", "Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "<init>", "()V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "", "_title", "Lz0/t0;", "<set-?>", "title$delegate", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "buttonStyle$delegate", "getButtonStyle", "()Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "setButtonStyle", "(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;)V", "buttonStyle", "", "enabled$delegate", "getEnabled", "()Z", "setEnabled", "(Z)V", "enabled", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading$delegate", "isLoading", "()Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "setLoading", "(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;)V", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "onClick$delegate", "getOnClick", "()Loi/a;", "setOnClick", "(Loi/a;)V", "onClick", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitButton extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitControl implements com.apple.mediaservices.amskit.webcontainers.IButton {
    public static final int $stable = 8;
    private p506z0.InterfaceC7000t0<java.lang.String> _title;
    private final p506z0.InterfaceC7000t0 buttonStyle$delegate;
    private final p506z0.InterfaceC7000t0 enabled$delegate;
    private final p506z0.InterfaceC7000t0 isLoading$delegate;
    private final p506z0.InterfaceC7000t0 onClick$delegate;
    private final p506z0.InterfaceC7000t0 title$delegate;

    public UIKitButton() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            z0.C0 r0 = C4.f.h(r0)
            r2._title = r0
            r2.title$delegate = r0
            com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$BezeledFilled r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledFilled.INSTANCE
            z0.C0 r0 = C4.f.h(r0)
            r2.buttonStyle$delegate = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.C0 r0 = C4.f.h(r0)
            r2.enabled$delegate = r0
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.NotLoading
            z0.C0 r0 = C4.f.h(r0)
            r2.isLoading$delegate = r0
            Rb.i r0 = new Rb.i
            r1 = 8
            r0.<init>(r1)
            z0.C0 r0 = C4.f.h(r0)
            r2.onClick$delegate = r0
            return
    }

    private static final kotlin.Unit Render$lambda$1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.Render(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit j() {
            kotlin.Unit r0 = onClick_delegate$lambda$0()
            return r0
    }

    public static /* synthetic */ kotlin.Unit k(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = Render$lambda$1(r0, r1, r2, r3)
            return r0
    }

    private static final kotlin.Unit onClick_delegate$lambda$0() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r12, int r13) {
            r11 = this;
            r0 = 294725917(0x1191291d, float:2.2902304E-28)
            z0.q r8 = r12.i(r0)
            r12 = r13 & 6
            r0 = 2
            if (r12 != 0) goto L17
            boolean r12 = r8.C(r11)
            if (r12 == 0) goto L14
            r12 = 4
            goto L15
        L14:
            r12 = r0
        L15:
            r12 = r12 | r13
            goto L18
        L17:
            r12 = r13
        L18:
            r1 = r12 & 3
            if (r1 != r0) goto L28
            boolean r0 = r8.j()
            if (r0 != 0) goto L23
            goto L28
        L23:
            r8.I()
            r1 = r11
            goto L41
        L28:
            boolean r4 = r11.getEnabled()
            com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r5 = r11.getButtonStyle()
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r6 = r11.isLoading()
            oi.a r7 = r11.getOnClick()
            r9 = r12 & 14
            r2 = 0
            r3 = 0
            r10 = 6
            r1 = r11
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L41:
            z0.S0 r11 = r8.a0()
            if (r11 == 0) goto L4f
            com.apple.android.music.library3.librarypin.n r12 = new com.apple.android.music.library3.librarypin.n
            r0 = 1
            r12.<init>(r13, r0, r1)
            r11.f85921d = r12
        L4f:
            return
    }

    public final com.apple.mediaservices.amsuikit.ui.components.ButtonStyle getButtonStyle() {
            r0 = this;
            z0.t0 r0 = r0.buttonStyle$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r0 = (com.apple.mediaservices.amsuikit.ui.components.ButtonStyle) r0
            return r0
    }

    public final boolean getEnabled() {
            r0 = this;
            z0.t0 r0 = r0.enabled$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final p308oi.a<kotlin.Unit> getOnClick() {
            r0 = this;
            z0.t0 r0 = r0.onClick$delegate
            java.lang.Object r0 = r0.getValue()
            oi.a r0 = (p308oi.a) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IButton
    public java.lang.String getTitle() {
            r0 = this;
            z0.t0 r0 = r0.title$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState isLoading() {
            r0 = this;
            z0.t0 r0 = r0.isLoading$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0 = (com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState) r0
            return r0
    }

    public final void setButtonStyle(com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0 r1 = r1.buttonStyle$delegate
            r1.setValue(r2)
            return
    }

    public final void setEnabled(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.enabled$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setLoading(com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0 r1 = r1.isLoading$delegate
            r1.setValue(r2)
            return
    }

    public final void setOnClick(p308oi.a<kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0 r1 = r1.onClick$delegate
            r1.setValue(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IButton
    public void setTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0 r1 = r1.title$delegate
            r1.setValue(r2)
            return
    }
}
