.class final Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/PlaybackEventControl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DownloadEventData"
.end annotation


# instance fields
.field assetQuality:Ljava/lang/String;

.field assetSize:J

.field assetType:I

.field downloadCompletedMs:J

.field downloadStartedMs:J

.field enqueueMs:J

.field prepareCompletedMs:J

.field preparedStartedMs:J

.field startMs:J


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    .line 3
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->assetSize:J

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->startMs:J

    .line 5
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->enqueueMs:J

    .line 6
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->preparedStartedMs:J

    .line 7
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->prepareCompletedMs:J

    .line 8
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->downloadStartedMs:J

    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->downloadCompletedMs:J

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;-><init>()V

    return-void
.end method
