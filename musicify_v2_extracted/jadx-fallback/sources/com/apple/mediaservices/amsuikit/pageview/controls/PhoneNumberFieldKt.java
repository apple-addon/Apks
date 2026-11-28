package com.apple.mediaservices.amsuikit.pageview.controls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u001a_\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "phoneNumber", "LO0/i;", "modifier", "", "enabled", "placeholder", "isError", "Lb0/S0;", "keyboardActions", "Lkotlin/Function1;", "", "onValueChange", "PhoneNumberField", "(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;Lz0/n;II)V", "PhoneNumberFieldPreview", "(Lz0/n;I)V", "", "MAX_PHONE_NUMBER_LENGTH", "I", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneNumberFieldKt {
    private static final int MAX_PHONE_NUMBER_LENGTH = 15;

    public static final void PhoneNumberField(java.lang.String r21, O0.i r22, boolean r23, java.lang.String r24, boolean r25, p024b0.S0 r26, p308oi.l<? super java.lang.String, kotlin.Unit> r27, p506z0.InterfaceC6988n r28, int r29, int r30) {
            r0 = r21
            r1 = r27
            r2 = r29
            java.lang.String r3 = "phoneNumber"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "onValueChange"
            kotlin.jvm.internal.l.g(r1, r3)
            r3 = 873505324(0x3410a22c, float:1.3470043E-7)
            r4 = r28
            z0.q r15 = r4.i(r3)
            r3 = r30 & 1
            if (r3 == 0) goto L20
            r3 = r2 | 6
            goto L30
        L20:
            r3 = r2 & 6
            if (r3 != 0) goto L2f
            boolean r3 = r15.O(r0)
            if (r3 == 0) goto L2c
            r3 = 4
            goto L2d
        L2c:
            r3 = 2
        L2d:
            r3 = r3 | r2
            goto L30
        L2f:
            r3 = r2
        L30:
            r5 = r30 & 2
            if (r5 == 0) goto L39
            r3 = r3 | 48
        L36:
            r6 = r22
            goto L4b
        L39:
            r6 = r2 & 48
            if (r6 != 0) goto L36
            r6 = r22
            boolean r7 = r15.O(r6)
            if (r7 == 0) goto L48
            r7 = 32
            goto L4a
        L48:
            r7 = 16
        L4a:
            r3 = r3 | r7
        L4b:
            r7 = r30 & 4
            if (r7 == 0) goto L54
            r3 = r3 | 384(0x180, float:5.38E-43)
        L51:
            r8 = r23
            goto L66
        L54:
            r8 = r2 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L51
            r8 = r23
            boolean r9 = r15.c(r8)
            if (r9 == 0) goto L63
            r9 = 256(0x100, float:3.59E-43)
            goto L65
        L63:
            r9 = 128(0x80, float:1.8E-43)
        L65:
            r3 = r3 | r9
        L66:
            r9 = r30 & 8
            if (r9 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
        L6c:
            r10 = r24
            goto L81
        L6f:
            r10 = r2 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L6c
            r10 = r24
            boolean r11 = r15.O(r10)
            if (r11 == 0) goto L7e
            r11 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r11 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r11
        L81:
            r11 = r30 & 16
            if (r11 == 0) goto L8a
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
        L87:
            r12 = r25
            goto L9c
        L8a:
            r12 = r2 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L87
            r12 = r25
            boolean r13 = r15.c(r12)
            if (r13 == 0) goto L99
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9b
        L99:
            r13 = 8192(0x2000, float:1.148E-41)
        L9b:
            r3 = r3 | r13
        L9c:
            r13 = r30 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La6
            r3 = r3 | r14
        La3:
            r14 = r26
            goto Lb8
        La6:
            r14 = r14 & r2
            if (r14 != 0) goto La3
            r14 = r26
            boolean r16 = r15.O(r14)
            if (r16 == 0) goto Lb4
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb6
        Lb4:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb6:
            r3 = r3 | r16
        Lb8:
            r16 = r30 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc1
            r3 = r3 | r17
            goto Ld2
        Lc1:
            r16 = r2 & r17
            if (r16 != 0) goto Ld2
            boolean r16 = r15.C(r1)
            if (r16 == 0) goto Lce
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lce:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r3 = r3 | r16
        Ld2:
            r16 = 599187(0x92493, float:8.3964E-40)
            r4 = r3 & r16
            r0 = 599186(0x92492, float:8.39638E-40)
            if (r4 != r0) goto Led
            boolean r0 = r15.j()
            if (r0 != 0) goto Le3
            goto Led
        Le3:
            r15.I()
            r2 = r6
            r3 = r8
            r4 = r10
            r5 = r12
            r6 = r14
            goto L19e
        Led:
            if (r5 == 0) goto Lf2
            O0.i$a r0 = O0.i.a.f14365a
            goto Lf3
        Lf2:
            r0 = r6
        Lf3:
            r4 = 1
            if (r7 == 0) goto Lf7
            r8 = r4
        Lf7:
            r5 = 0
            if (r9 == 0) goto Lfc
            r6 = r5
            goto Lfd
        Lfc:
            r6 = r10
        Lfd:
            r7 = 0
            if (r11 == 0) goto L101
            r12 = r7
        L101:
            if (r13 == 0) goto L106
            b0.S0 r9 = p024b0.S0.f34355f
            goto L107
        L106:
            r9 = r14
        L107:
            r10 = 1920005575(0x7270f5c7, float:4.772706E30)
            r15.P(r10)
            if (r6 != 0) goto L110
            goto L11c
        L110:
            com.apple.mediaservices.amsuikit.pageview.controls.PhoneNumberFieldKt$PhoneNumberField$placeholderComposable$1$1 r5 = new com.apple.mediaservices.amsuikit.pageview.controls.PhoneNumberFieldKt$PhoneNumberField$placeholderComposable$1$1
            r5.<init>(r6)
            r10 = -1063155473(0xffffffffc0a188ef, float:-5.0479655)
            H0.h r5 = H0.i.c(r10, r4, r5, r15)
        L11c:
            r15.Y(r7)
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.e(r0, r10)
            r11 = r3
            r3 = r8
            b0.T0 r8 = new b0.T0
            r13 = 123(0x7b, float:1.72E-43)
            r14 = 4
            r8.<init>(r7, r14, r7, r13)
            w0.u5 r14 = com.apple.mediaservices.amsuikit.pageview.controls.AppleTextFieldColorsKt.appleTextFieldColors(r15, r7)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r13 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r4 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r4 = r13.getTypography(r15, r4)
            z1.X r4 = r4.getBody()
            r13 = 5004770(0x4c5de2, float:7.013177E-39)
            r15.P(r13)
            r23 = 3670016(0x380000, float:5.142788E-39)
            r13 = r11 & r23
            r7 = 1048576(0x100000, float:1.469368E-39)
            if (r13 != r7) goto L14e
            r7 = 1
            goto L14f
        L14e:
            r7 = 0
        L14f:
            java.lang.Object r13 = r15.A()
            if (r7 != 0) goto L159
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r7) goto L162
        L159:
            K.n1 r13 = new K.n1
            r7 = 6
            r13.<init>(r1, r7)
            r15.t(r13)
        L162:
            oi.l r13 = (p308oi.l) r13
            r7 = 0
            r15.Y(r7)
            r7 = r11 & 14
            r16 = r0
            int r0 = r11 << 3
            r1 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r7
            int r7 = r11 >> 3
            r7 = r7 & 7168(0x1c00, float:1.0045E-41)
            r11 = 12779520(0xc30000, float:1.7907922E-38)
            r7 = r7 | r11
            r0 = r0 & r23
            r17 = r7 | r0
            r0 = r6
            r6 = r12
            r12 = 0
            r7 = r16
            r16 = r1
            r1 = r13
            r13 = 0
            r11 = r7
            r7 = 0
            r2 = r10
            r10 = 1
            r18 = r11
            r11 = 0
            r19 = r18
            r18 = 3956560(0x3c5f50, float:5.544321E-39)
            r20 = r0
            r0 = r21
            p446w0.I5.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r5 = r6
            r6 = r9
            r2 = r19
            r4 = r20
        L19e:
            z0.S0 r10 = r15.a0()
            if (r10 == 0) goto L1b3
            com.apple.mediaservices.amsuikit.pageview.controls.d r0 = new com.apple.mediaservices.amsuikit.pageview.controls.d
            r1 = r21
            r7 = r27
            r8 = r29
            r9 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L1b3:
            return
    }

    private static final kotlin.Unit PhoneNumberField$lambda$3$lambda$2(p308oi.l r5, java.lang.String r6) {
            java.lang.String r0 = "newValue"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r6.length()
            r2 = 0
        Lf:
            if (r2 >= r1) goto L21
            char r3 = r6.charAt(r2)
            boolean r4 = java.lang.Character.isDigit(r3)
            if (r4 == 0) goto L1e
            r0.append(r3)
        L1e:
            int r2 = r2 + 1
            goto Lf
        L21:
            java.lang.String r6 = r0.toString()
            int r0 = r6.length()
            r1 = 15
            if (r0 > r1) goto L30
            r5.invoke(r6)
        L30:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    private static final kotlin.Unit PhoneNumberField$lambda$4(java.lang.String r11, O0.i r12, boolean r13, java.lang.String r14, boolean r15, p024b0.S0 r16, p308oi.l r17, int r18, int r19, p506z0.InterfaceC6988n r20, int r21) {
            r0 = r18 | 1
            int r9 = com.apple.android.music.library3.librarypin.o.m(r0)
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r10 = r19
            r8 = r20
            PhoneNumberField(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }

    private static final void PhoneNumberFieldPreview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = -1558578700(0xffffffffa319f9f4, float:-8.347076E-18)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L14
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L14
        L10:
            r9.I()
            goto L28
        L14:
            com.apple.mediaservices.amsuikit.pageview.controls.ComposableSingletons$PhoneNumberFieldKt r12 = com.apple.mediaservices.amsuikit.pageview.controls.ComposableSingletons$PhoneNumberFieldKt.INSTANCE
            oi.p r8 = r12.m372getLambda$1016958544$AMSUIKit_release()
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
            com.apple.mediaservices.amsuikit.pageview.controls.c r0 = new com.apple.mediaservices.amsuikit.pageview.controls.c
            r0.<init>(r13)
            r12.f85921d = r0
        L35:
            return
    }

    private static final kotlin.Unit PhoneNumberFieldPreview$lambda$5(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            PhoneNumberFieldPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(java.lang.String r0, O0.i r1, boolean r2, java.lang.String r3, boolean r4, p024b0.S0 r5, p308oi.l r6, int r7, int r8, p506z0.InterfaceC6988n r9, int r10) {
            kotlin.Unit r0 = PhoneNumberField$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(java.lang.String r0, p308oi.l r1) {
            kotlin.Unit r0 = PhoneNumberField$lambda$3$lambda$2(r1, r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = PhoneNumberFieldPreview$lambda$5(r0, r1, r2)
            return r0
    }
}
