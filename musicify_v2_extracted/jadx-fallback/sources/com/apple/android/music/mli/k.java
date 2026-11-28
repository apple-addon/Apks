package com.apple.android.music.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/mli/k;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "", "a", "Ljava/util/List;", "getMliAllowedUrls", "()Ljava/util/List;", "setMliAllowedUrls", "(Ljava/util/List;)V", "mliAllowedUrls", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k extends android.webkit.WebView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f45512c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.List<java.lang.String> f45513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashSet f45514b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.webkit.WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(android.webkit.ConsoleMessage r1) {
                r0 = this;
                java.lang.String r0 = "cm"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = com.apple.android.music.mli.k.f45512c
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
        public final /* synthetic */ com.apple.android.music.mli.k f45515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f45516b;

        public b(com.apple.android.music.mli.k r1, android.content.Context r2) {
                r0 = this;
                r0.f45515a = r1
                r0.f45516b = r2
                r0.<init>()
                return
        }

        public final boolean a(android.net.Uri r8) {
                r7 = this;
                com.apple.android.music.mli.k r0 = r7.f45515a
                int r1 = com.apple.android.music.mli.k.f45512c
                java.lang.String r1 = r8.toString()
                java.lang.String r2 = "toString(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r2 = r8.getHost()
                java.util.List r3 = r0.getMliAllowedUrls()
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
            L1b:
                boolean r4 = r3.hasNext()
                r5 = 1
                if (r4 == 0) goto L47
                java.lang.Object r4 = r3.next()
                java.lang.String r4 = (java.lang.String) r4
                int r6 = com.apple.android.music.mli.k.f45512c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r2)
                if (r4 == 0) goto L1b
                java.util.LinkedHashSet r7 = r0.f45514b
                java.util.Iterator r7 = r7.iterator()
            L36:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto L46
                java.lang.Object r8 = r7.next()
                com.apple.android.music.mli.k$c r8 = (com.apple.android.music.mli.k.c) r8
                r8.A0(r1)
                goto L36
            L46:
                return r5
            L47:
                com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
                r1 = 0
                if (r0 == 0) goto L7f
                if (r2 == 0) goto L62
                java.lang.String r3 = "www."
                boolean r3 = Gj.w.E(r2, r3, r1)
                if (r3 != r5) goto L62
                r3 = 4
                java.lang.String r2 = r2.substring(r3)
                java.lang.String r3 = "substring(...)"
                kotlin.jvm.internal.l.f(r2, r3)
            L62:
                if (r2 == 0) goto L7f
                java.util.List r0 = r0.getMliDomainsToRedirectToBrowser()
                java.lang.Object r0 = p042bi.v.e0(r1, r0)
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L7f
                android.content.Intent r0 = new android.content.Intent
                java.lang.String r1 = "android.intent.action.VIEW"
                r0.<init>(r1, r8)
                android.content.Context r7 = r7.f45516b
                r7.startActivity(r0)
                return r5
            L7f:
                return r1
        }

        @Override // android.webkit.WebViewClient
        public final void onLoadResource(android.webkit.WebView r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r3, r0)
                int r0 = com.apple.android.music.mli.k.f45512c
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
                int r0 = com.apple.android.music.mli.k.f45512c
                com.apple.android.music.mli.k r0 = r5.f45515a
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
                int r0 = com.apple.android.music.mli.k.f45512c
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
                int r0 = com.apple.android.music.mli.k.f45512c
                r4.toString()
                super.onReceivedError(r2, r3, r4)
                return
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpAuthRequest(android.webkit.WebView r3, android.webkit.HttpAuthHandler r4, java.lang.String r5, java.lang.String r6) {
                r2 = this;
                int r3 = com.apple.android.music.mli.k.f45512c
                android.content.Context r2 = r2.f45516b
                android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r2)
                q8.W2 r5 = androidx.databinding.g.f30585b
                r6 = 0
                r0 = 0
                r1 = 2131559493(0x7f0d0445, float:1.8744332E38)
                androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r1, r6, r0, r5)
                q8.ca r3 = (p338q8.AbstractC5843ca) r3
                androidx.appcompat.app.d$a r5 = new androidx.appcompat.app.d$a
                r5.<init>(r2)
                android.view.View r6 = r3.f30564d
                r5.setView(r6)
                r6 = 2132017390(0x7f1400ee, float:1.9673057E38)
                java.lang.String r6 = r2.getString(r6)
                com.apple.android.music.mli.l r0 = new com.apple.android.music.mli.l
                r0.<init>(r3, r4)
                r5.c(r6, r0)
                r3 = 2132017813(0x7f140295, float:1.9673915E38)
                java.lang.String r2 = r2.getString(r3)
                com.apple.android.music.mli.m r3 = new com.apple.android.music.mli.m
                r3.<init>()
                r5.b(r2, r3)
                r5.d()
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
                com.apple.android.music.mli.k r1 = r4.f45515a
                java.lang.String r2 = r1.getUrl()
                java.lang.String r2 = java.lang.String.valueOf(r2)
                r3 = 0
                boolean r0 = Gj.A.F(r0, r2, r3)
                if (r0 == 0) goto L43
                java.util.LinkedHashSet r0 = r1.f45514b
                java.util.Iterator r0 = r0.iterator()
            L33:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L43
                java.lang.Object r1 = r0.next()
                com.apple.android.music.mli.k$c r1 = (com.apple.android.music.mli.k.c) r1
                r1.b()
                goto L33
            L43:
                int r0 = com.apple.android.music.mli.k.f45512c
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
                com.apple.android.music.mli.k r0 = r2.f45515a
                java.util.LinkedHashSet r0 = r0.f45514b
                java.util.Iterator r0 = r0.iterator()
            L17:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L27
                java.lang.Object r1 = r0.next()
                com.apple.android.music.mli.k$c r1 = (com.apple.android.music.mli.k.c) r1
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
        void A0(java.lang.String r1);

        void b();
    }

    public k(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>(r4)
            bi.x r0 = p042bi.x.f36258a
            r3.f45513a = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r3.f45514b = r0
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131099698(0x7f060032, float:1.7811757E38)
            r2 = 0
            int r0 = r0.getColor(r1, r2)
            r3.setBackgroundColor(r0)
            com.apple.android.music.mli.k$a r0 = new com.apple.android.music.mli.k$a
            r0.<init>()
            r3.setWebChromeClient(r0)
            com.apple.android.music.mli.k$b r0 = new com.apple.android.music.mli.k$b
            r0.<init>(r3, r4)
            r3.setWebViewClient(r0)
            android.webkit.WebSettings r4 = r3.getSettings()
            java.lang.String r0 = "getSettings(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            r0 = 1
            r4.setJavaScriptEnabled(r0)
            r4.setDomStorageEnabled(r0)
            Oc.c.h()
            java.lang.String r1 = p243lb.a.j()
            r4.setUserAgentString(r1)
            r4.getUserAgentString()
            r1 = 2
            r4.setMixedContentMode(r1)
            r3.setFocusableInTouchMode(r0)
            r3.setFocusable(r0)
            return
    }

    public final java.util.List<java.lang.String> getMliAllowedUrls() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.f45513a
            return r0
    }

    public final void setMliAllowedUrls(java.util.List<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f45513a = r2
            return
    }
}
