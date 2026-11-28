.class public final Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEventKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001a7\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "",
        "type",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "overlay",
        "Lkotlin/Function1;",
        "Lgk/z;",
        "",
        "builderAction",
        "buildPayload",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final synthetic access$buildPayload(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEventKt;->buildPayload(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final buildPayload(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Loi/l<",
            "-",
            "Lgk/z;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;"
        }
    .end annotation

    .line 1
    new-instance v0, Lgk/z;

    .line 2
    .line 3
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    sget-object p2, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->INSTANCE:Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getType()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {v0, p2, p0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    new-instance p2, Lgk/y;

    .line 25
    .line 26
    sget-object v0, Lgk/c;->d:Lgk/c$a;

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-static {p1, v2, v1, v2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p1}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1}, Lgk/m;->k(Lgk/l;)Lgk/y;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p0, p1}, Lbi/H;->v(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-direct {p2, p0}, Lgk/y;-><init>(Ljava/util/Map;)V

    .line 47
    .line 48
    .line 49
    move-object p0, p2

    .line 50
    :cond_0
    sget-object p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap$Companion;

    .line 51
    .line 52
    invoke-virtual {p0}, Lgk/y;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 65
    .line 66
    return-object p0
.end method

.method public static synthetic buildPayload$default(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEventKt;->buildPayload(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
