package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u0005\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePageRequest", "Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;", "Lcom/apple/mediaservices/amskit/presentation/PageRequest;", "(Lcom/apple/mediaservices/amskit/presentation/PageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FinanceRequestHandler extends com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler {
    static /* synthetic */ java.lang.Object handleAuthentication$suspendImpl(com.apple.mediaservices.amskit.network.FinanceRequestHandler r9, com.apple.mediaservices.amskit.authentication.AuthenticateRequest r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.authentication.AuthenticateResult>> r11) {
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r7 = 56
            r8 = 0
            java.lang.String r3 = "This handler does not perform authentication."
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
    }

    static /* synthetic */ java.lang.Object handlePageRequest$suspendImpl(com.apple.mediaservices.amskit.network.FinanceRequestHandler r9, com.apple.mediaservices.amskit.presentation.PageRequest r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.presentation.PageRequestResult>> r11) {
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r7 = 56
            r8 = 0
            java.lang.String r3 = "This handler does not handle pageRequests."
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
    }

    default java.lang.Object handleAuthentication(com.apple.mediaservices.amskit.authentication.AuthenticateRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.authentication.AuthenticateResult>> r2) {
            r0 = this;
            java.lang.Object r0 = handleAuthentication$suspendImpl(r0, r1, r2)
            return r0
    }

    default java.lang.Object handlePageRequest(com.apple.mediaservices.amskit.presentation.PageRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.presentation.PageRequestResult>> r2) {
            r0 = this;
            java.lang.Object r0 = handlePageRequest$suspendImpl(r0, r1, r2)
            return r0
    }
}
