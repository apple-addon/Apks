.class public final LG4/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG4/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG4/p$a;
    }
.end annotation


# instance fields
.field public final a:LG4/F;

.field public b:Ljava/lang/String;

.field public c:LZ3/M;

.field public d:LG4/p$a;

.field public e:Z

.field public final f:[Z

.field public final g:LG4/v;

.field public final h:LG4/v;

.field public final i:LG4/v;

.field public final j:LG4/v;

.field public final k:LG4/v;

.field public l:J

.field public m:J

.field public final n:LC3/K;


# direct methods
.method public constructor <init>(LG4/F;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG4/p;->a:LG4/F;

    .line 5
    .line 6
    const/4 p1, 0x3

    .line 7
    new-array p1, p1, [Z

    .line 8
    .line 9
    iput-object p1, p0, LG4/p;->f:[Z

    .line 10
    .line 11
    new-instance p1, LG4/v;

    .line 12
    .line 13
    const/16 v0, 0x20

    .line 14
    .line 15
    invoke-direct {p1, v0}, LG4/v;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LG4/p;->g:LG4/v;

    .line 19
    .line 20
    new-instance p1, LG4/v;

    .line 21
    .line 22
    const/16 v0, 0x21

    .line 23
    .line 24
    invoke-direct {p1, v0}, LG4/v;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LG4/p;->h:LG4/v;

    .line 28
    .line 29
    new-instance p1, LG4/v;

    .line 30
    .line 31
    const/16 v0, 0x22

    .line 32
    .line 33
    invoke-direct {p1, v0}, LG4/v;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LG4/p;->i:LG4/v;

    .line 37
    .line 38
    new-instance p1, LG4/v;

    .line 39
    .line 40
    const/16 v0, 0x27

    .line 41
    .line 42
    invoke-direct {p1, v0}, LG4/v;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LG4/p;->j:LG4/v;

    .line 46
    .line 47
    new-instance p1, LG4/v;

    .line 48
    .line 49
    const/16 v0, 0x28

    .line 50
    .line 51
    invoke-direct {p1, v0}, LG4/v;-><init>(I)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, LG4/p;->k:LG4/v;

    .line 55
    .line 56
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    iput-wide v0, p0, LG4/p;->m:J

    .line 62
    .line 63
    new-instance p1, LC3/K;

    .line 64
    .line 65
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, LG4/p;->n:LC3/K;

    .line 69
    .line 70
    return-void
.end method


# virtual methods
.method public final a(JIIJ)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p4

    .line 4
    .line 5
    move-wide/from16 v2, p5

    .line 6
    .line 7
    iget-object v4, v0, LG4/p;->d:LG4/p$a;

    .line 8
    .line 9
    iget-boolean v5, v0, LG4/p;->e:Z

    .line 10
    .line 11
    iget-boolean v6, v4, LG4/p$a;->j:Z

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x1

    .line 15
    if-eqz v6, :cond_0

    .line 16
    .line 17
    iget-boolean v6, v4, LG4/p$a;->g:Z

    .line 18
    .line 19
    if-eqz v6, :cond_0

    .line 20
    .line 21
    iget-boolean v5, v4, LG4/p$a;->c:Z

    .line 22
    .line 23
    iput-boolean v5, v4, LG4/p$a;->m:Z

    .line 24
    .line 25
    iput-boolean v7, v4, LG4/p$a;->j:Z

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-boolean v6, v4, LG4/p$a;->h:Z

    .line 29
    .line 30
    if-nez v6, :cond_1

    .line 31
    .line 32
    iget-boolean v6, v4, LG4/p$a;->g:Z

    .line 33
    .line 34
    if-eqz v6, :cond_3

    .line 35
    .line 36
    :cond_1
    if-eqz v5, :cond_2

    .line 37
    .line 38
    iget-boolean v5, v4, LG4/p$a;->i:Z

    .line 39
    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    iget-wide v5, v4, LG4/p$a;->b:J

    .line 43
    .line 44
    sub-long v5, p1, v5

    .line 45
    .line 46
    long-to-int v5, v5

    .line 47
    add-int v5, p3, v5

    .line 48
    .line 49
    invoke-virtual {v4, v5}, LG4/p$a;->a(I)V

    .line 50
    .line 51
    .line 52
    :cond_2
    iget-wide v5, v4, LG4/p$a;->b:J

    .line 53
    .line 54
    iput-wide v5, v4, LG4/p$a;->k:J

    .line 55
    .line 56
    iget-wide v5, v4, LG4/p$a;->e:J

    .line 57
    .line 58
    iput-wide v5, v4, LG4/p$a;->l:J

    .line 59
    .line 60
    iget-boolean v5, v4, LG4/p$a;->c:Z

    .line 61
    .line 62
    iput-boolean v5, v4, LG4/p$a;->m:Z

    .line 63
    .line 64
    iput-boolean v8, v4, LG4/p$a;->i:Z

    .line 65
    .line 66
    :cond_3
    :goto_0
    iget-boolean v4, v0, LG4/p;->e:Z

    .line 67
    .line 68
    iget-object v5, v0, LG4/p;->a:LG4/F;

    .line 69
    .line 70
    iget-object v5, v5, LG4/F;->c:LD3/j;

    .line 71
    .line 72
    if-nez v4, :cond_6

    .line 73
    .line 74
    iget-object v4, v0, LG4/p;->g:LG4/v;

    .line 75
    .line 76
    invoke-virtual {v4, v1}, LG4/v;->b(I)Z

    .line 77
    .line 78
    .line 79
    iget-object v6, v0, LG4/p;->h:LG4/v;

    .line 80
    .line 81
    invoke-virtual {v6, v1}, LG4/v;->b(I)Z

    .line 82
    .line 83
    .line 84
    iget-object v9, v0, LG4/p;->i:LG4/v;

    .line 85
    .line 86
    invoke-virtual {v9, v1}, LG4/v;->b(I)Z

    .line 87
    .line 88
    .line 89
    iget-boolean v10, v4, LG4/v;->c:Z

    .line 90
    .line 91
    if-eqz v10, :cond_6

    .line 92
    .line 93
    iget-boolean v10, v6, LG4/v;->c:Z

    .line 94
    .line 95
    if-eqz v10, :cond_6

    .line 96
    .line 97
    iget-boolean v10, v9, LG4/v;->c:Z

    .line 98
    .line 99
    if-eqz v10, :cond_6

    .line 100
    .line 101
    iget-object v10, v0, LG4/p;->b:Ljava/lang/String;

    .line 102
    .line 103
    iget v11, v4, LG4/v;->e:I

    .line 104
    .line 105
    iget v12, v6, LG4/v;->e:I

    .line 106
    .line 107
    add-int/2addr v12, v11

    .line 108
    iget v13, v9, LG4/v;->e:I

    .line 109
    .line 110
    add-int/2addr v12, v13

    .line 111
    new-array v12, v12, [B

    .line 112
    .line 113
    iget-object v13, v4, LG4/v;->d:[B

    .line 114
    .line 115
    invoke-static {v13, v7, v12, v7, v11}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 116
    .line 117
    .line 118
    iget-object v11, v6, LG4/v;->d:[B

    .line 119
    .line 120
    iget v13, v4, LG4/v;->e:I

    .line 121
    .line 122
    iget v14, v6, LG4/v;->e:I

    .line 123
    .line 124
    invoke-static {v11, v7, v12, v13, v14}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 125
    .line 126
    .line 127
    iget-object v11, v9, LG4/v;->d:[B

    .line 128
    .line 129
    iget v4, v4, LG4/v;->e:I

    .line 130
    .line 131
    iget v13, v6, LG4/v;->e:I

    .line 132
    .line 133
    add-int/2addr v4, v13

    .line 134
    iget v9, v9, LG4/v;->e:I

    .line 135
    .line 136
    invoke-static {v11, v7, v12, v4, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 137
    .line 138
    .line 139
    iget-object v4, v6, LG4/v;->d:[B

    .line 140
    .line 141
    iget v6, v6, LG4/v;->e:I

    .line 142
    .line 143
    const/4 v9, 0x3

    .line 144
    const/4 v11, 0x0

    .line 145
    invoke-static {v4, v9, v6, v11}, LD3/g;->i([BIILD3/g$k;)LD3/g$h;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    iget-object v6, v4, LD3/g$h;->b:LD3/g$c;

    .line 150
    .line 151
    if-eqz v6, :cond_4

    .line 152
    .line 153
    iget v15, v6, LD3/g$c;->c:I

    .line 154
    .line 155
    iget v9, v6, LD3/g$c;->d:I

    .line 156
    .line 157
    iget v13, v6, LD3/g$c;->a:I

    .line 158
    .line 159
    iget-boolean v14, v6, LD3/g$c;->b:Z

    .line 160
    .line 161
    iget-object v11, v6, LD3/g$c;->e:[I

    .line 162
    .line 163
    iget v6, v6, LD3/g$c;->f:I

    .line 164
    .line 165
    move/from16 v18, v6

    .line 166
    .line 167
    move/from16 v16, v9

    .line 168
    .line 169
    move-object/from16 v17, v11

    .line 170
    .line 171
    invoke-static/range {v13 .. v18}, LC3/l;->a(IZII[II)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    :cond_4
    new-instance v6, Lz3/r$a;

    .line 176
    .line 177
    invoke-direct {v6}, Lz3/r$a;-><init>()V

    .line 178
    .line 179
    .line 180
    iput-object v10, v6, Lz3/r$a;->a:Ljava/lang/String;

    .line 181
    .line 182
    const-string v9, "video/mp2t"

    .line 183
    .line 184
    invoke-static {v9}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v9

    .line 188
    iput-object v9, v6, Lz3/r$a;->m:Ljava/lang/String;

    .line 189
    .line 190
    const-string v9, "video/hevc"

    .line 191
    .line 192
    invoke-static {v9}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v9

    .line 196
    iput-object v9, v6, Lz3/r$a;->n:Ljava/lang/String;

    .line 197
    .line 198
    iput-object v11, v6, Lz3/r$a;->j:Ljava/lang/String;

    .line 199
    .line 200
    iget v9, v4, LD3/g$h;->e:I

    .line 201
    .line 202
    iput v9, v6, Lz3/r$a;->u:I

    .line 203
    .line 204
    iget v9, v4, LD3/g$h;->f:I

    .line 205
    .line 206
    iput v9, v6, Lz3/r$a;->v:I

    .line 207
    .line 208
    iget v9, v4, LD3/g$h;->g:I

    .line 209
    .line 210
    iput v9, v6, Lz3/r$a;->w:I

    .line 211
    .line 212
    iget v9, v4, LD3/g$h;->h:I

    .line 213
    .line 214
    iput v9, v6, Lz3/r$a;->x:I

    .line 215
    .line 216
    iget v9, v4, LD3/g$h;->c:I

    .line 217
    .line 218
    add-int/lit8 v17, v9, 0x8

    .line 219
    .line 220
    iget v9, v4, LD3/g$h;->d:I

    .line 221
    .line 222
    add-int/lit8 v18, v9, 0x8

    .line 223
    .line 224
    new-instance v13, Lz3/l;

    .line 225
    .line 226
    iget v14, v4, LD3/g$h;->k:I

    .line 227
    .line 228
    iget v15, v4, LD3/g$h;->l:I

    .line 229
    .line 230
    iget v9, v4, LD3/g$h;->m:I

    .line 231
    .line 232
    const/16 v19, 0x0

    .line 233
    .line 234
    move/from16 v16, v9

    .line 235
    .line 236
    invoke-direct/range {v13 .. v19}, Lz3/l;-><init>(IIIII[B)V

    .line 237
    .line 238
    .line 239
    iput-object v13, v6, Lz3/r$a;->D:Lz3/l;

    .line 240
    .line 241
    iget v9, v4, LD3/g$h;->i:F

    .line 242
    .line 243
    iput v9, v6, Lz3/r$a;->A:F

    .line 244
    .line 245
    iget v9, v4, LD3/g$h;->j:I

    .line 246
    .line 247
    iput v9, v6, Lz3/r$a;->p:I

    .line 248
    .line 249
    iget v4, v4, LD3/g$h;->a:I

    .line 250
    .line 251
    add-int/2addr v4, v8

    .line 252
    iput v4, v6, Lz3/r$a;->E:I

    .line 253
    .line 254
    invoke-static {v12}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    iput-object v4, v6, Lz3/r$a;->q:Ljava/util/List;

    .line 259
    .line 260
    new-instance v4, Lz3/r;

    .line 261
    .line 262
    invoke-direct {v4, v6}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 263
    .line 264
    .line 265
    iget-object v6, v0, LG4/p;->c:LZ3/M;

    .line 266
    .line 267
    invoke-interface {v6, v4}, LZ3/M;->f(Lz3/r;)V

    .line 268
    .line 269
    .line 270
    const/4 v6, -0x1

    .line 271
    iget v4, v4, Lz3/r;->q:I

    .line 272
    .line 273
    if-eq v4, v6, :cond_5

    .line 274
    .line 275
    move v7, v8

    .line 276
    :cond_5
    invoke-static {v7}, LF3/m;->y(Z)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v5, v4}, LD3/j;->c(I)V

    .line 280
    .line 281
    .line 282
    iput-boolean v8, v0, LG4/p;->e:Z

    .line 283
    .line 284
    :cond_6
    iget-object v4, v0, LG4/p;->j:LG4/v;

    .line 285
    .line 286
    invoke-virtual {v4, v1}, LG4/v;->b(I)Z

    .line 287
    .line 288
    .line 289
    move-result v6

    .line 290
    const/4 v7, 0x5

    .line 291
    iget-object v8, v0, LG4/p;->n:LC3/K;

    .line 292
    .line 293
    if-eqz v6, :cond_7

    .line 294
    .line 295
    iget-object v6, v4, LG4/v;->d:[B

    .line 296
    .line 297
    iget v9, v4, LG4/v;->e:I

    .line 298
    .line 299
    invoke-static {v6, v9}, LD3/g;->m([BI)I

    .line 300
    .line 301
    .line 302
    move-result v6

    .line 303
    iget-object v4, v4, LG4/v;->d:[B

    .line 304
    .line 305
    invoke-virtual {v8, v4, v6}, LC3/K;->L([BI)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v8, v7}, LC3/K;->O(I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v5, v2, v3, v8}, LD3/j;->a(JLC3/K;)V

    .line 312
    .line 313
    .line 314
    :cond_7
    iget-object v0, v0, LG4/p;->k:LG4/v;

    .line 315
    .line 316
    invoke-virtual {v0, v1}, LG4/v;->b(I)Z

    .line 317
    .line 318
    .line 319
    move-result v1

    .line 320
    if-eqz v1, :cond_8

    .line 321
    .line 322
    iget-object v1, v0, LG4/v;->d:[B

    .line 323
    .line 324
    iget v4, v0, LG4/v;->e:I

    .line 325
    .line 326
    invoke-static {v1, v4}, LD3/g;->m([BI)I

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    iget-object v0, v0, LG4/v;->d:[B

    .line 331
    .line 332
    invoke-virtual {v8, v0, v1}, LC3/K;->L([BI)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v8, v7}, LC3/K;->O(I)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v5, v2, v3, v8}, LD3/j;->a(JLC3/K;)V

    .line 339
    .line 340
    .line 341
    :cond_8
    return-void
.end method

.method public final b(LC3/K;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    const/4 v8, 0x3

    .line 6
    iget-object v1, v0, LG4/p;->c:LZ3/M;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget v1, LC3/d0;->a:I

    .line 12
    .line 13
    :goto_0
    invoke-virtual {v7}, LC3/K;->a()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-lez v1, :cond_5

    .line 18
    .line 19
    iget v1, v7, LC3/K;->b:I

    .line 20
    .line 21
    iget v9, v7, LC3/K;->c:I

    .line 22
    .line 23
    iget-object v10, v7, LC3/K;->a:[B

    .line 24
    .line 25
    iget-wide v2, v0, LG4/p;->l:J

    .line 26
    .line 27
    invoke-virtual {v7}, LC3/K;->a()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    int-to-long v4, v4

    .line 32
    add-long/2addr v2, v4

    .line 33
    iput-wide v2, v0, LG4/p;->l:J

    .line 34
    .line 35
    iget-object v2, v0, LG4/p;->c:LZ3/M;

    .line 36
    .line 37
    invoke-virtual {v7}, LC3/K;->a()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-interface {v2, v3, v7}, LZ3/M;->b(ILC3/K;)V

    .line 42
    .line 43
    .line 44
    :goto_1
    if-ge v1, v9, :cond_4

    .line 45
    .line 46
    iget-object v2, v0, LG4/p;->f:[Z

    .line 47
    .line 48
    invoke-static {v10, v1, v9, v2}, LD3/g;->b([BII[Z)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-ne v2, v9, :cond_0

    .line 53
    .line 54
    invoke-virtual {v0, v10, v1, v9}, LG4/p;->e([BII)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    add-int/lit8 v3, v2, 0x3

    .line 59
    .line 60
    aget-byte v3, v10, v3

    .line 61
    .line 62
    and-int/lit8 v3, v3, 0x7e

    .line 63
    .line 64
    shr-int/lit8 v11, v3, 0x1

    .line 65
    .line 66
    if-lez v2, :cond_1

    .line 67
    .line 68
    add-int/lit8 v3, v2, -0x1

    .line 69
    .line 70
    aget-byte v3, v10, v3

    .line 71
    .line 72
    if-nez v3, :cond_1

    .line 73
    .line 74
    add-int/lit8 v2, v2, -0x1

    .line 75
    .line 76
    const/4 v3, 0x4

    .line 77
    move v13, v3

    .line 78
    :goto_2
    move v12, v2

    .line 79
    goto :goto_3

    .line 80
    :cond_1
    move v13, v8

    .line 81
    goto :goto_2

    .line 82
    :goto_3
    sub-int v2, v12, v1

    .line 83
    .line 84
    if-lez v2, :cond_2

    .line 85
    .line 86
    invoke-virtual {v0, v10, v1, v12}, LG4/p;->e([BII)V

    .line 87
    .line 88
    .line 89
    :cond_2
    sub-int v3, v9, v12

    .line 90
    .line 91
    iget-wide v4, v0, LG4/p;->l:J

    .line 92
    .line 93
    int-to-long v14, v3

    .line 94
    sub-long/2addr v4, v14

    .line 95
    if-gez v2, :cond_3

    .line 96
    .line 97
    neg-int v1, v2

    .line 98
    :goto_4
    move-wide v14, v4

    .line 99
    goto :goto_5

    .line 100
    :cond_3
    const/4 v1, 0x0

    .line 101
    goto :goto_4

    .line 102
    :goto_5
    iget-wide v5, v0, LG4/p;->m:J

    .line 103
    .line 104
    move v4, v1

    .line 105
    move-wide v1, v14

    .line 106
    invoke-virtual/range {v0 .. v6}, LG4/p;->a(JIIJ)V

    .line 107
    .line 108
    .line 109
    iget-wide v5, v0, LG4/p;->m:J

    .line 110
    .line 111
    move v4, v11

    .line 112
    invoke-virtual/range {v0 .. v6}, LG4/p;->f(JIIJ)V

    .line 113
    .line 114
    .line 115
    add-int v1, v12, v13

    .line 116
    .line 117
    move-object/from16 v0, p0

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_4
    move-object/from16 v0, p0

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_5
    return-void
.end method

.method public final c(Z)V
    .locals 7

    .line 1
    iget-object v1, p0, LG4/p;->c:LZ3/M;

    .line 2
    .line 3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget v1, LC3/d0;->a:I

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, LG4/p;->a:LG4/F;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    iget-object v1, v1, LG4/F;->c:LD3/j;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, LD3/j;->b(I)V

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, LG4/p;->l:J

    .line 19
    .line 20
    iget-wide v5, p0, LG4/p;->m:J

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    move-object v0, p0

    .line 25
    invoke-virtual/range {v0 .. v6}, LG4/p;->a(JIIJ)V

    .line 26
    .line 27
    .line 28
    iget-wide v1, p0, LG4/p;->l:J

    .line 29
    .line 30
    iget-wide v5, p0, LG4/p;->m:J

    .line 31
    .line 32
    const/16 v4, 0x30

    .line 33
    .line 34
    invoke-virtual/range {v0 .. v6}, LG4/p;->f(JIIJ)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final d(LZ3/p;LG4/K$c;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, LG4/K$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, LG4/K$c;->b()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p2, LG4/K$c;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, LG4/p;->b:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p2}, LG4/K$c;->b()V

    .line 12
    .line 13
    .line 14
    iget v0, p2, LG4/K$c;->d:I

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    invoke-interface {p1, v0, v1}, LZ3/p;->track(II)LZ3/M;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LG4/p;->c:LZ3/M;

    .line 22
    .line 23
    new-instance v1, LG4/p$a;

    .line 24
    .line 25
    invoke-direct {v1, v0}, LG4/p$a;-><init>(LZ3/M;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, LG4/p;->d:LG4/p$a;

    .line 29
    .line 30
    iget-object p0, p0, LG4/p;->a:LG4/F;

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2}, LG4/F;->a(LZ3/p;LG4/K$c;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final e([BII)V
    .locals 3

    .line 1
    iget-object v0, p0, LG4/p;->d:LG4/p$a;

    .line 2
    .line 3
    iget-boolean v1, v0, LG4/p$a;->f:Z

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    add-int/lit8 v1, p2, 0x2

    .line 8
    .line 9
    iget v2, v0, LG4/p$a;->d:I

    .line 10
    .line 11
    sub-int/2addr v1, v2

    .line 12
    if-ge v1, p3, :cond_1

    .line 13
    .line 14
    aget-byte v1, p1, v1

    .line 15
    .line 16
    and-int/lit16 v1, v1, 0x80

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v1, v2

    .line 24
    :goto_0
    iput-boolean v1, v0, LG4/p$a;->g:Z

    .line 25
    .line 26
    iput-boolean v2, v0, LG4/p$a;->f:Z

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    sub-int v1, p3, p2

    .line 30
    .line 31
    add-int/2addr v1, v2

    .line 32
    iput v1, v0, LG4/p$a;->d:I

    .line 33
    .line 34
    :cond_2
    :goto_1
    iget-boolean v0, p0, LG4/p;->e:Z

    .line 35
    .line 36
    if-nez v0, :cond_3

    .line 37
    .line 38
    iget-object v0, p0, LG4/p;->g:LG4/v;

    .line 39
    .line 40
    invoke-virtual {v0, p1, p2, p3}, LG4/v;->a([BII)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, LG4/p;->h:LG4/v;

    .line 44
    .line 45
    invoke-virtual {v0, p1, p2, p3}, LG4/v;->a([BII)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, LG4/p;->i:LG4/v;

    .line 49
    .line 50
    invoke-virtual {v0, p1, p2, p3}, LG4/v;->a([BII)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iget-object v0, p0, LG4/p;->j:LG4/v;

    .line 54
    .line 55
    invoke-virtual {v0, p1, p2, p3}, LG4/v;->a([BII)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, LG4/p;->k:LG4/v;

    .line 59
    .line 60
    invoke-virtual {p0, p1, p2, p3}, LG4/v;->a([BII)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final f(JIIJ)V
    .locals 3

    .line 1
    iget-object v0, p0, LG4/p;->d:LG4/p$a;

    .line 2
    .line 3
    iget-boolean v1, p0, LG4/p;->e:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iput-boolean v2, v0, LG4/p$a;->g:Z

    .line 7
    .line 8
    iput-boolean v2, v0, LG4/p$a;->h:Z

    .line 9
    .line 10
    iput-wide p5, v0, LG4/p$a;->e:J

    .line 11
    .line 12
    iput v2, v0, LG4/p$a;->d:I

    .line 13
    .line 14
    iput-wide p1, v0, LG4/p$a;->b:J

    .line 15
    .line 16
    const/16 p1, 0x20

    .line 17
    .line 18
    const/4 p2, 0x1

    .line 19
    if-lt p4, p1, :cond_5

    .line 20
    .line 21
    const/16 p5, 0x28

    .line 22
    .line 23
    if-ne p4, p5, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-boolean p5, v0, LG4/p$a;->i:Z

    .line 27
    .line 28
    if-eqz p5, :cond_2

    .line 29
    .line 30
    iget-boolean p5, v0, LG4/p$a;->j:Z

    .line 31
    .line 32
    if-nez p5, :cond_2

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0, p3}, LG4/p$a;->a(I)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iput-boolean v2, v0, LG4/p$a;->i:Z

    .line 40
    .line 41
    :cond_2
    if-gt p1, p4, :cond_3

    .line 42
    .line 43
    const/16 p1, 0x23

    .line 44
    .line 45
    if-le p4, p1, :cond_4

    .line 46
    .line 47
    :cond_3
    const/16 p1, 0x27

    .line 48
    .line 49
    if-ne p4, p1, :cond_5

    .line 50
    .line 51
    :cond_4
    iget-boolean p1, v0, LG4/p$a;->j:Z

    .line 52
    .line 53
    xor-int/2addr p1, p2

    .line 54
    iput-boolean p1, v0, LG4/p$a;->h:Z

    .line 55
    .line 56
    iput-boolean p2, v0, LG4/p$a;->j:Z

    .line 57
    .line 58
    :cond_5
    :goto_0
    const/16 p1, 0x10

    .line 59
    .line 60
    if-lt p4, p1, :cond_6

    .line 61
    .line 62
    const/16 p1, 0x15

    .line 63
    .line 64
    if-gt p4, p1, :cond_6

    .line 65
    .line 66
    move p1, p2

    .line 67
    goto :goto_1

    .line 68
    :cond_6
    move p1, v2

    .line 69
    :goto_1
    iput-boolean p1, v0, LG4/p$a;->c:Z

    .line 70
    .line 71
    if-nez p1, :cond_7

    .line 72
    .line 73
    const/16 p1, 0x9

    .line 74
    .line 75
    if-gt p4, p1, :cond_8

    .line 76
    .line 77
    :cond_7
    move v2, p2

    .line 78
    :cond_8
    iput-boolean v2, v0, LG4/p$a;->f:Z

    .line 79
    .line 80
    iget-boolean p1, p0, LG4/p;->e:Z

    .line 81
    .line 82
    if-nez p1, :cond_9

    .line 83
    .line 84
    iget-object p1, p0, LG4/p;->g:LG4/v;

    .line 85
    .line 86
    invoke-virtual {p1, p4}, LG4/v;->d(I)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, LG4/p;->h:LG4/v;

    .line 90
    .line 91
    invoke-virtual {p1, p4}, LG4/v;->d(I)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, LG4/p;->i:LG4/v;

    .line 95
    .line 96
    invoke-virtual {p1, p4}, LG4/v;->d(I)V

    .line 97
    .line 98
    .line 99
    :cond_9
    iget-object p1, p0, LG4/p;->j:LG4/v;

    .line 100
    .line 101
    invoke-virtual {p1, p4}, LG4/v;->d(I)V

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, LG4/p;->k:LG4/v;

    .line 105
    .line 106
    invoke-virtual {p0, p4}, LG4/v;->d(I)V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public final packetStarted(JI)V
    .locals 0

    .line 1
    iput-wide p1, p0, LG4/p;->m:J

    .line 2
    .line 3
    return-void
.end method

.method public final seek()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, LG4/p;->l:J

    .line 4
    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    iput-wide v0, p0, LG4/p;->m:J

    .line 11
    .line 12
    iget-object v0, p0, LG4/p;->f:[Z

    .line 13
    .line 14
    invoke-static {v0}, LD3/g;->a([Z)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LG4/p;->g:LG4/v;

    .line 18
    .line 19
    invoke-virtual {v0}, LG4/v;->c()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LG4/p;->h:LG4/v;

    .line 23
    .line 24
    invoke-virtual {v0}, LG4/v;->c()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LG4/p;->i:LG4/v;

    .line 28
    .line 29
    invoke-virtual {v0}, LG4/v;->c()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, LG4/p;->j:LG4/v;

    .line 33
    .line 34
    invoke-virtual {v0}, LG4/v;->c()V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LG4/p;->k:LG4/v;

    .line 38
    .line 39
    invoke-virtual {v0}, LG4/v;->c()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, LG4/p;->a:LG4/F;

    .line 43
    .line 44
    iget-object v0, v0, LG4/F;->c:LD3/j;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-virtual {v0, v1}, LD3/j;->b(I)V

    .line 48
    .line 49
    .line 50
    iget-object p0, p0, LG4/p;->d:LG4/p$a;

    .line 51
    .line 52
    if-eqz p0, :cond_0

    .line 53
    .line 54
    iput-boolean v1, p0, LG4/p$a;->f:Z

    .line 55
    .line 56
    iput-boolean v1, p0, LG4/p$a;->g:Z

    .line 57
    .line 58
    iput-boolean v1, p0, LG4/p$a;->h:Z

    .line 59
    .line 60
    iput-boolean v1, p0, LG4/p$a;->i:Z

    .line 61
    .line 62
    iput-boolean v1, p0, LG4/p$a;->j:Z

    .line 63
    .line 64
    :cond_0
    return-void
.end method
