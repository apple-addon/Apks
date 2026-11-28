.class public final LNb/h;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lgi/c;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LNb/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LNb/g;

    .line 7
    .line 8
    iget v1, v0, LNb/g;->b:I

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
    iput v1, v0, LNb/g;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LNb/g;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LNb/g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LNb/g;->b:I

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
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, LG4/f;->b(Ljava/lang/Object;)Ltb/c$a;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const-string v2, "getSubscriptionOffersSrv"

    .line 53
    .line 54
    iput-object v2, p0, Ltb/c$a;->a:Ljava/lang/String;

    .line 55
    .line 56
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 57
    .line 58
    invoke-virtual {p0, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const-string v4, "guid"

    .line 74
    .line 75
    invoke-virtual {p0, v4, v2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    iput v3, v0, LNb/g;->b:I

    .line 83
    .line 84
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    if-ne p0, v1, :cond_3

    .line 89
    .line 90
    return-object v1

    .line 91
    :cond_3
    :goto_1
    check-cast p0, Ltb/f;

    .line 92
    .line 93
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 97
    .line 98
    return-object p0
.end method
