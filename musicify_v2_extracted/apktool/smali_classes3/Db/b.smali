.class public final LDb/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LDb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LDb/a;

    .line 7
    .line 8
    iget v1, v0, LDb/a;->c:I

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
    iput v1, v0, LDb/a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LDb/a;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LDb/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LDb/a;->c:I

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
    iget-object p0, v0, LDb/a;->a:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_3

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "redeemCodeSrv"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-nez v4, :cond_3

    .line 69
    .line 70
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 74
    .line 75
    :goto_1
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v4}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-virtual {v4}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    const-string v5, "guid"

    .line 91
    .line 92
    invoke-virtual {v2, v5, v4}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-nez v4, :cond_4

    .line 100
    .line 101
    const/4 p0, 0x0

    .line 102
    new-array p0, p0, [B

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_4
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 106
    .line 107
    invoke-virtual {p0, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    const-string v4, "getBytes(...)"

    .line 112
    .line 113
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :goto_2
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 117
    .line 118
    .line 119
    const-string p0, "Content-Type"

    .line 120
    .line 121
    const-string v4, "application/json; charset=UTF-8"

    .line 122
    .line 123
    invoke-virtual {v2, p0, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 127
    .line 128
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    iput-object p1, v0, LDb/a;->a:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;

    .line 133
    .line 134
    iput v3, v0, LDb/a;->c:I

    .line 135
    .line 136
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-ne p0, v1, :cond_5

    .line 141
    .line 142
    return-object v1

    .line 143
    :cond_5
    move-object v6, p1

    .line 144
    move-object p1, p0

    .line 145
    move-object p0, v6

    .line 146
    :goto_3
    check-cast p1, Ltb/f;

    .line 147
    .line 148
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;->toRedeemCodeResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    return-object p0
.end method
