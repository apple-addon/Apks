.class public Lcom/apple/android/music/playback/queue/PlaybackQueueItemRemoved;
.super Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;
.source "MusicApp"


# instance fields
.field private itemIndex:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;->ITEM_REMOVED:Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;)V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemRemoved;->itemIndex:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getItemIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemRemoved;->itemIndex:I

    .line 2
    .line 3
    return p0
.end method
