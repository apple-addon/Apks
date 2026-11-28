.class public final Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/controller/MediaPlayerController;
.implements Landroid/os/Handler$Callback;
.implements Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;
    }
.end annotation


# static fields
.field public static final CAST_MAX_VOLUME:I = 0x14

.field private static final DEVICE_FORWARDED:Ljava/lang/String; = "chromecast"

.field private static final MESSAGE_INITIALIZATION:I = 0x28

.field private static final MESSAGE_NOTIFY_CHROME_CAST_ERROR:I = 0x1c

.field private static final MESSAGE_NOTIFY_CURRENT_ITEM_CHANGED:I = 0x17

.field private static final MESSAGE_NOTIFY_ITEM_ENDED:I = 0x18

.field private static final MESSAGE_NOTIFY_MODE_CHANGE:I = 0x22

.field private static final MESSAGE_NOTIFY_NEW_DEVICE_HAS_CONNECTED:I = 0x20

.field private static final MESSAGE_NOTIFY_PLAYBACK_ENDS:I = 0x1d

.field private static final MESSAGE_NOTIFY_PLAYBACK_ERROR:I = 0x19

.field private static final MESSAGE_NOTIFY_PLAYBACK_STATE_BUFFERING:I = 0x16

.field private static final MESSAGE_NOTIFY_PLAYBACK_STATE_CHANGED:I = 0x15

.field private static final MESSAGE_NOTIFY_PLAYBACK_STATUS_CHANGED:I = 0x1e

.field private static final MESSAGE_NOTIFY_QUEUE_CHANGED:I = 0x14

.field private static final MESSAGE_NOTIFY_QUEUE_ITEMS_ADDED:I = 0x1f

.field private static final MESSAGE_NOTIFY_READY_TO_ADD_CONTINUOUS_PROVIDER:I = 0x21

.field private static final MESSAGE_NOTIFY_REPEAT_MODE_CHANGE:I = 0x1b

.field private static final MESSAGE_NOTIFY_REQUIRES_QUEUE_OVERWRITE:I = 0x23

.field private static final MESSAGE_NOTIFY_SHUFFLE_MODE_CHANGE:I = 0x1a

.field private static final MESSAGE_RESTORE:I = 0x29

.field private static final MESSAGE_RESTORE_FROM_REMOTE_QUEUE:I = 0x24

.field private static final MIN_ITEMS_FOR_RADIO:I = 0xa

.field private static final TAG:Ljava/lang/String; = "CastMediaPlayerController"


# instance fields
.field private castLocalQueueListener:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;

.field private castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

.field private final controllerHandler:Landroid/os/Handler;

.field private final controllerHandlerThread:Landroid/os/HandlerThread;

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private pauseReason:I

.field private pendingProvidersCount:I

.field private playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

.field private playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;


# direct methods
.method public constructor <init>(Landroid/os/Handler;Lorg/json/JSONObject;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pendingProvidersCount:I

    .line 6
    .line 7
    new-instance v1, Landroid/os/HandlerThread;

    .line 8
    .line 9
    const-string v2, "MediaPlayerController:Handler"

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    invoke-direct {v1, v2, v3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandlerThread:Landroid/os/HandlerThread;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 18
    .line 19
    .line 20
    new-instance v2, Landroid/os/Handler;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v2, v1, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 27
    .line 28
    .line 29
    iput-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 37
    .line 38
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 39
    .line 40
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-static {}, Lcom/apple/android/music/playback/player/MediaPlayerContextFactory;->createPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 49
    .line 50
    new-instance v3, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 51
    .line 52
    invoke-direct {v3, v1, v2, p1, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;Landroid/os/Handler;I)V

    .line 53
    .line 54
    .line 55
    iput-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 56
    .line 57
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;

    .line 58
    .line 59
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;I)V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castLocalQueueListener:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 65
    .line 66
    invoke-interface {v1, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V

    .line 67
    .line 68
    .line 69
    new-instance v3, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 70
    .line 71
    new-instance v7, Lcom/apple/android/music/player/mediarouter/cast/CastErrorHandler;

    .line 72
    .line 73
    invoke-direct {v7}, Lcom/apple/android/music/player/mediarouter/cast/CastErrorHandler;-><init>()V

    .line 74
    .line 75
    .line 76
    new-instance v8, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

    .line 77
    .line 78
    invoke-direct {v8}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;-><init>()V

    .line 79
    .line 80
    .line 81
    move-object v6, p0

    .line 82
    move-object v5, p2

    .line 83
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;-><init>(Landroid/content/Context;Lorg/json/JSONObject;Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;Lcom/apple/android/music/player/mediarouter/cast/CastErrorHandler;Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;)V

    .line 84
    .line 85
    .line 86
    iput-object v3, v6, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 87
    .line 88
    iput v0, v6, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pauseReason:I

    .line 89
    .line 90
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pendingProvidersCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pendingProvidersCount:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->handleItemMoved(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->handleItemRemoved(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->handleItemsAdded(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->handleItemsUpdated(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private handleItemMoved(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->getFromIndex()I

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->getToIndex()I

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->getFromIndex()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;->getToIndex()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {v0, p0, v1, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->moveItemInRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private handleItemRemoved(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemRemoved;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemRemoved;->getItemIndex()I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemRemoved;->getItemIndex()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->removeItemFromRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private handleItemsAdded(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getIndex()I

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getNumOfItems()I

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getIndex()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getNumOfItems()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {v0, p0, v1, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->addItemsToRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private handleItemsUpdated(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->isShuffleModeChanged()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getCurrentPlaybackState()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getCurrentPosition()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-wide/16 v0, 0x0

    .line 23
    .line 24
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    if-ne p1, v3, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/4 v3, 0x0

    .line 33
    :goto_1
    invoke-virtual {v2, p0, v0, v1, v3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->replaceRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->isRestoringFromRemoteQueueInProgress()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private isHlsLiveRadio()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    instance-of v1, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    check-cast p0, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getStreamType()Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object v1, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->HLS:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 33
    .line 34
    if-ne p0, v1, :cond_0

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_0
    return v0
.end method

.method private isRestoringFromRemoteQueueInProgress()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pendingProvidersCount:I

    .line 2
    .line 3
    if-lez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method private restoreInternal()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->restoreState()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 28
    .line 29
    invoke-interface {v1, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlayerStateRestored(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method private startRestoringFromRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pendingProvidersCount:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pendingProvidersCount:I

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public canAddToQueueSection()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    const/16 v0, 0xa

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canAddItems(I)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public canAppendToPlaybackQueue()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canAddItems(I)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public canEditPlaybackQueue()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canEdit()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canPrependToPlaybackQueue()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canAddItems(I)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public canSeek()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->canSeek()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSetContinuousPlaybackMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetContinuousPlaybackMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSetCrossFadeMode()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSetRadioLikeState()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSetRepeatMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetRepeatMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSetShuffleMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetShuffleMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSkipToNextItem()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->nextItemIndexForIndex(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v0, -0x1

    .line 14
    if-eq p0, v0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public canSkipToPreviousItem()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-lez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public canSkipToQueueItem()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public checkIsCurrentContentSupported(Z)Z
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_8

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x2

    .line 17
    const/4 v4, 0x0

    .line 18
    if-ne v2, v3, :cond_0

    .line 19
    .line 20
    move v5, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v5, v4

    .line 23
    :goto_0
    const/4 v6, 0x4

    .line 24
    const/4 v7, 0x3

    .line 25
    if-eq v2, v6, :cond_2

    .line 26
    .line 27
    const/4 v6, 0x6

    .line 28
    if-eq v2, v6, :cond_2

    .line 29
    .line 30
    if-eq v2, v7, :cond_2

    .line 31
    .line 32
    const/4 v6, 0x7

    .line 33
    if-ne v2, v6, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v2, v4

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    :goto_1
    move v2, v1

    .line 39
    :goto_2
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_3

    .line 44
    .line 45
    instance-of v8, v0, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 46
    .line 47
    if-eqz v8, :cond_3

    .line 48
    .line 49
    move-object v8, v0

    .line 50
    check-cast v8, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 51
    .line 52
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->isAppleMusicLiveRadio(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-virtual {v8}, Lcom/apple/android/music/playback/model/RadioMediaItem;->isWidevineEncrypted()Z

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    if-nez v0, :cond_8

    .line 65
    .line 66
    if-eqz v8, :cond_3

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_3
    if-nez v5, :cond_4

    .line 70
    .line 71
    if-nez v2, :cond_4

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_4
    invoke-static {}, Lja/B;->a()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_8

    .line 79
    .line 80
    if-eqz p1, :cond_7

    .line 81
    .line 82
    if-eqz v5, :cond_5

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    if-eqz v6, :cond_6

    .line 86
    .line 87
    move v1, v3

    .line 88
    goto :goto_3

    .line 89
    :cond_6
    move v1, v7

    .line 90
    :goto_3
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackNotSupportedException;

    .line 91
    .line 92
    invoke-direct {p1, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackNotSupportedException;-><init>(I)V

    .line 93
    .line 94
    .line 95
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 96
    .line 97
    const/16 v0, 0x19

    .line 98
    .line 99
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 104
    .line 105
    .line 106
    :cond_7
    return v4

    .line 107
    :cond_8
    :goto_4
    return v1
.end method

.method public clearQueueSection()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->clearQueueSection()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getAllQueueItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getAllItems()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getAudioVariant()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public getAvailableTracks()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public getBufferedPosition()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContainerArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerArtworkToken()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getContinuousPlaybackState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContinuousPlaybackMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCrossFadeDuration()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public getCrossFadeMode()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public getCrossFadeState()I
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    return p0
.end method

.method public getCurrentContainerHashId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getPlaybackQueueIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerHashIdAtIndex(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getCurrentContainerIndex()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getPlaybackQueueIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerIndexAtIndex(I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public getCurrentContainerPersistentId()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getPlaybackQueueIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerPersistentIdAtIndex(I)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public getCurrentContainerStoreId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getPlaybackQueueIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerStoreIdAtIndex(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getCurrentContainerType()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getPlaybackQueueIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerTypeAtIndex(I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getPlaybackQueueIndex()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 6
    .line 7
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCurrentPosition()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getCurrentPosition()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getDuration()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    return-wide v0

    .line 20
    :cond_0
    const-wide/16 v0, 0x0

    .line 21
    .line 22
    return-wide v0
.end method

.method public getPlaybackQueueIndex()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getCurrentQueueIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPlaybackQueueItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackQueueRepeatableItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getRepeatableItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPlaybackRate()F
    .locals 0

    .line 1
    const/high16 p0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getCurrentPlaybackState()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;->with(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getQueueHasMultipleContainers()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getQueueHasMultipleContainers()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getQueueItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getRepeatMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getRepeatMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSavedPlaybackPosition()J
    .locals 2

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    return-wide v0
.end method

.method public getShuffleMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getShuffleMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSourceContainerTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getSourceContainerTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getTargetedPlaybackFormat(J)Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getVideoHeight()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getVideoPixelAspectRatio()F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getVideoWidth()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getVocalAttenuationLevel()F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getVocalAttenuationMode()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getVocalAttenuationState()I
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    return p0
.end method

.method public getVolume()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getVolume()F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    const/high16 v0, 0x41a00000    # 20.0f

    .line 10
    .line 11
    mul-float/2addr p0, v0

    .line 12
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p1, Landroid/os/Message;->what:I

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 8
    .line 9
    .line 10
    :cond_0
    iget v0, p1, Landroid/os/Message;->what:I

    .line 11
    .line 12
    const/16 v1, 0x28

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-eq v0, v1, :cond_13

    .line 16
    .line 17
    const/16 v1, 0x29

    .line 18
    .line 19
    if-eq v0, v1, :cond_12

    .line 20
    .line 21
    packed-switch v0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :pswitch_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 29
    .line 30
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->startRestoringFromRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 31
    .line 32
    .line 33
    return v2

    .line 34
    :pswitch_1
    new-instance v0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 35
    .line 36
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Ljava/lang/Throwable;

    .line 39
    .line 40
    const/16 v1, 0x9

    .line 41
    .line 42
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 62
    .line 63
    invoke-interface {v1, p0, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    return v2

    .line 68
    :pswitch_2
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_2

    .line 79
    .line 80
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 85
    .line 86
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;

    .line 89
    .line 90
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_2
    return v2

    .line 95
    :pswitch_3
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 96
    .line 97
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_3

    .line 106
    .line 107
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 112
    .line 113
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 116
    .line 117
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_3
    return v2

    .line 122
    :pswitch_4
    new-instance v0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 123
    .line 124
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast p1, Ljava/lang/Throwable;

    .line 127
    .line 128
    const/4 v1, 0x7

    .line 129
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 133
    .line 134
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_4

    .line 143
    .line 144
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 149
    .line 150
    invoke-interface {v1, p0, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 151
    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_4
    return v2

    .line 155
    :pswitch_5
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 156
    .line 157
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_5

    .line 166
    .line 167
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 172
    .line 173
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 176
    .line 177
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V

    .line 178
    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_5
    return v2

    .line 182
    :pswitch_6
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 183
    .line 184
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-eqz v0, :cond_6

    .line 193
    .line 194
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 199
    .line 200
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackStateUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 201
    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_6
    return v2

    .line 205
    :pswitch_7
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getRepeatMode()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    const/4 v0, 0x2

    .line 210
    if-ne p1, v0, :cond_8

    .line 211
    .line 212
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 213
    .line 214
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 215
    .line 216
    .line 217
    move-result p1

    .line 218
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 219
    .line 220
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->nextItemIndexForIndex(I)I

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    const/4 v0, -0x1

    .line 225
    if-eq p1, v0, :cond_8

    .line 226
    .line 227
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 239
    .line 240
    invoke-interface {v1, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setCurrentIndex(I)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 255
    .line 256
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 261
    .line 262
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 267
    .line 268
    .line 269
    move-result v4

    .line 270
    if-eqz v4, :cond_7

    .line 271
    .line 272
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    check-cast v4, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 277
    .line 278
    invoke-interface {v4, p0, v0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onCurrentItemChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 279
    .line 280
    .line 281
    invoke-interface {v4, p0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V

    .line 282
    .line 283
    .line 284
    goto :goto_6

    .line 285
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 286
    .line 287
    invoke-virtual {p1, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setPlayWhenReady(Z)V

    .line 288
    .line 289
    .line 290
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 291
    .line 292
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 293
    .line 294
    .line 295
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 296
    .line 297
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 298
    .line 299
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->replaceRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 300
    .line 301
    .line 302
    :cond_8
    return v2

    .line 303
    :pswitch_8
    new-instance v0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 304
    .line 305
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 306
    .line 307
    check-cast p1, Ljava/lang/Throwable;

    .line 308
    .line 309
    const/4 v1, 0x5

    .line 310
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 311
    .line 312
    .line 313
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 314
    .line 315
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    if-eqz v1, :cond_9

    .line 324
    .line 325
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 330
    .line 331
    invoke-interface {v1, p0, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 332
    .line 333
    .line 334
    goto :goto_7

    .line 335
    :cond_9
    return v2

    .line 336
    :pswitch_9
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getRepeatMode()I

    .line 337
    .line 338
    .line 339
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 340
    .line 341
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    if-eqz v0, :cond_a

    .line 350
    .line 351
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 356
    .line 357
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getRepeatMode()I

    .line 358
    .line 359
    .line 360
    move-result v1

    .line 361
    invoke-interface {v0, p0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V

    .line 362
    .line 363
    .line 364
    goto :goto_8

    .line 365
    :cond_a
    return v2

    .line 366
    :pswitch_a
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getShuffleMode()I

    .line 367
    .line 368
    .line 369
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 370
    .line 371
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    :goto_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    if-eqz v0, :cond_b

    .line 380
    .line 381
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 386
    .line 387
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getShuffleMode()I

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    invoke-interface {v0, p0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V

    .line 392
    .line 393
    .line 394
    goto :goto_9

    .line 395
    :cond_b
    return v2

    .line 396
    :pswitch_b
    new-instance v0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 397
    .line 398
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 399
    .line 400
    check-cast p1, Ljava/lang/Throwable;

    .line 401
    .line 402
    const/4 v1, 0x3

    .line 403
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 404
    .line 405
    .line 406
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 407
    .line 408
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 409
    .line 410
    .line 411
    move-result-object p1

    .line 412
    :goto_a
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    if-eqz v1, :cond_c

    .line 417
    .line 418
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 423
    .line 424
    invoke-interface {v1, p0, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 425
    .line 426
    .line 427
    goto :goto_a

    .line 428
    :cond_c
    return v2

    .line 429
    :pswitch_c
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 430
    .line 431
    .line 432
    move-result-object p1

    .line 433
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 441
    .line 442
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 447
    .line 448
    .line 449
    move-result v1

    .line 450
    if-eqz v1, :cond_d

    .line 451
    .line 452
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 457
    .line 458
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 459
    .line 460
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getCurrentPosition()J

    .line 461
    .line 462
    .line 463
    move-result-wide v3

    .line 464
    invoke-interface {v1, p0, p1, v3, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onItemEnded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V

    .line 465
    .line 466
    .line 467
    goto :goto_b

    .line 468
    :cond_d
    return v2

    .line 469
    :pswitch_d
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 470
    .line 471
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 472
    .line 473
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 474
    .line 475
    invoke-interface {v1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 480
    .line 481
    invoke-interface {v1, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 486
    .line 487
    invoke-interface {v3, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setCurrentIndex(I)V

    .line 488
    .line 489
    .line 490
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 491
    .line 492
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 493
    .line 494
    .line 495
    move-result-object p1

    .line 496
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 497
    .line 498
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 499
    .line 500
    .line 501
    move-result-object v3

    .line 502
    :goto_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 503
    .line 504
    .line 505
    move-result v4

    .line 506
    if-eqz v4, :cond_e

    .line 507
    .line 508
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v4

    .line 512
    check-cast v4, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 513
    .line 514
    invoke-interface {v4, p0, v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onCurrentItemChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 515
    .line 516
    .line 517
    invoke-interface {v4, p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V

    .line 518
    .line 519
    .line 520
    goto :goto_c

    .line 521
    :cond_e
    return v2

    .line 522
    :pswitch_e
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 523
    .line 524
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 525
    .line 526
    .line 527
    move-result-object p1

    .line 528
    :goto_d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 529
    .line 530
    .line 531
    move-result v0

    .line 532
    if-eqz v0, :cond_f

    .line 533
    .line 534
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 539
    .line 540
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 541
    .line 542
    invoke-virtual {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isBuffering()Z

    .line 543
    .line 544
    .line 545
    move-result v1

    .line 546
    invoke-interface {v0, p0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onBufferingStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Z)V

    .line 547
    .line 548
    .line 549
    goto :goto_d

    .line 550
    :cond_f
    return v2

    .line 551
    :pswitch_f
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 552
    .line 553
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 558
    .line 559
    .line 560
    move-result v1

    .line 561
    if-eqz v1, :cond_10

    .line 562
    .line 563
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v1

    .line 567
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 568
    .line 569
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 570
    .line 571
    iget v4, p1, Landroid/os/Message;->arg2:I

    .line 572
    .line 573
    invoke-interface {v1, p0, v3, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V

    .line 574
    .line 575
    .line 576
    goto :goto_e

    .line 577
    :cond_10
    return v2

    .line 578
    :pswitch_10
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 579
    .line 580
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 581
    .line 582
    .line 583
    move-result-object p1

    .line 584
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 585
    .line 586
    .line 587
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 588
    .line 589
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 594
    .line 595
    .line 596
    move-result v1

    .line 597
    if-eqz v1, :cond_11

    .line 598
    .line 599
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 604
    .line 605
    invoke-interface {v1, p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V

    .line 606
    .line 607
    .line 608
    goto :goto_f

    .line 609
    :cond_11
    return v2

    .line 610
    :cond_12
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->restoreInternal()V

    .line 611
    .line 612
    .line 613
    :cond_13
    return v2

    .line 614
    nop

    .line 615
    :pswitch_data_0
    .packed-switch 0x14
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public isAssistantQueue()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isAssistantQueue()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isBuffering()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isBuffering()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isLiveStream()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->isHlsLiveRadio()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public isLiveStreaming()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->isLiveStream()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public isMute()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isMute()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public moveQueueItemWithId(JJI)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface/range {p0 .. p5}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->moveItemWithId(JJI)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public notifyBuffering()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x16

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public notifyCurrentItemChanged(II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x17

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1, p2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public notifyError(ILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;

    .line 4
    .line 5
    invoke-direct {v0, p2, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;-><init>(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    const/16 p1, 0x1c

    .line 9
    .line 10
    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public notifyInitComplete()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x29

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public notifyPlaybackStateChanged(II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x15

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1, p2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public notifyPlaybackStatusUpdated()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x1e

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public notifyRequiresQueueOverwrite()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x23

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSessionSuspended()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->onSessionSuspended()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public pause()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pauseReason:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->pause()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->stop()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pauseReason:I

    .line 18
    .line 19
    return-void
.end method

.method public play()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->play()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V
    .locals 1

    const/4 v0, -0x1

    .line 3
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V
    .locals 1

    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    move-result p4

    const/4 v0, 0x3

    if-ne p4, v0, :cond_0

    .line 5
    move-object p2, p1

    check-cast p2, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    const/16 p4, 0xa

    .line 6
    invoke-virtual {p2, p4}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->setMinItemsToMaintain(I)V

    .line 7
    const-string p4, "chromecast"

    invoke-virtual {p2, p4}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->setDeviceForwarded(Ljava/lang/String;)V

    const/4 p2, 0x1

    .line 8
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    move-result p4

    const/4 v0, 0x6

    if-ne p4, v0, :cond_1

    const/4 p2, 0x2

    .line 9
    :cond_1
    iget-object p4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    invoke-virtual {p4, p3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setPlayWhenReady(Z)V

    .line 10
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V

    return-void
.end method

.method public release()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->release()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castLocalQueueListener:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController$CastLocalQueueListener;

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->removeListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->release()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Set;->clear()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public removeQueueItemWithId(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->removeItemWithId(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public restoreFromRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x24

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public restoreState(ZZ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x29

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public seekToPosition(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->seekToPosition(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public sendBag()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->sendBag()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setContinuousPlaybackState(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setContinuousPlaybackState(Z)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setContinuousPlayback(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setCrossFadeDuration(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setCrossFadeState(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setItemPositionProvider(Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setLyricsDisplayed(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setLyricsDisplayed(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setMediaAssetCacheUpdateWhenReady()V
    .locals 0

    .line 1
    return-void
.end method

.method public setMute(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setMute(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setPauseReason(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pauseReason:I

    .line 2
    .line 3
    return-void
.end method

.method public setQueueUpcomingItemsMaxCount(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setUpcomingItemsMaxCount(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRadioLikeState(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setRepeatMode(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setRepeatMode(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setRepeatMode(I)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 12
    .line 13
    const/16 p1, 0x1b

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setShuffleMode(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setShuffleMode(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setTimedTextTrackSelection(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setVideoOutputSurface(Landroid/view/Surface;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setVocalAttenuationLevel(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public setVocalAttenuationMode(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setVolume(Ljava/lang/Float;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setVolume(F)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public skipToNextItem()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->skipToNextItem()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public skipToPreviousItem()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->skipToPreviousItem()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public skipToQueueItemWithId(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 13
    .line 14
    invoke-interface {p2, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setCurrentIndex(I)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->skipToItemAtIndex(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->castRemoteClient:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->stop()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->pauseReason:I

    .line 8
    .line 9
    return-void
.end method
