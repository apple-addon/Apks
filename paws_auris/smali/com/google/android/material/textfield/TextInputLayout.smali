.class public Lcom/google/android/material/textfield/TextInputLayout;
.super Landroid/widget/LinearLayout;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/textfield/TextInputLayout$SavedState;
    }
.end annotation


# instance fields
.field public final A:Landroid/widget/LinearLayout;

.field public A0:Landroid/animation/ValueAnimator;

.field public final B:Landroid/widget/FrameLayout;

.field public B0:Z

.field public final C:I

.field public C0:Z

.field public final D:I

.field public E:I

.field public F:I

.field public final G:Landroid/graphics/Rect;

.field public H:Ljava/lang/CharSequence;

.field public final I:Landroid/graphics/Rect;

.field public final J:Landroid/graphics/RectF;

.field public K:Landroid/widget/EditText;

.field public final L:Lcom/google/android/material/internal/CheckableImageButton;

.field public final M:Landroid/content/res/ColorStateList;

.field public final N:Z

.field public O:Z

.field public P:I

.field public final Q:Landroid/graphics/PorterDuff$Mode;

.field public final R:Z

.field public S:Landroid/graphics/drawable/ColorDrawable;

.field public T:I

.field public final U:Ljava/util/LinkedHashSet;

.field public V:I

.field public final W:Landroid/util/SparseArray;

.field public final a:Landroid/content/res/ColorStateList;

.field public final a0:Lcom/google/android/material/internal/CheckableImageButton;

.field public b:I

.field public final b0:Ljava/util/LinkedHashSet;

.field public c:Z

.field public final c0:Landroid/content/res/ColorStateList;

.field public d:Lׅ/g40;

.field public final d0:Z

.field public e:Lׅ/g40;

.field public final e0:Landroid/graphics/PorterDuff$Mode;

.field public final f:Landroid/content/res/ColorStateList;

.field public final f0:Z

.field public final g:Landroid/content/res/ColorStateList;

.field public g0:Landroid/graphics/drawable/ColorDrawable;

.field public final h:Ljava/lang/CharSequence;

.field public h0:I

.field public final i:Lׅ/g8;

.field public i0:Landroid/graphics/drawable/Drawable;

.field public final j:Ljava/lang/CharSequence;

.field public final j0:Lcom/google/android/material/internal/CheckableImageButton;

.field public final k:Lׅ/g8;

.field public final k0:Landroid/content/res/ColorStateList;

.field public final l:Z

.field public l0:Landroid/content/res/ColorStateList;

.field public m:Ljava/lang/CharSequence;

.field public final m0:Landroid/content/res/ColorStateList;

.field public n:Z

.field public final n0:I

.field public final o:I

.field public final o0:I

.field public final p:Z

.field public p0:I

.field public q:Lׅ/nq0;

.field public final q0:Landroid/content/res/ColorStateList;

.field public r:Lׅ/nq0;

.field public final r0:I

.field public final s:Lׅ/lu1;

.field public final s0:I

.field public final t:I

.field public final t0:I

.field public final u:I

.field public final u0:I

.field public v:I

.field public final v0:I

.field public w:I

.field public w0:Z

.field public final x:Landroid/widget/LinearLayout;

.field public final x0:Lׅ/zm;

.field public final y:Landroid/widget/FrameLayout;

.field public final y0:Z

.field public final z:I

.field public final z0:Z

.field public final О:I

.field public Р:I

.field public С:Ljava/lang/CharSequence;

.field public final о:Lׅ/g8;

.field public final р:Lׅ/sf0;

.field public с:Lׅ/g8;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    const v4, 0x7f010c89

    .line 6
    .line 7
    .line 8
    const v7, 0x7f0e09af

    .line 9
    .line 10
    .line 11
    move-object/from16 v1, p1

    .line 12
    .line 13
    invoke-static {v1, v2, v4, v7}, Lׅ/u31;->v(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1, v2, v4}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 18
    .line 19
    .line 20
    const/4 v8, -0x1

    .line 21
    iput v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->Р:I

    .line 22
    .line 23
    iput v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->P:I

    .line 24
    .line 25
    new-instance v9, Lׅ/sf0;

    .line 26
    .line 27
    invoke-direct {v9, v0}, Lׅ/sf0;-><init>(Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 28
    .line 29
    .line 30
    iput-object v9, v0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 31
    .line 32
    new-instance v1, Landroid/graphics/Rect;

    .line 33
    .line 34
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->G:Landroid/graphics/Rect;

    .line 38
    .line 39
    new-instance v1, Landroid/graphics/Rect;

    .line 40
    .line 41
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->I:Landroid/graphics/Rect;

    .line 45
    .line 46
    new-instance v1, Landroid/graphics/RectF;

    .line 47
    .line 48
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->J:Landroid/graphics/RectF;

    .line 52
    .line 53
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 54
    .line 55
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->U:Ljava/util/LinkedHashSet;

    .line 59
    .line 60
    const/4 v10, 0x0

    .line 61
    iput v10, v0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 62
    .line 63
    new-instance v11, Landroid/util/SparseArray;

    .line 64
    .line 65
    invoke-direct {v11}, Landroid/util/SparseArray;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object v11, v0, Lcom/google/android/material/textfield/TextInputLayout;->W:Landroid/util/SparseArray;

    .line 69
    .line 70
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 71
    .line 72
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->b0:Ljava/util/LinkedHashSet;

    .line 76
    .line 77
    new-instance v12, Lׅ/zm;

    .line 78
    .line 79
    invoke-direct {v12, v0}, Lׅ/zm;-><init>(Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 80
    .line 81
    .line 82
    iput-object v12, v0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 83
    .line 84
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const/4 v13, 0x1

    .line 89
    invoke-virtual {v0, v13}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v10}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v13}, Landroid/view/ViewGroup;->setAddStatesFromChildren(Z)V

    .line 96
    .line 97
    .line 98
    new-instance v3, Landroid/widget/FrameLayout;

    .line 99
    .line 100
    invoke-direct {v3, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 101
    .line 102
    .line 103
    iput-object v3, v0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 104
    .line 105
    invoke-virtual {v3, v13}, Landroid/view/ViewGroup;->setAddStatesFromChildren(Z)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 109
    .line 110
    .line 111
    new-instance v14, Landroid/widget/LinearLayout;

    .line 112
    .line 113
    invoke-direct {v14, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 114
    .line 115
    .line 116
    iput-object v14, v0, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    .line 117
    .line 118
    invoke-virtual {v14, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 119
    .line 120
    .line 121
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    .line 122
    .line 123
    const v6, 0x800003

    .line 124
    .line 125
    .line 126
    const/4 v15, -0x2

    .line 127
    invoke-direct {v5, v15, v8, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v14, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v3, v14}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 134
    .line 135
    .line 136
    new-instance v5, Landroid/widget/LinearLayout;

    .line 137
    .line 138
    invoke-direct {v5, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 139
    .line 140
    .line 141
    iput-object v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    .line 142
    .line 143
    invoke-virtual {v5, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 144
    .line 145
    .line 146
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    .line 147
    .line 148
    const v10, 0x800005

    .line 149
    .line 150
    .line 151
    invoke-direct {v6, v15, v8, v10}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v5, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 158
    .line 159
    .line 160
    new-instance v10, Landroid/widget/FrameLayout;

    .line 161
    .line 162
    invoke-direct {v10, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 163
    .line 164
    .line 165
    iput-object v10, v0, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    .line 166
    .line 167
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 168
    .line 169
    invoke-direct {v3, v15, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v10, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 173
    .line 174
    .line 175
    sget-object v3, Lׅ/u5;->В:Landroid/view/animation/LinearInterpolator;

    .line 176
    .line 177
    iput-object v3, v12, Lׅ/zm;->i:Landroid/animation/TimeInterpolator;

    .line 178
    .line 179
    invoke-virtual {v12}, Lׅ/zm;->X()V

    .line 180
    .line 181
    .line 182
    iput-object v3, v12, Lׅ/zm;->h:Landroid/animation/TimeInterpolator;

    .line 183
    .line 184
    invoke-virtual {v12}, Lׅ/zm;->X()V

    .line 185
    .line 186
    .line 187
    iget v3, v12, Lׅ/zm;->x:I

    .line 188
    .line 189
    const v6, 0x800033

    .line 190
    .line 191
    .line 192
    if-eq v3, v6, :cond_0

    .line 193
    .line 194
    iput v6, v12, Lׅ/zm;->x:I

    .line 195
    .line 196
    invoke-virtual {v12}, Lׅ/zm;->X()V

    .line 197
    .line 198
    .line 199
    :cond_0
    const/16 v3, 0x14

    .line 200
    .line 201
    const/16 v6, 0x12

    .line 202
    .line 203
    const/16 v15, 0x21

    .line 204
    .line 205
    const/16 v7, 0x26

    .line 206
    .line 207
    const/16 v8, 0x2a

    .line 208
    .line 209
    const/16 v13, 0x12

    .line 210
    .line 211
    filled-new-array {v3, v13, v15, v7, v8}, [I

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    move-object/from16 v16, v5

    .line 216
    .line 217
    const v5, 0x7f0e09af

    .line 218
    .line 219
    .line 220
    invoke-static {v1, v2, v4, v5}, Lׅ/uh;->x(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 221
    .line 222
    .line 223
    const/16 v17, 0x14

    .line 224
    .line 225
    sget-object v3, Lׅ/va1;->f:[I

    .line 226
    .line 227
    move-object/from16 v13, v16

    .line 228
    .line 229
    invoke-static/range {v1 .. v6}, Lׅ/uh;->P(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 230
    .line 231
    .line 232
    new-instance v6, Lׅ/ft0;

    .line 233
    .line 234
    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 235
    .line 236
    .line 237
    move-result-object v3

    .line 238
    invoke-direct {v6, v1, v3}, Lׅ/ft0;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 239
    .line 240
    .line 241
    const/16 v5, 0x29

    .line 242
    .line 243
    const/4 v7, 0x1

    .line 244
    invoke-virtual {v3, v5, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 245
    .line 246
    .line 247
    move-result v5

    .line 248
    iput-boolean v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 249
    .line 250
    const/4 v5, 0x4

    .line 251
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    invoke-virtual {v0, v5}, Lcom/google/android/material/textfield/TextInputLayout;->C(Ljava/lang/CharSequence;)V

    .line 256
    .line 257
    .line 258
    const/16 v5, 0x28

    .line 259
    .line 260
    invoke-virtual {v3, v5, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 261
    .line 262
    .line 263
    move-result v5

    .line 264
    iput-boolean v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->z0:Z

    .line 265
    .line 266
    const/16 v5, 0x23

    .line 267
    .line 268
    invoke-virtual {v3, v5, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 269
    .line 270
    .line 271
    move-result v5

    .line 272
    iput-boolean v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->y0:Z

    .line 273
    .line 274
    const/4 v5, 0x3

    .line 275
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    if-eqz v7, :cond_1

    .line 280
    .line 281
    const/4 v7, -0x1

    .line 282
    invoke-virtual {v3, v5, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 283
    .line 284
    .line 285
    move-result v15

    .line 286
    iput v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->Р:I

    .line 287
    .line 288
    iget-object v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 289
    .line 290
    if-eqz v5, :cond_2

    .line 291
    .line 292
    if-eq v15, v7, :cond_2

    .line 293
    .line 294
    invoke-virtual {v5, v15}, Landroid/widget/TextView;->setMinWidth(I)V

    .line 295
    .line 296
    .line 297
    goto :goto_0

    .line 298
    :cond_1
    const/4 v7, -0x1

    .line 299
    :cond_2
    :goto_0
    const/4 v5, 0x2

    .line 300
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 301
    .line 302
    .line 303
    move-result v15

    .line 304
    if-eqz v15, :cond_3

    .line 305
    .line 306
    invoke-virtual {v3, v5, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 307
    .line 308
    .line 309
    move-result v15

    .line 310
    iput v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->P:I

    .line 311
    .line 312
    iget-object v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 313
    .line 314
    if-eqz v5, :cond_3

    .line 315
    .line 316
    if-eq v15, v7, :cond_3

    .line 317
    .line 318
    invoke-virtual {v5, v15}, Landroid/widget/TextView;->setMaxWidth(I)V

    .line 319
    .line 320
    .line 321
    :cond_3
    const v5, 0x7f0e09af

    .line 322
    .line 323
    .line 324
    invoke-static {v1, v2, v4, v5}, Lׅ/lu1;->А(Landroid/content/Context;Landroid/util/AttributeSet;II)Lׅ/lu1;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    invoke-virtual {v2}, Lׅ/lu1;->В()Lׅ/lu1;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->s:Lׅ/lu1;

    .line 333
    .line 334
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    const v5, 0x7f0b0394

    .line 339
    .line 340
    .line 341
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 342
    .line 343
    .line 344
    move-result v4

    .line 345
    iput v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->t:I

    .line 346
    .line 347
    const/4 v4, 0x7

    .line 348
    const/4 v5, 0x0

    .line 349
    invoke-virtual {v3, v4, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 350
    .line 351
    .line 352
    move-result v4

    .line 353
    iput v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->v:I

    .line 354
    .line 355
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 356
    .line 357
    .line 358
    move-result-object v4

    .line 359
    const v5, 0x7f0b0395

    .line 360
    .line 361
    .line 362
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 363
    .line 364
    .line 365
    move-result v4

    .line 366
    const/16 v5, 0xe

    .line 367
    .line 368
    invoke-virtual {v3, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 369
    .line 370
    .line 371
    move-result v4

    .line 372
    iput v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->z:I

    .line 373
    .line 374
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 375
    .line 376
    .line 377
    move-result-object v5

    .line 378
    const v7, 0x7f0b0396

    .line 379
    .line 380
    .line 381
    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 382
    .line 383
    .line 384
    move-result v5

    .line 385
    const/16 v7, 0xf

    .line 386
    .line 387
    invoke-virtual {v3, v7, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 388
    .line 389
    .line 390
    move-result v5

    .line 391
    iput v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->D:I

    .line 392
    .line 393
    iput v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 394
    .line 395
    const/16 v4, 0xb

    .line 396
    .line 397
    const/high16 v5, -0x40800000    # -1.0f

    .line 398
    .line 399
    invoke-virtual {v3, v4, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 400
    .line 401
    .line 402
    move-result v4

    .line 403
    const/16 v7, 0xa

    .line 404
    .line 405
    invoke-virtual {v3, v7, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 406
    .line 407
    .line 408
    move-result v7

    .line 409
    const/16 v15, 0x8

    .line 410
    .line 411
    invoke-virtual {v3, v15, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 412
    .line 413
    .line 414
    move-result v8

    .line 415
    const/16 v15, 0x9

    .line 416
    .line 417
    invoke-virtual {v3, v15, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 418
    .line 419
    .line 420
    move-result v5

    .line 421
    invoke-virtual {v2}, Lׅ/lu1;->Х()Lׅ/lu1;

    .line 422
    .line 423
    .line 424
    move-result-object v2

    .line 425
    const/4 v15, 0x0

    .line 426
    cmpl-float v20, v4, v15

    .line 427
    .line 428
    if-ltz v20, :cond_4

    .line 429
    .line 430
    const/16 v20, 0x0

    .line 431
    .line 432
    new-instance v15, Lׅ/t0;

    .line 433
    .line 434
    invoke-direct {v15, v4}, Lׅ/t0;-><init>(F)V

    .line 435
    .line 436
    .line 437
    iput-object v15, v2, Lׅ/lu1;->х:Lׅ/fq;

    .line 438
    .line 439
    goto :goto_1

    .line 440
    :cond_4
    const/16 v20, 0x0

    .line 441
    .line 442
    :goto_1
    cmpl-float v4, v7, v20

    .line 443
    .line 444
    if-ltz v4, :cond_5

    .line 445
    .line 446
    new-instance v4, Lׅ/t0;

    .line 447
    .line 448
    invoke-direct {v4, v7}, Lׅ/t0;-><init>(F)V

    .line 449
    .line 450
    .line 451
    iput-object v4, v2, Lׅ/lu1;->Х:Lׅ/fq;

    .line 452
    .line 453
    :cond_5
    cmpl-float v4, v8, v20

    .line 454
    .line 455
    if-ltz v4, :cond_6

    .line 456
    .line 457
    new-instance v4, Lׅ/t0;

    .line 458
    .line 459
    invoke-direct {v4, v8}, Lׅ/t0;-><init>(F)V

    .line 460
    .line 461
    .line 462
    iput-object v4, v2, Lׅ/lu1;->X:Lׅ/fq;

    .line 463
    .line 464
    :cond_6
    cmpl-float v4, v5, v20

    .line 465
    .line 466
    if-ltz v4, :cond_7

    .line 467
    .line 468
    new-instance v4, Lׅ/t0;

    .line 469
    .line 470
    invoke-direct {v4, v5}, Lׅ/t0;-><init>(F)V

    .line 471
    .line 472
    .line 473
    iput-object v4, v2, Lׅ/lu1;->x:Lׅ/fq;

    .line 474
    .line 475
    :cond_7
    invoke-virtual {v2}, Lׅ/lu1;->В()Lׅ/lu1;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->s:Lׅ/lu1;

    .line 480
    .line 481
    const/4 v2, 0x5

    .line 482
    invoke-static {v1, v6, v2}, Lׅ/qq0;->a(Landroid/content/Context;Lׅ/ft0;I)Landroid/content/res/ColorStateList;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    const v4, 0x101009c

    .line 487
    .line 488
    .line 489
    const v5, 0x1010367

    .line 490
    .line 491
    .line 492
    const v7, 0x101009e

    .line 493
    .line 494
    .line 495
    const v8, -0x101009e

    .line 496
    .line 497
    .line 498
    if-eqz v2, :cond_9

    .line 499
    .line 500
    invoke-virtual {v2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 501
    .line 502
    .line 503
    move-result v15

    .line 504
    iput v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->r0:I

    .line 505
    .line 506
    iput v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 507
    .line 508
    invoke-virtual {v2}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 509
    .line 510
    .line 511
    move-result v21

    .line 512
    if-eqz v21, :cond_8

    .line 513
    .line 514
    filled-new-array {v8}, [I

    .line 515
    .line 516
    .line 517
    move-result-object v15

    .line 518
    const/4 v8, -0x1

    .line 519
    const v21, -0x101009e

    .line 520
    .line 521
    .line 522
    invoke-virtual {v2, v15, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 523
    .line 524
    .line 525
    move-result v15

    .line 526
    iput v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->s0:I

    .line 527
    .line 528
    filled-new-array {v4, v7}, [I

    .line 529
    .line 530
    .line 531
    move-result-object v15

    .line 532
    invoke-virtual {v2, v15, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 533
    .line 534
    .line 535
    move-result v15

    .line 536
    iput v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->t0:I

    .line 537
    .line 538
    filled-new-array {v5, v7}, [I

    .line 539
    .line 540
    .line 541
    move-result-object v15

    .line 542
    invoke-virtual {v2, v15, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 543
    .line 544
    .line 545
    move-result v2

    .line 546
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->u0:I

    .line 547
    .line 548
    :goto_2
    const/4 v2, 0x0

    .line 549
    :goto_3
    const/4 v8, 0x1

    .line 550
    goto :goto_4

    .line 551
    :cond_8
    const/4 v8, -0x1

    .line 552
    const v21, -0x101009e

    .line 553
    .line 554
    .line 555
    iput v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->t0:I

    .line 556
    .line 557
    const v2, 0x7f0a0257

    .line 558
    .line 559
    .line 560
    invoke-static {v1, v2}, Lׅ/v8;->А(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 561
    .line 562
    .line 563
    move-result-object v2

    .line 564
    filled-new-array/range {v21 .. v21}, [I

    .line 565
    .line 566
    .line 567
    move-result-object v15

    .line 568
    invoke-virtual {v2, v15, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 569
    .line 570
    .line 571
    move-result v15

    .line 572
    iput v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->s0:I

    .line 573
    .line 574
    filled-new-array {v5}, [I

    .line 575
    .line 576
    .line 577
    move-result-object v15

    .line 578
    invoke-virtual {v2, v15, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 579
    .line 580
    .line 581
    move-result v2

    .line 582
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->u0:I

    .line 583
    .line 584
    goto :goto_2

    .line 585
    :cond_9
    const/4 v2, 0x0

    .line 586
    const v21, -0x101009e

    .line 587
    .line 588
    .line 589
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 590
    .line 591
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->r0:I

    .line 592
    .line 593
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->s0:I

    .line 594
    .line 595
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->t0:I

    .line 596
    .line 597
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->u0:I

    .line 598
    .line 599
    goto :goto_3

    .line 600
    :goto_4
    invoke-virtual {v3, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 601
    .line 602
    .line 603
    move-result v15

    .line 604
    if-eqz v15, :cond_a

    .line 605
    .line 606
    invoke-virtual {v6, v8}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 607
    .line 608
    .line 609
    move-result-object v15

    .line 610
    iput-object v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->m0:Landroid/content/res/ColorStateList;

    .line 611
    .line 612
    iput-object v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 613
    .line 614
    :cond_a
    const/16 v8, 0xc

    .line 615
    .line 616
    invoke-static {v1, v6, v8}, Lׅ/qq0;->a(Landroid/content/Context;Lׅ/ft0;I)Landroid/content/res/ColorStateList;

    .line 617
    .line 618
    .line 619
    move-result-object v15

    .line 620
    invoke-virtual {v3, v8, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 621
    .line 622
    .line 623
    move-result v8

    .line 624
    iput v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    .line 625
    .line 626
    const v2, 0x7f0a026e

    .line 627
    .line 628
    .line 629
    invoke-static {v1, v2}, Lׅ/v8;->B(Landroid/content/Context;I)I

    .line 630
    .line 631
    .line 632
    move-result v2

    .line 633
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->n0:I

    .line 634
    .line 635
    const v2, 0x7f0a026f

    .line 636
    .line 637
    .line 638
    invoke-static {v1, v2}, Lׅ/v8;->B(Landroid/content/Context;I)I

    .line 639
    .line 640
    .line 641
    move-result v2

    .line 642
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->v0:I

    .line 643
    .line 644
    const v2, 0x7f0a0272

    .line 645
    .line 646
    .line 647
    invoke-static {v1, v2}, Lׅ/v8;->B(Landroid/content/Context;I)I

    .line 648
    .line 649
    .line 650
    move-result v2

    .line 651
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->o0:I

    .line 652
    .line 653
    if-eqz v15, :cond_d

    .line 654
    .line 655
    invoke-virtual {v15}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 656
    .line 657
    .line 658
    move-result v2

    .line 659
    if-eqz v2, :cond_b

    .line 660
    .line 661
    invoke-virtual {v15}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 662
    .line 663
    .line 664
    move-result v2

    .line 665
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->n0:I

    .line 666
    .line 667
    filled-new-array/range {v21 .. v21}, [I

    .line 668
    .line 669
    .line 670
    move-result-object v2

    .line 671
    const/4 v8, -0x1

    .line 672
    invoke-virtual {v15, v2, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 673
    .line 674
    .line 675
    move-result v2

    .line 676
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->v0:I

    .line 677
    .line 678
    filled-new-array {v5, v7}, [I

    .line 679
    .line 680
    .line 681
    move-result-object v2

    .line 682
    invoke-virtual {v15, v2, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 683
    .line 684
    .line 685
    move-result v2

    .line 686
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->o0:I

    .line 687
    .line 688
    filled-new-array {v4, v7}, [I

    .line 689
    .line 690
    .line 691
    move-result-object v2

    .line 692
    invoke-virtual {v15, v2, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 693
    .line 694
    .line 695
    move-result v2

    .line 696
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    .line 697
    .line 698
    goto :goto_5

    .line 699
    :cond_b
    iget v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    .line 700
    .line 701
    invoke-virtual {v15}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 702
    .line 703
    .line 704
    move-result v4

    .line 705
    if-eq v2, v4, :cond_c

    .line 706
    .line 707
    invoke-virtual {v15}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 708
    .line 709
    .line 710
    move-result v2

    .line 711
    iput v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    .line 712
    .line 713
    :cond_c
    :goto_5
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->q()V

    .line 714
    .line 715
    .line 716
    :cond_d
    const/16 v2, 0xd

    .line 717
    .line 718
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 719
    .line 720
    .line 721
    move-result v4

    .line 722
    if-eqz v4, :cond_e

    .line 723
    .line 724
    invoke-static {v1, v6, v2}, Lׅ/qq0;->a(Landroid/content/Context;Lׅ/ft0;I)Landroid/content/res/ColorStateList;

    .line 725
    .line 726
    .line 727
    move-result-object v2

    .line 728
    iget-object v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 729
    .line 730
    if-eq v4, v2, :cond_e

    .line 731
    .line 732
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 733
    .line 734
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->q()V

    .line 735
    .line 736
    .line 737
    :cond_e
    const/16 v2, 0x2a

    .line 738
    .line 739
    const/4 v8, -0x1

    .line 740
    invoke-virtual {v3, v2, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 741
    .line 742
    .line 743
    move-result v4

    .line 744
    const/16 v5, 0x13

    .line 745
    .line 746
    if-eq v4, v8, :cond_13

    .line 747
    .line 748
    const/4 v4, 0x0

    .line 749
    invoke-virtual {v3, v2, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 750
    .line 751
    .line 752
    move-result v2

    .line 753
    new-instance v4, Lׅ/j02;

    .line 754
    .line 755
    iget-object v7, v12, Lׅ/zm;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 756
    .line 757
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 758
    .line 759
    .line 760
    move-result-object v8

    .line 761
    invoke-direct {v4, v8, v2}, Lׅ/j02;-><init>(Landroid/content/Context;I)V

    .line 762
    .line 763
    .line 764
    iget-object v2, v4, Lׅ/j02;->у:Landroid/content/res/ColorStateList;

    .line 765
    .line 766
    if-eqz v2, :cond_f

    .line 767
    .line 768
    iput-object v2, v12, Lׅ/zm;->K:Landroid/content/res/ColorStateList;

    .line 769
    .line 770
    :cond_f
    iget v2, v4, Lׅ/j02;->К:F

    .line 771
    .line 772
    cmpl-float v8, v2, v20

    .line 773
    .line 774
    if-eqz v8, :cond_10

    .line 775
    .line 776
    iput v2, v12, Lׅ/zm;->у:F

    .line 777
    .line 778
    :cond_10
    iget-object v2, v4, Lׅ/j02;->В:Landroid/content/res/ColorStateList;

    .line 779
    .line 780
    if-eqz v2, :cond_11

    .line 781
    .line 782
    iput-object v2, v12, Lׅ/zm;->m:Landroid/content/res/ColorStateList;

    .line 783
    .line 784
    :cond_11
    iget v2, v4, Lׅ/j02;->х:F

    .line 785
    .line 786
    iput v2, v12, Lׅ/zm;->k:F

    .line 787
    .line 788
    iget v2, v4, Lׅ/j02;->Х:F

    .line 789
    .line 790
    iput v2, v12, Lׅ/zm;->l:F

    .line 791
    .line 792
    iget v2, v4, Lׅ/j02;->X:F

    .line 793
    .line 794
    iput v2, v12, Lׅ/zm;->j:F

    .line 795
    .line 796
    iget v2, v4, Lׅ/j02;->y:F

    .line 797
    .line 798
    iput v2, v12, Lׅ/zm;->n:F

    .line 799
    .line 800
    iget-object v2, v12, Lׅ/zm;->o:Lׅ/hj;

    .line 801
    .line 802
    if-eqz v2, :cond_12

    .line 803
    .line 804
    const/4 v8, 0x1

    .line 805
    iput-boolean v8, v2, Lׅ/hj;->A:Z

    .line 806
    .line 807
    :cond_12
    new-instance v2, Lׅ/hj;

    .line 808
    .line 809
    new-instance v8, Lׅ/c5;

    .line 810
    .line 811
    invoke-direct {v8, v5, v12}, Lׅ/c5;-><init>(ILjava/lang/Object;)V

    .line 812
    .line 813
    .line 814
    invoke-virtual {v4}, Lׅ/j02;->В()V

    .line 815
    .line 816
    .line 817
    iget-object v15, v4, Lׅ/j02;->H:Landroid/graphics/Typeface;

    .line 818
    .line 819
    invoke-direct {v2, v8, v15}, Lׅ/hj;-><init>(Lׅ/c5;Landroid/graphics/Typeface;)V

    .line 820
    .line 821
    .line 822
    iput-object v2, v12, Lׅ/zm;->o:Lׅ/hj;

    .line 823
    .line 824
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 825
    .line 826
    .line 827
    move-result-object v2

    .line 828
    iget-object v7, v12, Lׅ/zm;->o:Lׅ/hj;

    .line 829
    .line 830
    invoke-virtual {v4, v2, v7}, Lׅ/j02;->А(Landroid/content/Context;Lׅ/k02;)V

    .line 831
    .line 832
    .line 833
    invoke-virtual {v12}, Lׅ/zm;->X()V

    .line 834
    .line 835
    .line 836
    iget-object v2, v12, Lׅ/zm;->K:Landroid/content/res/ColorStateList;

    .line 837
    .line 838
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->m0:Landroid/content/res/ColorStateList;

    .line 839
    .line 840
    iget-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 841
    .line 842
    if-eqz v2, :cond_13

    .line 843
    .line 844
    const/4 v2, 0x0

    .line 845
    invoke-virtual {v0, v2, v2}, Lcom/google/android/material/textfield/TextInputLayout;->h(ZZ)V

    .line 846
    .line 847
    .line 848
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->g()V

    .line 849
    .line 850
    .line 851
    :goto_6
    const/16 v4, 0x21

    .line 852
    .line 853
    goto :goto_7

    .line 854
    :cond_13
    const/4 v2, 0x0

    .line 855
    goto :goto_6

    .line 856
    :goto_7
    invoke-virtual {v3, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 857
    .line 858
    .line 859
    move-result v4

    .line 860
    const/16 v7, 0x1c

    .line 861
    .line 862
    invoke-virtual {v3, v7}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 863
    .line 864
    .line 865
    move-result-object v7

    .line 866
    const/16 v8, 0x1d

    .line 867
    .line 868
    invoke-virtual {v3, v8, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 869
    .line 870
    .line 871
    move-result v8

    .line 872
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 873
    .line 874
    .line 875
    move-result-object v15

    .line 876
    invoke-static {v15}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 877
    .line 878
    .line 879
    move-result-object v15

    .line 880
    const v5, 0x7f04005e

    .line 881
    .line 882
    .line 883
    invoke-virtual {v15, v5, v13, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 884
    .line 885
    .line 886
    move-result-object v15

    .line 887
    check-cast v15, Lcom/google/android/material/internal/CheckableImageButton;

    .line 888
    .line 889
    iput-object v15, v0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 890
    .line 891
    const v5, 0x7f0d0807

    .line 892
    .line 893
    .line 894
    invoke-virtual {v15, v5}, Landroid/view/View;->setId(I)V

    .line 895
    .line 896
    .line 897
    const/16 v5, 0x8

    .line 898
    .line 899
    invoke-virtual {v15, v5}, Landroid/view/View;->setVisibility(I)V

    .line 900
    .line 901
    .line 902
    invoke-static {v1}, Lׅ/qq0;->v(Landroid/content/Context;)Z

    .line 903
    .line 904
    .line 905
    move-result v5

    .line 906
    if-eqz v5, :cond_14

    .line 907
    .line 908
    invoke-virtual {v15}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 909
    .line 910
    .line 911
    move-result-object v5

    .line 912
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 913
    .line 914
    invoke-virtual {v5, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 915
    .line 916
    .line 917
    :cond_14
    const/16 v2, 0x1e

    .line 918
    .line 919
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 920
    .line 921
    .line 922
    move-result v5

    .line 923
    if-eqz v5, :cond_16

    .line 924
    .line 925
    invoke-virtual {v6, v2}, Lׅ/ft0;->с(I)Landroid/graphics/drawable/Drawable;

    .line 926
    .line 927
    .line 928
    move-result-object v2

    .line 929
    invoke-virtual {v15, v2}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 930
    .line 931
    .line 932
    if-eqz v2, :cond_15

    .line 933
    .line 934
    iget-boolean v2, v9, Lׅ/sf0;->К:Z

    .line 935
    .line 936
    if-eqz v2, :cond_15

    .line 937
    .line 938
    const/4 v2, 0x1

    .line 939
    goto :goto_8

    .line 940
    :cond_15
    const/4 v2, 0x0

    .line 941
    :goto_8
    invoke-virtual {v0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->O(Z)V

    .line 942
    .line 943
    .line 944
    :cond_16
    const/16 v2, 0x1f

    .line 945
    .line 946
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 947
    .line 948
    .line 949
    move-result v5

    .line 950
    if-eqz v5, :cond_18

    .line 951
    .line 952
    invoke-static {v1, v6, v2}, Lׅ/qq0;->a(Landroid/content/Context;Lׅ/ft0;I)Landroid/content/res/ColorStateList;

    .line 953
    .line 954
    .line 955
    move-result-object v2

    .line 956
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->k0:Landroid/content/res/ColorStateList;

    .line 957
    .line 958
    invoke-virtual {v15}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 959
    .line 960
    .line 961
    move-result-object v5

    .line 962
    if-eqz v5, :cond_17

    .line 963
    .line 964
    invoke-static {v5}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 965
    .line 966
    .line 967
    move-result-object v5

    .line 968
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 969
    .line 970
    .line 971
    move-result-object v5

    .line 972
    invoke-virtual {v5, v2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 973
    .line 974
    .line 975
    :cond_17
    invoke-virtual {v15}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 976
    .line 977
    .line 978
    move-result-object v2

    .line 979
    if-eq v2, v5, :cond_18

    .line 980
    .line 981
    invoke-virtual {v15, v5}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 982
    .line 983
    .line 984
    :cond_18
    const/16 v2, 0x20

    .line 985
    .line 986
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 987
    .line 988
    .line 989
    move-result v5

    .line 990
    move/from16 v20, v5

    .line 991
    .line 992
    const/4 v5, 0x0

    .line 993
    if-eqz v20, :cond_1a

    .line 994
    .line 995
    move-object/from16 v20, v12

    .line 996
    .line 997
    const/4 v12, -0x1

    .line 998
    invoke-virtual {v3, v2, v12}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 999
    .line 1000
    .line 1001
    move-result v2

    .line 1002
    invoke-static {v2, v5}, Lׅ/g12;->у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v2

    .line 1006
    invoke-virtual {v15}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v12

    .line 1010
    if-eqz v12, :cond_19

    .line 1011
    .line 1012
    invoke-static {v12}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v12

    .line 1016
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v12

    .line 1020
    invoke-virtual {v12, v2}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 1021
    .line 1022
    .line 1023
    :cond_19
    invoke-virtual {v15}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v2

    .line 1027
    if-eq v2, v12, :cond_1b

    .line 1028
    .line 1029
    invoke-virtual {v15, v12}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1030
    .line 1031
    .line 1032
    goto :goto_9

    .line 1033
    :cond_1a
    move-object/from16 v20, v12

    .line 1034
    .line 1035
    :cond_1b
    :goto_9
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v2

    .line 1039
    const v12, 0x7f0801eb

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v2, v12}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v2

    .line 1046
    invoke-virtual {v15, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1047
    .line 1048
    .line 1049
    sget-object v2, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 1050
    .line 1051
    const/4 v2, 0x2

    .line 1052
    invoke-virtual {v15, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 1053
    .line 1054
    .line 1055
    const/4 v2, 0x0

    .line 1056
    invoke-virtual {v15, v2}, Landroid/view/View;->setClickable(Z)V

    .line 1057
    .line 1058
    .line 1059
    iput-boolean v2, v15, Lcom/google/android/material/internal/CheckableImageButton;->H:Z

    .line 1060
    .line 1061
    invoke-virtual {v15, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 1062
    .line 1063
    .line 1064
    const/16 v12, 0x26

    .line 1065
    .line 1066
    invoke-virtual {v3, v12, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1067
    .line 1068
    .line 1069
    move-result v12

    .line 1070
    const/16 v5, 0x25

    .line 1071
    .line 1072
    invoke-virtual {v3, v5, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 1073
    .line 1074
    .line 1075
    move-result v5

    .line 1076
    const/16 v2, 0x24

    .line 1077
    .line 1078
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v2

    .line 1082
    move-object/from16 v21, v7

    .line 1083
    .line 1084
    const/16 v7, 0x32

    .line 1085
    .line 1086
    move/from16 v22, v4

    .line 1087
    .line 1088
    const/4 v4, 0x0

    .line 1089
    invoke-virtual {v3, v7, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1090
    .line 1091
    .line 1092
    move-result v7

    .line 1093
    const/16 v4, 0x31

    .line 1094
    .line 1095
    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 1096
    .line 1097
    .line 1098
    move-result-object v4

    .line 1099
    move/from16 v23, v7

    .line 1100
    .line 1101
    const/16 v7, 0x35

    .line 1102
    .line 1103
    move-object/from16 v24, v4

    .line 1104
    .line 1105
    const/4 v4, 0x0

    .line 1106
    invoke-virtual {v3, v7, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1107
    .line 1108
    .line 1109
    move-result v7

    .line 1110
    const/16 v4, 0x34

    .line 1111
    .line 1112
    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v4

    .line 1116
    move/from16 v25, v7

    .line 1117
    .line 1118
    const/16 v7, 0x3f

    .line 1119
    .line 1120
    move-object/from16 v26, v4

    .line 1121
    .line 1122
    const/4 v4, 0x0

    .line 1123
    invoke-virtual {v3, v7, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1124
    .line 1125
    .line 1126
    move-result v7

    .line 1127
    const/16 v4, 0x3e

    .line 1128
    .line 1129
    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 1130
    .line 1131
    .line 1132
    move-result-object v4

    .line 1133
    move/from16 v27, v7

    .line 1134
    .line 1135
    const/16 v7, 0x10

    .line 1136
    .line 1137
    move-object/from16 v28, v4

    .line 1138
    .line 1139
    const/4 v4, 0x0

    .line 1140
    invoke-virtual {v3, v7, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 1141
    .line 1142
    .line 1143
    move-result v7

    .line 1144
    const/16 v4, 0x11

    .line 1145
    .line 1146
    move/from16 v29, v7

    .line 1147
    .line 1148
    const/4 v7, -0x1

    .line 1149
    invoke-virtual {v3, v4, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 1150
    .line 1151
    .line 1152
    move-result v4

    .line 1153
    iget v7, v0, Lcom/google/android/material/textfield/TextInputLayout;->О:I

    .line 1154
    .line 1155
    if-eq v7, v4, :cond_1e

    .line 1156
    .line 1157
    if-lez v4, :cond_1c

    .line 1158
    .line 1159
    iput v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->О:I

    .line 1160
    .line 1161
    goto :goto_a

    .line 1162
    :cond_1c
    const/4 v7, -0x1

    .line 1163
    iput v7, v0, Lcom/google/android/material/textfield/TextInputLayout;->О:I

    .line 1164
    .line 1165
    :goto_a
    iget-boolean v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->p:Z

    .line 1166
    .line 1167
    if-eqz v4, :cond_1e

    .line 1168
    .line 1169
    iget-object v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 1170
    .line 1171
    if-eqz v4, :cond_1e

    .line 1172
    .line 1173
    iget-object v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 1174
    .line 1175
    if-nez v4, :cond_1d

    .line 1176
    .line 1177
    const/4 v4, 0x0

    .line 1178
    goto :goto_b

    .line 1179
    :cond_1d
    invoke-virtual {v4}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v4

    .line 1183
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 1184
    .line 1185
    .line 1186
    move-result v4

    .line 1187
    :goto_b
    invoke-virtual {v0, v4}, Lcom/google/android/material/textfield/TextInputLayout;->b(I)V

    .line 1188
    .line 1189
    .line 1190
    :cond_1e
    const/4 v4, 0x0

    .line 1191
    const/16 v7, 0x14

    .line 1192
    .line 1193
    invoke-virtual {v3, v7, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1194
    .line 1195
    .line 1196
    move-result v7

    .line 1197
    iput v7, v0, Lcom/google/android/material/textfield/TextInputLayout;->C:I

    .line 1198
    .line 1199
    const/16 v7, 0x12

    .line 1200
    .line 1201
    invoke-virtual {v3, v7, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1202
    .line 1203
    .line 1204
    move-result v7

    .line 1205
    iput v7, v0, Lcom/google/android/material/textfield/TextInputLayout;->o:I

    .line 1206
    .line 1207
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v7

    .line 1211
    invoke-static {v7}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 1212
    .line 1213
    .line 1214
    move-result-object v7

    .line 1215
    move/from16 v18, v8

    .line 1216
    .line 1217
    const v8, 0x7f04005f

    .line 1218
    .line 1219
    .line 1220
    invoke-virtual {v7, v8, v14, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 1221
    .line 1222
    .line 1223
    move-result-object v7

    .line 1224
    check-cast v7, Lcom/google/android/material/internal/CheckableImageButton;

    .line 1225
    .line 1226
    iput-object v7, v0, Lcom/google/android/material/textfield/TextInputLayout;->L:Lcom/google/android/material/internal/CheckableImageButton;

    .line 1227
    .line 1228
    const/16 v8, 0x8

    .line 1229
    .line 1230
    invoke-virtual {v7, v8}, Landroid/view/View;->setVisibility(I)V

    .line 1231
    .line 1232
    .line 1233
    invoke-static {v1}, Lׅ/qq0;->v(Landroid/content/Context;)Z

    .line 1234
    .line 1235
    .line 1236
    move-result v8

    .line 1237
    if-eqz v8, :cond_1f

    .line 1238
    .line 1239
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v8

    .line 1243
    check-cast v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 1244
    .line 1245
    invoke-virtual {v8, v4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 1246
    .line 1247
    .line 1248
    :cond_1f
    const/4 v4, 0x0

    .line 1249
    invoke-virtual {v7, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1250
    .line 1251
    .line 1252
    invoke-static {v7}, Lcom/google/android/material/textfield/TextInputLayout;->С(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 1253
    .line 1254
    .line 1255
    invoke-virtual {v7, v4}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 1256
    .line 1257
    .line 1258
    invoke-static {v7}, Lcom/google/android/material/textfield/TextInputLayout;->С(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 1259
    .line 1260
    .line 1261
    const/16 v4, 0x3b

    .line 1262
    .line 1263
    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1264
    .line 1265
    .line 1266
    move-result v8

    .line 1267
    if-eqz v8, :cond_25

    .line 1268
    .line 1269
    invoke-virtual {v6, v4}, Lׅ/ft0;->с(I)Landroid/graphics/drawable/Drawable;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v4

    .line 1273
    invoke-virtual {v7, v4}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1274
    .line 1275
    .line 1276
    if-eqz v4, :cond_21

    .line 1277
    .line 1278
    iget-boolean v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->N:Z

    .line 1279
    .line 1280
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    .line 1281
    .line 1282
    move-object/from16 v19, v9

    .line 1283
    .line 1284
    iget-boolean v9, v0, Lcom/google/android/material/textfield/TextInputLayout;->R:Z

    .line 1285
    .line 1286
    move/from16 v30, v12

    .line 1287
    .line 1288
    iget-object v12, v0, Lcom/google/android/material/textfield/TextInputLayout;->Q:Landroid/graphics/PorterDuff$Mode;

    .line 1289
    .line 1290
    invoke-static {v7, v4, v8, v9, v12}, Lcom/google/android/material/textfield/TextInputLayout;->А(Lcom/google/android/material/internal/CheckableImageButton;ZLandroid/content/res/ColorStateList;ZLandroid/graphics/PorterDuff$Mode;)V

    .line 1291
    .line 1292
    .line 1293
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 1294
    .line 1295
    .line 1296
    move-result v4

    .line 1297
    if-nez v4, :cond_20

    .line 1298
    .line 1299
    goto :goto_c

    .line 1300
    :cond_20
    const/4 v4, 0x0

    .line 1301
    invoke-virtual {v7, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1302
    .line 1303
    .line 1304
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->j()V

    .line 1305
    .line 1306
    .line 1307
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->e()Z

    .line 1308
    .line 1309
    .line 1310
    :goto_c
    iget-object v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    .line 1311
    .line 1312
    invoke-virtual {v0, v7, v4}, Lcom/google/android/material/textfield/TextInputLayout;->Н(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 1313
    .line 1314
    .line 1315
    goto :goto_d

    .line 1316
    :cond_21
    move-object/from16 v19, v9

    .line 1317
    .line 1318
    move/from16 v30, v12

    .line 1319
    .line 1320
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 1321
    .line 1322
    .line 1323
    move-result v4

    .line 1324
    if-nez v4, :cond_22

    .line 1325
    .line 1326
    const/16 v8, 0x8

    .line 1327
    .line 1328
    invoke-virtual {v7, v8}, Landroid/view/View;->setVisibility(I)V

    .line 1329
    .line 1330
    .line 1331
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->j()V

    .line 1332
    .line 1333
    .line 1334
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->e()Z

    .line 1335
    .line 1336
    .line 1337
    :cond_22
    const/4 v4, 0x0

    .line 1338
    invoke-virtual {v7, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1339
    .line 1340
    .line 1341
    invoke-static {v7}, Lcom/google/android/material/textfield/TextInputLayout;->С(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 1342
    .line 1343
    .line 1344
    invoke-virtual {v7, v4}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 1345
    .line 1346
    .line 1347
    invoke-static {v7}, Lcom/google/android/material/textfield/TextInputLayout;->С(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 1348
    .line 1349
    .line 1350
    invoke-virtual {v7}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v8

    .line 1354
    if-eqz v8, :cond_23

    .line 1355
    .line 1356
    invoke-virtual {v7, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1357
    .line 1358
    .line 1359
    :cond_23
    :goto_d
    const/16 v4, 0x3a

    .line 1360
    .line 1361
    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1362
    .line 1363
    .line 1364
    move-result v8

    .line 1365
    if-eqz v8, :cond_24

    .line 1366
    .line 1367
    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v4

    .line 1371
    invoke-virtual {v7}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v8

    .line 1375
    if-eq v8, v4, :cond_24

    .line 1376
    .line 1377
    invoke-virtual {v7, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1378
    .line 1379
    .line 1380
    :cond_24
    const/16 v4, 0x39

    .line 1381
    .line 1382
    const/4 v8, 0x1

    .line 1383
    invoke-virtual {v3, v4, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 1384
    .line 1385
    .line 1386
    move-result v4

    .line 1387
    iget-boolean v8, v7, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 1388
    .line 1389
    if-eq v8, v4, :cond_26

    .line 1390
    .line 1391
    iput-boolean v4, v7, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 1392
    .line 1393
    const/4 v4, 0x0

    .line 1394
    invoke-virtual {v7, v4}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 1395
    .line 1396
    .line 1397
    goto :goto_e

    .line 1398
    :cond_25
    move-object/from16 v19, v9

    .line 1399
    .line 1400
    move/from16 v30, v12

    .line 1401
    .line 1402
    :cond_26
    :goto_e
    const/16 v4, 0x3c

    .line 1403
    .line 1404
    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1405
    .line 1406
    .line 1407
    move-result v8

    .line 1408
    if-eqz v8, :cond_27

    .line 1409
    .line 1410
    invoke-static {v1, v6, v4}, Lׅ/qq0;->a(Landroid/content/Context;Lׅ/ft0;I)Landroid/content/res/ColorStateList;

    .line 1411
    .line 1412
    .line 1413
    move-result-object v4

    .line 1414
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    .line 1415
    .line 1416
    if-eq v8, v4, :cond_27

    .line 1417
    .line 1418
    iput-object v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    .line 1419
    .line 1420
    const/4 v8, 0x1

    .line 1421
    iput-boolean v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->N:Z

    .line 1422
    .line 1423
    iget-boolean v9, v0, Lcom/google/android/material/textfield/TextInputLayout;->R:Z

    .line 1424
    .line 1425
    iget-object v12, v0, Lcom/google/android/material/textfield/TextInputLayout;->Q:Landroid/graphics/PorterDuff$Mode;

    .line 1426
    .line 1427
    invoke-static {v7, v8, v4, v9, v12}, Lcom/google/android/material/textfield/TextInputLayout;->А(Lcom/google/android/material/internal/CheckableImageButton;ZLandroid/content/res/ColorStateList;ZLandroid/graphics/PorterDuff$Mode;)V

    .line 1428
    .line 1429
    .line 1430
    :cond_27
    const/16 v4, 0x3d

    .line 1431
    .line 1432
    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1433
    .line 1434
    .line 1435
    move-result v8

    .line 1436
    if-eqz v8, :cond_28

    .line 1437
    .line 1438
    const/4 v8, -0x1

    .line 1439
    invoke-virtual {v3, v4, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 1440
    .line 1441
    .line 1442
    move-result v4

    .line 1443
    const/4 v8, 0x0

    .line 1444
    invoke-static {v4, v8}, Lׅ/g12;->у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v4

    .line 1448
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->Q:Landroid/graphics/PorterDuff$Mode;

    .line 1449
    .line 1450
    if-eq v8, v4, :cond_28

    .line 1451
    .line 1452
    iput-object v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->Q:Landroid/graphics/PorterDuff$Mode;

    .line 1453
    .line 1454
    const/4 v8, 0x1

    .line 1455
    iput-boolean v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->R:Z

    .line 1456
    .line 1457
    iget-boolean v9, v0, Lcom/google/android/material/textfield/TextInputLayout;->N:Z

    .line 1458
    .line 1459
    iget-object v12, v0, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    .line 1460
    .line 1461
    invoke-static {v7, v9, v12, v8, v4}, Lcom/google/android/material/textfield/TextInputLayout;->А(Lcom/google/android/material/internal/CheckableImageButton;ZLandroid/content/res/ColorStateList;ZLandroid/graphics/PorterDuff$Mode;)V

    .line 1462
    .line 1463
    .line 1464
    :cond_28
    const/4 v4, 0x6

    .line 1465
    const/4 v8, 0x0

    .line 1466
    invoke-virtual {v3, v4, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 1467
    .line 1468
    .line 1469
    move-result v4

    .line 1470
    iget v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 1471
    .line 1472
    if-ne v4, v8, :cond_29

    .line 1473
    .line 1474
    goto :goto_f

    .line 1475
    :cond_29
    iput v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 1476
    .line 1477
    iget-object v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 1478
    .line 1479
    if-eqz v4, :cond_2a

    .line 1480
    .line 1481
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->у()V

    .line 1482
    .line 1483
    .line 1484
    :cond_2a
    :goto_f
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v4

    .line 1488
    invoke-static {v4}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 1489
    .line 1490
    .line 1491
    move-result-object v4

    .line 1492
    const v8, 0x7f04005e

    .line 1493
    .line 1494
    .line 1495
    const/4 v9, 0x0

    .line 1496
    invoke-virtual {v4, v8, v10, v9}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 1497
    .line 1498
    .line 1499
    move-result-object v4

    .line 1500
    check-cast v4, Lcom/google/android/material/internal/CheckableImageButton;

    .line 1501
    .line 1502
    iput-object v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 1503
    .line 1504
    invoke-virtual {v10, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1505
    .line 1506
    .line 1507
    const/16 v8, 0x8

    .line 1508
    .line 1509
    invoke-virtual {v4, v8}, Landroid/view/View;->setVisibility(I)V

    .line 1510
    .line 1511
    .line 1512
    invoke-static {v1}, Lׅ/qq0;->v(Landroid/content/Context;)Z

    .line 1513
    .line 1514
    .line 1515
    move-result v8

    .line 1516
    if-eqz v8, :cond_2b

    .line 1517
    .line 1518
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v8

    .line 1522
    check-cast v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 1523
    .line 1524
    invoke-virtual {v8, v9}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 1525
    .line 1526
    .line 1527
    :cond_2b
    const/16 v8, 0x18

    .line 1528
    .line 1529
    invoke-virtual {v3, v8, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1530
    .line 1531
    .line 1532
    move-result v8

    .line 1533
    new-instance v12, Lׅ/jr;

    .line 1534
    .line 1535
    invoke-direct {v12, v0, v8, v9}, Lׅ/jr;-><init>(Lcom/google/android/material/textfield/TextInputLayout;II)V

    .line 1536
    .line 1537
    .line 1538
    const/4 v9, -0x1

    .line 1539
    invoke-virtual {v11, v9, v12}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 1540
    .line 1541
    .line 1542
    new-instance v9, Lׅ/jr;

    .line 1543
    .line 1544
    move-object/from16 p2, v2

    .line 1545
    .line 1546
    const/4 v2, 0x1

    .line 1547
    const/4 v12, 0x0

    .line 1548
    invoke-direct {v9, v0, v12, v2}, Lׅ/jr;-><init>(Lcom/google/android/material/textfield/TextInputLayout;II)V

    .line 1549
    .line 1550
    .line 1551
    invoke-virtual {v11, v12, v9}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 1552
    .line 1553
    .line 1554
    new-instance v9, Lׅ/c41;

    .line 1555
    .line 1556
    if-nez v8, :cond_2c

    .line 1557
    .line 1558
    const/16 v2, 0x2d

    .line 1559
    .line 1560
    invoke-virtual {v3, v2, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1561
    .line 1562
    .line 1563
    move-result v2

    .line 1564
    goto :goto_10

    .line 1565
    :cond_2c
    move v2, v8

    .line 1566
    :goto_10
    invoke-direct {v9, v0, v2}, Lׅ/c41;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 1567
    .line 1568
    .line 1569
    const/4 v2, 0x1

    .line 1570
    invoke-virtual {v11, v2, v9}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 1571
    .line 1572
    .line 1573
    new-instance v2, Lׅ/cm;

    .line 1574
    .line 1575
    invoke-direct {v2, v0, v8}, Lׅ/cm;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 1576
    .line 1577
    .line 1578
    const/4 v9, 0x2

    .line 1579
    invoke-virtual {v11, v9, v2}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 1580
    .line 1581
    .line 1582
    new-instance v2, Lׅ/jy;

    .line 1583
    .line 1584
    invoke-direct {v2, v0, v8}, Lׅ/jy;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 1585
    .line 1586
    .line 1587
    const/4 v8, 0x3

    .line 1588
    invoke-virtual {v11, v8, v2}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 1589
    .line 1590
    .line 1591
    const/16 v2, 0x19

    .line 1592
    .line 1593
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1594
    .line 1595
    .line 1596
    move-result v8

    .line 1597
    const/16 v9, 0x2e

    .line 1598
    .line 1599
    if-eqz v8, :cond_2f

    .line 1600
    .line 1601
    const/4 v8, 0x0

    .line 1602
    invoke-virtual {v3, v2, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 1603
    .line 1604
    .line 1605
    move-result v2

    .line 1606
    invoke-virtual {v0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->P(I)V

    .line 1607
    .line 1608
    .line 1609
    const/16 v2, 0x17

    .line 1610
    .line 1611
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1612
    .line 1613
    .line 1614
    move-result v8

    .line 1615
    if-eqz v8, :cond_2d

    .line 1616
    .line 1617
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 1618
    .line 1619
    .line 1620
    move-result-object v2

    .line 1621
    invoke-virtual {v0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->H(Ljava/lang/CharSequence;)V

    .line 1622
    .line 1623
    .line 1624
    :cond_2d
    const/16 v2, 0x16

    .line 1625
    .line 1626
    const/4 v8, 0x1

    .line 1627
    invoke-virtual {v3, v2, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 1628
    .line 1629
    .line 1630
    move-result v2

    .line 1631
    iget-boolean v8, v4, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 1632
    .line 1633
    if-eq v8, v2, :cond_2e

    .line 1634
    .line 1635
    iput-boolean v2, v4, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 1636
    .line 1637
    const/4 v2, 0x0

    .line 1638
    invoke-virtual {v4, v2}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 1639
    .line 1640
    .line 1641
    goto :goto_11

    .line 1642
    :cond_2e
    const/4 v2, 0x0

    .line 1643
    goto :goto_11

    .line 1644
    :cond_2f
    const/4 v2, 0x0

    .line 1645
    invoke-virtual {v3, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1646
    .line 1647
    .line 1648
    move-result v4

    .line 1649
    if-eqz v4, :cond_31

    .line 1650
    .line 1651
    invoke-virtual {v3, v9, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 1652
    .line 1653
    .line 1654
    move-result v4

    .line 1655
    invoke-virtual {v0, v4}, Lcom/google/android/material/textfield/TextInputLayout;->P(I)V

    .line 1656
    .line 1657
    .line 1658
    const/16 v2, 0x2c

    .line 1659
    .line 1660
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 1661
    .line 1662
    .line 1663
    move-result-object v2

    .line 1664
    invoke-virtual {v0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->H(Ljava/lang/CharSequence;)V

    .line 1665
    .line 1666
    .line 1667
    const/16 v2, 0x2f

    .line 1668
    .line 1669
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1670
    .line 1671
    .line 1672
    move-result v4

    .line 1673
    if-eqz v4, :cond_30

    .line 1674
    .line 1675
    invoke-static {v1, v6, v2}, Lׅ/qq0;->a(Landroid/content/Context;Lׅ/ft0;I)Landroid/content/res/ColorStateList;

    .line 1676
    .line 1677
    .line 1678
    move-result-object v2

    .line 1679
    iget-object v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 1680
    .line 1681
    if-eq v4, v2, :cond_30

    .line 1682
    .line 1683
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 1684
    .line 1685
    const/4 v8, 0x1

    .line 1686
    iput-boolean v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->d0:Z

    .line 1687
    .line 1688
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 1689
    .line 1690
    .line 1691
    :cond_30
    const/16 v2, 0x30

    .line 1692
    .line 1693
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1694
    .line 1695
    .line 1696
    move-result v4

    .line 1697
    if-eqz v4, :cond_31

    .line 1698
    .line 1699
    const/4 v8, -0x1

    .line 1700
    invoke-virtual {v3, v2, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 1701
    .line 1702
    .line 1703
    move-result v2

    .line 1704
    const/4 v4, 0x0

    .line 1705
    invoke-static {v2, v4}, Lׅ/g12;->у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 1706
    .line 1707
    .line 1708
    move-result-object v2

    .line 1709
    iget-object v4, v0, Lcom/google/android/material/textfield/TextInputLayout;->e0:Landroid/graphics/PorterDuff$Mode;

    .line 1710
    .line 1711
    if-eq v4, v2, :cond_31

    .line 1712
    .line 1713
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->e0:Landroid/graphics/PorterDuff$Mode;

    .line 1714
    .line 1715
    const/4 v8, 0x1

    .line 1716
    iput-boolean v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->f0:Z

    .line 1717
    .line 1718
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 1719
    .line 1720
    .line 1721
    :cond_31
    :goto_11
    invoke-virtual {v3, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1722
    .line 1723
    .line 1724
    move-result v2

    .line 1725
    const/16 v4, 0x1a

    .line 1726
    .line 1727
    if-nez v2, :cond_33

    .line 1728
    .line 1729
    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1730
    .line 1731
    .line 1732
    move-result v2

    .line 1733
    if-eqz v2, :cond_32

    .line 1734
    .line 1735
    invoke-static {v1, v6, v4}, Lׅ/qq0;->a(Landroid/content/Context;Lׅ/ft0;I)Landroid/content/res/ColorStateList;

    .line 1736
    .line 1737
    .line 1738
    move-result-object v2

    .line 1739
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 1740
    .line 1741
    if-eq v8, v2, :cond_32

    .line 1742
    .line 1743
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 1744
    .line 1745
    const/4 v8, 0x1

    .line 1746
    iput-boolean v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->d0:Z

    .line 1747
    .line 1748
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 1749
    .line 1750
    .line 1751
    :cond_32
    const/16 v2, 0x1b

    .line 1752
    .line 1753
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1754
    .line 1755
    .line 1756
    move-result v8

    .line 1757
    if-eqz v8, :cond_33

    .line 1758
    .line 1759
    const/4 v8, -0x1

    .line 1760
    invoke-virtual {v3, v2, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 1761
    .line 1762
    .line 1763
    move-result v2

    .line 1764
    const/4 v8, 0x0

    .line 1765
    invoke-static {v2, v8}, Lׅ/g12;->у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 1766
    .line 1767
    .line 1768
    move-result-object v2

    .line 1769
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->e0:Landroid/graphics/PorterDuff$Mode;

    .line 1770
    .line 1771
    if-eq v8, v2, :cond_33

    .line 1772
    .line 1773
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->e0:Landroid/graphics/PorterDuff$Mode;

    .line 1774
    .line 1775
    const/4 v8, 0x1

    .line 1776
    iput-boolean v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->f0:Z

    .line 1777
    .line 1778
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 1779
    .line 1780
    .line 1781
    :cond_33
    new-instance v2, Lׅ/g8;

    .line 1782
    .line 1783
    const/4 v8, 0x0

    .line 1784
    const/4 v9, 0x0

    .line 1785
    invoke-direct {v2, v1, v8, v9}, Lׅ/g8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 1786
    .line 1787
    .line 1788
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->i:Lׅ/g8;

    .line 1789
    .line 1790
    const v11, 0x7f0d080d

    .line 1791
    .line 1792
    .line 1793
    invoke-virtual {v2, v11}, Landroid/view/View;->setId(I)V

    .line 1794
    .line 1795
    .line 1796
    new-instance v11, Landroid/widget/FrameLayout$LayoutParams;

    .line 1797
    .line 1798
    const/4 v12, -0x2

    .line 1799
    invoke-direct {v11, v12, v12}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 1800
    .line 1801
    .line 1802
    invoke-virtual {v2, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1803
    .line 1804
    .line 1805
    const/4 v11, 0x1

    .line 1806
    invoke-virtual {v2, v11}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 1807
    .line 1808
    .line 1809
    invoke-virtual {v14, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1810
    .line 1811
    .line 1812
    invoke-virtual {v14, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1813
    .line 1814
    .line 1815
    new-instance v7, Lׅ/g8;

    .line 1816
    .line 1817
    invoke-direct {v7, v1, v8, v9}, Lׅ/g8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 1818
    .line 1819
    .line 1820
    iput-object v7, v0, Lcom/google/android/material/textfield/TextInputLayout;->k:Lׅ/g8;

    .line 1821
    .line 1822
    const v1, 0x7f0d080e

    .line 1823
    .line 1824
    .line 1825
    invoke-virtual {v7, v1}, Landroid/view/View;->setId(I)V

    .line 1826
    .line 1827
    .line 1828
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 1829
    .line 1830
    const/16 v8, 0x50

    .line 1831
    .line 1832
    const/4 v12, -0x2

    .line 1833
    invoke-direct {v1, v12, v12, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 1834
    .line 1835
    .line 1836
    invoke-virtual {v7, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1837
    .line 1838
    .line 1839
    const/4 v8, 0x1

    .line 1840
    invoke-virtual {v7, v8}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 1841
    .line 1842
    .line 1843
    invoke-virtual {v13, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1844
    .line 1845
    .line 1846
    invoke-virtual {v13, v15}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1847
    .line 1848
    .line 1849
    invoke-virtual {v13, v10}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1850
    .line 1851
    .line 1852
    invoke-virtual {v0, v5}, Lcom/google/android/material/textfield/TextInputLayout;->o(Z)V

    .line 1853
    .line 1854
    .line 1855
    move-object/from16 v1, p2

    .line 1856
    .line 1857
    invoke-virtual {v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->о(Ljava/lang/CharSequence;)V

    .line 1858
    .line 1859
    .line 1860
    move-object/from16 v1, v19

    .line 1861
    .line 1862
    move/from16 v5, v30

    .line 1863
    .line 1864
    iput v5, v1, Lׅ/sf0;->О:I

    .line 1865
    .line 1866
    iget-object v8, v1, Lׅ/sf0;->p:Lׅ/g8;

    .line 1867
    .line 1868
    if-eqz v8, :cond_34

    .line 1869
    .line 1870
    invoke-static {v8, v5}, Lׅ/l2;->s(Landroid/widget/TextView;I)V

    .line 1871
    .line 1872
    .line 1873
    :cond_34
    move/from16 v5, v18

    .line 1874
    .line 1875
    invoke-virtual {v0, v5}, Lcom/google/android/material/textfield/TextInputLayout;->О(Z)V

    .line 1876
    .line 1877
    .line 1878
    move/from16 v5, v22

    .line 1879
    .line 1880
    iput v5, v1, Lׅ/sf0;->H:I

    .line 1881
    .line 1882
    iget-object v8, v1, Lׅ/sf0;->K:Lׅ/g8;

    .line 1883
    .line 1884
    if-eqz v8, :cond_35

    .line 1885
    .line 1886
    iget-object v9, v1, Lׅ/sf0;->B:Lcom/google/android/material/textfield/TextInputLayout;

    .line 1887
    .line 1888
    invoke-virtual {v9, v8, v5}, Lcom/google/android/material/textfield/TextInputLayout;->a(Lׅ/g8;I)V

    .line 1889
    .line 1890
    .line 1891
    :cond_35
    move-object/from16 v5, v21

    .line 1892
    .line 1893
    iput-object v5, v1, Lׅ/sf0;->Н:Ljava/lang/CharSequence;

    .line 1894
    .line 1895
    iget-object v8, v1, Lׅ/sf0;->K:Lׅ/g8;

    .line 1896
    .line 1897
    if-eqz v8, :cond_36

    .line 1898
    .line 1899
    invoke-virtual {v8, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1900
    .line 1901
    .line 1902
    :cond_36
    move-object/from16 v5, v24

    .line 1903
    .line 1904
    invoke-virtual {v0, v5}, Lcom/google/android/material/textfield/TextInputLayout;->c(Ljava/lang/CharSequence;)V

    .line 1905
    .line 1906
    .line 1907
    move/from16 v5, v23

    .line 1908
    .line 1909
    iput v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->b:I

    .line 1910
    .line 1911
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 1912
    .line 1913
    if-eqz v8, :cond_37

    .line 1914
    .line 1915
    invoke-static {v8, v5}, Lׅ/l2;->s(Landroid/widget/TextView;I)V

    .line 1916
    .line 1917
    .line 1918
    :cond_37
    invoke-static/range {v26 .. v26}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1919
    .line 1920
    .line 1921
    move-result v5

    .line 1922
    if-eqz v5, :cond_38

    .line 1923
    .line 1924
    const/4 v5, 0x0

    .line 1925
    goto :goto_12

    .line 1926
    :cond_38
    move-object/from16 v5, v26

    .line 1927
    .line 1928
    :goto_12
    iput-object v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->h:Ljava/lang/CharSequence;

    .line 1929
    .line 1930
    move-object/from16 v5, v26

    .line 1931
    .line 1932
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1933
    .line 1934
    .line 1935
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->k()V

    .line 1936
    .line 1937
    .line 1938
    move/from16 v5, v25

    .line 1939
    .line 1940
    invoke-static {v2, v5}, Lׅ/l2;->s(Landroid/widget/TextView;I)V

    .line 1941
    .line 1942
    .line 1943
    invoke-static/range {v28 .. v28}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1944
    .line 1945
    .line 1946
    move-result v5

    .line 1947
    if-eqz v5, :cond_39

    .line 1948
    .line 1949
    const/4 v5, 0x0

    .line 1950
    goto :goto_13

    .line 1951
    :cond_39
    move-object/from16 v5, v28

    .line 1952
    .line 1953
    :goto_13
    iput-object v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->j:Ljava/lang/CharSequence;

    .line 1954
    .line 1955
    move-object/from16 v5, v28

    .line 1956
    .line 1957
    invoke-virtual {v7, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1958
    .line 1959
    .line 1960
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->n()V

    .line 1961
    .line 1962
    .line 1963
    move/from16 v5, v27

    .line 1964
    .line 1965
    invoke-static {v7, v5}, Lׅ/l2;->s(Landroid/widget/TextView;I)V

    .line 1966
    .line 1967
    .line 1968
    const/16 v5, 0x22

    .line 1969
    .line 1970
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1971
    .line 1972
    .line 1973
    move-result v8

    .line 1974
    if-eqz v8, :cond_3a

    .line 1975
    .line 1976
    invoke-virtual {v6, v5}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 1977
    .line 1978
    .line 1979
    move-result-object v5

    .line 1980
    iput-object v5, v1, Lׅ/sf0;->Р:Landroid/content/res/ColorStateList;

    .line 1981
    .line 1982
    iget-object v8, v1, Lׅ/sf0;->K:Lׅ/g8;

    .line 1983
    .line 1984
    if-eqz v8, :cond_3a

    .line 1985
    .line 1986
    if-eqz v5, :cond_3a

    .line 1987
    .line 1988
    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 1989
    .line 1990
    .line 1991
    :cond_3a
    const/16 v5, 0x27

    .line 1992
    .line 1993
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1994
    .line 1995
    .line 1996
    move-result v8

    .line 1997
    if-eqz v8, :cond_3b

    .line 1998
    .line 1999
    invoke-virtual {v6, v5}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 2000
    .line 2001
    .line 2002
    move-result-object v5

    .line 2003
    iput-object v5, v1, Lׅ/sf0;->O:Landroid/content/res/ColorStateList;

    .line 2004
    .line 2005
    iget-object v8, v1, Lׅ/sf0;->p:Lׅ/g8;

    .line 2006
    .line 2007
    if-eqz v8, :cond_3b

    .line 2008
    .line 2009
    if-eqz v5, :cond_3b

    .line 2010
    .line 2011
    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 2012
    .line 2013
    .line 2014
    :cond_3b
    const/16 v5, 0x2b

    .line 2015
    .line 2016
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 2017
    .line 2018
    .line 2019
    move-result v8

    .line 2020
    if-eqz v8, :cond_3d

    .line 2021
    .line 2022
    invoke-virtual {v6, v5}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 2023
    .line 2024
    .line 2025
    move-result-object v5

    .line 2026
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->m0:Landroid/content/res/ColorStateList;

    .line 2027
    .line 2028
    if-eq v8, v5, :cond_3d

    .line 2029
    .line 2030
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 2031
    .line 2032
    if-nez v8, :cond_3c

    .line 2033
    .line 2034
    move-object/from16 v8, v20

    .line 2035
    .line 2036
    invoke-virtual {v8, v5}, Lׅ/zm;->x(Landroid/content/res/ColorStateList;)V

    .line 2037
    .line 2038
    .line 2039
    :cond_3c
    iput-object v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->m0:Landroid/content/res/ColorStateList;

    .line 2040
    .line 2041
    iget-object v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2042
    .line 2043
    if-eqz v5, :cond_3d

    .line 2044
    .line 2045
    const/4 v8, 0x0

    .line 2046
    invoke-virtual {v0, v8, v8}, Lcom/google/android/material/textfield/TextInputLayout;->h(ZZ)V

    .line 2047
    .line 2048
    .line 2049
    :cond_3d
    const/16 v5, 0x15

    .line 2050
    .line 2051
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 2052
    .line 2053
    .line 2054
    move-result v8

    .line 2055
    if-eqz v8, :cond_3e

    .line 2056
    .line 2057
    invoke-virtual {v6, v5}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 2058
    .line 2059
    .line 2060
    move-result-object v5

    .line 2061
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->f:Landroid/content/res/ColorStateList;

    .line 2062
    .line 2063
    if-eq v8, v5, :cond_3e

    .line 2064
    .line 2065
    iput-object v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->f:Landroid/content/res/ColorStateList;

    .line 2066
    .line 2067
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->d()V

    .line 2068
    .line 2069
    .line 2070
    :cond_3e
    const/16 v5, 0x13

    .line 2071
    .line 2072
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 2073
    .line 2074
    .line 2075
    move-result v8

    .line 2076
    if-eqz v8, :cond_3f

    .line 2077
    .line 2078
    invoke-virtual {v6, v5}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 2079
    .line 2080
    .line 2081
    move-result-object v5

    .line 2082
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->g:Landroid/content/res/ColorStateList;

    .line 2083
    .line 2084
    if-eq v8, v5, :cond_3f

    .line 2085
    .line 2086
    iput-object v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->g:Landroid/content/res/ColorStateList;

    .line 2087
    .line 2088
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->d()V

    .line 2089
    .line 2090
    .line 2091
    :cond_3f
    const/16 v5, 0x33

    .line 2092
    .line 2093
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 2094
    .line 2095
    .line 2096
    move-result v8

    .line 2097
    if-eqz v8, :cond_40

    .line 2098
    .line 2099
    invoke-virtual {v6, v5}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 2100
    .line 2101
    .line 2102
    move-result-object v5

    .line 2103
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->a:Landroid/content/res/ColorStateList;

    .line 2104
    .line 2105
    if-eq v8, v5, :cond_40

    .line 2106
    .line 2107
    iput-object v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->a:Landroid/content/res/ColorStateList;

    .line 2108
    .line 2109
    iget-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 2110
    .line 2111
    if-eqz v8, :cond_40

    .line 2112
    .line 2113
    if-eqz v5, :cond_40

    .line 2114
    .line 2115
    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 2116
    .line 2117
    .line 2118
    :cond_40
    const/16 v5, 0x36

    .line 2119
    .line 2120
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 2121
    .line 2122
    .line 2123
    move-result v8

    .line 2124
    if-eqz v8, :cond_41

    .line 2125
    .line 2126
    invoke-virtual {v6, v5}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 2127
    .line 2128
    .line 2129
    move-result-object v5

    .line 2130
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 2131
    .line 2132
    .line 2133
    :cond_41
    const/16 v2, 0x40

    .line 2134
    .line 2135
    invoke-virtual {v3, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 2136
    .line 2137
    .line 2138
    move-result v5

    .line 2139
    if-eqz v5, :cond_42

    .line 2140
    .line 2141
    invoke-virtual {v6, v2}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 2142
    .line 2143
    .line 2144
    move-result-object v2

    .line 2145
    invoke-virtual {v7, v2}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 2146
    .line 2147
    .line 2148
    :cond_42
    iget-boolean v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->p:Z

    .line 2149
    .line 2150
    move/from16 v5, v29

    .line 2151
    .line 2152
    if-eq v2, v5, :cond_46

    .line 2153
    .line 2154
    if-eqz v5, :cond_45

    .line 2155
    .line 2156
    new-instance v2, Lׅ/g8;

    .line 2157
    .line 2158
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2159
    .line 2160
    .line 2161
    move-result-object v7

    .line 2162
    const/4 v8, 0x0

    .line 2163
    const/4 v9, 0x0

    .line 2164
    invoke-direct {v2, v7, v8, v9}, Lׅ/g8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2165
    .line 2166
    .line 2167
    iput-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 2168
    .line 2169
    const v7, 0x7f0d0809

    .line 2170
    .line 2171
    .line 2172
    invoke-virtual {v2, v7}, Landroid/view/View;->setId(I)V

    .line 2173
    .line 2174
    .line 2175
    iget-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 2176
    .line 2177
    const/4 v8, 0x1

    .line 2178
    invoke-virtual {v2, v8}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 2179
    .line 2180
    .line 2181
    iget-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 2182
    .line 2183
    const/4 v9, 0x2

    .line 2184
    invoke-virtual {v1, v2, v9}, Lׅ/sf0;->В(Lׅ/g8;I)V

    .line 2185
    .line 2186
    .line 2187
    iget-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 2188
    .line 2189
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2190
    .line 2191
    .line 2192
    move-result-object v1

    .line 2193
    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 2194
    .line 2195
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2196
    .line 2197
    .line 2198
    move-result-object v2

    .line 2199
    const v7, 0x7f0b0397

    .line 2200
    .line 2201
    .line 2202
    invoke-virtual {v2, v7}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 2203
    .line 2204
    .line 2205
    move-result v2

    .line 2206
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 2207
    .line 2208
    .line 2209
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->d()V

    .line 2210
    .line 2211
    .line 2212
    iget-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 2213
    .line 2214
    if-eqz v1, :cond_44

    .line 2215
    .line 2216
    iget-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2217
    .line 2218
    if-nez v1, :cond_43

    .line 2219
    .line 2220
    const/4 v1, 0x0

    .line 2221
    goto :goto_14

    .line 2222
    :cond_43
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2223
    .line 2224
    .line 2225
    move-result-object v1

    .line 2226
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 2227
    .line 2228
    .line 2229
    move-result v1

    .line 2230
    :goto_14
    invoke-virtual {v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->b(I)V

    .line 2231
    .line 2232
    .line 2233
    :cond_44
    const/4 v9, 0x2

    .line 2234
    goto :goto_15

    .line 2235
    :cond_45
    iget-object v2, v0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 2236
    .line 2237
    const/4 v9, 0x2

    .line 2238
    invoke-virtual {v1, v2, v9}, Lׅ/sf0;->x(Lׅ/g8;I)V

    .line 2239
    .line 2240
    .line 2241
    const/4 v8, 0x0

    .line 2242
    iput-object v8, v0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 2243
    .line 2244
    :goto_15
    iput-boolean v5, v0, Lcom/google/android/material/textfield/TextInputLayout;->p:Z

    .line 2245
    .line 2246
    :goto_16
    const/4 v2, 0x0

    .line 2247
    const/4 v8, 0x1

    .line 2248
    goto :goto_17

    .line 2249
    :cond_46
    const/4 v9, 0x2

    .line 2250
    goto :goto_16

    .line 2251
    :goto_17
    invoke-virtual {v3, v2, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 2252
    .line 2253
    .line 2254
    move-result v1

    .line 2255
    invoke-virtual {v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->setEnabled(Z)V

    .line 2256
    .line 2257
    .line 2258
    invoke-virtual {v6}, Lׅ/ft0;->t()V

    .line 2259
    .line 2260
    .line 2261
    invoke-virtual {v0, v9}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 2262
    .line 2263
    .line 2264
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2265
    .line 2266
    if-lt v1, v4, :cond_47

    .line 2267
    .line 2268
    if-lt v1, v4, :cond_47

    .line 2269
    .line 2270
    invoke-static {v0, v8}, Lׅ/n72;->B(Landroid/view/View;I)V

    .line 2271
    .line 2272
    .line 2273
    :cond_47
    return-void
.end method

.method public static K(Landroid/view/ViewGroup;Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    check-cast v2, Landroid/view/ViewGroup;

    .line 20
    .line 21
    invoke-static {v2, p1}, Lcom/google/android/material/textfield/TextInputLayout;->K(Landroid/view/ViewGroup;Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-void
.end method

.method public static А(Lcom/google/android/material/internal/CheckableImageButton;ZLandroid/content/res/ColorStateList;ZLandroid/graphics/PorterDuff$Mode;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    if-eqz p3, :cond_2

    .line 10
    .line 11
    :cond_0
    invoke-static {v0}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    if-eqz p3, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0, p4}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eq p1, v0, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 36
    .line 37
    .line 38
    :cond_3
    return-void
.end method

.method public static С(Lcom/google/android/material/internal/CheckableImageButton;)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->hasOnClickListeners()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 11
    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/google/android/material/internal/CheckableImageButton;->H:Z

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, v1}, Landroid/view/View;->setLongClickable(Z)V

    .line 17
    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x2

    .line 24
    :goto_0
    invoke-virtual {p0, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final A()I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 8
    .line 9
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 10
    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq v2, v3, :cond_2

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    if-eq v2, v3, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    invoke-virtual {v0}, Lׅ/zm;->А()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/high16 v1, 0x40000000    # 2.0f

    .line 25
    .line 26
    div-float/2addr v0, v1

    .line 27
    :goto_0
    float-to-int v0, v0

    .line 28
    return v0

    .line 29
    :cond_2
    invoke-virtual {v0}, Lׅ/zm;->А()F

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    goto :goto_0
.end method

.method public final B()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->f0:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->e0:Landroid/graphics/PorterDuff$Mode;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->d0:Z

    .line 8
    .line 9
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    invoke-static {v2, v3, v4, v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->А(Lcom/google/android/material/internal/CheckableImageButton;ZLandroid/content/res/ColorStateList;ZLandroid/graphics/PorterDuff$Mode;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final C(Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->m:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-static {p1, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_3

    .line 12
    .line 13
    iput-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->m:Ljava/lang/CharSequence;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object v1, v0, Lׅ/zm;->C:Ljava/lang/CharSequence;

    .line 20
    .line 21
    invoke-static {v1, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    :cond_0
    iput-object p1, v0, Lׅ/zm;->C:Ljava/lang/CharSequence;

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iput-object p1, v0, Lׅ/zm;->С:Ljava/lang/CharSequence;

    .line 31
    .line 32
    iget-object v1, v0, Lׅ/zm;->с:Landroid/graphics/Bitmap;

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 37
    .line 38
    .line 39
    iput-object p1, v0, Lׅ/zm;->с:Landroid/graphics/Bitmap;

    .line 40
    .line 41
    :cond_1
    invoke-virtual {v0}, Lׅ/zm;->X()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-boolean p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 45
    .line 46
    if-nez p1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->К()V

    .line 49
    .line 50
    .line 51
    :cond_3
    const/16 p1, 0x800

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 54
    .line 55
    .line 56
    :cond_4
    return-void
.end method

.method public final H(Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eq v1, p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final O(Z)V
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/16 v2, 0x8

    .line 9
    .line 10
    :goto_0
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 11
    .line 12
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    :goto_1
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 25
    .line 26
    .line 27
    iget p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->e()Z

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final P(I)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 2
    .line 3
    iput p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->b0:Ljava/util/LinkedHashSet;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_3

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lׅ/zl;

    .line 22
    .line 23
    iget v3, v2, Lׅ/zl;->В:I

    .line 24
    .line 25
    packed-switch v3, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 29
    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    if-ne v0, v4, :cond_0

    .line 34
    .line 35
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 40
    .line 41
    .line 42
    new-instance v4, Lׅ/kk2;

    .line 43
    .line 44
    const/16 v5, 0xf

    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    invoke-direct {v4, v2, v3, v5, v6}, Lׅ/kk2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v4}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :pswitch_0
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 55
    .line 56
    check-cast v3, Landroid/widget/AutoCompleteTextView;

    .line 57
    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    const/4 v4, 0x3

    .line 61
    if-ne v0, v4, :cond_0

    .line 62
    .line 63
    new-instance v4, Lׅ/kk2;

    .line 64
    .line 65
    const/16 v5, 0xa

    .line 66
    .line 67
    const/4 v6, 0x0

    .line 68
    invoke-direct {v4, v2, v3, v5, v6}, Lׅ/kk2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3, v4}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Landroid/view/View;->getOnFocusChangeListener()Landroid/view/View$OnFocusChangeListener;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    iget-object v2, v2, Lׅ/zl;->B:Lׅ/x00;

    .line 79
    .line 80
    check-cast v2, Lׅ/jy;

    .line 81
    .line 82
    iget-object v2, v2, Lׅ/jy;->Х:Lׅ/xl;

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    if-ne v4, v2, :cond_1

    .line 86
    .line 87
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v5}, Landroid/widget/AutoCompleteTextView;->setOnDismissListener(Landroid/widget/AutoCompleteTextView$OnDismissListener;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :pswitch_1
    iget-object v3, v2, Lׅ/zl;->B:Lׅ/x00;

    .line 98
    .line 99
    check-cast v3, Lׅ/cm;

    .line 100
    .line 101
    iget-object v4, v3, Lׅ/x00;->А:Lcom/google/android/material/internal/CheckableImageButton;

    .line 102
    .line 103
    iget-object v3, v3, Lׅ/cm;->Х:Lׅ/xl;

    .line 104
    .line 105
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 106
    .line 107
    if-eqz v5, :cond_0

    .line 108
    .line 109
    const/4 v6, 0x2

    .line 110
    if-ne v0, v6, :cond_0

    .line 111
    .line 112
    new-instance v6, Lׅ/kk2;

    .line 113
    .line 114
    const/4 v7, 0x7

    .line 115
    const/4 v8, 0x0

    .line 116
    invoke-direct {v6, v2, v5, v7, v8}, Lׅ/kk2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v5, v6}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5}, Landroid/view/View;->getOnFocusChangeListener()Landroid/view/View$OnFocusChangeListener;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    const/4 v6, 0x0

    .line 127
    if-ne v2, v3, :cond_2

    .line 128
    .line 129
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 130
    .line 131
    .line 132
    :cond_2
    invoke-virtual {v4}, Landroid/view/View;->getOnFocusChangeListener()Landroid/view/View$OnFocusChangeListener;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    if-ne v2, v3, :cond_0

    .line 137
    .line 138
    invoke-virtual {v4, v6}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 139
    .line 140
    .line 141
    goto/16 :goto_0

    .line 142
    .line 143
    :cond_3
    if-eqz p1, :cond_4

    .line 144
    .line 145
    const/4 v0, 0x1

    .line 146
    goto :goto_1

    .line 147
    :cond_4
    const/4 v0, 0x0

    .line 148
    :goto_1
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->р(Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->Х()Lׅ/x00;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 156
    .line 157
    invoke-virtual {v0, v1}, Lׅ/x00;->B(I)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-eqz v0, :cond_5

    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->Х()Lׅ/x00;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p1}, Lׅ/x00;->В()V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 175
    .line 176
    new-instance v1, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    const-string v2, "The current box background mode "

    .line 179
    .line 180
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 184
    .line 185
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string v2, " is not supported by the end icon mode "

    .line 189
    .line 190
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw v0

    .line 204
    nop

    .line 205
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final X()Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/sf0;->К:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/sf0;->у:Ljava/lang/CharSequence;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public final a(Lׅ/g8;I)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {p1, p2}, Lׅ/l2;->s(Landroid/widget/TextView;I)V

    .line 2
    .line 3
    .line 4
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v0, 0x17

    .line 7
    .line 8
    if-lt p2, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/widget/TextView;->getTextColors()Landroid/content/res/ColorStateList;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 15
    .line 16
    .line 17
    move-result p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    const v0, -0xff01

    .line 19
    .line 20
    .line 21
    if-ne p2, v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void

    .line 25
    :catch_0
    :goto_0
    const p2, 0x7f0e07ea

    .line 26
    .line 27
    .line 28
    invoke-static {p1, p2}, Lׅ/l2;->s(Landroid/widget/TextView;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const v0, 0x7f0a0077

    .line 36
    .line 37
    .line 38
    invoke-static {p2, v0}, Lׅ/v8;->B(Landroid/content/Context;I)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 4

    .line 1
    instance-of v0, p1, Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    new-instance p2, Landroid/widget/FrameLayout$LayoutParams;

    .line 6
    .line 7
    invoke-direct {p2, p3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 8
    .line 9
    .line 10
    iget v0, p2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 11
    .line 12
    and-int/lit8 v0, v0, -0x71

    .line 13
    .line 14
    or-int/lit8 v0, v0, 0x10

    .line 15
    .line 16
    iput v0, p2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 17
    .line 18
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 19
    .line 20
    invoke-virtual {v0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->g()V

    .line 27
    .line 28
    .line 29
    check-cast p1, Landroid/widget/EditText;

    .line 30
    .line 31
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 32
    .line 33
    if-nez p2, :cond_12

    .line 34
    .line 35
    iget p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 36
    .line 37
    const/4 p3, 0x3

    .line 38
    if-eq p2, p3, :cond_0

    .line 39
    .line 40
    instance-of p2, p1, Lcom/google/android/material/textfield/TextInputEditText;

    .line 41
    .line 42
    if-nez p2, :cond_0

    .line 43
    .line 44
    const-string p2, "TextInputLayout"

    .line 45
    .line 46
    const-string p3, "EditText added is not a TextInputEditText. Please switch to using that class instead."

    .line 47
    .line 48
    invoke-static {p2, p3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    :cond_0
    iput-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 52
    .line 53
    iget p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->Р:I

    .line 54
    .line 55
    iput p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->Р:I

    .line 56
    .line 57
    const/4 p3, -0x1

    .line 58
    if-eq p2, p3, :cond_1

    .line 59
    .line 60
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMinWidth(I)V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->P:I

    .line 64
    .line 65
    iput p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->P:I

    .line 66
    .line 67
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    if-eq p2, p3, :cond_2

    .line 72
    .line 73
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setMaxWidth(I)V

    .line 74
    .line 75
    .line 76
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->у()V

    .line 77
    .line 78
    .line 79
    new-instance p2, Lׅ/gf;

    .line 80
    .line 81
    invoke-direct {p2, p0}, Lׅ/gf;-><init>(Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 82
    .line 83
    .line 84
    iget-object p3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 85
    .line 86
    if-eqz p3, :cond_3

    .line 87
    .line 88
    invoke-static {p3, p2}, Lׅ/t72;->О(Landroid/view/View;Lׅ/i1;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 92
    .line 93
    invoke-virtual {p2}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    iget-object p3, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 98
    .line 99
    iget-object v0, p3, Lׅ/zm;->o:Lׅ/hj;

    .line 100
    .line 101
    const/4 v1, 0x1

    .line 102
    if-eqz v0, :cond_4

    .line 103
    .line 104
    iput-boolean v1, v0, Lׅ/hj;->A:Z

    .line 105
    .line 106
    :cond_4
    iget-object v0, p3, Lׅ/zm;->О:Landroid/graphics/Typeface;

    .line 107
    .line 108
    const/4 v2, 0x0

    .line 109
    if-eq v0, p2, :cond_5

    .line 110
    .line 111
    iput-object p2, p3, Lׅ/zm;->О:Landroid/graphics/Typeface;

    .line 112
    .line 113
    const/4 v0, 0x1

    .line 114
    goto :goto_0

    .line 115
    :cond_5
    const/4 v0, 0x0

    .line 116
    :goto_0
    iget-object v3, p3, Lׅ/zm;->O:Landroid/graphics/Typeface;

    .line 117
    .line 118
    if-eq v3, p2, :cond_6

    .line 119
    .line 120
    iput-object p2, p3, Lׅ/zm;->O:Landroid/graphics/Typeface;

    .line 121
    .line 122
    const/4 p2, 0x1

    .line 123
    goto :goto_1

    .line 124
    :cond_6
    const/4 p2, 0x0

    .line 125
    :goto_1
    if-nez v0, :cond_7

    .line 126
    .line 127
    if-eqz p2, :cond_8

    .line 128
    .line 129
    :cond_7
    invoke-virtual {p3}, Lׅ/zm;->X()V

    .line 130
    .line 131
    .line 132
    :cond_8
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 133
    .line 134
    invoke-virtual {p2}, Landroid/widget/TextView;->getTextSize()F

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    iget v0, p3, Lׅ/zm;->y:F

    .line 139
    .line 140
    cmpl-float v0, v0, p2

    .line 141
    .line 142
    if-eqz v0, :cond_9

    .line 143
    .line 144
    iput p2, p3, Lׅ/zm;->y:F

    .line 145
    .line 146
    invoke-virtual {p3}, Lׅ/zm;->X()V

    .line 147
    .line 148
    .line 149
    :cond_9
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 150
    .line 151
    invoke-virtual {p2}, Landroid/widget/TextView;->getGravity()I

    .line 152
    .line 153
    .line 154
    move-result p2

    .line 155
    and-int/lit8 v0, p2, -0x71

    .line 156
    .line 157
    or-int/lit8 v0, v0, 0x30

    .line 158
    .line 159
    iget v3, p3, Lׅ/zm;->x:I

    .line 160
    .line 161
    if-eq v3, v0, :cond_a

    .line 162
    .line 163
    iput v0, p3, Lׅ/zm;->x:I

    .line 164
    .line 165
    invoke-virtual {p3}, Lׅ/zm;->X()V

    .line 166
    .line 167
    .line 168
    :cond_a
    iget v0, p3, Lׅ/zm;->X:I

    .line 169
    .line 170
    if-eq v0, p2, :cond_b

    .line 171
    .line 172
    iput p2, p3, Lׅ/zm;->X:I

    .line 173
    .line 174
    invoke-virtual {p3}, Lׅ/zm;->X()V

    .line 175
    .line 176
    .line 177
    :cond_b
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 178
    .line 179
    new-instance p3, Lׅ/wl;

    .line 180
    .line 181
    const/4 v0, 0x1

    .line 182
    invoke-direct {p3, v0, p0}, Lׅ/wl;-><init>(ILjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 186
    .line 187
    .line 188
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 189
    .line 190
    if-nez p2, :cond_c

    .line 191
    .line 192
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 193
    .line 194
    invoke-virtual {p2}, Landroid/widget/TextView;->getHintTextColors()Landroid/content/res/ColorStateList;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    iput-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 199
    .line 200
    :cond_c
    iget-boolean p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 201
    .line 202
    if-eqz p2, :cond_e

    .line 203
    .line 204
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->m:Ljava/lang/CharSequence;

    .line 205
    .line 206
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 207
    .line 208
    .line 209
    move-result p2

    .line 210
    if-eqz p2, :cond_d

    .line 211
    .line 212
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 213
    .line 214
    invoke-virtual {p2}, Landroid/widget/TextView;->getHint()Ljava/lang/CharSequence;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    iput-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->H:Ljava/lang/CharSequence;

    .line 219
    .line 220
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/TextInputLayout;->C(Ljava/lang/CharSequence;)V

    .line 221
    .line 222
    .line 223
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 224
    .line 225
    const/4 p3, 0x0

    .line 226
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 227
    .line 228
    .line 229
    :cond_d
    iput-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->n:Z

    .line 230
    .line 231
    :cond_e
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 232
    .line 233
    if-eqz p2, :cond_f

    .line 234
    .line 235
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 236
    .line 237
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 238
    .line 239
    .line 240
    move-result-object p2

    .line 241
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 242
    .line 243
    .line 244
    move-result p2

    .line 245
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/TextInputLayout;->b(I)V

    .line 246
    .line 247
    .line 248
    :cond_f
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->f()V

    .line 249
    .line 250
    .line 251
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 252
    .line 253
    invoke-virtual {p2}, Lׅ/sf0;->B()V

    .line 254
    .line 255
    .line 256
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    .line 257
    .line 258
    invoke-virtual {p2}, Landroid/view/View;->bringToFront()V

    .line 259
    .line 260
    .line 261
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    .line 262
    .line 263
    invoke-virtual {p2}, Landroid/view/View;->bringToFront()V

    .line 264
    .line 265
    .line 266
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    .line 267
    .line 268
    invoke-virtual {p2}, Landroid/view/View;->bringToFront()V

    .line 269
    .line 270
    .line 271
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 272
    .line 273
    invoke-virtual {p2}, Landroid/view/View;->bringToFront()V

    .line 274
    .line 275
    .line 276
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->U:Ljava/util/LinkedHashSet;

    .line 277
    .line 278
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 279
    .line 280
    .line 281
    move-result-object p2

    .line 282
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 283
    .line 284
    .line 285
    move-result p3

    .line 286
    if-eqz p3, :cond_10

    .line 287
    .line 288
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object p3

    .line 292
    check-cast p3, Lׅ/yl;

    .line 293
    .line 294
    invoke-virtual {p3, p0}, Lׅ/yl;->В(Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 295
    .line 296
    .line 297
    goto :goto_2

    .line 298
    :cond_10
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->j()V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 305
    .line 306
    .line 307
    move-result p2

    .line 308
    if-nez p2, :cond_11

    .line 309
    .line 310
    invoke-virtual {p1, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 311
    .line 312
    .line 313
    :cond_11
    invoke-virtual {p0, v2, v1}, Lcom/google/android/material/textfield/TextInputLayout;->h(ZZ)V

    .line 314
    .line 315
    .line 316
    return-void

    .line 317
    :cond_12
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 318
    .line 319
    const-string p2, "We already have an EditText, can only have one"

    .line 320
    .line 321
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    throw p1

    .line 325
    :cond_13
    invoke-super {p0, p1, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 326
    .line 327
    .line 328
    return-void
.end method

.method public final b(I)V
    .locals 13

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    iget v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->О:I

    .line 8
    .line 9
    const/4 v5, -0x1

    .line 10
    if-ne v4, v5, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    iput-boolean v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 23
    .line 24
    goto/16 :goto_a

    .line 25
    .line 26
    :cond_0
    const/4 v6, 0x1

    .line 27
    if-le p1, v4, :cond_1

    .line 28
    .line 29
    const/4 v7, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v7, 0x0

    .line 32
    :goto_0
    iput-boolean v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    iget-boolean v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 39
    .line 40
    if-eqz v8, :cond_2

    .line 41
    .line 42
    const v8, 0x7f080148

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const v8, 0x7f080147

    .line 47
    .line 48
    .line 49
    :goto_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v10

    .line 57
    const/4 v11, 0x2

    .line 58
    new-array v12, v11, [Ljava/lang/Object;

    .line 59
    .line 60
    aput-object v9, v12, v3

    .line 61
    .line 62
    aput-object v10, v12, v6

    .line 63
    .line 64
    invoke-virtual {v7, v8, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    invoke-virtual {v1, v7}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 69
    .line 70
    .line 71
    iget-boolean v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 72
    .line 73
    if-eq v0, v7, :cond_3

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->d()V

    .line 76
    .line 77
    .line 78
    :cond_3
    sget-object v7, Lׅ/rg;->B:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-static {v7}, Landroid/text/TextUtils;->getLayoutDirectionFromLocale(Ljava/util/Locale;)I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-ne v7, v6, :cond_4

    .line 89
    .line 90
    sget-object v7, Lׅ/rg;->х:Lׅ/rg;

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    sget-object v7, Lׅ/rg;->A:Lׅ/rg;

    .line 94
    .line 95
    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    new-array v9, v11, [Ljava/lang/Object;

    .line 108
    .line 109
    aput-object p1, v9, v3

    .line 110
    .line 111
    aput-object v4, v9, v6

    .line 112
    .line 113
    const p1, 0x7f080149

    .line 114
    .line 115
    .line 116
    invoke-virtual {v8, p1, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    sget-object v4, Lׅ/n02;->А:Lׅ/lw0;

    .line 124
    .line 125
    if-nez p1, :cond_5

    .line 126
    .line 127
    goto/16 :goto_9

    .line 128
    .line 129
    :cond_5
    sget-object v2, Lׅ/rg;->А:Ljava/lang/String;

    .line 130
    .line 131
    sget-object v8, Lׅ/rg;->B:Ljava/lang/String;

    .line 132
    .line 133
    iget-boolean v7, v7, Lׅ/rg;->В:Z

    .line 134
    .line 135
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    invoke-virtual {v4, p1, v9}, Lׅ/lw0;->х(Ljava/lang/CharSequence;I)Z

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    new-instance v9, Landroid/text/SpannableStringBuilder;

    .line 144
    .line 145
    invoke-direct {v9}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    if-eqz v4, :cond_6

    .line 149
    .line 150
    sget-object v10, Lׅ/n02;->B:Lׅ/lw0;

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_6
    sget-object v10, Lׅ/n02;->В:Lׅ/lw0;

    .line 154
    .line 155
    :goto_3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 156
    .line 157
    .line 158
    move-result v11

    .line 159
    invoke-virtual {v10, p1, v11}, Lׅ/lw0;->х(Ljava/lang/CharSequence;I)Z

    .line 160
    .line 161
    .line 162
    move-result v10

    .line 163
    const-string v11, ""

    .line 164
    .line 165
    if-nez v7, :cond_8

    .line 166
    .line 167
    if-nez v10, :cond_7

    .line 168
    .line 169
    invoke-static {p1}, Lׅ/rg;->В(Ljava/lang/String;)I

    .line 170
    .line 171
    .line 172
    move-result v12

    .line 173
    if-ne v12, v6, :cond_8

    .line 174
    .line 175
    :cond_7
    move-object v10, v8

    .line 176
    goto :goto_4

    .line 177
    :cond_8
    if-eqz v7, :cond_a

    .line 178
    .line 179
    if-eqz v10, :cond_9

    .line 180
    .line 181
    invoke-static {p1}, Lׅ/rg;->В(Ljava/lang/String;)I

    .line 182
    .line 183
    .line 184
    move-result v10

    .line 185
    if-ne v10, v5, :cond_a

    .line 186
    .line 187
    :cond_9
    move-object v10, v2

    .line 188
    goto :goto_4

    .line 189
    :cond_a
    move-object v10, v11

    .line 190
    :goto_4
    invoke-virtual {v9, v10}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 191
    .line 192
    .line 193
    if-eq v4, v7, :cond_c

    .line 194
    .line 195
    if-eqz v4, :cond_b

    .line 196
    .line 197
    const/16 v10, 0x202b

    .line 198
    .line 199
    goto :goto_5

    .line 200
    :cond_b
    const/16 v10, 0x202a

    .line 201
    .line 202
    :goto_5
    invoke-virtual {v9, v10}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v9, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 206
    .line 207
    .line 208
    const/16 v10, 0x202c

    .line 209
    .line 210
    invoke-virtual {v9, v10}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 211
    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_c
    invoke-virtual {v9, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 215
    .line 216
    .line 217
    :goto_6
    if-eqz v4, :cond_d

    .line 218
    .line 219
    sget-object v4, Lׅ/n02;->B:Lׅ/lw0;

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_d
    sget-object v4, Lׅ/n02;->В:Lׅ/lw0;

    .line 223
    .line 224
    :goto_7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 225
    .line 226
    .line 227
    move-result v10

    .line 228
    invoke-virtual {v4, p1, v10}, Lׅ/lw0;->х(Ljava/lang/CharSequence;I)Z

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    if-nez v7, :cond_f

    .line 233
    .line 234
    if-nez v4, :cond_e

    .line 235
    .line 236
    invoke-static {p1}, Lׅ/rg;->B(Ljava/lang/String;)I

    .line 237
    .line 238
    .line 239
    move-result v10

    .line 240
    if-ne v10, v6, :cond_f

    .line 241
    .line 242
    :cond_e
    move-object v2, v8

    .line 243
    goto :goto_8

    .line 244
    :cond_f
    if-eqz v7, :cond_10

    .line 245
    .line 246
    if-eqz v4, :cond_11

    .line 247
    .line 248
    invoke-static {p1}, Lׅ/rg;->B(Ljava/lang/String;)I

    .line 249
    .line 250
    .line 251
    move-result p1

    .line 252
    if-ne p1, v5, :cond_10

    .line 253
    .line 254
    goto :goto_8

    .line 255
    :cond_10
    move-object v2, v11

    .line 256
    :cond_11
    :goto_8
    invoke-virtual {v9, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    :goto_9
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 264
    .line 265
    .line 266
    :goto_a
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 267
    .line 268
    if-eqz p1, :cond_12

    .line 269
    .line 270
    iget-boolean p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 271
    .line 272
    if-eq v0, p1, :cond_12

    .line 273
    .line 274
    invoke-virtual {p0, v3, v3}, Lcom/google/android/material/textfield/TextInputLayout;->h(ZZ)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->q()V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->f()V

    .line 281
    .line 282
    .line 283
    :cond_12
    return-void
.end method

.method public final c(Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->с(Z)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->с(Z)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iput-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->С:Ljava/lang/CharSequence;

    .line 25
    .line 26
    :goto_0
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 27
    .line 28
    if-nez p1, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    :goto_1
    invoke-virtual {p0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->i(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->o:I

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->C:I

    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->a(Lׅ/g8;I)V

    .line 15
    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->f:Landroid/content/res/ColorStateList;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->g:Landroid/content/res/ColorStateList;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->H:Ljava/lang/CharSequence;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->n:Z

    .line 15
    .line 16
    iput-boolean v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->n:Z

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/widget/TextView;->getHint()Ljava/lang/CharSequence;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->H:Ljava/lang/CharSequence;

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    :try_start_0
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    iput-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->n:Z

    .line 38
    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 42
    .line 43
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    iput-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->n:Z

    .line 47
    .line 48
    throw p1

    .line 49
    :cond_1
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getAutofillId()Landroid/view/autofill/AutofillId;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1, v0}, Landroid/view/ViewStructure;->setAutofillId(Landroid/view/autofill/AutofillId;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1, p2}, Landroid/widget/LinearLayout;->onProvideAutofillStructure(Landroid/view/ViewStructure;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1, p2}, Landroid/widget/LinearLayout;->onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {p1, v1}, Landroid/view/ViewStructure;->setChildCount(I)V

    .line 69
    .line 70
    .line 71
    :goto_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-ge v2, v1, :cond_3

    .line 76
    .line 77
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p1, v2}, Landroid/view/ViewStructure;->newChild(I)Landroid/view/ViewStructure;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v1, v3, p2}, Landroid/view/View;->dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V

    .line 86
    .line 87
    .line 88
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 89
    .line 90
    if-ne v1, v4, :cond_2

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->x()Ljava/lang/CharSequence;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v3, v1}, Landroid/view/ViewStructure;->setHint(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    return-void
.end method

.method public final dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->C0:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchRestoreInstanceState(Landroid/util/SparseArray;)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->C0:Z

    .line 9
    .line 10
    return-void
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->draw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, v0, Lׅ/zm;->С:Ljava/lang/CharSequence;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    iget-boolean v2, v0, Lׅ/zm;->B:Z

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    iget-object v2, v0, Lׅ/zm;->q:Landroid/text/StaticLayout;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual {v2, v3}, Landroid/text/Layout;->getLineLeft(I)F

    .line 29
    .line 30
    .line 31
    iget-object v2, v0, Lׅ/zm;->f:Landroid/text/TextPaint;

    .line 32
    .line 33
    iget v3, v0, Lׅ/zm;->b:F

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 36
    .line 37
    .line 38
    iget v2, v0, Lׅ/zm;->р:F

    .line 39
    .line 40
    iget v3, v0, Lׅ/zm;->p:F

    .line 41
    .line 42
    iget v4, v0, Lׅ/zm;->a:F

    .line 43
    .line 44
    const/high16 v5, 0x3f800000    # 1.0f

    .line 45
    .line 46
    cmpl-float v5, v4, v5

    .line 47
    .line 48
    if-eqz v5, :cond_0

    .line 49
    .line 50
    invoke-virtual {p1, v4, v4, v2, v3}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 51
    .line 52
    .line 53
    :cond_0
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 54
    .line 55
    .line 56
    iget-object v0, v0, Lׅ/zm;->q:Landroid/text/StaticLayout;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/nq0;

    .line 65
    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget v1, v0, Landroid/graphics/Rect;->bottom:I

    .line 73
    .line 74
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 75
    .line 76
    sub-int/2addr v1, v2

    .line 77
    iput v1, v0, Landroid/graphics/Rect;->top:I

    .line 78
    .line 79
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/nq0;

    .line 80
    .line 81
    invoke-virtual {v0, p1}, Lׅ/nq0;->draw(Landroid/graphics/Canvas;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B0:Z

    .line 8
    .line 9
    invoke-super {p0}, Landroid/widget/LinearLayout;->drawableStateChanged()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x0

    .line 17
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 18
    .line 19
    if-eqz v3, :cond_3

    .line 20
    .line 21
    iput-object v1, v3, Lׅ/zm;->d:[I

    .line 22
    .line 23
    iget-object v1, v3, Lׅ/zm;->K:Landroid/content/res/ColorStateList;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    :cond_1
    iget-object v1, v3, Lׅ/zm;->К:Landroid/content/res/ColorStateList;

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    :cond_2
    invoke-virtual {v3}, Lׅ/zm;->X()V

    .line 44
    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    const/4 v1, 0x0

    .line 49
    :goto_0
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 50
    .line 51
    if-eqz v3, :cond_5

    .line 52
    .line 53
    sget-object v3, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_4

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    const/4 v0, 0x0

    .line 69
    :goto_1
    invoke-virtual {p0, v0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->h(ZZ)V

    .line 70
    .line 71
    .line 72
    :cond_5
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->f()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->q()V

    .line 76
    .line 77
    .line 78
    if-eqz v1, :cond_6

    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 81
    .line 82
    .line 83
    :cond_6
    iput-boolean v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->B0:Z

    .line 84
    .line 85
    return-void
.end method

.method public final e()Z
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->L:Lcom/google/android/material/internal/CheckableImageButton;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x2

    .line 15
    const/4 v4, 0x3

    .line 16
    const/4 v5, 0x1

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->h:Ljava/lang/CharSequence;

    .line 20
    .line 21
    if-eqz v0, :cond_4

    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-lez v6, :cond_4

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 36
    .line 37
    invoke-virtual {v6}, Landroid/view/View;->getPaddingLeft()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    sub-int/2addr v0, v6

    .line 42
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->S:Landroid/graphics/drawable/ColorDrawable;

    .line 43
    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    iget v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->T:I

    .line 47
    .line 48
    if-eq v6, v0, :cond_3

    .line 49
    .line 50
    :cond_2
    new-instance v6, Landroid/graphics/drawable/ColorDrawable;

    .line 51
    .line 52
    invoke-direct {v6}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->S:Landroid/graphics/drawable/ColorDrawable;

    .line 56
    .line 57
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->T:I

    .line 58
    .line 59
    invoke-virtual {v6, v1, v1, v0, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 60
    .line 61
    .line 62
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    aget-object v6, v0, v1

    .line 69
    .line 70
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->S:Landroid/graphics/drawable/ColorDrawable;

    .line 71
    .line 72
    if-eq v6, v7, :cond_5

    .line 73
    .line 74
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 75
    .line 76
    aget-object v8, v0, v5

    .line 77
    .line 78
    aget-object v9, v0, v3

    .line 79
    .line 80
    aget-object v0, v0, v4

    .line 81
    .line 82
    invoke-virtual {v6, v7, v8, v9, v0}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->S:Landroid/graphics/drawable/ColorDrawable;

    .line 87
    .line 88
    if-eqz v0, :cond_5

    .line 89
    .line 90
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 97
    .line 98
    aget-object v7, v0, v5

    .line 99
    .line 100
    aget-object v8, v0, v3

    .line 101
    .line 102
    aget-object v0, v0, v4

    .line 103
    .line 104
    invoke-virtual {v6, v2, v7, v8, v0}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 105
    .line 106
    .line 107
    iput-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->S:Landroid/graphics/drawable/ColorDrawable;

    .line 108
    .line 109
    :goto_0
    const/4 v0, 0x1

    .line 110
    goto :goto_1

    .line 111
    :cond_5
    const/4 v0, 0x0

    .line 112
    :goto_1
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 113
    .line 114
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-eqz v7, :cond_7

    .line 119
    .line 120
    iget v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 121
    .line 122
    if-eqz v7, :cond_6

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->y()Z

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    if-nez v7, :cond_7

    .line 129
    .line 130
    :cond_6
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->j:Ljava/lang/CharSequence;

    .line 131
    .line 132
    if-eqz v7, :cond_d

    .line 133
    .line 134
    :cond_7
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    .line 135
    .line 136
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    if-lez v7, :cond_d

    .line 141
    .line 142
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->k:Lׅ/g8;

    .line 143
    .line 144
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    iget-object v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 149
    .line 150
    invoke-virtual {v8}, Landroid/view/View;->getPaddingRight()I

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    sub-int/2addr v7, v8

    .line 155
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    if-nez v8, :cond_8

    .line 160
    .line 161
    move-object v2, v6

    .line 162
    goto :goto_2

    .line 163
    :cond_8
    iget v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 164
    .line 165
    if-eqz v6, :cond_9

    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->y()Z

    .line 168
    .line 169
    .line 170
    move-result v6

    .line 171
    if-eqz v6, :cond_9

    .line 172
    .line 173
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 174
    .line 175
    :cond_9
    :goto_2
    if-eqz v2, :cond_a

    .line 176
    .line 177
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredWidth()I

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    add-int/2addr v6, v7

    .line 182
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 187
    .line 188
    invoke-virtual {v2}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    add-int v7, v2, v6

    .line 193
    .line 194
    :cond_a
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 195
    .line 196
    invoke-virtual {v2}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 201
    .line 202
    if-eqz v6, :cond_b

    .line 203
    .line 204
    iget v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->h0:I

    .line 205
    .line 206
    if-eq v8, v7, :cond_b

    .line 207
    .line 208
    iput v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->h0:I

    .line 209
    .line 210
    invoke-virtual {v6, v1, v1, v7, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 211
    .line 212
    .line 213
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 214
    .line 215
    aget-object v1, v2, v1

    .line 216
    .line 217
    aget-object v3, v2, v5

    .line 218
    .line 219
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 220
    .line 221
    aget-object v2, v2, v4

    .line 222
    .line 223
    invoke-virtual {v0, v1, v3, v6, v2}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 224
    .line 225
    .line 226
    return v5

    .line 227
    :cond_b
    if-nez v6, :cond_c

    .line 228
    .line 229
    new-instance v6, Landroid/graphics/drawable/ColorDrawable;

    .line 230
    .line 231
    invoke-direct {v6}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 232
    .line 233
    .line 234
    iput-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 235
    .line 236
    iput v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->h0:I

    .line 237
    .line 238
    invoke-virtual {v6, v1, v1, v7, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 239
    .line 240
    .line 241
    :cond_c
    aget-object v3, v2, v3

    .line 242
    .line 243
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 244
    .line 245
    if-eq v3, v6, :cond_f

    .line 246
    .line 247
    iput-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->i0:Landroid/graphics/drawable/Drawable;

    .line 248
    .line 249
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 250
    .line 251
    aget-object v1, v2, v1

    .line 252
    .line 253
    aget-object v3, v2, v5

    .line 254
    .line 255
    aget-object v2, v2, v4

    .line 256
    .line 257
    invoke-virtual {v0, v1, v3, v6, v2}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 258
    .line 259
    .line 260
    return v5

    .line 261
    :cond_d
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 262
    .line 263
    if-eqz v6, :cond_f

    .line 264
    .line 265
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 266
    .line 267
    invoke-virtual {v6}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    aget-object v3, v6, v3

    .line 272
    .line 273
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 274
    .line 275
    if-ne v3, v7, :cond_e

    .line 276
    .line 277
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 278
    .line 279
    aget-object v1, v6, v1

    .line 280
    .line 281
    aget-object v3, v6, v5

    .line 282
    .line 283
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->i0:Landroid/graphics/drawable/Drawable;

    .line 284
    .line 285
    aget-object v4, v6, v4

    .line 286
    .line 287
    invoke-virtual {v0, v1, v3, v7, v4}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 288
    .line 289
    .line 290
    goto :goto_3

    .line 291
    :cond_e
    move v5, v0

    .line 292
    :goto_3
    iput-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 293
    .line 294
    return v5

    .line 295
    :cond_f
    return v0
.end method

.method public final f()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    sget-object v1, Lׅ/mx;->В:[I

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 24
    .line 25
    invoke-virtual {v1}, Lׅ/sf0;->х()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_3

    .line 30
    .line 31
    iget-object v1, v1, Lׅ/sf0;->K:Lׅ/g8;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 v1, -0x1

    .line 41
    :goto_0
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 42
    .line 43
    invoke-static {v1, v2}, Lׅ/b7;->А(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 52
    .line 53
    if-eqz v1, :cond_4

    .line 54
    .line 55
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 56
    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    invoke-virtual {v1}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 64
    .line 65
    invoke-static {v1, v2}, Lׅ/b7;->А(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_4
    invoke-static {v0}, Lׅ/cm2;->у(Landroid/graphics/drawable/Drawable;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/view/View;->refreshDrawableState()V

    .line 79
    .line 80
    .line 81
    :cond_5
    :goto_1
    return-void
.end method

.method public final g()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->A()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget v3, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 19
    .line 20
    if-eq v2, v3, :cond_0

    .line 21
    .line 22
    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final getBaseline()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getBaseline()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v0

    .line 14
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->A()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    add-int/2addr v0, v1

    .line 19
    return v0

    .line 20
    :cond_0
    invoke-super {p0}, Landroid/widget/LinearLayout;->getBaseline()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    return v0
.end method

.method public final h(ZZ)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 25
    .line 26
    if-eqz v4, :cond_1

    .line 27
    .line 28
    invoke-virtual {v4}, Landroid/view/View;->hasFocus()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v4, 0x0

    .line 37
    :goto_1
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 38
    .line 39
    invoke-virtual {v5}, Lׅ/sf0;->х()Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 44
    .line 45
    iget-object v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 46
    .line 47
    if-eqz v7, :cond_2

    .line 48
    .line 49
    invoke-virtual {v8, v7}, Lׅ/zm;->x(Landroid/content/res/ColorStateList;)V

    .line 50
    .line 51
    .line 52
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 53
    .line 54
    iget-object v9, v8, Lׅ/zm;->К:Landroid/content/res/ColorStateList;

    .line 55
    .line 56
    if-eq v9, v7, :cond_2

    .line 57
    .line 58
    iput-object v7, v8, Lׅ/zm;->К:Landroid/content/res/ColorStateList;

    .line 59
    .line 60
    invoke-virtual {v8}, Lׅ/zm;->X()V

    .line 61
    .line 62
    .line 63
    :cond_2
    const/4 v7, 0x0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 67
    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    const v5, -0x101009e

    .line 71
    .line 72
    .line 73
    filled-new-array {v5}, [I

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    iget v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->v0:I

    .line 78
    .line 79
    invoke-virtual {v0, v5, v6}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->v0:I

    .line 85
    .line 86
    :goto_2
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v8, v5}, Lׅ/zm;->x(Landroid/content/res/ColorStateList;)V

    .line 91
    .line 92
    .line 93
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iget-object v5, v8, Lׅ/zm;->К:Landroid/content/res/ColorStateList;

    .line 98
    .line 99
    if-eq v5, v0, :cond_8

    .line 100
    .line 101
    iput-object v0, v8, Lׅ/zm;->К:Landroid/content/res/ColorStateList;

    .line 102
    .line 103
    invoke-virtual {v8}, Lׅ/zm;->X()V

    .line 104
    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_4
    if-eqz v6, :cond_6

    .line 108
    .line 109
    iget-object v0, v5, Lׅ/sf0;->K:Lׅ/g8;

    .line 110
    .line 111
    if-eqz v0, :cond_5

    .line 112
    .line 113
    invoke-virtual {v0}, Landroid/widget/TextView;->getTextColors()Landroid/content/res/ColorStateList;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    goto :goto_3

    .line 118
    :cond_5
    move-object v0, v7

    .line 119
    :goto_3
    invoke-virtual {v8, v0}, Lׅ/zm;->x(Landroid/content/res/ColorStateList;)V

    .line 120
    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_6
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 124
    .line 125
    if-eqz v0, :cond_7

    .line 126
    .line 127
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 128
    .line 129
    if-eqz v0, :cond_7

    .line 130
    .line 131
    invoke-virtual {v0}, Landroid/widget/TextView;->getTextColors()Landroid/content/res/ColorStateList;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v8, v0}, Lׅ/zm;->x(Landroid/content/res/ColorStateList;)V

    .line 136
    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_7
    if-eqz v4, :cond_8

    .line 140
    .line 141
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->m0:Landroid/content/res/ColorStateList;

    .line 142
    .line 143
    if-eqz v0, :cond_8

    .line 144
    .line 145
    invoke-virtual {v8, v0}, Lׅ/zm;->x(Landroid/content/res/ColorStateList;)V

    .line 146
    .line 147
    .line 148
    :cond_8
    :goto_4
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->z0:Z

    .line 149
    .line 150
    if-nez v1, :cond_f

    .line 151
    .line 152
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->y0:Z

    .line 153
    .line 154
    if-eqz v1, :cond_f

    .line 155
    .line 156
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_9

    .line 161
    .line 162
    if-eqz v4, :cond_9

    .line 163
    .line 164
    goto :goto_6

    .line 165
    :cond_9
    if-nez p2, :cond_a

    .line 166
    .line 167
    iget-boolean p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 168
    .line 169
    if-nez p2, :cond_10

    .line 170
    .line 171
    :cond_a
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 172
    .line 173
    if-eqz p2, :cond_b

    .line 174
    .line 175
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    if-eqz p2, :cond_b

    .line 180
    .line 181
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 182
    .line 183
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 184
    .line 185
    .line 186
    :cond_b
    const/4 p2, 0x0

    .line 187
    if-eqz p1, :cond_c

    .line 188
    .line 189
    if-eqz v0, :cond_c

    .line 190
    .line 191
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/TextInputLayout;->В(F)V

    .line 192
    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_c
    invoke-virtual {v8, p2}, Lׅ/zm;->y(F)V

    .line 196
    .line 197
    .line 198
    :goto_5
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_d

    .line 203
    .line 204
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 205
    .line 206
    check-cast p1, Lׅ/lr;

    .line 207
    .line 208
    iget-object p1, p1, Lׅ/lr;->g:Landroid/graphics/RectF;

    .line 209
    .line 210
    invoke-virtual {p1}, Landroid/graphics/RectF;->isEmpty()Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-nez p1, :cond_d

    .line 215
    .line 216
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_d

    .line 221
    .line 222
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 223
    .line 224
    check-cast p1, Lׅ/lr;

    .line 225
    .line 226
    invoke-virtual {p1, p2, p2, p2, p2}, Lׅ/lr;->P(FFFF)V

    .line 227
    .line 228
    .line 229
    :cond_d
    iput-boolean v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 230
    .line 231
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 232
    .line 233
    if-eqz p1, :cond_e

    .line 234
    .line 235
    iget-boolean p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 236
    .line 237
    if-eqz p2, :cond_e

    .line 238
    .line 239
    invoke-virtual {p1, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 240
    .line 241
    .line 242
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 243
    .line 244
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->e:Lׅ/g40;

    .line 245
    .line 246
    invoke-static {p1, p2}, Lׅ/y32;->В(Landroid/view/ViewGroup;Lׅ/q32;)V

    .line 247
    .line 248
    .line 249
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 250
    .line 251
    const/4 p2, 0x4

    .line 252
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 253
    .line 254
    .line 255
    :cond_e
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->k()V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->n()V

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :cond_f
    :goto_6
    if-nez p2, :cond_11

    .line 263
    .line 264
    iget-boolean p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 265
    .line 266
    if-eqz p2, :cond_10

    .line 267
    .line 268
    goto :goto_7

    .line 269
    :cond_10
    return-void

    .line 270
    :cond_11
    :goto_7
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 271
    .line 272
    if-eqz p2, :cond_12

    .line 273
    .line 274
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 275
    .line 276
    .line 277
    move-result p2

    .line 278
    if-eqz p2, :cond_12

    .line 279
    .line 280
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 281
    .line 282
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 283
    .line 284
    .line 285
    :cond_12
    const/high16 p2, 0x3f800000    # 1.0f

    .line 286
    .line 287
    if-eqz p1, :cond_13

    .line 288
    .line 289
    if-eqz v0, :cond_13

    .line 290
    .line 291
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/TextInputLayout;->В(F)V

    .line 292
    .line 293
    .line 294
    goto :goto_8

    .line 295
    :cond_13
    invoke-virtual {v8, p2}, Lׅ/zm;->y(F)V

    .line 296
    .line 297
    .line 298
    :goto_8
    iput-boolean v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 299
    .line 300
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    if-eqz p1, :cond_14

    .line 305
    .line 306
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->К()V

    .line 307
    .line 308
    .line 309
    :cond_14
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 310
    .line 311
    if-nez p1, :cond_15

    .line 312
    .line 313
    goto :goto_9

    .line 314
    :cond_15
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    :goto_9
    invoke-virtual {p0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->i(I)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->k()V

    .line 326
    .line 327
    .line 328
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->n()V

    .line 329
    .line 330
    .line 331
    return-void
.end method

.method public final i(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->С:Ljava/lang/CharSequence;

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->d:Lׅ/g40;

    .line 23
    .line 24
    invoke-static {v0, p1}, Lׅ/y32;->В(Landroid/view/ViewGroup;Lׅ/q32;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/View;->bringToFront()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 44
    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->e:Lׅ/g40;

    .line 52
    .line 53
    invoke-static {v0, p1}, Lׅ/y32;->В(Landroid/view/ViewGroup;Lׅ/q32;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 57
    .line 58
    const/4 v0, 0x4

    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void
.end method

.method public final j()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->L:Lcom/google/android/material/internal/CheckableImageButton;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 17
    .line 18
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/widget/TextView;->getCompoundPaddingTop()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const v3, 0x7f0b02c6

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 46
    .line 47
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundPaddingBottom()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    sget-object v4, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 52
    .line 53
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->i:Lׅ/g8;

    .line 54
    .line 55
    invoke-virtual {v4, v0, v1, v2, v3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final k()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->h:Ljava/lang/CharSequence;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/16 v0, 0x8

    .line 12
    .line 13
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->i:Lׅ/g8;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->e()Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final l(ZZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const v1, 0x1010367

    .line 8
    .line 9
    .line 10
    const v2, 0x101009e

    .line 11
    .line 12
    .line 13
    filled-new-array {v1, v2}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 18
    .line 19
    invoke-virtual {v3, v1, v0}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const v3, 0x10102fe

    .line 24
    .line 25
    .line 26
    filled-new-array {v3, v2}, [I

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 31
    .line 32
    invoke-virtual {v3, v2, v0}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    iput v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    if-eqz p2, :cond_1

    .line 42
    .line 43
    iput v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 47
    .line 48
    return-void
.end method

.method public final m()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->y()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 22
    .line 23
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getPaddingEnd()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 31
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const v2, 0x7f0b02c6

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 47
    .line 48
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 53
    .line 54
    invoke-virtual {v3}, Landroid/view/View;->getPaddingBottom()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    sget-object v4, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 59
    .line 60
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->k:Lׅ/g8;

    .line 61
    .line 62
    invoke-virtual {v4, v1, v2, v0, v3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final n()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->k:Lׅ/g8;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->j:Ljava/lang/CharSequence;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iget-boolean v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-eqz v2, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/16 v3, 0x8

    .line 23
    .line 24
    :goto_1
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eq v1, v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->Х()Lׅ/x00;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, v2}, Lׅ/x00;->А(Z)V

    .line 38
    .line 39
    .line 40
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->e()Z

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final o(Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/sf0;->B:Lcom/google/android/material/textfield/TextInputLayout;

    .line 4
    .line 5
    iget-boolean v2, v0, Lׅ/sf0;->р:Z

    .line 6
    .line 7
    if-ne v2, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Lׅ/sf0;->А()V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz p1, :cond_3

    .line 17
    .line 18
    new-instance v1, Lׅ/g8;

    .line 19
    .line 20
    iget-object v5, v0, Lׅ/sf0;->В:Landroid/content/Context;

    .line 21
    .line 22
    invoke-direct {v1, v5, v4, v2}, Lׅ/g8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 23
    .line 24
    .line 25
    iput-object v1, v0, Lׅ/sf0;->p:Lׅ/g8;

    .line 26
    .line 27
    const v2, 0x7f0d080b

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/view/View;->setId(I)V

    .line 31
    .line 32
    .line 33
    iget-object v1, v0, Lׅ/sf0;->p:Lׅ/g8;

    .line 34
    .line 35
    const/4 v2, 0x5

    .line 36
    invoke-virtual {v1, v2}, Landroid/view/View;->setTextAlignment(I)V

    .line 37
    .line 38
    .line 39
    iget-object v1, v0, Lׅ/sf0;->p:Lׅ/g8;

    .line 40
    .line 41
    const/4 v2, 0x4

    .line 42
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    iget-object v1, v0, Lׅ/sf0;->p:Lׅ/g8;

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 48
    .line 49
    .line 50
    iget v1, v0, Lׅ/sf0;->О:I

    .line 51
    .line 52
    iput v1, v0, Lׅ/sf0;->О:I

    .line 53
    .line 54
    iget-object v2, v0, Lׅ/sf0;->p:Lׅ/g8;

    .line 55
    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    invoke-static {v2, v1}, Lׅ/l2;->s(Landroid/widget/TextView;I)V

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object v1, v0, Lׅ/sf0;->O:Landroid/content/res/ColorStateList;

    .line 62
    .line 63
    iput-object v1, v0, Lׅ/sf0;->O:Landroid/content/res/ColorStateList;

    .line 64
    .line 65
    iget-object v2, v0, Lׅ/sf0;->p:Lׅ/g8;

    .line 66
    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    iget-object v1, v0, Lׅ/sf0;->p:Lׅ/g8;

    .line 75
    .line 76
    invoke-virtual {v0, v1, v3}, Lׅ/sf0;->В(Lׅ/g8;I)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    invoke-virtual {v0}, Lׅ/sf0;->А()V

    .line 81
    .line 82
    .line 83
    iget v5, v0, Lׅ/sf0;->x:I

    .line 84
    .line 85
    const/4 v6, 0x2

    .line 86
    if-ne v5, v6, :cond_4

    .line 87
    .line 88
    iput v2, v0, Lׅ/sf0;->y:I

    .line 89
    .line 90
    :cond_4
    iget v2, v0, Lׅ/sf0;->y:I

    .line 91
    .line 92
    iget-object v6, v0, Lׅ/sf0;->p:Lׅ/g8;

    .line 93
    .line 94
    invoke-virtual {v0, v6, v4}, Lׅ/sf0;->y(Lׅ/g8;Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    invoke-virtual {v0, v5, v2, v6}, Lׅ/sf0;->у(IIZ)V

    .line 99
    .line 100
    .line 101
    iget-object v2, v0, Lׅ/sf0;->p:Lׅ/g8;

    .line 102
    .line 103
    invoke-virtual {v0, v2, v3}, Lׅ/sf0;->x(Lׅ/g8;I)V

    .line 104
    .line 105
    .line 106
    iput-object v4, v0, Lׅ/sf0;->p:Lׅ/g8;

    .line 107
    .line 108
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->f()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->q()V

    .line 112
    .line 113
    .line 114
    :goto_0
    iput-boolean p1, v0, Lׅ/sf0;->р:Z

    .line 115
    .line 116
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 7

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/LinearLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 6
    .line 7
    if-eqz p2, :cond_13

    .line 8
    .line 9
    sget-object p3, Lׅ/nu;->В:Ljava/lang/ThreadLocal;

    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result p4

    .line 19
    iget-object p5, p1, Lcom/google/android/material/textfield/TextInputLayout;->G:Landroid/graphics/Rect;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p5, v0, v0, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 23
    .line 24
    .line 25
    sget-object p3, Lׅ/nu;->В:Ljava/lang/ThreadLocal;

    .line 26
    .line 27
    invoke-virtual {p3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p4

    .line 31
    check-cast p4, Landroid/graphics/Matrix;

    .line 32
    .line 33
    if-nez p4, :cond_0

    .line 34
    .line 35
    new-instance p4, Landroid/graphics/Matrix;

    .line 36
    .line 37
    invoke-direct {p4}, Landroid/graphics/Matrix;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, p4}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {p4}, Landroid/graphics/Matrix;->reset()V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-static {p0, p2, p4}, Lׅ/nu;->В(Lcom/google/android/material/textfield/TextInputLayout;Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 48
    .line 49
    .line 50
    sget-object p2, Lׅ/nu;->B:Ljava/lang/ThreadLocal;

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    check-cast p3, Landroid/graphics/RectF;

    .line 57
    .line 58
    if-nez p3, :cond_1

    .line 59
    .line 60
    new-instance p3, Landroid/graphics/RectF;

    .line 61
    .line 62
    invoke-direct {p3}, Landroid/graphics/RectF;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, p3}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    invoke-virtual {p3, p5}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p4, p3}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 72
    .line 73
    .line 74
    iget p2, p3, Landroid/graphics/RectF;->left:F

    .line 75
    .line 76
    const/high16 p4, 0x3f000000    # 0.5f

    .line 77
    .line 78
    add-float/2addr p2, p4

    .line 79
    float-to-int p2, p2

    .line 80
    iget v1, p3, Landroid/graphics/RectF;->top:F

    .line 81
    .line 82
    add-float/2addr v1, p4

    .line 83
    float-to-int v1, v1

    .line 84
    iget v2, p3, Landroid/graphics/RectF;->right:F

    .line 85
    .line 86
    add-float/2addr v2, p4

    .line 87
    float-to-int v2, v2

    .line 88
    iget p3, p3, Landroid/graphics/RectF;->bottom:F

    .line 89
    .line 90
    add-float/2addr p3, p4

    .line 91
    float-to-int p3, p3

    .line 92
    invoke-virtual {p5, p2, v1, v2, p3}, Landroid/graphics/Rect;->set(IIII)V

    .line 93
    .line 94
    .line 95
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/nq0;

    .line 96
    .line 97
    if-eqz p2, :cond_2

    .line 98
    .line 99
    iget p3, p5, Landroid/graphics/Rect;->bottom:I

    .line 100
    .line 101
    iget p4, p1, Lcom/google/android/material/textfield/TextInputLayout;->D:I

    .line 102
    .line 103
    sub-int p4, p3, p4

    .line 104
    .line 105
    iget v1, p5, Landroid/graphics/Rect;->left:I

    .line 106
    .line 107
    iget v2, p5, Landroid/graphics/Rect;->right:I

    .line 108
    .line 109
    invoke-virtual {p2, v1, p4, v2, p3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 110
    .line 111
    .line 112
    :cond_2
    iget-boolean p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 113
    .line 114
    if-eqz p2, :cond_13

    .line 115
    .line 116
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 117
    .line 118
    invoke-virtual {p2}, Landroid/widget/TextView;->getTextSize()F

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    iget-object p3, p1, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 123
    .line 124
    iget p4, p3, Lׅ/zm;->y:F

    .line 125
    .line 126
    cmpl-float p4, p4, p2

    .line 127
    .line 128
    if-eqz p4, :cond_3

    .line 129
    .line 130
    iput p2, p3, Lׅ/zm;->y:F

    .line 131
    .line 132
    invoke-virtual {p3}, Lׅ/zm;->X()V

    .line 133
    .line 134
    .line 135
    :cond_3
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 136
    .line 137
    invoke-virtual {p2}, Landroid/widget/TextView;->getGravity()I

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    and-int/lit8 p4, p2, -0x71

    .line 142
    .line 143
    or-int/lit8 p4, p4, 0x30

    .line 144
    .line 145
    iget v1, p3, Lׅ/zm;->x:I

    .line 146
    .line 147
    if-eq v1, p4, :cond_4

    .line 148
    .line 149
    iput p4, p3, Lׅ/zm;->x:I

    .line 150
    .line 151
    invoke-virtual {p3}, Lׅ/zm;->X()V

    .line 152
    .line 153
    .line 154
    :cond_4
    iget p4, p3, Lׅ/zm;->X:I

    .line 155
    .line 156
    if-eq p4, p2, :cond_5

    .line 157
    .line 158
    iput p2, p3, Lׅ/zm;->X:I

    .line 159
    .line 160
    invoke-virtual {p3}, Lׅ/zm;->X()V

    .line 161
    .line 162
    .line 163
    :cond_5
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 164
    .line 165
    if-eqz p2, :cond_12

    .line 166
    .line 167
    sget-object p2, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 168
    .line 169
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 170
    .line 171
    .line 172
    move-result p2

    .line 173
    const/4 p4, 0x1

    .line 174
    if-ne p2, p4, :cond_6

    .line 175
    .line 176
    const/4 v0, 0x1

    .line 177
    :cond_6
    iget p2, p5, Landroid/graphics/Rect;->bottom:I

    .line 178
    .line 179
    iget-object v1, p1, Lcom/google/android/material/textfield/TextInputLayout;->I:Landroid/graphics/Rect;

    .line 180
    .line 181
    iput p2, v1, Landroid/graphics/Rect;->bottom:I

    .line 182
    .line 183
    iget p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 184
    .line 185
    iget-object v2, p1, Lcom/google/android/material/textfield/TextInputLayout;->h:Ljava/lang/CharSequence;

    .line 186
    .line 187
    iget-object v3, p1, Lcom/google/android/material/textfield/TextInputLayout;->i:Lׅ/g8;

    .line 188
    .line 189
    if-eq p2, p4, :cond_a

    .line 190
    .line 191
    const/4 v4, 0x2

    .line 192
    if-eq p2, v4, :cond_9

    .line 193
    .line 194
    iget v4, p5, Landroid/graphics/Rect;->left:I

    .line 195
    .line 196
    iget-object v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 197
    .line 198
    invoke-virtual {v5}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    .line 199
    .line 200
    .line 201
    move-result v5

    .line 202
    add-int/2addr v5, v4

    .line 203
    if-eqz v2, :cond_7

    .line 204
    .line 205
    if-nez v0, :cond_7

    .line 206
    .line 207
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    sub-int/2addr v5, v4

    .line 212
    invoke-virtual {v3}, Landroid/view/View;->getPaddingLeft()I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    add-int/2addr v5, v4

    .line 217
    :cond_7
    iput v5, v1, Landroid/graphics/Rect;->left:I

    .line 218
    .line 219
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    iput v4, v1, Landroid/graphics/Rect;->top:I

    .line 224
    .line 225
    iget v4, p5, Landroid/graphics/Rect;->right:I

    .line 226
    .line 227
    iget-object v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 228
    .line 229
    invoke-virtual {v5}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    sub-int/2addr v4, v5

    .line 234
    if-eqz v2, :cond_8

    .line 235
    .line 236
    if-eqz v0, :cond_8

    .line 237
    .line 238
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    invoke-virtual {v3}, Landroid/view/View;->getPaddingRight()I

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    sub-int/2addr v0, v2

    .line 247
    add-int/2addr v4, v0

    .line 248
    :cond_8
    iput v4, v1, Landroid/graphics/Rect;->right:I

    .line 249
    .line 250
    goto :goto_1

    .line 251
    :cond_9
    iget v0, p5, Landroid/graphics/Rect;->left:I

    .line 252
    .line 253
    iget-object v2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 254
    .line 255
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    add-int/2addr v2, v0

    .line 260
    iput v2, v1, Landroid/graphics/Rect;->left:I

    .line 261
    .line 262
    iget v0, p5, Landroid/graphics/Rect;->top:I

    .line 263
    .line 264
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->A()I

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    sub-int/2addr v0, v2

    .line 269
    iput v0, v1, Landroid/graphics/Rect;->top:I

    .line 270
    .line 271
    iget v0, p5, Landroid/graphics/Rect;->right:I

    .line 272
    .line 273
    iget-object v2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 274
    .line 275
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    sub-int/2addr v0, v2

    .line 280
    iput v0, v1, Landroid/graphics/Rect;->right:I

    .line 281
    .line 282
    goto :goto_1

    .line 283
    :cond_a
    iget v4, p5, Landroid/graphics/Rect;->left:I

    .line 284
    .line 285
    iget-object v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 286
    .line 287
    invoke-virtual {v5}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    .line 288
    .line 289
    .line 290
    move-result v5

    .line 291
    add-int/2addr v5, v4

    .line 292
    if-eqz v2, :cond_b

    .line 293
    .line 294
    if-nez v0, :cond_b

    .line 295
    .line 296
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 297
    .line 298
    .line 299
    move-result v4

    .line 300
    sub-int/2addr v5, v4

    .line 301
    invoke-virtual {v3}, Landroid/view/View;->getPaddingLeft()I

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    add-int/2addr v5, v4

    .line 306
    :cond_b
    iput v5, v1, Landroid/graphics/Rect;->left:I

    .line 307
    .line 308
    iget v4, p5, Landroid/graphics/Rect;->top:I

    .line 309
    .line 310
    iget v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->v:I

    .line 311
    .line 312
    add-int/2addr v4, v5

    .line 313
    iput v4, v1, Landroid/graphics/Rect;->top:I

    .line 314
    .line 315
    iget v4, p5, Landroid/graphics/Rect;->right:I

    .line 316
    .line 317
    iget-object v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 318
    .line 319
    invoke-virtual {v5}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    .line 320
    .line 321
    .line 322
    move-result v5

    .line 323
    sub-int/2addr v4, v5

    .line 324
    if-eqz v2, :cond_c

    .line 325
    .line 326
    if-eqz v0, :cond_c

    .line 327
    .line 328
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 329
    .line 330
    .line 331
    move-result v0

    .line 332
    invoke-virtual {v3}, Landroid/view/View;->getPaddingRight()I

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    sub-int/2addr v0, v2

    .line 337
    add-int/2addr v4, v0

    .line 338
    :cond_c
    iput v4, v1, Landroid/graphics/Rect;->right:I

    .line 339
    .line 340
    :goto_1
    iget v0, v1, Landroid/graphics/Rect;->left:I

    .line 341
    .line 342
    iget v2, v1, Landroid/graphics/Rect;->top:I

    .line 343
    .line 344
    iget v3, v1, Landroid/graphics/Rect;->right:I

    .line 345
    .line 346
    iget v4, v1, Landroid/graphics/Rect;->bottom:I

    .line 347
    .line 348
    iget-object v5, p3, Lׅ/zm;->х:Landroid/graphics/Rect;

    .line 349
    .line 350
    iget v6, v5, Landroid/graphics/Rect;->left:I

    .line 351
    .line 352
    if-ne v6, v0, :cond_d

    .line 353
    .line 354
    iget v6, v5, Landroid/graphics/Rect;->top:I

    .line 355
    .line 356
    if-ne v6, v2, :cond_d

    .line 357
    .line 358
    iget v6, v5, Landroid/graphics/Rect;->right:I

    .line 359
    .line 360
    if-ne v6, v3, :cond_d

    .line 361
    .line 362
    iget v6, v5, Landroid/graphics/Rect;->bottom:I

    .line 363
    .line 364
    if-ne v6, v4, :cond_d

    .line 365
    .line 366
    goto :goto_2

    .line 367
    :cond_d
    invoke-virtual {v5, v0, v2, v3, v4}, Landroid/graphics/Rect;->set(IIII)V

    .line 368
    .line 369
    .line 370
    iput-boolean p4, p3, Lׅ/zm;->e:Z

    .line 371
    .line 372
    invoke-virtual {p3}, Lׅ/zm;->Х()V

    .line 373
    .line 374
    .line 375
    :goto_2
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 376
    .line 377
    if-eqz v0, :cond_11

    .line 378
    .line 379
    iget-object v0, p3, Lׅ/zm;->g:Landroid/text/TextPaint;

    .line 380
    .line 381
    iget v2, p3, Lׅ/zm;->y:F

    .line 382
    .line 383
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 384
    .line 385
    .line 386
    iget-object v2, p3, Lׅ/zm;->O:Landroid/graphics/Typeface;

    .line 387
    .line 388
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 389
    .line 390
    .line 391
    const/4 v2, 0x0

    .line 392
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v0}, Landroid/graphics/Paint;->ascent()F

    .line 396
    .line 397
    .line 398
    move-result v0

    .line 399
    neg-float v0, v0

    .line 400
    iget v2, p5, Landroid/graphics/Rect;->left:I

    .line 401
    .line 402
    iget-object v3, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 403
    .line 404
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    .line 405
    .line 406
    .line 407
    move-result v3

    .line 408
    add-int/2addr v3, v2

    .line 409
    iput v3, v1, Landroid/graphics/Rect;->left:I

    .line 410
    .line 411
    if-ne p2, p4, :cond_e

    .line 412
    .line 413
    iget-object v2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 414
    .line 415
    invoke-virtual {v2}, Landroid/widget/TextView;->getMinLines()I

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    if-gt v2, p4, :cond_e

    .line 420
    .line 421
    invoke-virtual {p5}, Landroid/graphics/Rect;->centerY()I

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    int-to-float v2, v2

    .line 426
    const/high16 v3, 0x40000000    # 2.0f

    .line 427
    .line 428
    div-float v3, v0, v3

    .line 429
    .line 430
    sub-float/2addr v2, v3

    .line 431
    float-to-int v2, v2

    .line 432
    goto :goto_3

    .line 433
    :cond_e
    iget v2, p5, Landroid/graphics/Rect;->top:I

    .line 434
    .line 435
    iget-object v3, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 436
    .line 437
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundPaddingTop()I

    .line 438
    .line 439
    .line 440
    move-result v3

    .line 441
    add-int/2addr v2, v3

    .line 442
    :goto_3
    iput v2, v1, Landroid/graphics/Rect;->top:I

    .line 443
    .line 444
    iget v2, p5, Landroid/graphics/Rect;->right:I

    .line 445
    .line 446
    iget-object v3, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 447
    .line 448
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    .line 449
    .line 450
    .line 451
    move-result v3

    .line 452
    sub-int/2addr v2, v3

    .line 453
    iput v2, v1, Landroid/graphics/Rect;->right:I

    .line 454
    .line 455
    if-ne p2, p4, :cond_f

    .line 456
    .line 457
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 458
    .line 459
    invoke-virtual {p2}, Landroid/widget/TextView;->getMinLines()I

    .line 460
    .line 461
    .line 462
    move-result p2

    .line 463
    if-gt p2, p4, :cond_f

    .line 464
    .line 465
    iget p2, v1, Landroid/graphics/Rect;->top:I

    .line 466
    .line 467
    int-to-float p2, p2

    .line 468
    add-float/2addr p2, v0

    .line 469
    float-to-int p2, p2

    .line 470
    goto :goto_4

    .line 471
    :cond_f
    iget p2, p5, Landroid/graphics/Rect;->bottom:I

    .line 472
    .line 473
    iget-object p5, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 474
    .line 475
    invoke-virtual {p5}, Landroid/widget/TextView;->getCompoundPaddingBottom()I

    .line 476
    .line 477
    .line 478
    move-result p5

    .line 479
    sub-int/2addr p2, p5

    .line 480
    :goto_4
    iput p2, v1, Landroid/graphics/Rect;->bottom:I

    .line 481
    .line 482
    iget p5, v1, Landroid/graphics/Rect;->left:I

    .line 483
    .line 484
    iget v0, v1, Landroid/graphics/Rect;->top:I

    .line 485
    .line 486
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 487
    .line 488
    iget-object v2, p3, Lׅ/zm;->A:Landroid/graphics/Rect;

    .line 489
    .line 490
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 491
    .line 492
    if-ne v3, p5, :cond_10

    .line 493
    .line 494
    iget v3, v2, Landroid/graphics/Rect;->top:I

    .line 495
    .line 496
    if-ne v3, v0, :cond_10

    .line 497
    .line 498
    iget v3, v2, Landroid/graphics/Rect;->right:I

    .line 499
    .line 500
    if-ne v3, v1, :cond_10

    .line 501
    .line 502
    iget v3, v2, Landroid/graphics/Rect;->bottom:I

    .line 503
    .line 504
    if-ne v3, p2, :cond_10

    .line 505
    .line 506
    goto :goto_5

    .line 507
    :cond_10
    invoke-virtual {v2, p5, v0, v1, p2}, Landroid/graphics/Rect;->set(IIII)V

    .line 508
    .line 509
    .line 510
    iput-boolean p4, p3, Lׅ/zm;->e:Z

    .line 511
    .line 512
    invoke-virtual {p3}, Lׅ/zm;->Х()V

    .line 513
    .line 514
    .line 515
    :goto_5
    invoke-virtual {p3}, Lׅ/zm;->X()V

    .line 516
    .line 517
    .line 518
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 519
    .line 520
    .line 521
    move-result p2

    .line 522
    if-eqz p2, :cond_13

    .line 523
    .line 524
    iget-boolean p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 525
    .line 526
    if-nez p2, :cond_13

    .line 527
    .line 528
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->К()V

    .line 529
    .line 530
    .line 531
    return-void

    .line 532
    :cond_11
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 533
    .line 534
    invoke-direct {p2}, Ljava/lang/IllegalStateException;-><init>()V

    .line 535
    .line 536
    .line 537
    throw p2

    .line 538
    :cond_12
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 539
    .line 540
    invoke-direct {p2}, Ljava/lang/IllegalStateException;-><init>()V

    .line 541
    .line 542
    .line 543
    throw p2

    .line 544
    :cond_13
    return-void
.end method

.method public final onMeasure(II)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-ge v0, p1, :cond_1

    .line 33
    .line 34
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 35
    .line 36
    invoke-virtual {p2, p1}, Landroid/view/View;->setMinimumHeight(I)V

    .line 37
    .line 38
    .line 39
    const/4 p2, 0x1

    .line 40
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->e()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p2, :cond_2

    .line 45
    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 49
    .line 50
    new-instance p2, Lׅ/q02;

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    invoke-direct {p2, p0, v0}, Lׅ/q02;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 57
    .line 58
    .line 59
    :cond_3
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 60
    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/widget/TextView;->getGravity()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 72
    .line 73
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setGravity(I)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 77
    .line 78
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 79
    .line 80
    invoke-virtual {p2}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundPaddingTop()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 91
    .line 92
    invoke-virtual {v1}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 97
    .line 98
    invoke-virtual {v2}, Landroid/widget/TextView;->getCompoundPaddingBottom()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    invoke-virtual {p1, p2, v0, v1, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 103
    .line 104
    .line 105
    :cond_4
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->j()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;

    .line 10
    .line 11
    iget-object v0, p1, Landroidx/customview/view/AbsSavedState;->B:Landroid/os/Parcelable;

    .line 12
    .line 13
    invoke-super {p0, v0}, Landroid/widget/LinearLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->X:Ljava/lang/CharSequence;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->p(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    iget-boolean v0, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->x:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Lׅ/q02;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, p0, v1}, Lׅ/q02;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->y:Ljava/lang/CharSequence;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->C(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->K:Ljava/lang/CharSequence;

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->о(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->H:Ljava/lang/CharSequence;

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/TextInputLayout;->c(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/widget/LinearLayout;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Landroidx/customview/view/AbsSavedState;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/sf0;->х()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->X()Ljava/lang/CharSequence;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->X:Ljava/lang/CharSequence;

    .line 23
    .line 24
    :cond_0
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 29
    .line 30
    iget-boolean v2, v2, Lcom/google/android/material/internal/CheckableImageButton;->y:Z

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v2, 0x0

    .line 37
    :goto_0
    iput-boolean v2, v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->x:Z

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->x()Ljava/lang/CharSequence;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->y:Ljava/lang/CharSequence;

    .line 44
    .line 45
    iget-boolean v2, v0, Lׅ/sf0;->р:Z

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    iget-object v0, v0, Lׅ/sf0;->P:Ljava/lang/CharSequence;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move-object v0, v3

    .line 54
    :goto_1
    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->K:Ljava/lang/CharSequence;

    .line 55
    .line 56
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 57
    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->С:Ljava/lang/CharSequence;

    .line 61
    .line 62
    :cond_3
    iput-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->H:Ljava/lang/CharSequence;

    .line 63
    .line 64
    return-object v1
.end method

.method public final p(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/sf0;->К:Z

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->О(Z)V

    .line 16
    .line 17
    .line 18
    :cond_1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_3

    .line 23
    .line 24
    invoke-virtual {v0}, Lׅ/sf0;->А()V

    .line 25
    .line 26
    .line 27
    iput-object p1, v0, Lׅ/sf0;->у:Ljava/lang/CharSequence;

    .line 28
    .line 29
    iget-object v1, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 30
    .line 31
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    iget v1, v0, Lׅ/sf0;->x:I

    .line 35
    .line 36
    if-eq v1, v2, :cond_2

    .line 37
    .line 38
    iput v2, v0, Lׅ/sf0;->y:I

    .line 39
    .line 40
    :cond_2
    iget v2, v0, Lׅ/sf0;->y:I

    .line 41
    .line 42
    iget-object v3, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 43
    .line 44
    invoke-virtual {v0, v3, p1}, Lׅ/sf0;->y(Lׅ/g8;Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-virtual {v0, v1, v2, p1}, Lׅ/sf0;->у(IIZ)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    invoke-virtual {v0}, Lׅ/sf0;->X()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final q()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 2
    .line 3
    if-eqz v0, :cond_1f

    .line 4
    .line 5
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_c

    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/view/View;->hasFocus()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 33
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->isHovered()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_4

    .line 38
    .line 39
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 40
    .line 41
    if-eqz v3, :cond_3

    .line 42
    .line 43
    invoke-virtual {v3}, Landroid/view/View;->isHovered()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    const/4 v3, 0x0

    .line 51
    goto :goto_3

    .line 52
    :cond_4
    :goto_2
    const/4 v3, 0x1

    .line 53
    :goto_3
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    const/4 v5, -0x1

    .line 58
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 59
    .line 60
    if-nez v4, :cond_5

    .line 61
    .line 62
    iget v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->v0:I

    .line 63
    .line 64
    iput v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 65
    .line 66
    goto :goto_5

    .line 67
    :cond_5
    invoke-virtual {v6}, Lׅ/sf0;->х()Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_8

    .line 72
    .line 73
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 74
    .line 75
    if-eqz v4, :cond_6

    .line 76
    .line 77
    invoke-virtual {p0, v0, v3}, Lcom/google/android/material/textfield/TextInputLayout;->l(ZZ)V

    .line 78
    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_6
    iget-object v4, v6, Lׅ/sf0;->K:Lׅ/g8;

    .line 82
    .line 83
    if-eqz v4, :cond_7

    .line 84
    .line 85
    invoke-virtual {v4}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    goto :goto_4

    .line 90
    :cond_7
    const/4 v4, -0x1

    .line 91
    :goto_4
    iput v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_8
    iget-boolean v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 95
    .line 96
    if-eqz v4, :cond_a

    .line 97
    .line 98
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 99
    .line 100
    if-eqz v4, :cond_a

    .line 101
    .line 102
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 103
    .line 104
    if-eqz v7, :cond_9

    .line 105
    .line 106
    invoke-virtual {p0, v0, v3}, Lcom/google/android/material/textfield/TextInputLayout;->l(ZZ)V

    .line 107
    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_9
    invoke-virtual {v4}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    iput v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_a
    if-eqz v0, :cond_b

    .line 118
    .line 119
    iget v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    .line 120
    .line 121
    iput v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_b
    if-eqz v3, :cond_c

    .line 125
    .line 126
    iget v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->o0:I

    .line 127
    .line 128
    iput v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 129
    .line 130
    goto :goto_5

    .line 131
    :cond_c
    iget v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->n0:I

    .line 132
    .line 133
    iput v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 134
    .line 135
    :goto_5
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 136
    .line 137
    invoke-virtual {v4}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    if-eqz v7, :cond_d

    .line 142
    .line 143
    iget-boolean v7, v6, Lׅ/sf0;->К:Z

    .line 144
    .line 145
    if-eqz v7, :cond_d

    .line 146
    .line 147
    invoke-virtual {v6}, Lׅ/sf0;->х()Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-eqz v7, :cond_d

    .line 152
    .line 153
    const/4 v7, 0x1

    .line 154
    goto :goto_6

    .line 155
    :cond_d
    const/4 v7, 0x0

    .line 156
    :goto_6
    invoke-virtual {p0, v7}, Lcom/google/android/material/textfield/TextInputLayout;->O(Z)V

    .line 157
    .line 158
    .line 159
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->k0:Landroid/content/res/ColorStateList;

    .line 160
    .line 161
    invoke-virtual {p0, v4, v7}, Lcom/google/android/material/textfield/TextInputLayout;->Н(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 162
    .line 163
    .line 164
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->L:Lcom/google/android/material/internal/CheckableImageButton;

    .line 165
    .line 166
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    .line 167
    .line 168
    invoke-virtual {p0, v4, v7}, Lcom/google/android/material/textfield/TextInputLayout;->Н(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 169
    .line 170
    .line 171
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 172
    .line 173
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 174
    .line 175
    invoke-virtual {p0, v7, v4}, Lcom/google/android/material/textfield/TextInputLayout;->Н(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->Х()Lׅ/x00;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    instance-of v4, v4, Lׅ/jy;

    .line 186
    .line 187
    if-eqz v4, :cond_10

    .line 188
    .line 189
    invoke-virtual {v6}, Lׅ/sf0;->х()Z

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    if-eqz v4, :cond_f

    .line 194
    .line 195
    invoke-virtual {v7}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    if-eqz v4, :cond_f

    .line 200
    .line 201
    invoke-virtual {v7}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-static {v4}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    iget-object v6, v6, Lׅ/sf0;->K:Lׅ/g8;

    .line 214
    .line 215
    if-eqz v6, :cond_e

    .line 216
    .line 217
    invoke-virtual {v6}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    goto :goto_7

    .line 222
    :cond_e
    const/4 v6, -0x1

    .line 223
    :goto_7
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v7, v4}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 227
    .line 228
    .line 229
    goto :goto_8

    .line 230
    :cond_f
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 231
    .line 232
    .line 233
    :cond_10
    :goto_8
    iget v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 234
    .line 235
    if-eqz v0, :cond_11

    .line 236
    .line 237
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 238
    .line 239
    .line 240
    move-result v6

    .line 241
    if-eqz v6, :cond_11

    .line 242
    .line 243
    iget v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->D:I

    .line 244
    .line 245
    iput v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 246
    .line 247
    goto :goto_9

    .line 248
    :cond_11
    iget v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->z:I

    .line 249
    .line 250
    iput v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 251
    .line 252
    :goto_9
    iget v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 253
    .line 254
    const/4 v7, 0x2

    .line 255
    if-eq v6, v4, :cond_13

    .line 256
    .line 257
    iget v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 258
    .line 259
    if-ne v4, v7, :cond_13

    .line 260
    .line 261
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    if-eqz v4, :cond_13

    .line 266
    .line 267
    iget-boolean v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 268
    .line 269
    if-nez v4, :cond_13

    .line 270
    .line 271
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    if-eqz v4, :cond_12

    .line 276
    .line 277
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 278
    .line 279
    check-cast v4, Lׅ/lr;

    .line 280
    .line 281
    const/4 v6, 0x0

    .line 282
    invoke-virtual {v4, v6, v6, v6, v6}, Lׅ/lr;->P(FFFF)V

    .line 283
    .line 284
    .line 285
    :cond_12
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->К()V

    .line 286
    .line 287
    .line 288
    :cond_13
    iget v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 289
    .line 290
    if-ne v4, v2, :cond_17

    .line 291
    .line 292
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 293
    .line 294
    .line 295
    move-result v4

    .line 296
    if-nez v4, :cond_14

    .line 297
    .line 298
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->s0:I

    .line 299
    .line 300
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 301
    .line 302
    goto :goto_a

    .line 303
    :cond_14
    if-eqz v3, :cond_15

    .line 304
    .line 305
    if-nez v0, :cond_15

    .line 306
    .line 307
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->u0:I

    .line 308
    .line 309
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 310
    .line 311
    goto :goto_a

    .line 312
    :cond_15
    if-eqz v0, :cond_16

    .line 313
    .line 314
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->t0:I

    .line 315
    .line 316
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 317
    .line 318
    goto :goto_a

    .line 319
    :cond_16
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->r0:I

    .line 320
    .line 321
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 322
    .line 323
    :cond_17
    :goto_a
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 324
    .line 325
    if-nez v0, :cond_18

    .line 326
    .line 327
    goto/16 :goto_c

    .line 328
    .line 329
    :cond_18
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->s:Lׅ/lu1;

    .line 330
    .line 331
    invoke-virtual {v0, v3}, Lׅ/nq0;->В(Lׅ/lu1;)V

    .line 332
    .line 333
    .line 334
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 335
    .line 336
    if-ne v0, v7, :cond_19

    .line 337
    .line 338
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 339
    .line 340
    if-le v0, v5, :cond_19

    .line 341
    .line 342
    iget v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 343
    .line 344
    if-eqz v3, :cond_19

    .line 345
    .line 346
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 347
    .line 348
    int-to-float v0, v0

    .line 349
    iget-object v6, v4, Lׅ/nq0;->B:Lׅ/mq0;

    .line 350
    .line 351
    iput v0, v6, Lׅ/mq0;->у:F

    .line 352
    .line 353
    invoke-virtual {v4}, Lׅ/nq0;->invalidateSelf()V

    .line 354
    .line 355
    .line 356
    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    iget-object v3, v4, Lׅ/nq0;->B:Lׅ/mq0;

    .line 361
    .line 362
    iget-object v6, v3, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 363
    .line 364
    if-eq v6, v0, :cond_19

    .line 365
    .line 366
    iput-object v0, v3, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 367
    .line 368
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    invoke-virtual {v4, v0}, Lׅ/nq0;->onStateChange([I)Z

    .line 373
    .line 374
    .line 375
    :cond_19
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 376
    .line 377
    iget v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 378
    .line 379
    if-ne v3, v2, :cond_1b

    .line 380
    .line 381
    const v0, 0x7f01099b

    .line 382
    .line 383
    .line 384
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    invoke-static {v2, v0}, Lׅ/uh;->a0(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    if-eqz v0, :cond_1a

    .line 393
    .line 394
    iget v1, v0, Landroid/util/TypedValue;->data:I

    .line 395
    .line 396
    :cond_1a
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 397
    .line 398
    invoke-static {v0, v1}, Lׅ/gn;->Х(II)I

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    :cond_1b
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 403
    .line 404
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 405
    .line 406
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    invoke-virtual {v1, v0}, Lׅ/nq0;->К(Landroid/content/res/ColorStateList;)V

    .line 411
    .line 412
    .line 413
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 414
    .line 415
    const/4 v1, 0x3

    .line 416
    if-ne v0, v1, :cond_1c

    .line 417
    .line 418
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 419
    .line 420
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 425
    .line 426
    .line 427
    :cond_1c
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/nq0;

    .line 428
    .line 429
    if-nez v0, :cond_1d

    .line 430
    .line 431
    goto :goto_b

    .line 432
    :cond_1d
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 433
    .line 434
    if-le v1, v5, :cond_1e

    .line 435
    .line 436
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 437
    .line 438
    if-eqz v1, :cond_1e

    .line 439
    .line 440
    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    invoke-virtual {v0, v1}, Lׅ/nq0;->К(Landroid/content/res/ColorStateList;)V

    .line 445
    .line 446
    .line 447
    :cond_1e
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 448
    .line 449
    .line 450
    :goto_b
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 451
    .line 452
    .line 453
    :cond_1f
    :goto_c
    return-void
.end method

.method public final setEnabled(Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/google/android/material/textfield/TextInputLayout;->K(Landroid/view/ViewGroup;Z)V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->setEnabled(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final x()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->m:Ljava/lang/CharSequence;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public final y()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final В(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 2
    .line 3
    iget v1, v0, Lׅ/zm;->А:F

    .line 4
    .line 5
    cmpl-float v1, v1, p1

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    new-instance v1, Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    invoke-direct {v1}, Landroid/animation/ValueAnimator;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 20
    .line 21
    sget-object v2, Lׅ/u5;->B:Lׅ/s40;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 27
    .line 28
    const-wide/16 v2, 0xa7

    .line 29
    .line 30
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 34
    .line 35
    new-instance v2, Lׅ/kh;

    .line 36
    .line 37
    const/4 v3, 0x3

    .line 38
    invoke-direct {v2, v3, p0}, Lׅ/kh;-><init>(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 45
    .line 46
    iget v0, v0, Lׅ/zm;->А:F

    .line 47
    .line 48
    const/4 v2, 0x2

    .line 49
    new-array v2, v2, [F

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    aput v0, v2, v3

    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    aput p1, v2, v0

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final К()V
    .locals 13

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/widget/TextView;->getGravity()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 21
    .line 22
    iget-object v3, v2, Lׅ/zm;->C:Ljava/lang/CharSequence;

    .line 23
    .line 24
    iget-object v4, v2, Lׅ/zm;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 25
    .line 26
    sget-object v5, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 27
    .line 28
    invoke-virtual {v4}, Landroid/view/View;->getLayoutDirection()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x1

    .line 33
    if-ne v4, v5, :cond_1

    .line 34
    .line 35
    sget-object v4, Lׅ/n02;->A:Lׅ/lw0;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    sget-object v4, Lׅ/n02;->А:Lׅ/lw0;

    .line 39
    .line 40
    :goto_0
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    invoke-virtual {v4, v3, v6}, Lׅ/lw0;->х(Ljava/lang/CharSequence;I)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    iput-boolean v3, v2, Lׅ/zm;->c:Z

    .line 49
    .line 50
    iget-object v4, v2, Lׅ/zm;->х:Landroid/graphics/Rect;

    .line 51
    .line 52
    const/high16 v6, 0x40000000    # 2.0f

    .line 53
    .line 54
    const/4 v7, 0x5

    .line 55
    const v8, 0x800005

    .line 56
    .line 57
    .line 58
    const/16 v9, 0x11

    .line 59
    .line 60
    if-eq v1, v9, :cond_7

    .line 61
    .line 62
    and-int/lit8 v10, v1, 0x7

    .line 63
    .line 64
    if-ne v10, v5, :cond_2

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_2
    and-int v10, v1, v8

    .line 68
    .line 69
    if-eq v10, v8, :cond_5

    .line 70
    .line 71
    and-int/lit8 v10, v1, 0x5

    .line 72
    .line 73
    if-ne v10, v7, :cond_3

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_3
    if-eqz v3, :cond_4

    .line 77
    .line 78
    iget v10, v4, Landroid/graphics/Rect;->right:I

    .line 79
    .line 80
    int-to-float v10, v10

    .line 81
    iget v11, v2, Lׅ/zm;->r:F

    .line 82
    .line 83
    :goto_1
    sub-float/2addr v10, v11

    .line 84
    goto :goto_5

    .line 85
    :cond_4
    iget v10, v4, Landroid/graphics/Rect;->left:I

    .line 86
    .line 87
    :goto_2
    int-to-float v10, v10

    .line 88
    goto :goto_5

    .line 89
    :cond_5
    :goto_3
    if-eqz v3, :cond_6

    .line 90
    .line 91
    iget v10, v4, Landroid/graphics/Rect;->left:I

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_6
    iget v10, v4, Landroid/graphics/Rect;->right:I

    .line 95
    .line 96
    int-to-float v10, v10

    .line 97
    iget v11, v2, Lׅ/zm;->r:F

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_7
    :goto_4
    int-to-float v10, v0

    .line 101
    div-float/2addr v10, v6

    .line 102
    iget v11, v2, Lׅ/zm;->r:F

    .line 103
    .line 104
    div-float/2addr v11, v6

    .line 105
    goto :goto_1

    .line 106
    :goto_5
    iget-object v11, p0, Lcom/google/android/material/textfield/TextInputLayout;->J:Landroid/graphics/RectF;

    .line 107
    .line 108
    iput v10, v11, Landroid/graphics/RectF;->left:F

    .line 109
    .line 110
    iget v12, v4, Landroid/graphics/Rect;->top:I

    .line 111
    .line 112
    int-to-float v12, v12

    .line 113
    iput v12, v11, Landroid/graphics/RectF;->top:F

    .line 114
    .line 115
    if-eq v1, v9, :cond_d

    .line 116
    .line 117
    and-int/lit8 v9, v1, 0x7

    .line 118
    .line 119
    if-ne v9, v5, :cond_8

    .line 120
    .line 121
    goto :goto_9

    .line 122
    :cond_8
    and-int v0, v1, v8

    .line 123
    .line 124
    if-eq v0, v8, :cond_b

    .line 125
    .line 126
    and-int/lit8 v0, v1, 0x5

    .line 127
    .line 128
    if-ne v0, v7, :cond_9

    .line 129
    .line 130
    goto :goto_8

    .line 131
    :cond_9
    if-eqz v3, :cond_a

    .line 132
    .line 133
    iget v0, v4, Landroid/graphics/Rect;->right:I

    .line 134
    .line 135
    :goto_6
    int-to-float v0, v0

    .line 136
    goto :goto_a

    .line 137
    :cond_a
    iget v0, v2, Lׅ/zm;->r:F

    .line 138
    .line 139
    :goto_7
    add-float/2addr v0, v10

    .line 140
    goto :goto_a

    .line 141
    :cond_b
    :goto_8
    if-eqz v3, :cond_c

    .line 142
    .line 143
    iget v0, v2, Lׅ/zm;->r:F

    .line 144
    .line 145
    goto :goto_7

    .line 146
    :cond_c
    iget v0, v4, Landroid/graphics/Rect;->right:I

    .line 147
    .line 148
    goto :goto_6

    .line 149
    :cond_d
    :goto_9
    int-to-float v0, v0

    .line 150
    div-float/2addr v0, v6

    .line 151
    iget v1, v2, Lׅ/zm;->r:F

    .line 152
    .line 153
    div-float/2addr v1, v6

    .line 154
    add-float/2addr v0, v1

    .line 155
    :goto_a
    iput v0, v11, Landroid/graphics/RectF;->right:F

    .line 156
    .line 157
    invoke-virtual {v2}, Lׅ/zm;->А()F

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    add-float/2addr v0, v12

    .line 162
    iput v0, v11, Landroid/graphics/RectF;->bottom:F

    .line 163
    .line 164
    iget v0, v11, Landroid/graphics/RectF;->left:F

    .line 165
    .line 166
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->t:I

    .line 167
    .line 168
    int-to-float v1, v1

    .line 169
    sub-float/2addr v0, v1

    .line 170
    iput v0, v11, Landroid/graphics/RectF;->left:F

    .line 171
    .line 172
    iget v0, v11, Landroid/graphics/RectF;->right:F

    .line 173
    .line 174
    add-float/2addr v0, v1

    .line 175
    iput v0, v11, Landroid/graphics/RectF;->right:F

    .line 176
    .line 177
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    neg-int v0, v0

    .line 182
    int-to-float v0, v0

    .line 183
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    neg-int v1, v1

    .line 188
    int-to-float v1, v1

    .line 189
    invoke-virtual {v11}, Landroid/graphics/RectF;->height()F

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    div-float/2addr v2, v6

    .line 194
    sub-float/2addr v1, v2

    .line 195
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 196
    .line 197
    int-to-float v2, v2

    .line 198
    add-float/2addr v1, v2

    .line 199
    invoke-virtual {v11, v0, v1}, Landroid/graphics/RectF;->offset(FF)V

    .line 200
    .line 201
    .line 202
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 203
    .line 204
    check-cast v0, Lׅ/lr;

    .line 205
    .line 206
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    iget v1, v11, Landroid/graphics/RectF;->left:F

    .line 210
    .line 211
    iget v2, v11, Landroid/graphics/RectF;->top:F

    .line 212
    .line 213
    iget v3, v11, Landroid/graphics/RectF;->right:F

    .line 214
    .line 215
    iget v4, v11, Landroid/graphics/RectF;->bottom:F

    .line 216
    .line 217
    invoke-virtual {v0, v1, v2, v3, v4}, Lׅ/lr;->P(FFFF)V

    .line 218
    .line 219
    .line 220
    return-void
.end method

.method public final Н(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getDrawableState()[I

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    array-length v3, v1

    .line 29
    array-length v4, v1

    .line 30
    array-length v5, v2

    .line 31
    add-int/2addr v4, v5

    .line 32
    invoke-static {v1, v4}, Ljava/util/Arrays;->copyOf([II)[I

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const/4 v4, 0x0

    .line 37
    array-length v5, v2

    .line 38
    invoke-static {v2, v4, v1, v3, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {p2, v1, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    invoke-static {v0}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    :goto_0
    return-void
.end method

.method public final О(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/sf0;->B:Lcom/google/android/material/textfield/TextInputLayout;

    .line 4
    .line 5
    iget-boolean v2, v0, Lׅ/sf0;->К:Z

    .line 6
    .line 7
    if-ne v2, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Lׅ/sf0;->А()V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    if-eqz p1, :cond_4

    .line 16
    .line 17
    new-instance v1, Lׅ/g8;

    .line 18
    .line 19
    iget-object v4, v0, Lׅ/sf0;->В:Landroid/content/Context;

    .line 20
    .line 21
    invoke-direct {v1, v4, v3, v2}, Lׅ/g8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 22
    .line 23
    .line 24
    iput-object v1, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 25
    .line 26
    const v3, 0x7f0d080a

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v3}, Landroid/view/View;->setId(I)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 33
    .line 34
    const/4 v3, 0x5

    .line 35
    invoke-virtual {v1, v3}, Landroid/view/View;->setTextAlignment(I)V

    .line 36
    .line 37
    .line 38
    iget v1, v0, Lׅ/sf0;->H:I

    .line 39
    .line 40
    iput v1, v0, Lׅ/sf0;->H:I

    .line 41
    .line 42
    iget-object v3, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    iget-object v4, v0, Lׅ/sf0;->B:Lcom/google/android/material/textfield/TextInputLayout;

    .line 47
    .line 48
    invoke-virtual {v4, v3, v1}, Lcom/google/android/material/textfield/TextInputLayout;->a(Lׅ/g8;I)V

    .line 49
    .line 50
    .line 51
    :cond_1
    iget-object v1, v0, Lׅ/sf0;->Р:Landroid/content/res/ColorStateList;

    .line 52
    .line 53
    iput-object v1, v0, Lׅ/sf0;->Р:Landroid/content/res/ColorStateList;

    .line 54
    .line 55
    iget-object v3, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 56
    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-object v1, v0, Lׅ/sf0;->Н:Ljava/lang/CharSequence;

    .line 65
    .line 66
    iput-object v1, v0, Lׅ/sf0;->Н:Ljava/lang/CharSequence;

    .line 67
    .line 68
    iget-object v3, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 69
    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    invoke-virtual {v3, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    iget-object v1, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 76
    .line 77
    const/4 v3, 0x4

    .line 78
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 79
    .line 80
    .line 81
    iget-object v1, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 82
    .line 83
    const/4 v3, 0x1

    .line 84
    invoke-virtual {v1, v3}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 85
    .line 86
    .line 87
    iget-object v1, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 88
    .line 89
    invoke-virtual {v0, v1, v2}, Lׅ/sf0;->В(Lׅ/g8;I)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    invoke-virtual {v0}, Lׅ/sf0;->X()V

    .line 94
    .line 95
    .line 96
    iget-object v4, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 97
    .line 98
    invoke-virtual {v0, v4, v2}, Lׅ/sf0;->x(Lׅ/g8;I)V

    .line 99
    .line 100
    .line 101
    iput-object v3, v0, Lׅ/sf0;->K:Lׅ/g8;

    .line 102
    .line 103
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->f()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->q()V

    .line 107
    .line 108
    .line 109
    :goto_0
    iput-boolean p1, v0, Lׅ/sf0;->К:Z

    .line 110
    .line 111
    return-void
.end method

.method public final Р(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Lׅ/cy0;->О(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 24
    .line 25
    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/textfield/TextInputLayout;->Н(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final Х()Lׅ/x00;
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->W:Landroid/util/SparseArray;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lׅ/x00;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/x00;

    .line 20
    .line 21
    return-object v0
.end method

.method public final о(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/sf0;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-boolean p1, v1, Lׅ/sf0;->р:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/TextInputLayout;->o(Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    iget-boolean v0, v1, Lׅ/sf0;->р:Z

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->o(Z)V

    .line 24
    .line 25
    .line 26
    :cond_2
    invoke-virtual {v1}, Lׅ/sf0;->А()V

    .line 27
    .line 28
    .line 29
    iput-object p1, v1, Lׅ/sf0;->P:Ljava/lang/CharSequence;

    .line 30
    .line 31
    iget-object v0, v1, Lׅ/sf0;->p:Lׅ/g8;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    iget v0, v1, Lׅ/sf0;->x:I

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    if-eq v0, v2, :cond_3

    .line 40
    .line 41
    iput v2, v1, Lׅ/sf0;->y:I

    .line 42
    .line 43
    :cond_3
    iget v2, v1, Lׅ/sf0;->y:I

    .line 44
    .line 45
    iget-object v3, v1, Lׅ/sf0;->p:Lׅ/g8;

    .line 46
    .line 47
    invoke-virtual {v1, v3, p1}, Lׅ/sf0;->y(Lׅ/g8;Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-virtual {v1, v0, v2, p1}, Lׅ/sf0;->у(IIZ)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final р(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq v0, p1, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/16 p1, 0x8

    .line 12
    .line 13
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->e()Z

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final с(Z)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    new-instance v1, Lׅ/g8;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v1, v2, v0, v3}, Lׅ/g8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 20
    .line 21
    const v0, 0x7f0d080c

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0}, Landroid/view/View;->setId(I)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Lׅ/g40;

    .line 28
    .line 29
    invoke-direct {v0}, Lׅ/g40;-><init>()V

    .line 30
    .line 31
    .line 32
    const-wide/16 v1, 0x57

    .line 33
    .line 34
    iput-wide v1, v0, Lׅ/q32;->X:J

    .line 35
    .line 36
    sget-object v4, Lׅ/u5;->В:Landroid/view/animation/LinearInterpolator;

    .line 37
    .line 38
    iput-object v4, v0, Lׅ/q32;->x:Landroid/animation/TimeInterpolator;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->d:Lׅ/g40;

    .line 41
    .line 42
    const-wide/16 v5, 0x43

    .line 43
    .line 44
    iput-wide v5, v0, Lׅ/q32;->A:J

    .line 45
    .line 46
    new-instance v0, Lׅ/g40;

    .line 47
    .line 48
    invoke-direct {v0}, Lׅ/g40;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-wide v1, v0, Lׅ/q32;->X:J

    .line 52
    .line 53
    iput-object v4, v0, Lׅ/q32;->x:Landroid/animation/TimeInterpolator;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->e:Lׅ/g40;

    .line 56
    .line 57
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 61
    .line 62
    .line 63
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->b:I

    .line 64
    .line 65
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->b:I

    .line 66
    .line 67
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 68
    .line 69
    if-eqz v1, :cond_1

    .line 70
    .line 71
    invoke-static {v1, v0}, Lׅ/l2;->s(Landroid/widget/TextView;I)V

    .line 72
    .line 73
    .line 74
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 75
    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 84
    .line 85
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 90
    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    const/16 v2, 0x8

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    :cond_3
    iput-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/g8;

    .line 99
    .line 100
    :cond_4
    :goto_0
    iput-boolean p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 101
    .line 102
    return-void
.end method

.method public final у()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 4
    .line 5
    if-eqz v2, :cond_3

    .line 6
    .line 7
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->s:Lׅ/lu1;

    .line 8
    .line 9
    if-eq v2, v0, :cond_2

    .line 10
    .line 11
    const/4 v4, 0x2

    .line 12
    if-ne v2, v4, :cond_1

    .line 13
    .line 14
    iget-boolean v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 19
    .line 20
    instance-of v4, v4, Lׅ/lr;

    .line 21
    .line 22
    if-nez v4, :cond_0

    .line 23
    .line 24
    new-instance v4, Lׅ/lr;

    .line 25
    .line 26
    invoke-direct {v4, v3}, Lׅ/lr;-><init>(Lׅ/lu1;)V

    .line 27
    .line 28
    .line 29
    iput-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v4, Lׅ/nq0;

    .line 33
    .line 34
    invoke-direct {v4, v3}, Lׅ/nq0;-><init>(Lׅ/lu1;)V

    .line 35
    .line 36
    .line 37
    iput-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 38
    .line 39
    :goto_0
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/nq0;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v3, " is illegal; only @BoxBackgroundMode constants are supported."

    .line 50
    .line 51
    invoke-static {v2, v3, v1}, Lׅ/fw1;->Х(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v0

    .line 59
    :cond_2
    new-instance v1, Lׅ/nq0;

    .line 60
    .line 61
    invoke-direct {v1, v3}, Lׅ/nq0;-><init>(Lׅ/lu1;)V

    .line 62
    .line 63
    .line 64
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 65
    .line 66
    new-instance v1, Lׅ/nq0;

    .line 67
    .line 68
    invoke-direct {v1}, Lׅ/nq0;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/nq0;

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 75
    .line 76
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/nq0;

    .line 77
    .line 78
    :goto_1
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 79
    .line 80
    if-eqz v1, :cond_4

    .line 81
    .line 82
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 83
    .line 84
    if-eqz v3, :cond_4

    .line 85
    .line 86
    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-nez v1, :cond_4

    .line 91
    .line 92
    if-eqz v2, :cond_4

    .line 93
    .line 94
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 95
    .line 96
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 97
    .line 98
    sget-object v4, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 99
    .line 100
    invoke-virtual {v1, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 101
    .line 102
    .line 103
    :cond_4
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->q()V

    .line 104
    .line 105
    .line 106
    const/high16 v1, 0x40000000    # 2.0f

    .line 107
    .line 108
    if-ne v2, v0, :cond_6

    .line 109
    .line 110
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    iget v3, v3, Landroid/content/res/Configuration;->fontScale:F

    .line 123
    .line 124
    cmpl-float v3, v3, v1

    .line 125
    .line 126
    if-ltz v3, :cond_5

    .line 127
    .line 128
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    const v4, 0x7f0b02c2

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    iput v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->v:I

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-static {v3}, Lׅ/qq0;->v(Landroid/content/Context;)Z

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-eqz v3, :cond_6

    .line 151
    .line 152
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    const v4, 0x7f0b02c1

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    iput v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->v:I

    .line 164
    .line 165
    :cond_6
    :goto_2
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 166
    .line 167
    if-eqz v3, :cond_9

    .line 168
    .line 169
    if-eq v2, v0, :cond_7

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    iget v0, v0, Landroid/content/res/Configuration;->fontScale:F

    .line 185
    .line 186
    cmpl-float v0, v0, v1

    .line 187
    .line 188
    if-ltz v0, :cond_8

    .line 189
    .line 190
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 191
    .line 192
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 193
    .line 194
    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    const v4, 0x7f0b02c0

    .line 203
    .line 204
    .line 205
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 210
    .line 211
    invoke-virtual {v4}, Landroid/view/View;->getPaddingEnd()I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    const v6, 0x7f0b02bf

    .line 220
    .line 221
    .line 222
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 223
    .line 224
    .line 225
    move-result v5

    .line 226
    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 227
    .line 228
    .line 229
    goto :goto_3

    .line 230
    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v0}, Lׅ/qq0;->v(Landroid/content/Context;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_9

    .line 239
    .line 240
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 241
    .line 242
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 243
    .line 244
    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    const v4, 0x7f0b02be

    .line 253
    .line 254
    .line 255
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 260
    .line 261
    invoke-virtual {v4}, Landroid/view/View;->getPaddingEnd()I

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    const v6, 0x7f0b02bd

    .line 270
    .line 271
    .line 272
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 277
    .line 278
    .line 279
    :cond_9
    :goto_3
    if-eqz v2, :cond_a

    .line 280
    .line 281
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->g()V

    .line 282
    .line 283
    .line 284
    :cond_a
    return-void
.end method

.method public final х()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->m:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 14
    .line 15
    instance-of v0, v0, Lׅ/lr;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method
