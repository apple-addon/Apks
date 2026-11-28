package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import Gj.s;
import Nj.C1699g;
import Nj.C1722s;
import Nj.G;
import Nj.Y;
import Nj.r;
import Xj.b;
import Zj.a;
import Zj.d;
import android.webkit.JavascriptInterface;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0087@¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR,\u0010\"\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "webView", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;LNj/G;)V", "", "id", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "result", "", "handleCallServiceResponse", "(ILcom/apple/mediaservices/amskit/bindings/Expected;)V", "", "js", "callAsyncJavaScriptRaw", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "json", "callServiceResponse", "(ILjava/lang/String;)V", "errorMessage", "callServiceError", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "LNj/G;", "LZj/a;", "mutex", "LZj/a;", "idCounter", "I", "", "LNj/r;", "callServiceResultMap", "Ljava/util/Map;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AsyncJSCallbackInterface {
    public static final int $stable = 8;
    private final Map<Integer, r<Expected<AMSAny>>> callServiceResultMap;
    private int idCounter;
    private final a mutex;
    private final G scope;
    private final UIKitAndroidWebView webView;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface", f = "AsyncJSCallbackInterface.kt", l = {BR.displayTextTitle, 61, 68}, m = "callAsyncJavaScriptRaw")
    public static final class AnonymousClass1 extends c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AsyncJSCallbackInterface.this.callAsyncJavaScriptRaw(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1", f = "AsyncJSCallbackInterface.kt", l = {BR.displayTextTitle}, m = "invokeSuspend")
    public static final class C43341 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $id;
        final /* synthetic */ Expected<AMSAny> $result;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C43341(int i10, Expected<AMSAny> expected, Continuation<? super C43341> continuation) {
            super(2, continuation);
            this.$id = i10;
            this.$result = expected;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AsyncJSCallbackInterface.this.new C43341(this.$id, this.$result, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C43341) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            AsyncJSCallbackInterface asyncJSCallbackInterface;
            int i10;
            Expected<AMSAny> expected;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                p020ai.r.b(obj);
                a aVar3 = AsyncJSCallbackInterface.this.mutex;
                AsyncJSCallbackInterface asyncJSCallbackInterface2 = AsyncJSCallbackInterface.this;
                int i12 = this.$id;
                Expected<AMSAny> expected2 = this.$result;
                this.L$0 = aVar3;
                this.L$1 = asyncJSCallbackInterface2;
                this.L$2 = expected2;
                this.I$0 = i12;
                this.label = 1;
                if (aVar3.a(this) == aVar2) {
                    return aVar2;
                }
                aVar = aVar3;
                asyncJSCallbackInterface = asyncJSCallbackInterface2;
                i10 = i12;
                expected = expected2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.I$0;
                expected = (Expected) this.L$2;
                asyncJSCallbackInterface = (AsyncJSCallbackInterface) this.L$1;
                aVar = (a) this.L$0;
                p020ai.r.b(obj);
            }
            try {
                r rVar = (r) asyncJSCallbackInterface.callServiceResultMap.remove(new Integer(i10));
                if (rVar == null) {
                    throw new IllegalArgumentException("Error got response for call service call that wasn't expected");
                }
                rVar.u(expected);
                Unit unit = Unit.f62964a;
                aVar.b(null);
                return Unit.f62964a;
            } catch (Throwable th2) {
                aVar.b(null);
                throw th2;
            }
        }
    }

    public AsyncJSCallbackInterface(UIKitAndroidWebView webView, G scope) {
        l.g(webView, "webView");
        l.g(scope, "scope");
        this.webView = webView;
        this.scope = scope;
        this.mutex = d.a();
        this.callServiceResultMap = new LinkedHashMap();
    }

    private final void handleCallServiceResponse(int id2, Expected<AMSAny> result) {
        G g10 = this.scope;
        Xj.c cVar = Y.f13596a;
        C1699g.c(g10, b.f26480b, null, new C43341(id2, result, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00c8, please report this as an issue */
    public final Object callAsyncJavaScriptRaw(String str, Continuation<? super Expected<AMSAny>> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        a aVar;
        r<Expected<AMSAny>> rVar;
        int i10;
        String str3;
        Object objL;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i11 = anonymousClass1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i11 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = anonymousClass1.label;
        try {
            if (i12 == 0) {
                p020ai.r.b(obj);
                C1722s c1722s = new C1722s();
                a aVar3 = this.mutex;
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = c1722s;
                anonymousClass1.L$2 = aVar3;
                anonymousClass1.label = 1;
                if (aVar3.a(anonymousClass1) != aVar2) {
                    str2 = str;
                    aVar = aVar3;
                    rVar = c1722s;
                }
                return aVar2;
            }
            if (i12 == 1) {
                aVar = (a) anonymousClass1.L$2;
                rVar = (r) anonymousClass1.L$1;
                str2 = (String) anonymousClass1.L$0;
                p020ai.r.b(obj);
            } else {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                i10 = anonymousClass1.I$0;
                rVar = (r) anonymousClass1.L$0;
                p020ai.r.b(obj);
            }
            str3 = (String) obj;
            if (!l.c(str3, "0")) {
                callServiceError(i10, "JS failed to execute. Result=" + str3);
            }
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 3;
            objL = rVar.l(anonymousClass1);
            if (objL != aVar2) {
                return aVar2;
            }
            return objL;
            int i13 = this.idCounter;
            this.idCounter = i13 + 1;
            this.callServiceResultMap.put(new Integer(i13), rVar);
            aVar.b(null);
            String strL = s.l("\n            (()=>{\n                (async () => {\n                    " + str2 + "\n                })()\n                .then((result)=> {\n                    AMSCoreCallService.callServiceResponse(" + i13 + ", result ? JSON.stringify(result) : null)\n                }).catch((e)=> {\n                    AMSCoreCallService.callServiceError(" + i13 + ", e.toString())\n                });\n                return 0;\n            })();\n        ");
            UIKitAndroidWebView uIKitAndroidWebView = this.webView;
            anonymousClass1.L$0 = rVar;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.I$0 = i13;
            anonymousClass1.label = 2;
            Object objEvaluateJavascriptAsync = uIKitAndroidWebView.evaluateJavascriptAsync(strL, anonymousClass1);
            if (objEvaluateJavascriptAsync != aVar2) {
                obj = objEvaluateJavascriptAsync;
                i10 = i13;
                str3 = (String) obj;
                if (!l.c(str3, "0")) {
                    callServiceError(i10, "JS failed to execute. Result=" + str3);
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 3;
                objL = rVar.l(anonymousClass1);
                if (objL != aVar2) {
                    return objL;
                }
            }
            return aVar2;
        } catch (Throwable th2) {
            aVar.b(null);
            throw th2;
        }
    }

    @JavascriptInterface
    public final void callServiceError(int id2, String errorMessage) {
        l.g(errorMessage, "errorMessage");
        handleCallServiceResponse(id2, Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.unknown, AMSException.Category.Generic, errorMessage, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null)));
    }

    @JavascriptInterface
    public final void callServiceResponse(int id2, String json) {
        handleCallServiceResponse(id2, json == null ? Expected.INSTANCE.success(new AMSAny((Void) null)) : AMSAny.INSTANCE.fromJson(json));
    }
}
