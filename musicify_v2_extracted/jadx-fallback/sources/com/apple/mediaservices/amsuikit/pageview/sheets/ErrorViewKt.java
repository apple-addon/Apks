package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a5\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "message", "Lkotlin/Function0;", "", "onDismiss", "onRetry", "ErrorView", "(Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V", "buttonLabel", "LO0/i;", "modifier", "onClick", "ErrorViewContents", "(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;Lz0/n;II)V", "Preview", "(Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ErrorViewKt {
    public static final void ErrorView(java.lang.String r10, p308oi.a<kotlin.Unit> r11, p308oi.a<kotlin.Unit> r12, p506z0.InterfaceC6988n r13, int r14) {
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "onDismiss"
            kotlin.jvm.internal.l.g(r11, r0)
            r0 = 1121820777(0x42dda069, float:110.8133)
            z0.q r4 = r13.i(r0)
            r13 = r14 & 6
            if (r13 != 0) goto L20
            boolean r13 = r4.O(r10)
            if (r13 == 0) goto L1d
            r13 = 4
            goto L1e
        L1d:
            r13 = 2
        L1e:
            r13 = r13 | r14
            goto L21
        L20:
            r13 = r14
        L21:
            r0 = r14 & 48
            r8 = 32
            if (r0 != 0) goto L32
            boolean r0 = r4.C(r11)
            if (r0 == 0) goto L2f
            r0 = r8
            goto L31
        L2f:
            r0 = 16
        L31:
            r13 = r13 | r0
        L32:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L42
            boolean r0 = r4.C(r12)
            if (r0 == 0) goto L3f
            r0 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r0 = 128(0x80, float:1.8E-43)
        L41:
            r13 = r13 | r0
        L42:
            r0 = r13 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L55
            boolean r0 = r4.j()
            if (r0 != 0) goto L4f
            goto L55
        L4f:
            r4.I()
            r5 = r4
            goto L10c
        L55:
            O0.i$a r0 = O0.i.a.f14365a
            r9 = 0
            if (r12 != 0) goto L74
            r1 = 1022440204(0x3cf1330c, float:0.029443286)
            r4.P(r1)
            int r1 = com.apple.applemediaservices.amsuikit.R.string.dialog_ok
            java.lang.String r1 = O1.q.s(r4, r1)
            java.lang.String r2 = "ok-button"
            O0.i r2 = p312p1.C5651c1.a(r0, r2)
            r4.Y(r9)
            r5 = r4
            r4 = r11
        L71:
            r3 = r2
            r2 = r1
            goto L8c
        L74:
            r1 = 1022586307(0x3cf36dc3, float:0.029715424)
            r4.P(r1)
            int r1 = com.apple.applemediaservices.amsuikit.R.string.retry_button_text
            java.lang.String r1 = O1.q.s(r4, r1)
            java.lang.String r2 = "retry-button"
            O0.i r2 = p312p1.C5651c1.a(r0, r2)
            r4.Y(r9)
            r5 = r4
            r4 = r12
            goto L71
        L8c:
            r6 = r13 & 14
            r7 = 0
            r1 = r10
            ErrorViewContents(r1, r2, r3, r4, r5, r6, r7)
            O0.e r1 = O0.c.a.f14339a
            m1.a0 r1 = S.C2076l.d(r1, r9)
            long r2 = r5.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r5.T()
            O0.i r0 = O0.h.c(r0, r5)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            boolean r6 = r5.f86139S
            if (r6 == 0) goto Lb9
            r5.H(r4)
            goto Lbc
        Lb9:
            r5.r()
        Lbc:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r4, r5)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r5)
            r0 = 5004770(0x4c5de2, float:7.013177E-39)
            r5.P(r0)
            r13 = r13 & 112(0x70, float:1.57E-43)
            r0 = 1
            if (r13 != r8) goto Le6
            r13 = r0
            goto Le7
        Le6:
            r13 = r9
        Le7:
            java.lang.Object r1 = r5.A()
            if (r13 != 0) goto Lf1
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r13) goto Lfa
        Lf1:
            cb.B0 r1 = new cb.B0
            r13 = 1
            r1.<init>(r13, r11)
            r5.t(r1)
        Lfa:
            r3 = r1
            oi.a r3 = (p308oi.a) r3
            r5.Y(r9)
            r6 = 1
            r1 = 0
            r4 = r5
            r5 = 0
            com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt.m426ModalTopBar3JVO9M(r1, r3, r4, r5, r6)
            r5 = r4
            r5.Y(r0)
        L10c:
            z0.S0 r13 = r5.a0()
            if (r13 == 0) goto L119
            com.apple.mediaservices.amsuikit.pageview.sheets.h r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.h
            r0.<init>(r10, r11, r12, r14)
            r13.f85921d = r0
        L119:
            return
    }

    private static final kotlin.Unit ErrorView$lambda$2$lambda$1$lambda$0(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit ErrorView$lambda$3(java.lang.String r0, p308oi.a r1, p308oi.a r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            ErrorView(r0, r1, r2, r4, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final void ErrorViewContents(java.lang.String r34, java.lang.String r35, O0.i r36, p308oi.a<kotlin.Unit> r37, p506z0.InterfaceC6988n r38, int r39, int r40) {
            r0 = r34
            r1 = r35
            r2 = r37
            r3 = r39
            java.lang.String r4 = "message"
            kotlin.jvm.internal.l.g(r0, r4)
            java.lang.String r4 = "buttonLabel"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "onClick"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = 1292028745(0x4d02cb49, float:1.3714754E8)
            r5 = r38
            z0.q r7 = r5.i(r4)
            r4 = r40 & 1
            if (r4 == 0) goto L27
            r4 = r3 | 6
            goto L37
        L27:
            r4 = r3 & 6
            if (r4 != 0) goto L36
            boolean r4 = r7.O(r0)
            if (r4 == 0) goto L33
            r4 = 4
            goto L34
        L33:
            r4 = 2
        L34:
            r4 = r4 | r3
            goto L37
        L36:
            r4 = r3
        L37:
            r5 = r40 & 2
            r6 = 16
            if (r5 == 0) goto L40
            r4 = r4 | 48
            goto L4f
        L40:
            r5 = r3 & 48
            if (r5 != 0) goto L4f
            boolean r5 = r7.O(r1)
            if (r5 == 0) goto L4d
            r5 = 32
            goto L4e
        L4d:
            r5 = r6
        L4e:
            r4 = r4 | r5
        L4f:
            r5 = r40 & 4
            if (r5 == 0) goto L58
            r4 = r4 | 384(0x180, float:5.38E-43)
        L55:
            r8 = r36
            goto L6a
        L58:
            r8 = r3 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L55
            r8 = r36
            boolean r9 = r7.O(r8)
            if (r9 == 0) goto L67
            r9 = 256(0x100, float:3.59E-43)
            goto L69
        L67:
            r9 = 128(0x80, float:1.8E-43)
        L69:
            r4 = r4 | r9
        L6a:
            r9 = r40 & 8
            r10 = 2048(0x800, float:2.87E-42)
            if (r9 == 0) goto L73
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L82
        L73:
            r9 = r3 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L82
            boolean r9 = r7.C(r2)
            if (r9 == 0) goto L7f
            r9 = r10
            goto L81
        L7f:
            r9 = 1024(0x400, float:1.435E-42)
        L81:
            r4 = r4 | r9
        L82:
            r9 = r4 & 1171(0x493, float:1.641E-42)
            r11 = 1170(0x492, float:1.64E-42)
            if (r9 != r11) goto L96
            boolean r9 = r7.j()
            if (r9 != 0) goto L8f
            goto L96
        L8f:
            r7.I()
            r12 = r2
            r3 = r8
            goto L1c2
        L96:
            O0.i$a r9 = O0.i.a.f14365a
            if (r5 == 0) goto L9b
            r8 = r9
        L9b:
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.d(r9, r5)
            float r6 = (float) r6
            r12 = 85
            float r12 = (float) r12
            r13 = 25
            float r13 = (float) r13
            O0.i r6 = S.O0.i(r11, r6, r12, r6, r13)
            S.e$c r11 = S.C2057e.f18735e
            O0.e$a r12 = O0.c.a.f14351n
            r13 = 54
            S.z r11 = S.C2099x.a(r11, r12, r7, r13)
            long r12 = r7.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r7.T()
            O0.i r6 = O0.h.c(r6, r7)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r15 = r7.f86139S
            if (r15 == 0) goto Ld6
            r7.H(r14)
            goto Ld9
        Ld6:
            r7.r()
        Ld9:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r11, r14, r7)
            o1.g$a$e r11 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r11, r7)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r11, r12)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r11)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r11, r7)
            java.lang.String r6 = "error-view-message"
            O0.i r6 = p312p1.C5651c1.a(r9, r6)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r11 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r12 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r13 = r11.getColorScheme(r7, r12)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r13 = r13.getAppleColorScheme()
            long r13 = r13.m498getLabelPrimary0d7_KjU()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r11 = r11.getTypography(r7, r12)
            z1.X r20 = r11.getTitle1Emph()
            K1.h r12 = new K1.h
            r11 = 3
            r12.<init>(r11)
            r15 = r4 & 14
            r22 = r15 | 48
            r18 = 0
            r19 = 0
            r15 = r4
            r16 = r5
            r4 = 0
            r1 = r6
            r6 = 0
            r21 = r7
            r7 = 0
            r17 = r8
            r8 = 0
            r24 = r9
            r23 = r10
            r9 = 0
            r25 = r11
            r11 = 0
            r2 = r13
            r13 = 0
            r26 = r15
            r15 = 0
            r27 = r16
            r16 = 0
            r28 = r17
            r17 = 0
            r29 = r23
            r23 = 0
            r30 = r24
            r24 = 130040(0x1fbf8, float:1.82225E-40)
            r31 = r26
            r33 = r28
            r32 = r30
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r7 = r21
            r0 = 1065353216(0x3f800000, float:1.0)
            double r1 = (double) r0
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L163
            goto L168
        L163:
            java.lang.String r1 = "invalid weight; must be greater than zero"
            T.a.a(r1)
        L168:
            S.x0 r1 = new S.x0
            r10 = 1
            r1.<init>(r0, r10)
            E1.M.c(r1, r7)
            r1 = r32
            O0.i r0 = S.C2062f1.e(r1, r0)
            r11 = r33
            O0.i r1 = r0.d1(r11)
            r0 = 5004770(0x4c5de2, float:7.013177E-39)
            r7.P(r0)
            r15 = r31
            r0 = r15 & 7168(0x1c00, float:1.0045E-41)
            r2 = 0
            r3 = 2048(0x800, float:2.87E-42)
            if (r0 != r3) goto L18e
            r0 = r10
            goto L18f
        L18e:
            r0 = r2
        L18f:
            java.lang.Object r3 = r7.A()
            if (r0 != 0) goto L19d
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r0) goto L19a
            goto L19d
        L19a:
            r12 = r37
            goto L1a9
        L19d:
            N5.B r3 = new N5.B
            r0 = 9
            r12 = r37
            r3.<init>(r12, r0)
            r7.t(r3)
        L1a9:
            r6 = r3
            oi.a r6 = (p308oi.a) r6
            r7.Y(r2)
            int r0 = r15 >> 3
            r8 = r0 & 14
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r9 = 60
            r0 = r35
            com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r7.Y(r10)
            r3 = r11
        L1c2:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L1d8
            com.apple.mediaservices.amsuikit.pageview.sheets.g r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.g
            r1 = r34
            r2 = r35
            r5 = r39
            r6 = r40
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L1d8:
            return
    }

    private static final kotlin.Unit ErrorViewContents$lambda$6$lambda$5$lambda$4(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit ErrorViewContents$lambda$7(java.lang.String r7, java.lang.String r8, O0.i r9, p308oi.a r10, int r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r11 = r11 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r11)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r12
            r4 = r13
            ErrorViewContents(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    private static final void Preview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = -1458513979(0xffffffffa910d7c5, float:-3.2161573E-14)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L14
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L14
        L10:
            r9.I()
            goto L28
        L14:
            com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ErrorViewKt r12 = com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ErrorViewKt.INSTANCE
            oi.p r8 = r12.m376getLambda$1585085303$AMSUIKit_release()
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
            if (r12 == 0) goto L35
            com.apple.mediaservices.amsuikit.pageview.sheets.i r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.i
            r0.<init>(r13)
            r12.f85921d = r0
        L35:
            return
    }

    private static final kotlin.Unit Preview$lambda$8(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            Preview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(p308oi.a r0) {
            kotlin.Unit r0 = ErrorViewContents$lambda$6$lambda$5$lambda$4(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(java.lang.String r0, java.lang.String r1, O0.i r2, p308oi.a r3, int r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = ErrorViewContents$lambda$7(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(p308oi.a r0) {
            kotlin.Unit r0 = ErrorView$lambda$2$lambda$1$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = Preview$lambda$8(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(java.lang.String r0, p308oi.a r1, p308oi.a r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            kotlin.Unit r0 = ErrorView$lambda$3(r0, r1, r2, r3, r4, r5)
            return r0
    }
}
