.class public Lcom/apple/android/music/playback/player/mediasource/PlayerMediaSourceFactory;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final CONNECT_TIMEOUT:I = 0xfa0

.field public static final READ_LONG_TIMEOUT:I = 0x2710

.field public static final READ_TIMEOUT:I = 0x7d0

.field private static final TAG:Ljava/lang/String; = "PlayerMediaSourceFactory"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static createHlsMediaSource(Lcom/apple/android/music/playback/model/PlayerHlsMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;[Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/google/android/exoplayer2/upstream/TransferListener;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)Lcom/google/android/exoplayer2/source/MediaSource;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrlForPreferredFlavor([Ljava/lang/String;)Landroid/util/Pair;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/model/PlayerHlsMediaItem;->getKeyServerUrl([Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/model/PlayerHlsMediaItem;->getKeyCertUrl([Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v4, 0x0

    .line 18
    if-eqz v2, :cond_5

    .line 19
    .line 20
    iget-object v5, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 21
    .line 22
    if-nez v5, :cond_0

    .line 23
    .line 24
    goto :goto_3

    .line 25
    :cond_0
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerHlsMediaItem;->url()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerHlsMediaItem;->id()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    iget-object v0, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    move-object v11, v0

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    :goto_0
    move-object v11, v4

    .line 57
    :goto_1
    if-eqz v1, :cond_4

    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    :cond_4
    :goto_2
    move-object v12, v4

    .line 71
    new-instance v6, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;

    .line 72
    .line 73
    iget-object v0, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 74
    .line 75
    move-object v13, v0

    .line 76
    check-cast v13, Ljava/lang/String;

    .line 77
    .line 78
    move-object/from16 v10, p1

    .line 79
    .line 80
    move-object/from16 v14, p3

    .line 81
    .line 82
    move-object/from16 v15, p4

    .line 83
    .line 84
    move-object/from16 v16, p5

    .line 85
    .line 86
    move-object/from16 v17, p6

    .line 87
    .line 88
    invoke-direct/range {v6 .. v17}, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/google/android/exoplayer2/upstream/TransferListener;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V

    .line 89
    .line 90
    .line 91
    return-object v6

    .line 92
    :cond_5
    :goto_3
    return-object v4
.end method

.method private static createM3uMediaSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;[Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)Lcom/google/android/exoplayer2/source/MediaSource;
    .locals 8

    .line 1
    invoke-interface {p0, p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrlForPreferredFlavor([Ljava/lang/String;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    iget-object v0, p2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getUrl()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;

    .line 23
    .line 24
    iget-object p0, p2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v5, p0

    .line 27
    check-cast v5, Ljava/lang/String;

    .line 28
    .line 29
    move-object v4, p1

    .line 30
    move-object v6, p3

    .line 31
    move-object v7, p4

    .line 32
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;-><init>(Ljava/lang/String;Landroid/net/Uri;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)V

    .line 33
    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public static createMediaSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;Lcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/TransferListener;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)Lcom/google/android/exoplayer2/source/MediaSource;
    .locals 10

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;

    .line 2
    .line 3
    const/16 v7, 0x7d0

    .line 4
    .line 5
    const/16 v8, 0xfa0

    .line 6
    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->getFlavorSelector()Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->preferredFlavorsForAudio()[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    move-object v0, p0

    .line 18
    check-cast v0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;

    .line 19
    .line 20
    invoke-interface {v0, v2}, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;->getMediaItem([Ljava/lang/String;)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    move-object v3, v1

    .line 25
    check-cast v3, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;

    .line 26
    .line 27
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;->getStreamType()Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    sget-object v4, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->HLS:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 32
    .line 33
    if-ne v3, v4, :cond_0

    .line 34
    .line 35
    invoke-virtual {p1, v8}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setConnectTimeout(I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v7}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setReadTimeout(I)V

    .line 39
    .line 40
    .line 41
    move-object v0, v1

    .line 42
    check-cast v0, Lcom/apple/android/music/playback/model/PlayerHlsMediaItem;

    .line 43
    .line 44
    move-object v1, p1

    .line 45
    move-object v3, p4

    .line 46
    move-object/from16 v4, p6

    .line 47
    .line 48
    move-object/from16 v5, p7

    .line 49
    .line 50
    move-object/from16 v6, p8

    .line 51
    .line 52
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/playback/player/mediasource/PlayerMediaSourceFactory;->createHlsMediaSource(Lcom/apple/android/music/playback/model/PlayerHlsMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;[Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/google/android/exoplayer2/upstream/TransferListener;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)Lcom/google/android/exoplayer2/source/MediaSource;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    move-object v4, v5

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    move-object/from16 v4, p7

    .line 59
    .line 60
    move-object v6, v2

    .line 61
    sget-object v9, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->M3U:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 62
    .line 63
    if-ne v3, v9, :cond_1

    .line 64
    .line 65
    invoke-virtual {p1, v8}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setConnectTimeout(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v7}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setReadTimeout(I)V

    .line 69
    .line 70
    .line 71
    invoke-static {v1, p1, v6, p4, v4}, Lcom/apple/android/music/playback/player/mediasource/PlayerMediaSourceFactory;->createM3uMediaSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;[Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)Lcom/google/android/exoplayer2/source/MediaSource;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    sget-object v9, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->Shoutcast:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 77
    .line 78
    if-ne v3, v9, :cond_2

    .line 79
    .line 80
    invoke-virtual {p1, v8}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setConnectTimeout(I)V

    .line 81
    .line 82
    .line 83
    const/16 v0, 0x2710

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setReadTimeout(I)V

    .line 86
    .line 87
    .line 88
    invoke-static {v1, p1, v6, p4, v4}, Lcom/apple/android/music/playback/player/mediasource/PlayerMediaSourceFactory;->createUrlStreamMediaSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;[Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)Lcom/google/android/exoplayer2/source/MediaSource;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    goto :goto_1

    .line 93
    :cond_2
    sget-object v9, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->PLS:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 94
    .line 95
    if-ne v3, v9, :cond_3

    .line 96
    .line 97
    invoke-virtual {p1, v8}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setConnectTimeout(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v7}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setReadTimeout(I)V

    .line 101
    .line 102
    .line 103
    invoke-static {v1, p1, v6, p4, v4}, Lcom/apple/android/music/playback/player/mediasource/PlayerMediaSourceFactory;->createPlsMediaSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;[Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)Lcom/google/android/exoplayer2/source/MediaSource;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    goto :goto_1

    .line 108
    :cond_3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;->getStreamType()Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_4
    move-object/from16 v4, p7

    .line 117
    .line 118
    :goto_0
    const/4 v0, 0x0

    .line 119
    :goto_1
    if-eqz v0, :cond_5

    .line 120
    .line 121
    return-object v0

    .line 122
    :cond_5
    invoke-virtual {p1, v8}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setConnectTimeout(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v7}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setReadTimeout(I)V

    .line 126
    .line 127
    .line 128
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;

    .line 129
    .line 130
    move-object v1, p0

    .line 131
    move-object v2, p1

    .line 132
    move-object v3, p2

    .line 133
    move-object v5, p4

    .line 134
    move-object v6, p5

    .line 135
    move-object/from16 v8, p8

    .line 136
    .line 137
    move-object v7, v4

    .line 138
    move-object v4, p3

    .line 139
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;Lcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V

    .line 140
    .line 141
    .line 142
    return-object v0
.end method

.method private static createPlsMediaSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;[Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)Lcom/google/android/exoplayer2/source/MediaSource;
    .locals 8

    .line 1
    invoke-interface {p0, p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrlForPreferredFlavor([Ljava/lang/String;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    iget-object v0, p2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getUrl()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;

    .line 23
    .line 24
    iget-object p0, p2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v5, p0

    .line 27
    check-cast v5, Ljava/lang/String;

    .line 28
    .line 29
    move-object v4, p1

    .line 30
    move-object v6, p3

    .line 31
    move-object v7, p4

    .line 32
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;-><init>(Ljava/lang/String;Landroid/net/Uri;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)V

    .line 33
    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method private static createUrlStreamMediaSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;[Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)Lcom/google/android/exoplayer2/source/MediaSource;
    .locals 8

    .line 1
    invoke-interface {p0, p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrlForPreferredFlavor([Ljava/lang/String;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    iget-object v0, p2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getUrl()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;

    .line 23
    .line 24
    iget-object p0, p2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v5, p0

    .line 27
    check-cast v5, Ljava/lang/String;

    .line 28
    .line 29
    move-object v4, p1

    .line 30
    move-object v6, p3

    .line 31
    move-object v7, p4

    .line 32
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;-><init>(Ljava/lang/String;Landroid/net/Uri;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)V

    .line 33
    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method
