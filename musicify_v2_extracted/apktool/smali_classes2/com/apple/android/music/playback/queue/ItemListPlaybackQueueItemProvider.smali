.class public final Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;
.super Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;,
        Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;,
        Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$UpdateDatabaseTask;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;",
            ">;"
        }
    .end annotation
.end field

.field private static final MAX_NUM_OF_ITEMS:I = 0x64

.field private static final TAG:Ljava/lang/String; = "ItemListPlaybackQueue"

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private containerCloudLibraryUniversalId:Ljava/lang/String;

.field private containerPersistentId:J

.field private containerStoreId:Ljava/lang/String;

.field private containerType:I

.field private coroutineScopeHolder:Ldc/a;

.field editorialVideos:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private volatile itemCursor:Landroid/database/Cursor;

.field private items:Ljava/util/Vector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Vector<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation
.end field

.field private final partialItemsControl:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

.field staticId:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>()V

    .line 4
    new-instance v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;-><init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->partialItemsControl:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 3

    .line 30
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    .line 31
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerType:I

    .line 32
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 33
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 34
    new-instance v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;-><init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;Z)V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->partialItemsControl:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    .line 35
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 36
    new-instance v0, Ljava/util/Vector;

    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 37
    sget-object v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->readTypedList(Ljava/util/List;Landroid/os/Parcelable$Creator;)V

    .line 38
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 39
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->editorialVideos:Ljava/util/Map;

    .line 40
    const-class v1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->readMap(Ljava/util/Map;Ljava/lang/ClassLoader;)V

    .line 41
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerCloudLibraryUniversalId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)V
    .locals 5

    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>()V

    .line 6
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->d(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerType:I

    .line 7
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->b(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 8
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->a(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 9
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->c(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->containerTitle:Ljava/lang/String;

    .line 10
    iget v0, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 11
    iget v0, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->shuffleMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 12
    iget v0, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 13
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 14
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->recommendationId:Ljava/lang/String;

    .line 15
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 16
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->editorialVideos:Ljava/util/Map;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->editorialVideos:Ljava/util/Map;

    .line 17
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->cloudId:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 18
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->cloudId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerCloudLibraryUniversalId:Ljava/lang/String;

    .line 19
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    invoke-static {p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->f(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)Z

    move-result v1

    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;-><init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;Z)V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->partialItemsControl:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    .line 20
    new-instance v0, Ljava/util/Vector;

    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 21
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->g(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    .line 22
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->g(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/model/PlaybackItem;

    invoke-static {v2}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->fromPlaybackItem(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    move-result-object v2

    .line 23
    iget v3, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerType:I

    const/4 v4, 0x1

    if-ne v3, v4, :cond_2

    invoke-virtual {v2}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getEditorialVideos()Ljava/util/Map;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v2}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getEditorialVideos()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_2

    .line 24
    :cond_1
    iget-object v3, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->editorialVideos:Ljava/util/Map;

    invoke-static {v2, v3}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->applyEditorialVideo(Lcom/apple/android/music/playback/model/StoreMediaItem;Ljava/util/Map;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 25
    :cond_2
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    invoke-virtual {v3, v2}, Ljava/util/Vector;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 26
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->e(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 27
    iget-boolean v0, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 28
    iget p1, p1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->staticId:I

    iput p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->staticId:I

    .line 29
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    invoke-virtual {p0}, Ljava/util/Vector;->size()I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;Lcom/apple/android/music/common/v0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->lambda$listenForEntityChangeNotifications$0(Lcom/apple/android/music/common/v0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)Ldc/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 2
    .line 3
    return-object p0
.end method

.method private lambda$listenForEntityChangeNotifications$0(Lcom/apple/android/music/common/v0;)Lkotlin/Unit;
    .locals 4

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
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object p1, p1, Lcom/apple/android/music/common/v0;->a:Ljava/lang/String;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 50
    .line 51
    .line 52
    move-result-wide v2

    .line 53
    invoke-static {v2, v3}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 58
    .line 59
    const/4 v0, 0x4

    .line 60
    const/4 v2, 0x0

    .line 61
    invoke-virtual {p0, v0, p1, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 66
    .line 67
    .line 68
    return-object v1

    .line 69
    :cond_1
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    if-nez p0, :cond_2

    .line 78
    .line 79
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    new-instance v0, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    const-string v2, "ItemListPlaybackQueue listenForEntityChangeNotifications(): no ID for currentItem during favorite event of "

    .line 90
    .line 91
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string p0, " item "

    .line 98
    .line 99
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    new-instance p1, Ljava/lang/Exception;

    .line 110
    .line 111
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-eqz p0, :cond_2

    .line 122
    .line 123
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 128
    .line 129
    .line 130
    :cond_2
    :goto_0
    return-object v1
.end method


# virtual methods
.method public getContainerCloudLibraryUniversalId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerCloudLibraryUniversalId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContainerStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerType:I

    .line 2
    .line 3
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
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    if-ltz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 9
    .line 10
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ge p1, v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/apple/android/music/playback/model/StoreMediaItemMapper;->fromCursor(Landroid/database/Cursor;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 24
    .line 25
    .line 26
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    return-object p1

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_3

    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    :try_start_2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    if-ltz p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-ge p1, v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/util/Vector;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lcom/apple/android/music/playback/model/PlayerMediaItem;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 52
    .line 53
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 54
    return-object p1

    .line 55
    :cond_1
    :try_start_4
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 56
    .line 57
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 61
    .line 62
    if-nez p1, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 66
    .line 67
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 68
    .line 69
    .line 70
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 71
    .line 72
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 76
    .line 77
    if-nez p1, :cond_3

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    invoke-virtual {p1}, Ljava/util/Vector;->size()I
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :goto_1
    :try_start_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    :goto_2
    monitor-exit p0

    .line 88
    const/4 p0, 0x0

    .line 89
    return-object p0

    .line 90
    :goto_3
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 91
    throw p1
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 7
    .line 8
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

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
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    return v0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_1

    .line 16
    :catch_0
    move-exception v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    :try_start_2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 26
    :try_start_3
    monitor-exit p0

    .line 27
    return v0

    .line 28
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    :cond_1
    monitor-exit p0

    .line 32
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :goto_1
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 35
    throw v0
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

.method public isPartial()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->partialItemsControl:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->isPartial()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public listenForEntityChangeNotifications()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Lb9/m;

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-direct {v1, p0, v2}, Lb9/m;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    iget-object p0, v0, Ldc/a;->a:LUj/d;

    .line 13
    .line 14
    invoke-static {p0, v1}, Lcom/apple/android/music/common/activity/H$a;->a(LNj/G;Loi/l;)LNj/J0;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    if-eqz p2, :cond_3

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x2

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->getContainerType()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eq v2, v1, :cond_0

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->getContainerType()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    const/4 v3, 0x5

    .line 42
    if-ne v2, v3, :cond_1

    .line 43
    .line 44
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumSubscriptionStoreId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->getContainerType()I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-ne p0, v1, :cond_2

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistGlobalId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 65
    .line 66
    .line 67
    :cond_2
    :goto_0
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    if-eqz p0, :cond_3

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-nez p2, :cond_3

    .line 78
    .line 79
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 80
    .line 81
    .line 82
    move-result-wide v0

    .line 83
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 84
    .line 85
    .line 86
    :cond_3
    return-void
.end method

.method public prepareInternal()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/Vector;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v1, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    move v1, v3

    .line 24
    :goto_1
    monitor-enter p0

    .line 25
    :try_start_0
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->queryItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Landroid/database/Cursor;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 36
    .line 37
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move v0, v2

    .line 45
    goto :goto_3

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    goto :goto_4

    .line 48
    :cond_3
    :goto_2
    move v0, v3

    .line 49
    :goto_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    if-eqz v1, :cond_4

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 55
    .line 56
    const/4 v0, 0x2

    .line 57
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_4
    if-eqz v0, :cond_6

    .line 62
    .line 63
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 64
    .line 65
    if-eqz v0, :cond_5

    .line 66
    .line 67
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 68
    .line 69
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 70
    .line 71
    .line 72
    const/4 v0, 0x0

    .line 73
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 74
    .line 75
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 76
    .line 77
    new-instance v1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$UpdateDatabaseTask;

    .line 78
    .line 79
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$UpdateDatabaseTask;-><init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 83
    .line 84
    .line 85
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 86
    .line 87
    invoke-virtual {v0, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->partialItemsControl:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    .line 91
    .line 92
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->retrieveAll()V

    .line 93
    .line 94
    .line 95
    new-instance v0, Ldc/a;

    .line 96
    .line 97
    invoke-direct {v0}, Ldc/a;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->listenForEntityChangeNotifications()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :goto_4
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    throw v0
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
    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerType:I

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
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/io/DataInput;->readLong()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->partialItemsControl:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->setIsPartial(Z)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Ljava/util/Map;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->editorialVideos:Ljava/util/Map;

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Ljava/lang/String;

    .line 52
    .line 53
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerCloudLibraryUniversalId:Ljava/lang/String;

    .line 54
    .line 55
    return-void
.end method

.method public release(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->release(Z)V

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 10
    .line 11
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;

    .line 28
    .line 29
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->deleteItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->partialItemsControl:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->release()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1
.end method

.method public setId(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->staticId:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->setId(I)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->setId(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setItems(Lcom/apple/android/music/model/Playlist;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getChildrenIds()Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/model/Playlist;->getChildren()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    new-instance v2, Ljava/util/Vector;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/util/Vector;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v2, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    :goto_0
    if-ge v2, v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Ljava/lang/String;

    .line 29
    .line 30
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    instance-of v4, v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 37
    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    instance-of v4, v3, Lcom/apple/android/music/model/Work;

    .line 41
    .line 42
    if-nez v4, :cond_0

    .line 43
    .line 44
    check-cast v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 45
    .line 46
    invoke-static {v3}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->fromPlaybackItem(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->editorialVideos:Ljava/util/Map;

    .line 51
    .line 52
    invoke-static {v3, v4}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->applyEditorialVideo(Lcom/apple/android/music/playback/model/StoreMediaItem;Ljava/util/Map;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 53
    .line 54
    .line 55
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 56
    .line 57
    invoke-virtual {v4, v3}, Ljava/util/Vector;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    goto :goto_2

    .line 63
    :cond_0
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    monitor-exit p0

    .line 67
    return-void

    .line 68
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ItemListPlaybackQueueItemProvider{containerPersistentId = "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-wide v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", containerStoreId = "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", containerType = "

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerType:I

    .line 29
    .line 30
    const-string v1, "}"

    .line 31
    .line 32
    invoke-static {p0, v1, v0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public updateDatabase()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/Vector;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 14
    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->deleteItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 27
    .line 28
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->insertItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/util/List;)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-lez v1, :cond_1

    .line 33
    .line 34
    monitor-enter p0

    .line 35
    :try_start_0
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->queryItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Landroid/database/Cursor;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 42
    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    :goto_0
    monitor-exit p0

    .line 52
    return-void

    .line 53
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    throw v0

    .line 55
    :cond_1
    const/4 v0, -0x1

    .line 56
    if-ne v1, v0, :cond_2

    .line 57
    .line 58
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 64
    .line 65
    const/4 v0, 0x2

    .line 66
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 67
    .line 68
    .line 69
    :cond_2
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
    iget v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerType:I

    .line 5
    .line 6
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 15
    .line 16
    invoke-interface {p1, v0, v1}, Ljava/io/DataOutput;->writeLong(J)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->partialItemsControl:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->isPartial()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 26
    .line 27
    .line 28
    iget v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 29
    .line 30
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->editorialVideos:Ljava/util/Map;

    .line 34
    .line 35
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerCloudLibraryUniversalId:Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {p1, p0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    iget p2, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerType:I

    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerStoreId:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerPersistentId:J

    .line 15
    .line 16
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 17
    .line 18
    .line 19
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->partialItemsControl:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;

    .line 20
    .line 21
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->isPartial()Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 26
    .line 27
    .line 28
    iget p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 31
    .line 32
    .line 33
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->items:Ljava/util/Vector;

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->editorialVideos:Ljava/util/Map;

    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeMap(Ljava/util/Map;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->containerCloudLibraryUniversalId:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
