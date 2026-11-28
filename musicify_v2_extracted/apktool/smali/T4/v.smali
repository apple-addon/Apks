.class public final LT4/v;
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
        "Ljava/lang/Object;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.FlowExtKt$simpleScan$1"
    f = "FlowExt.kt"
    l = {
        0x36,
        0x37
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/F;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LQj/y;

.field public final synthetic e:Landroidx/paging/G$b;


# direct methods
.method public constructor <init>(LQj/y;Landroidx/paging/G$b;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT4/v;->d:LQj/y;

    .line 2
    .line 3
    iput-object p2, p0, LT4/v;->e:Landroidx/paging/G$b;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance v0, LT4/v;

    .line 2
    .line 3
    iget-object v1, p0, LT4/v;->d:LQj/y;

    .line 4
    .line 5
    iget-object p0, p0, LT4/v;->e:Landroidx/paging/G$b;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, LT4/v;-><init>(LQj/y;Landroidx/paging/G$b;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LT4/v;->c:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LT4/v;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LT4/v;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LT4/v;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LT4/v;->b:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v4, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    iget-object v1, p0, LT4/v;->a:Lkotlin/jvm/internal/F;

    .line 27
    .line 28
    iget-object v4, p0, LT4/v;->c:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v4, LQj/h;

    .line 31
    .line 32
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LT4/v;->c:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, LQj/h;

    .line 42
    .line 43
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 44
    .line 45
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v2, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 49
    .line 50
    iput-object p1, p0, LT4/v;->c:Ljava/lang/Object;

    .line 51
    .line 52
    iput-object v1, p0, LT4/v;->a:Lkotlin/jvm/internal/F;

    .line 53
    .line 54
    iput v4, p0, LT4/v;->b:I

    .line 55
    .line 56
    invoke-interface {p1, v2, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    if-ne v4, v0, :cond_3

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    move-object v4, p1

    .line 64
    :goto_0
    new-instance p1, LT4/v$a;

    .line 65
    .line 66
    iget-object v5, p0, LT4/v;->e:Landroidx/paging/G$b;

    .line 67
    .line 68
    invoke-direct {p1, v1, v5, v4}, LT4/v$a;-><init>(Lkotlin/jvm/internal/F;Landroidx/paging/G$b;LQj/h;)V

    .line 69
    .line 70
    .line 71
    iput-object v2, p0, LT4/v;->c:Ljava/lang/Object;

    .line 72
    .line 73
    iput-object v2, p0, LT4/v;->a:Lkotlin/jvm/internal/F;

    .line 74
    .line 75
    iput v3, p0, LT4/v;->b:I

    .line 76
    .line 77
    iget-object v1, p0, LT4/v;->d:LQj/y;

    .line 78
    .line 79
    invoke-virtual {v1, p1, p0}, LQj/y;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    if-ne p0, v0, :cond_4

    .line 84
    .line 85
    :goto_1
    return-object v0

    .line 86
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0
.end method
