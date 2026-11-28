package com.apple.android.music.playback.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaPlayerController {
    public static final long DURATION_UNKNOWN = -1;
    public static final int INDEX_UNSET = -1;
    public static final long POSITION_UNKNOWN = -1;

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        default void onAvailableTracksChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2) {
                r0 = this;
                return
        }

        void onBufferingStateChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, boolean r2);

        void onCurrentItemChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.PlayerQueueItem r2, com.apple.android.music.playback.model.PlayerQueueItem r3);

        default void onDeviceWithLowerSampleRate(int r1, int r2) {
                r0 = this;
                return
        }

        void onItemEnded(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.PlayerQueueItem r2, long r3);

        default void onMediaAssetCacheScanCompleted(com.apple.android.music.playback.model.MediaAssetCacheInfoList r1) {
                r0 = this;
                return
        }

        default void onMediaAssetCacheUpdated(com.apple.android.music.playback.model.MediaAssetCacheInfoList r1) {
                r0 = this;
                return
        }

        void onMetadataUpdated(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.PlayerQueueItem r2);

        default void onPerformanceDownloadCompleteEvent(java.lang.Object r1) {
                r0 = this;
                return
        }

        default void onPerformancePlayBackStartEvent(java.lang.Object r1) {
                r0 = this;
                return
        }

        default void onPerformancePlaybackErrorEvent(java.lang.Object r1) {
                r0 = this;
                return
        }

        default void onPerformancePlaybackSessionEvent(java.lang.Object r1) {
                r0 = this;
                return
        }

        default void onPlaybackAudioVariantChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, long r3, com.apple.android.music.playback.player.PlaybackFormat r5, com.apple.android.music.playback.player.PlaybackFormat r6) {
                r0 = this;
                return
        }

        default void onPlaybackCrossFadeModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2) {
                r0 = this;
                return
        }

        void onPlaybackError(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.MediaPlayerException r2);

        void onPlaybackModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2);

        void onPlaybackQueueChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r2);

        void onPlaybackQueueItemsAdded(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2);

        void onPlaybackRepeatModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2);

        void onPlaybackShuffleModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2);

        void onPlaybackStateChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2, int r3);

        void onPlaybackStateUpdated(com.apple.android.music.playback.controller.MediaPlayerController r1);

        void onPlayerStateRestored(com.apple.android.music.playback.controller.MediaPlayerController r1);

        default void onReadyToAddContinuousProvider(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2) {
                r0 = this;
                return
        }

        default void onRemoteSessionFullyLoaded(com.apple.android.music.playback.controller.MediaPlayerController r1) {
                r0 = this;
                return
        }

        default void onRemoteSessionJoined(com.apple.android.music.playback.controller.MediaPlayerController r1) {
                r0 = this;
                return
        }

        default void onSeekToPosition(com.apple.android.music.playback.controller.MediaPlayerController r1, java.lang.Long r2) {
                r0 = this;
                return
        }

        default void onVideoSizeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2, int r3, float r4) {
                r0 = this;
                return
        }
    }

    void addListener(com.apple.android.music.playback.controller.MediaPlayerController.Listener r1);

    void addQueueItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2);

    boolean canAddToQueueSection();

    boolean canAppendToPlaybackQueue();

    boolean canEditPlaybackQueue();

    boolean canPrependToPlaybackQueue();

    boolean canSeek();

    boolean canSetContinuousPlaybackMode();

    boolean canSetCrossFadeMode();

    boolean canSetRadioLikeState();

    boolean canSetRepeatMode();

    boolean canSetShuffleMode();

    boolean canSkipToNextItem();

    boolean canSkipToPreviousItem();

    boolean canSkipToQueueItem();

    void clearQueueSection();

    java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getAllQueueItems();

    int getAudioVariant();

    java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> getAvailableTracks();

    long getBufferedPosition();

    java.lang.String getContainerArtworkToken();

    int getContinuousPlaybackState();

    int getCrossFadeDuration();

    int getCrossFadeMode();

    int getCrossFadeState();

    java.lang.String getCurrentContainerHashId();

    int getCurrentContainerIndex();

    long getCurrentContainerPersistentId();

    java.lang.String getCurrentContainerStoreId();

    int getCurrentContainerType();

    com.apple.android.music.playback.model.PlayerQueueItem getCurrentItem();

    com.apple.android.music.playback.player.PlaybackFormat getCurrentPlaybackFormat();

    long getCurrentPosition();

    long getDuration();

    int getPlaybackQueueIndex();

    int getPlaybackQueueItemCount();

    int getPlaybackQueueRepeatableItemCount();

    float getPlaybackRate();

    int getPlaybackState();

    com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy getPlaybackStoreConfiguration();

    boolean getQueueHasMultipleContainers();

    java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getQueueItems();

    int getRepeatMode();

    long getSavedPlaybackPosition();

    int getShuffleMode();

    java.lang.String getSourceContainerTitle();

    com.apple.android.music.playback.player.PlaybackFormat getTargetedPlaybackFormat(long r1);

    int getVideoHeight();

    float getVideoPixelAspectRatio();

    int getVideoWidth();

    float getVocalAttenuationLevel();

    int getVocalAttenuationMode();

    int getVocalAttenuationState();

    boolean isBuffering();

    boolean isLiveStream();

    void moveQueueItemWithId(long r1, long r3, int r5);

    void pause();

    void play();

    void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1);

    void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2, boolean r3);

    void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2, boolean r3, int r4);

    void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, boolean r2);

    void release();

    void removeListener(com.apple.android.music.playback.controller.MediaPlayerController.Listener r1);

    void removeProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1);

    void removeQueueItemWithId(long r1);

    void restoreState(boolean r1, boolean r2);

    void seekToPosition(long r1);

    void setContinuousPlaybackState(boolean r1);

    void setCrossFadeDuration(int r1);

    void setCrossFadeState(int r1);

    void setItemPositionProvider(com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r1);

    void setMediaAssetCacheUpdateWhenReady();

    void setPauseReason(int r1);

    void setQueueUpcomingItemsMaxCount(int r1);

    void setRadioLikeState(int r1);

    void setRepeatMode(int r1);

    void setShuffleMode(int r1);

    void setTimedTextOutputHandler(com.apple.android.music.playback.player.TimedTextOutput r1, android.os.Handler r2);

    void setTimedTextTrackSelection(com.apple.android.music.playback.model.MediaPlayerTrackInfo r1);

    void setVideoOutputSurface(android.view.Surface r1);

    void setVocalAttenuationLevel(float r1);

    void setVocalAttenuationMode(int r1);

    void setVolume(java.lang.Float r1);

    void skipToNextItem();

    void skipToPreviousItem();

    void skipToQueueItemWithId(long r1);

    void stop();
}
