.class public final LAb/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LAb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LAb/a;

    .line 7
    .line 8
    iget v1, v0, LAb/a;->c:I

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
    iput v1, v0, LAb/a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LAb/a;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LAb/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LAb/a;->c:I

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
    iget-object p0, v0, LAb/a;->a:Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse$Companion;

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
    sget-object p2, Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse$Companion;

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
    const-string p0, "UTF-8"

    .line 69
    .line 70
    invoke-static {p1, p0}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const-string p1, "url="

    .line 75
    .line 76
    invoke-static {p1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const-string p1, "getBytes(...)"

    .line 87
    .line 88
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 92
    .line 93
    .line 94
    const-string p0, "Content-Type"

    .line 95
    .line 96
    const-string p1, "application/x-www-form-urlencoded; charset=UTF-8"

    .line 97
    .line 98
    invoke-virtual {v2, p0, p1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string p0, "ignoreMarketing"

    .line 102
    .line 103
    const-string p1, "true"

    .line 104
    .line 105
    invoke-virtual {v2, p0, p1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 109
    .line 110
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    iput-object p2, v0, LAb/a;->a:Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse$Companion;

    .line 115
    .line 116
    iput v3, v0, LAb/a;->c:I

    .line 117
    .line 118
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-ne p0, v1, :cond_3

    .line 123
    .line 124
    return-object v1

    .line 125
    :cond_3
    move-object v4, p2

    .line 126
    move-object p2, p0

    .line 127
    move-object p0, v4

    .line 128
    :goto_1
    check-cast p2, Ltb/f;

    .line 129
    .line 130
    invoke-static {p2}, LH1/n;->i(Ltb/f;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, p2}, Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse$Companion;->toProcessRedirectUrlResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0
.end method
