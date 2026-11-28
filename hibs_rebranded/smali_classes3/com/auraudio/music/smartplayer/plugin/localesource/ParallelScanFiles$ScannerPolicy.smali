.class Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ScannerPolicy"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private getMapKey(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method private isInScannedItems(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->bloomFilterForScannedItems:Lcom/google/common/hash/BloomFilter;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;->getMapKey(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/common/hash/BloomFilter;->mightContain(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    return p1
.end method

.method private saveToDb(Ljava/io/File;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 3

    .line 1
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;->getMapKey(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 10
    .line 11
    invoke-static {v2, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$300(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget v1, p2, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 19
    .line 20
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    .line 21
    .line 22
    iget-object p2, p2, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 23
    .line 24
    iput-object p2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/io/File;->lastModified()J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 31
    .line 32
    const-class p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 33
    .line 34
    monitor-enter p2

    .line 35
    :try_start_0
    sget v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count:I

    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    sput v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count:I

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const-string v2, ".wav"

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    sget v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_wav:I

    .line 54
    .line 55
    add-int/lit8 v1, v1, 0x1

    .line 56
    .line 57
    sput v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_wav:I

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    :goto_0
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const-string v2, ".flac"

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    sget v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_flac:I

    .line 75
    .line 76
    add-int/lit8 v1, v1, 0x1

    .line 77
    .line 78
    sput v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_flac:I

    .line 79
    .line 80
    :cond_2
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    :try_start_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 82
    .line 83
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 84
    .line 85
    invoke-virtual {p2, v0}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :catch_0
    move-exception p2

    .line 90
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :goto_2
    :try_start_2
    monitor-exit p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 104
    throw p1
.end method


# virtual methods
.method public isSplitCUE()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onProgress(F)V
    .locals 1

    .line 1
    sget v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scan_progress:F

    .line 2
    .line 3
    add-float/2addr v0, p1

    .line 4
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scan_progress:F

    .line 5
    .line 6
    return-void
.end method

.method public onScanAudioFile(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    return-void
.end method

.method public onScanCueAudioList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation

    return-void
.end method

.method public onScanError(Ljava/io/File;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onScanMediaFile(Ljava/io/File;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;->saveToDb(Ljava/io/File;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onScanMediaPackage(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MediaPackage;)V
    .locals 1

    .line 1
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/MediaPackage;->infoList:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/hiby/music/sdk/MediaInfo;

    .line 18
    .line 19
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;->saveToDb(Ljava/io/File;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public useMediaFile()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
