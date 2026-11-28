.class public abstract LNj/a;
.super LNj/x0;
.source "MusicApp"

# interfaces
.implements Lkotlin/coroutines/Continuation;
.implements LNj/G;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LNj/x0;",
        "Lkotlin/coroutines/Continuation<",
        "TT;>;",
        "LNj/G;"
    }
.end annotation


# instance fields
.field public final c:Lei/e;


# direct methods
.method public constructor <init>(Lei/e;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, LNj/x0;-><init>(Z)V

    .line 2
    .line 3
    .line 4
    sget-object p2, LNj/r0$a;->a:LNj/r0$a;

    .line 5
    .line 6
    invoke-interface {p1, p2}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, LNj/r0;

    .line 11
    .line 12
    invoke-virtual {p0, p2}, LNj/x0;->j0(LNj/r0;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, p0}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, LNj/a;->c:Lei/e;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public A0(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final B0(LNj/I;LNj/a;Loi/p;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, LNj/I$a;->a:[I

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    aget p1, v0, p1

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    if-eq p1, v0, :cond_6

    .line 14
    .line 15
    const/4 v0, 0x2

    .line 16
    if-eq p1, v0, :cond_5

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    if-eq p1, v1, :cond_1

    .line 20
    .line 21
    const/4 p0, 0x4

    .line 22
    if-ne p1, p0, :cond_0

    .line 23
    .line 24
    goto :goto_3

    .line 25
    :cond_0
    new-instance p0, Lai/n;

    .line 26
    .line 27
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    :try_start_0
    iget-object p1, p0, LNj/a;->c:Lei/e;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-static {p1, v1}, LUj/C;->c(Lei/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 38
    :try_start_1
    instance-of v2, p3, Lgi/a;

    .line 39
    .line 40
    if-nez v2, :cond_2

    .line 41
    .line 42
    invoke-static {p3, p2, p0}, Lcom/apple/android/music/library3/W;->e(Loi/p;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p2

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-static {v0, p3}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p3, p2, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    :goto_0
    :try_start_2
    invoke-static {p1, v1}, LUj/C;->a(Lei/e;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 57
    .line 58
    .line 59
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 60
    .line 61
    if-eq p2, p1, :cond_4

    .line 62
    .line 63
    invoke-virtual {p0, p2}, LNj/a;->resumeWith(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :catchall_1
    move-exception p1

    .line 68
    goto :goto_2

    .line 69
    :goto_1
    :try_start_3
    invoke-static {p1, v1}, LUj/C;->a(Lei/e;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 73
    :goto_2
    instance-of p2, p1, LNj/U;

    .line 74
    .line 75
    if-eqz p2, :cond_3

    .line 76
    .line 77
    check-cast p1, LNj/U;

    .line 78
    .line 79
    iget-object p1, p1, LNj/U;->a:Ljava/lang/Throwable;

    .line 80
    .line 81
    :cond_3
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p0, p1}, LNj/a;->resumeWith(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_4
    :goto_3
    return-void

    .line 89
    :cond_5
    const-string p1, "<this>"

    .line 90
    .line 91
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-static {p2, p0, p3}, Lcom/apple/android/music/library3/W;->b(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/Continuation;Loi/p;)Lkotlin/coroutines/Continuation;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_6
    :try_start_4
    invoke-static {p2, p0, p3}, Lcom/apple/android/music/library3/W;->b(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/Continuation;Loi/p;)Lkotlin/coroutines/Continuation;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    invoke-static {p2, p1}, LUj/h;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :catchall_2
    move-exception p1

    .line 123
    instance-of p2, p1, LNj/U;

    .line 124
    .line 125
    if-eqz p2, :cond_7

    .line 126
    .line 127
    check-cast p1, LNj/U;

    .line 128
    .line 129
    iget-object p1, p1, LNj/U;->a:Ljava/lang/Throwable;

    .line 130
    .line 131
    :cond_7
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p0, p2}, LNj/a;->resumeWith(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    throw p1
.end method

.method public final T()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, " was cancelled"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final getContext()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, LNj/a;->c:Lei/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCoroutineContext()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, LNj/a;->c:Lei/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i0(LNj/v;)V
    .locals 0

    .line 1
    iget-object p0, p0, LNj/a;->c:Lei/e;

    .line 2
    .line 3
    invoke-static {p0, p1}, LNj/E;->a(Lei/e;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final r0(Ljava/lang/Object;)V
    .locals 2

    .line 1
    instance-of v0, p1, LNj/u;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, LNj/u;

    .line 6
    .line 7
    iget-object v0, p1, LNj/u;->a:Ljava/lang/Throwable;

    .line 8
    .line 9
    sget-object v1, LNj/u;->b:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne p1, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    invoke-virtual {p0, v0, v1}, LNj/a;->z0(Ljava/lang/Throwable;Z)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    invoke-virtual {p0, p1}, LNj/a;->A0(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance p1, LNj/u;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {p1, v0, v1}, LNj/u;-><init>(Ljava/lang/Throwable;Z)V

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0, p1}, LNj/x0;->n0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v0, LNj/y0;->b:LUj/y;

    .line 19
    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-virtual {p0, p1}, LNj/a;->M(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public z0(Ljava/lang/Throwable;Z)V
    .locals 0

    .line 1
    return-void
.end method
