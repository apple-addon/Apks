.class public Lcom/google/android/material/appbar/MaterialToolbar;
.super Landroid/view/ViewGroup;
.source "_"


# instance fields
.field public A:Lׅ/g8;

.field public B:Lׅ/i2;

.field public final C:I

.field public final D:Z

.field public final E:Z

.field public final H:Landroid/graphics/drawable/Drawable;

.field public K:Lׅ/f7;

.field public O:I

.field public P:Lׅ/d7;

.field public final a:I

.field public b:Lׅ/hl1;

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public g:Ljava/lang/CharSequence;

.field public h:Ljava/lang/CharSequence;

.field public final i:Landroid/content/res/ColorStateList;

.field public final j:Landroid/content/res/ColorStateList;

.field public k:Z

.field public l:Z

.field public final m:Ljava/util/ArrayList;

.field public final n:Ljava/util/ArrayList;

.field public final o:I

.field public p:Landroid/content/Context;

.field public final q:[I

.field public final r:Lׅ/ft0;

.field public s:Ljava/util/ArrayList;

.field public final t:Lׅ/w12;

.field public u:Lׅ/a22;

.field public v:Lׅ/y12;

.field public final w:Lׅ/q0;

.field public x:Lׅ/g8;

.field public y:Lׅ/d7;

.field public final z:Ljava/lang/Integer;

.field public О:I

.field public final Р:Ljava/lang/CharSequence;

.field public final С:I

.field public о:I

.field public р:Landroid/view/View;

.field public final с:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 13

    .line 1
    const v0, 0x7f0e0aaf

    .line 2
    .line 3
    .line 4
    const v4, 0x7f01003b

    .line 5
    .line 6
    .line 7
    invoke-static {p1, p2, v4, v0}, Lׅ/u31;->v(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v6

    .line 11
    const v10, 0x7f01003b

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v6, p2, v10}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 15
    .line 16
    .line 17
    const p1, 0x800013

    .line 18
    .line 19
    .line 20
    iput p1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->f:I

    .line 21
    .line 22
    new-instance v0, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->m:Ljava/util/ArrayList;

    .line 28
    .line 29
    new-instance v0, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->n:Ljava/util/ArrayList;

    .line 35
    .line 36
    const/4 v0, 0x2

    .line 37
    new-array v1, v0, [I

    .line 38
    .line 39
    iput-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->q:[I

    .line 40
    .line 41
    new-instance v1, Lׅ/ft0;

    .line 42
    .line 43
    new-instance v2, Lׅ/zp1;

    .line 44
    .line 45
    const/16 v3, 0x11

    .line 46
    .line 47
    invoke-direct {v2, v3, p0}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v1, v2}, Lׅ/ft0;-><init>(Ljava/lang/Runnable;)V

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->r:Lׅ/ft0;

    .line 54
    .line 55
    new-instance v1, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->s:Ljava/util/ArrayList;

    .line 61
    .line 62
    new-instance v1, Lׅ/w12;

    .line 63
    .line 64
    invoke-direct {v1, p0}, Lׅ/w12;-><init>(Lcom/google/android/material/appbar/MaterialToolbar;)V

    .line 65
    .line 66
    .line 67
    iput-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->t:Lׅ/w12;

    .line 68
    .line 69
    new-instance v1, Lׅ/q0;

    .line 70
    .line 71
    const/16 v2, 0x18

    .line 72
    .line 73
    invoke-direct {v1, v2, p0}, Lׅ/q0;-><init>(ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iput-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->w:Lׅ/q0;

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    sget-object v7, Lׅ/xa1;->O:[I

    .line 83
    .line 84
    invoke-static {v1, p2, v7, v10}, Lׅ/ft0;->n(Landroid/content/Context;Landroid/util/AttributeSet;[II)Lׅ/ft0;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    iget-object v5, v1, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 89
    .line 90
    move-object v9, v5

    .line 91
    check-cast v9, Landroid/content/res/TypedArray;

    .line 92
    .line 93
    move-object v5, p0

    .line 94
    move-object v8, p2

    .line 95
    invoke-static/range {v5 .. v10}, Lׅ/t72;->p(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;I)V

    .line 96
    .line 97
    .line 98
    move-object p2, v5

    .line 99
    iget-object v5, v1, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v5, Landroid/content/res/TypedArray;

    .line 102
    .line 103
    const/16 v6, 0xc

    .line 104
    .line 105
    const/4 v7, 0x0

    .line 106
    invoke-virtual {v5, v6, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    iput v6, p2, Lcom/google/android/material/appbar/MaterialToolbar;->O:I

    .line 111
    .line 112
    const/16 v6, 0xd

    .line 113
    .line 114
    invoke-virtual {v5, v6, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    iput v6, p2, Lcom/google/android/material/appbar/MaterialToolbar;->о:I

    .line 119
    .line 120
    invoke-virtual {v5, v7, p1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->f:I

    .line 125
    .line 126
    const/16 p1, 0x1b

    .line 127
    .line 128
    const/16 v6, 0x30

    .line 129
    .line 130
    invoke-virtual {v5, p1, v6}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->o:I

    .line 135
    .line 136
    const/16 p1, 0x1a

    .line 137
    .line 138
    invoke-virtual {v5, p1, v7}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    const/16 v6, 0xe

    .line 143
    .line 144
    invoke-virtual {v5, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 145
    .line 146
    .line 147
    move-result v9

    .line 148
    if-eqz v9, :cond_0

    .line 149
    .line 150
    invoke-virtual {v5, v6, p1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    :cond_0
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->a:I

    .line 155
    .line 156
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->с:I

    .line 157
    .line 158
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->c:I

    .line 159
    .line 160
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->С:I

    .line 161
    .line 162
    const/16 p1, 0xf

    .line 163
    .line 164
    const/4 v9, -0x1

    .line 165
    invoke-virtual {v5, p1, v9}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    if-ltz p1, :cond_1

    .line 170
    .line 171
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->С:I

    .line 172
    .line 173
    :cond_1
    const/16 p1, 0x10

    .line 174
    .line 175
    invoke-virtual {v5, p1, v9}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    if-ltz p1, :cond_2

    .line 180
    .line 181
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->c:I

    .line 182
    .line 183
    :cond_2
    invoke-virtual {v5, v3, v9}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-ltz p1, :cond_3

    .line 188
    .line 189
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->с:I

    .line 190
    .line 191
    :cond_3
    const/16 p1, 0x12

    .line 192
    .line 193
    invoke-virtual {v5, p1, v9}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    if-ltz p1, :cond_4

    .line 198
    .line 199
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->a:I

    .line 200
    .line 201
    :cond_4
    const/16 p1, 0x13

    .line 202
    .line 203
    invoke-virtual {v5, p1, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->C:I

    .line 208
    .line 209
    const/4 p1, 0x7

    .line 210
    const/high16 v3, -0x80000000

    .line 211
    .line 212
    invoke-virtual {v5, p1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    const/16 v6, 0x8

    .line 217
    .line 218
    invoke-virtual {v5, v6, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 219
    .line 220
    .line 221
    move-result v6

    .line 222
    const/16 v10, 0x9

    .line 223
    .line 224
    invoke-virtual {v5, v10, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 225
    .line 226
    .line 227
    move-result v10

    .line 228
    const/16 v11, 0xa

    .line 229
    .line 230
    invoke-virtual {v5, v11, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 231
    .line 232
    .line 233
    move-result v11

    .line 234
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->А()V

    .line 235
    .line 236
    .line 237
    iget-object v12, p2, Lcom/google/android/material/appbar/MaterialToolbar;->b:Lׅ/hl1;

    .line 238
    .line 239
    iput-boolean v7, v12, Lׅ/hl1;->x:Z

    .line 240
    .line 241
    if-eq v10, v3, :cond_5

    .line 242
    .line 243
    iput v10, v12, Lׅ/hl1;->х:I

    .line 244
    .line 245
    iput v10, v12, Lׅ/hl1;->В:I

    .line 246
    .line 247
    :cond_5
    if-eq v11, v3, :cond_6

    .line 248
    .line 249
    iput v11, v12, Lׅ/hl1;->Х:I

    .line 250
    .line 251
    iput v11, v12, Lׅ/hl1;->B:I

    .line 252
    .line 253
    :cond_6
    if-ne p1, v3, :cond_7

    .line 254
    .line 255
    if-eq v6, v3, :cond_8

    .line 256
    .line 257
    :cond_7
    invoke-virtual {v12, p1, v6}, Lׅ/hl1;->В(II)V

    .line 258
    .line 259
    .line 260
    :cond_8
    const/4 p1, 0x3

    .line 261
    invoke-virtual {v5, p1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 262
    .line 263
    .line 264
    move-result p1

    .line 265
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->d:I

    .line 266
    .line 267
    const/4 p1, 0x4

    .line 268
    invoke-virtual {v5, p1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 269
    .line 270
    .line 271
    move-result p1

    .line 272
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->e:I

    .line 273
    .line 274
    const/16 p1, 0x14

    .line 275
    .line 276
    invoke-virtual {v1, p1}, Lׅ/ft0;->с(I)Landroid/graphics/drawable/Drawable;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    iput-object p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->H:Landroid/graphics/drawable/Drawable;

    .line 281
    .line 282
    const/16 p1, 0x15

    .line 283
    .line 284
    invoke-virtual {v5, p1}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    iput-object p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->Р:Ljava/lang/CharSequence;

    .line 289
    .line 290
    invoke-virtual {v5, v0}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    if-nez v3, :cond_9

    .line 299
    .line 300
    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/MaterialToolbar;->с(Ljava/lang/CharSequence;)V

    .line 301
    .line 302
    .line 303
    :cond_9
    const/4 p1, 0x5

    .line 304
    invoke-virtual {v5, p1}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 309
    .line 310
    .line 311
    move-result v3

    .line 312
    if-nez v3, :cond_a

    .line 313
    .line 314
    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/MaterialToolbar;->c(Ljava/lang/CharSequence;)V

    .line 315
    .line 316
    .line 317
    :cond_a
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 318
    .line 319
    .line 320
    move-result-object p1

    .line 321
    iput-object p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->p:Landroid/content/Context;

    .line 322
    .line 323
    const/16 p1, 0xb

    .line 324
    .line 325
    invoke-virtual {v5, p1, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 326
    .line 327
    .line 328
    move-result p1

    .line 329
    iget v3, p2, Lcom/google/android/material/appbar/MaterialToolbar;->О:I

    .line 330
    .line 331
    if-eq v3, p1, :cond_c

    .line 332
    .line 333
    iput p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->О:I

    .line 334
    .line 335
    if-nez p1, :cond_b

    .line 336
    .line 337
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    iput-object p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->p:Landroid/content/Context;

    .line 342
    .line 343
    goto :goto_0

    .line 344
    :cond_b
    new-instance v3, Landroid/view/ContextThemeWrapper;

    .line 345
    .line 346
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 347
    .line 348
    .line 349
    move-result-object v6

    .line 350
    invoke-direct {v3, v6, p1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 351
    .line 352
    .line 353
    iput-object v3, p2, Lcom/google/android/material/appbar/MaterialToolbar;->p:Landroid/content/Context;

    .line 354
    .line 355
    :cond_c
    :goto_0
    const/16 p1, 0x1d

    .line 356
    .line 357
    invoke-virtual {v1, p1}, Lׅ/ft0;->с(I)Landroid/graphics/drawable/Drawable;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    if-eqz p1, :cond_d

    .line 362
    .line 363
    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/MaterialToolbar;->С(Landroid/graphics/drawable/Drawable;)V

    .line 364
    .line 365
    .line 366
    :cond_d
    const/16 p1, 0x16

    .line 367
    .line 368
    invoke-virtual {v5, p1}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 369
    .line 370
    .line 371
    move-result-object p1

    .line 372
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 373
    .line 374
    .line 375
    move-result v3

    .line 376
    if-nez v3, :cond_e

    .line 377
    .line 378
    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/MaterialToolbar;->C(Ljava/lang/CharSequence;)V

    .line 379
    .line 380
    .line 381
    :cond_e
    const/4 p1, 0x6

    .line 382
    invoke-virtual {v1, p1}, Lׅ/ft0;->с(I)Landroid/graphics/drawable/Drawable;

    .line 383
    .line 384
    .line 385
    move-result-object p1

    .line 386
    if-eqz p1, :cond_f

    .line 387
    .line 388
    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/MaterialToolbar;->o(Landroid/graphics/drawable/Drawable;)V

    .line 389
    .line 390
    .line 391
    :cond_f
    const/16 p1, 0x17

    .line 392
    .line 393
    invoke-virtual {v5, p1}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 394
    .line 395
    .line 396
    move-result-object p1

    .line 397
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 398
    .line 399
    .line 400
    move-result v3

    .line 401
    const/4 v10, 0x0

    .line 402
    if-nez v3, :cond_11

    .line 403
    .line 404
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 405
    .line 406
    .line 407
    move-result v3

    .line 408
    if-nez v3, :cond_10

    .line 409
    .line 410
    iget-object v3, p2, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 411
    .line 412
    if-nez v3, :cond_10

    .line 413
    .line 414
    new-instance v3, Lׅ/f7;

    .line 415
    .line 416
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 417
    .line 418
    .line 419
    move-result-object v6

    .line 420
    invoke-direct {v3, v6, v10, v7}, Lׅ/f7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 421
    .line 422
    .line 423
    iput-object v3, p2, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 424
    .line 425
    :cond_10
    iget-object v3, p2, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 426
    .line 427
    if-eqz v3, :cond_11

    .line 428
    .line 429
    invoke-virtual {v3, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 430
    .line 431
    .line 432
    :cond_11
    invoke-virtual {v5, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 433
    .line 434
    .line 435
    move-result p1

    .line 436
    if-eqz p1, :cond_12

    .line 437
    .line 438
    invoke-virtual {v1, v2}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 439
    .line 440
    .line 441
    move-result-object p1

    .line 442
    iput-object p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->i:Landroid/content/res/ColorStateList;

    .line 443
    .line 444
    iget-object v2, p2, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 445
    .line 446
    if-eqz v2, :cond_12

    .line 447
    .line 448
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 449
    .line 450
    .line 451
    :cond_12
    const/16 p1, 0x19

    .line 452
    .line 453
    invoke-virtual {v5, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 454
    .line 455
    .line 456
    move-result v2

    .line 457
    if-eqz v2, :cond_13

    .line 458
    .line 459
    invoke-virtual {v1, p1}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 460
    .line 461
    .line 462
    move-result-object p1

    .line 463
    iput-object p1, p2, Lcom/google/android/material/appbar/MaterialToolbar;->j:Landroid/content/res/ColorStateList;

    .line 464
    .line 465
    iget-object v2, p2, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 466
    .line 467
    if-eqz v2, :cond_13

    .line 468
    .line 469
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 470
    .line 471
    .line 472
    :cond_13
    const/16 p1, 0x1c

    .line 473
    .line 474
    invoke-virtual {v5, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 475
    .line 476
    .line 477
    move-result v2

    .line 478
    if-eqz v2, :cond_14

    .line 479
    .line 480
    invoke-virtual {v5, p1, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 481
    .line 482
    .line 483
    move-result p1

    .line 484
    new-instance v2, Lׅ/ty1;

    .line 485
    .line 486
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 487
    .line 488
    .line 489
    move-result-object v3

    .line 490
    invoke-direct {v2, v3}, Lׅ/ty1;-><init>(Landroid/content/Context;)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->K()Lׅ/ot0;

    .line 494
    .line 495
    .line 496
    move-result-object v3

    .line 497
    invoke-virtual {v2, p1, v3}, Lׅ/ty1;->inflate(ILandroid/view/Menu;)V

    .line 498
    .line 499
    .line 500
    :cond_14
    invoke-virtual {v1}, Lׅ/ft0;->t()V

    .line 501
    .line 502
    .line 503
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    const v5, 0x7f0e0aaf

    .line 508
    .line 509
    .line 510
    new-array v6, v7, [I

    .line 511
    .line 512
    sget-object v3, Lׅ/va1;->С:[I

    .line 513
    .line 514
    move-object v2, v8

    .line 515
    invoke-static/range {v1 .. v6}, Lׅ/uh;->T(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    .line 516
    .line 517
    .line 518
    move-result-object p1

    .line 519
    invoke-virtual {p1, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 520
    .line 521
    .line 522
    move-result v2

    .line 523
    if-eqz v2, :cond_16

    .line 524
    .line 525
    invoke-virtual {p1, v7, v9}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 526
    .line 527
    .line 528
    move-result v2

    .line 529
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 530
    .line 531
    .line 532
    move-result-object v2

    .line 533
    iput-object v2, p2, Lcom/google/android/material/appbar/MaterialToolbar;->z:Ljava/lang/Integer;

    .line 534
    .line 535
    iget-object v2, p2, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 536
    .line 537
    if-eqz v2, :cond_15

    .line 538
    .line 539
    invoke-virtual {v2}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 540
    .line 541
    .line 542
    move-result-object v10

    .line 543
    :cond_15
    if-eqz v10, :cond_16

    .line 544
    .line 545
    invoke-virtual {p0, v10}, Lcom/google/android/material/appbar/MaterialToolbar;->С(Landroid/graphics/drawable/Drawable;)V

    .line 546
    .line 547
    .line 548
    :cond_16
    invoke-virtual {p1, v0, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 549
    .line 550
    .line 551
    move-result v0

    .line 552
    iput-boolean v0, p2, Lcom/google/android/material/appbar/MaterialToolbar;->D:Z

    .line 553
    .line 554
    const/4 v0, 0x1

    .line 555
    invoke-virtual {p1, v0, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 556
    .line 557
    .line 558
    move-result v0

    .line 559
    iput-boolean v0, p2, Lcom/google/android/material/appbar/MaterialToolbar;->E:Z

    .line 560
    .line 561
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 562
    .line 563
    .line 564
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 565
    .line 566
    .line 567
    move-result-object p1

    .line 568
    if-eqz p1, :cond_17

    .line 569
    .line 570
    instance-of v0, p1, Landroid/graphics/drawable/ColorDrawable;

    .line 571
    .line 572
    if-nez v0, :cond_17

    .line 573
    .line 574
    return-void

    .line 575
    :cond_17
    new-instance v0, Lׅ/nq0;

    .line 576
    .line 577
    invoke-direct {v0}, Lׅ/nq0;-><init>()V

    .line 578
    .line 579
    .line 580
    if-eqz p1, :cond_18

    .line 581
    .line 582
    check-cast p1, Landroid/graphics/drawable/ColorDrawable;

    .line 583
    .line 584
    invoke-virtual {p1}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    .line 585
    .line 586
    .line 587
    move-result v7

    .line 588
    :cond_18
    invoke-static {v7}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 589
    .line 590
    .line 591
    move-result-object p1

    .line 592
    invoke-virtual {v0, p1}, Lׅ/nq0;->К(Landroid/content/res/ColorStateList;)V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v0, v1}, Lׅ/nq0;->y(Landroid/content/Context;)V

    .line 596
    .line 597
    .line 598
    sget-object p1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 599
    .line 600
    invoke-static {p0}, Lׅ/k72;->A(Landroid/view/View;)F

    .line 601
    .line 602
    .line 603
    move-result p1

    .line 604
    invoke-virtual {v0, p1}, Lׅ/nq0;->у(F)V

    .line 605
    .line 606
    .line 607
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 608
    .line 609
    .line 610
    return-void
.end method

.method public static К(Landroid/view/View;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public static Н(Landroid/view/View;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 6
    .line 7
    iget v0, p0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 8
    .line 9
    iget p0, p0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 10
    .line 11
    add-int/2addr v0, p0

    .line 12
    return v0
.end method

.method public static Х(Landroid/view/ViewGroup$LayoutParams;)Lׅ/z12;
    .locals 2

    .line 1
    instance-of v0, p0, Lׅ/z12;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Lׅ/z12;

    .line 7
    .line 8
    check-cast p0, Lׅ/z12;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lׅ/z12;-><init>(Lׅ/z12;)V

    .line 11
    .line 12
    .line 13
    iput v1, v0, Lׅ/z12;->B:I

    .line 14
    .line 15
    iget p0, p0, Lׅ/z12;->B:I

    .line 16
    .line 17
    iput p0, v0, Lׅ/z12;->B:I

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    if-eqz v0, :cond_1

    .line 21
    .line 22
    new-instance v0, Lׅ/z12;

    .line 23
    .line 24
    check-cast p0, Lׅ/z12;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lׅ/z12;-><init>(Lׅ/z12;)V

    .line 27
    .line 28
    .line 29
    iput v1, v0, Lׅ/z12;->B:I

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_1
    instance-of v0, p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    new-instance v0, Lׅ/z12;

    .line 37
    .line 38
    check-cast p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 39
    .line 40
    invoke-direct {v0, p0}, Lׅ/z12;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 41
    .line 42
    .line 43
    iput v1, v0, Lׅ/z12;->B:I

    .line 44
    .line 45
    iget v1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 46
    .line 47
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 48
    .line 49
    iget v1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 50
    .line 51
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 52
    .line 53
    iget v1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 54
    .line 55
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 56
    .line 57
    iget p0, p0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 58
    .line 59
    iput p0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_2
    new-instance v0, Lׅ/z12;

    .line 63
    .line 64
    invoke-direct {v0, p0}, Lׅ/z12;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 65
    .line 66
    .line 67
    iput v1, v0, Lׅ/z12;->B:I

    .line 68
    .line 69
    return-object v0
.end method

.method public static х()Lׅ/z12;
    .locals 2

    .line 1
    new-instance v0, Lׅ/z12;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput v1, v0, Lׅ/z12;->B:I

    .line 9
    .line 10
    const v1, 0x800013

    .line 11
    .line 12
    .line 13
    iput v1, v0, Lׅ/z12;->В:I

    .line 14
    .line 15
    return-object v0
.end method


# virtual methods
.method public final A()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/d7;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const v3, 0x7f01003c

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1, v2, v3}, Lׅ/d7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 19
    .line 20
    invoke-static {}, Lcom/google/android/material/appbar/MaterialToolbar;->х()Lׅ/z12;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->o:I

    .line 25
    .line 26
    and-int/lit8 v1, v1, 0x70

    .line 27
    .line 28
    const v2, 0x800003

    .line 29
    .line 30
    .line 31
    or-int/2addr v1, v2

    .line 32
    iput v1, v0, Lׅ/z12;->В:I

    .line 33
    .line 34
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final B(Landroid/view/View;Z)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/google/android/material/appbar/MaterialToolbar;->х()Lׅ/z12;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-static {v0}, Lcom/google/android/material/appbar/MaterialToolbar;->Х(Landroid/view/ViewGroup$LayoutParams;)Lׅ/z12;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    check-cast v0, Lׅ/z12;

    .line 24
    .line 25
    :goto_0
    const/4 v1, 0x1

    .line 26
    iput v1, v0, Lׅ/z12;->B:I

    .line 27
    .line 28
    if-eqz p2, :cond_2

    .line 29
    .line 30
    iget-object p2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 31
    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 35
    .line 36
    .line 37
    iget-object p2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->n:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    invoke-virtual {p0, p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final C(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->A()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 18
    .line 19
    invoke-static {v0, p1}, Lׅ/c22;->Х(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final H(Landroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eq v0, p0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->n:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1

    .line 18
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public final K()Lׅ/ot0;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    new-instance v0, Lׅ/i2;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v0, v1, v2, v3}, Lׅ/zk0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 14
    .line 15
    .line 16
    iput-boolean v3, v0, Lׅ/zk0;->B:Z

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 27
    .line 28
    const/high16 v4, 0x42600000    # 56.0f

    .line 29
    .line 30
    mul-float v2, v2, v4

    .line 31
    .line 32
    float-to-int v2, v2

    .line 33
    iput v2, v0, Lׅ/i2;->e:I

    .line 34
    .line 35
    iput-object v1, v0, Lׅ/i2;->c:Landroid/content/Context;

    .line 36
    .line 37
    iput-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 38
    .line 39
    iget v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->О:I

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iput-object v1, v0, Lׅ/i2;->c:Landroid/content/Context;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    new-instance v2, Landroid/view/ContextThemeWrapper;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-direct {v2, v4, v1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 59
    .line 60
    .line 61
    iput-object v2, v0, Lׅ/i2;->c:Landroid/content/Context;

    .line 62
    .line 63
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->t:Lׅ/w12;

    .line 66
    .line 67
    iput-object v1, v0, Lׅ/i2;->f:Lׅ/w12;

    .line 68
    .line 69
    new-instance v1, Lׅ/w12;

    .line 70
    .line 71
    invoke-direct {v1, p0}, Lׅ/w12;-><init>(Lcom/google/android/material/appbar/MaterialToolbar;)V

    .line 72
    .line 73
    .line 74
    iput-object v1, v0, Lׅ/i2;->a:Lׅ/w12;

    .line 75
    .line 76
    invoke-static {}, Lcom/google/android/material/appbar/MaterialToolbar;->х()Lׅ/z12;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->o:I

    .line 81
    .line 82
    and-int/lit8 v1, v1, 0x70

    .line 83
    .line 84
    const v2, 0x800005

    .line 85
    .line 86
    .line 87
    or-int/2addr v1, v2

    .line 88
    iput v1, v0, Lׅ/z12;->В:I

    .line 89
    .line 90
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 91
    .line 92
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 96
    .line 97
    invoke-virtual {p0, v0, v3}, Lcom/google/android/material/appbar/MaterialToolbar;->B(Landroid/view/View;Z)V

    .line 98
    .line 99
    .line 100
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 101
    .line 102
    iget-object v1, v0, Lׅ/i2;->С:Lׅ/ot0;

    .line 103
    .line 104
    if-nez v1, :cond_4

    .line 105
    .line 106
    invoke-virtual {v0}, Lׅ/i2;->у()Lׅ/ot0;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->v:Lׅ/y12;

    .line 111
    .line 112
    if-nez v1, :cond_3

    .line 113
    .line 114
    new-instance v1, Lׅ/y12;

    .line 115
    .line 116
    invoke-direct {v1, p0}, Lׅ/y12;-><init>(Lcom/google/android/material/appbar/MaterialToolbar;)V

    .line 117
    .line 118
    .line 119
    iput-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->v:Lׅ/y12;

    .line 120
    .line 121
    :cond_3
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 122
    .line 123
    const/4 v2, 0x1

    .line 124
    iget-object v1, v1, Lׅ/i2;->с:Lׅ/f2;

    .line 125
    .line 126
    iput-boolean v2, v1, Lׅ/f2;->o:Z

    .line 127
    .line 128
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->v:Lׅ/y12;

    .line 129
    .line 130
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->p:Landroid/content/Context;

    .line 131
    .line 132
    invoke-virtual {v0, v1, v2}, Lׅ/ot0;->B(Lׅ/gu0;Landroid/content/Context;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->b()V

    .line 136
    .line 137
    .line 138
    :cond_4
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 139
    .line 140
    invoke-virtual {v0}, Lׅ/i2;->у()Lׅ/ot0;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    return-object v0
.end method

.method public final O()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->b()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final P(Landroid/view/View;II[I)I
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/z12;

    .line 6
    .line 7
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    aget v3, p4, v2

    .line 11
    .line 12
    sub-int/2addr v1, v3

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    sub-int/2addr p2, v4

    .line 19
    neg-int v1, v1

    .line 20
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    aput v1, p4, v2

    .line 25
    .line 26
    invoke-virtual {p0, p1, p3}, Lcom/google/android/material/appbar/MaterialToolbar;->X(Landroid/view/View;I)I

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 31
    .line 32
    .line 33
    move-result p4

    .line 34
    sub-int v1, p2, p4

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    add-int/2addr v2, p3

    .line 41
    invoke-virtual {p1, v1, p3, p2, v2}, Landroid/view/View;->layout(IIII)V

    .line 42
    .line 43
    .line 44
    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 45
    .line 46
    add-int/2addr p4, p1

    .line 47
    sub-int/2addr p2, p4

    .line 48
    return p2
.end method

.method public final X(Landroid/view/View;I)I
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/z12;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v1, 0x0

    .line 12
    if-lez p2, :cond_0

    .line 13
    .line 14
    sub-int p2, p1, p2

    .line 15
    .line 16
    div-int/lit8 p2, p2, 0x2

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p2, 0x0

    .line 20
    :goto_0
    iget v2, v0, Lׅ/z12;->В:I

    .line 21
    .line 22
    and-int/lit8 v2, v2, 0x70

    .line 23
    .line 24
    const/16 v3, 0x10

    .line 25
    .line 26
    const/16 v4, 0x50

    .line 27
    .line 28
    const/16 v5, 0x30

    .line 29
    .line 30
    if-eq v2, v3, :cond_1

    .line 31
    .line 32
    if-eq v2, v5, :cond_1

    .line 33
    .line 34
    if-eq v2, v4, :cond_1

    .line 35
    .line 36
    iget v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->f:I

    .line 37
    .line 38
    and-int/lit8 v2, v2, 0x70

    .line 39
    .line 40
    :cond_1
    if-eq v2, v5, :cond_5

    .line 41
    .line 42
    if-eq v2, v4, :cond_4

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    sub-int v4, v3, p2

    .line 57
    .line 58
    sub-int/2addr v4, v2

    .line 59
    sub-int/2addr v4, p1

    .line 60
    div-int/lit8 v4, v4, 0x2

    .line 61
    .line 62
    iget v5, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 63
    .line 64
    if-ge v4, v5, :cond_2

    .line 65
    .line 66
    move v4, v5

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    sub-int/2addr v3, v2

    .line 69
    sub-int/2addr v3, p1

    .line 70
    sub-int/2addr v3, v4

    .line 71
    sub-int/2addr v3, p2

    .line 72
    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 73
    .line 74
    if-ge v3, p1, :cond_3

    .line 75
    .line 76
    sub-int/2addr p1, v3

    .line 77
    sub-int/2addr v4, p1

    .line 78
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    :cond_3
    :goto_1
    add-int/2addr p2, v4

    .line 83
    return p2

    .line 84
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    sub-int/2addr v1, v2

    .line 93
    sub-int/2addr v1, p1

    .line 94
    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 95
    .line 96
    sub-int/2addr v1, p1

    .line 97
    sub-int/2addr v1, p2

    .line 98
    return v1

    .line 99
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    sub-int/2addr p1, p2

    .line 104
    return p1
.end method

.method public final a(Landroid/view/View;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ne v0, p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public final b()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lׅ/x12;->В(Landroid/view/View;)Landroid/window/OnBackInvokedDispatcher;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->v:Lׅ/y12;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, v1, Lׅ/y12;->A:Lׅ/tt0;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final c(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lׅ/g8;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {v1, v0, v2, v3}, Lׅ/g8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/widget/TextView;->setSingleLine()V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 28
    .line 29
    sget-object v2, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 32
    .line 33
    .line 34
    iget v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->о:I

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 39
    .line 40
    invoke-virtual {v2, v0, v1}, Lׅ/g8;->setTextAppearance(Landroid/content/Context;I)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->j:Landroid/content/res/ColorStateList;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->H(Landroid/view/View;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_3

    .line 59
    .line 60
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->B(Landroid/view/View;Z)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 68
    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->H(Landroid/view/View;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->n:Ljava/util/ArrayList;

    .line 83
    .line 84
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 90
    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 94
    .line 95
    .line 96
    :cond_4
    iput-object p1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->h:Ljava/lang/CharSequence;

    .line 97
    .line 98
    return-void
.end method

.method public final checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    instance-of p1, p1, Lׅ/z12;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/android/material/appbar/MaterialToolbar;->х()Lׅ/z12;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 4

    .line 2
    new-instance v0, Lׅ/z12;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 3
    invoke-direct {v0, v1, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v2, 0x0

    .line 4
    iput v2, v0, Lׅ/z12;->В:I

    .line 5
    sget-object v3, Lׅ/xa1;->B:[I

    invoke-virtual {v1, p1, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 6
    invoke-virtual {p1, v2, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, v0, Lׅ/z12;->В:I

    .line 7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 8
    iput v2, v0, Lׅ/z12;->B:I

    return-object v0
.end method

.method public final bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/android/material/appbar/MaterialToolbar;->Х(Landroid/view/ViewGroup$LayoutParams;)Lׅ/z12;

    move-result-object p1

    return-object p1
.end method

.method public final o(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lׅ/f7;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v0, v1, v2, v3}, Lׅ/f7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->H(Landroid/view/View;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->B(Landroid/view/View;Z)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->H(Landroid/view/View;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->n:Ljava/util/ArrayList;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Lׅ/f7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 62
    .line 63
    .line 64
    :cond_3
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->O()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, v0, Lׅ/nq0;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Lׅ/nq0;

    .line 13
    .line 14
    invoke-static {p0, v0}, Lׅ/yu0;->E(Landroid/view/View;Lׅ/nq0;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->w:Lׅ/q0;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->b()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/16 v2, 0x9

    .line 7
    .line 8
    if-ne v0, v2, :cond_0

    .line 9
    .line 10
    iput-boolean v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->l:Z

    .line 11
    .line 12
    :cond_0
    iget-boolean v3, p0, Lcom/google/android/material/appbar/MaterialToolbar;->l:Z

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    if-nez v3, :cond_1

    .line 16
    .line 17
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onHoverEvent(Landroid/view/MotionEvent;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-ne v0, v2, :cond_1

    .line 22
    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    iput-boolean v4, p0, Lcom/google/android/material/appbar/MaterialToolbar;->l:Z

    .line 26
    .line 27
    :cond_1
    const/16 p1, 0xa

    .line 28
    .line 29
    if-eq v0, p1, :cond_3

    .line 30
    .line 31
    const/4 p1, 0x3

    .line 32
    if-ne v0, p1, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    return v4

    .line 36
    :cond_3
    :goto_0
    iput-boolean v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->l:Z

    .line 37
    .line 38
    return v4
.end method

.method public final onLayout(ZIIII)V
    .locals 7

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/google/android/material/appbar/MaterialToolbar;->о(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-boolean p2, p1, Lcom/google/android/material/appbar/MaterialToolbar;->E:Z

    .line 6
    .line 7
    iget-boolean p3, p1, Lcom/google/android/material/appbar/MaterialToolbar;->D:Z

    .line 8
    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_0
    iget-object p4, p1, Lcom/google/android/material/appbar/MaterialToolbar;->g:Ljava/lang/CharSequence;

    .line 16
    .line 17
    invoke-static {p0, p4}, Lׅ/v80;->В(Lcom/google/android/material/appbar/MaterialToolbar;Ljava/lang/CharSequence;)Landroid/widget/TextView;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    iget-object p5, p1, Lcom/google/android/material/appbar/MaterialToolbar;->h:Ljava/lang/CharSequence;

    .line 22
    .line 23
    invoke-static {p0, p5}, Lׅ/v80;->В(Lcom/google/android/material/appbar/MaterialToolbar;Ljava/lang/CharSequence;)Landroid/widget/TextView;

    .line 24
    .line 25
    .line 26
    move-result-object p5

    .line 27
    if-nez p4, :cond_1

    .line 28
    .line 29
    if-nez p5, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    div-int/lit8 v1, v0, 0x2

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    sub-int/2addr v0, v3

    .line 47
    const/4 v3, 0x0

    .line 48
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-ge v3, v4, :cond_4

    .line 53
    .line 54
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    const/16 v6, 0x8

    .line 63
    .line 64
    if-eq v5, v6, :cond_3

    .line 65
    .line 66
    if-eq v4, p4, :cond_3

    .line 67
    .line 68
    if-eq v4, p5, :cond_3

    .line 69
    .line 70
    invoke-virtual {v4}, Landroid/view/View;->getRight()I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-ge v5, v1, :cond_2

    .line 75
    .line 76
    invoke-virtual {v4}, Landroid/view/View;->getRight()I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-le v5, v2, :cond_2

    .line 81
    .line 82
    invoke-virtual {v4}, Landroid/view/View;->getRight()I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    :cond_2
    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-le v5, v1, :cond_3

    .line 91
    .line 92
    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-ge v5, v0, :cond_3

    .line 97
    .line 98
    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_4
    new-instance v1, Landroid/util/Pair;

    .line 106
    .line 107
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-direct {v1, v2, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    if-eqz p3, :cond_5

    .line 119
    .line 120
    if-eqz p4, :cond_5

    .line 121
    .line 122
    invoke-virtual {p0, p4, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->р(Landroid/widget/TextView;Landroid/util/Pair;)V

    .line 123
    .line 124
    .line 125
    :cond_5
    if-eqz p2, :cond_6

    .line 126
    .line 127
    if-eqz p5, :cond_6

    .line 128
    .line 129
    invoke-virtual {p0, p5, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->р(Landroid/widget/TextView;Landroid/util/Pair;)V

    .line 130
    .line 131
    .line 132
    :cond_6
    :goto_1
    return-void
.end method

.method public final onMeasure(II)V
    .locals 13

    .line 1
    sget-boolean v1, Lׅ/s82;->В:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    const/4 v6, 0x1

    .line 12
    const/4 v8, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v6, 0x0

    .line 15
    const/4 v8, 0x1

    .line 16
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 26
    .line 27
    iget v5, p0, Lcom/google/android/material/appbar/MaterialToolbar;->C:I

    .line 28
    .line 29
    move-object v0, p0

    .line 30
    move v2, p1

    .line 31
    move v4, p2

    .line 32
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/appbar/MaterialToolbar;->О(Landroid/view/View;IIII)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 42
    .line 43
    invoke-static {v2}, Lcom/google/android/material/appbar/MaterialToolbar;->К(Landroid/view/View;)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    add-int/2addr v2, v1

    .line 48
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    iget-object v4, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 55
    .line 56
    invoke-static {v4}, Lcom/google/android/material/appbar/MaterialToolbar;->Н(Landroid/view/View;)I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    add-int/2addr v4, v1

    .line 61
    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    iget-object v4, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 66
    .line 67
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredState()I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    invoke-static {v7, v4}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    move v9, v1

    .line 76
    move v10, v4

    .line 77
    goto :goto_1

    .line 78
    :cond_1
    const/4 v2, 0x0

    .line 79
    const/4 v9, 0x0

    .line 80
    const/4 v10, 0x0

    .line 81
    :goto_1
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 82
    .line 83
    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 90
    .line 91
    iget v5, p0, Lcom/google/android/material/appbar/MaterialToolbar;->C:I

    .line 92
    .line 93
    move-object v0, p0

    .line 94
    move v2, p1

    .line 95
    move v4, p2

    .line 96
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/appbar/MaterialToolbar;->О(Landroid/view/View;IIII)V

    .line 97
    .line 98
    .line 99
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 100
    .line 101
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 106
    .line 107
    invoke-static {v2}, Lcom/google/android/material/appbar/MaterialToolbar;->К(Landroid/view/View;)I

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    add-int/2addr v2, v1

    .line 112
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 113
    .line 114
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    iget-object v3, p0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 119
    .line 120
    invoke-static {v3}, Lcom/google/android/material/appbar/MaterialToolbar;->Н(Landroid/view/View;)I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    add-int/2addr v3, v1

    .line 125
    invoke-static {v9, v3}, Ljava/lang/Math;->max(II)I

    .line 126
    .line 127
    .line 128
    move-result v9

    .line 129
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 130
    .line 131
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredState()I

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-static {v10, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 136
    .line 137
    .line 138
    move-result v10

    .line 139
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->y()I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    sub-int/2addr v1, v2

    .line 148
    invoke-static {v7, v1}, Ljava/lang/Math;->max(II)I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    move v2, v6

    .line 153
    iget-object v6, p0, Lcom/google/android/material/appbar/MaterialToolbar;->q:[I

    .line 154
    .line 155
    aput v1, v6, v2

    .line 156
    .line 157
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 158
    .line 159
    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_3

    .line 164
    .line 165
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 166
    .line 167
    iget v5, p0, Lcom/google/android/material/appbar/MaterialToolbar;->C:I

    .line 168
    .line 169
    move-object v0, p0

    .line 170
    move v2, p1

    .line 171
    move v4, p2

    .line 172
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/appbar/MaterialToolbar;->О(Landroid/view/View;IIII)V

    .line 173
    .line 174
    .line 175
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 176
    .line 177
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 182
    .line 183
    invoke-static {v2}, Lcom/google/android/material/appbar/MaterialToolbar;->К(Landroid/view/View;)I

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    add-int/2addr v2, v1

    .line 188
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 189
    .line 190
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    iget-object v4, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 195
    .line 196
    invoke-static {v4}, Lcom/google/android/material/appbar/MaterialToolbar;->Н(Landroid/view/View;)I

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    add-int/2addr v4, v1

    .line 201
    invoke-static {v9, v4}, Ljava/lang/Math;->max(II)I

    .line 202
    .line 203
    .line 204
    move-result v9

    .line 205
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 206
    .line 207
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredState()I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    invoke-static {v10, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 212
    .line 213
    .line 214
    move-result v10

    .line 215
    goto :goto_2

    .line 216
    :cond_3
    const/4 v2, 0x0

    .line 217
    :goto_2
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->x()I

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 222
    .line 223
    .line 224
    move-result v4

    .line 225
    add-int/2addr v3, v4

    .line 226
    sub-int/2addr v1, v2

    .line 227
    invoke-static {v7, v1}, Ljava/lang/Math;->max(II)I

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    aput v1, v6, v8

    .line 232
    .line 233
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 234
    .line 235
    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-eqz v1, :cond_4

    .line 240
    .line 241
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 242
    .line 243
    const/4 v5, 0x0

    .line 244
    move-object v0, p0

    .line 245
    move v2, p1

    .line 246
    move v4, p2

    .line 247
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/material/appbar/MaterialToolbar;->p(Landroid/view/View;IIII[I)I

    .line 248
    .line 249
    .line 250
    move-result v1

    .line 251
    add-int/2addr v3, v1

    .line 252
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 253
    .line 254
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 259
    .line 260
    invoke-static {v2}, Lcom/google/android/material/appbar/MaterialToolbar;->Н(Landroid/view/View;)I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    add-int/2addr v2, v1

    .line 265
    invoke-static {v9, v2}, Ljava/lang/Math;->max(II)I

    .line 266
    .line 267
    .line 268
    move-result v9

    .line 269
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 270
    .line 271
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredState()I

    .line 272
    .line 273
    .line 274
    move-result v1

    .line 275
    invoke-static {v10, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 276
    .line 277
    .line 278
    move-result v10

    .line 279
    :cond_4
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 280
    .line 281
    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-eqz v1, :cond_5

    .line 286
    .line 287
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 288
    .line 289
    const/4 v5, 0x0

    .line 290
    move-object v0, p0

    .line 291
    move v2, p1

    .line 292
    move v4, p2

    .line 293
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/material/appbar/MaterialToolbar;->p(Landroid/view/View;IIII[I)I

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    add-int/2addr v3, v1

    .line 298
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 299
    .line 300
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 301
    .line 302
    .line 303
    move-result v1

    .line 304
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 305
    .line 306
    invoke-static {v2}, Lcom/google/android/material/appbar/MaterialToolbar;->Н(Landroid/view/View;)I

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    add-int/2addr v2, v1

    .line 311
    invoke-static {v9, v2}, Ljava/lang/Math;->max(II)I

    .line 312
    .line 313
    .line 314
    move-result v9

    .line 315
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 316
    .line 317
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredState()I

    .line 318
    .line 319
    .line 320
    move-result v1

    .line 321
    invoke-static {v10, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 322
    .line 323
    .line 324
    move-result v10

    .line 325
    :cond_5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 326
    .line 327
    .line 328
    move-result v8

    .line 329
    const/4 v11, 0x0

    .line 330
    :goto_3
    if-ge v11, v8, :cond_8

    .line 331
    .line 332
    invoke-virtual {p0, v11}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    check-cast v2, Lׅ/z12;

    .line 341
    .line 342
    iget v2, v2, Lׅ/z12;->B:I

    .line 343
    .line 344
    if-nez v2, :cond_6

    .line 345
    .line 346
    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-nez v2, :cond_7

    .line 351
    .line 352
    :cond_6
    move v12, v3

    .line 353
    goto :goto_4

    .line 354
    :cond_7
    const/4 v5, 0x0

    .line 355
    move-object v0, p0

    .line 356
    move v2, p1

    .line 357
    move v4, p2

    .line 358
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/material/appbar/MaterialToolbar;->p(Landroid/view/View;IIII[I)I

    .line 359
    .line 360
    .line 361
    move-result v5

    .line 362
    move v12, v3

    .line 363
    add-int v3, v12, v5

    .line 364
    .line 365
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 366
    .line 367
    .line 368
    move-result v2

    .line 369
    invoke-static {v1}, Lcom/google/android/material/appbar/MaterialToolbar;->Н(Landroid/view/View;)I

    .line 370
    .line 371
    .line 372
    move-result v4

    .line 373
    add-int/2addr v4, v2

    .line 374
    invoke-static {v9, v4}, Ljava/lang/Math;->max(II)I

    .line 375
    .line 376
    .line 377
    move-result v2

    .line 378
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredState()I

    .line 379
    .line 380
    .line 381
    move-result v1

    .line 382
    invoke-static {v10, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 383
    .line 384
    .line 385
    move-result v1

    .line 386
    move v10, v1

    .line 387
    move v9, v2

    .line 388
    goto :goto_5

    .line 389
    :goto_4
    move v3, v12

    .line 390
    :goto_5
    add-int/lit8 v11, v11, 0x1

    .line 391
    .line 392
    goto :goto_3

    .line 393
    :cond_8
    move v12, v3

    .line 394
    iget v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->с:I

    .line 395
    .line 396
    iget v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->a:I

    .line 397
    .line 398
    add-int v5, v1, v2

    .line 399
    .line 400
    iget v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->С:I

    .line 401
    .line 402
    iget v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->c:I

    .line 403
    .line 404
    add-int v8, v1, v2

    .line 405
    .line 406
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 407
    .line 408
    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    if-eqz v1, :cond_9

    .line 413
    .line 414
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 415
    .line 416
    add-int v3, v12, v8

    .line 417
    .line 418
    move-object v0, p0

    .line 419
    move v2, p1

    .line 420
    move v4, p2

    .line 421
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/material/appbar/MaterialToolbar;->p(Landroid/view/View;IIII[I)I

    .line 422
    .line 423
    .line 424
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 425
    .line 426
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 427
    .line 428
    .line 429
    move-result v1

    .line 430
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 431
    .line 432
    invoke-static {v2}, Lcom/google/android/material/appbar/MaterialToolbar;->К(Landroid/view/View;)I

    .line 433
    .line 434
    .line 435
    move-result v2

    .line 436
    add-int v7, v2, v1

    .line 437
    .line 438
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 439
    .line 440
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 441
    .line 442
    .line 443
    move-result v1

    .line 444
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 445
    .line 446
    invoke-static {v2}, Lcom/google/android/material/appbar/MaterialToolbar;->Н(Landroid/view/View;)I

    .line 447
    .line 448
    .line 449
    move-result v2

    .line 450
    add-int/2addr v1, v2

    .line 451
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 452
    .line 453
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredState()I

    .line 454
    .line 455
    .line 456
    move-result v2

    .line 457
    invoke-static {v10, v2}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 458
    .line 459
    .line 460
    move-result v10

    .line 461
    move v11, v10

    .line 462
    move v10, v1

    .line 463
    goto :goto_6

    .line 464
    :cond_9
    move v11, v10

    .line 465
    const/4 v10, 0x0

    .line 466
    :goto_6
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 467
    .line 468
    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 469
    .line 470
    .line 471
    move-result v1

    .line 472
    if-eqz v1, :cond_a

    .line 473
    .line 474
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 475
    .line 476
    add-int v3, v12, v8

    .line 477
    .line 478
    add-int/2addr v5, v10

    .line 479
    move-object v0, p0

    .line 480
    move v2, p1

    .line 481
    move v4, p2

    .line 482
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/material/appbar/MaterialToolbar;->p(Landroid/view/View;IIII[I)I

    .line 483
    .line 484
    .line 485
    move-result v1

    .line 486
    invoke-static {v7, v1}, Ljava/lang/Math;->max(II)I

    .line 487
    .line 488
    .line 489
    move-result v7

    .line 490
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 491
    .line 492
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 493
    .line 494
    .line 495
    move-result v1

    .line 496
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 497
    .line 498
    invoke-static {v2}, Lcom/google/android/material/appbar/MaterialToolbar;->Н(Landroid/view/View;)I

    .line 499
    .line 500
    .line 501
    move-result v2

    .line 502
    add-int/2addr v2, v1

    .line 503
    add-int/2addr v10, v2

    .line 504
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 505
    .line 506
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredState()I

    .line 507
    .line 508
    .line 509
    move-result v1

    .line 510
    invoke-static {v11, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 511
    .line 512
    .line 513
    move-result v11

    .line 514
    :cond_a
    add-int v3, v12, v7

    .line 515
    .line 516
    invoke-static {v9, v10}, Ljava/lang/Math;->max(II)I

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 521
    .line 522
    .line 523
    move-result v2

    .line 524
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 525
    .line 526
    .line 527
    move-result v4

    .line 528
    add-int/2addr v4, v2

    .line 529
    add-int/2addr v4, v3

    .line 530
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 531
    .line 532
    .line 533
    move-result v2

    .line 534
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 535
    .line 536
    .line 537
    move-result v3

    .line 538
    add-int/2addr v3, v2

    .line 539
    add-int/2addr v3, v1

    .line 540
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 541
    .line 542
    .line 543
    move-result v1

    .line 544
    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    .line 545
    .line 546
    .line 547
    move-result v1

    .line 548
    const/high16 v2, -0x1000000

    .line 549
    .line 550
    and-int/2addr v2, v11

    .line 551
    invoke-static {v1, p1, v2}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 552
    .line 553
    .line 554
    move-result v1

    .line 555
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 556
    .line 557
    .line 558
    move-result v2

    .line 559
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 560
    .line 561
    .line 562
    move-result v2

    .line 563
    shl-int/lit8 v3, v11, 0x10

    .line 564
    .line 565
    invoke-static {v2, p2, v3}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 566
    .line 567
    .line 568
    move-result v2

    .line 569
    invoke-virtual {p0, v1, v2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 570
    .line 571
    .line 572
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 3

    .line 1
    instance-of v0, p1, Landroidx/appcompat/widget/Toolbar$SavedState;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Landroidx/appcompat/widget/Toolbar$SavedState;

    .line 10
    .line 11
    iget-object v0, p1, Landroidx/customview/view/AbsSavedState;->B:Landroid/os/Parcelable;

    .line 12
    .line 13
    invoke-super {p0, v0}, Landroid/view/ViewGroup;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/i2;->С:Lׅ/ot0;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    iget v1, p1, Landroidx/appcompat/widget/Toolbar$SavedState;->X:I

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->v:Lׅ/y12;

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lׅ/ot0;->findItem(I)Landroid/view/MenuItem;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-interface {v0}, Landroid/view/MenuItem;->expandActionView()Z

    .line 41
    .line 42
    .line 43
    :cond_2
    iget-boolean p1, p1, Landroidx/appcompat/widget/Toolbar$SavedState;->x:Z

    .line 44
    .line 45
    if-eqz p1, :cond_3

    .line 46
    .line 47
    iget-object p1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->w:Lׅ/q0;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 53
    .line 54
    .line 55
    :cond_3
    return-void
.end method

.method public final onRtlPropertiesChanged(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onRtlPropertiesChanged(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->А()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->b:Lׅ/hl1;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne p1, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    iget-boolean p1, v0, Lׅ/hl1;->X:Z

    .line 15
    .line 16
    if-ne v1, p1, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    iput-boolean v1, v0, Lׅ/hl1;->X:Z

    .line 20
    .line 21
    iget-boolean p1, v0, Lׅ/hl1;->x:Z

    .line 22
    .line 23
    if-eqz p1, :cond_7

    .line 24
    .line 25
    const/high16 p1, -0x80000000

    .line 26
    .line 27
    if-eqz v1, :cond_4

    .line 28
    .line 29
    iget v1, v0, Lׅ/hl1;->A:I

    .line 30
    .line 31
    if-eq v1, p1, :cond_2

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    iget v1, v0, Lׅ/hl1;->х:I

    .line 35
    .line 36
    :goto_1
    iput v1, v0, Lׅ/hl1;->В:I

    .line 37
    .line 38
    iget v1, v0, Lׅ/hl1;->А:I

    .line 39
    .line 40
    if-eq v1, p1, :cond_3

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_3
    iget v1, v0, Lׅ/hl1;->Х:I

    .line 44
    .line 45
    :goto_2
    iput v1, v0, Lׅ/hl1;->B:I

    .line 46
    .line 47
    return-void

    .line 48
    :cond_4
    iget v1, v0, Lׅ/hl1;->А:I

    .line 49
    .line 50
    if-eq v1, p1, :cond_5

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_5
    iget v1, v0, Lׅ/hl1;->х:I

    .line 54
    .line 55
    :goto_3
    iput v1, v0, Lׅ/hl1;->В:I

    .line 56
    .line 57
    iget v1, v0, Lׅ/hl1;->A:I

    .line 58
    .line 59
    if-eq v1, p1, :cond_6

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_6
    iget v1, v0, Lׅ/hl1;->Х:I

    .line 63
    .line 64
    :goto_4
    iput v1, v0, Lׅ/hl1;->B:I

    .line 65
    .line 66
    return-void

    .line 67
    :cond_7
    iget p1, v0, Lׅ/hl1;->х:I

    .line 68
    .line 69
    iput p1, v0, Lׅ/hl1;->В:I

    .line 70
    .line 71
    iget p1, v0, Lׅ/hl1;->Х:I

    .line 72
    .line 73
    iput p1, v0, Lׅ/hl1;->B:I

    .line 74
    .line 75
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    .line 1
    new-instance v0, Landroidx/appcompat/widget/Toolbar$SavedState;

    .line 2
    .line 3
    invoke-super {p0}, Landroid/view/ViewGroup;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroidx/customview/view/AbsSavedState;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->v:Lׅ/y12;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, v1, Lׅ/y12;->A:Lׅ/tt0;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget v1, v1, Lׅ/tt0;->B:I

    .line 19
    .line 20
    iput v1, v0, Landroidx/appcompat/widget/Toolbar$SavedState;->X:I

    .line 21
    .line 22
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget-object v1, v1, Lׅ/i2;->с:Lׅ/f2;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iget-object v1, v1, Lׅ/f2;->С:Lׅ/c2;

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v1}, Lׅ/au0;->B()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v1, 0x0

    .line 43
    :goto_0
    iput-boolean v1, v0, Landroidx/appcompat/widget/Toolbar$SavedState;->x:Z

    .line 44
    .line 45
    return-object v0
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iput-boolean v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->k:Z

    .line 9
    .line 10
    :cond_0
    iget-boolean v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->k:Z

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    iput-boolean v3, p0, Lcom/google/android/material/appbar/MaterialToolbar;->k:Z

    .line 24
    .line 25
    :cond_1
    if-eq v0, v3, :cond_3

    .line 26
    .line 27
    const/4 p1, 0x3

    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    return v3

    .line 32
    :cond_3
    :goto_0
    iput-boolean v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->k:Z

    .line 33
    .line 34
    return v3
.end method

.method public final p(Landroid/view/View;IIII[I)I
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 6
    .line 7
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    aget v3, p6, v2

    .line 11
    .line 12
    sub-int/2addr v1, v3

    .line 13
    iget v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    aget v5, p6, v4

    .line 17
    .line 18
    sub-int/2addr v3, v5

    .line 19
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    add-int/2addr v6, v5

    .line 28
    neg-int v1, v1

    .line 29
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    aput v1, p6, v2

    .line 34
    .line 35
    neg-int v1, v3

    .line 36
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    aput v1, p6, v4

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 43
    .line 44
    .line 45
    move-result p6

    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    add-int/2addr v1, p6

    .line 51
    add-int/2addr v1, v6

    .line 52
    add-int/2addr v1, p3

    .line 53
    iget p3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 54
    .line 55
    invoke-static {p2, v1, p3}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 60
    .line 61
    .line 62
    move-result p3

    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 64
    .line 65
    .line 66
    move-result p6

    .line 67
    add-int/2addr p6, p3

    .line 68
    iget p3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 69
    .line 70
    add-int/2addr p6, p3

    .line 71
    iget p3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 72
    .line 73
    add-int/2addr p6, p3

    .line 74
    add-int/2addr p6, p5

    .line 75
    iget p3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 76
    .line 77
    invoke-static {p4, p6, p3}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 78
    .line 79
    .line 80
    move-result p3

    .line 81
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    add-int/2addr p1, v6

    .line 89
    return p1
.end method

.method public final setElevation(F)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setElevation(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, v0, Lׅ/nq0;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Lׅ/nq0;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lׅ/nq0;->у(F)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final x()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v0, v0, Lׅ/i2;->С:Lׅ/ot0;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/ot0;->hasVisibleItems()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->b:Lׅ/hl1;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-boolean v2, v0, Lׅ/hl1;->X:Z

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    iget v0, v0, Lׅ/hl1;->В:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget v0, v0, Lׅ/hl1;->B:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    :goto_0
    iget v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->e:I

    .line 32
    .line 33
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    return v0

    .line 42
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->b:Lׅ/hl1;

    .line 43
    .line 44
    if-eqz v0, :cond_4

    .line 45
    .line 46
    iget-boolean v1, v0, Lׅ/hl1;->X:Z

    .line 47
    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    iget v0, v0, Lׅ/hl1;->В:I

    .line 51
    .line 52
    return v0

    .line 53
    :cond_3
    iget v0, v0, Lׅ/hl1;->B:I

    .line 54
    .line 55
    return v0

    .line 56
    :cond_4
    return v1
.end method

.method public final y()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->b:Lׅ/hl1;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget-boolean v2, v0, Lׅ/hl1;->X:Z

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget v0, v0, Lׅ/hl1;->B:I

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget v0, v0, Lׅ/hl1;->В:I

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    const/4 v0, 0x0

    .line 29
    :goto_1
    iget v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->d:I

    .line 30
    .line 31
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    return v0

    .line 40
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->b:Lׅ/hl1;

    .line 41
    .line 42
    if-eqz v0, :cond_5

    .line 43
    .line 44
    iget-boolean v1, v0, Lׅ/hl1;->X:Z

    .line 45
    .line 46
    if-eqz v1, :cond_4

    .line 47
    .line 48
    iget v0, v0, Lׅ/hl1;->B:I

    .line 49
    .line 50
    return v0

    .line 51
    :cond_4
    iget v0, v0, Lׅ/hl1;->В:I

    .line 52
    .line 53
    return v0

    .line 54
    :cond_5
    return v1
.end method

.method public final А()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->b:Lׅ/hl1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/hl1;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput v1, v0, Lׅ/hl1;->В:I

    .line 12
    .line 13
    iput v1, v0, Lׅ/hl1;->B:I

    .line 14
    .line 15
    const/high16 v2, -0x80000000

    .line 16
    .line 17
    iput v2, v0, Lׅ/hl1;->А:I

    .line 18
    .line 19
    iput v2, v0, Lׅ/hl1;->A:I

    .line 20
    .line 21
    iput v1, v0, Lׅ/hl1;->х:I

    .line 22
    .line 23
    iput v1, v0, Lׅ/hl1;->Х:I

    .line 24
    .line 25
    iput-boolean v1, v0, Lׅ/hl1;->X:Z

    .line 26
    .line 27
    iput-boolean v1, v0, Lׅ/hl1;->x:Z

    .line 28
    .line 29
    iput-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->b:Lׅ/hl1;

    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final В(ILjava/util/ArrayList;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    invoke-static {p1, v4}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    .line 25
    .line 26
    .line 27
    const/4 v4, 0x3

    .line 28
    const/4 v5, 0x5

    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    sub-int/2addr v3, v2

    .line 32
    :goto_1
    if-ltz v3, :cond_8

    .line 33
    .line 34
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lׅ/z12;

    .line 43
    .line 44
    iget v6, v1, Lׅ/z12;->B:I

    .line 45
    .line 46
    if-nez v6, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_3

    .line 53
    .line 54
    iget v1, v1, Lׅ/z12;->В:I

    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    invoke-static {v1, v6}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    and-int/lit8 v1, v1, 0x7

    .line 65
    .line 66
    if-eq v1, v2, :cond_2

    .line 67
    .line 68
    if-eq v1, v4, :cond_2

    .line 69
    .line 70
    if-eq v1, v5, :cond_2

    .line 71
    .line 72
    if-ne v6, v2, :cond_1

    .line 73
    .line 74
    const/4 v1, 0x5

    .line 75
    goto :goto_2

    .line 76
    :cond_1
    const/4 v1, 0x3

    .line 77
    :cond_2
    :goto_2
    if-ne v1, p1, :cond_3

    .line 78
    .line 79
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    :cond_3
    add-int/lit8 v3, v3, -0x1

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    :goto_3
    if-ge v1, v3, :cond_8

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    check-cast v6, Lׅ/z12;

    .line 96
    .line 97
    iget v7, v6, Lׅ/z12;->B:I

    .line 98
    .line 99
    if-nez v7, :cond_7

    .line 100
    .line 101
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-eqz v7, :cond_7

    .line 106
    .line 107
    iget v6, v6, Lׅ/z12;->В:I

    .line 108
    .line 109
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    invoke-static {v6, v7}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    and-int/lit8 v6, v6, 0x7

    .line 118
    .line 119
    if-eq v6, v2, :cond_6

    .line 120
    .line 121
    if-eq v6, v4, :cond_6

    .line 122
    .line 123
    if-eq v6, v5, :cond_6

    .line 124
    .line 125
    if-ne v7, v2, :cond_5

    .line 126
    .line 127
    const/4 v6, 0x5

    .line 128
    goto :goto_4

    .line 129
    :cond_5
    const/4 v6, 0x3

    .line 130
    :cond_6
    :goto_4
    if-ne v6, p1, :cond_7

    .line 131
    .line 132
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_8
    return-void
.end method

.method public final О(Landroid/view/View;IIII)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    add-int/2addr v2, v1

    .line 16
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 17
    .line 18
    add-int/2addr v2, v1

    .line 19
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 20
    .line 21
    add-int/2addr v2, v1

    .line 22
    add-int/2addr v2, p3

    .line 23
    iget p3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 24
    .line 25
    invoke-static {p2, v2, p3}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-int/2addr v1, p3

    .line 38
    iget p3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 39
    .line 40
    add-int/2addr v1, p3

    .line 41
    iget p3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 42
    .line 43
    add-int/2addr v1, p3

    .line 44
    iget p3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 45
    .line 46
    invoke-static {p4, v1, p3}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    invoke-static {p3}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 51
    .line 52
    .line 53
    move-result p4

    .line 54
    const/high16 v0, 0x40000000    # 2.0f

    .line 55
    .line 56
    if-eq p4, v0, :cond_1

    .line 57
    .line 58
    if-ltz p5, :cond_1

    .line 59
    .line 60
    if-eqz p4, :cond_0

    .line 61
    .line 62
    invoke-static {p3}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 63
    .line 64
    .line 65
    move-result p3

    .line 66
    invoke-static {p3, p5}, Ljava/lang/Math;->min(II)I

    .line 67
    .line 68
    .line 69
    move-result p5

    .line 70
    :cond_0
    invoke-static {p5, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    :cond_1
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final Р(Landroid/view/View;II[I)I
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/z12;

    .line 6
    .line 7
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    aget v3, p4, v2

    .line 11
    .line 12
    sub-int/2addr v1, v3

    .line 13
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    add-int/2addr v3, p2

    .line 18
    neg-int p2, v1

    .line 19
    invoke-static {v2, p2}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    aput p2, p4, v2

    .line 24
    .line 25
    invoke-virtual {p0, p1, p3}, Lcom/google/android/material/appbar/MaterialToolbar;->X(Landroid/view/View;I)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    add-int p4, v3, p3

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v1, p2

    .line 40
    invoke-virtual {p1, v3, p2, p4, v1}, Landroid/view/View;->layout(IIII)V

    .line 41
    .line 42
    .line 43
    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 44
    .line 45
    add-int/2addr p3, p1

    .line 46
    add-int/2addr p3, v3

    .line 47
    return p3
.end method

.method public final С(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->z:Ljava/lang/Integer;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->z:Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->A()V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->H(Landroid/view/View;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->B(Landroid/view/View;Z)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->H(Landroid/view/View;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->n:Ljava/util/ArrayList;

    .line 60
    .line 61
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 67
    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    invoke-virtual {v0, p1}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    return-void
.end method

.method public final о(ZIIII)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-ne v1, v3, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 31
    .line 32
    .line 33
    move-result v8

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 35
    .line 36
    .line 37
    move-result v9

    .line 38
    sub-int v10, v4, v7

    .line 39
    .line 40
    iget-object v11, v0, Lcom/google/android/material/appbar/MaterialToolbar;->q:[I

    .line 41
    .line 42
    aput v2, v11, v3

    .line 43
    .line 44
    aput v2, v11, v2

    .line 45
    .line 46
    sget-object v12, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/view/View;->getMinimumHeight()I

    .line 49
    .line 50
    .line 51
    move-result v12

    .line 52
    if-ltz v12, :cond_1

    .line 53
    .line 54
    sub-int v13, p5, p3

    .line 55
    .line 56
    invoke-static {v12, v13}, Ljava/lang/Math;->min(II)I

    .line 57
    .line 58
    .line 59
    move-result v12

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    const/4 v12, 0x0

    .line 62
    :goto_1
    iget-object v13, v0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 63
    .line 64
    invoke-virtual {v0, v13}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 65
    .line 66
    .line 67
    move-result v13

    .line 68
    if-eqz v13, :cond_3

    .line 69
    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    iget-object v13, v0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 73
    .line 74
    invoke-virtual {v0, v13, v10, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->P(Landroid/view/View;II[I)I

    .line 75
    .line 76
    .line 77
    move-result v13

    .line 78
    move v14, v13

    .line 79
    move v13, v6

    .line 80
    goto :goto_3

    .line 81
    :cond_2
    iget-object v13, v0, Lcom/google/android/material/appbar/MaterialToolbar;->y:Lׅ/d7;

    .line 82
    .line 83
    invoke-virtual {v0, v13, v6, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->Р(Landroid/view/View;II[I)I

    .line 84
    .line 85
    .line 86
    move-result v13

    .line 87
    :goto_2
    move v14, v10

    .line 88
    goto :goto_3

    .line 89
    :cond_3
    move v13, v6

    .line 90
    goto :goto_2

    .line 91
    :goto_3
    iget-object v15, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 92
    .line 93
    invoke-virtual {v0, v15}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 94
    .line 95
    .line 96
    move-result v15

    .line 97
    if-eqz v15, :cond_5

    .line 98
    .line 99
    if-eqz v1, :cond_4

    .line 100
    .line 101
    iget-object v15, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 102
    .line 103
    invoke-virtual {v0, v15, v14, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->P(Landroid/view/View;II[I)I

    .line 104
    .line 105
    .line 106
    move-result v14

    .line 107
    goto :goto_4

    .line 108
    :cond_4
    iget-object v15, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 109
    .line 110
    invoke-virtual {v0, v15, v13, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->Р(Landroid/view/View;II[I)I

    .line 111
    .line 112
    .line 113
    move-result v13

    .line 114
    :cond_5
    :goto_4
    iget-object v15, v0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 115
    .line 116
    invoke-virtual {v0, v15}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 117
    .line 118
    .line 119
    move-result v15

    .line 120
    if-eqz v15, :cond_7

    .line 121
    .line 122
    if-eqz v1, :cond_6

    .line 123
    .line 124
    iget-object v15, v0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 125
    .line 126
    invoke-virtual {v0, v15, v13, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->Р(Landroid/view/View;II[I)I

    .line 127
    .line 128
    .line 129
    move-result v13

    .line 130
    goto :goto_5

    .line 131
    :cond_6
    iget-object v15, v0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 132
    .line 133
    invoke-virtual {v0, v15, v14, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->P(Landroid/view/View;II[I)I

    .line 134
    .line 135
    .line 136
    move-result v14

    .line 137
    :cond_7
    :goto_5
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 138
    .line 139
    .line 140
    move-result v15

    .line 141
    if-ne v15, v3, :cond_8

    .line 142
    .line 143
    invoke-virtual {v0}, Lcom/google/android/material/appbar/MaterialToolbar;->x()I

    .line 144
    .line 145
    .line 146
    move-result v15

    .line 147
    goto :goto_6

    .line 148
    :cond_8
    invoke-virtual {v0}, Lcom/google/android/material/appbar/MaterialToolbar;->y()I

    .line 149
    .line 150
    .line 151
    move-result v15

    .line 152
    :goto_6
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    if-ne v2, v3, :cond_9

    .line 157
    .line 158
    invoke-virtual {v0}, Lcom/google/android/material/appbar/MaterialToolbar;->y()I

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    :goto_7
    const/16 p2, 0x1

    .line 163
    .line 164
    goto :goto_8

    .line 165
    :cond_9
    invoke-virtual {v0}, Lcom/google/android/material/appbar/MaterialToolbar;->x()I

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    goto :goto_7

    .line 170
    :goto_8
    sub-int v3, v15, v13

    .line 171
    .line 172
    move/from16 p4, v1

    .line 173
    .line 174
    const/4 v1, 0x0

    .line 175
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    aput v3, v11, v1

    .line 180
    .line 181
    sub-int v3, v10, v14

    .line 182
    .line 183
    sub-int v3, v2, v3

    .line 184
    .line 185
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    aput v3, v11, p2

    .line 190
    .line 191
    invoke-static {v13, v15}, Ljava/lang/Math;->max(II)I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    sub-int/2addr v10, v2

    .line 196
    invoke-static {v14, v10}, Ljava/lang/Math;->min(II)I

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    iget-object v3, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 201
    .line 202
    invoke-virtual {v0, v3}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    if-eqz v3, :cond_b

    .line 207
    .line 208
    if-eqz p4, :cond_a

    .line 209
    .line 210
    iget-object v3, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 211
    .line 212
    invoke-virtual {v0, v3, v2, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->P(Landroid/view/View;II[I)I

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    goto :goto_9

    .line 217
    :cond_a
    iget-object v3, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 218
    .line 219
    invoke-virtual {v0, v3, v1, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->Р(Landroid/view/View;II[I)I

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    :cond_b
    :goto_9
    iget-object v3, v0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 224
    .line 225
    invoke-virtual {v0, v3}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    if-eqz v3, :cond_d

    .line 230
    .line 231
    if-eqz p4, :cond_c

    .line 232
    .line 233
    iget-object v3, v0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 234
    .line 235
    invoke-virtual {v0, v3, v2, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->P(Landroid/view/View;II[I)I

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    goto :goto_a

    .line 240
    :cond_c
    iget-object v3, v0, Lcom/google/android/material/appbar/MaterialToolbar;->K:Lׅ/f7;

    .line 241
    .line 242
    invoke-virtual {v0, v3, v1, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->Р(Landroid/view/View;II[I)I

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    :cond_d
    :goto_a
    iget-object v3, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 247
    .line 248
    invoke-virtual {v0, v3}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 249
    .line 250
    .line 251
    move-result v3

    .line 252
    iget-object v10, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 253
    .line 254
    invoke-virtual {v0, v10}, Lcom/google/android/material/appbar/MaterialToolbar;->a(Landroid/view/View;)Z

    .line 255
    .line 256
    .line 257
    move-result v10

    .line 258
    if-eqz v3, :cond_e

    .line 259
    .line 260
    iget-object v13, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 261
    .line 262
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 263
    .line 264
    .line 265
    move-result-object v13

    .line 266
    check-cast v13, Lׅ/z12;

    .line 267
    .line 268
    iget v14, v13, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 269
    .line 270
    iget-object v15, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 271
    .line 272
    invoke-virtual {v15}, Landroid/view/View;->getMeasuredHeight()I

    .line 273
    .line 274
    .line 275
    move-result v15

    .line 276
    add-int/2addr v15, v14

    .line 277
    iget v13, v13, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 278
    .line 279
    add-int/2addr v13, v15

    .line 280
    goto :goto_b

    .line 281
    :cond_e
    const/4 v13, 0x0

    .line 282
    :goto_b
    if-eqz v10, :cond_f

    .line 283
    .line 284
    iget-object v14, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 285
    .line 286
    invoke-virtual {v14}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 287
    .line 288
    .line 289
    move-result-object v14

    .line 290
    check-cast v14, Lׅ/z12;

    .line 291
    .line 292
    iget v15, v14, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 293
    .line 294
    move/from16 p3, v1

    .line 295
    .line 296
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 297
    .line 298
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    add-int/2addr v1, v15

    .line 303
    iget v14, v14, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 304
    .line 305
    add-int/2addr v1, v14

    .line 306
    add-int/2addr v13, v1

    .line 307
    goto :goto_c

    .line 308
    :cond_f
    move/from16 p3, v1

    .line 309
    .line 310
    :goto_c
    if-nez v3, :cond_11

    .line 311
    .line 312
    if-eqz v10, :cond_10

    .line 313
    .line 314
    goto :goto_d

    .line 315
    :cond_10
    move/from16 v1, p3

    .line 316
    .line 317
    move/from16 v17, v4

    .line 318
    .line 319
    goto/16 :goto_1c

    .line 320
    .line 321
    :cond_11
    :goto_d
    if-eqz v3, :cond_12

    .line 322
    .line 323
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 324
    .line 325
    goto :goto_e

    .line 326
    :cond_12
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 327
    .line 328
    :goto_e
    if-eqz v10, :cond_13

    .line 329
    .line 330
    iget-object v14, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 331
    .line 332
    goto :goto_f

    .line 333
    :cond_13
    iget-object v14, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 334
    .line 335
    :goto_f
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    check-cast v1, Lׅ/z12;

    .line 340
    .line 341
    invoke-virtual {v14}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 342
    .line 343
    .line 344
    move-result-object v14

    .line 345
    check-cast v14, Lׅ/z12;

    .line 346
    .line 347
    if-eqz v3, :cond_14

    .line 348
    .line 349
    iget-object v15, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 350
    .line 351
    invoke-virtual {v15}, Landroid/view/View;->getMeasuredWidth()I

    .line 352
    .line 353
    .line 354
    move-result v15

    .line 355
    if-gtz v15, :cond_15

    .line 356
    .line 357
    :cond_14
    if-eqz v10, :cond_16

    .line 358
    .line 359
    iget-object v15, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 360
    .line 361
    invoke-virtual {v15}, Landroid/view/View;->getMeasuredWidth()I

    .line 362
    .line 363
    .line 364
    move-result v15

    .line 365
    if-lez v15, :cond_16

    .line 366
    .line 367
    :cond_15
    const/4 v15, 0x1

    .line 368
    :goto_10
    move/from16 p5, v2

    .line 369
    .line 370
    goto :goto_11

    .line 371
    :cond_16
    const/4 v15, 0x0

    .line 372
    goto :goto_10

    .line 373
    :goto_11
    iget v2, v0, Lcom/google/android/material/appbar/MaterialToolbar;->f:I

    .line 374
    .line 375
    and-int/lit8 v2, v2, 0x70

    .line 376
    .line 377
    move/from16 v16, v3

    .line 378
    .line 379
    const/16 v3, 0x30

    .line 380
    .line 381
    move/from16 v17, v4

    .line 382
    .line 383
    iget v4, v0, Lcom/google/android/material/appbar/MaterialToolbar;->с:I

    .line 384
    .line 385
    if-eq v2, v3, :cond_1a

    .line 386
    .line 387
    const/16 v3, 0x50

    .line 388
    .line 389
    move/from16 v18, v4

    .line 390
    .line 391
    iget v4, v0, Lcom/google/android/material/appbar/MaterialToolbar;->a:I

    .line 392
    .line 393
    if-eq v2, v3, :cond_19

    .line 394
    .line 395
    sub-int v2, v5, v8

    .line 396
    .line 397
    sub-int/2addr v2, v9

    .line 398
    sub-int/2addr v2, v13

    .line 399
    div-int/lit8 v2, v2, 0x2

    .line 400
    .line 401
    iget v3, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 402
    .line 403
    add-int v3, v3, v18

    .line 404
    .line 405
    if-ge v2, v3, :cond_17

    .line 406
    .line 407
    move v2, v3

    .line 408
    goto :goto_12

    .line 409
    :cond_17
    sub-int/2addr v5, v9

    .line 410
    sub-int/2addr v5, v13

    .line 411
    sub-int/2addr v5, v2

    .line 412
    sub-int/2addr v5, v8

    .line 413
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 414
    .line 415
    add-int/2addr v1, v4

    .line 416
    if-ge v5, v1, :cond_18

    .line 417
    .line 418
    iget v1, v14, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 419
    .line 420
    add-int/2addr v1, v4

    .line 421
    sub-int/2addr v1, v5

    .line 422
    sub-int/2addr v2, v1

    .line 423
    const/4 v1, 0x0

    .line 424
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 425
    .line 426
    .line 427
    move-result v2

    .line 428
    :cond_18
    :goto_12
    add-int/2addr v8, v2

    .line 429
    goto :goto_13

    .line 430
    :cond_19
    sub-int/2addr v5, v9

    .line 431
    iget v1, v14, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 432
    .line 433
    sub-int/2addr v5, v1

    .line 434
    sub-int/2addr v5, v4

    .line 435
    sub-int v8, v5, v13

    .line 436
    .line 437
    goto :goto_13

    .line 438
    :cond_1a
    move/from16 v18, v4

    .line 439
    .line 440
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 441
    .line 442
    .line 443
    move-result v2

    .line 444
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 445
    .line 446
    add-int/2addr v2, v1

    .line 447
    add-int v8, v2, v18

    .line 448
    .line 449
    :goto_13
    iget v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->С:I

    .line 450
    .line 451
    iget v2, v0, Lcom/google/android/material/appbar/MaterialToolbar;->c:I

    .line 452
    .line 453
    if-eqz p4, :cond_1f

    .line 454
    .line 455
    if-eqz v15, :cond_1b

    .line 456
    .line 457
    goto :goto_14

    .line 458
    :cond_1b
    const/4 v1, 0x0

    .line 459
    :goto_14
    aget v3, v11, p2

    .line 460
    .line 461
    sub-int/2addr v1, v3

    .line 462
    const/4 v3, 0x0

    .line 463
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 464
    .line 465
    .line 466
    move-result v4

    .line 467
    sub-int v4, p5, v4

    .line 468
    .line 469
    neg-int v1, v1

    .line 470
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 471
    .line 472
    .line 473
    move-result v1

    .line 474
    aput v1, v11, p2

    .line 475
    .line 476
    if-eqz v16, :cond_1c

    .line 477
    .line 478
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 479
    .line 480
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    check-cast v1, Lׅ/z12;

    .line 485
    .line 486
    iget-object v3, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 487
    .line 488
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 489
    .line 490
    .line 491
    move-result v3

    .line 492
    sub-int v3, v4, v3

    .line 493
    .line 494
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 495
    .line 496
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 497
    .line 498
    .line 499
    move-result v5

    .line 500
    add-int/2addr v5, v8

    .line 501
    iget-object v9, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 502
    .line 503
    invoke-virtual {v9, v3, v8, v4, v5}, Landroid/view/View;->layout(IIII)V

    .line 504
    .line 505
    .line 506
    sub-int/2addr v3, v2

    .line 507
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 508
    .line 509
    add-int v8, v5, v1

    .line 510
    .line 511
    goto :goto_15

    .line 512
    :cond_1c
    move v3, v4

    .line 513
    :goto_15
    if-eqz v10, :cond_1d

    .line 514
    .line 515
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 516
    .line 517
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    check-cast v1, Lׅ/z12;

    .line 522
    .line 523
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 524
    .line 525
    add-int/2addr v8, v1

    .line 526
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 527
    .line 528
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 529
    .line 530
    .line 531
    move-result v1

    .line 532
    sub-int v1, v4, v1

    .line 533
    .line 534
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 535
    .line 536
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 537
    .line 538
    .line 539
    move-result v5

    .line 540
    add-int/2addr v5, v8

    .line 541
    iget-object v9, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 542
    .line 543
    invoke-virtual {v9, v1, v8, v4, v5}, Landroid/view/View;->layout(IIII)V

    .line 544
    .line 545
    .line 546
    sub-int v1, v4, v2

    .line 547
    .line 548
    goto :goto_16

    .line 549
    :cond_1d
    move v1, v4

    .line 550
    :goto_16
    if-eqz v15, :cond_1e

    .line 551
    .line 552
    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    .line 553
    .line 554
    .line 555
    move-result v1

    .line 556
    move v2, v1

    .line 557
    goto :goto_17

    .line 558
    :cond_1e
    move v2, v4

    .line 559
    :goto_17
    move/from16 v1, p3

    .line 560
    .line 561
    goto/16 :goto_1c

    .line 562
    .line 563
    :cond_1f
    if-eqz v15, :cond_20

    .line 564
    .line 565
    :goto_18
    const/4 v3, 0x0

    .line 566
    goto :goto_19

    .line 567
    :cond_20
    const/4 v1, 0x0

    .line 568
    goto :goto_18

    .line 569
    :goto_19
    aget v4, v11, v3

    .line 570
    .line 571
    sub-int/2addr v1, v4

    .line 572
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 573
    .line 574
    .line 575
    move-result v4

    .line 576
    add-int v4, v4, p3

    .line 577
    .line 578
    neg-int v1, v1

    .line 579
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 580
    .line 581
    .line 582
    move-result v1

    .line 583
    aput v1, v11, v3

    .line 584
    .line 585
    if-eqz v16, :cond_21

    .line 586
    .line 587
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 588
    .line 589
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 590
    .line 591
    .line 592
    move-result-object v1

    .line 593
    check-cast v1, Lׅ/z12;

    .line 594
    .line 595
    iget-object v3, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 596
    .line 597
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 598
    .line 599
    .line 600
    move-result v3

    .line 601
    add-int/2addr v3, v4

    .line 602
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 603
    .line 604
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 605
    .line 606
    .line 607
    move-result v5

    .line 608
    add-int/2addr v5, v8

    .line 609
    iget-object v9, v0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 610
    .line 611
    invoke-virtual {v9, v4, v8, v3, v5}, Landroid/view/View;->layout(IIII)V

    .line 612
    .line 613
    .line 614
    add-int/2addr v3, v2

    .line 615
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 616
    .line 617
    add-int v8, v5, v1

    .line 618
    .line 619
    goto :goto_1a

    .line 620
    :cond_21
    move v3, v4

    .line 621
    :goto_1a
    if-eqz v10, :cond_22

    .line 622
    .line 623
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 624
    .line 625
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 626
    .line 627
    .line 628
    move-result-object v1

    .line 629
    check-cast v1, Lׅ/z12;

    .line 630
    .line 631
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 632
    .line 633
    add-int/2addr v8, v1

    .line 634
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 635
    .line 636
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 637
    .line 638
    .line 639
    move-result v1

    .line 640
    add-int/2addr v1, v4

    .line 641
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 642
    .line 643
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 644
    .line 645
    .line 646
    move-result v5

    .line 647
    add-int/2addr v5, v8

    .line 648
    iget-object v9, v0, Lcom/google/android/material/appbar/MaterialToolbar;->x:Lׅ/g8;

    .line 649
    .line 650
    invoke-virtual {v9, v4, v8, v1, v5}, Landroid/view/View;->layout(IIII)V

    .line 651
    .line 652
    .line 653
    add-int/2addr v1, v2

    .line 654
    goto :goto_1b

    .line 655
    :cond_22
    move v1, v4

    .line 656
    :goto_1b
    if-eqz v15, :cond_23

    .line 657
    .line 658
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 659
    .line 660
    .line 661
    move-result v1

    .line 662
    move/from16 v2, p5

    .line 663
    .line 664
    goto :goto_1c

    .line 665
    :cond_23
    move/from16 v2, p5

    .line 666
    .line 667
    move v1, v4

    .line 668
    :goto_1c
    const/4 v3, 0x3

    .line 669
    iget-object v4, v0, Lcom/google/android/material/appbar/MaterialToolbar;->m:Ljava/util/ArrayList;

    .line 670
    .line 671
    invoke-virtual {v0, v3, v4}, Lcom/google/android/material/appbar/MaterialToolbar;->В(ILjava/util/ArrayList;)V

    .line 672
    .line 673
    .line 674
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 675
    .line 676
    .line 677
    move-result v3

    .line 678
    move v5, v1

    .line 679
    const/4 v1, 0x0

    .line 680
    :goto_1d
    if-ge v1, v3, :cond_24

    .line 681
    .line 682
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 683
    .line 684
    .line 685
    move-result-object v8

    .line 686
    check-cast v8, Landroid/view/View;

    .line 687
    .line 688
    invoke-virtual {v0, v8, v5, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->Р(Landroid/view/View;II[I)I

    .line 689
    .line 690
    .line 691
    move-result v5

    .line 692
    add-int/lit8 v1, v1, 0x1

    .line 693
    .line 694
    goto :goto_1d

    .line 695
    :cond_24
    const/4 v1, 0x5

    .line 696
    invoke-virtual {v0, v1, v4}, Lcom/google/android/material/appbar/MaterialToolbar;->В(ILjava/util/ArrayList;)V

    .line 697
    .line 698
    .line 699
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 700
    .line 701
    .line 702
    move-result v1

    .line 703
    move v3, v2

    .line 704
    const/4 v2, 0x0

    .line 705
    :goto_1e
    if-ge v2, v1, :cond_25

    .line 706
    .line 707
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 708
    .line 709
    .line 710
    move-result-object v8

    .line 711
    check-cast v8, Landroid/view/View;

    .line 712
    .line 713
    invoke-virtual {v0, v8, v3, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->P(Landroid/view/View;II[I)I

    .line 714
    .line 715
    .line 716
    move-result v3

    .line 717
    add-int/lit8 v2, v2, 0x1

    .line 718
    .line 719
    goto :goto_1e

    .line 720
    :cond_25
    const/4 v2, 0x1

    .line 721
    invoke-virtual {v0, v2, v4}, Lcom/google/android/material/appbar/MaterialToolbar;->В(ILjava/util/ArrayList;)V

    .line 722
    .line 723
    .line 724
    const/4 v1, 0x0

    .line 725
    aget v8, v11, v1

    .line 726
    .line 727
    aget v1, v11, v2

    .line 728
    .line 729
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 730
    .line 731
    .line 732
    move-result v2

    .line 733
    move v9, v1

    .line 734
    move v10, v8

    .line 735
    const/4 v1, 0x0

    .line 736
    const/4 v8, 0x0

    .line 737
    :goto_1f
    if-ge v1, v2, :cond_26

    .line 738
    .line 739
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 740
    .line 741
    .line 742
    move-result-object v13

    .line 743
    check-cast v13, Landroid/view/View;

    .line 744
    .line 745
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 746
    .line 747
    .line 748
    move-result-object v14

    .line 749
    check-cast v14, Lׅ/z12;

    .line 750
    .line 751
    iget v15, v14, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 752
    .line 753
    sub-int/2addr v15, v10

    .line 754
    iget v10, v14, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 755
    .line 756
    sub-int/2addr v10, v9

    .line 757
    const/4 v9, 0x0

    .line 758
    invoke-static {v9, v15}, Ljava/lang/Math;->max(II)I

    .line 759
    .line 760
    .line 761
    move-result v14

    .line 762
    invoke-static {v9, v10}, Ljava/lang/Math;->max(II)I

    .line 763
    .line 764
    .line 765
    move-result v16

    .line 766
    neg-int v15, v15

    .line 767
    invoke-static {v9, v15}, Ljava/lang/Math;->max(II)I

    .line 768
    .line 769
    .line 770
    move-result v15

    .line 771
    neg-int v10, v10

    .line 772
    invoke-static {v9, v10}, Ljava/lang/Math;->max(II)I

    .line 773
    .line 774
    .line 775
    move-result v10

    .line 776
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 777
    .line 778
    .line 779
    move-result v13

    .line 780
    add-int/2addr v13, v14

    .line 781
    add-int v13, v13, v16

    .line 782
    .line 783
    add-int/2addr v8, v13

    .line 784
    add-int/lit8 v1, v1, 0x1

    .line 785
    .line 786
    move v9, v10

    .line 787
    move v10, v15

    .line 788
    goto :goto_1f

    .line 789
    :cond_26
    const/4 v9, 0x0

    .line 790
    sub-int v1, v17, v6

    .line 791
    .line 792
    sub-int/2addr v1, v7

    .line 793
    div-int/lit8 v1, v1, 0x2

    .line 794
    .line 795
    add-int/2addr v1, v6

    .line 796
    div-int/lit8 v2, v8, 0x2

    .line 797
    .line 798
    sub-int/2addr v1, v2

    .line 799
    add-int/2addr v8, v1

    .line 800
    if-ge v1, v5, :cond_27

    .line 801
    .line 802
    goto :goto_20

    .line 803
    :cond_27
    if-le v8, v3, :cond_28

    .line 804
    .line 805
    sub-int/2addr v8, v3

    .line 806
    sub-int v5, v1, v8

    .line 807
    .line 808
    goto :goto_20

    .line 809
    :cond_28
    move v5, v1

    .line 810
    :goto_20
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 811
    .line 812
    .line 813
    move-result v1

    .line 814
    const/4 v2, 0x0

    .line 815
    :goto_21
    if-ge v2, v1, :cond_29

    .line 816
    .line 817
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 818
    .line 819
    .line 820
    move-result-object v3

    .line 821
    check-cast v3, Landroid/view/View;

    .line 822
    .line 823
    invoke-virtual {v0, v3, v5, v12, v11}, Lcom/google/android/material/appbar/MaterialToolbar;->Р(Landroid/view/View;II[I)I

    .line 824
    .line 825
    .line 826
    move-result v5

    .line 827
    add-int/lit8 v2, v2, 0x1

    .line 828
    .line 829
    goto :goto_21

    .line 830
    :cond_29
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 831
    .line 832
    .line 833
    return-void
.end method

.method public final р(Landroid/widget/TextView;Landroid/util/Pair;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    div-int/lit8 v0, v0, 0x2

    .line 10
    .line 11
    div-int/lit8 v2, v1, 0x2

    .line 12
    .line 13
    sub-int/2addr v0, v2

    .line 14
    add-int/2addr v1, v0

    .line 15
    iget-object v2, p2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Ljava/lang/Integer;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    sub-int/2addr v2, v0

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iget-object p2, p2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p2, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    sub-int p2, v1, p2

    .line 38
    .line 39
    invoke-static {p2, v3}, Ljava/lang/Math;->max(II)I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    invoke-static {v2, p2}, Ljava/lang/Math;->max(II)I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-lez p2, :cond_0

    .line 48
    .line 49
    add-int/2addr v0, p2

    .line 50
    sub-int/2addr v1, p2

    .line 51
    sub-int p2, v1, v0

    .line 52
    .line 53
    const/high16 v2, 0x40000000    # 2.0f

    .line 54
    .line 55
    invoke-static {p2, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeightAndState()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-virtual {p1, p2, v2}, Landroid/view/View;->measure(II)V

    .line 64
    .line 65
    .line 66
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    invoke-virtual {p1, v0, p2, v1, v2}, Landroid/view/View;->layout(IIII)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final с(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lׅ/g8;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {v1, v0, v2, v3}, Lׅ/g8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/widget/TextView;->setSingleLine()V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 28
    .line 29
    sget-object v2, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 32
    .line 33
    .line 34
    iget v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->O:I

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    iget-object v2, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 39
    .line 40
    invoke-virtual {v2, v0, v1}, Lׅ/g8;->setTextAppearance(Landroid/content/Context;I)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->i:Landroid/content/res/ColorStateList;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->H(Landroid/view/View;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_3

    .line 59
    .line 60
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/appbar/MaterialToolbar;->B(Landroid/view/View;Z)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 68
    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/MaterialToolbar;->H(Landroid/view/View;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->n:Ljava/util/ArrayList;

    .line 83
    .line 84
    iget-object v1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/appbar/MaterialToolbar;->A:Lׅ/g8;

    .line 90
    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 94
    .line 95
    .line 96
    :cond_4
    iput-object p1, p0, Lcom/google/android/material/appbar/MaterialToolbar;->g:Ljava/lang/CharSequence;

    .line 97
    .line 98
    return-void
.end method

.method public final у()Ljava/util/ArrayList;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/material/appbar/MaterialToolbar;->K()Lׅ/ot0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    iget-object v3, v1, Lׅ/ot0;->y:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Lׅ/ot0;->getItem(I)Landroid/view/MenuItem;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-object v0
.end method
