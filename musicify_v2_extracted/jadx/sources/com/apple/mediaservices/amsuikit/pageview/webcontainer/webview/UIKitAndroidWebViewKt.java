package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import Ck.j0;
import Fj.t;
import Gj.A;
import Gj.C1150b;
import Gj.w;
import Nj.C1699g;
import Nj.G;
import O.C1777u;
import W.C2660t;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p042bi.v;
import p042bi.y;
import p108ei.f;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u001a?\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010!\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010#\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$\"\u0014\u0010%\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010$\"\u0014\u0010&\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\"¨\u0006'"}, d2 = {"Ljava/net/URL;", "url", "Landroid/webkit/WebResourceRequest;", "request", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "webContainerScripts", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "", "injectScripts", "Landroid/webkit/WebResourceResponse;", "handleAMSUrlInterception", "(Ljava/net/URL;Landroid/webkit/WebResourceRequest;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Z)Landroid/webkit/WebResourceResponse;", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "response", "", "applySetCookieHeaders", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V", "toWebResourceResponseInjectScripts", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;)Landroid/webkit/WebResourceResponse;", "Lkotlin/Function1;", "", "Ljava/io/InputStream;", "getBody", "toWebResourceResponse", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/l;)Landroid/webkit/WebResourceResponse;", "", "error", "errorWebResourceResponse", "(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;", "", "MAX_PROGRESS", "I", "AMSKIT_URL_SCHEME", "Ljava/lang/String;", "TAG", "AMS_NETWORK_ERROR_STATUS_CODE", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitAndroidWebViewKt {
    private static final String AMSKIT_URL_SCHEME = "amskit";
    private static final int AMS_NETWORK_ERROR_STATUS_CODE = 502;
    private static final int MAX_PROGRESS = 100;
    private static final String TAG = "UIKitAndroidWebView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Landroid/webkit/WebResourceResponse;", "<anonymous>", "(LNj/G;)Landroid/webkit/WebResourceResponse;"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1", f = "UIKitAndroidWebView.kt", l = {BR.showBottomMargin, 387}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super WebResourceResponse>, Object> {
        final /* synthetic */ AMSKit $amsKit;
        final /* synthetic */ Bag $bag;
        final /* synthetic */ boolean $injectScripts;
        final /* synthetic */ WebResourceRequest $request;
        final /* synthetic */ URL $url;
        final /* synthetic */ WebContainerScripts $webContainerScripts;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AMSKit aMSKit, URL url, Bag bag, WebResourceRequest webResourceRequest, boolean z10, WebContainerScripts webContainerScripts, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$amsKit = aMSKit;
            this.$url = url;
            this.$bag = bag;
            this.$request = webResourceRequest;
            this.$injectScripts = z10;
            this.$webContainerScripts = webContainerScripts;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$amsKit, this.$url, this.$bag, this.$request, this.$injectScripts, this.$webContainerScripts, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super WebResourceResponse> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00bf, code lost:
        
            if (r10 == r0) goto L30;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final void applySetCookieHeaders(HTTPResponse response) {
        l.g(response, "response");
        CookieManager cookieManager = CookieManager.getInstance();
        String string = response.getUrl().toString();
        l.f(string, "toString(...)");
        cookieManager.setAcceptCookie(true);
        Iterator<String> it = response.getHeader("Set-Cookie").iterator();
        while (it.hasNext()) {
            cookieManager.setCookie(string, it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebResourceResponse errorWebResourceResponse(Throwable th2) {
        y yVar = y.f36259a;
        byte[] bytes = ("AMS networking error: " + kotlin.jvm.internal.G.f62970a.b(th2.getClass()).i()).getBytes(C1150b.f5517b);
        l.f(bytes, "getBytes(...)");
        return new WebResourceResponse(AppleHeaderName.ContentTypePlainText, null, AMS_NETWORK_ERROR_STATUS_CODE, "AMS Networking Error", yVar, new ByteArrayInputStream(bytes));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebResourceResponse handleAMSUrlInterception(URL url, WebResourceRequest webResourceRequest, WebContainerScripts webContainerScripts, AMSKit aMSKit, Bag bag, boolean z10) {
        return (WebResourceResponse) C1699g.d(f.f57341a, new AnonymousClass1(aMSKit, url, bag, webResourceRequest, z10, webContainerScripts, null));
    }

    public static final WebResourceResponse toWebResourceResponse(HTTPResponse response, p308oi.l<? super String, ? extends InputStream> getBody) {
        l.g(response, "response");
        l.g(getBody, "getBody");
        String str = (String) t.E(response.getHeader("Content-Type"));
        String string = str != null ? A.k0(A.h0(str, ';')).toString() : null;
        String str2 = (String) t.E(response.getHeader("Content-Encoding"));
        String str3 = response.isStatusCodeSuccessful() ? "OK" : "Error";
        Fj.e eVarC = t.C(response.getAllHeaders(), new C1777u(4));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Fj.e.a aVar = new Fj.e.a(eVarC);
        while (aVar.hasNext()) {
            Pair pair = (Pair) aVar.next();
            String str4 = (String) pair.getFirst();
            Object arrayList = linkedHashMap.get(str4);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str4, arrayList);
            }
            ((List) arrayList).add((String) pair.getSecond());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(p042bi.G.n(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), v.j0((List) entry.getValue(), ", ", null, null, null, 62));
        }
        applySetCookieHeaders(response);
        return new WebResourceResponse(string, str2, response.getStatusCode(), str3, linkedHashMap2, getBody.invoke(string));
    }

    public static /* synthetic */ WebResourceResponse toWebResourceResponse$default(HTTPResponse hTTPResponse, p308oi.l lVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new j0(hTTPResponse, 2);
        }
        return toWebResourceResponse(hTTPResponse, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteArrayInputStream toWebResourceResponse$lambda$1(HTTPResponse hTTPResponse, String str) {
        return new ByteArrayInputStream(hTTPResponse.getBody());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean toWebResourceResponse$lambda$2(Pair it) {
        l.g(it, "it");
        return w.y((String) it.getFirst(), "Set-Cookie", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebResourceResponse toWebResourceResponseInjectScripts(HTTPResponse hTTPResponse, WebContainerScripts webContainerScripts) {
        return toWebResourceResponse(hTTPResponse, new C2660t(webContainerScripts, 2, hTTPResponse));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputStream toWebResourceResponseInjectScripts$lambda$0(WebContainerScripts webContainerScripts, HTTPResponse hTTPResponse, String str) {
        if (!w.y(str, "text/html", true)) {
            return new ByteArrayInputStream(hTTPResponse.getBody());
        }
        byte[] bytes = webContainerScripts.getScriptsAsHTMLTags().getBytes(C1150b.f5517b);
        l.f(bytes, "getBytes(...)");
        return new SequenceInputStream(new ByteArrayInputStream(bytes), new ByteArrayInputStream(hTTPResponse.getBody()));
    }
}
