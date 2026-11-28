.class public final Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Iterable;
.implements Lpi/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$Iterator;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lorg/bytedeco/javacpp/Pointer;",
        "Ljava/lang/Iterable<",
        "Lkotlin/Pair<",
        "+",
        "Ljava/lang/String;",
        "+",
        "Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;",
        ">;>;",
        "Lpi/a;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010(\n\u0002\u0008\u0002\u0008\u0001\u0018\u00002\u00020\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002:\u0001\rB\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\t\u0010\u0008\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\tH\u0087 J\u001b\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u000cH\u0096\u0002\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "",
        "Lkotlin/Pair;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;",
        "<init>",
        "()V",
        "begin",
        "Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$Iterator;",
        "end",
        "iterator",
        "",
        "Iterator",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore::MarketingItem"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Marketing/MarketingItem.hpp"
    }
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
.method public final native begin()Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native end()Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap;->begin()Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap;->end()Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$iterator$1;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, v0, p0, v2}, Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$iterator$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$Iterator;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/q;->l(Loi/p;)LFj/j;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
