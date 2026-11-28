.class public abstract Lq7/b;
.super Lcom/airbnb/epoxy/D;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/D<",
        "Lq7/a;",
        ">;"
    }
.end annotation


# instance fields
.field public H:Z

.field public L:Ljava/lang/String;

.field public M:Ljava/lang/String;

.field public Q:Ljava/lang/String;

.field public T:Z

.field public U:Z

.field public V:Z

.field public W:Z

.field public X:Z

.field public Y:Z

.field public Z:I

.field public a0:F

.field public b0:Z

.field public c0:F

.field public d0:Z

.field public e0:Z

.field public f0:Lm7/f;

.field public g0:Lcom/airbnb/epoxy/q0;

.field public h0:Lcom/airbnb/epoxy/q0;

.field public final i0:Ljava/text/NumberFormat;

.field public final j0:F

.field public final k:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final k0:F

.field public l:Ljava/lang/String;

.field public x:Ljava/lang/String;

.field public y:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/D;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq7/b;->k:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    const-string p1, ""

    .line 7
    .line 8
    iput-object p1, p0, Lq7/b;->l:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p1, p0, Lq7/b;->x:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p1, p0, Lq7/b;->M:Ljava/lang/String;

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lq7/b;->W:Z

    .line 16
    .line 17
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lq7/b;->i0:Ljava/text/NumberFormat;

    .line 26
    .line 27
    const p1, 0x3d4ccccd    # 0.05f

    .line 28
    .line 29
    .line 30
    iput p1, p0, Lq7/b;->j0:F

    .line 31
    .line 32
    const p1, 0x3da3d70a    # 0.08f

    .line 33
    .line 34
    .line 35
    iput p1, p0, Lq7/b;->k0:F

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public bridge synthetic A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq7/b;->S(Lq7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic C(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq7/b;->J(Lq7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic I(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq7/b;->S(Lq7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J(Lq7/a;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    const-string v5, "holder"

    .line 9
    .line 10
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v5, v0, Lq7/b;->f0:Lm7/f;

    .line 14
    .line 15
    if-nez v5, :cond_0

    .line 16
    .line 17
    sget v5, Lm7/f;->k:I

    .line 18
    .line 19
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    :cond_0
    invoke-virtual {v1}, Lq7/a;->g()Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    iget-object v7, v0, Lq7/b;->l:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Lq7/b;->M()Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    invoke-virtual {v1}, Lq7/a;->g()Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    invoke-virtual {v6, v4}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Lq7/a;->f()Lcom/apple/android/music/common/views/CustomTextView;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-virtual {v6, v4}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Lq7/a;->i()Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-virtual {v6, v4}, Landroid/view/View;->setEnabled(Z)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {v1}, Lq7/a;->g()Lcom/apple/android/music/common/views/CustomTextView;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-virtual {v6, v3}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Lq7/a;->f()Lcom/apple/android/music/common/views/CustomTextView;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-virtual {v6, v3}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Lq7/a;->i()Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-virtual {v6, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 79
    .line 80
    .line 81
    :goto_0
    iget-boolean v6, v0, Lq7/b;->X:Z

    .line 82
    .line 83
    const/16 v7, 0x8

    .line 84
    .line 85
    if-eqz v6, :cond_2

    .line 86
    .line 87
    invoke-virtual {v1}, Lq7/a;->f()Lcom/apple/android/music/common/views/CustomTextView;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-virtual {v6, v3}, Landroid/view/View;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Lq7/a;->f()Lcom/apple/android/music/common/views/CustomTextView;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    iget-object v8, v0, Lq7/b;->x:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    invoke-virtual {v1}, Lq7/a;->f()Lcom/apple/android/music/common/views/CustomTextView;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    :goto_1
    invoke-virtual {v0}, Lq7/b;->O()Z

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    const-string v8, "videoGlyph"

    .line 116
    .line 117
    const/4 v9, 0x0

    .line 118
    if-eqz v6, :cond_4

    .line 119
    .line 120
    iget-object v6, v1, Lq7/a;->j:Landroid/widget/ImageView;

    .line 121
    .line 122
    if-eqz v6, :cond_3

    .line 123
    .line 124
    invoke-virtual {v6, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_3
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw v9

    .line 132
    :cond_4
    iget-object v6, v1, Lq7/a;->j:Landroid/widget/ImageView;

    .line 133
    .line 134
    if-eqz v6, :cond_2e

    .line 135
    .line 136
    invoke-virtual {v6, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 137
    .line 138
    .line 139
    :goto_2
    invoke-virtual {v1}, Lq7/a;->g()Lcom/apple/android/music/common/views/CustomTextView;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    iget-object v10, v0, Lq7/b;->l:Ljava/lang/String;

    .line 144
    .line 145
    iget-object v11, v0, Lq7/b;->k:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 146
    .line 147
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    invoke-static {v6, v10, v12}, Lcom/apple/android/music/utils/i1;->s(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;Z)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, Lq7/b;->N()Z

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    const-string v10, "favoriteImageView"

    .line 159
    .line 160
    const-string v12, "popularityIndicator"

    .line 161
    .line 162
    const/4 v13, 0x4

    .line 163
    if-eqz v6, :cond_7

    .line 164
    .line 165
    iget-object v6, v1, Lq7/a;->d:Landroid/widget/ImageView;

    .line 166
    .line 167
    if-eqz v6, :cond_6

    .line 168
    .line 169
    invoke-virtual {v6, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 170
    .line 171
    .line 172
    iget-object v6, v1, Lq7/a;->e:Landroid/widget/ImageView;

    .line 173
    .line 174
    if-eqz v6, :cond_5

    .line 175
    .line 176
    invoke-virtual {v6, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 177
    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_5
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw v9

    .line 184
    :cond_6
    invoke-static {v12}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    throw v9

    .line 188
    :cond_7
    iget-object v6, v1, Lq7/a;->d:Landroid/widget/ImageView;

    .line 189
    .line 190
    if-eqz v6, :cond_2d

    .line 191
    .line 192
    iget-boolean v14, v0, Lq7/b;->y:Z

    .line 193
    .line 194
    if-eqz v14, :cond_8

    .line 195
    .line 196
    move v14, v3

    .line 197
    goto :goto_3

    .line 198
    :cond_8
    move v14, v13

    .line 199
    :goto_3
    invoke-virtual {v6, v14}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 200
    .line 201
    .line 202
    iget-object v6, v1, Lq7/a;->e:Landroid/widget/ImageView;

    .line 203
    .line 204
    if-eqz v6, :cond_2c

    .line 205
    .line 206
    invoke-virtual {v6, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 207
    .line 208
    .line 209
    :goto_4
    invoke-virtual {v1}, Lq7/a;->e()Lcom/apple/android/music/common/views/IndexDancingBarView;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    iget-boolean v14, v0, Lq7/b;->H:Z

    .line 214
    .line 215
    invoke-virtual {v6, v14}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 216
    .line 217
    .line 218
    iget-object v6, v0, Lq7/b;->L:Ljava/lang/String;

    .line 219
    .line 220
    if-eqz v6, :cond_b

    .line 221
    .line 222
    const-string v14, "itemIndex"

    .line 223
    .line 224
    if-eqz v6, :cond_a

    .line 225
    .line 226
    iget-object v6, v0, Lq7/b;->i0:Ljava/text/NumberFormat;

    .line 227
    .line 228
    invoke-virtual {v6, v3}, Ljava/text/NumberFormat;->setGroupingUsed(Z)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1}, Lq7/a;->e()Lcom/apple/android/music/common/views/IndexDancingBarView;

    .line 232
    .line 233
    .line 234
    move-result-object v15

    .line 235
    invoke-virtual {v15}, Lcom/apple/android/music/common/views/IndexDancingBarView;->getIndexView()Landroid/widget/TextView;

    .line 236
    .line 237
    .line 238
    move-result-object v15

    .line 239
    move-object/from16 v16, v9

    .line 240
    .line 241
    iget-object v9, v0, Lq7/b;->L:Ljava/lang/String;

    .line 242
    .line 243
    if-eqz v9, :cond_9

    .line 244
    .line 245
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 246
    .line 247
    .line 248
    move-result v9

    .line 249
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 250
    .line 251
    .line 252
    move-result-object v9

    .line 253
    invoke-virtual {v6, v9}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-virtual {v15, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 258
    .line 259
    .line 260
    goto :goto_5

    .line 261
    :cond_9
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    throw v16

    .line 265
    :cond_a
    move-object/from16 v16, v9

    .line 266
    .line 267
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    throw v16

    .line 271
    :cond_b
    move-object/from16 v16, v9

    .line 272
    .line 273
    invoke-virtual {v1}, Lq7/a;->e()Lcom/apple/android/music/common/views/IndexDancingBarView;

    .line 274
    .line 275
    .line 276
    move-result-object v6

    .line 277
    invoke-virtual {v6}, Lcom/apple/android/music/common/views/IndexDancingBarView;->getIndexView()Landroid/widget/TextView;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    const-string v9, " "

    .line 282
    .line 283
    invoke-virtual {v6, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 284
    .line 285
    .line 286
    :goto_5
    iget-object v6, v1, Lq7/a;->n:Lcom/apple/android/music/common/views/CustomTextView;

    .line 287
    .line 288
    const-string v9, "getContext(...)"

    .line 289
    .line 290
    if-eqz v6, :cond_f

    .line 291
    .line 292
    iget-object v14, v0, Lq7/b;->M:Ljava/lang/String;

    .line 293
    .line 294
    invoke-virtual {v6, v14}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 295
    .line 296
    .line 297
    iget-object v14, v0, Lq7/b;->M:Ljava/lang/String;

    .line 298
    .line 299
    const-string v15, ":"

    .line 300
    .line 301
    filled-new-array {v15}, [Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v15

    .line 305
    const/4 v7, 0x6

    .line 306
    invoke-static {v14, v15, v7}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 307
    .line 308
    .line 309
    move-result-object v7

    .line 310
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 311
    .line 312
    .line 313
    move-result v14

    .line 314
    const-string v15, ""

    .line 315
    .line 316
    if-eq v14, v4, :cond_e

    .line 317
    .line 318
    if-eq v14, v2, :cond_d

    .line 319
    .line 320
    const/4 v13, 0x3

    .line 321
    if-eq v14, v13, :cond_c

    .line 322
    .line 323
    goto :goto_6

    .line 324
    :cond_c
    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v13

    .line 328
    check-cast v13, Ljava/lang/String;

    .line 329
    .line 330
    invoke-static {v13}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 331
    .line 332
    .line 333
    move-result v13

    .line 334
    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v14

    .line 338
    check-cast v14, Ljava/lang/String;

    .line 339
    .line 340
    invoke-static {v14}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 341
    .line 342
    .line 343
    move-result v14

    .line 344
    invoke-interface {v7, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v7

    .line 348
    check-cast v7, Ljava/lang/String;

    .line 349
    .line 350
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 351
    .line 352
    .line 353
    move-result v7

    .line 354
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 355
    .line 356
    .line 357
    move-result-object v15

    .line 358
    invoke-static {v15, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    invoke-static {v15, v13, v14, v7}, Lcom/apple/android/music/utils/J;->q(Landroid/content/Context;III)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v15

    .line 365
    goto :goto_6

    .line 366
    :cond_d
    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v13

    .line 370
    check-cast v13, Ljava/lang/String;

    .line 371
    .line 372
    invoke-static {v13}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 373
    .line 374
    .line 375
    move-result v13

    .line 376
    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v7

    .line 380
    check-cast v7, Ljava/lang/String;

    .line 381
    .line 382
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 383
    .line 384
    .line 385
    move-result v7

    .line 386
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 387
    .line 388
    .line 389
    move-result-object v14

    .line 390
    invoke-static {v14, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    invoke-static {v14, v13, v7}, Lcom/apple/android/music/utils/J;->r(Landroid/content/Context;II)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v15

    .line 397
    :cond_e
    :goto_6
    invoke-virtual {v6, v15}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 398
    .line 399
    .line 400
    :cond_f
    invoke-virtual {v0}, Lq7/b;->L()Z

    .line 401
    .line 402
    .line 403
    move-result v6

    .line 404
    if-eqz v6, :cond_15

    .line 405
    .line 406
    invoke-virtual {v1}, Lq7/a;->c()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 407
    .line 408
    .line 409
    move-result-object v6

    .line 410
    invoke-virtual {v0}, Lq7/b;->L()Z

    .line 411
    .line 412
    .line 413
    move-result v7

    .line 414
    if-eqz v7, :cond_10

    .line 415
    .line 416
    move v7, v3

    .line 417
    goto :goto_7

    .line 418
    :cond_10
    const/16 v7, 0x8

    .line 419
    .line 420
    :goto_7
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v1}, Lq7/a;->c()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 424
    .line 425
    .line 426
    move-result-object v6

    .line 427
    invoke-virtual {v0}, Lq7/b;->Q()Z

    .line 428
    .line 429
    .line 430
    move-result v7

    .line 431
    invoke-virtual {v6, v7}, Lcom/apple/android/music/common/views/CustomCheckBox;->setChecked(Z)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v0}, Lq7/b;->P()Z

    .line 435
    .line 436
    .line 437
    move-result v6

    .line 438
    const-string v7, "previewProgressView"

    .line 439
    .line 440
    if-eqz v6, :cond_13

    .line 441
    .line 442
    invoke-virtual {v1}, Lq7/a;->e()Lcom/apple/android/music/common/views/IndexDancingBarView;

    .line 443
    .line 444
    .line 445
    move-result-object v6

    .line 446
    const/4 v13, 0x4

    .line 447
    invoke-virtual {v6, v13}, Landroid/view/View;->setVisibility(I)V

    .line 448
    .line 449
    .line 450
    iget-object v6, v1, Lq7/a;->g:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 451
    .line 452
    if-eqz v6, :cond_12

    .line 453
    .line 454
    invoke-virtual {v6, v3}, Landroid/view/View;->setVisibility(I)V

    .line 455
    .line 456
    .line 457
    iget-object v6, v1, Lq7/a;->g:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 458
    .line 459
    if-eqz v6, :cond_11

    .line 460
    .line 461
    iget v7, v0, Lq7/b;->c0:F

    .line 462
    .line 463
    invoke-virtual {v6, v7}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setDownloadProgress(F)V

    .line 464
    .line 465
    .line 466
    goto :goto_8

    .line 467
    :cond_11
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    throw v16

    .line 471
    :cond_12
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    throw v16

    .line 475
    :cond_13
    iget-object v6, v1, Lq7/a;->g:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 476
    .line 477
    if-eqz v6, :cond_14

    .line 478
    .line 479
    const/16 v13, 0x8

    .line 480
    .line 481
    invoke-virtual {v6, v13}, Landroid/view/View;->setVisibility(I)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {v1}, Lq7/a;->e()Lcom/apple/android/music/common/views/IndexDancingBarView;

    .line 485
    .line 486
    .line 487
    move-result-object v6

    .line 488
    invoke-virtual {v6, v3}, Landroid/view/View;->setVisibility(I)V

    .line 489
    .line 490
    .line 491
    goto :goto_8

    .line 492
    :cond_14
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    throw v16

    .line 496
    :cond_15
    const/16 v13, 0x8

    .line 497
    .line 498
    invoke-virtual {v1}, Lq7/a;->c()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 499
    .line 500
    .line 501
    move-result-object v6

    .line 502
    invoke-virtual {v6, v13}, Landroid/view/View;->setVisibility(I)V

    .line 503
    .line 504
    .line 505
    :goto_8
    invoke-virtual {v0}, Lq7/b;->L()Z

    .line 506
    .line 507
    .line 508
    move-result v6

    .line 509
    if-nez v6, :cond_18

    .line 510
    .line 511
    sget-object v6, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 512
    .line 513
    iget v7, v0, Lq7/b;->Z:I

    .line 514
    .line 515
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 516
    .line 517
    .line 518
    invoke-static {v7}, Lcom/apple/android/music/download/controller/a;->h(I)I

    .line 519
    .line 520
    .line 521
    move-result v6

    .line 522
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 526
    .line 527
    .line 528
    iget v7, v0, Lq7/b;->Z:I

    .line 529
    .line 530
    if-ne v7, v2, :cond_16

    .line 531
    .line 532
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 533
    .line 534
    .line 535
    move-result-object v6

    .line 536
    const/16 v13, 0x8

    .line 537
    .line 538
    invoke-virtual {v6, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {v1}, Lq7/a;->b()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 542
    .line 543
    .line 544
    move-result-object v6

    .line 545
    invoke-virtual {v6, v3}, Landroid/view/View;->setVisibility(I)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v1}, Lq7/a;->b()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 549
    .line 550
    .line 551
    move-result-object v6

    .line 552
    iget v7, v0, Lq7/b;->a0:F

    .line 553
    .line 554
    invoke-virtual {v6, v7}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setDownloadProgress(F)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {v1}, Lq7/a;->b()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 558
    .line 559
    .line 560
    move-result-object v6

    .line 561
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 562
    .line 563
    .line 564
    move-result-object v7

    .line 565
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 566
    .line 567
    .line 568
    move-result-object v7

    .line 569
    iget v9, v0, Lq7/b;->a0:F

    .line 570
    .line 571
    invoke-static {v9, v7}, Lcom/apple/android/music/common/TrackActionButton;->i(FLandroid/content/Context;)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v7

    .line 575
    invoke-virtual {v6, v7}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 576
    .line 577
    .line 578
    goto :goto_9

    .line 579
    :cond_16
    if-eqz v6, :cond_17

    .line 580
    .line 581
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 582
    .line 583
    .line 584
    move-result-object v7

    .line 585
    invoke-virtual {v7, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 589
    .line 590
    .line 591
    move-result-object v7

    .line 592
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 593
    .line 594
    .line 595
    move-result-object v13

    .line 596
    invoke-virtual {v13}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 597
    .line 598
    .line 599
    move-result-object v13

    .line 600
    invoke-virtual {v13, v6}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 601
    .line 602
    .line 603
    move-result-object v6

    .line 604
    invoke-virtual {v7, v6}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 605
    .line 606
    .line 607
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 608
    .line 609
    .line 610
    move-result-object v6

    .line 611
    sget-object v7, LL7/b;->a:LL7/b;

    .line 612
    .line 613
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 614
    .line 615
    .line 616
    move-result-object v13

    .line 617
    invoke-virtual {v13}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 618
    .line 619
    .line 620
    move-result-object v13

    .line 621
    invoke-static {v13, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 622
    .line 623
    .line 624
    iget v9, v0, Lq7/b;->Z:I

    .line 625
    .line 626
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 627
    .line 628
    .line 629
    invoke-static {v13, v9}, LL7/b;->a(Landroid/content/Context;I)Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v7

    .line 633
    invoke-virtual {v6, v7}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v1}, Lq7/a;->b()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 637
    .line 638
    .line 639
    move-result-object v6

    .line 640
    const/16 v13, 0x8

    .line 641
    .line 642
    invoke-virtual {v6, v13}, Landroid/view/View;->setVisibility(I)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 646
    .line 647
    .line 648
    move-result-object v6

    .line 649
    invoke-static {v6}, LL7/b;->b(Landroid/widget/ImageView;)V

    .line 650
    .line 651
    .line 652
    goto :goto_9

    .line 653
    :cond_17
    const/16 v13, 0x8

    .line 654
    .line 655
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 656
    .line 657
    .line 658
    move-result-object v6

    .line 659
    const/4 v7, 0x4

    .line 660
    invoke-virtual {v6, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 661
    .line 662
    .line 663
    invoke-virtual {v1}, Lq7/a;->b()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 664
    .line 665
    .line 666
    move-result-object v6

    .line 667
    invoke-virtual {v6, v13}, Landroid/view/View;->setVisibility(I)V

    .line 668
    .line 669
    .line 670
    :goto_9
    invoke-virtual {v1}, Lq7/a;->d()Landroid/widget/ImageView;

    .line 671
    .line 672
    .line 673
    move-result-object v6

    .line 674
    invoke-virtual {v6, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 675
    .line 676
    .line 677
    goto :goto_a

    .line 678
    :cond_18
    const/16 v13, 0x8

    .line 679
    .line 680
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 681
    .line 682
    .line 683
    move-result-object v6

    .line 684
    invoke-virtual {v6, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 685
    .line 686
    .line 687
    invoke-virtual {v1}, Lq7/a;->b()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 688
    .line 689
    .line 690
    move-result-object v6

    .line 691
    invoke-virtual {v6, v13}, Landroid/view/View;->setVisibility(I)V

    .line 692
    .line 693
    .line 694
    invoke-virtual {v1}, Lq7/a;->d()Landroid/widget/ImageView;

    .line 695
    .line 696
    .line 697
    move-result-object v6

    .line 698
    invoke-virtual {v6, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 699
    .line 700
    .line 701
    :goto_a
    invoke-virtual {v1}, Lq7/a;->i()Landroid/view/View;

    .line 702
    .line 703
    .line 704
    move-result-object v6

    .line 705
    iget-object v7, v0, Lq7/b;->g0:Lcom/airbnb/epoxy/q0;

    .line 706
    .line 707
    invoke-virtual {v6, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v1}, Lq7/a;->i()Landroid/view/View;

    .line 711
    .line 712
    .line 713
    move-result-object v6

    .line 714
    iget-object v7, v0, Lq7/b;->h0:Lcom/airbnb/epoxy/q0;

    .line 715
    .line 716
    invoke-virtual {v6, v7}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 717
    .line 718
    .line 719
    invoke-virtual {v0}, Lq7/b;->L()Z

    .line 720
    .line 721
    .line 722
    move-result v6

    .line 723
    if-nez v6, :cond_19

    .line 724
    .line 725
    invoke-virtual {v5}, Lm7/c;->a()Lm7/d;

    .line 726
    .line 727
    .line 728
    move-result-object v6

    .line 729
    invoke-virtual {v1}, Lq7/a;->i()Landroid/view/View;

    .line 730
    .line 731
    .line 732
    move-result-object v7

    .line 733
    iget v6, v6, Lm7/d;->h:I

    .line 734
    .line 735
    invoke-static {v7, v6}, Lcom/apple/android/music/utils/i1;->C(Landroid/view/View;I)Landroid/graphics/drawable/Drawable;

    .line 736
    .line 737
    .line 738
    move-result-object v6

    .line 739
    goto :goto_b

    .line 740
    :cond_19
    new-instance v6, Landroid/util/TypedValue;

    .line 741
    .line 742
    invoke-direct {v6}, Landroid/util/TypedValue;-><init>()V

    .line 743
    .line 744
    .line 745
    invoke-virtual {v1}, Lq7/a;->i()Landroid/view/View;

    .line 746
    .line 747
    .line 748
    move-result-object v7

    .line 749
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 750
    .line 751
    .line 752
    move-result-object v7

    .line 753
    invoke-virtual {v7}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 754
    .line 755
    .line 756
    move-result-object v7

    .line 757
    const v9, 0x101030e

    .line 758
    .line 759
    .line 760
    invoke-virtual {v7, v9, v6, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 761
    .line 762
    .line 763
    invoke-virtual {v1}, Lq7/a;->i()Landroid/view/View;

    .line 764
    .line 765
    .line 766
    move-result-object v7

    .line 767
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 768
    .line 769
    .line 770
    move-result-object v7

    .line 771
    iget v6, v6, Landroid/util/TypedValue;->resourceId:I

    .line 772
    .line 773
    invoke-virtual {v7, v6}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 774
    .line 775
    .line 776
    move-result-object v6

    .line 777
    :goto_b
    iget-object v7, v0, Lq7/b;->Q:Ljava/lang/String;

    .line 778
    .line 779
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v9

    .line 783
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 784
    .line 785
    .line 786
    move-result v7

    .line 787
    if-eqz v7, :cond_1d

    .line 788
    .line 789
    invoke-virtual {v0}, Lq7/b;->L()Z

    .line 790
    .line 791
    .line 792
    move-result v7

    .line 793
    if-nez v7, :cond_1c

    .line 794
    .line 795
    invoke-virtual {v5}, Lm7/c;->d()Z

    .line 796
    .line 797
    .line 798
    move-result v7

    .line 799
    if-eqz v7, :cond_1a

    .line 800
    .line 801
    const/4 v7, -0x1

    .line 802
    iget v9, v0, Lq7/b;->j0:F

    .line 803
    .line 804
    invoke-static {v9, v7}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 805
    .line 806
    .line 807
    move-result v7

    .line 808
    goto :goto_c

    .line 809
    :cond_1a
    const/high16 v7, -0x1000000

    .line 810
    .line 811
    iget v9, v0, Lq7/b;->k0:F

    .line 812
    .line 813
    invoke-static {v9, v7}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 814
    .line 815
    .line 816
    move-result v7

    .line 817
    :goto_c
    invoke-virtual {v5}, Lm7/f;->b()I

    .line 818
    .line 819
    .line 820
    move-result v9

    .line 821
    invoke-virtual {v5}, Lm7/c;->d()Z

    .line 822
    .line 823
    .line 824
    move-result v13

    .line 825
    invoke-static {v9, v7, v13}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 826
    .line 827
    .line 828
    move-result v7

    .line 829
    invoke-virtual {v5}, Lm7/c;->d()Z

    .line 830
    .line 831
    .line 832
    move-result v9

    .line 833
    if-eqz v9, :cond_1b

    .line 834
    .line 835
    sget-object v9, Landroid/graphics/BlendMode;->LIGHTEN:Landroid/graphics/BlendMode;

    .line 836
    .line 837
    goto :goto_d

    .line 838
    :cond_1b
    sget-object v9, Landroid/graphics/BlendMode;->DARKEN:Landroid/graphics/BlendMode;

    .line 839
    .line 840
    :goto_d
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 841
    .line 842
    .line 843
    move-result-object v7

    .line 844
    new-instance v13, Lkotlin/Pair;

    .line 845
    .line 846
    invoke-direct {v13, v7, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 847
    .line 848
    .line 849
    goto :goto_e

    .line 850
    :cond_1c
    invoke-virtual {v1}, Lq7/a;->i()Landroid/view/View;

    .line 851
    .line 852
    .line 853
    move-result-object v7

    .line 854
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 855
    .line 856
    .line 857
    move-result-object v7

    .line 858
    const v9, 0x7f060447

    .line 859
    .line 860
    .line 861
    invoke-virtual {v7, v9}, Landroid/content/Context;->getColor(I)I

    .line 862
    .line 863
    .line 864
    move-result v7

    .line 865
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 866
    .line 867
    .line 868
    move-result-object v7

    .line 869
    sget-object v9, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    .line 870
    .line 871
    new-instance v13, Lkotlin/Pair;

    .line 872
    .line 873
    invoke-direct {v13, v7, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 874
    .line 875
    .line 876
    :goto_e
    invoke-virtual {v13}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 877
    .line 878
    .line 879
    move-result-object v7

    .line 880
    check-cast v7, Ljava/lang/Number;

    .line 881
    .line 882
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 883
    .line 884
    .line 885
    move-result v7

    .line 886
    invoke-virtual {v13}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    move-result-object v9

    .line 890
    check-cast v9, Landroid/graphics/BlendMode;

    .line 891
    .line 892
    new-instance v13, Landroid/graphics/drawable/ColorDrawable;

    .line 893
    .line 894
    invoke-direct {v13, v7}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 895
    .line 896
    .line 897
    invoke-virtual {v13, v9}, Landroid/graphics/drawable/ColorDrawable;->setTintBlendMode(Landroid/graphics/BlendMode;)V

    .line 898
    .line 899
    .line 900
    new-instance v7, Landroid/graphics/drawable/LayerDrawable;

    .line 901
    .line 902
    new-array v2, v2, [Landroid/graphics/drawable/Drawable;

    .line 903
    .line 904
    aput-object v13, v2, v3

    .line 905
    .line 906
    aput-object v6, v2, v4

    .line 907
    .line 908
    invoke-direct {v7, v2}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 909
    .line 910
    .line 911
    move-object v6, v7

    .line 912
    :cond_1d
    if-eqz v6, :cond_1e

    .line 913
    .line 914
    invoke-virtual {v1}, Lq7/a;->i()Landroid/view/View;

    .line 915
    .line 916
    .line 917
    move-result-object v2

    .line 918
    invoke-virtual {v2, v6}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 919
    .line 920
    .line 921
    :cond_1e
    invoke-virtual {v0}, Lq7/b;->L()Z

    .line 922
    .line 923
    .line 924
    move-result v2

    .line 925
    if-nez v2, :cond_27

    .line 926
    .line 927
    invoke-virtual {v5}, Lm7/c;->c()Lm7/d$a;

    .line 928
    .line 929
    .line 930
    move-result-object v2

    .line 931
    invoke-virtual {v1}, Lq7/a;->g()Lcom/apple/android/music/common/views/CustomTextView;

    .line 932
    .line 933
    .line 934
    move-result-object v6

    .line 935
    iget-object v7, v2, Lm7/d$a;->f:Landroid/content/res/ColorStateList;

    .line 936
    .line 937
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 938
    .line 939
    .line 940
    invoke-virtual {v1}, Lq7/a;->f()Lcom/apple/android/music/common/views/CustomTextView;

    .line 941
    .line 942
    .line 943
    move-result-object v6

    .line 944
    iget-object v7, v2, Lm7/d$a;->g:Landroid/content/res/ColorStateList;

    .line 945
    .line 946
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 947
    .line 948
    .line 949
    iget-object v6, v1, Lq7/a;->n:Lcom/apple/android/music/common/views/CustomTextView;

    .line 950
    .line 951
    if-eqz v6, :cond_1f

    .line 952
    .line 953
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 954
    .line 955
    .line 956
    :cond_1f
    iget-object v6, v1, Lq7/a;->m:Landroid/view/View;

    .line 957
    .line 958
    if-eqz v6, :cond_26

    .line 959
    .line 960
    invoke-virtual {v5}, Lm7/c;->a()Lm7/d;

    .line 961
    .line 962
    .line 963
    move-result-object v5

    .line 964
    iget v5, v5, Lm7/d;->k:I

    .line 965
    .line 966
    invoke-virtual {v6, v5}, Landroid/view/View;->setBackgroundColor(I)V

    .line 967
    .line 968
    .line 969
    invoke-virtual {v1}, Lq7/a;->e()Lcom/apple/android/music/common/views/IndexDancingBarView;

    .line 970
    .line 971
    .line 972
    move-result-object v5

    .line 973
    iget v6, v2, Lm7/d$a;->a:I

    .line 974
    .line 975
    invoke-virtual {v5, v6}, Lcom/apple/android/music/common/views/IndexDancingBarView;->setDancingBarColor(I)V

    .line 976
    .line 977
    .line 978
    invoke-virtual {v1}, Lq7/a;->e()Lcom/apple/android/music/common/views/IndexDancingBarView;

    .line 979
    .line 980
    .line 981
    move-result-object v5

    .line 982
    invoke-virtual {v5}, Lcom/apple/android/music/common/views/IndexDancingBarView;->getIndexView()Landroid/widget/TextView;

    .line 983
    .line 984
    .line 985
    move-result-object v5

    .line 986
    invoke-virtual {v5, v7}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 987
    .line 988
    .line 989
    invoke-virtual {v1}, Lq7/a;->b()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 990
    .line 991
    .line 992
    move-result-object v5

    .line 993
    iget-object v7, v5, Lcom/apple/android/music/common/views/i0;->b:Lcom/apple/android/music/common/views/CircleView;

    .line 994
    .line 995
    if-eqz v7, :cond_20

    .line 996
    .line 997
    iget v9, v2, Lm7/d$a;->c:I

    .line 998
    .line 999
    invoke-virtual {v7, v9}, Lcom/apple/android/music/common/views/CircleView;->setColor(I)V

    .line 1000
    .line 1001
    .line 1002
    :cond_20
    iget-object v7, v5, Lcom/apple/android/music/common/views/i0;->c:Lcom/apple/android/music/common/views/CircleProgressView;

    .line 1003
    .line 1004
    if-eqz v7, :cond_21

    .line 1005
    .line 1006
    invoke-virtual {v7, v6}, Lcom/apple/android/music/common/views/CircleProgressView;->setTintColor(I)V

    .line 1007
    .line 1008
    .line 1009
    :cond_21
    iget-object v5, v5, Lcom/apple/android/music/common/views/i0;->d:Landroid/widget/ProgressBar;

    .line 1010
    .line 1011
    if-eqz v5, :cond_22

    .line 1012
    .line 1013
    invoke-virtual {v5}, Landroid/widget/ProgressBar;->getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v5

    .line 1017
    sget-object v7, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 1018
    .line 1019
    invoke-virtual {v5, v6, v7}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 1020
    .line 1021
    .line 1022
    :cond_22
    invoke-virtual {v1}, Lq7/a;->g()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v5

    .line 1026
    iget v6, v2, Lm7/d$a;->b:I

    .line 1027
    .line 1028
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v6

    .line 1032
    invoke-virtual {v5, v6}, Lcom/apple/android/music/common/views/CustomTextView;->setExplicitBadgeColor(Ljava/lang/Integer;)V

    .line 1033
    .line 1034
    .line 1035
    sget v5, Lm7/f;->k:I

    .line 1036
    .line 1037
    invoke-virtual {v1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v5

    .line 1041
    filled-new-array {v5}, [Landroid/widget/ImageView;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v5

    .line 1045
    iget-object v2, v2, Lm7/d$a;->h:Landroid/content/res/ColorStateList;

    .line 1046
    .line 1047
    invoke-static {v2, v5}, Lm7/f$a;->b(Landroid/content/res/ColorStateList;[Landroid/widget/ImageView;)V

    .line 1048
    .line 1049
    .line 1050
    iget-object v5, v1, Lq7/a;->e:Landroid/widget/ImageView;

    .line 1051
    .line 1052
    if-eqz v5, :cond_25

    .line 1053
    .line 1054
    iget-object v6, v1, Lq7/a;->d:Landroid/widget/ImageView;

    .line 1055
    .line 1056
    if-eqz v6, :cond_24

    .line 1057
    .line 1058
    filled-new-array {v5, v6}, [Landroid/widget/ImageView;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v5

    .line 1062
    invoke-static {v2, v5}, Lm7/f$a;->b(Landroid/content/res/ColorStateList;[Landroid/widget/ImageView;)V

    .line 1063
    .line 1064
    .line 1065
    iget-object v5, v1, Lq7/a;->j:Landroid/widget/ImageView;

    .line 1066
    .line 1067
    if-eqz v5, :cond_23

    .line 1068
    .line 1069
    invoke-virtual {v1}, Lq7/a;->d()Landroid/widget/ImageView;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v6

    .line 1073
    filled-new-array {v5, v6}, [Landroid/widget/ImageView;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v5

    .line 1077
    invoke-static {v2, v5}, Lm7/f$a;->b(Landroid/content/res/ColorStateList;[Landroid/widget/ImageView;)V

    .line 1078
    .line 1079
    .line 1080
    goto :goto_f

    .line 1081
    :cond_23
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1082
    .line 1083
    .line 1084
    throw v16

    .line 1085
    :cond_24
    invoke-static {v12}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    throw v16

    .line 1089
    :cond_25
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1090
    .line 1091
    .line 1092
    throw v16

    .line 1093
    :cond_26
    const-string v0, "divider"

    .line 1094
    .line 1095
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1096
    .line 1097
    .line 1098
    throw v16

    .line 1099
    :cond_27
    :goto_f
    invoke-virtual {v1}, Lq7/a;->g()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v2

    .line 1103
    invoke-virtual {v0}, Lq7/b;->R()Z

    .line 1104
    .line 1105
    .line 1106
    move-result v5

    .line 1107
    if-nez v5, :cond_29

    .line 1108
    .line 1109
    invoke-virtual {v0}, Lq7/b;->M()Z

    .line 1110
    .line 1111
    .line 1112
    move-result v5

    .line 1113
    if-nez v5, :cond_28

    .line 1114
    .line 1115
    goto :goto_10

    .line 1116
    :cond_28
    move v5, v3

    .line 1117
    goto :goto_11

    .line 1118
    :cond_29
    :goto_10
    move v5, v4

    .line 1119
    :goto_11
    invoke-static {v2, v11, v5}, Lq8/G0;->s(Landroid/widget/TextView;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 1120
    .line 1121
    .line 1122
    invoke-virtual {v1}, Lq7/a;->f()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v1

    .line 1126
    invoke-virtual {v0}, Lq7/b;->R()Z

    .line 1127
    .line 1128
    .line 1129
    move-result v2

    .line 1130
    if-nez v2, :cond_2a

    .line 1131
    .line 1132
    invoke-virtual {v0}, Lq7/b;->M()Z

    .line 1133
    .line 1134
    .line 1135
    move-result v0

    .line 1136
    if-nez v0, :cond_2b

    .line 1137
    .line 1138
    :cond_2a
    move v3, v4

    .line 1139
    :cond_2b
    invoke-static {v1, v11, v3}, Lq8/G0;->s(Landroid/widget/TextView;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 1140
    .line 1141
    .line 1142
    return-void

    .line 1143
    :cond_2c
    move-object/from16 v16, v9

    .line 1144
    .line 1145
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1146
    .line 1147
    .line 1148
    throw v16

    .line 1149
    :cond_2d
    move-object/from16 v16, v9

    .line 1150
    .line 1151
    invoke-static {v12}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1152
    .line 1153
    .line 1154
    throw v16

    .line 1155
    :cond_2e
    move-object/from16 v16, v9

    .line 1156
    .line 1157
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1158
    .line 1159
    .line 1160
    throw v16
.end method

.method public final K(Lq7/a;Lcom/airbnb/epoxy/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/a;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p2, Lq7/b;

    .line 7
    .line 8
    invoke-virtual {p2}, Lq7/b;->Q()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    invoke-virtual {p0}, Lq7/b;->Q()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eq p2, v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lq7/a;->c()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0}, Lq7/b;->Q()Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/CustomCheckBox;->setChecked(Z)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-virtual {p0, p1}, Lq7/b;->J(Lq7/a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public L()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->U:Z

    .line 2
    .line 3
    return p0
.end method

.method public M()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->W:Z

    .line 2
    .line 3
    return p0
.end method

.method public N()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->e0:Z

    .line 2
    .line 3
    return p0
.end method

.method public O()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->Y:Z

    .line 2
    .line 3
    return p0
.end method

.method public P()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->b0:Z

    .line 2
    .line 3
    return p0
.end method

.method public Q()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->V:Z

    .line 2
    .line 3
    return p0
.end method

.method public R()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->d0:Z

    .line 2
    .line 3
    return p0
.end method

.method public S(Lq7/a;)V
    .locals 0

    .line 1
    const-string p0, "holder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lq7/a;->i()Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final bridge synthetic f(Lcom/airbnb/epoxy/u;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lq7/b;->K(Lq7/a;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic h(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lq7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p2, p1}, Lq7/b;->K(Lq7/a;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic i(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq7/b;->J(Lq7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
