package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import ai.C8537n;
import ai.C8541r;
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
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts;
import com.apple.mediaservices.amsuikit.utils.ApplicationUtilsKt;
import com.apple.mediaservices.amsuikit.utils.ContextUtilsKt;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.C18312g;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25614q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00142\b\b\u0001\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010!\u001a\u00020\nH\u0096@¢\u0006\u0004\b$\u0010%J\u0018\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0096@¢\u0006\u0004\b'\u0010%J+\u0010+\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\n2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0)H\u0016¢\u0006\u0004\b+\u0010,J?\u00103\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010\n2\b\u00101\u001a\u0004\u0018\u00010\n2\b\u00102\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b3\u00104J\u001e\u00106\u001a\u00020\u00142\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0004\b6\u00107R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010MR\u0018\u0010U\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0017\u0010X\u001a\u00020W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[¨\u0006\\"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "Landroid/content/Context;", "applicationContext", "activityContext", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "webJSDataProvider", "LNj/G;", "scope", "", "", "scripts", "Lz0/q0;", "scrollYPx", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "<init>", "(Landroid/content/Context;Landroid/content/Context;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;LNj/G;Ljava/util/List;Lz0/q0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AMSKit;)V", "", "awaitLoadingComplete", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newTheme", "setXMLTheme", "(I)V", "topPx", "setPadding", "context", "Landroid/view/View;", "getView", "(Landroid/content/Context;)Landroid/view/View;", "js", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "callAsyncJavaScriptRaw", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "script", "evaluateJavascriptAsync", "url", "", "additionalHttpHeaders", "loadUrlWithAMSScripts", "(Ljava/lang/String;Ljava/util/Map;)V", "Ljava/net/URL;", "baseUrl", "data", "mimeType", "encoding", "historyUrl", "loadDataWithBaseURLWithAMSScripts", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)V", "additionalScripts", "updateUserScripts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/G;", "getScope", "()LNj/G;", "Lz0/q0;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "webContainerScripts", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;", "asyncJSCallbackInterface", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;", "LQj/j0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView$WebViewState;", "_loadingState", "LQj/j0;", "currentThemeResId", "I", "Landroid/content/MutableContextWrapper;", "mutableContextWrapper", "Landroid/content/MutableContextWrapper;", "Landroid/view/ContextThemeWrapper;", "currentThemeWrapper", "Landroid/view/ContextThemeWrapper;", "_lastSetTopPaddingValue", "_currentScaledTopPaddingPx", "Ljava/lang/Integer;", "Landroid/webkit/WebView;", "androidWebView", "Landroid/webkit/WebView;", "getAndroidWebView", "()Landroid/webkit/WebView;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@SuppressLint({"ViewConstructor"})
public final class UIKitAndroidWebView implements IUIKitAndroidWebView {
    public static final int $stable = 8;
    private Integer _currentScaledTopPaddingPx;
    private int _lastSetTopPaddingValue;
    private final InterfaceC4871j0<IUIKitAndroidWebView.WebViewState> _loadingState;
    private final AMSKit amsKit;
    private final WebView androidWebView;
    private final AsyncJSCallbackInterface asyncJSCallbackInterface;
    private final Bag bag;
    private int currentThemeResId;
    private final ContextThemeWrapper currentThemeWrapper;
    private final MutableContextWrapper mutableContextWrapper;
    private final InterfaceC4052G scope;
    private final InterfaceC25614q0 scrollYPx;
    private final WebContainerScripts webContainerScripts;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m26487d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView$WebViewState;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2", m24904f = "UIKitAndroidWebView.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C162072 extends AbstractC18781i implements InterfaceC21237p<IUIKitAndroidWebView.WebViewState, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C162072(Continuation<? super C162072> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C162072 c162072 = new C162072(continuation);
            c162072.L$0 = obj;
            return c162072;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(IUIKitAndroidWebView.WebViewState webViewState, Continuation<? super Boolean> continuation) {
            return ((C162072) create(webViewState, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return Boolean.valueOf(((IUIKitAndroidWebView.WebViewState) this.L$0) == IUIKitAndroidWebView.WebViewState.Done);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$callAsyncJavaScriptRaw$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView", m24904f = "UIKitAndroidWebView.kt", m24905l = {C13449BR.maskCornerRadiusTop, C13449BR.maskResource}, m24906m = "callAsyncJavaScriptRaw")
    public static final class C162081 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C162081(Continuation<? super C162081> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitAndroidWebView.this.callAsyncJavaScriptRaw(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$evaluateJavascriptAsync$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView", m24904f = "UIKitAndroidWebView.kt", m24905l = {C13449BR.menuAction, C13449BR.menuIcon}, m24906m = "evaluateJavascriptAsync")
    public static final class C162091 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C162091(Continuation<? super C162091> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitAndroidWebView.this.evaluateJavascriptAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$updateUserScripts$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView", m24904f = "UIKitAndroidWebView.kt", m24905l = {336, 338}, m24906m = "updateUserScripts")
    public static final class C162101 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C162101(Continuation<? super C162101> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitAndroidWebView.this.updateUserScripts(null, this);
        }
    }

    public UIKitAndroidWebView(Context applicationContext, Context context, final WebJSDataProvider webJSDataProvider, InterfaceC4052G scope, List<String> scripts, InterfaceC25614q0 scrollYPx, Bag bag, AMSKit amsKit) {
        C19981l.m26525g(applicationContext, "applicationContext");
        C19981l.m26525g(webJSDataProvider, "webJSDataProvider");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(scripts, "scripts");
        C19981l.m26525g(scrollYPx, "scrollYPx");
        C19981l.m26525g(bag, "bag");
        C19981l.m26525g(amsKit, "amsKit");
        this.scope = scope;
        this.scrollYPx = scrollYPx;
        this.bag = bag;
        this.amsKit = amsKit;
        this.webContainerScripts = new WebContainerScripts(applicationContext, scripts);
        AsyncJSCallbackInterface asyncJSCallbackInterface = new AsyncJSCallbackInterface(this, scope);
        this.asyncJSCallbackInterface = asyncJSCallbackInterface;
        this._loadingState = C4903z0.m7132a(IUIKitAndroidWebView.WebViewState.Loading);
        this.currentThemeResId = C15686R.style.Theme_AMSWebViewTheme_Light;
        MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(context != null ? context : applicationContext);
        this.mutableContextWrapper = mutableContextWrapper;
        final ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(mutableContextWrapper, this.currentThemeResId);
        this.currentThemeWrapper = contextThemeWrapper;
        WebView webView = new WebView(contextThemeWrapper) { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$1
            @Override // android.webkit.WebView, android.view.View
            public void onScrollChanged(int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                super.onScrollChanged(scrollX, scrollY, oldScrollX, oldScrollY);
                this.this$0.scrollYPx.mo31896o(scrollY);
            }
        };
        webView.setBackgroundColor(0);
        webView.setImportantForAutofill(1);
        WebSettings settings = webView.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setSupportMultipleWindows(true);
        Context context2 = webView.getContext();
        C19981l.m26524f(context2, "getContext(...)");
        if (ApplicationUtilsKt.isApplicationDebuggable(context2)) {
            webView.getSettings();
            webView.setAccessibilityDelegate(new View.AccessibilityDelegate());
        }
        webView.setWebViewClient(new WebViewClient() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$2$3
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                InterfaceC4052G scope2 = this.this$0.getScope();
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6221c(scope2, C6890q.f23247a, null, new UIKitAndroidWebView$androidWebView$2$3$onPageFinished$1(webJSDataProvider, null), 2);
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
                if (url == null || !C1732w.m2980y(request.getMethod(), "GET", true)) {
                    return null;
                }
                if (C19981l.m26521c(request.getUrl().getScheme(), "amskit")) {
                    byte[] bArrDecode = Base64.decode(request.getUrl().getHost(), 8);
                    C19981l.m26524f(bArrDecode, "decode(...)");
                    return UIKitAndroidWebViewKt.handleAMSUrlInterception(new URL(C1732w.m2978w(bArrDecode)), request, this.this$0.webContainerScripts, this.this$0.getAmsKit(), this.this$0.getBag(), true);
                }
                String string = request.getUrl().toString();
                C19981l.m26524f(string, "toString(...)");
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
                        throw new C8537n();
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
                if (this.this$0._loadingState.mo7104a(webViewState)) {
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
        Object objM16693w = C12947Q0.m16693w(this._loadingState, new C162072(null), continuation);
        return objM16693w == EnumC18475a.COROUTINE_SUSPENDED ? objM16693w : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public Object callAsyncJavaScriptRaw(String str, Continuation<? super Expected<AMSAny>> continuation) {
        C162081 c162081;
        if (continuation instanceof C162081) {
            c162081 = (C162081) continuation;
            int i10 = c162081.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c162081.label = i10 - Integer.MIN_VALUE;
            } else {
                c162081 = new C162081(continuation);
            }
        } else {
            c162081 = new C162081(continuation);
        }
        Object obj = c162081.result;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c162081.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c162081.L$0 = str;
            c162081.label = 1;
            if (awaitLoadingComplete(c162081) != obj2) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        str = (String) c162081.L$0;
        C8541r.m11034b(obj);
        AsyncJSCallbackInterface asyncJSCallbackInterface = this.asyncJSCallbackInterface;
        c162081.L$0 = null;
        c162081.label = 2;
        Object objCallAsyncJavaScriptRaw = asyncJSCallbackInterface.callAsyncJavaScriptRaw(str, c162081);
        return objCallAsyncJavaScriptRaw == obj2 ? obj2 : objCallAsyncJavaScriptRaw;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public Object evaluateJavascriptAsync(String str, Continuation<? super String> continuation) {
        C162091 c162091;
        if (continuation instanceof C162091) {
            c162091 = (C162091) continuation;
            int i10 = c162091.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c162091.label = i10 - Integer.MIN_VALUE;
            } else {
                c162091 = new C162091(continuation);
            }
        } else {
            c162091 = new C162091(continuation);
        }
        Object obj = c162091.result;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c162091.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c162091.L$0 = str;
            c162091.label = 1;
            if (awaitLoadingComplete(c162091) != obj2) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        str = (String) c162091.L$0;
        C8541r.m11034b(obj);
        c162091.L$0 = str;
        c162091.label = 2;
        final C18312g c18312g = new C18312g(C12957W.m16698c(c162091));
        this.androidWebView.evaluateJavascript(str, new ValueCallback() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$evaluateJavascriptAsync$2$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str2) {
                c18312g.resumeWith(str2);
            }
        });
        Object objM24333a = c18312g.m24333a();
        return objM24333a == obj2 ? obj2 : objM24333a;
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

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public View getView(Context context) {
        C19981l.m26525g(context, "context");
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
        C19981l.m26525g(data, "data");
        this.androidWebView.loadDataWithBaseURL(baseUrl != null ? baseUrl.toExternalForm() : null, C0002c.m10d(this.webContainerScripts.getScriptsAsHTMLTags(), data), mimeType, encoding, historyUrl != null ? historyUrl.toExternalForm() : null);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public void loadUrlWithAMSScripts(String url, Map<String, String> additionalHttpHeaders) {
        C19981l.m26525g(url, "url");
        C19981l.m26525g(additionalHttpHeaders, "additionalHttpHeaders");
        byte[] bytes = url.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        byte[] bArrEncode = Base64.encode(bytes, 8);
        C19981l.m26524f(bArrEncode, "encode(...)");
        this.androidWebView.loadUrl("amskit://".concat(C1732w.m2978w(bArrEncode)), additionalHttpHeaders);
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
    */
    public Object updateUserScripts(List<String> list, Continuation<? super Unit> continuation) {
        C162101 c162101;
        Iterator<String> it;
        String next;
        if (continuation instanceof C162101) {
            c162101 = (C162101) continuation;
            int i10 = c162101.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c162101.label = i10 - Integer.MIN_VALUE;
            } else {
                c162101 = new C162101(continuation);
            }
        } else {
            c162101 = new C162101(continuation);
        }
        Object obj = c162101.result;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c162101.label;
        if (i11 != 0) {
            if (i11 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) c162101.L$0;
                C8541r.m11034b(obj);
            }
            while (it.hasNext()) {
                next = it.next();
                c162101.L$0 = it;
                c162101.label = 2;
                if (evaluateJavascriptAsync(next, c162101) == obj2) {
                    return obj2;
                }
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        if (!this.webContainerScripts.replaceUserScripts(list)) {
            return Unit.f64582a;
        }
        c162101.label = 1;
        it = this.webContainerScripts.getUserScriptsOnly$AMSUIKit_release().iterator();
        while (it.hasNext()) {
            next = it.next();
            c162101.L$0 = it;
            c162101.label = 2;
            if (evaluateJavascriptAsync(next, c162101) == obj2) {
                return obj2;
            }
        }
        return Unit.f64582a;
    }
}
