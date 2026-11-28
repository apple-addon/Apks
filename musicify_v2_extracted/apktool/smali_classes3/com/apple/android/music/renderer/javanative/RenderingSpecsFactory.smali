.class public Lcom/apple/android/music/renderer/javanative/RenderingSpecsFactory;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "RenderingSpecsFactory"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "seamlesscomposer"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "composer/RenderingSpecsFactory.hpp"
    }
    link = {
        "seamless-composer"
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

.method public static native create(Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;)Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;
    .param p0    # Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
