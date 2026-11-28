package com.apple.mediaservices.amskit.bindings.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Web Containers/Actions/WebAction.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebActionRegistry.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086@¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "run", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class IWebAction extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction$Companion;", "", "<init>", "()V", "runAction", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "action", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AMSAnyImplTask access$runAction(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction.Companion r0, com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r1) {
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask r0 = r0.runAction(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"runAction"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::AndroidWebActionRegistry")
        private final com.apple.mediaservices.amskit.bindings.AMSAnyImplTask runAction(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask r0 = com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction.access$runAction(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction", f = "WebAction.kt", l = {33}, m = "run")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r2 = r1.this$0
                java.lang.Object r1 = r2.run(r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction$Companion r0 = new com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction.Companion = r0
            return
    }

    public IWebAction() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AMSAnyImplTask access$runAction(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r0) {
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask r0 = runAction(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAny run$lambda$0(com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = r0.wrap()
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"runAction"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::AndroidWebActionRegistry")
    private static final native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask runAction(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r0);

    public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAny u(com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = run$lambda$0(r0)
            return r0
    }

    public final java.lang.Object run(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction$run$1 r0 = (com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction$run$1 r0 = new com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction$run$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction$Companion r5 = com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction.Companion
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask r5 = com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction.Companion.access$runAction(r5, r4)
            r0.label = r3
            java.lang.Object r5 = r5.await(r4, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
            com.apple.android.music.player2.A0 r4 = new com.apple.android.music.player2.A0
            r0 = 4
            r4.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r5, r4)
            return r4
    }
}
