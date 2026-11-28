package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001aI\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;", "sendSMS", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "", "onContinue", "Lkotlin/Function0;", "onDismissRequest", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", "SendSMSView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V", "", "carrierName", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;", "error", "", "isLoading", "(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;Lz0/n;I)V", "SendSMSViewPreview", "(Lz0/n;I)V", "TAG", "Ljava/lang/String;", "phoneNumber", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SendSMSViewKt {
    private static final java.lang.String TAG = "SendSMSView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$6, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass6 implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ java.lang.String $carrierName;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError $error;
        final /* synthetic */ boolean $isLoading;
        final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> $onContinue;
        final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> $phoneNumber$delegate;

        public AnonymousClass6(java.lang.String r1, boolean r2, com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r3, p308oi.l<? super java.lang.String, kotlin.Unit> r4, p506z0.InterfaceC7000t0<java.lang.String> r5) {
                r0 = this;
                r0.$carrierName = r1
                r0.$isLoading = r2
                r0.$error = r3
                r0.$onContinue = r4
                r0.$phoneNumber$delegate = r5
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(p506z0.InterfaceC7000t0 r0, java.lang.String r1) {
                kotlin.Unit r0 = invoke$lambda$3$lambda$2(r0, r1)
                return r0
        }

        public static /* synthetic */ kotlin.Unit b(p308oi.l r0, p506z0.InterfaceC7000t0 r1, p024b0.R0 r2) {
                kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0, r1, r2)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$1$lambda$0(p308oi.l r1, p506z0.InterfaceC7000t0 r2, p024b0.R0 r3) {
                java.lang.String r0 = "$this$KeyboardActions"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r2 = com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt.access$SendSMSView$lambda$8(r2)
                r1.invoke(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        private static final kotlin.Unit invoke$lambda$3$lambda$2(p506z0.InterfaceC7000t0 r1, java.lang.String r2) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt.access$SendSMSView$lambda$9(r1, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(S.A r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                S.A r1 = (S.A) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r0.invoke(r1, r2, r3)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void invoke(S.A r29, p506z0.InterfaceC6988n r30, int r31) {
                r28 = this;
                r0 = r28
                r1 = r29
                r4 = r30
                java.lang.String r2 = "$this$SMSScaffold"
                kotlin.jvm.internal.l.g(r1, r2)
                r2 = r31 & 6
                if (r2 != 0) goto L1b
                boolean r2 = r4.O(r1)
                if (r2 == 0) goto L17
                r2 = 4
                goto L18
            L17:
                r2 = 2
            L18:
                r2 = r31 | r2
                goto L1d
            L1b:
                r2 = r31
            L1d:
                r3 = r2 & 19
                r5 = 18
                if (r3 != r5) goto L2e
                boolean r3 = r4.j()
                if (r3 != 0) goto L2a
                goto L2e
            L2a:
                r4.I()
                return
            L2e:
                int r3 = com.apple.applemediaservices.amsuikit.R.string.verify_phone_number_title
                java.lang.String r3 = O1.q.s(r4, r3)
                r5 = r2 & 14
                r6 = 2
                r2 = r3
                r3 = 0
                com.apple.mediaservices.amsuikit.pageview.controls.UpsellInformationLockupKt.m375UpsellInformationLockupTitle8iNrtrE(r1, r2, r3, r4, r5, r6)
                int r1 = com.apple.applemediaservices.amsuikit.R.string.verify_phone_number_description
                java.lang.String r2 = r0.$carrierName
                java.lang.Object[] r2 = new java.lang.Object[]{r2}
                java.lang.String r1 = O1.q.r(r1, r2, r4)
                O0.i$a r2 = O0.i.a.f14365a
                r3 = 1065353216(0x3f800000, float:1.0)
                r5 = r2
                O0.i r2 = S.C2062f1.e(r5, r3)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r6 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r7 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r6 = r6.getColorScheme(r4, r7)
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r6 = r6.getAppleColorScheme()
                long r6 = r6.m498getLabelPrimary0d7_KjU()
                K1.h r13 = new K1.h
                r8 = 3
                r13.<init>(r8)
                r21 = 0
                r23 = 48
                r8 = r3
                r3 = r6
                r7 = r5
                r5 = 0
                r9 = r7
                r7 = 0
                r10 = r8
                r8 = 0
                r11 = r9
                r9 = 0
                r14 = r10
                r12 = r11
                r10 = 0
                r15 = r12
                r12 = 0
                r17 = r14
                r16 = r15
                r14 = 0
                r18 = r16
                r16 = 0
                r19 = r17
                r17 = 0
                r20 = r18
                r18 = 0
                r22 = r19
                r19 = 0
                r24 = r20
                r20 = 0
                r25 = r24
                r24 = 0
                r26 = r25
                r25 = 261112(0x3fbf8, float:3.65896E-40)
                r22 = r30
                r27 = r26
                p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
                r4 = r22
                z0.t0<java.lang.String> r1 = r0.$phoneNumber$delegate
                java.lang.String r1 = com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt.access$SendSMSView$lambda$8(r1)
                boolean r2 = r0.$isLoading
                r3 = 1
                r2 = r2 ^ r3
                java.lang.String r5 = "phone-number-input"
                r11 = r27
                O0.i r5 = p312p1.C5651c1.a(r11, r5)
                r14 = 1065353216(0x3f800000, float:1.0)
                O0.i r5 = S.C2062f1.e(r5, r14)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r6 = r0.$error
                r12 = 0
                if (r6 == 0) goto Lc5
                goto Lc6
            Lc5:
                r3 = r12
            Lc6:
                int r6 = com.apple.applemediaservices.amsuikit.R.string.phone_number_input_placeholder
                java.lang.String r6 = O1.q.s(r4, r6)
                r7 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                r4.P(r7)
                oi.l<java.lang.String, kotlin.Unit> r7 = r0.$onContinue
                boolean r7 = r4.O(r7)
                z0.t0<java.lang.String> r8 = r0.$phoneNumber$delegate
                boolean r8 = r4.O(r8)
                r7 = r7 | r8
                oi.l<java.lang.String, kotlin.Unit> r8 = r0.$onContinue
                z0.t0<java.lang.String> r9 = r0.$phoneNumber$delegate
                java.lang.Object r10 = r4.A()
                z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
                if (r7 != 0) goto Led
                if (r10 != r13) goto Lf5
            Led:
                com.apple.mediaservices.amsuikit.pageview.sheets.p r10 = new com.apple.mediaservices.amsuikit.pageview.sheets.p
                r10.<init>(r8, r9)
                r4.t(r10)
            Lf5:
                r15 = r10
                oi.l r15 = (p308oi.l) r15
                r4.J()
                b0.S0 r14 = new b0.S0
                r19 = 0
                r20 = 62
                r16 = 0
                r17 = 0
                r18 = 0
                r14.<init>(r15, r16, r17, r18, r19, r20)
                r7 = 5004770(0x4c5de2, float:7.013177E-39)
                r4.P(r7)
                z0.t0<java.lang.String> r7 = r0.$phoneNumber$delegate
                boolean r7 = r4.O(r7)
                z0.t0<java.lang.String> r8 = r0.$phoneNumber$delegate
                java.lang.Object r9 = r4.A()
                if (r7 != 0) goto L120
                if (r9 != r13) goto L128
            L120:
                com.apple.mediaservices.amsuikit.pageview.sheets.q r9 = new com.apple.mediaservices.amsuikit.pageview.sheets.q
                r9.<init>(r8)
                r4.t(r9)
            L128:
                r7 = r9
                oi.l r7 = (p308oi.l) r7
                r4.J()
                r9 = 48
                r10 = 0
                r8 = r3
                r3 = r2
                r2 = r5
                r5 = r8
                r8 = r4
                r4 = r6
                r6 = r14
                com.apple.mediaservices.amsuikit.pageview.controls.PhoneNumberFieldKt.PhoneNumberField(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                r4 = r8
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r0 = r0.$error
                r1 = -2096596687(0xffffffff83087931, float:-4.010593E-37)
                r4.P(r1)
                if (r0 != 0) goto L148
                r0 = 0
                goto L14c
            L148:
                java.lang.String r0 = r0.getLocalizedErrorMessage(r4, r12)
            L14c:
                r4.J()
                java.lang.String r1 = "send-sms-error-message"
                O0.i r1 = p312p1.C5651c1.a(r11, r1)
                r2 = 48
                com.apple.mediaservices.amsuikit.pageview.controls.SMSInputKt.SMSInputError(r0, r1, r4, r2)
                return
        }
    }

    public static final void SendSMSView(com.apple.mediaservices.amsuikit.pageview.PageViewState r17, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS r18, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS, kotlin.Unit> r19, p308oi.a<kotlin.Unit> r20, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r21, p506z0.InterfaceC6988n r22, int r23) {
            r0 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r23
            java.lang.String r1 = "state"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "sendSMS"
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "onContinue"
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r1 = "handlerFactory"
            kotlin.jvm.internal.l.g(r10, r1)
            r1 = 1169460295(0x45b48c47, float:5777.5347)
            r2 = r22
            z0.q r4 = r2.i(r1)
            r1 = r11 & 6
            if (r1 != 0) goto L3d
            boolean r1 = r4.C(r0)
            if (r1 == 0) goto L3a
            r1 = 4
            goto L3b
        L3a:
            r1 = 2
        L3b:
            r1 = r1 | r11
            goto L3e
        L3d:
            r1 = r11
        L3e:
            r2 = r11 & 48
            r12 = 32
            if (r2 != 0) goto L4f
            boolean r2 = r4.O(r7)
            if (r2 == 0) goto L4c
            r2 = r12
            goto L4e
        L4c:
            r2 = 16
        L4e:
            r1 = r1 | r2
        L4f:
            r2 = r11 & 384(0x180, float:5.38E-43)
            r13 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L60
            boolean r2 = r4.C(r8)
            if (r2 == 0) goto L5d
            r2 = r13
            goto L5f
        L5d:
            r2 = 128(0x80, float:1.8E-43)
        L5f:
            r1 = r1 | r2
        L60:
            r2 = r11 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L70
            boolean r2 = r4.C(r9)
            if (r2 == 0) goto L6d
            r2 = 2048(0x800, float:2.87E-42)
            goto L6f
        L6d:
            r2 = 1024(0x400, float:1.435E-42)
        L6f:
            r1 = r1 | r2
        L70:
            r2 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L80
            boolean r2 = r4.C(r10)
            if (r2 == 0) goto L7d
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L7f
        L7d:
            r2 = 8192(0x2000, float:1.148E-41)
        L7f:
            r1 = r1 | r2
        L80:
            r14 = r1
            r1 = r14 & 9363(0x2493, float:1.312E-41)
            r2 = 9362(0x2492, float:1.3119E-41)
            if (r1 != r2) goto L93
            boolean r1 = r4.j()
            if (r1 != 0) goto L8e
            goto L93
        L8e:
            r4.I()
            goto L123
        L93:
            z0.t0 r1 = r7.getDidAppear()
            r2 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r4.P(r2)
            java.lang.Object r2 = r4.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r15) goto Lae
            O.u r2 = new O.u
            r3 = 3
            r2.<init>(r3)
            r4.t(r2)
        Lae:
            r3 = r2
            oi.l r3 = (p308oi.l) r3
            r2 = 0
            r4.Y(r2)
            r5 = r14 & 14
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            r6 = 4
            r16 = r2
            r2 = 0
            com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt.PageEventMetricsHandler(r0, r1, r2, r3, r4, r5, r6)
            java.lang.String r1 = r7.getCarrierName()
            z0.t0 r2 = r7.getError()
            java.lang.Object r2 = r2.getValue()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r2 = (com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError) r2
            z0.t0 r3 = r7.isLoading()
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r5 = -1224400529(0xffffffffb705216f, float:-7.935202E-6)
            r4.P(r5)
            boolean r5 = r4.C(r0)
            r6 = r14 & 112(0x70, float:1.57E-43)
            r16 = 1
            if (r6 != r12) goto Lef
            r6 = r16
            goto Lf0
        Lef:
            r6 = 0
        Lf0:
            r5 = r5 | r6
            boolean r6 = r4.C(r10)
            r5 = r5 | r6
            r6 = r14 & 896(0x380, float:1.256E-42)
            if (r6 != r13) goto Lfb
            goto Lfd
        Lfb:
            r16 = 0
        Lfd:
            r5 = r5 | r16
            java.lang.Object r6 = r4.A()
            if (r5 != 0) goto L107
            if (r6 != r15) goto L10f
        L107:
            com.apple.mediaservices.amsuikit.pageview.sheets.l r6 = new com.apple.mediaservices.amsuikit.pageview.sheets.l
            r6.<init>(r0, r7, r10, r8)
            r4.t(r6)
        L10f:
            oi.l r6 = (p308oi.l) r6
            r5 = 0
            r4.Y(r5)
            r5 = r14 & 7168(0x1c00, float:1.0045E-41)
            r0 = r5
            r5 = r4
            r4 = r6
            r6 = r0
            r0 = r1
            r1 = r2
            r2 = r3
            r3 = r9
            SendSMSView(r0, r1, r2, r3, r4, r5, r6)
            r4 = r5
        L123:
            z0.S0 r9 = r4.a0()
            if (r9 == 0) goto L138
            com.apple.mediaservices.amsuikit.pageview.sheets.m r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.m
            r1 = r17
            r4 = r20
            r2 = r7
            r3 = r8
            r5 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.f85921d = r0
        L138:
            return
    }

    private static final void SendSMSView(java.lang.String r17, com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r18, boolean r19, p308oi.a<kotlin.Unit> r20, p308oi.l<? super java.lang.String, kotlin.Unit> r21, p506z0.InterfaceC6988n r22, int r23) {
            r4 = r20
            r9 = r21
            r0 = r23
            r1 = -697451031(0xffffffffd66dbde9, float:-6.534998E13)
            r2 = r22
            z0.q r12 = r2.i(r1)
            r1 = r0 & 6
            if (r1 != 0) goto L20
            r1 = r17
            boolean r2 = r12.O(r1)
            if (r2 == 0) goto L1d
            r2 = 4
            goto L1e
        L1d:
            r2 = 2
        L1e:
            r2 = r2 | r0
            goto L23
        L20:
            r1 = r17
            r2 = r0
        L23:
            r3 = r0 & 48
            r8 = r18
            if (r3 != 0) goto L35
            boolean r3 = r12.C(r8)
            if (r3 == 0) goto L32
            r3 = 32
            goto L34
        L32:
            r3 = 16
        L34:
            r2 = r2 | r3
        L35:
            r3 = r0 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L48
            r3 = r19
            boolean r5 = r12.c(r3)
            if (r5 == 0) goto L44
            r5 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r5 = 128(0x80, float:1.8E-43)
        L46:
            r2 = r2 | r5
            goto L4a
        L48:
            r3 = r19
        L4a:
            r5 = r0 & 3072(0xc00, float:4.305E-42)
            r6 = 2048(0x800, float:2.87E-42)
            if (r5 != 0) goto L5b
            boolean r5 = r12.C(r4)
            if (r5 == 0) goto L58
            r5 = r6
            goto L5a
        L58:
            r5 = 1024(0x400, float:1.435E-42)
        L5a:
            r2 = r2 | r5
        L5b:
            r5 = r0 & 24576(0x6000, float:3.4438E-41)
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r5 != 0) goto L6c
            boolean r5 = r12.C(r9)
            if (r5 == 0) goto L69
            r5 = r7
            goto L6b
        L69:
            r5 = 8192(0x2000, float:1.148E-41)
        L6b:
            r2 = r2 | r5
        L6c:
            r5 = r2 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r5 != r10) goto L7e
            boolean r5 = r12.j()
            if (r5 != 0) goto L79
            goto L7e
        L79:
            r12.I()
            goto L127
        L7e:
            r5 = 0
            java.lang.Object[] r10 = new java.lang.Object[r5]
            r11 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r12.P(r11)
            java.lang.Object r11 = r12.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != r13) goto L98
            Rb.l r11 = new Rb.l
            r14 = 5
            r11.<init>(r14)
            r12.t(r11)
        L98:
            oi.a r11 = (p308oi.a) r11
            r12.Y(r5)
            r14 = 48
            java.lang.Object r10 = L0.d.d(r10, r11, r12, r14)
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            r11 = 5004770(0x4c5de2, float:7.013177E-39)
            r12.P(r11)
            r11 = r2 & 7168(0x1c00, float:1.0045E-41)
            if (r11 != r6) goto Lb1
            r6 = 1
            goto Lb2
        Lb1:
            r6 = r5
        Lb2:
            java.lang.Object r11 = r12.A()
            if (r6 != 0) goto Lba
            if (r11 != r13) goto Lc4
        Lba:
            N5.S r11 = new N5.S
            r6 = 9
            r11.<init>(r4, r6)
            r12.t(r11)
        Lc4:
            oi.a r11 = (p308oi.a) r11
            r12.Y(r5)
            O0.i$a r6 = O0.i.a.f14365a
            java.lang.String r15 = "SendSMSView"
            O0.i r15 = p312p1.C5651c1.a(r6, r15)
            java.lang.String r14 = "phone-number-continue"
            O0.i r14 = p312p1.C5651c1.a(r6, r14)
            r6 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r12.P(r6)
            r16 = 57344(0xe000, float:8.0356E-41)
            r6 = r2 & r16
            if (r6 != r7) goto Le6
            r6 = 1
            goto Le7
        Le6:
            r6 = r5
        Le7:
            boolean r7 = r12.O(r10)
            r6 = r6 | r7
            java.lang.Object r7 = r12.A()
            if (r6 != 0) goto Lf4
            if (r7 != r13) goto Lfd
        Lf4:
            b0.Q r7 = new b0.Q
            r6 = 2
            r7.<init>(r9, r6, r10)
            r12.t(r7)
        Lfd:
            r13 = r7
            oi.a r13 = (p308oi.a) r13
            r12.Y(r5)
            com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$6 r5 = new com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$6
            r6 = r1
            r7 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            r1 = 391113943(0x174fecd7, float:6.718424E-25)
            r3 = 1
            H0.h r1 = H0.i.c(r1, r3, r5, r12)
            int r2 = r2 << 6
            r2 = r2 & r16
            r3 = 1769904(0x1b01b0, float:2.480164E-39)
            r2 = r2 | r3
            r7 = r14
            r14 = 0
            r10 = 1
            r9 = r19
            r5 = r11
            r8 = r13
            r6 = r15
            r11 = r1
            r13 = r2
            com.apple.mediaservices.amsuikit.pageview.controls.SMSScaffoldKt.SMSScaffold(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L127:
            z0.S0 r7 = r12.a0()
            if (r7 == 0) goto L13e
            com.apple.mediaservices.amsuikit.pageview.sheets.o r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.o
            r1 = r17
            r2 = r18
            r3 = r19
            r5 = r21
            r6 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L13e:
            return
    }

    private static final kotlin.Unit SendSMSView$lambda$1$lambda$0(gk.z r3) {
            java.lang.String r0 = "$this$PageEventMetricsHandler"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys r0 = com.apple.mediaservices.amskit.metrics.MetricsEventKeys.INSTANCE
            java.lang.String r1 = r0.getPageContext()
            java.lang.String r2 = "transient"
            E1.M.q(r3, r1, r2)
            java.lang.String r1 = r0.getPageIdentifier()
            java.lang.String r2 = "CarrierPhoneNumberLink"
            E1.M.q(r3, r1, r2)
            java.lang.String r0 = r0.getPageType()
            java.lang.String r1 = "account"
            E1.M.q(r3, r0, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit SendSMSView$lambda$11$lambda$10(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit SendSMSView$lambda$13$lambda$12(p308oi.l r0, p506z0.InterfaceC7000t0 r1) {
            java.lang.String r1 = SendSMSView$lambda$8(r1)
            r0.invoke(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit SendSMSView$lambda$14(java.lang.String r7, com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r8, boolean r9, p308oi.a r10, p308oi.l r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r12 = r12 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r12)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            SendSMSView(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    private static final kotlin.Unit SendSMSView$lambda$4$lambda$3(com.apple.mediaservices.amsuikit.pageview.PageViewState r10, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS r11, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r12, p308oi.l r13, java.lang.String r14) {
            java.lang.String r0 = "phoneNumber"
            kotlin.jvm.internal.l.g(r14, r0)
            com.apple.android.music.common.views.N0 r0 = new com.apple.android.music.common.views.N0
            r1 = 3
            r0.<init>(r1)
            r1 = 1
            r2 = 0
            com.apple.mediaservices.amsuikit.pageview.PageViewState.handleClickMetricsEvent$AMSUIKit_release$default(r10, r2, r0, r1, r2)
            Nj.G r0 = r10.getScope$AMSUIKit_release()
            com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$2$1$2 r3 = new com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$2$1$2
            r9 = 0
            r5 = r10
            r4 = r11
            r7 = r12
            r8 = r13
            r6 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = 3
            Nj.C1699g.c(r0, r2, r2, r3, r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }

    private static final kotlin.Unit SendSMSView$lambda$4$lambda$3$lambda$2(gk.z r3) {
            java.lang.String r0 = "$this$handleClickMetricsEvent"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys r0 = com.apple.mediaservices.amskit.metrics.MetricsEventKeys.INSTANCE
            java.lang.String r1 = r0.getActionType()
            java.lang.String r2 = "navigate"
            E1.M.q(r3, r1, r2)
            java.lang.String r1 = r0.getPageContext()
            java.lang.String r2 = "transient"
            E1.M.q(r3, r1, r2)
            java.lang.String r1 = r0.getPageIdentifier()
            java.lang.String r2 = "CarrierPhoneNumberLink"
            E1.M.q(r3, r1, r2)
            java.lang.String r1 = r0.getPageType()
            java.lang.String r2 = "account"
            E1.M.q(r3, r1, r2)
            java.lang.String r1 = r0.getTargetIdentifier()
            java.lang.String r2 = "Continue"
            E1.M.q(r3, r1, r2)
            java.lang.String r0 = r0.getTargetType()
            java.lang.String r1 = "button"
            E1.M.q(r3, r0, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit SendSMSView$lambda$5(com.apple.mediaservices.amsuikit.pageview.PageViewState r7, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS r8, p308oi.l r9, p308oi.a r10, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r12 = r12 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r12)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            SendSMSView(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    private static final p506z0.InterfaceC7000t0 SendSMSView$lambda$7$lambda$6() {
            java.lang.String r0 = ""
            z0.C0 r0 = C4.f.h(r0)
            return r0
    }

    private static final java.lang.String SendSMSView$lambda$8(p506z0.InterfaceC7000t0<java.lang.String> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    private static final void SendSMSView$lambda$9(p506z0.InterfaceC7000t0<java.lang.String> r0, java.lang.String r1) {
            r0.setValue(r1)
            return
    }

    private static final void SendSMSViewPreview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = -1937656906(0xffffffff8c81b3b6, float:-1.9983757E-31)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L14
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L14
        L10:
            r9.I()
            goto L28
        L14:
            com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$SendSMSViewKt r12 = com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$SendSMSViewKt.INSTANCE
            oi.p r8 = r12.m378getLambda$506272398$AMSUIKit_release()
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
            com.apple.mediaservices.amsuikit.pageview.sheets.n r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.n
            r0.<init>(r13)
            r12.f85921d = r0
        L35:
            return
    }

    private static final kotlin.Unit SendSMSViewPreview$lambda$15(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            SendSMSViewPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(gk.z r0) {
            kotlin.Unit r0 = SendSMSView$lambda$1$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ void access$SendSMSView(java.lang.String r0, com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1, boolean r2, p308oi.a r3, p308oi.l r4, p506z0.InterfaceC6988n r5, int r6) {
            SendSMSView(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ java.lang.String access$SendSMSView$lambda$8(p506z0.InterfaceC7000t0 r0) {
            java.lang.String r0 = SendSMSView$lambda$8(r0)
            return r0
    }

    public static final /* synthetic */ void access$SendSMSView$lambda$9(p506z0.InterfaceC7000t0 r0, java.lang.String r1) {
            SendSMSView$lambda$9(r0, r1)
            return
    }

    public static /* synthetic */ kotlin.Unit b(p308oi.l r0, p506z0.InterfaceC7000t0 r1) {
            kotlin.Unit r0 = SendSMSView$lambda$13$lambda$12(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(p308oi.a r0) {
            kotlin.Unit r0 = SendSMSView$lambda$11$lambda$10(r0)
            return r0
    }

    public static /* synthetic */ p506z0.InterfaceC7000t0 d() {
            z0.t0 r0 = SendSMSView$lambda$7$lambda$6()
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(gk.z r0) {
            kotlin.Unit r0 = SendSMSView$lambda$4$lambda$3$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS r1, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r2, p308oi.l r3, java.lang.String r4) {
            kotlin.Unit r0 = SendSMSView$lambda$4$lambda$3(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit g(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS r1, p308oi.l r2, p308oi.a r3, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = SendSMSView$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ kotlin.Unit h(java.lang.String r0, com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1, boolean r2, p308oi.a r3, p308oi.l r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = SendSMSView$lambda$14(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ kotlin.Unit i(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = SendSMSViewPreview$lambda$15(r0, r1, r2)
            return r0
    }
}
