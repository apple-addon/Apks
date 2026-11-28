package com.apple.android.music.playback.player;

import android.content.Context;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy;
import com.apple.android.music.playback.configurations.PlaybackAudioConfiguration;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.connectivity.ConnectivityChecker;
import com.apple.android.music.playback.connectivity.FuseConnectivityChecker;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.DolbyAtmosState;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Set;
import java.util.function.Consumer;
import lb.C20306a;
import p067D1.C0767v;
import p118F9.C1357c;
import p306Oc.C4446c;
import p365R8.C5043b;
import p386S8.C5757f;
import p399T1.C6263a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AppMediaPlayerContext extends BaseMediaPlayerContext {
    public AppMediaPlayerContext() {
        super(new FuseConnectivityChecker());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getFairPlaySubscriptionInformation$0(StringBuilder sb2, C5757f c5757f) {
        String strM2282a;
        int i10 = c5757f.f19432b;
        if (i10 == 0) {
            strM2282a = "kFPSubscriptionInitialState";
        } else if (i10 == 1) {
            strM2282a = "kFPSubscriptionCanStreamContent";
        } else if (i10 == 2) {
            strM2282a = "kFPSubscriptionCanPlayContent";
        } else if (i10 == 3) {
            strM2282a = "kFPSubscriptionCanStreamAndPlayContent";
        } else if (i10 == 4) {
            strM2282a = "kFPSubscriptionCanPlayContentButExpired";
        } else if (i10 == 8) {
            strM2282a = "kFPSubscriptionHasBeenCleaned";
        } else {
            strM2282a = i10 == 9 ? "kFPSubscriptionHasBeenRemoved" : C1357c.m2282a(i10, "Unknown Subscription State: ");
        }
        C6263a.m8587a(sb2, "\n", "fairplaySubscriptionStatus: subscriptionStatus ", strM2282a);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void addListener(MediaPlayerContext.Listener listener) {
        super.addListener(listener);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean canMakeNetworkRequestWithCurrentConditions() {
        return super.canMakeNetworkRequestWithCurrentConditions();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean canPlayItemWithCurrentRestrictions(PlayerMediaItem playerMediaItem) {
        return super.canPlayItemWithCurrentRestrictions(playerMediaItem);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean canPlayVideoFlavorType(String str) {
        return super.canPlayVideoFlavorType(str);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean canWriteToPlaybackCache() {
        return super.canWriteToPlaybackCache();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void clearData() {
        super.clearData();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ String getAcceptLanguage() {
        return super.getAcceptLanguage();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public long getAgeVerificationExpirationDate() {
        return MediaPlaybackPreferences.getInstance().getAgeVerificationExpirationDate();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ Context getApplicationContext() {
        return super.getApplicationContext();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ File getAssetCacheDirectory() {
        return super.getAssetCacheDirectory();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ long getAssetCacheSize() {
        return super.getAssetCacheSize();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ MediaPlayerContext.AssetInfoRefreshListener getAssetInfoRefreshListener() {
        return super.getAssetInfoRefreshListener();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ AudioQuality getAudioQualitySetting() {
        return super.getAudioQualitySetting();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext
    public File getCacheRootDirectory() {
        return this.applicationContext.getCacheDir();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ ConnectivityChecker getConnectivityChecker() {
        return super.getConnectivityChecker();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ int getCrossFadeDuration() {
        return super.getCrossFadeDuration();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ int getCrossFadeState() {
        return super.getCrossFadeState();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public String getDeveloperToken() {
        return "";
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ DolbyAtmosState getDolbyAtmosState() {
        return super.getDolbyAtmosState();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public String getFairPlaySubscriptionInformation() {
        try {
            ArrayList arrayListM16346a = C0767v.m1394e().m26796h().f65953b.m16346a();
            final StringBuilder sb2 = new StringBuilder("Size of FP subscription: " + arrayListM16346a.size());
            arrayListM16346a.forEach(new Consumer() { // from class: com.apple.android.music.playback.player.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AppMediaPlayerContext.lambda$getFairPlaySubscriptionInformation$0(sb2, (C5757f) obj);
                }
            });
            return sb2.toString();
        } catch (C5043b unused) {
            return "Unable to retrieve fairplay subscription status";
        }
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext
    public File getFileRootDirectory() {
        return this.applicationContext.getFilesDir();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ File getFootHillCacheDirectory() {
        return super.getFootHillCacheDirectory();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ Set getForceSelectedTrackVariants() {
        return super.getForceSelectedTrackVariants();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ int getHlsVariant(boolean z10) {
        return super.getHlsVariant(z10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public String getMusicUserToken() {
        return "";
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public String getPlayActivityDatabaseName() {
        return "pafevents.db";
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ PlaybackAudioConfiguration getPlaybackAudioConfiguration() {
        return super.getPlaybackAudioConfiguration();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public String getPlaybackQueueDatabaseName() {
        return "playback_queue.sqlitedb";
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ File getPlaybackQueueStorageDirectory() {
        return super.getPlaybackQueueStorageDirectory();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ PlaybackStoreConfiguration getPlaybackStoreConfiguration() {
        return super.getPlaybackStoreConfiguration();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ PlaybackStoreConfigurationProxy getPlaybackStoreConfigurationProxy() {
        return super.getPlaybackStoreConfigurationProxy();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ File getPlayerStorageDirectory() {
        return super.getPlayerStorageDirectory();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ int getPreferredVariant(boolean z10) {
        return super.getPreferredVariant(z10);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean getShouldSuppressDrc() {
        return super.getShouldSuppressDrc();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public String getStoreFront() {
        return C0767v.m1394e().m26799k();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean getSupportsDialogs() {
        C4446c.m6770h().m26776a();
        return true;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public String getUserAgent() {
        C4446c.m6770h();
        return C20306a.m26775j();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isAssetCacheEnabled() {
        return super.isAssetCacheEnabled();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isAtmosEnabled() {
        return super.isAtmosEnabled();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isAutomotive() {
        return C4446c.m6770h().m26787m();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isBitStreamSwitchingEnabled() {
        return super.isBitStreamSwitchingEnabled();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isCharlesProxyEnabled() {
        C4446c.m6770h().m26788n();
        return false;
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isConnectedToWifi() {
        return super.isConnectedToWifi();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isEnhancedAudioEnabled() {
        return super.isEnhancedAudioEnabled();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isExplicitContentAllowed() {
        return super.isExplicitContentAllowed();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isForceTrackSelectionEnabled() {
        return super.isForceTrackSelectionEnabled();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isHighBitrateAtmosEnabled() {
        return super.isHighBitrateAtmosEnabled();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isHlsStreamingEnabled() {
        return super.isHlsStreamingEnabled();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isHostReachable(String str) {
        return super.isHostReachable(str);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isLosslessEnabled() {
        return super.isLosslessEnabled();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isSubscriptionEnabled() {
        return super.isSubscriptionEnabled();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isVolumeNormalizationEnabled() {
        return super.isVolumeNormalizationEnabled();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener
    public /* bridge */ /* synthetic */ void onAssetCacheSizeChanged() {
        super.onAssetCacheSizeChanged();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener
    public /* bridge */ /* synthetic */ void onAudioQualityChanged() {
        super.onAudioQualityChanged();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener
    public /* bridge */ /* synthetic */ void onContentRestrictionPreferencesChanged() {
        super.onContentRestrictionPreferencesChanged();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener
    public /* bridge */ /* synthetic */ void onVolumeNormalizationChanged() {
        super.onVolumeNormalizationChanged();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean pingAppleCaptivePortal() {
        return super.pingAppleCaptivePortal();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void removeListener(MediaPlayerContext.Listener listener) {
        super.removeListener(listener);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void setAssetInfoRefreshListener(MediaPlayerContext.AssetInfoRefreshListener assetInfoRefreshListener) {
        super.setAssetInfoRefreshListener(assetInfoRefreshListener);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void setBitStreamSwitching(boolean z10) {
        super.setBitStreamSwitching(z10);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void setShouldSuppressDrc(boolean z10) {
        super.setShouldSuppressDrc(z10);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void setUseDefaultBandwidthMeter(boolean z10) {
        super.setUseDefaultBandwidthMeter(z10);
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean shouldPlayHighQualityAssetOnCellular() {
        return super.shouldPlayHighQualityAssetOnCellular();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean shouldStreamHlsAlways() {
        return super.shouldStreamHlsAlways();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean shouldUseLeaseForSubscriptionPlayback() {
        return super.shouldUseLeaseForSubscriptionPlayback();
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean useDefaultBandwidthMeter() {
        return super.useDefaultBandwidthMeter();
    }

    public AppMediaPlayerContext(ConnectivityChecker connectivityChecker) {
        super(connectivityChecker);
    }
}
