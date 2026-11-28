.class public final Lmh/O;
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
    c = "dev.chrisbanes.haze.RenderScriptBlurEffect$drawEffect$2$2"
    f = "RenderScriptBlurEffect.kt"
    l = {
        0x60
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lmh/M;

.field public final synthetic c:LY0/e;

.field public final synthetic d:Lkotlin/jvm/internal/C;


# direct methods
.method public constructor <init>(Lmh/M;LY0/e;Lkotlin/jvm/internal/C;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lmh/M;",
            "LY0/e;",
            "Lkotlin/jvm/internal/C;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lmh/O;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lmh/O;->b:Lmh/M;

    .line 2
    .line 3
    iput-object p2, p0, Lmh/O;->c:LY0/e;

    .line 4
    .line 5
    iput-object p3, p0, Lmh/O;->d:Lkotlin/jvm/internal/C;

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
    new-instance p1, Lmh/O;

    .line 2
    .line 3
    iget-object v0, p0, Lmh/O;->c:LY0/e;

    .line 4
    .line 5
    iget-object v1, p0, Lmh/O;->d:Lkotlin/jvm/internal/C;

    .line 6
    .line 7
    iget-object p0, p0, Lmh/O;->b:Lmh/M;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lmh/O;-><init>(Lmh/M;LY0/e;Lkotlin/jvm/internal/C;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lmh/O;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lmh/O;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lmh/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lmh/O;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lmh/O;->c:LY0/e;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, p0, Lmh/O;->b:Lmh/M;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lmh/O;->d:Lkotlin/jvm/internal/C;

    .line 30
    .line 31
    iget p1, p1, Lkotlin/jvm/internal/C;->a:F

    .line 32
    .line 33
    iput v3, p0, Lmh/O;->a:I

    .line 34
    .line 35
    invoke-static {v4, v2, p1, p0}, Lmh/M;->c(Lmh/M;LY0/e;FLgi/c;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-ne p0, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    :goto_0
    sget-object p0, Lmh/M;->h:Lmh/M$a;

    .line 43
    .line 44
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    sget-object p0, Lp1/o0;->g:Lz0/E1;

    .line 48
    .line 49
    iget-object p1, v4, Lmh/M;->a:Lmh/k;

    .line 50
    .line 51
    invoke-static {p1, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, LV0/I;

    .line 56
    .line 57
    invoke-interface {p0, v2}, LV0/I;->a(LY0/e;)V

    .line 58
    .line 59
    .line 60
    iget-boolean p0, v4, Lmh/M;->f:Z

    .line 61
    .line 62
    if-eqz p0, :cond_3

    .line 63
    .line 64
    invoke-static {p1}, Lo1/s;->a(Lo1/r;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
