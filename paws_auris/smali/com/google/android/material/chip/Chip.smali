.class public Lcom/google/android/material/chip/Chip;
.super Lׅ/g6;
.source "_"

# interfaces
.implements Lׅ/il;
.implements Lׅ/wu1;


# static fields
.field public static final a:Landroid/graphics/Rect;

.field public static final b:[I

.field public static final d:[I


# instance fields
.field public C:I

.field public H:Landroid/graphics/drawable/InsetDrawable;

.field public final K:Lׅ/jl;

.field public O:Z

.field public P:Landroid/widget/CompoundButton$OnCheckedChangeListener;

.field public final c:Landroid/graphics/RectF;

.field public o:I

.field public p:Z

.field public О:Z

.field public Р:Landroid/graphics/drawable/RippleDrawable;

.field public final С:Landroid/graphics/Rect;

.field public final о:Z

.field public р:Z

.field public final с:Lׅ/fl;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/material/chip/Chip;->a:Landroid/graphics/Rect;

    .line 7
    .line 8
    const v0, 0x10100a1

    .line 9
    .line 10
    .line 11
    filled-new-array {v0}, [I

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/google/android/material/chip/Chip;->b:[I

    .line 16
    .line 17
    const v0, 0x101009f

    .line 18
    .line 19
    .line 20
    filled-new-array {v0}, [I

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lcom/google/android/material/chip/Chip;->d:[I

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    const v0, 0x7f0e0a5a

    .line 6
    .line 7
    .line 8
    const v5, 0x7f010953

    .line 9
    .line 10
    .line 11
    move-object/from16 v2, p1

    .line 12
    .line 13
    invoke-static {v2, v3, v5, v0}, Lׅ/u31;->v(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {v1, v0, v3, v5}, Lׅ/g6;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Landroid/graphics/Rect;

    .line 21
    .line 22
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, v1, Lcom/google/android/material/chip/Chip;->С:Landroid/graphics/Rect;

    .line 26
    .line 27
    new-instance v0, Landroid/graphics/RectF;

    .line 28
    .line 29
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, v1, Lcom/google/android/material/chip/Chip;->c:Landroid/graphics/RectF;

    .line 33
    .line 34
    new-instance v0, Lׅ/fl;

    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    invoke-direct {v0, v8, v1}, Lׅ/fl;-><init>(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, v1, Lcom/google/android/material/chip/Chip;->с:Lׅ/fl;

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v9

    .line 46
    const v10, 0x800013

    .line 47
    .line 48
    .line 49
    const/4 v11, 0x1

    .line 50
    if-nez v3, :cond_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const-string v0, "background"

    .line 54
    .line 55
    const-string v2, "http://schemas.android.com/apk/res/android"

    .line 56
    .line 57
    invoke-interface {v3, v2, v0}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v4, "Chip"

    .line 62
    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    const-string v0, "Do not set the background; Chip manages its own background drawable."

    .line 66
    .line 67
    invoke-static {v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    :cond_1
    const-string v0, "drawableLeft"

    .line 71
    .line 72
    invoke-interface {v3, v2, v0}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-nez v0, :cond_43

    .line 77
    .line 78
    const-string v0, "drawableStart"

    .line 79
    .line 80
    invoke-interface {v3, v2, v0}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    if-nez v0, :cond_42

    .line 85
    .line 86
    const-string v0, "drawableEnd"

    .line 87
    .line 88
    invoke-interface {v3, v2, v0}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-string v6, "Please set end drawable using R.attr#closeIcon."

    .line 93
    .line 94
    if-nez v0, :cond_41

    .line 95
    .line 96
    const-string v0, "drawableRight"

    .line 97
    .line 98
    invoke-interface {v3, v2, v0}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-nez v0, :cond_40

    .line 103
    .line 104
    const-string v0, "singleLine"

    .line 105
    .line 106
    invoke-interface {v3, v2, v0, v11}, Landroid/util/AttributeSet;->getAttributeBooleanValue(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_3f

    .line 111
    .line 112
    const-string v0, "lines"

    .line 113
    .line 114
    invoke-interface {v3, v2, v0, v11}, Landroid/util/AttributeSet;->getAttributeIntValue(Ljava/lang/String;Ljava/lang/String;I)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-ne v0, v11, :cond_3f

    .line 119
    .line 120
    const-string v0, "minLines"

    .line 121
    .line 122
    invoke-interface {v3, v2, v0, v11}, Landroid/util/AttributeSet;->getAttributeIntValue(Ljava/lang/String;Ljava/lang/String;I)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-ne v0, v11, :cond_3f

    .line 127
    .line 128
    const-string v0, "maxLines"

    .line 129
    .line 130
    invoke-interface {v3, v2, v0, v11}, Landroid/util/AttributeSet;->getAttributeIntValue(Ljava/lang/String;Ljava/lang/String;I)I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-ne v0, v11, :cond_3f

    .line 135
    .line 136
    const-string v0, "gravity"

    .line 137
    .line 138
    invoke-interface {v3, v2, v0, v10}, Landroid/util/AttributeSet;->getAttributeIntValue(Ljava/lang/String;Ljava/lang/String;I)I

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eq v0, v10, :cond_2

    .line 143
    .line 144
    const-string v0, "Chip text must be vertically center and start aligned"

    .line 145
    .line 146
    invoke-static {v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 147
    .line 148
    .line 149
    :cond_2
    :goto_0
    new-instance v12, Lׅ/jl;

    .line 150
    .line 151
    invoke-direct {v12, v9, v3}, Lׅ/jl;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 152
    .line 153
    .line 154
    new-array v7, v8, [I

    .line 155
    .line 156
    iget-object v2, v12, Lׅ/jl;->U:Landroid/content/Context;

    .line 157
    .line 158
    sget-object v4, Lׅ/va1;->A:[I

    .line 159
    .line 160
    const v6, 0x7f0e0a5a

    .line 161
    .line 162
    .line 163
    invoke-static/range {v2 .. v7}, Lׅ/uh;->T(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    const/16 v13, 0x25

    .line 168
    .line 169
    invoke-virtual {v2, v13}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    iput-boolean v0, v12, Lׅ/jl;->v0:Z

    .line 174
    .line 175
    const/16 v0, 0x19

    .line 176
    .line 177
    iget-object v6, v12, Lׅ/jl;->U:Landroid/content/Context;

    .line 178
    .line 179
    invoke-static {v0, v6, v2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    iget-object v7, v12, Lׅ/jl;->f:Landroid/content/res/ColorStateList;

    .line 184
    .line 185
    if-eq v7, v0, :cond_3

    .line 186
    .line 187
    iput-object v0, v12, Lׅ/jl;->f:Landroid/content/res/ColorStateList;

    .line 188
    .line 189
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-virtual {v12, v0}, Lׅ/jl;->onStateChange([I)Z

    .line 194
    .line 195
    .line 196
    :cond_3
    const/16 v0, 0xc

    .line 197
    .line 198
    invoke-static {v0, v6, v2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    iget-object v7, v12, Lׅ/jl;->g:Landroid/content/res/ColorStateList;

    .line 203
    .line 204
    if-eq v7, v0, :cond_4

    .line 205
    .line 206
    iput-object v0, v12, Lׅ/jl;->g:Landroid/content/res/ColorStateList;

    .line 207
    .line 208
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-virtual {v12, v0}, Lׅ/jl;->onStateChange([I)Z

    .line 213
    .line 214
    .line 215
    :cond_4
    const/16 v0, 0x14

    .line 216
    .line 217
    const/4 v7, 0x0

    .line 218
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    iget v14, v12, Lׅ/jl;->h:F

    .line 223
    .line 224
    cmpl-float v14, v14, v0

    .line 225
    .line 226
    if-eqz v14, :cond_5

    .line 227
    .line 228
    iput v0, v12, Lׅ/jl;->h:F

    .line 229
    .line 230
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 234
    .line 235
    .line 236
    :cond_5
    const/16 v0, 0xd

    .line 237
    .line 238
    invoke-virtual {v2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 239
    .line 240
    .line 241
    move-result v14

    .line 242
    if-eqz v14, :cond_6

    .line 243
    .line 244
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    iget v14, v12, Lׅ/jl;->i:F

    .line 249
    .line 250
    cmpl-float v14, v14, v0

    .line 251
    .line 252
    if-eqz v14, :cond_6

    .line 253
    .line 254
    iput v0, v12, Lׅ/jl;->i:F

    .line 255
    .line 256
    iget-object v14, v12, Lׅ/nq0;->B:Lׅ/mq0;

    .line 257
    .line 258
    iget-object v14, v14, Lׅ/mq0;->В:Lׅ/lu1;

    .line 259
    .line 260
    invoke-virtual {v14}, Lׅ/lu1;->Х()Lׅ/lu1;

    .line 261
    .line 262
    .line 263
    move-result-object v14

    .line 264
    new-instance v15, Lׅ/t0;

    .line 265
    .line 266
    invoke-direct {v15, v0}, Lׅ/t0;-><init>(F)V

    .line 267
    .line 268
    .line 269
    iput-object v15, v14, Lׅ/lu1;->х:Lׅ/fq;

    .line 270
    .line 271
    new-instance v15, Lׅ/t0;

    .line 272
    .line 273
    invoke-direct {v15, v0}, Lׅ/t0;-><init>(F)V

    .line 274
    .line 275
    .line 276
    iput-object v15, v14, Lׅ/lu1;->Х:Lׅ/fq;

    .line 277
    .line 278
    new-instance v15, Lׅ/t0;

    .line 279
    .line 280
    invoke-direct {v15, v0}, Lׅ/t0;-><init>(F)V

    .line 281
    .line 282
    .line 283
    iput-object v15, v14, Lׅ/lu1;->X:Lׅ/fq;

    .line 284
    .line 285
    new-instance v15, Lׅ/t0;

    .line 286
    .line 287
    invoke-direct {v15, v0}, Lׅ/t0;-><init>(F)V

    .line 288
    .line 289
    .line 290
    iput-object v15, v14, Lׅ/lu1;->x:Lׅ/fq;

    .line 291
    .line 292
    invoke-virtual {v14}, Lׅ/lu1;->В()Lׅ/lu1;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {v12, v0}, Lׅ/nq0;->В(Lׅ/lu1;)V

    .line 297
    .line 298
    .line 299
    :cond_6
    const/16 v14, 0x17

    .line 300
    .line 301
    invoke-static {v14, v6, v2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    iget-object v15, v12, Lׅ/jl;->j:Landroid/content/res/ColorStateList;

    .line 306
    .line 307
    if-eq v15, v0, :cond_8

    .line 308
    .line 309
    iput-object v0, v12, Lׅ/jl;->j:Landroid/content/res/ColorStateList;

    .line 310
    .line 311
    iget-boolean v15, v12, Lׅ/jl;->v0:Z

    .line 312
    .line 313
    if-eqz v15, :cond_7

    .line 314
    .line 315
    iget-object v15, v12, Lׅ/nq0;->B:Lׅ/mq0;

    .line 316
    .line 317
    iget-object v10, v15, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 318
    .line 319
    if-eq v10, v0, :cond_7

    .line 320
    .line 321
    iput-object v0, v15, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 322
    .line 323
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    invoke-virtual {v12, v0}, Lׅ/jl;->onStateChange([I)Z

    .line 328
    .line 329
    .line 330
    :cond_7
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-virtual {v12, v0}, Lׅ/jl;->onStateChange([I)Z

    .line 335
    .line 336
    .line 337
    :cond_8
    const/16 v0, 0x18

    .line 338
    .line 339
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    iget v10, v12, Lׅ/jl;->k:F

    .line 344
    .line 345
    cmpl-float v10, v10, v0

    .line 346
    .line 347
    if-eqz v10, :cond_a

    .line 348
    .line 349
    iput v0, v12, Lׅ/jl;->k:F

    .line 350
    .line 351
    iget-object v10, v12, Lׅ/jl;->V:Landroid/graphics/Paint;

    .line 352
    .line 353
    invoke-virtual {v10, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 354
    .line 355
    .line 356
    iget-boolean v10, v12, Lׅ/jl;->v0:Z

    .line 357
    .line 358
    if-eqz v10, :cond_9

    .line 359
    .line 360
    iget-object v10, v12, Lׅ/nq0;->B:Lׅ/mq0;

    .line 361
    .line 362
    iput v0, v10, Lׅ/mq0;->у:F

    .line 363
    .line 364
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 365
    .line 366
    .line 367
    :cond_9
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 368
    .line 369
    .line 370
    :cond_a
    const/16 v0, 0x24

    .line 371
    .line 372
    invoke-static {v0, v6, v2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    iget-object v10, v12, Lׅ/jl;->l:Landroid/content/res/ColorStateList;

    .line 377
    .line 378
    const/4 v15, 0x0

    .line 379
    if-eq v10, v0, :cond_b

    .line 380
    .line 381
    iput-object v0, v12, Lׅ/jl;->l:Landroid/content/res/ColorStateList;

    .line 382
    .line 383
    iput-object v15, v12, Lׅ/jl;->q0:Landroid/content/res/ColorStateList;

    .line 384
    .line 385
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    invoke-virtual {v12, v0}, Lׅ/jl;->onStateChange([I)Z

    .line 390
    .line 391
    .line 392
    :cond_b
    const/4 v0, 0x5

    .line 393
    invoke-virtual {v2, v0}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    if-nez v0, :cond_c

    .line 398
    .line 399
    const-string v0, ""

    .line 400
    .line 401
    :cond_c
    iget-object v10, v12, Lׅ/jl;->m:Ljava/lang/CharSequence;

    .line 402
    .line 403
    invoke-static {v10, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 404
    .line 405
    .line 406
    move-result v10

    .line 407
    if-nez v10, :cond_d

    .line 408
    .line 409
    iput-object v0, v12, Lׅ/jl;->m:Ljava/lang/CharSequence;

    .line 410
    .line 411
    iget-object v0, v12, Lׅ/jl;->b0:Lׅ/p02;

    .line 412
    .line 413
    iput-boolean v11, v0, Lׅ/p02;->A:Z

    .line 414
    .line 415
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 419
    .line 420
    .line 421
    :cond_d
    invoke-virtual {v2, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 422
    .line 423
    .line 424
    move-result v0

    .line 425
    if-eqz v0, :cond_e

    .line 426
    .line 427
    invoke-virtual {v2, v8, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    if-eqz v0, :cond_e

    .line 432
    .line 433
    new-instance v10, Lׅ/j02;

    .line 434
    .line 435
    invoke-direct {v10, v6, v0}, Lׅ/j02;-><init>(Landroid/content/Context;I)V

    .line 436
    .line 437
    .line 438
    goto :goto_1

    .line 439
    :cond_e
    move-object v10, v15

    .line 440
    :goto_1
    iget v0, v10, Lׅ/j02;->К:F

    .line 441
    .line 442
    invoke-virtual {v2, v11, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 443
    .line 444
    .line 445
    move-result v0

    .line 446
    iput v0, v10, Lׅ/j02;->К:F

    .line 447
    .line 448
    invoke-virtual {v12, v10}, Lׅ/jl;->b(Lׅ/j02;)V

    .line 449
    .line 450
    .line 451
    const/4 v0, 0x3

    .line 452
    invoke-virtual {v2, v0, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 453
    .line 454
    .line 455
    move-result v10

    .line 456
    const/4 v13, 0x2

    .line 457
    if-eq v10, v11, :cond_11

    .line 458
    .line 459
    if-eq v10, v13, :cond_10

    .line 460
    .line 461
    if-eq v10, v0, :cond_f

    .line 462
    .line 463
    goto :goto_2

    .line 464
    :cond_f
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 465
    .line 466
    iput-object v0, v12, Lׅ/jl;->s0:Landroid/text/TextUtils$TruncateAt;

    .line 467
    .line 468
    goto :goto_2

    .line 469
    :cond_10
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->MIDDLE:Landroid/text/TextUtils$TruncateAt;

    .line 470
    .line 471
    iput-object v0, v12, Lׅ/jl;->s0:Landroid/text/TextUtils$TruncateAt;

    .line 472
    .line 473
    goto :goto_2

    .line 474
    :cond_11
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->START:Landroid/text/TextUtils$TruncateAt;

    .line 475
    .line 476
    iput-object v0, v12, Lׅ/jl;->s0:Landroid/text/TextUtils$TruncateAt;

    .line 477
    .line 478
    :goto_2
    const/16 v0, 0x13

    .line 479
    .line 480
    invoke-virtual {v2, v0, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 481
    .line 482
    .line 483
    move-result v0

    .line 484
    invoke-virtual {v12, v0}, Lׅ/jl;->с(Z)V

    .line 485
    .line 486
    .line 487
    const-string v0, "http://schemas.android.com/apk/res-auto"

    .line 488
    .line 489
    if-eqz v3, :cond_12

    .line 490
    .line 491
    const-string v10, "chipIconEnabled"

    .line 492
    .line 493
    invoke-interface {v3, v0, v10}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v10

    .line 497
    if-eqz v10, :cond_12

    .line 498
    .line 499
    const-string v10, "chipIconVisible"

    .line 500
    .line 501
    invoke-interface {v3, v0, v10}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v10

    .line 505
    if-nez v10, :cond_12

    .line 506
    .line 507
    const/16 v10, 0x10

    .line 508
    .line 509
    invoke-virtual {v2, v10, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 510
    .line 511
    .line 512
    move-result v10

    .line 513
    invoke-virtual {v12, v10}, Lׅ/jl;->с(Z)V

    .line 514
    .line 515
    .line 516
    :cond_12
    const/16 v10, 0xf

    .line 517
    .line 518
    invoke-static {v10, v6, v2}, Lׅ/qq0;->g(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/graphics/drawable/Drawable;

    .line 519
    .line 520
    .line 521
    move-result-object v10

    .line 522
    iget-object v13, v12, Lׅ/jl;->q:Landroid/graphics/drawable/Drawable;

    .line 523
    .line 524
    if-eqz v13, :cond_13

    .line 525
    .line 526
    instance-of v14, v13, Lׅ/mb2;

    .line 527
    .line 528
    if-eqz v14, :cond_14

    .line 529
    .line 530
    check-cast v13, Lׅ/mb2;

    .line 531
    .line 532
    check-cast v13, Lׅ/nb2;

    .line 533
    .line 534
    iget-object v13, v13, Lׅ/nb2;->K:Landroid/graphics/drawable/Drawable;

    .line 535
    .line 536
    goto :goto_3

    .line 537
    :cond_13
    move-object v13, v15

    .line 538
    :cond_14
    :goto_3
    if-eq v13, v10, :cond_17

    .line 539
    .line 540
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 541
    .line 542
    .line 543
    move-result v14

    .line 544
    if-eqz v10, :cond_15

    .line 545
    .line 546
    invoke-static {v10}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 547
    .line 548
    .line 549
    move-result-object v10

    .line 550
    invoke-virtual {v10}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 551
    .line 552
    .line 553
    move-result-object v10

    .line 554
    goto :goto_4

    .line 555
    :cond_15
    move-object v10, v15

    .line 556
    :goto_4
    iput-object v10, v12, Lׅ/jl;->q:Landroid/graphics/drawable/Drawable;

    .line 557
    .line 558
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 559
    .line 560
    .line 561
    move-result v10

    .line 562
    invoke-static {v13}, Lׅ/jl;->g(Landroid/graphics/drawable/Drawable;)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v12}, Lׅ/jl;->e()Z

    .line 566
    .line 567
    .line 568
    move-result v13

    .line 569
    if-eqz v13, :cond_16

    .line 570
    .line 571
    iget-object v13, v12, Lׅ/jl;->q:Landroid/graphics/drawable/Drawable;

    .line 572
    .line 573
    invoke-virtual {v12, v13}, Lׅ/jl;->P(Landroid/graphics/drawable/Drawable;)V

    .line 574
    .line 575
    .line 576
    :cond_16
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 577
    .line 578
    .line 579
    cmpl-float v10, v14, v10

    .line 580
    .line 581
    if-eqz v10, :cond_17

    .line 582
    .line 583
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 584
    .line 585
    .line 586
    :cond_17
    const/16 v10, 0x12

    .line 587
    .line 588
    invoke-virtual {v2, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 589
    .line 590
    .line 591
    move-result v13

    .line 592
    if-eqz v13, :cond_19

    .line 593
    .line 594
    invoke-static {v10, v6, v2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 595
    .line 596
    .line 597
    move-result-object v10

    .line 598
    iput-boolean v11, v12, Lׅ/jl;->t:Z

    .line 599
    .line 600
    iget-object v13, v12, Lׅ/jl;->r:Landroid/content/res/ColorStateList;

    .line 601
    .line 602
    if-eq v13, v10, :cond_19

    .line 603
    .line 604
    iput-object v10, v12, Lׅ/jl;->r:Landroid/content/res/ColorStateList;

    .line 605
    .line 606
    invoke-virtual {v12}, Lׅ/jl;->e()Z

    .line 607
    .line 608
    .line 609
    move-result v13

    .line 610
    if-eqz v13, :cond_18

    .line 611
    .line 612
    iget-object v13, v12, Lׅ/jl;->q:Landroid/graphics/drawable/Drawable;

    .line 613
    .line 614
    invoke-virtual {v13, v10}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 615
    .line 616
    .line 617
    :cond_18
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 618
    .line 619
    .line 620
    move-result-object v10

    .line 621
    invoke-virtual {v12, v10}, Lׅ/jl;->onStateChange([I)Z

    .line 622
    .line 623
    .line 624
    :cond_19
    const/16 v10, 0x11

    .line 625
    .line 626
    const/high16 v13, -0x40800000    # -1.0f

    .line 627
    .line 628
    invoke-virtual {v2, v10, v13}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 629
    .line 630
    .line 631
    move-result v10

    .line 632
    iget v13, v12, Lׅ/jl;->s:F

    .line 633
    .line 634
    cmpl-float v13, v13, v10

    .line 635
    .line 636
    if-eqz v13, :cond_1a

    .line 637
    .line 638
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 639
    .line 640
    .line 641
    move-result v13

    .line 642
    iput v10, v12, Lׅ/jl;->s:F

    .line 643
    .line 644
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 645
    .line 646
    .line 647
    move-result v10

    .line 648
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 649
    .line 650
    .line 651
    cmpl-float v10, v13, v10

    .line 652
    .line 653
    if-eqz v10, :cond_1a

    .line 654
    .line 655
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 656
    .line 657
    .line 658
    :cond_1a
    const/16 v10, 0x1f

    .line 659
    .line 660
    invoke-virtual {v2, v10, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 661
    .line 662
    .line 663
    move-result v10

    .line 664
    invoke-virtual {v12, v10}, Lׅ/jl;->a(Z)V

    .line 665
    .line 666
    .line 667
    if-eqz v3, :cond_1b

    .line 668
    .line 669
    const-string v10, "closeIconEnabled"

    .line 670
    .line 671
    invoke-interface {v3, v0, v10}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 672
    .line 673
    .line 674
    move-result-object v10

    .line 675
    if-eqz v10, :cond_1b

    .line 676
    .line 677
    const-string v10, "closeIconVisible"

    .line 678
    .line 679
    invoke-interface {v3, v0, v10}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 680
    .line 681
    .line 682
    move-result-object v10

    .line 683
    if-nez v10, :cond_1b

    .line 684
    .line 685
    const/16 v10, 0x1a

    .line 686
    .line 687
    invoke-virtual {v2, v10, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 688
    .line 689
    .line 690
    move-result v10

    .line 691
    invoke-virtual {v12, v10}, Lׅ/jl;->a(Z)V

    .line 692
    .line 693
    .line 694
    :cond_1b
    const/4 v10, 0x7

    .line 695
    invoke-static {v10, v6, v2}, Lׅ/qq0;->g(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/graphics/drawable/Drawable;

    .line 696
    .line 697
    .line 698
    move-result-object v10

    .line 699
    iget-object v13, v12, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 700
    .line 701
    if-eqz v13, :cond_1c

    .line 702
    .line 703
    instance-of v14, v13, Lׅ/mb2;

    .line 704
    .line 705
    if-eqz v14, :cond_1d

    .line 706
    .line 707
    check-cast v13, Lׅ/mb2;

    .line 708
    .line 709
    check-cast v13, Lׅ/nb2;

    .line 710
    .line 711
    iget-object v13, v13, Lׅ/nb2;->K:Landroid/graphics/drawable/Drawable;

    .line 712
    .line 713
    goto :goto_5

    .line 714
    :cond_1c
    move-object v13, v15

    .line 715
    :cond_1d
    :goto_5
    if-eq v13, v10, :cond_20

    .line 716
    .line 717
    invoke-virtual {v12}, Lׅ/jl;->О()F

    .line 718
    .line 719
    .line 720
    move-result v14

    .line 721
    if-eqz v10, :cond_1e

    .line 722
    .line 723
    invoke-static {v10}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 724
    .line 725
    .line 726
    move-result-object v10

    .line 727
    invoke-virtual {v10}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 728
    .line 729
    .line 730
    move-result-object v10

    .line 731
    goto :goto_6

    .line 732
    :cond_1e
    move-object v10, v15

    .line 733
    :goto_6
    iput-object v10, v12, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 734
    .line 735
    sget-object v10, Lׅ/mk1;->В:[I

    .line 736
    .line 737
    new-instance v10, Landroid/graphics/drawable/RippleDrawable;

    .line 738
    .line 739
    iget-object v15, v12, Lׅ/jl;->l:Landroid/content/res/ColorStateList;

    .line 740
    .line 741
    invoke-static {v15}, Lׅ/mk1;->В(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    .line 742
    .line 743
    .line 744
    move-result-object v15

    .line 745
    iget-object v11, v12, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 746
    .line 747
    sget-object v5, Lׅ/jl;->x0:Landroid/graphics/drawable/ShapeDrawable;

    .line 748
    .line 749
    invoke-direct {v10, v15, v11, v5}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 750
    .line 751
    .line 752
    iput-object v10, v12, Lׅ/jl;->w:Landroid/graphics/drawable/RippleDrawable;

    .line 753
    .line 754
    invoke-virtual {v12}, Lׅ/jl;->О()F

    .line 755
    .line 756
    .line 757
    move-result v5

    .line 758
    invoke-static {v13}, Lׅ/jl;->g(Landroid/graphics/drawable/Drawable;)V

    .line 759
    .line 760
    .line 761
    invoke-virtual {v12}, Lׅ/jl;->f()Z

    .line 762
    .line 763
    .line 764
    move-result v10

    .line 765
    if-eqz v10, :cond_1f

    .line 766
    .line 767
    iget-object v10, v12, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 768
    .line 769
    invoke-virtual {v12, v10}, Lׅ/jl;->P(Landroid/graphics/drawable/Drawable;)V

    .line 770
    .line 771
    .line 772
    :cond_1f
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 773
    .line 774
    .line 775
    cmpl-float v5, v14, v5

    .line 776
    .line 777
    if-eqz v5, :cond_20

    .line 778
    .line 779
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 780
    .line 781
    .line 782
    :cond_20
    const/16 v5, 0x1e

    .line 783
    .line 784
    invoke-static {v5, v6, v2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 785
    .line 786
    .line 787
    move-result-object v5

    .line 788
    iget-object v10, v12, Lׅ/jl;->z:Landroid/content/res/ColorStateList;

    .line 789
    .line 790
    if-eq v10, v5, :cond_22

    .line 791
    .line 792
    iput-object v5, v12, Lׅ/jl;->z:Landroid/content/res/ColorStateList;

    .line 793
    .line 794
    invoke-virtual {v12}, Lׅ/jl;->f()Z

    .line 795
    .line 796
    .line 797
    move-result v10

    .line 798
    if-eqz v10, :cond_21

    .line 799
    .line 800
    iget-object v10, v12, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 801
    .line 802
    invoke-virtual {v10, v5}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 803
    .line 804
    .line 805
    :cond_21
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 806
    .line 807
    .line 808
    move-result-object v5

    .line 809
    invoke-virtual {v12, v5}, Lׅ/jl;->onStateChange([I)Z

    .line 810
    .line 811
    .line 812
    :cond_22
    const/16 v5, 0x1c

    .line 813
    .line 814
    invoke-virtual {v2, v5, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 815
    .line 816
    .line 817
    move-result v5

    .line 818
    iget v10, v12, Lׅ/jl;->D:F

    .line 819
    .line 820
    cmpl-float v10, v10, v5

    .line 821
    .line 822
    if-eqz v10, :cond_23

    .line 823
    .line 824
    iput v5, v12, Lׅ/jl;->D:F

    .line 825
    .line 826
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 827
    .line 828
    .line 829
    invoke-virtual {v12}, Lׅ/jl;->f()Z

    .line 830
    .line 831
    .line 832
    move-result v5

    .line 833
    if-eqz v5, :cond_23

    .line 834
    .line 835
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 836
    .line 837
    .line 838
    :cond_23
    const/4 v5, 0x6

    .line 839
    invoke-virtual {v2, v5, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 840
    .line 841
    .line 842
    move-result v5

    .line 843
    iget-boolean v10, v12, Lׅ/jl;->E:Z

    .line 844
    .line 845
    if-eq v10, v5, :cond_25

    .line 846
    .line 847
    iput-boolean v5, v12, Lׅ/jl;->E:Z

    .line 848
    .line 849
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 850
    .line 851
    .line 852
    move-result v10

    .line 853
    if-nez v5, :cond_24

    .line 854
    .line 855
    iget-boolean v5, v12, Lׅ/jl;->i0:Z

    .line 856
    .line 857
    if-eqz v5, :cond_24

    .line 858
    .line 859
    iput-boolean v8, v12, Lׅ/jl;->i0:Z

    .line 860
    .line 861
    :cond_24
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 862
    .line 863
    .line 864
    move-result v5

    .line 865
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 866
    .line 867
    .line 868
    cmpl-float v5, v10, v5

    .line 869
    .line 870
    if-eqz v5, :cond_25

    .line 871
    .line 872
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 873
    .line 874
    .line 875
    :cond_25
    const/16 v5, 0xb

    .line 876
    .line 877
    invoke-virtual {v2, v5, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 878
    .line 879
    .line 880
    move-result v5

    .line 881
    invoke-virtual {v12, v5}, Lׅ/jl;->c(Z)V

    .line 882
    .line 883
    .line 884
    if-eqz v3, :cond_26

    .line 885
    .line 886
    const-string v5, "checkedIconEnabled"

    .line 887
    .line 888
    invoke-interface {v3, v0, v5}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v5

    .line 892
    if-eqz v5, :cond_26

    .line 893
    .line 894
    const-string v5, "checkedIconVisible"

    .line 895
    .line 896
    invoke-interface {v3, v0, v5}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 897
    .line 898
    .line 899
    move-result-object v0

    .line 900
    if-nez v0, :cond_26

    .line 901
    .line 902
    const/16 v0, 0x9

    .line 903
    .line 904
    invoke-virtual {v2, v0, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 905
    .line 906
    .line 907
    move-result v0

    .line 908
    invoke-virtual {v12, v0}, Lׅ/jl;->c(Z)V

    .line 909
    .line 910
    .line 911
    :cond_26
    const/16 v0, 0x8

    .line 912
    .line 913
    invoke-static {v0, v6, v2}, Lׅ/qq0;->g(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/graphics/drawable/Drawable;

    .line 914
    .line 915
    .line 916
    move-result-object v0

    .line 917
    iget-object v5, v12, Lׅ/jl;->G:Landroid/graphics/drawable/Drawable;

    .line 918
    .line 919
    if-eq v5, v0, :cond_27

    .line 920
    .line 921
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 922
    .line 923
    .line 924
    move-result v5

    .line 925
    iput-object v0, v12, Lׅ/jl;->G:Landroid/graphics/drawable/Drawable;

    .line 926
    .line 927
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 928
    .line 929
    .line 930
    move-result v0

    .line 931
    iget-object v10, v12, Lׅ/jl;->G:Landroid/graphics/drawable/Drawable;

    .line 932
    .line 933
    invoke-static {v10}, Lׅ/jl;->g(Landroid/graphics/drawable/Drawable;)V

    .line 934
    .line 935
    .line 936
    iget-object v10, v12, Lׅ/jl;->G:Landroid/graphics/drawable/Drawable;

    .line 937
    .line 938
    invoke-virtual {v12, v10}, Lׅ/jl;->P(Landroid/graphics/drawable/Drawable;)V

    .line 939
    .line 940
    .line 941
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 942
    .line 943
    .line 944
    cmpl-float v0, v5, v0

    .line 945
    .line 946
    if-eqz v0, :cond_27

    .line 947
    .line 948
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 949
    .line 950
    .line 951
    :cond_27
    const/16 v0, 0xa

    .line 952
    .line 953
    invoke-virtual {v2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 954
    .line 955
    .line 956
    move-result v5

    .line 957
    if-eqz v5, :cond_29

    .line 958
    .line 959
    invoke-static {v0, v6, v2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 960
    .line 961
    .line 962
    move-result-object v0

    .line 963
    iget-object v5, v12, Lׅ/jl;->I:Landroid/content/res/ColorStateList;

    .line 964
    .line 965
    if-eq v5, v0, :cond_29

    .line 966
    .line 967
    iput-object v0, v12, Lׅ/jl;->I:Landroid/content/res/ColorStateList;

    .line 968
    .line 969
    iget-boolean v5, v12, Lׅ/jl;->F:Z

    .line 970
    .line 971
    if-eqz v5, :cond_28

    .line 972
    .line 973
    iget-object v5, v12, Lׅ/jl;->G:Landroid/graphics/drawable/Drawable;

    .line 974
    .line 975
    if-eqz v5, :cond_28

    .line 976
    .line 977
    iget-boolean v10, v12, Lׅ/jl;->E:Z

    .line 978
    .line 979
    if-eqz v10, :cond_28

    .line 980
    .line 981
    invoke-virtual {v5, v0}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 982
    .line 983
    .line 984
    :cond_28
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 985
    .line 986
    .line 987
    move-result-object v0

    .line 988
    invoke-virtual {v12, v0}, Lׅ/jl;->onStateChange([I)Z

    .line 989
    .line 990
    .line 991
    :cond_29
    const/16 v0, 0x27

    .line 992
    .line 993
    invoke-virtual {v2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 994
    .line 995
    .line 996
    move-result v5

    .line 997
    const-string v10, "Can\'t load animation resource ID #0x"

    .line 998
    .line 999
    const-string v11, "MotionSpec"

    .line 1000
    .line 1001
    if-eqz v5, :cond_2b

    .line 1002
    .line 1003
    invoke-virtual {v2, v0, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1004
    .line 1005
    .line 1006
    move-result v5

    .line 1007
    if-eqz v5, :cond_2b

    .line 1008
    .line 1009
    :try_start_0
    invoke-static {v6, v5}, Landroid/animation/AnimatorInflater;->loadAnimator(Landroid/content/Context;I)Landroid/animation/Animator;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v0

    .line 1013
    instance-of v13, v0, Landroid/animation/AnimatorSet;

    .line 1014
    .line 1015
    if-eqz v13, :cond_2a

    .line 1016
    .line 1017
    check-cast v0, Landroid/animation/AnimatorSet;

    .line 1018
    .line 1019
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->getChildAnimations()Ljava/util/ArrayList;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v0

    .line 1023
    invoke-static {v0}, Lׅ/uv0;->В(Ljava/util/ArrayList;)Lׅ/uv0;

    .line 1024
    .line 1025
    .line 1026
    goto :goto_8

    .line 1027
    :catch_0
    move-exception v0

    .line 1028
    goto :goto_7

    .line 1029
    :cond_2a
    if-eqz v0, :cond_2b

    .line 1030
    .line 1031
    new-instance v13, Ljava/util/ArrayList;

    .line 1032
    .line 1033
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 1034
    .line 1035
    .line 1036
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1037
    .line 1038
    .line 1039
    invoke-static {v13}, Lׅ/uv0;->В(Ljava/util/ArrayList;)Lׅ/uv0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 1040
    .line 1041
    .line 1042
    goto :goto_8

    .line 1043
    :goto_7
    new-instance v13, Ljava/lang/StringBuilder;

    .line 1044
    .line 1045
    invoke-direct {v13, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1046
    .line 1047
    .line 1048
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v5

    .line 1052
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1053
    .line 1054
    .line 1055
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v5

    .line 1059
    invoke-static {v11, v5, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1060
    .line 1061
    .line 1062
    :cond_2b
    :goto_8
    const/16 v0, 0x21

    .line 1063
    .line 1064
    invoke-virtual {v2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1065
    .line 1066
    .line 1067
    move-result v5

    .line 1068
    if-eqz v5, :cond_2d

    .line 1069
    .line 1070
    invoke-virtual {v2, v0, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1071
    .line 1072
    .line 1073
    move-result v5

    .line 1074
    if-eqz v5, :cond_2d

    .line 1075
    .line 1076
    :try_start_1
    invoke-static {v6, v5}, Landroid/animation/AnimatorInflater;->loadAnimator(Landroid/content/Context;I)Landroid/animation/Animator;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v0

    .line 1080
    instance-of v6, v0, Landroid/animation/AnimatorSet;

    .line 1081
    .line 1082
    if-eqz v6, :cond_2c

    .line 1083
    .line 1084
    check-cast v0, Landroid/animation/AnimatorSet;

    .line 1085
    .line 1086
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->getChildAnimations()Ljava/util/ArrayList;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v0

    .line 1090
    invoke-static {v0}, Lׅ/uv0;->В(Ljava/util/ArrayList;)Lׅ/uv0;

    .line 1091
    .line 1092
    .line 1093
    goto :goto_a

    .line 1094
    :catch_1
    move-exception v0

    .line 1095
    goto :goto_9

    .line 1096
    :cond_2c
    if-eqz v0, :cond_2d

    .line 1097
    .line 1098
    new-instance v6, Ljava/util/ArrayList;

    .line 1099
    .line 1100
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1101
    .line 1102
    .line 1103
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1104
    .line 1105
    .line 1106
    invoke-static {v6}, Lׅ/uv0;->В(Ljava/util/ArrayList;)Lׅ/uv0;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 1107
    .line 1108
    .line 1109
    goto :goto_a

    .line 1110
    :goto_9
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1111
    .line 1112
    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1113
    .line 1114
    .line 1115
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v5

    .line 1119
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1120
    .line 1121
    .line 1122
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v5

    .line 1126
    invoke-static {v11, v5, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1127
    .line 1128
    .line 1129
    :cond_2d
    :goto_a
    const/16 v0, 0x16

    .line 1130
    .line 1131
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 1132
    .line 1133
    .line 1134
    move-result v0

    .line 1135
    iget v5, v12, Lׅ/jl;->J:F

    .line 1136
    .line 1137
    cmpl-float v5, v5, v0

    .line 1138
    .line 1139
    if-eqz v5, :cond_2e

    .line 1140
    .line 1141
    iput v0, v12, Lׅ/jl;->J:F

    .line 1142
    .line 1143
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 1144
    .line 1145
    .line 1146
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 1147
    .line 1148
    .line 1149
    :cond_2e
    const/16 v0, 0x23

    .line 1150
    .line 1151
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 1152
    .line 1153
    .line 1154
    move-result v0

    .line 1155
    iget v5, v12, Lׅ/jl;->L:F

    .line 1156
    .line 1157
    cmpl-float v5, v5, v0

    .line 1158
    .line 1159
    if-eqz v5, :cond_2f

    .line 1160
    .line 1161
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 1162
    .line 1163
    .line 1164
    move-result v5

    .line 1165
    iput v0, v12, Lׅ/jl;->L:F

    .line 1166
    .line 1167
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 1168
    .line 1169
    .line 1170
    move-result v0

    .line 1171
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 1172
    .line 1173
    .line 1174
    cmpl-float v0, v5, v0

    .line 1175
    .line 1176
    if-eqz v0, :cond_2f

    .line 1177
    .line 1178
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 1179
    .line 1180
    .line 1181
    :cond_2f
    const/16 v0, 0x22

    .line 1182
    .line 1183
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 1184
    .line 1185
    .line 1186
    move-result v0

    .line 1187
    iget v5, v12, Lׅ/jl;->M:F

    .line 1188
    .line 1189
    cmpl-float v5, v5, v0

    .line 1190
    .line 1191
    if-eqz v5, :cond_30

    .line 1192
    .line 1193
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 1194
    .line 1195
    .line 1196
    move-result v5

    .line 1197
    iput v0, v12, Lׅ/jl;->M:F

    .line 1198
    .line 1199
    invoke-virtual {v12}, Lׅ/jl;->p()F

    .line 1200
    .line 1201
    .line 1202
    move-result v0

    .line 1203
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 1204
    .line 1205
    .line 1206
    cmpl-float v0, v5, v0

    .line 1207
    .line 1208
    if-eqz v0, :cond_30

    .line 1209
    .line 1210
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 1211
    .line 1212
    .line 1213
    :cond_30
    const/16 v0, 0x29

    .line 1214
    .line 1215
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 1216
    .line 1217
    .line 1218
    move-result v0

    .line 1219
    iget v5, v12, Lׅ/jl;->N:F

    .line 1220
    .line 1221
    cmpl-float v5, v5, v0

    .line 1222
    .line 1223
    if-eqz v5, :cond_31

    .line 1224
    .line 1225
    iput v0, v12, Lׅ/jl;->N:F

    .line 1226
    .line 1227
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 1228
    .line 1229
    .line 1230
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 1231
    .line 1232
    .line 1233
    :cond_31
    const/16 v0, 0x28

    .line 1234
    .line 1235
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 1236
    .line 1237
    .line 1238
    move-result v0

    .line 1239
    iget v5, v12, Lׅ/jl;->Q:F

    .line 1240
    .line 1241
    cmpl-float v5, v5, v0

    .line 1242
    .line 1243
    if-eqz v5, :cond_32

    .line 1244
    .line 1245
    iput v0, v12, Lׅ/jl;->Q:F

    .line 1246
    .line 1247
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 1248
    .line 1249
    .line 1250
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 1251
    .line 1252
    .line 1253
    :cond_32
    const/16 v0, 0x1d

    .line 1254
    .line 1255
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 1256
    .line 1257
    .line 1258
    move-result v0

    .line 1259
    iget v5, v12, Lׅ/jl;->R:F

    .line 1260
    .line 1261
    cmpl-float v5, v5, v0

    .line 1262
    .line 1263
    if-eqz v5, :cond_33

    .line 1264
    .line 1265
    iput v0, v12, Lׅ/jl;->R:F

    .line 1266
    .line 1267
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 1268
    .line 1269
    .line 1270
    invoke-virtual {v12}, Lׅ/jl;->f()Z

    .line 1271
    .line 1272
    .line 1273
    move-result v0

    .line 1274
    if-eqz v0, :cond_33

    .line 1275
    .line 1276
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 1277
    .line 1278
    .line 1279
    :cond_33
    const/16 v0, 0x1b

    .line 1280
    .line 1281
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 1282
    .line 1283
    .line 1284
    move-result v0

    .line 1285
    iget v5, v12, Lׅ/jl;->S:F

    .line 1286
    .line 1287
    cmpl-float v5, v5, v0

    .line 1288
    .line 1289
    if-eqz v5, :cond_34

    .line 1290
    .line 1291
    iput v0, v12, Lׅ/jl;->S:F

    .line 1292
    .line 1293
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 1294
    .line 1295
    .line 1296
    invoke-virtual {v12}, Lׅ/jl;->f()Z

    .line 1297
    .line 1298
    .line 1299
    move-result v0

    .line 1300
    if-eqz v0, :cond_34

    .line 1301
    .line 1302
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 1303
    .line 1304
    .line 1305
    :cond_34
    const/16 v0, 0xe

    .line 1306
    .line 1307
    invoke-virtual {v2, v0, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 1308
    .line 1309
    .line 1310
    move-result v0

    .line 1311
    iget v5, v12, Lׅ/jl;->T:F

    .line 1312
    .line 1313
    cmpl-float v5, v5, v0

    .line 1314
    .line 1315
    if-eqz v5, :cond_35

    .line 1316
    .line 1317
    iput v0, v12, Lׅ/jl;->T:F

    .line 1318
    .line 1319
    invoke-virtual {v12}, Lׅ/nq0;->invalidateSelf()V

    .line 1320
    .line 1321
    .line 1322
    invoke-virtual {v12}, Lׅ/jl;->C()V

    .line 1323
    .line 1324
    .line 1325
    :cond_35
    const/4 v0, 0x4

    .line 1326
    const v5, 0x7fffffff

    .line 1327
    .line 1328
    .line 1329
    invoke-virtual {v2, v0, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 1330
    .line 1331
    .line 1332
    move-result v0

    .line 1333
    iput v0, v12, Lׅ/jl;->u0:I

    .line 1334
    .line 1335
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 1336
    .line 1337
    .line 1338
    new-array v7, v8, [I

    .line 1339
    .line 1340
    const v6, 0x7f0e0a5a

    .line 1341
    .line 1342
    .line 1343
    const v5, 0x7f010953

    .line 1344
    .line 1345
    .line 1346
    invoke-static {v9, v3, v5, v6}, Lׅ/uh;->x(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 1347
    .line 1348
    .line 1349
    move-object v2, v9

    .line 1350
    invoke-static/range {v2 .. v7}, Lׅ/uh;->P(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 1351
    .line 1352
    .line 1353
    invoke-virtual {v2, v3, v4, v5, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 1354
    .line 1355
    .line 1356
    move-result-object v0

    .line 1357
    const/16 v6, 0x20

    .line 1358
    .line 1359
    invoke-virtual {v0, v6, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 1360
    .line 1361
    .line 1362
    move-result v6

    .line 1363
    iput-boolean v6, v1, Lcom/google/android/material/chip/Chip;->о:Z

    .line 1364
    .line 1365
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v6

    .line 1369
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v6

    .line 1373
    const/16 v7, 0x30

    .line 1374
    .line 1375
    int-to-float v7, v7

    .line 1376
    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 1377
    .line 1378
    .line 1379
    move-result-object v6

    .line 1380
    const/4 v9, 0x1

    .line 1381
    invoke-static {v9, v7, v6}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 1382
    .line 1383
    .line 1384
    move-result v6

    .line 1385
    float-to-double v6, v6

    .line 1386
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 1387
    .line 1388
    .line 1389
    move-result-wide v6

    .line 1390
    double-to-float v6, v6

    .line 1391
    const/16 v7, 0x15

    .line 1392
    .line 1393
    invoke-virtual {v0, v7, v6}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 1394
    .line 1395
    .line 1396
    move-result v6

    .line 1397
    float-to-double v6, v6

    .line 1398
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 1399
    .line 1400
    .line 1401
    move-result-wide v6

    .line 1402
    double-to-int v6, v6

    .line 1403
    iput v6, v1, Lcom/google/android/material/chip/Chip;->C:I

    .line 1404
    .line 1405
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 1406
    .line 1407
    .line 1408
    iget-object v0, v1, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 1409
    .line 1410
    if-eq v0, v12, :cond_37

    .line 1411
    .line 1412
    if-eqz v0, :cond_36

    .line 1413
    .line 1414
    new-instance v6, Ljava/lang/ref/WeakReference;

    .line 1415
    .line 1416
    const/4 v7, 0x0

    .line 1417
    invoke-direct {v6, v7}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 1418
    .line 1419
    .line 1420
    iput-object v6, v0, Lׅ/jl;->r0:Ljava/lang/ref/WeakReference;

    .line 1421
    .line 1422
    :cond_36
    iput-object v12, v1, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 1423
    .line 1424
    iput-boolean v8, v12, Lׅ/jl;->t0:Z

    .line 1425
    .line 1426
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 1427
    .line 1428
    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 1429
    .line 1430
    .line 1431
    iput-object v0, v12, Lׅ/jl;->r0:Ljava/lang/ref/WeakReference;

    .line 1432
    .line 1433
    iget v0, v1, Lcom/google/android/material/chip/Chip;->C:I

    .line 1434
    .line 1435
    invoke-virtual {v1, v0}, Lcom/google/android/material/chip/Chip;->A(I)V

    .line 1436
    .line 1437
    .line 1438
    :cond_37
    invoke-static {v1}, Lׅ/k72;->A(Landroid/view/View;)F

    .line 1439
    .line 1440
    .line 1441
    move-result v0

    .line 1442
    invoke-virtual {v12, v0}, Lׅ/nq0;->у(F)V

    .line 1443
    .line 1444
    .line 1445
    new-array v7, v8, [I

    .line 1446
    .line 1447
    const v6, 0x7f0e0a5a

    .line 1448
    .line 1449
    .line 1450
    invoke-static {v2, v3, v5, v6}, Lׅ/uh;->x(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 1451
    .line 1452
    .line 1453
    invoke-static/range {v2 .. v7}, Lׅ/uh;->P(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 1454
    .line 1455
    .line 1456
    invoke-virtual {v2, v3, v4, v5, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v0

    .line 1460
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1461
    .line 1462
    const/16 v4, 0x17

    .line 1463
    .line 1464
    if-ge v3, v4, :cond_38

    .line 1465
    .line 1466
    const/4 v3, 0x2

    .line 1467
    invoke-static {v3, v2, v0}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v2

    .line 1471
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 1472
    .line 1473
    .line 1474
    :cond_38
    const/16 v2, 0x25

    .line 1475
    .line 1476
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1477
    .line 1478
    .line 1479
    move-result v2

    .line 1480
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 1481
    .line 1482
    .line 1483
    new-instance v0, Lׅ/hl;

    .line 1484
    .line 1485
    invoke-direct {v0, v1, v1}, Lׅ/hl;-><init>(Lcom/google/android/material/chip/Chip;Lcom/google/android/material/chip/Chip;)V

    .line 1486
    .line 1487
    .line 1488
    iget-object v0, v1, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 1489
    .line 1490
    if-eqz v0, :cond_3b

    .line 1491
    .line 1492
    iget-object v7, v0, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 1493
    .line 1494
    if-eqz v7, :cond_39

    .line 1495
    .line 1496
    instance-of v3, v7, Lׅ/mb2;

    .line 1497
    .line 1498
    if-eqz v3, :cond_3a

    .line 1499
    .line 1500
    check-cast v7, Lׅ/mb2;

    .line 1501
    .line 1502
    check-cast v7, Lׅ/nb2;

    .line 1503
    .line 1504
    iget-object v7, v7, Lׅ/nb2;->K:Landroid/graphics/drawable/Drawable;

    .line 1505
    .line 1506
    goto :goto_b

    .line 1507
    :cond_39
    const/4 v7, 0x0

    .line 1508
    :cond_3a
    :goto_b
    if-eqz v7, :cond_3b

    .line 1509
    .line 1510
    if-eqz v0, :cond_3b

    .line 1511
    .line 1512
    iget-boolean v0, v0, Lׅ/jl;->u:Z

    .line 1513
    .line 1514
    :cond_3b
    const/4 v7, 0x0

    .line 1515
    invoke-static {v1, v7}, Lׅ/t72;->О(Landroid/view/View;Lׅ/i1;)V

    .line 1516
    .line 1517
    .line 1518
    if-nez v2, :cond_3c

    .line 1519
    .line 1520
    new-instance v0, Lׅ/gl;

    .line 1521
    .line 1522
    invoke-direct {v0, v1}, Lׅ/gl;-><init>(Lcom/google/android/material/chip/Chip;)V

    .line 1523
    .line 1524
    .line 1525
    invoke-virtual {v1, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 1526
    .line 1527
    .line 1528
    :cond_3c
    iget-boolean v0, v1, Lcom/google/android/material/chip/Chip;->р:Z

    .line 1529
    .line 1530
    invoke-virtual {v1, v0}, Lcom/google/android/material/chip/Chip;->setChecked(Z)V

    .line 1531
    .line 1532
    .line 1533
    iget-object v0, v12, Lׅ/jl;->m:Ljava/lang/CharSequence;

    .line 1534
    .line 1535
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1536
    .line 1537
    .line 1538
    iget-object v0, v12, Lׅ/jl;->s0:Landroid/text/TextUtils$TruncateAt;

    .line 1539
    .line 1540
    invoke-virtual {v1, v0}, Lcom/google/android/material/chip/Chip;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 1541
    .line 1542
    .line 1543
    invoke-virtual {v1}, Lcom/google/android/material/chip/Chip;->X()V

    .line 1544
    .line 1545
    .line 1546
    iget-object v0, v1, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 1547
    .line 1548
    iget-boolean v0, v0, Lׅ/jl;->t0:Z

    .line 1549
    .line 1550
    if-nez v0, :cond_3d

    .line 1551
    .line 1552
    const/4 v9, 0x1

    .line 1553
    invoke-virtual {v1, v9}, Lcom/google/android/material/chip/Chip;->setLines(I)V

    .line 1554
    .line 1555
    .line 1556
    invoke-virtual {v1, v9}, Landroid/widget/TextView;->setHorizontallyScrolling(Z)V

    .line 1557
    .line 1558
    .line 1559
    :cond_3d
    const v2, 0x800013

    .line 1560
    .line 1561
    .line 1562
    invoke-super {v1, v2}, Landroid/widget/CheckBox;->setGravity(I)V

    .line 1563
    .line 1564
    .line 1565
    invoke-virtual {v1}, Lcom/google/android/material/chip/Chip;->Х()V

    .line 1566
    .line 1567
    .line 1568
    iget-boolean v0, v1, Lcom/google/android/material/chip/Chip;->о:Z

    .line 1569
    .line 1570
    if-eqz v0, :cond_3e

    .line 1571
    .line 1572
    iget v0, v1, Lcom/google/android/material/chip/Chip;->C:I

    .line 1573
    .line 1574
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setMinHeight(I)V

    .line 1575
    .line 1576
    .line 1577
    :cond_3e
    invoke-virtual {v1}, Landroid/view/View;->getLayoutDirection()I

    .line 1578
    .line 1579
    .line 1580
    move-result v0

    .line 1581
    iput v0, v1, Lcom/google/android/material/chip/Chip;->o:I

    .line 1582
    .line 1583
    return-void

    .line 1584
    :cond_3f
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 1585
    .line 1586
    const-string v2, "Chip does not support multi-line text"

    .line 1587
    .line 1588
    invoke-direct {v0, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 1589
    .line 1590
    .line 1591
    throw v0

    .line 1592
    :cond_40
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 1593
    .line 1594
    invoke-direct {v0, v6}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 1595
    .line 1596
    .line 1597
    throw v0

    .line 1598
    :cond_41
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 1599
    .line 1600
    invoke-direct {v0, v6}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 1601
    .line 1602
    .line 1603
    throw v0

    .line 1604
    :cond_42
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 1605
    .line 1606
    const-string v2, "Please set start drawable using R.attr#chipIcon."

    .line 1607
    .line 1608
    invoke-direct {v0, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 1609
    .line 1610
    .line 1611
    throw v0

    .line 1612
    :cond_43
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 1613
    .line 1614
    const-string v2, "Please set left drawable using R.attr#chipIcon."

    .line 1615
    .line 1616
    invoke-direct {v0, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 1617
    .line 1618
    .line 1619
    throw v0
.end method


# virtual methods
.method public final A(I)V
    .locals 11

    .line 1
    iput p1, p0, Lcom/google/android/material/chip/Chip;->C:I

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->о:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    if-eqz p1, :cond_4

    .line 15
    .line 16
    iput-object v2, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 17
    .line 18
    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setMinWidth(I)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget v1, p1, Lׅ/jl;->h:F

    .line 26
    .line 27
    :cond_0
    float-to-int p1, v1

    .line 28
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setMinHeight(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->х()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->х()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 40
    .line 41
    iget v0, v0, Lׅ/jl;->h:F

    .line 42
    .line 43
    float-to-int v0, v0

    .line 44
    sub-int v0, p1, v0

    .line 45
    .line 46
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iget-object v4, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 51
    .line 52
    invoke-virtual {v4}, Lׅ/jl;->getIntrinsicWidth()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    sub-int v4, p1, v4

    .line 57
    .line 58
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-gtz v4, :cond_6

    .line 63
    .line 64
    if-gtz v0, :cond_6

    .line 65
    .line 66
    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 67
    .line 68
    if-eqz p1, :cond_5

    .line 69
    .line 70
    if-eqz p1, :cond_4

    .line 71
    .line 72
    iput-object v2, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 73
    .line 74
    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setMinWidth(I)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 78
    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    iget v1, p1, Lׅ/jl;->h:F

    .line 82
    .line 83
    :cond_3
    float-to-int p1, v1

    .line 84
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setMinHeight(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->х()V

    .line 88
    .line 89
    .line 90
    :cond_4
    return-void

    .line 91
    :cond_5
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->х()V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_6
    if-lez v4, :cond_7

    .line 96
    .line 97
    div-int/lit8 v4, v4, 0x2

    .line 98
    .line 99
    move v7, v4

    .line 100
    goto :goto_0

    .line 101
    :cond_7
    const/4 v7, 0x0

    .line 102
    :goto_0
    if-lez v0, :cond_8

    .line 103
    .line 104
    div-int/lit8 v3, v0, 0x2

    .line 105
    .line 106
    move v8, v3

    .line 107
    goto :goto_1

    .line 108
    :cond_8
    const/4 v8, 0x0

    .line 109
    :goto_1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 110
    .line 111
    if-eqz v0, :cond_9

    .line 112
    .line 113
    new-instance v0, Landroid/graphics/Rect;

    .line 114
    .line 115
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 119
    .line 120
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/InsetDrawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 121
    .line 122
    .line 123
    iget v1, v0, Landroid/graphics/Rect;->top:I

    .line 124
    .line 125
    if-ne v1, v8, :cond_9

    .line 126
    .line 127
    iget v1, v0, Landroid/graphics/Rect;->bottom:I

    .line 128
    .line 129
    if-ne v1, v8, :cond_9

    .line 130
    .line 131
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 132
    .line 133
    if-ne v1, v7, :cond_9

    .line 134
    .line 135
    iget v0, v0, Landroid/graphics/Rect;->right:I

    .line 136
    .line 137
    if-ne v0, v7, :cond_9

    .line 138
    .line 139
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->х()V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_9
    invoke-virtual {p0}, Landroid/widget/TextView;->getMinHeight()I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eq v0, p1, :cond_a

    .line 148
    .line 149
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setMinHeight(I)V

    .line 150
    .line 151
    .line 152
    :cond_a
    invoke-virtual {p0}, Landroid/widget/TextView;->getMinWidth()I

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eq v0, p1, :cond_b

    .line 157
    .line 158
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setMinWidth(I)V

    .line 159
    .line 160
    .line 161
    :cond_b
    new-instance v5, Landroid/graphics/drawable/InsetDrawable;

    .line 162
    .line 163
    iget-object v6, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 164
    .line 165
    move v9, v7

    .line 166
    move v10, v8

    .line 167
    invoke-direct/range {v5 .. v10}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    .line 168
    .line 169
    .line 170
    iput-object v5, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->х()V

    .line 173
    .line 174
    .line 175
    return-void
.end method

.method public final X()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, v0, Landroid/text/TextPaint;->drawableState:[I

    .line 14
    .line 15
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, v1, Lׅ/jl;->b0:Lׅ/p02;

    .line 20
    .line 21
    iget-object v1, v1, Lׅ/p02;->Х:Lׅ/j02;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v1, 0x0

    .line 25
    :goto_0
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p0, Lcom/google/android/material/chip/Chip;->с:Lׅ/fl;

    .line 32
    .line 33
    invoke-virtual {v1, v2, v0, v3}, Lׅ/j02;->х(Landroid/content/Context;Landroid/text/TextPaint;Lׅ/k02;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public final dispatchHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->dispatchHoverEvent(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final drawableStateChanged()V
    .locals 4

    .line 1
    invoke-super {p0}, Lׅ/g6;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 6
    .line 7
    if-eqz v1, :cond_9

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    invoke-static {v1}, Lׅ/jl;->o(Landroid/graphics/drawable/Drawable;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_9

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-boolean v2, p0, Lcom/google/android/material/chip/Chip;->O:Z

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    :cond_0
    iget-boolean v2, p0, Lcom/google/android/material/chip/Chip;->О:Z

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    :cond_1
    iget-boolean v2, p0, Lcom/google/android/material/chip/Chip;->p:Z

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    :cond_2
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_3

    .line 44
    .line 45
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    :cond_3
    new-array v1, v1, [I

    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_4

    .line 54
    .line 55
    const v2, 0x101009e

    .line 56
    .line 57
    .line 58
    aput v2, v1, v0

    .line 59
    .line 60
    const/4 v2, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_4
    const/4 v2, 0x0

    .line 63
    :goto_0
    iget-boolean v3, p0, Lcom/google/android/material/chip/Chip;->O:Z

    .line 64
    .line 65
    if-eqz v3, :cond_5

    .line 66
    .line 67
    const v3, 0x101009c

    .line 68
    .line 69
    .line 70
    aput v3, v1, v2

    .line 71
    .line 72
    add-int/lit8 v2, v2, 0x1

    .line 73
    .line 74
    :cond_5
    iget-boolean v3, p0, Lcom/google/android/material/chip/Chip;->О:Z

    .line 75
    .line 76
    if-eqz v3, :cond_6

    .line 77
    .line 78
    const v3, 0x1010367

    .line 79
    .line 80
    .line 81
    aput v3, v1, v2

    .line 82
    .line 83
    add-int/lit8 v2, v2, 0x1

    .line 84
    .line 85
    :cond_6
    iget-boolean v3, p0, Lcom/google/android/material/chip/Chip;->p:Z

    .line 86
    .line 87
    if-eqz v3, :cond_7

    .line 88
    .line 89
    const v3, 0x10100a7

    .line 90
    .line 91
    .line 92
    aput v3, v1, v2

    .line 93
    .line 94
    add-int/lit8 v2, v2, 0x1

    .line 95
    .line 96
    :cond_7
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_8

    .line 101
    .line 102
    const v3, 0x10100a1

    .line 103
    .line 104
    .line 105
    aput v3, v1, v2

    .line 106
    .line 107
    :cond_8
    iget-object v2, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 108
    .line 109
    iget-object v3, v2, Lׅ/jl;->p0:[I

    .line 110
    .line 111
    invoke-static {v3, v1}, Ljava/util/Arrays;->equals([I[I)Z

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-nez v3, :cond_9

    .line 116
    .line 117
    iput-object v1, v2, Lׅ/jl;->p0:[I

    .line 118
    .line 119
    invoke-virtual {v2}, Lׅ/jl;->f()Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-eqz v3, :cond_9

    .line 124
    .line 125
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v2, v0, v1}, Lׅ/jl;->С([I[I)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    :cond_9
    if-eqz v0, :cond_a

    .line 134
    .line 135
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 136
    .line 137
    .line 138
    :cond_a
    return-void
.end method

.method public final getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, v0, Lׅ/jl;->E:Z

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v1, v0, Lcom/google/android/material/chip/ChipGroup;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, Lcom/google/android/material/chip/ChipGroup;

    .line 18
    .line 19
    iget-boolean v0, v0, Lcom/google/android/material/chip/ChipGroup;->Р:Z

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const-string v0, "android.widget.RadioButton"

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    const-string v0, "android.widget.CompoundButton"

    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    const-string v0, "android.widget.Button"

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_2
    const-string v0, "android.view.View"

    .line 39
    .line 40
    return-object v0
.end method

.method public final getEllipsize()Landroid/text/TextUtils$TruncateAt;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/jl;->s0:Landroid/text/TextUtils$TruncateAt;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/CheckBox;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 5
    .line 6
    invoke-static {p0, v0}, Lׅ/yu0;->E(Landroid/view/View;Lׅ/nq0;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onCreateDrawableState(I)[I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->onCreateDrawableState(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/google/android/material/chip/Chip;->b:[I

    .line 14
    .line 15
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-boolean v0, v0, Lׅ/jl;->E:Z

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    sget-object v0, Lcom/google/android/material/chip/Chip;->d:[I

    .line 27
    .line 28
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 29
    .line 30
    .line 31
    :cond_1
    return-object p1
.end method

.method public final onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/widget/CheckBox;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/16 v1, 0xa

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->О:Z

    .line 14
    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Lcom/google/android/material/chip/Chip;->О:Z

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->c:Landroid/graphics/RectF;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/graphics/RectF;->setEmpty()V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget-object v1, v1, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    instance-of v2, v1, Lׅ/mb2;

    .line 38
    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    check-cast v1, Lׅ/mb2;

    .line 42
    .line 43
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v0, v1, v2}, Landroid/graphics/RectF;->contains(FF)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iget-boolean v1, p0, Lcom/google/android/material/chip/Chip;->О:Z

    .line 56
    .line 57
    if-eq v1, v0, :cond_3

    .line 58
    .line 59
    iput-boolean v0, p0, Lcom/google/android/material/chip/Chip;->О:Z

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 62
    .line 63
    .line 64
    :cond_3
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->onHoverEvent(Landroid/view/MotionEvent;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    return p1
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 10

    .line 1
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->getAccessibilityClassName()Ljava/lang/CharSequence;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-boolean v1, v1, Lׅ/jl;->E:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    instance-of v1, v1, Lcom/google/android/material/chip/ChipGroup;

    .line 38
    .line 39
    if-eqz v1, :cond_6

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Lcom/google/android/material/chip/ChipGroup;

    .line 46
    .line 47
    iget-boolean v2, v1, Lcom/google/android/material/chip/ChipGroup;->x:Z

    .line 48
    .line 49
    const/4 v3, -0x1

    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    :goto_1
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-ge v0, v4, :cond_3

    .line 58
    .line 59
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    instance-of v4, v4, Lcom/google/android/material/chip/Chip;

    .line 64
    .line 65
    if-eqz v4, :cond_2

    .line 66
    .line 67
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Lcom/google/android/material/chip/Chip;

    .line 72
    .line 73
    if-ne v4, p0, :cond_1

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 77
    .line 78
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    const/4 v2, -0x1

    .line 82
    :goto_2
    move v6, v2

    .line 83
    goto :goto_3

    .line 84
    :cond_4
    const/4 v6, -0x1

    .line 85
    :goto_3
    const v0, 0x7f0d066d

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    instance-of v1, v0, Ljava/lang/Integer;

    .line 93
    .line 94
    if-nez v1, :cond_5

    .line 95
    .line 96
    const/4 v4, -0x1

    .line 97
    goto :goto_4

    .line 98
    :cond_5
    check-cast v0, Ljava/lang/Integer;

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    move v4, v3

    .line 105
    :goto_4
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    const/4 v8, 0x0

    .line 110
    const/4 v5, 0x1

    .line 111
    const/4 v7, 0x1

    .line 112
    invoke-static/range {v4 .. v9}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;->obtain(IIIIZZ)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionItemInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;)V

    .line 117
    .line 118
    .line 119
    :cond_6
    return-void
.end method

.method public final onResolvePointerIcon(Landroid/view/MotionEvent;I)Landroid/view/PointerIcon;
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/google/android/material/chip/Chip;->c:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/graphics/RectF;->setEmpty()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    instance-of v1, v0, Lׅ/mb2;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    check-cast v0, Lׅ/mb2;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-virtual {p2, v0, p1}, Landroid/graphics/RectF;->contains(FF)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/16 p2, 0x3ea

    .line 45
    .line 46
    invoke-static {p1, p2}, Landroid/view/PointerIcon;->getSystemIcon(Landroid/content/Context;I)Landroid/view/PointerIcon;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :cond_1
    const/4 p1, 0x0

    .line 52
    return-object p1
.end method

.method public final onRtlPropertiesChanged(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->onRtlPropertiesChanged(I)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/google/android/material/chip/Chip;->o:I

    .line 5
    .line 6
    if-eq v0, p1, :cond_0

    .line 7
    .line 8
    iput p1, p0, Lcom/google/android/material/chip/Chip;->o:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Х()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->c:Landroid/graphics/RectF;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/graphics/RectF;->setEmpty()V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    iget-object v2, v2, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    instance-of v3, v2, Lׅ/mb2;

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    check-cast v2, Lׅ/mb2;

    .line 23
    .line 24
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-virtual {v1, v2, v3}, Landroid/graphics/RectF;->contains(FF)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/4 v2, 0x1

    .line 37
    const/4 v3, 0x0

    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    if-eq v0, v2, :cond_3

    .line 41
    .line 42
    const/4 v4, 0x2

    .line 43
    if-eq v0, v4, :cond_1

    .line 44
    .line 45
    const/4 v1, 0x3

    .line 46
    if-eq v0, v1, :cond_4

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->p:Z

    .line 50
    .line 51
    if-eqz v0, :cond_6

    .line 52
    .line 53
    if-nez v1, :cond_2

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    iput-boolean v3, p0, Lcom/google/android/material/chip/Chip;->p:Z

    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 63
    goto :goto_3

    .line 64
    :cond_3
    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->p:Z

    .line 65
    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0, v3}, Landroid/view/View;->playSoundEffect(I)V

    .line 69
    .line 70
    .line 71
    const/4 v0, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    const/4 v0, 0x0

    .line 74
    :goto_1
    iget-boolean v1, p0, Lcom/google/android/material/chip/Chip;->p:Z

    .line 75
    .line 76
    if-eqz v1, :cond_7

    .line 77
    .line 78
    iput-boolean v3, p0, Lcom/google/android/material/chip/Chip;->p:Z

    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 81
    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_5
    if-eqz v1, :cond_6

    .line 85
    .line 86
    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->p:Z

    .line 87
    .line 88
    if-eq v0, v2, :cond_2

    .line 89
    .line 90
    iput-boolean v2, p0, Lcom/google/android/material/chip/Chip;->p:Z

    .line 91
    .line 92
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_6
    :goto_2
    const/4 v0, 0x0

    .line 97
    :cond_7
    :goto_3
    if-nez v0, :cond_9

    .line 98
    .line 99
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_8

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_8
    return v3

    .line 107
    :cond_9
    :goto_4
    return v2
.end method

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 6
    .line 7
    :cond_0
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Р:Landroid/graphics/drawable/RippleDrawable;

    .line 10
    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const-string p1, "Chip"

    .line 14
    .line 15
    const-string v0, "Do not set the background; Chip manages its own background drawable."

    .line 16
    .line 17
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final setBackgroundColor(I)V
    .locals 1

    .line 1
    const-string p1, "Chip"

    .line 2
    .line 3
    const-string v0, "Do not set the background color; Chip manages its own background drawable."

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 6
    .line 7
    :cond_0
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Р:Landroid/graphics/drawable/RippleDrawable;

    .line 10
    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const-string p1, "Chip"

    .line 14
    .line 15
    const-string v0, "Do not set the background drawable; Chip manages its own background drawable."

    .line 16
    .line 17
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-super {p0, p1}, Lׅ/g6;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final setBackgroundResource(I)V
    .locals 1

    .line 1
    const-string p1, "Chip"

    .line 2
    .line 3
    const-string v0, "Do not set the background resource; Chip manages its own background drawable."

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setBackgroundTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    const-string p1, "Chip"

    .line 2
    .line 3
    const-string v0, "Do not set the background tint list; Chip manages its own background drawable."

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    .line 1
    const-string p1, "Chip"

    .line 2
    .line 3
    const-string v0, "Do not set the background tint mode; Chip manages its own background drawable."

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setChecked(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/google/android/material/chip/Chip;->р:Z

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-boolean v0, v0, Lׅ/jl;->E:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setChecked(Z)V

    .line 17
    .line 18
    .line 19
    if-eq v0, p1, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->P:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-interface {v0, p0, p1}, Landroid/widget/CompoundButton$OnCheckedChangeListener;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/g6;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 10
    .line 11
    const-string p2, "Please set end drawable using R.attr#closeIcon."

    .line 12
    .line 13
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1

    .line 17
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 18
    .line 19
    const-string p2, "Please set start drawable using R.attr#chipIcon."

    .line 20
    .line 21
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method

.method public final setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/g6;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 10
    .line 11
    const-string p2, "Please set end drawable using R.attr#closeIcon."

    .line 12
    .line 13
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1

    .line 17
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 18
    .line 19
    const-string p2, "Please set start drawable using R.attr#chipIcon."

    .line 20
    .line 21
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method

.method public final setCompoundDrawablesRelativeWithIntrinsicBounds(IIII)V
    .locals 0

    if-nez p1, :cond_1

    if-nez p3, :cond_0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/CheckBox;->setCompoundDrawablesRelativeWithIntrinsicBounds(IIII)V

    return-void

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set end drawable using R.attr#closeIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set start drawable using R.attr#chipIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    if-nez p1, :cond_1

    if-nez p3, :cond_0

    .line 4
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/CheckBox;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    return-void

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set end drawable using R.attr#closeIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set start drawable using R.attr#chipIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final setCompoundDrawablesWithIntrinsicBounds(IIII)V
    .locals 0

    if-nez p1, :cond_1

    if-nez p3, :cond_0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/CheckBox;->setCompoundDrawablesWithIntrinsicBounds(IIII)V

    return-void

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set end drawable using R.attr#closeIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set start drawable using R.attr#chipIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    if-nez p1, :cond_1

    if-nez p3, :cond_0

    .line 4
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/CheckBox;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    return-void

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set right drawable using R.attr#closeIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set left drawable using R.attr#chipIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final setElevation(F)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setElevation(F)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lׅ/nq0;->у(F)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final setEllipsize(Landroid/text/TextUtils$TruncateAt;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->MARQUEE:Landroid/text/TextUtils$TruncateAt;

    .line 7
    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iput-object p1, v0, Lׅ/jl;->s0:Landroid/text/TextUtils$TruncateAt;

    .line 18
    .line 19
    :cond_1
    :goto_0
    return-void

    .line 20
    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 21
    .line 22
    const-string v0, "Text within a chip are not allowed to scroll."

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1
.end method

.method public final setGravity(I)V
    .locals 1

    .line 1
    const v0, 0x800013

    .line 2
    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    const-string p1, "Chip"

    .line 7
    .line 8
    const-string v0, "Chip text must be vertically center and start aligned"

    .line 9
    .line 10
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setGravity(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final setLayoutDirection(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setLayoutDirection(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setLines(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-gt p1, v0, :cond_0

    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setLines(I)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 9
    .line 10
    const-string v0, "Chip does not support multi-line text"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public final setMaxLines(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-gt p1, v0, :cond_0

    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setMaxLines(I)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 9
    .line 10
    const-string v0, "Chip does not support multi-line text"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public final setMaxWidth(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setMaxWidth(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iput p1, v0, Lׅ/jl;->u0:I

    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setMinLines(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-gt p1, v0, :cond_0

    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setMinLines(I)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 9
    .line 10
    const-string v0, "Chip does not support multi-line text"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public final setSingleLine(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setSingleLine(Z)V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 8
    .line 9
    const-string v0, "Chip does not support multi-line text"

    .line 10
    .line 11
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw p1
.end method

.method public final setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    if-nez p1, :cond_1

    .line 7
    .line 8
    const-string p1, ""

    .line 9
    .line 10
    :cond_1
    iget-boolean v0, v0, Lׅ/jl;->t0:Z

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_2
    move-object v0, p1

    .line 17
    :goto_0
    invoke-super {p0, v0, p2}, Landroid/widget/CheckBox;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    .line 18
    .line 19
    .line 20
    iget-object p2, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 21
    .line 22
    if-eqz p2, :cond_3

    .line 23
    .line 24
    iget-object v0, p2, Lׅ/jl;->m:Ljava/lang/CharSequence;

    .line 25
    .line 26
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    iput-object p1, p2, Lׅ/jl;->m:Ljava/lang/CharSequence;

    .line 33
    .line 34
    iget-object p1, p2, Lׅ/jl;->b0:Lׅ/p02;

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p1, Lׅ/p02;->A:Z

    .line 38
    .line 39
    invoke-virtual {p2}, Lׅ/nq0;->invalidateSelf()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Lׅ/jl;->C()V

    .line 43
    .line 44
    .line 45
    :cond_3
    :goto_1
    return-void
.end method

.method public final setTextAppearance(I)V
    .locals 3

    .line 5
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setTextAppearance(I)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    if-eqz v0, :cond_0

    .line 7
    new-instance v1, Lׅ/j02;

    iget-object v2, v0, Lׅ/jl;->U:Landroid/content/Context;

    invoke-direct {v1, v2, p1}, Lׅ/j02;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v0, v1}, Lׅ/jl;->b(Lׅ/j02;)V

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->X()V

    return-void
.end method

.method public final setTextAppearance(Landroid/content/Context;I)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/CheckBox;->setTextAppearance(Landroid/content/Context;I)V

    .line 2
    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    if-eqz p1, :cond_0

    .line 3
    new-instance v0, Lׅ/j02;

    iget-object v1, p1, Lׅ/jl;->U:Landroid/content/Context;

    invoke-direct {v0, v1, p2}, Lׅ/j02;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p1, v0}, Lׅ/jl;->b(Lׅ/j02;)V

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->X()V

    return-void
.end method

.method public final В(Lׅ/lu1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/nq0;->В(Lׅ/lu1;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Х()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget v1, v0, Lׅ/jl;->T:F

    .line 17
    .line 18
    iget v2, v0, Lׅ/jl;->Q:F

    .line 19
    .line 20
    add-float/2addr v1, v2

    .line 21
    invoke-virtual {v0}, Lׅ/jl;->О()F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    add-float/2addr v2, v1

    .line 26
    float-to-int v1, v2

    .line 27
    iget v2, v0, Lׅ/jl;->J:F

    .line 28
    .line 29
    iget v3, v0, Lׅ/jl;->N:F

    .line 30
    .line 31
    add-float/2addr v2, v3

    .line 32
    invoke-virtual {v0}, Lׅ/jl;->p()F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    add-float/2addr v0, v2

    .line 37
    float-to-int v0, v0

    .line 38
    iget-object v2, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    new-instance v2, Landroid/graphics/Rect;

    .line 43
    .line 44
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v3, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 48
    .line 49
    invoke-virtual {v3, v2}, Landroid/graphics/drawable/InsetDrawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 50
    .line 51
    .line 52
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 53
    .line 54
    add-int/2addr v0, v3

    .line 55
    iget v2, v2, Landroid/graphics/Rect;->right:I

    .line 56
    .line 57
    add-int/2addr v1, v2

    .line 58
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    sget-object v4, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 67
    .line 68
    invoke-virtual {p0, v0, v2, v1, v3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 69
    .line 70
    .line 71
    :cond_2
    :goto_0
    return-void
.end method

.method public final х()V
    .locals 5

    .line 1
    sget-object v0, Lׅ/mk1;->В:[I

    .line 2
    .line 3
    new-instance v0, Landroid/graphics/drawable/RippleDrawable;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/jl;->l:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    invoke-static {v2}, Lׅ/mk1;->В(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v3, p0, Lcom/google/android/material/chip/Chip;->H:Landroid/graphics/drawable/InsetDrawable;

    .line 14
    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    move-object v3, v1

    .line 18
    :cond_0
    const/4 v4, 0x0

    .line 19
    invoke-direct {v0, v2, v3, v4}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/google/android/material/chip/Chip;->Р:Landroid/graphics/drawable/RippleDrawable;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Р:Landroid/graphics/drawable/RippleDrawable;

    .line 28
    .line 29
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/google/android/material/chip/Chip;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Х()V

    .line 35
    .line 36
    .line 37
    return-void
.end method
