.class public final Lcom/apple/mediaservices/amskit/network/IHandlerAdaptorKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a#\u0010\u0006\u001a\u00020\t*\u00020\u00082\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;",
        "wrap",
        "(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;",
        "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;",
        "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;",
        "(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final wrap(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    instance-of v0, p0, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerWithAuthContext;

    if-eqz v0, :cond_0

    .line 13
    new-instance v0, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;

    invoke-direct {v0, p1, p2, p0}, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V

    .line 14
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object p1

    .line 15
    check-cast p0, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerWithAuthContext;

    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerWithAuthContext;->getAuthContext()Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    move-result-object p0

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    move-result-object p0

    .line 16
    invoke-static {p1, v0, p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->wrapFinanceRequestHandlerWithDefaultAuthContext(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 18
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    return-object p0

    :catchall_0
    move-exception p0

    .line 19
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception p1

    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p1

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;

    invoke-direct {v0, p1, p2, p0}, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V

    return-object v0
.end method

.method public static final wrap(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    instance-of v0, p0, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerWithAuthContext;

    if-eqz v0, :cond_0

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;

    move-object v1, p0

    check-cast v1, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    invoke-direct {v0, p1, p2, v1}, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object p1

    .line 4
    check-cast p0, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerWithAuthContext;

    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerWithAuthContext;->getAuthContext()Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    move-result-object p0

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    move-result-object p0

    .line 5
    invoke-static {p1, v0, p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->wrapFinanceRequestHandlerWithDefaultAuthContext(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    return-object p0

    :catchall_0
    move-exception p0

    .line 8
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception p1

    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p1

    .line 9
    :cond_0
    instance-of v0, p0, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    if-eqz v0, :cond_1

    .line 10
    new-instance v0, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;

    check-cast p0, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    invoke-direct {v0, p1, p2, p0}, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V

    return-object v0

    .line 11
    :cond_1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/IHandlerAdaptorImpl;

    invoke-direct {v0, p1, p2, p0}, Lcom/apple/mediaservices/amskit/network/IHandlerAdaptorImpl;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;)V

    return-object v0
.end method
