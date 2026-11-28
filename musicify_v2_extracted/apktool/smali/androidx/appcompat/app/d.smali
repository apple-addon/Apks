.class public Landroidx/appcompat/app/d;
.super Lk/r;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/app/d$a;
    }
.end annotation


# instance fields
.field public final f:Landroidx/appcompat/app/AlertController;


# direct methods
.method public constructor <init>(Landroid/view/ContextThemeWrapper;I)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, Landroidx/appcompat/app/d;->e(Landroid/content/Context;I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-direct {p0, p1, p2}, Lk/r;-><init>(Landroid/content/Context;I)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Landroidx/appcompat/app/AlertController;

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
    invoke-direct {p1, p2, p0, v0}, Landroidx/appcompat/app/AlertController;-><init>(Landroid/content/Context;Landroidx/appcompat/app/d;Landroid/view/Window;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Landroidx/appcompat/app/d;->f:Landroidx/appcompat/app/AlertController;

    .line 22
    .line 23
    return-void
.end method

.method public static e(Landroid/content/Context;I)I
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
    const v0, 0x7f040035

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
.method public onCreate(Landroid/os/Bundle;)V
    .locals 18

    .line 1
    invoke-super/range {p0 .. p1}, Lk/r;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    move-object/from16 v2, p0

    .line 5
    .line 6
    iget-object v2, v2, Landroidx/appcompat/app/d;->f:Landroidx/appcompat/app/AlertController;

    .line 7
    .line 8
    iget-object v3, v2, Landroidx/appcompat/app/AlertController;->b:Landroidx/appcompat/app/d;

    .line 9
    .line 10
    iget v4, v2, Landroidx/appcompat/app/AlertController;->z:I

    .line 11
    .line 12
    invoke-virtual {v3, v4}, Lk/r;->setContentView(I)V

    .line 13
    .line 14
    .line 15
    iget-object v3, v2, Landroidx/appcompat/app/AlertController;->c:Landroid/view/Window;

    .line 16
    .line 17
    const v4, 0x7f0a08a0

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3, v4}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const v5, 0x7f0a0afa

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    const v7, 0x7f0a02ae

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v8

    .line 38
    const v9, 0x7f0a0196

    .line 39
    .line 40
    .line 41
    invoke-virtual {v4, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v10

    .line 45
    const v11, 0x7f0a02d2

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Landroid/view/ViewGroup;

    .line 53
    .line 54
    iget-object v11, v2, Landroidx/appcompat/app/AlertController;->g:Landroid/view/View;

    .line 55
    .line 56
    if-eqz v11, :cond_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const/4 v11, 0x0

    .line 60
    :goto_0
    const/4 v13, 0x1

    .line 61
    const/4 v14, 0x0

    .line 62
    if-eqz v11, :cond_1

    .line 63
    .line 64
    move v15, v13

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    move v15, v14

    .line 67
    :goto_1
    if-eqz v15, :cond_2

    .line 68
    .line 69
    invoke-static {v11}, Landroidx/appcompat/app/AlertController;->a(Landroid/view/View;)Z

    .line 70
    .line 71
    .line 72
    move-result v16

    .line 73
    if-nez v16, :cond_3

    .line 74
    .line 75
    :cond_2
    const/high16 v12, 0x20000

    .line 76
    .line 77
    invoke-virtual {v3, v12, v12}, Landroid/view/Window;->setFlags(II)V

    .line 78
    .line 79
    .line 80
    :cond_3
    const/4 v12, -0x1

    .line 81
    const/16 v16, 0x4

    .line 82
    .line 83
    const/16 v0, 0x8

    .line 84
    .line 85
    if-eqz v15, :cond_5

    .line 86
    .line 87
    const v15, 0x7f0a02d0

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v15}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v15

    .line 94
    check-cast v15, Landroid/widget/FrameLayout;

    .line 95
    .line 96
    const/16 v17, 0x2

    .line 97
    .line 98
    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    .line 99
    .line 100
    invoke-direct {v1, v12, v12}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v15, v11, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 104
    .line 105
    .line 106
    iget-boolean v1, v2, Landroidx/appcompat/app/AlertController;->h:Z

    .line 107
    .line 108
    if-eqz v1, :cond_4

    .line 109
    .line 110
    invoke-virtual {v15, v14, v14, v14, v14}, Landroid/view/View;->setPadding(IIII)V

    .line 111
    .line 112
    .line 113
    :cond_4
    iget-object v1, v2, Landroidx/appcompat/app/AlertController;->f:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 114
    .line 115
    if-eqz v1, :cond_6

    .line 116
    .line 117
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Landroidx/appcompat/widget/LinearLayoutCompat$a;

    .line 122
    .line 123
    const/4 v11, 0x0

    .line 124
    iput v11, v1, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_5
    const/16 v17, 0x2

    .line 128
    .line 129
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 130
    .line 131
    .line 132
    :cond_6
    :goto_2
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {v4, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-virtual {v4, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    invoke-static {v1, v6}, Landroidx/appcompat/app/AlertController;->b(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-static {v5, v8}, Landroidx/appcompat/app/AlertController;->b(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    invoke-static {v7, v10}, Landroidx/appcompat/app/AlertController;->b(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    const v7, 0x7f0a096b

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3, v7}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    check-cast v7, Landroidx/core/widget/NestedScrollView;

    .line 164
    .line 165
    iput-object v7, v2, Landroidx/appcompat/app/AlertController;->r:Landroidx/core/widget/NestedScrollView;

    .line 166
    .line 167
    invoke-virtual {v7, v14}, Landroid/view/View;->setFocusable(Z)V

    .line 168
    .line 169
    .line 170
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->r:Landroidx/core/widget/NestedScrollView;

    .line 171
    .line 172
    invoke-virtual {v7, v14}, Landroidx/core/widget/NestedScrollView;->setNestedScrollingEnabled(Z)V

    .line 173
    .line 174
    .line 175
    const v7, 0x102000b

    .line 176
    .line 177
    .line 178
    invoke-virtual {v5, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    check-cast v7, Landroid/widget/TextView;

    .line 183
    .line 184
    iput-object v7, v2, Landroidx/appcompat/app/AlertController;->v:Landroid/widget/TextView;

    .line 185
    .line 186
    if-nez v7, :cond_7

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_7
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->e:Ljava/lang/CharSequence;

    .line 190
    .line 191
    if-eqz v8, :cond_8

    .line 192
    .line 193
    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 194
    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_8
    invoke-virtual {v7, v0}, Landroid/view/View;->setVisibility(I)V

    .line 198
    .line 199
    .line 200
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->r:Landroidx/core/widget/NestedScrollView;

    .line 201
    .line 202
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->v:Landroid/widget/TextView;

    .line 203
    .line 204
    invoke-virtual {v7, v8}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 205
    .line 206
    .line 207
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->f:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 208
    .line 209
    if-eqz v7, :cond_9

    .line 210
    .line 211
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->r:Landroidx/core/widget/NestedScrollView;

    .line 212
    .line 213
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    check-cast v7, Landroid/view/ViewGroup;

    .line 218
    .line 219
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->r:Landroidx/core/widget/NestedScrollView;

    .line 220
    .line 221
    invoke-virtual {v7, v8}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 222
    .line 223
    .line 224
    move-result v8

    .line 225
    invoke-virtual {v7, v8}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 226
    .line 227
    .line 228
    iget-object v9, v2, Landroidx/appcompat/app/AlertController;->f:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 229
    .line 230
    new-instance v10, Landroid/view/ViewGroup$LayoutParams;

    .line 231
    .line 232
    invoke-direct {v10, v12, v12}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v7, v9, v8, v10}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 236
    .line 237
    .line 238
    goto :goto_3

    .line 239
    :cond_9
    invoke-virtual {v5, v0}, Landroid/view/View;->setVisibility(I)V

    .line 240
    .line 241
    .line 242
    :goto_3
    const v7, 0x1020019

    .line 243
    .line 244
    .line 245
    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    check-cast v7, Landroid/widget/Button;

    .line 250
    .line 251
    iput-object v7, v2, Landroidx/appcompat/app/AlertController;->i:Landroid/widget/Button;

    .line 252
    .line 253
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->G:Landroidx/appcompat/app/AlertController$a;

    .line 254
    .line 255
    invoke-virtual {v7, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 256
    .line 257
    .line 258
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->j:Ljava/lang/CharSequence;

    .line 259
    .line 260
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 261
    .line 262
    .line 263
    move-result v7

    .line 264
    if-eqz v7, :cond_a

    .line 265
    .line 266
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->i:Landroid/widget/Button;

    .line 267
    .line 268
    invoke-virtual {v7, v0}, Landroid/view/View;->setVisibility(I)V

    .line 269
    .line 270
    .line 271
    move v7, v14

    .line 272
    goto :goto_4

    .line 273
    :cond_a
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->i:Landroid/widget/Button;

    .line 274
    .line 275
    iget-object v9, v2, Landroidx/appcompat/app/AlertController;->j:Ljava/lang/CharSequence;

    .line 276
    .line 277
    invoke-virtual {v7, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 278
    .line 279
    .line 280
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->i:Landroid/widget/Button;

    .line 281
    .line 282
    invoke-virtual {v7, v14}, Landroid/view/View;->setVisibility(I)V

    .line 283
    .line 284
    .line 285
    move v7, v13

    .line 286
    :goto_4
    const v9, 0x102001a

    .line 287
    .line 288
    .line 289
    invoke-virtual {v6, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 290
    .line 291
    .line 292
    move-result-object v9

    .line 293
    check-cast v9, Landroid/widget/Button;

    .line 294
    .line 295
    iput-object v9, v2, Landroidx/appcompat/app/AlertController;->l:Landroid/widget/Button;

    .line 296
    .line 297
    invoke-virtual {v9, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 298
    .line 299
    .line 300
    iget-object v9, v2, Landroidx/appcompat/app/AlertController;->m:Ljava/lang/CharSequence;

    .line 301
    .line 302
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 303
    .line 304
    .line 305
    move-result v9

    .line 306
    if-eqz v9, :cond_b

    .line 307
    .line 308
    iget-object v9, v2, Landroidx/appcompat/app/AlertController;->l:Landroid/widget/Button;

    .line 309
    .line 310
    invoke-virtual {v9, v0}, Landroid/view/View;->setVisibility(I)V

    .line 311
    .line 312
    .line 313
    goto :goto_5

    .line 314
    :cond_b
    iget-object v9, v2, Landroidx/appcompat/app/AlertController;->l:Landroid/widget/Button;

    .line 315
    .line 316
    iget-object v10, v2, Landroidx/appcompat/app/AlertController;->m:Ljava/lang/CharSequence;

    .line 317
    .line 318
    invoke-virtual {v9, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 319
    .line 320
    .line 321
    iget-object v9, v2, Landroidx/appcompat/app/AlertController;->l:Landroid/widget/Button;

    .line 322
    .line 323
    invoke-virtual {v9, v14}, Landroid/view/View;->setVisibility(I)V

    .line 324
    .line 325
    .line 326
    or-int/lit8 v7, v7, 0x2

    .line 327
    .line 328
    :goto_5
    const v9, 0x102001b

    .line 329
    .line 330
    .line 331
    invoke-virtual {v6, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    check-cast v9, Landroid/widget/Button;

    .line 336
    .line 337
    iput-object v9, v2, Landroidx/appcompat/app/AlertController;->o:Landroid/widget/Button;

    .line 338
    .line 339
    invoke-virtual {v9, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 340
    .line 341
    .line 342
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->p:Ljava/lang/CharSequence;

    .line 343
    .line 344
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 345
    .line 346
    .line 347
    move-result v8

    .line 348
    if-eqz v8, :cond_c

    .line 349
    .line 350
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->o:Landroid/widget/Button;

    .line 351
    .line 352
    invoke-virtual {v8, v0}, Landroid/view/View;->setVisibility(I)V

    .line 353
    .line 354
    .line 355
    goto :goto_6

    .line 356
    :cond_c
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->o:Landroid/widget/Button;

    .line 357
    .line 358
    iget-object v9, v2, Landroidx/appcompat/app/AlertController;->p:Ljava/lang/CharSequence;

    .line 359
    .line 360
    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 361
    .line 362
    .line 363
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->o:Landroid/widget/Button;

    .line 364
    .line 365
    invoke-virtual {v8, v14}, Landroid/view/View;->setVisibility(I)V

    .line 366
    .line 367
    .line 368
    or-int/lit8 v7, v7, 0x4

    .line 369
    .line 370
    :goto_6
    new-instance v8, Landroid/util/TypedValue;

    .line 371
    .line 372
    invoke-direct {v8}, Landroid/util/TypedValue;-><init>()V

    .line 373
    .line 374
    .line 375
    iget-object v9, v2, Landroidx/appcompat/app/AlertController;->a:Landroid/content/Context;

    .line 376
    .line 377
    invoke-virtual {v9}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 378
    .line 379
    .line 380
    move-result-object v9

    .line 381
    const v10, 0x7f040033

    .line 382
    .line 383
    .line 384
    invoke-virtual {v9, v10, v8, v13}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 385
    .line 386
    .line 387
    iget v8, v8, Landroid/util/TypedValue;->data:I

    .line 388
    .line 389
    if-eqz v8, :cond_d

    .line 390
    .line 391
    const/high16 v8, 0x3f000000    # 0.5f

    .line 392
    .line 393
    if-ne v7, v13, :cond_e

    .line 394
    .line 395
    iget-object v9, v2, Landroidx/appcompat/app/AlertController;->i:Landroid/widget/Button;

    .line 396
    .line 397
    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 398
    .line 399
    .line 400
    move-result-object v10

    .line 401
    check-cast v10, Landroid/widget/LinearLayout$LayoutParams;

    .line 402
    .line 403
    iput v13, v10, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 404
    .line 405
    iput v8, v10, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 406
    .line 407
    invoke-virtual {v9, v10}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 408
    .line 409
    .line 410
    :cond_d
    move/from16 v9, v17

    .line 411
    .line 412
    goto :goto_7

    .line 413
    :cond_e
    move/from16 v9, v17

    .line 414
    .line 415
    if-ne v7, v9, :cond_f

    .line 416
    .line 417
    iget-object v10, v2, Landroidx/appcompat/app/AlertController;->l:Landroid/widget/Button;

    .line 418
    .line 419
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 420
    .line 421
    .line 422
    move-result-object v11

    .line 423
    check-cast v11, Landroid/widget/LinearLayout$LayoutParams;

    .line 424
    .line 425
    iput v13, v11, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 426
    .line 427
    iput v8, v11, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 428
    .line 429
    invoke-virtual {v10, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 430
    .line 431
    .line 432
    goto :goto_7

    .line 433
    :cond_f
    move/from16 v10, v16

    .line 434
    .line 435
    if-ne v7, v10, :cond_10

    .line 436
    .line 437
    iget-object v10, v2, Landroidx/appcompat/app/AlertController;->o:Landroid/widget/Button;

    .line 438
    .line 439
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 440
    .line 441
    .line 442
    move-result-object v11

    .line 443
    check-cast v11, Landroid/widget/LinearLayout$LayoutParams;

    .line 444
    .line 445
    iput v13, v11, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 446
    .line 447
    iput v8, v11, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 448
    .line 449
    invoke-virtual {v10, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 450
    .line 451
    .line 452
    :cond_10
    :goto_7
    if-eqz v7, :cond_11

    .line 453
    .line 454
    goto :goto_8

    .line 455
    :cond_11
    invoke-virtual {v6, v0}, Landroid/view/View;->setVisibility(I)V

    .line 456
    .line 457
    .line 458
    :goto_8
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->w:Landroid/view/View;

    .line 459
    .line 460
    const v8, 0x7f0a0ae7

    .line 461
    .line 462
    .line 463
    if-eqz v7, :cond_12

    .line 464
    .line 465
    new-instance v7, Landroid/view/ViewGroup$LayoutParams;

    .line 466
    .line 467
    const/4 v10, -0x2

    .line 468
    invoke-direct {v7, v12, v10}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 469
    .line 470
    .line 471
    iget-object v10, v2, Landroidx/appcompat/app/AlertController;->w:Landroid/view/View;

    .line 472
    .line 473
    invoke-virtual {v1, v10, v14, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v3, v8}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 477
    .line 478
    .line 479
    move-result-object v7

    .line 480
    invoke-virtual {v7, v0}, Landroid/view/View;->setVisibility(I)V

    .line 481
    .line 482
    .line 483
    goto :goto_9

    .line 484
    :cond_12
    const v7, 0x1020006

    .line 485
    .line 486
    .line 487
    invoke-virtual {v3, v7}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 488
    .line 489
    .line 490
    move-result-object v7

    .line 491
    check-cast v7, Landroid/widget/ImageView;

    .line 492
    .line 493
    iput-object v7, v2, Landroidx/appcompat/app/AlertController;->t:Landroid/widget/ImageView;

    .line 494
    .line 495
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->d:Ljava/lang/CharSequence;

    .line 496
    .line 497
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 498
    .line 499
    .line 500
    move-result v7

    .line 501
    if-nez v7, :cond_14

    .line 502
    .line 503
    iget-boolean v7, v2, Landroidx/appcompat/app/AlertController;->E:Z

    .line 504
    .line 505
    if-eqz v7, :cond_14

    .line 506
    .line 507
    const v7, 0x7f0a00b9

    .line 508
    .line 509
    .line 510
    invoke-virtual {v3, v7}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 511
    .line 512
    .line 513
    move-result-object v7

    .line 514
    check-cast v7, Landroid/widget/TextView;

    .line 515
    .line 516
    iput-object v7, v2, Landroidx/appcompat/app/AlertController;->u:Landroid/widget/TextView;

    .line 517
    .line 518
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->d:Ljava/lang/CharSequence;

    .line 519
    .line 520
    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 521
    .line 522
    .line 523
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->s:Landroid/graphics/drawable/Drawable;

    .line 524
    .line 525
    if-eqz v7, :cond_13

    .line 526
    .line 527
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->t:Landroid/widget/ImageView;

    .line 528
    .line 529
    invoke-virtual {v8, v7}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 530
    .line 531
    .line 532
    goto :goto_9

    .line 533
    :cond_13
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->u:Landroid/widget/TextView;

    .line 534
    .line 535
    iget-object v8, v2, Landroidx/appcompat/app/AlertController;->t:Landroid/widget/ImageView;

    .line 536
    .line 537
    invoke-virtual {v8}, Landroid/view/View;->getPaddingLeft()I

    .line 538
    .line 539
    .line 540
    move-result v8

    .line 541
    iget-object v10, v2, Landroidx/appcompat/app/AlertController;->t:Landroid/widget/ImageView;

    .line 542
    .line 543
    invoke-virtual {v10}, Landroid/view/View;->getPaddingTop()I

    .line 544
    .line 545
    .line 546
    move-result v10

    .line 547
    iget-object v11, v2, Landroidx/appcompat/app/AlertController;->t:Landroid/widget/ImageView;

    .line 548
    .line 549
    invoke-virtual {v11}, Landroid/view/View;->getPaddingRight()I

    .line 550
    .line 551
    .line 552
    move-result v11

    .line 553
    iget-object v15, v2, Landroidx/appcompat/app/AlertController;->t:Landroid/widget/ImageView;

    .line 554
    .line 555
    invoke-virtual {v15}, Landroid/view/View;->getPaddingBottom()I

    .line 556
    .line 557
    .line 558
    move-result v15

    .line 559
    invoke-virtual {v7, v8, v10, v11, v15}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 560
    .line 561
    .line 562
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->t:Landroid/widget/ImageView;

    .line 563
    .line 564
    invoke-virtual {v7, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 565
    .line 566
    .line 567
    goto :goto_9

    .line 568
    :cond_14
    invoke-virtual {v3, v8}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 569
    .line 570
    .line 571
    move-result-object v7

    .line 572
    invoke-virtual {v7, v0}, Landroid/view/View;->setVisibility(I)V

    .line 573
    .line 574
    .line 575
    iget-object v7, v2, Landroidx/appcompat/app/AlertController;->t:Landroid/widget/ImageView;

    .line 576
    .line 577
    invoke-virtual {v7, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 581
    .line 582
    .line 583
    :goto_9
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 584
    .line 585
    .line 586
    move-result v4

    .line 587
    if-eq v4, v0, :cond_15

    .line 588
    .line 589
    move v4, v13

    .line 590
    goto :goto_a

    .line 591
    :cond_15
    move v4, v14

    .line 592
    :goto_a
    if-eqz v1, :cond_16

    .line 593
    .line 594
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 595
    .line 596
    .line 597
    move-result v7

    .line 598
    if-eq v7, v0, :cond_16

    .line 599
    .line 600
    move v7, v13

    .line 601
    goto :goto_b

    .line 602
    :cond_16
    move v7, v14

    .line 603
    :goto_b
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 604
    .line 605
    .line 606
    move-result v6

    .line 607
    if-eq v6, v0, :cond_17

    .line 608
    .line 609
    move v0, v13

    .line 610
    goto :goto_c

    .line 611
    :cond_17
    move v0, v14

    .line 612
    :goto_c
    if-nez v0, :cond_18

    .line 613
    .line 614
    const v6, 0x7f0a0ab4

    .line 615
    .line 616
    .line 617
    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 618
    .line 619
    .line 620
    move-result-object v6

    .line 621
    if-eqz v6, :cond_18

    .line 622
    .line 623
    invoke-virtual {v6, v14}, Landroid/view/View;->setVisibility(I)V

    .line 624
    .line 625
    .line 626
    :cond_18
    if-eqz v7, :cond_1c

    .line 627
    .line 628
    iget-object v6, v2, Landroidx/appcompat/app/AlertController;->r:Landroidx/core/widget/NestedScrollView;

    .line 629
    .line 630
    if-eqz v6, :cond_19

    .line 631
    .line 632
    invoke-virtual {v6, v13}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 633
    .line 634
    .line 635
    :cond_19
    iget-object v6, v2, Landroidx/appcompat/app/AlertController;->e:Ljava/lang/CharSequence;

    .line 636
    .line 637
    if-nez v6, :cond_1b

    .line 638
    .line 639
    iget-object v6, v2, Landroidx/appcompat/app/AlertController;->f:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 640
    .line 641
    if-eqz v6, :cond_1a

    .line 642
    .line 643
    goto :goto_d

    .line 644
    :cond_1a
    const/4 v1, 0x0

    .line 645
    goto :goto_e

    .line 646
    :cond_1b
    :goto_d
    const v6, 0x7f0a0ada

    .line 647
    .line 648
    .line 649
    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 650
    .line 651
    .line 652
    move-result-object v1

    .line 653
    :goto_e
    if-eqz v1, :cond_1d

    .line 654
    .line 655
    invoke-virtual {v1, v14}, Landroid/view/View;->setVisibility(I)V

    .line 656
    .line 657
    .line 658
    goto :goto_f

    .line 659
    :cond_1c
    const v1, 0x7f0a0ab5

    .line 660
    .line 661
    .line 662
    invoke-virtual {v5, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 663
    .line 664
    .line 665
    move-result-object v1

    .line 666
    if-eqz v1, :cond_1d

    .line 667
    .line 668
    invoke-virtual {v1, v14}, Landroid/view/View;->setVisibility(I)V

    .line 669
    .line 670
    .line 671
    :cond_1d
    :goto_f
    iget-object v1, v2, Landroidx/appcompat/app/AlertController;->f:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 672
    .line 673
    if-eqz v1, :cond_21

    .line 674
    .line 675
    if-eqz v0, :cond_1e

    .line 676
    .line 677
    if-nez v7, :cond_21

    .line 678
    .line 679
    :cond_1e
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    .line 680
    .line 681
    .line 682
    move-result v6

    .line 683
    if-eqz v7, :cond_1f

    .line 684
    .line 685
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 686
    .line 687
    .line 688
    move-result v8

    .line 689
    goto :goto_10

    .line 690
    :cond_1f
    iget v8, v1, Landroidx/appcompat/app/AlertController$RecycleListView;->a:I

    .line 691
    .line 692
    :goto_10
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 693
    .line 694
    .line 695
    move-result v10

    .line 696
    if-eqz v0, :cond_20

    .line 697
    .line 698
    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    .line 699
    .line 700
    .line 701
    move-result v11

    .line 702
    goto :goto_11

    .line 703
    :cond_20
    iget v11, v1, Landroidx/appcompat/app/AlertController$RecycleListView;->b:I

    .line 704
    .line 705
    :goto_11
    invoke-virtual {v1, v6, v8, v10, v11}, Landroid/view/View;->setPadding(IIII)V

    .line 706
    .line 707
    .line 708
    :cond_21
    if-nez v4, :cond_25

    .line 709
    .line 710
    iget-object v1, v2, Landroidx/appcompat/app/AlertController;->f:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 711
    .line 712
    if-eqz v1, :cond_22

    .line 713
    .line 714
    goto :goto_12

    .line 715
    :cond_22
    iget-object v1, v2, Landroidx/appcompat/app/AlertController;->r:Landroidx/core/widget/NestedScrollView;

    .line 716
    .line 717
    :goto_12
    if-eqz v1, :cond_25

    .line 718
    .line 719
    if-eqz v0, :cond_23

    .line 720
    .line 721
    move v14, v9

    .line 722
    :cond_23
    or-int v0, v7, v14

    .line 723
    .line 724
    const v4, 0x7f0a096a

    .line 725
    .line 726
    .line 727
    invoke-virtual {v3, v4}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 728
    .line 729
    .line 730
    move-result-object v4

    .line 731
    const v6, 0x7f0a0969

    .line 732
    .line 733
    .line 734
    invoke-virtual {v3, v6}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 735
    .line 736
    .line 737
    move-result-object v3

    .line 738
    sget-object v6, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 739
    .line 740
    const/4 v6, 0x3

    .line 741
    invoke-static {v1, v0, v6}, Lx2/E$e;->b(Landroid/view/View;II)V

    .line 742
    .line 743
    .line 744
    if-eqz v4, :cond_24

    .line 745
    .line 746
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 747
    .line 748
    .line 749
    :cond_24
    if-eqz v3, :cond_25

    .line 750
    .line 751
    invoke-virtual {v5, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 752
    .line 753
    .line 754
    :cond_25
    iget-object v0, v2, Landroidx/appcompat/app/AlertController;->f:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 755
    .line 756
    if-eqz v0, :cond_26

    .line 757
    .line 758
    iget-object v1, v2, Landroidx/appcompat/app/AlertController;->x:Landroid/widget/ListAdapter;

    .line 759
    .line 760
    if-eqz v1, :cond_26

    .line 761
    .line 762
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 763
    .line 764
    .line 765
    iget v1, v2, Landroidx/appcompat/app/AlertController;->y:I

    .line 766
    .line 767
    if-le v1, v12, :cond_26

    .line 768
    .line 769
    invoke-virtual {v0, v1, v13}, Landroid/widget/AbsListView;->setItemChecked(IZ)V

    .line 770
    .line 771
    .line 772
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setSelection(I)V

    .line 773
    .line 774
    .line 775
    :cond_26
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/d;->f:Landroidx/appcompat/app/AlertController;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/appcompat/app/AlertController;->r:Landroidx/core/widget/NestedScrollView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Landroidx/core/widget/NestedScrollView;->c(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/d;->f:Landroidx/appcompat/app/AlertController;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/appcompat/app/AlertController;->r:Landroidx/core/widget/NestedScrollView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Landroidx/core/widget/NestedScrollView;->c(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final setTitle(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lk/r;->setTitle(Ljava/lang/CharSequence;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/appcompat/app/d;->f:Landroidx/appcompat/app/AlertController;

    .line 5
    .line 6
    iput-object p1, p0, Landroidx/appcompat/app/AlertController;->d:Ljava/lang/CharSequence;

    .line 7
    .line 8
    iget-object p0, p0, Landroidx/appcompat/app/AlertController;->u:Landroid/widget/TextView;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
