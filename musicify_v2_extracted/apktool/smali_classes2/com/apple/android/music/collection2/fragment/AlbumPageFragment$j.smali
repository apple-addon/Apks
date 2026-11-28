.class public final Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic H:Lz0/t0;

.field public final synthetic L:Lz0/t0;

.field public final synthetic a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic b:Lmh/w;

.field public final synthetic c:LRb/d;

.field public final synthetic d:Ls7/a;

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Lk7/g;

.field public final synthetic j:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:LN8/q;

.field public final synthetic l:LB7/e;

.field public final synthetic x:Lt7/e;

.field public final synthetic y:LU/L;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;Lmh/w;LRb/d;Ls7/a;ZLjava/lang/String;Loi/a;Lk7/g;Loi/a;LN8/q;LB7/e;Lt7/e;LU/L;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->b:Lmh/w;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->c:LRb/d;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->d:Ls7/a;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->h:Lk7/g;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->j:Loi/a;

    .line 21
    .line 22
    iput-object p10, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->k:LN8/q;

    .line 23
    .line 24
    iput-object p11, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->l:LB7/e;

    .line 25
    .line 26
    iput-object p12, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->x:Lt7/e;

    .line 27
    .line 28
    iput-object p13, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->y:LU/L;

    .line 29
    .line 30
    iput-object p14, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->H:Lz0/t0;

    .line 31
    .line 32
    iput-object p15, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->L:Lz0/t0;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    check-cast v7, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    and-int/lit8 v2, v2, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v2, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_a

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const/high16 v3, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {v2, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    invoke-static {v5, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-interface {v7}, Lz0/n;->m()J

    .line 48
    .line 49
    .line 50
    move-result-wide v10

    .line 51
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-static {v4, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 64
    .line 65
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 69
    .line 70
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    if-eqz v11, :cond_d

    .line 75
    .line 76
    invoke-interface {v7}, Lz0/n;->G()V

    .line 77
    .line 78
    .line 79
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    if-eqz v11, :cond_2

    .line 84
    .line 85
    invoke-interface {v7, v10}, Lz0/n;->H(Loi/a;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    invoke-interface {v7}, Lz0/n;->r()V

    .line 90
    .line 91
    .line 92
    :goto_1
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 93
    .line 94
    invoke-static {v5, v10, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 95
    .line 96
    .line 97
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 98
    .line 99
    invoke-static {v8, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 107
    .line 108
    invoke-static {v7, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 109
    .line 110
    .line 111
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 112
    .line 113
    invoke-static {v7, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 114
    .line 115
    .line 116
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 117
    .line 118
    invoke-static {v4, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 119
    .line 120
    .line 121
    sget v4, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 122
    .line 123
    iget-object v15, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 124
    .line 125
    iget-object v4, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->b:Lmh/w;

    .line 126
    .line 127
    iget-object v5, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->c:LRb/d;

    .line 128
    .line 129
    const/4 v6, 0x6

    .line 130
    invoke-virtual {v15, v4, v5, v7, v6}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->x1(Lmh/w;LRb/d;Lz0/n;I)V

    .line 131
    .line 132
    .line 133
    invoke-static {v2, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    const v3, -0x1f522574

    .line 138
    .line 139
    .line 140
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 141
    .line 142
    .line 143
    iget-object v3, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->h:Lk7/g;

    .line 144
    .line 145
    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 154
    .line 155
    if-nez v5, :cond_4

    .line 156
    .line 157
    if-ne v6, v10, :cond_3

    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_3
    move-object v11, v3

    .line 161
    goto :goto_3

    .line 162
    :cond_4
    :goto_2
    new-instance v16, Lcom/apple/android/music/collection2/fragment/x;

    .line 163
    .line 164
    const-string v21, "onButtonPlaced(Landroidx/compose/ui/geometry/Rect;)V"

    .line 165
    .line 166
    const/16 v22, 0x0

    .line 167
    .line 168
    const/16 v17, 0x1

    .line 169
    .line 170
    const-class v19, Lk7/g;

    .line 171
    .line 172
    const-string v20, "onButtonPlaced"

    .line 173
    .line 174
    move-object/from16 v18, v3

    .line 175
    .line 176
    invoke-direct/range {v16 .. v22}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 177
    .line 178
    .line 179
    move-object/from16 v6, v16

    .line 180
    .line 181
    move-object/from16 v11, v18

    .line 182
    .line 183
    invoke-interface {v7, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    :goto_3
    check-cast v6, Lvi/g;

    .line 187
    .line 188
    invoke-interface {v7}, Lz0/n;->J()V

    .line 189
    .line 190
    .line 191
    check-cast v6, Loi/l;

    .line 192
    .line 193
    const v3, -0xe78abc3

    .line 194
    .line 195
    .line 196
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 197
    .line 198
    .line 199
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 200
    .line 201
    invoke-interface {v7, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    check-cast v3, Landroid/content/Context;

    .line 206
    .line 207
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 208
    .line 209
    invoke-interface {v7, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    check-cast v5, Landroid/content/res/Resources;

    .line 214
    .line 215
    const v8, 0x7f63e7b5

    .line 216
    .line 217
    .line 218
    invoke-interface {v7, v8}, Lz0/n;->P(I)V

    .line 219
    .line 220
    .line 221
    invoke-interface {v7, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v8

    .line 225
    iget-boolean v14, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->e:Z

    .line 226
    .line 227
    invoke-interface {v7, v14}, Lz0/n;->c(Z)Z

    .line 228
    .line 229
    .line 230
    move-result v13

    .line 231
    or-int/2addr v8, v13

    .line 232
    iget-object v13, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->f:Ljava/lang/String;

    .line 233
    .line 234
    invoke-interface {v7, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v16

    .line 238
    or-int v8, v8, v16

    .line 239
    .line 240
    const/16 p1, 0x0

    .line 241
    .line 242
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v12

    .line 246
    if-nez v8, :cond_6

    .line 247
    .line 248
    if-ne v12, v10, :cond_5

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_5
    move-object/from16 v23, v2

    .line 252
    .line 253
    goto/16 :goto_7

    .line 254
    .line 255
    :cond_6
    :goto_4
    if-nez v14, :cond_7

    .line 256
    .line 257
    move-object/from16 v12, p1

    .line 258
    .line 259
    move-object/from16 v23, v2

    .line 260
    .line 261
    goto :goto_6

    .line 262
    :cond_7
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    const-string v12, "getString(...)"

    .line 267
    .line 268
    if-eqz v13, :cond_8

    .line 269
    .line 270
    new-instance v16, LBa/C$d;

    .line 271
    .line 272
    const v9, 0x7f1407ab

    .line 273
    .line 274
    .line 275
    invoke-virtual {v5, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v9

    .line 279
    invoke-static {v9, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    new-instance v1, LO/g1;

    .line 283
    .line 284
    move-object/from16 v23, v2

    .line 285
    .line 286
    const/4 v2, 0x4

    .line 287
    invoke-direct {v1, v6, v2}, LO/g1;-><init>(Ljava/lang/Object;I)V

    .line 288
    .line 289
    .line 290
    new-instance v2, Lb0/P1;

    .line 291
    .line 292
    const/4 v6, 0x1

    .line 293
    invoke-direct {v2, v15, v3, v13, v6}, Lb0/P1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 294
    .line 295
    .line 296
    const/16 v19, 0x0

    .line 297
    .line 298
    const/16 v22, 0x4

    .line 299
    .line 300
    const v18, 0x7f0805e2

    .line 301
    .line 302
    .line 303
    move-object/from16 v20, v1

    .line 304
    .line 305
    move-object/from16 v21, v2

    .line 306
    .line 307
    move-object/from16 v17, v9

    .line 308
    .line 309
    invoke-direct/range {v16 .. v22}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 310
    .line 311
    .line 312
    move-object/from16 v1, v16

    .line 313
    .line 314
    invoke-virtual {v8, v1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    goto :goto_5

    .line 318
    :cond_8
    move-object/from16 v23, v2

    .line 319
    .line 320
    :goto_5
    new-instance v16, LBa/C$d;

    .line 321
    .line 322
    const v1, 0x7f1409a4

    .line 323
    .line 324
    .line 325
    invoke-virtual {v5, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-static {v1, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    const/16 v19, 0x0

    .line 333
    .line 334
    const/16 v22, 0xc

    .line 335
    .line 336
    const v18, 0x7f0804d5

    .line 337
    .line 338
    .line 339
    const/16 v20, 0x0

    .line 340
    .line 341
    iget-object v2, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->g:Loi/a;

    .line 342
    .line 343
    move-object/from16 v17, v1

    .line 344
    .line 345
    move-object/from16 v21, v2

    .line 346
    .line 347
    invoke-direct/range {v16 .. v22}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 348
    .line 349
    .line 350
    move-object/from16 v1, v16

    .line 351
    .line 352
    invoke-virtual {v8, v1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    invoke-static {v8}, LBd/c;->d(Lci/b;)Lci/b;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    move-object v12, v1

    .line 360
    :goto_6
    invoke-interface {v7, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    :goto_7
    check-cast v12, Ljava/util/List;

    .line 364
    .line 365
    invoke-interface {v7}, Lz0/n;->J()V

    .line 366
    .line 367
    .line 368
    invoke-interface {v7}, Lz0/n;->J()V

    .line 369
    .line 370
    .line 371
    if-eqz v14, :cond_9

    .line 372
    .line 373
    iget-object v1, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->j:Loi/a;

    .line 374
    .line 375
    move-object v5, v1

    .line 376
    :goto_8
    move-object v1, v13

    .line 377
    goto :goto_9

    .line 378
    :cond_9
    move-object/from16 v5, p1

    .line 379
    .line 380
    goto :goto_8

    .line 381
    :goto_9
    new-instance v13, Lcom/apple/android/music/collection2/fragment/y;

    .line 382
    .line 383
    iget-object v2, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->l:LB7/e;

    .line 384
    .line 385
    iget-object v3, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->x:Lt7/e;

    .line 386
    .line 387
    iget-object v6, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->y:LU/L;

    .line 388
    .line 389
    iget-object v8, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->H:Lz0/t0;

    .line 390
    .line 391
    iget-object v9, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->L:Lz0/t0;

    .line 392
    .line 393
    move-object/from16 v16, v2

    .line 394
    .line 395
    move-object/from16 v17, v3

    .line 396
    .line 397
    move-object/from16 v19, v4

    .line 398
    .line 399
    move-object/from16 v18, v6

    .line 400
    .line 401
    move-object/from16 v20, v8

    .line 402
    .line 403
    move-object/from16 v21, v9

    .line 404
    .line 405
    invoke-direct/range {v13 .. v21}, Lcom/apple/android/music/collection2/fragment/y;-><init>(ZLcom/apple/android/music/collection2/fragment/AlbumPageFragment;LB7/e;Lt7/e;LU/L;Lmh/w;Lz0/t0;Lz0/t0;)V

    .line 406
    .line 407
    .line 408
    move-object/from16 v9, v19

    .line 409
    .line 410
    const v2, 0x1515371c

    .line 411
    .line 412
    .line 413
    const/4 v6, 0x1

    .line 414
    invoke-static {v2, v6, v13, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 415
    .line 416
    .line 417
    move-result-object v6

    .line 418
    iget-object v3, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->d:Ls7/a;

    .line 419
    .line 420
    const v8, 0x180006

    .line 421
    .line 422
    .line 423
    move-object v4, v12

    .line 424
    move-object/from16 v2, v23

    .line 425
    .line 426
    invoke-static/range {v2 .. v8}, Ls7/e;->a(LO0/i;Ls7/a;Ljava/util/List;Loi/a;LH0/h;Lz0/n;I)V

    .line 427
    .line 428
    .line 429
    const v2, -0x1f5116bd

    .line 430
    .line 431
    .line 432
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    .line 433
    .line 434
    .line 435
    if-eqz v1, :cond_c

    .line 436
    .line 437
    iget-object v0, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;->k:LN8/q;

    .line 438
    .line 439
    invoke-interface {v0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    const/4 v2, 0x0

    .line 444
    invoke-static {v1, v7, v2}, Lue/a;->b(LN8/d;Lz0/n;I)V

    .line 445
    .line 446
    .line 447
    invoke-interface {v0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 448
    .line 449
    .line 450
    move-result-object v4

    .line 451
    const v0, -0x1f50deb6

    .line 452
    .line 453
    .line 454
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 455
    .line 456
    .line 457
    invoke-interface {v7, v15}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    move-result v0

    .line 461
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v1

    .line 465
    if-nez v0, :cond_a

    .line 466
    .line 467
    if-ne v1, v10, :cond_b

    .line 468
    .line 469
    :cond_a
    new-instance v13, Lcom/apple/android/music/collection2/fragment/z;

    .line 470
    .line 471
    const-class v16, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 472
    .line 473
    const-string v17, "onClassicalTooltipDismissed"

    .line 474
    .line 475
    const/4 v14, 0x0

    .line 476
    const-string v18, "onClassicalTooltipDismissed()V"

    .line 477
    .line 478
    const/16 v19, 0x0

    .line 479
    .line 480
    invoke-direct/range {v13 .. v19}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 481
    .line 482
    .line 483
    invoke-interface {v7, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 484
    .line 485
    .line 486
    move-object v1, v13

    .line 487
    :cond_b
    check-cast v1, Lvi/g;

    .line 488
    .line 489
    invoke-interface {v7}, Lz0/n;->J()V

    .line 490
    .line 491
    .line 492
    move-object v5, v1

    .line 493
    check-cast v5, Loi/a;

    .line 494
    .line 495
    const/4 v6, 0x0

    .line 496
    const/16 v8, 0x180

    .line 497
    .line 498
    move-object v3, v9

    .line 499
    move-object v2, v11

    .line 500
    invoke-static/range {v2 .. v8}, Lk7/b;->a(Lk7/g;Lmh/w;LN8/d;Loi/a;LO0/i;Lz0/n;I)V

    .line 501
    .line 502
    .line 503
    :cond_c
    invoke-interface {v7}, Lz0/n;->J()V

    .line 504
    .line 505
    .line 506
    invoke-interface {v7}, Lz0/n;->u()V

    .line 507
    .line 508
    .line 509
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 510
    .line 511
    return-object v0

    .line 512
    :cond_d
    const/16 p1, 0x0

    .line 513
    .line 514
    invoke-static {}, LNj/K;->g()V

    .line 515
    .line 516
    .line 517
    throw p1
.end method
