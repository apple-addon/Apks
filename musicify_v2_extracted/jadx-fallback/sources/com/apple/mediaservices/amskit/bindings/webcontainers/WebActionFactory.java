package com.apple.mediaservices.amskit.bindings.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u001c\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0017¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;", "jsObject", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "context", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class WebActionFactory extends org.bytedeco.javacpp.FunctionPointer {
    public static final com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u00020\u000f2\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0004j\u0002`\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "func", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;", "make", "(Loi/p;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;)Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory make(p308oi.p<? super com.apple.mediaservices.amskit.datastorage.AMSAnyMap, ? super com.apple.mediaservices.amskit.webcontainers.WebClientContext, ? extends com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction>> r1, Nj.G r2, com.apple.mediaservices.amskit.AMSKit r3) {
                r0 = this;
                java.lang.String r0 = "func"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "scope"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory$Companion$make$1 r0 = new com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory$Companion$make$1
                r0.<init>(r1, r3, r2)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory$Companion r0 = new com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory.Companion = r0
            return
    }

    public WebActionFactory() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private final native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    public com.apple.mediaservices.amskit.bindings.ExpectedIWebAction call(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::WebClientContext>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.WebClientContext r2) {
            r0 = this;
            java.lang.String r0 = "jsObject"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "this should never be called"
            r0.<init>(r1)
            throw r0
    }
}
