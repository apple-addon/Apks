.class public abstract Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;
.super Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/model/GetTracksResponseConstants;
.implements Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;
.implements Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    }
.end annotation


# static fields
.field private static final LOG_TAG:Ljava/lang/String; = "BaseRadioItemProvider"

.field private static final MAX_RETRY_COUNT:I = 0x3

.field private static final MIN_ITEMS_TO_MAINTAIN:I = 0x3

.field private static final serialVersionUID:J = 0x3L


# instance fields
.field private containerId:Ljava/lang/String;

.field private continuePlayback:Z

.field protected coroutineScopeHolder:Ldc/a;

.field private currentIndex:I

.field private deviceForwarded:Ljava/lang/String;

.field protected insertionNotificationMode:I

.field private isLiveRadio:Z

.field private isMirroringRemoteQueue:Z

.field private volatile itemCursor:Landroid/database/Cursor;

.field private match:Z

.field private maxQueueSizeInRequest:I

.field private maxRetryCount:I

.field private minItemsToMaintain:I

.field private prepareCompleted:Z

.field protected radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

.field protected responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

.field protected sourceMediaItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

.field private sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

.field private stationHash:Ljava/lang/String;

.field private stationId:Ljava/lang/String;

.field protected volatile streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

.field trackInfoById:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "**>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->trackInfoById:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 4

    .line 25
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 27
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationId:Ljava/lang/String;

    .line 28
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->match:Z

    .line 29
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    if-ne v1, v2, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    move v1, v0

    :goto_1
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->continuePlayback:Z

    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/playback/model/StoreMediaItem;

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceMediaItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 31
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->trackInfoById:Ljava/util/Map;

    .line 32
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minItemsToMaintain:I

    .line 33
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->deviceForwarded:Ljava/lang/String;

    .line 34
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxQueueSizeInRequest:I

    .line 35
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxRetryCount:I

    .line 36
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 37
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;->values()[Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    move-result-object v1

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v3

    aget-object v1, v1, v3

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 38
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    if-ne v1, v2, :cond_2

    move v1, v2

    goto :goto_2

    :cond_2
    move v1, v0

    :goto_2
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 39
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    if-ne p1, v2, :cond_3

    move v0, v2

    :cond_3
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isLiveRadio:Z

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;)V
    .locals 5

    .line 4
    iget v0, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->startItemIndex:I

    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>(I)V

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 6
    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationId:Ljava/lang/String;

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationId:Ljava/lang/String;

    .line 7
    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerId:Ljava/lang/String;

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->containerId:Ljava/lang/String;

    .line 8
    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->title:Ljava/lang/String;

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->containerTitle:Ljava/lang/String;

    .line 9
    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 10
    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->recommendationId:Ljava/lang/String;

    .line 11
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->trackInfoById:Ljava/util/Map;

    .line 12
    iget v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerType:I

    const/4 v2, 0x1

    const/4 v3, 0x3

    if-eq v1, v3, :cond_0

    move v4, v2

    goto :goto_0

    :cond_0
    move v4, v0

    :goto_0
    iput-boolean v4, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->match:Z

    if-eq v1, v3, :cond_1

    .line 13
    iget-boolean v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->continuePlayback:Z

    if-eqz v1, :cond_1

    iget-boolean v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isPlaybackItem:Z

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_1
    iput-boolean v2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->continuePlayback:Z

    if-eqz v2, :cond_2

    .line 14
    iget-object v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->sourceMediaItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceMediaItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 15
    :cond_2
    iget v1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->maxRetryCount:I

    iput v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxRetryCount:I

    .line 16
    iput v3, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minItemsToMaintain:I

    .line 17
    iput v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxQueueSizeInRequest:I

    .line 18
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->prepareCompleted:Z

    .line 19
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    if-eqz v0, :cond_3

    .line 20
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;->getSourceType()Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 21
    :cond_3
    iget v0, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 22
    iget-boolean v0, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 23
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationHash:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationHash:Ljava/lang/String;

    .line 24
    iget-boolean p1, p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isLiveRadio:Z

    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isLiveRadio:Z

    return-void
.end method

.method private getRemainingTracksCount(Lcom/apple/android/music/playback/model/PlayerQueueItem;)I
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->queueItemIsFromProvider(Lcom/apple/android/music/playback/model/PlayerQueueItem;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 26
    .line 27
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->queueItemIsFromProvider(Lcom/apple/android/music/playback/model/PlayerQueueItem;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->isInQueueSection()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    add-int/lit8 p1, p1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return p1
.end method

.method private queueItemIsFromProvider(Lcom/apple/android/music/playback/model/PlayerQueueItem;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    const/16 p1, 0x20

    .line 10
    .line 11
    shr-long/2addr v1, p1

    .line 12
    long-to-int p1, v1

    .line 13
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 14
    .line 15
    if-ne p1, p0, :cond_1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    return v0
.end method

.method private reasonType()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getItemCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationHash:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    move v1, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v2

    .line 14
    :goto_0
    if-eqz v0, :cond_2

    .line 15
    .line 16
    if-ne v0, v3, :cond_1

    .line 17
    .line 18
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->continuePlayback:Z

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    :cond_1
    if-nez v1, :cond_3

    .line 23
    .line 24
    :cond_2
    move v2, v3

    .line 25
    :cond_3
    if-eqz v2, :cond_4

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getInitialReasonType()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0

    .line 32
    :cond_4
    const/4 p0, 0x3

    .line 33
    return p0
.end method

.method private submitFetchTracksTask()V
    .locals 6

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContinuousPlaybackMode()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x1

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    move v1, v4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v1, v3

    .line 17
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 18
    .line 19
    invoke-interface {v2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;->getSourceType()Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v5, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 24
    .line 25
    if-ne v2, v5, :cond_1

    .line 26
    .line 27
    move v3, v4

    .line 28
    :cond_1
    if-eqz v0, :cond_2

    .line 29
    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    :cond_2
    if-eqz v3, :cond_3

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 35
    .line 36
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;->fetchItemsIfNeeded()V

    .line 37
    .line 38
    .line 39
    :cond_3
    return-void
.end method


# virtual methods
.method public canAddToPlaybackQueue(I)Z
    .locals 1

    .line 1
    const/4 p0, 0x1

    .line 2
    if-eq p1, p0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x6

    .line 8
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x7

    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    :cond_1
    :goto_0
    return p0
.end method

.method public didMoveItem(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->submitFetchTracksTask()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public didRemoveItem(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->didRemoveItem(I)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->submitFetchTracksTask()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public getCancellationContext()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->cancellationContext()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getContainerHashId()Ljava/lang/String;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationHash:Ljava/lang/String;

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw v0
.end method

.method public getContainerId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->containerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerPersistentId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContainerStoreId()Ljava/lang/String;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationId:Ljava/lang/String;

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw v0
.end method

.method public getContainerType()I
    .locals 0

    .line 1
    const/4 p0, 0x3

    .line 2
    return p0
.end method

.method public getCurrentIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->currentIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public getCursor()Landroid/database/Cursor;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDeviceForwarded()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->deviceForwarded:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getGlobalShuffleMode()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public getInitialReasonType()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public getInsertionNotificationMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 2
    .line 3
    return p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    return-object v0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_3

    .line 11
    :cond_0
    :try_start_2
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 12
    .line 13
    invoke-interface {v1}, Landroid/database/Cursor;->isClosed()Z

    .line 14
    .line 15
    .line 16
    move-result v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 20
    return-object v0

    .line 21
    :cond_1
    if-ltz p1, :cond_4

    .line 22
    .line 23
    :try_start_4
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 24
    .line 25
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-lt p1, v1, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 33
    .line 34
    invoke-interface {v1, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 35
    .line 36
    .line 37
    move-result p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 38
    if-nez p1, :cond_3

    .line 39
    .line 40
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 41
    return-object v0

    .line 42
    :cond_3
    :try_start_6
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/apple/android/music/playback/model/StoreMediaItemMapper;->fromCursor(Landroid/database/Cursor;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isFromContinuousPlayback()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/model/StoreMediaItem;->setIsFromContinuousPlayback(Z)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 53
    .line 54
    .line 55
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 56
    return-object p1

    .line 57
    :catch_0
    move-exception p1

    .line 58
    goto :goto_2

    .line 59
    :cond_4
    :goto_0
    :try_start_8
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 60
    .line 61
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 65
    .line 66
    if-nez p1, :cond_5

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 70
    .line 71
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 72
    .line 73
    .line 74
    :goto_1
    :try_start_9
    monitor-exit p0

    .line 75
    return-object v0

    .line 76
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    monitor-exit p0

    .line 80
    return-object v0

    .line 81
    :goto_3
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 82
    throw p1
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    monitor-exit p0

    .line 8
    return v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 12
    .line 13
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    monitor-exit p0

    .line 18
    return v0

    .line 19
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v0
.end method

.method public getMaxRetryCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxRetryCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getMediaPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMinTracksToMaintain()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minTracksToMaintain()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public getNumTracksToFetch()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getRemainingTracksCount(Lcom/apple/android/music/playback/model/PlayerQueueItem;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    monitor-enter p0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    :try_start_0
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isFromContinuousPlayback()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    add-int/lit8 v1, v1, -0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minTracksToMaintain()I

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minTracksToMaintain()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    sub-int/2addr v0, v1

    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    monitor-exit p0

    .line 47
    return v0

    .line 48
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    throw v0
.end method

.method public getReasonType()I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->reasonType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public getRequestMaxQueueSize()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxQueueSizeInRequest:I

    .line 2
    .line 3
    return p0
.end method

.method public getShuffleMode()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getStationHash()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasStreamItem()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    if-eqz p0, :cond_0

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

.method public isCollaborative()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isContinuePlayback()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->continuePlayback:Z

    .line 2
    .line 3
    return p0
.end method

.method public isDynamic()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public isEditable()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isDynamic()Z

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

.method public isFromContinuousPlayback()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isLiveRadio()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isLiveRadio:Z

    .line 2
    .line 3
    return p0
.end method

.method public isMatch()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->match:Z

    .line 2
    .line 3
    return p0
.end method

.method public isMirroringRemoteQueue()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 2
    .line 3
    return p0
.end method

.method public minTracksToMaintain()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minItemsToMaintain:I

    .line 2
    .line 3
    return p0
.end method

.method public notifyMusickitError(Lcom/apple/android/music/playback/model/MusicKitError;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->createMusicKitError(Lcom/apple/android/music/playback/model/MusicKitError;)Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onItemsFetched(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 3
    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 23
    .line 24
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_2

    .line 31
    :cond_0
    const/4 v1, 0x0

    .line 32
    :goto_0
    invoke-virtual {v0, p0, p1, v1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->insertItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/util/List;I)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/4 v2, -0x1

    .line 37
    if-ne v1, v2, :cond_1

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 43
    .line 44
    const/4 v0, 0x2

    .line 45
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 46
    .line 47
    .line 48
    monitor-exit p0

    .line 49
    return-void

    .line 50
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 51
    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 55
    .line 56
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 57
    .line 58
    .line 59
    :cond_2
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->queryItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Landroid/database/Cursor;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 64
    .line 65
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 66
    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 70
    .line 71
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 72
    .line 73
    .line 74
    :cond_3
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->prepareCompleted:Z

    .line 75
    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_4

    .line 83
    .line 84
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 85
    .line 86
    const/4 v0, 0x3

    .line 87
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    iget-boolean p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->prepareCompleted:Z

    .line 92
    .line 93
    if-nez p1, :cond_5

    .line 94
    .line 95
    const/4 p1, 0x1

    .line 96
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->prepareCompleted:Z

    .line 97
    .line 98
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 99
    .line 100
    invoke-virtual {v0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 101
    .line 102
    .line 103
    :cond_5
    :goto_1
    monitor-exit p0

    .line 104
    return-void

    .line 105
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    throw p1
.end method

.method public onRadioStreamItemChanged(Lcom/apple/android/music/playback/model/RadioMediaItem;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->prepareCompleted:Z

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw p1
.end method

.method public onSourceError(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onStationHashChanged(Ljava/lang/String;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationHash:Ljava/lang/String;

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw p1
.end method

.method public onStationIdChanged(Ljava/lang/String;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationId:Ljava/lang/String;

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw p1
.end method

.method public onStationTrackInfoChanged(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Map<",
            "**>;>;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/HashMap;

    .line 3
    .line 4
    invoke-direct {v0, p1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->trackInfoById:Ljava/util/Map;

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw p1
.end method

.method public playbackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationHash:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationHash(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationId:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    invoke-static {p2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->trackInfoById:Ljava/util/Map;

    .line 36
    .line 37
    invoke-interface {v2, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->trackInfoById:Ljava/util/Map;

    .line 44
    .line 45
    invoke-interface {v2, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    check-cast p2, Ljava/util/Map;

    .line 50
    .line 51
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->trackInfo(Ljava/util/Map;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    const-wide/16 v0, 0x0

    .line 58
    .line 59
    :cond_1
    :goto_0
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 60
    .line 61
    .line 62
    monitor-exit p0

    .line 63
    return-void

    .line 64
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    throw p1
.end method

.method public prepareInternal()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 5
    .line 6
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->queryItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Landroid/database/Cursor;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 21
    .line 22
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceMediaItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, p0, v1, v2}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->insertItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/util/List;I)I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v3, -0x1

    .line 41
    if-ne v1, v3, :cond_0

    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 44
    .line 45
    const/4 v1, 0x2

    .line 46
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 47
    .line 48
    .line 49
    monitor-exit p0

    .line 50
    return-void

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 54
    .line 55
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->queryItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Landroid/database/Cursor;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 63
    .line 64
    :cond_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    iput-boolean v2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->prepareCompleted:Z

    .line 66
    .line 67
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 68
    .line 69
    if-nez v0, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getInitialReasonType()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    const/4 v1, 0x6

    .line 76
    if-ne v0, v1, :cond_2

    .line 77
    .line 78
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;

    .line 79
    .line 80
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 81
    .line 82
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 83
    .line 84
    invoke-direct {v0, p0, v1, v2}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;-><init>(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;

    .line 91
    .line 92
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 93
    .line 94
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 95
    .line 96
    invoke-direct {v0, p0, v1, v2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;-><init>(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V

    .line 97
    .line 98
    .line 99
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 100
    .line 101
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 102
    .line 103
    if-nez v0, :cond_4

    .line 104
    .line 105
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 106
    .line 107
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;->getSourceType()Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 112
    .line 113
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 114
    .line 115
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;->addListener(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;)V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 124
    .line 125
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;->getSourceType()Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 133
    .line 134
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 138
    .line 139
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;->getSourceType()Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 144
    .line 145
    if-ne v0, v1, :cond_5

    .line 146
    .line 147
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 148
    .line 149
    if-nez v0, :cond_5

    .line 150
    .line 151
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 152
    .line 153
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;->fetchItemsIfNeeded()V

    .line 154
    .line 155
    .line 156
    :cond_5
    new-instance v0, Ldc/a;

    .line 157
    .line 158
    invoke-direct {v0}, Ldc/a;-><init>()V

    .line 159
    .line 160
    .line 161
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->listenForEntityChangeNotifications()V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 168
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
    monitor-enter p0

    .line 5
    :try_start_0
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationId:Ljava/lang/String;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/String;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationHash:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->currentIndex:I

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Ljava/util/HashMap;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->trackInfoById:Ljava/util/Map;

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minItemsToMaintain:I

    .line 40
    .line 41
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/String;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->deviceForwarded:Ljava/lang/String;

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxQueueSizeInRequest:I

    .line 54
    .line 55
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iput v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxRetryCount:I

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iput v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 66
    .line 67
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;->values()[Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    aget-object v0, v0, v1

    .line 76
    .line 77
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 78
    .line 79
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 84
    .line 85
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isLiveRadio:Z

    .line 90
    .line 91
    monitor-exit p0

    .line 92
    return-void

    .line 93
    :catchall_0
    move-exception p1

    .line 94
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    throw p1
.end method

.method public release(Z)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->release(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 11
    .line 12
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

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
    if-eqz p1, :cond_1

    .line 21
    .line 22
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;

    .line 27
    .line 28
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->deleteItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;->release()V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->coroutineScopeHolder:Ldc/a;

    .line 42
    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    iget-object p1, p1, Ldc/a;->a:LUj/d;

    .line 46
    .line 47
    const-string v0, "Provider released"

    .line 48
    .line 49
    invoke-static {p1, v0, v1}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    monitor-exit p0

    .line 53
    return-void

    .line 54
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    throw p1
.end method

.method public setCurrentIndex(I)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->currentIndex:I

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->submitFetchTracksTask()V

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw p1
.end method

.method public setDeviceForwarded(Ljava/lang/String;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->deviceForwarded:Ljava/lang/String;

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw p1
.end method

.method public setMaxQueueSizeInRequest(I)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxQueueSizeInRequest:I

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw p1
.end method

.method public setMinItemsToMaintain(I)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minItemsToMaintain:I

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw p1
.end method

.method public shouldFetchMoreTracks()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    move-result v1

    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    move-result-object v0

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->shouldFetchMoreTracks(Lcom/apple/android/music/playback/model/PlayerQueueItem;)Z

    move-result p0

    return p0
.end method

.method public shouldFetchMoreTracks(Lcom/apple/android/music/playback/model/PlayerQueueItem;)Z
    .locals 2

    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    .line 5
    monitor-exit p0

    return v1

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getRemainingTracksCount(Lcom/apple/android/music/playback/model/PlayerQueueItem;)I

    move-result p1

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minTracksToMaintain()I

    move-result v0

    if-ge p1, v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    monitor-exit p0

    return v1

    .line 8
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "BaseRadioPlaybackQueueItemProvider {id = "

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationId:Ljava/lang/String;

    .line 5
    .line 6
    new-instance v2, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v0, "}"

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    monitor-exit p0

    .line 24
    return-object v0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw v0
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
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationId:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationHash:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->currentIndex:I

    .line 16
    .line 17
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->trackInfoById:Ljava/util/Map;

    .line 21
    .line 22
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minItemsToMaintain:I

    .line 26
    .line 27
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->deviceForwarded:Ljava/lang/String;

    .line 31
    .line 32
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxQueueSizeInRequest:I

    .line 36
    .line 37
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 38
    .line 39
    .line 40
    iget v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxRetryCount:I

    .line 41
    .line 42
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 43
    .line 44
    .line 45
    iget v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 46
    .line 47
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 51
    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    sget-object v1, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;->CAST:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 55
    .line 56
    if-eq v0, v1, :cond_0

    .line 57
    .line 58
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;->getValue()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    goto :goto_1

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    goto :goto_2

    .line 65
    :cond_0
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;->LOCAL:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :goto_1
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 69
    .line 70
    .line 71
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 72
    .line 73
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 74
    .line 75
    .line 76
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isLiveRadio:Z

    .line 77
    .line 78
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 79
    .line 80
    .line 81
    monitor-exit p0

    .line 82
    return-void

    .line 83
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    throw p1
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->stationId:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->match:Z

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->continuePlayback:Z

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceMediaItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 22
    .line 23
    invoke-virtual {p1, p2, v0}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 24
    .line 25
    .line 26
    iget p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->minItemsToMaintain:I

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->deviceForwarded:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxQueueSizeInRequest:I

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 39
    .line 40
    .line 41
    iget p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->maxRetryCount:I

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 44
    .line 45
    .line 46
    iget p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->sourceType:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 52
    .line 53
    if-eqz p2, :cond_0

    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;->getValue()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_1

    .line 62
    :cond_0
    :goto_0
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 63
    .line 64
    .line 65
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 68
    .line 69
    .line 70
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->isLiveRadio:Z

    .line 71
    .line 72
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 73
    .line 74
    .line 75
    monitor-exit p0

    .line 76
    return-void

    .line 77
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    throw p1
.end method
