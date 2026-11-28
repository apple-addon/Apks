package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "events", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;", "_bottomLink", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;", "_primaryLabel", "_secondaryLabel", "Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "value", "getBottomLink", "()Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "setBottomLink", "(Lcom/apple/mediaservices/amskit/webcontainers/IButton;)V", "bottomLink", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "getPrimaryLabel", "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "setPrimaryLabel", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel;)V", "primaryLabel", "getSecondaryLabel", "setSecondaryLabel", "secondaryLabel", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitWebCameraReaderInfoView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView implements com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView {
    public static final int $stable = 8;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton> _bottomLink;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel> _primaryLabel;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel> _secondaryLabel;

    public UIKitWebCameraReaderInfoView() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public UIKitWebCameraReaderInfoView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r8) {
            r7 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r8, r0)
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r1 = r7
            r4 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton r7 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton
            r7.<init>()
            z0.C0 r7 = C4.f.h(r7)
            r1._bottomLink = r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r7 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel
            r7.<init>()
            z0.C0 r7 = C4.f.h(r7)
            r1._primaryLabel = r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r7 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel
            r7.<init>()
            z0.C0 r7 = C4.f.h(r7)
            r1._secondaryLabel = r7
            return
    }

    public /* synthetic */ UIKitWebCameraReaderInfoView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r1 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None
        L6:
            r0.<init>(r1)
            return
    }

    private static final kotlin.Unit Render$lambda$2(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebCameraReaderInfoView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.Render(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebCameraReaderInfoView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = Render$lambda$2(r0, r1, r2, r3)
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r36, int r37) {
            r35 = this;
            r0 = r35
            r2 = -793229473(0xffffffffd0b8475f, float:-2.473348E10)
            r3 = r36
            z0.q r10 = r3.i(r2)
            r2 = r37 & 6
            r3 = 2
            if (r2 != 0) goto L1c
            boolean r2 = r10.C(r0)
            if (r2 == 0) goto L18
            r2 = 4
            goto L19
        L18:
            r2 = r3
        L19:
            r2 = r37 | r2
            goto L1e
        L1c:
            r2 = r37
        L1e:
            r4 = r2 & 3
            if (r4 != r3) goto L2e
            boolean r4 = r10.j()
            if (r4 != 0) goto L29
            goto L2e
        L29:
            r10.I()
            goto L1d1
        L2e:
            r2 = r2 & 14
            r0.TrackLifecycle(r10, r2)
            O0.i$a r2 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.d(r2, r4)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r6 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r7 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r8 = r6.getColorScheme(r10, r7)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r8 = r8.getAppleColorScheme()
            long r8 = r8.m503getSystemBackgroundPrimary0d7_KjU()
            V0.a0$a r11 = V0.a0.f23213a
            O0.i r5 = K.C1565w.b(r5, r8, r11)
            r8 = 16
            float r8 = (float) r8
            r9 = 0
            O0.i r3 = S.O0.h(r5, r8, r9, r3)
            O0.e r5 = O0.c.a.f14339a
            r9 = 0
            m1.a0 r5 = S.C2076l.d(r5, r9)
            long r11 = r10.f86140T
            int r9 = java.lang.Long.hashCode(r11)
            z0.J0 r11 = r10.T()
            O0.i r3 = O0.h.c(r3, r10)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r13 = r10.f86139S
            if (r13 == 0) goto L7f
            r10.H(r12)
            goto L82
        L7f:
            r10.r()
        L82:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r13, r10)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r5, r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r9, r11)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r9)
            o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r14, r10)
            O0.i r15 = S.C2062f1.e(r2, r4)
            r3 = 25
            float r3 = (float) r3
            r18 = 0
            r19 = 0
            r16 = 0
            r20 = 13
            r17 = r3
            O0.i r3 = S.O0.j(r15, r16, r17, r18, r19, r20)
            O0.e$a r4 = O0.c.a.f14351n
            S.e$l r15 = S.C2057e.f18733c
            r7 = 48
            S.z r4 = S.C2099x.a(r15, r4, r10, r7)
            r15 = r8
            long r7 = r10.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r10.T()
            O0.i r3 = O0.h.c(r3, r10)
            r10.G()
            r16 = r15
            boolean r15 = r10.f86139S
            if (r15 == 0) goto Lda
            r10.H(r12)
            goto Ldd
        Lda:
            r10.r()
        Ldd:
            p506z0.H1.c(r4, r13, r10)
            p506z0.H1.c(r8, r5, r10)
            J3.C1366x.f(r7, r10, r11, r10, r9)
            p506z0.H1.c(r3, r14, r10)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel> r3 = r0._primaryLabel
            java.lang.Object r3 = r3.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel) r3
            r4 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r5 = r6.getTypography(r10, r4)
            z1.X r24 = r5.getLargeTitle()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r5 = r6.getColorScheme(r10, r4)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r5 = r5.getAppleColorScheme()
            long r7 = r5.m498getLabelPrimary0d7_KjU()
            K1.h r5 = new K1.h
            r9 = 3
            r5.<init>(r9)
            r23 = 0
            r26 = 0
            r11 = r4
            r4 = 0
            r15 = r16
            r16 = r5
            r33 = r7
            r8 = r6
            r5 = r33
            r7 = 0
            r12 = r8
            r13 = r9
            r8 = 0
            r25 = r10
            r10 = 0
            r14 = r11
            r11 = 0
            r17 = r12
            r12 = 0
            r19 = r13
            r18 = r14
            r13 = 0
            r20 = r15
            r15 = 0
            r21 = r17
            r22 = r18
            r17 = 0
            r27 = r19
            r19 = 2
            r28 = r20
            r20 = 0
            r29 = r21
            r21 = 1
            r30 = r22
            r22 = 0
            r31 = r27
            r27 = 24960(0x6180, float:3.4976E-41)
            r32 = r28
            r28 = 109562(0x1abfa, float:1.53529E-40)
            r1 = r32
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabelKt.m411UIKitLabelControlNvy7gAk(r3, r4, r5, r7, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r10 = r25
            O0.i r1 = S.C2062f1.f(r2, r1)
            E1.M.c(r1, r10)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel> r1 = r0._secondaryLabel
            java.lang.Object r1 = r1.getValue()
            r3 = r1
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel) r3
            r8 = r29
            r14 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r1 = r8.getTypography(r10, r14)
            z1.X r24 = r1.getBody()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r1 = r8.getColorScheme(r10, r14)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r1 = r1.getAppleColorScheme()
            long r5 = r1.m498getLabelPrimary0d7_KjU()
            K1.h r1 = new K1.h
            r13 = 3
            r1.<init>(r13)
            r23 = 0
            r26 = 0
            r4 = 0
            r7 = 0
            r8 = 0
            r25 = r10
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r27 = 0
            r28 = 130042(0x1fbfa, float:1.82228E-40)
            r16 = r1
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabelKt.m411UIKitLabelControlNvy7gAk(r3, r4, r5, r7, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r10 = r25
            r1 = 1
            r10.Y(r1)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton> r2 = r0._bottomLink
            java.lang.Object r2 = r2.getValue()
            r3 = r2
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton) r3
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton> r2 = r0._bottomLink
            java.lang.Object r2 = r2.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton) r2
            oi.a r9 = r2.getOnClick()
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r11 = 0
            r12 = 62
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r10.Y(r1)
        L1d1:
            z0.S0 r1 = r10.a0()
            if (r1 == 0) goto L1e0
            com.apple.mediaservices.amsuikit.pageview.webcontainer.Z r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.Z
            r3 = r37
            r2.<init>(r0, r3)
            r1.f85921d = r2
        L1e0:
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public com.apple.mediaservices.amskit.webcontainers.IButton getBottomLink() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton> r0 = r0._bottomLink
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.webcontainers.IButton r0 = (com.apple.mediaservices.amskit.webcontainers.IButton) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public com.apple.mediaservices.amskit.webcontainers.ILabel getPrimaryLabel() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel> r0 = r0._primaryLabel
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.webcontainers.ILabel r0 = (com.apple.mediaservices.amskit.webcontainers.ILabel) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public com.apple.mediaservices.amskit.webcontainers.ILabel getSecondaryLabel() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel> r0 = r0._secondaryLabel
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.webcontainers.ILabel r0 = (com.apple.mediaservices.amskit.webcontainers.ILabel) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public void setBottomLink(com.apple.mediaservices.amskit.webcontainers.IButton r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton
            if (r0 == 0) goto Lf
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton> r1 = r1._bottomLink
            r1.setValue(r2)
            return
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Failed requirement."
            r1.<init>(r2)
            throw r1
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public void setPrimaryLabel(com.apple.mediaservices.amskit.webcontainers.ILabel r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel
            if (r0 == 0) goto Lf
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel> r1 = r1._primaryLabel
            r1.setValue(r2)
            return
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Failed requirement."
            r1.<init>(r2)
            throw r1
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public void setSecondaryLabel(com.apple.mediaservices.amskit.webcontainers.ILabel r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel
            if (r0 == 0) goto Lf
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel> r1 = r1._secondaryLabel
            r1.setValue(r2)
            return
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Failed requirement."
            r1.<init>(r2)
            throw r1
    }
}
