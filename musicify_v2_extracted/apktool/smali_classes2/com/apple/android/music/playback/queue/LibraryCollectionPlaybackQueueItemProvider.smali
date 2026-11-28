.class public final Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;
.super Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;,
        Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;",
            ">;"
        }
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "LibColPlaybackQueue"

.field private static final serialVersionUID:J = 0x2L


# instance fields
.field private final cloudAlbumIdsByAlbumPid:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private volatile cloudAlbumIdsDisposable:LAh/b;

.field private entityChangesDisposable:LAh/b;

.field private filterByEntities:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM6/d;",
            ">;"
        }
    .end annotation
.end field

.field private filterContentType:I

.field private filterFavoriteItems:Z

.field private filterId:J

.field private filterOfflineContent:Z

.field private filterSubType:I

.field private volatile prefetchCloudAlbumIdsDisposable:LAh/b;

.field private volatile queryResults:Lcom/apple/android/medialibrary/results/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    .line 5
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsByAlbumPid:Ljava/util/Map;

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 4

    .line 18
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    .line 19
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    .line 20
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsByAlbumPid:Ljava/util/Map;

    .line 21
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 22
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterSubType:I

    .line 23
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterId:J

    .line 24
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 25
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    const-class v3, LM6/d;

    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    invoke-virtual {p1, v0, v3}, Landroid/os/Parcel;->readList(Ljava/util/List;Ljava/lang/ClassLoader;)V

    .line 26
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result p1

    if-ne p1, v2, :cond_1

    move v1, v2

    :cond_1
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterFavoriteItems:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)V
    .locals 2

    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;-><init>()V

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    .line 8
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsByAlbumPid:Ljava/util/Map;

    .line 9
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->b(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->f(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterSubType:I

    .line 11
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->d(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterId:J

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->e(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 13
    iget v0, p1, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->shuffleMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 14
    iget v0, p1, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->startItemIndex:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 15
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 16
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->a(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    .line 17
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->c(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterFavoriteItems:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)V

    return-void
.end method

.method public static synthetic a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->lambda$listenForEntityChangeNotifications$6(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static albumItemInfoAt(Lcom/apple/android/medialibrary/results/l;I)LM6/d;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_3

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-lt p1, v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    move-wide p0, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 22
    .line 23
    .line 24
    move-result-wide p0

    .line 25
    :goto_0
    cmp-long v1, p0, v1

    .line 26
    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_2
    const/4 v0, 0x3

    .line 31
    invoke-static {v0, p0, p1}, LF9/o;->h(IJ)LM6/d;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_3
    :goto_1
    return-object v0
.end method

.method public static synthetic b(Lv6/c;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->lambda$listenForEntityChangeNotifications$5(Lv6/c;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->lambda$prefetchRemainingCloudAlbumIds$2(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private collectUnresolvedAlbumItemInfos(Lcom/apple/android/medialibrary/results/l;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/results/l;",
            ")",
            "Ljava/util/List<",
            "LM6/d;",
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
    new-instance v1, Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_4

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    goto :goto_3

    .line 25
    :cond_0
    invoke-virtual {p1, v2}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const-wide/16 v4, 0x0

    .line 30
    .line 31
    if-nez v3, :cond_1

    .line 32
    .line 33
    move-wide v6, v4

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 36
    .line 37
    .line 38
    move-result-wide v6

    .line 39
    :goto_1
    cmp-long v3, v6, v4

    .line 40
    .line 41
    if-eqz v3, :cond_3

    .line 42
    .line 43
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsByAlbumPid:Ljava/util/Map;

    .line 44
    .line 45
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {v3, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_3

    .line 54
    .line 55
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-nez v3, :cond_2

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    const/4 v3, 0x3

    .line 67
    invoke-static {v3, v6, v7}, LF9/o;->h(IJ)LM6/d;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_4
    :goto_3
    return-object v0
.end method

.method private createQueryParams(LN6/f$b;)LN6/g;
    .locals 8

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->createSortDescriptor()LN6/l;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2}, Llb/a;->m()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x1

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    iput-boolean v3, v0, LN6/f$a;->n:Z

    .line 22
    .line 23
    :cond_0
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iput-object v1, v0, LN6/h$a;->a:LN6/l;

    .line 26
    .line 27
    :cond_1
    sget-object v1, LN6/f$b;->CollectionTypeNone:LN6/f$b;

    .line 28
    .line 29
    if-eq p1, v1, :cond_2

    .line 30
    .line 31
    const-string v1, "collectionType"

    .line 32
    .line 33
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, v0, LN6/f$a;->o:LN6/f$b;

    .line 37
    .line 38
    :cond_2
    iget p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 39
    .line 40
    const/16 v1, 0x8

    .line 41
    .line 42
    const/4 v2, 0x5

    .line 43
    const/4 v4, 0x3

    .line 44
    const/4 v5, 0x6

    .line 45
    if-eq p1, v3, :cond_d

    .line 46
    .line 47
    const/16 v6, 0x24

    .line 48
    .line 49
    if-ne p1, v6, :cond_3

    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_3
    const/4 v6, 0x2

    .line 54
    if-ne p1, v6, :cond_4

    .line 55
    .line 56
    sget-object p1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, LN6/f$a;->c(LN6/g$c;)V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_3

    .line 62
    .line 63
    :cond_4
    const/16 v7, 0x1b

    .line 64
    .line 65
    if-eq p1, v7, :cond_c

    .line 66
    .line 67
    const/16 v7, 0x1a

    .line 68
    .line 69
    if-ne p1, v7, :cond_5

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_5
    const/16 v7, 0x1e

    .line 73
    .line 74
    if-ne p1, v7, :cond_6

    .line 75
    .line 76
    sget-object p1, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 77
    .line 78
    invoke-virtual {v0, p1}, LN6/f$a;->c(LN6/g$c;)V

    .line 79
    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_6
    if-ne p1, v5, :cond_8

    .line 83
    .line 84
    iget v7, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterSubType:I

    .line 85
    .line 86
    if-eqz v7, :cond_8

    .line 87
    .line 88
    if-ne v7, v3, :cond_7

    .line 89
    .line 90
    sget-object p1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 91
    .line 92
    invoke-virtual {v0, p1}, LN6/f$a;->c(LN6/g$c;)V

    .line 93
    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_7
    if-ne v7, v6, :cond_e

    .line 97
    .line 98
    sget-object p1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 99
    .line 100
    invoke-virtual {v0, p1}, LN6/f$a;->c(LN6/g$c;)V

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_8
    if-eq p1, v4, :cond_b

    .line 105
    .line 106
    if-ne p1, v2, :cond_9

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_9
    if-ne p1, v1, :cond_a

    .line 110
    .line 111
    sget-object p1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 112
    .line 113
    invoke-virtual {v0, p1}, LN6/f$a;->c(LN6/g$c;)V

    .line 114
    .line 115
    .line 116
    sget-object p1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 117
    .line 118
    invoke-virtual {v0, p1}, LN6/f$a;->b(LN6/g$c;)V

    .line 119
    .line 120
    .line 121
    iput-boolean v3, v0, LN6/f$a;->p:Z

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_a
    sget-object p1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 125
    .line 126
    invoke-virtual {v0, p1}, LN6/f$a;->c(LN6/g$c;)V

    .line 127
    .line 128
    .line 129
    sget-object p1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 130
    .line 131
    invoke-virtual {v0, p1}, LN6/f$a;->b(LN6/g$c;)V

    .line 132
    .line 133
    .line 134
    sget-object p1, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 135
    .line 136
    invoke-virtual {v0, p1}, LN6/f$a;->b(LN6/g$c;)V

    .line 137
    .line 138
    .line 139
    sget-object p1, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 140
    .line 141
    invoke-virtual {v0, p1}, LN6/f$a;->b(LN6/g$c;)V

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_b
    :goto_0
    sget-object p1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 146
    .line 147
    invoke-virtual {v0, p1}, LN6/f$a;->c(LN6/g$c;)V

    .line 148
    .line 149
    .line 150
    sget-object p1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 151
    .line 152
    invoke-virtual {v0, p1}, LN6/f$a;->b(LN6/g$c;)V

    .line 153
    .line 154
    .line 155
    iget p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 156
    .line 157
    invoke-static {p1}, Lcom/apple/android/music/data/storeplatform/ContentTypeToMediaLibraryEntityType;->mapContentTypeToEntityType(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->e()I

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    iput p1, v0, LN6/f$a;->s:I

    .line 166
    .line 167
    iput-boolean v3, v0, LN6/f$a;->p:Z

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_c
    :goto_1
    sget-object p1, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 171
    .line 172
    invoke-virtual {v0, p1}, LN6/f$a;->c(LN6/g$c;)V

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_d
    :goto_2
    sget-object p1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 177
    .line 178
    invoke-virtual {v0, p1}, LN6/f$a;->c(LN6/g$c;)V

    .line 179
    .line 180
    .line 181
    :cond_e
    :goto_3
    iget-boolean p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 182
    .line 183
    if-eqz p1, :cond_f

    .line 184
    .line 185
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 186
    .line 187
    iput-object p1, v0, LN6/h$a;->c:LN6/g$a;

    .line 188
    .line 189
    :cond_f
    iget-boolean p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterFavoriteItems:Z

    .line 190
    .line 191
    iput-boolean p1, v0, LN6/h$a;->j:Z

    .line 192
    .line 193
    iput-boolean v3, v0, LN6/h$a;->g:Z

    .line 194
    .line 195
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    .line 196
    .line 197
    if-eqz p1, :cond_13

    .line 198
    .line 199
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-nez p1, :cond_13

    .line 204
    .line 205
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    .line 206
    .line 207
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 208
    .line 209
    .line 210
    iget p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 211
    .line 212
    if-eq p1, v4, :cond_10

    .line 213
    .line 214
    if-eq p1, v2, :cond_10

    .line 215
    .line 216
    if-eq p1, v5, :cond_10

    .line 217
    .line 218
    const/4 v2, 0x7

    .line 219
    if-eq p1, v2, :cond_10

    .line 220
    .line 221
    if-eq p1, v1, :cond_10

    .line 222
    .line 223
    goto/16 :goto_5

    .line 224
    .line 225
    :cond_10
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    .line 226
    .line 227
    const/4 v1, 0x0

    .line 228
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    check-cast p1, LM6/d;

    .line 233
    .line 234
    iget-object p1, p1, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 235
    .line 236
    if-eqz p1, :cond_11

    .line 237
    .line 238
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    if-eqz p1, :cond_12

    .line 243
    .line 244
    :cond_11
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    .line 245
    .line 246
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-eqz v1, :cond_12

    .line 255
    .line 256
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    check-cast v1, LM6/d;

    .line 261
    .line 262
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    sget-object v2, LM6/d$a;->a:[I

    .line 266
    .line 267
    iget-object v3, v1, LM6/d;->c:LM6/d$b;

    .line 268
    .line 269
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 270
    .line 271
    .line 272
    move-result v4

    .line 273
    aget v2, v2, v4

    .line 274
    .line 275
    iget-object v4, v1, LM6/d;->b:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 276
    .line 277
    packed-switch v2, :pswitch_data_0

    .line 278
    .line 279
    .line 280
    goto :goto_4

    .line 281
    :pswitch_0
    new-instance v2, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;

    .line 282
    .line 283
    invoke-direct {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->e()I

    .line 287
    .line 288
    .line 289
    move-result v2

    .line 290
    invoke-virtual {v3}, LM6/d$b;->e()I

    .line 291
    .line 292
    .line 293
    move-result v3

    .line 294
    iget-object v4, v1, LM6/d;->e:Ljava/lang/String;

    .line 295
    .line 296
    invoke-static {v2, v3, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;->create(IILjava/lang/String;)Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    iput-object v2, v1, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 301
    .line 302
    goto :goto_4

    .line 303
    :pswitch_1
    new-instance v2, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;

    .line 304
    .line 305
    invoke-direct {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;-><init>()V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->e()I

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    invoke-virtual {v3}, LM6/d$b;->e()I

    .line 313
    .line 314
    .line 315
    move-result v3

    .line 316
    iget-wide v4, v1, LM6/d;->d:J

    .line 317
    .line 318
    invoke-static {v2, v3, v4, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;->create(IIJ)Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    iput-object v2, v1, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 323
    .line 324
    goto :goto_4

    .line 325
    :cond_12
    sget-object p1, LN6/l$a;->BY_ENTITY_FILTER:LN6/l$a;

    .line 326
    .line 327
    invoke-static {p1}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    iput-object p1, v0, LN6/h$a;->a:LN6/l;

    .line 332
    .line 333
    new-instance p1, LM6/c;

    .line 334
    .line 335
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    .line 336
    .line 337
    invoke-direct {p1, p0}, LM6/c;-><init>(Ljava/util/List;)V

    .line 338
    .line 339
    .line 340
    iput-object p1, v0, LN6/f$a;->q:LM6/c;

    .line 341
    .line 342
    :cond_13
    :goto_5
    new-instance p0, LN6/f;

    .line 343
    .line 344
    invoke-direct {p0, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 345
    .line 346
    .line 347
    return-object p0

    .line 348
    nop

    .line 349
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private createSortDescriptor()LN6/l;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    const/4 p0, 0x0

    .line 7
    return-object p0

    .line 8
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->GENRES:Lcom/apple/android/music/library/model/LibrarySections;

    .line 9
    .line 10
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getSortDescriptorForLibrarySection(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    sget-object p0, LN6/l$a;->BY_ALBUM_NAME:LN6/l$a;

    .line 17
    .line 18
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :cond_0
    return-object p0

    .line 23
    :pswitch_2
    sget-object p0, LN6/l$a;->BY_ALBUM_NAME:LN6/l$a;

    .line 24
    .line 25
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :pswitch_3
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 31
    .line 32
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getSortDescriptorForLibrarySection(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-nez p0, :cond_1

    .line 37
    .line 38
    sget-object p0, LN6/l$a;->BY_ALBUM_NAME:LN6/l$a;

    .line 39
    .line 40
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    :cond_1
    return-object p0

    .line 45
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->COMPILATIONS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 46
    .line 47
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getSortDescriptorForLibrarySection(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-nez p0, :cond_2

    .line 52
    .line 53
    sget-object p0, LN6/l$a;->BY_ALBUM_NAME:LN6/l$a;

    .line 54
    .line 55
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    :cond_2
    return-object p0

    .line 60
    :pswitch_5
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 61
    .line 62
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getSortDescriptorForLibrarySection(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-nez p0, :cond_3

    .line 67
    .line 68
    sget-object p0, LN6/l$a;->BY_ALBUM_NAME:LN6/l$a;

    .line 69
    .line 70
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    :cond_3
    return-object p0

    .line 75
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 76
    .line 77
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getSortDescriptorForLibrarySection(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    if-nez p0, :cond_4

    .line 82
    .line 83
    sget-object p0, LN6/l$a;->BY_TITLE:LN6/l$a;

    .line 84
    .line 85
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    :cond_4
    return-object p0

    .line 90
    :pswitch_7
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->SONGS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 91
    .line 92
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getSortDescriptorForLibrarySection(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-nez p0, :cond_6

    .line 97
    .line 98
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-virtual {p0}, Llb/a;->m()Z

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-eqz p0, :cond_5

    .line 107
    .line 108
    sget-object p0, LN6/l$a;->BY_PLAYBACK_INFO:LN6/l$a;

    .line 109
    .line 110
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 115
    :cond_5
    sget-object p0, LN6/l$a;->BY_TITLE:LN6/l$a;

    .line 116
    .line 117
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    :cond_6
    return-object p0

    .line 122
    nop

    .line 123
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static synthetic d(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;Lv6/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->lambda$listenForEntityChangeNotifications$7(Lv6/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static disposeQuietly(LAh/b;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, LAh/b;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public static synthetic f(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->lambda$getErrorHandler$8(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private fillCloudAlbumIds(Lcom/apple/android/medialibrary/results/l;)V
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_2

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    instance-of v2, v1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/apple/android/music/model/AlbumCollectionItem;->getCloudId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsByAlbumPid:Ljava/util/Map;

    .line 35
    .line 36
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 37
    .line 38
    .line 39
    move-result-wide v4

    .line 40
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v3, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    goto :goto_2

    .line 50
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 58
    .line 59
    .line 60
    throw p0
.end method

.method private getErrorHandler()LDh/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LDh/e<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, LJ3/I;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    invoke-direct {p0, v0}, LJ3/I;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method private static getSortDescriptorForLibrarySection(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;
    .locals 3

    .line 1
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 2
    .line 3
    const-string v0, "section"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {p0}, Lja/Y;->z(Lcom/apple/android/music/library/model/LibrarySections;)LO2/e$a;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v2, -0x1

    .line 22
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Number;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    sget-object v1, LOa/d;->BY_ARTIST:LOa/d;

    .line 37
    .line 38
    invoke-virtual {v1}, LOa/d;->getPosition()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-ne v0, v1, :cond_0

    .line 43
    .line 44
    sget-object p0, LN6/l$a;->BY_ARTIST_NAME:LN6/l$a;

    .line 45
    .line 46
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_0
    sget-object v1, LOa/d;->BY_TITLE:LOa/d;

    .line 52
    .line 53
    invoke-virtual {v1}, LOa/d;->getPosition()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-ne v0, v1, :cond_3

    .line 58
    .line 59
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->SONGS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 60
    .line 61
    if-eq p0, v0, :cond_2

    .line 62
    .line 63
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 64
    .line 65
    if-ne p0, v0, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    sget-object p0, LN6/l$a;->BY_ALBUM_NAME:LN6/l$a;

    .line 69
    .line 70
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :cond_2
    :goto_0
    sget-object p0, LN6/l$a;->BY_TITLE:LN6/l$a;

    .line 76
    .line 77
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :cond_3
    sget-object p0, LOa/d;->BY_OLDEST_FIRST:LOa/d;

    .line 83
    .line 84
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    if-ne v0, p0, :cond_4

    .line 89
    .line 90
    sget-object p0, LN6/l$a;->BY_DATE_RELEASED:LN6/l$a;

    .line 91
    .line 92
    sget-object v0, LN6/l$b;->ASCENDING_ORDER:LN6/l$b;

    .line 93
    .line 94
    new-instance v1, LN6/l;

    .line 95
    .line 96
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 97
    .line 98
    .line 99
    return-object v1

    .line 100
    :cond_4
    sget-object p0, LOa/d;->BY_NEWEST_FIRST:LOa/d;

    .line 101
    .line 102
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-ne v0, p0, :cond_5

    .line 107
    .line 108
    sget-object p0, LN6/l$a;->BY_DATE_RELEASED:LN6/l$a;

    .line 109
    .line 110
    sget-object v0, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 111
    .line 112
    new-instance v1, LN6/l;

    .line 113
    .line 114
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 115
    .line 116
    .line 117
    return-object v1

    .line 118
    :cond_5
    sget-object p0, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 119
    .line 120
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    if-ne v0, p0, :cond_6

    .line 125
    .line 126
    sget-object p0, LN6/l$a;->BY_RECENTLY_ADDED:LN6/l$a;

    .line 127
    .line 128
    sget-object v0, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 129
    .line 130
    new-instance v1, LN6/l;

    .line 131
    .line 132
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 133
    .line 134
    .line 135
    return-object v1

    .line 136
    :cond_6
    const/4 p0, 0x0

    .line 137
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->lambda$waitForQueryResults$4(Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->lambda$prefetchRemainingCloudAlbumIds$3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->fillCloudAlbumIds(Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->lambda$resolveCloudAlbumIds$0(Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->lambda$resolveCloudAlbumIds$1(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$getErrorHandler$8(Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private static lambda$listenForEntityChangeNotifications$5(Lv6/c;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget p0, p0, Lv6/c;->b:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-ne p0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    return v0
.end method

.method private static synthetic lambda$listenForEntityChangeNotifications$6(Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$listenForEntityChangeNotifications$7(Lv6/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->onLibraryEntityChangedEvent(Lv6/c;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static synthetic lambda$prefetchRemainingCloudAlbumIds$2(Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-void
.end method

.method private lambda$prefetchRemainingCloudAlbumIds$3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->collectUnresolvedAlbumItemInfos(Lcom/apple/android/medialibrary/results/l;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->prefetchCloudAlbumIdsDisposable:LAh/b;

    .line 34
    .line 35
    invoke-static {v2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->disposeQuietly(LAh/b;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v1, v0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryCloudAlbumIds(Lcom/apple/android/medialibrary/library/MediaLibrary;Ljava/util/List;)Lzh/m;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object v1, LWh/a;->c:LOh/f;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    new-instance v1, LA6/k;

    .line 49
    .line 50
    invoke-direct {v1, p0}, LA6/k;-><init>(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance v2, LJ3/E;

    .line 54
    .line 55
    const/4 v3, 0x5

    .line 56
    invoke-direct {v2, v3}, LJ3/E;-><init>(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->prefetchCloudAlbumIdsDisposable:LAh/b;

    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    :goto_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method private synthetic lambda$resolveCloudAlbumIds$0(Lcom/apple/android/medialibrary/results/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->fillCloudAlbumIds(Lcom/apple/android/medialibrary/results/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->notifyPreparedThenPrefetch()V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->notifyPreparedThenPrefetch()V

    .line 10
    .line 11
    .line 12
    throw p1
.end method

.method private synthetic lambda$resolveCloudAlbumIds$1(Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->notifyPreparedThenPrefetch()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$waitForQueryResults$4(Lcom/apple/android/medialibrary/results/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->handleQueryResults(Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->listenForEntityChangeNotifications()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;)Lcom/apple/android/medialibrary/results/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    return-object p0
.end method

.method private notifyPreparedThenPrefetch()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->prefetchRemainingCloudAlbumIds()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private onLibraryEntityChangedEvent(Lv6/c;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget v0, p1, Lv6/c;->b:I

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-wide v0, p1, Lv6/c;->a:J

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 24
    .line 25
    invoke-virtual {v2, v0, v1}, Lcom/apple/android/medialibrary/results/l;->c(J)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-object p1, p1, Lv6/c;->c:Lv6/d;

    .line 30
    .line 31
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    if-ltz v0, :cond_1

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 37
    .line 38
    const/4 p1, 0x4

    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void

    .line 48
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 49
    .line 50
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private prefetchRemainingCloudAlbumIds()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/playback/queue/c;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/playback/queue/c;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private static queryCloudAlbumIds(Lcom/apple/android/medialibrary/library/MediaLibrary;Ljava/util/List;)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/library/MediaLibrary;",
            "Ljava/util/List<",
            "LM6/d;",
            ">;)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p0, p1, v0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->D(Ljava/util/List;LN6/g;)Lzh/m;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private resolveCloudAlbumIds(Lcom/apple/android/medialibrary/results/l;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getContainerType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 15
    .line 16
    const/4 v2, -0x1

    .line 17
    if-ne v0, v2, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    :cond_1
    invoke-static {p1, v0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->albumItemInfoAt(Lcom/apple/android/medialibrary/results/l;I)LM6/d;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-nez p1, :cond_2

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->notifyPreparedThenPrefetch()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez v0, :cond_3

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsDisposable:LAh/b;

    .line 43
    .line 44
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->disposeQuietly(LAh/b;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {v0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryCloudAlbumIds(Lcom/apple/android/medialibrary/library/MediaLibrary;Ljava/util/List;)Lzh/m;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    sget-object v0, LWh/a;->c:LOh/f;

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance v0, LC2/b;

    .line 62
    .line 63
    const/4 v1, 0x6

    .line 64
    invoke-direct {v0, p0, v1}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    new-instance v1, LC2/c;

    .line 68
    .line 69
    const/16 v2, 0x8

    .line 70
    .line 71
    invoke-direct {v1, p0, v2}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsDisposable:LAh/b;

    .line 79
    .line 80
    return-void
.end method


# virtual methods
.method public getContainerPersistentId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContainerStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getContainerType()I
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x5

    .line 10
    if-eq p0, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x6

    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/16 v0, 0x8

    .line 16
    .line 17
    if-eq p0, v0, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x2

    .line 22
    return p0

    .line 23
    :cond_1
    const/4 p0, 0x1

    .line 24
    return p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ltz p1, :cond_2

    .line 14
    .line 15
    if-lt p1, v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    instance-of p1, p0, Lcom/apple/android/music/model/PlaybackItem;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    new-instance p1, Lcom/apple/android/music/playback/model/LibraryMediaItem;

    .line 29
    .line 30
    check-cast p0, Lcom/apple/android/music/model/PlaybackItem;

    .line 31
    .line 32
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;-><init>(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 33
    .line 34
    .line 35
    return-object p1

    .line 36
    :cond_2
    :goto_0
    return-object v1
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public handleQueryResults(Lcom/apple/android/medialibrary/results/l;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->resolveCloudAlbumIds(Lcom/apple/android/medialibrary/results/l;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 17
    .line 18
    new-instance p1, Ljava/io/IOException;

    .line 19
    .line 20
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v1, "Media library Error invalid queryResults"

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public isCollaborative()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isEditable()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isDynamic()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    xor-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    return p0
.end method

.method public listenForEntityChangeNotifications()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->s:LXh/b;

    .line 8
    .line 9
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget-object v2, LWh/a;->b:LOh/b;

    .line 15
    .line 16
    const-string v3, "unit is null"

    .line 17
    .line 18
    invoke-static {v1, v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v1, "scheduler is null"

    .line 22
    .line 23
    invoke-static {v2, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance v1, LKh/x;

    .line 27
    .line 28
    invoke-direct {v1, v0, v2}, LKh/x;-><init>(Lzh/i;LOh/b;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, LG4/I;

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    invoke-direct {v0, v2}, LG4/I;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v0}, Lzh/i;->f(LDh/h;)LKh/j;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, LJ3/F;

    .line 42
    .line 43
    const/4 v2, 0x4

    .line 44
    invoke-direct {v1, v2}, LJ3/F;-><init>(I)V

    .line 45
    .line 46
    .line 47
    new-instance v2, LKh/e;

    .line 48
    .line 49
    invoke-direct {v2, v0, v1}, LKh/e;-><init>(Lzh/i;LDh/e;)V

    .line 50
    .line 51
    .line 52
    new-instance v0, LG4/M;

    .line 53
    .line 54
    const/4 v1, 0x4

    .line 55
    invoke-direct {v0, p0, v1}, LG4/M;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    sget-object v1, LFh/a;->e:LFh/a$j;

    .line 59
    .line 60
    invoke-virtual {v2, v0, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->entityChangesDisposable:LAh/b;

    .line 65
    .line 66
    return-void
.end method

.method public onEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask;

    .line 9
    .line 10
    iget-wide v2, p1, LE9/b;->b:J

    .line 11
    .line 12
    invoke-direct {v1, p0, v2, v3}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask;-><init>(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;J)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public performQuery(LDh/e;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LN6/d;

    .line 6
    .line 7
    invoke-direct {v1}, LN6/d;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v2, LN6/f$b;->CollectionTypeNone:LN6/f$b;

    .line 11
    .line 12
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->createQueryParams(LN6/f$b;)LN6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v4}, Llb/a;->m()Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    const/4 v5, 0x1

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    invoke-static {}, Lja/L0;->d()Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    xor-int/2addr v4, v5

    .line 32
    iget-object v6, v1, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 33
    .line 34
    invoke-virtual {v6, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;->setRestrictExplicitLyrics(Z)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v3, v1}, LN6/g;->f(LN6/d;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget v1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 41
    .line 42
    if-eq v1, v5, :cond_7

    .line 43
    .line 44
    const/4 v4, 0x2

    .line 45
    if-eq v1, v4, :cond_7

    .line 46
    .line 47
    const/4 v4, 0x3

    .line 48
    if-eq v1, v4, :cond_7

    .line 49
    .line 50
    const/4 v4, 0x5

    .line 51
    if-eq v1, v4, :cond_6

    .line 52
    .line 53
    const/4 v4, 0x6

    .line 54
    if-eq v1, v4, :cond_5

    .line 55
    .line 56
    const/4 v4, 0x7

    .line 57
    if-eq v1, v4, :cond_4

    .line 58
    .line 59
    const/16 v4, 0x8

    .line 60
    .line 61
    if-eq v1, v4, :cond_3

    .line 62
    .line 63
    const/16 v4, 0x1a

    .line 64
    .line 65
    if-eq v1, v4, :cond_2

    .line 66
    .line 67
    const/16 v4, 0x1b

    .line 68
    .line 69
    if-eq v1, v4, :cond_7

    .line 70
    .line 71
    const/16 v4, 0x1e

    .line 72
    .line 73
    if-eq v1, v4, :cond_7

    .line 74
    .line 75
    const/16 v4, 0x24

    .line 76
    .line 77
    if-ne v1, v4, :cond_1

    .line 78
    .line 79
    goto/16 :goto_0

    .line 80
    .line 81
    :cond_1
    new-instance p0, Ljava/io/IOException;

    .line 82
    .line 83
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 84
    .line 85
    const-string v0, "Invalid filter content type"

    .line 86
    .line 87
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    throw p0

    .line 94
    :cond_2
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 95
    .line 96
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 97
    .line 98
    iget-wide v4, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterId:J

    .line 99
    .line 100
    new-instance v6, LM6/d;

    .line 101
    .line 102
    invoke-direct {v6, v1, v3, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 103
    .line 104
    .line 105
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->createQueryParams(LN6/f$b;)LN6/g;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 110
    .line 111
    invoke-virtual {v0, v6, v1}, Lcom/apple/android/medialibrary/library/a;->Q(LM6/d;LN6/g;)Lzh/m;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getErrorHandler()LDh/e;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v0, p1, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 120
    .line 121
    .line 122
    goto/16 :goto_2

    .line 123
    .line 124
    :cond_3
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeGenre:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 125
    .line 126
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 127
    .line 128
    iget-wide v4, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterId:J

    .line 129
    .line 130
    new-instance v6, LM6/d;

    .line 131
    .line 132
    invoke-direct {v6, v1, v3, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 133
    .line 134
    .line 135
    invoke-static {v6}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->createQueryParams(LN6/f$b;)LN6/g;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 144
    .line 145
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/medialibrary/library/a;->j0(Ljava/util/List;LN6/g;)Lzh/m;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getErrorHandler()LDh/e;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v0, p1, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 154
    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_4
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeComposer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 158
    .line 159
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 160
    .line 161
    iget-wide v4, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterId:J

    .line 162
    .line 163
    new-instance v6, LM6/d;

    .line 164
    .line 165
    invoke-direct {v6, v1, v3, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 166
    .line 167
    .line 168
    invoke-static {v6}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->createQueryParams(LN6/f$b;)LN6/g;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 177
    .line 178
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/medialibrary/library/a;->j0(Ljava/util/List;LN6/g;)Lzh/m;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getErrorHandler()LDh/e;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v0, p1, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 187
    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_5
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 191
    .line 192
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 193
    .line 194
    iget-wide v4, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterId:J

    .line 195
    .line 196
    new-instance v6, LM6/d;

    .line 197
    .line 198
    invoke-direct {v6, v1, v3, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 199
    .line 200
    .line 201
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->createQueryParams(LN6/f$b;)LN6/g;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 206
    .line 207
    invoke-virtual {v0, v6, v1}, Lcom/apple/android/medialibrary/library/a;->k(LM6/d;LN6/g;)Lzh/m;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getErrorHandler()LDh/e;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {v0, p1, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 216
    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_6
    sget-object v1, LN6/f$b;->CollectionTypeCompilation:LN6/f$b;

    .line 220
    .line 221
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->createQueryParams(LN6/f$b;)LN6/g;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 226
    .line 227
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getErrorHandler()LDh/e;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-virtual {v0, p1, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 236
    .line 237
    .line 238
    goto :goto_2

    .line 239
    :cond_7
    :goto_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-virtual {v1}, Llb/a;->m()Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    if-eqz v1, :cond_8

    .line 248
    .line 249
    goto :goto_1

    .line 250
    :cond_8
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->createQueryParams(LN6/f$b;)LN6/g;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    :goto_1
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 255
    .line 256
    invoke-virtual {v0, v3}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getErrorHandler()LDh/e;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-virtual {v0, p1, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 265
    .line 266
    .line 267
    :goto_2
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    invoke-virtual {p1, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-nez v0, :cond_9

    .line 276
    .line 277
    const/4 v0, 0x0

    .line 278
    invoke-virtual {p1, v0, p0, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 279
    .line 280
    .line 281
    :cond_9
    return-void
.end method

.method public populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
    .locals 10

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_9

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    :cond_0
    move-object v1, v0

    .line 25
    check-cast v1, Lcom/apple/android/music/playback/model/LibraryMediaItem;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->shouldReportPlayActivity()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    iget v3, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    .line 32
    .line 33
    if-nez v3, :cond_2

    .line 34
    .line 35
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 42
    .line 43
    .line 44
    if-nez v2, :cond_1

    .line 45
    .line 46
    const/16 v3, 0x9

    .line 47
    .line 48
    invoke-virtual {p1, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->isCollaborative()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    invoke-virtual {p1, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->isCollaborative(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 56
    .line 57
    .line 58
    :cond_2
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    if-eqz v3, :cond_3

    .line 63
    .line 64
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    invoke-virtual {p1, v4, v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 69
    .line 70
    .line 71
    :cond_3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getReportingAdamId()J

    .line 72
    .line 73
    .line 74
    move-result-wide v4

    .line 75
    const-wide/16 v6, 0x0

    .line 76
    .line 77
    if-eqz v2, :cond_4

    .line 78
    .line 79
    cmp-long v8, v4, v6

    .line 80
    .line 81
    if-eqz v8, :cond_4

    .line 82
    .line 83
    invoke-virtual {p1, v4, v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->reportingAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 84
    .line 85
    .line 86
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->inLibrary()Z

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    if-nez v8, :cond_5

    .line 91
    .line 92
    if-eqz v3, :cond_5

    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    if-nez v9, :cond_5

    .line 99
    .line 100
    cmp-long v4, v4, v6

    .line 101
    .line 102
    if-nez v4, :cond_5

    .line 103
    .line 104
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 105
    .line 106
    .line 107
    move-result-wide v3

    .line 108
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->reportingAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 109
    .line 110
    .line 111
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getCloudId()J

    .line 112
    .line 113
    .line 114
    move-result-wide v3

    .line 115
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 116
    .line 117
    .line 118
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    const/4 v4, 0x4

    .line 123
    const/4 v5, 0x0

    .line 124
    if-ne v3, v4, :cond_6

    .line 125
    .line 126
    const/4 v1, 0x5

    .line 127
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 128
    .line 129
    .line 130
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumSubscriptionStoreId()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-static {p1, v5, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->populateAlbumContainerIds(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getContainerType()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    const/4 v4, 0x1

    .line 143
    if-ne v3, v4, :cond_8

    .line 144
    .line 145
    if-eqz v8, :cond_7

    .line 146
    .line 147
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsByAlbumPid:Ljava/util/Map;

    .line 148
    .line 149
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getCollectionPersistentId()J

    .line 150
    .line 151
    .line 152
    move-result-wide v4

    .line 153
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    move-object v5, v1

    .line 162
    check-cast v5, Ljava/lang/String;

    .line 163
    .line 164
    :cond_7
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumSubscriptionStoreId()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-static {p1, v5, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->populateAlbumContainerIds(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getContainerType()I

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    :goto_0
    if-eqz v2, :cond_9

    .line 179
    .line 180
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 181
    .line 182
    invoke-static {p0, p2}, Lcom/apple/android/music/playback/queue/UtilsKt;->collectDebugInformation(Lcom/apple/android/medialibrary/results/l;I)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->debugInformation(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 187
    .line 188
    .line 189
    :cond_9
    return-void
.end method

.method public prepareInternal()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->isSubscribedAndLoggedIn()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->waitForMediaLibraryToBeAvailable()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 12
    .line 13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v1, "The user is not subscribed or logged in"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public readExternal(Ljava/io/ObjectInput;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->readExternal(Ljava/io/ObjectInput;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterSubType:I

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/io/DataInput;->readLong()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterId:J

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterFavoriteItems:Z

    .line 33
    .line 34
    return-void
.end method

.method public release(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->release(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsDisposable:LAh/b;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->disposeQuietly(LAh/b;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsDisposable:LAh/b;

    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->prefetchCloudAlbumIdsDisposable:LAh/b;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->disposeQuietly(LAh/b;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->prefetchCloudAlbumIdsDisposable:LAh/b;

    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->cloudAlbumIdsByAlbumPid:Ljava/util/Map;

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->entityChangesDisposable:LAh/b;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    invoke-virtual {p1, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterId:J

    .line 8
    .line 9
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget v2, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 14
    .line 15
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-boolean v3, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 20
    .line 21
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterFavoriteItems:Z

    .line 26
    .line 27
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    filled-new-array {v0, v1, v2, v3, p0}, [Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v0, "LibraryCollectionPlaybackQueueItemProvider{startIndex = %d, filterId = %d, filterContentType = %d, filterOffline = %b, filterFavoriteItems = %b}"

    .line 36
    .line 37
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public waitForQueryResults()V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, LI3/M;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LI3/M;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->performQuery(LDh/e;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :catch_0
    move-exception v0

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-virtual {p0, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public writeExternal(Ljava/io/ObjectOutput;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->writeExternal(Ljava/io/ObjectOutput;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 5
    .line 6
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 7
    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterSubType:I

    .line 10
    .line 11
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 12
    .line 13
    .line 14
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterId:J

    .line 15
    .line 16
    invoke-interface {p1, v0, v1}, Ljava/io/DataOutput;->writeLong(J)V

    .line 17
    .line 18
    .line 19
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 20
    .line 21
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 22
    .line 23
    .line 24
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterFavoriteItems:Z

    .line 25
    .line 26
    invoke-interface {p1, p0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    iget p2, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterContentType:I

    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    .line 8
    .line 9
    iget p2, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterSubType:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 12
    .line 13
    .line 14
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterId:J

    .line 15
    .line 16
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 17
    .line 18
    .line 19
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterByEntities:Ljava/util/List;

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeList(Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->filterFavoriteItems:Z

    .line 30
    .line 31
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeByte(B)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
