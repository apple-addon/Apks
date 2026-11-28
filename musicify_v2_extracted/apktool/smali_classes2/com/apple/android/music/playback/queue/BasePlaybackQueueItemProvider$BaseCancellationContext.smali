.class public Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$BaseCancellationContext;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "BaseCancellationContext"
.end annotation


# instance fields
.field isCanceled:Z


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
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$BaseCancellationContext;->isCanceled:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$BaseCancellationContext;->isCanceled:Z

    .line 3
    .line 4
    return-void
.end method

.method public isCanceled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$BaseCancellationContext;->isCanceled:Z

    .line 2
    .line 3
    return p0
.end method

.method public reset()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$BaseCancellationContext;->isCanceled:Z

    .line 3
    .line 4
    return-void
.end method
