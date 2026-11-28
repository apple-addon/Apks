.class public final LO/t0;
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
    c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3"
    f = "MouseWheelScrollable.kt"
    l = {
        0x129,
        0x136,
        0x14e
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/B;

.field public b:Lkotlin/jvm/internal/B;

.field public c:I

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lkotlin/jvm/internal/C;

.field public final synthetic g:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "LI/n<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic h:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "LO/o0$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:F

.field public final synthetic k:LO/o0;

.field public final synthetic l:F

.field public final synthetic x:LO/m1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/C;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;FLO/o0;FLO/m1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/C;",
            "Lkotlin/jvm/internal/F<",
            "LI/n<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;>;",
            "Lkotlin/jvm/internal/F<",
            "LO/o0$a;",
            ">;F",
            "LO/o0;",
            "F",
            "LO/m1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/t0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/t0;->f:Lkotlin/jvm/internal/C;

    .line 2
    .line 3
    iput-object p2, p0, LO/t0;->g:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iput-object p3, p0, LO/t0;->h:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iput p4, p0, LO/t0;->j:F

    .line 8
    .line 9
    iput-object p5, p0, LO/t0;->k:LO/o0;

    .line 10
    .line 11
    iput p6, p0, LO/t0;->l:F

    .line 12
    .line 13
    iput-object p7, p0, LO/t0;->x:LO/m1;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, LO/t0;

    .line 2
    .line 3
    iget v6, p0, LO/t0;->l:F

    .line 4
    .line 5
    iget-object v7, p0, LO/t0;->x:LO/m1;

    .line 6
    .line 7
    iget-object v1, p0, LO/t0;->f:Lkotlin/jvm/internal/C;

    .line 8
    .line 9
    iget-object v2, p0, LO/t0;->g:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iget-object v3, p0, LO/t0;->h:Lkotlin/jvm/internal/F;

    .line 12
    .line 13
    iget v4, p0, LO/t0;->j:F

    .line 14
    .line 15
    iget-object v5, p0, LO/t0;->k:LO/o0;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, LO/t0;-><init>(Lkotlin/jvm/internal/C;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;FLO/o0;FLO/m1;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, LO/t0;->e:Ljava/lang/Object;

    .line 22
    .line 23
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
    invoke-virtual {p0, p1, p2}, LO/t0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/t0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/t0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v7, LO/t0;->d:I

    .line 6
    .line 7
    iget-object v6, v7, LO/t0;->g:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iget-object v1, v7, LO/t0;->h:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iget-object v2, v7, LO/t0;->f:Lkotlin/jvm/internal/C;

    .line 12
    .line 13
    const/4 v3, 0x3

    .line 14
    const/4 v4, 0x2

    .line 15
    const/4 v5, 0x1

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    if-eq v0, v5, :cond_2

    .line 19
    .line 20
    if-eq v0, v4, :cond_1

    .line 21
    .line 22
    if-ne v0, v3, :cond_0

    .line 23
    .line 24
    iget-object v0, v7, LO/t0;->b:Lkotlin/jvm/internal/B;

    .line 25
    .line 26
    iget-object v9, v7, LO/t0;->a:Lkotlin/jvm/internal/B;

    .line 27
    .line 28
    iget-object v10, v7, LO/t0;->e:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v10, LO/B0;

    .line 31
    .line 32
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move-object v14, v9

    .line 36
    move v9, v3

    .line 37
    move-object v3, v14

    .line 38
    move-object v15, v0

    .line 39
    move v14, v4

    .line 40
    move/from16 v17, v5

    .line 41
    .line 42
    move-object v4, v6

    .line 43
    move-object v5, v7

    .line 44
    move-object/from16 v0, p1

    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_1
    iget v0, v7, LO/t0;->c:I

    .line 57
    .line 58
    iget-object v9, v7, LO/t0;->a:Lkotlin/jvm/internal/B;

    .line 59
    .line 60
    iget-object v10, v7, LO/t0;->e:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v10, LO/B0;

    .line 63
    .line 64
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move-object v13, v1

    .line 68
    move-object v11, v2

    .line 69
    move v14, v4

    .line 70
    move/from16 v17, v5

    .line 71
    .line 72
    move-object v5, v7

    .line 73
    move-object v15, v9

    .line 74
    move v9, v3

    .line 75
    goto/16 :goto_2

    .line 76
    .line 77
    :cond_2
    iget-object v0, v7, LO/t0;->b:Lkotlin/jvm/internal/B;

    .line 78
    .line 79
    iget-object v9, v7, LO/t0;->a:Lkotlin/jvm/internal/B;

    .line 80
    .line 81
    iget-object v10, v7, LO/t0;->e:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v10, LO/B0;

    .line 84
    .line 85
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    move-object v11, v9

    .line 89
    move v9, v3

    .line 90
    move-object v3, v11

    .line 91
    move-object v15, v0

    .line 92
    move v14, v4

    .line 93
    move v11, v5

    .line 94
    move-object v4, v6

    .line 95
    move-object/from16 v0, p1

    .line 96
    .line 97
    goto/16 :goto_7

    .line 98
    .line 99
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iget-object v0, v7, LO/t0;->e:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, LO/B0;

    .line 105
    .line 106
    new-instance v9, Lkotlin/jvm/internal/B;

    .line 107
    .line 108
    invoke-direct {v9}, Lkotlin/jvm/internal/B;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-boolean v5, v9, Lkotlin/jvm/internal/B;->a:Z

    .line 112
    .line 113
    move-object v15, v9

    .line 114
    :goto_0
    iget-boolean v9, v15, Lkotlin/jvm/internal/B;->a:Z

    .line 115
    .line 116
    if-eqz v9, :cond_c

    .line 117
    .line 118
    const/4 v9, 0x0

    .line 119
    iput-boolean v9, v15, Lkotlin/jvm/internal/B;->a:Z

    .line 120
    .line 121
    iget v10, v2, Lkotlin/jvm/internal/C;->a:F

    .line 122
    .line 123
    iget-object v11, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v11, LI/n;

    .line 126
    .line 127
    iget-object v11, v11, LI/n;->b:Lz0/C0;

    .line 128
    .line 129
    invoke-virtual {v11}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v11

    .line 133
    check-cast v11, Ljava/lang/Number;

    .line 134
    .line 135
    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    sub-float/2addr v10, v11

    .line 140
    iget-object v11, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v11, LO/o0$a;

    .line 143
    .line 144
    iget-boolean v11, v11, LO/o0$a;->c:Z

    .line 145
    .line 146
    iget-object v12, v7, LO/t0;->k:LO/o0;

    .line 147
    .line 148
    if-nez v11, :cond_4

    .line 149
    .line 150
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 151
    .line 152
    .line 153
    move-result v11

    .line 154
    iget v13, v7, LO/t0;->j:F

    .line 155
    .line 156
    cmpg-float v11, v11, v13

    .line 157
    .line 158
    if-gez v11, :cond_5

    .line 159
    .line 160
    :cond_4
    move v9, v3

    .line 161
    move v14, v4

    .line 162
    move v11, v5

    .line 163
    move-object v4, v6

    .line 164
    move-object v5, v7

    .line 165
    move-object v7, v0

    .line 166
    goto/16 :goto_5

    .line 167
    .line 168
    :cond_5
    invoke-static {v10}, Ljava/lang/Math;->signum(F)F

    .line 169
    .line 170
    .line 171
    move-result v10

    .line 172
    mul-float/2addr v10, v13

    .line 173
    invoke-virtual {v12, v0, v10}, LO/o0;->c(LO/B0;F)F

    .line 174
    .line 175
    .line 176
    iget-object v11, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast v11, LI/n;

    .line 179
    .line 180
    iget-object v12, v11, LI/n;->b:Lz0/C0;

    .line 181
    .line 182
    invoke-virtual {v12}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v12

    .line 186
    check-cast v12, Ljava/lang/Number;

    .line 187
    .line 188
    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    .line 189
    .line 190
    .line 191
    move-result v12

    .line 192
    add-float/2addr v12, v10

    .line 193
    const/16 v10, 0x1e

    .line 194
    .line 195
    const/4 v13, 0x0

    .line 196
    invoke-static {v11, v12, v13, v10}, LGj/p;->e(LI/n;FFI)LI/n;

    .line 197
    .line 198
    .line 199
    move-result-object v10

    .line 200
    iput-object v10, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 201
    .line 202
    iget v11, v2, Lkotlin/jvm/internal/C;->a:F

    .line 203
    .line 204
    iget-object v10, v10, LI/n;->b:Lz0/C0;

    .line 205
    .line 206
    invoke-virtual {v10}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v10

    .line 210
    check-cast v10, Ljava/lang/Number;

    .line 211
    .line 212
    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    .line 213
    .line 214
    .line 215
    move-result v10

    .line 216
    sub-float/2addr v11, v10

    .line 217
    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    .line 218
    .line 219
    .line 220
    move-result v10

    .line 221
    iget v11, v7, LO/t0;->l:F

    .line 222
    .line 223
    div-float/2addr v10, v11

    .line 224
    invoke-static {v10}, Lqi/a;->b(F)I

    .line 225
    .line 226
    .line 227
    move-result v10

    .line 228
    const/16 v11, 0x64

    .line 229
    .line 230
    if-le v10, v11, :cond_6

    .line 231
    .line 232
    move v10, v11

    .line 233
    :cond_6
    iget-object v11, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v11, LI/n;

    .line 236
    .line 237
    iget v12, v2, Lkotlin/jvm/internal/C;->a:F

    .line 238
    .line 239
    move v13, v9

    .line 240
    new-instance v9, LO/s0;

    .line 241
    .line 242
    iget-object v14, v7, LO/t0;->x:LO/m1;

    .line 243
    .line 244
    move/from16 v16, v12

    .line 245
    .line 246
    iget-object v12, v7, LO/t0;->k:LO/o0;

    .line 247
    .line 248
    move/from16 v17, v10

    .line 249
    .line 250
    const/4 v10, 0x0

    .line 251
    move v3, v13

    .line 252
    move-object v13, v1

    .line 253
    move v1, v3

    .line 254
    move-object v3, v11

    .line 255
    move/from16 v5, v16

    .line 256
    .line 257
    move-object v11, v2

    .line 258
    move/from16 v2, v17

    .line 259
    .line 260
    invoke-direct/range {v9 .. v15}, LO/s0;-><init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    iput-object v0, v7, LO/t0;->e:Ljava/lang/Object;

    .line 264
    .line 265
    iput-object v15, v7, LO/t0;->a:Lkotlin/jvm/internal/B;

    .line 266
    .line 267
    const/4 v10, 0x0

    .line 268
    iput-object v10, v7, LO/t0;->b:Lkotlin/jvm/internal/B;

    .line 269
    .line 270
    iput v2, v7, LO/t0;->c:I

    .line 271
    .line 272
    iput v4, v7, LO/t0;->d:I

    .line 273
    .line 274
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    new-instance v10, Lkotlin/jvm/internal/C;

    .line 278
    .line 279
    invoke-direct {v10}, Lkotlin/jvm/internal/C;-><init>()V

    .line 280
    .line 281
    .line 282
    iget-object v14, v3, LI/n;->b:Lz0/C0;

    .line 283
    .line 284
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v14

    .line 288
    check-cast v14, Ljava/lang/Number;

    .line 289
    .line 290
    invoke-virtual {v14}, Ljava/lang/Number;->floatValue()F

    .line 291
    .line 292
    .line 293
    move-result v14

    .line 294
    iput v14, v10, Lkotlin/jvm/internal/C;->a:F

    .line 295
    .line 296
    new-instance v14, Ljava/lang/Float;

    .line 297
    .line 298
    invoke-direct {v14, v5}, Ljava/lang/Float;-><init>(F)V

    .line 299
    .line 300
    .line 301
    sget-object v5, LI/D;->d:LI/C;

    .line 302
    .line 303
    invoke-static {v2, v1, v5, v4}, LI/m;->f(IILI/B;I)LI/R0;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    move v5, v4

    .line 308
    new-instance v4, LO/n0;

    .line 309
    .line 310
    invoke-direct {v4, v10, v12, v0, v9}, LO/n0;-><init>(Lkotlin/jvm/internal/C;LO/o0;LO/B0;LO/s0;)V

    .line 311
    .line 312
    .line 313
    move-object v9, v0

    .line 314
    move-object v0, v3

    .line 315
    const/4 v3, 0x1

    .line 316
    move v10, v2

    .line 317
    const/16 v17, 0x1

    .line 318
    .line 319
    move-object v2, v1

    .line 320
    move-object v1, v14

    .line 321
    move v14, v5

    .line 322
    move-object v5, v7

    .line 323
    move-object v7, v9

    .line 324
    const/4 v9, 0x3

    .line 325
    invoke-static/range {v0 .. v5}, LI/v0;->e(LI/n;Ljava/lang/Float;LI/l;ZLoi/l;Lgi/c;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 330
    .line 331
    if-ne v0, v1, :cond_7

    .line 332
    .line 333
    goto :goto_1

    .line 334
    :cond_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 335
    .line 336
    :goto_1
    if-ne v0, v8, :cond_8

    .line 337
    .line 338
    goto/16 :goto_6

    .line 339
    .line 340
    :cond_8
    move v0, v10

    .line 341
    move-object v10, v7

    .line 342
    :goto_2
    iget-boolean v1, v15, Lkotlin/jvm/internal/B;->a:Z

    .line 343
    .line 344
    if-nez v1, :cond_a

    .line 345
    .line 346
    const-wide/16 v1, 0x32

    .line 347
    .line 348
    int-to-long v3, v0

    .line 349
    sub-long/2addr v1, v3

    .line 350
    iput-object v10, v5, LO/t0;->e:Ljava/lang/Object;

    .line 351
    .line 352
    iput-object v15, v5, LO/t0;->a:Lkotlin/jvm/internal/B;

    .line 353
    .line 354
    iput-object v15, v5, LO/t0;->b:Lkotlin/jvm/internal/B;

    .line 355
    .line 356
    iput v9, v5, LO/t0;->d:I

    .line 357
    .line 358
    iget-object v3, v5, LO/t0;->x:LO/m1;

    .line 359
    .line 360
    iget-object v0, v5, LO/t0;->k:LO/o0;

    .line 361
    .line 362
    move-object v7, v5

    .line 363
    move-object v4, v6

    .line 364
    move-wide v5, v1

    .line 365
    move-object v2, v11

    .line 366
    move-object v1, v13

    .line 367
    invoke-static/range {v0 .. v7}, LO/o0;->b(LO/o0;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/C;LO/m1;Lkotlin/jvm/internal/F;JLgi/c;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    move-object v5, v7

    .line 372
    if-ne v0, v8, :cond_9

    .line 373
    .line 374
    goto :goto_6

    .line 375
    :cond_9
    move-object v3, v15

    .line 376
    :goto_3
    check-cast v0, Ljava/lang/Boolean;

    .line 377
    .line 378
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    iput-boolean v0, v15, Lkotlin/jvm/internal/B;->a:Z

    .line 383
    .line 384
    move-object v15, v3

    .line 385
    move-object v6, v4

    .line 386
    move-object v7, v5

    .line 387
    move v3, v9

    .line 388
    move-object v0, v10

    .line 389
    :goto_4
    move v4, v14

    .line 390
    move/from16 v5, v17

    .line 391
    .line 392
    goto/16 :goto_0

    .line 393
    .line 394
    :cond_a
    move-object v7, v5

    .line 395
    move v3, v9

    .line 396
    move-object v0, v10

    .line 397
    move-object v2, v11

    .line 398
    move-object v1, v13

    .line 399
    goto :goto_4

    .line 400
    :goto_5
    invoke-virtual {v12, v7, v10}, LO/o0;->c(LO/B0;F)F

    .line 401
    .line 402
    .line 403
    iput-object v7, v5, LO/t0;->e:Ljava/lang/Object;

    .line 404
    .line 405
    iput-object v15, v5, LO/t0;->a:Lkotlin/jvm/internal/B;

    .line 406
    .line 407
    iput-object v15, v5, LO/t0;->b:Lkotlin/jvm/internal/B;

    .line 408
    .line 409
    iput v11, v5, LO/t0;->d:I

    .line 410
    .line 411
    const-wide/16 v12, 0x32

    .line 412
    .line 413
    iget-object v0, v5, LO/t0;->k:LO/o0;

    .line 414
    .line 415
    iget-object v3, v5, LO/t0;->x:LO/m1;

    .line 416
    .line 417
    move-object v10, v7

    .line 418
    move-object v7, v5

    .line 419
    move-wide v5, v12

    .line 420
    invoke-static/range {v0 .. v7}, LO/o0;->b(LO/o0;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/C;LO/m1;Lkotlin/jvm/internal/F;JLgi/c;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    if-ne v0, v8, :cond_b

    .line 425
    .line 426
    :goto_6
    return-object v8

    .line 427
    :cond_b
    move-object v3, v15

    .line 428
    :goto_7
    check-cast v0, Ljava/lang/Boolean;

    .line 429
    .line 430
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 431
    .line 432
    .line 433
    move-result v0

    .line 434
    iput-boolean v0, v15, Lkotlin/jvm/internal/B;->a:Z

    .line 435
    .line 436
    move-object/from16 v7, p0

    .line 437
    .line 438
    move-object v15, v3

    .line 439
    move-object v6, v4

    .line 440
    move v3, v9

    .line 441
    move-object v0, v10

    .line 442
    move v5, v11

    .line 443
    move v4, v14

    .line 444
    goto/16 :goto_0

    .line 445
    .line 446
    :cond_c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 447
    .line 448
    return-object v0
.end method
