package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import ai.C8537n;
import ai.C8541r;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import bi.C10055G;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0697j0;
import p128Fj.C1456e;
import p128Fj.C1471t;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p279N5.C3874b0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4254u;
import p457W.C7352t;
import p625ei.C18311f;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u001a?\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010!\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010#\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$\"\u0014\u0010%\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010$\"\u0014\u0010&\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\"¨\u0006'"}, m26487d2 = {"Ljava/net/URL;", "url", "Landroid/webkit/WebResourceRequest;", "request", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "webContainerScripts", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "", "injectScripts", "Landroid/webkit/WebResourceResponse;", "handleAMSUrlInterception", "(Ljava/net/URL;Landroid/webkit/WebResourceRequest;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Z)Landroid/webkit/WebResourceResponse;", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "response", "", "applySetCookieHeaders", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V", "toWebResourceResponseInjectScripts", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;)Landroid/webkit/WebResourceResponse;", "Lkotlin/Function1;", "", "Ljava/io/InputStream;", "getBody", "toWebResourceResponse", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/l;)Landroid/webkit/WebResourceResponse;", "", "error", "errorWebResourceResponse", "(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;", "", "MAX_PROGRESS", "I", "AMSKIT_URL_SCHEME", "Ljava/lang/String;", "TAG", "AMS_NETWORK_ERROR_STATUS_CODE", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitAndroidWebViewKt {
    private static final String AMSKIT_URL_SCHEME = "amskit";
    private static final int AMS_NETWORK_ERROR_STATUS_CODE = 502;
    private static final int MAX_PROGRESS = 100;
    private static final String TAG = "UIKitAndroidWebView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Landroid/webkit/WebResourceResponse;", "<anonymous>", "(LNj/G;)Landroid/webkit/WebResourceResponse;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1", m24904f = "UIKitAndroidWebView.kt", m24905l = {C13449BR.showBottomMargin, 387}, m24906m = "invokeSuspend")
    public static final class C162111 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super WebResourceResponse>, Object> {
        final /* synthetic */ AMSKit $amsKit;
        final /* synthetic */ Bag $bag;
        final /* synthetic */ boolean $injectScripts;
        final /* synthetic */ WebResourceRequest $request;
        final /* synthetic */ URL $url;
        final /* synthetic */ WebContainerScripts $webContainerScripts;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C162111(AMSKit aMSKit, URL url, Bag bag, WebResourceRequest webResourceRequest, boolean z10, WebContainerScripts webContainerScripts, Continuation<? super C162111> continuation) {
            super(2, continuation);
            this.$amsKit = aMSKit;
            this.$url = url;
            this.$bag = bag;
            this.$request = webResourceRequest;
            this.$injectScripts = z10;
            this.$webContainerScripts = webContainerScripts;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C162111(this.$amsKit, this.$url, this.$bag, this.$request, this.$injectScripts, this.$webContainerScripts, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super WebResourceResponse> continuation) {
            return ((C162111) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00bf, code lost:
        
            if (r10 == r0) goto L30;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AndroidBundleInfo bundleInfo;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        bundleInfo = (AndroidBundleInfo) this.L$0;
                        C8541r.m11034b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    Expected expected = (Expected) obj;
                    URL url = this.$url;
                    if (!(expected instanceof Expected.Success)) {
                        if (!(expected instanceof Expected.Failure)) {
                            throw new C8537n();
                        }
                        AMSException exception = ((Expected.Failure) expected).getException();
                        Objects.toString(url);
                        Objects.toString(exception);
                        return UIKitAndroidWebViewKt.errorWebResourceResponse(exception);
                    }
                    HTTPResponse hTTPResponse = (HTTPResponse) ((Expected.Success) expected).getValue();
                    try {
                        WebResourceResponse webResourceResponseInjectScripts = this.$injectScripts ? UIKitAndroidWebViewKt.toWebResourceResponseInjectScripts(hTTPResponse, this.$webContainerScripts) : UIKitAndroidWebViewKt.toWebResourceResponse$default(hTTPResponse, null, 2, null);
                        C3874b0.m5957b(hTTPResponse, null);
                        return webResourceResponseInjectScripts;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C3874b0.m5957b(hTTPResponse, th2);
                            throw th3;
                        }
                    }
                }
                C8541r.m11034b(obj);
                bundleInfo = this.$amsKit.getBundleInfo();
                EncodeHTTPRequestTask.Options.Companion companion = EncodeHTTPRequestTask.Options.INSTANCE;
                URL url2 = this.$url;
                Bag bag = this.$bag;
                WebResourceRequest webResourceRequest = this.$request;
                EncodeHTTPRequestTask.OptionsBuilder optionsBuilder = new EncodeHTTPRequestTask.OptionsBuilder(url2, bag, bundleInfo);
                optionsBuilder.setMethod(EncodeHTTPRequestTask.IHTTPMethod.Get);
                Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                C19981l.m26524f(requestHeaders, "getRequestHeaders(...)");
                for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    C19981l.m26522d(key);
                    optionsBuilder.withHeader(key, value);
                }
                String cookie = CookieManager.getInstance().getCookie(url2.toString());
                if (cookie != null) {
                    optionsBuilder.withHeader(AppleHeaderName.Cookie, cookie);
                }
                EncodeHTTPRequestTask.Options optionsBuild = optionsBuilder.build();
                EncodeHTTPRequestTask encodeHTTPRequestTask = EncodeHTTPRequestTask.INSTANCE;
                AMSKit aMSKit = this.$amsKit;
                this.L$0 = bundleInfo;
                this.label = 1;
                obj = encodeHTTPRequestTask.perform(aMSKit, optionsBuild, this);
                if (obj == enumC18475a) {
                }
                return enumC18475a;
                Expected expected2 = (Expected) obj;
                URL url3 = this.$url;
                if (!(expected2 instanceof Expected.Success)) {
                    if (!(expected2 instanceof Expected.Failure)) {
                        throw new C8537n();
                    }
                    AMSException exception2 = ((Expected.Failure) expected2).getException();
                    Objects.toString(url3);
                    Objects.toString(exception2);
                    return UIKitAndroidWebViewKt.errorWebResourceResponse(exception2);
                }
                EncodeHTTPRequestTask.Result result = (EncodeHTTPRequestTask.Result) ((Expected.Success) expected2).getValue();
                ExecuteHTTPRequestTask.Options.Companion companion2 = ExecuteHTTPRequestTask.Options.INSTANCE;
                ExecuteHTTPRequestTask.Options optionsBuild2 = new ExecuteHTTPRequestTask.OptionsBuilder(this.$bag, bundleInfo).build();
                ExecuteHTTPRequestTask executeHTTPRequestTask = ExecuteHTTPRequestTask.INSTANCE;
                AMSKit aMSKit2 = this.$amsKit;
                this.L$0 = null;
                this.label = 2;
                obj = executeHTTPRequestTask.perform(aMSKit2, result, optionsBuild2, this);
            } catch (Throwable th4) {
                Objects.toString(this.$url);
                th4.toString();
                return UIKitAndroidWebViewKt.errorWebResourceResponse(th4);
            }
        }
    }

    public static final void applySetCookieHeaders(HTTPResponse response) {
        C19981l.m26525g(response, "response");
        CookieManager cookieManager = CookieManager.getInstance();
        String string = response.getUrl().toString();
        C19981l.m26524f(string, "toString(...)");
        cookieManager.setAcceptCookie(true);
        Iterator<String> it = response.getHeader("Set-Cookie").iterator();
        while (it.hasNext()) {
            cookieManager.setCookie(string, it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebResourceResponse errorWebResourceResponse(Throwable th2) {
        C10086y c10086y = C10086y.f36820a;
        byte[] bytes = ("AMS networking error: " + C19965G.f64588a.mo26494b(th2.getClass()).mo26515i()).getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        return new WebResourceResponse(AppleHeaderName.ContentTypePlainText, null, AMS_NETWORK_ERROR_STATUS_CODE, "AMS Networking Error", c10086y, new ByteArrayInputStream(bytes));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebResourceResponse handleAMSUrlInterception(URL url, WebResourceRequest webResourceRequest, WebContainerScripts webContainerScripts, AMSKit aMSKit, Bag bag, boolean z10) {
        return (WebResourceResponse) C4101g.m6222d(C18311f.f58862a, new C162111(aMSKit, url, bag, webResourceRequest, z10, webContainerScripts, null));
    }

    public static final WebResourceResponse toWebResourceResponse(HTTPResponse response, InterfaceC21233l<? super String, ? extends InputStream> getBody) {
        C19981l.m26525g(response, "response");
        C19981l.m26525g(getBody, "getBody");
        String str = (String) C1471t.m2513E(response.getHeader("Content-Type"));
        String string = str != null ? C1708A.m2880k0(C1708A.m2877h0(str, ';')).toString() : null;
        String str2 = (String) C1471t.m2513E(response.getHeader("Content-Encoding"));
        String str3 = response.isStatusCodeSuccessful() ? "OK" : "Error";
        C1456e c1456eM2511C = C1471t.m2511C(response.getAllHeaders(), new C4254u(4));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1456e.a aVar = new C1456e.a(c1456eM2511C);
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
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C10055G.m14317n(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), C10083v.m14454j0((List) entry.getValue(), ", ", null, null, null, 62));
        }
        applySetCookieHeaders(response);
        return new WebResourceResponse(string, str2, response.getStatusCode(), str3, linkedHashMap2, getBody.invoke(string));
    }

    public static /* synthetic */ WebResourceResponse toWebResourceResponse$default(HTTPResponse hTTPResponse, InterfaceC21233l interfaceC21233l, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC21233l = new C0697j0(hTTPResponse, 2);
        }
        return toWebResourceResponse(hTTPResponse, interfaceC21233l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteArrayInputStream toWebResourceResponse$lambda$1(HTTPResponse hTTPResponse, String str) {
        return new ByteArrayInputStream(hTTPResponse.getBody());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean toWebResourceResponse$lambda$2(Pair it) {
        C19981l.m26525g(it, "it");
        return C1732w.m2980y((String) it.getFirst(), "Set-Cookie", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebResourceResponse toWebResourceResponseInjectScripts(HTTPResponse hTTPResponse, WebContainerScripts webContainerScripts) {
        return toWebResourceResponse(hTTPResponse, new C7352t(webContainerScripts, 2, hTTPResponse));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputStream toWebResourceResponseInjectScripts$lambda$0(WebContainerScripts webContainerScripts, HTTPResponse hTTPResponse, String str) {
        if (!C1732w.m2980y(str, "text/html", true)) {
            return new ByteArrayInputStream(hTTPResponse.getBody());
        }
        byte[] bytes = webContainerScripts.getScriptsAsHTMLTags().getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        return new SequenceInputStream(new ByteArrayInputStream(bytes), new ByteArrayInputStream(hTTPResponse.getBody()));
    }
}
