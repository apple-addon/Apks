package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\"\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;", "", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "internal", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "getPresentingSceneIdentifier", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope$AMSKit_fullRelease", "()LNj/G;", "", "", "getAcceptedResponseVersions", "()Ljava/util/List;", "acceptedResponseVersions", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "getContext", "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "context", "getPresentingSceneBundleIdentifier", "()Ljava/lang/String;", "presentingSceneBundleIdentifier", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebActionContext {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction internal;
    private final Nj.G scope;

    public WebActionContext(com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction r2, com.apple.mediaservices.amskit.AMSKit r3, Nj.G r4) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.internal = r2
            r1.amsKit = r3
            r1.scope = r4
            return
    }

    public final java.util.List<java.lang.Long> getAcceptedResponseVersions() {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction r4 = r4.internal
            com.apple.mediaservices.amskit.bindings.LongVector r4 = r4.getAcceptedResponseVersions()
            long r0 = r4.size()
            ui.i r0 = p425ui.j.o(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L1d:
            r2 = r0
            ui.h r2 = (p425ui.h) r2
            boolean r2 = r2.f76989c
            if (r2 == 0) goto L37
            r2 = r0
            bi.E r2 = (p042bi.E) r2
            long r2 = r2.a()
            long r2 = r4.get(r2)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.add(r2)
            goto L1d
        L37:
            return r1
    }

    public final com.apple.mediaservices.amskit.AMSKit getAmsKit$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.WebClientContext getContext() {
            r3 = this;
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r0 = new com.apple.mediaservices.amskit.webcontainers.WebClientContext
            com.apple.mediaservices.amskit.AMSKit r1 = r3.amsKit
            Nj.G r2 = r3.scope
            com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction r3 = r3.internal
            com.apple.mediaservices.amskit.bindings.WebClientContext r3 = r3.getContext()
            r0.<init>(r1, r2, r3)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction r0 = r0.internal
            return r0
    }

    public final java.lang.String getPresentingSceneBundleIdentifier() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction r0 = r0.internal
            java.lang.String r0 = r0.getPresentingSceneBundleIdentifier()
            return r0
    }

    public final java.lang.Object getPresentingSceneIdentifier(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.lang.String>> r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction r0 = r1.internal
            com.apple.mediaservices.amskit.bindings.StringTask r0 = r0.getPresentingSceneIdentifier()
            com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction r1 = r1.internal
            java.lang.Object r1 = r0.await(r1, r2)
            return r1
    }

    public final Nj.G getScope$AMSKit_fullRelease() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }
}
