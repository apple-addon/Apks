.class public final LQ5/d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LPj/t<",
        "-",
        "LQ5/b;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1"
    f = "WorkConstraintsTracker.kt"
    l = {
        0xb4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LM5/e;

.field public final synthetic d:LQ5/e;


# direct methods
.method public constructor <init>(LM5/e;LQ5/e;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM5/e;",
            "LQ5/e;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LQ5/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LQ5/d;->c:LM5/e;

    .line 2
    .line 3
    iput-object p2, p0, LQ5/d;->d:LQ5/e;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance v0, LQ5/d;

    .line 2
    .line 3
    iget-object v1, p0, LQ5/d;->c:LM5/e;

    .line 4
    .line 5
    iget-object p0, p0, LQ5/d;->d:LQ5/e;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, LQ5/d;-><init>(LM5/e;LQ5/e;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LQ5/d;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LPj/t;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LQ5/d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LQ5/d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LQ5/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v3, p0, LQ5/d;->a:I

    .line 6
    .line 7
    if-eqz v3, :cond_1

    .line 8
    .line 9
    if-ne v3, v1, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    goto/16 :goto_3

    .line 15
    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LQ5/d;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, LPj/t;

    .line 30
    .line 31
    iget-object v3, p0, LQ5/d;->c:LM5/e;

    .line 32
    .line 33
    iget-object v3, v3, LM5/e;->b:Landroidx/work/impl/utils/h;

    .line 34
    .line 35
    iget-object v3, v3, Landroidx/work/impl/utils/h;->a:Landroid/net/NetworkRequest;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    if-nez v3, :cond_2

    .line 39
    .line 40
    invoke-interface {p1}, LPj/t;->j()LPj/s;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0, v4}, LPj/i;->H(Ljava/lang/Throwable;)Z

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_2
    new-instance v5, LQ5/d$a;

    .line 51
    .line 52
    iget-object v6, p0, LQ5/d;->d:LQ5/e;

    .line 53
    .line 54
    invoke-direct {v5, v6, p1, v4}, LQ5/d$a;-><init>(LQ5/e;LPj/t;Lkotlin/coroutines/Continuation;)V

    .line 55
    .line 56
    .line 57
    const/4 v6, 0x3

    .line 58
    invoke-static {p1, v4, v4, v5, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    new-instance v5, LQ5/c;

    .line 63
    .line 64
    invoke-direct {v5, v4, v0, p1}, LQ5/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    sget-object v4, LQ5/h;->a:LQ5/h;

    .line 68
    .line 69
    iget-object v6, p0, LQ5/d;->d:LQ5/e;

    .line 70
    .line 71
    iget-object v6, v6, LQ5/e;->a:Landroid/net/ConnectivityManager;

    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    sget-object v7, LQ5/h;->b:Ljava/lang/Object;

    .line 77
    .line 78
    monitor-enter v7

    .line 79
    :try_start_0
    sget-object v8, LQ5/h;->c:Ljava/util/LinkedHashMap;

    .line 80
    .line 81
    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    invoke-interface {v8, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    if-eqz v9, :cond_3

    .line 89
    .line 90
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    sget v9, LQ5/k;->a:I

    .line 95
    .line 96
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v6, v4}, Landroid/net/ConnectivityManager;->registerDefaultNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :catchall_0
    move-exception p0

    .line 104
    goto :goto_4

    .line 105
    :cond_3
    :goto_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    sget v8, LQ5/k;->a:I

    .line 110
    .line 111
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    sget-boolean v4, LQ5/h;->e:Z

    .line 115
    .line 116
    if-eqz v4, :cond_4

    .line 117
    .line 118
    sget-object v4, LQ5/h;->d:Landroid/net/NetworkCapabilities;

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_4
    invoke-virtual {v6}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v6, v4}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    sput-object v4, LQ5/h;->d:Landroid/net/NetworkCapabilities;

    .line 130
    .line 131
    sput-boolean v1, LQ5/h;->e:Z

    .line 132
    .line 133
    :goto_1
    sget-boolean v8, LQ5/h;->f:Z

    .line 134
    .line 135
    if-nez v8, :cond_5

    .line 136
    .line 137
    invoke-virtual {v3, v4}, Landroid/net/NetworkRequest;->canBeSatisfiedBy(Landroid/net/NetworkCapabilities;)Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_5

    .line 142
    .line 143
    move v0, v1

    .line 144
    :cond_5
    if-eqz v0, :cond_6

    .line 145
    .line 146
    sget-object v0, LQ5/b$a;->a:LQ5/b$a;

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_6
    new-instance v0, LQ5/b$b;

    .line 150
    .line 151
    const/4 v3, 0x7

    .line 152
    invoke-direct {v0, v3}, LQ5/b$b;-><init>(I)V

    .line 153
    .line 154
    .line 155
    :goto_2
    invoke-virtual {v5, v0}, LQ5/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 159
    .line 160
    monitor-exit v7

    .line 161
    new-instance v0, LCk/E;

    .line 162
    .line 163
    invoke-direct {v0, v5, v1, v6}, LCk/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    new-instance v3, LCk/C;

    .line 167
    .line 168
    const/4 v4, 0x2

    .line 169
    invoke-direct {v3, v0, v4}, LCk/C;-><init>(Ljava/lang/Object;I)V

    .line 170
    .line 171
    .line 172
    iput v1, p0, LQ5/d;->a:I

    .line 173
    .line 174
    invoke-static {p1, v3, p0}, LPj/r;->a(LPj/t;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    if-ne p0, v2, :cond_7

    .line 179
    .line 180
    return-object v2

    .line 181
    :cond_7
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    return-object p0

    .line 184
    :goto_4
    monitor-exit v7

    .line 185
    throw p0
.end method
