package com.apple.android.music.social.activities;

import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.utils.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SocialWebActivity extends BaseActivity {

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public static final /* synthetic */ int f50024X0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public WebView f50025S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public String f50026T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public String f50027U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public String f50028V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public String f50029W0;

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        if (f1.j(this)) {
            setTheme(R.style.AppTheme_Dialog);
        } else {
            setTheme(R.style.AppTheme);
        }
        super.onCreate(bundle);
        setContentView(R.layout.activity_social_oauth);
        this.f50025S0 = (WebView) findViewById(R.id.oauth_webview);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f50026T0 = extras.getString("url");
            this.f50027U0 = extras.getString("intent_key_social_redirect_url");
            this.f50029W0 = extras.getString("intent_key_social_network");
        }
        this.f50025S0.setWebViewClient(new a(this));
        CookieManager.getInstance().removeAllCookies(null);
        this.f50025S0.loadUrl(this.f50026T0);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final View y0() {
        return findViewById(R.id.container);
    }
}
