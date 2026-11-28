.class public final LK/f;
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
    c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1"
    f = "Clickable.kt"
    l = {
        0x6d6,
        0x6d8,
        0x6df,
        0x6e0,
        0x6ea
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Z

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LO/E0;

.field public final synthetic e:J

.field public final synthetic f:LQ/k;

.field public final synthetic g:LK/c;


# direct methods
.method public constructor <init>(LO/E0;JLQ/k;LK/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/E0;",
            "J",
            "LQ/k;",
            "LK/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LK/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LK/f;->d:LO/E0;

    .line 2
    .line 3
    iput-wide p2, p0, LK/f;->e:J

    .line 4
    .line 5
    iput-object p4, p0, LK/f;->f:LQ/k;

    .line 6
    .line 7
    iput-object p5, p0, LK/f;->g:LK/c;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, LK/f;

    .line 2
    .line 3
    iget-object v4, p0, LK/f;->f:LQ/k;

    .line 4
    .line 5
    iget-object v5, p0, LK/f;->g:LK/c;

    .line 6
    .line 7
    iget-object v1, p0, LK/f;->d:LO/E0;

    .line 8
    .line 9
    iget-wide v2, p0, LK/f;->e:J

    .line 10
    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, LK/f;-><init>(LO/E0;JLQ/k;LK/c;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LK/f;->c:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, LK/f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LK/f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LK/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LK/f;->b:I

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x0

    .line 9
    iget-object v5, v0, LK/f;->g:LK/c;

    .line 10
    .line 11
    const/4 v6, 0x5

    .line 12
    const/4 v7, 0x4

    .line 13
    const/4 v8, 0x2

    .line 14
    const/4 v9, 0x1

    .line 15
    iget-object v10, v0, LK/f;->f:LQ/k;

    .line 16
    .line 17
    if-eqz v2, :cond_5

    .line 18
    .line 19
    if-eq v2, v9, :cond_4

    .line 20
    .line 21
    if-eq v2, v8, :cond_3

    .line 22
    .line 23
    if-eq v2, v3, :cond_2

    .line 24
    .line 25
    if-eq v2, v7, :cond_1

    .line 26
    .line 27
    if-ne v2, v6, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 33
    .line 34
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    :goto_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_6

    .line 42
    .line 43
    :cond_2
    iget-object v2, v0, LK/f;->c:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, LQ/m$c;

    .line 46
    .line 47
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_3

    .line 51
    .line 52
    :cond_3
    iget-boolean v2, v0, LK/f;->a:Z

    .line 53
    .line 54
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_4
    iget-object v2, v0, LK/f;->c:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v2, LNj/r0;

    .line 61
    .line 62
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object/from16 v9, p1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v2, v0, LK/f;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v2, LNj/G;

    .line 74
    .line 75
    new-instance v11, LK/f$a;

    .line 76
    .line 77
    iget-object v12, v0, LK/f;->g:LK/c;

    .line 78
    .line 79
    iget-wide v13, v0, LK/f;->e:J

    .line 80
    .line 81
    iget-object v15, v0, LK/f;->f:LQ/k;

    .line 82
    .line 83
    const/16 v16, 0x0

    .line 84
    .line 85
    invoke-direct/range {v11 .. v16}, LK/f$a;-><init>(LK/c;JLQ/k;Lkotlin/coroutines/Continuation;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v2, v4, v4, v11, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    iput-object v2, v0, LK/f;->c:Ljava/lang/Object;

    .line 93
    .line 94
    iput v9, v0, LK/f;->b:I

    .line 95
    .line 96
    iget-object v9, v0, LK/f;->d:LO/E0;

    .line 97
    .line 98
    invoke-interface {v9, v0}, LO/E0;->m0(Lgi/c;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    if-ne v9, v1, :cond_6

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_6
    :goto_1
    check-cast v9, Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 108
    .line 109
    .line 110
    move-result v9

    .line 111
    invoke-interface {v2}, LNj/r0;->isActive()Z

    .line 112
    .line 113
    .line 114
    move-result v11

    .line 115
    if-eqz v11, :cond_9

    .line 116
    .line 117
    iput-object v4, v0, LK/f;->c:Ljava/lang/Object;

    .line 118
    .line 119
    iput-boolean v9, v0, LK/f;->a:Z

    .line 120
    .line 121
    iput v8, v0, LK/f;->b:I

    .line 122
    .line 123
    invoke-static {v2, v0}, LNj/u0;->g(LNj/r0;Lgi/c;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    if-ne v2, v1, :cond_7

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_7
    move v2, v9

    .line 131
    :goto_2
    if-eqz v2, :cond_b

    .line 132
    .line 133
    new-instance v2, LQ/m$b;

    .line 134
    .line 135
    iget-wide v8, v0, LK/f;->e:J

    .line 136
    .line 137
    invoke-direct {v2, v8, v9}, LQ/m$b;-><init>(J)V

    .line 138
    .line 139
    .line 140
    new-instance v6, LQ/m$c;

    .line 141
    .line 142
    invoke-direct {v6, v2}, LQ/m$c;-><init>(LQ/m$b;)V

    .line 143
    .line 144
    .line 145
    iput-object v6, v0, LK/f;->c:Ljava/lang/Object;

    .line 146
    .line 147
    iput v3, v0, LK/f;->b:I

    .line 148
    .line 149
    invoke-interface {v10, v2, v0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    if-ne v2, v1, :cond_8

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :cond_8
    move-object v2, v6

    .line 157
    :goto_3
    iput-object v4, v0, LK/f;->c:Ljava/lang/Object;

    .line 158
    .line 159
    iput v7, v0, LK/f;->b:I

    .line 160
    .line 161
    invoke-interface {v10, v2, v0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    if-ne v0, v1, :cond_b

    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_9
    iget-object v2, v5, LK/c;->d0:LQ/m$b;

    .line 169
    .line 170
    if-eqz v2, :cond_b

    .line 171
    .line 172
    if-eqz v9, :cond_a

    .line 173
    .line 174
    new-instance v3, LQ/m$c;

    .line 175
    .line 176
    invoke-direct {v3, v2}, LQ/m$c;-><init>(LQ/m$b;)V

    .line 177
    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_a
    new-instance v3, LQ/m$a;

    .line 181
    .line 182
    invoke-direct {v3, v2}, LQ/m$a;-><init>(LQ/m$b;)V

    .line 183
    .line 184
    .line 185
    :goto_4
    iput-object v4, v0, LK/f;->c:Ljava/lang/Object;

    .line 186
    .line 187
    iput v6, v0, LK/f;->b:I

    .line 188
    .line 189
    invoke-interface {v10, v3, v0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    if-ne v0, v1, :cond_b

    .line 194
    .line 195
    :goto_5
    return-object v1

    .line 196
    :cond_b
    :goto_6
    iput-object v4, v5, LK/c;->d0:LQ/m$b;

    .line 197
    .line 198
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 199
    .line 200
    return-object v0
.end method
