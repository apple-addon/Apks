package G7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class e extends android.webkit.WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f5079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.webkit.WebChromeClient f5080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.webkit.WebViewClient f5081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> f5082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5083e;

    public e(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public e(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public e(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            java.lang.Class<G7.e> r2 = G7.e.class
            java.lang.String r2 = r2.getSimpleName()
            r1.f5079a = r2
            r1.f5083e = r0
            G7.c r2 = new G7.c
            r2.<init>(r1)
            r1.setWebChromeClient(r2)
            G7.d r2 = new G7.d
            r2.<init>(r1)
            r1.setWebViewClient(r2)
            android.webkit.WebSettings r2 = r1.getSettings()
            r3 = 1
            r2.setJavaScriptEnabled(r3)
            r2.setDomStorageEnabled(r3)
            r2.getUserAgentString()
            Oc.c.h()
            java.lang.String r4 = p243lb.a.j()
            r2.setUserAgentString(r4)
            r2.setSaveFormData(r3)
            r4 = 2
            r2.setMixedContentMode(r4)
            r1.setFocusableInTouchMode(r3)
            r1.setFocusable(r3)
            return
    }

    public void setCustomWebChromeClient(android.webkit.WebChromeClient r1) {
            r0 = this;
            r0.f5080b = r1
            return
    }

    public void setCustomWebViewClient(android.webkit.WebViewClient r1) {
            r0 = this;
            r0.f5081c = r1
            return
    }
}
