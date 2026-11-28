.class public final Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;
.super Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;,
        Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$FetchMetaDataTask;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;",
            ">;"
        }
    .end annotation
.end field

.field private static final LOG_TAG:Ljava/lang/String; = "RadioPlaybackQueue"

.field private static final serialVersionUID:J = 0x3L


# instance fields
.field adamIdBlob:[B

.field private favoriteListenerJob:LNj/r0;

.field jingleBlob:[B

.field private station:Lcom/apple/android/music/model/RadioStation;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;-><init>()V

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 0

    .line 15
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    .line 16
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/model/RadioStation;

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;)V
    .locals 3

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;)V

    .line 5
    new-instance v0, Lcom/apple/android/music/model/RadioStation;

    invoke-direct {v0}, Lcom/apple/android/music/model/RadioStation;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    .line 6
    iget v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerType:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    .line 7
    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->title:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->url:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->imageUrl:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationProviderName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/RadioStation;->setStationProviderName(Ljava/lang/String;)V

    .line 12
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseCollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    iget-boolean v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isMediaKindVideo:Z

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/RadioStation;->setIsMediaKindVideo(Z)V

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    iget-boolean p1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isLiveRadio:Z

    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/RadioStation;->setIsLiveRadio(Z)V

    :cond_0
    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;Lcom/apple/android/music/common/v0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->lambda$listenForEntityChangeNotifications$0(Lcom/apple/android/music/common/v0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;Lcom/apple/android/music/playback/model/RadioMediaItem;Lcom/apple/android/music/playback/model/StoreMediaItem;Lkotlin/Unit;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->lambda$fetchStoreMetadata$1(Lcom/apple/android/music/playback/model/RadioMediaItem;Lcom/apple/android/music/playback/model/StoreMediaItem;Lkotlin/Unit;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;Lcom/apple/android/music/playback/model/RadioMediaItem;Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->lambda$fetchStoreMetadata$3(Lcom/apple/android/music/playback/model/RadioMediaItem;Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->lambda$fetchStoreMetadata$2(Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->lambda$fetchStoreMetadata$4(Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private fetchStoreMetadata([B)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    monitor-enter p0

    .line 11
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 12
    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 15
    .line 16
    .line 17
    new-instance v1, LY9/h;

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    invoke-direct {v1, p0, v2, v0}, LY9/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    new-instance p0, LSb/O4;

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    invoke-direct {p0, v0}, LSb/O4;-><init>(I)V

    .line 27
    .line 28
    .line 29
    new-instance v0, LPb/b;

    .line 30
    .line 31
    invoke-direct {v0, v1, p0}, LPb/b;-><init>(Loi/l;Loi/l;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1, v0}, LIb/b;->a([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 35
    .line 36
    .line 37
    :catch_0
    :goto_0
    return-void

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 40
    throw p1
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;[B)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->fetchStoreMetadata([B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$fetchStoreMetadata$1(Lcom/apple/android/music/playback/model/RadioMediaItem;Lcom/apple/android/music/playback/model/StoreMediaItem;Lkotlin/Unit;)Lkotlin/Unit;
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object p3, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    iget-object p3, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 7
    .line 8
    if-ne p3, p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/model/RadioMediaItem;->updateStoreMetadata(Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 16
    .line 17
    const/4 p2, 0x4

    .line 18
    const/4 p3, 0x0

    .line 19
    invoke-virtual {p1, p2, p3, p3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0

    .line 33
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    throw p1
.end method

.method private static synthetic lambda$fetchStoreMetadata$2(Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private lambda$fetchStoreMetadata$3(Lcom/apple/android/music/playback/model/RadioMediaItem;Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;)Lkotlin/Unit;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;->getFirstTrackMetadata(Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object v0, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->INSTANCE:Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->deserializeFromMap(Ljava/util/Map;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    new-instance v1, Lcom/apple/android/music/playback/queue/h;

    .line 27
    .line 28
    invoke-direct {v1, p0, p1, p2}, Lcom/apple/android/music/playback/queue/h;-><init>(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;Lcom/apple/android/music/playback/model/RadioMediaItem;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 29
    .line 30
    .line 31
    new-instance p0, LK/D;

    .line 32
    .line 33
    const/4 p1, 0x4

    .line 34
    invoke-direct {p0, p1}, LK/D;-><init>(I)V

    .line 35
    .line 36
    .line 37
    new-instance p1, LPb/b;

    .line 38
    .line 39
    invoke-direct {p1, v1, p0}, LPb/b;-><init>(Loi/l;Loi/l;)V

    .line 40
    .line 41
    .line 42
    const-string p0, "songs"

    .line 43
    .line 44
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/playback/queue/UtilsKt;->enrichMediaItems(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0
.end method

.method private static synthetic lambda$fetchStoreMetadata$4(Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private lambda$listenForEntityChangeNotifications$0(Lcom/apple/android/music/common/v0;)Lkotlin/Unit;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p0, v1, v3, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 15
    .line 16
    .line 17
    return-object v2

    .line 18
    :cond_0
    iget v0, p1, Lcom/apple/android/music/common/v0;->b:I

    .line 19
    .line 20
    iget-object p1, p1, Lcom/apple/android/music/common/v0;->a:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    invoke-interface {v0, v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    if-eqz v4, :cond_2

    .line 50
    .line 51
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_2

    .line 64
    .line 65
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 66
    .line 67
    .line 68
    move-result-wide v4

    .line 69
    invoke-static {v4, v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 74
    .line 75
    invoke-virtual {p0, v1, p1, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 80
    .line 81
    .line 82
    return-object v2

    .line 83
    :cond_2
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    if-nez p0, :cond_3

    .line 92
    .line 93
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    new-instance v0, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    const-string v1, "RadioPlaybackQueue listenForEntityChangeNotifications(): no ID for currentItem during favorite event of "

    .line 104
    .line 105
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string p0, " item "

    .line 112
    .line 113
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    new-instance p1, Ljava/lang/Exception;

    .line 124
    .line 125
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-eqz p0, :cond_3

    .line 136
    .line 137
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 142
    .line 143
    .line 144
    :cond_3
    :goto_0
    return-object v2
.end method


# virtual methods
.method public canAddToPlaybackQueue(I)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->canAddToPlaybackQueue(I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    return-object p1

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_1

    .line 17
    :catch_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    :try_start_2
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    instance-of v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    move-object v0, p1

    .line 28
    check-cast v0, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/apple/android/music/model/RadioStation;->getStationProviderName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/model/StoreMediaItem;->setStationProviderName(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    .line 38
    .line 39
    :cond_1
    :try_start_3
    monitor-exit p0

    .line 40
    return-object p1

    .line 41
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    monitor-exit p0

    .line 45
    const/4 p0, 0x0

    .line 46
    return-object p0

    .line 47
    :goto_1
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 48
    throw p1
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    return v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_2
    invoke-super {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getItemCount()I

    .line 12
    .line 13
    .line 14
    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 15
    :try_start_3
    monitor-exit p0

    .line 16
    return v0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :goto_0
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 25
    throw v0
.end method

.method public isEditable()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public listenForEntityChangeNotifications()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->favoriteListenerJob:LNj/r0;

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
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 15
    .line 16
    iget-object v0, v0, Ldc/a;->a:LUj/d;

    .line 17
    .line 18
    new-instance v1, LBa/f0;

    .line 19
    .line 20
    const/4 v2, 0x5

    .line 21
    invoke-direct {v1, p0, v2}, LBa/f0;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/apple/android/music/common/activity/H$a;->a(LNj/G;Loi/l;)LNj/J0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->favoriteListenerJob:LNj/r0;

    .line 29
    .line 30
    return-void
.end method

.method public populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 6
    .line 7
    if-eqz p2, :cond_3

    .line 8
    .line 9
    const/4 p2, 0x4

    .line 10
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    const-string v0, "\\D+"

    .line 20
    .line 21
    const-string v1, ""

    .line 22
    .line 23
    invoke-virtual {p2, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    invoke-static {p2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const-wide/16 v0, 0x0

    .line 54
    .line 55
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->trackInfoById:Ljava/util/Map;

    .line 56
    .line 57
    invoke-interface {v2, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_2

    .line 62
    .line 63
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->trackInfoById:Ljava/util/Map;

    .line 64
    .line 65
    invoke-interface {v2, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    check-cast p2, Ljava/util/Map;

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->trackInfo(Ljava/util/Map;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 75
    .line 76
    .line 77
    :cond_3
    monitor-exit p0

    .line 78
    return-void

    .line 79
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    throw p1
.end method

.method public prepareInternal()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;-><init>(Lcom/apple/android/music/model/RadioStation;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 26
    .line 27
    invoke-super {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->prepareInternal()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public readExternal(Ljava/io/ObjectInput;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->readExternal(Ljava/io/ObjectInput;)V

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/apple/android/music/model/RadioStation;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p1
.end method

.method public release(Z)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->release(Z)V

    .line 3
    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    throw p1
.end method

.method public shouldFetchMoreTracks()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    monitor-enter p0

    .line 17
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    monitor-exit p0

    .line 23
    return v0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->shouldFetchMoreTracks(Lcom/apple/android/music/playback/model/PlayerQueueItem;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    monitor-exit p0

    .line 31
    return v0

    .line 32
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "RadioPlaybackQueueItemProvider {id = "

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v0, "}"

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw v0
.end method

.method public updatePlaybackMetadataForIndex(ILjava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 3
    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    if-nez p1, :cond_4

    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/model/RadioMediaItem;->updatePlaybackMetadata(Ljava/util/List;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/playback/player/metadata/MetadataItem;

    .line 29
    .line 30
    const-string v1, "PRIV"

    .line 31
    .line 32
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    const-string v1, "com.apple.radio.adamid"

    .line 43
    .line 44
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->getInfo()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    const/4 v2, 0x0

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->rawValue()[B

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->adamIdBlob:[B

    .line 60
    .line 61
    invoke-static {v1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_0

    .line 66
    .line 67
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Lcom/apple/android/music/playback/model/RadioMediaItem;->updateStoreMetadata(Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 70
    .line 71
    .line 72
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->adamIdBlob:[B

    .line 73
    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    array-length p1, v0

    .line 77
    if-lez p1, :cond_1

    .line 78
    .line 79
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 80
    .line 81
    new-instance p2, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$FetchMetaDataTask;

    .line 82
    .line 83
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$FetchMetaDataTask;-><init>(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;[B)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p1, p2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :catchall_0
    move-exception p1

    .line 91
    goto :goto_3

    .line 92
    :cond_1
    :goto_1
    const/4 p1, 0x1

    .line 93
    goto :goto_2

    .line 94
    :cond_2
    const-string v1, "com.apple.radio.ping.jingle"

    .line 95
    .line 96
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->getInfo()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_0

    .line 105
    .line 106
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->rawValue()[B

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->jingleBlob:[B

    .line 111
    .line 112
    invoke-static {v1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-nez v1, :cond_0

    .line 117
    .line 118
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/model/RadioMediaItem;->updateStoreMetadata(Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 121
    .line 122
    .line 123
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->jingleBlob:[B

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_3
    :goto_2
    if-eqz p1, :cond_4

    .line 127
    .line 128
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 129
    .line 130
    const/4 p2, 0x4

    .line 131
    const/4 v0, 0x0

    .line 132
    invoke-virtual {p1, p2, v0, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 137
    .line 138
    .line 139
    :cond_4
    monitor-exit p0

    .line 140
    return-void

    .line 141
    :goto_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 142
    throw p1
.end method

.method public writeExternal(Ljava/io/ObjectOutput;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->writeExternal(Ljava/io/ObjectOutput;)V

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    .line 6
    .line 7
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw p1
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->station:Lcom/apple/android/music/model/RadioStation;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeSerializable(Ljava/io/Serializable;)V

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw p1
.end method
