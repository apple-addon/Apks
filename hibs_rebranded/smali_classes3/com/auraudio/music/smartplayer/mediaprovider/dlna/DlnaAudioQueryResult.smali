.class public Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
        ">;"
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private loadAudioAsyncDisposable:Loa/c;

.field private mAudioInfo:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->logger:Lorg/apache/log4j/Logger;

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
    return-void
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->mAudioInfo:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$402(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;)Ljava/lang/Object;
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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->size()I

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
.method public add(ILcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)V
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
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->add(ILcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)V

    return-void
.end method

.method public add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)Z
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
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)Z

    move-result p1

    return p1
.end method

.method public addAll(ILjava/util/Collection;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Collection<",
            "+",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)Z"
        }
    .end annotation

    .line 2
    invoke-super {p0, p1, p2}, Ljava/util/AbstractList;->addAll(ILjava/util/Collection;)Z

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
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)Z"
        }
    .end annotation

    .line 1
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

.method public audioListAtPosition(I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->mAudioInfo:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_0
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;->mFile2Audio:Ljava/util/List;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_1
    return-object v1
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

.method public filePositionToAudioPosition(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->mAudioInfo:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    iget p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;->index:I

    .line 20
    .line 21
    return p1

    .line 22
    :cond_1
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string v0, "tag-n filePositionToAudioPosition failed."

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return v1
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->checkIfLoaded()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->checkIndex(I)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->mAudioInfo:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 4
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)V

    return-object v0

    .line 5
    :cond_1
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->logger:Lorg/apache/log4j/Logger;

    const-string v0, "not ready or index out of bound."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->get(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/util/AbstractList;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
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

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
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

.method public listIterator()Ljava/util/ListIterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ListIterator<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljava/util/AbstractList;->listIterator()Ljava/util/ListIterator;

    move-result-object v0

    return-object v0
.end method

.method public listIterator(I)Ljava/util/ListIterator;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/ListIterator<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation

    .line 2
    invoke-super {p0, p1}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p1

    return-object p1
.end method

.method public loadAudioAsync()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "tag-n loadAudioAsync"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->loadAudioAsyncDisposable:Loa/c;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->loadAudioAsyncDisposable:Loa/c;

    .line 19
    .line 20
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 24
    .line 25
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult$2;

    .line 30
    .line 31
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult$1;

    .line 55
    .line 56
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->loadAudioAsyncDisposable:Loa/c;

    .line 64
    .line 65
    return-void
.end method

.method public release()V
    .locals 0

    return-void
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Ljava/util/AbstractList;->remove(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    return-object p1
.end method

.method public bridge synthetic remove(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->remove(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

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

.method public set(ILcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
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
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->set(ILcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaAudioQueryResult;->mAudioInfo:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0

    .line 15
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public subList(II)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Ljava/util/AbstractList;->subList(II)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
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
