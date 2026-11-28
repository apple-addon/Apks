.class public final Landroidx/paging/t;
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
    c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1"
    f = "LegacyPageFetcher.jvm.kt"
    l = {
        0x35
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroidx/paging/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/r<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Landroidx/paging/b0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/b0$a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LT4/D;


# direct methods
.method public constructor <init>(Landroidx/paging/r;Landroidx/paging/b0$a;LT4/D;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/paging/b0$a<",
            "Ljava/lang/Object;",
            ">;",
            "LT4/D;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/t;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/t;->c:Landroidx/paging/r;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/paging/t;->d:Landroidx/paging/b0$a;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/paging/t;->e:LT4/D;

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
    .locals 3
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
    new-instance v0, Landroidx/paging/t;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/paging/t;->d:Landroidx/paging/b0$a;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/paging/t;->e:LT4/D;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/paging/t;->c:Landroidx/paging/r;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Landroidx/paging/t;-><init>(Landroidx/paging/r;Landroidx/paging/b0$a;LT4/D;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Landroidx/paging/t;->b:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/t;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/paging/t;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/paging/t;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/paging/t;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Landroidx/paging/t;->c:Landroidx/paging/r;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Landroidx/paging/t;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, LNj/G;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Landroidx/paging/t;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LNj/G;

    .line 34
    .line 35
    iget-object v1, v3, Landroidx/paging/r;->c:Landroidx/paging/b0;

    .line 36
    .line 37
    iput-object p1, p0, Landroidx/paging/t;->b:Ljava/lang/Object;

    .line 38
    .line 39
    iput v2, p0, Landroidx/paging/t;->a:I

    .line 40
    .line 41
    iget-object v4, p0, Landroidx/paging/t;->d:Landroidx/paging/b0$a;

    .line 42
    .line 43
    invoke-virtual {v1, v4, p0}, Landroidx/paging/b0;->d(Landroidx/paging/b0$a;Lgi/c;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-ne v1, v0, :cond_2

    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_2
    move-object v0, p1

    .line 51
    move-object p1, v1

    .line 52
    :goto_0
    check-cast p1, Landroidx/paging/b0$b;

    .line 53
    .line 54
    iget-object v1, v3, Landroidx/paging/r;->c:Landroidx/paging/b0;

    .line 55
    .line 56
    iget-object v1, v1, Landroidx/paging/b0;->a:LT4/A;

    .line 57
    .line 58
    iget-boolean v1, v1, LT4/A;->e:Z

    .line 59
    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    iget-object p0, v3, Landroidx/paging/r;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 63
    .line 64
    invoke-virtual {p0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0

    .line 70
    :cond_3
    new-instance v1, Landroidx/paging/t$a;

    .line 71
    .line 72
    iget-object p0, p0, Landroidx/paging/t;->e:LT4/D;

    .line 73
    .line 74
    const/4 v2, 0x0

    .line 75
    invoke-direct {v1, p1, v3, p0, v2}, Landroidx/paging/t$a;-><init>(Landroidx/paging/b0$b;Landroidx/paging/r;LT4/D;Lkotlin/coroutines/Continuation;)V

    .line 76
    .line 77
    .line 78
    const/4 p0, 0x2

    .line 79
    iget-object p1, v3, Landroidx/paging/r;->d:LNj/C;

    .line 80
    .line 81
    invoke-static {v0, p1, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 82
    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0
.end method
