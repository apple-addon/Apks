.class public final Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation


# instance fields
.field globalShuffleMode:I

.field insertionNotificationMode:I

.field isExplicitAllowed:Ljava/lang/Boolean;

.field isMirroringRemoteQueue:Z

.field playActivityFeatureName:Ljava/lang/String;

.field playlistVersionHash:Ljava/lang/String;

.field recommendationId:Ljava/lang/String;

.field shuffleMode:I

.field startItemIndex:I

.field subscriptionItemIds:[Ljava/lang/String;


# direct methods
.method public varargs constructor <init>([Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->shuffleMode:I

    .line 9
    .line 10
    iput v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    iput v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    .line 14
    .line 15
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->subscriptionItemIds:[Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public globalShuffleMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setIsExplicitAllowed(Ljava/lang/Boolean;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->isExplicitAllowed:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public shuffleMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->shuffleMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public startItemIndex(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 2
    .line 3
    return-object p0
.end method
