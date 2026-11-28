.class Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ScannerPolicy"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->bloomFilterForScannedItems:Lcom/google/common/hash/BloomFilter;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->getMapKey(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->getMapKey(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->isInScannedItems(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget v1, p2, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 16
    .line 17
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    .line 18
    .line 19
    iget-object p2, p2, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 22
    .line 23
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 24
    .line 25
    sput-object p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->scanfile_name:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/io/File;->lastModified()J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 32
    .line 33
    sget p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->song_count:I

    .line 34
    .line 35
    add-int/lit8 p2, p2, 0x1

    .line 36
    .line 37
    sput p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->song_count:I

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const-string v1, ".wav"

    .line 44
    .line 45
    invoke-virtual {p2, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-eqz p2, :cond_1

    .line 50
    .line 51
    sget p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->song_count_wav:I

    .line 52
    .line 53
    add-int/lit8 p2, p2, 0x1

    .line 54
    .line 55
    sput p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->song_count_wav:I

    .line 56
    .line 57
    :cond_1
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    const-string v1, ".flac"

    .line 62
    .line 63
    invoke-virtual {p2, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-eqz p2, :cond_2

    .line 68
    .line 69
    sget p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->song_count_flac:I

    .line 70
    .line 71
    add-int/lit8 p2, p2, 0x1

    .line 72
    .line 73
    sput p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->song_count_flac:I

    .line 74
    .line 75
    :cond_2
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 76
    .line 77
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 78
    .line 79
    invoke-virtual {p2, v0}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 83
    .line 84
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->bloomFilterForScannedItems:Lcom/google/common/hash/BloomFilter;

    .line 85
    .line 86
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->getMapKey(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {p2, v0}, Lcom/google/common/hash/BloomFilter;->put(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :catch_0
    move-exception p2

    .line 95
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$300(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    return-void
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
    sget v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->scan_progress:F

    .line 2
    .line 3
    add-float/2addr v0, p1

    .line 4
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->scan_progress:F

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
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->saveToDb(Ljava/io/File;Lcom/hiby/music/sdk/MediaInfo;)V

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
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScannerPolicy;->saveToDb(Ljava/io/File;Lcom/hiby/music/sdk/MediaInfo;)V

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
