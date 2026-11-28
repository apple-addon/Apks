.class public final LHb/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ltb/f;)Lcom/apple/android/music/storeapi/model/Bag;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/f<",
            "+",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;)",
            "Lcom/apple/android/music/storeapi/model/Bag;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    sget-object v1, Lcom/apple/android/music/storeapi/modelprivate/BagFactory;->Companion:Lcom/apple/android/music/storeapi/modelprivate/BagFactory$Companion;

    .line 14
    .line 15
    iget-object p0, p0, Ltb/f;->a:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v1, v0, p0}, Lcom/apple/android/music/storeapi/modelprivate/BagFactory$Companion;->fromResponse(Lcom/apple/android/music/storeapi/modelprivate/Response;Lcom/apple/android/music/storeapi/modelprivate/Headers;)Lcom/apple/android/music/storeapi/model/Bag;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v0, "Bag response had an empty body"

    .line 29
    .line 30
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0
.end method

.method public static final b(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p0, LHb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LHb/c;

    .line 7
    .line 8
    iget v1, v0, LHb/c;->b:I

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
    iput v1, v0, LHb/c;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LHb/c;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LHb/c;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LHb/c;->b:I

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, Ltb/c$a;

    .line 52
    .line 53
    invoke-direct {p0}, Ltb/c$a;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string v2, "https://init.itunes.apple.com/bag.xml"

    .line 57
    .line 58
    invoke-virtual {p0, v2}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-string v2, "ix"

    .line 62
    .line 63
    const-string v4, "6"

    .line 64
    .line 65
    invoke-virtual {p0, v2, v4}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v2, "format"

    .line 69
    .line 70
    const-string v4, "json"

    .line 71
    .line 72
    invoke-virtual {p0, v2, v4}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-interface {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 84
    .line 85
    .line 86
    move-result-wide v4

    .line 87
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const-string v4, "dsid"

    .line 92
    .line 93
    invoke-static {p0, v4, v2}, Ltb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v2}, Llb/a;->g()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    const-string v4, "locale"

    .line 105
    .line 106
    invoke-static {p0, v4, v2}, Ltb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    const/4 v2, 0x0

    .line 110
    iput-boolean v2, p0, Ltb/c$a;->b:Z

    .line 111
    .line 112
    iput-boolean v2, p0, Ltb/c$a;->c:Z

    .line 113
    .line 114
    iput-boolean v2, p0, Ltb/c$a;->d:Z

    .line 115
    .line 116
    sget-object v2, LHb/d;->a:LHb/d;

    .line 117
    .line 118
    const-string v4, "callback"

    .line 119
    .line 120
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    iput-object v2, p0, Ltb/c$a;->h:Loi/q;

    .line 124
    .line 125
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    iput v3, v0, LHb/c;->b:I

    .line 130
    .line 131
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-ne p0, v1, :cond_3

    .line 136
    .line 137
    return-object v1

    .line 138
    :cond_3
    :goto_1
    check-cast p0, Ltb/f;

    .line 139
    .line 140
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 141
    .line 142
    .line 143
    invoke-static {p0}, LHb/e;->a(Ltb/f;)Lcom/apple/android/music/storeapi/model/Bag;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    return-object p0
.end method
