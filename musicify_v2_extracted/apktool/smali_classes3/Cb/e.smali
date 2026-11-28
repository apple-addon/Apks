.class public final LCb/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p4, LCb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LCb/a;

    .line 7
    .line 8
    iget v1, v0, LCb/a;->c:I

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
    iput v1, v0, LCb/a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LCb/a;

    .line 21
    .line 22
    invoke-direct {v0, p4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LCb/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LCb/a;->c:I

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
    iget-object p0, v0, LCb/a;->a:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse$Companion;

    .line 37
    .line 38
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p4, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "fuseCarrierCheck"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    const-string v4, "Content-Type"

    .line 70
    .line 71
    const-string v5, "application/x-www-form-urlencoded"

    .line 72
    .line 73
    invoke-virtual {v2, v4, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string v4, ""

    .line 77
    .line 78
    sget-object v5, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 79
    .line 80
    invoke-virtual {v4, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    const-string v5, "getBytes(...)"

    .line 85
    .line 86
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v4}, Ltb/c$a;->b([B)V

    .line 90
    .line 91
    .line 92
    iget-object v4, v2, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 93
    .line 94
    const/4 v5, 0x0

    .line 95
    invoke-virtual {v4, v5}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enableCache(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 96
    .line 97
    .line 98
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 99
    .line 100
    const-string v4, "MCC"

    .line 101
    .line 102
    invoke-static {v2, v4, p0}, Ltb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const-string p0, "MNC"

    .line 106
    .line 107
    invoke-static {v2, p0, p1}, Ltb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    const-string p0, "smsOperator"

    .line 111
    .line 112
    invoke-static {v2, p0, p3}, Ltb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    const-string p0, "guid"

    .line 116
    .line 117
    invoke-virtual {v2, p0, p2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    iput-object p4, v0, LCb/a;->a:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse$Companion;

    .line 125
    .line 126
    iput v3, v0, LCb/a;->c:I

    .line 127
    .line 128
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-ne p0, v1, :cond_3

    .line 133
    .line 134
    return-object v1

    .line 135
    :cond_3
    move-object v6, p4

    .line 136
    move-object p4, p0

    .line 137
    move-object p0, v6

    .line 138
    :goto_1
    check-cast p4, Ltb/f;

    .line 139
    .line 140
    invoke-static {p4}, LH1/n;->i(Ltb/f;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, p4}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse$Companion;->toCarrierCheckResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    return-object p0
.end method

.method public static final b(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LCb/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LCb/b;

    .line 7
    .line 8
    iget v1, v0, LCb/b;->c:I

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
    iput v1, v0, LCb/b;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LCb/b;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LCb/b;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LCb/b;->c:I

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
    iget-object p0, v0, LCb/b;->a:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse$Companion;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p2, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, p0}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 64
    .line 65
    invoke-virtual {v2, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 66
    .line 67
    .line 68
    sget-object p0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 69
    .line 70
    invoke-virtual {p1, p0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const-string p1, "getBytes(...)"

    .line 75
    .line 76
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 80
    .line 81
    .line 82
    const-string p0, "SOAPAction"

    .line 83
    .line 84
    const-string p1, "ValidateMobile"

    .line 85
    .line 86
    invoke-virtual {v2, p0, p1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string p0, "Content-Type"

    .line 90
    .line 91
    const-string p1, "text/xml; charset=utf-8"

    .line 92
    .line 93
    invoke-virtual {v2, p0, p1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    iput-object p2, v0, LCb/b;->a:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse$Companion;

    .line 101
    .line 102
    iput v3, v0, LCb/b;->c:I

    .line 103
    .line 104
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    if-ne p0, v1, :cond_3

    .line 109
    .line 110
    return-object v1

    .line 111
    :cond_3
    move-object v4, p2

    .line 112
    move-object p2, p0

    .line 113
    move-object p0, v4

    .line 114
    :goto_1
    check-cast p2, Ltb/f;

    .line 115
    .line 116
    invoke-virtual {p0, p2}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse$Companion;->toCarrierSoapResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0
.end method

.method public static final c(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LCb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LCb/c;

    .line 7
    .line 8
    iget v1, v0, LCb/c;->c:I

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
    iput v1, v0, LCb/c;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LCb/c;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LCb/c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LCb/c;->c:I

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
    iget-object p0, v0, LCb/c;->a:Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "fuseHeaderEnrichment"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 70
    .line 71
    invoke-virtual {p0, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string v4, "getBytes(...)"

    .line 76
    .line 77
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 81
    .line 82
    .line 83
    const-string p0, "Content-Type"

    .line 84
    .line 85
    const-string v4, "application/json; charset=UTF-8"

    .line 86
    .line 87
    invoke-virtual {v2, p0, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget-object p0, v2, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 91
    .line 92
    const/4 v4, 0x0

    .line 93
    invoke-virtual {p0, v4}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enableCache(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 94
    .line 95
    .line 96
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 97
    .line 98
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    iput-object p1, v0, LCb/c;->a:Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;

    .line 103
    .line 104
    iput v3, v0, LCb/c;->c:I

    .line 105
    .line 106
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    if-ne p0, v1, :cond_3

    .line 111
    .line 112
    return-object v1

    .line 113
    :cond_3
    move-object v5, p1

    .line 114
    move-object p1, p0

    .line 115
    move-object p0, v5

    .line 116
    :goto_1
    check-cast p1, Ltb/f;

    .line 117
    .line 118
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;->toHeaderEnrichmentResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0
.end method

.method public static final d(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LCb/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LCb/d;

    .line 7
    .line 8
    iget v1, v0, LCb/d;->c:I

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
    iput v1, v0, LCb/d;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LCb/d;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LCb/d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LCb/d;->c:I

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
    iget-object p0, v0, LCb/d;->a:Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "fuseHeaderEnrichmentResponse"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 70
    .line 71
    invoke-virtual {p0, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string v4, "getBytes(...)"

    .line 76
    .line 77
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 81
    .line 82
    .line 83
    const-string p0, "Content-Type"

    .line 84
    .line 85
    const-string v4, "application/json; charset=UTF-8"

    .line 86
    .line 87
    invoke-virtual {v2, p0, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget-object p0, v2, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 91
    .line 92
    const/4 v4, 0x0

    .line 93
    invoke-virtual {p0, v4}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enableCache(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 94
    .line 95
    .line 96
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 97
    .line 98
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    iput-object p1, v0, LCb/d;->a:Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;

    .line 103
    .line 104
    iput v3, v0, LCb/d;->c:I

    .line 105
    .line 106
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    if-ne p0, v1, :cond_3

    .line 111
    .line 112
    return-object v1

    .line 113
    :cond_3
    move-object v5, p1

    .line 114
    move-object p1, p0

    .line 115
    move-object p0, v5

    .line 116
    :goto_1
    check-cast p1, Ltb/f;

    .line 117
    .line 118
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;->toHeaderEnrichmentResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0
.end method
