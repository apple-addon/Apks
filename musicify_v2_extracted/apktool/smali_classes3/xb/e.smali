.class public final Lxb/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBodyStream()Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/storeapi/modelprivate/Response;->Companion:Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;->getEmptyStream()Ljava/io/ByteArrayInputStream;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    array-length v0, v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->contentType()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const-string v1, "xml"

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-static {v0, v1, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    const-string v1, "json"

    .line 40
    .line 41
    invoke-static {v0, v1, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_0

    .line 46
    .line 47
    const-string v1, "plist"

    .line 48
    .line 49
    invoke-static {v0, v1, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBodyStream()Ljava/io/InputStream;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, LF3/m;->G(Ljava/io/InputStream;)[B

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->setBody([B)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-direct {v0, v1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->setBodyStream(Ljava/io/InputStream;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-direct {v0, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 85
    .line 86
    .line 87
    :try_start_0
    invoke-static {v0}, LPb/e;->e(Ljava/io/InputStream;)Ljava/util/Map;

    .line 88
    .line 89
    .line 90
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    return-object p0

    .line 92
    :catch_0
    sget-object p0, Lxb/h;->a:Ljava/util/List;

    .line 93
    .line 94
    sget-object p0, Lxb/h;->a:Ljava/util/List;

    .line 95
    .line 96
    const/4 p0, 0x0

    .line 97
    return-object p0
.end method
