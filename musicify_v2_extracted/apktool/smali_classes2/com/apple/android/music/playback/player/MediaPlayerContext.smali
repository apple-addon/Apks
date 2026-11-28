.class public interface abstract Lcom/apple/android/music/playback/player/MediaPlayerContext;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;,
        Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;
    }
.end annotation


# virtual methods
.method public abstract addListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V
.end method

.method public abstract canMakeNetworkRequestWithCurrentConditions()Z
.end method

.method public abstract canPlayItemWithCurrentRestrictions(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
.end method

.method public abstract canPlayVideoFlavorType(Ljava/lang/String;)Z
.end method

.method public abstract canWriteToPlaybackCache()Z
.end method

.method public abstract clearData()V
.end method

.method public abstract getAcceptLanguage()Ljava/lang/String;
.end method

.method public abstract getAgeVerificationExpirationDate()J
.end method

.method public abstract getApplicationContext()Landroid/content/Context;
.end method

.method public abstract getAssetCacheDirectory()Ljava/io/File;
.end method

.method public abstract getAssetCacheSize()J
.end method

.method public abstract getAssetInfoRefreshListener()Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;
.end method

.method public abstract getAudioQualitySetting()Lcom/apple/android/music/playback/model/AudioQuality;
.end method

.method public abstract getConnectivityChecker()Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;
.end method

.method public abstract getCrossFadeDuration()I
.end method

.method public abstract getCrossFadeState()I
.end method

.method public abstract getDeveloperToken()Ljava/lang/String;
.end method

.method public abstract getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;
.end method

.method public abstract getFairPlaySubscriptionInformation()Ljava/lang/String;
.end method

.method public abstract getFootHillCacheDirectory()Ljava/io/File;
.end method

.method public abstract getForceSelectedTrackVariants()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getHlsVariant(Z)I
.end method

.method public abstract getMusicUserToken()Ljava/lang/String;
.end method

.method public abstract getPlayActivityDatabaseName()Ljava/lang/String;
.end method

.method public abstract getPlaybackAudioConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;
.end method

.method public abstract getPlaybackQueueDatabaseName()Ljava/lang/String;
.end method

.method public abstract getPlaybackQueueStorageDirectory()Ljava/io/File;
.end method

.method public abstract getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
.end method

.method public abstract getPlaybackStoreConfigurationProxy()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
.end method

.method public abstract getPlayerStorageDirectory()Ljava/io/File;
.end method

.method public abstract getPreferredVariant(Z)I
.end method

.method public abstract getShouldSuppressDrc()Z
.end method

.method public abstract getStoreFront()Ljava/lang/String;
.end method

.method public abstract getSupportsDialogs()Z
.end method

.method public abstract getUserAgent()Ljava/lang/String;
.end method

.method public abstract isAssetCacheEnabled()Z
.end method

.method public abstract isAtmosEnabled()Z
.end method

.method public abstract isAutomotive()Z
.end method

.method public abstract isBitStreamSwitchingEnabled()Z
.end method

.method public abstract isCharlesProxyEnabled()Z
.end method

.method public abstract isConnectedToWifi()Z
.end method

.method public abstract isExplicitContentAllowed()Z
.end method

.method public abstract isForceTrackSelectionEnabled()Z
.end method

.method public abstract isHighBitrateAtmosEnabled()Z
.end method

.method public abstract isHlsStreamingEnabled()Z
.end method

.method public abstract isHostReachable(Ljava/lang/String;)Z
.end method

.method public abstract isLosslessEnabled()Z
.end method

.method public abstract isSubscriptionEnabled()Z
.end method

.method public abstract isVolumeNormalizationEnabled()Z
.end method

.method public abstract pingAppleCaptivePortal()Z
.end method

.method public abstract removeListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V
.end method

.method public abstract setAssetInfoRefreshListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;)V
.end method

.method public abstract setBitStreamSwitching(Z)V
.end method

.method public abstract setShouldSuppressDrc(Z)V
.end method

.method public abstract setUseDefaultBandwidthMeter(Z)V
.end method

.method public abstract shouldPlayHighQualityAssetOnCellular()Z
.end method

.method public abstract shouldStreamHlsAlways()Z
.end method

.method public abstract shouldUseLeaseForSubscriptionPlayback()Z
.end method

.method public abstract useDefaultBandwidthMeter()Z
.end method
