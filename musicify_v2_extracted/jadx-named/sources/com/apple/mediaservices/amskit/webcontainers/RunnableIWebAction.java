package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0087@¢\u0006\u0002\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "setInternal$AMSKit_fullRelease", "run", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RunnableIWebAction {
    private com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction internal;

    public RunnableIWebAction(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction getInternal() {
        return this.internal;
    }

    public final Object run(Continuation<? super Expected<AMSAny>> continuation) {
        return this.internal.run(continuation);
    }

    public final void setInternal$AMSKit_fullRelease(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction iWebAction) {
        C19981l.m26525g(iWebAction, "<set-?>");
        this.internal = iWebAction;
    }
}
