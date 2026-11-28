.class Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SavedDbThread"
.end annotation


# static fields
.field private static final BATCH_SIZE:I = 0x3e8


# instance fields
.field count:I

.field private mIsIncrementScan:Z

.field volatile mQuit:Z

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 2
    .line 3
    const-string p1, "SavedDbThread"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->count:I

    .line 10
    .line 11
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->mIsIncrementScan:Z

    .line 12
    .line 13
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->mQuit:Z

    .line 14
    .line 15
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->mIsIncrementScan:Z

    .line 16
    .line 17
    return-void
.end method

.method private processAudioItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;Ljava/util/List;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->count:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->count:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->checkValid()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->mQuit:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/LinkedBlockingQueue;->size()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/2addr v0, v1

    .line 30
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v2, ""

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scanfile_name:Ljava/lang/String;

    .line 48
    .line 49
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getKeyForSort(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const/4 v2, 0x0

    .line 62
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 63
    .line 64
    .line 65
    move-result-wide v0

    .line 66
    iput-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 67
    .line 68
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 69
    .line 70
    const-string v1, "/"

    .line 71
    .line 72
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->StringToAscII3(Ljava/lang/String;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v0

    .line 84
    iput-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 85
    .line 86
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    const/16 v1, 0x3e8

    .line 94
    .line 95
    if-ge v0, v1, :cond_1

    .line 96
    .line 97
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    :cond_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-lt p1, v1, :cond_2

    .line 105
    .line 106
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->saveBatch(Ljava/util/List;)V

    .line 107
    .line 108
    .line 109
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 110
    .line 111
    .line 112
    :cond_2
    return-void
.end method

.method private saveBatch(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->beginTransaction()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    if-ge v1, v0, :cond_3

    .line 17
    .line 18
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->save()Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 28
    .line 29
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-static {v3, v2}, Lcom/auraudio/music/smartplayer/meta/Style;->createStyleForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 37
    .line 38
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-static {v3, v2}, Lcom/auraudio/music/smartplayer/meta/Artist;->createArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 46
    .line 47
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-static {v3, v2}, Lcom/auraudio/music/smartplayer/meta/Album;->createAlbumForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 52
    .line 53
    .line 54
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 55
    .line 56
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-static {v3, v2}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->createAlbumArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 61
    .line 62
    .line 63
    rem-int/lit8 v2, v1, 0xa

    .line 64
    .line 65
    if-nez v2, :cond_2

    .line 66
    .line 67
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->mQuit:Z

    .line 68
    .line 69
    if-eqz v2, :cond_2

    .line 70
    .line 71
    add-int/lit8 v2, v0, -0x1

    .line 72
    .line 73
    sub-int/2addr v2, v1

    .line 74
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 75
    .line 76
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 77
    .line 78
    invoke-virtual {v3}, Ljava/util/concurrent/LinkedBlockingQueue;->size()I

    .line 79
    .line 80
    .line 81
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    add-int/2addr v3, v2

    .line 83
    const-string v2, ""

    .line 84
    .line 85
    if-lez v3, :cond_1

    .line 86
    .line 87
    :try_start_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    goto :goto_1

    .line 103
    :catchall_0
    move-exception p1

    .line 104
    goto :goto_5

    .line 105
    :catch_0
    move-exception p1

    .line 106
    goto :goto_3

    .line 107
    :cond_1
    :goto_1
    sput-object v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scanfile_name:Ljava/lang/String;

    .line 108
    .line 109
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_3
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->setTransactionSuccessful()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    .line 114
    .line 115
    :goto_2
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 116
    .line 117
    .line 118
    goto :goto_4

    .line 119
    :goto_3
    :try_start_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :goto_4
    return-void

    .line 124
    :goto_5
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 125
    .line 126
    .line 127
    throw p1
.end method


# virtual methods
.method public quit()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->mQuit:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 5
    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Thread;->join()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception v0

    .line 12
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    return-void
.end method

.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$500(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    sput-boolean v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isSorting:Z

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$100()Lorg/apache/log4j/Logger;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "SavedDbThread start"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v2, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    :cond_0
    :goto_0
    :try_start_0
    iget-boolean v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->mQuit:Z

    .line 29
    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 33
    .line 34
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 43
    .line 44
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 45
    .line 46
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 47
    .line 48
    const-wide/16 v5, 0x64

    .line 49
    .line 50
    invoke-virtual {v3, v5, v6, v4}, Ljava/util/concurrent/LinkedBlockingQueue;->poll(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 55
    .line 56
    if-eqz v3, :cond_0

    .line 57
    .line 58
    invoke-direct {p0, v3, v2, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->processAudioItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;Ljava/util/List;Ljava/util/List;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v3}, Ljava/lang/Thread;->interrupt()V

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 70
    .line 71
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/util/concurrent/LinkedBlockingQueue;->poll()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 78
    .line 79
    if-eqz v3, :cond_3

    .line 80
    .line 81
    invoke-direct {p0, v3, v2, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->processAudioItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;Ljava/util/List;Ljava/util/List;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-nez v3, :cond_4

    .line 90
    .line 91
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->saveBatch(Ljava/util/List;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 95
    .line 96
    .line 97
    :cond_4
    const-string v2, ""

    .line 98
    .line 99
    sput-object v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scanfile_name:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$100()Lorg/apache/log4j/Logger;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    const-string v3, "SavedDbThread end 0"

    .line 106
    .line 107
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Style;->saveAll()V

    .line 111
    .line 112
    .line 113
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Artist;->saveAll()V

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Album;->saveAll()V

    .line 117
    .line 118
    .line 119
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->saveAll()V

    .line 120
    .line 121
    .line 122
    const/4 v2, 0x1

    .line 123
    sput-boolean v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isSorting:Z

    .line 124
    .line 125
    const/4 v2, 0x0

    .line 126
    :try_start_1
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    const-string v4, "SELECT COUNT(*) FROM AudioItem"

    .line 131
    .line 132
    invoke-virtual {v3, v4, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    if-eqz v2, :cond_5

    .line 137
    .line 138
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_5

    .line 143
    .line 144
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    sput v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->totalDbSongsCount:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :catchall_0
    move-exception v0

    .line 152
    goto :goto_7

    .line 153
    :cond_5
    :goto_2
    if-eqz v2, :cond_6

    .line 154
    .line 155
    :goto_3
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 156
    .line 157
    .line 158
    goto :goto_4

    .line 159
    :catch_1
    :try_start_2
    iget v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->count:I

    .line 160
    .line 161
    sput v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->totalDbSongsCount:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 162
    .line 163
    if-eqz v2, :cond_6

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_6
    :goto_4
    sget v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->totalDbSongsCount:I

    .line 167
    .line 168
    iget v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->count:I

    .line 169
    .line 170
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    sput v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->maxSortProgress:I

    .line 175
    .line 176
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->curSortProgress:I

    .line 177
    .line 178
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 179
    .line 180
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$600(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)V

    .line 181
    .line 182
    .line 183
    sget v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->maxSortProgress:I

    .line 184
    .line 185
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->curSortProgress:I

    .line 186
    .line 187
    :try_start_3
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->mIsIncrementScan:Z

    .line 188
    .line 189
    if-eqz v0, :cond_7

    .line 190
    .line 191
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->addNewRecentAddFile(Ljava/util/List;)V

    .line 192
    .line 193
    .line 194
    goto :goto_6

    .line 195
    :catch_2
    move-exception v0

    .line 196
    goto :goto_5

    .line 197
    :cond_7
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->updateRecentAddFile(Ljava/util/List;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 198
    .line 199
    .line 200
    goto :goto_6

    .line 201
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 202
    .line 203
    .line 204
    :goto_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$100()Lorg/apache/log4j/Logger;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    new-instance v1, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 211
    .line 212
    .line 213
    const-string v2, "SavedDbThread end. count = "

    .line 214
    .line 215
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    iget v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->count:I

    .line 219
    .line 220
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    return-void

    .line 231
    :goto_7
    if-eqz v2, :cond_8

    .line 232
    .line 233
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 234
    .line 235
    .line 236
    :cond_8
    throw v0
.end method
