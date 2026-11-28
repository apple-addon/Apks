package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lkotlin/Function0;", "", "content", "WebContainerTheme", "(Loi/p;Lz0/n;I)V", "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "uiStyle", "WebContainerViewTheme", "(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;Lz0/n;I)V", "Lz0/O0;", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;", "LocalOriginalAMSUIKitTheme", "Lz0/O0;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebContainerViewThemeKt {
    private static final p506z0.O0<com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme> LocalOriginalAMSUIKitTheme = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle[] r0 = com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r1 = com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle.Unspecified     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r1 = com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle.Light     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r1 = com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle.Dark     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            Ba.k0 r0 = new Ba.k0
            r1 = 3
            r0.<init>(r1)
            z0.T r1 = new z0.T
            r1.<init>(r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt.LocalOriginalAMSUIKitTheme = r1
            return
    }

    private static final com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme LocalOriginalAMSUIKitTheme$lambda$0() {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "LocalOriginalAMSUIKitTheme not provided"
            r0.<init>(r1)
            throw r0
    }

    public static final void WebContainerTheme(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r4, p506z0.InterfaceC6988n r5, int r6) {
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 836905591(0x31e22a77, float:6.5822934E-9)
            z0.q r5 = r5.i(r0)
            r0 = r6 & 6
            r1 = 2
            if (r0 != 0) goto L1c
            boolean r0 = r5.C(r4)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = r1
        L1a:
            r0 = r0 | r6
            goto L1d
        L1c:
            r0 = r6
        L1d:
            r2 = r0 & 3
            if (r2 != r1) goto L2c
            boolean r1 = r5.j()
            if (r1 != 0) goto L28
            goto L2c
        L28:
            r5.I()
            goto L43
        L2c:
            z0.O0<com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme> r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt.LocalOriginalAMSUIKitTheme
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r2 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r3 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r2 = r2.getColorScheme(r5, r3)
            z0.P0 r1 = r1.b(r2)
            int r0 = r0 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r2 = 8
            r0 = r0 | r2
            p506z0.F.a(r1, r4, r5, r0)
        L43:
            z0.S0 r5 = r5.a0()
            if (r5 == 0) goto L50
            com.apple.mediaservices.amsuikit.pageview.webcontainer.i0 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.i0
            r0.<init>(r6, r4)
            r5.f85921d = r0
        L50:
            return
    }

    private static final kotlin.Unit WebContainerTheme$lambda$1(p308oi.p r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            WebContainerTheme(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final void WebContainerViewTheme(com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r9, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12) {
            java.lang.String r0 = "uiStyle"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -1134934585(0xffffffffbc5a45c7, float:-0.0133223)
            z0.q r5 = r11.i(r0)
            r11 = r12 & 6
            r0 = 2
            if (r11 != 0) goto L25
            int r11 = r9.ordinal()
            boolean r11 = r5.e(r11)
            if (r11 == 0) goto L22
            r11 = 4
            goto L23
        L22:
            r11 = r0
        L23:
            r11 = r11 | r12
            goto L26
        L25:
            r11 = r12
        L26:
            r1 = r12 & 48
            if (r1 != 0) goto L36
            boolean r1 = r5.C(r10)
            if (r1 == 0) goto L33
            r1 = 32
            goto L35
        L33:
            r1 = 16
        L35:
            r11 = r11 | r1
        L36:
            r1 = r11 & 19
            r2 = 18
            if (r1 != r2) goto L47
            boolean r1 = r5.j()
            if (r1 != 0) goto L43
            goto L47
        L43:
            r5.I()
            goto Lac
        L47:
            int[] r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r9.ordinal()
            r1 = r1[r2]
            r8 = 0
            r2 = 1
            r3 = 3
            if (r1 == r2) goto Lba
            r2 = 6
            if (r1 == r0) goto L7f
            if (r1 != r3) goto L77
            r0 = 249575212(0xee0372c, float:5.5273392E-30)
            r5.P(r0)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme$Companion r1 = com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme.Companion
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r0 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r0.getColorScheme(r5, r2)
            long r3 = r0.m458getTintColor0d7_KjU()
            r7 = 0
            r2 = 1
            r6 = 390(0x186, float:5.47E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r1.m461defaultiJQMabo(r2, r3, r5, r6, r7)
            r5.Y(r8)
            goto L9c
        L77:
            r9 = 249562388(0xee00514, float:5.5225153E-30)
            ai.n r9 = J3.A.a(r9, r5, r8)
            throw r9
        L7f:
            r0 = 249568493(0xee01ced, float:5.5248118E-30)
            r5.P(r0)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme$Companion r1 = com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme.Companion
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r0 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r0.getColorScheme(r5, r2)
            long r3 = r0.m458getTintColor0d7_KjU()
            r7 = 0
            r2 = 0
            r6 = 390(0x186, float:5.47E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r1.m461defaultiJQMabo(r2, r3, r5, r6, r7)
            r5.Y(r8)
        L9c:
            z0.O0 r1 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.getLocalAMSUIKitColorScheme()
            z0.P0 r0 = r1.b(r0)
            r11 = r11 & 112(0x70, float:1.57E-43)
            r1 = 8
            r11 = r11 | r1
            p506z0.F.a(r0, r10, r5, r11)
        Lac:
            z0.S0 r11 = r5.a0()
            if (r11 == 0) goto Lda
            com.apple.mediaservices.amsuikit.pageview.webcontainer.h0 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.h0
            r0.<init>(r9, r10, r12)
            r11.f85921d = r0
            return
        Lba:
            r0 = -853453349(0xffffffffcd2155db, float:-1.691724E8)
            r5.P(r0)
            int r11 = r11 >> r3
            r11 = r11 & 14
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r10.invoke(r5, r11)
            r5.Y(r8)
            z0.S0 r11 = r5.a0()
            if (r11 == 0) goto Lda
            com.apple.mediaservices.amsuikit.pageview.webcontainer.g0 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.g0
            r0.<init>(r9, r10, r12)
            r11.f85921d = r0
        Lda:
            return
    }

    private static final kotlin.Unit WebContainerViewTheme$lambda$2(com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r0, p308oi.p r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            WebContainerViewTheme(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit WebContainerViewTheme$lambda$3(com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r0, p308oi.p r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            WebContainerViewTheme(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r0, p308oi.p r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = WebContainerViewTheme$lambda$2(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(p308oi.p r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = WebContainerTheme$lambda$1(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme c() {
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = LocalOriginalAMSUIKitTheme$lambda$0()
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r0, p308oi.p r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = WebContainerViewTheme$lambda$3(r0, r1, r2, r3, r4)
            return r0
    }
}
