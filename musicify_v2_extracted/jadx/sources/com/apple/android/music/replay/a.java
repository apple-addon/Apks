package com.apple.android.music.replay;

import Gj.A;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.ConsoleMessage;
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
import com.apple.android.music.R;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p042bi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000e\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/replay/a;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "", CarrierLinkQueryParameters.ADAM_ID, "Ljava/util/List;", "getReplayAllowedDomains", "()Ljava/util/List;", "replayAllowedDomains", "Lcom/apple/android/music/replay/a$d;", "c", "Lcom/apple/android/music/replay/a$d;", "getOnScrollChangedCallback", "()Lcom/apple/android/music/replay/a$d;", "setOnScrollChangedCallback", "(Lcom/apple/android/music/replay/a$d;)V", "onScrollChangedCallback", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"SetJavaScriptEnabled"})
public final class a extends WebView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f48380d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final List<String> replayAllowedDomains;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f48382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public d onScrollChangedCallback;

    /* JADX INFO: renamed from: com.apple.android.music.replay.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0562a extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage cm) {
            l.g(cm, "cm");
            int i10 = a.f48380d;
            cm.message();
            cm.lineNumber();
            cm.sourceId();
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a(int i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        l.g(context, "context");
        this.replayAllowedDomains = o.t("music.apple.com", "replay.music.apple.com", "beta-replay.music.apple.com");
        this.f48382b = new LinkedHashSet();
        setBackgroundColor(getResources().getColor(R.color.background_color_layer1, null));
        setWebChromeClient(new C0562a());
        setWebViewClient(new b());
        WebSettings settings = getSettings();
        l.f(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(1);
        Oc.c.h();
        settings.setUserAgentString(p243lb.a.j());
        settings.getUserAgentString();
        settings.setMixedContentMode(2);
        settings.setTextZoom(100);
        setFocusableInTouchMode(true);
        setFocusable(true);
    }

    public final d getOnScrollChangedCallback() {
        return this.onScrollChangedCallback;
    }

    public final List<String> getReplayAllowedDomains() {
        return this.replayAllowedDomains;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        d dVar = this.onScrollChangedCallback;
        if (dVar != null) {
            dVar.a(i11);
        }
    }

    public final void setOnScrollChangedCallback(d dVar) {
        this.onScrollChangedCallback = dVar;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends WebViewClient {
        public b() {
        }

        public final boolean a(Uri uri) {
            int i10 = a.f48380d;
            Objects.toString(uri);
            String host = uri.getHost();
            for (String str : a.this.getReplayAllowedDomains()) {
                int i11 = a.f48380d;
                if (l.c(str, host)) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public final void onLoadResource(WebView view, String url) {
            l.g(view, "view");
            l.g(url, "url");
            int i10 = a.f48380d;
            super.onLoadResource(view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView view, String url) {
            l.g(view, "view");
            l.g(url, "url");
            int i10 = a.f48380d;
            a aVar = a.this;
            aVar.getOriginalUrl();
            WebBackForwardList webBackForwardListCopyBackForwardList = aVar.copyBackForwardList();
            l.f(webBackForwardListCopyBackForwardList, "copyBackForwardList(...)");
            webBackForwardListCopyBackForwardList.getSize();
            int size = webBackForwardListCopyBackForwardList.getSize();
            for (int i11 = 0; i11 < size; i11++) {
                WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(i11);
                itemAtIndex.getOriginalUrl();
                itemAtIndex.getUrl();
                aVar.getOriginalUrl();
                aVar.getUrl();
            }
            super.onPageFinished(view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView view, String url, Bitmap bitmap) {
            l.g(view, "view");
            l.g(url, "url");
            int i10 = a.f48380d;
            super.onPageStarted(view, url, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            l.g(view, "view");
            l.g(request, "request");
            l.g(error, "error");
            int i10 = a.f48380d;
            error.toString();
            super.onReceivedError(view, request, error);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            l.g(view, "view");
            l.g(request, "request");
            l.g(errorResponse, "errorResponse");
            String string = request.getUrl().toString();
            l.f(string, "toString(...)");
            a aVar = a.this;
            if (A.F(string, String.valueOf(aVar.getUrl()), false)) {
                Iterator it = aVar.f48382b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).b();
                }
            }
            int i10 = a.f48380d;
            errorResponse.getStatusCode();
            super.onReceivedHttpError(view, request, errorResponse);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            l.g(view, "view");
            l.g(handler, "handler");
            l.g(error, "error");
            Iterator it = a.this.f48382b.iterator();
            while (it.hasNext()) {
                ((c) it.next()).b();
            }
            super.onReceivedSslError(view, handler, error);
        }

        @Override // android.webkit.WebViewClient
        @InterfaceC2824d
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri = Uri.parse(str);
            l.d(uri);
            return a(uri);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest request) {
            l.g(request, "request");
            Uri url = request.getUrl();
            l.d(url);
            return a(url);
        }
    }
}
