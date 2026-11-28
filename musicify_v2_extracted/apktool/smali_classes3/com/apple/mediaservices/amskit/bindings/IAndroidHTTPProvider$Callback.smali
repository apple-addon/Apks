.class public final Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Callback"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0003\n\u0000\u0008\u0004\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0001\u0010\t\u001a\u00020\nH\u0087 \u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "complete",
        "",
        "response",
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;",
        "completeExceptionally",
        "throwable",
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
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final native complete(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;)V
    .param p1    # Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "jobject"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method

.method public final native completeExceptionally(Ljava/lang/Throwable;)V
    .param p1    # Ljava/lang/Throwable;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "jthrowable"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method
