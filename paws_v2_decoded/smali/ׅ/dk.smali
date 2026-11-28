.class public final Lׅ/dk;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jd0;


# instance fields
.field public final synthetic В:Lׅ/gk;


# direct methods
.method public constructor <init>(Lׅ/gk;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/dk;->В:Lׅ/gk;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В(Lׅ/q90;)Lׅ/xc1;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lׅ/dk;->В:Lׅ/gk;

    .line 4
    .line 5
    iget-object v0, v2, Lׅ/gk;->K:Landroid/content/Context;

    .line 6
    .line 7
    move-object/from16 v3, p1

    .line 8
    .line 9
    iget-object v3, v3, Lׅ/q90;->X:Ljava/lang/String;

    .line 10
    .line 11
    const-string v4, "/wav"

    .line 12
    .line 13
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    const-string v5, "text/html"

    .line 18
    .line 19
    const/4 v6, 0x1

    .line 20
    sget-object v8, Lׅ/nx1;->X:Lׅ/nx1;

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    new-instance v10, Lׅ/fk;

    .line 25
    .line 26
    invoke-direct {v10, v2}, Lׅ/fk;-><init>(Lׅ/gk;)V

    .line 27
    .line 28
    .line 29
    new-instance v7, Lׅ/xc1;

    .line 30
    .line 31
    const-wide/16 v11, -0x1

    .line 32
    .line 33
    const-string v9, "audio/wave"

    .line 34
    .line 35
    invoke-direct/range {v7 .. v12}, Lׅ/xc1;-><init>(Lׅ/nx1;Ljava/lang/String;Ljava/io/InputStream;J)V

    .line 36
    .line 37
    .line 38
    iput-boolean v6, v7, Lׅ/xc1;->О:Z

    .line 39
    .line 40
    const/4 v0, 0x3

    .line 41
    iput v0, v7, Lׅ/xc1;->p:I

    .line 42
    .line 43
    iget v0, v2, Lׅ/gk;->P:I

    .line 44
    .line 45
    iput v0, v7, Lׅ/xc1;->O:I

    .line 46
    .line 47
    const-string v0, "Cache-Control"

    .line 48
    .line 49
    const-string v2, "no-store"

    .line 50
    .line 51
    iget-object v4, v7, Lׅ/xc1;->y:Lׅ/wc1;

    .line 52
    .line 53
    invoke-virtual {v4, v0, v2}, Lׅ/wc1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    const-string v0, "Access-Control-Allow-Origin"

    .line 57
    .line 58
    const-string v2, "*"

    .line 59
    .line 60
    invoke-virtual {v4, v0, v2}, Lׅ/wc1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    goto/16 :goto_6

    .line 64
    .line 65
    :cond_0
    const-string v4, "/aa/"

    .line 66
    .line 67
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    const-string v13, ""

    .line 72
    .line 73
    const-string v14, "CcWebServer"

    .line 74
    .line 75
    const/4 v7, 0x0

    .line 76
    const/4 v9, 0x4

    .line 77
    if-eqz v4, :cond_6

    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-le v4, v9, :cond_6

    .line 84
    .line 85
    invoke-virtual {v3, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v4, "uri="

    .line 90
    .line 91
    const/16 v9, 0x3f

    .line 92
    .line 93
    invoke-virtual {v0, v9}, Ljava/lang/String;->indexOf(I)I

    .line 94
    .line 95
    .line 96
    move-result v9

    .line 97
    const/4 v10, -0x1

    .line 98
    if-eq v9, v10, :cond_1

    .line 99
    .line 100
    invoke-virtual {v0, v7, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    :cond_1
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 105
    .line 106
    .line 107
    move-result v9

    .line 108
    if-eqz v9, :cond_2

    .line 109
    .line 110
    const-string v2, "createAAResponse !subUri="

    .line 111
    .line 112
    invoke-static {v2, v0, v14}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    goto/16 :goto_5

    .line 116
    .line 117
    :cond_2
    sget-object v9, Lׅ/y61;->B:Landroid/net/Uri;

    .line 118
    .line 119
    invoke-virtual {v9}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    invoke-virtual {v9, v0}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    new-array v0, v6, [I

    .line 132
    .line 133
    :try_start_0
    iget-object v10, v2, Lׅ/gk;->О:Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;

    .line 134
    .line 135
    invoke-virtual {v10, v9, v0, v6}, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->А(Landroid/net/Uri;[IZ)Landroid/os/ParcelFileDescriptor;

    .line 136
    .line 137
    .line 138
    move-result-object v6
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 139
    if-eqz v6, :cond_4

    .line 140
    .line 141
    :try_start_1
    aget v0, v0, v7

    .line 142
    .line 143
    new-instance v10, Lׅ/ek;

    .line 144
    .line 145
    invoke-virtual {v6}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    invoke-direct {v10, v7, v6}, Lׅ/ek;-><init>(Ljava/io/FileDescriptor;Landroid/os/ParcelFileDescriptor;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 150
    .line 151
    .line 152
    if-lez v0, :cond_3

    .line 153
    .line 154
    move-object v7, v9

    .line 155
    :try_start_2
    const-string v9, "image/jpeg"
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 156
    .line 157
    int-to-long v11, v0

    .line 158
    move-object/from16 v16, v7

    .line 159
    .line 160
    :try_start_3
    new-instance v7, Lׅ/xc1;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 161
    .line 162
    move-object/from16 v15, v16

    .line 163
    .line 164
    :try_start_4
    invoke-direct/range {v7 .. v12}, Lׅ/xc1;-><init>(Lׅ/nx1;Ljava/lang/String;Ljava/io/InputStream;J)V

    .line 165
    .line 166
    .line 167
    :goto_0
    move-object v15, v7

    .line 168
    goto :goto_2

    .line 169
    :catchall_0
    move-exception v0

    .line 170
    move-object/from16 v15, v16

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :catchall_1
    move-exception v0

    .line 174
    move-object v15, v7

    .line 175
    goto :goto_1

    .line 176
    :cond_3
    move-object v15, v9

    .line 177
    const-string v9, "image/jpeg"

    .line 178
    .line 179
    new-instance v7, Lׅ/xc1;

    .line 180
    .line 181
    const-wide/16 v11, -0x1

    .line 182
    .line 183
    invoke-direct/range {v7 .. v12}, Lׅ/xc1;-><init>(Lׅ/nx1;Ljava/lang/String;Ljava/io/InputStream;J)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 184
    .line 185
    .line 186
    goto :goto_0

    .line 187
    :catchall_2
    move-exception v0

    .line 188
    goto :goto_1

    .line 189
    :catchall_3
    move-exception v0

    .line 190
    move-object v15, v9

    .line 191
    const/4 v10, 0x0

    .line 192
    :goto_1
    :try_start_5
    new-instance v7, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    invoke-static {v14, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 205
    .line 206
    .line 207
    invoke-static {v10}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v6}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 211
    .line 212
    .line 213
    throw v0
    :try_end_5
    .catch Ljava/io/FileNotFoundException; {:try_start_5 .. :try_end_5} :catch_0

    .line 214
    :catch_0
    nop

    .line 215
    :cond_4
    const/4 v15, 0x0

    .line 216
    :goto_2
    if-nez v15, :cond_5

    .line 217
    .line 218
    iget-object v0, v2, Lׅ/gk;->p:Ljava/lang/String;

    .line 219
    .line 220
    if-eqz v0, :cond_5

    .line 221
    .line 222
    sget-object v0, Lׅ/nx1;->x:Lׅ/nx1;

    .line 223
    .line 224
    invoke-static {v0, v5, v13}, Lׅ/xc1;->А(Lׅ/nx1;Ljava/lang/String;Ljava/lang/String;)Lׅ/xc1;

    .line 225
    .line 226
    .line 227
    move-result-object v15

    .line 228
    iget-object v0, v2, Lׅ/gk;->p:Ljava/lang/String;

    .line 229
    .line 230
    iget-object v2, v15, Lׅ/xc1;->y:Lׅ/wc1;

    .line 231
    .line 232
    const-string v4, "Location"

    .line 233
    .line 234
    invoke-virtual {v2, v4, v0}, Lׅ/wc1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    :cond_5
    move-object v7, v15

    .line 238
    goto/16 :goto_6

    .line 239
    .line 240
    :cond_6
    const-string v2, "/cc/"

    .line 241
    .line 242
    invoke-virtual {v3, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    const-string v4, "image/png"

    .line 247
    .line 248
    if-eqz v2, :cond_7

    .line 249
    .line 250
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-le v2, v9, :cond_7

    .line 255
    .line 256
    invoke-virtual {v3, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    new-instance v6, Ljava/lang/StringBuilder;

    .line 261
    .line 262
    const-string v7, "cc/"

    .line 263
    .line 264
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    const-string v7, ".."

    .line 268
    .line 269
    invoke-virtual {v2, v7, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    :try_start_6
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v0}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-virtual {v0, v2}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 289
    .line 290
    .line 291
    move-result-object v10

    .line 292
    new-instance v7, Lׅ/xc1;

    .line 293
    .line 294
    const-wide/16 v11, -0x1

    .line 295
    .line 296
    move-object v9, v4

    .line 297
    invoke-direct/range {v7 .. v12}, Lׅ/xc1;-><init>(Lׅ/nx1;Ljava/lang/String;Ljava/io/InputStream;J)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 298
    .line 299
    .line 300
    goto :goto_6

    .line 301
    :catchall_4
    move-exception v0

    .line 302
    invoke-static {v14, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 303
    .line 304
    .line 305
    goto :goto_5

    .line 306
    :cond_7
    move-object v9, v4

    .line 307
    const-string v2, "/res/drawable/"

    .line 308
    .line 309
    invoke-virtual {v3, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 310
    .line 311
    .line 312
    move-result v2

    .line 313
    if-eqz v2, :cond_9

    .line 314
    .line 315
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    const/16 v4, 0xe

    .line 320
    .line 321
    if-le v2, v4, :cond_9

    .line 322
    .line 323
    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    const/16 v10, 0x2f

    .line 332
    .line 333
    const/16 v11, 0x5f

    .line 334
    .line 335
    invoke-virtual {v2, v10, v11}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    :try_start_7
    const-string v10, "@"

    .line 340
    .line 341
    invoke-virtual {v2, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 342
    .line 343
    .line 344
    move-result v10
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 345
    if-eqz v10, :cond_8

    .line 346
    .line 347
    :try_start_8
    invoke-virtual {v2, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    const/16 v2, 0xa

    .line 352
    .line 353
    invoke-static {v0, v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 354
    .line 355
    .line 356
    move-result v7
    :try_end_8
    .catch Ljava/lang/NumberFormatException; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 357
    goto :goto_3

    .line 358
    :catchall_5
    move-exception v0

    .line 359
    goto :goto_4

    .line 360
    :catch_1
    move-exception v0

    .line 361
    :try_start_9
    invoke-static {v14, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 362
    .line 363
    .line 364
    goto :goto_3

    .line 365
    :cond_8
    const-string v6, "drawable"

    .line 366
    .line 367
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    check-cast v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 372
    .line 373
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Х()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    invoke-virtual {v4, v2, v6, v0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 378
    .line 379
    .line 380
    move-result v7

    .line 381
    :goto_3
    if-eqz v7, :cond_9

    .line 382
    .line 383
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 384
    .line 385
    .line 386
    move-result-object v10

    .line 387
    new-instance v7, Lׅ/xc1;

    .line 388
    .line 389
    const-wide/16 v11, -0x1

    .line 390
    .line 391
    invoke-direct/range {v7 .. v12}, Lׅ/xc1;-><init>(Lׅ/nx1;Ljava/lang/String;Ljava/io/InputStream;J)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 392
    .line 393
    .line 394
    goto :goto_6

    .line 395
    :goto_4
    invoke-static {v14, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 396
    .line 397
    .line 398
    :cond_9
    :goto_5
    const/4 v7, 0x0

    .line 399
    :goto_6
    if-nez v7, :cond_a

    .line 400
    .line 401
    new-instance v0, Ljava/lang/StringBuilder;

    .line 402
    .line 403
    const-string v2, "Invalid Request uriPath="

    .line 404
    .line 405
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    invoke-static {v8, v5, v0}, Lׅ/xc1;->А(Lׅ/nx1;Ljava/lang/String;Ljava/lang/String;)Lׅ/xc1;

    .line 416
    .line 417
    .line 418
    move-result-object v7

    .line 419
    sget-object v0, Lׅ/nx1;->K:Lׅ/nx1;

    .line 420
    .line 421
    iput-object v0, v7, Lׅ/xc1;->B:Lׅ/nx1;

    .line 422
    .line 423
    :cond_a
    return-object v7
.end method
