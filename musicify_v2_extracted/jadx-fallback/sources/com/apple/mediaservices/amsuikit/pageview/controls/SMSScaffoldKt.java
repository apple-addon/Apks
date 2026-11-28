package com.apple.mediaservices.amsuikit.pageview.controls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\r\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "LO0/i;", "modifier", "continueButtonModifier", "onContinue", "", "isLoading", "continueEnabled", "Lkotlin/Function1;", "LS/A;", "content", "SMSScaffold", "(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;Lz0/n;II)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SMSScaffoldKt {
    public static final void SMSScaffold(p308oi.a<kotlin.Unit> r32, O0.i r33, O0.i r34, p308oi.a<kotlin.Unit> r35, boolean r36, boolean r37, p308oi.q<? super S.A, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r38, p506z0.InterfaceC6988n r39, int r40, int r41) {
            r1 = r32
            r4 = r35
            r5 = r36
            r7 = r38
            r8 = r40
            java.lang.String r0 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onContinue"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = -1786391796(0xffffffff9585d30c, float:-5.4051245E-26)
            r2 = r39
            z0.q r12 = r2.i(r0)
            r0 = r41 & 1
            if (r0 == 0) goto L29
            r0 = r8 | 6
            goto L39
        L29:
            r0 = r8 & 6
            if (r0 != 0) goto L38
            boolean r0 = r12.C(r1)
            if (r0 == 0) goto L35
            r0 = 4
            goto L36
        L35:
            r0 = 2
        L36:
            r0 = r0 | r8
            goto L39
        L38:
            r0 = r8
        L39:
            r6 = r41 & 2
            if (r6 == 0) goto L42
            r0 = r0 | 48
        L3f:
            r9 = r33
            goto L54
        L42:
            r9 = r8 & 48
            if (r9 != 0) goto L3f
            r9 = r33
            boolean r10 = r12.O(r9)
            if (r10 == 0) goto L51
            r10 = 32
            goto L53
        L51:
            r10 = 16
        L53:
            r0 = r0 | r10
        L54:
            r10 = r41 & 4
            if (r10 == 0) goto L5d
            r0 = r0 | 384(0x180, float:5.38E-43)
        L5a:
            r11 = r34
            goto L6f
        L5d:
            r11 = r8 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L5a
            r11 = r34
            boolean r13 = r12.O(r11)
            if (r13 == 0) goto L6c
            r13 = 256(0x100, float:3.59E-43)
            goto L6e
        L6c:
            r13 = 128(0x80, float:1.8E-43)
        L6e:
            r0 = r0 | r13
        L6f:
            r13 = r41 & 8
            if (r13 == 0) goto L76
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L86
        L76:
            r13 = r8 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L86
            boolean r13 = r12.C(r4)
            if (r13 == 0) goto L83
            r13 = 2048(0x800, float:2.87E-42)
            goto L85
        L83:
            r13 = 1024(0x400, float:1.435E-42)
        L85:
            r0 = r0 | r13
        L86:
            r13 = r41 & 16
            if (r13 == 0) goto L8d
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            goto L9d
        L8d:
            r13 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9d
            boolean r13 = r12.c(r5)
            if (r13 == 0) goto L9a
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r13 = 8192(0x2000, float:1.148E-41)
        L9c:
            r0 = r0 | r13
        L9d:
            r13 = r41 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La7
            r0 = r0 | r14
        La4:
            r13 = r37
            goto Lb9
        La7:
            r13 = r8 & r14
            if (r13 != 0) goto La4
            r13 = r37
            boolean r14 = r12.c(r13)
            if (r14 == 0) goto Lb6
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r0 = r0 | r14
        Lb9:
            r14 = r41 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lc2
            r0 = r0 | r16
            goto Ld2
        Lc2:
            r14 = r8 & r16
            if (r14 != 0) goto Ld2
            boolean r14 = r12.C(r7)
            if (r14 == 0) goto Lcf
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r14 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r0 = r0 | r14
        Ld2:
            r14 = 599187(0x92493, float:8.3964E-40)
            r14 = r14 & r0
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r14 != r15) goto Le9
            boolean r14 = r12.j()
            if (r14 != 0) goto Le2
            goto Le9
        Le2:
            r12.I()
            r2 = r9
            r3 = r11
            goto L273
        Le9:
            O0.i$a r15 = O0.i.a.f14365a
            if (r6 == 0) goto Lef
            r6 = r15
            goto Lf0
        Lef:
            r6 = r9
        Lf0:
            if (r10 == 0) goto Lf3
            r11 = r15
        Lf3:
            O0.e$a r9 = O0.c.a.f14351n
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r14 = S.C2062f1.d(r15, r10)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r10 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r3 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r10 = r10.getColorScheme(r12, r3)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r10 = r10.getAppleColorScheme()
            r34 = r3
            long r3 = r10.m504getSystemBackgroundSecondary0d7_KjU()
            V0.a0$a r10 = V0.a0.f23213a
            O0.i r3 = K.C1565w.b(r14, r3, r10)
            O0.i r3 = r3.d1(r6)
            S.e$l r4 = S.C2057e.f18733c
            r10 = 48
            S.z r9 = S.C2099x.a(r4, r9, r12, r10)
            r14 = r3
            long r2 = r12.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r12.T()
            O0.i r14 = O0.h.c(r14, r12)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            r18 = r2
            boolean r2 = r12.f86139S
            if (r2 == 0) goto L141
            r12.H(r10)
            goto L144
        L141:
            r12.r()
        L144:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r2, r12)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r9, r12)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r18)
            r18 = r9
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r3, r9)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r3)
            r19 = r9
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r9, r12)
            S.B r14 = S.B.f18549a
            r20 = r9
            r9 = 5004770(0x4c5de2, float:7.013177E-39)
            r12.P(r9)
            r9 = r0 & 14
            r21 = r10
            r13 = 4
            if (r9 != r13) goto L178
            r9 = 1
            goto L179
        L178:
            r9 = 0
        L179:
            java.lang.Object r13 = r12.A()
            r17 = r9
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r17 != 0) goto L185
            if (r13 != r9) goto L18e
        L185:
            com.apple.mediaservices.amsuikit.pageview.controls.f r13 = new com.apple.mediaservices.amsuikit.pageview.controls.f
            r10 = 0
            r13.<init>(r10, r1)
            r12.t(r13)
        L18e:
            oi.a r13 = (p308oi.a) r13
            r10 = 0
            r12.Y(r10)
            r17 = r14
            r14 = 1
            r23 = r9
            r22 = r10
            r9 = 0
            r24 = r11
            r11 = r13
            r13 = 0
            r30 = r17
            r27 = r18
            r28 = r19
            r29 = r20
            r26 = r21
            r1 = r22
            r31 = r23
            r25 = r24
            com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt.m426ModalTopBar3JVO9M(r9, r11, r12, r13, r14)
            r9 = 20
            float r9 = (float) r9
            r10 = 0
            r11 = 2
            O0.i r9 = S.O0.h(r15, r9, r10, r11)
            O0.e$a r10 = O0.c.a.f14350m
            S.z r4 = S.C2099x.a(r4, r10, r12, r1)
            long r10 = r12.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r12.T()
            O0.i r9 = O0.h.c(r9, r12)
            r12.G()
            boolean r13 = r12.f86139S
            if (r13 == 0) goto L1de
            r13 = r26
            r12.H(r13)
            goto L1e1
        L1de:
            r12.r()
        L1e1:
            p506z0.H1.c(r4, r2, r12)
            r2 = r27
            p506z0.H1.c(r11, r2, r12)
            r2 = r28
            J3.C1366x.f(r10, r12, r2, r12, r3)
            r2 = r29
            p506z0.H1.c(r9, r2, r12)
            int r2 = r0 >> 15
            r2 = r2 & 112(0x70, float:1.57E-43)
            r2 = r34 | r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r30
            r7.invoke(r3, r12, r2)
            r2 = 1
            r12.Y(r2)
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = r3.a(r4, r2)
            E1.M.c(r3, r12)
            int r3 = com.apple.applemediaservices.amsuikit.R.string.continue_button_text
            java.lang.String r9 = O1.q.s(r12, r3)
            r3 = r25
            O0.i r10 = S.C2062f1.e(r3, r4)
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState$Companion r4 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.Companion
            r11 = 0
            r13 = 2
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r14 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.Companion.fromBool$default(r4, r5, r11, r13, r11)
            r4 = 5004770(0x4c5de2, float:7.013177E-39)
            r12.P(r4)
            r4 = r0 & 7168(0x1c00, float:1.0045E-41)
            r11 = 2048(0x800, float:2.87E-42)
            if (r4 != r11) goto L231
            r4 = r2
            goto L232
        L231:
            r4 = r1
        L232:
            java.lang.Object r11 = r12.A()
            if (r4 != 0) goto L240
            r4 = r31
            if (r11 != r4) goto L23d
            goto L240
        L23d:
            r13 = r35
            goto L24b
        L240:
            com.apple.mediaservices.amsuikit.pageview.controls.g r11 = new com.apple.mediaservices.amsuikit.pageview.controls.g
            r4 = 0
            r13 = r35
            r11.<init>(r4, r13)
            r12.t(r11)
        L24b:
            oi.a r11 = (p308oi.a) r11
            r12.Y(r1)
            int r0 = r0 >> 6
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r15
            r15 = r11
            r11 = 0
            r13 = 0
            r18 = 20
            r17 = r0
            r16 = r12
            r12 = r37
            com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r12 = r16
            r0 = 25
            float r0 = (float) r0
            O0.i r0 = S.C2062f1.f(r1, r0)
            E1.M.c(r0, r12)
            r12.Y(r2)
            r2 = r6
        L273:
            z0.S0 r10 = r12.a0()
            if (r10 == 0) goto L288
            com.apple.mediaservices.amsuikit.pageview.controls.h r0 = new com.apple.mediaservices.amsuikit.pageview.controls.h
            r1 = r32
            r4 = r35
            r6 = r37
            r9 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L288:
            return
    }

    private static final kotlin.Unit SMSScaffold$lambda$5$lambda$1$lambda$0(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit SMSScaffold$lambda$5$lambda$4$lambda$3(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit SMSScaffold$lambda$6(p308oi.a r11, O0.i r12, O0.i r13, p308oi.a r14, boolean r15, boolean r16, p308oi.q r17, int r18, int r19, p506z0.InterfaceC6988n r20, int r21) {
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
            SMSScaffold(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }

    public static /* synthetic */ kotlin.Unit a(p308oi.a r0) {
            kotlin.Unit r0 = SMSScaffold$lambda$5$lambda$4$lambda$3(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(p308oi.a r0) {
            kotlin.Unit r0 = SMSScaffold$lambda$5$lambda$1$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(p308oi.a r0, O0.i r1, O0.i r2, p308oi.a r3, boolean r4, boolean r5, p308oi.q r6, int r7, int r8, p506z0.InterfaceC6988n r9, int r10) {
            kotlin.Unit r0 = SMSScaffold$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }
}
