package com.apple.mediaservices.amskit.webcontainers;

import ai.C8541r;
import com.apple.mediaservices.amskit.bindings.AMSAnyImplTask;
import com.apple.mediaservices.amskit.bindings.AMSURLKt;
import com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1466o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;", "didReceiveAction", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "action", "", TtmlNode.TAG_BODY, "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didRedirectToSchemeWithURL", "", "url", "Ljava/net/URL;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ISandboxedWebHandler {
    private final AndroidSandboxedWebHandler internal;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler$didReceiveAction$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler", m24904f = "ISandboxedWebView.kt", m24905l = {26}, m24906m = "didReceiveAction")
    public static final class C159151 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C159151(Continuation<? super C159151> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ISandboxedWebHandler.this.didReceiveAction(null, null, null, this);
        }
    }

    public ISandboxedWebHandler(AndroidSandboxedWebHandler internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object didReceiveAction(ISandboxedWebView iSandboxedWebView, String str, AMSAnyMap aMSAnyMap, Continuation<? super Expected<AMSAny>> continuation) {
        C159151 c159151;
        if (continuation instanceof C159151) {
            c159151 = (C159151) continuation;
            int i10 = c159151.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159151.label = i10 - Integer.MIN_VALUE;
            } else {
                c159151 = new C159151(continuation);
            }
        } else {
            c159151 = new C159151(continuation);
        }
        Object objAwait = c159151.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159151.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            AMSAnyImplTask aMSAnyImplTaskDidReceiveAction = this.internal.didReceiveAction(ISandboxedWebViewKt.nativeWrapper(iSandboxedWebView), str, aMSAnyMap.getInternal());
            AndroidSandboxedWebHandler androidSandboxedWebHandler = this.internal;
            c159151.label = 1;
            objAwait = aMSAnyImplTaskDidReceiveAction.await(androidSandboxedWebHandler, c159151);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C1466o(9));
    }

    public final void didRedirectToSchemeWithURL(ISandboxedWebView view, URL url) {
        C19981l.m26525g(view, "view");
        C19981l.m26525g(url, "url");
        this.internal.didRedirectToSchemeWithURL(ISandboxedWebViewKt.nativeWrapper(view), AMSURLKt.toAMSURL(url));
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final AndroidSandboxedWebHandler getInternal() {
        return this.internal;
    }
}
