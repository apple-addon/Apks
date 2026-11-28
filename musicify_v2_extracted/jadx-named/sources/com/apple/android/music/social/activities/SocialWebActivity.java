package com.apple.android.music.social.activities;

import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.utils.C15557f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SocialWebActivity extends BaseActivity {

    /* JADX INFO: renamed from: X0 */
    public static final /* synthetic */ int f51395X0 = 0;

    /* JADX INFO: renamed from: S0 */
    public WebView f51396S0;

    /* JADX INFO: renamed from: T0 */
    public String f51397T0;

    /* JADX INFO: renamed from: U0 */
    public String f51398U0;

    /* JADX INFO: renamed from: V0 */
    public String f51399V0;

    /* JADX INFO: renamed from: W0 */
    public String f51400W0;

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        if (C15557f1.m19406j(this)) {
            setTheme(R.style.AppTheme_Dialog);
        } else {
            setTheme(R.style.AppTheme);
        }
        super.onCreate(bundle);
        setContentView(R.layout.activity_social_oauth);
        this.f51396S0 = (WebView) findViewById(R.id.oauth_webview);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f51397T0 = extras.getString("url");
            this.f51398U0 = extras.getString("intent_key_social_redirect_url");
            this.f51400W0 = extras.getString("intent_key_social_network");
        }
        this.f51396S0.setWebViewClient(new C15116a(this));
        CookieManager.getInstance().removeAllCookies(null);
        this.f51396S0.loadUrl(this.f51397T0);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: y0 */
    public final View mo15807y0() {
        return findViewById(R.id.container);
    }
}
