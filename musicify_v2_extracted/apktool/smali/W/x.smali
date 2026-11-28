.class public final LW/x;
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
    c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1"
    f = "LazyLayoutItemAnimation.kt"
    l = {
        0x8d,
        0x94
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LI/E;

.field public b:I

.field public final synthetic c:LW/s;

.field public final synthetic d:LI/l0;

.field public final synthetic e:J


# direct methods
.method public constructor <init>(LW/s;LI/l0;JLkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW/x;->c:LW/s;

    .line 2
    .line 3
    iput-object p2, p0, LW/x;->d:LI/l0;

    .line 4
    .line 5
    iput-wide p3, p0, LW/x;->e:J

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
    new-instance v0, LW/x;

    .line 2
    .line 3
    iget-object v1, p0, LW/x;->c:LW/s;

    .line 4
    .line 5
    iget-object v2, p0, LW/x;->d:LI/l0;

    .line 6
    .line 7
    iget-wide v3, p0, LW/x;->e:J

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, LW/x;-><init>(LW/s;LI/l0;JLkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LW/x;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LW/x;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LW/x;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LW/x;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LW/x;->c:LW/s;

    .line 6
    .line 7
    iget-wide v3, p0, LW/x;->e:J

    .line 8
    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    iget-object v7, v2, LW/s;->o:LI/c;

    .line 12
    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    if-eq v1, v6, :cond_1

    .line 16
    .line 17
    if-ne v1, v5, :cond_0

    .line 18
    .line 19
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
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
    iget-object v1, p0, LW/x;->a:LI/E;

    .line 33
    .line 34
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :try_start_2
    iget-object p1, v7, LI/c;->d:Lz0/C0;

    .line 42
    .line 43
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 50
    .line 51
    .line 52
    move-result p1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 53
    iget-object v1, p0, LW/x;->d:LI/l0;

    .line 54
    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    :try_start_3
    sget-object v1, LW/z;->a:LI/l0;

    .line 61
    .line 62
    :cond_4
    :goto_0
    iget-object p1, v7, LI/c;->d:Lz0/C0;

    .line 63
    .line 64
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_6

    .line 75
    .line 76
    new-instance p1, LO1/j;

    .line 77
    .line 78
    invoke-direct {p1, v3, v4}, LO1/j;-><init>(J)V

    .line 79
    .line 80
    .line 81
    iput-object v1, p0, LW/x;->a:LI/E;

    .line 82
    .line 83
    iput v6, p0, LW/x;->b:I

    .line 84
    .line 85
    invoke-virtual {v7, p1, p0}, LI/c;->e(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-ne p1, v0, :cond_5

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_5
    :goto_1
    iget-object p1, v2, LW/s;->c:LN5/P;

    .line 93
    .line 94
    invoke-virtual {p1}, LN5/P;->invoke()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    :cond_6
    move-object v10, v1

    .line 98
    invoke-virtual {v7}, LI/c;->d()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, LO1/j;

    .line 103
    .line 104
    iget-wide v6, p1, LO1/j;->a:J

    .line 105
    .line 106
    invoke-static {v6, v7, v3, v4}, LO1/j;->c(JJ)J

    .line 107
    .line 108
    .line 109
    move-result-wide v3

    .line 110
    iget-object v8, v2, LW/s;->o:LI/c;

    .line 111
    .line 112
    new-instance v9, LO1/j;

    .line 113
    .line 114
    invoke-direct {v9, v3, v4}, LO1/j;-><init>(J)V

    .line 115
    .line 116
    .line 117
    new-instance v11, LW/w;

    .line 118
    .line 119
    invoke-direct {v11, v2, v3, v4}, LW/w;-><init>(LW/s;J)V

    .line 120
    .line 121
    .line 122
    const/4 p1, 0x0

    .line 123
    iput-object p1, p0, LW/x;->a:LI/E;

    .line 124
    .line 125
    iput v5, p0, LW/x;->b:I

    .line 126
    .line 127
    const/4 v13, 0x4

    .line 128
    move-object v12, p0

    .line 129
    invoke-static/range {v8 .. v13}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    if-ne p0, v0, :cond_7

    .line 134
    .line 135
    :goto_2
    return-object v0

    .line 136
    :cond_7
    :goto_3
    sget p0, LW/s;->t:I

    .line 137
    .line 138
    const/4 p0, 0x0

    .line 139
    invoke-virtual {v2, p0}, LW/s;->f(Z)V

    .line 140
    .line 141
    .line 142
    iput-boolean p0, v2, LW/s;->g:Z
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0

    .line 143
    .line 144
    :catch_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    return-object p0
.end method
