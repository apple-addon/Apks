.class public final Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0011\n\u0002\u0008\r\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\r\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\r\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000c\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\r0\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\tJ\r\u0010\u0014\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\tJ\r\u0010\u0015\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u000bJ\u001b\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\tJ\r\u0010\u001a\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u000bJ\r\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\r\u0010 \u001a\u00020\u001b\u00a2\u0006\u0004\u0008 \u0010\u001dJ\r\u0010!\u001a\u00020\u0007\u00a2\u0006\u0004\u0008!\u0010\tJ\r\u0010\"\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\"\u0010\u000bJ\r\u0010#\u001a\u00020\u0003\u00a2\u0006\u0004\u0008#\u0010\u000bJ\r\u0010$\u001a\u00020\u0003\u00a2\u0006\u0004\u0008$\u0010\u000bJ\r\u0010%\u001a\u00020\u0003\u00a2\u0006\u0004\u0008%\u0010\u000bJ\r\u0010&\u001a\u00020\u0007\u00a2\u0006\u0004\u0008&\u0010\tJ\r\u0010\'\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\'\u0010\u000bJ\r\u0010(\u001a\u00020\u0007\u00a2\u0006\u0004\u0008(\u0010\tJ\r\u0010)\u001a\u00020\u0003\u00a2\u0006\u0004\u0008)\u0010\u000bJ\r\u0010*\u001a\u00020\u0003\u00a2\u0006\u0004\u0008*\u0010\u000bJ\r\u0010+\u001a\u00020\u0003\u00a2\u0006\u0004\u0008+\u0010\u000bJ\r\u0010,\u001a\u00020\u0003\u00a2\u0006\u0004\u0008,\u0010\u000bJ\r\u0010-\u001a\u00020\u0003\u00a2\u0006\u0004\u0008-\u0010\u000bJ\r\u0010.\u001a\u00020\u0003\u00a2\u0006\u0004\u0008.\u0010\u000bJ\r\u0010/\u001a\u00020\u0003\u00a2\u0006\u0004\u0008/\u0010\u000bJ)\u00104\u001a\u0002022\u0018\u00103\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020200H\u0002\u00a2\u0006\u0004\u00084\u00105J\u001f\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002H\u0002\u00a2\u0006\u0004\u00086\u0010\u0018J%\u00109\u001a\u0004\u0018\u00010\u00012\u0012\u00108\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u000307\"\u00020\u0003H\u0002\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010<\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008<\u0010=J\u0019\u0010?\u001a\u00020\u00072\u0008\u0010>\u001a\u0004\u0018\u00010\u0001H\u0002\u00a2\u0006\u0004\u0008?\u0010@J\u0019\u0010A\u001a\u00020\u001b2\u0008\u0010>\u001a\u0004\u0018\u00010\u0001H\u0002\u00a2\u0006\u0004\u0008A\u0010BR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010C\u00a8\u0006D"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;",
        "",
        "",
        "",
        "_dictionary",
        "<init>",
        "(Ljava/util/Map;)V",
        "",
        "artistIdentifier",
        "()J",
        "artistName",
        "()Ljava/lang/String;",
        "flavor",
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;",
        "assetForFlavor",
        "(Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;",
        "",
        "assets",
        "()Ljava/util/List;",
        "cloudIdentifier",
        "collectionIdentifier",
        "collectionName",
        "copyright",
        "dictionary",
        "()Ljava/util/Map;",
        "genreIdentifier",
        "genreName",
        "",
        "isAutomaticDownload",
        "()Z",
        "isExplicitContent",
        "isRedownload",
        "isRental",
        "itemIdentifier",
        "kind",
        "longDescription",
        "longSeasonDescription",
        "networkName",
        "preOrderIdentifier",
        "redownloadActionParameters",
        "seasonNumber",
        "seriesName",
        "shortDescription",
        "sortArtistName",
        "sortCollectionName",
        "sortTitle",
        "transactionIdentifier",
        "title",
        "Lkotlin/Function2;",
        "",
        "",
        "block",
        "enumerateAssets",
        "(Loi/p;)V",
        "firstAssetDictionary",
        "",
        "keys",
        "firstValueForKeys",
        "([Ljava/lang/String;)Ljava/lang/Object;",
        "key",
        "stringValueForKey",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "value",
        "longValueForAny",
        "(Ljava/lang/Object;)J",
        "boolValueForAny",
        "(Ljava/lang/Object;)Z",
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
.field private final _dictionary:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/Map;)V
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
    const-string v0, "_dictionary"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;Lkotlin/jvm/internal/F;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;[Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->assetForFlavor$lambda$0(Ljava/lang/String;Lkotlin/jvm/internal/F;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;[Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final assetForFlavor$lambda$0(Ljava/lang/String;Lkotlin/jvm/internal/F;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;[Z)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "asset"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "stop"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    iput-object p2, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    const/4 p1, 0x1

    .line 25
    aput-boolean p1, p3, p0

    .line 26
    .line 27
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method

.method private static final assets$lambda$1(Ljava/util/List;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;[Z)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "asset"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<unused var>"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

.method public static synthetic b(Ljava/util/ArrayList;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;[Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->assets$lambda$1(Ljava/util/List;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;[Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final boolValueForAny(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of p0, p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    instance-of p0, p1, Ljava/lang/Number;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-eqz p0, :cond_2

    .line 17
    .line 18
    check-cast p1, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    return v1

    .line 27
    :cond_1
    return v0

    .line 28
    :cond_2
    instance-of p0, p1, Ljava/lang/String;

    .line 29
    .line 30
    if-eqz p0, :cond_5

    .line 31
    .line 32
    move-object p0, p1

    .line 33
    check-cast p0, Ljava/lang/String;

    .line 34
    .line 35
    const-string v2, "true"

    .line 36
    .line 37
    invoke-static {p0, v2, v1}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-nez p0, :cond_4

    .line 42
    .line 43
    const-string p0, "1"

    .line 44
    .line 45
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_3

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    return v0

    .line 53
    :cond_4
    :goto_0
    return v1

    .line 54
    :cond_5
    return v0
.end method

.method private final enumerateAssets(Loi/p;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;",
            "-[Z",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "assets"

    .line 4
    .line 5
    filled-new-array {v2}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    instance-of v3, v2, Ljava/util/List;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    check-cast v2, Ljava/util/List;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v2, v4

    .line 22
    :goto_0
    if-eqz v2, :cond_3

    .line 23
    .line 24
    new-array v3, v0, [Z

    .line 25
    .line 26
    aput-boolean v1, v3, v1

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_4

    .line 37
    .line 38
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    aget-boolean v6, v3, v1

    .line 43
    .line 44
    if-nez v6, :cond_4

    .line 45
    .line 46
    instance-of v6, v5, Ljava/util/Map;

    .line 47
    .line 48
    if-eqz v6, :cond_1

    .line 49
    .line 50
    if-eqz v5, :cond_2

    .line 51
    .line 52
    check-cast v5, Ljava/util/Map;

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    move-object v5, v4

    .line 56
    :goto_2
    if-eqz v5, :cond_1

    .line 57
    .line 58
    new-instance v6, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 59
    .line 60
    invoke-direct {v6, v5}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;-><init>(Ljava/util/Map;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p1, v6, v3}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    new-array v2, v0, [Z

    .line 68
    .line 69
    aput-boolean v1, v2, v1

    .line 70
    .line 71
    new-instance v3, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 72
    .line 73
    iget-object v5, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 74
    .line 75
    invoke-direct {v3, v5}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;-><init>(Ljava/util/Map;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {p1, v3, v2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    :cond_4
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 82
    .line 83
    const-string v3, "hls-playlist-url"

    .line 84
    .line 85
    invoke-interface {v2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_d

    .line 90
    .line 91
    new-array v0, v0, [Z

    .line 92
    .line 93
    aput-boolean v1, v0, v1

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->itemIdentifier()J

    .line 96
    .line 97
    .line 98
    move-result-wide v6

    .line 99
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 100
    .line 101
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    instance-of v2, v1, Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v2, :cond_5

    .line 108
    .line 109
    check-cast v1, Ljava/lang/String;

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_5
    move-object v1, v4

    .line 113
    :goto_3
    const-string v2, ""

    .line 114
    .line 115
    if-nez v1, :cond_6

    .line 116
    .line 117
    move-object v8, v2

    .line 118
    goto :goto_4

    .line 119
    :cond_6
    move-object v8, v1

    .line 120
    :goto_4
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 121
    .line 122
    const-string v3, "hls-key-cert-url"

    .line 123
    .line 124
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    instance-of v3, v1, Ljava/lang/String;

    .line 129
    .line 130
    if-eqz v3, :cond_7

    .line 131
    .line 132
    check-cast v1, Ljava/lang/String;

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_7
    move-object v1, v4

    .line 136
    :goto_5
    if-nez v1, :cond_8

    .line 137
    .line 138
    move-object v10, v2

    .line 139
    goto :goto_6

    .line 140
    :cond_8
    move-object v10, v1

    .line 141
    :goto_6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 142
    .line 143
    const-string v3, "hls-key-server-url"

    .line 144
    .line 145
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    instance-of v3, v1, Ljava/lang/String;

    .line 150
    .line 151
    if-eqz v3, :cond_9

    .line 152
    .line 153
    check-cast v1, Ljava/lang/String;

    .line 154
    .line 155
    goto :goto_7

    .line 156
    :cond_9
    move-object v1, v4

    .line 157
    :goto_7
    if-nez v1, :cond_a

    .line 158
    .line 159
    move-object v9, v2

    .line 160
    goto :goto_8

    .line 161
    :cond_a
    move-object v9, v1

    .line 162
    :goto_8
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 163
    .line 164
    const-string v1, "key-server-protocol-type"

    .line 165
    .line 166
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    instance-of v1, p0, Ljava/lang/String;

    .line 171
    .line 172
    if-eqz v1, :cond_b

    .line 173
    .line 174
    move-object v4, p0

    .line 175
    check-cast v4, Ljava/lang/String;

    .line 176
    .line 177
    :cond_b
    if-nez v4, :cond_c

    .line 178
    .line 179
    move-object v11, v2

    .line 180
    goto :goto_9

    .line 181
    :cond_c
    move-object v11, v4

    .line 182
    :goto_9
    new-instance v5, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 183
    .line 184
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-interface {p1, v5, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    :cond_d
    return-void
.end method

.method private final firstAssetDictionary()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 2
    .line 3
    const-string v0, "assets"

    .line 4
    .line 5
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    instance-of v0, p0, Ljava/util/List;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p0, Ljava/util/List;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object p0, v1

    .line 18
    :goto_0
    if-eqz p0, :cond_4

    .line 19
    .line 20
    move-object v0, p0

    .line 21
    check-cast v0, Ljava/util/Collection;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_4

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    instance-of v0, p0, Ljava/util/Map;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    check-cast p0, Ljava/util/Map;

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move-object p0, v1

    .line 42
    :goto_1
    if-eqz p0, :cond_4

    .line 43
    .line 44
    const-string v0, "metadata"

    .line 45
    .line 46
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    instance-of v2, v0, Ljava/util/Map;

    .line 51
    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    move-object v1, v0

    .line 55
    check-cast v1, Ljava/util/Map;

    .line 56
    .line 57
    :cond_2
    if-eqz v1, :cond_3

    .line 58
    .line 59
    return-object v1

    .line 60
    :cond_3
    return-object p0

    .line 61
    :cond_4
    return-object v1
.end method

.method private final varargs firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstAssetDictionary()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 6
    .line 7
    const-string v2, "metadata"

    .line 8
    .line 9
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v1, Ljava/util/Map;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    check-cast v1, Ljava/util/Map;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v3

    .line 22
    :goto_0
    array-length v2, p1

    .line 23
    const/4 v4, 0x0

    .line 24
    :goto_1
    if-ge v4, v2, :cond_4

    .line 25
    .line 26
    aget-object v5, p1, v4

    .line 27
    .line 28
    iget-object v6, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 29
    .line 30
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    if-eqz v6, :cond_1

    .line 35
    .line 36
    return-object v6

    .line 37
    :cond_1
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    return-object v6

    .line 46
    :cond_2
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    if-eqz v5, :cond_3

    .line 53
    .line 54
    return-object v5

    .line 55
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_4
    return-object v3
.end method

.method private final longValueForAny(Ljava/lang/Object;)J
    .locals 2

    .line 1
    instance-of p0, p1, Ljava/lang/Long;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0

    .line 12
    :cond_0
    instance-of p0, p1, Ljava/lang/Integer;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    check-cast p1, Ljava/lang/Number;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    int-to-long p0, p0

    .line 23
    return-wide p0

    .line 24
    :cond_1
    instance-of p0, p1, Ljava/lang/String;

    .line 25
    .line 26
    const-wide/16 v0, 0x0

    .line 27
    .line 28
    if-eqz p0, :cond_3

    .line 29
    .line 30
    check-cast p1, Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {p1}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 39
    .line 40
    .line 41
    move-result-wide p0

    .line 42
    return-wide p0

    .line 43
    :cond_2
    return-wide v0

    .line 44
    :cond_3
    instance-of p0, p1, Ljava/lang/Number;

    .line 45
    .line 46
    if-eqz p0, :cond_4

    .line 47
    .line 48
    check-cast p1, Ljava/lang/Number;

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide p0

    .line 54
    return-wide p0

    .line 55
    :cond_4
    return-wide v0
.end method

.method private final stringValueForKey(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Ljava/lang/String;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 20
    .line 21
    const-string v1, "metadata"

    .line 22
    .line 23
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    instance-of v1, v0, Ljava/util/Map;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    check-cast v0, Ljava/util/Map;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    move-object v0, v2

    .line 35
    :goto_1
    if-eqz v0, :cond_4

    .line 36
    .line 37
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    instance-of v1, v0, Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    check-cast v0, Ljava/lang/String;

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move-object v0, v2

    .line 49
    :goto_2
    if-eqz v0, :cond_4

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstAssetDictionary()Ljava/util/Map;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-eqz p0, :cond_6

    .line 57
    .line 58
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    instance-of p1, p0, Ljava/lang/String;

    .line 63
    .line 64
    if-eqz p1, :cond_5

    .line 65
    .line 66
    move-object v2, p0

    .line 67
    check-cast v2, Ljava/lang/String;

    .line 68
    .line 69
    :cond_5
    if-eqz v2, :cond_6

    .line 70
    .line 71
    return-object v2

    .line 72
    :cond_6
    const-string p0, ""

    .line 73
    .line 74
    return-object p0
.end method


# virtual methods
.method public final artistIdentifier()J
    .locals 2

    .line 1
    const-string v0, "artistId"

    .line 2
    .line 3
    const-string v1, "artist-id"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->longValueForAny(Ljava/lang/Object;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    return-wide v0
.end method

.method public final artistName()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "artistName"

    .line 2
    .line 3
    const-string v1, "artist-name"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    instance-of v0, p0, Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p0, Ljava/lang/String;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    :goto_0
    if-nez p0, :cond_1

    .line 22
    .line 23
    const-string p0, ""

    .line 24
    .line 25
    :cond_1
    return-object p0
.end method

.method public final assetForFlavor(Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;
    .locals 2

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/f;

    .line 12
    .line 13
    invoke-direct {v1, p1, v0}, Lcom/apple/android/music/playback/player/mediasource/f;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/F;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->enumerateAssets(Loi/p;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 22
    .line 23
    return-object p0
.end method

.method public final assets()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LV/j;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-direct {v1, v0, v2}, LV/j;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->enumerateAssets(Loi/p;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final cloudIdentifier()J
    .locals 2

    .line 1
    const-string v0, "cloud-id"

    .line 2
    .line 3
    const-string v1, "sagaId"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->longValueForAny(Ljava/lang/Object;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    return-wide v0
.end method

.method public final collectionIdentifier()J
    .locals 2

    .line 1
    const-string v0, "playlistId"

    .line 2
    .line 3
    const-string v1, "collection-id"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->longValueForAny(Ljava/lang/Object;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    return-wide v0
.end method

.method public final collectionName()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "playlistName"

    .line 2
    .line 3
    const-string v1, "collection-name"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    instance-of v0, p0, Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p0, Ljava/lang/String;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    :goto_0
    if-nez p0, :cond_1

    .line 22
    .line 23
    const-string p0, ""

    .line 24
    .line 25
    :cond_1
    return-object p0
.end method

.method public final copyright()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "copyright"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->stringValueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final dictionary()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->_dictionary:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final genreIdentifier()J
    .locals 2

    .line 1
    const-string v0, "genreId"

    .line 2
    .line 3
    const-string v1, "genre-id"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->longValueForAny(Ljava/lang/Object;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    return-wide v0
.end method

.method public final genreName()Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "genreName"

    .line 2
    .line 3
    const-string v1, "genre-name"

    .line 4
    .line 5
    const-string v2, "genre"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    instance-of v0, p0, Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    check-cast p0, Ljava/lang/String;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    :goto_0
    if-nez p0, :cond_1

    .line 24
    .line 25
    const-string p0, ""

    .line 26
    .line 27
    :cond_1
    return-object p0
.end method

.method public final isAutomaticDownload()Z
    .locals 1

    .line 1
    const-string v0, "is-auto-download"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->boolValueForAny(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final isExplicitContent()Z
    .locals 1

    .line 1
    const-string v0, "explicit"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->boolValueForAny(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final isRedownload()Z
    .locals 1

    .line 1
    const-string v0, "is-redownload"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->boolValueForAny(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final isRental()Z
    .locals 1

    .line 1
    const-string v0, "isRental"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->boolValueForAny(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final itemIdentifier()J
    .locals 3

    .line 1
    const-string v0, "item-id"

    .line 2
    .line 3
    const-string v1, "songId"

    .line 4
    .line 5
    const-string v2, "itemId"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->longValueForAny(Ljava/lang/Object;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    return-wide v0
.end method

.method public final kind()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "kind"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->stringValueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final longDescription()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "longDescription"

    .line 2
    .line 3
    const-string v1, "long-description"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    instance-of v0, p0, Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p0, Ljava/lang/String;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    :goto_0
    if-nez p0, :cond_1

    .line 22
    .line 23
    const-string p0, ""

    .line 24
    .line 25
    :cond_1
    return-object p0
.end method

.method public final longSeasonDescription()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "longSeasonDescription"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->stringValueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final networkName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "network-name"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->stringValueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final preOrderIdentifier()J
    .locals 2

    .line 1
    const-string v0, "preorder-id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->longValueForAny(Ljava/lang/Object;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public final redownloadActionParameters()Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "action-params"

    .line 2
    .line 3
    const-string v1, "redownload-params"

    .line 4
    .line 5
    const-string v2, "buy-params-256"

    .line 6
    .line 7
    const-string v3, "buyParams"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    instance-of v0, p0, Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    check-cast p0, Ljava/lang/String;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    :goto_0
    if-nez p0, :cond_1

    .line 26
    .line 27
    const-string p0, ""

    .line 28
    .line 29
    :cond_1
    return-object p0
.end method

.method public final seasonNumber()J
    .locals 2

    .line 1
    const-string v0, "season-number"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->longValueForAny(Ljava/lang/Object;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public final seriesName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "show-name"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->stringValueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final shortDescription()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "description"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->stringValueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final sortArtistName()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "sort-artist"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->stringValueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->artistName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    return-object v0
.end method

.method public final sortCollectionName()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "sort-album"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->stringValueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->collectionName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    return-object v0
.end method

.method public final sortTitle()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "sort-title"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->stringValueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->title()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    return-object v0
.end method

.method public final title()Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    const-string v1, "itemName"

    .line 4
    .line 5
    const-string v2, "unmodified-title"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->firstValueForKeys([Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    instance-of v0, p0, Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    check-cast p0, Ljava/lang/String;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    :goto_0
    if-nez p0, :cond_1

    .line 24
    .line 25
    const-string p0, ""

    .line 26
    .line 27
    :cond_1
    return-object p0
.end method

.method public final transactionIdentifier()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "download-id"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->stringValueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
