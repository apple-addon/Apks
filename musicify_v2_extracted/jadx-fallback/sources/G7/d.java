package G7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends android.webkit.WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G7.e f5078a;

    public d(G7.e r1) {
            r0 = this;
            r0.f5078a = r1
            r0.<init>()
            return
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(android.webkit.WebView r3, java.lang.String r4) {
            r2 = this;
            G7.e r0 = r2.f5078a
            java.lang.String r1 = r0.f5079a
            super.onLoadResource(r3, r4)
            android.webkit.WebViewClient r2 = r0.f5081c
            if (r2 == 0) goto Le
            r2.onLoadResource(r3, r4)
        Le:
            return
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(android.webkit.WebView r5, java.lang.String r6) {
            r4 = this;
            G7.e r0 = r4.f5078a
            java.lang.String r1 = r0.f5079a
            r0.getOriginalUrl()
            android.webkit.WebBackForwardList r1 = r0.copyBackForwardList()
            r1.getSize()
            r2 = 0
        Lf:
            int r3 = r1.getSize()
            if (r2 >= r3) goto L28
            android.webkit.WebHistoryItem r3 = r1.getItemAtIndex(r2)
            r3.getOriginalUrl()
            r3.getUrl()
            r0.getOriginalUrl()
            r0.getUrl()
            int r2 = r2 + 1
            goto Lf
        L28:
            super.onPageFinished(r5, r6)
            java.lang.String r4 = r0.f5079a
            java.lang.String r4 = "javascript:iTunes.processXML(typeof(document.getElementsByTagName('plist')).length == 0 ? '' : '<plist>' + document.getElementsByTagName('plist')[0].innerHTML + '</plist>');"
            r1 = 0
            r0.evaluateJavascript(r4, r1)
            android.webkit.WebViewClient r4 = r0.f5081c
            if (r4 == 0) goto L3a
            r4.onPageFinished(r5, r6)
        L3a:
            return
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(android.webkit.WebView r3, java.lang.String r4, android.graphics.Bitmap r5) {
            r2 = this;
            G7.e r0 = r2.f5078a
            java.lang.String r1 = r0.f5079a
            r0.getOriginalUrl()
            super.onPageStarted(r3, r4, r5)
            android.webkit.WebViewClient r2 = r0.f5081c
            if (r2 == 0) goto L11
            r2.onPageStarted(r3, r4, r5)
        L11:
            android.webkit.WebBackForwardList r2 = r0.copyBackForwardList()
            android.webkit.WebHistoryItem r3 = r2.getCurrentItem()
            java.util.Objects.toString(r3)
            if (r3 != 0) goto L1f
            goto L22
        L1f:
            r3.getOriginalUrl()
        L22:
            if (r3 == 0) goto Leb
            java.lang.String r4 = r3.getOriginalUrl()
            java.lang.String r5 = "http"
            boolean r4 = r4.startsWith(r5)
            if (r4 == 0) goto Leb
            r3.getOriginalUrl()
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r2 = r0.f5082d
            if (r2 != 0) goto L52
            java.util.Stack r2 = new java.util.Stack
            r2.<init>()
            r0.f5082d = r2
            android.util.Pair r4 = new android.util.Pair
            java.lang.String r3 = r3.getOriginalUrl()
            int r5 = r0.f5083e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.<init>(r3, r5)
            r2.add(r4)
            goto Le7
        L52:
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L6d
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r2 = r0.f5082d
            android.util.Pair r4 = new android.util.Pair
            java.lang.String r3 = r3.getOriginalUrl()
            int r5 = r0.f5083e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.<init>(r3, r5)
            r2.add(r4)
            return
        L6d:
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r2 = r0.f5082d
            java.lang.Object r2 = r2.peek()
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.first
            java.lang.String r2 = (java.lang.String) r2
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r2 = r0.f5082d
            java.lang.Object r2 = r2.peek()
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.second
            java.util.Objects.toString(r2)
            r3.getOriginalUrl()
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r2 = r0.f5082d
            java.lang.Object r2 = r2.peek()
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.first
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r4 = r3.getOriginalUrl()
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto Ld0
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r2 = r0.f5082d
            java.lang.Object r2 = r2.pop()
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r4 = r2.first
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r2.second
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.intValue()
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r4 = r0.f5082d
            android.util.Pair r5 = new android.util.Pair
            java.lang.String r3 = r3.getOriginalUrl()
            java.lang.Object r2 = r2.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            int r1 = r0.f5083e
            int r2 = r2 + r1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.<init>(r3, r2)
            r4.add(r5)
            goto Le7
        Ld0:
            r3.getOriginalUrl()
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r2 = r0.f5082d
            android.util.Pair r4 = new android.util.Pair
            java.lang.String r3 = r3.getOriginalUrl()
            int r5 = r0.f5083e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.<init>(r3, r5)
            r2.add(r4)
        Le7:
            r2 = 0
            r0.f5083e = r2
            return
        Leb:
            r2.getCurrentIndex()
            return
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(android.webkit.WebView r2, android.webkit.WebResourceRequest r3, android.webkit.WebResourceError r4) {
            r1 = this;
            super.onReceivedError(r2, r3, r4)
            G7.e r1 = r1.f5078a
            java.lang.String r0 = r1.f5079a
            r4.toString()
            android.webkit.WebViewClient r1 = r1.f5081c
            if (r1 == 0) goto L11
            r1.onReceivedError(r2, r3, r4)
        L11:
            return
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(android.webkit.WebView r2, android.webkit.WebResourceRequest r3, android.webkit.WebResourceResponse r4) {
            r1 = this;
            super.onReceivedHttpError(r2, r3, r4)
            G7.e r1 = r1.f5078a
            java.lang.String r0 = r1.f5079a
            r4.getStatusCode()
            android.webkit.WebViewClient r1 = r1.f5081c
            if (r1 == 0) goto L11
            r1.onReceivedHttpError(r2, r3, r4)
        L11:
            return
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(android.webkit.WebView r1, android.webkit.SslErrorHandler r2, android.net.http.SslError r3) {
            r0 = this;
            super.onReceivedSslError(r1, r2, r3)
            G7.e r0 = r0.f5078a
            android.webkit.WebViewClient r0 = r0.f5081c
            if (r0 == 0) goto Lc
            r0.onReceivedSslError(r1, r2, r3)
        Lc:
            return
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView r3, android.webkit.WebResourceRequest r4) {
            r2 = this;
            G7.e r0 = r2.f5078a
            int r1 = r0.f5083e
            int r1 = r1 + 1
            r0.f5083e = r1
            android.net.Uri r1 = r4.getUrl()
            java.util.Objects.toString(r1)
            android.webkit.WebViewClient r0 = r0.f5081c
            if (r0 == 0) goto L18
            boolean r2 = r0.shouldOverrideUrlLoading(r3, r4)
            return r2
        L18:
            boolean r2 = super.shouldOverrideUrlLoading(r3, r4)
            return r2
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView r3, java.lang.String r4) {
            r2 = this;
            G7.e r0 = r2.f5078a
            int r1 = r0.f5083e
            int r1 = r1 + 1
            r0.f5083e = r1
            android.webkit.WebViewClient r0 = r0.f5081c
            if (r0 == 0) goto L11
            boolean r2 = r0.shouldOverrideUrlLoading(r3, r4)
            return r2
        L11:
            boolean r2 = super.shouldOverrideUrlLoading(r3, r4)
            return r2
    }
}
