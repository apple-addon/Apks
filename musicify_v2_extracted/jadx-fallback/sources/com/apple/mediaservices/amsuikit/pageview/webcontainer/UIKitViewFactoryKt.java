package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;", "pageInfo", "Ljava/util/Stack;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "viewStack", "makeTestNavView", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "ViewNavigationPreview", "(Lz0/n;I)V", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitViewFactoryKt {
    private static final java.lang.String TAG = "UIKitViewFactory";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> $animated;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView $rootView;
        final /* synthetic */ Nj.G $scope;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory $viewFactory;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2, Nj.G r3, p506z0.InterfaceC7000t0<java.lang.Boolean> r4) {
                r0 = this;
                r0.$viewFactory = r1
                r0.$rootView = r2
                r0.$scope = r3
                r0.$animated = r4
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r0, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, p506z0.InterfaceC7000t0 r2, Nj.G r3) {
                kotlin.Unit r0 = invoke$lambda$3$lambda$2$lambda$1(r0, r1, r2, r3)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$3$lambda$2$lambda$1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r8, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r9, p506z0.InterfaceC7000t0 r10, Nj.G r11) {
                com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r0 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None
                com.apple.mediaservices.amskit.webcontainers.INavigationView r4 = r8.makeNavigationView(r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo
                r2 = 0
                r3 = 0
                r5 = r8
                r6 = r9
                r7 = r10
                r1.<init>(r2, r3, r4, r5, r6, r7)
                java.util.Stack r8 = new java.util.Stack
                r8.<init>()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r9 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt.access$makeTestNavView(r1, r8)
                r8.push(r9)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1$1$1$1$navView$1$1 r8 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1$1$1$1$navView$1$1
                r10 = 0
                r8.<init>(r4, r9, r1, r10)
                r9 = 3
                Nj.C1699g.c(r11, r10, r10, r8, r9)
                r8 = 1
                r6.present(r4, r8)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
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

        public final void invoke(p506z0.InterfaceC6988n r16, int r17) {
                r15 = this;
                r10 = r16
                r0 = r17 & 3
                r1 = 2
                if (r0 != r1) goto L12
                boolean r0 = r10.j()
                if (r0 != 0) goto Le
                goto L12
            Le:
                r10.I()
                return
            L12:
                O0.i$a r0 = O0.i.a.f14365a
                r1 = 1065353216(0x3f800000, float:1.0)
                O0.i r0 = S.C2062f1.d(r0, r1)
                long r1 = V0.C2558y.f23308f
                V0.a0$a r3 = V0.a0.f23213a
                O0.i r0 = K.C1565w.b(r0, r1, r3)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r1 = r15.$viewFactory
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r13 = r15.$rootView
                Nj.G r2 = r15.$scope
                z0.t0<java.lang.Boolean> r15 = r15.$animated
                O0.e r3 = O0.c.a.f14339a
                r4 = 0
                m1.a0 r3 = S.C2076l.d(r3, r4)
                long r4 = r10.m()
                int r4 = java.lang.Long.hashCode(r4)
                z0.J0 r5 = r10.q()
                O0.i r0 = O0.h.c(r0, r10)
                o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
                r6.getClass()
                o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r7 = r10.k()
                r14 = 0
                if (r7 == 0) goto Lee
                r10.G()
                boolean r7 = r10.g()
                if (r7 == 0) goto L5c
                r10.H(r6)
                goto L5f
            L5c:
                r10.r()
            L5f:
                o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r3, r6, r10)
                o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r5, r3, r10)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
                o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r10, r3, r4)
                o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r10, r3)
                o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r0, r3, r10)
                r0 = -1224400529(0xffffffffb705216f, float:-7.935202E-6)
                r10.P(r0)
                boolean r0 = r10.C(r1)
                boolean r3 = r10.C(r13)
                r0 = r0 | r3
                boolean r3 = r10.C(r2)
                r0 = r0 | r3
                java.lang.Object r3 = r10.A()
                if (r0 != 0) goto L9a
                z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != r0) goto La2
            L9a:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.T r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.T
                r3.<init>(r1, r13, r15, r2)
                r10.t(r3)
            La2:
                r0 = r3
                oi.a r0 = (p308oi.a) r0
                r10.J()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitViewFactoryKt r15 = com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitViewFactoryKt.INSTANCE
                oi.q r9 = r15.getLambda$1108897357$AMSUIKit_release()
                r7 = 0
                r8 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r11 = 805306368(0x30000000, float:4.656613E-10)
                r12 = 510(0x1fe, float:7.15E-43)
                p446w0.L.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                z0.D1 r15 = r13.getPresentedView$AMSUIKit_release()
                java.lang.Object r15 = r15.getValue()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView r15 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView) r15
                if (r15 == 0) goto Lcd
                I.b0 r14 = r15.getState()
            Lcd:
                r15 = -1958481786(0xffffffff8b43f086, float:-3.7736584E-32)
                r10.P(r15)
                if (r14 == 0) goto Le7
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1$1$2 r15 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1$1$2
                r15.<init>(r13)
                r0 = 1210982318(0x482e1fae, float:178302.72)
                r1 = 1
                H0.h r15 = H0.i.c(r0, r1, r15, r10)
                r0 = 48
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.ModalDialogForBottomSheet(r14, r15, r10, r0)
            Le7:
                r10.J()
                r10.u()
                return
            Lee:
                Nj.K.g()
                throw r14
        }
    }


    private static final void ViewNavigationPreview(p506z0.InterfaceC6988n r13, int r14) {
            r0 = 1
            r1 = 602288583(0x23e631c7, float:2.4957731E-17)
            z0.q r10 = r13.i(r1)
            if (r14 != 0) goto L16
            boolean r13 = r10.j()
            if (r13 != 0) goto L11
            goto L16
        L11:
            r10.I()
            goto La5
        L16:
            java.lang.Object r13 = r10.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r1) goto L28
            z0.S r13 = p506z0.V.f85954a
            ei.e r13 = r10.p()
            z0.e1 r13 = I.B0.f(r13, r10)
        L28:
            r4 = r13
            Nj.G r4 = (Nj.G) r4
            z0.E1 r13 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r13 = r10.y(r13)
            r3 = r13
            android.content.Context r3 = (android.content.Context) r3
            r13 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r10.P(r13)
            java.lang.Object r2 = r10.A()
            if (r2 != r1) goto L49
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            z0.C0 r2 = C4.f.h(r2)
            r10.t(r2)
        L49:
            r8 = r2
            z0.t0 r8 = (p506z0.InterfaceC7000t0) r8
            r9 = 0
            java.lang.Object r2 = J3.C.d(r13, r10, r9)
            if (r2 != r1) goto L6e
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory
            r5 = 0
            Qj.y0 r5 = Qj.z0.a(r5)
            java.lang.ref.WeakReference r6 = new java.lang.ref.WeakReference
            r6.<init>(r3)
            Qj.y0 r6 = Qj.z0.a(r6)
            com.apple.mediaservices.amskit.bag.BagStub r7 = new com.apple.mediaservices.amskit.bag.BagStub
            r7.<init>()
            r2.<init>(r3, r4, r5, r6, r7)
            r10.t(r2)
        L6e:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory) r2
            java.lang.Object r13 = J3.C.d(r13, r10, r9)
            if (r13 != r1) goto L86
            com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r13 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None
            com.apple.mediaservices.amskit.webcontainers.IView r13 = r2.makeView(r13)
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView"
            kotlin.jvm.internal.l.e(r13, r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r13 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r13
            r10.t(r13)
        L86:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r13 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r13
            r10.Y(r9)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1 r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$ViewNavigationPreview$1
            r1.<init>(r2, r13, r4, r8)
            r13 = 1408215683(0x53efaa83, float:2.0587158E12)
            H0.h r9 = H0.i.c(r13, r0, r1, r10)
            r7 = 0
            r8 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        La5:
            z0.S0 r13 = r10.a0()
            if (r13 == 0) goto Lb2
            com.apple.mediaservices.amsuikit.pageview.controls.k r1 = new com.apple.mediaservices.amsuikit.pageview.controls.k
            r1.<init>(r14, r0)
            r13.f85921d = r1
        Lb2:
            return
    }

    private static final kotlin.Unit ViewNavigationPreview$lambda$3(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            ViewNavigationPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = ViewNavigationPreview$lambda$3(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView access$makeTestNavView(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r0, java.util.Stack r1) {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = makeTestNavView(r0, r1)
            return r0
    }

    private static final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView makeTestNavView(com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r1, java.util.Stack<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r2) {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1
            r0.<init>(r1, r2)
            return r0
    }
}
