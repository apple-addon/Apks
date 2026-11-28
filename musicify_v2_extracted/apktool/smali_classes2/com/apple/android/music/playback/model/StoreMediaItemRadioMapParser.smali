.class public final Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001a\u0010\u0008\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bJ$\u0010\u000c\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u000f\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0010\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0011\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0012\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J\u001c\u0010\u0013\u001a\u00020\u00142\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J$\u0010\u0018\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0019\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u001a\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J+\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002\u00a2\u0006\u0002\u0010\u001eJ+\u0010\u001f\u001a\u0004\u0018\u00010 2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002\u00a2\u0006\u0002\u0010!J&\u0010\"\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "RELEASE_DATE_FORMAT",
        "Ljava/text/DateFormat;",
        "deserializeFromMap",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "dictionary",
        "",
        "parseAdamId",
        "",
        "result",
        "parseAlbumId",
        "parseExplicit",
        "parseArtistId",
        "parseMetadata",
        "parseKind",
        "",
        "parseArtwork",
        "parseReleaseDate",
        "Ljava/util/Date;",
        "parseOffers",
        "parseDuration",
        "parseLyricsFlag",
        "parseBoolean",
        "",
        "key",
        "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;",
        "parseLong",
        "",
        "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;",
        "parseString",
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

.field public static final INSTANCE:Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;

.field private static final RELEASE_DATE_FORMAT:Ljava/text/DateFormat;

.field private static final TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->INSTANCE:Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;

    .line 7
    .line 8
    const-string v0, "StoreMediaItemRadioMapParser"

    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->TAG:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 13
    .line 14
    const-string v1, "MMM dd, yyyy"

    .line 15
    .line 16
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->RELEASE_DATE_FORMAT:Ljava/text/DateFormat;

    .line 22
    .line 23
    const/16 v0, 0x8

    .line 24
    .line 25
    sput v0, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->$stable:I

    .line 26
    .line 27
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final parseAdamId(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "adam-id"

    .line 7
    .line 8
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseLong(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const-string v0, "id"

    .line 15
    .line 16
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseLong(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_1
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iput-object p0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 27
    .line 28
    :cond_2
    :goto_0
    return-void
.end method

.method private final parseAlbumId(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "album-id"

    .line 7
    .line 8
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseLong(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    iput-object p0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method private final parseArtistId(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "artistId"

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseLong(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iput-object p0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private final parseArtwork(Ljava/util/Map;)Ljava/lang/String;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    const-string v0, "artwork"

    .line 2
    .line 3
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    instance-of v1, p1, Ljava/util/List;

    .line 12
    .line 13
    const-string v2, "url"

    .line 14
    .line 15
    if-eqz v1, :cond_6

    .line 16
    .line 17
    check-cast p1, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-wide/16 v3, 0x0

    .line 24
    .line 25
    move-object p1, v0

    .line 26
    move-wide v5, v3

    .line 27
    :catch_0
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_5

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    instance-of v7, v1, Ljava/util/Map;

    .line 38
    .line 39
    if-eqz v7, :cond_2

    .line 40
    .line 41
    check-cast v1, Ljava/util/Map;

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move-object v1, v0

    .line 45
    :goto_1
    if-nez v1, :cond_3

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    :try_start_0
    sget-object v7, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->INSTANCE:Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;

    .line 49
    .line 50
    const-string v8, "width"

    .line 51
    .line 52
    invoke-direct {v7, v1, v8}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseLong(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    if-eqz v8, :cond_4

    .line 57
    .line 58
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 59
    .line 60
    .line 61
    move-result-wide v8
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    move-wide v8, v3

    .line 64
    :goto_2
    cmp-long v10, v8, v5

    .line 65
    .line 66
    if-lez v10, :cond_1

    .line 67
    .line 68
    :try_start_1
    invoke-direct {v7, v1, v2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/ClassCastException; {:try_start_1 .. :try_end_1} :catch_1

    .line 72
    :catch_1
    move-wide v5, v8

    .line 73
    goto :goto_0

    .line 74
    :cond_5
    return-object p1

    .line 75
    :cond_6
    instance-of v1, p1, Ljava/util/Map;

    .line 76
    .line 77
    if-eqz v1, :cond_7

    .line 78
    .line 79
    check-cast p1, Ljava/util/Map;

    .line 80
    .line 81
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :cond_7
    return-object v0
.end method

.method private final parseBoolean(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of p1, p0, Ljava/lang/Boolean;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    check-cast p0, Ljava/lang/Boolean;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method private final parseDuration(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ")V"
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
    goto :goto_1

    .line 19
    :cond_1
    move-object v0, p1

    .line 20
    check-cast v0, Ljava/util/Collection;

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_4

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    instance-of v0, p1, Ljava/util/Map;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    move-object v1, p1

    .line 38
    check-cast v1, Ljava/util/Map;

    .line 39
    .line 40
    :cond_2
    if-nez v1, :cond_3

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_3
    const-string p1, "duration"

    .line 44
    .line 45
    invoke-direct {p0, v1, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseLong(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_4

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 52
    .line 53
    .line 54
    move-result-wide p0

    .line 55
    const/16 v0, 0x3e8

    .line 56
    .line 57
    int-to-long v0, v0

    .line 58
    mul-long/2addr p0, v0

    .line 59
    iput-wide p0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 60
    .line 61
    :cond_4
    :goto_1
    return-void
.end method

.method private final parseExplicit(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "is-explicit"

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseBoolean(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/16 p0, 0x1f4

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 p0, 0x64

    .line 19
    .line 20
    :goto_0
    iput p0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method private final parseKind(Ljava/util/Map;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)I"
        }
    .end annotation

    .line 1
    const-string v0, "kind"

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string p1, "Song"

    .line 8
    .line 9
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private final parseLong(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Long;"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    instance-of p2, p0, Ljava/lang/Number;

    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    check-cast p0, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    instance-of p2, p0, Ljava/lang/String;

    .line 25
    .line 26
    if-eqz p2, :cond_2

    .line 27
    .line 28
    check-cast p0, Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {p0}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_2
    return-object p1
.end method

.method private final parseLyricsFlag(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "hasLyrics"

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseBoolean(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    iput-boolean p0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private final parseMetadata(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseAdamId(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseAlbumId(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseKind(Ljava/util/Map;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 12
    .line 13
    const-string v0, "name"

    .line 14
    .line 15
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 20
    .line 21
    const-string v0, "collectionName"

    .line 22
    .line 23
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 28
    .line 29
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseArtistId(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "artistName"

    .line 33
    .line 34
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 39
    .line 40
    const-string v0, "url"

    .line 41
    .line 42
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseArtwork(Ljava/util/Map;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 53
    .line 54
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseReleaseDate(Ljava/util/Map;)Ljava/util/Date;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 59
    .line 60
    const-string v0, "isVocalAttenuationAllowed"

    .line 61
    .line 62
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    const/4 v2, 0x0

    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseBoolean(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 74
    .line 75
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    goto :goto_0

    .line 80
    :cond_0
    move v0, v2

    .line 81
    :goto_0
    iput-boolean v0, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 82
    .line 83
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseOffers(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 84
    .line 85
    .line 86
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseLyricsFlag(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 87
    .line 88
    .line 89
    iput v2, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 90
    .line 91
    return-void
.end method

.method private final parseOffers(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "offers"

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
    goto :goto_3

    .line 19
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_5

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    instance-of v2, v0, Ljava/util/Map;

    .line 34
    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    check-cast v0, Ljava/util/Map;

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_3
    move-object v0, v1

    .line 41
    :goto_2
    if-nez v0, :cond_4

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_4
    const-string v2, "type"

    .line 45
    .line 46
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const-string v3, "subscription"

    .line 51
    .line 52
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    iput-boolean p1, p2, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 60
    .line 61
    invoke-direct {p0, v0, p2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseDuration(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 62
    .line 63
    .line 64
    :cond_5
    :goto_3
    return-void
.end method

.method private final parseReleaseDate(Ljava/util/Map;)Ljava/util/Date;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/Date;"
        }
    .end annotation

    .line 1
    const-string v0, "releaseDate"

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 p1, 0x0

    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    :try_start_0
    sget-object v0, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->RELEASE_DATE_FORMAT:Ljava/text/DateFormat;

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 20
    .line 21
    .line 22
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return-object p0

    .line 24
    :catch_0
    :cond_1
    :goto_0
    return-object p1
.end method

.method private final parseString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method


# virtual methods
.method public final deserializeFromMap(Ljava/util/Map;)Lcom/apple/android/music/playback/model/StoreMediaItem;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;"
        }
    .end annotation

    .line 1
    const-string v0, "dictionary"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseAdamId(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseAlbumId(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseExplicit(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "metadata"

    .line 24
    .line 25
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    instance-of v2, v1, Ljava/util/Map;

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    :try_start_0
    check-cast v1, Ljava/util/Map;

    .line 40
    .line 41
    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseMetadata(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catch_0
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseMetadata(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseMetadata(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;->parseMetadata(Ljava/util/Map;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    iput-object p0, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetsRootDir:Ljava/lang/String;

    .line 71
    .line 72
    return-object v0
.end method
