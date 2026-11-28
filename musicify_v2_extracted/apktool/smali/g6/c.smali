.class public final Lg6/c;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LX5/n;

.field public final b:LD1/v;


# direct methods
.method public constructor <init>(LX5/n;Li6/n;LD1/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg6/c;->a:LX5/n;

    .line 5
    .line 6
    iput-object p3, p0, Lg6/c;->b:LD1/v;

    .line 7
    .line 8
    return-void
.end method

.method public static c(Ld6/k;Li6/g;Lg6/b$a;Lg6/b$b;)Li6/o;
    .locals 8

    .line 1
    new-instance v0, Li6/o;

    .line 2
    .line 3
    iget-object v1, p3, Lg6/b$b;->a:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    iget-object v2, p1, Li6/g;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    move-object v3, v1

    .line 12
    new-instance v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 13
    .line 14
    invoke-direct {v1, v2, v3}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 15
    .line 16
    .line 17
    sget-object v3, LZ5/f;->MEMORY_CACHE:LZ5/f;

    .line 18
    .line 19
    const-string v2, "coil#disk_cache_key"

    .line 20
    .line 21
    iget-object p3, p3, Lg6/b$b;->b:Ljava/util/Map;

    .line 22
    .line 23
    invoke-interface {p3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    instance-of v4, v2, Ljava/lang/String;

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    check-cast v2, Ljava/lang/String;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v2, v5

    .line 36
    :goto_0
    const-string v4, "coil#is_sampled"

    .line 37
    .line 38
    invoke-interface {p3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    instance-of v4, p3, Ljava/lang/Boolean;

    .line 43
    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    move-object v5, p3

    .line 47
    check-cast v5, Ljava/lang/Boolean;

    .line 48
    .line 49
    :cond_1
    const/4 p3, 0x0

    .line 50
    if-eqz v5, :cond_2

    .line 51
    .line 52
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    move v6, v4

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    move v6, p3

    .line 59
    :goto_1
    sget-object v4, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 60
    .line 61
    if-eqz p0, :cond_3

    .line 62
    .line 63
    iget-boolean p0, p0, Ld6/k;->g:Z

    .line 64
    .line 65
    if-eqz p0, :cond_3

    .line 66
    .line 67
    const/4 p3, 0x1

    .line 68
    :cond_3
    move-object v4, p2

    .line 69
    move v7, p3

    .line 70
    move-object v5, v2

    .line 71
    move-object v2, p1

    .line 72
    invoke-direct/range {v0 .. v7}, Li6/o;-><init>(Landroid/graphics/drawable/Drawable;Li6/g;LZ5/f;Lg6/b$a;Ljava/lang/String;ZZ)V

    .line 73
    .line 74
    .line 75
    return-object v0
.end method


# virtual methods
.method public final a(Li6/g;Lg6/b$a;Lj6/g;Lj6/f;)Lg6/b$b;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    iget-object v5, v1, Li6/g;->o:Li6/b;

    .line 12
    .line 13
    invoke-virtual {v5}, Li6/b;->a()Z

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    const/4 v6, 0x0

    .line 18
    if-nez v5, :cond_1

    .line 19
    .line 20
    :cond_0
    move-object/from16 v16, v6

    .line 21
    .line 22
    goto/16 :goto_e

    .line 23
    .line 24
    :cond_1
    iget-object v5, v0, Lg6/c;->a:LX5/n;

    .line 25
    .line 26
    invoke-virtual {v5}, LX5/n;->d()Lg6/b;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    if-eqz v5, :cond_2

    .line 31
    .line 32
    invoke-interface {v5, v2}, Lg6/b;->b(Lg6/b$a;)Lg6/b$b;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    move-object v5, v6

    .line 38
    :goto_0
    if-eqz v5, :cond_0

    .line 39
    .line 40
    iget-object v7, v5, Lg6/b$b;->a:Landroid/graphics/Bitmap;

    .line 41
    .line 42
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    if-nez v8, :cond_3

    .line 47
    .line 48
    sget-object v8, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 49
    .line 50
    :cond_3
    invoke-static {v1, v8}, Li6/n;->b(Li6/g;Landroid/graphics/Bitmap$Config;)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    iget-object v10, v1, Li6/g;->b:Ljava/lang/Object;

    .line 55
    .line 56
    const/4 v11, 0x3

    .line 57
    const-string v12, "MemoryCacheService"

    .line 58
    .line 59
    iget-object v0, v0, Lg6/c;->b:LD1/v;

    .line 60
    .line 61
    if-nez v8, :cond_5

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    new-instance v1, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v2, ": Cached bitmap is hardware-backed, which is incompatible with the request."

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v0, v12, v11, v1, v6}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    :cond_4
    :goto_1
    const/4 v9, 0x0

    .line 86
    goto/16 :goto_d

    .line 87
    .line 88
    :cond_5
    const-string v8, "coil#is_sampled"

    .line 89
    .line 90
    iget-object v13, v5, Lg6/b$b;->b:Ljava/util/Map;

    .line 91
    .line 92
    invoke-interface {v13, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    instance-of v13, v8, Ljava/lang/Boolean;

    .line 97
    .line 98
    if-eqz v13, :cond_6

    .line 99
    .line 100
    check-cast v8, Ljava/lang/Boolean;

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_6
    move-object v8, v6

    .line 104
    :goto_2
    if-eqz v8, :cond_7

    .line 105
    .line 106
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    goto :goto_3

    .line 111
    :cond_7
    const/4 v8, 0x0

    .line 112
    :goto_3
    sget-object v13, Lj6/g;->c:Lj6/g;

    .line 113
    .line 114
    invoke-virtual {v3, v13}, Lj6/g;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v13

    .line 118
    if-eqz v13, :cond_9

    .line 119
    .line 120
    if-eqz v8, :cond_8

    .line 121
    .line 122
    if-eqz v0, :cond_4

    .line 123
    .line 124
    new-instance v1, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v2, ": Requested original size, but cached image is sampled."

    .line 133
    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0, v12, v11, v1, v6}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_8
    :goto_4
    const/4 v14, 0x1

    .line 146
    goto/16 :goto_c

    .line 147
    .line 148
    :cond_9
    const-string v13, "coil#transformation_size"

    .line 149
    .line 150
    iget-object v2, v2, Lg6/b$a;->b:Ljava/util/Map;

    .line 151
    .line 152
    invoke-interface {v2, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    check-cast v2, Ljava/lang/String;

    .line 157
    .line 158
    if-eqz v2, :cond_a

    .line 159
    .line 160
    invoke-virtual {v3}, Lj6/g;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v9

    .line 168
    goto/16 :goto_d

    .line 169
    .line 170
    :cond_a
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    iget-object v13, v3, Lj6/g;->a:Lj6/a;

    .line 179
    .line 180
    instance-of v15, v13, Lj6/a$a;

    .line 181
    .line 182
    const v9, 0x7fffffff

    .line 183
    .line 184
    .line 185
    if-eqz v15, :cond_b

    .line 186
    .line 187
    move-object v15, v13

    .line 188
    check-cast v15, Lj6/a$a;

    .line 189
    .line 190
    iget v15, v15, Lj6/a$a;->a:I

    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_b
    move v15, v9

    .line 194
    :goto_5
    iget-object v3, v3, Lj6/g;->b:Lj6/a;

    .line 195
    .line 196
    instance-of v6, v3, Lj6/a$a;

    .line 197
    .line 198
    if-eqz v6, :cond_c

    .line 199
    .line 200
    move-object v6, v3

    .line 201
    check-cast v6, Lj6/a$a;

    .line 202
    .line 203
    iget v6, v6, Lj6/a$a;->a:I

    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_c
    move v6, v9

    .line 207
    :goto_6
    invoke-static {v2, v7, v15, v6, v4}, LZ5/h;->a(IIIILj6/f;)D

    .line 208
    .line 209
    .line 210
    move-result-wide v17

    .line 211
    invoke-static {v1}, Ln6/f;->a(Li6/g;)Z

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    const-wide/high16 v19, 0x3ff0000000000000L    # 1.0

    .line 216
    .line 217
    if-eqz v1, :cond_f

    .line 218
    .line 219
    cmpl-double v9, v17, v19

    .line 220
    .line 221
    if-lez v9, :cond_d

    .line 222
    .line 223
    move-wide/from16 v21, v19

    .line 224
    .line 225
    :goto_7
    move-object/from16 v23, v12

    .line 226
    .line 227
    goto :goto_8

    .line 228
    :cond_d
    move-wide/from16 v21, v17

    .line 229
    .line 230
    goto :goto_7

    .line 231
    :goto_8
    int-to-double v11, v15

    .line 232
    int-to-double v14, v2

    .line 233
    mul-double v14, v14, v21

    .line 234
    .line 235
    sub-double/2addr v11, v14

    .line 236
    invoke-static {v11, v12}, Ljava/lang/Math;->abs(D)D

    .line 237
    .line 238
    .line 239
    move-result-wide v11

    .line 240
    cmpg-double v9, v11, v19

    .line 241
    .line 242
    if-lez v9, :cond_8

    .line 243
    .line 244
    int-to-double v11, v6

    .line 245
    int-to-double v14, v7

    .line 246
    mul-double v21, v21, v14

    .line 247
    .line 248
    sub-double v11, v11, v21

    .line 249
    .line 250
    invoke-static {v11, v12}, Ljava/lang/Math;->abs(D)D

    .line 251
    .line 252
    .line 253
    move-result-wide v11

    .line 254
    cmpg-double v6, v11, v19

    .line 255
    .line 256
    if-gtz v6, :cond_e

    .line 257
    .line 258
    goto :goto_4

    .line 259
    :cond_e
    const/4 v14, 0x1

    .line 260
    goto :goto_a

    .line 261
    :cond_f
    move-object/from16 v23, v12

    .line 262
    .line 263
    const/high16 v11, -0x80000000

    .line 264
    .line 265
    if-eq v15, v11, :cond_10

    .line 266
    .line 267
    if-ne v15, v9, :cond_11

    .line 268
    .line 269
    :cond_10
    const/4 v14, 0x1

    .line 270
    goto :goto_9

    .line 271
    :cond_11
    sub-int/2addr v15, v2

    .line 272
    invoke-static {v15}, Ljava/lang/Math;->abs(I)I

    .line 273
    .line 274
    .line 275
    move-result v12

    .line 276
    const/4 v14, 0x1

    .line 277
    if-gt v12, v14, :cond_13

    .line 278
    .line 279
    :goto_9
    if-eq v6, v11, :cond_16

    .line 280
    .line 281
    if-ne v6, v9, :cond_12

    .line 282
    .line 283
    goto/16 :goto_c

    .line 284
    .line 285
    :cond_12
    sub-int/2addr v6, v7

    .line 286
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    .line 287
    .line 288
    .line 289
    move-result v6

    .line 290
    if-gt v6, v14, :cond_13

    .line 291
    .line 292
    goto/16 :goto_c

    .line 293
    .line 294
    :cond_13
    :goto_a
    cmpg-double v6, v17, v19

    .line 295
    .line 296
    const-string v9, ")."

    .line 297
    .line 298
    const-string v11, ": Cached image\'s request size ("

    .line 299
    .line 300
    const-string v12, ", "

    .line 301
    .line 302
    if-nez v6, :cond_15

    .line 303
    .line 304
    :cond_14
    move-object/from16 v6, v23

    .line 305
    .line 306
    goto :goto_b

    .line 307
    :cond_15
    if-nez v1, :cond_14

    .line 308
    .line 309
    if-eqz v0, :cond_4

    .line 310
    .line 311
    new-instance v1, Ljava/lang/StringBuilder;

    .line 312
    .line 313
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    const-string v2, ") does not exactly match the requested size ("

    .line 332
    .line 333
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    move-object/from16 v6, v23

    .line 359
    .line 360
    const/4 v2, 0x0

    .line 361
    const/4 v3, 0x3

    .line 362
    invoke-virtual {v0, v6, v3, v1, v2}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 363
    .line 364
    .line 365
    goto/16 :goto_1

    .line 366
    .line 367
    :goto_b
    cmpl-double v1, v17, v19

    .line 368
    .line 369
    if-lez v1, :cond_16

    .line 370
    .line 371
    if-eqz v8, :cond_16

    .line 372
    .line 373
    if-eqz v0, :cond_4

    .line 374
    .line 375
    new-instance v1, Ljava/lang/StringBuilder;

    .line 376
    .line 377
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    const-string v2, ") is smaller than the requested size ("

    .line 396
    .line 397
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 410
    .line 411
    .line 412
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    const/4 v2, 0x0

    .line 423
    const/4 v3, 0x3

    .line 424
    invoke-virtual {v0, v6, v3, v1, v2}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 425
    .line 426
    .line 427
    goto/16 :goto_1

    .line 428
    .line 429
    :cond_16
    :goto_c
    move v9, v14

    .line 430
    :goto_d
    if-eqz v9, :cond_17

    .line 431
    .line 432
    return-object v5

    .line 433
    :cond_17
    const/16 v16, 0x0

    .line 434
    .line 435
    :goto_e
    return-object v16
.end method

.method public final b(Li6/g;Ljava/lang/Object;Li6/k;LX5/c;)Lg6/b$a;
    .locals 6

    .line 1
    iget-object p0, p0, Lg6/c;->a:LX5/n;

    .line 2
    .line 3
    iget-object p0, p0, LX5/n;->h:LX5/b;

    .line 4
    .line 5
    iget-object p0, p0, LX5/b;->c:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    const/4 v0, 0x0

    .line 12
    move v1, v0

    .line 13
    :goto_0
    const/4 v2, 0x0

    .line 14
    if-ge v1, p4, :cond_1

    .line 15
    .line 16
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Lkotlin/Pair;

    .line 21
    .line 22
    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Le6/b;

    .line 27
    .line 28
    invoke-virtual {v3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/lang/Class;

    .line 33
    .line 34
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-virtual {v3, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_0

    .line 43
    .line 44
    const-string v3, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>"

    .line 45
    .line 46
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v4, p2, p3}, Le6/b;->a(Ljava/lang/Object;Li6/k;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    move-object v3, v2

    .line 60
    :goto_1
    if-nez v3, :cond_2

    .line 61
    .line 62
    return-object v2

    .line 63
    :cond_2
    iget-object p0, p1, Li6/g;->y:Li6/l;

    .line 64
    .line 65
    iget-object p0, p0, Li6/l;->a:Ljava/util/Map;

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    sget-object p4, Lbi/y;->a:Lbi/y;

    .line 72
    .line 73
    if-eqz p2, :cond_3

    .line 74
    .line 75
    move-object p2, p4

    .line 76
    goto :goto_3

    .line 77
    :cond_3
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 78
    .line 79
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    :cond_4
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_5

    .line 95
    .line 96
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Ljava/util/Map$Entry;

    .line 101
    .line 102
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    check-cast v2, Li6/l$b;

    .line 107
    .line 108
    iget-object v2, v2, Li6/l$b;->b:Ljava/lang/String;

    .line 109
    .line 110
    if-eqz v2, :cond_4

    .line 111
    .line 112
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-interface {p2, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_5
    :goto_3
    iget-object p0, p1, Li6/g;->g:Ljava/util/List;

    .line 121
    .line 122
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-eqz p1, :cond_6

    .line 127
    .line 128
    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-eqz p1, :cond_6

    .line 133
    .line 134
    new-instance p0, Lg6/b$a;

    .line 135
    .line 136
    invoke-direct {p0, v3, p4}, Lg6/b$a;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 137
    .line 138
    .line 139
    return-object p0

    .line 140
    :cond_6
    invoke-static {p2}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    move-object p2, p0

    .line 145
    check-cast p2, Ljava/util/Collection;

    .line 146
    .line 147
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 148
    .line 149
    .line 150
    move-result p2

    .line 151
    if-nez p2, :cond_8

    .line 152
    .line 153
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 154
    .line 155
    .line 156
    move-result p2

    .line 157
    :goto_4
    if-ge v0, p2, :cond_7

    .line 158
    .line 159
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p4

    .line 163
    check-cast p4, Ll6/c;

    .line 164
    .line 165
    const-string v1, "coil#transformation_"

    .line 166
    .line 167
    invoke-static {v0, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {p4}, Ll6/c;->a()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p4

    .line 175
    invoke-interface {p1, v1, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    add-int/lit8 v0, v0, 0x1

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_7
    iget-object p0, p3, Li6/k;->d:Lj6/g;

    .line 182
    .line 183
    invoke-virtual {p0}, Lj6/g;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    const-string p2, "coil#transformation_size"

    .line 188
    .line 189
    invoke-interface {p1, p2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    :cond_8
    new-instance p0, Lg6/b$a;

    .line 193
    .line 194
    invoke-direct {p0, v3, p1}, Lg6/b$a;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 195
    .line 196
    .line 197
    return-object p0
.end method
