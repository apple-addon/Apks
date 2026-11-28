package com.apple.android.music.replay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000e\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/replay/a;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "", "a", "Ljava/util/List;", "getReplayAllowedDomains", "()Ljava/util/List;", "replayAllowedDomains", "Lcom/apple/android/music/replay/a$d;", "c", "Lcom/apple/android/music/replay/a$d;", "getOnScrollChangedCallback", "()Lcom/apple/android/music/replay/a$d;", "setOnScrollChangedCallback", "(Lcom/apple/android/music/replay/a$d;)V", "onScrollChangedCallback", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@android.annotation.SuppressLint({"SetJavaScriptEnabled"})
public final class a extends android.webkit.WebView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f48380d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<java.lang.String> f48381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashSet f48382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.replay.a.d f48383c;

    /* JADX INFO: renamed from: com.apple.android.music.replay.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0562a extends android.webkit.WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(android.webkit.ConsoleMessage r1) {
                r0 = this;
                java.lang.String r0 = "cm"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = com.apple.android.music.replay.a.f48380d
                r1.message()
                r1.lineNumber()
                r1.sourceId()
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends android.webkit.WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.a f48384a;

        public b(com.apple.android.music.replay.a r1) {
                r0 = this;
                r0.f48384a = r1
                r0.<init>()
                return
        }

        public final boolean a(android.net.Uri r3) {
                r2 = this;
                int r0 = com.apple.android.music.replay.a.f48380d
                java.util.Objects.toString(r3)
                java.lang.String r3 = r3.getHost()
                com.apple.android.music.replay.a r2 = r2.f48384a
                java.util.List r2 = r2.getReplayAllowedDomains()
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L15:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L2b
                java.lang.Object r0 = r2.next()
                java.lang.String r0 = (java.lang.String) r0
                int r1 = com.apple.android.music.replay.a.f48380d
                boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
                if (r0 == 0) goto L15
                r2 = 0
                return r2
            L2b:
                r2 = 1
                return r2
        }

        @Override // android.webkit.WebViewClient
        public final void onLoadResource(android.webkit.WebView r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r3, r0)
                int r0 = com.apple.android.music.replay.a.f48380d
                super.onLoadResource(r2, r3)
                return
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(android.webkit.WebView r6, java.lang.String r7) {
                r5 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r7, r0)
                int r0 = com.apple.android.music.replay.a.f48380d
                com.apple.android.music.replay.a r0 = r5.f48384a
                r0.getOriginalUrl()
                android.webkit.WebBackForwardList r1 = r0.copyBackForwardList()
                java.lang.String r2 = "copyBackForwardList(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                r1.getSize()
                int r2 = r1.getSize()
                r3 = 0
            L22:
                if (r3 >= r2) goto L37
                android.webkit.WebHistoryItem r4 = r1.getItemAtIndex(r3)
                r4.getOriginalUrl()
                r4.getUrl()
                r0.getOriginalUrl()
                r0.getUrl()
                int r3 = r3 + 1
                goto L22
            L37:
                super.onPageFinished(r6, r7)
                return
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(android.webkit.WebView r2, java.lang.String r3, android.graphics.Bitmap r4) {
                r1 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r3, r0)
                int r0 = com.apple.android.music.replay.a.f48380d
                super.onPageStarted(r2, r3, r4)
                return
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(android.webkit.WebView r2, android.webkit.WebResourceRequest r3, android.webkit.WebResourceError r4) {
                r1 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "request"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "error"
                kotlin.jvm.internal.l.g(r4, r0)
                int r0 = com.apple.android.music.replay.a.f48380d
                r4.toString()
                super.onReceivedError(r2, r3, r4)
                return
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpError(android.webkit.WebView r5, android.webkit.WebResourceRequest r6, android.webkit.WebResourceResponse r7) {
                r4 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "request"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "errorResponse"
                kotlin.jvm.internal.l.g(r7, r0)
                android.net.Uri r0 = r6.getUrl()
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "toString(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                com.apple.android.music.replay.a r1 = r4.f48384a
                java.lang.String r2 = r1.getUrl()
                java.lang.String r2 = java.lang.String.valueOf(r2)
                r3 = 0
                boolean r0 = Gj.A.F(r0, r2, r3)
                if (r0 == 0) goto L43
                java.util.LinkedHashSet r0 = r1.f48382b
                java.util.Iterator r0 = r0.iterator()
            L33:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L43
                java.lang.Object r1 = r0.next()
                com.apple.android.music.replay.a$c r1 = (com.apple.android.music.replay.a.c) r1
                r1.b()
                goto L33
            L43:
                int r0 = com.apple.android.music.replay.a.f48380d
                r7.getStatusCode()
                super.onReceivedHttpError(r5, r6, r7)
                return
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(android.webkit.WebView r3, android.webkit.SslErrorHandler r4, android.net.http.SslError r5) {
                r2 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "handler"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "error"
                kotlin.jvm.internal.l.g(r5, r0)
                com.apple.android.music.replay.a r0 = r2.f48384a
                java.util.LinkedHashSet r0 = r0.f48382b
                java.util.Iterator r0 = r0.iterator()
            L17:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L27
                java.lang.Object r1 = r0.next()
                com.apple.android.music.replay.a$c r1 = (com.apple.android.music.replay.a.c) r1
                r1.b()
                goto L17
            L27:
                super.onReceivedSslError(r3, r4, r5)
                return
        }

        @Override // android.webkit.WebViewClient
        @android.annotation.TargetApi(24)
        public final boolean shouldOverrideUrlLoading(android.webkit.WebView r1, android.webkit.WebResourceRequest r2) {
                r0 = this;
                java.lang.String r1 = "request"
                kotlin.jvm.internal.l.g(r2, r1)
                android.net.Uri r1 = r2.getUrl()
                kotlin.jvm.internal.l.d(r1)
                boolean r0 = r0.a(r1)
                return r0
        }

        @Override // android.webkit.WebViewClient
        @p020ai.InterfaceC2824d
        public final boolean shouldOverrideUrlLoading(android.webkit.WebView r1, java.lang.String r2) {
                r0 = this;
                android.net.Uri r1 = android.net.Uri.parse(r2)
                kotlin.jvm.internal.l.d(r1)
                boolean r0 = r0.a(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a(int r1);
    }

    public a(android.content.Context r3) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            java.lang.String r3 = "beta-replay.music.apple.com"
            java.lang.String r0 = "music.apple.com"
            java.lang.String r1 = "replay.music.apple.com"
            java.lang.String[] r3 = new java.lang.String[]{r0, r1, r3}
            java.util.List r3 = p042bi.o.t(r3)
            r2.f48381a = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.f48382b = r3
            android.content.res.Resources r3 = r2.getResources()
            r0 = 2131099698(0x7f060032, float:1.7811757E38)
            r1 = 0
            int r3 = r3.getColor(r0, r1)
            r2.setBackgroundColor(r3)
            com.apple.android.music.replay.a$a r3 = new com.apple.android.music.replay.a$a
            r3.<init>()
            r2.setWebChromeClient(r3)
            com.apple.android.music.replay.a$b r3 = new com.apple.android.music.replay.a$b
            r3.<init>(r2)
            r2.setWebViewClient(r3)
            android.webkit.WebSettings r3 = r2.getSettings()
            java.lang.String r0 = "getSettings(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            r0 = 1
            r3.setJavaScriptEnabled(r0)
            r3.setDomStorageEnabled(r0)
            r3.setCacheMode(r0)
            Oc.c.h()
            java.lang.String r1 = p243lb.a.j()
            r3.setUserAgentString(r1)
            r3.getUserAgentString()
            r1 = 2
            r3.setMixedContentMode(r1)
            r1 = 100
            r3.setTextZoom(r1)
            r2.setFocusableInTouchMode(r0)
            r2.setFocusable(r0)
            return
    }

    public final com.apple.android.music.replay.a.d getOnScrollChangedCallback() {
            r0 = this;
            com.apple.android.music.replay.a$d r0 = r0.f48383c
            return r0
    }

    public final java.util.List<java.lang.String> getReplayAllowedDomains() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.f48381a
            return r0
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onScrollChanged(r1, r2, r3, r4)
            com.apple.android.music.replay.a$d r0 = r0.f48383c
            if (r0 == 0) goto La
            r0.a(r2)
        La:
            return
    }

    public final void setOnScrollChangedCallback(com.apple.android.music.replay.a.d r1) {
            r0 = this;
            r0.f48383c = r1
            return
    }
}
