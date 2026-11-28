.class public final Lt7/h;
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
    c = "com.apple.android.music.collection2.composables.effects.RowRevealEffectKt$RowRevealEffect$1$1"
    f = "RowRevealEffect.kt"
    l = {
        0x3d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lt7/i;

.field public final synthetic c:LU4/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LU4/e<",
            "LD7/p;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:I

.field public final synthetic e:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:I

.field public final synthetic g:LU/L;

.field public final synthetic h:Lz0/t0;

.field public final synthetic j:Lz0/t0;


# direct methods
.method public constructor <init>(Lt7/i;LU4/e;ILz0/D1;ILU/L;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt7/h;->b:Lt7/i;

    .line 2
    .line 3
    iput-object p2, p0, Lt7/h;->c:LU4/e;

    .line 4
    .line 5
    iput p3, p0, Lt7/h;->d:I

    .line 6
    .line 7
    iput-object p4, p0, Lt7/h;->e:Lz0/D1;

    .line 8
    .line 9
    iput p5, p0, Lt7/h;->f:I

    .line 10
    .line 11
    iput-object p6, p0, Lt7/h;->g:LU/L;

    .line 12
    .line 13
    iput-object p7, p0, Lt7/h;->h:Lz0/t0;

    .line 14
    .line 15
    iput-object p8, p0, Lt7/h;->j:Lz0/t0;

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1, p9}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 10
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
    new-instance v0, Lt7/h;

    .line 2
    .line 3
    iget-object v7, p0, Lt7/h;->h:Lz0/t0;

    .line 4
    .line 5
    iget-object v8, p0, Lt7/h;->j:Lz0/t0;

    .line 6
    .line 7
    iget-object v1, p0, Lt7/h;->b:Lt7/i;

    .line 8
    .line 9
    iget-object v6, p0, Lt7/h;->g:LU/L;

    .line 10
    .line 11
    iget-object v2, p0, Lt7/h;->c:LU4/e;

    .line 12
    .line 13
    iget v3, p0, Lt7/h;->d:I

    .line 14
    .line 15
    iget-object v4, p0, Lt7/h;->e:Lz0/D1;

    .line 16
    .line 17
    iget v5, p0, Lt7/h;->f:I

    .line 18
    .line 19
    move-object v9, p2

    .line 20
    invoke-direct/range {v0 .. v9}, Lt7/h;-><init>(Lt7/i;LU4/e;ILz0/D1;ILU/L;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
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
    invoke-virtual {p0, p1, p2}, Lt7/h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lt7/h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lt7/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lt7/h;->a:I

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
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0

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
    iget-object v5, p0, Lt7/h;->b:Lt7/i;

    .line 26
    .line 27
    iget-boolean p1, v5, Lt7/i;->c:Z

    .line 28
    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    :try_start_1
    new-instance v3, Lt7/h$a;

    .line 35
    .line 36
    iget-object v4, p0, Lt7/h;->c:LU4/e;

    .line 37
    .line 38
    iget v6, p0, Lt7/h;->d:I

    .line 39
    .line 40
    iget-object v7, p0, Lt7/h;->e:Lz0/D1;

    .line 41
    .line 42
    iget v8, p0, Lt7/h;->f:I

    .line 43
    .line 44
    iget-object v9, p0, Lt7/h;->g:LU/L;

    .line 45
    .line 46
    iget-object v10, p0, Lt7/h;->h:Lz0/t0;

    .line 47
    .line 48
    const/4 v11, 0x0

    .line 49
    invoke-direct/range {v3 .. v11}, Lt7/h$a;-><init>(LU4/e;Lt7/i;ILz0/D1;ILU/L;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    iput v2, p0, Lt7/h;->a:I

    .line 53
    .line 54
    const-wide/16 v1, 0x1388

    .line 55
    .line 56
    invoke-static {v1, v2, v3, p0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_0

    .line 60
    if-ne p0, v0, :cond_3

    .line 61
    .line 62
    return-object v0

    .line 63
    :catch_0
    iget-object p0, p0, Lt7/h;->j:Lz0/t0;

    .line 64
    .line 65
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Loi/a;

    .line 70
    .line 71
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_3
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method
