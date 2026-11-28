.class public final Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B/\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\u0008\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nB/\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0014\u0010\u0008\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\u000cJ\r\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR$\u0010\u0008\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010 \u00a8\u0006!"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;",
        "",
        "Landroid/content/Context;",
        "context",
        "",
        "playbackStoreId",
        "",
        "",
        "additionalParameters",
        "<init>",
        "(Landroid/content/Context;JLjava/util/Map;)V",
        "cloudLibraryUniversalId",
        "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V",
        "",
        "run",
        "()I",
        "adamId",
        "endpointType",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "assetInfoForFlavor",
        "(JLjava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "id",
        "Landroid/content/Context;",
        "Lw9/a;",
        "mMediaApi",
        "Lw9/a;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;",
        "mediaApiPlayAssetResponse",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;",
        "Ljava/util/Map;",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final TAG:Ljava/lang/String;

.field private additionalParameters:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final context:Landroid/content/Context;

.field private final id:Ljava/lang/String;

.field private final mMediaApi:Lw9/a;

.field private mediaApiPlayAssetResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;


# direct methods
.method public constructor <init>(Landroid/content/Context;JLjava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "J",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "WebPlaybackRequest"

    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->TAG:Ljava/lang/String;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->context:Landroid/content/Context;

    .line 4
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->id:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->additionalParameters:Ljava/util/Map;

    .line 6
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->mMediaApi:Lw9/a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cloudLibraryUniversalId"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    const-string v0, "WebPlaybackRequest"

    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->TAG:Ljava/lang/String;

    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->context:Landroid/content/Context;

    .line 10
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->id:Ljava/lang/String;

    .line 11
    iput-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->additionalParameters:Ljava/util/Map;

    .line 12
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->mMediaApi:Lw9/a;

    return-void
.end method

.method public static final synthetic access$getAdditionalParameters$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->additionalParameters:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getId$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMMediaApi$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;)Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->mMediaApi:Lw9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMediaApiPlayAssetResponse$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->mediaApiPlayAssetResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setMediaApiPlayAssetResponse$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->mediaApiPlayAssetResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final assetInfoForFlavor(JLjava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 12

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->mediaApiPlayAssetResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;->getAssets()[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-static {v0, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object p0, v1

    .line 27
    :goto_0
    if-nez p0, :cond_1

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    if-eqz p3, :cond_2

    .line 31
    .line 32
    invoke-static {p3}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 39
    .line 40
    .line 41
    move-result-wide v1

    .line 42
    :goto_1
    move-wide v6, v1

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const-wide/16 v1, 0x0

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;->getUrl()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const-string v2, ""

    .line 55
    .line 56
    if-eqz v1, :cond_6

    .line 57
    .line 58
    const-string v3, ".m3u8"

    .line 59
    .line 60
    invoke-static {v1, v3, v0}, LGj/w;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    const/4 v1, 0x1

    .line 65
    if-ne v0, v1, :cond_6

    .line 66
    .line 67
    new-instance v3, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 68
    .line 69
    sget-object v11, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->HLS_SUBPLAYBACK_DISPATCH:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 70
    .line 71
    const-string v8, "HLS"

    .line 72
    .line 73
    const/4 v10, 0x7

    .line 74
    move-wide v4, p1

    .line 75
    move/from16 v9, p4

    .line 76
    .line 77
    invoke-direct/range {v3 .. v11}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;->getFairPlayKeyCertificateUrl()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    if-nez p1, :cond_3

    .line 85
    .line 86
    const-string p1, "https://s.mzstatic.com/skdtool_2021_certbundle.bin"

    .line 87
    .line 88
    :cond_3
    invoke-virtual {v3, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyCertUrl(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;->getKeyServerUrl()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-nez p1, :cond_4

    .line 96
    .line 97
    const-string p1, "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps"

    .line 98
    .line 99
    :cond_4
    invoke-virtual {v3, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerUrl(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;->getUrl()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    if-nez p0, :cond_5

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_5
    move-object v2, p0

    .line 110
    :goto_3
    invoke-virtual {v3, v2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string p0, "simplified"

    .line 114
    .line 115
    invoke-virtual {v3, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerProtocolType(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    return-object v3

    .line 119
    :cond_6
    new-instance v3, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 120
    .line 121
    sget-object v11, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 122
    .line 123
    const-string v8, "LW"

    .line 124
    .line 125
    const/4 v10, 0x1

    .line 126
    move-wide v4, p1

    .line 127
    move/from16 v9, p4

    .line 128
    .line 129
    invoke-direct/range {v3 .. v11}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;->getUrl()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    if-nez p0, :cond_7

    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_7
    move-object v2, p0

    .line 140
    :goto_4
    invoke-virtual {v3, v2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    return-object v3
.end method

.method public final run()I
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;-><init>(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    sget-object p0, Lei/f;->a:Lei/f;

    .line 8
    .line 9
    invoke-static {p0, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method
