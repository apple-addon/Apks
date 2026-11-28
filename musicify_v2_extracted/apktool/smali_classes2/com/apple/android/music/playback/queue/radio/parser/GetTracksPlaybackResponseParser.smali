.class public Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0008\u000c\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0017\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b\"\u0004\u0008\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u0002H\u001dH\u0016\u00a2\u0006\u0002\u0010\u001fJ\u0016\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001e\u001a\u00020 H\u0002J2\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\u000c\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\'H\u0014J\u001c\u0010(\u001a\u00020\"2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u0007H\u0002J*\u0010*\u001a\u00020\"2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\u000c\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\'H\u0002J*\u0010,\u001a\u00020\"2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\u000c\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\'H\u0014J\u0018\u0010.\u001a\u00020\"2\u000e\u0010/\u001a\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0007H\u0002J*\u00100\u001a\u00020\"2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\u000c\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\'H\u0002J\"\u00101\u001a\u0004\u0018\u00010\u00062\u000e\u00102\u001a\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00072\u0006\u0010#\u001a\u00020\u0006H\u0004J\'\u00103\u001a\u0004\u0018\u0001042\u000e\u00102\u001a\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00072\u0006\u0010#\u001a\u00020\u0006H\u0004\u00a2\u0006\u0002\u00105J\'\u00106\u001a\u0004\u0018\u0001072\u000e\u00102\u001a\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00072\u0006\u0010#\u001a\u00020\u0006H\u0004\u00a2\u0006\u0002\u00108J\u0018\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<H\u0014R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00070\u0005X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0008\u0010\t\"\u0004\u0008\n\u0010\u000bR\u001c\u0010\u000c\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0012\u0010\u000e\"\u0004\u0008\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019\u00a8\u0006>"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;",
        "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;",
        "<init>",
        "()V",
        "trackInfoById",
        "",
        "",
        "",
        "getTrackInfoById",
        "()Ljava/util/Map;",
        "setTrackInfoById",
        "(Ljava/util/Map;)V",
        "stationId",
        "getStationId",
        "()Ljava/lang/String;",
        "setStationId",
        "(Ljava/lang/String;)V",
        "stationHash",
        "getStationHash",
        "setStationHash",
        "streamItem",
        "Lcom/apple/android/music/playback/model/RadioMediaItem;",
        "getStreamItem",
        "()Lcom/apple/android/music/playback/model/RadioMediaItem;",
        "setStreamItem",
        "(Lcom/apple/android/music/playback/model/RadioMediaItem;)V",
        "parseTracksResponse",
        "",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "T",
        "response",
        "(Ljava/lang/Object;)Ljava/util/List;",
        "Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;",
        "parseContentDictionaryKey",
        "",
        "key",
        "payload",
        "",
        "items",
        "",
        "parseStationDictionary",
        "stationDictionary",
        "parseTracksDictionary",
        "tracksDictionary",
        "parseTrackDictionary",
        "trackDictionary",
        "parseTrackInfo",
        "trackInfoDictionary",
        "parseTrackId",
        "parseString",
        "map",
        "parseInt",
        "",
        "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;",
        "parseBoolean",
        "",
        "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;",
        "checkTrueOrThrow",
        "condition",
        "exception",
        "Ljava/io/IOException;",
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

.field public static final Companion:Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser$Companion;

.field private static final TAG:Ljava/lang/String; = "GetTracksMapParser"


# instance fields
.field private stationHash:Ljava/lang/String;

.field private stationId:Ljava/lang/String;

.field private streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

.field private trackInfoById:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "**>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->Companion:Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->$stable:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->trackInfoById:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method private final parseStationDictionary(Ljava/util/Map;)V
    .locals 1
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
    const-string v0, "station-hash"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationHash()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->setStationHash(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "radio-station-id"

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :cond_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->setStationId(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationHash()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private final parseTrackId(Ljava/util/Map;Ljava/util/List;)V
    .locals 2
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
    sget-object v0, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->INSTANCE:Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->deserializeFromMap(Ljava/util/Map;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    const-string v0, "track-info"

    .line 20
    .line 21
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    instance-of v0, p1, Ljava/util/Map;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    check-cast p1, Ljava/util/Map;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    :goto_0
    if-eqz p1, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getTrackInfoById()Ljava/util/Map;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method private final parseTrackInfo(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "adam-id"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseInt(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getTrackInfoById()Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private final parseTracksDictionary(Ljava/util/Map;Ljava/util/List;)V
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
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    instance-of v0, p1, Ljava/util/List;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    check-cast p1, Ljava/util/List;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object p1, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationHash()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_8

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationHash()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_8

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationHash()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    instance-of v0, p1, Ljava/util/List;

    .line 60
    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    check-cast p1, Ljava/util/List;

    .line 64
    .line 65
    :goto_0
    move-object v0, p1

    .line 66
    check-cast v0, Ljava/util/Collection;

    .line 67
    .line 68
    if-eqz v0, :cond_6

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_2

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    :cond_3
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_5

    .line 89
    .line 90
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    instance-of v2, v0, Ljava/util/Map;

    .line 95
    .line 96
    if-eqz v2, :cond_4

    .line 97
    .line 98
    check-cast v0, Ljava/util/Map;

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    move-object v0, v1

    .line 102
    :goto_2
    if-eqz v0, :cond_3

    .line 103
    .line 104
    invoke-virtual {p0, v0, p2}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseTrackDictionary(Ljava/util/Map;Ljava/util/List;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    return-void

    .line 109
    :cond_6
    :goto_3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-nez p1, :cond_7

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationHash()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    :cond_7
    return-void

    .line 119
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationId()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->getStationHash()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method private final parseTracksResponse(Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 10
    const-string v0, "station-dict"

    const-string v1, "station-track-dict"

    const-string v2, "getTracks server error code: "

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v4, 0x1

    .line 12
    :try_start_0
    sget-object v5, Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse$Companion;

    invoke-virtual {v5, p1}, Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse$Companion;->hasError(Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;)Z

    move-result v6

    if-eqz v6, :cond_1

    .line 13
    invoke-virtual {v5, p1}, Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse$Companion;->getErrorCode(Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;)Ljava/lang/Integer;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_0
    const/4 p0, 0x0

    .line 14
    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 15
    new-instance v0, Lcom/apple/android/music/playback/model/ErrorConditionException;

    invoke-direct {v0, p1, p0, v4}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;IZ)V

    throw v0

    .line 16
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;->getContent()Ljava/util/Map;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    sget-object v2, Lbi/x;->a:Lbi/x;

    if-nez p1, :cond_2

    return-object v2

    .line 18
    :cond_2
    :try_start_1
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    return-object v2

    .line 19
    :cond_3
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    .line 20
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 21
    instance-of v5, v2, Ljava/util/Map;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-eqz v5, :cond_4

    .line 22
    :try_start_2
    check-cast v2, Ljava/util/Map;

    .line 23
    invoke-virtual {p0, v0, v2, v3}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseContentDictionaryKey(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V
    :try_end_2
    .catch Ljava/lang/ClassCastException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 24
    :catch_1
    :cond_4
    :try_start_3
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 25
    instance-of v0, p1, Ljava/util/Map;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    if-eqz v0, :cond_5

    .line 26
    :try_start_4
    check-cast p1, Ljava/util/Map;

    .line 27
    invoke-virtual {p0, v1, p1, v3}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseContentDictionaryKey(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V
    :try_end_4
    .catch Ljava/lang/ClassCastException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :catch_2
    :cond_5
    return-object v3

    .line 28
    :goto_1
    instance-of p1, p0, Ljava/io/IOException;

    if-eqz p1, :cond_6

    .line 29
    throw p0

    .line 30
    :cond_6
    new-instance p1, Lcom/apple/android/music/playback/model/ErrorConditionException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    const-string v0, "Error parsing response: "

    .line 31
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/16 v0, 0x1f4

    .line 32
    invoke-direct {p1, p0, v0, v4}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;IZ)V

    throw p1
.end method


# virtual methods
.method public checkTrueOrThrow(ZLjava/io/IOException;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string p0, "exception"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    throw p2
.end method

.method public getStationHash()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->stationHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->stationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrackInfoById()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "**>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->trackInfoById:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final parseBoolean(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .line 1
    const-string p0, "map"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "key"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    instance-of p1, p0, Ljava/lang/Boolean;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    check-cast p0, Ljava/lang/Boolean;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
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
    const-string v0, "station-dict"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseStationDictionary(Ljava/util/Map;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const-string v0, "station-track-dict"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseTracksDictionary(Ljava/util/Map;Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public final parseInt(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Integer;"
        }
    .end annotation

    .line 1
    const-string p0, "map"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "key"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 p1, 0x0

    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    instance-of p2, p0, Ljava/lang/Number;

    .line 20
    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    check-cast p0, Ljava/lang/Number;

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_1
    instance-of p2, p0, Ljava/lang/String;

    .line 35
    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    check-cast p0, Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {p0}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_2
    return-object p1
.end method

.method public final parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    const-string p0, "map"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "key"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public parseTrackDictionary(Ljava/util/Map;Ljava/util/List;)V
    .locals 2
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
    const-string v0, "track-info"

    .line 12
    .line 13
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    instance-of v1, v0, Ljava/util/Map;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    check-cast v0, Ljava/util/Map;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseTrackInfo(Ljava/util/Map;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    const-string v0, "adam-id"

    .line 37
    .line 38
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseTrackId(Ljava/util/Map;Ljava/util/List;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void
.end method

.method public parseTracksResponse(Ljava/lang/Object;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;

    if-eqz v0, :cond_0

    .line 2
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;

    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->parseTracksResponse(Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;)Ljava/util/List;

    move-result-object p0

    return-object p0

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "GetTracksPlaybackResponseParser::parseTracksResponse invalid response type "

    .line 4
    invoke-static {p1, v0}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public setStationHash(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->stationHash:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->stationId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStreamItem(Lcom/apple/android/music/playback/model/RadioMediaItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    return-void
.end method

.method public setTrackInfoById(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "**>;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;->trackInfoById:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method
