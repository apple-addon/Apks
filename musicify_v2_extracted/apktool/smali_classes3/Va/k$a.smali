.class public final LVa/k$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LVa/k;->e(Lkotlin/Pair;LTa/n;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LVa/k$a$a;
    }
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
    c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1"
    f = "MetalShaderGenerationBubble.kt"
    l = {
        0x87,
        0x92,
        0xa0,
        0xac,
        0xb3,
        0xbb
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LTa/g;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LTa/f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LI/c<",
            "LO1/f;",
            "LI/o;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic g:Lz0/t0;

.field public final synthetic h:Lz0/r0;


# direct methods
.method public constructor <init>(ZLjava/util/List;Ljava/util/List;Lz0/t0;Lz0/r0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LVa/k$a;->d:Z

    .line 2
    .line 3
    iput-object p2, p0, LVa/k$a;->e:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, LVa/k$a;->f:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, LVa/k$a;->g:Lz0/t0;

    .line 8
    .line 9
    iput-object p5, p0, LVa/k$a;->h:Lz0/r0;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    new-instance v0, LVa/k$a;

    .line 2
    .line 3
    iget-object v4, p0, LVa/k$a;->g:Lz0/t0;

    .line 4
    .line 5
    iget-object v2, p0, LVa/k$a;->e:Ljava/util/List;

    .line 6
    .line 7
    iget-object v3, p0, LVa/k$a;->f:Ljava/util/List;

    .line 8
    .line 9
    iget-boolean v1, p0, LVa/k$a;->d:Z

    .line 10
    .line 11
    iget-object v5, p0, LVa/k$a;->h:Lz0/r0;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LVa/k$a;-><init>(ZLjava/util/List;Ljava/util/List;Lz0/t0;Lz0/r0;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, LVa/k$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LVa/k$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LVa/k$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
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
    iget v2, v0, LVa/k$a;->b:I

    .line 6
    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x1

    .line 10
    iget-object v8, v0, LVa/k$a;->e:Ljava/util/List;

    .line 11
    .line 12
    iget-object v9, v0, LVa/k$a;->h:Lz0/r0;

    .line 13
    .line 14
    packed-switch v2, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw v0

    .line 25
    :pswitch_0
    iget-object v2, v0, LVa/k$a;->a:LTa/g;

    .line 26
    .line 27
    iget-object v10, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v10, LNj/G;

    .line 30
    .line 31
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/16 v19, 0x0

    .line 35
    .line 36
    goto/16 :goto_a

    .line 37
    .line 38
    :pswitch_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_4

    .line 42
    .line 43
    :pswitch_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_5

    .line 47
    .line 48
    :pswitch_3
    iget-object v2, v0, LVa/k$a;->a:LTa/g;

    .line 49
    .line 50
    iget-object v10, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v10, LNj/G;

    .line 53
    .line 54
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    move-object/from16 v3, p1

    .line 58
    .line 59
    const/16 v19, 0x0

    .line 60
    .line 61
    goto/16 :goto_6

    .line 62
    .line 63
    :pswitch_4
    iget-object v2, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v2, LNj/G;

    .line 66
    .line 67
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    move-object v10, v2

    .line 71
    const/16 v19, 0x0

    .line 72
    .line 73
    move-object/from16 v2, p1

    .line 74
    .line 75
    goto/16 :goto_7

    .line 76
    .line 77
    :pswitch_5
    iget-object v2, v0, LVa/k$a;->a:LTa/g;

    .line 78
    .line 79
    iget-object v10, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v10, LNj/G;

    .line 82
    .line 83
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    const/16 v19, 0x0

    .line 87
    .line 88
    goto/16 :goto_3

    .line 89
    .line 90
    :pswitch_6
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object v2, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v2, LNj/G;

    .line 96
    .line 97
    iget-object v10, v0, LVa/k$a;->g:Lz0/t0;

    .line 98
    .line 99
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v11

    .line 103
    check-cast v11, LTa/a;

    .line 104
    .line 105
    iget-object v11, v11, LTa/a;->a:Ljava/lang/Enum;

    .line 106
    .line 107
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v10

    .line 111
    check-cast v10, LTa/a;

    .line 112
    .line 113
    iget-object v10, v10, LTa/a;->b:LTa/c;

    .line 114
    .line 115
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    iget-boolean v10, v0, LVa/k$a;->d:Z

    .line 122
    .line 123
    if-eqz v10, :cond_14

    .line 124
    .line 125
    sget-object v10, LTa/s;->a:LTa/s;

    .line 126
    .line 127
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    sget-object v10, LTa/s;->d:LQj/l0;

    .line 131
    .line 132
    iget-object v10, v10, LQj/l0;->a:LQj/j0;

    .line 133
    .line 134
    invoke-interface {v10}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v10

    .line 138
    check-cast v10, LTa/a;

    .line 139
    .line 140
    iget-object v10, v10, LTa/a;->a:Ljava/lang/Enum;

    .line 141
    .line 142
    check-cast v10, LTa/g;

    .line 143
    .line 144
    move-object/from16 v16, v2

    .line 145
    .line 146
    :cond_0
    sget-object v2, LTa/s;->a:LTa/s;

    .line 147
    .line 148
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    sget-object v11, LTa/s;->d:LQj/l0;

    .line 152
    .line 153
    iget-object v12, v11, LQj/l0;->a:LQj/j0;

    .line 154
    .line 155
    invoke-interface {v12}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v12

    .line 159
    check-cast v12, LTa/a;

    .line 160
    .line 161
    iget-object v12, v12, LTa/a;->a:Ljava/lang/Enum;

    .line 162
    .line 163
    check-cast v12, LTa/g;

    .line 164
    .line 165
    if-eq v12, v10, :cond_2

    .line 166
    .line 167
    sget-object v13, LTa/g;->EXIT:LTa/g;

    .line 168
    .line 169
    if-eq v12, v13, :cond_1

    .line 170
    .line 171
    sget-object v13, LTa/g;->CANCEL:LTa/g;

    .line 172
    .line 173
    if-ne v12, v13, :cond_2

    .line 174
    .line 175
    :cond_1
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-object v10, v12

    .line 182
    :cond_2
    iget-object v11, v11, LQj/l0;->a:LQj/j0;

    .line 183
    .line 184
    invoke-interface {v11}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v11

    .line 188
    check-cast v11, LTa/a;

    .line 189
    .line 190
    iget-object v11, v11, LTa/a;->b:LTa/c;

    .line 191
    .line 192
    invoke-interface {v9}, Lz0/r0;->p()I

    .line 193
    .line 194
    .line 195
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    invoke-interface {v9}, Lz0/r0;->p()I

    .line 202
    .line 203
    .line 204
    move-result v11

    .line 205
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    new-instance v12, Ljava/util/ArrayList;

    .line 209
    .line 210
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 211
    .line 212
    .line 213
    sget-object v13, LTa/g;->ENTRY:LTa/g;

    .line 214
    .line 215
    if-eq v10, v13, :cond_4

    .line 216
    .line 217
    sget-object v13, LTa/g;->WAIT:LTa/g;

    .line 218
    .line 219
    if-eq v10, v13, :cond_4

    .line 220
    .line 221
    sget-object v13, LTa/g;->EXIT:LTa/g;

    .line 222
    .line 223
    if-eq v10, v13, :cond_4

    .line 224
    .line 225
    sget-object v13, LTa/g;->CANCEL:LTa/g;

    .line 226
    .line 227
    if-ne v10, v13, :cond_3

    .line 228
    .line 229
    goto :goto_0

    .line 230
    :cond_3
    move v7, v11

    .line 231
    move-object v3, v12

    .line 232
    move-object/from16 v12, v16

    .line 233
    .line 234
    const/16 v19, 0x0

    .line 235
    .line 236
    goto :goto_1

    .line 237
    :cond_4
    :goto_0
    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v13

    .line 241
    check-cast v13, LTa/f;

    .line 242
    .line 243
    iget-object v13, v13, LTa/f;->b:LTa/b;

    .line 244
    .line 245
    invoke-static {v10}, LVa/k;->j(LTa/g;)F

    .line 246
    .line 247
    .line 248
    move-result v14

    .line 249
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 250
    .line 251
    .line 252
    move-result-object v14

    .line 253
    move-object v15, v12

    .line 254
    move-object v12, v14

    .line 255
    invoke-static {v10}, LVa/k;->g(LTa/g;)LI/A;

    .line 256
    .line 257
    .line 258
    move-result-object v14

    .line 259
    move/from16 v17, v11

    .line 260
    .line 261
    move-object v11, v13

    .line 262
    move-object v13, v12

    .line 263
    move-object/from16 v18, v15

    .line 264
    .line 265
    move-object v15, v14

    .line 266
    move/from16 v7, v17

    .line 267
    .line 268
    move-object/from16 v3, v18

    .line 269
    .line 270
    const/16 v19, 0x0

    .line 271
    .line 272
    invoke-static/range {v11 .. v16}, LL0/a;->h(LTa/b;Ljava/lang/Float;Ljava/lang/Float;LI/l;LI/l;LNj/G;)Ljava/util/ArrayList;

    .line 273
    .line 274
    .line 275
    move-result-object v11

    .line 276
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 277
    .line 278
    .line 279
    invoke-interface {v8, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v11

    .line 283
    check-cast v11, LTa/f;

    .line 284
    .line 285
    iget-object v11, v11, LTa/f;->d:LTa/b;

    .line 286
    .line 287
    invoke-static {v10}, LVa/k;->i(LTa/g;)F

    .line 288
    .line 289
    .line 290
    move-result v12

    .line 291
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 292
    .line 293
    .line 294
    move-result-object v12

    .line 295
    invoke-static {v10}, LVa/k;->f(LTa/g;)LI/A;

    .line 296
    .line 297
    .line 298
    move-result-object v14

    .line 299
    move-object v13, v12

    .line 300
    move-object v15, v14

    .line 301
    invoke-static/range {v11 .. v16}, LL0/a;->h(LTa/b;Ljava/lang/Float;Ljava/lang/Float;LI/l;LI/l;LNj/G;)Ljava/util/ArrayList;

    .line 302
    .line 303
    .line 304
    move-result-object v11

    .line 305
    move-object/from16 v12, v16

    .line 306
    .line 307
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 308
    .line 309
    .line 310
    new-instance v11, LVa/l;

    .line 311
    .line 312
    iget-object v13, v0, LVa/k$a;->f:Ljava/util/List;

    .line 313
    .line 314
    invoke-direct {v11, v13, v7, v10, v5}, LVa/l;-><init>(Ljava/util/List;ILTa/g;Lkotlin/coroutines/Continuation;)V

    .line 315
    .line 316
    .line 317
    invoke-static {v12, v5, v5, v11, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 318
    .line 319
    .line 320
    move-result-object v11

    .line 321
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    :goto_1
    sget-object v11, LTa/g;->CANCEL:LTa/g;

    .line 325
    .line 326
    if-ne v10, v11, :cond_5

    .line 327
    .line 328
    add-int/lit8 v11, v7, 0x2

    .line 329
    .line 330
    rem-int/2addr v11, v4

    .line 331
    add-int/lit8 v7, v7, 0x1

    .line 332
    .line 333
    rem-int/2addr v7, v4

    .line 334
    invoke-interface {v8, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v7

    .line 338
    check-cast v7, LTa/f;

    .line 339
    .line 340
    iget-object v7, v7, LTa/f;->d:LTa/b;

    .line 341
    .line 342
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 343
    .line 344
    .line 345
    move-result-object v13

    .line 346
    invoke-static {v7, v13, v12}, LL0/a;->v(LTa/b;Ljava/lang/Float;LNj/G;)V

    .line 347
    .line 348
    .line 349
    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v7

    .line 353
    check-cast v7, LTa/f;

    .line 354
    .line 355
    iget-object v7, v7, LTa/f;->d:LTa/b;

    .line 356
    .line 357
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 358
    .line 359
    .line 360
    move-result-object v11

    .line 361
    invoke-static {v7, v11, v12}, LL0/a;->v(LTa/b;Ljava/lang/Float;LNj/G;)V

    .line 362
    .line 363
    .line 364
    goto :goto_2

    .line 365
    :cond_5
    sget-object v11, LTa/g;->EXIT:LTa/g;

    .line 366
    .line 367
    if-ne v10, v11, :cond_6

    .line 368
    .line 369
    add-int/lit8 v11, v7, 0x1

    .line 370
    .line 371
    rem-int/2addr v11, v4

    .line 372
    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v7

    .line 376
    check-cast v7, LTa/f;

    .line 377
    .line 378
    iget-object v7, v7, LTa/f;->d:LTa/b;

    .line 379
    .line 380
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 381
    .line 382
    .line 383
    move-result-object v11

    .line 384
    invoke-static {v7, v11, v12}, LL0/a;->v(LTa/b;Ljava/lang/Float;LNj/G;)V

    .line 385
    .line 386
    .line 387
    :cond_6
    :goto_2
    iput-object v12, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 388
    .line 389
    iput-object v10, v0, LVa/k$a;->a:LTa/g;

    .line 390
    .line 391
    iput v6, v0, LVa/k$a;->b:I

    .line 392
    .line 393
    invoke-virtual {v2, v10, v3, v0}, LTa/s;->b(LTa/g;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    if-ne v2, v1, :cond_7

    .line 398
    .line 399
    goto/16 :goto_9

    .line 400
    .line 401
    :cond_7
    move-object v2, v10

    .line 402
    move-object v10, v12

    .line 403
    :goto_3
    sget-object v3, LTa/g;->CANCEL:LTa/g;

    .line 404
    .line 405
    if-ne v2, v3, :cond_8

    .line 406
    .line 407
    sget-object v3, LTa/s;->a:LTa/s;

    .line 408
    .line 409
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 410
    .line 411
    .line 412
    sget-object v3, LTa/s;->j:LNj/s;

    .line 413
    .line 414
    if-eqz v3, :cond_8

    .line 415
    .line 416
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 417
    .line 418
    invoke-virtual {v3, v7}, LNj/x0;->m0(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    :cond_8
    sget-object v3, LVa/k$a$a;->a:[I

    .line 422
    .line 423
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 424
    .line 425
    .line 426
    move-result v7

    .line 427
    aget v3, v3, v7

    .line 428
    .line 429
    const-wide/16 v11, 0x1f4

    .line 430
    .line 431
    if-eq v3, v6, :cond_f

    .line 432
    .line 433
    const/4 v7, 0x2

    .line 434
    if-eq v3, v7, :cond_d

    .line 435
    .line 436
    const/4 v2, 0x4

    .line 437
    if-eq v3, v4, :cond_b

    .line 438
    .line 439
    if-eq v3, v2, :cond_9

    .line 440
    .line 441
    goto/16 :goto_d

    .line 442
    .line 443
    :cond_9
    iput-object v5, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 444
    .line 445
    iput-object v5, v0, LVa/k$a;->a:LTa/g;

    .line 446
    .line 447
    const/4 v2, 0x5

    .line 448
    iput v2, v0, LVa/k$a;->b:I

    .line 449
    .line 450
    invoke-static {v11, v12, v0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    if-ne v0, v1, :cond_a

    .line 455
    .line 456
    goto/16 :goto_9

    .line 457
    .line 458
    :cond_a
    :goto_4
    sget-object v0, LTa/s;->a:LTa/s;

    .line 459
    .line 460
    sget-object v1, LTa/g;->NONE:LTa/g;

    .line 461
    .line 462
    sget-object v2, LTa/c;->STOPPED:LTa/c;

    .line 463
    .line 464
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 465
    .line 466
    .line 467
    invoke-static {v1, v2}, LTa/s;->i(LTa/g;LTa/c;)V

    .line 468
    .line 469
    .line 470
    goto/16 :goto_d

    .line 471
    .line 472
    :cond_b
    iput-object v5, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 473
    .line 474
    iput-object v5, v0, LVa/k$a;->a:LTa/g;

    .line 475
    .line 476
    iput v2, v0, LVa/k$a;->b:I

    .line 477
    .line 478
    const-wide/16 v2, 0x1388

    .line 479
    .line 480
    invoke-static {v2, v3, v0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    if-ne v0, v1, :cond_c

    .line 485
    .line 486
    goto/16 :goto_9

    .line 487
    .line 488
    :cond_c
    :goto_5
    sget-object v0, LTa/s;->a:LTa/s;

    .line 489
    .line 490
    sget-object v1, LTa/g;->NONE:LTa/g;

    .line 491
    .line 492
    sget-object v2, LTa/c;->STOPPED:LTa/c;

    .line 493
    .line 494
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 495
    .line 496
    .line 497
    invoke-static {v1, v2}, LTa/s;->i(LTa/g;LTa/c;)V

    .line 498
    .line 499
    .line 500
    goto/16 :goto_d

    .line 501
    .line 502
    :cond_d
    new-instance v3, LVa/k$a$c;

    .line 503
    .line 504
    const/4 v7, 0x2

    .line 505
    invoke-direct {v3, v7, v5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 506
    .line 507
    .line 508
    iput-object v10, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 509
    .line 510
    iput-object v2, v0, LVa/k$a;->a:LTa/g;

    .line 511
    .line 512
    iput v4, v0, LVa/k$a;->b:I

    .line 513
    .line 514
    const-wide/16 v11, 0x8ca

    .line 515
    .line 516
    invoke-static {v11, v12, v3, v0}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v3

    .line 520
    if-ne v3, v1, :cond_e

    .line 521
    .line 522
    goto :goto_9

    .line 523
    :cond_e
    :goto_6
    check-cast v3, LTa/g;

    .line 524
    .line 525
    if-eqz v3, :cond_12

    .line 526
    .line 527
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 528
    .line 529
    .line 530
    move-object/from16 v16, v10

    .line 531
    .line 532
    move-object v10, v3

    .line 533
    goto :goto_b

    .line 534
    :cond_f
    new-instance v2, LVa/k$a$b;

    .line 535
    .line 536
    const/4 v7, 0x2

    .line 537
    invoke-direct {v2, v7, v5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 538
    .line 539
    .line 540
    iput-object v10, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 541
    .line 542
    iput-object v5, v0, LVa/k$a;->a:LTa/g;

    .line 543
    .line 544
    iput v7, v0, LVa/k$a;->b:I

    .line 545
    .line 546
    invoke-static {v11, v12, v2, v0}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v2

    .line 550
    if-ne v2, v1, :cond_10

    .line 551
    .line 552
    goto :goto_9

    .line 553
    :cond_10
    :goto_7
    check-cast v2, LTa/g;

    .line 554
    .line 555
    if-eqz v2, :cond_11

    .line 556
    .line 557
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    :goto_8
    move-object/from16 v16, v10

    .line 561
    .line 562
    move-object v10, v2

    .line 563
    goto :goto_b

    .line 564
    :cond_11
    sget-object v2, LTa/s;->a:LTa/s;

    .line 565
    .line 566
    sget-object v3, LTa/g;->WAIT:LTa/g;

    .line 567
    .line 568
    sget-object v7, LTa/c;->RUNNING:LTa/c;

    .line 569
    .line 570
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 571
    .line 572
    .line 573
    invoke-static {v3, v7}, LTa/s;->i(LTa/g;LTa/c;)V

    .line 574
    .line 575
    .line 576
    move-object v2, v3

    .line 577
    :cond_12
    sget-object v3, LTa/s;->a:LTa/s;

    .line 578
    .line 579
    iput-object v10, v0, LVa/k$a;->c:Ljava/lang/Object;

    .line 580
    .line 581
    iput-object v2, v0, LVa/k$a;->a:LTa/g;

    .line 582
    .line 583
    const/4 v7, 0x6

    .line 584
    iput v7, v0, LVa/k$a;->b:I

    .line 585
    .line 586
    invoke-virtual {v3, v0}, LTa/s;->c(Lgi/c;)Ljava/lang/Object;

    .line 587
    .line 588
    .line 589
    move-result-object v3

    .line 590
    if-ne v3, v1, :cond_13

    .line 591
    .line 592
    :goto_9
    return-object v1

    .line 593
    :cond_13
    :goto_a
    invoke-interface {v9}, Lz0/r0;->p()I

    .line 594
    .line 595
    .line 596
    move-result v3

    .line 597
    add-int/2addr v3, v6

    .line 598
    rem-int/2addr v3, v4

    .line 599
    invoke-interface {v9, v3}, Lz0/r0;->f(I)V

    .line 600
    .line 601
    .line 602
    goto :goto_8

    .line 603
    :goto_b
    sget-object v2, LTa/s;->a:LTa/s;

    .line 604
    .line 605
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 606
    .line 607
    .line 608
    sget-object v2, LTa/s;->d:LQj/l0;

    .line 609
    .line 610
    iget-object v2, v2, LQj/l0;->a:LQj/j0;

    .line 611
    .line 612
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object v2

    .line 616
    check-cast v2, LTa/a;

    .line 617
    .line 618
    iget-object v2, v2, LTa/a;->b:LTa/c;

    .line 619
    .line 620
    sget-object v3, LTa/c;->RUNNING:LTa/c;

    .line 621
    .line 622
    if-eq v2, v3, :cond_0

    .line 623
    .line 624
    goto :goto_d

    .line 625
    :cond_14
    const/16 v19, 0x0

    .line 626
    .line 627
    check-cast v8, Ljava/lang/Iterable;

    .line 628
    .line 629
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 630
    .line 631
    .line 632
    move-result-object v0

    .line 633
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 634
    .line 635
    .line 636
    move-result v1

    .line 637
    if-eqz v1, :cond_15

    .line 638
    .line 639
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v1

    .line 643
    check-cast v1, LTa/f;

    .line 644
    .line 645
    iget-object v3, v1, LTa/f;->b:LTa/b;

    .line 646
    .line 647
    new-instance v4, Ljava/lang/Float;

    .line 648
    .line 649
    const v5, 0x3f4ccccd    # 0.8f

    .line 650
    .line 651
    .line 652
    invoke-direct {v4, v5}, Ljava/lang/Float;-><init>(F)V

    .line 653
    .line 654
    .line 655
    invoke-static {v3, v4, v2}, LL0/a;->v(LTa/b;Ljava/lang/Float;LNj/G;)V

    .line 656
    .line 657
    .line 658
    new-instance v3, Ljava/lang/Float;

    .line 659
    .line 660
    move/from16 v4, v19

    .line 661
    .line 662
    invoke-direct {v3, v4}, Ljava/lang/Float;-><init>(F)V

    .line 663
    .line 664
    .line 665
    iget-object v1, v1, LTa/f;->d:LTa/b;

    .line 666
    .line 667
    invoke-static {v1, v3, v2}, LL0/a;->v(LTa/b;Ljava/lang/Float;LNj/G;)V

    .line 668
    .line 669
    .line 670
    move/from16 v19, v4

    .line 671
    .line 672
    goto :goto_c

    .line 673
    :cond_15
    const/4 v7, 0x2

    .line 674
    invoke-interface {v9, v7}, Lz0/r0;->f(I)V

    .line 675
    .line 676
    .line 677
    :goto_d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 678
    .line 679
    return-object v0

    .line 680
    nop

    .line 681
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
