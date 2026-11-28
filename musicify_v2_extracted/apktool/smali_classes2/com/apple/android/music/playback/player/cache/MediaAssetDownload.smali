.class public final Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private volatile bytesTotal:J

.field private volatile bytesWritten:J

.field private volatile cancelled:Z

.field private volatile completed:Z

.field private final dataCondition:Landroid/os/ConditionVariable;

.field private volatile error:Ljava/io/IOException;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/ConditionVariable;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Landroid/os/ConditionVariable;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->dataCondition:Landroid/os/ConditionVariable;

    .line 11
    .line 12
    const-wide/16 v2, -0x1

    .line 13
    .line 14
    iput-wide v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->bytesTotal:J

    .line 15
    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    iput-wide v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->bytesWritten:J

    .line 19
    .line 20
    iput-boolean v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->completed:Z

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->error:Ljava/io/IOException;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public appendBytes(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->bytesWritten:J

    .line 2
    .line 3
    add-long/2addr v0, p1

    .line 4
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->bytesWritten:J

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->dataCondition:Landroid/os/ConditionVariable;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/os/ConditionVariable;->open()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getBytesTotal()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->bytesTotal:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getError()Ljava/io/IOException;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->error:Ljava/io/IOException;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasBytesAvailable(J)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->completed:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->cancelled:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->bytesWritten:J

    .line 10
    .line 11
    sub-long/2addr v0, p1

    .line 12
    const-wide/16 p0, 0x0

    .line 13
    .line 14
    cmp-long p0, v0, p0

    .line 15
    .line 16
    if-lez p0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method public hasError()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->error:Ljava/io/IOException;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public isCancelled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->cancelled:Z

    .line 2
    .line 3
    return p0
.end method

.method public isCompleted()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->completed:Z

    .line 2
    .line 3
    return p0
.end method

.method public setBytesTotal(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->bytesTotal:J

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->dataCondition:Landroid/os/ConditionVariable;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/os/ConditionVariable;->open()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setCancelled()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->cancelled:Z

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->dataCondition:Landroid/os/ConditionVariable;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/os/ConditionVariable;->open()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setCompleted()V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->bytesTotal:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->bytesWritten:J

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->bytesTotal:J

    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->completed:Z

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->dataCondition:Landroid/os/ConditionVariable;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/os/ConditionVariable;->open()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public setError(Ljava/io/IOException;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->error:Ljava/io/IOException;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->completed:Z

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->dataCondition:Landroid/os/ConditionVariable;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/os/ConditionVariable;->open()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public waitForData()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->dataCondition:Landroid/os/ConditionVariable;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/os/ConditionVariable;->close()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->dataCondition:Landroid/os/ConditionVariable;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/os/ConditionVariable;->block()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
