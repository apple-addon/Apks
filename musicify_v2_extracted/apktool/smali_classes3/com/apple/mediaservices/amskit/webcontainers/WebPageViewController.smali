.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0008\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;",
        "webView",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "getWebView",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "loadRequest",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "request",
        "Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
        "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "AMSKit_fullRelease"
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWebView()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;->getWebView()Lcom/apple/mediaservices/amskit/bindings/IWebView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getWebView(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebViewKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/IWebView;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final loadRequest(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;->loadRequest(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;

    .line 12
    .line 13
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
