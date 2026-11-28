package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import Gj.C1150b;
import Gj.w;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.j0;
import Qj.z0;
import Uj.q;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.util.Base64;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.library3.W;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts;
import com.apple.mediaservices.amsuikit.utils.ApplicationUtilsKt;
import com.apple.mediaservices.amsuikit.utils.ContextUtilsKt;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p108ei.g;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00142\b\b\u0001\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010!\u001a\u00020\nH\u0096@¢\u0006\u0004\b$\u0010%J\u0018\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0096@¢\u0006\u0004\b'\u0010%J+\u0010+\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\n2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0)H\u0016¢\u0006\u0004\b+\u0010,J?\u00103\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010\n2\b\u00101\u001a\u0004\u0018\u00010\n2\b\u00102\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b3\u00104J\u001e\u00106\u001a\u00020\u00142\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0004\b6\u00107R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010MR\u0018\u0010U\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0017\u0010X\u001a\u00020W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[¨\u0006\\"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "Landroid/content/Context;", "applicationContext", "activityContext", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "webJSDataProvider", "LNj/G;", "scope", "", "", "scripts", "Lz0/q0;", "scrollYPx", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "<init>", "(Landroid/content/Context;Landroid/content/Context;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;LNj/G;Ljava/util/List;Lz0/q0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AMSKit;)V", "", "awaitLoadingComplete", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newTheme", "setXMLTheme", "(I)V", "topPx", "setPadding", "context", "Landroid/view/View;", "getView", "(Landroid/content/Context;)Landroid/view/View;", "js", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "callAsyncJavaScriptRaw", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "script", "evaluateJavascriptAsync", "url", "", "additionalHttpHeaders", "loadUrlWithAMSScripts", "(Ljava/lang/String;Ljava/util/Map;)V", "Ljava/net/URL;", "baseUrl", "data", "mimeType", "encoding", "historyUrl", "loadDataWithBaseURLWithAMSScripts", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)V", "additionalScripts", "updateUserScripts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/G;", "getScope", "()LNj/G;", "Lz0/q0;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "webContainerScripts", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;", "asyncJSCallbackInterface", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;", "LQj/j0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView$WebViewState;", "_loadingState", "LQj/j0;", "currentThemeResId", "I", "Landroid/content/MutableContextWrapper;", "mutableContextWrapper", "Landroid/content/MutableContextWrapper;", "Landroid/view/ContextThemeWrapper;", "currentThemeWrapper", "Landroid/view/ContextThemeWrapper;", "_lastSetTopPaddingValue", "_currentScaledTopPaddingPx", "Ljava/lang/Integer;", "Landroid/webkit/WebView;", "androidWebView", "Landroid/webkit/WebView;", "getAndroidWebView", "()Landroid/webkit/WebView;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class UIKitAndroidWebView implements IUIKitAndroidWebView {
    public static final int $stable = 8;
    private Integer _currentScaledTopPaddingPx;
    private int _lastSetTopPaddingValue;
    private final j0<IUIKitAndroidWebView.WebViewState> _loadingState;
    private final AMSKit amsKit;
    private final WebView androidWebView;
    private final AsyncJSCallbackInterface asyncJSCallbackInterface;
    private final Bag bag;
    private int currentThemeResId;
    private final ContextThemeWrapper currentThemeWrapper;
    private final MutableContextWrapper mutableContextWrapper;
    private final G scope;
    private final InterfaceC6995q0 scrollYPx;
    private final WebContainerScripts webContainerScripts;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView$WebViewState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2", f = "UIKitAndroidWebView.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<IUIKitAndroidWebView.WebViewState, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // p308oi.p
        public final Object invoke(IUIKitAndroidWebView.WebViewState webViewState, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(webViewState, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return Boolean.valueOf(((IUIKitAndroidWebView.WebViewState) this.L$0) == IUIKitAndroidWebView.WebViewState.Done);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$callAsyncJavaScriptRaw$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView", f = "UIKitAndroidWebView.kt", l = {BR.maskCornerRadiusTop, BR.maskResource}, m = "callAsyncJavaScriptRaw")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitAndroidWebView.this.callAsyncJavaScriptRaw(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$evaluateJavascriptAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView", f = "UIKitAndroidWebView.kt", l = {BR.menuAction, BR.menuIcon}, m = "evaluateJavascriptAsync")
    public static final class C43351 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C43351(Continuation<? super C43351> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitAndroidWebView.this.evaluateJavascriptAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$updateUserScripts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView", f = "UIKitAndroidWebView.kt", l = {336, 338}, m = "updateUserScripts")
    public static final class C43361 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C43361(Continuation<? super C43361> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitAndroidWebView.this.updateUserScripts(null, this);
        }
    }

    public UIKitAndroidWebView(Context applicationContext, Context context, final WebJSDataProvider webJSDataProvider, G scope, List<String> scripts, InterfaceC6995q0 scrollYPx, Bag bag, AMSKit amsKit) {
        l.g(applicationContext, "applicationContext");
        l.g(webJSDataProvider, "webJSDataProvider");
        l.g(scope, "scope");
        l.g(scripts, "scripts");
        l.g(scrollYPx, "scrollYPx");
        l.g(bag, "bag");
        l.g(amsKit, "amsKit");
        this.scope = scope;
        this.scrollYPx = scrollYPx;
        this.bag = bag;
        this.amsKit = amsKit;
        this.webContainerScripts = new WebContainerScripts(applicationContext, scripts);
        AsyncJSCallbackInterface asyncJSCallbackInterface = new AsyncJSCallbackInterface(this, scope);
        this.asyncJSCallbackInterface = asyncJSCallbackInterface;
        this._loadingState = z0.a(IUIKitAndroidWebView.WebViewState.Loading);
        this.currentThemeResId = R.style.Theme_AMSWebViewTheme_Light;
        MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(context != null ? context : applicationContext);
        this.mutableContextWrapper = mutableContextWrapper;
        final ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(mutableContextWrapper, this.currentThemeResId);
        this.currentThemeWrapper = contextThemeWrapper;
        WebView webView = new WebView(contextThemeWrapper) { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$1
            @Override // android.webkit.WebView, android.view.View
            public void onScrollChanged(int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                super.onScrollChanged(scrollX, scrollY, oldScrollX, oldScrollY);
                this.this$0.scrollYPx.o(scrollY);
            }
        };
        webView.setBackgroundColor(0);
        webView.setImportantForAutofill(1);
        WebSettings settings = webView.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setSupportMultipleWindows(true);
        Context context2 = webView.getContext();
        l.f(context2, "getContext(...)");
        if (ApplicationUtilsKt.isApplicationDebuggable(context2)) {
            webView.getSettings();
            webView.setAccessibilityDelegate(new View.AccessibilityDelegate());
        }
        webView.setWebViewClient(new WebViewClient() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$2$3
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                G scope2 = this.this$0.getScope();
                Xj.c cVar = Y.f13596a;
                C1699g.c(scope2, q.f22955a, null, new UIKitAndroidWebView$androidWebView$2$3$onPageFinished$1(webJSDataProvider, null), 2);
            }

            @Override // android.webkit.WebViewClient
            public void onScaleChanged(WebView view, float oldScale, float newScale) {
                UIKitAndroidWebView uIKitAndroidWebView = this.this$0;
                uIKitAndroidWebView.setPadding(uIKitAndroidWebView._lastSetTopPaddingValue);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                Uri url;
                boolean z10;
                if (request != null) {
                    try {
                        url = request.getUrl();
                    } catch (Throwable th2) {
                        return UIKitAndroidWebViewKt.errorWebResourceResponse(th2);
                    }
                } else {
                    url = null;
                }
                if (url == null || !w.y(request.getMethod(), "GET", true)) {
                    return null;
                }
                if (l.c(request.getUrl().getScheme(), "amskit")) {
                    byte[] bArrDecode = Base64.decode(request.getUrl().getHost(), 8);
                    l.f(bArrDecode, "decode(...)");
                    return UIKitAndroidWebViewKt.handleAMSUrlInterception(new URL(w.w(bArrDecode)), request, this.this$0.webContainerScripts, this.this$0.getAmsKit(), this.this$0.getBag(), true);
                }
                String string = request.getUrl().toString();
                l.f(string, "toString(...)");
                if (!URLUtil.isNetworkUrl(string)) {
                    return null;
                }
                try {
                    URL url2 = new URL(string);
                    Expected<URLPatternMatcher.Type> expectedMatch = URLPatternMatcher.INSTANCE.match(url2, this.this$0.getBag());
                    if (expectedMatch instanceof Expected.Success) {
                        if (((URLPatternMatcher.Type) ((Expected.Success) expectedMatch).getValue()) == URLPatternMatcher.Type.Web && request.isForMainFrame()) {
                            z10 = true;
                        }
                        return UIKitAndroidWebViewKt.handleAMSUrlInterception(url2, request, this.this$0.webContainerScripts, this.this$0.getAmsKit(), this.this$0.getBag(), z10);
                    }
                    if (!(expectedMatch instanceof Expected.Failure)) {
                        throw new n();
                    }
                    ((Expected.Failure) expectedMatch).getException();
                    z10 = false;
                    return UIKitAndroidWebViewKt.handleAMSUrlInterception(url2, request, this.this$0.webContainerScripts, this.this$0.getAmsKit(), this.this$0.getBag(), z10);
                } catch (MalformedURLException unused) {
                    return null;
                }
            }
        });
        webView.setWebChromeClient(new WebChromeClient() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$2$4
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                IUIKitAndroidWebView.WebViewState webViewState = newProgress >= 100 ? IUIKitAndroidWebView.WebViewState.Done : IUIKitAndroidWebView.WebViewState.Loading;
                if (this.this$0._loadingState.a(webViewState)) {
                    return;
                }
                throw new IllegalArgumentException(("Failed to emit event " + webViewState).toString());
            }
        });
        webView.addJavascriptInterface(new ActionJSInterface(webView, scope, webJSDataProvider), "AMSCoreAction");
        webView.addJavascriptInterface(asyncJSCallbackInterface, "AMSCoreCallService");
        this.androidWebView = webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitLoadingComplete(Continuation<? super Unit> continuation) {
        Object objW = Q0.w(this._loadingState, new AnonymousClass2(null), continuation);
        return objW == a.COROUTINE_SUSPENDED ? objW : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public Object callAsyncJavaScriptRaw(String str, Continuation<? super Expected<AMSAny>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object obj2 = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(obj);
            anonymousClass1.L$0 = str;
            anonymousClass1.label = 1;
            if (awaitLoadingComplete(anonymousClass1) != obj2) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        str = (String) anonymousClass1.L$0;
        r.b(obj);
        AsyncJSCallbackInterface asyncJSCallbackInterface = this.asyncJSCallbackInterface;
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        Object objCallAsyncJavaScriptRaw = asyncJSCallbackInterface.callAsyncJavaScriptRaw(str, anonymousClass1);
        return objCallAsyncJavaScriptRaw == obj2 ? obj2 : objCallAsyncJavaScriptRaw;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public Object evaluateJavascriptAsync(String str, Continuation<? super String> continuation) {
        C43351 c43351;
        if (continuation instanceof C43351) {
            c43351 = (C43351) continuation;
            int i10 = c43351.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c43351.label = i10 - Integer.MIN_VALUE;
            } else {
                c43351 = new C43351(continuation);
            }
        } else {
            c43351 = new C43351(continuation);
        }
        Object obj = c43351.result;
        Object obj2 = a.COROUTINE_SUSPENDED;
        int i11 = c43351.label;
        if (i11 == 0) {
            r.b(obj);
            c43351.L$0 = str;
            c43351.label = 1;
            if (awaitLoadingComplete(c43351) != obj2) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        str = (String) c43351.L$0;
        r.b(obj);
        c43351.L$0 = str;
        c43351.label = 2;
        final g gVar = new g(W.c(c43351));
        this.androidWebView.evaluateJavascript(str, new ValueCallback() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$evaluateJavascriptAsync$2$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str2) {
                gVar.resumeWith(str2);
            }
        });
        Object objA = gVar.a();
        return objA == obj2 ? obj2 : objA;
    }

    public final AMSKit getAmsKit() {
        return this.amsKit;
    }

    public final WebView getAndroidWebView() {
        return this.androidWebView;
    }

    public final Bag getBag() {
        return this.bag;
    }

    public final G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public View getView(Context context) {
        l.g(context, "context");
        if (ContextUtilsKt.findActivity(context) != ContextUtilsKt.findActivity(this.mutableContextWrapper)) {
            this.mutableContextWrapper.setBaseContext(context);
        }
        ViewParent parent = this.androidWebView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.androidWebView);
        }
        return this.androidWebView;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public void loadDataWithBaseURLWithAMSScripts(URL baseUrl, String data, String mimeType, String encoding, URL historyUrl) {
        l.g(data, "data");
        this.androidWebView.loadDataWithBaseURL(baseUrl != null ? baseUrl.toExternalForm() : null, A.c.d(this.webContainerScripts.getScriptsAsHTMLTags(), data), mimeType, encoding, historyUrl != null ? historyUrl.toExternalForm() : null);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public void loadUrlWithAMSScripts(String url, Map<String, String> additionalHttpHeaders) {
        l.g(url, "url");
        l.g(additionalHttpHeaders, "additionalHttpHeaders");
        byte[] bytes = url.getBytes(C1150b.f5517b);
        l.f(bytes, "getBytes(...)");
        byte[] bArrEncode = Base64.encode(bytes, 8);
        l.f(bArrEncode, "encode(...)");
        this.androidWebView.loadUrl("amskit://".concat(w.w(bArrEncode)), additionalHttpHeaders);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public void setPadding(int topPx) {
        int scale = (int) (topPx / this.androidWebView.getScale());
        Integer num = this._currentScaledTopPaddingPx;
        boolean z10 = num == null || num.intValue() != scale;
        this._lastSetTopPaddingValue = topPx;
        this._currentScaledTopPaddingPx = Integer.valueOf(scale);
        if (z10) {
            this.androidWebView.evaluateJavascript("document.body.style.paddingTop=\"" + scale + "px\";", null);
        }
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public void setXMLTheme(int newTheme) {
        if (newTheme == this.currentThemeResId) {
            return;
        }
        this.currentThemeResId = newTheme;
        this.currentThemeWrapper.setTheme(newTheme);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:24:0x005b->B:34:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (awaitLoadingComplete(r0) == r1) goto L28;
     */
    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateUserScripts(java.util.List<java.lang.String> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.C43361
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$updateUserScripts$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.C43361) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$updateUserScripts$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$updateUserScripts$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.L$0
            java.util.Iterator r6 = (java.util.Iterator) r6
            p020ai.r.b(r7)
            goto L5b
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            p020ai.r.b(r7)
            goto L51
        L3a:
            p020ai.r.b(r7)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r7 = r5.webContainerScripts
            boolean r6 = r7.replaceUserScripts(r6)
            if (r6 != 0) goto L48
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L48:
            r0.label = r4
            java.lang.Object r6 = r5.awaitLoadingComplete(r0)
            if (r6 != r1) goto L51
            goto L71
        L51:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r6 = r5.webContainerScripts
            Fj.i r6 = r6.getUserScriptsOnly$AMSUIKit_release()
            java.util.Iterator r6 = r6.iterator()
        L5b:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L72
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r5.evaluateJavascriptAsync(r7, r0)
            if (r7 != r1) goto L5b
        L71:
            return r1
        L72:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.updateUserScripts(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
