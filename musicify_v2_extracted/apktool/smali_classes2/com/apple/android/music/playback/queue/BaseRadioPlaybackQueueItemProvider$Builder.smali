.class public abstract Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "Builder"
.end annotation


# instance fields
.field protected containerId:Ljava/lang/String;

.field protected containerType:I

.field protected continuePlayback:Z

.field protected imageUrl:Ljava/lang/String;

.field protected insertionNotificationMode:I

.field protected isLiveRadio:Z

.field protected isMediaKindVideo:Z

.field protected isMirroringRemoteQueue:Z

.field protected isPlaybackItem:Z

.field protected maxRetryCount:I

.field protected playActivityFeatureName:Ljava/lang/String;

.field protected radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

.field protected recommendationId:Ljava/lang/String;

.field protected sourceMediaItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

.field protected startItemIndex:I

.field protected stationHash:Ljava/lang/String;

.field protected stationId:Ljava/lang/String;

.field protected stationProviderName:Ljava/lang/String;

.field protected title:Ljava/lang/String;

.field protected url:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerType:I

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    iput v1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    iput v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->maxRetryCount:I

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public abstract build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;
.end method

.method public containerId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public containerType(I)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public continuePlayback(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->continuePlayback:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public imageUrl(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isLiveRadio(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isLiveRadio:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public isMediaKindVideo(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isMediaKindVideo:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public isPlaybackItem(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isPlaybackItem:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public item(Lcom/apple/android/music/playback/model/StoreMediaItem;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->sourceMediaItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public itemUrl(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public radioQueueSource(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 2
    .line 3
    return-object p0
.end method

.method public recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setMaxRetryCount(I)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->maxRetryCount:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setStartItemIndex(I)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 2
    .line 3
    return-object p0
.end method

.method public stationHash(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public stationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public stationProviderName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationProviderName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public title(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
