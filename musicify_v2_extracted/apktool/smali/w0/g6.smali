.class public final Lw0/g6;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.material3.TooltipStateImpl$show$2"
    f = "Tooltip.kt"
    l = {
        0x4a0,
        0x4a2
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lw0/i6;

.field public final synthetic c:Lw0/h6;

.field public final synthetic d:LK/O0;


# direct methods
.method public constructor <init>(Lw0/i6;Lw0/h6;LK/O0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw0/g6;->b:Lw0/i6;

    .line 2
    .line 3
    iput-object p2, p0, Lw0/g6;->c:Lw0/h6;

    .line 4
    .line 5
    iput-object p3, p0, Lw0/g6;->d:LK/O0;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw0/g6;

    .line 2
    .line 3
    iget-object v1, p0, Lw0/g6;->c:Lw0/h6;

    .line 4
    .line 5
    iget-object v2, p0, Lw0/g6;->d:LK/O0;

    .line 6
    .line 7
    iget-object p0, p0, Lw0/g6;->b:Lw0/i6;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p1}, Lw0/g6;-><init>(Lw0/i6;Lw0/h6;LK/O0;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw0/g6;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw0/g6;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw0/g6;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lw0/g6;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lw0/g6;->d:LK/O0;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    iget-object v4, p0, Lw0/g6;->b:Lw0/i6;

    .line 9
    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    if-eq v1, p0, :cond_0

    .line 14
    .line 15
    if-ne v1, v3, :cond_1

    .line 16
    .line 17
    :cond_0
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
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
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :try_start_1
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lw0/g6;->c:Lw0/h6;

    .line 38
    .line 39
    :try_start_2
    new-instance v1, Lw0/g6$a;

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    invoke-direct {v1, p1, v5}, Lw0/g6$a;-><init>(Lw0/h6;Lkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    iput v3, p0, Lw0/g6;->a:I

    .line 46
    .line 47
    const-wide/16 v5, 0x5dc

    .line 48
    .line 49
    invoke-static {v5, v6, v1, p0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    if-ne p0, v0, :cond_3

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_3
    :goto_0
    sget-object p0, LK/O0;->PreventUserInput:LK/O0;

    .line 57
    .line 58
    if-eq v2, p0, :cond_4

    .line 59
    .line 60
    invoke-virtual {v4}, Lw0/i6;->a()V

    .line 61
    .line 62
    .line 63
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :goto_1
    sget-object p1, LK/O0;->PreventUserInput:LK/O0;

    .line 67
    .line 68
    if-eq v2, p1, :cond_5

    .line 69
    .line 70
    invoke-virtual {v4}, Lw0/i6;->a()V

    .line 71
    .line 72
    .line 73
    :cond_5
    throw p0
.end method
