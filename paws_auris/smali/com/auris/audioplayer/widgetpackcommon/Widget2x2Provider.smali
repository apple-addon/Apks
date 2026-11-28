.class public final Lcom/auris/audioplayer/widgetpackcommon/Widget2x2Provider;
.super Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;
.source "_"


# static fields
.field public static final с:Lׅ/py;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/py;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-direct {v0, v2, v1}, Lׅ/py;-><init>(IZ)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/auris/audioplayer/widgetpackcommon/Widget2x2Provider;->с:Lׅ/py;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x19

    .line 5
    .line 6
    iput v0, p0, Lcom/auris/audioplayer/widgetpackcommon/В;->y:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final C(Lׅ/da2;)I
    .locals 1

    .line 1
    const/16 v0, 0x4000

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lׅ/da2;->х(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const p1, 0x7f04021a

    .line 10
    .line 11
    .line 12
    return p1

    .line 13
    :cond_0
    const p1, 0x7f04021f

    .line 14
    .line 15
    .line 16
    return p1
.end method

.method public final K(Lׅ/ga2;Lׅ/da2;)I
    .locals 2

    .line 1
    invoke-static {p1, p2}, Lcom/auris/audioplayer/widgetpackcommon/В;->h(Lׅ/ga2;Lׅ/da2;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const p2, 0x7f04021d

    .line 8
    .line 9
    .line 10
    const v0, 0x7f04021e

    .line 11
    .line 12
    .line 13
    const v1, 0x7f04021c

    .line 14
    .line 15
    .line 16
    invoke-static {p1, v1, p2, v0}, Lcom/auris/audioplayer/widgetpackcommon/В;->b(Lׅ/ga2;III)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    const p1, 0x7f04021b

    .line 22
    .line 23
    .line 24
    return p1
.end method

.method public final c()Lׅ/da2;
    .locals 1

    .line 1
    new-instance v0, Lׅ/y92;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/da2;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final d(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 23

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    move-object/from16 v6, p3

    .line 4
    .line 5
    check-cast v6, Lׅ/y92;

    .line 6
    .line 7
    iget v1, v6, Lׅ/da2;->x:I

    .line 8
    .line 9
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 10
    .line 11
    .line 12
    move-result v7

    .line 13
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v8

    .line 17
    iget v1, v6, Lׅ/da2;->A:I

    .line 18
    .line 19
    and-int/lit16 v1, v1, 0x200

    .line 20
    .line 21
    const/4 v10, 0x0

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const/4 v11, 0x1

    .line 25
    :goto_0
    move-object/from16 v1, p2

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const/4 v11, 0x0

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    invoke-static {v1, v6}, Lcom/auris/audioplayer/widgetpackcommon/В;->h(Lׅ/ga2;Lׅ/da2;)Z

    .line 31
    .line 32
    .line 33
    move-result v12

    .line 34
    invoke-virtual {v8}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget v13, v1, Landroid/util/DisplayMetrics;->density:F

    .line 39
    .line 40
    const/high16 v1, 0x40800000    # 4.0f

    .line 41
    .line 42
    mul-float v1, v1, v13

    .line 43
    .line 44
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    const v2, 0x7f0b045d

    .line 49
    .line 50
    .line 51
    invoke-virtual {v8, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    sget-boolean v14, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 56
    .line 57
    if-eqz v14, :cond_1

    .line 58
    .line 59
    iget v3, v6, Lׅ/da2;->р:I

    .line 60
    .line 61
    if-lez v3, :cond_1

    .line 62
    .line 63
    move v3, v2

    .line 64
    goto :goto_2

    .line 65
    :cond_1
    const/4 v3, 0x0

    .line 66
    :goto_2
    if-nez v3, :cond_2

    .line 67
    .line 68
    move v4, v2

    .line 69
    goto :goto_3

    .line 70
    :cond_2
    const/4 v4, 0x0

    .line 71
    :goto_3
    iget v5, v6, Lׅ/da2;->X:I

    .line 72
    .line 73
    const v15, 0x7f0d0338

    .line 74
    .line 75
    .line 76
    const-string v9, "setBackgroundResource"

    .line 77
    .line 78
    packed-switch v5, :pswitch_data_0

    .line 79
    .line 80
    .line 81
    if-eqz v14, :cond_3

    .line 82
    .line 83
    invoke-virtual {v0, v15, v9, v10}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    const/4 v2, 0x0

    .line 87
    const/4 v5, 0x1

    .line 88
    invoke-virtual {v0, v15, v2, v5}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 89
    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_3
    const/4 v5, 0x1

    .line 93
    const v2, 0x7f020677

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 97
    .line 98
    .line 99
    const v3, 0x7f0d033a

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v3, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 103
    .line 104
    .line 105
    :goto_4
    move v15, v1

    .line 106
    const v1, 0x7f0d0338

    .line 107
    .line 108
    .line 109
    const/4 v2, 0x0

    .line 110
    const/4 v3, 0x0

    .line 111
    const/4 v4, 0x0

    .line 112
    :goto_5
    const v5, 0x7f0d033a

    .line 113
    .line 114
    .line 115
    const/4 v9, 0x0

    .line 116
    const/16 v16, 0x0

    .line 117
    .line 118
    const v17, 0x7f0d06bf

    .line 119
    .line 120
    .line 121
    const v18, 0x7f0d06c0

    .line 122
    .line 123
    .line 124
    goto/16 :goto_a

    .line 125
    .line 126
    :pswitch_0
    const/4 v5, 0x1

    .line 127
    if-eqz v14, :cond_4

    .line 128
    .line 129
    const v2, 0x7f0205ec

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v15, v9, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 133
    .line 134
    .line 135
    iget v2, v6, Lׅ/da2;->o:I

    .line 136
    .line 137
    invoke-static {v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    int-to-float v2, v2

    .line 142
    invoke-virtual {v0, v15, v2, v5}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 143
    .line 144
    .line 145
    :goto_6
    const v9, 0x7f0d033a

    .line 146
    .line 147
    .line 148
    goto/16 :goto_8

    .line 149
    .line 150
    :cond_4
    iget v2, v6, Lׅ/da2;->o:I

    .line 151
    .line 152
    invoke-static {v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->n(IZ)I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    invoke-virtual {v0, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 157
    .line 158
    .line 159
    iget v2, v6, Lׅ/da2;->o:I

    .line 160
    .line 161
    invoke-static {v6, v7, v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->s(Lׅ/da2;IIZ)I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    const v5, 0x7f0d033a

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, v5, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 169
    .line 170
    .line 171
    :goto_7
    const/4 v5, 0x1

    .line 172
    goto :goto_6

    .line 173
    :pswitch_1
    if-eqz v14, :cond_5

    .line 174
    .line 175
    const v2, 0x7f0205f5

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v15, v9, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 179
    .line 180
    .line 181
    iget v2, v6, Lׅ/da2;->o:I

    .line 182
    .line 183
    const/4 v5, 0x1

    .line 184
    invoke-static {v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    int-to-float v2, v2

    .line 189
    invoke-virtual {v0, v15, v2, v5}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 190
    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_5
    iget v2, v6, Lׅ/da2;->o:I

    .line 194
    .line 195
    invoke-static {v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->q(IZ)I

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    invoke-virtual {v0, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 200
    .line 201
    .line 202
    iget v2, v6, Lׅ/da2;->o:I

    .line 203
    .line 204
    invoke-static {v6, v7, v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->u(Lׅ/da2;IIZ)I

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    const v5, 0x7f0d033a

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v5, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 212
    .line 213
    .line 214
    goto :goto_7

    .line 215
    :pswitch_2
    if-eqz v14, :cond_6

    .line 216
    .line 217
    const v2, 0x7f0205ec

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0, v15, v9, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 221
    .line 222
    .line 223
    iget v2, v6, Lׅ/da2;->o:I

    .line 224
    .line 225
    const/4 v5, 0x1

    .line 226
    invoke-static {v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    int-to-float v2, v2

    .line 231
    invoke-virtual {v0, v15, v2, v5}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 232
    .line 233
    .line 234
    goto :goto_6

    .line 235
    :cond_6
    const/4 v5, 0x1

    .line 236
    iget v2, v6, Lׅ/da2;->o:I

    .line 237
    .line 238
    invoke-static {v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->n(IZ)I

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    invoke-virtual {v0, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 243
    .line 244
    .line 245
    iget v2, v6, Lׅ/da2;->o:I

    .line 246
    .line 247
    invoke-static {v6, v7, v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->s(Lׅ/da2;IIZ)I

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    const v9, 0x7f0d033a

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0, v9, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 255
    .line 256
    .line 257
    goto :goto_8

    .line 258
    :pswitch_3
    const/4 v5, 0x1

    .line 259
    if-eqz v14, :cond_7

    .line 260
    .line 261
    const v2, 0x7f0205f5

    .line 262
    .line 263
    .line 264
    invoke-virtual {v0, v15, v9, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 265
    .line 266
    .line 267
    iget v2, v6, Lׅ/da2;->o:I

    .line 268
    .line 269
    invoke-static {v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    int-to-float v2, v2

    .line 274
    invoke-virtual {v0, v15, v2, v5}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 275
    .line 276
    .line 277
    goto/16 :goto_6

    .line 278
    .line 279
    :cond_7
    iget v2, v6, Lׅ/da2;->o:I

    .line 280
    .line 281
    invoke-static {v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->q(IZ)I

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    invoke-virtual {v0, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 286
    .line 287
    .line 288
    iget v2, v6, Lׅ/da2;->o:I

    .line 289
    .line 290
    invoke-static {v6, v7, v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->u(Lׅ/da2;IIZ)I

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    const v9, 0x7f0d033a

    .line 295
    .line 296
    .line 297
    invoke-virtual {v0, v9, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 298
    .line 299
    .line 300
    goto :goto_8

    .line 301
    :pswitch_4
    const/4 v5, 0x1

    .line 302
    if-eqz v14, :cond_8

    .line 303
    .line 304
    const v2, 0x7f0205d2

    .line 305
    .line 306
    .line 307
    invoke-virtual {v0, v15, v9, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 308
    .line 309
    .line 310
    iget v2, v6, Lׅ/da2;->o:I

    .line 311
    .line 312
    invoke-static {v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 313
    .line 314
    .line 315
    move-result v2

    .line 316
    int-to-float v2, v2

    .line 317
    invoke-virtual {v0, v15, v2, v5}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 318
    .line 319
    .line 320
    goto/16 :goto_6

    .line 321
    .line 322
    :cond_8
    iget v2, v6, Lׅ/da2;->o:I

    .line 323
    .line 324
    invoke-static {v2}, Lcom/auris/audioplayer/widgetpackcommon/В;->H(I)I

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    invoke-virtual {v0, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 329
    .line 330
    .line 331
    iget v2, v6, Lׅ/da2;->o:I

    .line 332
    .line 333
    invoke-static {v6, v7, v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->t(Lׅ/da2;IIZ)I

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    const v9, 0x7f0d033a

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0, v9, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 341
    .line 342
    .line 343
    :goto_8
    move v15, v1

    .line 344
    const v1, 0x7f0d0338

    .line 345
    .line 346
    .line 347
    const/4 v2, 0x0

    .line 348
    goto/16 :goto_5

    .line 349
    .line 350
    :pswitch_5
    const/4 v5, 0x1

    .line 351
    const v18, 0x7f0d033a

    .line 352
    .line 353
    .line 354
    add-int/2addr v2, v5

    .line 355
    if-eqz v14, :cond_9

    .line 356
    .line 357
    const v1, 0x7f0205d2

    .line 358
    .line 359
    .line 360
    const v4, 0x7f0d06bf

    .line 361
    .line 362
    .line 363
    invoke-virtual {v0, v4, v9, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 364
    .line 365
    .line 366
    iget v1, v6, Lׅ/da2;->o:I

    .line 367
    .line 368
    invoke-static {v1, v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    int-to-float v1, v1

    .line 373
    invoke-virtual {v0, v4, v1, v5}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 374
    .line 375
    .line 376
    const v5, 0x7f0d06c0

    .line 377
    .line 378
    .line 379
    goto :goto_9

    .line 380
    :cond_9
    const v4, 0x7f0d06bf

    .line 381
    .line 382
    .line 383
    iget v1, v6, Lׅ/da2;->o:I

    .line 384
    .line 385
    invoke-static {v1}, Lcom/auris/audioplayer/widgetpackcommon/В;->H(I)I

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    invoke-virtual {v0, v4, v1}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 390
    .line 391
    .line 392
    iget v1, v6, Lׅ/da2;->o:I

    .line 393
    .line 394
    invoke-static {v6, v7, v1, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->t(Lׅ/da2;IIZ)I

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    const v5, 0x7f0d06c0

    .line 399
    .line 400
    .line 401
    invoke-virtual {v0, v5, v1}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 402
    .line 403
    .line 404
    :goto_9
    const v1, 0x7f0b0412

    .line 405
    .line 406
    .line 407
    invoke-virtual {v8, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    move v9, v1

    .line 412
    move v15, v9

    .line 413
    const v1, 0x7f0d06bf

    .line 414
    .line 415
    .line 416
    const/4 v4, 0x0

    .line 417
    const/16 v16, 0x1

    .line 418
    .line 419
    const v17, 0x7f0d0338

    .line 420
    .line 421
    .line 422
    :goto_a
    iget v10, v6, Lׅ/da2;->с:F

    .line 423
    .line 424
    mul-float v10, v10, v13

    .line 425
    .line 426
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 427
    .line 428
    .line 429
    move-result v10

    .line 430
    move/from16 v19, v3

    .line 431
    .line 432
    const/4 v3, 0x0

    .line 433
    move/from16 v20, v4

    .line 434
    .line 435
    const/4 v4, 0x0

    .line 436
    move/from16 v21, v1

    .line 437
    .line 438
    const v1, 0x7f0d0342

    .line 439
    .line 440
    .line 441
    move/from16 v22, v2

    .line 442
    .line 443
    const/4 v2, 0x0

    .line 444
    move/from16 p3, v7

    .line 445
    .line 446
    move/from16 p2, v9

    .line 447
    .line 448
    move/from16 v7, v17

    .line 449
    .line 450
    move/from16 v9, v18

    .line 451
    .line 452
    move/from16 v17, v12

    .line 453
    .line 454
    move/from16 v18, v13

    .line 455
    .line 456
    move/from16 v13, v19

    .line 457
    .line 458
    move v12, v5

    .line 459
    move v5, v10

    .line 460
    move/from16 v19, v14

    .line 461
    .line 462
    move/from16 v14, v20

    .line 463
    .line 464
    move/from16 v10, v21

    .line 465
    .line 466
    move/from16 v20, v15

    .line 467
    .line 468
    move/from16 v15, v22

    .line 469
    .line 470
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 471
    .line 472
    .line 473
    const/4 v1, 0x0

    .line 474
    invoke-virtual {v0, v10, v1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 475
    .line 476
    .line 477
    const/16 v2, 0x8

    .line 478
    .line 479
    invoke-virtual {v0, v7, v2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 480
    .line 481
    .line 482
    if-nez v19, :cond_a

    .line 483
    .line 484
    invoke-virtual {v0, v9, v2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v0, v12, v1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 488
    .line 489
    .line 490
    :cond_a
    if-eqz v19, :cond_b

    .line 491
    .line 492
    const-string v1, "setElevation"

    .line 493
    .line 494
    int-to-float v2, v13

    .line 495
    invoke-virtual {v0, v10, v1, v2}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 496
    .line 497
    .line 498
    int-to-float v1, v14

    .line 499
    const-string v2, "setTranslationZ"

    .line 500
    .line 501
    invoke-virtual {v0, v10, v2, v1}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 502
    .line 503
    .line 504
    const v1, 0x7f0d02fd

    .line 505
    .line 506
    .line 507
    int-to-float v3, v15

    .line 508
    invoke-virtual {v0, v1, v2, v3}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 509
    .line 510
    .line 511
    :cond_b
    iget v1, v6, Lׅ/da2;->р:I

    .line 512
    .line 513
    const v7, 0x3f4ccccd    # 0.8f

    .line 514
    .line 515
    .line 516
    if-nez v1, :cond_c

    .line 517
    .line 518
    iget v1, v6, Lׅ/da2;->c:F

    .line 519
    .line 520
    mul-float v1, v1, v18

    .line 521
    .line 522
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 523
    .line 524
    .line 525
    move-result v5

    .line 526
    const/high16 v1, 0x1020000

    .line 527
    .line 528
    const/4 v2, 0x0

    .line 529
    const/4 v3, 0x0

    .line 530
    const/4 v4, 0x0

    .line 531
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 532
    .line 533
    .line 534
    goto :goto_c

    .line 535
    :cond_c
    if-eqz v19, :cond_e

    .line 536
    .line 537
    invoke-static {v13}, Lcom/auris/audioplayer/widgetpackcommon/В;->р(I)I

    .line 538
    .line 539
    .line 540
    move-result v2

    .line 541
    if-eqz v16, :cond_d

    .line 542
    .line 543
    int-to-float v0, v13

    .line 544
    mul-float v0, v0, v7

    .line 545
    .line 546
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 547
    .line 548
    .line 549
    move-result v0

    .line 550
    move v3, v0

    .line 551
    goto :goto_b

    .line 552
    :cond_d
    const/4 v3, 0x0

    .line 553
    :goto_b
    iget v0, v6, Lׅ/da2;->c:F

    .line 554
    .line 555
    mul-float v0, v0, v18

    .line 556
    .line 557
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 558
    .line 559
    .line 560
    move-result v0

    .line 561
    invoke-static {v13}, Lcom/auris/audioplayer/widgetpackcommon/В;->P(I)I

    .line 562
    .line 563
    .line 564
    move-result v1

    .line 565
    add-int v5, v1, v0

    .line 566
    .line 567
    const/high16 v1, 0x1020000

    .line 568
    .line 569
    move v4, v2

    .line 570
    move-object/from16 v0, p4

    .line 571
    .line 572
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 573
    .line 574
    .line 575
    goto :goto_c

    .line 576
    :cond_e
    iget v0, v6, Lׅ/da2;->c:F

    .line 577
    .line 578
    mul-float v0, v0, v18

    .line 579
    .line 580
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 581
    .line 582
    .line 583
    move-result v5

    .line 584
    const/high16 v1, 0x1020000

    .line 585
    .line 586
    const/4 v2, 0x0

    .line 587
    const/4 v3, 0x0

    .line 588
    const/4 v4, 0x0

    .line 589
    move-object/from16 v0, p4

    .line 590
    .line 591
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 592
    .line 593
    .line 594
    const v0, 0x7f0b046c

    .line 595
    .line 596
    .line 597
    invoke-virtual {v8, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 598
    .line 599
    .line 600
    move-result v2

    .line 601
    move v3, v2

    .line 602
    move v4, v2

    .line 603
    move v5, v2

    .line 604
    move-object/from16 v0, p4

    .line 605
    .line 606
    move v1, v10

    .line 607
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 608
    .line 609
    .line 610
    :goto_c
    const/4 v9, 0x4

    .line 611
    if-eqz v19, :cond_11

    .line 612
    .line 613
    if-eqz v16, :cond_f

    .line 614
    .line 615
    iget v0, v6, Lׅ/da2;->C:I

    .line 616
    .line 617
    const/4 v1, 0x0

    .line 618
    invoke-static {v0, v1}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 619
    .line 620
    .line 621
    move-result v0

    .line 622
    div-int/2addr v0, v9

    .line 623
    move v2, v0

    .line 624
    goto :goto_d

    .line 625
    :cond_f
    const/4 v2, 0x0

    .line 626
    :goto_d
    if-eqz v17, :cond_10

    .line 627
    .line 628
    const v0, 0x7f0b045c

    .line 629
    .line 630
    .line 631
    invoke-virtual {v8, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 632
    .line 633
    .line 634
    move-result v0

    .line 635
    invoke-static {v0}, Lcom/auris/audioplayer/widgetpackcommon/В;->р(I)I

    .line 636
    .line 637
    .line 638
    move-result v2

    .line 639
    int-to-float v0, v0

    .line 640
    mul-float v0, v0, v7

    .line 641
    .line 642
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 643
    .line 644
    .line 645
    move-result v3

    .line 646
    const/4 v5, 0x0

    .line 647
    const v1, 0x7f0d02fd

    .line 648
    .line 649
    .line 650
    move v4, v2

    .line 651
    move-object/from16 v0, p4

    .line 652
    .line 653
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 654
    .line 655
    .line 656
    goto :goto_e

    .line 657
    :cond_10
    const v1, 0x7f0d02fd

    .line 658
    .line 659
    .line 660
    move v3, v2

    .line 661
    move v4, v2

    .line 662
    move v5, v2

    .line 663
    move-object/from16 v0, p4

    .line 664
    .line 665
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 666
    .line 667
    .line 668
    goto :goto_e

    .line 669
    :cond_11
    const v1, 0x7f0d02fd

    .line 670
    .line 671
    .line 672
    const/4 v5, 0x0

    .line 673
    move/from16 v3, p2

    .line 674
    .line 675
    move/from16 v4, p2

    .line 676
    .line 677
    move/from16 v2, p2

    .line 678
    .line 679
    move-object/from16 v0, p4

    .line 680
    .line 681
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 682
    .line 683
    .line 684
    :goto_e
    if-eqz v19, :cond_13

    .line 685
    .line 686
    const/16 v0, 0x10

    .line 687
    .line 688
    invoke-virtual {v6, v0}, Lׅ/da2;->х(I)Z

    .line 689
    .line 690
    .line 691
    move-result v0

    .line 692
    if-eqz v0, :cond_12

    .line 693
    .line 694
    const/16 v0, 0xf

    .line 695
    .line 696
    goto :goto_f

    .line 697
    :cond_12
    const/16 v0, 0x9

    .line 698
    .line 699
    :goto_f
    iget v1, v6, Lׅ/da2;->o:I

    .line 700
    .line 701
    if-le v1, v0, :cond_13

    .line 702
    .line 703
    sub-int/2addr v1, v0

    .line 704
    const/4 v0, 0x0

    .line 705
    invoke-static {v1, v0}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 706
    .line 707
    .line 708
    move-result v1

    .line 709
    add-int v1, v1, v20

    .line 710
    .line 711
    move v5, v1

    .line 712
    goto :goto_10

    .line 713
    :cond_13
    move/from16 v5, v20

    .line 714
    .line 715
    :goto_10
    iget v0, v6, Lׅ/da2;->С:F

    .line 716
    .line 717
    mul-float v0, v0, v18

    .line 718
    .line 719
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 720
    .line 721
    .line 722
    move-result v0

    .line 723
    const v1, 0x7f0d0335

    .line 724
    .line 725
    .line 726
    add-int v2, v0, v20

    .line 727
    .line 728
    move v4, v2

    .line 729
    move-object/from16 v0, p4

    .line 730
    .line 731
    move/from16 v3, v20

    .line 732
    .line 733
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 734
    .line 735
    .line 736
    if-nez v19, :cond_14

    .line 737
    .line 738
    if-lez p3, :cond_14

    .line 739
    .line 740
    iget v1, v6, Lׅ/da2;->р:I

    .line 741
    .line 742
    if-lez v1, :cond_14

    .line 743
    .line 744
    const-string v2, "setAlpha"

    .line 745
    .line 746
    invoke-virtual {v0, v12, v2, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 747
    .line 748
    .line 749
    :cond_14
    const/4 v5, 0x1

    .line 750
    invoke-static {v10, v6, v0, v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->e(ILׅ/da2;Landroid/widget/RemoteViews;Z)V

    .line 751
    .line 752
    .line 753
    invoke-virtual {v8}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 754
    .line 755
    .line 756
    const/4 v1, 0x0

    .line 757
    invoke-static {v8, v0, v6, v1}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->v(Landroid/content/res/Resources;Landroid/widget/RemoteViews;Lׅ/da2;Z)V

    .line 758
    .line 759
    .line 760
    invoke-virtual {v6, v9}, Lׅ/da2;->х(I)Z

    .line 761
    .line 762
    .line 763
    move-result v1

    .line 764
    invoke-static {v0, v6, v11, v1}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->k(Landroid/widget/RemoteViews;Lׅ/da2;ZZ)V

    .line 765
    .line 766
    .line 767
    return-void

    .line 768
    nop

    .line 769
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final f(Lׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 2

    .line 1
    iget p1, p1, Lׅ/da2;->a:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x2

    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x3

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 p1, 0x5

    .line 16
    goto :goto_0

    .line 17
    :cond_2
    const/16 p1, 0x11

    .line 18
    .line 19
    :goto_0
    const v0, 0x7f0d0335

    .line 20
    .line 21
    .line 22
    const-string v1, "setGravity"

    .line 23
    .line 24
    invoke-virtual {p2, v0, v1, p1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    const v0, 0x7f0d033d

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, v0, v1, p1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final g(Landroid/content/Context;Lׅ/da2;Landroid/widget/RemoteViews;)I
    .locals 0

    .line 1
    iget p1, p2, Lׅ/da2;->A:I

    .line 2
    .line 3
    and-int/lit16 p1, p1, 0x1000

    .line 4
    .line 5
    const p2, 0x7f0d02fd

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p3, p2, p1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/16 p1, 0x8

    .line 16
    .line 17
    invoke-virtual {p3, p2, p1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 18
    .line 19
    .line 20
    :goto_0
    const p1, 0x7f0d0336

    .line 21
    .line 22
    .line 23
    return p1
.end method

.method public final o()I
    .locals 1

    .line 1
    const v0, 0x7f04024c

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final p(ILandroid/content/res/Resources;)I
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const p1, 0x7f0b040b

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :pswitch_1
    const p1, 0x7f0b0408

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :pswitch_2
    const p1, 0x7f0b0407

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :pswitch_3
    const p1, 0x7f0b0410

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :pswitch_4
    const p1, 0x7f0b040f

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    return p1

    .line 44
    :pswitch_5
    const p1, 0x7f0b040e

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    return p1

    .line 52
    :pswitch_6
    const p1, 0x7f0b040d

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    :pswitch_7
    const p1, 0x7f0b040c

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    return p1

    .line 68
    :pswitch_8
    const p1, 0x7f0b040a

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    return p1

    .line 76
    :pswitch_9
    const p1, 0x7f0b0409

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    return p1

    .line 84
    :pswitch_a
    const p1, 0x7f0b0406

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    return p1

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final Н()Ljava/lang/Class;
    .locals 1

    .line 1
    const-class v0, Lcom/auris/audioplayer/widgetpackcommon/Widget2x2Configure;

    .line 2
    .line 3
    return-object v0
.end method

.method public final О()Lׅ/py;
    .locals 1

    .line 1
    sget-object v0, Lcom/auris/audioplayer/widgetpackcommon/Widget2x2Provider;->с:Lׅ/py;

    .line 2
    .line 3
    return-object v0
.end method
