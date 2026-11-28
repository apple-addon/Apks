.class public final Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;
.super Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$Companion;,
        Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J2\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00122\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015H\u0014J\u001c\u0010\u0017\u001a\u00020\u000f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J*\u0010\u0019\u001a\u00020\u000f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00122\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015H\u0014J\u001c\u0010\u001b\u001a\u00020\u000f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020 H\u0002J$\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050$2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u000c\u0010\r\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;",
        "Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;",
        "station",
        "Lcom/apple/android/music/model/RadioStation;",
        "containerStoreId",
        "",
        "<init>",
        "(Lcom/apple/android/music/model/RadioStation;Ljava/lang/String;)V",
        "streamItem",
        "Lcom/apple/android/music/playback/model/RadioMediaItem;",
        "getStreamItem",
        "()Lcom/apple/android/music/playback/model/RadioMediaItem;",
        "setStreamItem",
        "(Lcom/apple/android/music/playback/model/RadioMediaItem;)V",
        "parseContentDictionaryKey",
        "",
        "key",
        "payload",
        "",
        "",
        "items",
        "",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "parseStationDictionary",
        "stationDictionary",
        "parseTrackDictionary",
        "trackDictionary",
        "parseTrackAssetInfo",
        "assetInfoDictionary",
        "radioStreamTypeFromDetectorStreamType",
        "Lcom/apple/android/music/model/RadioStation$StreamType;",
        "streamType",
        "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;",
        "radioMediaItemStreamTypeFromDetectorStreamType",
        "Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;",
        "peekStream",
        "Lkotlin/Pair;",
        "streamUrl",
        "peekLength",
        "",
        "Companion",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$Companion;

.field public static final TAG:Ljava/lang/String; = "RadioPlaybackParser"


# instance fields
.field private final containerStoreId:Ljava/lang/String;

.field private final station:Lcom/apple/android/music/model/RadioStation;

.field private volatile streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->Companion:Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->$stable:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/RadioStation;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "station"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->containerStoreId:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method private final parseStationDictionary(Ljava/util/Map;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const-string v0, "name"

    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_0
    const-string v1, "artwork-url"

    .line 19
    .line 20
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :cond_1
    const-string v2, "is-explicit"

    .line 33
    .line 34
    invoke-virtual {p0, p1, v2}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseBoolean(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 46
    .line 47
    invoke-virtual {v2}, Lcom/apple/android/music/model/RadioStation;->isExplicit()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 52
    .line 53
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->containerStoreId:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 59
    .line 60
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 64
    .line 65
    invoke-virtual {v3, v1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/RadioStation;->setExplicitContent(Z)V

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/apple/android/music/model/RadioStation;->getStationProviderName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-nez v1, :cond_4

    .line 86
    .line 87
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 88
    .line 89
    invoke-virtual {v1, v0}, Lcom/apple/android/music/model/RadioStation;->setStationProviderName(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    const-string v0, "rules"

    .line 93
    .line 94
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_7

    .line 99
    .line 100
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    instance-of v0, p1, Ljava/util/Map;

    .line 105
    .line 106
    if-eqz v0, :cond_5

    .line 107
    .line 108
    check-cast p1, Ljava/util/Map;

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_5
    const/4 p1, 0x0

    .line 112
    :goto_1
    if-eqz p1, :cond_7

    .line 113
    .line 114
    :try_start_0
    const-string v0, "like-enabled"

    .line 115
    .line 116
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseBoolean(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-eqz p1, :cond_6

    .line 121
    .line 122
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    goto :goto_2

    .line 127
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioStation;->isLikeEnabled()Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 134
    .line 135
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/RadioStation;->setLikeEnabled(Z)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 136
    .line 137
    .line 138
    :catch_0
    :cond_7
    return-void
.end method

.method private final parseTrackAssetInfo(Ljava/util/Map;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "assets"

    .line 2
    .line 3
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    instance-of v0, p1, Ljava/util/List;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Ljava/util/List;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p1, v1

    .line 16
    :goto_0
    if-nez p1, :cond_1

    .line 17
    .line 18
    goto/16 :goto_3

    .line 19
    .line 20
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    check-cast p1, Ljava/lang/Iterable;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_a

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    instance-of v2, v0, Ljava/util/Map;

    .line 40
    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    check-cast v0, Ljava/util/Map;

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    move-object v0, v1

    .line 47
    :goto_2
    if-nez v0, :cond_3

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    const-string v2, "stream-url"

    .line 51
    .line 52
    invoke-virtual {p0, v0, v2}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const-string v3, "flavor"

    .line 57
    .line 58
    invoke-virtual {p0, v0, v3}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    if-nez v3, :cond_4

    .line 63
    .line 64
    const-string v3, ""

    .line 65
    .line 66
    :cond_4
    const-string v4, "stream-protocol"

    .line 67
    .line 68
    invoke-virtual {p0, v0, v4}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    const-string v4, "stream-key-server-url"

    .line 72
    .line 73
    invoke-virtual {p0, v0, v4}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    const-string v5, "stream-key-cert-url"

    .line 78
    .line 79
    invoke-virtual {p0, v0, v5}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-nez v2, :cond_5

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    if-nez v5, :cond_6

    .line 91
    .line 92
    new-instance v5, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;

    .line 93
    .line 94
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 95
    .line 96
    invoke-static {v6}, Lcom/apple/android/music/playback/queue/UtilsKt;->convertToPlaybackRadioStation(Lcom/apple/android/music/model/RadioStation;)Lcom/apple/android/music/playback/model/PlayerRadioStation;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-direct {v5, v6}, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;-><init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v5}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->setStreamItem(Lcom/apple/android/music/playback/model/RadioMediaItem;)V

    .line 104
    .line 105
    .line 106
    :cond_6
    new-instance v5, Lcom/apple/android/music/playback/model/MediaItemAsset;

    .line 107
    .line 108
    invoke-direct {v5}, Lcom/apple/android/music/playback/model/MediaItemAsset;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5, v2}, Lcom/apple/android/music/playback/model/MediaItemAsset;->setStreamUrl(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    if-eqz v4, :cond_7

    .line 115
    .line 116
    sget-object v6, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->KEY_SERVER_URL:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v5, v6, v4}, Lcom/apple/android/music/playback/model/MediaItemAsset;->putExtra(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    :cond_7
    if-eqz v0, :cond_8

    .line 122
    .line 123
    sget-object v4, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->KEY_CERT_URL:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v5, v4, v0}, Lcom/apple/android/music/playback/model/MediaItemAsset;->putExtra(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    :cond_8
    const/16 v0, 0x15e

    .line 129
    .line 130
    invoke-direct {p0, v2, v0}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->peekStream(Ljava/lang/String;I)Lkotlin/Pair;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v2, Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Ljava/lang/String;

    .line 145
    .line 146
    sget-object v4, Lcom/apple/android/music/playback/queue/StreamTypeDetector;->Companion:Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;

    .line 147
    .line 148
    invoke-virtual {v4, v2, v0}, Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;->streamTypeFromResponseBody(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 156
    .line 157
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->radioStreamTypeFromDetectorStreamType(Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;)Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-virtual {v2, v4}, Lcom/apple/android/music/model/RadioStation;->setStreamType(Lcom/apple/android/music/model/RadioStation$StreamType;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    if-eqz v2, :cond_9

    .line 169
    .line 170
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->radioMediaItemStreamTypeFromDetectorStreamType(Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;)Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-virtual {v2, v4}, Lcom/apple/android/music/playback/model/RadioMediaItem;->setStreamType(Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;)V

    .line 175
    .line 176
    .line 177
    :cond_9
    sget-object v2, Lcom/apple/android/music/playback/queue/RadioMediaItemFactory;->Companion:Lcom/apple/android/music/playback/queue/RadioMediaItemFactory$Companion;

    .line 178
    .line 179
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->station:Lcom/apple/android/music/model/RadioStation;

    .line 180
    .line 181
    invoke-virtual {v2, v0, v4}, Lcom/apple/android/music/playback/queue/RadioMediaItemFactory$Companion;->create(Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;Lcom/apple/android/music/model/RadioStation;)Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {v0, v3, v5}, Lcom/apple/android/music/playback/model/RadioMediaItem;->addAssetForFlavor(Ljava/lang/String;Lcom/apple/android/music/playback/model/MediaItemAsset;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.playback.model.RadioMediaItemCollection"

    .line 193
    .line 194
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    check-cast v2, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;

    .line 198
    .line 199
    invoke-virtual {v2, v0, v3}, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;->addRadioMediaItem(Lcom/apple/android/music/playback/model/RadioMediaItem;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    goto/16 :goto_1

    .line 203
    .line 204
    :cond_a
    :goto_3
    return-void
.end method

.method private final peekStream(Ljava/lang/String;I)Lkotlin/Pair;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$peekStream$result$1;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$peekStream$result$1;-><init>(Ljava/lang/String;ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    sget-object p1, Lei/f;->a:Lei/f;

    .line 8
    .line 9
    invoke-static {p1, p0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;

    .line 14
    .line 15
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    new-instance p1, Lkotlin/Pair;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;->getBody()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;->getContentType()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-direct {p1, p2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-object p1
.end method

.method private final radioMediaItemStreamTypeFromDetectorStreamType(Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;)Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    aget p0, p0, p1

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    if-eq p0, p1, :cond_4

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    if-eq p0, p1, :cond_3

    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    if-eq p0, p1, :cond_2

    .line 20
    .line 21
    const/4 p1, 0x4

    .line 22
    if-eq p0, p1, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x5

    .line 25
    if-ne p0, p1, :cond_0

    .line 26
    .line 27
    sget-object p0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->Other:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    new-instance p0, Lai/n;

    .line 31
    .line 32
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    sget-object p0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->Shoutcast:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_2
    sget-object p0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->PLS:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_3
    sget-object p0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->M3U:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_4
    sget-object p0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->HLS:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 46
    .line 47
    return-object p0
.end method

.method private final radioStreamTypeFromDetectorStreamType(Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;)Lcom/apple/android/music/model/RadioStation$StreamType;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    aget p0, p0, p1

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    if-eq p0, p1, :cond_4

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    if-eq p0, p1, :cond_3

    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    if-eq p0, p1, :cond_2

    .line 20
    .line 21
    const/4 p1, 0x4

    .line 22
    if-eq p0, p1, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x5

    .line 25
    if-ne p0, p1, :cond_0

    .line 26
    .line 27
    sget-object p0, Lcom/apple/android/music/model/RadioStation$StreamType;->Other:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    new-instance p0, Lai/n;

    .line 31
    .line 32
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    sget-object p0, Lcom/apple/android/music/model/RadioStation$StreamType;->Shoutcast:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_2
    sget-object p0, Lcom/apple/android/music/model/RadioStation$StreamType;->PLS:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_3
    sget-object p0, Lcom/apple/android/music/model/RadioStation$StreamType;->M3U:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_4
    sget-object p0, Lcom/apple/android/music/model/RadioStation$StreamType;->HLS:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 46
    .line 47
    return-object p0
.end method


# virtual methods
.method public getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public parseContentDictionaryKey(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "payload"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "items"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseContentDictionaryKey(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    const-string p3, "station-dict"

    .line 26
    .line 27
    invoke-virtual {p1, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    if-eqz p3, :cond_0

    .line 32
    .line 33
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->parseStationDictionary(Ljava/util/Map;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    const-string p0, "station-track-dict"

    .line 37
    .line 38
    invoke-virtual {p1, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public parseTrackDictionary(Ljava/util/Map;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "trackDictionary"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "items"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    const-string v0, "asset-info"

    .line 18
    .line 19
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    instance-of v1, v0, Ljava/util/Map;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    check-cast v0, Ljava/util/Map;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object v0, v2

    .line 38
    :goto_0
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->parseTrackAssetInfo(Ljava/util/Map;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseTrackDictionary(Ljava/util/Map;Ljava/util/List;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_3
    const-string p2, "adam-id"

    .line 64
    .line 65
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseInt(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    if-eqz p2, :cond_4

    .line 70
    .line 71
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    const/4 p2, 0x0

    .line 77
    :goto_1
    const-string v0, "track-info"

    .line 78
    .line 79
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_6

    .line 84
    .line 85
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    instance-of v0, p1, Ljava/util/Map;

    .line 90
    .line 91
    if-eqz v0, :cond_5

    .line 92
    .line 93
    move-object v2, p1

    .line 94
    check-cast v2, Ljava/util/Map;

    .line 95
    .line 96
    :cond_5
    if-eqz v2, :cond_6

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getTrackInfoById()Ljava/util/Map;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-interface {p0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    :cond_6
    return-void
.end method

.method public setStreamItem(Lcom/apple/android/music/playback/model/RadioMediaItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    return-void
.end method
