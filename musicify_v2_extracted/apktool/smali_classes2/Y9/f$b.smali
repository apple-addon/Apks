.class public final LY9/f$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY9/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY9/f$b$a;
    }
.end annotation


# instance fields
.field public final synthetic a:LY9/f;


# direct methods
.method public constructor <init>(LY9/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY9/f$b;->a:LY9/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onPlaybackModeChange(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 2

    .line 1
    const-string v0, "playbackQueueManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LY9/f$b;->a:LY9/f;

    .line 7
    .line 8
    iget-object v1, v0, LY9/f;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didShuffleModeChange()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getShuffleMode()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {p0, p1, v1}, LY9/f$b;->onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didRepeatModeChanged()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getRepeatMode()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-virtual {p0, p1, v1}, LY9/f$b;->onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V

    .line 43
    .line 44
    .line 45
    :cond_1
    new-instance p0, LY9/g;

    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    invoke-direct {p0, v0, p1, p2}, LY9/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p0}, LY9/f;->a(Loi/l;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final onPlaybackQueueChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 5

    .line 1
    const/4 p2, 0x2

    .line 2
    const-string v0, "playbackQueueManager"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LY9/f$b;->a:LY9/f;

    .line 8
    .line 9
    iget-object v0, p0, LY9/f;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 15
    .line 16
    .line 17
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "getUpcomingItems(...)"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast v0, Ljava/lang/Iterable;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 43
    .line 44
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const-string v4, "getItem(...)"

    .line 49
    .line 50
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-ne v4, p2, :cond_0

    .line 58
    .line 59
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    if-eqz v3, :cond_1

    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-nez v3, :cond_0

    .line 70
    .line 71
    :cond_1
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 72
    .line 73
    .line 74
    move-result-wide v2

    .line 75
    invoke-interface {p1, v2, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->removeItemWithId(J)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    iget-object v3, p0, LY9/f;->x:LBa/c0;

    .line 88
    .line 89
    invoke-static {p1, v0, v2, v3}, Lba/a;->b(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;IILBa/c0;)Ljava/util/ArrayList;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 94
    .line 95
    sget-object v2, LXj/b;->b:LXj/b;

    .line 96
    .line 97
    invoke-static {v2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    new-instance v3, LY9/f$b$b;

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    invoke-direct {v3, p1, p0, v0, v4}, LY9/f$b$b;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;LY9/f;Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)V

    .line 105
    .line 106
    .line 107
    const/4 v0, 0x3

    .line 108
    invoke-static {v2, v4, v4, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 109
    .line 110
    .line 111
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    new-instance v0, LK/H;

    .line 119
    .line 120
    invoke-direct {v0, p0, p2, p1}, LK/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v0}, LY9/f;->a(Loi/l;)V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public final onPlaybackQueueError(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "playbackQueueManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "error"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LY9/f$b;->a:LY9/f;

    .line 12
    .line 13
    iget-object v0, p0, LY9/f;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    new-instance p1, LQ7/j;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-direct {p1, p2, v0, p0}, LQ7/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, LY9/f;->a(Loi/l;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onPlaybackQueueItemMetadataChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 1

    .line 1
    const-string v0, "playbackQueueManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "queueItem"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LY9/f$b;->a:LY9/f;

    .line 12
    .line 13
    iget-object p0, p0, LY9/f;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onPlaybackQueueItemProviderError(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "playbackQueueManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "queueItemProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "error"

    .line 12
    .line 13
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LY9/f$b;->a:LY9/f;

    .line 17
    .line 18
    iget-object p0, p0, LY9/f;->a:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 4

    .line 1
    const-string v0, "playbackQueueManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playbackQueueItemsAdded"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LY9/f$b;->a:LY9/f;

    .line 12
    .line 13
    iget-object v0, p0, LY9/f;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getInsertionType()I

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getContainerType()I

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getItemType()I

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getInsertionNotificationMode()I

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, LK/I;

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    invoke-direct {v2, p0, v3, v1}, LK/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v2}, LY9/f;->a(Loi/l;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, LY9/i;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-direct {v1, p0, v2}, LY9/i;-><init>(Ljava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1}, LY9/f;->a(Loi/l;)V

    .line 48
    .line 49
    .line 50
    new-instance v1, LO/r;

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    invoke-direct {v1, p0, v2, p2}, LO/r;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v1}, LY9/f;->a(Loi/l;)V

    .line 57
    .line 58
    .line 59
    iget-boolean p2, p0, LY9/f;->k:Z

    .line 60
    .line 61
    if-eqz p2, :cond_5

    .line 62
    .line 63
    iput-boolean v0, p0, LY9/f;->k:Z

    .line 64
    .line 65
    iget-object p2, p0, LY9/f;->f:Lpa/e;

    .line 66
    .line 67
    if-eqz p2, :cond_0

    .line 68
    .line 69
    iget-object p2, p2, Lpa/e;->e:Lsa/f;

    .line 70
    .line 71
    iget-object p2, p2, Lsa/f;->e:Lra/a;

    .line 72
    .line 73
    iget-object p2, p2, Lra/a;->d:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 74
    .line 75
    if-eqz p2, :cond_0

    .line 76
    .line 77
    invoke-static {p2}, Lba/a;->e(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    const/4 p2, -0x1

    .line 83
    :goto_0
    invoke-interface {p1, p2, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setShuffleMode(IZ)V

    .line 84
    .line 85
    .line 86
    iget-object p2, p0, LY9/f;->f:Lpa/e;

    .line 87
    .line 88
    if-eqz p2, :cond_1

    .line 89
    .line 90
    iget-object p2, p2, Lpa/e;->e:Lsa/f;

    .line 91
    .line 92
    iget-object p2, p2, Lsa/f;->e:Lra/a;

    .line 93
    .line 94
    iget-object p2, p2, Lra/a;->c:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 95
    .line 96
    if-eqz p2, :cond_1

    .line 97
    .line 98
    invoke-static {p2}, Lba/a;->d(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)I

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    goto :goto_1

    .line 103
    :cond_1
    move p2, v0

    .line 104
    :goto_1
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setRepeatMode(I)V

    .line 105
    .line 106
    .line 107
    iget-object p0, p0, LY9/f;->f:Lpa/e;

    .line 108
    .line 109
    if-eqz p0, :cond_4

    .line 110
    .line 111
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 112
    .line 113
    iget-object p0, p0, Lsa/f;->f:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 114
    .line 115
    const-string p2, "supportedCommands"

    .line 116
    .line 117
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sget-object p2, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_ChangeQueueEndAction:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 121
    .line 122
    invoke-static {p0, p2}, LGj/f;->e(Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    if-eqz p0, :cond_2

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCurrentQueueEndAction()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-nez p0, :cond_3

    .line 133
    .line 134
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->Reset:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 135
    .line 136
    :cond_3
    sget-object p2, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->AutoPlay:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 137
    .line 138
    if-ne p0, p2, :cond_4

    .line 139
    .line 140
    const/4 v0, 0x1

    .line 141
    :cond_4
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setContinuousPlaybackState(Z)V

    .line 142
    .line 143
    .line 144
    :cond_5
    return-void
.end method

.method public final onPlaybackQueueTimelineInvalidated(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 1

    .line 1
    const-string v0, "playbackQueueManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LY9/f$b;->a:LY9/f;

    .line 7
    .line 8
    iget-object p0, p0, LY9/f;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onPlaybackQueueUpdated(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "playbackQueueManager"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v2, "playbackQueueUpdate"

    .line 9
    .line 10
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v5, p0, LY9/f$b;->a:LY9/f;

    .line 14
    .line 15
    iget-object p0, v5, LY9/f;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->updateType()Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    const/4 p0, -0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object v2, LY9/f$b$a;->a:[I

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    aget p0, v2, p0

    .line 38
    .line 39
    :goto_0
    if-eq p0, v1, :cond_b

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    const/4 v9, 0x3

    .line 43
    const/4 v10, 0x0

    .line 44
    if-eq p0, v2, :cond_8

    .line 45
    .line 46
    if-eq p0, v9, :cond_4

    .line 47
    .line 48
    const/4 v1, 0x4

    .line 49
    if-eq p0, v1, :cond_1

    .line 50
    .line 51
    goto/16 :goto_7

    .line 52
    .line 53
    :cond_1
    check-cast p2, Lcom/apple/android/music/playback/queue/PlaybackQueueItemRemoved;

    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemRemoved;->getItemIndex()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    iget-object p2, v5, LY9/f;->f:Lpa/e;

    .line 60
    .line 61
    if-eqz p2, :cond_2

    .line 62
    .line 63
    invoke-virtual {p2, p0}, Lpa/e;->h(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    move-object p0, v10

    .line 69
    :goto_1
    if-eqz p0, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    move-object p0, v10

    .line 77
    :goto_2
    if-eqz p0, :cond_b

    .line 78
    .line 79
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 80
    .line 81
    sget-object p2, LXj/b;->b:LXj/b;

    .line 82
    .line 83
    invoke-static {p2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    new-instance v1, LY9/p;

    .line 88
    .line 89
    invoke-direct {v1, v5, p0, v10}, LY9/p;-><init>(LY9/f;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 90
    .line 91
    .line 92
    invoke-static {p2, v10, v10, v1, v9}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 93
    .line 94
    .line 95
    goto/16 :goto_7

    .line 96
    .line 97
    :cond_4
    check-cast p2, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;

    .line 98
    .line 99
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->getFromIndex()I

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->getToIndex()I

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->getFromIndex()I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->getToIndex()I

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    iget-object v2, v5, LY9/f;->f:Lpa/e;

    .line 117
    .line 118
    if-eqz v2, :cond_5

    .line 119
    .line 120
    invoke-virtual {v2, p0}, Lpa/e;->h(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    if-eqz v2, :cond_5

    .line 125
    .line 126
    invoke-virtual {v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    goto :goto_3

    .line 131
    :cond_5
    move-object v2, v10

    .line 132
    :goto_3
    iget-object v3, v5, LY9/f;->f:Lpa/e;

    .line 133
    .line 134
    if-eqz v3, :cond_7

    .line 135
    .line 136
    if-ge p0, p2, :cond_6

    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_6
    sub-int/2addr p2, v1

    .line 140
    :goto_4
    invoke-virtual {v3, p2}, Lpa/e;->h(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    if-eqz p0, :cond_7

    .line 145
    .line 146
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    goto :goto_5

    .line 151
    :cond_7
    move-object p0, v10

    .line 152
    :goto_5
    if-eqz v2, :cond_b

    .line 153
    .line 154
    if-eqz p0, :cond_b

    .line 155
    .line 156
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 157
    .line 158
    sget-object p2, LXj/b;->b:LXj/b;

    .line 159
    .line 160
    invoke-static {p2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    new-instance v1, LY9/o;

    .line 165
    .line 166
    invoke-direct {v1, v5, v2, p0, v10}, LY9/o;-><init>(LY9/f;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 167
    .line 168
    .line 169
    invoke-static {p2, v10, v10, v1, v9}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 170
    .line 171
    .line 172
    goto :goto_7

    .line 173
    :cond_8
    check-cast p2, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 174
    .line 175
    iget-boolean p0, v5, LY9/f;->y:Z

    .line 176
    .line 177
    if-eqz p0, :cond_9

    .line 178
    .line 179
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getContainerType()I

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    if-ne p0, v9, :cond_9

    .line 184
    .line 185
    iput-boolean v0, v5, LY9/f;->y:Z

    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_9
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getIndex()I

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getNumOfItems()I

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    iget-object p2, v5, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 197
    .line 198
    add-int/2addr p0, v7

    .line 199
    iget-object v2, v5, LY9/f;->x:LBa/c0;

    .line 200
    .line 201
    invoke-static {p2, v7, p0, v2}, Lba/a;->b(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;IILBa/c0;)Ljava/util/ArrayList;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    iget-object p0, v5, LY9/f;->f:Lpa/e;

    .line 206
    .line 207
    if-eqz p0, :cond_a

    .line 208
    .line 209
    add-int/lit8 p2, v7, -0x1

    .line 210
    .line 211
    invoke-virtual {p0, p2}, Lpa/e;->h(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    move-object v4, p0

    .line 216
    goto :goto_6

    .line 217
    :cond_a
    move-object v4, v10

    .line 218
    :goto_6
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 219
    .line 220
    .line 221
    move-result p0

    .line 222
    if-nez p0, :cond_b

    .line 223
    .line 224
    if-eqz v4, :cond_b

    .line 225
    .line 226
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 227
    .line 228
    sget-object p0, LXj/b;->b:LXj/b;

    .line 229
    .line 230
    invoke-static {p0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    new-instance v3, LY9/n;

    .line 235
    .line 236
    const/4 v8, 0x0

    .line 237
    invoke-direct/range {v3 .. v8}, LY9/n;-><init>(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;LY9/f;Ljava/util/ArrayList;ILkotlin/coroutines/Continuation;)V

    .line 238
    .line 239
    .line 240
    invoke-static {p0, v10, v10, v3, v9}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 241
    .line 242
    .line 243
    :cond_b
    :goto_7
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    const-string p1, "getUpcomingItems(...)"

    .line 248
    .line 249
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    new-instance p1, LY9/h;

    .line 253
    .line 254
    invoke-direct {p1, v5, v0, p0}, LY9/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v5, p1}, LY9/f;->a(Loi/l;)V

    .line 258
    .line 259
    .line 260
    return-void
.end method

.method public final onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 3

    .line 1
    const-string v0, "playbackQueueManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LY9/f$b;->a:LY9/f;

    .line 7
    .line 8
    iget-object v0, p0, LY9/f;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 14
    .line 15
    sget-object p1, LXj/b;->b:LXj/b;

    .line 16
    .line 17
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v0, LY9/f$b$c;

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    invoke-static {p1, v2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    new-instance p1, LM0/p;

    .line 33
    .line 34
    invoke-direct {p1, p0, p2}, LM0/p;-><init>(LY9/f;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, LY9/f;->a(Loi/l;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 3

    .line 1
    const/4 p2, 0x2

    .line 2
    const-string v0, "playbackQueueManager"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LY9/f$b;->a:LY9/f;

    .line 8
    .line 9
    iget-object p1, p0, LY9/f;->a:Ljava/lang/String;

    .line 10
    .line 11
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 12
    .line 13
    sget-object p1, LXj/b;->b:LXj/b;

    .line 14
    .line 15
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, LY9/f$b$d;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, p2, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x3

    .line 26
    invoke-static {p1, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    new-instance p1, LW/n;

    .line 30
    .line 31
    invoke-direct {p1, p0, p2}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, LY9/f;->a(Loi/l;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
    .locals 0

    .line 1
    const-string p0, "playbackQueueManager"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
