.class public final Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0016\u0010\u0008\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005J9\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0012\u0010\u0011\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00050\u0012\"\u00020\u0005H\u0002\u00a2\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u00020\u00152\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "fromProtocolDictionary",
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;",
        "protocolDictionary",
        "",
        "fromError",
        "error",
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;",
        "fromPermissionRequest",
        "permissionRequestIdentifier",
        "firstValueForKeys",
        "dictionary",
        "keys",
        "",
        "(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/Object;",
        "longValueForAny",
        "",
        "value",
        "boolValueForAny",
        "",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;-><init>()V

    return-void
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

.method private final varargs firstValueForKeys(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;[",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    array-length p0, p2

    .line 2
    const/4 v0, 0x0

    .line 3
    :goto_0
    if-ge v0, p0, :cond_1

    .line 4
    .line 5
    aget-object v1, p2, v0

    .line 6
    .line 7
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return-object p0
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


# virtual methods
.method public final fromError(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;
    .locals 1

    .line 1
    const-string p0, "error"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;-><init>(Lkotlin/jvm/internal/g;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_error$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_cancelsPurchaseBatch$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getCode()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getDescription()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getExtErrorCode()J

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    return-object p0
.end method

.method public final fromPermissionRequest(Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;
    .locals 2

    .line 1
    const-string p0, "permissionRequestIdentifier"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;-><init>(Lkotlin/jvm/internal/g;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-static {p0, v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_didRequestPermission$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Z)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_error$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_permissionRequestIdentifier$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_cancelsPurchaseBatch$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Z)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method

.method public final fromProtocolDictionary(Ljava/util/Map;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    if-eqz p1, :cond_8

    .line 10
    .line 11
    const-string v4, "metrics"

    .line 12
    .line 13
    invoke-interface {p1, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    if-eqz v5, :cond_1

    .line 18
    .line 19
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    instance-of v5, v4, Ljava/util/Map;

    .line 24
    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    check-cast v4, Ljava/util/Map;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object v4, v1

    .line 31
    :goto_0
    invoke-static {v0, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_metrics$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Ljava/util/Map;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    const-string v4, "cancel-purchase-batch"

    .line 35
    .line 36
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;->boolValueForAny(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    invoke-static {v0, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_cancelsPurchaseBatch$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Z)V

    .line 45
    .line 46
    .line 47
    const-string v4, "trigger-download"

    .line 48
    .line 49
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;->boolValueForAny(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    invoke-static {v0, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_isPartial$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Z)V

    .line 58
    .line 59
    .line 60
    const-string v4, "invalidate-url-bags"

    .line 61
    .line 62
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;->boolValueForAny(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    invoke-static {v0, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_invalidateURLBags$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Z)V

    .line 71
    .line 72
    .line 73
    const-string v4, "failureType"

    .line 74
    .line 75
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;->longValueForAny(Ljava/lang/Object;)J

    .line 80
    .line 81
    .line 82
    move-result-wide v4

    .line 83
    invoke-static {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$get_cancelsPurchaseBatch$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;)Z

    .line 84
    .line 85
    .line 86
    cmp-long v2, v4, v2

    .line 87
    .line 88
    if-nez v2, :cond_2

    .line 89
    .line 90
    invoke-static {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$get_cancelsPurchaseBatch$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_3

    .line 95
    .line 96
    :cond_2
    new-instance v2, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 97
    .line 98
    sget-object v3, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;->ITUNES_STORE_ERROR:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 99
    .line 100
    const-string v6, "iTunesStoreError"

    .line 101
    .line 102
    invoke-direct {v2, v3, v6, v4, v5}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;-><init>(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)V

    .line 103
    .line 104
    .line 105
    invoke-static {v0, v2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_error$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;)V

    .line 106
    .line 107
    .line 108
    :cond_3
    const-string v2, "items"

    .line 109
    .line 110
    const-string v3, "songList"

    .line 111
    .line 112
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;->firstValueForKeys(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    instance-of p1, p0, Ljava/util/List;

    .line 121
    .line 122
    if-eqz p1, :cond_4

    .line 123
    .line 124
    check-cast p0, Ljava/util/List;

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_4
    move-object p0, v1

    .line 128
    :goto_1
    if-eqz p0, :cond_7

    .line 129
    .line 130
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_7

    .line 139
    .line 140
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    instance-of v2, p1, Ljava/util/Map;

    .line 145
    .line 146
    if-eqz v2, :cond_5

    .line 147
    .line 148
    if-eqz p1, :cond_6

    .line 149
    .line 150
    check-cast p1, Ljava/util/Map;

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_6
    move-object p1, v1

    .line 154
    :goto_3
    if-eqz p1, :cond_5

    .line 155
    .line 156
    new-instance v2, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;

    .line 157
    .line 158
    invoke-direct {v2, p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;-><init>(Ljava/util/Map;)V

    .line 159
    .line 160
    .line 161
    invoke-static {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$get_items$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;)Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_7
    return-object v0

    .line 170
    :cond_8
    new-instance p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 171
    .line 172
    sget-object p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;->UNKNOWN:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 173
    .line 174
    const-string v1, "Unknown error"

    .line 175
    .line 176
    invoke-direct {p0, p1, v1, v2, v3}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;-><init>(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)V

    .line 177
    .line 178
    .line 179
    invoke-static {v0, p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->access$set_error$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;)V

    .line 180
    .line 181
    .line 182
    return-object v0
.end method
