.class public final Landroidx/paging/L;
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
    c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$2"
    f = "PageFetcherSnapshot.kt"
    l = {
        0x286,
        0xe9
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Landroidx/paging/N$a;

.field public b:LZj/c;

.field public c:Landroidx/paging/H;

.field public d:I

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
            "Landroidx/paging/L;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/L;->e:Landroidx/paging/H;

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
    new-instance p1, Landroidx/paging/L;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/paging/L;->e:Landroidx/paging/H;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Landroidx/paging/L;-><init>(Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/L;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/paging/L;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/paging/L;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/paging/L;->d:I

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
    iget-object v1, p0, Landroidx/paging/L;->c:Landroidx/paging/H;

    .line 26
    .line 27
    iget-object v3, p0, Landroidx/paging/L;->b:LZj/c;

    .line 28
    .line 29
    iget-object v4, p0, Landroidx/paging/L;->a:Landroidx/paging/N$a;

    .line 30
    .line 31
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Landroidx/paging/L;->e:Landroidx/paging/H;

    .line 39
    .line 40
    iget-object v4, v1, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 41
    .line 42
    iget-object p1, v4, Landroidx/paging/N$a;->a:LZj/c;

    .line 43
    .line 44
    iput-object v4, p0, Landroidx/paging/L;->a:Landroidx/paging/N$a;

    .line 45
    .line 46
    iput-object p1, p0, Landroidx/paging/L;->b:LZj/c;

    .line 47
    .line 48
    iput-object v1, p0, Landroidx/paging/L;->c:Landroidx/paging/H;

    .line 49
    .line 50
    iput v3, p0, Landroidx/paging/L;->d:I

    .line 51
    .line 52
    invoke-virtual {p1, p0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    if-ne v3, v0, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    move-object v3, p1

    .line 60
    :goto_0
    const/4 p1, 0x0

    .line 61
    :try_start_0
    iget-object v4, v4, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 62
    .line 63
    iget-object v5, v4, Landroidx/paging/N;->i:LPj/c;

    .line 64
    .line 65
    invoke-static {v5}, Lcom/apple/android/music/library3/Q0;->m(LPj/c;)LQj/c;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    new-instance v6, LT4/U;

    .line 70
    .line 71
    invoke-direct {v6, v4, p1}, LT4/U;-><init>(Landroidx/paging/N;Lkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    new-instance v4, LQj/y;

    .line 75
    .line 76
    invoke-direct {v4, v5, v6}, LQj/y;-><init>(LQj/g;Loi/p;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    .line 79
    invoke-interface {v3, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    sget-object v3, LT4/D;->PREPEND:LT4/D;

    .line 83
    .line 84
    iput-object p1, p0, Landroidx/paging/L;->a:Landroidx/paging/N$a;

    .line 85
    .line 86
    iput-object p1, p0, Landroidx/paging/L;->b:LZj/c;

    .line 87
    .line 88
    iput-object p1, p0, Landroidx/paging/L;->c:Landroidx/paging/H;

    .line 89
    .line 90
    iput v2, p0, Landroidx/paging/L;->d:I

    .line 91
    .line 92
    invoke-static {v1, v4, v3, p0}, Landroidx/paging/H;->a(Landroidx/paging/H;LQj/y;LT4/D;Lgi/i;)Ljava/lang/Object;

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
