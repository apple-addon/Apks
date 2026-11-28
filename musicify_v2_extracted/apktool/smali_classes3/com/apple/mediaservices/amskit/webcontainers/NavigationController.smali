.class public final Lcom/apple/mediaservices/amskit/webcontainers/NavigationController;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0006\u0010\u0008\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@\u00a2\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/NavigationController;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/NavigationController;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/NavigationController;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/NavigationController;",
        "getView",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "pushViewController",
        "",
        "webViewController",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;",
        "animated",
        "",
        "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/NavigationController;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/NavigationController;)V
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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/NavigationController;->internal:Lcom/apple/mediaservices/amskit/bindings/NavigationController;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/NavigationController;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/NavigationController;->internal:Lcom/apple/mediaservices/amskit/bindings/NavigationController;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/NavigationController;->internal:Lcom/apple/mediaservices/amskit/bindings/NavigationController;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ViewController;->getView()Lcom/apple/mediaservices/amskit/bindings/IView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getView(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IViewKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/IView;)Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final pushViewController(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/NavigationController;->internal:Lcom/apple/mediaservices/amskit/bindings/NavigationController;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebViewController;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/NavigationController;->pushViewController(Lcom/apple/mediaservices/amskit/bindings/ViewController;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/NavigationController;->internal:Lcom/apple/mediaservices/amskit/bindings/NavigationController;

    .line 12
    .line 13
    invoke-virtual {p1, p0, p3}, Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
