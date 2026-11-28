.class public Lcom/apple/android/mediaservices/javanative/FilePath;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "mediaplatform"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "FilePath.h"
    }
    link = {
        "mediaplatform"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/javanative/FilePath;->allocate(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method
