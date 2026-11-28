.class public final Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b\"\u0004\u0008\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u0002H\u001dH\u0016\u00a2\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001e\u001a\u00020!H\u0002J\u0016\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001e\u001a\u00020#H\u0002R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00070\u0005X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0008\u0010\t\"\u0004\u0008\n\u0010\u000bR\u001c\u0010\u000c\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0012\u0010\u000e\"\u0004\u0008\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019\u00a8\u0006%"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;",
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
        "parseTracksMediaApiResponse",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "parseTracksMediaApiAutoPlayResponse",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser$Companion;

.field private static final TAG:Ljava/lang/String;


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
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->Companion:Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser$Companion;

    .line 8
    .line 9
    const-string v0, "AutoPlayPlaybackResponseParser"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->TAG:Ljava/lang/String;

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
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->trackInfoById:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method private final parseTracksMediaApiAutoPlayResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->getAutoPlayResponse()Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/AutoPlay;->getTracks()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->getAutoPlayResponse()Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/AutoPlay;->getStation()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlayParams;->getStationHash()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlayParams;->getId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlayParams;->getStationHash()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->setStationHash(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlayParams;->getId()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->setStationId(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->getAutoPlayResponse()Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/AutoPlay;->getTracks()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-eqz p1, :cond_2

    .line 71
    .line 72
    array-length v0, p1

    .line 73
    const/4 v1, 0x0

    .line 74
    :goto_0
    if-ge v1, v0, :cond_2

    .line 75
    .line 76
    aget-object v2, p1, v1

    .line 77
    .line 78
    invoke-static {v2}, Lcom/apple/android/music/playback/model/MediaEntityToStoreMediaItemExtensionKt;->toStoreMediaItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-interface {p0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    add-int/lit8 v1, v1, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    return-object p0
.end method

.method private final parseTracksMediaApiResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    array-length v0, p1

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, v0, :cond_0

    .line 15
    .line 16
    aget-object v2, p1, v1

    .line 17
    .line 18
    invoke-static {v2}, Lcom/apple/android/music/playback/model/MediaEntityToStoreMediaItemExtensionKt;->toStoreMediaItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {p0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-object p0
.end method


# virtual methods
.method public getStationHash()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->stationHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->stationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->trackInfoById:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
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
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->parseTracksMediaApiResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;

    .line 17
    .line 18
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->parseTracksMediaApiAutoPlayResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    const-string v0, "AutoPlayPlaybackResponseParser::parseTracksResponse invalid response type "

    .line 26
    .line 27
    invoke-static {p1, v0}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0
.end method

.method public setStationHash(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->stationHash:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->stationId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStreamItem(Lcom/apple/android/music/playback/model/RadioMediaItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->streamItem:Lcom/apple/android/music/playback/model/RadioMediaItem;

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
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;->trackInfoById:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method
