.class final Lcom/apple/mediaservices/amskit/webcontainers/WindowSceneAdaptor;
.super Lcom/apple/mediaservices/amskit/bindings/AndroidWindowScene;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0008\u001a\u00020\tH\u0016J\u0008\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WindowSceneAdaptor;",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidWindowScene;",
        "internal",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;)V",
        "getInternal",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;",
        "getSessionPersistentIdentifier",
        "",
        "getJVMView",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;",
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
.field private final internal:Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidWindowScene;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WindowSceneAdaptor;->internal:Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getInternal()Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WindowSceneAdaptor;->internal:Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;

    .line 2
    .line 3
    return-object p0
.end method

.method public getJVMView()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WindowSceneAdaptor;->internal:Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public getSessionPersistentIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WindowSceneAdaptor;->internal:Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;->getSessionPersistentIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
