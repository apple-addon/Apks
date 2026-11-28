.class public final Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0019\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0004\u0010\nJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;)V",
        "webViewController",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;",
        "view",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amskit/webcontainers/IView;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;",
        "present",
        "",
        "viewController",
        "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amskit/webcontainers/IView;)V
    .locals 1

    const-string v0, "webViewController"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebViewController;

    move-result-object p1

    invoke-static {p2}, Lcom/apple/mediaservices/amskit/webcontainers/IViewKt;->viewNativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IView;)Lcom/apple/mediaservices/amskit/bindings/AndroidView;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;->make(Lcom/apple/mediaservices/amskit/bindings/WebViewController;Lcom/apple/mediaservices/amskit/bindings/IView;)Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;

    move-result-object p1

    const-string p2, "make(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;-><init>(Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;)V

    return-void
.end method


# virtual methods
.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;

    .line 2
    .line 3
    return-object p0
.end method

.method public final present(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebViewController;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, p1, v1}, Lcom/apple/mediaservices/amskit/bindings/ViewController;->presentViewController(Lcom/apple/mediaservices/amskit/bindings/ViewController;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;

    .line 13
    .line 14
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
