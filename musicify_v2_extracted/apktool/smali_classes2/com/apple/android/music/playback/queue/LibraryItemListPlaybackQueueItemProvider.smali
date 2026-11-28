.class public final Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;
.super Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;",
            ">;"
        }
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "LibraryItemPlaybackQue"

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private cloudAlbumId:Ljava/lang/String;

.field private cloudLibraryUniversalId:Ljava/lang/String;

.field private cloudPlaylistId:Ljava/lang/String;

.field private containerPersistentId:J

.field containerPlayCountReported:Z

.field private containerStoreId:Ljava/lang/String;

.field private coroutineScopeHolder:Ldc/a;

.field private favoriteListenerJob:LNj/r0;

.field private isCollaborative:Z

.field private isSmartPlaylist:Z

.field private volatile items:Ljava/util/Vector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Vector<",
            "Lcom/apple/android/music/playback/model/LibraryMediaItem;",
            ">;"
        }
    .end annotation
.end field

.field private mediaContainerType:I

.field private playlistGlobalId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 3

    .line 42
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    .line 43
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 44
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->mediaContainerType:I

    .line 45
    new-instance v0, Ljava/util/Vector;

    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 46
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    sget-object v1, Lcom/apple/android/music/playback/model/LibraryMediaItem;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->readTypedList(Ljava/util/List;Landroid/os/Parcelable$Creator;)V

    .line 47
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 48
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 49
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 50
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 51
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 52
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 53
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
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 54
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result p1

    if-ne p1, v2, :cond_1

    move v1, v2

    :cond_1
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isCollaborative:Z

    .line 55
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    invoke-virtual {p0}, Ljava/util/Vector;->size()I

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)V
    .locals 4

    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>()V

    .line 6
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 7
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->d(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->mediaContainerType:I

    .line 8
    iget v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 9
    iget v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->shuffleMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 10
    iget v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 11
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 12
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->recommendationId:Ljava/lang/String;

    .line 13
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->b(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 14
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->a(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 15
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->c(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->containerTitle:Ljava/lang/String;

    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPlayCountReported:Z

    .line 17
    new-instance v1, Ljava/util/Vector;

    invoke-direct {v1}, Ljava/util/Vector;-><init>()V

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 18
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->e(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    :goto_0
    if-ge v0, v1, :cond_0

    .line 19
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->e(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/playback/model/LibraryMediaItem;

    invoke-virtual {v2, v3}, Ljava/util/Vector;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz v0, :cond_6

    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 22
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    goto :goto_1

    :cond_1
    const-wide/16 v1, 0x0

    :goto_1
    iput-wide v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 24
    iget-object p1, p1, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 25
    instance-of p1, v0, Lcom/apple/android/music/mediaapi/models/Album;

    if-eqz p1, :cond_2

    .line 26
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Album;

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    goto :goto_2

    .line 27
    :cond_2
    instance-of p1, v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    if-eqz p1, :cond_6

    .line 28
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 30
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic()Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 31
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getGlobalId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 32
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getUniversalCloudId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isCollaborative:Z

    .line 36
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_6

    .line 37
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCloudVersionHash()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCloudVersionHash()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_6

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCloudVersionHash()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 39
    :cond_6
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 40
    invoke-virtual {p1}, Ljava/util/Vector;->size()I

    .line 41
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    invoke-virtual {p0}, Ljava/util/Vector;->size()I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;Lcom/apple/android/music/common/v0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->lambda$listenForEntityChangeNotifications$0(Lcom/apple/android/music/common/v0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private lambda$listenForEntityChangeNotifications$0(Lcom/apple/android/music/common/v0;)Lkotlin/Unit;
    .locals 2

    .line 1
    iget v0, p1, Lcom/apple/android/music/common/v0;->b:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object p1, p1, Lcom/apple/android/music/common/v0;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 40
    .line 41
    const/4 v0, 0x4

    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 48
    .line 49
    .line 50
    :cond_0
    const/4 p0, 0x0

    .line 51
    return-object p0
.end method


# virtual methods
.method public getCloudAlbumId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerCloudLibraryUniversalId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContainerStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->mediaContainerType:I

    .line 2
    .line 3
    return p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    if-ltz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ge p1, v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/util/Vector;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/apple/android/music/playback/model/PlayerMediaItem;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    return-object p1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_2

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    :try_start_2
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 31
    .line 32
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 36
    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/util/Vector;->size()I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :goto_0
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    :goto_1
    monitor-exit p0

    .line 50
    const/4 p0, 0x0

    .line 51
    return-object p0

    .line 52
    :goto_2
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 53
    throw p1
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    :try_start_1
    monitor-exit p0

    .line 13
    return v0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    :cond_0
    monitor-exit p0

    .line 21
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw v0
.end method

.method public isCollaborative()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isCollaborative:Z

    .line 2
    .line 3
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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->favoriteListenerJob:LNj/r0;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 12
    .line 13
    .line 14
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 15
    .line 16
    iget-object v0, v0, Ldc/a;->a:LUj/d;

    .line 17
    .line 18
    new-instance v1, LVb/A0;

    .line 19
    .line 20
    const/4 v2, 0x3

    .line 21
    invoke-direct {v1, p0, v2}, LVb/A0;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/apple/android/music/common/activity/H$a;->a(LNj/G;Loi/l;)LNj/J0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->favoriteListenerJob:LNj/r0;

    .line 29
    .line 30
    return-void
.end method

.method public populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
    .locals 12

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    const/4 v0, 0x1

    .line 9
    if-eqz p2, :cond_4

    .line 10
    .line 11
    iget v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->mediaContainerType:I

    .line 12
    .line 13
    sget v2, Lcom/apple/android/music/common/u0;->a:I

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    if-eq v1, v0, :cond_0

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    const/4 v4, 0x4

    .line 20
    if-eq v1, v3, :cond_2

    .line 21
    .line 22
    if-eq v1, v2, :cond_1

    .line 23
    .line 24
    const/4 v2, 0x6

    .line 25
    if-eq v1, v4, :cond_0

    .line 26
    .line 27
    if-eq v1, v2, :cond_1

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    :cond_0
    :goto_0
    move v10, v2

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/16 v2, 0x9

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    move v10, v4

    .line 36
    :goto_1
    iget-boolean v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPlayCountReported:Z

    .line 37
    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    iget-wide v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 41
    .line 42
    invoke-static {p1, v10, v1, v2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->updateContainerPlayCountIfNeeded(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;IJ)V

    .line 43
    .line 44
    .line 45
    :cond_3
    new-instance v3, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;

    .line 46
    .line 47
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v5, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v7, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 54
    .line 55
    iget-boolean v8, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    iget-object v11, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 62
    .line 63
    invoke-direct/range {v3 .. v11}, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p2, p1, v3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->populatePlayActivityForContainer(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 67
    .line 68
    .line 69
    check-cast p2, Lcom/apple/android/music/playback/model/LibraryMediaItem;

    .line 70
    .line 71
    invoke-static {p2}, Lcom/apple/android/music/playback/queue/UtilsKt;->collectDebugInformation(Lcom/apple/android/music/playback/model/LibraryMediaItem;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->debugInformation(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 76
    .line 77
    .line 78
    iget p2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    .line 79
    .line 80
    if-nez p2, :cond_4

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isCollaborative()Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->isCollaborative(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 87
    .line 88
    .line 89
    :cond_4
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPlayCountReported:Z

    .line 90
    .line 91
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
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/Vector;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    move v0, v1

    .line 18
    :goto_1
    if-eqz v0, :cond_2

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    new-instance v0, Ldc/a;

    .line 28
    .line 29
    invoke-direct {v0}, Ldc/a;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->listenForEntityChangeNotifications()V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 40
    .line 41
    .line 42
    return-void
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
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->mediaContainerType:I

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/util/Vector;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/String;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/io/DataInput;->readLong()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/String;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/lang/String;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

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
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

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
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 63
    .line 64
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 69
    .line 70
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isCollaborative:Z

    .line 75
    .line 76
    return-void
.end method

.method public release(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->release(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Ldc/a;->a:LUj/d;

    .line 9
    .line 10
    const-string p1, "Provider released"

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p0, p1, v0}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "LibraryItemListPlaybackQueueItemProvider, mediaContainerType = "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->mediaContainerType:I

    .line 9
    .line 10
    const-string v1, "}"

    .line 11
    .line 12
    invoke-static {p0, v1, v0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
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
    iget v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->mediaContainerType:I

    .line 5
    .line 6
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 20
    .line 21
    invoke-interface {p1, v0, v1}, Ljava/io/DataOutput;->writeLong(J)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 40
    .line 41
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 45
    .line 46
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 47
    .line 48
    .line 49
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isCollaborative:Z

    .line 50
    .line 51
    invoke-interface {p1, p0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    iget p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->mediaContainerType:I

    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 20
    .line 21
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudAlbumId:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudPlaylistId:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->playlistGlobalId:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isSmartPlaylist:Z

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 47
    .line 48
    .line 49
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->isCollaborative:Z

    .line 50
    .line 51
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeByte(B)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
