.class public final synthetic Lׅ/ei;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ei;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 10

    .line 1
    iget v0, p0, Lׅ/ei;->В:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lׅ/yp1;

    .line 12
    .line 13
    instance-of v0, p2, Ljava/lang/Integer;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p2, Ljava/lang/Integer;

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v3}, Lׅ/js1;->h(Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p2, p1, Lׅ/js1;->B:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance v0, Lׅ/wr1;

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    invoke-direct {v0, p1, v1}, Lׅ/wr1;-><init>(Lׅ/js1;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 38
    .line 39
    .line 40
    :goto_0
    return v3

    .line 41
    :pswitch_0
    iget-object v0, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lׅ/xp1;

    .line 44
    .line 45
    instance-of v1, p2, Ljava/lang/Integer;

    .line 46
    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    check-cast p2, Ljava/lang/Integer;

    .line 53
    .line 54
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_2

    .line 59
    .line 60
    const/4 v1, 0x1

    .line 61
    :goto_1
    const/4 v4, 0x6

    .line 62
    if-gt v1, v4, :cond_2

    .line 63
    .line 64
    const-string v4, "notify_action"

    .line 65
    .line 66
    invoke-static {v1, v4}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_1

    .line 79
    .line 80
    iget-object v5, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 81
    .line 82
    invoke-virtual {v5, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    if-eqz v4, :cond_1

    .line 87
    .line 88
    instance-of v5, v4, Lcom/auris/audioplayer/preference/TagListPreference;

    .line 89
    .line 90
    if-eqz v5, :cond_1

    .line 91
    .line 92
    check-cast v4, Lcom/auris/audioplayer/preference/TagListPreference;

    .line 93
    .line 94
    invoke-virtual {v4}, Lcom/auris/audioplayer/preference/TagListPreference;->getIntValue()I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    if-ne v5, p2, :cond_1

    .line 99
    .line 100
    invoke-virtual {v4, v2}, Lcom/auris/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 101
    .line 102
    .line 103
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    invoke-virtual {v0, v3}, Lׅ/js1;->q(Z)V

    .line 107
    .line 108
    .line 109
    return v3

    .line 110
    :pswitch_1
    iget-object v0, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 111
    .line 112
    move-object v5, v0

    .line 113
    check-cast v5, Lׅ/yp1;

    .line 114
    .line 115
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    check-cast p2, Ljava/lang/Integer;

    .line 119
    .line 120
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    const-string v0, "rg_type"

    .line 125
    .line 126
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_4

    .line 135
    .line 136
    iget-object v4, v5, Lׅ/js1;->О:Lcom/auris/widget/MsgBus;

    .line 137
    .line 138
    sget-object p1, Lׅ/b40;->t:Lׅ/av1;

    .line 139
    .line 140
    iget v8, p1, Lׅ/qg0;->А:I

    .line 141
    .line 142
    const/4 v9, 0x0

    .line 143
    const v6, 0x7f0d00d4

    .line 144
    .line 145
    .line 146
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-eqz p1, :cond_3

    .line 154
    .line 155
    const/4 v2, 0x1

    .line 156
    :cond_3
    invoke-virtual {v5, v2}, Lׅ/yp1;->I(Z)V

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_4
    const-string p2, "rg_source"

    .line 161
    .line 162
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    if-eqz p2, :cond_5

    .line 171
    .line 172
    iget-object v4, v5, Lׅ/js1;->О:Lcom/auris/widget/MsgBus;

    .line 173
    .line 174
    sget-object p1, Lׅ/b40;->s:Lׅ/av1;

    .line 175
    .line 176
    iget p1, p1, Lׅ/qg0;->А:I

    .line 177
    .line 178
    const/4 v9, 0x0

    .line 179
    const v6, 0x7f0d00d4

    .line 180
    .line 181
    .line 182
    move v8, v7

    .line 183
    move v7, p1

    .line 184
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :goto_2
    return v3

    .line 188
    :cond_5
    new-instance p2, Ljava/lang/RuntimeException;

    .line 189
    .line 190
    new-instance v0, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    const-string v1, "bad key="

    .line 193
    .line 194
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw p2

    .line 212
    :pswitch_2
    iget-object p1, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast p1, Lׅ/ht1;

    .line 215
    .line 216
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 217
    .line 218
    const p2, 0x7f0d0034

    .line 219
    .line 220
    .line 221
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    const p2, 0x7f0d0206

    .line 226
    .line 227
    .line 228
    invoke-interface {p1, p2, v2, v2, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    return v3

    .line 232
    :pswitch_3
    iget-object p1, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast p1, Lׅ/yp1;

    .line 235
    .line 236
    check-cast p2, Ljava/lang/Boolean;

    .line 237
    .line 238
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 239
    .line 240
    .line 241
    move-result p2

    .line 242
    iget-object p1, p1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 243
    .line 244
    const-string v0, "queue_never_clear_on_add"

    .line 245
    .line 246
    invoke-virtual {p1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    if-eqz p1, :cond_6

    .line 251
    .line 252
    xor-int/2addr p2, v3

    .line 253
    invoke-virtual {p1, p2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 254
    .line 255
    .line 256
    :cond_6
    return v3

    .line 257
    :pswitch_4
    iget-object p1, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 258
    .line 259
    check-cast p1, Lׅ/ls1;

    .line 260
    .line 261
    iget-object p1, p1, Lׅ/js1;->р:Lcom/auris/widget/MsgBus;

    .line 262
    .line 263
    const p2, 0x7f0d0530

    .line 264
    .line 265
    .line 266
    invoke-interface {p1, p2, v2, v2, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    return v3

    .line 270
    :pswitch_5
    iget-object p1, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 271
    .line 272
    move-object v4, p1

    .line 273
    check-cast v4, Lׅ/yp1;

    .line 274
    .line 275
    iget-object p1, v4, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 276
    .line 277
    sget-object v0, Lׅ/b40;->n:Lׅ/xu1;

    .line 278
    .line 279
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 280
    .line 281
    if-nez v0, :cond_7

    .line 282
    .line 283
    const p2, 0x7f080482

    .line 284
    .line 285
    .line 286
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    const p2, 0x7f0805f2

    .line 291
    .line 292
    .line 293
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v6

    .line 297
    const p2, 0x7f0801b7

    .line 298
    .line 299
    .line 300
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    const p2, 0x7f08052c

    .line 305
    .line 306
    .line 307
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v8

    .line 311
    new-instance v9, Lׅ/yr1;

    .line 312
    .line 313
    invoke-direct {v9, v4, v2}, Lׅ/yr1;-><init>(Lׅ/yp1;I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual/range {v4 .. v9}, Lׅ/js1;->w(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 317
    .line 318
    .line 319
    goto :goto_4

    .line 320
    :cond_7
    check-cast p2, Ljava/lang/Boolean;

    .line 321
    .line 322
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 323
    .line 324
    .line 325
    move-result p2

    .line 326
    if-nez p2, :cond_8

    .line 327
    .line 328
    sget p2, Lׅ/kz;->В:I

    .line 329
    .line 330
    const-class p2, Lׅ/kz;

    .line 331
    .line 332
    monitor-enter p2

    .line 333
    :try_start_0
    sget-object v0, Lׅ/kz;->B:[Lׅ/ud;

    .line 334
    .line 335
    aget-object v0, v0, v2

    .line 336
    .line 337
    invoke-virtual {v0, p1, v2}, Lׅ/ud;->В(Landroid/content/Context;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 338
    .line 339
    .line 340
    monitor-exit p2

    .line 341
    const p2, 0x7f0d0035

    .line 342
    .line 343
    .line 344
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    const/4 v8, 0x0

    .line 349
    const/4 v9, 0x0

    .line 350
    const v6, 0x7f0d00f4

    .line 351
    .line 352
    .line 353
    const/4 v7, 0x0

    .line 354
    move-object v5, v4

    .line 355
    move-object v4, p1

    .line 356
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    goto :goto_3

    .line 360
    :catchall_0
    move-exception v0

    .line 361
    move-object p1, v0

    .line 362
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 363
    throw p1

    .line 364
    :cond_8
    :goto_3
    const/4 v2, 0x1

    .line 365
    :goto_4
    return v2

    .line 366
    :pswitch_6
    iget-object p1, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 367
    .line 368
    check-cast p1, Lׅ/yp1;

    .line 369
    .line 370
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 371
    .line 372
    .line 373
    check-cast p2, Ljava/lang/Boolean;

    .line 374
    .line 375
    invoke-virtual {p1, p2}, Lׅ/yp1;->L(Ljava/lang/Boolean;)V

    .line 376
    .line 377
    .line 378
    return v3

    .line 379
    :pswitch_7
    iget-object p1, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 380
    .line 381
    check-cast p1, Lׅ/yp1;

    .line 382
    .line 383
    iget-object p1, p1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 384
    .line 385
    const-string v0, "pause_in_call"

    .line 386
    .line 387
    invoke-virtual {p1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 388
    .line 389
    .line 390
    move-result-object p1

    .line 391
    if-eqz p1, :cond_a

    .line 392
    .line 393
    check-cast p2, Ljava/lang/Boolean;

    .line 394
    .line 395
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 396
    .line 397
    .line 398
    move-result p2

    .line 399
    if-eqz p2, :cond_9

    .line 400
    .line 401
    move-object p2, p1

    .line 402
    check-cast p2, Landroid/preference/TwoStatePreference;

    .line 403
    .line 404
    invoke-virtual {p2, v3}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {p1, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 408
    .line 409
    .line 410
    goto :goto_5

    .line 411
    :cond_9
    invoke-virtual {p1, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 412
    .line 413
    .line 414
    :cond_a
    :goto_5
    return v3

    .line 415
    :pswitch_8
    iget-object p1, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 416
    .line 417
    check-cast p1, Lׅ/pq1;

    .line 418
    .line 419
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 420
    .line 421
    const v0, 0x7f0d0036

    .line 422
    .line 423
    .line 424
    invoke-static {p1, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 425
    .line 426
    .line 427
    move-result-object p1

    .line 428
    check-cast p2, Ljava/lang/Boolean;

    .line 429
    .line 430
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 431
    .line 432
    .line 433
    move-result p2

    .line 434
    const v0, 0x7f0d00fa

    .line 435
    .line 436
    .line 437
    const v2, 0x7f0d0431

    .line 438
    .line 439
    .line 440
    invoke-interface {p1, v0, v2, p2, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 441
    .line 442
    .line 443
    return v3

    .line 444
    :pswitch_9
    iget-object p1, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 445
    .line 446
    check-cast p1, Lׅ/xp1;

    .line 447
    .line 448
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 449
    .line 450
    const p2, 0x7f0d015d

    .line 451
    .line 452
    .line 453
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 454
    .line 455
    .line 456
    move-result-object p1

    .line 457
    const p2, 0x7f0d005c

    .line 458
    .line 459
    .line 460
    invoke-interface {p1, p2, v2, v2, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 461
    .line 462
    .line 463
    return v3

    .line 464
    :pswitch_a
    iget-object v0, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 465
    .line 466
    check-cast v0, Lcom/auris/audioplayer/preference/BuiltinSkinsPreferenceCategory;

    .line 467
    .line 468
    sget v1, Lcom/auris/audioplayer/preference/BuiltinSkinsPreferenceCategory;->B:I

    .line 469
    .line 470
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 471
    .line 472
    .line 473
    check-cast p1, Lcom/auris/audioplayer/preference/SkinRadioPreference;

    .line 474
    .line 475
    invoke-virtual {p1}, Lcom/auris/audioplayer/preference/SkinRadioPreference;->getSkinInfo()Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 476
    .line 477
    .line 478
    move-result-object p1

    .line 479
    if-nez p1, :cond_b

    .line 480
    .line 481
    goto :goto_6

    .line 482
    :cond_b
    check-cast p2, Ljava/lang/Boolean;

    .line 483
    .line 484
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 485
    .line 486
    .line 487
    move-result p2

    .line 488
    if-eqz p2, :cond_c

    .line 489
    .line 490
    iget p2, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 491
    .line 492
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 493
    .line 494
    .line 495
    move-result-object v0

    .line 496
    invoke-static {v0}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 501
    .line 502
    .line 503
    move-result-object v1

    .line 504
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 505
    .line 506
    .line 507
    const-string v2, "theme_pak"

    .line 508
    .line 509
    iget-object p1, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 510
    .line 511
    invoke-virtual {v1, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 512
    .line 513
    .line 514
    const-string p1, "theme_id"

    .line 515
    .line 516
    invoke-virtual {v1, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 517
    .line 518
    .line 519
    const/high16 p1, 0x10000

    .line 520
    .line 521
    invoke-virtual {v1, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 522
    .line 523
    .line 524
    invoke-virtual {v0, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 525
    .line 526
    .line 527
    const/high16 p1, 0x10a0000

    .line 528
    .line 529
    const p2, 0x10a0001

    .line 530
    .line 531
    .line 532
    invoke-virtual {v0, p1, p2}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 533
    .line 534
    .line 535
    :cond_c
    const/4 v2, 0x1

    .line 536
    :goto_6
    return v2

    .line 537
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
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
