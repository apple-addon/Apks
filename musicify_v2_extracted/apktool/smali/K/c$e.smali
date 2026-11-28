.class public final LK/c$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK/c;->z2(JZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$1"
    f = "Clickable.kt"
    l = {
        0x685,
        0x68a,
        0x68b
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LQ/m$c;

.field public b:I

.field public final synthetic c:LNj/J0;

.field public final synthetic d:J

.field public final synthetic e:LQ/k;


# direct methods
.method public constructor <init>(LNj/J0;JLQ/k;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK/c$e;->c:LNj/J0;

    .line 2
    .line 3
    iput-wide p2, p0, LK/c$e;->d:J

    .line 4
    .line 5
    iput-object p4, p0, LK/c$e;->e:LQ/k;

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
    new-instance v0, LK/c$e;

    .line 2
    .line 3
    iget-object v4, p0, LK/c$e;->e:LQ/k;

    .line 4
    .line 5
    iget-object v1, p0, LK/c$e;->c:LNj/J0;

    .line 6
    .line 7
    iget-wide v2, p0, LK/c$e;->d:J

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, LK/c$e;-><init>(LNj/J0;JLQ/k;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LK/c$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LK/c$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LK/c$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LK/c$e;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LK/c$e;->e:LQ/k;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    if-eq v1, v5, :cond_2

    .line 13
    .line 14
    if-eq v1, v4, :cond_1

    .line 15
    .line 16
    if-ne v1, v3, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_3

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget-object v1, p0, LK/c$e;->a:LQ/m$c;

    .line 31
    .line 32
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iput v5, p0, LK/c$e;->b:I

    .line 44
    .line 45
    iget-object p1, p0, LK/c$e;->c:LNj/J0;

    .line 46
    .line 47
    invoke-virtual {p1, p0}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-ne p1, v0, :cond_4

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    :goto_0
    new-instance p1, LQ/m$b;

    .line 55
    .line 56
    iget-wide v5, p0, LK/c$e;->d:J

    .line 57
    .line 58
    invoke-direct {p1, v5, v6}, LQ/m$b;-><init>(J)V

    .line 59
    .line 60
    .line 61
    new-instance v1, LQ/m$c;

    .line 62
    .line 63
    invoke-direct {v1, p1}, LQ/m$c;-><init>(LQ/m$b;)V

    .line 64
    .line 65
    .line 66
    iput-object v1, p0, LK/c$e;->a:LQ/m$c;

    .line 67
    .line 68
    iput v4, p0, LK/c$e;->b:I

    .line 69
    .line 70
    invoke-interface {v2, p1, p0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v0, :cond_5

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_5
    :goto_1
    const/4 p1, 0x0

    .line 78
    iput-object p1, p0, LK/c$e;->a:LQ/m$c;

    .line 79
    .line 80
    iput v3, p0, LK/c$e;->b:I

    .line 81
    .line 82
    invoke-interface {v2, v1, p0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-ne p0, v0, :cond_6

    .line 87
    .line 88
    :goto_2
    return-object v0

    .line 89
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0
.end method
