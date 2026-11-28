.class public final Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u001b\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0087 \u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "hasValue",
        "",
        "rating",
        "Lcom/apple/mediaservices/amskit/bindings/ContentRating;",
        "valueOrDefault",
        "",
        "defaultValue",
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
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Android/library/src/main/cpp/ContentRatingHelpers.hpp"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final native hasValue(Lcom/apple/mediaservices/amskit/bindings/ContentRating;)Z
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/ContentRating;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "contentRatingHasValue"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation
.end method

.method public static final native valueOrDefault(Lcom/apple/mediaservices/amskit/bindings/ContentRating;J)J
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/ContentRating;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "contentRatingValueOrDefault"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation
.end method
