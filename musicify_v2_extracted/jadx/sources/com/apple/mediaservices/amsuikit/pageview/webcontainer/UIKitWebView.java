package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import Gj.C1149a;
import Gj.C1150b;
import H.C1151a;
import Nj.C1699g;
import Nj.C1722s;
import Qj.C1822a0;
import Qj.j0;
import V0.C2558y;
import android.content.Context;
import android.view.View;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.EncodeOptions;
import com.apple.mediaservices.amskit.network.HTTPRequest;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewColor;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.IWebView;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import com.apple.mediaservices.amskit.webcontainers.WebJSRequest;
import com.apple.mediaservices.amskit.webcontainers.WebJSResponse;
import com.apple.mediaservices.amsuikit.pageview.sheets.LoadingViewKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebViewKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.utils.HTTPResourceType;
import com.apple.mediaservices.amsuikit.utils.HTTPResourceTypeKt;
import gk.AbstractC5005c;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p312p1.C5651c1;
import p506z0.C6994q;
import p506z0.C7012z0;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0001`BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J:\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001a2\"\u0010\u001e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0086@¢\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u0017H\u0096@¢\u0006\u0004\b&\u0010'J&\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b(\u0010)J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b+\u0010,J(\u00101\u001a\b\u0012\u0004\u0012\u00020#0\u00172\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/H\u0096@¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020#H\u0016¢\u0006\u0004\b3\u00104J\u001e\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00172\u0006\u00106\u001a\u000205H\u0096@¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020#H\u0016¢\u0006\u0004\b:\u00104J\u000f\u0010;\u001a\u00020#H\u0016¢\u0006\u0004\b;\u00104J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0017H\u0096@¢\u0006\u0004\b=\u0010'J$\u0010@\u001a\b\u0012\u0004\u0012\u00020#0\u00172\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00130>H\u0096@¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0013H\u0096@¢\u0006\u0004\bB\u0010'J\u000f\u0010C\u001a\u00020#H\u0017¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010ER\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bM\u0010NR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020#0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001c\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0019\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\\8G¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006a"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "LNj/G;", "scope", "LNj/N;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "webViewCompletable", "Lz0/q0;", "scrollYPx", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "webClientContext", "LQj/j0;", "LV0/y;", "tintColorHint", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "<init>", "(LNj/G;LNj/N;Lz0/q0;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;LQj/j0;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "function", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "arguments", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "replaceJSArguments", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "withWebView", "(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "paddingPx", "", "setTopPaddingPx", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitNextStablePresentationUpdate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callAsyncJavaScript", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "evaluateJavaScript", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "request", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "response", "loadRequest", "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setIsContentLoaded", "()V", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "jsRequest", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "sendJSRequest", "(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUpRefreshControl", "tearDownRefreshControl", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "takeSnapshot", "", "additionalScripts", "updateUserScripts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTint", "Render", "(Lz0/n;I)V", "LNj/G;", "LNj/N;", "getWebViewCompletable", "()LNj/N;", "Lz0/q0;", "getScrollYPx$AMSUIKit_release", "()Lz0/q0;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "getWebClientContext", "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "LQj/j0;", "getTintColorHint", "()LQj/j0;", "LNj/r;", "contentLoadedCompletable", "LNj/r;", "Lz0/t0;", "LY0/e;", "_graphicsLayer", "Lz0/t0;", "", "isContentLoaded", "()Z", "Lz0/D1;", "getWebViewState", "(Lz0/n;I)Lz0/D1;", "webViewState", "Companion", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitWebView extends UIKitView implements IWebView {
    private final InterfaceC7000t0<Y0.e> _graphicsLayer;
    private final Nj.r<Unit> contentLoadedCompletable;
    private final Nj.G scope;
    private final InterfaceC6995q0 scrollYPx;
    private final j0<C2558y> tintColorHint;
    private final WebClientContext webClientContext;
    private final Nj.N<IUIKitAndroidWebView> webViewCompletable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jl\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\r2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "applicationContext", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "webClientContext", "", "", "scripts", "LQj/j0;", "LV0/y;", "tintColorHint", "Ljava/lang/ref/WeakReference;", "activityContext", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "invoke", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final UIKitWebView invoke(Context applicationContext, Nj.G scope, WebClientContext webClientContext, List<String> scripts, j0<C2558y> tintColorHint, j0<WeakReference<Context>> activityContext, Bag bag, IViewEvents events) {
            kotlin.jvm.internal.l.g(applicationContext, "applicationContext");
            kotlin.jvm.internal.l.g(scope, "scope");
            kotlin.jvm.internal.l.g(webClientContext, "webClientContext");
            kotlin.jvm.internal.l.g(scripts, "scripts");
            kotlin.jvm.internal.l.g(tintColorHint, "tintColorHint");
            kotlin.jvm.internal.l.g(activityContext, "activityContext");
            kotlin.jvm.internal.l.g(bag, "bag");
            kotlin.jvm.internal.l.g(events, "events");
            C7012z0 c7012z0 = new C7012z0(0.0f);
            Xj.c cVar = Nj.Y.f13596a;
            return new UIKitWebView(scope, C1699g.a(scope, Uj.q.f22955a, null, new UIKitWebView$Companion$invoke$webViewCompletable$1(activityContext, applicationContext, webClientContext, scope, scripts, c7012z0, bag, null), 2), c7012z0, webClientContext, tintColorHint, events);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ Y0.e $graphicsLayer;

        public AnonymousClass2(Y0.e eVar) {
            this.$graphicsLayer = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Y0.e eVar, final X0.c drawWithContent) {
            kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
            drawWithContent.h1(O1.m.b(drawWithContent.c()), eVar, new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.c0
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    return UIKitWebView.AnonymousClass2.invoke$lambda$3$lambda$2$lambda$1(drawWithContent, (X0.e) obj);
                }
            });
            Y0.g.a(drawWithContent, eVar);
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(X0.c cVar, X0.e record) {
            kotlin.jvm.internal.l.g(record, "$this$record");
            cVar.Z1();
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final View invoke$lambda$5$lambda$4(IUIKitAndroidWebView iUIKitAndroidWebView, Context activityContext) {
            kotlin.jvm.internal.l.g(activityContext, "activityContext");
            return iUIKitAndroidWebView.getView(activityContext);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(IUIKitAndroidWebView iUIKitAndroidWebView, int i10, View it) {
            kotlin.jvm.internal.l.g(it, "it");
            iUIKitAndroidWebView.setXMLTheme(i10);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            final int lightModeXMLTheme;
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            long jM458getTintColor0d7_KjU = aMSUIKitTheme.getColorScheme(interfaceC6988n, 6).m458getTintColor0d7_KjU();
            C2558y c2558y = new C2558y(jM458getTintColor0d7_KjU);
            interfaceC6988n.P(-1633490746);
            boolean zC = interfaceC6988n.C(UIKitWebView.this) | interfaceC6988n.f(jM458getTintColor0d7_KjU);
            UIKitWebView uIKitWebView = UIKitWebView.this;
            Object objA = interfaceC6988n.A();
            Object obj = InterfaceC6988n.a.f86081a;
            if (zC || objA == obj) {
                objA = new UIKitWebView$Render$2$1$1(uIKitWebView, jM458getTintColor0d7_KjU, null);
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            p506z0.V.g(c2558y, (p308oi.p) objA, interfaceC6988n);
            final IUIKitAndroidWebView value = UIKitWebView.this.getWebViewState(interfaceC6988n, 0).getValue();
            if (value == null) {
                interfaceC6988n.P(756539543);
                LoadingViewKt.LoadingView(null, interfaceC6988n, 0, 1);
                interfaceC6988n.J();
            } else {
                interfaceC6988n.P(1977963972);
                if (aMSUIKitTheme.getColorScheme(interfaceC6988n, 6).getDarkTheme()) {
                    interfaceC6988n.P(1978074704);
                    lightModeXMLTheme = aMSUIKitTheme.getWebContainerTheme(interfaceC6988n, 6).getDarkModeXMLTheme();
                    interfaceC6988n.J();
                } else {
                    interfaceC6988n.P(1978183855);
                    lightModeXMLTheme = aMSUIKitTheme.getWebContainerTheme(interfaceC6988n, 6).getLightModeXMLTheme();
                    interfaceC6988n.J();
                }
                O0.i iVarA = C5651c1.a(O0.i.a.f14365a, "WebView");
                interfaceC6988n.P(5004770);
                boolean zC2 = interfaceC6988n.C(this.$graphicsLayer);
                Y0.e eVar = this.$graphicsLayer;
                Object objA2 = interfaceC6988n.A();
                if (zC2 || objA2 == obj) {
                    objA2 = new C4317h(eVar, 1);
                    interfaceC6988n.t(objA2);
                }
                interfaceC6988n.J();
                O0.i iVarC = S0.l.c(iVarA, (p308oi.l) objA2);
                interfaceC6988n.P(5004770);
                boolean zC3 = interfaceC6988n.C(value);
                Object objA3 = interfaceC6988n.A();
                if (zC3 || objA3 == obj) {
                    objA3 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.d0
                        @Override // p308oi.l
                        public final Object invoke(Object obj2) {
                            return UIKitWebView.AnonymousClass2.invoke$lambda$5$lambda$4(value, (Context) obj2);
                        }
                    };
                    interfaceC6988n.t(objA3);
                }
                p308oi.l lVar = (p308oi.l) objA3;
                interfaceC6988n.J();
                interfaceC6988n.P(-1633490746);
                boolean zC4 = interfaceC6988n.C(value) | interfaceC6988n.e(lightModeXMLTheme);
                Object objA4 = interfaceC6988n.A();
                if (zC4 || objA4 == obj) {
                    objA4 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.e0
                        @Override // p308oi.l
                        public final Object invoke(Object obj2) {
                            return UIKitWebView.AnonymousClass2.invoke$lambda$7$lambda$6(value, lightModeXMLTheme, (View) obj2);
                        }
                    };
                    interfaceC6988n.t(objA4);
                }
                interfaceC6988n.J();
                R1.e.b(lVar, iVarC, (p308oi.l) objA4, interfaceC6988n, 0, 0);
                interfaceC6988n.J();
            }
            UIKitWebView.this.RenderSubViews(interfaceC6988n, 0);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2", f = "UIKitWebView.kt", l = {BR.hasNext}, m = "invokeSuspend")
    public static final class C43002 extends p150gi.i implements p308oi.p<IUIKitAndroidWebView, Continuation<? super Expected<Unit>>, Object> {
        final /* synthetic */ String $js;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C43002(String str, Continuation<? super C43002> continuation) {
            super(2, continuation);
            this.$js = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(AMSAny aMSAny) {
            return Unit.f62964a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C43002 c43002 = new C43002(this.$js, continuation);
            c43002.L$0 = obj;
            return c43002;
        }

        @Override // p308oi.p
        public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super Expected<Unit>> continuation) {
            return ((C43002) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                p020ai.r.b(obj);
                IUIKitAndroidWebView iUIKitAndroidWebView = (IUIKitAndroidWebView) this.L$0;
                String str = this.$js;
                this.label = 1;
                obj = IUIKitAndroidWebViewKt.callAsyncJavaScript(iUIKitAndroidWebView, str, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return ExpectedKt.map((Expected) obj, new f0());
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", f = "UIKitWebView.kt", l = {BR.isActionDisabled}, m = "evaluateJavaScript")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitWebView.this.evaluateJavaScript(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2", f = "UIKitWebView.kt", l = {BR.normalScale}, m = "invokeSuspend")
    public static final class C43012 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super String>, Object> {
        int label;

        public C43012(Continuation<? super C43012> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UIKitWebView.this.new C43012(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super String> continuation) {
            return ((C43012) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1822a0 c1822a0 = new C1822a0(UIKitWebView.this.getTintColorHint());
                this.label = 1;
                obj = Q0.v(c1822a0, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return UIKitColorKt.m410toAMSCoreRGBHex8_81llA(((C2558y) obj).f23313a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", f = "UIKitWebView.kt", l = {BR.isCollaborative, BR.isPiP}, m = "loadRequest")
    public static final class C43021 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public C43021(Continuation<? super C43021> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitWebView.this.loadRequest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "webView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2", f = "UIKitWebView.kt", l = {}, m = "invokeSuspend")
    public static final class C43032 extends p150gi.i implements p308oi.p<IUIKitAndroidWebView, Continuation<? super Unit>, Object> {
        final /* synthetic */ HTTPRequest $request;
        final /* synthetic */ HTTPResponse $response;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C43032(HTTPResponse hTTPResponse, HTTPRequest hTTPRequest, Continuation<? super C43032> continuation) {
            super(2, continuation);
            this.$response = hTTPResponse;
            this.$request = hTTPRequest;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C43032 c43032 = new C43032(this.$response, this.$request, continuation);
            c43032.L$0 = obj;
            return c43032;
        }

        @Override // p308oi.p
        public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super Unit> continuation) {
            return ((C43032) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            IUIKitAndroidWebView iUIKitAndroidWebView = (IUIKitAndroidWebView) this.L$0;
            HTTPResponse hTTPResponse = this.$response;
            if (hTTPResponse == null) {
                Objects.toString(this.$request.getUrl());
                String externalForm = this.$request.getUrl().toExternalForm();
                kotlin.jvm.internal.l.f(externalForm, "toExternalForm(...)");
                Fj.i<Pair<String, String>> headers = this.$request.getHeaders();
                kotlin.jvm.internal.l.g(headers, "<this>");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Pair<String, String> pair : headers) {
                    linkedHashMap.put(pair.component1(), pair.component2());
                }
                iUIKitAndroidWebView.loadUrlWithAMSScripts(externalForm, p042bi.H.u(linkedHashMap));
            } else {
                String strW = Gj.w.w(hTTPResponse.getBody());
                Objects.toString(this.$request.getUrl());
                this.$response.getStatusCode();
                Gj.A.Q(strW);
                HTTPResourceType hTTPResourceTypeExtractResourceType = HTTPResourceTypeKt.extractResourceType(this.$response);
                iUIKitAndroidWebView.loadDataWithBaseURLWithAMSScripts(this.$response.getUrl(), strW, hTTPResourceTypeExtractResourceType.getMimeType(), hTTPResourceTypeExtractResourceType.getEncoding(), null);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "webView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2", f = "UIKitWebView.kt", l = {BR.isTabletPortrait}, m = "invokeSuspend")
    public static final class C43042 extends p150gi.i implements p308oi.p<IUIKitAndroidWebView, Continuation<? super Expected<WebJSResponse>>, Object> {
        final /* synthetic */ String $data;
        final /* synthetic */ WebJSRequest $jsRequest;
        final /* synthetic */ long $mark;
        final /* synthetic */ String $name;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C43042(String str, String str2, long j10, WebJSRequest webJSRequest, Continuation<? super C43042> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$data = str2;
            this.$mark = j10;
            this.$jsRequest = webJSRequest;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C43042 c43042 = new C43042(this.$name, this.$data, this.$mark, this.$jsRequest, continuation);
            c43042.L$0 = obj;
            return c43042;
        }

        @Override // p308oi.p
        public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super Expected<WebJSResponse>> continuation) {
            return ((C43042) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                p020ai.r.b(obj);
                IUIKitAndroidWebView iUIKitAndroidWebView = (IUIKitAndroidWebView) this.L$0;
                StringBuilder sb2 = new StringBuilder("return AMS.callService(");
                sb2.append(this.$name);
                sb2.append(", ");
                String strF = C1151a.f(sb2, this.$data, ')');
                this.label = 1;
                obj = iUIKitAndroidWebView.callAsyncJavaScriptRaw(strF, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            Expected expected = (Expected) obj;
            long j10 = this.$mark;
            if (!(expected instanceof Expected.Success)) {
                if (!(expected instanceof Expected.Failure)) {
                    throw new p020ai.n();
                }
                AMSException exception = ((Expected.Failure) expected).getException();
                Hj.a.u(Hj.f.a(j10));
                return Expected.INSTANCE.failure(exception);
            }
            AMSAny aMSAny = (AMSAny) ((Expected.Success) expected).getValue();
            long jA = Hj.f.a(this.$mark);
            WebJSResponse.Companion companion = WebJSResponse.INSTANCE;
            WebJSRequest webJSRequest = this.$jsRequest;
            String json$default = AMSAny.toJson$default(aMSAny, null, 1, null);
            kotlin.jvm.internal.l.g(json$default, "<this>");
            byte[] bytes = json$default.getBytes(C1150b.f5517b);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
            return companion.m368makeSxA4cEA(webJSRequest, bytes, jA);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2", f = "UIKitWebView.kt", l = {}, m = "invokeSuspend")
    public static final class C43052 extends p150gi.i implements p308oi.p<IUIKitAndroidWebView, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $paddingPx;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C43052(int i10, Continuation<? super C43052> continuation) {
            super(2, continuation);
            this.$paddingPx = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C43052 c43052 = new C43052(this.$paddingPx, continuation);
            c43052.L$0 = obj;
            return c43052;
        }

        @Override // p308oi.p
        public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super Unit> continuation) {
            return ((C43052) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            ((IUIKitAndroidWebView) this.L$0).setPadding(this.$paddingPx);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$takeSnapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", f = "UIKitWebView.kt", l = {BR.maskCornerRadiusTop}, m = "takeSnapshot")
    public static final class C43061 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public C43061(Continuation<? super C43061> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitWebView.this.takeSnapshot(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", f = "UIKitWebView.kt", l = {BR.navTabsHeight}, m = "updateUserScripts")
    public static final class C43071 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public C43071(Continuation<? super C43071> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitWebView.this.updateUserScripts(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2", f = "UIKitWebView.kt", l = {BR.navTabsHeight}, m = "invokeSuspend")
    public static final class C43082 extends p150gi.i implements p308oi.p<IUIKitAndroidWebView, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $additionalScripts;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C43082(List<String> list, Continuation<? super C43082> continuation) {
            super(2, continuation);
            this.$additionalScripts = list;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C43082 c43082 = new C43082(this.$additionalScripts, continuation);
            c43082.L$0 = obj;
            return c43082;
        }

        @Override // p308oi.p
        public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super Unit> continuation) {
            return ((C43082) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                p020ai.r.b(obj);
                IUIKitAndroidWebView iUIKitAndroidWebView = (IUIKitAndroidWebView) this.L$0;
                List<String> list = this.$additionalScripts;
                this.label = 1;
                if (iUIKitAndroidWebView.updateUserScripts(list, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "LNj/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2", f = "UIKitWebView.kt", l = {125, 126}, m = "invokeSuspend")
    public static final class C43092<R> extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super R>, Object> {
        final /* synthetic */ p308oi.p<IUIKitAndroidWebView, Continuation<? super R>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C43092(p308oi.p<? super IUIKitAndroidWebView, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super C43092> continuation) {
            super(2, continuation);
            this.$block = pVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UIKitWebView.this.new C43092(this.$block, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super R> continuation) {
            return ((C43092) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.N<IUIKitAndroidWebView> webViewCompletable = UIKitWebView.this.getWebViewCompletable();
                this.label = 1;
                obj = webViewCompletable.l(this);
                if (obj != aVar) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            p308oi.p<IUIKitAndroidWebView, Continuation<? super R>, Object> pVar = this.$block;
            this.label = 2;
            Object objInvoke = pVar.invoke((IUIKitAndroidWebView) obj, this);
            return objInvoke == aVar ? aVar : objInvoke;
        }
    }

    public /* synthetic */ UIKitWebView(Nj.G g10, Nj.N n10, InterfaceC6995q0 interfaceC6995q0, WebClientContext webClientContext, j0 j0Var, IViewEvents iViewEvents, int i10, C5263g c5263g) {
        this(g10, n10, interfaceC6995q0, webClientContext, j0Var, (i10 & 32) != 0 ? IViewEvents.INSTANCE : iViewEvents);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$5(UIKitWebView uIKitWebView, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        uIKitWebView.Render(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private final Expected<String> replaceJSArguments(String function, AMSAnyMap arguments) {
        EnumSet<EncodeOptions> enumSetOf = EnumSet.of(EncodeOptions.EncodeTimeAsEpochSeconds);
        kotlin.jvm.internal.l.f(enumSetOf, "of(...)");
        try {
            Iterator<T> it = gk.m.k(AbstractC5005c.f58899d.e(arguments.toJson(enumSetOf))).f58943a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                function = Gj.w.B(function, (String) entry.getKey(), ((gk.l) entry.getValue()).toString());
            }
            return Expected.INSTANCE.success(function);
        } catch (IllegalArgumentException e10) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "callAsyncJavaScript: JSON parsing failed", (String) null, e10, (AMSAnyMap) null, 40, (C5263g) null));
        }
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final UIKitWebView uIKitWebView;
        C6994q c6994qI = interfaceC6988n.i(-1962117345);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            uIKitWebView = this;
        } else {
            Y0.e eVarA = V0.N.a(c6994qI);
            c6994qI.P(-1633490746);
            boolean zC = c6994qI.C(this) | c6994qI.C(eVarA);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new UIKitWebView$Render$1$1(this, eVarA, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            Y0.i iVar = Y0.e.f26541y;
            p506z0.V.g(eVarA, (p308oi.p) objA, c6994qI);
            uIKitWebView = this;
            uIKitWebView.RenderFrame(null, H0.i.c(823132682, true, new AnonymousClass2(eVarA), c6994qI), c6994qI, ((i11 << 6) & 896) | 48, 1);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.b0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitWebView.Render$lambda$5(this.f52170a, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object awaitNextStablePresentationUpdate(Continuation<? super Expected<Unit>> continuation) {
        return Expected.INSTANCE.success(Unit.f62964a);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object callAsyncJavaScript(String str, AMSAnyMap aMSAnyMap, Continuation<? super Expected<Unit>> continuation) {
        Expected<String> expectedReplaceJSArguments = replaceJSArguments(str, aMSAnyMap);
        if (expectedReplaceJSArguments instanceof Expected.Success) {
            return withWebView(new C43002((String) ((Expected.Success) expectedReplaceJSArguments).getValue(), null), continuation);
        }
        if (!(expectedReplaceJSArguments instanceof Expected.Failure)) {
            throw new p020ai.n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) expectedReplaceJSArguments).getException());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object evaluateJavaScript(String str, Continuation<? super Expected<AMSAny>> continuation) throws Throwable {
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
        Object objWithWebView = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            p020ai.r.b(objWithWebView);
            UIKitWebView$evaluateJavaScript$result$1 uIKitWebView$evaluateJavaScript$result$1 = new UIKitWebView$evaluateJavaScript$result$1(str, null);
            anonymousClass1.label = 1;
            objWithWebView = withWebView(uIKitWebView$evaluateJavaScript$result$1, anonymousClass1);
            if (objWithWebView == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objWithWebView);
        }
        return AMSAny.INSTANCE.fromJson((String) objWithWebView);
    }

    /* JADX INFO: renamed from: getScrollYPx$AMSUIKit_release, reason: from getter */
    public final InterfaceC6995q0 getScrollYPx() {
        return this.scrollYPx;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object getTint(Continuation<? super String> continuation) {
        int i10 = Hj.a.f6551d;
        return Nj.S0.c(C1149a.u(2, Hj.c.SECONDS), new C43012(null), continuation);
    }

    public final j0<C2558y> getTintColorHint() {
        return this.tintColorHint;
    }

    public final WebClientContext getWebClientContext() {
        return this.webClientContext;
    }

    public final Nj.N<IUIKitAndroidWebView> getWebViewCompletable() {
        return this.webViewCompletable;
    }

    public final D1<IUIKitAndroidWebView> getWebViewState(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(671427981);
        Nj.N<IUIKitAndroidWebView> n10 = this.webViewCompletable;
        interfaceC6988n.P(5004770);
        boolean zC = interfaceC6988n.C(this);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zC || objA == obj) {
            objA = new UIKitWebView$webViewState$1$1(this, null);
            interfaceC6988n.t(objA);
        }
        p308oi.p pVar = (p308oi.p) objA;
        interfaceC6988n.J();
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            objA2 = C4.f.h(null);
            interfaceC6988n.t(objA2);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
        boolean zC2 = interfaceC6988n.C(pVar);
        Object objA3 = interfaceC6988n.A();
        if (zC2 || objA3 == obj) {
            objA3 = new w1(pVar, interfaceC7000t0, null);
            interfaceC6988n.t(objA3);
        }
        p506z0.V.g(n10, (p308oi.p) objA3, interfaceC6988n);
        interfaceC6988n.J();
        return interfaceC7000t0;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public boolean isContentLoaded() {
        return this.contentLoadedCompletable.z();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r5.l(r0) == r1) goto L21;
     */
    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadRequest(com.apple.mediaservices.amskit.network.HTTPRequest r6, com.apple.mediaservices.amskit.network.HTTPResponse r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43021
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.C43021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L53
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r8)
            goto L48
        L36:
            p020ai.r.b(r8)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2 r8 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2
            r2 = 0
            r8.<init>(r7, r6, r2)
            r0.label = r4
            java.lang.Object r6 = r5.withWebView(r8, r0)
            if (r6 != r1) goto L48
            goto L52
        L48:
            Nj.r<kotlin.Unit> r5 = r5.contentLoadedCompletable
            r0.label = r3
            java.lang.Object r5 = r5.l(r0)
            if (r5 != r1) goto L53
        L52:
            return r1
        L53:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.INSTANCE
            kotlin.Unit r6 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r5 = r5.success(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.loadRequest(com.apple.mediaservices.amskit.network.HTTPRequest, com.apple.mediaservices.amskit.network.HTTPResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object sendJSRequest(WebJSRequest webJSRequest, Continuation<? super Expected<WebJSResponse>> continuation) {
        long jA = Hj.e.a();
        AMSAny aMSAnyFromString = AMSAny.INSTANCE.fromString(webJSRequest.getService());
        EnumSet<EncodeOptions> enumSetOf = EnumSet.of(EncodeOptions.EncodeTimeAsEpochSeconds);
        kotlin.jvm.internal.l.f(enumSetOf, "of(...)");
        return withWebView(new C43042(aMSAnyFromString.toJson(enumSetOf), Gj.w.w(webJSRequest.getToJson()), jA, webJSRequest, null), continuation);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public void setIsContentLoaded() {
        this.contentLoadedCompletable.u(Unit.f62964a);
    }

    public final Object setTopPaddingPx(int i10, Continuation<? super Unit> continuation) throws Throwable {
        Object objWithWebView = withWebView(new C43052(i10, null), continuation);
        return objWithWebView == p129fi.a.COROUTINE_SUSPENDED ? objWithWebView : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object takeSnapshot(Continuation<? super Expected<IView>> continuation) {
        C43061 c43061;
        if (continuation instanceof C43061) {
            c43061 = (C43061) continuation;
            int i10 = c43061.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c43061.label = i10 - Integer.MIN_VALUE;
            } else {
                c43061 = new C43061(continuation);
            }
        } else {
            c43061 = new C43061(continuation);
        }
        Object objL = c43061.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c43061.label;
        V0.O o10 = null;
        try {
            if (i11 == 0) {
                p020ai.r.b(objL);
                Y0.e value = this._graphicsLayer.getValue();
                if (value != null) {
                    c43061.label = 1;
                    objL = value.l(c43061);
                    if (objL == aVar) {
                        return aVar;
                    }
                }
                IViewColor backgroundColor = getBackgroundColor();
                kotlin.jvm.internal.l.e(backgroundColor, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor");
                UIKitImageView uIKitImageView = new UIKitImageView(o10, (UIKitColor) backgroundColor, getFrame());
                uIKitImageView.toString();
                return Expected.INSTANCE.success(uIKitImageView);
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objL);
            V0.O o11 = (V0.O) objL;
            if (o11 != null && o11.g() > 0 && o11.e() > 0) {
                o10 = o11;
            }
        } catch (NullPointerException unused) {
        }
        IViewColor backgroundColor2 = getBackgroundColor();
        kotlin.jvm.internal.l.e(backgroundColor2, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor");
        UIKitImageView uIKitImageView2 = new UIKitImageView(o10, (UIKitColor) backgroundColor2, getFrame());
        uIKitImageView2.toString();
        return Expected.INSTANCE.success(uIKitImageView2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object updateUserScripts(List<String> list, Continuation<? super Expected<Unit>> continuation) {
        C43071 c43071;
        if (continuation instanceof C43071) {
            c43071 = (C43071) continuation;
            int i10 = c43071.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c43071.label = i10 - Integer.MIN_VALUE;
            } else {
                c43071 = new C43071(continuation);
            }
        } else {
            c43071 = new C43071(continuation);
        }
        Object obj = c43071.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c43071.label;
        if (i11 == 0) {
            p020ai.r.b(obj);
            C43082 c43082 = new C43082(list, null);
            c43071.label = 1;
            if (withWebView(c43082, c43071) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Expected.INSTANCE.success(Unit.f62964a);
    }

    public final <R> Object withWebView(p308oi.p<? super IUIKitAndroidWebView, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) throws Throwable {
        Nj.G g10 = this.scope;
        Xj.c cVar = Nj.Y.f13596a;
        Object objO = C1699g.a(g10, Uj.q.f22955a, null, new C43092(pVar, null), 2).O(continuation);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UIKitWebView(Nj.G scope, Nj.N<? extends IUIKitAndroidWebView> webViewCompletable, InterfaceC6995q0 scrollYPx, WebClientContext webClientContext, j0<C2558y> tintColorHint, IViewEvents events) {
        super(null, null, events, 3, null);
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(webViewCompletable, "webViewCompletable");
        kotlin.jvm.internal.l.g(scrollYPx, "scrollYPx");
        kotlin.jvm.internal.l.g(webClientContext, "webClientContext");
        kotlin.jvm.internal.l.g(tintColorHint, "tintColorHint");
        kotlin.jvm.internal.l.g(events, "events");
        this.scope = scope;
        this.webViewCompletable = webViewCompletable;
        this.scrollYPx = scrollYPx;
        this.webClientContext = webClientContext;
        this.tintColorHint = tintColorHint;
        this.contentLoadedCompletable = new C1722s();
        this._graphicsLayer = C4.f.h(null);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public void setUpRefreshControl() {
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public void tearDownRefreshControl() {
    }
}
