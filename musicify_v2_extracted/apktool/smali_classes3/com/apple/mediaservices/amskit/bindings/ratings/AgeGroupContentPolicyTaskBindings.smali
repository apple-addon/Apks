.class public final Lcom/apple/mediaservices/amskit/bindings/ratings/AgeGroupContentPolicyTaskBindings;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0087 \u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/ratings/AgeGroupContentPolicyTaskBindings;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "perform",
        "Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyResultTask;",
        "session",
        "Lcom/apple/mediaservices/amskit/bindings/Session;",
        "options",
        "Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;",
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
        "AgeGroupContentPolicyTask"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Ratings/AgeGroupContentPolicyTask.hpp"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ratings/AgeGroupContentPolicyTaskBindings;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ratings/AgeGroupContentPolicyTaskBindings;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/ratings/AgeGroupContentPolicyTaskBindings;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/ratings/AgeGroupContentPolicyTaskBindings;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ratings/AgeGroupContentPolicyTaskBindings;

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

.method public static final native perform(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyResultTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation
.end method
