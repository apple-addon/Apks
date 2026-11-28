.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;

.field private static sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;


# instance fields
.field private mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

.field private mProviderList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mProviderList:Ljava/util/List;

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private checkProvider()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public active(Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;Z)Z
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 7
    .line 8
    if-ne p2, p1, :cond_1

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 12
    .line 13
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 14
    return p1
.end method

.method public currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 2
    .line 3
    return-object v0
.end method

.method public disable()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mProviderList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mProviderList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method public onPlaylistNext(Lcom/auraudio/music/smartplayer/event/PlaylistNextEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->BACKGROUND:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->checkProvider()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 9
    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->isActive()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_3

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->next()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->logger:Lorg/apache/log4j/Logger;

    .line 28
    .line 29
    const-string v1, "got next medialist;"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager$2;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->logger:Lorg/apache/log4j/Logger;

    .line 44
    .line 45
    const-string v0, "sorry but the MediaListProviderManager can\'t find next medialist."

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->disable()V

    .line 55
    .line 56
    .line 57
    :cond_3
    return-void
.end method

.method public onPlaylistPrevious(Lcom/auraudio/music/smartplayer/event/PlaylistPreviousEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->BACKGROUND:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->checkProvider()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 9
    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->isActive()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_3

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->previous()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager$1;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->logger:Lorg/apache/log4j/Logger;

    .line 37
    .line 38
    const-string v0, "tag-f sorry but the MediaListProviderManager can\'t find previous medialist."

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_3
    :goto_0
    return-void
.end method

.method public registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mProviderList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 11
    .line 12
    :cond_0
    return-void
.end method
