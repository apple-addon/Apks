package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import Gj.w;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import Uj.q;
import Xj.b;
import Xj.c;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider;
import gk.AbstractC5005c;
import gk.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0014\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;", "", "Landroid/webkit/WebView;", "webView", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "webJSDataProvider", "<init>", "(Landroid/webkit/WebView;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;)V", "", "eventId", "", "resultJsonString", "LNj/r0;", "handleResponse", "(ILjava/lang/String;)LNj/r0;", "", "error", "", "handleError", "(ILjava/lang/Throwable;)V", "Lcom/apple/mediaservices/amskit/AMSException;", "(ILcom/apple/mediaservices/amskit/AMSException;)LNj/r0;", "args", "postMessage", "(ILjava/lang/String;)V", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "getWebJSDataProvider", "()Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionJSInterface {
    public static final int $stable = 8;
    private final G scope;
    private final WebJSDataProvider webJSDataProvider;
    private final WebView webView;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1", f = "ActionJSInterface.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AMSException $error;
        final /* synthetic */ int $eventId;
        int label;
        final /* synthetic */ ActionJSInterface this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AMSException aMSException, ActionJSInterface actionJSInterface, int i10, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$error = aMSException;
            this.this$0 = actionJSInterface;
            this.$eventId = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$error, this.this$0, this.$eventId, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            AMSException aMSException = this.$error;
            int i10 = (int) aMSException.errorCode;
            String category = aMSException.getCategory();
            String message = this.$error.getMessage();
            if (message == null) {
                message = "";
            }
            String str = message;
            z zVar = new z();
            Unit unit = Unit.f62964a;
            WebJSError webJSError = new WebJSError((String) null, i10, category, "", str, zVar.a(), 1, (C5263g) null);
            AbstractC5005c.a aVar2 = AbstractC5005c.f58899d;
            aVar2.getClass();
            String strD = aVar2.d(WebJSError.INSTANCE.serializer(), webJSError);
            this.this$0.getWebView().evaluateJavascript("window.webkit.messageHandlers.callback._handleError(" + this.$eventId + ", " + strD + ')', null);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1", f = "ActionJSInterface.kt", l = {}, m = "invokeSuspend")
    public static final class C43321 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $eventId;
        final /* synthetic */ String $resultJsonString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C43321(int i10, String str, Continuation<? super C43321> continuation) {
            super(2, continuation);
            this.$eventId = i10;
            this.$resultJsonString = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActionJSInterface.this.new C43321(this.$eventId, this.$resultJsonString, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C43321) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            ActionJSInterface.this.getWebView().evaluateJavascript("window.webkit.messageHandlers.callback._handleResponse(" + this.$eventId + ", " + this.$resultJsonString + ')', null);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1", f = "ActionJSInterface.kt", l = {28}, m = "invokeSuspend")
    public static final class C43331 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $args;
        final /* synthetic */ int $eventId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C43331(String str, int i10, Continuation<? super C43331> continuation) {
            super(2, continuation);
            this.$args = str;
            this.$eventId = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActionJSInterface.this.new C43331(this.$args, this.$eventId, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C43331) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    WebJSDataProvider webJSDataProvider = ActionJSInterface.this.getWebJSDataProvider();
                    String str = this.$args;
                    this.label = 1;
                    obj = webJSDataProvider.postMessage(str, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                String strW = w.w((byte[]) ((Expected) obj).getOrThrow());
                ActionJSInterface.this.handleResponse(this.$eventId, strW);
            } catch (AMSException e10) {
                ActionJSInterface.this.handleError(this.$eventId, e10);
            } catch (Throwable th2) {
                ActionJSInterface.this.handleError(this.$eventId, th2);
            }
            return Unit.f62964a;
        }
    }

    public ActionJSInterface(WebView webView, G scope, WebJSDataProvider webJSDataProvider) {
        l.g(webView, "webView");
        l.g(scope, "scope");
        l.g(webJSDataProvider, "webJSDataProvider");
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
        handleError(eventId, new AMSException(errorCode, category, message, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1721r0 handleResponse(int eventId, String resultJsonString) {
        G g10 = this.scope;
        c cVar = Y.f13596a;
        return C1699g.c(g10, q.f22955a, null, new C43321(eventId, resultJsonString, null), 2);
    }

    public final G getScope() {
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
        l.g(args, "args");
        G g10 = this.scope;
        c cVar = Y.f13596a;
        C1699g.c(g10, b.f26480b, null, new C43331(args, eventId, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1721r0 handleError(int eventId, AMSException error) {
        G g10 = this.scope;
        c cVar = Y.f13596a;
        return C1699g.c(g10, q.f22955a, null, new AnonymousClass1(error, this, eventId, null), 2);
    }
}
