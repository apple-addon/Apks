.class public final Lj3/f;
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
    c = "androidx.glance.session.InteractiveFrameClock$onNewAwaiters$2"
    f = "InteractiveFrameClock.kt"
    l = {
        0x72,
        0x75
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lkotlin/jvm/internal/E;

.field public final synthetic c:Lkotlin/jvm/internal/E;

.field public final synthetic d:Lj3/h;

.field public final synthetic e:J


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lj3/h;JLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/E;",
            "Lkotlin/jvm/internal/E;",
            "Lj3/h;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lj3/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lj3/f;->b:Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    iput-object p2, p0, Lj3/f;->c:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iput-object p3, p0, Lj3/f;->d:Lj3/h;

    .line 6
    .line 7
    iput-wide p4, p0, Lj3/f;->e:J

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lj3/f;

    .line 2
    .line 3
    iget-object v3, p0, Lj3/f;->d:Lj3/h;

    .line 4
    .line 5
    iget-wide v4, p0, Lj3/f;->e:J

    .line 6
    .line 7
    iget-object v1, p0, Lj3/f;->b:Lkotlin/jvm/internal/E;

    .line 8
    .line 9
    iget-object v2, p0, Lj3/f;->c:Lkotlin/jvm/internal/E;

    .line 10
    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Lj3/f;-><init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lj3/h;JLkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lj3/f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lj3/f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj3/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lj3/f;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lj3/f;->d:Lj3/h;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lj3/f;->b:Lkotlin/jvm/internal/E;

    .line 35
    .line 36
    iget-wide v5, p1, Lkotlin/jvm/internal/E;->a:J

    .line 37
    .line 38
    iget-object p1, p0, Lj3/f;->c:Lkotlin/jvm/internal/E;

    .line 39
    .line 40
    iget-wide v7, p1, Lkotlin/jvm/internal/E;->a:J

    .line 41
    .line 42
    cmp-long p1, v5, v7

    .line 43
    .line 44
    if-ltz p1, :cond_4

    .line 45
    .line 46
    iput v4, p0, Lj3/f;->a:I

    .line 47
    .line 48
    invoke-static {p0}, Lk8/V;->f(Lgi/c;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-ne p1, v0, :cond_3

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    :goto_0
    iget-wide p0, p0, Lj3/f;->e:J

    .line 56
    .line 57
    iget-object v0, v2, Lj3/h;->f:Lz0/e;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    new-instance v1, Lz0/d;

    .line 63
    .line 64
    invoke-direct {v1, p0, p1}, Lz0/d;-><init>(J)V

    .line 65
    .line 66
    .line 67
    iget-object v0, v0, Lz0/e;->b:LH0/c;

    .line 68
    .line 69
    invoke-virtual {v0, v1}, LH0/c;->b(Loi/l;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, v2, Lj3/h;->g:Ljava/lang/Object;

    .line 73
    .line 74
    monitor-enter v0

    .line 75
    :try_start_0
    iput-wide p0, v2, Lj3/h;->j:J

    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    monitor-exit v0

    .line 80
    goto :goto_3

    .line 81
    :catchall_0
    move-exception p0

    .line 82
    monitor-exit v0

    .line 83
    throw p0

    .line 84
    :cond_4
    sub-long/2addr v7, v5

    .line 85
    const-wide/32 v4, 0xf4240

    .line 86
    .line 87
    .line 88
    div-long/2addr v7, v4

    .line 89
    iput v3, p0, Lj3/f;->a:I

    .line 90
    .line 91
    invoke-static {v7, v8, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    if-ne p0, v0, :cond_5

    .line 96
    .line 97
    :goto_1
    return-object v0

    .line 98
    :cond_5
    :goto_2
    iget-object p0, v2, Lj3/h;->e:LQa/b;

    .line 99
    .line 100
    invoke-virtual {p0}, LQa/b;->invoke()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    check-cast p0, Ljava/lang/Number;

    .line 105
    .line 106
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 107
    .line 108
    .line 109
    move-result-wide p0

    .line 110
    iget-object v0, v2, Lj3/h;->f:Lz0/e;

    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    new-instance v1, Lz0/d;

    .line 116
    .line 117
    invoke-direct {v1, p0, p1}, Lz0/d;-><init>(J)V

    .line 118
    .line 119
    .line 120
    iget-object v0, v0, Lz0/e;->b:LH0/c;

    .line 121
    .line 122
    invoke-virtual {v0, v1}, LH0/c;->b(Loi/l;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, v2, Lj3/h;->g:Ljava/lang/Object;

    .line 126
    .line 127
    monitor-enter v0

    .line 128
    :try_start_1
    iput-wide p0, v2, Lj3/h;->j:J

    .line 129
    .line 130
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 131
    .line 132
    monitor-exit v0

    .line 133
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    .line 135
    return-object p0

    .line 136
    :catchall_1
    move-exception p0

    .line 137
    monitor-exit v0

    .line 138
    throw p0
.end method
