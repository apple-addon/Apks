package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import ai.C8541r;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p660gk.AbstractC18808c;
import p660gk.C18831z;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0014\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;", "", "Landroid/webkit/WebView;", "webView", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "webJSDataProvider", "<init>", "(Landroid/webkit/WebView;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;)V", "", "eventId", "", "resultJsonString", "LNj/r0;", "handleResponse", "(ILjava/lang/String;)LNj/r0;", "", "error", "", "handleError", "(ILjava/lang/Throwable;)V", "Lcom/apple/mediaservices/amskit/AMSException;", "(ILcom/apple/mediaservices/amskit/AMSException;)LNj/r0;", "args", "postMessage", "(ILjava/lang/String;)V", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "getWebJSDataProvider", "()Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ActionJSInterface {
    public static final int $stable = 8;
    private final InterfaceC4052G scope;
    private final WebJSDataProvider webJSDataProvider;
    private final WebView webView;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1", m24904f = "ActionJSInterface.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C162021 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AMSException $error;
        final /* synthetic */ int $eventId;
        int label;
        final /* synthetic */ ActionJSInterface this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C162021(AMSException aMSException, ActionJSInterface actionJSInterface, int i10, Continuation<? super C162021> continuation) {
            super(2, continuation);
            this.$error = aMSException;
            this.this$0 = actionJSInterface;
            this.$eventId = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C162021(this.$error, this.this$0, this.$eventId, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C162021) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            AMSException aMSException = this.$error;
            int i10 = (int) aMSException.errorCode;
            String category = aMSException.getCategory();
            String message = this.$error.getMessage();
            if (message == null) {
                message = "";
            }
            String str = message;
            C18831z c18831z = new C18831z();
            Unit unit = Unit.f64582a;
            WebJSError webJSError = new WebJSError((String) null, i10, category, "", str, c18831z.m25079a(), 1, (C19976g) null);
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            aVar.getClass();
            String strM25053d = aVar.m25053d(WebJSError.INSTANCE.serializer(), webJSError);
            this.this$0.getWebView().evaluateJavascript("window.webkit.messageHandlers.callback._handleError(" + this.$eventId + ", " + strM25053d + ')', null);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1", m24904f = "ActionJSInterface.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C162031 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $eventId;
        final /* synthetic */ String $resultJsonString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C162031(int i10, String str, Continuation<? super C162031> continuation) {
            super(2, continuation);
            this.$eventId = i10;
            this.$resultJsonString = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActionJSInterface.this.new C162031(this.$eventId, this.$resultJsonString, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C162031) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            ActionJSInterface.this.getWebView().evaluateJavascript("window.webkit.messageHandlers.callback._handleResponse(" + this.$eventId + ", " + this.$resultJsonString + ')', null);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1", m24904f = "ActionJSInterface.kt", m24905l = {28}, m24906m = "invokeSuspend")
    public static final class C162041 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $args;
        final /* synthetic */ int $eventId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C162041(String str, int i10, Continuation<? super C162041> continuation) {
            super(2, continuation);
            this.$args = str;
            this.$eventId = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActionJSInterface.this.new C162041(this.$args, this.$eventId, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C162041) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    WebJSDataProvider webJSDataProvider = ActionJSInterface.this.getWebJSDataProvider();
                    String str = this.$args;
                    this.label = 1;
                    obj = webJSDataProvider.postMessage(str, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                String strM2978w = C1732w.m2978w((byte[]) ((Expected) obj).getOrThrow());
                ActionJSInterface.this.handleResponse(this.$eventId, strM2978w);
            } catch (AMSException e10) {
                ActionJSInterface.this.handleError(this.$eventId, e10);
            } catch (Throwable th2) {
                ActionJSInterface.this.handleError(this.$eventId, th2);
            }
            return Unit.f64582a;
        }
    }

    public ActionJSInterface(WebView webView, InterfaceC4052G scope, WebJSDataProvider webJSDataProvider) {
        C19981l.m26525g(webView, "webView");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(webJSDataProvider, "webJSDataProvider");
        this.webView = webView;
        this.scope = scope;
        this.webJSDataProvider = webJSDataProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleError(int eventId, Throwable error) {
        AMSException.ErrorCode errorCode = AMSException.ErrorCode.unknown;
        AMSException.Category category = AMSException.Category.Generic;
        String message = error.getMessage();
        if (message == null) {
            message = "";
        }
        handleError(eventId, new AMSException(errorCode, category, message, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC4124r0 handleResponse(int eventId, String resultJsonString) {
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6221c(interfaceC4052G, C6890q.f23247a, null, new C162031(eventId, resultJsonString, null), 2);
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    public final WebJSDataProvider getWebJSDataProvider() {
        return this.webJSDataProvider;
    }

    public final WebView getWebView() {
        return this.webView;
    }

    @JavascriptInterface
    public final void postMessage(int eventId, String args) {
        C19981l.m26525g(args, "args");
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C162041(args, eventId, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC4124r0 handleError(int eventId, AMSException error) {
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6221c(interfaceC4052G, C6890q.f23247a, null, new C162021(error, this, eventId, null), 2);
    }
}
