.class public final LMb/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p6, LMb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p6

    .line 6
    check-cast v0, LMb/a;

    .line 7
    .line 8
    iget v1, v0, LMb/a;->c:I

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
    iput v1, v0, LMb/a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/a;

    .line 21
    .line 22
    invoke-direct {v0, p6}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p6, v0, LMb/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/a;->c:I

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
    iget-object p0, v0, LMb/a;->a:Lcom/apple/android/music/storeapi/model/responses/social/ReportConcernResponse$Companion;

    .line 37
    .line 38
    invoke-static {p6}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p6}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p6, Lcom/apple/android/music/storeapi/model/responses/social/ReportConcernResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/ReportConcernResponse$Companion;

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
    const/4 p0, 0x0

    .line 69
    new-array p0, p0, [B

    .line 70
    .line 71
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 72
    .line 73
    .line 74
    const-string p0, "activity"

    .line 75
    .line 76
    invoke-virtual {v2, p0, p1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string p0, "concernItemType"

    .line 80
    .line 81
    invoke-virtual {v2, p0, p2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string p0, "concernItemId"

    .line 85
    .line 86
    invoke-virtual {v2, p0, p5}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string p0, "concernTypeId"

    .line 90
    .line 91
    invoke-static {v2, p0, p3}, Ltb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string p0, "commentText"

    .line 95
    .line 96
    invoke-static {v2, p0, p4}, Ltb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 100
    .line 101
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    iput-object p6, v0, LMb/a;->a:Lcom/apple/android/music/storeapi/model/responses/social/ReportConcernResponse$Companion;

    .line 106
    .line 107
    iput v3, v0, LMb/a;->c:I

    .line 108
    .line 109
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    if-ne p0, v1, :cond_3

    .line 114
    .line 115
    return-object v1

    .line 116
    :cond_3
    move-object v4, p6

    .line 117
    move-object p6, p0

    .line 118
    move-object p0, v4

    .line 119
    :goto_1
    check-cast p6, Ltb/f;

    .line 120
    .line 121
    invoke-static {p6}, LH1/n;->i(Ltb/f;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, p6}, Lcom/apple/android/music/storeapi/model/responses/social/ReportConcernResponse$Companion;->toReportConcernResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/ReportConcernResponse;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    return-object p0
.end method
