.class public Lcom/apple/android/music/playback/player/PlaybackEventControl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/PlaybackEventControl$Listener;,
        Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;,
        Lcom/apple/android/music/playback/player/PlaybackEventControl$AssetType;,
        Lcom/apple/android/music/playback/player/PlaybackEventControl$TriggerType;
    }
.end annotation


# static fields
.field public static final CACHED:I = 0x2

.field public static final CACHE_FAST:I = 0x6

.field public static final CATALOG:I = 0x3

.field public static final DOWNLOADED:I = 0x1

.field public static final HLS_FAST_PATH:I = 0x7

.field public static final HLS_SUBPLAYBACK_DISPATCH:I = 0x8

.field public static final LIVE_RADIO:I = 0x4

.field public static final NATURAL_TRANSITION:I = 0x2

.field public static final PROGRESSIVE_DOWNLOAD:I = 0x3

.field public static final PROGRESSIVE_DOWNLOAD_FAST:I = 0x5

.field public static final PURCHASED:I = 0x1

.field public static final SKIP:I = 0x3

.field public static final STREAMING:I = 0x4

.field private static final TAG:Ljava/lang/String; = "PlaybackEventControl"

.field public static final UPLOADED:I = 0x2

.field public static final USER_INITIATED:I = 0x1

.field public static final VALUE_UNKNOWN:I = -0x1


# instance fields
.field private assetCurrentDownloadedSize:J

.field private assetQuality:Ljava/lang/String;

.field private assetRequestCompletedMs:J

.field private assetRequestedMs:J

.field private assetUri:Ljava/lang/String;

.field private audioFirstDecodedBufferMs:J

.field private audioFirstFrameRenderedMs:J

.field private byteToPrepareCompleted:J

.field private currentPeriodUid:J

.field private final eventHandler:Landroid/os/Handler;

.field private eventStartTimestampMs:J

.field featureName:Ljava/lang/String;

.field private initialized:Z

.field private final listener:Lcom/apple/android/music/playback/player/PlaybackEventControl$Listener;

.field private mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

.field private prepareEndTimestampMs:J

.field private streamChangedTimestampMs:J

.field private streamSource:I

.field private triggerType:I

.field private uriToDownloadEventMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/PlaybackEventControl$Listener;Landroid/os/Handler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->listener:Lcom/apple/android/music/playback/player/PlaybackEventControl$Listener;

    .line 5
    .line 6
    new-instance p1, Landroid/os/Handler;

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventHandler:Landroid/os/Handler;

    .line 16
    .line 17
    new-instance p1, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->uriToDownloadEventMap:Ljava/util/Map;

    .line 23
    .line 24
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->resetEvent()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static synthetic a(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p2, p3, p0, p1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onDownloadStarted$14(Ljava/lang/String;J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p2, p3, p0, p1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onDownloadCompleted$15(Ljava/lang/String;J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/playback/player/PlaybackEventControl;JJI)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$startEvent$0(JJI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private createDownloadEventPayload(Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v0, "download-trigger"

    .line 7
    .line 8
    const-string v1, "playback"

    .line 9
    .line 10
    invoke-virtual {p0, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    iget v0, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->assetType:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    const-string v2, "asset-type"

    .line 19
    .line 20
    if-eq v0, v1, :cond_2

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    if-eq v0, v1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    :try_start_1
    const-string v0, "catalog"

    .line 30
    .line 31
    invoke-virtual {p0, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const-string v0, "uploaded"

    .line 38
    .line 39
    invoke-virtual {p0, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const-string v0, "purchased"

    .line 44
    .line 45
    invoke-virtual {p0, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    :cond_3
    :goto_0
    iget-object v0, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->assetQuality:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    const-string v1, "asset-quality"

    .line 53
    .line 54
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    :cond_4
    iget-wide v0, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->assetSize:J

    .line 58
    .line 59
    const-wide/16 v2, -0x1

    .line 60
    .line 61
    cmp-long v2, v0, v2

    .line 62
    .line 63
    if-eqz v2, :cond_5

    .line 64
    .line 65
    const-string v2, "asset-size"

    .line 66
    .line 67
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p0, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_5
    const-string v0, "enqueue-ms"

    .line 75
    .line 76
    iget-wide v1, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->enqueueMs:J

    .line 77
    .line 78
    iget-wide v3, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->startMs:J

    .line 79
    .line 80
    sub-long/2addr v1, v3

    .line 81
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {p0, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    const-string v0, "prepare-started-ms"

    .line 89
    .line 90
    iget-wide v1, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->preparedStartedMs:J

    .line 91
    .line 92
    iget-wide v3, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->startMs:J

    .line 93
    .line 94
    sub-long/2addr v1, v3

    .line 95
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {p0, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    const-string v0, "prepare-completed-ms"

    .line 103
    .line 104
    iget-wide v1, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->prepareCompletedMs:J

    .line 105
    .line 106
    iget-wide v3, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->startMs:J

    .line 107
    .line 108
    sub-long/2addr v1, v3

    .line 109
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {p0, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    const-string v0, "download-started-ms"

    .line 117
    .line 118
    iget-wide v1, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->downloadStartedMs:J

    .line 119
    .line 120
    iget-wide v3, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->startMs:J

    .line 121
    .line 122
    sub-long/2addr v1, v3

    .line 123
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {p0, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    const-string v0, "download-complete-ms"

    .line 131
    .line 132
    iget-wide v1, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->downloadCompletedMs:J

    .line 133
    .line 134
    iget-wide v3, p1, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->startMs:J

    .line 135
    .line 136
    sub-long/2addr v1, v3

    .line 137
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 142
    .line 143
    .line 144
    return-object p0

    .line 145
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    return-object p0
.end method

.method private createPlaybackEventPayload()Ljava/util/Map;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetRequestedMs:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    cmp-long v5, v1, v3

    .line 14
    .line 15
    const-string v6, "asset-request-ms"

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    :try_start_1
    iget-wide v8, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 21
    .line 22
    sub-long/2addr v1, v8

    .line 23
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v6, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p0

    .line 32
    goto/16 :goto_6

    .line 33
    .line 34
    :cond_0
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v6, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :goto_0
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetRequestCompletedMs:J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 42
    .line 43
    cmp-long v5, v1, v3

    .line 44
    .line 45
    const-string v6, "asset-request-complete-ms"

    .line 46
    .line 47
    if-eqz v5, :cond_1

    .line 48
    .line 49
    :try_start_2
    iget-wide v8, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 50
    .line 51
    sub-long/2addr v1, v8

    .line 52
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v6, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v0, v6, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    :goto_1
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->prepareEndTimestampMs:J

    .line 68
    .line 69
    cmp-long v5, v1, v3

    .line 70
    .line 71
    const-wide/16 v8, 0x0

    .line 72
    .line 73
    if-eqz v5, :cond_3

    .line 74
    .line 75
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 76
    .line 77
    sub-long/2addr v1, v5

    .line 78
    const-string v5, "prepare-completed-ms"

    .line 79
    .line 80
    cmp-long v6, v1, v8

    .line 81
    .line 82
    if-gez v6, :cond_2

    .line 83
    .line 84
    move-wide v1, v8

    .line 85
    :cond_2
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v0, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    :cond_3
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamChangedTimestampMs:J

    .line 93
    .line 94
    cmp-long v5, v1, v3

    .line 95
    .line 96
    if-eqz v5, :cond_5

    .line 97
    .line 98
    iget v5, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->triggerType:I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 99
    .line 100
    const/4 v6, 0x2

    .line 101
    const-string v10, "playback-start-offset-ms"

    .line 102
    .line 103
    if-ne v5, v6, :cond_4

    .line 104
    .line 105
    :try_start_3
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 106
    .line 107
    sub-long/2addr v1, v5

    .line 108
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v0, v10, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_4
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0, v10, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    :goto_2
    const-string v1, "playback-started-ms"

    .line 124
    .line 125
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamChangedTimestampMs:J

    .line 126
    .line 127
    iget-wide v10, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 128
    .line 129
    sub-long/2addr v5, v10

    .line 130
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    :cond_5
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->audioFirstFrameRenderedMs:J

    .line 138
    .line 139
    cmp-long v5, v1, v3

    .line 140
    .line 141
    if-eqz v5, :cond_6

    .line 142
    .line 143
    const-string v5, "first-audio-frame-ms"

    .line 144
    .line 145
    iget-wide v10, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 146
    .line 147
    sub-long/2addr v1, v10

    .line 148
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v0, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    :cond_6
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->audioFirstDecodedBufferMs:J

    .line 156
    .line 157
    cmp-long v3, v1, v3

    .line 158
    .line 159
    if-eqz v3, :cond_7

    .line 160
    .line 161
    const-string v3, "first-decoded-buffer-ms"

    .line 162
    .line 163
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 164
    .line 165
    sub-long/2addr v1, v4

    .line 166
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    :cond_7
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->featureName:Ljava/lang/String;

    .line 174
    .line 175
    if-eqz v1, :cond_8

    .line 176
    .line 177
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-nez v1, :cond_8

    .line 182
    .line 183
    const-string v1, "feature-name"

    .line 184
    .line 185
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->featureName:Ljava/lang/String;

    .line 186
    .line 187
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    :cond_8
    iget v1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamSource:I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 191
    .line 192
    const/4 v2, 0x3

    .line 193
    const-string v3, "bytes-to-prepare-completed"

    .line 194
    .line 195
    if-eq v1, v2, :cond_a

    .line 196
    .line 197
    const/4 v2, 0x5

    .line 198
    if-ne v1, v2, :cond_9

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_9
    :try_start_4
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    goto :goto_5

    .line 209
    :cond_a
    :goto_3
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->byteToPrepareCompleted:J

    .line 210
    .line 211
    const-wide/16 v4, -0x1

    .line 212
    .line 213
    cmp-long v4, v1, v4

    .line 214
    .line 215
    if-nez v4, :cond_b

    .line 216
    .line 217
    goto :goto_4

    .line 218
    :cond_b
    move-wide v8, v1

    .line 219
    :goto_4
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    :goto_5
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->writePlaybackTriggerType(Ljava/util/Map;)V

    .line 227
    .line 228
    .line 229
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->writePlaybackAssetType(Ljava/util/Map;)V

    .line 230
    .line 231
    .line 232
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->writePlaybackAssetQuality(Ljava/util/Map;)V

    .line 233
    .line 234
    .line 235
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->writePlaybackStreamSource(Ljava/util/Map;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 239
    .line 240
    .line 241
    return-object v0

    .line 242
    :goto_6
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    return-object v0
.end method

.method public static synthetic d(Lcom/apple/android/music/playback/player/PlaybackEventControl;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onRendererStreamChanged$7(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/playback/player/PlaybackEventControl;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onRenderedAudioFirstFrame$5(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/playback/player/PlaybackEventControl;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onFilledFirstDecodedBuffer$6(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/apple/android/music/playback/player/PlaybackEventControl;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onAssetRequested$8(JJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p2, p3, p0, p1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onDownloadProgressSize$13(Ljava/lang/String;J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/apple/android/music/playback/player/PlaybackEventControl;ILjava/lang/String;JJJJLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p11}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onDownloadAssetProperties$11(ILjava/lang/String;JJJJLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private isDataReady()Z
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->initialized:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 8
    .line 9
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v0, v2, v4

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    return v1

    .line 19
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    return v1

    .line 24
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetQuality:Ljava/lang/String;

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    return v1

    .line 29
    :cond_3
    cmp-long v0, v2, v4

    .line 30
    .line 31
    if-nez v0, :cond_4

    .line 32
    .line 33
    return v1

    .line 34
    :cond_4
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamChangedTimestampMs:J

    .line 35
    .line 36
    cmp-long v0, v2, v4

    .line 37
    .line 38
    if-nez v0, :cond_5

    .line 39
    .line 40
    return v1

    .line 41
    :cond_5
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->prepareEndTimestampMs:J

    .line 42
    .line 43
    cmp-long v0, v2, v4

    .line 44
    .line 45
    if-nez v0, :cond_6

    .line 46
    .line 47
    return v1

    .line 48
    :cond_6
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->audioFirstDecodedBufferMs:J

    .line 49
    .line 50
    cmp-long p0, v2, v4

    .line 51
    .line 52
    if-nez p0, :cond_7

    .line 53
    .line 54
    return v1

    .line 55
    :cond_7
    const/4 p0, 0x1

    .line 56
    return p0
.end method

.method public static synthetic j(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p2, p0, p1, p3}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onDownloadTotalSize$12(JLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/apple/android/music/playback/player/PlaybackEventControl;JLcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onPeriodCreated$2(JLcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/String;J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onDownloadCancelled$16(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$maybeEndEvent$1(J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->maybeEndEventInternal(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onAssetProperties$10(JLjava/lang/String;Ljava/lang/String;I)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 2
    .line 3
    cmp-long p1, v0, p1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput-object p3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetQuality:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetUri:Ljava/lang/String;

    .line 11
    .line 12
    const/4 p1, 0x3

    .line 13
    const/4 p2, 0x5

    .line 14
    if-eq p5, p1, :cond_1

    .line 15
    .line 16
    if-ne p5, p2, :cond_2

    .line 17
    .line 18
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/4 p3, 0x1

    .line 27
    if-eq p1, p3, :cond_2

    .line 28
    .line 29
    if-eq p1, p2, :cond_2

    .line 30
    .line 31
    const/4 p1, 0x4

    .line 32
    iput p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamSource:I

    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    iput p5, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamSource:I

    .line 36
    .line 37
    return-void
.end method

.method private synthetic lambda$onAssetRequestCompleted$9(JJ)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 2
    .line 3
    cmp-long p1, v0, p1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput-wide p3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetRequestCompletedMs:J

    .line 9
    .line 10
    return-void
.end method

.method private synthetic lambda$onAssetRequested$8(JJ)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 2
    .line 3
    cmp-long p1, v0, p1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput-wide p3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetRequestedMs:J

    .line 9
    .line 10
    return-void
.end method

.method private synthetic lambda$onDownloadAssetProperties$11(ILjava/lang/String;JJJJLjava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iput p1, v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->assetType:I

    .line 8
    .line 9
    iput-object p2, v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->assetQuality:Ljava/lang/String;

    .line 10
    .line 11
    iput-wide p3, v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->assetSize:J

    .line 12
    .line 13
    iput-wide p5, v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->startMs:J

    .line 14
    .line 15
    iput-wide p5, v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->enqueueMs:J

    .line 16
    .line 17
    iput-wide p7, v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->preparedStartedMs:J

    .line 18
    .line 19
    iput-wide p9, v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->prepareCompletedMs:J

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->uriToDownloadEventMap:Ljava/util/Map;

    .line 22
    .line 23
    invoke-interface {p0, p11, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private synthetic lambda$onDownloadCancelled$16(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->uriToDownloadEventMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->uriToDownloadEventMap:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private synthetic lambda$onDownloadCompleted$15(Ljava/lang/String;J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->uriToDownloadEventMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iput-wide p2, v0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->downloadCompletedMs:J

    .line 13
    .line 14
    iget-object p2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->listener:Lcom/apple/android/music/playback/player/PlaybackEventControl$Listener;

    .line 15
    .line 16
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->createDownloadEventPayload(Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;)Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-interface {p2, p3}, Lcom/apple/android/music/playback/player/PlaybackEventControl$Listener;->onDownloadEventData(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->uriToDownloadEventMap:Ljava/util/Map;

    .line 24
    .line 25
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private synthetic lambda$onDownloadProgressSize$13(Ljava/lang/String;J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetUri:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iput-wide p2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetCurrentDownloadedSize:J

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private synthetic lambda$onDownloadStarted$14(Ljava/lang/String;J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->uriToDownloadEventMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iput-wide p2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->downloadStartedMs:J

    .line 13
    .line 14
    return-void
.end method

.method private synthetic lambda$onDownloadTotalSize$12(JLjava/lang/String;)V
    .locals 6

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget v3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamSource:I

    .line 8
    .line 9
    const/4 v4, 0x5

    .line 10
    if-ne v3, v4, :cond_0

    .line 11
    .line 12
    const/4 v3, 0x6

    .line 13
    iput v3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamSource:I

    .line 14
    .line 15
    :cond_0
    iget-object v3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->uriToDownloadEventMap:Ljava/util/Map;

    .line 16
    .line 17
    invoke-interface {v3, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;

    .line 22
    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    if-nez v2, :cond_2

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->uriToDownloadEventMap:Ljava/util/Map;

    .line 29
    .line 30
    invoke-interface {p0, p3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    iget-wide v4, v3, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->assetSize:J

    .line 35
    .line 36
    cmp-long p0, v4, v0

    .line 37
    .line 38
    if-gtz p0, :cond_3

    .line 39
    .line 40
    iput-wide p1, v3, Lcom/apple/android/music/playback/player/PlaybackEventControl$DownloadEventData;->assetSize:J

    .line 41
    .line 42
    :cond_3
    :goto_0
    return-void
.end method

.method private synthetic lambda$onFilledFirstDecodedBuffer$6(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->audioFirstDecodedBufferMs:J

    .line 2
    .line 3
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 4
    .line 5
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->maybeEndEventInternal(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$onNaturalTransition$3(J)V
    .locals 1

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    iput v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->triggerType:I

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->initialized:Z

    .line 8
    .line 9
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->maybeEndEventInternal(J)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private synthetic lambda$onPeriodCreated$2(JLcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/String;J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 2
    .line 3
    cmp-long v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->resetEvent()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 11
    .line 12
    iput-object p3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 13
    .line 14
    iput-object p4, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->featureName:Ljava/lang/String;

    .line 15
    .line 16
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 17
    .line 18
    const-wide p3, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    cmp-long p1, p1, p3

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    iput-wide p5, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method private synthetic lambda$onPrepareComplete$4(JJ)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 2
    .line 3
    cmp-long p1, v0, p1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput-wide p3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->prepareEndTimestampMs:J

    .line 9
    .line 10
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetCurrentDownloadedSize:J

    .line 11
    .line 12
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->byteToPrepareCompleted:J

    .line 13
    .line 14
    return-void
.end method

.method private synthetic lambda$onRenderedAudioFirstFrame$5(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->audioFirstFrameRenderedMs:J

    .line 2
    .line 3
    return-void
.end method

.method private synthetic lambda$onRendererStreamChanged$7(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamChangedTimestampMs:J

    .line 2
    .line 3
    return-void
.end method

.method private synthetic lambda$startEvent$0(JJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->resetEvent()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 5
    .line 6
    iput-wide p3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 7
    .line 8
    iput p5, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->triggerType:I

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->initialized:Z

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic m(Lcom/apple/android/music/playback/player/PlaybackEventControl;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$maybeEndEvent$1(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private maybeEndEventInternal(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 2
    .line 3
    cmp-long p1, p1, v0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->isDataReady()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->listener:Lcom/apple/android/music/playback/player/PlaybackEventControl$Listener;

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->createPlaybackEventPayload()Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl$Listener;->onPlaybackEventData(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->resetEvent()V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic n(Lcom/apple/android/music/playback/player/PlaybackEventControl;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onAssetRequestCompleted$9(JJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/apple/android/music/playback/player/PlaybackEventControl;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onPrepareComplete$4(JJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(Lcom/apple/android/music/playback/player/PlaybackEventControl;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onNaturalTransition$3(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private postOrRun(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventHandler:Landroid/os/Handler;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static synthetic q(Lcom/apple/android/music/playback/player/PlaybackEventControl;JLjava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->lambda$onAssetProperties$10(JLjava/lang/String;Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private resetEvent()V
    .locals 5

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->currentPeriodUid:J

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iput-object v2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->eventStartTimestampMs:J

    .line 14
    .line 15
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->prepareEndTimestampMs:J

    .line 16
    .line 17
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->audioFirstFrameRenderedMs:J

    .line 18
    .line 19
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->audioFirstDecodedBufferMs:J

    .line 20
    .line 21
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamChangedTimestampMs:J

    .line 22
    .line 23
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetCurrentDownloadedSize:J

    .line 24
    .line 25
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->byteToPrepareCompleted:J

    .line 26
    .line 27
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetRequestedMs:J

    .line 28
    .line 29
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetRequestCompletedMs:J

    .line 30
    .line 31
    const/4 v0, -0x1

    .line 32
    iput v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->triggerType:I

    .line 33
    .line 34
    iput v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamSource:I

    .line 35
    .line 36
    iput-object v2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetQuality:Ljava/lang/String;

    .line 37
    .line 38
    iput-object v2, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetUri:Ljava/lang/String;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->initialized:Z

    .line 42
    .line 43
    return-void
.end method

.method private writePlaybackAssetQuality(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->assetQuality:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "asset-quality"

    .line 6
    .line 7
    invoke-interface {p1, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catch_0
    move-exception p0

    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private writePlaybackAssetType(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    const-string v1, "asset-type"

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :try_start_1
    const-string p0, "live-radio"

    .line 15
    .line 16
    invoke-interface {p1, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 21
    .line 22
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    const/4 v0, 0x1

    .line 27
    if-eq p0, v0, :cond_4

    .line 28
    .line 29
    const/4 v0, 0x2

    .line 30
    if-eq p0, v0, :cond_3

    .line 31
    .line 32
    const/4 v0, 0x3

    .line 33
    if-eq p0, v0, :cond_2

    .line 34
    .line 35
    const-string p0, "Unknown"

    .line 36
    .line 37
    invoke-interface {p1, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    const-string p0, "catalog"

    .line 42
    .line 43
    invoke-interface {p1, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_3
    const-string p0, "uploaded"

    .line 48
    .line 49
    invoke-interface {p1, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_4
    const-string p0, "purchased"

    .line 54
    .line 55
    invoke-interface {p1, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :catch_0
    move-exception p0

    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    :goto_0
    return-void
.end method

.method private writePlaybackStreamSource(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    const-string v1, "streaming"

    .line 11
    .line 12
    const-string v2, "stream-source"

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    :try_start_1
    invoke-interface {p1, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->streamSource:I

    .line 21
    .line 22
    packed-switch p0, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    const-string p0, "Unknown"

    .line 26
    .line 27
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_0
    const-string p0, "hls-subplayback-dispatch"

    .line 32
    .line 33
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_1
    const-string p0, "hls-fast-path"

    .line 38
    .line 39
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_2
    const-string p0, "cache-fast"

    .line 44
    .line 45
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_3
    const-string p0, "progressive-download-fast"

    .line 50
    .line 51
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_4
    invoke-interface {p1, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_5
    const-string p0, "progressive-download"

    .line 60
    .line 61
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_6
    const-string p0, "cached"

    .line 66
    .line 67
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_7
    const-string p0, "downloaded"

    .line 72
    .line 73
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :catch_0
    move-exception p0

    .line 78
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    :goto_0
    return-void

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private writePlaybackTriggerType(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackEventControl;->triggerType:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const-string v1, "playback-trigger"

    .line 5
    .line 6
    if-eq p0, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-eq p0, v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    :try_start_1
    const-string p0, "skip"

    .line 16
    .line 17
    invoke-interface {p1, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    const-string p0, "natural-transition"

    .line 22
    .line 23
    invoke-interface {p1, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    const-string p0, "user-initiated"

    .line 28
    .line 29
    invoke-interface {p1, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catch_0
    move-exception p0

    .line 34
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method


# virtual methods
.method public maybeEndEvent(J)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/q;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/apple/android/music/playback/player/q;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;J)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onAssetProperties(JILjava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/d;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move-wide v2, p1

    .line 5
    move v6, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/playback/player/d;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;JLjava/lang/String;Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onAssetRequestCompleted(J)V
    .locals 6

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v4

    .line 5
    new-instance v0, Lcom/apple/android/music/playback/player/t;

    .line 6
    .line 7
    move-object v1, p0

    .line 8
    move-wide v2, p1

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/player/t;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;JJ)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onAssetRequested(J)V
    .locals 6

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v4

    .line 5
    new-instance v0, Lcom/apple/android/music/playback/player/l;

    .line 6
    .line 7
    move-object v1, p0

    .line 8
    move-wide v2, p1

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/player/l;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;JJ)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onDownloadAssetProperties(Landroid/net/Uri;ILjava/lang/String;JJJJ)V
    .locals 14

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v13

    .line 17
    new-instance v1, Lcom/apple/android/music/playback/player/r;

    .line 18
    .line 19
    move-object v2, p0

    .line 20
    move/from16 v3, p2

    .line 21
    .line 22
    move-object/from16 v4, p3

    .line 23
    .line 24
    move-wide/from16 v5, p4

    .line 25
    .line 26
    move-wide/from16 v7, p6

    .line 27
    .line 28
    move-wide/from16 v9, p8

    .line 29
    .line 30
    move-wide/from16 v11, p10

    .line 31
    .line 32
    invoke-direct/range {v1 .. v13}, Lcom/apple/android/music/playback/player/r;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;ILjava/lang/String;JJJJLjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public onDownloadCancelled(Landroid/net/Uri;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v0, Lcom/apple/android/music/playback/player/i;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {v0, p0, v1, p1}, Lcom/apple/android/music/playback/player/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public onDownloadCompleted(Landroid/net/Uri;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    new-instance v2, Lcom/apple/android/music/playback/player/o;

    .line 22
    .line 23
    invoke-direct {v2, v0, v1, p0, p1}, Lcom/apple/android/music/playback/player/o;-><init>(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public onDownloadProgressSize(Landroid/net/Uri;J)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Lcom/apple/android/music/playback/player/j;

    .line 18
    .line 19
    invoke-direct {v0, p2, p3, p0, p1}, Lcom/apple/android/music/playback/player/j;-><init>(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public onDownloadStarted(Landroid/net/Uri;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    new-instance v2, Lcom/apple/android/music/playback/player/g;

    .line 22
    .line 23
    invoke-direct {v2, v0, v1, p0, p1}, Lcom/apple/android/music/playback/player/g;-><init>(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public onDownloadTotalSize(Landroid/net/Uri;J)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Lcom/apple/android/music/playback/player/p;

    .line 18
    .line 19
    invoke-direct {v0, p2, p3, p0, p1}, Lcom/apple/android/music/playback/player/p;-><init>(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public onFilledFirstDecodedBuffer()V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    new-instance v2, Lcom/apple/android/music/playback/player/s;

    .line 6
    .line 7
    invoke-direct {v2, p0, v0, v1}, Lcom/apple/android/music/playback/player/s;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;J)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onNaturalTransition(JJ)V
    .locals 0

    .line 1
    new-instance p1, Lcom/apple/android/music/playback/player/n;

    .line 2
    .line 3
    invoke-direct {p1, p0, p3, p4}, Lcom/apple/android/music/playback/player/n;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;J)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onPeriodCreated(JLcom/apple/android/music/playback/model/PlayerMediaItem;JLjava/lang/String;)V
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/f;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move-wide v2, p1

    .line 5
    move-object v4, p3

    .line 6
    move-wide v6, p4

    .line 7
    move-object v5, p6

    .line 8
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/playback/player/f;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;JLcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/String;J)V

    .line 9
    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onPrepareComplete(J)V
    .locals 6

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v4

    .line 5
    new-instance v0, Lcom/apple/android/music/playback/player/m;

    .line 6
    .line 7
    move-object v1, p0

    .line 8
    move-wide v2, p1

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/player/m;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;JJ)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onRenderPositionDiscontinuity(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    if-eq p3, v0, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    if-ne p3, v0, :cond_1

    .line 8
    .line 9
    check-cast p1, Ljava/lang/Long;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    check-cast p2, Ljava/lang/Long;

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide p1

    .line 21
    invoke-virtual {p0, v0, v1, p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onSkipTransition(JJ)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    check-cast p1, Ljava/lang/Long;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    check-cast p2, Ljava/lang/Long;

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 34
    .line 35
    .line 36
    move-result-wide p1

    .line 37
    invoke-virtual {p0, v0, v1, p1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onNaturalTransition(JJ)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onRenderedAudioFirstFrame()V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    new-instance v2, Lcom/apple/android/music/playback/player/e;

    .line 6
    .line 7
    invoke-direct {v2, p0, v0, v1}, Lcom/apple/android/music/playback/player/e;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;J)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onRendererStreamChanged(Ljava/lang/String;JJ)V
    .locals 0

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    new-instance p3, Lcom/apple/android/music/playback/player/h;

    .line 6
    .line 7
    invoke-direct {p3, p0, p1, p2}, Lcom/apple/android/music/playback/player/h;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;J)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p3}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onSkipTransition(JJ)V
    .locals 6

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v4

    .line 5
    const/4 v3, 0x3

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p3

    .line 8
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->startEvent(JIJ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public startEvent(JIJ)V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/k;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move-wide v2, p1

    .line 5
    move v6, p3

    .line 6
    move-wide v4, p4

    .line 7
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/playback/player/k;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;JJI)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->postOrRun(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
