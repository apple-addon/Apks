.class public final LO/i1;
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
    c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2"
    f = "Scrollable.kt"
    l = {
        0x37a
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LO/m1;

.field public b:Lkotlin/jvm/internal/E;

.field public c:J

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LO/m1;

.field public final synthetic g:Lkotlin/jvm/internal/E;

.field public final synthetic h:J


# direct methods
.method public constructor <init>(LO/m1;Lkotlin/jvm/internal/E;JLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/m1;",
            "Lkotlin/jvm/internal/E;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/i1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/i1;->f:LO/m1;

    .line 2
    .line 3
    iput-object p2, p0, LO/i1;->g:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iput-wide p3, p0, LO/i1;->h:J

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
    new-instance v0, LO/i1;

    .line 2
    .line 3
    iget-object v2, p0, LO/i1;->g:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iget-wide v3, p0, LO/i1;->h:J

    .line 6
    .line 7
    iget-object v1, p0, LO/i1;->f:LO/m1;

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, LO/i1;-><init>(LO/m1;Lkotlin/jvm/internal/E;JLkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, v0, LO/i1;->e:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LO/i1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/i1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/i1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LO/i1;->d:I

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
    iget-wide v0, p0, LO/i1;->c:J

    .line 11
    .line 12
    iget-object v3, p0, LO/i1;->b:Lkotlin/jvm/internal/E;

    .line 13
    .line 14
    iget-object v4, p0, LO/i1;->a:LO/m1;

    .line 15
    .line 16
    iget-object p0, p0, LO/i1;->e:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, LO/m1;

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LO/i1;->e:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, LO/B0;

    .line 38
    .line 39
    new-instance v1, LO/i1$a;

    .line 40
    .line 41
    iget-object v4, p0, LO/i1;->f:LO/m1;

    .line 42
    .line 43
    invoke-direct {v1, v4, p1}, LO/i1$a;-><init>(LO/m1;LO/B0;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, v4, LO/m1;->c:LO/f0;

    .line 47
    .line 48
    iget-object v3, p0, LO/i1;->g:Lkotlin/jvm/internal/E;

    .line 49
    .line 50
    iget-wide v5, v3, Lkotlin/jvm/internal/E;->a:J

    .line 51
    .line 52
    iget-object v7, v4, LO/m1;->d:LO/D0;

    .line 53
    .line 54
    sget-object v8, LO/D0;->Horizontal:LO/D0;

    .line 55
    .line 56
    iget-wide v9, p0, LO/i1;->h:J

    .line 57
    .line 58
    if-ne v7, v8, :cond_2

    .line 59
    .line 60
    invoke-static {v9, v10}, LO1/s;->b(J)F

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-static {v9, v10}, LO1/s;->c(J)F

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    :goto_0
    invoke-virtual {v4, v7}, LO/m1;->d(F)F

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    iput-object v4, p0, LO/i1;->e:Ljava/lang/Object;

    .line 74
    .line 75
    iput-object v4, p0, LO/i1;->a:LO/m1;

    .line 76
    .line 77
    iput-object v3, p0, LO/i1;->b:Lkotlin/jvm/internal/E;

    .line 78
    .line 79
    iput-wide v5, p0, LO/i1;->c:J

    .line 80
    .line 81
    iput v2, p0, LO/i1;->d:I

    .line 82
    .line 83
    invoke-interface {p1, v1, v7, p0}, LO/f0;->a(LO/i1$a;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v0, :cond_3

    .line 88
    .line 89
    return-object v0

    .line 90
    :cond_3
    move-object p0, v4

    .line 91
    move-wide v0, v5

    .line 92
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    invoke-virtual {p0, p1}, LO/m1;->d(F)F

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    iget-object p1, v4, LO/m1;->d:LO/D0;

    .line 103
    .line 104
    sget-object v4, LO/D0;->Horizontal:LO/D0;

    .line 105
    .line 106
    const/4 v5, 0x0

    .line 107
    if-ne p1, v4, :cond_4

    .line 108
    .line 109
    const/4 p1, 0x2

    .line 110
    invoke-static {p0, v5, p1, v0, v1}, LO1/s;->a(FFIJ)J

    .line 111
    .line 112
    .line 113
    move-result-wide p0

    .line 114
    goto :goto_2

    .line 115
    :cond_4
    invoke-static {v5, p0, v2, v0, v1}, LO1/s;->a(FFIJ)J

    .line 116
    .line 117
    .line 118
    move-result-wide p0

    .line 119
    :goto_2
    iput-wide p0, v3, Lkotlin/jvm/internal/E;->a:J

    .line 120
    .line 121
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0
.end method
