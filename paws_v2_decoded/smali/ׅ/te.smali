.class public final Lׅ/te;
.super Ljava/lang/Thread;
.source "_"


# instance fields
.field public final synthetic A:Lׅ/m22;

.field public final synthetic B:Ljava/lang/String;

.field public final synthetic X:Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;Ljava/lang/String;Lׅ/m22;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/te;->X:Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/te;->B:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/te;->A:Lׅ/m22;

    .line 6
    .line 7
    const-string p1, "scanAndBind"

    .line 8
    .line 9
    invoke-direct {p0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 36

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    sget-object v4, Lׅ/tt0;->K:[Ljava/lang/String;

    .line 4
    .line 5
    iget-object v8, v1, Lׅ/te;->X:Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;

    .line 6
    .line 7
    iget-object v9, v8, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "__DbAPI"

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/hr;

    .line 20
    .line 21
    invoke-interface {v0}, Lׅ/hr;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 22
    .line 23
    .line 24
    move-result-object v10

    .line 25
    iget v0, v8, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 26
    .line 27
    const-wide/16 v21, 0x0

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v3, -0x1

    .line 31
    if-ne v0, v3, :cond_1

    .line 32
    .line 33
    iget-wide v5, v8, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 34
    .line 35
    cmp-long v0, v5, v21

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    const-string v0, "file_type"

    .line 40
    .line 41
    filled-new-array {v0}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v13

    .line 45
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    filled-new-array {v0}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v15

    .line 53
    const-string v19, "1"

    .line 54
    .line 55
    const/16 v20, 0x0

    .line 56
    .line 57
    const/4 v11, 0x0

    .line 58
    const-string v12, "folder_files"

    .line 59
    .line 60
    const-string v14, "folder_files._id=?"

    .line 61
    .line 62
    const/16 v16, 0x0

    .line 63
    .line 64
    const/16 v17, 0x0

    .line 65
    .line 66
    const/16 v18, 0x0

    .line 67
    .line 68
    invoke-virtual/range {v10 .. v20}, Landroid/database/sqlite/SQLiteDatabase;->query(ZLjava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-eqz v5, :cond_0

    .line 79
    .line 80
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    iput v5, v8, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 85
    .line 86
    :cond_0
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 87
    .line 88
    .line 89
    :cond_1
    iget v0, v8, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 90
    .line 91
    const-string v11, "BaseTagActivity"

    .line 92
    .line 93
    if-ne v0, v3, :cond_2

    .line 94
    .line 95
    new-instance v0, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    const-string v2, "scanAndBind can\'t get filetype mPath="

    .line 98
    .line 99
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    iget-object v2, v8, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-static {v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    new-instance v0, Lׅ/Н;

    .line 115
    .line 116
    const/16 v2, 0xb

    .line 117
    .line 118
    invoke-direct {v0, v2, v1}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v9, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_2
    iget-object v12, v1, Lׅ/te;->B:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {v12}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    const-string v13, ""

    .line 132
    .line 133
    const/4 v15, 0x0

    .line 134
    if-eqz v0, :cond_10

    .line 135
    .line 136
    new-instance v3, Lׅ/ls0;

    .line 137
    .line 138
    const/4 v0, 0x4

    .line 139
    const/4 v5, 0x0

    .line 140
    invoke-direct {v3, v0, v5}, Lׅ/ls0;-><init>(IZ)V

    .line 141
    .line 142
    .line 143
    :try_start_0
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-static {v0, v12}, Lׅ/fk1;->H(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ApplicationInfo;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    if-eqz v0, :cond_3

    .line 152
    .line 153
    invoke-virtual {v8}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-virtual {v0, v5}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    iput-object v5, v3, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 162
    .line 163
    invoke-virtual {v8}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    invoke-virtual {v0, v5}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    iput-object v0, v3, Lׅ/ls0;->X:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 172
    .line 173
    goto :goto_0

    .line 174
    :catchall_0
    move-exception v0

    .line 175
    invoke-static {v11, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 176
    .line 177
    .line 178
    :cond_3
    :goto_0
    :try_start_1
    new-instance v5, Lׅ/gk1;

    .line 179
    .line 180
    invoke-direct {v5}, Lׅ/gk1;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_a

    .line 181
    .line 182
    .line 183
    :try_start_2
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {v5, v0, v12}, Lׅ/gk1;->x(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-virtual {v5, v0, v6, v2}, Lׅ/gk1;->Р(Landroid/content/Context;Landroid/net/Uri;Z)Landroid/content/ContentProviderClient;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    invoke-virtual {v5, v7, v12}, Lׅ/gk1;->K(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 200
    .line 201
    .line 202
    move-result-object v16

    .line 203
    if-eqz v16, :cond_f

    .line 204
    .line 205
    new-instance v7, Ljava/lang/StringBuilder;

    .line 206
    .line 207
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 208
    .line 209
    .line 210
    const-string v2, "com.maxmpz.audioplayer:get_dir_metadata"

    .line 211
    .line 212
    invoke-virtual/range {v16 .. v16}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v14

    .line 216
    invoke-virtual {v0, v2, v14, v15}, Landroid/content/ContentProviderClient;->call(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    if-eqz v2, :cond_9

    .line 221
    .line 222
    const-string v15, "ancestors"

    .line 223
    .line 224
    invoke-virtual {v2, v15}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v15

    .line 228
    if-eqz v15, :cond_8

    .line 229
    .line 230
    const/4 v2, 0x0

    .line 231
    :goto_1
    array-length v14, v15

    .line 232
    if-ge v2, v14, :cond_8

    .line 233
    .line 234
    aget-object v14, v15, v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 235
    .line 236
    move-object/from16 v23, v3

    .line 237
    .line 238
    :try_start_3
    invoke-static {v6, v14}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 239
    .line 240
    .line 241
    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 242
    move-object/from16 v24, v6

    .line 243
    .line 244
    const/4 v6, 0x0

    .line 245
    move-object/from16 v25, v7

    .line 246
    .line 247
    const/4 v7, 0x0

    .line 248
    move-object/from16 v26, v5

    .line 249
    .line 250
    const/4 v5, 0x0

    .line 251
    move/from16 v17, v2

    .line 252
    .line 253
    move-object/from16 v27, v10

    .line 254
    .line 255
    move-object/from16 v10, v23

    .line 256
    .line 257
    move-object v2, v0

    .line 258
    move-object/from16 v23, v9

    .line 259
    .line 260
    move-object/from16 v0, v25

    .line 261
    .line 262
    const/4 v9, 0x0

    .line 263
    :try_start_4
    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentProviderClient;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 264
    .line 265
    .line 266
    move-result-object v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 267
    if-eqz v3, :cond_6

    .line 268
    .line 269
    :try_start_5
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    if-eqz v5, :cond_6

    .line 274
    .line 275
    const/4 v5, 0x1

    .line 276
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    if-eqz v6, :cond_4

    .line 281
    .line 282
    move-object v14, v6

    .line 283
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 284
    .line 285
    .line 286
    move-result v5

    .line 287
    if-lez v5, :cond_5

    .line 288
    .line 289
    const/16 v5, 0x2f

    .line 290
    .line 291
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    goto :goto_2

    .line 295
    :catchall_1
    move-exception v0

    .line 296
    move-object v2, v0

    .line 297
    goto :goto_3

    .line 298
    :cond_5
    :goto_2
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 299
    .line 300
    .line 301
    goto :goto_6

    .line 302
    :goto_3
    :try_start_6
    invoke-interface {v3}, Landroid/database/Cursor;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 303
    .line 304
    .line 305
    goto :goto_4

    .line 306
    :catchall_2
    move-exception v0

    .line 307
    :try_start_7
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 308
    .line 309
    .line 310
    :goto_4
    throw v2

    .line 311
    :catchall_3
    move-exception v0

    .line 312
    :goto_5
    move-object v2, v0

    .line 313
    goto/16 :goto_b

    .line 314
    .line 315
    :cond_6
    :goto_6
    if-eqz v3, :cond_7

    .line 316
    .line 317
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 318
    .line 319
    .line 320
    :cond_7
    add-int/lit8 v3, v17, 0x1

    .line 321
    .line 322
    move-object v7, v0

    .line 323
    move-object v0, v2

    .line 324
    move v2, v3

    .line 325
    move-object v3, v10

    .line 326
    move-object/from16 v9, v23

    .line 327
    .line 328
    move-object/from16 v6, v24

    .line 329
    .line 330
    move-object/from16 v5, v26

    .line 331
    .line 332
    move-object/from16 v10, v27

    .line 333
    .line 334
    goto :goto_1

    .line 335
    :catchall_4
    move-exception v0

    .line 336
    move-object/from16 v26, v5

    .line 337
    .line 338
    move-object/from16 v27, v10

    .line 339
    .line 340
    move-object/from16 v10, v23

    .line 341
    .line 342
    move-object/from16 v23, v9

    .line 343
    .line 344
    const/4 v9, 0x0

    .line 345
    goto :goto_5

    .line 346
    :catchall_5
    move-exception v0

    .line 347
    move-object/from16 v26, v5

    .line 348
    .line 349
    move-object/from16 v23, v9

    .line 350
    .line 351
    move-object/from16 v27, v10

    .line 352
    .line 353
    const/4 v9, 0x0

    .line 354
    move-object v10, v3

    .line 355
    goto :goto_5

    .line 356
    :cond_8
    move-object v2, v0

    .line 357
    move-object/from16 v26, v5

    .line 358
    .line 359
    move-object v0, v7

    .line 360
    move-object/from16 v23, v9

    .line 361
    .line 362
    move-object/from16 v27, v10

    .line 363
    .line 364
    const/4 v9, 0x0

    .line 365
    move-object v10, v3

    .line 366
    goto :goto_7

    .line 367
    :cond_9
    move-object v2, v0

    .line 368
    move-object/from16 v26, v5

    .line 369
    .line 370
    move-object v0, v7

    .line 371
    move-object/from16 v23, v9

    .line 372
    .line 373
    move-object/from16 v27, v10

    .line 374
    .line 375
    const/4 v9, 0x0

    .line 376
    move-object v10, v3

    .line 377
    invoke-static {v9, v12}, Lׅ/yy1;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    invoke-static {v3}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    :goto_7
    const/4 v6, 0x0

    .line 389
    const/4 v7, 0x0

    .line 390
    const/4 v5, 0x0

    .line 391
    move-object/from16 v3, v16

    .line 392
    .line 393
    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentProviderClient;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 394
    .line 395
    .line 396
    move-result-object v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 397
    if-eqz v2, :cond_b

    .line 398
    .line 399
    :try_start_8
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 400
    .line 401
    .line 402
    move-result v3

    .line 403
    if-eqz v3, :cond_b

    .line 404
    .line 405
    const/4 v5, 0x1

    .line 406
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 410
    if-eqz v3, :cond_a

    .line 411
    .line 412
    goto :goto_9

    .line 413
    :cond_a
    move-object v3, v13

    .line 414
    goto :goto_9

    .line 415
    :catchall_6
    move-exception v0

    .line 416
    move-object v3, v0

    .line 417
    :try_start_9
    invoke-interface {v2}, Landroid/database/Cursor;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 418
    .line 419
    .line 420
    goto :goto_8

    .line 421
    :catchall_7
    move-exception v0

    .line 422
    :try_start_a
    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 423
    .line 424
    .line 425
    :goto_8
    throw v3

    .line 426
    :cond_b
    const/4 v3, 0x0

    .line 427
    :goto_9
    if-eqz v2, :cond_c

    .line 428
    .line 429
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 430
    .line 431
    .line 432
    :cond_c
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 433
    .line 434
    .line 435
    move-result v2

    .line 436
    if-eqz v2, :cond_d

    .line 437
    .line 438
    const/4 v5, 0x1

    .line 439
    invoke-static {v5, v12}, Lׅ/yy1;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    invoke-static {v2}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 448
    .line 449
    .line 450
    :cond_d
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 451
    .line 452
    .line 453
    move-result v2

    .line 454
    if-lez v2, :cond_e

    .line 455
    .line 456
    const/16 v5, 0x2f

    .line 457
    .line 458
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 459
    .line 460
    .line 461
    :cond_e
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 462
    .line 463
    .line 464
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    iput-object v0, v10, Lׅ/ls0;->x:Ljava/lang/Object;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 469
    .line 470
    goto :goto_a

    .line 471
    :cond_f
    move-object/from16 v26, v5

    .line 472
    .line 473
    move-object/from16 v23, v9

    .line 474
    .line 475
    move-object/from16 v27, v10

    .line 476
    .line 477
    const/4 v9, 0x0

    .line 478
    move-object v10, v3

    .line 479
    :goto_a
    :try_start_b
    invoke-virtual/range {v26 .. v26}, Lׅ/gk1;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 480
    .line 481
    .line 482
    goto :goto_e

    .line 483
    :catchall_8
    move-exception v0

    .line 484
    goto :goto_d

    .line 485
    :goto_b
    :try_start_c
    invoke-virtual/range {v26 .. v26}, Lׅ/gk1;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    .line 486
    .line 487
    .line 488
    goto :goto_c

    .line 489
    :catchall_9
    move-exception v0

    .line 490
    :try_start_d
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 491
    .line 492
    .line 493
    :goto_c
    throw v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 494
    :catchall_a
    move-exception v0

    .line 495
    move-object/from16 v23, v9

    .line 496
    .line 497
    move-object/from16 v27, v10

    .line 498
    .line 499
    const/4 v9, 0x0

    .line 500
    move-object v10, v3

    .line 501
    :goto_d
    invoke-static {v11, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 502
    .line 503
    .line 504
    :goto_e
    move-object v3, v10

    .line 505
    goto :goto_f

    .line 506
    :cond_10
    move-object/from16 v23, v9

    .line 507
    .line 508
    move-object/from16 v27, v10

    .line 509
    .line 510
    const/4 v9, 0x0

    .line 511
    const/4 v3, 0x0

    .line 512
    :goto_f
    iget v0, v8, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 513
    .line 514
    invoke-static {v0}, Lׅ/ww0;->k(I)Z

    .line 515
    .line 516
    .line 517
    move-result v0

    .line 518
    iget-object v2, v1, Lׅ/te;->A:Lׅ/m22;

    .line 519
    .line 520
    const/4 v4, 0x3

    .line 521
    const/4 v5, 0x2

    .line 522
    if-eqz v0, :cond_13

    .line 523
    .line 524
    const-string v34, "folder_files.total_played_times"

    .line 525
    .line 526
    const-string v35, "folder_files.played_fully_at"

    .line 527
    .line 528
    const-string v28, "folder_files._id"

    .line 529
    .line 530
    const-string v29, "folder_files.name"

    .line 531
    .line 532
    const-string v30, "name_without_number"

    .line 533
    .line 534
    const-string v31, "title_tag"

    .line 535
    .line 536
    const-string v32, "artist_tag"

    .line 537
    .line 538
    const-string v33, "album_tag"

    .line 539
    .line 540
    filled-new-array/range {v28 .. v35}, [Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v13

    .line 544
    new-instance v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 545
    .line 546
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;-><init>()V

    .line 547
    .line 548
    .line 549
    filled-new-array {v12, v12}, [Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v15

    .line 553
    const/4 v6, 0x0

    .line 554
    const-string v19, "1"

    .line 555
    .line 556
    const/16 v20, 0x0

    .line 557
    .line 558
    const/4 v11, 0x0

    .line 559
    move-object v7, v12

    .line 560
    const-string v12, "folder_files"

    .line 561
    .line 562
    const-string v14, "folder_files.name=? COLLATE NOCASE OR folder_files.url=? COLLATE NOCASE"

    .line 563
    .line 564
    const/16 v16, 0x0

    .line 565
    .line 566
    const/16 v17, 0x0

    .line 567
    .line 568
    const/16 v18, 0x0

    .line 569
    .line 570
    move-object/from16 v10, v27

    .line 571
    .line 572
    invoke-virtual/range {v10 .. v20}, Landroid/database/sqlite/SQLiteDatabase;->query(ZLjava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 573
    .line 574
    .line 575
    move-result-object v8

    .line 576
    if-eqz v8, :cond_12

    .line 577
    .line 578
    invoke-interface {v8}, Landroid/database/Cursor;->moveToFirst()Z

    .line 579
    .line 580
    .line 581
    move-result v10

    .line 582
    if-eqz v10, :cond_11

    .line 583
    .line 584
    invoke-interface {v8, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 585
    .line 586
    .line 587
    invoke-interface {v8, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v15

    .line 591
    invoke-interface {v8, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object v4

    .line 595
    iput-object v4, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 596
    .line 597
    const/4 v4, 0x4

    .line 598
    invoke-interface {v8, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v4

    .line 602
    iput-object v4, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 603
    .line 604
    const/4 v4, 0x5

    .line 605
    invoke-interface {v8, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 606
    .line 607
    .line 608
    move-result-object v4

    .line 609
    iput-object v4, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 610
    .line 611
    new-instance v4, Lׅ/ue;

    .line 612
    .line 613
    const/4 v9, 0x0

    .line 614
    invoke-direct {v4, v9}, Lׅ/ue;-><init>(I)V

    .line 615
    .line 616
    .line 617
    const/4 v9, 0x6

    .line 618
    invoke-interface {v8, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 619
    .line 620
    .line 621
    move-result v9

    .line 622
    iput v9, v4, Lׅ/ue;->А:I

    .line 623
    .line 624
    const/4 v9, 0x7

    .line 625
    invoke-interface {v8, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 626
    .line 627
    .line 628
    move-result-wide v9

    .line 629
    iput-wide v9, v4, Lׅ/ue;->B:J

    .line 630
    .line 631
    goto :goto_10

    .line 632
    :cond_11
    move-object v4, v6

    .line 633
    move-object v15, v4

    .line 634
    :goto_10
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    .line 635
    .line 636
    .line 637
    goto :goto_11

    .line 638
    :cond_12
    move-object v4, v6

    .line 639
    move-object v15, v4

    .line 640
    :goto_11
    move-object v6, v15

    .line 641
    goto/16 :goto_1d

    .line 642
    .line 643
    :cond_13
    move-object v7, v12

    .line 644
    move-object/from16 v10, v27

    .line 645
    .line 646
    const/4 v6, 0x0

    .line 647
    const-string v0, "folder_files.total_played_times"

    .line 648
    .line 649
    const-string v11, "folder_files.played_fully_at"

    .line 650
    .line 651
    const-string v12, "folder_files._id"

    .line 652
    .line 653
    filled-new-array {v12, v0, v11}, [Ljava/lang/String;

    .line 654
    .line 655
    .line 656
    move-result-object v0

    .line 657
    iget-wide v11, v8, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 658
    .line 659
    cmp-long v14, v11, v21

    .line 660
    .line 661
    if-eqz v14, :cond_14

    .line 662
    .line 663
    const/4 v14, 0x1

    .line 664
    new-array v4, v14, [Ljava/lang/String;

    .line 665
    .line 666
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v11

    .line 670
    aput-object v11, v4, v9

    .line 671
    .line 672
    const-string v11, "folder_files._id=?"

    .line 673
    .line 674
    :goto_12
    move-object v15, v4

    .line 675
    goto :goto_13

    .line 676
    :cond_14
    const/4 v14, 0x1

    .line 677
    new-array v4, v4, [Ljava/lang/String;

    .line 678
    .line 679
    invoke-static {v7}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 680
    .line 681
    .line 682
    move-result-object v11

    .line 683
    aput-object v11, v4, v9

    .line 684
    .line 685
    invoke-static {v7}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v11

    .line 689
    aput-object v11, v4, v14

    .line 690
    .line 691
    aput-object v7, v4, v5

    .line 692
    .line 693
    const-string v11, "path=? COLLATE NOCASE AND folder_files.name=? COLLATE NOCASE OR folder_files.file_path=? COLLATE NOCASE"

    .line 694
    .line 695
    goto :goto_12

    .line 696
    :goto_13
    const-string v19, "1"

    .line 697
    .line 698
    const/16 v20, 0x0

    .line 699
    .line 700
    move-object v14, v11

    .line 701
    const/16 v18, 0x1

    .line 702
    .line 703
    const/4 v11, 0x0

    .line 704
    const-string v12, "folder_files INNER JOIN folders ON folders._id=folder_files.folder_id"

    .line 705
    .line 706
    const/16 v16, 0x0

    .line 707
    .line 708
    const/16 v17, 0x0

    .line 709
    .line 710
    const/4 v4, 0x1

    .line 711
    const/16 v18, 0x0

    .line 712
    .line 713
    move-object v4, v13

    .line 714
    const/4 v6, 0x1

    .line 715
    move-object v13, v0

    .line 716
    invoke-virtual/range {v10 .. v20}, Landroid/database/sqlite/SQLiteDatabase;->query(ZLjava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 717
    .line 718
    .line 719
    move-result-object v0

    .line 720
    if-eqz v0, :cond_16

    .line 721
    .line 722
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 723
    .line 724
    .line 725
    move-result v10

    .line 726
    if-eqz v10, :cond_15

    .line 727
    .line 728
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 729
    .line 730
    .line 731
    new-instance v15, Lׅ/ue;

    .line 732
    .line 733
    const/4 v10, 0x0

    .line 734
    invoke-direct {v15, v10}, Lׅ/ue;-><init>(I)V

    .line 735
    .line 736
    .line 737
    invoke-interface {v0, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 738
    .line 739
    .line 740
    move-result v6

    .line 741
    iput v6, v15, Lׅ/ue;->А:I

    .line 742
    .line 743
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 744
    .line 745
    .line 746
    move-result-wide v10

    .line 747
    iput-wide v10, v15, Lׅ/ue;->B:J

    .line 748
    .line 749
    goto :goto_14

    .line 750
    :cond_15
    const/4 v15, 0x0

    .line 751
    :goto_14
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 752
    .line 753
    .line 754
    goto :goto_15

    .line 755
    :cond_16
    const/4 v15, 0x0

    .line 756
    :goto_15
    invoke-virtual {v8, v7, v2}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->H(Ljava/lang/String;Lׅ/m22;)Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 757
    .line 758
    .line 759
    move-result-object v0

    .line 760
    if-nez v0, :cond_17

    .line 761
    .line 762
    new-instance v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 763
    .line 764
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;-><init>()V

    .line 765
    .line 766
    .line 767
    :cond_17
    move-object v6, v0

    .line 768
    invoke-static {v7}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 769
    .line 770
    .line 771
    move-result v0

    .line 772
    if-eqz v0, :cond_1b

    .line 773
    .line 774
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 775
    .line 776
    .line 777
    move-result-object v0

    .line 778
    new-instance v8, Lׅ/gk1;

    .line 779
    .line 780
    invoke-direct {v8}, Lׅ/gk1;-><init>()V

    .line 781
    .line 782
    .line 783
    :try_start_e
    invoke-virtual {v8, v0, v7}, Lׅ/gk1;->Н(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 784
    .line 785
    .line 786
    move-result-object v26
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_c

    .line 787
    if-nez v26, :cond_18

    .line 788
    .line 789
    goto :goto_18

    .line 790
    :cond_18
    :try_start_f
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 791
    .line 792
    .line 793
    move-result-object v25

    .line 794
    sget-object v27, Lׅ/fk1;->х:[Ljava/lang/String;

    .line 795
    .line 796
    const/16 v29, 0x0

    .line 797
    .line 798
    const/16 v30, 0x0

    .line 799
    .line 800
    const/16 v28, 0x0

    .line 801
    .line 802
    invoke-virtual/range {v25 .. v30}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 803
    .line 804
    .line 805
    move-result-object v0

    .line 806
    if-eqz v0, :cond_1a

    .line 807
    .line 808
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 809
    .line 810
    .line 811
    move-result v10

    .line 812
    if-eqz v10, :cond_19

    .line 813
    .line 814
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 815
    .line 816
    .line 817
    move-result-wide v21

    .line 818
    goto :goto_16

    .line 819
    :catchall_b
    move-exception v0

    .line 820
    goto :goto_17

    .line 821
    :cond_19
    :goto_16
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_b

    .line 822
    .line 823
    .line 824
    goto :goto_18

    .line 825
    :goto_17
    :try_start_10
    const-string v9, "SAFUtilsContext"

    .line 826
    .line 827
    invoke-static {v9, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_c

    .line 828
    .line 829
    .line 830
    :cond_1a
    :goto_18
    invoke-virtual {v8}, Lׅ/gk1;->close()V

    .line 831
    .line 832
    .line 833
    goto :goto_1c

    .line 834
    :goto_19
    move-object v2, v0

    .line 835
    goto :goto_1a

    .line 836
    :catchall_c
    move-exception v0

    .line 837
    goto :goto_19

    .line 838
    :goto_1a
    :try_start_11
    invoke-virtual {v8}, Lׅ/gk1;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_d

    .line 839
    .line 840
    .line 841
    goto :goto_1b

    .line 842
    :catchall_d
    move-exception v0

    .line 843
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 844
    .line 845
    .line 846
    :goto_1b
    throw v2

    .line 847
    :cond_1b
    new-instance v0, Ljava/io/File;

    .line 848
    .line 849
    invoke-direct {v0, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 850
    .line 851
    .line 852
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 853
    .line 854
    .line 855
    move-result v4

    .line 856
    if-eqz v4, :cond_1c

    .line 857
    .line 858
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 859
    .line 860
    .line 861
    move-result-wide v21

    .line 862
    :cond_1c
    :goto_1c
    move-object v0, v6

    .line 863
    move-object v4, v15

    .line 864
    const/4 v6, 0x0

    .line 865
    :goto_1d
    if-eqz v2, :cond_20

    .line 866
    .line 867
    iget-object v8, v2, Lׅ/m22;->у:Ljava/lang/String;

    .line 868
    .line 869
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 870
    .line 871
    .line 872
    move-result v7

    .line 873
    if-eqz v7, :cond_20

    .line 874
    .line 875
    iget v7, v2, Lׅ/m22;->t:I

    .line 876
    .line 877
    if-eqz v7, :cond_20

    .line 878
    .line 879
    iget-object v7, v2, Lׅ/m22;->G:Ljava/lang/String;

    .line 880
    .line 881
    iput-object v7, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->codec:Ljava/lang/String;

    .line 882
    .line 883
    invoke-virtual {v2}, Lׅ/m22;->Н()I

    .line 884
    .line 885
    .line 886
    move-result v7

    .line 887
    iput v7, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->durationMS:I

    .line 888
    .line 889
    iget v7, v2, Lׅ/m22;->t:I

    .line 890
    .line 891
    iput v7, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->sampleRate:I

    .line 892
    .line 893
    invoke-virtual {v2}, Lׅ/m22;->K()I

    .line 894
    .line 895
    .line 896
    move-result v7

    .line 897
    add-int/lit16 v7, v7, 0x1f4

    .line 898
    .line 899
    div-int/lit16 v7, v7, 0x3e8

    .line 900
    .line 901
    iput v7, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitrate:I

    .line 902
    .line 903
    iget v7, v2, Lׅ/m22;->w:I

    .line 904
    .line 905
    iput v7, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->channels:I

    .line 906
    .line 907
    iget v7, v2, Lׅ/m22;->v:I

    .line 908
    .line 909
    iput v7, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitsPerSample:I

    .line 910
    .line 911
    iget v7, v2, Lׅ/m22;->e:I

    .line 912
    .line 913
    invoke-static {v7}, Lׅ/ww0;->k(I)Z

    .line 914
    .line 915
    .line 916
    move-result v7

    .line 917
    if-eqz v7, :cond_1f

    .line 918
    .line 919
    iget-object v7, v2, Lׅ/m22;->q:Lׅ/cy0;

    .line 920
    .line 921
    if-eqz v7, :cond_1d

    .line 922
    .line 923
    const-string v8, "stream_genre"

    .line 924
    .line 925
    invoke-virtual {v7, v8}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 926
    .line 927
    .line 928
    move-result-object v7

    .line 929
    move-object v15, v7

    .line 930
    check-cast v15, Ljava/lang/String;

    .line 931
    .line 932
    goto :goto_1e

    .line 933
    :cond_1d
    const/4 v15, 0x0

    .line 934
    :goto_1e
    iput-object v15, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 935
    .line 936
    iget-object v7, v2, Lׅ/m22;->q:Lׅ/cy0;

    .line 937
    .line 938
    if-eqz v7, :cond_1e

    .line 939
    .line 940
    const-string v8, "stream_description"

    .line 941
    .line 942
    invoke-virtual {v7, v8}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 943
    .line 944
    .line 945
    move-result-object v7

    .line 946
    move-object v15, v7

    .line 947
    check-cast v15, Ljava/lang/String;

    .line 948
    .line 949
    goto :goto_1f

    .line 950
    :cond_1e
    const/4 v15, 0x0

    .line 951
    :goto_1f
    iput-object v15, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->comment:Ljava/lang/String;

    .line 952
    .line 953
    :cond_1f
    iget v7, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 954
    .line 955
    or-int/2addr v5, v7

    .line 956
    iput v5, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 957
    .line 958
    move-object v5, v2

    .line 959
    :goto_20
    move-object v2, v0

    .line 960
    goto :goto_21

    .line 961
    :cond_20
    const/4 v5, 0x0

    .line 962
    goto :goto_20

    .line 963
    :goto_21
    new-instance v0, Lׅ/se;

    .line 964
    .line 965
    move-object v8, v3

    .line 966
    move-object v7, v4

    .line 967
    move-wide/from16 v3, v21

    .line 968
    .line 969
    invoke-direct/range {v0 .. v8}, Lׅ/se;-><init>(Lׅ/te;Lcom/maxmpz/audioplayer/scanner/TagAndMeta;JLׅ/m22;Ljava/lang/String;Lׅ/ue;Lׅ/ls0;)V

    .line 970
    .line 971
    .line 972
    move-object/from16 v1, v23

    .line 973
    .line 974
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 975
    .line 976
    .line 977
    return-void
.end method
