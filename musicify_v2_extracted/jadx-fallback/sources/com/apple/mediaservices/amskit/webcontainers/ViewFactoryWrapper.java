package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010 \u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J'\u0010.\u001a\u00020%2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J'\u00105\u001a\u0002042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020=2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010?J7\u0010H\u001a\u00020G2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u0002022\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020J2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020M2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010S\u001a\u00020R2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bS\u0010TR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010U\u001a\u0004\bV\u0010WR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010[\u001a\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "viewFactory", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;)V", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;", "events", "Lcom/apple/mediaservices/amskit/bindings/AndroidView;", "makeView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/AndroidView;", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "webClientContext", "Lcom/apple/mediaservices/amskit/bindings/StringSpan;", "scripts", "Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;", "makeWebView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;Lcom/apple/mediaservices/amskit/bindings/StringSpan;)Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;", "", "name", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "makeColorFromName", "(I)Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "", "r", "g", "b", "a", "makeColorFromRGBA", "(BBBB)Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "Lcom/apple/mediaservices/amskit/bindings/IActivityIndicatorView;", "makeActivityIndicatorView", "()Lcom/apple/mediaservices/amskit/bindings/IActivityIndicatorView;", "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;", "makeBackBarButtonItem", "()Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;", "button", "Lcom/apple/mediaservices/amskit/bindings/WebNavigationBarModel;", "navigationBar", "Lcom/apple/mediaservices/amskit/bindings/ViewAction;", "action", "makeBarButtonItem", "(Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;Lcom/apple/mediaservices/amskit/bindings/WebNavigationBarModel;Lcom/apple/mediaservices/amskit/bindings/ViewAction;)Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "frame", "", "title", "Lcom/apple/mediaservices/amskit/bindings/IErrorView;", "makeErrorView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;Lcom/apple/mediaservices/amskit/bindings/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IErrorView;", "Lcom/apple/mediaservices/amskit/bindings/IMessageLoadingView;", "makeMessageLoadingView", "()Lcom/apple/mediaservices/amskit/bindings/IMessageLoadingView;", "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;", "makeNavigationBar", "()Lcom/apple/mediaservices/amskit/bindings/INavigationBar;", "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationView;", "makeNavigationView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationView;", "Lcom/apple/mediaservices/amskit/bindings/WebAppearance;", "appearance", "scheme", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "data", "Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;", "handler", "Lcom/apple/mediaservices/amskit/bindings/ISandboxedWebView;", "makeSandboxedWebView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;Lcom/apple/mediaservices/amskit/bindings/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;)Lcom/apple/mediaservices/amskit/bindings/ISandboxedWebView;", "Lcom/apple/mediaservices/amskit/bindings/IWebCameraReaderInfoView;", "makeWebCameraReaderInfoView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/IWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;", "makeWebContainerView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;", "Lcom/apple/mediaservices/amskit/bindings/IWebView;", "view", "Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask;", "makeWebSnapshotView", "(Lcom/apple/mediaservices/amskit/bindings/IWebView;)Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "getViewFactory", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ViewFactoryWrapper extends com.apple.mediaservices.amskit.bindings.AndroidViewFactory {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final Nj.G scope;
    private final com.apple.mediaservices.amskit.webcontainers.IViewFactory viewFactory;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeBarButtonItem$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        public AnonymousClass1(java.lang.Object r8) {
                r7 = this;
                java.lang.String r5 = "run()V"
                r6 = 0
                r1 = 0
                java.lang.Class<com.apple.mediaservices.amskit.bindings.ViewAction> r3 = com.apple.mediaservices.amskit.bindings.ViewAction.class
                java.lang.String r4 = "run"
                r0 = r7
                r2 = r8
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
        }

        @Override // p308oi.a
        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                r0 = this;
                r0.invoke2()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.mediaservices.amskit.bindings.ViewAction r0 = (com.apple.mediaservices.amskit.bindings.ViewAction) r0
                r0.run()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeWebSnapshotView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeWebSnapshotView$1", f = "IViewFactory.kt", l = {195}, m = "invokeSuspend")
    public static final class C42551 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IWebSnapshotViewTask.Completable $task;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IWebView $view;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper this$0;

        public C42551(com.apple.mediaservices.amskit.bindings.IWebSnapshotViewTask.Completable r1, com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper r2, com.apple.mediaservices.amskit.bindings.IWebView r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper.C42551> r4) {
                r0 = this;
                r0.$task = r1
                r0.this$0 = r2
                r0.$view = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeWebSnapshotView$1 r3 = new com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeWebSnapshotView$1
                com.apple.mediaservices.amskit.bindings.IWebSnapshotViewTask$Completable r0 = r2.$task
                com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper r1 = r2.this$0
                com.apple.mediaservices.amskit.bindings.IWebView r2 = r2.$view
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeWebSnapshotView$1 r0 = (com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper.C42551) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r0 = r4.L$0
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r0
                p020ai.r.b(r5)     // Catch: java.lang.Throwable -> L11
                goto L3a
            L11:
                r5 = move-exception
                goto L72
            L13:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1b:
                p020ai.r.b(r5)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper r5 = r4.this$0
                com.apple.mediaservices.amskit.bindings.IWebView r1 = r4.$view
                com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L11
                com.apple.mediaservices.amskit.webcontainers.IViewFactory r5 = r5.getViewFactory()     // Catch: java.lang.Throwable -> L11
                com.apple.mediaservices.amskit.webcontainers.IWebView r1 = com.apple.mediaservices.amskit.webcontainers.IWebViewKt.unwrap(r1)     // Catch: java.lang.Throwable -> L11
                r4.L$0 = r3     // Catch: java.lang.Throwable -> L11
                r4.label = r2     // Catch: java.lang.Throwable -> L11
                java.lang.Object r5 = r5.makeWebSnapshotView(r1, r4)     // Catch: java.lang.Throwable -> L11
                if (r5 != r0) goto L39
                return r0
            L39:
                r0 = r3
            L3a:
                com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView r5 = (com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView) r5     // Catch: java.lang.Throwable -> L11
                com.apple.mediaservices.amskit.bindings.AndroidWebSnapshotView r5 = com.apple.mediaservices.amskit.webcontainers.IWebSnapshotViewKt.nativeWrapper(r5)     // Catch: java.lang.Throwable -> L11
                com.apple.mediaservices.amskit.bindings.Expected r5 = r0.success(r5)     // Catch: java.lang.Throwable -> L11
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L11
                if (r0 == 0) goto L5a
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L11
                com.apple.mediaservices.amskit.bindings.Expected$Failure r5 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r5     // Catch: java.lang.Throwable -> L11
                com.apple.mediaservices.amskit.AMSException r5 = r5.getException()     // Catch: java.lang.Throwable -> L11
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)     // Catch: java.lang.Throwable -> L11
                com.apple.mediaservices.amskit.bindings.ExpectedIWebSnapshotView r0 = new com.apple.mediaservices.amskit.bindings.ExpectedIWebSnapshotView     // Catch: java.lang.Throwable -> L11
                r0.<init>(r5)     // Catch: java.lang.Throwable -> L11
                goto L7d
            L5a:
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L11
                if (r0 == 0) goto L6c
                com.apple.mediaservices.amskit.bindings.Expected$Success r5 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r5     // Catch: java.lang.Throwable -> L11
                java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L11
                com.apple.mediaservices.amskit.bindings.IWebSnapshotView r5 = (com.apple.mediaservices.amskit.bindings.IWebSnapshotView) r5     // Catch: java.lang.Throwable -> L11
                com.apple.mediaservices.amskit.bindings.ExpectedIWebSnapshotView r0 = new com.apple.mediaservices.amskit.bindings.ExpectedIWebSnapshotView     // Catch: java.lang.Throwable -> L11
                r0.<init>(r5)     // Catch: java.lang.Throwable -> L11
                goto L7d
            L6c:
                ai.n r5 = new ai.n     // Catch: java.lang.Throwable -> L11
                r5.<init>()     // Catch: java.lang.Throwable -> L11
                throw r5     // Catch: java.lang.Throwable -> L11
            L72:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)
                com.apple.mediaservices.amskit.bindings.ExpectedIWebSnapshotView r0 = new com.apple.mediaservices.amskit.bindings.ExpectedIWebSnapshotView
                r0.<init>(r5)
            L7d:
                com.apple.mediaservices.amskit.bindings.IWebSnapshotViewTask$Completable r4 = r4.$task
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public ViewFactoryWrapper(com.apple.mediaservices.amskit.AMSKit r2, Nj.G r3, com.apple.mediaservices.amskit.webcontainers.IViewFactory r4) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "viewFactory"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.amsKit = r2
            r1.scope = r3
            r1.viewFactory = r4
            return
    }

    private static final java.lang.String makeWebView$lambda$0(com.apple.mediaservices.amskit.bindings.StringView r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = r1.getString()
            return r1
    }

    public static /* synthetic */ java.lang.String u(com.apple.mediaservices.amskit.bindings.StringView r0) {
            java.lang.String r0 = makeWebView$lambda$0(r0)
            return r0
    }

    public final com.apple.mediaservices.amskit.AMSKit getAmsKit() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.IViewFactory getViewFactory() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r0 = r0.viewFactory
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IActivityIndicatorView makeActivityIndicatorView() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r0 = r0.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorView r0 = r0.makeActivityIndicatorView()
            com.apple.mediaservices.amskit.bindings.AndroidActivityIndicatorView r0 = com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorViewKt.nativeWrapper(r0)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IBarButtonItem makeBackBarButtonItem() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r0 = r0.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IBarButtonItem r0 = r0.makeBackBarButtonItem()
            com.apple.mediaservices.amskit.bindings.AndroidBarButtonItem r0 = com.apple.mediaservices.amskit.webcontainers.IBarButtonItemKt.nativeWrapper(r0)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IBarButtonItem makeBarButtonItem(com.apple.mediaservices.amskit.bindings.WebButtonModel r2, com.apple.mediaservices.amskit.bindings.WebNavigationBarModel r3, com.apple.mediaservices.amskit.bindings.ViewAction r4) {
            r1 = this;
            java.lang.String r0 = "button"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "navigationBar"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r1 = r1.viewFactory
            com.apple.mediaservices.amskit.webcontainers.WebButtonModel r2 = com.apple.mediaservices.amskit.webcontainers.WebButtonModelKt.wrap(r2)
            com.apple.mediaservices.amskit.webcontainers.WebNavigationBarModel r3 = com.apple.mediaservices.amskit.webcontainers.WebNavigationBarModelKt.wrap(r3)
            com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeBarButtonItem$1 r0 = new com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeBarButtonItem$1
            r0.<init>(r4)
            com.apple.mediaservices.amskit.webcontainers.IBarButtonItem r1 = r1.makeBarButtonItem(r2, r3, r0)
            com.apple.mediaservices.amskit.bindings.AndroidBarButtonItem r1 = com.apple.mediaservices.amskit.webcontainers.IBarButtonItemKt.nativeWrapper(r1)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IViewColor makeColorFromName(int r4) {
            r3 = this;
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r3 = r3.viewFactory
            hi.a r0 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.getEntries()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()
            com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = (com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName) r1
            int r2 = r1.getInternal$AMSKit_fullRelease()
            if (r2 != r4) goto La
            com.apple.mediaservices.amskit.webcontainers.IViewColor r3 = r3.makeColorFromName(r1)
            com.apple.mediaservices.amskit.bindings.IViewColor r3 = com.apple.mediaservices.amskit.webcontainers.IViewColorKt.nativeWrapper(r3)
            return r3
        L25:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            java.lang.String r4 = "Collection contains no element matching the predicate."
            r3.<init>(r4)
            throw r3
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IViewColor makeColorFromRGBA(byte r1, byte r2, byte r3, byte r4) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r0 = r0.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IViewColor r0 = r0.mo366makeColorFromRGBAbW95L_I(r1, r2, r3, r4)
            com.apple.mediaservices.amskit.bindings.IViewColor r0 = com.apple.mediaservices.amskit.webcontainers.IViewColorKt.nativeWrapper(r0)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IErrorView makeErrorView(com.apple.mediaservices.amskit.bindings.AndroidViewEvents r2, com.apple.mediaservices.amskit.bindings.ViewRect r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "frame"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r1 = r1.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IViewEvents r2 = com.apple.mediaservices.amskit.webcontainers.IViewEventsKt.wrap(r2)
            com.apple.mediaservices.amskit.webcontainers.ViewRect r3 = com.apple.mediaservices.amskit.webcontainers.ViewUnitsKt.unwrap(r3)
            com.apple.mediaservices.amskit.webcontainers.IErrorView r1 = r1.makeErrorView(r2, r3, r4)
            com.apple.mediaservices.amskit.bindings.AndroidErrorView r1 = com.apple.mediaservices.amskit.webcontainers.IErrorViewKt.nativeWrapper(r1)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IMessageLoadingView makeMessageLoadingView() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r0 = r0.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView r0 = r0.makeMessageLoadingView()
            com.apple.mediaservices.amskit.bindings.AndroidMessageLoadingView r0 = com.apple.mediaservices.amskit.webcontainers.IMessageLoadingViewKt.nativeWrapper(r0)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.INavigationBar makeNavigationBar() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r0 = r0.viewFactory
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.makeNavigationBar()
            com.apple.mediaservices.amskit.bindings.AndroidNavigationBar r0 = com.apple.mediaservices.amskit.webcontainers.INavigationBarKt.nativeWrapper(r0)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.AndroidNavigationView makeNavigationView(com.apple.mediaservices.amskit.bindings.AndroidViewEvents r2) {
            r1 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r0 = r1.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IViewEvents r2 = com.apple.mediaservices.amskit.webcontainers.IViewEventsKt.wrap(r2)
            com.apple.mediaservices.amskit.webcontainers.INavigationView r2 = r0.makeNavigationView(r2)
            Nj.G r1 = r1.scope
            com.apple.mediaservices.amskit.bindings.AndroidNavigationView r1 = com.apple.mediaservices.amskit.webcontainers.INavigationViewKt.nativeWrapper(r2, r1)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.INavigationView makeNavigationView(com.apple.mediaservices.amskit.bindings.AndroidViewEvents r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AndroidNavigationView r0 = r0.makeNavigationView(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.ISandboxedWebView makeSandboxedWebView(com.apple.mediaservices.amskit.bindings.AndroidViewEvents r2, com.apple.mediaservices.amskit.bindings.WebAppearance r3, java.lang.String r4, com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r5, com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler r6) {
            r1 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "appearance"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "scheme"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "handler"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = r6
            com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler r6 = new com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler
            r6.<init>(r0)
            r0 = r3
            com.apple.mediaservices.amskit.webcontainers.WebAppearance r3 = new com.apple.mediaservices.amskit.webcontainers.WebAppearance
            r3.<init>(r0)
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r1 = r1.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IViewEvents r2 = com.apple.mediaservices.amskit.webcontainers.IViewEventsKt.wrap(r2)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5 = r5.wrap()
            com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView r1 = r1.makeSandboxedWebView(r2, r3, r4, r5, r6)
            com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebView r1 = com.apple.mediaservices.amskit.webcontainers.ISandboxedWebViewKt.nativeWrapper(r1)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.AndroidView makeView(com.apple.mediaservices.amskit.bindings.AndroidViewEvents r2) {
            r1 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r1 = r1.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IViewEvents r2 = com.apple.mediaservices.amskit.webcontainers.IViewEventsKt.wrap(r2)
            com.apple.mediaservices.amskit.webcontainers.IView r1 = r1.makeView(r2)
            com.apple.mediaservices.amskit.bindings.AndroidView r1 = com.apple.mediaservices.amskit.webcontainers.IViewKt.viewNativeWrapper(r1)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.IView makeView(com.apple.mediaservices.amskit.bindings.AndroidViewEvents r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AndroidView r0 = r0.makeView(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IWebCameraReaderInfoView makeWebCameraReaderInfoView(com.apple.mediaservices.amskit.bindings.AndroidViewEvents r2) {
            r1 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r1 = r1.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IViewEvents r2 = com.apple.mediaservices.amskit.webcontainers.IViewEventsKt.wrap(r2)
            com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView r1 = r1.makeWebCameraReaderInfoView(r2)
            com.apple.mediaservices.amskit.bindings.AndroidWebCameraReaderInfoView r1 = com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoViewKt.nativeWrapper(r1)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IWebContainerView makeWebContainerView(com.apple.mediaservices.amskit.bindings.AndroidViewEvents r2) {
            r1 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r0 = r1.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IViewEvents r2 = com.apple.mediaservices.amskit.webcontainers.IViewEventsKt.wrap(r2)
            com.apple.mediaservices.amskit.webcontainers.IWebContainerView r2 = r0.makeWebContainerView(r2)
            Nj.G r1 = r1.scope
            com.apple.mediaservices.amskit.bindings.AndroidWebContainerView r1 = com.apple.mediaservices.amskit.webcontainers.IWebContainerViewKt.nativeWrapper(r2, r1)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IWebSnapshotViewTask makeWebSnapshotView(com.apple.mediaservices.amskit.bindings.IWebView r5) {
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.IWebSnapshotViewTask$Completable r0 = com.apple.mediaservices.amskit.bindings.IWebSnapshotViewTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeWebSnapshotView$1 r2 = new com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeWebSnapshotView$1
            r3 = 0
            r2.<init>(r0, r4, r5, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.IWebSnapshotViewTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.AndroidWebView makeWebView(com.apple.mediaservices.amskit.bindings.AndroidViewEvents r5, com.apple.mediaservices.amskit.bindings.WebClientContext r6, com.apple.mediaservices.amskit.bindings.StringSpan r7) {
            r4 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "webClientContext"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "scripts"
            kotlin.jvm.internal.l.g(r7, r0)
            bi.u r7 = p042bi.v.Q(r7)
            com.apple.mediaservices.amskit.webcontainers.a r0 = new com.apple.mediaservices.amskit.webcontainers.a
            r0.<init>()
            Fj.x r7 = Fj.t.H(r7, r0)
            java.util.List r7 = Fj.t.M(r7)
            com.apple.mediaservices.amskit.webcontainers.IViewFactory r0 = r4.viewFactory
            com.apple.mediaservices.amskit.webcontainers.IViewEvents r5 = com.apple.mediaservices.amskit.webcontainers.IViewEventsKt.wrap(r5)
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r1 = new com.apple.mediaservices.amskit.webcontainers.WebClientContext
            com.apple.mediaservices.amskit.AMSKit r2 = r4.amsKit
            Nj.G r3 = r4.scope
            r1.<init>(r2, r3, r6)
            com.apple.mediaservices.amskit.webcontainers.IWebView r5 = r0.makeWebView(r5, r1, r7)
            Nj.G r4 = r4.scope
            com.apple.mediaservices.amskit.bindings.AndroidWebView r4 = com.apple.mediaservices.amskit.webcontainers.IWebViewKt.nativeWrapper(r5, r4)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.IWebView makeWebView(com.apple.mediaservices.amskit.bindings.AndroidViewEvents r1, com.apple.mediaservices.amskit.bindings.WebClientContext r2, com.apple.mediaservices.amskit.bindings.StringSpan r3) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AndroidWebView r0 = r0.makeWebView(r1, r2, r3)
            return r0
    }
}
