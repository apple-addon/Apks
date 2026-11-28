.class public abstract Luf/j;
.super Landroid/widget/FrameLayout;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Luf/j$c;,
        Luf/j$a;,
        Luf/j$b;
    }
.end annotation


# instance fields
.field public final a:Luf/f;

.field public final b:Luf/g;

.field public final c:Luf/h;

.field public d:Lo/g;

.field public e:Luf/j$b;

.field public f:Luf/j$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 12

    .line 1
    const v4, 0x7f1504ce

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2, p3, v4}, LIf/a;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 9
    .line 10
    .line 11
    new-instance p1, Luf/h;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    iput-boolean v6, p1, Luf/h;->b:Z

    .line 18
    .line 19
    iput-object p1, p0, Luf/j;->c:Luf/h;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v2, LWe/a;->K:[I

    .line 26
    .line 27
    const/16 v7, 0xc

    .line 28
    .line 29
    const/16 v8, 0xa

    .line 30
    .line 31
    filled-new-array {v7, v8}, [I

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    move-object v1, p2

    .line 36
    move v3, p3

    .line 37
    invoke-static/range {v0 .. v5}, Lrf/x;->e(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Lq/X;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    new-instance p3, Luf/f;

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {p0}, Luf/j;->getMaxItemCount()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    invoke-direct {p3, v0, v2, v5}, Luf/f;-><init>(Landroid/content/Context;Ljava/lang/Class;I)V

    .line 52
    .line 53
    .line 54
    iput-object p3, p0, Luf/j;->a:Luf/f;

    .line 55
    .line 56
    new-instance v2, Lcf/b;

    .line 57
    .line 58
    invoke-direct {v2, v0}, Lcf/b;-><init>(Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    iput-object v2, p0, Luf/j;->b:Luf/g;

    .line 62
    .line 63
    iput-object v2, p1, Luf/h;->a:Luf/g;

    .line 64
    .line 65
    const/4 v5, 0x1

    .line 66
    iput v5, p1, Luf/h;->c:I

    .line 67
    .line 68
    invoke-virtual {v2, p1}, Luf/g;->setPresenter(Luf/h;)V

    .line 69
    .line 70
    .line 71
    iget-object v9, p3, Landroidx/appcompat/view/menu/f;->a:Landroid/content/Context;

    .line 72
    .line 73
    invoke-virtual {p3, p1, v9}, Landroidx/appcompat/view/menu/f;->b(Landroidx/appcompat/view/menu/j;Landroid/content/Context;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    iget-object v9, p1, Luf/h;->a:Luf/g;

    .line 80
    .line 81
    iput-object p3, v9, Luf/g;->j0:Landroidx/appcompat/view/menu/f;

    .line 82
    .line 83
    iget-object v9, p2, Lq/X;->b:Landroid/content/res/TypedArray;

    .line 84
    .line 85
    const/4 v10, 0x6

    .line 86
    invoke-virtual {v9, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 87
    .line 88
    .line 89
    move-result v11

    .line 90
    if-eqz v11, :cond_0

    .line 91
    .line 92
    invoke-virtual {p2, v10}, Lq/X;->a(I)Landroid/content/res/ColorStateList;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    invoke-virtual {v2, v10}, Luf/g;->setIconTintList(Landroid/content/res/ColorStateList;)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    invoke-virtual {v2}, Luf/g;->c()Landroid/content/res/ColorStateList;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    invoke-virtual {v2, v10}, Luf/g;->setIconTintList(Landroid/content/res/ColorStateList;)V

    .line 105
    .line 106
    .line 107
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v10

    .line 111
    const v11, 0x7f070498

    .line 112
    .line 113
    .line 114
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 115
    .line 116
    .line 117
    move-result v10

    .line 118
    const/4 v11, 0x5

    .line 119
    invoke-virtual {v9, v11, v10}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 120
    .line 121
    .line 122
    move-result v10

    .line 123
    invoke-virtual {p0, v10}, Luf/j;->setItemIconSize(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v9, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    if-eqz v10, :cond_1

    .line 131
    .line 132
    invoke-virtual {v9, v7, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    invoke-virtual {p0, v7}, Luf/j;->setItemTextAppearanceInactive(I)V

    .line 137
    .line 138
    .line 139
    :cond_1
    invoke-virtual {v9, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    if-eqz v7, :cond_2

    .line 144
    .line 145
    invoke-virtual {v9, v8, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    invoke-virtual {p0, v7}, Luf/j;->setItemTextAppearanceActive(I)V

    .line 150
    .line 151
    .line 152
    :cond_2
    const/16 v7, 0xb

    .line 153
    .line 154
    invoke-virtual {v9, v7, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 155
    .line 156
    .line 157
    move-result v7

    .line 158
    invoke-virtual {p0, v7}, Luf/j;->setItemTextAppearanceActiveBoldEnabled(Z)V

    .line 159
    .line 160
    .line 161
    const/16 v7, 0xd

    .line 162
    .line 163
    invoke-virtual {v9, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 164
    .line 165
    .line 166
    move-result v8

    .line 167
    if-eqz v8, :cond_3

    .line 168
    .line 169
    invoke-virtual {p2, v7}, Lq/X;->a(I)Landroid/content/res/ColorStateList;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    invoke-virtual {p0, v7}, Luf/j;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    .line 174
    .line 175
    .line 176
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 177
    .line 178
    .line 179
    move-result-object v7

    .line 180
    invoke-static {v7}, Lnf/a;->a(Landroid/graphics/drawable/Drawable;)Landroid/content/res/ColorStateList;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    if-eqz v7, :cond_4

    .line 185
    .line 186
    if-eqz v8, :cond_6

    .line 187
    .line 188
    :cond_4
    invoke-static {v0, v1, v3, v4}, LBf/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;II)LBf/j$a;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {v1}, LBf/j$a;->a()LBf/j;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    new-instance v3, LBf/g;

    .line 197
    .line 198
    invoke-direct {v3, v1}, LBf/g;-><init>(LBf/j;)V

    .line 199
    .line 200
    .line 201
    if-eqz v8, :cond_5

    .line 202
    .line 203
    invoke-virtual {v3, v8}, LBf/g;->m(Landroid/content/res/ColorStateList;)V

    .line 204
    .line 205
    .line 206
    :cond_5
    invoke-virtual {v3, v0}, LBf/g;->k(Landroid/content/Context;)V

    .line 207
    .line 208
    .line 209
    sget-object v1, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 210
    .line 211
    invoke-virtual {p0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 212
    .line 213
    .line 214
    :cond_6
    const/16 v1, 0x8

    .line 215
    .line 216
    invoke-virtual {v9, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    if-eqz v3, :cond_7

    .line 221
    .line 222
    invoke-virtual {v9, v1, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    invoke-virtual {p0, v1}, Luf/j;->setItemPaddingTop(I)V

    .line 227
    .line 228
    .line 229
    :cond_7
    const/4 v1, 0x7

    .line 230
    invoke-virtual {v9, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 231
    .line 232
    .line 233
    move-result v3

    .line 234
    if-eqz v3, :cond_8

    .line 235
    .line 236
    invoke-virtual {v9, v1, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    invoke-virtual {p0, v1}, Luf/j;->setItemPaddingBottom(I)V

    .line 241
    .line 242
    .line 243
    :cond_8
    invoke-virtual {v9, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    if-eqz v1, :cond_9

    .line 248
    .line 249
    invoke-virtual {v9, v6, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    invoke-virtual {p0, v1}, Luf/j;->setActiveIndicatorLabelPadding(I)V

    .line 254
    .line 255
    .line 256
    :cond_9
    const/4 v1, 0x2

    .line 257
    invoke-virtual {v9, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    if-eqz v3, :cond_a

    .line 262
    .line 263
    invoke-virtual {v9, v1, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 264
    .line 265
    .line 266
    move-result v3

    .line 267
    int-to-float v3, v3

    .line 268
    invoke-virtual {p0, v3}, Luf/j;->setElevation(F)V

    .line 269
    .line 270
    .line 271
    :cond_a
    invoke-static {v0, p2, v5}, Lxf/c;->b(Landroid/content/Context;Lq/X;I)Landroid/content/res/ColorStateList;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    invoke-virtual {v4, v3}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 284
    .line 285
    .line 286
    const/16 v3, 0xe

    .line 287
    .line 288
    const/4 v4, -0x1

    .line 289
    invoke-virtual {v9, v3, v4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    invoke-virtual {p0, v3}, Luf/j;->setLabelVisibilityMode(I)V

    .line 294
    .line 295
    .line 296
    const/4 v3, 0x4

    .line 297
    invoke-virtual {v9, v3, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 298
    .line 299
    .line 300
    move-result v4

    .line 301
    if-eqz v4, :cond_b

    .line 302
    .line 303
    invoke-virtual {v2, v4}, Luf/g;->setItemBackgroundRes(I)V

    .line 304
    .line 305
    .line 306
    goto :goto_1

    .line 307
    :cond_b
    const/16 v4, 0x9

    .line 308
    .line 309
    invoke-static {v0, p2, v4}, Lxf/c;->b(Landroid/content/Context;Lq/X;I)Landroid/content/res/ColorStateList;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    invoke-virtual {p0, v4}, Luf/j;->setItemRippleColor(Landroid/content/res/ColorStateList;)V

    .line 314
    .line 315
    .line 316
    :goto_1
    const/4 v4, 0x3

    .line 317
    invoke-virtual {v9, v4, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 318
    .line 319
    .line 320
    move-result v7

    .line 321
    if-eqz v7, :cond_c

    .line 322
    .line 323
    invoke-virtual {p0, v5}, Luf/j;->setItemActiveIndicatorEnabled(Z)V

    .line 324
    .line 325
    .line 326
    sget-object v8, LWe/a;->J:[I

    .line 327
    .line 328
    invoke-virtual {v0, v7, v8}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 329
    .line 330
    .line 331
    move-result-object v7

    .line 332
    invoke-virtual {v7, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 333
    .line 334
    .line 335
    move-result v8

    .line 336
    invoke-virtual {p0, v8}, Luf/j;->setItemActiveIndicatorWidth(I)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v7, v6, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 340
    .line 341
    .line 342
    move-result v8

    .line 343
    invoke-virtual {p0, v8}, Luf/j;->setItemActiveIndicatorHeight(I)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v7, v4, v6}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 347
    .line 348
    .line 349
    move-result v4

    .line 350
    invoke-virtual {p0, v4}, Luf/j;->setItemActiveIndicatorMarginHorizontal(I)V

    .line 351
    .line 352
    .line 353
    invoke-static {v0, v7, v1}, Lxf/c;->a(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    invoke-virtual {p0, v1}, Luf/j;->setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v7, v3, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    invoke-static {v0, v1, v6}, LBf/j;->a(Landroid/content/Context;II)LBf/j$a;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    invoke-virtual {v0}, LBf/j$a;->a()LBf/j;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    invoke-virtual {p0, v0}, Luf/j;->setItemActiveIndicatorShapeAppearance(LBf/j;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v7}, Landroid/content/res/TypedArray;->recycle()V

    .line 376
    .line 377
    .line 378
    :cond_c
    const/16 v0, 0xf

    .line 379
    .line 380
    invoke-virtual {v9, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    if-eqz v1, :cond_d

    .line 385
    .line 386
    invoke-virtual {v9, v0, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 387
    .line 388
    .line 389
    move-result v0

    .line 390
    iput-boolean v5, p1, Luf/h;->b:Z

    .line 391
    .line 392
    invoke-direct {p0}, Luf/j;->getMenuInflater()Landroid/view/MenuInflater;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    invoke-virtual {v1, v0, p3}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 397
    .line 398
    .line 399
    iput-boolean v6, p1, Luf/h;->b:Z

    .line 400
    .line 401
    invoke-virtual {p1, v5}, Luf/h;->j(Z)V

    .line 402
    .line 403
    .line 404
    :cond_d
    invoke-virtual {p2}, Lq/X;->g()V

    .line 405
    .line 406
    .line 407
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 408
    .line 409
    .line 410
    new-instance p1, Luf/i;

    .line 411
    .line 412
    check-cast p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 413
    .line 414
    invoke-direct {p1, p0}, Luf/i;-><init>(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V

    .line 415
    .line 416
    .line 417
    iput-object p1, p3, Landroidx/appcompat/view/menu/f;->e:Landroidx/appcompat/view/menu/f$a;

    .line 418
    .line 419
    return-void
.end method

.method private getMenuInflater()Landroid/view/MenuInflater;
    .locals 2

    .line 1
    iget-object v0, p0, Luf/j;->d:Lo/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lo/g;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Lo/g;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Luf/j;->d:Lo/g;

    .line 15
    .line 16
    :cond_0
    iget-object p0, p0, Luf/j;->d:Lo/g;

    .line 17
    .line 18
    return-object p0
.end method


# virtual methods
.method public getActiveIndicatorLabelPadding()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getActiveIndicatorLabelPadding()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getItemActiveIndicatorColor()Landroid/content/res/ColorStateList;
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemActiveIndicatorColor()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getItemActiveIndicatorHeight()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemActiveIndicatorHeight()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getItemActiveIndicatorMarginHorizontal()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemActiveIndicatorMarginHorizontal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getItemActiveIndicatorShapeAppearance()LBf/j;
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemActiveIndicatorShapeAppearance()LBf/j;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getItemActiveIndicatorWidth()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemActiveIndicatorWidth()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getItemBackground()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getItemBackgroundResource()I
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemBackgroundRes()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getItemIconSize()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemIconSize()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getItemIconTintList()Landroid/content/res/ColorStateList;
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getIconTintList()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getItemPaddingBottom()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemPaddingBottom()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getItemPaddingTop()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemPaddingTop()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getItemRippleColor()Landroid/content/res/ColorStateList;
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemRippleColor()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getItemTextAppearanceActive()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemTextAppearanceActive()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getItemTextAppearanceInactive()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemTextAppearanceInactive()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getItemTextColor()Landroid/content/res/ColorStateList;
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getItemTextColor()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getLabelVisibilityMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getLabelVisibilityMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public abstract getMaxItemCount()I
.end method

.method public getMenu()Landroid/view/Menu;
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->a:Luf/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMenuView()Landroidx/appcompat/view/menu/k;
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPresenter()Luf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->c:Luf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSelectedItemId()I
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Luf/g;->getSelectedItemId()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, LN5/b0;->l(Landroid/view/ViewGroup;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    instance-of v0, p1, Luf/j$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Luf/j$c;

    .line 10
    .line 11
    iget-object v0, p1, LG2/a;->a:Landroid/os/Parcelable;

    .line 12
    .line 13
    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Luf/j;->a:Luf/f;

    .line 17
    .line 18
    iget-object p1, p1, Luf/j$c;->c:Landroid/os/Bundle;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/f;->t(Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Luf/j$c;

    .line 6
    .line 7
    invoke-direct {v1, v0}, LG2/a;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, v1, Luf/j$c;->c:Landroid/os/Bundle;

    .line 16
    .line 17
    iget-object p0, p0, Luf/j;->a:Luf/f;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroidx/appcompat/view/menu/f;->v(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method public setActiveIndicatorLabelPadding(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setActiveIndicatorLabelPadding(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setElevation(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setElevation(F)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, LN5/b0;->j(Landroid/view/ViewGroup;F)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemActiveIndicatorEnabled(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemActiveIndicatorEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemActiveIndicatorHeight(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemActiveIndicatorHeight(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemActiveIndicatorMarginHorizontal(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemActiveIndicatorMarginHorizontal(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemActiveIndicatorShapeAppearance(LBf/j;)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemActiveIndicatorShapeAppearance(LBf/j;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemActiveIndicatorWidth(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemActiveIndicatorWidth(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemBackgroundResource(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemBackgroundRes(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemIconSize(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemIconSize(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemIconSizeRes(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Luf/j;->setItemIconSize(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setItemIconTintList(Landroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setIconTintList(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemPaddingBottom(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemPaddingBottom(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemPaddingTop(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemPaddingTop(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemRippleColor(Landroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemRippleColor(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemTextAppearanceActive(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemTextAppearanceActive(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemTextAppearanceActiveBoldEnabled(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemTextAppearanceActiveBoldEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemTextAppearanceInactive(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemTextAppearanceInactive(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemTextColor(Landroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luf/g;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setLabelVisibilityMode(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Luf/j;->b:Luf/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Luf/g;->getLabelVisibilityMode()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eq v1, p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Luf/g;->setLabelVisibilityMode(I)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Luf/j;->c:Luf/h;

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-virtual {p0, p1}, Luf/h;->j(Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public setOnItemReselectedListener(Luf/j$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Luf/j;->f:Luf/j$a;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemSelectedListener(Luf/j$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Luf/j;->e:Luf/j$b;

    .line 2
    .line 3
    return-void
.end method

.method public setSelectedItemId(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Luf/j;->a:Luf/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/f;->findItem(I)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Luf/j;->c:Luf/h;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, p1, p0, v1}, Landroidx/appcompat/view/menu/f;->q(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/j;I)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    invoke-interface {p1, p0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
