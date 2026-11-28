package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3 implements p308oi.r<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State, kotlin.Unit>, com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State, kotlin.Unit> $state;

    public NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State, kotlin.Unit> r1) {
            r0 = this;
            r0.$state = r1
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$3$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0, boolean r1) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$11$lambda$10$lambda$9(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r0, com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State r1) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$5$lambda$4(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r0) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$8$lambda$7(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(java.lang.String r0) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$16$lambda$15(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit g() {
            kotlin.Unit r0 = invoke$lambda$17$lambda$8$lambda$7$lambda$6()
            return r0
    }

    public static /* synthetic */ kotlin.Unit h(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r0, com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State r1) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$1$lambda$0(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit i(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0, boolean r1) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$14$lambda$13$lambda$12(r0, r1)
            return r0
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$1$lambda$0(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r9, com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State r10) {
            int r0 = r10.getModalNumber()
            r1 = 1
            int r0 = r0 + r1
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State r3 = r10.copy(r0, r1)
            r7 = 14
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r2 = r9
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.addModal$default(r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$11$lambda$10$lambda$9(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0, boolean r1) {
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r0 = r0.getModal$AMSUIKit_release()
            r0.setAllowDismiss(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$14$lambda$13$lambda$12(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0, boolean r1) {
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r0 = r0.getModal$AMSUIKit_release()
            r0.setEnableBackButton(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$16$lambda$15(java.lang.String r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$3$lambda$2(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1) {
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r1.requestClose$AMSUIKit_release(r0)
            return r0
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$5$lambda$4(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r4, com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State r5) {
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r4 = r4.currentModal()
            int r0 = r5.getPageNumber()
            r1 = 1
            int r0 = r0 + r1
            r2 = 0
            r3 = 0
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State r5 = com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State.copy$default(r5, r3, r0, r1, r2)
            r4.addPage(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$8$lambda$7(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r1) {
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.currentModal()
            com.apple.mediaservices.amsuikit.modalbottomsheet.p r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.p
            r0.<init>()
            r1.popPage(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$8$lambda$7$lambda$6() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // p308oi.r
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State, kotlin.Unit> r1, com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r0 = this;
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope) r1
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State r2 = (com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r0.invoke(r1, r2, r3, r4)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final void invoke(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State, kotlin.Unit> r57, com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview.State r58, p506z0.InterfaceC6988n r59, int r60) {
            r56 = this;
            r0 = r57
            r1 = r58
            r11 = r59
            java.lang.String r2 = "$this$NavigableModalBottomSheet"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "pageState"
            kotlin.jvm.internal.l.g(r1, r2)
            r2 = r56
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State, kotlin.Unit> r2 = r2.$state
            O0.i$a r3 = O0.i.a.f14365a
            S.e$l r4 = S.C2057e.f18733c
            O0.e$a r5 = O0.c.a.f14350m
            r6 = 0
            S.z r4 = S.C2099x.a(r4, r5, r11, r6)
            long r7 = r11.m()
            int r5 = java.lang.Long.hashCode(r7)
            z0.J0 r7 = r11.q()
            O0.i r8 = O0.h.c(r3, r11)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r11.k()
            r27 = 0
            if (r10 == 0) goto L3ba
            r11.G()
            boolean r10 = r11.g()
            if (r10 == 0) goto L4b
            r11.H(r9)
            goto L4e
        L4b:
            r11.r()
        L4e:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r10, r11)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r4, r11)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r5, r7)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r5)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r12, r11)
            r8 = r2
            java.lang.String r2 = java.lang.String.valueOf(r1)
            r22 = 0
            r24 = 0
            r13 = r3
            r3 = 0
            r14 = r4
            r15 = r5
            r4 = 0
            r16 = r6
            r17 = r7
            r6 = 0
            r18 = r8
            r8 = 0
            r19 = r9
            r9 = 0
            r20 = r10
            r10 = 0
            r21 = r12
            r11 = 0
            r23 = r13
            r13 = 0
            r25 = r14
            r14 = 0
            r28 = r15
            r26 = r16
            r15 = 0
            r29 = r17
            r17 = 0
            r30 = r18
            r18 = 0
            r31 = r19
            r19 = 0
            r32 = r20
            r20 = 0
            r33 = r21
            r21 = 0
            r34 = r25
            r25 = 0
            r35 = r26
            r26 = 262142(0x3fffe, float:3.67339E-40)
            r36 = r23
            r41 = r28
            r40 = r29
            r0 = r30
            r37 = r31
            r38 = r32
            r42 = r33
            r39 = r34
            r23 = r59
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r11 = r23
            r15 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r11.P(r15)
            r2 = r60 & 112(0x70, float:1.57E-43)
            r3 = 48
            r2 = r2 ^ r3
            r16 = 1
            r4 = 32
            if (r2 <= r4) goto Le4
            boolean r5 = r11.O(r1)
            if (r5 != 0) goto Le8
        Le4:
            r5 = r60 & 48
            if (r5 != r4) goto Leb
        Le8:
            r6 = r16
            goto Led
        Leb:
            r6 = r35
        Led:
            java.lang.Object r5 = r11.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != 0) goto Lf7
            if (r5 != r7) goto Lff
        Lf7:
            com.apple.mediaservices.amsuikit.modalbottomsheet.q r5 = new com.apple.mediaservices.amsuikit.modalbottomsheet.q
            r5.<init>(r0, r1)
            r11.t(r5)
        Lff:
            oi.a r5 = (p308oi.a) r5
            r11.J()
            com.apple.mediaservices.amsuikit.modalbottomsheet.ComposableSingletons$NavigableModalBottomSheetKt r17 = com.apple.mediaservices.amsuikit.modalbottomsheet.ComposableSingletons$NavigableModalBottomSheetKt.INSTANCE
            oi.q r11 = r17.getLambda$1361925162$AMSUIKit_release()
            r9 = 0
            r10 = 0
            r6 = r3
            r3 = 0
            r8 = r4
            r4 = 0
            r12 = r2
            r2 = r5
            r5 = 0
            r13 = r6
            r6 = 0
            r14 = r7
            r7 = 0
            r18 = r8
            r8 = 0
            r19 = r13
            r13 = 805306368(0x30000000, float:4.656613E-10)
            r20 = r14
            r14 = 510(0x1fe, float:7.15E-43)
            r44 = r12
            r15 = r20
            r12 = r59
            p446w0.L.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r11 = r12
            r2 = 5004770(0x4c5de2, float:7.013177E-39)
            r11.P(r2)
            r3 = r57
            boolean r4 = r11.C(r3)
            java.lang.Object r5 = r11.A()
            if (r4 != 0) goto L140
            if (r5 != r15) goto L148
        L140:
            com.apple.mediaservices.amsuikit.modalbottomsheet.r r5 = new com.apple.mediaservices.amsuikit.modalbottomsheet.r
            r5.<init>(r3)
            r11.t(r5)
        L148:
            oi.a r5 = (p308oi.a) r5
            r11.J()
            oi.q r11 = r17.m371getLambda$1582269727$AMSUIKit_release()
            r9 = 0
            r10 = 0
            r3 = 0
            r4 = 0
            r6 = r2
            r2 = r5
            r5 = 0
            r7 = r6
            r6 = 0
            r8 = r7
            r7 = 0
            r12 = r8
            r8 = 0
            r13 = 805306368(0x30000000, float:4.656613E-10)
            r14 = 510(0x1fe, float:7.15E-43)
            r12 = r59
            p446w0.L.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r11 = r12
            r2 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r11.P(r2)
            r12 = r44
            r8 = 32
            if (r12 <= r8) goto L17a
            boolean r2 = r11.O(r1)
            if (r2 != 0) goto L17d
        L17a:
            r14 = 48
            goto L180
        L17d:
            r14 = 48
            goto L184
        L180:
            r2 = r60 & 48
            if (r2 != r8) goto L187
        L184:
            r6 = r16
            goto L189
        L187:
            r6 = r35
        L189:
            java.lang.Object r2 = r11.A()
            if (r6 != 0) goto L191
            if (r2 != r15) goto L199
        L191:
            com.apple.mediaservices.amsuikit.modalbottomsheet.s r2 = new com.apple.mediaservices.amsuikit.modalbottomsheet.s
            r2.<init>(r0, r1)
            r11.t(r2)
        L199:
            r1 = r2
            oi.a r1 = (p308oi.a) r1
            r11.J()
            oi.q r10 = r17.getLambda$82338$AMSUIKit_release()
            r8 = 0
            r9 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r12 = 805306368(0x30000000, float:4.656613E-10)
            r13 = 510(0x1fe, float:7.15E-43)
            p446w0.L.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r1 = 5004770(0x4c5de2, float:7.013177E-39)
            r11.P(r1)
            java.lang.Object r2 = r11.A()
            if (r2 != r15) goto L1c6
            com.apple.mediaservices.amsuikit.modalbottomsheet.t r2 = new com.apple.mediaservices.amsuikit.modalbottomsheet.t
            r2.<init>(r0)
            r11.t(r2)
        L1c6:
            oi.a r2 = (p308oi.a) r2
            r11.J()
            oi.q r10 = r17.getLambda$1582434403$AMSUIKit_release()
            r8 = 0
            r9 = 0
            r12 = r1
            r1 = r2
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r45 = r12
            r12 = 805306374(0x30000006, float:4.656616E-10)
            r13 = 510(0x1fe, float:7.15E-43)
            r0 = r45
            p446w0.L.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            O0.e$b r9 = O0.c.a.f14349k
            S.e$k r10 = S.C2057e.f18731a
            S.a1 r1 = S.Y0.a(r10, r9, r11, r14)
            long r2 = r11.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r11.q()
            r12 = r36
            O0.i r4 = O0.h.c(r12, r11)
            z0.c r5 = r11.k()
            if (r5 == 0) goto L3b6
            r11.G()
            boolean r5 = r11.g()
            if (r5 == 0) goto L216
            r13 = r37
            r11.H(r13)
        L213:
            r5 = r38
            goto L21c
        L216:
            r13 = r37
            r11.r()
            goto L213
        L21c:
            p506z0.H1.c(r1, r5, r11)
            r1 = r39
            p506z0.H1.c(r3, r1, r11)
            r3 = r40
            r6 = r41
            F9.k.e(r2, r11, r3, r11, r6)
            r2 = r42
            p506z0.H1.c(r4, r2, r11)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r4 = r57.getModal$AMSUIKit_release()
            boolean r4 = r4.getAllowDismiss()
            r11.P(r0)
            r7 = r57
            boolean r8 = r11.C(r7)
            java.lang.Object r14 = r11.A()
            if (r8 != 0) goto L249
            if (r14 != r15) goto L251
        L249:
            com.apple.mediaservices.amsuikit.modalbottomsheet.u r14 = new com.apple.mediaservices.amsuikit.modalbottomsheet.u
            r14.<init>(r7)
            r11.t(r14)
        L251:
            oi.l r14 = (p308oi.l) r14
            r11.J()
            r34 = r1
            r1 = r4
            r4 = 0
            r32 = r5
            r5 = 0
            r29 = r3
            r3 = 0
            r7 = 0
            r8 = 124(0x7c, float:1.74E-43)
            r33 = r2
            r28 = r6
            r6 = r11
            r2 = r14
            p446w0.C6503t5.a(r1, r2, r3, r4, r5, r6, r7, r8)
            r21 = 0
            r23 = 6
            java.lang.String r1 = "allowDismissByDrag"
            r2 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r11 = r9
            r9 = 0
            r16 = r10
            r14 = r11
            r10 = 0
            r36 = r12
            r12 = 0
            r31 = r13
            r13 = 0
            r17 = r14
            r20 = r15
            r14 = 0
            r18 = r16
            r16 = 0
            r22 = r17
            r17 = 0
            r24 = r18
            r18 = 0
            r43 = 48
            r19 = 0
            r25 = r20
            r20 = 0
            r26 = r24
            r24 = 0
            r30 = r25
            r25 = 262142(0x3fffe, float:3.67339E-40)
            r53 = r22
            r54 = r26
            r50 = r28
            r49 = r29
            r52 = r30
            r46 = r31
            r47 = r32
            r51 = r33
            r48 = r34
            r0 = r43
            r22 = r59
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r11 = r22
            r11.u()
            r14 = r53
            r1 = r54
            S.a1 r0 = S.Y0.a(r1, r14, r11, r0)
            long r1 = r11.m()
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r11.q()
            r12 = r36
            O0.i r3 = O0.h.c(r12, r11)
            z0.c r4 = r11.k()
            if (r4 == 0) goto L3b2
            r11.G()
            boolean r4 = r11.g()
            if (r4 == 0) goto L2f8
            r13 = r46
            r11.H(r13)
        L2f5:
            r5 = r47
            goto L2fc
        L2f8:
            r11.r()
            goto L2f5
        L2fc:
            p506z0.H1.c(r0, r5, r11)
            r14 = r48
            p506z0.H1.c(r2, r14, r11)
            r0 = r49
            r15 = r50
            F9.k.e(r1, r11, r0, r11, r15)
            r2 = r51
            p506z0.H1.c(r3, r2, r11)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r0 = r57.getModal$AMSUIKit_release()
            boolean r0 = r0.getEnableBackButton()
            r12 = 5004770(0x4c5de2, float:7.013177E-39)
            r11.P(r12)
            r3 = r57
            boolean r1 = r11.C(r3)
            java.lang.Object r2 = r11.A()
            r8 = r52
            if (r1 != 0) goto L32e
            if (r2 != r8) goto L336
        L32e:
            com.apple.mediaservices.amsuikit.modalbottomsheet.v r2 = new com.apple.mediaservices.amsuikit.modalbottomsheet.v
            r2.<init>(r3)
            r11.t(r2)
        L336:
            r1 = r2
            oi.l r1 = (p308oi.l) r1
            r11.J()
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = 0
            r7 = 124(0x7c, float:1.74E-43)
            r5 = r11
            p446w0.C6503t5.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r20 = 0
            r22 = 6
            java.lang.String r0 = "allowBackButton"
            r1 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r14 = r8
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r30 = r14
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r23 = 0
            r24 = 262142(0x3fffe, float:3.67339E-40)
            r21 = r59
            r55 = r30
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r11 = r21
            r11.u()
            r0 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r11.P(r0)
            java.lang.Object r0 = r11.A()
            r14 = r55
            if (r0 != r14) goto L38d
            com.apple.mediaservices.amsuikit.modalbottomsheet.w r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.w
            r0.<init>()
            r11.t(r0)
        L38d:
            r1 = r0
            oi.l r1 = (p308oi.l) r1
            r11.J()
            r16 = 54
            r17 = 0
            java.lang.String r0 = ""
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r18 = 8388604(0x7ffffc, float:1.1754938E-38)
            r15 = r59
            p446w0.I5.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r59.u()
            return
        L3b2:
            Nj.K.g()
            throw r27
        L3b6:
            Nj.K.g()
            throw r27
        L3ba:
            Nj.K.g()
            throw r27
    }
}
