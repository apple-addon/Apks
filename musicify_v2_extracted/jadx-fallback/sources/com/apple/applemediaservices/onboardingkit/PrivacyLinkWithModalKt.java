package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0007¢\u0006\u0004\b\n\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LO0/i;", "modifier", "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "", "showSplash", "Lkotlin/Function0;", "", "onClick", "onDismiss", "PrivacyLinkWithDialog", "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;Lz0/n;II)V", "Lz0/t0;", "showDialog", "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;Lz0/n;II)V", "PrivacyLinkPreview", "(Lz0/n;I)V", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyLinkWithModalKt {
    private static final void PrivacyLinkPreview(p506z0.InterfaceC6988n r7, int r8) {
            r0 = 1469508163(0x5796ea43, float:3.3186578E14)
            z0.q r4 = r7.i(r0)
            if (r8 != 0) goto L14
            boolean r7 = r4.j()
            if (r7 != 0) goto L10
            goto L14
        L10:
            r4.I()
            goto L22
        L14:
            com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacyLinkWithModalKt r7 = com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacyLinkWithModalKt.INSTANCE
            oi.p r3 = r7.getLambda$983024410$onboardingkit_ui_tvRelease()
            r1 = 0
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            r6 = 3
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt.PreviewOnboardingKitTheme(r1, r2, r3, r4, r5, r6)
        L22:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto L2f
            com.apple.applemediaservices.onboardingkit.h r0 = new com.apple.applemediaservices.onboardingkit.h
            r0.<init>(r8)
            r7.f85921d = r0
        L2f:
            return
    }

    private static final kotlin.Unit PrivacyLinkPreview$lambda$8(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            PrivacyLinkPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final void PrivacyLinkWithDialog(O0.i r15, com.apple.applemediaservices.onboardingkit.PrivacyBundle r16, p506z0.InterfaceC7000t0<java.lang.Boolean> r17, p506z0.InterfaceC6988n r18, int r19, int r20) {
            r1 = r16
            r8 = r19
            java.lang.String r0 = "privacyBundle"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 68574395(0x4165cbb, float:1.7674995E-36)
            r2 = r18
            z0.q r5 = r2.i(r0)
            r0 = r20 & 1
            if (r0 == 0) goto L19
            r2 = r8 | 6
            goto L29
        L19:
            r2 = r8 & 6
            if (r2 != 0) goto L28
            boolean r2 = r5.O(r15)
            if (r2 == 0) goto L25
            r2 = 4
            goto L26
        L25:
            r2 = 2
        L26:
            r2 = r2 | r8
            goto L29
        L28:
            r2 = r8
        L29:
            r3 = r20 & 2
            if (r3 == 0) goto L30
            r2 = r2 | 48
            goto L40
        L30:
            r3 = r8 & 48
            if (r3 != 0) goto L40
            boolean r3 = r5.C(r1)
            if (r3 == 0) goto L3d
            r3 = 32
            goto L3f
        L3d:
            r3 = 16
        L3f:
            r2 = r2 | r3
        L40:
            r3 = r8 & 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r3 != 0) goto L5a
            r3 = r20 & 4
            if (r3 != 0) goto L54
            r3 = r17
            boolean r6 = r5.O(r3)
            if (r6 == 0) goto L56
            r6 = r4
            goto L58
        L54:
            r3 = r17
        L56:
            r6 = 128(0x80, float:1.8E-43)
        L58:
            r2 = r2 | r6
            goto L5c
        L5a:
            r3 = r17
        L5c:
            r6 = r2 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L6f
            boolean r6 = r5.j()
            if (r6 != 0) goto L69
            goto L6f
        L69:
            r5.I()
            r1 = r15
            goto L12b
        L6f:
            r5.z0()
            r6 = r8 & 1
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            r9 = 0
            if (r6 == 0) goto L8c
            boolean r6 = r5.g0()
            if (r6 == 0) goto L80
            goto L8c
        L80:
            r5.I()
            r0 = r20 & 4
            if (r0 == 0) goto L89
            r2 = r2 & (-897(0xfffffffffffffc7f, float:NaN))
        L89:
            r0 = r15
            r15 = r3
            goto Lbd
        L8c:
            if (r0 == 0) goto L90
            O0.i$a r15 = O0.i.a.f14365a
        L90:
            r0 = r20 & 4
            if (r0 == 0) goto L89
            java.lang.Object[] r0 = new java.lang.Object[r9]
            r3 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r5.P(r3)
            java.lang.Object r3 = r5.A()
            if (r3 != r7) goto Lab
            J0.b r3 = new J0.b
            r6 = 2
            r3.<init>(r6)
            r5.t(r3)
        Lab:
            oi.a r3 = (p308oi.a) r3
            r5.Y(r9)
            r6 = 48
            java.lang.Object r0 = L0.d.d(r0, r3, r5, r6)
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r2 = r2 & (-897(0xfffffffffffffc7f, float:NaN))
            r14 = r0
            r0 = r15
            r15 = r14
        Lbd:
            r5.Z()
            java.lang.Object r3 = r15.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r6 = 5004770(0x4c5de2, float:7.013177E-39)
            r5.P(r6)
            r10 = r2 & 896(0x380, float:1.256E-42)
            r10 = r10 ^ 384(0x180, float:5.38E-43)
            r11 = 1
            if (r10 <= r4) goto Ldd
            boolean r12 = r5.O(r15)
            if (r12 != 0) goto Le1
        Ldd:
            r12 = r2 & 384(0x180, float:5.38E-43)
            if (r12 != r4) goto Le3
        Le1:
            r12 = r11
            goto Le4
        Le3:
            r12 = r9
        Le4:
            java.lang.Object r13 = r5.A()
            if (r12 != 0) goto Lec
            if (r13 != r7) goto Lf5
        Lec:
            Ua.U r13 = new Ua.U
            r12 = 1
            r13.<init>(r15, r12)
            r5.t(r13)
        Lf5:
            oi.a r13 = (p308oi.a) r13
            r5.Y(r9)
            r5.P(r6)
            if (r10 <= r4) goto L105
            boolean r6 = r5.O(r15)
            if (r6 != 0) goto L10b
        L105:
            r6 = r2 & 384(0x180, float:5.38E-43)
            if (r6 != r4) goto L10a
            goto L10b
        L10a:
            r11 = r9
        L10b:
            java.lang.Object r4 = r5.A()
            if (r11 != 0) goto L113
            if (r4 != r7) goto L11c
        L113:
            com.apple.android.music.collection.mediaapi.fragment.W0 r4 = new com.apple.android.music.collection.mediaapi.fragment.W0
            r6 = 1
            r4.<init>(r15, r6)
            r5.t(r4)
        L11c:
            oi.a r4 = (p308oi.a) r4
            r5.Y(r9)
            r6 = r2 & 126(0x7e, float:1.77E-43)
            r7 = 0
            r2 = r3
            r3 = r13
            PrivacyLinkWithDialog(r0, r1, r2, r3, r4, r5, r6, r7)
            r3 = r15
            r1 = r0
        L12b:
            z0.S0 r15 = r5.a0()
            if (r15 == 0) goto L13d
            com.apple.applemediaservices.onboardingkit.f r0 = new com.apple.applemediaservices.onboardingkit.f
            r2 = r16
            r5 = r20
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r15.f85921d = r0
        L13d:
            return
    }

    public static final void PrivacyLinkWithDialog(O0.i r12, com.apple.applemediaservices.onboardingkit.PrivacyBundle r13, boolean r14, p308oi.a<kotlin.Unit> r15, p308oi.a<kotlin.Unit> r16, p506z0.InterfaceC6988n r17, int r18, int r19) {
            r7 = r16
            r8 = r18
            java.lang.String r1 = "privacyBundle"
            kotlin.jvm.internal.l.g(r13, r1)
            java.lang.String r1 = "onClick"
            kotlin.jvm.internal.l.g(r15, r1)
            java.lang.String r1 = "onDismiss"
            kotlin.jvm.internal.l.g(r7, r1)
            r1 = -1110209944(0xffffffffbdd38a68, float:-0.10329133)
            r3 = r17
            z0.q r3 = r3.i(r1)
            r1 = r19 & 1
            if (r1 == 0) goto L24
            r4 = r8 | 6
            r5 = r4
            goto L34
        L24:
            r4 = r8 & 6
            if (r4 != 0) goto L33
            boolean r5 = r3.O(r12)
            if (r5 == 0) goto L30
            r5 = 4
            goto L31
        L30:
            r5 = 2
        L31:
            r5 = r5 | r8
            goto L34
        L33:
            r5 = r8
        L34:
            r9 = r19 & 2
            if (r9 == 0) goto L3b
            r5 = r5 | 48
            goto L4b
        L3b:
            r9 = r8 & 48
            if (r9 != 0) goto L4b
            boolean r9 = r3.C(r13)
            if (r9 == 0) goto L48
            r9 = 32
            goto L4a
        L48:
            r9 = 16
        L4a:
            r5 = r5 | r9
        L4b:
            r9 = r19 & 4
            if (r9 == 0) goto L52
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L62
        L52:
            r9 = r8 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L62
            boolean r9 = r3.c(r14)
            if (r9 == 0) goto L5f
            r9 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r9 = 128(0x80, float:1.8E-43)
        L61:
            r5 = r5 | r9
        L62:
            r9 = r19 & 8
            if (r9 == 0) goto L69
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L79
        L69:
            r9 = r8 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L79
            boolean r9 = r3.C(r15)
            if (r9 == 0) goto L76
            r9 = 2048(0x800, float:2.87E-42)
            goto L78
        L76:
            r9 = 1024(0x400, float:1.435E-42)
        L78:
            r5 = r5 | r9
        L79:
            r9 = r19 & 16
            if (r9 == 0) goto L81
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
        L7f:
            r9 = r5
            goto L92
        L81:
            r9 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L7f
            boolean r9 = r3.C(r7)
            if (r9 == 0) goto L8e
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L90
        L8e:
            r9 = 8192(0x2000, float:1.148E-41)
        L90:
            r5 = r5 | r9
            goto L7f
        L92:
            r5 = r9 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r5 != r10) goto La4
            boolean r5 = r3.j()
            if (r5 != 0) goto L9f
            goto La4
        L9f:
            r3.I()
            r1 = r12
            goto Lcd
        La4:
            if (r1 == 0) goto La9
            O0.i$a r1 = O0.i.a.f14365a
            goto Laa
        La9:
            r1 = r12
        Laa:
            int r4 = r9 >> 3
            r10 = r4 & 14
            int r5 = r9 << 3
            r5 = r5 & 112(0x70, float:1.57E-43)
            r5 = r5 | r10
            r4 = r4 & 896(0x380, float:1.256E-42)
            r4 = r4 | r5
            r5 = 0
            r0 = r13
            r2 = r15
            com.apple.applemediaservices.onboardingkit.PrivacyLinkKt.PrivacyLink(r0, r1, r2, r3, r4, r5)
            r11 = r1
            if (r14 == 0) goto Lcc
            int r0 = r9 >> 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r4 = r10 | r0
            r5 = 2
            r1 = 0
            r0 = r13
            r2 = r7
            com.apple.applemediaservices.onboardingkit.PrivacySplashKt.PrivacySplashDialog(r0, r1, r2, r3, r4, r5)
        Lcc:
            r1 = r11
        Lcd:
            z0.S0 r9 = r3.a0()
            if (r9 == 0) goto Le2
            com.apple.applemediaservices.onboardingkit.g r0 = new com.apple.applemediaservices.onboardingkit.g
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r7 = r19
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9.f85921d = r0
        Le2:
            return
    }

    private static final kotlin.Unit PrivacyLinkWithDialog$lambda$0(O0.i r8, com.apple.applemediaservices.onboardingkit.PrivacyBundle r9, boolean r10, p308oi.a r11, p308oi.a r12, int r13, int r14, p506z0.InterfaceC6988n r15, int r16) {
            r13 = r13 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r13)
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r7 = r14
            r5 = r15
            PrivacyLinkWithDialog(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private static final p506z0.InterfaceC7000t0 PrivacyLinkWithDialog$lambda$2$lambda$1() {
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            return r0
    }

    private static final kotlin.Unit PrivacyLinkWithDialog$lambda$4$lambda$3(p506z0.InterfaceC7000t0 r1) {
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit PrivacyLinkWithDialog$lambda$6$lambda$5(p506z0.InterfaceC7000t0 r1) {
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit PrivacyLinkWithDialog$lambda$7(O0.i r6, com.apple.applemediaservices.onboardingkit.PrivacyBundle r7, p506z0.InterfaceC7000t0 r8, int r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r9 = r9 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r10
            r3 = r11
            PrivacyLinkWithDialog(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static /* synthetic */ kotlin.Unit a(p506z0.InterfaceC7000t0 r0) {
            kotlin.Unit r0 = PrivacyLinkWithDialog$lambda$6$lambda$5(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(p506z0.InterfaceC7000t0 r0) {
            kotlin.Unit r0 = PrivacyLinkWithDialog$lambda$4$lambda$3(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(O0.i r0, com.apple.applemediaservices.onboardingkit.PrivacyBundle r1, p506z0.InterfaceC7000t0 r2, int r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = PrivacyLinkWithDialog$lambda$7(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = PrivacyLinkPreview$lambda$8(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(O0.i r0, com.apple.applemediaservices.onboardingkit.PrivacyBundle r1, boolean r2, p308oi.a r3, p308oi.a r4, int r5, int r6, p506z0.InterfaceC6988n r7, int r8) {
            kotlin.Unit r0 = PrivacyLinkWithDialog$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static /* synthetic */ p506z0.InterfaceC7000t0 f() {
            z0.t0 r0 = PrivacyLinkWithDialog$lambda$2$lambda$1()
            return r0
    }
}
