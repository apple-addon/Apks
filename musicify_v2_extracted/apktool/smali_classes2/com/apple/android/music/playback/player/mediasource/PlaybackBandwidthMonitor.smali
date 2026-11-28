.class public final Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/TransferListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;
    }
.end annotation


# static fields
.field public static final BITRATE_UNKNOWN:J = -0x1L

.field private static final MAX_BANDWIDTH_HISTORY:I = 0xa

.field private static final SMOOTHING_ALPHA:F = 0.75f

.field private static final TAG:Ljava/lang/String; = "BandwidthMonitor"


# instance fields
.field private final activeDataSources:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/google/android/exoplayer2/upstream/DataSource;",
            "Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;",
            ">;"
        }
    .end annotation
.end field

.field private final applicationContext:Landroid/content/Context;

.field private final bandwidthHistory:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->applicationContext:Landroid/content/Context;

    .line 9
    .line 10
    new-instance v0, LF/a;

    .line 11
    .line 12
    invoke-direct {v0}, LF/a;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->activeDataSources:Ljava/util/Map;

    .line 20
    .line 21
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    .line 23
    const/16 v1, 0xa

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 33
    .line 34
    new-instance v0, Landroid/content/IntentFilter;

    .line 35
    .line 36
    const-string v1, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 37
    .line 38
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p0, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public getAverageBitrate()J
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const-wide/16 v1, -0x1

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-wide v1

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v2, 0x1

    .line 19
    if-ne v1, v2, :cond_1

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->getBitrate()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    monitor-exit v0

    .line 35
    return-wide v1

    .line 36
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 37
    .line 38
    add-int/lit8 v3, v1, -0x1

    .line 39
    .line 40
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->getBitrate()J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    add-int/lit8 v4, v1, -0x2

    .line 51
    .line 52
    move v6, v4

    .line 53
    move-wide v4, v2

    .line 54
    :goto_0
    if-ltz v6, :cond_2

    .line 55
    .line 56
    iget-object v7, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    check-cast v7, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;

    .line 63
    .line 64
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->getBitrate()J

    .line 65
    .line 66
    .line 67
    move-result-wide v7

    .line 68
    const/high16 v9, 0x3f400000    # 0.75f

    .line 69
    .line 70
    long-to-float v7, v7

    .line 71
    mul-float/2addr v7, v9

    .line 72
    const/high16 v8, 0x3e800000    # 0.25f

    .line 73
    .line 74
    long-to-float v4, v4

    .line 75
    mul-float/2addr v4, v8

    .line 76
    add-float/2addr v4, v7

    .line 77
    float-to-long v4, v4

    .line 78
    add-long/2addr v2, v4

    .line 79
    add-int/lit8 v6, v6, -0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    int-to-long v4, v1

    .line 83
    div-long/2addr v2, v4

    .line 84
    monitor-exit v0

    .line 85
    return-wide v2

    .line 86
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    throw p0
.end method

.method public getCurrentBitrate()J
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const-wide/16 v2, -0x1

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-wide v2

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 19
    .line 20
    :goto_0
    if-ltz v1, :cond_2

    .line 21
    .line 22
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;

    .line 29
    .line 30
    invoke-virtual {v4}, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->getBitrate()J

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    const-wide/16 v6, 0x0

    .line 35
    .line 36
    cmp-long v6, v4, v6

    .line 37
    .line 38
    if-lez v6, :cond_1

    .line 39
    .line 40
    monitor-exit v0

    .line 41
    return-wide v4

    .line 42
    :cond_1
    add-int/lit8 v1, v1, -0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    monitor-exit v0

    .line 46
    return-wide v2

    .line 47
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    throw p0
.end method

.method public onBytesTransferred(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;ZI)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->activeDataSources:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->bytesTransferred:J

    .line 12
    .line 13
    int-to-long p3, p4

    .line 14
    add-long/2addr p1, p3

    .line 15
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->bytesTransferred:J

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    const-string p1, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onTransferEnd(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->activeDataSources:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->endTime:J

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onTransferInitializing(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onTransferStart(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)V
    .locals 0

    .line 1
    new-instance p2, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;

    .line 2
    .line 3
    invoke-direct {p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->activeDataSources:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {p3, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/16 p3, 0xa

    .line 18
    .line 19
    if-lt p1, p3, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-interface {p1, p3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->bandwidthHistory:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {p0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;->applicationContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
