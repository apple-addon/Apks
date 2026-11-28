.class public final Landroidx/fragment/app/i;
.super Landroidx/fragment/app/d0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/i$a;,
        Landroidx/fragment/app/i$b;,
        Landroidx/fragment/app/i$c;
    }
.end annotation


# direct methods
.method public static i(Landroid/view/View;Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    .line 8
    sget v1, Lx2/G;->a:I

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->isTransitionGroup()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    if-ge v1, p0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    invoke-static {v2, p1}, Landroidx/fragment/app/i;->i(Landroid/view/View;Ljava/util/ArrayList;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_3

    .line 54
    .line 55
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_3
    return-void
.end method

.method public static j(LF/a;Landroid/view/View;)V
    .locals 4

    .line 1
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-static {p1}, Lx2/E$d;->e(Landroid/view/View;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    check-cast p1, Landroid/view/ViewGroup;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    :goto_0
    if-ge v1, v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    invoke-static {p0, v2}, Landroidx/fragment/app/i;->j(LF/a;Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    return-void
.end method


# virtual methods
.method public final b(Ljava/util/ArrayList;Z)V
    .locals 36

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    const-string v7, "operation.fragment.mView"

    .line 14
    .line 15
    if-eqz v4, :cond_1

    .line 16
    .line 17
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    move-object v8, v4

    .line 22
    check-cast v8, Landroidx/fragment/app/d0$b;

    .line 23
    .line 24
    sget-object v9, Landroidx/fragment/app/d0$b$b;->Companion:Landroidx/fragment/app/d0$b$b$a;

    .line 25
    .line 26
    iget-object v10, v8, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 27
    .line 28
    iget-object v10, v10, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 29
    .line 30
    invoke-static {v10, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-static {v10}, Landroidx/fragment/app/d0$b$b$a;->a(Landroid/view/View;)Landroidx/fragment/app/d0$b$b;

    .line 37
    .line 38
    .line 39
    move-result-object v9

    .line 40
    sget-object v10, Landroidx/fragment/app/d0$b$b;->VISIBLE:Landroidx/fragment/app/d0$b$b;

    .line 41
    .line 42
    if-ne v9, v10, :cond_0

    .line 43
    .line 44
    iget-object v8, v8, Landroidx/fragment/app/d0$b;->a:Landroidx/fragment/app/d0$b$b;

    .line 45
    .line 46
    if-eq v8, v10, :cond_0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v4, 0x0

    .line 50
    :goto_0
    move-object v8, v4

    .line 51
    check-cast v8, Landroidx/fragment/app/d0$b;

    .line 52
    .line 53
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->size()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    move-object/from16 v4, p1

    .line 58
    .line 59
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    :cond_2
    invoke-interface {v3}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 64
    .line 65
    .line 66
    move-result v9

    .line 67
    if-eqz v9, :cond_3

    .line 68
    .line 69
    invoke-interface {v3}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    move-object v10, v9

    .line 74
    check-cast v10, Landroidx/fragment/app/d0$b;

    .line 75
    .line 76
    sget-object v11, Landroidx/fragment/app/d0$b$b;->Companion:Landroidx/fragment/app/d0$b$b$a;

    .line 77
    .line 78
    iget-object v12, v10, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 79
    .line 80
    iget-object v12, v12, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 81
    .line 82
    invoke-static {v12, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    invoke-static {v12}, Landroidx/fragment/app/d0$b$b$a;->a(Landroid/view/View;)Landroidx/fragment/app/d0$b$b;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    sget-object v12, Landroidx/fragment/app/d0$b$b;->VISIBLE:Landroidx/fragment/app/d0$b$b;

    .line 93
    .line 94
    if-eq v11, v12, :cond_2

    .line 95
    .line 96
    iget-object v10, v10, Landroidx/fragment/app/d0$b;->a:Landroidx/fragment/app/d0$b$b;

    .line 97
    .line 98
    if-ne v10, v12, :cond_2

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_3
    const/4 v9, 0x0

    .line 102
    :goto_1
    check-cast v9, Landroidx/fragment/app/d0$b;

    .line 103
    .line 104
    const/4 v10, 0x2

    .line 105
    invoke-static {v10}, Landroidx/fragment/app/G;->M(I)Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-eqz v3, :cond_4

    .line 110
    .line 111
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    :cond_4
    new-instance v3, Ljava/util/ArrayList;

    .line 118
    .line 119
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 120
    .line 121
    .line 122
    new-instance v11, Ljava/util/ArrayList;

    .line 123
    .line 124
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 125
    .line 126
    .line 127
    invoke-static {v4}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 128
    .line 129
    .line 130
    move-result-object v12

    .line 131
    invoke-static {v4}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v13

    .line 135
    check-cast v13, Landroidx/fragment/app/d0$b;

    .line 136
    .line 137
    iget-object v13, v13, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 138
    .line 139
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object v14

    .line 143
    :goto_2
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v15

    .line 147
    if-eqz v15, :cond_5

    .line 148
    .line 149
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v15

    .line 153
    check-cast v15, Landroidx/fragment/app/d0$b;

    .line 154
    .line 155
    iget-object v15, v15, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 156
    .line 157
    iget-object v15, v15, Landroidx/fragment/app/o;->mAnimationInfo:Landroidx/fragment/app/o$k;

    .line 158
    .line 159
    const/16 v16, 0x1

    .line 160
    .line 161
    iget-object v6, v13, Landroidx/fragment/app/o;->mAnimationInfo:Landroidx/fragment/app/o$k;

    .line 162
    .line 163
    move/from16 v17, v10

    .line 164
    .line 165
    iget v10, v6, Landroidx/fragment/app/o$k;->b:I

    .line 166
    .line 167
    iput v10, v15, Landroidx/fragment/app/o$k;->b:I

    .line 168
    .line 169
    iget v10, v6, Landroidx/fragment/app/o$k;->c:I

    .line 170
    .line 171
    iput v10, v15, Landroidx/fragment/app/o$k;->c:I

    .line 172
    .line 173
    iget v10, v6, Landroidx/fragment/app/o$k;->d:I

    .line 174
    .line 175
    iput v10, v15, Landroidx/fragment/app/o$k;->d:I

    .line 176
    .line 177
    iget v6, v6, Landroidx/fragment/app/o$k;->e:I

    .line 178
    .line 179
    iput v6, v15, Landroidx/fragment/app/o$k;->e:I

    .line 180
    .line 181
    move/from16 v10, v17

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_5
    move/from16 v17, v10

    .line 185
    .line 186
    const/16 v16, 0x1

    .line 187
    .line 188
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 193
    .line 194
    .line 195
    move-result v6

    .line 196
    if-eqz v6, :cond_8

    .line 197
    .line 198
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v6

    .line 202
    check-cast v6, Landroidx/fragment/app/d0$b;

    .line 203
    .line 204
    new-instance v13, Lr2/d;

    .line 205
    .line 206
    invoke-direct {v13}, Lr2/d;-><init>()V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v6}, Landroidx/fragment/app/d0$b;->d()V

    .line 210
    .line 211
    .line 212
    iget-object v14, v6, Landroidx/fragment/app/d0$b;->e:Ljava/util/LinkedHashSet;

    .line 213
    .line 214
    invoke-interface {v14, v13}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    new-instance v15, Landroidx/fragment/app/i$a;

    .line 218
    .line 219
    invoke-direct {v15, v6, v13, v0}, Landroidx/fragment/app/i$a;-><init>(Landroidx/fragment/app/d0$b;Lr2/d;Z)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v3, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    new-instance v13, Lr2/d;

    .line 226
    .line 227
    invoke-direct {v13}, Lr2/d;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v6}, Landroidx/fragment/app/d0$b;->d()V

    .line 231
    .line 232
    .line 233
    invoke-interface {v14, v13}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    new-instance v14, Landroidx/fragment/app/i$c;

    .line 237
    .line 238
    if-eqz v0, :cond_7

    .line 239
    .line 240
    if-ne v6, v8, :cond_6

    .line 241
    .line 242
    :goto_4
    move/from16 v10, v16

    .line 243
    .line 244
    goto :goto_5

    .line 245
    :cond_6
    const/4 v10, 0x0

    .line 246
    goto :goto_5

    .line 247
    :cond_7
    if-ne v6, v9, :cond_6

    .line 248
    .line 249
    goto :goto_4

    .line 250
    :goto_5
    invoke-direct {v14, v6, v13, v0, v10}, Landroidx/fragment/app/i$c;-><init>(Landroidx/fragment/app/d0$b;Lr2/d;ZZ)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v11, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    new-instance v10, Landroidx/fragment/app/d;

    .line 257
    .line 258
    invoke-direct {v10, v12, v6, v1}, Landroidx/fragment/app/d;-><init>(Ljava/util/ArrayList;Landroidx/fragment/app/d0$b;Landroidx/fragment/app/i;)V

    .line 259
    .line 260
    .line 261
    iget-object v6, v6, Landroidx/fragment/app/d0$b;->d:Ljava/util/ArrayList;

    .line 262
    .line 263
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    goto :goto_3

    .line 267
    :cond_8
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 268
    .line 269
    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 270
    .line 271
    .line 272
    new-instance v4, Ljava/util/ArrayList;

    .line 273
    .line 274
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 278
    .line 279
    .line 280
    move-result-object v13

    .line 281
    :cond_9
    :goto_6
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 282
    .line 283
    .line 284
    move-result v14

    .line 285
    if-eqz v14, :cond_a

    .line 286
    .line 287
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v14

    .line 291
    move-object v15, v14

    .line 292
    check-cast v15, Landroidx/fragment/app/i$c;

    .line 293
    .line 294
    invoke-virtual {v15}, Landroidx/fragment/app/i$b;->b()Z

    .line 295
    .line 296
    .line 297
    move-result v15

    .line 298
    if-nez v15, :cond_9

    .line 299
    .line 300
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    goto :goto_6

    .line 304
    :cond_a
    new-instance v13, Ljava/util/ArrayList;

    .line 305
    .line 306
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    :cond_b
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 314
    .line 315
    .line 316
    move-result v14

    .line 317
    if-eqz v14, :cond_c

    .line 318
    .line 319
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v14

    .line 323
    move-object v15, v14

    .line 324
    check-cast v15, Landroidx/fragment/app/i$c;

    .line 325
    .line 326
    invoke-virtual {v15}, Landroidx/fragment/app/i$c;->c()Landroidx/fragment/app/Y;

    .line 327
    .line 328
    .line 329
    move-result-object v15

    .line 330
    if-eqz v15, :cond_b

    .line 331
    .line 332
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    goto :goto_7

    .line 336
    :cond_c
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    const/4 v13, 0x0

    .line 341
    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 342
    .line 343
    .line 344
    move-result v14

    .line 345
    if-eqz v14, :cond_f

    .line 346
    .line 347
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v14

    .line 351
    check-cast v14, Landroidx/fragment/app/i$c;

    .line 352
    .line 353
    invoke-virtual {v14}, Landroidx/fragment/app/i$c;->c()Landroidx/fragment/app/Y;

    .line 354
    .line 355
    .line 356
    move-result-object v15

    .line 357
    if-eqz v13, :cond_e

    .line 358
    .line 359
    if-ne v15, v13, :cond_d

    .line 360
    .line 361
    goto :goto_9

    .line 362
    :cond_d
    new-instance v0, Ljava/lang/StringBuilder;

    .line 363
    .line 364
    const-string v1, "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "

    .line 365
    .line 366
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    iget-object v1, v14, Landroidx/fragment/app/i$b;->a:Landroidx/fragment/app/d0$b;

    .line 370
    .line 371
    iget-object v1, v1, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 372
    .line 373
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    const-string v1, " returned Transition "

    .line 377
    .line 378
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    iget-object v1, v14, Landroidx/fragment/app/i$c;->c:Ljava/lang/Object;

    .line 382
    .line 383
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    const-string v1, " which uses a different Transition type than other Fragments."

    .line 387
    .line 388
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 396
    .line 397
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    throw v1

    .line 405
    :cond_e
    :goto_9
    move-object v13, v15

    .line 406
    goto :goto_8

    .line 407
    :cond_f
    iget-object v14, v1, Landroidx/fragment/app/d0;->a:Landroid/view/ViewGroup;

    .line 408
    .line 409
    if-nez v13, :cond_11

    .line 410
    .line 411
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    if-eqz v2, :cond_10

    .line 420
    .line 421
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v2

    .line 425
    check-cast v2, Landroidx/fragment/app/i$c;

    .line 426
    .line 427
    iget-object v4, v2, Landroidx/fragment/app/i$b;->a:Landroidx/fragment/app/d0$b;

    .line 428
    .line 429
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 430
    .line 431
    invoke-interface {v6, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    invoke-virtual {v2}, Landroidx/fragment/app/i$b;->a()V

    .line 435
    .line 436
    .line 437
    goto :goto_a

    .line 438
    :cond_10
    move-object/from16 v26, v3

    .line 439
    .line 440
    move-object v7, v6

    .line 441
    move-object v10, v9

    .line 442
    move-object v9, v12

    .line 443
    goto/16 :goto_28

    .line 444
    .line 445
    :cond_11
    new-instance v4, Landroid/view/View;

    .line 446
    .line 447
    invoke-virtual {v14}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 448
    .line 449
    .line 450
    move-result-object v15

    .line 451
    invoke-direct {v4, v15}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 452
    .line 453
    .line 454
    new-instance v15, Landroid/graphics/Rect;

    .line 455
    .line 456
    invoke-direct {v15}, Landroid/graphics/Rect;-><init>()V

    .line 457
    .line 458
    .line 459
    new-instance v5, Ljava/util/ArrayList;

    .line 460
    .line 461
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 462
    .line 463
    .line 464
    new-instance v10, Ljava/util/ArrayList;

    .line 465
    .line 466
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 467
    .line 468
    .line 469
    new-instance v2, LF/a;

    .line 470
    .line 471
    invoke-direct {v2}, LF/a;-><init>()V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 475
    .line 476
    .line 477
    move-result-object v25

    .line 478
    move-object/from16 v26, v3

    .line 479
    .line 480
    const/4 v1, 0x0

    .line 481
    const/4 v3, 0x0

    .line 482
    const/16 v27, 0x0

    .line 483
    .line 484
    :goto_b
    invoke-interface/range {v25 .. v25}, Ljava/util/Iterator;->hasNext()Z

    .line 485
    .line 486
    .line 487
    move-result v18

    .line 488
    if-eqz v18, :cond_2b

    .line 489
    .line 490
    invoke-interface/range {v25 .. v25}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v18

    .line 494
    move-object/from16 v28, v11

    .line 495
    .line 496
    move-object/from16 v11, v18

    .line 497
    .line 498
    check-cast v11, Landroidx/fragment/app/i$c;

    .line 499
    .line 500
    iget-object v11, v11, Landroidx/fragment/app/i$c;->e:Ljava/lang/Object;

    .line 501
    .line 502
    if-eqz v11, :cond_2a

    .line 503
    .line 504
    if-eqz v8, :cond_2a

    .line 505
    .line 506
    if-eqz v9, :cond_2a

    .line 507
    .line 508
    invoke-virtual {v13, v11}, Landroidx/fragment/app/Y;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v3

    .line 512
    invoke-virtual {v13, v3}, Landroidx/fragment/app/Y;->r(Ljava/lang/Object;)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    iget-object v11, v9, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 517
    .line 518
    move-object/from16 v29, v1

    .line 519
    .line 520
    invoke-virtual {v11}, Landroidx/fragment/app/o;->getSharedElementSourceNames()Ljava/util/ArrayList;

    .line 521
    .line 522
    .line 523
    move-result-object v1

    .line 524
    move-object/from16 v30, v12

    .line 525
    .line 526
    const-string v12, "lastIn.fragment.sharedElementSourceNames"

    .line 527
    .line 528
    invoke-static {v1, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    iget-object v12, v8, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 532
    .line 533
    move-object/from16 v31, v7

    .line 534
    .line 535
    invoke-virtual {v12}, Landroidx/fragment/app/o;->getSharedElementSourceNames()Ljava/util/ArrayList;

    .line 536
    .line 537
    .line 538
    move-result-object v7

    .line 539
    move-object/from16 v32, v6

    .line 540
    .line 541
    const-string v6, "firstOut.fragment.sharedElementSourceNames"

    .line 542
    .line 543
    invoke-static {v7, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v12}, Landroidx/fragment/app/o;->getSharedElementTargetNames()Ljava/util/ArrayList;

    .line 547
    .line 548
    .line 549
    move-result-object v6

    .line 550
    move-object/from16 v33, v4

    .line 551
    .line 552
    const-string v4, "firstOut.fragment.sharedElementTargetNames"

    .line 553
    .line 554
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 558
    .line 559
    .line 560
    move-result v4

    .line 561
    move-object/from16 v34, v15

    .line 562
    .line 563
    const/4 v15, 0x0

    .line 564
    :goto_c
    if-ge v15, v4, :cond_13

    .line 565
    .line 566
    move/from16 v18, v4

    .line 567
    .line 568
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v4

    .line 572
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 573
    .line 574
    .line 575
    move-result v4

    .line 576
    move-object/from16 v19, v6

    .line 577
    .line 578
    const/4 v6, -0x1

    .line 579
    if-eq v4, v6, :cond_12

    .line 580
    .line 581
    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v6

    .line 585
    invoke-virtual {v1, v4, v6}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    :cond_12
    add-int/lit8 v15, v15, 0x1

    .line 589
    .line 590
    move/from16 v4, v18

    .line 591
    .line 592
    move-object/from16 v6, v19

    .line 593
    .line 594
    goto :goto_c

    .line 595
    :cond_13
    invoke-virtual {v11}, Landroidx/fragment/app/o;->getSharedElementTargetNames()Ljava/util/ArrayList;

    .line 596
    .line 597
    .line 598
    move-result-object v4

    .line 599
    const-string v6, "lastIn.fragment.sharedElementTargetNames"

    .line 600
    .line 601
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 602
    .line 603
    .line 604
    if-nez v0, :cond_14

    .line 605
    .line 606
    invoke-virtual {v12}, Landroidx/fragment/app/o;->getExitTransitionCallback()Lk2/w;

    .line 607
    .line 608
    .line 609
    move-result-object v6

    .line 610
    invoke-virtual {v11}, Landroidx/fragment/app/o;->getEnterTransitionCallback()Lk2/w;

    .line 611
    .line 612
    .line 613
    move-result-object v7

    .line 614
    new-instance v15, Lkotlin/Pair;

    .line 615
    .line 616
    invoke-direct {v15, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 617
    .line 618
    .line 619
    goto :goto_d

    .line 620
    :cond_14
    invoke-virtual {v12}, Landroidx/fragment/app/o;->getEnterTransitionCallback()Lk2/w;

    .line 621
    .line 622
    .line 623
    move-result-object v6

    .line 624
    invoke-virtual {v11}, Landroidx/fragment/app/o;->getExitTransitionCallback()Lk2/w;

    .line 625
    .line 626
    .line 627
    move-result-object v7

    .line 628
    new-instance v15, Lkotlin/Pair;

    .line 629
    .line 630
    invoke-direct {v15, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 631
    .line 632
    .line 633
    :goto_d
    invoke-virtual {v15}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 634
    .line 635
    .line 636
    move-result-object v6

    .line 637
    check-cast v6, Lk2/w;

    .line 638
    .line 639
    invoke-virtual {v15}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v7

    .line 643
    check-cast v7, Lk2/w;

    .line 644
    .line 645
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 646
    .line 647
    .line 648
    move-result v15

    .line 649
    move-object/from16 v18, v6

    .line 650
    .line 651
    const/4 v6, 0x0

    .line 652
    :goto_e
    if-ge v6, v15, :cond_15

    .line 653
    .line 654
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object v19

    .line 658
    move-object/from16 v20, v7

    .line 659
    .line 660
    move-object/from16 v7, v19

    .line 661
    .line 662
    check-cast v7, Ljava/lang/String;

    .line 663
    .line 664
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    move-result-object v19

    .line 668
    move/from16 v21, v6

    .line 669
    .line 670
    move-object/from16 v6, v19

    .line 671
    .line 672
    check-cast v6, Ljava/lang/String;

    .line 673
    .line 674
    invoke-virtual {v2, v7, v6}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    add-int/lit8 v6, v21, 0x1

    .line 678
    .line 679
    move-object/from16 v7, v20

    .line 680
    .line 681
    goto :goto_e

    .line 682
    :cond_15
    move-object/from16 v20, v7

    .line 683
    .line 684
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 685
    .line 686
    .line 687
    move-result v6

    .line 688
    if-eqz v6, :cond_17

    .line 689
    .line 690
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 691
    .line 692
    .line 693
    move-result-object v6

    .line 694
    :goto_f
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 695
    .line 696
    .line 697
    move-result v7

    .line 698
    if-eqz v7, :cond_16

    .line 699
    .line 700
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v7

    .line 704
    check-cast v7, Ljava/lang/String;

    .line 705
    .line 706
    goto :goto_f

    .line 707
    :cond_16
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 708
    .line 709
    .line 710
    move-result-object v6

    .line 711
    :goto_10
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 712
    .line 713
    .line 714
    move-result v7

    .line 715
    if-eqz v7, :cond_17

    .line 716
    .line 717
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v7

    .line 721
    check-cast v7, Ljava/lang/String;

    .line 722
    .line 723
    goto :goto_10

    .line 724
    :cond_17
    new-instance v6, LF/a;

    .line 725
    .line 726
    invoke-direct {v6}, LF/a;-><init>()V

    .line 727
    .line 728
    .line 729
    iget-object v7, v12, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 730
    .line 731
    const-string v15, "firstOut.fragment.mView"

    .line 732
    .line 733
    invoke-static {v7, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 734
    .line 735
    .line 736
    invoke-static {v6, v7}, Landroidx/fragment/app/i;->j(LF/a;Landroid/view/View;)V

    .line 737
    .line 738
    .line 739
    invoke-virtual {v6, v1}, LF/a;->p(Ljava/util/Collection;)Z

    .line 740
    .line 741
    .line 742
    if-eqz v18, :cond_1c

    .line 743
    .line 744
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 745
    .line 746
    .line 747
    move-result v7

    .line 748
    if-eqz v7, :cond_18

    .line 749
    .line 750
    invoke-virtual {v8}, Landroidx/fragment/app/d0$b;->toString()Ljava/lang/String;

    .line 751
    .line 752
    .line 753
    :cond_18
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 754
    .line 755
    .line 756
    move-result v7

    .line 757
    const/16 v24, -0x1

    .line 758
    .line 759
    add-int/lit8 v7, v7, -0x1

    .line 760
    .line 761
    if-ltz v7, :cond_1d

    .line 762
    .line 763
    :goto_11
    add-int/lit8 v15, v7, -0x1

    .line 764
    .line 765
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 766
    .line 767
    .line 768
    move-result-object v7

    .line 769
    check-cast v7, Ljava/lang/String;

    .line 770
    .line 771
    invoke-virtual {v6, v7}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 772
    .line 773
    .line 774
    move-result-object v18

    .line 775
    check-cast v18, Landroid/view/View;

    .line 776
    .line 777
    if-nez v18, :cond_19

    .line 778
    .line 779
    invoke-virtual {v2, v7}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 780
    .line 781
    .line 782
    move/from16 v19, v15

    .line 783
    .line 784
    goto :goto_12

    .line 785
    :cond_19
    sget-object v19, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 786
    .line 787
    move/from16 v19, v15

    .line 788
    .line 789
    invoke-static/range {v18 .. v18}, Lx2/E$d;->e(Landroid/view/View;)Ljava/lang/String;

    .line 790
    .line 791
    .line 792
    move-result-object v15

    .line 793
    invoke-static {v7, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 794
    .line 795
    .line 796
    move-result v15

    .line 797
    if-nez v15, :cond_1a

    .line 798
    .line 799
    invoke-virtual {v2, v7}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 800
    .line 801
    .line 802
    move-result-object v7

    .line 803
    check-cast v7, Ljava/lang/String;

    .line 804
    .line 805
    invoke-static/range {v18 .. v18}, Lx2/E$d;->e(Landroid/view/View;)Ljava/lang/String;

    .line 806
    .line 807
    .line 808
    move-result-object v15

    .line 809
    invoke-virtual {v2, v15, v7}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 810
    .line 811
    .line 812
    :cond_1a
    :goto_12
    if-gez v19, :cond_1b

    .line 813
    .line 814
    goto :goto_13

    .line 815
    :cond_1b
    move/from16 v7, v19

    .line 816
    .line 817
    const/16 v24, -0x1

    .line 818
    .line 819
    goto :goto_11

    .line 820
    :cond_1c
    invoke-virtual {v6}, LF/a;->keySet()Ljava/util/Set;

    .line 821
    .line 822
    .line 823
    move-result-object v7

    .line 824
    invoke-virtual {v2, v7}, LF/a;->p(Ljava/util/Collection;)Z

    .line 825
    .line 826
    .line 827
    :cond_1d
    :goto_13
    new-instance v7, LF/a;

    .line 828
    .line 829
    invoke-direct {v7}, LF/a;-><init>()V

    .line 830
    .line 831
    .line 832
    iget-object v15, v11, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 833
    .line 834
    move-object/from16 v23, v10

    .line 835
    .line 836
    const-string v10, "lastIn.fragment.mView"

    .line 837
    .line 838
    invoke-static {v15, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 839
    .line 840
    .line 841
    invoke-static {v7, v15}, Landroidx/fragment/app/i;->j(LF/a;Landroid/view/View;)V

    .line 842
    .line 843
    .line 844
    invoke-virtual {v7, v4}, LF/a;->p(Ljava/util/Collection;)Z

    .line 845
    .line 846
    .line 847
    invoke-virtual {v2}, LF/a;->values()Ljava/util/Collection;

    .line 848
    .line 849
    .line 850
    move-result-object v10

    .line 851
    invoke-virtual {v7, v10}, LF/a;->p(Ljava/util/Collection;)Z

    .line 852
    .line 853
    .line 854
    if-eqz v20, :cond_24

    .line 855
    .line 856
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 857
    .line 858
    .line 859
    move-result v10

    .line 860
    if-eqz v10, :cond_1e

    .line 861
    .line 862
    invoke-virtual {v9}, Landroidx/fragment/app/d0$b;->toString()Ljava/lang/String;

    .line 863
    .line 864
    .line 865
    :cond_1e
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 866
    .line 867
    .line 868
    move-result v10

    .line 869
    const/16 v24, -0x1

    .line 870
    .line 871
    add-int/lit8 v10, v10, -0x1

    .line 872
    .line 873
    if-ltz v10, :cond_23

    .line 874
    .line 875
    :goto_14
    add-int/lit8 v15, v10, -0x1

    .line 876
    .line 877
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 878
    .line 879
    .line 880
    move-result-object v10

    .line 881
    check-cast v10, Ljava/lang/String;

    .line 882
    .line 883
    invoke-virtual {v7, v10}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 884
    .line 885
    .line 886
    move-result-object v18

    .line 887
    check-cast v18, Landroid/view/View;

    .line 888
    .line 889
    move/from16 v19, v15

    .line 890
    .line 891
    const-string v15, "name"

    .line 892
    .line 893
    if-nez v18, :cond_20

    .line 894
    .line 895
    invoke-static {v10, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 896
    .line 897
    .line 898
    invoke-static {v2, v10}, Landroidx/fragment/app/T;->b(LF/a;Ljava/lang/String;)Ljava/lang/String;

    .line 899
    .line 900
    .line 901
    move-result-object v10

    .line 902
    if-eqz v10, :cond_1f

    .line 903
    .line 904
    invoke-virtual {v2, v10}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 905
    .line 906
    .line 907
    :cond_1f
    move-object/from16 v20, v4

    .line 908
    .line 909
    goto :goto_15

    .line 910
    :cond_20
    sget-object v20, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 911
    .line 912
    move-object/from16 v20, v4

    .line 913
    .line 914
    invoke-static/range {v18 .. v18}, Lx2/E$d;->e(Landroid/view/View;)Ljava/lang/String;

    .line 915
    .line 916
    .line 917
    move-result-object v4

    .line 918
    invoke-static {v10, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 919
    .line 920
    .line 921
    move-result v4

    .line 922
    if-nez v4, :cond_21

    .line 923
    .line 924
    invoke-static {v10, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 925
    .line 926
    .line 927
    invoke-static {v2, v10}, Landroidx/fragment/app/T;->b(LF/a;Ljava/lang/String;)Ljava/lang/String;

    .line 928
    .line 929
    .line 930
    move-result-object v4

    .line 931
    if-eqz v4, :cond_21

    .line 932
    .line 933
    invoke-static/range {v18 .. v18}, Lx2/E$d;->e(Landroid/view/View;)Ljava/lang/String;

    .line 934
    .line 935
    .line 936
    move-result-object v10

    .line 937
    invoke-virtual {v2, v4, v10}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 938
    .line 939
    .line 940
    :cond_21
    :goto_15
    if-gez v19, :cond_22

    .line 941
    .line 942
    :goto_16
    const/4 v10, -0x1

    .line 943
    goto :goto_18

    .line 944
    :cond_22
    move/from16 v10, v19

    .line 945
    .line 946
    move-object/from16 v4, v20

    .line 947
    .line 948
    const/16 v24, -0x1

    .line 949
    .line 950
    goto :goto_14

    .line 951
    :cond_23
    move-object/from16 v20, v4

    .line 952
    .line 953
    goto :goto_16

    .line 954
    :cond_24
    move-object/from16 v20, v4

    .line 955
    .line 956
    sget-object v4, Landroidx/fragment/app/T;->a:Landroidx/fragment/app/U;

    .line 957
    .line 958
    iget v4, v2, LF/b0;->c:I

    .line 959
    .line 960
    add-int/lit8 v4, v4, -0x1

    .line 961
    .line 962
    const/4 v10, -0x1

    .line 963
    :goto_17
    if-ge v10, v4, :cond_26

    .line 964
    .line 965
    invoke-virtual {v2, v4}, LF/b0;->l(I)Ljava/lang/Object;

    .line 966
    .line 967
    .line 968
    move-result-object v15

    .line 969
    check-cast v15, Ljava/lang/String;

    .line 970
    .line 971
    invoke-virtual {v7, v15}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 972
    .line 973
    .line 974
    move-result v15

    .line 975
    if-nez v15, :cond_25

    .line 976
    .line 977
    invoke-virtual {v2, v4}, LF/b0;->j(I)Ljava/lang/Object;

    .line 978
    .line 979
    .line 980
    :cond_25
    add-int/2addr v4, v10

    .line 981
    goto :goto_17

    .line 982
    :cond_26
    :goto_18
    invoke-virtual {v2}, LF/a;->keySet()Ljava/util/Set;

    .line 983
    .line 984
    .line 985
    move-result-object v4

    .line 986
    invoke-virtual {v6}, LF/a;->entrySet()Ljava/util/Set;

    .line 987
    .line 988
    .line 989
    move-result-object v15

    .line 990
    new-instance v10, Landroidx/fragment/app/j;

    .line 991
    .line 992
    invoke-direct {v10, v4}, Landroidx/fragment/app/j;-><init>(Ljava/util/Collection;)V

    .line 993
    .line 994
    .line 995
    const/4 v4, 0x0

    .line 996
    invoke-static {v15, v10, v4}, Lbi/s;->H(Ljava/lang/Iterable;Loi/l;Z)Z

    .line 997
    .line 998
    .line 999
    invoke-virtual {v2}, LF/a;->values()Ljava/util/Collection;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v10

    .line 1003
    invoke-virtual {v7}, LF/a;->entrySet()Ljava/util/Set;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v15

    .line 1007
    new-instance v4, Landroidx/fragment/app/j;

    .line 1008
    .line 1009
    invoke-direct {v4, v10}, Landroidx/fragment/app/j;-><init>(Ljava/util/Collection;)V

    .line 1010
    .line 1011
    .line 1012
    const/4 v10, 0x0

    .line 1013
    invoke-static {v15, v4, v10}, Lbi/s;->H(Ljava/lang/Iterable;Loi/l;Z)Z

    .line 1014
    .line 1015
    .line 1016
    invoke-virtual {v2}, LF/b0;->isEmpty()Z

    .line 1017
    .line 1018
    .line 1019
    move-result v4

    .line 1020
    if-eqz v4, :cond_27

    .line 1021
    .line 1022
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 1023
    .line 1024
    .line 1025
    invoke-virtual/range {v23 .. v23}, Ljava/util/ArrayList;->clear()V

    .line 1026
    .line 1027
    .line 1028
    move-object/from16 v10, v23

    .line 1029
    .line 1030
    move-object/from16 v11, v28

    .line 1031
    .line 1032
    move-object/from16 v1, v29

    .line 1033
    .line 1034
    move-object/from16 v12, v30

    .line 1035
    .line 1036
    move-object/from16 v7, v31

    .line 1037
    .line 1038
    move-object/from16 v6, v32

    .line 1039
    .line 1040
    move-object/from16 v4, v33

    .line 1041
    .line 1042
    move-object/from16 v15, v34

    .line 1043
    .line 1044
    const/4 v3, 0x0

    .line 1045
    goto/16 :goto_b

    .line 1046
    .line 1047
    :cond_27
    invoke-static {v11, v12, v0, v6}, Landroidx/fragment/app/T;->a(Landroidx/fragment/app/o;Landroidx/fragment/app/o;ZLF/a;)V

    .line 1048
    .line 1049
    .line 1050
    new-instance v4, Landroidx/fragment/app/g;

    .line 1051
    .line 1052
    invoke-direct {v4, v9, v8, v0, v7}, Landroidx/fragment/app/g;-><init>(Landroidx/fragment/app/d0$b;Landroidx/fragment/app/d0$b;ZLF/a;)V

    .line 1053
    .line 1054
    .line 1055
    invoke-static {v14, v4}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 1056
    .line 1057
    .line 1058
    invoke-virtual {v6}, LF/a;->values()Ljava/util/Collection;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v4

    .line 1062
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1063
    .line 1064
    .line 1065
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 1066
    .line 1067
    .line 1068
    move-result v4

    .line 1069
    if-nez v4, :cond_28

    .line 1070
    .line 1071
    const/4 v4, 0x0

    .line 1072
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v1

    .line 1076
    check-cast v1, Ljava/lang/String;

    .line 1077
    .line 1078
    invoke-virtual {v6, v1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v1

    .line 1082
    check-cast v1, Landroid/view/View;

    .line 1083
    .line 1084
    invoke-virtual {v13, v1, v3}, Landroidx/fragment/app/Y;->m(Landroid/view/View;Ljava/lang/Object;)V

    .line 1085
    .line 1086
    .line 1087
    goto :goto_19

    .line 1088
    :cond_28
    move-object/from16 v1, v29

    .line 1089
    .line 1090
    :goto_19
    invoke-virtual {v7}, LF/a;->values()Ljava/util/Collection;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v4

    .line 1094
    move-object/from16 v6, v23

    .line 1095
    .line 1096
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1097
    .line 1098
    .line 1099
    invoke-interface/range {v20 .. v20}, Ljava/util/Collection;->isEmpty()Z

    .line 1100
    .line 1101
    .line 1102
    move-result v4

    .line 1103
    if-nez v4, :cond_29

    .line 1104
    .line 1105
    move-object/from16 v10, v20

    .line 1106
    .line 1107
    const/4 v4, 0x0

    .line 1108
    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1109
    .line 1110
    .line 1111
    move-result-object v10

    .line 1112
    check-cast v10, Ljava/lang/String;

    .line 1113
    .line 1114
    invoke-virtual {v7, v10}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v4

    .line 1118
    check-cast v4, Landroid/view/View;

    .line 1119
    .line 1120
    if-eqz v4, :cond_29

    .line 1121
    .line 1122
    new-instance v7, LC3/c;

    .line 1123
    .line 1124
    move-object/from16 v10, v34

    .line 1125
    .line 1126
    invoke-direct {v7, v13, v4, v10}, LC3/c;-><init>(Landroidx/fragment/app/Y;Landroid/view/View;Landroid/graphics/Rect;)V

    .line 1127
    .line 1128
    .line 1129
    invoke-static {v14, v7}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 1130
    .line 1131
    .line 1132
    move/from16 v27, v16

    .line 1133
    .line 1134
    :goto_1a
    move-object/from16 v4, v33

    .line 1135
    .line 1136
    goto :goto_1b

    .line 1137
    :cond_29
    move-object/from16 v10, v34

    .line 1138
    .line 1139
    goto :goto_1a

    .line 1140
    :goto_1b
    invoke-virtual {v13, v3, v4, v5}, Landroidx/fragment/app/Y;->p(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V

    .line 1141
    .line 1142
    .line 1143
    const/16 v20, 0x0

    .line 1144
    .line 1145
    const/16 v21, 0x0

    .line 1146
    .line 1147
    move-object/from16 v22, v3

    .line 1148
    .line 1149
    move-object/from16 v19, v3

    .line 1150
    .line 1151
    move-object/from16 v23, v6

    .line 1152
    .line 1153
    move-object/from16 v18, v13

    .line 1154
    .line 1155
    invoke-virtual/range {v18 .. v23}, Landroidx/fragment/app/Y;->l(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 1156
    .line 1157
    .line 1158
    move-object/from16 v15, v18

    .line 1159
    .line 1160
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1161
    .line 1162
    move-object/from16 v7, v32

    .line 1163
    .line 1164
    invoke-interface {v7, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1165
    .line 1166
    .line 1167
    invoke-interface {v7, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1168
    .line 1169
    .line 1170
    move-object v13, v15

    .line 1171
    move-object/from16 v3, v19

    .line 1172
    .line 1173
    move-object/from16 v11, v28

    .line 1174
    .line 1175
    :goto_1c
    move-object/from16 v12, v30

    .line 1176
    .line 1177
    move-object v15, v10

    .line 1178
    move-object v10, v6

    .line 1179
    move-object v6, v7

    .line 1180
    move-object/from16 v7, v31

    .line 1181
    .line 1182
    goto/16 :goto_b

    .line 1183
    .line 1184
    :cond_2a
    move-object/from16 v29, v1

    .line 1185
    .line 1186
    move-object/from16 v31, v7

    .line 1187
    .line 1188
    move-object/from16 v30, v12

    .line 1189
    .line 1190
    move-object v7, v6

    .line 1191
    move-object v6, v10

    .line 1192
    move-object v10, v15

    .line 1193
    move-object v15, v13

    .line 1194
    move-object v13, v15

    .line 1195
    move-object/from16 v11, v28

    .line 1196
    .line 1197
    move-object/from16 v1, v29

    .line 1198
    .line 1199
    goto :goto_1c

    .line 1200
    :cond_2b
    move-object/from16 v29, v1

    .line 1201
    .line 1202
    move-object/from16 v31, v7

    .line 1203
    .line 1204
    move-object/from16 v28, v11

    .line 1205
    .line 1206
    move-object/from16 v30, v12

    .line 1207
    .line 1208
    move-object v7, v6

    .line 1209
    move-object v6, v10

    .line 1210
    move-object v10, v15

    .line 1211
    move-object v15, v13

    .line 1212
    new-instance v0, Ljava/util/ArrayList;

    .line 1213
    .line 1214
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1215
    .line 1216
    .line 1217
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v1

    .line 1221
    const/4 v11, 0x0

    .line 1222
    const/4 v12, 0x0

    .line 1223
    :goto_1d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1224
    .line 1225
    .line 1226
    move-result v13

    .line 1227
    if-eqz v13, :cond_38

    .line 1228
    .line 1229
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v13

    .line 1233
    check-cast v13, Landroidx/fragment/app/i$c;

    .line 1234
    .line 1235
    invoke-virtual {v13}, Landroidx/fragment/app/i$b;->b()Z

    .line 1236
    .line 1237
    .line 1238
    move-result v18

    .line 1239
    move-object/from16 p2, v1

    .line 1240
    .line 1241
    iget-object v1, v13, Landroidx/fragment/app/i$b;->a:Landroidx/fragment/app/d0$b;

    .line 1242
    .line 1243
    if-eqz v18, :cond_2c

    .line 1244
    .line 1245
    move-object/from16 v24, v2

    .line 1246
    .line 1247
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1248
    .line 1249
    invoke-interface {v7, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1250
    .line 1251
    .line 1252
    invoke-virtual {v13}, Landroidx/fragment/app/i$b;->a()V

    .line 1253
    .line 1254
    .line 1255
    goto :goto_1f

    .line 1256
    :cond_2c
    move-object/from16 v24, v2

    .line 1257
    .line 1258
    iget-object v2, v13, Landroidx/fragment/app/i$c;->c:Ljava/lang/Object;

    .line 1259
    .line 1260
    invoke-virtual {v15, v2}, Landroidx/fragment/app/Y;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v2

    .line 1264
    if-eqz v3, :cond_2e

    .line 1265
    .line 1266
    if-eq v1, v8, :cond_2d

    .line 1267
    .line 1268
    if-ne v1, v9, :cond_2e

    .line 1269
    .line 1270
    :cond_2d
    move/from16 v18, v16

    .line 1271
    .line 1272
    goto :goto_1e

    .line 1273
    :cond_2e
    const/16 v18, 0x0

    .line 1274
    .line 1275
    :goto_1e
    if-nez v2, :cond_30

    .line 1276
    .line 1277
    if-nez v18, :cond_2f

    .line 1278
    .line 1279
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1280
    .line 1281
    invoke-interface {v7, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1282
    .line 1283
    .line 1284
    invoke-virtual {v13}, Landroidx/fragment/app/i$b;->a()V

    .line 1285
    .line 1286
    .line 1287
    :cond_2f
    :goto_1f
    move-object/from16 v1, p2

    .line 1288
    .line 1289
    move-object/from16 v2, v24

    .line 1290
    .line 1291
    goto :goto_1d

    .line 1292
    :cond_30
    move-object/from16 v25, v5

    .line 1293
    .line 1294
    new-instance v5, Ljava/util/ArrayList;

    .line 1295
    .line 1296
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 1297
    .line 1298
    .line 1299
    move-object/from16 v32, v6

    .line 1300
    .line 1301
    iget-object v6, v1, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 1302
    .line 1303
    move-object/from16 v33, v9

    .line 1304
    .line 1305
    iget-object v9, v6, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 1306
    .line 1307
    move-object/from16 v34, v3

    .line 1308
    .line 1309
    move-object/from16 v3, v31

    .line 1310
    .line 1311
    invoke-static {v9, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1312
    .line 1313
    .line 1314
    invoke-static {v9, v5}, Landroidx/fragment/app/i;->i(Landroid/view/View;Ljava/util/ArrayList;)V

    .line 1315
    .line 1316
    .line 1317
    if-eqz v18, :cond_32

    .line 1318
    .line 1319
    if-ne v1, v8, :cond_31

    .line 1320
    .line 1321
    invoke-static/range {v25 .. v25}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 1322
    .line 1323
    .line 1324
    move-result-object v9

    .line 1325
    check-cast v9, Ljava/util/Collection;

    .line 1326
    .line 1327
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 1328
    .line 1329
    .line 1330
    goto :goto_20

    .line 1331
    :cond_31
    invoke-static/range {v32 .. v32}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v9

    .line 1335
    check-cast v9, Ljava/util/Collection;

    .line 1336
    .line 1337
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 1338
    .line 1339
    .line 1340
    :cond_32
    :goto_20
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1341
    .line 1342
    .line 1343
    move-result v9

    .line 1344
    if-eqz v9, :cond_34

    .line 1345
    .line 1346
    invoke-virtual {v15, v4, v2}, Landroidx/fragment/app/Y;->a(Landroid/view/View;Ljava/lang/Object;)V

    .line 1347
    .line 1348
    .line 1349
    move-object/from16 v31, v3

    .line 1350
    .line 1351
    :cond_33
    move-object/from16 v18, v4

    .line 1352
    .line 1353
    move-object/from16 v9, v30

    .line 1354
    .line 1355
    goto :goto_21

    .line 1356
    :cond_34
    invoke-virtual {v15, v2, v5}, Landroidx/fragment/app/Y;->b(Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 1357
    .line 1358
    .line 1359
    const/16 v22, 0x0

    .line 1360
    .line 1361
    const/16 v23, 0x0

    .line 1362
    .line 1363
    move-object/from16 v20, v2

    .line 1364
    .line 1365
    move-object/from16 v19, v2

    .line 1366
    .line 1367
    move-object/from16 v21, v5

    .line 1368
    .line 1369
    move-object/from16 v18, v15

    .line 1370
    .line 1371
    invoke-virtual/range {v18 .. v23}, Landroidx/fragment/app/Y;->l(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 1372
    .line 1373
    .line 1374
    iget-object v9, v1, Landroidx/fragment/app/d0$b;->a:Landroidx/fragment/app/d0$b$b;

    .line 1375
    .line 1376
    move-object/from16 v31, v3

    .line 1377
    .line 1378
    sget-object v3, Landroidx/fragment/app/d0$b$b;->GONE:Landroidx/fragment/app/d0$b$b;

    .line 1379
    .line 1380
    if-ne v9, v3, :cond_33

    .line 1381
    .line 1382
    move-object/from16 v9, v30

    .line 1383
    .line 1384
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 1385
    .line 1386
    .line 1387
    new-instance v3, Ljava/util/ArrayList;

    .line 1388
    .line 1389
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 1390
    .line 1391
    .line 1392
    move-object/from16 v18, v4

    .line 1393
    .line 1394
    iget-object v4, v6, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 1395
    .line 1396
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 1397
    .line 1398
    .line 1399
    iget-object v4, v6, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 1400
    .line 1401
    invoke-virtual {v15, v2, v4, v3}, Landroidx/fragment/app/Y;->k(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V

    .line 1402
    .line 1403
    .line 1404
    new-instance v3, Landroidx/fragment/app/h;

    .line 1405
    .line 1406
    invoke-direct {v3, v5}, Landroidx/fragment/app/h;-><init>(Ljava/util/ArrayList;)V

    .line 1407
    .line 1408
    .line 1409
    invoke-static {v14, v3}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 1410
    .line 1411
    .line 1412
    :goto_21
    iget-object v3, v1, Landroidx/fragment/app/d0$b;->a:Landroidx/fragment/app/d0$b$b;

    .line 1413
    .line 1414
    sget-object v4, Landroidx/fragment/app/d0$b$b;->VISIBLE:Landroidx/fragment/app/d0$b$b;

    .line 1415
    .line 1416
    if-ne v3, v4, :cond_36

    .line 1417
    .line 1418
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1419
    .line 1420
    .line 1421
    if-eqz v27, :cond_35

    .line 1422
    .line 1423
    invoke-virtual {v15, v2, v10}, Landroidx/fragment/app/Y;->n(Ljava/lang/Object;Landroid/graphics/Rect;)V

    .line 1424
    .line 1425
    .line 1426
    :cond_35
    move-object/from16 v3, v29

    .line 1427
    .line 1428
    goto :goto_22

    .line 1429
    :cond_36
    move-object/from16 v3, v29

    .line 1430
    .line 1431
    invoke-virtual {v15, v3, v2}, Landroidx/fragment/app/Y;->m(Landroid/view/View;Ljava/lang/Object;)V

    .line 1432
    .line 1433
    .line 1434
    :goto_22
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1435
    .line 1436
    invoke-interface {v7, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1437
    .line 1438
    .line 1439
    iget-boolean v1, v13, Landroidx/fragment/app/i$c;->d:Z

    .line 1440
    .line 1441
    if-eqz v1, :cond_37

    .line 1442
    .line 1443
    invoke-virtual {v15, v11, v2}, Landroidx/fragment/app/Y;->j(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v11

    .line 1447
    :goto_23
    move-object/from16 v1, p2

    .line 1448
    .line 1449
    move-object/from16 v29, v3

    .line 1450
    .line 1451
    move-object/from16 v30, v9

    .line 1452
    .line 1453
    move-object/from16 v4, v18

    .line 1454
    .line 1455
    move-object/from16 v2, v24

    .line 1456
    .line 1457
    move-object/from16 v5, v25

    .line 1458
    .line 1459
    move-object/from16 v6, v32

    .line 1460
    .line 1461
    move-object/from16 v9, v33

    .line 1462
    .line 1463
    move-object/from16 v3, v34

    .line 1464
    .line 1465
    goto/16 :goto_1d

    .line 1466
    .line 1467
    :cond_37
    invoke-virtual {v15, v12, v2}, Landroidx/fragment/app/Y;->j(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v12

    .line 1471
    goto :goto_23

    .line 1472
    :cond_38
    move-object/from16 v24, v2

    .line 1473
    .line 1474
    move-object v1, v3

    .line 1475
    move-object/from16 v25, v5

    .line 1476
    .line 1477
    move-object/from16 v32, v6

    .line 1478
    .line 1479
    move-object/from16 v33, v9

    .line 1480
    .line 1481
    move-object/from16 v9, v30

    .line 1482
    .line 1483
    invoke-virtual {v15, v11, v12, v1}, Landroidx/fragment/app/Y;->i(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1484
    .line 1485
    .line 1486
    move-result-object v2

    .line 1487
    if-nez v2, :cond_39

    .line 1488
    .line 1489
    move-object/from16 v10, v33

    .line 1490
    .line 1491
    goto/16 :goto_28

    .line 1492
    .line 1493
    :cond_39
    new-instance v3, Ljava/util/ArrayList;

    .line 1494
    .line 1495
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 1496
    .line 1497
    .line 1498
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1499
    .line 1500
    .line 1501
    move-result-object v4

    .line 1502
    :cond_3a
    :goto_24
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1503
    .line 1504
    .line 1505
    move-result v5

    .line 1506
    if-eqz v5, :cond_3b

    .line 1507
    .line 1508
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v5

    .line 1512
    move-object v6, v5

    .line 1513
    check-cast v6, Landroidx/fragment/app/i$c;

    .line 1514
    .line 1515
    invoke-virtual {v6}, Landroidx/fragment/app/i$b;->b()Z

    .line 1516
    .line 1517
    .line 1518
    move-result v6

    .line 1519
    if-nez v6, :cond_3a

    .line 1520
    .line 1521
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1522
    .line 1523
    .line 1524
    goto :goto_24

    .line 1525
    :cond_3b
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1526
    .line 1527
    .line 1528
    move-result-object v3

    .line 1529
    :goto_25
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1530
    .line 1531
    .line 1532
    move-result v4

    .line 1533
    if-eqz v4, :cond_42

    .line 1534
    .line 1535
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1536
    .line 1537
    .line 1538
    move-result-object v4

    .line 1539
    check-cast v4, Landroidx/fragment/app/i$c;

    .line 1540
    .line 1541
    iget-object v5, v4, Landroidx/fragment/app/i$c;->c:Ljava/lang/Object;

    .line 1542
    .line 1543
    iget-object v6, v4, Landroidx/fragment/app/i$b;->a:Landroidx/fragment/app/d0$b;

    .line 1544
    .line 1545
    move-object/from16 v10, v33

    .line 1546
    .line 1547
    if-eqz v1, :cond_3d

    .line 1548
    .line 1549
    if-eq v6, v8, :cond_3c

    .line 1550
    .line 1551
    if-ne v6, v10, :cond_3d

    .line 1552
    .line 1553
    :cond_3c
    move/from16 v11, v16

    .line 1554
    .line 1555
    goto :goto_26

    .line 1556
    :cond_3d
    const/4 v11, 0x0

    .line 1557
    :goto_26
    if-nez v5, :cond_3e

    .line 1558
    .line 1559
    if-eqz v11, :cond_41

    .line 1560
    .line 1561
    :cond_3e
    sget-object v5, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 1562
    .line 1563
    invoke-virtual {v14}, Landroid/view/View;->isLaidOut()Z

    .line 1564
    .line 1565
    .line 1566
    move-result v5

    .line 1567
    if-nez v5, :cond_40

    .line 1568
    .line 1569
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 1570
    .line 1571
    .line 1572
    move-result v5

    .line 1573
    if-eqz v5, :cond_3f

    .line 1574
    .line 1575
    invoke-static {v14}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1576
    .line 1577
    .line 1578
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1579
    .line 1580
    .line 1581
    :cond_3f
    invoke-virtual {v4}, Landroidx/fragment/app/i$b;->a()V

    .line 1582
    .line 1583
    .line 1584
    goto :goto_27

    .line 1585
    :cond_40
    new-instance v5, LC3/e;

    .line 1586
    .line 1587
    const/4 v11, 0x3

    .line 1588
    invoke-direct {v5, v4, v11, v6}, LC3/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1589
    .line 1590
    .line 1591
    iget-object v4, v4, Landroidx/fragment/app/i$b;->b:Lr2/d;

    .line 1592
    .line 1593
    invoke-virtual {v15, v2, v4, v5}, Landroidx/fragment/app/Y;->o(Ljava/lang/Object;Lr2/d;LC3/e;)V

    .line 1594
    .line 1595
    .line 1596
    :cond_41
    :goto_27
    move-object/from16 v33, v10

    .line 1597
    .line 1598
    goto :goto_25

    .line 1599
    :cond_42
    move-object/from16 v10, v33

    .line 1600
    .line 1601
    sget-object v3, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 1602
    .line 1603
    invoke-virtual {v14}, Landroid/view/View;->isLaidOut()Z

    .line 1604
    .line 1605
    .line 1606
    move-result v3

    .line 1607
    if-nez v3, :cond_43

    .line 1608
    .line 1609
    :goto_28
    const/4 v12, 0x0

    .line 1610
    goto/16 :goto_2f

    .line 1611
    .line 1612
    :cond_43
    const/4 v3, 0x4

    .line 1613
    invoke-static {v3, v0}, Landroidx/fragment/app/T;->c(ILjava/util/ArrayList;)V

    .line 1614
    .line 1615
    .line 1616
    new-instance v3, Ljava/util/ArrayList;

    .line 1617
    .line 1618
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 1619
    .line 1620
    .line 1621
    invoke-virtual/range {v32 .. v32}, Ljava/util/ArrayList;->size()I

    .line 1622
    .line 1623
    .line 1624
    move-result v4

    .line 1625
    const/4 v5, 0x0

    .line 1626
    :goto_29
    if-ge v5, v4, :cond_44

    .line 1627
    .line 1628
    move-object/from16 v6, v32

    .line 1629
    .line 1630
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1631
    .line 1632
    .line 1633
    move-result-object v11

    .line 1634
    check-cast v11, Landroid/view/View;

    .line 1635
    .line 1636
    sget-object v12, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 1637
    .line 1638
    invoke-static {v11}, Lx2/E$d;->e(Landroid/view/View;)Ljava/lang/String;

    .line 1639
    .line 1640
    .line 1641
    move-result-object v12

    .line 1642
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1643
    .line 1644
    .line 1645
    const/4 v12, 0x0

    .line 1646
    invoke-static {v11, v12}, Lx2/E$d;->n(Landroid/view/View;Ljava/lang/String;)V

    .line 1647
    .line 1648
    .line 1649
    add-int/lit8 v5, v5, 0x1

    .line 1650
    .line 1651
    move-object/from16 v32, v6

    .line 1652
    .line 1653
    goto :goto_29

    .line 1654
    :cond_44
    move-object/from16 v6, v32

    .line 1655
    .line 1656
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 1657
    .line 1658
    .line 1659
    move-result v4

    .line 1660
    if-eqz v4, :cond_46

    .line 1661
    .line 1662
    invoke-virtual/range {v25 .. v25}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1663
    .line 1664
    .line 1665
    move-result-object v4

    .line 1666
    :goto_2a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1667
    .line 1668
    .line 1669
    move-result v5

    .line 1670
    if-eqz v5, :cond_45

    .line 1671
    .line 1672
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v5

    .line 1676
    const-string v11, "sharedElementFirstOutViews"

    .line 1677
    .line 1678
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1679
    .line 1680
    .line 1681
    check-cast v5, Landroid/view/View;

    .line 1682
    .line 1683
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1684
    .line 1685
    .line 1686
    invoke-static {v5}, Lx2/E$d;->e(Landroid/view/View;)Ljava/lang/String;

    .line 1687
    .line 1688
    .line 1689
    goto :goto_2a

    .line 1690
    :cond_45
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1691
    .line 1692
    .line 1693
    move-result-object v4

    .line 1694
    :goto_2b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1695
    .line 1696
    .line 1697
    move-result v5

    .line 1698
    if-eqz v5, :cond_46

    .line 1699
    .line 1700
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1701
    .line 1702
    .line 1703
    move-result-object v5

    .line 1704
    const-string v11, "sharedElementLastInViews"

    .line 1705
    .line 1706
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1707
    .line 1708
    .line 1709
    check-cast v5, Landroid/view/View;

    .line 1710
    .line 1711
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1712
    .line 1713
    .line 1714
    invoke-static {v5}, Lx2/E$d;->e(Landroid/view/View;)Ljava/lang/String;

    .line 1715
    .line 1716
    .line 1717
    goto :goto_2b

    .line 1718
    :cond_46
    invoke-virtual {v15, v14, v2}, Landroidx/fragment/app/Y;->c(Landroid/view/ViewGroup;Ljava/lang/Object;)V

    .line 1719
    .line 1720
    .line 1721
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 1722
    .line 1723
    .line 1724
    move-result v2

    .line 1725
    new-instance v4, Ljava/util/ArrayList;

    .line 1726
    .line 1727
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 1728
    .line 1729
    .line 1730
    const/4 v5, 0x0

    .line 1731
    :goto_2c
    if-ge v5, v2, :cond_4a

    .line 1732
    .line 1733
    move-object/from16 v11, v25

    .line 1734
    .line 1735
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1736
    .line 1737
    .line 1738
    move-result-object v12

    .line 1739
    check-cast v12, Landroid/view/View;

    .line 1740
    .line 1741
    sget-object v13, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 1742
    .line 1743
    invoke-static {v12}, Lx2/E$d;->e(Landroid/view/View;)Ljava/lang/String;

    .line 1744
    .line 1745
    .line 1746
    move-result-object v13

    .line 1747
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1748
    .line 1749
    .line 1750
    if-nez v13, :cond_47

    .line 1751
    .line 1752
    move/from16 v19, v2

    .line 1753
    .line 1754
    move-object/from16 v23, v4

    .line 1755
    .line 1756
    move/from16 v18, v5

    .line 1757
    .line 1758
    move-object/from16 v12, v24

    .line 1759
    .line 1760
    goto :goto_2e

    .line 1761
    :cond_47
    move-object/from16 v23, v4

    .line 1762
    .line 1763
    const/4 v4, 0x0

    .line 1764
    invoke-static {v12, v4}, Lx2/E$d;->n(Landroid/view/View;Ljava/lang/String;)V

    .line 1765
    .line 1766
    .line 1767
    move-object/from16 v12, v24

    .line 1768
    .line 1769
    invoke-virtual {v12, v13}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v18

    .line 1773
    move-object/from16 v4, v18

    .line 1774
    .line 1775
    check-cast v4, Ljava/lang/String;

    .line 1776
    .line 1777
    move/from16 v18, v5

    .line 1778
    .line 1779
    const/4 v5, 0x0

    .line 1780
    :goto_2d
    move/from16 v19, v2

    .line 1781
    .line 1782
    if-ge v5, v2, :cond_49

    .line 1783
    .line 1784
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1785
    .line 1786
    .line 1787
    move-result-object v2

    .line 1788
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1789
    .line 1790
    .line 1791
    move-result v2

    .line 1792
    if-eqz v2, :cond_48

    .line 1793
    .line 1794
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1795
    .line 1796
    .line 1797
    move-result-object v2

    .line 1798
    check-cast v2, Landroid/view/View;

    .line 1799
    .line 1800
    invoke-static {v2, v13}, Lx2/E$d;->n(Landroid/view/View;Ljava/lang/String;)V

    .line 1801
    .line 1802
    .line 1803
    goto :goto_2e

    .line 1804
    :cond_48
    add-int/lit8 v5, v5, 0x1

    .line 1805
    .line 1806
    move/from16 v2, v19

    .line 1807
    .line 1808
    goto :goto_2d

    .line 1809
    :cond_49
    :goto_2e
    add-int/lit8 v5, v18, 0x1

    .line 1810
    .line 1811
    move-object/from16 v25, v11

    .line 1812
    .line 1813
    move-object/from16 v24, v12

    .line 1814
    .line 1815
    move/from16 v2, v19

    .line 1816
    .line 1817
    move-object/from16 v4, v23

    .line 1818
    .line 1819
    goto :goto_2c

    .line 1820
    :cond_4a
    move/from16 v19, v2

    .line 1821
    .line 1822
    move-object/from16 v23, v4

    .line 1823
    .line 1824
    move-object/from16 v11, v25

    .line 1825
    .line 1826
    new-instance v18, Landroidx/fragment/app/X;

    .line 1827
    .line 1828
    move-object/from16 v21, v3

    .line 1829
    .line 1830
    move-object/from16 v20, v6

    .line 1831
    .line 1832
    move-object/from16 v22, v11

    .line 1833
    .line 1834
    invoke-direct/range {v18 .. v23}, Landroidx/fragment/app/X;-><init>(ILjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 1835
    .line 1836
    .line 1837
    move-object/from16 v2, v18

    .line 1838
    .line 1839
    invoke-static {v14, v2}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 1840
    .line 1841
    .line 1842
    const/4 v12, 0x0

    .line 1843
    invoke-static {v12, v0}, Landroidx/fragment/app/T;->c(ILjava/util/ArrayList;)V

    .line 1844
    .line 1845
    .line 1846
    invoke-virtual {v15, v1, v11, v6}, Landroidx/fragment/app/Y;->q(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 1847
    .line 1848
    .line 1849
    :goto_2f
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1850
    .line 1851
    invoke-virtual {v7, v0}, Ljava/util/LinkedHashMap;->containsValue(Ljava/lang/Object;)Z

    .line 1852
    .line 1853
    .line 1854
    move-result v6

    .line 1855
    invoke-virtual {v14}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1856
    .line 1857
    .line 1858
    move-result-object v11

    .line 1859
    new-instance v13, Ljava/util/ArrayList;

    .line 1860
    .line 1861
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 1862
    .line 1863
    .line 1864
    invoke-virtual/range {v26 .. v26}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1865
    .line 1866
    .line 1867
    move-result-object v15

    .line 1868
    move v4, v12

    .line 1869
    :goto_30
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 1870
    .line 1871
    .line 1872
    move-result v0

    .line 1873
    const-string v1, "context"

    .line 1874
    .line 1875
    if-eqz v0, :cond_53

    .line 1876
    .line 1877
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1878
    .line 1879
    .line 1880
    move-result-object v0

    .line 1881
    move-object v5, v0

    .line 1882
    check-cast v5, Landroidx/fragment/app/i$a;

    .line 1883
    .line 1884
    invoke-virtual {v5}, Landroidx/fragment/app/i$b;->b()Z

    .line 1885
    .line 1886
    .line 1887
    move-result v0

    .line 1888
    if-eqz v0, :cond_4b

    .line 1889
    .line 1890
    invoke-virtual {v5}, Landroidx/fragment/app/i$b;->a()V

    .line 1891
    .line 1892
    .line 1893
    :goto_31
    move v2, v4

    .line 1894
    goto :goto_32

    .line 1895
    :cond_4b
    invoke-static {v11, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1896
    .line 1897
    .line 1898
    invoke-virtual {v5, v11}, Landroidx/fragment/app/i$a;->c(Landroid/content/Context;)Landroidx/fragment/app/u$a;

    .line 1899
    .line 1900
    .line 1901
    move-result-object v0

    .line 1902
    if-nez v0, :cond_4c

    .line 1903
    .line 1904
    invoke-virtual {v5}, Landroidx/fragment/app/i$b;->a()V

    .line 1905
    .line 1906
    .line 1907
    goto :goto_31

    .line 1908
    :cond_4c
    iget-object v0, v0, Landroidx/fragment/app/u$a;->b:Landroid/animation/Animator;

    .line 1909
    .line 1910
    if-nez v0, :cond_4d

    .line 1911
    .line 1912
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1913
    .line 1914
    .line 1915
    goto :goto_31

    .line 1916
    :cond_4d
    move v2, v4

    .line 1917
    iget-object v4, v5, Landroidx/fragment/app/i$b;->a:Landroidx/fragment/app/d0$b;

    .line 1918
    .line 1919
    invoke-virtual {v7, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1920
    .line 1921
    .line 1922
    move-result-object v1

    .line 1923
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1924
    .line 1925
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1926
    .line 1927
    .line 1928
    move-result v1

    .line 1929
    iget-object v3, v4, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 1930
    .line 1931
    if-eqz v1, :cond_4f

    .line 1932
    .line 1933
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 1934
    .line 1935
    .line 1936
    move-result v0

    .line 1937
    if-eqz v0, :cond_4e

    .line 1938
    .line 1939
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1940
    .line 1941
    .line 1942
    :cond_4e
    invoke-virtual {v5}, Landroidx/fragment/app/i$b;->a()V

    .line 1943
    .line 1944
    .line 1945
    :goto_32
    move v4, v2

    .line 1946
    goto :goto_30

    .line 1947
    :cond_4f
    iget-object v1, v4, Landroidx/fragment/app/d0$b;->a:Landroidx/fragment/app/d0$b$b;

    .line 1948
    .line 1949
    sget-object v2, Landroidx/fragment/app/d0$b$b;->GONE:Landroidx/fragment/app/d0$b$b;

    .line 1950
    .line 1951
    if-ne v1, v2, :cond_50

    .line 1952
    .line 1953
    move/from16 v1, v16

    .line 1954
    .line 1955
    goto :goto_33

    .line 1956
    :cond_50
    move v1, v12

    .line 1957
    :goto_33
    if-eqz v1, :cond_51

    .line 1958
    .line 1959
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 1960
    .line 1961
    .line 1962
    :cond_51
    iget-object v2, v3, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 1963
    .line 1964
    invoke-virtual {v14, v2}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    .line 1965
    .line 1966
    .line 1967
    move-object v3, v0

    .line 1968
    new-instance v0, Landroidx/fragment/app/k;

    .line 1969
    .line 1970
    move-object v12, v3

    .line 1971
    move v3, v1

    .line 1972
    move-object/from16 v1, p0

    .line 1973
    .line 1974
    invoke-direct/range {v0 .. v5}, Landroidx/fragment/app/k;-><init>(Landroidx/fragment/app/i;Landroid/view/View;ZLandroidx/fragment/app/d0$b;Landroidx/fragment/app/i$a;)V

    .line 1975
    .line 1976
    .line 1977
    move-object/from16 v35, v1

    .line 1978
    .line 1979
    move-object v1, v0

    .line 1980
    move-object/from16 v0, v35

    .line 1981
    .line 1982
    invoke-virtual {v12, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 1983
    .line 1984
    .line 1985
    invoke-virtual {v12, v2}, Landroid/animation/Animator;->setTarget(Ljava/lang/Object;)V

    .line 1986
    .line 1987
    .line 1988
    invoke-virtual {v12}, Landroid/animation/Animator;->start()V

    .line 1989
    .line 1990
    .line 1991
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 1992
    .line 1993
    .line 1994
    move-result v1

    .line 1995
    if-eqz v1, :cond_52

    .line 1996
    .line 1997
    invoke-virtual {v4}, Landroidx/fragment/app/d0$b;->toString()Ljava/lang/String;

    .line 1998
    .line 1999
    .line 2000
    :cond_52
    new-instance v1, Landroidx/fragment/app/e;

    .line 2001
    .line 2002
    invoke-direct {v1, v12, v4}, Landroidx/fragment/app/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2003
    .line 2004
    .line 2005
    iget-object v2, v5, Landroidx/fragment/app/i$b;->b:Lr2/d;

    .line 2006
    .line 2007
    invoke-virtual {v2, v1}, Lr2/d;->a(Lr2/d$a;)V

    .line 2008
    .line 2009
    .line 2010
    move/from16 v4, v16

    .line 2011
    .line 2012
    const/4 v12, 0x0

    .line 2013
    goto/16 :goto_30

    .line 2014
    .line 2015
    :cond_53
    move-object/from16 v0, p0

    .line 2016
    .line 2017
    move v2, v4

    .line 2018
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 2019
    .line 2020
    .line 2021
    move-result-object v3

    .line 2022
    :goto_34
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 2023
    .line 2024
    .line 2025
    move-result v4

    .line 2026
    if-eqz v4, :cond_5c

    .line 2027
    .line 2028
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2029
    .line 2030
    .line 2031
    move-result-object v4

    .line 2032
    check-cast v4, Landroidx/fragment/app/i$a;

    .line 2033
    .line 2034
    iget-object v5, v4, Landroidx/fragment/app/i$b;->a:Landroidx/fragment/app/d0$b;

    .line 2035
    .line 2036
    iget-object v7, v5, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 2037
    .line 2038
    if-eqz v6, :cond_55

    .line 2039
    .line 2040
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 2041
    .line 2042
    .line 2043
    move-result v5

    .line 2044
    if-eqz v5, :cond_54

    .line 2045
    .line 2046
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2047
    .line 2048
    .line 2049
    :cond_54
    invoke-virtual {v4}, Landroidx/fragment/app/i$b;->a()V

    .line 2050
    .line 2051
    .line 2052
    goto :goto_34

    .line 2053
    :cond_55
    if-eqz v2, :cond_57

    .line 2054
    .line 2055
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 2056
    .line 2057
    .line 2058
    move-result v5

    .line 2059
    if-eqz v5, :cond_56

    .line 2060
    .line 2061
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2062
    .line 2063
    .line 2064
    :cond_56
    invoke-virtual {v4}, Landroidx/fragment/app/i$b;->a()V

    .line 2065
    .line 2066
    .line 2067
    goto :goto_34

    .line 2068
    :cond_57
    iget-object v7, v7, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 2069
    .line 2070
    invoke-static {v11, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2071
    .line 2072
    .line 2073
    invoke-virtual {v4, v11}, Landroidx/fragment/app/i$a;->c(Landroid/content/Context;)Landroidx/fragment/app/u$a;

    .line 2074
    .line 2075
    .line 2076
    move-result-object v12

    .line 2077
    const-string v13, "Required value was null."

    .line 2078
    .line 2079
    if-eqz v12, :cond_5b

    .line 2080
    .line 2081
    iget-object v12, v12, Landroidx/fragment/app/u$a;->a:Landroid/view/animation/Animation;

    .line 2082
    .line 2083
    if-eqz v12, :cond_5a

    .line 2084
    .line 2085
    iget-object v13, v5, Landroidx/fragment/app/d0$b;->a:Landroidx/fragment/app/d0$b$b;

    .line 2086
    .line 2087
    sget-object v15, Landroidx/fragment/app/d0$b$b;->REMOVED:Landroidx/fragment/app/d0$b$b;

    .line 2088
    .line 2089
    if-eq v13, v15, :cond_58

    .line 2090
    .line 2091
    invoke-virtual {v7, v12}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 2092
    .line 2093
    .line 2094
    invoke-virtual {v4}, Landroidx/fragment/app/i$b;->a()V

    .line 2095
    .line 2096
    .line 2097
    goto :goto_35

    .line 2098
    :cond_58
    invoke-virtual {v14, v7}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    .line 2099
    .line 2100
    .line 2101
    new-instance v13, Landroidx/fragment/app/u$b;

    .line 2102
    .line 2103
    invoke-direct {v13, v12, v14, v7}, Landroidx/fragment/app/u$b;-><init>(Landroid/view/animation/Animation;Landroid/view/ViewGroup;Landroid/view/View;)V

    .line 2104
    .line 2105
    .line 2106
    new-instance v12, Landroidx/fragment/app/m;

    .line 2107
    .line 2108
    invoke-direct {v12, v7, v4, v0, v5}, Landroidx/fragment/app/m;-><init>(Landroid/view/View;Landroidx/fragment/app/i$a;Landroidx/fragment/app/i;Landroidx/fragment/app/d0$b;)V

    .line 2109
    .line 2110
    .line 2111
    invoke-virtual {v13, v12}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 2112
    .line 2113
    .line 2114
    invoke-virtual {v7, v13}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 2115
    .line 2116
    .line 2117
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 2118
    .line 2119
    .line 2120
    move-result v12

    .line 2121
    if-eqz v12, :cond_59

    .line 2122
    .line 2123
    invoke-virtual {v5}, Landroidx/fragment/app/d0$b;->toString()Ljava/lang/String;

    .line 2124
    .line 2125
    .line 2126
    :cond_59
    :goto_35
    new-instance v12, Landroidx/fragment/app/f;

    .line 2127
    .line 2128
    invoke-direct {v12, v7, v4, v0, v5}, Landroidx/fragment/app/f;-><init>(Landroid/view/View;Landroidx/fragment/app/i$a;Landroidx/fragment/app/i;Landroidx/fragment/app/d0$b;)V

    .line 2129
    .line 2130
    .line 2131
    iget-object v4, v4, Landroidx/fragment/app/i$b;->b:Lr2/d;

    .line 2132
    .line 2133
    invoke-virtual {v4, v12}, Lr2/d;->a(Lr2/d$a;)V

    .line 2134
    .line 2135
    .line 2136
    goto :goto_34

    .line 2137
    :cond_5a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2138
    .line 2139
    invoke-direct {v0, v13}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2140
    .line 2141
    .line 2142
    throw v0

    .line 2143
    :cond_5b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2144
    .line 2145
    invoke-direct {v0, v13}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2146
    .line 2147
    .line 2148
    throw v0

    .line 2149
    :cond_5c
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 2150
    .line 2151
    .line 2152
    move-result-object v0

    .line 2153
    :goto_36
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 2154
    .line 2155
    .line 2156
    move-result v1

    .line 2157
    if-eqz v1, :cond_5d

    .line 2158
    .line 2159
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2160
    .line 2161
    .line 2162
    move-result-object v1

    .line 2163
    check-cast v1, Landroidx/fragment/app/d0$b;

    .line 2164
    .line 2165
    iget-object v2, v1, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 2166
    .line 2167
    iget-object v2, v2, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 2168
    .line 2169
    iget-object v1, v1, Landroidx/fragment/app/d0$b;->a:Landroidx/fragment/app/d0$b$b;

    .line 2170
    .line 2171
    const-string v3, "view"

    .line 2172
    .line 2173
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2174
    .line 2175
    .line 2176
    invoke-virtual {v1, v2}, Landroidx/fragment/app/d0$b$b;->a(Landroid/view/View;)V

    .line 2177
    .line 2178
    .line 2179
    goto :goto_36

    .line 2180
    :cond_5d
    invoke-virtual {v9}, Ljava/util/ArrayList;->clear()V

    .line 2181
    .line 2182
    .line 2183
    invoke-static/range {v17 .. v17}, Landroidx/fragment/app/G;->M(I)Z

    .line 2184
    .line 2185
    .line 2186
    move-result v0

    .line 2187
    if-eqz v0, :cond_5e

    .line 2188
    .line 2189
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2190
    .line 2191
    .line 2192
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2193
    .line 2194
    .line 2195
    :cond_5e
    return-void
.end method
