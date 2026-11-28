package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Player {
    public static final int DISCONTINUITY_REASON_AD_INSERTION = 3;
    public static final int DISCONTINUITY_REASON_INTERNAL = 4;
    public static final int DISCONTINUITY_REASON_PERIOD_TRANSITION = 0;
    public static final int DISCONTINUITY_REASON_SEEK = 1;
    public static final int DISCONTINUITY_REASON_SEEK_ADJUSTMENT = 2;
    public static final int PLAYBACK_SUPPRESSION_REASON_NONE = 0;
    public static final int PLAYBACK_SUPPRESSION_REASON_TRANSIENT_AUDIO_FOCUS_LOSS = 1;
    public static final int REPEAT_MODE_ALL = 2;
    public static final int REPEAT_MODE_OFF = 0;
    public static final int REPEAT_MODE_ONE = 1;
    public static final int STATE_BUFFERING = 2;
    public static final int STATE_ENDED = 4;
    public static final int STATE_IDLE = 1;
    public static final int STATE_READY = 3;
    public static final int TIMELINE_CHANGE_REASON_DYNAMIC = 2;
    public static final int TIMELINE_CHANGE_REASON_PREPARED = 0;
    public static final int TIMELINE_CHANGE_REASON_RESET = 1;

    /* JADX INFO: compiled from: MusicApp */
    public interface AudioComponent {
        void addAudioListener(com.google.android.exoplayer2.audio.AudioListener r1);

        void clearAuxEffectInfo();

        com.google.android.exoplayer2.audio.AudioAttributes getAudioAttributes();

        int getAudioSessionId();

        float getVolume();

        void removeAudioListener(com.google.android.exoplayer2.audio.AudioListener r1);

        @java.lang.Deprecated
        void setAudioAttributes(com.google.android.exoplayer2.audio.AudioAttributes r1);

        void setAudioAttributes(com.google.android.exoplayer2.audio.AudioAttributes r1, boolean r2);

        void setAuxEffectInfo(com.google.android.exoplayer2.audio.AuxEffectInfo r1);

        void setVolume(float r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static abstract class DefaultEventListener implements com.google.android.exoplayer2.Player.EventListener {
        public DefaultEventListener() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onTimelineChanged(com.google.android.exoplayer2.Timeline r3, int r4) {
                r2 = this;
                int r0 = r3.getWindowCount()
                r1 = 1
                if (r0 != r1) goto L14
                com.google.android.exoplayer2.Timeline$Window r0 = new com.google.android.exoplayer2.Timeline$Window
                r0.<init>()
                r1 = 0
                com.google.android.exoplayer2.Timeline$Window r0 = r3.getWindow(r1, r0)
                java.lang.Object r0 = r0.manifest
                goto L15
            L14:
                r0 = 0
            L15:
                r2.onTimelineChanged(r3, r0, r4)
                return
        }

        @java.lang.Deprecated
        public void onTimelineChanged(com.google.android.exoplayer2.Timeline r1, java.lang.Object r2) {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onTimelineChanged(com.google.android.exoplayer2.Timeline r1, java.lang.Object r2, int r3) {
                r0 = this;
                r0.onTimelineChanged(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface DiscontinuityReason {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface EventListener {
        default void onIsPlayingChanged(boolean r1) {
                r0 = this;
                return
        }

        default void onLoadingChanged(boolean r1) {
                r0 = this;
                return
        }

        default void onPlaybackParametersChanged(com.google.android.exoplayer2.PlaybackParameters r1) {
                r0 = this;
                return
        }

        default void onPlaybackSuppressionReasonChanged(int r1) {
                r0 = this;
                return
        }

        default void onPlayerError(com.google.android.exoplayer2.ExoPlaybackException r1) {
                r0 = this;
                return
        }

        default void onPlayerStateChanged(boolean r1, int r2) {
                r0 = this;
                return
        }

        default void onPositionDiscontinuity(int r1) {
                r0 = this;
                return
        }

        default void onRepeatModeChanged(int r1) {
                r0 = this;
                return
        }

        default void onSeekProcessed() {
                r0 = this;
                return
        }

        default void onShuffleModeEnabledChanged(boolean r1) {
                r0 = this;
                return
        }

        default void onTimelineChanged(com.google.android.exoplayer2.Timeline r3, int r4) {
                r2 = this;
                int r0 = r3.getWindowCount()
                r1 = 1
                if (r0 != r1) goto L14
                com.google.android.exoplayer2.Timeline$Window r0 = new com.google.android.exoplayer2.Timeline$Window
                r0.<init>()
                r1 = 0
                com.google.android.exoplayer2.Timeline$Window r0 = r3.getWindow(r1, r0)
                java.lang.Object r0 = r0.manifest
                goto L15
            L14:
                r0 = 0
            L15:
                r2.onTimelineChanged(r3, r0, r4)
                return
        }

        @java.lang.Deprecated
        default void onTimelineChanged(com.google.android.exoplayer2.Timeline r1, java.lang.Object r2, int r3) {
                r0 = this;
                return
        }

        default void onTracksChanged(com.google.android.exoplayer2.source.TrackGroupArray r1, com.google.android.exoplayer2.trackselection.TrackSelectionArray r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface MetadataComponent {
        void addMetadataOutput(com.google.android.exoplayer2.metadata.MetadataOutput r1);

        void removeMetadataOutput(com.google.android.exoplayer2.metadata.MetadataOutput r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface PlaybackSuppressionReason {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface State {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface TextComponent {
        void addTextOutput(com.google.android.exoplayer2.text.TextOutput r1);

        void removeTextOutput(com.google.android.exoplayer2.text.TextOutput r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface TimelineChangeReason {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface VideoComponent {
        void addVideoListener(com.google.android.exoplayer2.video.VideoListener r1);

        void clearCameraMotionListener(com.google.android.exoplayer2.video.spherical.CameraMotionListener r1);

        void clearVideoDecoderOutputBufferRenderer();

        void clearVideoDecoderOutputBufferRenderer(com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer r1);

        void clearVideoFrameMetadataListener(com.google.android.exoplayer2.video.VideoFrameMetadataListener r1);

        void clearVideoSurface();

        void clearVideoSurface(android.view.Surface r1);

        void clearVideoSurfaceHolder(android.view.SurfaceHolder r1);

        void clearVideoSurfaceView(android.view.SurfaceView r1);

        void clearVideoTextureView(android.view.TextureView r1);

        int getVideoScalingMode();

        void removeVideoListener(com.google.android.exoplayer2.video.VideoListener r1);

        void setCameraMotionListener(com.google.android.exoplayer2.video.spherical.CameraMotionListener r1);

        void setVideoDecoderOutputBufferRenderer(com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer r1);

        void setVideoFrameMetadataListener(com.google.android.exoplayer2.video.VideoFrameMetadataListener r1);

        void setVideoScalingMode(int r1);

        void setVideoSurface(android.view.Surface r1);

        void setVideoSurfaceHolder(android.view.SurfaceHolder r1);

        void setVideoSurfaceView(android.view.SurfaceView r1);

        void setVideoTextureView(android.view.TextureView r1);
    }

    void addListener(com.google.android.exoplayer2.Player.EventListener r1);

    android.os.Looper getApplicationLooper();

    com.google.android.exoplayer2.Player.AudioComponent getAudioComponent();

    int getBufferedPercentage();

    long getBufferedPosition();

    long getContentBufferedPosition();

    long getContentDuration();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    java.lang.Object getCurrentManifest();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    java.lang.Object getCurrentTag();

    com.google.android.exoplayer2.Timeline getCurrentTimeline();

    com.google.android.exoplayer2.source.TrackGroupArray getCurrentTrackGroups();

    com.google.android.exoplayer2.trackselection.TrackSelectionArray getCurrentTrackSelections();

    int getCurrentWindowIndex();

    long getDuration();

    com.google.android.exoplayer2.Player.MetadataComponent getMetadataComponent();

    int getNextWindowIndex();

    boolean getPlayWhenReady();

    com.google.android.exoplayer2.ExoPlaybackException getPlaybackError();

    com.google.android.exoplayer2.PlaybackParameters getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    int getPreviousWindowIndex();

    int getRendererCount();

    int getRendererType(int r1);

    int getRepeatMode();

    boolean getShuffleModeEnabled();

    com.google.android.exoplayer2.Player.TextComponent getTextComponent();

    long getTotalBufferedDuration();

    com.google.android.exoplayer2.Player.VideoComponent getVideoComponent();

    boolean hasNext();

    boolean hasPrevious();

    void invalidateMediaPeriodQueue();

    void invalidateNonPlayingMediaPeriodQueue();

    boolean isCurrentWindowDynamic();

    boolean isCurrentWindowLive();

    boolean isCurrentWindowSeekable();

    boolean isLoading();

    boolean isPlaying();

    boolean isPlayingAd();

    void next();

    void previous();

    void release();

    void removeListener(com.google.android.exoplayer2.Player.EventListener r1);

    void seekTo(int r1, long r2);

    void seekTo(long r1);

    void seekToDefaultPosition();

    void seekToDefaultPosition(int r1);

    void setPlayWhenReady(boolean r1);

    void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r1);

    void setRepeatMode(int r1);

    void setShuffleModeEnabled(boolean r1);

    void stop();

    void stop(boolean r1);
}
