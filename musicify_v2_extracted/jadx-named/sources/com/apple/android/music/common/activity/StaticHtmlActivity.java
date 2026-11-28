package com.apple.android.music.common.activity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.Toolbar;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15568j0;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import lb.C20306a;
import p306Oc.C4446c;
import p722k.AbstractC19606a;
import p722k.C19627v;
import p722k.C19630y;
import p722k.LayoutInflaterFactory2C19613h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticHtmlActivity extends StoreBaseActivity {

    /* JADX INFO: renamed from: o0 */
    public final String f42478o0;

    /* JADX INFO: renamed from: p0 */
    public AbstractC19606a f42479p0;

    /* JADX INFO: renamed from: q0 */
    public WebView f42480q0;

    /* JADX INFO: renamed from: r0 */
    public String f42481r0;

    /* JADX INFO: renamed from: s0 */
    public Boolean f42482s0;

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.StaticHtmlActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C11785a extends WebViewClient {
        public C11785a() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            Boolean bool = Boolean.TRUE;
            StaticHtmlActivity staticHtmlActivity = StaticHtmlActivity.this;
            staticHtmlActivity.f42482s0 = bool;
            if (staticHtmlActivity.f42481r0.equals("detail_page_feedback")) {
                staticHtmlActivity.f42480q0.loadUrl("javascript:" + C15568j0.m19459a());
            }
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return false;
        }
    }

    public StaticHtmlActivity() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f42478o0 = AppleMusicApplication.C10541a.m15193a().getResources().getString(R.string.feedback_link_music);
        this.f42482s0 = Boolean.FALSE;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        if (C15557f1.m19406j(this)) {
            setTheme(R.style.AppTheme_Dialog);
        } else {
            setTheme(R.style.AppTheme);
        }
        super.onCreate(bundle);
        setContentView(R.layout.settings_statictext_layout);
        WebView webView = (WebView) findViewById(R.id.settings_static_wv);
        this.f42480q0 = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        WebSettings settings = this.f42480q0.getSettings();
        C4446c.m6770h();
        settings.setUserAgentString(C20306a.m26775j());
        this.f42480q0.setWebViewClient(new C11785a());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f42481r0 = extras.getString(getString(R.string.INTENT_KEY_SETTINGS_DETAILPAGE_TYPE));
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        if (this.f42481r0.equals("detail_page_feedback")) {
            getMenuInflater().inflate(R.menu.menu_feedback_submit, menu);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
            return false;
        }
        if (menuItem.getItemId() != R.id.open_in_browser) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(this.f42478o0));
        startActivity(intent);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStart() {
        byte b10 = 1;
        super.onStart();
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_actionbar);
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = (LayoutInflaterFactory2C19613h) m26101O();
        Object obj = layoutInflaterFactory2C19613h.f63198k;
        if (obj instanceof Activity) {
            layoutInflaterFactory2C19613h.m26133G();
            AbstractC19606a abstractC19606a = layoutInflaterFactory2C19613h.f63178L;
            if (abstractC19606a instanceof C19630y) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            layoutInflaterFactory2C19613h.f63179M = null;
            if (abstractC19606a != null) {
                abstractC19606a.mo26078h();
            }
            layoutInflaterFactory2C19613h.f63178L = null;
            if (toolbar != null) {
                C19627v c19627v = new C19627v(toolbar, obj != null ? ((Activity) obj).getTitle() : layoutInflaterFactory2C19613h.f63180Q, layoutInflaterFactory2C19613h.f63215y);
                layoutInflaterFactory2C19613h.f63178L = c19627v;
                layoutInflaterFactory2C19613h.f63215y.f63224b = c19627v.f63275c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                layoutInflaterFactory2C19613h.f63215y.f63224b = null;
            }
            layoutInflaterFactory2C19613h.mo26111h();
        }
        AbstractC19606a abstractC19606aM26102P = m26102P();
        this.f42479p0 = abstractC19606aM26102P;
        abstractC19606aM26102P.mo26085o(true);
        this.f42479p0.mo26083m(true);
        this.f42479p0.mo26086p();
        if (this.f42482s0.booleanValue()) {
            return;
        }
        String str = this.f42481r0;
        str.getClass();
        switch (str.hashCode()) {
            case -1923983402:
                b10 = !str.equals("detail_page_tos") ? (byte) -1 : (byte) 0;
                break;
            case -1689892090:
                if (!str.equals("detail_page_privacy")) {
                    b10 = -1;
                }
                break;
            case -1512980089:
                b10 = !str.equals("transferChildLearnMoreURL") ? (byte) -1 : (byte) 2;
                break;
            case -1451077878:
                b10 = !str.equals("detail_page_acknowledgments") ? (byte) -1 : (byte) 3;
                break;
            case -1153695622:
                b10 = !str.equals("familyLearnMoreURL") ? (byte) -1 : (byte) 4;
                break;
            case 120959943:
                b10 = !str.equals("detail_page_feedback") ? (byte) -1 : (byte) 5;
                break;
            case 562426738:
                b10 = !str.equals("cancel_sub_info") ? (byte) -1 : (byte) 6;
                break;
            case 1023927609:
                b10 = !str.equals("detail_page_privacy_apple_id") ? (byte) -1 : (byte) 7;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                m15998t0(getString(R.string.terms_and_conditions_title));
                String str2 = "tcs_applemusic_" + Locale.getDefault().getLanguage() + "_" + Locale.getDefault().getCountry() + ".html";
                String str3 = "tcs_applemusic_" + Locale.getDefault().getLanguage() + ".html";
                String str4 = "file:///android_asset/tcs_applemusic_" + Locale.ENGLISH + ".html";
                try {
                    List listAsList = Arrays.asList(getAssets().list(""));
                    try {
                        if (listAsList.contains(str2)) {
                            String str5 = "file:///android_asset/" + str2;
                            WebView webView = this.f42480q0;
                            webView.loadUrl(str5);
                            this = webView;
                        } else if (listAsList.contains(str3)) {
                            String str6 = "file:///android_asset/" + str3;
                            WebView webView2 = this.f42480q0;
                            webView2.loadUrl(str6);
                            this = webView2;
                        } else {
                            WebView webView3 = this.f42480q0;
                            webView3.loadUrl(str4);
                            this = webView3;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (IOException e10) {
                    try {
                        this.f42480q0.loadUrl(str4);
                        break;
                    } catch (Exception unused2) {
                    }
                    e10.printStackTrace();
                    return;
                }
            case 1:
                m15998t0(getString(R.string.music_and_privacy_title));
                this.f42480q0.loadUrl(getString(R.string.privacy_link_music));
                return;
            case 2:
            case 4:
                m15998t0(getString(R.string.family_setup_learn_more));
                this.f42480q0.loadUrl(getIntent().getExtras().getString("key_webview_url"));
                return;
            case 3:
                m15998t0(getString(R.string.acknowledgements));
                this.f42480q0.loadUrl("file:///android_asset/acknowledgements.html");
                return;
            case 5:
                m15998t0(getString(R.string.feedback_cta));
                this.f42480q0.loadUrl(this.f42478o0);
                return;
            case 6:
                m15998t0(getString(R.string.family_setup_learn_more));
                this.f42480q0.loadUrl(getString(R.string.cancelsub_learnmore));
                return;
            case 7:
                m15998t0(getString(R.string.music_and_privacy_title));
                this.f42480q0.loadUrl(getString(R.string.privacy_link_appleid));
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m15998t0(String str) {
        this.f42479p0.mo26085o(false);
        this.f42479p0.mo26092v();
        ((CustomTextView) ((Toolbar) findViewById(R.id.toolbar_actionbar)).findViewById(R.id.main_title)).setText(str);
    }
}
