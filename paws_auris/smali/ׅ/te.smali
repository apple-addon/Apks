.class public final Lׅ/te;
.super Ljava/lang/Thread;
.source "_"


# instance fields
.field public final synthetic A:Lׅ/z22;

.field public final synthetic B:Ljava/lang/String;

.field public final synthetic X:Lcom/auris/audioplayer/dialogs/BaseTagActivity;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/dialogs/BaseTagActivity;Ljava/lang/String;Lׅ/z22;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/te;->X:Lcom/auris/audioplayer/dialogs/BaseTagActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/te;->B:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/te;->A:Lׅ/z22;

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
    sget-object v4, Lׅ/yu0;->K:[Ljava/lang/String;

    .line 4
    .line 5
    iget-object v8, v1, Lׅ/te;->X:Lcom/auris/audioplayer/dialogs/BaseTagActivity;

    .line 6
    .line 7
    iget-object v9, v8, Lcom/auris/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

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
    check-cast v0, Lׅ/qs;

    .line 20
    .line 21
    invoke-interface {v0}, Lׅ/qs;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 22
    .line 23
    .line 24
    move-result-object v10

    .line 25
    iget v0, v8, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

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
    iget-wide v5, v8, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->h:J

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
    iput v5, v8, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 85
    .line 86
    :cond_0
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 87
    .line 88
    .line 89
    :cond_1
    iget v0, v8, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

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
    iget-object v2, v8, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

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
    const/16 v2, 0x9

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
    invoke-static {v12}, Lׅ/rl1;->e(Ljava/lang/String;)Z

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
    new-instance v3, Lׅ/ft0;

    .line 137
    .line 138
    const/4 v0, 0x4

    .line 139
    const/4 v5, 0x0

    .line 140
    invoke-direct {v3, v0, v5}, Lׅ/ft0;-><init>(IZ)V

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
    invoke-static {v0, v12}, Lׅ/rl1;->О(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ApplicationInfo;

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
    iput-object v5, v3, Lׅ/ft0;->A:Ljava/lang/Object;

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
    iput-object v0, v3, Lׅ/ft0;->X:Ljava/lang/Object;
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
    new-instance v5, Lׅ/sl1;

    .line 179
    .line 180
    invoke-direct {v5}, Lׅ/sl1;-><init>()V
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
    invoke-virtual {v5, v0, v12}, Lׅ/sl1;->X(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-virtual {v5, v0, v6, v2}, Lׅ/sl1;->Н(Landroid/content/Context;Landroid/net/Uri;Z)Landroid/content/ContentProviderClient;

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
    invoke-virtual {v5, v7, v12}, Lׅ/sl1;->у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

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
    const-string v2, "com.auris.audioplayer:get_dir_metadata"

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
    invoke-static {v9, v12}, Lׅ/n12;->y(ILjava/lang/String;)Ljava/lang/String;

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
    invoke-static {v3}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    invoke-static {v5, v12}, Lׅ/n12;->y(ILjava/lang/String;)Ljava/lang/String;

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
    iput-object v0, v10, Lׅ/ft0;->x:Ljava/lang/Object;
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
    invoke-virtual/range {v26 .. v26}, Lׅ/sl1;->close()V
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
    invoke-virtual/range {v26 .. v26}, Lׅ/sl1;->close()V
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
    iget v0, v8, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 513
    .line 514
    invoke-static {v0}, Lׅ/u31;->g(I)Z

    .line 515
    .line 516
    .line 517
    move-result v0

    .line 518
    const/4 v2, 0x3

    .line 519
    const/4 v4, 0x2

    .line 520
    if-eqz v0, :cond_13

    .line 521
    .line 522
    const-string v34, "folder_files.total_played_times"

    .line 523
    .line 524
    const-string v35, "folder_files.played_fully_at"

    .line 525
    .line 526
    const-string v28, "folder_files._id"

    .line 527
    .line 528
    const-string v29, "folder_files.name"

    .line 529
    .line 530
    const-string v30, "name_without_number"

    .line 531
    .line 532
    const-string v31, "title_tag"

    .line 533
    .line 534
    const-string v32, "artist_tag"

    .line 535
    .line 536
    const-string v33, "album_tag"

    .line 537
    .line 538
    filled-new-array/range {v28 .. v35}, [Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v13

    .line 542
    new-instance v0, Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 543
    .line 544
    invoke-direct {v0}, Lcom/auris/audioplayer/scanner/TagAndMeta;-><init>()V

    .line 545
    .line 546
    .line 547
    filled-new-array {v12, v12}, [Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v15

    .line 551
    const/4 v5, 0x0

    .line 552
    const-string v19, "1"

    .line 553
    .line 554
    const/16 v20, 0x0

    .line 555
    .line 556
    const/4 v11, 0x0

    .line 557
    move-object v6, v12

    .line 558
    const-string v12, "folder_files"

    .line 559
    .line 560
    const-string v14, "folder_files.name=? COLLATE NOCASE OR folder_files.url=? COLLATE NOCASE"

    .line 561
    .line 562
    const/16 v16, 0x0

    .line 563
    .line 564
    const/16 v17, 0x0

    .line 565
    .line 566
    const/16 v18, 0x0

    .line 567
    .line 568
    move-object/from16 v10, v27

    .line 569
    .line 570
    invoke-virtual/range {v10 .. v20}, Landroid/database/sqlite/SQLiteDatabase;->query(ZLjava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 571
    .line 572
    .line 573
    move-result-object v7

    .line 574
    if-eqz v7, :cond_12

    .line 575
    .line 576
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    .line 577
    .line 578
    .line 579
    move-result v8

    .line 580
    if-eqz v8, :cond_11

    .line 581
    .line 582
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 583
    .line 584
    .line 585
    invoke-interface {v7, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v15

    .line 589
    invoke-interface {v7, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v2

    .line 593
    iput-object v2, v0, Lcom/auris/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 594
    .line 595
    const/4 v2, 0x4

    .line 596
    invoke-interface {v7, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v2

    .line 600
    iput-object v2, v0, Lcom/auris/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 601
    .line 602
    const/4 v2, 0x5

    .line 603
    invoke-interface {v7, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v2

    .line 607
    iput-object v2, v0, Lcom/auris/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 608
    .line 609
    new-instance v2, Lׅ/ue;

    .line 610
    .line 611
    const/4 v8, 0x0

    .line 612
    invoke-direct {v2, v8}, Lׅ/ue;-><init>(I)V

    .line 613
    .line 614
    .line 615
    const/4 v8, 0x6

    .line 616
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 617
    .line 618
    .line 619
    move-result v8

    .line 620
    iput v8, v2, Lׅ/ue;->А:I

    .line 621
    .line 622
    const/4 v8, 0x7

    .line 623
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 624
    .line 625
    .line 626
    move-result-wide v8

    .line 627
    iput-wide v8, v2, Lׅ/ue;->B:J

    .line 628
    .line 629
    goto :goto_10

    .line 630
    :cond_11
    move-object v2, v5

    .line 631
    move-object v15, v2

    .line 632
    :goto_10
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 633
    .line 634
    .line 635
    goto :goto_11

    .line 636
    :cond_12
    move-object v2, v5

    .line 637
    move-object v15, v2

    .line 638
    :goto_11
    move-object v7, v2

    .line 639
    move-object v2, v0

    .line 640
    goto/16 :goto_1e

    .line 641
    .line 642
    :cond_13
    move-object v6, v12

    .line 643
    move-object/from16 v10, v27

    .line 644
    .line 645
    const/4 v5, 0x0

    .line 646
    const-string v0, "folder_files.total_played_times"

    .line 647
    .line 648
    const-string v7, "folder_files.played_fully_at"

    .line 649
    .line 650
    const-string v11, "folder_files._id"

    .line 651
    .line 652
    filled-new-array {v11, v0, v7}, [Ljava/lang/String;

    .line 653
    .line 654
    .line 655
    move-result-object v0

    .line 656
    iget-wide v11, v8, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 657
    .line 658
    cmp-long v7, v11, v21

    .line 659
    .line 660
    if-eqz v7, :cond_14

    .line 661
    .line 662
    const/4 v7, 0x1

    .line 663
    new-array v14, v7, [Ljava/lang/String;

    .line 664
    .line 665
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v11

    .line 669
    aput-object v11, v14, v9

    .line 670
    .line 671
    const-string v11, "folder_files._id=?"

    .line 672
    .line 673
    :goto_12
    move-object v15, v14

    .line 674
    move-object v14, v11

    .line 675
    goto :goto_13

    .line 676
    :cond_14
    const/4 v7, 0x1

    .line 677
    new-array v14, v2, [Ljava/lang/String;

    .line 678
    .line 679
    invoke-static {v6}, Lׅ/uh;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 680
    .line 681
    .line 682
    move-result-object v11

    .line 683
    aput-object v11, v14, v9

    .line 684
    .line 685
    invoke-static {v6}, Lׅ/uh;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v11

    .line 689
    aput-object v11, v14, v7

    .line 690
    .line 691
    aput-object v6, v14, v4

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
    const/4 v11, 0x0

    .line 701
    const-string v12, "folder_files INNER JOIN folders ON folders._id=folder_files.folder_id"

    .line 702
    .line 703
    const/16 v16, 0x0

    .line 704
    .line 705
    const/16 v17, 0x0

    .line 706
    .line 707
    const/16 v18, 0x0

    .line 708
    .line 709
    move-object v7, v13

    .line 710
    const/4 v2, 0x1

    .line 711
    move-object v13, v0

    .line 712
    const/4 v0, 0x3

    .line 713
    invoke-virtual/range {v10 .. v20}, Landroid/database/sqlite/SQLiteDatabase;->query(ZLjava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 714
    .line 715
    .line 716
    move-result-object v10

    .line 717
    if-eqz v10, :cond_16

    .line 718
    .line 719
    invoke-interface {v10}, Landroid/database/Cursor;->moveToFirst()Z

    .line 720
    .line 721
    .line 722
    move-result v11

    .line 723
    if-eqz v11, :cond_15

    .line 724
    .line 725
    invoke-interface {v10, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 726
    .line 727
    .line 728
    new-instance v15, Lׅ/ue;

    .line 729
    .line 730
    const/4 v11, 0x0

    .line 731
    invoke-direct {v15, v11}, Lׅ/ue;-><init>(I)V

    .line 732
    .line 733
    .line 734
    invoke-interface {v10, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 735
    .line 736
    .line 737
    move-result v2

    .line 738
    iput v2, v15, Lׅ/ue;->А:I

    .line 739
    .line 740
    invoke-interface {v10, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 741
    .line 742
    .line 743
    move-result-wide v11

    .line 744
    iput-wide v11, v15, Lׅ/ue;->B:J

    .line 745
    .line 746
    goto :goto_14

    .line 747
    :cond_15
    move-object v15, v5

    .line 748
    :goto_14
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 749
    .line 750
    .line 751
    goto :goto_15

    .line 752
    :cond_16
    move-object v15, v5

    .line 753
    :goto_15
    new-instance v2, Lcom/auris/audioplayer/scanner/TagReader;

    .line 754
    .line 755
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 756
    .line 757
    .line 758
    move-result-object v10

    .line 759
    invoke-direct {v2, v10}, Lcom/auris/audioplayer/scanner/TagReader;-><init>(Landroid/content/Context;)V

    .line 760
    .line 761
    .line 762
    :try_start_e
    iget v10, v8, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 763
    .line 764
    iget v11, v8, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->k:I

    .line 765
    .line 766
    or-int/lit16 v11, v11, 0x37f

    .line 767
    .line 768
    invoke-virtual {v2, v6, v10, v11}, Lcom/auris/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

    .line 769
    .line 770
    .line 771
    move-result v10

    .line 772
    if-lez v10, :cond_17

    .line 773
    .line 774
    and-int/2addr v0, v10

    .line 775
    if-eqz v0, :cond_17

    .line 776
    .line 777
    iget-object v0, v2, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 778
    .line 779
    invoke-virtual {v0}, Lcom/auris/audioplayer/scanner/TagAndMeta;->copyAndReset()Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 780
    .line 781
    .line 782
    move-result-object v0

    .line 783
    iget v10, v0, Lcom/auris/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    .line 784
    .line 785
    iput v10, v8, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_b

    .line 786
    .line 787
    goto :goto_16

    .line 788
    :catchall_b
    move-exception v0

    .line 789
    move-object v1, v0

    .line 790
    goto/16 :goto_20

    .line 791
    .line 792
    :cond_17
    move-object v0, v5

    .line 793
    :goto_16
    invoke-virtual {v2}, Lcom/auris/audioplayer/scanner/TagReader;->close()V

    .line 794
    .line 795
    .line 796
    if-nez v0, :cond_18

    .line 797
    .line 798
    new-instance v0, Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 799
    .line 800
    invoke-direct {v0}, Lcom/auris/audioplayer/scanner/TagAndMeta;-><init>()V

    .line 801
    .line 802
    .line 803
    :cond_18
    move-object v2, v0

    .line 804
    invoke-static {v6}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 805
    .line 806
    .line 807
    move-result v0

    .line 808
    if-eqz v0, :cond_1c

    .line 809
    .line 810
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 811
    .line 812
    .line 813
    move-result-object v0

    .line 814
    new-instance v8, Lׅ/sl1;

    .line 815
    .line 816
    invoke-direct {v8}, Lׅ/sl1;-><init>()V

    .line 817
    .line 818
    .line 819
    :try_start_f
    invoke-virtual {v8, v0, v6}, Lׅ/sl1;->К(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 820
    .line 821
    .line 822
    move-result-object v25
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_d

    .line 823
    if-nez v25, :cond_19

    .line 824
    .line 825
    goto :goto_19

    .line 826
    :cond_19
    :try_start_10
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 827
    .line 828
    .line 829
    move-result-object v24

    .line 830
    sget-object v26, Lׅ/rl1;->х:[Ljava/lang/String;

    .line 831
    .line 832
    const/16 v28, 0x0

    .line 833
    .line 834
    const/16 v29, 0x0

    .line 835
    .line 836
    const/16 v27, 0x0

    .line 837
    .line 838
    invoke-virtual/range {v24 .. v29}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 839
    .line 840
    .line 841
    move-result-object v0

    .line 842
    if-eqz v0, :cond_1b

    .line 843
    .line 844
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 845
    .line 846
    .line 847
    move-result v10

    .line 848
    if-eqz v10, :cond_1a

    .line 849
    .line 850
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 851
    .line 852
    .line 853
    move-result-wide v21

    .line 854
    goto :goto_17

    .line 855
    :catchall_c
    move-exception v0

    .line 856
    goto :goto_18

    .line 857
    :cond_1a
    :goto_17
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_c

    .line 858
    .line 859
    .line 860
    goto :goto_19

    .line 861
    :goto_18
    :try_start_11
    const-string v9, "SAFUtilsContext"

    .line 862
    .line 863
    invoke-static {v9, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_d

    .line 864
    .line 865
    .line 866
    :cond_1b
    :goto_19
    invoke-virtual {v8}, Lׅ/sl1;->close()V

    .line 867
    .line 868
    .line 869
    goto :goto_1d

    .line 870
    :goto_1a
    move-object v2, v0

    .line 871
    goto :goto_1b

    .line 872
    :catchall_d
    move-exception v0

    .line 873
    goto :goto_1a

    .line 874
    :goto_1b
    :try_start_12
    invoke-virtual {v8}, Lׅ/sl1;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_e

    .line 875
    .line 876
    .line 877
    goto :goto_1c

    .line 878
    :catchall_e
    move-exception v0

    .line 879
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 880
    .line 881
    .line 882
    :goto_1c
    throw v2

    .line 883
    :cond_1c
    new-instance v0, Ljava/io/File;

    .line 884
    .line 885
    invoke-direct {v0, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 886
    .line 887
    .line 888
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 889
    .line 890
    .line 891
    move-result v7

    .line 892
    if-eqz v7, :cond_1d

    .line 893
    .line 894
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 895
    .line 896
    .line 897
    move-result-wide v21

    .line 898
    :cond_1d
    :goto_1d
    move-object v7, v15

    .line 899
    move-object v15, v5

    .line 900
    :goto_1e
    iget-object v0, v1, Lׅ/te;->A:Lׅ/z22;

    .line 901
    .line 902
    if-eqz v0, :cond_21

    .line 903
    .line 904
    iget-object v8, v0, Lׅ/z22;->у:Ljava/lang/String;

    .line 905
    .line 906
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 907
    .line 908
    .line 909
    move-result v6

    .line 910
    if-eqz v6, :cond_21

    .line 911
    .line 912
    iget v6, v0, Lׅ/z22;->s:I

    .line 913
    .line 914
    if-eqz v6, :cond_21

    .line 915
    .line 916
    iget-object v6, v0, Lׅ/z22;->F:Ljava/lang/String;

    .line 917
    .line 918
    iput-object v6, v2, Lcom/auris/audioplayer/scanner/TagAndMeta;->codec:Ljava/lang/String;

    .line 919
    .line 920
    invoke-virtual {v0}, Lׅ/z22;->Н()I

    .line 921
    .line 922
    .line 923
    move-result v6

    .line 924
    iput v6, v2, Lcom/auris/audioplayer/scanner/TagAndMeta;->durationMS:I

    .line 925
    .line 926
    iget v6, v0, Lׅ/z22;->s:I

    .line 927
    .line 928
    iput v6, v2, Lcom/auris/audioplayer/scanner/TagAndMeta;->sampleRate:I

    .line 929
    .line 930
    invoke-virtual {v0}, Lׅ/z22;->K()I

    .line 931
    .line 932
    .line 933
    move-result v6

    .line 934
    add-int/lit16 v6, v6, 0x1f4

    .line 935
    .line 936
    div-int/lit16 v6, v6, 0x3e8

    .line 937
    .line 938
    iput v6, v2, Lcom/auris/audioplayer/scanner/TagAndMeta;->bitrate:I

    .line 939
    .line 940
    iget v6, v0, Lׅ/z22;->v:I

    .line 941
    .line 942
    iput v6, v2, Lcom/auris/audioplayer/scanner/TagAndMeta;->channels:I

    .line 943
    .line 944
    iget v6, v0, Lׅ/z22;->u:I

    .line 945
    .line 946
    iput v6, v2, Lcom/auris/audioplayer/scanner/TagAndMeta;->bitsPerSample:I

    .line 947
    .line 948
    iget v6, v0, Lׅ/z22;->d:I

    .line 949
    .line 950
    invoke-static {v6}, Lׅ/u31;->g(I)Z

    .line 951
    .line 952
    .line 953
    move-result v6

    .line 954
    if-eqz v6, :cond_20

    .line 955
    .line 956
    iget-object v6, v0, Lׅ/z22;->n:Lׅ/iz0;

    .line 957
    .line 958
    if-eqz v6, :cond_1e

    .line 959
    .line 960
    const-string v8, "stream_genre"

    .line 961
    .line 962
    invoke-virtual {v6, v8}, Lׅ/iz0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 963
    .line 964
    .line 965
    move-result-object v6

    .line 966
    check-cast v6, Ljava/lang/String;

    .line 967
    .line 968
    goto :goto_1f

    .line 969
    :cond_1e
    move-object v6, v5

    .line 970
    :goto_1f
    iput-object v6, v2, Lcom/auris/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 971
    .line 972
    iget-object v6, v0, Lׅ/z22;->n:Lׅ/iz0;

    .line 973
    .line 974
    if-eqz v6, :cond_1f

    .line 975
    .line 976
    const-string v5, "stream_description"

    .line 977
    .line 978
    invoke-virtual {v6, v5}, Lׅ/iz0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 979
    .line 980
    .line 981
    move-result-object v5

    .line 982
    check-cast v5, Ljava/lang/String;

    .line 983
    .line 984
    :cond_1f
    iput-object v5, v2, Lcom/auris/audioplayer/scanner/TagAndMeta;->comment:Ljava/lang/String;

    .line 985
    .line 986
    :cond_20
    iget v5, v2, Lcom/auris/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 987
    .line 988
    or-int/2addr v4, v5

    .line 989
    iput v4, v2, Lcom/auris/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 990
    .line 991
    move-object v5, v0

    .line 992
    :cond_21
    new-instance v0, Lׅ/se;

    .line 993
    .line 994
    move-object v8, v3

    .line 995
    move-object v6, v15

    .line 996
    move-wide/from16 v3, v21

    .line 997
    .line 998
    invoke-direct/range {v0 .. v8}, Lׅ/se;-><init>(Lׅ/te;Lcom/auris/audioplayer/scanner/TagAndMeta;JLׅ/z22;Ljava/lang/String;Lׅ/ue;Lׅ/ft0;)V

    .line 999
    .line 1000
    .line 1001
    move-object/from16 v1, v23

    .line 1002
    .line 1003
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1004
    .line 1005
    .line 1006
    return-void

    .line 1007
    :goto_20
    :try_start_13
    invoke-virtual {v2}, Lcom/auris/audioplayer/scanner/TagReader;->close()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_f

    .line 1008
    .line 1009
    .line 1010
    goto :goto_21

    .line 1011
    :catchall_f
    move-exception v0

    .line 1012
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1013
    .line 1014
    .line 1015
    :goto_21
    throw v1
.end method
