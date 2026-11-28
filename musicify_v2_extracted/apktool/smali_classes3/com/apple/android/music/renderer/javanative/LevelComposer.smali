.class public Lcom/apple/android/music/renderer/javanative/LevelComposer;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "LevelComposer"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "seamlesscomposer"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "composer/LevelComposer.hpp"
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
    invoke-direct {p0}, Lcom/apple/android/music/renderer/javanative/LevelComposer;->allocate()V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/renderer/javanative/LevelComposerParams$LevelComposerParamsNativePtr;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/renderer/javanative/LevelComposer;->allocate(Lcom/apple/android/music/renderer/javanative/LevelComposerParams$LevelComposerParamsNativePtr;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocate(Lcom/apple/android/music/renderer/javanative/LevelComposerParams$LevelComposerParamsNativePtr;)V
    .param p1    # Lcom/apple/android/music/renderer/javanative/LevelComposerParams$LevelComposerParamsNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method


# virtual methods
.method public native compose(Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;)Lcom/apple/android/music/renderer/javanative/RecipeWithScore$RecipeWithScoreNativePtr;
    .param p1    # Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
