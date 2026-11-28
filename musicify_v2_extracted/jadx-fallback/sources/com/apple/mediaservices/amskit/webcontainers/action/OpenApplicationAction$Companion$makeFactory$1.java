package com.apple.mediaservices.amskit.webcontainers.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class OpenApplicationAction$Companion$makeFactory$1 extends kotlin.jvm.internal.C5267k implements p308oi.p<com.apple.mediaservices.amskit.datastorage.AMSAnyMap, com.apple.mediaservices.amskit.webcontainers.WebClientContext, com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction>> {
    public OpenApplicationAction$Companion$makeFactory$1(java.lang.Object r8) {
            r7 = this;
            java.lang.String r5 = "run(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/Expected;"
            r6 = 0
            r1 = 2
            java.lang.Class<com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction$Companion$Factory> r3 = com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction.Companion.Factory.class
            java.lang.String r4 = "run"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction> invoke2(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, com.apple.mediaservices.amskit.webcontainers.WebClientContext r3) {
            r1 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "p1"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r1 = r1.receiver
            com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction$Companion$Factory r1 = (com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction.Companion.Factory) r1
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.run(r2, r3)
            return r1
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction> invoke(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, com.apple.mediaservices.amskit.webcontainers.WebClientContext r2) {
            r0 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r1
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r2 = (com.apple.mediaservices.amskit.webcontainers.WebClientContext) r2
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.invoke2(r1, r2)
            return r0
    }
}
