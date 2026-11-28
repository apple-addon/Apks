.class final Lcom/google/android/material/datepicker/MaterialCalendarGridView;
.super Landroid/widget/GridView;
.source "_"


# instance fields
.field public final A:Z

.field public final B:Ljava/util/Calendar;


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
    invoke-static {p1}, Lׅ/a62;->x(Ljava/util/Calendar;)Ljava/util/Calendar;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->B:Ljava/util/Calendar;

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
    invoke-static {p1, p2}, Lcom/google/android/material/datepicker/Р;->P(Landroid/content/Context;I)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    const p1, 0x7f0d045a

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroid/view/View;->setNextFocusLeftId(I)V

    .line 29
    .line 30
    .line 31
    const p1, 0x7f0d0544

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
    const p2, 0x7f010b8a

    .line 42
    .line 43
    .line 44
    invoke-static {p1, p2}, Lcom/google/android/material/datepicker/Р;->P(Landroid/content/Context;I)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    iput-boolean p1, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->A:Z

    .line 49
    .line 50
    new-instance p1, Lׅ/eq0;

    .line 51
    .line 52
    const/4 p2, 0x1

    .line 53
    invoke-direct {p1, p2}, Lׅ/eq0;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-static {p0, p1}, Lׅ/t72;->О(Landroid/view/View;Lׅ/i1;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final B(I)Landroid/view/View;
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
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final getAdapter()Landroid/widget/Adapter;
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/datepicker/О;

    return-object v0
.end method

.method public final getAdapter()Landroid/widget/ListAdapter;
    .locals 1

    .line 2
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/datepicker/О;

    return-object v0
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/google/android/material/datepicker/О;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Landroid/widget/GridView;->onDraw(Landroid/graphics/Canvas;)V

    .line 4
    .line 5
    .line 6
    invoke-super {v0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lcom/google/android/material/datepicker/О;

    .line 11
    .line 12
    iget-object v2, v1, Lcom/google/android/material/datepicker/О;->B:Lcom/google/android/material/datepicker/DateSelector;

    .line 13
    .line 14
    iget-object v3, v1, Lcom/google/android/material/datepicker/О;->A:Lׅ/zi;

    .line 15
    .line 16
    iget-object v4, v1, Lcom/google/android/material/datepicker/О;->В:Lcom/google/android/material/datepicker/Month;

    .line 17
    .line 18
    invoke-virtual {v4}, Lcom/google/android/material/datepicker/Month;->Н()I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    iget v6, v4, Lcom/google/android/material/datepicker/Month;->x:I

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/О;->B()I

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    invoke-virtual {v1, v5}, Lcom/google/android/material/datepicker/О;->В(I)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    invoke-virtual {v1, v7}, Lcom/google/android/material/datepicker/О;->В(I)Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    invoke-interface {v2}, Lcom/google/android/material/datepicker/DateSelector;->А()Ljava/util/ArrayList;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    const/4 v12, 0x0

    .line 61
    :goto_0
    if-ge v12, v10, :cond_10

    .line 62
    .line 63
    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v13

    .line 67
    add-int/lit8 v12, v12, 0x1

    .line 68
    .line 69
    check-cast v13, Lׅ/r31;

    .line 70
    .line 71
    iget-object v14, v13, Lׅ/r31;->В:Ljava/lang/Object;

    .line 72
    .line 73
    iget-object v13, v13, Lׅ/r31;->B:Ljava/lang/Object;

    .line 74
    .line 75
    if-eqz v14, :cond_f

    .line 76
    .line 77
    if-nez v13, :cond_0

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    check-cast v14, Ljava/lang/Long;

    .line 81
    .line 82
    move/from16 v16, v12

    .line 83
    .line 84
    invoke-virtual {v14}, Ljava/lang/Long;->longValue()J

    .line 85
    .line 86
    .line 87
    move-result-wide v11

    .line 88
    check-cast v13, Ljava/lang/Long;

    .line 89
    .line 90
    move-object/from16 v17, v4

    .line 91
    .line 92
    move/from16 v18, v5

    .line 93
    .line 94
    invoke-virtual {v13}, Ljava/lang/Long;->longValue()J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    if-eqz v8, :cond_1

    .line 99
    .line 100
    if-eqz v9, :cond_1

    .line 101
    .line 102
    invoke-virtual {v14}, Ljava/lang/Long;->longValue()J

    .line 103
    .line 104
    .line 105
    move-result-wide v19

    .line 106
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 107
    .line 108
    .line 109
    move-result-wide v21

    .line 110
    cmp-long v14, v19, v21

    .line 111
    .line 112
    if-gtz v14, :cond_1

    .line 113
    .line 114
    invoke-virtual {v13}, Ljava/lang/Long;->longValue()J

    .line 115
    .line 116
    .line 117
    move-result-wide v13

    .line 118
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 119
    .line 120
    .line 121
    move-result-wide v19

    .line 122
    cmp-long v21, v13, v19

    .line 123
    .line 124
    if-gez v21, :cond_2

    .line 125
    .line 126
    :cond_1
    move-object/from16 v22, v1

    .line 127
    .line 128
    move-object/from16 v23, v2

    .line 129
    .line 130
    move v14, v6

    .line 131
    move/from16 v19, v7

    .line 132
    .line 133
    goto/16 :goto_a

    .line 134
    .line 135
    :cond_2
    invoke-static {v0}, Lׅ/g12;->х(Landroid/view/View;)Z

    .line 136
    .line 137
    .line 138
    move-result v13

    .line 139
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 140
    .line 141
    .line 142
    move-result-wide v19

    .line 143
    const/4 v14, 0x5

    .line 144
    iget-object v15, v0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->B:Ljava/util/Calendar;

    .line 145
    .line 146
    cmp-long v22, v11, v19

    .line 147
    .line 148
    if-gez v22, :cond_5

    .line 149
    .line 150
    rem-int v11, v18, v6

    .line 151
    .line 152
    if-nez v11, :cond_3

    .line 153
    .line 154
    const/4 v11, 0x0

    .line 155
    goto :goto_1

    .line 156
    :cond_3
    if-nez v13, :cond_4

    .line 157
    .line 158
    add-int/lit8 v11, v18, -0x1

    .line 159
    .line 160
    invoke-virtual {v0, v11}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->B(I)Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object v11

    .line 164
    invoke-virtual {v11}, Landroid/view/View;->getRight()I

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    goto :goto_1

    .line 169
    :cond_4
    add-int/lit8 v11, v18, -0x1

    .line 170
    .line 171
    invoke-virtual {v0, v11}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->B(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    invoke-virtual {v11}, Landroid/view/View;->getLeft()I

    .line 176
    .line 177
    .line 178
    move-result v11

    .line 179
    :goto_1
    move/from16 v12, v18

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_5
    invoke-virtual {v15, v11, v12}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v15, v14}, Ljava/util/Calendar;->get(I)I

    .line 186
    .line 187
    .line 188
    move-result v11

    .line 189
    add-int/lit8 v11, v11, -0x1

    .line 190
    .line 191
    invoke-virtual/range {v17 .. v17}, Lcom/google/android/material/datepicker/Month;->Н()I

    .line 192
    .line 193
    .line 194
    move-result v12

    .line 195
    add-int/2addr v12, v11

    .line 196
    invoke-virtual {v0, v12}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->B(I)Landroid/view/View;

    .line 197
    .line 198
    .line 199
    move-result-object v11

    .line 200
    invoke-virtual {v11}, Landroid/view/View;->getLeft()I

    .line 201
    .line 202
    .line 203
    move-result v19

    .line 204
    invoke-virtual {v11}, Landroid/view/View;->getWidth()I

    .line 205
    .line 206
    .line 207
    move-result v11

    .line 208
    div-int/lit8 v11, v11, 0x2

    .line 209
    .line 210
    add-int v11, v11, v19

    .line 211
    .line 212
    :goto_2
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 213
    .line 214
    .line 215
    move-result-wide v19

    .line 216
    cmp-long v22, v4, v19

    .line 217
    .line 218
    if-lez v22, :cond_8

    .line 219
    .line 220
    add-int/lit8 v4, v7, 0x1

    .line 221
    .line 222
    rem-int/2addr v4, v6

    .line 223
    if-nez v4, :cond_6

    .line 224
    .line 225
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    goto :goto_3

    .line 230
    :cond_6
    if-nez v13, :cond_7

    .line 231
    .line 232
    invoke-virtual {v0, v7}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->B(I)Landroid/view/View;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-virtual {v4}, Landroid/view/View;->getRight()I

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    goto :goto_3

    .line 241
    :cond_7
    invoke-virtual {v0, v7}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->B(I)Landroid/view/View;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    :goto_3
    move v5, v7

    .line 250
    goto :goto_4

    .line 251
    :cond_8
    invoke-virtual {v15, v4, v5}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v15, v14}, Ljava/util/Calendar;->get(I)I

    .line 255
    .line 256
    .line 257
    move-result v4

    .line 258
    add-int/lit8 v4, v4, -0x1

    .line 259
    .line 260
    invoke-virtual/range {v17 .. v17}, Lcom/google/android/material/datepicker/Month;->Н()I

    .line 261
    .line 262
    .line 263
    move-result v5

    .line 264
    add-int/2addr v5, v4

    .line 265
    invoke-virtual {v0, v5}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->B(I)Landroid/view/View;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    .line 270
    .line 271
    .line 272
    move-result v14

    .line 273
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 274
    .line 275
    .line 276
    move-result v4

    .line 277
    div-int/lit8 v4, v4, 0x2

    .line 278
    .line 279
    add-int/2addr v4, v14

    .line 280
    :goto_4
    invoke-virtual {v1, v12}, Lcom/google/android/material/datepicker/О;->getItemId(I)J

    .line 281
    .line 282
    .line 283
    move-result-wide v14

    .line 284
    long-to-int v15, v14

    .line 285
    move v14, v6

    .line 286
    move/from16 v19, v7

    .line 287
    .line 288
    invoke-virtual {v1, v5}, Lcom/google/android/material/datepicker/О;->getItemId(I)J

    .line 289
    .line 290
    .line 291
    move-result-wide v6

    .line 292
    long-to-int v7, v6

    .line 293
    :goto_5
    if-gt v15, v7, :cond_e

    .line 294
    .line 295
    invoke-virtual {v0}, Landroid/widget/GridView;->getNumColumns()I

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    mul-int v6, v6, v15

    .line 300
    .line 301
    invoke-virtual {v0}, Landroid/widget/GridView;->getNumColumns()I

    .line 302
    .line 303
    .line 304
    move-result v20

    .line 305
    add-int v20, v20, v6

    .line 306
    .line 307
    move-object/from16 v22, v1

    .line 308
    .line 309
    add-int/lit8 v1, v20, -0x1

    .line 310
    .line 311
    invoke-virtual {v0, v6}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->B(I)Landroid/view/View;

    .line 312
    .line 313
    .line 314
    move-result-object v20

    .line 315
    invoke-virtual/range {v20 .. v20}, Landroid/view/View;->getTop()I

    .line 316
    .line 317
    .line 318
    move-result v23

    .line 319
    iget-object v0, v3, Lׅ/zi;->В:Ljava/lang/Object;

    .line 320
    .line 321
    check-cast v0, Lׅ/e3;

    .line 322
    .line 323
    iget-object v0, v0, Lׅ/e3;->B:Ljava/lang/Object;

    .line 324
    .line 325
    check-cast v0, Landroid/graphics/Rect;

    .line 326
    .line 327
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 328
    .line 329
    add-int v0, v23, v0

    .line 330
    .line 331
    invoke-virtual/range {v20 .. v20}, Landroid/view/View;->getBottom()I

    .line 332
    .line 333
    .line 334
    move-result v20

    .line 335
    move-object/from16 v23, v2

    .line 336
    .line 337
    iget-object v2, v3, Lׅ/zi;->В:Ljava/lang/Object;

    .line 338
    .line 339
    check-cast v2, Lׅ/e3;

    .line 340
    .line 341
    iget-object v2, v2, Lׅ/e3;->B:Ljava/lang/Object;

    .line 342
    .line 343
    check-cast v2, Landroid/graphics/Rect;

    .line 344
    .line 345
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 346
    .line 347
    sub-int v2, v20, v2

    .line 348
    .line 349
    if-nez v13, :cond_b

    .line 350
    .line 351
    if-le v6, v12, :cond_9

    .line 352
    .line 353
    const/4 v6, 0x0

    .line 354
    goto :goto_6

    .line 355
    :cond_9
    move v6, v11

    .line 356
    :goto_6
    if-le v5, v1, :cond_a

    .line 357
    .line 358
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    goto :goto_9

    .line 363
    :cond_a
    move v1, v4

    .line 364
    goto :goto_9

    .line 365
    :cond_b
    if-le v5, v1, :cond_c

    .line 366
    .line 367
    const/4 v1, 0x0

    .line 368
    goto :goto_7

    .line 369
    :cond_c
    move v1, v4

    .line 370
    :goto_7
    if-le v6, v12, :cond_d

    .line 371
    .line 372
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 373
    .line 374
    .line 375
    move-result v6

    .line 376
    goto :goto_8

    .line 377
    :cond_d
    move v6, v11

    .line 378
    :goto_8
    move/from16 v30, v6

    .line 379
    .line 380
    move v6, v1

    .line 381
    move/from16 v1, v30

    .line 382
    .line 383
    :goto_9
    int-to-float v6, v6

    .line 384
    int-to-float v0, v0

    .line 385
    int-to-float v1, v1

    .line 386
    int-to-float v2, v2

    .line 387
    move/from16 v26, v0

    .line 388
    .line 389
    iget-object v0, v3, Lׅ/zi;->x:Ljava/lang/Object;

    .line 390
    .line 391
    move-object/from16 v29, v0

    .line 392
    .line 393
    check-cast v29, Landroid/graphics/Paint;

    .line 394
    .line 395
    move-object/from16 v24, p1

    .line 396
    .line 397
    move/from16 v27, v1

    .line 398
    .line 399
    move/from16 v28, v2

    .line 400
    .line 401
    move/from16 v25, v6

    .line 402
    .line 403
    invoke-virtual/range {v24 .. v29}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 404
    .line 405
    .line 406
    add-int/lit8 v15, v15, 0x1

    .line 407
    .line 408
    move-object/from16 v0, p0

    .line 409
    .line 410
    move-object/from16 v1, v22

    .line 411
    .line 412
    move-object/from16 v2, v23

    .line 413
    .line 414
    goto :goto_5

    .line 415
    :cond_e
    move-object/from16 v0, p0

    .line 416
    .line 417
    move v6, v14

    .line 418
    move/from16 v12, v16

    .line 419
    .line 420
    move-object/from16 v4, v17

    .line 421
    .line 422
    move/from16 v5, v18

    .line 423
    .line 424
    move/from16 v7, v19

    .line 425
    .line 426
    goto/16 :goto_0

    .line 427
    .line 428
    :goto_a
    move-object/from16 v0, p0

    .line 429
    .line 430
    move v6, v14

    .line 431
    move/from16 v12, v16

    .line 432
    .line 433
    move-object/from16 v4, v17

    .line 434
    .line 435
    move/from16 v5, v18

    .line 436
    .line 437
    move/from16 v7, v19

    .line 438
    .line 439
    move-object/from16 v1, v22

    .line 440
    .line 441
    move-object/from16 v2, v23

    .line 442
    .line 443
    goto/16 :goto_0

    .line 444
    .line 445
    :cond_f
    move/from16 v16, v12

    .line 446
    .line 447
    move-object/from16 v0, p0

    .line 448
    .line 449
    goto/16 :goto_0

    .line 450
    .line 451
    :cond_10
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
    check-cast p1, Lcom/google/android/material/datepicker/О;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/О;->B()I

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
    check-cast p1, Lcom/google/android/material/datepicker/О;

    .line 30
    .line 31
    iget-object p1, p1, Lcom/google/android/material/datepicker/О;->В:Lcom/google/android/material/datepicker/Month;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/Month;->Н()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setSelection(I)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    const/4 p1, 0x1

    .line 42
    invoke-super {p0, p1, p2, p3}, Landroid/widget/GridView;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    const/4 p1, 0x0

    .line 47
    invoke-super {p0, p1, p2, p3}, Landroid/widget/GridView;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 48
    .line 49
    .line 50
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
    check-cast v1, Lcom/google/android/material/datepicker/О;

    .line 26
    .line 27
    iget-object v1, v1, Lcom/google/android/material/datepicker/О;->В:Lcom/google/android/material/datepicker/Month;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/Month;->Н()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-lt p2, v1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/16 p2, 0x13

    .line 37
    .line 38
    if-ne p2, p1, :cond_2

    .line 39
    .line 40
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lcom/google/android/material/datepicker/О;

    .line 45
    .line 46
    iget-object p1, p1, Lcom/google/android/material/datepicker/О;->В:Lcom/google/android/material/datepicker/Month;

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/Month;->Н()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setSelection(I)V

    .line 53
    .line 54
    .line 55
    return v2

    .line 56
    :cond_2
    return v0

    .line 57
    :cond_3
    :goto_0
    return v2
.end method

.method public final onMeasure(II)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->A:Z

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
    move-result p2

    .line 25
    iput p2, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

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
    .locals 4

    .line 2
    instance-of v0, p1, Lcom/google/android/material/datepicker/О;

    if-eqz v0, :cond_0

    .line 3
    invoke-super {p0, p1}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-class v0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    const-class v1, Lcom/google/android/material/datepicker/О;

    .line 6
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v0, 0x1

    aput-object v1, v2, v0

    .line 7
    const-string v0, "%1$s must have its Adapter set to a %2$s"

    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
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
    check-cast v0, Lcom/google/android/material/datepicker/О;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/google/android/material/datepicker/О;->В:Lcom/google/android/material/datepicker/Month;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/Month;->Н()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ge p1, v0, :cond_0

    .line 14
    .line 15
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/google/android/material/datepicker/О;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/google/android/material/datepicker/О;->В:Lcom/google/android/material/datepicker/Month;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/Month;->Н()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-super {p0, p1}, Landroid/widget/GridView;->setSelection(I)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/GridView;->setSelection(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final В()Lcom/google/android/material/datepicker/О;
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/datepicker/О;

    .line 6
    .line 7
    return-object v0
.end method
