.class public final Lru/rustore/sdk/pay/internal/hp$h8;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/hp;-><init>(Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/hp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/hp;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$h8;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 35

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/hp$h8;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->a:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "context"

    .line 8
    .line 9
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget v2, Lru/rustore/sdk/pay/R$raw;->sdk_pay_ministry_of_digital_root:I

    .line 13
    .line 14
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    sget v3, Lru/rustore/sdk/pay/R$raw;->sdk_pay_ministry_of_digital_sub:I

    .line 19
    .line 20
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    sget v4, Lru/rustore/sdk/pay/R$raw;->sdk_pay_ministry_of_digital_sub_2024:I

    .line 25
    .line 26
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    sget v5, Lru/rustore/sdk/pay/R$raw;->sdk_pay_ca_globalsign_root:I

    .line 31
    .line 32
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    sget v6, Lru/rustore/sdk/pay/R$raw;->sdk_pay_ca_globalsign_intermediate:I

    .line 37
    .line 38
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    sget v7, Lru/rustore/sdk/pay/R$raw;->sdk_pay_harica_dv_tls_rsa:I

    .line 43
    .line 44
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    sget v8, Lru/rustore/sdk/pay/R$raw;->sdk_pay_harica_tls_rsa_root:I

    .line 49
    .line 50
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    sget v9, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_isrg_root_x1:I

    .line 55
    .line 56
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    sget v10, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_isrg_root_x2:I

    .line 61
    .line 62
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v10

    .line 66
    sget v11, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_r10:I

    .line 67
    .line 68
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v11

    .line 72
    sget v12, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_r11:I

    .line 73
    .line 74
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v12

    .line 78
    sget v13, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_e5:I

    .line 79
    .line 80
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v13

    .line 84
    sget v14, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_e6:I

    .line 85
    .line 86
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v14

    .line 90
    sget v15, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_root_yr:I

    .line 91
    .line 92
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v15

    .line 96
    sget v16, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_yr1:I

    .line 97
    .line 98
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v16

    .line 102
    sget v17, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_yr2:I

    .line 103
    .line 104
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v17

    .line 108
    sget v18, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_yr3:I

    .line 109
    .line 110
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v18

    .line 114
    sget v19, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_root_ye:I

    .line 115
    .line 116
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v19

    .line 120
    sget v20, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_ye1:I

    .line 121
    .line 122
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v20

    .line 126
    sget v21, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_ye2:I

    .line 127
    .line 128
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v21

    .line 132
    sget v22, Lru/rustore/sdk/pay/R$raw;->sdk_pay_le_ye3:I

    .line 133
    .line 134
    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v22

    .line 138
    sget v23, Lru/rustore/sdk/pay/R$raw;->sdk_pay_gts_root_r1:I

    .line 139
    .line 140
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v23

    .line 144
    sget v24, Lru/rustore/sdk/pay/R$raw;->sdk_pay_gts_root_r4:I

    .line 145
    .line 146
    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v24

    .line 150
    sget v25, Lru/rustore/sdk/pay/R$raw;->sdk_pay_gts_wr1:I

    .line 151
    .line 152
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v25

    .line 156
    sget v26, Lru/rustore/sdk/pay/R$raw;->sdk_pay_gts_wr2:I

    .line 157
    .line 158
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v26

    .line 162
    sget v27, Lru/rustore/sdk/pay/R$raw;->sdk_pay_gts_wr3:I

    .line 163
    .line 164
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v27

    .line 168
    sget v28, Lru/rustore/sdk/pay/R$raw;->sdk_pay_gts_wr4:I

    .line 169
    .line 170
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v28

    .line 174
    sget v29, Lru/rustore/sdk/pay/R$raw;->sdk_pay_gts_we2:I

    .line 175
    .line 176
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    .line 178
    .line 179
    move-result-object v29

    .line 180
    sget v30, Lru/rustore/sdk/pay/R$raw;->sdk_pay_mail_ru_infrastructure_root:I

    .line 181
    .line 182
    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object v30

    .line 186
    sget v31, Lru/rustore/sdk/pay/R$raw;->sdk_pay_vk_ca:I

    .line 187
    .line 188
    invoke-static/range {v31 .. v31}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v31

    .line 192
    sget v32, Lru/rustore/sdk/pay/R$raw;->sdk_pay_vk_mail_ca:I

    .line 193
    .line 194
    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object v32

    .line 198
    move-object/from16 v33, v0

    .line 199
    .line 200
    const/16 v0, 0x1f

    .line 201
    .line 202
    new-array v0, v0, [Ljava/lang/Integer;

    .line 203
    .line 204
    const/16 v34, 0x0

    .line 205
    .line 206
    aput-object v2, v0, v34

    .line 207
    .line 208
    const/4 v2, 0x1

    .line 209
    aput-object v3, v0, v2

    .line 210
    .line 211
    const/4 v2, 0x2

    .line 212
    aput-object v4, v0, v2

    .line 213
    .line 214
    const/4 v2, 0x3

    .line 215
    aput-object v5, v0, v2

    .line 216
    .line 217
    const/4 v2, 0x4

    .line 218
    aput-object v6, v0, v2

    .line 219
    .line 220
    const/4 v2, 0x5

    .line 221
    aput-object v7, v0, v2

    .line 222
    .line 223
    const/4 v2, 0x6

    .line 224
    aput-object v8, v0, v2

    .line 225
    .line 226
    const/4 v2, 0x7

    .line 227
    aput-object v9, v0, v2

    .line 228
    .line 229
    const/16 v2, 0x8

    .line 230
    .line 231
    aput-object v10, v0, v2

    .line 232
    .line 233
    const/16 v2, 0x9

    .line 234
    .line 235
    aput-object v11, v0, v2

    .line 236
    .line 237
    const/16 v2, 0xa

    .line 238
    .line 239
    aput-object v12, v0, v2

    .line 240
    .line 241
    const/16 v2, 0xb

    .line 242
    .line 243
    aput-object v13, v0, v2

    .line 244
    .line 245
    const/16 v2, 0xc

    .line 246
    .line 247
    aput-object v14, v0, v2

    .line 248
    .line 249
    const/16 v2, 0xd

    .line 250
    .line 251
    aput-object v15, v0, v2

    .line 252
    .line 253
    const/16 v2, 0xe

    .line 254
    .line 255
    aput-object v16, v0, v2

    .line 256
    .line 257
    const/16 v2, 0xf

    .line 258
    .line 259
    aput-object v17, v0, v2

    .line 260
    .line 261
    const/16 v2, 0x10

    .line 262
    .line 263
    aput-object v18, v0, v2

    .line 264
    .line 265
    const/16 v2, 0x11

    .line 266
    .line 267
    aput-object v19, v0, v2

    .line 268
    .line 269
    const/16 v2, 0x12

    .line 270
    .line 271
    aput-object v20, v0, v2

    .line 272
    .line 273
    const/16 v2, 0x13

    .line 274
    .line 275
    aput-object v21, v0, v2

    .line 276
    .line 277
    const/16 v2, 0x14

    .line 278
    .line 279
    aput-object v22, v0, v2

    .line 280
    .line 281
    const/16 v2, 0x15

    .line 282
    .line 283
    aput-object v23, v0, v2

    .line 284
    .line 285
    const/16 v2, 0x16

    .line 286
    .line 287
    aput-object v24, v0, v2

    .line 288
    .line 289
    const/16 v2, 0x17

    .line 290
    .line 291
    aput-object v25, v0, v2

    .line 292
    .line 293
    const/16 v2, 0x18

    .line 294
    .line 295
    aput-object v26, v0, v2

    .line 296
    .line 297
    const/16 v2, 0x19

    .line 298
    .line 299
    aput-object v27, v0, v2

    .line 300
    .line 301
    const/16 v2, 0x1a

    .line 302
    .line 303
    aput-object v28, v0, v2

    .line 304
    .line 305
    const/16 v2, 0x1b

    .line 306
    .line 307
    aput-object v29, v0, v2

    .line 308
    .line 309
    const/16 v2, 0x1c

    .line 310
    .line 311
    aput-object v30, v0, v2

    .line 312
    .line 313
    const/16 v2, 0x1d

    .line 314
    .line 315
    aput-object v31, v0, v2

    .line 316
    .line 317
    const/16 v2, 0x1e

    .line 318
    .line 319
    aput-object v32, v0, v2

    .line 320
    .line 321
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->O([Ljava/lang/Object;)Ljava/util/List;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    new-instance v2, Ljava/util/ArrayList;

    .line 326
    .line 327
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 328
    .line 329
    .line 330
    move-result v3

    .line 331
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 332
    .line 333
    .line 334
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 339
    .line 340
    .line 341
    move-result v3

    .line 342
    if-eqz v3, :cond_0

    .line 343
    .line 344
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    check-cast v3, Ljava/lang/Number;

    .line 349
    .line 350
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 351
    .line 352
    .line 353
    move-result v3

    .line 354
    invoke-virtual/range {v33 .. v33}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    :try_start_0
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 363
    .line 364
    new-instance v5, Ljava/io/InputStreamReader;

    .line 365
    .line 366
    invoke-direct {v5, v3, v4}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 367
    .line 368
    .line 369
    invoke-static {v5}, Lkotlin/io/CloseableKt;->readText(Ljava/io/Reader;)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 373
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    goto :goto_0

    .line 380
    :catchall_0
    move-exception v0

    .line 381
    move-object v2, v0

    .line 382
    :try_start_1
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 383
    :catchall_1
    move-exception v0

    .line 384
    invoke-static {v3, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 385
    .line 386
    .line 387
    throw v0

    .line 388
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 389
    .line 390
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 394
    .line 395
    .line 396
    move-result v3

    .line 397
    const/4 v4, 0x0

    .line 398
    :cond_1
    :goto_1
    if-ge v4, v3, :cond_2

    .line 399
    .line 400
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v5

    .line 404
    add-int/lit8 v4, v4, 0x1

    .line 405
    .line 406
    move-object v6, v5

    .line 407
    check-cast v6, Ljava/lang/String;

    .line 408
    .line 409
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 410
    .line 411
    .line 412
    move-result v6

    .line 413
    if-lez v6, :cond_1

    .line 414
    .line 415
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    goto :goto_1

    .line 419
    :cond_2
    return-object v0
.end method
