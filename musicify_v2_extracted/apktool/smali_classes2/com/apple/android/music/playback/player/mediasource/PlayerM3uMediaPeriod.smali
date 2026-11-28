.class public Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaPeriod;
.super Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "PlayerM3uMediaPeriod"


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaPeriod;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;-><init>(Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaPeriod;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getSourceType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "m3u-streaming"

    .line 2
    .line 3
    return-object p0
.end method
