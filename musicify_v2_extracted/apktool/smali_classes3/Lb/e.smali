.class public final LLb/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lgi/c;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LLb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LLb/c;

    .line 7
    .line 8
    iget v1, v0, LLb/c;->b:I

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
    iput v1, v0, LLb/c;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LLb/c;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LLb/c;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LLb/c;->b:I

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
    const-string v2, "invoiceReductionSrv"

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
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    iput v3, v0, LLb/c;->b:I

    .line 66
    .line 67
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    if-ne p0, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    check-cast p0, Ltb/f;

    .line 75
    .line 76
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 77
    .line 78
    .line 79
    iget-object p0, p0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-nez p0, :cond_4

    .line 86
    .line 87
    const-string p0, ""

    .line 88
    .line 89
    :cond_4
    return-object p0
.end method

.method public static final b(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LLb/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LLb/d;

    .line 7
    .line 8
    iget v1, v0, LLb/d;->b:I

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
    iput v1, v0, LLb/d;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LLb/d;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LLb/d;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LLb/d;->b:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p1}, LG4/f;->b(Ljava/lang/Object;)Ltb/c$a;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const-string v2, "invoiceReductionSrv"

    .line 53
    .line 54
    iput-object v2, p1, Ltb/c$a;->a:Ljava/lang/String;

    .line 55
    .line 56
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 57
    .line 58
    invoke-virtual {p1, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 59
    .line 60
    .line 61
    const-string v2, "Content-Type"

    .line 62
    .line 63
    const-string v4, "application/json"

    .line 64
    .line 65
    invoke-virtual {p1, v2, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    sget-object v2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 69
    .line 70
    const-string v4, "getBytes(...)"

    .line 71
    .line 72
    invoke-static {p0, v2, v4, p1}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    iput v3, v0, LLb/d;->b:I

    .line 77
    .line 78
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-ne p1, v1, :cond_3

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_3
    :goto_1
    check-cast p1, Ltb/f;

    .line 86
    .line 87
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 88
    .line 89
    .line 90
    iget-object p0, p1, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-nez p0, :cond_4

    .line 97
    .line 98
    const-string p0, ""

    .line 99
    .line 100
    :cond_4
    return-object p0
.end method
