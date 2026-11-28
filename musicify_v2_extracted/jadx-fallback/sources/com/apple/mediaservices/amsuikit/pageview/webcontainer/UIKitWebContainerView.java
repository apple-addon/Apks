package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "events", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "view", "", "replace", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LFj/i;", "children", "()LFj/i;", "", "isSnapshotView", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)Z", "", "depth", "", "buildTreeString", "(I)Ljava/lang/String;", "Render", "(Lz0/n;I)V", "Lz0/t0;", "containedView", "Lz0/t0;", "getContainedView", "()Lz0/t0;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitWebContainerView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView implements com.apple.mediaservices.amskit.webcontainers.IWebContainerView {
    public static final int $stable = 8;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> containedView;


    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1", f = "UIKitWebContainerView.kt", l = {42, 44}, m = "invokeSuspend")
    public static final class C42991 extends p150gi.h implements p308oi.p<Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView this$0;

        public C42991(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView.C42991> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Fj.k<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView.C42991) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r5)
                goto L5f
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                java.lang.Object r1 = r4.L$0
                Fj.k r1 = (Fj.k) r1
                p020ai.r.b(r5)
                goto L41
            L20:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.L$0
                r1 = r5
                Fj.k r1 = (Fj.k) r1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r5 = r4.this$0
                z0.t0 r5 = r5.getContainedView()
                java.lang.Object r5 = r5.getValue()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r5 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r5
                if (r5 == 0) goto L41
                r4.L$0 = r1
                r4.label = r3
                fi.a r5 = r1.a(r5, r4)
                if (r5 != r0) goto L41
                goto L5e
            L41:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r5 = r4.this$0
                Fj.i r5 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView.access$children$s320483687(r5)
                r3 = 0
                r4.L$0 = r3
                r4.label = r2
                r1.getClass()
                java.util.Iterator r5 = r5.iterator()
                java.lang.Object r4 = r1.b(r5, r4)
                if (r4 != r0) goto L5a
                goto L5c
            L5a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L5c:
                if (r4 != r0) goto L5f
            L5e:
                return r0
            L5f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public UIKitWebContainerView() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public UIKitWebContainerView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r8) {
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
            r7 = 0
            z0.C0 r7 = C4.f.h(r7)
            r1.containedView = r7
            return
    }

    public /* synthetic */ UIKitWebContainerView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r1 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None
        L6:
            r0.<init>(r1)
            return
    }

    private static final kotlin.Unit Render$lambda$3(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.Render(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final /* synthetic */ Fj.i access$children$s320483687(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r0) {
            Fj.i r0 = super.children()
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = Render$lambda$3(r0, r1, r2, r3)
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r8, int r9) {
            r7 = this;
            r0 = -843831651(0xffffffffcdb4269d, float:-3.7780368E8)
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
            goto L48
        L28:
            O0.i$a r0 = O0.i.a.f14365a
            java.lang.String r1 = "UIKitWebContainerView"
            O0.i r2 = p312p1.C5651c1.a(r0, r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$Render$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$Render$1
            r0.<init>(r7)
            r1 = -1122964280(0xffffffffbd10ecc8, float:-0.035382062)
            r3 = 1
            H0.h r3 = H0.i.c(r1, r3, r0, r4)
            int r8 = r8 << 6
            r8 = r8 & 896(0x380, float:1.256E-42)
            r5 = r8 | 54
            r6 = 0
            r1 = r7
            r1.RenderFrame(r2, r3, r4, r5, r6)
        L48:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto L55
            com.apple.mediaservices.amsuikit.pageview.webcontainer.a0 r8 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.a0
            r8.<init>(r1, r9)
            r7.f85921d = r8
        L55:
            return
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public java.lang.String buildTreeString(int r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.buildTreeString(r4)
            r0.append(r1)
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r3 = r3.containedView
            java.lang.Object r3 = r3.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r3
            if (r3 == 0) goto L39
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "\n"
            r1.<init>(r2)
            int r4 = r4 + 1
            java.lang.String r2 = com.apple.mediaservices.amsuikit.utils.StringUtilsKt.indent(r4)
            r1.append(r2)
            java.lang.String r2 = "[containerview]\n"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r3 = r3.buildTreeString(r4)
            r0.append(r3)
        L39:
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public Fj.i<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> children() {
            r2 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1
            r1 = 0
            r0.<init>(r2, r1)
            Fj.l r2 = new Fj.l
            r2.<init>(r0)
            return r2
    }

    public final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> getContainedView() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r0 = r0.containedView
            return r0
    }

    public final boolean isSnapshotView(com.apple.mediaservices.amskit.webcontainers.IView r2) {
            r1 = this;
            java.lang.String r1 = "view"
            kotlin.jvm.internal.l.g(r2, r1)
            boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
            if (r1 == 0) goto L2a
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r2
            Fj.i r1 = r2.children()
            java.util.Iterator r1 = r1.iterator()
        L13:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L25
            java.lang.Object r2 = r1.next()
            r0 = r2
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r0
            boolean r0 = r0 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView
            if (r0 == 0) goto L13
            goto L26
        L25:
            r2 = 0
        L26:
            if (r2 == 0) goto L2a
            r1 = 1
            return r1
        L2a:
            r1 = 0
            return r1
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebContainerView
    public java.lang.Object replace(com.apple.mediaservices.amskit.webcontainers.IView r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            boolean r4 = r3 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
            if (r4 == 0) goto L49
            boolean r4 = r3 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView     // Catch: java.lang.Throwable -> L41
            r0 = 0
            if (r4 != 0) goto L1e
            boolean r4 = r2.isSnapshotView(r3)     // Catch: java.lang.Throwable -> L41
            if (r4 != 0) goto L1e
            boolean r4 = r3 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView     // Catch: java.lang.Throwable -> L41
            if (r4 != 0) goto L1e
            r4 = r3
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r4     // Catch: java.lang.Throwable -> L41
            r4.debugDescription()     // Catch: java.lang.Throwable -> L41
            r4 = 0
            r1 = 1
            com.apple.mediaservices.amskit.webcontainers.IView.getViewHierarchyString$default(r3, r4, r1, r0)     // Catch: java.lang.Throwable -> L41
        L1e:
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r4 = r2.containedView     // Catch: java.lang.Throwable -> L41
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L41
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r4     // Catch: java.lang.Throwable -> L41
            if (r4 == 0) goto L31
            z0.t0 r4 = r4.getParent$AMSUIKit_release()     // Catch: java.lang.Throwable -> L41
            if (r4 == 0) goto L31
            r4.setValue(r0)     // Catch: java.lang.Throwable -> L41
        L31:
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView> r4 = r2.containedView     // Catch: java.lang.Throwable -> L41
            r4.setValue(r3)     // Catch: java.lang.Throwable -> L41
            r4 = r3
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r4     // Catch: java.lang.Throwable -> L41
            z0.t0 r4 = r4.getParent$AMSUIKit_release()     // Catch: java.lang.Throwable -> L41
            r4.setValue(r2)     // Catch: java.lang.Throwable -> L41
            goto L46
        L41:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r3
            r3.debugDescription()
        L46:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L49:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Failed requirement."
            r2.<init>(r3)
            throw r2
    }
}
