.class public final Le7/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;


# virtual methods
.method public final getAppIntegrityToken(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider$AppIntegrityData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Le7/i$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Le7/i$a;

    .line 7
    .line 8
    iget v1, v0, Le7/i$a;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Le7/i$a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Le7/i$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Le7/i$a;-><init>(Le7/i;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Le7/i$a;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Le7/i$a;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, Lcom/apple/android/music/utils/c;

    .line 52
    .line 53
    invoke-direct {p0}, Lcom/apple/android/music/utils/c;-><init>()V

    .line 54
    .line 55
    .line 56
    iput v2, v0, Le7/i$a;->c:I

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/c;->a(Lgi/c;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-ne p0, p1, :cond_3

    .line 63
    .line 64
    return-object p1

    .line 65
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Llb/a;->a()LCk/b0;

    .line 72
    .line 73
    .line 74
    if-nez p0, :cond_4

    .line 75
    .line 76
    const/4 p0, 0x0

    .line 77
    return-object p0

    .line 78
    :cond_4
    new-instance p1, Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider$AppIntegrityData;

    .line 79
    .line 80
    const-string v0, "com.apple.android.music"

    .line 81
    .line 82
    invoke-direct {p1, p0, v0}, Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider$AppIntegrityData;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-object p1
.end method
