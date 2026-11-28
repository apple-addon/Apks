.class public final Lׅ/z3;
.super Lׅ/w6;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface;


# instance fields
.field public final K:Lׅ/x3;


# direct methods
.method public constructor <init>(Landroid/view/ContextThemeWrapper;I)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, Lׅ/z3;->х(Landroid/content/Context;I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-direct {p0, p1, p2}, Lׅ/w6;-><init>(Landroid/content/Context;I)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lׅ/x3;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-direct {p1, p2, p0, v0}, Lׅ/x3;-><init>(Landroid/content/Context;Lׅ/z3;Landroid/view/Window;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lׅ/z3;->K:Lׅ/x3;

    .line 22
    .line 23
    return-void
.end method

.method public static х(Landroid/content/Context;I)I
    .locals 2

    .line 1
    ushr-int/lit8 v0, p1, 0x18

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    new-instance p1, Landroid/util/TypedValue;

    .line 10
    .line 11
    invoke-direct {p1}, Landroid/util/TypedValue;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const v0, 0x7f01005f

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0, p1, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 22
    .line 23
    .line 24
    iget p0, p1, Landroid/util/TypedValue;->resourceId:I

    .line 25
    .line 26
    return p0
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 16

    .line 1
    invoke-super/range {p0 .. p1}, Lׅ/w6;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    move-object/from16 v0, p0

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/z3;->K:Lׅ/x3;

    .line 7
    .line 8
    iget v2, v1, Lׅ/x3;->H:I

    .line 9
    .line 10
    iget-object v3, v1, Lׅ/x3;->B:Lׅ/z3;

    .line 11
    .line 12
    invoke-virtual {v3, v2}, Lׅ/w6;->setContentView(I)V

    .line 13
    .line 14
    .line 15
    iget-object v2, v1, Lׅ/x3;->В:Landroid/content/Context;

    .line 16
    .line 17
    iget-object v3, v1, Lׅ/x3;->А:Landroid/view/Window;

    .line 18
    .line 19
    const v4, 0x7f0d01e4

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3, v4}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const v5, 0x7f0d01e5

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    const v7, 0x7f0d01e8

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v8

    .line 40
    const v9, 0x7f0d01e2

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v10

    .line 47
    const v11, 0x7f0d0525

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Landroid/view/ViewGroup;

    .line 55
    .line 56
    const/high16 v11, 0x20000

    .line 57
    .line 58
    invoke-virtual {v3, v11, v11}, Landroid/view/Window;->setFlags(II)V

    .line 59
    .line 60
    .line 61
    const/16 v11, 0x8

    .line 62
    .line 63
    invoke-virtual {v4, v11}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v4, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-virtual {v4, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    invoke-static {v5, v6}, Lׅ/x3;->B(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-static {v7, v8}, Lׅ/x3;->B(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-static {v9, v10}, Lׅ/x3;->B(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    const v8, 0x7f0d01ea

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v8}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    check-cast v8, Landroidx/core/widget/NestedScrollView;

    .line 98
    .line 99
    iput-object v8, v1, Lׅ/x3;->x:Landroidx/core/widget/NestedScrollView;

    .line 100
    .line 101
    const/4 v9, 0x0

    .line 102
    invoke-virtual {v8, v9}, Landroid/view/View;->setFocusable(Z)V

    .line 103
    .line 104
    .line 105
    iget-object v8, v1, Lׅ/x3;->x:Landroidx/core/widget/NestedScrollView;

    .line 106
    .line 107
    invoke-virtual {v8, v9}, Landroidx/core/widget/NestedScrollView;->setNestedScrollingEnabled(Z)V

    .line 108
    .line 109
    .line 110
    const v8, 0x102000b

    .line 111
    .line 112
    .line 113
    invoke-virtual {v6, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    check-cast v8, Landroid/widget/TextView;

    .line 118
    .line 119
    iput-object v8, v1, Lׅ/x3;->K:Landroid/widget/TextView;

    .line 120
    .line 121
    if-nez v8, :cond_0

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_0
    invoke-virtual {v8, v11}, Landroid/view/View;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    iget-object v8, v1, Lׅ/x3;->x:Landroidx/core/widget/NestedScrollView;

    .line 128
    .line 129
    iget-object v10, v1, Lׅ/x3;->K:Landroid/widget/TextView;

    .line 130
    .line 131
    invoke-virtual {v8, v10}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v6, v11}, Landroid/view/View;->setVisibility(I)V

    .line 135
    .line 136
    .line 137
    :goto_0
    const v8, 0x1020019

    .line 138
    .line 139
    .line 140
    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    check-cast v8, Landroid/widget/Button;

    .line 145
    .line 146
    iput-object v8, v1, Lׅ/x3;->х:Landroid/widget/Button;

    .line 147
    .line 148
    iget-object v10, v1, Lׅ/x3;->O:Lׅ/a2;

    .line 149
    .line 150
    invoke-virtual {v8, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 151
    .line 152
    .line 153
    const/4 v8, 0x0

    .line 154
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 155
    .line 156
    .line 157
    move-result v12

    .line 158
    const/4 v13, 0x1

    .line 159
    if-eqz v12, :cond_1

    .line 160
    .line 161
    iget-object v12, v1, Lׅ/x3;->х:Landroid/widget/Button;

    .line 162
    .line 163
    invoke-virtual {v12, v11}, Landroid/view/View;->setVisibility(I)V

    .line 164
    .line 165
    .line 166
    const/4 v12, 0x0

    .line 167
    goto :goto_1

    .line 168
    :cond_1
    iget-object v12, v1, Lׅ/x3;->х:Landroid/widget/Button;

    .line 169
    .line 170
    invoke-virtual {v12, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 171
    .line 172
    .line 173
    iget-object v12, v1, Lׅ/x3;->х:Landroid/widget/Button;

    .line 174
    .line 175
    invoke-virtual {v12, v9}, Landroid/view/View;->setVisibility(I)V

    .line 176
    .line 177
    .line 178
    const/4 v12, 0x1

    .line 179
    :goto_1
    const v14, 0x102001a

    .line 180
    .line 181
    .line 182
    invoke-virtual {v7, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object v14

    .line 186
    check-cast v14, Landroid/widget/Button;

    .line 187
    .line 188
    iput-object v14, v1, Lׅ/x3;->Х:Landroid/widget/Button;

    .line 189
    .line 190
    invoke-virtual {v14, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 194
    .line 195
    .line 196
    move-result v14

    .line 197
    if-eqz v14, :cond_2

    .line 198
    .line 199
    iget-object v14, v1, Lׅ/x3;->Х:Landroid/widget/Button;

    .line 200
    .line 201
    invoke-virtual {v14, v11}, Landroid/view/View;->setVisibility(I)V

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_2
    iget-object v14, v1, Lׅ/x3;->Х:Landroid/widget/Button;

    .line 206
    .line 207
    invoke-virtual {v14, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 208
    .line 209
    .line 210
    iget-object v14, v1, Lׅ/x3;->Х:Landroid/widget/Button;

    .line 211
    .line 212
    invoke-virtual {v14, v9}, Landroid/view/View;->setVisibility(I)V

    .line 213
    .line 214
    .line 215
    or-int/lit8 v12, v12, 0x2

    .line 216
    .line 217
    :goto_2
    const v14, 0x102001b

    .line 218
    .line 219
    .line 220
    invoke-virtual {v7, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 221
    .line 222
    .line 223
    move-result-object v14

    .line 224
    check-cast v14, Landroid/widget/Button;

    .line 225
    .line 226
    iput-object v14, v1, Lׅ/x3;->X:Landroid/widget/Button;

    .line 227
    .line 228
    invoke-virtual {v14, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 229
    .line 230
    .line 231
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 232
    .line 233
    .line 234
    move-result v10

    .line 235
    if-eqz v10, :cond_3

    .line 236
    .line 237
    iget-object v10, v1, Lׅ/x3;->X:Landroid/widget/Button;

    .line 238
    .line 239
    invoke-virtual {v10, v11}, Landroid/view/View;->setVisibility(I)V

    .line 240
    .line 241
    .line 242
    goto :goto_3

    .line 243
    :cond_3
    iget-object v10, v1, Lׅ/x3;->X:Landroid/widget/Button;

    .line 244
    .line 245
    invoke-virtual {v10, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 246
    .line 247
    .line 248
    iget-object v10, v1, Lׅ/x3;->X:Landroid/widget/Button;

    .line 249
    .line 250
    invoke-virtual {v10, v9}, Landroid/view/View;->setVisibility(I)V

    .line 251
    .line 252
    .line 253
    or-int/lit8 v12, v12, 0x4

    .line 254
    .line 255
    :goto_3
    new-instance v10, Landroid/util/TypedValue;

    .line 256
    .line 257
    invoke-direct {v10}, Landroid/util/TypedValue;-><init>()V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    const v14, 0x7f01005e

    .line 265
    .line 266
    .line 267
    invoke-virtual {v2, v14, v10, v13}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 268
    .line 269
    .line 270
    iget v2, v10, Landroid/util/TypedValue;->data:I

    .line 271
    .line 272
    const/4 v10, 0x2

    .line 273
    if-eqz v2, :cond_6

    .line 274
    .line 275
    const/high16 v2, 0x3f000000    # 0.5f

    .line 276
    .line 277
    if-ne v12, v13, :cond_4

    .line 278
    .line 279
    iget-object v14, v1, Lׅ/x3;->х:Landroid/widget/Button;

    .line 280
    .line 281
    invoke-virtual {v14}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 282
    .line 283
    .line 284
    move-result-object v15

    .line 285
    check-cast v15, Landroid/widget/LinearLayout$LayoutParams;

    .line 286
    .line 287
    iput v13, v15, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 288
    .line 289
    iput v2, v15, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 290
    .line 291
    invoke-virtual {v14, v15}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 292
    .line 293
    .line 294
    goto :goto_4

    .line 295
    :cond_4
    if-ne v12, v10, :cond_5

    .line 296
    .line 297
    iget-object v14, v1, Lׅ/x3;->Х:Landroid/widget/Button;

    .line 298
    .line 299
    invoke-virtual {v14}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 300
    .line 301
    .line 302
    move-result-object v15

    .line 303
    check-cast v15, Landroid/widget/LinearLayout$LayoutParams;

    .line 304
    .line 305
    iput v13, v15, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 306
    .line 307
    iput v2, v15, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 308
    .line 309
    invoke-virtual {v14, v15}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 310
    .line 311
    .line 312
    goto :goto_4

    .line 313
    :cond_5
    const/4 v14, 0x4

    .line 314
    if-ne v12, v14, :cond_6

    .line 315
    .line 316
    iget-object v14, v1, Lׅ/x3;->X:Landroid/widget/Button;

    .line 317
    .line 318
    invoke-virtual {v14}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 319
    .line 320
    .line 321
    move-result-object v15

    .line 322
    check-cast v15, Landroid/widget/LinearLayout$LayoutParams;

    .line 323
    .line 324
    iput v13, v15, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 325
    .line 326
    iput v2, v15, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 327
    .line 328
    invoke-virtual {v14, v15}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 329
    .line 330
    .line 331
    :cond_6
    :goto_4
    if-eqz v12, :cond_7

    .line 332
    .line 333
    goto :goto_5

    .line 334
    :cond_7
    invoke-virtual {v7, v11}, Landroid/view/View;->setVisibility(I)V

    .line 335
    .line 336
    .line 337
    :goto_5
    iget-object v2, v1, Lׅ/x3;->Н:Landroid/view/View;

    .line 338
    .line 339
    const v12, 0x7f0d01e6

    .line 340
    .line 341
    .line 342
    if-eqz v2, :cond_8

    .line 343
    .line 344
    new-instance v2, Landroid/view/ViewGroup$LayoutParams;

    .line 345
    .line 346
    const/4 v14, -0x2

    .line 347
    const/4 v15, -0x1

    .line 348
    invoke-direct {v2, v15, v14}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 349
    .line 350
    .line 351
    iget-object v14, v1, Lׅ/x3;->Н:Landroid/view/View;

    .line 352
    .line 353
    invoke-virtual {v5, v14, v9, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v3, v12}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    invoke-virtual {v2, v11}, Landroid/view/View;->setVisibility(I)V

    .line 361
    .line 362
    .line 363
    goto :goto_6

    .line 364
    :cond_8
    const v2, 0x1020006

    .line 365
    .line 366
    .line 367
    invoke-virtual {v3, v2}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    check-cast v2, Landroid/widget/ImageView;

    .line 372
    .line 373
    iput-object v2, v1, Lׅ/x3;->у:Landroid/widget/ImageView;

    .line 374
    .line 375
    iget-object v2, v1, Lׅ/x3;->A:Ljava/lang/CharSequence;

    .line 376
    .line 377
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 378
    .line 379
    .line 380
    move-result v2

    .line 381
    if-nez v2, :cond_a

    .line 382
    .line 383
    iget-boolean v2, v1, Lׅ/x3;->p:Z

    .line 384
    .line 385
    if-eqz v2, :cond_a

    .line 386
    .line 387
    const v2, 0x7f0d01e7

    .line 388
    .line 389
    .line 390
    invoke-virtual {v3, v2}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 391
    .line 392
    .line 393
    move-result-object v2

    .line 394
    check-cast v2, Landroid/widget/TextView;

    .line 395
    .line 396
    iput-object v2, v1, Lׅ/x3;->К:Landroid/widget/TextView;

    .line 397
    .line 398
    iget-object v12, v1, Lׅ/x3;->A:Ljava/lang/CharSequence;

    .line 399
    .line 400
    invoke-virtual {v2, v12}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 401
    .line 402
    .line 403
    iget-object v2, v1, Lׅ/x3;->y:Landroid/graphics/drawable/Drawable;

    .line 404
    .line 405
    if-eqz v2, :cond_9

    .line 406
    .line 407
    iget-object v12, v1, Lׅ/x3;->у:Landroid/widget/ImageView;

    .line 408
    .line 409
    invoke-virtual {v12, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 410
    .line 411
    .line 412
    goto :goto_6

    .line 413
    :cond_9
    iget-object v2, v1, Lׅ/x3;->К:Landroid/widget/TextView;

    .line 414
    .line 415
    iget-object v12, v1, Lׅ/x3;->у:Landroid/widget/ImageView;

    .line 416
    .line 417
    invoke-virtual {v12}, Landroid/view/View;->getPaddingLeft()I

    .line 418
    .line 419
    .line 420
    move-result v12

    .line 421
    iget-object v14, v1, Lׅ/x3;->у:Landroid/widget/ImageView;

    .line 422
    .line 423
    invoke-virtual {v14}, Landroid/view/View;->getPaddingTop()I

    .line 424
    .line 425
    .line 426
    move-result v14

    .line 427
    iget-object v15, v1, Lׅ/x3;->у:Landroid/widget/ImageView;

    .line 428
    .line 429
    invoke-virtual {v15}, Landroid/view/View;->getPaddingRight()I

    .line 430
    .line 431
    .line 432
    move-result v15

    .line 433
    iget-object v8, v1, Lׅ/x3;->у:Landroid/widget/ImageView;

    .line 434
    .line 435
    invoke-virtual {v8}, Landroid/view/View;->getPaddingBottom()I

    .line 436
    .line 437
    .line 438
    move-result v8

    .line 439
    invoke-virtual {v2, v12, v14, v15, v8}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 440
    .line 441
    .line 442
    iget-object v2, v1, Lׅ/x3;->у:Landroid/widget/ImageView;

    .line 443
    .line 444
    invoke-virtual {v2, v11}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 445
    .line 446
    .line 447
    goto :goto_6

    .line 448
    :cond_a
    invoke-virtual {v3, v12}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    invoke-virtual {v2, v11}, Landroid/view/View;->setVisibility(I)V

    .line 453
    .line 454
    .line 455
    iget-object v2, v1, Lׅ/x3;->у:Landroid/widget/ImageView;

    .line 456
    .line 457
    invoke-virtual {v2, v11}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v5, v11}, Landroid/view/View;->setVisibility(I)V

    .line 461
    .line 462
    .line 463
    :goto_6
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 464
    .line 465
    .line 466
    move-result v2

    .line 467
    if-eq v2, v11, :cond_b

    .line 468
    .line 469
    const/4 v2, 0x1

    .line 470
    goto :goto_7

    .line 471
    :cond_b
    const/4 v2, 0x0

    .line 472
    :goto_7
    if-eqz v5, :cond_c

    .line 473
    .line 474
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 475
    .line 476
    .line 477
    move-result v4

    .line 478
    if-eq v4, v11, :cond_c

    .line 479
    .line 480
    const/4 v4, 0x1

    .line 481
    goto :goto_8

    .line 482
    :cond_c
    const/4 v4, 0x0

    .line 483
    :goto_8
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 484
    .line 485
    .line 486
    move-result v5

    .line 487
    if-eq v5, v11, :cond_d

    .line 488
    .line 489
    const/4 v5, 0x1

    .line 490
    goto :goto_9

    .line 491
    :cond_d
    const/4 v5, 0x0

    .line 492
    :goto_9
    if-nez v5, :cond_e

    .line 493
    .line 494
    const v7, 0x7f0d01eb

    .line 495
    .line 496
    .line 497
    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 498
    .line 499
    .line 500
    move-result-object v7

    .line 501
    if-eqz v7, :cond_e

    .line 502
    .line 503
    invoke-virtual {v7, v9}, Landroid/view/View;->setVisibility(I)V

    .line 504
    .line 505
    .line 506
    :cond_e
    if-eqz v4, :cond_f

    .line 507
    .line 508
    iget-object v7, v1, Lׅ/x3;->x:Landroidx/core/widget/NestedScrollView;

    .line 509
    .line 510
    if-eqz v7, :cond_10

    .line 511
    .line 512
    invoke-virtual {v7, v13}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 513
    .line 514
    .line 515
    goto :goto_a

    .line 516
    :cond_f
    const v7, 0x7f0d0493

    .line 517
    .line 518
    .line 519
    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 520
    .line 521
    .line 522
    move-result-object v7

    .line 523
    if-eqz v7, :cond_10

    .line 524
    .line 525
    invoke-virtual {v7, v9}, Landroid/view/View;->setVisibility(I)V

    .line 526
    .line 527
    .line 528
    :cond_10
    :goto_a
    if-nez v2, :cond_19

    .line 529
    .line 530
    iget-object v1, v1, Lׅ/x3;->x:Landroidx/core/widget/NestedScrollView;

    .line 531
    .line 532
    if-eqz v1, :cond_19

    .line 533
    .line 534
    if-eqz v5, :cond_11

    .line 535
    .line 536
    const/4 v9, 0x2

    .line 537
    :cond_11
    or-int v2, v4, v9

    .line 538
    .line 539
    const v4, 0x7f0d01e9

    .line 540
    .line 541
    .line 542
    invoke-virtual {v3, v4}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 543
    .line 544
    .line 545
    move-result-object v4

    .line 546
    const v5, 0x7f0d01ec

    .line 547
    .line 548
    .line 549
    invoke-virtual {v3, v5}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 550
    .line 551
    .line 552
    move-result-object v3

    .line 553
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 554
    .line 555
    const/16 v7, 0x17

    .line 556
    .line 557
    if-lt v5, v7, :cond_14

    .line 558
    .line 559
    sget-object v8, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 560
    .line 561
    if-lt v5, v7, :cond_12

    .line 562
    .line 563
    const/4 v5, 0x3

    .line 564
    invoke-static {v1, v2, v5}, Lׅ/b72;->B(Landroid/view/View;II)V

    .line 565
    .line 566
    .line 567
    :cond_12
    if-eqz v4, :cond_13

    .line 568
    .line 569
    invoke-virtual {v6, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 570
    .line 571
    .line 572
    :cond_13
    if-eqz v3, :cond_19

    .line 573
    .line 574
    invoke-virtual {v6, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 575
    .line 576
    .line 577
    return-void

    .line 578
    :cond_14
    if-eqz v4, :cond_15

    .line 579
    .line 580
    and-int/lit8 v1, v2, 0x1

    .line 581
    .line 582
    if-nez v1, :cond_15

    .line 583
    .line 584
    invoke-virtual {v6, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 585
    .line 586
    .line 587
    const/4 v4, 0x0

    .line 588
    :cond_15
    if-eqz v3, :cond_16

    .line 589
    .line 590
    and-int/lit8 v1, v2, 0x2

    .line 591
    .line 592
    if-nez v1, :cond_16

    .line 593
    .line 594
    invoke-virtual {v6, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 595
    .line 596
    .line 597
    const/4 v8, 0x0

    .line 598
    goto :goto_b

    .line 599
    :cond_16
    move-object v8, v3

    .line 600
    :goto_b
    if-nez v4, :cond_17

    .line 601
    .line 602
    if-eqz v8, :cond_19

    .line 603
    .line 604
    :cond_17
    if-eqz v4, :cond_18

    .line 605
    .line 606
    invoke-virtual {v6, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 607
    .line 608
    .line 609
    :cond_18
    if-eqz v8, :cond_19

    .line 610
    .line 611
    invoke-virtual {v6, v8}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 612
    .line 613
    .line 614
    :cond_19
    return-void
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/z3;->K:Lׅ/x3;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/x3;->x:Landroidx/core/widget/NestedScrollView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Landroidx/core/widget/NestedScrollView;->y(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/z3;->K:Lׅ/x3;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/x3;->x:Landroidx/core/widget/NestedScrollView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Landroidx/core/widget/NestedScrollView;->y(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public final setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lׅ/w6;->setTitle(Ljava/lang/CharSequence;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/z3;->K:Lׅ/x3;

    .line 5
    .line 6
    iput-object p1, v0, Lׅ/x3;->A:Ljava/lang/CharSequence;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/x3;->К:Landroid/widget/TextView;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
