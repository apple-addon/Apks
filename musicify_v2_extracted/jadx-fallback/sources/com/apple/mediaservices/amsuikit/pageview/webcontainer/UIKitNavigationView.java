package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001,B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010$\u001a\u0004\b&\u0010'R\u0013\u0010+\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "events", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "Render", "(Lz0/n;I)V", "", "depth", "", "buildTreeString", "(I)Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "nextView", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "animation", "swapTo", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V", "LFj/i;", "children", "()LFj/i;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "navigationBar", "setNavigationBar", "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;)V", "LK/p1;", "scrollState", "LK/p1;", "getScrollState", "()LK/p1;", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;", "currentPage", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "getNavigationBar$AMSUIKit_release", "()Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "getWebview", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "webview", "ViewState", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitNavigationView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView implements com.apple.mediaservices.amskit.webcontainers.INavigationView {
    public static final int $stable = 8;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState> currentPage;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar> navigationBar;
    private final K.p1 scrollState;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$Render$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView this$0;

        public AnonymousClass2(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec a(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState r0, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState r1) {
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r0 = invoke$lambda$2$lambda$1$lambda$0(r0, r1)
                return r0
        }

        public static /* synthetic */ kotlin.Unit b(p506z0.InterfaceC6996r0 r0, int r1) {
                kotlin.Unit r0 = invoke$lambda$6$lambda$5(r0, r1)
                return r0
        }

        private static final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec invoke$lambda$2$lambda$1$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState r2) {
                java.lang.String r0 = "initialState"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r1 = "targetState"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r1 = r2.getAnimationSpec()
                return r1
        }

        private static final kotlin.Unit invoke$lambda$6$lambda$5(p506z0.InterfaceC6996r0 r0, int r1) {
                r0.f(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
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

        public final void invoke(p506z0.InterfaceC6988n r10, int r11) {
                r9 = this;
                r11 = r11 & 3
                r0 = 2
                if (r11 != r0) goto L10
                boolean r11 = r10.j()
                if (r11 != 0) goto Lc
                goto L10
            Lc:
                r10.I()
                return
            L10:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r11 = r9.this$0
                z0.t0 r11 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.access$getCurrentPage$p(r11)
                java.lang.Object r11 = r11.getValue()
                r0 = r11
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState) r0
                r11 = -996720085(0xffffffffc497422b, float:-1210.0677)
                r10.P(r11)
                z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
                r8 = 1849434622(0x6e3c21fe, float:1.4556069E28)
                if (r0 != 0) goto L2c
                r5 = r10
                goto L5b
            L2c:
                O0.i$a r1 = O0.i.a.f14365a
                r2 = 1065353216(0x3f800000, float:1.0)
                O0.i r1 = S.C2062f1.d(r1, r2)
                r10.P(r8)
                java.lang.Object r2 = r10.A()
                if (r2 != r11) goto L45
                com.apple.mediaservices.amsuikit.pageview.webcontainer.E r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.E
                r2.<init>()
                r10.t(r2)
            L45:
                oi.p r2 = (p308oi.p) r2
                r10.J()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitNavigationViewKt r3 = com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitNavigationViewKt.INSTANCE
                oi.q r4 = r3.getLambda$61065285$AMSUIKit_release()
                r7 = 8
                r3 = 0
                r6 = 25008(0x61b0, float:3.5044E-41)
                r5 = r10
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt.AnimatedPageContent(r0, r1, r2, r3, r4, r5, r6, r7)
                kotlin.Unit r10 = kotlin.Unit.f62964a
            L5b:
                java.lang.Object r10 = A.b.c(r5, r8)
                if (r10 != r11) goto L6b
                z0.A0 r10 = new z0.A0
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r10.<init>(r0)
                r5.t(r10)
            L6b:
                z0.r0 r10 = (p506z0.InterfaceC6996r0) r10
                r5.J()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r0 = r9.this$0
                z0.t0 r0 = r0.getNavigationBar$AMSUIKit_release()
                java.lang.Object r0 = r0.getValue()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar) r0
                r1 = -996706079(0xffffffffc49778e1, float:-1211.7775)
                r5.P(r1)
                r1 = 0
                if (r0 != 0) goto L86
                goto Ld0
            L86:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r2 = r9.this$0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r2 = r2.getWebview()
                if (r2 == 0) goto L93
                z0.q0 r2 = r2.getScrollYPx$AMSUIKit_release()
                goto L94
            L93:
                r2 = r1
            L94:
                r3 = -996705420(0xffffffffc4977b74, float:-1211.8579)
                r5.P(r3)
                if (r2 != 0) goto Lb3
                r5.P(r8)
                java.lang.Object r2 = r5.A()
                if (r2 != r11) goto Lae
                z0.z0 r2 = new z0.z0
                r3 = 0
                r2.<init>(r3)
                r5.t(r2)
            Lae:
                z0.q0 r2 = (p506z0.InterfaceC6995q0) r2
                r5.J()
            Lb3:
                r3 = 5004770(0x4c5de2, float:7.013177E-39)
                java.lang.Object r3 = A.b.c(r5, r3)
                if (r3 != r11) goto Lc4
                com.apple.mediaservices.amsuikit.pageview.webcontainer.F r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.F
                r3.<init>(r10)
                r5.t(r3)
            Lc4:
                oi.l r3 = (p308oi.l) r3
                r5.J()
                r4 = 48
                r0.Render(r2, r3, r5, r4)
                kotlin.Unit r0 = kotlin.Unit.f62964a
            Ld0:
                r5.J()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r0 = r9.this$0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r0 = r0.getWebview()
                int r2 = r10.p()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r3 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                r5.P(r3)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r3 = r9.this$0
                boolean r3 = r5.C(r3)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r4 = r9.this$0
                java.lang.Object r6 = r5.A()
                if (r3 != 0) goto Lf7
                if (r6 != r11) goto Lff
            Lf7:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$Render$2$4$1 r6 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$Render$2$4$1
                r6.<init>(r10, r4, r1)
                r5.t(r6)
            Lff:
                oi.p r6 = (p308oi.p) r6
                r5.J()
                p506z0.V.f(r0, r2, r6, r5)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r9 = r9.this$0
                r10 = 0
                r9.RenderSubViews(r5, r10)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;", "", "view", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "animationSpec", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;)V", "getView", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "getAnimationSpec", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewState {
        private final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec animationSpec;
        private final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView view;

        public ViewState(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2, com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r3) {
                r1 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "animationSpec"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.view = r2
                r1.animationSpec = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState copy$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState r0, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r0.view
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r2 = r0.animationSpec
            Lc:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r0 = r0.copy(r1, r2)
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView component1() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r0.view
                return r0
        }

        public final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec component2() {
                r0 = this;
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r0 = r0.animationSpec
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState copy(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r2) {
                r0 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "animationSpec"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r5 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState) r5
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r4.view
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = r5.view
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r4 = r4.animationSpec
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r5 = r5.animationSpec
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec getAnimationSpec() {
                r0 = this;
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r0 = r0.animationSpec
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView getView() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r0.view
                return r0
        }

        public int hashCode() {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r1.view
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r1 = r1.animationSpec
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ViewState(view="
                r0.<init>(r1)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r2.view
                r0.append(r1)
                java.lang.String r1 = ", animationSpec="
                r0.append(r1)
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r2 = r2.animationSpec
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation[] r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation r1 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.None     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation r1 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Push     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation r1 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Pop     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1", f = "UIKitNavigationView.kt", l = {123, 124, 125}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.h implements p308oi.p<Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Fj.k r1 = (Fj.k) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2c
                if (r1 == r4) goto L24
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                p020ai.r.b(r6)
                goto L88
            L14:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1c:
                java.lang.Object r1 = r5.L$0
                Fj.k r1 = (Fj.k) r1
                p020ai.r.b(r6)
                goto L6a
            L24:
                java.lang.Object r1 = r5.L$0
                Fj.k r1 = (Fj.k) r1
                p020ai.r.b(r6)
                goto L51
            L2c:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                Fj.k r1 = (Fj.k) r1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r6 = r5.this$0
                z0.t0 r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.access$getCurrentPage$p(r6)
                java.lang.Object r6 = r6.getValue()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r6 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState) r6
                if (r6 == 0) goto L51
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r6 = r6.getView()
                r5.L$0 = r1
                r5.label = r4
                fi.a r6 = r1.a(r6, r5)
                if (r6 != r0) goto L51
                goto L87
            L51:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r6 = r5.this$0
                z0.t0 r6 = r6.getNavigationBar$AMSUIKit_release()
                java.lang.Object r6 = r6.getValue()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r6 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar) r6
                if (r6 == 0) goto L6a
                r5.L$0 = r1
                r5.label = r3
                fi.a r6 = r1.a(r6, r5)
                if (r6 != r0) goto L6a
                goto L87
            L6a:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r6 = r5.this$0
                Fj.i r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.access$children$s320483687(r6)
                r3 = 0
                r5.L$0 = r3
                r5.label = r2
                r1.getClass()
                java.util.Iterator r6 = r6.iterator()
                java.lang.Object r5 = r1.b(r6, r5)
                if (r5 != r0) goto L83
                goto L85
            L83:
                kotlin.Unit r5 = kotlin.Unit.f62964a
            L85:
                if (r5 != r0) goto L88
            L87:
                return r0
            L88:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public UIKitNavigationView() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public UIKitNavigationView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r8) {
            r7 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r8, r0)
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r1 = r7
            r4 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            K.p1 r7 = new K.p1
            r8 = 0
            r7.<init>(r8)
            r1.scrollState = r7
            r7 = 0
            z0.C0 r8 = C4.f.h(r7)
            r1.currentPage = r8
            z0.C0 r7 = C4.f.h(r7)
            r1.navigationBar = r7
            return
    }

    public /* synthetic */ UIKitNavigationView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r1 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None
        L6:
            r0.<init>(r1)
            return
    }

    private static final kotlin.Unit Render$lambda$1$lambda$0(p308oi.a r0) {
            if (r0 == 0) goto L5
            r0.invoke()
        L5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit Render$lambda$2(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.Render(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final /* synthetic */ Fj.i access$children$s320483687(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r0) {
            Fj.i r0 = super.children()
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$getCurrentPage$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r0) {
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState> r0 = r0.currentPage
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(p308oi.a r0) {
            kotlin.Unit r0 = Render$lambda$1$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit k(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = Render$lambda$2(r0, r1, r2, r3)
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r8, int r9) {
            r7 = this;
            r0 = -2074177649(0xffffffff845e8f8f, float:-2.6161893E-36)
            z0.q r4 = r8.i(r0)
            r8 = r9 & 6
            r0 = 2
            if (r8 != 0) goto L17
            boolean r8 = r4.C(r7)
            if (r8 == 0) goto L14
            r8 = 4
            goto L15
        L14:
            r8 = r0
        L15:
            r8 = r8 | r9
            goto L18
        L17:
            r8 = r9
        L18:
            r1 = r8 & 3
            if (r1 != r0) goto L28
            boolean r0 = r4.j()
            if (r0 != 0) goto L23
            goto L28
        L23:
            r4.I()
            r1 = r7
            goto L85
        L28:
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar> r0 = r7.navigationBar
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar) r0
            if (r0 == 0) goto L3f
            z0.t0 r0 = r0.getBackAction()
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r0.getValue()
            oi.a r0 = (p308oi.a) r0
            goto L40
        L3f:
            r0 = 0
        L40:
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L46
            r3 = r2
            goto L47
        L46:
            r3 = r1
        L47:
            r5 = 5004770(0x4c5de2, float:7.013177E-39)
            r4.P(r5)
            boolean r5 = r4.O(r0)
            java.lang.Object r6 = r4.A()
            if (r5 != 0) goto L5b
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r5) goto L65
        L5b:
            F7.m r6 = new F7.m
            r5 = 10
            r6.<init>(r0, r5)
            r4.t(r6)
        L65:
            oi.a r6 = (p308oi.a) r6
            r4.Y(r1)
            p110f.d.a(r3, r6, r4, r1, r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$Render$2 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$Render$2
            r0.<init>(r7)
            r1 = -1395449030(0xffffffffacd3233a, float:-6.0008916E-12)
            H0.h r3 = H0.i.c(r1, r2, r0, r4)
            int r8 = r8 << 6
            r8 = r8 & 896(0x380, float:1.256E-42)
            r5 = r8 | 48
            r6 = 1
            r2 = 0
            r1 = r7
            r1.RenderFrame(r2, r3, r4, r5, r6)
        L85:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto L93
            com.apple.android.music.collection.mediaapi.fragment.V0 r8 = new com.apple.android.music.collection.mediaapi.fragment.V0
            r0 = 2
            r8.<init>(r9, r0, r1)
            r7.f85921d = r8
        L93:
            return
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public java.lang.String buildTreeString(int r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.buildTreeString(r4)
            r0.append(r1)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState> r3 = r3.currentPage
            java.lang.Object r3 = r3.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState) r3
            if (r3 == 0) goto L3d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "\n"
            r1.<init>(r2)
            int r4 = r4 + 1
            java.lang.String r2 = com.apple.mediaservices.amsuikit.utils.StringUtilsKt.indent(r4)
            r1.append(r2)
            java.lang.String r2 = "[navigation]\n"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = r3.getView()
            java.lang.String r3 = r3.buildTreeString(r4)
            r0.append(r3)
        L3d:
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public Fj.i<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> children() {
            r2 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$children$1
            r1 = 0
            r0.<init>(r2, r1)
            Fj.l r2 = new Fj.l
            r2.<init>(r0)
            return r2
    }

    public final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar> getNavigationBar$AMSUIKit_release() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar> r0 = r0.navigationBar
            return r0
    }

    public final K.p1 getScrollState() {
            r0 = this;
            K.p1 r0 = r0.scrollState
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView getWebview() {
            r2 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState> r2 = r2.currentPage
            java.lang.Object r2 = r2.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState) r2
            r0 = 0
            if (r2 == 0) goto L10
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2 = r2.getView()
            goto L11
        L10:
            r2 = r0
        L11:
            boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView
            if (r1 == 0) goto L18
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView) r2
            goto L19
        L18:
            r2 = r0
        L19:
            if (r2 != 0) goto L1c
            goto L2b
        L1c:
            z0.t0 r2 = r2.getContainedView()
            java.lang.Object r2 = r2.getValue()
            boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView
            if (r1 == 0) goto L2b
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView) r2
            return r2
        L2b:
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationView
    public void setNavigationBar(com.apple.mediaservices.amskit.webcontainers.INavigationBar r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r0 = 1
            goto L6
        L4:
            boolean r0 = r3 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar
        L6:
            if (r0 == 0) goto L30
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar> r0 = r2.navigationBar
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar) r0
            if (r0 == 0) goto L1c
            z0.t0 r0 = r0.getParent$AMSUIKit_release()
            if (r0 == 0) goto L1c
            r1 = 0
            r0.setValue(r1)
        L1c:
            r0 = r3
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar) r0
            if (r0 == 0) goto L2a
            z0.t0 r0 = r0.getParent$AMSUIKit_release()
            if (r0 == 0) goto L2a
            r0.setValue(r2)
        L2a:
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar> r2 = r2.navigationBar
            r2.setValue(r3)
            return
        L30:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Failed requirement."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.INavigationView
    public void swapTo(com.apple.mediaservices.amskit.webcontainers.IView r3, com.apple.mediaservices.amskit.webcontainers.ViewAnimation r4) {
            r2 = this;
            java.lang.String r0 = "nextView"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r3 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
            if (r0 == 0) goto L71
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState> r0 = r2.currentPage
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState) r0
            r1 = 0
            if (r0 == 0) goto L1e
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r0.getView()
            goto L1f
        L1e:
            r0 = r1
        L1f:
            java.util.Objects.toString(r0)
            r3.toString()
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState> r0 = r2.currentPage
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.ViewState) r0
            if (r0 == 0) goto L3e
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r0.getView()
            if (r0 == 0) goto L3e
            z0.t0 r0 = r0.getParent$AMSUIKit_release()
            if (r0 == 0) goto L3e
            r0.setValue(r1)
        L3e:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r3
            z0.t0 r0 = r3.getParent$AMSUIKit_release()
            r0.setValue(r2)
            int[] r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L64
            r0 = 2
            if (r4 == r0) goto L61
            r0 = 3
            if (r4 != r0) goto L5b
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Back r4 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Back.INSTANCE
            goto L66
        L5b:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L61:
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Forward r4 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Forward.INSTANCE
            goto L66
        L64:
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$NoAnimation r4 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.NoAnimation.INSTANCE
        L66:
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState> r2 = r2.currentPage
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$ViewState
            r0.<init>(r3, r4)
            r2.setValue(r0)
            return
        L71:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Failed requirement."
            r2.<init>(r3)
            throw r2
    }
}
