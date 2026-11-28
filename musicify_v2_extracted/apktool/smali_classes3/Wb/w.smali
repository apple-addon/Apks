.class public final LWb/w;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "Li1/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsGestureKt$swipeActionsGesture$2"
    f = "SwipeActionsGesture.kt"
    l = {
        0x32,
        0x47,
        0x57
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/B;

.field public b:Lkotlin/jvm/internal/C;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LWb/s;

.field public final synthetic f:I

.field public final synthetic g:LWb/A;

.field public final synthetic h:LWi/v;

.field public final synthetic j:LNj/G;

.field public final synthetic k:LWb/b;


# direct methods
.method public constructor <init>(LWb/s;ILWb/A;LWi/v;LNj/G;LWb/b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWb/s;",
            "I",
            "LWb/A;",
            "LWi/v;",
            "LNj/G;",
            "LWb/b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LWb/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWb/w;->e:LWb/s;

    .line 2
    .line 3
    iput p2, p0, LWb/w;->f:I

    .line 4
    .line 5
    iput-object p3, p0, LWb/w;->g:LWb/A;

    .line 6
    .line 7
    iput-object p4, p0, LWb/w;->h:LWi/v;

    .line 8
    .line 9
    iput-object p5, p0, LWb/w;->j:LNj/G;

    .line 10
    .line 11
    iput-object p6, p0, LWb/w;->k:LWb/b;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, LWb/w;

    .line 2
    .line 3
    iget-object v5, p0, LWb/w;->j:LNj/G;

    .line 4
    .line 5
    iget-object v6, p0, LWb/w;->k:LWb/b;

    .line 6
    .line 7
    iget-object v1, p0, LWb/w;->e:LWb/s;

    .line 8
    .line 9
    iget v2, p0, LWb/w;->f:I

    .line 10
    .line 11
    iget-object v3, p0, LWb/w;->g:LWb/A;

    .line 12
    .line 13
    iget-object v4, p0, LWb/w;->h:LWi/v;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, LWb/w;-><init>(LWb/s;ILWb/A;LWi/v;LNj/G;LWb/b;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, v0, LWb/w;->d:Ljava/lang/Object;

    .line 20
    .line 21
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li1/c;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LWb/w;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LWb/w;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LWb/w;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v2, v0, LWb/w;->c:I

    .line 6
    .line 7
    iget-object v3, v0, LWb/w;->h:LWi/v;

    .line 8
    .line 9
    iget-object v5, v0, LWb/w;->g:LWb/A;

    .line 10
    .line 11
    const/4 v4, 0x2

    .line 12
    const/4 v10, 0x3

    .line 13
    const/4 v11, 0x0

    .line 14
    iget-object v6, v0, LWb/w;->e:LWb/s;

    .line 15
    .line 16
    const/4 v7, 0x1

    .line 17
    if-eqz v2, :cond_3

    .line 18
    .line 19
    if-eq v2, v7, :cond_2

    .line 20
    .line 21
    if-eq v2, v4, :cond_1

    .line 22
    .line 23
    if-ne v2, v10, :cond_0

    .line 24
    .line 25
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_6

    .line 29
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
    iget-object v2, v0, LWb/w;->b:Lkotlin/jvm/internal/C;

    .line 39
    .line 40
    iget-object v4, v0, LWb/w;->a:Lkotlin/jvm/internal/B;

    .line 41
    .line 42
    iget-object v7, v0, LWb/w;->d:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v7, Li1/c;

    .line 45
    .line 46
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    move-object v8, v7

    .line 50
    move-object v7, v4

    .line 51
    move-object/from16 v4, p1

    .line 52
    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_2
    iget-object v2, v0, LWb/w;->d:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v2, Li1/c;

    .line 58
    .line 59
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    move-object/from16 v8, p1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object v2, v0, LWb/w;->d:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v2, Li1/c;

    .line 71
    .line 72
    iput-object v2, v0, LWb/w;->d:Ljava/lang/Object;

    .line 73
    .line 74
    iput v7, v0, LWb/w;->c:I

    .line 75
    .line 76
    invoke-static {v2, v11, v0, v4}, LO/n1;->c(Li1/c;Li1/p;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    if-ne v8, v1, :cond_4

    .line 81
    .line 82
    goto/16 :goto_5

    .line 83
    .line 84
    :cond_4
    :goto_0
    check-cast v8, Li1/x;

    .line 85
    .line 86
    iget-object v9, v6, LWb/s;->a:Lz0/C0;

    .line 87
    .line 88
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    check-cast v9, Ljava/lang/Integer;

    .line 93
    .line 94
    if-eqz v9, :cond_6

    .line 95
    .line 96
    iget-object v9, v6, LWb/s;->a:Lz0/C0;

    .line 97
    .line 98
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    check-cast v9, Ljava/lang/Integer;

    .line 103
    .line 104
    if-nez v9, :cond_5

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_5
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 108
    .line 109
    .line 110
    move-result v9

    .line 111
    iget v12, v0, LWb/w;->f:I

    .line 112
    .line 113
    if-eq v9, v12, :cond_6

    .line 114
    .line 115
    :goto_1
    invoke-virtual {v6, v11}, LWb/s;->b(Ljava/lang/Integer;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    invoke-interface {v2}, Li1/c;->a()J

    .line 119
    .line 120
    .line 121
    move-result-wide v12

    .line 122
    iget-wide v14, v8, Li1/x;->c:J

    .line 123
    .line 124
    const/16 v9, 0x20

    .line 125
    .line 126
    shr-long/2addr v14, v9

    .line 127
    long-to-int v14, v14

    .line 128
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 129
    .line 130
    .line 131
    move-result v14

    .line 132
    iget-object v15, v5, LWb/A;->i:Lz0/M;

    .line 133
    .line 134
    invoke-virtual {v15}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v15

    .line 138
    check-cast v15, LWb/C;

    .line 139
    .line 140
    move/from16 p1, v9

    .line 141
    .line 142
    const/4 v9, 0x0

    .line 143
    if-nez v15, :cond_7

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_7
    shr-long v12, v12, p1

    .line 147
    .line 148
    long-to-int v12, v12

    .line 149
    invoke-virtual {v5}, LWb/A;->d()F

    .line 150
    .line 151
    .line 152
    move-result v13

    .line 153
    invoke-static {v13}, Lqi/a;->b(F)I

    .line 154
    .line 155
    .line 156
    move-result v13

    .line 157
    invoke-static {v13, v9, v12}, Lui/j;->h(III)I

    .line 158
    .line 159
    .line 160
    move-result v13

    .line 161
    if-gtz v13, :cond_8

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_8
    sget-object v16, LWb/t;->a:[I

    .line 165
    .line 166
    invoke-virtual {v15}, Ljava/lang/Enum;->ordinal()I

    .line 167
    .line 168
    .line 169
    move-result v15

    .line 170
    aget v15, v16, v15

    .line 171
    .line 172
    if-eq v15, v7, :cond_a

    .line 173
    .line 174
    if-ne v15, v4, :cond_9

    .line 175
    .line 176
    sub-int/2addr v12, v13

    .line 177
    int-to-float v7, v12

    .line 178
    cmpl-float v7, v14, v7

    .line 179
    .line 180
    if-lez v7, :cond_b

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_9
    new-instance v0, Lai/n;

    .line 184
    .line 185
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 186
    .line 187
    .line 188
    throw v0

    .line 189
    :cond_a
    int-to-float v7, v13

    .line 190
    cmpg-float v7, v14, v7

    .line 191
    .line 192
    if-gez v7, :cond_b

    .line 193
    .line 194
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 195
    .line 196
    return-object v0

    .line 197
    :cond_b
    :goto_3
    iget-object v7, v3, LWi/v;->c:Ljava/lang/Object;

    .line 198
    .line 199
    check-cast v7, Lj1/b;

    .line 200
    .line 201
    iget-object v12, v7, Lj1/b;->a:Lj1/d;

    .line 202
    .line 203
    iget-object v13, v12, Lj1/d;->d:[Lj1/a;

    .line 204
    .line 205
    invoke-static {v13, v11}, Lla/f0;->y([Ljava/lang/Object;LUj/y;)V

    .line 206
    .line 207
    .line 208
    iput v9, v12, Lj1/d;->e:I

    .line 209
    .line 210
    iget-object v12, v7, Lj1/b;->b:Lj1/d;

    .line 211
    .line 212
    iget-object v13, v12, Lj1/d;->d:[Lj1/a;

    .line 213
    .line 214
    invoke-static {v13, v11}, Lla/f0;->y([Ljava/lang/Object;LUj/y;)V

    .line 215
    .line 216
    .line 217
    iput v9, v12, Lj1/d;->e:I

    .line 218
    .line 219
    const-wide/16 v12, 0x0

    .line 220
    .line 221
    iput-wide v12, v7, Lj1/b;->c:J

    .line 222
    .line 223
    new-instance v7, Lkotlin/jvm/internal/B;

    .line 224
    .line 225
    invoke-direct {v7}, Lkotlin/jvm/internal/B;-><init>()V

    .line 226
    .line 227
    .line 228
    new-instance v9, Lkotlin/jvm/internal/C;

    .line 229
    .line 230
    invoke-direct {v9}, Lkotlin/jvm/internal/C;-><init>()V

    .line 231
    .line 232
    .line 233
    new-instance v12, LWb/v;

    .line 234
    .line 235
    iget-object v13, v0, LWb/w;->k:LWb/b;

    .line 236
    .line 237
    invoke-direct {v12, v5, v13, v7, v9}, LWb/v;-><init>(LWb/A;LWb/b;Lkotlin/jvm/internal/B;Lkotlin/jvm/internal/C;)V

    .line 238
    .line 239
    .line 240
    iput-object v2, v0, LWb/w;->d:Ljava/lang/Object;

    .line 241
    .line 242
    iput-object v7, v0, LWb/w;->a:Lkotlin/jvm/internal/B;

    .line 243
    .line 244
    iput-object v9, v0, LWb/w;->b:Lkotlin/jvm/internal/C;

    .line 245
    .line 246
    iput v4, v0, LWb/w;->c:I

    .line 247
    .line 248
    iget-wide v13, v8, Li1/x;->a:J

    .line 249
    .line 250
    invoke-static {v2, v13, v14, v12, v0}, LO/S;->b(Li1/c;JLoi/p;Lgi/a;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    if-ne v4, v1, :cond_c

    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_c
    move-object v8, v2

    .line 258
    move-object v2, v9

    .line 259
    :goto_4
    check-cast v4, Li1/x;

    .line 260
    .line 261
    if-eqz v4, :cond_e

    .line 262
    .line 263
    iget-boolean v7, v7, Lkotlin/jvm/internal/B;->a:Z

    .line 264
    .line 265
    if-eqz v7, :cond_e

    .line 266
    .line 267
    iget v2, v2, Lkotlin/jvm/internal/C;->a:F

    .line 268
    .line 269
    invoke-virtual {v5, v2}, LWb/A;->b(F)V

    .line 270
    .line 271
    .line 272
    new-instance v2, LP/e;

    .line 273
    .line 274
    const/4 v6, 0x2

    .line 275
    invoke-direct {v2, v3, v6, v5}, LP/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    iput-object v11, v0, LWb/w;->d:Ljava/lang/Object;

    .line 279
    .line 280
    iput-object v11, v0, LWb/w;->a:Lkotlin/jvm/internal/B;

    .line 281
    .line 282
    iput-object v11, v0, LWb/w;->b:Lkotlin/jvm/internal/C;

    .line 283
    .line 284
    iput v10, v0, LWb/w;->c:I

    .line 285
    .line 286
    iget-wide v6, v4, Li1/x;->a:J

    .line 287
    .line 288
    invoke-static {v8, v6, v7, v2, v0}, LO/S;->g(Li1/c;JLoi/l;Lgi/a;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    if-ne v2, v1, :cond_d

    .line 293
    .line 294
    :goto_5
    return-object v1

    .line 295
    :cond_d
    :goto_6
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 296
    .line 297
    .line 298
    invoke-static {v1, v1}, LJi/e;->b(FF)J

    .line 299
    .line 300
    .line 301
    move-result-wide v1

    .line 302
    invoke-virtual {v3, v1, v2}, LWi/v;->c(J)J

    .line 303
    .line 304
    .line 305
    move-result-wide v1

    .line 306
    invoke-static {v1, v2}, LO1/s;->b(J)F

    .line 307
    .line 308
    .line 309
    move-result v6

    .line 310
    new-instance v4, LWb/w$a;

    .line 311
    .line 312
    iget-object v7, v0, LWb/w;->e:LWb/s;

    .line 313
    .line 314
    iget v8, v0, LWb/w;->f:I

    .line 315
    .line 316
    const/4 v9, 0x0

    .line 317
    invoke-direct/range {v4 .. v9}, LWb/w$a;-><init>(LWb/A;FLWb/s;ILkotlin/coroutines/Continuation;)V

    .line 318
    .line 319
    .line 320
    iget-object v0, v0, LWb/w;->j:LNj/G;

    .line 321
    .line 322
    invoke-static {v0, v11, v11, v4, v10}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 323
    .line 324
    .line 325
    goto :goto_7

    .line 326
    :cond_e
    invoke-virtual {v6, v11}, LWb/s;->b(Ljava/lang/Integer;)V

    .line 327
    .line 328
    .line 329
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 330
    .line 331
    return-object v0
.end method
