.class public final Lwb/b$a;
.super Lxb/d$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwb/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/List;
    .locals 6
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
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "X-Apple-AMD-Action"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "X-Apple-MD-Action"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    move-object v2, v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v2, v0

    .line 28
    :goto_0
    const/4 v3, 0x0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    const-string v5, "X-Apple-AMD-Data"

    .line 36
    .line 37
    invoke-virtual {v4, v5}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    if-nez v4, :cond_3

    .line 42
    .line 43
    :cond_1
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string v1, "X-Apple-MD-Data"

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    move-object v4, v3

    .line 57
    :cond_3
    :goto_1
    if-eqz v4, :cond_4

    .line 58
    .line 59
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 60
    .line 61
    invoke-virtual {v4, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    const-string p1, "getBytes(...)"

    .line 66
    .line 67
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_4
    invoke-static {v3}, Lcom/apple/android/music/storeapi/bplist/e;->a([B)[B

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-lez v0, :cond_5

    .line 81
    .line 82
    sget-object v0, Lwb/f;->V1_5_Allways:Lwb/f;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    sget-object v0, Lwb/f;->V1:Lwb/f;

    .line 86
    .line 87
    :goto_2
    if-eqz p1, :cond_6

    .line 88
    .line 89
    if-eqz v2, :cond_6

    .line 90
    .line 91
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    new-instance v1, Lwb/b;

    .line 95
    .line 96
    invoke-direct {v1, v2, p1, v0}, Lwb/b;-><init>(Ljava/lang/String;[BLwb/f;)V

    .line 97
    .line 98
    .line 99
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :cond_6
    if-eqz v2, :cond_7

    .line 105
    .line 106
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    new-instance p1, Lwb/b;

    .line 110
    .line 111
    const/4 v1, 0x0

    .line 112
    new-array v1, v1, [B

    .line 113
    .line 114
    invoke-direct {p1, v2, v1, v0}, Lwb/b;-><init>(Ljava/lang/String;[BLwb/f;)V

    .line 115
    .line 116
    .line 117
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 121
    :catch_0
    :cond_7
    return-object p0
.end method
