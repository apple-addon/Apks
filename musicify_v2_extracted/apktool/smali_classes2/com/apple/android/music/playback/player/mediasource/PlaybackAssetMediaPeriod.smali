.class final Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/source/MediaPeriod;
.implements Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AssetMediaPeriod"


# instance fields
.field private final allocator:Lcom/google/android/exoplayer2/upstream/Allocator;

.field private assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

.field private final assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

.field private cachePeriod:Z

.field private createTimeMs:J

.field private final dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

.field private downloadAssetRequestMs:J

.field private final drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

.field private final eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field private final featureName:Ljava/lang/String;

.field private final id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

.field private final listener:Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;

.field private final mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

.field private mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

.field private mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

.field private periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

.field private prepareError:Ljava/io/IOException;

.field private preparePositionUs:J

.field private readingFromNetwork:Z

.field private selectTracksCalled:Z

.field private final sourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

.field private final startPosition:J

.field private final transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;Lcom/google/android/exoplayer2/upstream/TransferListener;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    invoke-static {p2}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    invoke-static {p3}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-static {p4}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-static {p5}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-static {p11}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 23
    .line 24
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 25
    .line 26
    iput-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

    .line 27
    .line 28
    iput-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;

    .line 29
    .line 30
    iput-object p6, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 31
    .line 32
    iput-object p5, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->sourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 33
    .line 34
    iput-wide p9, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->startPosition:J

    .line 35
    .line 36
    iput-object p7, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 37
    .line 38
    iput-object p8, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->allocator:Lcom/google/android/exoplayer2/upstream/Allocator;

    .line 39
    .line 40
    iput-object p11, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 41
    .line 42
    iput-object p12, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->featureName:Ljava/lang/String;

    .line 43
    .line 44
    iput-object p13, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 45
    .line 46
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;ZLcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->lambda$createPeriodUpstream$0(ZLcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->cachePeriod:Z

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->createTimeMs:J

    .line 2
    .line 3
    return-wide v0
.end method

.method private createPeriodUpstream(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iput-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    new-instance v1, Ljava/io/IOException;

    .line 14
    .line 15
    new-instance v2, Ljava/lang/NullPointerException;

    .line 16
    .line 17
    const-string v3, "Asset download url is null"

    .line 18
    .line 19
    invoke-direct {v2, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->setPrepareError(Ljava/io/IOException;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadUrl()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getType()Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const/4 v5, 0x0

    .line 42
    const/4 v6, 0x1

    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    invoke-static {v3}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    if-eqz v7, :cond_1

    .line 50
    .line 51
    move v7, v6

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move v7, v5

    .line 54
    :goto_0
    sget-object v8, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->HLS_FAST_PATH:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 55
    .line 56
    if-eq v4, v8, :cond_2

    .line 57
    .line 58
    sget-object v8, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->HLS_SUBPLAYBACK_DISPATCH:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 59
    .line 60
    if-eq v4, v8, :cond_2

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFlavor()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    const-string v8, "HLS"

    .line 67
    .line 68
    invoke-static {v4, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_3

    .line 73
    .line 74
    :cond_2
    move v5, v6

    .line 75
    :cond_3
    const/4 v4, 0x3

    .line 76
    const/4 v8, 0x0

    .line 77
    if-eqz v5, :cond_6

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getAdamId()J

    .line 80
    .line 81
    .line 82
    move-result-wide v9

    .line 83
    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v17

    .line 87
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 88
    .line 89
    .line 90
    move-result-wide v9

    .line 91
    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v15

    .line 95
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getType()Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    sget-object v10, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->DOWNLOADED:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 100
    .line 101
    if-eq v9, v10, :cond_4

    .line 102
    .line 103
    new-instance v11, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 104
    .line 105
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getEndpointType()I

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    move-object v12, v15

    .line 110
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadUrl()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v15

    .line 114
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getKeyServerProtocolType()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v16

    .line 118
    move-object/from16 v13, v17

    .line 119
    .line 120
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getKeyServerUrl()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v17

    .line 124
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getKeyCertUrl()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v18

    .line 128
    invoke-direct/range {v11 .. v18}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v11}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    sget-object v9, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 135
    .line 136
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 137
    .line 138
    .line 139
    move-result-wide v14

    .line 140
    invoke-virtual {v9, v14, v15, v11}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->setHlsAssetData(JLcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_4
    move-object v12, v15

    .line 145
    move-object/from16 v13, v17

    .line 146
    .line 147
    :goto_1
    new-instance v9, Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;

    .line 148
    .line 149
    new-instance v11, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;

    .line 150
    .line 151
    iget-object v10, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 152
    .line 153
    invoke-virtual {v10}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->getUserAgent()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    iget-object v14, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 158
    .line 159
    invoke-virtual {v14}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->getPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 160
    .line 161
    .line 162
    move-result-object v14

    .line 163
    iget-object v15, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 164
    .line 165
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->getTransferListener()Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 166
    .line 167
    .line 168
    move-result-object v15

    .line 169
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getKeyServerUrl()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v16

    .line 173
    invoke-static/range {v16 .. v16}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 174
    .line 175
    .line 176
    move-result-object v18

    .line 177
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getKeyCertUrl()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v16

    .line 181
    invoke-static/range {v16 .. v16}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 182
    .line 183
    .line 184
    move-result-object v19

    .line 185
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getKeyServerProtocolType()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v20

    .line 189
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getAssetDownloadName()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v21

    .line 193
    if-eqz v7, :cond_5

    .line 194
    .line 195
    move-object/from16 v22, v2

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_5
    move-object/from16 v22, v8

    .line 199
    .line 200
    :goto_2
    const/16 v23, 0x1

    .line 201
    .line 202
    iget-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 203
    .line 204
    move-object/from16 v16, v12

    .line 205
    .line 206
    move-object/from16 v24, v1

    .line 207
    .line 208
    move-object/from16 v17, v13

    .line 209
    .line 210
    move-object v13, v14

    .line 211
    move-object v14, v15

    .line 212
    move-object v15, v12

    .line 213
    move-object v12, v10

    .line 214
    invoke-direct/range {v11 .. v24}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;-><init>(Ljava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/google/android/exoplayer2/upstream/TransferListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V

    .line 215
    .line 216
    .line 217
    invoke-direct {v9, v11}, Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;-><init>(Lcom/google/android/exoplayer2/source/hls/HlsDataSourceFactory;)V

    .line 218
    .line 219
    .line 220
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParserFactory;

    .line 221
    .line 222
    invoke-direct {v1, v6}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParserFactory;-><init>(Z)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v9, v1}, Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;->setPlaylistParserFactory(Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylistParserFactory;)Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;

    .line 226
    .line 227
    .line 228
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$1;

    .line 229
    .line 230
    invoke-direct {v1, v0, v4}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$1;-><init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v9, v1}, Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;->setLoadErrorHandlingPolicy(Lcom/google/android/exoplayer2/upstream/LoadErrorHandlingPolicy;)Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;

    .line 234
    .line 235
    .line 236
    goto :goto_3

    .line 237
    :cond_6
    iget-object v2, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 238
    .line 239
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isCacheable()Z

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-eqz v2, :cond_7

    .line 244
    .line 245
    if-nez v7, :cond_7

    .line 246
    .line 247
    sget-object v2, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 248
    .line 249
    invoke-virtual {v2, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->addAssetInfo(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v8

    .line 253
    :cond_7
    iput-boolean v6, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->readingFromNetwork:Z

    .line 254
    .line 255
    iget-object v2, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 256
    .line 257
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadUrl()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadKey()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-virtual {v2, v7, v1}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->addDownloadKeyCookie(Ljava/lang/String;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    new-instance v1, Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;

    .line 269
    .line 270
    invoke-direct {v1}, Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;-><init>()V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v1, v6}, Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;->setMp3ExtractorFlags(I)Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    new-instance v2, Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;

    .line 278
    .line 279
    iget-object v6, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 280
    .line 281
    invoke-direct {v2, v6, v1}, Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;-><init>(Lcom/google/android/exoplayer2/upstream/DataSource$Factory;Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v2, v8}, Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;->setCustomCacheKey(Ljava/lang/String;)Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    new-instance v2, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$2;

    .line 289
    .line 290
    invoke-direct {v2, v0, v4}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$2;-><init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;I)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v1, v2}, Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;->setLoadErrorHandlingPolicy(Lcom/google/android/exoplayer2/upstream/LoadErrorHandlingPolicy;)Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    const/high16 v2, 0x100000

    .line 298
    .line 299
    invoke-virtual {v1, v2}, Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;->setContinueLoadingCheckIntervalBytes(I)Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;

    .line 300
    .line 301
    .line 302
    move-result-object v9

    .line 303
    :goto_3
    invoke-interface {v9, v3}, Lcom/google/android/exoplayer2/source/MediaSourceFactory;->createMediaSource(Landroid/net/Uri;)Lcom/google/android/exoplayer2/source/MediaSource;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    iput-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 308
    .line 309
    new-instance v2, Lcom/apple/android/music/playback/player/mediasource/b;

    .line 310
    .line 311
    invoke-direct {v2, v0, v5}, Lcom/apple/android/music/playback/player/mediasource/b;-><init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Z)V

    .line 312
    .line 313
    .line 314
    iget-object v3, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 315
    .line 316
    invoke-interface {v1, v2, v3}, Lcom/google/android/exoplayer2/source/MediaSource;->prepareSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    .line 317
    .line 318
    .line 319
    iget-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 320
    .line 321
    iget-object v3, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 322
    .line 323
    iget-object v4, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->allocator:Lcom/google/android/exoplayer2/upstream/Allocator;

    .line 324
    .line 325
    iget-wide v6, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->startPosition:J

    .line 326
    .line 327
    invoke-interface {v1, v3, v4, v6, v7}, Lcom/google/android/exoplayer2/source/MediaSource;->createPeriod(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    iput-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 332
    .line 333
    iget-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;

    .line 334
    .line 335
    iget-object v3, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 336
    .line 337
    invoke-interface {v1, v3, v2}, Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;->onMediaSourceUpstreamCreated(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 338
    .line 339
    .line 340
    if-nez v5, :cond_8

    .line 341
    .line 342
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->preparePeriod()V

    .line 343
    .line 344
    .line 345
    :cond_8
    return-void
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->downloadAssetRequestMs:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Lcom/apple/android/music/playback/player/PlaybackEventControl;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    return-object p0
.end method

.method private getPeriodUid(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)J
    .locals 0

    .line 1
    :try_start_0
    iget-object p0, p1, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;->periodUid:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Ljava/lang/Long;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 6
    .line 7
    .line 8
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-wide p0

    .line 10
    :catch_0
    move-exception p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    const-wide/16 p0, -0x1

    .line 15
    .line 16
    return-wide p0
.end method

.method private getSourceType()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$3;->$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType:[I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getType()Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    aget p0, v0, p0

    .line 14
    .line 15
    packed-switch p0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    const-string p0, "unknown"

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_0
    const-string p0, "hls-progressive-download"

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_1
    const-string p0, "cached-mini-sinf"

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_2
    const-string p0, "progressive-download-mini-sinf"

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_3
    const-string p0, "progressive-download"

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_4
    const-string p0, "cached"

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_5
    const-string p0, "downloaded"

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->createPeriodUpstream(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static isValidStartPosition(JJ)Z
    .locals 4

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    cmp-long v0, p0, v0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long v0, p2, v2

    .line 12
    .line 13
    if-gez v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    const-wide/32 v2, 0x124f80

    .line 17
    .line 18
    .line 19
    cmp-long v0, p0, v2

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    if-gez v0, :cond_3

    .line 23
    .line 24
    sub-long/2addr p0, p2

    .line 25
    const-wide/16 p2, 0x2710

    .line 26
    .line 27
    cmp-long p0, p0, p2

    .line 28
    .line 29
    if-lez p0, :cond_2

    .line 30
    .line 31
    return v2

    .line 32
    :cond_2
    return v1

    .line 33
    :cond_3
    sub-long/2addr p0, p2

    .line 34
    const-wide/32 p2, 0xea60

    .line 35
    .line 36
    .line 37
    cmp-long p0, p0, p2

    .line 38
    .line 39
    if-lez p0, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    return v1
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)J
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->getPeriodUid(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Ljava/io/IOException;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->setPrepareError(Ljava/io/IOException;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$createPeriodUpstream$0(ZLcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V
    .locals 1

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->cachePeriod:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->sourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 9
    .line 10
    invoke-interface {v0, p2, p3}, Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;->onSourceInfoRefreshed(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V

    .line 11
    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->preparePeriod()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private prepareInternal(Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;J)V
    .locals 7

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->preparePositionUs:J

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->getPeriodUid(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    iget-boolean p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->cachePeriod:Z

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 16
    .line 17
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 18
    .line 19
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->createTimeMs:J

    .line 20
    .line 21
    iget-object v6, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->featureName:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onPeriodCreated(JLcom/apple/android/music/playback/model/PlayerMediaItem;JLjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 27
    .line 28
    invoke-virtual {p1, v1, v2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onAssetRequested(J)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 32
    .line 33
    .line 34
    move-result-wide p1

    .line 35
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->downloadAssetRequestMs:J

    .line 36
    .line 37
    move-wide v3, v1

    .line 38
    new-instance v2, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;

    .line 39
    .line 40
    invoke-direct {v2, p0, p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;-><init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 46
    .line 47
    iget-boolean v5, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->cachePeriod:Z

    .line 48
    .line 49
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->requestAsset(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;JZ)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private preparePeriod()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->preparePositionUs:J

    .line 12
    .line 13
    invoke-interface {v0, p0, v1, v2}, Lcom/google/android/exoplayer2/source/MediaPeriod;->prepare(Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;J)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private setPrepareError(Ljava/io/IOException;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->prepareError:Ljava/io/IOException;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;->onPrepareError(Ljava/io/IOException;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public continueLoadNext()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    instance-of p0, p0, Lcom/google/android/exoplayer2/source/hls/HlsMediaPeriod;

    .line 8
    .line 9
    return p0
.end method

.method public continueLoading(J)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-interface {p0, p1, p2}, Lcom/google/android/exoplayer2/source/MediaPeriod;->continueLoading(J)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public discardBuffer(JZ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2, p3}, Lcom/google/android/exoplayer2/source/MediaPeriod;->discardBuffer(JZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getAdjustedSeekPositionUs(JLcom/google/android/exoplayer2/SeekParameters;)J
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-wide/16 p0, 0x0

    .line 6
    .line 7
    return-wide p0

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2, p3}, Lcom/google/android/exoplayer2/source/MediaPeriod;->getAdjustedSeekPositionUs(JLcom/google/android/exoplayer2/SeekParameters;)J

    .line 9
    .line 10
    .line 11
    move-result-wide p0

    .line 12
    return-wide p0
.end method

.method public getAssetInfo()Landroid/os/Bundle;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getAdamId()J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "id"

    .line 21
    .line 22
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadUrl()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v2, "url"

    .line 32
    .line 33
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v1, "source"

    .line 37
    .line 38
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->getSourceType()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFileSize()J

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    const-string v1, "size"

    .line 56
    .line 57
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_0
    const/4 p0, 0x0

    .line 62
    return-object p0
.end method

.method public getBufferedPositionUs()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->getBufferedPositionUs()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->getPeriodUid(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getNextLoadPositionUs()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->getNextLoadPositionUs()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public getTrackGroups()Lcom/google/android/exoplayer2/source/TrackGroupArray;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->getTrackGroups()Lcom/google/android/exoplayer2/source/TrackGroupArray;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public isLoading()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->isLoading()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public isReadingFromNetwork()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isCacheable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isReadableFile(Landroid/net/Uri;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    return v2

    .line 37
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    return v2

    .line 42
    :cond_2
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->readingFromNetwork:Z

    .line 43
    .line 44
    if-eqz p0, :cond_3

    .line 45
    .line 46
    invoke-interface {v0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->isReadingFromNetwork()Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_3

    .line 51
    .line 52
    return v1

    .line 53
    :cond_3
    return v2
.end method

.method public maybeThrowPrepareError()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->maybeThrowPrepareError()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->prepareError:Ljava/io/IOException;

    .line 9
    .line 10
    if-nez p0, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    throw p0
.end method

.method public onContinueLoadingRequested(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 0

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/SequenceableLoader$Callback;->onContinueLoadingRequested(Lcom/google/android/exoplayer2/source/SequenceableLoader;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onContinueLoadingRequested(Lcom/google/android/exoplayer2/source/SequenceableLoader;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/exoplayer2/source/MediaPeriod;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->onContinueLoadingRequested(Lcom/google/android/exoplayer2/source/MediaPeriod;)V

    return-void
.end method

.method public onPrepared(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->getPeriodUid(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iget-boolean p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->cachePeriod:Z

    .line 18
    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 22
    .line 23
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onPrepareComplete(J)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;->onPrepared(Lcom/google/android/exoplayer2/source/MediaPeriod;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;->onPeriodPrepared(Lcom/google/android/exoplayer2/source/MediaPeriod;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
.end method

.method public prepare(Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->prepareInternal(Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;J)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public readDiscontinuity()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    return-wide v0

    .line 11
    :cond_0
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->readDiscontinuity()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public reevaluateBuffer(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, Lcom/google/android/exoplayer2/source/MediaPeriod;->reevaluateBuffer(J)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public release()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->cancelAssetRequest(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcom/google/android/exoplayer2/source/MediaSource;->releasePeriod(Lcom/google/android/exoplayer2/source/MediaPeriod;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    .line 25
    .line 26
    return-void
.end method

.method public seekToUs(J)J
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-wide/16 p0, 0x0

    .line 6
    .line 7
    return-wide p0

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2}, Lcom/google/android/exoplayer2/source/MediaPeriod;->seekToUs(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide p0

    .line 12
    return-wide p0
.end method

.method public selectTracks([Lcom/google/android/exoplayer2/trackselection/TrackSelection;[Z[Lcom/google/android/exoplayer2/source/SampleStream;[ZJ)J
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->selectTracksCalled:Z

    .line 12
    .line 13
    const-wide/16 v1, 0x0

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->startPosition:J

    .line 18
    .line 19
    cmp-long v0, v3, v1

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 24
    .line 25
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->startPosition:J

    .line 30
    .line 31
    invoke-static {v3, v4, v5, v6}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->isValidStartPosition(JJ)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->startPosition:J

    .line 38
    .line 39
    const-wide/16 v5, 0x3e8

    .line 40
    .line 41
    mul-long/2addr v3, v5

    .line 42
    move-wide v5, v3

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-wide v5, p5

    .line 45
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->periodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 46
    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    return-wide v1

    .line 50
    :cond_1
    move-object v1, p1

    .line 51
    move-object v2, p2

    .line 52
    move-object v3, p3

    .line 53
    move-object v4, p4

    .line 54
    invoke-interface/range {v0 .. v6}, Lcom/google/android/exoplayer2/source/MediaPeriod;->selectTracks([Lcom/google/android/exoplayer2/trackselection/TrackSelection;[Z[Lcom/google/android/exoplayer2/source/SampleStream;[ZJ)J

    .line 55
    .line 56
    .line 57
    move-result-wide v0

    .line 58
    array-length v2, p3

    .line 59
    const/4 v4, 0x0

    .line 60
    :goto_1
    if-ge v4, v2, :cond_3

    .line 61
    .line 62
    aget-object v5, p3, v4

    .line 63
    .line 64
    if-eqz v5, :cond_2

    .line 65
    .line 66
    aget-boolean v6, p4, v4

    .line 67
    .line 68
    if-eqz v6, :cond_2

    .line 69
    .line 70
    instance-of v6, v5, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;

    .line 71
    .line 72
    if-nez v6, :cond_2

    .line 73
    .line 74
    new-instance v6, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;

    .line 75
    .line 76
    iget-object v7, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 77
    .line 78
    invoke-interface {v5}, Lcom/google/android/exoplayer2/source/SampleStream;->getTrack()I

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    invoke-direct {v6, v5, v7, v8}, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;-><init>(Lcom/google/android/exoplayer2/source/SampleStream;Lcom/apple/android/music/playback/model/MediaAssetInfo;I)V

    .line 83
    .line 84
    .line 85
    aput-object v6, p3, v4

    .line 86
    .line 87
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    const/4 v2, 0x1

    .line 91
    iput-boolean v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->selectTracksCalled:Z

    .line 92
    .line 93
    return-wide v0
.end method

.method public setCachePeriod(Z)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->cachePeriod:Z

    .line 3
    .line 4
    return-void
.end method

.method public setCreatedTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->createTimeMs:J

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v1, "PlaybackAssetMediaPeriod{id = "

    .line 14
    .line 15
    const-string v2, ", title = "

    .line 16
    .line 17
    const-string v3, "}"

    .line 18
    .line 19
    invoke-static {v1, v0, v2, p0, v3}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
