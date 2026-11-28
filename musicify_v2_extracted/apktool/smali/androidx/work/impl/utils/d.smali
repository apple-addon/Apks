.class public final Landroidx/work/impl/utils/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "EnqueueRunnable"

    .line 2
    .line 3
    invoke-static {v0}, LM5/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static a(LN5/C;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LN5/C;->f:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, LN5/C;->i1(LN5/C;)Ljava/util/HashSet;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object v1, p0, LN5/C;->f:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-interface {v0, v1}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    :goto_0
    if-nez v0, :cond_3

    .line 49
    .line 50
    iget-object v0, p0, LN5/C;->b:LN5/Z;

    .line 51
    .line 52
    iget-object v1, v0, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 53
    .line 54
    invoke-virtual {v1}, Landroidx/room/w;->beginTransaction()V

    .line 55
    .line 56
    .line 57
    :try_start_0
    iget-object v2, v0, LN5/Z;->b:Landroidx/work/a;

    .line 58
    .line 59
    invoke-static {v1, v2, p0}, Landroidx/work/impl/utils/e;->a(Landroidx/work/impl/WorkDatabase;Landroidx/work/a;LN5/C;)V

    .line 60
    .line 61
    .line 62
    invoke-static {p0}, Landroidx/work/impl/utils/d;->b(LN5/C;)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    invoke-virtual {v1}, Landroidx/room/w;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Landroidx/room/w;->endTransaction()V

    .line 70
    .line 71
    .line 72
    if-eqz p0, :cond_2

    .line 73
    .line 74
    iget-object p0, v0, LN5/Z;->b:Landroidx/work/a;

    .line 75
    .line 76
    iget-object v1, v0, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 77
    .line 78
    iget-object v0, v0, LN5/Z;->e:Ljava/util/List;

    .line 79
    .line 80
    invoke-static {p0, v1, v0}, LN5/u;->b(Landroidx/work/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    return-void

    .line 84
    :catchall_0
    move-exception p0

    .line 85
    invoke-virtual {v1}, Landroidx/room/w;->endTransaction()V

    .line 86
    .line 87
    .line 88
    throw p0

    .line 89
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    new-instance v1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    const-string v2, "WorkContinuation has cycles ("

    .line 94
    .line 95
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string p0, ")"

    .line 102
    .line 103
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw v0
.end method

.method public static b(LN5/C;)Z
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LN5/C;->i1(LN5/C;)Ljava/util/HashSet;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    new-array v3, v2, [Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, [Ljava/lang/String;

    .line 18
    .line 19
    iget-object v3, v0, LN5/C;->b:LN5/Z;

    .line 20
    .line 21
    iget-object v4, v3, LN5/Z;->b:Landroidx/work/a;

    .line 22
    .line 23
    iget-object v4, v4, Landroidx/work/a;->d:LC4/f;

    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 29
    .line 30
    .line 31
    move-result-wide v4

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    array-length v7, v1

    .line 35
    if-lez v7, :cond_0

    .line 36
    .line 37
    const/4 v7, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v7, v2

    .line 40
    :goto_0
    iget-object v8, v3, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 41
    .line 42
    if-eqz v7, :cond_5

    .line 43
    .line 44
    array-length v9, v1

    .line 45
    move v10, v2

    .line 46
    move v12, v10

    .line 47
    move v13, v12

    .line 48
    const/4 v11, 0x1

    .line 49
    :goto_1
    if-ge v10, v9, :cond_6

    .line 50
    .line 51
    aget-object v14, v1, v10

    .line 52
    .line 53
    invoke-virtual {v8}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 54
    .line 55
    .line 56
    move-result-object v15

    .line 57
    invoke-interface {v15, v14}, LU5/A;->i(Ljava/lang/String;)LU5/z;

    .line 58
    .line 59
    .line 60
    move-result-object v14

    .line 61
    if-nez v14, :cond_1

    .line 62
    .line 63
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    :goto_2
    const/4 v1, 0x1

    .line 71
    goto/16 :goto_14

    .line 72
    .line 73
    :cond_1
    iget-object v14, v14, LU5/z;->b:LM5/C$b;

    .line 74
    .line 75
    sget-object v15, LM5/C$b;->SUCCEEDED:LM5/C$b;

    .line 76
    .line 77
    if-ne v14, v15, :cond_2

    .line 78
    .line 79
    const/4 v15, 0x1

    .line 80
    goto :goto_3

    .line 81
    :cond_2
    move v15, v2

    .line 82
    :goto_3
    and-int/2addr v11, v15

    .line 83
    sget-object v15, LM5/C$b;->FAILED:LM5/C$b;

    .line 84
    .line 85
    if-ne v14, v15, :cond_3

    .line 86
    .line 87
    const/4 v13, 0x1

    .line 88
    goto :goto_4

    .line 89
    :cond_3
    sget-object v15, LM5/C$b;->CANCELLED:LM5/C$b;

    .line 90
    .line 91
    if-ne v14, v15, :cond_4

    .line 92
    .line 93
    const/4 v12, 0x1

    .line 94
    :cond_4
    :goto_4
    add-int/lit8 v10, v10, 0x1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_5
    move v12, v2

    .line 98
    move v13, v12

    .line 99
    const/4 v11, 0x1

    .line 100
    :cond_6
    iget-object v9, v0, LN5/C;->c:Ljava/lang/String;

    .line 101
    .line 102
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    if-nez v10, :cond_16

    .line 107
    .line 108
    if-nez v7, :cond_16

    .line 109
    .line 110
    invoke-virtual {v8}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 111
    .line 112
    .line 113
    move-result-object v14

    .line 114
    invoke-interface {v14, v9}, LU5/A;->q(Ljava/lang/String;)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object v14

    .line 118
    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    .line 119
    .line 120
    .line 121
    move-result v15

    .line 122
    if-nez v15, :cond_16

    .line 123
    .line 124
    sget-object v15, LM5/j;->APPEND:LM5/j;

    .line 125
    .line 126
    iget-object v2, v0, LN5/C;->d:LM5/j;

    .line 127
    .line 128
    if-eq v2, v15, :cond_c

    .line 129
    .line 130
    sget-object v15, LM5/j;->APPEND_OR_REPLACE:LM5/j;

    .line 131
    .line 132
    if-ne v2, v15, :cond_7

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_7
    sget-object v15, LM5/j;->KEEP:LM5/j;

    .line 136
    .line 137
    if-ne v2, v15, :cond_a

    .line 138
    .line 139
    invoke-interface {v14}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    :cond_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v15

    .line 147
    if-eqz v15, :cond_a

    .line 148
    .line 149
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v15

    .line 153
    check-cast v15, LU5/z$b;

    .line 154
    .line 155
    iget-object v15, v15, LU5/z$b;->b:LM5/C$b;

    .line 156
    .line 157
    sget-object v6, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 158
    .line 159
    if-eq v15, v6, :cond_9

    .line 160
    .line 161
    sget-object v6, LM5/C$b;->RUNNING:LM5/C$b;

    .line 162
    .line 163
    if-ne v15, v6, :cond_8

    .line 164
    .line 165
    :cond_9
    const/4 v1, 0x1

    .line 166
    const/4 v2, 0x0

    .line 167
    goto/16 :goto_14

    .line 168
    .line 169
    :cond_a
    new-instance v2, Landroidx/work/impl/utils/a;

    .line 170
    .line 171
    const/4 v6, 0x0

    .line 172
    invoke-direct {v2, v8, v9, v3, v6}, Landroidx/work/impl/utils/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v8, v2}, Landroidx/room/w;->runInTransaction(Ljava/lang/Runnable;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v8}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-interface {v14}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 187
    .line 188
    .line 189
    move-result v14

    .line 190
    if-eqz v14, :cond_b

    .line 191
    .line 192
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v14

    .line 196
    check-cast v14, LU5/z$b;

    .line 197
    .line 198
    iget-object v14, v14, LU5/z$b;->a:Ljava/lang/String;

    .line 199
    .line 200
    invoke-interface {v2, v14}, LU5/A;->a(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_b
    move-object/from16 v16, v8

    .line 205
    .line 206
    const/4 v2, 0x1

    .line 207
    goto/16 :goto_d

    .line 208
    .line 209
    :cond_c
    :goto_6
    invoke-virtual {v8}, Landroidx/work/impl/WorkDatabase;->b()LU5/b;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    new-instance v7, Ljava/util/ArrayList;

    .line 214
    .line 215
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 216
    .line 217
    .line 218
    invoke-interface {v14}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 219
    .line 220
    .line 221
    move-result-object v14

    .line 222
    :goto_7
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 223
    .line 224
    .line 225
    move-result v15

    .line 226
    if-eqz v15, :cond_11

    .line 227
    .line 228
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v15

    .line 232
    check-cast v15, LU5/z$b;

    .line 233
    .line 234
    move-object/from16 v16, v8

    .line 235
    .line 236
    iget-object v8, v15, LU5/z$b;->a:Ljava/lang/String;

    .line 237
    .line 238
    invoke-interface {v6, v8}, LU5/b;->d(Ljava/lang/String;)Z

    .line 239
    .line 240
    .line 241
    move-result v8

    .line 242
    if-nez v8, :cond_10

    .line 243
    .line 244
    sget-object v8, LM5/C$b;->SUCCEEDED:LM5/C$b;

    .line 245
    .line 246
    move-object/from16 v17, v6

    .line 247
    .line 248
    iget-object v6, v15, LU5/z$b;->b:LM5/C$b;

    .line 249
    .line 250
    if-ne v6, v8, :cond_d

    .line 251
    .line 252
    const/4 v8, 0x1

    .line 253
    goto :goto_8

    .line 254
    :cond_d
    const/4 v8, 0x0

    .line 255
    :goto_8
    and-int/2addr v8, v11

    .line 256
    sget-object v11, LM5/C$b;->FAILED:LM5/C$b;

    .line 257
    .line 258
    if-ne v6, v11, :cond_e

    .line 259
    .line 260
    const/4 v13, 0x1

    .line 261
    goto :goto_9

    .line 262
    :cond_e
    sget-object v11, LM5/C$b;->CANCELLED:LM5/C$b;

    .line 263
    .line 264
    if-ne v6, v11, :cond_f

    .line 265
    .line 266
    const/4 v12, 0x1

    .line 267
    :cond_f
    :goto_9
    iget-object v6, v15, LU5/z$b;->a:Ljava/lang/String;

    .line 268
    .line 269
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move v11, v8

    .line 273
    goto :goto_a

    .line 274
    :cond_10
    move-object/from16 v17, v6

    .line 275
    .line 276
    :goto_a
    move-object/from16 v8, v16

    .line 277
    .line 278
    move-object/from16 v6, v17

    .line 279
    .line 280
    goto :goto_7

    .line 281
    :cond_11
    move-object/from16 v16, v8

    .line 282
    .line 283
    sget-object v6, LM5/j;->APPEND_OR_REPLACE:LM5/j;

    .line 284
    .line 285
    if-ne v2, v6, :cond_14

    .line 286
    .line 287
    if-nez v12, :cond_12

    .line 288
    .line 289
    if-eqz v13, :cond_14

    .line 290
    .line 291
    :cond_12
    invoke-virtual/range {v16 .. v16}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    invoke-interface {v2, v9}, LU5/A;->q(Ljava/lang/String;)Ljava/util/List;

    .line 296
    .line 297
    .line 298
    move-result-object v6

    .line 299
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    :goto_b
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 304
    .line 305
    .line 306
    move-result v7

    .line 307
    if-eqz v7, :cond_13

    .line 308
    .line 309
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    check-cast v7, LU5/z$b;

    .line 314
    .line 315
    iget-object v7, v7, LU5/z$b;->a:Ljava/lang/String;

    .line 316
    .line 317
    invoke-interface {v2, v7}, LU5/A;->a(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    goto :goto_b

    .line 321
    :cond_13
    sget-object v7, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 322
    .line 323
    const/4 v12, 0x0

    .line 324
    const/4 v13, 0x0

    .line 325
    :cond_14
    invoke-interface {v7, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    check-cast v1, [Ljava/lang/String;

    .line 330
    .line 331
    array-length v2, v1

    .line 332
    if-lez v2, :cond_15

    .line 333
    .line 334
    const/4 v7, 0x1

    .line 335
    goto :goto_c

    .line 336
    :cond_15
    const/4 v7, 0x0

    .line 337
    :goto_c
    const/4 v2, 0x0

    .line 338
    goto :goto_d

    .line 339
    :cond_16
    move-object/from16 v16, v8

    .line 340
    .line 341
    goto :goto_c

    .line 342
    :goto_d
    iget-object v6, v0, LN5/C;->e:Ljava/util/List;

    .line 343
    .line 344
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 345
    .line 346
    .line 347
    move-result-object v6

    .line 348
    :goto_e
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 349
    .line 350
    .line 351
    move-result v8

    .line 352
    if-eqz v8, :cond_1e

    .line 353
    .line 354
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v8

    .line 358
    check-cast v8, LM5/E;

    .line 359
    .line 360
    iget-object v14, v8, LM5/E;->b:LU5/z;

    .line 361
    .line 362
    if-eqz v7, :cond_19

    .line 363
    .line 364
    if-nez v11, :cond_19

    .line 365
    .line 366
    if-eqz v13, :cond_17

    .line 367
    .line 368
    sget-object v15, LM5/C$b;->FAILED:LM5/C$b;

    .line 369
    .line 370
    iput-object v15, v14, LU5/z;->b:LM5/C$b;

    .line 371
    .line 372
    goto :goto_f

    .line 373
    :cond_17
    if-eqz v12, :cond_18

    .line 374
    .line 375
    sget-object v15, LM5/C$b;->CANCELLED:LM5/C$b;

    .line 376
    .line 377
    iput-object v15, v14, LU5/z;->b:LM5/C$b;

    .line 378
    .line 379
    goto :goto_f

    .line 380
    :cond_18
    sget-object v15, LM5/C$b;->BLOCKED:LM5/C$b;

    .line 381
    .line 382
    iput-object v15, v14, LU5/z;->b:LM5/C$b;

    .line 383
    .line 384
    goto :goto_f

    .line 385
    :cond_19
    iput-wide v4, v14, LU5/z;->n:J

    .line 386
    .line 387
    :goto_f
    iget-object v15, v14, LU5/z;->b:LM5/C$b;

    .line 388
    .line 389
    move/from16 v17, v2

    .line 390
    .line 391
    sget-object v2, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 392
    .line 393
    if-ne v15, v2, :cond_1a

    .line 394
    .line 395
    const/4 v2, 0x1

    .line 396
    goto :goto_10

    .line 397
    :cond_1a
    move/from16 v2, v17

    .line 398
    .line 399
    :goto_10
    invoke-virtual/range {v16 .. v16}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 400
    .line 401
    .line 402
    move-result-object v15

    .line 403
    move/from16 v17, v2

    .line 404
    .line 405
    iget-object v2, v3, LN5/Z;->e:Ljava/util/List;

    .line 406
    .line 407
    invoke-static {v2, v14}, Landroidx/work/impl/utils/e;->b(Ljava/util/List;LU5/z;)LU5/z;

    .line 408
    .line 409
    .line 410
    move-result-object v2

    .line 411
    invoke-interface {v15, v2}, LU5/A;->x(LU5/z;)V

    .line 412
    .line 413
    .line 414
    const-string v2, "toString(...)"

    .line 415
    .line 416
    iget-object v14, v8, LM5/E;->a:Ljava/util/UUID;

    .line 417
    .line 418
    if-eqz v7, :cond_1c

    .line 419
    .line 420
    array-length v15, v1

    .line 421
    move-object/from16 v18, v1

    .line 422
    .line 423
    const/4 v1, 0x0

    .line 424
    :goto_11
    if-ge v1, v15, :cond_1b

    .line 425
    .line 426
    move/from16 v19, v1

    .line 427
    .line 428
    aget-object v1, v18, v19

    .line 429
    .line 430
    move-object/from16 v20, v3

    .line 431
    .line 432
    new-instance v3, LU5/a;

    .line 433
    .line 434
    move-wide/from16 v21, v4

    .line 435
    .line 436
    invoke-virtual {v14}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    invoke-direct {v3, v4, v1}, LU5/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual/range {v16 .. v16}, Landroidx/work/impl/WorkDatabase;->b()LU5/b;

    .line 447
    .line 448
    .line 449
    move-result-object v1

    .line 450
    invoke-interface {v1, v3}, LU5/b;->c(LU5/a;)V

    .line 451
    .line 452
    .line 453
    add-int/lit8 v1, v19, 0x1

    .line 454
    .line 455
    move-object/from16 v3, v20

    .line 456
    .line 457
    move-wide/from16 v4, v21

    .line 458
    .line 459
    goto :goto_11

    .line 460
    :cond_1b
    :goto_12
    move-object/from16 v20, v3

    .line 461
    .line 462
    move-wide/from16 v21, v4

    .line 463
    .line 464
    goto :goto_13

    .line 465
    :cond_1c
    move-object/from16 v18, v1

    .line 466
    .line 467
    goto :goto_12

    .line 468
    :goto_13
    invoke-virtual/range {v16 .. v16}, Landroidx/work/impl/WorkDatabase;->h()LU5/U;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    invoke-virtual {v14}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 477
    .line 478
    .line 479
    iget-object v4, v8, LM5/E;->c:Ljava/util/Set;

    .line 480
    .line 481
    invoke-interface {v1, v3, v4}, LU5/U;->d(Ljava/lang/String;Ljava/util/Set;)V

    .line 482
    .line 483
    .line 484
    if-nez v10, :cond_1d

    .line 485
    .line 486
    invoke-virtual/range {v16 .. v16}, Landroidx/work/impl/WorkDatabase;->e()LU5/t;

    .line 487
    .line 488
    .line 489
    move-result-object v1

    .line 490
    new-instance v3, LU5/s;

    .line 491
    .line 492
    invoke-virtual {v14}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v4

    .line 496
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    invoke-direct {v3, v9, v4}, LU5/s;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    invoke-interface {v1, v3}, LU5/t;->a(LU5/s;)V

    .line 503
    .line 504
    .line 505
    :cond_1d
    move/from16 v2, v17

    .line 506
    .line 507
    move-object/from16 v1, v18

    .line 508
    .line 509
    move-object/from16 v3, v20

    .line 510
    .line 511
    move-wide/from16 v4, v21

    .line 512
    .line 513
    goto/16 :goto_e

    .line 514
    .line 515
    :cond_1e
    move/from16 v17, v2

    .line 516
    .line 517
    goto/16 :goto_2

    .line 518
    .line 519
    :goto_14
    iput-boolean v1, v0, LN5/C;->h:Z

    .line 520
    .line 521
    return v2
.end method
