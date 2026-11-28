package com.apple.mediaservices.amsuikit.pageview.controls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a%\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\t\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\n\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LS/A;", "", "text", "LK1/h;", "textAlign", "", "UpsellInformationLockupTitle-8iNrtrE", "(LS/A;Ljava/lang/String;ILz0/n;II)V", "UpsellInformationLockupTitle", "UpsellInformationLockupTitlePreview", "(Lz0/n;I)V", "UpsellInformationLockupLongTitlePreview", "", "LONG_TITLE_FONT_SCALE", "F", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UpsellInformationLockupKt {
    private static final float LONG_TITLE_FONT_SCALE = 0.77f;

    private static final void UpsellInformationLockupLongTitlePreview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = -994860186(0xffffffffc4b3a366, float:-1437.1062)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L14
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L14
        L10:
            r9.I()
            goto L28
        L14:
            com.apple.mediaservices.amsuikit.pageview.controls.ComposableSingletons$UpsellInformationLockupKt r12 = com.apple.mediaservices.amsuikit.pageview.controls.ComposableSingletons$UpsellInformationLockupKt.INSTANCE
            oi.p r8 = r12.m373getLambda$1644546006$AMSUIKit_release()
            r6 = 0
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L28:
            z0.S0 r12 = r9.a0()
            if (r12 == 0) goto L36
            com.apple.mediaservices.amsuikit.pageview.controls.j r0 = new com.apple.mediaservices.amsuikit.pageview.controls.j
            r1 = 0
            r0.<init>(r13, r1)
            r12.f85921d = r0
        L36:
            return
    }

    private static final kotlin.Unit UpsellInformationLockupLongTitlePreview$lambda$2(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            UpsellInformationLockupLongTitlePreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    /* JADX INFO: renamed from: UpsellInformationLockupTitle-8iNrtrE, reason: not valid java name */
    public static final void m375UpsellInformationLockupTitle8iNrtrE(S.A r32, java.lang.String r33, int r34, p506z0.InterfaceC6988n r35, int r36, int r37) {
            r0 = r33
            r11 = r36
            java.lang.String r1 = "$this$UpsellInformationLockupTitle"
            r12 = r32
            kotlin.jvm.internal.l.g(r12, r1)
            java.lang.String r1 = "text"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = -1738776939(0xffffffff985c5e95, float:-2.8482085E-24)
            r2 = r35
            z0.q r8 = r2.i(r1)
            r1 = r37 & 1
            if (r1 == 0) goto L20
            r1 = r11 | 48
            goto L32
        L20:
            r1 = r11 & 48
            if (r1 != 0) goto L31
            boolean r1 = r8.O(r0)
            if (r1 == 0) goto L2d
            r1 = 32
            goto L2f
        L2d:
            r1 = 16
        L2f:
            r1 = r1 | r11
            goto L32
        L31:
            r1 = r11
        L32:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L4b
            r2 = r37 & 2
            if (r2 != 0) goto L45
            r2 = r34
            boolean r3 = r8.e(r2)
            if (r3 == 0) goto L47
            r3 = 256(0x100, float:3.59E-43)
            goto L49
        L45:
            r2 = r34
        L47:
            r3 = 128(0x80, float:1.8E-43)
        L49:
            r1 = r1 | r3
            goto L4d
        L4b:
            r2 = r34
        L4d:
            r3 = r1 & 145(0x91, float:2.03E-43)
            r4 = 144(0x90, float:2.02E-43)
            if (r3 != r4) goto L60
            boolean r3 = r8.j()
            if (r3 != 0) goto L5a
            goto L60
        L5a:
            r8.I()
            r3 = r2
            goto Lf3
        L60:
            r8.z0()
            r3 = r11 & 1
            r4 = 3
            if (r3 == 0) goto L7b
            boolean r3 = r8.g0()
            if (r3 == 0) goto L6f
            goto L7b
        L6f:
            r8.I()
            r3 = r37 & 2
            if (r3 == 0) goto L78
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L78:
            r23 = r2
            goto L83
        L7b:
            r3 = r37 & 2
            if (r3 == 0) goto L78
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            r23 = r4
        L83:
            r8.Z()
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 29
            float r3 = (float) r3
            O0.i r3 = S.C2062f1.f(r2, r3)
            E1.M.c(r3, r8)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r3 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r5 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r6 = r3.getTypography(r8, r5)
            z1.X r13 = r6.getTitle1Emph()
            r27 = 0
            r28 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r24 = 0
            r26 = 0
            r29 = 16744447(0xff7fff, float:2.3463968E-38)
            z1.X r6 = p507z1.X.a(r13, r14, r16, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29)
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r7 = S.C2062f1.e(r2, r7)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r3 = r3.getColorScheme(r8, r5)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r3 = r3.getAppleColorScheme()
            long r9 = r3.m498getLabelPrimary0d7_KjU()
            int r1 = r1 >> r4
            r1 = r1 & 14
            r1 = r1 | 28032(0x6d80, float:3.9281E-41)
            r3 = 2
            r5 = 0
            r4 = r2
            r2 = 1061494456(0x3f451eb8, float:0.77)
            r13 = r1
            r1 = r6
            r30 = r9
            r9 = r4
            r4 = r7
            r6 = r30
            r10 = 32
            r30 = r13
            r13 = r9
            r9 = r30
            com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt.m419AutoSizeTextXh_q3k0(r0, r1, r2, r3, r4, r5, r6, r8, r9, r10)
            r0 = 15
            float r0 = (float) r0
            O0.i r0 = S.C2062f1.f(r13, r0)
            E1.M.c(r0, r8)
            r3 = r23
        Lf3:
            z0.S0 r6 = r8.a0()
            if (r6 == 0) goto L106
            com.apple.mediaservices.amsuikit.pageview.controls.i r0 = new com.apple.mediaservices.amsuikit.pageview.controls.i
            r2 = r33
            r5 = r37
            r4 = r11
            r1 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L106:
            return
    }

    private static final void UpsellInformationLockupTitlePreview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = 1740077826(0x67b77b02, float:1.7329243E24)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L14
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L14
        L10:
            r9.I()
            goto L28
        L14:
            com.apple.mediaservices.amsuikit.pageview.controls.ComposableSingletons$UpsellInformationLockupKt r12 = com.apple.mediaservices.amsuikit.pageview.controls.ComposableSingletons$UpsellInformationLockupKt.INSTANCE
            oi.p r8 = r12.m374getLambda$403762746$AMSUIKit_release()
            r6 = 0
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L28:
            z0.S0 r12 = r9.a0()
            if (r12 == 0) goto L36
            com.apple.mediaservices.amsuikit.pageview.controls.k r0 = new com.apple.mediaservices.amsuikit.pageview.controls.k
            r1 = 0
            r0.<init>(r13, r1)
            r12.f85921d = r0
        L36:
            return
    }

    private static final kotlin.Unit UpsellInformationLockupTitlePreview$lambda$1(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            UpsellInformationLockupTitlePreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit UpsellInformationLockupTitle_8iNrtrE$lambda$0(S.A r6, java.lang.String r7, int r8, int r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r9 = r9 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r10
            r3 = r11
            m375UpsellInformationLockupTitle8iNrtrE(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static /* synthetic */ kotlin.Unit a(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = UpsellInformationLockupTitlePreview$lambda$1(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = UpsellInformationLockupLongTitlePreview$lambda$2(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(S.A r0, java.lang.String r1, int r2, int r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = UpsellInformationLockupTitle_8iNrtrE$lambda$0(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }
}
