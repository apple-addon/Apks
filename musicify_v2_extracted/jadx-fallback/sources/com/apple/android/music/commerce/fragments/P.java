package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P extends android.webkit.WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40115a;

    public P(com.apple.android.music.commerce.fragments.StorePageFragment r1) {
            r0 = this;
            r0.f40115a = r1
            r0.<init>()
            return
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(android.webkit.WebView r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r4 = "url"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.commerce.fragments.StorePageFragment r3 = r3.f40115a
            com.apple.android.music.commerce.WebViewModel r4 = r3.A1()
            G7.e r5 = r3.f40137c
            if (r5 == 0) goto L1a
            java.lang.String r5 = r5.getUrl()
            if (r5 != 0) goto L1c
        L1a:
            java.lang.String r5 = ""
        L1c:
            r4.setCurrentlyLoadedUrl(r5)
            r4 = 0
            r3.showLoader(r4)
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            boolean r5 = r5.shouldUpdateButtonsOnPageFinished()
            r0 = 1
            if (r5 != r0) goto L104
            android.os.Handler r5 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r5.<init>(r1)
            com.apple.android.music.commerce.fragments.L r1 = new com.apple.android.music.commerce.fragments.L
            r2 = 0
            r1.<init>(r3, r2)
            r5.post(r1)
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            r5.updateButtonsOnPageFinished(r4)
            java.lang.String r5 = r3.l
            com.apple.android.music.commerce.WebViewModel r1 = r3.A1()
            r1.getUrl()
            r3.toString()
            if (r5 == 0) goto L60
            int r1 = r5.length()
            if (r1 != 0) goto L5c
            goto L60
        L5c:
            r3.B1(r5)
            return
        L60:
            androidx.fragment.app.t r5 = r3.getActivity()
            java.util.Objects.toString(r5)
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            boolean r5 = r5.isSubscriptionWasSuccess()
            java.lang.String r1 = "');"
            if (r5 == 0) goto La2
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r5 = r5.getSubscriptionStatus()
            java.util.Objects.toString(r5)
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r5 = r5.getSubscriptionStatus()
            java.lang.String r5 = com.apple.android.music.commerce.jsinterface.ITunes.getSubscriptionResponseWrapped(r5)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "javascript:Android.subscriptionStatusChange( '"
            r0.<init>(r2)
            r0.append(r5)
            r0.append(r1)
            java.lang.String r5 = r0.toString()
            r3.M1(r5)
            r3.showLoader(r4)
            return
        La2:
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            boolean r5 = r5.isCarrierLinked()
            if (r5 == 0) goto L101
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            boolean r5 = r5.isCarrierDoubled()
            if (r5 != 0) goto L101
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            boolean r5 = r5.isCarrierDoubledExternal()
            if (r5 != 0) goto L101
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            com.apple.android.music.utils.y$c r5 = r5.getCarrierStatus()
            if (r5 == 0) goto Lfd
            com.apple.android.music.common.views.Loader r4 = r3.f40139e
            if (r4 == 0) goto Ld2
            r5 = -1
            r4.setBackgroundColor(r5)
        Ld2:
            r3.showLoader(r0)
            com.apple.android.music.commerce.WebViewModel r4 = r3.A1()
            com.apple.android.music.utils.y$c r4 = r4.getCarrierStatus()
            java.util.Objects.toString(r4)
            com.apple.android.music.commerce.WebViewModel r4 = r3.A1()
            com.apple.android.music.utils.y$c r4 = r4.getCarrierStatus()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "javascript:Android.carrierStatusChange( '"
            r5.<init>(r0)
            r5.append(r4)
            r5.append(r1)
            java.lang.String r4 = r5.toString()
            r3.M1(r4)
            return
        Lfd:
            r3.showLoader(r4)
            return
        L101:
            r3.showLoader(r4)
        L104:
            return
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(android.webkit.WebView r1, java.lang.String r2, android.graphics.Bitmap r3) {
            r0 = this;
            java.lang.String r3 = "view"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r1 = "url"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 0
            com.apple.android.music.commerce.fragments.StorePageFragment r0 = r0.f40115a
            r0.showLoader(r1)
            com.apple.android.music.common.views.Loader r1 = r0.f40139e
            if (r1 == 0) goto L26
            androidx.fragment.app.t r0 = r0.requireActivity()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131099712(0x7f060040, float:1.7811785E38)
            int r0 = r0.getColor(r2)
            r1.setBackgroundColor(r0)
        L26:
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
            super.onReceivedError(r2, r3, r4)
            r4.toString()
            com.apple.android.music.commerce.fragments.StorePageFragment r1 = r1.f40115a
            r2 = 0
            r1.showLoader(r2)
            return
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(android.webkit.WebView r2, android.webkit.WebResourceRequest r3, android.webkit.WebResourceResponse r4) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "errorResponse"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onReceivedHttpError(r2, r3, r4)
            r4.getStatusCode()
            com.apple.android.music.commerce.fragments.StorePageFragment r1 = r1.f40115a
            r2 = 0
            r1.showLoader(r2)
            return
    }
}
