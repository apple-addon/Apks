package com.apple.mediaservices.amskit.network;

import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.presentation.PageRequest;
import com.apple.mediaservices.amskit.presentation.PageRequestResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u0005\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePageRequest", "Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;", "Lcom/apple/mediaservices/amskit/presentation/PageRequest;", "(Lcom/apple/mediaservices/amskit/presentation/PageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface FinanceRequestHandler extends ExecuteHTTPRequestTask.IHandler {
    static /* synthetic */ Object handleAuthentication$suspendImpl(FinanceRequestHandler financeRequestHandler, AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation) {
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.Generic, "This handler does not perform authentication.", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
    }

    static /* synthetic */ Object handlePageRequest$suspendImpl(FinanceRequestHandler financeRequestHandler, PageRequest pageRequest, Continuation<? super Expected<PageRequestResult>> continuation) {
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.Generic, "This handler does not handle pageRequests.", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
    }

    default Object handleAuthentication(AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation) {
        return handleAuthentication$suspendImpl(this, authenticateRequest, continuation);
    }

    default Object handlePageRequest(PageRequest pageRequest, Continuation<? super Expected<PageRequestResult>> continuation) {
        return handlePageRequest$suspendImpl(this, pageRequest, continuation);
    }
}
