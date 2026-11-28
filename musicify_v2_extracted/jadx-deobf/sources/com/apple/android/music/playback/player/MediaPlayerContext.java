package com.apple.android.music.playback.player;

import android.content.Context;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy;
import com.apple.android.music.playback.configurations.PlaybackAudioConfiguration;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.connectivity.ConnectivityChecker;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.DolbyAtmosState;
import com.apple.android.music.playback.model.PlayerMediaItem;
import java.io.File;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaPlayerContext {

    /* JADX INFO: compiled from: MusicApp */
    public interface AssetInfoRefreshListener {
        void refreshAssetInfo();
    }

    void addListener(Listener listener);

    boolean canMakeNetworkRequestWithCurrentConditions();

    boolean canPlayItemWithCurrentRestrictions(PlayerMediaItem playerMediaItem);

    boolean canPlayVideoFlavorType(String str);

    boolean canWriteToPlaybackCache();

    void clearData();

    String getAcceptLanguage();

    long getAgeVerificationExpirationDate();

    Context getApplicationContext();

    File getAssetCacheDirectory();

    long getAssetCacheSize();

    AssetInfoRefreshListener getAssetInfoRefreshListener();

    AudioQuality getAudioQualitySetting();

    ConnectivityChecker getConnectivityChecker();

    int getCrossFadeDuration();

    int getCrossFadeState();

    String getDeveloperToken();

    DolbyAtmosState getDolbyAtmosState();

    String getFairPlaySubscriptionInformation();

    File getFootHillCacheDirectory();

    Set<String> getForceSelectedTrackVariants();

    int getHlsVariant(boolean z10);

    String getMusicUserToken();

    String getPlayActivityDatabaseName();

    PlaybackAudioConfiguration getPlaybackAudioConfiguration();

    String getPlaybackQueueDatabaseName();

    File getPlaybackQueueStorageDirectory();

    PlaybackStoreConfiguration getPlaybackStoreConfiguration();

    PlaybackStoreConfigurationProxy getPlaybackStoreConfigurationProxy();

    File getPlayerStorageDirectory();

    int getPreferredVariant(boolean z10);

    boolean getShouldSuppressDrc();

    String getStoreFront();

    boolean getSupportsDialogs();

    String getUserAgent();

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

    boolean isHostReachable(String str);

    boolean isLosslessEnabled();

    boolean isSubscriptionEnabled();

    boolean isVolumeNormalizationEnabled();

    boolean pingAppleCaptivePortal();

    void removeListener(Listener listener);

    void setAssetInfoRefreshListener(AssetInfoRefreshListener assetInfoRefreshListener);

    void setBitStreamSwitching(boolean z10);

    void setShouldSuppressDrc(boolean z10);

    void setUseDefaultBandwidthMeter(boolean z10);

    boolean shouldPlayHighQualityAssetOnCellular();

    boolean shouldStreamHlsAlways();

    boolean shouldUseLeaseForSubscriptionPlayback();

    boolean useDefaultBandwidthMeter();

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        default void onAssetCacheSizeChanged() {
        }

        default void onAudioQualityChanged() {
        }

        default void onContentRestrictionsChanged() {
        }

        default void onVolumeNormalizationChanged() {
        }
    }
}
