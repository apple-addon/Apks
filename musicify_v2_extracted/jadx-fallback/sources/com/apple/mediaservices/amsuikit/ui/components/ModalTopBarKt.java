package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a;\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0015\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LV0/y;", "tint", "Lkotlin/Function0;", "", "onDismissRequest", "ModalTopBar-3J-VO9M", "(JLoi/a;Lz0/n;II)V", "ModalTopBar", "LO0/i;", "modifier", "color", "LO1/f;", "padding", "content", "ModalTopBarButtonSurface-BazWgJc", "(LO0/i;JFLoi/p;Lz0/n;II)V", "ModalTopBarButtonSurface", "onClick", "CloseButton-3IgeMak", "(LO0/i;JLoi/a;Lz0/n;II)V", "CloseButton", "TopBarPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModalTopBarKt {
    /* JADX INFO: renamed from: CloseButton-3IgeMak, reason: not valid java name */
    private static final void m425CloseButton3IgeMak(O0.i r14, long r15, p308oi.a<kotlin.Unit> r17, p506z0.InterfaceC6988n r18, int r19, int r20) {
            r4 = r17
            r5 = r19
            r0 = 320372385(0x13187ea1, float:1.924753E-27)
            r1 = r18
            z0.q r11 = r1.i(r0)
            r0 = r20 & 1
            if (r0 == 0) goto L14
            r1 = r5 | 6
            goto L24
        L14:
            r1 = r5 & 6
            if (r1 != 0) goto L23
            boolean r1 = r11.O(r14)
            if (r1 == 0) goto L20
            r1 = 4
            goto L21
        L20:
            r1 = 2
        L21:
            r1 = r1 | r5
            goto L24
        L23:
            r1 = r5
        L24:
            r2 = r5 & 48
            if (r2 != 0) goto L3b
            r2 = r20 & 2
            if (r2 != 0) goto L36
            r2 = r15
            boolean r6 = r11.f(r2)
            if (r6 == 0) goto L37
            r6 = 32
            goto L39
        L36:
            r2 = r15
        L37:
            r6 = 16
        L39:
            r1 = r1 | r6
            goto L3c
        L3b:
            r2 = r15
        L3c:
            r6 = r20 & 4
            if (r6 == 0) goto L43
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L53
        L43:
            r6 = r5 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L53
            boolean r6 = r11.C(r4)
            if (r6 == 0) goto L50
            r6 = 256(0x100, float:3.59E-43)
            goto L52
        L50:
            r6 = 128(0x80, float:1.8E-43)
        L52:
            r1 = r1 | r6
        L53:
            r1 = r1 & 147(0x93, float:2.06E-43)
            r6 = 146(0x92, float:2.05E-43)
            if (r1 != r6) goto L65
            boolean r1 = r11.j()
            if (r1 != 0) goto L60
            goto L65
        L60:
            r11.I()
        L63:
            r1 = r14
            goto Lb3
        L65:
            r11.z0()
            r1 = r5 & 1
            if (r1 == 0) goto L77
            boolean r1 = r11.g0()
            if (r1 == 0) goto L73
            goto L77
        L73:
            r11.I()
            goto L8f
        L77:
            if (r0 == 0) goto L7b
            O0.i$a r14 = O0.i.a.f14365a
        L7b:
            r0 = r20 & 2
            if (r0 == 0) goto L8f
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r0 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r1 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = r0.getColorScheme(r11, r1)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r0 = r0.getAppleColorScheme()
            long r0 = r0.m494getFillPrimary0d7_KjU()
            r2 = r0
        L8f:
            r11.Z()
            com.apple.mediaservices.amsuikit.ui.components.ModalTopButtonStyle r0 = com.apple.mediaservices.amsuikit.ui.components.ModalTopButtonStyle.INSTANCE
            float r0 = r0.m430getPlatterSizeD9Ej5fM()
            O0.i r6 = S.C2062f1.n(r14, r0)
            com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$CloseButton$1 r0 = new com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$CloseButton$1
            r0.<init>(r4, r2)
            r1 = 710791937(0x2a5dd301, float:1.970195E-13)
            r7 = 1
            H0.h r10 = H0.i.c(r1, r7, r0, r11)
            r7 = 0
            r9 = 0
            r12 = 3072(0xc00, float:4.305E-42)
            r13 = 6
            m427ModalTopBarButtonSurfaceBazWgJc(r6, r7, r9, r10, r11, r12, r13)
            goto L63
        Lb3:
            z0.S0 r14 = r11.a0()
            if (r14 == 0) goto Lc2
            com.apple.mediaservices.amsuikit.ui.components.F r0 = new com.apple.mediaservices.amsuikit.ui.components.F
            r6 = r20
            r0.<init>(r1, r2, r4, r5, r6)
            r14.f85921d = r0
        Lc2:
            return
    }

    private static final kotlin.Unit CloseButton_3IgeMak$lambda$3(O0.i r7, long r8, p308oi.a r10, int r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r11 = r11 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r11)
            r0 = r7
            r1 = r8
            r3 = r10
            r6 = r12
            r4 = r13
            m425CloseButton3IgeMak(r0, r1, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    /* JADX INFO: renamed from: ModalTopBar-3J-VO9M, reason: not valid java name */
    public static final void m426ModalTopBar3JVO9M(long r8, p308oi.a<kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12, int r13) {
            java.lang.String r0 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -1990148225(0xffffffff8960bf7f, float:-2.705306E-33)
            z0.q r5 = r11.i(r0)
            r11 = r12 & 6
            if (r11 != 0) goto L1f
            r11 = r13 & 1
            if (r11 != 0) goto L1c
            boolean r11 = r5.f(r8)
            if (r11 == 0) goto L1c
            r11 = 4
            goto L1d
        L1c:
            r11 = 2
        L1d:
            r11 = r11 | r12
            goto L20
        L1f:
            r11 = r12
        L20:
            r0 = r13 & 2
            if (r0 == 0) goto L27
            r11 = r11 | 48
            goto L37
        L27:
            r0 = r12 & 48
            if (r0 != 0) goto L37
            boolean r0 = r5.C(r10)
            if (r0 == 0) goto L34
            r0 = 32
            goto L36
        L34:
            r0 = 16
        L36:
            r11 = r11 | r0
        L37:
            r0 = r11 & 19
            r1 = 18
            if (r0 != r1) goto L4b
            boolean r0 = r5.j()
            if (r0 != 0) goto L44
            goto L4b
        L44:
            r5.I()
            r11 = r10
            r9 = r8
            goto Ld9
        L4b:
            r5.z0()
            r0 = r12 & 1
            if (r0 == 0) goto L64
            boolean r0 = r5.g0()
            if (r0 == 0) goto L59
            goto L64
        L59:
            r5.I()
            r0 = r13 & 1
            if (r0 == 0) goto L62
        L60:
            r11 = r11 & (-15)
        L62:
            r2 = r8
            goto L74
        L64:
            r0 = r13 & 1
            if (r0 == 0) goto L62
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r8 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r9 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r8 = r8.getColorScheme(r5, r9)
            long r8 = r8.m458getTintColor0d7_KjU()
            goto L60
        L74:
            r5.Z()
            O0.e$a r8 = O0.c.a.f14352o
            O0.i$a r9 = O0.i.a.f14365a
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r9 = S.C2062f1.e(r9, r0)
            S.e$l r0 = S.C2057e.f18733c
            r1 = 48
            S.z r8 = S.C2099x.a(r0, r8, r5, r1)
            long r0 = r5.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r5.T()
            O0.i r9 = O0.h.c(r9, r5)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            boolean r6 = r5.f86139S
            if (r6 == 0) goto La9
            r5.H(r4)
            goto Lac
        La9:
            r5.r()
        Lac:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r4, r5)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r8, r5)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r8, r0)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r8, r5)
            int r8 = r11 << 3
            r6 = r8 & 1008(0x3f0, float:1.413E-42)
            r7 = 1
            r1 = 0
            r4 = r10
            m425CloseButton3IgeMak(r1, r2, r4, r5, r6, r7)
            r11 = r4
            r8 = 1
            r5.Y(r8)
            r9 = r2
        Ld9:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto Le6
            com.apple.mediaservices.amsuikit.ui.components.E r8 = new com.apple.mediaservices.amsuikit.ui.components.E
            r8.<init>(r9, r11, r12, r13)
            r0.f85921d = r8
        Le6:
            return
    }

    /* JADX INFO: renamed from: ModalTopBarButtonSurface-BazWgJc, reason: not valid java name */
    public static final void m427ModalTopBarButtonSurfaceBazWgJc(O0.i r20, long r21, float r23, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r24, p506z0.InterfaceC6988n r25, int r26, int r27) {
            r5 = r24
            r6 = r26
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = -1229503718(0xffffffffb6b7431a, float:-5.4616366E-6)
            r1 = r25
            z0.q r0 = r1.i(r0)
            r1 = r27 & 1
            if (r1 == 0) goto L1c
            r2 = r6 | 6
            r3 = r2
            r2 = r20
            goto L30
        L1c:
            r2 = r6 & 6
            if (r2 != 0) goto L2d
            r2 = r20
            boolean r3 = r0.O(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r6
            goto L30
        L2d:
            r2 = r20
            r3 = r6
        L30:
            r4 = r6 & 48
            if (r4 != 0) goto L47
            r4 = r27 & 2
            r7 = r21
            if (r4 != 0) goto L43
            boolean r4 = r0.f(r7)
            if (r4 == 0) goto L43
            r4 = 32
            goto L45
        L43:
            r4 = 16
        L45:
            r3 = r3 | r4
            goto L49
        L47:
            r7 = r21
        L49:
            r4 = r27 & 4
            if (r4 == 0) goto L52
            r3 = r3 | 384(0x180, float:5.38E-43)
        L4f:
            r9 = r23
            goto L64
        L52:
            r9 = r6 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L4f
            r9 = r23
            boolean r10 = r0.d(r9)
            if (r10 == 0) goto L61
            r10 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r10 = 128(0x80, float:1.8E-43)
        L63:
            r3 = r3 | r10
        L64:
            r10 = r27 & 8
            if (r10 == 0) goto L6b
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7b
        L6b:
            r10 = r6 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L7b
            boolean r10 = r0.C(r5)
            if (r10 == 0) goto L78
            r10 = 2048(0x800, float:2.87E-42)
            goto L7a
        L78:
            r10 = 1024(0x400, float:1.435E-42)
        L7a:
            r3 = r3 | r10
        L7b:
            r10 = r3 & 1171(0x493, float:1.641E-42)
            r11 = 1170(0x492, float:1.64E-42)
            if (r10 != r11) goto L92
            boolean r10 = r0.j()
            if (r10 != 0) goto L88
            goto L92
        L88:
            r0.I()
            r17 = r0
            r1 = r2
            r2 = r7
            r4 = r9
            goto L104
        L92:
            r0.z0()
            r10 = r6 & 1
            O0.i$a r11 = O0.i.a.f14365a
            if (r10 == 0) goto Lae
            boolean r10 = r0.g0()
            if (r10 == 0) goto La2
            goto Lae
        La2:
            r0.I()
            r1 = r27 & 2
            if (r1 == 0) goto Lab
            r3 = r3 & (-113(0xffffffffffffff8f, float:NaN))
        Lab:
            r1 = r9
        Lac:
            r9 = r7
            goto Lcf
        Lae:
            if (r1 == 0) goto Lb1
            r2 = r11
        Lb1:
            r1 = r27 & 2
            if (r1 == 0) goto Lc6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r1 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r7 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r1 = r1.getColorScheme(r0, r7)
            com.apple.mediaservices.amsuikit.ui.theme.MaterialFallbackColorScheme r1 = r1.getMaterialFallbackColorScheme()
            long r7 = r1.m535getUltraThin0d7_KjU()
            r3 = r3 & (-113(0xffffffffffffff8f, float:NaN))
        Lc6:
            if (r4 == 0) goto Lab
            com.apple.mediaservices.amsuikit.ui.components.ModalTopButtonStyle r1 = com.apple.mediaservices.amsuikit.ui.components.ModalTopButtonStyle.INSTANCE
            float r1 = r1.m428getIconPaddingD9Ej5fM()
            goto Lac
        Lcf:
            r0.Z()
            O0.i r4 = S.O0.f(r11, r1)
            a0.g r8 = p003a0.h.f28635a
            O0.i r4 = Kf.f.f(r4, r8)
            O0.i r7 = r4.d1(r2)
            com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$ModalTopBarButtonSurface$1 r4 = new com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$ModalTopBarButtonSurface$1
            r4.<init>(r5)
            r11 = -1823378209(0xffffffff935174df, float:-2.643713E-27)
            r12 = 1
            H0.h r16 = H0.i.c(r11, r12, r4, r0)
            int r3 = r3 << 3
            r3 = r3 & 896(0x380, float:1.256E-42)
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r18 = r3 | r4
            r14 = 0
            r15 = 0
            r11 = 0
            r13 = 0
            r19 = 120(0x78, float:1.68E-43)
            r17 = r0
            p446w0.C6455m5.a(r7, r8, r9, r11, r13, r14, r15, r16, r17, r18, r19)
            r4 = r1
            r1 = r2
            r2 = r9
        L104:
            z0.S0 r8 = r17.a0()
            if (r8 == 0) goto L113
            com.apple.mediaservices.amsuikit.ui.components.D r0 = new com.apple.mediaservices.amsuikit.ui.components.D
            r7 = r27
            r0.<init>(r1, r2, r4, r5, r6, r7)
            r8.f85921d = r0
        L113:
            return
    }

    private static final kotlin.Unit ModalTopBarButtonSurface_BazWgJc$lambda$2(O0.i r8, long r9, float r11, p308oi.p r12, int r13, int r14, p506z0.InterfaceC6988n r15, int r16) {
            r13 = r13 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r13)
            r0 = r8
            r1 = r9
            r3 = r11
            r4 = r12
            r7 = r14
            r5 = r15
            m427ModalTopBarButtonSurfaceBazWgJc(r0, r1, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private static final kotlin.Unit ModalTopBar_3J_VO9M$lambda$1(long r6, p308oi.a r8, int r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r9 = r9 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r9)
            r0 = r6
            r2 = r8
            r5 = r10
            r3 = r11
            m426ModalTopBar3JVO9M(r0, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static final void TopBarPreview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = -1726621017(0xffffffff9915daa7, float:-7.747276E-24)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L14
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L14
        L10:
            r9.I()
            goto L28
        L14:
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$ModalTopBarKt r12 = com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$ModalTopBarKt.INSTANCE
            oi.p r8 = r12.m424getLambda$1700862869$AMSUIKit_release()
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
            com.apple.mediaservices.amsuikit.pageview.sheets.K r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.K
            r1 = 1
            r0.<init>(r13, r1)
            r12.f85921d = r0
        L36:
            return
    }

    private static final kotlin.Unit TopBarPreview$lambda$4(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            TopBarPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(long r0, p308oi.a r2, int r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = ModalTopBar_3J_VO9M$lambda$1(r0, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(O0.i r0, long r1, p308oi.a r3, int r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = CloseButton_3IgeMak$lambda$3(r0, r1, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = TopBarPreview$lambda$4(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(O0.i r0, long r1, float r3, p308oi.p r4, int r5, int r6, p506z0.InterfaceC6988n r7, int r8) {
            kotlin.Unit r0 = ModalTopBarButtonSurface_BazWgJc$lambda$2(r0, r1, r3, r4, r5, r6, r7, r8)
            return r0
    }
}
