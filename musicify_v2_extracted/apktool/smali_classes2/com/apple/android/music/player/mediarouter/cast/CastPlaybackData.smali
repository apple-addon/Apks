.class public Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private canSeek:Z

.field private castError:Lcom/apple/android/music/player/mediarouter/cast/CastError;

.field private currentIndex:I

.field private currentPosition:J

.field private playWhenReady:Z

.field private queueHash:I

.field private queueSize:I

.field private queueStartIndex:I

.field private repeateMode:Ljava/lang/String;

.field private shuffleMode:Ljava/lang/String;

.field private state:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->canSeek:Z

    .line 6
    .line 7
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->queueHash:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public getCastError()Lcom/apple/android/music/player/mediarouter/cast/CastError;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->castError:Lcom/apple/android/music/player/mediarouter/cast/CastError;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCurrentPosition()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->currentPosition:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCurrentQueueIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->currentIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public getQueueHash()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->queueHash:I

    .line 2
    .line 3
    return p0
.end method

.method public getQueueSize()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->queueSize:I

    .line 2
    .line 3
    return p0
.end method

.method public getQueueStartIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->queueStartIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public getState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->state:I

    .line 2
    .line 3
    return p0
.end method

.method public isCanSeek()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->canSeek:Z

    .line 2
    .line 3
    return p0
.end method

.method public isFirstConnection()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->queueHash:I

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

.method public setQueueSize(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->queueSize:I

    .line 2
    .line 3
    return-void
.end method

.method public setQueueStartIndex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackData;->queueStartIndex:I

    .line 2
    .line 3
    return-void
.end method
