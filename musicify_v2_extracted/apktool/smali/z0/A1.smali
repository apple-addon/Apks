.class public final Lz0/A1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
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
    c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1"
    f = "SnapshotFlow.kt"
    l = {
        0x8f,
        0x93,
        0xaa
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LF/L;

.field public b:Loi/l;

.field public c:LPj/h;

.field public d:LM0/e;

.field public e:Ljava/lang/Object;

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lz0/A1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lz0/A1;->h:Loi/a;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Lz0/A1;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/A1;->h:Loi/a;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lz0/A1;-><init>(Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lz0/A1;->g:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lz0/A1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lz0/A1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lz0/A1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x3

    .line 6
    const/4 v4, 0x1

    .line 7
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 8
    .line 9
    iget v6, v0, Lz0/A1;->f:I

    .line 10
    .line 11
    if-eqz v6, :cond_3

    .line 12
    .line 13
    if-eq v6, v4, :cond_2

    .line 14
    .line 15
    if-eq v6, v2, :cond_1

    .line 16
    .line 17
    if-ne v6, v3, :cond_0

    .line 18
    .line 19
    iget-object v1, v0, Lz0/A1;->e:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v6, v0, Lz0/A1;->d:LM0/e;

    .line 22
    .line 23
    iget-object v7, v0, Lz0/A1;->c:LPj/h;

    .line 24
    .line 25
    iget-object v8, v0, Lz0/A1;->b:Loi/l;

    .line 26
    .line 27
    iget-object v9, v0, Lz0/A1;->a:LF/L;

    .line 28
    .line 29
    iget-object v10, v0, Lz0/A1;->g:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v10, LQj/h;

    .line 32
    .line 33
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    move v2, v3

    .line 37
    move/from16 v17, v4

    .line 38
    .line 39
    move-object v4, v5

    .line 40
    goto/16 :goto_a

    .line 41
    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto/16 :goto_b

    .line 44
    .line 45
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v0

    .line 53
    :cond_1
    iget-object v1, v0, Lz0/A1;->e:Ljava/lang/Object;

    .line 54
    .line 55
    iget-object v6, v0, Lz0/A1;->d:LM0/e;

    .line 56
    .line 57
    iget-object v7, v0, Lz0/A1;->c:LPj/h;

    .line 58
    .line 59
    iget-object v8, v0, Lz0/A1;->b:Loi/l;

    .line 60
    .line 61
    iget-object v9, v0, Lz0/A1;->a:LF/L;

    .line 62
    .line 63
    iget-object v10, v0, Lz0/A1;->g:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v10, LQj/h;

    .line 66
    .line 67
    :try_start_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    .line 70
    move-object/from16 v11, p1

    .line 71
    .line 72
    goto/16 :goto_2

    .line 73
    .line 74
    :cond_2
    iget-object v1, v0, Lz0/A1;->e:Ljava/lang/Object;

    .line 75
    .line 76
    iget-object v6, v0, Lz0/A1;->d:LM0/e;

    .line 77
    .line 78
    iget-object v7, v0, Lz0/A1;->c:LPj/h;

    .line 79
    .line 80
    iget-object v8, v0, Lz0/A1;->b:Loi/l;

    .line 81
    .line 82
    iget-object v9, v0, Lz0/A1;->a:LF/L;

    .line 83
    .line 84
    iget-object v10, v0, Lz0/A1;->g:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v10, LQj/h;

    .line 87
    .line 88
    :try_start_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iget-object v6, v0, Lz0/A1;->g:Ljava/lang/Object;

    .line 96
    .line 97
    move-object v10, v6

    .line 98
    check-cast v10, LQj/h;

    .line 99
    .line 100
    new-instance v9, LF/L;

    .line 101
    .line 102
    const/4 v6, 0x0

    .line 103
    invoke-direct {v9, v6}, LF/L;-><init>(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    new-instance v8, LSb/w;

    .line 107
    .line 108
    invoke-direct {v8, v9, v1}, LSb/w;-><init>(Ljava/lang/Object;I)V

    .line 109
    .line 110
    .line 111
    const v7, 0x7fffffff

    .line 112
    .line 113
    .line 114
    invoke-static {v7, v1, v6}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    new-instance v1, Lcom/apple/android/music/ui/modal/a0;

    .line 119
    .line 120
    invoke-direct {v1, v7, v2}, Lcom/apple/android/music/ui/modal/a0;-><init>(Ljava/lang/Object;I)V

    .line 121
    .line 122
    .line 123
    sget-object v6, LM0/n;->a:LCk/J;

    .line 124
    .line 125
    invoke-static {v6}, LM0/n;->e(Loi/l;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    sget-object v6, LM0/n;->c:Ljava/lang/Object;

    .line 129
    .line 130
    monitor-enter v6

    .line 131
    :try_start_3
    sget-object v11, LM0/n;->h:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast v11, Ljava/util/Collection;

    .line 134
    .line 135
    invoke-static {v1, v11}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 136
    .line 137
    .line 138
    move-result-object v11

    .line 139
    sput-object v11, LM0/n;->h:Ljava/lang/Object;

    .line 140
    .line 141
    sget-object v11, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 142
    .line 143
    monitor-exit v6

    .line 144
    new-instance v6, LJ4/o3;

    .line 145
    .line 146
    invoke-direct {v6, v1, v4}, LJ4/o3;-><init>(Ljava/lang/Object;I)V

    .line 147
    .line 148
    .line 149
    :try_start_4
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v1, v8}, LM0/g;->u(Loi/l;)LM0/g;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    iget-object v11, v0, Lz0/A1;->h:Loi/a;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 158
    .line 159
    :try_start_5
    invoke-virtual {v1}, LM0/g;->j()LM0/g;

    .line 160
    .line 161
    .line 162
    move-result-object v12
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 163
    :try_start_6
    invoke-interface {v11}, Loi/a;->invoke()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v11
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 167
    :try_start_7
    invoke-static {v12}, LM0/g;->q(LM0/g;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 168
    .line 169
    .line 170
    :try_start_8
    invoke-virtual {v1}, LM0/g;->c()V

    .line 171
    .line 172
    .line 173
    iput-object v10, v0, Lz0/A1;->g:Ljava/lang/Object;

    .line 174
    .line 175
    iput-object v9, v0, Lz0/A1;->a:LF/L;

    .line 176
    .line 177
    iput-object v8, v0, Lz0/A1;->b:Loi/l;

    .line 178
    .line 179
    iput-object v7, v0, Lz0/A1;->c:LPj/h;

    .line 180
    .line 181
    iput-object v6, v0, Lz0/A1;->d:LM0/e;

    .line 182
    .line 183
    iput-object v11, v0, Lz0/A1;->e:Ljava/lang/Object;

    .line 184
    .line 185
    iput v4, v0, Lz0/A1;->f:I

    .line 186
    .line 187
    invoke-interface {v10, v11, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    if-ne v1, v5, :cond_4

    .line 192
    .line 193
    :goto_0
    move-object v4, v5

    .line 194
    goto/16 :goto_9

    .line 195
    .line 196
    :cond_4
    move-object v1, v11

    .line 197
    :goto_1
    iput-object v10, v0, Lz0/A1;->g:Ljava/lang/Object;

    .line 198
    .line 199
    iput-object v9, v0, Lz0/A1;->a:LF/L;

    .line 200
    .line 201
    iput-object v8, v0, Lz0/A1;->b:Loi/l;

    .line 202
    .line 203
    iput-object v7, v0, Lz0/A1;->c:LPj/h;

    .line 204
    .line 205
    iput-object v6, v0, Lz0/A1;->d:LM0/e;

    .line 206
    .line 207
    iput-object v1, v0, Lz0/A1;->e:Ljava/lang/Object;

    .line 208
    .line 209
    iput v2, v0, Lz0/A1;->f:I

    .line 210
    .line 211
    invoke-interface {v7, v0}, LPj/v;->F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v11

    .line 215
    if-ne v11, v5, :cond_5

    .line 216
    .line 217
    goto :goto_0

    .line 218
    :cond_5
    :goto_2
    check-cast v11, Ljava/util/Set;

    .line 219
    .line 220
    const/4 v13, 0x0

    .line 221
    :goto_3
    if-nez v13, :cond_c

    .line 222
    .line 223
    iget-object v13, v9, LF/X;->b:[Ljava/lang/Object;

    .line 224
    .line 225
    iget-object v14, v9, LF/X;->a:[J

    .line 226
    .line 227
    array-length v15, v14

    .line 228
    sub-int/2addr v15, v2

    .line 229
    if-ltz v15, :cond_a

    .line 230
    .line 231
    move-object/from16 v16, v13

    .line 232
    .line 233
    const/4 v2, 0x0

    .line 234
    :goto_4
    aget-wide v12, v14, v2

    .line 235
    .line 236
    move/from16 v17, v4

    .line 237
    .line 238
    move-object/from16 v18, v5

    .line 239
    .line 240
    not-long v4, v12

    .line 241
    const/16 v19, 0x7

    .line 242
    .line 243
    shl-long v4, v4, v19

    .line 244
    .line 245
    and-long/2addr v4, v12

    .line 246
    const-wide v19, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    and-long v4, v4, v19

    .line 252
    .line 253
    cmp-long v4, v4, v19

    .line 254
    .line 255
    if-eqz v4, :cond_9

    .line 256
    .line 257
    sub-int v4, v2, v15

    .line 258
    .line 259
    not-int v4, v4

    .line 260
    ushr-int/lit8 v4, v4, 0x1f

    .line 261
    .line 262
    const/16 v5, 0x8

    .line 263
    .line 264
    rsub-int/lit8 v4, v4, 0x8

    .line 265
    .line 266
    move/from16 v19, v3

    .line 267
    .line 268
    const/4 v3, 0x0

    .line 269
    :goto_5
    if-ge v3, v4, :cond_8

    .line 270
    .line 271
    const-wide/16 v20, 0xff

    .line 272
    .line 273
    and-long v20, v12, v20

    .line 274
    .line 275
    const-wide/16 v22, 0x80

    .line 276
    .line 277
    cmp-long v20, v20, v22

    .line 278
    .line 279
    if-gez v20, :cond_6

    .line 280
    .line 281
    shl-int/lit8 v20, v2, 0x3

    .line 282
    .line 283
    add-int v20, v20, v3

    .line 284
    .line 285
    move/from16 v21, v5

    .line 286
    .line 287
    aget-object v5, v16, v20

    .line 288
    .line 289
    invoke-interface {v11, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v5

    .line 293
    if-eqz v5, :cond_7

    .line 294
    .line 295
    goto :goto_7

    .line 296
    :cond_6
    move/from16 v21, v5

    .line 297
    .line 298
    :cond_7
    shr-long v12, v12, v21

    .line 299
    .line 300
    add-int/lit8 v3, v3, 0x1

    .line 301
    .line 302
    move/from16 v5, v21

    .line 303
    .line 304
    goto :goto_5

    .line 305
    :cond_8
    move v3, v5

    .line 306
    if-ne v4, v3, :cond_b

    .line 307
    .line 308
    goto :goto_6

    .line 309
    :cond_9
    move/from16 v19, v3

    .line 310
    .line 311
    :goto_6
    if-eq v2, v15, :cond_b

    .line 312
    .line 313
    add-int/lit8 v2, v2, 0x1

    .line 314
    .line 315
    move/from16 v4, v17

    .line 316
    .line 317
    move-object/from16 v5, v18

    .line 318
    .line 319
    move/from16 v3, v19

    .line 320
    .line 321
    goto :goto_4

    .line 322
    :cond_a
    move/from16 v19, v3

    .line 323
    .line 324
    move/from16 v17, v4

    .line 325
    .line 326
    move-object/from16 v18, v5

    .line 327
    .line 328
    :cond_b
    const/4 v13, 0x0

    .line 329
    goto :goto_8

    .line 330
    :cond_c
    move/from16 v19, v3

    .line 331
    .line 332
    move/from16 v17, v4

    .line 333
    .line 334
    move-object/from16 v18, v5

    .line 335
    .line 336
    :goto_7
    move/from16 v13, v17

    .line 337
    .line 338
    :goto_8
    invoke-interface {v7}, LPj/v;->B()Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    invoke-static {v2}, LPj/l;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    move-object v11, v2

    .line 347
    check-cast v11, Ljava/util/Set;

    .line 348
    .line 349
    if-nez v11, :cond_f

    .line 350
    .line 351
    if-eqz v13, :cond_e

    .line 352
    .line 353
    invoke-virtual {v9}, LF/L;->e()V

    .line 354
    .line 355
    .line 356
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    invoke-virtual {v2, v8}, LM0/g;->u(Loi/l;)LM0/g;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    iget-object v3, v0, Lz0/A1;->h:Loi/a;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 365
    .line 366
    :try_start_9
    invoke-virtual {v2}, LM0/g;->j()LM0/g;

    .line 367
    .line 368
    .line 369
    move-result-object v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 370
    :try_start_a
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 374
    :try_start_b
    invoke-static {v4}, LM0/g;->q(LM0/g;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 375
    .line 376
    .line 377
    :try_start_c
    invoke-virtual {v2}, LM0/g;->c()V

    .line 378
    .line 379
    .line 380
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    move-result v2

    .line 384
    if-nez v2, :cond_e

    .line 385
    .line 386
    iput-object v10, v0, Lz0/A1;->g:Ljava/lang/Object;

    .line 387
    .line 388
    iput-object v9, v0, Lz0/A1;->a:LF/L;

    .line 389
    .line 390
    iput-object v8, v0, Lz0/A1;->b:Loi/l;

    .line 391
    .line 392
    iput-object v7, v0, Lz0/A1;->c:LPj/h;

    .line 393
    .line 394
    iput-object v6, v0, Lz0/A1;->d:LM0/e;

    .line 395
    .line 396
    iput-object v3, v0, Lz0/A1;->e:Ljava/lang/Object;

    .line 397
    .line 398
    move/from16 v2, v19

    .line 399
    .line 400
    iput v2, v0, Lz0/A1;->f:I

    .line 401
    .line 402
    invoke-interface {v10, v3, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 406
    move-object/from16 v4, v18

    .line 407
    .line 408
    if-ne v1, v4, :cond_d

    .line 409
    .line 410
    :goto_9
    return-object v4

    .line 411
    :cond_d
    move-object v1, v3

    .line 412
    :goto_a
    move v3, v2

    .line 413
    move-object v5, v4

    .line 414
    move/from16 v4, v17

    .line 415
    .line 416
    const/4 v2, 0x2

    .line 417
    goto/16 :goto_1

    .line 418
    .line 419
    :cond_e
    move-object/from16 v4, v18

    .line 420
    .line 421
    move/from16 v2, v19

    .line 422
    .line 423
    goto :goto_a

    .line 424
    :catchall_1
    move-exception v0

    .line 425
    :try_start_d
    invoke-static {v4}, LM0/g;->q(LM0/g;)V

    .line 426
    .line 427
    .line 428
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 429
    :catchall_2
    move-exception v0

    .line 430
    :try_start_e
    invoke-virtual {v2}, LM0/g;->c()V

    .line 431
    .line 432
    .line 433
    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 434
    :cond_f
    move/from16 v4, v17

    .line 435
    .line 436
    move-object/from16 v5, v18

    .line 437
    .line 438
    move/from16 v3, v19

    .line 439
    .line 440
    const/4 v2, 0x2

    .line 441
    goto/16 :goto_3

    .line 442
    .line 443
    :catchall_3
    move-exception v0

    .line 444
    :try_start_f
    invoke-static {v12}, LM0/g;->q(LM0/g;)V

    .line 445
    .line 446
    .line 447
    throw v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_4

    .line 448
    :catchall_4
    move-exception v0

    .line 449
    :try_start_10
    invoke-virtual {v1}, LM0/g;->c()V

    .line 450
    .line 451
    .line 452
    throw v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 453
    :goto_b
    invoke-interface {v6}, LM0/e;->dispose()V

    .line 454
    .line 455
    .line 456
    throw v0

    .line 457
    :catchall_5
    move-exception v0

    .line 458
    monitor-exit v6

    .line 459
    throw v0
.end method
