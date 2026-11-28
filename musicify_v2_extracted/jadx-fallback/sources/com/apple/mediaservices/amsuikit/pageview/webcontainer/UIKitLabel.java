package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR+\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t8V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012*\u0004\b\u0013\u0010\u0014R+\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f8V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019*\u0004\b\u001a\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitControl;", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "<init>", "()V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "", "_text", "Lz0/t0;", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "_textAlignment", "<set-?>", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getText$delegate", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;)Ljava/lang/Object;", "text", "getTextAlignment", "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "setTextAlignment", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)V", "getTextAlignment$delegate", "textAlignment", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitLabel extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitControl implements com.apple.mediaservices.amskit.webcontainers.ILabel {
    public static final int $stable = 8;
    private final p506z0.InterfaceC7000t0<java.lang.String> _text;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment> _textAlignment;


    public UIKitLabel() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            z0.C0 r0 = C4.f.h(r0)
            r1._text = r0
            com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r0 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Natural
            z0.C0 r0 = C4.f.h(r0)
            r1._textAlignment = r0
            return
    }

    private static final kotlin.Unit Render$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.Render(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static java.lang.Object getText$delegate(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r0) {
            z0.t0<java.lang.String> r0 = r0._text
            return r0
    }

    private static java.lang.Object getTextAlignment$delegate(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r0) {
            z0.t0<com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment> r0 = r0._textAlignment
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = Render$lambda$0(r0, r1, r2, r3)
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r8, int r9) {
            r7 = this;
            r0 = -1353822081(0xffffffffaf4e507f, float:-1.8764189E-10)
            z0.q r4 = r8.i(r0)
            r8 = r9 & 6
            r0 = 2
            if (r8 != 0) goto L17
            boolean r8 = r4.C(r7)
            if (r8 == 0) goto L14
            r8 = 4
            goto L15
        L14:
            r8 = r0
        L15:
            r8 = r8 | r9
            goto L18
        L17:
            r8 = r9
        L18:
            r1 = r8 & 3
            if (r1 != r0) goto L28
            boolean r0 = r4.j()
            if (r0 != 0) goto L23
            goto L28
        L23:
            r4.I()
            r1 = r7
            goto L41
        L28:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel$Render$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel$Render$1
            r0.<init>(r7)
            r1 = 67766506(0x40a08ea, float:1.6225915E-36)
            r2 = 1
            H0.h r3 = H0.i.c(r1, r2, r0, r4)
            int r8 = r8 << 6
            r8 = r8 & 896(0x380, float:1.256E-42)
            r5 = r8 | 48
            r6 = 1
            r2 = 0
            r1 = r7
            r1.RenderFrame(r2, r3, r4, r5, r6)
        L41:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto L4e
            com.apple.mediaservices.amsuikit.pageview.webcontainer.u r8 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.u
            r8.<init>(r1, r9)
            r7.f85921d = r8
        L4e:
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ILabel
    public java.lang.String getText() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0._text
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ILabel
    public com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment getTextAlignment() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment> r0 = r0._textAlignment
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r0 = (com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ILabel
    public void setText(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<java.lang.String> r1 = r1._text
            r1.setValue(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ILabel
    public void setTextAlignment(com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment> r1 = r1._textAlignment
            r1.setValue(r2)
            return
    }
}
