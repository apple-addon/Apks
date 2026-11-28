package com.apple.mediaservices.amsfacade.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a.\u0010\u0005\u001a\u00020\u00022\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0086@¢\u0006\u0004\b\b\u0010\u0006\u001a\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "block", "apiExceptionToErrorCode", "(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "apiExceptionToOptional", "Lcom/apple/mediaservices/amskit/AMSException;", "e", "mapAmsException", "(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "TAG", "Ljava/lang/String;", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ErrorMappingKt {
    private static final java.lang.String TAG = "AmsErrorMapping";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToErrorCode$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.ErrorMappingKt", f = "ErrorMapping.kt", l = {12}, m = "apiExceptionToErrorCode")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;

        public AnonymousClass1(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.AnonymousClass1> r1) {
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
                java.lang.Object r1 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.apiExceptionToErrorCode(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToOptional$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.ErrorMappingKt", f = "ErrorMapping.kt", l = {26}, m = "apiExceptionToOptional")
    public static final class C42031<T> extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;

        public C42031(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.C42031> r1) {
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
                java.lang.Object r1 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.apiExceptionToOptional(r2, r1)
                return r1
        }
    }

    public static final java.lang.Object apiExceptionToErrorCode(p308oi.l<? super kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r7) {
            boolean r0 = r7 instanceof com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToErrorCode$1 r0 = (com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToErrorCode$1 r0 = new com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToErrorCode$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L4f com.apple.mediaservices.amskit.AMSException -> L52
            goto L3b
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            p020ai.r.b(r7)
            r0.label = r3     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L4f com.apple.mediaservices.amskit.AMSException -> L52
            java.lang.Object r7 = r6.invoke(r0)     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L4f com.apple.mediaservices.amskit.AMSException -> L52
            if (r7 != r1) goto L3b
            return r1
        L3b:
            com.apple.mediaservices.amsfacade.ErrorCode r7 = (com.apple.mediaservices.amsfacade.ErrorCode) r7     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L4f com.apple.mediaservices.amskit.AMSException -> L52
            return r7
        L3e:
            r0 = move-exception
            r6 = r0
            com.apple.mediaservices.amsfacade.ErrorCode r0 = new com.apple.mediaservices.amsfacade.ErrorCode
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
            java.lang.String r2 = r6.getMessage()
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            goto L58
        L4f:
            r0 = move-exception
            r6 = r0
            throw r6
        L52:
            r0 = move-exception
            r6 = r0
            com.apple.mediaservices.amsfacade.ErrorCode r0 = mapAmsException(r6)
        L58:
            return r0
    }

    public static final <T> java.lang.Object apiExceptionToOptional(p308oi.l<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super T> r5) {
            boolean r0 = r5 instanceof com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.C42031
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToOptional$1 r0 = (com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.C42031) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToOptional$1 r0 = new com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToOptional$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)     // Catch: java.lang.Exception -> L3c java.util.concurrent.CancellationException -> L3e
            return r5
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            r0.label = r3     // Catch: java.lang.Exception -> L3c java.util.concurrent.CancellationException -> L3e
            java.lang.Object r4 = r4.invoke(r0)     // Catch: java.lang.Exception -> L3c java.util.concurrent.CancellationException -> L3e
            if (r4 != r1) goto L3b
            return r1
        L3b:
            return r4
        L3c:
            r4 = 0
            return r4
        L3e:
            r4 = move-exception
            throw r4
    }

    public static final com.apple.mediaservices.amsfacade.ErrorCode mapAmsException(com.apple.mediaservices.amskit.AMSException r4) {
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r4, r0)
            long r0 = r4.errorCode
            int r0 = (int) r0
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.cancelled
            int r1 = r1.value
            if (r0 == r1) goto L9c
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.userCancelled
            int r1 = r1.value
            if (r0 != r1) goto L16
            goto L9c
        L16:
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState
            int r1 = r1.value
            if (r0 != r1) goto L20
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.ServiceUnavailable
            goto L9e
        L20:
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noBag
            int r1 = r1.value
            if (r0 == r1) goto L99
            r1 = 200(0xc8, float:2.8E-43)
            if (r1 > r0) goto L30
            r1 = 207(0xcf, float:2.9E-43)
            if (r0 >= r1) goto L30
            goto L99
        L30:
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noAccount
            int r1 = r1.value
            if (r0 != r1) goto L3a
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.AuthFailed
            goto L9e
        L3a:
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.acceptPrivacyFailed
            int r1 = r1.value
            if (r0 != r1) goto L44
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.PrivacyRequired
            goto L9e
        L44:
            r1 = 101(0x65, float:1.42E-43)
            if (r1 > r0) goto L4d
            r1 = 108(0x6c, float:1.51E-43)
            if (r0 >= r1) goto L4d
            goto L55
        L4d:
            r1 = 109(0x6d, float:1.53E-43)
            if (r1 > r0) goto L58
            r1 = 112(0x70, float:1.57E-43)
            if (r0 >= r1) goto L58
        L55:
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.AuthFailed
            goto L9e
        L58:
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.timeout
            int r1 = r1.value
            if (r0 == r1) goto L96
            r1 = 300(0x12c, float:4.2E-43)
            if (r1 > r0) goto L67
            r1 = 316(0x13c, float:4.43E-43)
            if (r0 >= r1) goto L67
            goto L96
        L67:
            r1 = 400(0x190, float:5.6E-43)
            if (r1 > r0) goto L72
            r1 = 411(0x19b, float:5.76E-43)
            if (r0 >= r1) goto L72
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
            goto L9e
        L72:
            r1 = 600(0x258, float:8.41E-43)
            if (r1 > r0) goto L7d
            r1 = 681(0x2a9, float:9.54E-43)
            if (r0 >= r1) goto L7d
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
            goto L9e
        L7d:
            r1 = 700(0x2bc, float:9.81E-43)
            if (r1 > r0) goto L88
            r1 = 800(0x320, float:1.121E-42)
            if (r0 >= r1) goto L88
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.UserCancelled
            goto L9e
        L88:
            r1 = 1200(0x4b0, float:1.682E-42)
            if (r1 > r0) goto L93
            r1 = 1211(0x4bb, float:1.697E-42)
            if (r0 >= r1) goto L93
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.AuthFailed
            goto L9e
        L93:
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
            goto L9e
        L96:
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.NetworkFailure
            goto L9e
        L99:
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
            goto L9e
        L9c:
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.UserCancelled
        L9e:
            com.apple.mediaservices.amsfacade.ErrorCode r2 = new com.apple.mediaservices.amsfacade.ErrorCode
            java.lang.String r3 = r4.getMessage()
            if (r3 != 0) goto La8
            java.lang.String r3 = r4.errorChain
        La8:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r3, r4)
            return r2
    }
}
