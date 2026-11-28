package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import android.view.View;
import bi.C10056H;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.playback.C13449BR;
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
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.pageview.sheets.LoadingViewKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebViewKt;
import com.apple.mediaservices.amsuikit.utils.HTTPResourceType;
import com.apple.mediaservices.amsuikit.utils.HTTPResourceTypeKt;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p128Fj.InterfaceC1460i;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p150H.C1787a;
import p151H0.C1853i;
import p169Hj.C2035a;
import p169Hj.C2039e;
import p169Hj.C2040f;
import p169Hj.EnumC2037c;
import p292Nj.C4076S0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4066N;
import p292Nj.InterfaceC4123r;
import p294O0.InterfaceC4280i;
import p295O1.C4299m;
import p355Qj.C4853a0;
import p355Qj.InterfaceC4871j0;
import p358R1.C4926e;
import p378S0.C5662l;
import p436Uj.C6890q;
import p438V0.C6968N;
import p438V0.C7017y;
import p438V0.InterfaceC6969O;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p496Xj.C7858c;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p498Y0.InterfaceC7884i;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21436c1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.C25633w1;
import p984z0.C25641z0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0001`BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J:\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001a2\"\u0010\u001e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0086@¢\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u0017H\u0096@¢\u0006\u0004\b&\u0010'J&\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b(\u0010)J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b+\u0010,J(\u00101\u001a\b\u0012\u0004\u0012\u00020#0\u00172\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/H\u0096@¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020#H\u0016¢\u0006\u0004\b3\u00104J\u001e\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00172\u0006\u00106\u001a\u000205H\u0096@¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020#H\u0016¢\u0006\u0004\b:\u00104J\u000f\u0010;\u001a\u00020#H\u0016¢\u0006\u0004\b;\u00104J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0017H\u0096@¢\u0006\u0004\b=\u0010'J$\u0010@\u001a\b\u0012\u0004\u0012\u00020#0\u00172\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00130>H\u0096@¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0013H\u0096@¢\u0006\u0004\bB\u0010'J\u000f\u0010C\u001a\u00020#H\u0017¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010ER\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bM\u0010NR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020#0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001c\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0019\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\\8G¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006a"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "LNj/G;", "scope", "LNj/N;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "webViewCompletable", "Lz0/q0;", "scrollYPx", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "webClientContext", "LQj/j0;", "LV0/y;", "tintColorHint", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "<init>", "(LNj/G;LNj/N;Lz0/q0;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;LQj/j0;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "function", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "arguments", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "replaceJSArguments", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "withWebView", "(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "paddingPx", "", "setTopPaddingPx", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitNextStablePresentationUpdate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callAsyncJavaScript", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "evaluateJavaScript", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "request", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "response", "loadRequest", "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setIsContentLoaded", "()V", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "jsRequest", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "sendJSRequest", "(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUpRefreshControl", "tearDownRefreshControl", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "takeSnapshot", "", "additionalScripts", "updateUserScripts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTint", "Render", "(Lz0/n;I)V", "LNj/G;", "LNj/N;", "getWebViewCompletable", "()LNj/N;", "Lz0/q0;", "getScrollYPx$AMSUIKit_release", "()Lz0/q0;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "getWebClientContext", "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "LQj/j0;", "getTintColorHint", "()LQj/j0;", "LNj/r;", "contentLoadedCompletable", "LNj/r;", "Lz0/t0;", "LY0/e;", "_graphicsLayer", "Lz0/t0;", "", "isContentLoaded", "()Z", "Lz0/D1;", "getWebViewState", "(Lz0/n;I)Lz0/D1;", "webViewState", "Companion", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitWebView extends UIKitView implements IWebView {
    private final InterfaceC25623t0<C7880e> _graphicsLayer;
    private final InterfaceC4123r<Unit> contentLoadedCompletable;
    private final InterfaceC4052G scope;
    private final InterfaceC25614q0 scrollYPx;
    private final InterfaceC4871j0<C7017y> tintColorHint;
    private final WebClientContext webClientContext;
    private final InterfaceC4066N<IUIKitAndroidWebView> webViewCompletable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jl\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\r2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "applicationContext", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "webClientContext", "", "", "scripts", "LQj/j0;", "LV0/y;", "tintColorHint", "Ljava/lang/ref/WeakReference;", "activityContext", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "invoke", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final UIKitWebView invoke(Context applicationContext, InterfaceC4052G scope, WebClientContext webClientContext, List<String> scripts, InterfaceC4871j0<C7017y> tintColorHint, InterfaceC4871j0<WeakReference<Context>> activityContext, Bag bag, IViewEvents events) {
            C19981l.m26525g(applicationContext, "applicationContext");
            C19981l.m26525g(scope, "scope");
            C19981l.m26525g(webClientContext, "webClientContext");
            C19981l.m26525g(scripts, "scripts");
            C19981l.m26525g(tintColorHint, "tintColorHint");
            C19981l.m26525g(activityContext, "activityContext");
            C19981l.m26525g(bag, "bag");
            C19981l.m26525g(events, "events");
            C25641z0 c25641z0 = new C25641z0(0.0f);
            C7858c c7858c = C4087Y.f13770a;
            return new UIKitWebView(scope, C4101g.m6219a(scope, C6890q.f23247a, null, new UIKitWebView$Companion$invoke$webViewCompletable$1(activityContext, applicationContext, webClientContext, scope, scripts, c25641z0, bag, null), 2), c25641z0, webClientContext, tintColorHint, events);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C161532 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ C7880e $graphicsLayer;

        public C161532(C7880e c7880e) {
            this.$graphicsLayer = c7880e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(C7880e c7880e, final InterfaceC7566c drawWithContent) {
            C19981l.m26525g(drawWithContent, "$this$drawWithContent");
            drawWithContent.mo10051h1(C4299m.m6494b(drawWithContent.mo10050c()), c7880e, new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.c0
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    return UIKitWebView.C161532.invoke$lambda$3$lambda$2$lambda$1(drawWithContent, (InterfaceC7568e) obj);
                }
            });
            C7882g.m10332a(drawWithContent, c7880e);
            return Unit.f64582a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(InterfaceC7566c interfaceC7566c, InterfaceC7568e record) {
            C19981l.m26525g(record, "$this$record");
            interfaceC7566c.mo10035Z1();
            return Unit.f64582a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final View invoke$lambda$5$lambda$4(IUIKitAndroidWebView iUIKitAndroidWebView, Context activityContext) {
            C19981l.m26525g(activityContext, "activityContext");
            return iUIKitAndroidWebView.getView(activityContext);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(IUIKitAndroidWebView iUIKitAndroidWebView, int i10, View it) {
            C19981l.m26525g(it, "it");
            iUIKitAndroidWebView.setXMLTheme(i10);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            final int lightModeXMLTheme;
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            long jM32763getTintColor0d7_KjU = aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32763getTintColor0d7_KjU();
            C7017y c7017y = new C7017y(jM32763getTintColor0d7_KjU);
            interfaceC25604n.mo31810P(-1633490746);
            boolean zMo31797C = interfaceC25604n.mo31797C(UIKitWebView.this) | interfaceC25604n.mo31816f(jM32763getTintColor0d7_KjU);
            UIKitWebView uIKitWebView = UIKitWebView.this;
            Object objMo31795A = interfaceC25604n.mo31795A();
            Object obj = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == obj) {
                objMo31795A = new UIKitWebView$Render$2$1$1(uIKitWebView, jM32763getTintColor0d7_KjU, null);
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C25555V.m31754g(c7017y, (InterfaceC21237p) objMo31795A, interfaceC25604n);
            final IUIKitAndroidWebView value = UIKitWebView.this.getWebViewState(interfaceC25604n, 0).getValue();
            if (value == null) {
                interfaceC25604n.mo31810P(756539543);
                LoadingViewKt.LoadingView(null, interfaceC25604n, 0, 1);
                interfaceC25604n.mo31804J();
            } else {
                interfaceC25604n.mo31810P(1977963972);
                if (aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getDarkTheme()) {
                    interfaceC25604n.mo31810P(1978074704);
                    lightModeXMLTheme = aMSUIKitTheme.getWebContainerTheme(interfaceC25604n, 6).getDarkModeXMLTheme();
                    interfaceC25604n.mo31804J();
                } else {
                    interfaceC25604n.mo31810P(1978183855);
                    lightModeXMLTheme = aMSUIKitTheme.getWebContainerTheme(interfaceC25604n, 6).getLightModeXMLTheme();
                    interfaceC25604n.mo31804J();
                }
                InterfaceC4280i interfaceC4280iM28181a = C21436c1.m28181a(InterfaceC4280i.a.f14547a, "WebView");
                interfaceC25604n.mo31810P(5004770);
                boolean zMo31797C2 = interfaceC25604n.mo31797C(this.$graphicsLayer);
                C7880e c7880e = this.$graphicsLayer;
                Object objMo31795A2 = interfaceC25604n.mo31795A();
                if (zMo31797C2 || objMo31795A2 == obj) {
                    objMo31795A2 = new C16184h(c7880e, 1);
                    interfaceC25604n.mo31830t(objMo31795A2);
                }
                interfaceC25604n.mo31804J();
                InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iM28181a, (InterfaceC21233l) objMo31795A2);
                interfaceC25604n.mo31810P(5004770);
                boolean zMo31797C3 = interfaceC25604n.mo31797C(value);
                Object objMo31795A3 = interfaceC25604n.mo31795A();
                if (zMo31797C3 || objMo31795A3 == obj) {
                    objMo31795A3 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.d0
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            return UIKitWebView.C161532.invoke$lambda$5$lambda$4(value, (Context) obj2);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A3);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A3;
                interfaceC25604n.mo31804J();
                interfaceC25604n.mo31810P(-1633490746);
                boolean zMo31797C4 = interfaceC25604n.mo31797C(value) | interfaceC25604n.mo31815e(lightModeXMLTheme);
                Object objMo31795A4 = interfaceC25604n.mo31795A();
                if (zMo31797C4 || objMo31795A4 == obj) {
                    objMo31795A4 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.e0
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            return UIKitWebView.C161532.invoke$lambda$7$lambda$6(value, lightModeXMLTheme, (View) obj2);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A4);
                }
                interfaceC25604n.mo31804J();
                C4926e.m7171b(interfaceC21233l, interfaceC4280iM8258c, (InterfaceC21233l) objMo31795A4, interfaceC25604n, 0, 0);
                interfaceC25604n.mo31804J();
            }
            UIKitWebView.this.RenderSubViews(interfaceC25604n, 0);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$callAsyncJavaScript$2", m24904f = "UIKitWebView.kt", m24905l = {C13449BR.hasNext}, m24906m = "invokeSuspend")
    public static final class C161542 extends AbstractC18781i implements InterfaceC21237p<IUIKitAndroidWebView, Continuation<? super Expected<Unit>>, Object> {
        final /* synthetic */ String $js;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C161542(String str, Continuation<? super C161542> continuation) {
            super(2, continuation);
            this.$js = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(AMSAny aMSAny) {
            return Unit.f64582a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C161542 c161542 = new C161542(this.$js, continuation);
            c161542.L$0 = obj;
            return c161542;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super Expected<Unit>> continuation) {
            return ((C161542) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IUIKitAndroidWebView iUIKitAndroidWebView = (IUIKitAndroidWebView) this.L$0;
                String str = this.$js;
                this.label = 1;
                obj = IUIKitAndroidWebViewKt.callAsyncJavaScript(iUIKitAndroidWebView, str, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return ExpectedKt.map((Expected) obj, new C16181f0());
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", m24904f = "UIKitWebView.kt", m24905l = {C13449BR.isActionDisabled}, m24906m = "evaluateJavaScript")
    public static final class C161551 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C161551(Continuation<? super C161551> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitWebView.this.evaluateJavaScript(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Ljava/lang/String;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$getTint$2", m24904f = "UIKitWebView.kt", m24905l = {C13449BR.normalScale}, m24906m = "invokeSuspend")
    public static final class C161562 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {
        int label;

        public C161562(Continuation<? super C161562> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UIKitWebView.this.new C161562(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
            return ((C161562) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4853a0 c4853a0 = new C4853a0(UIKitWebView.this.getTintColorHint());
                this.label = 1;
                obj = C12947Q0.m16692v(c4853a0, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return UIKitColorKt.m32715toAMSCoreRGBHex8_81llA(((C7017y) obj).f23614a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", m24904f = "UIKitWebView.kt", m24905l = {C13449BR.isCollaborative, C13449BR.isPiP}, m24906m = "loadRequest")
    public static final class C161571 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C161571(Continuation<? super C161571> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitWebView.this.loadRequest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m26487d2 = {"<anonymous>", "", "webView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2", m24904f = "UIKitWebView.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C161582 extends AbstractC18781i implements InterfaceC21237p<IUIKitAndroidWebView, Continuation<? super Unit>, Object> {
        final /* synthetic */ HTTPRequest $request;
        final /* synthetic */ HTTPResponse $response;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C161582(HTTPResponse hTTPResponse, HTTPRequest hTTPRequest, Continuation<? super C161582> continuation) {
            super(2, continuation);
            this.$response = hTTPResponse;
            this.$request = hTTPRequest;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C161582 c161582 = new C161582(this.$response, this.$request, continuation);
            c161582.L$0 = obj;
            return c161582;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super Unit> continuation) {
            return ((C161582) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            IUIKitAndroidWebView iUIKitAndroidWebView = (IUIKitAndroidWebView) this.L$0;
            HTTPResponse hTTPResponse = this.$response;
            if (hTTPResponse == null) {
                Objects.toString(this.$request.getUrl());
                String externalForm = this.$request.getUrl().toExternalForm();
                C19981l.m26524f(externalForm, "toExternalForm(...)");
                InterfaceC1460i<Pair<String, String>> headers = this.$request.getHeaders();
                C19981l.m26525g(headers, "<this>");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Pair<String, String> pair : headers) {
                    linkedHashMap.put(pair.component1(), pair.component2());
                }
                iUIKitAndroidWebView.loadUrlWithAMSScripts(externalForm, C10056H.m14326u(linkedHashMap));
            } else {
                String strM2978w = C1732w.m2978w(hTTPResponse.getBody());
                Objects.toString(this.$request.getUrl());
                this.$response.getStatusCode();
                C1708A.m2860Q(strM2978w);
                HTTPResourceType hTTPResourceTypeExtractResourceType = HTTPResourceTypeKt.extractResourceType(this.$response);
                iUIKitAndroidWebView.loadDataWithBaseURLWithAMSScripts(this.$response.getUrl(), strM2978w, hTTPResourceTypeExtractResourceType.getMimeType(), hTTPResourceTypeExtractResourceType.getEncoding(), null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "webView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$sendJSRequest$2", m24904f = "UIKitWebView.kt", m24905l = {C13449BR.isTabletPortrait}, m24906m = "invokeSuspend")
    public static final class C161592 extends AbstractC18781i implements InterfaceC21237p<IUIKitAndroidWebView, Continuation<? super Expected<WebJSResponse>>, Object> {
        final /* synthetic */ String $data;
        final /* synthetic */ WebJSRequest $jsRequest;
        final /* synthetic */ long $mark;
        final /* synthetic */ String $name;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C161592(String str, String str2, long j10, WebJSRequest webJSRequest, Continuation<? super C161592> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$data = str2;
            this.$mark = j10;
            this.$jsRequest = webJSRequest;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C161592 c161592 = new C161592(this.$name, this.$data, this.$mark, this.$jsRequest, continuation);
            c161592.L$0 = obj;
            return c161592;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super Expected<WebJSResponse>> continuation) {
            return ((C161592) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IUIKitAndroidWebView iUIKitAndroidWebView = (IUIKitAndroidWebView) this.L$0;
                StringBuilder sb2 = new StringBuilder("return AMS.callService(");
                sb2.append(this.$name);
                sb2.append(", ");
                String strM3020f = C1787a.m3020f(sb2, this.$data, ')');
                this.label = 1;
                obj = iUIKitAndroidWebView.callAsyncJavaScriptRaw(strM3020f, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            long j10 = this.$mark;
            if (!(expected instanceof Expected.Success)) {
                if (!(expected instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                AMSException exception = ((Expected.Failure) expected).getException();
                C2035a.m3380u(C2040f.m3388a(j10));
                return Expected.INSTANCE.failure(exception);
            }
            AMSAny aMSAny = (AMSAny) ((Expected.Success) expected).getValue();
            long jM3388a = C2040f.m3388a(this.$mark);
            WebJSResponse.Companion companion = WebJSResponse.INSTANCE;
            WebJSRequest webJSRequest = this.$jsRequest;
            String json$default = AMSAny.toJson$default(aMSAny, null, 1, null);
            C19981l.m26525g(json$default, "<this>");
            byte[] bytes = json$default.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            return companion.m32673makeSxA4cEA(webJSRequest, bytes, jM3388a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m26487d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$setTopPaddingPx$2", m24904f = "UIKitWebView.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C161602 extends AbstractC18781i implements InterfaceC21237p<IUIKitAndroidWebView, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $paddingPx;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C161602(int i10, Continuation<? super C161602> continuation) {
            super(2, continuation);
            this.$paddingPx = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C161602 c161602 = new C161602(this.$paddingPx, continuation);
            c161602.L$0 = obj;
            return c161602;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super Unit> continuation) {
            return ((C161602) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            ((IUIKitAndroidWebView) this.L$0).setPadding(this.$paddingPx);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$takeSnapshot$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", m24904f = "UIKitWebView.kt", m24905l = {C13449BR.maskCornerRadiusTop}, m24906m = "takeSnapshot")
    public static final class C161611 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C161611(Continuation<? super C161611> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitWebView.this.takeSnapshot(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView", m24904f = "UIKitWebView.kt", m24905l = {C13449BR.navTabsHeight}, m24906m = "updateUserScripts")
    public static final class C161621 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C161621(Continuation<? super C161621> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitWebView.this.updateUserScripts(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m26487d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$updateUserScripts$2", m24904f = "UIKitWebView.kt", m24905l = {C13449BR.navTabsHeight}, m24906m = "invokeSuspend")
    public static final class C161632 extends AbstractC18781i implements InterfaceC21237p<IUIKitAndroidWebView, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $additionalScripts;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C161632(List<String> list, Continuation<? super C161632> continuation) {
            super(2, continuation);
            this.$additionalScripts = list;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C161632 c161632 = new C161632(this.$additionalScripts, continuation);
            c161632.L$0 = obj;
            return c161632;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super Unit> continuation) {
            return ((C161632) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IUIKitAndroidWebView iUIKitAndroidWebView = (IUIKitAndroidWebView) this.L$0;
                List<String> list = this.$additionalScripts;
                this.label = 1;
                if (iUIKitAndroidWebView.updateUserScripts(list, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m26487d2 = {"R", "LNj/G;", "<anonymous>"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$withWebView$2", m24904f = "UIKitWebView.kt", m24905l = {125, 126}, m24906m = "invokeSuspend")
    public static final class C161642<R> extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super R>, Object> {
        final /* synthetic */ InterfaceC21237p<IUIKitAndroidWebView, Continuation<? super R>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C161642(InterfaceC21237p<? super IUIKitAndroidWebView, ? super Continuation<? super R>, ? extends Object> interfaceC21237p, Continuation<? super C161642> continuation) {
            super(2, continuation);
            this.$block = interfaceC21237p;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UIKitWebView.this.new C161642(this.$block, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super R> continuation) {
            return ((C161642) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4066N<IUIKitAndroidWebView> webViewCompletable = UIKitWebView.this.getWebViewCompletable();
                this.label = 1;
                obj = webViewCompletable.mo6171l(this);
                if (obj != enumC18475a) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            InterfaceC21237p<IUIKitAndroidWebView, Continuation<? super R>, Object> interfaceC21237p = this.$block;
            this.label = 2;
            Object objInvoke = interfaceC21237p.invoke((IUIKitAndroidWebView) obj, this);
            return objInvoke == enumC18475a ? enumC18475a : objInvoke;
        }
    }

    public /* synthetic */ UIKitWebView(InterfaceC4052G interfaceC4052G, InterfaceC4066N interfaceC4066N, InterfaceC25614q0 interfaceC25614q0, WebClientContext webClientContext, InterfaceC4871j0 interfaceC4871j0, IViewEvents iViewEvents, int i10, C19976g c19976g) {
        this(interfaceC4052G, interfaceC4066N, interfaceC25614q0, webClientContext, interfaceC4871j0, (i10 & 32) != 0 ? IViewEvents.INSTANCE : iViewEvents);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$5(UIKitWebView uIKitWebView, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitWebView.Render(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private final Expected<String> replaceJSArguments(String function, AMSAnyMap arguments) {
        EnumSet<EncodeOptions> enumSetOf = EnumSet.of(EncodeOptions.EncodeTimeAsEpochSeconds);
        C19981l.m26524f(enumSetOf, "of(...)");
        try {
            Iterator<T> it = C18818m.m25069k(AbstractC18808c.f60459d.m25054e(arguments.toJson(enumSetOf))).f60503a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                function = C1732w.m2970B(function, (String) entry.getKey(), ((AbstractC18817l) entry.getValue()).toString());
            }
            return Expected.INSTANCE.success(function);
        } catch (IllegalArgumentException e10) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "callAsyncJavaScript: JSON parsing failed", (String) null, e10, (AMSAnyMap) null, 40, (C19976g) null));
        }
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final UIKitWebView uIKitWebView;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1962117345);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            uIKitWebView = this;
        } else {
            C7880e c7880eM9359a = C6968N.m9359a(c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1633490746);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31797C(c7880eM9359a);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new UIKitWebView$Render$1$1(this, c7880eM9359a, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC7884i interfaceC7884i = C7880e.f26895y;
            C25555V.m31754g(c7880eM9359a, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            uIKitWebView = this;
            uIKitWebView.RenderFrame(null, C1853i.m3073c(823132682, true, new C161532(c7880eM9359a), c25613qMo31819i), c25613qMo31819i, ((i11 << 6) & 896) | 48, 1);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.b0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitWebView.Render$lambda$5(this.f53583a, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object awaitNextStablePresentationUpdate(Continuation<? super Expected<Unit>> continuation) {
        return Expected.INSTANCE.success(Unit.f64582a);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object callAsyncJavaScript(String str, AMSAnyMap aMSAnyMap, Continuation<? super Expected<Unit>> continuation) {
        Expected<String> expectedReplaceJSArguments = replaceJSArguments(str, aMSAnyMap);
        if (expectedReplaceJSArguments instanceof Expected.Success) {
            return withWebView(new C161542((String) ((Expected.Success) expectedReplaceJSArguments).getValue(), null), continuation);
        }
        if (!(expectedReplaceJSArguments instanceof Expected.Failure)) {
            throw new C8537n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) expectedReplaceJSArguments).getException());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object evaluateJavaScript(String str, Continuation<? super Expected<AMSAny>> continuation) throws Throwable {
        C161551 c161551;
        if (continuation instanceof C161551) {
            c161551 = (C161551) continuation;
            int i10 = c161551.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c161551.label = i10 - Integer.MIN_VALUE;
            } else {
                c161551 = new C161551(continuation);
            }
        } else {
            c161551 = new C161551(continuation);
        }
        Object objWithWebView = c161551.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c161551.label;
        if (i11 == 0) {
            C8541r.m11034b(objWithWebView);
            UIKitWebView$evaluateJavaScript$result$1 uIKitWebView$evaluateJavaScript$result$1 = new UIKitWebView$evaluateJavaScript$result$1(str, null);
            c161551.label = 1;
            objWithWebView = withWebView(uIKitWebView$evaluateJavaScript$result$1, c161551);
            if (objWithWebView == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objWithWebView);
        }
        return AMSAny.INSTANCE.fromJson((String) objWithWebView);
    }

    /* JADX INFO: renamed from: getScrollYPx$AMSUIKit_release, reason: from getter */
    public final InterfaceC25614q0 getScrollYPx() {
        return this.scrollYPx;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object getTint(Continuation<? super String> continuation) {
        int i10 = C2035a.f6615d;
        return C4076S0.m6184c(C1710a.m2907u(2, EnumC2037c.SECONDS), new C161562(null), continuation);
    }

    public final InterfaceC4871j0<C7017y> getTintColorHint() {
        return this.tintColorHint;
    }

    public final WebClientContext getWebClientContext() {
        return this.webClientContext;
    }

    public final InterfaceC4066N<IUIKitAndroidWebView> getWebViewCompletable() {
        return this.webViewCompletable;
    }

    public final InterfaceC25516D1<IUIKitAndroidWebView> getWebViewState(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(671427981);
        InterfaceC4066N<IUIKitAndroidWebView> interfaceC4066N = this.webViewCompletable;
        interfaceC25604n.mo31810P(5004770);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31797C || objMo31795A == obj) {
            objMo31795A = new UIKitWebView$webViewState$1$1(this, null);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A;
        interfaceC25604n.mo31804J();
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            objMo31795A2 = C0558f.m1093h(null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
        boolean zMo31797C2 = interfaceC25604n.mo31797C(interfaceC21237p);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A3 == obj) {
            objMo31795A3 = new C25633w1(interfaceC21237p, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        C25555V.m31754g(interfaceC4066N, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
        interfaceC25604n.mo31804J();
        return interfaceC25623t0;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public boolean isContentLoaded() {
        return this.contentLoadedCompletable.mo6136z();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r5.mo6171l(r0) == r1) goto L21;
     */
    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object loadRequest(HTTPRequest hTTPRequest, HTTPResponse hTTPResponse, Continuation<? super Expected<Unit>> continuation) {
        C161571 c161571;
        if (continuation instanceof C161571) {
            c161571 = (C161571) continuation;
            int i10 = c161571.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c161571.label = i10 - Integer.MIN_VALUE;
            } else {
                c161571 = new C161571(continuation);
            }
        } else {
            c161571 = new C161571(continuation);
        }
        Object obj = c161571.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c161571.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C161582 c161582 = new C161582(hTTPResponse, hTTPRequest, null);
            c161571.label = 1;
            if (withWebView(c161582, c161571) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Expected.INSTANCE.success(Unit.f64582a);
        InterfaceC4123r<Unit> interfaceC4123r = this.contentLoadedCompletable;
        c161571.label = 2;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object sendJSRequest(WebJSRequest webJSRequest, Continuation<? super Expected<WebJSResponse>> continuation) {
        long jM3387a = C2039e.m3387a();
        AMSAny aMSAnyFromString = AMSAny.INSTANCE.fromString(webJSRequest.getService());
        EnumSet<EncodeOptions> enumSetOf = EnumSet.of(EncodeOptions.EncodeTimeAsEpochSeconds);
        C19981l.m26524f(enumSetOf, "of(...)");
        return withWebView(new C161592(aMSAnyFromString.toJson(enumSetOf), C1732w.m2978w(webJSRequest.getToJson()), jM3387a, webJSRequest, null), continuation);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public void setIsContentLoaded() {
        this.contentLoadedCompletable.m6253u(Unit.f64582a);
    }

    public final Object setTopPaddingPx(int i10, Continuation<? super Unit> continuation) throws Throwable {
        Object objWithWebView = withWebView(new C161602(i10, null), continuation);
        return objWithWebView == EnumC18475a.COROUTINE_SUSPENDED ? objWithWebView : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object takeSnapshot(Continuation<? super Expected<IView>> continuation) {
        C161611 c161611;
        if (continuation instanceof C161611) {
            c161611 = (C161611) continuation;
            int i10 = c161611.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c161611.label = i10 - Integer.MIN_VALUE;
            } else {
                c161611 = new C161611(continuation);
            }
        } else {
            c161611 = new C161611(continuation);
        }
        Object objM10331l = c161611.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c161611.label;
        InterfaceC6969O interfaceC6969O = null;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM10331l);
                C7880e value = this._graphicsLayer.getValue();
                if (value != null) {
                    c161611.label = 1;
                    objM10331l = value.m10331l(c161611);
                    if (objM10331l == enumC18475a) {
                        return enumC18475a;
                    }
                }
                IViewColor backgroundColor = getBackgroundColor();
                C19981l.m26523e(backgroundColor, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor");
                UIKitImageView uIKitImageView = new UIKitImageView(interfaceC6969O, (UIKitColor) backgroundColor, getFrame());
                uIKitImageView.toString();
                return Expected.INSTANCE.success(uIKitImageView);
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM10331l);
            InterfaceC6969O interfaceC6969O2 = (InterfaceC6969O) objM10331l;
            if (interfaceC6969O2 != null && interfaceC6969O2.mo9361g() > 0 && interfaceC6969O2.mo9360e() > 0) {
                interfaceC6969O = interfaceC6969O2;
            }
        } catch (NullPointerException unused) {
        }
        IViewColor backgroundColor2 = getBackgroundColor();
        C19981l.m26523e(backgroundColor2, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor");
        UIKitImageView uIKitImageView2 = new UIKitImageView(interfaceC6969O, (UIKitColor) backgroundColor2, getFrame());
        uIKitImageView2.toString();
        return Expected.INSTANCE.success(uIKitImageView2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public Object updateUserScripts(List<String> list, Continuation<? super Expected<Unit>> continuation) {
        C161621 c161621;
        if (continuation instanceof C161621) {
            c161621 = (C161621) continuation;
            int i10 = c161621.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c161621.label = i10 - Integer.MIN_VALUE;
            } else {
                c161621 = new C161621(continuation);
            }
        } else {
            c161621 = new C161621(continuation);
        }
        Object obj = c161621.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c161621.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C161632 c161632 = new C161632(list, null);
            c161621.label = 1;
            if (withWebView(c161632, c161621) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Expected.INSTANCE.success(Unit.f64582a);
    }

    public final <R> Object withWebView(InterfaceC21237p<? super IUIKitAndroidWebView, ? super Continuation<? super R>, ? extends Object> interfaceC21237p, Continuation<? super R> continuation) throws Throwable {
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        Object objM6278O = C4101g.m6219a(interfaceC4052G, C6890q.f23247a, null, new C161642(interfaceC21237p, null), 2).m6278O(continuation);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6278O;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UIKitWebView(InterfaceC4052G scope, InterfaceC4066N<? extends IUIKitAndroidWebView> webViewCompletable, InterfaceC25614q0 scrollYPx, WebClientContext webClientContext, InterfaceC4871j0<C7017y> tintColorHint, IViewEvents events) {
        super(null, null, events, 3, null);
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(webViewCompletable, "webViewCompletable");
        C19981l.m26525g(scrollYPx, "scrollYPx");
        C19981l.m26525g(webClientContext, "webClientContext");
        C19981l.m26525g(tintColorHint, "tintColorHint");
        C19981l.m26525g(events, "events");
        this.scope = scope;
        this.webViewCompletable = webViewCompletable;
        this.scrollYPx = scrollYPx;
        this.webClientContext = webClientContext;
        this.tintColorHint = tintColorHint;
        this.contentLoadedCompletable = new C4125s();
        this._graphicsLayer = C0558f.m1093h(null);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public void setUpRefreshControl() {
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebView
    public void tearDownRefreshControl() {
    }
}
