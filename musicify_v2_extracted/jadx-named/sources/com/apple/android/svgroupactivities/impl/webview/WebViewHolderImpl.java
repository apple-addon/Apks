package com.apple.android.svgroupactivities.impl.webview;

import ai.C8541r;
import android.content.Context;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.apple.android.music.player2.C13908A0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p049C5.C0562b;
import p053C9.C0588d;
import p071D5.C0786c;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p922w2.C24287b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 /2\u00020\u0001:\u0001/B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u0011J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00042\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u000bH\u0016¢\u0006\u0004\b\u001e\u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010.¨\u00060"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;", "Landroid/content/Context;", "context", "", "clientName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "createAndInitWebView", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;", "notify", "notifyListeners", "(Loi/l;)V", "clearListeners", "()V", "Landroid/webkit/WebView;", "createWebView", "(Landroid/content/Context;)Landroid/webkit/WebView;", "Landroid/webkit/WebViewClient;", "createWebViewClient", "(Landroid/content/Context;)Landroid/webkit/WebViewClient;", "listener", "addListener", "(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V", "removeListener", "release", "call", "evaluateJavaScript", "(Ljava/lang/String;)V", "callback", "(Ljava/lang/String;Loi/l;)V", "", "isPageLoaded", "()Z", "Ljava/lang/String;", "webView", "Landroid/webkit/WebView;", "", "listeners", "Ljava/util/Set;", "LNj/G;", "mainScope", "LNj/G;", "Z", "Companion", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebViewHolderImpl implements WebViewHolder {
    private static final String DOMAIN = "groupactivities.apple.com";
    private static final String URL = "https://groupactivities.apple.com/index.html";
    private final String clientName;
    private boolean isPageLoaded;
    private Set<WebViewHolder.Listener> listeners;
    private final InterfaceC4052G mainScope;
    private WebView webView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = WebViewHolderImpl.class.getName();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion;", "", "<init>", "()V", "TAG", "", "DOMAIN", "URL", "create", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;", "context", "Landroid/content/Context;", "clientName", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final Object create(Context context, String str, Continuation<? super WebViewHolder> continuation) throws Throwable {
            Object objM6278O = C4101g.m6219a(C4054H.m6143b(), null, null, new WebViewHolderImpl$Companion$create$deferred$1(context, str, null), 3).m6278O(continuation);
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            return objM6278O;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2", m24904f = "WebViewHolderImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C156832 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $call;
        final /* synthetic */ InterfaceC21233l<String, Unit> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C156832(String str, InterfaceC21233l<? super String, Unit> interfaceC21233l, Continuation<? super C156832> continuation) {
            super(2, continuation);
            this.$call = str;
            this.$callback = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebViewHolderImpl.this.new C156832(this.$call, this.$callback, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C156832) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            WebView webView = WebViewHolderImpl.this.webView;
            if (webView != null) {
                String str = this.$call;
                final InterfaceC21233l<String, Unit> interfaceC21233l = this.$callback;
                webView.evaluateJavascript(str, new ValueCallback() { // from class: com.apple.android.svgroupactivities.impl.webview.a
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj2) {
                        interfaceC21233l.invoke((String) obj2);
                    }
                });
            }
            return Unit.f64582a;
        }
    }

    public /* synthetic */ WebViewHolderImpl(Context context, String str, C19976g c19976g) {
        this(context, str);
    }

    private final void clearListeners() {
        synchronized (this.listeners) {
            this.listeners.clear();
            Unit unit = Unit.f64582a;
        }
    }

    private final void createAndInitWebView(Context context) {
        WebView.setWebContentsDebuggingEnabled(true);
        WebView webViewCreateWebView = createWebView(context);
        webViewCreateWebView.loadUrl(URL);
        webViewCreateWebView.addJavascriptInterface(new WebViewHolderImpl$createAndInitWebView$1$1(this), this.clientName);
        this.webView = webViewCreateWebView;
    }

    private final WebView createWebView(Context context) {
        WebView webView = new WebView(context);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setAllowFileAccessFromFileURLs(false);
        webView.getSettings().setAllowUniversalAccessFromFileURLs(false);
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowContentAccess(false);
        webView.setWebViewClient(createWebViewClient(context));
        return webView;
    }

    private final WebViewClient createWebViewClient(Context context) {
        return new C156821(context, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit evaluateJavaScript$lambda$2(String it) {
        C19981l.m26525g(it, "it");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyListeners(InterfaceC21233l<? super WebViewHolder.Listener, Unit> notify) {
        synchronized (this.listeners) {
            try {
                Iterator<T> it = this.listeners.iterator();
                while (it.hasNext()) {
                    notify.invoke((WebViewHolder.Listener) it.next());
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void addListener(WebViewHolder.Listener listener) {
        C19981l.m26525g(listener, "listener");
        synchronized (this.listeners) {
            this.listeners.add(listener);
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void evaluateJavaScript(String call) {
        C19981l.m26525g(call, "call");
        evaluateJavaScript(call, new C0588d(2));
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    /* JADX INFO: renamed from: isPageLoaded, reason: from getter */
    public boolean getIsPageLoaded() {
        return this.isPageLoaded;
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void release() {
        clearListeners();
        WebView webView = this.webView;
        if (webView != null) {
            webView.removeJavascriptInterface(this.clientName);
        }
        this.webView = null;
        this.isPageLoaded = false;
        try {
            C4054H.m6145d(this.mainScope, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void removeListener(WebViewHolder.Listener listener) {
        C19981l.m26525g(listener, "listener");
        synchronized (this.listeners) {
            this.listeners.remove(listener);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createWebViewClient$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\u000bJ#\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"com/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "", "url", "(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;", "", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "LC5/b;", "assetLoader", "LC5/b;", "getAssetLoader", "()LC5/b;", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C156821 extends WebViewClient {
        private final C0562b assetLoader;
        final /* synthetic */ WebViewHolderImpl this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C156821(Context context, WebViewHolderImpl webViewHolderImpl) {
            this.this$0 = webViewHolderImpl;
            ArrayList<C24287b> arrayList = new ArrayList();
            C0562b.a aVar = new C0562b.a();
            C0786c c0786c = new C0786c();
            c0786c.f2666a = context;
            aVar.f1907a = c0786c;
            arrayList.add(new C24287b("/", aVar));
            ArrayList arrayList2 = new ArrayList();
            for (C24287b c24287b : arrayList) {
                arrayList2.add(new C0562b.c((String) c24287b.f82021a, (C0562b.b) c24287b.f82022b));
            }
            this.assetLoader = new C0562b(arrayList2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onPageFinished$lambda$0(WebViewHolder.Listener listener) {
            C19981l.m26525g(listener, "listener");
            listener.onPageLoadComplete();
            return Unit.f64582a;
        }

        public final C0562b getAssetLoader() {
            return this.assetLoader;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            String unused = WebViewHolderImpl.TAG;
            this.this$0.isPageLoaded = true;
            this.this$0.notifyListeners(new C13908A0(3));
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(request, "request");
            String unused = WebViewHolderImpl.TAG;
            Objects.toString(request.getUrl());
            return this.assetLoader.m1101a(request.getUrl());
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(url, "url");
            String unused = WebViewHolderImpl.TAG;
            return this.assetLoader.m1101a(Uri.parse(url));
        }
    }

    private WebViewHolderImpl(Context context, String str) {
        this.clientName = str;
        this.listeners = new LinkedHashSet();
        this.mainScope = C4054H.m6143b();
        createAndInitWebView(context);
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void evaluateJavaScript(String call, InterfaceC21233l<? super String, Unit> callback) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(callback, "callback");
        C4101g.m6221c(this.mainScope, null, null, new C156832(call, callback, null), 3);
    }
}
