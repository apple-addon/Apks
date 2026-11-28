.class public final Landroidx/paging/G$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/G;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LQj/h<",
        "-",
        "Landroidx/paging/W<",
        "Ljava/lang/Object;",
        ">;>;",
        "Landroidx/paging/F$a<",
        "Ljava/lang/Object;",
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
    c = "androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1"
    f = "PageFetcher.kt"
    l = {
        0x69
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LQj/h;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Landroidx/paging/F;


# direct methods
.method public constructor <init>(Landroidx/paging/F;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/G$e;->d:Landroidx/paging/F;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    new-instance v0, Landroidx/paging/G$e;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/paging/G$e;->d:Landroidx/paging/F;

    .line 8
    .line 9
    invoke-direct {v0, p0, p3}, Landroidx/paging/G$e;-><init>(Landroidx/paging/F;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Landroidx/paging/G$e;->b:LQj/h;

    .line 13
    .line 14
    iput-object p2, v0, Landroidx/paging/G$e;->c:Ljava/lang/Object;

    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroidx/paging/G$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/paging/G$e;->a:I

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
    iget-object p1, p0, Landroidx/paging/G$e;->b:LQj/h;

    .line 26
    .line 27
    iget-object v1, p0, Landroidx/paging/G$e;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Landroidx/paging/F$a;

    .line 30
    .line 31
    iget-object v3, v1, Landroidx/paging/F$a;->a:Landroidx/paging/H;

    .line 32
    .line 33
    iget-object v4, p0, Landroidx/paging/G$e;->d:Landroidx/paging/F;

    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    new-instance v5, Landroidx/paging/G$c;

    .line 39
    .line 40
    const/4 v6, 0x2

    .line 41
    const/4 v7, 0x0

    .line 42
    invoke-direct {v5, v6, v7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    new-instance v6, LQj/b0;

    .line 46
    .line 47
    iget-object v3, v3, Landroidx/paging/H;->j:LQj/y;

    .line 48
    .line 49
    invoke-direct {v6, v3, v5}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 50
    .line 51
    .line 52
    new-instance v3, Landroidx/paging/W;

    .line 53
    .line 54
    new-instance v5, Landroidx/paging/F$c;

    .line 55
    .line 56
    iget-object v7, v4, Landroidx/paging/F;->d:LE8/h;

    .line 57
    .line 58
    invoke-direct {v5, v4, v7}, Landroidx/paging/F$c;-><init>(Landroidx/paging/F;LE8/h;)V

    .line 59
    .line 60
    .line 61
    new-instance v4, Landroidx/paging/F$b;

    .line 62
    .line 63
    iget-object v1, v1, Landroidx/paging/F$a;->a:Landroidx/paging/H;

    .line 64
    .line 65
    invoke-direct {v4, v1}, Landroidx/paging/F$b;-><init>(Landroidx/paging/H;)V

    .line 66
    .line 67
    .line 68
    sget-object v1, LT4/c0;->a:LT4/c0;

    .line 69
    .line 70
    invoke-direct {v3, v6, v5, v4, v1}, Landroidx/paging/W;-><init>(LQj/g;Landroidx/paging/F$c;Landroidx/paging/F$b;Loi/a;)V

    .line 71
    .line 72
    .line 73
    iput v2, p0, Landroidx/paging/G$e;->a:I

    .line 74
    .line 75
    invoke-interface {p1, v3, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, v0, :cond_2

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0
.end method
