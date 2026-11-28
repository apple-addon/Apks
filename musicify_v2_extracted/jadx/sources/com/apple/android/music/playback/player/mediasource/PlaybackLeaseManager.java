package com.apple.android.music.playback.player.mediasource;

import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.PlaybackInitiationMode;
import com.apple.android.music.playback.model.PlayerMediaItem;
import java.io.IOException;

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

        void onLeaseErrorCondition(@ErrorCode int i10, String str);
    }

    void addListener(Listener listener);

    void cancelPendingAssetRequests();

    void endLease();

    String getCurrentLeaseInformation();

    boolean isCurrentLeaseExpired();

    boolean isLeaseInProgress();

    void notifyLeaseEnded(int i10, String str);

    void notifyLeaseErrorCondition(int i10, String str);

    void refreshLeaseAutomatically(boolean z10);

    void release();

    void removeListener(Listener listener);

    MediaAssetInfo requestAsset(long j10, String str, String[] strArr) throws IOException;

    void requestLeaseAsync(String str, Runnable runnable);

    boolean requestLeaseAwait(String str) throws IOException;

    void resetPlaybackInitiationMode();

    void setLeaseInProgress(boolean z10);

    void setPlaybackInitiationMode(PlaybackInitiationMode playbackInitiationMode);

    void setPlaybackInitiationMode(PlaybackInitiationMode playbackInitiationMode, PlayerMediaItem playerMediaItem);

    boolean shouldForceLeaseAcquisition();
}
