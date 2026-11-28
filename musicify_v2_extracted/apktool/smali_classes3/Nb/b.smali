.class public final LNb/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LNb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LNb/a;

    .line 7
    .line 8
    iget v1, v0, LNb/a;->c:I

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
    iput v1, v0, LNb/a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LNb/a;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LNb/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LNb/a;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object v0, v0, LNb/a;->a:Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse$Companion;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "accountDataV2GetUrl"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v4}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    const-string v5, "X-Guid"

    .line 82
    .line 83
    invoke-virtual {v2, v5, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 87
    .line 88
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    iput-object p0, v0, LNb/a;->a:Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse$Companion;

    .line 93
    .line 94
    iput v3, v0, LNb/a;->c:I

    .line 95
    .line 96
    invoke-static {v2, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    if-ne v0, v1, :cond_3

    .line 101
    .line 102
    return-object v1

    .line 103
    :cond_3
    move-object v6, v0

    .line 104
    move-object v0, p0

    .line 105
    move-object p0, v6

    .line 106
    :goto_1
    check-cast p0, Ltb/f;

    .line 107
    .line 108
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse$Companion;->toAccountDataResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    return-object p0
.end method
