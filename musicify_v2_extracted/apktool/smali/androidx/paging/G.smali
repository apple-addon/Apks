.class public final Landroidx/paging/G;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LT4/p0<",
        "Landroidx/paging/W<",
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
    c = "androidx.paging.PageFetcher$flow$1"
    f = "PageFetcher.kt"
    l = {
        0x88
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroidx/paging/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/F<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/F;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/G;->c:Landroidx/paging/F;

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
    new-instance v0, Landroidx/paging/G;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/paging/G;->c:Landroidx/paging/F;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Landroidx/paging/G;-><init>(Landroidx/paging/F;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Landroidx/paging/G;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LT4/p0;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/paging/G;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/paging/G;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/paging/G;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/paging/G;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Landroidx/paging/G;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LT4/p0;

    .line 28
    .line 29
    iget-object v1, p0, Landroidx/paging/G;->c:Landroidx/paging/F;

    .line 30
    .line 31
    iget-object v3, v1, Landroidx/paging/F;->c:LE8/h;

    .line 32
    .line 33
    iget-object v3, v3, LE8/h;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v3, LT4/q;

    .line 36
    .line 37
    new-instance v4, Landroidx/paging/G$a;

    .line 38
    .line 39
    const/4 v5, 0x2

    .line 40
    const/4 v6, 0x0

    .line 41
    invoke-direct {v4, v5, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    new-instance v5, LQj/y;

    .line 45
    .line 46
    invoke-direct {v5, v3, v4}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 47
    .line 48
    .line 49
    new-instance v3, Landroidx/paging/G$b;

    .line 50
    .line 51
    invoke-direct {v3, v1, v6}, Landroidx/paging/G$b;-><init>(Landroidx/paging/F;Lkotlin/coroutines/Continuation;)V

    .line 52
    .line 53
    .line 54
    new-instance v4, LT4/v;

    .line 55
    .line 56
    invoke-direct {v4, v5, v3, v6}, LT4/v;-><init>(LQj/y;Landroidx/paging/G$b;Lkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    new-instance v3, LQj/m0;

    .line 60
    .line 61
    invoke-direct {v3, v4}, LQj/m0;-><init>(Loi/p;)V

    .line 62
    .line 63
    .line 64
    new-instance v4, LQj/a0;

    .line 65
    .line 66
    invoke-direct {v4, v3}, LQj/a0;-><init>(LQj/g;)V

    .line 67
    .line 68
    .line 69
    new-instance v3, Landroidx/paging/G$e;

    .line 70
    .line 71
    invoke-direct {v3, v1, v6}, Landroidx/paging/G$e;-><init>(Landroidx/paging/F;Lkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    new-instance v1, LT4/w;

    .line 75
    .line 76
    invoke-direct {v1, v4, v3, v6}, LT4/w;-><init>(LQj/g;Loi/q;Lkotlin/coroutines/Continuation;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v1}, LT4/o0;->a(Loi/p;)LQj/g;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v3, Landroidx/paging/G$d;

    .line 84
    .line 85
    invoke-direct {v3, p1}, Landroidx/paging/G$d;-><init>(LT4/p0;)V

    .line 86
    .line 87
    .line 88
    iput v2, p0, Landroidx/paging/G;->a:I

    .line 89
    .line 90
    invoke-interface {v1, v3, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-ne p0, v0, :cond_2

    .line 95
    .line 96
    return-object v0

    .line 97
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method
