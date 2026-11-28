.class public final Lcom/apple/android/music/storeapi/modelprivate/BagFactory$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/modelprivate/BagFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/modelprivate/BagFactory$Companion;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "fromResponse",
        "Lcom/apple/android/music/storeapi/model/Bag;",
        "response",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "requestHeaders",
        "Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "extractHeadersToWatchFromVaryHeaders",
        "responseHeaders",
        "StoreApi_musicRelease"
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
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/modelprivate/BagFactory$Companion;-><init>()V

    return-void
.end method

.method private final extractHeadersToWatchFromVaryHeaders(Lcom/apple/android/music/storeapi/modelprivate/Headers;Lcom/apple/android/music/storeapi/modelprivate/Headers;)Lcom/apple/android/music/storeapi/modelprivate/Headers;
    .locals 3

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "vary"

    .line 7
    .line 8
    invoke-virtual {p2, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->headersWithKey(Ljava/lang/String;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Ljava/lang/Iterable;

    .line 13
    .line 14
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lkotlin/Pair;

    .line 29
    .line 30
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {}, Lcom/apple/android/music/storeapi/modelprivate/BagFactory;->access$getTAG$cp()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    instance-of v1, v0, Ljava/lang/String;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    check-cast v0, Ljava/lang/String;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move-object v0, v2

    .line 49
    :goto_0
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-static {v0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    const-string v1, ","

    .line 62
    .line 63
    filled-new-array {v1}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const/4 v2, 0x6

    .line 68
    invoke-static {v0, v1, v2}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    :cond_2
    if-eqz v2, :cond_0

    .line 73
    .line 74
    check-cast v2, Ljava/lang/Iterable;

    .line 75
    .line 76
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_0

    .line 85
    .line 86
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    check-cast v1, Ljava/lang/String;

    .line 91
    .line 92
    invoke-static {}, Lcom/apple/android/music/storeapi/modelprivate/BagFactory;->access$getTAG$cp()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-static {v1}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {p1, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->headersWithKey(Ljava/lang/String;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-static {}, Lcom/apple/android/music/storeapi/modelprivate/BagFactory;->access$getTAG$cp()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-object v2, v1

    .line 111
    check-cast v2, Ljava/util/Collection;

    .line 112
    .line 113
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->putAll(Ljava/util/List;)V

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_3
    invoke-static {}, Lcom/apple/android/music/storeapi/modelprivate/BagFactory;->access$getTAG$cp()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->count()I

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    return-object p0
.end method


# virtual methods
.method public final fromResponse(Lcom/apple/android/music/storeapi/modelprivate/Response;Lcom/apple/android/music/storeapi/modelprivate/Headers;)Lcom/apple/android/music/storeapi/model/Bag;
    .locals 8

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "requestHeaders"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/storeapi/model/Bag;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/Bag;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v1, Lcom/apple/android/music/storeapi/model/Bag$Source;->Network:Lcom/apple/android/music/storeapi/model/Bag$Source;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/Bag;->setSource(Lcom/apple/android/music/storeapi/model/Bag$Source;)V

    .line 23
    .line 24
    .line 25
    const-string v1, "X-Dsid"

    .line 26
    .line 27
    invoke-virtual {p2, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    const-wide/16 v1, 0x0

    .line 31
    .line 32
    const-string v3, "X-Set-Apple-Store-Front"

    .line 33
    .line 34
    invoke-virtual {p2, v3}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const-string v4, "X-Apple-Store-Front"

    .line 39
    .line 40
    invoke-virtual {p2, v4}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    const-string v6, "x-apple-max-age"

    .line 49
    .line 50
    invoke-virtual {v5, v6}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    const-string v6, ""

    .line 55
    .line 56
    if-eqz v5, :cond_0

    .line 57
    .line 58
    const-string v7, "["

    .line 59
    .line 60
    invoke-static {v5, v7, v6}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    const-string v7, "]"

    .line 65
    .line 66
    invoke-static {v5, v7, v6}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    const/4 v5, 0x0

    .line 76
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/storeapi/modelprivate/BagFactory$Companion;->extractHeadersToWatchFromVaryHeaders(Lcom/apple/android/music/storeapi/modelprivate/Headers;Lcom/apple/android/music/storeapi/modelprivate/Headers;)Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/apple/android/music/storeapi/modelprivate/BagFactory;->access$getTAG$cp()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Bag;->setAccountIdentifier(J)V

    .line 91
    .line 92
    .line 93
    if-nez v3, :cond_2

    .line 94
    .line 95
    if-nez v4, :cond_1

    .line 96
    .line 97
    move-object v3, v6

    .line 98
    goto :goto_1

    .line 99
    :cond_1
    move-object v3, v4

    .line 100
    :cond_2
    :goto_1
    invoke-virtual {v0, v3}, Lcom/apple/android/music/storeapi/model/Bag;->setStoreFrontIdentifier(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Bag;->getVaryHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->putAll(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V

    .line 108
    .line 109
    .line 110
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 111
    .line 112
    .line 113
    move-result-wide p0

    .line 114
    mul-int/lit16 v5, v5, 0x3e8

    .line 115
    .line 116
    int-to-long v1, v5

    .line 117
    add-long/2addr p0, v1

    .line 118
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/storeapi/model/Bag;->setMaxAge(J)V

    .line 119
    .line 120
    .line 121
    return-object v0
.end method
