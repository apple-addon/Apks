package com.apple.mediaservices.amskit.webcontainers;

import Fj.o;
import com.apple.mediaservices.amskit.bindings.AMSAnyImplTask;
import com.apple.mediaservices.amskit.bindings.AMSURLKt;
import com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.net.URL;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;", "didReceiveAction", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "action", "", TtmlNode.TAG_BODY, "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didRedirectToSchemeWithURL", "", "url", "Ljava/net/URL;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ISandboxedWebHandler {
    private final AndroidSandboxedWebHandler internal;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler$didReceiveAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler", f = "ISandboxedWebView.kt", l = {26}, m = "didReceiveAction")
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
            return ISandboxedWebHandler.this.didReceiveAction(null, null, null, this);
        }
    }

    public ISandboxedWebHandler(AndroidSandboxedWebHandler internal) {
        kotlin.jvm.internal.l.g(internal, "internal");
        this.internal = internal;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object didReceiveAction(ISandboxedWebView iSandboxedWebView, String str, AMSAnyMap aMSAnyMap, Continuation<? super Expected<AMSAny>> continuation) {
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
        Object objAwait = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objAwait);
            AMSAnyImplTask aMSAnyImplTaskDidReceiveAction = this.internal.didReceiveAction(ISandboxedWebViewKt.nativeWrapper(iSandboxedWebView), str, aMSAnyMap.getInternal());
            AndroidSandboxedWebHandler androidSandboxedWebHandler = this.internal;
            anonymousClass1.label = 1;
            objAwait = aMSAnyImplTaskDidReceiveAction.await(androidSandboxedWebHandler, anonymousClass1);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new o(9));
    }

    public final void didRedirectToSchemeWithURL(ISandboxedWebView view, URL url) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(url, "url");
        this.internal.didRedirectToSchemeWithURL(ISandboxedWebViewKt.nativeWrapper(view), AMSURLKt.toAMSURL(url));
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final AndroidSandboxedWebHandler getInternal() {
        return this.internal;
    }
}
