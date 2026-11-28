.class final Lcom/apple/android/music/playback/player/mediasource/AccountLessAssetRequest;
.super Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "AccountLessAssetRequest"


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

.method private assetInfoFromItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    return-object v2

    .line 10
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_5

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    goto :goto_5

    .line 23
    :cond_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPlaybackStoreId(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J

    .line 24
    .line 25
    .line 26
    move-result-wide v4

    .line 27
    invoke-static {v0}, Landroid/webkit/URLUtil;->isFileUrl(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const/4 v2, 0x1

    .line 36
    if-eq v1, v2, :cond_3

    .line 37
    .line 38
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    const/4 v1, 0x5

    .line 43
    if-ne p1, v1, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const-string p1, "480p"

    .line 47
    .line 48
    :goto_0
    move-object v8, p1

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    :goto_1
    const-string p1, "HQ"

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :goto_2
    new-instance v3, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 54
    .line 55
    if-eqz p0, :cond_4

    .line 56
    .line 57
    sget-object p0, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->CACHED:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 58
    .line 59
    :goto_3
    move-object v11, p0

    .line 60
    goto :goto_4

    .line 61
    :cond_4
    sget-object p0, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :goto_4
    const/4 v9, 0x3

    .line 65
    const/4 v10, 0x1

    .line 66
    move-wide v6, v4

    .line 67
    invoke-direct/range {v3 .. v11}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return-object v3

    .line 74
    :cond_5
    :goto_5
    return-object v2
.end method


# virtual methods
.method public requestAsset()Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AccountLessAssetRequest;->assetInfoFromItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPlaybackStoreId(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPreferredFlavors()[Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eqz v2, :cond_7

    .line 21
    .line 22
    array-length v3, v2

    .line 23
    if-eqz v3, :cond_7

    .line 24
    .line 25
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 30
    .line 31
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-static {v2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    filled-new-array {v3, v4, v5}, [Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const-string v4, "Requesting asset: id = %d, title = %s, flavors = %s"

    .line 44
    .line 45
    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->isCellularDataSaverEnabled()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    const/4 v4, 0x1

    .line 53
    const/4 v5, 0x0

    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    aget-object v3, v2, v5

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 60
    .line 61
    invoke-interface {v3}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isConnectedToWifi()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    aget-object v3, v2, v5

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    array-length v3, v2

    .line 71
    sub-int/2addr v3, v4

    .line 72
    aget-object v3, v2, v3

    .line 73
    .line 74
    :goto_0
    const/4 v5, 0x3

    .line 75
    invoke-static {v0, v1, v5, v3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->getAssetInfo(JILjava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    if-eqz v5, :cond_3

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->throwIfAgeVerificationNeeded()V

    .line 82
    .line 83
    .line 84
    return-object v5

    .line 85
    :cond_3
    invoke-static {v0, v1, v4, v3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->getAssetInfo(JILjava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-eqz v0, :cond_4

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->throwIfAgeVerificationNeeded()V

    .line 92
    .line 93
    .line 94
    return-object v0

    .line 95
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 96
    .line 97
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_6

    .line 102
    .line 103
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;

    .line 104
    .line 105
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 106
    .line 107
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 112
    .line 113
    .line 114
    move-result-wide v3

    .line 115
    invoke-direct {v0, v3, v4}, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;-><init>(J)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->run()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->assetInfoForFlavor([Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadUrl()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    if-eqz v1, :cond_5

    .line 132
    .line 133
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadUrl()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-nez v1, :cond_5

    .line 142
    .line 143
    return-object v0

    .line 144
    :cond_5
    new-instance v0, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;

    .line 145
    .line 146
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 147
    .line 148
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 149
    .line 150
    .line 151
    throw v0

    .line 152
    :cond_6
    new-instance p0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 153
    .line 154
    const-string v0, "Network is unreachable with current settings"

    .line 155
    .line 156
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_7
    new-instance p0, Ljava/io/IOException;

    .line 161
    .line 162
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 163
    .line 164
    const-string v1, "No asset flavors specified"

    .line 165
    .line 166
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 170
    .line 171
    .line 172
    throw p0
.end method
