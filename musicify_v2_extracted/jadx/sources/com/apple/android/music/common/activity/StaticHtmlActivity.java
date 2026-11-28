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
import com.apple.android.music.utils.C4156j0;
import com.apple.android.music.utils.f1;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticHtmlActivity extends StoreBaseActivity {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final String f41286o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public p212k.a f41287p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public WebView f41288q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public String f41289r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Boolean f41290s0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            Boolean bool = Boolean.TRUE;
            StaticHtmlActivity staticHtmlActivity = StaticHtmlActivity.this;
            staticHtmlActivity.f41290s0 = bool;
            if (staticHtmlActivity.f41289r0.equals("detail_page_feedback")) {
                staticHtmlActivity.f41288q0.loadUrl("javascript:" + C4156j0.a());
            }
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return false;
        }
    }

    public StaticHtmlActivity() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.f41286o0 = AppleMusicApplication.a.a().getResources().getString(R.string.feedback_link_music);
        this.f41290s0 = Boolean.FALSE;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        if (f1.j(this)) {
            setTheme(R.style.AppTheme_Dialog);
        } else {
            setTheme(R.style.AppTheme);
        }
        super.onCreate(bundle);
        setContentView(R.layout.settings_statictext_layout);
        WebView webView = (WebView) findViewById(R.id.settings_static_wv);
        this.f41288q0 = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        WebSettings settings = this.f41288q0.getSettings();
        Oc.c.h();
        settings.setUserAgentString(p243lb.a.j());
        this.f41288q0.setWebViewClient(new a());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f41289r0 = extras.getString(getString(R.string.INTENT_KEY_SETTINGS_DETAILPAGE_TYPE));
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        if (this.f41289r0.equals("detail_page_feedback")) {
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
        intent.setData(Uri.parse(this.f41286o0));
        startActivity(intent);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
        byte b10 = 1;
        super.onStart();
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_actionbar);
        p212k.h hVar = (p212k.h) O();
        Object obj = hVar.f61600k;
        if (obj instanceof Activity) {
            hVar.G();
            p212k.a aVar = hVar.f61580L;
            if (aVar instanceof p212k.y) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            hVar.f61581M = null;
            if (aVar != null) {
                aVar.h();
            }
            hVar.f61580L = null;
            if (toolbar != null) {
                p212k.v vVar = new p212k.v(toolbar, obj != null ? ((Activity) obj).getTitle() : hVar.f61582Q, hVar.f61616y);
                hVar.f61580L = vVar;
                hVar.f61616y.f61625b = vVar.f61675c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                hVar.f61616y.f61625b = null;
            }
            hVar.h();
        }
        p212k.a aVarP = P();
        this.f41287p0 = aVarP;
        aVarP.o(true);
        this.f41287p0.m(true);
        this.f41287p0.p();
        if (this.f41290s0.booleanValue()) {
            return;
        }
        String str = this.f41289r0;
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
                t0(getString(R.string.terms_and_conditions_title));
                String str2 = "tcs_applemusic_" + Locale.getDefault().getLanguage() + "_" + Locale.getDefault().getCountry() + ".html";
                String str3 = "tcs_applemusic_" + Locale.getDefault().getLanguage() + ".html";
                String str4 = "file:///android_asset/tcs_applemusic_" + Locale.ENGLISH + ".html";
                try {
                    List listAsList = Arrays.asList(getAssets().list(""));
                    try {
                        if (listAsList.contains(str2)) {
                            String str5 = "file:///android_asset/" + str2;
                            WebView webView = this.f41288q0;
                            webView.loadUrl(str5);
                            this = webView;
                        } else if (listAsList.contains(str3)) {
                            String str6 = "file:///android_asset/" + str3;
                            WebView webView2 = this.f41288q0;
                            webView2.loadUrl(str6);
                            this = webView2;
                        } else {
                            WebView webView3 = this.f41288q0;
                            webView3.loadUrl(str4);
                            this = webView3;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (IOException e10) {
                    try {
                        this.f41288q0.loadUrl(str4);
                        break;
                    } catch (Exception unused2) {
                    }
                    e10.printStackTrace();
                    return;
                }
            case 1:
                t0(getString(R.string.music_and_privacy_title));
                this.f41288q0.loadUrl(getString(R.string.privacy_link_music));
                return;
            case 2:
            case 4:
                t0(getString(R.string.family_setup_learn_more));
                this.f41288q0.loadUrl(getIntent().getExtras().getString("key_webview_url"));
                return;
            case 3:
                t0(getString(R.string.acknowledgements));
                this.f41288q0.loadUrl("file:///android_asset/acknowledgements.html");
                return;
            case 5:
                t0(getString(R.string.feedback_cta));
                this.f41288q0.loadUrl(this.f41286o0);
                return;
            case 6:
                t0(getString(R.string.family_setup_learn_more));
                this.f41288q0.loadUrl(getString(R.string.cancelsub_learnmore));
                return;
            case 7:
                t0(getString(R.string.music_and_privacy_title));
                this.f41288q0.loadUrl(getString(R.string.privacy_link_appleid));
                return;
            default:
                return;
        }
    }

    public final void t0(String str) {
        this.f41287p0.o(false);
        this.f41287p0.v();
        ((CustomTextView) ((Toolbar) findViewById(R.id.toolbar_actionbar)).findViewById(R.id.main_title)).setText(str);
    }
}
