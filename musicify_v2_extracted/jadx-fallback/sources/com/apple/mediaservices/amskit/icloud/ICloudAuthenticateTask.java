package com.apple.mediaservices.amskit.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/icloud/ICloudAuthenticateTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "url", "Ljava/net/URL;", "userName", "", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Ljava/net/URL;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ICloudAuthenticateTask {
    public static final com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask INSTANCE = null;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask", f = "ICloudAuthenticateTask.kt", l = {29}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.result = r7
                int r7 = r6.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.label = r7
                com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask r0 = r6.this$0
                r3 = 0
                r4 = 0
                r1 = 0
                r2 = 0
                r5 = r6
                java.lang.Object r6 = r0.perform(r1, r2, r3, r4, r5)
                return r6
        }
    }

    static {
            com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask r0 = new com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask
            r0.<init>()
            com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask.INSTANCE = r0
            return
    }

    private ICloudAuthenticateTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.network.HTTPResponse a(com.apple.mediaservices.amskit.bindings.HTTPResponse r0) {
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = perform$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.network.HTTPResponse perform$lambda$0(com.apple.mediaservices.amskit.bindings.HTTPResponse r1) {
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = new com.apple.mediaservices.amskit.network.HTTPResponse
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.idms.IdMSBagService r6, java.net.URL r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.HTTPResponse>> r9) {
            r4 = this;
            boolean r0 = r9 instanceof com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask$perform$1 r0 = (com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask$perform$1 r0 = new com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask$perform$1
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L4c
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.bindings.Session r4 = r5.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.IdMSBagService r5 = r6.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.AMSURL r6 = com.apple.mediaservices.amskit.bindings.AMSURLKt.toAMSURL(r7)
            com.apple.mediaservices.amskit.bindings.HTTPResponseTask r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.performICloudAuthentication(r4, r5, r6, r8)
            r0.label = r2
            r5 = 0
            java.lang.Object r4 = r4.await(r5, r0)
            if (r4 != r9) goto L4c
            return r9
        L4c:
            com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
            I.V0 r5 = new I.V0
            r6 = 5
            r5.<init>(r6)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r5)
            return r4
    }
}
