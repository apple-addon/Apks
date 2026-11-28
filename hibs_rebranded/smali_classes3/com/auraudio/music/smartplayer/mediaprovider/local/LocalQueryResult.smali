.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$MyObject;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$ListItr;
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


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private isAudioItemLoading:Z

.field private loadedPages:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected mAlbumArtist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AlbumArtist;",
            ">;"
        }
    .end annotation
.end field

.field protected mAlbums:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/Album;",
            ">;"
        }
    .end annotation
.end field

.field protected mArtists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/Artist;",
            ">;"
        }
    .end annotation
.end field

.field protected mAudioItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end field

.field protected mBackgroundLoading:Z

.field private final mHandler:Landroid/os/Handler;

.field protected mMediaInfos:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "TE;>;"
        }
    .end annotation
.end field

.field protected mPendingLoadRequest:Z

.field protected mSelf:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

.field protected mStyle:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/Style;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V
    .locals 1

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    .line 10
    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    .line 17
    .line 18
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    .line 24
    .line 25
    new-instance p1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    .line 31
    .line 32
    new-instance p1, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    .line 38
    .line 39
    new-instance p1, Landroid/util/SparseArray;

    .line 40
    .line 41
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mPendingLoadRequest:Z

    .line 48
    .line 49
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mBackgroundLoading:Z

    .line 50
    .line 51
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$MyObject;

    .line 52
    .line 53
    const/4 v0, 0x0

    .line 54
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$MyObject;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$1;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mSelf:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

    .line 58
    .line 59
    new-instance p1, Ljava/util/HashSet;

    .line 60
    .line 61
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadedPages:Ljava/util/Set;

    .line 65
    .line 66
    new-instance p1, Landroid/os/Handler;

    .line 67
    .line 68
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mHandler:Landroid/os/Handler;

    .line 76
    .line 77
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mSelf:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->registerClient(Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->lambda$clearAudioItems$0(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)I
    .locals 0

    .line 1
    iget p0, p0, Ljava/util/AbstractList;->modCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)I
    .locals 0

    .line 1
    iget p0, p0, Ljava/util/AbstractList;->modCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)I
    .locals 0

    .line 1
    iget p0, p0, Ljava/util/AbstractList;->modCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)I
    .locals 0

    .line 1
    iget p0, p0, Ljava/util/AbstractList;->modCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadedPages:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1902(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->isAudioItemLoading:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$2000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadComplete()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$clearAudioItems$0(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private loadAlbum()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$6;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$6;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 2
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object v0

    .line 3
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    .line 4
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$5;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$5;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 5
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    move-result-object v0

    .line 6
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$4;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 7
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method private loadAlbum(II)V
    .locals 2

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$21;

    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$21;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;II)V

    .line 9
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 11
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$20;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$20;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 12
    invoke-virtual {p1, p2}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    move-result-object p1

    .line 13
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$19;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$19;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 14
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method private loadAlbumArtist()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$15;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$15;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 2
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object v0

    .line 3
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    .line 4
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$14;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$14;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 5
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    move-result-object v0

    .line 6
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$13;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$13;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 7
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method private loadArtist()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$3;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 2
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object v0

    .line 3
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    .line 4
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$2;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 5
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    move-result-object v0

    .line 6
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$1;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 7
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method private loadArtist(II)V
    .locals 2

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$18;

    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$18;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;II)V

    .line 9
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 11
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$17;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$17;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 12
    invoke-virtual {p1, p2}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    move-result-object p1

    .line 13
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$16;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$16;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 14
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method private loadAudioItem()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$12;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$12;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 2
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object v0

    .line 3
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    .line 4
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$11;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$11;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 5
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    move-result-object v0

    .line 6
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$10;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$10;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 7
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method private loadComplete()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mBackgroundLoading:Z

    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v0

    .line 15
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 18
    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw v1
.end method

.method private loadStyle()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$9;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$9;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 2
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object v0

    .line 3
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    .line 4
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$8;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$8;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 5
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    move-result-object v0

    .line 6
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$7;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$7;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 7
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method


# virtual methods
.method public add(ILcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)V"
        }
    .end annotation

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
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->add(ILcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)V

    return-void
.end method

.method public add(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->add(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z

    move-result p1

    return p1
.end method

.method public addAll(ILjava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Collection<",
            "+TE;>;)Z"
        }
    .end annotation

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

.method public addAll(Ljava/util/Collection;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TE;>;)Z"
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

    const-string v1, " don\'t support addAll"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public checkIfLoaded()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadAsync()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 9
    .line 10
    return v0
.end method

.method public clear()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 27
    .line 28
    .line 29
    iget v1, p0, Ljava/util/AbstractList;->modCount:I

    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    iput v1, p0, Ljava/util/AbstractList;->modCount:I

    .line 34
    .line 35
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mPendingLoadRequest:Z

    .line 36
    .line 37
    return-void
.end method

.method public clearAlbumArtists()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public clearAlbums()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public clearArtists()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public clearAudioItems()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadedPages:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mHandler:Landroid/os/Handler;

    .line 26
    .line 27
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/m;

    .line 28
    .line 29
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/m;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public clearStyles()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 2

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
    const-string v1, " don\'t support contains"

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

.method public delete(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 5
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 6
    const-class v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-ne v0, v3, :cond_2

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 8
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 9
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v7

    invoke-virtual {v7, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteAudioList(Ljava/util/List;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 11
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v3, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    if-nez v1, :cond_0

    .line 13
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object p1

    invoke-direct {v1, v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    :cond_0
    const/4 v4, 0x1

    goto :goto_0

    :cond_1
    move-object v1, v5

    :goto_0
    move-object v5, v1

    goto/16 :goto_5

    .line 14
    :cond_2
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    if-ne v0, v3, :cond_5

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 16
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 17
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v3

    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteAlbumList(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_4

    .line 19
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    if-nez v1, :cond_3

    .line 21
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-object v8, v0, Lcom/auraudio/music/smartplayer/meta/Album;->name:Ljava/lang/String;

    iget-object v9, v0, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    iget v11, v0, Lcom/auraudio/music/smartplayer/meta/Album;->count:I

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v12

    move-object v7, p1

    move-object v10, v0

    invoke-direct/range {v7 .. v12}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/Album;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/Album;->albumArtist:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setAlbumArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    move-result-object v1

    :cond_3
    const/4 v4, 0x1

    goto :goto_1

    :cond_4
    move-object v1, v5

    .line 22
    :goto_1
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Album:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto :goto_0

    .line 23
    :cond_5
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    if-ne v0, v3, :cond_8

    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 25
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 26
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v3

    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteArtistList(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_7

    .line 28
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 29
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    if-nez v1, :cond_6

    .line 30
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/Artist;->name:Ljava/lang/String;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/Artist;->count:I

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-direct {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    :cond_6
    const/4 v4, 0x1

    goto :goto_2

    :cond_7
    move-object v1, v5

    .line 31
    :goto_2
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Artist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_0

    .line 32
    :cond_8
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    if-ne v0, v3, :cond_b

    .line 33
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Style;

    .line 34
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 35
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v3

    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteStyleList(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_a

    .line 37
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 38
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    if-nez v1, :cond_9

    .line 39
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/Style;->name:Ljava/lang/String;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/Style;->count:I

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-direct {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    :cond_9
    const/4 v4, 0x1

    goto :goto_3

    :cond_a
    move-object v1, v5

    .line 40
    :goto_3
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Style:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_0

    .line 41
    :cond_b
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    if-ne v0, v3, :cond_e

    .line 42
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 43
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 44
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v3

    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteAlbumArtistList(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 46
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 47
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    if-nez v1, :cond_c

    .line 48
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->name:Ljava/lang/String;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->count:I

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-direct {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    :cond_c
    const/4 v4, 0x1

    goto :goto_4

    :cond_d
    move-object v1, v5

    .line 49
    :goto_4
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Artist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_0

    .line 50
    :cond_e
    :goto_5
    invoke-static {v2, v6, v4}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    return-object v5
.end method

.method public delete(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 2
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->indexOf(Ljava/lang/Object;)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->delete(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method public deleteAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "deleteAll NOT implemented yet."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public deleteAll(Ljava/util/List;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p1, :cond_10

    .line 2
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_6

    .line 3
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 4
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v2

    .line 5
    const-class v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne v2, v3, :cond_3

    .line 6
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "deleteAll, AudioInfo, count:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_1

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 10
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 11
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteAudioList(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 12
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 14
    :cond_2
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_5

    .line 15
    :cond_3
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    if-ne v2, v3, :cond_6

    .line 16
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 17
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "deleteAll, Album, count:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 18
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_4

    .line 19
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 20
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/Album;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 21
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteAlbumList(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 22
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 24
    :cond_5
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Album:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_5

    .line 25
    :cond_6
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    if-ne v2, v3, :cond_9

    .line 26
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 27
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "deleteAll, Artist, count:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 28
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_7

    .line 29
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 30
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/Artist;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    .line 31
    :cond_7
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteArtistList(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 34
    :cond_8
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Artist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_5

    .line 35
    :cond_9
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    if-ne v2, v3, :cond_c

    .line 36
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 37
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "deleteAll, Style, count:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 38
    :goto_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_a

    .line 39
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 40
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/Style;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    .line 41
    :cond_a
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteStyleList(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_b

    .line 42
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 43
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 44
    :cond_b
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Style:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto :goto_5

    .line 45
    :cond_c
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    if-ne v2, v3, :cond_f

    .line 46
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 47
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "deleteAll, AlbumArtist, count:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 48
    :goto_4
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_d

    .line 49
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 50
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    .line 51
    :cond_d
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteAlbumArtistList(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_e

    .line 52
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 53
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 54
    :cond_e
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Style:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 55
    :cond_f
    :goto_5
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    const/4 v2, 0x1

    invoke-static {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZZ)V

    :cond_10
    :goto_6
    return v0
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->checkIfLoaded()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 3
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    if-nez v0, :cond_6

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v0

    .line 5
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne v0, v2, :cond_1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v3

    invoke-direct {v2, v0, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    :goto_0
    move-object v0, v2

    goto/16 :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    .line 8
    :cond_1
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    if-ne v0, v2, :cond_2

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 10
    new-instance v8, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/Album;->name:Ljava/lang/String;

    iget-object v4, v0, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    iget v6, v0, Lcom/auraudio/music/smartplayer/meta/Album;->count:I

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v7

    move-object v2, v8

    move-object v5, v0

    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/Album;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/Album;->albumArtist:Ljava/lang/String;

    invoke-virtual {v8, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setAlbumArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    move-result-object v0

    goto :goto_1

    .line 11
    :cond_2
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    if-ne v0, v2, :cond_3

    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 13
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/Artist;->name:Ljava/lang/String;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/Artist;->count:I

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v4

    invoke-direct {v2, v3, v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    goto :goto_0

    .line 14
    :cond_3
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    if-ne v0, v2, :cond_4

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Style;

    .line 16
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/Style;->name:Ljava/lang/String;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/Style;->count:I

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v4

    invoke-direct {v2, v3, v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    goto :goto_0

    .line 17
    :cond_4
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    if-ne v0, v2, :cond_5

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 19
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->name:Ljava/lang/String;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->count:I

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v4

    invoke-direct {v2, v3, v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    goto :goto_0

    .line 20
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v2, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_2

    .line 21
    :cond_5
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "wtf?! not our support clz"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    :goto_2
    if-eqz v0, :cond_7

    .line 22
    move-object v2, v0

    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    const/4 v3, 0x1

    invoke-virtual {v2, p0, p1, v3, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;IILjava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_7
    return-object v0

    .line 23
    :goto_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    return-object v1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public getCurrentMaxPage()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadedPages:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadedPages:Ljava/util/Set;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-le v2, v1, :cond_1

    .line 35
    .line 36
    move v1, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    return v1
.end method

.method public getCurrentMinPage()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadedPages:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadedPages:Ljava/util/Set;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v1, 0x7fffffff

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-ge v2, v1, :cond_1

    .line 37
    .line 38
    move v1, v2

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    return v1
.end method

.method public indexOf(Ljava/lang/Object;)I
    .locals 3

    const/4 v0, -0x1

    if-eqz p1, :cond_3

    .line 1
    instance-of v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->size()I

    move-result v2

    if-ge v1, v2, :cond_3

    .line 3
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    if-nez v2, :cond_1

    .line 4
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v2

    .line 5
    :cond_1
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 6
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setIndex(I)V

    move v0, v1

    goto :goto_1

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    return v0
.end method

.method public indexOf(Ljava/lang/String;)I
    .locals 4

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v0

    .line 8
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    const/4 v2, -0x1

    if-eq v0, v1, :cond_0

    .line 9
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "indexOf not support "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "class."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return v2

    .line 10
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    return v2

    :cond_1
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->size()I

    move-result v1

    if-ge v0, v1, :cond_4

    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_1

    .line 14
    :cond_2
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 15
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setIndex(I)V

    move v2, v0

    goto :goto_2

    :cond_3
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_4
    :goto_2
    return v2
.end method

.method public isEmpty()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    if-ne v0, v2, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_1
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 25
    .line 26
    if-ne v0, v2, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    return v0

    .line 35
    :cond_2
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 36
    .line 37
    if-ne v0, v2, :cond_3

    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    return v0

    .line 46
    :cond_3
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 47
    .line 48
    if-ne v0, v2, :cond_4

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    return v0

    .line 57
    :cond_4
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 58
    .line 59
    if-ne v0, v2, :cond_5

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    .line 62
    .line 63
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    return v0

    .line 68
    :cond_5
    return v1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$1;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public lastIndexOf(Ljava/lang/Object;)I
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    instance-of v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-ge v1, v2, :cond_2

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-ne p1, v2, :cond_1

    .line 23
    .line 24
    move-object v0, p1

    .line 25
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setIndex(I)V

    .line 28
    .line 29
    .line 30
    move v0, v1

    .line 31
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    :goto_1
    return v0
.end method

.method public listIterator()Ljava/util/ListIterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ListIterator<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$ListItr;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$ListItr;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;I)V

    return-object v0
.end method

.method public listIterator(I)Ljava/util/ListIterator;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/ListIterator<",
            "TE;>;"
        }
    .end annotation

    if-ltz p1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    if-gt p1, v0, :cond_0

    .line 3
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$ListItr;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$ListItr;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;I)V

    return-object v0

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Index: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public loadAlbumArtist(II)V
    .locals 2

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$30;

    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$30;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;II)V

    .line 9
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 11
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$29;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$29;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 12
    invoke-virtual {p1, p2}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    move-result-object p1

    .line 13
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$28;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$28;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 14
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method public loadAsync()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mBackgroundLoading:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :try_start_0
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mPendingLoadRequest:Z

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mBackgroundLoading:Z

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    const-string v1, "LocalQueryResult"

    .line 20
    .line 21
    const-string v2, "Query is null !!!"

    .line 22
    .line 23
    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 35
    .line 36
    if-ne v1, v2, :cond_2

    .line 37
    .line 38
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadAudioItem()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 43
    .line 44
    if-ne v1, v2, :cond_3

    .line 45
    .line 46
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadAlbum()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 51
    .line 52
    if-ne v1, v2, :cond_4

    .line 53
    .line 54
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadArtist()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 59
    .line 60
    if-ne v1, v2, :cond_5

    .line 61
    .line 62
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadStyle()V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_5
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 67
    .line 68
    if-ne v1, v2, :cond_6

    .line 69
    .line 70
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadAlbumArtist()V

    .line 71
    .line 72
    .line 73
    :goto_0
    monitor-exit v0

    .line 74
    return-void

    .line 75
    :cond_6
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    .line 76
    .line 77
    const-string v2, "wtf?!"

    .line 78
    .line 79
    invoke-direct {v1, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw v1

    .line 83
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    throw v1
.end method

.method public loadAudioItem(II)V
    .locals 2

    .line 8
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->isAudioItemLoading:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->isAudioItemLoading:Z

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$27;

    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$27;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;II)V

    .line 11
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p2

    .line 12
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p2, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p2

    .line 13
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p2, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p2

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;I)V

    .line 14
    invoke-virtual {p2, v0}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    move-result-object p1

    .line 15
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$25;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$25;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 16
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method public loadPage(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadedPages:Ljava/util/Set;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public loadStyle(II)V
    .locals 2

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;

    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;II)V

    .line 9
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 11
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$23;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$23;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 12
    invoke-virtual {p1, p2}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    move-result-object p1

    .line 13
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$22;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$22;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 14
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method public release()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mSelf:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->unregisterClient(Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 6
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 7
    const-class v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-ne v0, v3, :cond_2

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 9
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 10
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v7

    invoke-virtual {v7, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeAudioList(Ljava/util/List;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 12
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v3, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    if-nez v1, :cond_0

    .line 14
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object p1

    invoke-direct {v1, v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    :cond_0
    const/4 v4, 0x1

    goto :goto_0

    :cond_1
    move-object v1, v5

    :goto_0
    move-object v5, v1

    goto/16 :goto_5

    .line 15
    :cond_2
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    if-ne v0, v3, :cond_5

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 17
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 18
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v3

    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeAlbumList(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_4

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 21
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    if-nez v1, :cond_3

    .line 22
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-object v8, v0, Lcom/auraudio/music/smartplayer/meta/Album;->name:Ljava/lang/String;

    iget-object v9, v0, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    iget v11, v0, Lcom/auraudio/music/smartplayer/meta/Album;->count:I

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v12

    move-object v7, p1

    move-object v10, v0

    invoke-direct/range {v7 .. v12}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/Album;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/Album;->albumArtist:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setAlbumArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    move-result-object v1

    :cond_3
    const/4 v4, 0x1

    goto :goto_1

    :cond_4
    move-object v1, v5

    .line 23
    :goto_1
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Album:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto :goto_0

    .line 24
    :cond_5
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    if-ne v0, v3, :cond_8

    .line 25
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 26
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v3

    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeArtistList(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_7

    .line 29
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 30
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    if-nez v1, :cond_6

    .line 31
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/Artist;->name:Ljava/lang/String;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/Artist;->count:I

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-direct {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    :cond_6
    const/4 v4, 0x1

    goto :goto_2

    :cond_7
    move-object v1, v5

    .line 32
    :goto_2
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Artist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_0

    .line 33
    :cond_8
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    if-ne v0, v3, :cond_b

    .line 34
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Style;

    .line 35
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 36
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v3

    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeStyleList(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_a

    .line 38
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 39
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    if-nez v1, :cond_9

    .line 40
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/Style;->name:Ljava/lang/String;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/Style;->count:I

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-direct {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    :cond_9
    const/4 v4, 0x1

    goto :goto_3

    :cond_a
    move-object v1, v5

    .line 41
    :goto_3
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Style:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_0

    .line 42
    :cond_b
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    if-ne v0, v3, :cond_e

    .line 43
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 44
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 45
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v3

    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeAlbumArtistList(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 47
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 48
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    if-nez v1, :cond_c

    .line 49
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->name:Ljava/lang/String;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->count:I

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-direct {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    :cond_c
    const/4 v4, 0x1

    goto :goto_4

    :cond_d
    move-object v1, v5

    .line 50
    :goto_4
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Artist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_0

    .line 51
    :cond_e
    :goto_5
    invoke-static {v2, v6, v4}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    return-object v5
.end method

.method public bridge synthetic remove(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 2

    .line 2
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 3
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->indexOf(Ljava/lang/Object;)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method public removeAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .line 61
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 62
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public removeAll(Ljava/util/List;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "tag-n QueryResult removeAll"

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    const/4 v0, 0x0

    if-eqz p1, :cond_10

    .line 2
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_b

    .line 3
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 4
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v2

    .line 5
    const-class v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne v2, v3, :cond_3

    .line 6
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "tag-n deleteAll, AudioInfo, count:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_1

    .line 9
    :try_start_0
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 10
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v2

    .line 11
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 12
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeAudioList(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 15
    :cond_2
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_a

    .line 16
    :cond_3
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    if-ne v2, v3, :cond_6

    .line 17
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "tag-n deleteAll, Album, count:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 19
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_4

    .line 20
    :try_start_1
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 21
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/Album;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception v2

    .line 22
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_3
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    .line 23
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeAlbumList(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 26
    :cond_5
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Album:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_a

    .line 27
    :cond_6
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    if-ne v2, v3, :cond_9

    .line 28
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 29
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "tag-n deleteAll, Artist, count:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 30
    :goto_4
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_7

    .line 31
    :try_start_2
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 32
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/Artist;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_5

    :catch_2
    move-exception v2

    .line 33
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_5
    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    .line 34
    :cond_7
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeArtistList(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 35
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 36
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 37
    :cond_8
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Artist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto/16 :goto_a

    .line 38
    :cond_9
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    if-ne v2, v3, :cond_c

    .line 39
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 40
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "tag-n deleteAll, Style, count:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 41
    :goto_6
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_a

    .line 42
    :try_start_3
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 43
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/Style;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_7

    :catch_3
    move-exception v2

    .line 44
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_7
    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    .line 45
    :cond_a
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeStyleList(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_b

    .line 46
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 48
    :cond_b
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Style:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    goto :goto_a

    .line 49
    :cond_c
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    if-ne v2, v3, :cond_f

    .line 50
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 51
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "tag-n deleteAll, AlbumArtist, count:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 52
    :goto_8
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_d

    .line 53
    :try_start_4
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 54
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_9

    :catch_4
    move-exception v2

    .line 55
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_9
    add-int/lit8 v0, v0, 0x1

    goto :goto_8

    .line 56
    :cond_d
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeAlbumArtistList(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_e

    .line 57
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 58
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 59
    :cond_e
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Style:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 60
    :cond_f
    :goto_a
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    invoke-static {v1, p1, v0}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    :cond_10
    :goto_b
    return v0
.end method

.method public removeRange(II)V
    .locals 1

    .line 1
    if-ge p1, p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    if-ltz p1, :cond_2

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lt p2, v0, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    :goto_0
    if-ge p1, p2, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 16
    .line 17
    .line 18
    add-int/lit8 p1, p1, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    :goto_1
    return-void
.end method

.method public retainAll(Ljava/util/Collection;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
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
    const-string v1, " doesn\'t support retainAll"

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

.method public set(ILcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)TE;"
        }
    .end annotation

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
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->set(ILcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public size()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->checkIfLoaded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0

    .line 26
    :cond_1
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 27
    .line 28
    if-ne v0, v1, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    return v0

    .line 37
    :cond_2
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 38
    .line 39
    if-ne v0, v1, :cond_3

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    return v0

    .line 48
    :cond_3
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 49
    .line 50
    if-ne v0, v1, :cond_4

    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    return v0

    .line 59
    :cond_4
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 60
    .line 61
    if-ne v0, v1, :cond_5

    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    return v0

    .line 70
    :cond_5
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 71
    .line 72
    const-string v1, "wtf?!"

    .line 73
    .line 74
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v0
.end method

.method public subList(II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, " don\'t support subList"

    .line 20
    .line 21
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1
.end method

.method public toArray()[Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v0

    .line 2
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    const-class v4, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    const-class v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne v0, v5, :cond_0

    .line 3
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    goto :goto_0

    :cond_0
    if-ne v0, v4, :cond_1

    .line 4
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    goto :goto_0

    :cond_1
    if-ne v0, v3, :cond_2

    .line 5
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    goto :goto_0

    :cond_2
    if-ne v0, v2, :cond_3

    .line 6
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    goto :goto_0

    :cond_3
    if-ne v0, v1, :cond_a

    .line 7
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    .line 8
    :goto_0
    new-array v7, v6, [Ljava/lang/Object;

    const/4 v8, 0x0

    :goto_1
    if-ge v8, v6, :cond_9

    if-ne v0, v5, :cond_4

    add-int/lit8 v9, v8, 0x1

    .line 9
    iget-object v10, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    aput-object v10, v7, v8

    :goto_2
    move v8, v9

    goto :goto_3

    :cond_4
    if-ne v0, v4, :cond_5

    add-int/lit8 v9, v8, 0x1

    .line 10
    iget-object v10, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbums:Ljava/util/List;

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    aput-object v10, v7, v8

    goto :goto_2

    :cond_5
    if-ne v0, v3, :cond_6

    add-int/lit8 v9, v8, 0x1

    .line 11
    iget-object v10, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mArtists:Ljava/util/List;

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    aput-object v10, v7, v8

    goto :goto_2

    :cond_6
    if-ne v0, v2, :cond_7

    add-int/lit8 v9, v8, 0x1

    .line 12
    iget-object v10, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mStyle:Ljava/util/List;

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    aput-object v10, v7, v8

    goto :goto_2

    :cond_7
    if-ne v0, v1, :cond_8

    add-int/lit8 v9, v8, 0x1

    .line 13
    iget-object v10, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAlbumArtist:Ljava/util/List;

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    aput-object v10, v7, v8

    goto :goto_2

    :cond_8
    :goto_3
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_9
    return-object v7

    .line 14
    :cond_a
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "toArray got unsupport clz : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public toArray([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)[TT;"
        }
    .end annotation

    .line 15
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " don\'t support toArray(T[] a)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
