.class public final Lwb/i$a;
.super Lxb/d$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwb/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ")",
            "Ljava/util/List<",
            "Lxb/d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lxb/e;->a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const-string v0, "DelayedGoto"

    .line 9
    .line 10
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p0, p1

    .line 16
    :goto_0
    instance-of v0, p0, Ljava/util/Map;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    check-cast p0, Ljava/util/Map;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object p0, p1

    .line 24
    :goto_1
    if-eqz p0, :cond_2

    .line 25
    .line 26
    const-string v0, "body"

    .line 27
    .line 28
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move-object v0, p1

    .line 34
    :goto_2
    instance-of v1, v0, Ljava/util/Map;

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    check-cast v0, Ljava/util/Map;

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    move-object v0, p1

    .line 42
    :goto_3
    if-eqz p0, :cond_4

    .line 43
    .line 44
    const-string v1, "delay"

    .line 45
    .line 46
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    goto :goto_4

    .line 51
    :cond_4
    move-object v1, p1

    .line 52
    :goto_4
    instance-of v2, v1, Ljava/lang/Double;

    .line 53
    .line 54
    if-eqz v2, :cond_5

    .line 55
    .line 56
    check-cast v1, Ljava/lang/Double;

    .line 57
    .line 58
    goto :goto_5

    .line 59
    :cond_5
    move-object v1, p1

    .line 60
    :goto_5
    if-eqz p0, :cond_6

    .line 61
    .line 62
    const-string v2, "apnsToken"

    .line 63
    .line 64
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    goto :goto_6

    .line 69
    :cond_6
    move-object v2, p1

    .line 70
    :goto_6
    instance-of v3, v2, Ljava/lang/String;

    .line 71
    .line 72
    if-eqz v3, :cond_7

    .line 73
    .line 74
    check-cast v2, Ljava/lang/String;

    .line 75
    .line 76
    goto :goto_7

    .line 77
    :cond_7
    move-object v2, p1

    .line 78
    :goto_7
    if-eqz p0, :cond_8

    .line 79
    .line 80
    const-string p1, "url"

    .line 81
    .line 82
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    :cond_8
    instance-of p1, p1, Ljava/lang/String;

    .line 87
    .line 88
    if-eqz p0, :cond_9

    .line 89
    .line 90
    new-instance p0, Lwb/i;

    .line 91
    .line 92
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Lwb/i;->a:Ljava/util/Map;

    .line 96
    .line 97
    iput-object v1, p0, Lwb/i;->b:Ljava/lang/Double;

    .line 98
    .line 99
    iput-object v2, p0, Lwb/i;->c:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    return-object p0

    .line 106
    :cond_9
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 107
    .line 108
    return-object p0
.end method
