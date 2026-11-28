.class public Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNative;
.super Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/renderer/javanative/TimeRange;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "TimeRangeNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "TimeRange"
    }
.end annotation


# direct methods
.method public constructor <init>(FF)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;-><init>(FF)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native begin()F
.end method

.method public native end()F
.end method
