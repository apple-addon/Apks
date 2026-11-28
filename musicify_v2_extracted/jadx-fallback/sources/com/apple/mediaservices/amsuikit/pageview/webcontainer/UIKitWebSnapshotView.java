package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00158\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;", "view", "<init>", "(LNj/G;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "removeSnapshot", "()Lcom/apple/mediaservices/amskit/webcontainers/IView;", "imageView", "", "updateSnapshot", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "Render", "(Lz0/n;I)V", "LNj/G;", "getScope", "()LNj/G;", "Lz0/t0;", "Lz0/t0;", "getImageView", "()Lz0/t0;", "Companion", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitWebSnapshotView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView implements com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView.Companion Companion = null;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView> imageView;
    private final Nj.G scope;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;", "", "<init>", "()V", "findUIKitImageView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;", "uiKitView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.lang.Object findUIKitImageView(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView> r6) {
                r4 = this;
                boolean r0 = r6 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion$findUIKitImageView$1
                if (r0 == 0) goto L13
                r0 = r6
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion$findUIKitImageView$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion$findUIKitImageView$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion$findUIKitImageView$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion$findUIKitImageView$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r4 = r0.result
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r0.label
                r2 = 1
                if (r1 == 0) goto L2f
                if (r1 != r2) goto L27
                p020ai.r.b(r4)
                goto L68
            L27:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L2f:
                p020ai.r.b(r4)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView[] r4 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView[]{r5}
                Fj.i r4 = p042bi.n.L(r4)
                java.util.List r5 = r5.getSubviews()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                bi.u r5 = p042bi.v.Q(r5)
                Fj.f r4 = Fj.t.J(r4, r5)
                Fj.f$a r5 = new Fj.f$a
                r5.<init>(r4)
            L4d:
                boolean r4 = r5.hasNext()
                if (r4 == 0) goto L7b
                java.lang.Object r4 = r5.next()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r4
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView
                if (r1 == 0) goto L76
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView) r4
                r0.label = r2
                java.lang.Object r4 = r4.takeSnapshot(r0)
                if (r4 != r6) goto L68
                return r6
            L68:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                java.lang.Object r4 = r4.getOrThrow()
                java.lang.String r5 = "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView"
                kotlin.jvm.internal.l.e(r4, r5)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView) r4
                return r4
            L76:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView
                if (r1 == 0) goto L4d
                return r4
            L7b:
                r4 = 0
                return r4
        }
    }


    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2", f = "UIKitWebSnapshotView.kt", l = {24}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IView $imageView;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView this$0;

        public AnonymousClass2(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView r1, com.apple.mediaservices.amskit.webcontainers.IView r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView.AnonymousClass2> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$imageView = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView r0 = r1.this$0
                com.apple.mediaservices.amskit.webcontainers.IView r1 = r1.$imageView
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r5 = r5.L$0
                z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
                p020ai.r.b(r6)
                goto L36
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView r6 = r5.this$0
                z0.t0 r6 = r6.getImageView()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView.Companion
                com.apple.mediaservices.amskit.webcontainers.IView r3 = r5.$imageView
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r3
                r5.L$0 = r6
                r5.label = r2
                java.lang.Object r5 = r1.findUIKitImageView(r3, r5)
                if (r5 != r0) goto L33
                return r0
            L33:
                r4 = r6
                r6 = r5
                r5 = r4
            L36:
                r5.setValue(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView.Companion = r0
            r0 = 8
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView.$stable = r0
            return
    }

    public UIKitWebSnapshotView(Nj.G r8, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView r9) {
            r7 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r8, r0)
            r3 = 0
            r4 = 0
            r2 = 0
            r5 = 7
            r6 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r1.scope = r8
            z0.C0 r7 = C4.f.h(r9)
            r1.imageView = r7
            return
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r10, int r11) {
            r9 = this;
            r0 = -1273416033(0xffffffffb419369f, float:-1.4269106E-7)
            r10.P(r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Render$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Render$1
            r0.<init>(r9)
            r1 = -1850242166(0xffffffff91b78b8a, float:-2.8958307E-28)
            r2 = 1
            H0.h r5 = H0.i.c(r1, r2, r0, r10)
            int r11 = r11 << 6
            r11 = r11 & 896(0x380, float:1.256E-42)
            r7 = r11 | 48
            r8 = 1
            r4 = 0
            r3 = r9
            r6 = r10
            r3.RenderFrame(r4, r5, r6, r7, r8)
            r6.J()
            return
    }

    public final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView> getImageView() {
            r0 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView> r0 = r0.imageView
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView
    public com.apple.mediaservices.amskit.webcontainers.IView removeSnapshot() {
            r2 = this;
            z0.t0<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView> r0 = r2.imageView
            r1 = 0
            r0.setValue(r1)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView
    public void updateSnapshot(com.apple.mediaservices.amskit.webcontainers.IView r4) {
            r3 = this;
            java.lang.String r0 = "imageView"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView
            if (r0 == 0) goto L16
            Nj.G r0 = r3.scope
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2 r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
        L16:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "only UIKitImageView can be used with a snapshot view"
            r3.<init>(r4)
            throw r3
    }
}
