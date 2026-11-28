.class public final Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic c:I


# instance fields
.field public a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

.field public final b:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$c;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$c;-><init>(Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$d;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$d;-><init>(Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$e;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$e;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$f;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$f;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$g;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$g;-><init>(Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->b:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 42

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    const v1, -0x46ab8fee

    .line 6
    .line 7
    .line 8
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 12
    .line 13
    const/high16 v2, 0x3f800000    # 1.0f

    .line 14
    .line 15
    invoke-static {v1, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, LSb/v;->a:LSb/v;

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/16 v4, 0x30

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    invoke-static {v3, v13, v4, v5}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    invoke-static {v2, v6}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    sget-object v6, LO0/c$a;->a:LO0/e;

    .line 37
    .line 38
    const/4 v7, 0x0

    .line 39
    invoke-static {v6, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-interface {v13}, Lz0/n;->m()J

    .line 44
    .line 45
    .line 46
    move-result-wide v7

    .line 47
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    invoke-interface {v13}, Lz0/n;->q()Lz0/J0;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-static {v2, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 60
    .line 61
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 65
    .line 66
    invoke-interface {v13}, Lz0/n;->k()Lz0/c;

    .line 67
    .line 68
    .line 69
    move-result-object v10

    .line 70
    const/16 v17, 0x0

    .line 71
    .line 72
    if-eqz v10, :cond_10

    .line 73
    .line 74
    invoke-interface {v13}, Lz0/n;->G()V

    .line 75
    .line 76
    .line 77
    invoke-interface {v13}, Lz0/n;->g()Z

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    if-eqz v10, :cond_0

    .line 82
    .line 83
    invoke-interface {v13, v9}, Lz0/n;->H(Loi/a;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_0
    invoke-interface {v13}, Lz0/n;->r()V

    .line 88
    .line 89
    .line 90
    :goto_0
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 91
    .line 92
    invoke-static {v6, v10, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 93
    .line 94
    .line 95
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 96
    .line 97
    invoke-static {v8, v6, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 105
    .line 106
    invoke-static {v13, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 107
    .line 108
    .line 109
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 110
    .line 111
    invoke-static {v13, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 112
    .line 113
    .line 114
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 115
    .line 116
    invoke-static {v2, v11, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 117
    .line 118
    .line 119
    sget-object v2, LS/q;->a:LS/q;

    .line 120
    .line 121
    const v12, 0x361aaabe

    .line 122
    .line 123
    .line 124
    invoke-interface {v13, v12}, Lz0/n;->P(I)V

    .line 125
    .line 126
    .line 127
    iget-object v12, v0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 128
    .line 129
    if-eqz v12, :cond_1

    .line 130
    .line 131
    iget-object v12, v12, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->a:Ljava/lang/String;

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_1
    move-object/from16 v12, v17

    .line 135
    .line 136
    :goto_1
    sget-object v14, Lcom/apple/android/music/mediaapi/models/MilestoneType;->SONG:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 137
    .line 138
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v14

    .line 142
    invoke-static {v12, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v14

    .line 146
    if-eqz v14, :cond_2

    .line 147
    .line 148
    const v12, 0x6ba8874d

    .line 149
    .line 150
    .line 151
    const v14, 0x7f14089b

    .line 152
    .line 153
    .line 154
    invoke-static {v13, v12, v14, v13}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v12

    .line 158
    goto :goto_2

    .line 159
    :cond_2
    sget-object v14, Lcom/apple/android/music/mediaapi/models/MilestoneType;->ARTIST:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 160
    .line 161
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v14

    .line 165
    invoke-static {v12, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v14

    .line 169
    if-eqz v14, :cond_3

    .line 170
    .line 171
    const v12, 0x6ba894af

    .line 172
    .line 173
    .line 174
    const v14, 0x7f140899

    .line 175
    .line 176
    .line 177
    invoke-static {v13, v12, v14, v13}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v12

    .line 181
    goto :goto_2

    .line 182
    :cond_3
    sget-object v14, Lcom/apple/android/music/mediaapi/models/MilestoneType;->LISTEN_TIME:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 183
    .line 184
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v14

    .line 188
    invoke-static {v12, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v12

    .line 192
    if-eqz v12, :cond_4

    .line 193
    .line 194
    const v12, 0x6ba8a2ef

    .line 195
    .line 196
    .line 197
    const v14, 0x7f14089a

    .line 198
    .line 199
    .line 200
    invoke-static {v13, v12, v14, v13}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v12

    .line 204
    goto :goto_2

    .line 205
    :cond_4
    const v12, 0x96d0d0a

    .line 206
    .line 207
    .line 208
    invoke-interface {v13, v12}, Lz0/n;->P(I)V

    .line 209
    .line 210
    .line 211
    invoke-interface {v13}, Lz0/n;->J()V

    .line 212
    .line 213
    .line 214
    move-object/from16 v12, v17

    .line 215
    .line 216
    :goto_2
    invoke-interface {v13}, Lz0/n;->J()V

    .line 217
    .line 218
    .line 219
    iget-object v14, v0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 220
    .line 221
    if-eqz v14, :cond_5

    .line 222
    .line 223
    iget-object v14, v14, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->b:Ljava/lang/String;

    .line 224
    .line 225
    goto :goto_3

    .line 226
    :cond_5
    move-object/from16 v14, v17

    .line 227
    .line 228
    :goto_3
    const v15, 0x361ae525

    .line 229
    .line 230
    .line 231
    invoke-interface {v13, v15}, Lz0/n;->P(I)V

    .line 232
    .line 233
    .line 234
    if-nez v14, :cond_6

    .line 235
    .line 236
    move-object/from16 v14, v17

    .line 237
    .line 238
    goto :goto_4

    .line 239
    :cond_6
    invoke-static {v14}, Lcom/apple/android/music/utils/i;->h(Ljava/lang/String;)Ljava/time/LocalDate;

    .line 240
    .line 241
    .line 242
    move-result-object v14

    .line 243
    invoke-static {v14}, Lcom/apple/android/music/utils/i;->m(Ljava/time/LocalDate;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v14

    .line 247
    filled-new-array {v14}, [Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v14

    .line 251
    const v15, 0x7f140898

    .line 252
    .line 253
    .line 254
    invoke-static {v15, v14, v13}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v14

    .line 258
    :goto_4
    invoke-interface {v13}, Lz0/n;->J()V

    .line 259
    .line 260
    .line 261
    invoke-static {v13}, LB3/h;->m(Lz0/n;)Z

    .line 262
    .line 263
    .line 264
    move-result v15

    .line 265
    if-eqz v15, :cond_8

    .line 266
    .line 267
    iget-object v15, v0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 268
    .line 269
    if-eqz v15, :cond_7

    .line 270
    .line 271
    iget-object v15, v15, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->c:Ljava/lang/String;

    .line 272
    .line 273
    goto :goto_5

    .line 274
    :cond_7
    move-object/from16 v15, v17

    .line 275
    .line 276
    goto :goto_5

    .line 277
    :cond_8
    iget-object v15, v0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 278
    .line 279
    if-eqz v15, :cond_7

    .line 280
    .line 281
    iget-object v15, v15, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->d:Ljava/lang/String;

    .line 282
    .line 283
    :goto_5
    invoke-static {v13}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    sget v5, Lwa/l;->a:F

    .line 288
    .line 289
    invoke-static {v1, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 290
    .line 291
    .line 292
    move-result-object v5

    .line 293
    move-object/from16 v18, v6

    .line 294
    .line 295
    const/4 v6, 0x6

    .line 296
    invoke-static {v5, v4, v3, v6}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 301
    .line 302
    invoke-virtual {v2, v5, v3}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    sget-object v5, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 307
    .line 308
    invoke-virtual {v5}, Lj7/a;->a()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v5

    .line 312
    move-object/from16 v20, v7

    .line 313
    .line 314
    move-object v7, v5

    .line 315
    sget-object v5, La0/h;->a:La0/g;

    .line 316
    .line 317
    move-object/from16 v21, v12

    .line 318
    .line 319
    const/4 v12, 0x0

    .line 320
    move-object/from16 v22, v14

    .line 321
    .line 322
    const v14, 0x30c00

    .line 323
    .line 324
    .line 325
    move-object/from16 v23, v1

    .line 326
    .line 327
    move-object v1, v3

    .line 328
    const/4 v3, 0x0

    .line 329
    move-object/from16 v24, v4

    .line 330
    .line 331
    const/high16 v4, 0x3f800000    # 1.0f

    .line 332
    .line 333
    move/from16 v25, v6

    .line 334
    .line 335
    const/4 v6, 0x0

    .line 336
    move-object/from16 v26, v8

    .line 337
    .line 338
    const/4 v8, 0x0

    .line 339
    move-object/from16 v27, v9

    .line 340
    .line 341
    const/4 v9, 0x0

    .line 342
    move-object/from16 v28, v10

    .line 343
    .line 344
    const/4 v10, 0x0

    .line 345
    move-object/from16 v29, v11

    .line 346
    .line 347
    const/4 v11, 0x0

    .line 348
    move-object/from16 v30, v2

    .line 349
    .line 350
    move-object v2, v15

    .line 351
    const/4 v15, 0x0

    .line 352
    const/16 v31, 0x1

    .line 353
    .line 354
    const/16 v16, 0xf84

    .line 355
    .line 356
    move-object/from16 v34, v18

    .line 357
    .line 358
    move-object/from16 v36, v20

    .line 359
    .line 360
    move-object/from16 v39, v21

    .line 361
    .line 362
    move-object/from16 v40, v22

    .line 363
    .line 364
    move-object/from16 v0, v23

    .line 365
    .line 366
    move-object/from16 v41, v24

    .line 367
    .line 368
    move-object/from16 v35, v26

    .line 369
    .line 370
    move-object/from16 v32, v27

    .line 371
    .line 372
    move-object/from16 v33, v28

    .line 373
    .line 374
    move-object/from16 v37, v29

    .line 375
    .line 376
    move-object/from16 v38, v30

    .line 377
    .line 378
    invoke-static/range {v1 .. v16}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 379
    .line 380
    .line 381
    move-object/from16 v2, v41

    .line 382
    .line 383
    const/4 v1, 0x0

    .line 384
    const/4 v3, 0x6

    .line 385
    invoke-static {v0, v2, v1, v3}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    sget-object v1, LO0/c$a;->h:LO0/e;

    .line 390
    .line 391
    move-object/from16 v3, v38

    .line 392
    .line 393
    invoke-virtual {v3, v0, v1}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 394
    .line 395
    .line 396
    move-result-object v4

    .line 397
    sget v8, Lwa/l;->b:F

    .line 398
    .line 399
    const/4 v6, 0x0

    .line 400
    const/4 v7, 0x0

    .line 401
    const/4 v5, 0x0

    .line 402
    const/4 v9, 0x7

    .line 403
    invoke-static/range {v4 .. v9}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    const v1, 0x361b7ed6

    .line 408
    .line 409
    .line 410
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 411
    .line 412
    .line 413
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 418
    .line 419
    if-ne v1, v3, :cond_9

    .line 420
    .line 421
    new-instance v1, LI/H0;

    .line 422
    .line 423
    const/16 v4, 0x8

    .line 424
    .line 425
    invoke-direct {v1, v4}, LI/H0;-><init>(I)V

    .line 426
    .line 427
    .line 428
    invoke-interface {v13, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    :cond_9
    check-cast v1, Loi/l;

    .line 432
    .line 433
    invoke-interface {v13}, Lz0/n;->J()V

    .line 434
    .line 435
    .line 436
    const/4 v4, 0x1

    .line 437
    invoke-static {v0, v4, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    const v1, 0x361b84e5

    .line 442
    .line 443
    .line 444
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 445
    .line 446
    .line 447
    move-object/from16 v1, p0

    .line 448
    .line 449
    invoke-interface {v13, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result v5

    .line 453
    move-object/from16 v12, v39

    .line 454
    .line 455
    invoke-interface {v13, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result v6

    .line 459
    or-int/2addr v5, v6

    .line 460
    move-object/from16 v6, v40

    .line 461
    .line 462
    invoke-interface {v13, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    move-result v7

    .line 466
    or-int/2addr v5, v7

    .line 467
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v7

    .line 471
    if-nez v5, :cond_a

    .line 472
    .line 473
    if-ne v7, v3, :cond_b

    .line 474
    .line 475
    :cond_a
    new-instance v7, Lwa/k;

    .line 476
    .line 477
    invoke-direct {v7, v1, v12, v6}, Lwa/k;-><init>(Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;Ljava/lang/String;Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    invoke-interface {v13, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 481
    .line 482
    .line 483
    :cond_b
    check-cast v7, Loi/l;

    .line 484
    .line 485
    invoke-interface {v13}, Lz0/n;->J()V

    .line 486
    .line 487
    .line 488
    invoke-static {v0, v7}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 489
    .line 490
    .line 491
    move-result-object v0

    .line 492
    sget-object v3, LO0/c$a;->n:LO0/e$a;

    .line 493
    .line 494
    sget-object v5, LS/e;->c:LS/e$l;

    .line 495
    .line 496
    const/16 v7, 0x30

    .line 497
    .line 498
    invoke-static {v5, v3, v13, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 499
    .line 500
    .line 501
    move-result-object v3

    .line 502
    invoke-interface {v13}, Lz0/n;->m()J

    .line 503
    .line 504
    .line 505
    move-result-wide v7

    .line 506
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 507
    .line 508
    .line 509
    move-result v5

    .line 510
    invoke-interface {v13}, Lz0/n;->q()Lz0/J0;

    .line 511
    .line 512
    .line 513
    move-result-object v7

    .line 514
    invoke-static {v0, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    invoke-interface {v13}, Lz0/n;->k()Lz0/c;

    .line 519
    .line 520
    .line 521
    move-result-object v8

    .line 522
    if-eqz v8, :cond_f

    .line 523
    .line 524
    invoke-interface {v13}, Lz0/n;->G()V

    .line 525
    .line 526
    .line 527
    invoke-interface {v13}, Lz0/n;->g()Z

    .line 528
    .line 529
    .line 530
    move-result v8

    .line 531
    if-eqz v8, :cond_c

    .line 532
    .line 533
    move-object/from16 v8, v32

    .line 534
    .line 535
    invoke-interface {v13, v8}, Lz0/n;->H(Loi/a;)V

    .line 536
    .line 537
    .line 538
    :goto_6
    move-object/from16 v8, v33

    .line 539
    .line 540
    goto :goto_7

    .line 541
    :cond_c
    invoke-interface {v13}, Lz0/n;->r()V

    .line 542
    .line 543
    .line 544
    goto :goto_6

    .line 545
    :goto_7
    invoke-static {v3, v8, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 546
    .line 547
    .line 548
    move-object/from16 v3, v34

    .line 549
    .line 550
    invoke-static {v7, v3, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 551
    .line 552
    .line 553
    move-object/from16 v3, v35

    .line 554
    .line 555
    move-object/from16 v7, v36

    .line 556
    .line 557
    invoke-static {v5, v13, v3, v13, v7}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 558
    .line 559
    .line 560
    move-object/from16 v3, v37

    .line 561
    .line 562
    invoke-static {v0, v3, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 563
    .line 564
    .line 565
    const v0, 0x6ba9744c

    .line 566
    .line 567
    .line 568
    invoke-interface {v13, v0}, Lz0/n;->P(I)V

    .line 569
    .line 570
    .line 571
    if-eqz v12, :cond_d

    .line 572
    .line 573
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 574
    .line 575
    invoke-interface {v13, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    check-cast v0, Lbc/a;

    .line 580
    .line 581
    iget-wide v7, v0, Lbc/a;->z:J

    .line 582
    .line 583
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 584
    .line 585
    invoke-interface {v13, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    check-cast v0, Lbc/g;

    .line 590
    .line 591
    iget-object v0, v0, Lbc/g;->e:Lg8/a;

    .line 592
    .line 593
    invoke-virtual {v0, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 594
    .line 595
    .line 596
    move-result-object v21

    .line 597
    const/16 v20, 0x0

    .line 598
    .line 599
    const/16 v23, 0x0

    .line 600
    .line 601
    move-object/from16 v24, v2

    .line 602
    .line 603
    const/4 v2, 0x0

    .line 604
    move-object/from16 v22, v6

    .line 605
    .line 606
    const-wide/16 v5, 0x0

    .line 607
    .line 608
    move/from16 v31, v4

    .line 609
    .line 610
    move-wide v3, v7

    .line 611
    const/4 v7, 0x0

    .line 612
    const/4 v8, 0x0

    .line 613
    const/4 v9, 0x0

    .line 614
    const-wide/16 v10, 0x0

    .line 615
    .line 616
    move-object/from16 v39, v12

    .line 617
    .line 618
    const/4 v12, 0x0

    .line 619
    const/4 v13, 0x0

    .line 620
    const-wide/16 v14, 0x0

    .line 621
    .line 622
    const/16 v16, 0x0

    .line 623
    .line 624
    const/16 v17, 0x0

    .line 625
    .line 626
    const/16 v18, 0x0

    .line 627
    .line 628
    const/16 v19, 0x0

    .line 629
    .line 630
    move-object/from16 v41, v24

    .line 631
    .line 632
    const/16 v24, 0x0

    .line 633
    .line 634
    const v25, 0x1fffa

    .line 635
    .line 636
    .line 637
    move-object/from16 v40, v22

    .line 638
    .line 639
    move-object/from16 v1, v39

    .line 640
    .line 641
    move-object/from16 v0, v41

    .line 642
    .line 643
    move-object/from16 v22, p1

    .line 644
    .line 645
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 646
    .line 647
    .line 648
    move-object/from16 v13, v22

    .line 649
    .line 650
    goto :goto_8

    .line 651
    :cond_d
    move-object v0, v2

    .line 652
    move-object/from16 v40, v6

    .line 653
    .line 654
    :goto_8
    invoke-interface {v13}, Lz0/n;->J()V

    .line 655
    .line 656
    .line 657
    const v1, 0x6ba99999

    .line 658
    .line 659
    .line 660
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 661
    .line 662
    .line 663
    if-eqz v40, :cond_e

    .line 664
    .line 665
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 666
    .line 667
    invoke-interface {v13, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 668
    .line 669
    .line 670
    move-result-object v1

    .line 671
    check-cast v1, Lbc/a;

    .line 672
    .line 673
    iget-wide v3, v1, Lbc/a;->A:J

    .line 674
    .line 675
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 676
    .line 677
    invoke-interface {v13, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object v1

    .line 681
    check-cast v1, Lbc/g;

    .line 682
    .line 683
    iget-object v1, v1, Lbc/g;->n:Lg8/a;

    .line 684
    .line 685
    invoke-virtual {v1, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 686
    .line 687
    .line 688
    move-result-object v21

    .line 689
    const/16 v20, 0x0

    .line 690
    .line 691
    const/16 v23, 0x0

    .line 692
    .line 693
    const/4 v2, 0x0

    .line 694
    const-wide/16 v5, 0x0

    .line 695
    .line 696
    const/4 v7, 0x0

    .line 697
    const/4 v8, 0x0

    .line 698
    const/4 v9, 0x0

    .line 699
    const-wide/16 v10, 0x0

    .line 700
    .line 701
    const/4 v12, 0x0

    .line 702
    const/4 v13, 0x0

    .line 703
    const-wide/16 v14, 0x0

    .line 704
    .line 705
    const/16 v16, 0x0

    .line 706
    .line 707
    const/16 v17, 0x0

    .line 708
    .line 709
    const/16 v18, 0x0

    .line 710
    .line 711
    const/16 v19, 0x0

    .line 712
    .line 713
    const/16 v24, 0x0

    .line 714
    .line 715
    const v25, 0x1fffa

    .line 716
    .line 717
    .line 718
    move-object/from16 v22, p1

    .line 719
    .line 720
    move-object/from16 v1, v40

    .line 721
    .line 722
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 723
    .line 724
    .line 725
    move-object/from16 v13, v22

    .line 726
    .line 727
    :cond_e
    invoke-interface {v13}, Lz0/n;->J()V

    .line 728
    .line 729
    .line 730
    invoke-interface {v13}, Lz0/n;->u()V

    .line 731
    .line 732
    .line 733
    sget-object v1, LRb/n;->b:Lz0/E1;

    .line 734
    .line 735
    invoke-virtual {v1, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 736
    .line 737
    .line 738
    move-result-object v0

    .line 739
    new-instance v1, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$b;

    .line 740
    .line 741
    move-object/from16 v2, p0

    .line 742
    .line 743
    invoke-direct {v1, v2}, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$b;-><init>(Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;)V

    .line 744
    .line 745
    .line 746
    const v2, 0x1d9afa58

    .line 747
    .line 748
    .line 749
    const/4 v4, 0x1

    .line 750
    invoke-static {v2, v4, v1, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 751
    .line 752
    .line 753
    move-result-object v1

    .line 754
    const/16 v2, 0x38

    .line 755
    .line 756
    invoke-static {v0, v1, v13, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 757
    .line 758
    .line 759
    invoke-interface {v13}, Lz0/n;->u()V

    .line 760
    .line 761
    .line 762
    invoke-interface {v13}, Lz0/n;->J()V

    .line 763
    .line 764
    .line 765
    return-void

    .line 766
    :cond_f
    invoke-static {}, LNj/K;->g()V

    .line 767
    .line 768
    .line 769
    throw v17

    .line 770
    :cond_10
    invoke-static {}, LNj/K;->g()V

    .line 771
    .line 772
    .line 773
    throw v17
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, v0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->h:Ljava/lang/Integer;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v2, v1

    .line 10
    :goto_0
    if-eqz v2, :cond_3

    .line 11
    .line 12
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v2, p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget-object v2, v2, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->h:Ljava/lang/Integer;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object v2, v1

    .line 24
    :goto_1
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/4 v3, 0x1

    .line 29
    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const-string v3, "%02d"

    .line 34
    .line 35
    invoke-static {v0, v3, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v2, p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 40
    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    iget-object v2, v2, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->g:Ljava/lang/Integer;

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    move-object v2, v1

    .line 47
    :goto_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    goto :goto_3

    .line 63
    :cond_3
    if-eqz v0, :cond_4

    .line 64
    .line 65
    iget-object v0, v0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->g:Ljava/lang/Integer;

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    move-object v0, v1

    .line 69
    :goto_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    if-eqz v2, :cond_9

    .line 74
    .line 75
    iget-object v3, p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 76
    .line 77
    if-eqz v3, :cond_5

    .line 78
    .line 79
    iget-object v3, v3, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->a:Ljava/lang/String;

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_5
    move-object v3, v1

    .line 83
    :goto_4
    sget-object v4, Lcom/apple/android/music/mediaapi/models/MilestoneType;->SONG:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 84
    .line 85
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_6

    .line 94
    .line 95
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-eqz p0, :cond_8

    .line 100
    .line 101
    const v1, 0x7f1402de

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    goto :goto_5

    .line 109
    :cond_6
    sget-object v4, Lcom/apple/android/music/mediaapi/models/MilestoneType;->ARTIST:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 110
    .line 111
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_7

    .line 120
    .line 121
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    if-eqz p0, :cond_8

    .line 126
    .line 127
    const v1, 0x7f1402db

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    goto :goto_5

    .line 135
    :cond_7
    sget-object v4, Lcom/apple/android/music/mediaapi/models/MilestoneType;->LISTEN_TIME:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 136
    .line 137
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_8

    .line 146
    .line 147
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    if-eqz p0, :cond_8

    .line 152
    .line 153
    const v1, 0x7f1402dd

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    :cond_8
    :goto_5
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    const v0, 0x7f140892

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2, v0, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    return-object p0

    .line 172
    :cond_9
    return-object v1
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Replay"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f0016

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const-string v0, "intent_key_milestones_data"

    .line 11
    .line 12
    const-class v1, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 13
    .line 14
    invoke-static {p1, v0, v1}, Lcom/apple/android/music/utils/ExtensionsKt;->l(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 23
    .line 24
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 10

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, 0x7f0a09c7

    .line 11
    .line 12
    .line 13
    if-ne v0, v1, :cond_7

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object v1, p1, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->e:Ljava/lang/String;

    .line 21
    .line 22
    move-object v3, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v3, v0

    .line 25
    :goto_0
    if-eqz p1, :cond_1

    .line 26
    .line 27
    iget-object v1, p1, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->g:Ljava/lang/Integer;

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v1, v0

    .line 31
    :goto_1
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iget-object p1, p1, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;->f:Ljava/lang/String;

    .line 34
    .line 35
    move-object v7, p1

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move-object v7, v0

    .line 38
    :goto_2
    if-eqz v3, :cond_5

    .line 39
    .line 40
    if-eqz v1, :cond_5

    .line 41
    .line 42
    if-nez v7, :cond_3

    .line 43
    .line 44
    goto :goto_5

    .line 45
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    new-instance p1, Lcom/apple/android/music/ui/modal/B0;

    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const v2, 0x7f14089f

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const-string v2, "getString(...)"

    .line 63
    .line 64
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v2, LO4/u;

    .line 68
    .line 69
    const/16 v4, 0xb

    .line 70
    .line 71
    invoke-direct {v2, p0, v4}, LO4/u;-><init>(Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    invoke-direct {p1, v1, v0, v2}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p1}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    const-string v0, "requireContext(...)"

    .line 85
    .line 86
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-static {p1}, Lcom/apple/android/music/utils/i;->x(Landroid/content/Context;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_4

    .line 94
    .line 95
    sget-object p1, Lwa/b;->DARK:Lwa/b;

    .line 96
    .line 97
    :goto_3
    move-object v6, p1

    .line 98
    goto :goto_4

    .line 99
    :cond_4
    sget-object p1, Lwa/b;->LIGHT:Lwa/b;

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :goto_4
    iget-object p1, p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->b:Landroidx/lifecycle/d0;

    .line 103
    .line 104
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    move-object v2, p1

    .line 109
    check-cast v2, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 110
    .line 111
    sget-object v4, Lcom/apple/android/music/replayinapp/a;->Milestone:Lcom/apple/android/music/replayinapp/a;

    .line 112
    .line 113
    new-instance v8, LF7/l;

    .line 114
    .line 115
    const/16 p1, 0xe

    .line 116
    .line 117
    invoke-direct {v8, p0, p1}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 118
    .line 119
    .line 120
    new-instance v9, LU5/H;

    .line 121
    .line 122
    const/4 p1, 0x4

    .line 123
    invoke-direct {v9, p0, p1}, LU5/H;-><init>(Ljava/lang/Object;I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual/range {v2 .. v9}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->downloadShareAsset(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Loi/a;Loi/l;)V

    .line 127
    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_5
    :goto_5
    new-instance p1, Lcom/apple/android/music/ui/modal/a;

    .line 131
    .line 132
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    if-eqz v1, :cond_6

    .line 137
    .line 138
    const v2, 0x7f140891

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    goto :goto_6

    .line 146
    :cond_6
    move-object v1, v0

    .line 147
    :goto_6
    new-instance v2, LBa/i;

    .line 148
    .line 149
    const/16 v3, 0xa

    .line 150
    .line 151
    invoke-direct {v2, p0, v3}, LBa/i;-><init>(Ljava/lang/Object;I)V

    .line 152
    .line 153
    .line 154
    invoke-direct {p1, v1, v0, v2}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, p1}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 158
    .line 159
    .line 160
    :goto_7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->getMetricPageId()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    invoke-static {p1, p0}, Lcom/apple/android/music/metrics/b;->L(Landroid/content/Context;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    const/4 p0, 0x1

    .line 172
    return p0

    .line 173
    :cond_7
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    return p0
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
