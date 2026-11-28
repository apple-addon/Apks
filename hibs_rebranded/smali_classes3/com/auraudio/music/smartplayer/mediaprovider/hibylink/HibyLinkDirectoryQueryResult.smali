.class public Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E::",
        "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
        ">",
        "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
        "TE;>;"
    }
.end annotation


# instance fields
.field private mCurSize:I

.field private mDirList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;"
        }
    .end annotation
.end field

.field private mEverythingList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;"
        }
    .end annotation
.end field

.field private mFileImpl:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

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
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;"
        }
    .end annotation
.end field

.field private mPlaylistName:Ljava/lang/String;

.field private mRealSize:I

.field private mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult<",
            "TE;>.SizeData;"
        }
    .end annotation
.end field


# direct methods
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mDirList:Ljava/util/List;

    .line 10
    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileList:Ljava/util/List;

    .line 17
    .line 18
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mEverythingList:Ljava/util/List;

    .line 24
    .line 25
    new-instance p1, Landroid/util/SparseArray;

    .line 26
    .line 27
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileInfos:Landroid/util/SparseArray;

    .line 31
    .line 32
    const-string p1, ""

    .line 33
    .line 34
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mPlaylistName:Ljava/lang/String;

    .line 35
    .line 36
    const/4 p1, -0x1

    .line 37
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mCurSize:I

    .line 38
    .line 39
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mRealSize:I

    .line 40
    .line 41
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;

    .line 42
    .line 43
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;

    .line 47
    .line 48
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->reset()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->initData(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->updateData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$302(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mCurSize:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mRealSize:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$900(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)Ljava/lang/Object;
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mEverythingList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ltz p1, :cond_1

    .line 8
    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method private initData(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileImpl:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->loadAllFromCache()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mEverythingList:Ljava/util/List;

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mDirList:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileList:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileInfos:Landroid/util/SparseArray;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 28
    .line 29
    .line 30
    new-instance p1, Ljava/util/ArrayList;

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mEverythingList:Ljava/util/List;

    .line 33
    .line 34
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-ge v0, v1, :cond_1

    .line 43
    .line 44
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 49
    .line 50
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_0

    .line 55
    .line 56
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mDirList:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileList:Ljava/util/List;

    .line 63
    .line 64
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mEverythingList:Ljava/util/List;

    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;

    .line 73
    .line 74
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    iput p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;->curSize:I

    .line 79
    .line 80
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;

    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileImpl:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->getRealSize()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    iput v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;->realSize:I

    .line 89
    .line 90
    return-void
.end method

.method private reset()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;->curSize:I

    .line 5
    .line 6
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mCurSize:I

    .line 7
    .line 8
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;->realSize:I

    .line 9
    .line 10
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mRealSize:I

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileInfos:Landroid/util/SparseArray;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private updateData()V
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
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$4;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V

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
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$3;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 38
    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public audioList()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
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
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 23
    .line 24
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 27
    .line 28
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-direct {v3, v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-object v0
.end method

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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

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
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->deleteAll(Ljava/util/List;)Z

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public deleteAll(Ljava/util/List;)Z
    .locals 3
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
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mEverythingList:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-ge v1, v2, :cond_0

    .line 33
    .line 34
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mEverythingList:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;->uuid()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mPlaylistName:Ljava/lang/String;

    .line 55
    .line 56
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$1;

    .line 57
    .line 58
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p1, v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->deleteFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;)V

    .line 62
    .line 63
    .line 64
    const/4 p1, 0x1

    .line 65
    return p1
.end method

.method public dirList()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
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
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mDirList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 23
    .line 24
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 27
    .line 28
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-direct {v3, v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-object v0
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->checkIfLoaded()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->checkIndex(I)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_3

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileInfos:Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    if-nez v1, :cond_3

    .line 5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mEverythingList:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 6
    const-class v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    if-ne v0, v3, :cond_1

    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    goto :goto_2

    .line 8
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileImpl:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->getSize()I

    move-result v0

    if-le v0, p1, :cond_3

    .line 9
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 10
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v1

    invoke-direct {v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    :goto_0
    move-object v1, v0

    goto :goto_1

    .line 11
    :cond_2
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v1

    invoke-direct {v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    goto :goto_0

    .line 12
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileInfos:Landroid/util/SparseArray;

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 13
    :cond_3
    :goto_2
    move-object v0, v1

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)V

    return-object v1

    :cond_4
    :goto_3
    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public getMultiFileImpl()Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileImpl:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 2
    .line 3
    return-object v0
.end method

.method public isEmpty()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mEverythingList:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :cond_1
    :goto_0
    return v1
.end method

.method public loadAsync()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileInfos:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 7
    .line 8
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQuery;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$2;

    .line 25
    .line 26
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public realSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mRealSize:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    return v0
.end method

.method public release()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileImpl:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->delete()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mEverythingList:Ljava/util/List;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileInfos:Landroid/util/SparseArray;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 20
    .line 21
    .line 22
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mDirList:Ljava/util/List;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 27
    .line 28
    .line 29
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mFileList:Ljava/util/List;

    .line 30
    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 34
    .line 35
    .line 36
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;

    .line 37
    .line 38
    const/4 v1, -0x1

    .line 39
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;->curSize:I

    .line 40
    .line 41
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mCurSize:I

    .line 42
    .line 43
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;->realSize:I

    .line 44
    .line 45
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mRealSize:I

    .line 46
    .line 47
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->mCurSize:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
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
