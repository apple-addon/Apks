.class public final Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Wrapper"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u0007B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0004\u0010\tB\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0004\u0010\u000bJ\u0011\u0010\u000c\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u000eH\u0083 \u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "obj",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IWindow;)V",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;)V",
        "allocate",
        "",
        "",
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


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V
    .locals 1

    const-string v0, "obj"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;->allocate(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V
    .locals 1

    const-string v0, "obj"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;->allocate(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/IWindow;)V
    .locals 1

    const-string v0, "obj"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 6
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;->allocate(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;)V
    .locals 1

    const-string v0, "obj"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;->allocate(Ljava/lang/Object;)V

    return-void
.end method

.method private final native allocate(Ljava/lang/Object;)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method
