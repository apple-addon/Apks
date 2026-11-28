.class public Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe$CrossfadeRecipeNativePtr;,
        Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe$CrossfadeRecipeNative;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "seamlesscomposer"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "composer/CrossfadeRecipe.hpp"
    }
    link = {
        "seamless-composer"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native castoCrossfadeRecipe(Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;)Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe$CrossfadeRecipeNativePtr;
    .param p0    # Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::static_pointer_cast<seamlesscomposer::CrossfadeRecipe>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method
