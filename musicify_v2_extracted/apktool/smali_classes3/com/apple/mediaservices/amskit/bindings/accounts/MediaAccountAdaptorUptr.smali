.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "toShared",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "IMediaAccount"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "::AMSCore"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final toShared()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;->from(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;)Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
