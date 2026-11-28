.class public abstract Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;
.super Landroid/os/Handler;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest$RequestAssetUnhandledException;
    }
.end annotation


# static fields
.field private static final APPLE_CAPTIVE_URL:Ljava/lang/String; = "https://www.apple.com"

.field protected static final MESSAGE_POST_REQUEST_ASSETINFO_COMPLETE:I = 0x3

.field protected static final MESSAGE_POST_REQUEST_ASSETINFO_ERROR:I = 0x4

.field private static final MESSAGE_REQUEST_COMPLETE:I = 0x1

.field private static final MESSAGE_REQUEST_ERROR:I = 0x2

.field private static final TAG:Ljava/lang/String; = "BaseAssetRequest"


# instance fields
.field private final callback:Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;

.field private final flavorSelector:Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

.field final leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

.field private final mediaApi:Lw9/a;

.field final mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

.field final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;Landroid/os/Looper;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0, p5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->flavorSelector:Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

    .line 11
    .line 12
    iput-object p6, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->callback:Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;

    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->getMediaApiWithHTTPCache()Lw9/a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaApi:Lw9/a;

    .line 19
    .line 20
    return-void
.end method

.method private assetInfoFromCachedData(JLjava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 1

    .line 1
    const-string v0, "HLS"

    .line 2
    .line 3
    invoke-static {p3, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->getHlsAssetInfo(J)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {p1, p2, p4, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->getAssetInfo(JILjava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 19
    .line 20
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    filled-new-array {p0, p1, p3}, [Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string p1, "assetInfoFromCachedData() for title: %s, playbackStoreId: %d, returned mediaAssetInfo: %s"

    .line 33
    .line 34
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    return-object p3
.end method

.method private createMediaAssetInfoWithCrabsConfiguration(JLjava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 9

    .line 1
    invoke-static {p5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 5
    .line 6
    const/4 v7, 0x3

    .line 7
    sget-object v8, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD_WITH_MINISINF:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 8
    .line 9
    const/4 v6, 0x3

    .line 10
    move-wide v3, p1

    .line 11
    move-wide v1, p1

    .line 12
    move-object v5, p4

    .line 13
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p5}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;->getMiniSinf()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-static {p0, p1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setMiniSinf([B)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method private createMediaAssetInfoWithHlsConfiguration(JLjava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 2
    .line 3
    const/4 v7, 0x7

    .line 4
    sget-object v8, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->HLS_SUBPLAYBACK_DISPATCH:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 5
    .line 6
    const-string v5, "HLS"

    .line 7
    .line 8
    const/4 v6, 0x3

    .line 9
    move-wide v3, p1

    .line 10
    move-wide v1, p1

    .line 11
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p0, "simplified"

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerProtocolType(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p4}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->getLicenseServerUrl()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerUrl(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p4}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->getCertificateUrl()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyCertUrl(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p0, ".m3u8"

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setFileExtension(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-object v0
.end method

.method private fetchMiniSinfs(Ljava/lang/String;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->getMiniSinfConfigBlocking()Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_1

    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    invoke-static {p1}, Ljava/util/List;->of(Ljava/lang/Object;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-static {p2, v0, p0}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->getMiniSinfsBlocking(Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;->getMiniSinfsByAdamId(Ljava/lang/String;)Ljava/util/Map;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-nez p0, :cond_2

    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-eqz p2, :cond_3

    .line 82
    .line 83
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    check-cast p2, Ljava/util/Map$Entry;

    .line 88
    .line 89
    sget-object v0, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->INSTANCE:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 90
    .line 91
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    check-cast v1, Ljava/lang/String;

    .line 96
    .line 97
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    check-cast p2, Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v0, p1, v1, p2}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->addMiniSinf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    return-void
.end method

.method private requestExtendedAssetUrls(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/PlayerMediaItem;",
            ")",
            "Ljava/util/Map<",
            "Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaApi:Lw9/a;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_4

    .line 10
    .line 11
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaApi:Lw9/a;

    .line 15
    .line 16
    const-string v0, "mediaApi"

    .line 17
    .line 18
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "mediaItem"

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    new-instance v0, Ldc/g;

    .line 42
    .line 43
    invoke-direct {v0, p0, p1, v1}, Ldc/g;-><init>(Lw9/a;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lkotlin/coroutines/Continuation;)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lei/f;->a:Lei/f;

    .line 47
    .line 48
    invoke-static {p0, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 53
    .line 54
    if-nez p0, :cond_1

    .line 55
    .line 56
    goto/16 :goto_4

    .line 57
    .line 58
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-eqz p0, :cond_a

    .line 63
    .line 64
    array-length v0, p0

    .line 65
    if-nez v0, :cond_2

    .line 66
    .line 67
    goto/16 :goto_4

    .line 68
    .line 69
    :cond_2
    const/4 v0, 0x0

    .line 70
    aget-object p0, p0, v0

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-eqz p0, :cond_3

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_3

    .line 91
    .line 92
    const/4 v0, 0x1

    .line 93
    :cond_3
    instance-of v4, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 94
    .line 95
    if-eqz v4, :cond_4

    .line 96
    .line 97
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    goto :goto_0

    .line 104
    :cond_4
    move-object p0, v1

    .line 105
    :goto_0
    const/4 v4, 0x3

    .line 106
    if-eqz p0, :cond_5

    .line 107
    .line 108
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    goto :goto_1

    .line 113
    :cond_5
    move p0, v4

    .line 114
    :goto_1
    if-eqz v2, :cond_a

    .line 115
    .line 116
    if-nez v0, :cond_a

    .line 117
    .line 118
    if-eq p0, v4, :cond_6

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_6
    if-eqz v3, :cond_7

    .line 122
    .line 123
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getExtendedAssetUrls()Ljava/util/Map;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    goto :goto_2

    .line 128
    :cond_7
    move-object p0, v1

    .line 129
    :goto_2
    if-eqz p0, :cond_a

    .line 130
    .line 131
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_8

    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_8
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_9

    .line 151
    .line 152
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    check-cast v1, Ljava/util/Map$Entry;

    .line 157
    .line 158
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 163
    .line 164
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    check-cast v1, Ljava/lang/String;

    .line 169
    .line 170
    sget-object v4, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->INSTANCE:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 171
    .line 172
    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    invoke-virtual {v4, v2, v3, v1}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->addAssetUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_9
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 184
    .line 185
    .line 186
    return-object p0

    .line 187
    :cond_a
    :goto_4
    return-object v1
.end method


# virtual methods
.method public assetInfoFromCache(J[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 6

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
    const-string v3, "assetInfoFromCache() title: "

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
    const-string v0, ", playbackStoreId: "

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
    const-string v3, ", protectionType: "

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v4, ", sortedPreferredFlavors: "

    .line 38
    .line 39
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    array-length v1, p3

    .line 46
    const/4 v2, 0x0

    .line 47
    :goto_0
    if-ge v2, v1, :cond_1

    .line 48
    .line 49
    aget-object v4, p3, v2

    .line 50
    .line 51
    invoke-direct {p0, p1, p2, v4, p4}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromCachedData(JLjava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    if-eqz v5, :cond_0

    .line 56
    .line 57
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 58
    .line 59
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    new-instance p3, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    const-string v1, "assetInfoFromCache() Asset found in cache for title: "

    .line 66
    .line 67
    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string p0, ", foundFlavor: "

    .line 86
    .line 87
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    return-object v5

    .line 94
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 98
    .line 99
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    new-instance p3, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    const-string p4, "assetInfoFromCache() No asset found in cache for title: "

    .line 106
    .line 107
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const/4 p0, 0x0

    .line 120
    return-object p0
.end method

.method public assetInfoFromDownload(Lcom/apple/android/music/playback/model/PlayerMediaItem;II)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromDownload(Lcom/apple/android/music/playback/model/PlayerMediaItem;IIZ)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    move-result-object p0

    return-object p0
.end method

.method public assetInfoFromDownload(Lcom/apple/android/music/playback/model/PlayerMediaItem;IIZ)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v1, p1

    .line 2
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    move-result-object v2

    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static/range {p4 .. p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    filled-new-array {v0, v2, v3, v4, v5}, [Ljava/lang/Object;

    move-result-object v0

    const-string v2, "assetInfoFromDownload() title: %s, playbackStoreId: %s, endpointType: %d, protectionType: %d, isRetry: %b"

    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 3
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDownloadMediaAssetUrl()Ljava/lang/String;

    move-result-object v0

    .line 4
    const-string v2, ", playbackStoreId: "

    const/4 v3, 0x0

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_0

    goto/16 :goto_4

    .line 5
    :cond_0
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    .line 6
    invoke-static {v4}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    move-result v5

    if-nez v5, :cond_1

    .line 7
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    move-result-object v1

    const-string v5, "assetInfoFromDownload() invalid scheme for title: "

    const-string v6, ",  assetUrl: "

    .line 8
    invoke-static {v5, v4, v2, v1, v6}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-object v3

    .line 10
    :cond_1
    invoke-virtual {v4}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v0

    const/4 v5, 0x3

    if-nez v0, :cond_2

    .line 11
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    move-result-object v2

    filled-new-array {v0, v2, v4}, [Ljava/lang/Object;

    move-result-object v0

    const-string v2, "assetInfoFromDownload() assetUriPath is null for title: %s, playbackStoreId: %s,  assetUri: %s"

    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    new-instance v0, Lcom/apple/android/music/playback/model/DownloadedMediaAssetNotFoundException;

    invoke-direct {v0, v1, v5}, Lcom/apple/android/music/playback/model/DownloadedMediaAssetNotFoundException;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;I)V

    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    return-object v3

    .line 13
    :cond_2
    new-instance v6, Ljava/io/File;

    invoke-direct {v6, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    move-result v7

    if-nez v7, :cond_3

    .line 15
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    move-result-object v6

    const-string v7, "assetInfoFromDownload() file does not exists for title: "

    const-string v8, ",  assetUriPath: "

    .line 16
    invoke-static {v7, v4, v2, v6, v8}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 17
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    new-instance v0, Lcom/apple/android/music/playback/model/DownloadedMediaAssetNotFoundException;

    invoke-direct {v0, v1, v5}, Lcom/apple/android/music/playback/model/DownloadedMediaAssetNotFoundException;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;I)V

    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    return-object v3

    .line 19
    :cond_3
    invoke-virtual {v6}, Ljava/io/File;->canRead()Z

    move-result v0

    if-nez v0, :cond_4

    .line 20
    invoke-virtual {v4}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 21
    new-instance v0, Lcom/apple/android/music/playback/model/DownloadedMediaAssetReadPermissionException;

    invoke-direct {v0, v1, v5}, Lcom/apple/android/music/playback/model/DownloadedMediaAssetReadPermissionException;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;I)V

    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    return-object v3

    .line 22
    :cond_4
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDownloadMediaAssetType()I

    move-result v0

    .line 23
    invoke-virtual/range {p0 .. p1}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getPlaybackStoreId(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J

    move-result-wide v8

    const/4 v2, 0x1

    const/4 v4, 0x2

    if-ne v0, v4, :cond_5

    .line 24
    const-string v5, "HLS"

    :goto_0
    move-object v12, v5

    goto :goto_1

    .line 25
    :cond_5
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    move-result v5

    if-ne v5, v2, :cond_6

    const-string v5, "HQ"

    goto :goto_0

    :cond_6
    const-string v5, "720p"

    goto :goto_0

    .line 26
    :goto_1
    new-instance v7, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    if-ne v0, v4, :cond_7

    const/4 v5, 0x7

    move v14, v5

    goto :goto_2

    :cond_7
    move/from16 v14, p3

    .line 27
    :goto_2
    sget-object v15, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->DOWNLOADED:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    move-wide v10, v8

    move/from16 v13, p2

    invoke-direct/range {v7 .. v15}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 28
    invoke-static {v6}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object v5

    invoke-virtual {v5}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v7, v5}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 29
    invoke-virtual {v6}, Ljava/io/File;->length()J

    move-result-wide v8

    invoke-virtual {v7, v8, v9}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setFileSize(J)V

    if-ne v0, v2, :cond_9

    .line 30
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;

    invoke-direct {v0, v6}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;-><init>(Ljava/io/File;)V

    .line 31
    :try_start_0
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->extractSinfs(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    if-nez p4, :cond_8

    move-object/from16 v4, p0

    move/from16 v13, p2

    move/from16 v5, p3

    .line 32
    invoke-virtual {v4, v1, v13, v5, v2}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromDownload(Lcom/apple/android/music/playback/model/PlayerMediaItem;IIZ)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    move-result-object v0

    return-object v0

    .line 33
    :cond_8
    new-instance v2, Lcom/apple/android/music/playback/model/DownloadedSinfExtractionException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v1, v0}, Lcom/apple/android/music/playback/model/DownloadedSinfExtractionException;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/String;)V

    invoke-static {v2}, Ldc/c;->c(Ljava/lang/Throwable;)V

    return-object v3

    :cond_9
    if-ne v0, v4, :cond_a

    .line 34
    const-string v0, "https://s.mzstatic.com/skdtool_2021_certbundle.bin"

    invoke-virtual {v7, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyCertUrl(Ljava/lang/String;)V

    .line 35
    const-string v0, "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps"

    invoke-virtual {v7, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerUrl(Ljava/lang/String;)V

    .line 36
    const-string v0, "simplified"

    invoke-virtual {v7, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerProtocolType(Ljava/lang/String;)V

    .line 37
    :cond_a
    :goto_3
    invoke-virtual {v7}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->toString()Ljava/lang/String;

    return-object v7

    .line 38
    :cond_b
    :goto_4
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    move-result-object v1

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "assetInfoFromDownload() downloadMediaAssetUrl is null or empty for title: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ",  "

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-object v3
.end method

.method public assetInfoFromFastPlaybackData(JLjava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 8

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->INSTANCE:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1, p3}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->getFastPlaybackData(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;

    .line 8
    .line 9
    .line 10
    move-result-object v7

    .line 11
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;->getAssetUrl()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;->getMiniSinf()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_0
    const-string v0, "HLS"

    .line 27
    .line 28
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-interface {p4}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isHlsConfigurationValid()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-direct {p0, p1, p2, v5, p4}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->createMediaAssetInfoWithHlsConfiguration(JLjava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;->isValid()Z

    .line 46
    .line 47
    .line 48
    move-result p4

    .line 49
    if-eqz p4, :cond_2

    .line 50
    .line 51
    move-object v2, p0

    .line 52
    move-wide v3, p1

    .line 53
    move-object v6, p3

    .line 54
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->createMediaAssetInfoWithCrabsConfiguration(JLjava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_2
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    return-object v1
.end method

.method public assetInfoFromMediaApi(J[Ljava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->requestExtendedAssetUrls(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    array-length v2, p3

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    if-ge v3, v2, :cond_3

    .line 15
    .line 16
    aget-object v5, p3, v3

    .line 17
    .line 18
    const-string v6, "HLS"

    .line 19
    .line 20
    invoke-static {v5, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    if-nez v6, :cond_1

    .line 25
    .line 26
    if-nez v4, :cond_1

    .line 27
    .line 28
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 29
    .line 30
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-direct {p0, v4, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->fetchMiniSinfs(Ljava/lang/String;Ljava/util/Map;)V

    .line 35
    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    :cond_1
    invoke-virtual {p0, p1, p2, v5, p4}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->assetInfoFromFastPlaybackData(JLjava/lang/String;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    if-eqz v5, :cond_2

    .line 43
    .line 44
    invoke-virtual {v5}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    return-object v5

    .line 48
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    return-object v1
.end method

.method public checkCaptivePortal()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->pingAppleCaptivePortal()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 10
    .line 11
    const-string v0, "https://www.apple.com"

    .line 12
    .line 13
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isHostReachable(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 21
    .line 22
    const-string v0, "Checking captive portal, Host is unreachable with current settings "

    .line 23
    .line 24
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public fetchAudioAnalysisIfAvailable(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V
    .locals 1

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    sget-object p0, Ln9/d;->d:Ln9/d;

    .line 9
    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    new-instance p0, Ln9/d;

    .line 13
    .line 14
    invoke-direct {p0}, Ln9/d;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object p0, Ln9/d;->d:Ln9/d;

    .line 18
    .line 19
    :cond_0
    sget-object p0, Ln9/d;->d:Ln9/d;

    .line 20
    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    sget-object v0, Lo9/g;->PLAYBACK:Lo9/g;

    .line 33
    .line 34
    invoke-virtual {p0, p1, v0}, Ln9/d;->d(Ljava/util/List;Lo9/g;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public getPlaybackStoreId(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-wide p0

    .line 10
    :catch_0
    move-exception p0

    .line 11
    new-instance p1, Ljava/io/IOException;

    .line 12
    .line 13
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method

.method public getPreferredFlavors()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->flavorSelector:Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;->preferredFlavorsForMediaItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)[Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getSubscriptionStatusForCurrentUser()I
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object p0, p0, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->a()Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object p0
    :try_end_0
    .catch LR8/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    const/4 v2, -0x1

    .line 23
    const/4 v3, 0x0

    .line 24
    :goto_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-ge v3, v4, :cond_8

    .line 29
    .line 30
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    check-cast v4, LS8/f;

    .line 35
    .line 36
    iget-wide v5, v4, LS8/f;->a:J

    .line 37
    .line 38
    cmp-long v7, v5, v0

    .line 39
    .line 40
    if-eqz v7, :cond_0

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_0
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iget v4, v4, LS8/f;->b:I

    .line 48
    .line 49
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    if-nez v4, :cond_1

    .line 54
    .line 55
    const-string v6, "kFPSubscriptionInitialState"

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v6, 0x1

    .line 59
    if-ne v4, v6, :cond_2

    .line 60
    .line 61
    const-string v6, "kFPSubscriptionCanStreamContent"

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    const/4 v6, 0x2

    .line 65
    if-ne v4, v6, :cond_3

    .line 66
    .line 67
    const-string v6, "kFPSubscriptionCanPlayContent"

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    const/4 v6, 0x3

    .line 71
    if-ne v4, v6, :cond_4

    .line 72
    .line 73
    const-string v6, "kFPSubscriptionCanStreamAndPlayContent"

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    const/4 v6, 0x4

    .line 77
    if-ne v4, v6, :cond_5

    .line 78
    .line 79
    const-string v6, "kFPSubscriptionCanPlayContentButExpired"

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    const/16 v6, 0x8

    .line 83
    .line 84
    if-ne v4, v6, :cond_6

    .line 85
    .line 86
    const-string v6, "kFPSubscriptionHasBeenCleaned"

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_6
    const/16 v6, 0x9

    .line 90
    .line 91
    if-ne v4, v6, :cond_7

    .line 92
    .line 93
    const-string v6, "kFPSubscriptionHasBeenRemoved"

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_7
    const-string v6, "Unknown Subscription State: "

    .line 97
    .line 98
    invoke-static {v4, v6}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    :goto_1
    filled-new-array {v2, v5, v6}, [Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    const-string v5, "getSubscriptionStatus() FairPlay account id (%d) currentFairPlaySubscriptionStatus: %d - %s "

    .line 107
    .line 108
    invoke-static {v5, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move v2, v4

    .line 112
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_8
    return v2

    .line 116
    :catch_0
    move-exception p0

    .line 117
    invoke-virtual {p0}, LR8/b;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    new-instance v0, Ljava/io/IOException;

    .line 121
    .line 122
    new-instance v1, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    const-string v2, "Error getting subscription status. "

    .line 125
    .line 126
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw v0
.end method

.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_3

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->callback:Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 19
    .line 20
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Ljava/lang/Exception;

    .line 23
    .line 24
    invoke-interface {v0, p0, p1}, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;->onPostAssetRequestError(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/Exception;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->callback:Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 31
    .line 32
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 35
    .line 36
    invoke-interface {v0, p0, p1}, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;->onPostAssetRequestComplete(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->callback:Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;

    .line 41
    .line 42
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 43
    .line 44
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Ljava/io/IOException;

    .line 47
    .line 48
    invoke-interface {v0, p0, p1}, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;->onAssetRequestError(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/io/IOException;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->callback:Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 55
    .line 56
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p1, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 59
    .line 60
    invoke-interface {v0, p0, p1}, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;->onAssetRequestComplete(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public isCellularDataSaverEnabled()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isConnectedToWifi()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isCellularDataSaverEnabled()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isDebugBuild()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isForceCellularDataSaverEnabled()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    :cond_1
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_2
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public postRequestAsset(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public abstract requestAsset()Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public requestLease()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->requestLease(Z)V

    return-void
.end method

.method public requestLease(Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldUseLeaseForSubscriptionPlayback()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    invoke-interface {v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->shouldForceLeaseAcquisition()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->getSubscriptionStatusForCurrentUser()I

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, p0, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->requestLeaseAsync(Ljava/lang/String;Ljava/lang/Runnable;)V

    return-void

    :cond_2
    :goto_0
    if-eqz p1, :cond_3

    .line 5
    :try_start_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->requestLeaseAwait(Ljava/lang/String;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    .line 6
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    goto :goto_1

    .line 7
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, p0, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->requestLeaseAsync(Ljava/lang/String;Ljava/lang/Runnable;)V

    :goto_1
    return-void
.end method

.method public run()V
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->requestAsset()Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J
    :try_end_0
    .catch Landroid/os/OperationCanceledException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :catch_0
    move-exception v1

    .line 22
    goto :goto_0

    .line 23
    :catch_1
    move-exception p0

    .line 24
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest$RequestAssetUnhandledException;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest$RequestAssetUnhandledException;-><init>(Ljava/lang/Exception;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :goto_0
    const/4 v2, 0x2

    .line 34
    invoke-virtual {p0, v2, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 39
    .line 40
    .line 41
    :catch_2
    :goto_1
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->postRequestAsset(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public shouldWaitForLease(ZZ)Z
    .locals 13

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/4 v2, 0x1

    .line 6
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-virtual {v3}, Llb/b;->h()Llb/b$b;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    iget-object v3, v3, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 15
    .line 16
    invoke-virtual {v3}, Lcom/apple/android/music/foothill/impl/e;->a()Ljava/util/ArrayList;

    .line 17
    .line 18
    .line 19
    move-result-object v3
    :try_end_0
    .catch LR8/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    move v6, v2

    .line 25
    move v5, v4

    .line 26
    :goto_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    if-ge v5, v7, :cond_d

    .line 31
    .line 32
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    check-cast v7, LS8/f;

    .line 37
    .line 38
    iget-wide v8, v7, LS8/f;->a:J

    .line 39
    .line 40
    cmp-long v10, v8, v0

    .line 41
    .line 42
    if-eqz v10, :cond_0

    .line 43
    .line 44
    goto/16 :goto_3

    .line 45
    .line 46
    :cond_0
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    iget v7, v7, LS8/f;->b:I

    .line 51
    .line 52
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    const/4 v10, 0x3

    .line 57
    const/4 v11, 0x2

    .line 58
    if-nez v7, :cond_1

    .line 59
    .line 60
    const-string v12, "kFPSubscriptionInitialState"

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    if-ne v7, v2, :cond_2

    .line 64
    .line 65
    const-string v12, "kFPSubscriptionCanStreamContent"

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    if-ne v7, v11, :cond_3

    .line 69
    .line 70
    const-string v12, "kFPSubscriptionCanPlayContent"

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    if-ne v7, v10, :cond_4

    .line 74
    .line 75
    const-string v12, "kFPSubscriptionCanStreamAndPlayContent"

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    const/4 v12, 0x4

    .line 79
    if-ne v7, v12, :cond_5

    .line 80
    .line 81
    const-string v12, "kFPSubscriptionCanPlayContentButExpired"

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_5
    const/16 v12, 0x8

    .line 85
    .line 86
    if-ne v7, v12, :cond_6

    .line 87
    .line 88
    const-string v12, "kFPSubscriptionHasBeenCleaned"

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_6
    const/16 v12, 0x9

    .line 92
    .line 93
    if-ne v7, v12, :cond_7

    .line 94
    .line 95
    const-string v12, "kFPSubscriptionHasBeenRemoved"

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_7
    const-string v12, "Unknown Subscription State: "

    .line 99
    .line 100
    invoke-static {v7, v12}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v12

    .line 104
    :goto_1
    filled-new-array {v8, v9, v12}, [Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    const-string v9, "shouldWaitForLease() FairPlay account id (%d) currentFairPlaySubscriptionStatus: %d - %s"

    .line 109
    .line 110
    invoke-static {v9, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    if-nez v7, :cond_8

    .line 114
    .line 115
    :goto_2
    move v6, v2

    .line 116
    goto :goto_3

    .line 117
    :cond_8
    if-ne v7, v2, :cond_9

    .line 118
    .line 119
    iget-object v6, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 120
    .line 121
    invoke-interface {v6}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->isCurrentLeaseExpired()Z

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-eqz v6, :cond_b

    .line 126
    .line 127
    if-nez p2, :cond_b

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_9
    if-ne v7, v11, :cond_a

    .line 131
    .line 132
    if-nez p1, :cond_b

    .line 133
    .line 134
    if-nez p2, :cond_b

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_a
    if-ne v7, v10, :cond_c

    .line 138
    .line 139
    :cond_b
    move v6, v4

    .line 140
    :cond_c
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_d
    return v6

    .line 144
    :catch_0
    move-exception p0

    .line 145
    invoke-virtual {p0}, LR8/b;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    return v2
.end method

.method public throwIfAgeVerificationNeeded()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/model/ErrorConditionException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getAgeVerificationExpirationDate()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isExplicitContent()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    cmp-long p0, v2, v0

    .line 18
    .line 19
    if-gtz p0, :cond_1

    .line 20
    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    cmp-long p0, v0, v2

    .line 26
    .line 27
    if-ltz p0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance p0, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 31
    .line 32
    const-string v0, "PLAYBACK_ERRORCODE_AGE_VERIFICATION_REQUIRED"

    .line 33
    .line 34
    const/16 v1, 0xeba

    .line 35
    .line 36
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :cond_1
    :goto_0
    return-void
.end method
