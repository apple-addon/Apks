.class final Lcom/google/android/material/datepicker/MaterialCalendarGridView;
.super Landroid/widget/GridView;
.source "MusicApp"


# instance fields
.field public final a:Ljava/util/Calendar;

.field public final b:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/GridView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-static {p1}, Lcom/google/android/material/datepicker/E;->e(Ljava/util/Calendar;)Ljava/util/Calendar;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a:Ljava/util/Calendar;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const p2, 0x101020d

    .line 17
    .line 18
    .line 19
    invoke-static {p1, p2}, Lcom/google/android/material/datepicker/r;->f1(Landroid/content/Context;I)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    const p1, 0x7f0a01bb

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroid/view/View;->setNextFocusLeftId(I)V

    .line 29
    .line 30
    .line 31
    const p1, 0x7f0a02a1

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroid/view/View;->setNextFocusRightId(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const p2, 0x7f040437

    .line 42
    .line 43
    .line 44
    invoke-static {p1, p2}, Lcom/google/android/material/datepicker/r;->f1(Landroid/content/Context;I)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    iput-boolean p1, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b:Z

    .line 49
    .line 50
    new-instance p1, Lcom/google/android/material/datepicker/q;

    .line 51
    .line 52
    invoke-direct {p1}, Lx2/a;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, p1}, Lx2/E;->k(Landroid/view/View;Lx2/a;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/android/material/datepicker/w;
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/android/material/datepicker/w;

    .line 6
    .line 7
    return-object p0
.end method

.method public final b(I)Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sub-int/2addr p1, v0

    .line 6
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final getAdapter()Landroid/widget/Adapter;
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object p0

    check-cast p0, Lcom/google/android/material/datepicker/w;

    return-object p0
.end method

.method public final getAdapter()Landroid/widget/ListAdapter;
    .locals 0

    .line 2
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object p0

    check-cast p0, Lcom/google/android/material/datepicker/w;

    return-object p0
.end method

.method public final onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Lcom/google/android/material/datepicker/w;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 4
    .line 5
    .line 6
    invoke-super {v0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lcom/google/android/material/datepicker/w;

    .line 11
    .line 12
    iget-object v2, v1, Lcom/google/android/material/datepicker/w;->b:Lcom/google/android/material/datepicker/d;

    .line 13
    .line 14
    iget-object v3, v1, Lcom/google/android/material/datepicker/w;->d:Lcom/google/android/material/datepicker/c;

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/w;->b()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/w;->d()I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    invoke-virtual {v1, v4}, Lcom/google/android/material/datepicker/w;->c(I)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    invoke-virtual {v1, v5}, Lcom/google/android/material/datepicker/w;->c(I)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    invoke-interface {v2}, Lcom/google/android/material/datepicker/d;->P()Ljava/util/Collection;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-eqz v8, :cond_f

    .line 61
    .line 62
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    check-cast v8, Lw2/b;

    .line 67
    .line 68
    iget-object v9, v8, Lw2/b;->a:Ljava/lang/Object;

    .line 69
    .line 70
    if-eqz v9, :cond_e

    .line 71
    .line 72
    iget-object v8, v8, Lw2/b;->b:Ljava/lang/Object;

    .line 73
    .line 74
    if-nez v8, :cond_0

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    check-cast v9, Ljava/lang/Long;

    .line 78
    .line 79
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 80
    .line 81
    .line 82
    move-result-wide v10

    .line 83
    check-cast v8, Ljava/lang/Long;

    .line 84
    .line 85
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 86
    .line 87
    .line 88
    move-result-wide v12

    .line 89
    if-eqz v6, :cond_1

    .line 90
    .line 91
    if-eqz v7, :cond_1

    .line 92
    .line 93
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 94
    .line 95
    .line 96
    move-result-wide v14

    .line 97
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 98
    .line 99
    .line 100
    move-result-wide v16

    .line 101
    cmp-long v9, v14, v16

    .line 102
    .line 103
    if-gtz v9, :cond_1

    .line 104
    .line 105
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 106
    .line 107
    .line 108
    move-result-wide v8

    .line 109
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 110
    .line 111
    .line 112
    move-result-wide v14

    .line 113
    cmp-long v8, v8, v14

    .line 114
    .line 115
    if-gez v8, :cond_2

    .line 116
    .line 117
    :cond_1
    move-object/from16 v18, v1

    .line 118
    .line 119
    move-object/from16 v19, v2

    .line 120
    .line 121
    goto/16 :goto_a

    .line 122
    .line 123
    :cond_2
    invoke-static {v0}, Lrf/A;->d(Landroid/view/View;)Z

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 128
    .line 129
    .line 130
    move-result-wide v14

    .line 131
    cmp-long v9, v10, v14

    .line 132
    .line 133
    iget-object v15, v0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a:Ljava/util/Calendar;

    .line 134
    .line 135
    iget-object v14, v1, Lcom/google/android/material/datepicker/w;->a:Lcom/google/android/material/datepicker/v;

    .line 136
    .line 137
    if-gez v9, :cond_5

    .line 138
    .line 139
    iget v9, v14, Lcom/google/android/material/datepicker/v;->d:I

    .line 140
    .line 141
    rem-int v9, v4, v9

    .line 142
    .line 143
    if-nez v9, :cond_3

    .line 144
    .line 145
    const/4 v9, 0x0

    .line 146
    goto :goto_1

    .line 147
    :cond_3
    if-nez v8, :cond_4

    .line 148
    .line 149
    add-int/lit8 v9, v4, -0x1

    .line 150
    .line 151
    invoke-virtual {v0, v9}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v9

    .line 155
    invoke-virtual {v9}, Landroid/view/View;->getRight()I

    .line 156
    .line 157
    .line 158
    move-result v9

    .line 159
    goto :goto_1

    .line 160
    :cond_4
    add-int/lit8 v9, v4, -0x1

    .line 161
    .line 162
    invoke-virtual {v0, v9}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b(I)Landroid/view/View;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 167
    .line 168
    .line 169
    move-result v9

    .line 170
    :goto_1
    move v10, v9

    .line 171
    move v9, v4

    .line 172
    goto :goto_2

    .line 173
    :cond_5
    invoke-virtual {v15, v10, v11}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 174
    .line 175
    .line 176
    const/4 v9, 0x5

    .line 177
    invoke-virtual {v15, v9}, Ljava/util/Calendar;->get(I)I

    .line 178
    .line 179
    .line 180
    move-result v10

    .line 181
    add-int/lit8 v10, v10, -0x1

    .line 182
    .line 183
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/w;->b()I

    .line 184
    .line 185
    .line 186
    move-result v9

    .line 187
    add-int/2addr v9, v10

    .line 188
    invoke-virtual {v0, v9}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    invoke-virtual {v10}, Landroid/view/View;->getLeft()I

    .line 193
    .line 194
    .line 195
    move-result v11

    .line 196
    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    .line 197
    .line 198
    .line 199
    move-result v10

    .line 200
    div-int/lit8 v10, v10, 0x2

    .line 201
    .line 202
    add-int/2addr v10, v11

    .line 203
    :goto_2
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 204
    .line 205
    .line 206
    move-result-wide v18

    .line 207
    cmp-long v11, v12, v18

    .line 208
    .line 209
    if-lez v11, :cond_8

    .line 210
    .line 211
    add-int/lit8 v11, v5, 0x1

    .line 212
    .line 213
    iget v12, v14, Lcom/google/android/material/datepicker/v;->d:I

    .line 214
    .line 215
    rem-int/2addr v11, v12

    .line 216
    if-nez v11, :cond_6

    .line 217
    .line 218
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 219
    .line 220
    .line 221
    move-result v11

    .line 222
    goto :goto_3

    .line 223
    :cond_6
    if-nez v8, :cond_7

    .line 224
    .line 225
    invoke-virtual {v0, v5}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b(I)Landroid/view/View;

    .line 226
    .line 227
    .line 228
    move-result-object v11

    .line 229
    invoke-virtual {v11}, Landroid/view/View;->getRight()I

    .line 230
    .line 231
    .line 232
    move-result v11

    .line 233
    goto :goto_3

    .line 234
    :cond_7
    invoke-virtual {v0, v5}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b(I)Landroid/view/View;

    .line 235
    .line 236
    .line 237
    move-result-object v11

    .line 238
    invoke-virtual {v11}, Landroid/view/View;->getLeft()I

    .line 239
    .line 240
    .line 241
    move-result v11

    .line 242
    :goto_3
    move v12, v5

    .line 243
    goto :goto_4

    .line 244
    :cond_8
    invoke-virtual {v15, v12, v13}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 245
    .line 246
    .line 247
    const/4 v11, 0x5

    .line 248
    invoke-virtual {v15, v11}, Ljava/util/Calendar;->get(I)I

    .line 249
    .line 250
    .line 251
    move-result v11

    .line 252
    add-int/lit8 v11, v11, -0x1

    .line 253
    .line 254
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/w;->b()I

    .line 255
    .line 256
    .line 257
    move-result v12

    .line 258
    add-int/2addr v12, v11

    .line 259
    invoke-virtual {v0, v12}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b(I)Landroid/view/View;

    .line 260
    .line 261
    .line 262
    move-result-object v11

    .line 263
    invoke-virtual {v11}, Landroid/view/View;->getLeft()I

    .line 264
    .line 265
    .line 266
    move-result v13

    .line 267
    invoke-virtual {v11}, Landroid/view/View;->getWidth()I

    .line 268
    .line 269
    .line 270
    move-result v11

    .line 271
    div-int/lit8 v11, v11, 0x2

    .line 272
    .line 273
    add-int/2addr v11, v13

    .line 274
    :goto_4
    invoke-virtual {v1, v9}, Lcom/google/android/material/datepicker/w;->getItemId(I)J

    .line 275
    .line 276
    .line 277
    move-result-wide v13

    .line 278
    long-to-int v13, v13

    .line 279
    invoke-virtual {v1, v12}, Lcom/google/android/material/datepicker/w;->getItemId(I)J

    .line 280
    .line 281
    .line 282
    move-result-wide v14

    .line 283
    long-to-int v14, v14

    .line 284
    :goto_5
    if-gt v13, v14, :cond_e

    .line 285
    .line 286
    invoke-virtual {v0}, Landroid/widget/GridView;->getNumColumns()I

    .line 287
    .line 288
    .line 289
    move-result v15

    .line 290
    mul-int/2addr v15, v13

    .line 291
    invoke-virtual {v0}, Landroid/widget/GridView;->getNumColumns()I

    .line 292
    .line 293
    .line 294
    move-result v17

    .line 295
    add-int v17, v17, v15

    .line 296
    .line 297
    move-object/from16 v18, v1

    .line 298
    .line 299
    add-int/lit8 v1, v17, -0x1

    .line 300
    .line 301
    invoke-virtual {v0, v15}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b(I)Landroid/view/View;

    .line 302
    .line 303
    .line 304
    move-result-object v17

    .line 305
    invoke-virtual/range {v17 .. v17}, Landroid/view/View;->getTop()I

    .line 306
    .line 307
    .line 308
    move-result v19

    .line 309
    iget-object v0, v3, Lcom/google/android/material/datepicker/c;->a:Lcom/google/android/material/datepicker/b;

    .line 310
    .line 311
    iget-object v0, v0, Lcom/google/android/material/datepicker/b;->a:Landroid/graphics/Rect;

    .line 312
    .line 313
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 314
    .line 315
    add-int v0, v19, v0

    .line 316
    .line 317
    invoke-virtual/range {v17 .. v17}, Landroid/view/View;->getBottom()I

    .line 318
    .line 319
    .line 320
    move-result v17

    .line 321
    move-object/from16 v19, v2

    .line 322
    .line 323
    iget-object v2, v3, Lcom/google/android/material/datepicker/c;->a:Lcom/google/android/material/datepicker/b;

    .line 324
    .line 325
    iget-object v2, v2, Lcom/google/android/material/datepicker/b;->a:Landroid/graphics/Rect;

    .line 326
    .line 327
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 328
    .line 329
    sub-int v2, v17, v2

    .line 330
    .line 331
    if-nez v8, :cond_b

    .line 332
    .line 333
    if-le v15, v9, :cond_9

    .line 334
    .line 335
    const/4 v15, 0x0

    .line 336
    goto :goto_6

    .line 337
    :cond_9
    move v15, v10

    .line 338
    :goto_6
    if-le v12, v1, :cond_a

    .line 339
    .line 340
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    goto :goto_9

    .line 345
    :cond_a
    move v1, v11

    .line 346
    goto :goto_9

    .line 347
    :cond_b
    if-le v12, v1, :cond_c

    .line 348
    .line 349
    const/4 v1, 0x0

    .line 350
    goto :goto_7

    .line 351
    :cond_c
    move v1, v11

    .line 352
    :goto_7
    if-le v15, v9, :cond_d

    .line 353
    .line 354
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 355
    .line 356
    .line 357
    move-result v15

    .line 358
    goto :goto_8

    .line 359
    :cond_d
    move v15, v10

    .line 360
    :goto_8
    move/from16 v26, v15

    .line 361
    .line 362
    move v15, v1

    .line 363
    move/from16 v1, v26

    .line 364
    .line 365
    :goto_9
    int-to-float v15, v15

    .line 366
    int-to-float v0, v0

    .line 367
    int-to-float v1, v1

    .line 368
    int-to-float v2, v2

    .line 369
    move/from16 v22, v0

    .line 370
    .line 371
    iget-object v0, v3, Lcom/google/android/material/datepicker/c;->h:Landroid/graphics/Paint;

    .line 372
    .line 373
    move-object/from16 v20, p1

    .line 374
    .line 375
    move-object/from16 v25, v0

    .line 376
    .line 377
    move/from16 v23, v1

    .line 378
    .line 379
    move/from16 v24, v2

    .line 380
    .line 381
    move/from16 v21, v15

    .line 382
    .line 383
    invoke-virtual/range {v20 .. v25}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 384
    .line 385
    .line 386
    add-int/lit8 v13, v13, 0x1

    .line 387
    .line 388
    move-object/from16 v0, p0

    .line 389
    .line 390
    move-object/from16 v1, v18

    .line 391
    .line 392
    move-object/from16 v2, v19

    .line 393
    .line 394
    goto :goto_5

    .line 395
    :cond_e
    move-object/from16 v0, p0

    .line 396
    .line 397
    goto/16 :goto_0

    .line 398
    .line 399
    :goto_a
    move-object/from16 v0, p0

    .line 400
    .line 401
    move-object/from16 v1, v18

    .line 402
    .line 403
    move-object/from16 v2, v19

    .line 404
    .line 405
    goto/16 :goto_0

    .line 406
    .line 407
    :cond_f
    return-void
.end method

.method public final onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    const/16 p1, 0x21

    .line 4
    .line 5
    if-ne p2, p1, :cond_0

    .line 6
    .line 7
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/google/android/material/datepicker/w;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/w;->d()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setSelection(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/16 p1, 0x82

    .line 22
    .line 23
    if-ne p2, p1, :cond_1

    .line 24
    .line 25
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/google/android/material/datepicker/w;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/w;->b()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setSelection(I)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    const/4 p1, 0x1

    .line 40
    invoke-super {p0, p1, p2, p3}, Landroid/widget/GridView;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    const/4 p1, 0x0

    .line 45
    invoke-super {p0, p1, p2, p3}, Landroid/widget/GridView;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/GridView;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    const/4 v1, -0x1

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eq p2, v1, :cond_3

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/google/android/material/datepicker/w;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/w;->b()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-lt p2, v1, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/16 p2, 0x13

    .line 35
    .line 36
    if-ne p2, p1, :cond_2

    .line 37
    .line 38
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/google/android/material/datepicker/w;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/w;->b()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setSelection(I)V

    .line 49
    .line 50
    .line 51
    return v2

    .line 52
    :cond_2
    return v0

    .line 53
    :cond_3
    :goto_0
    return v2
.end method

.method public final onMeasure(II)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const p2, 0xffffff

    .line 6
    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    invoke-super {p0, p1, p2}, Landroid/widget/GridView;->onMeasure(II)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    iput p0, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/widget/GridView;->onMeasure(II)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final bridge synthetic setAdapter(Landroid/widget/Adapter;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/widget/ListAdapter;

    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method public final setAdapter(Landroid/widget/ListAdapter;)V
    .locals 1

    .line 2
    instance-of v0, p1, Lcom/google/android/material/datepicker/w;

    if-eqz v0, :cond_0

    .line 3
    invoke-super {p0, p1}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-class p1, Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p1

    const-class v0, Lcom/google/android/material/datepicker/w;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    filled-new-array {p1, v0}, [Ljava/lang/Object;

    move-result-object p1

    .line 7
    const-string v0, "%1$s must have its Adapter set to a %2$s"

    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public final setSelection(I)V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/datepicker/w;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/w;->b()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ge p1, v0, :cond_0

    .line 12
    .line 13
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/google/android/material/datepicker/w;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/w;->b()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-super {p0, p1}, Landroid/widget/GridView;->setSelection(I)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/GridView;->setSelection(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
