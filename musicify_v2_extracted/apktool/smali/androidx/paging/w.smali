.class public final Landroidx/paging/w;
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
        "Landroidx/paging/b0$b$b<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.LegacyPagingSource$load$2"
    f = "LegacyPagingSource.jvm.kt"
    l = {
        0x6e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Landroidx/paging/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/u<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Landroidx/paging/h$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/h$e<",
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


# direct methods
.method public constructor <init>(Landroidx/paging/u;Landroidx/paging/h$e;Landroidx/paging/b0$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/u<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/paging/h$e<",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/paging/b0$a<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/w;->b:Landroidx/paging/u;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/paging/w;->c:Landroidx/paging/h$e;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/paging/w;->d:Landroidx/paging/b0$a;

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
    new-instance p1, Landroidx/paging/w;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/paging/w;->c:Landroidx/paging/h$e;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/paging/w;->d:Landroidx/paging/b0$a;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/paging/w;->b:Landroidx/paging/u;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Landroidx/paging/w;-><init>(Landroidx/paging/u;Landroidx/paging/h$e;Landroidx/paging/b0$a;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/w;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/paging/w;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/paging/w;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/paging/w;->a:I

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
    iget-object p1, p0, Landroidx/paging/w;->b:Landroidx/paging/u;

    .line 26
    .line 27
    iget-object p1, p1, Landroidx/paging/u;->c:Landroidx/paging/h;

    .line 28
    .line 29
    iput v2, p0, Landroidx/paging/w;->a:I

    .line 30
    .line 31
    iget-object v1, p0, Landroidx/paging/w;->c:Landroidx/paging/h$e;

    .line 32
    .line 33
    invoke-virtual {p1, v1, p0}, Landroidx/paging/h;->e(Landroidx/paging/h$e;Lgi/c;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    check-cast p1, Landroidx/paging/h$a;

    .line 41
    .line 42
    new-instance v0, Landroidx/paging/b0$b$b;

    .line 43
    .line 44
    iget-object v1, p1, Landroidx/paging/h$a;->a:Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    iget-object p0, p0, Landroidx/paging/w;->d:Landroidx/paging/b0$a;

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    instance-of v2, p0, Landroidx/paging/b0$a$b;

    .line 56
    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    move-object v2, v3

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    iget-object v2, p1, Landroidx/paging/h$a;->b:Ljava/lang/Integer;

    .line 62
    .line 63
    :goto_1
    iget-object v4, p1, Landroidx/paging/h$a;->a:Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_4

    .line 70
    .line 71
    instance-of p0, p0, Landroidx/paging/b0$a$a;

    .line 72
    .line 73
    if-eqz p0, :cond_4

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_4
    iget-object v3, p1, Landroidx/paging/h$a;->c:Ljava/lang/Integer;

    .line 77
    .line 78
    :goto_2
    iget v4, p1, Landroidx/paging/h$a;->d:I

    .line 79
    .line 80
    iget v5, p1, Landroidx/paging/h$a;->e:I

    .line 81
    .line 82
    invoke-direct/range {v0 .. v5}, Landroidx/paging/b0$b$b;-><init>(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 83
    .line 84
    .line 85
    return-object v0
.end method
