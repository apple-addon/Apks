.class public final LB9/e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/String;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getMusicUserToken$2"
    f = "MediaApiTokenProviderImpl.kt"
    l = {
        0x30,
        0x30
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public final synthetic c:LB9/h;


# direct methods
.method public constructor <init>(LB9/h;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB9/h;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LB9/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LB9/e;->c:LB9/h;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, LB9/e;

    .line 2
    .line 3
    iget-object p0, p0, LB9/e;->c:LB9/h;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LB9/e;-><init>(LB9/h;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LB9/e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LB9/e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LB9/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LB9/e;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LB9/e;->c:LB9/h;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, LB9/e;->a:Ljava/lang/String;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto/16 :goto_3

    .line 21
    .line 22
    :catch_0
    move-exception p1

    .line 23
    goto/16 :goto_4

    .line 24
    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    iget-object v1, p0, LB9/e;->a:Ljava/lang/String;

    .line 34
    .line 35
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 36
    .line 37
    .line 38
    move-object v5, v1

    .line 39
    move-object v1, p1

    .line 40
    move-object p1, v5

    .line 41
    goto :goto_0

    .line 42
    :catch_1
    move-exception p1

    .line 43
    move-object p0, v1

    .line 44
    goto :goto_4

    .line 45
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, v2, LB9/h;->a:Ls9/c;

    .line 49
    .line 50
    invoke-interface {p1}, Ls9/c;->getMusicUserToken()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-lez v1, :cond_3

    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_3
    invoke-static {}, LA/b;->g()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_4

    .line 68
    .line 69
    return-object p1

    .line 70
    :cond_4
    :try_start_2
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, LB9/e;->a:Ljava/lang/String;

    .line 74
    .line 75
    iput v4, p0, LB9/e;->b:I

    .line 76
    .line 77
    invoke-virtual {v2, p0}, LB9/h;->b(Lgi/c;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-ne v1, v0, :cond_5

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_5
    :goto_0
    check-cast v1, Ljava/lang/String;

    .line 85
    .line 86
    if-nez v1, :cond_6

    .line 87
    .line 88
    const-string v1, ""

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :catch_2
    move-exception p0

    .line 92
    move-object v5, p1

    .line 93
    move-object p1, p0

    .line 94
    move-object p0, v5

    .line 95
    goto :goto_4

    .line 96
    :cond_6
    :goto_1
    iput-object p1, p0, LB9/e;->a:Ljava/lang/String;

    .line 97
    .line 98
    const/4 v4, 0x0

    .line 99
    iput v3, p0, LB9/e;->b:I

    .line 100
    .line 101
    new-instance v3, Lzb/r;

    .line 102
    .line 103
    invoke-direct {v3, v1, v4}, Lzb/r;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v3, p0}, LPb/e;->b(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 110
    if-ne p0, v0, :cond_7

    .line 111
    .line 112
    :goto_2
    return-object v0

    .line 113
    :cond_7
    move-object v5, p1

    .line 114
    move-object p1, p0

    .line 115
    move-object p0, v5

    .line 116
    :goto_3
    :try_start_3
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/UserToken;

    .line 117
    .line 118
    if-nez p1, :cond_8

    .line 119
    .line 120
    return-object p0

    .line 121
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/UserToken;->getMusic_token()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 125
    goto :goto_5

    .line 126
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 130
    .line 131
    .line 132
    :goto_5
    if-nez p0, :cond_9

    .line 133
    .line 134
    return-object p0

    .line 135
    :cond_9
    iget-object p1, v2, LB9/h;->a:Ls9/c;

    .line 136
    .line 137
    invoke-interface {p1, p0}, Ls9/c;->g(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    return-object p0
.end method
