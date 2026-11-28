.class public Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;,
        Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;
    }
.end annotation


# instance fields
.field private callback:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;

.field private mAutoThread:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

.field private mCache:Ljava/util/TreeMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeMap<",
            "Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;>;"
        }
    .end annotation
.end field

.field private mCurSize:Ljava/lang/Integer;

.field private mIsGetItem:Ljava/lang/Boolean;

.field private mIsGetSize:Ljava/lang/Boolean;

.field private mLocked:Ljava/lang/Object;

.field private mName:Ljava/lang/String;

.field private mRealSize:Ljava/lang/Integer;

.field private self:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mLocked:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mName:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->self:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 14
    .line 15
    new-instance p1, Ljava/util/TreeMap;

    .line 16
    .line 17
    new-instance p2, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$1;

    .line 18
    .line 19
    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$1;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p1, p2}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCache:Ljava/util/TreeMap;

    .line 26
    .line 27
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetItem:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetSize:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method private checkIsFinishGetItems()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mAutoThread:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;->isCancel()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ne v0, v1, :cond_0

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mName:Ljava/lang/String;

    .line 33
    .line 34
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->destoryThread(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    :goto_0
    monitor-exit p0

    .line 41
    return-void

    .line 42
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw v0
.end method

.method private createThread(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mLocked:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mAutoThread:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

    .line 5
    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;->isCancel()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mAutoThread:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;->setWaitEnd()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_0
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

    .line 24
    .line 25
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mAutoThread:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 31
    .line 32
    .line 33
    :goto_1
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw p1
.end method

.method private destoryThread(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mLocked:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mAutoThread:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mAutoThread:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;->cancelThread()V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mAutoThread:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :goto_0
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw p1
.end method

.method private setWaitEnd(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mAutoThread:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;->name()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mAutoThread:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$MultiFileAutoThread;->setWaitEnd()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw p1
.end method

.method private startGetItems()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetItem:Ljava/lang/Boolean;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mName:Ljava/lang/String;

    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->createThread(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v0
.end method


# virtual methods
.method public addAllItems(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCache:Ljava/util/TreeMap;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    add-int/lit8 v2, v2, -0x1

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v1, p0, v3, v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;II)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetSize:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 41
    .line 42
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 43
    .line 44
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetItem:Ljava/lang/Boolean;

    .line 45
    .line 46
    return-void
.end method

.method public addItems(IILjava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCache:Ljava/util/TreeMap;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1, p3}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public delete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCache:Ljava/util/TreeMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/TreeMap;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetSize:Ljava/lang/Boolean;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mName:Ljava/lang/String;

    .line 14
    .line 15
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->destoryThread(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public getCallBack()Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->callback:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItems(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-static {p1, p2, p3}, Lcom/hiby/music/smartlink/controller/MediaListInfoService;->getPlaylistListsFromRemote(Ljava/lang/String;II)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public getItemsFromRemote(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAddress()Lcom/hiby/music/smartlink/source/Address;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAddress()Lcom/hiby/music/smartlink/source/Address;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/Address;->getType()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/16 v1, 0x8

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-ge v0, v1, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    add-int/lit8 v1, v1, 0x1d

    .line 58
    .line 59
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    add-int/lit8 v2, v2, -0x1

    .line 66
    .line 67
    if-le v1, v2, :cond_1

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    add-int/lit8 v1, v1, -0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    add-int/lit8 v1, v1, 0x1d

    .line 85
    .line 86
    :goto_0
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->getItems(Ljava/lang/String;II)V

    .line 87
    .line 88
    .line 89
    :cond_2
    return-void
.end method

.method public getMediaPath(I)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCache:Ljava/util/TreeMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/TreeMap;->navigableKeySet()Ljava/util/NavigableSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/NavigableSet;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;

    .line 23
    .line 24
    iget v3, v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;->start:I

    .line 25
    .line 26
    if-lt p1, v3, :cond_0

    .line 27
    .line 28
    iget v3, v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;->end:I

    .line 29
    .line 30
    if-gt p1, v3, :cond_0

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCache:Ljava/util/TreeMap;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/util/List;

    .line 39
    .line 40
    iget v1, v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;->start:I

    .line 41
    .line 42
    sub-int/2addr p1, v1

    .line 43
    if-ltz p1, :cond_2

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-lt p1, v1, :cond_1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 57
    .line 58
    return-object p1

    .line 59
    :cond_2
    :goto_0
    return-object v2
.end method

.method public getRealSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetSize:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public getSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetSize:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 21
    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->startGetItems()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->startGetItems()V

    .line 29
    .line 30
    .line 31
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public loadAllFromCache()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->getSize()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCache:Ljava/util/TreeMap;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/TreeMap;->navigableKeySet()Ljava/util/NavigableSet;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/NavigableSet;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl$RangeInfo;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCache:Ljava/util/TreeMap;

    .line 36
    .line 37
    invoke-virtual {v3, v2}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-object v1
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public pauseGetItems()V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetItem:Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mName:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->destoryThread(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public ready()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x1

    .line 23
    return v0

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 25
    return v0
.end method

.method public reset()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->delete()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->startGetItems()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->callback:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public resumeGetItems()V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetItem:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->startGetItems()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public self()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->self:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCallBack(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->callback:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;

    .line 2
    .line 3
    return-void
.end method

.method public setSize(ZIII)V
    .locals 0

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetSize:Ljava/lang/Boolean;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mIsGetSize:Ljava/lang/Boolean;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 23
    .line 24
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mRealSize:Ljava/lang/Integer;

    .line 29
    .line 30
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->startGetItems()V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->checkIsFinishGetItems()V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 38
    .line 39
    if-nez p1, :cond_3

    .line 40
    .line 41
    sub-int/2addr p4, p3

    .line 42
    add-int/lit8 p4, p4, 0x1

    .line 43
    .line 44
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mName:Ljava/lang/String;

    .line 51
    .line 52
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->setWaitEnd(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-ne p1, p3, :cond_4

    .line 61
    .line 62
    sub-int/2addr p4, p3

    .line 63
    add-int/lit8 p4, p4, 0x1

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    add-int/2addr p4, p1

    .line 72
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mCurSize:Ljava/lang/Integer;

    .line 77
    .line 78
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->mName:Ljava/lang/String;

    .line 79
    .line 80
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->setWaitEnd(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :cond_4
    :goto_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->checkIsFinishGetItems()V

    .line 84
    .line 85
    .line 86
    :goto_1
    return-void
.end method
