.class public final Lcom/apple/android/music/collection/mediaapi/fragment/d1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/R0;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/r0;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Lq7/k;

.field public final synthetic f:LT0/o;

.field public final synthetic g:F

.field public final synthetic h:Z

.field public final synthetic j:Lcom/apple/android/music/ui/modal/Y0;

.field public final synthetic k:Lz0/t0;

.field public final synthetic l:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic x:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic y:Lz0/r0;


# direct methods
.method public constructor <init>(Lz0/r0;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;IILq7/k;LT0/o;FZLcom/apple/android/music/ui/modal/Y0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->a:Lz0/r0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->e:Lq7/k;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->f:LT0/o;

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->g:F

    .line 17
    .line 18
    iput-boolean p8, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->j:Lcom/apple/android/music/ui/modal/Y0;

    .line 21
    .line 22
    iput-object p10, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->k:Lz0/t0;

    .line 23
    .line 24
    iput-object p11, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->l:Lz0/t0;

    .line 25
    .line 26
    iput-object p12, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->x:Lz0/t0;

    .line 27
    .line 28
    iput-object p13, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->y:Lz0/r0;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    move-object/from16 v3, p1

    .line 6
    .line 7
    check-cast v3, LS/R0;

    .line 8
    .line 9
    move-object/from16 v14, p2

    .line 10
    .line 11
    check-cast v14, Lz0/n;

    .line 12
    .line 13
    move-object/from16 v4, p3

    .line 14
    .line 15
    check-cast v4, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const-string v5, "it"

    .line 22
    .line 23
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    and-int/lit8 v3, v4, 0x11

    .line 27
    .line 28
    const/16 v4, 0x10

    .line 29
    .line 30
    if-ne v3, v4, :cond_1

    .line 31
    .line 32
    invoke-interface {v14}, Lz0/n;->j()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-interface {v14}, Lz0/n;->I()V

    .line 40
    .line 41
    .line 42
    goto/16 :goto_6

    .line 43
    .line 44
    :cond_1
    :goto_0
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 45
    .line 46
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->a:Lz0/r0;

    .line 47
    .line 48
    invoke-interface {v3}, Lz0/r0;->p()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-static {v14, v3}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    const/4 v5, 0x0

    .line 57
    const/16 v9, 0xd

    .line 58
    .line 59
    const/4 v7, 0x0

    .line 60
    const/4 v8, 0x0

    .line 61
    invoke-static/range {v4 .. v9}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    sget-object v5, LS/e;->a:LS/e$k;

    .line 66
    .line 67
    sget-object v6, LO0/c$a;->j:LO0/e$b;

    .line 68
    .line 69
    invoke-static {v5, v6, v14, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-interface {v14}, Lz0/n;->m()J

    .line 74
    .line 75
    .line 76
    move-result-wide v6

    .line 77
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    invoke-interface {v14}, Lz0/n;->q()Lz0/J0;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    invoke-static {v3, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 90
    .line 91
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 95
    .line 96
    invoke-interface {v14}, Lz0/n;->k()Lz0/c;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    if-eqz v9, :cond_e

    .line 101
    .line 102
    invoke-interface {v14}, Lz0/n;->G()V

    .line 103
    .line 104
    .line 105
    invoke-interface {v14}, Lz0/n;->g()Z

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    if-eqz v9, :cond_2

    .line 110
    .line 111
    invoke-interface {v14, v8}, Lz0/n;->H(Loi/a;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_2
    invoke-interface {v14}, Lz0/n;->r()V

    .line 116
    .line 117
    .line 118
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 119
    .line 120
    invoke-static {v5, v8, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 121
    .line 122
    .line 123
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 124
    .line 125
    invoke-static {v7, v5, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 133
    .line 134
    invoke-static {v14, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 135
    .line 136
    .line 137
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 138
    .line 139
    invoke-static {v14, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 140
    .line 141
    .line 142
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 143
    .line 144
    invoke-static {v3, v5, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 145
    .line 146
    .line 147
    const/high16 v3, 0x3f800000    # 1.0f

    .line 148
    .line 149
    float-to-double v5, v3

    .line 150
    const-wide/16 v7, 0x0

    .line 151
    .line 152
    cmpl-double v5, v5, v7

    .line 153
    .line 154
    if-lez v5, :cond_3

    .line 155
    .line 156
    :goto_2
    move-object v5, v4

    .line 157
    goto :goto_3

    .line 158
    :cond_3
    const-string v5, "invalid weight; must be greater than zero"

    .line 159
    .line 160
    invoke-static {v5}, LT/a;->a(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :goto_3
    new-instance v4, LS/x0;

    .line 165
    .line 166
    invoke-direct {v4, v3, v1}, LS/x0;-><init>(FZ)V

    .line 167
    .line 168
    .line 169
    sget-object v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 170
    .line 171
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 172
    .line 173
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->y1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    invoke-static {v3, v6, v14}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->x1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;Lz0/n;)Lq7/j;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    new-instance v9, Lkotlin/Pair;

    .line 182
    .line 183
    iget v7, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->c:I

    .line 184
    .line 185
    int-to-float v7, v7

    .line 186
    new-instance v8, LO1/f;

    .line 187
    .line 188
    invoke-direct {v8, v7}, LO1/f;-><init>(F)V

    .line 189
    .line 190
    .line 191
    iget v7, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->d:I

    .line 192
    .line 193
    int-to-float v7, v7

    .line 194
    new-instance v10, LO1/f;

    .line 195
    .line 196
    invoke-direct {v10, v7}, LO1/f;-><init>(F)V

    .line 197
    .line 198
    .line 199
    invoke-direct {v9, v8, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/fragment/b1;

    .line 203
    .line 204
    iget-object v8, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->k:Lz0/t0;

    .line 205
    .line 206
    invoke-direct {v7, v3, v8}, Lcom/apple/android/music/collection/mediaapi/fragment/b1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lz0/t0;)V

    .line 207
    .line 208
    .line 209
    const v10, 0x17b95948

    .line 210
    .line 211
    .line 212
    invoke-static {v10, v1, v7, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 213
    .line 214
    .line 215
    move-result-object v7

    .line 216
    new-instance v10, Lcom/apple/android/music/collection/mediaapi/fragment/c1;

    .line 217
    .line 218
    iget-object v11, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->f:LT0/o;

    .line 219
    .line 220
    iget-object v12, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->l:Lz0/t0;

    .line 221
    .line 222
    invoke-direct {v10, v3, v11, v8, v12}, Lcom/apple/android/music/collection/mediaapi/fragment/c1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;LT0/o;Lz0/t0;Lz0/t0;)V

    .line 223
    .line 224
    .line 225
    const v8, -0x3b08da77

    .line 226
    .line 227
    .line 228
    invoke-static {v8, v1, v10, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 229
    .line 230
    .line 231
    move-result-object v8

    .line 232
    const v10, 0x248c01b2

    .line 233
    .line 234
    .line 235
    invoke-interface {v14, v10}, Lz0/n;->P(I)V

    .line 236
    .line 237
    .line 238
    invoke-interface {v14, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v10

    .line 242
    invoke-interface {v14, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v12

    .line 246
    or-int/2addr v10, v12

    .line 247
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v12

    .line 251
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 252
    .line 253
    if-nez v10, :cond_4

    .line 254
    .line 255
    if-ne v12, v13, :cond_5

    .line 256
    .line 257
    :cond_4
    new-instance v12, Lb9/y;

    .line 258
    .line 259
    invoke-direct {v12, v11, v1, v3}, Lb9/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v14, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    :cond_5
    move-object v10, v12

    .line 266
    check-cast v10, Loi/a;

    .line 267
    .line 268
    invoke-interface {v14}, Lz0/n;->J()V

    .line 269
    .line 270
    .line 271
    const v1, 0x248c2b21

    .line 272
    .line 273
    .line 274
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 275
    .line 276
    .line 277
    invoke-interface {v14, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v1

    .line 281
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v12

    .line 285
    iget-object v15, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->x:Lz0/t0;

    .line 286
    .line 287
    if-nez v1, :cond_6

    .line 288
    .line 289
    if-ne v12, v13, :cond_7

    .line 290
    .line 291
    :cond_6
    new-instance v12, LTa/Y;

    .line 292
    .line 293
    const/4 v1, 0x2

    .line 294
    invoke-direct {v12, v3, v1, v15}, LTa/Y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v14, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    :cond_7
    check-cast v12, Loi/a;

    .line 301
    .line 302
    const v1, 0x248bc556

    .line 303
    .line 304
    .line 305
    invoke-static {v14, v1}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    if-ne v1, v13, :cond_8

    .line 310
    .line 311
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/Z0;

    .line 312
    .line 313
    invoke-direct {v1, v15}, Lcom/apple/android/music/collection/mediaapi/fragment/Z0;-><init>(Lz0/t0;)V

    .line 314
    .line 315
    .line 316
    invoke-interface {v14, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    :cond_8
    check-cast v1, Loi/p;

    .line 320
    .line 321
    invoke-interface {v14}, Lz0/n;->J()V

    .line 322
    .line 323
    .line 324
    const v15, 0x248c7fed

    .line 325
    .line 326
    .line 327
    invoke-interface {v14, v15}, Lz0/n;->P(I)V

    .line 328
    .line 329
    .line 330
    invoke-interface {v14, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    move-result v15

    .line 334
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    if-nez v15, :cond_a

    .line 339
    .line 340
    if-ne v2, v13, :cond_9

    .line 341
    .line 342
    goto :goto_4

    .line 343
    :cond_9
    move-object/from16 p1, v1

    .line 344
    .line 345
    goto :goto_5

    .line 346
    :cond_a
    :goto_4
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/a1;

    .line 347
    .line 348
    iget-object v15, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->y:Lz0/r0;

    .line 349
    .line 350
    move-object/from16 p1, v1

    .line 351
    .line 352
    const/4 v1, 0x0

    .line 353
    invoke-direct {v2, v11, v1, v15}, Lcom/apple/android/music/collection/mediaapi/fragment/a1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    invoke-interface {v14, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    :goto_5
    check-cast v2, Loi/l;

    .line 360
    .line 361
    invoke-interface {v14}, Lz0/n;->J()V

    .line 362
    .line 363
    .line 364
    move-object v1, v5

    .line 365
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->e:Lq7/k;

    .line 366
    .line 367
    const v15, 0x6006c00

    .line 368
    .line 369
    .line 370
    move-object v11, v13

    .line 371
    move-object v13, v2

    .line 372
    move-object v2, v11

    .line 373
    move-object v11, v12

    .line 374
    move-object/from16 v12, p1

    .line 375
    .line 376
    invoke-static/range {v4 .. v15}, Lw7/C;->a(LS/x0;Lq7/k;Lq7/j;LH0/h;LH0/h;Lkotlin/Pair;Loi/a;Loi/a;Loi/p;Loi/l;Lz0/n;I)V

    .line 377
    .line 378
    .line 379
    iget v4, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->g:F

    .line 380
    .line 381
    invoke-static {v1, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    invoke-static {v4, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 386
    .line 387
    .line 388
    const v4, 0x248cbaba

    .line 389
    .line 390
    .line 391
    invoke-interface {v14, v4}, Lz0/n;->P(I)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isAnthemEnabled()Z

    .line 399
    .line 400
    .line 401
    move-result v4

    .line 402
    if-eqz v4, :cond_d

    .line 403
    .line 404
    iget-boolean v4, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->h:Z

    .line 405
    .line 406
    if-nez v4, :cond_d

    .line 407
    .line 408
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 409
    .line 410
    invoke-interface {v14, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v4

    .line 414
    check-cast v4, Lbc/l;

    .line 415
    .line 416
    iget v4, v4, Lbc/l;->r:F

    .line 417
    .line 418
    invoke-static {v1, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 419
    .line 420
    .line 421
    move-result-object v4

    .line 422
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->y1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    invoke-static {v3, v1, v14}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->x1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;Lz0/n;)Lq7/j;

    .line 427
    .line 428
    .line 429
    move-result-object v7

    .line 430
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/d1;->j:Lcom/apple/android/music/ui/modal/Y0;

    .line 431
    .line 432
    const v1, 0x248d066e

    .line 433
    .line 434
    .line 435
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 436
    .line 437
    .line 438
    invoke-interface {v14, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    move-result v1

    .line 442
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v5

    .line 446
    if-nez v1, :cond_b

    .line 447
    .line 448
    if-ne v5, v2, :cond_c

    .line 449
    .line 450
    :cond_b
    new-instance v5, LR4/n;

    .line 451
    .line 452
    const/4 v1, 0x3

    .line 453
    invoke-direct {v5, v3, v1}, LR4/n;-><init>(Ljava/lang/Object;I)V

    .line 454
    .line 455
    .line 456
    invoke-interface {v14, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    :cond_c
    check-cast v5, Loi/l;

    .line 460
    .line 461
    invoke-interface {v14}, Lz0/n;->J()V

    .line 462
    .line 463
    .line 464
    const/4 v8, 0x0

    .line 465
    const/4 v10, 0x0

    .line 466
    iget-object v6, v0, Lcom/apple/android/music/ui/modal/Y0;->a:Lxh/Q;

    .line 467
    .line 468
    const/16 v11, 0x10

    .line 469
    .line 470
    move-object v9, v14

    .line 471
    invoke-static/range {v4 .. v11}, Lw7/i;->a(LO0/i;Loi/l;Lxh/Q;Lq7/j;Loi/l;Lz0/n;II)V

    .line 472
    .line 473
    .line 474
    :cond_d
    invoke-interface {v14}, Lz0/n;->J()V

    .line 475
    .line 476
    .line 477
    invoke-interface {v14}, Lz0/n;->u()V

    .line 478
    .line 479
    .line 480
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 481
    .line 482
    return-object v0

    .line 483
    :cond_e
    invoke-static {}, LNj/K;->g()V

    .line 484
    .line 485
    .line 486
    const/4 v0, 0x0

    .line 487
    throw v0
.end method
