package com.apple.android.music.mli;

import ai.InterfaceC8527d;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.view.LayoutInflater;
import android.webkit.ConsoleMessage;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebHistoryItem;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.databinding.C8878g;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p150H.C1787a;
import p306Oc.C4446c;
import p829q8.AbstractC22357ca;

/* JADX INFO: renamed from: com.apple.android.music.mli.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/mli/k;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "", CarrierLinkQueryParameters.ADAM_ID, "Ljava/util/List;", "getMliAllowedUrls", "()Ljava/util/List;", "setMliAllowedUrls", "(Ljava/util/List;)V", "mliAllowedUrls", "c", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C13362k extends WebView {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f46755c = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public List<String> mliAllowedUrls;

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet f46757b;

    /* JADX INFO: renamed from: com.apple.android.music.mli.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage cm) {
            C19981l.m26525g(cm, "cm");
            int i10 = C13362k.f46755c;
            cm.message();
            cm.lineNumber();
            cm.sourceId();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.k$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: A0 */
        void mo16945A0(String str);

        /* JADX INFO: renamed from: b */
        void mo16947b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13362k(Context context) {
        super(context);
        C19981l.m26525g(context, "context");
        this.mliAllowedUrls = C10085x.f36819a;
        this.f46757b = new LinkedHashSet();
        setBackgroundColor(getResources().getColor(R.color.background_color_layer1, null));
        setWebChromeClient(new a());
        setWebViewClient(new b(context));
        WebSettings settings = getSettings();
        C19981l.m26524f(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        C4446c.m6770h();
        settings.setUserAgentString(C20306a.m26775j());
        settings.getUserAgentString();
        settings.setMixedContentMode(2);
        setFocusableInTouchMode(true);
        setFocusable(true);
    }

    public final List<String> getMliAllowedUrls() {
        return this.mliAllowedUrls;
    }

    public final void setMliAllowedUrls(List<String> list) {
        C19981l.m26525g(list, "<set-?>");
        this.mliAllowedUrls = list;
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends WebViewClient {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f46759b;

        public b(Context context) {
            this.f46759b = context;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m16964a(Uri uri) {
            C13362k c13362k = C13362k.this;
            int i10 = C13362k.f46755c;
            String string = uri.toString();
            C19981l.m26524f(string, "toString(...)");
            String host = uri.getHost();
            for (String str : c13362k.getMliAllowedUrls()) {
                int i11 = C13362k.f46755c;
                if (C19981l.m26521c(str, host)) {
                    Iterator it = c13362k.f46757b.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).mo16945A0(string);
                    }
                    return true;
                }
            }
            BagConfig bagConfigM3016b = C1787a.m3016b();
            if (bagConfigM3016b != null) {
                if (host != null && C1732w.m2973E(host, "www.", false)) {
                    host = host.substring(4);
                    C19981l.m26524f(host, "substring(...)");
                }
                if (host != null && host.equals(C10083v.m14449e0(0, bagConfigM3016b.getMliDomainsToRedirectToBrowser()))) {
                    this.f46759b.startActivity(new Intent("android.intent.action.VIEW", uri));
                    return true;
                }
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public final void onLoadResource(WebView view, String url) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(url, "url");
            int i10 = C13362k.f46755c;
            super.onLoadResource(view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView view, String url) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(url, "url");
            int i10 = C13362k.f46755c;
            C13362k c13362k = C13362k.this;
            c13362k.getOriginalUrl();
            WebBackForwardList webBackForwardListCopyBackForwardList = c13362k.copyBackForwardList();
            C19981l.m26524f(webBackForwardListCopyBackForwardList, "copyBackForwardList(...)");
            webBackForwardListCopyBackForwardList.getSize();
            int size = webBackForwardListCopyBackForwardList.getSize();
            for (int i11 = 0; i11 < size; i11++) {
                WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(i11);
                itemAtIndex.getOriginalUrl();
                itemAtIndex.getUrl();
                c13362k.getOriginalUrl();
                c13362k.getUrl();
            }
            super.onPageFinished(view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView view, String url, Bitmap bitmap) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(url, "url");
            int i10 = C13362k.f46755c;
            super.onPageStarted(view, url, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(request, "request");
            C19981l.m26525g(error, "error");
            int i10 = C13362k.f46755c;
            error.toString();
            super.onReceivedError(view, request, error);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpAuthRequest(WebView webView, final HttpAuthHandler httpAuthHandler, String str, String str2) {
            int i10 = C13362k.f46755c;
            Context context = this.f46759b;
            final AbstractC22357ca abstractC22357ca = (AbstractC22357ca) C8878g.m11715d(LayoutInflater.from(context), R.layout.mli_pw_alert, null, false, C8878g.f31039b);
            DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(context);
            aVar.setView(abstractC22357ca.f31017d);
            aVar.m11194c(context.getString(R.string.OK), new DialogInterface.OnClickListener() { // from class: com.apple.android.music.mli.l
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    AbstractC22357ca abstractC22357ca2 = abstractC22357ca;
                    CustomEditText usernameTextview = abstractC22357ca2.f73719Y;
                    C19981l.m26524f(usernameTextview, "usernameTextview");
                    CustomEditText passwordTextview = abstractC22357ca2.f73718X;
                    C19981l.m26524f(passwordTextview, "passwordTextview");
                    HttpAuthHandler httpAuthHandler2 = httpAuthHandler;
                    if (httpAuthHandler2 != null) {
                        httpAuthHandler2.proceed(String.valueOf(usernameTextview.getText()), String.valueOf(passwordTextview.getText()));
                    }
                }
            });
            aVar.m11193b(context.getString(R.string.cancel), new DialogInterfaceOnClickListenerC13364m());
            aVar.m11195d();
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(request, "request");
            C19981l.m26525g(errorResponse, "errorResponse");
            String string = request.getUrl().toString();
            C19981l.m26524f(string, "toString(...)");
            C13362k c13362k = C13362k.this;
            if (C1708A.m2849F(string, String.valueOf(c13362k.getUrl()), false)) {
                Iterator it = c13362k.f46757b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).mo16947b();
                }
            }
            int i10 = C13362k.f46755c;
            errorResponse.getStatusCode();
            super.onReceivedHttpError(view, request, errorResponse);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(handler, "handler");
            C19981l.m26525g(error, "error");
            Iterator it = C13362k.this.f46757b.iterator();
            while (it.hasNext()) {
                ((c) it.next()).mo16947b();
            }
            super.onReceivedSslError(view, handler, error);
        }

        @Override // android.webkit.WebViewClient
        @InterfaceC8527d
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri = Uri.parse(str);
            C19981l.m26522d(uri);
            return m16964a(uri);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest request) {
            C19981l.m26525g(request, "request");
            Uri url = request.getUrl();
            C19981l.m26522d(url);
            return m16964a(url);
        }
    }
}
