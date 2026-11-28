.class public final LKb/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LKb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LKb/a;

    .line 7
    .line 8
    iget v1, v0, LKb/a;->c:I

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
    iput v1, v0, LKb/a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LKb/a;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LKb/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LKb/a;->c:I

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
    iget-object p0, v0, LKb/a;->a:Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse$Companion;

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
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p3, Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse$Companion;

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
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 64
    .line 65
    invoke-virtual {v2, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 66
    .line 67
    .line 68
    new-instance p0, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    const-string v4, "Bearer "

    .line 71
    .line 72
    invoke-direct {p0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    const-string p1, "Authorization"

    .line 83
    .line 84
    invoke-virtual {v2, p1, p0}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, p2}, Ltb/c$a;->h(Ljava/util/HashMap;)V

    .line 88
    .line 89
    .line 90
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 91
    .line 92
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    iput-object p3, v0, LKb/a;->a:Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse$Companion;

    .line 97
    .line 98
    iput v3, v0, LKb/a;->c:I

    .line 99
    .line 100
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    if-ne p0, v1, :cond_3

    .line 105
    .line 106
    return-object v1

    .line 107
    :cond_3
    move-object v5, p3

    .line 108
    move-object p3, p0

    .line 109
    move-object p0, v5

    .line 110
    :goto_1
    check-cast p3, Ltb/f;

    .line 111
    .line 112
    invoke-static {p3}, LH1/n;->i(Ltb/f;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, p3}, Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse$Companion;->toVoiceSearchResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    return-object p0
.end method
