package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BasePlaybackQueueItemProvider implements com.apple.android.music.playback.queue.PlaybackQueueItemProvider, android.os.Handler.Callback {
    protected static final int MESSAGE_NOTIFY_ERROR = 2;
    protected static final int MESSAGE_NOTIFY_ITEMS_CHANGED = 3;
    protected static final int MESSAGE_NOTIFY_ITEM_METADATA_CHANGED = 4;
    protected static final int MESSAGE_NOTIFY_PREPARED = 1;
    private static final java.lang.String TAG = "BasePlaybackQueueItemProvider";
    private static final long serialVersionUID = 4;
    protected java.util.concurrent.ExecutorService backgroundExecutorService;
    private com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext cancellationContext;
    protected java.lang.String containerTitle;
    protected android.os.Handler eventHandler;
    protected int globalShuffleMode;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    protected int f45792id;
    protected int insertionNotificationMode;
    protected boolean isMirroringRemoteQueue;
    protected com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener listener;
    protected java.lang.String playActivityFeatureName;
    protected com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager;
    protected com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    protected java.lang.String playlistVersionHash;
    protected java.lang.String recommendationId;
    protected int removedTracksCount;
    protected int shuffleMode;
    protected int startItemIndex;

    /* JADX INFO: compiled from: MusicApp */
    public static class BaseCancellationContext implements com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext {
        boolean isCanceled;

        public BaseCancellationContext() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.isCanceled = r0
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext
        public void cancel() {
                r1 = this;
                r0 = 1
                r1.isCanceled = r0
                return
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext
        public boolean isCanceled() {
                r0 = this;
                boolean r0 = r0.isCanceled
                return r0
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext
        public void reset() {
                r1 = this;
                r0 = 0
                r1.isCanceled = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class PrepareTask implements java.lang.Runnable {
        final /* synthetic */ com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider this$0;

        public PrepareTask(com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r2 = this;
                com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider r0 = r2.this$0     // Catch: java.lang.Exception -> L6
                r0.prepareInternal()     // Catch: java.lang.Exception -> L6
                return
            L6:
                r0 = move-exception
                r0.toString()
                com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider r2 = r2.this$0
                android.os.Handler r2 = r2.eventHandler
                r1 = 2
                android.os.Message r2 = r2.obtainMessage(r1, r0)
                r2.sendToTarget()
                return
        }
    }

    public BasePlaybackQueueItemProvider() {
            r1 = this;
            r0 = -1
            r1.<init>(r0)
            return
    }

    public BasePlaybackQueueItemProvider(int r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.isMirroringRemoteQueue = r0
            r1.startItemIndex = r2
            r1.shuffleMode = r0
            r2 = -1
            r1.globalShuffleMode = r2
            r1.f45792id = r2
            return
    }

    public BasePlaybackQueueItemProvider(android.os.Parcel r4) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.isMirroringRemoteQueue = r0
            int r1 = r4.readInt()
            r3.f45792id = r1
            int r1 = r4.readInt()
            r3.startItemIndex = r1
            int r1 = r4.readInt()
            r3.shuffleMode = r1
            int r1 = r4.readInt()
            r3.globalShuffleMode = r1
            java.lang.String r1 = r4.readString()
            r3.playActivityFeatureName = r1
            java.lang.String r1 = r4.readString()
            r3.recommendationId = r1
            java.lang.String r1 = r4.readString()
            r3.playlistVersionHash = r1
            int r1 = r4.readInt()
            r2 = 1
            if (r1 != r2) goto L38
            r0 = r2
        L38:
            r3.isMirroringRemoteQueue = r0
            java.lang.String r0 = r4.readString()
            r3.containerTitle = r0
            int r4 = r4.readInt()
            r3.removedTracksCount = r4
            return
    }

    private static int convertContainerType(int r0) {
            switch(r0) {
                case 1: goto Ld;
                case 2: goto Lb;
                case 3: goto L9;
                case 4: goto L7;
                case 5: goto L5;
                case 6: goto L9;
                default: goto L3;
            }
        L3:
            r0 = 0
            return r0
        L5:
            r0 = 5
            return r0
        L7:
            r0 = 4
            return r0
        L9:
            r0 = 1
            return r0
        Lb:
            r0 = 2
            return r0
        Ld:
            r0 = 3
            return r0
    }

    public static int convertContainerTypeToMediaContainerType(int r1) {
            r0 = 3
            if (r1 == r0) goto Ld
            r0 = 4
            if (r1 == r0) goto Lb
            r0 = 5
            if (r1 == r0) goto Ld
            r1 = 0
            return r1
        Lb:
            r1 = 2
            return r1
        Ld:
            r1 = 1
            return r1
    }

    private static int convertItemType(int r1) {
            r0 = 3
            if (r1 == r0) goto L14
            r0 = 4
            if (r1 == r0) goto L11
            r0 = 5
            if (r1 == r0) goto Le
            r0 = 6
            if (r1 == r0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 8
            return r1
        L11:
            r1 = 11
            return r1
        L14:
            r1 = 10
            return r1
    }

    private static int convertMediaType(int r1) {
            r0 = 2
            if (r1 == r0) goto L11
            r0 = 3
            if (r1 == r0) goto L11
            r0 = 4
            if (r1 == r0) goto L11
            r0 = 6
            if (r1 == r0) goto L11
            r0 = 7
            if (r1 == r0) goto L11
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }

    private boolean isDownloaded(com.apple.android.music.playback.model.PlayerMediaItem r3) {
            r2 = this;
            java.lang.String r2 = r3.getDownloadMediaAssetUrl()
            r3 = 0
            if (r2 == 0) goto L38
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Le
            goto L38
        Le:
            android.net.Uri r2 = android.net.Uri.parse(r2)
            boolean r0 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r2)
            if (r0 != 0) goto L19
            return r3
        L19:
            java.io.File r0 = new java.io.File
            java.lang.String r1 = r2.getPath()
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L2c
            r2.getPath()
            return r3
        L2c:
            boolean r0 = r0.canRead()
            if (r0 != 0) goto L36
            r2.getPath()
            return r3
        L36:
            r2 = 1
            return r2
        L38:
            return r3
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean canAddToPlaybackQueue(int r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean canSetRadioLikeStateForIndex(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext cancellationContext() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r0 = r1.cancellationContext
            if (r0 != 0) goto Lb
            com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider$BaseCancellationContext r0 = new com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider$BaseCancellationContext
            r0.<init>()
            r1.cancellationContext = r0
        Lb:
            return r0
    }

    public com.apple.android.music.playback.model.ErrorConditionException createMusicKitError(com.apple.android.music.playback.model.MusicKitError r3) {
            r2 = this;
            r2 = 0
            if (r3 != 0) goto Lb
            com.apple.android.music.playback.model.ErrorConditionException r3 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r0 = "Unknown musicKit Error"
            r3.<init>(r0, r2)
            return r3
        Lb:
            com.apple.android.music.playback.model.MusicKitErrorType r0 = r3.getErrorType()
            java.util.Objects.toString(r0)
            r3.getTitle()
            r3.getMessage()
            com.apple.android.music.playback.model.MusicKitErrorType r0 = r3.getErrorType()
            com.apple.android.music.playback.model.MusicKitErrorType r1 = com.apple.android.music.playback.model.MusicKitErrorType.INVALID_MUT
            if (r0 != r1) goto L2c
            com.apple.android.music.playback.model.ErrorConditionException r2 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r3 = r3.getMessage()
            r0 = 2034(0x7f2, float:2.85E-42)
            r2.<init>(r3, r0)
            return r2
        L2c:
            com.apple.android.music.playback.model.MusicKitErrorType r0 = r3.getErrorType()
            com.apple.android.music.playback.model.MusicKitErrorType r1 = com.apple.android.music.playback.model.MusicKitErrorType.INVALID_SUBSCRIPTION
            if (r0 != r1) goto L40
            com.apple.android.music.playback.model.ErrorConditionException r2 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r3 = r3.getMessage()
            r0 = 3063(0xbf7, float:4.292E-42)
            r2.<init>(r3, r0)
            return r2
        L40:
            com.apple.android.music.playback.model.ErrorConditionException r0 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r3 = r3.getMessage()
            r0.<init>(r3, r2)
            return r0
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void didMoveItem(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void didRemoveItem(int r1) {
            r0 = this;
            int r1 = r0.removedTracksCount
            int r1 = r1 + 1
            r0.removedTracksCount = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerArtworkToken() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerCloudLibraryUniversalId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerHashId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerTitle() {
            r0 = this;
            java.lang.String r0 = r0.containerTitle
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getCurrentIndex() {
            r1 = this;
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Not implemented"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getFeatureName() {
            r0 = this;
            java.lang.String r0 = r0.playActivityFeatureName
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getGlobalShuffleMode() {
            r0 = this;
            int r0 = r0.globalShuffleMode
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getId() {
            r0 = this;
            int r0 = r0.f45792id
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getInsertionNotificationMode() {
            r0 = this;
            r0 = 2
            return r0
    }

    public int getRemovedTracksCount() {
            r0 = this;
            int r0 = r0.removedTracksCount
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getShuffleMode() {
            r0 = this;
            int r0 = r0.shuffleMode
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getStartItemIndex() {
            r0 = this;
            int r0 = r0.startItemIndex
            return r0
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r5) {
            r4 = this;
            int r0 = r5.what
            r1 = 1
            if (r0 == r1) goto L4a
            r2 = 2
            if (r0 == r2) goto L2e
            r2 = 3
            if (r0 == r2) goto L1a
            r2 = 4
            if (r0 == r2) goto L10
            r4 = 0
            return r4
        L10:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener r0 = r4.listener
            if (r0 == 0) goto L19
            int r5 = r5.arg1
            r0.onProviderItemMetadataChanged(r4, r5)
        L19:
            return r1
        L1a:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener r0 = r4.listener
            if (r0 == 0) goto L2d
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType[] r2 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.values()
            int r3 = r5.arg1
            r2 = r2[r3]
            java.lang.Object r5 = r5.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ProviderItemsUpdate r5 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ProviderItemsUpdate) r5
            r0.onProviderItemsChanged(r4, r2, r5)
        L2d:
            return r1
        L2e:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener r0 = r4.listener
            if (r0 == 0) goto L49
            java.lang.Object r0 = r5.obj
            boolean r2 = r0 instanceof java.io.IOException
            if (r2 == 0) goto L3b
            java.io.IOException r0 = (java.io.IOException) r0
            goto L44
        L3b:
            java.io.IOException r0 = new java.io.IOException
            java.lang.Object r5 = r5.obj
            java.lang.Exception r5 = (java.lang.Exception) r5
            r0.<init>(r5)
        L44:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener r5 = r4.listener
            r5.onProviderError(r4, r0)
        L49:
            return r1
        L4a:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener r5 = r4.listener
            if (r5 == 0) goto L51
            r5.onProviderPrepared(r4)
        L51:
            return r1
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isDynamic() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isMirroringRemoteQueue() {
            r0 = this;
            boolean r0 = r0.isMirroringRemoteQueue
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isPartial() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract void listenForEntityChangeNotifications();

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r6, int r7) {
            r5 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r7 = r5.getItemAtIndex(r7)
            if (r7 == 0) goto L9b
            java.lang.String r0 = r5.playActivityFeatureName
            r6.featureName(r0)
            long r0 = r7.getDuration()
            r6.itemDuration(r0)
            java.lang.String r0 = r5.recommendationId
            r6.recommendationId(r0)
            int r0 = r5.getContainerType()
            java.lang.String r1 = r5.playlistVersionHash
            r6.playlistVersionHash(r1)
            int r1 = r7.getPlaybackEndpointType()
            r2 = 1
            if (r1 != r2) goto L32
            java.lang.String r1 = r7.getPlaybackStoreId()
            long r3 = java.lang.Long.parseLong(r1)
            r6.itemPurchaseId(r3)
        L32:
            int r0 = convertContainerType(r0)
            r6.containerType(r0)
            int r0 = r7.getType()
            if (r0 != r2) goto L5b
            int r1 = r7.getPlaybackEndpointType()
            r3 = 2
            if (r1 != r3) goto L5b
            java.lang.String r1 = r7.getSubscriptionStoreId()
            if (r1 == 0) goto L56
            java.lang.String r1 = r7.getSubscriptionStoreId()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L5b
        L56:
            r1 = 0
            r6.itemType(r1)
            goto L62
        L5b:
            int r1 = convertItemType(r0)
            r6.itemType(r1)
        L62:
            if (r0 != 0) goto L70
            boolean r7 = r7.isMediaKindVideo()
            if (r7 == 0) goto L70
            r7 = 3
            int r7 = convertMediaType(r7)
            goto L74
        L70:
            int r7 = convertMediaType(r0)
        L74:
            r6.itemMediaType(r7)
            com.apple.android.music.playback.queue.PlaybackQueueManager r7 = r5.playbackQueueManager
            int r7 = r7.getShuffleMode()
            r6.setPlayModeForShuffle(r7)
            com.apple.android.music.playback.queue.PlaybackQueueManager r7 = r5.playbackQueueManager
            int r7 = r7.getRepeatMode()
            r6.setPlayModeForRepeat(r7)
            com.apple.android.music.playback.queue.PlaybackQueueManager r7 = r5.playbackQueueManager
            int r7 = r7.getContinuousPlaybackMode()
            r6.setPlayModeForContinuousPlayback(r7)
            com.apple.android.music.playback.player.MediaPlayerContext r5 = r5.playerContext
            int r5 = r5.getPreferredVariant(r2)
            r6.audioVariantIndex(r5)
        L9b:
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.player.MediaPlayerContext r2, java.util.concurrent.ExecutorService r3, android.os.Handler r4, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener r5) {
            r0 = this;
            r0.playbackQueueManager = r1
            r0.playerContext = r2
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = r4.getLooper()
            r1.<init>(r2, r0)
            r0.eventHandler = r1
            r0.listener = r5
            r0.backgroundExecutorService = r3
            com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider$PrepareTask r1 = new com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider$PrepareTask
            r1.<init>(r0)
            r3.submit(r1)
            return
    }

    public abstract void prepareInternal() throws java.lang.Exception;

    @Override // java.io.Externalizable
    public void readExternal(java.io.ObjectInput r2) throws java.io.IOException, java.lang.ClassNotFoundException {
            r1 = this;
            int r0 = r2.readInt()
            r1.f45792id = r0
            int r0 = r2.readInt()
            r1.startItemIndex = r0
            int r0 = r2.readInt()
            r1.shuffleMode = r0
            int r0 = r2.readInt()
            r1.globalShuffleMode = r0
            java.lang.Object r0 = r2.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r1.playActivityFeatureName = r0
            java.lang.Object r0 = r2.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r1.recommendationId = r0
            java.lang.Object r0 = r2.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r1.playlistVersionHash = r0
            boolean r0 = r2.readBoolean()
            r1.isMirroringRemoteQueue = r0
            java.lang.Object r0 = r2.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r1.containerTitle = r0
            int r2 = r2.readInt()
            r1.removedTracksCount = r2
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean r1) {
            r0 = this;
            r1 = 0
            r0.listener = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setCancellationContext(com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r1) {
            r0 = this;
            r0.cancellationContext = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setCurrentIndex(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setGlobalShuffleMode(int r1) {
            r0 = this;
            r0.globalShuffleMode = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setId(int r1) {
            r0 = this;
            r0.f45792id = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setRadioLikeStateForIndex(int r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setShuffleMode(int r1) {
            r0 = this;
            r0.shuffleMode = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setStartItemIndex(int r1) {
            r0 = this;
            r0.startItemIndex = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void updatePlaybackMetadataForIndex(int r1, java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r2) {
            r0 = this;
            return
    }

    @Override // java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r2) throws java.io.IOException {
            r1 = this;
            int r0 = r1.f45792id
            r2.writeInt(r0)
            int r0 = r1.startItemIndex
            r2.writeInt(r0)
            int r0 = r1.shuffleMode
            r2.writeInt(r0)
            int r0 = r1.globalShuffleMode
            r2.writeInt(r0)
            java.lang.String r0 = r1.playActivityFeatureName
            r2.writeObject(r0)
            java.lang.String r0 = r1.recommendationId
            r2.writeObject(r0)
            java.lang.String r0 = r1.playlistVersionHash
            r2.writeObject(r0)
            boolean r0 = r1.isMirroringRemoteQueue
            r2.writeBoolean(r0)
            java.lang.String r0 = r1.containerTitle
            r2.writeObject(r0)
            int r1 = r1.removedTracksCount
            r2.writeInt(r1)
            return
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.f45792id
            r1.writeInt(r2)
            int r2 = r0.startItemIndex
            r1.writeInt(r2)
            int r2 = r0.shuffleMode
            r1.writeInt(r2)
            int r2 = r0.globalShuffleMode
            r1.writeInt(r2)
            java.lang.String r2 = r0.playActivityFeatureName
            r1.writeString(r2)
            java.lang.String r2 = r0.recommendationId
            r1.writeString(r2)
            java.lang.String r2 = r0.playlistVersionHash
            r1.writeString(r2)
            boolean r2 = r0.isMirroringRemoteQueue
            r1.writeInt(r2)
            java.lang.String r2 = r0.containerTitle
            r1.writeString(r2)
            int r0 = r0.removedTracksCount
            r1.writeInt(r0)
            return
    }
}
