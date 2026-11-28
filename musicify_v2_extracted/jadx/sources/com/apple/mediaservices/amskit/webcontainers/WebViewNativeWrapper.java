package com.apple.mediaservices.amskit.webcontainers;

import Fj.t;
import Nj.G;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.bindings.AMSAnyImplTask;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import com.apple.mediaservices.amskit.bindings.AndroidWebView;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl;
import com.apple.mediaservices.amskit.bindings.ExpectedIView;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.ExpectedString;
import com.apple.mediaservices.amskit.bindings.ExpectedUnit;
import com.apple.mediaservices.amskit.bindings.ExpectedWebJSResponse;
import com.apple.mediaservices.amskit.bindings.HTTPRequest;
import com.apple.mediaservices.amskit.bindings.HTTPResponse;
import com.apple.mediaservices.amskit.bindings.IViewBase;
import com.apple.mediaservices.amskit.bindings.IViewTask;
import com.apple.mediaservices.amskit.bindings.StringTask;
import com.apple.mediaservices.amskit.bindings.StringVector;
import com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt;
import com.apple.mediaservices.amskit.bindings.TaskKt;
import com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import com.apple.mediaservices.amskit.bindings.WebJSResponseTask;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010$J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b1\u0010.J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u001f\u0010<\u001a\u00020;2\u0006\u00108\u001a\u00020+2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010\u000bJ\u0017\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u000209H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\rH\u0016¢\u0006\u0004\bI\u00100J\u000f\u0010J\u001a\u00020\rH\u0016¢\u0006\u0004\bJ\u00100J\u000f\u0010K\u001a\u00020\rH\u0016¢\u0006\u0004\bK\u00100J\u000f\u0010L\u001a\u00020FH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010T\u001a\u00020S2\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bT\u0010UJ!\u0010Z\u001a\u00020F2\u0006\u0010W\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u000209H\u0016¢\u0006\u0004\b\\\u0010]J\u001f\u0010a\u001a\u00020F2\u0006\u0010^\u001a\u00020\t2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020d2\u0006\u0010c\u001a\u00020\tH\u0016¢\u0006\u0004\be\u0010fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010j\u001a\u0004\bk\u0010l¨\u0006m"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;", "Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;", "Lcom/apple/mediaservices/amskit/bindings/IViewBase;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "view", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;LNj/G;)V", "", "getAccessibilityIdentifier", "()Ljava/lang/String;", AMSStableIdentifier.COLUMN_IDENTIFIER, "", "setAccessibilityIdentifier", "(Ljava/lang/String;)V", "", "alpha", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "animationDuration", "setAlpha", "(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/bindings/IViewColor;", TtmlNode.ATTR_TTS_COLOR, "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V", "Lcom/apple/mediaservices/amskit/bindings/StringTask;", "getTintColor", "()Lcom/apple/mediaservices/amskit/bindings/StringTask;", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "getFrame", "()Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "", "getEdgesPropagatingSafeAreaInsetsToSubviews", "()B", "edges", "setEdgesPropagatingSafeAreaInsetsToSubviews", "(B)V", TtmlNode.TAG_STYLE, "setUserInterfaceStyle", "getUserInterfaceStyle", "Lcom/apple/mediaservices/amskit/bindings/IView;", "subview", "addSubview", "(Lcom/apple/mediaservices/amskit/bindings/IView;)V", "removeFromSuperview", "()V", "bringSubviewToFront", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "getJVMView", "()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "getWindow", "()Lcom/apple/mediaservices/amskit/bindings/IWindow;", "v", "", "animated", "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "present", "(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "dismiss", "(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "debugDescription", "fromRoot", "getViewHierarchyString", "(Z)Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/bindings/StringVector;", "additionalScripts", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "updateUserScripts", "(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "tearDownRefreshControl", "setUpRefreshControl", "setIsContentLoaded", "awaitNextStablePresentationUpdate", "()Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "Lcom/apple/mediaservices/amskit/bindings/IViewTask;", "takeSnapshot", "()Lcom/apple/mediaservices/amskit/bindings/IViewTask;", "Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;", "jsRequest", "Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask;", "sendJSRequest", "(Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;)Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask;", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "request", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "response", "loadRequest", "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "getIsContentLoaded", "()Z", "function", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "arguments", "callAsyncJavaScript", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "script", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "evaluateJavaScript", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "LNj/G;", "getScope", "()LNj/G;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class WebViewNativeWrapper extends AndroidWebView implements IViewBase {
    private final G scope;
    private final IWebView view;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$awaitNextStablePresentationUpdate$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$awaitNextStablePresentationUpdate$1", f = "IWebView.kt", l = {BR.hideSchedule}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ UnitTask.Completable $task;
        int label;
        final /* synthetic */ WebViewNativeWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UnitTask.Completable completable, WebViewNativeWrapper webViewNativeWrapper, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$task = completable;
            this.this$0 = webViewNativeWrapper;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$task, this.this$0, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ExpectedUnit expectedUnit;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Expected.Companion companion = Expected.INSTANCE;
                    IWebView view = this.this$0.getView();
                    this.label = 1;
                    obj = view.awaitNextStablePresentationUpdate(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Expected expected = (Expected) obj;
                if (expected instanceof Expected.Failure) {
                    expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
                } else {
                    if (!(expected instanceof Expected.Success)) {
                        throw new n();
                    }
                    expectedUnit = new ExpectedUnit((Unit) ((Expected.Success) expected).getValue());
                }
            } catch (Throwable th2) {
                expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedUnit);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$callAsyncJavaScript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$callAsyncJavaScript$1", f = "IWebView.kt", l = {BR.isLyricRtl}, m = "invokeSuspend")
    public static final class C42621 extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AMSAnyMapImpl $arguments;
        final /* synthetic */ String $function;
        final /* synthetic */ UnitTask.Completable $task;
        int label;
        final /* synthetic */ WebViewNativeWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42621(UnitTask.Completable completable, WebViewNativeWrapper webViewNativeWrapper, String str, AMSAnyMapImpl aMSAnyMapImpl, Continuation<? super C42621> continuation) {
            super(2, continuation);
            this.$task = completable;
            this.this$0 = webViewNativeWrapper;
            this.$function = str;
            this.$arguments = aMSAnyMapImpl;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42621(this.$task, this.this$0, this.$function, this.$arguments, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ExpectedUnit expectedUnit;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Expected.Companion companion = Expected.INSTANCE;
                    WebViewNativeWrapper webViewNativeWrapper = this.this$0;
                    String str = this.$function;
                    AMSAnyMapImpl aMSAnyMapImpl = this.$arguments;
                    IWebView view = webViewNativeWrapper.getView();
                    AMSAnyMap aMSAnyMapWrap = aMSAnyMapImpl.wrap();
                    this.label = 1;
                    obj = view.callAsyncJavaScript(str, aMSAnyMapWrap, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Expected expected = (Expected) obj;
                if (expected instanceof Expected.Failure) {
                    expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
                } else {
                    if (!(expected instanceof Expected.Success)) {
                        throw new n();
                    }
                    expectedUnit = new ExpectedUnit((Unit) ((Expected.Success) expected).getValue());
                }
            } catch (Throwable th2) {
                expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedUnit);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42621) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$evaluateJavaScript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$evaluateJavaScript$1", f = "IWebView.kt", l = {BR.isSeeAllInvisible}, m = "invokeSuspend")
    public static final class C42631 extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $script;
        final /* synthetic */ AMSAnyImplTask.Completable $task;
        int label;
        final /* synthetic */ WebViewNativeWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42631(AMSAnyImplTask.Completable completable, WebViewNativeWrapper webViewNativeWrapper, String str, Continuation<? super C42631> continuation) {
            super(2, continuation);
            this.$task = completable;
            this.this$0 = webViewNativeWrapper;
            this.$script = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42631(this.$task, this.this$0, this.$script, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ExpectedAMSAnyImpl expectedAMSAnyImpl;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Expected.Companion companion = Expected.INSTANCE;
                    WebViewNativeWrapper webViewNativeWrapper = this.this$0;
                    String str = this.$script;
                    IWebView view = webViewNativeWrapper.getView();
                    this.label = 1;
                    obj = view.evaluateJavaScript(str, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Expected map = ExpectedKt.map((Expected) obj, new j());
                if (map instanceof Expected.Failure) {
                    expectedAMSAnyImpl = new ExpectedAMSAnyImpl(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
                } else {
                    if (!(map instanceof Expected.Success)) {
                        throw new n();
                    }
                    expectedAMSAnyImpl = new ExpectedAMSAnyImpl((AMSAnyImpl) ((Expected.Success) map).getValue());
                }
            } catch (Throwable th2) {
                expectedAMSAnyImpl = new ExpectedAMSAnyImpl(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedAMSAnyImpl);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42631) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$getTintColor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$getTintColor$1", f = "IWebView.kt", l = {105}, m = "invokeSuspend")
    public static final class C42641 extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ StringTask.Completable $task;
        Object L$0;
        int label;
        final /* synthetic */ WebViewNativeWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42641(StringTask.Completable completable, WebViewNativeWrapper webViewNativeWrapper, Continuation<? super C42641> continuation) {
            super(2, continuation);
            this.$task = completable;
            this.this$0 = webViewNativeWrapper;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42641(this.$task, this.this$0, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            StringTask.Completable completable;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                StringTask.Completable completable2 = this.$task;
                IWebView view = this.this$0.getView();
                this.L$0 = completable2;
                this.label = 1;
                Object tint = view.getTint(this);
                if (tint == aVar) {
                    return aVar;
                }
                obj = tint;
                completable = completable2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                completable = (StringTask.Completable) this.L$0;
                r.b(obj);
            }
            completable.complete(new ExpectedString((String) obj));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42641) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$loadRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$loadRequest$1", f = "IWebView.kt", l = {BR.isExplanationVisible}, m = "invokeSuspend")
    public static final class C42651 extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ HTTPRequest $request;
        final /* synthetic */ HTTPResponse $response;
        final /* synthetic */ UnitTask.Completable $task;
        int label;
        final /* synthetic */ WebViewNativeWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42651(HTTPRequest hTTPRequest, HTTPResponse hTTPResponse, UnitTask.Completable completable, WebViewNativeWrapper webViewNativeWrapper, Continuation<? super C42651> continuation) {
            super(2, continuation);
            this.$request = hTTPRequest;
            this.$response = hTTPResponse;
            this.$task = completable;
            this.this$0 = webViewNativeWrapper;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42651(this.$request, this.$response, this.$task, this.this$0, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ExpectedUnit expectedUnit;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    com.apple.mediaservices.amskit.network.HTTPRequest hTTPRequest = new com.apple.mediaservices.amskit.network.HTTPRequest(this.$request);
                    HTTPResponse hTTPResponse = this.$response;
                    com.apple.mediaservices.amskit.network.HTTPResponse hTTPResponse2 = (hTTPResponse == null || hTTPResponse.isNull()) ? null : new com.apple.mediaservices.amskit.network.HTTPResponse(this.$response);
                    Expected.Companion companion = Expected.INSTANCE;
                    IWebView view = this.this$0.getView();
                    this.label = 1;
                    obj = view.loadRequest(hTTPRequest, hTTPResponse2, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Expected expected = (Expected) obj;
                if (expected instanceof Expected.Failure) {
                    expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
                } else {
                    if (!(expected instanceof Expected.Success)) {
                        throw new n();
                    }
                    expectedUnit = new ExpectedUnit((Unit) ((Expected.Success) expected).getValue());
                }
            } catch (Throwable th2) {
                expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedUnit);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42651) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$sendJSRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$sendJSRequest$1", f = "IWebView.kt", l = {BR.invitee_first_name}, m = "invokeSuspend")
    public static final class C42661 extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.WebJSRequest $jsRequest;
        final /* synthetic */ WebJSResponseTask.Completable $task;
        int label;
        final /* synthetic */ WebViewNativeWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42661(WebJSResponseTask.Completable completable, WebViewNativeWrapper webViewNativeWrapper, com.apple.mediaservices.amskit.bindings.WebJSRequest webJSRequest, Continuation<? super C42661> continuation) {
            super(2, continuation);
            this.$task = completable;
            this.this$0 = webViewNativeWrapper;
            this.$jsRequest = webJSRequest;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42661(this.$task, this.this$0, this.$jsRequest, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ExpectedWebJSResponse expectedWebJSResponse;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Expected.Companion companion = Expected.INSTANCE;
                    WebViewNativeWrapper webViewNativeWrapper = this.this$0;
                    com.apple.mediaservices.amskit.bindings.WebJSRequest webJSRequest = this.$jsRequest;
                    IWebView view = webViewNativeWrapper.getView();
                    WebJSRequest webJSRequest2 = new WebJSRequest(webJSRequest);
                    this.label = 1;
                    obj = view.sendJSRequest(webJSRequest2, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Expected map = ExpectedKt.map((Expected) obj, new k());
                if (map instanceof Expected.Failure) {
                    expectedWebJSResponse = new ExpectedWebJSResponse(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
                } else {
                    if (!(map instanceof Expected.Success)) {
                        throw new n();
                    }
                    expectedWebJSResponse = new ExpectedWebJSResponse((com.apple.mediaservices.amskit.bindings.WebJSResponse) ((Expected.Success) map).getValue());
                }
            } catch (Throwable th2) {
                expectedWebJSResponse = new ExpectedWebJSResponse(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedWebJSResponse);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42661) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$takeSnapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$takeSnapshot$1", f = "IWebView.kt", l = {BR.iconDrawable}, m = "invokeSuspend")
    public static final class C42671 extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IViewTask.Completable $task;
        int label;
        final /* synthetic */ WebViewNativeWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42671(IViewTask.Completable completable, WebViewNativeWrapper webViewNativeWrapper, Continuation<? super C42671> continuation) {
            super(2, continuation);
            this.$task = completable;
            this.this$0 = webViewNativeWrapper;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42671(this.$task, this.this$0, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ExpectedIView expectedIView;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Expected.Companion companion = Expected.INSTANCE;
                    IWebView view = this.this$0.getView();
                    this.label = 1;
                    obj = view.takeSnapshot(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Expected map = ExpectedKt.map((Expected) obj, new l());
                if (map instanceof Expected.Failure) {
                    expectedIView = new ExpectedIView(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
                } else {
                    if (!(map instanceof Expected.Success)) {
                        throw new n();
                    }
                    expectedIView = new ExpectedIView((com.apple.mediaservices.amskit.bindings.IView) ((Expected.Success) map).getValue());
                }
            } catch (Throwable th2) {
                expectedIView = new ExpectedIView(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedIView);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42671) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$updateUserScripts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$updateUserScripts$1", f = "IWebView.kt", l = {BR.foregroundDrawable}, m = "invokeSuspend")
    public static final class C42681 extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ StringVector $additionalScripts;
        final /* synthetic */ UnitTask.Completable $task;
        int label;
        final /* synthetic */ WebViewNativeWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42681(UnitTask.Completable completable, WebViewNativeWrapper webViewNativeWrapper, StringVector stringVector, Continuation<? super C42681> continuation) {
            super(2, continuation);
            this.$task = completable;
            this.this$0 = webViewNativeWrapper;
            this.$additionalScripts = stringVector;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42681(this.$task, this.this$0, this.$additionalScripts, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ExpectedUnit expectedUnit;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Expected.Companion companion = Expected.INSTANCE;
                    WebViewNativeWrapper webViewNativeWrapper = this.this$0;
                    StringVector stringVector = this.$additionalScripts;
                    IWebView view = webViewNativeWrapper.getView();
                    List<String> listM = t.M(StringVectorUtilsKt.asSequence(stringVector));
                    this.label = 1;
                    obj = view.updateUserScripts(listM, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Expected expected = (Expected) obj;
                if (expected instanceof Expected.Failure) {
                    expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
                } else {
                    if (!(expected instanceof Expected.Success)) {
                        throw new n();
                    }
                    expectedUnit = new ExpectedUnit((Unit) ((Expected.Success) expected).getValue());
                }
            } catch (Throwable th2) {
                expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedUnit);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42681) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public WebViewNativeWrapper(IWebView view, G scope) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(scope, "scope");
        this.view = view;
        this.scope = scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void addSubview(com.apple.mediaservices.amskit.bindings.IView subview) {
        kotlin.jvm.internal.l.g(subview, "subview");
        addSubviewImpl(subview);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public UnitTask awaitNextStablePresentationUpdate() {
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new AnonymousClass1(completableMake, this, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void bringSubviewToFront(com.apple.mediaservices.amskit.bindings.IView subview) {
        kotlin.jvm.internal.l.g(subview, "subview");
        bringSubviewToFrontImpl(subview);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public UnitTask callAsyncJavaScript(String function, AMSAnyMapImpl arguments) {
        kotlin.jvm.internal.l.g(function, "function");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42621(completableMake, this, function, arguments, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public String debugDescription() {
        return debugDescriptionImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public UnitGuaranteedTask dismiss(boolean animated) {
        return dismissImpl(animated);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public AMSAnyImplTask evaluateJavaScript(String script) {
        kotlin.jvm.internal.l.g(script, "script");
        AMSAnyImplTask.Completable completableMake = AMSAnyImplTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42631(completableMake, this, script, null));
        AMSAnyImplTask aMSAnyImplTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(aMSAnyImplTaskTakeTask, "takeTask(...)");
        return aMSAnyImplTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public String getAccessibilityIdentifier() {
        return getAccessibilityIdentifierImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IViewColor getBackgroundColor() {
        return getBackgroundColorImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getEdgesPropagatingSafeAreaInsetsToSubviews() {
        return getEdgesPropagatingSafeAreaInsetsToSubviewsImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.ViewRect getFrame() {
        return getFrameImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public boolean getIsContentLoaded() {
        return getView().isContentLoaded();
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidWebView
    public AndroidViewUtils.Wrapper getJVMView() {
        return getJVMViewImpl();
    }

    public final G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public StringTask getTintColor() {
        StringTask.Completable completableMake = StringTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42641(completableMake, this, null));
        StringTask stringTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(stringTaskTakeTask, "takeTask(...)");
        return stringTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getUserInterfaceStyle() {
        return getUserInterfaceStyleImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public String getViewHierarchyString(boolean fromRoot) {
        return getViewHierarchyStringImpl(fromRoot);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IWindow getWindow() {
        return getWindowImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public UnitTask loadRequest(HTTPRequest request, HTTPResponse response) {
        kotlin.jvm.internal.l.g(request, "request");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42651(request, response, completableMake, this, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public UnitGuaranteedTask present(com.apple.mediaservices.amskit.bindings.IView v9, boolean animated) {
        kotlin.jvm.internal.l.g(v9, "v");
        return presentImpl(v9, animated);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void removeFromSuperview() {
        removeFromSuperviewImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public WebJSResponseTask sendJSRequest(com.apple.mediaservices.amskit.bindings.WebJSRequest jsRequest) {
        kotlin.jvm.internal.l.g(jsRequest, "jsRequest");
        WebJSResponseTask.Completable completableMake = WebJSResponseTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42661(completableMake, this, jsRequest, null));
        WebJSResponseTask webJSResponseTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(webJSResponseTaskTakeTask, "takeTask(...)");
        return webJSResponseTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAccessibilityIdentifier(String identifier) {
        kotlin.jvm.internal.l.g(identifier, "identifier");
        setAccessibilityIdentifierImpl(identifier);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAlpha(double alpha, Chrono.Milliseconds animationDuration) {
        kotlin.jvm.internal.l.g(animationDuration, "animationDuration");
        setAlphaImpl(alpha, animationDuration);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setBackgroundColor(com.apple.mediaservices.amskit.bindings.IViewColor color) {
        kotlin.jvm.internal.l.g(color, "color");
        setBackgroundColorImpl(color);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setEdgesPropagatingSafeAreaInsetsToSubviews(byte edges) {
        setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(edges);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public void setIsContentLoaded() {
        getView().setIsContentLoaded();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public void setUpRefreshControl() {
        getView().setUpRefreshControl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setUserInterfaceStyle(byte style) {
        setUserInterfaceStyleImpl(style);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public IViewTask takeSnapshot() {
        IViewTask.Completable completableMake = IViewTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42671(completableMake, this, null));
        IViewTask iViewTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(iViewTaskTakeTask, "takeTask(...)");
        return iViewTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public void tearDownRefreshControl() {
        getView().tearDownRefreshControl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public UnitTask updateUserScripts(StringVector additionalScripts) {
        kotlin.jvm.internal.l.g(additionalScripts, "additionalScripts");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42681(completableMake, this, additionalScripts, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public IWebView getView() {
        return this.view;
    }
}
