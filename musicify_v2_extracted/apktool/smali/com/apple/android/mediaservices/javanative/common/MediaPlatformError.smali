.class public Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorConditionPtr;,
        Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorCondition;,
        Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "Error.h"
    }
    link = {
        "mediaplatform"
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
