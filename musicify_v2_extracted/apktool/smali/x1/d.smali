.class public final Lx1/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lx1/a;

.field public final b:Lx1/f;

.field public final c:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:LGf/o;

.field public h:J

.field public final i:Lx1/c;

.field public final j:LU0/b;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lx1/a;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    const/16 v1, 0xc0

    .line 10
    .line 11
    new-array v2, v1, [J

    .line 12
    .line 13
    iput-object v2, v0, Lx1/a;->a:[J

    .line 14
    .line 15
    new-array v1, v1, [J

    .line 16
    .line 17
    iput-object v1, v0, Lx1/a;->b:[J

    .line 18
    .line 19
    iput-object v0, p0, Lx1/d;->a:Lx1/a;

    .line 20
    .line 21
    new-instance v0, Lx1/f;

    .line 22
    .line 23
    invoke-direct {v0}, Lx1/f;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lx1/d;->b:Lx1/f;

    .line 27
    .line 28
    new-instance v0, LF/H;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {v0, v1}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lx1/d;->c:LF/H;

    .line 35
    .line 36
    const-wide/16 v0, -0x1

    .line 37
    .line 38
    iput-wide v0, p0, Lx1/d;->h:J

    .line 39
    .line 40
    new-instance v0, Lx1/c;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lx1/c;-><init>(Lx1/d;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lx1/d;->i:Lx1/c;

    .line 46
    .line 47
    new-instance v0, LU0/b;

    .line 48
    .line 49
    invoke-direct {v0}, LU0/b;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lx1/d;->j:LU0/b;

    .line 53
    .line 54
    return-void
.end method

.method public static f(Lo1/E;)J
    .locals 5

    .line 1
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/b0;->d:Lo1/d0;

    .line 4
    .line 5
    iget-object p0, p0, Lo1/b0;->c:Lo1/v;

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    :goto_0
    if-eqz p0, :cond_1

    .line 10
    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    .line 13
    iget-object v3, p0, Lo1/d0;->q0:Lo1/p0;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    invoke-interface {v3}, Lo1/p0;->getUnderlyingMatrix-sQKQjiQ()[F

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/p;->k([F)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    const-wide v0, 0x7fffffff7fffffffL

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    return-wide v0

    .line 33
    :cond_0
    iget-wide v3, p0, Lo1/d0;->e0:J

    .line 34
    .line 35
    invoke-static {v1, v2, v3, v4}, LO1/j;->d(JJ)J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-wide v1
.end method

.method public static h(Lo1/E;)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lo1/E;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 6
    .line 7
    iget-object v0, v0, Lo1/b0;->d:Lo1/d0;

    .line 8
    .line 9
    iget-object v0, v0, Lo1/d0;->q0:Lo1/p0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Lo1/p0;->getUnderlyingMatrix-sQKQjiQ()[F

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/p;->k([F)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, Lo1/E;->c:Z

    .line 26
    .line 27
    iget-boolean v1, p0, Lo1/E;->g:Z

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-static {p0}, Lx1/d;->f(Lo1/E;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    iput-wide v1, p0, Lo1/E;->f:J

    .line 36
    .line 37
    iput-boolean v0, p0, Lo1/E;->g:Z

    .line 38
    .line 39
    :cond_1
    iget-wide v1, p0, Lo1/E;->f:J

    .line 40
    .line 41
    const-wide v3, 0x7fffffff7fffffffL

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    invoke-static {v1, v2, v3, v4}, LO1/j;->b(JJ)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    iget-object v1, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 57
    .line 58
    iget p0, p0, LB0/c;->c:I

    .line 59
    .line 60
    :goto_0
    if-ge v0, p0, :cond_2

    .line 61
    .line 62
    aget-object v2, v1, v0

    .line 63
    .line 64
    check-cast v2, Lo1/E;

    .line 65
    .line 66
    invoke-static {v2}, Lx1/d;->h(Lo1/E;)V

    .line 67
    .line 68
    .line 69
    add-int/lit8 v0, v0, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, v0, Lx1/d;->g:LGf/o;

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    sget-object v3, LO0/b;->a:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {v3, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iput-object v2, v0, Lx1/d;->g:LGf/o;

    .line 15
    .line 16
    :cond_0
    sget-object v2, LO0/b;->a:Landroid/os/Handler;

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v10

    .line 22
    iget-boolean v2, v0, Lx1/d;->d:Z

    .line 23
    .line 24
    const/4 v12, 0x0

    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    iget-boolean v3, v0, Lx1/d;->e:Z

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move v13, v12

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    :goto_0
    move v13, v1

    .line 35
    :goto_1
    iget-object v14, v0, Lx1/d;->a:Lx1/a;

    .line 36
    .line 37
    const-wide/16 v15, 0x0

    .line 38
    .line 39
    const-wide/16 v3, -0x1

    .line 40
    .line 41
    move-wide v4, v3

    .line 42
    iget-object v3, v0, Lx1/d;->b:Lx1/f;

    .line 43
    .line 44
    if-eqz v2, :cond_9

    .line 45
    .line 46
    iput-boolean v12, v0, Lx1/d;->d:Z

    .line 47
    .line 48
    iget-object v2, v0, Lx1/d;->c:LF/H;

    .line 49
    .line 50
    iget-object v6, v2, LF/P;->a:[Ljava/lang/Object;

    .line 51
    .line 52
    iget v2, v2, LF/P;->b:I

    .line 53
    .line 54
    move v7, v12

    .line 55
    :goto_2
    if-ge v7, v2, :cond_3

    .line 56
    .line 57
    aget-object v8, v6, v7

    .line 58
    .line 59
    check-cast v8, Loi/a;

    .line 60
    .line 61
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    add-int/2addr v7, v1

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    iget-object v2, v14, Lx1/a;->a:[J

    .line 67
    .line 68
    iget v6, v14, Lx1/a;->c:I

    .line 69
    .line 70
    move v7, v12

    .line 71
    :goto_3
    array-length v8, v2

    .line 72
    add-int/lit8 v8, v8, -0x2

    .line 73
    .line 74
    if-ge v7, v8, :cond_8

    .line 75
    .line 76
    if-ge v7, v6, :cond_8

    .line 77
    .line 78
    add-int/lit8 v8, v7, 0x2

    .line 79
    .line 80
    aget-wide v8, v2, v8

    .line 81
    .line 82
    const/16 v17, 0x3c

    .line 83
    .line 84
    move/from16 v18, v1

    .line 85
    .line 86
    move-object/from16 v19, v2

    .line 87
    .line 88
    shr-long v1, v8, v17

    .line 89
    .line 90
    long-to-int v1, v1

    .line 91
    and-int/lit8 v1, v1, 0x1

    .line 92
    .line 93
    if-eqz v1, :cond_7

    .line 94
    .line 95
    aget-wide v1, v19, v7

    .line 96
    .line 97
    add-int/lit8 v17, v7, 0x1

    .line 98
    .line 99
    aget-wide v4, v19, v17

    .line 100
    .line 101
    long-to-int v8, v8

    .line 102
    const v9, 0x1ffffff

    .line 103
    .line 104
    .line 105
    and-int/2addr v8, v9

    .line 106
    iget-object v9, v3, Lx1/f;->a:LF/B;

    .line 107
    .line 108
    invoke-virtual {v9, v8}, LF/k;->b(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    check-cast v8, Lx1/f$a;

    .line 113
    .line 114
    :goto_4
    if-eqz v8, :cond_7

    .line 115
    .line 116
    iget-object v9, v8, Lx1/f$a;->d:Lx1/f$a;

    .line 117
    .line 118
    move/from16 v30, v13

    .line 119
    .line 120
    iget-wide v12, v8, Lx1/f$a;->g:J

    .line 121
    .line 122
    sub-long v20, v10, v12

    .line 123
    .line 124
    cmp-long v20, v20, v15

    .line 125
    .line 126
    if-gez v20, :cond_5

    .line 127
    .line 128
    const-wide/high16 v20, -0x8000000000000000L

    .line 129
    .line 130
    cmp-long v12, v12, v20

    .line 131
    .line 132
    if-nez v12, :cond_4

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_4
    const/4 v12, 0x0

    .line 136
    goto :goto_6

    .line 137
    :cond_5
    :goto_5
    move/from16 v12, v18

    .line 138
    .line 139
    :goto_6
    iput-wide v1, v8, Lx1/f$a;->e:J

    .line 140
    .line 141
    iput-wide v4, v8, Lx1/f$a;->f:J

    .line 142
    .line 143
    if-eqz v12, :cond_6

    .line 144
    .line 145
    iput-wide v10, v8, Lx1/f$a;->g:J

    .line 146
    .line 147
    iget-wide v12, v3, Lx1/f;->d:J

    .line 148
    .line 149
    move-wide/from16 v21, v1

    .line 150
    .line 151
    iget-wide v1, v3, Lx1/f;->e:J

    .line 152
    .line 153
    move-wide/from16 v31, v15

    .line 154
    .line 155
    iget-object v15, v3, Lx1/f;->g:[F

    .line 156
    .line 157
    move-wide/from16 v27, v1

    .line 158
    .line 159
    move-wide/from16 v23, v4

    .line 160
    .line 161
    move-object/from16 v20, v8

    .line 162
    .line 163
    move-wide/from16 v25, v12

    .line 164
    .line 165
    move-object/from16 v29, v15

    .line 166
    .line 167
    invoke-virtual/range {v20 .. v29}, Lx1/f$a;->a(JJJJ[F)V

    .line 168
    .line 169
    .line 170
    goto :goto_7

    .line 171
    :cond_6
    move-wide/from16 v21, v1

    .line 172
    .line 173
    move-wide/from16 v23, v4

    .line 174
    .line 175
    move-wide/from16 v31, v15

    .line 176
    .line 177
    :goto_7
    move-object v8, v9

    .line 178
    move-wide/from16 v1, v21

    .line 179
    .line 180
    move-wide/from16 v4, v23

    .line 181
    .line 182
    move/from16 v13, v30

    .line 183
    .line 184
    move-wide/from16 v15, v31

    .line 185
    .line 186
    const/4 v12, 0x0

    .line 187
    goto :goto_4

    .line 188
    :cond_7
    move/from16 v30, v13

    .line 189
    .line 190
    move-wide/from16 v31, v15

    .line 191
    .line 192
    add-int/lit8 v7, v7, 0x3

    .line 193
    .line 194
    move/from16 v1, v18

    .line 195
    .line 196
    move-object/from16 v2, v19

    .line 197
    .line 198
    move/from16 v13, v30

    .line 199
    .line 200
    move-wide/from16 v15, v31

    .line 201
    .line 202
    const-wide/16 v4, -0x1

    .line 203
    .line 204
    const/4 v12, 0x0

    .line 205
    goto/16 :goto_3

    .line 206
    .line 207
    :cond_8
    move/from16 v18, v1

    .line 208
    .line 209
    move/from16 v30, v13

    .line 210
    .line 211
    move-wide/from16 v31, v15

    .line 212
    .line 213
    iget-object v1, v14, Lx1/a;->a:[J

    .line 214
    .line 215
    iget v2, v14, Lx1/a;->c:I

    .line 216
    .line 217
    const/4 v4, 0x0

    .line 218
    :goto_8
    array-length v5, v1

    .line 219
    add-int/lit8 v5, v5, -0x2

    .line 220
    .line 221
    if-ge v4, v5, :cond_a

    .line 222
    .line 223
    if-ge v4, v2, :cond_a

    .line 224
    .line 225
    add-int/lit8 v5, v4, 0x2

    .line 226
    .line 227
    aget-wide v6, v1, v5

    .line 228
    .line 229
    const-wide v8, -0x1000000000000001L    # -3.1050361846014175E231

    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    and-long/2addr v6, v8

    .line 235
    aput-wide v6, v1, v5

    .line 236
    .line 237
    add-int/lit8 v4, v4, 0x3

    .line 238
    .line 239
    goto :goto_8

    .line 240
    :cond_9
    move/from16 v18, v1

    .line 241
    .line 242
    move/from16 v30, v13

    .line 243
    .line 244
    move-wide/from16 v31, v15

    .line 245
    .line 246
    :cond_a
    iget-boolean v1, v0, Lx1/d;->e:Z

    .line 247
    .line 248
    const-wide/16 v15, 0xff

    .line 249
    .line 250
    const-wide v19, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    const/16 v21, 0x7

    .line 256
    .line 257
    if-eqz v1, :cond_f

    .line 258
    .line 259
    const/4 v1, 0x0

    .line 260
    iput-boolean v1, v0, Lx1/d;->e:Z

    .line 261
    .line 262
    iget-wide v5, v3, Lx1/f;->d:J

    .line 263
    .line 264
    iget-wide v7, v3, Lx1/f;->e:J

    .line 265
    .line 266
    iget-object v9, v3, Lx1/f;->g:[F

    .line 267
    .line 268
    iget-object v1, v3, Lx1/f;->a:LF/B;

    .line 269
    .line 270
    iget-object v4, v1, LF/k;->c:[Ljava/lang/Object;

    .line 271
    .line 272
    iget-object v1, v1, LF/k;->a:[J

    .line 273
    .line 274
    const-wide/16 v22, 0x80

    .line 275
    .line 276
    array-length v12, v1

    .line 277
    add-int/lit8 v12, v12, -0x2

    .line 278
    .line 279
    if-ltz v12, :cond_e

    .line 280
    .line 281
    const/4 v13, 0x0

    .line 282
    move-object/from16 v24, v3

    .line 283
    .line 284
    const/16 v25, 0x8

    .line 285
    .line 286
    :goto_9
    aget-wide v2, v1, v13

    .line 287
    .line 288
    move-wide/from16 v26, v5

    .line 289
    .line 290
    move-object v6, v4

    .line 291
    not-long v4, v2

    .line 292
    shl-long v4, v4, v21

    .line 293
    .line 294
    and-long/2addr v4, v2

    .line 295
    and-long v4, v4, v19

    .line 296
    .line 297
    cmp-long v4, v4, v19

    .line 298
    .line 299
    if-eqz v4, :cond_d

    .line 300
    .line 301
    sub-int v4, v13, v12

    .line 302
    .line 303
    not-int v4, v4

    .line 304
    ushr-int/lit8 v4, v4, 0x1f

    .line 305
    .line 306
    rsub-int/lit8 v4, v4, 0x8

    .line 307
    .line 308
    move-wide/from16 v28, v2

    .line 309
    .line 310
    const/4 v2, 0x0

    .line 311
    :goto_a
    if-ge v2, v4, :cond_c

    .line 312
    .line 313
    and-long v33, v28, v15

    .line 314
    .line 315
    cmp-long v3, v33, v22

    .line 316
    .line 317
    if-gez v3, :cond_b

    .line 318
    .line 319
    shl-int/lit8 v3, v13, 0x3

    .line 320
    .line 321
    add-int/2addr v3, v2

    .line 322
    aget-object v3, v6, v3

    .line 323
    .line 324
    check-cast v3, Lx1/f$a;

    .line 325
    .line 326
    :goto_b
    if-eqz v3, :cond_b

    .line 327
    .line 328
    move/from16 v33, v4

    .line 329
    .line 330
    move-object v4, v3

    .line 331
    move-object/from16 v3, v24

    .line 332
    .line 333
    move-object/from16 v24, v6

    .line 334
    .line 335
    move-wide/from16 v5, v26

    .line 336
    .line 337
    move-wide/from16 v26, v15

    .line 338
    .line 339
    move/from16 v15, v33

    .line 340
    .line 341
    move-object/from16 v33, v1

    .line 342
    .line 343
    move/from16 v34, v2

    .line 344
    .line 345
    const-wide/16 v1, -0x1

    .line 346
    .line 347
    invoke-virtual/range {v3 .. v11}, Lx1/f;->a(Lx1/f$a;JJ[FJ)V

    .line 348
    .line 349
    .line 350
    iget-object v4, v4, Lx1/f$a;->d:Lx1/f$a;

    .line 351
    .line 352
    move-object/from16 v1, v24

    .line 353
    .line 354
    move-object/from16 v24, v3

    .line 355
    .line 356
    move-object v3, v4

    .line 357
    move v4, v15

    .line 358
    move-wide/from16 v15, v26

    .line 359
    .line 360
    move-wide/from16 v26, v5

    .line 361
    .line 362
    move-object v6, v1

    .line 363
    move-object/from16 v1, v33

    .line 364
    .line 365
    move/from16 v2, v34

    .line 366
    .line 367
    goto :goto_b

    .line 368
    :cond_b
    move-object/from16 v33, v1

    .line 369
    .line 370
    move/from16 v34, v2

    .line 371
    .line 372
    move-object/from16 v3, v24

    .line 373
    .line 374
    const-wide/16 v1, -0x1

    .line 375
    .line 376
    move-object/from16 v24, v6

    .line 377
    .line 378
    move-wide/from16 v5, v26

    .line 379
    .line 380
    move-wide/from16 v26, v15

    .line 381
    .line 382
    move v15, v4

    .line 383
    shr-long v28, v28, v25

    .line 384
    .line 385
    add-int/lit8 v4, v34, 0x1

    .line 386
    .line 387
    move v2, v4

    .line 388
    move v4, v15

    .line 389
    move-wide/from16 v15, v26

    .line 390
    .line 391
    move-object/from16 v1, v33

    .line 392
    .line 393
    move-wide/from16 v26, v5

    .line 394
    .line 395
    move-object/from16 v6, v24

    .line 396
    .line 397
    move-object/from16 v24, v3

    .line 398
    .line 399
    goto :goto_a

    .line 400
    :cond_c
    move-object/from16 v33, v1

    .line 401
    .line 402
    move-object/from16 v3, v24

    .line 403
    .line 404
    const-wide/16 v1, -0x1

    .line 405
    .line 406
    move-object/from16 v24, v6

    .line 407
    .line 408
    move-wide/from16 v5, v26

    .line 409
    .line 410
    move-wide/from16 v26, v15

    .line 411
    .line 412
    move v15, v4

    .line 413
    move/from16 v4, v25

    .line 414
    .line 415
    if-ne v15, v4, :cond_10

    .line 416
    .line 417
    goto :goto_c

    .line 418
    :cond_d
    move-object/from16 v33, v1

    .line 419
    .line 420
    move-object/from16 v3, v24

    .line 421
    .line 422
    const-wide/16 v1, -0x1

    .line 423
    .line 424
    move-object/from16 v24, v6

    .line 425
    .line 426
    move-wide/from16 v5, v26

    .line 427
    .line 428
    move-wide/from16 v26, v15

    .line 429
    .line 430
    :goto_c
    if-eq v13, v12, :cond_10

    .line 431
    .line 432
    add-int/lit8 v13, v13, 0x1

    .line 433
    .line 434
    move-object/from16 v4, v24

    .line 435
    .line 436
    move-wide/from16 v15, v26

    .line 437
    .line 438
    move-object/from16 v1, v33

    .line 439
    .line 440
    const/16 v25, 0x8

    .line 441
    .line 442
    move-object/from16 v24, v3

    .line 443
    .line 444
    goto/16 :goto_9

    .line 445
    .line 446
    :cond_e
    move-wide/from16 v26, v15

    .line 447
    .line 448
    const-wide/16 v1, -0x1

    .line 449
    .line 450
    goto :goto_d

    .line 451
    :cond_f
    move-wide/from16 v26, v15

    .line 452
    .line 453
    const-wide/16 v1, -0x1

    .line 454
    .line 455
    const-wide/16 v22, 0x80

    .line 456
    .line 457
    :cond_10
    :goto_d
    if-eqz v30, :cond_11

    .line 458
    .line 459
    iget-wide v5, v3, Lx1/f;->d:J

    .line 460
    .line 461
    iget-wide v7, v3, Lx1/f;->e:J

    .line 462
    .line 463
    iget-object v9, v3, Lx1/f;->g:[F

    .line 464
    .line 465
    iget-object v4, v3, Lx1/f;->b:Lx1/f$a;

    .line 466
    .line 467
    if-eqz v4, :cond_11

    .line 468
    .line 469
    :goto_e
    if-eqz v4, :cond_11

    .line 470
    .line 471
    iget-object v12, v4, Lx1/f$a;->b:LW/c$a;

    .line 472
    .line 473
    invoke-static {v12}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 474
    .line 475
    .line 476
    move-result-object v12

    .line 477
    invoke-static {v12}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 478
    .line 479
    .line 480
    move-result-object v13

    .line 481
    invoke-interface {v13}, Lo1/q0;->getRectManager()Lx1/d;

    .line 482
    .line 483
    .line 484
    move-result-object v13

    .line 485
    invoke-virtual {v13, v12}, Lx1/d;->b(Lo1/E;)J

    .line 486
    .line 487
    .line 488
    move-result-wide v1

    .line 489
    iget-wide v12, v12, Lo1/E;->e:J

    .line 490
    .line 491
    iput-wide v1, v4, Lx1/f$a;->e:J

    .line 492
    .line 493
    const/16 v15, 0x20

    .line 494
    .line 495
    move-wide/from16 v28, v1

    .line 496
    .line 497
    shr-long v1, v28, v15

    .line 498
    .line 499
    long-to-int v1, v1

    .line 500
    move/from16 v16, v1

    .line 501
    .line 502
    shr-long v1, v12, v15

    .line 503
    .line 504
    long-to-int v1, v1

    .line 505
    add-int v1, v16, v1

    .line 506
    .line 507
    const-wide v33, 0xffffffffL

    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    move-object/from16 v24, v3

    .line 513
    .line 514
    and-long v2, v28, v33

    .line 515
    .line 516
    long-to-int v2, v2

    .line 517
    and-long v12, v12, v33

    .line 518
    .line 519
    long-to-int v3, v12

    .line 520
    add-int/2addr v2, v3

    .line 521
    int-to-long v12, v1

    .line 522
    shl-long/2addr v12, v15

    .line 523
    int-to-long v1, v2

    .line 524
    and-long v1, v1, v33

    .line 525
    .line 526
    or-long/2addr v1, v12

    .line 527
    iput-wide v1, v4, Lx1/f$a;->f:J

    .line 528
    .line 529
    move-object/from16 v3, v24

    .line 530
    .line 531
    invoke-virtual/range {v3 .. v11}, Lx1/f;->a(Lx1/f$a;JJ[FJ)V

    .line 532
    .line 533
    .line 534
    iget-object v4, v4, Lx1/f$a;->d:Lx1/f$a;

    .line 535
    .line 536
    const-wide/16 v1, -0x1

    .line 537
    .line 538
    goto :goto_e

    .line 539
    :cond_11
    iget-boolean v1, v0, Lx1/d;->f:Z

    .line 540
    .line 541
    if-eqz v1, :cond_14

    .line 542
    .line 543
    const/4 v1, 0x0

    .line 544
    iput-boolean v1, v0, Lx1/d;->f:Z

    .line 545
    .line 546
    iget-object v2, v14, Lx1/a;->a:[J

    .line 547
    .line 548
    iget v4, v14, Lx1/a;->c:I

    .line 549
    .line 550
    iget-object v5, v14, Lx1/a;->b:[J

    .line 551
    .line 552
    move v6, v1

    .line 553
    move v7, v6

    .line 554
    :goto_f
    array-length v8, v2

    .line 555
    add-int/lit8 v8, v8, -0x2

    .line 556
    .line 557
    if-ge v6, v8, :cond_13

    .line 558
    .line 559
    array-length v8, v5

    .line 560
    add-int/lit8 v8, v8, -0x2

    .line 561
    .line 562
    if-ge v7, v8, :cond_13

    .line 563
    .line 564
    if-ge v6, v4, :cond_13

    .line 565
    .line 566
    add-int/lit8 v8, v6, 0x2

    .line 567
    .line 568
    aget-wide v12, v2, v8

    .line 569
    .line 570
    sget-wide v15, Lx1/b;->c:J

    .line 571
    .line 572
    cmp-long v9, v12, v15

    .line 573
    .line 574
    if-eqz v9, :cond_12

    .line 575
    .line 576
    aget-wide v12, v2, v6

    .line 577
    .line 578
    aput-wide v12, v5, v7

    .line 579
    .line 580
    add-int/lit8 v9, v7, 0x1

    .line 581
    .line 582
    add-int/lit8 v12, v6, 0x1

    .line 583
    .line 584
    aget-wide v12, v2, v12

    .line 585
    .line 586
    aput-wide v12, v5, v9

    .line 587
    .line 588
    add-int/lit8 v9, v7, 0x2

    .line 589
    .line 590
    aget-wide v12, v2, v8

    .line 591
    .line 592
    aput-wide v12, v5, v9

    .line 593
    .line 594
    add-int/lit8 v7, v7, 0x3

    .line 595
    .line 596
    :cond_12
    add-int/lit8 v6, v6, 0x3

    .line 597
    .line 598
    goto :goto_f

    .line 599
    :cond_13
    iput v7, v14, Lx1/a;->c:I

    .line 600
    .line 601
    iput-object v5, v14, Lx1/a;->a:[J

    .line 602
    .line 603
    iput-object v2, v14, Lx1/a;->b:[J

    .line 604
    .line 605
    goto :goto_10

    .line 606
    :cond_14
    const/4 v1, 0x0

    .line 607
    :goto_10
    iget-wide v4, v3, Lx1/f;->c:J

    .line 608
    .line 609
    cmp-long v2, v4, v10

    .line 610
    .line 611
    if-lez v2, :cond_15

    .line 612
    .line 613
    goto :goto_16

    .line 614
    :cond_15
    iget-object v2, v3, Lx1/f;->a:LF/B;

    .line 615
    .line 616
    iget-object v4, v2, LF/k;->c:[Ljava/lang/Object;

    .line 617
    .line 618
    iget-object v2, v2, LF/k;->a:[J

    .line 619
    .line 620
    array-length v5, v2

    .line 621
    add-int/lit8 v5, v5, -0x2

    .line 622
    .line 623
    if-ltz v5, :cond_19

    .line 624
    .line 625
    move v6, v1

    .line 626
    :goto_11
    aget-wide v7, v2, v6

    .line 627
    .line 628
    not-long v9, v7

    .line 629
    shl-long v9, v9, v21

    .line 630
    .line 631
    and-long/2addr v9, v7

    .line 632
    and-long v9, v9, v19

    .line 633
    .line 634
    cmp-long v9, v9, v19

    .line 635
    .line 636
    if-eqz v9, :cond_18

    .line 637
    .line 638
    sub-int v9, v6, v5

    .line 639
    .line 640
    not-int v9, v9

    .line 641
    ushr-int/lit8 v9, v9, 0x1f

    .line 642
    .line 643
    const/16 v25, 0x8

    .line 644
    .line 645
    rsub-int/lit8 v9, v9, 0x8

    .line 646
    .line 647
    move-wide v10, v7

    .line 648
    move v7, v1

    .line 649
    :goto_12
    if-ge v7, v9, :cond_17

    .line 650
    .line 651
    and-long v12, v10, v26

    .line 652
    .line 653
    cmp-long v8, v12, v22

    .line 654
    .line 655
    if-gez v8, :cond_16

    .line 656
    .line 657
    shl-int/lit8 v8, v6, 0x3

    .line 658
    .line 659
    add-int/2addr v8, v7

    .line 660
    aget-object v8, v4, v8

    .line 661
    .line 662
    check-cast v8, Lx1/f$a;

    .line 663
    .line 664
    :goto_13
    if-eqz v8, :cond_16

    .line 665
    .line 666
    iget-object v8, v8, Lx1/f$a;->d:Lx1/f$a;

    .line 667
    .line 668
    goto :goto_13

    .line 669
    :cond_16
    const/16 v8, 0x8

    .line 670
    .line 671
    shr-long/2addr v10, v8

    .line 672
    add-int/lit8 v7, v7, 0x1

    .line 673
    .line 674
    goto :goto_12

    .line 675
    :cond_17
    const/16 v8, 0x8

    .line 676
    .line 677
    if-ne v9, v8, :cond_19

    .line 678
    .line 679
    goto :goto_14

    .line 680
    :cond_18
    const/16 v8, 0x8

    .line 681
    .line 682
    :goto_14
    if-eq v6, v5, :cond_19

    .line 683
    .line 684
    add-int/lit8 v6, v6, 0x1

    .line 685
    .line 686
    goto :goto_11

    .line 687
    :cond_19
    iget-object v1, v3, Lx1/f;->b:Lx1/f$a;

    .line 688
    .line 689
    if-eqz v1, :cond_1a

    .line 690
    .line 691
    :goto_15
    if-eqz v1, :cond_1a

    .line 692
    .line 693
    iget-object v1, v1, Lx1/f$a;->d:Lx1/f$a;

    .line 694
    .line 695
    goto :goto_15

    .line 696
    :cond_1a
    const-wide/16 v1, -0x1

    .line 697
    .line 698
    iput-wide v1, v3, Lx1/f;->c:J

    .line 699
    .line 700
    :goto_16
    iget-wide v1, v3, Lx1/f;->c:J

    .line 701
    .line 702
    cmp-long v1, v1, v31

    .line 703
    .line 704
    if-lez v1, :cond_1b

    .line 705
    .line 706
    invoke-virtual {v0}, Lx1/d;->i()V

    .line 707
    .line 708
    .line 709
    :cond_1b
    return-void
.end method

.method public final b(Lo1/E;)J
    .locals 8

    .line 1
    iget p1, p1, Lo1/E;->b:I

    .line 2
    .line 3
    const v0, 0x1ffffff

    .line 4
    .line 5
    .line 6
    and-int/2addr p1, v0

    .line 7
    iget-object p0, p0, Lx1/d;->a:Lx1/a;

    .line 8
    .line 9
    iget-object v1, p0, Lx1/a;->a:[J

    .line 10
    .line 11
    iget p0, p0, Lx1/a;->c:I

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    array-length v3, v1

    .line 15
    add-int/lit8 v3, v3, -0x2

    .line 16
    .line 17
    const-wide v4, 0x7fffffffffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    if-ge v2, v3, :cond_1

    .line 23
    .line 24
    if-ge v2, p0, :cond_1

    .line 25
    .line 26
    add-int/lit8 v3, v2, 0x2

    .line 27
    .line 28
    aget-wide v6, v1, v3

    .line 29
    .line 30
    long-to-int v3, v6

    .line 31
    and-int/2addr v3, v0

    .line 32
    if-ne v3, p1, :cond_0

    .line 33
    .line 34
    aget-wide p0, v1, v2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    add-int/lit8 v2, v2, 0x3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-wide p0, v4

    .line 41
    :goto_1
    cmp-long v0, p0, v4

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    const-wide p0, 0x7fffffff7fffffffL

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    return-wide p0

    .line 51
    :cond_2
    const/16 v0, 0x20

    .line 52
    .line 53
    shr-long v1, p0, v0

    .line 54
    .line 55
    long-to-int v1, v1

    .line 56
    long-to-int p0, p0

    .line 57
    int-to-long v1, v1

    .line 58
    shl-long v0, v1, v0

    .line 59
    .line 60
    int-to-long p0, p0

    .line 61
    const-wide v2, 0xffffffffL

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    and-long/2addr p0, v2

    .line 67
    or-long/2addr p0, v0

    .line 68
    return-wide p0
.end method

.method public final c(Lo1/E;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iput-boolean v2, v1, Lo1/E;->c:Z

    .line 7
    .line 8
    const-wide v3, 0x7fffffff7fffffffL

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    iput-wide v3, v1, Lo1/E;->d:J

    .line 14
    .line 15
    iget-object v5, v1, Lo1/E;->i0:Lo1/b0;

    .line 16
    .line 17
    iget-object v6, v5, Lo1/b0;->d:Lo1/d0;

    .line 18
    .line 19
    iget-object v7, v1, Lo1/E;->j0:Lo1/J;

    .line 20
    .line 21
    iget-object v7, v7, Lo1/J;->p:Lo1/T;

    .line 22
    .line 23
    invoke-virtual {v7}, Lo1/T;->T()I

    .line 24
    .line 25
    .line 26
    move-result v8

    .line 27
    invoke-virtual {v7}, Lo1/T;->Q()I

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    int-to-float v8, v8

    .line 32
    int-to-float v7, v7

    .line 33
    iget-object v9, v0, Lx1/d;->j:LU0/b;

    .line 34
    .line 35
    const/4 v10, 0x0

    .line 36
    iput v10, v9, LU0/b;->a:F

    .line 37
    .line 38
    iput v10, v9, LU0/b;->b:F

    .line 39
    .line 40
    iput v8, v9, LU0/b;->c:F

    .line 41
    .line 42
    iput v7, v9, LU0/b;->d:F

    .line 43
    .line 44
    :goto_0
    const/16 v7, 0x20

    .line 45
    .line 46
    const-wide v10, 0xffffffffL

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    if-eqz v6, :cond_2

    .line 52
    .line 53
    iget-object v8, v6, Lo1/d0;->M:Lo1/E;

    .line 54
    .line 55
    iget-object v12, v8, Lo1/E;->i0:Lo1/b0;

    .line 56
    .line 57
    iget-object v12, v12, Lo1/b0;->d:Lo1/d0;

    .line 58
    .line 59
    if-ne v6, v12, :cond_0

    .line 60
    .line 61
    iget-boolean v12, v8, Lo1/E;->c:Z

    .line 62
    .line 63
    if-nez v12, :cond_0

    .line 64
    .line 65
    invoke-virtual {v0, v8}, Lx1/d;->b(Lo1/E;)J

    .line 66
    .line 67
    .line 68
    move-result-wide v12

    .line 69
    invoke-static {v12, v13, v3, v4}, LO1/j;->b(JJ)Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-nez v8, :cond_0

    .line 74
    .line 75
    shr-long v3, v12, v7

    .line 76
    .line 77
    long-to-int v3, v3

    .line 78
    int-to-float v3, v3

    .line 79
    and-long/2addr v12, v10

    .line 80
    long-to-int v4, v12

    .line 81
    int-to-float v4, v4

    .line 82
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    int-to-long v12, v3

    .line 87
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    int-to-long v3, v3

    .line 92
    shl-long/2addr v12, v7

    .line 93
    and-long/2addr v3, v10

    .line 94
    or-long/2addr v3, v12

    .line 95
    invoke-virtual {v9, v3, v4}, LU0/b;->c(J)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_0
    iget-object v8, v6, Lo1/d0;->q0:Lo1/p0;

    .line 100
    .line 101
    if-eqz v8, :cond_1

    .line 102
    .line 103
    invoke-interface {v8}, Lo1/p0;->getUnderlyingMatrix-sQKQjiQ()[F

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    invoke-static {v8}, Lcom/apple/android/music/library3/librarypin/p;->k([F)Z

    .line 108
    .line 109
    .line 110
    move-result v12

    .line 111
    if-nez v12, :cond_1

    .line 112
    .line 113
    invoke-static {v8, v9}, LV0/T;->c([FLU0/b;)V

    .line 114
    .line 115
    .line 116
    :cond_1
    iget-wide v12, v6, Lo1/d0;->e0:J

    .line 117
    .line 118
    shr-long v14, v12, v7

    .line 119
    .line 120
    long-to-int v8, v14

    .line 121
    int-to-float v8, v8

    .line 122
    and-long/2addr v12, v10

    .line 123
    long-to-int v12, v12

    .line 124
    int-to-float v12, v12

    .line 125
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    int-to-long v13, v8

    .line 130
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 131
    .line 132
    .line 133
    move-result v8

    .line 134
    int-to-long v3, v8

    .line 135
    shl-long v7, v13, v7

    .line 136
    .line 137
    and-long/2addr v3, v10

    .line 138
    or-long/2addr v3, v7

    .line 139
    invoke-virtual {v9, v3, v4}, LU0/b;->c(J)V

    .line 140
    .line 141
    .line 142
    iget-object v6, v6, Lo1/d0;->V:Lo1/d0;

    .line 143
    .line 144
    const-wide v3, 0x7fffffff7fffffffL

    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_2
    :goto_1
    iget v3, v9, LU0/b;->a:F

    .line 151
    .line 152
    float-to-int v14, v3

    .line 153
    iget v3, v9, LU0/b;->b:F

    .line 154
    .line 155
    float-to-int v15, v3

    .line 156
    iget v3, v9, LU0/b;->c:F

    .line 157
    .line 158
    float-to-int v3, v3

    .line 159
    iget v4, v9, LU0/b;->d:F

    .line 160
    .line 161
    float-to-int v4, v4

    .line 162
    iget v13, v1, Lo1/E;->b:I

    .line 163
    .line 164
    iget-boolean v6, v1, Lo1/E;->h:Z

    .line 165
    .line 166
    iput-boolean v2, v1, Lo1/E;->h:Z

    .line 167
    .line 168
    iget-object v12, v0, Lx1/d;->a:Lx1/a;

    .line 169
    .line 170
    if-eqz v6, :cond_4

    .line 171
    .line 172
    const v6, 0x1ffffff

    .line 173
    .line 174
    .line 175
    and-int v9, v13, v6

    .line 176
    .line 177
    move/from16 v16, v6

    .line 178
    .line 179
    iget-object v6, v12, Lx1/a;->a:[J

    .line 180
    .line 181
    move/from16 v17, v7

    .line 182
    .line 183
    iget v7, v12, Lx1/a;->c:I

    .line 184
    .line 185
    move-wide/from16 v18, v10

    .line 186
    .line 187
    const/4 v8, 0x0

    .line 188
    :goto_2
    array-length v10, v6

    .line 189
    add-int/lit8 v10, v10, -0x2

    .line 190
    .line 191
    if-ge v8, v10, :cond_4

    .line 192
    .line 193
    if-ge v8, v7, :cond_4

    .line 194
    .line 195
    add-int/lit8 v10, v8, 0x2

    .line 196
    .line 197
    move v11, v2

    .line 198
    move/from16 v20, v3

    .line 199
    .line 200
    aget-wide v2, v6, v10

    .line 201
    .line 202
    move/from16 v23, v11

    .line 203
    .line 204
    long-to-int v11, v2

    .line 205
    and-int v11, v11, v16

    .line 206
    .line 207
    if-ne v11, v9, :cond_3

    .line 208
    .line 209
    int-to-long v11, v14

    .line 210
    shl-long v11, v11, v17

    .line 211
    .line 212
    int-to-long v13, v15

    .line 213
    and-long v13, v13, v18

    .line 214
    .line 215
    or-long/2addr v11, v13

    .line 216
    aput-wide v11, v6, v8

    .line 217
    .line 218
    add-int/lit8 v8, v8, 0x1

    .line 219
    .line 220
    move/from16 v11, v20

    .line 221
    .line 222
    int-to-long v11, v11

    .line 223
    shl-long v11, v11, v17

    .line 224
    .line 225
    int-to-long v4, v4

    .line 226
    and-long v4, v4, v18

    .line 227
    .line 228
    or-long/2addr v4, v11

    .line 229
    aput-wide v4, v6, v8

    .line 230
    .line 231
    const/16 v4, 0x3f

    .line 232
    .line 233
    shr-long v4, v2, v4

    .line 234
    .line 235
    const-wide/16 v7, 0x1

    .line 236
    .line 237
    and-long/2addr v4, v7

    .line 238
    const/16 v7, 0x3c

    .line 239
    .line 240
    shl-long/2addr v4, v7

    .line 241
    or-long/2addr v2, v4

    .line 242
    aput-wide v2, v6, v10

    .line 243
    .line 244
    :goto_3
    move/from16 v11, v23

    .line 245
    .line 246
    goto :goto_6

    .line 247
    :cond_3
    move/from16 v11, v20

    .line 248
    .line 249
    add-int/lit8 v8, v8, 0x3

    .line 250
    .line 251
    move v3, v11

    .line 252
    move/from16 v2, v23

    .line 253
    .line 254
    goto :goto_2

    .line 255
    :cond_4
    move/from16 v23, v2

    .line 256
    .line 257
    move v11, v3

    .line 258
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    if-eqz v2, :cond_5

    .line 263
    .line 264
    iget v2, v2, Lo1/E;->b:I

    .line 265
    .line 266
    :goto_4
    move/from16 v18, v2

    .line 267
    .line 268
    goto :goto_5

    .line 269
    :cond_5
    const/4 v2, -0x1

    .line 270
    goto :goto_4

    .line 271
    :goto_5
    const/16 v2, 0x400

    .line 272
    .line 273
    invoke-virtual {v5, v2}, Lo1/b0;->d(I)Z

    .line 274
    .line 275
    .line 276
    move-result v19

    .line 277
    const/16 v2, 0x10

    .line 278
    .line 279
    invoke-virtual {v5, v2}, Lo1/b0;->d(I)Z

    .line 280
    .line 281
    .line 282
    move-result v20

    .line 283
    iget-object v2, v0, Lx1/d;->b:Lx1/f;

    .line 284
    .line 285
    iget-object v2, v2, Lx1/f;->a:LF/B;

    .line 286
    .line 287
    invoke-virtual {v2, v13}, LF/k;->a(I)Z

    .line 288
    .line 289
    .line 290
    move-result v21

    .line 291
    const/16 v22, 0x200

    .line 292
    .line 293
    move/from16 v17, v4

    .line 294
    .line 295
    move/from16 v16, v11

    .line 296
    .line 297
    invoke-static/range {v12 .. v22}, Lx1/a;->b(Lx1/a;IIIIIIZZZI)V

    .line 298
    .line 299
    .line 300
    goto :goto_3

    .line 301
    :goto_6
    iput-boolean v11, v0, Lx1/d;->d:Z

    .line 302
    .line 303
    invoke-virtual {v1}, Lo1/E;->K()LB0/c;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    iget-object v2, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 308
    .line 309
    iget v1, v1, LB0/c;->c:I

    .line 310
    .line 311
    const/4 v8, 0x0

    .line 312
    :goto_7
    if-ge v8, v1, :cond_7

    .line 313
    .line 314
    aget-object v3, v2, v8

    .line 315
    .line 316
    check-cast v3, Lo1/E;

    .line 317
    .line 318
    invoke-virtual {v3}, Lo1/E;->h()Z

    .line 319
    .line 320
    .line 321
    move-result v4

    .line 322
    if-eqz v4, :cond_6

    .line 323
    .line 324
    invoke-virtual {v0, v3}, Lx1/d;->c(Lo1/E;)V

    .line 325
    .line 326
    .line 327
    :cond_6
    add-int/lit8 v8, v8, 0x1

    .line 328
    .line 329
    goto :goto_7

    .line 330
    :cond_7
    return-void
.end method

.method public final d(Lo1/E;)V
    .locals 9

    .line 1
    iget-boolean v0, p1, Lo1/E;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lx1/d;->d:Z

    .line 7
    .line 8
    iget p1, p1, Lo1/E;->b:I

    .line 9
    .line 10
    const v0, 0x1ffffff

    .line 11
    .line 12
    .line 13
    and-int/2addr p1, v0

    .line 14
    iget-object v1, p0, Lx1/d;->a:Lx1/a;

    .line 15
    .line 16
    iget-object v2, v1, Lx1/a;->a:[J

    .line 17
    .line 18
    iget v1, v1, Lx1/a;->c:I

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    array-length v4, v2

    .line 22
    add-int/lit8 v4, v4, -0x2

    .line 23
    .line 24
    if-ge v3, v4, :cond_1

    .line 25
    .line 26
    if-ge v3, v1, :cond_1

    .line 27
    .line 28
    add-int/lit8 v4, v3, 0x2

    .line 29
    .line 30
    aget-wide v5, v2, v4

    .line 31
    .line 32
    long-to-int v7, v5

    .line 33
    and-int/2addr v7, v0

    .line 34
    if-ne v7, p1, :cond_0

    .line 35
    .line 36
    const/16 p1, 0x3f

    .line 37
    .line 38
    shr-long v0, v5, p1

    .line 39
    .line 40
    const-wide/16 v7, 0x1

    .line 41
    .line 42
    and-long/2addr v0, v7

    .line 43
    const/16 p1, 0x3c

    .line 44
    .line 45
    shl-long/2addr v0, p1

    .line 46
    or-long/2addr v0, v5

    .line 47
    aput-wide v0, v2, v4

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_0
    add-int/lit8 v3, v3, 0x3

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    :goto_1
    invoke-virtual {p0}, Lx1/d;->i()V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final e(Lo1/E;Z)V
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Lo1/E;->h()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-wide v3, 0x7fffffff7fffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    iget-boolean v6, v2, Lo1/E;->c:Z

    .line 25
    .line 26
    if-nez v6, :cond_2

    .line 27
    .line 28
    iget-boolean v6, v2, Lo1/E;->g:Z

    .line 29
    .line 30
    if-eqz v6, :cond_1

    .line 31
    .line 32
    iput-boolean v5, v2, Lo1/E;->g:Z

    .line 33
    .line 34
    invoke-static {v2}, Lx1/d;->f(Lo1/E;)J

    .line 35
    .line 36
    .line 37
    move-result-wide v6

    .line 38
    iput-wide v6, v2, Lo1/E;->f:J

    .line 39
    .line 40
    :cond_1
    iget-wide v6, v2, Lo1/E;->f:J

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    if-nez v2, :cond_3

    .line 44
    .line 45
    const-wide/16 v6, 0x0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    move-wide v6, v3

    .line 49
    :goto_0
    iget-object v8, v1, Lo1/E;->i0:Lo1/b0;

    .line 50
    .line 51
    iget-object v9, v8, Lo1/b0;->d:Lo1/d0;

    .line 52
    .line 53
    invoke-static {v6, v7, v3, v4}, LO1/j;->b(JJ)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-nez v3, :cond_16

    .line 58
    .line 59
    iget-object v3, v9, Lo1/d0;->q0:Lo1/p0;

    .line 60
    .line 61
    if-eqz v3, :cond_4

    .line 62
    .line 63
    invoke-interface {v3}, Lo1/p0;->getUnderlyingMatrix-sQKQjiQ()[F

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/p;->k([F)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_4

    .line 72
    .line 73
    goto/16 :goto_e

    .line 74
    .line 75
    :cond_4
    iget-boolean v3, v1, Lo1/E;->c:Z

    .line 76
    .line 77
    if-nez v3, :cond_15

    .line 78
    .line 79
    iget-wide v3, v9, Lo1/d0;->e0:J

    .line 80
    .line 81
    invoke-static {v6, v7, v3, v4}, LO1/j;->d(JJ)J

    .line 82
    .line 83
    .line 84
    move-result-wide v3

    .line 85
    iget-object v6, v1, Lo1/E;->j0:Lo1/J;

    .line 86
    .line 87
    iget-object v6, v6, Lo1/J;->p:Lo1/T;

    .line 88
    .line 89
    invoke-virtual {v6}, Lo1/T;->T()I

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    invoke-virtual {v6}, Lo1/T;->Q()I

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    int-to-long v9, v7

    .line 98
    const/16 v11, 0x20

    .line 99
    .line 100
    shl-long/2addr v9, v11

    .line 101
    int-to-long v12, v6

    .line 102
    const-wide v14, 0xffffffffL

    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    and-long/2addr v12, v14

    .line 108
    or-long/2addr v9, v12

    .line 109
    iget v12, v1, Lo1/E;->b:I

    .line 110
    .line 111
    iget-boolean v13, v1, Lo1/E;->h:Z

    .line 112
    .line 113
    iget-object v5, v0, Lx1/d;->a:Lx1/a;

    .line 114
    .line 115
    move/from16 v17, v11

    .line 116
    .line 117
    const v18, 0x1ffffff

    .line 118
    .line 119
    .line 120
    if-eqz v13, :cond_11

    .line 121
    .line 122
    move-wide/from16 v19, v14

    .line 123
    .line 124
    if-nez p2, :cond_6

    .line 125
    .line 126
    iget-wide v14, v1, Lo1/E;->d:J

    .line 127
    .line 128
    invoke-static {v3, v4, v14, v15}, LO1/j;->b(JJ)Z

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    if-eqz v8, :cond_6

    .line 133
    .line 134
    iget-wide v13, v1, Lo1/E;->e:J

    .line 135
    .line 136
    invoke-static {v9, v10, v13, v14}, LO1/l;->b(JJ)Z

    .line 137
    .line 138
    .line 139
    move-result v8

    .line 140
    if-nez v8, :cond_5

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_5
    move-wide/from16 v30, v3

    .line 144
    .line 145
    goto/16 :goto_d

    .line 146
    .line 147
    :cond_6
    :goto_1
    const/16 v21, 0x3f

    .line 148
    .line 149
    if-eqz v2, :cond_d

    .line 150
    .line 151
    iget v2, v2, Lo1/E;->b:I

    .line 152
    .line 153
    const/16 p2, 0x3c

    .line 154
    .line 155
    const-wide/16 v22, 0x1

    .line 156
    .line 157
    shr-long v13, v3, v17

    .line 158
    .line 159
    long-to-int v13, v13

    .line 160
    and-long v14, v3, v19

    .line 161
    .line 162
    long-to-int v14, v14

    .line 163
    and-int v12, v12, v18

    .line 164
    .line 165
    iget-object v15, v5, Lx1/a;->a:[J

    .line 166
    .line 167
    const/16 v24, 0x19

    .line 168
    .line 169
    iget v8, v5, Lx1/a;->c:I

    .line 170
    .line 171
    move/from16 v25, v6

    .line 172
    .line 173
    const/4 v11, 0x0

    .line 174
    :goto_2
    array-length v6, v15

    .line 175
    add-int/lit8 v6, v6, -0x2

    .line 176
    .line 177
    if-ge v11, v6, :cond_b

    .line 178
    .line 179
    if-ge v11, v8, :cond_b

    .line 180
    .line 181
    add-int/lit8 v6, v11, 0x2

    .line 182
    .line 183
    move/from16 v26, v7

    .line 184
    .line 185
    aget-wide v6, v15, v6

    .line 186
    .line 187
    long-to-int v6, v6

    .line 188
    and-int v6, v6, v18

    .line 189
    .line 190
    if-ne v6, v2, :cond_a

    .line 191
    .line 192
    aget-wide v6, v15, v11

    .line 193
    .line 194
    move/from16 v27, v13

    .line 195
    .line 196
    move/from16 v28, v14

    .line 197
    .line 198
    shr-long v13, v6, v17

    .line 199
    .line 200
    long-to-int v13, v13

    .line 201
    long-to-int v6, v6

    .line 202
    add-int v13, v13, v27

    .line 203
    .line 204
    add-int v6, v6, v28

    .line 205
    .line 206
    add-int v7, v13, v26

    .line 207
    .line 208
    add-int v14, v6, v25

    .line 209
    .line 210
    add-int/lit8 v11, v11, 0x3

    .line 211
    .line 212
    move/from16 v29, v2

    .line 213
    .line 214
    :goto_3
    array-length v2, v15

    .line 215
    add-int/lit8 v2, v2, -0x2

    .line 216
    .line 217
    if-ge v11, v2, :cond_9

    .line 218
    .line 219
    if-ge v11, v8, :cond_9

    .line 220
    .line 221
    add-int/lit8 v2, v11, 0x2

    .line 222
    .line 223
    move-wide/from16 v30, v3

    .line 224
    .line 225
    move v4, v2

    .line 226
    aget-wide v2, v15, v4

    .line 227
    .line 228
    move/from16 v16, v4

    .line 229
    .line 230
    long-to-int v4, v2

    .line 231
    and-int v4, v4, v18

    .line 232
    .line 233
    if-ne v4, v12, :cond_8

    .line 234
    .line 235
    move-wide/from16 v32, v2

    .line 236
    .line 237
    aget-wide v2, v15, v11

    .line 238
    .line 239
    move v4, v11

    .line 240
    shr-long v11, v2, v17

    .line 241
    .line 242
    long-to-int v8, v11

    .line 243
    long-to-int v2, v2

    .line 244
    sub-int v3, v13, v8

    .line 245
    .line 246
    sub-int v2, v6, v2

    .line 247
    .line 248
    int-to-long v11, v13

    .line 249
    shl-long v11, v11, v17

    .line 250
    .line 251
    move-wide/from16 v25, v11

    .line 252
    .line 253
    int-to-long v11, v6

    .line 254
    and-long v11, v11, v19

    .line 255
    .line 256
    or-long v11, v25, v11

    .line 257
    .line 258
    aput-wide v11, v15, v4

    .line 259
    .line 260
    add-int/lit8 v11, v4, 0x1

    .line 261
    .line 262
    int-to-long v6, v7

    .line 263
    shl-long v6, v6, v17

    .line 264
    .line 265
    int-to-long v12, v14

    .line 266
    and-long v12, v12, v19

    .line 267
    .line 268
    or-long/2addr v6, v12

    .line 269
    aput-wide v6, v15, v11

    .line 270
    .line 271
    shr-long v6, v32, v21

    .line 272
    .line 273
    and-long v6, v6, v22

    .line 274
    .line 275
    shl-long v6, v6, p2

    .line 276
    .line 277
    or-long v6, v32, v6

    .line 278
    .line 279
    aput-wide v6, v15, v16

    .line 280
    .line 281
    if-nez v3, :cond_7

    .line 282
    .line 283
    if-eqz v2, :cond_c

    .line 284
    .line 285
    :cond_7
    add-int/lit8 v11, v4, 0x3

    .line 286
    .line 287
    sget-wide v6, Lx1/b;->b:J

    .line 288
    .line 289
    and-long v6, v32, v6

    .line 290
    .line 291
    and-int v4, v11, v18

    .line 292
    .line 293
    int-to-long v11, v4

    .line 294
    shl-long v11, v11, v24

    .line 295
    .line 296
    or-long/2addr v6, v11

    .line 297
    invoke-virtual {v5, v3, v2, v6, v7}, Lx1/a;->d(IIJ)V

    .line 298
    .line 299
    .line 300
    goto :goto_5

    .line 301
    :cond_8
    move v4, v11

    .line 302
    add-int/lit8 v11, v4, 0x3

    .line 303
    .line 304
    move-wide/from16 v3, v30

    .line 305
    .line 306
    goto :goto_3

    .line 307
    :cond_9
    move-wide/from16 v30, v3

    .line 308
    .line 309
    move v4, v11

    .line 310
    move v11, v4

    .line 311
    goto :goto_4

    .line 312
    :cond_a
    move/from16 v29, v2

    .line 313
    .line 314
    move-wide/from16 v30, v3

    .line 315
    .line 316
    move/from16 v27, v13

    .line 317
    .line 318
    move/from16 v28, v14

    .line 319
    .line 320
    :goto_4
    add-int/lit8 v11, v11, 0x3

    .line 321
    .line 322
    move/from16 v7, v26

    .line 323
    .line 324
    move/from16 v13, v27

    .line 325
    .line 326
    move/from16 v14, v28

    .line 327
    .line 328
    move/from16 v2, v29

    .line 329
    .line 330
    move-wide/from16 v3, v30

    .line 331
    .line 332
    goto/16 :goto_2

    .line 333
    .line 334
    :cond_b
    move-wide/from16 v30, v3

    .line 335
    .line 336
    :cond_c
    :goto_5
    const/4 v3, 0x1

    .line 337
    goto/16 :goto_9

    .line 338
    .line 339
    :cond_d
    move-wide/from16 v30, v3

    .line 340
    .line 341
    move/from16 v25, v6

    .line 342
    .line 343
    move/from16 v26, v7

    .line 344
    .line 345
    const/16 p2, 0x3c

    .line 346
    .line 347
    const-wide/16 v22, 0x1

    .line 348
    .line 349
    const/16 v24, 0x19

    .line 350
    .line 351
    shr-long v2, v30, v17

    .line 352
    .line 353
    long-to-int v2, v2

    .line 354
    and-long v3, v30, v19

    .line 355
    .line 356
    long-to-int v3, v3

    .line 357
    add-int v7, v2, v26

    .line 358
    .line 359
    add-int v6, v3, v25

    .line 360
    .line 361
    and-int v4, v12, v18

    .line 362
    .line 363
    iget-object v8, v5, Lx1/a;->a:[J

    .line 364
    .line 365
    iget v11, v5, Lx1/a;->c:I

    .line 366
    .line 367
    const/4 v12, 0x0

    .line 368
    :goto_6
    array-length v13, v8

    .line 369
    add-int/lit8 v13, v13, -0x2

    .line 370
    .line 371
    if-ge v12, v13, :cond_c

    .line 372
    .line 373
    if-ge v12, v11, :cond_c

    .line 374
    .line 375
    add-int/lit8 v13, v12, 0x2

    .line 376
    .line 377
    aget-wide v14, v8, v13

    .line 378
    .line 379
    move-object/from16 v25, v8

    .line 380
    .line 381
    long-to-int v8, v14

    .line 382
    and-int v8, v8, v18

    .line 383
    .line 384
    if-ne v8, v4, :cond_10

    .line 385
    .line 386
    move v8, v12

    .line 387
    aget-wide v11, v25, v8

    .line 388
    .line 389
    move/from16 v26, v13

    .line 390
    .line 391
    move-wide/from16 v27, v14

    .line 392
    .line 393
    int-to-long v13, v2

    .line 394
    shl-long v13, v13, v17

    .line 395
    .line 396
    move-wide/from16 v32, v13

    .line 397
    .line 398
    int-to-long v13, v3

    .line 399
    and-long v13, v13, v19

    .line 400
    .line 401
    or-long v13, v32, v13

    .line 402
    .line 403
    aput-wide v13, v25, v8

    .line 404
    .line 405
    add-int/lit8 v4, v8, 0x1

    .line 406
    .line 407
    int-to-long v13, v7

    .line 408
    shl-long v13, v13, v17

    .line 409
    .line 410
    int-to-long v6, v6

    .line 411
    and-long v6, v6, v19

    .line 412
    .line 413
    or-long/2addr v6, v13

    .line 414
    aput-wide v6, v25, v4

    .line 415
    .line 416
    shr-long v6, v27, v21

    .line 417
    .line 418
    and-long v6, v6, v22

    .line 419
    .line 420
    shl-long v6, v6, p2

    .line 421
    .line 422
    or-long v6, v27, v6

    .line 423
    .line 424
    aput-wide v6, v25, v26

    .line 425
    .line 426
    shr-long v6, v11, v17

    .line 427
    .line 428
    long-to-int v4, v6

    .line 429
    sub-int/2addr v2, v4

    .line 430
    long-to-int v4, v11

    .line 431
    sub-int/2addr v3, v4

    .line 432
    if-eqz v2, :cond_e

    .line 433
    .line 434
    const/4 v4, 0x1

    .line 435
    goto :goto_7

    .line 436
    :cond_e
    const/4 v4, 0x0

    .line 437
    :goto_7
    if-eqz v3, :cond_f

    .line 438
    .line 439
    const/16 v16, 0x1

    .line 440
    .line 441
    goto :goto_8

    .line 442
    :cond_f
    const/16 v16, 0x0

    .line 443
    .line 444
    :goto_8
    or-int v4, v4, v16

    .line 445
    .line 446
    if-eqz v4, :cond_c

    .line 447
    .line 448
    add-int/lit8 v12, v8, 0x3

    .line 449
    .line 450
    sget-wide v6, Lx1/b;->b:J

    .line 451
    .line 452
    and-long v6, v27, v6

    .line 453
    .line 454
    and-int v4, v12, v18

    .line 455
    .line 456
    int-to-long v11, v4

    .line 457
    shl-long v11, v11, v24

    .line 458
    .line 459
    or-long/2addr v6, v11

    .line 460
    invoke-virtual {v5, v2, v3, v6, v7}, Lx1/a;->d(IIJ)V

    .line 461
    .line 462
    .line 463
    goto :goto_5

    .line 464
    :cond_10
    move v8, v12

    .line 465
    add-int/lit8 v12, v8, 0x3

    .line 466
    .line 467
    move-object/from16 v8, v25

    .line 468
    .line 469
    goto :goto_6

    .line 470
    :goto_9
    iput-boolean v3, v0, Lx1/d;->d:Z

    .line 471
    .line 472
    goto/16 :goto_d

    .line 473
    .line 474
    :cond_11
    move-wide/from16 v30, v3

    .line 475
    .line 476
    move/from16 v25, v6

    .line 477
    .line 478
    move/from16 v26, v7

    .line 479
    .line 480
    move-wide/from16 v19, v14

    .line 481
    .line 482
    const/4 v3, 0x1

    .line 483
    iput-boolean v3, v1, Lo1/E;->h:Z

    .line 484
    .line 485
    const/16 v3, 0x400

    .line 486
    .line 487
    invoke-virtual {v8, v3}, Lo1/b0;->d(I)Z

    .line 488
    .line 489
    .line 490
    move-result v23

    .line 491
    const/16 v3, 0x10

    .line 492
    .line 493
    invoke-virtual {v8, v3}, Lo1/b0;->d(I)Z

    .line 494
    .line 495
    .line 496
    move-result v24

    .line 497
    iget-object v3, v0, Lx1/d;->b:Lx1/f;

    .line 498
    .line 499
    iget-object v3, v3, Lx1/f;->a:LF/B;

    .line 500
    .line 501
    invoke-virtual {v3, v12}, LF/k;->a(I)Z

    .line 502
    .line 503
    .line 504
    move-result v3

    .line 505
    if-eqz v2, :cond_14

    .line 506
    .line 507
    iget v2, v2, Lo1/E;->b:I

    .line 508
    .line 509
    shr-long v6, v30, v17

    .line 510
    .line 511
    long-to-int v4, v6

    .line 512
    and-long v6, v30, v19

    .line 513
    .line 514
    long-to-int v6, v6

    .line 515
    move/from16 v7, v17

    .line 516
    .line 517
    and-int v17, v12, v18

    .line 518
    .line 519
    iget-object v8, v5, Lx1/a;->a:[J

    .line 520
    .line 521
    iget v11, v5, Lx1/a;->c:I

    .line 522
    .line 523
    const/4 v12, 0x0

    .line 524
    :goto_a
    array-length v13, v8

    .line 525
    add-int/lit8 v13, v13, -0x2

    .line 526
    .line 527
    if-ge v12, v13, :cond_13

    .line 528
    .line 529
    if-ge v12, v11, :cond_13

    .line 530
    .line 531
    add-int/lit8 v13, v12, 0x2

    .line 532
    .line 533
    aget-wide v13, v8, v13

    .line 534
    .line 535
    long-to-int v13, v13

    .line 536
    and-int v13, v13, v18

    .line 537
    .line 538
    if-ne v13, v2, :cond_12

    .line 539
    .line 540
    aget-wide v13, v8, v12

    .line 541
    .line 542
    shr-long v7, v13, v7

    .line 543
    .line 544
    long-to-int v7, v7

    .line 545
    long-to-int v8, v13

    .line 546
    add-int v18, v7, v4

    .line 547
    .line 548
    add-int v19, v8, v6

    .line 549
    .line 550
    add-int v20, v18, v26

    .line 551
    .line 552
    add-int v21, v19, v25

    .line 553
    .line 554
    move/from16 v22, v2

    .line 555
    .line 556
    move/from16 v25, v3

    .line 557
    .line 558
    move-object/from16 v16, v5

    .line 559
    .line 560
    move/from16 v26, v12

    .line 561
    .line 562
    invoke-virtual/range {v16 .. v26}, Lx1/a;->a(IIIIIIZZZI)V

    .line 563
    .line 564
    .line 565
    goto :goto_b

    .line 566
    :cond_12
    move/from16 v22, v2

    .line 567
    .line 568
    move-object/from16 v16, v5

    .line 569
    .line 570
    move/from16 v2, v25

    .line 571
    .line 572
    move/from16 v25, v3

    .line 573
    .line 574
    move v3, v12

    .line 575
    add-int/lit8 v12, v3, 0x3

    .line 576
    .line 577
    move/from16 v3, v25

    .line 578
    .line 579
    move/from16 v25, v2

    .line 580
    .line 581
    move/from16 v2, v22

    .line 582
    .line 583
    goto :goto_a

    .line 584
    :cond_13
    :goto_b
    const/4 v3, 0x1

    .line 585
    goto :goto_c

    .line 586
    :cond_14
    move-object/from16 v16, v5

    .line 587
    .line 588
    move/from16 v7, v17

    .line 589
    .line 590
    move/from16 v2, v25

    .line 591
    .line 592
    move/from16 v25, v3

    .line 593
    .line 594
    shr-long v3, v30, v7

    .line 595
    .line 596
    long-to-int v3, v3

    .line 597
    and-long v4, v30, v19

    .line 598
    .line 599
    long-to-int v4, v4

    .line 600
    add-int v20, v3, v26

    .line 601
    .line 602
    add-int v21, v4, v2

    .line 603
    .line 604
    const/16 v22, 0x0

    .line 605
    .line 606
    const/16 v26, 0x220

    .line 607
    .line 608
    move/from16 v18, v3

    .line 609
    .line 610
    move/from16 v19, v4

    .line 611
    .line 612
    move/from16 v17, v12

    .line 613
    .line 614
    invoke-static/range {v16 .. v26}, Lx1/a;->b(Lx1/a;IIIIIIZZZI)V

    .line 615
    .line 616
    .line 617
    goto :goto_b

    .line 618
    :goto_c
    iput-boolean v3, v0, Lx1/d;->d:Z

    .line 619
    .line 620
    :goto_d
    iput-wide v9, v1, Lo1/E;->e:J

    .line 621
    .line 622
    move-wide/from16 v2, v30

    .line 623
    .line 624
    iput-wide v2, v1, Lo1/E;->d:J

    .line 625
    .line 626
    return-void

    .line 627
    :cond_15
    invoke-virtual/range {p0 .. p1}, Lx1/d;->c(Lo1/E;)V

    .line 628
    .line 629
    .line 630
    invoke-static {v1}, Lx1/d;->h(Lo1/E;)V

    .line 631
    .line 632
    .line 633
    return-void

    .line 634
    :cond_16
    :goto_e
    invoke-virtual/range {p0 .. p1}, Lx1/d;->c(Lo1/E;)V

    .line 635
    .line 636
    .line 637
    return-void
.end method

.method public final g(Lo1/E;)V
    .locals 10

    .line 1
    iget-boolean v0, p1, Lo1/E;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget v0, p1, Lo1/E;->b:I

    .line 6
    .line 7
    const v1, 0x1ffffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    iget-object v2, p0, Lx1/d;->a:Lx1/a;

    .line 12
    .line 13
    iget-object v3, v2, Lx1/a;->a:[J

    .line 14
    .line 15
    iget v2, v2, Lx1/a;->c:I

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    move v5, v4

    .line 19
    :goto_0
    array-length v6, v3

    .line 20
    add-int/lit8 v6, v6, -0x2

    .line 21
    .line 22
    const/4 v7, 0x1

    .line 23
    if-ge v5, v6, :cond_1

    .line 24
    .line 25
    if-ge v5, v2, :cond_1

    .line 26
    .line 27
    add-int/lit8 v6, v5, 0x2

    .line 28
    .line 29
    aget-wide v8, v3, v6

    .line 30
    .line 31
    long-to-int v8, v8

    .line 32
    and-int/2addr v8, v1

    .line 33
    if-ne v8, v0, :cond_0

    .line 34
    .line 35
    const-wide/16 v0, -0x1

    .line 36
    .line 37
    aput-wide v0, v3, v5

    .line 38
    .line 39
    add-int/2addr v5, v7

    .line 40
    aput-wide v0, v3, v5

    .line 41
    .line 42
    sget-wide v0, Lx1/b;->c:J

    .line 43
    .line 44
    aput-wide v0, v3, v6

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    add-int/lit8 v5, v5, 0x3

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    :goto_1
    iput-boolean v4, p1, Lo1/E;->h:Z

    .line 51
    .line 52
    iput-boolean v7, p0, Lx1/d;->d:Z

    .line 53
    .line 54
    iput-boolean v7, p0, Lx1/d;->f:Z

    .line 55
    .line 56
    :cond_2
    return-void
.end method

.method public final i()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lx1/d;->g:LGf/o;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    move v2, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v2, 0x0

    .line 9
    :goto_0
    iget-object v3, p0, Lx1/d;->b:Lx1/f;

    .line 10
    .line 11
    iget-wide v3, v3, Lx1/f;->c:J

    .line 12
    .line 13
    const-wide/16 v5, 0x0

    .line 14
    .line 15
    cmp-long v5, v3, v5

    .line 16
    .line 17
    if-gez v5, :cond_1

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    iget-wide v5, p0, Lx1/d;->h:J

    .line 23
    .line 24
    cmp-long v5, v5, v3

    .line 25
    .line 26
    if-nez v5, :cond_2

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    :goto_1
    return-void

    .line 31
    :cond_2
    if-eqz v1, :cond_3

    .line 32
    .line 33
    sget-object v2, LO0/b;->a:Landroid/os/Handler;

    .line 34
    .line 35
    sget-object v2, LO0/b;->a:Landroid/os/Handler;

    .line 36
    .line 37
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    :cond_3
    sget-object v1, LO0/b;->a:Landroid/os/Handler;

    .line 41
    .line 42
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 43
    .line 44
    .line 45
    move-result-wide v1

    .line 46
    const/16 v5, 0x10

    .line 47
    .line 48
    int-to-long v5, v5

    .line 49
    add-long/2addr v5, v1

    .line 50
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide v3

    .line 54
    iput-wide v3, p0, Lx1/d;->h:J

    .line 55
    .line 56
    sub-long/2addr v3, v1

    .line 57
    new-instance v1, LGf/o;

    .line 58
    .line 59
    iget-object v2, p0, Lx1/d;->i:Lx1/c;

    .line 60
    .line 61
    invoke-direct {v1, v2, v0}, LGf/o;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    sget-object v0, LO0/b;->a:Landroid/os/Handler;

    .line 65
    .line 66
    invoke-virtual {v0, v1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 67
    .line 68
    .line 69
    iput-object v1, p0, Lx1/d;->g:LGf/o;

    .line 70
    .line 71
    return-void
.end method
