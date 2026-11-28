package G7;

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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f5078a;

    public d(e eVar) {
        this.f5078a = eVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        e eVar = this.f5078a;
        String str2 = eVar.f5079a;
        super.onLoadResource(webView, str);
        WebViewClient webViewClient = eVar.f5081c;
        if (webViewClient != null) {
            webViewClient.onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        e eVar = this.f5078a;
        String str2 = eVar.f5079a;
        eVar.getOriginalUrl();
        WebBackForwardList webBackForwardListCopyBackForwardList = eVar.copyBackForwardList();
        webBackForwardListCopyBackForwardList.getSize();
        for (int i10 = 0; i10 < webBackForwardListCopyBackForwardList.getSize(); i10++) {
            WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(i10);
            itemAtIndex.getOriginalUrl();
            itemAtIndex.getUrl();
            eVar.getOriginalUrl();
            eVar.getUrl();
        }
        super.onPageFinished(webView, str);
        String str3 = eVar.f5079a;
        eVar.evaluateJavascript("javascript:iTunes.processXML(typeof(document.getElementsByTagName('plist')).length == 0 ? '' : '<plist>' + document.getElementsByTagName('plist')[0].innerHTML + '</plist>');", null);
        WebViewClient webViewClient = eVar.f5081c;
        if (webViewClient != null) {
            webViewClient.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        e eVar = this.f5078a;
        String str2 = eVar.f5079a;
        eVar.getOriginalUrl();
        super.onPageStarted(webView, str, bitmap);
        WebViewClient webViewClient = eVar.f5081c;
        if (webViewClient != null) {
            webViewClient.onPageStarted(webView, str, bitmap);
        }
        WebBackForwardList webBackForwardListCopyBackForwardList = eVar.copyBackForwardList();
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
        Stack<Pair<String, Integer>> stack = eVar.f5082d;
        if (stack == null) {
            Stack<Pair<String, Integer>> stack2 = new Stack<>();
            eVar.f5082d = stack2;
            stack2.add(new Pair<>(currentItem.getOriginalUrl(), Integer.valueOf(eVar.f5083e)));
        } else {
            if (stack.isEmpty()) {
                eVar.f5082d.add(new Pair<>(currentItem.getOriginalUrl(), Integer.valueOf(eVar.f5083e)));
                return;
            }
            Objects.toString(eVar.f5082d.peek().second);
            currentItem.getOriginalUrl();
            if (((String) eVar.f5082d.peek().first).equals(currentItem.getOriginalUrl())) {
                Pair<String, Integer> pairPop = eVar.f5082d.pop();
                ((Integer) pairPop.second).intValue();
                eVar.f5082d.add(new Pair<>(currentItem.getOriginalUrl(), Integer.valueOf(((Integer) pairPop.second).intValue() + eVar.f5083e)));
            } else {
                currentItem.getOriginalUrl();
                eVar.f5082d.add(new Pair<>(currentItem.getOriginalUrl(), Integer.valueOf(eVar.f5083e)));
            }
        }
        eVar.f5083e = 0;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        e eVar = this.f5078a;
        String str = eVar.f5079a;
        webResourceError.toString();
        WebViewClient webViewClient = eVar.f5081c;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        e eVar = this.f5078a;
        String str = eVar.f5079a;
        webResourceResponse.getStatusCode();
        WebViewClient webViewClient = eVar.f5081c;
        if (webViewClient != null) {
            webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        WebViewClient webViewClient = this.f5078a.f5081c;
        if (webViewClient != null) {
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        e eVar = this.f5078a;
        eVar.f5083e++;
        Objects.toString(webResourceRequest.getUrl());
        WebViewClient webViewClient = eVar.f5081c;
        return webViewClient != null ? webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest) : super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        e eVar = this.f5078a;
        eVar.f5083e++;
        WebViewClient webViewClient = eVar.f5081c;
        if (webViewClient != null) {
            return webViewClient.shouldOverrideUrlLoading(webView, str);
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
