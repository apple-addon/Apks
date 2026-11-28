.class public final LVb/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic H:Ljava/lang/String;

.field public final synthetic L:Ljava/lang/String;

.field public final synthetic M:Z

.field public final synthetic Q:Z

.field public final synthetic T:Ljava/lang/String;

.field public final synthetic a:La0/g;

.field public final synthetic b:Lmh/w;

.field public final synthetic c:Z

.field public final synthetic d:F

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LV0/y;

.field public final synthetic g:Z

.field public final synthetic h:I

.field public final synthetic j:LSb/i5;

.field public final synthetic k:Z

.field public final synthetic l:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic y:LG5/f;


# direct methods
.method public constructor <init>(La0/g;Lmh/w;ZFLjava/lang/String;LV0/y;ZILSb/i5;ZLoi/l;Lcom/apple/android/music/mediaapi/models/MediaEntity;LG5/f;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/g;->a:La0/g;

    .line 5
    .line 6
    iput-object p2, p0, LVb/g;->b:Lmh/w;

    .line 7
    .line 8
    iput-boolean p3, p0, LVb/g;->c:Z

    .line 9
    .line 10
    iput p4, p0, LVb/g;->d:F

    .line 11
    .line 12
    iput-object p5, p0, LVb/g;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LVb/g;->f:LV0/y;

    .line 15
    .line 16
    iput-boolean p7, p0, LVb/g;->g:Z

    .line 17
    .line 18
    iput p8, p0, LVb/g;->h:I

    .line 19
    .line 20
    iput-object p9, p0, LVb/g;->j:LSb/i5;

    .line 21
    .line 22
    iput-boolean p10, p0, LVb/g;->k:Z

    .line 23
    .line 24
    iput-object p11, p0, LVb/g;->l:Loi/l;

    .line 25
    .line 26
    iput-object p12, p0, LVb/g;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    iput-object p13, p0, LVb/g;->y:LG5/f;

    .line 29
    .line 30
    iput-object p14, p0, LVb/g;->H:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p15, p0, LVb/g;->L:Ljava/lang/String;

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput-boolean p1, p0, LVb/g;->M:Z

    .line 37
    .line 38
    move/from16 p1, p17

    .line 39
    .line 40
    iput-boolean p1, p0, LVb/g;->Q:Z

    .line 41
    .line 42
    move-object/from16 p1, p18

    .line 43
    .line 44
    iput-object p1, p0, LVb/g;->T:Ljava/lang/String;

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v14, p2

    .line 8
    .line 9
    check-cast v14, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$Card"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/16 v1, 0x11

    .line 25
    .line 26
    and-int/2addr v2, v1

    .line 27
    const/16 v3, 0x10

    .line 28
    .line 29
    if-ne v2, v3, :cond_1

    .line 30
    .line 31
    invoke-interface {v14}, Lz0/n;->j()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-interface {v14}, Lz0/n;->I()V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_c

    .line 42
    .line 43
    :cond_1
    :goto_0
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 44
    .line 45
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-static {v3, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-interface {v14}, Lz0/n;->m()J

    .line 53
    .line 54
    .line 55
    move-result-wide v5

    .line 56
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    invoke-interface {v14}, Lz0/n;->q()Lz0/J0;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-static {v2, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 69
    .line 70
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 74
    .line 75
    invoke-interface {v14}, Lz0/n;->k()Lz0/c;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    const/4 v10, 0x0

    .line 80
    if-eqz v9, :cond_11

    .line 81
    .line 82
    invoke-interface {v14}, Lz0/n;->G()V

    .line 83
    .line 84
    .line 85
    invoke-interface {v14}, Lz0/n;->g()Z

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    if-eqz v9, :cond_2

    .line 90
    .line 91
    invoke-interface {v14, v8}, Lz0/n;->H(Loi/a;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    invoke-interface {v14}, Lz0/n;->r()V

    .line 96
    .line 97
    .line 98
    :goto_1
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 99
    .line 100
    invoke-static {v3, v9, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 101
    .line 102
    .line 103
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 104
    .line 105
    invoke-static {v6, v3, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 113
    .line 114
    invoke-static {v14, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 115
    .line 116
    .line 117
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 118
    .line 119
    invoke-static {v14, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 120
    .line 121
    .line 122
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 123
    .line 124
    invoke-static {v7, v11, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    sget-object v27, LS/q;->a:LS/q;

    .line 128
    .line 129
    invoke-virtual/range {v27 .. v27}, LS/q;->b()LO0/i;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    sget-object v12, LVb/i;->f:La1/j;

    .line 134
    .line 135
    iget-object v13, v0, LVb/g;->a:La0/g;

    .line 136
    .line 137
    new-instance v15, LS0/x;

    .line 138
    .line 139
    invoke-direct {v15, v13, v12}, LS0/x;-><init>(LV0/f0;La1/j;)V

    .line 140
    .line 141
    .line 142
    invoke-interface {v7, v15}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    iget-object v12, v0, LVb/g;->b:Lmh/w;

    .line 147
    .line 148
    const/4 v15, 0x0

    .line 149
    move-object/from16 v16, v13

    .line 150
    .line 151
    const/4 v13, 0x6

    .line 152
    invoke-static {v7, v12, v15, v13}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    invoke-static {v7, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual/range {v27 .. v27}, LS/q;->b()LO0/i;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    new-instance v17, Lmh/x;

    .line 164
    .line 165
    sget-wide v20, LV0/y;->h:J

    .line 166
    .line 167
    new-instance v13, Lmh/z;

    .line 168
    .line 169
    move-object/from16 p3, v5

    .line 170
    .line 171
    sget-wide v4, LV0/y;->e:J

    .line 172
    .line 173
    const v15, 0x3d4ccccd    # 0.05f

    .line 174
    .line 175
    .line 176
    invoke-static {v4, v5, v15}, LV0/y;->b(JF)J

    .line 177
    .line 178
    .line 179
    move-result-wide v4

    .line 180
    invoke-direct {v13, v4, v5, v1, v10}, Lmh/z;-><init>(JILV0/v;)V

    .line 181
    .line 182
    .line 183
    invoke-static {v13}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v22

    .line 187
    sget v18, LVb/i;->c:F

    .line 188
    .line 189
    const/16 v19, 0x10

    .line 190
    .line 191
    invoke-direct/range {v17 .. v22}, Lmh/x;-><init>(FIJLjava/util/List;)V

    .line 192
    .line 193
    .line 194
    move-object/from16 v1, v17

    .line 195
    .line 196
    const/4 v4, 0x4

    .line 197
    invoke-static {v7, v12, v1, v10, v4}, Lmh/h;->b(LO0/i;Lmh/w;Lmh/x;Loi/l;I)LO0/i;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-static {v1, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 202
    .line 203
    .line 204
    const/high16 v1, 0x3f800000    # 1.0f

    .line 205
    .line 206
    invoke-static {v2, v1}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    sget-object v5, LO0/c$a;->k:LO0/e$b;

    .line 211
    .line 212
    sget-object v7, LS/e;->a:LS/e$k;

    .line 213
    .line 214
    const/16 v12, 0x30

    .line 215
    .line 216
    invoke-static {v7, v5, v14, v12}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    invoke-interface {v14}, Lz0/n;->m()J

    .line 221
    .line 222
    .line 223
    move-result-wide v12

    .line 224
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 225
    .line 226
    .line 227
    move-result v7

    .line 228
    invoke-interface {v14}, Lz0/n;->q()Lz0/J0;

    .line 229
    .line 230
    .line 231
    move-result-object v12

    .line 232
    invoke-static {v4, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-interface {v14}, Lz0/n;->k()Lz0/c;

    .line 237
    .line 238
    .line 239
    move-result-object v13

    .line 240
    if-eqz v13, :cond_10

    .line 241
    .line 242
    invoke-interface {v14}, Lz0/n;->G()V

    .line 243
    .line 244
    .line 245
    invoke-interface {v14}, Lz0/n;->g()Z

    .line 246
    .line 247
    .line 248
    move-result v13

    .line 249
    if-eqz v13, :cond_3

    .line 250
    .line 251
    invoke-interface {v14, v8}, Lz0/n;->H(Loi/a;)V

    .line 252
    .line 253
    .line 254
    goto :goto_2

    .line 255
    :cond_3
    invoke-interface {v14}, Lz0/n;->r()V

    .line 256
    .line 257
    .line 258
    :goto_2
    invoke-static {v5, v9, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 259
    .line 260
    .line 261
    invoke-static {v12, v3, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 262
    .line 263
    .line 264
    move-object/from16 v5, p3

    .line 265
    .line 266
    invoke-static {v7, v14, v6, v14, v5}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 267
    .line 268
    .line 269
    invoke-static {v4, v11, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 270
    .line 271
    .line 272
    sget v4, LVb/i;->h:F

    .line 273
    .line 274
    invoke-static {v2, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    invoke-static {v4, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 279
    .line 280
    .line 281
    const/4 v4, 0x1

    .line 282
    iget-boolean v7, v0, LVb/g;->c:Z

    .line 283
    .line 284
    move-object v12, v5

    .line 285
    iget v5, v0, LVb/g;->d:F

    .line 286
    .line 287
    if-eqz v7, :cond_4

    .line 288
    .line 289
    sget v7, LVb/i;->j:F

    .line 290
    .line 291
    const/4 v13, 0x0

    .line 292
    invoke-static {v2, v13, v7, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    invoke-static {v7, v1}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 297
    .line 298
    .line 299
    move-result-object v7

    .line 300
    const/4 v13, 0x0

    .line 301
    invoke-static {v7, v5, v13}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 302
    .line 303
    .line 304
    move-result-object v7

    .line 305
    goto :goto_3

    .line 306
    :cond_4
    sget v7, LVb/i;->i:F

    .line 307
    .line 308
    invoke-static {v2, v7}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 309
    .line 310
    .line 311
    move-result-object v7

    .line 312
    :goto_3
    sget-object v13, LRb/n;->f:Lz0/E1;

    .line 313
    .line 314
    invoke-interface {v14, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v13

    .line 318
    check-cast v13, Lbc/f;

    .line 319
    .line 320
    iget-object v13, v13, Lbc/f;->h:La0/g;

    .line 321
    .line 322
    iget-boolean v15, v0, LVb/g;->g:Z

    .line 323
    .line 324
    if-eqz v15, :cond_5

    .line 325
    .line 326
    sget-object v15, Lm1/k$a;->a:Lm1/k$a$a;

    .line 327
    .line 328
    :goto_4
    move-object/from16 v17, v16

    .line 329
    .line 330
    goto :goto_5

    .line 331
    :cond_5
    sget-object v15, Lm1/k$a;->b:Lm1/k$a$e;

    .line 332
    .line 333
    goto :goto_4

    .line 334
    :goto_5
    const/16 v16, 0x0

    .line 335
    .line 336
    move-object/from16 v18, v17

    .line 337
    .line 338
    const/16 v17, 0x964

    .line 339
    .line 340
    move-object/from16 v19, v3

    .line 341
    .line 342
    iget-object v3, v0, LVb/g;->e:Ljava/lang/String;

    .line 343
    .line 344
    move/from16 v20, v4

    .line 345
    .line 346
    const/4 v4, 0x0

    .line 347
    move-object/from16 v21, v2

    .line 348
    .line 349
    move-object v2, v7

    .line 350
    const/4 v7, 0x0

    .line 351
    move-object/from16 v22, v8

    .line 352
    .line 353
    const/4 v8, 0x0

    .line 354
    move-object/from16 v23, v9

    .line 355
    .line 356
    iget-object v9, v0, LVb/g;->f:LV0/y;

    .line 357
    .line 358
    move-object/from16 v24, v10

    .line 359
    .line 360
    const/4 v10, 0x0

    .line 361
    move-object/from16 v25, v12

    .line 362
    .line 363
    iget v12, v0, LVb/g;->h:I

    .line 364
    .line 365
    move-object/from16 v26, v6

    .line 366
    .line 367
    move-object v6, v13

    .line 368
    const/4 v13, 0x0

    .line 369
    move-object/from16 v28, v11

    .line 370
    .line 371
    move-object v11, v15

    .line 372
    const/4 v15, 0x0

    .line 373
    move-object/from16 v34, v18

    .line 374
    .line 375
    move-object/from16 v30, v19

    .line 376
    .line 377
    move/from16 v0, v20

    .line 378
    .line 379
    move-object/from16 v1, v21

    .line 380
    .line 381
    move-object/from16 v29, v23

    .line 382
    .line 383
    move-object/from16 v32, v25

    .line 384
    .line 385
    move-object/from16 v31, v26

    .line 386
    .line 387
    move-object/from16 v33, v28

    .line 388
    .line 389
    invoke-static/range {v2 .. v17}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 390
    .line 391
    .line 392
    sget v2, LVb/i;->k:F

    .line 393
    .line 394
    invoke-static {v1, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 395
    .line 396
    .line 397
    move-result-object v2

    .line 398
    invoke-static {v2, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 399
    .line 400
    .line 401
    const/high16 v2, 0x3f800000    # 1.0f

    .line 402
    .line 403
    float-to-double v3, v2

    .line 404
    const-wide/16 v5, 0x0

    .line 405
    .line 406
    cmpl-double v3, v3, v5

    .line 407
    .line 408
    if-lez v3, :cond_6

    .line 409
    .line 410
    goto :goto_6

    .line 411
    :cond_6
    const-string v3, "invalid weight; must be greater than zero"

    .line 412
    .line 413
    invoke-static {v3}, LT/a;->a(Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    :goto_6
    new-instance v3, LS/x0;

    .line 417
    .line 418
    invoke-direct {v3, v2, v0}, LS/x0;-><init>(FZ)V

    .line 419
    .line 420
    .line 421
    sget v2, LVb/i;->l:F

    .line 422
    .line 423
    invoke-static {v3, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    sget-object v3, LS/e;->e:LS/e$c;

    .line 428
    .line 429
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 430
    .line 431
    const/4 v5, 0x6

    .line 432
    invoke-static {v3, v4, v14, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 433
    .line 434
    .line 435
    move-result-object v3

    .line 436
    invoke-interface {v14}, Lz0/n;->m()J

    .line 437
    .line 438
    .line 439
    move-result-wide v4

    .line 440
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 441
    .line 442
    .line 443
    move-result v4

    .line 444
    invoke-interface {v14}, Lz0/n;->q()Lz0/J0;

    .line 445
    .line 446
    .line 447
    move-result-object v5

    .line 448
    invoke-static {v2, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    invoke-interface {v14}, Lz0/n;->k()Lz0/c;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    if-eqz v6, :cond_f

    .line 457
    .line 458
    invoke-interface {v14}, Lz0/n;->G()V

    .line 459
    .line 460
    .line 461
    invoke-interface {v14}, Lz0/n;->g()Z

    .line 462
    .line 463
    .line 464
    move-result v6

    .line 465
    if-eqz v6, :cond_7

    .line 466
    .line 467
    move-object/from16 v6, v22

    .line 468
    .line 469
    invoke-interface {v14, v6}, Lz0/n;->H(Loi/a;)V

    .line 470
    .line 471
    .line 472
    :goto_7
    move-object/from16 v6, v29

    .line 473
    .line 474
    goto :goto_8

    .line 475
    :cond_7
    invoke-interface {v14}, Lz0/n;->r()V

    .line 476
    .line 477
    .line 478
    goto :goto_7

    .line 479
    :goto_8
    invoke-static {v3, v6, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 480
    .line 481
    .line 482
    move-object/from16 v3, v30

    .line 483
    .line 484
    invoke-static {v5, v3, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 485
    .line 486
    .line 487
    move-object/from16 v3, v31

    .line 488
    .line 489
    move-object/from16 v12, v32

    .line 490
    .line 491
    invoke-static {v4, v14, v3, v14, v12}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 492
    .line 493
    .line 494
    move-object/from16 v3, v33

    .line 495
    .line 496
    invoke-static {v2, v3, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 497
    .line 498
    .line 499
    const v2, -0x5ee01b80

    .line 500
    .line 501
    .line 502
    invoke-interface {v14, v2}, Lz0/n;->P(I)V

    .line 503
    .line 504
    .line 505
    invoke-interface {v14}, Lz0/n;->J()V

    .line 506
    .line 507
    .line 508
    const v2, -0x5edfe12c

    .line 509
    .line 510
    .line 511
    invoke-interface {v14, v2}, Lz0/n;->P(I)V

    .line 512
    .line 513
    .line 514
    const-wide/16 v2, 0x0

    .line 515
    .line 516
    move-object/from16 v4, p0

    .line 517
    .line 518
    iget-object v5, v4, LVb/g;->H:Ljava/lang/String;

    .line 519
    .line 520
    if-eqz v5, :cond_8

    .line 521
    .line 522
    invoke-static {v5}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 523
    .line 524
    .line 525
    move-result v6

    .line 526
    if-eqz v6, :cond_9

    .line 527
    .line 528
    :cond_8
    move-object v0, v4

    .line 529
    goto :goto_9

    .line 530
    :cond_9
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 531
    .line 532
    invoke-interface {v14, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v6

    .line 536
    check-cast v6, Lbc/g;

    .line 537
    .line 538
    iget-object v6, v6, Lbc/g;->B:Lg8/a;

    .line 539
    .line 540
    invoke-virtual {v6, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 541
    .line 542
    .line 543
    move-result-object v22

    .line 544
    move-object v6, v5

    .line 545
    invoke-static {v2, v3, v14, v0}, LRb/a;->g(JLz0/n;I)J

    .line 546
    .line 547
    .line 548
    move-result-wide v4

    .line 549
    const/16 v25, 0x6180

    .line 550
    .line 551
    const v26, 0x1affa

    .line 552
    .line 553
    .line 554
    move-wide v7, v2

    .line 555
    const/4 v3, 0x0

    .line 556
    move-object v2, v6

    .line 557
    move-wide v8, v7

    .line 558
    const-wide/16 v6, 0x0

    .line 559
    .line 560
    move-wide v9, v8

    .line 561
    const/4 v8, 0x0

    .line 562
    move-wide v10, v9

    .line 563
    const/4 v9, 0x0

    .line 564
    move-wide v11, v10

    .line 565
    const/4 v10, 0x0

    .line 566
    move-wide v15, v11

    .line 567
    const-wide/16 v11, 0x0

    .line 568
    .line 569
    const/4 v13, 0x0

    .line 570
    move-object/from16 v23, v14

    .line 571
    .line 572
    const/4 v14, 0x0

    .line 573
    move-wide/from16 v17, v15

    .line 574
    .line 575
    const-wide/16 v15, 0x0

    .line 576
    .line 577
    move-wide/from16 v18, v17

    .line 578
    .line 579
    const/16 v17, 0x2

    .line 580
    .line 581
    move-wide/from16 v19, v18

    .line 582
    .line 583
    const/16 v18, 0x0

    .line 584
    .line 585
    move-wide/from16 v20, v19

    .line 586
    .line 587
    const/16 v19, 0x1

    .line 588
    .line 589
    move-wide/from16 v28, v20

    .line 590
    .line 591
    const/16 v20, 0x0

    .line 592
    .line 593
    const/16 v21, 0x0

    .line 594
    .line 595
    const/16 v24, 0x0

    .line 596
    .line 597
    move-object/from16 v0, p0

    .line 598
    .line 599
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 600
    .line 601
    .line 602
    move-object/from16 v14, v23

    .line 603
    .line 604
    :goto_9
    invoke-interface {v14}, Lz0/n;->J()V

    .line 605
    .line 606
    .line 607
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 608
    .line 609
    invoke-interface {v14, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 610
    .line 611
    .line 612
    move-result-object v3

    .line 613
    check-cast v3, Lbc/g;

    .line 614
    .line 615
    iget-object v3, v3, Lbc/g;->u:Lg8/a;

    .line 616
    .line 617
    invoke-virtual {v3, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 618
    .line 619
    .line 620
    move-result-object v4

    .line 621
    invoke-static {v14}, LRb/a;->f(Lz0/n;)J

    .line 622
    .line 623
    .line 624
    move-result-wide v7

    .line 625
    invoke-static {v14}, LRb/a;->d(Lz0/n;)J

    .line 626
    .line 627
    .line 628
    move-result-wide v11

    .line 629
    invoke-static {v14}, LRb/a;->e(Lz0/n;)J

    .line 630
    .line 631
    .line 632
    move-result-wide v9

    .line 633
    iget-object v3, v0, LVb/g;->L:Ljava/lang/String;

    .line 634
    .line 635
    move-object/from16 v23, v14

    .line 636
    .line 637
    iget-boolean v14, v0, LVb/g;->Q:Z

    .line 638
    .line 639
    const/16 v18, 0x411

    .line 640
    .line 641
    move-object v5, v2

    .line 642
    const/4 v2, 0x0

    .line 643
    move-object v6, v5

    .line 644
    const/4 v5, 0x2

    .line 645
    move-object v13, v6

    .line 646
    const/4 v6, 0x0

    .line 647
    move-object v15, v13

    .line 648
    iget-boolean v13, v0, LVb/g;->M:Z

    .line 649
    .line 650
    move-object/from16 v16, v15

    .line 651
    .line 652
    const/4 v15, 0x0

    .line 653
    const/16 v17, 0xc00

    .line 654
    .line 655
    move-object/from16 v28, v1

    .line 656
    .line 657
    move-object/from16 v1, v16

    .line 658
    .line 659
    move-object/from16 v16, v23

    .line 660
    .line 661
    invoke-static/range {v2 .. v18}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    .line 662
    .line 663
    .line 664
    move-object/from16 v14, v16

    .line 665
    .line 666
    const v2, -0x5edf603e

    .line 667
    .line 668
    .line 669
    invoke-interface {v14, v2}, Lz0/n;->P(I)V

    .line 670
    .line 671
    .line 672
    iget-object v2, v0, LVb/g;->T:Ljava/lang/String;

    .line 673
    .line 674
    if-eqz v2, :cond_b

    .line 675
    .line 676
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 677
    .line 678
    .line 679
    move-result v3

    .line 680
    if-eqz v3, :cond_a

    .line 681
    .line 682
    goto :goto_a

    .line 683
    :cond_a
    invoke-interface {v14, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v1

    .line 687
    check-cast v1, Lbc/g;

    .line 688
    .line 689
    iget-object v1, v1, Lbc/g;->w:Lg8/a;

    .line 690
    .line 691
    invoke-virtual {v1, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 692
    .line 693
    .line 694
    move-result-object v22

    .line 695
    const/4 v1, 0x1

    .line 696
    const-wide/16 v7, 0x0

    .line 697
    .line 698
    invoke-static {v7, v8, v14, v1}, LRb/a;->g(JLz0/n;I)J

    .line 699
    .line 700
    .line 701
    move-result-wide v4

    .line 702
    const/16 v25, 0x6180

    .line 703
    .line 704
    const v26, 0x1affa

    .line 705
    .line 706
    .line 707
    const/4 v3, 0x0

    .line 708
    const-wide/16 v6, 0x0

    .line 709
    .line 710
    const/4 v8, 0x0

    .line 711
    const/4 v9, 0x0

    .line 712
    const/4 v10, 0x0

    .line 713
    const-wide/16 v11, 0x0

    .line 714
    .line 715
    const/4 v13, 0x0

    .line 716
    move-object/from16 v23, v14

    .line 717
    .line 718
    const/4 v14, 0x0

    .line 719
    const-wide/16 v15, 0x0

    .line 720
    .line 721
    const/16 v17, 0x2

    .line 722
    .line 723
    const/16 v18, 0x0

    .line 724
    .line 725
    const/16 v19, 0x3

    .line 726
    .line 727
    const/16 v20, 0x0

    .line 728
    .line 729
    const/16 v21, 0x0

    .line 730
    .line 731
    const/16 v24, 0x0

    .line 732
    .line 733
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 734
    .line 735
    .line 736
    move-object/from16 v14, v23

    .line 737
    .line 738
    :cond_b
    :goto_a
    invoke-interface {v14}, Lz0/n;->J()V

    .line 739
    .line 740
    .line 741
    invoke-interface {v14}, Lz0/n;->u()V

    .line 742
    .line 743
    .line 744
    const v1, -0x4ef35fa4

    .line 745
    .line 746
    .line 747
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 748
    .line 749
    .line 750
    iget-object v1, v0, LVb/g;->j:LSb/i5;

    .line 751
    .line 752
    if-eqz v1, :cond_e

    .line 753
    .line 754
    iget-boolean v2, v0, LVb/g;->k:Z

    .line 755
    .line 756
    if-eqz v2, :cond_e

    .line 757
    .line 758
    sget v2, LVb/i;->m:F

    .line 759
    .line 760
    move-object/from16 v10, v28

    .line 761
    .line 762
    invoke-static {v10, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 763
    .line 764
    .line 765
    move-result-object v2

    .line 766
    invoke-static {v2, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 767
    .line 768
    .line 769
    iget-object v2, v1, LSb/i5;->a:Lz0/A0;

    .line 770
    .line 771
    invoke-virtual {v2}, Lz0/q1;->p()I

    .line 772
    .line 773
    .line 774
    move-result v2

    .line 775
    iget-object v3, v1, LSb/i5;->b:Lz0/z0;

    .line 776
    .line 777
    invoke-virtual {v3}, Lz0/p1;->a()F

    .line 778
    .line 779
    .line 780
    move-result v5

    .line 781
    const v3, -0x4ef3349b

    .line 782
    .line 783
    .line 784
    invoke-interface {v14, v3}, Lz0/n;->P(I)V

    .line 785
    .line 786
    .line 787
    iget-object v3, v0, LVb/g;->l:Loi/l;

    .line 788
    .line 789
    invoke-interface {v14, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    move-result v4

    .line 793
    invoke-interface {v14, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 794
    .line 795
    .line 796
    move-result v6

    .line 797
    or-int/2addr v4, v6

    .line 798
    iget-object v6, v0, LVb/g;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 799
    .line 800
    invoke-interface {v14, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 801
    .line 802
    .line 803
    move-result v7

    .line 804
    or-int/2addr v4, v7

    .line 805
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 806
    .line 807
    .line 808
    move-result-object v7

    .line 809
    if-nez v4, :cond_c

    .line 810
    .line 811
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 812
    .line 813
    if-ne v7, v4, :cond_d

    .line 814
    .line 815
    :cond_c
    new-instance v7, LVb/f;

    .line 816
    .line 817
    invoke-direct {v7, v3, v1, v6}, LVb/f;-><init>(Loi/l;LSb/i5;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 818
    .line 819
    .line 820
    invoke-interface {v14, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 821
    .line 822
    .line 823
    :cond_d
    move-object v3, v7

    .line 824
    check-cast v3, Loi/a;

    .line 825
    .line 826
    invoke-interface {v14}, Lz0/n;->J()V

    .line 827
    .line 828
    .line 829
    const/4 v8, 0x0

    .line 830
    const/4 v9, 0x4

    .line 831
    const/4 v4, 0x0

    .line 832
    iget-object v6, v0, LVb/g;->y:LG5/f;

    .line 833
    .line 834
    move-object v7, v14

    .line 835
    invoke-static/range {v2 .. v9}, LVb/o;->d(ILoi/a;LO0/i;FLoi/a;Lz0/n;II)V

    .line 836
    .line 837
    .line 838
    goto :goto_b

    .line 839
    :cond_e
    move-object/from16 v10, v28

    .line 840
    .line 841
    :goto_b
    invoke-interface {v14}, Lz0/n;->J()V

    .line 842
    .line 843
    .line 844
    sget v0, LVb/i;->m:F

    .line 845
    .line 846
    invoke-static {v10, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    invoke-static {v0, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 851
    .line 852
    .line 853
    invoke-interface {v14}, Lz0/n;->u()V

    .line 854
    .line 855
    .line 856
    invoke-virtual/range {v27 .. v27}, LS/q;->b()LO0/i;

    .line 857
    .line 858
    .line 859
    move-result-object v0

    .line 860
    sget-object v1, LVb/i;->g:La1/j;

    .line 861
    .line 862
    new-instance v2, LS0/z;

    .line 863
    .line 864
    move-object/from16 v3, v34

    .line 865
    .line 866
    invoke-direct {v2, v3, v1}, LS0/z;-><init>(LV0/f0;La1/j;)V

    .line 867
    .line 868
    .line 869
    invoke-interface {v0, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 870
    .line 871
    .line 872
    move-result-object v0

    .line 873
    invoke-static {v0, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 874
    .line 875
    .line 876
    invoke-interface {v14}, Lz0/n;->u()V

    .line 877
    .line 878
    .line 879
    :goto_c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 880
    .line 881
    return-object v0

    .line 882
    :cond_f
    invoke-static {}, LNj/K;->g()V

    .line 883
    .line 884
    .line 885
    throw v24

    .line 886
    :cond_10
    move-object/from16 v24, v10

    .line 887
    .line 888
    invoke-static {}, LNj/K;->g()V

    .line 889
    .line 890
    .line 891
    throw v24

    .line 892
    :cond_11
    move-object/from16 v24, v10

    .line 893
    .line 894
    invoke-static {}, LNj/K;->g()V

    .line 895
    .line 896
    .line 897
    throw v24
.end method
