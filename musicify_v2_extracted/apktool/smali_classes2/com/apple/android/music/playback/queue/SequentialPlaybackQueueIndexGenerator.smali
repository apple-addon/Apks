.class final Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;


# instance fields
.field private count:I

.field private index:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;->index:I

    .line 4
    iput p2, p0, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;->count:I

    return-void
.end method


# virtual methods
.method public nextIndex()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;->count:I

    .line 2
    .line 3
    if-gtz v0, :cond_0

    .line 4
    .line 5
    const/4 p0, -0x1

    .line 6
    return p0

    .line 7
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    iput v0, p0, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;->count:I

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;->index:I

    .line 12
    .line 13
    add-int/lit8 v1, v0, 0x1

    .line 14
    .line 15
    iput v1, p0, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;->index:I

    .line 16
    .line 17
    return v0
.end method
