package com.apple.mediaservices.amskit.privacy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0087@¢\u0006\u0002\u0010\fJ4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;", "", "<init>", "()V", "sync", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "account", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SyncPrivacyTask {
    public static final com.apple.mediaservices.amskit.privacy.SyncPrivacyTask INSTANCE = null;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.privacy.SyncPrivacyTask", f = "SyncPrivacyTask.kt", l = {36}, m = "sync")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.privacy.SyncPrivacyTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.privacy.SyncPrivacyTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.privacy.SyncPrivacyTask.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.privacy.SyncPrivacyTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.sync(r0, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.privacy.SyncPrivacyTask", f = "SyncPrivacyTask.kt", l = {62}, m = "sync")
    public static final class AnonymousClass3 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.privacy.SyncPrivacyTask this$0;

        public AnonymousClass3(com.apple.mediaservices.amskit.privacy.SyncPrivacyTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.privacy.SyncPrivacyTask.AnonymousClass3> r2) {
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
                com.apple.mediaservices.amskit.privacy.SyncPrivacyTask r0 = r6.this$0
                r3 = 0
                r4 = 0
                r1 = 0
                r2 = 0
                r5 = r6
                java.lang.Object r6 = r0.sync(r1, r2, r3, r4, r5)
                return r6
        }
    }

    static {
            com.apple.mediaservices.amskit.privacy.SyncPrivacyTask r0 = new com.apple.mediaservices.amskit.privacy.SyncPrivacyTask
            r0.<init>()
            com.apple.mediaservices.amskit.privacy.SyncPrivacyTask.INSTANCE = r0
            return
    }

    private SyncPrivacyTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.MediaAccount a(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = sync$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.MediaAccount b(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = sync$lambda$1(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.accounts.MediaAccount sync$lambda$0(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    private static final com.apple.mediaservices.amskit.accounts.MediaAccount sync$lambda$1(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    public final java.lang.Object sync(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.accounts.MediaAccount r6, com.apple.mediaservices.amskit.bag.Bag r7, com.apple.mediaservices.amskit.AndroidBundleInfo r8, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r9) {
            r4 = this;
            boolean r0 = r9 instanceof com.apple.mediaservices.amskit.privacy.SyncPrivacyTask.AnonymousClass3
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$3 r0 = (com.apple.mediaservices.amskit.privacy.SyncPrivacyTask.AnonymousClass3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$3 r0 = new com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$3
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L59
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.bindings.Session r4 = r5.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5 = r6.getInternal$AMSKit_fullRelease()
            java.lang.String r6 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl"
            kotlin.jvm.internal.l.e(r7, r6)
            com.apple.mediaservices.amskit.bag.BagImpl r7 = (com.apple.mediaservices.amskit.bag.BagImpl) r7
            com.apple.mediaservices.amskit.bindings.IBag r6 = r7.getBag()
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r7 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r7 = r7.invoke(r8)
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask r4 = com.apple.mediaservices.amskit.bindings.privacy.SyncPrivacyTaskBindings.sync(r4, r5, r6, r7)
            r0.label = r2
            r5 = 0
            java.lang.Object r4 = r4.await(r5, r0)
            if (r4 != r9) goto L59
            return r9
        L59:
            com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
            com.apple.android.music.data.emoji.db.dao.d r5 = new com.apple.android.music.data.emoji.db.dao.d
            r6 = 1
            r5.<init>(r6)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r5)
            return r4
    }

    public final java.lang.Object sync(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.accounts.MediaAccount r6, com.apple.mediaservices.amskit.bag.BagService r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r8) {
            r4 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amskit.privacy.SyncPrivacyTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$1 r0 = (com.apple.mediaservices.amskit.privacy.SyncPrivacyTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$1 r0 = new com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L53
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.bindings.Session r4 = r5.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5 = r6.getInternal$AMSKit_fullRelease()
            java.lang.String r6 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"
            kotlin.jvm.internal.l.e(r7, r6)
            com.apple.mediaservices.amskit.bag.BagServiceImpl r7 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r7
            com.apple.mediaservices.amskit.bindings.BagService r6 = r7.getBag()
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask r4 = com.apple.mediaservices.amskit.bindings.privacy.SyncPrivacyTaskBindings.sync(r4, r5, r6)
            r0.label = r2
            r5 = 0
            java.lang.Object r4 = r4.await(r5, r0)
            if (r4 != r8) goto L53
            return r8
        L53:
            com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
            K.D r5 = new K.D
            r6 = 5
            r5.<init>(r6)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r5)
            return r4
    }
}
