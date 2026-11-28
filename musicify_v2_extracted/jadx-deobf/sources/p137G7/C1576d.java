package p137G7;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.util.Pair;
import android.webkit.SslErrorHandler;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Objects;
import java.util.Stack;

/* JADX INFO: renamed from: G7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1576d extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1577e f5116a;

    public C1576d(C1577e c1577e) {
        this.f5116a = c1577e;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        C1577e c1577e = this.f5116a;
        String str2 = c1577e.f5117a;
        super.onLoadResource(webView, str);
        WebViewClient webViewClient = c1577e.f5119c;
        if (webViewClient != null) {
            webViewClient.onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        C1577e c1577e = this.f5116a;
        String str2 = c1577e.f5117a;
        c1577e.getOriginalUrl();
        WebBackForwardList webBackForwardListCopyBackForwardList = c1577e.copyBackForwardList();
        webBackForwardListCopyBackForwardList.getSize();
        for (int i10 = 0; i10 < webBackForwardListCopyBackForwardList.getSize(); i10++) {
            WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(i10);
            itemAtIndex.getOriginalUrl();
            itemAtIndex.getUrl();
            c1577e.getOriginalUrl();
            c1577e.getUrl();
        }
        super.onPageFinished(webView, str);
        String str3 = c1577e.f5117a;
        c1577e.evaluateJavascript("javascript:iTunes.processXML(typeof(document.getElementsByTagName('plist')).length == 0 ? '' : '<plist>' + document.getElementsByTagName('plist')[0].innerHTML + '</plist>');", null);
        WebViewClient webViewClient = c1577e.f5119c;
        if (webViewClient != null) {
            webViewClient.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C1577e c1577e = this.f5116a;
        String str2 = c1577e.f5117a;
        c1577e.getOriginalUrl();
        super.onPageStarted(webView, str, bitmap);
        WebViewClient webViewClient = c1577e.f5119c;
        if (webViewClient != null) {
            webViewClient.onPageStarted(webView, str, bitmap);
        }
        WebBackForwardList webBackForwardListCopyBackForwardList = c1577e.copyBackForwardList();
        WebHistoryItem currentItem = webBackForwardListCopyBackForwardList.getCurrentItem();
        Objects.toString(currentItem);
        if (currentItem != null) {
            currentItem.getOriginalUrl();
        }
        if (currentItem == null || !currentItem.getOriginalUrl().startsWith("http")) {
            webBackForwardListCopyBackForwardList.getCurrentIndex();
            return;
        }
        currentItem.getOriginalUrl();
        Stack<Pair<String, Integer>> stack = c1577e.f5120d;
        if (stack == null) {
            Stack<Pair<String, Integer>> stack2 = new Stack<>();
            c1577e.f5120d = stack2;
            stack2.add(new Pair<>(currentItem.getOriginalUrl(), Integer.valueOf(c1577e.f5121e)));
        } else {
            if (stack.isEmpty()) {
                c1577e.f5120d.add(new Pair<>(currentItem.getOriginalUrl(), Integer.valueOf(c1577e.f5121e)));
                return;
            }
            Objects.toString(c1577e.f5120d.peek().second);
            currentItem.getOriginalUrl();
            if (((String) c1577e.f5120d.peek().first).equals(currentItem.getOriginalUrl())) {
                Pair<String, Integer> pairPop = c1577e.f5120d.pop();
                ((Integer) pairPop.second).intValue();
                c1577e.f5120d.add(new Pair<>(currentItem.getOriginalUrl(), Integer.valueOf(((Integer) pairPop.second).intValue() + c1577e.f5121e)));
            } else {
                currentItem.getOriginalUrl();
                c1577e.f5120d.add(new Pair<>(currentItem.getOriginalUrl(), Integer.valueOf(c1577e.f5121e)));
            }
        }
        c1577e.f5121e = 0;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        C1577e c1577e = this.f5116a;
        String str = c1577e.f5117a;
        webResourceError.toString();
        WebViewClient webViewClient = c1577e.f5119c;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        C1577e c1577e = this.f5116a;
        String str = c1577e.f5117a;
        webResourceResponse.getStatusCode();
        WebViewClient webViewClient = c1577e.f5119c;
        if (webViewClient != null) {
            webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        WebViewClient webViewClient = this.f5116a.f5119c;
        if (webViewClient != null) {
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        C1577e c1577e = this.f5116a;
        c1577e.f5121e++;
        Objects.toString(webResourceRequest.getUrl());
        WebViewClient webViewClient = c1577e.f5119c;
        return webViewClient != null ? webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest) : super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C1577e c1577e = this.f5116a;
        c1577e.f5121e++;
        WebViewClient webViewClient = c1577e.f5119c;
        if (webViewClient != null) {
            return webViewClient.shouldOverrideUrlLoading(webView, str);
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
