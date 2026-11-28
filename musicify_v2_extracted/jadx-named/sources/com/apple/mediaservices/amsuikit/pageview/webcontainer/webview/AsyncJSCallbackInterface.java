package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import ai.C8541r;
import android.webkit.JavascriptInterface;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1728s;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4123r;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0087@¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR,\u0010\"\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "webView", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;LNj/G;)V", "", "id", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "result", "", "handleCallServiceResponse", "(ILcom/apple/mediaservices/amskit/bindings/Expected;)V", "", "js", "callAsyncJavaScriptRaw", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "json", "callServiceResponse", "(ILjava/lang/String;)V", "errorMessage", "callServiceError", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "LNj/G;", "LZj/a;", "mutex", "LZj/a;", "idCounter", "I", "", "LNj/r;", "callServiceResultMap", "Ljava/util/Map;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AsyncJSCallbackInterface {
    public static final int $stable = 8;
    private final Map<Integer, InterfaceC4123r<Expected<AMSAny>>> callServiceResultMap;
    private int idCounter;
    private final InterfaceC8346a mutex;
    private final InterfaceC4052G scope;
    private final UIKitAndroidWebView webView;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface", m24904f = "AsyncJSCallbackInterface.kt", m24905l = {C13449BR.displayTextTitle, 61, 68}, m24906m = "callAsyncJavaScriptRaw")
    public static final class C162051 extends AbstractC18775c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C162051(Continuation<? super C162051> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AsyncJSCallbackInterface.this.callAsyncJavaScriptRaw(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1", m24904f = "AsyncJSCallbackInterface.kt", m24905l = {C13449BR.displayTextTitle}, m24906m = "invokeSuspend")
    public static final class C162061 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $id;
        final /* synthetic */ Expected<AMSAny> $result;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C162061(int i10, Expected<AMSAny> expected, Continuation<? super C162061> continuation) {
            super(2, continuation);
            this.$id = i10;
            this.$result = expected;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AsyncJSCallbackInterface.this.new C162061(this.$id, this.$result, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C162061) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC8346a interfaceC8346a;
            AsyncJSCallbackInterface asyncJSCallbackInterface;
            int i10;
            Expected<AMSAny> expected;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                InterfaceC8346a interfaceC8346a2 = AsyncJSCallbackInterface.this.mutex;
                AsyncJSCallbackInterface asyncJSCallbackInterface2 = AsyncJSCallbackInterface.this;
                int i12 = this.$id;
                Expected<AMSAny> expected2 = this.$result;
                this.L$0 = interfaceC8346a2;
                this.L$1 = asyncJSCallbackInterface2;
                this.L$2 = expected2;
                this.I$0 = i12;
                this.label = 1;
                if (interfaceC8346a2.mo10873a(this) == enumC18475a) {
                    return enumC18475a;
                }
                interfaceC8346a = interfaceC8346a2;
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
                interfaceC8346a = (InterfaceC8346a) this.L$0;
                C8541r.m11034b(obj);
            }
            try {
                InterfaceC4123r interfaceC4123r = (InterfaceC4123r) asyncJSCallbackInterface.callServiceResultMap.remove(new Integer(i10));
                if (interfaceC4123r == null) {
                    throw new IllegalArgumentException("Error got response for call service call that wasn't expected");
                }
                interfaceC4123r.m6253u(expected);
                Unit unit = Unit.f64582a;
                interfaceC8346a.mo10874b(null);
                return Unit.f64582a;
            } catch (Throwable th2) {
                interfaceC8346a.mo10874b(null);
                throw th2;
            }
        }
    }

    public AsyncJSCallbackInterface(UIKitAndroidWebView webView, InterfaceC4052G scope) {
        C19981l.m26525g(webView, "webView");
        C19981l.m26525g(scope, "scope");
        this.webView = webView;
        this.scope = scope;
        this.mutex = C8349d.m10877a();
        this.callServiceResultMap = new LinkedHashMap();
    }

    private final void handleCallServiceResponse(int id2, Expected<AMSAny> result) {
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C162061(id2, result, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00c8, please report this as an issue */
    public final Object callAsyncJavaScriptRaw(String str, Continuation<? super Expected<AMSAny>> continuation) {
        C162051 c162051;
        String str2;
        InterfaceC8346a interfaceC8346a;
        InterfaceC4123r<Expected<AMSAny>> interfaceC4123r;
        int i10;
        String str3;
        Object objMo6171l;
        if (continuation instanceof C162051) {
            c162051 = (C162051) continuation;
            int i11 = c162051.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c162051.label = i11 - Integer.MIN_VALUE;
            } else {
                c162051 = new C162051(continuation);
            }
        } else {
            c162051 = new C162051(continuation);
        }
        Object obj = c162051.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c162051.label;
        try {
            if (i12 == 0) {
                C8541r.m11034b(obj);
                C4125s c4125s = new C4125s();
                InterfaceC8346a interfaceC8346a2 = this.mutex;
                c162051.L$0 = str;
                c162051.L$1 = c4125s;
                c162051.L$2 = interfaceC8346a2;
                c162051.label = 1;
                if (interfaceC8346a2.mo10873a(c162051) != enumC18475a) {
                    str2 = str;
                    interfaceC8346a = interfaceC8346a2;
                    interfaceC4123r = c4125s;
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                interfaceC8346a = (InterfaceC8346a) c162051.L$2;
                interfaceC4123r = (InterfaceC4123r) c162051.L$1;
                str2 = (String) c162051.L$0;
                C8541r.m11034b(obj);
            } else {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                i10 = c162051.I$0;
                interfaceC4123r = (InterfaceC4123r) c162051.L$0;
                C8541r.m11034b(obj);
            }
            str3 = (String) obj;
            if (!C19981l.m26521c(str3, "0")) {
                callServiceError(i10, "JS failed to execute. Result=" + str3);
            }
            c162051.L$0 = null;
            c162051.label = 3;
            objMo6171l = interfaceC4123r.mo6171l(c162051);
            if (objMo6171l != enumC18475a) {
                return enumC18475a;
            }
            return objMo6171l;
            int i13 = this.idCounter;
            this.idCounter = i13 + 1;
            this.callServiceResultMap.put(new Integer(i13), interfaceC4123r);
            interfaceC8346a.mo10874b(null);
            String strM2962l = C1728s.m2962l("\n            (()=>{\n                (async () => {\n                    " + str2 + "\n                })()\n                .then((result)=> {\n                    AMSCoreCallService.callServiceResponse(" + i13 + ", result ? JSON.stringify(result) : null)\n                }).catch((e)=> {\n                    AMSCoreCallService.callServiceError(" + i13 + ", e.toString())\n                });\n                return 0;\n            })();\n        ");
            UIKitAndroidWebView uIKitAndroidWebView = this.webView;
            c162051.L$0 = interfaceC4123r;
            c162051.L$1 = null;
            c162051.L$2 = null;
            c162051.I$0 = i13;
            c162051.label = 2;
            Object objEvaluateJavascriptAsync = uIKitAndroidWebView.evaluateJavascriptAsync(strM2962l, c162051);
            if (objEvaluateJavascriptAsync != enumC18475a) {
                obj = objEvaluateJavascriptAsync;
                i10 = i13;
                str3 = (String) obj;
                if (!C19981l.m26521c(str3, "0")) {
                    callServiceError(i10, "JS failed to execute. Result=" + str3);
                }
                c162051.L$0 = null;
                c162051.label = 3;
                objMo6171l = interfaceC4123r.mo6171l(c162051);
                if (objMo6171l != enumC18475a) {
                    return objMo6171l;
                }
            }
            return enumC18475a;
        } catch (Throwable th2) {
            interfaceC8346a.mo10874b(null);
            throw th2;
        }
    }

    @JavascriptInterface
    public final void callServiceError(int id2, String errorMessage) {
        C19981l.m26525g(errorMessage, "errorMessage");
        handleCallServiceResponse(id2, Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.unknown, AMSException.Category.Generic, errorMessage, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null)));
    }

    @JavascriptInterface
    public final void callServiceResponse(int id2, String json) {
        handleCallServiceResponse(id2, json == null ? Expected.INSTANCE.success(new AMSAny((Void) null)) : AMSAny.INSTANCE.fromJson(json));
    }
}
