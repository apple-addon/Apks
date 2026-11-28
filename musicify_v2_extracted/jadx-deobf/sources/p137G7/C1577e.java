package p137G7;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Stack;
import lb.C20306a;
import p306Oc.C4446c;

/* JADX INFO: renamed from: G7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C1577e extends WebView {

    /* JADX INFO: renamed from: a */
    public final String f5117a;

    /* JADX INFO: renamed from: b */
    public WebChromeClient f5118b;

    /* JADX INFO: renamed from: c */
    public WebViewClient f5119c;

    /* JADX INFO: renamed from: d */
    public Stack<Pair<String, Integer>> f5120d;

    /* JADX INFO: renamed from: e */
    public int f5121e;

    public C1577e(Context context) {
        this(context, null, 0);
    }

    public void setCustomWebChromeClient(WebChromeClient webChromeClient) {
        this.f5118b = webChromeClient;
    }

    public void setCustomWebViewClient(WebViewClient webViewClient) {
        this.f5119c = webViewClient;
    }

    public C1577e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C1577e(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, 0);
        this.f5117a = C1577e.class.getSimpleName();
        this.f5121e = 0;
        setWebChromeClient(new C1575c(this));
        setWebViewClient(new C1576d(this));
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.getUserAgentString();
        C4446c.m6770h();
        settings.setUserAgentString(C20306a.m26775j());
        settings.setSaveFormData(true);
        settings.setMixedContentMode(2);
        setFocusableInTouchMode(true);
        setFocusable(true);
    }
}
