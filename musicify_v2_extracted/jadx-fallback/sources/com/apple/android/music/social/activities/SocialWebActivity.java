package com.apple.android.music.social.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SocialWebActivity extends com.apple.android.music.common.activity.BaseActivity {

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public static final /* synthetic */ int f50024X0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public android.webkit.WebView f50025S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public java.lang.String f50026T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public java.lang.String f50027U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public java.lang.String f50028V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public java.lang.String f50029W0;

    public SocialWebActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            boolean r0 = com.apple.android.music.utils.f1.j(r1)
            if (r0 == 0) goto Ld
            r0 = 2132082715(0x7f15001b, float:1.9805552E38)
            r1.setTheme(r0)
            goto L13
        Ld:
            r0 = 2132082706(0x7f150012, float:1.9805534E38)
            r1.setTheme(r0)
        L13:
            super.onCreate(r2)
            r2 = 2131558475(0x7f0d004b, float:1.8742267E38)
            r1.setContentView(r2)
            r2 = 2131363931(0x7f0a085b, float:1.8347685E38)
            android.view.View r2 = r1.findViewById(r2)
            android.webkit.WebView r2 = (android.webkit.WebView) r2
            r1.f50025S0 = r2
            android.content.Intent r2 = r1.getIntent()
            android.os.Bundle r2 = r2.getExtras()
            if (r2 == 0) goto L49
            java.lang.String r0 = "url"
            java.lang.String r0 = r2.getString(r0)
            r1.f50026T0 = r0
            java.lang.String r0 = "intent_key_social_redirect_url"
            java.lang.String r0 = r2.getString(r0)
            r1.f50027U0 = r0
            java.lang.String r0 = "intent_key_social_network"
            java.lang.String r2 = r2.getString(r0)
            r1.f50029W0 = r2
        L49:
            android.webkit.WebView r2 = r1.f50025S0
            com.apple.android.music.social.activities.a r0 = new com.apple.android.music.social.activities.a
            r0.<init>(r1)
            r2.setWebViewClient(r0)
            android.webkit.CookieManager r2 = android.webkit.CookieManager.getInstance()
            r0 = 0
            r2.removeAllCookies(r0)
            android.webkit.WebView r2 = r1.f50025S0
            java.lang.String r1 = r1.f50026T0
            r2.loadUrl(r1)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final android.view.View y0() {
            r1 = this;
            r0 = 2131362473(0x7f0a02a9, float:1.8344728E38)
            android.view.View r1 = r1.findViewById(r0)
            return r1
    }
}
