package G7;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Stack;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class e extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WebChromeClient f5080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WebViewClient f5081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Stack<Pair<String, Integer>> f5082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5083e;

    public e(Context context) {
        this(context, null, 0);
    }

    public void setCustomWebChromeClient(WebChromeClient webChromeClient) {
        this.f5080b = webChromeClient;
    }

    public void setCustomWebViewClient(WebViewClient webViewClient) {
        this.f5081c = webViewClient;
    }

    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public e(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, 0);
        this.f5079a = e.class.getSimpleName();
        this.f5083e = 0;
        setWebChromeClient(new c(this));
        setWebViewClient(new d(this));
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.getUserAgentString();
        Oc.c.h();
        settings.setUserAgentString(p243lb.a.j());
        settings.setSaveFormData(true);
        settings.setMixedContentMode(2);
        setFocusableInTouchMode(true);
        setFocusable(true);
    }
}
