package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaPlayerContext {

    /* JADX INFO: compiled from: MusicApp */
    public interface AssetInfoRefreshListener {
        void refreshAssetInfo();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        default void onAssetCacheSizeChanged() {
                r0 = this;
                return
        }

        default void onAudioQualityChanged() {
                r0 = this;
                return
        }

        default void onContentRestrictionsChanged() {
                r0 = this;
                return
        }

        default void onVolumeNormalizationChanged() {
                r0 = this;
                return
        }
    }

    void addListener(com.apple.android.music.playback.player.MediaPlayerContext.Listener r1);

    boolean canMakeNetworkRequestWithCurrentConditions();

    boolean canPlayItemWithCurrentRestrictions(com.apple.android.music.playback.model.PlayerMediaItem r1);

    boolean canPlayVideoFlavorType(java.lang.String r1);

    boolean canWriteToPlaybackCache();

    void clearData();

    java.lang.String getAcceptLanguage();

    long getAgeVerificationExpirationDate();

    android.content.Context getApplicationContext();

    java.io.File getAssetCacheDirectory();

    long getAssetCacheSize();

    com.apple.android.music.playback.player.MediaPlayerContext.AssetInfoRefreshListener getAssetInfoRefreshListener();

    com.apple.android.music.playback.model.AudioQuality getAudioQualitySetting();

    com.apple.android.music.playback.connectivity.ConnectivityChecker getConnectivityChecker();

    int getCrossFadeDuration();

    int getCrossFadeState();

    java.lang.String getDeveloperToken();

    com.apple.android.music.playback.model.DolbyAtmosState getDolbyAtmosState();

    java.lang.String getFairPlaySubscriptionInformation();

    java.io.File getFootHillCacheDirectory();

    java.util.Set<java.lang.String> getForceSelectedTrackVariants();

    int getHlsVariant(boolean r1);

    java.lang.String getMusicUserToken();

    java.lang.String getPlayActivityDatabaseName();

    com.apple.android.music.playback.configurations.PlaybackAudioConfiguration getPlaybackAudioConfiguration();

    java.lang.String getPlaybackQueueDatabaseName();

    java.io.File getPlaybackQueueStorageDirectory();

    com.apple.android.music.playback.configurations.PlaybackStoreConfiguration getPlaybackStoreConfiguration();

    com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy getPlaybackStoreConfigurationProxy();

    java.io.File getPlayerStorageDirectory();

    int getPreferredVariant(boolean r1);

    boolean getShouldSuppressDrc();

    java.lang.String getStoreFront();

    boolean getSupportsDialogs();

    java.lang.String getUserAgent();

    boolean isAssetCacheEnabled();

    boolean isAtmosEnabled();

    boolean isAutomotive();

    boolean isBitStreamSwitchingEnabled();

    boolean isCharlesProxyEnabled();

    boolean isConnectedToWifi();

    boolean isExplicitContentAllowed();

    boolean isForceTrackSelectionEnabled();

    boolean isHighBitrateAtmosEnabled();

    boolean isHlsStreamingEnabled();

    boolean isHostReachable(java.lang.String r1);

    boolean isLosslessEnabled();

    boolean isSubscriptionEnabled();

    boolean isVolumeNormalizationEnabled();

    boolean pingAppleCaptivePortal();

    void removeListener(com.apple.android.music.playback.player.MediaPlayerContext.Listener r1);

    void setAssetInfoRefreshListener(com.apple.android.music.playback.player.MediaPlayerContext.AssetInfoRefreshListener r1);

    void setBitStreamSwitching(boolean r1);

    void setShouldSuppressDrc(boolean r1);

    void setUseDefaultBandwidthMeter(boolean r1);

    boolean shouldPlayHighQualityAssetOnCellular();

    boolean shouldStreamHlsAlways();

    boolean shouldUseLeaseForSubscriptionPlayback();

    boolean useDefaultBandwidthMeter();
}
