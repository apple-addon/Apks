package com.apple.android.svgroupactivities.impl.webview;

import C5.b;
import C9.C1011d;
import D5.c;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import android.content.Context;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.apple.android.music.player2.A0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 /2\u00020\u0001:\u0001/B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u0011J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00042\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u000bH\u0016¢\u0006\u0004\b\u001e\u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010.¨\u00060"}, d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;", "Landroid/content/Context;", "context", "", "clientName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "createAndInitWebView", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;", "notify", "notifyListeners", "(Loi/l;)V", "clearListeners", "()V", "Landroid/webkit/WebView;", "createWebView", "(Landroid/content/Context;)Landroid/webkit/WebView;", "Landroid/webkit/WebViewClient;", "createWebViewClient", "(Landroid/content/Context;)Landroid/webkit/WebViewClient;", "listener", "addListener", "(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V", "removeListener", "release", "call", "evaluateJavaScript", "(Ljava/lang/String;)V", "callback", "(Ljava/lang/String;Loi/l;)V", "", "isPageLoaded", "()Z", "Ljava/lang/String;", "webView", "Landroid/webkit/WebView;", "", "listeners", "Ljava/util/Set;", "LNj/G;", "mainScope", "LNj/G;", "Z", "Companion", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewHolderImpl implements WebViewHolder {
    private static final String DOMAIN = "groupactivities.apple.com";
    private static final String URL = "https://groupactivities.apple.com/index.html";
    private final String clientName;
    private boolean isPageLoaded;
    private Set<WebViewHolder.Listener> listeners;
    private final G mainScope;
    private WebView webView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = WebViewHolderImpl.class.getName();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion;", "", "<init>", "()V", "TAG", "", "DOMAIN", "URL", "create", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;", "context", "Landroid/content/Context;", "clientName", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final Object create(Context context, String str, Continuation<? super WebViewHolder> continuation) throws Throwable {
            Object objO = C1699g.a(H.b(), null, null, new WebViewHolderImpl$Companion$create$deferred$1(context, str, null), 3).O(continuation);
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            return objO;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2", f = "WebViewHolderImpl.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $call;
        final /* synthetic */ l<String, Unit> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(String str, l<? super String, Unit> lVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$call = str;
            this.$callback = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebViewHolderImpl.this.new AnonymousClass2(this.$call, this.$callback, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            WebView webView = WebViewHolderImpl.this.webView;
            if (webView != null) {
                String str = this.$call;
                final l<String, Unit> lVar = this.$callback;
                webView.evaluateJavascript(str, new ValueCallback() { // from class: com.apple.android.svgroupactivities.impl.webview.a
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj2) {
                        lVar.invoke((String) obj2);
                    }
                });
            }
            return Unit.f62964a;
        }
    }

    public /* synthetic */ WebViewHolderImpl(Context context, String str, C5263g c5263g) {
        this(context, str);
    }

    private final void clearListeners() {
        synchronized (this.listeners) {
            this.listeners.clear();
            Unit unit = Unit.f62964a;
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
        return new AnonymousClass1(context, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit evaluateJavaScript$lambda$2(String it) {
        kotlin.jvm.internal.l.g(it, "it");
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyListeners(l<? super WebViewHolder.Listener, Unit> notify) {
        synchronized (this.listeners) {
            try {
                Iterator<T> it = this.listeners.iterator();
                while (it.hasNext()) {
                    notify.invoke((WebViewHolder.Listener) it.next());
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void addListener(WebViewHolder.Listener listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        synchronized (this.listeners) {
            this.listeners.add(listener);
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void evaluateJavaScript(String call) {
        kotlin.jvm.internal.l.g(call, "call");
        evaluateJavaScript(call, new C1011d(2));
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
            H.d(this.mainScope, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void removeListener(WebViewHolder.Listener listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        synchronized (this.listeners) {
            this.listeners.remove(listener);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createWebViewClient$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\u000bJ#\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"com/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "", "url", "(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;", "", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "LC5/b;", "assetLoader", "LC5/b;", "getAssetLoader", "()LC5/b;", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 extends WebViewClient {
        private final b assetLoader;
        final /* synthetic */ WebViewHolderImpl this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Context context, WebViewHolderImpl webViewHolderImpl) {
            this.this$0 = webViewHolderImpl;
            ArrayList<p448w2.b> arrayList = new ArrayList();
            b.a aVar = new b.a();
            c cVar = new c();
            cVar.f2664a = context;
            aVar.f1911a = cVar;
            arrayList.add(new p448w2.b("/", aVar));
            ArrayList arrayList2 = new ArrayList();
            for (p448w2.b bVar : arrayList) {
                arrayList2.add(new b.c((String) bVar.f80194a, (b.InterfaceC0018b) bVar.f80195b));
            }
            this.assetLoader = new b(arrayList2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onPageFinished$lambda$0(WebViewHolder.Listener listener) {
            kotlin.jvm.internal.l.g(listener, "listener");
            listener.onPageLoadComplete();
            return Unit.f62964a;
        }

        public final b getAssetLoader() {
            return this.assetLoader;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            String unused = WebViewHolderImpl.TAG;
            this.this$0.isPageLoaded = true;
            this.this$0.notifyListeners(new A0(3));
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(request, "request");
            String unused = WebViewHolderImpl.TAG;
            Objects.toString(request.getUrl());
            return this.assetLoader.a(request.getUrl());
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(url, "url");
            String unused = WebViewHolderImpl.TAG;
            return this.assetLoader.a(Uri.parse(url));
        }
    }

    private WebViewHolderImpl(Context context, String str) {
        this.clientName = str;
        this.listeners = new LinkedHashSet();
        this.mainScope = H.b();
        createAndInitWebView(context);
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder
    public void evaluateJavaScript(String call, l<? super String, Unit> callback) {
        kotlin.jvm.internal.l.g(call, "call");
        kotlin.jvm.internal.l.g(callback, "callback");
        C1699g.c(this.mainScope, null, null, new AnonymousClass2(call, callback, null), 3);
    }
}
