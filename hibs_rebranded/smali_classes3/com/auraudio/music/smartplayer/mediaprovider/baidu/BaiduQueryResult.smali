.class public Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E::",
        "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
        ">",
        "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
        "TE;>;"
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field final EMBEDDED_CUE_SUPPORT:Z

.field private mDirList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mEmbeddedCueStringList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mEverythingList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mFileInfos:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "TE;>;"
        }
    .end annotation
.end field

.field private mFileList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->logger:Lorg/apache/log4j/Logger;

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
    new-instance p1, Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mFileInfos:Landroid/util/SparseArray;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->EMBEDDED_CUE_SUPPORT:Z

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mDirList:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mFileList:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$302(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mEverythingList:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mFileInfos:Landroid/util/SparseArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mEmbeddedCueStringList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mEmbeddedCueStringList:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return p1
.end method

.method private checkIndex(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->size()I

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
.method public checkIfLoaded()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return v0
.end method

.method public delete(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->deleteAll(Ljava/util/List;)Z

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public deleteAll(Ljava/util/List;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mEverythingList:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;

    .line 33
    .line 34
    iget-object v2, v2, Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;->path:Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->deleteFiles(Ljava/util/List;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->stopBatchMode()V

    .line 49
    .line 50
    .line 51
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Baidu:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 52
    .line 53
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    invoke-static {v1, p1, v0}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    .line 58
    .line 59
    .line 60
    return v0
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->checkIfLoaded()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->checkIndex(I)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mFileInfos:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    if-nez v0, :cond_1

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mEverythingList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduMediaPath;

    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduMediaPath;-><init>(Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;)V

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mEmbeddedCueStringList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduMediaPath;->setEmbeddedCueString(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduMediaPath;

    move-result-object v0

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 6
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mFileInfos:Landroid/util/SparseArray;

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move-object v0, v1

    .line 8
    :cond_1
    move-object v1, v0

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    invoke-virtual {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)V

    return-object v0

    .line 9
    :cond_2
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->logger:Lorg/apache/log4j/Logger;

    const-string v0, "not ready or index out of bound."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public loadFileAsync()V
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
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)V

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
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$1;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mFileInfos:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->mEverythingList:Ljava/util/List;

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
