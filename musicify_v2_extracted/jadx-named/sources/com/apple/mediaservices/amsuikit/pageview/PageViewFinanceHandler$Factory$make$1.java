package com.apple.mediaservices.amsuikit.pageview;

import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.network.FinanceRequestHandler;
import com.apple.mediaservices.amskit.network.FinanceRequestHandlerWithAuthContext;
import com.apple.mediaservices.amskit.presentation.PageRequest;
import com.apple.mediaservices.amskit.presentation.PageRequestResult;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000O\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096A¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\n\u001a\u00020\u000fH\u0096A¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0096A¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\n\u001a\u00020\u0018H\u0096A¢\u0006\u0002\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001a"}, m26487d2 = {"com/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory$make$1", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerWithAuthContext;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "authContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "getAuthContext", "()Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialog", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePageRequest", "Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;", "Lcom/apple/mediaservices/amskit/presentation/PageRequest;", "(Lcom/apple/mediaservices/amskit/presentation/PageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PageViewFinanceHandler$Factory$make$1 implements FinanceRequestHandlerWithAuthContext, FinanceRequestHandler {
    private final /* synthetic */ PageViewFinanceHandler $$delegate_0;
    private final AuthContext authContext;

    public PageViewFinanceHandler$Factory$make$1(PageViewFinanceHandler pageViewFinanceHandler, PageViewFinanceHandler.Factory factory) {
        this.$$delegate_0 = pageViewFinanceHandler;
        this.authContext = factory.defaultAuthContext;
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerWithAuthContext
    public AuthContext getAuthContext() {
        return this.authContext;
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandler
    public Object handleAuthentication(AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation) {
        return this.$$delegate_0.handleAuthentication(authenticateRequest, continuation);
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public Object handleDialog(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) {
        return this.$$delegate_0.handleDialog(dialogRequest, continuation);
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public Object handleOpenUrl(URL url, Continuation<? super Expected<Unit>> continuation) {
        return this.$$delegate_0.handleOpenUrl(url, continuation);
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandler
    public Object handlePageRequest(PageRequest pageRequest, Continuation<? super Expected<PageRequestResult>> continuation) {
        return this.$$delegate_0.handlePageRequest(pageRequest, continuation);
    }
}
