.class public final LN5/n0;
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
        "Landroidx/work/c$a;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.work.impl.WorkerWrapper$runWorker$result$1"
    f = "WorkerWrapper.kt"
    l = {
        0x12c,
        0x137
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LN5/j0;

.field public final synthetic c:Landroidx/work/c;

.field public final synthetic d:Landroidx/work/impl/utils/u;


# direct methods
.method public constructor <init>(LN5/j0;Landroidx/work/c;Landroidx/work/impl/utils/u;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN5/n0;->b:LN5/j0;

    .line 2
    .line 3
    iput-object p2, p0, LN5/n0;->c:Landroidx/work/c;

    .line 4
    .line 5
    iput-object p3, p0, LN5/n0;->d:Landroidx/work/impl/utils/u;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance p1, LN5/n0;

    .line 2
    .line 3
    iget-object v0, p0, LN5/n0;->c:Landroidx/work/c;

    .line 4
    .line 5
    iget-object v1, p0, LN5/n0;->d:Landroidx/work/impl/utils/u;

    .line 6
    .line 7
    iget-object p0, p0, LN5/n0;->b:LN5/j0;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LN5/n0;-><init>(LN5/j0;Landroidx/work/c;Landroidx/work/impl/utils/u;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LN5/n0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LN5/n0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LN5/n0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LN5/n0;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LN5/n0;->b:LN5/j0;

    .line 6
    .line 7
    iget-object v4, p0, LN5/n0;->c:Landroidx/work/c;

    .line 8
    .line 9
    const/4 v9, 0x2

    .line 10
    const/4 v3, 0x1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    if-eq v1, v3, :cond_1

    .line 14
    .line 15
    if-ne v1, v9, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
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
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v5, v2, LN5/j0;->a:LU5/z;

    .line 37
    .line 38
    iget-object p1, v2, LN5/j0;->e:LV5/c;

    .line 39
    .line 40
    iput v3, p0, LN5/n0;->a:I

    .line 41
    .line 42
    sget v1, Landroidx/work/impl/utils/s;->a:I

    .line 43
    .line 44
    iget-boolean v1, v5, LU5/z;->q:Z

    .line 45
    .line 46
    if-eqz v1, :cond_5

    .line 47
    .line 48
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 49
    .line 50
    const/16 v3, 0x1f

    .line 51
    .line 52
    if-lt v1, v3, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const-string v1, "getMainThreadExecutor(...)"

    .line 56
    .line 57
    iget-object p1, p1, LV5/c;->d:LV5/c$a;

    .line 58
    .line 59
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-static {p1}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance v3, Landroidx/work/impl/utils/r;

    .line 67
    .line 68
    iget-object v6, p0, LN5/n0;->d:Landroidx/work/impl/utils/u;

    .line 69
    .line 70
    iget-object v7, v2, LN5/j0;->b:Landroid/content/Context;

    .line 71
    .line 72
    const/4 v8, 0x0

    .line 73
    invoke-direct/range {v3 .. v8}, Landroidx/work/impl/utils/r;-><init>(Landroidx/work/c;LU5/z;Landroidx/work/impl/utils/u;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p1, v3, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_4

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    :goto_1
    if-ne p1, v0, :cond_6

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_6
    :goto_2
    sget p1, LN5/p0;->a:I

    .line 92
    .line 93
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4}, Landroidx/work/c;->startWork()LZf/q;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const-string v1, "startWork(...)"

    .line 105
    .line 106
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iput v9, p0, LN5/n0;->a:I

    .line 110
    .line 111
    invoke-static {p1, v4, p0}, LN5/p0;->a(LZf/q;Landroidx/work/c;Lgi/i;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-ne p0, v0, :cond_7

    .line 116
    .line 117
    :goto_3
    return-object v0

    .line 118
    :cond_7
    return-object p0
.end method
