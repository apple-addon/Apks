.class public final LBa/C$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LBa/C;->m(Ljava/lang/String;Lz1/X;ILz0/n;I)V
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
    c = "com.apple.android.music.scaffold.AppBarAware$ScrollingTitle$1$1"
    f = "AppBarAware.kt"
    l = {
        0x3b3,
        0x3b9,
        0x3ba,
        0x3bb
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LI/R0;

.field public b:I

.field public final synthetic c:LK/p1;

.field public final synthetic d:I

.field public final synthetic e:F


# direct methods
.method public constructor <init>(LK/p1;IFLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK/p1;",
            "IF",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LBa/C$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LBa/C$g;->c:LK/p1;

    .line 2
    .line 3
    iput p2, p0, LBa/C$g;->d:I

    .line 4
    .line 5
    iput p3, p0, LBa/C$g;->e:F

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
    new-instance p1, LBa/C$g;

    .line 2
    .line 3
    iget v0, p0, LBa/C$g;->d:I

    .line 4
    .line 5
    iget v1, p0, LBa/C$g;->e:F

    .line 6
    .line 7
    iget-object p0, p0, LBa/C$g;->c:LK/p1;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LBa/C$g;-><init>(LK/p1;IFLkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LBa/C$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LBa/C$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LBa/C$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LBa/C$g;->b:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget v3, p0, LBa/C$g;->d:I

    .line 7
    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x3

    .line 10
    const/4 v6, 0x1

    .line 11
    iget-object v7, p0, LBa/C$g;->c:LK/p1;

    .line 12
    .line 13
    const/4 v8, 0x2

    .line 14
    if-eqz v1, :cond_4

    .line 15
    .line 16
    if-eq v1, v6, :cond_3

    .line 17
    .line 18
    if-eq v1, v8, :cond_2

    .line 19
    .line 20
    if-eq v1, v5, :cond_1

    .line 21
    .line 22
    if-ne v1, v4, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, LBa/C$g;->a:LI/R0;

    .line 25
    .line 26
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 33
    .line 34
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    iget-object v1, p0, LBa/C$g;->a:LI/R0;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_4

    .line 44
    :cond_2
    iget-object v1, p0, LBa/C$g;->a:LI/R0;

    .line 45
    .line 46
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput v6, p0, LBa/C$g;->b:I

    .line 58
    .line 59
    iget-object p1, v7, LK/p1;->a:Lz0/A0;

    .line 60
    .line 61
    invoke-virtual {p1}, Lz0/q1;->p()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    rsub-int/lit8 p1, p1, 0x0

    .line 66
    .line 67
    int-to-float p1, p1

    .line 68
    invoke-static {v7, p1, p0}, LD1/c;->w(LO/e1;FLgi/c;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_5

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_5
    :goto_0
    int-to-float p1, v3

    .line 76
    iget v1, p0, LBa/C$g;->e:F

    .line 77
    .line 78
    div-float/2addr p1, v1

    .line 79
    const/16 v1, 0x3e8

    .line 80
    .line 81
    int-to-float v1, v1

    .line 82
    mul-float/2addr p1, v1

    .line 83
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    sget-object v1, LI/D;->d:LI/C;

    .line 88
    .line 89
    invoke-static {p1, v2, v1, v8}, LI/m;->f(IILI/B;I)LI/R0;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    move-object v1, p1

    .line 94
    :cond_6
    :goto_1
    sget p1, LHj/a;->d:I

    .line 95
    .line 96
    const-wide/16 v9, 0x4b0

    .line 97
    .line 98
    sget-object p1, LHj/c;->MILLISECONDS:LHj/c;

    .line 99
    .line 100
    invoke-static {v9, v10, p1}, LGj/a;->v(JLHj/c;)J

    .line 101
    .line 102
    .line 103
    move-result-wide v9

    .line 104
    iput-object v1, p0, LBa/C$g;->a:LI/R0;

    .line 105
    .line 106
    iput v8, p0, LBa/C$g;->b:I

    .line 107
    .line 108
    invoke-static {v9, v10, p0}, LNj/S;->c(JLgi/i;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-ne p1, v0, :cond_7

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_7
    :goto_2
    iput-object v1, p0, LBa/C$g;->a:LI/R0;

    .line 116
    .line 117
    iput v5, p0, LBa/C$g;->b:I

    .line 118
    .line 119
    iget-object p1, v7, LK/p1;->a:Lz0/A0;

    .line 120
    .line 121
    invoke-virtual {p1}, Lz0/q1;->p()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    sub-int p1, v3, p1

    .line 126
    .line 127
    int-to-float p1, p1

    .line 128
    invoke-static {v7, p1, v1, p0}, LD1/c;->c(LO/e1;FLI/E;Lgi/c;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 133
    .line 134
    if-ne p1, v6, :cond_8

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    :goto_3
    if-ne p1, v0, :cond_9

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :cond_9
    :goto_4
    iput-object v1, p0, LBa/C$g;->a:LI/R0;

    .line 143
    .line 144
    iput v4, p0, LBa/C$g;->b:I

    .line 145
    .line 146
    iget-object p1, v7, LK/p1;->a:Lz0/A0;

    .line 147
    .line 148
    invoke-virtual {p1}, Lz0/q1;->p()I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    rsub-int/lit8 p1, p1, 0x0

    .line 153
    .line 154
    int-to-float p1, p1

    .line 155
    invoke-static {v7, p1, p0}, LD1/c;->w(LO/e1;FLgi/c;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    if-ne p1, v0, :cond_6

    .line 160
    .line 161
    :goto_5
    return-object v0
.end method
