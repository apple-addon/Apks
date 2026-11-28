.class public final LEb/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LEb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LEb/a;

    .line 7
    .line 8
    iget v1, v0, LEb/a;->c:I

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
    iput v1, v0, LEb/a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LEb/a;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LEb/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LEb/a;->c:I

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
    iget-object p0, v0, LEb/a;->a:Lcom/apple/android/music/storeapi/model/responses/connect/FollowsResponse$Companion;

    .line 37
    .line 38
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p3}, LG4/f;->b(Ljava/lang/Object;)Ltb/c$a;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    const-string v2, "musicConnect/follows"

    .line 55
    .line 56
    iput-object v2, p3, Ltb/c$a;->a:Ljava/lang/String;

    .line 57
    .line 58
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 59
    .line 60
    invoke-virtual {p3, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 61
    .line 62
    .line 63
    const-string v2, "user"

    .line 64
    .line 65
    invoke-virtual {p3, v2, p0}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string p0, "limit"

    .line 69
    .line 70
    invoke-virtual {p3, p0, p1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iput-boolean v3, p3, Ltb/c$a;->f:Z

    .line 74
    .line 75
    if-eqz p2, :cond_3

    .line 76
    .line 77
    const-string p0, "offsetId"

    .line 78
    .line 79
    invoke-virtual {p3, p0, p2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/connect/FollowsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/connect/FollowsResponse$Companion;

    .line 83
    .line 84
    invoke-virtual {p3}, Ltb/c$a;->a()Ltb/b;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p0, v0, LEb/a;->a:Lcom/apple/android/music/storeapi/model/responses/connect/FollowsResponse$Companion;

    .line 89
    .line 90
    iput v3, v0, LEb/a;->c:I

    .line 91
    .line 92
    invoke-static {p1, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    if-ne p3, v1, :cond_4

    .line 97
    .line 98
    return-object v1

    .line 99
    :cond_4
    :goto_1
    check-cast p3, Ltb/f;

    .line 100
    .line 101
    invoke-static {p3}, LH1/n;->i(Ltb/f;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, p3}, Lcom/apple/android/music/storeapi/model/responses/connect/FollowsResponse$Companion;->toFollowsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/connect/FollowsResponse;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method
