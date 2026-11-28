.class public final synthetic Lׅ/pk;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/pk;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/pk;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/pk;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/pk;->x:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    .line 1
    iget v0, p0, Lׅ/pk;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/pk;->A:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Lׅ/qr1;

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/pk;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/pk;->x:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 18
    .line 19
    iget-object v3, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v3, Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v3}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    goto/16 :goto_4

    .line 30
    .line 31
    :cond_0
    sget-object v4, Lׅ/c40;->p0:Lׅ/dy1;

    .line 32
    .line 33
    sget-object v5, Lׅ/c40;->K:[Lkotlin/reflect/KProperty;

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    aget-object v5, v5, v6

    .line 37
    .line 38
    iget-object v4, v4, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 39
    .line 40
    if-nez v4, :cond_1

    .line 41
    .line 42
    goto/16 :goto_4

    .line 43
    .line 44
    :cond_1
    array-length v5, v4

    .line 45
    const/4 v7, 0x2

    .line 46
    div-int/2addr v5, v7

    .line 47
    const/4 v8, 0x1

    .line 48
    sub-int/2addr v5, v8

    .line 49
    move-object v10, v4

    .line 50
    const/4 v9, 0x0

    .line 51
    :goto_0
    if-ltz v5, :cond_7

    .line 52
    .line 53
    mul-int/lit8 v11, v5, 0x2

    .line 54
    .line 55
    add-int/lit8 v12, v11, 0x1

    .line 56
    .line 57
    aget-object v12, v4, v12

    .line 58
    .line 59
    aget-object v13, v4, v11

    .line 60
    .line 61
    if-eqz v13, :cond_2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    const-string v13, ""

    .line 65
    .line 66
    :goto_1
    invoke-static {v12, v3}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result v12

    .line 70
    if-eqz v12, :cond_6

    .line 71
    .line 72
    const-string v12, "settings/audio_output_device_opts"

    .line 73
    .line 74
    invoke-virtual {v13, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v12

    .line 78
    if-eqz v12, :cond_6

    .line 79
    .line 80
    array-length v9, v4

    .line 81
    if-le v9, v7, :cond_5

    .line 82
    .line 83
    add-int/lit8 v9, v11, 0x2

    .line 84
    .line 85
    if-eqz v10, :cond_4

    .line 86
    .line 87
    if-ltz v11, :cond_3

    .line 88
    .line 89
    array-length v12, v10

    .line 90
    if-gt v9, v12, :cond_3

    .line 91
    .line 92
    if-gt v11, v9, :cond_3

    .line 93
    .line 94
    sub-int v12, v9, v11

    .line 95
    .line 96
    array-length v13, v10

    .line 97
    sub-int/2addr v13, v12

    .line 98
    invoke-static {v10, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v12

    .line 102
    array-length v13, v10

    .line 103
    sub-int/2addr v13, v9

    .line 104
    invoke-static {v10, v9, v12, v11, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 105
    .line 106
    .line 107
    move-object v10, v12

    .line 108
    check-cast v10, [Ljava/lang/String;

    .line 109
    .line 110
    const/4 v9, 0x1

    .line 111
    goto :goto_2

    .line 112
    :cond_3
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 113
    .line 114
    invoke-direct {v0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 115
    .line 116
    .line 117
    throw v0

    .line 118
    :cond_4
    new-instance v0, Ljava/lang/NullPointerException;

    .line 119
    .line 120
    const-string v1, "array"

    .line 121
    .line 122
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw v0

    .line 126
    :cond_5
    sget-object v10, Lׅ/rx1;->y:[Ljava/lang/String;

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_6
    :goto_2
    add-int/lit8 v5, v5, -0x1

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_7
    move v8, v9

    .line 133
    :goto_3
    if-eqz v8, :cond_8

    .line 134
    .line 135
    invoke-static {v10}, Lׅ/c40;->f([Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    sget-object v3, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 139
    .line 140
    invoke-virtual {v3, v6}, Lׅ/y40;->С(Z)V

    .line 141
    .line 142
    .line 143
    iget-object v3, v1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 144
    .line 145
    const v4, 0x7f0d015d

    .line 146
    .line 147
    .line 148
    invoke-static {v3, v4}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    const v4, 0x7f0d0644

    .line 153
    .line 154
    .line 155
    const/4 v5, 0x0

    .line 156
    invoke-interface {v3, v4, v6, v6, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    :cond_8
    :goto_4
    const/4 v3, 0x5

    .line 160
    invoke-static {v1, v3}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 161
    .line 162
    .line 163
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v2, Ljava/lang/String;

    .line 166
    .line 167
    invoke-static {v2}, Lׅ/su0;->x(Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 172
    .line 173
    move-object v5, v0

    .line 174
    check-cast v5, Ljava/lang/String;

    .line 175
    .line 176
    const/4 v7, 0x0

    .line 177
    const/16 v8, 0x1f4

    .line 178
    .line 179
    const-string v2, "SettingsHelperAudioOutputs2"

    .line 180
    .line 181
    const/4 v3, 0x0

    .line 182
    const/4 v6, 0x1

    .line 183
    invoke-virtual/range {v1 .. v8}, Lׅ/rq1;->V(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 184
    .line 185
    .line 186
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 187
    .line 188
    return-object v0

    .line 189
    :pswitch_0
    iget-object v0, p0, Lׅ/pk;->A:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast v0, Lׅ/mg1;

    .line 192
    .line 193
    iget-object v1, p0, Lׅ/pk;->X:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast v1, Landroid/app/Application;

    .line 196
    .line 197
    iget-object v2, p0, Lׅ/pk;->x:Ljava/lang/Object;

    .line 198
    .line 199
    check-cast v2, Lׅ/nr1;

    .line 200
    .line 201
    invoke-virtual {v0}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    iget v4, v2, Lׅ/nr1;->G:I

    .line 206
    .line 207
    iget-object v5, v2, Lׅ/nr1;->I:Ljava/lang/String;

    .line 208
    .line 209
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    const-string v3, "__RestProvider"

    .line 213
    .line 214
    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v6

    .line 218
    const-string v7, "null cannot be cast to non-null type com.auris.audioplayer.rest.RestProvider"

    .line 219
    .line 220
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    check-cast v6, Lcom/auris/audioplayer/rest/RestProvider;

    .line 224
    .line 225
    invoke-virtual {v6}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    const-wide/16 v8, 0x0

    .line 230
    .line 231
    if-nez v6, :cond_9

    .line 232
    .line 233
    move-wide v4, v8

    .line 234
    goto :goto_5

    .line 235
    :cond_9
    invoke-static {v6, v4, v5}, Lׅ/mf1;->Z0(Landroid/database/sqlite/SQLiteDatabase;ILjava/lang/String;)J

    .line 236
    .line 237
    .line 238
    move-result-wide v4

    .line 239
    :goto_5
    invoke-virtual {v0}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-static {v0, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    check-cast v0, Lcom/auris/audioplayer/rest/RestProvider;

    .line 254
    .line 255
    invoke-virtual {v0}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    const/4 v1, 0x0

    .line 260
    if-nez v0, :cond_a

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_a
    cmp-long v3, v4, v8

    .line 264
    .line 265
    if-eqz v3, :cond_b

    .line 266
    .line 267
    const-string v3, "RestEqPresets"

    .line 268
    .line 269
    const-string v6, "SELECT eq_presets.name FROM eq_presets WHERE eq_presets._id=?"

    .line 270
    .line 271
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v7

    .line 275
    filled-new-array {v7}, [Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v7

    .line 279
    :try_start_0
    invoke-static {v0, v3, v6, v7}, Lׅ/l2;->K(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 283
    goto :goto_6

    .line 284
    :catchall_0
    move-exception v0

    .line 285
    const-string v6, ""

    .line 286
    .line 287
    invoke-static {v3, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 288
    .line 289
    .line 290
    :cond_b
    :goto_6
    sget-object v0, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 291
    .line 292
    new-instance v3, Lׅ/sq1;

    .line 293
    .line 294
    invoke-direct {v3, v2, v4, v5, v1}, Lׅ/sq1;-><init>(Lׅ/nr1;JLjava/lang/String;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v0, v3}, Lׅ/eb0;->В(Ljava/lang/Runnable;)V

    .line 298
    .line 299
    .line 300
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 301
    .line 302
    return-object v0

    .line 303
    :pswitch_1
    iget-object v0, p0, Lׅ/pk;->A:Ljava/lang/Object;

    .line 304
    .line 305
    check-cast v0, Lׅ/ix;

    .line 306
    .line 307
    iget-object v1, p0, Lׅ/pk;->X:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v1, Landroid/view/ViewGroup;

    .line 310
    .line 311
    iget-object v2, p0, Lׅ/pk;->x:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v2, Lcom/auris/widget/player/DraggableSourceBehavior;

    .line 314
    .line 315
    if-eqz v1, :cond_c

    .line 316
    .line 317
    iget-object v3, v0, Lׅ/ix;->А:Lׅ/hx;

    .line 318
    .line 319
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 320
    .line 321
    .line 322
    :cond_c
    iget-boolean v1, v0, Lׅ/ix;->B:Z

    .line 323
    .line 324
    if-nez v1, :cond_d

    .line 325
    .line 326
    iget-object v0, v0, Lׅ/ix;->В:Landroid/view/View;

    .line 327
    .line 328
    const/high16 v1, 0x3f800000    # 1.0f

    .line 329
    .line 330
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 331
    .line 332
    .line 333
    :cond_d
    const/4 v0, 0x0

    .line 334
    iput-boolean v0, v2, Lcom/auris/widget/player/DraggableSourceBehavior;->p:Z

    .line 335
    .line 336
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 337
    .line 338
    return-object v0

    .line 339
    :pswitch_2
    iget-object v0, p0, Lׅ/pk;->A:Ljava/lang/Object;

    .line 340
    .line 341
    check-cast v0, Lokhttp3/CertificatePinner;

    .line 342
    .line 343
    iget-object v1, p0, Lׅ/pk;->X:Ljava/lang/Object;

    .line 344
    .line 345
    check-cast v1, Lokhttp3/Handshake;

    .line 346
    .line 347
    iget-object v2, p0, Lׅ/pk;->x:Ljava/lang/Object;

    .line 348
    .line 349
    check-cast v2, Lokhttp3/Address;

    .line 350
    .line 351
    invoke-virtual {v0}, Lokhttp3/CertificatePinner;->getCertificateChainCleaner$okhttp()Lׅ/ok;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v1}, Lokhttp3/Handshake;->peerCertificates()Ljava/util/List;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    invoke-virtual {v2}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    invoke-virtual {v0, v2, v1}, Lׅ/ok;->В(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    return-object v0

    .line 375
    :pswitch_3
    iget-object v0, p0, Lׅ/pk;->A:Ljava/lang/Object;

    .line 376
    .line 377
    check-cast v0, Lokhttp3/CertificatePinner;

    .line 378
    .line 379
    iget-object v1, p0, Lׅ/pk;->X:Ljava/lang/Object;

    .line 380
    .line 381
    check-cast v1, Ljava/util/List;

    .line 382
    .line 383
    iget-object v2, p0, Lׅ/pk;->x:Ljava/lang/Object;

    .line 384
    .line 385
    check-cast v2, Ljava/lang/String;

    .line 386
    .line 387
    iget-object v0, v0, Lokhttp3/CertificatePinner;->B:Lׅ/ok;

    .line 388
    .line 389
    if-eqz v0, :cond_e

    .line 390
    .line 391
    invoke-virtual {v0, v2, v1}, Lׅ/ok;->В(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    :cond_e
    new-instance v0, Ljava/util/ArrayList;

    .line 396
    .line 397
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 402
    .line 403
    .line 404
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 409
    .line 410
    .line 411
    move-result v2

    .line 412
    if-eqz v2, :cond_f

    .line 413
    .line 414
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    check-cast v2, Ljava/security/cert/Certificate;

    .line 419
    .line 420
    const-string v3, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    .line 421
    .line 422
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    check-cast v2, Ljava/security/cert/X509Certificate;

    .line 426
    .line 427
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    goto :goto_7

    .line 431
    :cond_f
    return-object v0

    .line 432
    nop

    .line 433
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
