package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0083@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"adapt", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "keepAlive", "Lorg/bytedeco/javacpp/Pointer;", "(Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AccountProviderKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.AccountProviderKt$adapt$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.AccountProviderKt", f = "AccountProvider.kt", l = {86}, m = "adapt")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;

        public AnonymousClass1(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.AccountProviderKt.AnonymousClass1> r1) {
                r0 = this;
                r0.<init>(r1)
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
                r2 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.AccountProviderKt.access$adapt(r2, r2, r1)
                return r1
        }
    }

    public static final /* synthetic */ java.lang.Object access$adapt(com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r0, org.bytedeco.javacpp.Pointer r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = adapt(r0, r1, r2)
            return r0
    }

    private static final java.lang.Object adapt(com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r4, org.bytedeco.javacpp.Pointer r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r6) {
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.accounts.AccountProviderKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amskit.accounts.AccountProviderKt$adapt$1 r0 = (com.apple.mediaservices.amskit.accounts.AccountProviderKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.AccountProviderKt$adapt$1 r0 = new com.apple.mediaservices.amskit.accounts.AccountProviderKt$adapt$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L3b
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            r0.label = r3
            java.lang.Object r6 = r4.awaitNullable(r5, r0)
            if (r6 != r1) goto L3b
            return r1
        L3b:
            com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
            com.apple.mediaservices.amskit.AMSException r4 = r6.exceptionOrNull()
            if (r4 == 0) goto L51
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r5 = r6.exceptionOrNull()
            kotlin.jvm.internal.l.d(r5)
            com.apple.mediaservices.amskit.bindings.Expected r4 = r4.failure(r5)
            return r4
        L51:
            java.lang.Object r4 = r6.getOrNull()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr r4 = (com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr) r4
            if (r4 != 0) goto L61
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            r5 = 0
            com.apple.mediaservices.amskit.bindings.Expected r4 = r4.success(r5)
            return r4
        L61:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.accounts.MediaAccount r6 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r4 = r4.toShared()
            r6.<init>(r4)
            com.apple.mediaservices.amskit.bindings.Expected r4 = r5.success(r6)
            return r4
    }
}
