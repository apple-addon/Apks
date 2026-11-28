.class public Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;
.super Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/renderer/javanative/TimeRange;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "TimeRangeNativePtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<seamlesscomposer::TimeRange>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNative;

    move-result-object p0

    return-object p0
.end method

.method public native get()Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNative;
.end method
