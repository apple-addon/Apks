package com.apple.mediaservices.amskit.authentication.bootstrap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/bootstrap/BootstrapAuthenticateTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "mediaAccount", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BootstrapAuthenticateTask {
    public static final com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask INSTANCE = null;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask", f = "BootstrapAuthenticateTask.kt", l = {29}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask r0 = r6.this$0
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
            com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask r0 = new com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask
            r0.<init>()
            com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask.INSTANCE = r0
            return
    }

    private BootstrapAuthenticateTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthenticateResult a(com.apple.mediaservices.amskit.bindings.AuthenticateResult r0) {
            com.apple.mediaservices.amskit.authentication.AuthenticateResult r0 = perform$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.authentication.AuthenticateResult perform$lambda$0(com.apple.mediaservices.amskit.bindings.AuthenticateResult r1) {
            com.apple.mediaservices.amskit.authentication.AuthenticateResult r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateResult
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.bag.BagService r6, com.apple.mediaservices.amskit.idms.IdMSBagService r7, com.apple.mediaservices.amskit.accounts.MediaAccount r8, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.authentication.AuthenticateResult>> r9) {
            r4 = this;
            boolean r0 = r9 instanceof com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask$perform$1 r0 = (com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask$perform$1 r0 = new com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask$perform$1
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L57
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.bindings.Session r4 = r5.getSessionOrThrow()
            java.lang.String r5 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"
            kotlin.jvm.internal.l.e(r6, r5)
            com.apple.mediaservices.amskit.bag.BagServiceImpl r6 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r6
            com.apple.mediaservices.amskit.bindings.BagService r5 = r6.getBag()
            com.apple.mediaservices.amskit.bindings.IdMSBagService r6 = r7.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r7 = r8.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.AuthenticateResultTask r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.perform(r4, r5, r6, r7)
            r0.label = r2
            r5 = 0
            java.lang.Object r4 = r4.await(r5, r0)
            if (r4 != r9) goto L57
            return r9
        L57:
            com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
            Fj.q r5 = new Fj.q
            r6 = 3
            r5.<init>(r6)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r5)
            return r4
    }
}
