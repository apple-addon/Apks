package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\r0\u0013j\u0002`\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\b\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;", "internal", "owner", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;Ljava/lang/Object;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "arg", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;", "makeAction", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "actionClass", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "factory", "", "registerActionClass", "(Ljava/lang/String;Loi/p;)V", "unregisterActionClass", "(Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;", "Ljava/lang/Object;", "getOwner$AMSKit_fullRelease", "()Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebActionRegistry {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.WebActionRegistry internal;
    private final java.lang.Object owner;
    private final Nj.G scope;

    public WebActionRegistry(com.apple.mediaservices.amskit.AMSKit r2, Nj.G r3, com.apple.mediaservices.amskit.bindings.WebActionRegistry r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.amsKit = r2
            r1.scope = r3
            r1.internal = r4
            r1.owner = r5
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.webcontainers.RunnableIWebAction a(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r0) {
            com.apple.mediaservices.amskit.webcontainers.RunnableIWebAction r0 = makeAction$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.webcontainers.RunnableIWebAction makeAction$lambda$0(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r1) {
            com.apple.mediaservices.amskit.webcontainers.RunnableIWebAction r0 = new com.apple.mediaservices.amskit.webcontainers.RunnableIWebAction
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    public final com.apple.mediaservices.amskit.AMSKit getAmsKit$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.WebActionRegistry getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebActionRegistry r0 = r0.internal
            return r0
    }

    public final java.lang.Object getOwner$AMSKit_fullRelease() {
            r0 = this;
            java.lang.Object r0 = r0.owner
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.RunnableIWebAction> makeAction(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r1 = this;
            java.lang.String r0 = "arg"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.WebActionRegistry r1 = r1.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.ExpectedIWebAction r1 = r1.makeAction(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            Sa.E r2 = new Sa.E
            r0 = 5
            r2.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
            return r1
    }

    public final void registerActionClass(java.lang.String r4, p308oi.p<? super com.apple.mediaservices.amskit.datastorage.AMSAnyMap, ? super com.apple.mediaservices.amskit.webcontainers.WebClientContext, ? extends com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction>> r5) {
            r3 = this;
            java.lang.String r0 = "actionClass"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory$Companion r0 = com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory.Companion
            Nj.G r1 = r3.scope
            com.apple.mediaservices.amskit.AMSKit r2 = r3.amsKit
            com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory r5 = r0.make(r5, r1, r2)
            com.apple.mediaservices.amskit.bindings.WebActionRegistry r3 = r3.internal
            r3.registerActionClass(r4, r5)
            return
    }

    public final void unregisterActionClass(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "actionClass"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.StringView$Companion r0 = com.apple.mediaservices.amskit.bindings.StringView.Companion
            org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer
            r0.<init>(r4)
            com.apple.mediaservices.amskit.bindings.StringView r1 = new com.apple.mediaservices.amskit.bindings.StringView     // Catch: java.lang.Throwable -> L2b
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L2b
            r2 = 0
            r1.<init>(r0, r4, r2)     // Catch: java.lang.Throwable -> L2b
            com.apple.mediaservices.amskit.bindings.WebActionRegistry r3 = r3.internal     // Catch: java.lang.Throwable -> L24
            r3.unregisterActionClass(r1)     // Catch: java.lang.Throwable -> L24
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L24
            r1.close()     // Catch: java.lang.Throwable -> L2b
            r0.close()
            return
        L24:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L26
        L26:
            r4 = move-exception
            N5.b0.b(r1, r3)     // Catch: java.lang.Throwable -> L2b
            throw r4     // Catch: java.lang.Throwable -> L2b
        L2b:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L2d
        L2d:
            r4 = move-exception
            N5.b0.b(r0, r3)
            throw r4
    }
}
