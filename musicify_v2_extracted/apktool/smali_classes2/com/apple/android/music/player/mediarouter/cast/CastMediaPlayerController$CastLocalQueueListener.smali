.class Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CastLocalQueueListener"
.end annotation


# instance fields
.field private final TAG_QUEUE_LISTENER:Ljava/lang/String;

.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;


# direct methods
.method private constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-string p1, "CastLocalQueueListener"

    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->TAG_QUEUE_LISTENER:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)V

    return-void
.end method


# virtual methods
.method public onPlaybackModeChange(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didShuffleModeChange()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getShuffleMode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didRepeatModeChanged()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getRepeatMode()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V

    .line 25
    .line 26
    .line 27
    :cond_1
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didContinuousPlaybackModeChanged()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->a(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getContinuousPlaybackMode()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-virtual {p1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->onContinuousPlaybackModeChanged(I)V

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 47
    .line 48
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->b(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Landroid/os/Handler;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const/16 p1, 0x22

    .line 53
    .line 54
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onPlaybackQueueChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->a(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->replaceRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->b(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Landroid/os/Handler;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/16 p1, 0x14

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onPlaybackQueueError(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->b(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/16 p1, 0x19

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onPlaybackQueueItemMetadataChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackQueueItemProviderError(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->b(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/16 p1, 0x19

    .line 8
    .line 9
    invoke-virtual {p0, p1, p3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getInsertionType()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getContainerType()I

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getItemType()I

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getInsertionNotificationMode()I

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->c(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 v0, 0x1

    .line 20
    if-ne p1, v0, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->a(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getCurrentQueueIndex()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v2, -0x1

    .line 33
    invoke-virtual {p1, v2, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->notifyCurrentItemChanged(II)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->a(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getCurrentPlaybackState()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-virtual {p1, v2, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->notifyPlaybackStateChanged(II)V

    .line 48
    .line 49
    .line 50
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 51
    .line 52
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->i(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->c(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    sub-int/2addr v1, v0

    .line 65
    invoke-static {p1, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->d(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;I)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->b(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Landroid/os/Handler;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const/16 v0, 0x1f

    .line 75
    .line 76
    invoke-virtual {p1, v0, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getContainerType()I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    const/4 p2, 0x6

    .line 88
    if-ne p1, p2, :cond_2

    .line 89
    .line 90
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 91
    .line 92
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->b(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Landroid/os/Handler;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    const/16 p1, 0x14

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 99
    .line 100
    .line 101
    :cond_2
    return-void
.end method

.method public onPlaybackQueueTimelineInvalidated(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->a(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->clearRemoteQueue()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onPlaybackQueueUpdated(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->updateType()Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    sget-object p1, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$1;->$SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType:[I

    .line 9
    .line 10
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->updateType()Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    aget p1, p1, v0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    if-eq p1, v0, :cond_3

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-eq p1, v0, :cond_2

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    if-eq p1, v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    if-eq p1, v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 34
    .line 35
    invoke-static {p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->f(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 40
    .line 41
    invoke-static {p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->e(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 46
    .line 47
    invoke-static {p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->g(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 52
    .line 53
    invoke-static {p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->h(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 57
    .line 58
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->b(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Landroid/os/Handler;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const/16 p1, 0x14

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->a(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getRepeatMode()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setRepeatMode(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->a(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setShuffleMode(I)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->b(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Landroid/os/Handler;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/16 p1, 0x1a

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->b(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/16 p1, 0x21

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 14
    .line 15
    .line 16
    return-void
.end method
