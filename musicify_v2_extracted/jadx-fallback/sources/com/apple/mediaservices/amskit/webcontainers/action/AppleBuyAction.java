package com.apple.mediaservices.amskit.webcontainers.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "internal", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)V", "runAction", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "webActionContext", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;", "(Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class AppleBuyAction implements com.apple.mediaservices.amskit.webcontainers.IWebAction {
    public static final com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0004j\u0002`\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "makeFactory", "()Loi/p;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.Expected a(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0, com.apple.mediaservices.amskit.webcontainers.WebClientContext r1) {
                com.apple.mediaservices.amskit.bindings.Expected r0 = makeFactory$lambda$1(r0, r1)
                return r0
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IWebAction b(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r0) {
                com.apple.mediaservices.amskit.webcontainers.IWebAction r0 = makeFactory$lambda$1$lambda$0(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.bindings.Expected makeFactory$lambda$1(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, com.apple.mediaservices.amskit.webcontainers.WebClientContext r2) {
                java.lang.String r0 = "data"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r1.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.WebClientContext r2 = r2.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.ExpectedIWebAction r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.makeBuyAction(r1, r2)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                Ba.q r2 = new Ba.q
                r0 = 6
                r2.<init>(r0)
                com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
                return r1
        }

        private static final com.apple.mediaservices.amskit.webcontainers.IWebAction makeFactory$lambda$1$lambda$0(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r1) {
                com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction r0 = new com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction
                kotlin.jvm.internal.l.d(r1)
                r0.<init>(r1)
                return r0
        }

        public final p308oi.p<com.apple.mediaservices.amskit.datastorage.AMSAnyMap, com.apple.mediaservices.amskit.webcontainers.WebClientContext, com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction>> makeFactory() {
                r1 = this;
                cb.c0 r1 = new cb.c0
                r0 = 1
                r1.<init>(r0)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction.Companion = r0
            return
    }

    public AppleBuyAction(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebAction
    public java.lang.Object runAction(com.apple.mediaservices.amskit.webcontainers.WebActionContext r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r2) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r0 = r0.internal
            java.lang.Object r0 = r0.run(r2)
            return r0
    }
}
