.class public final Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final BITRATES:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private static final DEFAULT_AUDIO_FLAVORS_CELLULAR:[Ljava/lang/String;

.field private static final DEFAULT_AUDIO_FLAVORS_DATA_SAVER:[Ljava/lang/String;

.field private static final DEFAULT_AUDIO_FLAVORS_WIFI:[Ljava/lang/String;

.field private static final DEFAULT_VIDEO_FLAVORS_CELLULAR:[Ljava/lang/String;

.field private static final DEFAULT_VIDEO_FLAVORS_DATA_SAVER:[Ljava/lang/String;

.field private static final DEFAULT_VIDEO_FLAVORS_WIFI:[Ljava/lang/String;

.field private static final TAG:Ljava/lang/String; = "AssetFlavorSelector"


# instance fields
.field private final bandwidthMonitor:Lcom/google/android/exoplayer2/upstream/BandwidthMeter;

.field private final connectivityManager:Landroid/net/ConnectivityManager;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    const-string v0, "LWHQ"

    .line 2
    .line 3
    const-string v1, "LW"

    .line 4
    .line 5
    const-string v2, "SLW"

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    sput-object v3, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_AUDIO_FLAVORS_WIFI:[Ljava/lang/String;

    .line 12
    .line 13
    filled-new-array {v2, v1, v0}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    sput-object v3, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_AUDIO_FLAVORS_DATA_SAVER:[Ljava/lang/String;

    .line 18
    .line 19
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    sput-object v3, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_AUDIO_FLAVORS_CELLULAR:[Ljava/lang/String;

    .line 24
    .line 25
    const-string v3, "720p"

    .line 26
    .line 27
    const-string v4, "hdmv"

    .line 28
    .line 29
    const-string v5, "480p"

    .line 30
    .line 31
    const-string v6, "sdmv"

    .line 32
    .line 33
    filled-new-array {v3, v4, v5, v6}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    sput-object v7, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_VIDEO_FLAVORS_WIFI:[Ljava/lang/String;

    .line 38
    .line 39
    filled-new-array {v6, v5, v4, v3}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    sput-object v7, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_VIDEO_FLAVORS_DATA_SAVER:[Ljava/lang/String;

    .line 44
    .line 45
    filled-new-array {v5, v6}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    sput-object v7, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_VIDEO_FLAVORS_CELLULAR:[Ljava/lang/String;

    .line 50
    .line 51
    new-instance v7, LF/a;

    .line 52
    .line 53
    const/4 v8, 0x4

    .line 54
    invoke-direct {v7, v8}, LF/b0;-><init>(I)V

    .line 55
    .line 56
    .line 57
    sput-object v7, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->BITRATES:Ljava/util/Map;

    .line 58
    .line 59
    const/16 v8, 0x140

    .line 60
    .line 61
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v9

    .line 65
    const-string v10, "HQ"

    .line 66
    .line 67
    invoke-interface {v7, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    invoke-interface {v7, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    const/16 v0, 0x80

    .line 78
    .line 79
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {v7, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    const/16 v0, 0x40

    .line 87
    .line 88
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-interface {v7, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    const/16 v0, 0x1388

    .line 96
    .line 97
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-interface {v7, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-interface {v7, v4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    const/16 v0, 0xbb8

    .line 112
    .line 113
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-interface {v7, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-interface {v7, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->bandwidthMonitor:Lcom/google/android/exoplayer2/upstream/BandwidthMeter;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string p2, "connectivity"

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Landroid/net/ConnectivityManager;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->connectivityManager:Landroid/net/ConnectivityManager;

    .line 21
    .line 22
    return-void
.end method

.method private addHlsWithOrdering([Ljava/lang/String;Z)[Ljava/lang/String;
    .locals 3

    .line 1
    array-length p0, p1

    .line 2
    add-int/lit8 p0, p0, 0x1

    .line 3
    .line 4
    new-array p0, p0, [Ljava/lang/String;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    move v1, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    array-length v1, p1

    .line 12
    :goto_0
    const-string v2, "HLS"

    .line 13
    .line 14
    aput-object v2, p0, v1

    .line 15
    .line 16
    array-length v1, p1

    .line 17
    invoke-static {p1, v0, p0, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method private adjustAudioFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;
    .locals 7

    .line 1
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->bandwidthMonitor:Lcom/google/android/exoplayer2/upstream/BandwidthMeter;

    .line 5
    .line 6
    invoke-interface {p0}, Lcom/google/android/exoplayer2/upstream/BandwidthMeter;->getBitrateEstimate()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const-wide/16 v2, -0x1

    .line 11
    .line 12
    cmp-long p0, v0, v2

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    new-instance p0, Ljava/util/ArrayList;

    .line 18
    .line 19
    array-length v2, p1

    .line 20
    invoke-direct {p0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    array-length v2, p1

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    if-ge v3, v2, :cond_3

    .line 26
    .line 27
    aget-object v4, p1, v3

    .line 28
    .line 29
    sget-object v5, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->BITRATES:Ljava/util/Map;

    .line 30
    .line 31
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    check-cast v5, Ljava/lang/Integer;

    .line 36
    .line 37
    if-eqz v5, :cond_1

    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    int-to-long v5, v5

    .line 44
    cmp-long v5, v5, v0

    .line 45
    .line 46
    if-gtz v5, :cond_2

    .line 47
    .line 48
    :cond_1
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_4

    .line 59
    .line 60
    const-string p1, "SLW"

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    :cond_4
    invoke-virtual {p0}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    new-array p1, p1, [Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, [Ljava/lang/String;

    .line 83
    .line 84
    return-object p0
.end method

.method private adjustVideoFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->bandwidthMonitor:Lcom/google/android/exoplayer2/upstream/BandwidthMeter;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/exoplayer2/upstream/BandwidthMeter;->getBitrateEstimate()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    new-instance v2, Ljava/util/ArrayList;

    .line 8
    .line 9
    array-length v3, p1

    .line 10
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 11
    .line 12
    .line 13
    array-length v3, p1

    .line 14
    const/4 v4, 0x0

    .line 15
    :goto_0
    if-ge v4, v3, :cond_2

    .line 16
    .line 17
    aget-object v5, p1, v4

    .line 18
    .line 19
    sget-object v6, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->BITRATES:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    check-cast v6, Ljava/lang/Integer;

    .line 26
    .line 27
    iget-object v7, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 28
    .line 29
    invoke-interface {v7, v5}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canPlayVideoFlavorType(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    if-eqz v7, :cond_1

    .line 34
    .line 35
    const-wide/16 v7, -0x1

    .line 36
    .line 37
    cmp-long v7, v0, v7

    .line 38
    .line 39
    if-eqz v7, :cond_0

    .line 40
    .line 41
    if-eqz v6, :cond_0

    .line 42
    .line 43
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    int-to-long v6, v6

    .line 48
    cmp-long v6, v6, v0

    .line 49
    .line 50
    if-gtz v6, :cond_1

    .line 51
    .line 52
    :cond_0
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_8

    .line 63
    .line 64
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 69
    .line 70
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isConnectedToWifi()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    const-string v0, "480p"

    .line 75
    .line 76
    const-string v1, "sdmv"

    .line 77
    .line 78
    if-nez p0, :cond_3

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isCellularDataSaverEnabled()Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-nez v3, :cond_4

    .line 85
    .line 86
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isDebugBuild()Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_7

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isForceCellularDataSaverEnabled()Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_7

    .line 97
    .line 98
    :cond_4
    if-nez p0, :cond_5

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isCellularDataSaverEnabled()Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isDebugBuild()Z

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    if-eqz p0, :cond_6

    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isForceCellularDataSaverEnabled()Z

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    :cond_6
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_7
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    :cond_8
    :goto_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    new-array p0, p0, [Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    check-cast p0, [Ljava/lang/String;

    .line 145
    .line 146
    return-object p0
.end method

.method private preferredFlavorsForVideo()[Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isDebugBuild()Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isForceCellularDataSaverEnabled()Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isDebugBuild()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isForceCellularDataSaverEnabled()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_VIDEO_FLAVORS_DATA_SAVER:[Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->adjustVideoFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 34
    .line 35
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    sget-object p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_VIDEO_FLAVORS_WIFI:[Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 48
    .line 49
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isConnectedToWifi()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_VIDEO_FLAVORS_WIFI:[Ljava/lang/String;

    .line 56
    .line 57
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->adjustVideoFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 63
    .line 64
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldPlayHighQualityAssetOnCellular()Z

    .line 65
    .line 66
    .line 67
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 68
    .line 69
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldPlayHighQualityAssetOnCellular()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_3

    .line 74
    .line 75
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_VIDEO_FLAVORS_WIFI:[Ljava/lang/String;

    .line 76
    .line 77
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->adjustVideoFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isCellularDataSaverEnabled()Z

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isCellularDataSaverEnabled()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_4

    .line 90
    .line 91
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_VIDEO_FLAVORS_DATA_SAVER:[Ljava/lang/String;

    .line 92
    .line 93
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->adjustVideoFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :cond_4
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_VIDEO_FLAVORS_CELLULAR:[Ljava/lang/String;

    .line 99
    .line 100
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->adjustVideoFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0
.end method


# virtual methods
.method public preferredFlavorsForAudio()[Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 6
    .line 7
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isHlsStreamingEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 14
    .line 15
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isHlsConfigurationValid()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isDebugBuild()Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isForceCellularDataSaverEnabled()Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isDebugBuild()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isForceCellularDataSaverEnabled()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_AUDIO_FLAVORS_DATA_SAVER:[Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->adjustAudioFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->addHlsWithOrdering([Ljava/lang/String;Z)[Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 58
    .line 59
    invoke-interface {v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_2

    .line 64
    .line 65
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_AUDIO_FLAVORS_WIFI:[Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->addHlsWithOrdering([Ljava/lang/String;Z)[Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :cond_2
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 76
    .line 77
    invoke-interface {v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isConnectedToWifi()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_AUDIO_FLAVORS_WIFI:[Ljava/lang/String;

    .line 84
    .line 85
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->adjustAudioFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->addHlsWithOrdering([Ljava/lang/String;Z)[Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_3
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 95
    .line 96
    invoke-interface {v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldPlayHighQualityAssetOnCellular()Z

    .line 97
    .line 98
    .line 99
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 100
    .line 101
    invoke-interface {v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldPlayHighQualityAssetOnCellular()Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_4

    .line 106
    .line 107
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_AUDIO_FLAVORS_WIFI:[Ljava/lang/String;

    .line 108
    .line 109
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->adjustAudioFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->addHlsWithOrdering([Ljava/lang/String;Z)[Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :cond_4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isCellularDataSaverEnabled()Z

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isCellularDataSaverEnabled()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_AUDIO_FLAVORS_DATA_SAVER:[Ljava/lang/String;

    .line 128
    .line 129
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->adjustAudioFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->addHlsWithOrdering([Ljava/lang/String;Z)[Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0

    .line 138
    :cond_5
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->DEFAULT_AUDIO_FLAVORS_CELLULAR:[Ljava/lang/String;

    .line 139
    .line 140
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->adjustAudioFlavorSelection([Ljava/lang/String;)[Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->addHlsWithOrdering([Ljava/lang/String;Z)[Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0
.end method

.method public preferredFlavorsForMediaItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)[Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0

    .line 10
    :pswitch_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->preferredFlavorsForVideo()[Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->preferredFlavorsForAudio()[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
