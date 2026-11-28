.class public final Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/BagUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Changes"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\t\u0010\u0007\u001a\u00020\u0005H\u0087 \u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "changedKeys",
        "Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;",
        "addedKeys",
        "removedKeys",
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
        "AMSCore::BagService::Changes"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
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
.method public final native addedKeys()Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "addedKeys"
        }
    .end annotation
.end method

.method public final native changedKeys()Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "changedKeys"
        }
    .end annotation
.end method

.method public final native removedKeys()Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "removedKeys"
        }
    .end annotation
.end method
