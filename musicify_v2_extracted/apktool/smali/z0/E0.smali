.class public final Lz0/E0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/k0;


# instance fields
.field public final a:Lz0/k0;

.field public final b:Lz0/g0;


# direct methods
.method public constructor <init>(Lz0/k0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/E0;->a:Lz0/k0;

    .line 5
    .line 6
    new-instance p1, Lz0/g0;

    .line 7
    .line 8
    invoke-direct {p1}, Lz0/g0;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lz0/E0;->b:Lz0/g0;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Loi/p<",
            "-TR;-",
            "Lei/e$a;",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final get(Lei/e$b;)Lei/e$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lei/e$a;",
            ">(",
            "Lei/e$b<",
            "TE;>;)TE;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->a(Lei/e$a;Lei/e$b;)Lei/e$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final minusKey(Lei/e$b;)Lei/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e$b<",
            "*>;)",
            "Lei/e;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->b(Lei/e$a;Lei/e$b;)Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/l<",
            "-",
            "Ljava/lang/Long;",
            "+TR;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lz0/E0$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lz0/E0$a;

    .line 7
    .line 8
    iget v1, v0, Lz0/E0$a;->d:I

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
    iput v1, v0, Lz0/E0$a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lz0/E0$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lz0/E0$a;-><init>(Lz0/E0;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lz0/E0$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lz0/E0$a;->d:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-object p2

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p1, v0, Lz0/E0$a;->a:Loi/l;

    .line 52
    .line 53
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object p2, p0, Lz0/E0;->b:Lz0/g0;

    .line 61
    .line 62
    iput-object p1, v0, Lz0/E0$a;->a:Loi/l;

    .line 63
    .line 64
    iput v4, v0, Lz0/E0$a;->d:I

    .line 65
    .line 66
    iget-object v2, p2, Lz0/g0;->a:Ljava/lang/Object;

    .line 67
    .line 68
    monitor-enter v2

    .line 69
    :try_start_0
    iget-boolean v5, p2, Lz0/g0;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 70
    .line 71
    monitor-exit v2

    .line 72
    if-eqz v5, :cond_4

    .line 73
    .line 74
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_4
    new-instance v2, LNj/l;

    .line 78
    .line 79
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-direct {v2, v4, v5}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, LNj/l;->s()V

    .line 87
    .line 88
    .line 89
    iget-object v4, p2, Lz0/g0;->a:Ljava/lang/Object;

    .line 90
    .line 91
    monitor-enter v4

    .line 92
    :try_start_1
    iget-object v5, p2, Lz0/g0;->b:Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    .line 96
    .line 97
    monitor-exit v4

    .line 98
    new-instance v4, Lz0/f0;

    .line 99
    .line 100
    invoke-direct {v4, p2, v2}, Lz0/f0;-><init>(Lz0/g0;LNj/l;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2, v4}, LNj/l;->u(Loi/l;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, LNj/l;->r()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    if-ne p2, v1, :cond_5

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    :goto_1
    if-ne p2, v1, :cond_6

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_6
    :goto_2
    iget-object p0, p0, Lz0/E0;->a:Lz0/k0;

    .line 119
    .line 120
    const/4 p2, 0x0

    .line 121
    iput-object p2, v0, Lz0/E0$a;->a:Loi/l;

    .line 122
    .line 123
    iput v3, v0, Lz0/E0$a;->d:I

    .line 124
    .line 125
    invoke-interface {p0, p1, v0}, Lz0/k0;->o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-ne p0, v1, :cond_7

    .line 130
    .line 131
    :goto_3
    return-object v1

    .line 132
    :cond_7
    return-object p0

    .line 133
    :catchall_0
    move-exception p0

    .line 134
    monitor-exit v4

    .line 135
    throw p0

    .line 136
    :catchall_1
    move-exception p0

    .line 137
    monitor-exit v2

    .line 138
    throw p0
.end method

.method public final plus(Lei/e;)Lei/e;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
