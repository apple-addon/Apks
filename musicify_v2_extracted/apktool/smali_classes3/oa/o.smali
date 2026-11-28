.class public final synthetic Loa/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/radio3/g;

.field public final synthetic b:Z

.field public final synthetic c:LO0/i;

.field public final synthetic d:Ljava/util/ArrayList;

.field public final synthetic e:Loi/p;

.field public final synthetic f:Loi/q;

.field public final synthetic g:Loi/q;

.field public final synthetic h:I

.field public final synthetic j:LZb/g;

.field public final synthetic k:LZb/g;

.field public final synthetic l:Loi/a;

.field public final synthetic x:Lmh/w;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/radio3/g;ZLO0/i;Ljava/util/ArrayList;Loi/p;Loi/q;Loi/q;ILZb/g;LZb/g;Loi/a;Lmh/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loa/o;->a:Lcom/apple/android/music/radio3/g;

    .line 5
    .line 6
    iput-boolean p2, p0, Loa/o;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Loa/o;->c:LO0/i;

    .line 9
    .line 10
    iput-object p4, p0, Loa/o;->d:Ljava/util/ArrayList;

    .line 11
    .line 12
    iput-object p5, p0, Loa/o;->e:Loi/p;

    .line 13
    .line 14
    iput-object p6, p0, Loa/o;->f:Loi/q;

    .line 15
    .line 16
    iput-object p7, p0, Loa/o;->g:Loi/q;

    .line 17
    .line 18
    iput p8, p0, Loa/o;->h:I

    .line 19
    .line 20
    iput-object p9, p0, Loa/o;->j:LZb/g;

    .line 21
    .line 22
    iput-object p10, p0, Loa/o;->k:LZb/g;

    .line 23
    .line 24
    iput-object p11, p0, Loa/o;->l:Loi/a;

    .line 25
    .line 26
    iput-object p12, p0, Loa/o;->x:Lmh/w;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/E;

    .line 6
    .line 7
    const-string v2, "$this$LazyColumn"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v2, v0, Loa/o;->a:Lcom/apple/android/music/radio3/g;

    .line 13
    .line 14
    check-cast v2, Lcom/apple/android/music/radio3/g$c;

    .line 15
    .line 16
    iget-boolean v3, v2, Lcom/apple/android/music/radio3/g$c;->a:Z

    .line 17
    .line 18
    const/4 v9, 0x1

    .line 19
    const/4 v10, 0x3

    .line 20
    const/4 v11, 0x0

    .line 21
    iget-boolean v4, v0, Loa/o;->b:Z

    .line 22
    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    new-instance v3, Lcom/apple/android/music/radio3/f$b;

    .line 26
    .line 27
    iget-object v5, v0, Loa/o;->l:Loi/a;

    .line 28
    .line 29
    invoke-direct {v3, v5, v4}, Lcom/apple/android/music/radio3/f$b;-><init>(Loi/a;Z)V

    .line 30
    .line 31
    .line 32
    new-instance v5, LH0/h;

    .line 33
    .line 34
    const v6, 0x45b20980    # 5697.1875f

    .line 35
    .line 36
    .line 37
    invoke-direct {v5, v6, v3, v9}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 38
    .line 39
    .line 40
    invoke-static {v1, v11, v5, v10}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v14, v0, Loa/o;->c:LO0/i;

    .line 44
    .line 45
    if-nez v4, :cond_1

    .line 46
    .line 47
    new-instance v2, Lcom/apple/android/music/radio3/f$c;

    .line 48
    .line 49
    iget-object v3, v0, Loa/o;->x:Lmh/w;

    .line 50
    .line 51
    invoke-direct {v2, v14, v3}, Lcom/apple/android/music/radio3/f$c;-><init>(LO0/i;Lmh/w;)V

    .line 52
    .line 53
    .line 54
    new-instance v3, LH0/h;

    .line 55
    .line 56
    const v4, 0x5704a337

    .line 57
    .line 58
    .line 59
    invoke-direct {v3, v4, v2, v9}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 60
    .line 61
    .line 62
    invoke-static {v1, v11, v3, v10}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    iget-boolean v2, v2, Lcom/apple/android/music/radio3/g$c;->a:Z

    .line 67
    .line 68
    if-eqz v2, :cond_2

    .line 69
    .line 70
    sget-object v2, Loa/b;->a:LH0/h;

    .line 71
    .line 72
    invoke-static {v1, v11, v2, v10}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    iget-object v2, v0, Loa/o;->d:Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v18

    .line 81
    const/16 v19, 0x0

    .line 82
    .line 83
    move/from16 v16, v19

    .line 84
    .line 85
    :goto_1
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_1e

    .line 90
    .line 91
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    add-int/lit8 v20, v16, 0x1

    .line 96
    .line 97
    if-ltz v16, :cond_1d

    .line 98
    .line 99
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 100
    .line 101
    const-string v3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.EditorialElement"

    .line 102
    .line 103
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    move-object v13, v2

    .line 107
    check-cast v13, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 108
    .line 109
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    if-eqz v3, :cond_3

    .line 114
    .line 115
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    move-object/from16 v25, v3

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_3
    move-object/from16 v25, v11

    .line 127
    .line 128
    :goto_2
    const-string v3, "contents"

    .line 129
    .line 130
    const/16 v4, 0x13c

    .line 131
    .line 132
    if-nez v25, :cond_4

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_4
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Integer;->intValue()I

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    const/16 v6, 0x1e8

    .line 140
    .line 141
    if-eq v5, v6, :cond_8

    .line 142
    .line 143
    :goto_3
    if-nez v25, :cond_5

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_5
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Integer;->intValue()I

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-ne v5, v4, :cond_6

    .line 151
    .line 152
    goto :goto_5

    .line 153
    :cond_6
    :goto_4
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    if-eqz v5, :cond_7

    .line 158
    .line 159
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 164
    .line 165
    goto :goto_6

    .line 166
    :cond_7
    move-object v5, v11

    .line 167
    goto :goto_6

    .line 168
    :cond_8
    :goto_5
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    if-eqz v5, :cond_7

    .line 173
    .line 174
    const-string v6, "children"

    .line 175
    .line 176
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 181
    .line 182
    :goto_6
    if-eqz v5, :cond_9

    .line 183
    .line 184
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    goto :goto_7

    .line 189
    :cond_9
    move-object v5, v11

    .line 190
    :goto_7
    if-eqz v5, :cond_11

    .line 191
    .line 192
    array-length v6, v5

    .line 193
    if-nez v6, :cond_a

    .line 194
    .line 195
    goto :goto_b

    .line 196
    :cond_a
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    instance-of v6, v6, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 201
    .line 202
    if-nez v6, :cond_b

    .line 203
    .line 204
    invoke-static {v5}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    move-object/from16 v27, v3

    .line 209
    .line 210
    goto :goto_c

    .line 211
    :cond_b
    new-instance v6, Ljava/util/ArrayList;

    .line 212
    .line 213
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 214
    .line 215
    .line 216
    array-length v7, v5

    .line 217
    move/from16 v8, v19

    .line 218
    .line 219
    :goto_8
    if-ge v8, v7, :cond_10

    .line 220
    .line 221
    aget-object v12, v5, v8

    .line 222
    .line 223
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 224
    .line 225
    .line 226
    move-result-object v15

    .line 227
    if-eqz v15, :cond_c

    .line 228
    .line 229
    invoke-interface {v15, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    check-cast v15, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 234
    .line 235
    if-eqz v15, :cond_c

    .line 236
    .line 237
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 238
    .line 239
    .line 240
    move-result-object v15

    .line 241
    if-eqz v15, :cond_c

    .line 242
    .line 243
    invoke-static {v15}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v15

    .line 247
    check-cast v15, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_c
    move-object v15, v11

    .line 251
    :goto_9
    if-nez v15, :cond_e

    .line 252
    .line 253
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 254
    .line 255
    .line 256
    move-result-object v15

    .line 257
    if-eqz v15, :cond_f

    .line 258
    .line 259
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 260
    .line 261
    .line 262
    move-result-object v15

    .line 263
    if-eqz v15, :cond_d

    .line 264
    .line 265
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLink()Lcom/apple/android/music/mediaapi/models/Link;

    .line 266
    .line 267
    .line 268
    move-result-object v15

    .line 269
    goto :goto_a

    .line 270
    :cond_d
    move-object v15, v11

    .line 271
    :goto_a
    if-eqz v15, :cond_f

    .line 272
    .line 273
    :cond_e
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    :cond_f
    add-int/lit8 v8, v8, 0x1

    .line 277
    .line 278
    goto :goto_8

    .line 279
    :cond_10
    move-object/from16 v27, v6

    .line 280
    .line 281
    goto :goto_c

    .line 282
    :cond_11
    :goto_b
    move-object/from16 v27, v11

    .line 283
    .line 284
    :goto_c
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    if-eqz v3, :cond_12

    .line 289
    .line 290
    const-string v5, "room"

    .line 291
    .line 292
    invoke-interface {v3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 297
    .line 298
    if-eqz v3, :cond_12

    .line 299
    .line 300
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    if-eqz v3, :cond_12

    .line 305
    .line 306
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 311
    .line 312
    goto :goto_d

    .line 313
    :cond_12
    move-object v3, v11

    .line 314
    :goto_d
    if-eqz v3, :cond_13

    .line 315
    .line 316
    new-instance v5, Loa/q;

    .line 317
    .line 318
    iget-object v6, v0, Loa/o;->e:Loi/p;

    .line 319
    .line 320
    const/4 v7, 0x0

    .line 321
    invoke-direct {v5, v6, v3, v13, v7}, Loa/q;-><init>(Loi/p;Ljava/io/Serializable;Ljava/io/Serializable;I)V

    .line 322
    .line 323
    .line 324
    move-object/from16 v28, v5

    .line 325
    .line 326
    goto :goto_e

    .line 327
    :cond_13
    move-object/from16 v28, v11

    .line 328
    .line 329
    :goto_e
    iget-object v3, v0, Loa/o;->f:Loi/q;

    .line 330
    .line 331
    iget-object v5, v0, Loa/o;->g:Loi/q;

    .line 332
    .line 333
    if-nez v25, :cond_15

    .line 334
    .line 335
    :cond_14
    move-object/from16 v4, v27

    .line 336
    .line 337
    goto :goto_f

    .line 338
    :cond_15
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Integer;->intValue()I

    .line 339
    .line 340
    .line 341
    move-result v6

    .line 342
    if-ne v6, v4, :cond_14

    .line 343
    .line 344
    move-object/from16 v4, v27

    .line 345
    .line 346
    check-cast v4, Ljava/util/Collection;

    .line 347
    .line 348
    if-eqz v4, :cond_1c

    .line 349
    .line 350
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    if-eqz v4, :cond_16

    .line 355
    .line 356
    goto/16 :goto_12

    .line 357
    .line 358
    :cond_16
    sget-object v4, Loa/b;->b:LH0/h;

    .line 359
    .line 360
    invoke-static {v1, v11, v4, v10}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    new-instance v6, Loa/r;

    .line 368
    .line 369
    invoke-direct {v6, v3}, Loa/r;-><init>(Loi/q;)V

    .line 370
    .line 371
    .line 372
    new-instance v7, Lcom/apple/android/music/storeapi/stores/a;

    .line 373
    .line 374
    const/4 v3, 0x1

    .line 375
    invoke-direct {v7, v5, v3}, Lcom/apple/android/music/storeapi/stores/a;-><init>(Ljava/lang/Object;I)V

    .line 376
    .line 377
    .line 378
    const/4 v8, 0x2

    .line 379
    iget v3, v0, Loa/o;->h:I

    .line 380
    .line 381
    move-object v5, v2

    .line 382
    move-object v2, v14

    .line 383
    move-object/from16 v4, v27

    .line 384
    .line 385
    invoke-static/range {v1 .. v8}, LSb/G3;->a(LU/E;LO0/i;ILjava/util/List;Ljava/lang/String;Loi/q;Loi/p;I)V

    .line 386
    .line 387
    .line 388
    sget-object v2, Loa/b;->c:LH0/h;

    .line 389
    .line 390
    invoke-static {v1, v11, v2, v10}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 391
    .line 392
    .line 393
    goto/16 :goto_12

    .line 394
    .line 395
    :goto_f
    if-nez v25, :cond_18

    .line 396
    .line 397
    :cond_17
    move-object/from16 v17, v3

    .line 398
    .line 399
    move-object/from16 v22, v13

    .line 400
    .line 401
    goto :goto_11

    .line 402
    :cond_18
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Integer;->intValue()I

    .line 403
    .line 404
    .line 405
    move-result v6

    .line 406
    const/16 v7, 0x187

    .line 407
    .line 408
    if-ne v6, v7, :cond_17

    .line 409
    .line 410
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getLinks()[Lcom/apple/android/music/mediaapi/models/Link;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    if-eqz v2, :cond_19

    .line 415
    .line 416
    invoke-static {v2}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    move-object v15, v2

    .line 421
    goto :goto_10

    .line 422
    :cond_19
    move-object v15, v11

    .line 423
    :goto_10
    move-object v2, v15

    .line 424
    check-cast v2, Ljava/util/Collection;

    .line 425
    .line 426
    if-eqz v2, :cond_1c

    .line 427
    .line 428
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    if-eqz v2, :cond_1a

    .line 433
    .line 434
    goto :goto_12

    .line 435
    :cond_1a
    new-instance v12, Loa/t;

    .line 436
    .line 437
    move-object/from16 v17, v3

    .line 438
    .line 439
    invoke-direct/range {v12 .. v17}, Loa/t;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;LO0/i;Ljava/util/List;ILoi/q;)V

    .line 440
    .line 441
    .line 442
    new-instance v2, LH0/h;

    .line 443
    .line 444
    const v3, -0x113aaf3f

    .line 445
    .line 446
    .line 447
    invoke-direct {v2, v3, v12, v9}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 448
    .line 449
    .line 450
    invoke-static {v1, v11, v2, v10}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 451
    .line 452
    .line 453
    goto :goto_12

    .line 454
    :goto_11
    move-object/from16 v27, v4

    .line 455
    .line 456
    check-cast v27, Ljava/util/Collection;

    .line 457
    .line 458
    if-eqz v27, :cond_1c

    .line 459
    .line 460
    invoke-interface/range {v27 .. v27}, Ljava/util/Collection;->isEmpty()Z

    .line 461
    .line 462
    .line 463
    move-result v3

    .line 464
    if-eqz v3, :cond_1b

    .line 465
    .line 466
    goto :goto_12

    .line 467
    :cond_1b
    new-instance v21, Loa/w;

    .line 468
    .line 469
    iget-object v3, v0, Loa/o;->j:LZb/g;

    .line 470
    .line 471
    iget-object v6, v0, Loa/o;->k:LZb/g;

    .line 472
    .line 473
    move-object/from16 v26, v2

    .line 474
    .line 475
    move-object/from16 v23, v3

    .line 476
    .line 477
    move-object/from16 v27, v4

    .line 478
    .line 479
    move-object/from16 v30, v5

    .line 480
    .line 481
    move-object/from16 v24, v6

    .line 482
    .line 483
    move-object/from16 v29, v17

    .line 484
    .line 485
    invoke-direct/range {v21 .. v30}, Loa/w;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;LZb/g;LZb/g;Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;Loa/q;Loi/q;Loi/q;)V

    .line 486
    .line 487
    .line 488
    move-object/from16 v2, v21

    .line 489
    .line 490
    new-instance v3, LH0/h;

    .line 491
    .line 492
    const v4, -0x60329c5f

    .line 493
    .line 494
    .line 495
    invoke-direct {v3, v4, v2, v9}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 496
    .line 497
    .line 498
    invoke-static {v1, v11, v3, v10}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 499
    .line 500
    .line 501
    :cond_1c
    :goto_12
    move/from16 v16, v20

    .line 502
    .line 503
    goto/16 :goto_1

    .line 504
    .line 505
    :cond_1d
    invoke-static {}, Lbi/o;->z()V

    .line 506
    .line 507
    .line 508
    throw v11

    .line 509
    :cond_1e
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 510
    .line 511
    return-object v0
.end method
