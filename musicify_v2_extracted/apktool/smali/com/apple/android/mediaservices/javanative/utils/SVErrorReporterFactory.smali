.class public Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporterFactory;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "SVErrorReporterFactory"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "androidmediaservices"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "SVErrorReporterFactory.hpp"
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

.method public static native create(I)Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "androidmediaservices::SVErrorReporterFactory::SVErrorReporterType"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
