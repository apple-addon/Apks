.class public Lcom/apple/android/music/playback/player/AppMediaPlayerContext;
.super Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/connectivity/FuseConnectivityChecker;

    invoke-direct {v0}, Lcom/apple/android/music/playback/connectivity/FuseConnectivityChecker;-><init>()V

    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;-><init>(Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;-><init>(Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;)V

    return-void
.end method

.method public static synthetic a(Ljava/lang/StringBuilder;LS8/f;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/AppMediaPlayerContext;->lambda$getFairPlaySubscriptionInformation$0(Ljava/lang/StringBuilder;LS8/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static lambda$getFairPlaySubscriptionInformation$0(Ljava/lang/StringBuilder;LS8/f;)V
    .locals 2

    .line 1
    iget p1, p1, LS8/f;->b:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const-string p1, "kFPSubscriptionInitialState"

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    const-string p1, "kFPSubscriptionCanStreamContent"

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 v0, 0x2

    .line 15
    if-ne p1, v0, :cond_2

    .line 16
    .line 17
    const-string p1, "kFPSubscriptionCanPlayContent"

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_2
    const/4 v0, 0x3

    .line 21
    if-ne p1, v0, :cond_3

    .line 22
    .line 23
    const-string p1, "kFPSubscriptionCanStreamAndPlayContent"

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_3
    const/4 v0, 0x4

    .line 27
    if-ne p1, v0, :cond_4

    .line 28
    .line 29
    const-string p1, "kFPSubscriptionCanPlayContentButExpired"

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_4
    const/16 v0, 0x8

    .line 33
    .line 34
    if-ne p1, v0, :cond_5

    .line 35
    .line 36
    const-string p1, "kFPSubscriptionHasBeenCleaned"

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_5
    const/16 v0, 0x9

    .line 40
    .line 41
    if-ne p1, v0, :cond_6

    .line 42
    .line 43
    const-string p1, "kFPSubscriptionHasBeenRemoved"

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_6
    const-string v0, "Unknown Subscription State: "

    .line 47
    .line 48
    invoke-static {p1, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    :goto_0
    const-string v0, "\n"

    .line 53
    .line 54
    const-string v1, "fairplaySubscriptionStatus: subscriptionStatus "

    .line 55
    .line 56
    invoke-static {p0, v0, v1, p1}, LT1/a;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public bridge synthetic addListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->addListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic canMakeNetworkRequestWithCurrentConditions()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic canPlayItemWithCurrentRestrictions(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->canPlayItemWithCurrentRestrictions(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic canPlayVideoFlavorType(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->canPlayVideoFlavorType(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic canWriteToPlaybackCache()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->canWriteToPlaybackCache()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic clearData()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->clearData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic getAcceptLanguage()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getAcceptLanguage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getAgeVerificationExpirationDate()J
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getAgeVerificationExpirationDate()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public bridge synthetic getApplicationContext()Landroid/content/Context;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic getAssetCacheDirectory()Ljava/io/File;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getAssetCacheDirectory()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic getAssetCacheSize()J
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getAssetCacheSize()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public bridge synthetic getAssetInfoRefreshListener()Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getAssetInfoRefreshListener()Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic getAudioQualitySetting()Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getAudioQualitySetting()Lcom/apple/android/music/playback/model/AudioQuality;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getCacheRootDirectory()Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->applicationContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic getConnectivityChecker()Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getConnectivityChecker()Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic getCrossFadeDuration()I
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getCrossFadeDuration()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic getCrossFadeState()I
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getCrossFadeState()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public getDeveloperToken()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, ""

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getFairPlaySubscriptionInformation()Ljava/lang/String;
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-object p0, p0, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->a()Ljava/util/ArrayList;

    .line 12
    .line 13
    .line 14
    move-result-object p0
    :try_end_0
    .catch LR8/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v2, "Size of FP subscription: "

    .line 20
    .line 21
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lcom/apple/android/music/playback/player/a;

    .line 39
    .line 40
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/player/a;-><init>(Ljava/lang/StringBuilder;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->forEach(Ljava/util/function/Consumer;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :catch_0
    const-string p0, "Unable to retrieve fairplay subscription status"

    .line 52
    .line 53
    return-object p0
.end method

.method public getFileRootDirectory()Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->applicationContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic getFootHillCacheDirectory()Ljava/io/File;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getFootHillCacheDirectory()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic getForceSelectedTrackVariants()Ljava/util/Set;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getForceSelectedTrackVariants()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic getHlsVariant(Z)I
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getHlsVariant(Z)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public getMusicUserToken()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, ""

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlayActivityDatabaseName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "pafevents.db"

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic getPlaybackAudioConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getPlaybackAudioConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getPlaybackQueueDatabaseName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "playback_queue.sqlitedb"

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic getPlaybackQueueStorageDirectory()Ljava/io/File;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getPlaybackQueueStorageDirectory()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic getPlaybackStoreConfigurationProxy()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getPlaybackStoreConfigurationProxy()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic getPlayerStorageDirectory()Ljava/io/File;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getPlayerStorageDirectory()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic getPreferredVariant(Z)I
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getPreferredVariant(Z)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic getShouldSuppressDrc()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getShouldSuppressDrc()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public getStoreFront()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/b;->k()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getSupportsDialogs()Z
    .locals 0

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->a()LCk/b0;

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0
.end method

.method public getUserAgent()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Llb/a;->j()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public bridge synthetic isAssetCacheEnabled()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isAssetCacheEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic isAtmosEnabled()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isAtmosEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public isAutomotive()Z
    .locals 0

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->m()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public bridge synthetic isBitStreamSwitchingEnabled()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isBitStreamSwitchingEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public isCharlesProxyEnabled()Z
    .locals 0

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->n()Z

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public bridge synthetic isConnectedToWifi()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isConnectedToWifi()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic isEnhancedAudioEnabled()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isEnhancedAudioEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic isExplicitContentAllowed()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isExplicitContentAllowed()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic isForceTrackSelectionEnabled()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isForceTrackSelectionEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic isHighBitrateAtmosEnabled()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isHighBitrateAtmosEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic isHlsStreamingEnabled()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isHlsStreamingEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic isHostReachable(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isHostReachable(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic isLosslessEnabled()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isLosslessEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic isSubscriptionEnabled()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isSubscriptionEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic isVolumeNormalizationEnabled()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isVolumeNormalizationEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic onAssetCacheSizeChanged()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->onAssetCacheSizeChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onAudioQualityChanged()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->onAudioQualityChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onContentRestrictionPreferencesChanged()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->onContentRestrictionPreferencesChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onVolumeNormalizationChanged()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->onVolumeNormalizationChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic pingAppleCaptivePortal()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->pingAppleCaptivePortal()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic removeListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->removeListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setAssetInfoRefreshListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->setAssetInfoRefreshListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setBitStreamSwitching(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->setBitStreamSwitching(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setShouldSuppressDrc(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->setShouldSuppressDrc(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setUseDefaultBandwidthMeter(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->setUseDefaultBandwidthMeter(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic shouldPlayHighQualityAssetOnCellular()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->shouldPlayHighQualityAssetOnCellular()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic shouldStreamHlsAlways()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->shouldStreamHlsAlways()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic shouldUseLeaseForSubscriptionPlayback()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->shouldUseLeaseForSubscriptionPlayback()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic useDefaultBandwidthMeter()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->useDefaultBandwidthMeter()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
