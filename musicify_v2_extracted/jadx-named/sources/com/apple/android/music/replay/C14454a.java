package com.apple.android.music.replay;

import ai.InterfaceC8527d;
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
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import p149Gj.C1708A;
import p306Oc.C4446c;

/* JADX INFO: renamed from: com.apple.android.music.replay.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000e\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/replay/a;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "", CarrierLinkQueryParameters.ADAM_ID, "Ljava/util/List;", "getReplayAllowedDomains", "()Ljava/util/List;", "replayAllowedDomains", "Lcom/apple/android/music/replay/a$d;", "c", "Lcom/apple/android/music/replay/a$d;", "getOnScrollChangedCallback", "()Lcom/apple/android/music/replay/a$d;", "setOnScrollChangedCallback", "(Lcom/apple/android/music/replay/a$d;)V", "onScrollChangedCallback", "d", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@SuppressLint({"SetJavaScriptEnabled"})
public final class C14454a extends WebView {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f49738d = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<String> replayAllowedDomains;

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet f49740b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public d onScrollChangedCallback;

    /* JADX INFO: renamed from: com.apple.android.music.replay.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage cm) {
            C19981l.m26525g(cm, "cm");
            int i10 = C14454a.f49738d;
            cm.message();
            cm.lineNumber();
            cm.sourceId();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: b */
        void mo18790b();
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo18795a(int i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14454a(Context context) {
        super(context);
        C19981l.m26525g(context, "context");
        this.replayAllowedDomains = C10076o.m14390t("music.apple.com", "replay.music.apple.com", "beta-replay.music.apple.com");
        this.f49740b = new LinkedHashSet();
        setBackgroundColor(getResources().getColor(R.color.background_color_layer1, null));
        setWebChromeClient(new a());
        setWebViewClient(new b());
        WebSettings settings = getSettings();
        C19981l.m26524f(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(1);
        C4446c.m6770h();
        settings.setUserAgentString(C20306a.m26775j());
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
            dVar.mo18795a(i11);
        }
    }

    public final void setOnScrollChangedCallback(d dVar) {
        this.onScrollChangedCallback = dVar;
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends WebViewClient {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final boolean m18797a(Uri uri) {
            int i10 = C14454a.f49738d;
            Objects.toString(uri);
            String host = uri.getHost();
            for (String str : C14454a.this.getReplayAllowedDomains()) {
                int i11 = C14454a.f49738d;
                if (C19981l.m26521c(str, host)) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public final void onLoadResource(WebView view, String url) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(url, "url");
            int i10 = C14454a.f49738d;
            super.onLoadResource(view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView view, String url) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(url, "url");
            int i10 = C14454a.f49738d;
            C14454a c14454a = C14454a.this;
            c14454a.getOriginalUrl();
            WebBackForwardList webBackForwardListCopyBackForwardList = c14454a.copyBackForwardList();
            C19981l.m26524f(webBackForwardListCopyBackForwardList, "copyBackForwardList(...)");
            webBackForwardListCopyBackForwardList.getSize();
            int size = webBackForwardListCopyBackForwardList.getSize();
            for (int i11 = 0; i11 < size; i11++) {
                WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(i11);
                itemAtIndex.getOriginalUrl();
                itemAtIndex.getUrl();
                c14454a.getOriginalUrl();
                c14454a.getUrl();
            }
            super.onPageFinished(view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView view, String url, Bitmap bitmap) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(url, "url");
            int i10 = C14454a.f49738d;
            super.onPageStarted(view, url, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(request, "request");
            C19981l.m26525g(error, "error");
            int i10 = C14454a.f49738d;
            error.toString();
            super.onReceivedError(view, request, error);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(request, "request");
            C19981l.m26525g(errorResponse, "errorResponse");
            String string = request.getUrl().toString();
            C19981l.m26524f(string, "toString(...)");
            C14454a c14454a = C14454a.this;
            if (C1708A.m2849F(string, String.valueOf(c14454a.getUrl()), false)) {
                Iterator it = c14454a.f49740b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).mo18790b();
                }
            }
            int i10 = C14454a.f49738d;
            errorResponse.getStatusCode();
            super.onReceivedHttpError(view, request, errorResponse);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(handler, "handler");
            C19981l.m26525g(error, "error");
            Iterator it = C14454a.this.f49740b.iterator();
            while (it.hasNext()) {
                ((c) it.next()).mo18790b();
            }
            super.onReceivedSslError(view, handler, error);
        }

        @Override // android.webkit.WebViewClient
        @InterfaceC8527d
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri = Uri.parse(str);
            C19981l.m26522d(uri);
            return m18797a(uri);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest request) {
            C19981l.m26525g(request, "request");
            Uri url = request.getUrl();
            C19981l.m26522d(url);
            return m18797a(url);
        }
    }
}
