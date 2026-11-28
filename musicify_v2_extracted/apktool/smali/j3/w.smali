.class public final Lj3/w;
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
    c = "androidx.glance.session.SessionWorkerKt$runSession$3"
    f = "SessionWorker.kt"
    l = {
        0xc9,
        0xcd
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Ljava/lang/Throwable;

.field public b:I

.field public final synthetic c:Lz0/A;

.field public final synthetic d:Lj3/j;

.field public final synthetic e:Landroid/content/Context;

.field public final synthetic f:Lz0/U0;

.field public final synthetic g:Lj3/G;


# direct methods
.method public constructor <init>(Lz0/A;Lj3/j;Landroid/content/Context;Lz0/U0;Lj3/G;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj3/w;->c:Lz0/A;

    .line 2
    .line 3
    iput-object p2, p0, Lj3/w;->d:Lj3/j;

    .line 4
    .line 5
    iput-object p3, p0, Lj3/w;->e:Landroid/content/Context;

    .line 6
    .line 7
    iput-object p4, p0, Lj3/w;->f:Lz0/U0;

    .line 8
    .line 9
    iput-object p5, p0, Lj3/w;->g:Lj3/G;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    new-instance v0, Lj3/w;

    .line 2
    .line 3
    iget-object v4, p0, Lj3/w;->f:Lz0/U0;

    .line 4
    .line 5
    iget-object v1, p0, Lj3/w;->c:Lz0/A;

    .line 6
    .line 7
    iget-object v2, p0, Lj3/w;->d:Lj3/j;

    .line 8
    .line 9
    iget-object v3, p0, Lj3/w;->e:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v5, p0, Lj3/w;->g:Lj3/G;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lj3/w;-><init>(Lz0/A;Lj3/j;Landroid/content/Context;Lz0/U0;Lj3/G;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lj3/w;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lj3/w;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj3/w;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lj3/w;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lj3/w;->e:Landroid/content/Context;

    .line 7
    .line 8
    iget-object v4, p0, Lj3/w;->d:Lj3/j;

    .line 9
    .line 10
    const/4 v5, 0x2

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    if-eq v1, v2, :cond_1

    .line 14
    .line 15
    if-ne v1, v5, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lj3/w;->a:Ljava/lang/Throwable;

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_3

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    goto :goto_4

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :try_start_1
    iget-object p1, p0, Lj3/w;->c:Lz0/A;

    .line 41
    .line 42
    invoke-virtual {v4, v3}, Lj3/j;->f(Landroid/content/Context;)LH0/h;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p1, v1}, Lz0/A;->c(Loi/p;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lj3/w;->f:Lz0/U0;

    .line 50
    .line 51
    iput v2, p0, Lj3/w;->b:I

    .line 52
    .line 53
    invoke-virtual {p1, p0}, Lz0/U0;->P(Lgi/i;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    if-ne p0, v0, :cond_5

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :goto_0
    iput-object p1, p0, Lj3/w;->a:Ljava/lang/Throwable;

    .line 61
    .line 62
    iput v5, p0, Lj3/w;->b:I

    .line 63
    .line 64
    iget-object v1, v4, Lj3/j;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v4, v3, p1}, Lj3/j;->c(Landroid/content/Context;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 74
    .line 75
    if-ne v1, v2, :cond_3

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    :goto_1
    if-ne v1, v0, :cond_4

    .line 81
    .line 82
    :goto_2
    return-object v0

    .line 83
    :cond_4
    move-object v0, p1

    .line 84
    :goto_3
    iget-object p0, p0, Lj3/w;->g:Lj3/G;

    .line 85
    .line 86
    const-string p1, "Error in recomposition coroutine"

    .line 87
    .line 88
    invoke-static {p0, p1, v0}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    :catch_0
    :cond_5
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0
.end method
