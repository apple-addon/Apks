.class public Lcom/apple/android/music/playback/queue/PlaybackModeContainer;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private continuousPlaybackMode:Ljava/lang/Integer;

.field private repeatMode:Ljava/lang/Integer;

.field private shuffleMode:Ljava/lang/Integer;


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
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->shuffleMode:Ljava/lang/Integer;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->repeatMode:Ljava/lang/Integer;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->continuousPlaybackMode:Ljava/lang/Integer;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public didAnythingChanged()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didShuffleModeChange()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didRepeatModeChanged()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didContinuousPlaybackModeChanged()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 23
    return p0
.end method

.method public didContinuousPlaybackModeChanged()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->continuousPlaybackMode:Ljava/lang/Integer;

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

.method public didRepeatModeChanged()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->repeatMode:Ljava/lang/Integer;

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

.method public didShuffleModeChange()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->shuffleMode:Ljava/lang/Integer;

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

.method public getContinuousPlaybackMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->continuousPlaybackMode:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method public getRepeatMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->repeatMode:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public getShuffleMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->shuffleMode:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public setContinuousPlaybackMode(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->continuousPlaybackMode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRepeatMode(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->repeatMode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setShuffleMode(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->shuffleMode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
