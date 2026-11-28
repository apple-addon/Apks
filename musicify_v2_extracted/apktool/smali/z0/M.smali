.class public final Lz0/M;
.super LM0/x;
.source "MusicApp"

# interfaces
.implements Lz0/N;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz0/M$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LM0/x;",
        "Lz0/N<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Lz0/t1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t1<",
            "TT;>;"
        }
    .end annotation
.end field

.field public d:Lz0/M$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/M$a<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;Lz0/t1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "+TT;>;",
            "Lz0/t1<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LM0/x;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/M;->b:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lz0/M;->c:Lz0/t1;

    .line 7
    .line 8
    new-instance p1, Lz0/M$a;

    .line 9
    .line 10
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, LM0/g;->g()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-direct {p1, v0, v1}, Lz0/M$a;-><init>(J)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lz0/M;->d:Lz0/M$a;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final L()LM0/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/M;->d:Lz0/M$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lz0/t1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t1<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/M;->c:Lz0/t1;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d(LM0/y;)V
    .locals 0

    .line 1
    check-cast p1, Lz0/M$a;

    .line 2
    .line 3
    iput-object p1, p0, Lz0/M;->d:Lz0/M$a;

    .line 4
    .line 5
    return-void
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LM0/g;->e()Loi/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lz0/M;->d:Lz0/M$a;

    .line 19
    .line 20
    invoke-static {v1, v0}, LM0/n;->i(LM0/y;LM0/g;)LM0/y;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lz0/M$a;

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    iget-object v3, p0, Lz0/M;->b:Loi/a;

    .line 28
    .line 29
    invoke-virtual {p0, v1, v0, v2, v3}, Lz0/M;->n(Lz0/M$a;LM0/g;ZLoi/a;)Lz0/M$a;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iget-object p0, p0, Lz0/M$a;->f:Ljava/lang/Object;

    .line 34
    .line 35
    return-object p0
.end method

.method public final n(Lz0/M$a;LM0/g;ZLoi/a;)Lz0/M$a;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/M$a<",
            "TT;>;",
            "LM0/g;",
            "Z",
            "Loi/a<",
            "+TT;>;)",
            "Lz0/M$a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    const/4 v7, 0x1

    .line 6
    move-object/from16 v0, p2

    .line 7
    .line 8
    invoke-virtual {v6, v1, v0}, Lz0/M$a;->d(Lz0/M;LM0/g;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v8, 0x0

    .line 13
    if-eqz v2, :cond_a

    .line 14
    .line 15
    if-eqz p3, :cond_9

    .line 16
    .line 17
    invoke-static {}, LC4/f;->e()LB0/c;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 22
    .line 23
    iget v3, v1, LB0/c;->c:I

    .line 24
    .line 25
    move v4, v8

    .line 26
    :goto_0
    if-ge v4, v3, :cond_0

    .line 27
    .line 28
    aget-object v5, v2, v4

    .line 29
    .line 30
    check-cast v5, Lz0/O;

    .line 31
    .line 32
    invoke-interface {v5}, Lz0/O;->start()V

    .line 33
    .line 34
    .line 35
    add-int/2addr v4, v7

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    :try_start_0
    iget-object v2, v6, Lz0/M$a;->e:LF/G;

    .line 38
    .line 39
    sget-object v3, Lz0/u1;->a:LH0/p;

    .line 40
    .line 41
    invoke-virtual {v3}, LH0/p;->a()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    check-cast v4, LH0/j;

    .line 46
    .line 47
    if-nez v4, :cond_1

    .line 48
    .line 49
    new-instance v4, LH0/j;

    .line 50
    .line 51
    invoke-direct {v4, v8}, LH0/j;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, v4}, LH0/p;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    move/from16 v16, v7

    .line 60
    .line 61
    goto/16 :goto_7

    .line 62
    .line 63
    :cond_1
    :goto_1
    iget v3, v4, LH0/j;->a:I

    .line 64
    .line 65
    iget-object v5, v2, LF/N;->b:[Ljava/lang/Object;

    .line 66
    .line 67
    iget-object v9, v2, LF/N;->c:[I

    .line 68
    .line 69
    iget-object v2, v2, LF/N;->a:[J

    .line 70
    .line 71
    array-length v10, v2

    .line 72
    add-int/lit8 v10, v10, -0x2

    .line 73
    .line 74
    if-ltz v10, :cond_6

    .line 75
    .line 76
    move v11, v8

    .line 77
    :goto_2
    aget-wide v12, v2, v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    not-long v14, v12

    .line 80
    const/16 v16, 0x7

    .line 81
    .line 82
    shl-long v14, v14, v16

    .line 83
    .line 84
    and-long/2addr v14, v12

    .line 85
    const-wide v16, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    and-long v14, v14, v16

    .line 91
    .line 92
    cmp-long v14, v14, v16

    .line 93
    .line 94
    if-eqz v14, :cond_5

    .line 95
    .line 96
    sub-int v14, v11, v10

    .line 97
    .line 98
    not-int v14, v14

    .line 99
    ushr-int/lit8 v14, v14, 0x1f

    .line 100
    .line 101
    const/16 v15, 0x8

    .line 102
    .line 103
    rsub-int/lit8 v14, v14, 0x8

    .line 104
    .line 105
    move/from16 v16, v7

    .line 106
    .line 107
    move v7, v8

    .line 108
    :goto_3
    if-ge v7, v14, :cond_4

    .line 109
    .line 110
    const-wide/16 v17, 0xff

    .line 111
    .line 112
    and-long v17, v12, v17

    .line 113
    .line 114
    const-wide/16 v19, 0x80

    .line 115
    .line 116
    cmp-long v17, v17, v19

    .line 117
    .line 118
    if-gez v17, :cond_2

    .line 119
    .line 120
    shl-int/lit8 v17, v11, 0x3

    .line 121
    .line 122
    add-int v17, v17, v7

    .line 123
    .line 124
    :try_start_1
    aget-object v18, v5, v17

    .line 125
    .line 126
    aget v17, v9, v17

    .line 127
    .line 128
    move-object/from16 v8, v18

    .line 129
    .line 130
    check-cast v8, LM0/w;

    .line 131
    .line 132
    move/from16 p0, v15

    .line 133
    .line 134
    add-int v15, v3, v17

    .line 135
    .line 136
    iput v15, v4, LH0/j;->a:I

    .line 137
    .line 138
    invoke-virtual {v0}, LM0/g;->e()Loi/l;

    .line 139
    .line 140
    .line 141
    move-result-object v15

    .line 142
    if-eqz v15, :cond_3

    .line 143
    .line 144
    invoke-interface {v15, v8}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :catchall_1
    move-exception v0

    .line 149
    goto :goto_7

    .line 150
    :cond_2
    move/from16 p0, v15

    .line 151
    .line 152
    :cond_3
    :goto_4
    shr-long v12, v12, p0

    .line 153
    .line 154
    add-int/lit8 v7, v7, 0x1

    .line 155
    .line 156
    move/from16 v15, p0

    .line 157
    .line 158
    const/4 v8, 0x0

    .line 159
    goto :goto_3

    .line 160
    :cond_4
    move v7, v15

    .line 161
    if-ne v14, v7, :cond_7

    .line 162
    .line 163
    goto :goto_5

    .line 164
    :cond_5
    move/from16 v16, v7

    .line 165
    .line 166
    :goto_5
    if-eq v11, v10, :cond_7

    .line 167
    .line 168
    add-int/lit8 v11, v11, 0x1

    .line 169
    .line 170
    move/from16 v7, v16

    .line 171
    .line 172
    const/4 v8, 0x0

    .line 173
    goto :goto_2

    .line 174
    :cond_6
    move/from16 v16, v7

    .line 175
    .line 176
    :cond_7
    iput v3, v4, LH0/j;->a:I

    .line 177
    .line 178
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 179
    .line 180
    iget-object v0, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 181
    .line 182
    iget v1, v1, LB0/c;->c:I

    .line 183
    .line 184
    const/4 v8, 0x0

    .line 185
    :goto_6
    if-ge v8, v1, :cond_9

    .line 186
    .line 187
    aget-object v2, v0, v8

    .line 188
    .line 189
    check-cast v2, Lz0/O;

    .line 190
    .line 191
    invoke-interface {v2}, Lz0/O;->a()V

    .line 192
    .line 193
    .line 194
    add-int/lit8 v8, v8, 0x1

    .line 195
    .line 196
    goto :goto_6

    .line 197
    :goto_7
    iget-object v2, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 198
    .line 199
    iget v1, v1, LB0/c;->c:I

    .line 200
    .line 201
    const/4 v8, 0x0

    .line 202
    :goto_8
    if-ge v8, v1, :cond_8

    .line 203
    .line 204
    aget-object v3, v2, v8

    .line 205
    .line 206
    check-cast v3, Lz0/O;

    .line 207
    .line 208
    invoke-interface {v3}, Lz0/O;->a()V

    .line 209
    .line 210
    .line 211
    add-int/lit8 v8, v8, 0x1

    .line 212
    .line 213
    goto :goto_8

    .line 214
    :cond_8
    throw v0

    .line 215
    :cond_9
    return-object v6

    .line 216
    :cond_a
    move/from16 v16, v7

    .line 217
    .line 218
    new-instance v3, LF/G;

    .line 219
    .line 220
    const/4 v0, 0x0

    .line 221
    invoke-direct {v3, v0}, LF/G;-><init>(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    sget-object v0, Lz0/u1;->a:LH0/p;

    .line 225
    .line 226
    invoke-virtual {v0}, LH0/p;->a()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    check-cast v2, LH0/j;

    .line 231
    .line 232
    if-nez v2, :cond_b

    .line 233
    .line 234
    new-instance v2, LH0/j;

    .line 235
    .line 236
    const/4 v7, 0x0

    .line 237
    invoke-direct {v2, v7}, LH0/j;-><init>(I)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0, v2}, LH0/p;->b(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    goto :goto_9

    .line 244
    :cond_b
    const/4 v7, 0x0

    .line 245
    :goto_9
    iget v4, v2, LH0/j;->a:I

    .line 246
    .line 247
    invoke-static {}, LC4/f;->e()LB0/c;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    iget-object v0, v8, LB0/c;->a:[Ljava/lang/Object;

    .line 252
    .line 253
    iget v5, v8, LB0/c;->c:I

    .line 254
    .line 255
    move v9, v7

    .line 256
    :goto_a
    if-ge v9, v5, :cond_c

    .line 257
    .line 258
    aget-object v10, v0, v9

    .line 259
    .line 260
    check-cast v10, Lz0/O;

    .line 261
    .line 262
    invoke-interface {v10}, Lz0/O;->start()V

    .line 263
    .line 264
    .line 265
    add-int/lit8 v9, v9, 0x1

    .line 266
    .line 267
    goto :goto_a

    .line 268
    :cond_c
    add-int/lit8 v0, v4, 0x1

    .line 269
    .line 270
    :try_start_2
    iput v0, v2, LH0/j;->a:I

    .line 271
    .line 272
    new-instance v0, Lb0/J0;

    .line 273
    .line 274
    const/4 v5, 0x1

    .line 275
    invoke-direct/range {v0 .. v5}, Lb0/J0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 276
    .line 277
    .line 278
    move-object/from16 v5, p4

    .line 279
    .line 280
    invoke-static {v0, v5}, LM0/g$a;->c(Lb0/J0;Loi/a;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    iput v4, v2, LH0/j;->a:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 285
    .line 286
    iget-object v2, v8, LB0/c;->a:[Ljava/lang/Object;

    .line 287
    .line 288
    iget v4, v8, LB0/c;->c:I

    .line 289
    .line 290
    move v8, v7

    .line 291
    :goto_b
    if-ge v8, v4, :cond_d

    .line 292
    .line 293
    aget-object v5, v2, v8

    .line 294
    .line 295
    check-cast v5, Lz0/O;

    .line 296
    .line 297
    invoke-interface {v5}, Lz0/O;->a()V

    .line 298
    .line 299
    .line 300
    add-int/lit8 v8, v8, 0x1

    .line 301
    .line 302
    goto :goto_b

    .line 303
    :cond_d
    sget-object v2, LM0/n;->c:Ljava/lang/Object;

    .line 304
    .line 305
    monitor-enter v2

    .line 306
    :try_start_3
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    iget-object v5, v6, Lz0/M$a;->f:Ljava/lang/Object;

    .line 311
    .line 312
    sget-object v7, Lz0/M$a;->h:Ljava/lang/Object;

    .line 313
    .line 314
    if-eq v5, v7, :cond_e

    .line 315
    .line 316
    iget-object v7, v1, Lz0/M;->c:Lz0/t1;

    .line 317
    .line 318
    if-eqz v7, :cond_e

    .line 319
    .line 320
    invoke-interface {v7, v0, v5}, Lz0/t1;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v5

    .line 324
    move/from16 v7, v16

    .line 325
    .line 326
    if-ne v5, v7, :cond_e

    .line 327
    .line 328
    iput-object v3, v6, Lz0/M$a;->e:LF/G;

    .line 329
    .line 330
    invoke-virtual {v6, v1, v4}, Lz0/M$a;->e(Lz0/M;LM0/g;)I

    .line 331
    .line 332
    .line 333
    move-result v0

    .line 334
    iput v0, v6, Lz0/M$a;->g:I

    .line 335
    .line 336
    move-object v5, v6

    .line 337
    goto :goto_c

    .line 338
    :catchall_2
    move-exception v0

    .line 339
    goto :goto_d

    .line 340
    :cond_e
    iget-object v5, v1, Lz0/M;->d:Lz0/M$a;

    .line 341
    .line 342
    monitor-enter v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 343
    :try_start_4
    invoke-static {v5, v1}, LM0/n;->m(LM0/y;LM0/w;)LM0/y;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    invoke-virtual {v6, v5}, LM0/y;->a(LM0/y;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v4}, LM0/g;->g()J

    .line 351
    .line 352
    .line 353
    move-result-wide v7

    .line 354
    iput-wide v7, v6, LM0/y;->a:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 355
    .line 356
    :try_start_5
    monitor-exit v2

    .line 357
    move-object v5, v6

    .line 358
    check-cast v5, Lz0/M$a;

    .line 359
    .line 360
    iput-object v3, v5, Lz0/M$a;->e:LF/G;

    .line 361
    .line 362
    invoke-virtual {v5, v1, v4}, Lz0/M$a;->e(Lz0/M;LM0/g;)I

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    iput v1, v5, Lz0/M$a;->g:I

    .line 367
    .line 368
    iput-object v0, v5, Lz0/M$a;->f:Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 369
    .line 370
    :goto_c
    monitor-exit v2

    .line 371
    sget-object v0, Lz0/u1;->a:LH0/p;

    .line 372
    .line 373
    invoke-virtual {v0}, LH0/p;->a()Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    check-cast v0, LH0/j;

    .line 378
    .line 379
    if-eqz v0, :cond_f

    .line 380
    .line 381
    iget v0, v0, LH0/j;->a:I

    .line 382
    .line 383
    if-nez v0, :cond_f

    .line 384
    .line 385
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    invoke-virtual {v0}, LM0/g;->m()V

    .line 390
    .line 391
    .line 392
    monitor-enter v2

    .line 393
    :try_start_6
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-virtual {v0}, LM0/g;->g()J

    .line 398
    .line 399
    .line 400
    move-result-wide v3

    .line 401
    iput-wide v3, v5, Lz0/M$a;->c:J

    .line 402
    .line 403
    invoke-virtual {v0}, LM0/g;->h()I

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    iput v0, v5, Lz0/M$a;->d:I

    .line 408
    .line 409
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 410
    .line 411
    monitor-exit v2

    .line 412
    return-object v5

    .line 413
    :catchall_3
    move-exception v0

    .line 414
    monitor-exit v2

    .line 415
    throw v0

    .line 416
    :cond_f
    return-object v5

    .line 417
    :catchall_4
    move-exception v0

    .line 418
    :try_start_7
    monitor-exit v2

    .line 419
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 420
    :goto_d
    monitor-exit v2

    .line 421
    throw v0

    .line 422
    :catchall_5
    move-exception v0

    .line 423
    iget-object v1, v8, LB0/c;->a:[Ljava/lang/Object;

    .line 424
    .line 425
    iget v2, v8, LB0/c;->c:I

    .line 426
    .line 427
    move v8, v7

    .line 428
    :goto_e
    if-ge v8, v2, :cond_10

    .line 429
    .line 430
    aget-object v3, v1, v8

    .line 431
    .line 432
    check-cast v3, Lz0/O;

    .line 433
    .line 434
    invoke-interface {v3}, Lz0/O;->a()V

    .line 435
    .line 436
    .line 437
    const/16 v16, 0x1

    .line 438
    .line 439
    add-int/lit8 v8, v8, 0x1

    .line 440
    .line 441
    goto :goto_e

    .line 442
    :cond_10
    throw v0
.end method

.method public final t()Lz0/M$a;
    .locals 4

    .line 1
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lz0/M;->d:Lz0/M$a;

    .line 6
    .line 7
    invoke-static {v1, v0}, LM0/n;->i(LM0/y;LM0/g;)LM0/y;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lz0/M$a;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iget-object v3, p0, Lz0/M;->b:Loi/a;

    .line 15
    .line 16
    invoke-virtual {p0, v1, v0, v2, v3}, Lz0/M;->n(Lz0/M$a;LM0/g;ZLoi/a;)Lz0/M$a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/M;->d:Lz0/M$a;

    .line 2
    .line 3
    invoke-static {v0}, LM0/n;->h(LM0/y;)LM0/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lz0/M$a;

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "DerivedState(value="

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lz0/M;->d:Lz0/M$a;

    .line 17
    .line 18
    invoke-static {v1}, LM0/n;->h(LM0/y;)LM0/y;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lz0/M$a;

    .line 23
    .line 24
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, p0, v2}, Lz0/M$a;->d(Lz0/M;LM0/g;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    iget-object v1, v1, Lz0/M$a;->f:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const-string v1, "<Not calculated>"

    .line 42
    .line 43
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ")@"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method
