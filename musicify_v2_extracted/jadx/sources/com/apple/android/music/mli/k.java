package com.apple.android.music.mli;

import Gj.A;
import Gj.w;
import H.C1151a;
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
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import p020ai.InterfaceC2824d;
import p042bi.v;
import p042bi.x;
import p338q8.AbstractC5843ca;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/mli/k;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "", CarrierLinkQueryParameters.ADAM_ID, "Ljava/util/List;", "getMliAllowedUrls", "()Ljava/util/List;", "setMliAllowedUrls", "(Ljava/util/List;)V", "mliAllowedUrls", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k extends WebView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f45512c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public List<String> mliAllowedUrls;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f45514b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage cm) {
            kotlin.jvm.internal.l.g(cm, "cm");
            int i10 = k.f45512c;
            cm.message();
            cm.lineNumber();
            cm.sourceId();
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void A0(String str);

        void b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super(context);
        kotlin.jvm.internal.l.g(context, "context");
        this.mliAllowedUrls = x.f36258a;
        this.f45514b = new LinkedHashSet();
        setBackgroundColor(getResources().getColor(R.color.background_color_layer1, null));
        setWebChromeClient(new a());
        setWebViewClient(new b(context));
        WebSettings settings = getSettings();
        kotlin.jvm.internal.l.f(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        Oc.c.h();
        settings.setUserAgentString(p243lb.a.j());
        settings.getUserAgentString();
        settings.setMixedContentMode(2);
        setFocusableInTouchMode(true);
        setFocusable(true);
    }

    public final List<String> getMliAllowedUrls() {
        return this.mliAllowedUrls;
    }

    public final void setMliAllowedUrls(List<String> list) {
        kotlin.jvm.internal.l.g(list, "<set-?>");
        this.mliAllowedUrls = list;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends WebViewClient {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f45516b;

        public b(Context context) {
            this.f45516b = context;
        }

        public final boolean a(Uri uri) {
            k kVar = k.this;
            int i10 = k.f45512c;
            String string = uri.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            String host = uri.getHost();
            for (String str : kVar.getMliAllowedUrls()) {
                int i11 = k.f45512c;
                if (kotlin.jvm.internal.l.c(str, host)) {
                    Iterator it = kVar.f45514b.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).A0(string);
                    }
                    return true;
                }
            }
            BagConfig bagConfigB = C1151a.b();
            if (bagConfigB != null) {
                if (host != null && w.E(host, "www.", false)) {
                    host = host.substring(4);
                    kotlin.jvm.internal.l.f(host, "substring(...)");
                }
                if (host != null && host.equals(v.e0(0, bagConfigB.getMliDomainsToRedirectToBrowser()))) {
                    this.f45516b.startActivity(new Intent("android.intent.action.VIEW", uri));
                    return true;
                }
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public final void onLoadResource(WebView view, String url) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(url, "url");
            int i10 = k.f45512c;
            super.onLoadResource(view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView view, String url) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(url, "url");
            int i10 = k.f45512c;
            k kVar = k.this;
            kVar.getOriginalUrl();
            WebBackForwardList webBackForwardListCopyBackForwardList = kVar.copyBackForwardList();
            kotlin.jvm.internal.l.f(webBackForwardListCopyBackForwardList, "copyBackForwardList(...)");
            webBackForwardListCopyBackForwardList.getSize();
            int size = webBackForwardListCopyBackForwardList.getSize();
            for (int i11 = 0; i11 < size; i11++) {
                WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(i11);
                itemAtIndex.getOriginalUrl();
                itemAtIndex.getUrl();
                kVar.getOriginalUrl();
                kVar.getUrl();
            }
            super.onPageFinished(view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView view, String url, Bitmap bitmap) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(url, "url");
            int i10 = k.f45512c;
            super.onPageStarted(view, url, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(request, "request");
            kotlin.jvm.internal.l.g(error, "error");
            int i10 = k.f45512c;
            error.toString();
            super.onReceivedError(view, request, error);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpAuthRequest(WebView webView, final HttpAuthHandler httpAuthHandler, String str, String str2) {
            int i10 = k.f45512c;
            Context context = this.f45516b;
            final AbstractC5843ca abstractC5843ca = (AbstractC5843ca) androidx.databinding.g.d(LayoutInflater.from(context), R.layout.mli_pw_alert, null, false, androidx.databinding.g.f30585b);
            androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(context);
            aVar.setView(abstractC5843ca.f30564d);
            aVar.c(context.getString(R.string.OK), new DialogInterface.OnClickListener() { // from class: com.apple.android.music.mli.l
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    AbstractC5843ca abstractC5843ca2 = abstractC5843ca;
                    CustomEditText usernameTextview = abstractC5843ca2.f72011Y;
                    kotlin.jvm.internal.l.f(usernameTextview, "usernameTextview");
                    CustomEditText passwordTextview = abstractC5843ca2.f72010X;
                    kotlin.jvm.internal.l.f(passwordTextview, "passwordTextview");
                    HttpAuthHandler httpAuthHandler2 = httpAuthHandler;
                    if (httpAuthHandler2 != null) {
                        httpAuthHandler2.proceed(String.valueOf(usernameTextview.getText()), String.valueOf(passwordTextview.getText()));
                    }
                }
            });
            aVar.b(context.getString(R.string.cancel), new m());
            aVar.d();
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(request, "request");
            kotlin.jvm.internal.l.g(errorResponse, "errorResponse");
            String string = request.getUrl().toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            k kVar = k.this;
            if (A.F(string, String.valueOf(kVar.getUrl()), false)) {
                Iterator it = kVar.f45514b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).b();
                }
            }
            int i10 = k.f45512c;
            errorResponse.getStatusCode();
            super.onReceivedHttpError(view, request, errorResponse);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(handler, "handler");
            kotlin.jvm.internal.l.g(error, "error");
            Iterator it = k.this.f45514b.iterator();
            while (it.hasNext()) {
                ((c) it.next()).b();
            }
            super.onReceivedSslError(view, handler, error);
        }

        @Override // android.webkit.WebViewClient
        @InterfaceC2824d
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri = Uri.parse(str);
            kotlin.jvm.internal.l.d(uri);
            return a(uri);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest request) {
            kotlin.jvm.internal.l.g(request, "request");
            Uri url = request.getUrl();
            kotlin.jvm.internal.l.d(url);
            return a(url);
        }
    }
}
