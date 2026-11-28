.class public final synthetic Lla/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic H:Lla/d;

.field public final synthetic L:F

.field public final synthetic M:I

.field public final synthetic Q:I

.field public final synthetic T:I

.field public final synthetic U:Ljava/lang/Integer;

.field public final synthetic V:F

.field public final synthetic a:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lla/m2;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Z

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/util/Map;

.field public final synthetic l:Lmh/w;

.field public final synthetic x:Loi/a;

.field public final synthetic y:LN8/d;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/m2;ZZZZLjava/lang/String;Ljava/util/Map;Lmh/w;Loi/a;LN8/d;Lla/d;FIIILjava/lang/Integer;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lla/y;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    iput-object p2, p0, Lla/y;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object p3, p0, Lla/y;->c:Ljava/lang/String;

    iput-object p4, p0, Lla/y;->d:Lla/m2;

    iput-boolean p5, p0, Lla/y;->e:Z

    iput-boolean p6, p0, Lla/y;->f:Z

    iput-boolean p7, p0, Lla/y;->g:Z

    iput-boolean p8, p0, Lla/y;->h:Z

    iput-object p9, p0, Lla/y;->j:Ljava/lang/String;

    iput-object p10, p0, Lla/y;->k:Ljava/util/Map;

    iput-object p11, p0, Lla/y;->l:Lmh/w;

    iput-object p12, p0, Lla/y;->x:Loi/a;

    iput-object p13, p0, Lla/y;->y:LN8/d;

    iput-object p14, p0, Lla/y;->H:Lla/d;

    iput p15, p0, Lla/y;->L:F

    move/from16 p1, p16

    iput p1, p0, Lla/y;->M:I

    move/from16 p1, p17

    iput p1, p0, Lla/y;->Q:I

    move/from16 p1, p18

    iput p1, p0, Lla/y;->T:I

    move-object/from16 p1, p19

    iput-object p1, p0, Lla/y;->U:Ljava/lang/Integer;

    move/from16 p1, p20

    iput p1, p0, Lla/y;->V:F

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 42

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
    iget-object v2, v0, Lla/y;->d:Lla/m2;

    .line 13
    .line 14
    iget-object v14, v0, Lla/y;->l:Lmh/w;

    .line 15
    .line 16
    const-string v15, "artist-identity"

    .line 17
    .line 18
    const/4 v13, 0x1

    .line 19
    iget-object v7, v0, Lla/y;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 20
    .line 21
    iget-object v5, v0, Lla/y;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    iget-object v8, v0, Lla/y;->c:Ljava/lang/String;

    .line 24
    .line 25
    iget-boolean v4, v0, Lla/y;->e:Z

    .line 26
    .line 27
    iget-boolean v6, v0, Lla/y;->g:Z

    .line 28
    .line 29
    iget-object v10, v0, Lla/y;->j:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v9, v0, Lla/y;->k:Ljava/util/Map;

    .line 32
    .line 33
    iget-object v11, v0, Lla/y;->x:Loi/a;

    .line 34
    .line 35
    iget-object v12, v0, Lla/y;->y:LN8/d;

    .line 36
    .line 37
    iget-object v3, v0, Lla/y;->H:Lla/d;

    .line 38
    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    new-instance v16, Lla/M;

    .line 42
    .line 43
    iget-object v2, v2, Lla/m2;->a:Ljava/lang/String;

    .line 44
    .line 45
    move-object/from16 v21, v2

    .line 46
    .line 47
    move-object/from16 v25, v3

    .line 48
    .line 49
    move-object/from16 v18, v5

    .line 50
    .line 51
    move-object/from16 v20, v7

    .line 52
    .line 53
    move-object/from16 v22, v8

    .line 54
    .line 55
    move-object/from16 v19, v9

    .line 56
    .line 57
    move-object/from16 v23, v10

    .line 58
    .line 59
    move-object/from16 v24, v11

    .line 60
    .line 61
    move-object/from16 v17, v12

    .line 62
    .line 63
    invoke-direct/range {v16 .. v25}, Lla/M;-><init>(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Lla/d;)V

    .line 64
    .line 65
    .line 66
    move-object/from16 v2, v16

    .line 67
    .line 68
    move-object/from16 v30, v25

    .line 69
    .line 70
    new-instance v3, LH0/h;

    .line 71
    .line 72
    const v6, 0x2820bc3c

    .line 73
    .line 74
    .line 75
    invoke-direct {v3, v6, v2, v13}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 76
    .line 77
    .line 78
    const/4 v2, 0x2

    .line 79
    invoke-static {v1, v15, v3, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 80
    .line 81
    .line 82
    move v3, v2

    .line 83
    move v2, v13

    .line 84
    move-object v9, v14

    .line 85
    move v14, v4

    .line 86
    goto :goto_0

    .line 87
    :cond_0
    move-object/from16 v30, v3

    .line 88
    .line 89
    move-object v6, v9

    .line 90
    move-object/from16 v17, v12

    .line 91
    .line 92
    const/4 v2, 0x2

    .line 93
    iget-boolean v3, v0, Lla/y;->h:Z

    .line 94
    .line 95
    if-eqz v3, :cond_1

    .line 96
    .line 97
    new-instance v3, Lla/N;

    .line 98
    .line 99
    move-object v12, v14

    .line 100
    move-object/from16 v9, v30

    .line 101
    .line 102
    move v14, v4

    .line 103
    move-object/from16 v4, v17

    .line 104
    .line 105
    invoke-direct/range {v3 .. v12}, Lla/N;-><init>(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;Lla/d;Ljava/lang/String;Loi/a;Lmh/w;)V

    .line 106
    .line 107
    .line 108
    move-object v9, v12

    .line 109
    new-instance v4, LH0/h;

    .line 110
    .line 111
    const v6, 0xd1139e5

    .line 112
    .line 113
    .line 114
    invoke-direct {v4, v6, v3, v13}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 115
    .line 116
    .line 117
    invoke-static {v1, v15, v4, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 118
    .line 119
    .line 120
    move v3, v2

    .line 121
    move v2, v13

    .line 122
    goto :goto_0

    .line 123
    :cond_1
    move-object v9, v14

    .line 124
    move v14, v4

    .line 125
    new-instance v3, Lla/O;

    .line 126
    .line 127
    move v4, v13

    .line 128
    iget-boolean v13, v0, Lla/y;->f:Z

    .line 129
    .line 130
    move v2, v4

    .line 131
    move v12, v14

    .line 132
    move-object/from16 v4, v17

    .line 133
    .line 134
    move-object v14, v9

    .line 135
    move-object/from16 v9, v30

    .line 136
    .line 137
    invoke-direct/range {v3 .. v14}, Lla/O;-><init>(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;Lla/d;Ljava/lang/String;Loi/a;ZZLmh/w;)V

    .line 138
    .line 139
    .line 140
    move-object v9, v14

    .line 141
    move v14, v12

    .line 142
    new-instance v4, LH0/h;

    .line 143
    .line 144
    const v6, -0x680d5c09

    .line 145
    .line 146
    .line 147
    invoke-direct {v4, v6, v3, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 148
    .line 149
    .line 150
    const/4 v3, 0x2

    .line 151
    invoke-static {v1, v15, v4, v3}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 152
    .line 153
    .line 154
    :goto_0
    new-instance v4, Lla/I$b;

    .line 155
    .line 156
    invoke-direct {v4, v14}, Lla/I$b;-><init>(Z)V

    .line 157
    .line 158
    .line 159
    new-instance v6, LH0/h;

    .line 160
    .line 161
    const v7, 0x1fdb3618

    .line 162
    .line 163
    .line 164
    invoke-direct {v6, v7, v4, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 165
    .line 166
    .line 167
    const-string v4, "artist-identity-spacer"

    .line 168
    .line 169
    invoke-static {v1, v4, v6, v3}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 170
    .line 171
    .line 172
    iget v15, v0, Lla/y;->M:I

    .line 173
    .line 174
    const/16 v31, 0x0

    .line 175
    .line 176
    if-eqz v14, :cond_2

    .line 177
    .line 178
    mul-int/lit8 v3, v15, 0x3

    .line 179
    .line 180
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    move-object/from16 v32, v3

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_2
    move-object/from16 v32, v31

    .line 188
    .line 189
    :goto_1
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    if-eqz v3, :cond_3

    .line 194
    .line 195
    const-string v4, "canvas"

    .line 196
    .line 197
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 202
    .line 203
    if-eqz v3, :cond_3

    .line 204
    .line 205
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    move-object v11, v3

    .line 210
    goto :goto_2

    .line 211
    :cond_3
    move-object/from16 v11, v31

    .line 212
    .line 213
    :goto_2
    if-eqz v11, :cond_3f

    .line 214
    .line 215
    array-length v12, v11

    .line 216
    const/4 v3, 0x0

    .line 217
    const/4 v4, 0x0

    .line 218
    :goto_3
    if-ge v3, v12, :cond_3f

    .line 219
    .line 220
    aget-object v5, v11, v3

    .line 221
    .line 222
    add-int/lit8 v33, v4, 0x1

    .line 223
    .line 224
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    if-eqz v6, :cond_4

    .line 229
    .line 230
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    if-nez v6, :cond_5

    .line 235
    .line 236
    :cond_4
    const-string v6, ""

    .line 237
    .line 238
    :cond_5
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    const-string v8, "idx-"

    .line 243
    .line 244
    if-nez v7, :cond_7

    .line 245
    .line 246
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 247
    .line 248
    .line 249
    move-result v7

    .line 250
    if-nez v7, :cond_6

    .line 251
    .line 252
    invoke-static {v4, v8}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v7

    .line 256
    goto :goto_4

    .line 257
    :cond_6
    move-object v7, v6

    .line 258
    :cond_7
    :goto_4
    invoke-static {v6}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 259
    .line 260
    .line 261
    move-result v10

    .line 262
    const-string v13, "#"

    .line 263
    .line 264
    if-eqz v10, :cond_8

    .line 265
    .line 266
    invoke-static {v4, v8}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v8

    .line 270
    :goto_5
    move-object/from16 v18, v8

    .line 271
    .line 272
    goto :goto_6

    .line 273
    :cond_8
    new-instance v8, Ljava/lang/StringBuilder;

    .line 274
    .line 275
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v8, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    goto :goto_5

    .line 292
    :goto_6
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 293
    .line 294
    .line 295
    move-result-object v8

    .line 296
    if-eqz v8, :cond_9

    .line 297
    .line 298
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 299
    .line 300
    .line 301
    move-result-object v8

    .line 302
    if-eqz v8, :cond_9

    .line 303
    .line 304
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getStyle()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v8

    .line 308
    goto :goto_7

    .line 309
    :cond_9
    move-object/from16 v8, v31

    .line 310
    .line 311
    :goto_7
    const-string v10, "artist-featured-content-and-tracks"

    .line 312
    .line 313
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v8

    .line 317
    sget-object v16, Lbi/y;->a:Lbi/y;

    .line 318
    .line 319
    sget-object v19, LO0/i$a;->a:LO0/i$a;

    .line 320
    .line 321
    iget v10, v0, Lla/y;->L:F

    .line 322
    .line 323
    move-object/from16 v20, v13

    .line 324
    .line 325
    iget v13, v0, Lla/y;->V:F

    .line 326
    .line 327
    move/from16 v35, v13

    .line 328
    .line 329
    const-string v13, "shelf-spacer-"

    .line 330
    .line 331
    const-string v2, "see-all"

    .line 332
    .line 333
    move/from16 v37, v3

    .line 334
    .line 335
    const-string v3, "contents"

    .line 336
    .line 337
    if-eqz v8, :cond_21

    .line 338
    .line 339
    const/16 v23, 0x0

    .line 340
    .line 341
    invoke-static {v5}, Lla/f0;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 342
    .line 343
    .line 344
    move-result-object v24

    .line 345
    invoke-static {v5}, Lla/f0;->u(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 346
    .line 347
    .line 348
    move-result-object v25

    .line 349
    if-eqz v24, :cond_a

    .line 350
    .line 351
    invoke-virtual/range {v24 .. v24}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    if-eqz v4, :cond_a

    .line 356
    .line 357
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v4

    .line 361
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 362
    .line 363
    move-object/from16 v26, v4

    .line 364
    .line 365
    goto :goto_8

    .line 366
    :cond_a
    move-object/from16 v26, v31

    .line 367
    .line 368
    :goto_8
    if-eqz v25, :cond_b

    .line 369
    .line 370
    invoke-virtual/range {v25 .. v25}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 371
    .line 372
    .line 373
    move-result-object v4

    .line 374
    if-eqz v4, :cond_b

    .line 375
    .line 376
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v3

    .line 380
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 381
    .line 382
    move-object/from16 v18, v3

    .line 383
    .line 384
    goto :goto_9

    .line 385
    :cond_b
    move-object/from16 v18, v31

    .line 386
    .line 387
    :goto_9
    invoke-static/range {v26 .. v26}, Lla/I;->i(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z

    .line 388
    .line 389
    .line 390
    move-result v3

    .line 391
    const/4 v4, -0x1

    .line 392
    if-eqz v3, :cond_c

    .line 393
    .line 394
    const/4 v5, 0x1

    .line 395
    goto :goto_a

    .line 396
    :cond_c
    move v5, v4

    .line 397
    :goto_a
    invoke-static/range {v18 .. v18}, Lla/I;->i(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z

    .line 398
    .line 399
    .line 400
    move-result v3

    .line 401
    if-eqz v3, :cond_d

    .line 402
    .line 403
    const/16 v22, 0x1

    .line 404
    .line 405
    goto :goto_b

    .line 406
    :cond_d
    move/from16 v22, v4

    .line 407
    .line 408
    :goto_b
    if-eqz v26, :cond_e

    .line 409
    .line 410
    invoke-virtual/range {v26 .. v26}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    if-eqz v3, :cond_e

    .line 415
    .line 416
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v3

    .line 420
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 421
    .line 422
    goto :goto_c

    .line 423
    :cond_e
    move-object/from16 v3, v31

    .line 424
    .line 425
    :goto_c
    invoke-static {v3}, LHj/d;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 426
    .line 427
    .line 428
    move-result v3

    .line 429
    if-eqz v14, :cond_14

    .line 430
    .line 431
    if-eqz v24, :cond_f

    .line 432
    .line 433
    invoke-virtual/range {v24 .. v24}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 434
    .line 435
    .line 436
    move-result-object v4

    .line 437
    if-eqz v4, :cond_f

    .line 438
    .line 439
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 440
    .line 441
    .line 442
    move-result-object v4

    .line 443
    if-eqz v4, :cond_f

    .line 444
    .line 445
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v4

    .line 449
    move-object/from16 v20, v4

    .line 450
    .line 451
    goto :goto_d

    .line 452
    :cond_f
    move-object/from16 v20, v31

    .line 453
    .line 454
    :goto_d
    if-eqz v25, :cond_10

    .line 455
    .line 456
    invoke-virtual/range {v25 .. v25}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    if-eqz v4, :cond_10

    .line 461
    .line 462
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 463
    .line 464
    .line 465
    move-result-object v4

    .line 466
    if-eqz v4, :cond_10

    .line 467
    .line 468
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v4

    .line 472
    move-object/from16 v23, v4

    .line 473
    .line 474
    goto :goto_e

    .line 475
    :cond_10
    move-object/from16 v23, v31

    .line 476
    .line 477
    :goto_e
    if-eqz v25, :cond_11

    .line 478
    .line 479
    invoke-virtual/range {v25 .. v25}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 480
    .line 481
    .line 482
    move-result-object v4

    .line 483
    if-eqz v4, :cond_11

    .line 484
    .line 485
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 490
    .line 491
    move-object/from16 v27, v2

    .line 492
    .line 493
    goto :goto_f

    .line 494
    :cond_11
    move-object/from16 v27, v31

    .line 495
    .line 496
    :goto_f
    invoke-static/range {v25 .. v25}, Lla/f0;->B(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v28

    .line 500
    if-eqz v25, :cond_12

    .line 501
    .line 502
    invoke-virtual/range {v25 .. v25}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 503
    .line 504
    .line 505
    move-result-object v2

    .line 506
    if-eqz v2, :cond_12

    .line 507
    .line 508
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 509
    .line 510
    .line 511
    move-result-object v2

    .line 512
    if-eqz v2, :cond_12

    .line 513
    .line 514
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getVariants()Ljava/util/Map;

    .line 515
    .line 516
    .line 517
    move-result-object v2

    .line 518
    goto :goto_10

    .line 519
    :cond_12
    move-object/from16 v2, v31

    .line 520
    .line 521
    :goto_10
    if-nez v2, :cond_13

    .line 522
    .line 523
    move-object/from16 v29, v16

    .line 524
    .line 525
    goto :goto_11

    .line 526
    :cond_13
    move-object/from16 v29, v2

    .line 527
    .line 528
    :goto_11
    new-instance v16, Lla/L;

    .line 529
    .line 530
    move/from16 v19, v5

    .line 531
    .line 532
    move-object/from16 v21, v18

    .line 533
    .line 534
    move-object/from16 v18, v17

    .line 535
    .line 536
    move/from16 v17, v3

    .line 537
    .line 538
    invoke-direct/range {v16 .. v30}, Lla/L;-><init>(ZLN8/d;ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Ljava/util/Map;Lla/d;)V

    .line 539
    .line 540
    .line 541
    move-object/from16 v2, v16

    .line 542
    .line 543
    move-object/from16 v17, v18

    .line 544
    .line 545
    new-instance v3, LH0/h;

    .line 546
    .line 547
    const v4, 0x60dc0a0

    .line 548
    .line 549
    .line 550
    const/4 v5, 0x1

    .line 551
    invoke-direct {v3, v4, v2, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 552
    .line 553
    .line 554
    const-string v2, "featured-content-tablet"

    .line 555
    .line 556
    const/4 v4, 0x2

    .line 557
    invoke-static {v1, v2, v3, v4}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 558
    .line 559
    .line 560
    move-object/from16 v39, v9

    .line 561
    .line 562
    move/from16 v40, v12

    .line 563
    .line 564
    move/from16 v36, v14

    .line 565
    .line 566
    move/from16 v34, v15

    .line 567
    .line 568
    move/from16 v14, v35

    .line 569
    .line 570
    move-object/from16 v35, v11

    .line 571
    .line 572
    move-object v15, v13

    .line 573
    goto/16 :goto_1c

    .line 574
    .line 575
    :cond_14
    if-nez v3, :cond_15

    .line 576
    .line 577
    move-object/from16 v38, v7

    .line 578
    .line 579
    move-object/from16 v39, v9

    .line 580
    .line 581
    move-object/from16 v27, v11

    .line 582
    .line 583
    move/from16 v26, v12

    .line 584
    .line 585
    move-object/from16 v3, v17

    .line 586
    .line 587
    move-object/from16 v21, v18

    .line 588
    .line 589
    move-object/from16 v12, v19

    .line 590
    .line 591
    move/from16 v28, v22

    .line 592
    .line 593
    move v11, v10

    .line 594
    goto/16 :goto_15

    .line 595
    .line 596
    :cond_15
    if-eqz v24, :cond_16

    .line 597
    .line 598
    invoke-virtual/range {v24 .. v24}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 599
    .line 600
    .line 601
    move-result-object v3

    .line 602
    if-eqz v3, :cond_16

    .line 603
    .line 604
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 605
    .line 606
    .line 607
    move-result-object v3

    .line 608
    if-eqz v3, :cond_16

    .line 609
    .line 610
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v3

    .line 614
    move-object v6, v3

    .line 615
    goto :goto_12

    .line 616
    :cond_16
    move-object/from16 v6, v31

    .line 617
    .line 618
    :goto_12
    new-instance v8, LRb/A;

    .line 619
    .line 620
    if-eqz v24, :cond_17

    .line 621
    .line 622
    invoke-virtual/range {v24 .. v24}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 623
    .line 624
    .line 625
    move-result-object v3

    .line 626
    if-eqz v3, :cond_17

    .line 627
    .line 628
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 629
    .line 630
    .line 631
    move-result-object v3

    .line 632
    goto :goto_13

    .line 633
    :cond_17
    move-object/from16 v3, v31

    .line 634
    .line 635
    :goto_13
    if-eqz v24, :cond_18

    .line 636
    .line 637
    invoke-virtual/range {v24 .. v24}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 638
    .line 639
    .line 640
    move-result-object v4

    .line 641
    if-eqz v4, :cond_18

    .line 642
    .line 643
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 644
    .line 645
    .line 646
    move-result-object v4

    .line 647
    if-eqz v4, :cond_18

    .line 648
    .line 649
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getVariants()Ljava/util/Map;

    .line 650
    .line 651
    .line 652
    move-result-object v4

    .line 653
    goto :goto_14

    .line 654
    :cond_18
    move-object/from16 v4, v31

    .line 655
    .line 656
    :goto_14
    if-nez v4, :cond_19

    .line 657
    .line 658
    move-object/from16 v4, v16

    .line 659
    .line 660
    :cond_19
    invoke-direct {v8, v3, v4}, LRb/A;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 661
    .line 662
    .line 663
    new-instance v3, Lla/T;

    .line 664
    .line 665
    move-object/from16 v38, v7

    .line 666
    .line 667
    move-object/from16 v27, v11

    .line 668
    .line 669
    move-object/from16 v4, v17

    .line 670
    .line 671
    move-object/from16 v21, v18

    .line 672
    .line 673
    move/from16 v28, v22

    .line 674
    .line 675
    move-object/from16 v7, v26

    .line 676
    .line 677
    move v11, v10

    .line 678
    move/from16 v26, v12

    .line 679
    .line 680
    move-object/from16 v12, v19

    .line 681
    .line 682
    move-object/from16 v10, v30

    .line 683
    .line 684
    invoke-direct/range {v3 .. v10}, Lla/T;-><init>(LN8/d;ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Lmh/w;Lla/d;)V

    .line 685
    .line 686
    .line 687
    move-object/from16 v30, v4

    .line 688
    .line 689
    move-object v4, v3

    .line 690
    move-object/from16 v3, v30

    .line 691
    .line 692
    move-object/from16 v39, v9

    .line 693
    .line 694
    move-object/from16 v30, v10

    .line 695
    .line 696
    new-instance v5, LH0/h;

    .line 697
    .line 698
    const v6, 0xb97d782

    .line 699
    .line 700
    .line 701
    const/4 v7, 0x1

    .line 702
    invoke-direct {v5, v6, v4, v7}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 703
    .line 704
    .line 705
    const-string v4, "spotlight-shelf"

    .line 706
    .line 707
    const/4 v6, 0x2

    .line 708
    invoke-static {v1, v4, v5, v6}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 709
    .line 710
    .line 711
    :goto_15
    invoke-static/range {v21 .. v21}, Lla/I;->k(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;

    .line 712
    .line 713
    .line 714
    move-result-object v4

    .line 715
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 716
    .line 717
    .line 718
    move-result v5

    .line 719
    if-eqz v5, :cond_1a

    .line 720
    .line 721
    move-object/from16 v17, v3

    .line 722
    .line 723
    move/from16 v36, v14

    .line 724
    .line 725
    move/from16 v34, v15

    .line 726
    .line 727
    move/from16 v40, v26

    .line 728
    .line 729
    move/from16 v14, v35

    .line 730
    .line 731
    move-object/from16 v7, v38

    .line 732
    .line 733
    move-object v15, v13

    .line 734
    move-object/from16 v35, v27

    .line 735
    .line 736
    goto/16 :goto_1c

    .line 737
    .line 738
    :cond_1a
    if-eqz v25, :cond_1b

    .line 739
    .line 740
    invoke-virtual/range {v25 .. v25}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 741
    .line 742
    .line 743
    move-result-object v5

    .line 744
    if-eqz v5, :cond_1b

    .line 745
    .line 746
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 747
    .line 748
    .line 749
    move-result-object v5

    .line 750
    if-eqz v5, :cond_1b

    .line 751
    .line 752
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 753
    .line 754
    .line 755
    move-result-object v5

    .line 756
    move-object/from16 v20, v5

    .line 757
    .line 758
    goto :goto_16

    .line 759
    :cond_1b
    move-object/from16 v20, v31

    .line 760
    .line 761
    :goto_16
    if-eqz v25, :cond_1c

    .line 762
    .line 763
    invoke-virtual/range {v25 .. v25}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 764
    .line 765
    .line 766
    move-result-object v5

    .line 767
    if-eqz v5, :cond_1c

    .line 768
    .line 769
    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 770
    .line 771
    .line 772
    move-result-object v2

    .line 773
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 774
    .line 775
    move-object/from16 v19, v2

    .line 776
    .line 777
    goto :goto_17

    .line 778
    :cond_1c
    move-object/from16 v19, v31

    .line 779
    .line 780
    :goto_17
    invoke-static/range {v28 .. v28}, Lla/I;->n(I)Ljava/lang/String;

    .line 781
    .line 782
    .line 783
    move-result-object v6

    .line 784
    invoke-static/range {v25 .. v25}, Lla/f0;->B(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 785
    .line 786
    .line 787
    move-result-object v2

    .line 788
    if-eqz v25, :cond_1d

    .line 789
    .line 790
    invoke-virtual/range {v25 .. v25}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 791
    .line 792
    .line 793
    move-result-object v5

    .line 794
    if-eqz v5, :cond_1d

    .line 795
    .line 796
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 797
    .line 798
    .line 799
    move-result-object v5

    .line 800
    if-eqz v5, :cond_1d

    .line 801
    .line 802
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getVariants()Ljava/util/Map;

    .line 803
    .line 804
    .line 805
    move-result-object v5

    .line 806
    goto :goto_18

    .line 807
    :cond_1d
    move-object/from16 v5, v31

    .line 808
    .line 809
    :goto_18
    if-nez v5, :cond_1e

    .line 810
    .line 811
    move-object/from16 v22, v16

    .line 812
    .line 813
    goto :goto_19

    .line 814
    :cond_1e
    move-object/from16 v22, v5

    .line 815
    .line 816
    :goto_19
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 817
    .line 818
    .line 819
    move-result v5

    .line 820
    const/4 v7, 0x5

    .line 821
    move-object/from16 v8, v21

    .line 822
    .line 823
    invoke-static {v8, v2, v7, v5}, Lla/I;->l(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;II)Z

    .line 824
    .line 825
    .line 826
    move-result v5

    .line 827
    if-eqz v5, :cond_1f

    .line 828
    .line 829
    new-instance v16, Lla/p;

    .line 830
    .line 831
    move-object/from16 v21, v2

    .line 832
    .line 833
    move-object/from16 v18, v8

    .line 834
    .line 835
    move-object/from16 v17, v30

    .line 836
    .line 837
    invoke-direct/range {v16 .. v22}, Lla/p;-><init>(Lla/d;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 838
    .line 839
    .line 840
    move-object/from16 v2, v17

    .line 841
    .line 842
    move-object/from16 v10, v16

    .line 843
    .line 844
    :goto_1a
    move-object/from16 v5, v20

    .line 845
    .line 846
    goto :goto_1b

    .line 847
    :cond_1f
    move-object/from16 v2, v30

    .line 848
    .line 849
    move-object/from16 v10, v31

    .line 850
    .line 851
    goto :goto_1a

    .line 852
    :goto_1b
    new-instance v9, Lla/Z;

    .line 853
    .line 854
    move/from16 v7, v28

    .line 855
    .line 856
    invoke-direct {v9, v7, v3, v6, v5}, Lla/Z;-><init>(ILN8/d;Ljava/lang/String;Ljava/lang/String;)V

    .line 857
    .line 858
    .line 859
    move-object/from16 v17, v3

    .line 860
    .line 861
    new-instance v3, LH0/h;

    .line 862
    .line 863
    move-object/from16 v18, v6

    .line 864
    .line 865
    const v6, -0x2ae1a9ec

    .line 866
    .line 867
    .line 868
    move-object/from16 v25, v10

    .line 869
    .line 870
    const/4 v10, 0x1

    .line 871
    invoke-direct {v3, v6, v9, v10}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 872
    .line 873
    .line 874
    const-string v6, "top-songs-impression"

    .line 875
    .line 876
    const/4 v9, 0x2

    .line 877
    invoke-static {v1, v6, v3, v9}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 878
    .line 879
    .line 880
    move/from16 v3, v23

    .line 881
    .line 882
    invoke-static {v12, v11, v3, v9}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 883
    .line 884
    .line 885
    move-result-object v3

    .line 886
    int-to-float v6, v9

    .line 887
    div-float v22, v11, v6

    .line 888
    .line 889
    const/16 v20, 0x0

    .line 890
    .line 891
    const/16 v24, 0xb

    .line 892
    .line 893
    const/16 v21, 0x0

    .line 894
    .line 895
    const/16 v23, 0x0

    .line 896
    .line 897
    move-object/from16 v19, v12

    .line 898
    .line 899
    invoke-static/range {v19 .. v24}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 900
    .line 901
    .line 902
    move-result-object v6

    .line 903
    move-object v11, v4

    .line 904
    check-cast v11, Ljava/lang/Iterable;

    .line 905
    .line 906
    const/4 v12, 0x5

    .line 907
    invoke-static {v11, v12}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 908
    .line 909
    .line 910
    move-result-object v11

    .line 911
    move-object v12, v11

    .line 912
    new-instance v11, Lla/q;

    .line 913
    .line 914
    invoke-direct {v11, v2, v5, v4, v7}, Lla/q;-><init>(Lla/d;Ljava/lang/String;Ljava/util/List;I)V

    .line 915
    .line 916
    .line 917
    move-object/from16 v20, v5

    .line 918
    .line 919
    move-object v5, v12

    .line 920
    new-instance v12, Lla/r;

    .line 921
    .line 922
    invoke-direct {v12, v2, v7, v8}, Lla/r;-><init>(Lla/d;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 923
    .line 924
    .line 925
    const/4 v7, 0x0

    .line 926
    move-object v4, v13

    .line 927
    const/16 v13, 0x1c8

    .line 928
    .line 929
    const/4 v8, 0x0

    .line 930
    move/from16 v16, v9

    .line 931
    .line 932
    const/4 v9, 0x0

    .line 933
    move-object/from16 v30, v2

    .line 934
    .line 935
    move-object v2, v3

    .line 936
    move-object v3, v6

    .line 937
    move/from16 v36, v14

    .line 938
    .line 939
    move/from16 v34, v15

    .line 940
    .line 941
    move-object/from16 v6, v18

    .line 942
    .line 943
    move-object/from16 v10, v25

    .line 944
    .line 945
    move/from16 v40, v26

    .line 946
    .line 947
    move/from16 v14, v35

    .line 948
    .line 949
    move-object v15, v4

    .line 950
    move-object/from16 v4, v20

    .line 951
    .line 952
    move-object/from16 v35, v27

    .line 953
    .line 954
    invoke-static/range {v1 .. v13}, LSb/R3;->a(LU/E;LO0/i;LO0/i;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LRb/A;IFLoi/a;Loi/q;Loi/p;I)V

    .line 955
    .line 956
    .line 957
    move-object/from16 v7, v38

    .line 958
    .line 959
    :goto_1c
    invoke-static {v15, v7}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 960
    .line 961
    .line 962
    move-result-object v2

    .line 963
    new-instance v3, Lla/P;

    .line 964
    .line 965
    invoke-direct {v3, v14}, Lla/P;-><init>(F)V

    .line 966
    .line 967
    .line 968
    new-instance v4, LH0/h;

    .line 969
    .line 970
    const v5, 0x4f2be6e4

    .line 971
    .line 972
    .line 973
    const/4 v7, 0x1

    .line 974
    invoke-direct {v4, v5, v3, v7}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 975
    .line 976
    .line 977
    const/4 v8, 0x2

    .line 978
    invoke-static {v1, v2, v4, v8}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 979
    .line 980
    .line 981
    :cond_20
    :goto_1d
    move v2, v8

    .line 982
    const/4 v7, 0x1

    .line 983
    const/16 v41, 0x0

    .line 984
    .line 985
    goto/16 :goto_37

    .line 986
    .line 987
    :cond_21
    move-object/from16 v39, v9

    .line 988
    .line 989
    move/from16 v40, v12

    .line 990
    .line 991
    move/from16 v36, v14

    .line 992
    .line 993
    move/from16 v34, v15

    .line 994
    .line 995
    move-object/from16 v12, v19

    .line 996
    .line 997
    move/from16 v14, v35

    .line 998
    .line 999
    const/4 v8, 0x2

    .line 1000
    move-object/from16 v35, v11

    .line 1001
    .line 1002
    move-object v15, v13

    .line 1003
    move v11, v10

    .line 1004
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v9

    .line 1008
    if-eqz v9, :cond_25

    .line 1009
    .line 1010
    invoke-interface {v9, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v3

    .line 1014
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1015
    .line 1016
    if-nez v3, :cond_22

    .line 1017
    .line 1018
    goto :goto_20

    .line 1019
    :cond_22
    new-instance v9, Lai/u;

    .line 1020
    .line 1021
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v10

    .line 1025
    if-eqz v10, :cond_23

    .line 1026
    .line 1027
    invoke-interface {v10, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v2

    .line 1031
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1032
    .line 1033
    goto :goto_1e

    .line 1034
    :cond_23
    move-object/from16 v2, v31

    .line 1035
    .line 1036
    :goto_1e
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v10

    .line 1040
    if-eqz v10, :cond_24

    .line 1041
    .line 1042
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v10

    .line 1046
    if-eqz v10, :cond_24

    .line 1047
    .line 1048
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v10

    .line 1052
    goto :goto_1f

    .line 1053
    :cond_24
    move-object/from16 v10, v31

    .line 1054
    .line 1055
    :goto_1f
    invoke-direct {v9, v3, v2, v10}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1056
    .line 1057
    .line 1058
    goto :goto_21

    .line 1059
    :cond_25
    :goto_20
    move-object/from16 v9, v31

    .line 1060
    .line 1061
    :goto_21
    if-nez v9, :cond_26

    .line 1062
    .line 1063
    goto :goto_1d

    .line 1064
    :cond_26
    iget-object v2, v9, Lai/u;->a:Ljava/lang/Object;

    .line 1065
    .line 1066
    move-object/from16 v19, v2

    .line 1067
    .line 1068
    check-cast v19, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1069
    .line 1070
    iget-object v2, v9, Lai/u;->b:Ljava/lang/Object;

    .line 1071
    .line 1072
    move-object/from16 v23, v2

    .line 1073
    .line 1074
    check-cast v23, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1075
    .line 1076
    iget-object v2, v9, Lai/u;->c:Ljava/lang/Object;

    .line 1077
    .line 1078
    move-object/from16 v21, v2

    .line 1079
    .line 1080
    check-cast v21, Ljava/lang/String;

    .line 1081
    .line 1082
    invoke-static/range {v19 .. v19}, Lla/I;->i(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z

    .line 1083
    .line 1084
    .line 1085
    move-result v2

    .line 1086
    if-eqz v2, :cond_20

    .line 1087
    .line 1088
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v2

    .line 1092
    if-eqz v2, :cond_27

    .line 1093
    .line 1094
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v2

    .line 1098
    if-eqz v2, :cond_27

    .line 1099
    .line 1100
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getLayoutDirection()Ljava/lang/String;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v2

    .line 1104
    goto :goto_22

    .line 1105
    :cond_27
    move-object/from16 v2, v31

    .line 1106
    .line 1107
    :goto_22
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v3

    .line 1111
    if-eqz v3, :cond_28

    .line 1112
    .line 1113
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v3

    .line 1117
    if-eqz v3, :cond_28

    .line 1118
    .line 1119
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getStyle()Ljava/lang/String;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v3

    .line 1123
    goto :goto_23

    .line 1124
    :cond_28
    move-object/from16 v3, v31

    .line 1125
    .line 1126
    :goto_23
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 1127
    .line 1128
    .line 1129
    move-result v9

    .line 1130
    const-string v10, "ESSENTIALS"

    .line 1131
    .line 1132
    sparse-switch v9, :sswitch_data_0

    .line 1133
    .line 1134
    .line 1135
    goto/16 :goto_25

    .line 1136
    .line 1137
    :sswitch_0
    const-string v9, "singles"

    .line 1138
    .line 1139
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1140
    .line 1141
    .line 1142
    move-result v9

    .line 1143
    if-nez v9, :cond_2a

    .line 1144
    .line 1145
    goto/16 :goto_25

    .line 1146
    .line 1147
    :sswitch_1
    const-string v9, "ALBUMS"

    .line 1148
    .line 1149
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1150
    .line 1151
    .line 1152
    move-result v9

    .line 1153
    if-nez v9, :cond_2a

    .line 1154
    .line 1155
    goto/16 :goto_25

    .line 1156
    .line 1157
    :sswitch_2
    const-string v9, "ARTIST_PLAYLISTS"

    .line 1158
    .line 1159
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1160
    .line 1161
    .line 1162
    move-result v9

    .line 1163
    if-nez v9, :cond_2a

    .line 1164
    .line 1165
    goto/16 :goto_25

    .line 1166
    .line 1167
    :sswitch_3
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1168
    .line 1169
    .line 1170
    move-result v9

    .line 1171
    if-nez v9, :cond_29

    .line 1172
    .line 1173
    goto/16 :goto_25

    .line 1174
    .line 1175
    :cond_29
    move-object/from16 v27, v31

    .line 1176
    .line 1177
    goto/16 :goto_26

    .line 1178
    .line 1179
    :sswitch_4
    const-string v9, "full-albums"

    .line 1180
    .line 1181
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1182
    .line 1183
    .line 1184
    move-result v9

    .line 1185
    if-nez v9, :cond_2a

    .line 1186
    .line 1187
    goto/16 :goto_25

    .line 1188
    .line 1189
    :sswitch_5
    const-string v9, "appears-on-albums"

    .line 1190
    .line 1191
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1192
    .line 1193
    .line 1194
    move-result v9

    .line 1195
    if-nez v9, :cond_2a

    .line 1196
    .line 1197
    goto :goto_25

    .line 1198
    :sswitch_6
    const-string v9, "compilation-albums"

    .line 1199
    .line 1200
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1201
    .line 1202
    .line 1203
    move-result v9

    .line 1204
    if-nez v9, :cond_2a

    .line 1205
    .line 1206
    goto :goto_25

    .line 1207
    :sswitch_7
    const-string v9, "top-music-videos"

    .line 1208
    .line 1209
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1210
    .line 1211
    .line 1212
    move-result v9

    .line 1213
    if-nez v9, :cond_2c

    .line 1214
    .line 1215
    goto :goto_25

    .line 1216
    :sswitch_8
    const-string v9, "MORE_TO_SEE"

    .line 1217
    .line 1218
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1219
    .line 1220
    .line 1221
    move-result v9

    .line 1222
    if-nez v9, :cond_2a

    .line 1223
    .line 1224
    goto :goto_25

    .line 1225
    :sswitch_9
    const-string v9, "LIVE_ALBUMS"

    .line 1226
    .line 1227
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1228
    .line 1229
    .line 1230
    move-result v9

    .line 1231
    if-nez v9, :cond_2a

    .line 1232
    .line 1233
    goto :goto_25

    .line 1234
    :cond_2a
    sget-object v2, LW8/c;->b:LW8/c;

    .line 1235
    .line 1236
    :goto_24
    move-object/from16 v27, v2

    .line 1237
    .line 1238
    goto :goto_26

    .line 1239
    :sswitch_a
    const-string v9, "SIMILAR_ARTISTS"

    .line 1240
    .line 1241
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1242
    .line 1243
    .line 1244
    move-result v9

    .line 1245
    if-nez v9, :cond_2b

    .line 1246
    .line 1247
    goto :goto_25

    .line 1248
    :cond_2b
    sget-object v2, LW8/c;->c:LW8/c;

    .line 1249
    .line 1250
    goto :goto_24

    .line 1251
    :sswitch_b
    const-string v9, "nearby-upcoming-concerts"

    .line 1252
    .line 1253
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1254
    .line 1255
    .line 1256
    move-result v9

    .line 1257
    if-nez v9, :cond_29

    .line 1258
    .line 1259
    goto :goto_25

    .line 1260
    :sswitch_c
    const-string v9, "RADIO_SHOWS"

    .line 1261
    .line 1262
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1263
    .line 1264
    .line 1265
    move-result v9

    .line 1266
    if-nez v9, :cond_2c

    .line 1267
    .line 1268
    goto :goto_25

    .line 1269
    :sswitch_d
    const-string v9, "MUSIC_VIDEOS"

    .line 1270
    .line 1271
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1272
    .line 1273
    .line 1274
    move-result v9

    .line 1275
    if-nez v9, :cond_2c

    .line 1276
    .line 1277
    goto :goto_25

    .line 1278
    :cond_2c
    sget-object v2, LW8/c;->a:LW8/c;

    .line 1279
    .line 1280
    goto :goto_24

    .line 1281
    :sswitch_e
    const-string v9, "ALL_UPCOMING_CONCERTS"

    .line 1282
    .line 1283
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1284
    .line 1285
    .line 1286
    move-result v9

    .line 1287
    if-nez v9, :cond_29

    .line 1288
    .line 1289
    :goto_25
    const-string v9, "horizontal"

    .line 1290
    .line 1291
    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1292
    .line 1293
    .line 1294
    move-result v2

    .line 1295
    if-eqz v2, :cond_2d

    .line 1296
    .line 1297
    const-string v2, "square-lockup"

    .line 1298
    .line 1299
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1300
    .line 1301
    .line 1302
    move-result v2

    .line 1303
    if-eqz v2, :cond_2d

    .line 1304
    .line 1305
    sget-object v2, LW8/c;->b:LW8/c;

    .line 1306
    .line 1307
    goto :goto_24

    .line 1308
    :cond_2d
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1309
    .line 1310
    .line 1311
    move-result v2

    .line 1312
    if-nez v2, :cond_29

    .line 1313
    .line 1314
    sget-object v2, LW8/c;->b:LW8/c;

    .line 1315
    .line 1316
    goto :goto_24

    .line 1317
    :goto_26
    invoke-static/range {v27 .. v27}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1318
    .line 1319
    .line 1320
    iget v2, v0, Lla/y;->Q:I

    .line 1321
    .line 1322
    iget v3, v0, Lla/y;->T:I

    .line 1323
    .line 1324
    if-eqz v27, :cond_31

    .line 1325
    .line 1326
    move/from16 v9, v34

    .line 1327
    .line 1328
    invoke-static {v9, v2, v6, v3}, Lla/I;->j(IILjava/lang/String;I)I

    .line 1329
    .line 1330
    .line 1331
    move-result v28

    .line 1332
    invoke-static {v5}, Lla/f0;->B(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 1333
    .line 1334
    .line 1335
    move-result-object v24

    .line 1336
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1337
    .line 1338
    .line 1339
    move-result-object v2

    .line 1340
    if-eqz v2, :cond_2e

    .line 1341
    .line 1342
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v2

    .line 1346
    if-eqz v2, :cond_2e

    .line 1347
    .line 1348
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getVariants()Ljava/util/Map;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v2

    .line 1352
    goto :goto_27

    .line 1353
    :cond_2e
    move-object/from16 v2, v31

    .line 1354
    .line 1355
    :goto_27
    if-nez v2, :cond_2f

    .line 1356
    .line 1357
    move-object/from16 v25, v16

    .line 1358
    .line 1359
    goto :goto_28

    .line 1360
    :cond_2f
    move-object/from16 v25, v2

    .line 1361
    .line 1362
    :goto_28
    invoke-static/range {v19 .. v19}, Lla/I;->k(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;

    .line 1363
    .line 1364
    .line 1365
    move-result-object v26

    .line 1366
    move-object/from16 v2, v26

    .line 1367
    .line 1368
    check-cast v2, Ljava/util/Collection;

    .line 1369
    .line 1370
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 1371
    .line 1372
    .line 1373
    move-result v2

    .line 1374
    if-nez v2, :cond_30

    .line 1375
    .line 1376
    const-string v2, "swiping-shelf-"

    .line 1377
    .line 1378
    invoke-static {v2, v7}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v2

    .line 1382
    new-instance v16, Lla/Y;

    .line 1383
    .line 1384
    move-object/from16 v29, v26

    .line 1385
    .line 1386
    move-object/from16 v22, v19

    .line 1387
    .line 1388
    move-object/from16 v20, v21

    .line 1389
    .line 1390
    move/from16 v19, v4

    .line 1391
    .line 1392
    move-object/from16 v21, v6

    .line 1393
    .line 1394
    invoke-direct/range {v16 .. v30}, Lla/Y;-><init>(LN8/d;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;LW8/c;ILjava/util/List;Lla/d;)V

    .line 1395
    .line 1396
    .line 1397
    move-object/from16 v3, v16

    .line 1398
    .line 1399
    move-object/from16 v4, v17

    .line 1400
    .line 1401
    new-instance v5, LH0/h;

    .line 1402
    .line 1403
    const v6, 0x2fc2ed0b

    .line 1404
    .line 1405
    .line 1406
    const/4 v10, 0x1

    .line 1407
    invoke-direct {v5, v6, v3, v10}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 1408
    .line 1409
    .line 1410
    invoke-static {v1, v2, v5, v8}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 1411
    .line 1412
    .line 1413
    goto :goto_29

    .line 1414
    :cond_30
    move-object/from16 v4, v17

    .line 1415
    .line 1416
    :goto_29
    move-object/from16 v17, v4

    .line 1417
    .line 1418
    move-object v0, v7

    .line 1419
    move/from16 v34, v9

    .line 1420
    .line 1421
    :goto_2a
    const/16 v41, 0x0

    .line 1422
    .line 1423
    goto/16 :goto_36

    .line 1424
    .line 1425
    :cond_31
    move v13, v4

    .line 1426
    move-object v8, v6

    .line 1427
    move-object/from16 v4, v17

    .line 1428
    .line 1429
    move-object/from16 v6, v18

    .line 1430
    .line 1431
    move-object/from16 v22, v19

    .line 1432
    .line 1433
    move/from16 v9, v34

    .line 1434
    .line 1435
    move-object/from16 v17, v5

    .line 1436
    .line 1437
    move-object/from16 v5, v21

    .line 1438
    .line 1439
    invoke-static {v9, v2, v8, v3}, Lla/I;->j(IILjava/lang/String;I)I

    .line 1440
    .line 1441
    .line 1442
    move-result v2

    .line 1443
    invoke-virtual {v8, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1444
    .line 1445
    .line 1446
    move-result v3

    .line 1447
    if-eqz v3, :cond_32

    .line 1448
    .line 1449
    move-object/from16 v38, v7

    .line 1450
    .line 1451
    move v7, v14

    .line 1452
    const/4 v3, 0x0

    .line 1453
    goto :goto_2b

    .line 1454
    :cond_32
    move-object/from16 v38, v7

    .line 1455
    .line 1456
    const/4 v3, 0x0

    .line 1457
    int-to-float v7, v3

    .line 1458
    :goto_2b
    invoke-virtual {v8, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1459
    .line 1460
    .line 1461
    move-result v10

    .line 1462
    if-eqz v10, :cond_33

    .line 1463
    .line 1464
    iget-object v10, v0, Lla/y;->U:Ljava/lang/Integer;

    .line 1465
    .line 1466
    goto :goto_2c

    .line 1467
    :cond_33
    const-string v10, "MORE_TO_HEAR"

    .line 1468
    .line 1469
    invoke-virtual {v8, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1470
    .line 1471
    .line 1472
    move-result v10

    .line 1473
    if-eqz v10, :cond_34

    .line 1474
    .line 1475
    move-object/from16 v10, v32

    .line 1476
    .line 1477
    goto :goto_2c

    .line 1478
    :cond_34
    move-object/from16 v10, v31

    .line 1479
    .line 1480
    :goto_2c
    invoke-static/range {v17 .. v17}, Lla/f0;->B(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v3

    .line 1484
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v17

    .line 1488
    if-eqz v17, :cond_35

    .line 1489
    .line 1490
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v17

    .line 1494
    if-eqz v17, :cond_35

    .line 1495
    .line 1496
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getVariants()Ljava/util/Map;

    .line 1497
    .line 1498
    .line 1499
    move-result-object v17

    .line 1500
    goto :goto_2d

    .line 1501
    :cond_35
    move-object/from16 v17, v31

    .line 1502
    .line 1503
    :goto_2d
    if-nez v17, :cond_36

    .line 1504
    .line 1505
    goto :goto_2e

    .line 1506
    :cond_36
    move-object/from16 v16, v17

    .line 1507
    .line 1508
    :goto_2e
    invoke-static/range {v22 .. v22}, Lla/I;->k(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v17

    .line 1512
    if-eqz v10, :cond_37

    .line 1513
    .line 1514
    move-object/from16 v0, v17

    .line 1515
    .line 1516
    check-cast v0, Ljava/lang/Iterable;

    .line 1517
    .line 1518
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 1519
    .line 1520
    .line 1521
    move-result v10

    .line 1522
    invoke-static {v0, v10}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 1523
    .line 1524
    .line 1525
    move-result-object v0

    .line 1526
    goto :goto_2f

    .line 1527
    :cond_37
    move-object/from16 v0, v17

    .line 1528
    .line 1529
    :goto_2f
    move-object v10, v0

    .line 1530
    check-cast v10, Ljava/util/Collection;

    .line 1531
    .line 1532
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 1533
    .line 1534
    .line 1535
    move-result v10

    .line 1536
    if-nez v10, :cond_3e

    .line 1537
    .line 1538
    new-instance v10, Ljava/lang/StringBuilder;

    .line 1539
    .line 1540
    move-object/from16 v25, v0

    .line 1541
    .line 1542
    const-string v0, "shelf-impression-"

    .line 1543
    .line 1544
    invoke-direct {v10, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1545
    .line 1546
    .line 1547
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1548
    .line 1549
    .line 1550
    move-object/from16 v0, v20

    .line 1551
    .line 1552
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1553
    .line 1554
    .line 1555
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1556
    .line 1557
    .line 1558
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1559
    .line 1560
    .line 1561
    move-result-object v0

    .line 1562
    new-instance v10, Lla/U;

    .line 1563
    .line 1564
    invoke-direct {v10, v13, v4, v6, v5}, Lla/U;-><init>(ILN8/d;Ljava/lang/String;Ljava/lang/String;)V

    .line 1565
    .line 1566
    .line 1567
    move-object/from16 v26, v4

    .line 1568
    .line 1569
    new-instance v4, LH0/h;

    .line 1570
    .line 1571
    move-object/from16 v20, v5

    .line 1572
    .line 1573
    const v5, 0x48840a81

    .line 1574
    .line 1575
    .line 1576
    move-object/from16 v27, v6

    .line 1577
    .line 1578
    const/4 v6, 0x1

    .line 1579
    invoke-direct {v4, v5, v10, v6}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 1580
    .line 1581
    .line 1582
    const/4 v5, 0x2

    .line 1583
    invoke-static {v1, v0, v4, v5}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 1584
    .line 1585
    .line 1586
    invoke-interface/range {v25 .. v25}, Ljava/util/List;->size()I

    .line 1587
    .line 1588
    .line 1589
    move-result v0

    .line 1590
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    .line 1591
    .line 1592
    .line 1593
    move-result v4

    .line 1594
    move-object/from16 v5, v22

    .line 1595
    .line 1596
    invoke-static {v5, v3, v0, v4}, Lla/I;->l(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;II)Z

    .line 1597
    .line 1598
    .line 1599
    move-result v0

    .line 1600
    if-eqz v0, :cond_38

    .line 1601
    .line 1602
    move-object/from16 v4, v20

    .line 1603
    .line 1604
    move-object/from16 v20, v23

    .line 1605
    .line 1606
    move-object/from16 v23, v16

    .line 1607
    .line 1608
    new-instance v16, Lla/n;

    .line 1609
    .line 1610
    move-object/from16 v22, v3

    .line 1611
    .line 1612
    move-object/from16 v21, v4

    .line 1613
    .line 1614
    move-object/from16 v19, v5

    .line 1615
    .line 1616
    move-object/from16 v18, v8

    .line 1617
    .line 1618
    move-object/from16 v17, v30

    .line 1619
    .line 1620
    invoke-direct/range {v16 .. v23}, Lla/n;-><init>(Lla/d;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 1621
    .line 1622
    .line 1623
    move-object/from16 v0, v17

    .line 1624
    .line 1625
    move-object/from16 v3, v23

    .line 1626
    .line 1627
    move-object/from16 v10, v16

    .line 1628
    .line 1629
    goto :goto_30

    .line 1630
    :cond_38
    move-object/from16 v3, v16

    .line 1631
    .line 1632
    move-object/from16 v4, v20

    .line 1633
    .line 1634
    move-object/from16 v0, v30

    .line 1635
    .line 1636
    move-object/from16 v10, v31

    .line 1637
    .line 1638
    :goto_30
    if-le v2, v6, :cond_39

    .line 1639
    .line 1640
    const/4 v6, 0x1

    .line 1641
    :goto_31
    move-object/from16 v16, v1

    .line 1642
    .line 1643
    move/from16 v17, v2

    .line 1644
    .line 1645
    const/4 v1, 0x2

    .line 1646
    const/4 v2, 0x0

    .line 1647
    goto :goto_32

    .line 1648
    :cond_39
    const/4 v6, 0x0

    .line 1649
    goto :goto_31

    .line 1650
    :goto_32
    invoke-static {v12, v11, v2, v1}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 1651
    .line 1652
    .line 1653
    move-result-object v2

    .line 1654
    if-nez v6, :cond_3a

    .line 1655
    .line 1656
    sget-object v1, Lla/I;->d:Ljava/util/Set;

    .line 1657
    .line 1658
    invoke-interface {v1, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1659
    .line 1660
    .line 1661
    move-result v1

    .line 1662
    if-eqz v1, :cond_3b

    .line 1663
    .line 1664
    :cond_3a
    move-object/from16 v18, v2

    .line 1665
    .line 1666
    const/4 v1, 0x0

    .line 1667
    goto :goto_33

    .line 1668
    :cond_3b
    move-object/from16 v18, v2

    .line 1669
    .line 1670
    const/4 v1, 0x0

    .line 1671
    int-to-float v2, v1

    .line 1672
    move/from16 v20, v2

    .line 1673
    .line 1674
    goto :goto_34

    .line 1675
    :goto_33
    move/from16 v20, v11

    .line 1676
    .line 1677
    :goto_34
    if-eqz v6, :cond_3c

    .line 1678
    .line 1679
    move/from16 v22, v11

    .line 1680
    .line 1681
    const/4 v2, 0x2

    .line 1682
    goto :goto_35

    .line 1683
    :cond_3c
    const/4 v2, 0x2

    .line 1684
    int-to-float v6, v2

    .line 1685
    div-float v6, v11, v6

    .line 1686
    .line 1687
    move/from16 v22, v6

    .line 1688
    .line 1689
    :goto_35
    const/16 v21, 0x0

    .line 1690
    .line 1691
    const/16 v23, 0x0

    .line 1692
    .line 1693
    const/16 v24, 0xa

    .line 1694
    .line 1695
    move-object/from16 v19, v12

    .line 1696
    .line 1697
    invoke-static/range {v19 .. v24}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 1698
    .line 1699
    .line 1700
    move-result-object v6

    .line 1701
    if-nez v27, :cond_3d

    .line 1702
    .line 1703
    move-object/from16 v27, v8

    .line 1704
    .line 1705
    :cond_3d
    move/from16 v34, v9

    .line 1706
    .line 1707
    move v9, v7

    .line 1708
    new-instance v7, LRb/A;

    .line 1709
    .line 1710
    invoke-direct {v7, v8, v3}, LRb/A;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 1711
    .line 1712
    .line 1713
    new-instance v11, Lla/o;

    .line 1714
    .line 1715
    invoke-direct {v11, v0, v8, v4, v13}, Lla/o;-><init>(Lla/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 1716
    .line 1717
    .line 1718
    new-instance v12, Lcb/H;

    .line 1719
    .line 1720
    invoke-direct {v12, v0, v13, v5}, Lcb/H;-><init>(Lla/d;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 1721
    .line 1722
    .line 1723
    const/16 v13, 0x8

    .line 1724
    .line 1725
    move-object/from16 v30, v0

    .line 1726
    .line 1727
    move/from16 v41, v1

    .line 1728
    .line 1729
    move-object v3, v6

    .line 1730
    move-object/from16 v1, v16

    .line 1731
    .line 1732
    move/from16 v8, v17

    .line 1733
    .line 1734
    move-object/from16 v2, v18

    .line 1735
    .line 1736
    move-object/from16 v5, v25

    .line 1737
    .line 1738
    move-object/from16 v17, v26

    .line 1739
    .line 1740
    move-object/from16 v6, v27

    .line 1741
    .line 1742
    move-object/from16 v0, v38

    .line 1743
    .line 1744
    invoke-static/range {v1 .. v13}, LSb/R3;->a(LU/E;LO0/i;LO0/i;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LRb/A;IFLoi/a;Loi/q;Loi/p;I)V

    .line 1745
    .line 1746
    .line 1747
    goto :goto_36

    .line 1748
    :cond_3e
    move-object/from16 v17, v4

    .line 1749
    .line 1750
    move/from16 v34, v9

    .line 1751
    .line 1752
    move-object/from16 v0, v38

    .line 1753
    .line 1754
    goto/16 :goto_2a

    .line 1755
    .line 1756
    :goto_36
    invoke-static {v15, v0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1757
    .line 1758
    .line 1759
    move-result-object v0

    .line 1760
    new-instance v2, Lla/Q;

    .line 1761
    .line 1762
    invoke-direct {v2, v14}, Lla/Q;-><init>(F)V

    .line 1763
    .line 1764
    .line 1765
    new-instance v3, LH0/h;

    .line 1766
    .line 1767
    const v4, -0x7803ce37

    .line 1768
    .line 1769
    .line 1770
    const/4 v7, 0x1

    .line 1771
    invoke-direct {v3, v4, v2, v7}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 1772
    .line 1773
    .line 1774
    const/4 v2, 0x2

    .line 1775
    invoke-static {v1, v0, v3, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 1776
    .line 1777
    .line 1778
    :goto_37
    add-int/lit8 v3, v37, 0x1

    .line 1779
    .line 1780
    move-object/from16 v0, p0

    .line 1781
    .line 1782
    move v2, v7

    .line 1783
    move/from16 v4, v33

    .line 1784
    .line 1785
    move/from16 v15, v34

    .line 1786
    .line 1787
    move-object/from16 v11, v35

    .line 1788
    .line 1789
    move/from16 v14, v36

    .line 1790
    .line 1791
    move-object/from16 v9, v39

    .line 1792
    .line 1793
    move/from16 v12, v40

    .line 1794
    .line 1795
    goto/16 :goto_3

    .line 1796
    .line 1797
    :cond_3f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1798
    .line 1799
    return-object v0

    .line 1800
    nop

    .line 1801
    :sswitch_data_0
    .sparse-switch
        -0x6c2314ee -> :sswitch_e
        -0x5c0a692e -> :sswitch_d
        -0x4cd9846e -> :sswitch_c
        -0x4aa1c3b0 -> :sswitch_b
        -0x42625c88 -> :sswitch_a
        -0x3fd20969 -> :sswitch_9
        -0x21a2eb67 -> :sswitch_8
        0x1263a978 -> :sswitch_7
        0x15064b2e -> :sswitch_6
        0x319fa603 -> :sswitch_5
        0x50ac68e2 -> :sswitch_4
        0x63e6e2e5 -> :sswitch_3
        0x663a69c9 -> :sswitch_2
        0x733943e4 -> :sswitch_1
        0x7cd8052b -> :sswitch_0
    .end sparse-switch
.end method
