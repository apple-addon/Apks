package com.apple.mediaservices.amsuikit.pageview.controls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "errorText", "LO0/i;", "modifier", "", "SMSInputError", "(Ljava/lang/String;LO0/i;Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SMSInputKt {
    public static final void SMSInputError(java.lang.String r25, O0.i r26, p506z0.InterfaceC6988n r27, int r28) {
            r0 = r25
            r1 = r26
            r2 = r28
            java.lang.String r3 = "modifier"
            kotlin.jvm.internal.l.g(r1, r3)
            r3 = -82750492(0xfffffffffb1153e4, float:-7.5458455E35)
            r4 = r27
            z0.q r3 = r4.i(r3)
            r4 = r2 & 6
            if (r4 != 0) goto L23
            boolean r4 = r3.O(r0)
            if (r4 == 0) goto L20
            r4 = 4
            goto L21
        L20:
            r4 = 2
        L21:
            r4 = r4 | r2
            goto L24
        L23:
            r4 = r2
        L24:
            r5 = r2 & 48
            if (r5 != 0) goto L34
            boolean r5 = r3.O(r1)
            if (r5 == 0) goto L31
            r5 = 32
            goto L33
        L31:
            r5 = 16
        L33:
            r4 = r4 | r5
        L34:
            r5 = r4 & 19
            r6 = 18
            if (r5 != r6) goto L47
            boolean r5 = r3.j()
            if (r5 != 0) goto L41
            goto L47
        L41:
            r3.I()
            r21 = r3
            goto L9c
        L47:
            if (r0 != 0) goto L57
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto Lae
            com.apple.mediaservices.amsuikit.pageview.controls.e r4 = new com.apple.mediaservices.amsuikit.pageview.controls.e
            r4.<init>(r2, r1, r0)
            r3.f85921d = r4
            return
        L57:
            r5 = 15
            float r5 = (float) r5
            r6 = 10
            float r6 = (float) r6
            r7 = 0
            float r7 = (float) r7
            O0.i r5 = S.O0.i(r1, r5, r6, r5, r7)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r6 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r7 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r8 = r6.getColorScheme(r3, r7)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r8 = r8.getAppleColorScheme()
            long r8 = r8.m521getSystemRed0d7_KjU()
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r6 = r6.getTypography(r3, r7)
            z1.X r20 = r6.getSubhead()
            r22 = r4 & 14
            r18 = 0
            r19 = 0
            r1 = r5
            r4 = 0
            r6 = 0
            r7 = 0
            r21 = r3
            r2 = r8
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r23 = 0
            r24 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L9c:
            z0.S0 r1 = r21.a0()
            if (r1 == 0) goto Lae
            Ta.V r2 = new Ta.V
            r3 = 2
            r4 = r26
            r5 = r28
            r2.<init>(r0, r4, r5, r3)
            r1.f85921d = r2
        Lae:
            return
    }

    private static final kotlin.Unit SMSInputError$lambda$0(java.lang.String r0, O0.i r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            SMSInputError(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit SMSInputError$lambda$1(java.lang.String r0, O0.i r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            SMSInputError(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(java.lang.String r0, O0.i r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = SMSInputError$lambda$1(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(java.lang.String r0, O0.i r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = SMSInputError$lambda$0(r0, r1, r2, r3, r4)
            return r0
    }
}
