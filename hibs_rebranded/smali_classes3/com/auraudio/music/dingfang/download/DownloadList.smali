.class public Lcom/auraudio/music/dingfang/download/DownloadList;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;
    }
.end annotation


# static fields
.field public static final mMaxThreadNum:I = 0x5


# instance fields
.field private TAG:Ljava/lang/String;

.field private mContext:Landroid/content/Context;

.field private mCurrentDownloadList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;",
            ">;"
        }
    .end annotation
.end field

.field private mDownloadWaitList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;",
            ">;"
        }
    .end annotation
.end field

.field private mDownoadListNotifyListener:Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;

.field private mSingleThreadExecutor:Ljava/util/concurrent/ExecutorService;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "DownloadList"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->trimDatabase()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownoadListNotifyListener:Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/download/DownloadList;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/download/DownloadList;->addSongListToDB(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addSongListToDB(Ljava/lang/String;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    new-instance v2, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v3, Ljava/io/File;

    .line 9
    .line 10
    invoke-direct {v3, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_3

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v4, ".iso"

    .line 28
    .line 29
    invoke-virtual {p1, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-interface {p1, v3}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-ge v1, v3, :cond_2

    .line 54
    .line 55
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-eqz v3, :cond_0

    .line 60
    .line 61
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Lcom/hiby/music/sdk/MediaInfo;

    .line 66
    .line 67
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    :cond_0
    add-int/2addr v1, v0

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-interface {p1, v4}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-eqz p1, :cond_2

    .line 89
    .line 90
    new-instance v4, Lcom/activeandroid/query/Delete;

    .line 91
    .line 92
    invoke-direct {v4}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 93
    .line 94
    .line 95
    const-class v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 96
    .line 97
    invoke-virtual {v4, v5}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    iget-object v5, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 102
    .line 103
    new-array v0, v0, [Ljava/lang/Object;

    .line 104
    .line 105
    aput-object v5, v0, v1

    .line 106
    .line 107
    const-string v1, "Path=?"

    .line 108
    .line 109
    invoke-virtual {v4, v1, v0}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 114
    .line 115
    .line 116
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {v3}, Ljava/io/File;->lastModified()J

    .line 121
    .line 122
    .line 123
    move-result-wide v0

    .line 124
    iput-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 125
    .line 126
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 130
    .line 131
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->sortAudiosFromDownload(Landroid/content/Context;Ljava/util/List;)V

    .line 132
    .line 133
    .line 134
    :cond_3
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    new-instance v0, LH4/D;

    .line 139
    .line 140
    sget-object v1, LH4/D;->l:Ljava/lang/String;

    .line 141
    .line 142
    const/4 v2, -0x1

    .line 143
    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    return-void
.end method

.method private addSongToDB(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mSingleThreadExecutor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    :cond_0
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mSingleThreadExecutor:Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mSingleThreadExecutor:Ljava/util/concurrent/ExecutorService;

    .line 18
    .line 19
    new-instance v1, Lcom/auraudio/music/dingfang/download/DownloadList$2;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/download/DownloadList$2;-><init>(Lcom/auraudio/music/dingfang/download/DownloadList;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllWaitItem()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllDownloadingItem()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mSingleThreadExecutor:Ljava/util/concurrent/ExecutorService;

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 50
    .line 51
    .line 52
    :cond_2
    return-void
.end method

.method private getCurrentDownloadNum()I
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;-><init>(Landroid/content/ContentResolver;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;

    .line 19
    .line 20
    invoke-direct {v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    invoke-virtual {v1, v2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;->setFilterByStatus(I)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;->query(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;)Landroid/database/Cursor;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Landroid/database/Cursor;->requery()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/4 v3, 0x0

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    return v3

    .line 46
    :cond_0
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    const-string v1, "status"

    .line 53
    .line 54
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-ne v1, v2, :cond_0

    .line 63
    .line 64
    add-int/lit8 v3, v3, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 68
    .line 69
    .line 70
    return v3
.end method

.method private getDownloadingCursor()Landroid/database/Cursor;
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;->setFilterByStatus(I)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 11
    .line 12
    invoke-static {v1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;->query(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;)Landroid/database/Cursor;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method private startDownloadForComeFromImpl()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllDownloadingItem()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iput-object v1, v0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllWaitItem()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, v0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownloadWaitList:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v1, v0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownloadWaitList:Ljava/util/List;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 30
    .line 31
    iget v2, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadStatus:I

    .line 32
    .line 33
    const/4 v3, 0x4

    .line 34
    const/4 v4, 0x1

    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget-wide v2, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 38
    .line 39
    const-wide/16 v5, -0x1

    .line 40
    .line 41
    cmp-long v7, v2, v5

    .line 42
    .line 43
    if-eqz v7, :cond_1

    .line 44
    .line 45
    new-instance v2, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v3, "resume download  -->"

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iget-object v2, v0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 73
    .line 74
    iget-wide v5, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 75
    .line 76
    invoke-static {v2, v4, v5, v6}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->Update(Ljava/lang/String;IJ)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 77
    .line 78
    .line 79
    iget-object v2, v0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 80
    .line 81
    invoke-static {v2}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    iget-wide v3, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 86
    .line 87
    invoke-virtual {v2, v3, v4}, Lcom/auraudio/music/dingfang/download/DownloadClient;->resumeDownloadForId(J)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v3, "start new download  -->"

    .line 97
    .line 98
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 114
    .line 115
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-nez v2, :cond_2

    .line 120
    .line 121
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFile(Ljava/lang/String;)Z

    .line 128
    .line 129
    .line 130
    :cond_2
    iget-object v2, v0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 136
    .line 137
    iget-wide v5, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 138
    .line 139
    invoke-static {v2, v4, v5, v6}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->Update(Ljava/lang/String;IJ)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 140
    .line 141
    .line 142
    iget-object v7, v0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownoadListNotifyListener:Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;

    .line 143
    .line 144
    iget-object v8, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 145
    .line 146
    iget-object v9, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->musicName:Ljava/lang/String;

    .line 147
    .line 148
    iget-object v10, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->playUrl:Ljava/lang/String;

    .line 149
    .line 150
    iget-object v11, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->artists:Ljava/lang/String;

    .line 151
    .line 152
    iget-object v12, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->albumName:Ljava/lang/String;

    .line 153
    .line 154
    iget v13, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    .line 155
    .line 156
    iget-wide v14, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 157
    .line 158
    iget-boolean v1, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    .line 159
    .line 160
    move/from16 v16, v1

    .line 161
    .line 162
    invoke-interface/range {v7 .. v16}, Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;->canStartDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V

    .line 163
    .line 164
    .line 165
    :goto_0
    return-void
.end method

.method private trimDatabase()V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllDownloadingItem()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 22
    .line 23
    const-class v2, Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 24
    .line 25
    monitor-enter v2

    .line 26
    :try_start_0
    iget-object v3, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->TAG:Ljava/lang/String;

    .line 27
    .line 28
    new-instance v4, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v5, "DownloadList TrimDatabase downId "

    .line 34
    .line 35
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-wide v5, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 39
    .line 40
    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v3, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->TAG:Ljava/lang/String;

    .line 51
    .line 52
    new-instance v4, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v5, "DownloadList TrimDatabase handlePath "

    .line 58
    .line 59
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v3, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->TAG:Ljava/lang/String;

    .line 75
    .line 76
    new-instance v4, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v5, "DownloadList TrimDatabase downloadPath "

    .line 82
    .line 83
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iget-wide v3, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 99
    .line 100
    const-wide/16 v5, -0x1

    .line 101
    .line 102
    cmp-long v7, v3, v5

    .line 103
    .line 104
    if-nez v7, :cond_0

    .line 105
    .line 106
    iget-object v3, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->TAG:Ljava/lang/String;

    .line 107
    .line 108
    new-instance v4, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v5, "DownloadList TrimDatabase handle path is "

    .line 114
    .line 115
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v5, "  downlod id is -1, set status DownoadWait"

    .line 124
    .line 125
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    const/4 v3, 0x2

    .line 136
    iput v3, v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->status:I

    .line 137
    .line 138
    invoke-virtual {v1}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :catchall_0
    move-exception v0

    .line 143
    goto :goto_2

    .line 144
    :cond_0
    :goto_1
    monitor-exit v2

    .line 145
    goto/16 :goto_0

    .line 146
    .line 147
    :goto_2
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 148
    throw v0

    .line 149
    :cond_1
    return-void
.end method


# virtual methods
.method public UpdateDownloadWaitList(Ljava/lang/String;J)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllItem()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->TAG:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, " UpdateDownloadWaitList  --> "

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v4, "   "

    .line 21
    .line 22
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-ge v1, v2, :cond_3

    .line 41
    .line 42
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 47
    .line 48
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_0

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    iget-object v4, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->TAG:Ljava/lang/String;

    .line 58
    .line 59
    new-instance v5, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-static {v4, v5}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-nez v4, :cond_2

    .line 82
    .line 83
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_1

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    :goto_2
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 98
    .line 99
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/download/DownloadList;->updateCurrentDownloadInfoList(Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;J)V

    .line 100
    .line 101
    .line 102
    :cond_3
    return-void
.end method

.method public addCurrentDownloadInfoList(Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    iget-wide v2, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->Update(Ljava/lang/String;IJ)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public addWaitDownloadInfoInList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
    .locals 17

    .line 10
    :try_start_0
    new-instance v0, Lcom/activeandroid/query/Select;

    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    move-result-object v0

    const-string v1, "handlePath=?"

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    move-result-object v0

    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Lcom/activeandroid/Model;->delete()V

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    const-string v8, ""

    const-string v15, ""

    const/4 v10, -0x2

    const-wide/16 v11, -0x2

    const/4 v13, 0x2

    move-object v4, v0

    move-object/from16 v5, p1

    move-object/from16 v6, p3

    move-object/from16 v7, p2

    move-object/from16 v9, p4

    move/from16 v14, p5

    move-object/from16 v16, p6

    invoke-direct/range {v4 .. v16}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIZLjava/lang/String;Ljava/lang/String;)V

    .line 13
    invoke-virtual {v0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    .line 14
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public addWaitDownloadInfoInList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 13

    .line 6
    :try_start_0
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    const-string v5, ""

    const-string v12, ""

    const/4 v7, -0x2

    const-wide/16 v8, -0x2

    const/4 v10, 0x2

    move-object v1, v0

    move-object v2, p1

    move-object/from16 v3, p3

    move-object v4, p2

    move-object/from16 v6, p4

    move/from16 v11, p5

    invoke-direct/range {v1 .. v12}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIZLjava/lang/String;)V

    .line 7
    invoke-virtual {v0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 8
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 9
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->tryStartDownload()V

    return-void
.end method

.method public addWaitDownloadInfoInList(Lorg/json/JSONObject;IZ)V
    .locals 7

    .line 1
    :try_start_0
    new-instance v6, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    const/4 v4, 0x2

    move-object v0, v6

    move-object v2, p1

    move v3, p2

    move v5, p3

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;-><init>(Landroid/content/Context;Lorg/json/JSONObject;IIZ)V

    .line 2
    invoke-virtual {v6}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    move-result-object p1

    iget-object p2, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    const p3, 0x7f1302b8

    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 5
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->tryStartDownload()V

    return-void
.end method

.method public downloadCompleted(Ljava/lang/String;)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    const-string v0, "DownloadList"

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "###### downloadCompleted  filePath -->"

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    const/4 v1, 0x0

    .line 29
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ge v1, v2, :cond_5

    .line 36
    .line 37
    iget-object v2, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 44
    .line 45
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 46
    .line 47
    const-string v3, "DownloadList"

    .line 48
    .line 49
    new-instance v4, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string v5, "###### downloadCompleted  filePath -->"

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_0

    .line 74
    .line 75
    goto/16 :goto_4

    .line 76
    .line 77
    :cond_0
    invoke-virtual {p1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_4

    .line 82
    .line 83
    new-instance v3, Ljava/io/File;

    .line 84
    .line 85
    invoke-direct {v3, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    new-instance v4, Ljava/io/File;

    .line 89
    .line 90
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-direct {v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    :try_start_1
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_3

    .line 102
    .line 103
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 108
    .line 109
    .line 110
    iget-object v6, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 111
    .line 112
    invoke-static {v6}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    invoke-virtual {v5, v6}, Lh5/i;->b(Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    if-nez v5, :cond_2

    .line 121
    .line 122
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 127
    .line 128
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-direct {v6, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v5, v6, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->renameFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;)Z

    .line 140
    .line 141
    .line 142
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-virtual {v3}, Lh5/i;->g()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    iget-object v5, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 151
    .line 152
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 157
    .line 158
    iget-object v5, v5, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 159
    .line 160
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 161
    .line 162
    .line 163
    iget-object v6, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 164
    .line 165
    invoke-static {v6}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    if-eqz v5, :cond_1

    .line 174
    .line 175
    new-instance v5, Ljava/io/File;

    .line 176
    .line 177
    iget-object v6, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 178
    .line 179
    invoke-interface {v6, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 184
    .line 185
    iget-object v6, v6, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 186
    .line 187
    invoke-direct {v5, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v5}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    goto :goto_1

    .line 195
    :catchall_0
    move-exception p1

    .line 196
    goto/16 :goto_5

    .line 197
    .line 198
    :catch_0
    move-exception v3

    .line 199
    goto/16 :goto_2

    .line 200
    .line 201
    :cond_1
    new-instance v5, Ljava/io/File;

    .line 202
    .line 203
    new-instance v6, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 206
    .line 207
    .line 208
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 209
    .line 210
    .line 211
    iget-object v7, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 212
    .line 213
    invoke-static {v7}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    sget-object v7, Ljava/io/File;->separator:Ljava/lang/String;

    .line 221
    .line 222
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    iget-object v7, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 226
    .line 227
    invoke-interface {v7, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    check-cast v7, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 232
    .line 233
    iget-object v7, v7, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 234
    .line 235
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v6

    .line 242
    invoke-direct {v5, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v5}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 254
    .line 255
    new-instance v8, Ljava/lang/StringBuilder;

    .line 256
    .line 257
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    sget-object v3, Ljava/io/File;->separator:Ljava/lang/String;

    .line 264
    .line 265
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v9

    .line 272
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    invoke-direct {v7, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    new-instance v8, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 283
    .line 284
    new-instance v9, Ljava/io/File;

    .line 285
    .line 286
    invoke-direct {v9, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v9

    .line 293
    invoke-direct {v8, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    const/4 v9, 0x1

    .line 297
    invoke-virtual {v6, v7, v8, v9, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->CopyOrMoveFileForSAF(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)Z

    .line 298
    .line 299
    .line 300
    new-instance v6, Ljava/io/File;

    .line 301
    .line 302
    new-instance v7, Ljava/lang/StringBuilder;

    .line 303
    .line 304
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 305
    .line 306
    .line 307
    new-instance v8, Ljava/io/File;

    .line 308
    .line 309
    invoke-direct {v8, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v8}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v3

    .line 333
    invoke-direct {v6, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    move-object v4, v6

    .line 337
    goto :goto_3

    .line 338
    :cond_2
    invoke-virtual {v3, v4}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 339
    .line 340
    .line 341
    goto :goto_3

    .line 342
    :cond_3
    const-string v3, "DownloadList"

    .line 343
    .line 344
    new-instance v5, Ljava/lang/StringBuilder;

    .line 345
    .line 346
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 347
    .line 348
    .line 349
    const-string v6, "###### downloadCompleted  filePath -->"

    .line 350
    .line 351
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    const-string v6, "  file not exists"

    .line 358
    .line 359
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v5

    .line 366
    invoke-static {v3, v5}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 367
    .line 368
    .line 369
    goto :goto_3

    .line 370
    :goto_2
    :try_start_2
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 371
    .line 372
    .line 373
    :goto_3
    iget-object v3, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 374
    .line 375
    invoke-static {v3}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    invoke-virtual {v3}, Lcom/auraudio/music/dingfang/download/DownloadClient;->SendBroadcast()V

    .line 380
    .line 381
    .line 382
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->deletedForDownloadpath(Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    invoke-direct {p0, v2}, Lcom/auraudio/music/dingfang/download/DownloadList;->addSongToDB(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    const-string v2, "DownloadList"

    .line 396
    .line 397
    new-instance v3, Ljava/lang/StringBuilder;

    .line 398
    .line 399
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 400
    .line 401
    .line 402
    const-string v4, "###### downloadCompleted  remove -->"

    .line 403
    .line 404
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    :cond_4
    :goto_4
    add-int/lit8 v1, v1, 0x1

    .line 418
    .line 419
    goto/16 :goto_0

    .line 420
    .line 421
    :cond_5
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->tryStartDownload()V

    .line 422
    .line 423
    .line 424
    monitor-exit p0

    .line 425
    return-void

    .line 426
    :goto_5
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 427
    throw p1
.end method

.method public downloadCompletedForFailed(Ljava/lang/String;)V
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###### downloadCompletedForFailed  filePath -->"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "DownloadList"

    .line 19
    .line 20
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-ge v0, v2, :cond_3

    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 39
    .line 40
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_0

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string v5, "###### downloadCompletedForFailed  path -->"

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v1, v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-nez v4, :cond_1

    .line 74
    .line 75
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_2

    .line 80
    .line 81
    :cond_1
    iget-wide v2, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 82
    .line 83
    const/16 v4, 0x10

    .line 84
    .line 85
    const/16 v5, 0x1f7

    .line 86
    .line 87
    invoke-static {v2, v3, v4, v5}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->UpdateForFailed(JII)V

    .line 88
    .line 89
    .line 90
    new-instance v2, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    const-string v3, "###### downloadCompletedForFailed  remove -->"

    .line 96
    .line 97
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    :cond_2
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->tryStartDownload()V

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public downloadPause(Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "###### downloadPause  filePath -->"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "DownloadList"

    .line 22
    .line 23
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-ge v0, v2, :cond_2

    .line 34
    .line 35
    iget-object v2, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 42
    .line 43
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 44
    .line 45
    new-instance v4, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v5, "###### downloadPause  path -->"

    .line 51
    .line 52
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-static {v1, v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    if-eqz v3, :cond_1

    .line 66
    .line 67
    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-nez v4, :cond_0

    .line 72
    .line 73
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_1

    .line 78
    .line 79
    :cond_0
    iget-wide v2, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 80
    .line 81
    const/4 v4, 0x2

    .line 82
    const/4 v5, -0x1

    .line 83
    const/4 v6, 0x4

    .line 84
    invoke-static {v2, v3, v6, v4, v5}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->UpdateForFailed(JIII)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 85
    .line 86
    .line 87
    new-instance v2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v3, "###### downloadPause  remove -->"

    .line 93
    .line 94
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public queryAllDownloadingAndWaiting()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllDownloadingItem()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllWaitItem()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownloadWaitList:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public startDownload(Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;)V
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x5

    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownloadWaitList:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const-string v0, "DownloadList"

    .line 23
    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v2, "start new download  -->"

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/download/DownloadList;->addCurrentDownloadInfoList(Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;)V

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownoadListNotifyListener:Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;

    .line 50
    .line 51
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v4, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->musicName:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v5, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->playUrl:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v6, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->artists:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v7, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->albumName:Ljava/lang/String;

    .line 60
    .line 61
    iget v8, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    .line 62
    .line 63
    iget-wide v9, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 64
    .line 65
    iget-boolean v11, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    .line 66
    .line 67
    invoke-interface/range {v2 .. v11}, Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;->canStartDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    goto :goto_1

    .line 73
    :cond_0
    :goto_0
    monitor-exit p0

    .line 74
    return-void

    .line 75
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    throw p1
.end method

.method public tryStartDownlaodForFailed(Ljava/lang/String;)V
    .locals 13

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 3
    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllItem()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x5

    .line 16
    if-ge v1, v2, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-ge v1, v2, :cond_1

    .line 24
    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 30
    .line 31
    const-string v3, "DownloadList"

    .line 32
    .line 33
    new-instance v4, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v5, "###### downloadCompletedForFailed  path -->"

    .line 39
    .line 40
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-object v5, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_0

    .line 62
    .line 63
    const-string p1, "DownloadList"

    .line 64
    .line 65
    new-instance v0, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v1, "###### tryStartDownlaodForFailed  canStartDownload -->"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget-object v1, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v2}, Lcom/auraudio/music/dingfang/download/DownloadList;->addCurrentDownloadInfoList(Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;)V

    .line 88
    .line 89
    .line 90
    iget-object v3, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownoadListNotifyListener:Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;

    .line 91
    .line 92
    iget-object v4, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 93
    .line 94
    iget-object v5, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->musicName:Ljava/lang/String;

    .line 95
    .line 96
    iget-object v6, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->playUrl:Ljava/lang/String;

    .line 97
    .line 98
    iget-object v7, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->artists:Ljava/lang/String;

    .line 99
    .line 100
    iget-object v8, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->albumName:Ljava/lang/String;

    .line 101
    .line 102
    iget v9, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    .line 103
    .line 104
    iget-wide v10, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 105
    .line 106
    iget-boolean v12, v2, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    .line 107
    .line 108
    invoke-interface/range {v3 .. v12}, Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;->canStartDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :catchall_0
    move-exception p1

    .line 113
    goto :goto_2

    .line 114
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_1
    :goto_1
    monitor-exit p0

    .line 118
    return-void

    .line 119
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 120
    throw p1
.end method

.method public tryStartDownload()V
    .locals 11

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mCurrentDownloadList:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x5

    .line 12
    if-ge v0, v1, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownloadWaitList:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownloadWaitList:Ljava/util/List;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 30
    .line 31
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadStatus:I

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    if-ne v1, v2, :cond_0

    .line 35
    .line 36
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 37
    .line 38
    const-wide/16 v3, -0x1

    .line 39
    .line 40
    cmp-long v5, v1, v3

    .line 41
    .line 42
    if-eqz v5, :cond_0

    .line 43
    .line 44
    const-string v1, "DownloadList"

    .line 45
    .line 46
    new-instance v2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v3, "resume download  -->"

    .line 52
    .line 53
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v0}, Lcom/auraudio/music/dingfang/download/DownloadList;->addCurrentDownloadInfoList(Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 72
    .line 73
    invoke-static {v1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iget-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 78
    .line 79
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/dingfang/download/DownloadClient;->resumeDownloadForId(J)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :catchall_0
    move-exception v0

    .line 84
    goto :goto_1

    .line 85
    :cond_0
    const-string v1, "DownloadList"

    .line 86
    .line 87
    new-instance v2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v3, "start new download  -->"

    .line 93
    .line 94
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_1

    .line 116
    .line 117
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFile(Ljava/lang/String;)Z

    .line 124
    .line 125
    .line 126
    :cond_1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/dingfang/download/DownloadList;->addCurrentDownloadInfoList(Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;)V

    .line 127
    .line 128
    .line 129
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mDownoadListNotifyListener:Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;

    .line 130
    .line 131
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 132
    .line 133
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->musicName:Ljava/lang/String;

    .line 134
    .line 135
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->playUrl:Ljava/lang/String;

    .line 136
    .line 137
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->artists:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->albumName:Ljava/lang/String;

    .line 140
    .line 141
    iget v7, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    .line 142
    .line 143
    iget-wide v8, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 144
    .line 145
    iget-boolean v10, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    .line 146
    .line 147
    invoke-interface/range {v1 .. v10}, Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;->canStartDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V

    .line 148
    .line 149
    .line 150
    :cond_2
    :goto_0
    monitor-exit p0

    .line 151
    return-void

    .line 152
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 153
    throw v0
.end method

.method public tryStartDownloadForComeFrom()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/dingfang/download/DownloadList$1;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/download/DownloadList$1;-><init>(Lcom/auraudio/music/dingfang/download/DownloadList;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->setOnDownloadListener(Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/download/DownloadList;->startDownloadForComeFromImpl()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public updateCurrentDownloadInfoList(Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;J)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "updateCurrentDownloadInfoList   -->"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "   "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "DownloadList"

    .line 29
    .line 30
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    invoke-static {p1, v0, p2, p3}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->updateForDownloadPath(Ljava/lang/String;IJ)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public updateDownloadingList()V
    .locals 8

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllDownloadingItem()Ljava/util/List;

    move-result-object v0

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "updateDownloadingList  -->   list_downloading.size()  -->"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DownloadList"

    invoke-static {v2, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v1, 0x0

    .line 4
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_1

    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    iget-wide v3, v3, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 6
    iget-object v5, p0, Lcom/auraudio/music/dingfang/download/DownloadList;->mContext:Landroid/content/Context;

    invoke-static {v5}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    move-result-object v5

    invoke-virtual {v5}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    move-result-object v5

    invoke-static {v5, v3, v4}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->queryDownloadStatus(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;J)I

    move-result v5

    .line 7
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "updateDownloadingList  -->   Id : "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v7, "    status : "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v2, v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v6, 0x2

    if-eq v5, v6, :cond_0

    const/4 v6, 0x4

    if-eq v5, v6, :cond_0

    const/4 v6, 0x1

    if-eq v5, v6, :cond_0

    .line 8
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->deletedForId(J)V

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public updateDownloadingList(JIJJIJ)V
    .locals 0

    .line 1
    invoke-static/range {p1 .. p10}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->Update(JIJJIJ)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    return-void
.end method
