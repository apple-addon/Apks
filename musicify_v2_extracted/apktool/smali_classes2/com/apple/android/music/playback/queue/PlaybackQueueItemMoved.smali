.class public Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;
.super Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;
.source "MusicApp"


# instance fields
.field private final fromIndex:I

.field private final toIndex:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;->ITEM_MOVED:Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;)V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->fromIndex:I

    .line 7
    .line 8
    iput p2, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->toIndex:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getFromIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->fromIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public getToIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->toIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public updateType()Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;->ITEM_MOVED:Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 2
    .line 3
    return-object p0
.end method
