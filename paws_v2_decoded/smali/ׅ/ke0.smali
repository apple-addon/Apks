.class public final synthetic Lׅ/ke0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/ne0;

.field public final synthetic B:I

.field public final synthetic X:Landroid/net/Uri;

.field public final synthetic x:Lׅ/s;


# direct methods
.method public synthetic constructor <init>(Lׅ/ne0;Landroid/net/Uri;Lׅ/s;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/ke0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ke0;->A:Lׅ/ne0;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/ke0;->X:Landroid/net/Uri;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/ke0;->x:Lׅ/s;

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
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/ke0;->B:I

    .line 4
    .line 5
    iget-object v4, v0, Lׅ/ke0;->X:Landroid/net/Uri;

    .line 6
    .line 7
    iget-object v5, v0, Lׅ/ke0;->x:Lׅ/s;

    .line 8
    .line 9
    iget-object v6, v0, Lׅ/ke0;->A:Lׅ/ne0;

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    packed-switch v1, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    sget-object v1, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 16
    .line 17
    new-instance v2, Lׅ/ke0;

    .line 18
    .line 19
    invoke-direct {v2, v6, v4, v5, v7}, Lׅ/ke0;-><init>(Lׅ/ne0;Landroid/net/Uri;Lׅ/s;I)V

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
    iget-object v1, v6, Lׅ/ne0;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 27
    .line 28
    iget-object v5, v5, Lׅ/s;->A:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v5, Ljava/util/ArrayList;

    .line 31
    .line 32
    new-instance v8, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 38
    .line 39
    .line 40
    move-result v9

    .line 41
    const/4 v10, 0x0

    .line 42
    :cond_0
    :goto_0
    const/4 v11, 0x1

    .line 43
    if-ge v10, v9, :cond_2

    .line 44
    .line 45
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v12

    .line 49
    add-int/lit8 v10, v10, 0x1

    .line 50
    .line 51
    check-cast v12, Lׅ/k10;

    .line 52
    .line 53
    iget-boolean v13, v12, Lׅ/k10;->A:Z

    .line 54
    .line 55
    if-ne v13, v11, :cond_1

    .line 56
    .line 57
    iget v11, v12, Lׅ/k10;->B:I

    .line 58
    .line 59
    invoke-virtual {v1, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v11

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/4 v11, 0x0

    .line 65
    :goto_1
    if-eqz v11, :cond_0

    .line 66
    .line 67
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    new-array v9, v7, [Ljava/lang/CharSequence;

    .line 72
    .line 73
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    move-object v14, v8

    .line 78
    check-cast v14, [Ljava/lang/CharSequence;

    .line 79
    .line 80
    new-instance v8, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    const/4 v10, 0x0

    .line 90
    :cond_3
    :goto_2
    if-ge v10, v9, :cond_4

    .line 91
    .line 92
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v12

    .line 96
    add-int/lit8 v10, v10, 0x1

    .line 97
    .line 98
    move-object v13, v12

    .line 99
    check-cast v13, Lׅ/k10;

    .line 100
    .line 101
    iget-boolean v13, v13, Lׅ/k10;->A:Z

    .line 102
    .line 103
    if-eqz v13, :cond_3

    .line 104
    .line 105
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_4
    array-length v5, v14

    .line 110
    new-array v15, v5, [Ljava/lang/CharSequence;

    .line 111
    .line 112
    const/4 v9, 0x0

    .line 113
    :goto_3
    if-ge v9, v5, :cond_5

    .line 114
    .line 115
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    check-cast v10, Lׅ/k10;

    .line 120
    .line 121
    iget v10, v10, Lׅ/k10;->x:I

    .line 122
    .line 123
    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    aput-object v10, v15, v9

    .line 128
    .line 129
    add-int/lit8 v9, v9, 0x1

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_5
    array-length v5, v14

    .line 133
    new-array v9, v5, [I

    .line 134
    .line 135
    const/4 v10, 0x0

    .line 136
    :goto_4
    if-ge v10, v5, :cond_6

    .line 137
    .line 138
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v12

    .line 142
    check-cast v12, Lׅ/k10;

    .line 143
    .line 144
    iget v12, v12, Lׅ/k10;->А:I

    .line 145
    .line 146
    aput v12, v9, v10

    .line 147
    .line 148
    add-int/lit8 v10, v10, 0x1

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_6
    array-length v5, v14

    .line 152
    new-array v5, v5, [Z

    .line 153
    .line 154
    new-instance v10, Lׅ/s;

    .line 155
    .line 156
    invoke-direct {v10}, Lׅ/s;-><init>()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v10, v7}, Lׅ/s;->n(Z)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 163
    .line 164
    .line 165
    move-result v12

    .line 166
    const/4 v2, 0x0

    .line 167
    const/4 v13, 0x0

    .line 168
    :goto_5
    if-ge v2, v12, :cond_8

    .line 169
    .line 170
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v16

    .line 174
    add-int/lit8 v2, v2, 0x1

    .line 175
    .line 176
    move-object/from16 v7, v16

    .line 177
    .line 178
    check-cast v7, Lׅ/k10;

    .line 179
    .line 180
    iget-boolean v3, v7, Lׅ/k10;->Х:Z

    .line 181
    .line 182
    if-eqz v3, :cond_7

    .line 183
    .line 184
    iget-object v3, v10, Lׅ/s;->A:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v3, Ljava/util/ArrayList;

    .line 187
    .line 188
    iget v7, v7, Lׅ/k10;->y:I

    .line 189
    .line 190
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    check-cast v3, Lׅ/k10;

    .line 195
    .line 196
    iput-boolean v11, v3, Lׅ/k10;->A:Z

    .line 197
    .line 198
    aput-boolean v11, v5, v13

    .line 199
    .line 200
    :cond_7
    add-int/lit8 v13, v13, 0x1

    .line 201
    .line 202
    const/4 v7, 0x0

    .line 203
    goto :goto_5

    .line 204
    :cond_8
    const-string v2, "pa"

    .line 205
    .line 206
    const-string v3, "peq"

    .line 207
    .line 208
    if-ne v2, v3, :cond_9

    .line 209
    .line 210
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    const v2, 0x7f0b013c

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    move v13, v1

    .line 225
    goto :goto_6

    .line 226
    :cond_9
    const/4 v1, -0x1

    .line 227
    const/4 v13, -0x1

    .line 228
    :goto_6
    iget-object v1, v6, Lׅ/ne0;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 229
    .line 230
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    const v2, 0x7f0806fa

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    const/4 v2, 0x0

    .line 241
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    const v2, 0x7f0806fc

    .line 246
    .line 247
    .line 248
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setMessageHint(I)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 249
    .line 250
    .line 251
    move-result-object v12

    .line 252
    new-instance v1, Lׅ/l10;

    .line 253
    .line 254
    invoke-direct {v1, v8, v11, v10}, Lׅ/l10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    const/16 v18, 0x0

    .line 258
    .line 259
    move-object/from16 v19, v1

    .line 260
    .line 261
    move-object/from16 v17, v5

    .line 262
    .line 263
    move-object/from16 v16, v9

    .line 264
    .line 265
    invoke-virtual/range {v12 .. v19}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setMultiChoiceItems(I[Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[Z[ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    const/4 v2, 0x0

    .line 270
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    new-instance v3, Lׅ/me0;

    .line 275
    .line 276
    invoke-direct {v3, v10, v6, v4, v2}, Lׅ/me0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 277
    .line 278
    .line 279
    const v4, 0x7f0805fa

    .line 280
    .line 281
    .line 282
    invoke-virtual {v1, v4, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    new-instance v3, Lׅ/ja;

    .line 287
    .line 288
    const/4 v4, 0x5

    .line 289
    invoke-direct {v3, v4, v6}, Lׅ/ja;-><init>(ILjava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    invoke-virtual {v1, v11}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setCancelable(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    new-instance v3, Lׅ/le0;

    .line 301
    .line 302
    invoke-direct {v3, v6, v11}, Lׅ/le0;-><init>(Lׅ/ne0;I)V

    .line 303
    .line 304
    .line 305
    const v4, 0x7f080169

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, v2, v4, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setProgressButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 309
    .line 310
    .line 311
    return-void

    .line 312
    :pswitch_1
    const/4 v2, 0x0

    .line 313
    iget-object v1, v6, Lׅ/ne0;->x:Lׅ/se0;

    .line 314
    .line 315
    iget-object v3, v1, Lׅ/r10;->В:Lׅ/t10;

    .line 316
    .line 317
    iget-object v4, v1, Lׅ/r10;->B:Landroid/content/Context;

    .line 318
    .line 319
    invoke-virtual {v5}, Lׅ/s;->A()Z

    .line 320
    .line 321
    .line 322
    move-result v6

    .line 323
    iget-object v7, v5, Lׅ/s;->К:Ljava/lang/Object;

    .line 324
    .line 325
    check-cast v7, Lׅ/k10;

    .line 326
    .line 327
    move v8, v6

    .line 328
    iget-object v6, v0, Lׅ/ke0;->X:Landroid/net/Uri;

    .line 329
    .line 330
    if-nez v8, :cond_a

    .line 331
    .line 332
    invoke-virtual {v1, v6}, Lׅ/r10;->В(Landroid/net/Uri;)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {v3, v4, v1}, Lׅ/t10;->В(Landroid/content/Context;Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    goto/16 :goto_d

    .line 340
    .line 341
    :cond_a
    new-instance v12, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 342
    .line 343
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 344
    .line 345
    .line 346
    const v13, 0x7f0d0034

    .line 347
    .line 348
    .line 349
    invoke-static {v4, v13}, Lcom/maxmpz/widget/MsgBusHelper;->fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    const v14, 0x7f0d00cc

    .line 354
    .line 355
    .line 356
    const-string v15, "ImporterImpl"

    .line 357
    .line 358
    if-eqz v8, :cond_b

    .line 359
    .line 360
    const/4 v9, 0x0

    .line 361
    invoke-interface {v8, v14, v9, v9, v15}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    :cond_b
    iget-boolean v8, v7, Lׅ/k10;->A:Z

    .line 365
    .line 366
    if-eqz v8, :cond_d

    .line 367
    .line 368
    invoke-static {v4}, Lׅ/tt0;->Н(Landroid/content/Context;)[Ljava/io/File;

    .line 369
    .line 370
    .line 371
    move-result-object v8

    .line 372
    const/4 v9, 0x0

    .line 373
    const/4 v10, 0x5

    .line 374
    :goto_7
    if-ge v9, v10, :cond_c

    .line 375
    .line 376
    aget-object v11, v8, v9

    .line 377
    .line 378
    invoke-static {v11}, Lׅ/tt0;->y(Ljava/io/File;)V

    .line 379
    .line 380
    .line 381
    add-int/lit8 v9, v9, 0x1

    .line 382
    .line 383
    goto :goto_7

    .line 384
    :cond_c
    invoke-static {v4}, Lׅ/tt0;->H(Landroid/content/Context;)[Ljava/io/File;

    .line 385
    .line 386
    .line 387
    move-result-object v8

    .line 388
    const/4 v9, 0x0

    .line 389
    :goto_8
    if-ge v9, v10, :cond_d

    .line 390
    .line 391
    aget-object v11, v8, v9

    .line 392
    .line 393
    invoke-static {v11}, Lׅ/tt0;->y(Ljava/io/File;)V

    .line 394
    .line 395
    .line 396
    add-int/lit8 v9, v9, 0x1

    .line 397
    .line 398
    goto :goto_8

    .line 399
    :cond_d
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 400
    .line 401
    .line 402
    move-result-object v8

    .line 403
    const-string v9, "__DbAPI"

    .line 404
    .line 405
    invoke-virtual {v8, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v8

    .line 409
    const-string v9, "null cannot be cast to non-null type com.maxmpz.audioplayer.data.DbAPI"

    .line 410
    .line 411
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    check-cast v8, Lׅ/hr;

    .line 415
    .line 416
    invoke-interface {v8}, Lׅ/hr;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 417
    .line 418
    .line 419
    move-result-object v8

    .line 420
    invoke-virtual {v5}, Lׅ/s;->Н()Z

    .line 421
    .line 422
    .line 423
    move-result v9

    .line 424
    if-eqz v9, :cond_e

    .line 425
    .line 426
    new-instance v9, Lׅ/qe0;

    .line 427
    .line 428
    invoke-direct {v9, v5, v1, v12, v8}, Lׅ/qe0;-><init>(Lׅ/s;Lׅ/se0;Lkotlin/jvm/internal/Ref$BooleanRef;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 429
    .line 430
    .line 431
    goto :goto_9

    .line 432
    :cond_e
    move-object v9, v2

    .line 433
    :goto_9
    invoke-virtual {v5}, Lׅ/s;->K()Z

    .line 434
    .line 435
    .line 436
    move-result v10

    .line 437
    if-eqz v10, :cond_f

    .line 438
    .line 439
    new-instance v10, Lׅ/re0;

    .line 440
    .line 441
    const/4 v11, 0x0

    .line 442
    invoke-direct {v10, v1, v8, v5, v11}, Lׅ/re0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 443
    .line 444
    .line 445
    goto :goto_a

    .line 446
    :cond_f
    move-object v10, v2

    .line 447
    :goto_a
    iget-boolean v5, v7, Lׅ/k10;->A:Z

    .line 448
    .line 449
    const/4 v7, 0x2

    .line 450
    if-eqz v5, :cond_10

    .line 451
    .line 452
    new-instance v5, Lׅ/sm;

    .line 453
    .line 454
    invoke-direct {v5, v1, v7, v12}, Lׅ/sm;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 455
    .line 456
    .line 457
    move-object v11, v5

    .line 458
    :goto_b
    const/4 v5, 0x2

    .line 459
    goto :goto_c

    .line 460
    :cond_10
    move-object v11, v2

    .line 461
    goto :goto_b

    .line 462
    :goto_c
    const/4 v7, 0x1

    .line 463
    const/4 v8, 0x1

    .line 464
    move-object v5, v1

    .line 465
    const/4 v1, 0x2

    .line 466
    invoke-virtual/range {v5 .. v11}, Lׅ/se0;->X(Landroid/net/Uri;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V

    .line 467
    .line 468
    .line 469
    const v5, 0x7f08021e

    .line 470
    .line 471
    .line 472
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v5

    .line 476
    iget-boolean v6, v12, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 477
    .line 478
    if-eqz v6, :cond_11

    .line 479
    .line 480
    const v2, 0x7f080532

    .line 481
    .line 482
    .line 483
    invoke-virtual {v4, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    :cond_11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 488
    .line 489
    .line 490
    sget-object v6, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 491
    .line 492
    new-instance v7, Lׅ/m;

    .line 493
    .line 494
    const/4 v8, 0x7

    .line 495
    invoke-direct {v7, v3, v5, v2, v8}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 496
    .line 497
    .line 498
    invoke-virtual {v6, v7}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 499
    .line 500
    .line 501
    iget-boolean v2, v12, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 502
    .line 503
    if-eqz v2, :cond_12

    .line 504
    .line 505
    invoke-static {v4, v13}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 506
    .line 507
    .line 508
    move-result-object v2

    .line 509
    const/4 v9, 0x0

    .line 510
    invoke-interface {v2, v14, v9, v9, v15}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    const v2, 0x7f0d015c

    .line 514
    .line 515
    .line 516
    invoke-static {v4, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 517
    .line 518
    .line 519
    move-result-object v2

    .line 520
    const v3, 0x7f0d03c4

    .line 521
    .line 522
    .line 523
    invoke-interface {v2, v3, v9, v9, v15}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    new-instance v2, Lׅ/n3;

    .line 527
    .line 528
    invoke-direct {v2, v1}, Lׅ/n3;-><init>(I)V

    .line 529
    .line 530
    .line 531
    const-wide/16 v3, 0x7d0

    .line 532
    .line 533
    invoke-virtual {v6, v2, v3, v4}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 534
    .line 535
    .line 536
    :cond_12
    :goto_d
    return-void

    .line 537
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
