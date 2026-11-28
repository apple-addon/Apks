package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AppMediaPlayerContext extends com.apple.android.music.playback.player.BaseMediaPlayerContext {
    public AppMediaPlayerContext() {
            r1 = this;
            com.apple.android.music.playback.connectivity.FuseConnectivityChecker r0 = new com.apple.android.music.playback.connectivity.FuseConnectivityChecker
            r0.<init>()
            r1.<init>(r0)
            return
    }

    public AppMediaPlayerContext(com.apple.android.music.playback.connectivity.ConnectivityChecker r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void a(java.lang.StringBuilder r0, S8.f r1) {
            lambda$getFairPlaySubscriptionInformation$0(r0, r1)
            return
    }

    private static void lambda$getFairPlaySubscriptionInformation$0(java.lang.StringBuilder r2, S8.f r3) {
            int r3 = r3.f19185b
            if (r3 != 0) goto L7
            java.lang.String r3 = "kFPSubscriptionInitialState"
            goto L33
        L7:
            r0 = 1
            if (r3 != r0) goto Ld
            java.lang.String r3 = "kFPSubscriptionCanStreamContent"
            goto L33
        Ld:
            r0 = 2
            if (r3 != r0) goto L13
            java.lang.String r3 = "kFPSubscriptionCanPlayContent"
            goto L33
        L13:
            r0 = 3
            if (r3 != r0) goto L19
            java.lang.String r3 = "kFPSubscriptionCanStreamAndPlayContent"
            goto L33
        L19:
            r0 = 4
            if (r3 != r0) goto L1f
            java.lang.String r3 = "kFPSubscriptionCanPlayContentButExpired"
            goto L33
        L1f:
            r0 = 8
            if (r3 != r0) goto L26
            java.lang.String r3 = "kFPSubscriptionHasBeenCleaned"
            goto L33
        L26:
            r0 = 9
            if (r3 != r0) goto L2d
            java.lang.String r3 = "kFPSubscriptionHasBeenRemoved"
            goto L33
        L2d:
            java.lang.String r0 = "Unknown Subscription State: "
            java.lang.String r3 = F9.c.a(r3, r0)
        L33:
            java.lang.String r0 = "\n"
            java.lang.String r1 = "fairplaySubscriptionStatus: subscriptionStatus "
            T1.a.a(r2, r0, r1, r3)
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void addListener(com.apple.android.music.playback.player.MediaPlayerContext.Listener r1) {
            r0 = this;
            super.addListener(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean canMakeNetworkRequestWithCurrentConditions() {
            r0 = this;
            boolean r0 = super.canMakeNetworkRequestWithCurrentConditions()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean canPlayItemWithCurrentRestrictions(com.apple.android.music.playback.model.PlayerMediaItem r1) {
            r0 = this;
            boolean r0 = super.canPlayItemWithCurrentRestrictions(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean canPlayVideoFlavorType(java.lang.String r1) {
            r0 = this;
            boolean r0 = super.canPlayVideoFlavorType(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean canWriteToPlaybackCache() {
            r0 = this;
            boolean r0 = super.canWriteToPlaybackCache()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void clearData() {
            r0 = this;
            super.clearData()
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ java.lang.String getAcceptLanguage() {
            r0 = this;
            java.lang.String r0 = super.getAcceptLanguage()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public long getAgeVerificationExpirationDate() {
            r2 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r2 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            long r0 = r2.getAgeVerificationExpirationDate()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ android.content.Context getApplicationContext() {
            r0 = this;
            android.content.Context r0 = super.getApplicationContext()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ java.io.File getAssetCacheDirectory() {
            r0 = this;
            java.io.File r0 = super.getAssetCacheDirectory()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ long getAssetCacheSize() {
            r2 = this;
            long r0 = super.getAssetCacheSize()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ com.apple.android.music.playback.player.MediaPlayerContext.AssetInfoRefreshListener getAssetInfoRefreshListener() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext$AssetInfoRefreshListener r0 = super.getAssetInfoRefreshListener()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ com.apple.android.music.playback.model.AudioQuality getAudioQualitySetting() {
            r0 = this;
            com.apple.android.music.playback.model.AudioQuality r0 = super.getAudioQualitySetting()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext
    public java.io.File getCacheRootDirectory() {
            r0 = this;
            android.content.Context r0 = r0.applicationContext
            java.io.File r0 = r0.getCacheDir()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ com.apple.android.music.playback.connectivity.ConnectivityChecker getConnectivityChecker() {
            r0 = this;
            com.apple.android.music.playback.connectivity.ConnectivityChecker r0 = super.getConnectivityChecker()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ int getCrossFadeDuration() {
            r0 = this;
            int r0 = super.getCrossFadeDuration()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ int getCrossFadeState() {
            r0 = this;
            int r0 = super.getCrossFadeState()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.lang.String getDeveloperToken() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ com.apple.android.music.playback.model.DolbyAtmosState getDolbyAtmosState() {
            r0 = this;
            com.apple.android.music.playback.model.DolbyAtmosState r0 = super.getDolbyAtmosState()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public java.lang.String getFairPlaySubscriptionInformation() {
            r3 = this;
            lb.b r3 = D1.v.e()     // Catch: R8.b -> L32
            lb.b$b r3 = r3.h()     // Catch: R8.b -> L32
            com.apple.android.music.foothill.impl.e r3 = r3.f64311b     // Catch: R8.b -> L32
            java.util.ArrayList r3 = r3.a()     // Catch: R8.b -> L32
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Size of FP subscription: "
            r1.<init>(r2)
            int r2 = r3.size()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            com.apple.android.music.playback.player.a r1 = new com.apple.android.music.playback.player.a
            r1.<init>(r0)
            r3.forEach(r1)
            java.lang.String r3 = r0.toString()
            return r3
        L32:
            java.lang.String r3 = "Unable to retrieve fairplay subscription status"
            return r3
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext
    public java.io.File getFileRootDirectory() {
            r0 = this;
            android.content.Context r0 = r0.applicationContext
            java.io.File r0 = r0.getFilesDir()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ java.io.File getFootHillCacheDirectory() {
            r0 = this;
            java.io.File r0 = super.getFootHillCacheDirectory()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ java.util.Set getForceSelectedTrackVariants() {
            r0 = this;
            java.util.Set r0 = super.getForceSelectedTrackVariants()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ int getHlsVariant(boolean r1) {
            r0 = this;
            int r0 = super.getHlsVariant(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.lang.String getMusicUserToken() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.lang.String getPlayActivityDatabaseName() {
            r0 = this;
            java.lang.String r0 = "pafevents.db"
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ com.apple.android.music.playback.configurations.PlaybackAudioConfiguration getPlaybackAudioConfiguration() {
            r0 = this;
            com.apple.android.music.playback.configurations.PlaybackAudioConfiguration r0 = super.getPlaybackAudioConfiguration()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.lang.String getPlaybackQueueDatabaseName() {
            r0 = this;
            java.lang.String r0 = "playback_queue.sqlitedb"
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ java.io.File getPlaybackQueueStorageDirectory() {
            r0 = this;
            java.io.File r0 = super.getPlaybackQueueStorageDirectory()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ com.apple.android.music.playback.configurations.PlaybackStoreConfiguration getPlaybackStoreConfiguration() {
            r0 = this;
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = super.getPlaybackStoreConfiguration()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy getPlaybackStoreConfigurationProxy() {
            r0 = this;
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r0 = super.getPlaybackStoreConfigurationProxy()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ java.io.File getPlayerStorageDirectory() {
            r0 = this;
            java.io.File r0 = super.getPlayerStorageDirectory()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ int getPreferredVariant(boolean r1) {
            r0 = this;
            int r0 = super.getPreferredVariant(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean getShouldSuppressDrc() {
            r0 = this;
            boolean r0 = super.getShouldSuppressDrc()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.lang.String getStoreFront() {
            r0 = this;
            lb.b r0 = D1.v.e()
            java.lang.String r0 = r0.k()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean getSupportsDialogs() {
            r0 = this;
            lb.a r0 = Oc.c.h()
            r0.a()
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.lang.String getUserAgent() {
            r0 = this;
            Oc.c.h()
            java.lang.String r0 = p243lb.a.j()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isAssetCacheEnabled() {
            r0 = this;
            boolean r0 = super.isAssetCacheEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isAtmosEnabled() {
            r0 = this;
            boolean r0 = super.isAtmosEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isAutomotive() {
            r0 = this;
            lb.a r0 = Oc.c.h()
            boolean r0 = r0.m()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isBitStreamSwitchingEnabled() {
            r0 = this;
            boolean r0 = super.isBitStreamSwitchingEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isCharlesProxyEnabled() {
            r0 = this;
            lb.a r0 = Oc.c.h()
            r0.n()
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isConnectedToWifi() {
            r0 = this;
            boolean r0 = super.isConnectedToWifi()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isEnhancedAudioEnabled() {
            r0 = this;
            boolean r0 = super.isEnhancedAudioEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isExplicitContentAllowed() {
            r0 = this;
            boolean r0 = super.isExplicitContentAllowed()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isForceTrackSelectionEnabled() {
            r0 = this;
            boolean r0 = super.isForceTrackSelectionEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isHighBitrateAtmosEnabled() {
            r0 = this;
            boolean r0 = super.isHighBitrateAtmosEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isHlsStreamingEnabled() {
            r0 = this;
            boolean r0 = super.isHlsStreamingEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isHostReachable(java.lang.String r1) {
            r0 = this;
            boolean r0 = super.isHostReachable(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isLosslessEnabled() {
            r0 = this;
            boolean r0 = super.isLosslessEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isSubscriptionEnabled() {
            r0 = this;
            boolean r0 = super.isSubscriptionEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean isVolumeNormalizationEnabled() {
            r0 = this;
            boolean r0 = super.isVolumeNormalizationEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener
    public /* bridge */ /* synthetic */ void onAssetCacheSizeChanged() {
            r0 = this;
            super.onAssetCacheSizeChanged()
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener
    public /* bridge */ /* synthetic */ void onAudioQualityChanged() {
            r0 = this;
            super.onAudioQualityChanged()
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener
    public /* bridge */ /* synthetic */ void onContentRestrictionPreferencesChanged() {
            r0 = this;
            super.onContentRestrictionPreferencesChanged()
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener
    public /* bridge */ /* synthetic */ void onVolumeNormalizationChanged() {
            r0 = this;
            super.onVolumeNormalizationChanged()
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean pingAppleCaptivePortal() {
            r0 = this;
            boolean r0 = super.pingAppleCaptivePortal()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void removeListener(com.apple.android.music.playback.player.MediaPlayerContext.Listener r1) {
            r0 = this;
            super.removeListener(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void setAssetInfoRefreshListener(com.apple.android.music.playback.player.MediaPlayerContext.AssetInfoRefreshListener r1) {
            r0 = this;
            super.setAssetInfoRefreshListener(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void setBitStreamSwitching(boolean r1) {
            r0 = this;
            super.setBitStreamSwitching(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void setShouldSuppressDrc(boolean r1) {
            r0 = this;
            super.setShouldSuppressDrc(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ void setUseDefaultBandwidthMeter(boolean r1) {
            r0 = this;
            super.setUseDefaultBandwidthMeter(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean shouldPlayHighQualityAssetOnCellular() {
            r0 = this;
            boolean r0 = super.shouldPlayHighQualityAssetOnCellular()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean shouldStreamHlsAlways() {
            r0 = this;
            boolean r0 = super.shouldStreamHlsAlways()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean shouldUseLeaseForSubscriptionPlayback() {
            r0 = this;
            boolean r0 = super.shouldUseLeaseForSubscriptionPlayback()
            return r0
    }

    @Override // com.apple.android.music.playback.player.BaseMediaPlayerContext, com.apple.android.music.playback.player.MediaPlayerContext
    public /* bridge */ /* synthetic */ boolean useDefaultBandwidthMeter() {
            r0 = this;
            boolean r0 = super.useDefaultBandwidthMeter()
            return r0
    }
}
