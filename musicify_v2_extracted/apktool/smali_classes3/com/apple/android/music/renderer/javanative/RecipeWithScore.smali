.class public Lcom/apple/android/music/renderer/javanative/RecipeWithScore;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/renderer/javanative/RecipeWithScore$RecipeWithScoreNativePtr;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "RecipeWithScore"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "seamlesscomposer"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "composer/RecipeWithScore.hpp"
    }
    link = {
        "seamless-composer"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/renderer/javanative/RecipeWithScore;->allocate(Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;FF)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate(Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;FF)V
    .param p1    # Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # F
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # F
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method


# virtual methods
.method public native crossingTime()F
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "crossingTime"
        }
    .end annotation
.end method

.method public native recipe()Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native score()F
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "score"
        }
    .end annotation
.end method
