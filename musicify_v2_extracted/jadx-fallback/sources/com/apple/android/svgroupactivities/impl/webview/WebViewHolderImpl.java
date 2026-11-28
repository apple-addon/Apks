package com.apple.android.svgroupactivities.impl.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 /2\u00020\u0001:\u0001/B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u0011J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00042\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u000bH\u0016¢\u0006\u0004\b\u001e\u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010.¨\u00060"}, d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;", "Landroid/content/Context;", "context", "", "clientName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "createAndInitWebView", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;", "notify", "notifyListeners", "(Loi/l;)V", "clearListeners", "()V", "Landroid/webkit/WebView;", "createWebView", "(Landroid/content/Context;)Landroid/webkit/WebView;", "Landroid/webkit/WebViewClient;", "createWebViewClient", "(Landroid/content/Context;)Landroid/webkit/WebViewClient;", "listener", "addListener", "(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V", "removeListener", "release", "call", "evaluateJavaScript", "(Ljava/lang/String;)V", "callback", "(Ljava/lang/String;Loi/l;)V", "", "isPageLoaded", "()Z", "Ljava/lang/String;", "webView", "Landroid/webkit/WebView;", "", "listeners", "Ljava/util/Set;", "LNj/G;", "mainScope", "LNj/G;", "Z", "Companion", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewHolderImpl implements com.apple.android.svgroupactivities.impl.webview.WebViewHolder {
    public static final com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.Companion Companion = null;
    private static final java.lang.String DOMAIN = "groupactivities.apple.com";
    private static final java.lang.String TAG = null;
    private static final java.lang.String URL = "https://groupactivities.apple.com/index.html";
    private final java.lang.String clientName;
    private boolean isPageLoaded;
    private java.util.Set<com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener> listeners;
    private final Nj.G mainScope;
    private android.webkit.WebView webView;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion;", "", "<init>", "()V", "TAG", "", "DOMAIN", "URL", "create", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;", "context", "Landroid/content/Context;", "clientName", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final java.lang.Object create(android.content.Context r3, java.lang.String r4, kotlin.coroutines.Continuation<? super com.apple.android.svgroupactivities.impl.webview.WebViewHolder> r5) {
                r2 = this;
                Uj.d r2 = Nj.H.b()
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1 r0 = new com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1
                r1 = 0
                r0.<init>(r3, r4, r1)
                r3 = 3
                Nj.O r2 = Nj.C1699g.a(r2, r1, r1, r0, r3)
                java.lang.Object r2 = r2.O(r5)
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createWebViewClient$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\u000bJ#\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"com/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "", "url", "(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;", "", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "LC5/b;", "assetLoader", "LC5/b;", "getAssetLoader", "()LC5/b;", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 extends android.webkit.WebViewClient {
        private final C5.b assetLoader;
        final /* synthetic */ com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl this$0;

        public AnonymousClass1(android.content.Context r4, com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r5) {
                r3 = this;
                r3.this$0 = r5
                r3.<init>()
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                C5.b$a r0 = new C5.b$a
                r0.<init>()
                D5.c r1 = new D5.c
                r1.<init>()
                r1.f2664a = r4
                r0.f1911a = r1
                w2.b r4 = new w2.b
                java.lang.String r1 = "/"
                r4.<init>(r1, r0)
                r5.add(r4)
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r5 = r5.iterator()
            L2b:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L48
                java.lang.Object r0 = r5.next()
                w2.b r0 = (p448w2.b) r0
                F r1 = r0.f80194a
                java.lang.String r1 = (java.lang.String) r1
                S r0 = r0.f80195b
                C5.b$b r0 = (C5.b.InterfaceC0018b) r0
                C5.b$c r2 = new C5.b$c
                r2.<init>(r1, r0)
                r4.add(r2)
                goto L2b
            L48:
                C5.b r5 = new C5.b
                r5.<init>(r4)
                r3.assetLoader = r5
                return
        }

        public static /* synthetic */ kotlin.Unit a(com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r0) {
                kotlin.Unit r0 = onPageFinished$lambda$0(r0)
                return r0
        }

        private static final kotlin.Unit onPageFinished$lambda$0(com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r1) {
                java.lang.String r0 = "listener"
                kotlin.jvm.internal.l.g(r1, r0)
                r1.onPageLoadComplete()
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        public final C5.b getAssetLoader() {
                r0 = this;
                C5.b r0 = r0.assetLoader
                return r0
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(android.webkit.WebView r1, java.lang.String r2) {
                r0 = this;
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r1 = r0.this$0
                r2 = 1
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$setPageLoaded$p(r1, r2)
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r0 = r0.this$0
                com.apple.android.music.player2.A0 r1 = new com.apple.android.music.player2.A0
                r2 = 3
                r1.<init>(r2)
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$notifyListeners(r0, r1)
                return
        }

        @Override // android.webkit.WebViewClient
        public android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView r2, android.webkit.WebResourceRequest r3) {
                r1 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "request"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
                android.net.Uri r2 = r3.getUrl()
                java.util.Objects.toString(r2)
                C5.b r1 = r1.assetLoader
                android.net.Uri r2 = r3.getUrl()
                android.webkit.WebResourceResponse r1 = r1.a(r2)
                return r1
        }

        @Override // android.webkit.WebViewClient
        public android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "url"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
                C5.b r1 = r1.assetLoader
                android.net.Uri r2 = android.net.Uri.parse(r3)
                android.webkit.WebResourceResponse r1 = r1.a(r2)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2", f = "WebViewHolderImpl.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $call;
        final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> $callback;
        int label;
        final /* synthetic */ com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl this$0;

        public AnonymousClass2(com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r1, java.lang.String r2, p308oi.l<? super java.lang.String, kotlin.Unit> r3, kotlin.coroutines.Continuation<? super com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.AnonymousClass2> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$call = r2
                r0.$callback = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        public static /* synthetic */ void c(java.lang.String r0, p308oi.l r1) {
                invokeSuspend$lambda$0(r1, r0)
                return
        }

        private static final void invokeSuspend$lambda$0(p308oi.l r0, java.lang.String r1) {
                r0.invoke(r1)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2 r3 = new com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r0 = r2.this$0
                java.lang.String r1 = r2.$call
                oi.l<java.lang.String, kotlin.Unit> r2 = r2.$callback
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2 r0 = (com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.AnonymousClass2) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r2.label
                if (r0 != 0) goto L20
                p020ai.r.b(r3)
                com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r3 = r2.this$0
                android.webkit.WebView r3 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getWebView$p(r3)
                if (r3 == 0) goto L1d
                java.lang.String r0 = r2.$call
                oi.l<java.lang.String, kotlin.Unit> r2 = r2.$callback
                com.apple.android.svgroupactivities.impl.webview.a r1 = new com.apple.android.svgroupactivities.impl.webview.a
                r1.<init>(r2)
                r3.evaluateJavascript(r0, r1)
            L1d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
            L20:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                r2.<init>(r3)
                throw r2
        }
    }

    static {
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion r0 = new com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.Companion = r0
            java.lang.Class<com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl> r0 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.class
            java.lang.String r0 = r0.getName()
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.TAG = r0
            return
    }

    private WebViewHolderImpl(android.content.Context r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.clientName = r2
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r0.listeners = r2
            Uj.d r2 = Nj.H.b()
            r0.mainScope = r2
            r0.createAndInitWebView(r1)
            return
    }

    public /* synthetic */ WebViewHolderImpl(android.content.Context r1, java.lang.String r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static /* synthetic */ kotlin.Unit a(java.lang.String r0) {
            kotlin.Unit r0 = evaluateJavaScript$lambda$2(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.TAG
            return r0
    }

    public static final /* synthetic */ android.webkit.WebView access$getWebView$p(com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r0) {
            android.webkit.WebView r0 = r0.webView
            return r0
    }

    public static final /* synthetic */ void access$notifyListeners(com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r0, p308oi.l r1) {
            r0.notifyListeners(r1)
            return
    }

    public static final /* synthetic */ void access$setPageLoaded$p(com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r0, boolean r1) {
            r0.isPageLoaded = r1
            return
    }

    private final void clearListeners() {
            r1 = this;
            java.util.Set<com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener> r0 = r1.listeners
            monitor-enter(r0)
            java.util.Set<com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener> r1 = r1.listeners     // Catch: java.lang.Throwable -> Lc
            r1.clear()     // Catch: java.lang.Throwable -> Lc
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)
            return
        Lc:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    private final void createAndInitWebView(android.content.Context r3) {
            r2 = this;
            r0 = 1
            android.webkit.WebView.setWebContentsDebuggingEnabled(r0)
            android.webkit.WebView r3 = r2.createWebView(r3)
            java.lang.String r0 = "https://groupactivities.apple.com/index.html"
            r3.loadUrl(r0)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1 r0 = new com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1
            r0.<init>(r2)
            java.lang.String r1 = r2.clientName
            r3.addJavascriptInterface(r0, r1)
            r2.webView = r3
            return
    }

    private final android.webkit.WebView createWebView(android.content.Context r4) {
            r3 = this;
            android.webkit.WebView r0 = new android.webkit.WebView
            r0.<init>(r4)
            android.webkit.WebSettings r1 = r0.getSettings()
            r2 = 1
            r1.setJavaScriptEnabled(r2)
            android.webkit.WebSettings r1 = r0.getSettings()
            r2 = 0
            r1.setAllowFileAccessFromFileURLs(r2)
            android.webkit.WebSettings r1 = r0.getSettings()
            r1.setAllowUniversalAccessFromFileURLs(r2)
            android.webkit.WebSettings r1 = r0.getSettings()
            r1.setAllowFileAccess(r2)
            android.webkit.WebSettings r1 = r0.getSettings()
            r1.setAllowContentAccess(r2)
            android.webkit.WebViewClient r3 = r3.createWebViewClient(r4)
            r0.setWebViewClient(r3)
            return r0
    }

    private final android.webkit.WebViewClient createWebViewClient(android.content.Context r2) {
            r1 = this;
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createWebViewClient$1 r0 = new com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createWebViewClient$1
            r0.<init>(r2, r1)
            return r0
    }

    private static final kotlin.Unit evaluateJavaScript$lambda$2(java.lang.String r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private final void notifyListeners(p308oi.l<? super com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener, kotlin.Unit> r3) {
            r2 = this;
            java.util.Set<com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener> r0 = r2.listeners
            monitor-enter(r0)
            java.util.Set<com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener> r2 = r2.listeners     // Catch: java.lang.Throwable -> L1b
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L1b
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L1b
        Lb:
            boolean r1 = r2.hasNext()     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L1d
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L1b
            com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener r1 = (com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener) r1     // Catch: java.lang.Throwable -> L1b
            r3.invoke(r1)     // Catch: java.lang.Throwable -> L1b
            goto Lb
        L1b:
            r2 = move-exception
            goto L21
        L1d:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)
            return
        L21:
            monitor-exit(r0)
            throw r2
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void addListener(com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener> r0 = r1.listeners
            monitor-enter(r0)
            java.util.Set<com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener> r1 = r1.listeners     // Catch: java.lang.Throwable -> Lf
            r1.add(r2)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return
        Lf:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void evaluateJavaScript(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            C9.d r0 = new C9.d
            r1 = 2
            r0.<init>(r1)
            r2.evaluateJavaScript(r3, r0)
            return
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void evaluateJavaScript(java.lang.String r4, p308oi.l<? super java.lang.String, kotlin.Unit> r5) {
            r3 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r5, r0)
            Nj.G r0 = r3.mainScope
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2 r1 = new com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public boolean isPageLoaded() {
            r0 = this;
            boolean r0 = r0.isPageLoaded
            return r0
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void release() {
            r2 = this;
            r2.clearListeners()
            android.webkit.WebView r0 = r2.webView
            if (r0 == 0) goto Lc
            java.lang.String r1 = r2.clientName
            r0.removeJavascriptInterface(r1)
        Lc:
            r0 = 0
            r2.webView = r0
            r1 = 0
            r2.isPageLoaded = r1
            Nj.G r2 = r2.mainScope     // Catch: java.lang.Exception -> L18
            Nj.H.d(r2, r0)     // Catch: java.lang.Exception -> L18
            return
        L18:
            r2 = move-exception
            r2.getMessage()
            return
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void removeListener(com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener> r0 = r1.listeners
            monitor-enter(r0)
            java.util.Set<com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener> r1 = r1.listeners     // Catch: java.lang.Throwable -> Lf
            r1.remove(r2)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return
        Lf:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }
}
