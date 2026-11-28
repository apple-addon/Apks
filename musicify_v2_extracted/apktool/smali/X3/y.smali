.class public final LX3/y;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LX3/e$a;

.field public final b:LX3/o;

.field public final c:LX3/o$a;

.field public final d:LC3/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/T<",
            "Lz3/W;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LC3/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/T<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LC3/z;

.field public final g:LX3/p;

.field public h:J

.field public i:J

.field public j:J

.field public k:Lz3/W;

.field public l:J


# direct methods
.method public constructor <init>(LX3/e$a;LX3/o;LX3/p;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX3/y;->a:LX3/e$a;

    .line 5
    .line 6
    iput-object p2, p0, LX3/y;->b:LX3/o;

    .line 7
    .line 8
    iput-object p3, p0, LX3/y;->g:LX3/p;

    .line 9
    .line 10
    new-instance p1, LX3/o$a;

    .line 11
    .line 12
    invoke-direct {p1}, LX3/o$a;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LX3/y;->c:LX3/o$a;

    .line 16
    .line 17
    new-instance p1, LC3/T;

    .line 18
    .line 19
    invoke-direct {p1}, LC3/T;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, LX3/y;->d:LC3/T;

    .line 23
    .line 24
    new-instance p1, LC3/T;

    .line 25
    .line 26
    invoke-direct {p1}, LC3/T;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LX3/y;->e:LC3/T;

    .line 30
    .line 31
    new-instance p1, LC3/z;

    .line 32
    .line 33
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    const/16 p2, 0x10

    .line 37
    .line 38
    invoke-static {p2}, Ljava/lang/Integer;->bitCount(I)I

    .line 39
    .line 40
    .line 41
    move-result p3

    .line 42
    const/4 v0, 0x1

    .line 43
    if-eq p3, v0, :cond_0

    .line 44
    .line 45
    const/16 p2, 0xf

    .line 46
    .line 47
    invoke-static {p2}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    shl-int/2addr p2, v0

    .line 52
    :cond_0
    const/4 p3, 0x0

    .line 53
    iput p3, p1, LC3/z;->a:I

    .line 54
    .line 55
    const/4 v1, -0x1

    .line 56
    iput v1, p1, LC3/z;->b:I

    .line 57
    .line 58
    iput p3, p1, LC3/z;->c:I

    .line 59
    .line 60
    new-array p3, p2, [J

    .line 61
    .line 62
    iput-object p3, p1, LC3/z;->d:[J

    .line 63
    .line 64
    sub-int/2addr p2, v0

    .line 65
    iput p2, p1, LC3/z;->e:I

    .line 66
    .line 67
    iput-object p1, p0, LX3/y;->f:LC3/z;

    .line 68
    .line 69
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    iput-wide p1, p0, LX3/y;->h:J

    .line 75
    .line 76
    sget-object p3, Lz3/W;->d:Lz3/W;

    .line 77
    .line 78
    iput-object p3, p0, LX3/y;->k:Lz3/W;

    .line 79
    .line 80
    iput-wide p1, p0, LX3/y;->i:J

    .line 81
    .line 82
    iput-wide p1, p0, LX3/y;->j:J

    .line 83
    .line 84
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    :goto_0
    iget-object v1, v0, LX3/y;->f:LC3/z;

    .line 4
    .line 5
    iget v2, v1, LC3/z;->c:I

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-eqz v2, :cond_d

    .line 11
    .line 12
    iget-object v2, v1, LC3/z;->d:[J

    .line 13
    .line 14
    iget v3, v1, LC3/z;->a:I

    .line 15
    .line 16
    aget-wide v5, v2, v3

    .line 17
    .line 18
    iget-object v2, v0, LX3/y;->e:LC3/T;

    .line 19
    .line 20
    invoke-virtual {v2, v5, v6}, LC3/T;->f(J)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/lang/Long;

    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    iget-object v4, v0, LX3/y;->b:LX3/o;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 32
    .line 33
    .line 34
    move-result-wide v7

    .line 35
    iget-wide v9, v0, LX3/y;->l:J

    .line 36
    .line 37
    cmp-long v7, v7, v9

    .line 38
    .line 39
    if-eqz v7, :cond_1

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 42
    .line 43
    .line 44
    move-result-wide v7

    .line 45
    iput-wide v7, v0, LX3/y;->l:J

    .line 46
    .line 47
    invoke-virtual {v4, v3}, LX3/o;->e(I)V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-wide v11, v0, LX3/y;->l:J

    .line 51
    .line 52
    iget-object v15, v0, LX3/y;->c:LX3/o$a;

    .line 53
    .line 54
    move-object v2, v4

    .line 55
    iget-object v4, v0, LX3/y;->b:LX3/o;

    .line 56
    .line 57
    const/4 v13, 0x0

    .line 58
    const/4 v14, 0x0

    .line 59
    move-wide/from16 v7, p1

    .line 60
    .line 61
    move-wide/from16 v9, p3

    .line 62
    .line 63
    invoke-virtual/range {v4 .. v15}, LX3/o;->a(JJJJZZLX3/o$a;)I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    const/4 v7, 0x4

    .line 68
    const/4 v8, 0x5

    .line 69
    if-eq v4, v8, :cond_2

    .line 70
    .line 71
    if-eq v4, v7, :cond_2

    .line 72
    .line 73
    iget-wide v9, v15, LX3/o$a;->a:J

    .line 74
    .line 75
    iget-object v11, v0, LX3/y;->g:LX3/p;

    .line 76
    .line 77
    invoke-virtual {v11, v5, v6, v9, v10}, LX3/p;->a(JJ)V

    .line 78
    .line 79
    .line 80
    :cond_2
    iget-object v9, v0, LX3/y;->a:LX3/e$a;

    .line 81
    .line 82
    const/4 v10, 0x3

    .line 83
    const/4 v11, 0x1

    .line 84
    iget-object v12, v9, LX3/e$a;->b:LX3/e;

    .line 85
    .line 86
    if-eqz v4, :cond_6

    .line 87
    .line 88
    if-eq v4, v11, :cond_6

    .line 89
    .line 90
    if-eq v4, v3, :cond_5

    .line 91
    .line 92
    if-eq v4, v10, :cond_5

    .line 93
    .line 94
    if-eq v4, v7, :cond_4

    .line 95
    .line 96
    if-ne v4, v8, :cond_3

    .line 97
    .line 98
    return-void

    .line 99
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 100
    .line 101
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw v0

    .line 109
    :cond_4
    iput-wide v5, v0, LX3/y;->i:J

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_5
    iput-wide v5, v0, LX3/y;->i:J

    .line 113
    .line 114
    invoke-virtual {v1}, LC3/z;->a()J

    .line 115
    .line 116
    .line 117
    iget-object v1, v12, LX3/e;->i:Ljava/util/concurrent/Executor;

    .line 118
    .line 119
    new-instance v2, LA3/b;

    .line 120
    .line 121
    const/4 v3, 0x3

    .line 122
    invoke-direct {v2, v9, v3}, LA3/b;-><init>(Ljava/lang/Object;I)V

    .line 123
    .line 124
    .line 125
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 126
    .line 127
    .line 128
    iget-object v1, v12, LX3/e;->d:Ljava/util/ArrayDeque;

    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    check-cast v1, LX3/J$b;

    .line 135
    .line 136
    invoke-interface {v1}, LX3/J$b;->b()V

    .line 137
    .line 138
    .line 139
    goto/16 :goto_0

    .line 140
    .line 141
    :cond_6
    iput-wide v5, v0, LX3/y;->i:J

    .line 142
    .line 143
    const/4 v3, 0x0

    .line 144
    if-nez v4, :cond_7

    .line 145
    .line 146
    move v4, v11

    .line 147
    goto :goto_1

    .line 148
    :cond_7
    move v4, v3

    .line 149
    :goto_1
    invoke-virtual {v1}, LC3/z;->a()J

    .line 150
    .line 151
    .line 152
    move-result-wide v5

    .line 153
    iget-object v1, v0, LX3/y;->d:LC3/T;

    .line 154
    .line 155
    invoke-virtual {v1, v5, v6}, LC3/T;->f(J)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    check-cast v1, Lz3/W;

    .line 160
    .line 161
    if-eqz v1, :cond_8

    .line 162
    .line 163
    sget-object v7, Lz3/W;->d:Lz3/W;

    .line 164
    .line 165
    invoke-virtual {v1, v7}, Lz3/W;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    if-nez v7, :cond_8

    .line 170
    .line 171
    iget-object v7, v0, LX3/y;->k:Lz3/W;

    .line 172
    .line 173
    invoke-virtual {v1, v7}, Lz3/W;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    if-nez v7, :cond_8

    .line 178
    .line 179
    iput-object v1, v0, LX3/y;->k:Lz3/W;

    .line 180
    .line 181
    new-instance v7, Lz3/r$a;

    .line 182
    .line 183
    invoke-direct {v7}, Lz3/r$a;-><init>()V

    .line 184
    .line 185
    .line 186
    iget v8, v1, Lz3/W;->a:I

    .line 187
    .line 188
    iput v8, v7, Lz3/r$a;->u:I

    .line 189
    .line 190
    iget v8, v1, Lz3/W;->b:I

    .line 191
    .line 192
    iput v8, v7, Lz3/r$a;->v:I

    .line 193
    .line 194
    const-string v8, "video/raw"

    .line 195
    .line 196
    invoke-static {v8}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v8

    .line 200
    iput-object v8, v7, Lz3/r$a;->n:Ljava/lang/String;

    .line 201
    .line 202
    new-instance v8, Lz3/r;

    .line 203
    .line 204
    invoke-direct {v8, v7}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 205
    .line 206
    .line 207
    iput-object v8, v9, LX3/e$a;->a:Lz3/r;

    .line 208
    .line 209
    iget-object v7, v12, LX3/e;->i:Ljava/util/concurrent/Executor;

    .line 210
    .line 211
    new-instance v8, LJ4/P1;

    .line 212
    .line 213
    const/4 v13, 0x2

    .line 214
    invoke-direct {v8, v9, v13, v1}, LJ4/P1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    invoke-interface {v7, v8}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 218
    .line 219
    .line 220
    :cond_8
    if-eqz v4, :cond_9

    .line 221
    .line 222
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 223
    .line 224
    .line 225
    move-result-wide v7

    .line 226
    :goto_2
    move-wide/from16 v19, v7

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_9
    iget-wide v7, v15, LX3/o$a;->b:J

    .line 230
    .line 231
    goto :goto_2

    .line 232
    :goto_3
    iget v1, v2, LX3/o;->e:I

    .line 233
    .line 234
    if-eq v1, v10, :cond_a

    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_a
    move v11, v3

    .line 238
    :goto_4
    iput v10, v2, LX3/o;->e:I

    .line 239
    .line 240
    iget-object v1, v2, LX3/o;->l:LC3/Q;

    .line 241
    .line 242
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 246
    .line 247
    .line 248
    move-result-wide v3

    .line 249
    invoke-static {v3, v4}, LC3/d0;->N(J)J

    .line 250
    .line 251
    .line 252
    move-result-wide v3

    .line 253
    iput-wide v3, v2, LX3/o;->g:J

    .line 254
    .line 255
    if-eqz v11, :cond_b

    .line 256
    .line 257
    iget-object v1, v12, LX3/e;->e:Landroid/view/Surface;

    .line 258
    .line 259
    if-eqz v1, :cond_b

    .line 260
    .line 261
    iget-object v1, v12, LX3/e;->i:Ljava/util/concurrent/Executor;

    .line 262
    .line 263
    new-instance v2, LA3/a;

    .line 264
    .line 265
    const/4 v3, 0x2

    .line 266
    invoke-direct {v2, v9, v3}, LA3/a;-><init>(Ljava/lang/Object;I)V

    .line 267
    .line 268
    .line 269
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 270
    .line 271
    .line 272
    :cond_b
    iget-object v1, v9, LX3/e$a;->a:Lz3/r;

    .line 273
    .line 274
    if-nez v1, :cond_c

    .line 275
    .line 276
    new-instance v1, Lz3/r$a;

    .line 277
    .line 278
    invoke-direct {v1}, Lz3/r$a;-><init>()V

    .line 279
    .line 280
    .line 281
    new-instance v2, Lz3/r;

    .line 282
    .line 283
    invoke-direct {v2, v1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 284
    .line 285
    .line 286
    move-object/from16 v21, v2

    .line 287
    .line 288
    goto :goto_5

    .line 289
    :cond_c
    move-object/from16 v21, v1

    .line 290
    .line 291
    :goto_5
    iget-object v1, v12, LX3/e;->j:LX3/n;

    .line 292
    .line 293
    const/16 v22, 0x0

    .line 294
    .line 295
    move-object/from16 v16, v1

    .line 296
    .line 297
    move-wide/from16 v17, v5

    .line 298
    .line 299
    invoke-interface/range {v16 .. v22}, LX3/n;->a(JJLz3/r;Landroid/media/MediaFormat;)V

    .line 300
    .line 301
    .line 302
    move-wide/from16 v7, v19

    .line 303
    .line 304
    iget-object v1, v12, LX3/e;->d:Ljava/util/ArrayDeque;

    .line 305
    .line 306
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    check-cast v1, LX3/J$b;

    .line 311
    .line 312
    invoke-interface {v1, v7, v8}, LX3/J$b;->a(J)V

    .line 313
    .line 314
    .line 315
    goto/16 :goto_0

    .line 316
    .line 317
    :cond_d
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 318
    .line 319
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 320
    .line 321
    .line 322
    throw v0
.end method
