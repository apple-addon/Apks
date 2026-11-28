package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u0006\u001a\u00020\t*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "wrap", "(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IHandlerAdaptorKt {
    public static final com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor wrap(com.apple.mediaservices.amskit.network.FinanceRequestHandler r1, com.apple.mediaservices.amskit.AMSKit r2, Nj.G r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r1 instanceof com.apple.mediaservices.amskit.network.FinanceRequestHandlerWithAuthContext
            if (r0 == 0) goto L38
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r0 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl
            r0.<init>(r2, r3, r1)
            com.apple.mediaservices.amskit.bindings.Session r2 = r2.getSessionOrThrow()     // Catch: java.lang.Throwable -> L31
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerWithAuthContext r1 = (com.apple.mediaservices.amskit.network.FinanceRequestHandlerWithAuthContext) r1     // Catch: java.lang.Throwable -> L31
            com.apple.mediaservices.amskit.authentication.AuthContext r1 = r1.getAuthContext()     // Catch: java.lang.Throwable -> L31
            com.apple.mediaservices.amskit.bindings.AuthContext r1 = r1.getInternal$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L31
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.wrapFinanceRequestHandlerWithDefaultAuthContext(r2, r0, r1)     // Catch: java.lang.Throwable -> L31
            r0.close()
            kotlin.jvm.internal.l.d(r1)
            return r1
        L31:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L33
        L33:
            r2 = move-exception
            N5.b0.b(r0, r1)
            throw r2
        L38:
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r0 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl
            r0.<init>(r2, r3, r1)
            return r0
    }

    public static final com.apple.mediaservices.amskit.network.IHandlerAdaptor wrap(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler r2, com.apple.mediaservices.amskit.AMSKit r3, Nj.G r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.network.FinanceRequestHandlerWithAuthContext
            if (r0 == 0) goto L3b
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r0 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl
            r1 = r2
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r1 = (com.apple.mediaservices.amskit.network.FinanceRequestHandler) r1
            r0.<init>(r3, r4, r1)
            com.apple.mediaservices.amskit.bindings.Session r3 = r3.getSessionOrThrow()     // Catch: java.lang.Throwable -> L34
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerWithAuthContext r2 = (com.apple.mediaservices.amskit.network.FinanceRequestHandlerWithAuthContext) r2     // Catch: java.lang.Throwable -> L34
            com.apple.mediaservices.amskit.authentication.AuthContext r2 = r2.getAuthContext()     // Catch: java.lang.Throwable -> L34
            com.apple.mediaservices.amskit.bindings.AuthContext r2 = r2.getInternal$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L34
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.wrapFinanceRequestHandlerWithDefaultAuthContext(r3, r0, r2)     // Catch: java.lang.Throwable -> L34
            r0.close()
            kotlin.jvm.internal.l.d(r2)
            return r2
        L34:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L36
        L36:
            r3 = move-exception
            N5.b0.b(r0, r2)
            throw r3
        L3b:
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.network.FinanceRequestHandler
            if (r0 == 0) goto L47
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r0 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r2 = (com.apple.mediaservices.amskit.network.FinanceRequestHandler) r2
            r0.<init>(r3, r4, r2)
            return r0
        L47:
            com.apple.mediaservices.amskit.network.IHandlerAdaptorImpl r0 = new com.apple.mediaservices.amskit.network.IHandlerAdaptorImpl
            r0.<init>(r3, r4, r2)
            return r0
    }
}
