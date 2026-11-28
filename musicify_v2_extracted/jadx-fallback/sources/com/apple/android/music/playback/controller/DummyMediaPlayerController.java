package com.apple.android.music.playback.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J \u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0007H\u0016J(\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J \u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u000eH\u0016J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u000eH\u0016J\u0010\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u000eH\u0016J\u0010\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u000eH\u0016J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u000eH\u0016J\u0010\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u000eH\u0016J\u0010\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u000202H\u0016J\u0012\u00103\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u001c\u00106\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010;\u001a\u00020\u00052\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0012\u0010>\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u0010\u0010A\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u000eH\u0016J\u0010\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0007H\u0016J\b\u0010E\u001a\u00020\u000eH\u0016J\b\u0010F\u001a\u00020\u000eH\u0016J\b\u0010G\u001a\u00020\u0017H\u0016J\b\u0010H\u001a\u00020\u0017H\u0016J\b\u0010I\u001a\u00020\u0017H\u0016J\b\u0010J\u001a\u00020\u0017H\u0016J\u000e\u0010K\u001a\b\u0012\u0004\u0012\u00020=0LH\u0016J\n\u0010M\u001a\u0004\u0018\u00010NH\u0016J\b\u0010O\u001a\u00020\u000eH\u0016J\b\u0010P\u001a\u00020\u000eH\u0016J\b\u0010Q\u001a\u00020\u000eH\u0016J\n\u0010R\u001a\u0004\u0018\u00010SH\u0016J\b\u0010T\u001a\u00020\u0017H\u0016J\n\u0010U\u001a\u0004\u0018\u00010SH\u0016J\n\u0010V\u001a\u0004\u0018\u00010SH\u0016J\b\u0010W\u001a\u00020\u000eH\u0016J\b\u0010X\u001a\u00020\u000eH\u0016J\n\u0010Y\u001a\u0004\u0018\u00010SH\u0016J\b\u0010Z\u001a\u00020\u0007H\u0016J\u0010\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u000eH\u0016J\u000e\u0010]\u001a\b\u0012\u0004\u0012\u00020N0^H\u0016J\u000e\u0010_\u001a\b\u0012\u0004\u0012\u00020N0^H\u0016J\b\u0010`\u001a\u00020\u0007H\u0016J\b\u0010a\u001a\u000202H\u0016J\b\u0010b\u001a\u00020\u0007H\u0016J\b\u0010c\u001a\u00020\u000eH\u0016J\b\u0010d\u001a\u00020\u000eH\u0016J\b\u0010e\u001a\u00020\u000eH\u0016J\b\u0010f\u001a\u00020\u000eH\u0016J\b\u0010g\u001a\u00020\u000eH\u0016J\b\u0010h\u001a\u000202H\u0016J\b\u0010i\u001a\u00020\u000eH\u0016J\b\u0010j\u001a\u00020\u000eH\u0016J\b\u0010k\u001a\u00020\u000eH\u0016J\b\u0010l\u001a\u00020\u000eH\u0016J\b\u0010m\u001a\u000202H\u0016J\b\u0010n\u001a\u00020\u000eH\u0016J\b\u0010o\u001a\u00020\u0007H\u0016J\b\u0010p\u001a\u00020\u0007H\u0016J\b\u0010q\u001a\u00020\u0007H\u0016J\b\u0010r\u001a\u00020\u0007H\u0016J\b\u0010s\u001a\u00020\u0007H\u0016J\b\u0010t\u001a\u00020\u0007H\u0016J\b\u0010u\u001a\u00020\u0007H\u0016J\b\u0010v\u001a\u00020\u0007H\u0016J\b\u0010w\u001a\u00020\u0007H\u0016J\b\u0010x\u001a\u00020\u0007H\u0016J\b\u0010y\u001a\u00020\u0007H\u0016J\b\u0010z\u001a\u00020\u0007H\u0016J\b\u0010{\u001a\u00020\u0007H\u0016J\b\u0010|\u001a\u00020}H\u0016J\u0010\u0010~\u001a\u00020}2\u0006\u0010\u007f\u001a\u00020\u0017H\u0016J\f\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0016J\u0013\u0010\u0082\u0001\u001a\u00020\u00052\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0016J\u0013\u0010\u0085\u0001\u001a\u00020\u00052\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0016J\t\u0010\u0086\u0001\u001a\u00020\u0005H\u0016J\t\u0010\u0087\u0001\u001a\u00020\u0005H\u0016J\u0012\u0010\u0088\u0001\u001a\u00020\u00052\u0007\u0010\u0089\u0001\u001a\u000202H\u0016¨\u0006\u008a\u0001"}, d2 = {"Lcom/apple/android/music/playback/controller/DummyMediaPlayerController;", "Lcom/apple/android/music/playback/controller/MediaPlayerController;", "<init>", "()V", "restoreState", "", "requestLease", "", "block", "prepare", "queueProvider", "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;", "playWhenReady", "playbackQueueInsertionType", "", "startPlaybackPosition", "play", "pause", "setPauseReason", "pauseReason", "stop", "seekToPosition", "position", "", "skipToPreviousItem", "skipToNextItem", "skipToQueueItemWithId", "playbackQueueId", "addQueueItems", "insertionType", "clearQueueSection", "removeProvider", "providerToRemove", "removeQueueItemWithId", "moveQueueItemWithId", "sourcePlaybackQueueId", "targetPlaybackQueueId", "moveTargetType", "setRepeatMode", "repeatMode", "setShuffleMode", "shuffleMode", "setCrossFadeState", "crossFadeState", "setCrossFadeDuration", "crossFadeDuration", "setVocalAttenuationMode", "vocalAttenuationState", "setVocalAttenuationLevel", "attenuationLevel", "", "setVideoOutputSurface", "videoOutputSurface", "Landroid/view/Surface;", "setTimedTextOutputHandler", "timedTextOutput", "Lcom/apple/android/music/playback/player/TimedTextOutput;", "handler", "Landroid/os/Handler;", "setTimedTextTrackSelection", "trackSelection", "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "setItemPositionProvider", "itemPositionProvider", "Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;", "setRadioLikeState", "radioLikeState", "setContinuousPlaybackState", "enabled", "getContinuousPlaybackState", "getPlaybackState", "getCurrentPosition", "getSavedPlaybackPosition", "getBufferedPosition", "getDuration", "getAvailableTracks", "", "getCurrentItem", "Lcom/apple/android/music/playback/model/PlayerQueueItem;", "getPlaybackQueueIndex", "getPlaybackQueueItemCount", "getPlaybackQueueRepeatableItemCount", "getCurrentContainerStoreId", "", "getCurrentContainerPersistentId", "getContainerArtworkToken", "getCurrentContainerHashId", "getCurrentContainerType", "getCurrentContainerIndex", "getSourceContainerTitle", "getQueueHasMultipleContainers", "setQueueUpcomingItemsMaxCount", "maxCount", "getAllQueueItems", "", "getQueueItems", "isBuffering", "getPlaybackRate", "isLiveStream", "getRepeatMode", "getShuffleMode", "getCrossFadeMode", "getCrossFadeState", "getCrossFadeDuration", "getVocalAttenuationLevel", "getVocalAttenuationMode", "getVocalAttenuationState", "getVideoWidth", "getVideoHeight", "getVideoPixelAspectRatio", "getAudioVariant", "canSkipToNextItem", "canSkipToPreviousItem", "canSkipToQueueItem", "canSeek", "canSetRepeatMode", "canSetShuffleMode", "canSetContinuousPlaybackMode", "canSetCrossFadeMode", "canAppendToPlaybackQueue", "canPrependToPlaybackQueue", "canAddToQueueSection", "canEditPlaybackQueue", "canSetRadioLikeState", "getCurrentPlaybackFormat", "Lcom/apple/android/music/playback/player/PlaybackFormat;", "getTargetedPlaybackFormat", "itemSubscriptionId", "getPlaybackStoreConfiguration", "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;", "addListener", "listener", "Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;", "removeListener", "setMediaAssetCacheUpdateWhenReady", "release", "setVolume", "newVolume", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DummyMediaPlayerController implements com.apple.android.music.playback.controller.MediaPlayerController {
    public DummyMediaPlayerController() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void addListener(com.apple.android.music.playback.controller.MediaPlayerController.Listener r1) {
            r0 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void addQueueItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2) {
            r0 = this;
            java.lang.String r0 = "queueProvider"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canAddToQueueSection() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canAppendToPlaybackQueue() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canEditPlaybackQueue() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canPrependToPlaybackQueue() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSeek() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetContinuousPlaybackMode() {
            r0 = this;
            r0 = 0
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
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetShuffleMode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToNextItem() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToPreviousItem() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToQueueItem() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void clearQueueSection() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getAllQueueItems() {
            r0 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getAudioVariant() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> getAvailableTracks() {
            r0 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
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
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getContinuousPlaybackState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeDuration() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeMode() {
            r0 = this;
            r0 = 0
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
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCurrentContainerIndex() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getCurrentContainerPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.lang.String getCurrentContainerStoreId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCurrentContainerType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.model.PlayerQueueItem getCurrentItem() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.player.PlaybackFormat getCurrentPlaybackFormat() {
            r0 = this;
            com.apple.android.music.playback.player.PlaybackFormat$Builder r0 = new com.apple.android.music.playback.player.PlaybackFormat$Builder
            r0.<init>()
            com.apple.android.music.playback.player.PlaybackFormat r0 = r0.build()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getCurrentPosition() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getDuration() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueIndex() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueItemCount() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueRepeatableItemCount() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getPlaybackRate() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackState() {
            r0 = this;
            r0 = 3
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy getPlaybackStoreConfiguration() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean getQueueHasMultipleContainers() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getQueueItems() {
            r0 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getRepeatMode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getSavedPlaybackPosition() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getShuffleMode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.lang.String getSourceContainerTitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.player.PlaybackFormat getTargetedPlaybackFormat(long r1) {
            r0 = this;
            com.apple.android.music.playback.player.PlaybackFormat$Builder r0 = new com.apple.android.music.playback.player.PlaybackFormat$Builder
            r0.<init>()
            com.apple.android.music.playback.player.PlaybackFormat r0 = r0.build()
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
            r0 = 3
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean isBuffering() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean isLiveStream() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void moveQueueItemWithId(long r1, long r3, int r5) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void pause() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void play() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            r0 = this;
            java.lang.String r0 = "queueProvider"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2, boolean r3) {
            r0 = this;
            java.lang.String r0 = "queueProvider"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2, boolean r3, int r4) {
            r0 = this;
            java.lang.String r0 = "queueProvider"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, boolean r2) {
            r0 = this;
            java.lang.String r0 = "queueProvider"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void release() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeListener(com.apple.android.music.playback.controller.MediaPlayerController.Listener r1) {
            r0 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeQueueItemWithId(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void restoreState(boolean r1, boolean r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void seekToPosition(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setContinuousPlaybackState(boolean r1) {
            r0 = this;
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

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setMediaAssetCacheUpdateWhenReady() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setPauseReason(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setQueueUpcomingItemsMaxCount(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setRadioLikeState(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setRepeatMode(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setShuffleMode(int r1) {
            r0 = this;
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

    public void setVolume(float r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public /* bridge */ /* synthetic */ void setVolume(java.lang.Float r1) {
            r0 = this;
            float r1 = r1.floatValue()
            r0.setVolume(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToNextItem() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToPreviousItem() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToQueueItemWithId(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void stop() {
            r0 = this;
            return
    }
}
