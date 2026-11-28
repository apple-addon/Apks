package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class CastMediaPlayerController implements com.apple.android.music.playback.controller.MediaPlayerController, android.os.Handler.Callback, com.apple.android.music.player.mediarouter.cast.CastLocalClient {
    public static final int CAST_MAX_VOLUME = 20;
    private static final java.lang.String DEVICE_FORWARDED = "chromecast";
    private static final int MESSAGE_INITIALIZATION = 40;
    private static final int MESSAGE_NOTIFY_CHROME_CAST_ERROR = 28;
    private static final int MESSAGE_NOTIFY_CURRENT_ITEM_CHANGED = 23;
    private static final int MESSAGE_NOTIFY_ITEM_ENDED = 24;
    private static final int MESSAGE_NOTIFY_MODE_CHANGE = 34;
    private static final int MESSAGE_NOTIFY_NEW_DEVICE_HAS_CONNECTED = 32;
    private static final int MESSAGE_NOTIFY_PLAYBACK_ENDS = 29;
    private static final int MESSAGE_NOTIFY_PLAYBACK_ERROR = 25;
    private static final int MESSAGE_NOTIFY_PLAYBACK_STATE_BUFFERING = 22;
    private static final int MESSAGE_NOTIFY_PLAYBACK_STATE_CHANGED = 21;
    private static final int MESSAGE_NOTIFY_PLAYBACK_STATUS_CHANGED = 30;
    private static final int MESSAGE_NOTIFY_QUEUE_CHANGED = 20;
    private static final int MESSAGE_NOTIFY_QUEUE_ITEMS_ADDED = 31;
    private static final int MESSAGE_NOTIFY_READY_TO_ADD_CONTINUOUS_PROVIDER = 33;
    private static final int MESSAGE_NOTIFY_REPEAT_MODE_CHANGE = 27;
    private static final int MESSAGE_NOTIFY_REQUIRES_QUEUE_OVERWRITE = 35;
    private static final int MESSAGE_NOTIFY_SHUFFLE_MODE_CHANGE = 26;
    private static final int MESSAGE_RESTORE = 41;
    private static final int MESSAGE_RESTORE_FROM_REMOTE_QUEUE = 36;
    private static final int MIN_ITEMS_FOR_RADIO = 10;
    private static final java.lang.String TAG = "CastMediaPlayerController";
    private com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.CastLocalQueueListener castLocalQueueListener;
    private com.apple.android.music.player.mediarouter.cast.CastRemoteClient castRemoteClient;
    private final android.os.Handler controllerHandler;
    private final android.os.HandlerThread controllerHandlerThread;
    private final java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController.Listener> listeners;
    private int pauseReason;
    private int pendingProvidersCount;
    private com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager;
    private com.apple.android.music.playback.player.MediaPlayerContext playerContext;

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType = null;

        static {
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType[] r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.AnonymousClass1.$SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType = r0
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEMS_UPDATED     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.AnonymousClass1.$SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEMS_ADDED     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.AnonymousClass1.$SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_MOVED     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.AnonymousClass1.$SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_REMOVED     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class CastLocalQueueListener implements com.apple.android.music.playback.queue.PlaybackQueueManager.Listener {
        private final java.lang.String TAG_QUEUE_LISTENER;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController this$0;

        private CastLocalQueueListener(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                java.lang.String r1 = "CastLocalQueueListener"
                r0.TAG_QUEUE_LISTENER = r1
                return
        }

        public /* synthetic */ CastLocalQueueListener(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackModeChange(com.apple.android.music.playback.queue.PlaybackQueueManager r2, com.apple.android.music.playback.queue.PlaybackModeContainer r3) {
                r1 = this;
                boolean r0 = r3.didShuffleModeChange()
                if (r0 == 0) goto Ld
                int r0 = r3.getShuffleMode()
                r1.onPlaybackShuffleModeChanged(r2, r0)
            Ld:
                boolean r0 = r3.didRepeatModeChanged()
                if (r0 == 0) goto L1a
                int r0 = r3.getRepeatMode()
                r1.onPlaybackRepeatModeChanged(r2, r0)
            L1a:
                boolean r2 = r3.didContinuousPlaybackModeChanged()
                if (r2 == 0) goto L2d
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r2 = r1.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteClient r2 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.a(r2)
                int r0 = r3.getContinuousPlaybackMode()
                r2.onContinuousPlaybackModeChanged(r0)
            L2d:
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r1 = r1.this$0
                android.os.Handler r1 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.b(r1)
                r2 = 34
                android.os.Message r1 = r1.obtainMessage(r2, r3)
                r1.sendToTarget()
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r2 = r0.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteClient r2 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.a(r2)
                r2.replaceRemoteQueue(r1)
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = r0.this$0
                android.os.Handler r0 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.b(r0)
                r1 = 20
                r0.sendEmptyMessage(r1)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueError(com.apple.android.music.playback.queue.PlaybackQueueManager r1, java.lang.Exception r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = r0.this$0
                android.os.Handler r0 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.b(r0)
                r1 = 25
                android.os.Message r0 = r0.obtainMessage(r1, r2)
                r0.sendToTarget()
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueItemMetadataChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.model.PlayerQueueItem r2) {
                r0 = this;
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueItemProviderError(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, java.lang.Exception r3) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = r0.this$0
                android.os.Handler r0 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.b(r0)
                r1 = 25
                android.os.Message r0 = r0.obtainMessage(r1, r3)
                r0.sendToTarget()
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueItemsAdded(com.apple.android.music.playback.queue.PlaybackQueueManager r4, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r5) {
                r3 = this;
                r5.getInsertionType()
                r5.getContainerType()
                r5.getItemType()
                r5.getInsertionNotificationMode()
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r4 = r3.this$0
                int r4 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.c(r4)
                r0 = 1
                if (r4 != r0) goto L31
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r4 = r3.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.a(r4)
                int r1 = r1.getCurrentQueueIndex()
                r2 = -1
                r4.notifyCurrentItemChanged(r2, r1)
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r4 = r3.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.a(r4)
                int r1 = r1.getCurrentPlaybackState()
                r2 = 0
                r4.notifyPlaybackStateChanged(r2, r1)
            L31:
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r4 = r3.this$0
                boolean r4 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.i(r4)
                if (r4 == 0) goto L43
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r4 = r3.this$0
                int r1 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.c(r4)
                int r1 = r1 - r0
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.d(r4, r1)
            L43:
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r4 = r3.this$0
                android.os.Handler r4 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.b(r4)
                r0 = 31
                android.os.Message r4 = r4.obtainMessage(r0, r5)
                r4.sendToTarget()
                int r4 = r5.getContainerType()
                r5 = 6
                if (r4 != r5) goto L64
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r3 = r3.this$0
                android.os.Handler r3 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.b(r3)
                r4 = 20
                r3.sendEmptyMessage(r4)
            L64:
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueTimelineInvalidated(com.apple.android.music.playback.queue.PlaybackQueueManager r1) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = r0.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.a(r0)
                r0.clearRemoteQueue()
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueUpdated(com.apple.android.music.playback.queue.PlaybackQueueManager r2, com.apple.android.music.playback.queue.PlaybackQueueUpdate r3) {
                r1 = this;
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r2 = r3.updateType()
                java.util.Objects.toString(r2)
                int[] r2 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.AnonymousClass1.$SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = r3.updateType()
                int r0 = r0.ordinal()
                r2 = r2[r0]
                r0 = 1
                if (r2 == r0) goto L32
                r0 = 2
                if (r2 == r0) goto L2c
                r0 = 3
                if (r2 == r0) goto L26
                r0 = 4
                if (r2 == r0) goto L20
                goto L37
            L20:
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r2 = r1.this$0
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.f(r2, r3)
                goto L37
            L26:
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r2 = r1.this$0
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.e(r2, r3)
                goto L37
            L2c:
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r2 = r1.this$0
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.g(r2, r3)
                goto L37
            L32:
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r2 = r1.this$0
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.h(r2, r3)
            L37:
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r1 = r1.this$0
                android.os.Handler r1 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.b(r1)
                r2 = 20
                r1.sendEmptyMessage(r2)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackRepeatModeChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = r0.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.a(r0)
                int r1 = r1.getRepeatMode()
                r0.setRepeatMode(r1)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackShuffleModeChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r1 = r0.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.a(r1)
                r1.setShuffleMode(r2)
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = r0.this$0
                android.os.Handler r0 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.b(r0)
                r1 = 26
                r0.sendEmptyMessage(r1)
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onReadyToAddContinuousProvider(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = r0.this$0
                android.os.Handler r0 = com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController.b(r0)
                r1 = 33
                android.os.Message r0 = r0.obtainMessage(r1, r2)
                r0.sendToTarget()
                return
        }
    }

    public CastMediaPlayerController(android.os.Handler r10, org.json.JSONObject r11) {
            r9 = this;
            r9.<init>()
            r0 = 0
            r9.pendingProvidersCount = r0
            android.os.HandlerThread r1 = new android.os.HandlerThread
            java.lang.String r2 = "MediaPlayerController:Handler"
            r3 = 2
            r1.<init>(r2, r3)
            r9.controllerHandlerThread = r1
            r1.start()
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r1 = r1.getLooper()
            r2.<init>(r1, r9)
            r9.controllerHandler = r2
            java.util.concurrent.CopyOnWriteArraySet r1 = new java.util.concurrent.CopyOnWriteArraySet
            r1.<init>()
            r9.listeners = r1
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.playback.player.MediaPlayerContext r1 = com.apple.android.music.playback.player.MediaPlayerContextFactory.createPlayerContext()
            r9.playerContext = r1
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r3 = new com.apple.android.music.playback.queue.LocalPlaybackQueueManager
            r3.<init>(r1, r2, r10, r0)
            r9.playbackQueueManager = r3
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController$CastLocalQueueListener r10 = new com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController$CastLocalQueueListener
            r10.<init>(r9, r0)
            r9.castLocalQueueListener = r10
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r9.playbackQueueManager
            r1.addListener(r10)
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r3 = new com.apple.android.music.player.mediarouter.cast.CastRemoteClient
            com.apple.android.music.player.mediarouter.cast.CastErrorHandler r7 = new com.apple.android.music.player.mediarouter.cast.CastErrorHandler
            r7.<init>()
            com.apple.android.music.player.mediarouter.cast.MusicTokenProvider r8 = new com.apple.android.music.player.mediarouter.cast.MusicTokenProvider
            r8.<init>()
            r6 = r9
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r6.castRemoteClient = r3
            r6.pauseReason = r0
            return
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteClient a(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0) {
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            return r0
    }

    public static /* bridge */ /* synthetic */ android.os.Handler b(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0) {
            android.os.Handler r0 = r0.controllerHandler
            return r0
    }

    public static /* bridge */ /* synthetic */ int c(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0) {
            int r0 = r0.pendingProvidersCount
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0, int r1) {
            r0.pendingProvidersCount = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0, com.apple.android.music.playback.queue.PlaybackQueueUpdate r1) {
            r0.handleItemMoved(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0, com.apple.android.music.playback.queue.PlaybackQueueUpdate r1) {
            r0.handleItemRemoved(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0, com.apple.android.music.playback.queue.PlaybackQueueUpdate r1) {
            r0.handleItemsAdded(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0, com.apple.android.music.playback.queue.PlaybackQueueUpdate r1) {
            r0.handleItemsUpdated(r1)
            return
    }

    private void handleItemMoved(com.apple.android.music.playback.queue.PlaybackQueueUpdate r3) {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueItemMoved r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemMoved) r3
            r3.getFromIndex()
            r3.getToIndex()
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r2.castRemoteClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager
            int r1 = r3.getFromIndex()
            int r3 = r3.getToIndex()
            r0.moveItemInRemoteQueue(r2, r1, r3)
            return
    }

    private void handleItemRemoved(com.apple.android.music.playback.queue.PlaybackQueueUpdate r2) {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueItemRemoved r2 = (com.apple.android.music.playback.queue.PlaybackQueueItemRemoved) r2
            r2.getItemIndex()
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r1.castRemoteClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.playbackQueueManager
            int r2 = r2.getItemIndex()
            r0.removeItemFromRemoteQueue(r1, r2)
            return
    }

    private void handleItemsAdded(com.apple.android.music.playback.queue.PlaybackQueueUpdate r3) {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemsAdded) r3
            r3.getIndex()
            r3.getNumOfItems()
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r2.castRemoteClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager
            int r1 = r3.getIndex()
            int r3 = r3.getNumOfItems()
            r0.addItemsToRemoteQueue(r2, r1, r3)
            return
    }

    private void handleItemsUpdated(com.apple.android.music.playback.queue.PlaybackQueueUpdate r5) {
            r4 = this;
            boolean r5 = r5.isShuffleModeChanged()
            if (r5 == 0) goto L23
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r5 = r4.castRemoteClient
            int r5 = r5.getCurrentPlaybackState()
            if (r5 == 0) goto L15
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r4.castRemoteClient
            long r0 = r0.getCurrentPosition()
            goto L17
        L15:
            r0 = 0
        L17:
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r2 = r4.castRemoteClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r4 = r4.playbackQueueManager
            r3 = 1
            if (r5 != r3) goto L1f
            goto L20
        L1f:
            r3 = 0
        L20:
            r2.replaceRemoteQueue(r4, r0, r3)
        L23:
            return
    }

    public static /* bridge */ /* synthetic */ boolean i(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0) {
            boolean r0 = r0.isRestoringFromRemoteQueueInProgress()
            return r0
    }

    private boolean isHlsLiveRadio() {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager
            r0 = 0
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r2.getItemAtIndex(r0)
            if (r2 == 0) goto L25
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.getItem()
            if (r2 == 0) goto L25
            boolean r1 = r2 instanceof com.apple.android.music.playback.model.RadioMediaItem
            if (r1 == 0) goto L25
            boolean r1 = r2.isLiveRadio()
            if (r1 == 0) goto L25
            com.apple.android.music.playback.model.RadioMediaItem r2 = (com.apple.android.music.playback.model.RadioMediaItem) r2
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r2 = r2.getStreamType()
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
            if (r2 != r1) goto L25
            r2 = 1
            return r2
        L25:
            return r0
    }

    private boolean isRestoringFromRemoteQueueInProgress() {
            r0 = this;
            int r0 = r0.pendingProvidersCount
            if (r0 <= 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    private void restoreInternal() {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            r0.restoreState()
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r2.listeners
            r0.size()
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r2.listeners
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            r1.onPlayerStateRestored(r2)
            goto L10
        L20:
            return
    }

    private void startRestoringFromRemoteQueue(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2) {
            r1 = this;
            int r0 = r1.pendingProvidersCount
            int r0 = r0 + 1
            r1.pendingProvidersCount = r0
            r1.prepare(r2)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void addListener(com.apple.android.music.playback.controller.MediaPlayerController.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void addQueueItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.addItems(r1, r2)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canAddToQueueSection() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.playbackQueueManager
            r0 = 10
            boolean r1 = r1.canAddItems(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canAppendToPlaybackQueue() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.playbackQueueManager
            r0 = 2
            boolean r1 = r1.canAddItems(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canEditPlaybackQueue() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.canEdit()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canPrependToPlaybackQueue() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.playbackQueueManager
            r0 = 3
            boolean r1 = r1.canAddItems(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSeek() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            boolean r0 = r0.canSeek()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetContinuousPlaybackMode() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.canSetContinuousPlaybackMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetCrossFadeMode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetRadioLikeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetRepeatMode() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.canSetRepeatMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetShuffleMode() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.canSetShuffleMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToNextItem() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r0 = r0.getCurrentIndex()
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.playbackQueueManager
            int r1 = r1.nextItemIndexForIndex(r0)
            r0 = -1
            if (r1 == r0) goto L11
            r1 = 1
            return r1
        L11:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToPreviousItem() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.getCurrentIndex()
            if (r0 <= 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToQueueItem() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public boolean checkIsCurrentContentSupported(boolean r10) {
            r9 = this;
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r9.getCurrentItem()
            r1 = 1
            if (r0 == 0) goto L6a
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()
            int r2 = r0.getType()
            r3 = 2
            r4 = 0
            if (r2 != r3) goto L15
            r5 = r1
            goto L16
        L15:
            r5 = r4
        L16:
            r6 = 4
            r7 = 3
            if (r2 == r6) goto L25
            r6 = 6
            if (r2 == r6) goto L25
            if (r2 == r7) goto L25
            r6 = 7
            if (r2 != r6) goto L23
            goto L25
        L23:
            r2 = r4
            goto L26
        L25:
            r2 = r1
        L26:
            boolean r6 = r0.isLiveRadio()
            if (r6 == 0) goto L44
            boolean r8 = r0 instanceof com.apple.android.music.playback.model.RadioMediaItem
            if (r8 == 0) goto L44
            r8 = r0
            com.apple.android.music.playback.model.RadioMediaItem r8 = (com.apple.android.music.playback.model.RadioMediaItem) r8
            java.lang.String r0 = r0.getPlaybackStoreId()
            boolean r0 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.isAppleMusicLiveRadio(r0)
            boolean r8 = r8.isWidevineEncrypted()
            if (r0 != 0) goto L6a
            if (r8 == 0) goto L44
            goto L6a
        L44:
            if (r5 != 0) goto L49
            if (r2 != 0) goto L49
            goto L6a
        L49:
            boolean r0 = p202ja.B.a()
            if (r0 != 0) goto L6a
            if (r10 == 0) goto L69
            if (r5 == 0) goto L54
            goto L59
        L54:
            if (r6 == 0) goto L58
            r1 = r3
            goto L59
        L58:
            r1 = r7
        L59:
            com.apple.android.music.player.mediarouter.cast.CastPlaybackNotSupportedException r10 = new com.apple.android.music.player.mediarouter.cast.CastPlaybackNotSupportedException
            r10.<init>(r1)
            android.os.Handler r9 = r9.controllerHandler
            r0 = 25
            android.os.Message r9 = r9.obtainMessage(r0, r10)
            r9.sendToTarget()
        L69:
            return r4
        L6a:
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void clearQueueSection() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.clearQueueSection()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getAllQueueItems() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            java.util.List r0 = r0.getAllItems()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getAudioVariant() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> getAvailableTracks() {
            r0 = this;
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getBufferedPosition() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.lang.String getContainerArtworkToken() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            java.lang.String r0 = r0.getContainerArtworkToken()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getContinuousPlaybackState() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.getContinuousPlaybackMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeDuration() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeMode() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeState() {
            r0 = this;
            r0 = 2
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.lang.String getCurrentContainerHashId() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r1 = r1.getPlaybackQueueIndex()
            java.lang.String r1 = r0.getContainerHashIdAtIndex(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCurrentContainerIndex() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r1 = r1.getPlaybackQueueIndex()
            int r1 = r0.getContainerIndexAtIndex(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getCurrentContainerPersistentId() {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r2 = r2.getPlaybackQueueIndex()
            long r0 = r0.getContainerPersistentIdAtIndex(r2)
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.lang.String getCurrentContainerStoreId() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r1 = r1.getPlaybackQueueIndex()
            java.lang.String r1 = r0.getContainerStoreIdAtIndex(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCurrentContainerType() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r1 = r1.getPlaybackQueueIndex()
            int r1 = r0.getContainerTypeAtIndex(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.model.PlayerQueueItem getCurrentItem() {
            r1 = this;
            int r0 = r1.getPlaybackQueueIndex()
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r1 = r1.getItemAtIndex(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.player.PlaybackFormat getCurrentPlaybackFormat() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getCurrentPosition() {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r2 = r2.castRemoteClient
            long r0 = r2.getCurrentPosition()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getDuration() {
            r2 = this;
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r2.getCurrentItem()
            if (r0 == 0) goto L13
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r2.getCurrentItem()
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.getItem()
            long r0 = r2.getDuration()
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueIndex() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            int r0 = r0.getCurrentQueueIndex()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueItemCount() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.getItemCount()
            return r0
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public com.apple.android.music.playback.queue.PlaybackQueueManager getPlaybackQueueManager() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueRepeatableItemCount() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.getRepeatableItemCount()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getPlaybackRate() {
            r0 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackState() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            int r0 = r0.getCurrentPlaybackState()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy getPlaybackStoreConfiguration() {
            r1 = this;
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy$Companion r0 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.Companion
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r1.playerContext
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r1 = r0.with(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean getQueueHasMultipleContainers() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.getQueueHasMultipleContainers()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getQueueItems() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            java.util.List r0 = r0.getUpcomingItems()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getRepeatMode() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            int r0 = r0.getRepeatMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getSavedPlaybackPosition() {
            r2 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getShuffleMode() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            int r0 = r0.getShuffleMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.lang.String getSourceContainerTitle() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            java.lang.String r0 = r0.getSourceContainerTitle()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.player.PlaybackFormat getTargetedPlaybackFormat(long r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVideoHeight() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getVideoPixelAspectRatio() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVideoWidth() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getVocalAttenuationLevel() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVocalAttenuationMode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVocalAttenuationState() {
            r0 = this;
            r0 = 2
            return r0
    }

    public int getVolume() {
            r1 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1 = r1.castRemoteClient
            if (r1 == 0) goto L10
            float r1 = r1.getVolume()
            r0 = 1101004800(0x41a00000, float:20.0)
            float r1 = r1 * r0
            int r1 = java.lang.Math.round(r1)
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r6) {
            r5 = this;
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r5.listeners
            if (r0 == 0) goto L9
            int r1 = r6.what
            r0.size()
        L9:
            int r0 = r6.what
            r1 = 40
            r2 = 1
            if (r0 == r1) goto L264
            r1 = 41
            if (r0 == r1) goto L261
            switch(r0) {
                case 20: goto L241;
                case 21: goto L226;
                case 22: goto L209;
                case 23: goto L1d4;
                case 24: goto L1ac;
                case 25: goto L18b;
                case 26: goto L16d;
                case 27: goto L14f;
                case 28: goto L12e;
                case 29: goto Lcc;
                case 30: goto Lb5;
                case 31: goto L9a;
                case 32: goto L79;
                case 33: goto L5e;
                case 34: goto L43;
                case 35: goto L21;
                case 36: goto L19;
                default: goto L17;
            }
        L17:
            r5 = 0
            return r5
        L19:
            java.lang.Object r6 = r6.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r6 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r6
            r5.startRestoringFromRemoteQueue(r6)
            return r2
        L21:
            com.apple.android.music.playback.model.MediaPlayerException r0 = new com.apple.android.music.playback.model.MediaPlayerException
            java.lang.Object r6 = r6.obj
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            r1 = 9
            r0.<init>(r1, r6)
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r6 = r5.listeners
            java.util.Iterator r6 = r6.iterator()
        L32:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L42
            java.lang.Object r1 = r6.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            r1.onPlaybackError(r5, r0)
            goto L32
        L42:
            return r2
        L43:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r5.listeners
            java.util.Iterator r0 = r0.iterator()
        L49:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5d
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Object r3 = r6.obj
            com.apple.android.music.playback.queue.PlaybackModeContainer r3 = (com.apple.android.music.playback.queue.PlaybackModeContainer) r3
            r1.onPlaybackModeChanged(r5, r3)
            goto L49
        L5d:
            return r2
        L5e:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r5.listeners
            java.util.Iterator r0 = r0.iterator()
        L64:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L78
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Object r3 = r6.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext) r3
            r1.onReadyToAddContinuousProvider(r5, r3)
            goto L64
        L78:
            return r2
        L79:
            com.apple.android.music.playback.model.MediaPlayerException r0 = new com.apple.android.music.playback.model.MediaPlayerException
            java.lang.Object r6 = r6.obj
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            r1 = 7
            r0.<init>(r1, r6)
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r6 = r5.listeners
            java.util.Iterator r6 = r6.iterator()
        L89:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L99
            java.lang.Object r1 = r6.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            r1.onPlaybackError(r5, r0)
            goto L89
        L99:
            return r2
        L9a:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r5.listeners
            java.util.Iterator r0 = r0.iterator()
        La0:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb4
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Object r3 = r6.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemsAdded) r3
            r1.onPlaybackQueueItemsAdded(r5, r3)
            goto La0
        Lb4:
            return r2
        Lb5:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r6 = r5.listeners
            java.util.Iterator r6 = r6.iterator()
        Lbb:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r6.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            r0.onPlaybackStateUpdated(r5)
            goto Lbb
        Lcb:
            return r2
        Lcc:
            int r6 = r5.getRepeatMode()
            r0 = 2
            if (r6 != r0) goto L12d
            com.apple.android.music.playback.queue.PlaybackQueueManager r6 = r5.playbackQueueManager
            int r6 = r6.getCurrentIndex()
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r5.playbackQueueManager
            int r6 = r0.nextItemIndexForIndex(r6)
            r0 = -1
            if (r6 == r0) goto L12d
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r5.getCurrentItem()
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.getItem()
            r1.getTitle()
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r5.playbackQueueManager
            r1.setCurrentIndex(r6)
            com.apple.android.music.playback.model.PlayerQueueItem r6 = r5.getCurrentItem()
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            r1.getTitle()
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r5.playbackQueueManager
            java.util.List r1 = r1.getUpcomingItems()
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r3 = r5.listeners
            java.util.Iterator r3 = r3.iterator()
        L109:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L11c
            java.lang.Object r4 = r3.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r4 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r4
            r4.onCurrentItemChanged(r5, r0, r6)
            r4.onPlaybackQueueChanged(r5, r1)
            goto L109
        L11c:
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r6 = r5.castRemoteClient
            r6.setPlayWhenReady(r2)
            com.apple.android.music.playback.queue.PlaybackQueueManager r6 = r5.playbackQueueManager
            r6.getCurrentIndex()
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r6 = r5.castRemoteClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r5 = r5.playbackQueueManager
            r6.replaceRemoteQueue(r5)
        L12d:
            return r2
        L12e:
            com.apple.android.music.playback.model.MediaPlayerException r0 = new com.apple.android.music.playback.model.MediaPlayerException
            java.lang.Object r6 = r6.obj
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            r1 = 5
            r0.<init>(r1, r6)
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r6 = r5.listeners
            java.util.Iterator r6 = r6.iterator()
        L13e:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L14e
            java.lang.Object r1 = r6.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            r1.onPlaybackError(r5, r0)
            goto L13e
        L14e:
            return r2
        L14f:
            r5.getRepeatMode()
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r6 = r5.listeners
            java.util.Iterator r6 = r6.iterator()
        L158:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L16c
            java.lang.Object r0 = r6.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            int r1 = r5.getRepeatMode()
            r0.onPlaybackRepeatModeChanged(r5, r1)
            goto L158
        L16c:
            return r2
        L16d:
            r5.getShuffleMode()
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r6 = r5.listeners
            java.util.Iterator r6 = r6.iterator()
        L176:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L18a
            java.lang.Object r0 = r6.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            int r1 = r5.getShuffleMode()
            r0.onPlaybackShuffleModeChanged(r5, r1)
            goto L176
        L18a:
            return r2
        L18b:
            com.apple.android.music.playback.model.MediaPlayerException r0 = new com.apple.android.music.playback.model.MediaPlayerException
            java.lang.Object r6 = r6.obj
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            r1 = 3
            r0.<init>(r1, r6)
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r6 = r5.listeners
            java.util.Iterator r6 = r6.iterator()
        L19b:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L1ab
            java.lang.Object r1 = r6.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            r1.onPlaybackError(r5, r0)
            goto L19b
        L1ab:
            return r2
        L1ac:
            com.apple.android.music.playback.model.PlayerQueueItem r6 = r5.getCurrentItem()
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r6.getItem()
            r0.getTitle()
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r5.listeners
            java.util.Iterator r0 = r0.iterator()
        L1bd:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1d3
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r3 = r5.castRemoteClient
            long r3 = r3.getCurrentPosition()
            r1.onItemEnded(r5, r6, r3)
            goto L1bd
        L1d3:
            return r2
        L1d4:
            int r0 = r6.arg1
            int r6 = r6.arg2
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r5.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r1.getItemAtIndex(r0)
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r5.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r1 = r1.getItemAtIndex(r6)
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r5.playbackQueueManager
            r3.setCurrentIndex(r6)
            com.apple.android.music.playback.queue.PlaybackQueueManager r6 = r5.playbackQueueManager
            java.util.List r6 = r6.getUpcomingItems()
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r3 = r5.listeners
            java.util.Iterator r3 = r3.iterator()
        L1f5:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L208
            java.lang.Object r4 = r3.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r4 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r4
            r4.onCurrentItemChanged(r5, r0, r1)
            r4.onPlaybackQueueChanged(r5, r6)
            goto L1f5
        L208:
            return r2
        L209:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r6 = r5.listeners
            java.util.Iterator r6 = r6.iterator()
        L20f:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L225
            java.lang.Object r0 = r6.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1 = r5.castRemoteClient
            boolean r1 = r1.isBuffering()
            r0.onBufferingStateChanged(r5, r1)
            goto L20f
        L225:
            return r2
        L226:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r5.listeners
            java.util.Iterator r0 = r0.iterator()
        L22c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L240
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            int r3 = r6.arg1
            int r4 = r6.arg2
            r1.onPlaybackStateChanged(r5, r3, r4)
            goto L22c
        L240:
            return r2
        L241:
            com.apple.android.music.playback.queue.PlaybackQueueManager r6 = r5.playbackQueueManager
            java.util.List r6 = r6.getUpcomingItems()
            r6.size()
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r5.listeners
            java.util.Iterator r0 = r0.iterator()
        L250:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L260
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            r1.onPlaybackQueueChanged(r5, r6)
            goto L250
        L260:
            return r2
        L261:
            r5.restoreInternal()
        L264:
            return r2
    }

    public boolean isAssistantQueue() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            boolean r0 = r0.isAssistantQueue()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean isBuffering() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            boolean r0 = r0.isBuffering()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean isLiveStream() {
            r0 = this;
            boolean r0 = r0.isHlsLiveRadio()
            return r0
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public boolean isLiveStreaming() {
            r0 = this;
            boolean r0 = r0.isLiveStream()
            return r0
    }

    public boolean isMute() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            if (r0 == 0) goto L9
            boolean r0 = r0.isMute()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void moveQueueItemWithId(long r1, long r3, int r5) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.moveItemWithId(r1, r3, r5)
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyBuffering() {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 22
            r1.sendEmptyMessage(r0)
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyCurrentItemChanged(int r2, int r3) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 23
            android.os.Message r1 = r1.obtainMessage(r0, r2, r3)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyError(int r2, java.lang.String r3) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException
            r0.<init>(r3, r2)
            r2 = 28
            android.os.Message r1 = r1.obtainMessage(r2, r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyInitComplete() {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 41
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyPlaybackStateChanged(int r2, int r3) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 21
            android.os.Message r1 = r1.obtainMessage(r0, r2, r3)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyPlaybackStatusUpdated() {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 30
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyRequiresQueueOverwrite() {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 35
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    public void onSessionSuspended() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            r0.onSessionSuspended()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void pause() {
            r1 = this;
            int r0 = r1.pauseReason
            if (r0 != 0) goto La
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1 = r1.castRemoteClient
            r1.pause()
            return
        La:
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r1.castRemoteClient
            r0.stop()
            r0 = 0
            r1.pauseReason = r0
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void play() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            r0.play()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2) {
            r1 = this;
            r0 = 0
            r1.prepare(r2, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, int r3, boolean r4) {
            r1 = this;
            r0 = -1
            r1.prepare(r2, r3, r4, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, int r3, boolean r4, int r5) {
            r1 = this;
            int r5 = r2.getContainerType()
            r0 = 3
            if (r5 != r0) goto L15
            r3 = r2
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider) r3
            r5 = 10
            r3.setMinItemsToMaintain(r5)
            java.lang.String r5 = "chromecast"
            r3.setDeviceForwarded(r5)
            r3 = 1
        L15:
            int r5 = r2.getContainerType()
            r0 = 6
            if (r5 != r0) goto L1d
            r3 = 2
        L1d:
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r5 = r1.castRemoteClient
            r5.setPlayWhenReady(r4)
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.playbackQueueManager
            r1.addItems(r2, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, boolean r3) {
            r1 = this;
            r0 = 1
            r1.prepare(r2, r0, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void release() {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r2.castRemoteClient
            r0.release()
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController$CastLocalQueueListener r1 = r2.castLocalQueueListener
            r0.removeListener(r1)
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            r0.release()
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r2 = r2.listeners
            r2.clear()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeListener(com.apple.android.music.playback.controller.MediaPlayerController.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r0.listeners
            r0.remove(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            r0 = this;
            r1.getId()
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.removeProvider(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeQueueItemWithId(long r1) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.removeItemWithId(r1)
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void restoreFromRemoteQueue(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 36
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void restoreState(boolean r1, boolean r2) {
            r0 = this;
            android.os.Handler r0 = r0.controllerHandler
            r1 = 41
            r0.sendEmptyMessage(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void seekToPosition(long r1) {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            r0.seekToPosition(r1)
            return
    }

    public void sendBag() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            r0.sendBag()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setContinuousPlaybackState(boolean r2) {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            r0.setContinuousPlaybackState(r2)
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1 = r1.castRemoteClient
            r1.setContinuousPlayback(r2)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setCrossFadeDuration(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setCrossFadeState(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setItemPositionProvider(com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r1) {
            r0 = this;
            return
    }

    public void setLyricsDisplayed(boolean r1) {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            r0.setLyricsDisplayed(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setMediaAssetCacheUpdateWhenReady() {
            r0 = this;
            return
    }

    public void setMute(boolean r1) {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            if (r0 == 0) goto L7
            r0.setMute(r1)
        L7:
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setPauseReason(int r1) {
            r0 = this;
            r0.pauseReason = r1
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setQueueUpcomingItemsMaxCount(int r1) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.setUpcomingItemsMaxCount(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setRadioLikeState(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setRepeatMode(int r2) {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            r0.setRepeatMode(r2)
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r1.castRemoteClient
            r0.setRepeatMode(r2)
            android.os.Handler r1 = r1.controllerHandler
            r2 = 27
            r1.sendEmptyMessage(r2)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setShuffleMode(int r1) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.setShuffleMode(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setTimedTextOutputHandler(com.apple.android.music.playback.player.TimedTextOutput r1, android.os.Handler r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setTimedTextTrackSelection(com.apple.android.music.playback.model.MediaPlayerTrackInfo r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVideoOutputSurface(android.view.Surface r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVocalAttenuationLevel(float r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVocalAttenuationMode(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVolume(java.lang.Float r1) {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            if (r0 == 0) goto Lb
            float r1 = r1.floatValue()
            r0.setVolume(r1)
        Lb:
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToNextItem() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            r0.skipToNextItem()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToPreviousItem() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r0.castRemoteClient
            r0.skipToPreviousItem()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToQueueItemWithId(long r2) {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            r0.indexOfId(r2)
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r2 = r0.indexOfId(r2)
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r1.playbackQueueManager
            r3.setCurrentIndex(r2)
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1 = r1.castRemoteClient
            r1.skipToItemAtIndex(r2)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void stop() {
            r1 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = r1.castRemoteClient
            r0.stop()
            r0 = 0
            r1.pauseReason = r0
            return
    }
}
