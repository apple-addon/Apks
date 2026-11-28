.class public Lׅ/nc;
.super Lׅ/ez0;
.source "_"


# instance fields
.field public final H:Ljava/lang/Object;

.field public final synthetic K:I

.field public final Р:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/rest/RestProvider;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/nc;->K:I

    .line 6
    invoke-direct {p0}, Lׅ/ez0;-><init>()V

    iput-object p1, p0, Lׅ/nc;->H:Ljava/lang/Object;

    .line 7
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->B()Lׅ/bf1;

    move-result-object p1

    iput-object p1, p0, Lׅ/nc;->Р:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/df1;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, Lׅ/nc;->K:I

    .line 3
    invoke-direct {p0}, Lׅ/ez0;-><init>()V

    .line 4
    iput-object p1, p0, Lׅ/nc;->H:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, Lׅ/nc;->Р:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/maxmpz/widget/MsgBusSubscriber;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/nc;->K:I

    iput-object p1, p0, Lׅ/nc;->Р:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/nc;->H:Ljava/lang/Object;

    invoke-direct {p0}, Lׅ/ez0;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, Lׅ/nc;->K:I

    iput-object p1, p0, Lׅ/nc;->H:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/nc;->Р:Ljava/lang/Object;

    invoke-direct {p0}, Lׅ/ez0;-><init>()V

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Object;)Z
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/nc;->K:I

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    const-string v6, ""

    .line 9
    .line 10
    const/4 v7, 0x2

    .line 11
    iget-object v8, v1, Lׅ/nc;->H:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v9, v1, Lׅ/nc;->Р:Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v10, 0x0

    .line 16
    const/4 v11, 0x1

    .line 17
    packed-switch v0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    move-object/from16 v0, p1

    .line 21
    .line 22
    check-cast v0, Lׅ/kl0;

    .line 23
    .line 24
    check-cast v9, Lׅ/lr1;

    .line 25
    .line 26
    invoke-virtual {v0}, Lׅ/kl0;->А()Landroid/database/Cursor;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    invoke-interface {v0, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 43
    .line 44
    .line 45
    move-result-wide v4

    .line 46
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 47
    .line 48
    .line 49
    move-result-wide v12

    .line 50
    iget-object v6, v9, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 51
    .line 52
    iget-object v9, v9, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 53
    .line 54
    const v14, 0x7f08028b

    .line 55
    .line 56
    .line 57
    invoke-virtual {v6, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    const v14, 0x7f080527

    .line 62
    .line 63
    .line 64
    invoke-virtual {v9, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v14

    .line 68
    const v15, 0x7f0809d7

    .line 69
    .line 70
    .line 71
    invoke-virtual {v9, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v15

    .line 75
    const/16 v16, 0x1

    .line 76
    .line 77
    const v11, 0x7f0803b6

    .line 78
    .line 79
    .line 80
    invoke-virtual {v9, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    new-instance v11, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    new-array v3, v7, [Ljava/lang/Object;

    .line 94
    .line 95
    aput-object v6, v3, v10

    .line 96
    .line 97
    aput-object v2, v3, v16

    .line 98
    .line 99
    invoke-static {v9, v3}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v2, ", "

    .line 107
    .line 108
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    new-array v6, v7, [Ljava/lang/Object;

    .line 116
    .line 117
    aput-object v14, v6, v10

    .line 118
    .line 119
    aput-object v3, v6, v16

    .line 120
    .line 121
    invoke-static {v9, v6}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    new-array v3, v7, [Ljava/lang/Object;

    .line 136
    .line 137
    aput-object v15, v3, v10

    .line 138
    .line 139
    aput-object v2, v3, v16

    .line 140
    .line 141
    invoke-static {v9, v3}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    goto :goto_0

    .line 153
    :cond_0
    const/16 v16, 0x1

    .line 154
    .line 155
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_1
    const/16 v16, 0x1

    .line 160
    .line 161
    :goto_1
    check-cast v8, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 162
    .line 163
    invoke-virtual {v8, v6}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 164
    .line 165
    .line 166
    return v16

    .line 167
    :pswitch_0
    const/16 v16, 0x1

    .line 168
    .line 169
    move-object/from16 v11, p1

    .line 170
    .line 171
    check-cast v11, Lׅ/qn1;

    .line 172
    .line 173
    check-cast v8, Lׅ/yq;

    .line 174
    .line 175
    iget-object v0, v8, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 176
    .line 177
    iget-object v12, v11, Lׅ/qn1;->X:Landroid/net/Uri;

    .line 178
    .line 179
    iget-object v13, v11, Lׅ/qn1;->В:[Ljava/lang/String;

    .line 180
    .line 181
    const/16 v22, 0x0

    .line 182
    .line 183
    const/16 v23, 0x0

    .line 184
    .line 185
    const/16 v20, 0x0

    .line 186
    .line 187
    const/16 v21, 0x0

    .line 188
    .line 189
    move-object/from16 v17, v0

    .line 190
    .line 191
    move-object/from16 v18, v12

    .line 192
    .line 193
    move-object/from16 v19, v13

    .line 194
    .line 195
    invoke-virtual/range {v17 .. v23}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iput-object v0, v11, Lׅ/qn1;->B:Landroid/database/Cursor;

    .line 200
    .line 201
    if-eqz v0, :cond_2

    .line 202
    .line 203
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 204
    .line 205
    .line 206
    :cond_2
    iget-object v0, v11, Lׅ/qn1;->Х:Lׅ/gf1;

    .line 207
    .line 208
    iget-object v12, v11, Lׅ/qn1;->х:Landroid/net/Uri;

    .line 209
    .line 210
    if-eqz v12, :cond_6

    .line 211
    .line 212
    if-eqz v0, :cond_6

    .line 213
    .line 214
    iget-object v8, v8, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 215
    .line 216
    invoke-interface {v0}, Lׅ/rg1;->U()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v13

    .line 220
    invoke-interface {v0}, Lׅ/rg1;->e()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    filled-new-array {v13, v0}, [Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v19

    .line 228
    const/16 v22, 0x0

    .line 229
    .line 230
    const/16 v23, 0x0

    .line 231
    .line 232
    const/16 v20, 0x0

    .line 233
    .line 234
    const/16 v21, 0x0

    .line 235
    .line 236
    move-object/from16 v17, v8

    .line 237
    .line 238
    move-object/from16 v18, v12

    .line 239
    .line 240
    invoke-virtual/range {v17 .. v23}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 241
    .line 242
    .line 243
    move-result-object v8

    .line 244
    if-eqz v8, :cond_4

    .line 245
    .line 246
    :try_start_0
    invoke-interface {v8}, Landroid/database/Cursor;->moveToFirst()Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-eqz v0, :cond_4

    .line 251
    .line 252
    invoke-interface {v8, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 253
    .line 254
    .line 255
    move-result-wide v12

    .line 256
    const/4 v14, 0x1

    .line 257
    invoke-interface {v8, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    cmp-long v14, v12, v4

    .line 262
    .line 263
    if-eqz v14, :cond_4

    .line 264
    .line 265
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 266
    .line 267
    .line 268
    move-result v14

    .line 269
    if-eqz v14, :cond_3

    .line 270
    .line 271
    goto :goto_2

    .line 272
    :cond_3
    iget-object v14, v11, Lׅ/qn1;->Х:Lׅ/gf1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 273
    .line 274
    goto :goto_5

    .line 275
    :catchall_0
    move-exception v0

    .line 276
    move-object v2, v0

    .line 277
    goto :goto_3

    .line 278
    :cond_4
    :goto_2
    move-wide v12, v4

    .line 279
    const/4 v0, 0x0

    .line 280
    const/4 v14, 0x0

    .line 281
    goto :goto_5

    .line 282
    :goto_3
    :try_start_1
    invoke-interface {v8}, Landroid/database/Cursor;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 283
    .line 284
    .line 285
    goto :goto_4

    .line 286
    :catchall_1
    move-exception v0

    .line 287
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 288
    .line 289
    .line 290
    :goto_4
    throw v2

    .line 291
    :goto_5
    if-eqz v8, :cond_5

    .line 292
    .line 293
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    .line 294
    .line 295
    .line 296
    :cond_5
    move-object v8, v0

    .line 297
    goto :goto_6

    .line 298
    :cond_6
    move-wide v12, v4

    .line 299
    const/4 v8, 0x0

    .line 300
    const/4 v14, 0x0

    .line 301
    :goto_6
    iget-object v0, v11, Lׅ/qn1;->B:Landroid/database/Cursor;

    .line 302
    .line 303
    if-eqz v0, :cond_c

    .line 304
    .line 305
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 306
    .line 307
    .line 308
    move-result v15

    .line 309
    if-eqz v15, :cond_b

    .line 310
    .line 311
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 312
    .line 313
    .line 314
    move-result-wide v4

    .line 315
    const/4 v2, 0x1

    .line 316
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v15

    .line 320
    const/4 v2, 0x7

    .line 321
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 322
    .line 323
    .line 324
    move-result v2

    .line 325
    const/4 v3, 0x3

    .line 326
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 327
    .line 328
    .line 329
    move-result-wide v18

    .line 330
    const/4 v3, 0x4

    .line 331
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 332
    .line 333
    .line 334
    move-result-wide v20

    .line 335
    const-wide/16 v22, 0x3e8

    .line 336
    .line 337
    cmp-long v3, v18, v22

    .line 338
    .line 339
    if-eqz v3, :cond_7

    .line 340
    .line 341
    const/4 v3, 0x5

    .line 342
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    goto :goto_7

    .line 347
    :cond_7
    const/4 v3, 0x0

    .line 348
    :goto_7
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v7

    .line 352
    invoke-static {v2}, Lׅ/ww0;->k(I)Z

    .line 353
    .line 354
    .line 355
    move-result v18

    .line 356
    const/4 v10, 0x6

    .line 357
    if-eqz v18, :cond_9

    .line 358
    .line 359
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v10

    .line 363
    move/from16 p1, v2

    .line 364
    .line 365
    sget-object v2, Lׅ/a20;->g:Lׅ/mt1;

    .line 366
    .line 367
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 368
    .line 369
    if-eqz v2, :cond_8

    .line 370
    .line 371
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    if-nez v2, :cond_8

    .line 376
    .line 377
    invoke-static {v10}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 378
    .line 379
    .line 380
    move-result v2

    .line 381
    if-nez v2, :cond_8

    .line 382
    .line 383
    :goto_8
    move/from16 v2, p1

    .line 384
    .line 385
    goto :goto_a

    .line 386
    :cond_8
    const/16 v2, 0x8

    .line 387
    .line 388
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v7

    .line 392
    move/from16 v2, p1

    .line 393
    .line 394
    const/4 v3, 0x0

    .line 395
    :goto_9
    const/4 v10, 0x0

    .line 396
    goto :goto_a

    .line 397
    :cond_9
    move/from16 p1, v2

    .line 398
    .line 399
    cmp-long v2, v20, v22

    .line 400
    .line 401
    if-eqz v2, :cond_a

    .line 402
    .line 403
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v10

    .line 407
    goto :goto_8

    .line 408
    :cond_a
    move/from16 v2, p1

    .line 409
    .line 410
    goto :goto_9

    .line 411
    :cond_b
    const/4 v3, 0x0

    .line 412
    const/4 v7, 0x0

    .line 413
    const/4 v10, 0x0

    .line 414
    const/4 v15, 0x0

    .line 415
    :goto_a
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 416
    .line 417
    .line 418
    goto :goto_b

    .line 419
    :cond_c
    const/4 v3, 0x0

    .line 420
    const/4 v7, 0x0

    .line 421
    const/4 v10, 0x0

    .line 422
    const/4 v15, 0x0

    .line 423
    :goto_b
    if-eqz v15, :cond_18

    .line 424
    .line 425
    invoke-static {v2}, Lׅ/ww0;->k(I)Z

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    if-nez v0, :cond_18

    .line 430
    .line 431
    move-object/from16 p1, v3

    .line 432
    .line 433
    new-instance v3, Lׅ/gk1;

    .line 434
    .line 435
    invoke-direct {v3}, Lׅ/gk1;-><init>()V

    .line 436
    .line 437
    .line 438
    move-object/from16 v18, v7

    .line 439
    .line 440
    new-instance v7, Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 441
    .line 442
    check-cast v9, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 443
    .line 444
    invoke-virtual {v9}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    move-object/from16 v20, v10

    .line 449
    .line 450
    iget-object v10, v9, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->j:Lׅ/vg;

    .line 451
    .line 452
    invoke-direct {v7, v0, v3}, Lcom/maxmpz/audioplayer/scanner/TagReader;-><init>(Landroid/content/Context;Lׅ/gk1;)V

    .line 453
    .line 454
    .line 455
    :try_start_2
    invoke-static {v15}, Lׅ/ww0;->O(Ljava/lang/String;)I

    .line 456
    .line 457
    .line 458
    move-result v0

    .line 459
    const/16 v1, 0x30f

    .line 460
    .line 461
    invoke-virtual {v7, v15, v0, v1}, Lcom/maxmpz/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

    .line 462
    .line 463
    .line 464
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 465
    const-string v1, "image/png"

    .line 466
    .line 467
    move-wide/from16 v21, v12

    .line 468
    .line 469
    const-string v12, "x"

    .line 470
    .line 471
    const-string v13, "\n"

    .line 472
    .line 473
    if-lez v0, :cond_f

    .line 474
    .line 475
    const/16 v16, 0x1

    .line 476
    .line 477
    and-int/lit8 v0, v0, 0x1

    .line 478
    .line 479
    if-eqz v0, :cond_f

    .line 480
    .line 481
    move-object/from16 v23, v14

    .line 482
    .line 483
    :try_start_3
    iget-object v14, v7, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 484
    .line 485
    invoke-virtual {v14}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->hasAA()Z

    .line 486
    .line 487
    .line 488
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 489
    if-eqz v0, :cond_e

    .line 490
    .line 491
    :try_start_4
    invoke-virtual {v14, v10}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->getAABitmapAndClean(Lׅ/vg;)Landroid/graphics/Bitmap;

    .line 492
    .line 493
    .line 494
    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 495
    move-object/from16 v24, v7

    .line 496
    .line 497
    if-nez v0, :cond_d

    .line 498
    .line 499
    :try_start_5
    new-instance v7, Ljava/lang/StringBuilder;

    .line 500
    .line 501
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 502
    .line 503
    .line 504
    move-object/from16 v25, v14

    .line 505
    .line 506
    const v14, 0x7f0803e3

    .line 507
    .line 508
    .line 509
    :try_start_6
    invoke-virtual {v9, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v14

    .line 513
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 514
    .line 515
    .line 516
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 517
    .line 518
    .line 519
    const v14, 0x7f080243

    .line 520
    .line 521
    .line 522
    invoke-virtual {v9, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v14

    .line 526
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 527
    .line 528
    .line 529
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v7

    .line 533
    goto :goto_e

    .line 534
    :catchall_2
    move-exception v0

    .line 535
    :goto_c
    move-object v1, v0

    .line 536
    goto/16 :goto_1a

    .line 537
    .line 538
    :catch_0
    move-exception v0

    .line 539
    goto :goto_f

    .line 540
    :catch_1
    move-exception v0

    .line 541
    :goto_d
    move-object/from16 v25, v14

    .line 542
    .line 543
    goto :goto_f

    .line 544
    :cond_d
    move-object/from16 v25, v14

    .line 545
    .line 546
    new-instance v7, Ljava/lang/StringBuilder;

    .line 547
    .line 548
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 549
    .line 550
    .line 551
    iget-object v14, v10, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 552
    .line 553
    iget v14, v14, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 554
    .line 555
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 559
    .line 560
    .line 561
    iget-object v14, v10, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 562
    .line 563
    iget v14, v14, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 564
    .line 565
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 566
    .line 567
    .line 568
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 569
    .line 570
    .line 571
    const v14, 0x7f080243

    .line 572
    .line 573
    .line 574
    invoke-virtual {v9, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v14

    .line 578
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 579
    .line 580
    .line 581
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 582
    .line 583
    .line 584
    move-result-object v7

    .line 585
    const/4 v14, 0x0

    .line 586
    invoke-virtual {v0, v14}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 587
    .line 588
    .line 589
    :goto_e
    iput-object v0, v11, Lׅ/qn1;->P:Landroid/graphics/Bitmap;

    .line 590
    .line 591
    iput-object v7, v11, Lׅ/qn1;->р:Ljava/lang/String;

    .line 592
    .line 593
    iget-object v0, v10, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 594
    .line 595
    iget-object v0, v0, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 596
    .line 597
    invoke-static {v1, v0}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 598
    .line 599
    .line 600
    move-result v0

    .line 601
    iput-boolean v0, v11, Lׅ/qn1;->p:Z
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 602
    .line 603
    goto :goto_10

    .line 604
    :catchall_3
    move-exception v0

    .line 605
    move-object/from16 v24, v7

    .line 606
    .line 607
    goto :goto_c

    .line 608
    :catch_2
    move-exception v0

    .line 609
    move-object/from16 v24, v7

    .line 610
    .line 611
    goto :goto_d

    .line 612
    :goto_f
    :try_start_7
    const-string v7, "SelectAlbumArtActivity"

    .line 613
    .line 614
    invoke-static {v7, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 615
    .line 616
    .line 617
    goto :goto_10

    .line 618
    :cond_e
    move-object/from16 v24, v7

    .line 619
    .line 620
    move-object/from16 v25, v14

    .line 621
    .line 622
    :goto_10
    move-object/from16 v14, v25

    .line 623
    .line 624
    goto :goto_11

    .line 625
    :cond_f
    move-object/from16 v24, v7

    .line 626
    .line 627
    move-object/from16 v23, v14

    .line 628
    .line 629
    const/4 v14, 0x0

    .line 630
    :goto_11
    if-eqz v14, :cond_10

    .line 631
    .line 632
    iget-object v0, v14, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 633
    .line 634
    goto :goto_12

    .line 635
    :cond_10
    const/4 v0, 0x0

    .line 636
    :goto_12
    new-instance v6, Lׅ/d12;

    .line 637
    .line 638
    new-instance v7, Lׅ/gk1;

    .line 639
    .line 640
    invoke-direct {v7}, Lׅ/gk1;-><init>()V

    .line 641
    .line 642
    .line 643
    invoke-direct {v6, v9, v7}, Lׅ/d12;-><init>(Landroid/content/Context;Lׅ/gk1;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 644
    .line 645
    .line 646
    :try_start_8
    new-instance v7, Ljava/lang/StringBuilder;

    .line 647
    .line 648
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 649
    .line 650
    .line 651
    invoke-static {v15, v0, v6, v7}, Lׅ/s;->m(Ljava/lang/String;Ljava/lang/String;Lׅ/d12;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 652
    .line 653
    .line 654
    move-result-object v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 655
    :try_start_9
    invoke-virtual {v6}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->close()V

    .line 656
    .line 657
    .line 658
    if-eqz v0, :cond_11

    .line 659
    .line 660
    invoke-static {v9, v0, v10, v3}, Lׅ/s21;->r(Landroid/content/Context;Ljava/lang/String;Lׅ/vg;Lׅ/gk1;)Landroid/graphics/Bitmap;

    .line 661
    .line 662
    .line 663
    move-result-object v0

    .line 664
    if-eqz v0, :cond_11

    .line 665
    .line 666
    new-instance v3, Ljava/lang/StringBuilder;

    .line 667
    .line 668
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 669
    .line 670
    .line 671
    iget-object v6, v10, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 672
    .line 673
    iget v6, v6, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 674
    .line 675
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 676
    .line 677
    .line 678
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 679
    .line 680
    .line 681
    iget-object v6, v10, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 682
    .line 683
    iget v6, v6, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 684
    .line 685
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 686
    .line 687
    .line 688
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 689
    .line 690
    .line 691
    const v6, 0x7f080347

    .line 692
    .line 693
    .line 694
    invoke-virtual {v9, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 695
    .line 696
    .line 697
    move-result-object v6

    .line 698
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 699
    .line 700
    .line 701
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 702
    .line 703
    .line 704
    move-result-object v3

    .line 705
    iput-object v0, v11, Lׅ/qn1;->О:Landroid/graphics/Bitmap;

    .line 706
    .line 707
    iput-object v3, v11, Lׅ/qn1;->O:Ljava/lang/String;

    .line 708
    .line 709
    iget-object v0, v10, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 710
    .line 711
    iget-object v0, v0, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 712
    .line 713
    invoke-static {v1, v0}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 714
    .line 715
    .line 716
    move-result v0

    .line 717
    iput-boolean v0, v11, Lׅ/qn1;->о:Z

    .line 718
    .line 719
    :cond_11
    if-eqz v14, :cond_12

    .line 720
    .line 721
    invoke-virtual {v14}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->copyAndReset()Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 722
    .line 723
    .line 724
    move-result-object v3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 725
    invoke-virtual/range {v24 .. v24}, Lcom/maxmpz/audioplayer/scanner/TagReader;->close()V

    .line 726
    .line 727
    .line 728
    goto :goto_13

    .line 729
    :cond_12
    invoke-virtual/range {v24 .. v24}, Lcom/maxmpz/audioplayer/scanner/TagReader;->close()V

    .line 730
    .line 731
    .line 732
    const/4 v3, 0x0

    .line 733
    :goto_13
    if-eqz v3, :cond_16

    .line 734
    .line 735
    :try_start_a
    iget v0, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 736
    .line 737
    const/16 v16, 0x1

    .line 738
    .line 739
    and-int/lit8 v0, v0, 0x1

    .line 740
    .line 741
    if-eqz v0, :cond_16

    .line 742
    .line 743
    invoke-static/range {p1 .. p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 744
    .line 745
    .line 746
    move-result v0

    .line 747
    if-eqz v0, :cond_13

    .line 748
    .line 749
    iget-object v0, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 750
    .line 751
    goto :goto_14

    .line 752
    :catchall_4
    move-exception v0

    .line 753
    move-object v1, v0

    .line 754
    goto :goto_16

    .line 755
    :cond_13
    move-object/from16 v0, p1

    .line 756
    .line 757
    :goto_14
    invoke-static/range {v20 .. v20}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 758
    .line 759
    .line 760
    move-result v1

    .line 761
    if-eqz v1, :cond_14

    .line 762
    .line 763
    iget-object v10, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 764
    .line 765
    goto :goto_15

    .line 766
    :cond_14
    move-object/from16 v10, v20

    .line 767
    .line 768
    :goto_15
    invoke-static/range {v18 .. v18}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 769
    .line 770
    .line 771
    move-result v1

    .line 772
    if-eqz v1, :cond_15

    .line 773
    .line 774
    iget-object v7, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 775
    .line 776
    goto :goto_18

    .line 777
    :cond_15
    move-object/from16 v7, v18

    .line 778
    .line 779
    goto :goto_18

    .line 780
    :goto_16
    :try_start_b
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 781
    .line 782
    .line 783
    goto :goto_17

    .line 784
    :catchall_5
    move-exception v0

    .line 785
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 786
    .line 787
    .line 788
    :goto_17
    throw v1

    .line 789
    :cond_16
    move-object/from16 v0, p1

    .line 790
    .line 791
    move-object/from16 v7, v18

    .line 792
    .line 793
    move-object/from16 v10, v20

    .line 794
    .line 795
    :goto_18
    if-eqz v3, :cond_17

    .line 796
    .line 797
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->close()V

    .line 798
    .line 799
    .line 800
    :cond_17
    move-object v3, v0

    .line 801
    goto :goto_1c

    .line 802
    :catchall_6
    move-exception v0

    .line 803
    move-object v1, v0

    .line 804
    :try_start_c
    invoke-virtual {v6}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 805
    .line 806
    .line 807
    goto :goto_19

    .line 808
    :catchall_7
    move-exception v0

    .line 809
    :try_start_d
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 810
    .line 811
    .line 812
    :goto_19
    throw v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 813
    :goto_1a
    :try_start_e
    invoke-virtual/range {v24 .. v24}, Lcom/maxmpz/audioplayer/scanner/TagReader;->close()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_8

    .line 814
    .line 815
    .line 816
    goto :goto_1b

    .line 817
    :catchall_8
    move-exception v0

    .line 818
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 819
    .line 820
    .line 821
    :goto_1b
    throw v1

    .line 822
    :cond_18
    move-object/from16 p1, v3

    .line 823
    .line 824
    move-object/from16 v18, v7

    .line 825
    .line 826
    move-object/from16 v20, v10

    .line 827
    .line 828
    move-wide/from16 v21, v12

    .line 829
    .line 830
    move-object/from16 v23, v14

    .line 831
    .line 832
    move-object/from16 v3, p1

    .line 833
    .line 834
    move-object/from16 v7, v18

    .line 835
    .line 836
    move-object/from16 v10, v20

    .line 837
    .line 838
    :goto_1c
    iput-wide v4, v11, Lׅ/qn1;->А:J

    .line 839
    .line 840
    iput-object v15, v11, Lׅ/qn1;->x:Ljava/lang/String;

    .line 841
    .line 842
    iput v2, v11, Lׅ/qn1;->y:I

    .line 843
    .line 844
    iput-object v7, v11, Lׅ/qn1;->у:Ljava/lang/String;

    .line 845
    .line 846
    iput-object v3, v11, Lׅ/qn1;->К:Ljava/lang/String;

    .line 847
    .line 848
    iput-object v10, v11, Lׅ/qn1;->K:Ljava/lang/String;

    .line 849
    .line 850
    iput-object v8, v11, Lׅ/qn1;->Н:Ljava/lang/String;

    .line 851
    .line 852
    move-object/from16 v14, v23

    .line 853
    .line 854
    iput-object v14, v11, Lׅ/qn1;->H:Lׅ/gf1;

    .line 855
    .line 856
    move-wide/from16 v4, v21

    .line 857
    .line 858
    iput-wide v4, v11, Lׅ/qn1;->Р:J

    .line 859
    .line 860
    const/16 v16, 0x1

    .line 861
    .line 862
    return v16

    .line 863
    :pswitch_1
    move-object/from16 v0, p1

    .line 864
    .line 865
    check-cast v0, Lׅ/in1;

    .line 866
    .line 867
    check-cast v8, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 868
    .line 869
    invoke-virtual {v8}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 870
    .line 871
    .line 872
    move-result-object v1

    .line 873
    if-nez v1, :cond_1a

    .line 874
    .line 875
    new-instance v1, Ljava/lang/StringBuilder;

    .line 876
    .line 877
    const-string v2, "doOperation no DB cursor args="

    .line 878
    .line 879
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 880
    .line 881
    .line 882
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 883
    .line 884
    .line 885
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 886
    .line 887
    .line 888
    move-result-object v0

    .line 889
    const-string v1, "SearchListForUriChain"

    .line 890
    .line 891
    invoke-static {v1, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 892
    .line 893
    .line 894
    :cond_19
    :goto_1d
    const/16 v16, 0x1

    .line 895
    .line 896
    goto :goto_1e

    .line 897
    :cond_1a
    check-cast v9, Lׅ/df1;

    .line 898
    .line 899
    invoke-virtual {v8}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 900
    .line 901
    .line 902
    move-result-object v3

    .line 903
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 904
    .line 905
    .line 906
    invoke-interface {v9, v3, v1, v0}, Lׅ/df1;->A0(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/in1;)Landroid/database/Cursor;

    .line 907
    .line 908
    .line 909
    move-result-object v1

    .line 910
    if-nez v1, :cond_1b

    .line 911
    .line 912
    goto :goto_1d

    .line 913
    :cond_1b
    iput-object v1, v0, Lׅ/kl0;->А:Landroid/database/Cursor;

    .line 914
    .line 915
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 916
    .line 917
    .line 918
    iget-boolean v1, v0, Lׅ/kl0;->Х:Z

    .line 919
    .line 920
    if-nez v1, :cond_19

    .line 921
    .line 922
    iput v2, v0, Lׅ/kl0;->Р:I

    .line 923
    .line 924
    iput-wide v4, v0, Lׅ/kl0;->H:J

    .line 925
    .line 926
    goto :goto_1d

    .line 927
    :goto_1e
    return v16

    .line 928
    :pswitch_2
    move-object/from16 v1, p1

    .line 929
    .line 930
    check-cast v1, Lׅ/t71;

    .line 931
    .line 932
    iget-wide v2, v1, Lׅ/t71;->В:J

    .line 933
    .line 934
    const-wide/16 v4, -0x1

    .line 935
    .line 936
    cmp-long v0, v2, v4

    .line 937
    .line 938
    if-eqz v0, :cond_1c

    .line 939
    .line 940
    const-string v2, "PresetHelper"

    .line 941
    .line 942
    check-cast v8, Lׅ/yq;

    .line 943
    .line 944
    iget-object v0, v8, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 945
    .line 946
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 947
    .line 948
    .line 949
    move-result-object v0

    .line 950
    const-string v3, "SELECT name FROM eq_presets WHERE _id=?"

    .line 951
    .line 952
    iget-wide v4, v1, Lׅ/t71;->В:J

    .line 953
    .line 954
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 955
    .line 956
    .line 957
    move-result-object v4

    .line 958
    filled-new-array {v4}, [Ljava/lang/String;

    .line 959
    .line 960
    .line 961
    move-result-object v4

    .line 962
    :try_start_f
    invoke-static {v0, v2, v3, v4}, Lׅ/i2;->K(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v3
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    .line 966
    goto :goto_1f

    .line 967
    :catchall_9
    move-exception v0

    .line 968
    invoke-static {v2, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 969
    .line 970
    .line 971
    const/4 v3, 0x0

    .line 972
    :goto_1f
    iput-object v3, v1, Lׅ/t71;->B:Ljava/lang/String;

    .line 973
    .line 974
    :cond_1c
    check-cast v9, Landroid/content/Context;

    .line 975
    .line 976
    const v0, 0x7f0d015c

    .line 977
    .line 978
    .line 979
    invoke-static {v9, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 980
    .line 981
    .line 982
    move-result-object v0

    .line 983
    new-instance v2, Lׅ/kp;

    .line 984
    .line 985
    iget-object v1, v1, Lׅ/t71;->B:Ljava/lang/String;

    .line 986
    .line 987
    invoke-static {}, Ljava/text/DateFormat;->getDateTimeInstance()Ljava/text/DateFormat;

    .line 988
    .line 989
    .line 990
    move-result-object v3

    .line 991
    new-instance v4, Ljava/util/Date;

    .line 992
    .line 993
    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    .line 994
    .line 995
    .line 996
    invoke-virtual {v3, v4}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 997
    .line 998
    .line 999
    move-result-object v3

    .line 1000
    sget-object v4, Lׅ/fe1;->x:[Ljava/lang/String;

    .line 1001
    .line 1002
    const/16 v19, 0x0

    .line 1003
    .line 1004
    aget-object v4, v4, v19

    .line 1005
    .line 1006
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1007
    .line 1008
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1009
    .line 1010
    .line 1011
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1012
    .line 1013
    .line 1014
    const-string v1, " ["

    .line 1015
    .line 1016
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1017
    .line 1018
    .line 1019
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1020
    .line 1021
    .line 1022
    const-string v1, "]."

    .line 1023
    .line 1024
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1025
    .line 1026
    .line 1027
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1028
    .line 1029
    .line 1030
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v1

    .line 1034
    const-string v3, "application/json"

    .line 1035
    .line 1036
    invoke-direct {v2, v1, v3}, Lׅ/kp;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 1037
    .line 1038
    .line 1039
    const v1, 0x7f0d03e7

    .line 1040
    .line 1041
    .line 1042
    const/4 v14, 0x0

    .line 1043
    invoke-interface {v0, v1, v14, v14, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1044
    .line 1045
    .line 1046
    const/16 v16, 0x1

    .line 1047
    .line 1048
    return v16

    .line 1049
    :pswitch_3
    move-object/from16 v0, p1

    .line 1050
    .line 1051
    check-cast v0, Lׅ/kl0;

    .line 1052
    .line 1053
    check-cast v8, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;

    .line 1054
    .line 1055
    if-eqz v0, :cond_1f

    .line 1056
    .line 1057
    sget v1, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->T0:I

    .line 1058
    .line 1059
    invoke-virtual {v8}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->a2()Z

    .line 1060
    .line 1061
    .line 1062
    move-result v1

    .line 1063
    if-eqz v1, :cond_1f

    .line 1064
    .line 1065
    iget-object v0, v0, Lׅ/kl0;->p:[Ljava/lang/String;

    .line 1066
    .line 1067
    if-eqz v0, :cond_1f

    .line 1068
    .line 1069
    array-length v1, v0

    .line 1070
    if-nez v1, :cond_1d

    .line 1071
    .line 1072
    goto :goto_20

    .line 1073
    :cond_1d
    const/16 v19, 0x0

    .line 1074
    .line 1075
    aget-object v0, v0, v19

    .line 1076
    .line 1077
    invoke-static {v0}, Lcom/maxmpz/utils/ParseUtils;->х(Ljava/lang/String;)J

    .line 1078
    .line 1079
    .line 1080
    move-result-wide v0

    .line 1081
    iput-wide v0, v8, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Q0:J

    .line 1082
    .line 1083
    iget-boolean v2, v8, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->H0:Z

    .line 1084
    .line 1085
    if-nez v2, :cond_1f

    .line 1086
    .line 1087
    cmp-long v2, v0, v4

    .line 1088
    .line 1089
    if-eqz v2, :cond_1f

    .line 1090
    .line 1091
    new-instance v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 1092
    .line 1093
    check-cast v9, Landroid/content/Context;

    .line 1094
    .line 1095
    instance-of v1, v9, Landroid/app/Application;

    .line 1096
    .line 1097
    if-nez v1, :cond_1e

    .line 1098
    .line 1099
    invoke-virtual {v9}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v9

    .line 1103
    :cond_1e
    const-string v1, "RestLibrary"

    .line 1104
    .line 1105
    invoke-virtual {v9, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v1

    .line 1109
    check-cast v1, Lׅ/bf1;

    .line 1110
    .line 1111
    if-eqz v1, :cond_20

    .line 1112
    .line 1113
    invoke-virtual {v1}, Lׅ/bf1;->getAllTracks()Lׅ/md1;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v1

    .line 1117
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v1

    .line 1121
    iget-wide v2, v8, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Q0:J

    .line 1122
    .line 1123
    invoke-direct {v0, v1, v2, v3}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;J)V

    .line 1124
    .line 1125
    .line 1126
    iput-object v0, v8, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->G0:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 1127
    .line 1128
    :cond_1f
    :goto_20
    const/16 v16, 0x1

    .line 1129
    .line 1130
    goto :goto_21

    .line 1131
    :cond_20
    new-instance v0, Ljava/lang/AssertionError;

    .line 1132
    .line 1133
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 1134
    .line 1135
    .line 1136
    throw v0

    .line 1137
    :goto_21
    return v16

    .line 1138
    :pswitch_4
    move-object/from16 v0, p1

    .line 1139
    .line 1140
    check-cast v0, Lׅ/al0;

    .line 1141
    .line 1142
    check-cast v9, Landroid/widget/CheckBox;

    .line 1143
    .line 1144
    check-cast v8, Landroid/widget/CheckBox;

    .line 1145
    .line 1146
    if-eqz v0, :cond_21

    .line 1147
    .line 1148
    iget-object v1, v0, Lׅ/al0;->В:Lׅ/dg1;

    .line 1149
    .line 1150
    if-eqz v1, :cond_21

    .line 1151
    .line 1152
    iget-boolean v1, v1, Lׅ/dg1;->А:Z

    .line 1153
    .line 1154
    invoke-virtual {v8, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 1155
    .line 1156
    .line 1157
    invoke-virtual {v8}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 1158
    .line 1159
    .line 1160
    iget-object v0, v0, Lׅ/al0;->В:Lׅ/dg1;

    .line 1161
    .line 1162
    iget-boolean v0, v0, Lׅ/dg1;->A:Z

    .line 1163
    .line 1164
    invoke-virtual {v9, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 1165
    .line 1166
    .line 1167
    invoke-virtual {v9}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 1168
    .line 1169
    .line 1170
    :cond_21
    const/16 v16, 0x1

    .line 1171
    .line 1172
    return v16

    .line 1173
    :pswitch_5
    const/16 v16, 0x1

    .line 1174
    .line 1175
    move-object/from16 v0, p1

    .line 1176
    .line 1177
    check-cast v0, Lׅ/kl0;

    .line 1178
    .line 1179
    move-object/from16 v1, p0

    .line 1180
    .line 1181
    invoke-virtual {v1, v0}, Lׅ/nc;->у(Lׅ/kl0;)Z

    .line 1182
    .line 1183
    .line 1184
    return v16

    .line 1185
    :pswitch_6
    move-object/from16 v0, p1

    .line 1186
    .line 1187
    check-cast v0, Lׅ/qc;

    .line 1188
    .line 1189
    check-cast v9, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;

    .line 1190
    .line 1191
    const/4 v14, 0x0

    .line 1192
    invoke-virtual {v9, v14}, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->p(Z)Landroid/net/Uri;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v18

    .line 1196
    check-cast v8, Lׅ/yq;

    .line 1197
    .line 1198
    iget-object v2, v8, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 1199
    .line 1200
    invoke-virtual {v9}, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->H()[Ljava/lang/String;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v19

    .line 1204
    invoke-virtual {v9}, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->P()Ljava/lang/String;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v20

    .line 1208
    invoke-virtual {v9, v0}, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->Р(Lׅ/qc;)[Ljava/lang/String;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v21

    .line 1212
    const/16 v22, 0x0

    .line 1213
    .line 1214
    const/16 v23, 0x0

    .line 1215
    .line 1216
    move-object/from16 v17, v2

    .line 1217
    .line 1218
    invoke-virtual/range {v17 .. v23}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v2

    .line 1222
    iput-object v2, v0, Lׅ/qc;->B:Landroid/database/Cursor;

    .line 1223
    .line 1224
    const/16 v16, 0x1

    .line 1225
    .line 1226
    return v16

    .line 1227
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public К(Lׅ/kl0;)V
    .locals 7

    .line 1
    :try_start_0
    iget-object v1, p1, Lׅ/kl0;->К:Landroid/net/Uri;

    .line 2
    .line 3
    if-nez v1, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/nc;->H:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 9
    .line 10
    iget-object v2, p1, Lׅ/kl0;->K:[Ljava/lang/String;

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-virtual/range {v0 .. v6}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catch_0
    move-exception v0

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    :cond_2
    iput-object v0, p1, Lׅ/kl0;->Н:Landroid/database/Cursor;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    :cond_3
    :goto_1
    return-void

    .line 44
    :goto_2
    iget-object v1, p1, Lׅ/kl0;->К:Landroid/net/Uri;

    .line 45
    .line 46
    iget-object p1, p1, Lׅ/kl0;->K:[Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance v2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string v3, "args.metaUri="

    .line 55
    .line 56
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v1, " args.metaProjection="

    .line 63
    .line 64
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const-string v1, "DataAPI ListForUriChain"

    .line 75
    .line 76
    invoke-static {v1, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public у(Lׅ/kl0;)Z
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/nc;->H:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v3, v2

    .line 8
    check-cast v3, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 9
    .line 10
    iget-object v4, v1, Lׅ/kl0;->х:Landroid/net/Uri;

    .line 11
    .line 12
    iget v2, v1, Lׅ/kl0;->y:I

    .line 13
    .line 14
    iget-boolean v10, v1, Lׅ/kl0;->Х:Z

    .line 15
    .line 16
    iget-object v5, v1, Lׅ/kl0;->B:[Ljava/lang/String;

    .line 17
    .line 18
    iget-object v7, v1, Lׅ/kl0;->p:[Ljava/lang/String;

    .line 19
    .line 20
    iget-object v8, v1, Lׅ/kl0;->у:Ljava/lang/String;

    .line 21
    .line 22
    iget-boolean v9, v1, Lׅ/kl0;->P:Z

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    invoke-virtual/range {v3 .. v9}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 26
    .line 27
    .line 28
    move-result-object v11

    .line 29
    if-nez v11, :cond_0

    .line 30
    .line 31
    const/16 v16, 0x1

    .line 32
    .line 33
    goto/16 :goto_16

    .line 34
    .line 35
    :cond_0
    invoke-interface {v11}, Landroid/database/Cursor;->getCount()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    const/4 v6, 0x0

    .line 40
    if-eqz v10, :cond_1

    .line 41
    .line 42
    const/16 v7, 0x2710

    .line 43
    .line 44
    if-lt v5, v7, :cond_1

    .line 45
    .line 46
    invoke-static {v11}, Lׅ/i2;->С(Landroid/database/Cursor;)Lcom/maxmpz/utils/IdsAndPosesMap;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    move-object v13, v7

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    move-object v13, v6

    .line 53
    :goto_0
    const-wide/16 v7, 0x0

    .line 54
    .line 55
    const/4 v9, -0x1

    .line 56
    if-eqz v10, :cond_5

    .line 57
    .line 58
    sget v10, Lׅ/zq;->В:I

    .line 59
    .line 60
    invoke-virtual {v4}, Landroid/net/Uri;->getEncodedFragment()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    iget v12, v1, Lׅ/kl0;->Р:I

    .line 65
    .line 66
    iget-wide v14, v1, Lׅ/kl0;->H:J

    .line 67
    .line 68
    cmp-long v16, v14, v7

    .line 69
    .line 70
    if-nez v16, :cond_2

    .line 71
    .line 72
    if-eqz v10, :cond_2

    .line 73
    .line 74
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 75
    .line 76
    .line 77
    move-result v16

    .line 78
    if-lez v16, :cond_2

    .line 79
    .line 80
    invoke-static {v10}, Lcom/maxmpz/utils/ParseUtils;->х(Ljava/lang/String;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v14

    .line 84
    const-string v10, "pos"

    .line 85
    .line 86
    invoke-static {v4, v10}, Lׅ/yy1;->х(Landroid/net/Uri;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    :cond_2
    move/from16 v16, v12

    .line 91
    .line 92
    cmp-long v4, v14, v7

    .line 93
    .line 94
    if-eqz v4, :cond_3

    .line 95
    .line 96
    const/16 v19, 0x0

    .line 97
    .line 98
    const/16 v20, 0x0

    .line 99
    .line 100
    const/4 v12, 0x0

    .line 101
    const/16 v17, -0x1

    .line 102
    .line 103
    const/16 v18, -0x1

    .line 104
    .line 105
    invoke-static/range {v11 .. v20}, Lׅ/i2;->f(Landroid/database/Cursor;ILcom/maxmpz/utils/IdsAndPosesMap;JIIIZZ)I

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eq v4, v9, :cond_4

    .line 110
    .line 111
    move-wide v7, v14

    .line 112
    goto :goto_1

    .line 113
    :cond_3
    const/4 v4, -0x1

    .line 114
    :cond_4
    :goto_1
    iput v4, v1, Lׅ/kl0;->Р:I

    .line 115
    .line 116
    iput-wide v7, v1, Lׅ/kl0;->H:J

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_5
    iput v9, v1, Lׅ/kl0;->Р:I

    .line 120
    .line 121
    iput-wide v7, v1, Lׅ/kl0;->H:J

    .line 122
    .line 123
    :goto_2
    iget-object v4, v1, Lׅ/kl0;->x:Ljava/lang/String;

    .line 124
    .line 125
    if-eqz v4, :cond_20

    .line 126
    .line 127
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    if-lez v7, :cond_20

    .line 132
    .line 133
    if-ltz v2, :cond_20

    .line 134
    .line 135
    sget v7, Lׅ/zq;->В:I

    .line 136
    .line 137
    invoke-interface {v11}, Landroid/database/Cursor;->getCount()I

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    sget v8, Lׅ/zq;->В:I

    .line 142
    .line 143
    if-le v7, v8, :cond_6

    .line 144
    .line 145
    iput-object v6, v1, Lׅ/kl0;->р:[I

    .line 146
    .line 147
    goto/16 :goto_13

    .line 148
    .line 149
    :cond_6
    new-instance v6, Lׅ/tf0;

    .line 150
    .line 151
    const/16 v7, 0x80

    .line 152
    .line 153
    invoke-direct {v6, v7}, Lׅ/tf0;-><init>(I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 157
    .line 158
    .line 159
    move-result v7

    .line 160
    new-array v7, v7, [I

    .line 161
    .line 162
    invoke-interface {v11}, Landroid/database/Cursor;->getCount()I

    .line 163
    .line 164
    .line 165
    move-result v10

    .line 166
    if-le v10, v8, :cond_7

    .line 167
    .line 168
    const/4 v8, 0x1

    .line 169
    goto :goto_3

    .line 170
    :cond_7
    const/4 v8, 0x0

    .line 171
    :goto_3
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result v10

    .line 175
    const/4 v13, 0x0

    .line 176
    const/4 v14, 0x0

    .line 177
    :goto_4
    if-ge v13, v10, :cond_1f

    .line 178
    .line 179
    invoke-virtual {v4, v13}, Ljava/lang/String;->charAt(I)C

    .line 180
    .line 181
    .line 182
    move-result v15

    .line 183
    const/16 v16, 0x1

    .line 184
    .line 185
    const/16 v3, 0x23

    .line 186
    .line 187
    if-ne v15, v3, :cond_8

    .line 188
    .line 189
    add-int/lit8 v14, v14, 0x1

    .line 190
    .line 191
    int-to-char v3, v14

    .line 192
    move v14, v3

    .line 193
    goto :goto_5

    .line 194
    :cond_8
    move v14, v15

    .line 195
    :goto_5
    const/16 v3, 0x30

    .line 196
    .line 197
    const/high16 v15, -0x80000000

    .line 198
    .line 199
    if-eqz v8, :cond_12

    .line 200
    .line 201
    invoke-static {v14}, Ljava/lang/Character;->toUpperCase(C)C

    .line 202
    .line 203
    .line 204
    move-result v9

    .line 205
    invoke-interface {v11}, Landroid/database/Cursor;->getCount()I

    .line 206
    .line 207
    .line 208
    move-result v18

    .line 209
    invoke-virtual {v6, v9, v15}, Lׅ/tf0;->B(II)I

    .line 210
    .line 211
    .line 212
    move-result v12

    .line 213
    if-eq v15, v12, :cond_a

    .line 214
    .line 215
    move-object/from16 v20, v4

    .line 216
    .line 217
    :cond_9
    :goto_6
    move/from16 v18, v8

    .line 218
    .line 219
    move/from16 v21, v10

    .line 220
    .line 221
    goto/16 :goto_12

    .line 222
    .line 223
    :cond_a
    invoke-static {v9, v3}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 224
    .line 225
    .line 226
    move-result v3

    .line 227
    if-lez v3, :cond_b

    .line 228
    .line 229
    add-int/lit8 v3, v9, -0x1

    .line 230
    .line 231
    move-object/from16 v20, v4

    .line 232
    .line 233
    invoke-virtual {v6, v3, v15}, Lׅ/tf0;->B(II)I

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    if-eq v4, v15, :cond_c

    .line 238
    .line 239
    int-to-char v3, v3

    .line 240
    goto :goto_7

    .line 241
    :cond_b
    move-object/from16 v20, v4

    .line 242
    .line 243
    :cond_c
    const/4 v3, 0x0

    .line 244
    const/4 v4, 0x0

    .line 245
    :goto_7
    add-int/lit8 v15, v18, -0x1

    .line 246
    .line 247
    if-gt v4, v15, :cond_9

    .line 248
    .line 249
    :goto_8
    invoke-interface {v11, v4}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 250
    .line 251
    .line 252
    move-result v18

    .line 253
    if-nez v18, :cond_d

    .line 254
    .line 255
    goto :goto_6

    .line 256
    :cond_d
    move/from16 v18, v8

    .line 257
    .line 258
    invoke-interface {v11, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    if-eqz v8, :cond_e

    .line 263
    .line 264
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 265
    .line 266
    .line 267
    move-result v21

    .line 268
    if-nez v21, :cond_f

    .line 269
    .line 270
    :cond_e
    move/from16 v21, v10

    .line 271
    .line 272
    goto :goto_a

    .line 273
    :cond_f
    move/from16 v21, v10

    .line 274
    .line 275
    const/4 v10, 0x0

    .line 276
    invoke-virtual {v8, v10}, Ljava/lang/String;->charAt(I)C

    .line 277
    .line 278
    .line 279
    move-result v8

    .line 280
    invoke-static {v8}, Ljava/lang/Character;->toUpperCase(C)C

    .line 281
    .line 282
    .line 283
    move-result v8

    .line 284
    if-eq v8, v3, :cond_11

    .line 285
    .line 286
    invoke-virtual {v6, v8, v4}, Lׅ/tf0;->A(II)V

    .line 287
    .line 288
    .line 289
    if-ne v9, v8, :cond_10

    .line 290
    .line 291
    :goto_9
    move v12, v4

    .line 292
    goto/16 :goto_12

    .line 293
    .line 294
    :cond_10
    move v3, v8

    .line 295
    :cond_11
    :goto_a
    if-eq v4, v15, :cond_1e

    .line 296
    .line 297
    add-int/lit8 v4, v4, 0x1

    .line 298
    .line 299
    move/from16 v8, v18

    .line 300
    .line 301
    move/from16 v10, v21

    .line 302
    .line 303
    goto :goto_8

    .line 304
    :cond_12
    move-object/from16 v20, v4

    .line 305
    .line 306
    move/from16 v18, v8

    .line 307
    .line 308
    move/from16 v21, v10

    .line 309
    .line 310
    invoke-interface {v11}, Landroid/database/Cursor;->getCount()I

    .line 311
    .line 312
    .line 313
    move-result v4

    .line 314
    add-int/lit8 v8, v4, -0x1

    .line 315
    .line 316
    invoke-static {v14}, Ljava/lang/Character;->toUpperCase(C)C

    .line 317
    .line 318
    .line 319
    move-result v9

    .line 320
    invoke-virtual {v6, v9, v15}, Lׅ/tf0;->B(II)I

    .line 321
    .line 322
    .line 323
    move-result v10

    .line 324
    if-eq v15, v10, :cond_13

    .line 325
    .line 326
    move v12, v10

    .line 327
    goto/16 :goto_12

    .line 328
    .line 329
    :cond_13
    invoke-static {v9, v3}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 330
    .line 331
    .line 332
    move-result v3

    .line 333
    if-lez v3, :cond_14

    .line 334
    .line 335
    add-int/lit8 v3, v9, -0x1

    .line 336
    .line 337
    invoke-virtual {v6, v3, v15}, Lׅ/tf0;->B(II)I

    .line 338
    .line 339
    .line 340
    move-result v10

    .line 341
    if-eq v10, v15, :cond_14

    .line 342
    .line 343
    goto :goto_b

    .line 344
    :cond_14
    const/4 v10, 0x0

    .line 345
    :goto_b
    add-int v3, v8, v10

    .line 346
    .line 347
    div-int/lit8 v3, v3, 0x2

    .line 348
    .line 349
    :goto_c
    if-ge v3, v8, :cond_1d

    .line 350
    .line 351
    invoke-interface {v11, v3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 352
    .line 353
    .line 354
    invoke-interface {v11, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v12

    .line 358
    if-nez v12, :cond_16

    .line 359
    .line 360
    if-nez v3, :cond_15

    .line 361
    .line 362
    goto :goto_10

    .line 363
    :cond_15
    add-int/lit8 v3, v3, -0x1

    .line 364
    .line 365
    goto :goto_c

    .line 366
    :cond_16
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 367
    .line 368
    .line 369
    move-result v15

    .line 370
    if-nez v15, :cond_17

    .line 371
    .line 372
    const/16 v12, 0x20

    .line 373
    .line 374
    goto :goto_d

    .line 375
    :cond_17
    const/4 v15, 0x0

    .line 376
    invoke-virtual {v12, v15}, Ljava/lang/String;->charAt(I)C

    .line 377
    .line 378
    .line 379
    move-result v12

    .line 380
    invoke-static {v12}, Ljava/lang/Character;->toUpperCase(C)C

    .line 381
    .line 382
    .line 383
    move-result v12

    .line 384
    :goto_d
    invoke-static {v9}, Ljava/lang/Character;->toUpperCase(C)C

    .line 385
    .line 386
    .line 387
    move-result v15

    .line 388
    invoke-static {v12, v15}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 389
    .line 390
    .line 391
    move-result v22

    .line 392
    if-lez v22, :cond_18

    .line 393
    .line 394
    const/4 v12, 0x1

    .line 395
    goto :goto_e

    .line 396
    :cond_18
    invoke-static {v12, v15}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 397
    .line 398
    .line 399
    move-result v12

    .line 400
    if-gez v12, :cond_19

    .line 401
    .line 402
    const/4 v12, -0x1

    .line 403
    goto :goto_e

    .line 404
    :cond_19
    const/4 v12, 0x0

    .line 405
    :goto_e
    if-eqz v12, :cond_1b

    .line 406
    .line 407
    if-gez v12, :cond_1c

    .line 408
    .line 409
    add-int/lit8 v3, v3, 0x1

    .line 410
    .line 411
    if-lt v3, v4, :cond_1a

    .line 412
    .line 413
    goto :goto_11

    .line 414
    :cond_1a
    move v10, v3

    .line 415
    goto :goto_f

    .line 416
    :cond_1b
    if-ne v10, v3, :cond_1c

    .line 417
    .line 418
    goto :goto_10

    .line 419
    :cond_1c
    move v8, v3

    .line 420
    :goto_f
    add-int v3, v10, v8

    .line 421
    .line 422
    div-int/lit8 v3, v3, 0x2

    .line 423
    .line 424
    goto :goto_c

    .line 425
    :cond_1d
    :goto_10
    move v4, v3

    .line 426
    :goto_11
    invoke-virtual {v6, v9, v4}, Lׅ/tf0;->A(II)V

    .line 427
    .line 428
    .line 429
    goto/16 :goto_9

    .line 430
    .line 431
    :cond_1e
    :goto_12
    aput v12, v7, v13

    .line 432
    .line 433
    add-int/lit8 v13, v13, 0x1

    .line 434
    .line 435
    move/from16 v8, v18

    .line 436
    .line 437
    move-object/from16 v4, v20

    .line 438
    .line 439
    move/from16 v10, v21

    .line 440
    .line 441
    const/4 v9, -0x1

    .line 442
    goto/16 :goto_4

    .line 443
    .line 444
    :cond_1f
    const/16 v16, 0x1

    .line 445
    .line 446
    iput-object v7, v1, Lׅ/kl0;->р:[I

    .line 447
    .line 448
    goto :goto_14

    .line 449
    :cond_20
    :goto_13
    const/16 v16, 0x1

    .line 450
    .line 451
    :goto_14
    iput-object v11, v1, Lׅ/kl0;->А:Landroid/database/Cursor;

    .line 452
    .line 453
    iget v2, v1, Lׅ/kl0;->X:I

    .line 454
    .line 455
    const/4 v3, -0x1

    .line 456
    if-ne v2, v3, :cond_22

    .line 457
    .line 458
    iget v2, v1, Lׅ/kl0;->Р:I

    .line 459
    .line 460
    if-eq v2, v3, :cond_21

    .line 461
    .line 462
    goto :goto_15

    .line 463
    :cond_21
    const/4 v2, -0x1

    .line 464
    :cond_22
    :goto_15
    invoke-interface {v11}, Landroid/database/Cursor;->getPosition()I

    .line 465
    .line 466
    .line 467
    if-lt v2, v3, :cond_23

    .line 468
    .line 469
    if-ge v2, v5, :cond_23

    .line 470
    .line 471
    invoke-interface {v11, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 472
    .line 473
    .line 474
    :cond_23
    iget-object v2, v1, Lׅ/kl0;->К:Landroid/net/Uri;

    .line 475
    .line 476
    if-eqz v2, :cond_24

    .line 477
    .line 478
    invoke-virtual/range {p0 .. p1}, Lׅ/nc;->К(Lׅ/kl0;)V

    .line 479
    .line 480
    .line 481
    :cond_24
    instance-of v2, v1, Lׅ/b9;

    .line 482
    .line 483
    if-eqz v2, :cond_25

    .line 484
    .line 485
    check-cast v1, Lׅ/b9;

    .line 486
    .line 487
    invoke-interface {v1, v0}, Lׅ/b9;->В(Lׅ/nc;)V

    .line 488
    .line 489
    .line 490
    :cond_25
    :goto_16
    return v16
.end method
