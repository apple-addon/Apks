.class final Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u0016\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00190\t2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010\u001bJ\"\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00150\t2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH\u0096@\u00a2\u0006\u0002\u0010\u001dJ$\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0096@\u00a2\u0006\u0002\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020%H\u0016J\u0016\u0010\'\u001a\u00020(2\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00020*0\tH\u0016J\u0008\u0010+\u001a\u00020(H\u0016J\u001c\u0010,\u001a\u0008\u0012\u0004\u0012\u00020-0\t2\u0006\u0010.\u001a\u00020/H\u0096@\u00a2\u0006\u0002\u00100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000e\u00a8\u00061"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;",
        "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;",
        "webContainerOptions",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;",
        "webContainerPageContentsHandler",
        "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;)V",
        "result",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getResult",
        "()Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "setResult",
        "(Lcom/apple/mediaservices/amskit/bindings/Expected;)V",
        "handleAuthenticateRequest",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;",
        "request",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;",
        "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "handleAction",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "action",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "handleDialogRequest",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
        "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "didResolveWithResult",
        "(Lcom/apple/mediaservices/amskit/bindings/Expected;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "handleOpenUrl",
        "url",
        "Ljava/net/URL;",
        "type",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;",
        "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "didEncodeNetworkRequest",
        "Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
        "httpRequest",
        "didFinishPurchaseWithResult",
        "",
        "expected",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;",
        "didDismissController",
        "presentPrivacySplash",
        "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;",
        "privacyIdentifier",
        "",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private volatile result:Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;"
        }
    .end annotation
.end field

.field private final webContainerOptions:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

.field private final webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;)V
    .locals 1

    .line 1
    const-string v0, "webContainerOptions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "webContainerPageContentsHandler"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->webContainerOptions:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$getWebContainerPageContentsHandler$p(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;)Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public didDismissController()V
    .locals 0

    .line 1
    return-void
.end method

.method public didEncodeNetworkRequest(Lcom/apple/mediaservices/amskit/network/HTTPRequest;)Lcom/apple/mediaservices/amskit/network/HTTPRequest;
    .locals 1

    .line 1
    const-string v0, "httpRequest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->webContainerOptions:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;->getUserAgentOverride()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;

    .line 17
    .line 18
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;-><init>(Lcom/apple/mediaservices/amskit/network/HTTPRequest;)V

    .line 19
    .line 20
    .line 21
    const-string p1, "user-agent"

    .line 22
    .line 23
    invoke-virtual {v0, p1, p0}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->withHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->build()Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public didFinishPurchaseWithResult(Lcom/apple/mediaservices/amskit/bindings/Expected;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "expected"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public didResolveWithResult(Lcom/apple/mediaservices/amskit/bindings/Expected;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->setResult(Lcom/apple/mediaservices/amskit/bindings/Expected;)V

    .line 5
    .line 6
    .line 7
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 8
    .line 9
    new-instance p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 10
    .line 11
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public getResult()Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->result:Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    return-object p0
.end method

.method public handleAction(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    const-string p1, "An operation is not implemented: Not yet implemented handleAction"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lai/o;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public handleAuthenticateRequest(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;->handleAuthentication(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public handleDialogRequest(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 15
    .line 16
    new-instance v6, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleDialogRequest$2$dialog$1;

    .line 17
    .line 18
    invoke-direct {v6, v0}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleDialogRequest$2$dialog$1;-><init>(LNj/j;)V

    .line 19
    .line 20
    .line 21
    const/4 v7, 0x6

    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    move-object v3, p1

    .line 26
    invoke-direct/range {v2 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;ILkotlin/jvm/internal/g;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->access$getWebContainerPageContentsHandler$p(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;)Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p0, v2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;->handleDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 41
    .line 42
    return-object p0
.end method

.method public handleOpenUrl(Ljava/net/URL;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 39
    .line 40
    iget-object p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catchall_0
    move-exception v0

    .line 49
    move-object p0, v0

    .line 50
    move-object v5, p0

    .line 51
    goto :goto_2

    .line 52
    :catch_0
    move-exception v0

    .line 53
    move-object p0, v0

    .line 54
    goto :goto_3

    .line 55
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    sget-object p3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 73
    .line 74
    :try_start_1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 75
    .line 76
    iput-object p3, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;->L$0:Ljava/lang/Object;

    .line 77
    .line 78
    iput-object p3, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;->L$1:Ljava/lang/Object;

    .line 79
    .line 80
    iput v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler$handleOpenUrl$1;->label:I

    .line 81
    .line 82
    invoke-interface {p0, p1, p2, v0}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;->handleOpenUrl(Ljava/net/URL;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 86
    if-ne p0, v1, :cond_3

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_3
    move-object p0, p3

    .line 90
    move-object p1, p0

    .line 91
    :goto_1
    :try_start_2
    new-instance p2, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 92
    .line 93
    const/4 p3, 0x0

    .line 94
    invoke-direct {p2, p3}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Ljava/lang/Void;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 98
    .line 99
    .line 100
    move-result-object p0
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 101
    return-object p0

    .line 102
    :catchall_1
    move-exception v0

    .line 103
    move-object p0, v0

    .line 104
    move-object v5, p0

    .line 105
    move-object p1, p3

    .line 106
    goto :goto_2

    .line 107
    :catch_1
    move-exception v0

    .line 108
    move-object p0, v0

    .line 109
    move-object p1, p3

    .line 110
    goto :goto_3

    .line 111
    :goto_2
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 112
    .line 113
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 114
    .line 115
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 116
    .line 117
    const/16 v7, 0x28

    .line 118
    .line 119
    const/4 v8, 0x0

    .line 120
    const-string v3, "unknown jni error"

    .line 121
    .line 122
    const/4 v4, 0x0

    .line 123
    const/4 v6, 0x0

    .line 124
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    goto :goto_4

    .line 132
    :goto_3
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    :goto_4
    return-object p0
.end method

.method public presentPrivacySplash(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;->presentPrivacySplash(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public setResult(Lcom/apple/mediaservices/amskit/bindings/Expected;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;->result:Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    return-void
.end method
