.class public final Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;
.super Ljava/lang/RuntimeException;
.source "MusicApp"


# instance fields
.field private final queueItemProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

.field private final remainingItemCount:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;->queueItemProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;->remainingItemCount:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getQueueItemProvider()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;->queueItemProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRemainingItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;->remainingItemCount:I

    .line 2
    .line 3
    return p0
.end method
