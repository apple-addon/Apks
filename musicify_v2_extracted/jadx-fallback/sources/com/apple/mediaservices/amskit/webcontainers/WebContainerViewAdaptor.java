package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\u001fH\u0016¢\u0006\u0004\b'\u0010!J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b.\u0010+J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\t2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u000bJ\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010=\u001a\u00020<2\u0006\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u000202H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020<2\u0006\u0010;\u001a\u000202H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020<2\u0006\u0010:\u001a\u00020(H\u0016¢\u0006\u0004\bA\u0010BR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010F\u001a\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebContainerViewAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/AndroidWebContainerView;", "Lcom/apple/mediaservices/amskit/bindings/IViewBase;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "view", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;LNj/G;)V", "", "getAccessibilityIdentifier", "()Ljava/lang/String;", "identifier", "", "setAccessibilityIdentifier", "(Ljava/lang/String;)V", "", "alpha", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "animationDuration", "setAlpha", "(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "color", "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "getFrame", "()Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "", "getEdgesPropagatingSafeAreaInsetsToSubviews", "()B", "edges", "setEdgesPropagatingSafeAreaInsetsToSubviews", "(B)V", "style", "setUserInterfaceStyle", "getUserInterfaceStyle", "Lcom/apple/mediaservices/amskit/bindings/IView;", "subview", "addSubview", "(Lcom/apple/mediaservices/amskit/bindings/IView;)V", "removeFromSuperview", "()V", "bringSubviewToFront", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "getJVMView", "()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "", "fromRoot", "getViewHierarchyString", "(Z)Ljava/lang/String;", "debugDescription", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "getWindow", "()Lcom/apple/mediaservices/amskit/bindings/IWindow;", "v", "animated", "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "present", "(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "dismiss", "(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "replace", "(Lcom/apple/mediaservices/amskit/bindings/IView;)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "LNj/G;", "getScope", "()LNj/G;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class WebContainerViewAdaptor extends com.apple.mediaservices.amskit.bindings.AndroidWebContainerView implements com.apple.mediaservices.amskit.bindings.IViewBase {
    private final Nj.G scope;
    private final com.apple.mediaservices.amskit.webcontainers.IWebContainerView view;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor$replace$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor$replace$1", f = "IWebContainerView.kt", l = {79}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask.Completable $t;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IView $v;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor r1, com.apple.mediaservices.amskit.bindings.IView r2, com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor.AnonymousClass1> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$v = r2
                r0.$t = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor$replace$1 r3 = new com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor$replace$1
                com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor r0 = r2.this$0
                com.apple.mediaservices.amskit.bindings.IView r1 = r2.$v
                com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask$Completable r2 = r2.$t
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor$replace$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor.AnonymousClass1) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2d
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor r4 = r3.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebContainerView r4 = r4.getView()
                com.apple.mediaservices.amskit.bindings.IView r1 = r3.$v
                com.apple.mediaservices.amskit.webcontainers.IView r1 = com.apple.mediaservices.amskit.webcontainers.IViewKt.unwrap(r1)
                r3.label = r2
                java.lang.Object r4 = r4.replace(r1, r3)
                if (r4 != r0) goto L2d
                return r0
            L2d:
                com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask$Completable r3 = r3.$t
                r3.complete()
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public WebContainerViewAdaptor(com.apple.mediaservices.amskit.webcontainers.IWebContainerView r2, Nj.G r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.view = r2
            r1.scope = r3
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void addSubview(com.apple.mediaservices.amskit.bindings.IView r2) {
            r1 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.addSubviewImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void bringSubviewToFront(com.apple.mediaservices.amskit.bindings.IView r2) {
            r1 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.bringSubviewToFrontImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public java.lang.String debugDescription() {
            r0 = this;
            java.lang.String r0 = r0.debugDescriptionImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask dismiss(boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r0 = r0.dismissImpl(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public java.lang.String getAccessibilityIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.getAccessibilityIdentifierImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IViewColor getBackgroundColor() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IViewColor r0 = r0.getBackgroundColorImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getEdgesPropagatingSafeAreaInsetsToSubviews() {
            r0 = this;
            byte r0 = r0.getEdgesPropagatingSafeAreaInsetsToSubviewsImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.ViewRect getFrame() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ViewRect r0 = r0.getFrameImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidWebContainerView
    public com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper getJVMView() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Wrapper r0 = r0.getJVMViewImpl()
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getUserInterfaceStyle() {
            r0 = this;
            byte r0 = r0.getUserInterfaceStyleImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IView getView() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebContainerView r0 = r0.getView()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public com.apple.mediaservices.amskit.webcontainers.IWebContainerView getView() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebContainerView r0 = r0.view
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public java.lang.String getViewHierarchyString(boolean r1) {
            r0 = this;
            java.lang.String r0 = r0.getViewHierarchyStringImpl(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IWindow getWindow() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IWindow r0 = r0.getWindowImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask present(com.apple.mediaservices.amskit.bindings.IView r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r1 = r1.presentImpl(r2, r3)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void removeFromSuperview() {
            r0 = this;
            r0.removeFromSuperviewImpl()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebContainerView
    public com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask replace(com.apple.mediaservices.amskit.bindings.IView r5) {
            r4 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask$Completable r0 = com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor$replace$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor$replace$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAccessibilityIdentifier(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.setAccessibilityIdentifierImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAlpha(double r2, com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds r4) {
            r1 = this;
            java.lang.String r0 = "animationDuration"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.setAlphaImpl(r2, r4)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setBackgroundColor(com.apple.mediaservices.amskit.bindings.IViewColor r2) {
            r1 = this;
            java.lang.String r0 = "color"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.setBackgroundColorImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setEdgesPropagatingSafeAreaInsetsToSubviews(byte r1) {
            r0 = this;
            r0.setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setUserInterfaceStyle(byte r1) {
            r0 = this;
            r0.setUserInterfaceStyleImpl(r1)
            return
    }
}
