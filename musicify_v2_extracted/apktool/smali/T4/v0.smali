.class public final LT4/v0;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.SingleRunner$runInIsolation$2"
    f = "SingleRunner.kt"
    l = {
        0x35,
        0x3b,
        0x3d,
        0x3d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LT4/r0;

.field public final synthetic d:I

.field public final synthetic e:Lgi/i;


# direct methods
.method public constructor <init>(LT4/r0;ILoi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/r0;",
            "I",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LT4/v0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LT4/v0;->c:LT4/r0;

    .line 2
    .line 3
    iput p2, p0, LT4/v0;->d:I

    .line 4
    .line 5
    check-cast p3, Lgi/i;

    .line 6
    .line 7
    iput-object p3, p0, LT4/v0;->e:Lgi/i;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, LT4/v0;

    .line 2
    .line 3
    iget-object v1, p0, LT4/v0;->e:Lgi/i;

    .line 4
    .line 5
    iget-object v2, p0, LT4/v0;->c:LT4/r0;

    .line 6
    .line 7
    iget p0, p0, LT4/v0;->d:I

    .line 8
    .line 9
    invoke-direct {v0, v2, p0, v1, p2}, LT4/v0;-><init>(LT4/r0;ILoi/l;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LT4/v0;->b:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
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
    invoke-virtual {p0, p1, p2}, LT4/v0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LT4/v0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LT4/v0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LT4/v0;->a:I

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    iget-object v6, p0, LT4/v0;->c:LT4/r0;

    .line 10
    .line 11
    if-eqz v1, :cond_4

    .line 12
    .line 13
    if-eq v1, v5, :cond_3

    .line 14
    .line 15
    if-eq v1, v4, :cond_2

    .line 16
    .line 17
    if-eq v1, v3, :cond_1

    .line 18
    .line 19
    if-eq v1, v2, :cond_0

    .line 20
    .line 21
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_0
    iget-object p0, p0, LT4/v0;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, Ljava/lang/Throwable;

    .line 32
    .line 33
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto/16 :goto_4

    .line 37
    .line 38
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_5

    .line 42
    .line 43
    :cond_2
    iget-object v1, p0, LT4/v0;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v1, LNj/r0;

    .line 46
    .line 47
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_2

    .line 53
    :cond_3
    iget-object v1, p0, LT4/v0;->b:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v1, LNj/r0;

    .line 56
    .line 57
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, LT4/v0;->b:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p1, LNj/G;

    .line 67
    .line 68
    invoke-interface {p1}, LNj/G;->getCoroutineContext()Lei/e;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    sget-object v1, LNj/r0$a;->a:LNj/r0$a;

    .line 73
    .line 74
    invoke-interface {p1, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_9

    .line 79
    .line 80
    check-cast p1, LNj/r0;

    .line 81
    .line 82
    iget-object v1, v6, LT4/r0;->a:LT4/r0$b;

    .line 83
    .line 84
    iput-object p1, p0, LT4/v0;->b:Ljava/lang/Object;

    .line 85
    .line 86
    iput v5, p0, LT4/v0;->a:I

    .line 87
    .line 88
    iget v5, p0, LT4/v0;->d:I

    .line 89
    .line 90
    invoke-virtual {v1, v5, p1, p0}, LT4/r0$b;->b(ILNj/r0;Lgi/c;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    if-ne v1, v0, :cond_5

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_5
    move-object v7, v1

    .line 98
    move-object v1, p1

    .line 99
    move-object p1, v7

    .line 100
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_8

    .line 107
    .line 108
    :try_start_1
    iget-object p1, p0, LT4/v0;->e:Lgi/i;

    .line 109
    .line 110
    iput-object v1, p0, LT4/v0;->b:Ljava/lang/Object;

    .line 111
    .line 112
    iput v4, p0, LT4/v0;->a:I

    .line 113
    .line 114
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 118
    if-ne p1, v0, :cond_6

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_6
    :goto_1
    iget-object p1, v6, LT4/r0;->a:LT4/r0$b;

    .line 122
    .line 123
    const/4 v2, 0x0

    .line 124
    iput-object v2, p0, LT4/v0;->b:Ljava/lang/Object;

    .line 125
    .line 126
    iput v3, p0, LT4/v0;->a:I

    .line 127
    .line 128
    invoke-virtual {p1, v1, p0}, LT4/r0$b;->a(LNj/r0;Lgi/c;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-ne p0, v0, :cond_8

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :goto_2
    iget-object v3, v6, LT4/r0;->a:LT4/r0$b;

    .line 136
    .line 137
    iput-object p1, p0, LT4/v0;->b:Ljava/lang/Object;

    .line 138
    .line 139
    iput v2, p0, LT4/v0;->a:I

    .line 140
    .line 141
    invoke-virtual {v3, v1, p0}, LT4/r0$b;->a(LNj/r0;Lgi/c;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    if-ne p0, v0, :cond_7

    .line 146
    .line 147
    :goto_3
    return-object v0

    .line 148
    :cond_7
    move-object p0, p1

    .line 149
    :goto_4
    throw p0

    .line 150
    :cond_8
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 151
    .line 152
    return-object p0

    .line 153
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 154
    .line 155
    const-string p1, "Internal error. coroutineScope should\'ve created a job."

    .line 156
    .line 157
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw p0
.end method
