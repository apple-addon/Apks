.class public Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI$SVFootHillPExchangeDataPtr;,
        Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI$SVFootHillPExchangeData;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "SVFootHillPExchangeData.h"
    }
    link = {
        "androidappmusic"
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
