.class public final Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;
.super Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;,
        Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$UpdateItemMetadataTask;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;",
            ">;"
        }
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "LibItmPlaybackQueue"

.field private static final parcelItemStore:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = 0x3L


# instance fields
.field private cloudAlbumId:Ljava/lang/String;

.field private cloudLibraryUniversalId:Ljava/lang/String;

.field private cloudPlaylistId:Ljava/lang/String;

.field private containerArtworkToken:Ljava/lang/String;

.field private containerPlayCountReported:Z

.field private currentPlaylistItemPersistentId:J

.field private entityChangesDisposable:LAh/b;

.field private filterByContentType:I

.field private filterById:J

.field private filterOfflineContent:Z

.field private isCollaborative:Z

.field private isSmartPlaylist:Z

.field private item:Lcom/apple/android/music/model/CollectionItemView;

.field private itemContentType:I

.field private itemPersistentId:J

.field private itemStoreId:Ljava/lang/String;

.field private playlistGlobalId:Ljava/lang/String;

.field private postUpdatedIndex:I

.field private preUpdatedIndex:I

.field private queryOnlyLibraryItems:Z

.field private volatile queryResults:Lcom/apple/android/medialibrary/results/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->parcelItemStore:Ljava/util/HashMap;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;-><init>()V

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 5

    .line 44
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    .line 45
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 46
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemStoreId:Ljava/lang/String;

    .line 47
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 48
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
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryOnlyLibraryItems:Z

    .line 49
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-ne v0, v2, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 50
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterByContentType:I

    .line 51
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v3

    iput-wide v3, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterById:J

    .line 52
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 53
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 54
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 55
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 56
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-ne v0, v2, :cond_2

    move v0, v2

    goto :goto_2

    :cond_2
    move v0, v1

    :goto_2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 57
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->preUpdatedIndex:I

    .line 58
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->postUpdatedIndex:I

    .line 59
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v3

    iput-wide v3, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->currentPlaylistItemPersistentId:J

    .line 60
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 61
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-ne v0, v2, :cond_3

    move v1, v2

    :cond_3
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isCollaborative:Z

    .line 62
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->containerArtworkToken:Ljava/lang/String;

    .line 63
    const-class p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;

    monitor-enter p1

    .line 64
    :try_start_0
    sget-object v0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->parcelItemStore:Ljava/util/HashMap;

    iget v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 65
    iget v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 66
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->getParcelItemStoreSize()I

    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    goto :goto_3

    :catchall_0
    move-exception p0

    goto :goto_4

    .line 67
    :cond_4
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 68
    :goto_3
    monitor-exit p1

    return-void

    :goto_4
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;)V
    .locals 4

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;-><init>()V

    .line 5
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 6
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 7
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemStoreId:Ljava/lang/String;

    .line 8
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 9
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->item:Lcom/apple/android/music/model/CollectionItemView;

    instance-of v1, v0, Lcom/apple/android/music/model/AlbumCollectionItem;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    .line 10
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryOnlyLibraryItems:Z

    .line 11
    check-cast v0, Lcom/apple/android/music/model/AlbumCollectionItem;

    invoke-virtual {v0}, Lcom/apple/android/music/model/AlbumCollectionItem;->getCloudId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 12
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->containerTitle:Ljava/lang/String;

    goto :goto_0

    .line 13
    :cond_0
    instance-of v1, v0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    if-eqz v1, :cond_4

    .line 14
    move-object v1, v0

    check-cast v1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 15
    iput-boolean v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryOnlyLibraryItems:Z

    .line 16
    instance-of v3, v0, Lcom/apple/android/music/model/Playlist;

    if-eqz v3, :cond_3

    .line 17
    check-cast v0, Lcom/apple/android/music/model/Playlist;

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/model/Playlist;->getTitle()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->containerTitle:Ljava/lang/String;

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isPublic()Z

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSubscribed()Z

    move-result v3

    if-eqz v3, :cond_2

    .line 20
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 21
    :cond_2
    invoke-virtual {v0}, Lcom/apple/android/music/model/Playlist;->getCloudLibraryUniversalId()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/model/Playlist;->getCloudId()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmart()Z

    move-result v3

    iput-boolean v3, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative()Z

    move-result v3

    iput-boolean v3, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isCollaborative:Z

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getArtworkToken()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->containerArtworkToken:Ljava/lang/String;

    .line 26
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getVersionHash()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_4

    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getVersionHash()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 29
    :cond_4
    :goto_0
    iget v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->startItemIndex:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 30
    iget v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->shuffleMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 31
    iget v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 32
    iget-boolean v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterOfflineContent:Z

    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 33
    iget v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterByContentType:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterByContentType:I

    .line 34
    iget-wide v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterById:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterById:J

    .line 35
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 36
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->recommendationId:Ljava/lang/String;

    const/4 v0, -0x1

    .line 37
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->preUpdatedIndex:I

    .line 38
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->postUpdatedIndex:I

    const-wide/16 v0, -0x1

    .line 39
    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->currentPlaylistItemPersistentId:J

    .line 40
    iput-boolean v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->containerPlayCountReported:Z

    .line 41
    iget v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 42
    iget-boolean v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 43
    iget-object p1, p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->item:Lcom/apple/android/music/model/CollectionItemView;

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->item:Lcom/apple/android/music/model/CollectionItemView;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;)V

    return-void
.end method

.method public static synthetic a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->lambda$listenForEntityChangeNotifications$2(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->lambda$getErrorHandler$8(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LDh/e;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->lambda$performQuery$7(LDh/e;Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private createItemInfo()LM6/d;
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    if-eq v0, v1, :cond_5

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_5

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x5

    .line 18
    if-eq v0, v1, :cond_3

    .line 19
    .line 20
    const/16 v1, 0x1a

    .line 21
    .line 22
    if-eq v0, v1, :cond_3

    .line 23
    .line 24
    const/16 v1, 0x1b

    .line 25
    .line 26
    if-eq v0, v1, :cond_5

    .line 27
    .line 28
    const/16 v1, 0x1e

    .line 29
    .line 30
    if-eq v0, v1, :cond_5

    .line 31
    .line 32
    const/16 v1, 0x24

    .line 33
    .line 34
    if-eq v0, v1, :cond_5

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    return-object p0

    .line 38
    :cond_0
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 39
    .line 40
    cmp-long v2, v0, v2

    .line 41
    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 45
    .line 46
    sget-object v2, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 47
    .line 48
    new-instance v3, LM6/d;

    .line 49
    .line 50
    invoke-direct {v3, p0, v2, v0, v1}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 51
    .line 52
    .line 53
    return-object v3

    .line 54
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_2

    .line 61
    .line 62
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v0, p0}, LM6/d;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$e;Ljava/lang/String;)LM6/d;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :cond_2
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 72
    .line 73
    sget-object v1, LM6/d$b;->ID_TYPE_STORE_CLOUD_ID:LM6/d$b;

    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemStoreId:Ljava/lang/String;

    .line 76
    .line 77
    new-instance v2, LM6/d;

    .line 78
    .line 79
    invoke-direct {v2, v0, v1, p0}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return-object v2

    .line 83
    :cond_3
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 84
    .line 85
    cmp-long v2, v0, v2

    .line 86
    .line 87
    if-eqz v2, :cond_4

    .line 88
    .line 89
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 90
    .line 91
    sget-object v2, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 92
    .line 93
    new-instance v3, LM6/d;

    .line 94
    .line 95
    invoke-direct {v3, p0, v2, v0, v1}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 96
    .line 97
    .line 98
    return-object v3

    .line 99
    :cond_4
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 100
    .line 101
    sget-object v1, LM6/d$b;->ID_TYPE_STORE_ID:LM6/d$b;

    .line 102
    .line 103
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemStoreId:Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {p0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 110
    .line 111
    .line 112
    move-result-wide v2

    .line 113
    new-instance p0, LM6/d;

    .line 114
    .line 115
    invoke-direct {p0, v0, v1, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 116
    .line 117
    .line 118
    return-object p0

    .line 119
    :cond_5
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 120
    .line 121
    cmp-long v2, v0, v2

    .line 122
    .line 123
    if-eqz v2, :cond_6

    .line 124
    .line 125
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 126
    .line 127
    sget-object v2, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 128
    .line 129
    new-instance v3, LM6/d;

    .line 130
    .line 131
    invoke-direct {v3, p0, v2, v0, v1}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 132
    .line 133
    .line 134
    return-object v3

    .line 135
    :cond_6
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 136
    .line 137
    sget-object v1, LM6/d$b;->ID_TYPE_STORE_ID:LM6/d$b;

    .line 138
    .line 139
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemStoreId:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {p0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 146
    .line 147
    .line 148
    move-result-wide v2

    .line 149
    new-instance p0, LM6/d;

    .line 150
    .line 151
    invoke-direct {p0, v0, v1, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 152
    .line 153
    .line 154
    return-object p0
.end method

.method public static synthetic d(LDh/e;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->lambda$performQuery$5(LDh/e;Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private enrichMediaItemWithCatalogMetadata(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/playback/model/LibraryMediaItem;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p1, Lcom/apple/android/music/model/CollectionChildrenSource;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/model/CollectionChildrenSource;

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionChildrenSource;->getChildren()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionChildrenSource;->getChildren()Ljava/util/Map;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 30
    .line 31
    instance-of p1, p0, Lcom/apple/android/music/model/Song;

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_0

    .line 48
    .line 49
    invoke-static {p2, p0}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->applyEditorialVideo(Lcom/apple/android/music/playback/model/LibraryMediaItem;Ljava/util/Map;)Lcom/apple/android/music/playback/model/LibraryMediaItem;

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->lambda$waitForQueryResults$0(Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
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
    new-instance p0, LF9/j;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    invoke-direct {p0, v0}, LF9/j;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method private getItemPosition(I)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->preUpdatedIndex:I

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->postUpdatedIndex:I

    .line 4
    .line 5
    if-eq v0, p0, :cond_1

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    if-eq p0, v1, :cond_1

    .line 11
    .line 12
    if-ne p1, v0, :cond_0

    .line 13
    .line 14
    return p0

    .line 15
    :cond_0
    if-ne p1, p0, :cond_1

    .line 16
    .line 17
    return v0

    .line 18
    :cond_1
    return p1
.end method

.method private getParcelItemStoreSize()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/model/CollectionChildrenSource;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/model/CollectionChildrenSource;

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionChildrenSource;->getChildren()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, -0x1

    .line 19
    return p0
.end method

.method public static synthetic h(LDh/e;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->lambda$performQuery$6(LDh/e;Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;Lv6/c;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->lambda$listenForEntityChangeNotifications$1(Lv6/c;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic j(Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->lambda$updateContainerPlayCountIfNeeded$9(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;Lv6/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->lambda$listenForEntityChangeNotifications$3(Lv6/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;JLv6/c;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->lambda$onLibraryEntityChangedEvent$4(JLv6/c;Lcom/apple/android/medialibrary/results/l;)V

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

.method private lambda$listenForEntityChangeNotifications$1(Lv6/c;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget v0, p1, Lv6/c;->b:I

    .line 2
    .line 3
    iget-object v0, p1, Lv6/c;->c:Lv6/d;

    .line 4
    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x4

    .line 10
    iget-wide v3, p1, Lv6/c;->a:J

    .line 11
    .line 12
    iget p1, p1, Lv6/c;->b:I

    .line 13
    .line 14
    if-ne p1, v2, :cond_0

    .line 15
    .line 16
    iget-wide v5, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 17
    .line 18
    cmp-long v5, v3, v5

    .line 19
    .line 20
    if-nez v5, :cond_0

    .line 21
    .line 22
    iget-boolean v5, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 23
    .line 24
    if-eqz v5, :cond_3

    .line 25
    .line 26
    :cond_0
    if-ne p1, v2, :cond_1

    .line 27
    .line 28
    iget-wide v5, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 29
    .line 30
    cmp-long p0, v3, v5

    .line 31
    .line 32
    if-nez p0, :cond_1

    .line 33
    .line 34
    sget-object p0, Lv6/d;->MUTATED_PLAYLIST:Lv6/d;

    .line 35
    .line 36
    if-eq v0, p0, :cond_3

    .line 37
    .line 38
    :cond_1
    if-eq p1, v1, :cond_3

    .line 39
    .line 40
    const/4 p0, 0x2

    .line 41
    if-ne p1, p0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 p0, 0x0

    .line 45
    return p0

    .line 46
    :cond_3
    :goto_0
    return v1
.end method

.method private static synthetic lambda$listenForEntityChangeNotifications$2(Ljava/lang/Throwable;)V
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

.method private synthetic lambda$listenForEntityChangeNotifications$3(Lv6/c;)V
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
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->onLibraryEntityChangedEvent(Lv6/c;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private lambda$onLibraryEntityChangedEvent$4(JLv6/c;Lcom/apple/android/medialibrary/results/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-wide p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->currentPlaylistItemPersistentId:J

    .line 2
    .line 3
    monitor-enter p4

    .line 4
    :try_start_0
    invoke-virtual {p4}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p4, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->indexAtPlaylistItemPersistentID(J)I

    .line 17
    .line 18
    .line 19
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const/4 p1, -0x1

    .line 24
    :goto_0
    monitor-exit p4

    .line 25
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->postUpdatedIndex:I

    .line 26
    .line 27
    iget p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->preUpdatedIndex:I

    .line 28
    .line 29
    new-instance v0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;

    .line 30
    .line 31
    invoke-direct {v0, p2, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;-><init>(II)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p3, Lv6/c;->c:Lv6/d;

    .line 35
    .line 36
    sget-object p2, Lv6/d;->MUTATED_PLAYLIST:Lv6/d;

    .line 37
    .line 38
    const/4 p3, 0x3

    .line 39
    if-ne p1, p2, :cond_2

    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 42
    .line 43
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 44
    .line 45
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    const/4 v1, 0x0

    .line 50
    const/4 v2, 0x4

    .line 51
    invoke-virtual {p1, v2, p2, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 56
    .line 57
    .line 58
    sget-object p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;->ItemChangeUpdate:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    invoke-virtual {p0, p4, p3, p1, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->handleQueryResults(Lcom/apple/android/medialibrary/results/l;IILcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;)V

    .line 65
    .line 66
    .line 67
    instance-of p1, p4, Lcom/apple/android/medialibrary/results/d;

    .line 68
    .line 69
    if-eqz p1, :cond_1

    .line 70
    .line 71
    check-cast p4, Lcom/apple/android/medialibrary/results/d;

    .line 72
    .line 73
    iget-object p1, p4, Lcom/apple/android/medialibrary/results/d;->f:Lcom/apple/android/music/model/CollectionItemView;

    .line 74
    .line 75
    instance-of p2, p1, Lcom/apple/android/music/model/Playlist;

    .line 76
    .line 77
    if-eqz p2, :cond_1

    .line 78
    .line 79
    check-cast p1, Lcom/apple/android/music/model/Playlist;

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/model/Playlist;->getCloudLibraryUniversalId()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/music/model/Playlist;->getCloudLibraryUniversalId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 89
    .line 90
    :cond_1
    return-void

    .line 91
    :cond_2
    sget-object p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;->ItemChangeMove:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;

    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    invoke-virtual {p0, p4, p3, p1, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->handleQueryResults(Lcom/apple/android/medialibrary/results/l;IILcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :goto_1
    :try_start_1
    monitor-exit p4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 102
    throw p0
.end method

.method private static synthetic lambda$performQuery$5(LDh/e;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, LDh/e;->accept(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$performQuery$6(LDh/e;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, LDh/e;->accept(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$performQuery$7(LDh/e;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, LDh/e;->accept(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$updateContainerPlayCountIfNeeded$9(Lcom/apple/android/medialibrary/results/SVMediaError;)V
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

.method private synthetic lambda$waitForQueryResults$0(Lcom/apple/android/medialibrary/results/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->handleQueryResults(Lcom/apple/android/medialibrary/results/l;I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->listenForEntityChangeNotifications()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;)Lcom/apple/android/medialibrary/results/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    return-object p0
.end method

.method private onLibraryEntityChangedEvent(Lv6/c;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_7

    .line 10
    .line 11
    iget v1, p1, Lv6/c;->b:I

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    const/4 v3, 0x4

    .line 15
    if-eq v1, v2, :cond_5

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    if-ne v1, v3, :cond_6

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 24
    .line 25
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_1
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPlaylistItemPersistentId()J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    const-wide/16 v4, -0x1

    .line 41
    .line 42
    cmp-long v2, v2, v4

    .line 43
    .line 44
    if-nez v2, :cond_2

    .line 45
    .line 46
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPlaylistItemPersistentId()J

    .line 52
    .line 53
    .line 54
    move-result-wide v2

    .line 55
    :goto_0
    iget-wide v4, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->currentPlaylistItemPersistentId:J

    .line 56
    .line 57
    cmp-long v0, v2, v4

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iput v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->preUpdatedIndex:I

    .line 62
    .line 63
    iput-wide v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->currentPlaylistItemPersistentId:J

    .line 64
    .line 65
    :cond_3
    iget-object v0, p1, Lv6/c;->c:Lv6/d;

    .line 66
    .line 67
    sget-object v1, Lv6/d;->MUTATED_PLAYLIST:Lv6/d;

    .line 68
    .line 69
    if-ne v0, v1, :cond_4

    .line 70
    .line 71
    iget-wide v0, p1, Lv6/c;->f:J

    .line 72
    .line 73
    const-wide/16 v4, 0x0

    .line 74
    .line 75
    cmp-long v4, v0, v4

    .line 76
    .line 77
    if-lez v4, :cond_4

    .line 78
    .line 79
    iget-wide v4, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 80
    .line 81
    cmp-long v4, v4, v0

    .line 82
    .line 83
    if-eqz v4, :cond_4

    .line 84
    .line 85
    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 86
    .line 87
    :cond_4
    new-instance v0, Lcom/apple/android/music/playback/queue/d;

    .line 88
    .line 89
    invoke-direct {v0, p0, v2, v3, p1}, Lcom/apple/android/music/playback/queue/d;-><init>(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;JLv6/c;)V

    .line 90
    .line 91
    .line 92
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->performQuery(LDh/e;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_5
    :goto_1
    iget-wide v1, p1, Lv6/c;->a:J

    .line 97
    .line 98
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/medialibrary/results/l;->c(J)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-ltz p1, :cond_6

    .line 103
    .line 104
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 105
    .line 106
    const/4 v0, 0x0

    .line 107
    invoke-virtual {p0, v3, p1, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 112
    .line 113
    .line 114
    :cond_6
    :goto_2
    return-void

    .line 115
    :cond_7
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method private performQuery(LDh/e;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LN6/f$a;

    .line 6
    .line 7
    invoke-direct {v1}, LN6/f$a;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v2, LN6/d;

    .line 11
    .line 12
    invoke-direct {v2}, LN6/d;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-boolean v3, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryOnlyLibraryItems:Z

    .line 16
    .line 17
    iput-boolean v3, v1, LN6/h$a;->f:Z

    .line 18
    .line 19
    sget-object v3, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 20
    .line 21
    invoke-virtual {v1, v3}, LN6/f$a;->c(LN6/g$c;)V

    .line 22
    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    iput-boolean v3, v1, LN6/h$a;->g:Z

    .line 26
    .line 27
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {v4}, Llb/a;->m()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    invoke-static {}, Lja/L0;->d()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    xor-int/2addr v3, v4

    .line 42
    iget-object v4, v2, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 43
    .line 44
    invoke-virtual {v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;->setRestrictExplicitLyrics(Z)V

    .line 45
    .line 46
    .line 47
    iput-object v2, v1, LN6/h$a;->e:LN6/d;

    .line 48
    .line 49
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2}, Llb/a;->m()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    iput-boolean v2, v1, LN6/f$a;->n:Z

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    sget-object v2, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 61
    .line 62
    invoke-virtual {v1, v2}, LN6/f$a;->b(LN6/g$c;)V

    .line 63
    .line 64
    .line 65
    sget-object v2, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 66
    .line 67
    invoke-virtual {v1, v2}, LN6/f$a;->b(LN6/g$c;)V

    .line 68
    .line 69
    .line 70
    sget-object v2, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 71
    .line 72
    invoke-virtual {v1, v2}, LN6/f$a;->b(LN6/g$c;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    iget-boolean v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 76
    .line 77
    if-eqz v2, :cond_1

    .line 78
    .line 79
    sget-object v2, LN6/g$a;->Downloaded:LN6/g$a;

    .line 80
    .line 81
    iput-object v2, v1, LN6/h$a;->c:LN6/g$a;

    .line 82
    .line 83
    :cond_1
    iget-wide v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterById:J

    .line 84
    .line 85
    const-wide/16 v4, 0x0

    .line 86
    .line 87
    cmp-long v4, v2, v4

    .line 88
    .line 89
    if-eqz v4, :cond_3

    .line 90
    .line 91
    iget v4, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterByContentType:I

    .line 92
    .line 93
    const/4 v5, 0x7

    .line 94
    if-eq v4, v5, :cond_2

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    new-instance v4, LM6/c;

    .line 98
    .line 99
    sget-object v5, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeComposer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 100
    .line 101
    sget-object v6, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 102
    .line 103
    new-instance v7, LM6/d;

    .line 104
    .line 105
    invoke-direct {v7, v5, v6, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 106
    .line 107
    .line 108
    invoke-static {v7}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    const-string v3, "itemInfoList"

    .line 113
    .line 114
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-direct {v4, v2}, LM6/c;-><init>(Ljava/util/List;)V

    .line 118
    .line 119
    .line 120
    iput-object v4, v1, LN6/f$a;->q:LM6/c;

    .line 121
    .line 122
    :cond_3
    :goto_1
    iget v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 123
    .line 124
    const/4 v3, 0x3

    .line 125
    if-eq v2, v3, :cond_5

    .line 126
    .line 127
    const/4 v3, 0x4

    .line 128
    if-eq v2, v3, :cond_4

    .line 129
    .line 130
    const/4 v3, 0x5

    .line 131
    if-eq v2, v3, :cond_5

    .line 132
    .line 133
    const/16 v3, 0x1a

    .line 134
    .line 135
    if-eq v2, v3, :cond_5

    .line 136
    .line 137
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->createItemInfo()LM6/d;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    new-instance v3, LN6/f;

    .line 146
    .line 147
    invoke-direct {v3, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 148
    .line 149
    .line 150
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 151
    .line 152
    invoke-virtual {v0, v2, v3}, Lcom/apple/android/medialibrary/library/a;->j0(Ljava/util/List;LN6/g;)Lzh/m;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    new-instance v1, LJ4/n1;

    .line 157
    .line 158
    invoke-direct {v1, p1}, LJ4/n1;-><init>(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->getErrorHandler()LDh/e;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {v0, v1, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->createItemInfo()LM6/d;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    new-instance v3, LN6/f;

    .line 174
    .line 175
    invoke-direct {v3, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 176
    .line 177
    .line 178
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 179
    .line 180
    invoke-virtual {v0, v2, v3}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    new-instance v1, LJ4/m1;

    .line 185
    .line 186
    const/4 v2, 0x4

    .line 187
    invoke-direct {v1, p1, v2}, LJ4/m1;-><init>(Ljava/lang/Object;I)V

    .line 188
    .line 189
    .line 190
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->getErrorHandler()LDh/e;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-virtual {v0, v1, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 195
    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_5
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->createItemInfo()LM6/d;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    new-instance v3, LN6/f;

    .line 203
    .line 204
    invoke-direct {v3, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 205
    .line 206
    .line 207
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 208
    .line 209
    invoke-virtual {v0, v2, v3}, Lcom/apple/android/medialibrary/library/a;->d(LM6/d;LN6/g;)Lzh/m;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    new-instance v1, LD9/k;

    .line 214
    .line 215
    const/4 v2, 0x4

    .line 216
    invoke-direct {v1, p1, v2}, LD9/k;-><init>(Ljava/lang/Object;I)V

    .line 217
    .line 218
    .line 219
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->getErrorHandler()LDh/e;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    invoke-virtual {v0, v1, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 224
    .line 225
    .line 226
    :goto_2
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    invoke-virtual {p1, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-nez v0, :cond_6

    .line 235
    .line 236
    const/4 v0, 0x0

    .line 237
    invoke-virtual {p1, v0, p0, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 238
    .line 239
    .line 240
    :cond_6
    return-void
.end method

.method public static populateAlbumContainerIds(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerCloudAlbumId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 8
    .line 9
    .line 10
    :cond_0
    if-eqz p2, :cond_1

    .line 11
    .line 12
    :try_start_0
    invoke-static {p2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    const-wide/16 v0, 0x0

    .line 17
    .line 18
    cmp-long v0, p1, v0

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catch_0
    move-exception p0

    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public static populatePlayActivityForContainer(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 8

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Lcom/apple/android/music/playback/model/LibraryMediaItem;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getCloudId()J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    invoke-virtual {p1, v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->shouldReportPlayActivity()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x2

    .line 20
    const/4 v3, 0x1

    .line 21
    if-eq v1, v3, :cond_0

    .line 22
    .line 23
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ne v1, v2, :cond_2

    .line 28
    .line 29
    :cond_0
    iget v1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    .line 30
    .line 31
    if-eq v1, v3, :cond_1

    .line 32
    .line 33
    if-ne v1, v2, :cond_2

    .line 34
    .line 35
    :cond_1
    move v0, v3

    .line 36
    :cond_2
    iget v1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    .line 37
    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 47
    .line 48
    .line 49
    if-nez v0, :cond_3

    .line 50
    .line 51
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    const/16 v1, 0x9

    .line 55
    .line 56
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 57
    .line 58
    .line 59
    :cond_3
    if-nez v0, :cond_4

    .line 60
    .line 61
    return-object p1

    .line 62
    :cond_4
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const-wide/16 v1, 0x0

    .line 67
    .line 68
    :try_start_0
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 69
    .line 70
    .line 71
    move-result-wide v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    goto :goto_0

    .line 73
    :catch_0
    move-exception v3

    .line 74
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-wide v3, v1

    .line 78
    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-nez v5, :cond_5

    .line 83
    .line 84
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 85
    .line 86
    .line 87
    :cond_5
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getReportingAdamId()J

    .line 88
    .line 89
    .line 90
    move-result-wide v5

    .line 91
    cmp-long v7, v5, v1

    .line 92
    .line 93
    if-eqz v7, :cond_6

    .line 94
    .line 95
    invoke-virtual {p1, v5, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->reportingAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 96
    .line 97
    .line 98
    :cond_6
    move-object v5, p0

    .line 99
    check-cast v5, Lcom/apple/android/music/playback/model/LibraryMediaItem;

    .line 100
    .line 101
    invoke-virtual {v5}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->inLibrary()Z

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-nez v6, :cond_7

    .line 106
    .line 107
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_7

    .line 112
    .line 113
    if-nez v7, :cond_7

    .line 114
    .line 115
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->reportingAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 116
    .line 117
    .line 118
    :cond_7
    iget v0, p2, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->contentType:I

    .line 119
    .line 120
    const/4 v3, 0x3

    .line 121
    if-eq v0, v3, :cond_b

    .line 122
    .line 123
    const/4 v3, 0x4

    .line 124
    if-eq v0, v3, :cond_8

    .line 125
    .line 126
    const/4 p0, 0x5

    .line 127
    if-eq v0, p0, :cond_b

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_8
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getReportingAdamId()J

    .line 131
    .line 132
    .line 133
    iget-object p0, p2, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->playlistGlobalId:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistGlobalId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 136
    .line 137
    .line 138
    iget-object p0, p2, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->cloudPlaylistId:Ljava/lang/String;

    .line 139
    .line 140
    if-eqz p0, :cond_9

    .line 141
    .line 142
    :try_start_1
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 143
    .line 144
    .line 145
    move-result-wide v1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 146
    goto :goto_1

    .line 147
    :catch_1
    move-exception p0

    .line 148
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    :goto_1
    invoke-virtual {p1, v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 152
    .line 153
    .line 154
    :cond_9
    iget-object p0, p2, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 155
    .line 156
    if-eqz p0, :cond_a

    .line 157
    .line 158
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->cloudLibraryUniversalId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 159
    .line 160
    .line 161
    :cond_a
    iget-object p0, p2, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->playlistVersionHash:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 164
    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_b
    iget-object p0, p2, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->cloudAlbumId:Ljava/lang/String;

    .line 168
    .line 169
    iget-object p2, p2, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->containerStoreId:Ljava/lang/String;

    .line 170
    .line 171
    invoke-static {p1, p0, p2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->populateAlbumContainerIds(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :goto_2
    invoke-static {v5}, Lcom/apple/android/music/playback/queue/UtilsKt;->collectDebugInformation(Lcom/apple/android/music/playback/model/LibraryMediaItem;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->debugInformation(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 179
    .line 180
    .line 181
    return-object p1
.end method

.method public static updateContainerPlayCountIfNeeded(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;IJ)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_1

    .line 3
    .line 4
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-ne p0, p1, :cond_1

    .line 8
    .line 9
    const-wide/16 p0, 0x0

    .line 10
    .line 11
    cmp-long p0, p2, p0

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 16
    .line 17
    sget-object p1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 18
    .line 19
    new-instance v0, LM6/d;

    .line 20
    .line 21
    invoke-direct {v0, p0, p1, p2, p3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->z()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 39
    .line 40
    new-instance p2, LI6/S;

    .line 41
    .line 42
    iget-object p3, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 43
    .line 44
    iget-object p3, p3, LE5/b;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 47
    .line 48
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    const-string v1, "S"

    .line 53
    .line 54
    invoke-direct {p2, p3, v1, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p2, LI6/S;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 58
    .line 59
    iput-object v0, p2, LI6/S;->g:LM6/d;

    .line 60
    .line 61
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 62
    .line 63
    sget-object p3, LWh/a;->a:LOh/o;

    .line 64
    .line 65
    new-instance p3, LOh/d;

    .line 66
    .line 67
    invoke-direct {p3, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, p3}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    new-instance p3, LG6/i;

    .line 75
    .line 76
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 77
    .line 78
    invoke-direct {p3, p2, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 79
    .line 80
    .line 81
    new-instance v0, LMh/f;

    .line 82
    .line 83
    invoke-direct {v0, p1, p3}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 84
    .line 85
    .line 86
    new-instance p1, LG6/h;

    .line 87
    .line 88
    invoke-direct {p1, p2, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 89
    .line 90
    .line 91
    new-instance p3, LMh/d;

    .line 92
    .line 93
    invoke-direct {p3, v0, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 94
    .line 95
    .line 96
    new-instance p1, LG6/j;

    .line 97
    .line 98
    invoke-direct {p1, p2, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 99
    .line 100
    .line 101
    new-instance p0, LMh/g;

    .line 102
    .line 103
    invoke-direct {p0, p3, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_0
    new-instance p1, LA6/b;

    .line 108
    .line 109
    new-instance p2, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string p3, "incrementItemPlayCount error, state = "

    .line 112
    .line 113
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 117
    .line 118
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    :goto_0
    new-instance p1, LF9/c;

    .line 133
    .line 134
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 135
    .line 136
    .line 137
    new-instance p2, Lcom/apple/android/music/common/D0;

    .line 138
    .line 139
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    invoke-virtual {p0, p1, p2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 147
    .line 148
    .line 149
    :cond_1
    return-void
.end method


# virtual methods
.method public getContainerArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->containerArtworkToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerCloudLibraryUniversalId()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x5

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 18
    .line 19
    return-object p0
.end method

.method public getContainerPersistentId()J
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x5

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    return-wide v0

    .line 15
    :cond_0
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 16
    .line 17
    return-wide v0
.end method

.method public getContainerStoreId()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x5

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemStoreId:Ljava/lang/String;

    .line 15
    .line 16
    return-object p0
.end method

.method public getContainerType()I
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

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
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x2

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public getInsertionNotificationMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 2
    .line 3
    return p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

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
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->getItemPosition(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-ltz p1, :cond_3

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-lt p1, v2, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {v0, p1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    instance-of v0, p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    new-instance v0, Lcom/apple/android/music/playback/model/LibraryMediaItem;

    .line 29
    .line 30
    check-cast p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 31
    .line 32
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;-><init>(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->enrichMediaItemWithCatalogMetadata(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/playback/model/LibraryMediaItem;)V

    .line 38
    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_2
    return-object v1

    .line 42
    :cond_3
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 43
    .line 44
    .line 45
    return-object v1
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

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

.method public handleQueryResults(Lcom/apple/android/medialibrary/results/l;I)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->handleQueryResults(Lcom/apple/android/medialibrary/results/l;IILcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;)V

    return-void
.end method

.method public handleQueryResults(Lcom/apple/android/medialibrary/results/l;IILcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;)V
    .locals 1

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result v0

    if-lez v0, :cond_0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    const/4 p1, 0x0

    invoke-virtual {p0, p2, p3, p1, p4}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object p0

    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    return-void

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    new-instance p1, Ljava/io/IOException;

    new-instance p2, Ljava/lang/IllegalStateException;

    const-string p3, "Media library Error invalid queryResults"

    invoke-direct {p2, p3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    const/4 p2, 0x2

    invoke-virtual {p0, p2, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p0

    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    return-void
.end method

.method public isCollaborative()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isCollaborative:Z

    .line 7
    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public isDynamic()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isEditable()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isDynamic()Z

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
    new-instance v0, LC2/f;

    .line 32
    .line 33
    invoke-direct {v0, p0}, LC2/f;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v0}, Lzh/i;->f(LDh/h;)LKh/j;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v1, LF9/e;

    .line 41
    .line 42
    const/4 v2, 0x3

    .line 43
    invoke-direct {v1, v2}, LF9/e;-><init>(I)V

    .line 44
    .line 45
    .line 46
    new-instance v2, LKh/e;

    .line 47
    .line 48
    invoke-direct {v2, v0, v1}, LKh/e;-><init>(Lzh/i;LDh/e;)V

    .line 49
    .line 50
    .line 51
    new-instance v0, LC2/h;

    .line 52
    .line 53
    invoke-direct {v0, p0}, LC2/h;-><init>(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    sget-object v1, LFh/a;->e:LFh/a$j;

    .line 57
    .line 58
    invoke-virtual {v2, v0, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->entityChangesDisposable:LAh/b;

    .line 63
    .line 64
    return-void
.end method

.method public onEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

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
    new-instance v1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$UpdateItemMetadataTask;

    .line 9
    .line 10
    iget-wide v2, p1, LE9/b;->b:J

    .line 11
    .line 12
    invoke-direct {v1, p0, v2, v3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$UpdateItemMetadataTask;-><init>(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;J)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
    .locals 10

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    if-eqz p2, :cond_2

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->containerPlayCountReported:Z

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 15
    .line 16
    iget-wide v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 17
    .line 18
    invoke-static {p1, v0, v1, v2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->updateContainerPlayCountIfNeeded(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;IJ)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isCollaborative()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->isCollaborative(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 30
    .line 31
    .line 32
    :cond_1
    new-instance v1, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v5, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 41
    .line 42
    iget-boolean v6, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    iget v8, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 49
    .line 50
    iget-object v9, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 51
    .line 52
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p2, p1, v1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->populatePlayActivityForContainer(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 56
    .line 57
    .line 58
    :cond_2
    const/4 p1, 0x1

    .line 59
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->containerPlayCountReported:Z

    .line 60
    .line 61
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
    invoke-interface {p1}, Ljava/io/DataInput;->readLong()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/String;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemStoreId:Ljava/lang/String;

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryOnlyLibraryItems:Z

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterByContentType:I

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/io/DataInput;->readLong()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterById:J

    .line 47
    .line 48
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Ljava/lang/String;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 55
    .line 56
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Ljava/lang/String;

    .line 61
    .line 62
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 63
    .line 64
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Ljava/lang/String;

    .line 69
    .line 70
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Ljava/lang/String;

    .line 77
    .line 78
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 79
    .line 80
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 85
    .line 86
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->preUpdatedIndex:I

    .line 91
    .line 92
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->postUpdatedIndex:I

    .line 97
    .line 98
    invoke-interface {p1}, Ljava/io/DataInput;->readLong()J

    .line 99
    .line 100
    .line 101
    move-result-wide v0

    .line 102
    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->currentPlaylistItemPersistentId:J

    .line 103
    .line 104
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 109
    .line 110
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 115
    .line 116
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 117
    .line 118
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isCollaborative:Z

    .line 123
    .line 124
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Ljava/lang/String;

    .line 129
    .line 130
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->containerArtworkToken:Ljava/lang/String;

    .line 131
    .line 132
    return-void
.end method

.method public release(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->release(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->entityChangesDisposable:LAh/b;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryResults:Lcom/apple/android/medialibrary/results/l;

    .line 22
    .line 23
    :cond_1
    const-class p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;

    .line 24
    .line 25
    monitor-enter p1

    .line 26
    :try_start_0
    sget-object v0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->parcelItemStore:Ljava/util/HashMap;

    .line 27
    .line 28
    iget v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 29
    .line 30
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 41
    .line 42
    .line 43
    iget v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 44
    .line 45
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p0

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {p1, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    return-void

    .line 70
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    throw p0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemStoreId:Ljava/lang/String;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 10
    .line 11
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget v3, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 16
    .line 17
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 22
    .line 23
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    filled-new-array {v0, v1, v2, v3, p0}, [Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string v0, "LibraryItemPlaybackQueueItemProvider{itemPersistentId = %d, itemStoreId = %s, itemContentType = %d, startItemIndex = %d, filterOffline = %b}"

    .line 32
    .line 33
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public waitForQueryResults()V
    .locals 2

    .line 1
    new-instance v0, LI3/W;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, p0, v1}, LI3/W;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->performQuery(LDh/e;)V

    .line 8
    .line 9
    .line 10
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
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 5
    .line 6
    invoke-interface {p1, v0, v1}, Ljava/io/DataOutput;->writeLong(J)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemStoreId:Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 15
    .line 16
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 17
    .line 18
    .line 19
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryOnlyLibraryItems:Z

    .line 20
    .line 21
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 22
    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 25
    .line 26
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 27
    .line 28
    .line 29
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterByContentType:I

    .line 30
    .line 31
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 32
    .line 33
    .line 34
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterById:J

    .line 35
    .line 36
    invoke-interface {p1, v0, v1}, Ljava/io/DataOutput;->writeLong(J)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 40
    .line 41
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 45
    .line 46
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 50
    .line 51
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 55
    .line 56
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 60
    .line 61
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 62
    .line 63
    .line 64
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->preUpdatedIndex:I

    .line 65
    .line 66
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 67
    .line 68
    .line 69
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->postUpdatedIndex:I

    .line 70
    .line 71
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 72
    .line 73
    .line 74
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->currentPlaylistItemPersistentId:J

    .line 75
    .line 76
    invoke-interface {p1, v0, v1}, Ljava/io/DataOutput;->writeLong(J)V

    .line 77
    .line 78
    .line 79
    iget v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 80
    .line 81
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 85
    .line 86
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isCollaborative:Z

    .line 90
    .line 91
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 92
    .line 93
    .line 94
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->containerArtworkToken:Ljava/lang/String;

    .line 95
    .line 96
    invoke-interface {p1, p0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemPersistentId:J

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemStoreId:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->itemContentType:I

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 17
    .line 18
    .line 19
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->queryOnlyLibraryItems:Z

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 22
    .line 23
    .line 24
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterOfflineContent:Z

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 27
    .line 28
    .line 29
    iget p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterByContentType:I

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 32
    .line 33
    .line 34
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->filterById:J

    .line 35
    .line 36
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 37
    .line 38
    .line 39
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 60
    .line 61
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 62
    .line 63
    .line 64
    iget p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->preUpdatedIndex:I

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 67
    .line 68
    .line 69
    iget p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->postUpdatedIndex:I

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 72
    .line 73
    .line 74
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->currentPlaylistItemPersistentId:J

    .line 75
    .line 76
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 77
    .line 78
    .line 79
    iget p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 82
    .line 83
    .line 84
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->isCollaborative:Z

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 87
    .line 88
    .line 89
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->containerArtworkToken:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-class p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;

    .line 95
    .line 96
    monitor-enter p1

    .line 97
    :try_start_0
    sget-object p2, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->parcelItemStore:Ljava/util/HashMap;

    .line 98
    .line 99
    iget v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 100
    .line 101
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 106
    .line 107
    invoke-virtual {p2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->getParcelItemStoreSize()I

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2}, Ljava/util/HashMap;->size()I

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :catchall_0
    move-exception p0

    .line 119
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 120
    throw p0
.end method
