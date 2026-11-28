package com.apple.mediaservices.amskit.purchase;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\t\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/FinancePurchaseHandler;", "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;", "handler", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "<init>", "(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialog", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class FinancePurchaseHandler implements com.apple.mediaservices.amskit.purchase.PurchaseHandler {
    private final com.apple.mediaservices.amskit.network.FinanceRequestHandler handler;

    public FinancePurchaseHandler(com.apple.mediaservices.amskit.network.FinanceRequestHandler r2) {
            r1 = this;
            java.lang.String r0 = "handler"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.handler = r2
            return
    }

    @Override // com.apple.mediaservices.amskit.purchase.PurchaseHandler
    public java.lang.Object handleAuthentication(com.apple.mediaservices.amskit.authentication.AuthenticateRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.authentication.AuthenticateResult>> r2) {
            r0 = this;
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r0 = r0.handler
            java.lang.Object r0 = r0.handleAuthentication(r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.purchase.PurchaseHandler
    public java.lang.Object handleDialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>> r2) {
            r0 = this;
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r0 = r0.handler
            java.lang.Object r0 = r0.handleDialog(r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.purchase.PurchaseHandler
    public java.lang.Object handleOpenUrl(java.net.URL r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
            r0 = this;
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r0 = r0.handler
            java.lang.Object r0 = r0.handleOpenUrl(r1, r2)
            return r0
    }
}
