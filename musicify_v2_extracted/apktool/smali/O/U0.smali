.class public final LO/U0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LO/B0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2"
    f = "Scrollable.kt"
    l = {
        0x45f
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LO/m1;

.field public final synthetic d:J

.field public final synthetic e:Lkotlin/jvm/internal/C;


# direct methods
.method public constructor <init>(LO/m1;JLkotlin/jvm/internal/C;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/m1;",
            "J",
            "Lkotlin/jvm/internal/C;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/U0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/U0;->c:LO/m1;

    .line 2
    .line 3
    iput-wide p2, p0, LO/U0;->d:J

    .line 4
    .line 5
    iput-object p4, p0, LO/U0;->e:Lkotlin/jvm/internal/C;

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
    new-instance v0, LO/U0;

    .line 2
    .line 3
    iget-wide v2, p0, LO/U0;->d:J

    .line 4
    .line 5
    iget-object v4, p0, LO/U0;->e:Lkotlin/jvm/internal/C;

    .line 6
    .line 7
    iget-object v1, p0, LO/U0;->c:LO/m1;

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, LO/U0;-><init>(LO/m1;JLkotlin/jvm/internal/C;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, v0, LO/U0;->b:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO/B0;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LO/U0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/U0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/U0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LO/U0;->a:I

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
    iget-object p1, p0, LO/U0;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LO/B0;

    .line 28
    .line 29
    iget-object v1, p0, LO/U0;->c:LO/m1;

    .line 30
    .line 31
    iget-wide v3, p0, LO/U0;->d:J

    .line 32
    .line 33
    invoke-virtual {v1, v3, v4}, LO/m1;->g(J)F

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    new-instance v8, LO/T0;

    .line 38
    .line 39
    iget-object v3, p0, LO/U0;->e:Lkotlin/jvm/internal/C;

    .line 40
    .line 41
    invoke-direct {v8, v3, v1, p1}, LO/T0;-><init>(Lkotlin/jvm/internal/C;LO/m1;LO/B0;)V

    .line 42
    .line 43
    .line 44
    iput v2, p0, LO/U0;->a:I

    .line 45
    .line 46
    const/4 v7, 0x0

    .line 47
    const/16 v10, 0xc

    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    move-object v9, p0

    .line 51
    invoke-static/range {v5 .. v10}, LI/v0;->c(FFLI/l;Loi/p;Lgi/i;I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-ne p0, v0, :cond_2

    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0
.end method
