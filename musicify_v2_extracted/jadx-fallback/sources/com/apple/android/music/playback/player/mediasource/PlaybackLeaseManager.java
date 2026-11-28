package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlaybackLeaseManager {

    /* JADX INFO: compiled from: MusicApp */
    public @interface ErrorCode {
        public static final int ACQUISITION_FAILED = 4;
        public static final int AGE_VERIFICATION_REQUIRED = 7;
        public static final int CONNECTION_ERROR = 2;
        public static final int FAIRPLAY_IMPORT_ERROR = 6;
        public static final int FAIRPLAY_SUBSCRIPTION_STATUS_ERROR = 5;
        public static final int MUSIC_USER_TOKEN_ERROR = 8;
        public static final int REQUEST_ERROR = 3;
        public static final int UNKNOWN = 1;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onLeaseAcquired();

        void onLeaseErrorCondition(@com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.ErrorCode int r1, java.lang.String r2);
    }

    void addListener(com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener r1);

    void cancelPendingAssetRequests();

    void endLease();

    java.lang.String getCurrentLeaseInformation();

    boolean isCurrentLeaseExpired();

    boolean isLeaseInProgress();

    void notifyLeaseEnded(int r1, java.lang.String r2);

    void notifyLeaseErrorCondition(int r1, java.lang.String r2);

    void refreshLeaseAutomatically(boolean r1);

    void release();

    void removeListener(com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener r1);

    com.apple.android.music.playback.model.MediaAssetInfo requestAsset(long r1, java.lang.String r3, java.lang.String[] r4) throws java.io.IOException;

    void requestLeaseAsync(java.lang.String r1, java.lang.Runnable r2);

    boolean requestLeaseAwait(java.lang.String r1) throws java.io.IOException;

    void resetPlaybackInitiationMode();

    void setLeaseInProgress(boolean r1);

    void setPlaybackInitiationMode(com.apple.android.music.playback.model.PlaybackInitiationMode r1);

    void setPlaybackInitiationMode(com.apple.android.music.playback.model.PlaybackInitiationMode r1, com.apple.android.music.playback.model.PlayerMediaItem r2);

    boolean shouldForceLeaseAcquisition();
}
