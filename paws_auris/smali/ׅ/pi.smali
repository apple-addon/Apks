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
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/ni;

    .line 11
    .line 12
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lׅ/nr1;

    .line 15
    .line 16
    move-object/from16 v3, p1

    .line 17
    .line 18
    check-cast v3, Lcom/auris/audioplayer/preference/SeekbarPreference;

    .line 19
    .line 20
    invoke-interface {v0}, Lkotlin/reflect/KProperty0;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Ljava/lang/Number;

    .line 25
    .line 26
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    invoke-virtual {v3, v4}, Lcom/auris/audioplayer/preference/SeekbarPreference;->setValue(I)V

    .line 31
    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-virtual {v3, v4}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 35
    .line 36
    .line 37
    new-instance v4, Lׅ/dr1;

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    invoke-direct {v4, v0, v5, v2}, Lׅ/dr1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 47
    .line 48
    return-object v0

    .line 49
    :pswitch_0
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lkotlin/jvm/internal/Ref$IntRef;

    .line 52
    .line 53
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v2, Lׅ/nr1;

    .line 56
    .line 57
    move-object/from16 v3, p1

    .line 58
    .line 59
    check-cast v3, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 60
    .line 61
    new-instance v4, Lׅ/lw1;

    .line 62
    .line 63
    invoke-direct {v4}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    iget v0, v0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 67
    .line 68
    if-gez v0, :cond_0

    .line 69
    .line 70
    const/4 v5, 0x0

    .line 71
    const/16 v6, 0x3e

    .line 72
    .line 73
    invoke-static {v5, v0, v6}, Lׅ/u31;->p(Ljava/lang/String;II)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    goto :goto_1

    .line 78
    :cond_0
    const-string v0, "-"

    .line 79
    .line 80
    :goto_1
    iget-object v2, v2, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 81
    .line 82
    const v5, 0x7f0809a0

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-static {v0, v2}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v4, v0}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3, v4}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :pswitch_1
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v0, Lׅ/nr1;

    .line 103
    .line 104
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v2, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 107
    .line 108
    move-object/from16 v3, p1

    .line 109
    .line 110
    check-cast v3, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 111
    .line 112
    iget-object v4, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 113
    .line 114
    const v5, 0x7f080430

    .line 115
    .line 116
    .line 117
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    const v5, 0x7f0800b4

    .line 122
    .line 123
    .line 124
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    const v5, 0x7f0800b5

    .line 129
    .line 130
    .line 131
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    const v5, 0x7f080610

    .line 136
    .line 137
    .line 138
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v10

    .line 142
    const/16 v14, 0x200

    .line 143
    .line 144
    const/4 v15, 0x0

    .line 145
    const/4 v4, 0x0

    .line 146
    const/4 v5, 0x0

    .line 147
    const/4 v8, 0x0

    .line 148
    const/4 v11, 0x0

    .line 149
    const/4 v12, 0x0

    .line 150
    const/4 v13, 0x0

    .line 151
    invoke-static/range {v3 .. v15}, Lcom/auris/audioplayer/preference/RawTextPreference;->setLines$default(Lcom/auris/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    new-instance v4, Lׅ/je;

    .line 155
    .line 156
    const/4 v5, 0x3

    .line 157
    invoke-direct {v4, v2, v5, v0}, Lׅ/je;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v3, v4}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 161
    .line 162
    .line 163
    goto :goto_0

    .line 164
    :pswitch_2
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v0, Lׅ/hv1;

    .line 167
    .line 168
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v2, Landroid/content/DialogInterface;

    .line 171
    .line 172
    move-object/from16 v3, p1

    .line 173
    .line 174
    check-cast v3, Landroid/content/Intent;

    .line 175
    .line 176
    iget-object v4, v0, Lׅ/hv1;->В:Lׅ/i;

    .line 177
    .line 178
    if-eqz v4, :cond_1

    .line 179
    .line 180
    invoke-virtual {v4}, Lׅ/i;->у()V

    .line 181
    .line 182
    .line 183
    :cond_1
    const/4 v4, 0x0

    .line 184
    iput-object v4, v0, Lׅ/hv1;->В:Lׅ/i;

    .line 185
    .line 186
    const-string v0, "null cannot be cast to non-null type com.auris.widget.app.PseudoAlertDialog"

    .line 187
    .line 188
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    check-cast v2, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 192
    .line 193
    if-eqz v3, :cond_2

    .line 194
    .line 195
    const v0, 0x7f080043

    .line 196
    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_2
    const v0, 0x7f0803e3

    .line 200
    .line 201
    .line 202
    :goto_2
    invoke-virtual {v2, v0}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(I)Lcom/auris/widget/PseudoAlertDialogAPI;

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
    check-cast v0, Lׅ/si0;

    .line 210
    .line 211
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast v2, Lׅ/x40;

    .line 214
    .line 215
    move-object/from16 v3, p1

    .line 216
    .line 217
    check-cast v3, Ljava/nio/ByteBuffer;

    .line 218
    .line 219
    invoke-virtual {v3}, Ljava/nio/Buffer;->remaining()I

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    const/16 v5, 0x8

    .line 224
    .line 225
    const/4 v6, 0x0

    .line 226
    if-ge v4, v5, :cond_3

    .line 227
    .line 228
    goto :goto_4

    .line 229
    :cond_3
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->getInt()I

    .line 230
    .line 231
    .line 232
    move-result v4

    .line 233
    if-gez v4, :cond_4

    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_4
    invoke-virtual {v3}, Ljava/nio/Buffer;->remaining()I

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    mul-int/lit8 v7, v4, 0x4

    .line 241
    .line 242
    add-int/lit8 v7, v7, 0x4

    .line 243
    .line 244
    if-ge v5, v7, :cond_5

    .line 245
    .line 246
    const-string v4, "IntArrayPref"

    .line 247
    .line 248
    iget v2, v2, Lׅ/x40;->X:I

    .line 249
    .line 250
    add-int/lit8 v2, v2, -0x1

    .line 251
    .line 252
    invoke-virtual {v3}, Ljava/nio/Buffer;->remaining()I

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    const-string v5, "parseImpl("

    .line 257
    .line 258
    const-string v8, ") FAIL remaining="

    .line 259
    .line 260
    const-string v9, " needed="

    .line 261
    .line 262
    invoke-static {v5, v2, v8, v3, v9}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    const-string v3, " me="

    .line 270
    .line 271
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 282
    .line 283
    .line 284
    goto :goto_4

    .line 285
    :cond_5
    new-array v6, v4, [I

    .line 286
    .line 287
    const/4 v0, 0x0

    .line 288
    :goto_3
    if-ge v0, v4, :cond_6

    .line 289
    .line 290
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->getInt()I

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    aput v2, v6, v0

    .line 295
    .line 296
    add-int/lit8 v0, v0, 0x1

    .line 297
    .line 298
    goto :goto_3

    .line 299
    :cond_6
    :goto_4
    return-object v6

    .line 300
    :pswitch_4
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 301
    .line 302
    check-cast v0, Lׅ/b60;

    .line 303
    .line 304
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 305
    .line 306
    check-cast v2, Lׅ/sl1;

    .line 307
    .line 308
    move-object/from16 v3, p1

    .line 309
    .line 310
    check-cast v3, Ljava/lang/String;

    .line 311
    .line 312
    iget-object v0, v0, Lׅ/b60;->B:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 313
    .line 314
    invoke-static {v3}, Lׅ/rl1;->b(Ljava/lang/String;)Z

    .line 315
    .line 316
    .line 317
    move-result v4

    .line 318
    const/4 v5, 0x1

    .line 319
    const/4 v6, 0x0

    .line 320
    if-eqz v4, :cond_7

    .line 321
    .line 322
    new-instance v0, Ljava/io/File;

    .line 323
    .line 324
    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 328
    .line 329
    .line 330
    move-result v2

    .line 331
    if-eqz v2, :cond_a

    .line 332
    .line 333
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 334
    .line 335
    .line 336
    move-result v0

    .line 337
    if-eqz v0, :cond_a

    .line 338
    .line 339
    goto :goto_8

    .line 340
    :cond_7
    invoke-static {v3}, Lׅ/rl1;->g(Ljava/lang/String;)Z

    .line 341
    .line 342
    .line 343
    move-result v4

    .line 344
    if-eqz v4, :cond_a

    .line 345
    .line 346
    invoke-virtual {v2, v0, v3}, Lׅ/sl1;->К(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 347
    .line 348
    .line 349
    move-result-object v8

    .line 350
    if-nez v8, :cond_8

    .line 351
    .line 352
    goto :goto_7

    .line 353
    :cond_8
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 354
    .line 355
    .line 356
    move-result-object v7

    .line 357
    sget-object v9, Lׅ/rl1;->B:[Ljava/lang/String;

    .line 358
    .line 359
    const/4 v11, 0x0

    .line 360
    const/4 v12, 0x0

    .line 361
    const/4 v10, 0x0

    .line 362
    invoke-virtual/range {v7 .. v12}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 363
    .line 364
    .line 365
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 366
    if-eqz v2, :cond_9

    .line 367
    .line 368
    :try_start_1
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    if-eqz v0, :cond_9

    .line 373
    .line 374
    const-string v0, "vnd.android.document/directory"

    .line 375
    .line 376
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 384
    if-eqz v0, :cond_9

    .line 385
    .line 386
    goto :goto_6

    .line 387
    :catchall_0
    move-exception v0

    .line 388
    move-object v4, v0

    .line 389
    :try_start_2
    invoke-interface {v2}, Landroid/database/Cursor;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 390
    .line 391
    .line 392
    goto :goto_5

    .line 393
    :catchall_1
    move-exception v0

    .line 394
    :try_start_3
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 395
    .line 396
    .line 397
    :goto_5
    throw v4

    .line 398
    :cond_9
    const/4 v5, 0x0

    .line 399
    :goto_6
    if-eqz v2, :cond_b

    .line 400
    .line 401
    invoke-interface {v2}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 402
    .line 403
    .line 404
    goto :goto_8

    .line 405
    :catchall_2
    const-string v0, "SAFUtilsContext"

    .line 406
    .line 407
    new-instance v2, Ljava/lang/StringBuilder;

    .line 408
    .line 409
    const-string v4, "isDirectorySAF path="

    .line 410
    .line 411
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v2

    .line 421
    const/4 v3, 0x0

    .line 422
    invoke-static {v0, v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 423
    .line 424
    .line 425
    :cond_a
    :goto_7
    const/4 v5, 0x0

    .line 426
    :cond_b
    :goto_8
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    return-object v0

    .line 431
    :pswitch_5
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 432
    .line 433
    move-object v2, v0

    .line 434
    check-cast v2, Lׅ/hw;

    .line 435
    .line 436
    iget-object v0, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 437
    .line 438
    check-cast v0, Lׅ/aw;

    .line 439
    .line 440
    move-object/from16 v3, p1

    .line 441
    .line 442
    check-cast v3, Ljava/io/IOException;

    .line 443
    .line 444
    const-string v4, "it"

    .line 445
    .line 446
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    monitor-enter v2

    .line 450
    :try_start_4
    invoke-virtual {v0}, Lׅ/aw;->А()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 451
    .line 452
    .line 453
    monitor-exit v2

    .line 454
    goto/16 :goto_0

    .line 455
    .line 456
    :catchall_3
    move-exception v0

    .line 457
    monitor-exit v2

    .line 458
    throw v0

    .line 459
    :pswitch_6
    iget-object v0, v1, Lׅ/pi;->A:Ljava/lang/Object;

    .line 460
    .line 461
    check-cast v0, Lׅ/oi;

    .line 462
    .line 463
    iget-object v2, v1, Lׅ/pi;->X:Ljava/lang/Object;

    .line 464
    .line 465
    check-cast v2, Lׅ/x40;

    .line 466
    .line 467
    move-object/from16 v3, p1

    .line 468
    .line 469
    check-cast v3, Ljava/nio/ByteBuffer;

    .line 470
    .line 471
    const-string v4, "ByteBufferPref"

    .line 472
    .line 473
    const-string v5, "parseImpl("

    .line 474
    .line 475
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->getInt()I

    .line 476
    .line 477
    .line 478
    move-result v6

    .line 479
    if-gez v6, :cond_c

    .line 480
    .line 481
    sget-object v0, Lׅ/ul1;->В:Ljava/nio/ByteBuffer;

    .line 482
    .line 483
    goto/16 :goto_d

    .line 484
    .line 485
    :cond_c
    invoke-virtual {v3}, Ljava/nio/Buffer;->remaining()I

    .line 486
    .line 487
    .line 488
    move-result v7

    .line 489
    add-int/lit8 v8, v6, 0x4

    .line 490
    .line 491
    if-ge v7, v8, :cond_d

    .line 492
    .line 493
    iget v2, v2, Lׅ/x40;->X:I

    .line 494
    .line 495
    add-int/lit8 v2, v2, -0x1

    .line 496
    .line 497
    invoke-virtual {v3}, Ljava/nio/Buffer;->remaining()I

    .line 498
    .line 499
    .line 500
    move-result v3

    .line 501
    const-string v6, ") FAIL remaining="

    .line 502
    .line 503
    const-string v7, " needed="

    .line 504
    .line 505
    invoke-static {v5, v2, v6, v3, v7}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    .line 508
    move-result-object v2

    .line 509
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    const-string v3, " me="

    .line 513
    .line 514
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 515
    .line 516
    .line 517
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 525
    .line 526
    .line 527
    sget-object v0, Lׅ/ul1;->В:Ljava/nio/ByteBuffer;

    .line 528
    .line 529
    goto :goto_d

    .line 530
    :cond_d
    const/high16 v7, 0x100000

    .line 531
    .line 532
    if-le v6, v7, :cond_e

    .line 533
    .line 534
    goto :goto_9

    .line 535
    :cond_e
    move v7, v6

    .line 536
    :goto_9
    sget-object v8, Lׅ/ul1;->В:Ljava/nio/ByteBuffer;

    .line 537
    .line 538
    if-eqz v8, :cond_f

    .line 539
    .line 540
    :goto_a
    move-object v0, v8

    .line 541
    goto :goto_b

    .line 542
    :cond_f
    invoke-static {v7}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 543
    .line 544
    .line 545
    move-result-object v8

    .line 546
    iget-object v0, v0, Lׅ/oi;->B:Ljava/nio/ByteOrder;

    .line 547
    .line 548
    invoke-virtual {v8, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 549
    .line 550
    .line 551
    goto :goto_a

    .line 552
    :goto_b
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 553
    .line 554
    .line 555
    invoke-virtual {v3}, Ljava/nio/Buffer;->limit()I

    .line 556
    .line 557
    .line 558
    move-result v8

    .line 559
    :try_start_5
    invoke-virtual {v3}, Ljava/nio/Buffer;->position()I

    .line 560
    .line 561
    .line 562
    move-result v9

    .line 563
    add-int/2addr v9, v7

    .line 564
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 565
    .line 566
    .line 567
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 568
    .line 569
    .line 570
    const/4 v9, 0x0

    .line 571
    invoke-virtual {v0, v9}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 572
    .line 573
    .line 574
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 575
    .line 576
    .line 577
    move-result v9

    .line 578
    invoke-virtual {v0, v9}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 579
    .line 580
    .line 581
    sub-int v9, v6, v7

    .line 582
    .line 583
    if-lez v9, :cond_10

    .line 584
    .line 585
    invoke-virtual {v3}, Ljava/nio/Buffer;->position()I

    .line 586
    .line 587
    .line 588
    move-result v10

    .line 589
    add-int/2addr v10, v9

    .line 590
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 591
    .line 592
    .line 593
    iget v2, v2, Lׅ/x40;->X:I

    .line 594
    .line 595
    add-int/lit8 v2, v2, -0x1

    .line 596
    .line 597
    new-instance v9, Ljava/lang/StringBuilder;

    .line 598
    .line 599
    invoke-direct {v9, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 603
    .line 604
    .line 605
    const-string v2, ") FORCED sizeForResult="

    .line 606
    .line 607
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 608
    .line 609
    .line 610
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 611
    .line 612
    .line 613
    const-string v2, " size="

    .line 614
    .line 615
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 616
    .line 617
    .line 618
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 619
    .line 620
    .line 621
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v2

    .line 625
    invoke-static {v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 626
    .line 627
    .line 628
    goto :goto_c

    .line 629
    :catchall_4
    move-exception v0

    .line 630
    goto :goto_e

    .line 631
    :cond_10
    :goto_c
    invoke-virtual {v3, v8}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 632
    .line 633
    .line 634
    :goto_d
    return-object v0

    .line 635
    :goto_e
    invoke-virtual {v3, v8}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 636
    .line 637
    .line 638
    throw v0

    .line 639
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
