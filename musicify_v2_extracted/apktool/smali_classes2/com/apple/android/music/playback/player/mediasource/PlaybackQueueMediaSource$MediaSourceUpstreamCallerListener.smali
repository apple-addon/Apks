.class Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceUpstreamCallerListener;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller$MediaSourceCallerListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MediaSourceUpstreamCallerListener"
.end annotation


# instance fields
.field private final queueId:J

.field private final queueMediaSourceRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;J)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceUpstreamCallerListener;->queueMediaSourceRef:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    iput-wide p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceUpstreamCallerListener;->queueId:J

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public onSourceInfoRefreshed(Lcom/google/android/exoplayer2/Timeline;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceUpstreamCallerListener;->queueMediaSourceRef:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceUpstreamCallerListener;->queueId:J

    .line 13
    .line 14
    invoke-static {v0, v1, v2, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->e(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;JLcom/google/android/exoplayer2/Timeline;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
