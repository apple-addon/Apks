.class public Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;


# instance fields
.field private currentPosition:I

.field private generators:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;",
            ">;"
        }
    .end annotation
.end field

.field private shuffleWindowSize:I


# direct methods
.method public constructor <init>(III)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;->currentPosition:I

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;->generators:Ljava/util/ArrayList;

    .line 13
    .line 14
    iput p3, p0, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;->shuffleWindowSize:I

    .line 15
    .line 16
    new-instance v1, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;

    .line 17
    .line 18
    invoke-direct {v1, p1, p3}, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;-><init>(II)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;->generators:Ljava/util/ArrayList;

    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;

    .line 27
    .line 28
    sub-int/2addr p2, p3

    .line 29
    invoke-direct {p1, p3, p2}, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;-><init>(II)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public nextIndex()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;->currentPosition:I

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;->shuffleWindowSize:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;->generators:Ljava/util/ArrayList;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;

    .line 16
    .line 17
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;->nextIndex()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;->generators:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;

    .line 29
    .line 30
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;->nextIndex()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    :goto_0
    iget v1, p0, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;->currentPosition:I

    .line 35
    .line 36
    add-int/2addr v1, v2

    .line 37
    iput v1, p0, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;->currentPosition:I

    .line 38
    .line 39
    return v0
.end method
