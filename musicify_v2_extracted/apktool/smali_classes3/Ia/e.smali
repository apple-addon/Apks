.class public final LIa/e;
.super Landroidx/recyclerview/widget/p$d;
.source "MusicApp"


# instance fields
.field public final synthetic d:LIa/f;

.field public final synthetic e:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(LIa/f;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, LIa/e;->d:LIa/f;

    .line 2
    .line 3
    iput-object p2, p0, LIa/e;->e:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/recyclerview/widget/p$d;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)I
    .locals 2

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "viewHolder"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LIa/e;->d:LIa/f;

    .line 12
    .line 13
    iget-object p1, p1, LIa/f;->a:LZ6/f;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-interface {p1, p2}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    const/4 p2, 0x0

    .line 28
    if-eqz p1, :cond_4

    .line 29
    .line 30
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isAvailable()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x1

    .line 35
    if-ne v0, v1, :cond_4

    .line 36
    .line 37
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eq p1, v1, :cond_1

    .line 42
    .line 43
    const/4 v0, 0x2

    .line 44
    if-eq p1, v0, :cond_1

    .line 45
    .line 46
    const/16 v0, 0x1e

    .line 47
    .line 48
    if-eq p1, v0, :cond_1

    .line 49
    .line 50
    const/16 v0, 0x1b

    .line 51
    .line 52
    if-ne p1, v0, :cond_4

    .line 53
    .line 54
    :cond_1
    iget-object p0, p0, LIa/e;->d:LIa/f;

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    sget-object p0, Lia/a;->f:LJ4/x;

    .line 60
    .line 61
    if-eqz p0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    const-string p1, "getSessionExtras(...)"

    .line 68
    .line 69
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string p1, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    :cond_2
    if-eqz p2, :cond_3

    .line 79
    .line 80
    const/16 p0, 0xc

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    const/4 p0, 0x4

    .line 84
    :goto_1
    shl-int/lit8 p0, p0, 0x8

    .line 85
    .line 86
    return p0

    .line 87
    :cond_4
    return p2
.end method

.method public final o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    const-string v3, "c"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "viewHolder"

    .line 13
    .line 14
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v3, v1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 18
    .line 19
    const-string v4, "itemView"

    .line 20
    .line 21
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 v4, 0x1

    .line 25
    move/from16 v5, p6

    .line 26
    .line 27
    if-ne v5, v4, :cond_18

    .line 28
    .line 29
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    sub-int/2addr v4, v6

    .line 38
    move-object/from16 v6, p0

    .line 39
    .line 40
    iget-object v7, v6, LIa/e;->d:LIa/f;

    .line 41
    .line 42
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    sget-object v8, Lia/a;->f:LJ4/x;

    .line 46
    .line 47
    const/4 v9, 0x0

    .line 48
    if-eqz v8, :cond_0

    .line 49
    .line 50
    invoke-virtual {v8}, LJ4/B;->g()Landroid/os/Bundle;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    if-eqz v8, :cond_0

    .line 55
    .line 56
    const-string v10, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"

    .line 57
    .line 58
    invoke-virtual {v8, v10}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    move v8, v9

    .line 64
    :goto_0
    const/4 v10, 0x0

    .line 65
    const/4 v11, 0x0

    .line 66
    if-eqz p7, :cond_b

    .line 67
    .line 68
    cmpg-float v12, v2, v10

    .line 69
    .line 70
    const-string v13, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"

    .line 71
    .line 72
    if-gez v12, :cond_9

    .line 73
    .line 74
    iget-object v12, v7, LIa/f;->a:LZ6/f;

    .line 75
    .line 76
    if-eqz v12, :cond_1

    .line 77
    .line 78
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 79
    .line 80
    .line 81
    move-result v14

    .line 82
    invoke-interface {v12, v14}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 83
    .line 84
    .line 85
    move-result-object v12

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    move-object v12, v11

    .line 88
    :goto_1
    if-eqz v12, :cond_2

    .line 89
    .line 90
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    :cond_2
    if-eqz v12, :cond_3

    .line 94
    .line 95
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 96
    .line 97
    .line 98
    :cond_3
    if-eqz v12, :cond_4

    .line 99
    .line 100
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 101
    .line 102
    .line 103
    :cond_4
    if-eqz v12, :cond_8

    .line 104
    .line 105
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    if-eqz v14, :cond_8

    .line 110
    .line 111
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->isLoading()Z

    .line 112
    .line 113
    .line 114
    move-result v14

    .line 115
    if-nez v14, :cond_8

    .line 116
    .line 117
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 118
    .line 119
    .line 120
    move-result v14

    .line 121
    if-eqz v14, :cond_5

    .line 122
    .line 123
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 124
    .line 125
    .line 126
    move-result v14

    .line 127
    if-nez v14, :cond_8

    .line 128
    .line 129
    :cond_5
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 130
    .line 131
    .line 132
    move-result v14

    .line 133
    if-nez v14, :cond_6

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_6
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 137
    .line 138
    .line 139
    move-result v12

    .line 140
    if-nez v12, :cond_7

    .line 141
    .line 142
    const v12, 0x7f060420

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_7
    :goto_2
    const v12, 0x7f06041e

    .line 147
    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_8
    const v12, 0x7f06041f

    .line 151
    .line 152
    .line 153
    :goto_3
    iget-object v14, v7, LIa/f;->b:Landroid/graphics/drawable/ColorDrawable;

    .line 154
    .line 155
    invoke-static {v14, v13}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 159
    .line 160
    .line 161
    move-result-object v13

    .line 162
    invoke-virtual {v13, v12}, Landroid/content/Context;->getColor(I)I

    .line 163
    .line 164
    .line 165
    move-result v12

    .line 166
    invoke-virtual {v14, v12}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 167
    .line 168
    .line 169
    iget-object v12, v7, LIa/f;->b:Landroid/graphics/drawable/ColorDrawable;

    .line 170
    .line 171
    invoke-virtual {v3}, Landroid/view/View;->getRight()I

    .line 172
    .line 173
    .line 174
    move-result v13

    .line 175
    float-to-int v14, v2

    .line 176
    add-int/2addr v13, v14

    .line 177
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 178
    .line 179
    .line 180
    move-result v14

    .line 181
    invoke-virtual {v3}, Landroid/view/View;->getRight()I

    .line 182
    .line 183
    .line 184
    move-result v15

    .line 185
    move/from16 v16, v10

    .line 186
    .line 187
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 188
    .line 189
    .line 190
    move-result v10

    .line 191
    invoke-virtual {v12, v13, v14, v15, v10}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 192
    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_9
    move/from16 v16, v10

    .line 196
    .line 197
    iget-object v10, v7, LIa/f;->b:Landroid/graphics/drawable/ColorDrawable;

    .line 198
    .line 199
    invoke-static {v10, v13}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    if-eqz v8, :cond_a

    .line 203
    .line 204
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 205
    .line 206
    .line 207
    move-result-object v12

    .line 208
    const v13, 0x7f060421

    .line 209
    .line 210
    .line 211
    invoke-virtual {v12, v13}, Landroid/content/Context;->getColor(I)I

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    goto :goto_4

    .line 216
    :cond_a
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 217
    .line 218
    .line 219
    move-result-object v12

    .line 220
    const v13, 0x7f060422

    .line 221
    .line 222
    .line 223
    invoke-virtual {v12, v13}, Landroid/content/Context;->getColor(I)I

    .line 224
    .line 225
    .line 226
    move-result v12

    .line 227
    :goto_4
    invoke-virtual {v10, v12}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 228
    .line 229
    .line 230
    iget-object v10, v7, LIa/f;->b:Landroid/graphics/drawable/ColorDrawable;

    .line 231
    .line 232
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 233
    .line 234
    .line 235
    move-result v12

    .line 236
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 237
    .line 238
    .line 239
    move-result v13

    .line 240
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 241
    .line 242
    .line 243
    move-result v14

    .line 244
    float-to-int v15, v2

    .line 245
    add-int/2addr v14, v15

    .line 246
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 247
    .line 248
    .line 249
    move-result v15

    .line 250
    invoke-virtual {v10, v12, v13, v14, v15}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 251
    .line 252
    .line 253
    goto :goto_5

    .line 254
    :cond_b
    move/from16 v16, v10

    .line 255
    .line 256
    iget-object v10, v7, LIa/f;->b:Landroid/graphics/drawable/ColorDrawable;

    .line 257
    .line 258
    invoke-virtual {v10, v9, v9, v9, v9}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 259
    .line 260
    .line 261
    :goto_5
    iget-object v10, v7, LIa/f;->b:Landroid/graphics/drawable/ColorDrawable;

    .line 262
    .line 263
    invoke-virtual {v10, v0}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 264
    .line 265
    .line 266
    iget-object v10, v7, LIa/f;->a:LZ6/f;

    .line 267
    .line 268
    if-eqz v10, :cond_c

    .line 269
    .line 270
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 271
    .line 272
    .line 273
    move-result v12

    .line 274
    invoke-interface {v10, v12}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 275
    .line 276
    .line 277
    move-result-object v10

    .line 278
    goto :goto_6

    .line 279
    :cond_c
    move-object v10, v11

    .line 280
    :goto_6
    cmpg-float v12, v2, v16

    .line 281
    .line 282
    if-gez v12, :cond_10

    .line 283
    .line 284
    if-eqz v10, :cond_f

    .line 285
    .line 286
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 287
    .line 288
    .line 289
    move-result v8

    .line 290
    if-eqz v8, :cond_f

    .line 291
    .line 292
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->isLoading()Z

    .line 293
    .line 294
    .line 295
    move-result v8

    .line 296
    if-nez v8, :cond_f

    .line 297
    .line 298
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 299
    .line 300
    .line 301
    move-result v8

    .line 302
    if-eqz v8, :cond_d

    .line 303
    .line 304
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 305
    .line 306
    .line 307
    move-result v8

    .line 308
    if-nez v8, :cond_f

    .line 309
    .line 310
    :cond_d
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 311
    .line 312
    .line 313
    move-result v8

    .line 314
    if-nez v8, :cond_e

    .line 315
    .line 316
    iget-object v11, v7, LIa/f;->d:Landroid/graphics/drawable/Drawable;

    .line 317
    .line 318
    goto :goto_7

    .line 319
    :cond_e
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 320
    .line 321
    .line 322
    move-result v8

    .line 323
    if-nez v8, :cond_12

    .line 324
    .line 325
    iget-object v11, v7, LIa/f;->e:Landroid/graphics/drawable/Drawable;

    .line 326
    .line 327
    goto :goto_7

    .line 328
    :cond_f
    iget-object v11, v7, LIa/f;->c:Landroid/graphics/drawable/Drawable;

    .line 329
    .line 330
    goto :goto_7

    .line 331
    :cond_10
    if-eqz v8, :cond_11

    .line 332
    .line 333
    iget-object v11, v7, LIa/f;->g:Landroid/graphics/drawable/Drawable;

    .line 334
    .line 335
    goto :goto_7

    .line 336
    :cond_11
    iget-object v11, v7, LIa/f;->f:Landroid/graphics/drawable/Drawable;

    .line 337
    .line 338
    :cond_12
    :goto_7
    if-eqz p7, :cond_16

    .line 339
    .line 340
    if-eqz v11, :cond_13

    .line 341
    .line 342
    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 343
    .line 344
    .line 345
    move-result v8

    .line 346
    goto :goto_8

    .line 347
    :cond_13
    move v8, v9

    .line 348
    :goto_8
    if-eqz v11, :cond_14

    .line 349
    .line 350
    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 351
    .line 352
    .line 353
    move-result v9

    .line 354
    :cond_14
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 355
    .line 356
    .line 357
    move-result v10

    .line 358
    const/4 v13, 0x2

    .line 359
    invoke-static {v4, v9, v13, v10}, LG3/f;->a(IIII)I

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    add-int/2addr v9, v4

    .line 364
    if-gez v12, :cond_15

    .line 365
    .line 366
    invoke-virtual {v3}, Landroid/view/View;->getRight()I

    .line 367
    .line 368
    .line 369
    move-result v3

    .line 370
    float-to-int v10, v2

    .line 371
    add-int/2addr v3, v10

    .line 372
    iget v7, v7, LIa/f;->h:I

    .line 373
    .line 374
    add-int/2addr v3, v7

    .line 375
    add-int/2addr v8, v3

    .line 376
    goto :goto_9

    .line 377
    :cond_15
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 378
    .line 379
    .line 380
    move-result v3

    .line 381
    float-to-int v10, v2

    .line 382
    add-int/2addr v3, v10

    .line 383
    iget v7, v7, LIa/f;->h:I

    .line 384
    .line 385
    sub-int/2addr v3, v7

    .line 386
    sub-int v7, v3, v8

    .line 387
    .line 388
    move v8, v3

    .line 389
    move v3, v7

    .line 390
    :goto_9
    if-eqz v11, :cond_17

    .line 391
    .line 392
    invoke-virtual {v11, v3, v4, v8, v9}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 393
    .line 394
    .line 395
    goto :goto_a

    .line 396
    :cond_16
    if-eqz v11, :cond_17

    .line 397
    .line 398
    invoke-virtual {v11, v9, v9, v9, v9}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 399
    .line 400
    .line 401
    :cond_17
    :goto_a
    if-eqz v11, :cond_19

    .line 402
    .line 403
    invoke-virtual {v11, v0}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 404
    .line 405
    .line 406
    goto :goto_b

    .line 407
    :cond_18
    move-object/from16 v6, p0

    .line 408
    .line 409
    :cond_19
    :goto_b
    invoke-super/range {p0 .. p7}, Landroidx/recyclerview/widget/p$d;->o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V

    .line 410
    .line 411
    .line 412
    return-void
.end method

.method public final q(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z
    .locals 0

    .line 1
    const-string p0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "viewHolder"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final t(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 3

    .line 1
    const-string v0, "viewHolder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, LIa/e;->d:LIa/f;

    .line 11
    .line 12
    iget-object v1, v1, LIa/f;->a:LZ6/f;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-interface {v1, p1}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object p1, v2

    .line 27
    :goto_0
    iget-object p0, p0, LIa/e;->e:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 28
    .line 29
    const/4 v1, 0x4

    .line 30
    if-ne p2, v1, :cond_5

    .line 31
    .line 32
    if-eqz p1, :cond_3

    .line 33
    .line 34
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eqz p2, :cond_3

    .line 39
    .line 40
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isLoading()Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-nez p2, :cond_3

    .line 45
    .line 46
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_1

    .line 51
    .line 52
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-nez p2, :cond_3

    .line 57
    .line 58
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-nez p2, :cond_2

    .line 63
    .line 64
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 71
    .line 72
    .line 73
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 74
    .line 75
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 79
    .line 80
    invoke-virtual {p0, v2, p1}, Lcom/apple/android/music/common/r;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_2
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-nez p2, :cond_9

    .line 89
    .line 90
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 97
    .line 98
    .line 99
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 100
    .line 101
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 105
    .line 106
    invoke-virtual {p0, v2, p1}, Lcom/apple/android/music/common/r;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_3
    if-nez p1, :cond_4

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 120
    .line 121
    .line 122
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 123
    .line 124
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 125
    .line 126
    .line 127
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 128
    .line 129
    iget-boolean p2, p0, Lcom/apple/android/music/common/r;->H:Z

    .line 130
    .line 131
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/r;->v0(Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_5
    sget-object p2, Lia/a;->f:LJ4/x;

    .line 136
    .line 137
    if-eqz p2, :cond_6

    .line 138
    .line 139
    invoke-virtual {p2}, LJ4/B;->g()Landroid/os/Bundle;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    if-eqz p2, :cond_6

    .line 144
    .line 145
    const-string v1, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"

    .line 146
    .line 147
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 148
    .line 149
    .line 150
    move-result p2

    .line 151
    goto :goto_1

    .line 152
    :cond_6
    const/4 p2, 0x0

    .line 153
    :goto_1
    if-eqz p2, :cond_8

    .line 154
    .line 155
    if-nez p1, :cond_7

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_7
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 165
    .line 166
    .line 167
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 168
    .line 169
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 170
    .line 171
    .line 172
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    invoke-static {p2, p1}, Lcom/apple/android/music/metrics/b;->P(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    iget-object p0, p0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 186
    .line 187
    invoke-static {p0, p2, p1}, Lcom/apple/android/music/player/L0;->b(LF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :cond_8
    if-nez p1, :cond_a

    .line 192
    .line 193
    :cond_9
    :goto_2
    return-void

    .line 194
    :cond_a
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 201
    .line 202
    .line 203
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 204
    .line 205
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 206
    .line 207
    .line 208
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 209
    .line 210
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    invoke-static {p2, p1}, Lcom/apple/android/music/metrics/b;->Q(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    iget-object p0, p0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 222
    .line 223
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 224
    .line 225
    const-string v0, "context"

    .line 226
    .line 227
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    const/4 v0, 0x2

    .line 231
    invoke-static {p1, p2, p0, v0, v2}, Lcom/apple/android/music/player/L0;->C(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LF9/a;ILcom/apple/android/music/player/a1;)V

    .line 232
    .line 233
    .line 234
    return-void
.end method
