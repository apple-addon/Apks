.class public Lcom/apple/android/music/renderer/javanative/Feature;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "Feature"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "seamlesscomposer"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "composer/Feature.hpp"
    }
    link = {
        "seamless-composer"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;)V
    .locals 0
    .param p1    # Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;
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
    invoke-direct {p0, p1}, Lcom/apple/android/music/renderer/javanative/Feature;->allocate(Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate(Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;)V
    .param p1    # Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public static native createSRef(Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;)Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;
    .param p0    # Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<seamlesscomposer::Feature>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public native duration()J
.end method
