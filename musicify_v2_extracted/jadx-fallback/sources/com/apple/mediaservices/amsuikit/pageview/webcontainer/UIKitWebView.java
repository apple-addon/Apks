package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0001`BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J:\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001a2\"\u0010\u001e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0086@¢\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u0017H\u0096@¢\u0006\u0004\b&\u0010'J&\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b(\u0010)J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b+\u0010,J(\u00101\u001a\b\u0012\u0004\u0012\u00020#0\u00172\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/H\u0096@¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020#H\u0016¢\u0006\u0004\b3\u00104J\u001e\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00172\u0006\u00106\u001a\u000205H\u0096@¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020#H\u0016¢\u0006\u0004\b:\u00104J\u000f\u0010;\u001a\u00020#H\u0016¢\u0006\u0004\b;\u00104J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0017H\u0096@¢\u0006\u0004\b=\u0010'J$\u0010@\u001a\b\u0012\u0004\u0012\u00020#0\u00172\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00130>H\u0096@¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0013H\u0096@¢\u0006\u0004\bB\u0010'J\u000f\u0010C\u001a\u00020#H\u0017¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010ER\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bM\u0010NR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020#0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001c\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0019\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\\8G¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006a"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "LNj/G;", "scope", "LNj/N;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "webViewCompletable", "Lz0/q0;", "scrollYPx", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "webClientContext", "LQj/j0;", "LV0/y;", "tintColorHint", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "events", "<init>", "(LNj/G;LNj/N;Lz0/q0;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;LQj/j0;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "function", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "arguments", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "replaceJSArguments", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "withWebView", "(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "paddingPx", "", "setTopPaddingPx", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitNextStablePresentationUpdate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callAsyncJavaScript", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "evaluateJavaScript", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "request", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "response", "loadRequest", "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setIsContentLoaded", "()V", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "jsRequest", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "sendJSRequest", "(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUpRefreshControl", "tearDownRefreshControl", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "takeSnapshot", "", "additionalScripts", "updateUserScripts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTint", "Render", "(Lz0/n;I)V", "LNj/G;", "LNj/N;", "getWebViewCompletable", "()LNj/N;", "Lz0/q0;", "getScrollYPx$AMSUIKit_release", "()Lz0/q0;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "getWebClientContext", "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "LQj/j0;", "getTintColorHint", "()LQj/j0;", "LNj/r;", "contentLoadedCompletable", "LNj/r;", "Lz0/t0;", "LY0/e;", "_graphicsLayer", "Lz0/t0;", "", "isContentLoaded", "()Z", "Lz0/D1;", "getWebViewState", "(Lz0/n;I)Lz0/D1;", "webViewState", "Companion", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitWebView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView implements com.apple.mediaservices.amskit.webcontainers.IWebView {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.Companion Companion = null;
    private final p506z0.InterfaceC7000t0<Y0.e> _graphicsLayer;
    private final Nj.r<kotlin.Unit> contentLoadedCompletable;
    private final Nj.G scope;
    private final p506z0.InterfaceC6995q0 scrollYPx;
    private final Qj.j0<V0.C2558y> tintColorHint;
    private final com.apple.mediaservices.amskit.webcontainers.WebClientContext webClientContext;
    private final Nj.N<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView> webViewCompletable;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jl\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\r2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "applicationContext", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "webClientContext", "", "", "scripts", "LQj/j0;", "LV0/y;", "tintColorHint", "Ljava/lang/ref/WeakReference;", "activityContext", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "events", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "invoke", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView invoke$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.Companion r10, android.content.Context r11, Nj.G r12, com.apple.mediaservices.amskit.webcontainers.WebClientContext r13, java.util.List r14, Qj.j0 r15, Qj.j0 r16, com.apple.mediaservices.amskit.bag.Bag r17, com.apple.mediaservices.amskit.webcontainers.IViewEvents r18, int r19, java.lang.Object r20) {
                r0 = r19
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L14
                com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r0 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None
                r9 = r0
            L9:
                r1 = r10
                r2 = r11
                r3 = r12
                r4 = r13
                r5 = r14
                r6 = r15
                r7 = r16
                r8 = r17
                goto L17
            L14:
                r9 = r18
                goto L9
            L17:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r10 = r1.invoke(r2, r3, r4, r5, r6, r7, r8, r9)
                return r10
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView invoke(android.content.Context r12, Nj.G r13, com.apple.mediaservices.amskit.webcontainers.WebClientContext r14, java.util.List<java.lang.String> r15, Qj.j0<V0.C2558y> r16, Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r17, com.apple.mediaservices.amskit.bag.Bag r18, com.apple.mediaservices.amskit.webcontainers.IViewEvents r19) {
                r11 = this;
                java.lang.String r11 = "applicationContext"
                kotlin.jvm.internal.l.g(r12, r11)
                java.lang.String r11 = "scope"
                kotlin.jvm.internal.l.g(r13, r11)
                java.lang.String r11 = "webClientContext"
                kotlin.jvm.internal.l.g(r14, r11)
                java.lang.String r11 = "scripts"
                kotlin.jvm.internal.l.g(r15, r11)
                java.lang.String r11 = "tintColorHint"
                r9 = r16
                kotlin.jvm.internal.l.g(r9, r11)
                java.lang.String r11 = "activityContext"
                r1 = r17
                kotlin.jvm.internal.l.g(r1, r11)
                java.lang.String r11 = "bag"
                r7 = r18
                kotlin.jvm.internal.l.g(r7, r11)
                java.lang.String r11 = "events"
                r10 = r19
                kotlin.jvm.internal.l.g(r10, r11)
                z0.z0 r3 = new z0.z0
                r11 = 0
                r3.<init>(r11)
                Xj.c r11 = Nj.Y.f13596a
                Oj.e r11 = Uj.q.f22955a
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1
                r8 = 0
                r2 = r12
                r4 = r13
                r5 = r15
                r6 = r3
                r3 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                r3 = r6
                r12 = 2
                r2 = 0
                Nj.O r2 = Nj.C1699g.a(r13, r11, r2, r0, r12)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView
                r1 = r13
                r4 = r14
                r5 = r9
                r6 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ Y0.e $graphicsLayer;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView this$0;

        public AnonymousClass2(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1, Y0.e r2) {
                r0 = this;
                r0.this$0 = r1
                r0.$graphicsLayer = r2
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(Y0.e r0, X0.c r1) {
                kotlin.Unit r0 = invoke$lambda$3$lambda$2(r0, r1)
                return r0
        }

        public static /* synthetic */ kotlin.Unit b(X0.c r0, X0.e r1) {
                kotlin.Unit r0 = invoke$lambda$3$lambda$2$lambda$1(r0, r1)
                return r0
        }

        public static /* synthetic */ android.view.View c(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r0, android.content.Context r1) {
                android.view.View r0 = invoke$lambda$5$lambda$4(r0, r1)
                return r0
        }

        public static /* synthetic */ kotlin.Unit d(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r0, int r1, android.view.View r2) {
                kotlin.Unit r0 = invoke$lambda$7$lambda$6(r0, r1, r2)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$3$lambda$2(Y0.e r1, X0.c r2) {
                java.lang.String r0 = "$this$drawWithContent"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.c0 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.c0
                r0.<init>(r2)
                X0.e.t0(r2, r1, r0)
                Y0.g.a(r2, r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        private static final kotlin.Unit invoke$lambda$3$lambda$2$lambda$1(X0.c r1, X0.e r2) {
                java.lang.String r0 = "$this$record"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.Z1()
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        private static final android.view.View invoke$lambda$5$lambda$4(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, android.content.Context r2) {
                java.lang.String r0 = "activityContext"
                kotlin.jvm.internal.l.g(r2, r0)
                android.view.View r1 = r1.getView(r2)
                return r1
        }

        private static final kotlin.Unit invoke$lambda$7$lambda$6(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, int r2, android.view.View r3) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.setXMLTheme(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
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

        public final void invoke(p506z0.InterfaceC6988n r14, int r15) {
                r13 = this;
                r1 = r15 & 3
                r2 = 2
                if (r1 != r2) goto L10
                boolean r1 = r14.j()
                if (r1 != 0) goto Lc
                goto L10
            Lc:
                r14.I()
                return
            L10:
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r1 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r2 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r3 = r1.getColorScheme(r14, r2)
                long r5 = r3.m458getTintColor0d7_KjU()
                V0.y r3 = new V0.y
                r3.<init>(r5)
                r7 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                r14.P(r7)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r8 = r13.this$0
                boolean r8 = r14.C(r8)
                boolean r9 = r14.f(r5)
                r8 = r8 | r9
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r9 = r13.this$0
                java.lang.Object r10 = r14.A()
                z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
                r12 = 0
                if (r8 != 0) goto L3e
                if (r10 != r11) goto L46
            L3e:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2$1$1 r10 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2$1$1
                r10.<init>(r9, r5, r12)
                r14.t(r10)
            L46:
                oi.p r10 = (p308oi.p) r10
                r14.J()
                p506z0.V.g(r3, r10, r14)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r3 = r13.this$0
                r8 = 0
                z0.D1 r3 = r3.getWebViewState(r14, r8)
                java.lang.Object r3 = r3.getValue()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r3
                if (r3 != 0) goto L6c
                r1 = 756539543(0x2d17e097, float:8.633225E-12)
                r14.P(r1)
                r1 = 1
                com.apple.mediaservices.amsuikit.pageview.sheets.LoadingViewKt.LoadingView(r12, r14, r8, r1)
                r14.J()
                goto L117
            L6c:
                r5 = 1977963972(0x75e555c4, float:5.8143336E32)
                r14.P(r5)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r5 = r1.getColorScheme(r14, r2)
                boolean r5 = r5.getDarkTheme()
                if (r5 == 0) goto L8e
                r5 = 1978074704(0x75e70650, float:5.857171E32)
                r14.P(r5)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme r1 = r1.getWebContainerTheme(r14, r2)
                int r1 = r1.getDarkModeXMLTheme()
                r14.J()
                goto L9f
            L8e:
                r5 = 1978183855(0x75e8b0af, float:5.8993967E32)
                r14.P(r5)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme r1 = r1.getWebContainerTheme(r14, r2)
                int r1 = r1.getLightModeXMLTheme()
                r14.J()
            L9f:
                O0.i$a r2 = O0.i.a.f14365a
                java.lang.String r5 = "WebView"
                O0.i r2 = p312p1.C5651c1.a(r2, r5)
                r5 = 5004770(0x4c5de2, float:7.013177E-39)
                r14.P(r5)
                Y0.e r6 = r13.$graphicsLayer
                boolean r6 = r14.C(r6)
                Y0.e r9 = r13.$graphicsLayer
                java.lang.Object r10 = r14.A()
                if (r6 != 0) goto Lbd
                if (r10 != r11) goto Lc6
            Lbd:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.h r10 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.h
                r6 = 1
                r10.<init>(r9, r6)
                r14.t(r10)
            Lc6:
                oi.l r10 = (p308oi.l) r10
                r14.J()
                O0.i r2 = S0.l.c(r2, r10)
                r14.P(r5)
                boolean r5 = r14.C(r3)
                java.lang.Object r6 = r14.A()
                if (r5 != 0) goto Lde
                if (r6 != r11) goto Le6
            Lde:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.d0 r6 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.d0
                r6.<init>(r3)
                r14.t(r6)
            Le6:
                oi.l r6 = (p308oi.l) r6
                r14.J()
                r14.P(r7)
                boolean r5 = r14.C(r3)
                boolean r7 = r14.e(r1)
                r5 = r5 | r7
                java.lang.Object r7 = r14.A()
                if (r5 != 0) goto Lff
                if (r7 != r11) goto L107
            Lff:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.e0 r7 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.e0
                r7.<init>(r3, r1)
                r14.t(r7)
            L107:
                r3 = r7
                oi.l r3 = (p308oi.l) r3
                r14.J()
                r5 = 0
                r1 = r6
                r6 = 0
                r4 = r14
                R1.e.b(r1, r2, r3, r4, r5, r6)
                r14.J()
            L117:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r0 = r13.this$0
                r0.RenderSubViews(r14, r8)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2", f = "UIKitWebView.kt", l = {156}, m = "invokeSuspend")
    public static final class C43002 extends p150gi.i implements p308oi.p<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>>, java.lang.Object> {
        final /* synthetic */ java.lang.String $js;
        /* synthetic */ java.lang.Object L$0;
        int label;

        public C43002(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43002> r2) {
                r0 = this;
                r0.$js = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amskit.datastorage.AMSAny r0) {
                kotlin.Unit r0 = invokeSuspend$lambda$0(r0)
                return r0
        }

        private static final kotlin.Unit invokeSuspend$lambda$0(com.apple.mediaservices.amskit.datastorage.AMSAny r0) {
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2
                java.lang.String r1 = r1.$js
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43002) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r1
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
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.L$0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r4
                java.lang.String r1 = r3.$js
                r3.label = r2
                java.lang.Object r4 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebViewKt.callAsyncJavaScript(r4, r1, r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                com.apple.mediaservices.amsuikit.pageview.webcontainer.f0 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.f0
                r3.<init>()
                com.apple.mediaservices.amskit.bindings.Expected r3 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r3)
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", f = "UIKitWebView.kt", l = {202}, m = "evaluateJavaScript")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.evaluateJavaScript(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2", f = "UIKitWebView.kt", l = {304}, m = "invokeSuspend")
    public static final class C43012 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView this$0;

        public C43012(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43012> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2 r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43012) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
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
                goto L2c
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r4 = r3.this$0
                Qj.j0 r4 = r4.getTintColorHint()
                Qj.a0 r1 = new Qj.a0
                r1.<init>(r4)
                r3.label = r2
                java.lang.Object r4 = com.apple.android.music.library3.Q0.v(r1, r3)
                if (r4 != r0) goto L2c
                return r0
            L2c:
                V0.y r4 = (V0.C2558y) r4
                long r3 = r4.f23313a
                java.lang.String r3 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColorKt.m410toAMSCoreRGBHex8_81llA(r3)
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", f = "UIKitWebView.kt", l = {210, 242}, m = "loadRequest")
    public static final class C43021 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView this$0;

        public C43021(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43021> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.loadRequest(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "webView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2", f = "UIKitWebView.kt", l = {}, m = "invokeSuspend")
    public static final class C43032 extends p150gi.i implements p308oi.p<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.network.HTTPRequest $request;
        final /* synthetic */ com.apple.mediaservices.amskit.network.HTTPResponse $response;
        /* synthetic */ java.lang.Object L$0;
        int label;

        public C43032(com.apple.mediaservices.amskit.network.HTTPResponse r1, com.apple.mediaservices.amskit.network.HTTPRequest r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43032> r3) {
                r0 = this;
                r0.$response = r1
                r0.$request = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2
                com.apple.mediaservices.amskit.network.HTTPResponse r1 = r2.$response
                com.apple.mediaservices.amskit.network.HTTPRequest r2 = r2.$request
                r0.<init>(r1, r2, r4)
                r0.L$0 = r3
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43032) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r6.label
                if (r0 != 0) goto L92
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.L$0
                r0 = r7
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r0
                com.apple.mediaservices.amskit.network.HTTPResponse r7 = r6.$response
                if (r7 != 0) goto L5e
                com.apple.mediaservices.amskit.network.HTTPRequest r7 = r6.$request
                java.net.URL r7 = r7.getUrl()
                java.util.Objects.toString(r7)
                com.apple.mediaservices.amskit.network.HTTPRequest r7 = r6.$request
                java.net.URL r7 = r7.getUrl()
                java.lang.String r7 = r7.toExternalForm()
                java.lang.String r1 = "toExternalForm(...)"
                kotlin.jvm.internal.l.f(r7, r1)
                com.apple.mediaservices.amskit.network.HTTPRequest r6 = r6.$request
                Fj.i r6 = r6.getHeaders()
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r6, r1)
                java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                r1.<init>()
                java.util.Iterator r6 = r6.iterator()
            L3e:
                boolean r2 = r6.hasNext()
                if (r2 == 0) goto L56
                java.lang.Object r2 = r6.next()
                kotlin.Pair r2 = (kotlin.Pair) r2
                java.lang.Object r3 = r2.component1()
                java.lang.Object r2 = r2.component2()
                r1.put(r3, r2)
                goto L3e
            L56:
                java.util.Map r6 = p042bi.H.u(r1)
                r0.loadUrlWithAMSScripts(r7, r6)
                goto L8f
            L5e:
                byte[] r7 = r7.getBody()
                java.lang.String r2 = Gj.w.w(r7)
                com.apple.mediaservices.amskit.network.HTTPRequest r7 = r6.$request
                java.net.URL r7 = r7.getUrl()
                java.util.Objects.toString(r7)
                com.apple.mediaservices.amskit.network.HTTPResponse r7 = r6.$response
                r7.getStatusCode()
                Gj.A.Q(r2)
                com.apple.mediaservices.amskit.network.HTTPResponse r7 = r6.$response
                com.apple.mediaservices.amsuikit.utils.HTTPResourceType r7 = com.apple.mediaservices.amsuikit.utils.HTTPResourceTypeKt.extractResourceType(r7)
                java.lang.String r3 = r7.component1()
                java.lang.String r4 = r7.component2()
                com.apple.mediaservices.amskit.network.HTTPResponse r6 = r6.$response
                java.net.URL r1 = r6.getUrl()
                r5 = 0
                r0.loadDataWithBaseURLWithAMSScripts(r1, r2, r3, r4, r5)
            L8f:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L92:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "webView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2", f = "UIKitWebView.kt", l = {259}, m = "invokeSuspend")
    public static final class C43042 extends p150gi.i implements p308oi.p<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.WebJSResponse>>, java.lang.Object> {
        final /* synthetic */ java.lang.String $data;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebJSRequest $jsRequest;
        final /* synthetic */ long $mark;
        final /* synthetic */ java.lang.String $name;
        /* synthetic */ java.lang.Object L$0;
        int label;

        public C43042(java.lang.String r1, java.lang.String r2, long r3, com.apple.mediaservices.amskit.webcontainers.WebJSRequest r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43042> r6) {
                r0 = this;
                r0.$name = r1
                r0.$data = r2
                r0.$mark = r3
                r0.$jsRequest = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2
                java.lang.String r1 = r7.$name
                java.lang.String r2 = r7.$data
                long r3 = r7.$mark
                com.apple.mediaservices.amskit.webcontainers.WebJSRequest r5 = r7.$jsRequest
                r6 = r9
                r0.<init>(r1, r2, r3, r5, r6)
                r0.L$0 = r8
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.WebJSResponse>> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43042) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.WebJSResponse>> r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r1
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3e
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.L$0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r6 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r6
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "return AMS.callService("
                r1.<init>(r3)
                java.lang.String r3 = r5.$name
                r1.append(r3)
                java.lang.String r3 = ", "
                r1.append(r3)
                java.lang.String r3 = r5.$data
                r4 = 41
                java.lang.String r1 = H.C1151a.f(r1, r3, r4)
                r5.label = r2
                java.lang.Object r6 = r6.callAsyncJavaScriptRaw(r1, r5)
                if (r6 != r0) goto L3e
                return r0
            L3e:
                com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
                long r0 = r5.$mark
                boolean r3 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r3 == 0) goto L72
                com.apple.mediaservices.amskit.bindings.Expected$Success r6 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r6
                java.lang.Object r6 = r6.getValue()
                com.apple.mediaservices.amskit.datastorage.AMSAny r6 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r6
                long r0 = r5.$mark
                long r0 = Hj.f.a(r0)
                com.apple.mediaservices.amskit.webcontainers.WebJSResponse$Companion r3 = com.apple.mediaservices.amskit.webcontainers.WebJSResponse.Companion
                com.apple.mediaservices.amskit.webcontainers.WebJSRequest r5 = r5.$jsRequest
                r4 = 0
                java.lang.String r6 = com.apple.mediaservices.amskit.datastorage.AMSAny.toJson$default(r6, r4, r2, r4)
                java.lang.String r2 = "<this>"
                kotlin.jvm.internal.l.g(r6, r2)
                java.nio.charset.Charset r2 = Gj.C1150b.f5517b
                byte[] r6 = r6.getBytes(r2)
                java.lang.String r2 = "getBytes(...)"
                kotlin.jvm.internal.l.f(r6, r2)
                com.apple.mediaservices.amskit.bindings.Expected r5 = r3.m368makeSxA4cEA(r5, r6, r0)
                return r5
            L72:
                boolean r5 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r5 == 0) goto L8a
                com.apple.mediaservices.amskit.bindings.Expected$Failure r6 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r6
                com.apple.mediaservices.amskit.AMSException r5 = r6.getException()
                long r0 = Hj.f.a(r0)
                Hj.a.u(r0)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r6 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r5 = r6.failure(r5)
                return r5
            L8a:
                ai.n r5 = new ai.n
                r5.<init>()
                throw r5
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2", f = "UIKitWebView.kt", l = {}, m = "invokeSuspend")
    public static final class C43052 extends p150gi.i implements p308oi.p<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ int $paddingPx;
        /* synthetic */ java.lang.Object L$0;
        int label;

        public C43052(int r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43052> r2) {
                r0 = this;
                r0.$paddingPx = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2
                int r1 = r1.$paddingPx
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43052) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r1.label
                if (r0 != 0) goto L15
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.L$0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r2
                int r1 = r1.$paddingPx
                r2.setPadding(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L15:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$takeSnapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", f = "UIKitWebView.kt", l = {283}, m = "takeSnapshot")
    public static final class C43061 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView this$0;

        public C43061(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43061> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r2 = r1.this$0
                java.lang.Object r1 = r2.takeSnapshot(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", f = "UIKitWebView.kt", l = {298}, m = "updateUserScripts")
    public static final class C43071 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView this$0;

        public C43071(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43071> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.updateUserScripts(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2", f = "UIKitWebView.kt", l = {298}, m = "invokeSuspend")
    public static final class C43082 extends p150gi.i implements p308oi.p<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.util.List<java.lang.String> $additionalScripts;
        /* synthetic */ java.lang.Object L$0;
        int label;

        public C43082(java.util.List<java.lang.String> r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43082> r2) {
                r0 = this;
                r0.$additionalScripts = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2
                java.util.List<java.lang.String> r1 = r1.$additionalScripts
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43082) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r1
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
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.L$0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r4
                java.util.List<java.lang.String> r1 = r3.$additionalScripts
                r3.label = r2
                java.lang.Object r3 = r4.updateUserScripts(r1, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "LNj/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2", f = "UIKitWebView.kt", l = {125, 126}, m = "invokeSuspend")
    public static final class C43092<R> extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super R>, java.lang.Object> {
        final /* synthetic */ p308oi.p<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, kotlin.coroutines.Continuation<? super R>, java.lang.Object> $block;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView this$0;

        public C43092(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1, p308oi.p<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43092> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$block = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r0 = r1.this$0
                oi.p<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r1 = r1.$block
                r2.<init>(r0, r1, r3)
                return r2
        }

        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super R> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43092) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, java.lang.Object r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r5)
                return r5
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                p020ai.r.b(r5)
                goto L2e
            L1c:
                p020ai.r.b(r5)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r5 = r4.this$0
                Nj.N r5 = r5.getWebViewCompletable()
                r4.label = r3
                java.lang.Object r5 = r5.l(r4)
                if (r5 != r0) goto L2e
                goto L3a
            L2e:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r5 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r5
                oi.p<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r1 = r4.$block
                r4.label = r2
                java.lang.Object r4 = r1.invoke(r5, r4)
                if (r4 != r0) goto L3b
            L3a:
                return r0
            L3b:
                return r4
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.Companion = r0
            r0 = 8
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.$stable = r0
            return
    }

    public UIKitWebView(Nj.G r8, Nj.N<? extends com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView> r9, p506z0.InterfaceC6995q0 r10, com.apple.mediaservices.amskit.webcontainers.WebClientContext r11, Qj.j0<V0.C2558y> r12, com.apple.mediaservices.amskit.webcontainers.IViewEvents r13) {
            r7 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "webViewCompletable"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "scrollYPx"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "webClientContext"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "tintColorHint"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r13, r0)
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r1 = r7
            r4 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            r1.scope = r8
            r1.webViewCompletable = r9
            r1.scrollYPx = r10
            r1.webClientContext = r11
            r1.tintColorHint = r12
            Nj.s r7 = new Nj.s
            r7.<init>()
            r1.contentLoadedCompletable = r7
            r7 = 0
            z0.C0 r7 = C4.f.h(r7)
            r1._graphicsLayer = r7
            return
    }

    public /* synthetic */ UIKitWebView(Nj.G r8, Nj.N r9, p506z0.InterfaceC6995q0 r10, com.apple.mediaservices.amskit.webcontainers.WebClientContext r11, Qj.j0 r12, com.apple.mediaservices.amskit.webcontainers.IViewEvents r13, int r14, kotlin.jvm.internal.C5263g r15) {
            r7 = this;
            r14 = r14 & 32
            if (r14 == 0) goto L6
            com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r13 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None
        L6:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    private static final kotlin.Unit Render$lambda$5(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.Render(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$get_graphicsLayer$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r0) {
            z0.t0<Y0.e> r0 = r0._graphicsLayer
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = Render$lambda$5(r0, r1, r2, r3)
            return r0
    }

    private final com.apple.mediaservices.amskit.bindings.Expected<java.lang.String> replaceJSArguments(java.lang.String r10, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r11) {
            r9 = this;
            com.apple.mediaservices.amskit.datastorage.EncodeOptions r9 = com.apple.mediaservices.amskit.datastorage.EncodeOptions.EncodeTimeAsEpochSeconds
            java.util.EnumSet r9 = java.util.EnumSet.of(r9)
            java.lang.String r0 = "of(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            java.lang.String r9 = r11.toJson(r9)
            gk.c$a r11 = gk.AbstractC5005c.f58899d     // Catch: java.lang.IllegalArgumentException -> L4d
            gk.l r9 = r11.e(r9)     // Catch: java.lang.IllegalArgumentException -> L4d
            gk.y r9 = gk.m.k(r9)     // Catch: java.lang.IllegalArgumentException -> L4d
            java.util.Map<java.lang.String, gk.l> r9 = r9.f58943a
            java.util.Set r9 = r9.entrySet()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L25:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L46
            java.lang.Object r11 = r9.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r0 = r11.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r11 = r11.getValue()
            gk.l r11 = (gk.l) r11
            java.lang.String r11 = r11.toString()
            java.lang.String r10 = Gj.w.B(r10, r0, r11)
            goto L25
        L46:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.success(r10)
            return r9
        L4d:
            r0 = move-exception
            r9 = r0
            r5 = r9
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r4 = 0
            r6 = 0
            java.lang.String r3 = "callAsyncJavaScript: JSON parsing failed"
            r7 = 40
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r8, int r9) {
            r7 = this;
            r0 = -1962117345(0xffffffff8b0c771f, float:-2.7052636E-32)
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
            goto L72
        L28:
            Y0.e r0 = V0.N.a(r4)
            r1 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r4.P(r1)
            boolean r1 = r4.C(r7)
            boolean r2 = r4.C(r0)
            r1 = r1 | r2
            java.lang.Object r2 = r4.A()
            if (r1 != 0) goto L45
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L4e
        L45:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$1$1 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$1$1
            r1 = 0
            r2.<init>(r7, r0, r1)
            r4.t(r2)
        L4e:
            oi.p r2 = (p308oi.p) r2
            r1 = 0
            r4.Y(r1)
            Y0.i r1 = Y0.e.f26541y
            p506z0.V.g(r0, r2, r4)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2 r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2
            r1.<init>(r7, r0)
            r0 = 823132682(0x3110020a, float:2.0955917E-9)
            r2 = 1
            H0.h r3 = H0.i.c(r0, r2, r1, r4)
            int r8 = r8 << 6
            r8 = r8 & 896(0x380, float:1.256E-42)
            r5 = r8 | 48
            r6 = 1
            r2 = 0
            r1 = r7
            r1.RenderFrame(r2, r3, r4, r5, r6)
        L72:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto L7f
            com.apple.mediaservices.amsuikit.pageview.webcontainer.b0 r8 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.b0
            r8.<init>(r1, r9)
            r7.f85921d = r8
        L7f:
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public java.lang.Object awaitNextStablePresentationUpdate(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Unit r1 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public java.lang.Object callAsyncJavaScript(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r4) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.Expected r2 = r1.replaceJSArguments(r2, r3)
            boolean r3 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r3 == 0) goto L1b
            com.apple.mediaservices.amskit.bindings.Expected$Success r2 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2
            r0 = 0
            r3.<init>(r2, r0)
            java.lang.Object r1 = r1.withWebView(r3, r4)
            return r1
        L1b:
            boolean r1 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L2c
            com.apple.mediaservices.amskit.bindings.Expected$Failure r2 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r2
            com.apple.mediaservices.amskit.AMSException r1 = r2.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
            return r1
        L2c:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public java.lang.Object evaluateJavaScript(java.lang.String r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$result$1 r6 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$result$1
            r2 = 0
            r6.<init>(r5, r2)
            r0.label = r3
            java.lang.Object r6 = r4.withWebView(r6, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            java.lang.String r6 = (java.lang.String) r6
            com.apple.mediaservices.amskit.datastorage.AMSAny$Companion r4 = com.apple.mediaservices.amskit.datastorage.AMSAny.Companion
            com.apple.mediaservices.amskit.bindings.Expected r4 = r4.fromJson(r6)
            return r4
    }

    public final p506z0.InterfaceC6995q0 getScrollYPx$AMSUIKit_release() {
            r0 = this;
            z0.q0 r0 = r0.scrollYPx
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public java.lang.Object getTint(kotlin.coroutines.Continuation<? super java.lang.String> r5) {
            r4 = this;
            int r0 = Hj.a.f6551d
            r0 = 2
            Hj.c r1 = Hj.c.SECONDS
            long r0 = Gj.C1149a.u(r0, r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2
            r3 = 0
            r2.<init>(r4, r3)
            java.lang.Object r4 = Nj.S0.c(r0, r2, r5)
            return r4
    }

    public final Qj.j0<V0.C2558y> getTintColorHint() {
            r0 = this;
            Qj.j0<V0.y> r0 = r0.tintColorHint
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.WebClientContext getWebClientContext() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r0 = r0.webClientContext
            return r0
    }

    public final Nj.N<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView> getWebViewCompletable() {
            r0 = this;
            Nj.N<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView> r0 = r0.webViewCompletable
            return r0
    }

    public final p506z0.D1<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView> getWebViewState(p506z0.InterfaceC6988n r6, int r7) {
            r5 = this;
            r7 = 671427981(0x28052d8d, float:7.39286E-15)
            r6.P(r7)
            Nj.N<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView> r7 = r5.webViewCompletable
            r0 = 5004770(0x4c5de2, float:7.013177E-39)
            r6.P(r0)
            boolean r0 = r6.C(r5)
            java.lang.Object r1 = r6.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            r3 = 0
            if (r0 != 0) goto L1d
            if (r1 != r2) goto L25
        L1d:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$webViewState$1$1 r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$webViewState$1$1
            r1.<init>(r5, r3)
            r6.t(r1)
        L25:
            oi.p r1 = (p308oi.p) r1
            r6.J()
            java.lang.Object r5 = r6.A()
            if (r5 != r2) goto L37
            z0.C0 r5 = C4.f.h(r3)
            r6.t(r5)
        L37:
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            boolean r0 = r6.C(r1)
            java.lang.Object r4 = r6.A()
            if (r0 != 0) goto L45
            if (r4 != r2) goto L4d
        L45:
            z0.w1 r4 = new z0.w1
            r4.<init>(r1, r5, r3)
            r6.t(r4)
        L4d:
            oi.p r4 = (p308oi.p) r4
            p506z0.V.g(r7, r4, r6)
            r6.J()
            return r5
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public boolean isContentLoaded() {
            r0 = this;
            Nj.r<kotlin.Unit> r0 = r0.contentLoadedCompletable
            boolean r0 = r0.z()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public java.lang.Object loadRequest(com.apple.mediaservices.amskit.network.HTTPRequest r6, com.apple.mediaservices.amskit.network.HTTPResponse r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r8) {
            r5 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43021
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L53
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r8)
            goto L48
        L36:
            p020ai.r.b(r8)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2 r8 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2
            r2 = 0
            r8.<init>(r7, r6, r2)
            r0.label = r4
            java.lang.Object r6 = r5.withWebView(r8, r0)
            if (r6 != r1) goto L48
            goto L52
        L48:
            Nj.r<kotlin.Unit> r5 = r5.contentLoadedCompletable
            r0.label = r3
            java.lang.Object r5 = r5.l(r0)
            if (r5 != r1) goto L53
        L52:
            return r1
        L53:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Unit r6 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r5 = r5.success(r6)
            return r5
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public java.lang.Object sendJSRequest(com.apple.mediaservices.amskit.webcontainers.WebJSRequest r8, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.WebJSResponse>> r9) {
            r7 = this;
            long r3 = Hj.e.a()
            com.apple.mediaservices.amskit.datastorage.AMSAny$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAny.Companion
            java.lang.String r1 = r8.getService()
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = r0.fromString(r1)
            com.apple.mediaservices.amskit.datastorage.EncodeOptions r1 = com.apple.mediaservices.amskit.datastorage.EncodeOptions.EncodeTimeAsEpochSeconds
            java.util.EnumSet r1 = java.util.EnumSet.of(r1)
            java.lang.String r2 = "of(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.String r1 = r0.toJson(r1)
            byte[] r0 = r8.getToJson()
            java.lang.String r2 = Gj.w.w(r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2
            r6 = 0
            r5 = r8
            r0.<init>(r1, r2, r3, r5, r6)
            java.lang.Object r7 = r7.withWebView(r0, r9)
            return r7
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public void setIsContentLoaded() {
            r1 = this;
            Nj.r<kotlin.Unit> r1 = r1.contentLoadedCompletable
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r1.u(r0)
            return
    }

    public final java.lang.Object setTopPaddingPx(int r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2
            r1 = 0
            r0.<init>(r3, r1)
            java.lang.Object r2 = r2.withWebView(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto Lf
            return r2
        Lf:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public void setUpRefreshControl() {
            r0 = this;
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public java.lang.Object takeSnapshot(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IView>> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43061
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$takeSnapshot$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43061) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$takeSnapshot$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$takeSnapshot$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            p020ai.r.b(r6)     // Catch: java.lang.NullPointerException -> L57
            goto L46
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            p020ai.r.b(r6)
            z0.t0<Y0.e> r6 = r5._graphicsLayer     // Catch: java.lang.NullPointerException -> L57
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.NullPointerException -> L57
            Y0.e r6 = (Y0.e) r6     // Catch: java.lang.NullPointerException -> L57
            if (r6 == 0) goto L57
            r0.label = r3     // Catch: java.lang.NullPointerException -> L57
            java.lang.Object r6 = r6.l(r0)     // Catch: java.lang.NullPointerException -> L57
            if (r6 != r1) goto L46
            return r1
        L46:
            V0.O r6 = (V0.O) r6     // Catch: java.lang.NullPointerException -> L57
            if (r6 == 0) goto L57
            int r0 = r6.g()     // Catch: java.lang.NullPointerException -> L57
            if (r0 <= 0) goto L57
            int r0 = r6.e()     // Catch: java.lang.NullPointerException -> L57
            if (r0 <= 0) goto L57
            r4 = r6
        L57:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView r6 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView
            com.apple.mediaservices.amskit.webcontainers.IViewColor r0 = r5.getBackgroundColor()
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor) r0
            com.apple.mediaservices.amskit.webcontainers.ViewRect r5 = r5.getFrame()
            r6.<init>(r4, r0, r5)
            r6.toString()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r5 = r5.success(r6)
            return r5
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public void tearDownRefreshControl() {
            r0 = this;
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public java.lang.Object updateUserScripts(java.util.List<java.lang.String> r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43071
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43071) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2 r6 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2
            r2 = 0
            r6.<init>(r5, r2)
            r0.label = r3
            java.lang.Object r4 = r4.withWebView(r6, r0)
            if (r4 != r1) goto L41
            return r1
        L41:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Unit r5 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r4 = r4.success(r5)
            return r4
    }

    public final <R> java.lang.Object withWebView(p308oi.p<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super R> r6) {
            r4 = this;
            Nj.G r0 = r4.scope
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.O r4 = Nj.C1699g.a(r0, r1, r3, r2, r4)
            java.lang.Object r4 = r4.O(r6)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            return r4
    }
}
