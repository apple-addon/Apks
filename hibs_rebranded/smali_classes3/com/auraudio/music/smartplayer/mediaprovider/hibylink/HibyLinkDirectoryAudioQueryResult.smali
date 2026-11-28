.class public Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;",
        ">;"
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mAudioInfo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

.field private offset:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mAudioInfo:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mAudioInfo:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$402(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method private checkIndex(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz p1, :cond_1

    .line 6
    .line 7
    if-lt p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method


# virtual methods
.method public add(ILcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;)V
    .locals 1

    .line 4
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " can\'t be modified"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic add(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->add(ILcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;)V

    return-void
.end method

.method public add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;)Z
    .locals 2

    .line 3
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " can\'t be modified"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic add(Ljava/lang/Object;)Z
    .locals 0

    .line 2
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;)Z

    move-result p1

    return p1
.end method

.method public addAll(Ljava/util/Collection;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;",
            ">;)Z"
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v1, " can\'t be modified"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1
.end method

.method public checkIfLoaded()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return v0
.end method

.method public clear()V
    .locals 0

    .line 1
    invoke-super {p0}, Ljava/util/AbstractList;->clear()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Ljava/util/AbstractList;->contains(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public containsAll(Ljava/util/Collection;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Ljava/util/AbstractList;->containsAll(Ljava/util/Collection;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Ljava/util/AbstractList;->equals(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->checkIfLoaded()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->checkIndex(I)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mAudioInfo:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 4
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)V

    return-object v0

    .line 5
    :cond_1
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->logger:Lorg/apache/log4j/Logger;

    const-string v0, "not ready or index out of bound."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->get(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public getCurMediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFilePath()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    const-string v1, "2#0@[06]"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    :cond_0
    return-object v1
.end method

.method public indexOf(Ljava/lang/Object;)I
    .locals 0

    .line 1
    invoke-super {p0, p1}, Ljava/util/AbstractList;->indexOf(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/util/AbstractList;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public lastIndexOf(Ljava/lang/Object;)I
    .locals 0

    .line 1
    invoke-super {p0, p1}, Ljava/util/AbstractList;->lastIndexOf(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public loadAudioAsync()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQuery;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->name()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsTrackFile(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 34
    .line 35
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult$1;

    .line 36
    .line 37
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFileTrackList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mAudioInfo:Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mAudioInfo:Ljava/util/List;

    .line 60
    .line 61
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 62
    .line 63
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 64
    .line 65
    invoke-direct {v2, v3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->updateData()V

    .line 72
    .line 73
    .line 74
    :cond_1
    :goto_0
    return-void
.end method

.method public offset()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->offset:I

    .line 2
    .line 3
    return v0
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mAudioInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Ljava/util/AbstractList;->remove(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    return-object p1
.end method

.method public bridge synthetic remove(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->remove(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 0

    .line 2
    invoke-super {p0, p1}, Ljava/util/AbstractList;->remove(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public removeAll(Ljava/util/Collection;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Ljava/util/AbstractList;->removeAll(Ljava/util/Collection;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public removeRange(II)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Ljava/util/AbstractList;->removeRange(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public retainAll(Ljava/util/Collection;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Ljava/util/AbstractList;->retainAll(Ljava/util/Collection;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public set(ILcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;
    .locals 1

    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " can\'t be modified"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic set(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->set(ILcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public setOffset(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->offset:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->mAudioInfo:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public toArray()[Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/util/AbstractList;->toArray()[Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public toArray([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)[TT;"
        }
    .end annotation

    .line 2
    invoke-super {p0, p1}, Ljava/util/AbstractList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/util/AbstractList;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public updateData()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult$3;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult$2;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
