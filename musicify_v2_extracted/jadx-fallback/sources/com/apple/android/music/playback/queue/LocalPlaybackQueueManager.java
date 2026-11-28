package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LocalPlaybackQueueManager implements com.apple.android.music.playback.queue.PlaybackQueueManager, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener, com.apple.android.music.playback.player.metadata.MetadataHandler.Listener, com.apple.android.music.playback.player.MediaPlayerContext.Listener, android.os.Handler.Callback, java.util.concurrent.ThreadFactory {
    public static final int INVALIDATE_TO_KEEP_STATIC_PROVIDER_ID = 128;
    public static final int INVALIDATE_WHEN_AUDIO_QUALITY_CHANGES = 64;
    public static final int INVALIDATE_WHEN_AUTOPLAY_MODE_CHANGES = 16;
    public static final int INVALIDATE_WHEN_PROVIDER_UPDATES = 32;
    public static final int INVALIDATE_WHEN_REPEAT_MODE_CHANGES = 8;
    public static final int INVALIDATE_WITH_INSERT_ACTIONS = 4;
    public static final int INVALIDATE_WITH_MOVE_ACTIONS = 1;
    public static final int INVALIDATE_WITH_REMOVE_ACTIONS = 2;
    public static final int INVALIDATION_POLICY_ALL = 127;
    public static final int INVALIDATION_POLICY_NONE = 0;
    private static final long LOAD_CONDITION_TIMEOUT = 2000;
    private static final int MAX_CACHED_ITEMS = 256;
    private static final int MAX_UPCOMING_ITEMS = 100;
    private static final int MESSAGE_ADD_ITEMS = 1;
    private static final int MESSAGE_HANDLE_AUDIO_QUALITY_CHANGED = 28;
    private static final int MESSAGE_HANDLE_CONTENT_RESTRICTIONS_CHANGED = 8;
    private static final int MESSAGE_HANDLE_DYNAMIC_PROVIDER_ITEMS_UPDATE = 29;
    private static final int MESSAGE_LOAD_STATE = 9;
    private static final int MESSAGE_MOVE_ITEM = 3;
    private static final int MESSAGE_NOTIFY_ITEMS_ADDED = 15;
    private static final int MESSAGE_NOTIFY_ITEM_METADATA_CHANGED = 19;
    private static final int MESSAGE_NOTIFY_MODE_CHANGED = 27;
    private static final int MESSAGE_NOTIFY_PROVIDER_ERROR = 20;
    private static final int MESSAGE_NOTIFY_QUEUE_CHANGED = 13;
    private static final int MESSAGE_NOTIFY_QUEUE_ERROR = 21;
    private static final int MESSAGE_NOTIFY_QUEUE_UPDATED = 14;
    private static final int MESSAGE_NOTIFY_READY_TO_ADD_CONTINUOUS_PROVIDER = 22;
    private static final int MESSAGE_NOTIFY_REPEAT_MODE_CHANGED = 16;
    private static final int MESSAGE_NOTIFY_SHUFFLE_MODE_CHANGED = 17;
    private static final int MESSAGE_NOTIFY_TIMELINE_INVALIDATED = 18;
    private static final int MESSAGE_PREPARE_PROVIDER = 24;
    private static final int MESSAGE_REMOVE_ITEM = 2;
    private static final int MESSAGE_REMOVE_PROVIDER = 25;
    private static final int MESSAGE_RESET_PROVIDER_DATA = 23;
    private static final int MESSAGE_SAVE_ITEMS = 11;
    private static final int MESSAGE_SAVE_PROPERTIES = 10;
    private static final int MESSAGE_SET_CONTINUOUS_PLAYBACK_MODE = 26;
    private static final int MESSAGE_SET_RADIO_LIKE_STATE = 6;
    private static final int MESSAGE_SET_REPEAT_MODE = 4;
    private static final int MESSAGE_SET_SHUFFLE_MODE = 5;
    private static final int MESSAGE_UPDATE_PROVIDER_ITEMS = 7;
    private static final int MESSAGE_UPDATE_PROVIDER_METADATA = 12;
    private static final int QUEUE_ARRAY_CREATION_THRESHOLD = 100;
    private static final int STATIC_PROVIDER_ID_FOR_WRANGLER = 2147483646;
    private static final java.lang.String TAG = "PlaybackQueueManager";
    private boolean accountFlagsRefreshed;
    private java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> allItems;
    private com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext autoPlayCancellationContext;
    private int continuousPlaybackMode;
    private int continuousPlaybackModeForNextQueue;
    private int currentIndex;
    private com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper databaseHelper;
    private final android.os.Handler eventHandler;
    private final int invalidationPolicy;
    private android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> itemCache;
    private java.lang.String lastAutoPlaySeededId;
    private volatile int lastInsertionType;
    private final java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager.Listener> listeners;
    private final android.os.ConditionVariable loadCondition;
    private android.util.LongSparseArray<java.lang.Long> mappedIds;
    private int maxUpcomingItemsCount;
    private android.util.SparseArray<android.util.Pair<com.apple.android.music.playback.queue.PlaybackQueueItemProvider, java.lang.Integer>> pendingProviders;
    private final com.apple.android.music.playback.queue.PlaybackQueuePersistenceHelper persistenceHelper;
    private final com.apple.android.music.playback.configurations.PlaybackStoreConfiguration playbackStoreConfig;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private final android.os.Handler playerHandler;
    private final java.util.concurrent.ExecutorService providerExecutorService;
    private final java.util.concurrent.atomic.AtomicInteger providerIdGenerator;
    private android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> providersById;
    private java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> providersToRestore;
    private com.apple.android.music.playback.util.LongArrayList queueIds;
    private com.apple.android.music.playback.util.LongArrayList queueIdsBeforeShuffle;
    private android.util.Pair<java.lang.Integer, java.lang.Integer> queueSectionBeforeShuffle;
    private com.apple.android.music.playback.queue.QueueSectionWindow queueSectionWindow;
    private java.util.UUID queueUUID;
    private int repeatMode;
    private int shuffleMode;
    private com.apple.android.music.playback.queue.PlaybackQueueItemProvider softQueueProvider;
    private java.lang.String sourceContainerTitle;
    private java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> upcomingItems;
    private final android.os.Handler workHandler;
    private final android.os.HandlerThread workHandlerThread;

    public LocalPlaybackQueueManager(com.apple.android.music.playback.player.MediaPlayerContext r2, android.os.Handler r3, android.os.Handler r4) {
            r1 = this;
            r0 = 127(0x7f, float:1.78E-43)
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public LocalPlaybackQueueManager(com.apple.android.music.playback.player.MediaPlayerContext r5, android.os.Handler r6, android.os.Handler r7, int r8) {
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.lastInsertionType = r0
            r1 = 0
            r4.autoPlayCancellationContext = r1
            r4.playerContext = r5
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r2 = r5.getPlaybackStoreConfiguration()
            r4.playbackStoreConfig = r2
            r5.addListener(r4)
            r4.invalidationPolicy = r8
            com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper r8 = new com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper
            r8.<init>(r5)
            r4.databaseHelper = r8
            android.os.HandlerThread r8 = new android.os.HandlerThread
            java.lang.String r2 = "PlaybackQueueManager:Handler"
            r3 = 10
            r8.<init>(r2, r3)
            r4.workHandlerThread = r8
            r8.start()
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r8 = r8.getLooper()
            r2.<init>(r8, r4)
            r4.workHandler = r2
            java.util.concurrent.ExecutorService r8 = java.util.concurrent.Executors.newCachedThreadPool(r4)
            r4.providerExecutorService = r8
            android.os.Handler r8 = new android.os.Handler
            android.os.Looper r6 = r6.getLooper()
            r8.<init>(r6, r4)
            r4.playerHandler = r8
            android.os.Handler r6 = new android.os.Handler
            android.os.Looper r7 = r7.getLooper()
            r6.<init>(r7, r4)
            r4.eventHandler = r6
            java.util.concurrent.CopyOnWriteArraySet r6 = new java.util.concurrent.CopyOnWriteArraySet
            r6.<init>()
            r4.listeners = r6
            java.util.concurrent.atomic.AtomicInteger r6 = new java.util.concurrent.atomic.AtomicInteger
            r7 = -1
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r6.<init>(r7)
            r4.providerIdGenerator = r6
            android.os.ConditionVariable r6 = new android.os.ConditionVariable
            r6.<init>()
            r4.loadCondition = r6
            com.apple.android.music.playback.util.LongArrayList r6 = new com.apple.android.music.playback.util.LongArrayList
            r6.<init>()
            r4.queueIds = r6
            com.apple.android.music.playback.util.LongArrayList r6 = new com.apple.android.music.playback.util.LongArrayList
            r6.<init>()
            r4.queueIdsBeforeShuffle = r6
            android.util.SparseArray r6 = new android.util.SparseArray
            r6.<init>()
            r4.providersById = r6
            android.util.LruCache r6 = new android.util.LruCache
            r2 = 256(0x100, float:3.59E-43)
            r6.<init>(r2)
            r4.itemCache = r6
            r6 = 100
            r4.maxUpcomingItemsCount = r6
            r4.allItems = r1
            r4.upcomingItems = r1
            r4.currentIndex = r7
            r4.repeatMode = r0
            r4.shuffleMode = r0
            r6 = 1
            r4.continuousPlaybackMode = r6
            com.apple.android.music.playback.queue.PlaybackQueuePersistenceHelper r6 = new com.apple.android.music.playback.queue.PlaybackQueuePersistenceHelper
            r6.<init>(r5, r4)
            r4.persistenceHelper = r6
            android.util.SparseArray r5 = new android.util.SparseArray
            r5.<init>()
            r4.pendingProviders = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.providersToRestore = r5
            android.util.LongSparseArray r5 = new android.util.LongSparseArray
            r6 = 4
            r5.<init>(r6)
            r4.mappedIds = r5
            r4.queueUUID = r1
            com.apple.android.music.playback.queue.QueueSectionWindow r5 = new com.apple.android.music.playback.queue.QueueSectionWindow
            r5.<init>()
            r4.queueSectionWindow = r5
            android.util.Pair r5 = new android.util.Pair
            r5.<init>(r8, r8)
            r4.queueSectionBeforeShuffle = r5
            r4.refreshAccountFlags()
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0, java.lang.Boolean r1) {
            kotlin.Unit r0 = r0.lambda$refreshAccountFlags$0(r1)
            return r0
    }

    private void addItemsInternal(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r22, int r23) {
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = r23
            r0.getId()
            r0.getStartItemIndex()
            r0.getItemCount()
            r0.getInsertionNotificationMode()
            monitor-enter(r21)
            boolean r3 = r1.canAddItems(r2)     // Catch: java.lang.Throwable -> L1f
            r4 = 1
            if (r3 != 0) goto L22
            r0.release(r4)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L1f
            return
        L1f:
            r0 = move-exception
            goto L396
        L22:
            int r3 = r0.getItemCount()     // Catch: java.lang.Throwable -> L1f
            if (r3 != 0) goto L2d
            r0.release(r4)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L1f
            return
        L2d:
            com.apple.android.music.playback.util.LongArrayList r5 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            int r5 = r5.size()     // Catch: java.lang.Throwable -> L1f
            if (r5 != 0) goto L37
            r5 = r4
            goto L38
        L37:
            r5 = r2
        L38:
            java.util.concurrent.atomic.AtomicInteger r6 = new java.util.concurrent.atomic.AtomicInteger     // Catch: java.lang.Throwable -> L1f
            r6.<init>()     // Catch: java.lang.Throwable -> L1f
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r7 = r1.providersById     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.e r8 = new com.apple.android.music.playback.queue.e     // Catch: java.lang.Throwable -> L1f
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L1f
            r1.enumSparseArray(r7, r8)     // Catch: java.lang.Throwable -> L1f
            r7 = 21
            r8 = 0
            if (r5 != r4) goto L8d
            int r9 = r6.get()     // Catch: java.lang.Throwable -> L1f
            if (r9 <= r4) goto L8d
            int r9 = r1.currentIndex     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.util.LongArrayList r10 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            int r10 = r10.size()     // Catch: java.lang.Throwable -> L1f
            int r10 = r10 - r4
            if (r9 >= r10) goto L8d
            boolean r9 = r0.isDynamic()     // Catch: java.lang.Throwable -> L1f
            if (r9 != 0) goto L8d
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r2 = r1.providersById     // Catch: java.lang.Throwable -> L1f
            r2.size()     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.util.LongArrayList r2 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            r2.size()     // Catch: java.lang.Throwable -> L1f
            r0.isDynamic()     // Catch: java.lang.Throwable -> L1f
            r0.release(r8)     // Catch: java.lang.Throwable -> L1f
            android.os.Handler r2 = r1.eventHandler     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.model.PlaybackQueueReplaceException r3 = new com.apple.android.music.playback.model.PlaybackQueueReplaceException     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.util.LongArrayList r5 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            int r5 = r5.size()     // Catch: java.lang.Throwable -> L1f
            int r6 = r1.currentIndex     // Catch: java.lang.Throwable -> L1f
            int r5 = r5 - r6
            int r5 = r5 - r4
            r3.<init>(r0, r5)     // Catch: java.lang.Throwable -> L1f
            android.os.Message r0 = r2.obtainMessage(r7, r3)     // Catch: java.lang.Throwable -> L1f
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L1f
            return
        L8d:
            r1.adjustProviderStartIndexIfNeeded(r5, r0)     // Catch: java.lang.Throwable -> L1f
            int r9 = r0.getStartItemIndex()     // Catch: java.lang.Throwable -> L1f
            boolean r10 = r1.shouldShuffle(r0, r5)     // Catch: java.lang.Throwable -> L1f
            if (r10 == 0) goto La1
            com.apple.android.music.playback.queue.ShuffledPlaybackQueueIndexGenerator r10 = new com.apple.android.music.playback.queue.ShuffledPlaybackQueueIndexGenerator     // Catch: java.lang.Throwable -> L1f
            r10.<init>(r9, r3)     // Catch: java.lang.Throwable -> L1f
            r9 = r8
            goto La6
        La1:
            com.apple.android.music.playback.queue.SequentialPlaybackQueueIndexGenerator r10 = new com.apple.android.music.playback.queue.SequentialPlaybackQueueIndexGenerator     // Catch: java.lang.Throwable -> L1f
            r10.<init>(r3)     // Catch: java.lang.Throwable -> L1f
        La6:
            int r11 = r10.nextIndex()     // Catch: java.lang.Throwable -> L1f
            r12 = -1
            r13 = 5
            if (r5 == r4) goto Lb0
            if (r5 != r13) goto Le5
        Lb0:
            int r14 = r0.getStartItemIndex()     // Catch: java.lang.Throwable -> L1f
            if (r14 != r12) goto Lb8
            r14 = r11
            goto Lbc
        Lb8:
            int r14 = r0.getStartItemIndex()     // Catch: java.lang.Throwable -> L1f
        Lbc:
            boolean r15 = r1.checkAssetAvailability(r0, r14)     // Catch: java.lang.Throwable -> L1f
            if (r15 != 0) goto Le5
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r0.getItemAtIndex(r14)     // Catch: java.lang.Throwable -> L1f
            android.os.Bundle r2 = r1.composeAssetInfo(r2)     // Catch: java.lang.Throwable -> L1f
            r0.release(r4)     // Catch: java.lang.Throwable -> L1f
            android.os.Handler r3 = r1.eventHandler     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r4 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException     // Catch: java.lang.Throwable -> L1f
            java.lang.String r5 = "Network is unreachable with current settings"
            r4.<init>(r5, r2)     // Catch: java.lang.Throwable -> L1f
            android.util.Pair r0 = android.util.Pair.create(r0, r4)     // Catch: java.lang.Throwable -> L1f
            r2 = 20
            android.os.Message r0 = r3.obtainMessage(r2, r0)     // Catch: java.lang.Throwable -> L1f
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L1f
            return
        Le5:
            r14 = 7
            if (r5 == r4) goto Lec
            if (r5 == r13) goto Lec
            if (r5 != r14) goto Lf3
        Lec:
            int r15 = r0.getId()     // Catch: java.lang.Throwable -> L1f
            r1.resetQueue(r3, r5, r15)     // Catch: java.lang.Throwable -> L1f
        Lf3:
            r15 = 6
            if (r5 == r4) goto Lfd
            if (r5 == r13) goto Lfd
            if (r5 != r15) goto Lfb
            goto Lfd
        Lfb:
            r13 = r8
            goto Lfe
        Lfd:
            r13 = r4
        Lfe:
            if (r13 != 0) goto L102
            if (r5 != r14) goto L104
        L102:
            r1.softQueueProvider = r0     // Catch: java.lang.Throwable -> L1f
        L104:
            r7 = 3
            r16 = r4
            r4 = 4
            r14 = 2
            r12 = 10
            if (r5 == r14) goto L143
            if (r5 == r7) goto L13e
            if (r5 == r4) goto L139
            if (r5 == r15) goto L134
            if (r5 == r12) goto L11e
            r18 = r4
            com.apple.android.music.playback.util.LongArrayList r4 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            int r4 = r4.size()     // Catch: java.lang.Throwable -> L1f
            goto L178
        L11e:
            r18 = r4
            com.apple.android.music.playback.queue.QueueSectionWindow r4 = r1.queueSectionWindow     // Catch: java.lang.Throwable -> L1f
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L1f
            if (r4 == 0) goto L12d
            int r4 = r1.currentIndex     // Catch: java.lang.Throwable -> L1f
        L12a:
            int r4 = r4 + 1
            goto L178
        L12d:
            com.apple.android.music.playback.queue.QueueSectionWindow r4 = r1.queueSectionWindow     // Catch: java.lang.Throwable -> L1f
            int r4 = r4.getEndIndex()     // Catch: java.lang.Throwable -> L1f
            goto L12a
        L134:
            r18 = r4
            int r4 = r1.currentIndex     // Catch: java.lang.Throwable -> L1f
            goto L178
        L139:
            r18 = r4
            int r4 = r1.currentIndex     // Catch: java.lang.Throwable -> L1f
            goto L178
        L13e:
            r18 = r4
            int r4 = r1.currentIndex     // Catch: java.lang.Throwable -> L1f
            goto L12a
        L143:
            r18 = r4
            com.apple.android.music.playback.util.LongArrayList r4 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            int r4 = r4.size()     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.util.LongArrayList r14 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            int r14 = r14.size()     // Catch: java.lang.Throwable -> L1f
            int r14 = r14 + (-1)
        L153:
            if (r14 <= 0) goto L178
            com.apple.android.music.playback.util.LongArrayList r7 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            long r19 = r7.get(r14)     // Catch: java.lang.Throwable -> L1f
            int r7 = providerId(r19)     // Catch: java.lang.Throwable -> L1f
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r12 = r1.providersById     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r7 = r12.get(r7)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r7 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r7     // Catch: java.lang.Throwable -> L1f
            if (r7 == 0) goto L172
            int r7 = r7.getContainerType()     // Catch: java.lang.Throwable -> L1f
            if (r7 == r15) goto L172
            int r4 = r14 + 1
            goto L178
        L172:
            int r14 = r14 + (-1)
            r7 = 3
            r12 = 10
            goto L153
        L178:
            com.apple.android.music.playback.util.LongArrayList r7 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L1f
            int r4 = java.lang.Math.min(r4, r7)     // Catch: java.lang.Throwable -> L1f
            int r4 = java.lang.Math.max(r4, r8)     // Catch: java.lang.Throwable -> L1f
            int r7 = r0.getId()     // Catch: java.lang.Throwable -> L1f
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r12 = r1.providersById     // Catch: java.lang.Throwable -> L1f
            r12.put(r7, r0)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.util.LongArrayList r12 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            int r14 = r12.size()     // Catch: java.lang.Throwable -> L1f
            int r14 = r14 + r3
            r12.ensureCapacity(r14)     // Catch: java.lang.Throwable -> L1f
            r14 = r4
        L19a:
            r12 = -1
            if (r11 == r12) goto L1ae
            long r11 = queueId(r7, r11)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.util.LongArrayList r8 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            r8.add(r14, r11)     // Catch: java.lang.Throwable -> L1f
            int r11 = r10.nextIndex()     // Catch: java.lang.Throwable -> L1f
            int r14 = r14 + 1
            r8 = 0
            goto L19a
        L1ae:
            if (r2 != r15) goto L1bc
            r12 = -1
            if (r9 != r12) goto L1b5
            r9 = r4
            goto L1b6
        L1b5:
            int r9 = r9 + r4
        L1b6:
            com.apple.android.music.playback.util.LongArrayList r3 = r1.queueIds     // Catch: java.lang.Throwable -> L1f
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L1f
        L1bc:
            if (r13 != 0) goto L1c1
            r8 = 7
            if (r5 != r8) goto L1df
        L1c1:
            int r8 = r1.adjustStartIndex(r9, r3)     // Catch: java.lang.Throwable -> L1f
            r1.currentIndex = r8     // Catch: java.lang.Throwable -> L1f
            int r8 = r0.getGlobalShuffleMode()     // Catch: java.lang.Throwable -> L1f
            r12 = -1
            if (r8 == r12) goto L1d4
            int r8 = r0.getGlobalShuffleMode()     // Catch: java.lang.Throwable -> L1f
            r1.shuffleMode = r8     // Catch: java.lang.Throwable -> L1f
        L1d4:
            com.apple.android.music.playback.queue.QueueSectionWindow r8 = r1.queueSectionWindow     // Catch: java.lang.Throwable -> L1f
            r8.reset()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r8 = r0.getContainerTitle()     // Catch: java.lang.Throwable -> L1f
            r1.sourceContainerTitle = r8     // Catch: java.lang.Throwable -> L1f
        L1df:
            boolean r8 = r1.shouldShuffle(r0, r5)     // Catch: java.lang.Throwable -> L1f
            if (r8 == 0) goto L21a
            com.apple.android.music.playback.util.LongArrayList r8 = r1.queueIdsBeforeShuffle     // Catch: java.lang.Throwable -> L1f
            int r9 = r8.size()     // Catch: java.lang.Throwable -> L1f
            int r9 = r9 + r3
            r8.ensureCapacity(r9)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.SequentialPlaybackQueueIndexGenerator r8 = new com.apple.android.music.playback.queue.SequentialPlaybackQueueIndexGenerator     // Catch: java.lang.Throwable -> L1f
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L1f
            int r9 = r8.nextIndex()     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.util.LongArrayList r10 = r1.queueIdsBeforeShuffle     // Catch: java.lang.Throwable -> L1f
            int r10 = r10.size()     // Catch: java.lang.Throwable -> L1f
            int r10 = java.lang.Math.min(r4, r10)     // Catch: java.lang.Throwable -> L1f
            r11 = 0
            int r10 = java.lang.Math.max(r10, r11)     // Catch: java.lang.Throwable -> L1f
        L207:
            r12 = -1
            if (r9 == r12) goto L21a
            long r11 = queueId(r7, r9)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.util.LongArrayList r9 = r1.queueIdsBeforeShuffle     // Catch: java.lang.Throwable -> L1f
            r9.add(r10, r11)     // Catch: java.lang.Throwable -> L1f
            int r9 = r8.nextIndex()     // Catch: java.lang.Throwable -> L1f
            int r10 = r10 + 1
            goto L207
        L21a:
            r7 = 10
            if (r5 == r7) goto L224
            r7 = 3
            if (r5 != r7) goto L222
            goto L224
        L222:
            r11 = 0
            goto L226
        L224:
            r11 = r16
        L226:
            r7 = 0
            if (r11 == 0) goto L25d
            com.apple.android.music.playback.queue.QueueSectionWindow r8 = r1.queueSectionWindow     // Catch: java.lang.Throwable -> L1f
            r8.onItemsAdded(r4, r3)     // Catch: java.lang.Throwable -> L1f
            int r8 = r1.shuffleMode     // Catch: java.lang.Throwable -> L1f
            r9 = r16
            if (r8 != r9) goto L25d
            r8 = 0
            r1.shuffleMode = r8     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r9 = r1.softQueueProvider     // Catch: java.lang.Throwable -> L1f
            r9.setShuffleMode(r8)     // Catch: java.lang.Throwable -> L1f
            int r8 = r1.shuffleMode     // Catch: java.lang.Throwable -> L1f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L1f
            r1.sendModeChangeMessage(r8, r7, r7)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.util.LongArrayList r8 = new com.apple.android.music.playback.util.LongArrayList     // Catch: java.lang.Throwable -> L1f
            r8.<init>()     // Catch: java.lang.Throwable -> L1f
            r1.queueIdsBeforeShuffle = r8     // Catch: java.lang.Throwable -> L1f
            android.util.Pair r8 = new android.util.Pair     // Catch: java.lang.Throwable -> L1f
            r17 = -1
            java.lang.Integer r9 = java.lang.Integer.valueOf(r17)     // Catch: java.lang.Throwable -> L1f
            java.lang.Integer r10 = java.lang.Integer.valueOf(r17)     // Catch: java.lang.Throwable -> L1f
            r8.<init>(r9, r10)     // Catch: java.lang.Throwable -> L1f
            r1.queueSectionBeforeShuffle = r8     // Catch: java.lang.Throwable -> L1f
        L25d:
            r1.allItems = r7     // Catch: java.lang.Throwable -> L1f
            int r8 = r1.currentIndex     // Catch: java.lang.Throwable -> L1f
            int r8 = r4 - r8
            int r9 = r1.maxUpcomingItemsCount     // Catch: java.lang.Throwable -> L1f
            if (r8 > r9) goto L269
            r1.upcomingItems = r7     // Catch: java.lang.Throwable -> L1f
        L269:
            r8 = 0
            com.apple.android.music.playback.model.PlayerMediaItem r7 = r0.getItemAtIndex(r8)     // Catch: java.lang.Throwable -> L1f
            if (r7 == 0) goto L275
            int r7 = r7.getType()     // Catch: java.lang.Throwable -> L1f
            goto L276
        L275:
            r7 = 0
        L276:
            int r8 = r0.getInsertionNotificationMode()     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r9 = new com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder     // Catch: java.lang.Throwable -> L1f
            r9.<init>()     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r9 = r9.setInsertionType(r2)     // Catch: java.lang.Throwable -> L1f
            int r10 = r0.getContainerType()     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r9 = r9.setContainerType(r10)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r9 = r9.setItemType(r7)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r9 = r9.setInsertionNotificationMode(r8)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r9 = r9.build()     // Catch: java.lang.Throwable -> L1f
            android.os.Handler r10 = r1.eventHandler     // Catch: java.lang.Throwable -> L1f
            r12 = 15
            android.os.Message r9 = r10.obtainMessage(r12, r9)     // Catch: java.lang.Throwable -> L1f
            r9.sendToTarget()     // Catch: java.lang.Throwable -> L1f
            r9 = 14
            r10 = 18
            r12 = 7
            if (r13 != 0) goto L2e8
            if (r5 != r12) goto L2ac
            goto L2e8
        L2ac:
            int r2 = r1.invalidationPolicy     // Catch: java.lang.Throwable -> L1f
            r2 = r2 & 4
            if (r2 == 0) goto L2bb
            android.os.Handler r2 = r1.eventHandler     // Catch: java.lang.Throwable -> L1f
            android.os.Message r2 = r2.obtainMessage(r10)     // Catch: java.lang.Throwable -> L1f
            r2.sendToTarget()     // Catch: java.lang.Throwable -> L1f
        L2bb:
            if (r8 == 0) goto L346
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r2 = new com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder     // Catch: java.lang.Throwable -> L1f
            r2.<init>()     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r2 = r2.setInsertionType(r5)     // Catch: java.lang.Throwable -> L1f
            int r0 = r0.getContainerType()     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r0 = r2.setContainerType(r0)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r0 = r0.setItemType(r7)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r0 = r0.setIndex(r4)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r0 = r0.setNumOfItems(r3)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r0 = r0.build()     // Catch: java.lang.Throwable -> L1f
            android.os.Handler r2 = r1.eventHandler     // Catch: java.lang.Throwable -> L1f
            android.os.Message r0 = r2.obtainMessage(r9, r0)     // Catch: java.lang.Throwable -> L1f
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L1f
            goto L346
        L2e8:
            if (r5 != r12) goto L327
            int r12 = r1.invalidationPolicy     // Catch: java.lang.Throwable -> L1f
            r12 = r12 & 4
            if (r12 == 0) goto L2f9
            android.os.Handler r12 = r1.eventHandler     // Catch: java.lang.Throwable -> L1f
            android.os.Message r10 = r12.obtainMessage(r10)     // Catch: java.lang.Throwable -> L1f
            r10.sendToTarget()     // Catch: java.lang.Throwable -> L1f
        L2f9:
            r10 = 2
            if (r8 != r10) goto L336
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r8 = new com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder     // Catch: java.lang.Throwable -> L1f
            r8.<init>()     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r8 = r8.setInsertionType(r5)     // Catch: java.lang.Throwable -> L1f
            int r0 = r0.getContainerType()     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r0 = r8.setContainerType(r0)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r0 = r0.setItemType(r7)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r0 = r0.setIndex(r4)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r0 = r0.setNumOfItems(r3)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r0 = r0.build()     // Catch: java.lang.Throwable -> L1f
            android.os.Handler r3 = r1.eventHandler     // Catch: java.lang.Throwable -> L1f
            android.os.Message r0 = r3.obtainMessage(r9, r0)     // Catch: java.lang.Throwable -> L1f
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L1f
            goto L336
        L327:
            r10 = 2
            if (r8 != r10) goto L336
            android.os.Handler r0 = r1.eventHandler     // Catch: java.lang.Throwable -> L1f
            r3 = 13
            r8 = 0
            android.os.Message r0 = r0.obtainMessage(r3, r5, r8)     // Catch: java.lang.Throwable -> L1f
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L1f
        L336:
            r1.sendAllModeChangedMessage()     // Catch: java.lang.Throwable -> L1f
            if (r2 != r15) goto L342
            int r0 = r6.get()     // Catch: java.lang.Throwable -> L1f
            if (r0 <= 0) goto L342
            goto L346
        L342:
            r9 = 1
            r1.setContinuousPlaybackInternal(r9, r9)     // Catch: java.lang.Throwable -> L1f
        L346:
            int r0 = r1.currentIndex     // Catch: java.lang.Throwable -> L1f
            r12 = -1
            if (r0 != r12) goto L35b
            android.os.Handler r0 = r1.eventHandler     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.model.EmptyPlaybackQueueException r2 = new com.apple.android.music.playback.model.EmptyPlaybackQueueException     // Catch: java.lang.Throwable -> L1f
            r2.<init>()     // Catch: java.lang.Throwable -> L1f
            r3 = 21
            android.os.Message r0 = r0.obtainMessage(r3, r2)     // Catch: java.lang.Throwable -> L1f
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L1f
        L35b:
            android.os.Handler r0 = r1.workHandler     // Catch: java.lang.Throwable -> L1f
            r2 = 11
            r0.removeMessages(r2)     // Catch: java.lang.Throwable -> L1f
            android.os.Handler r0 = r1.workHandler     // Catch: java.lang.Throwable -> L1f
            android.os.Message r0 = r0.obtainMessage(r2)     // Catch: java.lang.Throwable -> L1f
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L1f
            if (r13 != 0) goto L372
            r12 = 7
            if (r5 == r12) goto L372
            if (r11 == 0) goto L382
        L372:
            android.os.Handler r0 = r1.workHandler     // Catch: java.lang.Throwable -> L1f
            r7 = 10
            r0.removeMessages(r7)     // Catch: java.lang.Throwable -> L1f
            android.os.Handler r0 = r1.workHandler     // Catch: java.lang.Throwable -> L1f
            android.os.Message r0 = r0.obtainMessage(r7)     // Catch: java.lang.Throwable -> L1f
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L1f
        L382:
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.playback.util.LongArrayList r0 = r1.queueIds
            r0.size()
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r1.providersById
            r0.size()
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r0 = r1.itemCache
            r0.size()
            r1.validateState()
            return
        L396:
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L1f
            throw r0
    }

    private void adjustProviderStartIndexIfNeeded(int r5, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r6) {
            r4 = this;
            r6.getStartItemIndex()
            r6.getShuffleMode()
            int r0 = r6.getShuffleMode()
            r1 = 1
            if (r0 != r1) goto Le
            goto L3b
        Le:
            r0 = 0
            if (r5 == r1) goto L17
            r2 = 5
            if (r5 != r2) goto L15
            goto L17
        L15:
            r5 = r0
            goto L18
        L17:
            r5 = r1
        L18:
            int r2 = r6.getStartItemIndex()
            r3 = -1
            if (r2 != r3) goto L20
            goto L21
        L20:
            r1 = r0
        L21:
            if (r5 == 0) goto L3b
            if (r1 == 0) goto L3b
            int r5 = r6.getItemCount()
        L29:
            if (r0 >= r5) goto L38
            boolean r1 = r4.checkAssetAvailability(r6, r0)
            if (r1 == 0) goto L35
            r6.setStartItemIndex(r0)
            goto L38
        L35:
            int r0 = r0 + 1
            goto L29
        L38:
            r6.getStartItemIndex()
        L3b:
            return
    }

    private int adjustStartIndex(int r5, int r6) {
            r4 = this;
            r0 = 0
            int r5 = java.lang.Math.max(r0, r5)
            int r1 = r6 + (-1)
            int r5 = java.lang.Math.min(r5, r1)
            r2 = r0
        Lc:
            boolean r3 = r4.isItemAtIndexPlayable(r5)
            if (r3 == 0) goto L13
            return r5
        L13:
            if (r2 < r6) goto L17
            r4 = -1
            return r4
        L17:
            if (r5 != r1) goto L1b
            r5 = r0
            goto L1d
        L1b:
            int r5 = r5 + 1
        L1d:
            int r2 = r2 + 1
            goto Lc
    }

    private com.apple.android.music.playback.util.LongArrayList applyPreShuffleOrder(int r10) {
            r9 = this;
            com.apple.android.music.playback.util.LongArrayList r0 = new com.apple.android.music.playback.util.LongArrayList
            r0.<init>(r10)
            r10 = 0
            r1 = r10
        L7:
            com.apple.android.music.playback.util.LongArrayList r2 = r9.queueIdsBeforeShuffle
            int r2 = r2.size()
            r3 = -1
            if (r1 >= r2) goto L24
            com.apple.android.music.playback.util.LongArrayList r2 = r9.queueIdsBeforeShuffle
            long r4 = r2.get(r1)
            com.apple.android.music.playback.util.LongArrayList r2 = r9.queueIds
            int r2 = r2.indexOf(r4)
            if (r2 <= r3) goto L21
            r0.add(r4)
        L21:
            int r1 = r1 + 1
            goto L7
        L24:
            r1 = r10
        L25:
            com.apple.android.music.playback.util.LongArrayList r2 = r9.queueIds
            int r2 = r2.size()
            if (r1 >= r2) goto L76
            com.apple.android.music.playback.util.LongArrayList r2 = r9.queueIds
            long r4 = r2.get(r1)
            int r2 = providerId(r4)
            long r4 = r9.findProvider(r0, r2)
            r6 = -1
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L73
            com.apple.android.music.playback.util.LongArrayList r4 = r9.queueIds
            int r4 = r9.findProviderBefore(r2, r4)
            if (r4 <= r3) goto L4e
            int r4 = r0.size()
            goto L4f
        L4e:
            r4 = r10
        L4f:
            r5 = r10
        L50:
            com.apple.android.music.playback.util.LongArrayList r6 = r9.queueIds
            int r6 = r6.size()
            if (r5 >= r6) goto L73
            com.apple.android.music.playback.util.LongArrayList r6 = r9.queueIds
            long r6 = r6.get(r5)
            int r6 = providerId(r6)
            if (r6 != r2) goto L70
            int r6 = r4 + 1
            com.apple.android.music.playback.util.LongArrayList r7 = r9.queueIds
            long r7 = r7.get(r5)
            r0.add(r4, r7)
            r4 = r6
        L70:
            int r5 = r5 + 1
            goto L50
        L73:
            int r1 = r1 + 1
            goto L25
        L76:
            return r0
    }

    public static /* synthetic */ void b(java.util.concurrent.atomic.AtomicBoolean r0, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            lambda$canSetContinuousPlaybackMode$4(r0, r1)
            return
    }

    public static /* synthetic */ void c(java.util.concurrent.atomic.AtomicBoolean r0, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            lambda$canSetShuffleMode$3(r0, r1)
            return
    }

    private boolean checkAssetAvailability(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3, int r4) {
            r2 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "checkAssetAvailability: index = %d"
            java.lang.String.format(r1, r0)
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r3.getItemAtIndex(r4)
            r4 = 0
            if (r3 != 0) goto L15
            return r4
        L15:
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r2.playerContext
            boolean r0 = r0.canMakeNetworkRequestWithCurrentConditions()
            r1 = 1
            if (r0 == 0) goto L1f
            return r1
        L1f:
            boolean r0 = r2.isPlayerMediaItemDownloaded(r3)
            if (r0 != 0) goto L2d
            boolean r2 = r2.isPlayerMediaItemCached(r3)
            if (r2 == 0) goto L2c
            goto L2d
        L2c:
            return r4
        L2d:
            return r1
    }

    private void clearDatabaseHelper() {
            r3 = this;
            com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper r0 = r3.databaseHelper     // Catch: java.lang.Exception -> Ld
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: java.lang.Exception -> Ld
            java.lang.String r1 = "provider_media_item"
            r2 = 0
            r0.delete(r1, r2, r2)     // Catch: java.lang.Exception -> Ld
            return
        Ld:
            com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper r0 = r3.databaseHelper
            r0.close()
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r3.playerContext
            android.content.Context r0 = r0.getApplicationContext()
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r3.playerContext
            java.lang.String r1 = r1.getPlaybackQueueDatabaseName()
            r0.deleteDatabase(r1)
            com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper r0 = new com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r3.playerContext
            r0.<init>(r1)
            r3.databaseHelper = r0
            return
    }

    private android.os.Bundle composeAssetInfo(com.apple.android.music.playback.model.PlayerMediaItem r3) {
            r2 = this;
            if (r3 == 0) goto L24
            java.lang.String r0 = r3.getAssetUrl()
            java.lang.String r2 = r2.getAssetSource(r3)
            java.lang.String r1 = "source"
            android.os.Bundle r2 = F9.g.d(r1, r2)
            if (r0 == 0) goto L13
            goto L15
        L13:
            java.lang.String r0 = ""
        L15:
            java.lang.String r1 = "url"
            r2.putString(r1, r0)
            java.lang.String r0 = "id"
            java.lang.String r3 = r3.getPlaybackStoreId()
            r2.putString(r0, r3)
            return r2
        L24:
            r2 = 0
            return r2
    }

    public static /* synthetic */ void d(java.util.concurrent.atomic.AtomicInteger r0, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            lambda$addItemsInternal$5(r0, r1)
            return
    }

    private void didRefreshAccountFlags() {
            r1 = this;
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r1.playbackStoreConfig
            boolean r0 = r0.getAutoplayAccountFlag()
            r1.handleRefreshAccountFlags(r0)
            return
    }

    private void dumpState(android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1, com.apple.android.music.playback.util.LongArrayList r2, com.apple.android.music.playback.util.LongArrayList r3, int r4) {
            r0 = this;
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            r0.lambda$setContinuousPlaybackInternal$6(r1)
            return
    }

    private <T> void enumSparseArray(android.util.SparseArray<T> r2, p448w2.a<T> r3) {
            r1 = this;
            android.util.SparseArray r1 = r2.clone()
            r2 = 0
        L5:
            int r0 = r1.size()
            if (r2 >= r0) goto L19
            int r0 = r1.keyAt(r2)
            java.lang.Object r0 = r1.get(r0)
            r3.accept(r0)
            int r2 = r2 + 1
            goto L5
        L19:
            return
    }

    public static /* synthetic */ void f(java.util.concurrent.atomic.AtomicInteger r0, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            lambda$getQueueHasMultipleContainers$1(r0, r1)
            return
    }

    private long findProvider(com.apple.android.music.playback.util.LongArrayList r4, int r5) {
            r3 = this;
            r3 = 0
        L1:
            int r0 = r4.size()
            if (r3 >= r0) goto L15
            long r0 = r4.get(r3)
            int r2 = providerId(r0)
            if (r2 != r5) goto L12
            return r0
        L12:
            int r3 = r3 + 1
            goto L1
        L15:
            r3 = -1
            return r3
    }

    private int findProviderBefore(int r4, com.apple.android.music.playback.util.LongArrayList r5) {
            r3 = this;
            r3 = -1
            r0 = 0
        L2:
            int r1 = r5.size()
            if (r0 >= r1) goto L17
            long r1 = r5.get(r0)
            int r1 = providerId(r1)
            if (r1 != r4) goto L13
            goto L17
        L13:
            int r0 = r0 + 1
            r3 = r1
            goto L2
        L17:
            return r3
    }

    public static /* synthetic */ void g(java.util.concurrent.atomic.AtomicBoolean r0, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            lambda$canSetRepeatMode$2(r0, r1)
            return
    }

    private java.lang.String getAssetSource(com.apple.android.music.playback.model.PlayerMediaItem r1) {
            r0 = this;
            if (r1 == 0) goto L7
            java.lang.String r0 = r1.getPlaybackSource()
            return r0
        L7:
            java.lang.String r0 = "unknown"
            return r0
    }

    private int getSizeAcrossProviders() {
            r5 = this;
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r3 = r5.providersById
            int r3 = r3.size()
            if (r1 >= r3) goto L29
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r3 = r5.providersById
            java.lang.Object r3 = r3.valueAt(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3
            boolean r4 = r3 instanceof com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
            if (r4 == 0) goto L1f
            r4 = r3
            com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider r4 = (com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider) r4
            int r4 = r4.getRemovedTracksCount()
            goto L20
        L1f:
            r4 = r0
        L20:
            int r3 = r3.getItemCount()
            int r3 = r3 - r4
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L3
        L29:
            return r2
    }

    private void handleAudioQualityChanged() {
            r2 = this;
            int r0 = r2.invalidationPolicy
            r0 = r0 & 64
            if (r0 == 0) goto L11
            android.os.Handler r0 = r2.eventHandler
            r1 = 18
            android.os.Message r0 = r0.obtainMessage(r1)
            r0.sendToTarget()
        L11:
            android.os.Handler r2 = r2.eventHandler
            com.apple.android.music.playback.queue.PlaybackQueueUpdate r0 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate
            com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_AUDIO_QUALITY_CHANGED
            r0.<init>(r1)
            r1 = 14
            android.os.Message r2 = r2.obtainMessage(r1, r0)
            r2.sendToTarget()
            return
    }

    private void handleContentRestrictionsChanged() {
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.currentIndex     // Catch: java.lang.Throwable -> L10
            r1 = -1
            if (r0 != r1) goto L12
            com.apple.android.music.playback.util.LongArrayList r0 = r4.queueIds     // Catch: java.lang.Throwable -> L10
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L10
            return
        L10:
            r0 = move-exception
            goto L56
        L12:
            int r0 = r4.currentIndex     // Catch: java.lang.Throwable -> L10
            com.apple.android.music.playback.util.LongArrayList r2 = r4.queueIds     // Catch: java.lang.Throwable -> L10
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L10
            int r0 = r4.adjustStartIndex(r0, r2)     // Catch: java.lang.Throwable -> L10
            r4.currentIndex = r0     // Catch: java.lang.Throwable -> L10
            r0 = 0
            r4.allItems = r0     // Catch: java.lang.Throwable -> L10
            r4.upcomingItems = r0     // Catch: java.lang.Throwable -> L10
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L10
            android.os.Handler r0 = r4.eventHandler
            r2 = 18
            android.os.Message r0 = r0.obtainMessage(r2)
            r0.sendToTarget()
            android.os.Handler r0 = r4.eventHandler
            com.apple.android.music.playback.queue.PlaybackQueueUpdate r2 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate
            r2.<init>()
            r3 = 14
            android.os.Message r0 = r0.obtainMessage(r3, r2)
            r0.sendToTarget()
            int r0 = r4.currentIndex
            if (r0 != r1) goto L55
            android.os.Handler r4 = r4.eventHandler
            com.apple.android.music.playback.model.EmptyPlaybackQueueException r0 = new com.apple.android.music.playback.model.EmptyPlaybackQueueException
            r0.<init>()
            r1 = 21
            android.os.Message r4 = r4.obtainMessage(r1, r0)
            r4.sendToTarget()
        L55:
            return
        L56:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    private void handleDynamicProviderItemsUpdated(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r10) {
            r9 = this;
            monitor-enter(r9)
            int r0 = r9.getSizeAcrossProviders()     // Catch: java.lang.Throwable -> L11
            com.apple.android.music.playback.util.LongArrayList r1 = r9.queueIds     // Catch: java.lang.Throwable -> L11
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L11
            int r2 = r0 - r1
            if (r2 > 0) goto L14
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L11
            return
        L11:
            r10 = move-exception
            goto L8e
        L14:
            com.apple.android.music.playback.util.LongArrayList r3 = r9.queueIds     // Catch: java.lang.Throwable -> L11
            r3.ensureCapacity(r0)     // Catch: java.lang.Throwable -> L11
            int r0 = r10.getItemCount()     // Catch: java.lang.Throwable -> L11
            int r0 = r0 - r2
            r10.getItemCount()     // Catch: java.lang.Throwable -> L11
            r3 = 1
            if (r0 >= 0) goto L34
            com.apple.android.music.playback.util.LongArrayList r0 = r9.queueIds     // Catch: java.lang.Throwable -> L11
            int r4 = r0.size()     // Catch: java.lang.Throwable -> L11
            int r4 = r4 - r3
            long r4 = r0.get(r4)     // Catch: java.lang.Throwable -> L11
            int r0 = providerIndex(r4)     // Catch: java.lang.Throwable -> L11
            int r0 = r0 + r3
        L34:
            com.apple.android.music.playback.queue.SequentialPlaybackQueueIndexGenerator r4 = new com.apple.android.music.playback.queue.SequentialPlaybackQueueIndexGenerator     // Catch: java.lang.Throwable -> L11
            r4.<init>(r0, r2)     // Catch: java.lang.Throwable -> L11
            int r0 = r10.getId()     // Catch: java.lang.Throwable -> L11
            com.apple.android.music.playback.util.LongArrayList r5 = r9.queueIds     // Catch: java.lang.Throwable -> L11
            int r5 = r5.size()     // Catch: java.lang.Throwable -> L11
            int r6 = r4.nextIndex()     // Catch: java.lang.Throwable -> L11
        L47:
            r7 = -1
            if (r6 == r7) goto L5a
            long r6 = queueId(r0, r6)     // Catch: java.lang.Throwable -> L11
            com.apple.android.music.playback.util.LongArrayList r8 = r9.queueIds     // Catch: java.lang.Throwable -> L11
            r8.add(r5, r6)     // Catch: java.lang.Throwable -> L11
            int r6 = r4.nextIndex()     // Catch: java.lang.Throwable -> L11
            int r5 = r5 + 1
            goto L47
        L5a:
            r9.validateState()     // Catch: java.lang.Throwable -> L11
            int r10 = r10.getInsertionNotificationMode()     // Catch: java.lang.Throwable -> L11
            r0 = 2
            if (r10 != r0) goto L84
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r10 = new com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder     // Catch: java.lang.Throwable -> L11
            r10.<init>()     // Catch: java.lang.Throwable -> L11
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r10 = r10.setInsertionType(r0)     // Catch: java.lang.Throwable -> L11
            r0 = 3
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r10 = r10.setContainerType(r0)     // Catch: java.lang.Throwable -> L11
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r10 = r10.setItemType(r3)     // Catch: java.lang.Throwable -> L11
            int r1 = r1 - r3
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r10 = r10.setIndex(r1)     // Catch: java.lang.Throwable -> L11
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r10 = r10.setNumOfItems(r2)     // Catch: java.lang.Throwable -> L11
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r10 = r10.build()     // Catch: java.lang.Throwable -> L11
            goto L89
        L84:
            com.apple.android.music.playback.queue.PlaybackQueueUpdate r10 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate     // Catch: java.lang.Throwable -> L11
            r10.<init>()     // Catch: java.lang.Throwable -> L11
        L89:
            r9.notifyQueueItemsChanged(r10)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L11
            return
        L8e:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L11
            throw r10
    }

    private void handleRefreshAccountFlags(boolean r6) {
            r5 = this;
            int r0 = r5.continuousPlaybackMode
            r1 = 0
            r2 = 1
            r3 = 2
            if (r0 == r3) goto La
            r4 = 3
            if (r0 != r4) goto Le
        La:
            if (r6 != 0) goto Le
            r4 = r2
            goto Lf
        Le:
            r4 = r1
        Lf:
            if (r0 != r2) goto L15
            if (r6 != r2) goto L15
            r6 = r2
            goto L16
        L15:
            r6 = r1
        L16:
            if (r4 == 0) goto L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r6 = r5.softQueueProvider
            if (r6 == 0) goto L26
            int r6 = r6.getContainerType()
            r0 = 6
            if (r6 != r0) goto L26
            r5.continuousPlaybackModeForNextQueue = r2
            goto L2e
        L26:
            r5.setContinuousPlaybackInternal(r1, r1)
            goto L2e
        L2a:
            if (r6 == 0) goto L2e
            r5.continuousPlaybackModeForNextQueue = r3
        L2e:
            return
    }

    private int indexOfMappedId(long r5) {
            r4 = this;
            android.util.LongSparseArray<java.lang.Long> r0 = r4.mappedIds
            int r0 = r0.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L1d
            android.util.LongSparseArray<java.lang.Long> r2 = r4.mappedIds
            java.lang.Object r2 = r2.valueAt(r1)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L1a
            return r1
        L1a:
            int r1 = r1 + 1
            goto L7
        L1d:
            r4 = -1
            return r4
    }

    private boolean isCurrentIndexInSoftQueue() {
            r4 = this;
            int r0 = r4.currentIndex
            r1 = 0
            if (r0 < 0) goto L28
            com.apple.android.music.playback.util.LongArrayList r2 = r4.queueIds
            int r2 = r2.size()
            if (r0 >= r2) goto L28
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r4.softQueueProvider
            if (r0 != 0) goto L12
            goto L28
        L12:
            com.apple.android.music.playback.util.LongArrayList r0 = r4.queueIds
            int r2 = r4.currentIndex
            long r2 = r0.get(r2)
            int r0 = providerId(r2)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = r4.softQueueProvider
            int r4 = r4.getId()
            if (r0 != r4) goto L28
            r4 = 1
            return r4
        L28:
            return r1
    }

    private boolean isPlayableItem(com.apple.android.music.playback.model.PlayerQueueItem r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r4.getItem()
            boolean r2 = r1.isPlayableContent()
            if (r2 == 0) goto L18
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r3.playerContext
            boolean r1 = r2.canPlayItemWithCurrentRestrictions(r1)
            if (r1 == 0) goto L18
            r1 = 1
            goto L19
        L18:
            r1 = r0
        L19:
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.getItem()
            boolean r4 = r4.isFromContinuousPlayback()
            if (r4 == 0) goto L28
            int r3 = r3.repeatMode
            if (r3 == 0) goto L28
            return r0
        L28:
            return r1
    }

    private boolean isPlayerMediaItemCached(com.apple.android.music.playback.model.PlayerMediaItem r2) {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r1.playerContext
            boolean r1 = r1.isAssetCacheEnabled()
            r0 = 0
            if (r1 != 0) goto La
            return r0
        La:
            boolean r1 = r2.isCacheable()
            if (r1 != 0) goto L11
            return r0
        L11:
            java.lang.String r1 = r2.getPlaybackStoreId()     // Catch: java.lang.NumberFormatException -> L1e
            long r1 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L1e
            boolean r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.isAssetCached(r1)
            return r1
        L1e:
            return r0
    }

    private boolean isPlayerMediaItemDownloaded(com.apple.android.music.playback.model.PlayerMediaItem r5) {
            r4 = this;
            java.lang.String r4 = r5.getDownloadMediaAssetUrl()
            if (r4 == 0) goto L18
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L18
            android.net.Uri r0 = android.net.Uri.parse(r4)
            boolean r0 = com.apple.android.music.playback.util.PlaybackUtil.isReadableFile(r0)
            if (r0 == 0) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            boolean r1 = r5.isDownloadedAsset()
            java.lang.String r5 = r5.getPlaybackStoreId()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "isPlayerMediaItemDownloaded: assetUrl = "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = " isReadable: "
            r2.append(r4)
            r2.append(r0)
            java.lang.String r4 = ", isDownloaded: "
            r2.append(r4)
            r2.append(r1)
            java.lang.String r4 = " , playbackID: "
            r2.append(r4)
            r2.append(r5)
            return r0
    }

    private static /* synthetic */ void lambda$addItemsInternal$5(java.util.concurrent.atomic.AtomicInteger r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2) {
            if (r2 == 0) goto Lb
            int r2 = r2.getContainerType()
            r0 = 6
            if (r2 != r0) goto Lb
            r2 = 0
            goto Lc
        Lb:
            r2 = 1
        Lc:
            r1.addAndGet(r2)
            return
    }

    private static /* synthetic */ void lambda$canSetContinuousPlaybackMode$4(java.util.concurrent.atomic.AtomicBoolean r2, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3) {
            if (r3 == 0) goto L12
            int r0 = r3.getContainerType()
            r1 = 6
            if (r0 == r1) goto L12
            boolean r3 = r3.isDynamic()
            r0 = 1
            r3 = r3 ^ r0
            r2.compareAndSet(r0, r3)
        L12:
            return
    }

    private static /* synthetic */ void lambda$canSetRepeatMode$2(java.util.concurrent.atomic.AtomicBoolean r2, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3) {
            if (r3 == 0) goto L12
            int r0 = r3.getContainerType()
            r1 = 6
            if (r0 == r1) goto L12
            boolean r3 = r3.isDynamic()
            r0 = 1
            r3 = r3 ^ r0
            r2.compareAndSet(r0, r3)
        L12:
            return
    }

    private static /* synthetic */ void lambda$canSetShuffleMode$3(java.util.concurrent.atomic.AtomicBoolean r2, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3) {
            if (r3 == 0) goto L12
            int r0 = r3.getContainerType()
            r1 = 6
            if (r0 == r1) goto L12
            boolean r3 = r3.isDynamic()
            r0 = 1
            r3 = r3 ^ r0
            r2.compareAndSet(r0, r3)
        L12:
            return
    }

    private static /* synthetic */ void lambda$getQueueHasMultipleContainers$1(java.util.concurrent.atomic.AtomicInteger r2, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3) {
            if (r3 == 0) goto L13
            int r0 = r3.getContainerType()
            r1 = 6
            if (r0 == r1) goto L13
            int r3 = r3.getItemCount()
            r0 = 1
            if (r3 <= r0) goto L13
            r2.incrementAndGet()
        L13:
            return
    }

    private /* synthetic */ kotlin.Unit lambda$refreshAccountFlags$0(java.lang.Boolean r1) {
            r0 = this;
            boolean r1 = r1.booleanValue()
            r0.accountFlagsRefreshed = r1
            r0.didRefreshAccountFlags()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private /* synthetic */ void lambda$setContinuousPlaybackInternal$6(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3) {
            r2 = this;
            java.util.Objects.toString(r3)
            if (r3 == 0) goto Lf
            int r0 = r3.getContainerType()
            r1 = 6
            if (r0 != r1) goto Lf
            r2.removeProviderInternal(r3)
        Lf:
            return
    }

    private void loadStateInternal() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueuePersistenceHelper r0 = r0.persistenceHelper
            r0.loadState()
            return
    }

    private void moveItemInternal(long r4, long r6, int r8) {
            r3 = this;
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L5
            return
        L5:
            monitor-enter(r3)
            boolean r0 = r3.canEdit()     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L11
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Le
            return
        Le:
            r4 = move-exception
            goto Lc4
        L11:
            com.apple.android.music.playback.util.LongArrayList r0 = r3.queueIds     // Catch: java.lang.Throwable -> Le
            int r0 = r0.indexOf(r4)     // Catch: java.lang.Throwable -> Le
            if (r0 < 0) goto Lc2
            int r1 = r3.currentIndex     // Catch: java.lang.Throwable -> Le
            if (r0 != r1) goto L1f
            goto Lc2
        L1f:
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> Le
            int r6 = r1.indexOf(r6)     // Catch: java.lang.Throwable -> Le
            if (r6 < 0) goto Lc0
            int r7 = r3.currentIndex     // Catch: java.lang.Throwable -> Le
            if (r6 != r7) goto L2d
            goto Lc0
        L2d:
            com.apple.android.music.playback.util.LongArrayList r7 = r3.queueIds     // Catch: java.lang.Throwable -> Le
            long r1 = r7.remove(r0)     // Catch: java.lang.Throwable -> Le
            if (r0 >= r6) goto L3a
            r7 = 2
            if (r8 != r7) goto L3a
            int r6 = r6 + (-1)
        L3a:
            com.apple.android.music.playback.util.LongArrayList r7 = r3.queueIds     // Catch: java.lang.Throwable -> Le
            r7.add(r6, r1)     // Catch: java.lang.Throwable -> Le
            r7 = 0
            r3.allItems = r7     // Catch: java.lang.Throwable -> Le
            int r8 = r3.currentIndex     // Catch: java.lang.Throwable -> Le
            if (r0 > r8) goto L48
            if (r6 <= r8) goto L4a
        L48:
            r3.upcomingItems = r7     // Catch: java.lang.Throwable -> Le
        L4a:
            com.apple.android.music.playback.queue.QueueSectionWindow r7 = r3.queueSectionWindow     // Catch: java.lang.Throwable -> Le
            boolean r7 = r7.isEmpty()     // Catch: java.lang.Throwable -> Le
            if (r7 != 0) goto L59
            com.apple.android.music.playback.queue.QueueSectionWindow r7 = r3.queueSectionWindow     // Catch: java.lang.Throwable -> Le
            boolean r7 = r7.onItemMoved(r0, r6)     // Catch: java.lang.Throwable -> Le
            goto L5a
        L59:
            r7 = 0
        L5a:
            if (r7 == 0) goto L65
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r8 = r3.itemCache     // Catch: java.lang.Throwable -> Le
            java.lang.Long r1 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> Le
            r8.remove(r1)     // Catch: java.lang.Throwable -> Le
        L65:
            int r8 = providerId(r4)     // Catch: java.lang.Throwable -> Le
            int r4 = providerIndex(r4)     // Catch: java.lang.Throwable -> Le
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r5 = r3.providersById     // Catch: java.lang.Throwable -> Le
            java.lang.Object r5 = r5.get(r8)     // Catch: java.lang.Throwable -> Le
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r5     // Catch: java.lang.Throwable -> Le
            r5.didMoveItem(r4)     // Catch: java.lang.Throwable -> Le
            int r4 = r3.invalidationPolicy     // Catch: java.lang.Throwable -> Le
            r4 = r4 & 1
            if (r4 == 0) goto L89
            android.os.Handler r4 = r3.eventHandler     // Catch: java.lang.Throwable -> Le
            r5 = 18
            android.os.Message r4 = r4.obtainMessage(r5)     // Catch: java.lang.Throwable -> Le
            r4.sendToTarget()     // Catch: java.lang.Throwable -> Le
        L89:
            android.os.Handler r4 = r3.eventHandler     // Catch: java.lang.Throwable -> Le
            com.apple.android.music.playback.queue.PlaybackQueueItemMoved r5 = new com.apple.android.music.playback.queue.PlaybackQueueItemMoved     // Catch: java.lang.Throwable -> Le
            r5.<init>(r0, r6)     // Catch: java.lang.Throwable -> Le
            r6 = 14
            android.os.Message r4 = r4.obtainMessage(r6, r5)     // Catch: java.lang.Throwable -> Le
            r4.sendToTarget()     // Catch: java.lang.Throwable -> Le
            android.os.Handler r4 = r3.workHandler     // Catch: java.lang.Throwable -> Le
            r5 = 11
            r4.removeMessages(r5)     // Catch: java.lang.Throwable -> Le
            android.os.Handler r4 = r3.workHandler     // Catch: java.lang.Throwable -> Le
            android.os.Message r4 = r4.obtainMessage(r5)     // Catch: java.lang.Throwable -> Le
            r4.sendToTarget()     // Catch: java.lang.Throwable -> Le
            if (r7 == 0) goto Lbb
            android.os.Handler r4 = r3.workHandler     // Catch: java.lang.Throwable -> Le
            r5 = 10
            r4.removeMessages(r5)     // Catch: java.lang.Throwable -> Le
            android.os.Handler r4 = r3.workHandler     // Catch: java.lang.Throwable -> Le
            android.os.Message r4 = r4.obtainMessage(r5)     // Catch: java.lang.Throwable -> Le
            r4.sendToTarget()     // Catch: java.lang.Throwable -> Le
        Lbb:
            r3.validateState()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Le
            return
        Lc0:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Le
            return
        Lc2:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Le
            return
        Lc4:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Le
            throw r4
    }

    private int nextItemIndexForIndexWithRepeatMode(int r8, int r9) {
            r7 = this;
            monitor-enter(r7)
            com.apple.android.music.playback.util.LongArrayList r4 = r7.queueIds     // Catch: java.lang.Throwable -> L13
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r5 = r7.providersById     // Catch: java.lang.Throwable -> L13
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r6 = r7.itemCache     // Catch: java.lang.Throwable -> L13
            r1 = r7
            r2 = r8
            r3 = r9
            int r7 = r1.nextItemIndexForIndexWithRepeatMode(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            return r7
        L10:
            r0 = move-exception
        L11:
            r7 = r0
            goto L16
        L13:
            r0 = move-exception
            r1 = r7
            goto L11
        L16:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r7
    }

    private int nextItemIndexForIndexWithRepeatMode(int r4, int r5, com.apple.android.music.playback.util.LongArrayList r6, android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r7, android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r8) {
            r3 = this;
            r0 = -1
            if (r4 < r0) goto L3a
            int r1 = r6.size()
            int r1 = r1 + (-1)
            if (r4 < r1) goto Le
            if (r5 != 0) goto Le
            goto L3a
        Le:
            int r1 = r6.size()
            int r4 = r4 + 1
            r2 = 0
            if (r5 == 0) goto L1a
            if (r4 < r1) goto L1a
            r4 = r2
        L1a:
            com.apple.android.music.playback.model.PlayerQueueItem r6 = r3.getItemAtIndex(r4, r6, r7, r8)
            r7 = r2
        L1f:
            boolean r6 = r3.isPlayableItem(r6)
            if (r6 != 0) goto L39
            int r7 = r7 + 1
            if (r7 < r1) goto L2a
            return r0
        L2a:
            int r4 = r4 + 1
            if (r5 == 0) goto L31
            if (r4 < r1) goto L31
            r4 = r2
        L31:
            if (r4 < r1) goto L34
            return r0
        L34:
            com.apple.android.music.playback.model.PlayerQueueItem r6 = r3.getItemAtIndex(r4)
            goto L1f
        L39:
            return r4
        L3a:
            return r0
    }

    private int nextProviderId() {
            r3 = this;
            int r0 = r3.invalidationPolicy
            r1 = 128(0x80, float:1.8E-43)
            r0 = r0 & r1
            if (r0 != r1) goto Lb
            r3 = 2147483646(0x7ffffffe, float:NaN)
            return r3
        Lb:
            java.util.concurrent.atomic.AtomicInteger r0 = r3.providerIdGenerator
            r1 = 2147483645(0x7ffffffd, float:NaN)
            r2 = 0
            r0.compareAndSet(r1, r2)
            java.util.concurrent.atomic.AtomicInteger r3 = r3.providerIdGenerator
            int r3 = r3.incrementAndGet()
            return r3
    }

    private void notifyQueueItemsChanged(com.apple.android.music.playback.queue.PlaybackQueueUpdate r4) {
            r3 = this;
            r0 = 0
            r3.allItems = r0
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds
            int r1 = r1.size()
            int r2 = r3.currentIndex
            int r1 = r1 - r2
            int r2 = r3.maxUpcomingItemsCount
            if (r1 > r2) goto L12
            r3.upcomingItems = r0
        L12:
            com.apple.android.music.playback.util.LongArrayList r0 = r3.queueIds
            r0.size()
            int r0 = r3.invalidationPolicy
            r0 = r0 & 32
            if (r0 == 0) goto L28
            android.os.Handler r0 = r3.eventHandler
            r1 = 18
            android.os.Message r0 = r0.obtainMessage(r1)
            r0.sendToTarget()
        L28:
            android.os.Handler r0 = r3.eventHandler
            r1 = 14
            android.os.Message r4 = r0.obtainMessage(r1, r4)
            r4.sendToTarget()
            android.os.Handler r4 = r3.workHandler
            r0 = 11
            r4.removeMessages(r0)
            android.os.Handler r4 = r3.workHandler
            android.os.Message r4 = r4.obtainMessage(r0)
            r4.sendToTarget()
            com.apple.android.music.playback.util.LongArrayList r3 = r3.queueIds
            r3.size()
            return
    }

    private boolean onNewQueuePlayback(com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r6) {
            r5 = this;
            boolean r0 = r5.shouldAppendContinuousProvider()
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r5.softQueueProvider
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L13
            int r1 = r1.getContainerType()
            r4 = 6
            if (r1 != r4) goto L13
            r1 = r3
            goto L14
        L13:
            r1 = r2
        L14:
            if (r0 == 0) goto L24
            if (r1 != 0) goto L24
            android.os.Handler r5 = r5.eventHandler
            r0 = 22
            android.os.Message r5 = r5.obtainMessage(r0, r6)
            r5.sendToTarget()
            return r3
        L24:
            if (r1 == 0) goto L2f
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = r5.softQueueProvider
            int r6 = r5.getCurrentIndex()
            r5.setCurrentIndex(r6)
        L2f:
            return r2
    }

    private void populateAllItems() {
            r6 = this;
            android.util.Range r1 = new android.util.Range
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 2147483647(0x7fffffff, float:NaN)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r0, r2)
            com.apple.android.music.playback.util.LongArrayList r2 = r6.queueIds
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r3 = r6.providersById
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r4 = r6.itemCache
            int r5 = r6.maxUpcomingItemsCount
            r0 = r6
            java.util.ArrayList r6 = r0.populateItems(r1, r2, r3, r4, r5)
            r0.allItems = r6
            return
    }

    private java.util.ArrayList<com.apple.android.music.playback.model.PlayerQueueItem> populateItems(android.util.Range<java.lang.Integer> r9, com.apple.android.music.playback.util.LongArrayList r10, android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r11, android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r12, int r13) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r9 != 0) goto L8
            return r0
        L8:
            java.lang.Comparable r1 = r9.getLower()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r3 = r1.intValue()
            java.lang.Comparable r9 = r9.getUpper()
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            java.lang.System.currentTimeMillis()
            r10.size()
            r11.size()
            r12.size()
            r4 = 0
            r2 = r8
            r5 = r10
            r6 = r11
            r7 = r12
            int r8 = r2.nextItemIndexForIndexWithRepeatMode(r3, r4, r5, r6, r7)
            r1 = r2
            r4 = r5
            r5 = r6
            r6 = r7
            r2 = r8
        L36:
            r8 = -1
            if (r2 == r8) goto L4e
            if (r2 > r9) goto L4e
            int r8 = r0.size()
            if (r8 >= r13) goto L4e
            com.apple.android.music.playback.model.PlayerQueueItem r8 = r1.getItemAtIndex(r2, r4, r5, r6)
            r0.add(r8)
            r3 = 0
            int r2 = r1.nextItemIndexForIndexWithRepeatMode(r2, r3, r4, r5, r6)
            goto L36
        L4e:
            r0.trimToSize()
            r0.size()
            java.lang.System.currentTimeMillis()
            return r0
    }

    private void populateUpcomingItems() {
            r6 = this;
            android.util.Range r1 = new android.util.Range
            int r0 = r6.currentIndex
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 2147483647(0x7fffffff, float:NaN)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r0, r2)
            com.apple.android.music.playback.util.LongArrayList r2 = r6.queueIds
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r3 = r6.providersById
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r4 = r6.itemCache
            int r5 = r6.maxUpcomingItemsCount
            r0 = r6
            java.util.ArrayList r6 = r0.populateItems(r1, r2, r3, r4, r5)
            r0.upcomingItems = r6
            return
    }

    private void prepareProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r9, int r10) {
            r8 = this;
            r9.getId()
            java.util.UUID r0 = r8.queueUUID
            java.util.Objects.toString(r0)
            int r0 = r9.getId()
            r1 = -1
            if (r0 != r1) goto L16
            int r0 = r8.nextProviderId()
            r9.setId(r0)
        L16:
            monitor-enter(r8)
            r0 = 1
            if (r10 == r0) goto L20
            r0 = 6
            if (r10 == r0) goto L20
            r0 = 5
            if (r10 != r0) goto L2b
        L20:
            android.util.SparseArray<android.util.Pair<com.apple.android.music.playback.queue.PlaybackQueueItemProvider, java.lang.Integer>> r0 = r8.pendingProviders     // Catch: java.lang.Throwable -> L4f
            r0.clear()     // Catch: java.lang.Throwable -> L4f
            java.util.UUID r0 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L4f
            r8.queueUUID = r0     // Catch: java.lang.Throwable -> L4f
        L2b:
            java.util.UUID r0 = r8.queueUUID     // Catch: java.lang.Throwable -> L4f
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L4f
            android.util.SparseArray<android.util.Pair<com.apple.android.music.playback.queue.PlaybackQueueItemProvider, java.lang.Integer>> r0 = r8.pendingProviders     // Catch: java.lang.Throwable -> L4f
            int r1 = r9.getId()     // Catch: java.lang.Throwable -> L4f
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L4f
            android.util.Pair r10 = android.util.Pair.create(r9, r10)     // Catch: java.lang.Throwable -> L4f
            r0.put(r1, r10)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L4f
            com.apple.android.music.playback.player.MediaPlayerContext r4 = r8.playerContext
            java.util.concurrent.ExecutorService r5 = r8.providerExecutorService
            android.os.Handler r6 = r8.workHandler
            r7 = r8
            r3 = r8
            r2 = r9
            r2.prepare(r3, r4, r5, r6, r7)
            return
        L4f:
            r0 = move-exception
            r3 = r8
        L51:
            r8 = r0
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L54
            throw r8
        L54:
            r0 = move-exception
            goto L51
    }

    private int previousItemIndexForIndexAndRepeatMode(int r5, int r6) {
            r4 = this;
            monitor-enter(r4)
            r0 = -1
            if (r5 > 0) goto La
            if (r6 != 0) goto La
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8
            return r0
        L8:
            r5 = move-exception
            goto L3c
        La:
            com.apple.android.music.playback.util.LongArrayList r1 = r4.queueIds     // Catch: java.lang.Throwable -> L8
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L8
            int r5 = r5 + (-1)
            if (r6 == 0) goto L18
            if (r5 >= 0) goto L18
            int r5 = r1 + (-1)
        L18:
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r4.getItemAtIndex(r5)     // Catch: java.lang.Throwable -> L8
            r3 = 0
        L1d:
            boolean r2 = r4.isPlayableItem(r2)     // Catch: java.lang.Throwable -> L8
            if (r2 != 0) goto L3a
            int r3 = r3 + 1
            if (r3 < r1) goto L29
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8
            return r0
        L29:
            int r5 = r5 + (-1)
            if (r6 == 0) goto L31
            if (r5 >= 0) goto L31
            int r5 = r1 + (-1)
        L31:
            if (r5 >= 0) goto L35
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8
            return r0
        L35:
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r4.getItemAtIndex(r5)     // Catch: java.lang.Throwable -> L8
            goto L1d
        L3a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8
            return r5
        L3c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8
            throw r5
    }

    private static int providerId(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            return r1
    }

    public static int providerIndex(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            return r2
    }

    private static long queueId(int r4, int r5) {
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    private long queueIdForNextOrPreviousProviderAfterIndex(int r5, boolean r6) {
            r4 = this;
            com.apple.android.music.playback.util.LongArrayList r0 = r4.queueIds
            long r0 = r0.get(r5)
            int r0 = providerId(r0)
        La:
            if (r5 < 0) goto L29
            com.apple.android.music.playback.util.LongArrayList r1 = r4.queueIds
            int r1 = r1.size()
            if (r5 >= r1) goto L29
            com.apple.android.music.playback.util.LongArrayList r1 = r4.queueIds
            long r1 = r1.get(r5)
            int r3 = providerId(r1)
            if (r0 == r3) goto L21
            return r1
        L21:
            if (r6 == 0) goto L26
            int r5 = r5 + 1
            goto La
        L26:
            int r5 = r5 + (-1)
            goto La
        L29:
            r4 = -1
            return r4
    }

    private long queueIdForNextProviderAfterIndex(int r2) {
            r1 = this;
            r0 = 1
            long r1 = r1.queueIdForNextOrPreviousProviderAfterIndex(r2, r0)
            return r1
    }

    private long queueIdForPreviousProviderAfterIndex(int r2) {
            r1 = this;
            r0 = 0
            long r1 = r1.queueIdForNextOrPreviousProviderAfterIndex(r2, r0)
            return r1
    }

    private void refreshAccountFlags() {
            r3 = this;
            r0 = 0
            r3.accountFlagsRefreshed = r0
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r3.playbackStoreConfig
            Gj.l r1 = new Gj.l
            r2 = 7
            r1.<init>(r3, r2)
            r0.refreshAccountFlags(r1)
            return
    }

    private void removeItemInternal(long r4) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.canEdit()     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto Lc
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r4 = move-exception
            goto L93
        Lc:
            com.apple.android.music.playback.util.LongArrayList r0 = r3.queueIds     // Catch: java.lang.Throwable -> L9
            int r0 = r0.indexOf(r4)     // Catch: java.lang.Throwable -> L9
            if (r0 < 0) goto L91
            int r1 = r3.currentIndex     // Catch: java.lang.Throwable -> L9
            if (r0 != r1) goto L19
            goto L91
        L19:
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L9
            r1.remove(r0)     // Catch: java.lang.Throwable -> L9
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r1 = r3.itemCache     // Catch: java.lang.Throwable -> L9
            java.lang.Long r2 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L9
            r1.remove(r2)     // Catch: java.lang.Throwable -> L9
            r1 = 0
            r3.allItems = r1     // Catch: java.lang.Throwable -> L9
            int r2 = r3.currentIndex     // Catch: java.lang.Throwable -> L9
            if (r0 <= r2) goto L30
            r3.upcomingItems = r1     // Catch: java.lang.Throwable -> L9
        L30:
            com.apple.android.music.playback.queue.QueueSectionWindow r1 = r3.queueSectionWindow     // Catch: java.lang.Throwable -> L9
            boolean r1 = r1.onItemIndexRemoved(r0)     // Catch: java.lang.Throwable -> L9
            int r2 = providerId(r4)     // Catch: java.lang.Throwable -> L9
            int r4 = providerIndex(r4)     // Catch: java.lang.Throwable -> L9
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r5 = r3.providersById     // Catch: java.lang.Throwable -> L9
            java.lang.Object r5 = r5.get(r2)     // Catch: java.lang.Throwable -> L9
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r5     // Catch: java.lang.Throwable -> L9
            r5.didRemoveItem(r4)     // Catch: java.lang.Throwable -> L9
            int r4 = r3.invalidationPolicy     // Catch: java.lang.Throwable -> L9
            r4 = r4 & 2
            if (r4 == 0) goto L5a
            android.os.Handler r4 = r3.eventHandler     // Catch: java.lang.Throwable -> L9
            r5 = 18
            android.os.Message r4 = r4.obtainMessage(r5)     // Catch: java.lang.Throwable -> L9
            r4.sendToTarget()     // Catch: java.lang.Throwable -> L9
        L5a:
            android.os.Handler r4 = r3.eventHandler     // Catch: java.lang.Throwable -> L9
            com.apple.android.music.playback.queue.PlaybackQueueItemRemoved r5 = new com.apple.android.music.playback.queue.PlaybackQueueItemRemoved     // Catch: java.lang.Throwable -> L9
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L9
            r0 = 14
            android.os.Message r4 = r4.obtainMessage(r0, r5)     // Catch: java.lang.Throwable -> L9
            r4.sendToTarget()     // Catch: java.lang.Throwable -> L9
            android.os.Handler r4 = r3.workHandler     // Catch: java.lang.Throwable -> L9
            r5 = 11
            r4.removeMessages(r5)     // Catch: java.lang.Throwable -> L9
            android.os.Handler r4 = r3.workHandler     // Catch: java.lang.Throwable -> L9
            android.os.Message r4 = r4.obtainMessage(r5)     // Catch: java.lang.Throwable -> L9
            r4.sendToTarget()     // Catch: java.lang.Throwable -> L9
            if (r1 == 0) goto L8c
            android.os.Handler r4 = r3.workHandler     // Catch: java.lang.Throwable -> L9
            r5 = 10
            r4.removeMessages(r5)     // Catch: java.lang.Throwable -> L9
            android.os.Handler r4 = r3.workHandler     // Catch: java.lang.Throwable -> L9
            android.os.Message r4 = r4.obtainMessage(r5)     // Catch: java.lang.Throwable -> L9
            r4.sendToTarget()     // Catch: java.lang.Throwable -> L9
        L8c:
            r3.validateState()     // Catch: java.lang.Throwable -> L9
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9
            return
        L91:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9
            return
        L93:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9
            throw r4
    }

    private void resetQueue(int r7, int r8, int r9) {
            r6 = this;
            android.os.Handler r0 = r6.workHandler
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            android.os.Handler r0 = r6.playerHandler
            r0.removeCallbacksAndMessages(r1)
            android.os.Handler r0 = r6.eventHandler
            r0.removeCallbacksAndMessages(r1)
            r0 = 7
            r2 = -1
            r3 = 0
            if (r8 != r0) goto L3b
            com.apple.android.music.playback.util.LongArrayList r8 = r6.queueIds
            int r0 = r6.currentIndex
            long r4 = r8.get(r0)
            long r8 = queueId(r9, r3)
            int r0 = r6.indexOfMappedId(r4)
            if (r0 == r2) goto L31
            android.util.LongSparseArray<java.lang.Long> r4 = r6.mappedIds
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r4.setValueAt(r0, r8)
            goto L40
        L31:
            android.util.LongSparseArray<java.lang.Long> r0 = r6.mappedIds
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r0.put(r4, r8)
            goto L40
        L3b:
            android.util.LongSparseArray<java.lang.Long> r8 = r6.mappedIds
            r8.clear()
        L40:
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r8 = r6.providersById
            int r8 = r8.size()
        L46:
            if (r3 >= r8) goto L57
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r9 = r6.providersById
            java.lang.Object r9 = r9.valueAt(r3)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r9 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r9
            r0 = 1
            r9.release(r0)
            int r3 = r3 + 1
            goto L46
        L57:
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r8 = r6.providersById
            r8.clear()
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r8 = r6.itemCache
            r8.evictAll()
            com.apple.android.music.playback.util.LongArrayList r8 = r6.queueIds
            int r8 = r8.size()
            int r8 = r8 - r7
            int r8 = java.lang.Math.abs(r8)
            r9 = 100
            if (r8 > r9) goto L7b
            com.apple.android.music.playback.util.LongArrayList r8 = r6.queueIds
            r8.clear()
            com.apple.android.music.playback.util.LongArrayList r8 = r6.queueIds
            r8.ensureCapacity(r7)
            goto L82
        L7b:
            com.apple.android.music.playback.util.LongArrayList r8 = new com.apple.android.music.playback.util.LongArrayList
            r8.<init>(r7)
            r6.queueIds = r8
        L82:
            r6.allItems = r1
            r6.upcomingItems = r1
            r6.softQueueProvider = r1
            r6.currentIndex = r2
            com.apple.android.music.playback.queue.QueueSectionWindow r7 = r6.queueSectionWindow
            r7.reset()
            r6.validateState()
            return
    }

    private void saveItemsInternal() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.queue.PlaybackQueuePersistenceHelper r0 = r1.persistenceHelper     // Catch: java.lang.Throwable -> L8
            r0.saveQueueItems()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    private void savePropertiesInternal() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.queue.PlaybackQueuePersistenceHelper r0 = r1.persistenceHelper     // Catch: java.lang.Throwable -> L8
            r0.saveQueueProperties()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    private void setContinuousPlaybackInternal(boolean r2) {
            r1 = this;
            r0 = 0
            r1.setContinuousPlaybackInternal(r2, r0)
            return
    }

    private void setContinuousPlaybackInternal(boolean r11, boolean r12) {
            r10 = this;
            monitor-enter(r10)
            int r0 = r10.continuousPlaybackMode     // Catch: java.lang.Throwable -> L2a
            r1 = 1
            r2 = 0
            if (r0 == r1) goto La
            r3 = 3
            if (r0 != r3) goto Le
        La:
            if (r11 != r1) goto Le
            r3 = r1
            goto Lf
        Le:
            r3 = r2
        Lf:
            r4 = 2
            if (r0 != r4) goto L16
            if (r11 != 0) goto L16
            r0 = r1
            goto L17
        L16:
            r0 = r2
        L17:
            if (r3 != 0) goto L1e
            if (r0 == 0) goto L1c
            goto L1e
        L1c:
            r5 = r2
            goto L1f
        L1e:
            r5 = r1
        L1f:
            if (r12 != 0) goto L33
            if (r5 == 0) goto L2d
            if (r11 == 0) goto L26
            goto L27
        L26:
            r4 = r1
        L27:
            r10.continuousPlaybackMode = r4     // Catch: java.lang.Throwable -> L2a
            goto L2d
        L2a:
            r11 = move-exception
            goto L123
        L2d:
            int r4 = r10.continuousPlaybackModeForNextQueue     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L33
            r10.continuousPlaybackModeForNextQueue = r2     // Catch: java.lang.Throwable -> L2a
        L33:
            if (r12 == 0) goto L3d
            int r4 = r10.continuousPlaybackModeForNextQueue     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L3d
            r10.continuousPlaybackMode = r4     // Catch: java.lang.Throwable -> L2a
            r10.continuousPlaybackModeForNextQueue = r2     // Catch: java.lang.Throwable -> L2a
        L3d:
            r4 = 22
            if (r3 != 0) goto Lc6
            if (r12 == 0) goto L45
            goto Lc6
        L45:
            if (r0 == 0) goto Lef
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r12 = r10.autoPlayCancellationContext     // Catch: java.lang.Throwable -> L2a
            if (r12 != 0) goto L4d
            java.lang.String r12 = "null"
        L4d:
            java.util.Objects.toString(r12)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r12 = r10.autoPlayCancellationContext     // Catch: java.lang.Throwable -> L2a
            if (r12 == 0) goto L57
            r12.cancel()     // Catch: java.lang.Throwable -> L2a
        L57:
            android.os.Handler r12 = r10.eventHandler     // Catch: java.lang.Throwable -> L2a
            r12.removeMessages(r4)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r12 = r10.softQueueProvider     // Catch: java.lang.Throwable -> L2a
            int r12 = r12.getContainerType()     // Catch: java.lang.Throwable -> L2a
            r0 = 6
            if (r12 != r0) goto Lbb
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2a
            r12.<init>()     // Catch: java.lang.Throwable -> L2a
            int r0 = r10.getCurrentIndex()     // Catch: java.lang.Throwable -> L2a
            long r3 = r10.getIdAtIndex(r0)     // Catch: java.lang.Throwable -> L2a
            r0 = r2
        L73:
            com.apple.android.music.playback.util.LongArrayList r6 = r10.queueIds     // Catch: java.lang.Throwable -> L2a
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L2a
            if (r0 >= r6) goto L9b
            com.apple.android.music.playback.util.LongArrayList r6 = r10.queueIds     // Catch: java.lang.Throwable -> L2a
            long r6 = r6.get(r0)     // Catch: java.lang.Throwable -> L2a
            int r8 = providerId(r6)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r9 = r10.softQueueProvider     // Catch: java.lang.Throwable -> L2a
            int r9 = r9.getId()     // Catch: java.lang.Throwable -> L2a
            if (r9 != r8) goto L98
            int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r8 == 0) goto L98
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L2a
            r12.add(r6)     // Catch: java.lang.Throwable -> L2a
        L98:
            int r0 = r0 + 1
            goto L73
        L9b:
            int r0 = r12.size()     // Catch: java.lang.Throwable -> L2a
            if (r2 >= r0) goto Lb1
            java.lang.Object r0 = r12.get(r2)     // Catch: java.lang.Throwable -> L2a
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Throwable -> L2a
            long r6 = r0.longValue()     // Catch: java.lang.Throwable -> L2a
            r10.removeItemInternal(r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = r2 + 1
            goto L9b
        Lb1:
            com.apple.android.music.playback.util.LongArrayList r12 = r10.queueIds     // Catch: java.lang.Throwable -> L2a
            int r12 = r12.indexOf(r3)     // Catch: java.lang.Throwable -> L2a
            r10.setCurrentIndex(r12)     // Catch: java.lang.Throwable -> L2a
            goto Lef
        Lbb:
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r12 = r10.providersById     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.f r0 = new com.apple.android.music.playback.queue.f     // Catch: java.lang.Throwable -> L2a
            r0.<init>(r10)     // Catch: java.lang.Throwable -> L2a
            r10.enumSparseArray(r12, r0)     // Catch: java.lang.Throwable -> L2a
            goto Lef
        Lc6:
            com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider$BaseCancellationContext r12 = new com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider$BaseCancellationContext     // Catch: java.lang.Throwable -> L2a
            r12.<init>()     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r5 = r10.autoPlayCancellationContext     // Catch: java.lang.Throwable -> L2a
            java.util.Objects.toString(r5)     // Catch: java.lang.Throwable -> L2a
            android.os.Handler r5 = r10.eventHandler     // Catch: java.lang.Throwable -> L2a
            r5.removeMessages(r4)     // Catch: java.lang.Throwable -> L2a
            boolean r4 = r10.onNewQueuePlayback(r12)     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto Le1
            if (r3 == 0) goto Le0
            if (r4 == 0) goto Le0
            goto Le1
        Le0:
            r1 = r2
        Le1:
            if (r4 == 0) goto Le6
            r10.autoPlayCancellationContext = r12     // Catch: java.lang.Throwable -> L2a
            goto Led
        Le6:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r12 = r10.autoPlayCancellationContext     // Catch: java.lang.Throwable -> L2a
            if (r12 == 0) goto Led
            r12.reset()     // Catch: java.lang.Throwable -> L2a
        Led:
            r5 = r1
            r1 = r4
        Lef:
            if (r5 == 0) goto L121
            r10.updateAutoPlayAccountFlags(r11)     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L121
            int r11 = r10.invalidationPolicy     // Catch: java.lang.Throwable -> L2a
            r11 = r11 & 16
            if (r11 == 0) goto L107
            android.os.Handler r11 = r10.eventHandler     // Catch: java.lang.Throwable -> L2a
            r12 = 18
            android.os.Message r11 = r11.obtainMessage(r12)     // Catch: java.lang.Throwable -> L2a
            r11.sendToTarget()     // Catch: java.lang.Throwable -> L2a
        L107:
            android.os.Handler r11 = r10.workHandler     // Catch: java.lang.Throwable -> L2a
            r12 = 10
            r11.removeMessages(r12)     // Catch: java.lang.Throwable -> L2a
            android.os.Handler r11 = r10.workHandler     // Catch: java.lang.Throwable -> L2a
            android.os.Message r11 = r11.obtainMessage(r12)     // Catch: java.lang.Throwable -> L2a
            r11.sendToTarget()     // Catch: java.lang.Throwable -> L2a
            int r11 = r10.continuousPlaybackMode     // Catch: java.lang.Throwable -> L2a
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Throwable -> L2a
            r12 = 0
            r10.sendModeChangeMessage(r12, r12, r11)     // Catch: java.lang.Throwable -> L2a
        L121:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L2a
            return
        L123:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L2a
            throw r11
    }

    private void setRadioLikeStateInternal(int r3, int r4) {
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto L29
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L27
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L27
            if (r3 >= r0) goto L29
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L27
            long r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L27
            int r3 = providerId(r0)     // Catch: java.lang.Throwable -> L27
            int r0 = providerIndex(r0)     // Catch: java.lang.Throwable -> L27
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r2.providersById     // Catch: java.lang.Throwable -> L27
            java.lang.Object r3 = r1.get(r3)     // Catch: java.lang.Throwable -> L27
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3     // Catch: java.lang.Throwable -> L27
            if (r3 == 0) goto L29
            r3.setRadioLikeStateForIndex(r0, r4)     // Catch: java.lang.Throwable -> L27
            goto L29
        L27:
            r3 = move-exception
            goto L2b
        L29:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
            return
        L2b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
            throw r3
    }

    private void setRepeatModeInternal(int r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.canSetRepeatMode()     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L39
            int r0 = r2.repeatMode     // Catch: java.lang.Throwable -> L1f
            if (r3 == r0) goto L39
            r2.repeatMode = r3     // Catch: java.lang.Throwable -> L1f
            int r0 = r2.invalidationPolicy     // Catch: java.lang.Throwable -> L1f
            r0 = r0 & 8
            if (r0 == 0) goto L21
            android.os.Handler r0 = r2.eventHandler     // Catch: java.lang.Throwable -> L1f
            r1 = 18
            android.os.Message r0 = r0.obtainMessage(r1)     // Catch: java.lang.Throwable -> L1f
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r3 = move-exception
            goto L3b
        L21:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1f
            r0 = 0
            r2.sendModeChangeMessage(r0, r3, r0)     // Catch: java.lang.Throwable -> L1f
            android.os.Handler r3 = r2.workHandler     // Catch: java.lang.Throwable -> L1f
            r0 = 10
            r3.removeMessages(r0)     // Catch: java.lang.Throwable -> L1f
            android.os.Handler r3 = r2.workHandler     // Catch: java.lang.Throwable -> L1f
            android.os.Message r3 = r3.obtainMessage(r0)     // Catch: java.lang.Throwable -> L1f
            r3.sendToTarget()     // Catch: java.lang.Throwable -> L1f
        L39:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            return
        L3b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r3
    }

    private void setShuffleModeInternal(int r17, boolean r18) {
            r16 = this;
            r1 = r16
            r0 = r17
            monitor-enter(r16)
            int r2 = r1.getShuffleMode()     // Catch: java.lang.Throwable -> L2d
            boolean r3 = r1.canSetShuffleMode()     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L18d
            if (r0 == r2) goto L18d
            r1.shuffleMode = r0     // Catch: java.lang.Throwable -> L2d
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2 = r1.softQueueProvider     // Catch: java.lang.Throwable -> L2d
            r2.setShuffleMode(r0)     // Catch: java.lang.Throwable -> L2d
            int r2 = r1.currentIndex     // Catch: java.lang.Throwable -> L2d
            if (r2 < 0) goto L30
            com.apple.android.music.playback.util.LongArrayList r3 = r1.queueIds     // Catch: java.lang.Throwable -> L2d
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L2d
            if (r2 >= r3) goto L30
            com.apple.android.music.playback.util.LongArrayList r2 = r1.queueIds     // Catch: java.lang.Throwable -> L2d
            int r3 = r1.currentIndex     // Catch: java.lang.Throwable -> L2d
            long r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L2d
            goto L37
        L2d:
            r0 = move-exception
            goto L18f
        L30:
            com.apple.android.music.playback.util.LongArrayList r2 = r1.queueIds     // Catch: java.lang.Throwable -> L2d
            r2.size()     // Catch: java.lang.Throwable -> L2d
            r2 = 0
        L37:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = r1.softQueueProvider     // Catch: java.lang.Throwable -> L2d
            r5 = 0
            r6 = 1
            if (r0 != r6) goto L3f
            r0 = r6
            goto L40
        L3f:
            r0 = r5
        L40:
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r7 = r1.providersById     // Catch: java.lang.Throwable -> L2d
            r7.size()     // Catch: java.lang.Throwable -> L2d
            com.apple.android.music.playback.util.LongArrayList r7 = r1.queueIds     // Catch: java.lang.Throwable -> L2d
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L2d
            r4.getId()     // Catch: java.lang.Throwable -> L2d
            int r4 = r1.shuffleMode     // Catch: java.lang.Throwable -> L2d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L2d
            r8 = 0
            r1.sendModeChangeMessage(r4, r8, r8)     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r16)     // Catch: java.lang.Throwable -> L2d
            if (r18 != 0) goto L67
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r1.providersById
            com.apple.android.music.playback.util.LongArrayList r2 = r1.queueIds
            com.apple.android.music.playback.util.LongArrayList r3 = r1.queueIdsBeforeShuffle
            int r4 = r1.currentIndex
            r1.dumpState(r0, r2, r3, r4)
            return
        L67:
            r4 = r5
            android.util.LruCache r5 = new android.util.LruCache
            r9 = 256(0x100, float:3.59E-43)
            r5.<init>(r9)
            com.apple.android.music.playback.util.LongArrayList r9 = new com.apple.android.music.playback.util.LongArrayList
            r9.<init>(r7)
            r10 = -1
            if (r0 == 0) goto Lef
            com.apple.android.music.playback.util.LongArrayList r11 = r1.queueIds
            com.apple.android.music.playback.util.LongArrayList r11 = r11.clone()
            r1.queueIdsBeforeShuffle = r11
            android.util.Pair r11 = new android.util.Pair
            com.apple.android.music.playback.queue.QueueSectionWindow r12 = r1.queueSectionWindow
            int r12 = r12.getStartIndex()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            com.apple.android.music.playback.queue.QueueSectionWindow r13 = r1.queueSectionWindow
            int r13 = r13.getEndIndex()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r11.<init>(r12, r13)
            r1.queueSectionBeforeShuffle = r11
            com.apple.android.music.playback.queue.QueueSectionWindow r11 = new com.apple.android.music.playback.queue.QueueSectionWindow
            r11.<init>()
            r1.queueSectionWindow = r11
            r11 = r4
            r12 = r10
        La3:
            com.apple.android.music.playback.util.LongArrayList r13 = r1.queueIds
            int r13 = r13.size()
            if (r11 >= r13) goto Lcd
            com.apple.android.music.playback.util.LongArrayList r13 = r1.queueIds
            long r13 = r13.get(r11)
            int r13 = providerId(r13)
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r14 = r1.providersById
            java.lang.Object r13 = r14.get(r13)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r13 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r13
            if (r13 == 0) goto Lc7
            int r13 = r13.getContainerType()
            r14 = 6
            if (r13 != r14) goto Lc7
            goto Lcd
        Lc7:
            int r12 = r11 + 1
            r15 = r12
            r12 = r11
            r11 = r15
            goto La3
        Lcd:
            int r12 = r12 + r6
            com.apple.android.music.playback.queue.PartialShufflePlaybackQueueIndexGenerator r11 = new com.apple.android.music.playback.queue.PartialShufflePlaybackQueueIndexGenerator
            com.apple.android.music.playback.util.LongArrayList r13 = r1.queueIds
            int r13 = r13.indexOf(r2)
            r11.<init>(r13, r7, r12)
            int r7 = r11.nextIndex()
            r12 = r4
        Lde:
            if (r7 == r10) goto L124
            com.apple.android.music.playback.util.LongArrayList r13 = r1.queueIds
            long r13 = r13.get(r7)
            r9.add(r12, r13)
            int r7 = r11.nextIndex()
            int r12 = r12 + r6
            goto Lde
        Lef:
            com.apple.android.music.playback.util.LongArrayList r9 = r1.applyPreShuffleOrder(r7)
            com.apple.android.music.playback.queue.QueueSectionWindow r7 = new com.apple.android.music.playback.queue.QueueSectionWindow
            android.util.Pair<java.lang.Integer, java.lang.Integer> r11 = r1.queueSectionBeforeShuffle
            java.lang.Object r11 = r11.first
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            android.util.Pair<java.lang.Integer, java.lang.Integer> r12 = r1.queueSectionBeforeShuffle
            java.lang.Object r12 = r12.second
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r7.<init>(r11, r12)
            r1.queueSectionWindow = r7
            com.apple.android.music.playback.util.LongArrayList r7 = new com.apple.android.music.playback.util.LongArrayList
            r7.<init>()
            r1.queueIdsBeforeShuffle = r7
            android.util.Pair r7 = new android.util.Pair
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r7.<init>(r11, r10)
            r1.queueSectionBeforeShuffle = r7
        L124:
            int r7 = r1.currentIndex
            r10 = r4
        L127:
            int r11 = r9.size()
            if (r10 >= r11) goto L139
            long r11 = r9.get(r10)
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 != 0) goto L136
            r7 = r10
        L136:
            int r10 = r10 + 1
            goto L127
        L139:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != 0) goto L158
            com.apple.android.music.playback.queue.QueueSectionWindow r0 = r1.queueSectionWindow
            int r0 = r0.getStartIndex()
            int r0 = r0 - r6
            if (r7 != r0) goto L148
            r4 = r6
        L148:
            com.apple.android.music.playback.queue.QueueSectionWindow r0 = r1.queueSectionWindow
            boolean r0 = r0.contains(r7)
            if (r0 != 0) goto L15a
            if (r4 == 0) goto L153
            goto L15a
        L153:
            com.apple.android.music.playback.queue.QueueSectionWindow r0 = r1.queueSectionWindow
            r0.reset()
        L158:
            r0 = r2
            goto L160
        L15a:
            com.apple.android.music.playback.queue.QueueSectionWindow r0 = r1.queueSectionWindow
            r0.onPlayingIndexChanged(r2, r7)
            goto L158
        L160:
            android.util.Range r2 = new android.util.Range
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r3, r0)
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r4 = r1.providersById
            int r6 = r1.maxUpcomingItemsCount
            r3 = r9
            java.util.ArrayList r2 = r1.populateItems(r2, r3, r4, r5, r6)
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r1.providersById
            r4 = r3
            r6 = r5
            r3 = r7
            r5 = r0
            r1.updateUpcomingItems(r2, r3, r4, r5, r6)
            r3 = r4
            r1.allItems = r8
            r1.validateState()
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r1.providersById
            com.apple.android.music.playback.util.LongArrayList r2 = r1.queueIdsBeforeShuffle
            r1.dumpState(r0, r3, r2, r7)
            return
        L18d:
            monitor-exit(r16)     // Catch: java.lang.Throwable -> L2d
            return
        L18f:
            monitor-exit(r16)     // Catch: java.lang.Throwable -> L2d
            throw r0
    }

    private boolean shouldAppendContinuousProvider() {
            r2 = this;
            int r0 = r2.continuousPlaybackMode
            r1 = 1
            if (r0 != r1) goto L7
            r2 = 0
            return r2
        L7:
            boolean r0 = r2.canSetContinuousPlaybackMode()
            if (r0 == 0) goto Lf
            r1 = 2
            goto L10
        Lf:
            r1 = 3
        L10:
            r2.continuousPlaybackMode = r1
            return r0
    }

    private boolean shouldHandleCurrentPlaybackMove(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r7) {
            r6 = this;
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r3 = r6.providersById
            int r3 = r3.size()
            if (r1 >= r3) goto L24
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r3 = r6.providersById
            java.lang.Object r3 = r3.valueAt(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3
            if (r3 == 0) goto L1d
            int r4 = r3.getContainerType()
            r5 = 6
            if (r4 != r5) goto L1d
            goto L20
        L1d:
            if (r3 != r7) goto L23
            r2 = 1
        L20:
            int r1 = r1 + 1
            goto L3
        L23:
            return r0
        L24:
            return r2
    }

    private boolean shouldShuffle(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4, int r5) {
            r3 = this;
            boolean r0 = r4.isDynamic()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = r4.isMirroringRemoteQueue()
            if (r0 == 0) goto Lf
            return r1
        Lf:
            int r0 = r4.getGlobalShuffleMode()
            r2 = -1
            if (r0 == r2) goto L1b
            int r3 = r4.getGlobalShuffleMode()
            goto L1d
        L1b:
            int r3 = r3.shuffleMode
        L1d:
            r0 = 1
            if (r3 != r0) goto L21
            return r0
        L21:
            if (r5 == r0) goto L29
            r3 = 5
            if (r5 == r3) goto L29
            r3 = 6
            if (r5 != r3) goto L30
        L29:
            int r3 = r4.getShuffleMode()
            if (r3 != r0) goto L30
            return r0
        L30:
            return r1
    }

    private void updateAutoPlayAccountFlags(boolean r1) {
            r0 = this;
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r0.playbackStoreConfig
            r0.updateAutoPlayAccountFlags(r1)
            return
    }

    private void updateProviderItemsInternal(android.util.Pair<com.apple.android.music.playback.queue.PlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ProviderItemsUpdate> r14, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType r15) {
            r13 = this;
            monitor-enter(r13)
            java.lang.Object r0 = r14.first     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r0     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r14 = r14.second     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ProviderItemsUpdate r14 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ProviderItemsUpdate) r14     // Catch: java.lang.Throwable -> L2a
            int r1 = r13.getSizeAcrossProviders()     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.util.LongArrayList r2 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L2a
            int r3 = r1 - r2
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r4 = r13.itemCache     // Catch: java.lang.Throwable -> L2a
            r4.size()     // Catch: java.lang.Throwable -> L2a
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r4 = r13.itemCache     // Catch: java.lang.Throwable -> L2a
            r4.evictAll()     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r4 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeMove     // Catch: java.lang.Throwable -> L2a
            r5 = 0
            r6 = 1
            if (r15 != r4) goto L2d
            r13.validateState()     // Catch: java.lang.Throwable -> L2a
            r15 = r6
            goto L2e
        L2a:
            r14 = move-exception
            goto L122
        L2d:
            r15 = r5
        L2e:
            r4 = -1
            if (r14 == 0) goto L36
            int r7 = r14.getPreUpdateIndex()     // Catch: java.lang.Throwable -> L2a
            goto L37
        L36:
            r7 = r4
        L37:
            if (r14 == 0) goto L3e
            int r14 = r14.getPostUpdateIndex()     // Catch: java.lang.Throwable -> L2a
            goto L3f
        L3e:
            r14 = r4
        L3f:
            r8 = 2
            if (r3 >= 0) goto L61
            if (r14 != r4) goto L61
            if (r7 == r4) goto L61
            com.apple.android.music.playback.util.LongArrayList r15 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            int r15 = r15.size()     // Catch: java.lang.Throwable -> L2a
            if (r15 != 0) goto L50
            r15 = r4
            goto L57
        L50:
            int r15 = r13.currentIndex     // Catch: java.lang.Throwable -> L2a
            int r15 = r15 - r6
            int r15 = java.lang.Math.max(r5, r15)     // Catch: java.lang.Throwable -> L2a
        L57:
            r13.currentIndex = r15     // Catch: java.lang.Throwable -> L2a
            r15 = 0
            r13.allItems = r15     // Catch: java.lang.Throwable -> L2a
            r13.upcomingItems = r15     // Catch: java.lang.Throwable -> L2a
            r15 = r6
            r9 = r8
            goto L63
        L61:
            r9 = 8
        L63:
            com.apple.android.music.playback.util.LongArrayList r10 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            r10.ensureCapacity(r1)     // Catch: java.lang.Throwable -> L2a
            if (r7 == r4) goto Lbf
            if (r14 == r4) goto Lbf
            boolean r1 = r13.shouldHandleCurrentPlaybackMove(r0)     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto Lbf
            int r1 = r0.getId()     // Catch: java.lang.Throwable -> L2a
            r4 = r5
        L77:
            int r9 = r0.getItemCount()     // Catch: java.lang.Throwable -> L2a
            if (r5 >= r9) goto La5
            long r9 = queueId(r1, r5)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.util.LongArrayList r11 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            int r11 = r11.size()     // Catch: java.lang.Throwable -> L2a
            if (r4 >= r11) goto L9b
            com.apple.android.music.playback.util.LongArrayList r11 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            long r11 = r11.get(r4)     // Catch: java.lang.Throwable -> L2a
            int r11 = providerId(r11)     // Catch: java.lang.Throwable -> L2a
            if (r11 != r1) goto L9b
            com.apple.android.music.playback.util.LongArrayList r11 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            r11.set(r4, r9)     // Catch: java.lang.Throwable -> L2a
            goto La0
        L9b:
            com.apple.android.music.playback.util.LongArrayList r11 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            r11.add(r4, r9)     // Catch: java.lang.Throwable -> L2a
        La0:
            int r4 = r4 + 1
            int r5 = r5 + 1
            goto L77
        La5:
            if (r7 == r14) goto Lbb
            com.apple.android.music.playback.util.LongArrayList r1 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            long r4 = r1.get(r7)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.util.LongArrayList r1 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            long r9 = r1.get(r14)     // Catch: java.lang.Throwable -> L2a
            r1.set(r7, r9)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.util.LongArrayList r1 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            r1.set(r14, r4)     // Catch: java.lang.Throwable -> L2a
        Lbb:
            r13.currentIndex = r14     // Catch: java.lang.Throwable -> L2a
            r9 = 9
        Lbf:
            com.apple.android.music.playback.util.LongArrayList r14 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            int r14 = r14.size()     // Catch: java.lang.Throwable -> L2a
            int r14 = r14 - r6
        Lc6:
            if (r14 < 0) goto Lf0
            com.apple.android.music.playback.util.LongArrayList r1 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            long r4 = r1.get(r14)     // Catch: java.lang.Throwable -> L2a
            int r1 = providerId(r4)     // Catch: java.lang.Throwable -> L2a
            int r4 = providerIndex(r4)     // Catch: java.lang.Throwable -> L2a
            int r5 = r0.getId()     // Catch: java.lang.Throwable -> L2a
            if (r1 == r5) goto Ldd
            goto Led
        Ldd:
            int r1 = r0.getItemCount()     // Catch: java.lang.Throwable -> L2a
            if (r4 < r1) goto Led
            com.apple.android.music.playback.util.LongArrayList r1 = r13.queueIds     // Catch: java.lang.Throwable -> L2a
            r1.remove(r14)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.QueueSectionWindow r1 = r13.queueSectionWindow     // Catch: java.lang.Throwable -> L2a
            r1.onItemIndexRemoved(r14)     // Catch: java.lang.Throwable -> L2a
        Led:
            int r14 = r14 + (-1)
            goto Lc6
        Lf0:
            if (r15 == 0) goto L120
            int r14 = r0.getInsertionNotificationMode()     // Catch: java.lang.Throwable -> L2a
            if (r14 != r8) goto L118
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r14 = new com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder     // Catch: java.lang.Throwable -> L2a
            r14.<init>()     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r14 = r14.setInsertionType(r9)     // Catch: java.lang.Throwable -> L2a
            r15 = 3
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r14 = r14.setContainerType(r15)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r14 = r14.setItemType(r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = r2 - r6
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r14 = r14.setIndex(r2)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded$Builder r14 = r14.setNumOfItems(r3)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r14 = r14.build()     // Catch: java.lang.Throwable -> L2a
            goto L11d
        L118:
            com.apple.android.music.playback.queue.PlaybackQueueUpdate r14 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate     // Catch: java.lang.Throwable -> L2a
            r14.<init>()     // Catch: java.lang.Throwable -> L2a
        L11d:
            r13.notifyQueueItemsChanged(r14)     // Catch: java.lang.Throwable -> L2a
        L120:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L2a
            return
        L122:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L2a
            throw r14
    }

    private void updateProviderMetadata(int r2, int r3, java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r4) {
            r1 = this;
            monitor-enter(r1)
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r1.providersById     // Catch: java.lang.Throwable -> L10
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L10
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r2     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto Lf
            r2.updatePlaybackMetadataForIndex(r3, r4)
        Lf:
            return
        L10:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    private void updateSoftQueueProviderAfterRemove(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5) {
            r4 = this;
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r4.softQueueProvider
            int r0 = r0.getId()
            int r5 = r5.getId()
            if (r0 == r5) goto Ld
            return
        Ld:
            int r5 = r4.currentIndex
            long r0 = r4.queueIdForNextProviderAfterIndex(r5)
            r2 = -1
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L2d
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = r4.softQueueProvider
            r5.getId()
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r5 = r4.providersById
            int r0 = providerId(r0)
            java.lang.Object r5 = r5.get(r0)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r5
            r4.softQueueProvider = r5
            return
        L2d:
            int r5 = r4.currentIndex
            long r0 = r4.queueIdForPreviousProviderAfterIndex(r5)
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L4b
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = r4.softQueueProvider
            r5.getId()
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r5 = r4.providersById
            int r0 = providerId(r0)
            java.lang.Object r5 = r5.get(r0)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r5
            r4.softQueueProvider = r5
            return
        L4b:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = r4.softQueueProvider
            r5.getId()
            r5 = 0
            r4.softQueueProvider = r5
            return
    }

    private void updateUpcomingItems(java.util.ArrayList<com.apple.android.music.playback.model.PlayerQueueItem> r1, int r2, com.apple.android.music.playback.util.LongArrayList r3, android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r4, android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r5) {
            r0 = this;
            monitor-enter(r0)
            r1.size()     // Catch: java.lang.Throwable -> L54
            r0.upcomingItems = r1     // Catch: java.lang.Throwable -> L54
            r0.currentIndex = r2     // Catch: java.lang.Throwable -> L54
            r0.queueIds = r3     // Catch: java.lang.Throwable -> L54
            r0.providersById = r4     // Catch: java.lang.Throwable -> L54
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r1 = r0.itemCache     // Catch: java.lang.Throwable -> L54
            r1.evictAll()     // Catch: java.lang.Throwable -> L54
            r0.itemCache = r5     // Catch: java.lang.Throwable -> L54
            android.os.Handler r1 = r0.eventHandler     // Catch: java.lang.Throwable -> L54
            r2 = 18
            android.os.Message r1 = r1.obtainMessage(r2)     // Catch: java.lang.Throwable -> L54
            r1.sendToTarget()     // Catch: java.lang.Throwable -> L54
            com.apple.android.music.playback.queue.PlaybackQueueUpdate r1 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate     // Catch: java.lang.Throwable -> L54
            r1.<init>()     // Catch: java.lang.Throwable -> L54
            r2 = 1
            r1.setShuffleModeChanged(r2)     // Catch: java.lang.Throwable -> L54
            android.os.Handler r2 = r0.eventHandler     // Catch: java.lang.Throwable -> L54
            r3 = 14
            android.os.Message r1 = r2.obtainMessage(r3, r1)     // Catch: java.lang.Throwable -> L54
            r1.sendToTarget()     // Catch: java.lang.Throwable -> L54
            android.os.Handler r1 = r0.workHandler     // Catch: java.lang.Throwable -> L54
            r2 = 11
            r1.removeMessages(r2)     // Catch: java.lang.Throwable -> L54
            android.os.Handler r1 = r0.workHandler     // Catch: java.lang.Throwable -> L54
            android.os.Message r1 = r1.obtainMessage(r2)     // Catch: java.lang.Throwable -> L54
            r1.sendToTarget()     // Catch: java.lang.Throwable -> L54
            android.os.Handler r1 = r0.workHandler     // Catch: java.lang.Throwable -> L54
            r2 = 10
            r1.removeMessages(r2)     // Catch: java.lang.Throwable -> L54
            android.os.Handler r1 = r0.workHandler     // Catch: java.lang.Throwable -> L54
            android.os.Message r1 = r1.obtainMessage(r2)     // Catch: java.lang.Throwable -> L54
            r1.sendToTarget()     // Catch: java.lang.Throwable -> L54
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            return
        L54:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r1
    }

    private boolean validateQueueIdsArray(int r5, com.apple.android.music.playback.util.LongArrayList r6, android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r7) {
            r4 = this;
            r4 = 0
            r0 = r5
            r5 = r4
        L3:
            if (r4 >= r0) goto L21
            long r1 = r6.get(r4)
            int r3 = providerId(r1)
            java.lang.Object r3 = r7.get(r3)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3
            if (r3 != 0) goto L1e
            java.lang.Long.toHexString(r1)
            r6.remove(r4)
            int r0 = r0 + (-1)
            r5 = 1
        L1e:
            int r4 = r4 + 1
            goto L3
        L21:
            return r5
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void addItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4, int r5) {
            r3 = this;
            r3.lastInsertionType = r5
            java.util.concurrent.atomic.AtomicInteger r0 = r3.providerIdGenerator
            int r0 = r0.get()
            if (r0 >= 0) goto L15
            android.os.Handler r0 = r3.workHandler
            r1 = 23
            android.os.Message r0 = r0.obtainMessage(r1)
            r0.sendToTarget()
        L15:
            android.os.Handler r0 = r3.workHandler
            r1 = 24
            r2 = 0
            android.os.Message r4 = r0.obtainMessage(r1, r5, r2, r4)
            r4.sendToTarget()
            boolean r4 = r3.accountFlagsRefreshed
            if (r4 != 0) goto L28
            r3.refreshAccountFlags()
        L28:
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void addListener(com.apple.android.music.playback.queue.PlaybackQueueManager.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canAddItems(int r3) {
            r2 = this;
            r0 = 1
            if (r3 == r0) goto L23
            r1 = 5
            if (r3 == r1) goto L23
            r1 = 6
            if (r3 != r1) goto La
            goto L23
        La:
            r1 = 10
            if (r3 != r1) goto L16
            com.apple.android.music.playback.queue.QueueSectionWindow r2 = r2.queueSectionWindow
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ r0
            return r2
        L16:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2 = r2.softQueueProvider
            if (r2 != 0) goto L1b
            return r0
        L1b:
            boolean r2 = r2.canAddToPlaybackQueue(r3)
            if (r2 != 0) goto L23
            r2 = 0
            return r2
        L23:
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canEdit() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.softQueueProvider
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            boolean r0 = r0.isEditable()
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canSetContinuousPlaybackMode() {
            r6 = this;
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r6.softQueueProvider
            r1 = 0
            if (r0 != 0) goto L6
            goto L4e
        L6:
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2 = r6.softQueueProvider
            r3 = 1
            if (r2 == 0) goto Lf
            r2 = r3
            goto L10
        Lf:
            r2 = r1
        L10:
            r0.<init>(r2)
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r2 = r6.providersById
            androidx.fragment.app.r r4 = new androidx.fragment.app.r
            r5 = 1
            r4.<init>(r0, r5)
            r6.enumSparseArray(r2, r4)
            r2 = r1
            r4 = r2
        L20:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = r6.softQueueProvider
            int r5 = r5.getItemCount()
            if (r2 >= r5) goto L45
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = r6.softQueueProvider
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.getItemAtIndex(r2)
            if (r4 == 0) goto L35
            int r4 = r4.getType()
            goto L36
        L35:
            r4 = r1
        L36:
            if (r4 == r3) goto L3e
            r5 = 5
            if (r4 != r5) goto L3c
            goto L3e
        L3c:
            r4 = r1
            goto L3f
        L3e:
            r4 = r3
        L3f:
            if (r4 == 0) goto L42
            goto L45
        L42:
            int r2 = r2 + 1
            goto L20
        L45:
            boolean r6 = r0.get()
            if (r6 == 0) goto L4e
            if (r4 == 0) goto L4e
            return r3
        L4e:
            return r1
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canSetRadioLikeStateForIndex(int r3) {
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto L2b
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L29
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L29
            if (r3 >= r0) goto L2b
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L29
            long r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L29
            int r3 = providerId(r0)     // Catch: java.lang.Throwable -> L29
            int r0 = providerIndex(r0)     // Catch: java.lang.Throwable -> L29
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r2.providersById     // Catch: java.lang.Throwable -> L29
            java.lang.Object r3 = r1.get(r3)     // Catch: java.lang.Throwable -> L29
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3     // Catch: java.lang.Throwable -> L29
            if (r3 == 0) goto L2b
            boolean r3 = r3.canSetRadioLikeStateForIndex(r0)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            return r3
        L29:
            r3 = move-exception
            goto L2e
        L2b:
            r3 = 0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            return r3
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            throw r3
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canSetRepeatMode() {
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r3.softQueueProvider
            if (r1 == 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            r0.<init>(r1)
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r3.providersById
            com.apple.android.music.playback.queue.g r2 = new com.apple.android.music.playback.queue.g
            r2.<init>(r0)
            r3.enumSparseArray(r1, r2)
            boolean r3 = r0.get()
            return r3
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canSetShuffleMode() {
            r4 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r4.softQueueProvider
            if (r1 == 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            r0.<init>(r1)
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r4.providersById
            com.apple.android.music.common.activity.h r2 = new com.apple.android.music.common.activity.h
            r3 = 1
            r2.<init>(r0, r3)
            r4.enumSparseArray(r1, r2)
            boolean r4 = r0.get()
            return r4
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int clampItemIndex(int r3) {
            r2 = this;
            monitor-enter(r2)
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L12
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L12
            if (r3 >= 0) goto L18
            int r1 = r2.getRepeatMode()     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L14
            r3 = 0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            goto L29
        L14:
            int r3 = r3 + r0
            int r3 = r3 % r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L18:
            if (r3 < r0) goto L27
            int r1 = r2.getRepeatMode()     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L24
            int r0 = r0 + (-1)
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r0
        L24:
            int r3 = r3 % r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L27:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L29:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void clearQueueSection() {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.playback.queue.QueueSectionWindow r0 = r4.queueSectionWindow     // Catch: java.lang.Throwable -> Lb
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r0 = move-exception
            goto L4e
        Ld:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb
            r0.<init>()     // Catch: java.lang.Throwable -> Lb
            com.apple.android.music.playback.queue.QueueSectionWindow r1 = r4.queueSectionWindow     // Catch: java.lang.Throwable -> Lb
            int r1 = r1.getStartIndex()     // Catch: java.lang.Throwable -> Lb
        L18:
            com.apple.android.music.playback.queue.QueueSectionWindow r2 = r4.queueSectionWindow     // Catch: java.lang.Throwable -> Lb
            int r2 = r2.getEndIndex()     // Catch: java.lang.Throwable -> Lb
            if (r1 > r2) goto L30
            com.apple.android.music.playback.util.LongArrayList r2 = r4.queueIds     // Catch: java.lang.Throwable -> Lb
            long r2 = r2.get(r1)     // Catch: java.lang.Throwable -> Lb
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> Lb
            r0.add(r2)     // Catch: java.lang.Throwable -> Lb
            int r1 = r1 + 1
            goto L18
        L30:
            r1 = 0
        L31:
            int r2 = r0.size()     // Catch: java.lang.Throwable -> Lb
            if (r1 >= r2) goto L47
            java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> Lb
            java.lang.Long r2 = (java.lang.Long) r2     // Catch: java.lang.Throwable -> Lb
            long r2 = r2.longValue()     // Catch: java.lang.Throwable -> Lb
            r4.removeItemInternal(r2)     // Catch: java.lang.Throwable -> Lb
            int r1 = r1 + 1
            goto L31
        L47:
            com.apple.android.music.playback.queue.QueueSectionWindow r0 = r4.queueSectionWindow     // Catch: java.lang.Throwable -> Lb
            r0.reset()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb
            return
        L4e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getAllItems() {
            r1 = this;
            monitor-enter(r1)
            java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r0 = r1.allItems     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto Lb
            r1.populateAllItems()     // Catch: java.lang.Throwable -> L9
            goto Lb
        L9:
            r0 = move-exception
            goto Lf
        Lb:
            java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r0 = r1.allItems     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            return r0
        Lf:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public java.lang.String getContainerArtworkToken() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.softQueueProvider
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getContainerArtworkToken()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public java.lang.String getContainerCloudLibraryUniversalId(int r4) {
            r3 = this;
            monitor-enter(r3)
            r0 = 0
            if (r4 < 0) goto L2b
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L27
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L27
            if (r4 < r1) goto Ld
            goto L2b
        Ld:
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L27
            long r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L27
            int r4 = providerId(r1)     // Catch: java.lang.Throwable -> L27
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r3.providersById     // Catch: java.lang.Throwable -> L27
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> L27
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r4     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L29
            java.lang.String r4 = r4.getContainerCloudLibraryUniversalId()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r4
        L27:
            r4 = move-exception
            goto L2d
        L29:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r0
        L2b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r0
        L2d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r4
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public java.lang.String getContainerHashIdAtIndex(int r4) {
            r3 = this;
            monitor-enter(r3)
            r0 = 0
            if (r4 < 0) goto L2b
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L27
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L27
            if (r4 < r1) goto Ld
            goto L2b
        Ld:
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L27
            long r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L27
            int r4 = providerId(r1)     // Catch: java.lang.Throwable -> L27
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r3.providersById     // Catch: java.lang.Throwable -> L27
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> L27
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r4     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L29
            java.lang.String r4 = r4.getContainerHashId()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r4
        L27:
            r4 = move-exception
            goto L2d
        L29:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r0
        L2b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r0
        L2d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r4
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getContainerIndexAtIndex(int r3) {
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto L1a
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L18
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L18
            if (r3 < r0) goto Lc
            goto L1a
        Lc:
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L18
            long r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L18
            int r3 = providerIndex(r0)     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            return r3
        L18:
            r3 = move-exception
            goto L1d
        L1a:
            r3 = -1
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            return r3
        L1d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r3
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public long getContainerPersistentIdAtIndex(int r5) {
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            if (r5 < 0) goto L2c
            com.apple.android.music.playback.util.LongArrayList r2 = r4.queueIds     // Catch: java.lang.Throwable -> L28
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L28
            if (r5 < r2) goto Le
            goto L2c
        Le:
            com.apple.android.music.playback.util.LongArrayList r2 = r4.queueIds     // Catch: java.lang.Throwable -> L28
            long r2 = r2.get(r5)     // Catch: java.lang.Throwable -> L28
            int r5 = providerId(r2)     // Catch: java.lang.Throwable -> L28
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r2 = r4.providersById     // Catch: java.lang.Throwable -> L28
            java.lang.Object r5 = r2.get(r5)     // Catch: java.lang.Throwable -> L28
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r5     // Catch: java.lang.Throwable -> L28
            if (r5 == 0) goto L2a
            long r0 = r5.getContainerPersistentId()     // Catch: java.lang.Throwable -> L28
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L28
            return r0
        L28:
            r5 = move-exception
            goto L2e
        L2a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L28
            return r0
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L28
            return r0
        L2e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L28
            throw r5
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public java.lang.String getContainerStoreIdAtIndex(int r4) {
            r3 = this;
            monitor-enter(r3)
            r0 = 0
            if (r4 < 0) goto L2b
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L27
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L27
            if (r4 < r1) goto Ld
            goto L2b
        Ld:
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L27
            long r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L27
            int r4 = providerId(r1)     // Catch: java.lang.Throwable -> L27
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r3.providersById     // Catch: java.lang.Throwable -> L27
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> L27
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r4     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L29
            java.lang.String r4 = r4.getContainerStoreId()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r4
        L27:
            r4 = move-exception
            goto L2d
        L29:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r0
        L2b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r0
        L2d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r4
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getContainerTypeAtIndex(int r4) {
            r3 = this;
            monitor-enter(r3)
            r0 = 0
            if (r4 < 0) goto L2b
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L27
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L27
            if (r4 < r1) goto Ld
            goto L2b
        Ld:
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L27
            long r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L27
            int r4 = providerId(r1)     // Catch: java.lang.Throwable -> L27
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r3.providersById     // Catch: java.lang.Throwable -> L27
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> L27
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r4     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L29
            int r4 = r4.getContainerType()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r4
        L27:
            r4 = move-exception
            goto L2d
        L29:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r0
        L2b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            return r0
        L2d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r4
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getContinuousPlaybackMode() {
            r0 = this;
            int r0 = r0.continuousPlaybackMode
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getCurrentIndex() {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.currentIndex     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public java.lang.String getFeatureNameAtIndex(int r4) {
            r3 = this;
            monitor-enter(r3)
            r0 = 0
            if (r4 < 0) goto L2a
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L26
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L26
            if (r4 < r1) goto Ld
            goto L2a
        Ld:
            com.apple.android.music.playback.util.LongArrayList r1 = r3.queueIds     // Catch: java.lang.Throwable -> L26
            long r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L26
            int r4 = providerId(r1)     // Catch: java.lang.Throwable -> L26
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r3.providersById     // Catch: java.lang.Throwable -> L26
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> L26
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r4     // Catch: java.lang.Throwable -> L26
            if (r4 == 0) goto L28
            java.lang.String r0 = r4.getFeatureName()     // Catch: java.lang.Throwable -> L26
            goto L28
        L26:
            r4 = move-exception
            goto L2c
        L28:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L26
            return r0
        L2a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L26
            return r0
        L2c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L26
            throw r4
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public long getIdAtIndex(int r3) {
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto L16
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L14
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L14
            if (r3 < r0) goto Lc
            goto L16
        Lc:
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L14
            long r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r3 = move-exception
            goto L1a
        L16:
            r0 = -1
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            return r0
        L1a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r3
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public com.apple.android.music.playback.model.PlayerQueueItem getItemAtIndex(int r4) {
            r3 = this;
            monitor-enter(r3)
            com.apple.android.music.playback.util.LongArrayList r0 = r3.queueIds     // Catch: java.lang.Throwable -> Ld
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r3.providersById     // Catch: java.lang.Throwable -> Ld
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r2 = r3.itemCache     // Catch: java.lang.Throwable -> Ld
            com.apple.android.music.playback.model.PlayerQueueItem r4 = r3.getItemAtIndex(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld
            return r4
        Ld:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld
            throw r4
    }

    public com.apple.android.music.playback.model.PlayerQueueItem getItemAtIndex(int r4, com.apple.android.music.playback.util.LongArrayList r5, android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r6, android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r7) {
            r3 = this;
            r0 = 0
            if (r4 < 0) goto L46
            int r1 = r5.size()
            if (r4 < r1) goto La
            goto L46
        La:
            long r1 = r5.get(r4)
            java.lang.Long r5 = java.lang.Long.valueOf(r1)
            java.lang.Object r5 = r7.get(r5)
            com.apple.android.music.playback.model.PlayerQueueItem r5 = (com.apple.android.music.playback.model.PlayerQueueItem) r5
            if (r5 == 0) goto L1b
            return r5
        L1b:
            int r5 = providerId(r1)
            java.lang.Object r5 = r6.get(r5)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r5
            if (r5 != 0) goto L28
            return r0
        L28:
            int r6 = providerIndex(r1)
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r5.getItemAtIndex(r6)
            if (r5 != 0) goto L33
            return r0
        L33:
            com.apple.android.music.playback.queue.QueueSectionWindow r3 = r3.queueSectionWindow
            boolean r3 = r3.contains(r4)
            com.apple.android.music.playback.queue.PlaybackQueueItem r4 = new com.apple.android.music.playback.queue.PlaybackQueueItem
            r4.<init>(r5, r1, r3)
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            r7.put(r3, r4)
            return r4
        L46:
            r5.size()
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getItemCount() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.util.LongArrayList r0 = r1.queueIds     // Catch: java.lang.Throwable -> L9
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            return r0
        L9:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public android.database.sqlite.SQLiteDatabase getItemProviderWritableDatabase() throws android.database.sqlite.SQLiteException {
            r0 = this;
            com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper r0 = r0.databaseHelper
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getLastInsertionType() {
            r0 = this;
            int r0 = r0.lastInsertionType
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public java.lang.String getPAFLastAutoPlaySeededId() {
            r0 = this;
            java.lang.String r0 = r0.lastAutoPlaySeededId
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean getQueueHasMultipleContainers() {
            r4 = this;
            monitor-enter(r4)
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger     // Catch: java.lang.Throwable -> L1c
            r0.<init>()     // Catch: java.lang.Throwable -> L1c
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r4.providersById     // Catch: java.lang.Throwable -> L1c
            androidx.fragment.app.q r2 = new androidx.fragment.app.q     // Catch: java.lang.Throwable -> L1c
            r3 = 1
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> L1c
            r4.enumSparseArray(r1, r2)     // Catch: java.lang.Throwable -> L1c
            int r0 = r0.get()     // Catch: java.lang.Throwable -> L1c
            r1 = 1
            if (r0 <= r1) goto L19
            goto L1a
        L19:
            r1 = 0
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c
            return r1
        L1c:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c
            throw r0
    }

    public com.apple.android.music.playback.queue.QueueSectionWindow getQueueSectionWindow() {
            r0 = this;
            com.apple.android.music.playback.queue.QueueSectionWindow r0 = r0.queueSectionWindow
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public java.util.UUID getQueueUUID() {
            r0 = this;
            java.util.UUID r0 = r0.queueUUID
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getRepeatMode() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r1.softQueueProvider     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            boolean r0 = r0.isDynamic()     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            r0 = 0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            return r0
        Le:
            r0 = move-exception
            goto L14
        L10:
            int r0 = r1.repeatMode     // Catch: java.lang.Throwable -> Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            return r0
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getRepeatableItemCount() {
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.canSetRepeatMode()     // Catch: java.lang.Throwable -> La
            r1 = 0
            if (r0 != 0) goto Lc
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La
            return r1
        La:
            r0 = move-exception
            goto L64
        Lc:
            int r0 = r5.continuousPlaybackMode     // Catch: java.lang.Throwable -> La
            r2 = 2
            if (r0 == r2) goto L17
            int r0 = r5.getItemCount()     // Catch: java.lang.Throwable -> La
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La
            return r0
        L17:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r5.softQueueProvider     // Catch: java.lang.Throwable -> La
            r2 = 6
            if (r0 == 0) goto L2a
            int r0 = r0.getContainerType()     // Catch: java.lang.Throwable -> La
            if (r0 != r2) goto L2a
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r5.softQueueProvider     // Catch: java.lang.Throwable -> La
            int r0 = r0.getStartItemIndex()     // Catch: java.lang.Throwable -> La
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La
            return r0
        L2a:
            com.apple.android.music.playback.util.LongArrayList r0 = r5.queueIds     // Catch: java.lang.Throwable -> La
            int r0 = r0.size()     // Catch: java.lang.Throwable -> La
            int r0 = r0 + (-1)
        L32:
            if (r0 < 0) goto L5b
            com.apple.android.music.playback.util.LongArrayList r3 = r5.queueIds     // Catch: java.lang.Throwable -> La
            long r3 = r3.get(r0)     // Catch: java.lang.Throwable -> La
            int r3 = providerId(r3)     // Catch: java.lang.Throwable -> La
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r4 = r5.providersById     // Catch: java.lang.Throwable -> La
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.Throwable -> La
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3     // Catch: java.lang.Throwable -> La
            if (r3 == 0) goto L58
            int r3 = r3.getContainerType()     // Catch: java.lang.Throwable -> La
            if (r3 == r2) goto L58
            com.apple.android.music.playback.util.LongArrayList r1 = r5.queueIds     // Catch: java.lang.Throwable -> La
            int r1 = r1.size()     // Catch: java.lang.Throwable -> La
            int r1 = r1 + (-1)
            int r1 = r1 - r0
            goto L5b
        L58:
            int r0 = r0 + (-1)
            goto L32
        L5b:
            com.apple.android.music.playback.util.LongArrayList r0 = r5.queueIds     // Catch: java.lang.Throwable -> La
            int r0 = r0.size()     // Catch: java.lang.Throwable -> La
            int r0 = r0 - r1
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La
            return r0
        L64:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getShuffleMode() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r1.softQueueProvider     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            boolean r0 = r0.isDynamic()     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            r0 = 0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            return r0
        Le:
            r0 = move-exception
            goto L2a
        L10:
            boolean r0 = r1.isCurrentIndexInSoftQueue()     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L26
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r1.softQueueProvider     // Catch: java.lang.Throwable -> Le
            int r0 = r0.getShuffleMode()     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L26
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r1.softQueueProvider     // Catch: java.lang.Throwable -> Le
            int r0 = r0.getShuffleMode()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            return r0
        L26:
            int r0 = r1.shuffleMode     // Catch: java.lang.Throwable -> Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            return r0
        L2a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public java.lang.String getSourceContainerTitle() {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = r1.sourceContainerTitle     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getStartIndex() {
            r2 = this;
            monitor-enter(r2)
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> Le
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Le
            r1 = 0
            int r0 = r2.adjustStartIndex(r1, r0)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            return r0
        Le:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getUpcomingItems() {
            r1 = this;
            monitor-enter(r1)
            java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r0 = r1.upcomingItems     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto Lb
            r1.populateUpcomingItems()     // Catch: java.lang.Throwable -> L9
            goto Lb
        L9:
            r0 = move-exception
            goto Lf
        Lb:
            java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r0 = r1.upcomingItems     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            return r0
        Lf:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r0
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r10) {
            r9 = this;
            int r0 = r10.what
            r1 = 0
            r2 = 1
            switch(r0) {
                case 1: goto L1ce;
                case 2: goto L1c5;
                case 3: goto L1a8;
                case 4: goto L1a2;
                case 5: goto L196;
                case 6: goto L18e;
                case 7: goto L17e;
                case 8: goto L17a;
                case 9: goto L176;
                case 10: goto L172;
                case 11: goto L16e;
                case 12: goto L162;
                case 13: goto L149;
                case 14: goto L12e;
                case 15: goto L113;
                case 16: goto Lfa;
                case 17: goto Le1;
                case 18: goto Lca;
                case 19: goto Laf;
                case 20: goto L8c;
                case 21: goto L71;
                case 22: goto L56;
                case 23: goto L4b;
                case 24: goto L41;
                case 25: goto L39;
                case 26: goto L2f;
                case 27: goto L14;
                case 28: goto L10;
                case 29: goto L8;
                default: goto L7;
            }
        L7:
            return r1
        L8:
            java.lang.Object r10 = r10.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r10 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r10
            r9.handleDynamicProviderItemsUpdated(r10)
            return r2
        L10:
            r9.handleAudioQualityChanged()
            return r2
        L14:
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r9.listeners
            java.util.Iterator r0 = r0.iterator()
        L1a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r1 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r1
            java.lang.Object r3 = r10.obj
            com.apple.android.music.playback.queue.PlaybackModeContainer r3 = (com.apple.android.music.playback.queue.PlaybackModeContainer) r3
            r1.onPlaybackModeChange(r9, r3)
            goto L1a
        L2e:
            return r2
        L2f:
            int r10 = r10.arg1
            if (r10 != 0) goto L34
            goto L35
        L34:
            r1 = r2
        L35:
            r9.setContinuousPlaybackInternal(r1)
            return r2
        L39:
            java.lang.Object r10 = r10.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r10 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r10
            r9.removeProviderInternal(r10)
            return r2
        L41:
            java.lang.Object r0 = r10.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r0
            int r10 = r10.arg1
            r9.prepareProvider(r0, r10)
            return r2
        L4b:
            com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper r10 = r9.databaseHelper
            r10.deleteProviderData()
            java.util.concurrent.atomic.AtomicInteger r9 = r9.providerIdGenerator
            r9.set(r1)
            return r2
        L56:
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r9.listeners
            java.util.Iterator r0 = r0.iterator()
        L5c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L70
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r1 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r1
            java.lang.Object r3 = r10.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext) r3
            r1.onReadyToAddContinuousProvider(r9, r3)
            goto L5c
        L70:
            return r2
        L71:
            java.lang.Object r10 = r10.obj
            java.lang.Exception r10 = (java.lang.Exception) r10
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r9.listeners
            java.util.Iterator r0 = r0.iterator()
        L7b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8b
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r1 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r1
            r1.onPlaybackQueueError(r9, r10)
            goto L7b
        L8b:
            return r2
        L8c:
            java.lang.Object r10 = r10.obj
            android.util.Pair r10 = (android.util.Pair) r10
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r9.listeners
            java.util.Iterator r0 = r0.iterator()
        L96:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lae
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r1 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r1
            java.lang.Object r3 = r10.first
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3
            java.lang.Object r4 = r10.second
            java.lang.Exception r4 = (java.lang.Exception) r4
            r1.onPlaybackQueueItemProviderError(r9, r3, r4)
            goto L96
        Lae:
            return r2
        Laf:
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r9.listeners
            java.util.Iterator r0 = r0.iterator()
        Lb5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc9
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r1 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r1
            java.lang.Object r3 = r10.obj
            com.apple.android.music.playback.model.PlayerQueueItem r3 = (com.apple.android.music.playback.model.PlayerQueueItem) r3
            r1.onPlaybackQueueItemMetadataChanged(r9, r3)
            goto Lb5
        Lc9:
            return r2
        Lca:
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r10 = r9.listeners
            java.util.Iterator r10 = r10.iterator()
        Ld0:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Le0
            java.lang.Object r0 = r10.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r0 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r0
            r0.onPlaybackQueueTimelineInvalidated(r9)
            goto Ld0
        Le0:
            return r2
        Le1:
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r9.listeners
            java.util.Iterator r0 = r0.iterator()
        Le7:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lf9
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r1 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r1
            int r3 = r10.arg1
            r1.onPlaybackShuffleModeChanged(r9, r3)
            goto Le7
        Lf9:
            return r2
        Lfa:
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r9.listeners
            java.util.Iterator r0 = r0.iterator()
        L100:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L112
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r1 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r1
            int r3 = r10.arg1
            r1.onPlaybackRepeatModeChanged(r9, r3)
            goto L100
        L112:
            return r2
        L113:
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r9.listeners
            java.util.Iterator r0 = r0.iterator()
        L119:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L12d
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r1 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r1
            java.lang.Object r3 = r10.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemsAdded) r3
            r1.onPlaybackQueueItemsAdded(r9, r3)
            goto L119
        L12d:
            return r2
        L12e:
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r9.listeners
            java.util.Iterator r0 = r0.iterator()
        L134:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L148
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r1 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r1
            java.lang.Object r3 = r10.obj
            com.apple.android.music.playback.queue.PlaybackQueueUpdate r3 = (com.apple.android.music.playback.queue.PlaybackQueueUpdate) r3
            r1.onPlaybackQueueUpdated(r9, r3)
            goto L134
        L148:
            return r2
        L149:
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r9.listeners
            java.util.Iterator r0 = r0.iterator()
        L14f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L161
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.PlaybackQueueManager$Listener r1 = (com.apple.android.music.playback.queue.PlaybackQueueManager.Listener) r1
            int r3 = r10.arg1
            r1.onPlaybackQueueChanged(r9, r3)
            goto L14f
        L161:
            return r2
        L162:
            int r0 = r10.arg1
            int r1 = r10.arg2
            java.lang.Object r10 = r10.obj
            java.util.List r10 = (java.util.List) r10
            r9.updateProviderMetadata(r0, r1, r10)
            return r2
        L16e:
            r9.saveItemsInternal()
            return r2
        L172:
            r9.savePropertiesInternal()
            return r2
        L176:
            r9.loadStateInternal()
            return r2
        L17a:
            r9.handleContentRestrictionsChanged()
            return r2
        L17e:
            java.lang.Object r0 = r10.obj
            android.util.Pair r0 = (android.util.Pair) r0
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType[] r1 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.values()
            int r10 = r10.arg1
            r10 = r1[r10]
            r9.updateProviderItemsInternal(r0, r10)
            return r2
        L18e:
            int r0 = r10.arg1
            int r10 = r10.arg2
            r9.setRadioLikeStateInternal(r0, r10)
            return r2
        L196:
            int r0 = r10.arg1
            int r10 = r10.arg2
            if (r10 != 0) goto L19d
            goto L19e
        L19d:
            r1 = r2
        L19e:
            r9.setShuffleModeInternal(r0, r1)
            return r2
        L1a2:
            int r10 = r10.arg1
            r9.setRepeatModeInternal(r10)
            return r2
        L1a8:
            java.lang.Object r0 = r10.obj
            android.util.Pair r0 = (android.util.Pair) r0
            long r4 = com.apple.android.music.playback.util.HandlerUtil.unpackLongFromMessageArgs(r10)
            java.lang.Object r10 = r0.first
            java.lang.Long r10 = (java.lang.Long) r10
            long r6 = r10.longValue()
            java.lang.Object r10 = r0.second
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r8 = r10.intValue()
            r3 = r9
            r3.moveItemInternal(r4, r6, r8)
            return r2
        L1c5:
            r3 = r9
            long r9 = com.apple.android.music.playback.util.HandlerUtil.unpackLongFromMessageArgs(r10)
            r3.removeItemInternal(r9)
            return r2
        L1ce:
            r3 = r9
            java.lang.Object r9 = r10.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r9 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r9
            int r10 = r10.arg1
            r3.addItemsInternal(r9, r10)
            return r2
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int indexOfId(long r2) {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.util.LongArrayList r0 = r1.queueIds     // Catch: java.lang.Throwable -> L9
            int r2 = r0.indexOf(r2)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            return r2
        L9:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r2
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean isItemAtIndexPlayable(int r2) {
            r1 = this;
            monitor-enter(r1)
            if (r2 < 0) goto L19
            com.apple.android.music.playback.util.LongArrayList r0 = r1.queueIds     // Catch: java.lang.Throwable -> L17
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L17
            if (r2 >= r0) goto L19
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r1.getItemAtIndex(r2)     // Catch: java.lang.Throwable -> L17
            boolean r2 = r1.isPlayableItem(r2)     // Catch: java.lang.Throwable -> L17
            if (r2 == 0) goto L19
            r2 = 1
            goto L1a
        L17:
            r2 = move-exception
            goto L1c
        L19:
            r2 = 0
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            return r2
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r2
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void moveItemWithId(long r2, long r4, int r6) {
            r1 = this;
            android.os.Handler r1 = r1.workHandler
            r0 = 3
            android.os.Message r1 = r1.obtainMessage(r0)
            com.apple.android.music.playback.util.HandlerUtil.packLongIntoMessageArgs(r1, r2)
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            android.util.Pair r2 = android.util.Pair.create(r2, r3)
            r1.obj = r2
            r1.sendToTarget()
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public java.lang.Thread newThread(java.lang.Runnable r2) {
            r1 = this;
            java.lang.Thread r1 = new java.lang.Thread
            java.lang.String r0 = "PlaybackQueueManager:Executor"
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int nextItemIndexForIndex(int r2) {
            r1 = this;
            int r0 = r1.getRepeatMode()
            int r1 = r1.nextItemIndexForIndexWithRepeatMode(r2, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int nextPlaybackIndexForIndex(int r3) {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.getRepeatMode()     // Catch: java.lang.Throwable -> La
            r1 = 1
            if (r0 != r1) goto Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            return r3
        La:
            r3 = move-exception
            goto L12
        Lc:
            int r3 = r2.nextItemIndexForIndex(r3)     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            return r3
        L12:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r3
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext.Listener
    public void onAudioQualityChanged() {
            r1 = this;
            android.os.Handler r1 = r1.workHandler
            r0 = 28
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext.Listener
    public void onContentRestrictionsChanged() {
            r1 = this;
            android.os.Handler r1 = r1.workHandler
            r0 = 8
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataHandler.Listener
    public void onPlaybackMetadataUpdated(java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r5) {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.playback.util.LongArrayList r0 = r4.queueIds     // Catch: java.lang.Throwable -> L1e
            int r1 = r4.currentIndex     // Catch: java.lang.Throwable -> L1e
            long r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L1e
            int r2 = providerId(r0)     // Catch: java.lang.Throwable -> L1e
            int r0 = providerIndex(r0)     // Catch: java.lang.Throwable -> L1e
            android.os.Handler r1 = r4.workHandler     // Catch: java.lang.Throwable -> L1e
            r3 = 12
            android.os.Message r5 = r1.obtainMessage(r3, r2, r0, r5)     // Catch: java.lang.Throwable -> L1e
            r5.sendToTarget()     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
            return
        L1e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
            throw r5
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener
    public void onProviderError(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5, java.io.IOException r6) {
            r4 = this;
            java.lang.String r0 = "onProviderError() id: %d %s"
            int r1 = r5.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r5}
            java.lang.String.format(r0, r1)
            monitor-enter(r4)
            android.util.SparseArray<android.util.Pair<com.apple.android.music.playback.queue.PlaybackQueueItemProvider, java.lang.Integer>> r0 = r4.pendingProviders     // Catch: java.lang.Throwable -> L57
            int r1 = r5.getId()     // Catch: java.lang.Throwable -> L57
            r0.remove(r1)     // Catch: java.lang.Throwable -> L57
            java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r4.providersToRestore     // Catch: java.lang.Throwable -> L57
            boolean r0 = r0.contains(r5)     // Catch: java.lang.Throwable -> L57
            r1 = 1
            if (r0 == 0) goto L59
            java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r4.providersToRestore     // Catch: java.lang.Throwable -> L57
            r0.remove(r5)     // Catch: java.lang.Throwable -> L57
            r5.getId()     // Catch: java.lang.Throwable -> L57
            java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r4.providersToRestore     // Catch: java.lang.Throwable -> L57
            r0.size()     // Catch: java.lang.Throwable -> L57
            java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r4.providersToRestore     // Catch: java.lang.Throwable -> L57
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L57
            if (r0 == 0) goto L5c
            r0 = -1
            r4.currentIndex = r0     // Catch: java.lang.Throwable -> L57
            r0 = 0
            r4.repeatMode = r0     // Catch: java.lang.Throwable -> L57
            r4.continuousPlaybackMode = r1     // Catch: java.lang.Throwable -> L57
            r2 = 0
            r4.allItems = r2     // Catch: java.lang.Throwable -> L57
            r4.upcomingItems = r2     // Catch: java.lang.Throwable -> L57
            android.os.Handler r2 = r4.eventHandler     // Catch: java.lang.Throwable -> L57
            r3 = 13
            android.os.Message r0 = r2.obtainMessage(r3, r1, r0)     // Catch: java.lang.Throwable -> L57
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L57
            android.os.ConditionVariable r0 = r4.loadCondition     // Catch: java.lang.Throwable -> L57
            r0.open()     // Catch: java.lang.Throwable -> L57
            goto L5c
        L57:
            r5 = move-exception
            goto L70
        L59:
            r5.getId()     // Catch: java.lang.Throwable -> L57
        L5c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            r5.release(r1)
            android.os.Handler r4 = r4.eventHandler
            r0 = 20
            android.util.Pair r5 = android.util.Pair.create(r5, r6)
            android.os.Message r4 = r4.obtainMessage(r0, r5)
            r4.sendToTarget()
            return
        L70:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            throw r5
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener
    public void onProviderItemMetadataChanged(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5, int r6) {
            r4 = this;
            monitor-enter(r4)
            int r0 = r5.getId()     // Catch: java.lang.Throwable -> L14
            long r0 = queueId(r0, r6)     // Catch: java.lang.Throwable -> L14
            com.apple.android.music.playback.util.LongArrayList r2 = r4.queueIds     // Catch: java.lang.Throwable -> L14
            int r2 = r2.indexOf(r0)     // Catch: java.lang.Throwable -> L14
            r3 = -1
            if (r2 != r3) goto L16
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            return
        L14:
            r5 = move-exception
            goto L41
        L16:
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r5.getItemAtIndex(r6)     // Catch: java.lang.Throwable -> L14
            if (r5 != 0) goto L1e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            return
        L1e:
            com.apple.android.music.playback.queue.PlaybackQueueItem r6 = new com.apple.android.music.playback.queue.PlaybackQueueItem     // Catch: java.lang.Throwable -> L14
            r6.<init>(r5, r0)     // Catch: java.lang.Throwable -> L14
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r5 = r4.itemCache     // Catch: java.lang.Throwable -> L14
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L14
            r5.put(r0, r6)     // Catch: java.lang.Throwable -> L14
            int r5 = r4.getCurrentIndex()     // Catch: java.lang.Throwable -> L14
            if (r2 == r5) goto L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            return
        L34:
            android.os.Handler r5 = r4.eventHandler     // Catch: java.lang.Throwable -> L14
            r0 = 19
            android.os.Message r5 = r5.obtainMessage(r0, r6)     // Catch: java.lang.Throwable -> L14
            r5.sendToTarget()     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            return
        L41:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener
    public void onProviderItemsChanged(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType r3, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ProviderItemsUpdate r4) {
            r1 = this;
            boolean r0 = r2.isDynamic()
            if (r0 == 0) goto L12
            android.os.Handler r1 = r1.workHandler
            r3 = 29
            android.os.Message r1 = r1.obtainMessage(r3, r2)
            r1.sendToTarget()
            return
        L12:
            android.os.Handler r1 = r1.workHandler
            int r3 = r3.ordinal()
            r0 = 0
            android.util.Pair r2 = android.util.Pair.create(r2, r4)
            r4 = 7
            android.os.Message r1 = r1.obtainMessage(r4, r3, r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener
    public void onProviderPrepared(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r6) {
            r5 = this;
            r6.getId()
            monitor-enter(r5)
            android.util.SparseArray<android.util.Pair<com.apple.android.music.playback.queue.PlaybackQueueItemProvider, java.lang.Integer>> r0 = r5.pendingProviders     // Catch: java.lang.Throwable -> L3c
            int r1 = r6.getId()     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L3c
            android.util.Pair r0 = (android.util.Pair) r0     // Catch: java.lang.Throwable -> L3c
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L3e
            android.util.SparseArray<android.util.Pair<com.apple.android.music.playback.queue.PlaybackQueueItemProvider, java.lang.Integer>> r3 = r5.pendingProviders     // Catch: java.lang.Throwable -> L3c
            int r4 = r6.getId()     // Catch: java.lang.Throwable -> L3c
            r3.remove(r4)     // Catch: java.lang.Throwable -> L3c
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r6 = r6.cancellationContext()     // Catch: java.lang.Throwable -> L3c
            boolean r6 = r6.isCanceled()     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L28
            goto L98
        L28:
            android.os.Handler r6 = r5.workHandler     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r0.second     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> L3c
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r0 = r0.first     // Catch: java.lang.Throwable -> L3c
            android.os.Message r6 = r6.obtainMessage(r2, r3, r1, r0)     // Catch: java.lang.Throwable -> L3c
            r6.sendToTarget()     // Catch: java.lang.Throwable -> L3c
            goto L98
        L3c:
            r6 = move-exception
            goto L9a
        L3e:
            java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r5.providersToRestore     // Catch: java.lang.Throwable -> L3c
            boolean r0 = r0.contains(r6)     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L95
            java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r5.providersToRestore     // Catch: java.lang.Throwable -> L3c
            r0.remove(r6)     // Catch: java.lang.Throwable -> L3c
            java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r6 = r5.providersToRestore     // Catch: java.lang.Throwable -> L3c
            r6.size()     // Catch: java.lang.Throwable -> L3c
            java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r6 = r5.providersToRestore     // Catch: java.lang.Throwable -> L3c
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L7f
            r6 = 0
            r5.allItems = r6     // Catch: java.lang.Throwable -> L3c
            r5.upcomingItems = r6     // Catch: java.lang.Throwable -> L3c
            int r6 = r5.currentIndex     // Catch: java.lang.Throwable -> L3c
            com.apple.android.music.playback.util.LongArrayList r0 = r5.queueIds     // Catch: java.lang.Throwable -> L3c
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L3c
            int r6 = r5.adjustStartIndex(r6, r0)     // Catch: java.lang.Throwable -> L3c
            r5.currentIndex = r6     // Catch: java.lang.Throwable -> L3c
            android.os.Handler r6 = r5.eventHandler     // Catch: java.lang.Throwable -> L3c
            r0 = 13
            android.os.Message r6 = r6.obtainMessage(r0, r2, r1)     // Catch: java.lang.Throwable -> L3c
            r6.sendToTarget()     // Catch: java.lang.Throwable -> L3c
            android.os.ConditionVariable r6 = r5.loadCondition     // Catch: java.lang.Throwable -> L3c
            r6.open()     // Catch: java.lang.Throwable -> L3c
            r5.sendAllModeChangedMessage()     // Catch: java.lang.Throwable -> L3c
            goto L98
        L7f:
            java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r6 = r5.providersToRestore     // Catch: java.lang.Throwable -> L3c
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L3c
        L85:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L98
            java.lang.Object r0 = r6.next()     // Catch: java.lang.Throwable -> L3c
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r0     // Catch: java.lang.Throwable -> L3c
            r0.getId()     // Catch: java.lang.Throwable -> L3c
            goto L85
        L95:
            r6.release(r2)     // Catch: java.lang.Throwable -> L3c
        L98:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            return
        L9a:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
    }

    public void onStateLoadCompleted() {
            r9 = this;
            monitor-enter(r9)
            java.util.concurrent.atomic.AtomicInteger r0 = r9.providerIdGenerator     // Catch: java.lang.Throwable -> L10
            int r0 = r0.get()     // Catch: java.lang.Throwable -> L10
            r1 = 0
            if (r0 >= 0) goto L13
            java.util.concurrent.atomic.AtomicInteger r0 = r9.providerIdGenerator     // Catch: java.lang.Throwable -> L10
            r0.set(r1)     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r0 = move-exception
            r4 = r9
            goto L4a
        L13:
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r9.providersById     // Catch: java.lang.Throwable -> L10
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L10
        L19:
            if (r1 >= r0) goto L3d
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r2 = r9.providersById     // Catch: java.lang.Throwable -> L10
            java.lang.Object r2 = r2.valueAt(r1)     // Catch: java.lang.Throwable -> L10
            r3 = r2
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3     // Catch: java.lang.Throwable -> L10
            r3.getId()     // Catch: java.lang.Throwable -> L10
            java.util.List<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r2 = r9.providersToRestore     // Catch: java.lang.Throwable -> L10
            r2.add(r3)     // Catch: java.lang.Throwable -> L10
            com.apple.android.music.playback.player.MediaPlayerContext r5 = r9.playerContext     // Catch: java.lang.Throwable -> L10
            java.util.concurrent.ExecutorService r6 = r9.providerExecutorService     // Catch: java.lang.Throwable -> L10
            android.os.Handler r7 = r9.workHandler     // Catch: java.lang.Throwable -> L10
            r8 = r9
            r4 = r9
            r3.prepare(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L3b
            int r1 = r1 + 1
            r9 = r4
            goto L19
        L3b:
            r0 = move-exception
            goto L4a
        L3d:
            r4 = r9
            if (r0 != 0) goto L48
            r4.clearDatabaseHelper()     // Catch: java.lang.Throwable -> L3b
            android.os.ConditionVariable r9 = r4.loadCondition     // Catch: java.lang.Throwable -> L3b
            r9.open()     // Catch: java.lang.Throwable -> L3b
        L48:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3b
            return
        L4a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3b
            throw r0
    }

    public void onStateLoadError(java.lang.Exception r5) {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.playback.util.LongArrayList r5 = new com.apple.android.music.playback.util.LongArrayList     // Catch: java.lang.Throwable -> L46
            r5.<init>()     // Catch: java.lang.Throwable -> L46
            r4.queueIds = r5     // Catch: java.lang.Throwable -> L46
            com.apple.android.music.playback.util.LongArrayList r5 = new com.apple.android.music.playback.util.LongArrayList     // Catch: java.lang.Throwable -> L46
            r5.<init>()     // Catch: java.lang.Throwable -> L46
            r4.queueIdsBeforeShuffle = r5     // Catch: java.lang.Throwable -> L46
            android.util.SparseArray r5 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L46
            r5.<init>()     // Catch: java.lang.Throwable -> L46
            r4.providersById = r5     // Catch: java.lang.Throwable -> L46
            java.util.concurrent.atomic.AtomicInteger r5 = r4.providerIdGenerator     // Catch: java.lang.Throwable -> L46
            r0 = 0
            r5.set(r0)     // Catch: java.lang.Throwable -> L46
            com.apple.android.music.playback.queue.QueueSectionWindow r5 = new com.apple.android.music.playback.queue.QueueSectionWindow     // Catch: java.lang.Throwable -> L46
            r5.<init>()     // Catch: java.lang.Throwable -> L46
            r4.queueSectionWindow = r5     // Catch: java.lang.Throwable -> L46
            android.util.Pair r5 = new android.util.Pair     // Catch: java.lang.Throwable -> L46
            r1 = -1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L46
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L46
            r5.<init>(r2, r3)     // Catch: java.lang.Throwable -> L46
            r4.queueSectionBeforeShuffle = r5     // Catch: java.lang.Throwable -> L46
            r4.currentIndex = r1     // Catch: java.lang.Throwable -> L46
            r4.repeatMode = r0     // Catch: java.lang.Throwable -> L46
            r4.shuffleMode = r0     // Catch: java.lang.Throwable -> L46
            r5 = 1
            r4.continuousPlaybackMode = r5     // Catch: java.lang.Throwable -> L46
            r4.clearDatabaseHelper()     // Catch: java.lang.Throwable -> L46
            android.os.ConditionVariable r5 = r4.loadCondition     // Catch: java.lang.Throwable -> L46
            r5.open()     // Catch: java.lang.Throwable -> L46
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L46
            return
        L46:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L46
            throw r5
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r3, int r4) {
            r2 = this;
            monitor-enter(r2)
            if (r4 < 0) goto L2c
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L28
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L28
            if (r4 < r0) goto Lc
            goto L2c
        Lc:
            com.apple.android.music.playback.util.LongArrayList r0 = r2.queueIds     // Catch: java.lang.Throwable -> L28
            long r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L28
            int r4 = providerId(r0)     // Catch: java.lang.Throwable -> L28
            int r0 = providerIndex(r0)     // Catch: java.lang.Throwable -> L28
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r2.providersById     // Catch: java.lang.Throwable -> L28
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> L28
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r4     // Catch: java.lang.Throwable -> L28
            if (r4 == 0) goto L2a
            r4.populatePlayActivityEventForIndex(r3, r0)     // Catch: java.lang.Throwable -> L28
            goto L2a
        L28:
            r3 = move-exception
            goto L2e
        L2a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            return
        L2c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            return
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            throw r3
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int previousItemIndexForIndex(int r2) {
            r1 = this;
            int r0 = r1.getRepeatMode()
            int r1 = r1.previousItemIndexForIndexAndRepeatMode(r2, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int previousPlaybackIndexForIndex(int r1) {
            r0 = this;
            int r0 = r0.previousItemIndexForIndex(r1)
            return r0
    }

    public void readQueueItems(java.io.ObjectInputStream r11) throws java.io.IOException, java.lang.ClassNotFoundException {
            r10 = this;
            int r0 = r11.readInt()
            com.apple.android.music.playback.util.LongArrayList r1 = new com.apple.android.music.playback.util.LongArrayList
            r1.<init>(r0)
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r0) goto L17
            long r4 = r11.readLong()
            r1.add(r4)
            int r3 = r3 + 1
            goto Lb
        L17:
            r1.size()
            int r3 = r11.readInt()
            android.util.SparseArray r4 = new android.util.SparseArray
            r4.<init>(r3)
            r5 = r2
        L24:
            if (r5 >= r3) goto L39
            java.lang.Object r6 = r11.readObject()
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r6 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r6
            r6.getId()
            int r7 = r6.getId()
            r4.put(r7, r6)
            int r5 = r5 + 1
            goto L24
        L39:
            int r3 = r11.readInt()
            int r5 = r11.readInt()
            int r6 = r11.readInt()
            com.apple.android.music.playback.util.LongArrayList r7 = new com.apple.android.music.playback.util.LongArrayList
            r7.<init>(r6)
        L4a:
            if (r2 >= r6) goto L56
            long r8 = r11.readLong()
            r7.add(r8)
            int r2 = r2 + 1
            goto L4a
        L56:
            r7.size()
            boolean r11 = r10.validateQueueIdsArray(r0, r1, r4)
            boolean r0 = r10.validateQueueIdsArray(r6, r7, r4)
            r11 = r11 | r0
            if (r11 == 0) goto L69
            int r11 = r10.currentIndex
            r10.dumpState(r4, r1, r7, r11)
        L69:
            monitor-enter(r10)
            r10.queueIds = r1     // Catch: java.lang.Throwable -> L92
            r10.queueIdsBeforeShuffle = r7     // Catch: java.lang.Throwable -> L92
            r10.providersById = r4     // Catch: java.lang.Throwable -> L92
            java.lang.Object r11 = r4.get(r3)     // Catch: java.lang.Throwable -> L92
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r11 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r11     // Catch: java.lang.Throwable -> L92
            r10.softQueueProvider = r11     // Catch: java.lang.Throwable -> L92
            java.util.concurrent.atomic.AtomicInteger r11 = r10.providerIdGenerator     // Catch: java.lang.Throwable -> L92
            r11.set(r5)     // Catch: java.lang.Throwable -> L92
            java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r11 = r10.upcomingItems     // Catch: java.lang.Throwable -> L92
            if (r11 == 0) goto L94
            java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r11 = r10.upcomingItems     // Catch: java.lang.Throwable -> L92
            r11.size()     // Catch: java.lang.Throwable -> L92
            java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r11 = r10.upcomingItems     // Catch: java.lang.Throwable -> L92
            int r11 = r11.size()     // Catch: java.lang.Throwable -> L92
            if (r11 != 0) goto L94
            r11 = 0
            r10.upcomingItems = r11     // Catch: java.lang.Throwable -> L92
            goto L94
        L92:
            r11 = move-exception
            goto L99
        L94:
            r10.validateState()     // Catch: java.lang.Throwable -> L92
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L92
            return
        L99:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L92
            throw r11
    }

    public void readQueueProperties(java.io.ObjectInputStream r9) throws java.io.IOException {
            r8 = this;
            int r0 = r9.readInt()
            int r1 = r9.readInt()
            int r2 = r9.readInt()
            java.lang.Object r3 = r9.readObject()     // Catch: java.lang.Exception -> L13
            java.util.UUID r3 = (java.util.UUID) r3     // Catch: java.lang.Exception -> L13
            goto L17
        L13:
            java.util.UUID r3 = java.util.UUID.randomUUID()
        L17:
            int r4 = r9.readInt()
            java.lang.Object r5 = r9.readObject()     // Catch: java.lang.ClassNotFoundException -> L22
            com.apple.android.music.playback.queue.QueueSectionWindow r5 = (com.apple.android.music.playback.queue.QueueSectionWindow) r5     // Catch: java.lang.ClassNotFoundException -> L22
            goto L27
        L22:
            com.apple.android.music.playback.queue.QueueSectionWindow r5 = new com.apple.android.music.playback.queue.QueueSectionWindow
            r5.<init>()
        L27:
            int r6 = r9.readInt()
            int r7 = r9.readInt()
            java.lang.Object r9 = r9.readObject()     // Catch: java.lang.ClassNotFoundException -> L36
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.ClassNotFoundException -> L36
            goto L37
        L36:
            r9 = 0
        L37:
            monitor-enter(r8)
            java.util.Objects.toString(r3)     // Catch: java.lang.Throwable -> L60
            java.util.Objects.toString(r5)     // Catch: java.lang.Throwable -> L60
            r8.currentIndex = r0     // Catch: java.lang.Throwable -> L60
            r8.repeatMode = r1     // Catch: java.lang.Throwable -> L60
            r8.shuffleMode = r2     // Catch: java.lang.Throwable -> L60
            r8.queueUUID = r3     // Catch: java.lang.Throwable -> L60
            r8.continuousPlaybackMode = r4     // Catch: java.lang.Throwable -> L60
            r8.queueSectionWindow = r5     // Catch: java.lang.Throwable -> L60
            android.util.Pair r0 = new android.util.Pair     // Catch: java.lang.Throwable -> L60
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L60
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L60
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L60
            r8.queueSectionBeforeShuffle = r0     // Catch: java.lang.Throwable -> L60
            r8.sourceContainerTitle = r9     // Catch: java.lang.Throwable -> L60
            r8.sendAllModeChangedMessage()     // Catch: java.lang.Throwable -> L60
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L60
            return
        L60:
            r9 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L60
            throw r9
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void release() {
            r4 = this;
            android.os.Handler r0 = r4.workHandler
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            android.os.Handler r0 = r4.eventHandler
            r0.removeCallbacksAndMessages(r1)
            android.os.Handler r0 = r4.playerHandler
            r0.removeCallbacksAndMessages(r1)
            android.os.HandlerThread r0 = r4.workHandlerThread
            r0.quitSafely()
            monitor-enter(r4)
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r4.providersById     // Catch: java.lang.Throwable -> L2e
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L2e
            r1 = 0
            r2 = r1
        L1e:
            if (r2 >= r0) goto L30
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r3 = r4.providersById     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r3 = r3.valueAt(r2)     // Catch: java.lang.Throwable -> L2e
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3     // Catch: java.lang.Throwable -> L2e
            r3.release(r1)     // Catch: java.lang.Throwable -> L2e
            int r2 = r2 + 1
            goto L1e
        L2e:
            r0 = move-exception
            goto L3c
        L30:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2e
            com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper r0 = r4.databaseHelper
            r0.close()
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r4.playerContext
            r0.removeListener(r4)
            return
        L3c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2e
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void removeItemWithId(long r2) {
            r1 = this;
            android.os.Handler r1 = r1.workHandler
            r0 = 2
            android.os.Message r1 = r1.obtainMessage(r0)
            com.apple.android.music.playback.util.HandlerUtil.packLongIntoMessageArgs(r1, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void removeListener(com.apple.android.music.playback.queue.PlaybackQueueManager.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.queue.PlaybackQueueManager$Listener> r0 = r0.listeners
            r0.remove(r1)
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void removeProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2) {
            r1 = this;
            android.os.Handler r1 = r1.workHandler
            r0 = 25
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    public void removeProviderInternal(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r9) {
            r8 = this;
            java.lang.String r0 = "null"
            if (r9 != 0) goto L6
            r1 = r0
            goto Le
        L6:
            int r1 = r9.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        Le:
            r1.toString()
            if (r9 != 0) goto L14
            goto L17
        L14:
            r9.toString()
        L17:
            if (r9 == 0) goto Lc9
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r8.providersById
            int r2 = r9.getId()
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L27
            goto Lc9
        L27:
            r1 = 0
            r2 = r1
        L29:
            com.apple.android.music.playback.util.LongArrayList r3 = r8.queueIds
            int r3 = r3.size()
            r4 = 1
            if (r1 >= r3) goto L5b
            com.apple.android.music.playback.util.LongArrayList r3 = r8.queueIds
            long r5 = r3.get(r1)
            int r3 = providerId(r5)
            int r7 = r9.getId()
            if (r3 != r7) goto L59
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r3 = r8.itemCache
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r3.remove(r5)
            com.apple.android.music.playback.util.LongArrayList r3 = r8.queueIds
            r3.remove(r1)
            com.apple.android.music.playback.queue.QueueSectionWindow r3 = r8.queueSectionWindow
            boolean r3 = r3.onItemIndexRemoved(r1)
            r2 = r2 | r3
            int r1 = r1 + (-1)
        L59:
            int r1 = r1 + r4
            goto L29
        L5b:
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r8.providersById
            r1.toString()
            r1 = 0
            r8.allItems = r1
            r8.upcomingItems = r1
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r1 = r8.providersById
            int r3 = r9.getId()
            r1.remove(r3)
            android.util.SparseArray<android.util.Pair<com.apple.android.music.playback.queue.PlaybackQueueItemProvider, java.lang.Integer>> r1 = r8.pendingProviders
            int r3 = r9.getId()
            r1.remove(r3)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r8.softQueueProvider
            if (r1 != 0) goto L7c
            goto L84
        L7c:
            int r0 = r1.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L84:
            r0.toString()
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r8.providersById
            r0.toString()
            r8.updateSoftQueueProviderAfterRemove(r9)
            r9.release(r4)
            int r9 = r8.invalidationPolicy
            r9 = r9 & 2
            if (r9 == 0) goto La3
            android.os.Handler r9 = r8.eventHandler
            r0 = 18
            android.os.Message r9 = r9.obtainMessage(r0)
            r9.sendToTarget()
        La3:
            if (r2 == 0) goto Lb5
            android.os.Handler r9 = r8.workHandler
            r0 = 10
            r9.removeMessages(r0)
            android.os.Handler r9 = r8.workHandler
            android.os.Message r9 = r9.obtainMessage(r0)
            r9.sendToTarget()
        Lb5:
            android.os.Handler r9 = r8.workHandler
            r0 = 11
            r9.removeMessages(r0)
            android.os.Handler r9 = r8.workHandler
            android.os.Message r9 = r9.obtainMessage(r0)
            r9.sendToTarget()
            r8.validateState()
            return
        Lc9:
            if (r9 != 0) goto Lcc
            goto Ld4
        Lcc:
            int r8 = r9.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
        Ld4:
            r0.toString()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void restoreState() {
            r2 = this;
            android.os.Handler r0 = r2.workHandler
            r1 = 9
            android.os.Message r0 = r0.obtainMessage(r1)
            r0.sendToTarget()
            android.os.ConditionVariable r0 = r2.loadCondition
            r0.close()
            android.os.ConditionVariable r2 = r2.loadCondition
            r0 = 2000(0x7d0, double:9.88E-321)
            r2.block(r0)
            return
    }

    public void sendAllModeChangedMessage() {
            r3 = this;
            int r0 = r3.getShuffleMode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r3.getRepeatMode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r3.getContinuousPlaybackMode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.sendModeChangeMessage(r0, r1, r2)
            return
    }

    public void sendModeChangeMessage(java.lang.Integer r2, java.lang.Integer r3, java.lang.Integer r4) {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackModeContainer r0 = new com.apple.android.music.playback.queue.PlaybackModeContainer
            r0.<init>()
            r0.setShuffleMode(r2)
            r0.setRepeatMode(r3)
            r0.setContinuousPlaybackMode(r4)
            android.os.Handler r1 = r1.eventHandler
            r2 = 27
            android.os.Message r1 = r1.obtainMessage(r2, r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setContinuousPlaybackState(boolean r3) {
            r2 = this;
            android.os.Handler r2 = r2.workHandler
            r0 = 0
            r1 = 26
            android.os.Message r2 = r2.obtainMessage(r1, r3, r0)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setCurrentIndex(int r6) {
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.currentIndex     // Catch: java.lang.Throwable -> L2c
            if (r0 == r6) goto Le1
            if (r6 < 0) goto Le1
            com.apple.android.music.playback.util.LongArrayList r0 = r5.queueIds     // Catch: java.lang.Throwable -> L2c
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L2c
            if (r6 >= r0) goto Le1
            int r0 = r5.currentIndex     // Catch: java.lang.Throwable -> L2c
            r5.currentIndex = r6     // Catch: java.lang.Throwable -> L2c
            r1 = 0
            r5.allItems = r1     // Catch: java.lang.Throwable -> L2c
            r5.upcomingItems = r1     // Catch: java.lang.Throwable -> L2c
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r5.softQueueProvider     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L86
            int r1 = r1.getContainerType()     // Catch: java.lang.Throwable -> L2c
            r2 = 6
            if (r1 != r2) goto L2f
            com.apple.android.music.playback.queue.QueueSectionWindow r1 = r5.queueSectionWindow     // Catch: java.lang.Throwable -> L2c
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L2c
            if (r1 != 0) goto L86
            goto L2f
        L2c:
            r6 = move-exception
            goto Le3
        L2f:
            com.apple.android.music.playback.queue.QueueSectionWindow r1 = r5.queueSectionWindow     // Catch: java.lang.Throwable -> L2c
            int r1 = r1.getEndIndex()     // Catch: java.lang.Throwable -> L2c
            com.apple.android.music.playback.queue.QueueSectionWindow r2 = r5.queueSectionWindow     // Catch: java.lang.Throwable -> L2c
            int r3 = r5.currentIndex     // Catch: java.lang.Throwable -> L2c
            boolean r2 = r2.onPlayingIndexChanged(r0, r3)     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L86
            if (r0 < 0) goto L83
            com.apple.android.music.playback.util.LongArrayList r2 = r5.queueIds     // Catch: java.lang.Throwable -> L2c
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L2c
            if (r0 >= r2) goto L83
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r2 = r5.itemCache     // Catch: java.lang.Throwable -> L2c
            com.apple.android.music.playback.util.LongArrayList r3 = r5.queueIds     // Catch: java.lang.Throwable -> L2c
            long r3 = r3.get(r0)     // Catch: java.lang.Throwable -> L2c
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L2c
            r2.remove(r3)     // Catch: java.lang.Throwable -> L2c
            goto L83
        L59:
            int r2 = r5.currentIndex     // Catch: java.lang.Throwable -> L2c
            int r2 = java.lang.Math.min(r1, r2)     // Catch: java.lang.Throwable -> L2c
            if (r0 > r2) goto L86
            if (r0 < 0) goto L83
            com.apple.android.music.playback.util.LongArrayList r2 = r5.queueIds     // Catch: java.lang.Throwable -> L2c
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L2c
            if (r0 >= r2) goto L83
            com.apple.android.music.playback.util.LongArrayList r2 = r5.queueIds     // Catch: java.lang.Throwable -> L2c
            long r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L2c
            java.lang.Long.toHexString(r2)     // Catch: java.lang.Throwable -> L2c
            android.util.LruCache<java.lang.Long, com.apple.android.music.playback.model.PlayerQueueItem> r2 = r5.itemCache     // Catch: java.lang.Throwable -> L2c
            com.apple.android.music.playback.util.LongArrayList r3 = r5.queueIds     // Catch: java.lang.Throwable -> L2c
            long r3 = r3.get(r0)     // Catch: java.lang.Throwable -> L2c
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L2c
            r2.remove(r3)     // Catch: java.lang.Throwable -> L2c
        L83:
            int r0 = r0 + 1
            goto L59
        L86:
            r0 = -1
            if (r6 == r0) goto Lc0
            com.apple.android.music.playback.util.LongArrayList r0 = r5.queueIds     // Catch: java.lang.Throwable -> L2c
            long r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L2c
            int r6 = providerId(r0)     // Catch: java.lang.Throwable -> L2c
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r5.providersById     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r6 = r0.get(r6)     // Catch: java.lang.Throwable -> L2c
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r6 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r6     // Catch: java.lang.Throwable -> L2c
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r5.softQueueProvider     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto La9
            int r0 = r0.getId()     // Catch: java.lang.Throwable -> L2c
            int r1 = r6.getId()     // Catch: java.lang.Throwable -> L2c
            if (r0 == r1) goto Lc0
        La9:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r5.softQueueProvider     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto Lb0
            java.lang.String r0 = "null"
            goto Lb8
        Lb0:
            int r0 = r0.getId()     // Catch: java.lang.Throwable -> L2c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L2c
        Lb8:
            r0.toString()     // Catch: java.lang.Throwable -> L2c
            r6.getId()     // Catch: java.lang.Throwable -> L2c
            r5.softQueueProvider = r6     // Catch: java.lang.Throwable -> L2c
        Lc0:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r6 = r5.softQueueProvider     // Catch: java.lang.Throwable -> L2c
            if (r6 == 0) goto Ld1
            boolean r6 = r6.isDynamic()     // Catch: java.lang.Throwable -> L2c
            if (r6 == 0) goto Ld1
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r6 = r5.softQueueProvider     // Catch: java.lang.Throwable -> L2c
            int r0 = r5.currentIndex     // Catch: java.lang.Throwable -> L2c
            r6.setCurrentIndex(r0)     // Catch: java.lang.Throwable -> L2c
        Ld1:
            android.os.Handler r6 = r5.workHandler     // Catch: java.lang.Throwable -> L2c
            r0 = 10
            r6.removeMessages(r0)     // Catch: java.lang.Throwable -> L2c
            android.os.Handler r6 = r5.workHandler     // Catch: java.lang.Throwable -> L2c
            android.os.Message r6 = r6.obtainMessage(r0)     // Catch: java.lang.Throwable -> L2c
            r6.sendToTarget()     // Catch: java.lang.Throwable -> L2c
        Le1:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2c
            return
        Le3:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2c
            throw r6
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setRadioLikeStateForIndex(int r2, int r3) {
            r1 = this;
            android.os.Handler r1 = r1.workHandler
            r0 = 6
            android.os.Message r1 = r1.obtainMessage(r0, r2, r3)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setRepeatMode(int r3) {
            r2 = this;
            android.os.Handler r2 = r2.workHandler
            r0 = 4
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setShuffleMode(int r2) {
            r1 = this;
            r0 = 1
            r1.setShuffleMode(r2, r0)
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setShuffleMode(int r3, boolean r4) {
            r2 = this;
            android.os.Handler r0 = r2.workHandler
            r1 = 5
            boolean r0 = r0.hasMessages(r1)
            if (r0 == 0) goto La
            return
        La:
            android.os.Handler r2 = r2.workHandler
            android.os.Message r2 = r2.obtainMessage(r1, r3, r4)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setUpcomingItemsMaxCount(int r1) {
            r0 = this;
            r0.maxUpcomingItemsCount = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int timelineIndexOfId(long r2) {
            r1 = this;
            monitor-enter(r1)
            android.util.LongSparseArray<java.lang.Long> r0 = r1.mappedIds     // Catch: java.lang.Throwable -> L15
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L15
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L17
            long r2 = r0.longValue()     // Catch: java.lang.Throwable -> L15
            int r2 = r1.indexOfId(r2)     // Catch: java.lang.Throwable -> L15
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            return r2
        L15:
            r2 = move-exception
            goto L1d
        L17:
            int r2 = r1.indexOfId(r2)     // Catch: java.lang.Throwable -> L15
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            return r2
        L1d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r2
    }

    public void validateState() {
            r0 = this;
            return
    }

    public void writeQueueItems(java.io.ObjectOutputStream r6) throws java.io.IOException {
            r5 = this;
            monitor-enter(r5)
            com.apple.android.music.playback.util.LongArrayList r0 = r5.queueIds     // Catch: java.lang.Throwable -> L1a
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L1a
            r6.writeInt(r0)     // Catch: java.lang.Throwable -> L1a
            r1 = 0
            r2 = r1
        Lc:
            if (r2 >= r0) goto L1c
            com.apple.android.music.playback.util.LongArrayList r3 = r5.queueIds     // Catch: java.lang.Throwable -> L1a
            long r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L1a
            r6.writeLong(r3)     // Catch: java.lang.Throwable -> L1a
            int r2 = r2 + 1
            goto Lc
        L1a:
            r6 = move-exception
            goto L5f
        L1c:
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r0 = r5.providersById     // Catch: java.lang.Throwable -> L1a
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L1a
            r6.writeInt(r0)     // Catch: java.lang.Throwable -> L1a
            r2 = r1
        L26:
            if (r2 >= r0) goto L34
            android.util.SparseArray<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r3 = r5.providersById     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r3 = r3.valueAt(r2)     // Catch: java.lang.Throwable -> L1a
            r6.writeObject(r3)     // Catch: java.lang.Throwable -> L1a
            int r2 = r2 + 1
            goto L26
        L34:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r5.softQueueProvider     // Catch: java.lang.Throwable -> L1a
            int r0 = r0.getId()     // Catch: java.lang.Throwable -> L1a
            r6.writeInt(r0)     // Catch: java.lang.Throwable -> L1a
            java.util.concurrent.atomic.AtomicInteger r0 = r5.providerIdGenerator     // Catch: java.lang.Throwable -> L1a
            int r0 = r0.get()     // Catch: java.lang.Throwable -> L1a
            r6.writeInt(r0)     // Catch: java.lang.Throwable -> L1a
            com.apple.android.music.playback.util.LongArrayList r0 = r5.queueIdsBeforeShuffle     // Catch: java.lang.Throwable -> L1a
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L1a
            r6.writeInt(r0)     // Catch: java.lang.Throwable -> L1a
        L4f:
            if (r1 >= r0) goto L5d
            com.apple.android.music.playback.util.LongArrayList r2 = r5.queueIdsBeforeShuffle     // Catch: java.lang.Throwable -> L1a
            long r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L1a
            r6.writeLong(r2)     // Catch: java.lang.Throwable -> L1a
            int r1 = r1 + 1
            goto L4f
        L5d:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1a
            return
        L5f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1a
            throw r6
    }

    public void writeQueueProperties(java.io.ObjectOutputStream r2) throws java.io.IOException {
            r1 = this;
            monitor-enter(r1)
            java.util.UUID r0 = r1.queueUUID     // Catch: java.lang.Throwable -> L4a
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L4a
            com.apple.android.music.playback.queue.QueueSectionWindow r0 = r1.queueSectionWindow     // Catch: java.lang.Throwable -> L4a
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L4a
            int r0 = r1.currentIndex     // Catch: java.lang.Throwable -> L4a
            r2.writeInt(r0)     // Catch: java.lang.Throwable -> L4a
            int r0 = r1.repeatMode     // Catch: java.lang.Throwable -> L4a
            r2.writeInt(r0)     // Catch: java.lang.Throwable -> L4a
            int r0 = r1.shuffleMode     // Catch: java.lang.Throwable -> L4a
            r2.writeInt(r0)     // Catch: java.lang.Throwable -> L4a
            java.util.UUID r0 = r1.queueUUID     // Catch: java.lang.Throwable -> L4a
            r2.writeObject(r0)     // Catch: java.lang.Throwable -> L4a
            int r0 = r1.continuousPlaybackMode     // Catch: java.lang.Throwable -> L4a
            r2.writeInt(r0)     // Catch: java.lang.Throwable -> L4a
            com.apple.android.music.playback.queue.QueueSectionWindow r0 = r1.queueSectionWindow     // Catch: java.lang.Throwable -> L4a
            r2.writeObject(r0)     // Catch: java.lang.Throwable -> L4a
            android.util.Pair<java.lang.Integer, java.lang.Integer> r0 = r1.queueSectionBeforeShuffle     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r0 = r0.first     // Catch: java.lang.Throwable -> L4a
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L4a
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L4a
            r2.writeInt(r0)     // Catch: java.lang.Throwable -> L4a
            android.util.Pair<java.lang.Integer, java.lang.Integer> r0 = r1.queueSectionBeforeShuffle     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r0 = r0.second     // Catch: java.lang.Throwable -> L4a
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L4a
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L4a
            r2.writeInt(r0)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = r1.sourceContainerTitle     // Catch: java.lang.Throwable -> L4a
            r2.writeObject(r0)     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4a
            return
        L4a:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4a
            throw r2
    }
}
