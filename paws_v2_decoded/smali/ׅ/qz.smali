.class public final Lׅ/qz;
.super Lcom/maxmpz/widget/base/SceneFastLayout;
.source "_"

# interfaces
.implements Lׅ/oz;
.implements Lׅ/km;
.implements Lׅ/hj1;
.implements Lׅ/tk;
.implements Lׅ/rl;


# instance fields
.field public D:Z

.field public final E:Lׅ/tz;

.field public final F:Lcom/maxmpz/widget/player/RoundKnob;

.field public final G:Lcom/maxmpz/widget/player/RoundKnob;

.field public final I:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

.field public final J:Lcom/maxmpz/widget/list/DragHandler;

.field public final L:Lׅ/tn1;

.field public final M:Lׅ/tn1;

.field public final N:Lׅ/vz;

.field public final Q:Lcom/maxmpz/widget/base/BusActionButton;

.field public final R:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

.field public v:I

.field public w:Lcom/maxmpz/widget/MsgBus;

.field public z:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    const v0, 0x7f010781

    .line 7
    .line 8
    .line 9
    const/4 v9, 0x0

    .line 10
    invoke-direct {v1, v3, v8, v0, v9}, Lcom/maxmpz/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 14
    .line 15
    iput-object v2, v1, Lׅ/qz;->w:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    new-instance v2, Lׅ/tz;

    .line 18
    .line 19
    const v10, 0x7f010783

    .line 20
    .line 21
    .line 22
    invoke-direct {v2, v3, v10}, Lׅ/tz;-><init>(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    iput-object v2, v1, Lׅ/qz;->E:Lׅ/tz;

    .line 26
    .line 27
    new-instance v2, Lcom/maxmpz/widget/player/RoundKnob;

    .line 28
    .line 29
    const v11, 0x7f01078e

    .line 30
    .line 31
    .line 32
    invoke-direct {v2, v3, v8, v11, v9}, Lcom/maxmpz/widget/player/RoundKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 33
    .line 34
    .line 35
    iput-object v2, v1, Lׅ/qz;->F:Lcom/maxmpz/widget/player/RoundKnob;

    .line 36
    .line 37
    new-instance v2, Lcom/maxmpz/widget/player/RoundKnob;

    .line 38
    .line 39
    const v12, 0x7f01078c

    .line 40
    .line 41
    .line 42
    invoke-direct {v2, v3, v8, v12, v9}, Lcom/maxmpz/widget/player/RoundKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 43
    .line 44
    .line 45
    iput-object v2, v1, Lׅ/qz;->G:Lcom/maxmpz/widget/player/RoundKnob;

    .line 46
    .line 47
    new-instance v2, Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 48
    .line 49
    const v13, 0x7f010790

    .line 50
    .line 51
    .line 52
    invoke-direct {v2, v3, v8, v13, v9}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 53
    .line 54
    .line 55
    iput-object v2, v1, Lׅ/qz;->I:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 56
    .line 57
    new-instance v2, Lcom/maxmpz/widget/list/DragHandler;

    .line 58
    .line 59
    const v14, 0x7f010791

    .line 60
    .line 61
    .line 62
    invoke-direct {v2, v3, v8, v14, v9}, Lcom/maxmpz/widget/list/DragHandler;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 63
    .line 64
    .line 65
    iput-object v2, v1, Lׅ/qz;->J:Lcom/maxmpz/widget/list/DragHandler;

    .line 66
    .line 67
    new-instance v2, Lׅ/tn1;

    .line 68
    .line 69
    const v15, 0x7f01078b

    .line 70
    .line 71
    .line 72
    invoke-direct {v2, v3, v8, v15, v9}, Lׅ/tn1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 73
    .line 74
    .line 75
    iput-object v2, v1, Lׅ/qz;->L:Lׅ/tn1;

    .line 76
    .line 77
    new-instance v2, Lׅ/tn1;

    .line 78
    .line 79
    const v4, 0x7f01078a

    .line 80
    .line 81
    .line 82
    invoke-direct {v2, v3, v8, v4, v9}, Lׅ/tn1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 83
    .line 84
    .line 85
    iput-object v2, v1, Lׅ/qz;->M:Lׅ/tn1;

    .line 86
    .line 87
    new-instance v2, Lׅ/vz;

    .line 88
    .line 89
    invoke-direct {v2}, Lׅ/vz;-><init>()V

    .line 90
    .line 91
    .line 92
    iget-object v5, v2, Lׅ/vz;->B:Landroid/graphics/Paint;

    .line 93
    .line 94
    iput-object v2, v1, Lׅ/qz;->N:Lׅ/vz;

    .line 95
    .line 96
    move-object v6, v2

    .line 97
    new-instance v2, Lcom/maxmpz/widget/base/BusActionButton;

    .line 98
    .line 99
    move-object v7, v6

    .line 100
    const/4 v6, 0x0

    .line 101
    move-object/from16 v16, v7

    .line 102
    .line 103
    const/4 v7, 0x0

    .line 104
    const v17, 0x7f01078a

    .line 105
    .line 106
    .line 107
    const/4 v4, 0x0

    .line 108
    move-object/from16 v18, v5

    .line 109
    .line 110
    const v5, 0x7f010789

    .line 111
    .line 112
    .line 113
    move-object/from16 v14, v16

    .line 114
    .line 115
    move-object/from16 v13, v18

    .line 116
    .line 117
    const v11, 0x7f01078a

    .line 118
    .line 119
    .line 120
    invoke-direct/range {v2 .. v7}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V

    .line 121
    .line 122
    .line 123
    move-object/from16 v28, v3

    .line 124
    .line 125
    move-object v3, v2

    .line 126
    move-object/from16 v2, v28

    .line 127
    .line 128
    iput-object v3, v1, Lׅ/qz;->Q:Lcom/maxmpz/widget/base/BusActionButton;

    .line 129
    .line 130
    new-instance v3, Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 131
    .line 132
    const v4, 0x7f010836

    .line 133
    .line 134
    .line 135
    invoke-direct {v3, v2, v8, v4, v9}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 136
    .line 137
    .line 138
    iput-object v3, v1, Lׅ/qz;->R:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 139
    .line 140
    const/4 v3, 0x1

    .line 141
    invoke-virtual {v1, v3}, Landroid/view/View;->setClickable(Z)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1, v3}, Landroid/view/View;->setFocusable(Z)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1, v3}, Landroid/view/View;->setLongClickable(Z)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v9}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1, v14}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 154
    .line 155
    .line 156
    sget-object v5, Lׅ/m91;->j:[I

    .line 157
    .line 158
    invoke-virtual {v2, v8, v5, v0, v9}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    const/16 v6, 0x8

    .line 163
    .line 164
    :try_start_0
    invoke-virtual {v5, v3, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    iput v0, v14, Lׅ/vz;->A:I

    .line 169
    .line 170
    const/4 v0, 0x2

    .line 171
    invoke-virtual {v5, v0, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    iput v7, v14, Lׅ/vz;->х:I

    .line 176
    .line 177
    const/4 v7, 0x3

    .line 178
    invoke-virtual {v5, v7, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    iput v4, v14, Lׅ/vz;->Х:I

    .line 183
    .line 184
    const/4 v4, 0x4

    .line 185
    invoke-virtual {v5, v4, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 186
    .line 187
    .line 188
    move-result v4

    .line 189
    iput v4, v14, Lׅ/vz;->X:I

    .line 190
    .line 191
    const/4 v4, 0x5

    .line 192
    invoke-virtual {v5, v4, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    int-to-float v4, v4

    .line 197
    iput v4, v14, Lׅ/vz;->А:F

    .line 198
    .line 199
    const/4 v4, 0x6

    .line 200
    const/16 v19, 0x3

    .line 201
    .line 202
    const/high16 v7, -0x10000

    .line 203
    .line 204
    invoke-virtual {v5, v4, v7}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    invoke-virtual {v13, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 209
    .line 210
    .line 211
    const/4 v4, 0x7

    .line 212
    invoke-virtual {v5, v4, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    int-to-float v7, v4

    .line 217
    invoke-virtual {v13, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 218
    .line 219
    .line 220
    new-instance v7, Landroid/graphics/DashPathEffect;

    .line 221
    .line 222
    mul-int/lit8 v4, v4, 0x3

    .line 223
    .line 224
    int-to-float v4, v4

    .line 225
    new-array v0, v0, [F

    .line 226
    .line 227
    const/16 v19, 0x0

    .line 228
    .line 229
    aput v19, v0, v9

    .line 230
    .line 231
    aput v4, v0, v3

    .line 232
    .line 233
    const/high16 v4, 0x3f000000    # 0.5f

    .line 234
    .line 235
    invoke-direct {v7, v0, v4}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v13, v7}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v5, v6, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    iput v0, v14, Lׅ/vz;->x:I

    .line 246
    .line 247
    const/16 v0, 0x9

    .line 248
    .line 249
    invoke-virtual {v5, v0, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    iput v0, v14, Lׅ/vz;->y:I

    .line 254
    .line 255
    const/16 v0, 0xa

    .line 256
    .line 257
    invoke-virtual {v5, v0, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    iput v0, v14, Lׅ/vz;->у:I
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 262
    .line 263
    goto :goto_0

    .line 264
    :catch_0
    move-exception v0

    .line 265
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    if-nez v0, :cond_0

    .line 270
    .line 271
    const-string v0, ""

    .line 272
    .line 273
    :cond_0
    const-string v4, "EqKnobParamLayout"

    .line 274
    .line 275
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 276
    .line 277
    .line 278
    :goto_0
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    .line 279
    .line 280
    .line 281
    iget-object v13, v1, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 282
    .line 283
    iget-object v0, v1, Lׅ/qz;->E:Lׅ/tz;

    .line 284
    .line 285
    const v4, 0x7f08010a

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0, v4}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->d(I)V

    .line 289
    .line 290
    .line 291
    iput v4, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->n:I

    .line 292
    .line 293
    const v14, 0x7f080a6b

    .line 294
    .line 295
    .line 296
    iput v14, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->r:I

    .line 297
    .line 298
    new-instance v4, Lׅ/f30;

    .line 299
    .line 300
    invoke-direct {v4, v2, v8, v10, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 301
    .line 302
    .line 303
    const/4 v10, -0x1

    .line 304
    invoke-virtual {v1, v0, v10, v4, v3}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 305
    .line 306
    .line 307
    new-instance v0, Lcom/maxmpz/widget/base/NonOverlappingView;

    .line 308
    .line 309
    const v4, 0x7f010784

    .line 310
    .line 311
    .line 312
    invoke-direct {v0, v2, v8, v4, v9}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 313
    .line 314
    .line 315
    new-instance v5, Lׅ/f30;

    .line 316
    .line 317
    invoke-direct {v5, v2, v8, v4, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v1, v0, v10, v5, v3}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 321
    .line 322
    .line 323
    new-instance v0, Lcom/maxmpz/widget/base/NonOverlappingView;

    .line 324
    .line 325
    const v4, 0x7f010785

    .line 326
    .line 327
    .line 328
    invoke-direct {v0, v2, v8, v4, v9}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 329
    .line 330
    .line 331
    new-instance v5, Lׅ/f30;

    .line 332
    .line 333
    invoke-direct {v5, v2, v8, v4, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v1, v0, v10, v5, v3}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 337
    .line 338
    .line 339
    iget-object v0, v1, Lׅ/qz;->Q:Lcom/maxmpz/widget/base/BusActionButton;

    .line 340
    .line 341
    new-instance v4, Lׅ/f30;

    .line 342
    .line 343
    const v5, 0x7f010789

    .line 344
    .line 345
    .line 346
    invoke-direct {v4, v2, v8, v5, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1, v0, v10, v4, v3}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 350
    .line 351
    .line 352
    const v4, 0x7f08093f

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0, v4}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 356
    .line 357
    .line 358
    iget-object v0, v0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 359
    .line 360
    const v4, 0x7f0d0172

    .line 361
    .line 362
    .line 363
    iput v4, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 364
    .line 365
    iput v3, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 366
    .line 367
    new-instance v0, Lׅ/uz;

    .line 368
    .line 369
    const v4, 0x7f010786

    .line 370
    .line 371
    .line 372
    invoke-direct {v0, v2, v8, v4, v9}, Lׅ/l51;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 373
    .line 374
    .line 375
    new-instance v5, Lׅ/f30;

    .line 376
    .line 377
    invoke-direct {v5, v2, v8, v4, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v1, v0, v10, v5, v3}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 381
    .line 382
    .line 383
    new-instance v20, Lׅ/nm1;

    .line 384
    .line 385
    const/16 v4, 0x8

    .line 386
    .line 387
    const/4 v6, 0x0

    .line 388
    const/4 v7, 0x0

    .line 389
    const/4 v2, 0x0

    .line 390
    const/4 v5, 0x1

    .line 391
    const/4 v3, -0x1

    .line 392
    const/16 v19, 0x8

    .line 393
    .line 394
    const/4 v4, 0x0

    .line 395
    const/16 v21, 0x1

    .line 396
    .line 397
    const v5, 0x7f010787

    .line 398
    .line 399
    .line 400
    move-object/from16 v14, p1

    .line 401
    .line 402
    move-object v12, v0

    .line 403
    move-object/from16 v0, v20

    .line 404
    .line 405
    const v11, 0x7f010836

    .line 406
    .line 407
    .line 408
    const/16 v15, 0x8

    .line 409
    .line 410
    invoke-direct/range {v0 .. v7}, Lׅ/nm1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 411
    .line 412
    .line 413
    new-instance v2, Lׅ/f30;

    .line 414
    .line 415
    const v3, 0x7f010787

    .line 416
    .line 417
    .line 418
    invoke-direct {v2, v14, v8, v3, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 419
    .line 420
    .line 421
    const v25, 0x7f010787

    .line 422
    .line 423
    .line 424
    const/16 v26, 0x0

    .line 425
    .line 426
    const v21, 0x7f0d013d

    .line 427
    .line 428
    .line 429
    const/16 v22, 0x0

    .line 430
    .line 431
    const/16 v24, 0x0

    .line 432
    .line 433
    move-object/from16 v23, v2

    .line 434
    .line 435
    move-object/from16 v19, v13

    .line 436
    .line 437
    invoke-virtual/range {v19 .. v26}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 438
    .line 439
    .line 440
    move-object/from16 v0, v19

    .line 441
    .line 442
    new-instance v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 443
    .line 444
    const v3, 0x7f010788

    .line 445
    .line 446
    .line 447
    invoke-direct {v2, v14, v8, v3, v9}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 448
    .line 449
    .line 450
    new-instance v4, Lׅ/f30;

    .line 451
    .line 452
    invoke-direct {v4, v14, v8, v3, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v12, v2, v10, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 456
    .line 457
    .line 458
    new-instance v19, Lׅ/nm1;

    .line 459
    .line 460
    const/16 v25, 0x0

    .line 461
    .line 462
    const/16 v21, 0x0

    .line 463
    .line 464
    const/16 v22, -0x1

    .line 465
    .line 466
    const/16 v23, 0x0

    .line 467
    .line 468
    const/16 v24, 0x0

    .line 469
    .line 470
    move-object/from16 v20, v12

    .line 471
    .line 472
    invoke-direct/range {v19 .. v26}, Lׅ/nm1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 473
    .line 474
    .line 475
    move-object/from16 v2, v19

    .line 476
    .line 477
    invoke-virtual {v2, v15}, Lׅ/nm1;->А(I)V

    .line 478
    .line 479
    .line 480
    const v21, 0x7f0d013d

    .line 481
    .line 482
    .line 483
    const/16 v22, 0x0

    .line 484
    .line 485
    const/16 v24, 0x0

    .line 486
    .line 487
    move-object/from16 v19, v0

    .line 488
    .line 489
    move-object/from16 v20, v2

    .line 490
    .line 491
    invoke-virtual/range {v19 .. v26}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 492
    .line 493
    .line 494
    new-instance v19, Lׅ/nm1;

    .line 495
    .line 496
    const/16 v21, 0x0

    .line 497
    .line 498
    const/16 v22, -0x1

    .line 499
    .line 500
    const/16 v24, 0x0

    .line 501
    .line 502
    move-object/from16 v20, v12

    .line 503
    .line 504
    invoke-direct/range {v19 .. v26}, Lׅ/nm1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 505
    .line 506
    .line 507
    move-object/from16 v2, v19

    .line 508
    .line 509
    invoke-virtual {v2, v9}, Lׅ/nm1;->А(I)V

    .line 510
    .line 511
    .line 512
    const v21, 0x7f0d013e

    .line 513
    .line 514
    .line 515
    const/16 v22, 0x0

    .line 516
    .line 517
    const/16 v24, 0x0

    .line 518
    .line 519
    move-object/from16 v19, v0

    .line 520
    .line 521
    move-object/from16 v20, v2

    .line 522
    .line 523
    invoke-virtual/range {v19 .. v26}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 524
    .line 525
    .line 526
    iget-object v0, v1, Lׅ/qz;->R:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 527
    .line 528
    new-instance v2, Lׅ/f30;

    .line 529
    .line 530
    invoke-direct {v2, v14, v8, v11, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 531
    .line 532
    .line 533
    const/4 v11, 0x1

    .line 534
    invoke-virtual {v1, v0, v10, v2, v11}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 535
    .line 536
    .line 537
    iget-object v12, v1, Lׅ/qz;->M:Lׅ/tn1;

    .line 538
    .line 539
    iput-object v1, v12, Lׅ/tn1;->x0:Lׅ/qz;

    .line 540
    .line 541
    new-instance v0, Lׅ/f30;

    .line 542
    .line 543
    const v2, 0x7f01078a

    .line 544
    .line 545
    .line 546
    invoke-direct {v0, v14, v8, v2, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v1, v12, v10, v0, v11}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 550
    .line 551
    .line 552
    new-instance v0, Lׅ/nm1;

    .line 553
    .line 554
    const/4 v2, 0x0

    .line 555
    const/4 v3, -0x1

    .line 556
    const/4 v4, 0x0

    .line 557
    const v5, 0x7f0103ae

    .line 558
    .line 559
    .line 560
    invoke-direct/range {v0 .. v7}, Lׅ/nm1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 561
    .line 562
    .line 563
    new-instance v2, Lׅ/f30;

    .line 564
    .line 565
    const v13, 0x7f0103ae

    .line 566
    .line 567
    .line 568
    invoke-direct {v2, v14, v8, v13, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 569
    .line 570
    .line 571
    const v25, 0x7f0103ae

    .line 572
    .line 573
    .line 574
    const v21, 0x7f0d013d

    .line 575
    .line 576
    .line 577
    move-object/from16 v20, v0

    .line 578
    .line 579
    move-object/from16 v23, v2

    .line 580
    .line 581
    invoke-virtual/range {v19 .. v26}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 582
    .line 583
    .line 584
    iget-object v0, v1, Lׅ/qz;->L:Lׅ/tn1;

    .line 585
    .line 586
    iput-object v1, v0, Lׅ/tn1;->x0:Lׅ/qz;

    .line 587
    .line 588
    new-instance v2, Lׅ/f30;

    .line 589
    .line 590
    const v3, 0x7f01078b

    .line 591
    .line 592
    .line 593
    invoke-direct {v2, v14, v8, v3, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v1, v0, v10, v2, v11}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 597
    .line 598
    .line 599
    new-instance v20, Lׅ/nm1;

    .line 600
    .line 601
    const/4 v2, 0x0

    .line 602
    const/4 v3, -0x1

    .line 603
    move-object/from16 v27, v0

    .line 604
    .line 605
    move-object/from16 v0, v20

    .line 606
    .line 607
    invoke-direct/range {v0 .. v7}, Lׅ/nm1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 608
    .line 609
    .line 610
    new-instance v2, Lׅ/f30;

    .line 611
    .line 612
    invoke-direct {v2, v14, v8, v13, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 613
    .line 614
    .line 615
    move-object/from16 v23, v2

    .line 616
    .line 617
    invoke-virtual/range {v19 .. v26}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 618
    .line 619
    .line 620
    iget-object v0, v1, Lׅ/qz;->G:Lcom/maxmpz/widget/player/RoundKnob;

    .line 621
    .line 622
    iput-object v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->x:Lׅ/hj1;

    .line 623
    .line 624
    new-instance v2, Lׅ/f30;

    .line 625
    .line 626
    const v3, 0x7f01078c

    .line 627
    .line 628
    .line 629
    invoke-direct {v2, v14, v8, v3, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 630
    .line 631
    .line 632
    invoke-virtual {v1, v0, v10, v2, v11}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 633
    .line 634
    .line 635
    new-instance v2, Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 636
    .line 637
    const v3, 0x7f01078d

    .line 638
    .line 639
    .line 640
    invoke-direct {v2, v14, v8, v3, v9}, Lcom/maxmpz/widget/player/KnobLabelAndValue;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 641
    .line 642
    .line 643
    const v4, 0x7f08011a

    .line 644
    .line 645
    .line 646
    invoke-virtual {v2, v4}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->d(I)V

    .line 647
    .line 648
    .line 649
    const v5, 0x7f0d044c

    .line 650
    .line 651
    .line 652
    invoke-virtual {v2, v5}, Landroid/view/View;->setLabelFor(I)V

    .line 653
    .line 654
    .line 655
    iput v4, v2, Lcom/maxmpz/widget/player/KnobLabelAndValue;->n:I

    .line 656
    .line 657
    const v4, 0x7f080a6b

    .line 658
    .line 659
    .line 660
    iput v4, v2, Lcom/maxmpz/widget/player/KnobLabelAndValue;->r:I

    .line 661
    .line 662
    iput-object v0, v2, Lcom/maxmpz/widget/player/KnobLabelAndValue;->s:Lׅ/hi0;

    .line 663
    .line 664
    new-instance v4, Lׅ/f30;

    .line 665
    .line 666
    invoke-direct {v4, v14, v8, v3, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 667
    .line 668
    .line 669
    invoke-virtual {v1, v2, v10, v4, v11}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 670
    .line 671
    .line 672
    iput-object v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 673
    .line 674
    iget-object v0, v1, Lׅ/qz;->F:Lcom/maxmpz/widget/player/RoundKnob;

    .line 675
    .line 676
    iput-object v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->x:Lׅ/hj1;

    .line 677
    .line 678
    new-instance v2, Lׅ/f30;

    .line 679
    .line 680
    const v3, 0x7f01078e

    .line 681
    .line 682
    .line 683
    invoke-direct {v2, v14, v8, v3, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 684
    .line 685
    .line 686
    invoke-virtual {v1, v0, v10, v2, v11}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 687
    .line 688
    .line 689
    new-instance v2, Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 690
    .line 691
    const v3, 0x7f01078f

    .line 692
    .line 693
    .line 694
    invoke-direct {v2, v14, v8, v3, v9}, Lcom/maxmpz/widget/player/KnobLabelAndValue;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 695
    .line 696
    .line 697
    const v4, 0x7f080109

    .line 698
    .line 699
    .line 700
    invoke-virtual {v2, v4}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->d(I)V

    .line 701
    .line 702
    .line 703
    const v4, 0x7f0d0453

    .line 704
    .line 705
    .line 706
    invoke-virtual {v2, v4}, Landroid/view/View;->setLabelFor(I)V

    .line 707
    .line 708
    .line 709
    const v4, 0x7f0802a0

    .line 710
    .line 711
    .line 712
    iput v4, v2, Lcom/maxmpz/widget/player/KnobLabelAndValue;->n:I

    .line 713
    .line 714
    const v4, 0x7f080a6b

    .line 715
    .line 716
    .line 717
    iput v4, v2, Lcom/maxmpz/widget/player/KnobLabelAndValue;->r:I

    .line 718
    .line 719
    iput-object v0, v2, Lcom/maxmpz/widget/player/KnobLabelAndValue;->s:Lׅ/hi0;

    .line 720
    .line 721
    new-instance v4, Lׅ/f30;

    .line 722
    .line 723
    invoke-direct {v4, v14, v8, v3, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 724
    .line 725
    .line 726
    invoke-virtual {v1, v2, v10, v4, v11}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 727
    .line 728
    .line 729
    iput-object v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 730
    .line 731
    iget-object v0, v1, Lׅ/qz;->I:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 732
    .line 733
    invoke-virtual {v0, v15}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setVisibility(I)V

    .line 734
    .line 735
    .line 736
    new-instance v2, Lׅ/f30;

    .line 737
    .line 738
    const v3, 0x7f010790

    .line 739
    .line 740
    .line 741
    invoke-direct {v2, v14, v8, v3, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 742
    .line 743
    .line 744
    invoke-virtual {v1, v0, v10, v2, v11}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 745
    .line 746
    .line 747
    iget-object v0, v1, Lׅ/qz;->J:Lcom/maxmpz/widget/list/DragHandler;

    .line 748
    .line 749
    invoke-virtual {v0, v15}, Lcom/maxmpz/widget/list/DragHandler;->setVisibility(I)V

    .line 750
    .line 751
    .line 752
    new-instance v2, Lׅ/f30;

    .line 753
    .line 754
    const v3, 0x7f010791

    .line 755
    .line 756
    .line 757
    invoke-direct {v2, v14, v8, v3, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 758
    .line 759
    .line 760
    invoke-virtual {v1, v0, v10, v2, v11}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 761
    .line 762
    .line 763
    move-object/from16 v0, v27

    .line 764
    .line 765
    iput-boolean v11, v0, Lׅ/tn1;->y0:Z

    .line 766
    .line 767
    iput-boolean v11, v12, Lׅ/tn1;->y0:Z

    .line 768
    .line 769
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/qz;->v:I

    .line 2
    .line 3
    return-void
.end method

.method public final D(Lcom/maxmpz/widget/player/ColorCircleSelector;II)V
    .locals 6

    .line 1
    iget-object p1, p0, Lׅ/qz;->N:Lׅ/vz;

    .line 2
    .line 3
    iget-object p3, p1, Lׅ/vz;->В:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {p3}, Landroid/graphics/Paint;->getColor()I

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    iget-object v0, p1, Lׅ/vz;->Н:[F

    .line 10
    .line 11
    invoke-static {p3, v0}, Lcom/maxmpz/utils/AUtils;->X(I[F)V

    .line 12
    .line 13
    .line 14
    iget-object p3, p1, Lׅ/vz;->H:[F

    .line 15
    .line 16
    invoke-static {p2, p3}, Lcom/maxmpz/utils/AUtils;->X(I[F)V

    .line 17
    .line 18
    .line 19
    iget-object p3, p1, Lׅ/vz;->K:Lׅ/К;

    .line 20
    .line 21
    if-nez p3, :cond_0

    .line 22
    .line 23
    new-instance p3, Lׅ/К;

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    invoke-direct {p3, v0, p1}, Lׅ/К;-><init>(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput-object p3, p1, Lׅ/vz;->K:Lׅ/К;

    .line 30
    .line 31
    :cond_0
    const-wide/16 v0, 0xfa

    .line 32
    .line 33
    invoke-virtual {p3, v0, v1}, Lׅ/e5;->X(J)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lׅ/qz;->E:Lׅ/tz;

    .line 40
    .line 41
    iget v3, p1, Lcom/maxmpz/widget/player/LinearKnob;->M:I

    .line 42
    .line 43
    invoke-virtual {p0}, Lׅ/qz;->u1()Lcom/maxmpz/widget/MsgBus;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const v2, 0x7f0d0472

    .line 48
    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    move-object v1, p0

    .line 52
    move v4, p2

    .line 53
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final H(IZ)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/qz;->z:Z

    .line 2
    .line 3
    if-eq p2, v0, :cond_4

    .line 4
    .line 5
    iput-boolean p2, p0, Lׅ/qz;->z:Z

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/16 v2, 0x8

    .line 15
    .line 16
    :goto_0
    iget-object v3, p0, Lׅ/qz;->I:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 17
    .line 18
    invoke-virtual {v3, v2, p1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->o(II)V

    .line 19
    .line 20
    .line 21
    if-nez p2, :cond_2

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v2, 0x0

    .line 28
    :goto_1
    invoke-virtual {p0, v1, v2}, Lׅ/qz;->Q0(ZZ)Z

    .line 29
    .line 30
    .line 31
    :cond_2
    if-eqz p2, :cond_3

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    :cond_3
    iget-object v1, p0, Lׅ/qz;->J:Lcom/maxmpz/widget/list/DragHandler;

    .line 35
    .line 36
    invoke-virtual {v1, v0, p1}, Lcom/maxmpz/widget/list/DragHandler;->V(II)V

    .line 37
    .line 38
    .line 39
    if-eqz p2, :cond_4

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastLayout;->forceLayout()V

    .line 42
    .line 43
    .line 44
    :cond_4
    return-void
.end method

.method public final J0(Landroid/view/View;)I
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/qz;->R:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->isChecked()Z

    .line 6
    .line 7
    .line 8
    move-result v5

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1, v5}, Lׅ/qz;->v1(ZZ)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lׅ/qz;->E:Lׅ/tz;

    .line 17
    .line 18
    iget v4, p1, Lcom/maxmpz/widget/player/LinearKnob;->M:I

    .line 19
    .line 20
    invoke-virtual {p0}, Lׅ/qz;->u1()Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const v3, 0x7f0d051d

    .line 25
    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    move-object v2, p0

    .line 29
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x2

    .line 33
    return p1

    .line 34
    :cond_0
    move-object v2, p0

    .line 35
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->isChecked()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v3, 0x1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    const v1, 0x7f0d045f

    .line 53
    .line 54
    .line 55
    if-eq v0, v1, :cond_1

    .line 56
    .line 57
    iget-object v0, v2, Lׅ/qz;->Q:Lcom/maxmpz/widget/base/BusActionButton;

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_1

    .line 64
    .line 65
    iget-object v0, v2, Lׅ/qz;->I:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_1

    .line 72
    .line 73
    iget-object v0, v2, Lׅ/qz;->J:Lcom/maxmpz/widget/list/DragHandler;

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    :cond_1
    return v3
.end method

.method public final Q0(ZZ)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/qz;->D:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    iget-object v1, p0, Lׅ/qz;->I:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 7
    .line 8
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setChecked(Z)V

    .line 9
    .line 10
    .line 11
    if-nez p2, :cond_1

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->jumpDrawablesToCurrentState()V

    .line 14
    .line 15
    .line 16
    :cond_1
    iput-boolean p1, p0, Lׅ/qz;->D:Z

    .line 17
    .line 18
    return v0
.end method

.method public final X()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/qz;->v:I

    .line 2
    .line 3
    return v0
.end method

.method public final synthetic Z0()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final dispatchSetPressed(Z)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchSetPressed(Z)V

    .line 5
    .line 6
    .line 7
    :cond_0
    return-void
.end method

.method public final isChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/qz;->D:Z

    .line 2
    .line 3
    return v0
.end method

.method public final l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final onChangesEnded(Lcom/maxmpz/widget/player/RoundKnob;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onValueChanged(Lcom/maxmpz/widget/player/RoundKnob;DZ)V
    .locals 6

    .line 1
    iget-object p2, p0, Lׅ/qz;->E:Lׅ/tz;

    .line 2
    .line 3
    iget v3, p2, Lcom/maxmpz/widget/player/LinearKnob;->M:I

    .line 4
    .line 5
    iget-object p2, p1, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 6
    .line 7
    iget-boolean p3, p1, Lcom/maxmpz/widget/player/RoundKnob;->o:Z

    .line 8
    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    iget-wide p3, p1, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-wide p3, p1, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 15
    .line 16
    :goto_0
    const/4 v0, 0x0

    .line 17
    invoke-interface {p2, p3, p4, v0}, Lׅ/vq;->Р(DZ)D

    .line 18
    .line 19
    .line 20
    move-result-wide p2

    .line 21
    iget-object p4, p0, Lׅ/qz;->F:Lcom/maxmpz/widget/player/RoundKnob;

    .line 22
    .line 23
    if-ne p1, p4, :cond_1

    .line 24
    .line 25
    const p1, 0x7f0d0470

    .line 26
    .line 27
    .line 28
    const v2, 0x7f0d0470

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget-object p4, p0, Lׅ/qz;->G:Lcom/maxmpz/widget/player/RoundKnob;

    .line 33
    .line 34
    if-ne p1, p4, :cond_2

    .line 35
    .line 36
    const p1, 0x7f0d0471

    .line 37
    .line 38
    .line 39
    const v2, 0x7f0d0471

    .line 40
    .line 41
    .line 42
    :goto_1
    invoke-virtual {p0}, Lׅ/qz;->u1()Lcom/maxmpz/widget/MsgBus;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    double-to-float p1, p2

    .line 47
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    const/4 v5, 0x0

    .line 52
    move-object v1, p0

    .line 53
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void
.end method

.method public final performClick()Z
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->performClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Lׅ/ww0;->b(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method public final performLongClick()Z
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->performLongClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Lׅ/ww0;->d(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method public final q()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/qz;->N:Lׅ/vz;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/vz;->В:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final u1()Lcom/maxmpz/widget/MsgBus;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/qz;->w:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f0d0036

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lׅ/qz;->w:Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lׅ/qz;->w:Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    return-object v0
.end method

.method public final v1(ZZ)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v2, 0x0

    .line 10
    :goto_0
    iget-object v3, p0, Lׅ/qz;->M:Lׅ/tn1;

    .line 11
    .line 12
    invoke-virtual {v3, v2}, Lׅ/tn1;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    :cond_1
    iget-object v1, p0, Lׅ/qz;->L:Lׅ/tn1;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lׅ/tn1;->setEnabled(Z)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lׅ/qz;->E:Lׅ/tz;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p2}, Lׅ/n82;->о(Z)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lׅ/qz;->F:Lcom/maxmpz/widget/player/RoundKnob;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/player/RoundKnob;->setEnabled(Z)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p2}, Lcom/maxmpz/widget/player/RoundKnob;->о(Z)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lׅ/qz;->G:Lcom/maxmpz/widget/player/RoundKnob;

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/player/RoundKnob;->setEnabled(Z)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p2}, Lcom/maxmpz/widget/player/RoundKnob;->о(Z)V

    .line 47
    .line 48
    .line 49
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setEnabled(Z)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final С(ILcom/maxmpz/dsp/data/Band;IIZIZ)V
    .locals 8

    .line 1
    iput p1, p0, Lׅ/qz;->v:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    sub-int/2addr p4, v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq p3, p4, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iget-object p4, p0, Lׅ/qz;->N:Lׅ/vz;

    .line 11
    .line 12
    iput-boolean v0, p4, Lׅ/vz;->К:Z

    .line 13
    .line 14
    iget v0, p2, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 15
    .line 16
    iget-object v2, p4, Lׅ/vz;->K:Lׅ/К;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v2}, Lׅ/e5;->B()Lׅ/e5;

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object p4, p4, Lׅ/vz;->В:Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-virtual {p4, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 29
    .line 30
    .line 31
    move-result p4

    .line 32
    iget-object v0, p0, Lׅ/qz;->L:Lׅ/tn1;

    .line 33
    .line 34
    invoke-virtual {v0, p4}, Lׅ/tn1;->Q1(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2}, Lcom/maxmpz/dsp/data/Band;->В()I

    .line 38
    .line 39
    .line 40
    move-result p4

    .line 41
    iget-object v2, p0, Lׅ/qz;->M:Lׅ/tn1;

    .line 42
    .line 43
    invoke-virtual {v2, p4}, Lׅ/tn1;->Q1(I)V

    .line 44
    .line 45
    .line 46
    iget-object p4, p0, Lׅ/qz;->E:Lׅ/tz;

    .line 47
    .line 48
    iput p3, p4, Lcom/maxmpz/widget/player/LinearKnob;->M:I

    .line 49
    .line 50
    iget p3, p2, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 51
    .line 52
    const/high16 v3, -0x40800000    # -1.0f

    .line 53
    .line 54
    const/high16 v4, 0x3f800000    # 1.0f

    .line 55
    .line 56
    invoke-static {p3, v3, v4}, Lcom/maxmpz/utils/Utils;->H(FFF)F

    .line 57
    .line 58
    .line 59
    move-result p3

    .line 60
    const/4 v3, 0x2

    .line 61
    if-eqz p5, :cond_2

    .line 62
    .line 63
    const/4 v4, 0x2

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v4, 0x0

    .line 66
    :goto_1
    invoke-virtual {p4, p3, v4, v1, v1}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 67
    .line 68
    .line 69
    iget-object p3, p2, Lcom/maxmpz/dsp/data/Band;->В:Lׅ/gq;

    .line 70
    .line 71
    iget-object v4, p0, Lׅ/qz;->F:Lcom/maxmpz/widget/player/RoundKnob;

    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    if-nez p3, :cond_3

    .line 77
    .line 78
    move-object p3, v4

    .line 79
    :cond_3
    iput-object p3, v4, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 80
    .line 81
    invoke-virtual {p2}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 82
    .line 83
    .line 84
    move-result p3

    .line 85
    int-to-double v5, p3

    .line 86
    if-eqz p5, :cond_4

    .line 87
    .line 88
    const/4 p3, 0x2

    .line 89
    goto :goto_2

    .line 90
    :cond_4
    const/4 p3, 0x0

    .line 91
    :goto_2
    invoke-virtual {v4, v5, v6, p3, v1}, Lcom/maxmpz/widget/player/RoundKnob;->с(DIZ)V

    .line 92
    .line 93
    .line 94
    iget-object p3, p2, Lcom/maxmpz/dsp/data/Band;->B:Lׅ/sq;

    .line 95
    .line 96
    iget-object v5, p0, Lׅ/qz;->G:Lcom/maxmpz/widget/player/RoundKnob;

    .line 97
    .line 98
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    if-nez p3, :cond_5

    .line 102
    .line 103
    move-object p3, v5

    .line 104
    :cond_5
    iput-object p3, v5, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 105
    .line 106
    invoke-virtual {p2}, Lcom/maxmpz/dsp/data/Band;->А()F

    .line 107
    .line 108
    .line 109
    move-result p3

    .line 110
    float-to-double v6, p3

    .line 111
    if-eqz p5, :cond_6

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_6
    const/4 v3, 0x0

    .line 115
    :goto_3
    invoke-virtual {v5, v6, v7, v3, v1}, Lcom/maxmpz/widget/player/RoundKnob;->с(DIZ)V

    .line 116
    .line 117
    .line 118
    iget-object p3, p0, Lׅ/qz;->Q:Lcom/maxmpz/widget/base/BusActionButton;

    .line 119
    .line 120
    iget-object p3, p3, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 121
    .line 122
    iput p6, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 123
    .line 124
    iput p1, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->Р:I

    .line 125
    .line 126
    iget-boolean p1, p2, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 127
    .line 128
    iget-object p2, p0, Lׅ/qz;->R:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 129
    .line 130
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setChecked(Z)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, p7, p1}, Lׅ/qz;->v1(ZZ)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/В;->jumpDrawablesToCurrentState()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2}, Lcom/maxmpz/widget/base/В;->jumpDrawablesToCurrentState()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p4}, Lcom/maxmpz/widget/player/LinearKnob;->jumpDrawablesToCurrentState()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v4}, Lcom/maxmpz/widget/player/RoundKnob;->jumpDrawablesToCurrentState()V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v5}, Lcom/maxmpz/widget/player/RoundKnob;->jumpDrawablesToCurrentState()V

    .line 149
    .line 150
    .line 151
    return-void
.end method

.method public final р(Lcom/maxmpz/dsp/data/Band;ZZ)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lׅ/qz;->L:Lׅ/tn1;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lׅ/tn1;->Q1(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lׅ/qz;->M:Lׅ/tn1;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/maxmpz/dsp/data/Band;->В()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v1}, Lׅ/tn1;->Q1(I)V

    .line 17
    .line 18
    .line 19
    iget v0, p1, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 20
    .line 21
    const/high16 v1, -0x40800000    # -1.0f

    .line 22
    .line 23
    const/high16 v2, 0x3f800000    # 1.0f

    .line 24
    .line 25
    invoke-static {v0, v1, v2}, Lcom/maxmpz/utils/Utils;->H(FFF)F

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x2

    .line 30
    const/4 v2, 0x0

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v3, 0x0

    .line 36
    :goto_0
    iget-object v4, p0, Lׅ/qz;->E:Lׅ/tz;

    .line 37
    .line 38
    invoke-virtual {v4, v0, v3, v2, v2}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    int-to-double v3, v0

    .line 46
    if-eqz p2, :cond_1

    .line 47
    .line 48
    const/4 v0, 0x2

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const/4 v0, 0x0

    .line 51
    :goto_1
    iget-object v5, p0, Lׅ/qz;->F:Lcom/maxmpz/widget/player/RoundKnob;

    .line 52
    .line 53
    invoke-virtual {v5, v3, v4, v0, v2}, Lcom/maxmpz/widget/player/RoundKnob;->с(DIZ)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/maxmpz/dsp/data/Band;->А()F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    float-to-double v3, v0

    .line 61
    if-eqz p2, :cond_2

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    const/4 v1, 0x0

    .line 65
    :goto_2
    iget-object p2, p0, Lׅ/qz;->G:Lcom/maxmpz/widget/player/RoundKnob;

    .line 66
    .line 67
    invoke-virtual {p2, v3, v4, v1, v2}, Lcom/maxmpz/widget/player/RoundKnob;->с(DIZ)V

    .line 68
    .line 69
    .line 70
    iget-boolean p1, p1, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 71
    .line 72
    iget-object p2, p0, Lׅ/qz;->R:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 73
    .line 74
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setChecked(Z)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p3, p1}, Lׅ/qz;->v1(ZZ)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
