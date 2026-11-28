.class public final LCk/s;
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
    c = "sh.calvin.reorderable.ReorderableCollectionItemScopeImpl$draggableHandle$1$2$1$1"
    f = "ReorderableLazyCollection.kt"
    l = {
        0x2f8
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LCk/t;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LU0/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LO1/l;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LCk/t;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LCk/t;",
            "Lz0/t0<",
            "LU0/c;",
            ">;",
            "Lz0/t0<",
            "LO1/l;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LCk/s;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LCk/s;->b:LCk/t;

    .line 2
    .line 3
    iput-object p2, p0, LCk/s;->c:Lz0/t0;

    .line 4
    .line 5
    iput-object p3, p0, LCk/s;->d:Lz0/t0;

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
    new-instance p1, LCk/s;

    .line 2
    .line 3
    iget-object v0, p0, LCk/s;->c:Lz0/t0;

    .line 4
    .line 5
    iget-object v1, p0, LCk/s;->d:Lz0/t0;

    .line 6
    .line 7
    iget-object p0, p0, LCk/s;->b:LCk/t;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LCk/s;-><init>(LCk/t;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LCk/s;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LCk/s;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LCk/s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LCk/s;->a:I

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
    iget-object p1, p0, LCk/s;->c:Lz0/t0;

    .line 26
    .line 27
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, LU0/c;

    .line 32
    .line 33
    iget-wide v3, p1, LU0/c;->a:J

    .line 34
    .line 35
    iget-object p1, p0, LCk/s;->b:LCk/t;

    .line 36
    .line 37
    iget-object v1, p1, LCk/t;->c:LCk/w;

    .line 38
    .line 39
    invoke-virtual {v1}, LCk/w;->invoke()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, LU0/c;

    .line 44
    .line 45
    iget-wide v5, v1, LU0/c;->a:J

    .line 46
    .line 47
    invoke-static {v3, v4, v5, v6}, LU0/c;->e(JJ)J

    .line 48
    .line 49
    .line 50
    move-result-wide v3

    .line 51
    const/16 v1, 0x20

    .line 52
    .line 53
    shr-long v5, v3, v1

    .line 54
    .line 55
    long-to-int v5, v5

    .line 56
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    iget-object v6, p0, LCk/s;->d:Lz0/t0;

    .line 61
    .line 62
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    check-cast v7, LO1/l;

    .line 67
    .line 68
    iget-wide v7, v7, LO1/l;->a:J

    .line 69
    .line 70
    shr-long/2addr v7, v1

    .line 71
    long-to-int v7, v7

    .line 72
    int-to-float v7, v7

    .line 73
    const/high16 v8, 0x40000000    # 2.0f

    .line 74
    .line 75
    div-float/2addr v7, v8

    .line 76
    add-float/2addr v7, v5

    .line 77
    const-wide v9, 0xffffffffL

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    and-long/2addr v3, v9

    .line 83
    long-to-int v3, v3

    .line 84
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, LO1/l;

    .line 93
    .line 94
    iget-wide v4, v4, LO1/l;->a:J

    .line 95
    .line 96
    and-long/2addr v4, v9

    .line 97
    long-to-int v4, v4

    .line 98
    int-to-float v4, v4

    .line 99
    div-float/2addr v4, v8

    .line 100
    add-float/2addr v4, v3

    .line 101
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    int-to-long v5, v3

    .line 106
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    int-to-long v3, v3

    .line 111
    shl-long/2addr v5, v1

    .line 112
    and-long/2addr v3, v9

    .line 113
    or-long/2addr v3, v5

    .line 114
    iget-object v1, p1, LCk/t;->b:Ljava/lang/Object;

    .line 115
    .line 116
    iput v2, p0, LCk/s;->a:I

    .line 117
    .line 118
    iget-object p1, p1, LCk/t;->a:LCk/K;

    .line 119
    .line 120
    invoke-virtual {p1, v1, v3, v4, p0}, LCk/K;->g(Ljava/lang/Object;JLgi/c;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-ne p0, v0, :cond_2

    .line 125
    .line 126
    return-object v0

    .line 127
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0
.end method
