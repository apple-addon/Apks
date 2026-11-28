package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000O\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096A¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\n\u001a\u00020\u000fH\u0096A¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0096A¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\n\u001a\u00020\u0018H\u0096A¢\u0006\u0002\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001a"}, d2 = {"com/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory$make$1", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerWithAuthContext;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "authContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "getAuthContext", "()Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialog", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePageRequest", "Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;", "Lcom/apple/mediaservices/amskit/presentation/PageRequest;", "(Lcom/apple/mediaservices/amskit/presentation/PageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageViewFinanceHandler$Factory$make$1 implements com.apple.mediaservices.amskit.network.FinanceRequestHandlerWithAuthContext, com.apple.mediaservices.amskit.network.FinanceRequestHandler {
    private final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler $$delegate_0;
    private final com.apple.mediaservices.amskit.authentication.AuthContext authContext;

    public PageViewFinanceHandler$Factory$make$1(com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r1, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r2) {
            r0 = this;
            r0.<init>()
            r0.$$delegate_0 = r1
            com.apple.mediaservices.amskit.authentication.AuthContext r1 = com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory.access$getDefaultAuthContext$p(r2)
            r0.authContext = r1
            return
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerWithAuthContext
    public com.apple.mediaservices.amskit.authentication.AuthContext getAuthContext() {
            r0 = this;
            com.apple.mediaservices.amskit.authentication.AuthContext r0 = r0.authContext
            return r0
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandler
    public java.lang.Object handleAuthentication(com.apple.mediaservices.amskit.authentication.AuthenticateRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.authentication.AuthenticateResult>> r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r0 = r0.$$delegate_0
            java.lang.Object r0 = r0.handleAuthentication(r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public java.lang.Object handleDialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>> r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r0 = r0.$$delegate_0
            java.lang.Object r0 = r0.handleDialog(r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public java.lang.Object handleOpenUrl(java.net.URL r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r0 = r0.$$delegate_0
            java.lang.Object r0 = r0.handleOpenUrl(r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandler
    public java.lang.Object handlePageRequest(com.apple.mediaservices.amskit.presentation.PageRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.presentation.PageRequestResult>> r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r0 = r0.$$delegate_0
            java.lang.Object r0 = r0.handlePageRequest(r1, r2)
            return r0
    }
}
