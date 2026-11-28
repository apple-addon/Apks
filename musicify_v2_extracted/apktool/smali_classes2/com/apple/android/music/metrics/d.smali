.class public final Lcom/apple/android/music/metrics/d;
.super LN8/d;
.source "MusicApp"


# virtual methods
.method public final c()Ljava/util/ArrayList;
    .locals 10

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LN8/d;->c:Ljava/util/ArrayList;

    .line 7
    .line 8
    iget-object v2, p0, LN8/d;->a:LF/a;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_17

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, LN8/c;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v1, p0, LN8/d;->b:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_17

    .line 51
    .line 52
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 57
    .line 58
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    instance-of v5, v4, Lcom/apple/android/music/common/SnappyGridLayoutManager;

    .line 63
    .line 64
    const/4 v6, -0x1

    .line 65
    if-eqz v5, :cond_4

    .line 66
    .line 67
    check-cast v4, Lcom/apple/android/music/common/SnappyGridLayoutManager;

    .line 68
    .line 69
    iget v5, v4, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 70
    .line 71
    if-nez v5, :cond_3

    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    goto :goto_1

    .line 75
    :cond_3
    add-int/lit8 v7, v5, 0x1

    .line 76
    .line 77
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    add-int/lit8 v4, v4, -0x1

    .line 82
    .line 83
    invoke-static {v7, v4}, Ljava/lang/Math;->min(II)I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    goto :goto_1

    .line 88
    :cond_4
    instance-of v5, v4, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 89
    .line 90
    if-eqz v5, :cond_5

    .line 91
    .line 92
    check-cast v4, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 93
    .line 94
    invoke-virtual {v4}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    invoke-virtual {v4}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    goto :goto_1

    .line 103
    :cond_5
    move v4, v6

    .line 104
    move v5, v4

    .line 105
    :goto_1
    if-eq v5, v6, :cond_2

    .line 106
    .line 107
    if-eq v4, v6, :cond_2

    .line 108
    .line 109
    :goto_2
    if-gt v5, v4, :cond_2

    .line 110
    .line 111
    invoke-virtual {v3, v5}, Landroidx/recyclerview/widget/RecyclerView;->J(I)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    instance-of v7, v6, LZ6/d$b;

    .line 116
    .line 117
    if-eqz v7, :cond_7

    .line 118
    .line 119
    move-object v7, v6

    .line 120
    check-cast v7, LZ6/d$b;

    .line 121
    .line 122
    iget-object v7, v7, LZ6/d$b;->v:Ljava/util/ArrayList;

    .line 123
    .line 124
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    :cond_6
    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    if-eqz v8, :cond_7

    .line 133
    .line 134
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    check-cast v8, Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {v2, v8}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    check-cast v8, LN8/c;

    .line 145
    .line 146
    if-eqz v8, :cond_6

    .line 147
    .line 148
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_7
    instance-of v7, v6, Lcom/airbnb/epoxy/J;

    .line 153
    .line 154
    if-eqz v7, :cond_16

    .line 155
    .line 156
    check-cast v6, Lcom/airbnb/epoxy/J;

    .line 157
    .line 158
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 159
    .line 160
    .line 161
    iget-object v7, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 162
    .line 163
    instance-of v7, v7, LFa/l;

    .line 164
    .line 165
    const/4 v8, 0x0

    .line 166
    if-eqz v7, :cond_8

    .line 167
    .line 168
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 169
    .line 170
    .line 171
    iget-object v7, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 172
    .line 173
    check-cast v7, LFa/l;

    .line 174
    .line 175
    iget-object v7, v7, LFa/k;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_8
    move-object v7, v8

    .line 179
    :goto_4
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 180
    .line 181
    .line 182
    iget-object v9, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 183
    .line 184
    instance-of v9, v9, LFa/g;

    .line 185
    .line 186
    if-eqz v9, :cond_9

    .line 187
    .line 188
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 189
    .line 190
    .line 191
    iget-object v7, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 192
    .line 193
    check-cast v7, LFa/g;

    .line 194
    .line 195
    iget-object v7, v7, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 196
    .line 197
    :cond_9
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 198
    .line 199
    .line 200
    iget-object v9, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 201
    .line 202
    instance-of v9, v9, LFa/n;

    .line 203
    .line 204
    if-eqz v9, :cond_a

    .line 205
    .line 206
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 207
    .line 208
    .line 209
    iget-object v7, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 210
    .line 211
    check-cast v7, LFa/n;

    .line 212
    .line 213
    iget-object v7, v7, LFa/m;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 214
    .line 215
    :cond_a
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 216
    .line 217
    .line 218
    iget-object v9, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 219
    .line 220
    instance-of v9, v9, LFa/e;

    .line 221
    .line 222
    if-eqz v9, :cond_b

    .line 223
    .line 224
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 225
    .line 226
    .line 227
    iget-object v7, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 228
    .line 229
    check-cast v7, LFa/e;

    .line 230
    .line 231
    iget-object v7, v7, LFa/d;->k:Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 232
    .line 233
    :cond_b
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 234
    .line 235
    .line 236
    iget-object v9, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 237
    .line 238
    instance-of v9, v9, Lcom/apple/android/music/Y0;

    .line 239
    .line 240
    if-eqz v9, :cond_10

    .line 241
    .line 242
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 243
    .line 244
    .line 245
    iget-object v6, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 246
    .line 247
    check-cast v6, Lcom/apple/android/music/Y0;

    .line 248
    .line 249
    if-nez v6, :cond_c

    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_c
    iget-object v6, v6, Lcom/apple/android/music/Y0;->y:Ljava/util/ArrayList;

    .line 253
    .line 254
    if-nez v6, :cond_d

    .line 255
    .line 256
    goto :goto_6

    .line 257
    :cond_d
    new-instance v8, Ljava/util/ArrayList;

    .line 258
    .line 259
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 263
    .line 264
    .line 265
    move-result-object v6

    .line 266
    :cond_e
    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 267
    .line 268
    .line 269
    move-result v7

    .line 270
    if-eqz v7, :cond_f

    .line 271
    .line 272
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    check-cast v7, Ljava/lang/String;

    .line 277
    .line 278
    invoke-virtual {p0, v7}, LN8/d;->e(Ljava/lang/String;)LN8/c;

    .line 279
    .line 280
    .line 281
    move-result-object v7

    .line 282
    if-eqz v7, :cond_e

    .line 283
    .line 284
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    goto :goto_5

    .line 288
    :cond_f
    :goto_6
    if-eqz v8, :cond_16

    .line 289
    .line 290
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 291
    .line 292
    .line 293
    goto :goto_8

    .line 294
    :cond_10
    if-eqz v7, :cond_12

    .line 295
    .line 296
    instance-of v6, v7, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 297
    .line 298
    if-eqz v6, :cond_11

    .line 299
    .line 300
    check-cast v7, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 301
    .line 302
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->getDisplayTerm()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v8

    .line 306
    goto :goto_7

    .line 307
    :cond_11
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v8

    .line 311
    goto :goto_7

    .line 312
    :cond_12
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 313
    .line 314
    .line 315
    iget-object v7, v6, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 316
    .line 317
    instance-of v7, v7, Lcom/airbnb/epoxy/l$a;

    .line 318
    .line 319
    if-eqz v7, :cond_13

    .line 320
    .line 321
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 322
    .line 323
    .line 324
    iget-object v6, v6, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 325
    .line 326
    check-cast v6, Lcom/airbnb/epoxy/l$a;

    .line 327
    .line 328
    iget-object v6, v6, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 329
    .line 330
    if-eqz v6, :cond_14

    .line 331
    .line 332
    const v7, 0x7f0a076a

    .line 333
    .line 334
    .line 335
    iget-object v6, v6, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 336
    .line 337
    invoke-virtual {v6, v7}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v6

    .line 341
    if-eqz v6, :cond_14

    .line 342
    .line 343
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v8

    .line 347
    goto :goto_7

    .line 348
    :cond_13
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 349
    .line 350
    .line 351
    iget-object v7, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 352
    .line 353
    instance-of v7, v7, Lc8/a;

    .line 354
    .line 355
    if-eqz v7, :cond_14

    .line 356
    .line 357
    invoke-virtual {v6}, Lcom/airbnb/epoxy/J;->s()V

    .line 358
    .line 359
    .line 360
    iget-object v6, v6, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 361
    .line 362
    check-cast v6, Lc8/a;

    .line 363
    .line 364
    iget-object v8, v6, Lc8/a;->H:Ljava/lang/String;

    .line 365
    .line 366
    :cond_14
    :goto_7
    if-eqz v8, :cond_16

    .line 367
    .line 368
    invoke-virtual {v2, v8}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v6

    .line 372
    check-cast v6, LN8/c;

    .line 373
    .line 374
    if-eqz v6, :cond_16

    .line 375
    .line 376
    iget-boolean v7, v6, LN8/c;->u:Z

    .line 377
    .line 378
    if-eqz v7, :cond_15

    .line 379
    .line 380
    const-string v7, "libraryItem"

    .line 381
    .line 382
    iput-object v7, v6, LN8/c;->a:Ljava/lang/String;

    .line 383
    .line 384
    :cond_15
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    :cond_16
    :goto_8
    add-int/lit8 v5, v5, 0x1

    .line 388
    .line 389
    goto/16 :goto_2

    .line 390
    .line 391
    :cond_17
    return-object v0
.end method
