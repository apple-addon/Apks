.class public final LH/Z0;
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
    c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1"
    f = "AnimationModifier.kt"
    l = {
        0xf2
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LH/Y0$a;

.field public final synthetic c:J

.field public final synthetic d:LH/Y0;


# direct methods
.method public constructor <init>(LH/Y0$a;JLH/Y0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/Y0$a;",
            "J",
            "LH/Y0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LH/Z0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/Z0;->b:LH/Y0$a;

    .line 2
    .line 3
    iput-wide p2, p0, LH/Z0;->c:J

    .line 4
    .line 5
    iput-object p4, p0, LH/Z0;->d:LH/Y0;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance v0, LH/Z0;

    .line 2
    .line 3
    iget-wide v2, p0, LH/Z0;->c:J

    .line 4
    .line 5
    iget-object v4, p0, LH/Z0;->d:LH/Y0;

    .line 6
    .line 7
    iget-object v1, p0, LH/Z0;->b:LH/Y0$a;

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, LH/Z0;-><init>(LH/Y0$a;JLH/Y0;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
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
    invoke-virtual {p0, p1, p2}, LH/Z0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LH/Z0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LH/Z0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LH/Z0;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LH/Z0;->b:LH/Y0$a;

    .line 6
    .line 7
    iget-object v3, p0, LH/Z0;->d:LH/Y0;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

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
    new-instance v5, LO1/l;

    .line 30
    .line 31
    iget-wide v6, p0, LH/Z0;->c:J

    .line 32
    .line 33
    invoke-direct {v5, v6, v7}, LO1/l;-><init>(J)V

    .line 34
    .line 35
    .line 36
    iget-object v6, v3, LH/Y0;->L:LI/l;

    .line 37
    .line 38
    iput v4, p0, LH/Z0;->a:I

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    const/16 v9, 0xc

    .line 42
    .line 43
    iget-object v4, v2, LH/Y0$a;->a:LI/c;

    .line 44
    .line 45
    move-object v8, p0

    .line 46
    invoke-static/range {v4 .. v9}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-ne p1, v0, :cond_2

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    :goto_0
    check-cast p1, LI/j;

    .line 54
    .line 55
    iget-object p0, p1, LI/j;->b:LI/i;

    .line 56
    .line 57
    sget-object p1, LI/i;->Finished:LI/i;

    .line 58
    .line 59
    if-ne p0, p1, :cond_3

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0
.end method
