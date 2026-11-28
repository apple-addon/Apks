.class public final synthetic Lwa/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic H:Loi/l;

.field public final synthetic L:Loi/l;

.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lwa/B0;

.field public final synthetic c:Lcom/apple/android/music/replayinapp/r;

.field public final synthetic d:Lcom/apple/android/music/replayinapp/b;

.field public final synthetic e:LN8/d;

.field public final synthetic f:Lwa/E0;

.field public final synthetic g:Loi/l;

.field public final synthetic h:Loi/l;

.field public final synthetic j:Loi/q;

.field public final synthetic k:Loi/q;

.field public final synthetic l:Loi/p;

.field public final synthetic x:Loi/p;

.field public final synthetic y:Lcom/apple/android/music/replayinapp/s;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lwa/B0;Lcom/apple/android/music/replayinapp/r;Lcom/apple/android/music/replayinapp/b;LN8/d;Lwa/E0;Loi/l;Loi/l;Loi/q;Loi/q;Loi/p;Loi/p;Lcom/apple/android/music/replayinapp/s;Loi/l;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/W;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/W;->b:Lwa/B0;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/W;->c:Lcom/apple/android/music/replayinapp/r;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/W;->d:Lcom/apple/android/music/replayinapp/b;

    .line 11
    .line 12
    iput-object p5, p0, Lwa/W;->e:LN8/d;

    .line 13
    .line 14
    iput-object p6, p0, Lwa/W;->f:Lwa/E0;

    .line 15
    .line 16
    iput-object p7, p0, Lwa/W;->g:Loi/l;

    .line 17
    .line 18
    iput-object p8, p0, Lwa/W;->h:Loi/l;

    .line 19
    .line 20
    iput-object p9, p0, Lwa/W;->j:Loi/q;

    .line 21
    .line 22
    iput-object p10, p0, Lwa/W;->k:Loi/q;

    .line 23
    .line 24
    iput-object p11, p0, Lwa/W;->l:Loi/p;

    .line 25
    .line 26
    iput-object p12, p0, Lwa/W;->x:Loi/p;

    .line 27
    .line 28
    iput-object p13, p0, Lwa/W;->y:Lcom/apple/android/music/replayinapp/s;

    .line 29
    .line 30
    iput-object p14, p0, Lwa/W;->H:Loi/l;

    .line 31
    .line 32
    iput-object p15, p0, Lwa/W;->L:Loi/l;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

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
    const/4 v2, 0x3

    .line 13
    const/4 v3, 0x0

    .line 14
    iget-object v4, v0, Lwa/W;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    new-instance v6, Lcom/apple/android/music/replayinapp/i;

    .line 20
    .line 21
    iget-object v7, v0, Lwa/W;->H:Loi/l;

    .line 22
    .line 23
    iget-object v8, v0, Lwa/W;->L:Loi/l;

    .line 24
    .line 25
    iget-object v9, v0, Lwa/W;->y:Lcom/apple/android/music/replayinapp/s;

    .line 26
    .line 27
    invoke-direct {v6, v9, v4, v7, v8}, Lcom/apple/android/music/replayinapp/i;-><init>(Lcom/apple/android/music/replayinapp/s;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/l;)V

    .line 28
    .line 29
    .line 30
    new-instance v4, LH0/h;

    .line 31
    .line 32
    const v7, -0x4233af91

    .line 33
    .line 34
    .line 35
    invoke-direct {v4, v7, v6, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 36
    .line 37
    .line 38
    invoke-static {v1, v3, v4, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object v4, v0, Lwa/W;->b:Lwa/B0;

    .line 42
    .line 43
    if-eqz v4, :cond_17

    .line 44
    .line 45
    iget-object v6, v0, Lwa/W;->c:Lcom/apple/android/music/replayinapp/r;

    .line 46
    .line 47
    instance-of v7, v6, Lcom/apple/android/music/replayinapp/r$b;

    .line 48
    .line 49
    if-eqz v7, :cond_1

    .line 50
    .line 51
    sget-object v0, Lwa/c;->a:LH0/h;

    .line 52
    .line 53
    invoke-static {v1, v3, v0, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_7

    .line 57
    .line 58
    :cond_1
    instance-of v7, v6, Lcom/apple/android/music/replayinapp/r$a;

    .line 59
    .line 60
    if-eqz v7, :cond_2

    .line 61
    .line 62
    new-instance v0, Lcom/apple/android/music/replayinapp/m;

    .line 63
    .line 64
    invoke-direct {v0, v6}, Lcom/apple/android/music/replayinapp/m;-><init>(Lcom/apple/android/music/replayinapp/r;)V

    .line 65
    .line 66
    .line 67
    new-instance v4, LH0/h;

    .line 68
    .line 69
    const v6, -0x3aad1a59

    .line 70
    .line 71
    .line 72
    invoke-direct {v4, v6, v0, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 73
    .line 74
    .line 75
    invoke-static {v1, v3, v4, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_7

    .line 79
    .line 80
    :cond_2
    instance-of v7, v6, Lcom/apple/android/music/replayinapp/r$c;

    .line 81
    .line 82
    if-eqz v7, :cond_16

    .line 83
    .line 84
    instance-of v7, v4, Lwa/a;

    .line 85
    .line 86
    if-nez v7, :cond_3

    .line 87
    .line 88
    new-instance v8, Lcom/apple/android/music/replayinapp/n;

    .line 89
    .line 90
    iget-object v9, v0, Lwa/W;->g:Loi/l;

    .line 91
    .line 92
    invoke-direct {v8, v6, v4, v9}, Lcom/apple/android/music/replayinapp/n;-><init>(Lcom/apple/android/music/replayinapp/r;Lwa/B0;Loi/l;)V

    .line 93
    .line 94
    .line 95
    new-instance v6, LH0/h;

    .line 96
    .line 97
    const v9, 0x5ee1c02d

    .line 98
    .line 99
    .line 100
    invoke-direct {v6, v9, v8, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 101
    .line 102
    .line 103
    invoke-static {v1, v3, v6, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 104
    .line 105
    .line 106
    :cond_3
    iget-object v12, v0, Lwa/W;->d:Lcom/apple/android/music/replayinapp/b;

    .line 107
    .line 108
    instance-of v6, v12, Lcom/apple/android/music/replayinapp/b$d;

    .line 109
    .line 110
    iget-object v14, v0, Lwa/W;->e:LN8/d;

    .line 111
    .line 112
    if-eqz v6, :cond_6

    .line 113
    .line 114
    instance-of v8, v4, Lwa/m;

    .line 115
    .line 116
    if-nez v8, :cond_4

    .line 117
    .line 118
    if-eqz v7, :cond_6

    .line 119
    .line 120
    :cond_4
    move-object v7, v12

    .line 121
    check-cast v7, Lcom/apple/android/music/replayinapp/b$d;

    .line 122
    .line 123
    iget-object v7, v7, Lcom/apple/android/music/replayinapp/b$d;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 124
    .line 125
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    if-eqz v7, :cond_5

    .line 130
    .line 131
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getListenTimeInMinutes()Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    goto :goto_0

    .line 136
    :cond_5
    move-object v7, v3

    .line 137
    :goto_0
    if-eqz v7, :cond_6

    .line 138
    .line 139
    new-instance v8, Lwa/i0;

    .line 140
    .line 141
    invoke-direct {v8, v4, v7, v14}, Lwa/i0;-><init>(Lwa/B0;Ljava/lang/Integer;LN8/d;)V

    .line 142
    .line 143
    .line 144
    new-instance v4, LH0/h;

    .line 145
    .line 146
    const v7, -0x2b818565

    .line 147
    .line 148
    .line 149
    invoke-direct {v4, v7, v8, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 150
    .line 151
    .line 152
    invoke-static {v1, v3, v4, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 153
    .line 154
    .line 155
    :cond_6
    instance-of v4, v12, Lcom/apple/android/music/replayinapp/b$c;

    .line 156
    .line 157
    if-eqz v4, :cond_7

    .line 158
    .line 159
    sget-object v0, Lwa/c;->b:LH0/h;

    .line 160
    .line 161
    invoke-static {v1, v3, v0, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 162
    .line 163
    .line 164
    goto/16 :goto_7

    .line 165
    .line 166
    :cond_7
    instance-of v4, v12, Lcom/apple/android/music/replayinapp/b$b;

    .line 167
    .line 168
    if-eqz v4, :cond_8

    .line 169
    .line 170
    new-instance v0, Lcom/apple/android/music/replayinapp/j;

    .line 171
    .line 172
    invoke-direct {v0, v12}, Lcom/apple/android/music/replayinapp/j;-><init>(Lcom/apple/android/music/replayinapp/b;)V

    .line 173
    .line 174
    .line 175
    new-instance v4, LH0/h;

    .line 176
    .line 177
    const v6, 0x3a4729b6

    .line 178
    .line 179
    .line 180
    invoke-direct {v4, v6, v0, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 181
    .line 182
    .line 183
    invoke-static {v1, v3, v4, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 184
    .line 185
    .line 186
    goto/16 :goto_7

    .line 187
    .line 188
    :cond_8
    instance-of v4, v12, Lcom/apple/android/music/replayinapp/b$a;

    .line 189
    .line 190
    if-eqz v4, :cond_9

    .line 191
    .line 192
    new-instance v0, Lcom/apple/android/music/replayinapp/k;

    .line 193
    .line 194
    invoke-direct {v0, v12}, Lcom/apple/android/music/replayinapp/k;-><init>(Lcom/apple/android/music/replayinapp/b;)V

    .line 195
    .line 196
    .line 197
    new-instance v4, LH0/h;

    .line 198
    .line 199
    const v6, 0x32419815

    .line 200
    .line 201
    .line 202
    invoke-direct {v4, v6, v0, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 203
    .line 204
    .line 205
    invoke-static {v1, v3, v4, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 206
    .line 207
    .line 208
    goto/16 :goto_7

    .line 209
    .line 210
    :cond_9
    if-eqz v6, :cond_15

    .line 211
    .line 212
    move-object v2, v12

    .line 213
    check-cast v2, Lcom/apple/android/music/replayinapp/b$d;

    .line 214
    .line 215
    iget-object v4, v2, Lcom/apple/android/music/replayinapp/b$d;->a:Lwa/B0;

    .line 216
    .line 217
    new-instance v11, Ljava/util/ArrayList;

    .line 218
    .line 219
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 220
    .line 221
    .line 222
    instance-of v6, v4, Lwa/Q0;

    .line 223
    .line 224
    iget-object v2, v2, Lcom/apple/android/music/replayinapp/b$d;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 225
    .line 226
    if-eqz v6, :cond_b

    .line 227
    .line 228
    if-eqz v2, :cond_a

    .line 229
    .line 230
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    if-eqz v6, :cond_a

    .line 235
    .line 236
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getHighlightReel()Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    goto :goto_1

    .line 241
    :cond_a
    move-object v6, v3

    .line 242
    :goto_1
    if-eqz v6, :cond_f

    .line 243
    .line 244
    move-object v6, v4

    .line 245
    check-cast v6, Lwa/Q0;

    .line 246
    .line 247
    iget v6, v6, Lwa/Q0;->b:I

    .line 248
    .line 249
    const/16 v7, 0x7e6

    .line 250
    .line 251
    if-lt v6, v7, :cond_f

    .line 252
    .line 253
    const-string v6, "highlight_reel"

    .line 254
    .line 255
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    goto :goto_4

    .line 259
    :cond_b
    instance-of v6, v4, Lwa/m;

    .line 260
    .line 261
    if-nez v6, :cond_d

    .line 262
    .line 263
    instance-of v6, v4, Lwa/a;

    .line 264
    .line 265
    if-eqz v6, :cond_c

    .line 266
    .line 267
    goto :goto_2

    .line 268
    :cond_c
    new-instance v0, Lai/n;

    .line 269
    .line 270
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 271
    .line 272
    .line 273
    throw v0

    .line 274
    :cond_d
    :goto_2
    if-eqz v2, :cond_e

    .line 275
    .line 276
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    if-eqz v6, :cond_e

    .line 281
    .line 282
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getListenTimeInMinutes()Ljava/lang/Integer;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    goto :goto_3

    .line 287
    :cond_e
    move-object v6, v3

    .line 288
    :goto_3
    if-eqz v6, :cond_f

    .line 289
    .line 290
    const-string v6, "minutes_listened"

    .line 291
    .line 292
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    :cond_f
    :goto_4
    if-eqz v2, :cond_10

    .line 296
    .line 297
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    if-eqz v6, :cond_10

    .line 302
    .line 303
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 304
    .line 305
    .line 306
    move-result-object v6

    .line 307
    if-eqz v6, :cond_10

    .line 308
    .line 309
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v6

    .line 313
    goto :goto_5

    .line 314
    :cond_10
    move-object v6, v3

    .line 315
    :goto_5
    if-eqz v6, :cond_11

    .line 316
    .line 317
    invoke-static {v11, v6}, Lbi/s;->E(Ljava/util/Collection;[Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    :cond_11
    if-eqz v2, :cond_12

    .line 321
    .line 322
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    if-eqz v2, :cond_12

    .line 327
    .line 328
    const-string v6, "playlist"

    .line 329
    .line 330
    invoke-interface {v2, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 335
    .line 336
    if-eqz v2, :cond_12

    .line 337
    .line 338
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    :cond_12
    if-eqz v3, :cond_14

    .line 343
    .line 344
    array-length v2, v3

    .line 345
    if-nez v2, :cond_13

    .line 346
    .line 347
    goto :goto_6

    .line 348
    :cond_13
    const-string v2, "playlists"

    .line 349
    .line 350
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    :cond_14
    :goto_6
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/J1;

    .line 354
    .line 355
    const/4 v3, 0x4

    .line 356
    invoke-direct {v2, v12, v3, v11}, Lcom/apple/android/music/collection/mediaapi/fragment/J1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 360
    .line 361
    .line 362
    move-result v3

    .line 363
    new-instance v10, Lcom/apple/android/music/replayinapp/l;

    .line 364
    .line 365
    iget-object v6, v0, Lwa/W;->x:Loi/p;

    .line 366
    .line 367
    iget-object v7, v0, Lwa/W;->h:Loi/l;

    .line 368
    .line 369
    iget-object v13, v0, Lwa/W;->l:Loi/p;

    .line 370
    .line 371
    iget-object v15, v0, Lwa/W;->j:Loi/q;

    .line 372
    .line 373
    iget-object v8, v0, Lwa/W;->k:Loi/q;

    .line 374
    .line 375
    iget-object v0, v0, Lwa/W;->f:Lwa/E0;

    .line 376
    .line 377
    move-object/from16 v18, v0

    .line 378
    .line 379
    move-object/from16 v17, v4

    .line 380
    .line 381
    move-object/from16 v19, v6

    .line 382
    .line 383
    move-object/from16 v20, v7

    .line 384
    .line 385
    move-object/from16 v16, v8

    .line 386
    .line 387
    invoke-direct/range {v10 .. v20}, Lcom/apple/android/music/replayinapp/l;-><init>(Ljava/util/ArrayList;Lcom/apple/android/music/replayinapp/b;Loi/p;LN8/d;Loi/q;Loi/q;Lwa/B0;Lwa/E0;Loi/p;Loi/l;)V

    .line 388
    .line 389
    .line 390
    new-instance v0, LH0/h;

    .line 391
    .line 392
    const v4, 0x7f2d9b3d

    .line 393
    .line 394
    .line 395
    invoke-direct {v0, v4, v10, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 396
    .line 397
    .line 398
    const/4 v4, 0x4

    .line 399
    invoke-static {v1, v3, v2, v0, v4}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 400
    .line 401
    .line 402
    goto :goto_7

    .line 403
    :cond_15
    new-instance v0, Lai/n;

    .line 404
    .line 405
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 406
    .line 407
    .line 408
    throw v0

    .line 409
    :cond_16
    new-instance v0, Lai/n;

    .line 410
    .line 411
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 412
    .line 413
    .line 414
    throw v0

    .line 415
    :cond_17
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 416
    .line 417
    return-object v0
.end method
