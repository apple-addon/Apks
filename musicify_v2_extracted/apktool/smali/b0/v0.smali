.class public final Lb0/v0;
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
    c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1"
    f = "CoreTextField.kt"
    l = {
        0x16f
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lb0/U0;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:LE1/N;

.field public final synthetic e:Lp0/p0;

.field public final synthetic f:LE1/q;


# direct methods
.method public constructor <init>(Lb0/U0;Lz0/t0;LE1/N;Lp0/p0;LE1/q;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb0/v0;->b:Lb0/U0;

    .line 2
    .line 3
    iput-object p2, p0, Lb0/v0;->c:Lz0/t0;

    .line 4
    .line 5
    iput-object p3, p0, Lb0/v0;->d:LE1/N;

    .line 6
    .line 7
    iput-object p4, p0, Lb0/v0;->e:Lp0/p0;

    .line 8
    .line 9
    iput-object p5, p0, Lb0/v0;->f:LE1/q;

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
    new-instance v0, Lb0/v0;

    .line 2
    .line 3
    iget-object v4, p0, Lb0/v0;->e:Lp0/p0;

    .line 4
    .line 5
    iget-object v1, p0, Lb0/v0;->b:Lb0/U0;

    .line 6
    .line 7
    iget-object v2, p0, Lb0/v0;->c:Lz0/t0;

    .line 8
    .line 9
    iget-object v3, p0, Lb0/v0;->d:LE1/N;

    .line 10
    .line 11
    iget-object v5, p0, Lb0/v0;->f:LE1/q;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lb0/v0;-><init>(Lb0/U0;Lz0/t0;LE1/N;Lp0/p0;LE1/q;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lb0/v0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lb0/v0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lb0/v0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lb0/v0;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lb0/v0;->b:Lb0/U0;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :try_start_1
    iget-object p1, p0, Lb0/v0;->c:Lz0/t0;

    .line 30
    .line 31
    new-instance v1, Lb0/u0;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-direct {v1, p1, v4}, Lb0/u0;-><init>(Lz0/t0;I)V

    .line 35
    .line 36
    .line 37
    invoke-static {v1}, LC4/f;->l(Loi/a;)LQj/m0;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v1, Lb0/v0$a;

    .line 42
    .line 43
    iget-object v4, p0, Lb0/v0;->d:LE1/N;

    .line 44
    .line 45
    iget-object v5, p0, Lb0/v0;->e:Lp0/p0;

    .line 46
    .line 47
    iget-object v6, p0, Lb0/v0;->f:LE1/q;

    .line 48
    .line 49
    invoke-direct {v1, v2, v4, v5, v6}, Lb0/v0$a;-><init>(Lb0/U0;LE1/N;Lp0/p0;LE1/q;)V

    .line 50
    .line 51
    .line 52
    iput v3, p0, Lb0/v0;->a:I

    .line 53
    .line 54
    invoke-virtual {p1, v1, p0}, LQj/a;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    if-ne p0, v0, :cond_2

    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_2
    :goto_0
    invoke-static {v2}, Lb0/B0;->e(Lb0/U0;)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :goto_1
    invoke-static {v2}, Lb0/B0;->e(Lb0/U0;)V

    .line 68
    .line 69
    .line 70
    throw p0
.end method
