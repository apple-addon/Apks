.class public final Lw0/X3;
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
    c = "androidx.compose.material3.SelectableChipElevation$animateElevation$2$1"
    f = "Chip.kt"
    l = {
        0xa02,
        0xa04
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "LO1/f;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:F

.field public final synthetic d:Z

.field public final synthetic e:LQ/j;

.field public final synthetic f:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LQ/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/c;FZLQ/j;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/c<",
            "LO1/f;",
            "LI/o;",
            ">;FZ",
            "LQ/j;",
            "Lz0/t0<",
            "LQ/j;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw0/X3;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw0/X3;->b:LI/c;

    .line 2
    .line 3
    iput p2, p0, Lw0/X3;->c:F

    .line 4
    .line 5
    iput-boolean p3, p0, Lw0/X3;->d:Z

    .line 6
    .line 7
    iput-object p4, p0, Lw0/X3;->e:LQ/j;

    .line 8
    .line 9
    iput-object p5, p0, Lw0/X3;->f:Lz0/t0;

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
    new-instance v0, Lw0/X3;

    .line 2
    .line 3
    iget-object v4, p0, Lw0/X3;->e:LQ/j;

    .line 4
    .line 5
    iget-object v5, p0, Lw0/X3;->f:Lz0/t0;

    .line 6
    .line 7
    iget-object v1, p0, Lw0/X3;->b:LI/c;

    .line 8
    .line 9
    iget v2, p0, Lw0/X3;->c:F

    .line 10
    .line 11
    iget-boolean v3, p0, Lw0/X3;->d:Z

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lw0/X3;-><init>(LI/c;FZLQ/j;Lz0/t0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lw0/X3;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lw0/X3;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lw0/X3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lw0/X3;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lw0/X3;->e:LQ/j;

    .line 6
    .line 7
    iget-object v3, p0, Lw0/X3;->f:Lz0/t0;

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    if-eq v1, v5, :cond_1

    .line 14
    .line 15
    if-ne v1, v4, :cond_0

    .line 16
    .line 17
    goto :goto_0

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
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lw0/X3;->b:LI/c;

    .line 34
    .line 35
    iget-object v1, p1, LI/c;->e:Lz0/C0;

    .line 36
    .line 37
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, LO1/f;

    .line 42
    .line 43
    iget v1, v1, LO1/f;->a:F

    .line 44
    .line 45
    iget v6, p0, Lw0/X3;->c:F

    .line 46
    .line 47
    invoke-static {v1, v6}, LO1/f;->e(FF)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_5

    .line 52
    .line 53
    iget-boolean v1, p0, Lw0/X3;->d:Z

    .line 54
    .line 55
    if-nez v1, :cond_3

    .line 56
    .line 57
    new-instance v1, LO1/f;

    .line 58
    .line 59
    invoke-direct {v1, v6}, LO1/f;-><init>(F)V

    .line 60
    .line 61
    .line 62
    iput v5, p0, Lw0/X3;->a:I

    .line 63
    .line 64
    invoke-virtual {p1, v1, p0}, LI/c;->e(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    if-ne p0, v0, :cond_4

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, LQ/j;

    .line 76
    .line 77
    iput v4, p0, Lw0/X3;->a:I

    .line 78
    .line 79
    invoke-static {p1, v6, v1, v2, p0}, Lx0/Z;->a(LI/c;FLQ/j;LQ/j;Lgi/i;)Ljava/lang/Object;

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
    invoke-interface {v3, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0
.end method
