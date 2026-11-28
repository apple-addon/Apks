.class final Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;


# instance fields
.field private final count:I

.field private final createdIndices:Ljava/util/BitSet;

.field private final firstIndex:I

.field private final random:Ljava/util/Random;


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->firstIndex:I

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->count:I

    .line 7
    .line 8
    new-instance p1, Ljava/util/Random;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/Random;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->random:Ljava/util/Random;

    .line 14
    .line 15
    new-instance p1, Ljava/util/BitSet;

    .line 16
    .line 17
    invoke-direct {p1, p2}, Ljava/util/BitSet;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->createdIndices:Ljava/util/BitSet;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public nextIndex()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->firstIndex:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->createdIndices:Ljava/util/BitSet;

    .line 7
    .line 8
    invoke-virtual {v2, v0}, Ljava/util/BitSet;->get(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->createdIndices:Ljava/util/BitSet;

    .line 15
    .line 16
    iget v1, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->firstIndex:I

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->set(I)V

    .line 19
    .line 20
    .line 21
    iget p0, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->firstIndex:I

    .line 22
    .line 23
    return p0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->createdIndices:Ljava/util/BitSet;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/BitSet;->cardinality()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget v2, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->count:I

    .line 31
    .line 32
    if-ne v0, v2, :cond_1

    .line 33
    .line 34
    return v1

    .line 35
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->random:Ljava/util/Random;

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/util/Random;->nextInt(I)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->createdIndices:Ljava/util/BitSet;

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/util/BitSet;->get(I)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->random:Ljava/util/Random;

    .line 50
    .line 51
    iget v1, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->count:I

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;->createdIndices:Ljava/util/BitSet;

    .line 59
    .line 60
    invoke-virtual {p0, v0}, Ljava/util/BitSet;->set(I)V

    .line 61
    .line 62
    .line 63
    return v0
.end method
