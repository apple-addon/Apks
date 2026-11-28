.class public final LQj/p;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LNj/G;",
        "LQj/h<",
        "Ljava/lang/Object;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1"
    f = "Delay.kt"
    l = {
        0xd7,
        0x19f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/F;

.field public b:Lkotlin/jvm/internal/E;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LQj/o;

.field public final synthetic g:LQj/a0;


# direct methods
.method public constructor <init>(LQj/o;LQj/a0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQj/p;->f:LQj/o;

    .line 2
    .line 3
    iput-object p2, p0, LQj/p;->g:LQj/a0;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, LQj/h;

    .line 4
    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance v0, LQj/p;

    .line 8
    .line 9
    iget-object v1, p0, LQj/p;->f:LQj/o;

    .line 10
    .line 11
    iget-object p0, p0, LQj/p;->g:LQj/a0;

    .line 12
    .line 13
    invoke-direct {v0, v1, p0, p3}, LQj/p;-><init>(LQj/o;LQj/a0;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, v0, LQj/p;->d:Ljava/lang/Object;

    .line 17
    .line 18
    iput-object p2, v0, LQj/p;->e:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    invoke-virtual {v0, p0}, LQj/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LQj/p;->c:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    const/4 v7, 0x0

    .line 12
    if-eqz v2, :cond_3

    .line 13
    .line 14
    if-eq v2, v6, :cond_2

    .line 15
    .line 16
    if-ne v2, v5, :cond_1

    .line 17
    .line 18
    iget-object v2, v0, LQj/p;->a:Lkotlin/jvm/internal/F;

    .line 19
    .line 20
    iget-object v8, v0, LQj/p;->e:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v8, LPj/v;

    .line 23
    .line 24
    iget-object v9, v0, LQj/p;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v9, LQj/h;

    .line 27
    .line 28
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    move-object v10, v9

    .line 32
    move-object v9, v8

    .line 33
    :cond_0
    move-object v8, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0

    .line 43
    :cond_2
    iget-object v2, v0, LQj/p;->b:Lkotlin/jvm/internal/E;

    .line 44
    .line 45
    iget-object v8, v0, LQj/p;->a:Lkotlin/jvm/internal/F;

    .line 46
    .line 47
    iget-object v9, v0, LQj/p;->e:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v9, LPj/v;

    .line 50
    .line 51
    iget-object v10, v0, LQj/p;->d:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v10, LQj/h;

    .line 54
    .line 55
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object v2, v0, LQj/p;->d:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, LNj/G;

    .line 65
    .line 66
    iget-object v8, v0, LQj/p;->e:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v8, LQj/h;

    .line 69
    .line 70
    new-instance v9, LQj/p$c;

    .line 71
    .line 72
    iget-object v10, v0, LQj/p;->g:LQj/a0;

    .line 73
    .line 74
    invoke-direct {v9, v10, v7}, LQj/p$c;-><init>(LQj/a0;Lkotlin/coroutines/Continuation;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v2, v3, v9, v4}, LPj/r;->b(LNj/G;ILoi/p;I)LPj/s;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 82
    .line 83
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 84
    .line 85
    .line 86
    move-object v10, v8

    .line 87
    move-object v8, v9

    .line 88
    move-object v9, v2

    .line 89
    :goto_0
    iget-object v2, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 90
    .line 91
    sget-object v11, LRj/u;->c:LUj/y;

    .line 92
    .line 93
    if-eq v2, v11, :cond_a

    .line 94
    .line 95
    new-instance v2, Lkotlin/jvm/internal/E;

    .line 96
    .line 97
    invoke-direct {v2}, Lkotlin/jvm/internal/E;-><init>()V

    .line 98
    .line 99
    .line 100
    iget-object v11, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 101
    .line 102
    if-eqz v11, :cond_6

    .line 103
    .line 104
    sget-object v11, LRj/u;->a:LUj/y;

    .line 105
    .line 106
    iget-object v12, v0, LQj/p;->f:LQj/o;

    .line 107
    .line 108
    iget-wide v12, v12, LQj/o;->b:J

    .line 109
    .line 110
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object v12

    .line 114
    invoke-virtual {v12}, Ljava/lang/Number;->longValue()J

    .line 115
    .line 116
    .line 117
    move-result-wide v12

    .line 118
    iput-wide v12, v2, Lkotlin/jvm/internal/E;->a:J

    .line 119
    .line 120
    const-wide/16 v14, 0x0

    .line 121
    .line 122
    cmp-long v12, v12, v14

    .line 123
    .line 124
    if-ltz v12, :cond_7

    .line 125
    .line 126
    if-nez v12, :cond_6

    .line 127
    .line 128
    iget-object v12, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 129
    .line 130
    if-ne v12, v11, :cond_4

    .line 131
    .line 132
    move-object v12, v7

    .line 133
    :cond_4
    iput-object v10, v0, LQj/p;->d:Ljava/lang/Object;

    .line 134
    .line 135
    iput-object v9, v0, LQj/p;->e:Ljava/lang/Object;

    .line 136
    .line 137
    iput-object v8, v0, LQj/p;->a:Lkotlin/jvm/internal/F;

    .line 138
    .line 139
    iput-object v2, v0, LQj/p;->b:Lkotlin/jvm/internal/E;

    .line 140
    .line 141
    iput v6, v0, LQj/p;->c:I

    .line 142
    .line 143
    invoke-interface {v10, v12, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v11

    .line 147
    if-ne v11, v1, :cond_5

    .line 148
    .line 149
    goto/16 :goto_4

    .line 150
    .line 151
    :cond_5
    :goto_1
    iput-object v7, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 152
    .line 153
    :cond_6
    move-object/from16 v19, v8

    .line 154
    .line 155
    move-object v8, v2

    .line 156
    move-object/from16 v2, v19

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 160
    .line 161
    const-string v1, "Debounce timeout should not be negative"

    .line 162
    .line 163
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw v0

    .line 167
    :goto_2
    new-instance v12, LYj/d;

    .line 168
    .line 169
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 170
    .line 171
    .line 172
    move-result-object v11

    .line 173
    invoke-direct {v12, v11}, LYj/d;-><init>(Lei/e;)V

    .line 174
    .line 175
    .line 176
    iget-object v11, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 177
    .line 178
    if-eqz v11, :cond_8

    .line 179
    .line 180
    iget-wide v13, v8, Lkotlin/jvm/internal/E;->a:J

    .line 181
    .line 182
    new-instance v8, LQj/p$a;

    .line 183
    .line 184
    invoke-direct {v8, v10, v7, v2}, LQj/p$a;-><init>(LQj/h;Lkotlin/coroutines/Continuation;Lkotlin/jvm/internal/F;)V

    .line 185
    .line 186
    .line 187
    new-instance v11, LYj/b;

    .line 188
    .line 189
    invoke-direct {v11, v13, v14}, LYj/b;-><init>(J)V

    .line 190
    .line 191
    .line 192
    sget-object v14, LYj/a;->a:LYj/a;

    .line 193
    .line 194
    const-string v13, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>"

    .line 195
    .line 196
    invoke-static {v14, v13}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v4, v14}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    sget-object v15, LYj/g$a;->a:LYj/g$a;

    .line 203
    .line 204
    move-object v13, v11

    .line 205
    new-instance v11, LYj/d$a;

    .line 206
    .line 207
    sget-object v16, LYj/g;->e:LUj/y;

    .line 208
    .line 209
    const/16 v18, 0x0

    .line 210
    .line 211
    move-object/from16 v17, v8

    .line 212
    .line 213
    invoke-direct/range {v11 .. v18}, LYj/d$a;-><init>(LYj/d;Ljava/lang/Object;Loi/q;Loi/q;LUj/y;Lai/f;Loi/q;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v12, v11, v3}, LYj/d;->i(LYj/d$a;Z)V

    .line 217
    .line 218
    .line 219
    :cond_8
    invoke-interface {v9}, LPj/v;->A()LYj/c;

    .line 220
    .line 221
    .line 222
    move-result-object v8

    .line 223
    new-instance v11, LQj/p$b;

    .line 224
    .line 225
    invoke-direct {v11, v10, v7, v2}, LQj/p$b;-><init>(LQj/h;Lkotlin/coroutines/Continuation;Lkotlin/jvm/internal/F;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v12, v8, v11}, LYj/d;->h(LYj/c;Loi/p;)V

    .line 229
    .line 230
    .line 231
    iput-object v10, v0, LQj/p;->d:Ljava/lang/Object;

    .line 232
    .line 233
    iput-object v9, v0, LQj/p;->e:Ljava/lang/Object;

    .line 234
    .line 235
    iput-object v2, v0, LQj/p;->a:Lkotlin/jvm/internal/F;

    .line 236
    .line 237
    iput-object v7, v0, LQj/p;->b:Lkotlin/jvm/internal/E;

    .line 238
    .line 239
    iput v5, v0, LQj/p;->c:I

    .line 240
    .line 241
    sget-object v8, LYj/d;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 242
    .line 243
    invoke-virtual {v8, v12}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v8

    .line 247
    instance-of v8, v8, LYj/d$a;

    .line 248
    .line 249
    if-eqz v8, :cond_9

    .line 250
    .line 251
    invoke-virtual {v12, v0}, LYj/d;->e(Lgi/c;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    goto :goto_3

    .line 256
    :cond_9
    invoke-virtual {v12, v0}, LYj/d;->f(Lgi/c;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v8

    .line 260
    :goto_3
    if-ne v8, v1, :cond_0

    .line 261
    .line 262
    :goto_4
    return-object v1

    .line 263
    :cond_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 264
    .line 265
    return-object v0
.end method
