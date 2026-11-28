.class public final synthetic Lׅ/ze0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/cf0;

.field public final synthetic B:I

.field public final synthetic X:Landroid/net/Uri;

.field public final synthetic x:Lׅ/s;


# direct methods
.method public synthetic constructor <init>(Lׅ/cf0;Landroid/net/Uri;Lׅ/s;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/ze0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ze0;->A:Lׅ/cf0;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/ze0;->X:Landroid/net/Uri;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/ze0;->x:Lׅ/s;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/ze0;->B:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-object v1, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 9
    .line 10
    new-instance v2, Lׅ/ze0;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    iget-object v4, v0, Lׅ/ze0;->A:Lׅ/cf0;

    .line 14
    .line 15
    iget-object v5, v0, Lׅ/ze0;->X:Landroid/net/Uri;

    .line 16
    .line 17
    iget-object v6, v0, Lׅ/ze0;->x:Lׅ/s;

    .line 18
    .line 19
    invoke-direct {v2, v4, v5, v6, v3}, Lׅ/ze0;-><init>(Lׅ/cf0;Landroid/net/Uri;Lׅ/s;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object v1, v0, Lׅ/ze0;->A:Lׅ/cf0;

    .line 27
    .line 28
    iget-object v2, v1, Lׅ/cf0;->A:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 29
    .line 30
    iget-object v3, v0, Lׅ/ze0;->x:Lׅ/s;

    .line 31
    .line 32
    iget-object v3, v3, Lׅ/s;->A:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v3, Ljava/util/ArrayList;

    .line 35
    .line 36
    new-instance v4, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const/4 v6, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    :cond_0
    :goto_0
    const/4 v8, 0x0

    .line 48
    const/4 v9, 0x1

    .line 49
    if-ge v7, v5, :cond_2

    .line 50
    .line 51
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v10

    .line 55
    add-int/lit8 v7, v7, 0x1

    .line 56
    .line 57
    check-cast v10, Lׅ/w20;

    .line 58
    .line 59
    iget-boolean v11, v10, Lׅ/w20;->A:Z

    .line 60
    .line 61
    if-ne v11, v9, :cond_1

    .line 62
    .line 63
    iget v8, v10, Lׅ/w20;->B:I

    .line 64
    .line 65
    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    :cond_1
    if-eqz v8, :cond_0

    .line 70
    .line 71
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    new-array v5, v6, [Ljava/lang/CharSequence;

    .line 76
    .line 77
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    move-object v12, v4

    .line 82
    check-cast v12, [Ljava/lang/CharSequence;

    .line 83
    .line 84
    new-instance v4, Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    const/4 v7, 0x0

    .line 94
    :cond_3
    :goto_1
    if-ge v7, v5, :cond_4

    .line 95
    .line 96
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    add-int/lit8 v7, v7, 0x1

    .line 101
    .line 102
    move-object v11, v10

    .line 103
    check-cast v11, Lׅ/w20;

    .line 104
    .line 105
    iget-boolean v11, v11, Lׅ/w20;->A:Z

    .line 106
    .line 107
    if-eqz v11, :cond_3

    .line 108
    .line 109
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_4
    array-length v3, v12

    .line 114
    new-array v13, v3, [Ljava/lang/CharSequence;

    .line 115
    .line 116
    const/4 v5, 0x0

    .line 117
    :goto_2
    if-ge v5, v3, :cond_5

    .line 118
    .line 119
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    check-cast v7, Lׅ/w20;

    .line 124
    .line 125
    iget v7, v7, Lׅ/w20;->x:I

    .line 126
    .line 127
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    aput-object v7, v13, v5

    .line 132
    .line 133
    add-int/lit8 v5, v5, 0x1

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_5
    array-length v3, v12

    .line 137
    new-array v14, v3, [I

    .line 138
    .line 139
    const/4 v5, 0x0

    .line 140
    :goto_3
    if-ge v5, v3, :cond_6

    .line 141
    .line 142
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    check-cast v7, Lׅ/w20;

    .line 147
    .line 148
    iget v7, v7, Lׅ/w20;->А:I

    .line 149
    .line 150
    aput v7, v14, v5

    .line 151
    .line 152
    add-int/lit8 v5, v5, 0x1

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_6
    array-length v3, v12

    .line 156
    new-array v15, v3, [Z

    .line 157
    .line 158
    new-instance v3, Lׅ/s;

    .line 159
    .line 160
    invoke-direct {v3}, Lׅ/s;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v3, v6}, Lׅ/s;->m(Z)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    const/4 v7, 0x0

    .line 171
    const/4 v10, 0x0

    .line 172
    :goto_4
    if-ge v10, v5, :cond_8

    .line 173
    .line 174
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v11

    .line 178
    add-int/lit8 v10, v10, 0x1

    .line 179
    .line 180
    check-cast v11, Lׅ/w20;

    .line 181
    .line 182
    iget-boolean v6, v11, Lׅ/w20;->Х:Z

    .line 183
    .line 184
    if-eqz v6, :cond_7

    .line 185
    .line 186
    iget-object v6, v3, Lׅ/s;->A:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast v6, Ljava/util/ArrayList;

    .line 189
    .line 190
    iget v11, v11, Lׅ/w20;->y:I

    .line 191
    .line 192
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    check-cast v6, Lׅ/w20;

    .line 197
    .line 198
    iput-boolean v9, v6, Lׅ/w20;->A:Z

    .line 199
    .line 200
    aput-boolean v9, v15, v7

    .line 201
    .line 202
    :cond_7
    add-int/lit8 v7, v7, 0x1

    .line 203
    .line 204
    const/4 v6, 0x0

    .line 205
    goto :goto_4

    .line 206
    :cond_8
    const-string v5, "pa"

    .line 207
    .line 208
    const-string v6, "peq"

    .line 209
    .line 210
    if-ne v5, v6, :cond_9

    .line 211
    .line 212
    invoke-virtual {v2}, Lcom/auris/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    const v5, 0x7f0b013c

    .line 220
    .line 221
    .line 222
    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    move v11, v2

    .line 227
    goto :goto_5

    .line 228
    :cond_9
    const/4 v2, -0x1

    .line 229
    const/4 v11, -0x1

    .line 230
    :goto_5
    iget-object v2, v1, Lׅ/cf0;->X:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 231
    .line 232
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    const v5, 0x7f080667

    .line 236
    .line 237
    .line 238
    invoke-virtual {v2, v5}, Lcom/auris/widget/app/PseudoAlertDialog;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v2, v8}, Lcom/auris/widget/app/PseudoAlertDialog;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    const v5, 0x7f080669

    .line 247
    .line 248
    .line 249
    invoke-virtual {v2, v5}, Lcom/auris/widget/app/PseudoAlertDialog;->setMessageHint(I)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 250
    .line 251
    .line 252
    move-result-object v10

    .line 253
    new-instance v2, Lׅ/x20;

    .line 254
    .line 255
    const/4 v5, 0x1

    .line 256
    invoke-direct {v2, v4, v5, v3}, Lׅ/x20;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    const/16 v16, 0x0

    .line 260
    .line 261
    move-object/from16 v17, v2

    .line 262
    .line 263
    invoke-virtual/range {v10 .. v17}, Lcom/auris/widget/app/PseudoAlertDialog;->setMultiChoiceItems(I[Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[Z[ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    const/4 v4, 0x0

    .line 268
    invoke-virtual {v2, v4}, Lcom/auris/widget/app/PseudoAlertDialog;->setDismissOnPositive(Z)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    new-instance v4, Lׅ/bf0;

    .line 273
    .line 274
    const/4 v5, 0x0

    .line 275
    iget-object v6, v0, Lׅ/ze0;->X:Landroid/net/Uri;

    .line 276
    .line 277
    invoke-direct {v4, v3, v1, v6, v5}, Lׅ/bf0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 278
    .line 279
    .line 280
    const v3, 0x7f08056c

    .line 281
    .line 282
    .line 283
    invoke-virtual {v2, v3, v4}, Lcom/auris/widget/app/PseudoAlertDialog;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    new-instance v3, Lׅ/ja;

    .line 288
    .line 289
    const/4 v4, 0x5

    .line 290
    invoke-direct {v3, v4, v1}, Lׅ/ja;-><init>(ILjava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v2, v3}, Lcom/auris/widget/app/PseudoAlertDialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    invoke-virtual {v2, v9}, Lcom/auris/widget/app/PseudoAlertDialog;->setCancelable(Z)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    new-instance v3, Lׅ/af0;

    .line 302
    .line 303
    const/4 v4, 0x1

    .line 304
    invoke-direct {v3, v1, v4}, Lׅ/af0;-><init>(Lׅ/cf0;I)V

    .line 305
    .line 306
    .line 307
    const v1, 0x7f0800f9

    .line 308
    .line 309
    .line 310
    const/4 v4, 0x0

    .line 311
    invoke-virtual {v2, v4, v1, v3}, Lcom/auris/widget/app/PseudoAlertDialog;->setProgressButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 312
    .line 313
    .line 314
    return-void

    .line 315
    :pswitch_1
    iget-object v1, v0, Lׅ/ze0;->A:Lׅ/cf0;

    .line 316
    .line 317
    iget-object v2, v1, Lׅ/cf0;->x:Lׅ/hf0;

    .line 318
    .line 319
    iget-object v1, v2, Lׅ/d30;->В:Lׅ/f30;

    .line 320
    .line 321
    iget-object v9, v2, Lׅ/d30;->B:Landroid/content/Context;

    .line 322
    .line 323
    iget-object v3, v0, Lׅ/ze0;->x:Lׅ/s;

    .line 324
    .line 325
    invoke-virtual {v3}, Lׅ/s;->A()Z

    .line 326
    .line 327
    .line 328
    move-result v4

    .line 329
    iget-object v5, v3, Lׅ/s;->К:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v5, Lׅ/w20;

    .line 332
    .line 333
    iget-object v6, v0, Lׅ/ze0;->X:Landroid/net/Uri;

    .line 334
    .line 335
    if-nez v4, :cond_a

    .line 336
    .line 337
    invoke-virtual {v2, v6}, Lׅ/d30;->В(Landroid/net/Uri;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    invoke-virtual {v1, v9, v2}, Lׅ/f30;->В(Landroid/content/Context;Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    goto/16 :goto_c

    .line 345
    .line 346
    :cond_a
    new-instance v10, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 347
    .line 348
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 349
    .line 350
    .line 351
    const v11, 0x7f0d0034

    .line 352
    .line 353
    .line 354
    invoke-static {v9, v11}, Lcom/auris/widget/MsgBusHelper;->fromContext(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    const v12, 0x7f0d00cc

    .line 359
    .line 360
    .line 361
    const-string v13, "ImporterImpl"

    .line 362
    .line 363
    const/4 v14, 0x0

    .line 364
    if-eqz v4, :cond_b

    .line 365
    .line 366
    invoke-interface {v4, v12, v14, v14, v13}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    :cond_b
    iget-boolean v4, v5, Lׅ/w20;->A:Z

    .line 370
    .line 371
    if-eqz v4, :cond_d

    .line 372
    .line 373
    invoke-static {v9}, Lׅ/qq0;->о(Landroid/content/Context;)[Ljava/io/File;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    const/4 v7, 0x0

    .line 378
    :goto_6
    const/4 v8, 0x5

    .line 379
    if-ge v7, v8, :cond_c

    .line 380
    .line 381
    aget-object v8, v4, v7

    .line 382
    .line 383
    invoke-static {v8}, Lׅ/qq0;->Н(Ljava/io/File;)V

    .line 384
    .line 385
    .line 386
    add-int/lit8 v7, v7, 0x1

    .line 387
    .line 388
    goto :goto_6

    .line 389
    :cond_c
    invoke-static {v9}, Lׅ/qq0;->o(Landroid/content/Context;)[Ljava/io/File;

    .line 390
    .line 391
    .line 392
    move-result-object v4

    .line 393
    const/4 v7, 0x0

    .line 394
    :goto_7
    if-ge v7, v8, :cond_d

    .line 395
    .line 396
    aget-object v15, v4, v7

    .line 397
    .line 398
    invoke-static {v15}, Lׅ/qq0;->Н(Ljava/io/File;)V

    .line 399
    .line 400
    .line 401
    add-int/lit8 v7, v7, 0x1

    .line 402
    .line 403
    goto :goto_7

    .line 404
    :cond_d
    invoke-virtual {v9}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 405
    .line 406
    .line 407
    move-result-object v4

    .line 408
    const-string v7, "__DbAPI"

    .line 409
    .line 410
    invoke-virtual {v4, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v4

    .line 414
    const-string v7, "null cannot be cast to non-null type com.auris.audioplayer.data.DbAPI"

    .line 415
    .line 416
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    check-cast v4, Lׅ/qs;

    .line 420
    .line 421
    invoke-interface {v4}, Lׅ/qs;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    invoke-virtual {v3}, Lׅ/s;->Н()Z

    .line 426
    .line 427
    .line 428
    move-result v7

    .line 429
    if-eqz v7, :cond_e

    .line 430
    .line 431
    new-instance v7, Lׅ/ff0;

    .line 432
    .line 433
    invoke-direct {v7, v3, v2, v10, v4}, Lׅ/ff0;-><init>(Lׅ/s;Lׅ/hf0;Lkotlin/jvm/internal/Ref$BooleanRef;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 434
    .line 435
    .line 436
    goto :goto_8

    .line 437
    :cond_e
    const/4 v7, 0x0

    .line 438
    :goto_8
    invoke-virtual {v3}, Lׅ/s;->K()Z

    .line 439
    .line 440
    .line 441
    move-result v8

    .line 442
    if-eqz v8, :cond_f

    .line 443
    .line 444
    new-instance v8, Lׅ/gf0;

    .line 445
    .line 446
    const/4 v15, 0x0

    .line 447
    invoke-direct {v8, v2, v4, v3, v15}, Lׅ/gf0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 448
    .line 449
    .line 450
    goto :goto_9

    .line 451
    :cond_f
    const/4 v8, 0x0

    .line 452
    :goto_9
    iget-boolean v3, v5, Lׅ/w20;->A:Z

    .line 453
    .line 454
    if-eqz v3, :cond_10

    .line 455
    .line 456
    new-instance v3, Lׅ/jn;

    .line 457
    .line 458
    const/4 v4, 0x2

    .line 459
    invoke-direct {v3, v2, v4, v10}, Lׅ/jn;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    goto :goto_a

    .line 463
    :cond_10
    const/4 v3, 0x0

    .line 464
    :goto_a
    const/4 v4, 0x1

    .line 465
    const/4 v5, 0x1

    .line 466
    move-object/from16 v18, v8

    .line 467
    .line 468
    move-object v8, v3

    .line 469
    move-object v3, v6

    .line 470
    move-object v6, v7

    .line 471
    move-object/from16 v7, v18

    .line 472
    .line 473
    invoke-virtual/range {v2 .. v8}, Lׅ/hf0;->X(Landroid/net/Uri;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V

    .line 474
    .line 475
    .line 476
    const v2, 0x7f0801b7

    .line 477
    .line 478
    .line 479
    invoke-virtual {v9, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    iget-boolean v3, v10, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 484
    .line 485
    if-eqz v3, :cond_11

    .line 486
    .line 487
    const v3, 0x7f0804a8

    .line 488
    .line 489
    .line 490
    invoke-virtual {v9, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v15

    .line 494
    goto :goto_b

    .line 495
    :cond_11
    const/4 v15, 0x0

    .line 496
    :goto_b
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 497
    .line 498
    .line 499
    sget-object v3, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 500
    .line 501
    new-instance v4, Lׅ/m;

    .line 502
    .line 503
    const/4 v5, 0x7

    .line 504
    invoke-direct {v4, v1, v2, v15, v5}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v3, v4}, Lׅ/eb0;->В(Ljava/lang/Runnable;)V

    .line 508
    .line 509
    .line 510
    iget-boolean v1, v10, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 511
    .line 512
    if-eqz v1, :cond_12

    .line 513
    .line 514
    invoke-static {v9, v11}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 515
    .line 516
    .line 517
    move-result-object v1

    .line 518
    invoke-interface {v1, v12, v14, v14, v13}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 519
    .line 520
    .line 521
    const v1, 0x7f0d015c

    .line 522
    .line 523
    .line 524
    invoke-static {v9, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 525
    .line 526
    .line 527
    move-result-object v1

    .line 528
    const v2, 0x7f0d03c4

    .line 529
    .line 530
    .line 531
    invoke-interface {v1, v2, v14, v14, v13}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    new-instance v1, Lׅ/p3;

    .line 535
    .line 536
    const/4 v2, 0x2

    .line 537
    invoke-direct {v1, v2}, Lׅ/p3;-><init>(I)V

    .line 538
    .line 539
    .line 540
    const-wide/16 v4, 0x7d0

    .line 541
    .line 542
    invoke-virtual {v3, v1, v4, v5}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 543
    .line 544
    .line 545
    :cond_12
    :goto_c
    return-void

    .line 546
    nop

    .line 547
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
