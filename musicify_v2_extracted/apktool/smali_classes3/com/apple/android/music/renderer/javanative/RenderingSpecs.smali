.class public Lcom/apple/android/music/renderer/javanative/RenderingSpecs;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "RenderingSpecs"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "seamlesscomposer"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "composer/RenderingSpecs.hpp"
    }
    link = {
        "seamless-composer"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;)V
    .locals 0
    .param p1    # Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs;->allocate(Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate(Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;)V
    .param p1    # Lcom/apple/android/music/renderer/javanative/BaseRecipe$BaseRecipeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method


# virtual methods
.method public native automations()Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native recipe()Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
