package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaPlayer {
    public static final long DURATION_UNKNOWN = -1;
    public static final int PLAYBACK_INDEX_UNSET = -1;
    public static final long POSITION_UNKNOWN = -1;

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onAvailableTracksChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2);

        void onBufferingStateChanged(com.apple.android.music.playback.player.MediaPlayer r1, boolean r2);

        default void onDeviceWithLowerSampleRate(int r1, int r2) {
                r0 = this;
                return
        }

        default void onDownloadEventData(java.lang.Object r1) {
                r0 = this;
                return
        }

        void onItemEnded(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.PlayerQueueItem r2, long r3);

        default void onMediaAssetCacheScanCompleted(com.apple.android.music.playback.model.MediaAssetCacheInfoList r1) {
                r0 = this;
                return
        }

        default void onMediaAssetCacheUpdated(com.apple.android.music.playback.model.MediaAssetCacheInfoList r1) {
                r0 = this;
                return
        }

        void onMetadataUpdated(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.PlayerQueueItem r2);

        default void onPlaybackAudioVariantChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, long r3, com.google.android.exoplayer2.Format r5, com.google.android.exoplayer2.Format r6) {
                r0 = this;
                return
        }

        default void onPlaybackErrorEventData(java.lang.Object r1) {
                r0 = this;
                return
        }

        default void onPlaybackEventData(java.lang.Object r1) {
                r0 = this;
                return
        }

        void onPlaybackIndexChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3);

        void onPlaybackMetadataChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r2);

        void onPlaybackModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2);

        void onPlaybackQueueChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r2);

        void onPlaybackQueueItemsAdded(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2);

        void onPlaybackRepeatModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2);

        default void onPlaybackSessionEventData(java.lang.Object r1) {
                r0 = this;
                return
        }

        void onPlaybackShuffleModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2);

        void onPlaybackStateChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3);

        void onPlaybackStateUpdated(com.apple.android.music.playback.player.MediaPlayer r1);

        void onPlayerError(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.MediaPlayerException r2);

        default void onReadyToAddContinuousProvider(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2) {
                r0 = this;
                return
        }

        void onSeekBegin(com.apple.android.music.playback.player.MediaPlayer r1, long r2, long r4);

        void onSeekEnd(com.apple.android.music.playback.player.MediaPlayer r1, long r2, long r4);

        void onVideoSizeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3, float r4);

        default void onVocalAttenuationModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface ListenerDelegate {
        void addListener(com.apple.android.music.playback.player.MediaPlayer.Listener r1);

        void removeListener(com.apple.android.music.playback.player.MediaPlayer.Listener r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface PauseReasonType {
        public static final int None = 0;
        public static final int SleepTimer = 1;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface SkipInProgressListener {
        void onSkipInProgress(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class VariantChangedMsgPayload {
        public com.google.android.exoplayer2.Format newFormat;
        public com.google.android.exoplayer2.Format oldFormat;
        public long periodId;
        public int trackVariant;

        public VariantChangedMsgPayload() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    void addListener(com.apple.android.music.playback.player.MediaPlayer.Listener r1);

    void addQueueItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2);

    void addSkipInProgressListener(com.apple.android.music.playback.player.MediaPlayer.SkipInProgressListener r1);

    boolean canAddItemsToPlaybackQueue(int r1);

    boolean canEditPlaybackQueue();

    boolean canSeek();

    boolean canSetContinuousPlaybackMode();

    boolean canSetCrossFadeMode();

    boolean canSetPlaybackIndexForQueueId();

    boolean canSetRadioLikeState();

    boolean canSetRepeatMode();

    boolean canSetShuffleMode();

    void changePlaybackIndexBy(int r1);

    void clearQueueSection();

    java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getAllQueueItems();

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

    android.os.Bundle getCurrentMediaAssetInfo();

    com.apple.android.music.playback.player.PlaybackFormat getCurrentPlaybackFormat();

    long getCurrentPosition();

    long getDuration();

    int getNextItemIndex();

    long getOnPlayerErrorPosition();

    int getPauseReason();

    int getPlaybackItemCount();

    int getPlaybackQueueIndex();

    com.apple.android.music.playback.queue.PlaybackQueueManager getPlaybackQueueManager();

    float getPlaybackRate();

    int getPlaybackState();

    int getPreviousItemIndex();

    boolean getQueueHasMultipleContainers();

    com.apple.android.music.playback.model.PlayerQueueItem getQueueItemAtIndex(int r1);

    long getQueueItemIdAtIndex(int r1);

    int getQueueItemIndex(long r1);

    java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getQueueItems();

    int getRepeatMode();

    int getRepeatablePlaybackItemCount();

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

    float getVolume();

    boolean isBuffering();

    boolean isLiveStream();

    void moveQueueItemWithId(long r1, long r3, int r5);

    void pause();

    void play();

    void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r1, int r2);

    void populatePlayActivityEventForQueueId(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r1, long r2);

    void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1);

    void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2, boolean r3, int r4);

    void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, boolean r2);

    void release();

    void removeListener(com.apple.android.music.playback.player.MediaPlayer.Listener r1);

    void removeProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1);

    void removeQueueItemWithId(long r1);

    void restoreState(boolean r1);

    boolean retry();

    void seekToPosition(long r1);

    void setContinuousPlaybackState(boolean r1);

    void setCrossFadeDuration(int r1);

    void setCrossFadeState(int r1);

    void setHttpConnectTimeout(int r1);

    void setHttpReadTimeout(int r1);

    void setItemPositionProvider(com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r1);

    void setMediaAssetCacheUpdateWhenReady();

    void setPauseReason(int r1);

    void setPlaybackIndex(int r1);

    boolean setPlaybackIndexFromQueueId(long r1);

    void setQueueUpcomingItemsMaxCount(int r1);

    void setRadioLikeState(int r1);

    void setRepeatMode(int r1);

    void setShuffleMode(int r1);

    void setTimedTextOutputHandler(com.apple.android.music.playback.player.TimedTextOutput r1, android.os.Handler r2);

    void setTimedTextTrackSelection(com.apple.android.music.playback.model.MediaPlayerTrackInfo r1);

    void setVideoOutputSurface(android.view.Surface r1);

    void setVocalAttenuationLevel(float r1);

    void setVocalAttenuationMode(int r1);

    void setVolume(float r1);

    void stop();
}
