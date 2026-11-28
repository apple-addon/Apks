.class public Lcom/apple/android/music/renderer/javanative/FeatureParams;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "FeatureParams"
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
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/renderer/javanative/FeatureParams;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate()V
.end method

.method public static native createSRef()Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<seamlesscomposer::FeatureParams>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public native beats()Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native downbeats()Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native duration()F
.end method

.method public native fadeIn()Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native fadeOut()Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native loudnessCurve()Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native phraseBoundaries()Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native setBeats(Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;)V
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public native setDownbeats(Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;)V
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public native setDuration(F)V
    .param p1    # F
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public native setFadeIn(Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;)V
    .param p1    # Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public native setFadeOut(Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;)V
    .param p1    # Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public native setLoudnessCurve(Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;)V
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public native setPhraseBoundaries(Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;)V
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method
