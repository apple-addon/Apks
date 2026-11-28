.class public final Landroidx/paging/K;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Landroidx/paging/C<",
        "Ljava/lang/Object;",
        ">;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$2"
    f = "PageFetcherSnapshot.kt"
    l = {
        0x286,
        0xb3
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LZj/c;

.field public b:LQj/h;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Landroidx/paging/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/H<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/H<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/K;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/K;->e:Landroidx/paging/H;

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
    .locals 1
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
    new-instance v0, Landroidx/paging/K;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/paging/K;->e:Landroidx/paging/H;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Landroidx/paging/K;-><init>(Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Landroidx/paging/K;->d:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/paging/K;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/paging/K;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/paging/K;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/paging/K;->c:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    iget-object v1, p0, Landroidx/paging/K;->b:LQj/h;

    .line 26
    .line 27
    iget-object v3, p0, Landroidx/paging/K;->a:LZj/c;

    .line 28
    .line 29
    iget-object v4, p0, Landroidx/paging/K;->d:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v4, Landroidx/paging/N$a;

    .line 32
    .line 33
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Landroidx/paging/K;->d:Ljava/lang/Object;

    .line 41
    .line 42
    move-object v1, p1

    .line 43
    check-cast v1, LQj/h;

    .line 44
    .line 45
    iget-object p1, p0, Landroidx/paging/K;->e:Landroidx/paging/H;

    .line 46
    .line 47
    iget-object v4, p1, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 48
    .line 49
    iget-object p1, v4, Landroidx/paging/N$a;->a:LZj/c;

    .line 50
    .line 51
    iput-object v4, p0, Landroidx/paging/K;->d:Ljava/lang/Object;

    .line 52
    .line 53
    iput-object p1, p0, Landroidx/paging/K;->a:LZj/c;

    .line 54
    .line 55
    iput-object v1, p0, Landroidx/paging/K;->b:LQj/h;

    .line 56
    .line 57
    iput v3, p0, Landroidx/paging/K;->c:I

    .line 58
    .line 59
    invoke-virtual {p1, p0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    if-ne v3, v0, :cond_3

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move-object v3, p1

    .line 67
    :goto_0
    const/4 p1, 0x0

    .line 68
    :try_start_0
    iget-object v4, v4, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 69
    .line 70
    iget-object v4, v4, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 71
    .line 72
    invoke-virtual {v4}, Landroidx/paging/B;->d()Landroidx/paging/y;

    .line 73
    .line 74
    .line 75
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    invoke-interface {v3, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    new-instance v3, Landroidx/paging/C$c;

    .line 80
    .line 81
    invoke-direct {v3, v4, p1}, Landroidx/paging/C$c;-><init>(Landroidx/paging/y;Landroidx/paging/y;)V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, Landroidx/paging/K;->d:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object p1, p0, Landroidx/paging/K;->a:LZj/c;

    .line 87
    .line 88
    iput-object p1, p0, Landroidx/paging/K;->b:LQj/h;

    .line 89
    .line 90
    iput v2, p0, Landroidx/paging/K;->c:I

    .line 91
    .line 92
    invoke-interface {v1, v3, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-ne p0, v0, :cond_4

    .line 97
    .line 98
    :goto_1
    return-object v0

    .line 99
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0

    .line 102
    :catchall_0
    move-exception p0

    .line 103
    invoke-interface {v3, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    throw p0
.end method
