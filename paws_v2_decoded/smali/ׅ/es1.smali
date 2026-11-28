.class public final synthetic Lׅ/es1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/fs1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/fs1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/es1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/es1;->B:Lׅ/fs1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 14

    .line 1
    iget p1, p0, Lׅ/es1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    const/4 v2, 0x0

    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lׅ/es1;->B:Lׅ/fs1;

    .line 10
    .line 11
    new-instance v3, Lׅ/ne0;

    .line 12
    .line 13
    iget-object p1, p1, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 14
    .line 15
    new-instance v4, Lׅ/tm;

    .line 16
    .line 17
    const/16 v5, 0x9

    .line 18
    .line 19
    invoke-direct {v4, v5}, Lׅ/tm;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v3, p1, v4}, Lׅ/ne0;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/tm;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, v3, Lׅ/ne0;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 26
    .line 27
    new-instance v4, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    sget-object v5, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 33
    .line 34
    iget v5, v5, Lׅ/zf0;->А:I

    .line 35
    .line 36
    const/16 v6, 0x110

    .line 37
    .line 38
    if-eq v5, v6, :cond_0

    .line 39
    .line 40
    const/16 v6, 0x111

    .line 41
    .line 42
    if-eq v5, v6, :cond_0

    .line 43
    .line 44
    const v5, 0x7f0802a6

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v5, "\n\n"

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    :cond_0
    sget-object v5, Lׅ/s10;->В:[Ljava/lang/String;

    .line 60
    .line 61
    const-string v6, "\n*."

    .line 62
    .line 63
    const/16 v7, 0x3c

    .line 64
    .line 65
    invoke-static {v5, v6, v0, v7}, Lkotlin/collections/ArraysKt;->о([Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-array v5, v1, [Ljava/lang/Object;

    .line 70
    .line 71
    aput-object v0, v5, v2

    .line 72
    .line 73
    const v0, 0x7f0806fb

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 84
    .line 85
    invoke-direct {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 86
    .line 87
    .line 88
    const p1, 0x7f0806fa

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    new-instance v0, Lׅ/le0;

    .line 104
    .line 105
    invoke-direct {v0, v3, v2}, Lׅ/le0;-><init>(Lׅ/ne0;I)V

    .line 106
    .line 107
    .line 108
    const v4, 0x7f080942

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v4, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    new-instance v0, Lׅ/jc;

    .line 116
    .line 117
    const/16 v4, 0x13

    .line 118
    .line 119
    invoke-direct {v0, v4}, Lׅ/jc;-><init>(I)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnActivityResultListener(Lׅ/s81;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    iput-object p1, v3, Lׅ/ne0;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 135
    .line 136
    return v2

    .line 137
    :pswitch_0
    iget-object p1, p0, Lׅ/es1;->B:Lׅ/fs1;

    .line 138
    .line 139
    new-instance v3, Lׅ/m10;

    .line 140
    .line 141
    iget-object p1, p1, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 142
    .line 143
    new-instance v4, Lׅ/tm;

    .line 144
    .line 145
    const/16 v5, 0xa

    .line 146
    .line 147
    invoke-direct {v4, v5}, Lׅ/tm;-><init>(I)V

    .line 148
    .line 149
    .line 150
    invoke-direct {v3, p1, v4}, Lׅ/m10;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/tm;)V

    .line 151
    .line 152
    .line 153
    const-string p1, "[^\\w\\d]"

    .line 154
    .line 155
    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iget-object v4, v3, Lׅ/m10;->x:Lׅ/mx1;

    .line 160
    .line 161
    if-eqz v4, :cond_1

    .line 162
    .line 163
    iput-boolean v1, v4, Lׅ/mx1;->А:Z

    .line 164
    .line 165
    :cond_1
    iput-object v0, v3, Lׅ/m10;->x:Lׅ/mx1;

    .line 166
    .line 167
    iget-object v0, v3, Lׅ/m10;->K:[Ljava/lang/String;

    .line 168
    .line 169
    iput v2, v3, Lׅ/m10;->Р:I

    .line 170
    .line 171
    iput v2, v3, Lׅ/m10;->P:I

    .line 172
    .line 173
    iget-object v4, v3, Lׅ/m10;->H:[I

    .line 174
    .line 175
    array-length v5, v4

    .line 176
    const/4 v6, 0x0

    .line 177
    :goto_0
    if-ge v6, v5, :cond_2

    .line 178
    .line 179
    iget v7, v3, Lׅ/m10;->р:I

    .line 180
    .line 181
    aput v7, v4, v6

    .line 182
    .line 183
    add-int/lit8 v6, v6, 0x1

    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_2
    array-length v4, v0

    .line 187
    const/4 v5, 0x0

    .line 188
    :goto_1
    const-string v6, ""

    .line 189
    .line 190
    if-ge v5, v4, :cond_3

    .line 191
    .line 192
    aput-object v6, v0, v5

    .line 193
    .line 194
    add-int/lit8 v5, v5, 0x1

    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_3
    iget-object v0, v3, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 198
    .line 199
    invoke-static {v0}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-interface {v0, v3}, Lׅ/bx1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 208
    .line 209
    .line 210
    new-instance v0, Lׅ/mx1;

    .line 211
    .line 212
    iget-object v4, v3, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 213
    .line 214
    invoke-virtual {v4}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    iget-object v5, v3, Lׅ/m10;->О:Lׅ/v8;

    .line 219
    .line 220
    invoke-direct {v0, v4, v5}, Lׅ/mx1;-><init>(Landroid/app/Application;Lׅ/v8;)V

    .line 221
    .line 222
    .line 223
    iput-object v0, v3, Lׅ/m10;->x:Lׅ/mx1;

    .line 224
    .line 225
    sget-object v4, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 226
    .line 227
    new-instance v5, Lׅ/Н;

    .line 228
    .line 229
    const/16 v7, 0x1c

    .line 230
    .line 231
    invoke-direct {v5, v7, v0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v4, v5}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 235
    .line 236
    .line 237
    new-instance v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 238
    .line 239
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 240
    .line 241
    .line 242
    iget-object v4, v3, Lׅ/m10;->y:Lׅ/s;

    .line 243
    .line 244
    invoke-virtual {v4}, Lׅ/s;->O()Z

    .line 245
    .line 246
    .line 247
    move-result v4

    .line 248
    iput-boolean v4, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 249
    .line 250
    const-string v4, "pa"

    .line 251
    .line 252
    const-string v5, "peq"

    .line 253
    .line 254
    if-ne v4, v5, :cond_4

    .line 255
    .line 256
    iget-object v4, v3, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 257
    .line 258
    invoke-virtual {v4}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    const v5, 0x7f0b013c

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    goto :goto_2

    .line 273
    :cond_4
    const/4 v4, -0x1

    .line 274
    :goto_2
    new-instance v5, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 275
    .line 276
    iget-object v7, v3, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 277
    .line 278
    invoke-direct {v5, v7}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 279
    .line 280
    .line 281
    const v7, 0x7f0806f8

    .line 282
    .line 283
    .line 284
    invoke-virtual {v5, v7}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 285
    .line 286
    .line 287
    move-result-object v5

    .line 288
    iget-object v7, v3, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 289
    .line 290
    iget-object v8, v3, Lׅ/m10;->y:Lׅ/s;

    .line 291
    .line 292
    invoke-virtual {v8}, Lׅ/s;->O()Z

    .line 293
    .line 294
    .line 295
    move-result v8

    .line 296
    if-eqz v8, :cond_5

    .line 297
    .line 298
    const v8, 0x7f080378

    .line 299
    .line 300
    .line 301
    goto :goto_3

    .line 302
    :cond_5
    const v8, 0x7f08037c

    .line 303
    .line 304
    .line 305
    :goto_3
    invoke-virtual {v7, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    invoke-virtual {v5, v7}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 310
    .line 311
    .line 312
    move-result-object v5

    .line 313
    invoke-virtual {v5, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setListHeight(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    iget-object v4, v3, Lׅ/m10;->y:Lׅ/s;

    .line 318
    .line 319
    iget-object v5, v3, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 320
    .line 321
    iget-object v8, v4, Lׅ/s;->A:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast v8, Ljava/util/ArrayList;

    .line 324
    .line 325
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 326
    .line 327
    .line 328
    move-result v8

    .line 329
    move v9, v8

    .line 330
    new-array v8, v9, [Ljava/lang/CharSequence;

    .line 331
    .line 332
    const/4 v10, 0x0

    .line 333
    :goto_4
    if-ge v10, v9, :cond_6

    .line 334
    .line 335
    iget-object v11, v4, Lׅ/s;->A:Ljava/lang/Object;

    .line 336
    .line 337
    check-cast v11, Ljava/util/ArrayList;

    .line 338
    .line 339
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v11

    .line 343
    check-cast v11, Lׅ/k10;

    .line 344
    .line 345
    iget v11, v11, Lׅ/k10;->B:I

    .line 346
    .line 347
    invoke-virtual {v5, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v11

    .line 351
    aput-object v11, v8, v10

    .line 352
    .line 353
    add-int/lit8 v10, v10, 0x1

    .line 354
    .line 355
    goto :goto_4

    .line 356
    :cond_6
    iget-object v4, v3, Lׅ/m10;->y:Lׅ/s;

    .line 357
    .line 358
    iget-object v4, v4, Lׅ/s;->A:Ljava/lang/Object;

    .line 359
    .line 360
    check-cast v4, Ljava/util/ArrayList;

    .line 361
    .line 362
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 363
    .line 364
    .line 365
    move-result v5

    .line 366
    new-array v9, v5, [Ljava/lang/CharSequence;

    .line 367
    .line 368
    const/4 v10, 0x0

    .line 369
    :goto_5
    if-ge v10, v5, :cond_8

    .line 370
    .line 371
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v11

    .line 375
    check-cast v11, Lׅ/k10;

    .line 376
    .line 377
    iget-boolean v11, v11, Lׅ/k10;->х:Z

    .line 378
    .line 379
    if-eqz v11, :cond_7

    .line 380
    .line 381
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v11

    .line 385
    check-cast v11, Lׅ/k10;

    .line 386
    .line 387
    iget v11, v11, Lׅ/k10;->y:I

    .line 388
    .line 389
    add-int/2addr v11, v1

    .line 390
    invoke-static {v11}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v11

    .line 394
    goto :goto_6

    .line 395
    :cond_7
    move-object v11, v6

    .line 396
    :goto_6
    aput-object v11, v9, v10

    .line 397
    .line 398
    add-int/lit8 v10, v10, 0x1

    .line 399
    .line 400
    goto :goto_5

    .line 401
    :cond_8
    iget-object v4, v3, Lׅ/m10;->y:Lׅ/s;

    .line 402
    .line 403
    iget-object v4, v4, Lׅ/s;->A:Ljava/lang/Object;

    .line 404
    .line 405
    check-cast v4, Ljava/util/ArrayList;

    .line 406
    .line 407
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 408
    .line 409
    .line 410
    move-result v5

    .line 411
    new-array v11, v5, [Z

    .line 412
    .line 413
    const/4 v6, 0x0

    .line 414
    :goto_7
    if-ge v6, v5, :cond_9

    .line 415
    .line 416
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v10

    .line 420
    check-cast v10, Lׅ/k10;

    .line 421
    .line 422
    iget-boolean v10, v10, Lׅ/k10;->A:Z

    .line 423
    .line 424
    aput-boolean v10, v11, v6

    .line 425
    .line 426
    add-int/lit8 v6, v6, 0x1

    .line 427
    .line 428
    goto :goto_7

    .line 429
    :cond_9
    iget-object v4, v3, Lׅ/m10;->y:Lׅ/s;

    .line 430
    .line 431
    iget-object v5, v4, Lׅ/s;->A:Ljava/lang/Object;

    .line 432
    .line 433
    check-cast v5, Ljava/util/ArrayList;

    .line 434
    .line 435
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 436
    .line 437
    .line 438
    move-result v5

    .line 439
    new-array v12, v5, [I

    .line 440
    .line 441
    const/4 v6, 0x0

    .line 442
    :goto_8
    if-ge v6, v5, :cond_b

    .line 443
    .line 444
    iget-object v10, v4, Lׅ/s;->A:Ljava/lang/Object;

    .line 445
    .line 446
    check-cast v10, Ljava/util/ArrayList;

    .line 447
    .line 448
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v10

    .line 452
    check-cast v10, Lׅ/k10;

    .line 453
    .line 454
    iget-boolean v10, v10, Lׅ/k10;->х:Z

    .line 455
    .line 456
    if-eqz v10, :cond_a

    .line 457
    .line 458
    const v10, 0x7f040027

    .line 459
    .line 460
    .line 461
    goto :goto_9

    .line 462
    :cond_a
    const/4 v10, 0x0

    .line 463
    :goto_9
    aput v10, v12, v6

    .line 464
    .line 465
    add-int/lit8 v6, v6, 0x1

    .line 466
    .line 467
    goto :goto_8

    .line 468
    :cond_b
    new-instance v13, Lׅ/l10;

    .line 469
    .line 470
    invoke-direct {v13, v3, v2, v0}, Lׅ/l10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    const/4 v10, 0x0

    .line 474
    invoke-virtual/range {v7 .. v13}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMultiChoiceItems([Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[Z[ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 475
    .line 476
    .line 477
    move-result-object v0

    .line 478
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    new-instance v4, Lׅ/z2;

    .line 483
    .line 484
    const/4 v5, 0x5

    .line 485
    invoke-direct {v4, v3, v5, p1}, Lׅ/z2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 486
    .line 487
    .line 488
    const p1, 0x7f0805c8

    .line 489
    .line 490
    .line 491
    invoke-virtual {v0, p1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 492
    .line 493
    .line 494
    move-result-object p1

    .line 495
    new-instance v0, Lׅ/jc;

    .line 496
    .line 497
    const/16 v4, 0xc

    .line 498
    .line 499
    invoke-direct {v0, v4}, Lׅ/jc;-><init>(I)V

    .line 500
    .line 501
    .line 502
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnActivityResultListener(Lׅ/s81;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 503
    .line 504
    .line 505
    move-result-object p1

    .line 506
    new-instance v0, Lׅ/ja;

    .line 507
    .line 508
    const/4 v4, 0x4

    .line 509
    invoke-direct {v0, v4, v3}, Lׅ/ja;-><init>(ILjava/lang/Object;)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 513
    .line 514
    .line 515
    move-result-object p1

    .line 516
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCancelable(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 517
    .line 518
    .line 519
    move-result-object p1

    .line 520
    new-instance v0, Lׅ/yf;

    .line 521
    .line 522
    const/4 v1, 0x3

    .line 523
    invoke-direct {v0, v1, v3}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    const v1, 0x7f080169

    .line 527
    .line 528
    .line 529
    invoke-virtual {p1, v2, v1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setProgressButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 530
    .line 531
    .line 532
    move-result-object p1

    .line 533
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 534
    .line 535
    .line 536
    move-result-object p1

    .line 537
    iput-object p1, v3, Lׅ/m10;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 538
    .line 539
    return v2

    .line 540
    nop

    .line 541
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
