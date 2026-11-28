.class final Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetRequest;
.super Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;
.source "MusicApp"


# static fields
.field private static final BAG_KEY:Ljava/lang/String; = "redownloadProduct"

.field private static final TAG:Ljava/lang/String; = "PurchaseAssetRequest"


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;Landroid/os/Looper;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;Landroid/os/Looper;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private assetInfoFromCacheByOtherProtectionType(J[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromCache(J[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    const-string v1, ", title = "

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 11
    .line 12
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 17
    .line 18
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance p2, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string p3, "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PURCHASE_DP_INFO. id = "

    .line 25
    .line 26
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_0
    const/4 v0, 0x6

    .line 40
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromCache(J[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 47
    .line 48
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 53
    .line 54
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    new-instance p3, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string v0, "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PURCHASE_SINF. id = "

    .line 61
    .line 62
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    return-object p1

    .line 75
    :cond_1
    const/4 p0, 0x0

    .line 76
    return-object p0
.end method

.method private assetInfoFromCacheByPastisProtectionType(J[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromCache(J[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 3
    .line 4
    .line 5
    move-result-object p3

    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 15
    .line 16
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance p2, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v0, "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PASTIS_FMP4. id = "

    .line 23
    .line 24
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, ", title = "

    .line 31
    .line 32
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    return-object p3

    .line 39
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPreferredFlavors()[Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    if-eqz p3, :cond_1

    .line 44
    .line 45
    array-length v0, p3

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetRequest;->assetInfoFromCacheByOtherProtectionType(J[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_1
    new-instance p0, Ljava/io/IOException;

    .line 54
    .line 55
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p2, "No asset flavors specified"

    .line 58
    .line 59
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    throw p0
.end method

.method private assetInfoFromNetwork(JLjava/lang/String;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/model/UnhandledDialogException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetRequest;->assetInfoFromPurchasePlaybackRequest(JLjava/lang/String;[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Llb/a;->a()LCk/b0;

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method private assetInfoFromPurchasePlaybackRequest(JLjava/lang/String;[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->INSTANCE:Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;

    .line 2
    .line 3
    const-string v3, "redownloadProduct"

    .line 4
    .line 5
    const/4 v6, 0x1

    .line 6
    move-wide v1, p1

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p4

    .line 9
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->requestPlaybackAsset(JLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private assetInfoFromWebPlaybackRequest(JI)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 3

    .line 1
    const-string v0, "clientType"

    .line 2
    .line 3
    const-string v1, "3"

    .line 4
    .line 5
    invoke-static {v0, v1}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 12
    .line 13
    invoke-interface {v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-direct {v1, v2, p1, p2, v0}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;-><init>(Landroid/content/Context;JLjava/util/Map;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->run()I

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 24
    .line 25
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {v1, p1, p2, p0, p3}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->assetInfoForFlavor(JLjava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method


# virtual methods
.method public requestAsset()Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPlaybackStoreId(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 14
    .line 15
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isHlsStreamingEnabled()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v4, 0x1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isHlsConfigurationValid()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 30
    .line 31
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-ne v1, v4, :cond_0

    .line 36
    .line 37
    move v1, v4

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v1, v7

    .line 40
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPreferredFlavors()[Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    if-eqz v5, :cond_7

    .line 45
    .line 46
    array-length v6, v5

    .line 47
    if-eqz v6, :cond_7

    .line 48
    .line 49
    iget-object v6, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 50
    .line 51
    invoke-interface {v6}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    iget-object v8, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 56
    .line 57
    invoke-interface {v8}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    iget-object v9, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 62
    .line 63
    invoke-interface {v9}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 64
    .line 65
    .line 66
    move-result v9

    .line 67
    iget-object v10, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 68
    .line 69
    invoke-interface {v10}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isHlsStreamingEnabled()Z

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isHlsConfigurationValid()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-static {v5}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v11

    .line 81
    const-string v12, "requestAsset() playbackStoreId: "

    .line 82
    .line 83
    const-string v13, ", title: "

    .line 84
    .line 85
    const-string v14, ", itemType:"

    .line 86
    .line 87
    invoke-static {v12, v6, v13, v8, v14}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v8, ", isHlsStreamingEnabled: "

    .line 95
    .line 96
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string v8, ", isHlsConfigurationValid: "

    .line 103
    .line 104
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v0, ", preferredFlavors: "

    .line 111
    .line 112
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v0, ", endpointType: 1"

    .line 119
    .line 120
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 124
    .line 125
    const/4 v6, 0x1

    .line 126
    invoke-virtual {p0, v0, v6, v4}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromDownload(Lcom/apple/android/music/playback/model/PlayerMediaItem;II)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    const-string v8, ", assetInfo: "

    .line 131
    .line 132
    const-string v9, ", title = "

    .line 133
    .line 134
    if-eqz v0, :cond_1

    .line 135
    .line 136
    invoke-virtual {p0, v4, v7}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->shouldWaitForLease(ZZ)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->requestLease(Z)V

    .line 141
    .line 142
    .line 143
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 144
    .line 145
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 150
    .line 151
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    const-string v3, "Using asset info from download: id = "

    .line 156
    .line 157
    invoke-static {v3, v1, v9, v2, v8}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->throwIfAgeVerificationNeeded()V

    .line 165
    .line 166
    .line 167
    return-object v0

    .line 168
    :cond_1
    if-eqz v1, :cond_2

    .line 169
    .line 170
    invoke-direct {p0, v2, v3, v5}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetRequest;->assetInfoFromCacheByPastisProtectionType(J[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    goto :goto_1

    .line 175
    :cond_2
    invoke-direct {p0, v2, v3, v5}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetRequest;->assetInfoFromCacheByOtherProtectionType(J[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    :goto_1
    if-eqz v0, :cond_3

    .line 180
    .line 181
    invoke-virtual {p0, v7, v4}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->shouldWaitForLease(ZZ)Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->requestLease(Z)V

    .line 186
    .line 187
    .line 188
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 189
    .line 190
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 195
    .line 196
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    const-string v3, "Using asset info from cache: id = "

    .line 201
    .line 202
    invoke-static {v3, v1, v9, v2, v8}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->throwIfAgeVerificationNeeded()V

    .line 210
    .line 211
    .line 212
    return-object v0

    .line 213
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 214
    .line 215
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_6

    .line 220
    .line 221
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->checkCaptivePortal()V

    .line 222
    .line 223
    .line 224
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 225
    .line 226
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointParams()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    if-eqz v4, :cond_5

    .line 231
    .line 232
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-nez v0, :cond_5

    .line 237
    .line 238
    move-object v1, p0

    .line 239
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetRequest;->assetInfoFromNetwork(JLjava/lang/String;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    if-eqz p0, :cond_4

    .line 244
    .line 245
    invoke-virtual {v1, v7, v7}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->shouldWaitForLease(ZZ)Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->requestLease(Z)V

    .line 250
    .line 251
    .line 252
    return-object p0

    .line 253
    :cond_4
    new-instance p0, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;

    .line 254
    .line 255
    iget-object v0, v1, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 256
    .line 257
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 258
    .line 259
    .line 260
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 261
    .line 262
    .line 263
    throw p0

    .line 264
    :cond_5
    new-instance p0, Ljava/io/IOException;

    .line 265
    .line 266
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 267
    .line 268
    const-string v1, "Invalid request parameters specified"

    .line 269
    .line 270
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 274
    .line 275
    .line 276
    throw p0

    .line 277
    :cond_6
    new-instance p0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 278
    .line 279
    const-string v0, "Network is unreachable with current settings"

    .line 280
    .line 281
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    throw p0

    .line 285
    :cond_7
    new-instance p0, Ljava/io/IOException;

    .line 286
    .line 287
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 288
    .line 289
    const-string v1, "No asset flavors specified"

    .line 290
    .line 291
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 295
    .line 296
    .line 297
    throw p0
.end method
