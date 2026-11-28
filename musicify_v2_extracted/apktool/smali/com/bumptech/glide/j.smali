.class public final Lcom/bumptech/glide/j;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Lcom/bumptech/glide/c;Ljava/util/List;LYc/a;)Lcom/bumptech/glide/h;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/c;",
            "Ljava/util/List<",
            "LYc/b;",
            ">;",
            "LYc/a;",
            ")",
            "Lcom/bumptech/glide/h;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v2, v0, Lcom/bumptech/glide/c;->a:LLc/b;

    .line 4
    .line 5
    iget-object v3, v0, Lcom/bumptech/glide/c;->c:Lcom/bumptech/glide/e;

    .line 6
    .line 7
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iget-object v3, v3, Lcom/bumptech/glide/e;->h:Lcom/bumptech/glide/f;

    .line 12
    .line 13
    new-instance v5, Lcom/bumptech/glide/h;

    .line 14
    .line 15
    invoke-direct {v5}, Lcom/bumptech/glide/h;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v6, LRc/l;

    .line 19
    .line 20
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-object v7, v5, Lcom/bumptech/glide/h;->g:LJd/c;

    .line 24
    .line 25
    monitor-enter v7

    .line 26
    :try_start_0
    iget-object v8, v7, LJd/c;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v8, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    .line 32
    .line 33
    monitor-exit v7

    .line 34
    new-instance v6, LRc/q;

    .line 35
    .line 36
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iget-object v8, v5, Lcom/bumptech/glide/h;->g:LJd/c;

    .line 40
    .line 41
    monitor-enter v8

    .line 42
    :try_start_1
    iget-object v7, v8, LJd/c;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v7, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    .line 48
    .line 49
    monitor-exit v8

    .line 50
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-virtual {v5}, Lcom/bumptech/glide/h;->e()Ljava/util/ArrayList;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    new-instance v8, LVc/a;

    .line 59
    .line 60
    iget-object v9, v0, Lcom/bumptech/glide/c;->d:LLc/g;

    .line 61
    .line 62
    invoke-direct {v8, v4, v7, v2, v9}, LVc/a;-><init>(Landroid/content/Context;Ljava/util/ArrayList;LLc/b;LLc/g;)V

    .line 63
    .line 64
    .line 65
    new-instance v10, LRc/D;

    .line 66
    .line 67
    new-instance v11, LRc/D$g;

    .line 68
    .line 69
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-direct {v10, v2, v11}, LRc/D;-><init>(LLc/b;LRc/D$e;)V

    .line 73
    .line 74
    .line 75
    new-instance v11, LRc/n;

    .line 76
    .line 77
    invoke-virtual {v5}, Lcom/bumptech/glide/h;->e()Ljava/util/ArrayList;

    .line 78
    .line 79
    .line 80
    move-result-object v12

    .line 81
    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 82
    .line 83
    .line 84
    move-result-object v13

    .line 85
    invoke-direct {v11, v12, v13, v2, v9}, LRc/n;-><init>(Ljava/util/ArrayList;Landroid/util/DisplayMetrics;LLc/b;LLc/g;)V

    .line 86
    .line 87
    .line 88
    iget-object v3, v3, Lcom/bumptech/glide/f;->a:Ljava/util/Map;

    .line 89
    .line 90
    const-class v12, Lcom/bumptech/glide/d$b;

    .line 91
    .line 92
    invoke-interface {v3, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_0

    .line 97
    .line 98
    new-instance v3, LRc/u;

    .line 99
    .line 100
    invoke-direct {v3}, LRc/u;-><init>()V

    .line 101
    .line 102
    .line 103
    new-instance v12, LRc/h;

    .line 104
    .line 105
    invoke-direct {v12}, LRc/h;-><init>()V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_0
    new-instance v12, LRc/g;

    .line 110
    .line 111
    invoke-direct {v12, v11}, LRc/g;-><init>(LRc/n;)V

    .line 112
    .line 113
    .line 114
    new-instance v3, LRc/A;

    .line 115
    .line 116
    invoke-direct {v3, v11, v9}, LRc/A;-><init>(LRc/n;LLc/g;)V

    .line 117
    .line 118
    .line 119
    :goto_0
    new-instance v13, LTc/a$c;

    .line 120
    .line 121
    new-instance v14, LTc/a;

    .line 122
    .line 123
    invoke-direct {v14, v7, v9}, LTc/a;-><init>(Ljava/util/ArrayList;LLc/g;)V

    .line 124
    .line 125
    .line 126
    invoke-direct {v13, v14}, LTc/a$c;-><init>(LTc/a;)V

    .line 127
    .line 128
    .line 129
    const-string v14, "Animation"

    .line 130
    .line 131
    const-class v15, Ljava/io/InputStream;

    .line 132
    .line 133
    const-class v1, Landroid/graphics/drawable/Drawable;

    .line 134
    .line 135
    invoke-virtual {v5, v14, v15, v1, v13}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 136
    .line 137
    .line 138
    new-instance v13, LTc/a$b;

    .line 139
    .line 140
    new-instance v0, LTc/a;

    .line 141
    .line 142
    invoke-direct {v0, v7, v9}, LTc/a;-><init>(Ljava/util/ArrayList;LLc/g;)V

    .line 143
    .line 144
    .line 145
    invoke-direct {v13, v0}, LTc/a$b;-><init>(LTc/a;)V

    .line 146
    .line 147
    .line 148
    const-class v0, Ljava/nio/ByteBuffer;

    .line 149
    .line 150
    invoke-virtual {v5, v14, v0, v1, v13}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 151
    .line 152
    .line 153
    new-instance v13, LTc/e;

    .line 154
    .line 155
    invoke-direct {v13, v4}, LTc/e;-><init>(Landroid/content/Context;)V

    .line 156
    .line 157
    .line 158
    move-object/from16 v16, v4

    .line 159
    .line 160
    new-instance v4, LRc/c;

    .line 161
    .line 162
    invoke-direct {v4, v9}, LRc/c;-><init>(LLc/g;)V

    .line 163
    .line 164
    .line 165
    move-object/from16 v17, v1

    .line 166
    .line 167
    new-instance v1, LWc/a;

    .line 168
    .line 169
    invoke-direct {v1}, LWc/a;-><init>()V

    .line 170
    .line 171
    .line 172
    move-object/from16 v18, v1

    .line 173
    .line 174
    new-instance v1, Lcom/apple/android/music/library3/librarypin/j;

    .line 175
    .line 176
    move-object/from16 v19, v13

    .line 177
    .line 178
    const/4 v13, 0x6

    .line 179
    invoke-direct {v1, v13}, Lcom/apple/android/music/library3/librarypin/j;-><init>(I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual/range {v16 .. v16}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 183
    .line 184
    .line 185
    move-result-object v13

    .line 186
    move-object/from16 v20, v1

    .line 187
    .line 188
    new-instance v1, LOc/c;

    .line 189
    .line 190
    move-object/from16 v21, v13

    .line 191
    .line 192
    const/4 v13, 0x0

    .line 193
    invoke-direct {v1, v13}, LOc/c;-><init>(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v5, v0, v1}, Lcom/bumptech/glide/h;->a(Ljava/lang/Class;LIc/d;)V

    .line 197
    .line 198
    .line 199
    new-instance v1, LDi/s;

    .line 200
    .line 201
    const/4 v13, 0x1

    .line 202
    invoke-direct {v1, v9, v13}, LDi/s;-><init>(Ljava/lang/Object;I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v5, v15, v1}, Lcom/bumptech/glide/h;->a(Ljava/lang/Class;LIc/d;)V

    .line 206
    .line 207
    .line 208
    const-string v1, "Bitmap"

    .line 209
    .line 210
    const-class v13, Landroid/graphics/Bitmap;

    .line 211
    .line 212
    invoke-virtual {v5, v1, v0, v13, v12}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v5, v1, v15, v13, v3}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 216
    .line 217
    .line 218
    move-object/from16 v22, v14

    .line 219
    .line 220
    const-string v14, "robolectric"

    .line 221
    .line 222
    move-object/from16 v23, v7

    .line 223
    .line 224
    sget-object v7, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v14

    .line 230
    move/from16 v24, v14

    .line 231
    .line 232
    const-class v14, Landroid/os/ParcelFileDescriptor;

    .line 233
    .line 234
    if-nez v24, :cond_1

    .line 235
    .line 236
    move-object/from16 v24, v7

    .line 237
    .line 238
    new-instance v7, LRc/w;

    .line 239
    .line 240
    invoke-direct {v7, v11}, LRc/w;-><init>(LRc/n;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v5, v1, v14, v13, v7}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 244
    .line 245
    .line 246
    goto :goto_1

    .line 247
    :cond_1
    move-object/from16 v24, v7

    .line 248
    .line 249
    :goto_1
    new-instance v7, LRc/D;

    .line 250
    .line 251
    new-instance v11, LRc/D$c;

    .line 252
    .line 253
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 254
    .line 255
    .line 256
    invoke-direct {v7, v2, v11}, LRc/D;-><init>(LLc/b;LRc/D$e;)V

    .line 257
    .line 258
    .line 259
    const-class v11, Landroid/content/res/AssetFileDescriptor;

    .line 260
    .line 261
    invoke-virtual {v5, v1, v11, v13, v7}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v5, v1, v14, v13, v10}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 265
    .line 266
    .line 267
    sget-object v7, LOc/z$a;->a:LOc/z$a;

    .line 268
    .line 269
    invoke-virtual {v5, v13, v13, v7}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 270
    .line 271
    .line 272
    move-object/from16 v25, v11

    .line 273
    .line 274
    new-instance v11, LRc/C;

    .line 275
    .line 276
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v5, v1, v13, v13, v11}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v5, v13, v4}, Lcom/bumptech/glide/h;->b(Ljava/lang/Class;LIc/l;)V

    .line 283
    .line 284
    .line 285
    new-instance v11, LRc/a;

    .line 286
    .line 287
    invoke-direct {v11, v6, v12}, LRc/a;-><init>(Landroid/content/res/Resources;LIc/k;)V

    .line 288
    .line 289
    .line 290
    const-string v12, "BitmapDrawable"

    .line 291
    .line 292
    move-object/from16 v26, v1

    .line 293
    .line 294
    const-class v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 295
    .line 296
    invoke-virtual {v5, v12, v0, v1, v11}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 297
    .line 298
    .line 299
    new-instance v11, LRc/a;

    .line 300
    .line 301
    invoke-direct {v11, v6, v3}, LRc/a;-><init>(Landroid/content/res/Resources;LIc/k;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v5, v12, v15, v1, v11}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 305
    .line 306
    .line 307
    new-instance v3, LRc/a;

    .line 308
    .line 309
    invoke-direct {v3, v6, v10}, LRc/a;-><init>(Landroid/content/res/Resources;LIc/k;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v5, v12, v14, v1, v3}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 313
    .line 314
    .line 315
    new-instance v3, LRc/b;

    .line 316
    .line 317
    invoke-direct {v3, v2, v4}, LRc/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v5, v1, v3}, Lcom/bumptech/glide/h;->b(Ljava/lang/Class;LIc/l;)V

    .line 321
    .line 322
    .line 323
    new-instance v3, LVc/i;

    .line 324
    .line 325
    move-object/from16 v4, v23

    .line 326
    .line 327
    invoke-direct {v3, v4, v8, v9}, LVc/i;-><init>(Ljava/util/ArrayList;LVc/a;LLc/g;)V

    .line 328
    .line 329
    .line 330
    const-class v4, LVc/c;

    .line 331
    .line 332
    move-object/from16 v10, v22

    .line 333
    .line 334
    invoke-virtual {v5, v10, v15, v4, v3}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v5, v10, v0, v4, v8}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 338
    .line 339
    .line 340
    new-instance v3, LGj/f;

    .line 341
    .line 342
    const/4 v8, 0x6

    .line 343
    invoke-direct {v3, v8}, LGj/f;-><init>(I)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v5, v4, v3}, Lcom/bumptech/glide/h;->b(Ljava/lang/Class;LIc/l;)V

    .line 347
    .line 348
    .line 349
    const-class v3, LGc/a;

    .line 350
    .line 351
    invoke-virtual {v5, v3, v3, v7}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 352
    .line 353
    .line 354
    new-instance v8, LVc/g;

    .line 355
    .line 356
    invoke-direct {v8, v2}, LVc/g;-><init>(LLc/b;)V

    .line 357
    .line 358
    .line 359
    move-object/from16 v10, v26

    .line 360
    .line 361
    invoke-virtual {v5, v10, v3, v13, v8}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 362
    .line 363
    .line 364
    const-string v3, "legacy_append"

    .line 365
    .line 366
    const-class v8, Landroid/net/Uri;

    .line 367
    .line 368
    move-object/from16 v10, v17

    .line 369
    .line 370
    move-object/from16 v11, v19

    .line 371
    .line 372
    invoke-virtual {v5, v3, v8, v10, v11}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 373
    .line 374
    .line 375
    new-instance v12, LRc/y;

    .line 376
    .line 377
    invoke-direct {v12, v11, v2}, LRc/y;-><init>(LTc/e;LLc/b;)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v5, v3, v8, v13, v12}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 381
    .line 382
    .line 383
    new-instance v11, LSc/a$a;

    .line 384
    .line 385
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v5, v11}, Lcom/bumptech/glide/h;->h(Lcom/bumptech/glide/load/data/e$a;)V

    .line 389
    .line 390
    .line 391
    new-instance v11, LOc/d$b;

    .line 392
    .line 393
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 394
    .line 395
    .line 396
    const-class v12, Ljava/io/File;

    .line 397
    .line 398
    invoke-virtual {v5, v12, v0, v11}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 399
    .line 400
    .line 401
    new-instance v11, LOc/g$e;

    .line 402
    .line 403
    move-object/from16 v17, v4

    .line 404
    .line 405
    new-instance v4, LOc/i;

    .line 406
    .line 407
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 408
    .line 409
    .line 410
    invoke-direct {v11, v4}, LOc/g$a;-><init>(LOc/g$d;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v5, v12, v15, v11}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 414
    .line 415
    .line 416
    new-instance v4, LUc/a;

    .line 417
    .line 418
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v5, v3, v12, v12, v4}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 422
    .line 423
    .line 424
    new-instance v4, LOc/g$b;

    .line 425
    .line 426
    new-instance v11, LOc/h;

    .line 427
    .line 428
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 429
    .line 430
    .line 431
    invoke-direct {v4, v11}, LOc/g$a;-><init>(LOc/g$d;)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v5, v12, v14, v4}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v5, v12, v12, v7}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 438
    .line 439
    .line 440
    new-instance v4, Lcom/bumptech/glide/load/data/k$a;

    .line 441
    .line 442
    invoke-direct {v4, v9}, Lcom/bumptech/glide/load/data/k$a;-><init>(LLc/g;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v5, v4}, Lcom/bumptech/glide/h;->h(Lcom/bumptech/glide/load/data/e$a;)V

    .line 446
    .line 447
    .line 448
    const-string v4, "robolectric"

    .line 449
    .line 450
    move-object/from16 v9, v24

    .line 451
    .line 452
    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 453
    .line 454
    .line 455
    move-result v4

    .line 456
    if-nez v4, :cond_2

    .line 457
    .line 458
    new-instance v4, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder$a;

    .line 459
    .line 460
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v5, v4}, Lcom/bumptech/glide/h;->h(Lcom/bumptech/glide/load/data/e$a;)V

    .line 464
    .line 465
    .line 466
    :cond_2
    new-instance v4, LOc/f$c;

    .line 467
    .line 468
    move-object/from16 v9, v16

    .line 469
    .line 470
    invoke-direct {v4, v9}, LOc/f$c;-><init>(Landroid/content/Context;)V

    .line 471
    .line 472
    .line 473
    new-instance v11, LOc/f$a;

    .line 474
    .line 475
    invoke-direct {v11, v9}, LOc/f$a;-><init>(Landroid/content/Context;)V

    .line 476
    .line 477
    .line 478
    move-object/from16 v16, v2

    .line 479
    .line 480
    new-instance v2, LOc/f$b;

    .line 481
    .line 482
    invoke-direct {v2, v9}, LOc/f$b;-><init>(Landroid/content/Context;)V

    .line 483
    .line 484
    .line 485
    move-object/from16 v19, v1

    .line 486
    .line 487
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 488
    .line 489
    invoke-virtual {v5, v1, v15, v4}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 490
    .line 491
    .line 492
    move-object/from16 v22, v13

    .line 493
    .line 494
    const-class v13, Ljava/lang/Integer;

    .line 495
    .line 496
    invoke-virtual {v5, v13, v15, v4}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 497
    .line 498
    .line 499
    move-object/from16 v4, v25

    .line 500
    .line 501
    invoke-virtual {v5, v1, v4, v11}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v5, v13, v4, v11}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v5, v1, v10, v2}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v5, v13, v10, v2}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 511
    .line 512
    .line 513
    new-instance v2, LOc/x$b;

    .line 514
    .line 515
    invoke-direct {v2, v9}, LOc/x$b;-><init>(Landroid/content/Context;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v5, v8, v15, v2}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 519
    .line 520
    .line 521
    new-instance v2, LOc/x$a;

    .line 522
    .line 523
    invoke-direct {v2, v9}, LOc/x$a;-><init>(Landroid/content/Context;)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v5, v8, v4, v2}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 527
    .line 528
    .line 529
    new-instance v2, LOc/w$c;

    .line 530
    .line 531
    invoke-direct {v2, v6}, LOc/w$c;-><init>(Landroid/content/res/Resources;)V

    .line 532
    .line 533
    .line 534
    new-instance v11, LOc/w$a;

    .line 535
    .line 536
    invoke-direct {v11, v6}, LOc/w$a;-><init>(Landroid/content/res/Resources;)V

    .line 537
    .line 538
    .line 539
    move-object/from16 v23, v3

    .line 540
    .line 541
    new-instance v3, LOc/w$b;

    .line 542
    .line 543
    invoke-direct {v3, v6}, LOc/w$b;-><init>(Landroid/content/res/Resources;)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v5, v13, v8, v2}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v5, v1, v8, v2}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v5, v13, v4, v11}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v5, v1, v4, v11}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v5, v13, v15, v3}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 559
    .line 560
    .line 561
    invoke-virtual {v5, v1, v15, v3}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 562
    .line 563
    .line 564
    new-instance v1, LOc/e$b;

    .line 565
    .line 566
    invoke-direct {v1}, LOc/e$b;-><init>()V

    .line 567
    .line 568
    .line 569
    const-class v2, Ljava/lang/String;

    .line 570
    .line 571
    invoke-virtual {v5, v2, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 572
    .line 573
    .line 574
    new-instance v1, LOc/e$b;

    .line 575
    .line 576
    invoke-direct {v1}, LOc/e$b;-><init>()V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v5, v8, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 580
    .line 581
    .line 582
    new-instance v1, LOc/y$c;

    .line 583
    .line 584
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 585
    .line 586
    .line 587
    invoke-virtual {v5, v2, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 588
    .line 589
    .line 590
    new-instance v1, LOc/y$b;

    .line 591
    .line 592
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v5, v2, v14, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 596
    .line 597
    .line 598
    new-instance v1, LOc/y$a;

    .line 599
    .line 600
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 601
    .line 602
    .line 603
    invoke-virtual {v5, v2, v4, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 604
    .line 605
    .line 606
    new-instance v1, LOc/a$c;

    .line 607
    .line 608
    invoke-virtual {v9}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 609
    .line 610
    .line 611
    move-result-object v2

    .line 612
    invoke-direct {v1, v2}, LOc/a$c;-><init>(Landroid/content/res/AssetManager;)V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v5, v8, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 616
    .line 617
    .line 618
    new-instance v1, LOc/a$b;

    .line 619
    .line 620
    invoke-virtual {v9}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    invoke-direct {v1, v2}, LOc/a$b;-><init>(Landroid/content/res/AssetManager;)V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v5, v8, v4, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 628
    .line 629
    .line 630
    new-instance v1, LPc/c$a;

    .line 631
    .line 632
    invoke-direct {v1, v9}, LPc/c$a;-><init>(Landroid/content/Context;)V

    .line 633
    .line 634
    .line 635
    invoke-virtual {v5, v8, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 636
    .line 637
    .line 638
    new-instance v1, LPc/d$a;

    .line 639
    .line 640
    invoke-direct {v1, v9}, LPc/d$a;-><init>(Landroid/content/Context;)V

    .line 641
    .line 642
    .line 643
    invoke-virtual {v5, v8, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 644
    .line 645
    .line 646
    new-instance v1, LPc/e$c;

    .line 647
    .line 648
    invoke-direct {v1, v9, v15}, LPc/e$a;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 649
    .line 650
    .line 651
    invoke-virtual {v5, v8, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 652
    .line 653
    .line 654
    new-instance v1, LPc/e$b;

    .line 655
    .line 656
    invoke-direct {v1, v9, v14}, LPc/e$a;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 657
    .line 658
    .line 659
    invoke-virtual {v5, v8, v14, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 660
    .line 661
    .line 662
    new-instance v1, LOc/A$d;

    .line 663
    .line 664
    move-object/from16 v2, v21

    .line 665
    .line 666
    invoke-direct {v1, v2}, LOc/A$d;-><init>(Landroid/content/ContentResolver;)V

    .line 667
    .line 668
    .line 669
    invoke-virtual {v5, v8, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 670
    .line 671
    .line 672
    new-instance v1, LOc/A$b;

    .line 673
    .line 674
    invoke-direct {v1, v2}, LOc/A$b;-><init>(Landroid/content/ContentResolver;)V

    .line 675
    .line 676
    .line 677
    invoke-virtual {v5, v8, v14, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 678
    .line 679
    .line 680
    new-instance v1, LOc/A$a;

    .line 681
    .line 682
    invoke-direct {v1, v2}, LOc/A$a;-><init>(Landroid/content/ContentResolver;)V

    .line 683
    .line 684
    .line 685
    invoke-virtual {v5, v8, v4, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 686
    .line 687
    .line 688
    new-instance v1, LOc/B$a;

    .line 689
    .line 690
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 691
    .line 692
    .line 693
    invoke-virtual {v5, v8, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 694
    .line 695
    .line 696
    new-instance v1, LPc/f$a;

    .line 697
    .line 698
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 699
    .line 700
    .line 701
    const-class v2, Ljava/net/URL;

    .line 702
    .line 703
    invoke-virtual {v5, v2, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 704
    .line 705
    .line 706
    new-instance v1, LOc/n$a;

    .line 707
    .line 708
    invoke-direct {v1, v9}, LOc/n$a;-><init>(Landroid/content/Context;)V

    .line 709
    .line 710
    .line 711
    invoke-virtual {v5, v8, v12, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 712
    .line 713
    .line 714
    new-instance v1, LPc/b$a;

    .line 715
    .line 716
    invoke-direct {v1}, LPc/b$a;-><init>()V

    .line 717
    .line 718
    .line 719
    const-class v2, LOc/j;

    .line 720
    .line 721
    invoke-virtual {v5, v2, v15, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 722
    .line 723
    .line 724
    new-instance v1, LOc/b$a;

    .line 725
    .line 726
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 727
    .line 728
    .line 729
    const-class v2, [B

    .line 730
    .line 731
    invoke-virtual {v5, v2, v0, v1}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 732
    .line 733
    .line 734
    new-instance v0, LOc/b$d;

    .line 735
    .line 736
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 737
    .line 738
    .line 739
    invoke-virtual {v5, v2, v15, v0}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 740
    .line 741
    .line 742
    invoke-virtual {v5, v8, v8, v7}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 743
    .line 744
    .line 745
    invoke-virtual {v5, v10, v10, v7}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 746
    .line 747
    .line 748
    new-instance v0, LTc/f;

    .line 749
    .line 750
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 751
    .line 752
    .line 753
    move-object/from16 v1, v23

    .line 754
    .line 755
    invoke-virtual {v5, v1, v10, v10, v0}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 756
    .line 757
    .line 758
    new-instance v0, LG8/b;

    .line 759
    .line 760
    invoke-direct {v0, v6}, LG8/b;-><init>(Landroid/content/res/Resources;)V

    .line 761
    .line 762
    .line 763
    move-object/from16 v3, v19

    .line 764
    .line 765
    move-object/from16 v1, v22

    .line 766
    .line 767
    invoke-virtual {v5, v1, v3, v0}, Lcom/bumptech/glide/h;->i(Ljava/lang/Class;Ljava/lang/Class;LWc/c;)V

    .line 768
    .line 769
    .line 770
    move-object/from16 v0, v18

    .line 771
    .line 772
    invoke-virtual {v5, v1, v2, v0}, Lcom/bumptech/glide/h;->i(Ljava/lang/Class;Ljava/lang/Class;LWc/c;)V

    .line 773
    .line 774
    .line 775
    new-instance v4, LWc/b;

    .line 776
    .line 777
    move-object/from16 v7, v16

    .line 778
    .line 779
    move-object/from16 v8, v20

    .line 780
    .line 781
    invoke-direct {v4, v7, v0, v8}, LWc/b;-><init>(LLc/b;LWc/a;Lcom/apple/android/music/library3/librarypin/j;)V

    .line 782
    .line 783
    .line 784
    invoke-virtual {v5, v10, v2, v4}, Lcom/bumptech/glide/h;->i(Ljava/lang/Class;Ljava/lang/Class;LWc/c;)V

    .line 785
    .line 786
    .line 787
    move-object/from16 v0, v17

    .line 788
    .line 789
    invoke-virtual {v5, v0, v2, v8}, Lcom/bumptech/glide/h;->i(Ljava/lang/Class;Ljava/lang/Class;LWc/c;)V

    .line 790
    .line 791
    .line 792
    new-instance v0, LRc/D;

    .line 793
    .line 794
    new-instance v2, LRc/D$d;

    .line 795
    .line 796
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 797
    .line 798
    .line 799
    invoke-direct {v0, v7, v2}, LRc/D;-><init>(LLc/b;LRc/D$e;)V

    .line 800
    .line 801
    .line 802
    const-class v2, Ljava/nio/ByteBuffer;

    .line 803
    .line 804
    const-string v4, "legacy_append"

    .line 805
    .line 806
    invoke-virtual {v5, v4, v2, v1, v0}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 807
    .line 808
    .line 809
    new-instance v1, LRc/a;

    .line 810
    .line 811
    invoke-direct {v1, v6, v0}, LRc/a;-><init>(Landroid/content/res/Resources;LIc/k;)V

    .line 812
    .line 813
    .line 814
    const-class v0, Ljava/nio/ByteBuffer;

    .line 815
    .line 816
    const-string v2, "legacy_append"

    .line 817
    .line 818
    invoke-virtual {v5, v2, v0, v3, v1}, Lcom/bumptech/glide/h;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LIc/k;)V

    .line 819
    .line 820
    .line 821
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 822
    .line 823
    .line 824
    move-result-object v0

    .line 825
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 826
    .line 827
    .line 828
    move-result v1

    .line 829
    if-eqz v1, :cond_3

    .line 830
    .line 831
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 832
    .line 833
    .line 834
    move-result-object v1

    .line 835
    check-cast v1, LYc/b;

    .line 836
    .line 837
    move-object/from16 v2, p0

    .line 838
    .line 839
    :try_start_2
    invoke-interface {v1, v9, v2, v5}, LYc/b;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/h;)V
    :try_end_2
    .catch Ljava/lang/AbstractMethodError; {:try_start_2 .. :try_end_2} :catch_0

    .line 840
    .line 841
    .line 842
    goto :goto_2

    .line 843
    :catch_0
    move-exception v0

    .line 844
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 845
    .line 846
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 847
    .line 848
    .line 849
    move-result-object v1

    .line 850
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 851
    .line 852
    .line 853
    move-result-object v1

    .line 854
    const-string v3, "Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you\'re using Glide v4. You\'ll need to find and remove (or update) the offending dependency. The v3 module name is: "

    .line 855
    .line 856
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    move-result-object v1

    .line 860
    invoke-direct {v2, v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 861
    .line 862
    .line 863
    throw v2

    .line 864
    :cond_3
    move-object/from16 v2, p0

    .line 865
    .line 866
    if-eqz p2, :cond_4

    .line 867
    .line 868
    move-object/from16 v1, p2

    .line 869
    .line 870
    invoke-virtual {v1, v9, v2, v5}, LYc/c;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/h;)V

    .line 871
    .line 872
    .line 873
    :cond_4
    return-object v5

    .line 874
    :goto_3
    :try_start_3
    monitor-exit v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 875
    throw v0

    .line 876
    :catchall_0
    move-exception v0

    .line 877
    goto :goto_3

    .line 878
    :goto_4
    :try_start_4
    monitor-exit v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 879
    throw v0

    .line 880
    :catchall_1
    move-exception v0

    .line 881
    goto :goto_4
.end method
