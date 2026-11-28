.class public final Lcom/apple/android/music/X0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/c;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/apple/android/music/X0;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/X0;->a:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public static final b(Lcom/apple/android/music/X0;Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const-string v0, "Content-Length"

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const/high16 v0, 0x10000

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-static {p0}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-lez v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object p0, v1

    .line 33
    :goto_0
    if-eqz p0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move p0, v0

    .line 41
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsInputStream()Ljava/io/InputStream;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    :try_start_0
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->create(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 46
    .line 47
    .line 48
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 49
    :try_start_1
    new-array v2, v0, [B

    .line 50
    .line 51
    :goto_2
    const/4 v3, 0x0

    .line 52
    invoke-virtual {p1, v2, v3, v0}, Ljava/io/InputStream;->read([BII)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-ltz v3, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v4, v2, v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->appendBytes([BI)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    goto :goto_3

    .line 68
    :cond_2
    invoke-static {p1, v1}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    const-string p1, "use(...)"

    .line 72
    .line 73
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-object p0

    .line 77
    :goto_3
    :try_start_2
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 78
    .line 79
    .line 80
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 81
    :catchall_1
    move-exception p0

    .line 82
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 83
    :catchall_2
    move-exception v0

    .line 84
    invoke-static {p1, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    throw v0
.end method

.method public static final c(Lcom/apple/android/music/X0;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Method;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 5
    .line 6
    const-string v0, "ROOT"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string p1, "toLowerCase(...)"

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string p1, "get"

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_0
    const-string p1, "post"

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 43
    .line 44
    const-string p1, "Not Implemented yet"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;IZ)Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;
    .locals 12

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "url"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "urlFromBagKey"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->getLength()J

    .line 23
    .line 24
    .line 25
    :cond_0
    new-instance v1, Lcom/apple/android/music/X0$a;

    .line 26
    .line 27
    const/4 v11, 0x0

    .line 28
    move-object v3, p0

    .line 29
    move-object v7, p1

    .line 30
    move-object v10, p2

    .line 31
    move-object v9, p3

    .line 32
    move-object/from16 v2, p4

    .line 33
    .line 34
    move-object/from16 v4, p5

    .line 35
    .line 36
    move-object/from16 v5, p6

    .line 37
    .line 38
    move/from16 v8, p7

    .line 39
    .line 40
    move/from16 v6, p8

    .line 41
    .line 42
    invoke-direct/range {v1 .. v11}, Lcom/apple/android/music/X0$a;-><init>(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;Lcom/apple/android/music/X0;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;ZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lei/f;->a:Lei/f;

    .line 46
    .line 47
    invoke-static {p0, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;

    .line 52
    .line 53
    return-object p0
.end method
