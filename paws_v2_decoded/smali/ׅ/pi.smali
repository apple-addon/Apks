.class public final synthetic Lׅ/pi;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/pi;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/pi;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/pi;->X:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/pi;->B:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/ni;

    .line 14
    .line 15
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Lׅ/zp1;

    .line 18
    .line 19
    move-object/from16 v5, p1

    .line 20
    .line 21
    check-cast v5, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;

    .line 22
    .line 23
    invoke-virtual {v5, v4}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 24
    .line 25
    .line 26
    const/16 v4, 0xa

    .line 27
    .line 28
    invoke-virtual {v5, v4}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setStepMinMax(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Lׅ/ni;->get()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Ljava/lang/Number;

    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-virtual {v5, v4}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 42
    .line 43
    .line 44
    new-instance v4, Lׅ/qp1;

    .line 45
    .line 46
    invoke-direct {v4, v0, v3, v2}, Lׅ/qp1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v5, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 53
    .line 54
    return-object v0

    .line 55
    :pswitch_0
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v0, Lkotlin/jvm/internal/Ref$IntRef;

    .line 58
    .line 59
    iget-object v3, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v3, Lׅ/zp1;

    .line 62
    .line 63
    move-object/from16 v4, p1

    .line 64
    .line 65
    check-cast v4, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 66
    .line 67
    new-instance v5, Lׅ/dw1;

    .line 68
    .line 69
    invoke-direct {v5}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    iget v0, v0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 73
    .line 74
    if-gez v0, :cond_0

    .line 75
    .line 76
    const/16 v6, 0x3e

    .line 77
    .line 78
    invoke-static {v2, v0, v6}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    goto :goto_1

    .line 83
    :cond_0
    const-string v0, "-"

    .line 84
    .line 85
    :goto_1
    iget-object v2, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 86
    .line 87
    const v3, 0x7f080a6a

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-static {v0, v2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v5, v0}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4, v5}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :pswitch_1
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v0, Lׅ/zp1;

    .line 108
    .line 109
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v2, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 112
    .line 113
    move-object/from16 v3, p1

    .line 114
    .line 115
    check-cast v3, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 116
    .line 117
    iget-object v4, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 118
    .line 119
    const v5, 0x7f0804ba

    .line 120
    .line 121
    .line 122
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    const v5, 0x7f080123

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    const v5, 0x7f080124

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v9

    .line 140
    const v5, 0x7f0806a2

    .line 141
    .line 142
    .line 143
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    const/16 v14, 0x200

    .line 148
    .line 149
    const/4 v15, 0x0

    .line 150
    const/4 v4, 0x0

    .line 151
    const/4 v5, 0x0

    .line 152
    const/4 v8, 0x0

    .line 153
    const/4 v11, 0x0

    .line 154
    const/4 v12, 0x0

    .line 155
    const/4 v13, 0x0

    .line 156
    invoke-static/range {v3 .. v15}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setLines$default(Lcom/maxmpz/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    new-instance v4, Lׅ/je;

    .line 160
    .line 161
    const/4 v5, 0x3

    .line 162
    invoke-direct {v4, v2, v5, v0}, Lׅ/je;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3, v4}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :pswitch_2
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast v0, Lׅ/ni;

    .line 172
    .line 173
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast v2, Lׅ/zp1;

    .line 176
    .line 177
    move-object/from16 v3, p1

    .line 178
    .line 179
    check-cast v3, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;

    .line 180
    .line 181
    invoke-interface {v0}, Lkotlin/reflect/KProperty0;->get()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    check-cast v5, Ljava/lang/Number;

    .line 186
    .line 187
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    invoke-virtual {v3, v5}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setValue(I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v3, v4}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 195
    .line 196
    .line 197
    new-instance v5, Lׅ/qp1;

    .line 198
    .line 199
    invoke-direct {v5, v0, v4, v2}, Lׅ/qp1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3, v5}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 203
    .line 204
    .line 205
    goto/16 :goto_0

    .line 206
    .line 207
    :pswitch_3
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v0, Lׅ/su1;

    .line 210
    .line 211
    iget-object v3, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast v3, Landroid/content/DialogInterface;

    .line 214
    .line 215
    move-object/from16 v4, p1

    .line 216
    .line 217
    check-cast v4, Landroid/content/Intent;

    .line 218
    .line 219
    iget-object v5, v0, Lׅ/su1;->В:Lׅ/i;

    .line 220
    .line 221
    if-eqz v5, :cond_1

    .line 222
    .line 223
    invoke-virtual {v5}, Lׅ/i;->К()V

    .line 224
    .line 225
    .line 226
    :cond_1
    iput-object v2, v0, Lׅ/su1;->В:Lׅ/i;

    .line 227
    .line 228
    const-string v0, "null cannot be cast to non-null type com.maxmpz.widget.app.PseudoAlertDialog"

    .line 229
    .line 230
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    check-cast v3, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 234
    .line 235
    if-eqz v4, :cond_2

    .line 236
    .line 237
    const v0, 0x7f080044

    .line 238
    .line 239
    .line 240
    goto :goto_2

    .line 241
    :cond_2
    const v0, 0x7f0803e3

    .line 242
    .line 243
    .line 244
    :goto_2
    invoke-virtual {v3, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 245
    .line 246
    .line 247
    goto/16 :goto_0

    .line 248
    .line 249
    :pswitch_4
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v0, Lׅ/bi0;

    .line 252
    .line 253
    iget-object v5, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 254
    .line 255
    check-cast v5, Lׅ/l30;

    .line 256
    .line 257
    move-object/from16 v6, p1

    .line 258
    .line 259
    check-cast v6, Ljava/nio/ByteBuffer;

    .line 260
    .line 261
    invoke-virtual {v6}, Ljava/nio/Buffer;->remaining()I

    .line 262
    .line 263
    .line 264
    move-result v7

    .line 265
    const/16 v8, 0x8

    .line 266
    .line 267
    if-ge v7, v8, :cond_3

    .line 268
    .line 269
    goto :goto_4

    .line 270
    :cond_3
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->getInt()I

    .line 271
    .line 272
    .line 273
    move-result v7

    .line 274
    if-gez v7, :cond_4

    .line 275
    .line 276
    goto :goto_4

    .line 277
    :cond_4
    invoke-virtual {v6}, Ljava/nio/Buffer;->remaining()I

    .line 278
    .line 279
    .line 280
    move-result v8

    .line 281
    mul-int/lit8 v9, v7, 0x4

    .line 282
    .line 283
    add-int/lit8 v9, v9, 0x4

    .line 284
    .line 285
    if-ge v8, v9, :cond_5

    .line 286
    .line 287
    const-string v4, "IntArrayPref"

    .line 288
    .line 289
    iget v5, v5, Lׅ/l30;->X:I

    .line 290
    .line 291
    sub-int/2addr v5, v3

    .line 292
    invoke-virtual {v6}, Ljava/nio/Buffer;->remaining()I

    .line 293
    .line 294
    .line 295
    move-result v3

    .line 296
    const-string v6, "parseImpl("

    .line 297
    .line 298
    const-string v7, ") FAIL remaining="

    .line 299
    .line 300
    const-string v8, " needed="

    .line 301
    .line 302
    invoke-static {v5, v3, v6, v7, v8}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    const-string v5, " me="

    .line 310
    .line 311
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 322
    .line 323
    .line 324
    goto :goto_4

    .line 325
    :cond_5
    new-array v2, v7, [I

    .line 326
    .line 327
    :goto_3
    if-ge v4, v7, :cond_6

    .line 328
    .line 329
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->getInt()I

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    aput v0, v2, v4

    .line 334
    .line 335
    add-int/lit8 v4, v4, 0x1

    .line 336
    .line 337
    goto :goto_3

    .line 338
    :cond_6
    :goto_4
    return-object v2

    .line 339
    :pswitch_5
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 340
    .line 341
    check-cast v0, Lׅ/q40;

    .line 342
    .line 343
    iget-object v5, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 344
    .line 345
    check-cast v5, Lׅ/gk1;

    .line 346
    .line 347
    move-object/from16 v6, p1

    .line 348
    .line 349
    check-cast v6, Ljava/lang/String;

    .line 350
    .line 351
    iget-object v0, v0, Lׅ/q40;->B:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 352
    .line 353
    invoke-static {v6}, Lׅ/fk1;->o(Ljava/lang/String;)Z

    .line 354
    .line 355
    .line 356
    move-result v7

    .line 357
    if-eqz v7, :cond_7

    .line 358
    .line 359
    new-instance v0, Ljava/io/File;

    .line 360
    .line 361
    invoke-direct {v0, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 365
    .line 366
    .line 367
    move-result v2

    .line 368
    if-eqz v2, :cond_a

    .line 369
    .line 370
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 371
    .line 372
    .line 373
    move-result v0

    .line 374
    if-eqz v0, :cond_a

    .line 375
    .line 376
    goto :goto_8

    .line 377
    :cond_7
    invoke-static {v6}, Lׅ/fk1;->с(Ljava/lang/String;)Z

    .line 378
    .line 379
    .line 380
    move-result v7

    .line 381
    if-eqz v7, :cond_a

    .line 382
    .line 383
    invoke-virtual {v5, v0, v6}, Lׅ/gk1;->Н(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 384
    .line 385
    .line 386
    move-result-object v9

    .line 387
    if-nez v9, :cond_8

    .line 388
    .line 389
    goto :goto_7

    .line 390
    :cond_8
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 391
    .line 392
    .line 393
    move-result-object v8

    .line 394
    sget-object v10, Lׅ/fk1;->B:[Ljava/lang/String;

    .line 395
    .line 396
    const/4 v12, 0x0

    .line 397
    const/4 v13, 0x0

    .line 398
    const/4 v11, 0x0

    .line 399
    invoke-virtual/range {v8 .. v13}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 400
    .line 401
    .line 402
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 403
    if-eqz v5, :cond_9

    .line 404
    .line 405
    :try_start_1
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    if-eqz v0, :cond_9

    .line 410
    .line 411
    const-string v0, "vnd.android.document/directory"

    .line 412
    .line 413
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v7

    .line 417
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 421
    if-eqz v0, :cond_9

    .line 422
    .line 423
    goto :goto_6

    .line 424
    :catchall_0
    move-exception v0

    .line 425
    move-object v3, v0

    .line 426
    :try_start_2
    invoke-interface {v5}, Landroid/database/Cursor;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 427
    .line 428
    .line 429
    goto :goto_5

    .line 430
    :catchall_1
    move-exception v0

    .line 431
    :try_start_3
    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 432
    .line 433
    .line 434
    :goto_5
    throw v3

    .line 435
    :cond_9
    const/4 v3, 0x0

    .line 436
    :goto_6
    if-eqz v5, :cond_b

    .line 437
    .line 438
    invoke-interface {v5}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 439
    .line 440
    .line 441
    goto :goto_8

    .line 442
    :catchall_2
    const-string v0, "SAFUtilsContext"

    .line 443
    .line 444
    new-instance v3, Ljava/lang/StringBuilder;

    .line 445
    .line 446
    const-string v5, "isDirectorySAF path="

    .line 447
    .line 448
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v3

    .line 458
    invoke-static {v0, v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 459
    .line 460
    .line 461
    :cond_a
    :goto_7
    const/4 v3, 0x0

    .line 462
    :cond_b
    :goto_8
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    return-object v0

    .line 467
    :pswitch_6
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 468
    .line 469
    move-object v2, v0

    .line 470
    check-cast v2, Lׅ/uu;

    .line 471
    .line 472
    iget-object v0, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 473
    .line 474
    check-cast v0, Lׅ/nu;

    .line 475
    .line 476
    move-object/from16 v3, p1

    .line 477
    .line 478
    check-cast v3, Ljava/io/IOException;

    .line 479
    .line 480
    const-string v4, "it"

    .line 481
    .line 482
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 483
    .line 484
    .line 485
    monitor-enter v2

    .line 486
    :try_start_4
    invoke-virtual {v0}, Lׅ/nu;->А()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 487
    .line 488
    .line 489
    monitor-exit v2

    .line 490
    goto/16 :goto_0

    .line 491
    .line 492
    :catchall_3
    move-exception v0

    .line 493
    monitor-exit v2

    .line 494
    throw v0

    .line 495
    :pswitch_7
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 496
    .line 497
    check-cast v0, Lׅ/oi;

    .line 498
    .line 499
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 500
    .line 501
    check-cast v2, Lׅ/l30;

    .line 502
    .line 503
    move-object/from16 v5, p1

    .line 504
    .line 505
    check-cast v5, Ljava/nio/ByteBuffer;

    .line 506
    .line 507
    const-string v6, "ByteBufferPref"

    .line 508
    .line 509
    const-string v7, "parseImpl("

    .line 510
    .line 511
    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->getInt()I

    .line 512
    .line 513
    .line 514
    move-result v8

    .line 515
    if-gez v8, :cond_c

    .line 516
    .line 517
    sget-object v0, Lׅ/ik1;->В:Ljava/nio/ByteBuffer;

    .line 518
    .line 519
    goto/16 :goto_d

    .line 520
    .line 521
    :cond_c
    invoke-virtual {v5}, Ljava/nio/Buffer;->remaining()I

    .line 522
    .line 523
    .line 524
    move-result v9

    .line 525
    add-int/lit8 v10, v8, 0x4

    .line 526
    .line 527
    if-ge v9, v10, :cond_d

    .line 528
    .line 529
    iget v2, v2, Lׅ/l30;->X:I

    .line 530
    .line 531
    sub-int/2addr v2, v3

    .line 532
    invoke-virtual {v5}, Ljava/nio/Buffer;->remaining()I

    .line 533
    .line 534
    .line 535
    move-result v3

    .line 536
    const-string v4, ") FAIL remaining="

    .line 537
    .line 538
    const-string v5, " needed="

    .line 539
    .line 540
    invoke-static {v2, v3, v7, v4, v5}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    const-string v3, " me="

    .line 548
    .line 549
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 550
    .line 551
    .line 552
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    .line 555
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 560
    .line 561
    .line 562
    sget-object v0, Lׅ/ik1;->В:Ljava/nio/ByteBuffer;

    .line 563
    .line 564
    goto :goto_d

    .line 565
    :cond_d
    const/high16 v9, 0x100000

    .line 566
    .line 567
    if-le v8, v9, :cond_e

    .line 568
    .line 569
    goto :goto_9

    .line 570
    :cond_e
    move v9, v8

    .line 571
    :goto_9
    sget-object v10, Lׅ/ik1;->В:Ljava/nio/ByteBuffer;

    .line 572
    .line 573
    if-eqz v10, :cond_f

    .line 574
    .line 575
    :goto_a
    move-object v0, v10

    .line 576
    goto :goto_b

    .line 577
    :cond_f
    invoke-static {v9}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 578
    .line 579
    .line 580
    move-result-object v10

    .line 581
    iget-object v0, v0, Lׅ/oi;->B:Ljava/nio/ByteOrder;

    .line 582
    .line 583
    invoke-virtual {v10, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 584
    .line 585
    .line 586
    goto :goto_a

    .line 587
    :goto_b
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v5}, Ljava/nio/Buffer;->limit()I

    .line 591
    .line 592
    .line 593
    move-result v10

    .line 594
    :try_start_5
    invoke-virtual {v5}, Ljava/nio/Buffer;->position()I

    .line 595
    .line 596
    .line 597
    move-result v11

    .line 598
    add-int/2addr v11, v9

    .line 599
    invoke-virtual {v5, v11}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 600
    .line 601
    .line 602
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 603
    .line 604
    .line 605
    invoke-virtual {v0, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 606
    .line 607
    .line 608
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 609
    .line 610
    .line 611
    move-result v4

    .line 612
    invoke-virtual {v0, v4}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 613
    .line 614
    .line 615
    sub-int v4, v8, v9

    .line 616
    .line 617
    if-lez v4, :cond_10

    .line 618
    .line 619
    invoke-virtual {v5}, Ljava/nio/Buffer;->position()I

    .line 620
    .line 621
    .line 622
    move-result v11

    .line 623
    add-int/2addr v11, v4

    .line 624
    invoke-virtual {v5, v11}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 625
    .line 626
    .line 627
    iget v2, v2, Lׅ/l30;->X:I

    .line 628
    .line 629
    sub-int/2addr v2, v3

    .line 630
    new-instance v3, Ljava/lang/StringBuilder;

    .line 631
    .line 632
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 633
    .line 634
    .line 635
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    const-string v2, ") FORCED sizeForResult="

    .line 639
    .line 640
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 641
    .line 642
    .line 643
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 644
    .line 645
    .line 646
    const-string v2, " size="

    .line 647
    .line 648
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 649
    .line 650
    .line 651
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 652
    .line 653
    .line 654
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object v2

    .line 658
    invoke-static {v6, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 659
    .line 660
    .line 661
    goto :goto_c

    .line 662
    :catchall_4
    move-exception v0

    .line 663
    goto :goto_e

    .line 664
    :cond_10
    :goto_c
    invoke-virtual {v5, v10}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 665
    .line 666
    .line 667
    :goto_d
    return-object v0

    .line 668
    :goto_e
    invoke-virtual {v5, v10}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 669
    .line 670
    .line 671
    throw v0

    .line 672
    nop

    .line 673
    :pswitch_data_0
    .packed-switch 0x0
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
