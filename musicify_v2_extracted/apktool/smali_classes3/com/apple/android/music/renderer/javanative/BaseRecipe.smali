.class public Lcom/apple/android/music/renderer/javanative/BaseRecipe;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "BaseRecipe"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "seamlesscomposer"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "composer/BaseRecipe.hpp"
    }
    link = {
        "seamless-composer"
    }
.end annotation


# direct methods
.method public constructor <init>(FLcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/renderer/javanative/BaseRecipe;->allocate(FLcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate(FLcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;)V
    .param p1    # F
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public static native createSRef(FLcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;)Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;
    .param p0    # F
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<seamlesscomposer::BaseRecipe>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public native secondTrackOffset()F
.end method

.method public native transitionRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
