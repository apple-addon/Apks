package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class UIKitViewFactoryKt$makeTestNavView$1$Render$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo $pageInfo;
    final /* synthetic */ Nj.G $scope;
    final /* synthetic */ java.util.Stack<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> $viewStack;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt.C42981 this$0;

    public UIKitViewFactoryKt$makeTestNavView$1$Render$1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt.C42981 r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r2, java.util.Stack<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r3, Nj.G r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$pageInfo = r2
            r0.$viewStack = r3
            r0.$scope = r4
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r0, java.util.Stack r1, Nj.G r2) {
            kotlin.Unit r0 = invoke$lambda$12$lambda$6$lambda$5(r1, r2, r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r0, java.util.Stack r1, Nj.G r2) {
            kotlin.Unit r0 = invoke$lambda$12$lambda$4$lambda$3(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r0, Nj.G r1) {
            kotlin.Unit r0 = invoke$lambda$12$lambda$9$lambda$8(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r0, boolean r1) {
            kotlin.Unit r0 = invoke$lambda$12$lambda$2$lambda$1$lambda$0(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r0) {
            kotlin.Unit r0 = invoke$lambda$12$lambda$11$lambda$10(r0)
            return r0
    }

    private static final kotlin.Unit invoke$lambda$12$lambda$11$lambda$10(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r1) {
            com.apple.mediaservices.amskit.webcontainers.IView r0 = r1.getParent()
            if (r0 == 0) goto L17
            z0.t0 r1 = r1.getAnimated()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r0.dismiss(r1)
        L17:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit invoke$lambda$12$lambda$2$lambda$1$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r0, boolean r1) {
            z0.t0 r0 = r0.getAnimated()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit invoke$lambda$12$lambda$4$lambda$3(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r10, java.util.Stack r11, Nj.G r12) {
            int r0 = r10.getPushCount()
            int r2 = r0 + 1
            r6 = 0
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = 62
            r9 = 0
            r1 = r10
            com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r10 = com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo.copy$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r10 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt.access$makeTestNavView(r10, r11)
            r11.push(r10)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$2$1$1 r11 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$2$1$1
            r0 = 0
            r11.<init>(r1, r10, r0)
            r10 = 3
            Nj.C1699g.c(r12, r0, r0, r11, r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }

    private static final kotlin.Unit invoke$lambda$12$lambda$6$lambda$5(java.util.Stack r2, Nj.G r3, com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r4) {
            r2.pop()
            java.lang.Object r2 = p042bi.v.l0(r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r2
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$3$1$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$3$1$1
            r1 = 0
            r0.<init>(r4, r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit invoke$lambda$12$lambda$9$lambda$8(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r11, Nj.G r12) {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r0 = r11.getFactory()
            com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r1 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None
            com.apple.mediaservices.amskit.webcontainers.INavigationView r5 = r0.makeNavigationView(r1)
            java.util.Stack r0 = new java.util.Stack
            r0.<init>()
            int r1 = r11.getPageCount()
            int r4 = r1 + 1
            com.apple.mediaservices.amskit.webcontainers.INavigationView r7 = r11.getNavigationView()
            r6 = 0
            r8 = 0
            r3 = 0
            r9 = 40
            r10 = 0
            r2 = r11
            com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r11 = com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo.copy$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r11 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt.access$makeTestNavView(r11, r0)
            r0.add(r11)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1
            r1 = 0
            r0.<init>(r5, r11, r2, r1)
            r11 = 3
            Nj.C1699g.c(r12, r1, r1, r0, r11)
            com.apple.mediaservices.amskit.webcontainers.INavigationView r11 = r2.getNavigationView()
            z0.t0 r12 = r2.getAnimated()
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            r11.present(r5, r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
            r0 = this;
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.invoke(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final void invoke(p506z0.InterfaceC6988n r45, int r46) {
            r44 = this;
            r0 = r44
            r11 = r45
            r1 = r46 & 3
            r2 = 2
            if (r1 != r2) goto L14
            boolean r1 = r11.j()
            if (r1 != 0) goto L10
            goto L14
        L10:
            r11.I()
            return
        L14:
            O0.e$a r1 = O0.c.a.f14351n
            com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r2 = r0.$pageInfo
            java.util.Stack<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r3 = r0.$viewStack
            Nj.G r4 = r0.$scope
            O0.i$a r5 = O0.i.a.f14365a
            S.e$l r6 = S.C2057e.f18733c
            r7 = 48
            S.z r1 = S.C2099x.a(r6, r1, r11, r7)
            long r6 = r11.m()
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r11.q()
            O0.i r8 = O0.h.c(r5, r11)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r11.k()
            r26 = 0
            if (r10 == 0) goto L2c5
            r11.G()
            boolean r10 = r11.g()
            if (r10 == 0) goto L52
            r11.H(r9)
            goto L55
        L52:
            r11.r()
        L55:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r10, r11)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r1, r11)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r6)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r12, r11)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r13 = "page: "
            r8.<init>(r13)
            int r13 = r2.getPageCount()
            r8.append(r13)
            java.lang.String r13 = ", pushCount: "
            r8.append(r13)
            int r13 = r2.getPushCount()
            r8.append(r13)
            java.lang.String r8 = r8.toString()
            r21 = 0
            r23 = 0
            r13 = r2
            r2 = 0
            r14 = r3
            r15 = r4
            r3 = 0
            r16 = r5
            r17 = r6
            r5 = 0
            r18 = r7
            r7 = 0
            r19 = r1
            r1 = r8
            r8 = 0
            r20 = r9
            r9 = 0
            r22 = r10
            r10 = 0
            r24 = r12
            r12 = 0
            r25 = r13
            r13 = 0
            r27 = r14
            r28 = r15
            r14 = 0
            r29 = r16
            r16 = 0
            r30 = r17
            r17 = 0
            r31 = r18
            r18 = 0
            r32 = r19
            r19 = 0
            r33 = r20
            r20 = 0
            r34 = r24
            r24 = 0
            r35 = r25
            r25 = 262142(0x3fffe, float:3.67339E-40)
            r38 = r22
            r36 = r28
            r0 = r29
            r41 = r30
            r40 = r31
            r39 = r32
            r37 = r33
            r42 = r34
            r46 = r35
            r22 = r45
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r11 = r22
            S.e$k r1 = S.C2057e.f18731a
            O0.e$b r2 = O0.c.a.f14348j
            r3 = 0
            S.a1 r1 = S.Y0.a(r1, r2, r11, r3)
            long r4 = r11.m()
            int r2 = java.lang.Long.hashCode(r4)
            z0.J0 r4 = r11.q()
            O0.i r0 = O0.h.c(r0, r11)
            z0.c r5 = r11.k()
            if (r5 == 0) goto L2c1
            r11.G()
            boolean r5 = r11.g()
            if (r5 == 0) goto L120
            r5 = r37
            r11.H(r5)
        L11d:
            r5 = r38
            goto L124
        L120:
            r11.r()
            goto L11d
        L124:
            p506z0.H1.c(r1, r5, r11)
            r1 = r39
            p506z0.H1.c(r4, r1, r11)
            r1 = r40
            r4 = r41
            F9.k.e(r2, r11, r1, r11, r4)
            r1 = r42
            p506z0.H1.c(r0, r1, r11)
            r21 = 0
            r23 = 6
            java.lang.String r1 = "Animated"
            r2 = 0
            r0 = r3
            r3 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r24 = 0
            r25 = 262142(0x3fffe, float:3.67339E-40)
            r22 = r45
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r11 = r22
            z0.t0 r1 = r46.getAnimated()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r14 = 5004770(0x4c5de2, float:7.013177E-39)
            r11.P(r14)
            r15 = r46
            boolean r2 = r11.C(r15)
            java.lang.Object r3 = r11.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L187
            if (r3 != r9) goto L190
        L187:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.U r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.U
            r2 = 0
            r3.<init>(r15, r2)
            r11.t(r3)
        L190:
            r2 = r3
            oi.l r2 = (p308oi.l) r2
            r11.J()
            r4 = 0
            r5 = 0
            r3 = 0
            r7 = 0
            r8 = 124(0x7c, float:1.74E-43)
            r6 = r11
            p446w0.C6503t5.a(r1, r2, r3, r4, r5, r6, r7, r8)
            r11.u()
            r1 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
            r11.P(r1)
            boolean r2 = r11.C(r15)
            r3 = r27
            boolean r4 = r11.C(r3)
            r2 = r2 | r4
            r4 = r36
            boolean r5 = r11.C(r4)
            r2 = r2 | r5
            java.lang.Object r5 = r11.A()
            if (r2 != 0) goto L1c3
            if (r5 != r9) goto L1cb
        L1c3:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.V r5 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.V
            r5.<init>(r15, r3, r4)
            r11.t(r5)
        L1cb:
            oi.a r5 = (p308oi.a) r5
            r11.J()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitViewFactoryKt r16 = com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitViewFactoryKt.INSTANCE
            oi.q r10 = r16.m392getLambda$1903357842$AMSUIKit_release()
            r8 = 0
            r2 = r9
            r9 = 0
            r6 = r2
            r2 = 0
            r27 = r3
            r3 = 0
            r36 = r4
            r4 = 0
            r7 = r1
            r1 = r5
            r5 = 0
            r12 = r6
            r6 = 0
            r13 = r7
            r7 = 0
            r17 = r12
            r12 = 805306368(0x30000000, float:4.656613E-10)
            r18 = r13
            r13 = 510(0x1fe, float:7.15E-43)
            r25 = r15
            r43 = r17
            r15 = r18
            r0 = r27
            r14 = r36
            p446w0.L.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r11.P(r15)
            boolean r1 = r11.C(r0)
            boolean r2 = r11.C(r14)
            r1 = r1 | r2
            r15 = r25
            boolean r2 = r11.C(r15)
            r1 = r1 | r2
            java.lang.Object r2 = r11.A()
            if (r1 != 0) goto L21b
            r1 = r43
            if (r2 != r1) goto L225
            goto L21d
        L21b:
            r1 = r43
        L21d:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.W r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.W
            r2.<init>(r15, r0, r14)
            r11.t(r2)
        L225:
            oi.a r2 = (p308oi.a) r2
            r11.J()
            int r0 = r15.getPushCount()
            if (r0 == 0) goto L232
            r3 = 1
            goto L233
        L232:
            r3 = 0
        L233:
            oi.q r10 = r16.getLambda$754858341$AMSUIKit_release()
            r8 = 0
            r9 = 0
            r17 = r1
            r1 = r2
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r12 = 805306368(0x30000000, float:4.656613E-10)
            r13 = 506(0x1fa, float:7.09E-43)
            r0 = r17
            p446w0.L.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r1 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r11.P(r1)
            boolean r1 = r11.C(r15)
            boolean r2 = r11.C(r14)
            r1 = r1 | r2
            java.lang.Object r2 = r11.A()
            if (r1 != 0) goto L261
            if (r2 != r0) goto L269
        L261:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.X r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.X
            r2.<init>(r15, r14)
            r11.t(r2)
        L269:
            r1 = r2
            oi.a r1 = (p308oi.a) r1
            r11.J()
            oi.q r10 = r16.m393getLambda$701554714$AMSUIKit_release()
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
            boolean r1 = r11.C(r15)
            java.lang.Object r2 = r11.A()
            if (r1 != 0) goto L294
            if (r2 != r0) goto L29c
        L294:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.Y r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.Y
            r2.<init>(r15)
            r11.t(r2)
        L29c:
            r1 = r2
            oi.a r1 = (p308oi.a) r1
            r11.J()
            oi.q r10 = r16.getLambda$2136999527$AMSUIKit_release()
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
            r11.u()
            r0 = r44
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1 r0 = r0.this$0
            r1 = 0
            r0.RenderSubViews(r11, r1)
            return
        L2c1:
            Nj.K.g()
            throw r26
        L2c5:
            Nj.K.g()
            throw r26
    }
}
