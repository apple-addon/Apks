.class public final Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;
.implements Lcom/apple/android/music/playback/player/metadata/MetadataHandler$Listener;
.implements Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;
.implements Landroid/os/Handler$Callback;
.implements Ljava/util/concurrent/ThreadFactory;


# static fields
.field public static final INVALIDATE_TO_KEEP_STATIC_PROVIDER_ID:I = 0x80

.field public static final INVALIDATE_WHEN_AUDIO_QUALITY_CHANGES:I = 0x40

.field public static final INVALIDATE_WHEN_AUTOPLAY_MODE_CHANGES:I = 0x10

.field public static final INVALIDATE_WHEN_PROVIDER_UPDATES:I = 0x20

.field public static final INVALIDATE_WHEN_REPEAT_MODE_CHANGES:I = 0x8

.field public static final INVALIDATE_WITH_INSERT_ACTIONS:I = 0x4

.field public static final INVALIDATE_WITH_MOVE_ACTIONS:I = 0x1

.field public static final INVALIDATE_WITH_REMOVE_ACTIONS:I = 0x2

.field public static final INVALIDATION_POLICY_ALL:I = 0x7f

.field public static final INVALIDATION_POLICY_NONE:I = 0x0

.field private static final LOAD_CONDITION_TIMEOUT:J = 0x7d0L

.field private static final MAX_CACHED_ITEMS:I = 0x100

.field private static final MAX_UPCOMING_ITEMS:I = 0x64

.field private static final MESSAGE_ADD_ITEMS:I = 0x1

.field private static final MESSAGE_HANDLE_AUDIO_QUALITY_CHANGED:I = 0x1c

.field private static final MESSAGE_HANDLE_CONTENT_RESTRICTIONS_CHANGED:I = 0x8

.field private static final MESSAGE_HANDLE_DYNAMIC_PROVIDER_ITEMS_UPDATE:I = 0x1d

.field private static final MESSAGE_LOAD_STATE:I = 0x9

.field private static final MESSAGE_MOVE_ITEM:I = 0x3

.field private static final MESSAGE_NOTIFY_ITEMS_ADDED:I = 0xf

.field private static final MESSAGE_NOTIFY_ITEM_METADATA_CHANGED:I = 0x13

.field private static final MESSAGE_NOTIFY_MODE_CHANGED:I = 0x1b

.field private static final MESSAGE_NOTIFY_PROVIDER_ERROR:I = 0x14

.field private static final MESSAGE_NOTIFY_QUEUE_CHANGED:I = 0xd

.field private static final MESSAGE_NOTIFY_QUEUE_ERROR:I = 0x15

.field private static final MESSAGE_NOTIFY_QUEUE_UPDATED:I = 0xe

.field private static final MESSAGE_NOTIFY_READY_TO_ADD_CONTINUOUS_PROVIDER:I = 0x16

.field private static final MESSAGE_NOTIFY_REPEAT_MODE_CHANGED:I = 0x10

.field private static final MESSAGE_NOTIFY_SHUFFLE_MODE_CHANGED:I = 0x11

.field private static final MESSAGE_NOTIFY_TIMELINE_INVALIDATED:I = 0x12

.field private static final MESSAGE_PREPARE_PROVIDER:I = 0x18

.field private static final MESSAGE_REMOVE_ITEM:I = 0x2

.field private static final MESSAGE_REMOVE_PROVIDER:I = 0x19

.field private static final MESSAGE_RESET_PROVIDER_DATA:I = 0x17

.field private static final MESSAGE_SAVE_ITEMS:I = 0xb

.field private static final MESSAGE_SAVE_PROPERTIES:I = 0xa

.field private static final MESSAGE_SET_CONTINUOUS_PLAYBACK_MODE:I = 0x1a

.field private static final MESSAGE_SET_RADIO_LIKE_STATE:I = 0x6

.field private static final MESSAGE_SET_REPEAT_MODE:I = 0x4

.field private static final MESSAGE_SET_SHUFFLE_MODE:I = 0x5

.field private static final MESSAGE_UPDATE_PROVIDER_ITEMS:I = 0x7

.field private static final MESSAGE_UPDATE_PROVIDER_METADATA:I = 0xc

.field private static final QUEUE_ARRAY_CREATION_THRESHOLD:I = 0x64

.field private static final STATIC_PROVIDER_ID_FOR_WRANGLER:I = 0x7ffffffe

.field private static final TAG:Ljava/lang/String; = "PlaybackQueueManager"


# instance fields
.field private accountFlagsRefreshed:Z

.field private allItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation
.end field

.field private autoPlayCancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

.field private continuousPlaybackMode:I

.field private continuousPlaybackModeForNextQueue:I

.field private currentIndex:I

.field private databaseHelper:Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;

.field private final eventHandler:Landroid/os/Handler;

.field private final invalidationPolicy:I

.field private itemCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation
.end field

.field private lastAutoPlaySeededId:Ljava/lang/String;

.field private volatile lastInsertionType:I

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private final loadCondition:Landroid/os/ConditionVariable;

.field private mappedIds:Landroid/util/LongSparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LongSparseArray<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private maxUpcomingItemsCount:I

.field private pendingProviders:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/util/Pair<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private final persistenceHelper:Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;

.field private final playbackStoreConfig:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private final playerHandler:Landroid/os/Handler;

.field private final providerExecutorService:Ljava/util/concurrent/ExecutorService;

.field private final providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

.field private providersById:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            ">;"
        }
    .end annotation
.end field

.field private providersToRestore:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            ">;"
        }
    .end annotation
.end field

.field private queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

.field private queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

.field private queueSectionBeforeShuffle:Landroid/util/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

.field private queueUUID:Ljava/util/UUID;

.field private repeatMode:I

.field private shuffleMode:I

.field private softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

.field private sourceContainerTitle:Ljava/lang/String;

.field private upcomingItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation
.end field

.field private final workHandler:Landroid/os/Handler;

.field private final workHandlerThread:Landroid/os/HandlerThread;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;Landroid/os/Handler;)V
    .locals 1

    const/16 v0, 0x7f

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;Landroid/os/Handler;I)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;Landroid/os/Handler;I)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lastInsertionType:I

    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->autoPlayCancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playbackStoreConfig:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 7
    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->addListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V

    .line 8
    iput p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    .line 9
    new-instance p4, Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;

    invoke-direct {p4, p1}, Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    iput-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->databaseHelper:Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;

    .line 10
    new-instance p4, Landroid/os/HandlerThread;

    const-string v2, "PlaybackQueueManager:Handler"

    const/16 v3, 0xa

    invoke-direct {p4, v2, v3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    iput-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandlerThread:Landroid/os/HandlerThread;

    .line 11
    invoke-virtual {p4}, Ljava/lang/Thread;->start()V

    .line 12
    new-instance v2, Landroid/os/Handler;

    invoke-virtual {p4}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object p4

    invoke-direct {v2, p4, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 13
    invoke-static {p0}, Ljava/util/concurrent/Executors;->newCachedThreadPool(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p4

    iput-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 14
    new-instance p4, Landroid/os/Handler;

    invoke-virtual {p2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p4, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerHandler:Landroid/os/Handler;

    .line 15
    new-instance p2, Landroid/os/Handler;

    invoke-virtual {p3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object p3

    invoke-direct {p2, p3, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 16
    new-instance p2, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {p2}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 17
    new-instance p2, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 p3, -0x1

    .line 18
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    .line 19
    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    new-instance p2, Landroid/os/ConditionVariable;

    invoke-direct {p2}, Landroid/os/ConditionVariable;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->loadCondition:Landroid/os/ConditionVariable;

    .line 21
    new-instance p2, Lcom/apple/android/music/playback/util/LongArrayList;

    invoke-direct {p2}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 22
    new-instance p2, Lcom/apple/android/music/playback/util/LongArrayList;

    invoke-direct {p2}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 23
    new-instance p2, Landroid/util/SparseArray;

    invoke-direct {p2}, Landroid/util/SparseArray;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 24
    new-instance p2, Landroid/util/LruCache;

    const/16 v2, 0x100

    invoke-direct {p2, v2}, Landroid/util/LruCache;-><init>(I)V

    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    const/16 p2, 0x64

    .line 25
    iput p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->maxUpcomingItemsCount:I

    .line 26
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 27
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 28
    iput p3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 29
    iput v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->repeatMode:I

    .line 30
    iput v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    const/4 p2, 0x1

    .line 31
    iput p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 32
    new-instance p2, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;

    invoke-direct {p2, p1, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;)V

    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->persistenceHelper:Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;

    .line 33
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->pendingProviders:Landroid/util/SparseArray;

    .line 34
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 35
    new-instance p1, Landroid/util/LongSparseArray;

    const/4 p2, 0x4

    invoke-direct {p1, p2}, Landroid/util/LongSparseArray;-><init>(I)V

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->mappedIds:Landroid/util/LongSparseArray;

    .line 36
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueUUID:Ljava/util/UUID;

    .line 37
    new-instance p1, Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    invoke-direct {p1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 38
    new-instance p1, Landroid/util/Pair;

    invoke-direct {p1, p4, p4}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionBeforeShuffle:Landroid/util/Pair;

    .line 39
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->refreshAccountFlags()V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lambda$refreshAccountFlags$0(Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private addItemsInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getStartItemIndex()I

    .line 11
    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 14
    .line 15
    .line 16
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getInsertionNotificationMode()I

    .line 17
    .line 18
    .line 19
    monitor-enter p0

    .line 20
    :try_start_0
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->canAddItems(I)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x1

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    invoke-interface {v0, v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->release(Z)V

    .line 28
    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    goto/16 :goto_11

    .line 34
    .line 35
    :cond_0
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_1

    .line 40
    .line 41
    invoke-interface {v0, v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->release(Z)V

    .line 42
    .line 43
    .line 44
    monitor-exit p0

    .line 45
    return-void

    .line 46
    :cond_1
    iget-object v5, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 47
    .line 48
    invoke-virtual {v5}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_2

    .line 53
    .line 54
    move v5, v4

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    move v5, v2

    .line 57
    :goto_0
    new-instance v6, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 58
    .line 59
    invoke-direct {v6}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 60
    .line 61
    .line 62
    iget-object v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 63
    .line 64
    new-instance v8, Lcom/apple/android/music/playback/queue/e;

    .line 65
    .line 66
    invoke-direct {v8, v6}, Lcom/apple/android/music/playback/queue/e;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 67
    .line 68
    .line 69
    invoke-direct {v1, v7, v8}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->enumSparseArray(Landroid/util/SparseArray;Lw2/a;)V

    .line 70
    .line 71
    .line 72
    const/16 v7, 0x15

    .line 73
    .line 74
    const/4 v8, 0x0

    .line 75
    if-ne v5, v4, :cond_3

    .line 76
    .line 77
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    if-le v9, v4, :cond_3

    .line 82
    .line 83
    iget v9, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 84
    .line 85
    iget-object v10, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 86
    .line 87
    invoke-virtual {v10}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    sub-int/2addr v10, v4

    .line 92
    if-ge v9, v10, :cond_3

    .line 93
    .line 94
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isDynamic()Z

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    if-nez v9, :cond_3

    .line 99
    .line 100
    iget-object v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 101
    .line 102
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 103
    .line 104
    .line 105
    iget-object v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 106
    .line 107
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 108
    .line 109
    .line 110
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isDynamic()Z

    .line 111
    .line 112
    .line 113
    invoke-interface {v0, v8}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->release(Z)V

    .line 114
    .line 115
    .line 116
    iget-object v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 117
    .line 118
    new-instance v3, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;

    .line 119
    .line 120
    iget-object v5, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 121
    .line 122
    invoke-virtual {v5}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    iget v6, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 127
    .line 128
    sub-int/2addr v5, v6

    .line 129
    sub-int/2addr v5, v4

    .line 130
    invoke-direct {v3, v0, v5}, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2, v7, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 138
    .line 139
    .line 140
    monitor-exit p0

    .line 141
    return-void

    .line 142
    :cond_3
    invoke-direct {v1, v5, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->adjustProviderStartIndexIfNeeded(ILcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getStartItemIndex()I

    .line 146
    .line 147
    .line 148
    move-result v9

    .line 149
    invoke-direct {v1, v0, v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shouldShuffle(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)Z

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    if-eqz v10, :cond_4

    .line 154
    .line 155
    new-instance v10, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;

    .line 156
    .line 157
    invoke-direct {v10, v9, v3}, Lcom/apple/android/music/playback/queue/ShuffledPlaybackQueueIndexGenerator;-><init>(II)V

    .line 158
    .line 159
    .line 160
    move v9, v8

    .line 161
    goto :goto_1

    .line 162
    :cond_4
    new-instance v10, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;

    .line 163
    .line 164
    invoke-direct {v10, v3}, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;-><init>(I)V

    .line 165
    .line 166
    .line 167
    :goto_1
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;->nextIndex()I

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    const/4 v12, -0x1

    .line 172
    const/4 v13, 0x5

    .line 173
    if-eq v5, v4, :cond_5

    .line 174
    .line 175
    if-ne v5, v13, :cond_7

    .line 176
    .line 177
    :cond_5
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getStartItemIndex()I

    .line 178
    .line 179
    .line 180
    move-result v14

    .line 181
    if-ne v14, v12, :cond_6

    .line 182
    .line 183
    move v14, v11

    .line 184
    goto :goto_2

    .line 185
    :cond_6
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getStartItemIndex()I

    .line 186
    .line 187
    .line 188
    move-result v14

    .line 189
    :goto_2
    invoke-direct {v1, v0, v14}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->checkAssetAvailability(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)Z

    .line 190
    .line 191
    .line 192
    move-result v15

    .line 193
    if-nez v15, :cond_7

    .line 194
    .line 195
    invoke-interface {v0, v14}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-direct {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->composeAssetInfo(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Landroid/os/Bundle;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-interface {v0, v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->release(Z)V

    .line 204
    .line 205
    .line 206
    iget-object v3, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 207
    .line 208
    new-instance v4, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 209
    .line 210
    const-string v5, "Network is unreachable with current settings"

    .line 211
    .line 212
    invoke-direct {v4, v5, v2}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 213
    .line 214
    .line 215
    invoke-static {v0, v4}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    const/16 v2, 0x14

    .line 220
    .line 221
    invoke-virtual {v3, v2, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 226
    .line 227
    .line 228
    monitor-exit p0

    .line 229
    return-void

    .line 230
    :cond_7
    const/4 v14, 0x7

    .line 231
    if-eq v5, v4, :cond_8

    .line 232
    .line 233
    if-eq v5, v13, :cond_8

    .line 234
    .line 235
    if-ne v5, v14, :cond_9

    .line 236
    .line 237
    :cond_8
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 238
    .line 239
    .line 240
    move-result v15

    .line 241
    invoke-direct {v1, v3, v5, v15}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->resetQueue(III)V

    .line 242
    .line 243
    .line 244
    :cond_9
    const/4 v15, 0x6

    .line 245
    if-eq v5, v4, :cond_b

    .line 246
    .line 247
    if-eq v5, v13, :cond_b

    .line 248
    .line 249
    if-ne v5, v15, :cond_a

    .line 250
    .line 251
    goto :goto_3

    .line 252
    :cond_a
    move v13, v8

    .line 253
    goto :goto_4

    .line 254
    :cond_b
    :goto_3
    move v13, v4

    .line 255
    :goto_4
    if-nez v13, :cond_c

    .line 256
    .line 257
    if-ne v5, v14, :cond_d

    .line 258
    .line 259
    :cond_c
    iput-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 260
    .line 261
    :cond_d
    const/4 v7, 0x3

    .line 262
    move/from16 v16, v4

    .line 263
    .line 264
    const/4 v4, 0x4

    .line 265
    const/4 v14, 0x2

    .line 266
    const/16 v12, 0xa

    .line 267
    .line 268
    if-eq v5, v14, :cond_13

    .line 269
    .line 270
    if-eq v5, v7, :cond_12

    .line 271
    .line 272
    if-eq v5, v4, :cond_11

    .line 273
    .line 274
    if-eq v5, v15, :cond_10

    .line 275
    .line 276
    if-eq v5, v12, :cond_e

    .line 277
    .line 278
    move/from16 v18, v4

    .line 279
    .line 280
    iget-object v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 281
    .line 282
    invoke-virtual {v4}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 283
    .line 284
    .line 285
    move-result v4

    .line 286
    goto :goto_7

    .line 287
    :cond_e
    move/from16 v18, v4

    .line 288
    .line 289
    iget-object v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 290
    .line 291
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->isEmpty()Z

    .line 292
    .line 293
    .line 294
    move-result v4

    .line 295
    if-eqz v4, :cond_f

    .line 296
    .line 297
    iget v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 298
    .line 299
    :goto_5
    add-int/lit8 v4, v4, 0x1

    .line 300
    .line 301
    goto :goto_7

    .line 302
    :cond_f
    iget-object v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 303
    .line 304
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->getEndIndex()I

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    goto :goto_5

    .line 309
    :cond_10
    move/from16 v18, v4

    .line 310
    .line 311
    iget v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 312
    .line 313
    goto :goto_7

    .line 314
    :cond_11
    move/from16 v18, v4

    .line 315
    .line 316
    iget v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 317
    .line 318
    goto :goto_7

    .line 319
    :cond_12
    move/from16 v18, v4

    .line 320
    .line 321
    iget v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 322
    .line 323
    goto :goto_5

    .line 324
    :cond_13
    move/from16 v18, v4

    .line 325
    .line 326
    iget-object v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 327
    .line 328
    invoke-virtual {v4}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 329
    .line 330
    .line 331
    move-result v4

    .line 332
    iget-object v14, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 333
    .line 334
    invoke-virtual {v14}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 335
    .line 336
    .line 337
    move-result v14

    .line 338
    add-int/lit8 v14, v14, -0x1

    .line 339
    .line 340
    :goto_6
    if-lez v14, :cond_15

    .line 341
    .line 342
    iget-object v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 343
    .line 344
    invoke-virtual {v7, v14}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 345
    .line 346
    .line 347
    move-result-wide v19

    .line 348
    invoke-static/range {v19 .. v20}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 349
    .line 350
    .line 351
    move-result v7

    .line 352
    iget-object v12, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 353
    .line 354
    invoke-virtual {v12, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v7

    .line 358
    check-cast v7, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 359
    .line 360
    if-eqz v7, :cond_14

    .line 361
    .line 362
    invoke-interface {v7}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 363
    .line 364
    .line 365
    move-result v7

    .line 366
    if-eq v7, v15, :cond_14

    .line 367
    .line 368
    add-int/lit8 v4, v14, 0x1

    .line 369
    .line 370
    goto :goto_7

    .line 371
    :cond_14
    add-int/lit8 v14, v14, -0x1

    .line 372
    .line 373
    const/4 v7, 0x3

    .line 374
    const/16 v12, 0xa

    .line 375
    .line 376
    goto :goto_6

    .line 377
    :cond_15
    :goto_7
    iget-object v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 378
    .line 379
    invoke-virtual {v7}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 380
    .line 381
    .line 382
    move-result v7

    .line 383
    invoke-static {v4, v7}, Ljava/lang/Math;->min(II)I

    .line 384
    .line 385
    .line 386
    move-result v4

    .line 387
    invoke-static {v4, v8}, Ljava/lang/Math;->max(II)I

    .line 388
    .line 389
    .line 390
    move-result v4

    .line 391
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 392
    .line 393
    .line 394
    move-result v7

    .line 395
    iget-object v12, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 396
    .line 397
    invoke-virtual {v12, v7, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    iget-object v12, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 401
    .line 402
    invoke-virtual {v12}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 403
    .line 404
    .line 405
    move-result v14

    .line 406
    add-int/2addr v14, v3

    .line 407
    invoke-virtual {v12, v14}, Lcom/apple/android/music/playback/util/LongArrayList;->ensureCapacity(I)V

    .line 408
    .line 409
    .line 410
    move v14, v4

    .line 411
    :goto_8
    const/4 v12, -0x1

    .line 412
    if-eq v11, v12, :cond_16

    .line 413
    .line 414
    invoke-static {v7, v11}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueId(II)J

    .line 415
    .line 416
    .line 417
    move-result-wide v11

    .line 418
    iget-object v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 419
    .line 420
    invoke-virtual {v8, v14, v11, v12}, Lcom/apple/android/music/playback/util/LongArrayList;->add(IJ)V

    .line 421
    .line 422
    .line 423
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;->nextIndex()I

    .line 424
    .line 425
    .line 426
    move-result v11

    .line 427
    add-int/lit8 v14, v14, 0x1

    .line 428
    .line 429
    const/4 v8, 0x0

    .line 430
    goto :goto_8

    .line 431
    :cond_16
    if-ne v2, v15, :cond_18

    .line 432
    .line 433
    const/4 v12, -0x1

    .line 434
    if-ne v9, v12, :cond_17

    .line 435
    .line 436
    move v9, v4

    .line 437
    goto :goto_9

    .line 438
    :cond_17
    add-int/2addr v9, v4

    .line 439
    :goto_9
    iget-object v3, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 440
    .line 441
    invoke-virtual {v3}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 442
    .line 443
    .line 444
    move-result v3

    .line 445
    :cond_18
    if-nez v13, :cond_19

    .line 446
    .line 447
    const/4 v8, 0x7

    .line 448
    if-ne v5, v8, :cond_1b

    .line 449
    .line 450
    :cond_19
    invoke-direct {v1, v9, v3}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->adjustStartIndex(II)I

    .line 451
    .line 452
    .line 453
    move-result v8

    .line 454
    iput v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 455
    .line 456
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getGlobalShuffleMode()I

    .line 457
    .line 458
    .line 459
    move-result v8

    .line 460
    const/4 v12, -0x1

    .line 461
    if-eq v8, v12, :cond_1a

    .line 462
    .line 463
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getGlobalShuffleMode()I

    .line 464
    .line 465
    .line 466
    move-result v8

    .line 467
    iput v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 468
    .line 469
    :cond_1a
    iget-object v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 470
    .line 471
    invoke-virtual {v8}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->reset()V

    .line 472
    .line 473
    .line 474
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerTitle()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v8

    .line 478
    iput-object v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sourceContainerTitle:Ljava/lang/String;

    .line 479
    .line 480
    :cond_1b
    invoke-direct {v1, v0, v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shouldShuffle(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)Z

    .line 481
    .line 482
    .line 483
    move-result v8

    .line 484
    if-eqz v8, :cond_1c

    .line 485
    .line 486
    iget-object v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 487
    .line 488
    invoke-virtual {v8}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 489
    .line 490
    .line 491
    move-result v9

    .line 492
    add-int/2addr v9, v3

    .line 493
    invoke-virtual {v8, v9}, Lcom/apple/android/music/playback/util/LongArrayList;->ensureCapacity(I)V

    .line 494
    .line 495
    .line 496
    new-instance v8, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;

    .line 497
    .line 498
    invoke-direct {v8, v3}, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;-><init>(I)V

    .line 499
    .line 500
    .line 501
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;->nextIndex()I

    .line 502
    .line 503
    .line 504
    move-result v9

    .line 505
    iget-object v10, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 506
    .line 507
    invoke-virtual {v10}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 508
    .line 509
    .line 510
    move-result v10

    .line 511
    invoke-static {v4, v10}, Ljava/lang/Math;->min(II)I

    .line 512
    .line 513
    .line 514
    move-result v10

    .line 515
    const/4 v11, 0x0

    .line 516
    invoke-static {v10, v11}, Ljava/lang/Math;->max(II)I

    .line 517
    .line 518
    .line 519
    move-result v10

    .line 520
    :goto_a
    const/4 v12, -0x1

    .line 521
    if-eq v9, v12, :cond_1c

    .line 522
    .line 523
    invoke-static {v7, v9}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueId(II)J

    .line 524
    .line 525
    .line 526
    move-result-wide v11

    .line 527
    iget-object v9, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 528
    .line 529
    invoke-virtual {v9, v10, v11, v12}, Lcom/apple/android/music/playback/util/LongArrayList;->add(IJ)V

    .line 530
    .line 531
    .line 532
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;->nextIndex()I

    .line 533
    .line 534
    .line 535
    move-result v9

    .line 536
    add-int/lit8 v10, v10, 0x1

    .line 537
    .line 538
    goto :goto_a

    .line 539
    :cond_1c
    const/16 v7, 0xa

    .line 540
    .line 541
    if-eq v5, v7, :cond_1e

    .line 542
    .line 543
    const/4 v7, 0x3

    .line 544
    if-ne v5, v7, :cond_1d

    .line 545
    .line 546
    goto :goto_b

    .line 547
    :cond_1d
    const/4 v11, 0x0

    .line 548
    goto :goto_c

    .line 549
    :cond_1e
    :goto_b
    move/from16 v11, v16

    .line 550
    .line 551
    :goto_c
    const/4 v7, 0x0

    .line 552
    if-eqz v11, :cond_1f

    .line 553
    .line 554
    iget-object v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 555
    .line 556
    invoke-virtual {v8, v4, v3}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->onItemsAdded(II)V

    .line 557
    .line 558
    .line 559
    iget v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 560
    .line 561
    move/from16 v9, v16

    .line 562
    .line 563
    if-ne v8, v9, :cond_1f

    .line 564
    .line 565
    const/4 v8, 0x0

    .line 566
    iput v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 567
    .line 568
    iget-object v9, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 569
    .line 570
    invoke-interface {v9, v8}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->setShuffleMode(I)V

    .line 571
    .line 572
    .line 573
    iget v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 574
    .line 575
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 576
    .line 577
    .line 578
    move-result-object v8

    .line 579
    invoke-virtual {v1, v8, v7, v7}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sendModeChangeMessage(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 580
    .line 581
    .line 582
    new-instance v8, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 583
    .line 584
    invoke-direct {v8}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>()V

    .line 585
    .line 586
    .line 587
    iput-object v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 588
    .line 589
    new-instance v8, Landroid/util/Pair;

    .line 590
    .line 591
    const/16 v17, -0x1

    .line 592
    .line 593
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 594
    .line 595
    .line 596
    move-result-object v9

    .line 597
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 598
    .line 599
    .line 600
    move-result-object v10

    .line 601
    invoke-direct {v8, v9, v10}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 602
    .line 603
    .line 604
    iput-object v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionBeforeShuffle:Landroid/util/Pair;

    .line 605
    .line 606
    :cond_1f
    iput-object v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 607
    .line 608
    iget v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 609
    .line 610
    sub-int v8, v4, v8

    .line 611
    .line 612
    iget v9, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->maxUpcomingItemsCount:I

    .line 613
    .line 614
    if-gt v8, v9, :cond_20

    .line 615
    .line 616
    iput-object v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 617
    .line 618
    :cond_20
    const/4 v8, 0x0

    .line 619
    invoke-interface {v0, v8}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 620
    .line 621
    .line 622
    move-result-object v7

    .line 623
    if-eqz v7, :cond_21

    .line 624
    .line 625
    invoke-interface {v7}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 626
    .line 627
    .line 628
    move-result v7

    .line 629
    goto :goto_d

    .line 630
    :cond_21
    const/4 v7, 0x0

    .line 631
    :goto_d
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getInsertionNotificationMode()I

    .line 632
    .line 633
    .line 634
    move-result v8

    .line 635
    new-instance v9, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 636
    .line 637
    invoke-direct {v9}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;-><init>()V

    .line 638
    .line 639
    .line 640
    invoke-virtual {v9, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setInsertionType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 641
    .line 642
    .line 643
    move-result-object v9

    .line 644
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 645
    .line 646
    .line 647
    move-result v10

    .line 648
    invoke-virtual {v9, v10}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setContainerType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 649
    .line 650
    .line 651
    move-result-object v9

    .line 652
    invoke-virtual {v9, v7}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setItemType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 653
    .line 654
    .line 655
    move-result-object v9

    .line 656
    invoke-virtual {v9, v8}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 657
    .line 658
    .line 659
    move-result-object v9

    .line 660
    invoke-virtual {v9}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 661
    .line 662
    .line 663
    move-result-object v9

    .line 664
    iget-object v10, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 665
    .line 666
    const/16 v12, 0xf

    .line 667
    .line 668
    invoke-virtual {v10, v12, v9}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 669
    .line 670
    .line 671
    move-result-object v9

    .line 672
    invoke-virtual {v9}, Landroid/os/Message;->sendToTarget()V

    .line 673
    .line 674
    .line 675
    const/16 v9, 0xe

    .line 676
    .line 677
    const/16 v10, 0x12

    .line 678
    .line 679
    const/4 v12, 0x7

    .line 680
    if-nez v13, :cond_24

    .line 681
    .line 682
    if-ne v5, v12, :cond_22

    .line 683
    .line 684
    goto :goto_e

    .line 685
    :cond_22
    iget v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    .line 686
    .line 687
    and-int/lit8 v2, v2, 0x4

    .line 688
    .line 689
    if-eqz v2, :cond_23

    .line 690
    .line 691
    iget-object v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 692
    .line 693
    invoke-virtual {v2, v10}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 694
    .line 695
    .line 696
    move-result-object v2

    .line 697
    invoke-virtual {v2}, Landroid/os/Message;->sendToTarget()V

    .line 698
    .line 699
    .line 700
    :cond_23
    if-eqz v8, :cond_29

    .line 701
    .line 702
    new-instance v2, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 703
    .line 704
    invoke-direct {v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;-><init>()V

    .line 705
    .line 706
    .line 707
    invoke-virtual {v2, v5}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setInsertionType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 708
    .line 709
    .line 710
    move-result-object v2

    .line 711
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 712
    .line 713
    .line 714
    move-result v0

    .line 715
    invoke-virtual {v2, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setContainerType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 716
    .line 717
    .line 718
    move-result-object v0

    .line 719
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setItemType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 720
    .line 721
    .line 722
    move-result-object v0

    .line 723
    invoke-virtual {v0, v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setIndex(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 724
    .line 725
    .line 726
    move-result-object v0

    .line 727
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setNumOfItems(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 728
    .line 729
    .line 730
    move-result-object v0

    .line 731
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 732
    .line 733
    .line 734
    move-result-object v0

    .line 735
    iget-object v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 736
    .line 737
    invoke-virtual {v2, v9, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 738
    .line 739
    .line 740
    move-result-object v0

    .line 741
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 742
    .line 743
    .line 744
    goto :goto_10

    .line 745
    :cond_24
    :goto_e
    if-ne v5, v12, :cond_26

    .line 746
    .line 747
    iget v12, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    .line 748
    .line 749
    and-int/lit8 v12, v12, 0x4

    .line 750
    .line 751
    if-eqz v12, :cond_25

    .line 752
    .line 753
    iget-object v12, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 754
    .line 755
    invoke-virtual {v12, v10}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 756
    .line 757
    .line 758
    move-result-object v10

    .line 759
    invoke-virtual {v10}, Landroid/os/Message;->sendToTarget()V

    .line 760
    .line 761
    .line 762
    :cond_25
    const/4 v10, 0x2

    .line 763
    if-ne v8, v10, :cond_27

    .line 764
    .line 765
    new-instance v8, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 766
    .line 767
    invoke-direct {v8}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;-><init>()V

    .line 768
    .line 769
    .line 770
    invoke-virtual {v8, v5}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setInsertionType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 771
    .line 772
    .line 773
    move-result-object v8

    .line 774
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 775
    .line 776
    .line 777
    move-result v0

    .line 778
    invoke-virtual {v8, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setContainerType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 779
    .line 780
    .line 781
    move-result-object v0

    .line 782
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setItemType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 783
    .line 784
    .line 785
    move-result-object v0

    .line 786
    invoke-virtual {v0, v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setIndex(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 787
    .line 788
    .line 789
    move-result-object v0

    .line 790
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setNumOfItems(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 791
    .line 792
    .line 793
    move-result-object v0

    .line 794
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 795
    .line 796
    .line 797
    move-result-object v0

    .line 798
    iget-object v3, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 799
    .line 800
    invoke-virtual {v3, v9, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 801
    .line 802
    .line 803
    move-result-object v0

    .line 804
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 805
    .line 806
    .line 807
    goto :goto_f

    .line 808
    :cond_26
    const/4 v10, 0x2

    .line 809
    if-ne v8, v10, :cond_27

    .line 810
    .line 811
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 812
    .line 813
    const/16 v3, 0xd

    .line 814
    .line 815
    const/4 v8, 0x0

    .line 816
    invoke-virtual {v0, v3, v5, v8}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 817
    .line 818
    .line 819
    move-result-object v0

    .line 820
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 821
    .line 822
    .line 823
    :cond_27
    :goto_f
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sendAllModeChangedMessage()V

    .line 824
    .line 825
    .line 826
    if-ne v2, v15, :cond_28

    .line 827
    .line 828
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 829
    .line 830
    .line 831
    move-result v0

    .line 832
    if-lez v0, :cond_28

    .line 833
    .line 834
    goto :goto_10

    .line 835
    :cond_28
    const/4 v9, 0x1

    .line 836
    invoke-direct {v1, v9, v9}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->setContinuousPlaybackInternal(ZZ)V

    .line 837
    .line 838
    .line 839
    :cond_29
    :goto_10
    iget v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 840
    .line 841
    const/4 v12, -0x1

    .line 842
    if-ne v0, v12, :cond_2a

    .line 843
    .line 844
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 845
    .line 846
    new-instance v2, Lcom/apple/android/music/playback/model/EmptyPlaybackQueueException;

    .line 847
    .line 848
    invoke-direct {v2}, Lcom/apple/android/music/playback/model/EmptyPlaybackQueueException;-><init>()V

    .line 849
    .line 850
    .line 851
    const/16 v3, 0x15

    .line 852
    .line 853
    invoke-virtual {v0, v3, v2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 854
    .line 855
    .line 856
    move-result-object v0

    .line 857
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 858
    .line 859
    .line 860
    :cond_2a
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 861
    .line 862
    const/16 v2, 0xb

    .line 863
    .line 864
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 865
    .line 866
    .line 867
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 868
    .line 869
    invoke-virtual {v0, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 870
    .line 871
    .line 872
    move-result-object v0

    .line 873
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 874
    .line 875
    .line 876
    if-nez v13, :cond_2b

    .line 877
    .line 878
    const/4 v12, 0x7

    .line 879
    if-eq v5, v12, :cond_2b

    .line 880
    .line 881
    if-eqz v11, :cond_2c

    .line 882
    .line 883
    :cond_2b
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 884
    .line 885
    const/16 v7, 0xa

    .line 886
    .line 887
    invoke-virtual {v0, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 888
    .line 889
    .line 890
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 891
    .line 892
    invoke-virtual {v0, v7}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 893
    .line 894
    .line 895
    move-result-object v0

    .line 896
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 897
    .line 898
    .line 899
    :cond_2c
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 900
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 901
    .line 902
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 903
    .line 904
    .line 905
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 906
    .line 907
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 908
    .line 909
    .line 910
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 911
    .line 912
    invoke-virtual {v0}, Landroid/util/LruCache;->size()I

    .line 913
    .line 914
    .line 915
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateState()V

    .line 916
    .line 917
    .line 918
    return-void

    .line 919
    :goto_11
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 920
    throw v0
.end method

.method private adjustProviderStartIndexIfNeeded(ILcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 4

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getStartItemIndex()I

    .line 2
    .line 3
    .line 4
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getShuffleMode()I

    .line 5
    .line 6
    .line 7
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getShuffleMode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_5

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    if-eq p1, v1, :cond_2

    .line 17
    .line 18
    const/4 v2, 0x5

    .line 19
    if-ne p1, v2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move p1, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    :goto_0
    move p1, v1

    .line 25
    :goto_1
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getStartItemIndex()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, -0x1

    .line 30
    if-ne v2, v3, :cond_3

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_3
    move v1, v0

    .line 34
    :goto_2
    if-eqz p1, :cond_6

    .line 35
    .line 36
    if-eqz v1, :cond_6

    .line 37
    .line 38
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    :goto_3
    if-ge v0, p1, :cond_5

    .line 43
    .line 44
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->checkAssetAvailability(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    invoke-interface {p2, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->setStartItemIndex(I)V

    .line 51
    .line 52
    .line 53
    goto :goto_4

    .line 54
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_5
    :goto_4
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getStartItemIndex()I

    .line 58
    .line 59
    .line 60
    :cond_6
    :goto_5
    return-void
.end method

.method private adjustStartIndex(II)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    add-int/lit8 v1, p2, -0x1

    .line 7
    .line 8
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    move v2, v0

    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->isItemAtIndexPlayable(I)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    return p1

    .line 20
    :cond_0
    if-lt v2, p2, :cond_1

    .line 21
    .line 22
    const/4 p0, -0x1

    .line 23
    return p0

    .line 24
    :cond_1
    if-ne p1, v1, :cond_2

    .line 25
    .line 26
    move p1, v0

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 29
    .line 30
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0
.end method

.method private applyPreShuffleOrder(I)Lcom/apple/android/music/playback/util/LongArrayList;
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>(I)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    move v1, p1

    .line 8
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 9
    .line 10
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, -0x1

    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 20
    .line 21
    .line 22
    move-result-wide v4

    .line 23
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 24
    .line 25
    invoke-virtual {v2, v4, v5}, Lcom/apple/android/music/playback/util/LongArrayList;->indexOf(J)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-le v2, v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0, v4, v5}, Lcom/apple/android/music/playback/util/LongArrayList;->add(J)V

    .line 32
    .line 33
    .line 34
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move v1, p1

    .line 38
    :goto_1
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-ge v1, v2, :cond_5

    .line 45
    .line 46
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 47
    .line 48
    invoke-virtual {v2, v1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 49
    .line 50
    .line 51
    move-result-wide v4

    .line 52
    invoke-static {v4, v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->findProvider(Lcom/apple/android/music/playback/util/LongArrayList;I)J

    .line 57
    .line 58
    .line 59
    move-result-wide v4

    .line 60
    const-wide/16 v6, -0x1

    .line 61
    .line 62
    cmp-long v4, v4, v6

    .line 63
    .line 64
    if-nez v4, :cond_4

    .line 65
    .line 66
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 67
    .line 68
    invoke-direct {p0, v2, v4}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->findProviderBefore(ILcom/apple/android/music/playback/util/LongArrayList;)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-le v4, v3, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    move v4, p1

    .line 80
    :goto_2
    move v5, p1

    .line 81
    :goto_3
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 82
    .line 83
    invoke-virtual {v6}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-ge v5, v6, :cond_4

    .line 88
    .line 89
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 90
    .line 91
    invoke-virtual {v6, v5}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 92
    .line 93
    .line 94
    move-result-wide v6

    .line 95
    invoke-static {v6, v7}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    if-ne v6, v2, :cond_3

    .line 100
    .line 101
    add-int/lit8 v6, v4, 0x1

    .line 102
    .line 103
    iget-object v7, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 104
    .line 105
    invoke-virtual {v7, v5}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 106
    .line 107
    .line 108
    move-result-wide v7

    .line 109
    invoke-virtual {v0, v4, v7, v8}, Lcom/apple/android/music/playback/util/LongArrayList;->add(IJ)V

    .line 110
    .line 111
    .line 112
    move v4, v6

    .line 113
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_5
    return-object v0
.end method

.method public static synthetic b(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lambda$canSetContinuousPlaybackMode$4(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lambda$canSetShuffleMode$3(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkAssetAvailability(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)Z
    .locals 2

    .line 1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "checkAssetAvailability: index = %d"

    .line 10
    .line 11
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 p2, 0x0

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    return p2

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x1

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    return v1

    .line 32
    :cond_1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->isPlayerMediaItemDownloaded(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_3

    .line 37
    .line 38
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->isPlayerMediaItemCached(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    return p2

    .line 46
    :cond_3
    :goto_0
    return v1
.end method

.method private clearDatabaseHelper()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->databaseHelper:Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "provider_media_item"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catch_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->databaseHelper:Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 20
    .line 21
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 26
    .line 27
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackQueueDatabaseName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Landroid/content/Context;->deleteDatabase(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 37
    .line 38
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->databaseHelper:Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;

    .line 42
    .line 43
    return-void
.end method

.method private composeAssetInfo(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Landroid/os/Bundle;
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getAssetSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v1, "source"

    .line 12
    .line 13
    invoke-static {v1, p0}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string v0, ""

    .line 21
    .line 22
    :goto_0
    const-string v1, "url"

    .line 23
    .line 24
    invoke-virtual {p0, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "id"

    .line 28
    .line 29
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    const/4 p0, 0x0

    .line 38
    return-object p0
.end method

.method public static synthetic d(Ljava/util/concurrent/atomic/AtomicInteger;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lambda$addItemsInternal$5(Ljava/util/concurrent/atomic/AtomicInteger;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private didRefreshAccountFlags()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playbackStoreConfig:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->getAutoplayAccountFlag()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->handleRefreshAccountFlags(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private dumpState(Landroid/util/SparseArray;Lcom/apple/android/music/playback/util/LongArrayList;Lcom/apple/android/music/playback/util/LongArrayList;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            ">;",
            "Lcom/apple/android/music/playback/util/LongArrayList;",
            "Lcom/apple/android/music/playback/util/LongArrayList;",
            "I)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lambda$setContinuousPlaybackInternal$6(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private enumSparseArray(Landroid/util/SparseArray;Lw2/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/util/SparseArray<",
            "TT;>;",
            "Lw2/a<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/util/SparseArray;->clone()Landroid/util/SparseArray;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ge p1, v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p2, v0}, Lw2/a;->accept(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 p1, p1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public static synthetic f(Ljava/util/concurrent/atomic/AtomicInteger;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lambda$getQueueHasMultipleContainers$1(Ljava/util/concurrent/atomic/AtomicInteger;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private findProvider(Lcom/apple/android/music/playback/util/LongArrayList;I)J
    .locals 3

    .line 1
    const/4 p0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-ge p0, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ne v2, p2, :cond_0

    .line 17
    .line 18
    return-wide v0

    .line 19
    :cond_0
    add-int/lit8 p0, p0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const-wide/16 p0, -0x1

    .line 23
    .line 24
    return-wide p0
.end method

.method private findProviderBefore(ILcom/apple/android/music/playback/util/LongArrayList;)I
    .locals 3

    .line 1
    const/4 p0, -0x1

    .line 2
    const/4 v0, 0x0

    .line 3
    :goto_0
    invoke-virtual {p2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-ge v0, v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-ne v1, p1, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    move p0, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    :goto_1
    return p0
.end method

.method public static synthetic g(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lambda$canSetRepeatMode$2(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getAssetSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackSource()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    const-string p0, "unknown"

    .line 9
    .line 10
    return-object p0
.end method

.method private getSizeAcrossProviders()I
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    if-ge v1, v3, :cond_1

    .line 11
    .line 12
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 13
    .line 14
    invoke-virtual {v3, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 19
    .line 20
    instance-of v4, v3, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    move-object v4, v3

    .line 25
    check-cast v4, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;

    .line 26
    .line 27
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->getRemovedTracksCount()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    move v4, v0

    .line 33
    :goto_1
    invoke-interface {v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    sub-int/2addr v3, v4

    .line 38
    add-int/2addr v2, v3

    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return v2
.end method

.method private handleAudioQualityChanged()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x40

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 8
    .line 9
    const/16 v1, 0x12

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 19
    .line 20
    new-instance v0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;

    .line 21
    .line 22
    sget-object v1, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;->ITEM_AUDIO_QUALITY_CHANGED:Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 23
    .line 24
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;)V

    .line 25
    .line 26
    .line 27
    const/16 v1, 0xe

    .line 28
    .line 29
    invoke-virtual {p0, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method private handleContentRestrictionsChanged()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 3
    .line 4
    const/4 v1, -0x1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 20
    .line 21
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->adjustStartIndex(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 35
    .line 36
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 37
    .line 38
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 40
    .line 41
    const/16 v2, 0x12

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 51
    .line 52
    new-instance v2, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;

    .line 53
    .line 54
    invoke-direct {v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;-><init>()V

    .line 55
    .line 56
    .line 57
    const/16 v3, 0xe

    .line 58
    .line 59
    invoke-virtual {v0, v3, v2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 64
    .line 65
    .line 66
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 67
    .line 68
    if-ne v0, v1, :cond_1

    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 71
    .line 72
    new-instance v0, Lcom/apple/android/music/playback/model/EmptyPlaybackQueueException;

    .line 73
    .line 74
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/EmptyPlaybackQueueException;-><init>()V

    .line 75
    .line 76
    .line 77
    const/16 v1, 0x15

    .line 78
    .line 79
    invoke-virtual {p0, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 84
    .line 85
    .line 86
    :cond_1
    return-void

    .line 87
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    throw v0
.end method

.method private handleDynamicProviderItemsUpdated(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getSizeAcrossProviders()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    sub-int v2, v0, v1

    .line 13
    .line 14
    if-gtz v2, :cond_0

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto/16 :goto_2

    .line 20
    .line 21
    :cond_0
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 22
    .line 23
    invoke-virtual {v3, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->ensureCapacity(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    sub-int/2addr v0, v2

    .line 31
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 32
    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-gez v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    sub-int/2addr v4, v3

    .line 44
    invoke-virtual {v0, v4}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 45
    .line 46
    .line 47
    move-result-wide v4

    .line 48
    invoke-static {v4, v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    add-int/2addr v0, v3

    .line 53
    :cond_1
    new-instance v4, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;

    .line 54
    .line 55
    invoke-direct {v4, v0, v2}, Lcom/apple/android/music/playback/queue/SequentialPlaybackQueueIndexGenerator;-><init>(II)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    iget-object v5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 63
    .line 64
    invoke-virtual {v5}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    invoke-interface {v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;->nextIndex()I

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    :goto_0
    const/4 v7, -0x1

    .line 73
    if-eq v6, v7, :cond_2

    .line 74
    .line 75
    invoke-static {v0, v6}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueId(II)J

    .line 76
    .line 77
    .line 78
    move-result-wide v6

    .line 79
    iget-object v8, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 80
    .line 81
    invoke-virtual {v8, v5, v6, v7}, Lcom/apple/android/music/playback/util/LongArrayList;->add(IJ)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;->nextIndex()I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    add-int/lit8 v5, v5, 0x1

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateState()V

    .line 92
    .line 93
    .line 94
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getInsertionNotificationMode()I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    const/4 v0, 0x2

    .line 99
    if-ne p1, v0, :cond_3

    .line 100
    .line 101
    new-instance p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 102
    .line 103
    invoke-direct {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setInsertionType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const/4 v0, 0x3

    .line 111
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setContainerType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setItemType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    sub-int/2addr v1, v3

    .line 120
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setIndex(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setNumOfItems(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    goto :goto_1

    .line 133
    :cond_3
    new-instance p1, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;

    .line 134
    .line 135
    invoke-direct {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;-><init>()V

    .line 136
    .line 137
    .line 138
    :goto_1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->notifyQueueItemsChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 139
    .line 140
    .line 141
    monitor-exit p0

    .line 142
    return-void

    .line 143
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 144
    throw p1
.end method

.method private handleRefreshAccountFlags(Z)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x2

    .line 6
    if-eq v0, v3, :cond_0

    .line 7
    .line 8
    const/4 v4, 0x3

    .line 9
    if-ne v0, v4, :cond_1

    .line 10
    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 12
    .line 13
    move v4, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move v4, v1

    .line 16
    :goto_0
    if-ne v0, v2, :cond_2

    .line 17
    .line 18
    if-ne p1, v2, :cond_2

    .line 19
    .line 20
    move p1, v2

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    move p1, v1

    .line 23
    :goto_1
    if-eqz v4, :cond_4

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 26
    .line 27
    if-eqz p1, :cond_3

    .line 28
    .line 29
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 v0, 0x6

    .line 34
    if-ne p1, v0, :cond_3

    .line 35
    .line 36
    iput v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackModeForNextQueue:I

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_3
    invoke-direct {p0, v1, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->setContinuousPlaybackInternal(ZZ)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_4
    if-eqz p1, :cond_5

    .line 44
    .line 45
    iput v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackModeForNextQueue:I

    .line 46
    .line 47
    :cond_5
    :goto_2
    return-void
.end method

.method private indexOfMappedId(J)I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->mappedIds:Landroid/util/LongSparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/LongSparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_1

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->mappedIds:Landroid/util/LongSparseArray;

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Landroid/util/LongSparseArray;->valueAt(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Ljava/lang/Long;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    cmp-long v2, v2, p1

    .line 23
    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    return v1

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p0, -0x1

    .line 31
    return p0
.end method

.method private isCurrentIndexInSoftQueue()Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ltz v0, :cond_1

    .line 5
    .line 6
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 7
    .line 8
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-ge v0, v2, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 20
    .line 21
    iget v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    invoke-static {v2, v3}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 32
    .line 33
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-ne v0, p0, :cond_1

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_1
    :goto_0
    return v1
.end method

.method private isPlayableItem(Lcom/apple/android/music/playback/model/PlayerQueueItem;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isPlayableContent()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 16
    .line 17
    invoke-interface {v2, v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canPlayItemWithCurrentRestrictions(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v1, v0

    .line 26
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isFromContinuousPlayback()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    iget p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->repeatMode:I

    .line 37
    .line 38
    if-eqz p0, :cond_2

    .line 39
    .line 40
    return v0

    .line 41
    :cond_2
    return v1
.end method

.method private isPlayerMediaItemCached(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isAssetCacheEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isCacheable()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_1

    .line 16
    .line 17
    return v0

    .line 18
    :cond_1
    :try_start_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 23
    .line 24
    .line 25
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->isAssetCached(J)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0

    .line 31
    :catch_0
    return v0
.end method

.method private isPlayerMediaItemDownloaded(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 4

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDownloadMediaAssetUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isReadableFile(Landroid/net/Uri;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isDownloadedAsset()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance v2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v3, "isPlayerMediaItemDownloaded: assetUrl = "

    .line 37
    .line 38
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p0, " isReadable: "

    .line 45
    .line 46
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string p0, ", isDownloaded: "

    .line 53
    .line 54
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string p0, " , playbackID: "

    .line 61
    .line 62
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    return v0
.end method

.method private static synthetic lambda$addItemsInternal$5(Ljava/util/concurrent/atomic/AtomicInteger;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x6

    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x1

    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private static synthetic lambda$canSetContinuousPlaybackMode$4(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x6

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isDynamic()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 v0, 0x1

    .line 15
    xor-int/2addr p1, v0

    .line 16
    invoke-virtual {p0, v0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private static synthetic lambda$canSetRepeatMode$2(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x6

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isDynamic()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 v0, 0x1

    .line 15
    xor-int/2addr p1, v0

    .line 16
    invoke-virtual {p0, v0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private static synthetic lambda$canSetShuffleMode$3(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x6

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isDynamic()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 v0, 0x1

    .line 15
    xor-int/2addr p1, v0

    .line 16
    invoke-virtual {p0, v0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private static synthetic lambda$getQueueHasMultipleContainers$1(Ljava/util/concurrent/atomic/AtomicInteger;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x6

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 v0, 0x1

    .line 15
    if-le p1, v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private synthetic lambda$refreshAccountFlags$0(Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->accountFlagsRefreshed:Z

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->didRefreshAccountFlags()V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private synthetic lambda$setContinuousPlaybackInternal$6(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x6

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->removeProviderInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private loadStateInternal()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->persistenceHelper:Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->loadState()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private moveItemInternal(JJI)V
    .locals 3

    .line 1
    cmp-long v0, p1, p3

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->canEdit()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto/16 :goto_3

    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 19
    .line 20
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/playback/util/LongArrayList;->indexOf(J)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-ltz v0, :cond_c

    .line 25
    .line 26
    iget v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 27
    .line 28
    if-ne v0, v1, :cond_2

    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 33
    .line 34
    invoke-virtual {v1, p3, p4}, Lcom/apple/android/music/playback/util/LongArrayList;->indexOf(J)I

    .line 35
    .line 36
    .line 37
    move-result p3

    .line 38
    if-ltz p3, :cond_b

    .line 39
    .line 40
    iget p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 41
    .line 42
    if-ne p3, p4, :cond_3

    .line 43
    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :cond_3
    iget-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 47
    .line 48
    invoke-virtual {p4, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->remove(I)J

    .line 49
    .line 50
    .line 51
    move-result-wide v1

    .line 52
    if-ge v0, p3, :cond_4

    .line 53
    .line 54
    const/4 p4, 0x2

    .line 55
    if-ne p5, p4, :cond_4

    .line 56
    .line 57
    add-int/lit8 p3, p3, -0x1

    .line 58
    .line 59
    :cond_4
    iget-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 60
    .line 61
    invoke-virtual {p4, p3, v1, v2}, Lcom/apple/android/music/playback/util/LongArrayList;->add(IJ)V

    .line 62
    .line 63
    .line 64
    const/4 p4, 0x0

    .line 65
    iput-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 66
    .line 67
    iget p5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 68
    .line 69
    if-gt v0, p5, :cond_5

    .line 70
    .line 71
    if-le p3, p5, :cond_6

    .line 72
    .line 73
    :cond_5
    iput-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 74
    .line 75
    :cond_6
    iget-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 76
    .line 77
    invoke-virtual {p4}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->isEmpty()Z

    .line 78
    .line 79
    .line 80
    move-result p4

    .line 81
    if-nez p4, :cond_7

    .line 82
    .line 83
    iget-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 84
    .line 85
    invoke-virtual {p4, v0, p3}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->onItemMoved(II)Z

    .line 86
    .line 87
    .line 88
    move-result p4

    .line 89
    goto :goto_0

    .line 90
    :cond_7
    const/4 p4, 0x0

    .line 91
    :goto_0
    if-eqz p4, :cond_8

    .line 92
    .line 93
    iget-object p5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 94
    .line 95
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {p5, v1}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    :cond_8
    invoke-static {p1, p2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 103
    .line 104
    .line 105
    move-result p5

    .line 106
    invoke-static {p1, p2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 111
    .line 112
    invoke-virtual {p2, p5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    check-cast p2, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 117
    .line 118
    invoke-interface {p2, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->didMoveItem(I)V

    .line 119
    .line 120
    .line 121
    iget p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    .line 122
    .line 123
    and-int/lit8 p1, p1, 0x1

    .line 124
    .line 125
    if-eqz p1, :cond_9

    .line 126
    .line 127
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 128
    .line 129
    const/16 p2, 0x12

    .line 130
    .line 131
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 136
    .line 137
    .line 138
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 139
    .line 140
    new-instance p2, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;

    .line 141
    .line 142
    invoke-direct {p2, v0, p3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemMoved;-><init>(II)V

    .line 143
    .line 144
    .line 145
    const/16 p3, 0xe

    .line 146
    .line 147
    invoke-virtual {p1, p3, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 152
    .line 153
    .line 154
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 155
    .line 156
    const/16 p2, 0xb

    .line 157
    .line 158
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 159
    .line 160
    .line 161
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 162
    .line 163
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 168
    .line 169
    .line 170
    if-eqz p4, :cond_a

    .line 171
    .line 172
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 173
    .line 174
    const/16 p2, 0xa

    .line 175
    .line 176
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 177
    .line 178
    .line 179
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 180
    .line 181
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 186
    .line 187
    .line 188
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateState()V

    .line 189
    .line 190
    .line 191
    monitor-exit p0

    .line 192
    return-void

    .line 193
    :cond_b
    :goto_1
    monitor-exit p0

    .line 194
    return-void

    .line 195
    :cond_c
    :goto_2
    monitor-exit p0

    .line 196
    return-void

    .line 197
    :goto_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 198
    throw p1
.end method

.method private nextItemIndexForIndexWithRepeatMode(II)I
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    iget-object v5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    iget-object v6, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move-object v1, p0

    move v2, p1

    move v3, p2

    :try_start_1
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->nextItemIndexForIndexWithRepeatMode(IILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;)I

    move-result p0

    monitor-exit v1

    return p0

    :catchall_0
    move-exception v0

    :goto_0
    move-object p0, v0

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v1, p0

    goto :goto_0

    .line 3
    :goto_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method private nextItemIndexForIndexWithRepeatMode(IILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lcom/apple/android/music/playback/util/LongArrayList;",
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            ">;",
            "Landroid/util/LruCache<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)I"
        }
    .end annotation

    const/4 v0, -0x1

    if-lt p1, v0, :cond_6

    .line 4
    invoke-virtual {p3}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-lt p1, v1, :cond_0

    if-nez p2, :cond_0

    goto :goto_1

    .line 5
    :cond_0
    invoke-virtual {p3}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    move-result v1

    add-int/lit8 p1, p1, 0x1

    const/4 v2, 0x0

    if-eqz p2, :cond_1

    if-lt p1, v1, :cond_1

    move p1, v2

    .line 6
    :cond_1
    invoke-virtual {p0, p1, p3, p4, p5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getItemAtIndex(ILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    move-result-object p3

    move p4, v2

    .line 7
    :goto_0
    invoke-direct {p0, p3}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->isPlayableItem(Lcom/apple/android/music/playback/model/PlayerQueueItem;)Z

    move-result p3

    if-nez p3, :cond_5

    add-int/lit8 p4, p4, 0x1

    if-lt p4, v1, :cond_2

    return v0

    :cond_2
    add-int/lit8 p1, p1, 0x1

    if-eqz p2, :cond_3

    if-lt p1, v1, :cond_3

    move p1, v2

    :cond_3
    if-lt p1, v1, :cond_4

    return v0

    .line 8
    :cond_4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    move-result-object p3

    goto :goto_0

    :cond_5
    return p1

    :cond_6
    :goto_1
    return v0
.end method

.method private nextProviderId()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const p0, 0x7ffffffe

    .line 9
    .line 10
    .line 11
    return p0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 13
    .line 14
    const v1, 0x7ffffffd

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
.end method

.method private notifyQueueItemsChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    iget v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 11
    .line 12
    sub-int/2addr v1, v2

    .line 13
    iget v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->maxUpcomingItemsCount:I

    .line 14
    .line 15
    if-gt v1, v2, :cond_0

    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 22
    .line 23
    .line 24
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    .line 25
    .line 26
    and-int/lit8 v0, v0, 0x20

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 31
    .line 32
    const/16 v1, 0x12

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 42
    .line 43
    const/16 v1, 0xe

    .line 44
    .line 45
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 53
    .line 54
    const/16 v0, 0xb

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 66
    .line 67
    .line 68
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private onNewQueuePlayback(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)Z
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shouldAppendContinuousProvider()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v4, 0x6

    .line 16
    if-ne v1, v4, :cond_0

    .line 17
    .line 18
    move v1, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v1, v2

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 26
    .line 27
    const/16 v0, 0x16

    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 34
    .line 35
    .line 36
    return v3

    .line 37
    :cond_1
    if-eqz v1, :cond_2

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 40
    .line 41
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getCurrentIndex()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->setCurrentIndex(I)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return v2
.end method

.method private populateAllItems()V
    .locals 6

    .line 1
    new-instance v1, Landroid/util/Range;

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v2, 0x7fffffff

    .line 9
    .line 10
    .line 11
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, v0, v2}, Landroid/util/Range;-><init>(Ljava/lang/Comparable;Ljava/lang/Comparable;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 21
    .line 22
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 23
    .line 24
    iget v5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->maxUpcomingItemsCount:I

    .line 25
    .line 26
    move-object v0, p0

    .line 27
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->populateItems(Landroid/util/Range;Lcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;I)Ljava/util/ArrayList;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iput-object p0, v0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 32
    .line 33
    return-void
.end method

.method private populateItems(Landroid/util/Range;Lcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;I)Ljava/util/ArrayList;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/apple/android/music/playback/util/LongArrayList;",
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            ">;",
            "Landroid/util/LruCache<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;I)",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-virtual {p1}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Ljava/lang/Integer;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 33
    .line 34
    .line 35
    invoke-virtual {p3}, Landroid/util/SparseArray;->size()I

    .line 36
    .line 37
    .line 38
    invoke-virtual {p4}, Landroid/util/LruCache;->size()I

    .line 39
    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    move-object v2, p0

    .line 43
    move-object v5, p2

    .line 44
    move-object v6, p3

    .line 45
    move-object v7, p4

    .line 46
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->nextItemIndexForIndexWithRepeatMode(IILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    move-object v1, v2

    .line 51
    move-object v4, v5

    .line 52
    move-object v5, v6

    .line 53
    move-object v6, v7

    .line 54
    move v2, p0

    .line 55
    :goto_0
    const/4 p0, -0x1

    .line 56
    if-eq v2, p0, :cond_1

    .line 57
    .line 58
    if-gt v2, p1, :cond_1

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-ge p0, p5, :cond_1

    .line 65
    .line 66
    invoke-virtual {v1, v2, v4, v5, v6}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getItemAtIndex(ILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->nextItemIndexForIndexWithRepeatMode(IILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;)I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->trimToSize()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 83
    .line 84
    .line 85
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 86
    .line 87
    .line 88
    return-object v0
.end method

.method private populateUpcomingItems()V
    .locals 6

    .line 1
    new-instance v1, Landroid/util/Range;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 4
    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v2, 0x7fffffff

    .line 10
    .line 11
    .line 12
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v1, v0, v2}, Landroid/util/Range;-><init>(Ljava/lang/Comparable;Ljava/lang/Comparable;)V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 24
    .line 25
    iget v5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->maxUpcomingItemsCount:I

    .line 26
    .line 27
    move-object v0, p0

    .line 28
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->populateItems(Landroid/util/Range;Lcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;I)Ljava/util/ArrayList;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    iput-object p0, v0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 33
    .line 34
    return-void
.end method

.method private prepareProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 8

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueUUID:Ljava/util/UUID;

    .line 5
    .line 6
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, -0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->nextProviderId()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->setId(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    monitor-enter p0

    .line 24
    const/4 v0, 0x1

    .line 25
    if-eq p2, v0, :cond_1

    .line 26
    .line 27
    const/4 v0, 0x6

    .line 28
    if-eq p2, v0, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x5

    .line 31
    if-ne p2, v0, :cond_2

    .line 32
    .line 33
    :cond_1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->pendingProviders:Landroid/util/SparseArray;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueUUID:Ljava/util/UUID;

    .line 43
    .line 44
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueUUID:Ljava/util/UUID;

    .line 45
    .line 46
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->pendingProviders:Landroid/util/SparseArray;

    .line 50
    .line 51
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {v0, v1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 68
    .line 69
    iget-object v5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 70
    .line 71
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 72
    .line 73
    move-object v7, p0

    .line 74
    move-object v3, p0

    .line 75
    move-object v2, p1

    .line 76
    invoke-interface/range {v2 .. v7}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/util/concurrent/ExecutorService;Landroid/os/Handler;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    move-object v3, p0

    .line 82
    :goto_0
    move-object p0, v0

    .line 83
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 84
    throw p0

    .line 85
    :catchall_1
    move-exception v0

    .line 86
    goto :goto_0
.end method

.method private previousItemIndexForIndexAndRepeatMode(II)I
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, -0x1

    .line 3
    if-gtz p1, :cond_0

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    :try_start_0
    monitor-exit p0

    .line 8
    return v0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    add-int/lit8 p1, p1, -0x1

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    if-gez p1, :cond_1

    .line 22
    .line 23
    add-int/lit8 p1, v1, -0x1

    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const/4 v3, 0x0

    .line 30
    :goto_0
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->isPlayableItem(Lcom/apple/android/music/playback/model/PlayerQueueItem;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_5

    .line 35
    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 37
    .line 38
    if-lt v3, v1, :cond_2

    .line 39
    .line 40
    monitor-exit p0

    .line 41
    return v0

    .line 42
    :cond_2
    add-int/lit8 p1, p1, -0x1

    .line 43
    .line 44
    if-eqz p2, :cond_3

    .line 45
    .line 46
    if-gez p1, :cond_3

    .line 47
    .line 48
    add-int/lit8 p1, v1, -0x1

    .line 49
    .line 50
    :cond_3
    if-gez p1, :cond_4

    .line 51
    .line 52
    monitor-exit p0

    .line 53
    return v0

    .line 54
    :cond_4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    goto :goto_0

    .line 59
    :cond_5
    monitor-exit p0

    .line 60
    return p1

    .line 61
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    throw p1
.end method

.method private static providerId(J)I
    .locals 1

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    return p0
.end method

.method public static providerIndex(J)I
    .locals 2

    .line 1
    const-wide v0, 0xffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long/2addr p0, v0

    .line 7
    long-to-int p0, p0

    .line 8
    return p0
.end method

.method private static queueId(II)J
    .locals 4

    .line 1
    int-to-long v0, p0

    .line 2
    const/16 p0, 0x20

    .line 3
    .line 4
    shl-long/2addr v0, p0

    .line 5
    int-to-long p0, p1

    .line 6
    const-wide v2, 0xffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    and-long/2addr p0, v2

    .line 12
    or-long/2addr p0, v0

    .line 13
    return-wide p0
.end method

.method private queueIdForNextOrPreviousProviderAfterIndex(IZ)J
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    if-ltz p1, :cond_2

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-ge p1, v1, :cond_2

    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 22
    .line 23
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eq v0, v3, :cond_0

    .line 32
    .line 33
    return-wide v1

    .line 34
    :cond_0
    if-eqz p2, :cond_1

    .line 35
    .line 36
    add-int/lit8 p1, p1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    add-int/lit8 p1, p1, -0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const-wide/16 p0, -0x1

    .line 43
    .line 44
    return-wide p0
.end method

.method private queueIdForNextProviderAfterIndex(I)J
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdForNextOrPreviousProviderAfterIndex(IZ)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method private queueIdForPreviousProviderAfterIndex(I)J
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdForNextOrPreviousProviderAfterIndex(IZ)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method private refreshAccountFlags()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->accountFlagsRefreshed:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playbackStoreConfig:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 5
    .line 6
    new-instance v1, LGj/l;

    .line 7
    .line 8
    const/4 v2, 0x7

    .line 9
    invoke-direct {v1, p0, v2}, LGj/l;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->refreshAccountFlags(Loi/l;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private removeItemInternal(J)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->canEdit()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto/16 :goto_1

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/playback/util/LongArrayList;->indexOf(J)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-ltz v0, :cond_5

    .line 20
    .line 21
    iget v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->remove(I)J

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 32
    .line 33
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1, v2}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 42
    .line 43
    iget v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 44
    .line 45
    if-le v0, v2, :cond_2

    .line 46
    .line 47
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 48
    .line 49
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->onItemIndexRemoved(I)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-static {p1, p2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-static {p1, p2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 64
    .line 65
    invoke-virtual {p2, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    check-cast p2, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 70
    .line 71
    invoke-interface {p2, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->didRemoveItem(I)V

    .line 72
    .line 73
    .line 74
    iget p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    .line 75
    .line 76
    and-int/lit8 p1, p1, 0x2

    .line 77
    .line 78
    if-eqz p1, :cond_3

    .line 79
    .line 80
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 81
    .line 82
    const/16 p2, 0x12

    .line 83
    .line 84
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 89
    .line 90
    .line 91
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 92
    .line 93
    new-instance p2, Lcom/apple/android/music/playback/queue/PlaybackQueueItemRemoved;

    .line 94
    .line 95
    invoke-direct {p2, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemRemoved;-><init>(I)V

    .line 96
    .line 97
    .line 98
    const/16 v0, 0xe

    .line 99
    .line 100
    invoke-virtual {p1, v0, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 108
    .line 109
    const/16 p2, 0xb

    .line 110
    .line 111
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 115
    .line 116
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 121
    .line 122
    .line 123
    if-eqz v1, :cond_4

    .line 124
    .line 125
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 126
    .line 127
    const/16 p2, 0xa

    .line 128
    .line 129
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 133
    .line 134
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 139
    .line 140
    .line 141
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateState()V

    .line 142
    .line 143
    .line 144
    monitor-exit p0

    .line 145
    return-void

    .line 146
    :cond_5
    :goto_0
    monitor-exit p0

    .line 147
    return-void

    .line 148
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 149
    throw p1
.end method

.method private resetQueue(III)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerHandler:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x7

    .line 18
    const/4 v2, -0x1

    .line 19
    const/4 v3, 0x0

    .line 20
    if-ne p2, v0, :cond_1

    .line 21
    .line 22
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 23
    .line 24
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 27
    .line 28
    .line 29
    move-result-wide v4

    .line 30
    invoke-static {p3, v3}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueId(II)J

    .line 31
    .line 32
    .line 33
    move-result-wide p2

    .line 34
    invoke-direct {p0, v4, v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->indexOfMappedId(J)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eq v0, v2, :cond_0

    .line 39
    .line 40
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->mappedIds:Landroid/util/LongSparseArray;

    .line 41
    .line 42
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {v4, v0, p2}, Landroid/util/LongSparseArray;->setValueAt(ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->mappedIds:Landroid/util/LongSparseArray;

    .line 51
    .line 52
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {v0, v4, v5, p2}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->mappedIds:Landroid/util/LongSparseArray;

    .line 61
    .line 62
    invoke-virtual {p2}, Landroid/util/LongSparseArray;->clear()V

    .line 63
    .line 64
    .line 65
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 66
    .line 67
    invoke-virtual {p2}, Landroid/util/SparseArray;->size()I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    :goto_1
    if-ge v3, p2, :cond_2

    .line 72
    .line 73
    iget-object p3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 74
    .line 75
    invoke-virtual {p3, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    check-cast p3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 80
    .line 81
    const/4 v0, 0x1

    .line 82
    invoke-interface {p3, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->release(Z)V

    .line 83
    .line 84
    .line 85
    add-int/lit8 v3, v3, 0x1

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 89
    .line 90
    invoke-virtual {p2}, Landroid/util/SparseArray;->clear()V

    .line 91
    .line 92
    .line 93
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 94
    .line 95
    invoke-virtual {p2}, Landroid/util/LruCache;->evictAll()V

    .line 96
    .line 97
    .line 98
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 99
    .line 100
    invoke-virtual {p2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    sub-int/2addr p2, p1

    .line 105
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    const/16 p3, 0x64

    .line 110
    .line 111
    if-gt p2, p3, :cond_3

    .line 112
    .line 113
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 114
    .line 115
    invoke-virtual {p2}, Lcom/apple/android/music/playback/util/LongArrayList;->clear()V

    .line 116
    .line 117
    .line 118
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 119
    .line 120
    invoke-virtual {p2, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->ensureCapacity(I)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_3
    new-instance p2, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 125
    .line 126
    invoke-direct {p2, p1}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>(I)V

    .line 127
    .line 128
    .line 129
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 130
    .line 131
    :goto_2
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 132
    .line 133
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 134
    .line 135
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 136
    .line 137
    iput v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 138
    .line 139
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 140
    .line 141
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->reset()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateState()V

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method private saveItemsInternal()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->persistenceHelper:Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->saveQueueItems()V

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw v0
.end method

.method private savePropertiesInternal()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->persistenceHelper:Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->saveQueueProperties()V

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw v0
.end method

.method private setContinuousPlaybackInternal(Z)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->setContinuousPlaybackInternal(ZZ)V

    return-void
.end method

.method private setContinuousPlaybackInternal(ZZ)V
    .locals 10

    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_0

    const/4 v3, 0x3

    if-ne v0, v3, :cond_1

    :cond_0
    if-ne p1, v1, :cond_1

    move v3, v1

    goto :goto_0

    :cond_1
    move v3, v2

    :goto_0
    const/4 v4, 0x2

    if-ne v0, v4, :cond_2

    if-nez p1, :cond_2

    move v0, v1

    goto :goto_1

    :cond_2
    move v0, v2

    :goto_1
    if-nez v3, :cond_4

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    move v5, v2

    goto :goto_3

    :cond_4
    :goto_2
    move v5, v1

    :goto_3
    if-nez p2, :cond_7

    if-eqz v5, :cond_6

    if-eqz p1, :cond_5

    goto :goto_4

    :cond_5
    move v4, v1

    .line 4
    :goto_4
    iput v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    goto :goto_5

    :catchall_0
    move-exception p1

    goto/16 :goto_c

    .line 5
    :cond_6
    :goto_5
    iget v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackModeForNextQueue:I

    if-eqz v4, :cond_7

    .line 6
    iput v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackModeForNextQueue:I

    :cond_7
    if-eqz p2, :cond_8

    .line 7
    iget v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackModeForNextQueue:I

    if-eqz v4, :cond_8

    .line 8
    iput v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 9
    iput v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackModeForNextQueue:I

    :cond_8
    const/16 v4, 0x16

    if-nez v3, :cond_10

    if-eqz p2, :cond_9

    goto/16 :goto_8

    :cond_9
    if-eqz v0, :cond_15

    .line 10
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->autoPlayCancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    if-nez p2, :cond_a

    const-string p2, "null"

    :cond_a
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->autoPlayCancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    if-eqz p2, :cond_b

    .line 12
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->cancel()V

    .line 13
    :cond_b
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    invoke-virtual {p2, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    move-result p2

    const/4 v0, 0x6

    if-ne p2, v0, :cond_f

    .line 15
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getCurrentIndex()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getIdAtIndex(I)J

    move-result-wide v3

    move v0, v2

    .line 17
    :goto_6
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    invoke-virtual {v6}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    move-result v6

    if-ge v0, v6, :cond_d

    .line 18
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    invoke-virtual {v6, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    move-result-wide v6

    .line 19
    invoke-static {v6, v7}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    move-result v8

    .line 20
    iget-object v9, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    invoke-interface {v9}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    move-result v9

    if-ne v9, v8, :cond_c

    cmp-long v8, v6, v3

    if-eqz v8, :cond_c

    .line 21
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_c
    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    .line 22
    :cond_d
    :goto_7
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v2, v0, :cond_e

    .line 23
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    invoke-direct {p0, v6, v7}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->removeItemInternal(J)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_7

    .line 24
    :cond_e
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    invoke-virtual {p2, v3, v4}, Lcom/apple/android/music/playback/util/LongArrayList;->indexOf(J)I

    move-result p2

    .line 25
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->setCurrentIndex(I)V

    goto :goto_b

    .line 26
    :cond_f
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    new-instance v0, Lcom/apple/android/music/playback/queue/f;

    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/queue/f;-><init>(Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;)V

    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->enumSparseArray(Landroid/util/SparseArray;Lw2/a;)V

    goto :goto_b

    .line 27
    :cond_10
    :goto_8
    new-instance p2, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$BaseCancellationContext;

    invoke-direct {p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$BaseCancellationContext;-><init>()V

    .line 28
    iget-object v5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->autoPlayCancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    iget-object v5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    invoke-virtual {v5, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 30
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->onNewQueuePlayback(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)Z

    move-result v4

    if-nez v0, :cond_12

    if-eqz v3, :cond_11

    if-eqz v4, :cond_11

    goto :goto_9

    :cond_11
    move v1, v2

    :cond_12
    :goto_9
    if-eqz v4, :cond_13

    .line 31
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->autoPlayCancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    goto :goto_a

    .line 32
    :cond_13
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->autoPlayCancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    if-eqz p2, :cond_14

    .line 33
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->reset()V

    :cond_14
    :goto_a
    move v5, v1

    move v1, v4

    :cond_15
    :goto_b
    if-eqz v5, :cond_17

    .line 34
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->updateAutoPlayAccountFlags(Z)V

    if-eqz v1, :cond_17

    .line 35
    iget p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    and-int/lit8 p1, p1, 0x10

    if-eqz p1, :cond_16

    .line 36
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    const/16 p2, 0x12

    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 37
    :cond_16
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    const/16 p2, 0xa

    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 38
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 39
    iget p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p0, p2, p2, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sendModeChangeMessage(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 40
    :cond_17
    monitor-exit p0

    return-void

    :goto_c
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private setRadioLikeStateInternal(II)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    if-ltz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ge p1, v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    invoke-interface {p1, v0, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->setRadioLikeStateForIndex(II)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    :goto_0
    monitor-exit p0

    .line 43
    return-void

    .line 44
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    throw p1
.end method

.method private setRepeatModeInternal(I)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->canSetRepeatMode()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->repeatMode:I

    .line 9
    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    iput p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->repeatMode:I

    .line 13
    .line 14
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    .line 15
    .line 16
    and-int/lit8 v0, v0, 0x8

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 21
    .line 22
    const/16 v1, 0x12

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p0, v0, p1, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sendModeChangeMessage(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 43
    .line 44
    const/16 v0, 0xa

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 56
    .line 57
    .line 58
    :cond_1
    monitor-exit p0

    .line 59
    return-void

    .line 60
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw p1
.end method

.method private setShuffleModeInternal(IZ)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getShuffleMode()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->canSetShuffleMode()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_d

    .line 15
    .line 16
    if-eq v0, v2, :cond_d

    .line 17
    .line 18
    iput v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 19
    .line 20
    iget-object v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 21
    .line 22
    invoke-interface {v2, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->setShuffleMode(I)V

    .line 23
    .line 24
    .line 25
    iget v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 26
    .line 27
    if-ltz v2, :cond_0

    .line 28
    .line 29
    iget-object v3, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 30
    .line 31
    invoke-virtual {v3}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-ge v2, v3, :cond_0

    .line 36
    .line 37
    iget-object v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 38
    .line 39
    iget v3, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 42
    .line 43
    .line 44
    move-result-wide v2

    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    goto/16 :goto_9

    .line 48
    .line 49
    :cond_0
    iget-object v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 50
    .line 51
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 52
    .line 53
    .line 54
    const-wide/16 v2, 0x0

    .line 55
    .line 56
    :goto_0
    iget-object v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 57
    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x1

    .line 60
    if-ne v0, v6, :cond_1

    .line 61
    .line 62
    move v0, v6

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    move v0, v5

    .line 65
    :goto_1
    iget-object v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 66
    .line 67
    invoke-virtual {v7}, Landroid/util/SparseArray;->size()I

    .line 68
    .line 69
    .line 70
    iget-object v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 71
    .line 72
    invoke-virtual {v7}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    invoke-interface {v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 77
    .line 78
    .line 79
    iget v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 80
    .line 81
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    const/4 v8, 0x0

    .line 86
    invoke-virtual {v1, v4, v8, v8}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sendModeChangeMessage(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 87
    .line 88
    .line 89
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    if-nez p2, :cond_2

    .line 91
    .line 92
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 93
    .line 94
    iget-object v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 95
    .line 96
    iget-object v3, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 97
    .line 98
    iget v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 99
    .line 100
    invoke-direct {v1, v0, v2, v3, v4}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->dumpState(Landroid/util/SparseArray;Lcom/apple/android/music/playback/util/LongArrayList;Lcom/apple/android/music/playback/util/LongArrayList;I)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_2
    move v4, v5

    .line 105
    new-instance v5, Landroid/util/LruCache;

    .line 106
    .line 107
    const/16 v9, 0x100

    .line 108
    .line 109
    invoke-direct {v5, v9}, Landroid/util/LruCache;-><init>(I)V

    .line 110
    .line 111
    .line 112
    new-instance v9, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 113
    .line 114
    invoke-direct {v9, v7}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>(I)V

    .line 115
    .line 116
    .line 117
    const/4 v10, -0x1

    .line 118
    if-eqz v0, :cond_5

    .line 119
    .line 120
    iget-object v11, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 121
    .line 122
    invoke-virtual {v11}, Lcom/apple/android/music/playback/util/LongArrayList;->clone()Lcom/apple/android/music/playback/util/LongArrayList;

    .line 123
    .line 124
    .line 125
    move-result-object v11

    .line 126
    iput-object v11, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 127
    .line 128
    new-instance v11, Landroid/util/Pair;

    .line 129
    .line 130
    iget-object v12, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 131
    .line 132
    invoke-virtual {v12}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->getStartIndex()I

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    iget-object v13, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 141
    .line 142
    invoke-virtual {v13}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->getEndIndex()I

    .line 143
    .line 144
    .line 145
    move-result v13

    .line 146
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v13

    .line 150
    invoke-direct {v11, v12, v13}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iput-object v11, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionBeforeShuffle:Landroid/util/Pair;

    .line 154
    .line 155
    new-instance v11, Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 156
    .line 157
    invoke-direct {v11}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;-><init>()V

    .line 158
    .line 159
    .line 160
    iput-object v11, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 161
    .line 162
    move v11, v4

    .line 163
    move v12, v10

    .line 164
    :goto_2
    iget-object v13, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 165
    .line 166
    invoke-virtual {v13}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 167
    .line 168
    .line 169
    move-result v13

    .line 170
    if-ge v11, v13, :cond_4

    .line 171
    .line 172
    iget-object v13, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 173
    .line 174
    invoke-virtual {v13, v11}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 175
    .line 176
    .line 177
    move-result-wide v13

    .line 178
    invoke-static {v13, v14}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 179
    .line 180
    .line 181
    move-result v13

    .line 182
    iget-object v14, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 183
    .line 184
    invoke-virtual {v14, v13}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v13

    .line 188
    check-cast v13, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 189
    .line 190
    if-eqz v13, :cond_3

    .line 191
    .line 192
    invoke-interface {v13}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 193
    .line 194
    .line 195
    move-result v13

    .line 196
    const/4 v14, 0x6

    .line 197
    if-ne v13, v14, :cond_3

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_3
    add-int/lit8 v12, v11, 0x1

    .line 201
    .line 202
    move v15, v12

    .line 203
    move v12, v11

    .line 204
    move v11, v15

    .line 205
    goto :goto_2

    .line 206
    :cond_4
    :goto_3
    add-int/2addr v12, v6

    .line 207
    new-instance v11, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;

    .line 208
    .line 209
    iget-object v13, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 210
    .line 211
    invoke-virtual {v13, v2, v3}, Lcom/apple/android/music/playback/util/LongArrayList;->indexOf(J)I

    .line 212
    .line 213
    .line 214
    move-result v13

    .line 215
    invoke-direct {v11, v13, v7, v12}, Lcom/apple/android/music/playback/queue/PartialShufflePlaybackQueueIndexGenerator;-><init>(III)V

    .line 216
    .line 217
    .line 218
    invoke-interface {v11}, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;->nextIndex()I

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    move v12, v4

    .line 223
    :goto_4
    if-eq v7, v10, :cond_6

    .line 224
    .line 225
    iget-object v13, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 226
    .line 227
    invoke-virtual {v13, v7}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 228
    .line 229
    .line 230
    move-result-wide v13

    .line 231
    invoke-virtual {v9, v12, v13, v14}, Lcom/apple/android/music/playback/util/LongArrayList;->add(IJ)V

    .line 232
    .line 233
    .line 234
    invoke-interface {v11}, Lcom/apple/android/music/playback/queue/PlaybackQueueIndexGenerator;->nextIndex()I

    .line 235
    .line 236
    .line 237
    move-result v7

    .line 238
    add-int/2addr v12, v6

    .line 239
    goto :goto_4

    .line 240
    :cond_5
    invoke-direct {v1, v7}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->applyPreShuffleOrder(I)Lcom/apple/android/music/playback/util/LongArrayList;

    .line 241
    .line 242
    .line 243
    move-result-object v9

    .line 244
    new-instance v7, Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 245
    .line 246
    iget-object v11, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionBeforeShuffle:Landroid/util/Pair;

    .line 247
    .line 248
    iget-object v11, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v11, Ljava/lang/Integer;

    .line 251
    .line 252
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 253
    .line 254
    .line 255
    move-result v11

    .line 256
    iget-object v12, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionBeforeShuffle:Landroid/util/Pair;

    .line 257
    .line 258
    iget-object v12, v12, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v12, Ljava/lang/Integer;

    .line 261
    .line 262
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 263
    .line 264
    .line 265
    move-result v12

    .line 266
    invoke-direct {v7, v11, v12}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;-><init>(II)V

    .line 267
    .line 268
    .line 269
    iput-object v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 270
    .line 271
    new-instance v7, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 272
    .line 273
    invoke-direct {v7}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>()V

    .line 274
    .line 275
    .line 276
    iput-object v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 277
    .line 278
    new-instance v7, Landroid/util/Pair;

    .line 279
    .line 280
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 281
    .line 282
    .line 283
    move-result-object v11

    .line 284
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 285
    .line 286
    .line 287
    move-result-object v10

    .line 288
    invoke-direct {v7, v11, v10}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    iput-object v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionBeforeShuffle:Landroid/util/Pair;

    .line 292
    .line 293
    :cond_6
    iget v7, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 294
    .line 295
    move v10, v4

    .line 296
    :goto_5
    invoke-virtual {v9}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 297
    .line 298
    .line 299
    move-result v11

    .line 300
    if-ge v10, v11, :cond_8

    .line 301
    .line 302
    invoke-virtual {v9, v10}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 303
    .line 304
    .line 305
    move-result-wide v11

    .line 306
    cmp-long v11, v11, v2

    .line 307
    .line 308
    if-nez v11, :cond_7

    .line 309
    .line 310
    move v7, v10

    .line 311
    :cond_7
    add-int/lit8 v10, v10, 0x1

    .line 312
    .line 313
    goto :goto_5

    .line 314
    :cond_8
    const v2, 0x7fffffff

    .line 315
    .line 316
    .line 317
    if-nez v0, :cond_b

    .line 318
    .line 319
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 320
    .line 321
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->getStartIndex()I

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    sub-int/2addr v0, v6

    .line 326
    if-ne v7, v0, :cond_9

    .line 327
    .line 328
    move v4, v6

    .line 329
    :cond_9
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 330
    .line 331
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->contains(I)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    if-nez v0, :cond_c

    .line 336
    .line 337
    if-eqz v4, :cond_a

    .line 338
    .line 339
    goto :goto_7

    .line 340
    :cond_a
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 341
    .line 342
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->reset()V

    .line 343
    .line 344
    .line 345
    :cond_b
    :goto_6
    move v0, v2

    .line 346
    goto :goto_8

    .line 347
    :cond_c
    :goto_7
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 348
    .line 349
    invoke-virtual {v0, v2, v7}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->onPlayingIndexChanged(II)Z

    .line 350
    .line 351
    .line 352
    goto :goto_6

    .line 353
    :goto_8
    new-instance v2, Landroid/util/Range;

    .line 354
    .line 355
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-direct {v2, v3, v0}, Landroid/util/Range;-><init>(Ljava/lang/Comparable;Ljava/lang/Comparable;)V

    .line 364
    .line 365
    .line 366
    iget-object v4, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 367
    .line 368
    iget v6, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->maxUpcomingItemsCount:I

    .line 369
    .line 370
    move-object v3, v9

    .line 371
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->populateItems(Landroid/util/Range;Lcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;I)Ljava/util/ArrayList;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 376
    .line 377
    move-object v4, v3

    .line 378
    move-object v6, v5

    .line 379
    move v3, v7

    .line 380
    move-object v5, v0

    .line 381
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->updateUpcomingItems(Ljava/util/ArrayList;ILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;)V

    .line 382
    .line 383
    .line 384
    move-object v3, v4

    .line 385
    iput-object v8, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 386
    .line 387
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateState()V

    .line 388
    .line 389
    .line 390
    iget-object v0, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 391
    .line 392
    iget-object v2, v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 393
    .line 394
    invoke-direct {v1, v0, v3, v2, v7}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->dumpState(Landroid/util/SparseArray;Lcom/apple/android/music/playback/util/LongArrayList;Lcom/apple/android/music/playback/util/LongArrayList;I)V

    .line 395
    .line 396
    .line 397
    return-void

    .line 398
    :cond_d
    :try_start_1
    monitor-exit p0

    .line 399
    return-void

    .line 400
    :goto_9
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 401
    throw v0
.end method

.method private shouldAppendContinuousProvider()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->canSetContinuousPlaybackMode()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v1, 0x3

    .line 17
    :goto_0
    iput v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 18
    .line 19
    return v0
.end method

.method private shouldHandleCurrentPlaybackMove(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    if-ge v1, v3, :cond_2

    .line 11
    .line 12
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 13
    .line 14
    invoke-virtual {v3, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    invoke-interface {v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    const/4 v5, 0x6

    .line 27
    if-ne v4, v5, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    if-ne v3, p1, :cond_1

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return v0

    .line 37
    :cond_2
    return v2
.end method

.method private shouldShuffle(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)Z
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isDynamic()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isMirroringRemoteQueue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getGlobalShuffleMode()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v2, -0x1

    .line 21
    if-eq v0, v2, :cond_2

    .line 22
    .line 23
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getGlobalShuffleMode()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iget p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 29
    .line 30
    :goto_0
    const/4 v0, 0x1

    .line 31
    if-ne p0, v0, :cond_3

    .line 32
    .line 33
    return v0

    .line 34
    :cond_3
    if-eq p2, v0, :cond_4

    .line 35
    .line 36
    const/4 p0, 0x5

    .line 37
    if-eq p2, p0, :cond_4

    .line 38
    .line 39
    const/4 p0, 0x6

    .line 40
    if-ne p2, p0, :cond_5

    .line 41
    .line 42
    :cond_4
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getShuffleMode()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-ne p0, v0, :cond_5

    .line 47
    .line 48
    return v0

    .line 49
    :cond_5
    return v1
.end method

.method private updateAutoPlayAccountFlags(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playbackStoreConfig:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->updateAutoPlayAccountFlags(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private updateProviderItemsInternal(Landroid/util/Pair;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Pair<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;",
            ">;",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;",
            ")V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 5
    .line 6
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getSizeAcrossProviders()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    sub-int v3, v1, v2

    .line 21
    .line 22
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 23
    .line 24
    invoke-virtual {v4}, Landroid/util/LruCache;->size()I

    .line 25
    .line 26
    .line 27
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 28
    .line 29
    invoke-virtual {v4}, Landroid/util/LruCache;->evictAll()V

    .line 30
    .line 31
    .line 32
    sget-object v4, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;->ItemChangeMove:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x1

    .line 36
    if-ne p2, v4, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateState()V

    .line 39
    .line 40
    .line 41
    move p2, v6

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto/16 :goto_a

    .line 45
    .line 46
    :cond_0
    move p2, v5

    .line 47
    :goto_0
    const/4 v4, -0x1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;->getPreUpdateIndex()I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move v7, v4

    .line 56
    :goto_1
    if-eqz p1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;->getPostUpdateIndex()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move p1, v4

    .line 64
    :goto_2
    const/4 v8, 0x2

    .line 65
    if-gez v3, :cond_4

    .line 66
    .line 67
    if-ne p1, v4, :cond_4

    .line 68
    .line 69
    if-eq v7, v4, :cond_4

    .line 70
    .line 71
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 72
    .line 73
    invoke-virtual {p2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-nez p2, :cond_3

    .line 78
    .line 79
    move p2, v4

    .line 80
    goto :goto_3

    .line 81
    :cond_3
    iget p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 82
    .line 83
    sub-int/2addr p2, v6

    .line 84
    invoke-static {v5, p2}, Ljava/lang/Math;->max(II)I

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    :goto_3
    iput p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 89
    .line 90
    const/4 p2, 0x0

    .line 91
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 92
    .line 93
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 94
    .line 95
    move p2, v6

    .line 96
    move v9, v8

    .line 97
    goto :goto_4

    .line 98
    :cond_4
    const/16 v9, 0x8

    .line 99
    .line 100
    :goto_4
    iget-object v10, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 101
    .line 102
    invoke-virtual {v10, v1}, Lcom/apple/android/music/playback/util/LongArrayList;->ensureCapacity(I)V

    .line 103
    .line 104
    .line 105
    if-eq v7, v4, :cond_8

    .line 106
    .line 107
    if-eq p1, v4, :cond_8

    .line 108
    .line 109
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shouldHandleCurrentPlaybackMove(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_8

    .line 114
    .line 115
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    move v4, v5

    .line 120
    :goto_5
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    if-ge v5, v9, :cond_6

    .line 125
    .line 126
    invoke-static {v1, v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueId(II)J

    .line 127
    .line 128
    .line 129
    move-result-wide v9

    .line 130
    iget-object v11, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 131
    .line 132
    invoke-virtual {v11}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 133
    .line 134
    .line 135
    move-result v11

    .line 136
    if-ge v4, v11, :cond_5

    .line 137
    .line 138
    iget-object v11, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 139
    .line 140
    invoke-virtual {v11, v4}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 141
    .line 142
    .line 143
    move-result-wide v11

    .line 144
    invoke-static {v11, v12}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 145
    .line 146
    .line 147
    move-result v11

    .line 148
    if-ne v11, v1, :cond_5

    .line 149
    .line 150
    iget-object v11, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 151
    .line 152
    invoke-virtual {v11, v4, v9, v10}, Lcom/apple/android/music/playback/util/LongArrayList;->set(IJ)V

    .line 153
    .line 154
    .line 155
    goto :goto_6

    .line 156
    :cond_5
    iget-object v11, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 157
    .line 158
    invoke-virtual {v11, v4, v9, v10}, Lcom/apple/android/music/playback/util/LongArrayList;->add(IJ)V

    .line 159
    .line 160
    .line 161
    :goto_6
    add-int/lit8 v4, v4, 0x1

    .line 162
    .line 163
    add-int/lit8 v5, v5, 0x1

    .line 164
    .line 165
    goto :goto_5

    .line 166
    :cond_6
    if-eq v7, p1, :cond_7

    .line 167
    .line 168
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 169
    .line 170
    invoke-virtual {v1, v7}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 171
    .line 172
    .line 173
    move-result-wide v4

    .line 174
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 175
    .line 176
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 177
    .line 178
    .line 179
    move-result-wide v9

    .line 180
    invoke-virtual {v1, v7, v9, v10}, Lcom/apple/android/music/playback/util/LongArrayList;->set(IJ)V

    .line 181
    .line 182
    .line 183
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 184
    .line 185
    invoke-virtual {v1, p1, v4, v5}, Lcom/apple/android/music/playback/util/LongArrayList;->set(IJ)V

    .line 186
    .line 187
    .line 188
    :cond_7
    iput p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 189
    .line 190
    const/16 v9, 0x9

    .line 191
    .line 192
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 193
    .line 194
    invoke-virtual {p1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    sub-int/2addr p1, v6

    .line 199
    :goto_7
    if-ltz p1, :cond_b

    .line 200
    .line 201
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 202
    .line 203
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 204
    .line 205
    .line 206
    move-result-wide v4

    .line 207
    invoke-static {v4, v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    invoke-static {v4, v5}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    if-eq v1, v5, :cond_9

    .line 220
    .line 221
    goto :goto_8

    .line 222
    :cond_9
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-lt v4, v1, :cond_a

    .line 227
    .line 228
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 229
    .line 230
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->remove(I)J

    .line 231
    .line 232
    .line 233
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 234
    .line 235
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->onItemIndexRemoved(I)Z

    .line 236
    .line 237
    .line 238
    :cond_a
    :goto_8
    add-int/lit8 p1, p1, -0x1

    .line 239
    .line 240
    goto :goto_7

    .line 241
    :cond_b
    if-eqz p2, :cond_d

    .line 242
    .line 243
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getInsertionNotificationMode()I

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    if-ne p1, v8, :cond_c

    .line 248
    .line 249
    new-instance p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 250
    .line 251
    invoke-direct {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;-><init>()V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p1, v9}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setInsertionType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    const/4 p2, 0x3

    .line 259
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setContainerType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    invoke-virtual {p1, v6}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setItemType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    sub-int/2addr v2, v6

    .line 268
    invoke-virtual {p1, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setIndex(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    invoke-virtual {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->setNumOfItems(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    goto :goto_9

    .line 281
    :cond_c
    new-instance p1, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;

    .line 282
    .line 283
    invoke-direct {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;-><init>()V

    .line 284
    .line 285
    .line 286
    :goto_9
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->notifyQueueItemsChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 287
    .line 288
    .line 289
    :cond_d
    monitor-exit p0

    .line 290
    return-void

    .line 291
    :goto_a
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 292
    throw p1
.end method

.method private updateProviderMetadata(IILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1, p2, p3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->updatePlaybackMetadataForIndex(ILjava/util/List;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw p1
.end method

.method private updateSoftQueueProviderAfterRemove(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eq v0, p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 15
    .line 16
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdForNextProviderAfterIndex(I)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    const-wide/16 v2, -0x1

    .line 21
    .line 22
    cmp-long p1, v0, v2

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 27
    .line 28
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 32
    .line 33
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 47
    .line 48
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdForPreviousProviderAfterIndex(I)J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    cmp-long p1, v0, v2

    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 57
    .line 58
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 62
    .line 63
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 72
    .line 73
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 74
    .line 75
    return-void

    .line 76
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 77
    .line 78
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 79
    .line 80
    .line 81
    const/4 p1, 0x0

    .line 82
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 83
    .line 84
    return-void
.end method

.method private updateUpcomingItems(Ljava/util/ArrayList;ILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;I",
            "Lcom/apple/android/music/playback/util/LongArrayList;",
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            ">;",
            "Landroid/util/LruCache<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 6
    .line 7
    iput p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 8
    .line 9
    iput-object p3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 10
    .line 11
    iput-object p4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/util/LruCache;->evictAll()V

    .line 16
    .line 17
    .line 18
    iput-object p5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 21
    .line 22
    const/16 p2, 0x12

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 29
    .line 30
    .line 31
    new-instance p1, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;

    .line 32
    .line 33
    invoke-direct {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;-><init>()V

    .line 34
    .line 35
    .line 36
    const/4 p2, 0x1

    .line 37
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->setShuffleModeChanged(Z)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 41
    .line 42
    const/16 p3, 0xe

    .line 43
    .line 44
    invoke-virtual {p2, p3, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 52
    .line 53
    const/16 p2, 0xb

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 59
    .line 60
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 68
    .line 69
    const/16 p2, 0xa

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 75
    .line 76
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 81
    .line 82
    .line 83
    monitor-exit p0

    .line 84
    return-void

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    throw p1
.end method

.method private validateQueueIdsArray(ILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/android/music/playback/util/LongArrayList;",
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    move v0, p1

    .line 3
    move p1, p0

    .line 4
    :goto_0
    if-ge p0, v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {p2, p0}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    invoke-virtual {p3, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 19
    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    invoke-static {v1, v2}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, p0}, Lcom/apple/android/music/playback/util/LongArrayList;->remove(I)J

    .line 26
    .line 27
    .line 28
    add-int/lit8 v0, v0, -0x1

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    :cond_0
    add-int/lit8 p0, p0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return p1
.end method


# virtual methods
.method public addItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 3

    .line 1
    iput p2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lastInsertionType:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-gez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 12
    .line 13
    const/16 v1, 0x17

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 23
    .line 24
    const/16 v1, 0x18

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v0, v1, p2, v2, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 32
    .line 33
    .line 34
    iget-boolean p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->accountFlagsRefreshed:Z

    .line 35
    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->refreshAccountFlags()V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public addListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public canAddItems(I)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_3

    .line 3
    .line 4
    const/4 v1, 0x5

    .line 5
    if-eq p1, v1, :cond_3

    .line 6
    .line 7
    const/4 v1, 0x6

    .line 8
    if-ne p1, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/16 v1, 0xa

    .line 12
    .line 13
    if-ne p1, v1, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    xor-int/2addr p0, v0

    .line 22
    return p0

    .line 23
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 24
    .line 25
    if-nez p0, :cond_2

    .line 26
    .line 27
    return v0

    .line 28
    :cond_2
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->canAddToPlaybackQueue(I)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_3

    .line 33
    .line 34
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :cond_3
    :goto_0
    return v0
.end method

.method public canEdit()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isEditable()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public canSetContinuousPlaybackMode()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_6

    .line 7
    :cond_0
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    move v2, v3

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move v2, v1

    .line 17
    :goto_0
    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 21
    .line 22
    new-instance v4, Landroidx/fragment/app/r;

    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    invoke-direct {v4, v0, v5}, Landroidx/fragment/app/r;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0, v2, v4}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->enumSparseArray(Landroid/util/SparseArray;Lw2/a;)V

    .line 29
    .line 30
    .line 31
    move v2, v1

    .line 32
    move v4, v2

    .line 33
    :goto_1
    iget-object v5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 34
    .line 35
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-ge v2, v5, :cond_6

    .line 40
    .line 41
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 42
    .line 43
    invoke-interface {v4, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    move v4, v1

    .line 55
    :goto_2
    if-eq v4, v3, :cond_4

    .line 56
    .line 57
    const/4 v5, 0x5

    .line 58
    if-ne v4, v5, :cond_3

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    move v4, v1

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    :goto_3
    move v4, v3

    .line 64
    :goto_4
    if-eqz v4, :cond_5

    .line 65
    .line 66
    goto :goto_5

    .line 67
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_6
    :goto_5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-eqz p0, :cond_7

    .line 75
    .line 76
    if-eqz v4, :cond_7

    .line 77
    .line 78
    return v3

    .line 79
    :cond_7
    :goto_6
    return v1
.end method

.method public canSetRadioLikeStateForIndex(I)Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    if-ltz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ge p1, v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->canSetRadioLikeStateForIndex(I)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    monitor-exit p0

    .line 41
    return p1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 p1, 0x0

    .line 45
    monitor-exit p0

    .line 46
    return p1

    .line 47
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    throw p1
.end method

.method public canSetRepeatMode()Z
    .locals 3

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 14
    .line 15
    new-instance v2, Lcom/apple/android/music/playback/queue/g;

    .line 16
    .line 17
    invoke-direct {v2, v0}, Lcom/apple/android/music/playback/queue/g;-><init>(Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->enumSparseArray(Landroid/util/SparseArray;Lw2/a;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
.end method

.method public canSetShuffleMode()Z
    .locals 4

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 14
    .line 15
    new-instance v2, Lcom/apple/android/music/common/activity/h;

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-direct {v2, v0, v3}, Lcom/apple/android/music/common/activity/h;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->enumSparseArray(Landroid/util/SparseArray;Lw2/a;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public clampItemIndex(I)I
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-gez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getRepeatMode()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    monitor-exit p0

    .line 18
    return p1

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    add-int/2addr p1, v0

    .line 22
    rem-int/2addr p1, v0

    .line 23
    monitor-exit p0

    .line 24
    return p1

    .line 25
    :cond_1
    if-lt p1, v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getRepeatMode()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    add-int/lit8 v0, v0, -0x1

    .line 34
    .line 35
    monitor-exit p0

    .line 36
    return v0

    .line 37
    :cond_2
    rem-int/2addr p1, v0

    .line 38
    monitor-exit p0

    .line 39
    return p1

    .line 40
    :cond_3
    monitor-exit p0

    .line 41
    return p1

    .line 42
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw p1
.end method

.method public clearQueueSection()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    goto :goto_2

    .line 14
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->getStartIndex()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->getEndIndex()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-gt v1, v2, :cond_1

    .line 32
    .line 33
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v1, 0x0

    .line 50
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-ge v1, v2, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Ljava/lang/Long;

    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 63
    .line 64
    .line 65
    move-result-wide v2

    .line 66
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->removeItemInternal(J)V

    .line 67
    .line 68
    .line 69
    add-int/lit8 v1, v1, 0x1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->reset()V

    .line 75
    .line 76
    .line 77
    monitor-exit p0

    .line 78
    return-void

    .line 79
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    throw v0
.end method

.method public getAllItems()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->populateAllItems()V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-object v0

    .line 16
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v0
.end method

.method public getContainerArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerArtworkToken()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public getContainerCloudLibraryUniversalId(I)Ljava/lang/String;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ltz p1, :cond_2

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-lt p1, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 15
    .line 16
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerCloudLibraryUniversalId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    monitor-exit p0

    .line 39
    return-object p1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    monitor-exit p0

    .line 43
    return-object v0

    .line 44
    :cond_2
    :goto_0
    monitor-exit p0

    .line 45
    return-object v0

    .line 46
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p1
.end method

.method public getContainerHashIdAtIndex(I)Ljava/lang/String;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ltz p1, :cond_2

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-lt p1, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 15
    .line 16
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerHashId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    monitor-exit p0

    .line 39
    return-object p1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    monitor-exit p0

    .line 43
    return-object v0

    .line 44
    :cond_2
    :goto_0
    monitor-exit p0

    .line 45
    return-object v0

    .line 46
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p1
.end method

.method public getContainerIndexAtIndex(I)I
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    if-ltz p1, :cond_1

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lt p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    monitor-exit p0

    .line 24
    return p1

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 28
    monitor-exit p0

    .line 29
    return p1

    .line 30
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1
.end method

.method public getContainerPersistentIdAtIndex(I)J
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x0

    .line 3
    .line 4
    if-ltz p1, :cond_2

    .line 5
    .line 6
    :try_start_0
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 7
    .line 8
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-lt p1, v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 16
    .line 17
    invoke-virtual {v2, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    invoke-static {v2, v3}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 26
    .line 27
    invoke-virtual {v2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerPersistentId()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    monitor-exit p0

    .line 40
    return-wide v0

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    monitor-exit p0

    .line 44
    return-wide v0

    .line 45
    :cond_2
    :goto_0
    monitor-exit p0

    .line 46
    return-wide v0

    .line 47
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    throw p1
.end method

.method public getContainerStoreIdAtIndex(I)Ljava/lang/String;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ltz p1, :cond_2

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-lt p1, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 15
    .line 16
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    monitor-exit p0

    .line 39
    return-object p1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    monitor-exit p0

    .line 43
    return-object v0

    .line 44
    :cond_2
    :goto_0
    monitor-exit p0

    .line 45
    return-object v0

    .line 46
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p1
.end method

.method public getContainerTypeAtIndex(I)I
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ltz p1, :cond_2

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-lt p1, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 15
    .line 16
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    monitor-exit p0

    .line 39
    return p1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    monitor-exit p0

    .line 43
    return v0

    .line 44
    :cond_2
    :goto_0
    monitor-exit p0

    .line 45
    return v0

    .line 46
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p1
.end method

.method public getContinuousPlaybackMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 2
    .line 3
    return p0
.end method

.method public getCurrentIndex()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw v0
.end method

.method public getFeatureNameAtIndex(I)Ljava/lang/String;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ltz p1, :cond_2

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-lt p1, v1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 15
    .line 16
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getFeatureName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    :goto_0
    monitor-exit p0

    .line 42
    return-object v0

    .line 43
    :cond_2
    :goto_1
    monitor-exit p0

    .line 44
    return-object v0

    .line 45
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p1
.end method

.method public getIdAtIndex(I)J
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    if-ltz p1, :cond_1

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lt p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    monitor-exit p0

    .line 20
    return-wide v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    const-wide/16 v0, -0x1

    .line 24
    .line 25
    monitor-exit p0

    .line 26
    return-wide v0

    .line 27
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw p1
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getItemAtIndex(ILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    move-result-object p1

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    .line 3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public getItemAtIndex(ILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;Landroid/util/LruCache;)Lcom/apple/android/music/playback/model/PlayerQueueItem;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/android/music/playback/util/LongArrayList;",
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            ">;",
            "Landroid/util/LruCache<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;"
        }
    .end annotation

    const/4 v0, 0x0

    if-ltz p1, :cond_4

    .line 4
    invoke-virtual {p2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    move-result v1

    if-lt p1, v1, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p2, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    move-result-wide v1

    .line 6
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-virtual {p4, p2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    if-eqz p2, :cond_1

    return-object p2

    .line 7
    :cond_1
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    move-result p2

    .line 8
    invoke-virtual {p3, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    if-nez p2, :cond_2

    return-object v0

    .line 9
    :cond_2
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    move-result p3

    .line 10
    invoke-interface {p2, p3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    move-result-object p2

    if-nez p2, :cond_3

    return-object v0

    .line 11
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->contains(I)Z

    move-result p0

    .line 12
    new-instance p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;

    invoke-direct {p1, p2, v1, v2, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;JZ)V

    .line 13
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    invoke-virtual {p4, p0, p1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1

    .line 14
    :cond_4
    :goto_0
    invoke-virtual {p2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    return-object v0
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    monitor-exit p0

    .line 9
    return v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw v0
.end method

.method public getItemProviderWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/sqlite/SQLiteException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->databaseHelper:Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getLastInsertionType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lastInsertionType:I

    .line 2
    .line 3
    return p0
.end method

.method public getPAFLastAutoPlaySeededId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->lastAutoPlaySeededId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getQueueHasMultipleContainers()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    .line 4
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 8
    .line 9
    new-instance v2, Landroidx/fragment/app/q;

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-direct {v2, v0, v3}, Landroidx/fragment/app/q;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->enumSparseArray(Landroid/util/SparseArray;Lw2/a;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x1

    .line 23
    if-le v0, v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    :goto_0
    monitor-exit p0

    .line 28
    return v1

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw v0
.end method

.method public getQueueSectionWindow()Lcom/apple/android/music/playback/queue/QueueSectionWindow;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 2
    .line 3
    return-object p0
.end method

.method public getQueueUUID()Ljava/util/UUID;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueUUID:Ljava/util/UUID;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRepeatMode()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isDynamic()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    monitor-exit p0

    .line 14
    return v0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->repeatMode:I

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v0
.end method

.method public getRepeatableItemCount()I
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->canSetRepeatMode()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return v1

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    if-eq v0, v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getItemCount()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    monitor-exit p0

    .line 23
    return v0

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 25
    .line 26
    const/4 v2, 0x6

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-ne v0, v2, :cond_2

    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 36
    .line 37
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getStartItemIndex()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    monitor-exit p0

    .line 42
    return v0

    .line 43
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    add-int/lit8 v0, v0, -0x1

    .line 50
    .line 51
    :goto_0
    if-ltz v0, :cond_4

    .line 52
    .line 53
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 54
    .line 55
    invoke-virtual {v3, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 56
    .line 57
    .line 58
    move-result-wide v3

    .line 59
    invoke-static {v3, v4}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 64
    .line 65
    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 70
    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    invoke-interface {v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eq v3, v2, :cond_3

    .line 78
    .line 79
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 80
    .line 81
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    add-int/lit8 v1, v1, -0x1

    .line 86
    .line 87
    sub-int/2addr v1, v0

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    add-int/lit8 v0, v0, -0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    sub-int/2addr v0, v1

    .line 99
    monitor-exit p0

    .line 100
    return v0

    .line 101
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    throw v0
.end method

.method public getShuffleMode()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isDynamic()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    monitor-exit p0

    .line 14
    return v0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->isCurrentIndexInSoftQueue()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 24
    .line 25
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getShuffleMode()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 32
    .line 33
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getShuffleMode()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    monitor-exit p0

    .line 38
    return v0

    .line 39
    :cond_1
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 40
    .line 41
    monitor-exit p0

    .line 42
    return v0

    .line 43
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    throw v0
.end method

.method public getSourceContainerTitle()Ljava/lang/String;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sourceContainerTitle:Ljava/lang/String;

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw v0
.end method

.method public getStartIndex()I
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->adjustStartIndex(II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    monitor-exit p0

    .line 14
    return v0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v0
.end method

.method public getUpcomingItems()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->populateUpcomingItems()V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-object v0

    .line 16
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v0
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 9

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    return v1

    .line 9
    :pswitch_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->handleDynamicProviderItemsUpdated(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 14
    .line 15
    .line 16
    return v2

    .line 17
    :pswitch_1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->handleAudioQualityChanged()V

    .line 18
    .line 19
    .line 20
    return v2

    .line 21
    :pswitch_2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 38
    .line 39
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;

    .line 42
    .line 43
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onPlaybackModeChange(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    return v2

    .line 48
    :pswitch_3
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 49
    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move v1, v2

    .line 54
    :goto_1
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->setContinuousPlaybackInternal(Z)V

    .line 55
    .line 56
    .line 57
    return v2

    .line 58
    :pswitch_4
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->removeProviderInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 63
    .line 64
    .line 65
    return v2

    .line 66
    :pswitch_5
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 69
    .line 70
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 71
    .line 72
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->prepareProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 73
    .line 74
    .line 75
    return v2

    .line 76
    :pswitch_6
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->databaseHelper:Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;->deleteProviderData()V

    .line 79
    .line 80
    .line 81
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 82
    .line 83
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 84
    .line 85
    .line 86
    return v2

    .line 87
    :pswitch_7
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 88
    .line 89
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_2

    .line 98
    .line 99
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    check-cast v1, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 104
    .line 105
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 108
    .line 109
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_2
    return v2

    .line 114
    :pswitch_8
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast p1, Ljava/lang/Exception;

    .line 117
    .line 118
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 119
    .line 120
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_3

    .line 129
    .line 130
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    check-cast v1, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 135
    .line 136
    invoke-interface {v1, p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onPlaybackQueueError(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/lang/Exception;)V

    .line 137
    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_3
    return v2

    .line 141
    :pswitch_9
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast p1, Landroid/util/Pair;

    .line 144
    .line 145
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 146
    .line 147
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-eqz v1, :cond_4

    .line 156
    .line 157
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    check-cast v1, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 162
    .line 163
    iget-object v3, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 166
    .line 167
    iget-object v4, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v4, Ljava/lang/Exception;

    .line 170
    .line 171
    invoke-interface {v1, p0, v3, v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onPlaybackQueueItemProviderError(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/lang/Exception;)V

    .line 172
    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_4
    return v2

    .line 176
    :pswitch_a
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 177
    .line 178
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    if-eqz v1, :cond_5

    .line 187
    .line 188
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    check-cast v1, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 193
    .line 194
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v3, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 197
    .line 198
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onPlaybackQueueItemMetadataChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 199
    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_5
    return v2

    .line 203
    :pswitch_b
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 204
    .line 205
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-eqz v0, :cond_6

    .line 214
    .line 215
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    check-cast v0, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 220
    .line 221
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onPlaybackQueueTimelineInvalidated(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 222
    .line 223
    .line 224
    goto :goto_6

    .line 225
    :cond_6
    return v2

    .line 226
    :pswitch_c
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 227
    .line 228
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    if-eqz v1, :cond_7

    .line 237
    .line 238
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    check-cast v1, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 243
    .line 244
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 245
    .line 246
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V

    .line 247
    .line 248
    .line 249
    goto :goto_7

    .line 250
    :cond_7
    return v2

    .line 251
    :pswitch_d
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 252
    .line 253
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    if-eqz v1, :cond_8

    .line 262
    .line 263
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    check-cast v1, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 268
    .line 269
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 270
    .line 271
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V

    .line 272
    .line 273
    .line 274
    goto :goto_8

    .line 275
    :cond_8
    return v2

    .line 276
    :pswitch_e
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 277
    .line 278
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    if-eqz v1, :cond_9

    .line 287
    .line 288
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    check-cast v1, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 293
    .line 294
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 295
    .line 296
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 297
    .line 298
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V

    .line 299
    .line 300
    .line 301
    goto :goto_9

    .line 302
    :cond_9
    return v2

    .line 303
    :pswitch_f
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 304
    .line 305
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 310
    .line 311
    .line 312
    move-result v1

    .line 313
    if-eqz v1, :cond_a

    .line 314
    .line 315
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    check-cast v1, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 320
    .line 321
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;

    .line 324
    .line 325
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onPlaybackQueueUpdated(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V

    .line 326
    .line 327
    .line 328
    goto :goto_a

    .line 329
    :cond_a
    return v2

    .line 330
    :pswitch_10
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 331
    .line 332
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    if-eqz v1, :cond_b

    .line 341
    .line 342
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    check-cast v1, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;

    .line 347
    .line 348
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 349
    .line 350
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;->onPlaybackQueueChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V

    .line 351
    .line 352
    .line 353
    goto :goto_b

    .line 354
    :cond_b
    return v2

    .line 355
    :pswitch_11
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 356
    .line 357
    iget v1, p1, Landroid/os/Message;->arg2:I

    .line 358
    .line 359
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 360
    .line 361
    check-cast p1, Ljava/util/List;

    .line 362
    .line 363
    invoke-direct {p0, v0, v1, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->updateProviderMetadata(IILjava/util/List;)V

    .line 364
    .line 365
    .line 366
    return v2

    .line 367
    :pswitch_12
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->saveItemsInternal()V

    .line 368
    .line 369
    .line 370
    return v2

    .line 371
    :pswitch_13
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->savePropertiesInternal()V

    .line 372
    .line 373
    .line 374
    return v2

    .line 375
    :pswitch_14
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->loadStateInternal()V

    .line 376
    .line 377
    .line 378
    return v2

    .line 379
    :pswitch_15
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->handleContentRestrictionsChanged()V

    .line 380
    .line 381
    .line 382
    return v2

    .line 383
    :pswitch_16
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 384
    .line 385
    check-cast v0, Landroid/util/Pair;

    .line 386
    .line 387
    invoke-static {}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;->values()[Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 392
    .line 393
    aget-object p1, v1, p1

    .line 394
    .line 395
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->updateProviderItemsInternal(Landroid/util/Pair;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;)V

    .line 396
    .line 397
    .line 398
    return v2

    .line 399
    :pswitch_17
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 400
    .line 401
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 402
    .line 403
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->setRadioLikeStateInternal(II)V

    .line 404
    .line 405
    .line 406
    return v2

    .line 407
    :pswitch_18
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 408
    .line 409
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 410
    .line 411
    if-nez p1, :cond_c

    .line 412
    .line 413
    goto :goto_c

    .line 414
    :cond_c
    move v1, v2

    .line 415
    :goto_c
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->setShuffleModeInternal(IZ)V

    .line 416
    .line 417
    .line 418
    return v2

    .line 419
    :pswitch_19
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 420
    .line 421
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->setRepeatModeInternal(I)V

    .line 422
    .line 423
    .line 424
    return v2

    .line 425
    :pswitch_1a
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 426
    .line 427
    check-cast v0, Landroid/util/Pair;

    .line 428
    .line 429
    invoke-static {p1}, Lcom/apple/android/music/playback/util/HandlerUtil;->unpackLongFromMessageArgs(Landroid/os/Message;)J

    .line 430
    .line 431
    .line 432
    move-result-wide v4

    .line 433
    iget-object p1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 434
    .line 435
    check-cast p1, Ljava/lang/Long;

    .line 436
    .line 437
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 438
    .line 439
    .line 440
    move-result-wide v6

    .line 441
    iget-object p1, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 442
    .line 443
    check-cast p1, Ljava/lang/Integer;

    .line 444
    .line 445
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 446
    .line 447
    .line 448
    move-result v8

    .line 449
    move-object v3, p0

    .line 450
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->moveItemInternal(JJI)V

    .line 451
    .line 452
    .line 453
    return v2

    .line 454
    :pswitch_1b
    move-object v3, p0

    .line 455
    invoke-static {p1}, Lcom/apple/android/music/playback/util/HandlerUtil;->unpackLongFromMessageArgs(Landroid/os/Message;)J

    .line 456
    .line 457
    .line 458
    move-result-wide p0

    .line 459
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->removeItemInternal(J)V

    .line 460
    .line 461
    .line 462
    return v2

    .line 463
    :pswitch_1c
    move-object v3, p0

    .line 464
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 465
    .line 466
    check-cast p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 467
    .line 468
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 469
    .line 470
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->addItemsInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 471
    .line 472
    .line 473
    return v2

    .line 474
    nop

    .line 475
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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

.method public indexOfId(J)I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 3
    .line 4
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/playback/util/LongArrayList;->indexOf(J)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    monitor-exit p0

    .line 9
    return p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw p1
.end method

.method public isItemAtIndexPlayable(I)Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    if-ltz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ge p1, v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->isPlayableItem(Lcom/apple/android/music/playback/model/PlayerQueueItem;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    monitor-exit p0

    .line 28
    return p1

    .line 29
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p1
.end method

.method public moveItemWithId(JJI)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/util/HandlerUtil;->packLongIntoMessageArgs(Landroid/os/Message;J)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/Thread;

    .line 2
    .line 3
    const-string v0, "PlaybackQueueManager:Executor"

    .line 4
    .line 5
    invoke-direct {p0, p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public nextItemIndexForIndex(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getRepeatMode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->nextItemIndexForIndexWithRepeatMode(II)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public nextPlaybackIndexForIndex(I)I
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getRepeatMode()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return p1

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->nextItemIndexForIndex(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    monitor-exit p0

    .line 18
    return p1

    .line 19
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p1
.end method

.method public onAudioQualityChanged()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x1c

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

.method public onContentRestrictionsChanged()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x8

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

.method public onPlaybackMetadataUpdated(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 3
    .line 4
    iget v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 19
    .line 20
    const/16 v3, 0xc

    .line 21
    .line 22
    invoke-virtual {v1, v3, v2, v0, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 27
    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw p1
.end method

.method public onProviderError(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/io/IOException;)V
    .locals 4

    .line 1
    const-string v0, "onProviderError() id: %d %s"

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    filled-new-array {v1, p1}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    monitor-enter p0

    .line 19
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->pendingProviders:Landroid/util/SparseArray;

    .line 20
    .line 21
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->remove(I)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x1

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    const/4 v0, -0x1

    .line 59
    iput v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    iput v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->repeatMode:I

    .line 63
    .line 64
    iput v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 65
    .line 66
    const/4 v2, 0x0

    .line 67
    iput-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 68
    .line 69
    iput-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 70
    .line 71
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 72
    .line 73
    const/16 v3, 0xd

    .line 74
    .line 75
    invoke-virtual {v2, v3, v1, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->loadCondition:Landroid/os/ConditionVariable;

    .line 83
    .line 84
    invoke-virtual {v0}, Landroid/os/ConditionVariable;->open()V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    goto :goto_1

    .line 90
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 91
    .line 92
    .line 93
    :cond_1
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    invoke-interface {p1, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->release(Z)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 98
    .line 99
    const/16 v0, 0x14

    .line 100
    .line 101
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 114
    throw p1
.end method

.method public onProviderItemMetadataChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    invoke-static {v0, p2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueId(II)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 11
    .line 12
    invoke-virtual {v2, v0, v1}, Lcom/apple/android/music/playback/util/LongArrayList;->indexOf(J)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, -0x1

    .line 17
    if-ne v2, v3, :cond_0

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return-void

    .line 31
    :cond_1
    new-instance p2, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;

    .line 32
    .line 33
    invoke-direct {p2, p1, v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;J)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 37
    .line 38
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p1, v0, p2}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getCurrentIndex()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eq v2, p1, :cond_2

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return-void

    .line 53
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 54
    .line 55
    const/16 v0, 0x13

    .line 56
    .line 57
    invoke-virtual {p1, v0, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 62
    .line 63
    .line 64
    monitor-exit p0

    .line 65
    return-void

    .line 66
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    throw p1
.end method

.method public onProviderItemsChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isDynamic()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 8
    .line 9
    const/16 p2, 0x1d

    .line 10
    .line 11
    invoke-virtual {p0, p2, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-static {p1, p3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 p3, 0x7

    .line 31
    invoke-virtual {p0, p3, p2, v0, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onProviderPrepared(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 5

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->pendingProviders:Landroid/util/SparseArray;

    .line 6
    .line 7
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/util/Pair;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x1

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->pendingProviders:Landroid/util/SparseArray;

    .line 22
    .line 23
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-virtual {v3, v4}, Landroid/util/SparseArray;->remove(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->cancellationContext()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->isCanceled()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 42
    .line 43
    iget-object v3, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v3, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 52
    .line 53
    invoke-virtual {p1, v2, v3, v1, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    goto :goto_2

    .line 63
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 72
    .line 73
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 77
    .line 78
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_2

    .line 88
    .line 89
    const/4 p1, 0x0

    .line 90
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 91
    .line 92
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 93
    .line 94
    iget p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 95
    .line 96
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->adjustStartIndex(II)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    iput p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 107
    .line 108
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 109
    .line 110
    const/16 v0, 0xd

    .line 111
    .line 112
    invoke-virtual {p1, v0, v2, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->loadCondition:Landroid/os/ConditionVariable;

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/os/ConditionVariable;->open()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sendAllModeChangedMessage()V

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 129
    .line 130
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_4

    .line 139
    .line 140
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 145
    .line 146
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_3
    invoke-interface {p1, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->release(Z)V

    .line 151
    .line 152
    .line 153
    :cond_4
    :goto_1
    monitor-exit p0

    .line 154
    return-void

    .line 155
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 156
    throw p1
.end method

.method public onStateLoadCompleted()V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-gez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    move-object v4, p0

    .line 19
    goto :goto_2

    .line 20
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    :goto_1
    if-ge v1, v0, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    move-object v3, v2

    .line 35
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 36
    .line 37
    invoke-interface {v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersToRestore:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    iget-object v5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 46
    .line 47
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 48
    .line 49
    iget-object v7, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    move-object v8, p0

    .line 52
    move-object v4, p0

    .line 53
    :try_start_1
    invoke-interface/range {v3 .. v8}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/util/concurrent/ExecutorService;Landroid/os/Handler;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    move-object p0, v4

    .line 59
    goto :goto_1

    .line 60
    :catchall_1
    move-exception v0

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    move-object v4, p0

    .line 63
    if-nez v0, :cond_2

    .line 64
    .line 65
    invoke-direct {v4}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->clearDatabaseHelper()V

    .line 66
    .line 67
    .line 68
    iget-object p0, v4, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->loadCondition:Landroid/os/ConditionVariable;

    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/os/ConditionVariable;->open()V

    .line 71
    .line 72
    .line 73
    :cond_2
    monitor-exit v4

    .line 74
    return-void

    .line 75
    :goto_2
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 76
    throw v0
.end method

.method public onStateLoadError(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance p1, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 3
    .line 4
    invoke-direct {p1}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>()V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 8
    .line 9
    new-instance p1, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 10
    .line 11
    invoke-direct {p1}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 15
    .line 16
    new-instance p1, Landroid/util/SparseArray;

    .line 17
    .line 18
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 27
    .line 28
    .line 29
    new-instance p1, Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 30
    .line 31
    invoke-direct {p1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 35
    .line 36
    new-instance p1, Landroid/util/Pair;

    .line 37
    .line 38
    const/4 v1, -0x1

    .line 39
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-direct {p1, v2, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionBeforeShuffle:Landroid/util/Pair;

    .line 51
    .line 52
    iput v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 53
    .line 54
    iput v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->repeatMode:I

    .line 55
    .line 56
    iput v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    iput p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 60
    .line 61
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->clearDatabaseHelper()V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->loadCondition:Landroid/os/ConditionVariable;

    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/os/ConditionVariable;->open()V

    .line 67
    .line 68
    .line 69
    monitor-exit p0

    .line 70
    return-void

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    throw p1
.end method

.method public populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    if-ltz p2, :cond_2

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lt p2, v0, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, p2}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIndex(J)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 28
    .line 29
    invoke-virtual {v1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 34
    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    invoke-interface {p2, p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    :goto_0
    monitor-exit p0

    .line 44
    return-void

    .line 45
    :cond_2
    :goto_1
    monitor-exit p0

    .line 46
    return-void

    .line 47
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    throw p1
.end method

.method public previousItemIndexForIndex(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getRepeatMode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->previousItemIndexForIndexAndRepeatMode(II)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public previousPlaybackIndexForIndex(I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->previousItemIndexForIndex(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public readQueueItems(Ljava/io/ObjectInputStream;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    if-ge v3, v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readLong()J

    .line 15
    .line 16
    .line 17
    move-result-wide v4

    .line 18
    invoke-virtual {v1, v4, v5}, Lcom/apple/android/music/playback/util/LongArrayList;->add(J)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v3, v3, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    new-instance v4, Landroid/util/SparseArray;

    .line 32
    .line 33
    invoke-direct {v4, v3}, Landroid/util/SparseArray;-><init>(I)V

    .line 34
    .line 35
    .line 36
    move v5, v2

    .line 37
    :goto_1
    if-ge v5, v3, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    check-cast v6, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 44
    .line 45
    invoke-interface {v6}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 46
    .line 47
    .line 48
    invoke-interface {v6}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    invoke-virtual {v4, v7, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v5, v5, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    new-instance v7, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 71
    .line 72
    invoke-direct {v7, v6}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>(I)V

    .line 73
    .line 74
    .line 75
    :goto_2
    if-ge v2, v6, :cond_2

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readLong()J

    .line 78
    .line 79
    .line 80
    move-result-wide v8

    .line 81
    invoke-virtual {v7, v8, v9}, Lcom/apple/android/music/playback/util/LongArrayList;->add(J)V

    .line 82
    .line 83
    .line 84
    add-int/lit8 v2, v2, 0x1

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_2
    invoke-virtual {v7}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 88
    .line 89
    .line 90
    invoke-direct {p0, v0, v1, v4}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateQueueIdsArray(ILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    invoke-direct {p0, v6, v7, v4}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateQueueIdsArray(ILcom/apple/android/music/playback/util/LongArrayList;Landroid/util/SparseArray;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    or-int/2addr p1, v0

    .line 99
    if-eqz p1, :cond_3

    .line 100
    .line 101
    iget p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 102
    .line 103
    invoke-direct {p0, v4, v1, v7, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->dumpState(Landroid/util/SparseArray;Lcom/apple/android/music/playback/util/LongArrayList;Lcom/apple/android/music/playback/util/LongArrayList;I)V

    .line 104
    .line 105
    .line 106
    :cond_3
    monitor-enter p0

    .line 107
    :try_start_0
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 108
    .line 109
    iput-object v7, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 110
    .line 111
    iput-object v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 112
    .line 113
    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 118
    .line 119
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 120
    .line 121
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 122
    .line 123
    invoke-virtual {p1, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 127
    .line 128
    if-eqz p1, :cond_4

    .line 129
    .line 130
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 136
    .line 137
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-nez p1, :cond_4

    .line 142
    .line 143
    const/4 p1, 0x0

    .line 144
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :catchall_0
    move-exception p1

    .line 148
    goto :goto_4

    .line 149
    :cond_4
    :goto_3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateState()V

    .line 150
    .line 151
    .line 152
    monitor-exit p0

    .line 153
    return-void

    .line 154
    :goto_4
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 155
    throw p1
.end method

.method public readQueueProperties(Ljava/io/ObjectInputStream;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    :try_start_0
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Ljava/util/UUID;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    :goto_0
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    :try_start_1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    check-cast v5, Lcom/apple/android/music/playback/queue/QueueSectionWindow;
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :catch_1
    new-instance v5, Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 36
    .line 37
    invoke-direct {v5}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;-><init>()V

    .line 38
    .line 39
    .line 40
    :goto_1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    :try_start_2
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_2

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :catch_2
    const/4 p1, 0x0

    .line 56
    :goto_2
    monitor-enter p0

    .line 57
    :try_start_3
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    iput v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 64
    .line 65
    iput v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->repeatMode:I

    .line 66
    .line 67
    iput v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 68
    .line 69
    iput-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueUUID:Ljava/util/UUID;

    .line 70
    .line 71
    iput v4, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 72
    .line 73
    iput-object v5, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 74
    .line 75
    new-instance v0, Landroid/util/Pair;

    .line 76
    .line 77
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionBeforeShuffle:Landroid/util/Pair;

    .line 89
    .line 90
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sourceContainerTitle:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sendAllModeChangedMessage()V

    .line 93
    .line 94
    .line 95
    monitor-exit p0

    .line 96
    return-void

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 99
    throw p1
.end method

.method public release()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerHandler:Landroid/os/Handler;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandlerThread:Landroid/os/HandlerThread;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quitSafely()Z

    .line 20
    .line 21
    .line 22
    monitor-enter p0

    .line 23
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x0

    .line 30
    move v2, v1

    .line 31
    :goto_0
    if-ge v2, v0, :cond_0

    .line 32
    .line 33
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 34
    .line 35
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 40
    .line 41
    invoke-interface {v3, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->release(Z)V

    .line 42
    .line 43
    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->databaseHelper:Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 56
    .line 57
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->removeListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    throw v0
.end method

.method public removeItemWithId(J)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/util/HandlerUtil;->packLongIntoMessageArgs(Landroid/os/Message;J)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x19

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

.method public removeProviderInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 8

    .line 1
    const-string v0, "null"

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    move-object v1, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    :goto_1
    if-eqz p1, :cond_8

    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 27
    .line 28
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    goto/16 :goto_4

    .line 39
    .line 40
    :cond_2
    const/4 v1, 0x0

    .line 41
    move v2, v1

    .line 42
    :goto_2
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    const/4 v4, 0x1

    .line 49
    if-ge v1, v3, :cond_4

    .line 50
    .line 51
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 52
    .line 53
    invoke-virtual {v3, v1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 54
    .line 55
    .line 56
    move-result-wide v5

    .line 57
    invoke-static {v5, v6}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    if-ne v3, v7, :cond_3

    .line 66
    .line 67
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 68
    .line 69
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v3, v5}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 77
    .line 78
    invoke-virtual {v3, v1}, Lcom/apple/android/music/playback/util/LongArrayList;->remove(I)J

    .line 79
    .line 80
    .line 81
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 82
    .line 83
    invoke-virtual {v3, v1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->onItemIndexRemoved(I)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    or-int/2addr v2, v3

    .line 88
    add-int/lit8 v1, v1, -0x1

    .line 89
    .line 90
    :cond_3
    add-int/2addr v1, v4

    .line 91
    goto :goto_2

    .line 92
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 93
    .line 94
    invoke-virtual {v1}, Landroid/util/SparseArray;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    const/4 v1, 0x0

    .line 98
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 99
    .line 100
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 103
    .line 104
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->remove(I)V

    .line 109
    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->pendingProviders:Landroid/util/SparseArray;

    .line 112
    .line 113
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->remove(I)V

    .line 118
    .line 119
    .line 120
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 121
    .line 122
    if-nez v1, :cond_5

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_5
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 137
    .line 138
    invoke-virtual {v0}, Landroid/util/SparseArray;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->updateSoftQueueProviderAfterRemove(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 142
    .line 143
    .line 144
    invoke-interface {p1, v4}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->release(Z)V

    .line 145
    .line 146
    .line 147
    iget p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->invalidationPolicy:I

    .line 148
    .line 149
    and-int/lit8 p1, p1, 0x2

    .line 150
    .line 151
    if-eqz p1, :cond_6

    .line 152
    .line 153
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 154
    .line 155
    const/16 v0, 0x12

    .line 156
    .line 157
    invoke-virtual {p1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 162
    .line 163
    .line 164
    :cond_6
    if-eqz v2, :cond_7

    .line 165
    .line 166
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 167
    .line 168
    const/16 v0, 0xa

    .line 169
    .line 170
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 171
    .line 172
    .line 173
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 174
    .line 175
    invoke-virtual {p1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 180
    .line 181
    .line 182
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 183
    .line 184
    const/16 v0, 0xb

    .line 185
    .line 186
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 187
    .line 188
    .line 189
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 190
    .line 191
    invoke-virtual {p1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->validateState()V

    .line 199
    .line 200
    .line 201
    return-void

    .line 202
    :cond_8
    :goto_4
    if-nez p1, :cond_9

    .line 203
    .line 204
    goto :goto_5

    .line 205
    :cond_9
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    return-void
.end method

.method public restoreState()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->loadCondition:Landroid/os/ConditionVariable;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/os/ConditionVariable;->close()V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->loadCondition:Landroid/os/ConditionVariable;

    .line 18
    .line 19
    const-wide/16 v0, 0x7d0

    .line 20
    .line 21
    invoke-virtual {p0, v0, v1}, Landroid/os/ConditionVariable;->block(J)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public sendAllModeChangedMessage()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getShuffleMode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getRepeatMode()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->getContinuousPlaybackMode()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p0, v0, v1, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sendModeChangeMessage(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public sendModeChangeMessage(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->setShuffleMode(Ljava/lang/Integer;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->setRepeatMode(Ljava/lang/Integer;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p3}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->setContinuousPlaybackMode(Ljava/lang/Integer;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->eventHandler:Landroid/os/Handler;

    .line 16
    .line 17
    const/16 p1, 0x1b

    .line 18
    .line 19
    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public setContinuousPlaybackState(Z)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0x1a

    .line 5
    .line 6
    invoke-virtual {p0, v1, p1, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setCurrentIndex(I)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 3
    .line 4
    if-eq v0, p1, :cond_7

    .line 5
    .line 6
    if-ltz p1, :cond_7

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ge p1, v0, :cond_7

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 17
    .line 18
    iput p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->allItems:Ljava/util/List;

    .line 22
    .line 23
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->upcomingItems:Ljava/util/List;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/4 v2, 0x6

    .line 34
    if-ne v1, v2, :cond_0

    .line 35
    .line 36
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto/16 :goto_4

    .line 47
    .line 48
    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 49
    .line 50
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->getEndIndex()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 55
    .line 56
    iget v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 57
    .line 58
    invoke-virtual {v2, v0, v3}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->onPlayingIndexChanged(II)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_2

    .line 63
    .line 64
    if-ltz v0, :cond_1

    .line 65
    .line 66
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 67
    .line 68
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-ge v0, v2, :cond_1

    .line 73
    .line 74
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 75
    .line 76
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 77
    .line 78
    invoke-virtual {v3, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v2, v3}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :goto_1
    iget v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 91
    .line 92
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-gt v0, v2, :cond_2

    .line 97
    .line 98
    if-ltz v0, :cond_1

    .line 99
    .line 100
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 101
    .line 102
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-ge v0, v2, :cond_1

    .line 107
    .line 108
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 109
    .line 110
    invoke-virtual {v2, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 111
    .line 112
    .line 113
    move-result-wide v2

    .line 114
    invoke-static {v2, v3}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->itemCache:Landroid/util/LruCache;

    .line 118
    .line 119
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 120
    .line 121
    invoke-virtual {v3, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 122
    .line 123
    .line 124
    move-result-wide v3

    .line 125
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {v2, v3}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    :cond_1
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_2
    const/4 v0, -0x1

    .line 136
    if-eq p1, v0, :cond_5

    .line 137
    .line 138
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 139
    .line 140
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 141
    .line 142
    .line 143
    move-result-wide v0

    .line 144
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerId(J)I

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 149
    .line 150
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 155
    .line 156
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 157
    .line 158
    if-eqz v0, :cond_3

    .line 159
    .line 160
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    if-eq v0, v1, :cond_5

    .line 169
    .line 170
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 171
    .line 172
    if-nez v0, :cond_4

    .line 173
    .line 174
    const-string v0, "null"

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_4
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 189
    .line 190
    .line 191
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 192
    .line 193
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 194
    .line 195
    if-eqz p1, :cond_6

    .line 196
    .line 197
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->isDynamic()Z

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    if-eqz p1, :cond_6

    .line 202
    .line 203
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 204
    .line 205
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 206
    .line 207
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->setCurrentIndex(I)V

    .line 208
    .line 209
    .line 210
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 211
    .line 212
    const/16 v0, 0xa

    .line 213
    .line 214
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 215
    .line 216
    .line 217
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 218
    .line 219
    invoke-virtual {p1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 224
    .line 225
    .line 226
    :cond_7
    monitor-exit p0

    .line 227
    return-void

    .line 228
    :goto_4
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 229
    throw p1
.end method

.method public setRadioLikeStateForIndex(II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    invoke-virtual {p0, v0, p1, p2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setRepeatMode(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public setShuffleMode(I)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->setShuffleMode(IZ)V

    return-void
.end method

.method public setShuffleMode(IZ)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    const/4 v1, 0x5

    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->workHandler:Landroid/os/Handler;

    invoke-virtual {p0, v1, p1, p2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    move-result-object p0

    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    return-void
.end method

.method public setUpcomingItemsMaxCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->maxUpcomingItemsCount:I

    .line 2
    .line 3
    return-void
.end method

.method public timelineIndexOfId(J)I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->mappedIds:Landroid/util/LongSparseArray;

    .line 3
    .line 4
    invoke-virtual {v0, p1, p2}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Ljava/lang/Long;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->indexOfId(J)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    monitor-exit p0

    .line 21
    return p1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->indexOfId(J)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    monitor-exit p0

    .line 29
    return p1

    .line 30
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1
.end method

.method public validateState()V
    .locals 0

    .line 1
    return-void
.end method

.method public writeQueueItems(Ljava/io/ObjectOutputStream;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    move v2, v1

    .line 13
    :goto_0
    if-ge v2, v0, :cond_0

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIds:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 16
    .line 17
    invoke-virtual {v3, v2}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    invoke-virtual {p1, v3, v4}, Ljava/io/ObjectOutputStream;->writeLong(J)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_3

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 36
    .line 37
    .line 38
    move v2, v1

    .line 39
    :goto_1
    if-ge v2, v0, :cond_1

    .line 40
    .line 41
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providersById:Landroid/util/SparseArray;

    .line 42
    .line 43
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {p1, v3}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->softQueueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 54
    .line 55
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->providerIdGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/LongArrayList;->size()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 78
    .line 79
    .line 80
    :goto_2
    if-ge v1, v0, :cond_2

    .line 81
    .line 82
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueIdsBeforeShuffle:Lcom/apple/android/music/playback/util/LongArrayList;

    .line 83
    .line 84
    invoke-virtual {v2, v1}, Lcom/apple/android/music/playback/util/LongArrayList;->get(I)J

    .line 85
    .line 86
    .line 87
    move-result-wide v2

    .line 88
    invoke-virtual {p1, v2, v3}, Ljava/io/ObjectOutputStream;->writeLong(J)V

    .line 89
    .line 90
    .line 91
    add-int/lit8 v1, v1, 0x1

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_2
    monitor-exit p0

    .line 95
    return-void

    .line 96
    :goto_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    throw p1
.end method

.method public writeQueueProperties(Ljava/io/ObjectOutputStream;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueUUID:Ljava/util/UUID;

    .line 3
    .line 4
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 8
    .line 9
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->currentIndex:I

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 15
    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->repeatMode:I

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 20
    .line 21
    .line 22
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->shuffleMode:I

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueUUID:Ljava/util/UUID;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->continuousPlaybackMode:I

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionWindow:Lcom/apple/android/music/playback/queue/QueueSectionWindow;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionBeforeShuffle:Landroid/util/Pair;

    .line 43
    .line 44
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Ljava/lang/Integer;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->queueSectionBeforeShuffle:Landroid/util/Pair;

    .line 56
    .line 57
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Ljava/lang/Integer;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->sourceContainerTitle:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    monitor-exit p0

    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    throw p1
.end method
