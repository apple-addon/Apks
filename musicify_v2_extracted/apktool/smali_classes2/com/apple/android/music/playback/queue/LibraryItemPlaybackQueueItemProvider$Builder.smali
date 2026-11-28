.class public final Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation


# instance fields
.field filterByContentType:I

.field filterById:J

.field filterOfflineContent:Z

.field globalShuffleMode:I

.field insertionNotificationMode:I

.field isMirroringRemoteQueue:Z

.field item:Lcom/apple/android/music/model/CollectionItemView;

.field playActivityFeatureName:Ljava/lang/String;

.field playlistVersionHash:Ljava/lang/String;

.field recommendationId:Ljava/lang/String;

.field shuffleMode:I

.field startItemIndex:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->shuffleMode:I

    .line 9
    .line 10
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    .line 11
    .line 12
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterOfflineContent:Z

    .line 13
    .line 14
    iput v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterByContentType:I

    .line 15
    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    iput-wide v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterById:J

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    .line 22
    .line 23
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    .line 24
    .line 25
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public filterByContentType(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterByContentType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public filterById(J)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterById:J

    .line 2
    .line 3
    return-object p0
.end method

.method public filterOfflineContent(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterOfflineContent:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public globalShuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->shuffleMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public startItemIndex(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 2
    .line 3
    return-object p0
.end method
