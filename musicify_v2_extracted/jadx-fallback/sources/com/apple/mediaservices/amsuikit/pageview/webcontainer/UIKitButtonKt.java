package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aY\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;", "uiKitButton", "LO0/i;", "modifier", "", "subline", "", "enabled", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "buttonStyle", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading", "Lkotlin/Function0;", "", "onClick", "UIKitButtonControl", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitButtonKt {


    public static final void UIKitButtonControl(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton r16, O0.i r17, java.lang.String r18, boolean r19, com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r20, com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r21, p308oi.a<kotlin.Unit> r22, p506z0.InterfaceC6988n r23, int r24, int r25) {
            r1 = r16
            r0 = r20
            r7 = r22
            r8 = r24
            java.lang.String r2 = "uiKitButton"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "onClick"
            kotlin.jvm.internal.l.g(r7, r2)
            r2 = -768397124(0xffffffffd23330bc, float:-1.924042E11)
            r3 = r23
            z0.q r9 = r3.i(r2)
            r2 = r25 & 1
            if (r2 == 0) goto L22
            r2 = r8 | 6
            goto L32
        L22:
            r2 = r8 & 6
            if (r2 != 0) goto L31
            boolean r2 = r9.C(r1)
            if (r2 == 0) goto L2e
            r2 = 4
            goto L2f
        L2e:
            r2 = 2
        L2f:
            r2 = r2 | r8
            goto L32
        L31:
            r2 = r8
        L32:
            r3 = r25 & 2
            if (r3 == 0) goto L3b
            r2 = r2 | 48
        L38:
            r4 = r17
            goto L4d
        L3b:
            r4 = r8 & 48
            if (r4 != 0) goto L38
            r4 = r17
            boolean r5 = r9.O(r4)
            if (r5 == 0) goto L4a
            r5 = 32
            goto L4c
        L4a:
            r5 = 16
        L4c:
            r2 = r2 | r5
        L4d:
            r5 = r25 & 4
            if (r5 == 0) goto L56
            r2 = r2 | 384(0x180, float:5.38E-43)
        L53:
            r6 = r18
            goto L68
        L56:
            r6 = r8 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L53
            r6 = r18
            boolean r10 = r9.O(r6)
            if (r10 == 0) goto L65
            r10 = 256(0x100, float:3.59E-43)
            goto L67
        L65:
            r10 = 128(0x80, float:1.8E-43)
        L67:
            r2 = r2 | r10
        L68:
            r10 = r25 & 8
            if (r10 == 0) goto L71
            r2 = r2 | 3072(0xc00, float:4.305E-42)
        L6e:
            r11 = r19
            goto L83
        L71:
            r11 = r8 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L6e
            r11 = r19
            boolean r12 = r9.c(r11)
            if (r12 == 0) goto L80
            r12 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r12 = 1024(0x400, float:1.435E-42)
        L82:
            r2 = r2 | r12
        L83:
            r12 = r25 & 16
            if (r12 == 0) goto L8a
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            goto La5
        L8a:
            r13 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto La5
            r13 = 32768(0x8000, float:4.5918E-41)
            r13 = r13 & r8
            if (r13 != 0) goto L99
            boolean r13 = r9.O(r0)
            goto L9d
        L99:
            boolean r13 = r9.C(r0)
        L9d:
            if (r13 == 0) goto La2
            r13 = 16384(0x4000, float:2.2959E-41)
            goto La4
        La2:
            r13 = 8192(0x2000, float:1.148E-41)
        La4:
            r2 = r2 | r13
        La5:
            r13 = r25 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto Lad
        Lab:
            r2 = r2 | r14
            goto Lc4
        Lad:
            r14 = r14 & r8
            if (r14 != 0) goto Lc4
            if (r21 != 0) goto Lb4
            r14 = -1
            goto Lb8
        Lb4:
            int r14 = r21.ordinal()
        Lb8:
            boolean r14 = r9.e(r14)
            if (r14 == 0) goto Lc1
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lab
        Lc1:
            r14 = 65536(0x10000, float:9.1835E-41)
            goto Lab
        Lc4:
            r14 = r25 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lcd
            r2 = r2 | r15
        Lcb:
            r14 = r2
            goto Lde
        Lcd:
            r14 = r8 & r15
            if (r14 != 0) goto Lcb
            boolean r14 = r9.C(r7)
            if (r14 == 0) goto Lda
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto Ldc
        Lda:
            r14 = 524288(0x80000, float:7.34684E-40)
        Ldc:
            r2 = r2 | r14
            goto Lcb
        Lde:
            r2 = 599187(0x92493, float:8.3964E-40)
            r2 = r2 & r14
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r2 != r15) goto Lf9
            boolean r2 = r9.j()
            if (r2 != 0) goto Lee
            goto Lf9
        Lee:
            r9.I()
            r5 = r0
            r2 = r4
            r3 = r6
            r0 = r9
            r6 = r21
        Lf7:
            r4 = r11
            goto L13c
        Lf9:
            if (r3 == 0) goto Lfe
            O0.i$a r2 = O0.i.a.f14365a
            goto Lff
        Lfe:
            r2 = r4
        Lff:
            if (r5 == 0) goto L103
            r3 = 0
            goto L104
        L103:
            r3 = r6
        L104:
            r15 = 1
            if (r10 == 0) goto L109
            r4 = r15
            goto L10a
        L109:
            r4 = r11
        L10a:
            if (r12 == 0) goto L10e
            com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$BezeledFilled r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledFilled.INSTANCE
        L10e:
            r5 = r0
            if (r13 == 0) goto L115
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.NotLoading
            r6 = r0
            goto L117
        L115:
            r6 = r21
        L117:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt$UIKitButtonControl$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt$UIKitButtonControl$1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r7 = r3
            r11 = r4
            r10 = r5
            r12 = r6
            r6 = r2
            r1 = -1544522201(0xffffffffa3f07627, float:-2.6070892E-17)
            H0.h r2 = H0.i.c(r1, r15, r0, r9)
            int r0 = r14 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r4 = r0 | 48
            r5 = 1
            r1 = 0
            r0 = r16
            r3 = r9
            r0.RenderFrame(r1, r2, r3, r4, r5)
            r0 = r3
            r2 = r6
            r3 = r7
            r5 = r10
            r6 = r12
            goto Lf7
        L13c:
            z0.S0 r10 = r0.a0()
            if (r10 == 0) goto L14f
            com.apple.mediaservices.amsuikit.pageview.webcontainer.q r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.q
            r1 = r16
            r7 = r22
            r9 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L14f:
            return
    }

    private static final kotlin.Unit UIKitButtonControl$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton r11, O0.i r12, java.lang.String r13, boolean r14, com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r15, com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r16, p308oi.a r17, int r18, int r19, p506z0.InterfaceC6988n r20, int r21) {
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
            UIKitButtonControl(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton r0, O0.i r1, java.lang.String r2, boolean r3, com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r4, com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r5, p308oi.a r6, int r7, int r8, p506z0.InterfaceC6988n r9, int r10) {
            kotlin.Unit r0 = UIKitButtonControl$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }
}
