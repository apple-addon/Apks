.class public final LZ2/d1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, LX2/k;

    .line 25
    .line 26
    instance-of v1, v0, LZ2/Q;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    check-cast v0, LZ2/Q;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    :goto_1
    return-void
.end method

.method public static final b(Landroid/widget/RemoteViews;LZ2/o1;LZ2/x0;Ljava/util/ArrayList;)V
    .locals 3

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    invoke-static {p3, v0}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Ljava/lang/Iterable;

    .line 8
    .line 9
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    add-int/lit8 v2, v0, 0x1

    .line 25
    .line 26
    if-ltz v0, :cond_0

    .line 27
    .line 28
    check-cast v1, LX2/k;

    .line 29
    .line 30
    invoke-virtual {p1, p2, v0}, LZ2/o1;->b(LZ2/x0;I)LZ2/o1;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {p0, v0, v1}, LZ2/d1;->d(Landroid/widget/RemoteViews;LZ2/o1;LX2/k;)V

    .line 35
    .line 36
    .line 37
    move v0, v2

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-static {}, Lbi/o;->z()V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    throw p0

    .line 44
    :cond_1
    return-void
.end method

.method public static final c(J)Ljava/lang/String;
    .locals 2

    .line 1
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v0, p0, v0

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-static {p0, p1}, LO1/h;->c(J)F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {v1}, LO1/f;->g(F)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x78

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-static {p0, p1}, LO1/h;->b(J)F

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    invoke-static {p0}, LO1/f;->g(F)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_0
    const-string p0, "Unspecified"

    .line 48
    .line 49
    return-object p0
.end method

.method public static final d(Landroid/widget/RemoteViews;LZ2/o1;LX2/k;)V
    .locals 35

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    instance-of v1, v0, Lg3/n;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    move-object v7, v0

    .line 8
    check-cast v7, Lg3/n;

    .line 9
    .line 10
    sget-object v2, LZ2/G0;->Box:LZ2/G0;

    .line 11
    .line 12
    iget-object v0, v7, LX2/p;->c:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    iget-object v4, v7, Lg3/n;->d:LX2/s;

    .line 19
    .line 20
    iget-object v0, v7, Lg3/n;->e:Lg3/a;

    .line 21
    .line 22
    iget v1, v0, Lg3/a;->a:I

    .line 23
    .line 24
    new-instance v5, Lg3/a$a;

    .line 25
    .line 26
    invoke-direct {v5, v1}, Lg3/a$a;-><init>(I)V

    .line 27
    .line 28
    .line 29
    new-instance v6, Lg3/a$b;

    .line 30
    .line 31
    iget v0, v0, Lg3/a;->b:I

    .line 32
    .line 33
    invoke-direct {v6, v0}, Lg3/a$b;-><init>(I)V

    .line 34
    .line 35
    .line 36
    move-object/from16 v0, p0

    .line 37
    .line 38
    move-object/from16 v1, p1

    .line 39
    .line 40
    invoke-static/range {v0 .. v6}, LZ2/D0;->b(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;ILX2/s;Lg3/a$a;Lg3/a$b;)LZ2/x0;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    move-object v3, v1

    .line 45
    move-object v1, v0

    .line 46
    iget-object v0, v7, Lg3/n;->d:LX2/s;

    .line 47
    .line 48
    invoke-static {v3, v1, v0, v2}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, v7, LX2/p;->c:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_0

    .line 62
    .line 63
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    check-cast v5, LX2/k;

    .line 68
    .line 69
    invoke-interface {v5}, LX2/k;->a()LX2/s;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    new-instance v8, LZ2/a;

    .line 74
    .line 75
    iget-object v9, v7, Lg3/n;->e:Lg3/a;

    .line 76
    .line 77
    invoke-direct {v8, v9}, LZ2/a;-><init>(Lg3/a;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {v6, v8}, LX2/s;->d(LX2/s;)LX2/s;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-interface {v5, v6}, LX2/k;->c(LX2/s;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    invoke-static {v1, v3, v2, v0}, LZ2/d1;->b(Landroid/widget/RemoteViews;LZ2/o1;LZ2/x0;Ljava/util/ArrayList;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_1
    move-object/from16 v1, p0

    .line 93
    .line 94
    move-object/from16 v3, p1

    .line 95
    .line 96
    instance-of v2, v0, LX2/l;

    .line 97
    .line 98
    const/16 v10, 0x1f

    .line 99
    .line 100
    const/4 v11, 0x0

    .line 101
    const/16 v7, 0x10

    .line 102
    .line 103
    if-eqz v2, :cond_4

    .line 104
    .line 105
    move-object v8, v0

    .line 106
    check-cast v8, LX2/l;

    .line 107
    .line 108
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 109
    .line 110
    if-lt v0, v10, :cond_3

    .line 111
    .line 112
    sget-object v0, LZ2/G0;->Button:LZ2/G0;

    .line 113
    .line 114
    iget-object v2, v8, LX2/l;->d:LX2/s;

    .line 115
    .line 116
    invoke-static {v1, v3, v0, v2}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    iget-object v3, v8, LX2/q;->a:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v4, v8, LX2/q;->b:Ll3/f;

    .line 123
    .line 124
    iget v5, v8, LX2/q;->c:I

    .line 125
    .line 126
    const/16 v6, 0x10

    .line 127
    .line 128
    iget v2, v9, LZ2/x0;->a:I

    .line 129
    .line 130
    move-object v0, v1

    .line 131
    move-object/from16 v1, p1

    .line 132
    .line 133
    invoke-static/range {v0 .. v6}, Le3/d;->a(Landroid/widget/RemoteViews;LZ2/o1;ILjava/lang/String;Ll3/f;II)V

    .line 134
    .line 135
    .line 136
    move-object v3, v1

    .line 137
    move-object v1, v0

    .line 138
    iget-object v0, v8, LX2/l;->d:LX2/s;

    .line 139
    .line 140
    iget-boolean v2, v8, LX2/l;->e:Z

    .line 141
    .line 142
    new-instance v4, LZ2/U;

    .line 143
    .line 144
    invoke-direct {v4, v2}, LZ2/U;-><init>(Z)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v0, v4}, LX2/s;->d(LX2/s;)LX2/s;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    int-to-float v2, v7

    .line 152
    invoke-static {v0, v2}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iput-object v0, v8, LX2/l;->d:LX2/s;

    .line 157
    .line 158
    sget-object v4, LZ2/c1;->a:LZ2/c1;

    .line 159
    .line 160
    invoke-interface {v0, v11, v4}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    if-nez v0, :cond_2

    .line 165
    .line 166
    iget-object v0, v8, LX2/l;->d:LX2/s;

    .line 167
    .line 168
    const/16 v4, 0x8

    .line 169
    .line 170
    int-to-float v4, v4

    .line 171
    new-instance v10, Lg3/u;

    .line 172
    .line 173
    invoke-static {v2}, Lg3/t;->e(F)Lg3/s;

    .line 174
    .line 175
    .line 176
    move-result-object v11

    .line 177
    invoke-static {v4}, Lg3/t;->e(F)Lg3/s;

    .line 178
    .line 179
    .line 180
    move-result-object v12

    .line 181
    invoke-static {v2}, Lg3/t;->e(F)Lg3/s;

    .line 182
    .line 183
    .line 184
    move-result-object v13

    .line 185
    invoke-static {v4}, Lg3/t;->e(F)Lg3/s;

    .line 186
    .line 187
    .line 188
    move-result-object v14

    .line 189
    const/16 v15, 0x9

    .line 190
    .line 191
    invoke-direct/range {v10 .. v15}, Lg3/u;-><init>(Lg3/s;Lg3/s;Lg3/s;Lg3/s;I)V

    .line 192
    .line 193
    .line 194
    invoke-interface {v0, v10}, LX2/s;->d(LX2/s;)LX2/s;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    iput-object v0, v8, LX2/l;->d:LX2/s;

    .line 199
    .line 200
    :cond_2
    iget-object v0, v8, LX2/l;->d:LX2/s;

    .line 201
    .line 202
    invoke-static {v3, v1, v0, v9}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 207
    .line 208
    const-string v1, "Buttons in Android R and below are emulated using a EmittableBox containing the text."

    .line 209
    .line 210
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw v0

    .line 214
    :cond_4
    instance-of v2, v0, Lg3/p;

    .line 215
    .line 216
    const-string v8, "setGravity"

    .line 217
    .line 218
    const/4 v12, 0x1

    .line 219
    const/16 v9, 0x50

    .line 220
    .line 221
    const/16 v13, 0x30

    .line 222
    .line 223
    const v14, 0x800005

    .line 224
    .line 225
    .line 226
    const v15, 0x800003

    .line 227
    .line 228
    .line 229
    const/4 v4, 0x2

    .line 230
    if-eqz v2, :cond_c

    .line 231
    .line 232
    move-object v11, v0

    .line 233
    check-cast v11, Lg3/p;

    .line 234
    .line 235
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 236
    .line 237
    if-lt v0, v10, :cond_5

    .line 238
    .line 239
    iget-object v0, v11, Lg3/p;->d:LX2/s;

    .line 240
    .line 241
    invoke-static {v0}, LZ2/X0;->a(LX2/s;)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_5

    .line 246
    .line 247
    sget-object v0, LZ2/G0;->RadioRow:LZ2/G0;

    .line 248
    .line 249
    :goto_1
    move-object v2, v0

    .line 250
    goto :goto_2

    .line 251
    :cond_5
    sget-object v0, LZ2/G0;->Row:LZ2/G0;

    .line 252
    .line 253
    goto :goto_1

    .line 254
    :goto_2
    iget-object v0, v11, LX2/p;->c:Ljava/util/ArrayList;

    .line 255
    .line 256
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    move v5, v4

    .line 261
    iget-object v4, v11, Lg3/p;->d:LX2/s;

    .line 262
    .line 263
    iget v6, v11, Lg3/p;->f:I

    .line 264
    .line 265
    new-instance v10, Lg3/a$b;

    .line 266
    .line 267
    invoke-direct {v10, v6}, Lg3/a$b;-><init>(I)V

    .line 268
    .line 269
    .line 270
    move v6, v5

    .line 271
    const/4 v5, 0x0

    .line 272
    move-object/from16 v34, v3

    .line 273
    .line 274
    move v3, v0

    .line 275
    move-object v0, v1

    .line 276
    move-object/from16 v1, v34

    .line 277
    .line 278
    move-object/from16 v34, v10

    .line 279
    .line 280
    move v10, v6

    .line 281
    move-object/from16 v6, v34

    .line 282
    .line 283
    invoke-static/range {v0 .. v6}, LZ2/D0;->b(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;ILX2/s;Lg3/a$a;Lg3/a$b;)LZ2/x0;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    iget v1, v11, Lg3/p;->e:I

    .line 288
    .line 289
    iget v3, v11, Lg3/p;->f:I

    .line 290
    .line 291
    if-nez v1, :cond_6

    .line 292
    .line 293
    :goto_3
    move v14, v15

    .line 294
    goto :goto_4

    .line 295
    :cond_6
    if-ne v1, v10, :cond_7

    .line 296
    .line 297
    goto :goto_4

    .line 298
    :cond_7
    if-ne v1, v12, :cond_8

    .line 299
    .line 300
    move v14, v12

    .line 301
    goto :goto_4

    .line 302
    :cond_8
    invoke-static {v1}, Lg3/a$a;->b(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    goto :goto_3

    .line 306
    :goto_4
    if-nez v3, :cond_9

    .line 307
    .line 308
    :goto_5
    move v7, v13

    .line 309
    goto :goto_6

    .line 310
    :cond_9
    if-ne v3, v10, :cond_a

    .line 311
    .line 312
    move v7, v9

    .line 313
    goto :goto_6

    .line 314
    :cond_a
    if-ne v3, v12, :cond_b

    .line 315
    .line 316
    goto :goto_6

    .line 317
    :cond_b
    invoke-static {v3}, Lg3/a$b;->b(I)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    goto :goto_5

    .line 321
    :goto_6
    or-int v1, v14, v7

    .line 322
    .line 323
    iget v3, v2, LZ2/x0;->a:I

    .line 324
    .line 325
    invoke-virtual {v0, v3, v8, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 326
    .line 327
    .line 328
    const-wide/16 v5, 0x0

    .line 329
    .line 330
    const v9, 0xefff

    .line 331
    .line 332
    .line 333
    const/4 v1, 0x0

    .line 334
    move-object v3, v2

    .line 335
    const/4 v2, 0x0

    .line 336
    move-object v4, v3

    .line 337
    const/4 v3, 0x0

    .line 338
    move-object v7, v4

    .line 339
    const/4 v4, 0x0

    .line 340
    move-object v8, v7

    .line 341
    const/4 v7, 0x0

    .line 342
    move-object v10, v8

    .line 343
    const/4 v8, 0x0

    .line 344
    move-object v12, v10

    .line 345
    move-object v10, v0

    .line 346
    move-object/from16 v0, p1

    .line 347
    .line 348
    invoke-static/range {v0 .. v9}, LZ2/o1;->a(LZ2/o1;ILjava/util/concurrent/atomic/AtomicInteger;LZ2/x0;Ljava/util/concurrent/atomic/AtomicBoolean;JILjava/lang/Integer;I)LZ2/o1;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    move-object v3, v0

    .line 353
    iget-object v0, v11, Lg3/p;->d:LX2/s;

    .line 354
    .line 355
    invoke-static {v1, v10, v0, v12}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 356
    .line 357
    .line 358
    iget-object v0, v11, LX2/p;->c:Ljava/util/ArrayList;

    .line 359
    .line 360
    invoke-static {v10, v3, v12, v0}, LZ2/d1;->b(Landroid/widget/RemoteViews;LZ2/o1;LZ2/x0;Ljava/util/ArrayList;)V

    .line 361
    .line 362
    .line 363
    iget-object v1, v11, Lg3/p;->d:LX2/s;

    .line 364
    .line 365
    invoke-static {v1}, LZ2/X0;->a(LX2/s;)Z

    .line 366
    .line 367
    .line 368
    move-result v1

    .line 369
    if-eqz v1, :cond_60

    .line 370
    .line 371
    invoke-static {v0}, LZ2/d1;->a(Ljava/util/ArrayList;)V

    .line 372
    .line 373
    .line 374
    return-void

    .line 375
    :cond_c
    move v5, v4

    .line 376
    instance-of v1, v0, Lg3/o;

    .line 377
    .line 378
    if-eqz v1, :cond_14

    .line 379
    .line 380
    move-object v11, v0

    .line 381
    check-cast v11, Lg3/o;

    .line 382
    .line 383
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 384
    .line 385
    if-lt v0, v10, :cond_d

    .line 386
    .line 387
    iget-object v0, v11, Lg3/o;->d:LX2/s;

    .line 388
    .line 389
    invoke-static {v0}, LZ2/X0;->a(LX2/s;)Z

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    if-eqz v0, :cond_d

    .line 394
    .line 395
    sget-object v0, LZ2/G0;->RadioColumn:LZ2/G0;

    .line 396
    .line 397
    :goto_7
    move-object v2, v0

    .line 398
    goto :goto_8

    .line 399
    :cond_d
    sget-object v0, LZ2/G0;->Column:LZ2/G0;

    .line 400
    .line 401
    goto :goto_7

    .line 402
    :goto_8
    iget-object v0, v11, LX2/p;->c:Ljava/util/ArrayList;

    .line 403
    .line 404
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    iget-object v4, v11, Lg3/o;->d:LX2/s;

    .line 409
    .line 410
    iget v1, v11, Lg3/o;->f:I

    .line 411
    .line 412
    move v6, v5

    .line 413
    new-instance v5, Lg3/a$a;

    .line 414
    .line 415
    invoke-direct {v5, v1}, Lg3/a$a;-><init>(I)V

    .line 416
    .line 417
    .line 418
    move v10, v6

    .line 419
    const/4 v6, 0x0

    .line 420
    move-object v1, v3

    .line 421
    move v3, v0

    .line 422
    move-object/from16 v0, p0

    .line 423
    .line 424
    invoke-static/range {v0 .. v6}, LZ2/D0;->b(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;ILX2/s;Lg3/a$a;Lg3/a$b;)LZ2/x0;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    iget v1, v11, Lg3/o;->f:I

    .line 429
    .line 430
    iget v3, v11, Lg3/o;->e:I

    .line 431
    .line 432
    if-nez v1, :cond_e

    .line 433
    .line 434
    :goto_9
    move v14, v15

    .line 435
    goto :goto_a

    .line 436
    :cond_e
    if-ne v1, v10, :cond_f

    .line 437
    .line 438
    goto :goto_a

    .line 439
    :cond_f
    if-ne v1, v12, :cond_10

    .line 440
    .line 441
    move v14, v12

    .line 442
    goto :goto_a

    .line 443
    :cond_10
    invoke-static {v1}, Lg3/a$a;->b(I)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    goto :goto_9

    .line 447
    :goto_a
    if-nez v3, :cond_11

    .line 448
    .line 449
    :goto_b
    move v7, v13

    .line 450
    goto :goto_c

    .line 451
    :cond_11
    if-ne v3, v10, :cond_12

    .line 452
    .line 453
    move v7, v9

    .line 454
    goto :goto_c

    .line 455
    :cond_12
    if-ne v3, v12, :cond_13

    .line 456
    .line 457
    goto :goto_c

    .line 458
    :cond_13
    invoke-static {v3}, Lg3/a$b;->b(I)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    goto :goto_b

    .line 462
    :goto_c
    or-int v1, v14, v7

    .line 463
    .line 464
    iget v3, v2, LZ2/x0;->a:I

    .line 465
    .line 466
    invoke-virtual {v0, v3, v8, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 467
    .line 468
    .line 469
    const-wide/16 v5, 0x0

    .line 470
    .line 471
    const v9, 0xefff

    .line 472
    .line 473
    .line 474
    const/4 v1, 0x0

    .line 475
    move-object v3, v2

    .line 476
    const/4 v2, 0x0

    .line 477
    move-object v4, v3

    .line 478
    const/4 v3, 0x0

    .line 479
    move-object v7, v4

    .line 480
    const/4 v4, 0x0

    .line 481
    move-object v8, v7

    .line 482
    const/4 v7, 0x0

    .line 483
    move-object v10, v8

    .line 484
    const/4 v8, 0x0

    .line 485
    move-object v13, v0

    .line 486
    move-object/from16 v0, p1

    .line 487
    .line 488
    invoke-static/range {v0 .. v9}, LZ2/o1;->a(LZ2/o1;ILjava/util/concurrent/atomic/AtomicInteger;LZ2/x0;Ljava/util/concurrent/atomic/AtomicBoolean;JILjava/lang/Integer;I)LZ2/o1;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    move-object v3, v0

    .line 493
    iget-object v0, v11, Lg3/o;->d:LX2/s;

    .line 494
    .line 495
    invoke-static {v1, v13, v0, v10}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 496
    .line 497
    .line 498
    iget-object v0, v11, LX2/p;->c:Ljava/util/ArrayList;

    .line 499
    .line 500
    invoke-static {v13, v3, v10, v0}, LZ2/d1;->b(Landroid/widget/RemoteViews;LZ2/o1;LZ2/x0;Ljava/util/ArrayList;)V

    .line 501
    .line 502
    .line 503
    iget-object v1, v11, Lg3/o;->d:LX2/s;

    .line 504
    .line 505
    invoke-static {v1}, LZ2/X0;->a(LX2/s;)Z

    .line 506
    .line 507
    .line 508
    move-result v1

    .line 509
    if-eqz v1, :cond_60

    .line 510
    .line 511
    invoke-static {v0}, LZ2/d1;->a(Ljava/util/ArrayList;)V

    .line 512
    .line 513
    .line 514
    return-void

    .line 515
    :cond_14
    move-object/from16 v13, p0

    .line 516
    .line 517
    instance-of v1, v0, Ll3/a;

    .line 518
    .line 519
    if-eqz v1, :cond_15

    .line 520
    .line 521
    move-object v7, v0

    .line 522
    check-cast v7, Ll3/a;

    .line 523
    .line 524
    sget-object v0, LZ2/G0;->Text:LZ2/G0;

    .line 525
    .line 526
    iget-object v1, v7, Ll3/a;->d:LX2/s;

    .line 527
    .line 528
    invoke-static {v13, v3, v0, v1}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 529
    .line 530
    .line 531
    move-result-object v8

    .line 532
    iget-object v3, v7, LX2/q;->a:Ljava/lang/String;

    .line 533
    .line 534
    iget-object v4, v7, LX2/q;->b:Ll3/f;

    .line 535
    .line 536
    iget v5, v7, LX2/q;->c:I

    .line 537
    .line 538
    const/16 v6, 0x30

    .line 539
    .line 540
    iget v2, v8, LZ2/x0;->a:I

    .line 541
    .line 542
    move-object/from16 v1, p1

    .line 543
    .line 544
    move-object v0, v13

    .line 545
    invoke-static/range {v0 .. v6}, Le3/d;->a(Landroid/widget/RemoteViews;LZ2/o1;ILjava/lang/String;Ll3/f;II)V

    .line 546
    .line 547
    .line 548
    iget-object v0, v7, Ll3/a;->d:LX2/s;

    .line 549
    .line 550
    invoke-static {v1, v13, v0, v8}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 551
    .line 552
    .line 553
    return-void

    .line 554
    :cond_15
    move-object v1, v3

    .line 555
    instance-of v2, v0, Lb3/c;

    .line 556
    .line 557
    sget-object v3, Lg3/a;->e:Lg3/a;

    .line 558
    .line 559
    if-eqz v2, :cond_17

    .line 560
    .line 561
    check-cast v0, Lb3/c;

    .line 562
    .line 563
    iget-object v2, v0, LX2/p;->c:Ljava/util/ArrayList;

    .line 564
    .line 565
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 566
    .line 567
    .line 568
    move-result v2

    .line 569
    if-ne v2, v12, :cond_16

    .line 570
    .line 571
    iget-object v2, v0, LX2/o;->d:Lg3/a;

    .line 572
    .line 573
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    move-result v2

    .line 577
    if-eqz v2, :cond_16

    .line 578
    .line 579
    iget-object v0, v0, LX2/p;->c:Ljava/util/ArrayList;

    .line 580
    .line 581
    invoke-static {v0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v0

    .line 585
    check-cast v0, LX2/k;

    .line 586
    .line 587
    invoke-static {v13, v1, v0}, LZ2/d1;->d(Landroid/widget/RemoteViews;LZ2/o1;LX2/k;)V

    .line 588
    .line 589
    .line 590
    return-void

    .line 591
    :cond_16
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 592
    .line 593
    const-string v1, "Lazy list items can only have a single child align at the center start of the view. The normalization of the composition tree failed."

    .line 594
    .line 595
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    throw v0

    .line 599
    :cond_17
    instance-of v2, v0, Lb3/a;

    .line 600
    .line 601
    const/high16 v15, 0x100000

    .line 602
    .line 603
    const/4 v4, 0x0

    .line 604
    iget-wide v6, v1, LZ2/o1;->j:J

    .line 605
    .line 606
    iget-object v8, v1, LZ2/o1;->d:LZ2/z0;

    .line 607
    .line 608
    iget-boolean v9, v1, LZ2/o1;->f:Z

    .line 609
    .line 610
    iget-object v5, v1, LZ2/o1;->a:Landroid/content/Context;

    .line 611
    .line 612
    const-string v10, "Glance does not support nested list views."

    .line 613
    .line 614
    const v14, 0xb000008

    .line 615
    .line 616
    .line 617
    if-eqz v2, :cond_1f

    .line 618
    .line 619
    check-cast v0, Lb3/a;

    .line 620
    .line 621
    sget-object v2, LZ2/G0;->List:LZ2/G0;

    .line 622
    .line 623
    iget-object v3, v0, Lb3/b;->d:LX2/s;

    .line 624
    .line 625
    invoke-static {v13, v1, v2, v3}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 626
    .line 627
    .line 628
    move-result-object v2

    .line 629
    if-nez v9, :cond_1e

    .line 630
    .line 631
    new-instance v3, Landroid/content/Intent;

    .line 632
    .line 633
    invoke-direct {v3}, Landroid/content/Intent;-><init>()V

    .line 634
    .line 635
    .line 636
    invoke-static {v5, v4, v3, v14, v11}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 637
    .line 638
    .line 639
    move-result-object v3

    .line 640
    move-wide v5, v6

    .line 641
    iget v7, v2, LZ2/x0;->a:I

    .line 642
    .line 643
    invoke-virtual {v13, v7, v3}, Landroid/widget/RemoteViews;->setPendingIntentTemplate(ILandroid/app/PendingIntent;)V

    .line 644
    .line 645
    .line 646
    new-instance v10, Ljava/util/ArrayList;

    .line 647
    .line 648
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 649
    .line 650
    .line 651
    new-instance v14, Ljava/util/ArrayList;

    .line 652
    .line 653
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 654
    .line 655
    .line 656
    move v3, v4

    .line 657
    const/4 v4, 0x0

    .line 658
    const v9, 0xfbdf

    .line 659
    .line 660
    .line 661
    const/4 v1, 0x0

    .line 662
    move-object/from16 v16, v2

    .line 663
    .line 664
    const/4 v2, 0x0

    .line 665
    move/from16 v17, v3

    .line 666
    .line 667
    const/4 v3, 0x0

    .line 668
    move-wide/from16 v18, v5

    .line 669
    .line 670
    const-wide/16 v5, 0x0

    .line 671
    .line 672
    move-object/from16 v20, v8

    .line 673
    .line 674
    const/4 v8, 0x0

    .line 675
    move-object v12, v0

    .line 676
    move-object/from16 v21, v11

    .line 677
    .line 678
    move-object/from16 v22, v16

    .line 679
    .line 680
    move-object/from16 v11, v20

    .line 681
    .line 682
    move-object/from16 v0, p1

    .line 683
    .line 684
    invoke-static/range {v0 .. v9}, LZ2/o1;->a(LZ2/o1;ILjava/util/concurrent/atomic/AtomicInteger;LZ2/x0;Ljava/util/concurrent/atomic/AtomicBoolean;JILjava/lang/Integer;I)LZ2/o1;

    .line 685
    .line 686
    .line 687
    move-result-object v23

    .line 688
    move-object v1, v0

    .line 689
    iget-object v0, v12, LX2/p;->c:Ljava/util/ArrayList;

    .line 690
    .line 691
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 692
    .line 693
    .line 694
    move-result-object v0

    .line 695
    const/4 v4, 0x0

    .line 696
    const/16 v30, 0x0

    .line 697
    .line 698
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 699
    .line 700
    .line 701
    move-result v2

    .line 702
    if-eqz v2, :cond_1b

    .line 703
    .line 704
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 705
    .line 706
    .line 707
    move-result-object v2

    .line 708
    add-int/lit8 v3, v30, 0x1

    .line 709
    .line 710
    if-ltz v30, :cond_1a

    .line 711
    .line 712
    check-cast v2, LX2/k;

    .line 713
    .line 714
    const-string v5, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyListItem"

    .line 715
    .line 716
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    move-object v5, v2

    .line 720
    check-cast v5, Lb3/c;

    .line 721
    .line 722
    iget-wide v5, v5, Lb3/c;->f:J

    .line 723
    .line 724
    new-instance v8, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 725
    .line 726
    invoke-direct {v8, v15}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 727
    .line 728
    .line 729
    const/16 v27, 0x0

    .line 730
    .line 731
    const v32, 0xfbbf

    .line 732
    .line 733
    .line 734
    const/16 v24, 0x0

    .line 735
    .line 736
    const/16 v26, 0x0

    .line 737
    .line 738
    const-wide/16 v28, 0x0

    .line 739
    .line 740
    const/16 v31, 0x0

    .line 741
    .line 742
    move-object/from16 v25, v8

    .line 743
    .line 744
    invoke-static/range {v23 .. v32}, LZ2/o1;->a(LZ2/o1;ILjava/util/concurrent/atomic/AtomicInteger;LZ2/x0;Ljava/util/concurrent/atomic/AtomicBoolean;JILjava/lang/Integer;I)LZ2/o1;

    .line 745
    .line 746
    .line 747
    move-result-object v8

    .line 748
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 749
    .line 750
    .line 751
    move-result-object v9

    .line 752
    invoke-virtual {v11, v2}, LZ2/z0;->a(LX2/k;)I

    .line 753
    .line 754
    .line 755
    move-result v2

    .line 756
    invoke-static {v8, v9, v2}, LZ2/d1;->e(LZ2/o1;Ljava/util/List;I)Landroid/widget/RemoteViews;

    .line 757
    .line 758
    .line 759
    move-result-object v2

    .line 760
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 761
    .line 762
    .line 763
    move-result-object v8

    .line 764
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 765
    .line 766
    .line 767
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 768
    .line 769
    .line 770
    if-nez v4, :cond_19

    .line 771
    .line 772
    const-wide/high16 v8, -0x4000000000000000L    # -2.0

    .line 773
    .line 774
    cmp-long v2, v5, v8

    .line 775
    .line 776
    if-lez v2, :cond_18

    .line 777
    .line 778
    goto :goto_e

    .line 779
    :cond_18
    const/4 v4, 0x0

    .line 780
    goto :goto_f

    .line 781
    :cond_19
    :goto_e
    const/4 v4, 0x1

    .line 782
    :goto_f
    move/from16 v30, v3

    .line 783
    .line 784
    goto :goto_d

    .line 785
    :cond_1a
    invoke-static {}, Lbi/o;->z()V

    .line 786
    .line 787
    .line 788
    throw v21

    .line 789
    :cond_1b
    sget v0, LZ2/D0;->c:I

    .line 790
    .line 791
    const/4 v2, 0x1

    .line 792
    if-ge v0, v2, :cond_1d

    .line 793
    .line 794
    new-instance v0, Ljava/util/ArrayList;

    .line 795
    .line 796
    const/16 v2, 0xa

    .line 797
    .line 798
    invoke-static {v14, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 799
    .line 800
    .line 801
    move-result v2

    .line 802
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 803
    .line 804
    .line 805
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 806
    .line 807
    .line 808
    move-result-object v2

    .line 809
    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 810
    .line 811
    .line 812
    move-result v3

    .line 813
    if-eqz v3, :cond_1c

    .line 814
    .line 815
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 816
    .line 817
    .line 818
    move-result-object v3

    .line 819
    check-cast v3, Landroid/widget/RemoteViews;

    .line 820
    .line 821
    invoke-virtual {v3}, Landroid/widget/RemoteViews;->getLayoutId()I

    .line 822
    .line 823
    .line 824
    move-result v3

    .line 825
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 826
    .line 827
    .line 828
    move-result-object v3

    .line 829
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 830
    .line 831
    .line 832
    goto :goto_10

    .line 833
    :cond_1c
    invoke-static {v0}, Lbi/v;->U(Ljava/lang/Iterable;)Ljava/util/List;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    check-cast v0, Ljava/util/Collection;

    .line 838
    .line 839
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 840
    .line 841
    .line 842
    move-result v0

    .line 843
    :cond_1d
    new-instance v2, LZ2/Y0;

    .line 844
    .line 845
    invoke-static {v10}, Lbi/v;->N0(Ljava/util/Collection;)[J

    .line 846
    .line 847
    .line 848
    move-result-object v3

    .line 849
    const/4 v5, 0x0

    .line 850
    new-array v5, v5, [Landroid/widget/RemoteViews;

    .line 851
    .line 852
    invoke-interface {v14, v5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 853
    .line 854
    .line 855
    move-result-object v5

    .line 856
    check-cast v5, [Landroid/widget/RemoteViews;

    .line 857
    .line 858
    const/4 v6, 0x1

    .line 859
    invoke-static {v0, v6}, Ljava/lang/Math;->max(II)I

    .line 860
    .line 861
    .line 862
    move-result v0

    .line 863
    invoke-direct {v2, v3, v5, v4, v0}, LZ2/Y0;-><init>([J[Landroid/widget/RemoteViews;ZI)V

    .line 864
    .line 865
    .line 866
    invoke-static/range {v18 .. v19}, LZ2/d1;->c(J)Ljava/lang/String;

    .line 867
    .line 868
    .line 869
    move-result-object v0

    .line 870
    invoke-static {v13, v1, v7, v0, v2}, LZ2/u0;->a(Landroid/widget/RemoteViews;LZ2/o1;ILjava/lang/String;LZ2/Y0;)V

    .line 871
    .line 872
    .line 873
    iget-object v0, v12, Lb3/b;->d:LX2/s;

    .line 874
    .line 875
    move-object/from16 v2, v22

    .line 876
    .line 877
    invoke-static {v1, v13, v0, v2}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 878
    .line 879
    .line 880
    return-void

    .line 881
    :cond_1e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 882
    .line 883
    invoke-direct {v0, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 884
    .line 885
    .line 886
    throw v0

    .line 887
    :cond_1f
    move-wide/from16 v18, v6

    .line 888
    .line 889
    move-object/from16 v21, v11

    .line 890
    .line 891
    move-object v11, v8

    .line 892
    instance-of v2, v0, LZ2/L;

    .line 893
    .line 894
    if-eqz v2, :cond_28

    .line 895
    .line 896
    check-cast v0, LZ2/L;

    .line 897
    .line 898
    iget-object v2, v0, LX2/p;->c:Ljava/util/ArrayList;

    .line 899
    .line 900
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 901
    .line 902
    .line 903
    move-result v2

    .line 904
    const-string v3, "remoteViews"

    .line 905
    .line 906
    if-eqz v2, :cond_21

    .line 907
    .line 908
    iget-object v2, v0, LZ2/L;->f:Landroid/widget/RemoteViews;

    .line 909
    .line 910
    if-eqz v2, :cond_20

    .line 911
    .line 912
    goto :goto_13

    .line 913
    :cond_20
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 914
    .line 915
    .line 916
    throw v21

    .line 917
    :cond_21
    iget v2, v0, LZ2/L;->e:I

    .line 918
    .line 919
    const/4 v4, -0x1

    .line 920
    if-eq v2, v4, :cond_27

    .line 921
    .line 922
    iget-object v2, v0, LZ2/L;->f:Landroid/widget/RemoteViews;

    .line 923
    .line 924
    if-eqz v2, :cond_26

    .line 925
    .line 926
    new-instance v3, Landroid/widget/RemoteViews;

    .line 927
    .line 928
    invoke-direct {v3, v2}, Landroid/widget/RemoteViews;-><init>(Landroid/widget/RemoteViews;)V

    .line 929
    .line 930
    .line 931
    iget v2, v0, LZ2/L;->e:I

    .line 932
    .line 933
    invoke-virtual {v3, v2}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 934
    .line 935
    .line 936
    iget-object v2, v0, LX2/p;->c:Ljava/util/ArrayList;

    .line 937
    .line 938
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 939
    .line 940
    .line 941
    move-result-object v2

    .line 942
    const/4 v4, 0x0

    .line 943
    :goto_11
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 944
    .line 945
    .line 946
    move-result v5

    .line 947
    if-eqz v5, :cond_24

    .line 948
    .line 949
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 950
    .line 951
    .line 952
    move-result-object v5

    .line 953
    add-int/lit8 v6, v4, 0x1

    .line 954
    .line 955
    if-ltz v4, :cond_23

    .line 956
    .line 957
    check-cast v5, LX2/k;

    .line 958
    .line 959
    invoke-interface {v5}, LX2/k;->a()LX2/s;

    .line 960
    .line 961
    .line 962
    move-result-object v7

    .line 963
    invoke-static {v1, v7, v4}, LZ2/D0;->a(LZ2/o1;LX2/s;I)LZ2/Z0;

    .line 964
    .line 965
    .line 966
    move-result-object v7

    .line 967
    invoke-virtual {v1, v7}, LZ2/o1;->c(LZ2/Z0;)LZ2/o1;

    .line 968
    .line 969
    .line 970
    move-result-object v8

    .line 971
    iget-object v7, v7, LZ2/Z0;->a:Landroid/widget/RemoteViews;

    .line 972
    .line 973
    invoke-static {v7, v8, v5}, LZ2/d1;->d(Landroid/widget/RemoteViews;LZ2/o1;LX2/k;)V

    .line 974
    .line 975
    .line 976
    iget v5, v0, LZ2/L;->e:I

    .line 977
    .line 978
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 979
    .line 980
    const/16 v9, 0x1f

    .line 981
    .line 982
    if-lt v8, v9, :cond_22

    .line 983
    .line 984
    invoke-static {v3, v5, v7, v4}, LZ2/b1;->a(Landroid/widget/RemoteViews;ILandroid/widget/RemoteViews;I)V

    .line 985
    .line 986
    .line 987
    goto :goto_12

    .line 988
    :cond_22
    invoke-virtual {v3, v5, v7}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 989
    .line 990
    .line 991
    :goto_12
    move v4, v6

    .line 992
    goto :goto_11

    .line 993
    :cond_23
    invoke-static {}, Lbi/o;->z()V

    .line 994
    .line 995
    .line 996
    throw v21

    .line 997
    :cond_24
    move-object v2, v3

    .line 998
    :goto_13
    sget-object v3, LZ2/G0;->Frame:LZ2/G0;

    .line 999
    .line 1000
    iget-object v4, v0, LZ2/L;->d:LX2/s;

    .line 1001
    .line 1002
    invoke-static {v13, v1, v3, v4}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v3

    .line 1006
    iget-object v0, v0, LZ2/L;->d:LX2/s;

    .line 1007
    .line 1008
    invoke-static {v1, v13, v0, v3}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 1009
    .line 1010
    .line 1011
    iget v0, v3, LZ2/x0;->a:I

    .line 1012
    .line 1013
    invoke-virtual {v13, v0}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 1014
    .line 1015
    .line 1016
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1017
    .line 1018
    const/16 v9, 0x1f

    .line 1019
    .line 1020
    if-lt v1, v9, :cond_25

    .line 1021
    .line 1022
    const/4 v3, 0x0

    .line 1023
    invoke-static {v13, v0, v2, v3}, LZ2/b1;->a(Landroid/widget/RemoteViews;ILandroid/widget/RemoteViews;I)V

    .line 1024
    .line 1025
    .line 1026
    return-void

    .line 1027
    :cond_25
    invoke-virtual {v13, v0, v2}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 1028
    .line 1029
    .line 1030
    return-void

    .line 1031
    :cond_26
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1032
    .line 1033
    .line 1034
    throw v21

    .line 1035
    :cond_27
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1036
    .line 1037
    const-string v1, "To add children to an `AndroidRemoteViews`, its `containerViewId` must be set."

    .line 1038
    .line 1039
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1040
    .line 1041
    .line 1042
    throw v0

    .line 1043
    :cond_28
    instance-of v2, v0, LZ2/M;

    .line 1044
    .line 1045
    const-string v4, "setEnabled"

    .line 1046
    .line 1047
    const/16 v6, 0xc

    .line 1048
    .line 1049
    if-eqz v2, :cond_2b

    .line 1050
    .line 1051
    check-cast v0, LZ2/M;

    .line 1052
    .line 1053
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1054
    .line 1055
    const/16 v9, 0x1f

    .line 1056
    .line 1057
    if-lt v2, v9, :cond_29

    .line 1058
    .line 1059
    sget-object v3, LZ2/G0;->CheckBox:LZ2/G0;

    .line 1060
    .line 1061
    goto :goto_14

    .line 1062
    :cond_29
    sget-object v3, LZ2/G0;->CheckBoxBackport:LZ2/G0;

    .line 1063
    .line 1064
    :goto_14
    iget-object v0, v0, LZ2/M;->d:LX2/s;

    .line 1065
    .line 1066
    invoke-static {v13, v1, v3, v0}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 1067
    .line 1068
    .line 1069
    if-lt v2, v9, :cond_2a

    .line 1070
    .line 1071
    const v0, 0x7f0a01ec

    .line 1072
    .line 1073
    .line 1074
    const/4 v3, 0x0

    .line 1075
    invoke-static {v13, v1, v0, v3, v6}, LRe/M;->f(Landroid/widget/RemoteViews;LZ2/o1;III)I

    .line 1076
    .line 1077
    .line 1078
    move-result v0

    .line 1079
    invoke-static {v13, v0}, Le3/a;->a(Landroid/widget/RemoteViews;I)V

    .line 1080
    .line 1081
    .line 1082
    throw v21

    .line 1083
    :cond_2a
    const/4 v3, 0x0

    .line 1084
    const v0, 0x7f0a01ed

    .line 1085
    .line 1086
    .line 1087
    invoke-static {v13, v1, v0, v3, v6}, LRe/M;->f(Landroid/widget/RemoteViews;LZ2/o1;III)I

    .line 1088
    .line 1089
    .line 1090
    move-result v0

    .line 1091
    const v2, 0x7f0a01ee

    .line 1092
    .line 1093
    .line 1094
    invoke-static {v13, v1, v2, v3, v6}, LRe/M;->f(Landroid/widget/RemoteViews;LZ2/o1;III)I

    .line 1095
    .line 1096
    .line 1097
    invoke-virtual {v13, v0, v4, v3}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1098
    .line 1099
    .line 1100
    throw v21

    .line 1101
    :cond_2b
    instance-of v2, v0, Lg3/q;

    .line 1102
    .line 1103
    if-eqz v2, :cond_2c

    .line 1104
    .line 1105
    check-cast v0, Lg3/q;

    .line 1106
    .line 1107
    sget-object v2, LZ2/G0;->Frame:LZ2/G0;

    .line 1108
    .line 1109
    iget-object v3, v0, Lg3/q;->a:LX2/s;

    .line 1110
    .line 1111
    invoke-static {v13, v1, v2, v3}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 1112
    .line 1113
    .line 1114
    move-result-object v2

    .line 1115
    iget-object v0, v0, Lg3/q;->a:LX2/s;

    .line 1116
    .line 1117
    invoke-static {v1, v13, v0, v2}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 1118
    .line 1119
    .line 1120
    return-void

    .line 1121
    :cond_2c
    instance-of v2, v0, LZ2/T;

    .line 1122
    .line 1123
    if-eqz v2, :cond_2f

    .line 1124
    .line 1125
    check-cast v0, LZ2/T;

    .line 1126
    .line 1127
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1128
    .line 1129
    const/16 v9, 0x1f

    .line 1130
    .line 1131
    if-lt v2, v9, :cond_2d

    .line 1132
    .line 1133
    sget-object v3, LZ2/G0;->Swtch:LZ2/G0;

    .line 1134
    .line 1135
    goto :goto_15

    .line 1136
    :cond_2d
    sget-object v3, LZ2/G0;->SwtchBackport:LZ2/G0;

    .line 1137
    .line 1138
    :goto_15
    iget-object v0, v0, LZ2/T;->d:LX2/s;

    .line 1139
    .line 1140
    invoke-static {v13, v1, v3, v0}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v0

    .line 1144
    if-lt v2, v9, :cond_2e

    .line 1145
    .line 1146
    iget v0, v0, LZ2/x0;->a:I

    .line 1147
    .line 1148
    invoke-static {v13, v0}, Le3/a;->a(Landroid/widget/RemoteViews;I)V

    .line 1149
    .line 1150
    .line 1151
    throw v21

    .line 1152
    :cond_2e
    const v0, 0x7f0a0a8a

    .line 1153
    .line 1154
    .line 1155
    const/4 v3, 0x0

    .line 1156
    invoke-static {v13, v1, v0, v3, v6}, LRe/M;->f(Landroid/widget/RemoteViews;LZ2/o1;III)I

    .line 1157
    .line 1158
    .line 1159
    const v0, 0x7f0a0a8b

    .line 1160
    .line 1161
    .line 1162
    invoke-static {v13, v1, v0, v3, v6}, LRe/M;->f(Landroid/widget/RemoteViews;LZ2/o1;III)I

    .line 1163
    .line 1164
    .line 1165
    move-result v0

    .line 1166
    const v2, 0x7f0a0a8c

    .line 1167
    .line 1168
    .line 1169
    invoke-static {v13, v1, v2, v3, v6}, LRe/M;->f(Landroid/widget/RemoteViews;LZ2/o1;III)I

    .line 1170
    .line 1171
    .line 1172
    move-result v1

    .line 1173
    invoke-virtual {v13, v0, v4, v3}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1174
    .line 1175
    .line 1176
    invoke-virtual {v13, v1, v4, v3}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1177
    .line 1178
    .line 1179
    throw v21

    .line 1180
    :cond_2f
    instance-of v2, v0, LX2/n;

    .line 1181
    .line 1182
    const/4 v7, 0x0

    .line 1183
    if-eqz v2, :cond_46

    .line 1184
    .line 1185
    check-cast v0, LX2/n;

    .line 1186
    .line 1187
    invoke-static {v0}, LX2/D;->c(LX2/n;)Z

    .line 1188
    .line 1189
    .line 1190
    move-result v2

    .line 1191
    iget v3, v0, LX2/n;->e:I

    .line 1192
    .line 1193
    if-nez v3, :cond_31

    .line 1194
    .line 1195
    if-eqz v2, :cond_30

    .line 1196
    .line 1197
    sget-object v2, LZ2/G0;->ImageCropDecorative:LZ2/G0;

    .line 1198
    .line 1199
    goto :goto_16

    .line 1200
    :cond_30
    sget-object v2, LZ2/G0;->ImageCrop:LZ2/G0;

    .line 1201
    .line 1202
    goto :goto_16

    .line 1203
    :cond_31
    const/4 v6, 0x1

    .line 1204
    if-ne v3, v6, :cond_33

    .line 1205
    .line 1206
    if-eqz v2, :cond_32

    .line 1207
    .line 1208
    sget-object v2, LZ2/G0;->ImageFitDecorative:LZ2/G0;

    .line 1209
    .line 1210
    goto :goto_16

    .line 1211
    :cond_32
    sget-object v2, LZ2/G0;->ImageFit:LZ2/G0;

    .line 1212
    .line 1213
    goto :goto_16

    .line 1214
    :cond_33
    const/4 v10, 0x2

    .line 1215
    if-ne v3, v10, :cond_35

    .line 1216
    .line 1217
    if-eqz v2, :cond_34

    .line 1218
    .line 1219
    sget-object v2, LZ2/G0;->ImageFillBoundsDecorative:LZ2/G0;

    .line 1220
    .line 1221
    goto :goto_16

    .line 1222
    :cond_34
    sget-object v2, LZ2/G0;->ImageFillBounds:LZ2/G0;

    .line 1223
    .line 1224
    goto :goto_16

    .line 1225
    :cond_35
    invoke-static {v3}, Lg3/m;->a(I)Ljava/lang/String;

    .line 1226
    .line 1227
    .line 1228
    sget-object v2, LZ2/G0;->ImageFit:LZ2/G0;

    .line 1229
    .line 1230
    :goto_16
    iget-object v3, v0, LX2/n;->a:LX2/s;

    .line 1231
    .line 1232
    invoke-static {v13, v1, v2, v3}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v2

    .line 1236
    iget-object v3, v0, LX2/n;->b:LX2/E;

    .line 1237
    .line 1238
    instance-of v4, v3, LX2/a;

    .line 1239
    .line 1240
    iget v6, v2, LZ2/x0;->a:I

    .line 1241
    .line 1242
    if-eqz v4, :cond_36

    .line 1243
    .line 1244
    check-cast v3, LX2/a;

    .line 1245
    .line 1246
    iget v3, v3, LX2/a;->a:I

    .line 1247
    .line 1248
    invoke-virtual {v13, v6, v3}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 1249
    .line 1250
    .line 1251
    goto :goto_17

    .line 1252
    :cond_36
    instance-of v4, v3, LX2/e;

    .line 1253
    .line 1254
    if-eqz v4, :cond_37

    .line 1255
    .line 1256
    check-cast v3, LX2/e;

    .line 1257
    .line 1258
    iget-object v3, v3, LX2/e;->a:Landroid/graphics/Bitmap;

    .line 1259
    .line 1260
    invoke-virtual {v13, v6, v3}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 1261
    .line 1262
    .line 1263
    goto :goto_17

    .line 1264
    :cond_37
    instance-of v4, v3, LZ2/p1;

    .line 1265
    .line 1266
    if-eqz v4, :cond_38

    .line 1267
    .line 1268
    check-cast v3, LZ2/p1;

    .line 1269
    .line 1270
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1271
    .line 1272
    .line 1273
    move-object/from16 v4, v21

    .line 1274
    .line 1275
    invoke-virtual {v13, v6, v4}, Landroid/widget/RemoteViews;->setImageViewUri(ILandroid/net/Uri;)V

    .line 1276
    .line 1277
    .line 1278
    goto :goto_17

    .line 1279
    :cond_38
    move-object/from16 v4, v21

    .line 1280
    .line 1281
    instance-of v8, v3, LX2/v;

    .line 1282
    .line 1283
    if-eqz v8, :cond_45

    .line 1284
    .line 1285
    check-cast v3, LX2/v;

    .line 1286
    .line 1287
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1288
    .line 1289
    .line 1290
    invoke-virtual {v13, v6, v4}, Landroid/widget/RemoteViews;->setImageViewIcon(ILandroid/graphics/drawable/Icon;)V

    .line 1291
    .line 1292
    .line 1293
    :goto_17
    iget-object v3, v0, LX2/n;->c:LX2/g;

    .line 1294
    .line 1295
    const-string v4, "setImageAlpha"

    .line 1296
    .line 1297
    if-eqz v3, :cond_3f

    .line 1298
    .line 1299
    instance-of v8, v3, LX2/F;

    .line 1300
    .line 1301
    const-string v9, "setColorFilter"

    .line 1302
    .line 1303
    if-eqz v8, :cond_3c

    .line 1304
    .line 1305
    check-cast v3, LX2/F;

    .line 1306
    .line 1307
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1308
    .line 1309
    iget-object v3, v3, LX2/F;->a:Lm3/a;

    .line 1310
    .line 1311
    const/16 v10, 0x1f

    .line 1312
    .line 1313
    if-lt v8, v10, :cond_3b

    .line 1314
    .line 1315
    instance-of v8, v3, Lf3/c;

    .line 1316
    .line 1317
    if-eqz v8, :cond_39

    .line 1318
    .line 1319
    check-cast v3, Lf3/c;

    .line 1320
    .line 1321
    iget-wide v10, v3, Lf3/c;->a:J

    .line 1322
    .line 1323
    invoke-static {v10, v11}, LF3/m;->L(J)I

    .line 1324
    .line 1325
    .line 1326
    move-result v5

    .line 1327
    iget-wide v10, v3, Lf3/c;->b:J

    .line 1328
    .line 1329
    invoke-static {v10, v11}, LF3/m;->L(J)I

    .line 1330
    .line 1331
    .line 1332
    move-result v3

    .line 1333
    invoke-static {v13, v6, v9, v5, v3}, LB2/d;->f(Landroid/widget/RemoteViews;ILjava/lang/String;II)V

    .line 1334
    .line 1335
    .line 1336
    goto :goto_18

    .line 1337
    :cond_39
    instance-of v8, v3, Lm3/d;

    .line 1338
    .line 1339
    if-eqz v8, :cond_3a

    .line 1340
    .line 1341
    check-cast v3, Lm3/d;

    .line 1342
    .line 1343
    iget v3, v3, Lm3/d;->a:I

    .line 1344
    .line 1345
    invoke-static {v13, v6, v9, v3}, LB2/d;->d(Landroid/widget/RemoteViews;ILjava/lang/String;I)V

    .line 1346
    .line 1347
    .line 1348
    goto :goto_18

    .line 1349
    :cond_3a
    invoke-interface {v3, v5}, Lm3/a;->a(Landroid/content/Context;)J

    .line 1350
    .line 1351
    .line 1352
    move-result-wide v10

    .line 1353
    invoke-static {v10, v11}, LF3/m;->L(J)I

    .line 1354
    .line 1355
    .line 1356
    move-result v3

    .line 1357
    invoke-virtual {v13, v6, v9, v3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 1358
    .line 1359
    .line 1360
    goto :goto_18

    .line 1361
    :cond_3b
    invoke-interface {v3, v5}, Lm3/a;->a(Landroid/content/Context;)J

    .line 1362
    .line 1363
    .line 1364
    move-result-wide v10

    .line 1365
    invoke-static {v10, v11}, LF3/m;->L(J)I

    .line 1366
    .line 1367
    .line 1368
    move-result v3

    .line 1369
    invoke-virtual {v13, v6, v9, v3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 1370
    .line 1371
    .line 1372
    goto :goto_18

    .line 1373
    :cond_3c
    instance-of v8, v3, LZ2/m1;

    .line 1374
    .line 1375
    if-eqz v8, :cond_3e

    .line 1376
    .line 1377
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1378
    .line 1379
    const/16 v10, 0x1e

    .line 1380
    .line 1381
    if-gt v8, v10, :cond_3d

    .line 1382
    .line 1383
    check-cast v3, LZ2/m1;

    .line 1384
    .line 1385
    iget-object v3, v3, LZ2/m1;->a:Lm3/d;

    .line 1386
    .line 1387
    iget v3, v3, Lm3/d;->a:I

    .line 1388
    .line 1389
    invoke-virtual {v5, v3}, Landroid/content/Context;->getColor(I)I

    .line 1390
    .line 1391
    .line 1392
    move-result v3

    .line 1393
    invoke-static {v3}, LF3/m;->c(I)J

    .line 1394
    .line 1395
    .line 1396
    move-result-wide v10

    .line 1397
    invoke-static {v10, v11}, LF3/m;->L(J)I

    .line 1398
    .line 1399
    .line 1400
    move-result v3

    .line 1401
    invoke-virtual {v13, v6, v9, v3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 1402
    .line 1403
    .line 1404
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 1405
    .line 1406
    .line 1407
    move-result v3

    .line 1408
    invoke-virtual {v13, v6, v4, v3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 1409
    .line 1410
    .line 1411
    goto :goto_18

    .line 1412
    :cond_3d
    new-instance v3, Ljava/lang/Throwable;

    .line 1413
    .line 1414
    invoke-direct {v3}, Ljava/lang/Throwable;-><init>()V

    .line 1415
    .line 1416
    .line 1417
    goto :goto_18

    .line 1418
    :cond_3e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1419
    .line 1420
    const-string v1, "An unsupported ColorFilter was used."

    .line 1421
    .line 1422
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1423
    .line 1424
    .line 1425
    throw v0

    .line 1426
    :cond_3f
    :goto_18
    iget-object v3, v0, LX2/n;->d:Ljava/lang/Float;

    .line 1427
    .line 1428
    if-eqz v3, :cond_40

    .line 1429
    .line 1430
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 1431
    .line 1432
    .line 1433
    move-result v3

    .line 1434
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1435
    .line 1436
    invoke-static {v3, v7, v5}, Lui/j;->g(FFF)F

    .line 1437
    .line 1438
    .line 1439
    move-result v3

    .line 1440
    const/16 v5, 0xff

    .line 1441
    .line 1442
    int-to-float v7, v5

    .line 1443
    mul-float/2addr v3, v7

    .line 1444
    float-to-double v7, v3

    .line 1445
    invoke-static {v7, v8}, Ljava/lang/Math;->rint(D)D

    .line 1446
    .line 1447
    .line 1448
    move-result-wide v7

    .line 1449
    double-to-float v3, v7

    .line 1450
    float-to-int v3, v3

    .line 1451
    const/4 v7, 0x0

    .line 1452
    invoke-static {v3, v7, v5}, Lui/j;->h(III)I

    .line 1453
    .line 1454
    .line 1455
    move-result v3

    .line 1456
    invoke-virtual {v13, v6, v4, v3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 1457
    .line 1458
    .line 1459
    :cond_40
    iget-object v3, v0, LX2/n;->a:LX2/s;

    .line 1460
    .line 1461
    invoke-static {v1, v13, v3, v2}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 1462
    .line 1463
    .line 1464
    iget v1, v0, LX2/n;->e:I

    .line 1465
    .line 1466
    const/4 v2, 0x1

    .line 1467
    if-ne v1, v2, :cond_44

    .line 1468
    .line 1469
    iget-object v1, v0, LX2/n;->a:LX2/s;

    .line 1470
    .line 1471
    sget-object v2, Le3/b;->a:Le3/b;

    .line 1472
    .line 1473
    const/4 v4, 0x0

    .line 1474
    invoke-interface {v1, v4, v2}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v1

    .line 1478
    check-cast v1, Lg3/E;

    .line 1479
    .line 1480
    if-eqz v1, :cond_41

    .line 1481
    .line 1482
    iget-object v1, v1, Lg3/E;->a:Lm3/b;

    .line 1483
    .line 1484
    goto :goto_19

    .line 1485
    :cond_41
    const/4 v1, 0x0

    .line 1486
    :goto_19
    sget-object v2, Lm3/b$e;->a:Lm3/b$e;

    .line 1487
    .line 1488
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1489
    .line 1490
    .line 1491
    move-result v1

    .line 1492
    if-nez v1, :cond_43

    .line 1493
    .line 1494
    iget-object v0, v0, LX2/n;->a:LX2/s;

    .line 1495
    .line 1496
    sget-object v1, Le3/c;->a:Le3/c;

    .line 1497
    .line 1498
    const/4 v4, 0x0

    .line 1499
    invoke-interface {v0, v4, v1}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v0

    .line 1503
    check-cast v0, Lg3/r;

    .line 1504
    .line 1505
    if-eqz v0, :cond_42

    .line 1506
    .line 1507
    iget-object v11, v0, Lg3/r;->a:Lm3/b;

    .line 1508
    .line 1509
    goto :goto_1a

    .line 1510
    :cond_42
    const/4 v11, 0x0

    .line 1511
    :goto_1a
    invoke-static {v11, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1512
    .line 1513
    .line 1514
    move-result v0

    .line 1515
    if-eqz v0, :cond_44

    .line 1516
    .line 1517
    :cond_43
    const/4 v12, 0x1

    .line 1518
    goto :goto_1b

    .line 1519
    :cond_44
    const/4 v12, 0x0

    .line 1520
    :goto_1b
    const-string v0, "setAdjustViewBounds"

    .line 1521
    .line 1522
    invoke-virtual {v13, v6, v0, v12}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1523
    .line 1524
    .line 1525
    return-void

    .line 1526
    :cond_45
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1527
    .line 1528
    const-string v1, "An unsupported ImageProvider type was used."

    .line 1529
    .line 1530
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1531
    .line 1532
    .line 1533
    throw v0

    .line 1534
    :cond_46
    instance-of v2, v0, LZ2/P;

    .line 1535
    .line 1536
    if-eqz v2, :cond_4a

    .line 1537
    .line 1538
    check-cast v0, LZ2/P;

    .line 1539
    .line 1540
    sget-object v2, LZ2/G0;->LinearProgressIndicator:LZ2/G0;

    .line 1541
    .line 1542
    iget-object v3, v0, LZ2/P;->a:LX2/s;

    .line 1543
    .line 1544
    invoke-static {v13, v1, v2, v3}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v2

    .line 1548
    const/16 v3, 0x64

    .line 1549
    .line 1550
    int-to-float v4, v3

    .line 1551
    mul-float/2addr v7, v4

    .line 1552
    float-to-int v4, v7

    .line 1553
    iget v5, v2, LZ2/x0;->a:I

    .line 1554
    .line 1555
    const/4 v7, 0x0

    .line 1556
    invoke-virtual {v13, v5, v3, v4, v7}, Landroid/widget/RemoteViews;->setProgressBar(IIIZ)V

    .line 1557
    .line 1558
    .line 1559
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1560
    .line 1561
    const/16 v9, 0x1f

    .line 1562
    .line 1563
    if-lt v3, v9, :cond_49

    .line 1564
    .line 1565
    iget-object v3, v0, LZ2/P;->b:Lm3/c;

    .line 1566
    .line 1567
    const-string v4, "setProgressTintList"

    .line 1568
    .line 1569
    if-eqz v3, :cond_47

    .line 1570
    .line 1571
    iget-wide v6, v3, Lm3/c;->a:J

    .line 1572
    .line 1573
    invoke-static {v6, v7}, LF3/m;->L(J)I

    .line 1574
    .line 1575
    .line 1576
    move-result v3

    .line 1577
    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 1578
    .line 1579
    .line 1580
    move-result-object v3

    .line 1581
    invoke-static {v13, v5, v4, v3}, LB2/d;->h(Landroid/widget/RemoteViews;ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 1582
    .line 1583
    .line 1584
    goto :goto_1c

    .line 1585
    :cond_47
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1586
    .line 1587
    .line 1588
    :goto_1c
    iget-object v3, v0, LZ2/P;->c:Lm3/c;

    .line 1589
    .line 1590
    const-string v4, "setProgressBackgroundTintList"

    .line 1591
    .line 1592
    if-eqz v3, :cond_48

    .line 1593
    .line 1594
    iget-wide v6, v3, Lm3/c;->a:J

    .line 1595
    .line 1596
    invoke-static {v6, v7}, LF3/m;->L(J)I

    .line 1597
    .line 1598
    .line 1599
    move-result v3

    .line 1600
    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 1601
    .line 1602
    .line 1603
    move-result-object v3

    .line 1604
    invoke-static {v13, v5, v4, v3}, LB2/d;->h(Landroid/widget/RemoteViews;ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 1605
    .line 1606
    .line 1607
    goto :goto_1d

    .line 1608
    :cond_48
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1609
    .line 1610
    .line 1611
    :cond_49
    :goto_1d
    iget-object v0, v0, LZ2/P;->a:LX2/s;

    .line 1612
    .line 1613
    invoke-static {v1, v13, v0, v2}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 1614
    .line 1615
    .line 1616
    return-void

    .line 1617
    :cond_4a
    instance-of v2, v0, LZ2/N;

    .line 1618
    .line 1619
    if-eqz v2, :cond_4d

    .line 1620
    .line 1621
    check-cast v0, LZ2/N;

    .line 1622
    .line 1623
    sget-object v2, LZ2/G0;->CircularProgressIndicator:LZ2/G0;

    .line 1624
    .line 1625
    iget-object v3, v0, LZ2/N;->a:LX2/s;

    .line 1626
    .line 1627
    invoke-static {v13, v1, v2, v3}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 1628
    .line 1629
    .line 1630
    move-result-object v2

    .line 1631
    iget v3, v2, LZ2/x0;->a:I

    .line 1632
    .line 1633
    const/4 v6, 0x1

    .line 1634
    const/4 v7, 0x0

    .line 1635
    invoke-virtual {v13, v3, v7, v7, v6}, Landroid/widget/RemoteViews;->setProgressBar(IIIZ)V

    .line 1636
    .line 1637
    .line 1638
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1639
    .line 1640
    const/16 v9, 0x1f

    .line 1641
    .line 1642
    if-lt v4, v9, :cond_4c

    .line 1643
    .line 1644
    iget-object v4, v0, LZ2/N;->b:Lm3/c;

    .line 1645
    .line 1646
    const-string v5, "setIndeterminateTintList"

    .line 1647
    .line 1648
    if-eqz v4, :cond_4b

    .line 1649
    .line 1650
    iget-wide v6, v4, Lm3/c;->a:J

    .line 1651
    .line 1652
    invoke-static {v6, v7}, LF3/m;->L(J)I

    .line 1653
    .line 1654
    .line 1655
    move-result v4

    .line 1656
    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 1657
    .line 1658
    .line 1659
    move-result-object v4

    .line 1660
    invoke-static {v13, v3, v5, v4}, LB2/d;->h(Landroid/widget/RemoteViews;ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 1661
    .line 1662
    .line 1663
    goto :goto_1e

    .line 1664
    :cond_4b
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1665
    .line 1666
    .line 1667
    :cond_4c
    :goto_1e
    iget-object v0, v0, LZ2/N;->a:LX2/s;

    .line 1668
    .line 1669
    invoke-static {v1, v13, v0, v2}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 1670
    .line 1671
    .line 1672
    return-void

    .line 1673
    :cond_4d
    instance-of v2, v0, Lb3/d;

    .line 1674
    .line 1675
    if-eqz v2, :cond_5a

    .line 1676
    .line 1677
    move-object v12, v0

    .line 1678
    check-cast v12, Lb3/d;

    .line 1679
    .line 1680
    iget-object v0, v12, Lb3/e;->e:Lb3/g$b;

    .line 1681
    .line 1682
    new-instance v2, Lb3/g$b;

    .line 1683
    .line 1684
    const/4 v6, 0x1

    .line 1685
    invoke-direct {v2, v6}, Lb3/g$b;-><init>(I)V

    .line 1686
    .line 1687
    .line 1688
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1689
    .line 1690
    .line 1691
    move-result v2

    .line 1692
    if-eqz v2, :cond_4e

    .line 1693
    .line 1694
    sget-object v0, LZ2/G0;->VerticalGridOneColumn:LZ2/G0;

    .line 1695
    .line 1696
    goto :goto_1f

    .line 1697
    :cond_4e
    new-instance v2, Lb3/g$b;

    .line 1698
    .line 1699
    const/4 v6, 0x2

    .line 1700
    invoke-direct {v2, v6}, Lb3/g$b;-><init>(I)V

    .line 1701
    .line 1702
    .line 1703
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1704
    .line 1705
    .line 1706
    move-result v2

    .line 1707
    if-eqz v2, :cond_4f

    .line 1708
    .line 1709
    sget-object v0, LZ2/G0;->VerticalGridTwoColumns:LZ2/G0;

    .line 1710
    .line 1711
    goto :goto_1f

    .line 1712
    :cond_4f
    new-instance v2, Lb3/g$b;

    .line 1713
    .line 1714
    const/4 v3, 0x3

    .line 1715
    invoke-direct {v2, v3}, Lb3/g$b;-><init>(I)V

    .line 1716
    .line 1717
    .line 1718
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1719
    .line 1720
    .line 1721
    move-result v2

    .line 1722
    if-eqz v2, :cond_50

    .line 1723
    .line 1724
    sget-object v0, LZ2/G0;->VerticalGridThreeColumns:LZ2/G0;

    .line 1725
    .line 1726
    goto :goto_1f

    .line 1727
    :cond_50
    new-instance v2, Lb3/g$b;

    .line 1728
    .line 1729
    const/4 v3, 0x4

    .line 1730
    invoke-direct {v2, v3}, Lb3/g$b;-><init>(I)V

    .line 1731
    .line 1732
    .line 1733
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1734
    .line 1735
    .line 1736
    move-result v2

    .line 1737
    if-eqz v2, :cond_51

    .line 1738
    .line 1739
    sget-object v0, LZ2/G0;->VerticalGridFourColumns:LZ2/G0;

    .line 1740
    .line 1741
    goto :goto_1f

    .line 1742
    :cond_51
    new-instance v2, Lb3/g$b;

    .line 1743
    .line 1744
    const/4 v3, 0x5

    .line 1745
    invoke-direct {v2, v3}, Lb3/g$b;-><init>(I)V

    .line 1746
    .line 1747
    .line 1748
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1749
    .line 1750
    .line 1751
    move-result v0

    .line 1752
    if-eqz v0, :cond_52

    .line 1753
    .line 1754
    sget-object v0, LZ2/G0;->VerticalGridFiveColumns:LZ2/G0;

    .line 1755
    .line 1756
    goto :goto_1f

    .line 1757
    :cond_52
    sget-object v0, LZ2/G0;->VerticalGridAutoFit:LZ2/G0;

    .line 1758
    .line 1759
    :goto_1f
    iget-object v2, v12, Lb3/e;->d:LX2/s;

    .line 1760
    .line 1761
    invoke-static {v13, v1, v0, v2}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 1762
    .line 1763
    .line 1764
    move-result-object v0

    .line 1765
    if-nez v9, :cond_59

    .line 1766
    .line 1767
    iget-object v2, v12, Lb3/e;->e:Lb3/g$b;

    .line 1768
    .line 1769
    if-eqz v2, :cond_54

    .line 1770
    .line 1771
    iget v2, v2, Lb3/g$b;->a:I

    .line 1772
    .line 1773
    const/4 v6, 0x1

    .line 1774
    if-gt v6, v2, :cond_53

    .line 1775
    .line 1776
    const/4 v3, 0x6

    .line 1777
    if-ge v2, v3, :cond_53

    .line 1778
    .line 1779
    goto :goto_20

    .line 1780
    :cond_53
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1781
    .line 1782
    const-string v1, "Only counts from 1 to 5 are supported."

    .line 1783
    .line 1784
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1785
    .line 1786
    .line 1787
    throw v0

    .line 1788
    :cond_54
    :goto_20
    new-instance v2, Landroid/content/Intent;

    .line 1789
    .line 1790
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 1791
    .line 1792
    .line 1793
    const/4 v3, 0x0

    .line 1794
    const/4 v4, 0x0

    .line 1795
    invoke-static {v5, v3, v2, v14, v4}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 1796
    .line 1797
    .line 1798
    move-result-object v2

    .line 1799
    iget v7, v0, LZ2/x0;->a:I

    .line 1800
    .line 1801
    invoke-virtual {v13, v7, v2}, Landroid/widget/RemoteViews;->setPendingIntentTemplate(ILandroid/app/PendingIntent;)V

    .line 1802
    .line 1803
    .line 1804
    new-instance v10, Ljava/util/ArrayList;

    .line 1805
    .line 1806
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 1807
    .line 1808
    .line 1809
    new-instance v14, Ljava/util/ArrayList;

    .line 1810
    .line 1811
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 1812
    .line 1813
    .line 1814
    const/4 v4, 0x0

    .line 1815
    const v9, 0xfbdf

    .line 1816
    .line 1817
    .line 1818
    const/4 v1, 0x0

    .line 1819
    const/4 v2, 0x0

    .line 1820
    const/4 v3, 0x0

    .line 1821
    const-wide/16 v5, 0x0

    .line 1822
    .line 1823
    const/4 v8, 0x0

    .line 1824
    move-object/from16 v33, v0

    .line 1825
    .line 1826
    move-object/from16 v0, p1

    .line 1827
    .line 1828
    invoke-static/range {v0 .. v9}, LZ2/o1;->a(LZ2/o1;ILjava/util/concurrent/atomic/AtomicInteger;LZ2/x0;Ljava/util/concurrent/atomic/AtomicBoolean;JILjava/lang/Integer;I)LZ2/o1;

    .line 1829
    .line 1830
    .line 1831
    move-result-object v22

    .line 1832
    move-object v1, v0

    .line 1833
    iget-object v0, v12, LX2/p;->c:Ljava/util/ArrayList;

    .line 1834
    .line 1835
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1836
    .line 1837
    .line 1838
    move-result-object v0

    .line 1839
    const/4 v4, 0x0

    .line 1840
    const/16 v29, 0x0

    .line 1841
    .line 1842
    :goto_21
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1843
    .line 1844
    .line 1845
    move-result v2

    .line 1846
    if-eqz v2, :cond_56

    .line 1847
    .line 1848
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1849
    .line 1850
    .line 1851
    move-result-object v2

    .line 1852
    add-int/lit8 v4, v29, 0x1

    .line 1853
    .line 1854
    if-ltz v29, :cond_55

    .line 1855
    .line 1856
    check-cast v2, LX2/k;

    .line 1857
    .line 1858
    const-string v3, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyVerticalGridListItem"

    .line 1859
    .line 1860
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1861
    .line 1862
    .line 1863
    move-object v3, v2

    .line 1864
    check-cast v3, Lb3/f;

    .line 1865
    .line 1866
    new-instance v3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1867
    .line 1868
    invoke-direct {v3, v15}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 1869
    .line 1870
    .line 1871
    const/16 v26, 0x0

    .line 1872
    .line 1873
    const v31, 0xfbbf

    .line 1874
    .line 1875
    .line 1876
    const/16 v23, 0x0

    .line 1877
    .line 1878
    const/16 v25, 0x0

    .line 1879
    .line 1880
    const-wide/16 v27, 0x0

    .line 1881
    .line 1882
    const/16 v30, 0x0

    .line 1883
    .line 1884
    move-object/from16 v24, v3

    .line 1885
    .line 1886
    invoke-static/range {v22 .. v31}, LZ2/o1;->a(LZ2/o1;ILjava/util/concurrent/atomic/AtomicInteger;LZ2/x0;Ljava/util/concurrent/atomic/AtomicBoolean;JILjava/lang/Integer;I)LZ2/o1;

    .line 1887
    .line 1888
    .line 1889
    move-result-object v3

    .line 1890
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1891
    .line 1892
    .line 1893
    move-result-object v5

    .line 1894
    invoke-virtual {v11, v2}, LZ2/z0;->a(LX2/k;)I

    .line 1895
    .line 1896
    .line 1897
    move-result v2

    .line 1898
    invoke-static {v3, v5, v2}, LZ2/d1;->e(LZ2/o1;Ljava/util/List;I)Landroid/widget/RemoteViews;

    .line 1899
    .line 1900
    .line 1901
    move-result-object v2

    .line 1902
    const-wide/16 v5, 0x0

    .line 1903
    .line 1904
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1905
    .line 1906
    .line 1907
    move-result-object v3

    .line 1908
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1909
    .line 1910
    .line 1911
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1912
    .line 1913
    .line 1914
    move/from16 v29, v4

    .line 1915
    .line 1916
    const/4 v4, 0x1

    .line 1917
    goto :goto_21

    .line 1918
    :cond_55
    invoke-static {}, Lbi/o;->z()V

    .line 1919
    .line 1920
    .line 1921
    const/16 v21, 0x0

    .line 1922
    .line 1923
    throw v21

    .line 1924
    :cond_56
    sget v0, LZ2/D0;->c:I

    .line 1925
    .line 1926
    const/4 v6, 0x1

    .line 1927
    if-ge v0, v6, :cond_58

    .line 1928
    .line 1929
    new-instance v0, Ljava/util/ArrayList;

    .line 1930
    .line 1931
    const/16 v2, 0xa

    .line 1932
    .line 1933
    invoke-static {v14, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 1934
    .line 1935
    .line 1936
    move-result v2

    .line 1937
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 1938
    .line 1939
    .line 1940
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1941
    .line 1942
    .line 1943
    move-result-object v2

    .line 1944
    :goto_22
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1945
    .line 1946
    .line 1947
    move-result v3

    .line 1948
    if-eqz v3, :cond_57

    .line 1949
    .line 1950
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1951
    .line 1952
    .line 1953
    move-result-object v3

    .line 1954
    check-cast v3, Landroid/widget/RemoteViews;

    .line 1955
    .line 1956
    invoke-virtual {v3}, Landroid/widget/RemoteViews;->getLayoutId()I

    .line 1957
    .line 1958
    .line 1959
    move-result v3

    .line 1960
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1961
    .line 1962
    .line 1963
    move-result-object v3

    .line 1964
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1965
    .line 1966
    .line 1967
    goto :goto_22

    .line 1968
    :cond_57
    invoke-static {v0}, Lbi/v;->U(Ljava/lang/Iterable;)Ljava/util/List;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v0

    .line 1972
    check-cast v0, Ljava/util/Collection;

    .line 1973
    .line 1974
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 1975
    .line 1976
    .line 1977
    move-result v0

    .line 1978
    :cond_58
    new-instance v2, LZ2/Y0;

    .line 1979
    .line 1980
    invoke-static {v10}, Lbi/v;->N0(Ljava/util/Collection;)[J

    .line 1981
    .line 1982
    .line 1983
    move-result-object v3

    .line 1984
    const/4 v5, 0x0

    .line 1985
    new-array v5, v5, [Landroid/widget/RemoteViews;

    .line 1986
    .line 1987
    invoke-interface {v14, v5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1988
    .line 1989
    .line 1990
    move-result-object v5

    .line 1991
    check-cast v5, [Landroid/widget/RemoteViews;

    .line 1992
    .line 1993
    const/4 v6, 0x1

    .line 1994
    invoke-static {v0, v6}, Ljava/lang/Math;->max(II)I

    .line 1995
    .line 1996
    .line 1997
    move-result v0

    .line 1998
    invoke-direct {v2, v3, v5, v4, v0}, LZ2/Y0;-><init>([J[Landroid/widget/RemoteViews;ZI)V

    .line 1999
    .line 2000
    .line 2001
    invoke-static/range {v18 .. v19}, LZ2/d1;->c(J)Ljava/lang/String;

    .line 2002
    .line 2003
    .line 2004
    move-result-object v0

    .line 2005
    invoke-static {v13, v1, v7, v0, v2}, LZ2/u0;->a(Landroid/widget/RemoteViews;LZ2/o1;ILjava/lang/String;LZ2/Y0;)V

    .line 2006
    .line 2007
    .line 2008
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2009
    .line 2010
    const/16 v9, 0x1f

    .line 2011
    .line 2012
    iget-object v0, v12, Lb3/e;->d:LX2/s;

    .line 2013
    .line 2014
    move-object/from16 v2, v33

    .line 2015
    .line 2016
    invoke-static {v1, v13, v0, v2}, LZ2/x;->a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V

    .line 2017
    .line 2018
    .line 2019
    return-void

    .line 2020
    :cond_59
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2021
    .line 2022
    invoke-direct {v0, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2023
    .line 2024
    .line 2025
    throw v0

    .line 2026
    :cond_5a
    instance-of v2, v0, Lb3/f;

    .line 2027
    .line 2028
    if-eqz v2, :cond_5c

    .line 2029
    .line 2030
    check-cast v0, Lb3/f;

    .line 2031
    .line 2032
    iget-object v2, v0, LX2/p;->c:Ljava/util/ArrayList;

    .line 2033
    .line 2034
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 2035
    .line 2036
    .line 2037
    move-result v2

    .line 2038
    const/4 v6, 0x1

    .line 2039
    if-ne v2, v6, :cond_5b

    .line 2040
    .line 2041
    iget-object v2, v0, LX2/o;->d:Lg3/a;

    .line 2042
    .line 2043
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2044
    .line 2045
    .line 2046
    move-result v2

    .line 2047
    if-eqz v2, :cond_5b

    .line 2048
    .line 2049
    iget-object v0, v0, LX2/p;->c:Ljava/util/ArrayList;

    .line 2050
    .line 2051
    invoke-static {v0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 2052
    .line 2053
    .line 2054
    move-result-object v0

    .line 2055
    check-cast v0, LX2/k;

    .line 2056
    .line 2057
    invoke-static {v13, v1, v0}, LZ2/d1;->d(Landroid/widget/RemoteViews;LZ2/o1;LX2/k;)V

    .line 2058
    .line 2059
    .line 2060
    return-void

    .line 2061
    :cond_5b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2062
    .line 2063
    const-string v1, "Lazy vertical grid items can only have a single child align at the center start of the view. The normalization of the composition tree failed."

    .line 2064
    .line 2065
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2066
    .line 2067
    .line 2068
    throw v0

    .line 2069
    :cond_5c
    instance-of v2, v0, LZ2/Q;

    .line 2070
    .line 2071
    if-eqz v2, :cond_5f

    .line 2072
    .line 2073
    check-cast v0, LZ2/Q;

    .line 2074
    .line 2075
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2076
    .line 2077
    const/16 v9, 0x1f

    .line 2078
    .line 2079
    if-lt v2, v9, :cond_5d

    .line 2080
    .line 2081
    sget-object v3, LZ2/G0;->RadioButton:LZ2/G0;

    .line 2082
    .line 2083
    goto :goto_23

    .line 2084
    :cond_5d
    sget-object v3, LZ2/G0;->RadioButtonBackport:LZ2/G0;

    .line 2085
    .line 2086
    :goto_23
    iget-object v0, v0, LZ2/Q;->d:LX2/s;

    .line 2087
    .line 2088
    invoke-static {v13, v1, v3, v0}, LZ2/D0;->c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;

    .line 2089
    .line 2090
    .line 2091
    move-result-object v0

    .line 2092
    if-lt v2, v9, :cond_5e

    .line 2093
    .line 2094
    iget v0, v0, LZ2/x0;->a:I

    .line 2095
    .line 2096
    invoke-static {v13, v0}, Le3/a;->a(Landroid/widget/RemoteViews;I)V

    .line 2097
    .line 2098
    .line 2099
    const/16 v21, 0x0

    .line 2100
    .line 2101
    throw v21

    .line 2102
    :cond_5e
    const/16 v21, 0x0

    .line 2103
    .line 2104
    const v0, 0x7f0a091f

    .line 2105
    .line 2106
    .line 2107
    const/4 v3, 0x0

    .line 2108
    invoke-static {v13, v1, v0, v3, v6}, LRe/M;->f(Landroid/widget/RemoteViews;LZ2/o1;III)I

    .line 2109
    .line 2110
    .line 2111
    const v0, 0x7f0a091e

    .line 2112
    .line 2113
    .line 2114
    invoke-static {v13, v1, v0, v3, v6}, LRe/M;->f(Landroid/widget/RemoteViews;LZ2/o1;III)I

    .line 2115
    .line 2116
    .line 2117
    move-result v0

    .line 2118
    invoke-virtual {v13, v0, v4, v3}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 2119
    .line 2120
    .line 2121
    throw v21

    .line 2122
    :cond_5f
    instance-of v2, v0, LZ2/S;

    .line 2123
    .line 2124
    if-eqz v2, :cond_62

    .line 2125
    .line 2126
    check-cast v0, LZ2/S;

    .line 2127
    .line 2128
    iget-object v2, v0, LX2/p;->c:Ljava/util/ArrayList;

    .line 2129
    .line 2130
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 2131
    .line 2132
    .line 2133
    move-result v2

    .line 2134
    iget-object v0, v0, LX2/p;->c:Ljava/util/ArrayList;

    .line 2135
    .line 2136
    const/4 v6, 0x1

    .line 2137
    if-gt v2, v6, :cond_61

    .line 2138
    .line 2139
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 2140
    .line 2141
    .line 2142
    move-result-object v0

    .line 2143
    check-cast v0, LX2/k;

    .line 2144
    .line 2145
    if-eqz v0, :cond_60

    .line 2146
    .line 2147
    invoke-static {v13, v1, v0}, LZ2/d1;->d(Landroid/widget/RemoteViews;LZ2/o1;LX2/k;)V

    .line 2148
    .line 2149
    .line 2150
    :cond_60
    return-void

    .line 2151
    :cond_61
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2152
    .line 2153
    const-string v2, "Size boxes can only have at most one child "

    .line 2154
    .line 2155
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2156
    .line 2157
    .line 2158
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 2159
    .line 2160
    .line 2161
    move-result v0

    .line 2162
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2163
    .line 2164
    .line 2165
    const-string v0, ". The normalization of the composition tree failed."

    .line 2166
    .line 2167
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2168
    .line 2169
    .line 2170
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2171
    .line 2172
    .line 2173
    move-result-object v0

    .line 2174
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 2175
    .line 2176
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2177
    .line 2178
    .line 2179
    move-result-object v0

    .line 2180
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2181
    .line 2182
    .line 2183
    throw v1

    .line 2184
    :cond_62
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 2185
    .line 2186
    new-instance v2, Ljava/lang/StringBuilder;

    .line 2187
    .line 2188
    const-string v3, "Unknown element type "

    .line 2189
    .line 2190
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2191
    .line 2192
    .line 2193
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2194
    .line 2195
    .line 2196
    move-result-object v0

    .line 2197
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 2198
    .line 2199
    .line 2200
    move-result-object v0

    .line 2201
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2202
    .line 2203
    .line 2204
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2205
    .line 2206
    .line 2207
    move-result-object v0

    .line 2208
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2209
    .line 2210
    .line 2211
    throw v1
.end method

.method public static final e(LZ2/o1;Ljava/util/List;I)Landroid/widget/RemoteViews;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ2/o1;",
            "Ljava/util/List<",
            "+",
            "LX2/k;",
            ">;I)",
            "Landroid/widget/RemoteViews;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    check-cast v2, Ljava/lang/Iterable;

    .line 8
    .line 9
    instance-of v3, v2, Ljava/util/Collection;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    move-object v3, v2

    .line 14
    check-cast v3, Ljava/util/Collection;

    .line 15
    .line 16
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, LX2/k;

    .line 38
    .line 39
    instance-of v3, v3, LZ2/S;

    .line 40
    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    invoke-static/range {p1 .. p1}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, LX2/k;

    .line 48
    .line 49
    invoke-interface {v2}, LX2/k;->a()LX2/s;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-static {v0, v3, v1}, LZ2/D0;->a(LZ2/o1;LX2/s;I)LZ2/Z0;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, LZ2/o1;->c(LZ2/Z0;)LZ2/o1;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v1, v1, LZ2/Z0;->a:Landroid/widget/RemoteViews;

    .line 62
    .line 63
    invoke-static {v1, v0, v2}, LZ2/d1;->d(Landroid/widget/RemoteViews;LZ2/o1;LX2/k;)V

    .line 64
    .line 65
    .line 66
    return-object v1

    .line 67
    :cond_2
    :goto_0
    invoke-static/range {p1 .. p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    const-string v3, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox"

    .line 72
    .line 73
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    check-cast v2, LZ2/S;

    .line 77
    .line 78
    iget-object v2, v2, LZ2/S;->e:LZ2/k1;

    .line 79
    .line 80
    move-object/from16 v4, p1

    .line 81
    .line 82
    check-cast v4, Ljava/lang/Iterable;

    .line 83
    .line 84
    new-instance v5, Ljava/util/ArrayList;

    .line 85
    .line 86
    const/16 v6, 0xa

    .line 87
    .line 88
    invoke-static {v4, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    const/4 v8, 0x0

    .line 104
    if-eqz v7, :cond_3

    .line 105
    .line 106
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    check-cast v7, LX2/k;

    .line 111
    .line 112
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    move-object v9, v7

    .line 116
    check-cast v9, LZ2/S;

    .line 117
    .line 118
    iget-wide v10, v9, LZ2/S;->d:J

    .line 119
    .line 120
    invoke-virtual {v9}, LZ2/S;->a()LX2/s;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    invoke-static {v0, v9, v1}, LZ2/D0;->a(LZ2/o1;LX2/s;I)LZ2/Z0;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    iget-object v12, v9, LZ2/Z0;->b:LZ2/x0;

    .line 129
    .line 130
    invoke-virtual {v0, v12, v8}, LZ2/o1;->b(LZ2/x0;I)LZ2/o1;

    .line 131
    .line 132
    .line 133
    move-result-object v12

    .line 134
    new-instance v14, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 135
    .line 136
    invoke-direct {v14, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 137
    .line 138
    .line 139
    move-wide v15, v10

    .line 140
    move-object v10, v12

    .line 141
    new-instance v12, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 142
    .line 143
    const/4 v8, -0x1

    .line 144
    invoke-direct {v12, v8}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 145
    .line 146
    .line 147
    const/16 v18, 0x0

    .line 148
    .line 149
    const v19, 0xfcbf

    .line 150
    .line 151
    .line 152
    const/4 v11, 0x0

    .line 153
    const/4 v13, 0x0

    .line 154
    const/16 v17, 0x0

    .line 155
    .line 156
    invoke-static/range {v10 .. v19}, LZ2/o1;->a(LZ2/o1;ILjava/util/concurrent/atomic/AtomicInteger;LZ2/x0;Ljava/util/concurrent/atomic/AtomicBoolean;JILjava/lang/Integer;I)LZ2/o1;

    .line 157
    .line 158
    .line 159
    move-result-object v8

    .line 160
    iget-object v9, v9, LZ2/Z0;->a:Landroid/widget/RemoteViews;

    .line 161
    .line 162
    invoke-static {v9, v8, v7}, LZ2/d1;->d(Landroid/widget/RemoteViews;LZ2/o1;LX2/k;)V

    .line 163
    .line 164
    .line 165
    new-instance v7, Landroid/util/SizeF;

    .line 166
    .line 167
    invoke-static/range {v15 .. v16}, LO1/h;->c(J)F

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    invoke-static/range {v15 .. v16}, LO1/h;->b(J)F

    .line 172
    .line 173
    .line 174
    move-result v10

    .line 175
    invoke-direct {v7, v8, v10}, Landroid/util/SizeF;-><init>(FF)V

    .line 176
    .line 177
    .line 178
    new-instance v8, Lkotlin/Pair;

    .line 179
    .line 180
    invoke-direct {v8, v7, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_3
    instance-of v0, v2, LZ2/k1$c;

    .line 188
    .line 189
    if-eqz v0, :cond_4

    .line 190
    .line 191
    invoke-static {v5}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Lkotlin/Pair;

    .line 196
    .line 197
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    check-cast v0, Landroid/widget/RemoteViews;

    .line 202
    .line 203
    return-object v0

    .line 204
    :cond_4
    instance-of v0, v2, LZ2/k1$b;

    .line 205
    .line 206
    if-nez v0, :cond_6

    .line 207
    .line 208
    sget-object v0, LZ2/k1$a;->a:LZ2/k1$a;

    .line 209
    .line 210
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-eqz v0, :cond_5

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_5
    new-instance v0, Lai/n;

    .line 218
    .line 219
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 220
    .line 221
    .line 222
    throw v0

    .line 223
    :cond_6
    :goto_2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 224
    .line 225
    const/16 v1, 0x1f

    .line 226
    .line 227
    if-lt v0, v1, :cond_7

    .line 228
    .line 229
    invoke-static {v5}, Lbi/H;->y(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-static {v0}, LZ2/g;->a(Ljava/util/Map;)Landroid/widget/RemoteViews;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    return-object v0

    .line 238
    :cond_7
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    const/4 v1, 0x2

    .line 243
    const/4 v2, 0x1

    .line 244
    if-eq v0, v2, :cond_9

    .line 245
    .line 246
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-ne v0, v1, :cond_8

    .line 251
    .line 252
    goto :goto_3

    .line 253
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 254
    .line 255
    const-string v1, "unsupported views size"

    .line 256
    .line 257
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    throw v0

    .line 261
    :cond_9
    :goto_3
    new-instance v0, Ljava/util/ArrayList;

    .line 262
    .line 263
    invoke-static {v5, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 264
    .line 265
    .line 266
    move-result v3

    .line 267
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 275
    .line 276
    .line 277
    move-result v4

    .line 278
    if-eqz v4, :cond_a

    .line 279
    .line 280
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    check-cast v4, Lkotlin/Pair;

    .line 285
    .line 286
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    check-cast v4, Landroid/widget/RemoteViews;

    .line 291
    .line 292
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    goto :goto_4

    .line 296
    :cond_a
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 297
    .line 298
    .line 299
    move-result v3

    .line 300
    if-eq v3, v2, :cond_c

    .line 301
    .line 302
    if-ne v3, v1, :cond_b

    .line 303
    .line 304
    new-instance v1, Landroid/widget/RemoteViews;

    .line 305
    .line 306
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    check-cast v3, Landroid/widget/RemoteViews;

    .line 311
    .line 312
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    check-cast v0, Landroid/widget/RemoteViews;

    .line 317
    .line 318
    invoke-direct {v1, v3, v0}, Landroid/widget/RemoteViews;-><init>(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V

    .line 319
    .line 320
    .line 321
    return-object v1

    .line 322
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 323
    .line 324
    const-string v1, "There must be between 1 and 2 views."

    .line 325
    .line 326
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    throw v0

    .line 330
    :cond_c
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    check-cast v0, Landroid/widget/RemoteViews;

    .line 335
    .line 336
    return-object v0
.end method

.method public static final f(Landroid/content/Context;ILZ2/a1;LZ2/z0;ILandroid/content/ComponentName;LZ2/t0;)Landroid/widget/RemoteViews;
    .locals 17

    .line 1
    new-instance v0, LZ2/o1;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/content/res/Configuration;->getLayoutDirection()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    if-ne v1, v3, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v3, v2

    .line 21
    :goto_0
    new-instance v7, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    const/4 v1, -0x1

    .line 24
    invoke-direct {v7, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 25
    .line 26
    .line 27
    new-instance v8, LZ2/x0;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v4, 0x7

    .line 31
    invoke-direct {v8, v2, v2, v1, v4}, LZ2/x0;-><init>(IILjava/util/Map;I)V

    .line 32
    .line 33
    .line 34
    new-instance v9, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 35
    .line 36
    invoke-direct {v9, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 37
    .line 38
    .line 39
    const/4 v13, 0x0

    .line 40
    const/4 v14, 0x0

    .line 41
    const/4 v5, -0x1

    .line 42
    const/4 v6, 0x0

    .line 43
    const-wide v10, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    const/4 v12, -0x1

    .line 49
    move-object/from16 v1, p0

    .line 50
    .line 51
    move/from16 v2, p1

    .line 52
    .line 53
    move-object/from16 v4, p3

    .line 54
    .line 55
    move-object/from16 v15, p5

    .line 56
    .line 57
    move-object/from16 v16, p6

    .line 58
    .line 59
    invoke-direct/range {v0 .. v16}, LZ2/o1;-><init>(Landroid/content/Context;IZLZ2/z0;IZLjava/util/concurrent/atomic/AtomicInteger;LZ2/x0;Ljava/util/concurrent/atomic/AtomicBoolean;JIZLjava/lang/Integer;Landroid/content/ComponentName;LZ2/t0;)V

    .line 60
    .line 61
    .line 62
    move-object/from16 v1, p2

    .line 63
    .line 64
    iget-object v1, v1, LX2/p;->c:Ljava/util/ArrayList;

    .line 65
    .line 66
    move/from16 v2, p4

    .line 67
    .line 68
    invoke-static {v0, v1, v2}, LZ2/d1;->e(LZ2/o1;Ljava/util/List;I)Landroid/widget/RemoteViews;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    return-object v0
.end method
