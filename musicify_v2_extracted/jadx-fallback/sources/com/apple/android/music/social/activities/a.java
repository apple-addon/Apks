package com.apple.android.music.social.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends android.webkit.WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.activities.SocialWebActivity f50030a;

    /* JADX INFO: renamed from: com.apple.android.music.social.activities.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0604a implements Dh.e<com.apple.android.music.model.BaseResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.activities.a f50031a;

        public C0604a(com.apple.android.music.social.activities.a r1) {
                r0 = this;
                r0.<init>()
                r0.f50031a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.music.model.BaseResponse r3) throws java.lang.Throwable {
                r2 = this;
                com.apple.android.music.model.BaseResponse r3 = (com.apple.android.music.model.BaseResponse) r3
                boolean r3 = r3.isSuccess()
                if (r3 == 0) goto L21
                android.content.Intent r3 = new android.content.Intent
                r3.<init>()
                com.apple.android.music.social.activities.a r2 = r2.f50031a
                com.apple.android.music.social.activities.SocialWebActivity r0 = r2.f50030a
                java.lang.String r0 = r0.f50029W0
                java.lang.String r1 = "intent_key_social_network"
                r3.putExtra(r1, r0)
                r0 = -1
                com.apple.android.music.social.activities.SocialWebActivity r2 = r2.f50030a
                r2.setResult(r0, r3)
                r2.finish()
            L21:
                return
        }
    }

    public a(com.apple.android.music.social.activities.SocialWebActivity r1) {
            r0 = this;
            r0.f50030a = r1
            r0.<init>()
            return
    }

    public final boolean a(android.net.Uri r4) {
            r3 = this;
            java.lang.String r0 = r4.toString()
            com.apple.android.music.social.activities.SocialWebActivity r1 = r3.f50030a
            java.lang.String r2 = r1.f50027U0
            boolean r0 = r0.startsWith(r2)
            if (r0 == 0) goto L64
            int r0 = com.apple.android.music.social.activities.SocialWebActivity.f50024X0
            r4.toString()
            java.lang.String r0 = "error_code"
            java.lang.String r2 = r4.getQueryParameter(r0)
            if (r2 != 0) goto L54
            java.lang.String r4 = r4.toString()
            r1.f50028V0 = r4
            Xa.c r4 = new Xa.c
            r4.<init>()
            java.lang.String r4 = r1.f50028V0
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r4, r0)
            kb.C r0 = new kb.C
            r0.<init>(r4)
            Mh.a r4 = new Mh.a
            r4.<init>(r0)
            com.apple.android.music.social.activities.a$a r0 = new com.apple.android.music.social.activities.a$a
            r0.<init>(r3)
            I.W r3 = new I.W
            r2 = 5
            r3.<init>(r2)
            zh.l r2 = p502yh.a.a()
            Mh.m r4 = r4.i(r2)
            Hh.f r3 = r4.j(r0, r3)
            Ah.a r4 = r1.f41152G0
            r4.c(r3)
            goto L62
        L54:
            android.webkit.CookieManager r3 = android.webkit.CookieManager.getInstance()
            r2 = 0
            r3.removeAllCookies(r2)
            r4.getQueryParameter(r0)
            r1.finish()
        L62:
            r3 = 1
            return r3
        L64:
            r3 = 0
            return r3
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(android.webkit.WebView r1, android.webkit.WebResourceRequest r2, android.webkit.WebResourceError r3) {
            r0 = this;
            super.onReceivedError(r1, r2, r3)
            int r1 = com.apple.android.music.social.activities.SocialWebActivity.f50024X0
            com.apple.android.music.social.activities.SocialWebActivity r0 = r0.f50030a
            r1 = 0
            r0.R0(r1)
            return
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView r2, android.webkit.WebResourceRequest r3) {
            r1 = this;
            android.net.Uri r0 = r3.getUrl()
            boolean r0 = r1.a(r0)
            if (r0 != 0) goto Lf
            boolean r1 = super.shouldOverrideUrlLoading(r2, r3)
            return r1
        Lf:
            r1 = 1
            return r1
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView r2, java.lang.String r3) {
            r1 = this;
            android.net.Uri r0 = android.net.Uri.parse(r3)
            boolean r0 = r1.a(r0)
            if (r0 != 0) goto Lf
            boolean r1 = super.shouldOverrideUrlLoading(r2, r3)
            return r1
        Lf:
            r1 = 1
            return r1
    }
}
