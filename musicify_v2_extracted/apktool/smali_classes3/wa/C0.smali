.class public final Lwa/C0;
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
    c = "com.apple.android.music.replayinapp.ReplayUtil$transformTopBackgroundShaderOnListScroll$1$1"
    f = "ReplayUtil.kt"
    l = {
        0xf7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LU/L;

.field public final synthetic c:Lz0/r0;

.field public final synthetic d:Lz0/q0;

.field public final synthetic e:Lz0/q0;


# direct methods
.method public constructor <init>(LU/L;Lz0/r0;Lz0/q0;Lz0/q0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwa/C0;->b:LU/L;

    .line 2
    .line 3
    iput-object p2, p0, Lwa/C0;->c:Lz0/r0;

    .line 4
    .line 5
    iput-object p3, p0, Lwa/C0;->d:Lz0/q0;

    .line 6
    .line 7
    iput-object p4, p0, Lwa/C0;->e:Lz0/q0;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lwa/C0;

    .line 2
    .line 3
    iget-object v3, p0, Lwa/C0;->d:Lz0/q0;

    .line 4
    .line 5
    iget-object v4, p0, Lwa/C0;->e:Lz0/q0;

    .line 6
    .line 7
    iget-object v1, p0, Lwa/C0;->b:LU/L;

    .line 8
    .line 9
    iget-object v2, p0, Lwa/C0;->c:Lz0/r0;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lwa/C0;-><init>(LU/L;Lz0/r0;Lz0/q0;Lz0/q0;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lwa/C0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lwa/C0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lwa/C0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lwa/C0;->a:I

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
    goto :goto_1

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
    new-instance p1, Lb9/e0;

    .line 26
    .line 27
    iget-object v1, p0, Lwa/C0;->b:LU/L;

    .line 28
    .line 29
    iget-object v3, p0, Lwa/C0;->c:Lz0/r0;

    .line 30
    .line 31
    const/4 v4, 0x1

    .line 32
    invoke-direct {p1, v1, v3, v4}, Lb9/e0;-><init>(Ljava/lang/Object;Lz0/t0;I)V

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, LC4/f;->l(Loi/a;)LQj/m0;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v1, Lwa/C0$a;

    .line 40
    .line 41
    iget-object v3, p0, Lwa/C0;->d:Lz0/q0;

    .line 42
    .line 43
    iget-object v4, p0, Lwa/C0;->e:Lz0/q0;

    .line 44
    .line 45
    invoke-direct {v1, v3, v4}, Lwa/C0$a;-><init>(Lz0/q0;Lz0/q0;)V

    .line 46
    .line 47
    .line 48
    iput v2, p0, Lwa/C0;->a:I

    .line 49
    .line 50
    new-instance v2, Lwa/D0;

    .line 51
    .line 52
    invoke-direct {v2, v1}, Lwa/D0;-><init>(LQj/h;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v2, p0}, LQj/a;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-ne p0, v0, :cond_2

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    :goto_0
    if-ne p0, v0, :cond_3

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
