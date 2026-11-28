.class public final LX/Q;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LO/O0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3"
    f = "PagerState.kt"
    l = {
        0x2a0
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LX/U;

.field public final synthetic d:I

.field public final synthetic e:F

.field public final synthetic f:LI/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LX/U;IFLI/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX/U;",
            "IF",
            "LI/l<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LX/Q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LX/Q;->c:LX/U;

    .line 2
    .line 3
    iput p2, p0, LX/Q;->d:I

    .line 4
    .line 5
    iput p3, p0, LX/Q;->e:F

    .line 6
    .line 7
    iput-object p4, p0, LX/Q;->f:LI/l;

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
    new-instance v0, LX/Q;

    .line 2
    .line 3
    iget v3, p0, LX/Q;->e:F

    .line 4
    .line 5
    iget-object v4, p0, LX/Q;->f:LI/l;

    .line 6
    .line 7
    iget-object v1, p0, LX/Q;->c:LX/U;

    .line 8
    .line 9
    iget v2, p0, LX/Q;->d:I

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LX/Q;-><init>(LX/U;IFLI/l;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LX/Q;->b:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO/O0;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LX/Q;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LX/Q;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LX/Q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LX/Q;->a:I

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
    goto/16 :goto_3

    .line 14
    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, LX/Q;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, LO/O0;

    .line 29
    .line 30
    new-instance v1, LX/N;

    .line 31
    .line 32
    iget-object v3, p0, LX/Q;->c:LX/U;

    .line 33
    .line 34
    invoke-direct {v1, p1, v3}, LX/N;-><init>(LO/O0;LX/U;)V

    .line 35
    .line 36
    .line 37
    iput v2, p0, LX/Q;->a:I

    .line 38
    .line 39
    sget p1, LX/X;->a:F

    .line 40
    .line 41
    new-instance p1, Ljava/lang/Integer;

    .line 42
    .line 43
    iget v4, p0, LX/Q;->d:I

    .line 44
    .line 45
    invoke-direct {p1, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-virtual {v3, p1}, LX/U;->k(I)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    iget-object v5, v3, LX/U;->s:Lz0/A0;

    .line 57
    .line 58
    invoke-virtual {v5, p1}, Lz0/q1;->f(I)V

    .line 59
    .line 60
    .line 61
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    iget p1, v3, LX/U;->e:I

    .line 64
    .line 65
    if-le v4, p1, :cond_2

    .line 66
    .line 67
    move p1, v2

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    const/4 p1, 0x0

    .line 70
    :goto_0
    invoke-virtual {v1}, LX/N;->a()I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    iget v6, v3, LX/U;->e:I

    .line 75
    .line 76
    sub-int/2addr v5, v6

    .line 77
    add-int/2addr v5, v2

    .line 78
    if-eqz p1, :cond_3

    .line 79
    .line 80
    invoke-virtual {v1}, LX/N;->a()I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-gt v4, v2, :cond_4

    .line 85
    .line 86
    :cond_3
    if-nez p1, :cond_8

    .line 87
    .line 88
    iget v2, v3, LX/U;->e:I

    .line 89
    .line 90
    if-ge v4, v2, :cond_8

    .line 91
    .line 92
    :cond_4
    iget v2, v3, LX/U;->e:I

    .line 93
    .line 94
    sub-int v2, v4, v2

    .line 95
    .line 96
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    const/4 v6, 0x3

    .line 101
    if-lt v2, v6, :cond_8

    .line 102
    .line 103
    if-eqz p1, :cond_5

    .line 104
    .line 105
    sub-int p1, v4, v5

    .line 106
    .line 107
    iget v2, v3, LX/U;->e:I

    .line 108
    .line 109
    if-ge p1, v2, :cond_7

    .line 110
    .line 111
    move p1, v2

    .line 112
    goto :goto_1

    .line 113
    :cond_5
    add-int/2addr v5, v4

    .line 114
    iget p1, v3, LX/U;->e:I

    .line 115
    .line 116
    if-le v5, p1, :cond_6

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_6
    move p1, v5

    .line 120
    :cond_7
    :goto_1
    invoke-virtual {v1, p1}, LX/N;->d(I)V

    .line 121
    .line 122
    .line 123
    :cond_8
    invoke-virtual {v1, v4}, LX/N;->b(I)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    int-to-float p1, p1

    .line 128
    iget v2, p0, LX/Q;->e:F

    .line 129
    .line 130
    add-float v4, p1, v2

    .line 131
    .line 132
    new-instance p1, Lkotlin/jvm/internal/C;

    .line 133
    .line 134
    invoke-direct {p1}, Lkotlin/jvm/internal/C;-><init>()V

    .line 135
    .line 136
    .line 137
    new-instance v6, LTa/c0;

    .line 138
    .line 139
    invoke-direct {v6, p1, v1}, LTa/c0;-><init>(Lkotlin/jvm/internal/C;LX/N;)V

    .line 140
    .line 141
    .line 142
    const/4 v3, 0x0

    .line 143
    iget-object v5, p0, LX/Q;->f:LI/l;

    .line 144
    .line 145
    const/4 v8, 0x4

    .line 146
    move-object v7, p0

    .line 147
    invoke-static/range {v3 .. v8}, LI/v0;->c(FFLI/l;Loi/p;Lgi/i;I)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    if-ne p0, v0, :cond_9

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    :goto_2
    if-ne p0, v0, :cond_a

    .line 157
    .line 158
    return-object v0

    .line 159
    :cond_a
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 160
    .line 161
    return-object p0
.end method
