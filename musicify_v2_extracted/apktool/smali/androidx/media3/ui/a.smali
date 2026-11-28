.class public final Landroidx/media3/ui/a;
.super Landroid/view/View;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/ui/SubtitleView$a;


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LB3/a;",
            ">;"
        }
    .end annotation
.end field

.field public c:F

.field public d:LL4/b;

.field public e:F

.field public f:F

.field public g:F

.field public h:F

.field public j:F

.field public k:F

.field public final l:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/media3/ui/a;->a:Ljava/util/ArrayList;

    .line 11
    .line 12
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 13
    .line 14
    iput-object v0, p0, Landroidx/media3/ui/a;->b:Ljava/util/List;

    .line 15
    .line 16
    const v0, 0x3d5a511a    # 0.0533f

    .line 17
    .line 18
    .line 19
    iput v0, p0, Landroidx/media3/ui/a;->c:F

    .line 20
    .line 21
    sget-object v0, LL4/b;->g:LL4/b;

    .line 22
    .line 23
    iput-object v0, p0, Landroidx/media3/ui/a;->d:LL4/b;

    .line 24
    .line 25
    const v0, 0x3e4ccccd    # 0.2f

    .line 26
    .line 27
    .line 28
    iput v0, p0, Landroidx/media3/ui/a;->e:F

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 39
    .line 40
    iput p1, p0, Landroidx/media3/ui/a;->l:F

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;LL4/b;Ljava/util/List;FFFFFFF)V
    .locals 1

    .line 1
    invoke-static {p1}, LL4/g;->a(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-interface {p3}, Ljava/util/Collection;->stream()Ljava/util/stream/Stream;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    new-instance v0, LL4/c;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {p3, v0}, Ljava/util/stream/Stream;->map(Ljava/util/function/Function;)Ljava/util/stream/Stream;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-static {}, Ljava/util/stream/Collectors;->toList()Ljava/util/stream/Collector;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {p3, v0}, Ljava/util/stream/Stream;->collect(Ljava/util/stream/Collector;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    check-cast p3, Ljava/util/List;

    .line 27
    .line 28
    iput-object p3, p0, Landroidx/media3/ui/a;->b:Ljava/util/List;

    .line 29
    .line 30
    iput-object p2, p0, Landroidx/media3/ui/a;->d:LL4/b;

    .line 31
    .line 32
    iput p4, p0, Landroidx/media3/ui/a;->c:F

    .line 33
    .line 34
    iput p5, p0, Landroidx/media3/ui/a;->e:F

    .line 35
    .line 36
    iget p2, p0, Landroidx/media3/ui/a;->l:F

    .line 37
    .line 38
    mul-float/2addr p6, p2

    .line 39
    iput p6, p0, Landroidx/media3/ui/a;->f:F

    .line 40
    .line 41
    mul-float/2addr p7, p2

    .line 42
    iput p7, p0, Landroidx/media3/ui/a;->g:F

    .line 43
    .line 44
    mul-float/2addr p8, p2

    .line 45
    iput p8, p0, Landroidx/media3/ui/a;->h:F

    .line 46
    .line 47
    mul-float/2addr p9, p2

    .line 48
    iput p9, p0, Landroidx/media3/ui/a;->j:F

    .line 49
    .line 50
    mul-float/2addr p10, p2

    .line 51
    iput p10, p0, Landroidx/media3/ui/a;->k:F

    .line 52
    .line 53
    :goto_0
    iget-object p2, p0, Landroidx/media3/ui/a;->a:Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result p4

    .line 63
    if-ge p3, p4, :cond_0

    .line 64
    .line 65
    new-instance p3, LL4/k;

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p4

    .line 71
    invoke-direct {p3, p4}, LL4/k;-><init>(Landroid/content/Context;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 57

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v4, v0, Landroidx/media3/ui/a;->b:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v5

    .line 11
    if-eqz v5, :cond_0

    .line 12
    .line 13
    goto/16 :goto_2f

    .line 14
    .line 15
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 32
    .line 33
    .line 34
    move-result v9

    .line 35
    sub-int/2addr v8, v9

    .line 36
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 37
    .line 38
    .line 39
    move-result v9

    .line 40
    sub-int v9, v5, v9

    .line 41
    .line 42
    if-le v9, v7, :cond_3b

    .line 43
    .line 44
    if-gt v8, v6, :cond_1

    .line 45
    .line 46
    goto/16 :goto_2f

    .line 47
    .line 48
    :cond_1
    sub-int v10, v9, v7

    .line 49
    .line 50
    iget v11, v0, Landroidx/media3/ui/a;->c:F

    .line 51
    .line 52
    const/4 v12, 0x0

    .line 53
    invoke-static {v12, v5, v10, v11}, LL4/l;->b(IIIF)F

    .line 54
    .line 55
    .line 56
    move-result v11

    .line 57
    const/4 v13, 0x0

    .line 58
    cmpg-float v14, v11, v13

    .line 59
    .line 60
    if-gtz v14, :cond_2

    .line 61
    .line 62
    goto/16 :goto_2f

    .line 63
    .line 64
    :cond_2
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result v14

    .line 68
    move v15, v12

    .line 69
    :goto_0
    if-ge v15, v14, :cond_3b

    .line 70
    .line 71
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v16

    .line 75
    move/from16 v17, v13

    .line 76
    .line 77
    move-object/from16 v13, v16

    .line 78
    .line 79
    check-cast v13, LB3/a;

    .line 80
    .line 81
    iget v2, v13, LB3/a;->p:I

    .line 82
    .line 83
    const/high16 v18, 0x3f800000    # 1.0f

    .line 84
    .line 85
    const/high16 v12, -0x80000000

    .line 86
    .line 87
    const v3, -0x800001

    .line 88
    .line 89
    .line 90
    if-eq v2, v12, :cond_6

    .line 91
    .line 92
    invoke-virtual {v13}, LB3/a;->a()LB3/a$a;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    iput v3, v2, LB3/a$a;->h:F

    .line 97
    .line 98
    iput v12, v2, LB3/a$a;->i:I

    .line 99
    .line 100
    const/4 v12, 0x0

    .line 101
    iput-object v12, v2, LB3/a$a;->c:Landroid/text/Layout$Alignment;

    .line 102
    .line 103
    move/from16 v20, v3

    .line 104
    .line 105
    iget v3, v13, LB3/a;->f:I

    .line 106
    .line 107
    iget v12, v13, LB3/a;->e:F

    .line 108
    .line 109
    if-nez v3, :cond_3

    .line 110
    .line 111
    sub-float v3, v18, v12

    .line 112
    .line 113
    iput v3, v2, LB3/a$a;->e:F

    .line 114
    .line 115
    const/4 v3, 0x0

    .line 116
    iput v3, v2, LB3/a$a;->f:I

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_3
    neg-float v3, v12

    .line 120
    sub-float v3, v3, v18

    .line 121
    .line 122
    iput v3, v2, LB3/a$a;->e:F

    .line 123
    .line 124
    const/4 v3, 0x1

    .line 125
    iput v3, v2, LB3/a$a;->f:I

    .line 126
    .line 127
    :goto_1
    iget v3, v13, LB3/a;->g:I

    .line 128
    .line 129
    if-eqz v3, :cond_5

    .line 130
    .line 131
    const/4 v12, 0x2

    .line 132
    if-eq v3, v12, :cond_4

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_4
    const/4 v3, 0x0

    .line 136
    iput v3, v2, LB3/a$a;->g:I

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_5
    const/4 v12, 0x2

    .line 140
    iput v12, v2, LB3/a$a;->g:I

    .line 141
    .line 142
    :goto_2
    invoke-virtual {v2}, LB3/a$a;->a()LB3/a;

    .line 143
    .line 144
    .line 145
    move-result-object v13

    .line 146
    goto :goto_3

    .line 147
    :cond_6
    move/from16 v20, v3

    .line 148
    .line 149
    :goto_3
    iget v2, v13, LB3/a;->n:I

    .line 150
    .line 151
    iget v3, v13, LB3/a;->o:F

    .line 152
    .line 153
    invoke-static {v2, v5, v10, v3}, LL4/l;->b(IIIF)F

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    iget v3, v13, LB3/a;->e:F

    .line 158
    .line 159
    cmpl-float v12, v3, v20

    .line 160
    .line 161
    move-object/from16 v22, v4

    .line 162
    .line 163
    iget v4, v13, LB3/a;->f:I

    .line 164
    .line 165
    if-eqz v12, :cond_7

    .line 166
    .line 167
    const/4 v12, 0x1

    .line 168
    if-eq v4, v12, :cond_8

    .line 169
    .line 170
    :cond_7
    move v12, v5

    .line 171
    move/from16 v23, v6

    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_8
    move v12, v5

    .line 175
    move/from16 v23, v6

    .line 176
    .line 177
    const/4 v5, 0x0

    .line 178
    const/16 v26, 0x0

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :goto_4
    int-to-double v5, v10

    .line 182
    const-wide v24, 0x3fa999999999999aL    # 0.05

    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    mul-double v5, v5, v24

    .line 188
    .line 189
    double-to-int v5, v5

    .line 190
    sub-int v6, v8, v23

    .line 191
    .line 192
    move/from16 v26, v5

    .line 193
    .line 194
    int-to-double v5, v6

    .line 195
    mul-double v5, v5, v24

    .line 196
    .line 197
    double-to-int v5, v5

    .line 198
    :goto_5
    iget-object v6, v0, Landroidx/media3/ui/a;->a:Ljava/util/ArrayList;

    .line 199
    .line 200
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    check-cast v6, LL4/k;

    .line 205
    .line 206
    move/from16 v24, v5

    .line 207
    .line 208
    iget-object v5, v0, Landroidx/media3/ui/a;->d:LL4/b;

    .line 209
    .line 210
    move/from16 v25, v7

    .line 211
    .line 212
    iget v7, v0, Landroidx/media3/ui/a;->e:F

    .line 213
    .line 214
    move/from16 v27, v8

    .line 215
    .line 216
    iget v8, v0, Landroidx/media3/ui/a;->f:F

    .line 217
    .line 218
    move/from16 v28, v9

    .line 219
    .line 220
    iget v9, v0, Landroidx/media3/ui/a;->g:F

    .line 221
    .line 222
    move/from16 v29, v10

    .line 223
    .line 224
    iget v10, v0, Landroidx/media3/ui/a;->h:F

    .line 225
    .line 226
    move/from16 v30, v12

    .line 227
    .line 228
    iget v12, v0, Landroidx/media3/ui/a;->j:F

    .line 229
    .line 230
    move/from16 v31, v14

    .line 231
    .line 232
    iget v14, v0, Landroidx/media3/ui/a;->k:F

    .line 233
    .line 234
    add-int v0, v23, v26

    .line 235
    .line 236
    move/from16 v32, v15

    .line 237
    .line 238
    add-int v15, v25, v24

    .line 239
    .line 240
    move/from16 v24, v14

    .line 241
    .line 242
    sub-int v14, v27, v26

    .line 243
    .line 244
    move/from16 v33, v12

    .line 245
    .line 246
    sub-int v12, v28, v26

    .line 247
    .line 248
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    move/from16 v26, v10

    .line 252
    .line 253
    iget-object v10, v13, LB3/a;->d:Landroid/graphics/Bitmap;

    .line 254
    .line 255
    move/from16 v34, v9

    .line 256
    .line 257
    if-nez v10, :cond_9

    .line 258
    .line 259
    const/4 v9, 0x1

    .line 260
    :goto_6
    move/from16 v35, v8

    .line 261
    .line 262
    goto :goto_7

    .line 263
    :cond_9
    const/4 v9, 0x0

    .line 264
    goto :goto_6

    .line 265
    :goto_7
    iget-object v8, v13, LB3/a;->a:Ljava/lang/CharSequence;

    .line 266
    .line 267
    if-eqz v9, :cond_c

    .line 268
    .line 269
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 270
    .line 271
    .line 272
    move-result v36

    .line 273
    if-eqz v36, :cond_a

    .line 274
    .line 275
    move-object v0, v1

    .line 276
    move v1, v11

    .line 277
    :goto_8
    const/4 v11, 0x2

    .line 278
    const/4 v12, 0x0

    .line 279
    :goto_9
    const/16 v19, 0x1

    .line 280
    .line 281
    goto/16 :goto_2e

    .line 282
    .line 283
    :cond_a
    move/from16 v36, v7

    .line 284
    .line 285
    iget-boolean v7, v13, LB3/a;->l:Z

    .line 286
    .line 287
    if-eqz v7, :cond_b

    .line 288
    .line 289
    iget v7, v13, LB3/a;->m:I

    .line 290
    .line 291
    goto :goto_a

    .line 292
    :cond_b
    iget v7, v5, LL4/b;->c:I

    .line 293
    .line 294
    :goto_a
    move/from16 v37, v2

    .line 295
    .line 296
    goto :goto_b

    .line 297
    :cond_c
    move/from16 v36, v7

    .line 298
    .line 299
    const/high16 v7, -0x1000000

    .line 300
    .line 301
    goto :goto_a

    .line 302
    :goto_b
    iget-object v2, v6, LL4/k;->j:Ljava/lang/CharSequence;

    .line 303
    .line 304
    move/from16 v46, v11

    .line 305
    .line 306
    iget-object v11, v6, LL4/k;->f:Landroid/text/TextPaint;

    .line 307
    .line 308
    move-object/from16 v40, v11

    .line 309
    .line 310
    iget v11, v13, LB3/a;->k:F

    .line 311
    .line 312
    move/from16 v38, v11

    .line 313
    .line 314
    iget v11, v13, LB3/a;->j:F

    .line 315
    .line 316
    move/from16 v39, v11

    .line 317
    .line 318
    iget v11, v13, LB3/a;->i:I

    .line 319
    .line 320
    move/from16 v41, v11

    .line 321
    .line 322
    iget v11, v13, LB3/a;->h:F

    .line 323
    .line 324
    move/from16 v42, v11

    .line 325
    .line 326
    iget v11, v13, LB3/a;->g:I

    .line 327
    .line 328
    iget-object v13, v13, LB3/a;->b:Landroid/text/Layout$Alignment;

    .line 329
    .line 330
    if-eq v2, v8, :cond_e

    .line 331
    .line 332
    if-eqz v2, :cond_d

    .line 333
    .line 334
    invoke-virtual {v2, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v2

    .line 338
    if-eqz v2, :cond_d

    .line 339
    .line 340
    goto :goto_c

    .line 341
    :cond_d
    move/from16 v43, v11

    .line 342
    .line 343
    goto/16 :goto_d

    .line 344
    .line 345
    :cond_e
    :goto_c
    iget-object v2, v6, LL4/k;->k:Landroid/text/Layout$Alignment;

    .line 346
    .line 347
    invoke-static {v2, v13}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v2

    .line 351
    if-eqz v2, :cond_d

    .line 352
    .line 353
    iget-object v2, v6, LL4/k;->l:Landroid/graphics/Bitmap;

    .line 354
    .line 355
    if-ne v2, v10, :cond_d

    .line 356
    .line 357
    iget v2, v6, LL4/k;->m:F

    .line 358
    .line 359
    cmpl-float v2, v2, v3

    .line 360
    .line 361
    if-nez v2, :cond_d

    .line 362
    .line 363
    iget v2, v6, LL4/k;->n:I

    .line 364
    .line 365
    if-ne v2, v4, :cond_d

    .line 366
    .line 367
    iget v2, v6, LL4/k;->o:I

    .line 368
    .line 369
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    move/from16 v43, v11

    .line 374
    .line 375
    invoke-static/range {v43 .. v43}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 376
    .line 377
    .line 378
    move-result-object v11

    .line 379
    invoke-virtual {v2, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    if-eqz v2, :cond_f

    .line 384
    .line 385
    iget v2, v6, LL4/k;->p:F

    .line 386
    .line 387
    cmpl-float v2, v2, v42

    .line 388
    .line 389
    if-nez v2, :cond_f

    .line 390
    .line 391
    iget v2, v6, LL4/k;->q:I

    .line 392
    .line 393
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    invoke-static/range {v41 .. v41}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 398
    .line 399
    .line 400
    move-result-object v11

    .line 401
    invoke-virtual {v2, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    if-eqz v2, :cond_f

    .line 406
    .line 407
    iget v2, v6, LL4/k;->r:F

    .line 408
    .line 409
    cmpl-float v2, v2, v39

    .line 410
    .line 411
    if-nez v2, :cond_f

    .line 412
    .line 413
    iget v2, v6, LL4/k;->s:F

    .line 414
    .line 415
    cmpl-float v2, v2, v38

    .line 416
    .line 417
    if-nez v2, :cond_f

    .line 418
    .line 419
    iget v2, v6, LL4/k;->t:I

    .line 420
    .line 421
    iget v11, v5, LL4/b;->a:I

    .line 422
    .line 423
    if-ne v2, v11, :cond_f

    .line 424
    .line 425
    iget v2, v6, LL4/k;->u:I

    .line 426
    .line 427
    iget v11, v5, LL4/b;->b:I

    .line 428
    .line 429
    if-ne v2, v11, :cond_f

    .line 430
    .line 431
    iget v2, v6, LL4/k;->v:I

    .line 432
    .line 433
    if-ne v2, v7, :cond_f

    .line 434
    .line 435
    iget v2, v6, LL4/k;->x:I

    .line 436
    .line 437
    iget v11, v5, LL4/b;->d:I

    .line 438
    .line 439
    if-ne v2, v11, :cond_f

    .line 440
    .line 441
    iget v2, v6, LL4/k;->w:I

    .line 442
    .line 443
    iget v11, v5, LL4/b;->e:I

    .line 444
    .line 445
    if-ne v2, v11, :cond_f

    .line 446
    .line 447
    invoke-virtual/range {v40 .. v40}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    iget-object v11, v5, LL4/b;->f:Landroid/graphics/Typeface;

    .line 452
    .line 453
    invoke-static {v2, v11}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move-result v2

    .line 457
    if-eqz v2, :cond_f

    .line 458
    .line 459
    iget v2, v6, LL4/k;->y:F

    .line 460
    .line 461
    cmpl-float v2, v2, v46

    .line 462
    .line 463
    if-nez v2, :cond_f

    .line 464
    .line 465
    iget v2, v6, LL4/k;->z:F

    .line 466
    .line 467
    cmpl-float v2, v2, v37

    .line 468
    .line 469
    if-nez v2, :cond_f

    .line 470
    .line 471
    iget v2, v6, LL4/k;->A:F

    .line 472
    .line 473
    cmpl-float v11, v2, v36

    .line 474
    .line 475
    if-nez v11, :cond_f

    .line 476
    .line 477
    sub-float v2, v2, v36

    .line 478
    .line 479
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 480
    .line 481
    .line 482
    move-result v2

    .line 483
    const v11, 0x38d1b717    # 1.0E-4f

    .line 484
    .line 485
    .line 486
    cmpg-float v2, v2, v11

    .line 487
    .line 488
    if-gez v2, :cond_f

    .line 489
    .line 490
    iget v2, v6, LL4/k;->B:F

    .line 491
    .line 492
    sub-float v2, v2, v35

    .line 493
    .line 494
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 495
    .line 496
    .line 497
    move-result v2

    .line 498
    cmpg-float v2, v2, v11

    .line 499
    .line 500
    if-gez v2, :cond_f

    .line 501
    .line 502
    iget v2, v6, LL4/k;->C:F

    .line 503
    .line 504
    sub-float v2, v2, v34

    .line 505
    .line 506
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 507
    .line 508
    .line 509
    move-result v2

    .line 510
    cmpg-float v2, v2, v11

    .line 511
    .line 512
    if-gez v2, :cond_f

    .line 513
    .line 514
    iget v2, v6, LL4/k;->D:F

    .line 515
    .line 516
    sub-float v2, v2, v26

    .line 517
    .line 518
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 519
    .line 520
    .line 521
    move-result v2

    .line 522
    cmpg-float v2, v2, v11

    .line 523
    .line 524
    if-gez v2, :cond_f

    .line 525
    .line 526
    iget v2, v6, LL4/k;->E:F

    .line 527
    .line 528
    sub-float v2, v2, v33

    .line 529
    .line 530
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 531
    .line 532
    .line 533
    move-result v2

    .line 534
    cmpg-float v2, v2, v11

    .line 535
    .line 536
    if-gez v2, :cond_f

    .line 537
    .line 538
    iget v2, v6, LL4/k;->F:F

    .line 539
    .line 540
    sub-float v2, v2, v24

    .line 541
    .line 542
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 543
    .line 544
    .line 545
    move-result v2

    .line 546
    cmpg-float v2, v2, v11

    .line 547
    .line 548
    if-gez v2, :cond_f

    .line 549
    .line 550
    iget v2, v6, LL4/k;->G:I

    .line 551
    .line 552
    if-ne v2, v0, :cond_f

    .line 553
    .line 554
    iget v2, v6, LL4/k;->H:I

    .line 555
    .line 556
    if-ne v2, v15, :cond_f

    .line 557
    .line 558
    iget v2, v6, LL4/k;->I:I

    .line 559
    .line 560
    if-ne v2, v14, :cond_f

    .line 561
    .line 562
    iget v2, v6, LL4/k;->J:I

    .line 563
    .line 564
    if-ne v2, v12, :cond_f

    .line 565
    .line 566
    invoke-virtual {v6, v1, v9}, LL4/k;->a(Landroid/graphics/Canvas;Z)V

    .line 567
    .line 568
    .line 569
    move-object v0, v1

    .line 570
    move/from16 v1, v46

    .line 571
    .line 572
    goto/16 :goto_8

    .line 573
    .line 574
    :cond_f
    :goto_d
    sget-object v2, LL4/a;->a:LTf/q;

    .line 575
    .line 576
    if-nez v8, :cond_11

    .line 577
    .line 578
    :cond_10
    move/from16 v47, v9

    .line 579
    .line 580
    move/from16 v44, v12

    .line 581
    .line 582
    move/from16 v50, v14

    .line 583
    .line 584
    goto/16 :goto_1a

    .line 585
    .line 586
    :cond_11
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 587
    .line 588
    .line 589
    move-result v2

    .line 590
    const/4 v11, 0x0

    .line 591
    :goto_e
    if-ge v11, v2, :cond_10

    .line 592
    .line 593
    invoke-static {v8, v11}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 594
    .line 595
    .line 596
    move-result v44

    .line 597
    move/from16 v45, v2

    .line 598
    .line 599
    invoke-static/range {v44 .. v44}, Ljava/lang/Character;->getDirectionality(I)B

    .line 600
    .line 601
    .line 602
    move-result v2

    .line 603
    move/from16 v47, v11

    .line 604
    .line 605
    const/4 v11, 0x1

    .line 606
    if-eq v2, v11, :cond_13

    .line 607
    .line 608
    const/4 v11, 0x2

    .line 609
    if-eq v2, v11, :cond_13

    .line 610
    .line 611
    const/16 v11, 0x10

    .line 612
    .line 613
    if-eq v2, v11, :cond_13

    .line 614
    .line 615
    const/16 v11, 0x11

    .line 616
    .line 617
    if-ne v2, v11, :cond_12

    .line 618
    .line 619
    goto :goto_f

    .line 620
    :cond_12
    invoke-static/range {v44 .. v44}, Ljava/lang/Character;->charCount(I)I

    .line 621
    .line 622
    .line 623
    move-result v2

    .line 624
    add-int v11, v2, v47

    .line 625
    .line 626
    move/from16 v2, v45

    .line 627
    .line 628
    goto :goto_e

    .line 629
    :cond_13
    :goto_f
    invoke-static {}, Landroid/text/BidiFormatter;->getInstance()Landroid/text/BidiFormatter;

    .line 630
    .line 631
    .line 632
    move-result-object v2

    .line 633
    instance-of v11, v8, Landroid/text/Spanned;

    .line 634
    .line 635
    if-eqz v11, :cond_14

    .line 636
    .line 637
    move-object v11, v8

    .line 638
    check-cast v11, Landroid/text/Spanned;

    .line 639
    .line 640
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 641
    .line 642
    .line 643
    move-result v1

    .line 644
    move/from16 v47, v9

    .line 645
    .line 646
    const-class v9, Ljava/lang/Object;

    .line 647
    .line 648
    move/from16 v44, v12

    .line 649
    .line 650
    const/4 v12, 0x0

    .line 651
    invoke-interface {v11, v12, v1, v9}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 652
    .line 653
    .line 654
    move-result-object v1

    .line 655
    array-length v9, v1

    .line 656
    new-array v9, v9, [I

    .line 657
    .line 658
    array-length v12, v1

    .line 659
    new-array v12, v12, [I

    .line 660
    .line 661
    move-object/from16 v21, v1

    .line 662
    .line 663
    const/4 v1, -0x1

    .line 664
    invoke-static {v9, v1}, Ljava/util/Arrays;->fill([II)V

    .line 665
    .line 666
    .line 667
    invoke-static {v12, v1}, Ljava/util/Arrays;->fill([II)V

    .line 668
    .line 669
    .line 670
    move-object/from16 v1, v21

    .line 671
    .line 672
    move-object/from16 v21, v9

    .line 673
    .line 674
    goto :goto_10

    .line 675
    :cond_14
    move/from16 v47, v9

    .line 676
    .line 677
    move/from16 v44, v12

    .line 678
    .line 679
    const/4 v1, 0x0

    .line 680
    const/4 v11, 0x0

    .line 681
    const/4 v12, 0x0

    .line 682
    const/16 v21, 0x0

    .line 683
    .line 684
    :goto_10
    invoke-interface {v8}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 685
    .line 686
    .line 687
    move-result-object v9

    .line 688
    move-object/from16 v45, v12

    .line 689
    .line 690
    const-string v12, "\r\n"

    .line 691
    .line 692
    invoke-virtual {v9, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 693
    .line 694
    .line 695
    move-result v9

    .line 696
    if-eqz v9, :cond_15

    .line 697
    .line 698
    sget-object v9, LL4/a;->b:LTf/q;

    .line 699
    .line 700
    invoke-virtual {v9, v8}, LTf/q;->b(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 701
    .line 702
    .line 703
    move-result-object v8

    .line 704
    const/4 v9, 0x2

    .line 705
    goto :goto_11

    .line 706
    :cond_15
    sget-object v9, LL4/a;->a:LTf/q;

    .line 707
    .line 708
    invoke-virtual {v9, v8}, LTf/q;->b(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 709
    .line 710
    .line 711
    move-result-object v8

    .line 712
    const/4 v9, 0x1

    .line 713
    :goto_11
    new-instance v12, Ljava/util/ArrayList;

    .line 714
    .line 715
    move-object/from16 v48, v8

    .line 716
    .line 717
    invoke-interface/range {v48 .. v48}, Ljava/util/List;->size()I

    .line 718
    .line 719
    .line 720
    move-result v8

    .line 721
    invoke-direct {v12, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 722
    .line 723
    .line 724
    invoke-interface/range {v48 .. v48}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 725
    .line 726
    .line 727
    move-result-object v8

    .line 728
    move-object/from16 v49, v8

    .line 729
    .line 730
    const/4 v8, 0x0

    .line 731
    const/16 v48, 0x0

    .line 732
    .line 733
    :goto_12
    invoke-interface/range {v49 .. v49}, Ljava/util/Iterator;->hasNext()Z

    .line 734
    .line 735
    .line 736
    move-result v50

    .line 737
    if-eqz v50, :cond_1e

    .line 738
    .line 739
    invoke-interface/range {v49 .. v49}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 740
    .line 741
    .line 742
    move-result-object v50

    .line 743
    move/from16 v51, v9

    .line 744
    .line 745
    move-object/from16 v9, v50

    .line 746
    .line 747
    check-cast v9, Ljava/lang/String;

    .line 748
    .line 749
    move/from16 v50, v14

    .line 750
    .line 751
    sget-object v14, Landroid/text/TextDirectionHeuristics;->LTR:Landroid/text/TextDirectionHeuristic;

    .line 752
    .line 753
    invoke-virtual {v2, v9, v14}, Landroid/text/BidiFormatter;->unicodeWrap(Ljava/lang/String;Landroid/text/TextDirectionHeuristic;)Ljava/lang/String;

    .line 754
    .line 755
    .line 756
    move-result-object v14

    .line 757
    if-eqz v1, :cond_1d

    .line 758
    .line 759
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 760
    .line 761
    .line 762
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 763
    .line 764
    .line 765
    invoke-virtual/range {v45 .. v45}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 766
    .line 767
    .line 768
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 769
    .line 770
    .line 771
    move-result v52

    .line 772
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 773
    .line 774
    .line 775
    move-result v53

    .line 776
    sub-int v52, v52, v53

    .line 777
    .line 778
    if-lez v52, :cond_16

    .line 779
    .line 780
    const/16 v19, 0x1

    .line 781
    .line 782
    add-int/lit8 v48, v48, 0x1

    .line 783
    .line 784
    :cond_16
    move-object/from16 v53, v2

    .line 785
    .line 786
    move-object/from16 v54, v9

    .line 787
    .line 788
    const/4 v2, 0x0

    .line 789
    :goto_13
    array-length v9, v1

    .line 790
    if-ge v2, v9, :cond_1b

    .line 791
    .line 792
    aget v9, v21, v2

    .line 793
    .line 794
    if-gez v9, :cond_17

    .line 795
    .line 796
    aget-object v9, v1, v2

    .line 797
    .line 798
    invoke-interface {v11, v9}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 799
    .line 800
    .line 801
    move-result v9

    .line 802
    if-lt v9, v8, :cond_17

    .line 803
    .line 804
    aget-object v9, v1, v2

    .line 805
    .line 806
    invoke-interface {v11, v9}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 807
    .line 808
    .line 809
    move-result v9

    .line 810
    invoke-virtual/range {v54 .. v54}, Ljava/lang/String;->length()I

    .line 811
    .line 812
    .line 813
    move-result v55

    .line 814
    move/from16 v56, v2

    .line 815
    .line 816
    add-int v2, v55, v8

    .line 817
    .line 818
    if-ge v9, v2, :cond_18

    .line 819
    .line 820
    aput v48, v21, v56

    .line 821
    .line 822
    goto :goto_14

    .line 823
    :cond_17
    move/from16 v56, v2

    .line 824
    .line 825
    :cond_18
    :goto_14
    aget v2, v45, v56

    .line 826
    .line 827
    if-gez v2, :cond_19

    .line 828
    .line 829
    aget-object v2, v1, v56

    .line 830
    .line 831
    invoke-interface {v11, v2}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 832
    .line 833
    .line 834
    move-result v2

    .line 835
    const/16 v19, 0x1

    .line 836
    .line 837
    add-int/lit8 v2, v2, -0x1

    .line 838
    .line 839
    if-lt v2, v8, :cond_1a

    .line 840
    .line 841
    aget-object v2, v1, v56

    .line 842
    .line 843
    invoke-interface {v11, v2}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 844
    .line 845
    .line 846
    move-result v2

    .line 847
    add-int/lit8 v2, v2, -0x1

    .line 848
    .line 849
    invoke-virtual/range {v54 .. v54}, Ljava/lang/String;->length()I

    .line 850
    .line 851
    .line 852
    move-result v9

    .line 853
    add-int/2addr v9, v8

    .line 854
    if-ge v2, v9, :cond_1a

    .line 855
    .line 856
    aput v48, v45, v56

    .line 857
    .line 858
    goto :goto_15

    .line 859
    :cond_19
    const/16 v19, 0x1

    .line 860
    .line 861
    :cond_1a
    :goto_15
    add-int/lit8 v2, v56, 0x1

    .line 862
    .line 863
    goto :goto_13

    .line 864
    :cond_1b
    const/16 v19, 0x1

    .line 865
    .line 866
    invoke-virtual/range {v54 .. v54}, Ljava/lang/String;->length()I

    .line 867
    .line 868
    .line 869
    move-result v2

    .line 870
    add-int v2, v2, v51

    .line 871
    .line 872
    add-int/2addr v2, v8

    .line 873
    if-lez v52, :cond_1c

    .line 874
    .line 875
    add-int/lit8 v48, v48, 0x1

    .line 876
    .line 877
    :cond_1c
    move v8, v2

    .line 878
    goto :goto_16

    .line 879
    :cond_1d
    move-object/from16 v53, v2

    .line 880
    .line 881
    :goto_16
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 882
    .line 883
    .line 884
    move/from16 v14, v50

    .line 885
    .line 886
    move/from16 v9, v51

    .line 887
    .line 888
    move-object/from16 v2, v53

    .line 889
    .line 890
    goto/16 :goto_12

    .line 891
    .line 892
    :cond_1e
    move/from16 v50, v14

    .line 893
    .line 894
    new-instance v8, Landroid/text/SpannableStringBuilder;

    .line 895
    .line 896
    sget-object v2, LL4/a;->c:LTf/f;

    .line 897
    .line 898
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 899
    .line 900
    .line 901
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 902
    .line 903
    .line 904
    move-result-object v9

    .line 905
    new-instance v12, Ljava/lang/StringBuilder;

    .line 906
    .line 907
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 908
    .line 909
    .line 910
    invoke-virtual {v2, v12, v9}, LTf/f;->a(Ljava/lang/StringBuilder;Ljava/util/Iterator;)V

    .line 911
    .line 912
    .line 913
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 914
    .line 915
    .line 916
    move-result-object v2

    .line 917
    invoke-direct {v8, v2}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 918
    .line 919
    .line 920
    if-eqz v1, :cond_20

    .line 921
    .line 922
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 923
    .line 924
    .line 925
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 926
    .line 927
    .line 928
    invoke-virtual/range {v45 .. v45}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 929
    .line 930
    .line 931
    const/4 v2, 0x0

    .line 932
    :goto_17
    array-length v9, v1

    .line 933
    if-ge v2, v9, :cond_20

    .line 934
    .line 935
    aget-object v9, v1, v2

    .line 936
    .line 937
    invoke-interface {v11, v9}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 938
    .line 939
    .line 940
    move-result v9

    .line 941
    aget v12, v21, v2

    .line 942
    .line 943
    add-int/2addr v9, v12

    .line 944
    aget-object v12, v1, v2

    .line 945
    .line 946
    invoke-interface {v11, v12}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 947
    .line 948
    .line 949
    move-result v12

    .line 950
    aget v14, v45, v2

    .line 951
    .line 952
    add-int/2addr v12, v14

    .line 953
    aget-object v14, v1, v2

    .line 954
    .line 955
    invoke-interface {v11, v14}, Landroid/text/Spanned;->getSpanFlags(Ljava/lang/Object;)I

    .line 956
    .line 957
    .line 958
    move-result v14

    .line 959
    move-object/from16 v48, v1

    .line 960
    .line 961
    if-ltz v9, :cond_1f

    .line 962
    .line 963
    invoke-virtual {v8}, Landroid/text/SpannableStringBuilder;->length()I

    .line 964
    .line 965
    .line 966
    move-result v1

    .line 967
    if-ge v9, v1, :cond_1f

    .line 968
    .line 969
    if-ltz v12, :cond_1f

    .line 970
    .line 971
    invoke-virtual {v8}, Landroid/text/SpannableStringBuilder;->length()I

    .line 972
    .line 973
    .line 974
    move-result v1

    .line 975
    if-gt v12, v1, :cond_1f

    .line 976
    .line 977
    aget-object v1, v48, v2

    .line 978
    .line 979
    invoke-virtual {v8, v1, v9, v12, v14}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 980
    .line 981
    .line 982
    move/from16 v49, v2

    .line 983
    .line 984
    :goto_18
    const/16 v19, 0x1

    .line 985
    .line 986
    goto :goto_19

    .line 987
    :cond_1f
    const-string v1, "Span out of bounds: start="

    .line 988
    .line 989
    const-string v14, ",end="

    .line 990
    .line 991
    move/from16 v49, v2

    .line 992
    .line 993
    const-string v2, ",len="

    .line 994
    .line 995
    invoke-static {v1, v9, v14, v12, v2}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 996
    .line 997
    .line 998
    move-result-object v1

    .line 999
    invoke-virtual {v8}, Landroid/text/SpannableStringBuilder;->length()I

    .line 1000
    .line 1001
    .line 1002
    move-result v2

    .line 1003
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1004
    .line 1005
    .line 1006
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v1

    .line 1010
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 1011
    .line 1012
    .line 1013
    goto :goto_18

    .line 1014
    :goto_19
    add-int/lit8 v2, v49, 0x1

    .line 1015
    .line 1016
    move-object/from16 v1, v48

    .line 1017
    .line 1018
    goto :goto_17

    .line 1019
    :cond_20
    :goto_1a
    iput-object v8, v6, LL4/k;->j:Ljava/lang/CharSequence;

    .line 1020
    .line 1021
    iput-object v13, v6, LL4/k;->k:Landroid/text/Layout$Alignment;

    .line 1022
    .line 1023
    iput-object v10, v6, LL4/k;->l:Landroid/graphics/Bitmap;

    .line 1024
    .line 1025
    iput v3, v6, LL4/k;->m:F

    .line 1026
    .line 1027
    iput v4, v6, LL4/k;->n:I

    .line 1028
    .line 1029
    move/from16 v1, v43

    .line 1030
    .line 1031
    iput v1, v6, LL4/k;->o:I

    .line 1032
    .line 1033
    move/from16 v1, v42

    .line 1034
    .line 1035
    iput v1, v6, LL4/k;->p:F

    .line 1036
    .line 1037
    move/from16 v1, v41

    .line 1038
    .line 1039
    iput v1, v6, LL4/k;->q:I

    .line 1040
    .line 1041
    move/from16 v1, v39

    .line 1042
    .line 1043
    iput v1, v6, LL4/k;->r:F

    .line 1044
    .line 1045
    move/from16 v1, v38

    .line 1046
    .line 1047
    iput v1, v6, LL4/k;->s:F

    .line 1048
    .line 1049
    iget v1, v5, LL4/b;->a:I

    .line 1050
    .line 1051
    iput v1, v6, LL4/k;->t:I

    .line 1052
    .line 1053
    iget v1, v5, LL4/b;->b:I

    .line 1054
    .line 1055
    iput v1, v6, LL4/k;->u:I

    .line 1056
    .line 1057
    iput v7, v6, LL4/k;->v:I

    .line 1058
    .line 1059
    iget v1, v5, LL4/b;->d:I

    .line 1060
    .line 1061
    iput v1, v6, LL4/k;->x:I

    .line 1062
    .line 1063
    iget v1, v5, LL4/b;->e:I

    .line 1064
    .line 1065
    iput v1, v6, LL4/k;->w:I

    .line 1066
    .line 1067
    iget-object v1, v5, LL4/b;->f:Landroid/graphics/Typeface;

    .line 1068
    .line 1069
    move-object/from16 v2, v40

    .line 1070
    .line 1071
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 1072
    .line 1073
    .line 1074
    move/from16 v1, v46

    .line 1075
    .line 1076
    iput v1, v6, LL4/k;->y:F

    .line 1077
    .line 1078
    move/from16 v3, v37

    .line 1079
    .line 1080
    iput v3, v6, LL4/k;->z:F

    .line 1081
    .line 1082
    move/from16 v3, v36

    .line 1083
    .line 1084
    iput v3, v6, LL4/k;->A:F

    .line 1085
    .line 1086
    move/from16 v3, v35

    .line 1087
    .line 1088
    iput v3, v6, LL4/k;->B:F

    .line 1089
    .line 1090
    move/from16 v3, v34

    .line 1091
    .line 1092
    iput v3, v6, LL4/k;->C:F

    .line 1093
    .line 1094
    move/from16 v3, v26

    .line 1095
    .line 1096
    iput v3, v6, LL4/k;->D:F

    .line 1097
    .line 1098
    move/from16 v3, v33

    .line 1099
    .line 1100
    iput v3, v6, LL4/k;->E:F

    .line 1101
    .line 1102
    move/from16 v3, v24

    .line 1103
    .line 1104
    iput v3, v6, LL4/k;->F:F

    .line 1105
    .line 1106
    iput v0, v6, LL4/k;->G:I

    .line 1107
    .line 1108
    iput v15, v6, LL4/k;->H:I

    .line 1109
    .line 1110
    move/from16 v8, v50

    .line 1111
    .line 1112
    iput v8, v6, LL4/k;->I:I

    .line 1113
    .line 1114
    move/from16 v9, v44

    .line 1115
    .line 1116
    iput v9, v6, LL4/k;->J:I

    .line 1117
    .line 1118
    if-eqz v47, :cond_35

    .line 1119
    .line 1120
    iget-object v0, v6, LL4/k;->j:Ljava/lang/CharSequence;

    .line 1121
    .line 1122
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1123
    .line 1124
    .line 1125
    iget-object v0, v6, LL4/k;->j:Ljava/lang/CharSequence;

    .line 1126
    .line 1127
    instance-of v3, v0, Landroid/text/SpannableStringBuilder;

    .line 1128
    .line 1129
    if-eqz v3, :cond_21

    .line 1130
    .line 1131
    check-cast v0, Landroid/text/SpannableStringBuilder;

    .line 1132
    .line 1133
    goto :goto_1b

    .line 1134
    :cond_21
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 1135
    .line 1136
    iget-object v3, v6, LL4/k;->j:Ljava/lang/CharSequence;

    .line 1137
    .line 1138
    invoke-direct {v0, v3}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 1139
    .line 1140
    .line 1141
    :goto_1b
    iget v3, v6, LL4/k;->I:I

    .line 1142
    .line 1143
    iget v4, v6, LL4/k;->G:I

    .line 1144
    .line 1145
    sub-int/2addr v3, v4

    .line 1146
    iget v4, v6, LL4/k;->J:I

    .line 1147
    .line 1148
    iget v5, v6, LL4/k;->H:I

    .line 1149
    .line 1150
    sub-int/2addr v4, v5

    .line 1151
    iget v5, v6, LL4/k;->y:F

    .line 1152
    .line 1153
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 1154
    .line 1155
    .line 1156
    iget v5, v6, LL4/k;->y:F

    .line 1157
    .line 1158
    const/high16 v7, 0x3e000000    # 0.125f

    .line 1159
    .line 1160
    mul-float/2addr v5, v7

    .line 1161
    const/high16 v7, 0x3f000000    # 0.5f

    .line 1162
    .line 1163
    add-float/2addr v5, v7

    .line 1164
    float-to-int v5, v5

    .line 1165
    const/16 v16, 0x2

    .line 1166
    .line 1167
    mul-int/lit8 v7, v5, 0x2

    .line 1168
    .line 1169
    sub-int v8, v3, v7

    .line 1170
    .line 1171
    iget v9, v6, LL4/k;->B:F

    .line 1172
    .line 1173
    float-to-int v9, v9

    .line 1174
    sub-int/2addr v8, v9

    .line 1175
    iget v9, v6, LL4/k;->C:F

    .line 1176
    .line 1177
    float-to-int v9, v9

    .line 1178
    sub-int/2addr v8, v9

    .line 1179
    iget v9, v6, LL4/k;->r:F

    .line 1180
    .line 1181
    cmpl-float v10, v9, v20

    .line 1182
    .line 1183
    if-eqz v10, :cond_22

    .line 1184
    .line 1185
    int-to-float v8, v8

    .line 1186
    mul-float/2addr v8, v9

    .line 1187
    float-to-int v8, v8

    .line 1188
    :cond_22
    move/from16 v41, v8

    .line 1189
    .line 1190
    if-gtz v41, :cond_23

    .line 1191
    .line 1192
    const-string v0, "Skipped drawing subtitle cue (insufficient space)"

    .line 1193
    .line 1194
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 1195
    .line 1196
    .line 1197
    :goto_1c
    const/4 v12, 0x0

    .line 1198
    goto/16 :goto_26

    .line 1199
    .line 1200
    :cond_23
    iget v8, v6, LL4/k;->z:F

    .line 1201
    .line 1202
    cmpl-float v8, v8, v17

    .line 1203
    .line 1204
    if-lez v8, :cond_24

    .line 1205
    .line 1206
    new-instance v8, Landroid/text/style/AbsoluteSizeSpan;

    .line 1207
    .line 1208
    iget v9, v6, LL4/k;->z:F

    .line 1209
    .line 1210
    float-to-int v9, v9

    .line 1211
    invoke-direct {v8, v9}, Landroid/text/style/AbsoluteSizeSpan;-><init>(I)V

    .line 1212
    .line 1213
    .line 1214
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 1215
    .line 1216
    .line 1217
    move-result v9

    .line 1218
    const/high16 v10, 0xff0000

    .line 1219
    .line 1220
    const/4 v12, 0x0

    .line 1221
    invoke-virtual {v0, v8, v12, v9, v10}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 1222
    .line 1223
    .line 1224
    goto :goto_1d

    .line 1225
    :cond_24
    const/4 v12, 0x0

    .line 1226
    :goto_1d
    new-instance v8, Landroid/text/SpannableStringBuilder;

    .line 1227
    .line 1228
    invoke-direct {v8, v0}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 1229
    .line 1230
    .line 1231
    iget v9, v6, LL4/k;->x:I

    .line 1232
    .line 1233
    const/4 v11, 0x1

    .line 1234
    if-ne v9, v11, :cond_25

    .line 1235
    .line 1236
    invoke-virtual {v8}, Landroid/text/SpannableStringBuilder;->length()I

    .line 1237
    .line 1238
    .line 1239
    move-result v9

    .line 1240
    const-class v10, Landroid/text/style/ForegroundColorSpan;

    .line 1241
    .line 1242
    invoke-virtual {v8, v12, v9, v10}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v9

    .line 1246
    check-cast v9, [Landroid/text/style/ForegroundColorSpan;

    .line 1247
    .line 1248
    array-length v10, v9

    .line 1249
    const/4 v12, 0x0

    .line 1250
    :goto_1e
    if-ge v12, v10, :cond_25

    .line 1251
    .line 1252
    aget-object v13, v9, v12

    .line 1253
    .line 1254
    invoke-virtual {v8, v13}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    .line 1255
    .line 1256
    .line 1257
    add-int/2addr v12, v11

    .line 1258
    goto :goto_1e

    .line 1259
    :cond_25
    iget-object v9, v6, LL4/k;->k:Landroid/text/Layout$Alignment;

    .line 1260
    .line 1261
    if-nez v9, :cond_26

    .line 1262
    .line 1263
    sget-object v9, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 1264
    .line 1265
    :cond_26
    move-object/from16 v42, v9

    .line 1266
    .line 1267
    new-instance v38, Landroid/text/StaticLayout;

    .line 1268
    .line 1269
    iget v9, v6, LL4/k;->e:F

    .line 1270
    .line 1271
    const/16 v45, 0x1

    .line 1272
    .line 1273
    iget v10, v6, LL4/k;->d:F

    .line 1274
    .line 1275
    move-object/from16 v39, v0

    .line 1276
    .line 1277
    move-object/from16 v40, v2

    .line 1278
    .line 1279
    move/from16 v44, v9

    .line 1280
    .line 1281
    move/from16 v43, v10

    .line 1282
    .line 1283
    invoke-direct/range {v38 .. v45}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 1284
    .line 1285
    .line 1286
    move-object/from16 v0, v38

    .line 1287
    .line 1288
    move-object/from16 v9, v42

    .line 1289
    .line 1290
    iput-object v0, v6, LL4/k;->K:Landroid/text/StaticLayout;

    .line 1291
    .line 1292
    invoke-virtual {v0}, Landroid/text/Layout;->getHeight()I

    .line 1293
    .line 1294
    .line 1295
    move-result v0

    .line 1296
    iget-object v2, v6, LL4/k;->K:Landroid/text/StaticLayout;

    .line 1297
    .line 1298
    invoke-virtual {v2}, Landroid/text/StaticLayout;->getLineCount()I

    .line 1299
    .line 1300
    .line 1301
    move-result v2

    .line 1302
    const/4 v10, 0x0

    .line 1303
    const/4 v11, 0x0

    .line 1304
    :goto_1f
    if-ge v10, v2, :cond_27

    .line 1305
    .line 1306
    iget-object v12, v6, LL4/k;->K:Landroid/text/StaticLayout;

    .line 1307
    .line 1308
    invoke-virtual {v12, v10}, Landroid/text/Layout;->getLineWidth(I)F

    .line 1309
    .line 1310
    .line 1311
    move-result v12

    .line 1312
    float-to-double v12, v12

    .line 1313
    invoke-static {v12, v13}, Ljava/lang/Math;->ceil(D)D

    .line 1314
    .line 1315
    .line 1316
    move-result-wide v12

    .line 1317
    double-to-int v12, v12

    .line 1318
    invoke-static {v12, v11}, Ljava/lang/Math;->max(II)I

    .line 1319
    .line 1320
    .line 1321
    move-result v11

    .line 1322
    const/16 v19, 0x1

    .line 1323
    .line 1324
    add-int/lit8 v10, v10, 0x1

    .line 1325
    .line 1326
    goto :goto_1f

    .line 1327
    :cond_27
    add-int/2addr v11, v7

    .line 1328
    int-to-float v2, v11

    .line 1329
    iget v7, v6, LL4/k;->p:F

    .line 1330
    .line 1331
    cmpl-float v10, v7, v20

    .line 1332
    .line 1333
    if-eqz v10, :cond_2a

    .line 1334
    .line 1335
    int-to-float v3, v3

    .line 1336
    mul-float/2addr v3, v7

    .line 1337
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 1338
    .line 1339
    .line 1340
    move-result v3

    .line 1341
    iget v7, v6, LL4/k;->G:I

    .line 1342
    .line 1343
    add-int/2addr v3, v7

    .line 1344
    iget v10, v6, LL4/k;->q:I

    .line 1345
    .line 1346
    const/4 v12, 0x1

    .line 1347
    if-eq v10, v12, :cond_29

    .line 1348
    .line 1349
    const/4 v12, 0x2

    .line 1350
    if-eq v10, v12, :cond_28

    .line 1351
    .line 1352
    goto :goto_20

    .line 1353
    :cond_28
    sub-int/2addr v3, v11

    .line 1354
    goto :goto_20

    .line 1355
    :cond_29
    const/4 v12, 0x2

    .line 1356
    mul-int/2addr v3, v12

    .line 1357
    sub-int/2addr v3, v11

    .line 1358
    div-int/2addr v3, v12

    .line 1359
    :goto_20
    invoke-static {v3, v7}, Ljava/lang/Math;->max(II)I

    .line 1360
    .line 1361
    .line 1362
    move-result v3

    .line 1363
    add-int/2addr v11, v3

    .line 1364
    iget v7, v6, LL4/k;->I:I

    .line 1365
    .line 1366
    invoke-static {v11, v7}, Ljava/lang/Math;->min(II)I

    .line 1367
    .line 1368
    .line 1369
    move-result v7

    .line 1370
    goto :goto_21

    .line 1371
    :cond_2a
    const/4 v12, 0x2

    .line 1372
    sub-int/2addr v3, v11

    .line 1373
    div-int/2addr v3, v12

    .line 1374
    iget v7, v6, LL4/k;->G:I

    .line 1375
    .line 1376
    add-int/2addr v3, v7

    .line 1377
    add-int v7, v3, v11

    .line 1378
    .line 1379
    :goto_21
    sub-int/2addr v7, v3

    .line 1380
    if-gtz v7, :cond_2b

    .line 1381
    .line 1382
    const-string v0, "Skipped drawing subtitle cue (invalid horizontal positioning)"

    .line 1383
    .line 1384
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 1385
    .line 1386
    .line 1387
    goto/16 :goto_1c

    .line 1388
    .line 1389
    :cond_2b
    iget v10, v6, LL4/k;->m:F

    .line 1390
    .line 1391
    cmpl-float v11, v10, v20

    .line 1392
    .line 1393
    if-eqz v11, :cond_31

    .line 1394
    .line 1395
    iget v11, v6, LL4/k;->n:I

    .line 1396
    .line 1397
    if-nez v11, :cond_2e

    .line 1398
    .line 1399
    int-to-float v4, v4

    .line 1400
    mul-float/2addr v4, v10

    .line 1401
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 1402
    .line 1403
    .line 1404
    move-result v4

    .line 1405
    iget v10, v6, LL4/k;->H:I

    .line 1406
    .line 1407
    add-int/2addr v4, v10

    .line 1408
    iget v10, v6, LL4/k;->o:I

    .line 1409
    .line 1410
    const/4 v12, 0x2

    .line 1411
    if-ne v10, v12, :cond_2c

    .line 1412
    .line 1413
    sub-int/2addr v4, v0

    .line 1414
    goto :goto_22

    .line 1415
    :cond_2c
    const/4 v11, 0x1

    .line 1416
    if-ne v10, v11, :cond_2d

    .line 1417
    .line 1418
    mul-int/2addr v4, v12

    .line 1419
    sub-int/2addr v4, v0

    .line 1420
    div-int/2addr v4, v12

    .line 1421
    :cond_2d
    :goto_22
    const/4 v12, 0x0

    .line 1422
    goto :goto_23

    .line 1423
    :cond_2e
    iget-object v4, v6, LL4/k;->K:Landroid/text/StaticLayout;

    .line 1424
    .line 1425
    const/4 v12, 0x0

    .line 1426
    invoke-virtual {v4, v12}, Landroid/text/Layout;->getLineBottom(I)I

    .line 1427
    .line 1428
    .line 1429
    move-result v4

    .line 1430
    iget-object v10, v6, LL4/k;->K:Landroid/text/StaticLayout;

    .line 1431
    .line 1432
    invoke-virtual {v10, v12}, Landroid/text/StaticLayout;->getLineTop(I)I

    .line 1433
    .line 1434
    .line 1435
    move-result v10

    .line 1436
    sub-int/2addr v4, v10

    .line 1437
    iget v10, v6, LL4/k;->m:F

    .line 1438
    .line 1439
    cmpl-float v11, v10, v17

    .line 1440
    .line 1441
    if-ltz v11, :cond_2f

    .line 1442
    .line 1443
    int-to-float v4, v4

    .line 1444
    mul-float/2addr v10, v4

    .line 1445
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 1446
    .line 1447
    .line 1448
    move-result v4

    .line 1449
    iget v10, v6, LL4/k;->H:I

    .line 1450
    .line 1451
    add-int/2addr v4, v10

    .line 1452
    goto :goto_23

    .line 1453
    :cond_2f
    add-float v10, v10, v18

    .line 1454
    .line 1455
    int-to-float v4, v4

    .line 1456
    mul-float/2addr v10, v4

    .line 1457
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 1458
    .line 1459
    .line 1460
    move-result v4

    .line 1461
    iget v10, v6, LL4/k;->J:I

    .line 1462
    .line 1463
    add-int/2addr v4, v10

    .line 1464
    sub-int/2addr v4, v0

    .line 1465
    :goto_23
    add-int v10, v4, v0

    .line 1466
    .line 1467
    iget v11, v6, LL4/k;->J:I

    .line 1468
    .line 1469
    if-le v10, v11, :cond_30

    .line 1470
    .line 1471
    sub-int v4, v11, v0

    .line 1472
    .line 1473
    goto :goto_24

    .line 1474
    :cond_30
    iget v10, v6, LL4/k;->H:I

    .line 1475
    .line 1476
    if-ge v4, v10, :cond_32

    .line 1477
    .line 1478
    move v4, v10

    .line 1479
    goto :goto_24

    .line 1480
    :cond_31
    const/4 v12, 0x0

    .line 1481
    iget v10, v6, LL4/k;->J:I

    .line 1482
    .line 1483
    sub-int/2addr v10, v0

    .line 1484
    int-to-float v4, v4

    .line 1485
    iget v11, v6, LL4/k;->A:F

    .line 1486
    .line 1487
    mul-float/2addr v4, v11

    .line 1488
    float-to-int v4, v4

    .line 1489
    sub-int v4, v10, v4

    .line 1490
    .line 1491
    :cond_32
    :goto_24
    int-to-float v10, v7

    .line 1492
    cmpg-float v11, v2, v10

    .line 1493
    .line 1494
    if-gez v11, :cond_34

    .line 1495
    .line 1496
    sget-object v11, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 1497
    .line 1498
    if-ne v9, v11, :cond_33

    .line 1499
    .line 1500
    sub-float/2addr v10, v2

    .line 1501
    const/high16 v11, 0x40000000    # 2.0f

    .line 1502
    .line 1503
    div-float/2addr v10, v11

    .line 1504
    goto :goto_25

    .line 1505
    :cond_33
    sget-object v11, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 1506
    .line 1507
    if-ne v9, v11, :cond_34

    .line 1508
    .line 1509
    sub-float/2addr v10, v2

    .line 1510
    goto :goto_25

    .line 1511
    :cond_34
    move/from16 v10, v17

    .line 1512
    .line 1513
    :goto_25
    new-instance v38, Landroid/text/StaticLayout;

    .line 1514
    .line 1515
    iget v11, v6, LL4/k;->e:F

    .line 1516
    .line 1517
    const/16 v45, 0x1

    .line 1518
    .line 1519
    iget v13, v6, LL4/k;->d:F

    .line 1520
    .line 1521
    move/from16 v41, v7

    .line 1522
    .line 1523
    move-object/from16 v42, v9

    .line 1524
    .line 1525
    move/from16 v44, v11

    .line 1526
    .line 1527
    move/from16 v43, v13

    .line 1528
    .line 1529
    invoke-direct/range {v38 .. v45}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 1530
    .line 1531
    .line 1532
    move-object/from16 v7, v38

    .line 1533
    .line 1534
    iput-object v7, v6, LL4/k;->K:Landroid/text/StaticLayout;

    .line 1535
    .line 1536
    new-instance v38, Landroid/text/StaticLayout;

    .line 1537
    .line 1538
    iget v7, v6, LL4/k;->e:F

    .line 1539
    .line 1540
    iget v9, v6, LL4/k;->d:F

    .line 1541
    .line 1542
    move/from16 v44, v7

    .line 1543
    .line 1544
    move-object/from16 v39, v8

    .line 1545
    .line 1546
    move/from16 v43, v9

    .line 1547
    .line 1548
    invoke-direct/range {v38 .. v45}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 1549
    .line 1550
    .line 1551
    move-object/from16 v7, v38

    .line 1552
    .line 1553
    iput-object v7, v6, LL4/k;->L:Landroid/text/StaticLayout;

    .line 1554
    .line 1555
    iput v3, v6, LL4/k;->M:I

    .line 1556
    .line 1557
    iput v4, v6, LL4/k;->N:I

    .line 1558
    .line 1559
    iput v5, v6, LL4/k;->O:I

    .line 1560
    .line 1561
    iget-object v3, v6, LL4/k;->Q:Landroid/graphics/RectF;

    .line 1562
    .line 1563
    iget v4, v6, LL4/k;->B:F

    .line 1564
    .line 1565
    sub-float v4, v10, v4

    .line 1566
    .line 1567
    iget v5, v6, LL4/k;->D:F

    .line 1568
    .line 1569
    neg-float v5, v5

    .line 1570
    add-float/2addr v10, v2

    .line 1571
    iget v2, v6, LL4/k;->C:F

    .line 1572
    .line 1573
    add-float/2addr v10, v2

    .line 1574
    int-to-float v0, v0

    .line 1575
    iget v2, v6, LL4/k;->E:F

    .line 1576
    .line 1577
    add-float/2addr v0, v2

    .line 1578
    invoke-virtual {v3, v4, v5, v10, v0}, Landroid/graphics/RectF;->set(FFFF)V

    .line 1579
    .line 1580
    .line 1581
    :goto_26
    const/4 v11, 0x2

    .line 1582
    :goto_27
    move-object/from16 v0, p1

    .line 1583
    .line 1584
    move/from16 v2, v47

    .line 1585
    .line 1586
    goto/16 :goto_2d

    .line 1587
    .line 1588
    :cond_35
    const/4 v12, 0x0

    .line 1589
    iget-object v0, v6, LL4/k;->l:Landroid/graphics/Bitmap;

    .line 1590
    .line 1591
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1592
    .line 1593
    .line 1594
    iget-object v0, v6, LL4/k;->l:Landroid/graphics/Bitmap;

    .line 1595
    .line 1596
    iget v2, v6, LL4/k;->I:I

    .line 1597
    .line 1598
    iget v3, v6, LL4/k;->G:I

    .line 1599
    .line 1600
    sub-int/2addr v2, v3

    .line 1601
    iget v4, v6, LL4/k;->J:I

    .line 1602
    .line 1603
    iget v5, v6, LL4/k;->H:I

    .line 1604
    .line 1605
    sub-int/2addr v4, v5

    .line 1606
    int-to-float v3, v3

    .line 1607
    int-to-float v2, v2

    .line 1608
    iget v7, v6, LL4/k;->p:F

    .line 1609
    .line 1610
    mul-float/2addr v7, v2

    .line 1611
    add-float/2addr v7, v3

    .line 1612
    int-to-float v3, v5

    .line 1613
    int-to-float v4, v4

    .line 1614
    iget v5, v6, LL4/k;->m:F

    .line 1615
    .line 1616
    mul-float/2addr v5, v4

    .line 1617
    add-float/2addr v5, v3

    .line 1618
    iget v3, v6, LL4/k;->r:F

    .line 1619
    .line 1620
    mul-float/2addr v2, v3

    .line 1621
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 1622
    .line 1623
    .line 1624
    move-result v2

    .line 1625
    iget v3, v6, LL4/k;->s:F

    .line 1626
    .line 1627
    cmpl-float v8, v3, v20

    .line 1628
    .line 1629
    if-eqz v8, :cond_36

    .line 1630
    .line 1631
    mul-float/2addr v4, v3

    .line 1632
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 1633
    .line 1634
    .line 1635
    move-result v0

    .line 1636
    goto :goto_28

    .line 1637
    :cond_36
    int-to-float v3, v2

    .line 1638
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 1639
    .line 1640
    .line 1641
    move-result v4

    .line 1642
    int-to-float v4, v4

    .line 1643
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 1644
    .line 1645
    .line 1646
    move-result v0

    .line 1647
    int-to-float v0, v0

    .line 1648
    div-float/2addr v4, v0

    .line 1649
    mul-float/2addr v4, v3

    .line 1650
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 1651
    .line 1652
    .line 1653
    move-result v0

    .line 1654
    :goto_28
    iget v3, v6, LL4/k;->q:I

    .line 1655
    .line 1656
    const/4 v11, 0x2

    .line 1657
    if-ne v3, v11, :cond_37

    .line 1658
    .line 1659
    int-to-float v3, v2

    .line 1660
    :goto_29
    sub-float/2addr v7, v3

    .line 1661
    goto :goto_2a

    .line 1662
    :cond_37
    const/4 v4, 0x1

    .line 1663
    if-ne v3, v4, :cond_38

    .line 1664
    .line 1665
    div-int/lit8 v3, v2, 0x2

    .line 1666
    .line 1667
    int-to-float v3, v3

    .line 1668
    goto :goto_29

    .line 1669
    :cond_38
    :goto_2a
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 1670
    .line 1671
    .line 1672
    move-result v3

    .line 1673
    iget v4, v6, LL4/k;->o:I

    .line 1674
    .line 1675
    if-ne v4, v11, :cond_39

    .line 1676
    .line 1677
    int-to-float v4, v0

    .line 1678
    :goto_2b
    sub-float/2addr v5, v4

    .line 1679
    goto :goto_2c

    .line 1680
    :cond_39
    const/4 v7, 0x1

    .line 1681
    if-ne v4, v7, :cond_3a

    .line 1682
    .line 1683
    div-int/lit8 v4, v0, 0x2

    .line 1684
    .line 1685
    int-to-float v4, v4

    .line 1686
    goto :goto_2b

    .line 1687
    :cond_3a
    :goto_2c
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 1688
    .line 1689
    .line 1690
    move-result v4

    .line 1691
    new-instance v5, Landroid/graphics/Rect;

    .line 1692
    .line 1693
    add-int/2addr v2, v3

    .line 1694
    add-int/2addr v0, v4

    .line 1695
    invoke-direct {v5, v3, v4, v2, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 1696
    .line 1697
    .line 1698
    iput-object v5, v6, LL4/k;->P:Landroid/graphics/Rect;

    .line 1699
    .line 1700
    goto :goto_27

    .line 1701
    :goto_2d
    invoke-virtual {v6, v0, v2}, LL4/k;->a(Landroid/graphics/Canvas;Z)V

    .line 1702
    .line 1703
    .line 1704
    goto/16 :goto_9

    .line 1705
    .line 1706
    :goto_2e
    add-int/lit8 v15, v32, 0x1

    .line 1707
    .line 1708
    move v11, v1

    .line 1709
    move/from16 v13, v17

    .line 1710
    .line 1711
    move-object/from16 v4, v22

    .line 1712
    .line 1713
    move/from16 v6, v23

    .line 1714
    .line 1715
    move/from16 v7, v25

    .line 1716
    .line 1717
    move/from16 v8, v27

    .line 1718
    .line 1719
    move/from16 v9, v28

    .line 1720
    .line 1721
    move/from16 v10, v29

    .line 1722
    .line 1723
    move/from16 v5, v30

    .line 1724
    .line 1725
    move/from16 v14, v31

    .line 1726
    .line 1727
    move-object v1, v0

    .line 1728
    move-object/from16 v0, p0

    .line 1729
    .line 1730
    goto/16 :goto_0

    .line 1731
    .line 1732
    :cond_3b
    :goto_2f
    return-void
.end method
