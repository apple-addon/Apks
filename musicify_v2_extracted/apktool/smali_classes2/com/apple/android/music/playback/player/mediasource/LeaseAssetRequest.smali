.class final Lcom/apple/android/music/playback/player/mediasource/LeaseAssetRequest;
.super Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "LeaseAssetRequest"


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

.method private assetInfoFromCacheByOtherProtectionType(J[Ljava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 p4, 0x3

    .line 2
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromCache(J[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 9
    .line 10
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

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
    new-instance p3, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string p4, "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_SUBSCRIPTION. id = "

    .line 23
    .line 24
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p2, ", title = "

    .line 31
    .line 32
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_0
    const/4 p0, 0x0

    .line 40
    return-object p0
.end method

.method private assetInfoFromCacheByPastisProtectionType(J[Ljava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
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
    move-result-object v0

    .line 6
    if-eqz v0, :cond_0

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
    const-string p3, "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PASTIS_FMP4. id = "

    .line 23
    .line 24
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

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
    return-object v0

    .line 39
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/LeaseAssetRequest;->assetInfoFromCacheByOtherProtectionType(J[Ljava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method private assetInfoFromNetwork(J[Ljava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p3}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v3, "assetInfoFromNetwork() called with: title="

    .line 14
    .line 15
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, ", playbackStoreId="

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v0, ", sortedPreferredFlavors="

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    array-length v0, p3

    .line 38
    const/4 v1, 0x0

    .line 39
    :goto_0
    if-ge v1, v0, :cond_1

    .line 40
    .line 41
    aget-object v2, p3, v1

    .line 42
    .line 43
    invoke-virtual {p0, p1, p2, v2, p4}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromFastPlaybackData(JLjava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    if-eqz v3, :cond_0

    .line 48
    .line 49
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 50
    .line 51
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance p3, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string p4, "assetInfoFromNetwork() found FastPlayback for title: "

    .line 58
    .line 59
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p0, ", playbackStoreId: "

    .line 66
    .line 67
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string p0, ", flavor: "

    .line 74
    .line 75
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string p0, ", mediaAssetInfo: "

    .line 82
    .line 83
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    return-object v3

    .line 90
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromMediaApi(J[Ljava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 94
    .line 95
    .line 96
    move-result-object p4

    .line 97
    if-eqz p4, :cond_2

    .line 98
    .line 99
    return-object p4

    .line 100
    :cond_2
    :try_start_0
    iget-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 101
    .line 102
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 103
    .line 104
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackQueryParams()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-interface {p4, p1, p2, v0, p3}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->requestAsset(JLjava/lang/String;[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_3

    .line 113
    .line 114
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFlavor()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->toString()Ljava/lang/String;
    :try_end_0
    .catch Landroid/os/OperationCanceledException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 118
    .line 119
    .line 120
    return-object p1

    .line 121
    :catch_0
    move-exception p1

    .line 122
    goto :goto_1

    .line 123
    :catch_1
    move-exception p1

    .line 124
    goto :goto_2

    .line 125
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    :cond_3
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 133
    .line 134
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 139
    .line 140
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-static {p3}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    const-string p3, "assetInfoFromNetwork() could not find any available asset. playbackStoreId: "

    .line 149
    .line 150
    const-string p4, ", title: "

    .line 151
    .line 152
    const-string v0, ", sortedPreferredFlavors: "

    .line 153
    .line 154
    invoke-static {p3, p1, p4, p0, v0}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const/4 p0, 0x0

    .line 162
    return-object p0
.end method

.method private assetInfoFromTrailerMediaItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 9

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 5
    .line 6
    const/4 v7, 0x1

    .line 7
    sget-object v8, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->UNKNOWN:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 8
    .line 9
    const-wide/16 v1, 0x0

    .line 10
    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    const-string v5, "sdmv"

    .line 14
    .line 15
    const/4 v6, 0x3

    .line 16
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method private shouldUseAssetForPlayback(Lcom/apple/android/music/playback/model/MediaAssetInfo;[Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFlavor()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    aget-object p2, p2, v0

    .line 7
    .line 8
    invoke-static {p1, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 15
    .line 16
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return v0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method


# virtual methods
.method public postRequestAsset(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    .locals 9

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eqz p1, :cond_5

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getType()Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD_WITH_MINISINF:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 12
    .line 13
    if-eq v1, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getType()Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->CACHE_WITH_MINISINF:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 20
    .line 21
    if-eq v1, v2, :cond_0

    .line 22
    .line 23
    goto/16 :goto_5

    .line 24
    .line 25
    :cond_0
    const/4 p1, 0x4

    .line 26
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPlaybackStoreId(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPreferredFlavors()[Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    if-eqz v3, :cond_4

    .line 37
    .line 38
    array-length v4, v3

    .line 39
    if-eqz v4, :cond_4

    .line 40
    .line 41
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 42
    .line 43
    iget-object v5, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 44
    .line 45
    invoke-interface {v5}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackQueryParams()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-interface {v4, v1, v2, v5, v3}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->requestAsset(JLjava/lang/String;[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    if-nez v3, :cond_1

    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    sget-object v4, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 57
    .line 58
    invoke-virtual {v4, v3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->addAssetInfo(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 62
    .line 63
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFlavor()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    sget-object v6, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->INSTANCE:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 72
    .line 73
    invoke-virtual {v6, v4, v5}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->cleanCache(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    sget-object v4, Lcom/apple/android/music/playback/model/MediaAssetFlavorType;->AUDIO_FLAVORS_SORTED:[Ljava/lang/String;

    .line 77
    .line 78
    array-length v6, v4

    .line 79
    add-int/lit8 v6, v6, -0x1

    .line 80
    .line 81
    :goto_0
    if-ltz v6, :cond_3

    .line 82
    .line 83
    aget-object v7, v4, v6

    .line 84
    .line 85
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    if-eqz v8, :cond_2

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    sget-object v8, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 93
    .line 94
    invoke-virtual {v8, v1, v2, v7}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->removeAsset(JLjava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    add-int/lit8 v6, v6, -0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :catch_0
    move-exception v0

    .line 101
    goto :goto_2

    .line 102
    :catch_1
    move-exception v0

    .line 103
    goto :goto_3

    .line 104
    :cond_3
    :goto_1
    invoke-virtual {p0, v0, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_4
    new-instance v0, Ljava/io/IOException;

    .line 113
    .line 114
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 115
    .line 116
    const-string v2, "No asset flavors specified"

    .line 117
    .line 118
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    throw v0
    :try_end_0
    .catch Landroid/os/OperationCanceledException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 125
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 133
    .line 134
    .line 135
    goto :goto_4

    .line 136
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 144
    .line 145
    .line 146
    :goto_4
    return-void

    .line 147
    :cond_5
    :goto_5
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public requestAsset()Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 10
    .line 11
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 16
    .line 17
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    filled-new-array {v2, v3, v1}, [Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v3, "requestAsset() title: %s, type: %d, assetUrl: %s"

    .line 30
    .line 31
    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    iget-object v2, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 35
    .line 36
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/4 v3, 0x7

    .line 41
    if-ne v2, v3, :cond_0

    .line 42
    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_0

    .line 50
    .line 51
    iget-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/LeaseAssetRequest;->assetInfoFromTrailerMediaItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    return-object v0

    .line 58
    :cond_0
    iget-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPlaybackStoreId(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J

    .line 61
    .line 62
    .line 63
    move-result-wide v1

    .line 64
    iget-object v4, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 65
    .line 66
    invoke-interface {v4}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getCrossFadeState()I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    const/4 v5, 0x2

    .line 71
    const/4 v6, 0x1

    .line 72
    if-eq v4, v5, :cond_1

    .line 73
    .line 74
    move v4, v6

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    const/4 v4, 0x0

    .line 77
    :goto_0
    if-eqz v4, :cond_2

    .line 78
    .line 79
    iget-object v5, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 80
    .line 81
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->fetchAudioAnalysisIfAvailable(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    iget-object v5, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 85
    .line 86
    invoke-interface {v5}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    iget-object v8, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 91
    .line 92
    invoke-interface {v8}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isHlsStreamingEnabled()Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-eqz v8, :cond_3

    .line 97
    .line 98
    invoke-interface {v5}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isHlsConfigurationValid()Z

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    if-eqz v8, :cond_3

    .line 103
    .line 104
    iget-object v8, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 105
    .line 106
    invoke-interface {v8}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-ne v8, v6, :cond_3

    .line 111
    .line 112
    move v8, v6

    .line 113
    goto :goto_1

    .line 114
    :cond_3
    const/4 v8, 0x0

    .line 115
    :goto_1
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPreferredFlavors()[Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    if-eqz v9, :cond_a

    .line 120
    .line 121
    array-length v10, v9

    .line 122
    if-eqz v10, :cond_a

    .line 123
    .line 124
    if-eqz v8, :cond_4

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_4
    const/4 v3, 0x3

    .line 128
    :goto_2
    iget-object v11, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 129
    .line 130
    invoke-interface {v11}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v11

    .line 134
    iget-object v12, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 135
    .line 136
    invoke-interface {v12}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    iget-object v13, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 141
    .line 142
    invoke-interface {v13}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 143
    .line 144
    .line 145
    move-result v13

    .line 146
    iget-object v14, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 147
    .line 148
    invoke-interface {v14}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isHlsStreamingEnabled()Z

    .line 149
    .line 150
    .line 151
    move-result v14

    .line 152
    invoke-interface {v5}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isHlsConfigurationValid()Z

    .line 153
    .line 154
    .line 155
    move-result v15

    .line 156
    invoke-static {v9}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    const-string v7, "requestAsset() title: "

    .line 161
    .line 162
    const-string v10, ", playbackStoreId: "

    .line 163
    .line 164
    move-wide/from16 v16, v1

    .line 165
    .line 166
    const-string v1, ", itemType:"

    .line 167
    .line 168
    invoke-static {v7, v11, v10, v12, v1}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    const-string v2, ", isHlsStreamingEnabled: "

    .line 176
    .line 177
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v2, ", isHlsConfigurationValid: "

    .line 184
    .line 185
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    const-string v2, ", preferredFlavors: "

    .line 192
    .line 193
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    const-string v2, ", shouldPlayHlsStream: "

    .line 200
    .line 201
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    const-string v2, ", endpointType: 3, protectionType: "

    .line 208
    .line 209
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    const-string v2, ", shouldFetchAudioAnalysis: "

    .line 216
    .line 217
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    iget-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 224
    .line 225
    const/4 v2, 0x3

    .line 226
    invoke-virtual {v0, v1, v2, v3}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromDownload(Lcom/apple/android/music/playback/model/PlayerMediaItem;II)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    if-eqz v1, :cond_5

    .line 231
    .line 232
    const/4 v2, 0x1

    .line 233
    const/4 v3, 0x0

    .line 234
    invoke-virtual {v0, v2, v3}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->shouldWaitForLease(ZZ)Z

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    iget-object v3, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 239
    .line 240
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 249
    .line 250
    .line 251
    move-result-object v5

    .line 252
    filled-new-array {v3, v4, v5, v1}, [Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    const-string v4, "requestAsset() Using downloadedAssetInfo. title = %s, id = %d, shouldWaitForLease = %s, downloadedAssetInfo: %s"

    .line 257
    .line 258
    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->throwIfAgeVerificationNeeded()V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->requestLease(Z)V

    .line 265
    .line 266
    .line 267
    return-object v1

    .line 268
    :cond_5
    if-eqz v8, :cond_6

    .line 269
    .line 270
    move-wide/from16 v1, v16

    .line 271
    .line 272
    invoke-direct {v0, v1, v2, v9, v5}, Lcom/apple/android/music/playback/player/mediasource/LeaseAssetRequest;->assetInfoFromCacheByPastisProtectionType(J[Ljava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    goto :goto_3

    .line 277
    :cond_6
    move-wide/from16 v1, v16

    .line 278
    .line 279
    invoke-direct {v0, v1, v2, v9, v5}, Lcom/apple/android/music/playback/player/mediasource/LeaseAssetRequest;->assetInfoFromCacheByOtherProtectionType(J[Ljava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    :goto_3
    const-string v4, ", assetInfo: "

    .line 284
    .line 285
    const-string v6, ", shouldWaitForLease: "

    .line 286
    .line 287
    const-string v7, ", id = "

    .line 288
    .line 289
    if-eqz v3, :cond_7

    .line 290
    .line 291
    invoke-direct {v0, v3, v9}, Lcom/apple/android/music/playback/player/mediasource/LeaseAssetRequest;->shouldUseAssetForPlayback(Lcom/apple/android/music/playback/model/MediaAssetInfo;[Ljava/lang/String;)Z

    .line 292
    .line 293
    .line 294
    move-result v8

    .line 295
    if-eqz v8, :cond_7

    .line 296
    .line 297
    const/4 v8, 0x1

    .line 298
    const/4 v11, 0x0

    .line 299
    invoke-virtual {v0, v11, v8}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->shouldWaitForLease(ZZ)Z

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    iget-object v2, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 304
    .line 305
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    iget-object v5, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 310
    .line 311
    invoke-interface {v5}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v5

    .line 315
    const-string v8, "requestAsset() Using cachedAssetInfo title = "

    .line 316
    .line 317
    invoke-static {v8, v2, v7, v5, v6}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->throwIfAgeVerificationNeeded()V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->requestLease(Z)V

    .line 334
    .line 335
    .line 336
    return-object v3

    .line 337
    :cond_7
    iget-object v3, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 338
    .line 339
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    new-instance v8, Ljava/lang/StringBuilder;

    .line 344
    .line 345
    const-string v11, "requestAsset() No cache/download for title: "

    .line 346
    .line 347
    invoke-direct {v8, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v8, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    const-string v3, ". Fetching from network."

    .line 360
    .line 361
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    iget-object v3, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 365
    .line 366
    invoke-interface {v3}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 367
    .line 368
    .line 369
    move-result v3

    .line 370
    if-eqz v3, :cond_9

    .line 371
    .line 372
    invoke-direct {v0, v1, v2, v9, v5}, Lcom/apple/android/music/playback/player/mediasource/LeaseAssetRequest;->assetInfoFromNetwork(J[Ljava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    if-eqz v1, :cond_8

    .line 377
    .line 378
    const/4 v3, 0x0

    .line 379
    invoke-virtual {v0, v3, v3}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->shouldWaitForLease(ZZ)Z

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    iget-object v3, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 384
    .line 385
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    iget-object v5, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 390
    .line 391
    invoke-interface {v5}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v5

    .line 395
    const-string v8, "requestAsset() Using assetInfo fetched from network. title = "

    .line 396
    .line 397
    invoke-static {v8, v3, v7, v5, v6}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->requestLease(Z)V

    .line 411
    .line 412
    .line 413
    return-object v1

    .line 414
    :cond_8
    new-instance v1, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;

    .line 415
    .line 416
    iget-object v0, v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 417
    .line 418
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 419
    .line 420
    .line 421
    invoke-static {v1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 422
    .line 423
    .line 424
    throw v1

    .line 425
    :cond_9
    new-instance v0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 426
    .line 427
    const-string v1, "Network is unreachable with current settings"

    .line 428
    .line 429
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>(Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    throw v0

    .line 433
    :cond_a
    new-instance v0, Ljava/io/IOException;

    .line 434
    .line 435
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 436
    .line 437
    const-string v2, "No asset flavors specified"

    .line 438
    .line 439
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 443
    .line 444
    .line 445
    throw v0
.end method
