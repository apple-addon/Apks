.class public final Lׅ/t8;
.super Lׅ/j01;
.source "_"


# instance fields
.field public final H:Ljava/lang/Object;

.field public final synthetic K:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/t8;->K:I

    iput-object p2, p0, Lׅ/t8;->H:Ljava/lang/Object;

    invoke-direct {p0}, Lׅ/j01;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/l20;Ljava/util/function/Predicate;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, Lׅ/t8;->K:I

    .line 2
    invoke-direct {p0}, Lׅ/j01;-><init>()V

    .line 3
    iput-object p2, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lׅ/j01;->X:Lׅ/l20;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)Z
    .locals 13

    .line 1
    iget v0, p0, Lׅ/t8;->K:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x1

    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Lׅ/wy1;

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Lׅ/О;

    .line 16
    .line 17
    invoke-virtual {p1}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :pswitch_0
    check-cast p1, Lׅ/em0;

    .line 28
    .line 29
    if-eqz p1, :cond_4

    .line 30
    .line 31
    invoke-virtual {p1}, Lׅ/em0;->А()Landroid/database/Cursor;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    iget-object v0, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Lׅ/vr1;

    .line 40
    .line 41
    invoke-virtual {p1}, Lׅ/em0;->А()Landroid/database/Cursor;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-object v1, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 46
    .line 47
    iget-object v3, v0, Lׅ/vr1;->m:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v3, Landroid/util/SparseArray;

    .line 50
    .line 51
    if-nez v3, :cond_0

    .line 52
    .line 53
    new-instance v3, Landroid/util/SparseArray;

    .line 54
    .line 55
    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v3, v0, Lׅ/vr1;->m:Ljava/lang/Object;

    .line 59
    .line 60
    const/high16 v6, 0x7f080000

    .line 61
    .line 62
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    const/16 v7, 0xa

    .line 67
    .line 68
    invoke-virtual {v3, v7, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v3, v0, Lׅ/vr1;->m:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v3, Landroid/util/SparseArray;

    .line 74
    .line 75
    const v6, 0x7f0809ab

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    const/4 v7, 0x5

    .line 83
    invoke-virtual {v3, v7, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object v3, v0, Lׅ/vr1;->m:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v3, Landroid/util/SparseArray;

    .line 89
    .line 90
    const v6, 0x7f0809aa

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-virtual {v3, v5, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iget-object v3, v0, Lׅ/vr1;->m:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v3, Landroid/util/SparseArray;

    .line 103
    .line 104
    const v6, 0x7f0809ac

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    const/16 v7, 0x14

    .line 112
    .line 113
    invoke-virtual {v3, v7, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object v3, v0, Lׅ/vr1;->m:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v3, Landroid/util/SparseArray;

    .line 119
    .line 120
    const v6, 0x7f080002

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    const/16 v7, 0xf

    .line 128
    .line 129
    invoke-virtual {v3, v7, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    iget-object v3, v0, Lׅ/vr1;->m:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v3, Landroid/util/SparseArray;

    .line 135
    .line 136
    const v6, 0x7f0809ad

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    const/16 v7, 0x8

    .line 144
    .line 145
    invoke-virtual {v3, v7, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_0
    const v3, 0x7f0803b6

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    iget-object v6, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 156
    .line 157
    const-string v7, "vis_rescan"

    .line 158
    .line 159
    invoke-virtual {v6, v7}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    if-eqz v6, :cond_4

    .line 164
    .line 165
    new-instance v7, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    :cond_1
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 171
    .line 172
    .line 173
    move-result v8

    .line 174
    if-eqz v8, :cond_2

    .line 175
    .line 176
    invoke-interface {p1, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 177
    .line 178
    .line 179
    move-result v8

    .line 180
    iget-object v9, v0, Lׅ/vr1;->m:Ljava/lang/Object;

    .line 181
    .line 182
    check-cast v9, Landroid/util/SparseArray;

    .line 183
    .line 184
    invoke-virtual {v9, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    check-cast v8, Ljava/lang/String;

    .line 189
    .line 190
    if-eqz v8, :cond_1

    .line 191
    .line 192
    invoke-interface {p1, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 193
    .line 194
    .line 195
    move-result v9

    .line 196
    invoke-static {v9}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v9

    .line 200
    new-array v10, v2, [Ljava/lang/Object;

    .line 201
    .line 202
    aput-object v8, v10, v4

    .line 203
    .line 204
    aput-object v9, v10, v5

    .line 205
    .line 206
    invoke-static {v3, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v8

    .line 210
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    const-string v8, ", "

    .line 214
    .line 215
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    goto :goto_0

    .line 219
    :cond_2
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 220
    .line 221
    .line 222
    move-result p1

    .line 223
    if-le p1, v2, :cond_3

    .line 224
    .line 225
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    sub-int/2addr p1, v2

    .line 230
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 231
    .line 232
    .line 233
    goto :goto_1

    .line 234
    :cond_3
    const p1, 0x7f0805bc

    .line 235
    .line 236
    .line 237
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    :goto_1
    invoke-virtual {v6, v7}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 245
    .line 246
    .line 247
    :cond_4
    return v5

    .line 248
    :pswitch_1
    check-cast p1, Lׅ/em0;

    .line 249
    .line 250
    iget-object v0, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 251
    .line 252
    move-object v6, v0

    .line 253
    check-cast v6, Lׅ/pq1;

    .line 254
    .line 255
    if-eqz p1, :cond_a

    .line 256
    .line 257
    invoke-virtual {p1}, Lׅ/em0;->А()Landroid/database/Cursor;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    if-eqz v7, :cond_9

    .line 262
    .line 263
    invoke-interface {v7}, Landroid/database/Cursor;->getCount()I

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-lez v0, :cond_9

    .line 268
    .line 269
    new-instance v8, Lׅ/qr;

    .line 270
    .line 271
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 272
    .line 273
    .line 274
    new-instance v9, Ljava/util/ArrayList;

    .line 275
    .line 276
    invoke-interface {v7}, Landroid/database/Cursor;->getCount()I

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    invoke-direct {v9, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 281
    .line 282
    .line 283
    new-instance v10, Ljava/util/ArrayList;

    .line 284
    .line 285
    invoke-interface {v7}, Landroid/database/Cursor;->getCount()I

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 290
    .line 291
    .line 292
    :cond_5
    :goto_2
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_8

    .line 297
    .line 298
    invoke-interface {v7, v1}, Landroid/database/Cursor;->isNull(I)Z

    .line 299
    .line 300
    .line 301
    move-result v0

    .line 302
    if-nez v0, :cond_7

    .line 303
    .line 304
    :try_start_0
    invoke-interface {v7, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    if-eqz v0, :cond_6

    .line 309
    .line 310
    new-instance v11, Lׅ/v81;

    .line 311
    .line 312
    invoke-direct {v11, v0}, Lׅ/v81;-><init>([B)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v8, v11}, Lׅ/qr;->х(Lׅ/v81;)Lׅ/pr;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    if-eqz v0, :cond_6

    .line 320
    .line 321
    invoke-static {v0, v4}, Lׅ/u31;->r(Lׅ/pr;Z)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 325
    goto :goto_3

    .line 326
    :catchall_0
    move-exception v0

    .line 327
    const-string v11, "SettingsHelperAudioEqu"

    .line 328
    .line 329
    const-string v12, ""

    .line 330
    .line 331
    invoke-static {v11, v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 332
    .line 333
    .line 334
    :cond_6
    move-object v0, v3

    .line 335
    goto :goto_3

    .line 336
    :cond_7
    invoke-interface {v7, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    :goto_3
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 341
    .line 342
    .line 343
    move-result v11

    .line 344
    if-nez v11, :cond_5

    .line 345
    .line 346
    invoke-interface {v7, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v11

    .line 350
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    goto :goto_2

    .line 357
    :cond_8
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 358
    .line 359
    .line 360
    move-result v0

    .line 361
    if-lez v0, :cond_9

    .line 362
    .line 363
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 364
    .line 365
    .line 366
    move-result v0

    .line 367
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 368
    .line 369
    .line 370
    move-result v1

    .line 371
    if-ne v0, v1, :cond_9

    .line 372
    .line 373
    new-instance v0, Landroid/content/Intent;

    .line 374
    .line 375
    const-string v1, "com.auris.equalizer.IMPORT_PRESETS"

    .line 376
    .line 377
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    const-string v1, "pak"

    .line 381
    .line 382
    iget-object v2, v6, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 383
    .line 384
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 389
    .line 390
    .line 391
    const-string v1, "names"

    .line 392
    .line 393
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 394
    .line 395
    .line 396
    move-result v3

    .line 397
    new-array v3, v3, [Ljava/lang/String;

    .line 398
    .line 399
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v3

    .line 403
    check-cast v3, [Ljava/lang/String;

    .line 404
    .line 405
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 406
    .line 407
    .line 408
    const-string v1, "presets"

    .line 409
    .line 410
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 411
    .line 412
    .line 413
    move-result v3

    .line 414
    new-array v3, v3, [Ljava/lang/String;

    .line 415
    .line 416
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v3

    .line 420
    check-cast v3, [Ljava/lang/String;

    .line 421
    .line 422
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 423
    .line 424
    .line 425
    invoke-static {v2}, Lׅ/qq0;->C(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v2, v0}, Lcom/auris/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 433
    .line 434
    .line 435
    :cond_9
    invoke-virtual {p1}, Lׅ/em0;->A()V

    .line 436
    .line 437
    .line 438
    :cond_a
    return v5

    .line 439
    :pswitch_2
    check-cast p1, Lׅ/cp1;

    .line 440
    .line 441
    iget-object v0, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 442
    .line 443
    check-cast v0, Lׅ/fs;

    .line 444
    .line 445
    iget-object v6, v0, Lׅ/fs;->В:Lcom/auris/audioplayer/rest/RestProvider;

    .line 446
    .line 447
    iget-object v7, p1, Lׅ/cp1;->X:Landroid/net/Uri;

    .line 448
    .line 449
    iget-object v8, p1, Lׅ/cp1;->В:[Ljava/lang/String;

    .line 450
    .line 451
    const/4 v11, 0x0

    .line 452
    const/4 v12, 0x0

    .line 453
    const/4 v9, 0x0

    .line 454
    const/4 v10, 0x0

    .line 455
    invoke-virtual/range {v6 .. v12}, Lcom/auris/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    iput-object v0, p1, Lׅ/cp1;->B:Landroid/database/Cursor;

    .line 460
    .line 461
    if-eqz v0, :cond_b

    .line 462
    .line 463
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 464
    .line 465
    .line 466
    :cond_b
    return v5

    .line 467
    :pswitch_3
    iget-object v0, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 468
    .line 469
    check-cast v0, Ljava/util/function/Predicate;

    .line 470
    .line 471
    invoke-interface {v0, p1}, Ljava/util/function/Predicate;->test(Ljava/lang/Object;)Z

    .line 472
    .line 473
    .line 474
    move-result p1

    .line 475
    return p1

    .line 476
    :pswitch_4
    check-cast p1, Lׅ/p00;

    .line 477
    .line 478
    iget-object p1, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 479
    .line 480
    check-cast p1, Lׅ/pk;

    .line 481
    .line 482
    invoke-virtual {p1}, Lׅ/pk;->invoke()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 486
    .line 487
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 488
    .line 489
    .line 490
    move-result p1

    .line 491
    return p1

    .line 492
    :pswitch_5
    check-cast p1, Lׅ/r10;

    .line 493
    .line 494
    iget-object v0, p1, Lׅ/r10;->А:Landroid/database/Cursor;

    .line 495
    .line 496
    if-nez v0, :cond_c

    .line 497
    .line 498
    goto :goto_4

    .line 499
    :cond_c
    move-object v3, p1

    .line 500
    :goto_4
    iget-object p1, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 501
    .line 502
    check-cast p1, Lcom/auris/audioplayer/widget/EqPresetsBehavior;

    .line 503
    .line 504
    invoke-virtual {p1, v3}, Lcom/auris/audioplayer/widget/EqPresetsBehavior;->В(Lׅ/r10;)V

    .line 505
    .line 506
    .line 507
    return v5

    .line 508
    :pswitch_6
    check-cast p1, Lׅ/em0;

    .line 509
    .line 510
    iget-object v0, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 511
    .line 512
    check-cast v0, Lׅ/sd;

    .line 513
    .line 514
    if-nez p1, :cond_d

    .line 515
    .line 516
    goto :goto_6

    .line 517
    :cond_d
    iput v1, v0, Lׅ/sd;->x:I

    .line 518
    .line 519
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 520
    .line 521
    .line 522
    move-result-wide v1

    .line 523
    iput-wide v1, v0, Lׅ/sd;->o:J

    .line 524
    .line 525
    iget-object v1, v0, Lׅ/sd;->P:Lׅ/md;

    .line 526
    .line 527
    invoke-virtual {v1}, Lׅ/f71;->у()Z

    .line 528
    .line 529
    .line 530
    move-result v1

    .line 531
    if-eqz v1, :cond_f

    .line 532
    .line 533
    iget-object v1, v0, Lׅ/sd;->С:Lׅ/em0;

    .line 534
    .line 535
    if-eqz v1, :cond_e

    .line 536
    .line 537
    if-eq v1, p1, :cond_e

    .line 538
    .line 539
    invoke-virtual {v0}, Lׅ/sd;->k0()V

    .line 540
    .line 541
    .line 542
    :cond_e
    invoke-virtual {v0, p1}, Lׅ/sd;->О(Lׅ/em0;)V

    .line 543
    .line 544
    .line 545
    goto :goto_5

    .line 546
    :cond_f
    invoke-virtual {v0}, Lׅ/sd;->k0()V

    .line 547
    .line 548
    .line 549
    iput-object p1, v0, Lׅ/sd;->С:Lׅ/em0;

    .line 550
    .line 551
    :goto_5
    const/4 v4, 0x1

    .line 552
    :goto_6
    return v4

    .line 553
    :pswitch_7
    check-cast p1, Lׅ/em0;

    .line 554
    .line 555
    iget-object v0, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 556
    .line 557
    check-cast v0, Lׅ/cd;

    .line 558
    .line 559
    if-eqz p1, :cond_11

    .line 560
    .line 561
    invoke-virtual {v0}, Lׅ/f71;->у()Z

    .line 562
    .line 563
    .line 564
    move-result v1

    .line 565
    if-eqz v1, :cond_10

    .line 566
    .line 567
    invoke-virtual {v0, p1}, Lׅ/cd;->a(Lׅ/em0;)V

    .line 568
    .line 569
    .line 570
    goto :goto_7

    .line 571
    :cond_10
    iput-object p1, v0, Lׅ/cd;->p:Lׅ/em0;

    .line 572
    .line 573
    :goto_7
    return v5

    .line 574
    :cond_11
    new-instance p1, Ljava/lang/AssertionError;

    .line 575
    .line 576
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 577
    .line 578
    .line 579
    throw p1

    .line 580
    :pswitch_8
    check-cast p1, Lׅ/rc;

    .line 581
    .line 582
    iget-object v0, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 583
    .line 584
    check-cast v0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;

    .line 585
    .line 586
    iget-object v1, p1, Lׅ/rc;->B:Landroid/database/Cursor;

    .line 587
    .line 588
    const-wide/16 v6, 0x0

    .line 589
    .line 590
    if-eqz v1, :cond_14

    .line 591
    .line 592
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 593
    .line 594
    .line 595
    move-result v2

    .line 596
    if-eqz v2, :cond_13

    .line 597
    .line 598
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 599
    .line 600
    .line 601
    move-result-wide v8

    .line 602
    iget-wide v10, v0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->i:J

    .line 603
    .line 604
    cmp-long v2, v10, v6

    .line 605
    .line 606
    if-eqz v2, :cond_12

    .line 607
    .line 608
    cmp-long v2, v10, v8

    .line 609
    .line 610
    if-eqz v2, :cond_12

    .line 611
    .line 612
    goto :goto_8

    .line 613
    :cond_12
    iget-object p1, p1, Lׅ/rc;->В:Ljava/lang/String;

    .line 614
    .line 615
    invoke-virtual {v0, p1, v8, v9}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->p(Ljava/lang/String;J)V

    .line 616
    .line 617
    .line 618
    invoke-virtual {v0}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->р()V

    .line 619
    .line 620
    .line 621
    const/4 v4, 0x1

    .line 622
    :cond_13
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 623
    .line 624
    .line 625
    :cond_14
    if-nez v4, :cond_15

    .line 626
    .line 627
    invoke-virtual {v0, v3, v6, v7}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->p(Ljava/lang/String;J)V

    .line 628
    .line 629
    .line 630
    :cond_15
    :goto_8
    return v5

    .line 631
    :pswitch_9
    check-cast p1, Lׅ/wy1;

    .line 632
    .line 633
    :try_start_1
    const-string p1, "pa"

    .line 634
    .line 635
    const-string v0, "pa"

    .line 636
    .line 637
    if-ne p1, v0, :cond_16

    .line 638
    .line 639
    iget-object p1, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 640
    .line 641
    check-cast p1, Lׅ/u8;

    .line 642
    .line 643
    iget-boolean v0, p1, Lׅ/u8;->B:Z

    .line 644
    .line 645
    if-nez v0, :cond_16

    .line 646
    .line 647
    iget-object p1, p1, Lׅ/u8;->В:Lcom/auris/app/base/BaseApplication;

    .line 648
    .line 649
    const-string v0, "__RestProvider"

    .line 650
    .line 651
    invoke-virtual {p1, v0}, Lcom/auris/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 652
    .line 653
    .line 654
    move-result-object p1

    .line 655
    const-string v0, "null cannot be cast to non-null type com.auris.audioplayer.rest.RestProvider"

    .line 656
    .line 657
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 658
    .line 659
    .line 660
    check-cast p1, Lcom/auris/audioplayer/rest/RestProvider;

    .line 661
    .line 662
    iget-object v0, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 663
    .line 664
    check-cast v0, Lׅ/u8;

    .line 665
    .line 666
    const-string v1, "com.auris.audioplayer.unlock"

    .line 667
    .line 668
    invoke-virtual {p1, v1}, Lcom/auris/audioplayer/rest/RestProvider;->А(Ljava/lang/String;)Z

    .line 669
    .line 670
    .line 671
    move-result p1

    .line 672
    iput-boolean p1, v0, Lׅ/u8;->B:Z

    .line 673
    .line 674
    goto :goto_9

    .line 675
    :catch_0
    move-exception v0

    .line 676
    move-object p1, v0

    .line 677
    goto :goto_c

    .line 678
    :cond_16
    :goto_9
    const-class p1, Lcom/auris/audioplayer/Sync;

    .line 679
    .line 680
    monitor-enter p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 681
    :try_start_2
    const-string v0, "c"

    .line 682
    .line 683
    invoke-static {v0}, Lcom/auris/audioplayer/Sync;->B(Ljava/lang/String;)V

    .line 684
    .line 685
    .line 686
    invoke-static {v5, v3}, Lcom/auris/audioplayer/Sync;->В(ILjava/lang/Object;)I

    .line 687
    .line 688
    .line 689
    move-result v0

    .line 690
    if-nez v0, :cond_17

    .line 691
    .line 692
    invoke-static {v5}, Lcom/auris/audioplayer/Sync;->native_close(I)V

    .line 693
    .line 694
    .line 695
    goto :goto_a

    .line 696
    :catchall_1
    move-exception v0

    .line 697
    goto :goto_b

    .line 698
    :cond_17
    :goto_a
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 699
    .line 700
    .line 701
    move-result-wide v0

    .line 702
    sput-wide v0, Lׅ/u8;->х:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 703
    .line 704
    :try_start_3
    monitor-exit p1

    .line 705
    goto :goto_d

    .line 706
    :goto_b
    monitor-exit p1

    .line 707
    throw v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 708
    :goto_c
    const-string v0, "AppLSHelper"

    .line 709
    .line 710
    const-string v1, ""

    .line 711
    .line 712
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 713
    .line 714
    .line 715
    :goto_d
    return v5

    .line 716
    nop

    .line 717
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public x(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    iget v0, p0, Lׅ/t8;->K:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lׅ/j01;->x(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    check-cast p1, Lׅ/em0;

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/t8;->H:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Lׅ/sd;

    .line 16
    .line 17
    iget v0, p1, Lׅ/sd;->x:I

    .line 18
    .line 19
    const/4 v1, -0x1

    .line 20
    const/4 v2, 0x1

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p1}, Lׅ/sd;->k0()V

    .line 25
    .line 26
    .line 27
    iput v2, p1, Lׅ/sd;->x:I

    .line 28
    .line 29
    const-wide/16 v0, 0x0

    .line 30
    .line 31
    iput-wide v0, p1, Lׅ/sd;->o:J

    .line 32
    .line 33
    iget-object v0, p1, Lׅ/sd;->c:Lׅ/w21;

    .line 34
    .line 35
    invoke-interface {v0, p1}, Lׅ/w21;->h(Lׅ/sd;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return v2

    .line 39
    :pswitch_1
    check-cast p1, Lׅ/em0;

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    return p1

    .line 43
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
